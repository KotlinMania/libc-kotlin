@file:OptIn(ExperimentalUnsignedTypes::class)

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
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val unixNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual val IN6ADDR_LOOPBACK: In6Addr
    get() = In6Addr.typeLayout().readNative((unixNapiAddon.libcUnixGetIN6ADDRLOOPBACK() as String).toLong())

public actual val IN6ADDR_ANY: In6Addr
    get() = In6Addr.typeLayout().readNative((unixNapiAddon.libcUnixGetIN6ADDRANY() as String).toLong())

public actual fun isalnum(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsalnum(c) as Int)

public actual fun isalpha(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsalpha(c) as Int)

public actual fun iscntrl(c: CInt): CInt =
    (unixNapiAddon.libcUnixIscntrl(c) as Int)

public actual fun isdigit(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsdigit(c) as Int)

public actual fun isgraph(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsgraph(c) as Int)

public actual fun islower(c: CInt): CInt =
    (unixNapiAddon.libcUnixIslower(c) as Int)

public actual fun isprint(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsprint(c) as Int)

public actual fun ispunct(c: CInt): CInt =
    (unixNapiAddon.libcUnixIspunct(c) as Int)

public actual fun isspace(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsspace(c) as Int)

public actual fun isupper(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsupper(c) as Int)

public actual fun isxdigit(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsxdigit(c) as Int)

public actual fun isblank(c: CInt): CInt =
    (unixNapiAddon.libcUnixIsblank(c) as Int)

public actual fun tolower(c: CInt): CInt =
    (unixNapiAddon.libcUnixTolower(c) as Int)

