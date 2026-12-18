@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.vxworks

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

private val vxworksNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun isalnum(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsalnum(c.toInt()) as Int).toCInt()

public actual fun isalpha(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsalpha(c.toInt()) as Int).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIscntrl(c.toInt()) as Int).toCInt()

public actual fun isdigit(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsdigit(c.toInt()) as Int).toCInt()

public actual fun isgraph(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsgraph(c.toInt()) as Int).toCInt()

public actual fun islower(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIslower(c.toInt()) as Int).toCInt()

public actual fun isprint(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsprint(c.toInt()) as Int).toCInt()

public actual fun ispunct(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIspunct(c.toInt()) as Int).toCInt()

public actual fun isspace(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsspace(c.toInt()) as Int).toCInt()

public actual fun isupper(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsupper(c.toInt()) as Int).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsxdigit(c.toInt()) as Int).toCInt()

public actual fun isblank(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsblank(c.toInt()) as Int).toCInt()

public actual fun tolower(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksTolower(c.toInt()) as Int).toCInt()

public actual fun toupper(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksToupper(c.toInt()) as Int).toCInt()

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksFopen(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksFreopen(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun fflush(file: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFflush(file.rawAddress.toString()) as Int).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFclose(file.rawAddress.toString()) as Int).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksRemove(filename.rawAddress.toString()) as Int).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksRename(oldname.rawAddress.toString(), newname.rawAddress.toString()) as Int).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksTmpfile() as String).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksSetvbuf(stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()) as Int).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    vxworksNapiAddon.libcVxworksSetbuf(stream.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun getchar(): CInt =
    (vxworksNapiAddon.libcVxworksGetchar() as Int).toCInt()

public actual fun putchar(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPutchar(c.toInt()) as Int).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFgetc(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksFgets(buf.rawAddress.toString(), n.toInt(), stream.rawAddress.toString()) as String).toLong())

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFputc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFputs(s.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPuts(s.rawAddress.toString()) as Int).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksUngetc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (vxworksNapiAddon.libcVxworksFread(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (vxworksNapiAddon.libcVxworksFwrite(ptr.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFseek(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    (vxworksNapiAddon.libcVxworksFtell(stream.rawAddress.toString()) as String).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    vxworksNapiAddon.libcVxworksRewind(stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFgetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksFsetpos(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFeof(stream.rawAddress.toString()) as Int).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFerror(stream.rawAddress.toString()) as Int).toCInt()

public actual fun perror(s: ConstPtr) {
    vxworksNapiAddon.libcVxworksPerror(s.rawAddress.toString())
}

public actual fun atof(s: ConstPtr): CDouble =
    (vxworksNapiAddon.libcVxworksAtof(s.rawAddress.toString()) as Double).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksAtoi(s.rawAddress.toString()) as Int).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    (vxworksNapiAddon.libcVxworksAtol(s.rawAddress.toString()) as String).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    (vxworksNapiAddon.libcVxworksAtoll(s.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    (vxworksNapiAddon.libcVxworksStrtod(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    (vxworksNapiAddon.libcVxworksStrtof(s.rawAddress.toString(), endp.rawAddress.toString()) as Double).toFloat().toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    (vxworksNapiAddon.libcVxworksStrtol(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    (vxworksNapiAddon.libcVxworksStrtoll(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toLong().toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    (vxworksNapiAddon.libcVxworksStrtoul(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    (vxworksNapiAddon.libcVxworksStrtoull(s.rawAddress.toString(), endp.rawAddress.toString(), base.toInt()) as String).toULong().toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksCalloc(nobj.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMalloc(size.toLong().toString()) as String).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksRealloc(p.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun free(p: MutPtr) {
    vxworksNapiAddon.libcVxworksFree(p.rawAddress.toString())
}

public actual fun abort(): Nothing {
    vxworksNapiAddon.libcVxworksAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    vxworksNapiAddon.libcVxworksExit(status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    (vxworksNapiAddon.libcVxworksAtexit(cb.rawAddress.toString()) as Int).toCInt()

public actual fun system(s: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksSystem(s.rawAddress.toString()) as Int).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGetenv(s.rawAddress.toString()) as String).toLong())

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    (vxworksNapiAddon.libcVxworksCfgetospeed(termios.rawAddress.toString()) as Int).toCUint()

public actual fun cfmakeraw(termios: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksCfmakeraw(termios.rawAddress.toString()) as Int).toCInt()

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    (vxworksNapiAddon.libcVxworksCfsetispeed(termios.rawAddress.toString(), speed.toInt()) as Int).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    (vxworksNapiAddon.libcVxworksCfsetospeed(termios.rawAddress.toString(), speed.toInt()) as Int).toCInt()

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrcpy(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrncpy(dst.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrcat(s.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrncat(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksStrcmp(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksStrncmp(cs.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksStrcoll(cs.rawAddress.toString(), ct.rawAddress.toString()) as Int).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrrchr(cs.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (vxworksNapiAddon.libcVxworksStrspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    (vxworksNapiAddon.libcVxworksStrcspn(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrdup(cs.rawAddress.toString()) as String).toLong())

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrpbrk(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrstr(cs.rawAddress.toString(), ct.rawAddress.toString()) as String).toLong())

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksStrcasecmp(s1.rawAddress.toString(), s2.rawAddress.toString()) as Int).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksStrncasecmp(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    (vxworksNapiAddon.libcVxworksStrlen(cs.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    (vxworksNapiAddon.libcVxworksStrnlen(cs.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrerror(n.toInt()) as String).toLong())

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksStrtok(s.rawAddress.toString(), t.rawAddress.toString()) as String).toLong())

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    (vxworksNapiAddon.libcVxworksStrxfrm(s.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    (vxworksNapiAddon.libcVxworksWcslen(buf.rawAddress.toString()) as String).toULong().toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    (vxworksNapiAddon.libcVxworksWcstombs(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksWmemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksMemcmp(cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMemccpy(dest.rawAddress.toString(), src.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMemset(dest.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksAlignedAlloc(alignment.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun uname(buf: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    (vxworksNapiAddon.libcVxworksTimes(buf.rawAddress.toString()) as String).toLong().toCLong()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    (vxworksNapiAddon.libcVxworksTcflush(fd.toInt(), action.toInt()) as Int).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPclose(stream.rawAddress.toString()) as Int).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMkdtemp(template.rawAddress.toString()) as String).toLong())

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksLinkat(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksUnlinkat(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGetprotobyname(name.rawAddress.toString()) as String).toLong())

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGetprotobynumber(proto.toInt()) as String).toLong())

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGetservbyname(name.rawAddress.toString(), proto.rawAddress.toString()) as String).toLong())

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFchownat(dirfd.toInt(), pathname.rawAddress.toString(), owner.toInt(), group.toInt(), flags.toInt()) as Int).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksFprintf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksSnprintf(s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksSprintf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksFscanf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksScanf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksSscanf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getcharUnlocked(): CInt =
    (vxworksNapiAddon.libcVxworksGetcharUnlocked() as Int).toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPutcharUnlocked(c.toInt()) as Int).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksStat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksFdopen(fd.toInt(), mode.rawAddress.toString()) as String).toLong())

public actual fun fileno(stream: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFileno(stream.rawAddress.toString()) as Int).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    (vxworksNapiAddon.libcVxworksCreat(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    vxworksNapiAddon.libcVxworksRewinddir(dirp.rawAddress.toString())
}

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    (vxworksNapiAddon.libcVxworksFchown(fd.toInt(), owner.toInt(), group.toInt()) as Int).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    (vxworksNapiAddon.libcVxworksAccess(path.rawAddress.toString(), amode.toInt()) as Int).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    (vxworksNapiAddon.libcVxworksAlarm(seconds.toInt()) as Int).toCUint()

public actual fun fchdir(dirfd: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFchdir(dirfd.toInt()) as Int).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    (vxworksNapiAddon.libcVxworksChown(path.rawAddress.toString(), uid.toInt(), gid.toInt()) as Int).toCInt()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    (vxworksNapiAddon.libcVxworksFpathconf(filedes.toInt(), name.toInt()) as String).toLong().toCLong()

public actual fun getegid(): GidT =
    (vxworksNapiAddon.libcVxworksGetegid() as Int).toCUshort()

public actual fun geteuid(): UidT =
    (vxworksNapiAddon.libcVxworksGeteuid() as Int).toCUshort()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksGetgroups(ngroupsMax.toInt(), groups.rawAddress.toString()) as Int).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGetlogin() as String).toLong())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksGetopt(argc.toInt(), argv.rawAddress.toString(), optstr.rawAddress.toString()) as Int).toCInt()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    (vxworksNapiAddon.libcVxworksPathconf(path.rawAddress.toString(), name.toInt()) as String).toLong().toCLong()

public actual fun pause(): CInt =
    (vxworksNapiAddon.libcVxworksPause() as Int).toCInt()

public actual fun seteuid(uid: UidT): CInt =
    (vxworksNapiAddon.libcVxworksSeteuid(uid.toInt()) as Int).toCInt()

public actual fun setegid(gid: GidT): CInt =
    (vxworksNapiAddon.libcVxworksSetegid(gid.toInt()) as Int).toCInt()

public actual fun sleep(secs: CUint): CUint =
    (vxworksNapiAddon.libcVxworksSleep(secs.toInt()) as Int).toCUint()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksTtyname(fd.toInt()) as String).toLong())

public actual fun wait(status: MutPtr): PidT =
    (vxworksNapiAddon.libcVxworksWait(status.rawAddress.toString()) as Int).toCInt()

public actual fun umask(mask: ModeT): ModeT =
    (vxworksNapiAddon.libcVxworksUmask(mask.toInt()) as Int).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksMlock(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksMlockall(flags.toInt()) as Int).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksMunlock(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun munlockall(): CInt =
    (vxworksNapiAddon.libcVxworksMunlockall() as Int).toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMmap(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong().toString()) as String).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksMunmap(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (vxworksNapiAddon.libcVxworksMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    (vxworksNapiAddon.libcVxworksTruncate(path.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (vxworksNapiAddon.libcVxworksShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    vxworksNapiAddon.libcVxworksPthreadExit(value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrSetdetachstate(attr.rawAddress.toString(), state.toInt()) as Int).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    (vxworksNapiAddon.libcVxworksPthreadEqual(t1.toLong().toString(), t2.toLong().toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSigaddset(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSigaction(signum.toInt(), act.rawAddress.toString(), oldact.rawAddress.toString()) as Int).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksUtimes(filename.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (vxworksNapiAddon.libcVxworksUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksDlopen(filename.rawAddress.toString(), flag.toInt()) as String).toLong())

public actual fun dlerror(): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksDlerror() as String).toLong())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksDlsym(handle.rawAddress.toString(), symbol.rawAddress.toString()) as String).toLong())

public actual fun dlclose(handle: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksDlclose(handle.rawAddress.toString()) as Int).toCInt()

public actual fun dladdr(addr: MutPtr, info: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksDladdr(addr.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGmtimeR(timeP.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksLocaltimeR(timeP.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun mktime(tm: MutPtr): TimeT =
    (vxworksNapiAddon.libcVxworksMktime(tm.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun time(time: MutPtr): TimeT =
    (vxworksNapiAddon.libcVxworksTime(time.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGmtime(timeP.rawAddress.toString()) as String).toLong())

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksLocaltime(timeP.rawAddress.toString()) as String).toLong())

public actual fun timegm(tm: MutPtr): TimeT =
    (vxworksNapiAddon.libcVxworksTimegm(tm.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    (vxworksNapiAddon.libcVxworksDifftime(time1.toLong().toString(), time0.toLong().toString()) as Double).toCDouble()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksGethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun usleep(secs: UsecondsT): CInt =
    (vxworksNapiAddon.libcVxworksUsleep(secs.toLong().toString()) as Int).toCInt()

public actual fun putenv(string: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPutenv(string.rawAddress.toString()) as Int).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksSetlocale(category.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun localeconv(): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksLocaleconv() as String).toLong())

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSigprocmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSigpending(set.rawAddress.toString()) as Int).toCInt()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    (vxworksNapiAddon.libcVxworksMkfifo(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFseeko(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    (vxworksNapiAddon.libcVxworksFtello(stream.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun mkstemp(template: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksMkstemp(template.rawAddress.toString()) as Int).toCInt()

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksTmpnam(ptr.rawAddress.toString()) as String).toLong())

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    vxworksNapiAddon.libcVxworksOpenlog(ident.rawAddress.toString(), logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    vxworksNapiAddon.libcVxworksCloselog()
}

public actual fun setlogmask(maskpri: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSetlogmask(maskpri.toInt()) as Int).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    vxworksNapiAddon.libcVxworksSyslog(priority.toInt(), message.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    (vxworksNapiAddon.libcVxworksGetline(lineptr.rawAddress.toString(), n.rawAddress.toString(), stream.rawAddress.toString()) as String).toLong().toIsize()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress.toString()) as Int).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksTcgetattr(fd.toInt(), termios.rawAddress.toString()) as Int).toCInt()

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    (vxworksNapiAddon.libcVxworksTcsendbreak(fd.toInt(), duration.toInt()) as Int).toCInt()

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    (vxworksNapiAddon.libcVxworksConfstr(name.toInt(), buf.rawAddress.toString(), len.toLong().toString()) as String).toULong().toUsize()

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFnmatch(pattern.rawAddress.toString(), name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksSymlinkat(target.rawAddress.toString(), newdirfd.toInt(), linkpath.rawAddress.toString()) as Int).toCInt()

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFchmodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksUtime(file.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun memalign(blockSize: SizeT, sizeArg: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksMemalign(blockSize.toLong().toString(), sizeArg.toLong().toString()) as String).toLong())

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGetcwd(buf.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun chdir(attr: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksChdir(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSettype(pAttr: MutPtr, pType: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexattrSettype(pAttr.rawAddress.toString(), pType.toInt()) as Int).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexInit(mutex.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexDestroy(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexLock(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexTrylock(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(attr: MutPtr, spec: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexTimedlock(attr.rawAddress.toString(), spec.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadMutexUnlock(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetname(pAttr: MutPtr, name: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrSetname(pAttr.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrSetstacksize(attr.rawAddress.toString(), stacksize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrGetstacksize(attr.rawAddress.toString(), size.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCreate(pThread: MutPtr, pAttr: ConstPtr, startRoutine: CFnPtr, value: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCreate(pThread.rawAddress.toString(), pAttr.rawAddress.toString(), startRoutine.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadSetschedparam(native.toLong().toString(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadGetschedparam(native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrSetinheritsched(attr.rawAddress.toString(), inheritsched.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrSetschedpolicy(attr.rawAddress.toString(), policy.toInt()) as Int).toCInt()

public actual fun pthreadAttrDestroy(thread: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrDestroy(thread.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    (vxworksNapiAddon.libcVxworksPthreadDetach(thread.toLong().toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksFstat(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksLstat(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    (vxworksNapiAddon.libcVxworksFtruncate(fd.toInt(), length.toLong().toString()) as Int).toCInt()

public actual fun readdirR(pDir: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksReaddirR(pDir.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun readdir(pDir: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksReaddir(pDir.rawAddress.toString()) as String).toLong())

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksOpen(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    (vxworksNapiAddon.libcVxworksPoll(fds.rawAddress.toString(), nfds.toInt(), timeout.toInt()) as Int).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(pAttr: ConstPtr, pClockId: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondattrGetclock(pAttr.rawAddress.toString(), pClockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(pAttr: MutPtr, clockId: ClockidT): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondattrSetclock(pAttr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondInit(cond.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondDestroy(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondSignal(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondBroadcast(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondWait(cond.rawAddress.toString(), mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetmaxreaders(attr: MutPtr, attr2: CUint): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockattrSetmaxreaders(attr.rawAddress.toString(), attr2.toInt()) as Int).toCInt()

public actual fun pthreadRwlockInit(attr: MutPtr, host: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockInit(attr.rawAddress.toString(), host.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockDestroy(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockRdlock(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockRdlock(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTryrdlock(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockTryrdlock(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTimedrdlock(attr: MutPtr, host: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockTimedrdlock(attr.rawAddress.toString(), host.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockWrlock(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockWrlock(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTrywrlock(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockTrywrlock(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTimedwrlock(attr: MutPtr, host: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockTimedwrlock(attr.rawAddress.toString(), host.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockUnlock(attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadRwlockUnlock(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    (vxworksNapiAddon.libcVxworksPthreadKeyCreate(key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    (vxworksNapiAddon.libcVxworksPthreadKeyDelete(key.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadSetspecific(key.toLong().toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksPthreadGetspecific(key.toLong().toString()) as String).toLong())

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadCondTimedwait(cond.rawAddress.toString(), mutex.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetname(attr: MutPtr, name: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadAttrGetname(attr.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadJoin(thread: PthreadT, status: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadJoin(thread.toLong().toString(), status.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSelf(): PthreadT =
    (vxworksNapiAddon.libcVxworksPthreadSelf() as String).toULong().toCUlong()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksClockGettime(clockId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksClockSettime(clockId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksClockGetres(clockId.toInt(), res.rawAddress.toString()) as Int).toCInt()

public actual fun clockNanosleep(clockId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksClockNanosleep(clockId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksNanosleep(rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun accept(s: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksAccept(s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int).toCInt()

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    (vxworksNapiAddon.libcVxworksBind(fd.toInt(), addr.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun connect(s: CInt, name: ConstPtr, namelen: SocklenT): CInt =
    (vxworksNapiAddon.libcVxworksConnect(s.toInt(), name.rawAddress.toString(), namelen.toInt()) as Int).toCInt()

public actual fun getpeername(s: CInt, name: MutPtr, namelen: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksGetpeername(s.toInt(), name.rawAddress.toString(), namelen.rawAddress.toString()) as Int).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksGetsockname(socket.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString()) as Int).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()) as Int).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    (vxworksNapiAddon.libcVxworksListen(socket.toInt(), backlog.toInt()) as Int).toCInt()

public actual fun recv(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt): SsizeT =
    (vxworksNapiAddon.libcVxworksRecv(s.toInt(), buf.rawAddress.toString(), bufLen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvfrom(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt, from: MutPtr, pFromLen: MutPtr): SsizeT =
    (vxworksNapiAddon.libcVxworksRecvfrom(s.toInt(), buf.rawAddress.toString(), bufLen.toLong().toString(), flags.toInt(), from.rawAddress.toString(), pFromLen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun recvmsg(socket: CInt, mp: MutPtr, flags: CInt): SsizeT =
    (vxworksNapiAddon.libcVxworksRecvmsg(socket.toInt(), mp.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    (vxworksNapiAddon.libcVxworksSend(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(socket: CInt, mp: ConstPtr, flags: CInt): SsizeT =
    (vxworksNapiAddon.libcVxworksSendmsg(socket.toInt(), mp.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    (vxworksNapiAddon.libcVxworksSendto(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.toInt()) as String).toLong().toIsize()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    (vxworksNapiAddon.libcVxworksSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toString(), optionLen.toInt()) as Int).toCInt()

public actual fun shutdown(s: CInt, how: CInt): CInt =
    (vxworksNapiAddon.libcVxworksShutdown(s.toInt(), how.toInt()) as Int).toCInt()

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSocket(domain.toInt(), type.toInt(), protocol.toInt()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (vxworksNapiAddon.libcVxworksFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun gaiStrerror(errcode: CInt): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksGaiStrerror(errcode.toInt()) as String).toLong())

public actual fun close(fd: CInt): CInt =
    (vxworksNapiAddon.libcVxworksClose(fd.toInt()) as Int).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    (vxworksNapiAddon.libcVxworksRead(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    (vxworksNapiAddon.libcVxworksWrite(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun isatty(fd: CInt): CInt =
    (vxworksNapiAddon.libcVxworksIsatty(fd.toInt()) as Int).toCInt()

public actual fun dup(src: CInt): CInt =
    (vxworksNapiAddon.libcVxworksDup(src.toInt()) as Int).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    (vxworksNapiAddon.libcVxworksDup2(src.toInt(), dst.toInt()) as Int).toCInt()

public actual fun pipe(fds: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPipe(fds.rawAddress.toString()) as Int).toCInt()

public actual fun unlink(pathname: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksUnlink(pathname.rawAddress.toString()) as Int).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    (vxworksNapiAddon.libcVxworksLseek(fd.toInt(), offset.toLong().toString(), whence.toInt()) as String).toLong().toCLonglong()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksGetaddrinfo(node.rawAddress.toString(), service.rawAddress.toString(), hints.rawAddress.toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    vxworksNapiAddon.libcVxworksFreeaddrinfo(res.rawAddress.toString())
}

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    (vxworksNapiAddon.libcVxworksSignal(signum.toInt(), handler.toLong().toString()) as String).toULong().toUsize()

public actual fun getpid(): PidT =
    (vxworksNapiAddon.libcVxworksGetpid() as Int).toCInt()

public actual fun getppid(): PidT =
    (vxworksNapiAddon.libcVxworksGetppid() as Int).toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): PidT =
    (vxworksNapiAddon.libcVxworksSetpgid(pid.toInt(), pgid.toInt()) as Int).toCInt()

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    (vxworksNapiAddon.libcVxworksWaitpid(pid.toInt(), status.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun sysconf(attr: CInt): CLong =
    (vxworksNapiAddon.libcVxworksSysconf(attr.toInt()) as String).toLong().toCLong()

public actual fun setenv(envVarName: ConstPtr, envVarValue: ConstPtr, overwrite: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSetenv(envVarName.rawAddress.toString(), envVarValue.rawAddress.toString(), overwrite.toInt()) as Int).toCInt()

public actual fun unsetenv(envVarName: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksUnsetenv(envVarName.rawAddress.toString()) as Int).toCInt()

public actual fun realpath(fileName: ConstPtr, resolvedName: MutPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksRealpath(fileName.rawAddress.toString(), resolvedName.rawAddress.toString()) as String).toLong())

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksLink(src.rawAddress.toString(), dst.rawAddress.toString()) as Int).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsize: SizeT): SsizeT =
    (vxworksNapiAddon.libcVxworksReadlink(path.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toLong().toString()) as String).toLong().toIsize()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksSymlink(path1.rawAddress.toString(), path2.rawAddress.toString()) as Int).toCInt()

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr((vxworksNapiAddon.libcVxworksOpendir(name.rawAddress.toString()) as String).toLong())

public actual fun rmdir(path: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksRmdir(path.rawAddress.toString()) as Int).toCInt()

public actual fun mkdir(dirName: ConstPtr, mode: ModeT): CInt =
    (vxworksNapiAddon.libcVxworksMkdir(dirName.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    (vxworksNapiAddon.libcVxworksChmod(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fchmod(attr1: CInt, attr2: ModeT): CInt =
    (vxworksNapiAddon.libcVxworksFchmod(attr1.toInt(), attr2.toInt()) as Int).toCInt()

public actual fun fsync(fd: CInt): CInt =
    (vxworksNapiAddon.libcVxworksFsync(fd.toInt()) as Int).toCInt()

public actual fun closedir(ptr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksClosedir(ptr.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksSchedSetparam(pid.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSchedGetparam(pid.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksSchedSetscheduler(pid.toInt(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (vxworksNapiAddon.libcVxworksSchedGetscheduler(pid.toInt()) as Int).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSchedRrGetInterval(pid.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun schedYield(): CInt =
    (vxworksNapiAddon.libcVxworksSchedYield() as Int).toCInt()

public actual fun errnoSet(err: CInt): CInt =
    (vxworksNapiAddon.libcVxworksErrnoSet(err.toInt()) as Int).toCInt()

public actual fun errnoGet(): CInt =
    (vxworksNapiAddon.libcVxworksErrnoGet() as Int).toCInt()

public actual fun setgid(gid: GidT): CInt =
    (vxworksNapiAddon.libcVxworksSetgid(gid.toInt()) as Int).toCInt()

public actual fun getgid(): GidT =
    (vxworksNapiAddon.libcVxworksGetgid() as Int).toCUshort()

public actual fun setuid(uid: UidT): CInt =
    (vxworksNapiAddon.libcVxworksSetuid(uid.toInt()) as Int).toCInt()

public actual fun getuid(): UidT =
    (vxworksNapiAddon.libcVxworksGetuid() as Int).toCUshort()

public actual fun sigemptyset(set: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSigemptyset(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksSigfillset(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSigdelset(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    (vxworksNapiAddon.libcVxworksSigismember(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksPthreadSigmask(how.toInt(), set.rawAddress.toString(), oset.rawAddress.toString()) as Int).toCInt()

public actual fun kill(pid: PidT, signo: CInt): CInt =
    (vxworksNapiAddon.libcVxworksKill(pid.toInt(), signo.toInt()) as Int).toCInt()

public actual fun sigqueue(pid: PidT, signo: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = (vxworksNapiAddon.libcVxworksSigqueue(pid.toInt(), signo.toInt(), valueAddr.toString()) as Int).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun taskKill(taskId: TaskId, signo: CInt): CInt =
    (vxworksNapiAddon.libcVxworksTaskKill(taskId.toInt(), signo.toInt()) as Int).toCInt()

public actual fun raise(signo: CInt): CInt =
    (vxworksNapiAddon.libcVxworksRaise(signo.toInt()) as Int).toCInt()

public actual fun taskIdSelf(): TaskId =
    (vxworksNapiAddon.libcVxworksTaskIdSelf() as Int).toCInt()

public actual fun taskDelay(ticks: VxTicksT): CInt =
    (vxworksNapiAddon.libcVxworksTaskDelay(ticks.toInt()) as Int).toCInt()

public actual fun taskNameSet(taskId: TaskId, taskName: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksTaskNameSet(taskId.toInt(), taskName.rawAddress.toString()) as Int).toCInt()

public actual fun taskNameGet(taskId: TaskId, bufName: MutPtr, bufsize: SizeT): CInt =
    (vxworksNapiAddon.libcVxworksTaskNameGet(taskId.toInt(), bufName.rawAddress.toString(), bufsize.toLong().toString()) as Int).toCInt()

public actual fun rtpInfoGet(rtpId: RtpId, rtpStruct: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksRtpInfoGet(rtpId.toInt(), rtpStruct.rawAddress.toString()) as Int).toCInt()

public actual fun rtpSpawn(pubrtpFileName: ConstPtr, argv: MutPtr, envp: MutPtr, priority: CInt, uStackSize: SizeT, options: CInt, taskOptions: CInt): RtpId =
    (vxworksNapiAddon.libcVxworksRtpSpawn(pubrtpFileName.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString(), priority.toInt(), uStackSize.toLong().toString(), options.toInt(), taskOptions.toInt()) as Int).toCInt()

public actual fun pathIsAbsolute(filepath: ConstPtr, pNameTail: MutPtr): Bool =
    (vxworksNapiAddon.libcVxworksPathIsAbsolute(filepath.rawAddress.toString(), pNameTail.rawAddress.toString()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (vxworksNapiAddon.libcVxworksWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (vxworksNapiAddon.libcVxworksReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun randBytes(buf: MutPtr, length: CInt): CInt =
    (vxworksNapiAddon.libcVxworksRandBytes(buf.rawAddress.toString(), length.toInt()) as Int).toCInt()

public actual fun randABytes(buf: MutPtr, length: CInt): CInt =
    (vxworksNapiAddon.libcVxworksRandABytes(buf.rawAddress.toString(), length.toInt()) as Int).toCInt()

public actual fun randUBytes(buf: MutPtr, length: CInt): CInt =
    (vxworksNapiAddon.libcVxworksRandUBytes(buf.rawAddress.toString(), length.toInt()) as Int).toCInt()

public actual fun randSecure(): CInt =
    (vxworksNapiAddon.libcVxworksRandSecure() as Int).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    (vxworksNapiAddon.libcVxworksMqOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    (vxworksNapiAddon.libcVxworksMqClose(mqd.toInt()) as Int).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksMqUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (vxworksNapiAddon.libcVxworksMqReceive(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (vxworksNapiAddon.libcVxworksMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (vxworksNapiAddon.libcVxworksMqSend(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (vxworksNapiAddon.libcVxworksMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksMqGetattr(mqd.toInt(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    (vxworksNapiAddon.libcVxworksMqSetattr(mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()) as Int).toCInt()

public actual fun vxCpuEnabledGet(): CpusetT =
    (vxworksNapiAddon.libcVxworksVxCpuEnabledGet() as Int).toUInt()

public actual fun vxCpuConfiguredGet(): CpusetT =
    (vxworksNapiAddon.libcVxworksVxCpuConfiguredGet() as Int).toUInt()
