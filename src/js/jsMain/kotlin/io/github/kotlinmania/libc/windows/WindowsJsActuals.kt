@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.windows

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

private val windowsNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (windowsNapiAddon.libcWindowsPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (windowsNapiAddon.libcWindowsFprintf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun isalnum(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsalnum(c.toInt()) as Int).toCInt()

public actual fun isalpha(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsalpha(c.toInt()) as Int).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIscntrl(c.toInt()) as Int).toCInt()

public actual fun isdigit(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsdigit(c.toInt()) as Int).toCInt()

public actual fun isgraph(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsgraph(c.toInt()) as Int).toCInt()

public actual fun islower(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIslower(c.toInt()) as Int).toCInt()

public actual fun isprint(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsprint(c.toInt()) as Int).toCInt()

public actual fun ispunct(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIspunct(c.toInt()) as Int).toCInt()

public actual fun isspace(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsspace(c.toInt()) as Int).toCInt()

public actual fun isupper(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsupper(c.toInt()) as Int).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsxdigit(c.toInt()) as Int).toCInt()

public actual fun isblank(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsblank(c.toInt()) as Int).toCInt()

public actual fun tolower(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsTolower(c.toInt()) as Int).toCInt()

public actual fun toupper(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsToupper(c.toInt()) as Int).toCInt()

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    windowsNapiAddon.libcWindowsQsort(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun qsortS(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    windowsNapiAddon.libcWindowsQsortS(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsFopen(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsFreopen(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun fflush(file: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFflush(file.rawAddress.toString()) as Int).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFclose(file.rawAddress.toString()) as Int).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsRemove(filename.rawAddress.toString()) as Int).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsRename(oldname.rawAddress.toString(), newname.rawAddress.toString()) as Int).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsTmpfile() as String).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    (windowsNapiAddon.libcWindowsSetvbuf(stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()) as Int).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    windowsNapiAddon.libcWindowsSetbuf(stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    (windowsNapiAddon.libcWindowsGetchar() as Int).toCInt()

public actual fun putchar(c: CInt): CInt =
    (windowsNapiAddon.libcWindowsPutchar(c.toInt()) as Int).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFgetc(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsFgets(buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()) as String).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFputc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFputs(s.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsPuts(s.rawAddress.toString()) as Int).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsUngetc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (windowsNapiAddon.libcWindowsFread(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (windowsNapiAddon.libcWindowsFwrite(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    (windowsNapiAddon.libcWindowsFseek(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    (windowsNapiAddon.libcWindowsFtell(stream.rawAddress.toString()) as String).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    windowsNapiAddon.libcWindowsRewind(stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFgetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsFsetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFeof(stream.rawAddress.toString()) as Int).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFerror(stream.rawAddress.toString()) as Int).toCInt()

public actual fun perror(s: ConstPtr) {
    windowsNapiAddon.libcWindowsPerror(s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    (windowsNapiAddon.libcWindowsAtof(s.rawAddress.toString()) as Double).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsAtoi(s.rawAddress.toString()) as Int).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    (windowsNapiAddon.libcWindowsAtol(s.rawAddress.toString()) as String).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    (windowsNapiAddon.libcWindowsAtoll(s.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    (windowsNapiAddon.libcWindowsStrtod(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    (windowsNapiAddon.libcWindowsStrtof(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    (windowsNapiAddon.libcWindowsStrtol(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    (windowsNapiAddon.libcWindowsStrtoll(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    (windowsNapiAddon.libcWindowsStrtoul(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    (windowsNapiAddon.libcWindowsStrtoull(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsCalloc(nobj.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsMalloc(size.toLong().toString()) as String).toLong())

public actual fun msize(p: MutPtr): SizeT =
    (windowsNapiAddon.libcWindowsMsize(p.rawAddress.toString()) as String).toULong().toUsize()

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsRealloc(p.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun free(p: MutPtr) {
    windowsNapiAddon.libcWindowsFree(p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    windowsNapiAddon.libcWindowsAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    windowsNapiAddon.libcWindowsExit(status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    (windowsNapiAddon.libcWindowsAtexit(cb.rawAddress.toString()) as Int).toCInt()

public actual fun system(s: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsSystem(s.rawAddress.toString()) as Int).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsGetenv(s.rawAddress.toString()) as String).toLong())

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrcpy(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrncpy(dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrcat(s.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrncat(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsStrcmp(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (windowsNapiAddon.libcWindowsStrncmp(cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsStrcoll(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (windowsNapiAddon.libcWindowsStrspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (windowsNapiAddon.libcWindowsStrcspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrdup(cs.rawAddress.toString()) as String).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrpbrk(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrstr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strlen(cs: ConstPtr): SizeT =
    (windowsNapiAddon.libcWindowsStrlen(cs.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    (windowsNapiAddon.libcWindowsStrnlen(cs.rawAddress.toString(), maxlen.toLong().toString()) as String).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrerror(n.toInt()) as String).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsStrtok(s.rawAddress.toString(), t.rawAddress.toString()) as String).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    (windowsNapiAddon.libcWindowsStrxfrm(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    (windowsNapiAddon.libcWindowsWcslen(buf.rawAddress.toString()) as String).toULong().toUsize()

public actual fun wcsnlen(str: ConstPtr, numberOfElements: SizeT): SizeT =
    (windowsNapiAddon.libcWindowsWcsnlen(str.rawAddress.toString(), numberOfElements.toLong().toString()) as String).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    (windowsNapiAddon.libcWindowsWcstombs(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsMemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (windowsNapiAddon.libcWindowsMemcmp(cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsMemset(dest.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun abs(i: CInt): CInt =
    (windowsNapiAddon.libcWindowsAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (windowsNapiAddon.libcWindowsLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (windowsNapiAddon.libcWindowsRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    windowsNapiAddon.libcWindowsSrand(seed.toInt())
}

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    (windowsNapiAddon.libcWindowsSignal(signum.toInt(), handler.toLong().toString()) as String).toULong().toUsize()

public actual fun raise(signum: CInt): CInt =
    (windowsNapiAddon.libcWindowsRaise(signum.toInt()) as Int).toCInt()

public actual fun clock(): ClockT =
    (windowsNapiAddon.libcWindowsClock() as Int)

public actual fun ctime(sourceTime: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsCtime(sourceTime.rawAddress.toString()) as String).toLong())

public actual fun difftime(timeEnd: TimeT, timeStart: TimeT): CDouble =
    (windowsNapiAddon.libcWindowsDifftime(timeEnd.toString(), timeStart.toString()) as Double).toCDouble()

public actual fun gmtimeS(destTime: MutPtr, srcTime: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsGmtimeS(destTime.rawAddress.toString(), srcTime.rawAddress.toString()) as Int).toCInt()

public actual fun getDaylight(hours: MutPtr): ErrnoT =
    (windowsNapiAddon.libcWindowsGetDaylight(hours.rawAddress.toString()) as Int).toCInt()

public actual fun getDstbias(seconds: MutPtr): ErrnoT =
    (windowsNapiAddon.libcWindowsGetDstbias(seconds.rawAddress.toString()) as Int).toCInt()

public actual fun getTimezone(seconds: MutPtr): ErrnoT =
    (windowsNapiAddon.libcWindowsGetTimezone(seconds.rawAddress.toString()) as Int).toCInt()

public actual fun getTzname(pReturnValue: MutPtr, timeZoneName: MutPtr, sizeInBytes: SizeT, index: CInt): ErrnoT =
    (windowsNapiAddon.libcWindowsGetTzname(pReturnValue.rawAddress.toString(), timeZoneName.rawAddress.toString(), sizeInBytes.toLong().toString(), index.toInt()) as Int).toCInt()

public actual fun localtimeS(tmDest: MutPtr, sourceTime: ConstPtr): ErrnoT =
    (windowsNapiAddon.libcWindowsLocaltimeS(tmDest.rawAddress.toString(), sourceTime.rawAddress.toString()) as Int).toCInt()

public actual fun time(destTime: MutPtr): TimeT =
    (windowsNapiAddon.libcWindowsTime(destTime.rawAddress.toString()) as String).toLong()

public actual fun tzset() {
    windowsNapiAddon.libcWindowsTzset()
}

public actual fun chmod(path: ConstPtr, mode: CInt): CInt =
    (windowsNapiAddon.libcWindowsChmod(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun wchmod(path: ConstPtr, mode: CInt): CInt =
    (windowsNapiAddon.libcWindowsWchmod(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mkdir(path: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsMkdir(path.rawAddress.toString()) as Int).toCInt()

public actual fun wrmdir(path: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsWrmdir(path.rawAddress.toString()) as Int).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFstat(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsStat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun wstat(path: ConstPtr, buf: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsWstat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun wutime(file: ConstPtr, buf: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsWutime(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun pclose(stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsPclose(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsFdopen(fd.toInt(), mode.rawAddress.toString()) as String).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsFileno(stream.rawAddress.toString()) as Int).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (windowsNapiAddon.libcWindowsOpen(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun wopen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (windowsNapiAddon.libcWindowsWopen(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun creat(path: ConstPtr, mode: CInt): CInt =
    (windowsNapiAddon.libcWindowsCreat(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    (windowsNapiAddon.libcWindowsAccess(path.rawAddress.toString(), amode.toInt()) as Int).toCInt()

public actual fun chdir(dir: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsChdir(dir.rawAddress.toString()) as Int).toCInt()

public actual fun close(fd: CInt): CInt =
    (windowsNapiAddon.libcWindowsClose(fd.toInt()) as Int).toCInt()

public actual fun dup(fd: CInt): CInt =
    (windowsNapiAddon.libcWindowsDup(fd.toInt()) as Int).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    (windowsNapiAddon.libcWindowsDup2(src.toInt(), dst.toInt()) as Int).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsExecl(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun wexecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsWexecl(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsExecle(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun wexecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsWexecle(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun execlp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsExeclp(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun wexeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsWexeclp(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun execlpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsExeclpe(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun wexeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    (windowsNapiAddon.libcWindowsWexeclpe(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toIsize()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    (windowsNapiAddon.libcWindowsExecv(prog.rawAddress.toString(), argv.rawAddress.toString()) as String).toLong().toIsize()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsExecve(prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsExecvp(c.rawAddress.toString(), argv.rawAddress.toString()) as Int).toCInt()

public actual fun execvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsExecvpe(c.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun wexecv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    (windowsNapiAddon.libcWindowsWexecv(prog.rawAddress.toString(), argv.rawAddress.toString()) as String).toLong().toIsize()

public actual fun wexecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    (windowsNapiAddon.libcWindowsWexecve(prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun wexecvp(c: ConstPtr, argv: ConstPtr): IntptrT =
    (windowsNapiAddon.libcWindowsWexecvp(c.rawAddress.toString(), argv.rawAddress.toString()) as String).toLong().toIsize()

public actual fun wexecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    (windowsNapiAddon.libcWindowsWexecvpe(c.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun getcwd(buf: MutPtr, size: CInt): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsGetcwd(buf.rawAddress.toString(), size.toInt()) as String).toLong())

public actual fun getpid(): CInt =
    (windowsNapiAddon.libcWindowsGetpid() as Int).toCInt()

public actual fun isatty(fd: CInt): CInt =
    (windowsNapiAddon.libcWindowsIsatty(fd.toInt()) as Int).toCInt()

public actual fun lseek(fd: CInt, offset: CLong, origin: CInt): CLong =
    (windowsNapiAddon.libcWindowsLseek(fd.toInt(), offset.toLong().toString(), origin.toInt()) as String).toLong().toCLong()

public actual fun lseek64(fd: CInt, offset: CLonglong, origin: CInt): CLonglong =
    (windowsNapiAddon.libcWindowsLseek64(fd.toInt(), offset.toLong().toString(), origin.toInt()) as String).toLong().toCLonglong()

public actual fun pipe(fds: MutPtr, psize: CUint, textmode: CInt): CInt =
    (windowsNapiAddon.libcWindowsPipe(fds.rawAddress.toString(), psize.toInt(), textmode.toInt()) as Int).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: CUint): CInt =
    (windowsNapiAddon.libcWindowsRead(fd.toInt(), buf.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun rmdir(path: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsRmdir(path.rawAddress.toString()) as Int).toCInt()

public actual fun unlink(c: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsUnlink(c.rawAddress.toString()) as Int).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: CUint): CInt =
    (windowsNapiAddon.libcWindowsWrite(fd.toInt(), buf.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun commit(fd: CInt): CInt =
    (windowsNapiAddon.libcWindowsCommit(fd.toInt()) as Int).toCInt()

public actual fun getOsfhandle(fd: CInt): IntptrT =
    (windowsNapiAddon.libcWindowsGetOsfhandle(fd.toInt()) as String).toLong().toIsize()

public actual fun openOsfhandle(osfhandle: IntptrT, flags: CInt): CInt =
    (windowsNapiAddon.libcWindowsOpenOsfhandle(osfhandle.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsSetlocale(category.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun wsetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsWsetlocale(category.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun alignedMalloc(size: SizeT, alignment: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsAlignedMalloc(size.toLong().toString(), alignment.toLong().toString()) as String).toLong())

public actual fun alignedFree(ptr: MutPtr) {
    windowsNapiAddon.libcWindowsAlignedFree(ptr.rawAddress.toString())
}

public actual fun alignedRealloc(memblock: MutPtr, size: SizeT, alignment: SizeT): MutPtr =
    MutPtr((windowsNapiAddon.libcWindowsAlignedRealloc(memblock.rawAddress.toString(), size.toLong().toString(), alignment.toLong().toString()) as String).toLong())

public actual fun putenv(envstring: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsPutenv(envstring.rawAddress.toString()) as Int).toCInt()

public actual fun wputenv(envstring: ConstPtr): CInt =
    (windowsNapiAddon.libcWindowsWputenv(envstring.rawAddress.toString()) as Int).toCInt()

public actual fun putenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    (windowsNapiAddon.libcWindowsPutenvS(envstring.rawAddress.toString(), valueString.rawAddress.toString()) as Int).toCInt()

public actual fun wputenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    (windowsNapiAddon.libcWindowsWputenvS(envstring.rawAddress.toString(), valueString.rawAddress.toString()) as Int).toCInt()

public actual fun listen(s: Socket, backlog: CInt): CInt =
    (windowsNapiAddon.libcWindowsListen(s.toLong().toString(), backlog.toInt()) as Int).toCInt()

public actual fun accept(s: Socket, addr: MutPtr, addrlen: MutPtr): Socket =
    (windowsNapiAddon.libcWindowsAccept(s.toLong().toString(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toULong().toUsize()

public actual fun bind(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    (windowsNapiAddon.libcWindowsBind(s.toLong().toString(), name.rawAddress.toString(), namelen.toInt()) as Int).toCInt()

public actual fun connect(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    (windowsNapiAddon.libcWindowsConnect(s.toLong().toString(), name.rawAddress.toString(), namelen.toInt()) as Int).toCInt()

public actual fun getpeername(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsGetpeername(s.toLong().toString(), name.rawAddress.toString(), nameln.rawAddress.toString()) as Int).toCInt()

public actual fun getsockname(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsGetsockname(s.toLong().toString(), name.rawAddress.toString(), nameln.rawAddress.toString()) as Int).toCInt()

public actual fun getsockopt(s: Socket, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsGetsockopt(s.toLong().toString(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()) as Int).toCInt()

public actual fun recvfrom(s: Socket, buf: MutPtr, len: CInt, flags: CInt, from: MutPtr, fromlen: MutPtr): CInt =
    (windowsNapiAddon.libcWindowsRecvfrom(s.toLong().toString(), buf.rawAddress.toString(), len.toInt(), flags.toInt(), from.rawAddress.toString(), fromlen.rawAddress.toString()) as Int).toCInt()

public actual fun sendto(s: Socket, buf: ConstPtr, len: CInt, flags: CInt, to: ConstPtr, tolen: CInt): CInt =
    (windowsNapiAddon.libcWindowsSendto(s.toLong().toString(), buf.rawAddress.toString(), len.toInt(), flags.toInt(), to.rawAddress.toString(), tolen.toInt()) as Int).toCInt()

public actual fun setsockopt(s: Socket, level: CInt, optname: CInt, optval: ConstPtr, optlen: CInt): CInt =
    (windowsNapiAddon.libcWindowsSetsockopt(s.toLong().toString(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.toInt()) as Int).toCInt()

public actual fun socket(af: CInt, socketType: CInt, protocol: CInt): Socket =
    (windowsNapiAddon.libcWindowsSocket(af.toInt(), socketType.toInt(), protocol.toInt()) as String).toULong().toUsize()