public actual fun toupper(c: CInt): CInt =
    (unixNapiAddon.libcUnixToupper(c) as Int)

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    unixNapiAddon.libcUnixQsort(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun bsearch(key: ConstPtr, base: ConstPtr, num: SizeT, size: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixNapiAddon.libcUnixBsearch(key.rawAddress.toString(), base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixFopen(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixFreopen(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun fflush(file: MutPtr): CInt =
    (unixNapiAddon.libcUnixFflush(file.rawAddress.toString()) as Int)

public actual fun fclose(file: MutPtr): CInt =
    (unixNapiAddon.libcUnixFclose(file.rawAddress.toString()) as Int)

public actual fun remove(filename: ConstPtr): CInt =
    (unixNapiAddon.libcUnixRemove(filename.rawAddress.toString()) as Int)

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    (unixNapiAddon.libcUnixRename(oldname.rawAddress.toString(), newname.rawAddress.toString()) as Int)

public actual fun tmpfile(): MutPtr =
    MutPtr((unixNapiAddon.libcUnixTmpfile() as String).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    (unixNapiAddon.libcUnixSetvbuf(stream.rawAddress.toString(), buffer.rawAddress.toString(), mode, size.toLong().toString()) as Int)

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    unixNapiAddon.libcUnixSetbuf(stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    (unixNapiAddon.libcUnixGetchar() as Int)

public actual fun putchar(c: CInt): CInt =
    (unixNapiAddon.libcUnixPutchar(c) as Int)

public actual fun fgetc(stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixFgetc(stream.rawAddress.toString()) as Int)

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixFgets(buf.rawAddress.toString(), n, stream.rawAddress.toString()) as String).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixFputc(c, stream.rawAddress.toString()) as Int)

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixFputs(s.rawAddress.toString(), stream.rawAddress.toString()) as Int)

public actual fun puts(s: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPuts(s.rawAddress.toString()) as Int)

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixUngetc(c, stream.rawAddress.toString()) as Int)

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (unixNapiAddon.libcUnixFread(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (unixNapiAddon.libcUnixFwrite(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    (unixNapiAddon.libcUnixFseek(stream.rawAddress.toString(), offset.toString(), whence) as Int)

public actual fun ftell(stream: MutPtr): CLong =
    (unixNapiAddon.libcUnixFtell(stream.rawAddress.toString()) as String).toLong()

public actual fun rewind(stream: MutPtr) {
    unixNapiAddon.libcUnixRewind(stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    (unixNapiAddon.libcUnixFgetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int)

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    (unixNapiAddon.libcUnixFsetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int)

public actual fun feof(stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixFeof(stream.rawAddress.toString()) as Int)

public actual fun ferror(stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixFerror(stream.rawAddress.toString()) as Int)

public actual fun clearerr(stream: MutPtr) {
    unixNapiAddon.libcUnixClearerr(stream.rawAddress.toString())
}

public actual fun perror(s: ConstPtr) {
    unixNapiAddon.libcUnixPerror(s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    (unixNapiAddon.libcUnixAtof(s.rawAddress.toString()) as Double)

public actual fun atoi(s: ConstPtr): CInt =
    (unixNapiAddon.libcUnixAtoi(s.rawAddress.toString()) as Int)

public actual fun atol(s: ConstPtr): CLong =
    (unixNapiAddon.libcUnixAtol(s.rawAddress.toString()) as String).toLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    (unixNapiAddon.libcUnixAtoll(s.rawAddress.toString()) as String).toLong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    (unixNapiAddon.libcUnixStrtod(s.rawAddress.toString(), endp.rawAddress.toString()) as Double)

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    (unixNapiAddon.libcUnixStrtof(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    (unixNapiAddon.libcUnixStrtol(s.rawAddress.toString(), endp.rawAddress.toString(), base) as String).toLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    (unixNapiAddon.libcUnixStrtoll(s.rawAddress.toString(), endp.rawAddress.toString(), base) as String).toLong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    (unixNapiAddon.libcUnixStrtoul(s.rawAddress.toString(), endp.rawAddress.toString(), base) as String).toULong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    (unixNapiAddon.libcUnixStrtoull(s.rawAddress.toString(), endp.rawAddress.toString(), base) as String).toULong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixCalloc(nobj.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMalloc(size.toLong().toString()) as String).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixRealloc(p.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun free(p: MutPtr) {
    unixNapiAddon.libcUnixFree(p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    unixNapiAddon.libcUnixAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    unixNapiAddon.libcUnixExit(status)
    kmAbort()
}

public actual fun system(s: ConstPtr): CInt =
    (unixNapiAddon.libcUnixSystem(s.rawAddress.toString()) as Int)

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetenv(s.rawAddress.toString()) as String).toLong())

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrcpy(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrncpy(dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun stpcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStpcpy(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrcat(s.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrncat(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    (unixNapiAddon.libcUnixStrcmp(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int)

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (unixNapiAddon.libcUnixStrncmp(cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int)

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    (unixNapiAddon.libcUnixStrcoll(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int)

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrchr(cs.rawAddress.toString(), c) as String).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrrchr(cs.rawAddress.toString(), c) as String).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (unixNapiAddon.libcUnixStrspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (unixNapiAddon.libcUnixStrcspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrdup(cs.rawAddress.toString()) as String).toLong())

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrndup(cs.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrpbrk(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrstr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    (unixNapiAddon.libcUnixStrcasecmp(s1.rawAddress.toString(), s2.rawAddress.toString()) as Int)

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    (unixNapiAddon.libcUnixStrncasecmp(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()) as Int)

public actual fun strlen(cs: ConstPtr): SizeT =
    (unixNapiAddon.libcUnixStrlen(cs.rawAddress.toString()) as String).toULong()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    (unixNapiAddon.libcUnixStrnlen(cs.rawAddress.toString(), maxlen.toLong().toString()) as String).toULong()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrerror(n) as String).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrtok(s.rawAddress.toString(), t.rawAddress.toString()) as String).toLong())

public actual fun strtokR(s: MutPtr, t: ConstPtr, p: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrtokR(s.rawAddress.toString(), t.rawAddress.toString(), p.rawAddress.toString()) as String).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    (unixNapiAddon.libcUnixStrxfrm(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toULong()

public actual fun strsignal(sig: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrsignal(sig) as String).toLong())

public actual fun wcslen(buf: ConstPtr): SizeT =
    (unixNapiAddon.libcUnixWcslen(buf.rawAddress.toString()) as String).toULong()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    (unixNapiAddon.libcUnixWcstombs(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toULong()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMemchr(cx.rawAddress.toString(), c, n.toLong().toString()) as String).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixWmemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (unixNapiAddon.libcUnixMemcmp(cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int)

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMemset(dest.rawAddress.toString(), c, n.toLong().toString()) as String).toLong())

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMemccpy(dest.rawAddress.toString(), src.rawAddress.toString(), c, n.toLong().toString()) as String).toLong())

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetpwnam(name.rawAddress.toString()) as String).toLong())

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetpwuid(uid.toInt()) as String).toLong())

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixFprintf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixSnprintf(s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixSprintf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixFscanf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixScanf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixSscanf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun getcharUnlocked(): CInt =
    (unixNapiAddon.libcUnixGetcharUnlocked() as Int)

public actual fun putcharUnlocked(c: CInt): CInt =
    (unixNapiAddon.libcUnixPutcharUnlocked(c) as Int)

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    (unixNapiAddon.libcUnixSocket(domain, ty, protocol) as Int)

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    (unixNapiAddon.libcUnixConnect(socket, address.rawAddress.toString(), len.toInt()) as Int)

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    (unixNapiAddon.libcUnixListen(socket, backlog) as Int)

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (unixNapiAddon.libcUnixAccept(socket, address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int)

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (unixNapiAddon.libcUnixGetpeername(socket, address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int)

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (unixNapiAddon.libcUnixGetsockname(socket, address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int)

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    (unixNapiAddon.libcUnixSetsockopt(socket, level, name, value.rawAddress.toString(), optionLen.toInt()) as Int)

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    (unixNapiAddon.libcUnixSocketpair(domain, type, protocol, socketVector.rawAddress.toString()) as Int)

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    (unixNapiAddon.libcUnixSendto(socket, buf.rawAddress.toString(), len.toLong().toString(), flags, addr.rawAddress.toString(), addrlen.toInt()) as String).toLong()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    (unixNapiAddon.libcUnixShutdown(socket, how) as Int)

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    (unixNapiAddon.libcUnixChmod(path.rawAddress.toString(), mode.toInt()) as Int)

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    (unixNapiAddon.libcUnixFchmod(fd, mode.toInt()) as Int)

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    (unixNapiAddon.libcUnixFstat(fildes, buf.rawAddress.toString()) as Int)

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    (unixNapiAddon.libcUnixMkdir(path.rawAddress.toString(), mode.toInt()) as Int)

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    (unixNapiAddon.libcUnixStat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun pclose(stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixPclose(stream.rawAddress.toString()) as Int)

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixFdopen(fd, mode.rawAddress.toString()) as String).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    (unixNapiAddon.libcUnixFileno(stream.rawAddress.toString()) as Int)

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixOpen(path.rawAddress.toString(), oflag, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    (unixNapiAddon.libcUnixCreat(path.rawAddress.toString(), mode.toInt()) as Int)

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixFcntl(fd, cmd, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixOpendir(dirname.rawAddress.toString()) as String).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixReaddir(dirp.rawAddress.toString()) as String).toLong())

public actual fun closedir(dirp: MutPtr): CInt =
    (unixNapiAddon.libcUnixClosedir(dirp.rawAddress.toString()) as Int)

public actual fun rewinddir(dirp: MutPtr) {
    unixNapiAddon.libcUnixRewinddir(dirp.rawAddress.toString())
}

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    (unixNapiAddon.libcUnixFchmodat(dirfd, pathname.rawAddress.toString(), mode.toInt(), flags) as Int)

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    (unixNapiAddon.libcUnixFchown(fd, owner.toInt(), group.toInt()) as Int)

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    (unixNapiAddon.libcUnixFchownat(dirfd, pathname.rawAddress.toString(), owner.toInt(), group.toInt(), flags) as Int)

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (unixNapiAddon.libcUnixFstatat(dirfd, pathname.rawAddress.toString(), buf.rawAddress.toString(), flags) as Int)

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    (unixNapiAddon.libcUnixLinkat(olddirfd, oldpath.rawAddress.toString(), newdirfd, newpath.rawAddress.toString(), flags) as Int)

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    (unixNapiAddon.libcUnixRenameat(olddirfd, oldpath.rawAddress.toString(), newdirfd, newpath.rawAddress.toString()) as Int)

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    (unixNapiAddon.libcUnixSymlinkat(target.rawAddress.toString(), newdirfd, linkpath.rawAddress.toString()) as Int)

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    (unixNapiAddon.libcUnixUnlinkat(dirfd, pathname.rawAddress.toString(), flags) as Int)

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    (unixNapiAddon.libcUnixAccess(path.rawAddress.toString(), amode) as Int)

public actual fun alarm(seconds: CUint): CUint =
    (unixNapiAddon.libcUnixAlarm(seconds.toInt()) as Int).toUInt()

public actual fun chdir(dir: ConstPtr): CInt =
    (unixNapiAddon.libcUnixChdir(dir.rawAddress.toString()) as Int)

public actual fun fchdir(dirfd: CInt): CInt =
    (unixNapiAddon.libcUnixFchdir(dirfd) as Int)

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    (unixNapiAddon.libcUnixChown(path.rawAddress.toString(), uid.toInt(), gid.toInt()) as Int)

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    (unixNapiAddon.libcUnixLchown(path.rawAddress.toString(), uid.toInt(), gid.toInt()) as Int)

public actual fun close(fd: CInt): CInt =
    (unixNapiAddon.libcUnixClose(fd) as Int)

public actual fun dup(fd: CInt): CInt =
    (unixNapiAddon.libcUnixDup(fd) as Int)

public actual fun dup2(src: CInt, dst: CInt): CInt =
    (unixNapiAddon.libcUnixDup2(src, dst) as Int)

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixExecl(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixExecle(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixExeclp(file.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    (unixNapiAddon.libcUnixExecv(prog.rawAddress.toString(), argv.rawAddress.toString()) as Int)

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixNapiAddon.libcUnixExecve(prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    (unixNapiAddon.libcUnixExecvp(c.rawAddress.toString(), argv.rawAddress.toString()) as Int)

public actual fun fork(): PidT =
    (unixNapiAddon.libcUnixFork() as Int)

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    (unixNapiAddon.libcUnixFpathconf(filedes, name) as String).toLong()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetcwd(buf.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun getegid(): GidT =
    (unixNapiAddon.libcUnixGetegid() as Int).toUInt()

public actual fun geteuid(): UidT =
    (unixNapiAddon.libcUnixGeteuid() as Int).toUInt()

public actual fun getgid(): GidT =
    (unixNapiAddon.libcUnixGetgid() as Int).toUInt()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    (unixNapiAddon.libcUnixGetgroups(ngroupsMax, groups.rawAddress.toString()) as Int)

public actual fun getlogin(): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetlogin() as String).toLong())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    (unixNapiAddon.libcUnixGetopt(argc, argv.rawAddress.toString(), optstr.rawAddress.toString()) as Int)

public actual fun getpgid(pid: PidT): PidT =
    (unixNapiAddon.libcUnixGetpgid(pid) as Int)

public actual fun getpgrp(): PidT =
    (unixNapiAddon.libcUnixGetpgrp() as Int)

public actual fun getpid(): PidT =
    (unixNapiAddon.libcUnixGetpid() as Int)

public actual fun getppid(): PidT =
    (unixNapiAddon.libcUnixGetppid() as Int)

public actual fun getuid(): UidT =
    (unixNapiAddon.libcUnixGetuid() as Int).toUInt()

public actual fun isatty(fd: CInt): CInt =
    (unixNapiAddon.libcUnixIsatty(fd) as Int)

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    (unixNapiAddon.libcUnixLink(src.rawAddress.toString(), dst.rawAddress.toString()) as Int)

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    (unixNapiAddon.libcUnixLseek(fd, offset.toString(), whence) as String).toLong()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    (unixNapiAddon.libcUnixPathconf(path.rawAddress.toString(), name) as String).toLong()

public actual fun pipe(fds: MutPtr): CInt =
    (unixNapiAddon.libcUnixPipe(fds.rawAddress.toString()) as Int)

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    (unixNapiAddon.libcUnixPosixMemalign(memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()) as Int)

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixAlignedAlloc(alignment.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    (unixNapiAddon.libcUnixRead(fd, buf.rawAddress.toString(), count.toLong().toString()) as String).toLong()

public actual fun rmdir(path: ConstPtr): CInt =
    (unixNapiAddon.libcUnixRmdir(path.rawAddress.toString()) as Int)

public actual fun seteuid(uid: UidT): CInt =
    (unixNapiAddon.libcUnixSeteuid(uid.toInt()) as Int)

public actual fun setegid(gid: GidT): CInt =
    (unixNapiAddon.libcUnixSetegid(gid.toInt()) as Int)

public actual fun setgid(gid: GidT): CInt =
    (unixNapiAddon.libcUnixSetgid(gid.toInt()) as Int)

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    (unixNapiAddon.libcUnixSetpgid(pid, pgid) as Int)

public actual fun setsid(): PidT =
    (unixNapiAddon.libcUnixSetsid() as Int)

public actual fun setuid(uid: UidT): CInt =
    (unixNapiAddon.libcUnixSetuid(uid.toInt()) as Int)

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    (unixNapiAddon.libcUnixSetreuid(ruid.toInt(), euid.toInt()) as Int)

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    (unixNapiAddon.libcUnixSetregid(rgid.toInt(), egid.toInt()) as Int)

public actual fun sleep(secs: CUint): CUint =
    (unixNapiAddon.libcUnixSleep(secs.toInt()) as Int).toUInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixNapiAddon.libcUnixNanosleep(rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int)

public actual fun tcgetpgrp(fd: CInt): PidT =
    (unixNapiAddon.libcUnixTcgetpgrp(fd) as Int)

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    (unixNapiAddon.libcUnixTcsetpgrp(fd, pgrp) as Int)

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixTtyname(fd) as String).toLong())

public actual fun ttynameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixNapiAddon.libcUnixTtynameR(fd, buf.rawAddress.toString(), buflen.toLong().toString()) as Int)

public actual fun unlink(c: ConstPtr): CInt =
    (unixNapiAddon.libcUnixUnlink(c.rawAddress.toString()) as Int)

public actual fun wait(status: MutPtr): PidT =
    (unixNapiAddon.libcUnixWait(status.rawAddress.toString()) as Int)

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    (unixNapiAddon.libcUnixWaitpid(pid, status.rawAddress.toString(), options) as Int)

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    (unixNapiAddon.libcUnixWrite(fd, buf.rawAddress.toString(), count.toLong().toString()) as String).toLong()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    (unixNapiAddon.libcUnixPread(fd, buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    (unixNapiAddon.libcUnixPwrite(fd, buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong()

public actual fun umask(mask: ModeT): ModeT =
    (unixNapiAddon.libcUnixUmask(mask.toInt()) as Int).toUInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    (unixNapiAddon.libcUnixUtime(file.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun kill(pid: PidT, sig: CInt): CInt =
    (unixNapiAddon.libcUnixKill(pid, sig) as Int)

public actual fun killpg(pgrp: PidT, sig: CInt): CInt =
    (unixNapiAddon.libcUnixKillpg(pgrp, sig) as Int)

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    (unixNapiAddon.libcUnixMlock(addr.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    (unixNapiAddon.libcUnixMunlock(addr.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun mlockall(flags: CInt): CInt =
    (unixNapiAddon.libcUnixMlockall(flags) as Int)

public actual fun munlockall(): CInt =
    (unixNapiAddon.libcUnixMunlockall() as Int)

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMmap(addr.rawAddress.toString(), len.toLong().toString(), prot, flags, fd, offset.toString()) as String).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    (unixNapiAddon.libcUnixMunmap(addr.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    (unixNapiAddon.libcUnixIfNametoindex(ifname.rawAddress.toString()) as Int).toUInt()

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixIfIndextoname(ifindex.toInt(), ifname.rawAddress.toString()) as String).toLong())

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    (unixNapiAddon.libcUnixLstat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun fsync(fd: CInt): CInt =
    (unixNapiAddon.libcUnixFsync(fd) as Int)

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    (unixNapiAddon.libcUnixSetenv(name.rawAddress.toString(), value.rawAddress.toString(), overwrite) as Int)

public actual fun unsetenv(name: ConstPtr): CInt =
    (unixNapiAddon.libcUnixUnsetenv(name.rawAddress.toString()) as Int)

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    (unixNapiAddon.libcUnixSymlink(path1.rawAddress.toString(), path2.rawAddress.toString()) as Int)

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    (unixNapiAddon.libcUnixTruncate(path.rawAddress.toString(), length.toString()) as Int)

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    (unixNapiAddon.libcUnixFtruncate(fd, length.toString()) as Int)

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    (unixNapiAddon.libcUnixSignal(signum, handler.toLong().toString()) as String).toULong()

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    (unixNapiAddon.libcUnixGetrusage(resource, usage.rawAddress.toString()) as Int)

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixRealpath(pathname.rawAddress.toString(), resolved.rawAddress.toString()) as String).toLong())

public actual fun times(buf: MutPtr): ClockT =
    (unixNapiAddon.libcUnixTimes(buf.rawAddress.toString()) as String).toLong()

public actual fun pthreadSelf(): PthreadT =
    (unixNapiAddon.libcUnixPthreadSelf() as String).toULong()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    (unixNapiAddon.libcUnixPthreadEqual(t1.toLong().toString(), t2.toLong().toString()) as Int)

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadJoin(native.toLong().toString(), value.rawAddress.toString()) as Int)

public actual fun pthreadExit(value: MutPtr): Nothing {
    unixNapiAddon.libcUnixPthreadExit(value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadAttrInit(attr.rawAddress.toString()) as Int)

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadAttrDestroy(attr.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadAttrGetstacksize(attr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int)

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    (unixNapiAddon.libcUnixPthreadAttrSetstacksize(attr.rawAddress.toString(), stackSize.toLong().toString()) as Int)

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    (unixNapiAddon.libcUnixPthreadAttrSetdetachstate(attr.rawAddress.toString(), state) as Int)

public actual fun pthreadDetach(thread: PthreadT): CInt =
    (unixNapiAddon.libcUnixPthreadDetach(thread.toLong().toString()) as Int)

public actual fun schedYield(): CInt =
    (unixNapiAddon.libcUnixSchedYield() as Int)

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    (unixNapiAddon.libcUnixPthreadKeyCreate(key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()) as Int)

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    (unixNapiAddon.libcUnixPthreadKeyDelete(key.toInt()) as Int)

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixPthreadGetspecific(key.toInt()) as String).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPthreadSetspecific(key.toInt(), value.rawAddress.toString()) as Int)

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexDestroy(lock.rawAddress.toString()) as Int)

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexLock(lock.rawAddress.toString()) as Int)

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexTrylock(lock.rawAddress.toString()) as Int)

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexUnlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexattrInit(attr.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadMutexattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    (unixNapiAddon.libcUnixPthreadMutexattrSettype(attr.rawAddress.toString(), type) as Int)

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondInit(cond.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondWait(cond.rawAddress.toString(), lock.rawAddress.toString()) as Int)

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondTimedwait(cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int)

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondSignal(cond.rawAddress.toString()) as Int)

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondBroadcast(cond.rawAddress.toString()) as Int)

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondDestroy(cond.rawAddress.toString()) as Int)

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondattrInit(attr.rawAddress.toString()) as Int)

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadCondattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockDestroy(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockRdlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockTryrdlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockWrlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockTrywrlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockUnlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockattrInit(attr.rawAddress.toString()) as Int)

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    (unixNapiAddon.libcUnixPthreadRwlockattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    (unixNapiAddon.libcUnixGetsockopt(sockfd, level, optname, optval.rawAddress.toString(), optlen.rawAddress.toString()) as Int)

public actual fun raise(signum: CInt): CInt =
    (unixNapiAddon.libcUnixRaise(signum) as Int)

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    (unixNapiAddon.libcUnixUtimes(filename.rawAddress.toString(), times.rawAddress.toString()) as Int)

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixDlopen(filename.rawAddress.toString(), flag) as String).toLong())

public actual fun dlerror(): MutPtr =
    MutPtr((unixNapiAddon.libcUnixDlerror() as String).toLong())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixDlsym(handle.rawAddress.toString(), symbol.rawAddress.toString()) as String).toLong())

public actual fun dlclose(handle: MutPtr): CInt =
    (unixNapiAddon.libcUnixDlclose(handle.rawAddress.toString()) as Int)

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    (unixNapiAddon.libcUnixGetaddrinfo(node.rawAddress.toString(), service.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()) as Int)

public actual fun freeaddrinfo(res: MutPtr) {
    unixNapiAddon.libcUnixFreeaddrinfo(res.rawAddress.toString())
}

public actual fun hstrerror(errcode: CInt): ConstPtr =
    ConstPtr((unixNapiAddon.libcUnixHstrerror(errcode) as String).toLong())

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr((unixNapiAddon.libcUnixGaiStrerror(errcode) as String).toLong())

public actual fun resInit(): CInt =
    (unixNapiAddon.libcUnixResInit() as Int)

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGmtimeR(timeP.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixLocaltimeR(timeP.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun mktime(tm: MutPtr): TimeT =
    (unixNapiAddon.libcUnixMktime(tm.rawAddress.toString()) as String).toLong()

public actual fun time(time: MutPtr): TimeT =
    (unixNapiAddon.libcUnixTime(time.rawAddress.toString()) as String).toLong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGmtime(timeP.rawAddress.toString()) as String).toLong())

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixLocaltime(timeP.rawAddress.toString()) as String).toLong())

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    (unixNapiAddon.libcUnixDifftime(time1.toString(), time0.toString()) as Double)

public actual fun timegm(tm: MutPtr): TimeT =
    (unixNapiAddon.libcUnixTimegm(tm.rawAddress.toString()) as String).toLong()

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixNapiAddon.libcUnixMknod(pathname.rawAddress.toString(), mode.toInt(), dev) as Int)

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    (unixNapiAddon.libcUnixGethostname(name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun endservent() {
    unixNapiAddon.libcUnixEndservent()
}

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetservbyname(name.rawAddress.toString(), proto.rawAddress.toString()) as String).toLong())

public actual fun getservbyport(port: CInt, proto: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetservbyport(port, proto.rawAddress.toString()) as String).toLong())

public actual fun getservent(): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetservent() as String).toLong())

public actual fun setservent(stayopen: CInt) {
    unixNapiAddon.libcUnixSetservent(stayopen)
}

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetprotobyname(name.rawAddress.toString()) as String).toLong())

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixGetprotobynumber(proto) as String).toLong())

public actual fun chroot(name: ConstPtr): CInt =
    (unixNapiAddon.libcUnixChroot(name.rawAddress.toString()) as Int)

public actual fun usleep(secs: CUint): CInt =
    (unixNapiAddon.libcUnixUsleep(secs.toInt()) as Int)

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    (unixNapiAddon.libcUnixSend(socket, buf.rawAddress.toString(), len.toLong().toString(), flags) as String).toLong()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    (unixNapiAddon.libcUnixRecv(socket, buf.rawAddress.toString(), len.toLong().toString(), flags) as String).toLong()

public actual fun putenv(string: MutPtr): CInt =
    (unixNapiAddon.libcUnixPutenv(string.rawAddress.toString()) as Int)

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    (unixNapiAddon.libcUnixPoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout) as Int)

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    (unixNapiAddon.libcUnixSelect(nfds, readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixSetlocale(category, locale.rawAddress.toString()) as String).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr((unixNapiAddon.libcUnixLocaleconv() as String).toLong())

public actual fun semWait(sem: MutPtr): CInt =
    (unixNapiAddon.libcUnixSemWait(sem.rawAddress.toString()) as Int)

public actual fun semTrywait(sem: MutPtr): CInt =
    (unixNapiAddon.libcUnixSemTrywait(sem.rawAddress.toString()) as Int)

public actual fun semPost(sem: MutPtr): CInt =
    (unixNapiAddon.libcUnixSemPost(sem.rawAddress.toString()) as Int)

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixNapiAddon.libcUnixStatvfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    (unixNapiAddon.libcUnixFstatvfs(fd, buf.rawAddress.toString()) as Int)

public actual fun sigemptyset(set: MutPtr): CInt =
    (unixNapiAddon.libcUnixSigemptyset(set.rawAddress.toString()) as Int)

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    (unixNapiAddon.libcUnixSigaddset(set.rawAddress.toString(), signum) as Int)

public actual fun sigfillset(set: MutPtr): CInt =
    (unixNapiAddon.libcUnixSigfillset(set.rawAddress.toString()) as Int)

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    (unixNapiAddon.libcUnixSigdelset(set.rawAddress.toString(), signum) as Int)

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    (unixNapiAddon.libcUnixSigismember(set.rawAddress.toString(), signum) as Int)

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNapiAddon.libcUnixSigprocmask(how, set.rawAddress.toString(), oldset.rawAddress.toString()) as Int)

public actual fun sigpending(set: MutPtr): CInt =
    (unixNapiAddon.libcUnixSigpending(set.rawAddress.toString()) as Int)

public actual fun sysconf(name: CInt): CLong =
    (unixNapiAddon.libcUnixSysconf(name) as String).toLong()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    (unixNapiAddon.libcUnixMkfifo(path.rawAddress.toString(), mode.toInt()) as Int)

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    (unixNapiAddon.libcUnixFseeko(stream.rawAddress.toString(), offset.toString(), whence) as Int)

public actual fun ftello(stream: MutPtr): OffT =
    (unixNapiAddon.libcUnixFtello(stream.rawAddress.toString()) as String).toLong()

public actual fun tcdrain(fd: CInt): CInt =
    (unixNapiAddon.libcUnixTcdrain(fd) as Int)

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    (unixNapiAddon.libcUnixCfgetispeed(termios.rawAddress.toString()) as String).toULong()

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    (unixNapiAddon.libcUnixCfgetospeed(termios.rawAddress.toString()) as String).toULong()

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    (unixNapiAddon.libcUnixCfsetispeed(termios.rawAddress.toString(), speed.toLong().toString()) as Int)

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    (unixNapiAddon.libcUnixCfsetospeed(termios.rawAddress.toString(), speed.toLong().toString()) as Int)

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    (unixNapiAddon.libcUnixTcgetattr(fd, termios.rawAddress.toString()) as Int)

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    (unixNapiAddon.libcUnixTcsetattr(fd, optionalActions, termios.rawAddress.toString()) as Int)

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    (unixNapiAddon.libcUnixTcflow(fd, action) as Int)

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    (unixNapiAddon.libcUnixTcflush(fd, action) as Int)

public actual fun tcgetsid(fd: CInt): PidT =
    (unixNapiAddon.libcUnixTcgetsid(fd) as Int)

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    (unixNapiAddon.libcUnixTcsendbreak(fd, duration) as Int)

public actual fun mkstemp(template: MutPtr): CInt =
    (unixNapiAddon.libcUnixMkstemp(template.rawAddress.toString()) as Int)

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixMkdtemp(template.rawAddress.toString()) as String).toLong())

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixTmpnam(ptr.rawAddress.toString()) as String).toLong())

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    unixNapiAddon.libcUnixOpenlog(ident.rawAddress.toString(), logopt, facility)
}

