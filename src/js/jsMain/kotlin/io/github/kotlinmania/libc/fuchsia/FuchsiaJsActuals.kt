@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.fuchsia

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

private val fuchsiaNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun isalnum(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsalnum(c.toInt()) as Int).toCInt()

public actual fun isalpha(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsalpha(c.toInt()) as Int).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIscntrl(c.toInt()) as Int).toCInt()

public actual fun isdigit(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsdigit(c.toInt()) as Int).toCInt()

public actual fun isgraph(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsgraph(c.toInt()) as Int).toCInt()

public actual fun islower(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIslower(c.toInt()) as Int).toCInt()

public actual fun isprint(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsprint(c.toInt()) as Int).toCInt()

public actual fun ispunct(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIspunct(c.toInt()) as Int).toCInt()

public actual fun isspace(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsspace(c.toInt()) as Int).toCInt()

public actual fun isupper(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsupper(c.toInt()) as Int).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsxdigit(c.toInt()) as Int).toCInt()

public actual fun isblank(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsblank(c.toInt()) as Int).toCInt()

public actual fun tolower(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTolower(c.toInt()) as Int).toCInt()

public actual fun toupper(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaToupper(c.toInt()) as Int).toCInt()

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaFopen(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaFreopen(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun fflush(file: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFflush(file.rawAddress.toString()) as Int).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFclose(file.rawAddress.toString()) as Int).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRemove(filename.rawAddress.toString()) as Int).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRename(oldname.rawAddress.toString(), newname.rawAddress.toString()) as Int).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaTmpfile() as String).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetvbuf(stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()) as Int).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaSetbuf(stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetchar() as Int).toCInt()

