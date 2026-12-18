@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

private object NewQurtJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "libc_jni.dll"
                "macos" -> "liblibc_jni.dylib"
                else -> "liblibc_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) continue
            val candidate = java.io.File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val preferDebug =
            System.getProperty("kotlinmania.ffi.debug", "").equals("true", ignoreCase = true) ||
                System.getenv("KOTLINMANIA_FFI_DEBUG").let { it == "1" || it.equals("true", ignoreCase = true) }
        val resourcePaths =
            if (preferDebug) {
                listOf(
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/debug/$libFileName",
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/$libFileName",
                )
            } else {
                listOf(
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/$libFileName",
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/debug/$libFileName",
                )
            }
        val stream =
            resourcePaths.firstNotNullOfOrNull { path ->
                NewQurtJniBridge::class.java.classLoader?.getResourceAsStream(path)
            }
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted =
                java.nio.file.Files
                    .createTempFile("libc_jni-", suffix)
                    .toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
        }
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcNewQurtOpendir(name: Long): Long

    @JvmStatic
    external fun libcNewQurtReaddir(dirp: Long): Long

    @JvmStatic
    external fun libcNewQurtClosedir(dirp: Long): Int

    @JvmStatic
    external fun libcNewQurtMkdir(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadAttrSetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcNewQurtClockGetcpuclockid(pid: Int, clockId: Long): Int

    @JvmStatic
    external fun libcNewQurtSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcNewQurtSemClose(sem: Long): Int

    @JvmStatic
    external fun libcNewQurtSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcNewQurtAlignedAlloc(alignment: Long, size: Long): Long

    @JvmStatic
    external fun libcNewQurtStrlen(s: Long): Long

    @JvmStatic
    external fun libcNewQurtStrcpy(dest: Long, src: Long): Long

    @JvmStatic
    external fun libcNewQurtStrncpy(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcNewQurtStrcat(dest: Long, src: Long): Long

    @JvmStatic
    external fun libcNewQurtStrncat(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcNewQurtStrcmp(s1: Long, s2: Long): Int

    @JvmStatic
    external fun libcNewQurtStrncmp(s1: Long, s2: Long, n: Long): Int

    @JvmStatic
    external fun libcNewQurtStrcoll(s1: Long, s2: Long): Int

    @JvmStatic
    external fun libcNewQurtStrxfrm(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcNewQurtStrchr(s: Long, c: Int): Long

    @JvmStatic
    external fun libcNewQurtStrrchr(s: Long, c: Int): Long

    @JvmStatic
    external fun libcNewQurtStrspn(s: Long, accept: Long): Long

    @JvmStatic
    external fun libcNewQurtStrcspn(s: Long, reject: Long): Long

    @JvmStatic
    external fun libcNewQurtStrpbrk(s: Long, accept: Long): Long

    @JvmStatic
    external fun libcNewQurtStrstr(haystack: Long, needle: Long): Long

    @JvmStatic
    external fun libcNewQurtStrtok(s: Long, delim: Long): Long

    @JvmStatic
    external fun libcNewQurtStrerror(errnum: Int): Long

    @JvmStatic
    external fun libcNewQurtMemchr(s: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcNewQurtMemcmp(s1: Long, s2: Long, n: Long): Int

    @JvmStatic
    external fun libcNewQurtMemcpy(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcNewQurtMemmove(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcNewQurtMemset(s: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcNewQurtFork(): Int

    @JvmStatic
    external fun libcNewQurtExecve(filename: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcNewQurtIsalnum(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsalpha(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIscntrl(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsdigit(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsgraph(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIslower(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsprint(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIspunct(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsspace(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsupper(c: Int): Int

    @JvmStatic
    external fun libcNewQurtIsxdigit(c: Int): Int

    @JvmStatic
    external fun libcNewQurtTolower(c: Int): Int

    @JvmStatic
    external fun libcNewQurtToupper(c: Int): Int
}

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtOpendir(name.rawAddress))

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtReaddir(dirp.rawAddress))

public actual fun closedir(dirp: ConstPtr): CInt =
    NewQurtJniBridge.libcNewQurtClosedir(dirp.rawAddress).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    NewQurtJniBridge.libcNewQurtMkdir(path.rawAddress, mode.toInt()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    NewQurtJniBridge.libcNewQurtPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    NewQurtJniBridge.libcNewQurtPthreadAttrSetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.toLong()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clockId: MutPtr): CInt =
    NewQurtJniBridge.libcNewQurtClockGetcpuclockid(pid.toInt(), clockId.rawAddress).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun semClose(sem: MutPtr): CInt =
    NewQurtJniBridge.libcNewQurtSemClose(sem.rawAddress).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    NewQurtJniBridge.libcNewQurtSemUnlink(name.rawAddress).toCInt()

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtAlignedAlloc(alignment.toLong(), size.toLong()))

public actual fun strlen(s: ConstPtr): SizeT =
    NewQurtJniBridge.libcNewQurtStrlen(s.rawAddress).toUsize()

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrcpy(dest.rawAddress, src.rawAddress))

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrncpy(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun strcat(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrcat(dest.rawAddress, src.rawAddress))

public actual fun strncat(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrncat(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun strcmp(s1: ConstPtr, s2: ConstPtr): CInt =
    NewQurtJniBridge.libcNewQurtStrcmp(s1.rawAddress, s2.rawAddress).toCInt()

public actual fun strncmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    NewQurtJniBridge.libcNewQurtStrncmp(s1.rawAddress, s2.rawAddress, n.toLong()).toCInt()

public actual fun strcoll(s1: ConstPtr, s2: ConstPtr): CInt =
    NewQurtJniBridge.libcNewQurtStrcoll(s1.rawAddress, s2.rawAddress).toCInt()

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    NewQurtJniBridge.libcNewQurtStrxfrm(dest.rawAddress, src.rawAddress, n.toLong()).toUsize()

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrchr(s.rawAddress, c.toInt()))

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrrchr(s.rawAddress, c.toInt()))

public actual fun strspn(s: ConstPtr, accept: ConstPtr): SizeT =
    NewQurtJniBridge.libcNewQurtStrspn(s.rawAddress, accept.rawAddress).toUsize()

public actual fun strcspn(s: ConstPtr, reject: ConstPtr): SizeT =
    NewQurtJniBridge.libcNewQurtStrcspn(s.rawAddress, reject.rawAddress).toUsize()

public actual fun strpbrk(s: ConstPtr, accept: ConstPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrpbrk(s.rawAddress, accept.rawAddress))

public actual fun strstr(haystack: ConstPtr, needle: ConstPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrstr(haystack.rawAddress, needle.rawAddress))

public actual fun strtok(s: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrtok(s.rawAddress, delim.rawAddress))

public actual fun strerror(errnum: CInt): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtStrerror(errnum.toInt()))

public actual fun memchr(s: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtMemchr(s.rawAddress, c.toInt(), n.toLong()))

public actual fun memcmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    NewQurtJniBridge.libcNewQurtMemcmp(s1.rawAddress, s2.rawAddress, n.toLong()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtMemcpy(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtMemmove(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memset(s: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(NewQurtJniBridge.libcNewQurtMemset(s.rawAddress, c.toInt(), n.toLong()))

public actual fun fork(): PidT =
    NewQurtJniBridge.libcNewQurtFork().toCInt()

public actual fun execve(filename: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    NewQurtJniBridge.libcNewQurtExecve(filename.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun isalnum(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsalnum(c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsalpha(c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIscntrl(c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsdigit(c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsgraph(c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIslower(c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsprint(c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIspunct(c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsspace(c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsupper(c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtIsxdigit(c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtTolower(c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    NewQurtJniBridge.libcNewQurtToupper(c.toInt()).toCInt()