public actual fun closelog() {
    unixNapiAddon.libcUnixCloselog()
}

public actual fun setlogmask(maskpri: CInt): CInt =
    (unixNapiAddon.libcUnixSetlogmask(maskpri) as Int)

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    unixNapiAddon.libcUnixSyslog(priority, message.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun nice(incr: CInt): CInt =
    (unixNapiAddon.libcUnixNice(incr) as Int)

public actual fun grantpt(fd: CInt): CInt =
    (unixNapiAddon.libcUnixGrantpt(fd) as Int)

public actual fun posixOpenpt(flags: CInt): CInt =
    (unixNapiAddon.libcUnixPosixOpenpt(flags) as Int)

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixPtsname(fd) as String).toLong())

public actual fun unlockpt(fd: CInt): CInt =
    (unixNapiAddon.libcUnixUnlockpt(fd) as Int)

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStrcasestr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    (unixNapiAddon.libcUnixGetline(lineptr.rawAddress.toString(), n.rawAddress.toString(), stream.rawAddress.toString()) as String).toLong()

public actual fun lockf(fd: CInt, cmd: CInt, len: OffT): CInt =
    (unixNapiAddon.libcUnixLockf(fd, cmd, len.toString()) as Int)

public actual fun adjtime(delta: ConstPtr, olddelta: MutPtr): CInt =
    (unixNapiAddon.libcUnixAdjtime(delta.rawAddress.toString(), olddelta.rawAddress.toString()) as Int)