public actual fun putchar(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPutchar(c.toInt()) as Int).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFgetc(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaFgets(buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()) as String).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFputc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFputs(s.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPuts(s.rawAddress.toString()) as Int).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUngetc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaFread(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaFwrite(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFseek(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    (fuchsiaNapiAddon.libcFuchsiaFtell(stream.rawAddress.toString()) as String).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaRewind(stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFgetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFsetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFeof(stream.rawAddress.toString()) as Int).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFerror(stream.rawAddress.toString()) as Int).toCInt()

public actual fun perror(s: ConstPtr) {
    fuchsiaNapiAddon.libcFuchsiaPerror(s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    (fuchsiaNapiAddon.libcFuchsiaAtof(s.rawAddress.toString()) as Double).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAtoi(s.rawAddress.toString()) as Int).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    (fuchsiaNapiAddon.libcFuchsiaAtol(s.rawAddress.toString()) as String).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    (fuchsiaNapiAddon.libcFuchsiaAtoll(s.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    (fuchsiaNapiAddon.libcFuchsiaStrtod(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    (fuchsiaNapiAddon.libcFuchsiaStrtof(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    (fuchsiaNapiAddon.libcFuchsiaStrtol(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    (fuchsiaNapiAddon.libcFuchsiaStrtoll(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    (fuchsiaNapiAddon.libcFuchsiaStrtoul(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    (fuchsiaNapiAddon.libcFuchsiaStrtoull(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaCalloc(nobj.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMalloc(size.toLong().toString()) as String).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaRealloc(p.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun free(p: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaFree(p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    fuchsiaNapiAddon.libcFuchsiaAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    fuchsiaNapiAddon.libcFuchsiaExit(status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAtexit(cb.rawAddress.toString()) as Int).toCInt()

public actual fun system(s: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSystem(s.rawAddress.toString()) as Int).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetenv(s.rawAddress.toString()) as String).toLong())

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrcpy(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrncpy(dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrcat(s.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrncat(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStrcmp(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStrncmp(cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStrcoll(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaStrspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaStrcspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrdup(cs.rawAddress.toString()) as String).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrpbrk(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrstr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strlen(cs: ConstPtr): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaStrlen(cs.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaStrnlen(cs.rawAddress.toString(), maxlen.toLong().toString()) as String).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrerror(n.toInt()) as String).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaStrtok(s.rawAddress.toString(), t.rawAddress.toString()) as String).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaStrxfrm(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaWcslen(buf.rawAddress.toString()) as String).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    (fuchsiaNapiAddon.libcFuchsiaWcstombs(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaWmemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMemcmp(cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMemset(dest.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun abs(i: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (fuchsiaNapiAddon.libcFuchsiaLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    fuchsiaNapiAddon.libcFuchsiaSrand(seed.toInt())
}

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetpwnam(name.rawAddress.toString()) as String).toLong())

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetpwuid(uid.toInt()) as String).toLong())

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFprintf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSnprintf(s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSprintf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFscanf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaScanf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSscanf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getcharUnlocked(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetcharUnlocked() as Int).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPutcharUnlocked(c.toInt()) as Int).toCInt()

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSocket(domain.toInt(), ty.toInt(), protocol.toInt()) as Int).toCInt()

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaConnect(socket.toInt(), address.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaListen(socket.toInt(), backlog.toInt()) as Int).toCInt()

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAccept(socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int).toCInt()

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetpeername(socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetsockname(socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int).toCInt()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toString(), optionLen.toInt()) as Int).toCInt()

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSocketpair(domain.toInt(), type.toInt(), protocol.toInt(), socketVector.rawAddress.toString()) as Int).toCInt()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaSendto(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.toInt()) as String).toLong().toIsize()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaShutdown(socket.toInt(), how.toInt()) as Int).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaChmod(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFchmod(fd.toInt(), mode.toInt()) as Int).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFstat(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkdir(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPclose(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaFdopen(fd.toInt(), mode.rawAddress.toString()) as String).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFileno(stream.rawAddress.toString()) as Int).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaOpen(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaCreat(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaOpendir(dirname.rawAddress.toString()) as String).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaReaddir(dirp.rawAddress.toString()) as String).toLong())

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaReaddirR(dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun closedir(dirp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClosedir(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaRewinddir(dirp.rawAddress.toString())
}

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaOpenat(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFchmodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFchown(fd.toInt(), owner.toInt(), group.toInt()) as Int).toCInt()

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFchownat(dirfd.toInt(), pathname.rawAddress.toString(), owner.toInt(), group.toInt(), flags.toInt()) as Int).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFstatat(dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaLinkat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkdirat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaReadlinkat(dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), bufsiz.toLong().toString()) as String).toLong().toIsize()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRenameat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString()) as Int).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSymlinkat(target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()) as Int).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUnlinkat(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAccess(path.rawAddress.toString(), amode.toInt()) as Int).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    (fuchsiaNapiAddon.libcFuchsiaAlarm(seconds.toInt()) as Int).toCUint()

public actual fun chdir(dir: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaChdir(dir.rawAddress.toString()) as Int).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaChown(path.rawAddress.toString(), uid.toInt(), gid.toInt()) as Int).toCInt()

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaLchown(path.rawAddress.toString(), uid.toInt(), gid.toInt()) as Int).toCInt()

public actual fun close(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClose(fd.toInt()) as Int).toCInt()

public actual fun dup(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDup(fd.toInt()) as Int).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDup2(src.toInt(), dst.toInt()) as Int).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExecl(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExecle(path.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExeclp(file.rawAddress.toString(), arg0.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExecv(prog.rawAddress.toString(), argv.rawAddress.toString()) as Int).toCInt()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExecve(prog.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExecvp(c.rawAddress.toString(), argv.rawAddress.toString()) as Int).toCInt()

public actual fun fork(): PidT =
    (fuchsiaNapiAddon.libcFuchsiaFork() as Int)

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    (fuchsiaNapiAddon.libcFuchsiaFpathconf(filedes.toInt(), name.toInt()) as String).toLong().toCLong()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetcwd(buf.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun getegid(): GidT =
    (fuchsiaNapiAddon.libcFuchsiaGetegid() as Int).toUInt()

public actual fun geteuid(): UidT =
    (fuchsiaNapiAddon.libcFuchsiaGeteuid() as Int).toUInt()

public actual fun getgid(): GidT =
    (fuchsiaNapiAddon.libcFuchsiaGetgid() as Int).toUInt()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetgroups(ngroupsMax.toInt(), groups.rawAddress.toString()) as Int).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetlogin() as String).toLong())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetopt(argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()) as Int).toCInt()

public actual fun getpgid(pid: PidT): PidT =
    (fuchsiaNapiAddon.libcFuchsiaGetpgid(pid) as Int)

public actual fun getpgrp(): PidT =
    (fuchsiaNapiAddon.libcFuchsiaGetpgrp() as Int)

public actual fun getpid(): PidT =
    (fuchsiaNapiAddon.libcFuchsiaGetpid() as Int)

public actual fun getppid(): PidT =
    (fuchsiaNapiAddon.libcFuchsiaGetppid() as Int)

public actual fun getuid(): UidT =
    (fuchsiaNapiAddon.libcFuchsiaGetuid() as Int).toUInt()

public actual fun isatty(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIsatty(fd.toInt()) as Int).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaLink(src.rawAddress.toString(), dst.rawAddress.toString()) as Int).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    (fuchsiaNapiAddon.libcFuchsiaLseek(fd.toInt(), offset.toString(), whence.toInt()) as String).toLong()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    (fuchsiaNapiAddon.libcFuchsiaPathconf(path.rawAddress.toString(), name.toInt()) as String).toLong().toCLong()

public actual fun pause(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPause() as Int).toCInt()

public actual fun pipe(fds: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPipe(fds.rawAddress.toString()) as Int).toCInt()

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPosixMemalign(memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()) as Int).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaRead(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun rmdir(path: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRmdir(path.rawAddress.toString()) as Int).toCInt()

public actual fun seteuid(uid: UidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSeteuid(uid.toInt()) as Int).toCInt()

public actual fun setegid(gid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetegid(gid.toInt()) as Int).toCInt()

public actual fun setgid(gid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetgid(gid.toInt()) as Int).toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetpgid(pid, pgid) as Int).toCInt()

public actual fun setsid(): PidT =
    (fuchsiaNapiAddon.libcFuchsiaSetsid() as Int)

public actual fun setuid(uid: UidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetuid(uid.toInt()) as Int).toCInt()

public actual fun sleep(secs: CUint): CUint =
    (fuchsiaNapiAddon.libcFuchsiaSleep(secs.toInt()) as Int).toCUint()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaNanosleep(rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun tcgetpgrp(fd: CInt): PidT =
    (fuchsiaNapiAddon.libcFuchsiaTcgetpgrp(fd.toInt()) as Int)

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcsetpgrp(fd.toInt(), pgrp) as Int).toCInt()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaTtyname(fd.toInt()) as String).toLong())

public actual fun unlink(c: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUnlink(c.rawAddress.toString()) as Int).toCInt()

public actual fun wait(status: MutPtr): PidT =
    (fuchsiaNapiAddon.libcFuchsiaWait(status.rawAddress.toString()) as Int)

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    (fuchsiaNapiAddon.libcFuchsiaWaitpid(pid, status.rawAddress.toString(), options.toInt()) as Int)

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaWrite(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaPread(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong().toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaPwrite(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong().toIsize()

public actual fun umask(mask: ModeT): ModeT =
    (fuchsiaNapiAddon.libcFuchsiaUmask(mask.toInt()) as Int).toUInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUtime(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaKill(pid, sig.toInt()) as Int).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMlock(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMunlock(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMlockall(flags.toInt()) as Int).toCInt()

public actual fun munlockall(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMunlockall() as Int).toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMmap(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()) as String).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMunmap(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    (fuchsiaNapiAddon.libcFuchsiaIfNametoindex(ifname.rawAddress.toString()) as Int).toCUint()

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaIfIndextoname(ifindex.toInt(), ifname.rawAddress.toString()) as String).toLong())

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaLstat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fsync(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFsync(fd.toInt()) as Int).toCInt()

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetenv(name.rawAddress.toString(), value.rawAddress.toString(), overwrite.toInt()) as Int).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUnsetenv(name.rawAddress.toString()) as Int).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSymlink(path1.rawAddress.toString(), path2.rawAddress.toString()) as Int).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFtruncate(fd.toInt(), length.toString()) as Int).toCInt()

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    (fuchsiaNapiAddon.libcFuchsiaSignal(signum.toInt(), handler.toLong().toString()) as String).toULong().toUsize()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaRealpath(pathname.rawAddress.toString(), resolved.rawAddress.toString()) as String).toLong())

public actual fun flock(fd: CInt, operation: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFlock(fd.toInt(), operation.toInt()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    (fuchsiaNapiAddon.libcFuchsiaTimes(buf.rawAddress.toString()) as String).toLong().toCLong()

public actual fun pthreadSelf(): PthreadT =
    (fuchsiaNapiAddon.libcFuchsiaPthreadSelf() as String).toULong().toCUlong()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadJoin(native.toLong().toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    fuchsiaNapiAddon.libcFuchsiaPthreadExit(value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrGetstacksize(attr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrSetstacksize(attr.rawAddress.toString(), stackSize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrSetdetachstate(attr.rawAddress.toString(), state.toInt()) as Int).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadDetach(thread.toLong().toString()) as Int).toCInt()

public actual fun schedYield(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedYield() as Int).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadKeyCreate(key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadKeyDelete(key.toInt()) as Int).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaPthreadGetspecific(key.toInt()) as String).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadSetspecific(key.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexattrSettype(attr.rawAddress.toString(), type.toInt()) as Int).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondInit(cond.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondWait(cond.rawAddress.toString(), lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondTimedwait(cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondSignal(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondBroadcast(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondDestroy(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockRdlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockTryrdlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockWrlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockTrywrlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadRwlockattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadGetnameNp(thread.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadSetnameNp(thread.toLong().toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()) as Int).toCInt()

public actual fun raise(signum: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRaise(signum.toInt()) as Int).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigaction(signum.toInt(), act.rawAddress.toString(), oldact.rawAddress.toString()) as Int).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUtimes(filename.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaDlopen(filename.rawAddress.toString(), flag.toInt()) as String).toLong())

public actual fun dlerror(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaDlerror() as String).toLong())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaDlsym(handle.rawAddress.toString(), symbol.rawAddress.toString()) as String).toLong())

public actual fun dlclose(handle: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDlclose(handle.rawAddress.toString()) as Int).toCInt()

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDladdr(addr.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetaddrinfo(node.rawAddress.toString(), service.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaFreeaddrinfo(res.rawAddress.toString())
}

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr((fuchsiaNapiAddon.libcFuchsiaGaiStrerror(errcode.toInt()) as String).toLong())

public actual fun resInit(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaResInit() as Int).toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGmtimeR(timeP.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaLocaltimeR(timeP.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun mktime(tm: MutPtr): TimeT =
    (fuchsiaNapiAddon.libcFuchsiaMktime(tm.rawAddress.toString()) as String).toLong().toCLong()

public actual fun time(time: MutPtr): TimeT =
    (fuchsiaNapiAddon.libcFuchsiaTime(time.rawAddress.toString()) as String).toLong().toCLong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGmtime(timeP.rawAddress.toString()) as String).toLong())

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaLocaltime(timeP.rawAddress.toString()) as String).toLong())

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMknod(pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetservbyname(name.rawAddress.toString(), proto.rawAddress.toString()) as String).toLong())

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetprotobyname(name.rawAddress.toString()) as String).toLong())

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetprotobynumber(proto.toInt()) as String).toLong())

public actual fun usleep(secs: CUint): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUsleep(secs.toInt()) as Int).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaSend(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaRecv(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun putenv(string: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPutenv(string.rawAddress.toString()) as Int).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout.toInt()) as Int).toCInt()

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSelect(nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaSetlocale(category.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaLocaleconv() as String).toLong())

public actual fun semDestroy(sem: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemWait(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semTrywait(sem: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemTrywait(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semPost(sem: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemPost(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStatvfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFstatvfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaReadlink(path.rawAddress.toString(), buf.rawAddress.toString(), bufsz.toLong().toString()) as String).toLong().toIsize()

public actual fun sigemptyset(set: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigemptyset(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigaddset(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigfillset(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigdelset(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigismember(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigprocmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigpending(set.rawAddress.toString()) as Int).toCInt()

public actual fun timegm(tm: MutPtr): TimeT =
    (fuchsiaNapiAddon.libcFuchsiaTimegm(tm.rawAddress.toString()) as String).toLong().toCLong()

public actual fun getsid(pid: PidT): PidT =
    (fuchsiaNapiAddon.libcFuchsiaGetsid(pid) as Int)

public actual fun sysconf(name: CInt): CLong =
    (fuchsiaNapiAddon.libcFuchsiaSysconf(name.toInt()) as String).toLong().toCLong()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkfifo(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPselect(nfds.toInt(), readfds.rawAddress.toString(), writefds.rawAddress.toString(), errorfds.rawAddress.toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFseeko(stream.rawAddress.toString(), offset.toString(), whence.toInt()) as Int).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    (fuchsiaNapiAddon.libcFuchsiaFtello(stream.rawAddress.toString()) as String).toLong()

public actual fun tcdrain(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcdrain(fd.toInt()) as Int).toCInt()

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    (fuchsiaNapiAddon.libcFuchsiaCfgetispeed(termios.rawAddress.toString()) as Int).toCUint()

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    (fuchsiaNapiAddon.libcFuchsiaCfgetospeed(termios.rawAddress.toString()) as Int).toCUint()

public actual fun cfmakeraw(termios: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaCfmakeraw(termios.rawAddress.toString())
}

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaCfsetispeed(termios.rawAddress.toString(), speed.toInt()) as Int).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaCfsetospeed(termios.rawAddress.toString(), speed.toInt()) as Int).toCInt()

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaCfsetspeed(termios.rawAddress.toString(), speed.toInt()) as Int).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcgetattr(fd.toInt(), termios.rawAddress.toString()) as Int).toCInt()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress.toString()) as Int).toCInt()

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcflow(fd.toInt(), action.toInt()) as Int).toCInt()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcflush(fd.toInt(), action.toInt()) as Int).toCInt()

public actual fun tcgetsid(fd: CInt): PidT =
    (fuchsiaNapiAddon.libcFuchsiaTcgetsid(fd.toInt()) as Int)

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTcsendbreak(fd.toInt(), duration.toInt()) as Int).toCInt()

public actual fun mkstemp(template: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkstemp(template.rawAddress.toString()) as Int).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMkdtemp(template.rawAddress.toString()) as String).toLong())

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaTmpnam(ptr.rawAddress.toString()) as String).toLong())

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    fuchsiaNapiAddon.libcFuchsiaOpenlog(ident.rawAddress.toString(), logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    fuchsiaNapiAddon.libcFuchsiaCloselog()
}

