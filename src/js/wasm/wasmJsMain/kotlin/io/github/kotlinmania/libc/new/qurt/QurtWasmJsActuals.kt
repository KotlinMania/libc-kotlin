@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtNapiAddon(): JsAny?

private val newQurtNapiAddon: JsAny? = loadNewQurtNapiAddon()

@JsFun("(addon, p0) => addon.libcNewQurtOpendir(p0)")
private external fun wasmLibcNewQurtOpendir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtReaddir(p0)")
private external fun wasmLibcNewQurtReaddir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtClosedir(p0)")
private external fun wasmLibcNewQurtClosedir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtMkdir(p0, p1)")
private external fun wasmLibcNewQurtMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadAttrSetstack(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadAttrSetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtClockGetcpuclockid(p0, p1)")
private external fun wasmLibcNewQurtClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcNewQurtSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcNewQurtSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcNewQurtSemClose(p0)")
private external fun wasmLibcNewQurtSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSemUnlink(p0)")
private external fun wasmLibcNewQurtSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtAlignedAlloc(p0, p1)")
private external fun wasmLibcNewQurtAlignedAlloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStrlen(p0)")
private external fun wasmLibcNewQurtStrlen(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrcpy(p0, p1)")
private external fun wasmLibcNewQurtStrcpy(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStrncpy(p0, p1, p2)")
private external fun wasmLibcNewQurtStrncpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrcat(p0, p1)")
private external fun wasmLibcNewQurtStrcat(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStrncat(p0, p1, p2)")
private external fun wasmLibcNewQurtStrncat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrcmp(p0, p1)")
private external fun wasmLibcNewQurtStrcmp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStrncmp(p0, p1, p2)")
private external fun wasmLibcNewQurtStrncmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrcoll(p0, p1)")
private external fun wasmLibcNewQurtStrcoll(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStrxfrm(p0, p1, p2)")
private external fun wasmLibcNewQurtStrxfrm(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrchr(p0, p1)")
private external fun wasmLibcNewQurtStrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrrchr(p0, p1)")
private external fun wasmLibcNewQurtStrrchr(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrspn(p0, p1)")
private external fun wasmLibcNewQurtStrspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrcspn(p0, p1)")
private external fun wasmLibcNewQurtStrcspn(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrpbrk(p0, p1)")
private external fun wasmLibcNewQurtStrpbrk(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrstr(p0, p1)")
private external fun wasmLibcNewQurtStrstr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStrtok(p0, p1)")
private external fun wasmLibcNewQurtStrtok(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStrerror(p0)")
private external fun wasmLibcNewQurtStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtMemchr(p0, p1, p2)")
private external fun wasmLibcNewQurtMemchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtMemcmp(p0, p1, p2)")
private external fun wasmLibcNewQurtMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtMemcpy(p0, p1, p2)")
private external fun wasmLibcNewQurtMemcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtMemmove(p0, p1, p2)")
private external fun wasmLibcNewQurtMemmove(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtMemset(p0, p1, p2)")
private external fun wasmLibcNewQurtMemset(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon) => addon.libcNewQurtFork()")
private external fun wasmLibcNewQurtFork(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtExecve(p0, p1, p2)")
private external fun wasmLibcNewQurtExecve(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsalnum(p0)")
private external fun wasmLibcNewQurtIsalnum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsalpha(p0)")
private external fun wasmLibcNewQurtIsalpha(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIscntrl(p0)")
private external fun wasmLibcNewQurtIscntrl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsdigit(p0)")
private external fun wasmLibcNewQurtIsdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsgraph(p0)")
private external fun wasmLibcNewQurtIsgraph(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIslower(p0)")
private external fun wasmLibcNewQurtIslower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsprint(p0)")
private external fun wasmLibcNewQurtIsprint(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIspunct(p0)")
private external fun wasmLibcNewQurtIspunct(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsspace(p0)")
private external fun wasmLibcNewQurtIsspace(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsupper(p0)")
private external fun wasmLibcNewQurtIsupper(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtIsxdigit(p0)")
private external fun wasmLibcNewQurtIsxdigit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtTolower(p0)")
private external fun wasmLibcNewQurtTolower(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtToupper(p0)")
private external fun wasmLibcNewQurtToupper(addon: JsAny?, p0: Int): Int

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtOpendir(newQurtNapiAddon, name.rawAddress.toString()).toLong())

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtReaddir(newQurtNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun closedir(dirp: ConstPtr): CInt =
    wasmLibcNewQurtClosedir(newQurtNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcNewQurtMkdir(newQurtNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcNewQurtPthreadAttrGetstack(newQurtNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasmLibcNewQurtPthreadAttrSetstack(newQurtNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clockId: MutPtr): CInt =
    wasmLibcNewQurtClockGetcpuclockid(newQurtNapiAddon, pid.toInt(), clockId.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcNewQurtSemOpen(newQurtNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcNewQurtSemClose(newQurtNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcNewQurtSemUnlink(newQurtNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtAlignedAlloc(newQurtNapiAddon, alignment.toLong().toString(), size.toLong().toString()).toLong())

public actual fun strlen(s: ConstPtr): SizeT =
    wasmLibcNewQurtStrlen(newQurtNapiAddon, s.rawAddress.toString()).toULong().toUsize()

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStrcpy(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtStrncpy(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcat(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStrcat(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun strncat(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtStrncat(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun strcmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasmLibcNewQurtStrcmp(newQurtNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString()).toCInt()

public actual fun strncmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasmLibcNewQurtStrncmp(newQurtNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun strcoll(s1: ConstPtr, s2: ConstPtr): CInt =
    wasmLibcNewQurtStrcoll(newQurtNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString()).toCInt()

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasmLibcNewQurtStrxfrm(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toULong().toUsize()

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcNewQurtStrchr(newQurtNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcNewQurtStrrchr(newQurtNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun strspn(s: ConstPtr, accept: ConstPtr): SizeT =
    wasmLibcNewQurtStrspn(newQurtNapiAddon, s.rawAddress.toString(), accept.rawAddress.toString()).toULong().toUsize()

public actual fun strcspn(s: ConstPtr, reject: ConstPtr): SizeT =
    wasmLibcNewQurtStrcspn(newQurtNapiAddon, s.rawAddress.toString(), reject.rawAddress.toString()).toULong().toUsize()

public actual fun strpbrk(s: ConstPtr, accept: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStrpbrk(newQurtNapiAddon, s.rawAddress.toString(), accept.rawAddress.toString()).toLong())

public actual fun strstr(haystack: ConstPtr, needle: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStrstr(newQurtNapiAddon, haystack.rawAddress.toString(), needle.rawAddress.toString()).toLong())

public actual fun strtok(s: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStrtok(newQurtNapiAddon, s.rawAddress.toString(), delim.rawAddress.toString()).toLong())

public actual fun strerror(errnum: CInt): MutPtr =
    MutPtr(wasmLibcNewQurtStrerror(newQurtNapiAddon, errnum.toInt()).toLong())

public actual fun memchr(s: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtMemchr(newQurtNapiAddon, s.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memcmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasmLibcNewQurtMemcmp(newQurtNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtMemcpy(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtMemmove(newQurtNapiAddon, dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun memset(s: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtMemset(newQurtNapiAddon, s.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun fork(): PidT =
    wasmLibcNewQurtFork(newQurtNapiAddon).toCInt()

public actual fun execve(filename: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcNewQurtExecve(newQurtNapiAddon, filename.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun isalnum(c: CInt): CInt =
    wasmLibcNewQurtIsalnum(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    wasmLibcNewQurtIsalpha(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    wasmLibcNewQurtIscntrl(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    wasmLibcNewQurtIsdigit(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    wasmLibcNewQurtIsgraph(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    wasmLibcNewQurtIslower(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    wasmLibcNewQurtIsprint(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    wasmLibcNewQurtIspunct(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    wasmLibcNewQurtIsspace(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    wasmLibcNewQurtIsupper(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    wasmLibcNewQurtIsxdigit(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    wasmLibcNewQurtTolower(newQurtNapiAddon, c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    wasmLibcNewQurtToupper(newQurtNapiAddon, c.toInt()).toCInt()