public actual fun stpncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixNapiAddon.libcUnixStpncpy(dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun sigqueue(pid: PidT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.TYPE_LAYOUT
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = (unixNapiAddon.libcUnixSigqueue(pid, sig, valueAddr.toString()) as Int)
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    (unixNapiAddon.libcUnixConfstr(name, buf.rawAddress.toString(), len.toLong().toString()) as String).toULong()

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    (unixNapiAddon.libcUnixDladdr(addr.rawAddress.toString(), info.rawAddress.toString()) as Int)

public actual fun flock(fd: CInt, operation: CInt): CInt =
    (unixNapiAddon.libcUnixFlock(fd, operation) as Int)

public actual fun openWmemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixOpenWmemstream(ptr.rawAddress.toString(), sizeloc.rawAddress.toString()) as String).toLong())

public actual fun getsid(pid: PidT): PidT =
    (unixNapiAddon.libcUnixGetsid(pid) as Int)

public actual fun pause(): CInt =
    (unixNapiAddon.libcUnixPause() as Int)

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixNapiAddon.libcUnixMkdirat(dirfd, pathname.rawAddress.toString(), mode.toInt()) as Int)

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    (unixNapiAddon.libcUnixOpenat(dirfd, pathname.rawAddress.toString(), flags, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr((unixNapiAddon.libcUnixFdopendir(fd) as String).toLong())

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    (unixNapiAddon.libcUnixReaddirR(dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()) as Int)

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    (unixNapiAddon.libcUnixReadlinkat(dirfd, pathname.rawAddress.toString(), buf.rawAddress.toString(), bufsiz.toLong().toString()) as String).toLong()

public actual fun fmemopen(buf: MutPtr, size: SizeT, mode: ConstPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixFmemopen(buf.rawAddress.toString(), size.toLong().toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun openMemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr((unixNapiAddon.libcUnixOpenMemstream(ptr.rawAddress.toString(), sizeloc.rawAddress.toString()) as String).toLong())

public actual fun atexit(cb: CFnPtr): CInt =
    (unixNapiAddon.libcUnixAtexit(cb.rawAddress.toString()) as Int)

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    (unixNapiAddon.libcUnixSigaction(signum, act.rawAddress.toString(), oldact.rawAddress.toString()) as Int)

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    (unixNapiAddon.libcUnixReadlink(path.rawAddress.toString(), buf.rawAddress.toString(), bufsz.toLong().toString()) as String).toLong()

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixNapiAddon.libcUnixPselect(nfds, readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int)

public actual fun cfmakeraw(termios: MutPtr) {
    unixNapiAddon.libcUnixCfmakeraw(termios.rawAddress.toString())
}

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    (unixNapiAddon.libcUnixCfsetspeed(termios.rawAddress.toString(), speed.toLong().toString()) as Int)

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    (unixNapiAddon.libcUnixFnmatch(pattern.rawAddress.toString(), name.rawAddress.toString(), flags) as Int)