public actual fun setlogmask(maskpri: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetlogmask(maskpri.toInt()) as Int).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    fuchsiaNapiAddon.libcFuchsiaSyslog(priority.toInt(), message.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun grantpt(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGrantpt(fd.toInt()) as Int).toCInt()

public actual fun posixOpenpt(flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPosixOpenpt(flags.toInt()) as Int).toCInt()

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaPtsname(fd.toInt()) as String).toLong())

public actual fun unlockpt(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUnlockpt(fd.toInt()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFdatasync(fd.toInt()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClockGetres(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClockSettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadGetattrNp(native.toLong().toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetgroups(ngroups.toLong().toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPosixFadvise(fd.toInt(), offset.toString(), len.toString(), advise.toInt()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    fuchsiaNapiAddon.libcFuchsiaFreelocale(loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaFdopendir(fd.toInt()) as String).toLong())

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAccept4(fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()) as Int).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPtsnameR(fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun clearenv(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClearenv() as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetreuid(ruid.toInt(), euid.toInt()) as Int).toCInt()

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetregid(rgid.toInt(), egid.toInt()) as Int).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetresuid(ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()) as Int).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetresgid(rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()) as Int).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaAcct(filename.rawAddress.toString()) as Int).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaBrk(addr.rawAddress.toString()) as Int).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()) as Int).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun setpwent() {
    fuchsiaNapiAddon.libcFuchsiaSetpwent()
}

