@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtOpendir")
private external fun wasiLibcNewQurtOpendir(p0: Int): Int

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtOpendir(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtReaddir")
private external fun wasiLibcNewQurtReaddir(p0: Int): Int

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtReaddir(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtClosedir")
private external fun wasiLibcNewQurtClosedir(p0: Int): Int

public actual fun closedir(dirp: ConstPtr): CInt =
    wasiLibcNewQurtClosedir(dirp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtMkdir")
private external fun wasiLibcNewQurtMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcNewQurtMkdir(path.rawAddress.toInt(), mode.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadAttrGetstack")
private external fun wasiLibcNewQurtPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcNewQurtPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadAttrSetstack")
private external fun wasiLibcNewQurtPthreadAttrSetstack(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasiLibcNewQurtPthreadAttrSetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtClockGetcpuclockid")
private external fun wasiLibcNewQurtClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clockId: MutPtr): CInt =
    wasiLibcNewQurtClockGetcpuclockid(pid, clockId.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemOpen")
private external fun wasiLibcNewQurtSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcNewQurtSemOpen(name.rawAddress.toInt(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemClose")
private external fun wasiLibcNewQurtSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcNewQurtSemClose(sem.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSemUnlink")
private external fun wasiLibcNewQurtSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcNewQurtSemUnlink(name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtAlignedAlloc")
private external fun wasiLibcNewQurtAlignedAlloc(p0: Long, p1: Long): Int

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtAlignedAlloc(alignment.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrlen")
private external fun wasiLibcNewQurtStrlen(p0: Int): Long

public actual fun strlen(s: ConstPtr): SizeT =
    wasiLibcNewQurtStrlen(s.rawAddress.toInt()).toULong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrcpy")
private external fun wasiLibcNewQurtStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStrcpy(dest.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrncpy")
private external fun wasiLibcNewQurtStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtStrncpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrcat")
private external fun wasiLibcNewQurtStrcat(p0: Int, p1: Int): Int

public actual fun strcat(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStrcat(dest.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrncat")
private external fun wasiLibcNewQurtStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtStrncat(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrcmp")
private external fun wasiLibcNewQurtStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcNewQurtStrcmp(s1.rawAddress.toInt(), s2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrncmp")
private external fun wasiLibcNewQurtStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcNewQurtStrncmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrcoll")
private external fun wasiLibcNewQurtStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(s1: ConstPtr, s2: ConstPtr): CInt =
    wasiLibcNewQurtStrcoll(s1.rawAddress.toInt(), s2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrxfrm")
private external fun wasiLibcNewQurtStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasiLibcNewQurtStrxfrm(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toULong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrchr")
private external fun wasiLibcNewQurtStrchr(p0: Int, p1: Int): Int

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcNewQurtStrchr(s.rawAddress.toInt(), c).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrrchr")
private external fun wasiLibcNewQurtStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcNewQurtStrrchr(s.rawAddress.toInt(), c).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrspn")
private external fun wasiLibcNewQurtStrspn(p0: Int, p1: Int): Long

public actual fun strspn(s: ConstPtr, accept: ConstPtr): SizeT =
    wasiLibcNewQurtStrspn(s.rawAddress.toInt(), accept.rawAddress.toInt()).toULong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrcspn")
private external fun wasiLibcNewQurtStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(s: ConstPtr, reject: ConstPtr): SizeT =
    wasiLibcNewQurtStrcspn(s.rawAddress.toInt(), reject.rawAddress.toInt()).toULong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrpbrk")
private external fun wasiLibcNewQurtStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(s: ConstPtr, accept: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStrpbrk(s.rawAddress.toInt(), accept.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrstr")
private external fun wasiLibcNewQurtStrstr(p0: Int, p1: Int): Int

public actual fun strstr(haystack: ConstPtr, needle: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStrstr(haystack.rawAddress.toInt(), needle.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrtok")
private external fun wasiLibcNewQurtStrtok(p0: Int, p1: Int): Int

public actual fun strtok(s: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStrtok(s.rawAddress.toInt(), delim.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStrerror")
private external fun wasiLibcNewQurtStrerror(p0: Int): Int

public actual fun strerror(errnum: CInt): MutPtr =
    MutPtr(wasiLibcNewQurtStrerror(errnum).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtMemchr")
private external fun wasiLibcNewQurtMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(s: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtMemchr(s.rawAddress.toInt(), c, n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtMemcmp")
private external fun wasiLibcNewQurtMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    wasiLibcNewQurtMemcmp(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtMemcpy")
private external fun wasiLibcNewQurtMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtMemmove")
private external fun wasiLibcNewQurtMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtMemset")
private external fun wasiLibcNewQurtMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(s: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtMemset(s.rawAddress.toInt(), c, n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtFork")
private external fun wasiLibcNewQurtFork(): Int

public actual fun fork(): PidT =
    wasiLibcNewQurtFork()

@kotlin.wasm.WasmImport("libc", "libcNewQurtExecve")
private external fun wasiLibcNewQurtExecve(p0: Int, p1: Int, p2: Int): Int

public actual fun execve(filename: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcNewQurtExecve(filename.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsalnum")
private external fun wasiLibcNewQurtIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcNewQurtIsalnum(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsalpha")
private external fun wasiLibcNewQurtIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcNewQurtIsalpha(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIscntrl")
private external fun wasiLibcNewQurtIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcNewQurtIscntrl(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsdigit")
private external fun wasiLibcNewQurtIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcNewQurtIsdigit(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsgraph")
private external fun wasiLibcNewQurtIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcNewQurtIsgraph(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIslower")
private external fun wasiLibcNewQurtIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcNewQurtIslower(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsprint")
private external fun wasiLibcNewQurtIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcNewQurtIsprint(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIspunct")
private external fun wasiLibcNewQurtIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcNewQurtIspunct(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsspace")
private external fun wasiLibcNewQurtIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcNewQurtIsspace(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsupper")
private external fun wasiLibcNewQurtIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcNewQurtIsupper(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtIsxdigit")
private external fun wasiLibcNewQurtIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcNewQurtIsxdigit(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtTolower")
private external fun wasiLibcNewQurtTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcNewQurtTolower(c)

@kotlin.wasm.WasmImport("libc", "libcNewQurtToupper")
private external fun wasiLibcNewQurtToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcNewQurtToupper(c)
