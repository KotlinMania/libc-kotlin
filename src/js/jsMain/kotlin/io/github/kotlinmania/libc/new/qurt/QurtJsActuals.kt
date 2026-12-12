@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val newQurtNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtOpendir(name.rawAddress.toString()) as String).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtReaddir(dirp.rawAddress.toString()) as String).toLong())

public actual fun closedir(dirp: ConstPtr): CInt =
    (newQurtNapiAddon.libcNewQurtClosedir(dirp.rawAddress.toString()) as Int)

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    (newQurtNapiAddon.libcNewQurtMkdir(path.rawAddress.toString(), mode.toInt()) as Int)

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (newQurtNapiAddon.libcNewQurtPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int)

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    (newQurtNapiAddon.libcNewQurtPthreadAttrSetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()) as Int)

public actual fun clockGetcpuclockid(pid: PidT, clockId: MutPtr): CInt =
    (newQurtNapiAddon.libcNewQurtClockGetcpuclockid(pid, clockId.rawAddress.toString()) as Int)

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtSemOpen(name.rawAddress.toString(), oflag, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun semClose(sem: MutPtr): CInt =
    (newQurtNapiAddon.libcNewQurtSemClose(sem.rawAddress.toString()) as Int)

public actual fun semUnlink(name: ConstPtr): CInt =
    (newQurtNapiAddon.libcNewQurtSemUnlink(name.rawAddress.toString()) as Int)

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtAlignedAlloc(alignment.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun strlen(s: ConstPtr): SizeT =
    (newQurtNapiAddon.libcNewQurtStrlen(s.rawAddress.toString()) as String).toULong()

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrcpy(dest.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrncpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcat(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrcat(dest.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncat(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrncat(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strcmp(s1: ConstPtr, s2: ConstPtr): CInt =
    (newQurtNapiAddon.libcNewQurtStrcmp(s1.rawAddress.toString(), s2.rawAddress.toString()) as Int)

public actual fun strncmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    (newQurtNapiAddon.libcNewQurtStrncmp(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()) as Int)

public actual fun strcoll(s1: ConstPtr, s2: ConstPtr): CInt =
    (newQurtNapiAddon.libcNewQurtStrcoll(s1.rawAddress.toString(), s2.rawAddress.toString()) as Int)

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    (newQurtNapiAddon.libcNewQurtStrxfrm(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toULong()

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrchr(s.rawAddress.toString(), c) as String).toLong())

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrrchr(s.rawAddress.toString(), c) as String).toLong())

public actual fun strspn(s: ConstPtr, accept: ConstPtr): SizeT =
    (newQurtNapiAddon.libcNewQurtStrspn(s.rawAddress.toString(), accept.rawAddress.toString()) as String).toULong()

public actual fun strcspn(s: ConstPtr, reject: ConstPtr): SizeT =
    (newQurtNapiAddon.libcNewQurtStrcspn(s.rawAddress.toString(), reject.rawAddress.toString()) as String).toULong()

public actual fun strpbrk(s: ConstPtr, accept: ConstPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrpbrk(s.rawAddress.toString(), accept.rawAddress.toString()) as String).toLong())

public actual fun strstr(haystack: ConstPtr, needle: ConstPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrstr(haystack.rawAddress.toString(), needle.rawAddress.toString()) as String).toLong())

public actual fun strtok(s: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrtok(s.rawAddress.toString(), delim.rawAddress.toString()) as String).toLong())

public actual fun strerror(errnum: CInt): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtStrerror(errnum) as String).toLong())

public actual fun memchr(s: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtMemchr(s.rawAddress.toString(), c, n.toLong().toString()) as String).toLong())

public actual fun memcmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    (newQurtNapiAddon.libcNewQurtMemcmp(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()) as Int)

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(s: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((newQurtNapiAddon.libcNewQurtMemset(s.rawAddress.toString(), c, n.toLong().toString()) as String).toLong())

public actual fun fork(): PidT =
    (newQurtNapiAddon.libcNewQurtFork() as Int)

public actual fun execve(filename: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (newQurtNapiAddon.libcNewQurtExecve(filename.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun isalnum(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsalnum(c) as Int)

public actual fun isalpha(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsalpha(c) as Int)

public actual fun iscntrl(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIscntrl(c) as Int)

public actual fun isdigit(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsdigit(c) as Int)

public actual fun isgraph(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsgraph(c) as Int)

public actual fun islower(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIslower(c) as Int)

public actual fun isprint(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsprint(c) as Int)

public actual fun ispunct(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIspunct(c) as Int)

public actual fun isspace(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsspace(c) as Int)

public actual fun isupper(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsupper(c) as Int)

public actual fun isxdigit(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtIsxdigit(c) as Int)

public actual fun tolower(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtTolower(c) as Int)

public actual fun toupper(c: CInt): CInt =
    (newQurtNapiAddon.libcNewQurtToupper(c) as Int)