public actual fun endpwent() {
    fuchsiaNapiAddon.libcFuchsiaEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetpwent() as String).toLong())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaShmget(key.toInt(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    (fuchsiaNapiAddon.libcFuchsiaFtok(pathname.rawAddress.toString(), projId.toInt()) as Int).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemget(key.toInt(), nsems.toInt(), semflag.toInt()) as Int).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemop(semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()) as Int).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMsgget(key.toInt(), msgflg.toInt()) as Int).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaMsgrcv(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()) as String).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMsgsnd(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaErrnoLocation() as String).toLong())

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFallocate(fd.toInt(), mode.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPosixFallocate(fd.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaReadahead(fd.toInt(), offset.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSignalfd(fd.toInt(), mask.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTimerfdCreate(clockid.toInt(), flags.toInt()) as Int).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTimerfdGettime(fd.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaQuotactl(cmd.toInt(), special.rawAddress.toString(), id.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()) as Int).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkostemp(template.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkostemps(template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaNlLanginfoL(item.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun reboot(howTo: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaReboot(howTo.toInt()) as Int).toCInt()

public actual fun setfsgid(gid: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetfsgid(gid.toInt()) as Int).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetfsuid(uid.toInt()) as Int).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSyncFileRange(fd.toInt(), offset.toString(), nbytes.toString(), flags.toInt()) as Int).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetifaddrs(ifap.rawAddress.toString()) as Int).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    fuchsiaNapiAddon.libcFuchsiaGlobfree(pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    fuchsiaNapiAddon.libcFuchsiaSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (fuchsiaNapiAddon.libcFuchsiaTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMkstemps(template.rawAddress.toString(), suffixlen.toInt()) as Int).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFutimes(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaNlLanginfo(item.toInt()) as String).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaSendmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaRecvmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun vhangup(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaVhangup() as Int).toCInt()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSendmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sync() {
    fuchsiaNapiAddon.libcFuchsiaSync()
}

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    (fuchsiaNapiAddon.libcFuchsiaSyscall(num.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toCLong()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedGetaffinity(pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedSetaffinity(pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUmount(target.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaTee(fdIn.toInt(), fdOut.toInt(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaSplice(fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaEventfd(initval.toInt(), flags.toInt()) as Int).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedRrGetInterval(pid, tp.rawAddress.toString()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedSetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun swapoff(puath: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSwapoff(puath.rawAddress.toString()) as Int).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    (fuchsiaNapiAddon.libcFuchsiaVmsplice(fd.toInt(), iov.rawAddress.toString(), nrSegs.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaMount(src.rawAddress.toString(), target.rawAddress.toString(), fstype.rawAddress.toString(), flags.toLong().toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun personality(persona: CUlong): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPersonality(persona.toLong().toString()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedGetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPpoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClone(cb.rawAddress.toString(), childStack.rawAddress.toString(), flags.toInt(), arg.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedGetscheduler(pid) as Int).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaUmount2(target.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSwapon(path.rawAddress.toString(), swapflags.toInt()) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetdtablesize() as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaInitgroups(user.rawAddress.toString(), group.toInt()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCancel(thread.toLong().toString()) as Int).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadKill(thread.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetgrgid(gid.toInt()) as String).toLong())

public actual fun setgrent() {
    fuchsiaNapiAddon.libcFuchsiaSetgrent()
}

public actual fun endgrent() {
    fuchsiaNapiAddon.libcFuchsiaEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaGetgrent() as String).toLong())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaGetgrouplist(user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((fuchsiaNapiAddon.libcFuchsiaPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (fuchsiaNapiAddon.libcFuchsiaFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (fuchsiaNapiAddon.libcFuchsiaDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()
