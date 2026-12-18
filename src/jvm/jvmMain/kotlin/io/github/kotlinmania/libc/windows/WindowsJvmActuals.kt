@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.*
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

private object WindowsJniBridge {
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
                WindowsJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcWindowsPrintf(format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWindowsFprintf(stream: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWindowsIsalnum(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsalpha(c: Int): Int

    @JvmStatic
    external fun libcWindowsIscntrl(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsdigit(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsgraph(c: Int): Int

    @JvmStatic
    external fun libcWindowsIslower(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsprint(c: Int): Int

    @JvmStatic
    external fun libcWindowsIspunct(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsspace(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsupper(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsxdigit(c: Int): Int

    @JvmStatic
    external fun libcWindowsIsblank(c: Int): Int

    @JvmStatic
    external fun libcWindowsTolower(c: Int): Int

    @JvmStatic
    external fun libcWindowsToupper(c: Int): Int

    @JvmStatic
    external fun libcWindowsQsort(base: Long, num: Long, size: Long, compar: Long)

    @JvmStatic
    external fun libcWindowsQsortS(base: Long, num: Long, size: Long, compar: Long, arg: Long)

    @JvmStatic
    external fun libcWindowsFopen(filename: Long, mode: Long): Long

    @JvmStatic
    external fun libcWindowsFreopen(filename: Long, mode: Long, file: Long): Long

    @JvmStatic
    external fun libcWindowsFflush(file: Long): Int

    @JvmStatic
    external fun libcWindowsFclose(file: Long): Int

    @JvmStatic
    external fun libcWindowsRemove(filename: Long): Int

    @JvmStatic
    external fun libcWindowsRename(oldname: Long, newname: Long): Int

    @JvmStatic
    external fun libcWindowsTmpfile(): Long

    @JvmStatic
    external fun libcWindowsSetvbuf(stream: Long, buffer: Long, mode: Int, size: Long): Int

    @JvmStatic
    external fun libcWindowsSetbuf(stream: Long, buf: Long)

    @JvmStatic
    external fun libcWindowsGetchar(): Int

    @JvmStatic
    external fun libcWindowsPutchar(c: Int): Int

    @JvmStatic
    external fun libcWindowsFgetc(stream: Long): Int

    @JvmStatic
    external fun libcWindowsFgets(buf: Long, n: Int, stream: Long): Long

    @JvmStatic
    external fun libcWindowsFputc(c: Int, stream: Long): Int

    @JvmStatic
    external fun libcWindowsFputs(s: Long, stream: Long): Int

    @JvmStatic
    external fun libcWindowsPuts(s: Long): Int

    @JvmStatic
    external fun libcWindowsUngetc(c: Int, stream: Long): Int

    @JvmStatic
    external fun libcWindowsFread(ptr: Long, size: Long, nobj: Long, stream: Long): Long

    @JvmStatic
    external fun libcWindowsFwrite(ptr: Long, size: Long, nobj: Long, stream: Long): Long

    @JvmStatic
    external fun libcWindowsFseek(stream: Long, offset: Long, whence: Int): Int

    @JvmStatic
    external fun libcWindowsFtell(stream: Long): Long

    @JvmStatic
    external fun libcWindowsRewind(stream: Long)

    @JvmStatic
    external fun libcWindowsFgetpos(stream: Long, ptr: Long): Int

    @JvmStatic
    external fun libcWindowsFsetpos(stream: Long, ptr: Long): Int

    @JvmStatic
    external fun libcWindowsFeof(stream: Long): Int

    @JvmStatic
    external fun libcWindowsFerror(stream: Long): Int

    @JvmStatic
    external fun libcWindowsPerror(s: Long)

    @JvmStatic
    external fun libcWindowsAtof(s: Long): Double

    @JvmStatic
    external fun libcWindowsAtoi(s: Long): Int

    @JvmStatic
    external fun libcWindowsAtol(s: Long): Long

    @JvmStatic
    external fun libcWindowsAtoll(s: Long): Long

    @JvmStatic
    external fun libcWindowsStrtod(s: Long, endp: Long): Double

    @JvmStatic
    external fun libcWindowsStrtof(s: Long, endp: Long): Float

    @JvmStatic
    external fun libcWindowsStrtol(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWindowsStrtoll(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWindowsStrtoul(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWindowsStrtoull(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWindowsCalloc(nobj: Long, size: Long): Long

    @JvmStatic
    external fun libcWindowsMalloc(size: Long): Long

    @JvmStatic
    external fun libcWindowsMsize(p: Long): Long

    @JvmStatic
    external fun libcWindowsRealloc(p: Long, size: Long): Long

    @JvmStatic
    external fun libcWindowsFree(p: Long)

    @JvmStatic
    external fun libcWindowsAbort()

    @JvmStatic
    external fun libcWindowsExit(status: Int)

    @JvmStatic
    external fun libcWindowsAtexit(cb: Long): Int

    @JvmStatic
    external fun libcWindowsSystem(s: Long): Int

    @JvmStatic
    external fun libcWindowsGetenv(s: Long): Long

    @JvmStatic
    external fun libcWindowsStrcpy(dst: Long, src: Long): Long

    @JvmStatic
    external fun libcWindowsStrncpy(dst: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWindowsStrcat(s: Long, ct: Long): Long

    @JvmStatic
    external fun libcWindowsStrncat(s: Long, ct: Long, n: Long): Long

    @JvmStatic
    external fun libcWindowsStrcmp(cs: Long, ct: Long): Int

    @JvmStatic
    external fun libcWindowsStrncmp(cs: Long, ct: Long, n: Long): Int

    @JvmStatic
    external fun libcWindowsStrcoll(cs: Long, ct: Long): Int

    @JvmStatic
    external fun libcWindowsStrchr(cs: Long, c: Int): Long

    @JvmStatic
    external fun libcWindowsStrrchr(cs: Long, c: Int): Long

    @JvmStatic
    external fun libcWindowsStrspn(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWindowsStrcspn(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWindowsStrdup(cs: Long): Long

    @JvmStatic
    external fun libcWindowsStrpbrk(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWindowsStrstr(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWindowsStrlen(cs: Long): Long

    @JvmStatic
    external fun libcWindowsStrnlen(cs: Long, maxlen: Long): Long

    @JvmStatic
    external fun libcWindowsStrerror(n: Int): Long

    @JvmStatic
    external fun libcWindowsStrtok(s: Long, t: Long): Long

    @JvmStatic
    external fun libcWindowsStrxfrm(s: Long, ct: Long, n: Long): Long

    @JvmStatic
    external fun libcWindowsWcslen(buf: Long): Long

    @JvmStatic
    external fun libcWindowsWcsnlen(str: Long, numberOfElements: Long): Long

    @JvmStatic
    external fun libcWindowsWcstombs(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWindowsMemchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcWindowsMemcmp(cx: Long, ct: Long, n: Long): Int

    @JvmStatic
    external fun libcWindowsMemcpy(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWindowsMemmove(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWindowsMemset(dest: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcWindowsAbs(i: Int): Int

    @JvmStatic
    external fun libcWindowsLabs(i: Long): Long

    @JvmStatic
    external fun libcWindowsRand(): Int

    @JvmStatic
    external fun libcWindowsSrand(seed: Int)

    @JvmStatic
    external fun libcWindowsSignal(signum: Int, handler: Long): Long

    @JvmStatic
    external fun libcWindowsRaise(signum: Int): Int

    @JvmStatic
    external fun libcWindowsClock(): Int

    @JvmStatic
    external fun libcWindowsCtime(sourceTime: Long): Long

    @JvmStatic
    external fun libcWindowsDifftime(timeEnd: Long, timeStart: Long): Double

    @JvmStatic
    external fun libcWindowsGmtimeS(destTime: Long, srcTime: Long): Int

    @JvmStatic
    external fun libcWindowsGetDaylight(hours: Long): Int

    @JvmStatic
    external fun libcWindowsGetDstbias(seconds: Long): Int

    @JvmStatic
    external fun libcWindowsGetTimezone(seconds: Long): Int

    @JvmStatic
    external fun libcWindowsGetTzname(pReturnValue: Long, timeZoneName: Long, sizeInBytes: Long, index: Int): Int

    @JvmStatic
    external fun libcWindowsLocaltimeS(tmDest: Long, sourceTime: Long): Int

    @JvmStatic
    external fun libcWindowsTime(destTime: Long): Long

    @JvmStatic
    external fun libcWindowsTzset()

    @JvmStatic
    external fun libcWindowsChmod(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcWindowsWchmod(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcWindowsMkdir(path: Long): Int

    @JvmStatic
    external fun libcWindowsWrmdir(path: Long): Int

    @JvmStatic
    external fun libcWindowsFstat(fildes: Int, buf: Long): Int

    @JvmStatic
    external fun libcWindowsStat(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcWindowsWstat(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcWindowsWutime(file: Long, buf: Long): Int

    @JvmStatic
    external fun libcWindowsPopen(command: Long, mode: Long): Long

    @JvmStatic
    external fun libcWindowsPclose(stream: Long): Int

    @JvmStatic
    external fun libcWindowsFdopen(fd: Int, mode: Long): Long

    @JvmStatic
    external fun libcWindowsFileno(stream: Long): Int

    @JvmStatic
    external fun libcWindowsOpen(path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWindowsWopen(path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWindowsCreat(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcWindowsAccess(path: Long, amode: Int): Int

    @JvmStatic
    external fun libcWindowsChdir(dir: Long): Int

    @JvmStatic
    external fun libcWindowsClose(fd: Int): Int

    @JvmStatic
    external fun libcWindowsDup(fd: Int): Int

    @JvmStatic
    external fun libcWindowsDup2(src: Int, dst: Int): Int

    @JvmStatic
    external fun libcWindowsExecl(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsWexecl(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsExecle(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsWexecle(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsExeclp(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsWexeclp(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsExeclpe(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsWexeclpe(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcWindowsExecv(prog: Long, argv: Long): Long

    @JvmStatic
    external fun libcWindowsExecve(prog: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcWindowsExecvp(c: Long, argv: Long): Int

    @JvmStatic
    external fun libcWindowsExecvpe(c: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcWindowsWexecv(prog: Long, argv: Long): Long

    @JvmStatic
    external fun libcWindowsWexecve(prog: Long, argv: Long, envp: Long): Long

    @JvmStatic
    external fun libcWindowsWexecvp(c: Long, argv: Long): Long

    @JvmStatic
    external fun libcWindowsWexecvpe(c: Long, argv: Long, envp: Long): Long

    @JvmStatic
    external fun libcWindowsGetcwd(buf: Long, size: Int): Long

    @JvmStatic
    external fun libcWindowsGetpid(): Int

    @JvmStatic
    external fun libcWindowsIsatty(fd: Int): Int

    @JvmStatic
    external fun libcWindowsLseek(fd: Int, offset: Long, origin: Int): Long

    @JvmStatic
    external fun libcWindowsLseek64(fd: Int, offset: Long, origin: Int): Long

    @JvmStatic
    external fun libcWindowsPipe(fds: Long, psize: Int, textmode: Int): Int

    @JvmStatic
    external fun libcWindowsRead(fd: Int, buf: Long, count: Int): Int

    @JvmStatic
    external fun libcWindowsRmdir(path: Long): Int

    @JvmStatic
    external fun libcWindowsUnlink(c: Long): Int

    @JvmStatic
    external fun libcWindowsWrite(fd: Int, buf: Long, count: Int): Int

    @JvmStatic
    external fun libcWindowsCommit(fd: Int): Int

    @JvmStatic
    external fun libcWindowsGetOsfhandle(fd: Int): Long

    @JvmStatic
    external fun libcWindowsOpenOsfhandle(osfhandle: Long, flags: Int): Int

    @JvmStatic
    external fun libcWindowsSetlocale(category: Int, locale: Long): Long

    @JvmStatic
    external fun libcWindowsWsetlocale(category: Int, locale: Long): Long

    @JvmStatic
    external fun libcWindowsAlignedMalloc(size: Long, alignment: Long): Long

    @JvmStatic
    external fun libcWindowsAlignedFree(ptr: Long)

    @JvmStatic
    external fun libcWindowsAlignedRealloc(memblock: Long, size: Long, alignment: Long): Long

    @JvmStatic
    external fun libcWindowsPutenv(envstring: Long): Int

    @JvmStatic
    external fun libcWindowsWputenv(envstring: Long): Int

    @JvmStatic
    external fun libcWindowsPutenvS(envstring: Long, valueString: Long): Int

    @JvmStatic
    external fun libcWindowsWputenvS(envstring: Long, valueString: Long): Int

    @JvmStatic
    external fun libcWindowsListen(s: Long, backlog: Int): Int

    @JvmStatic
    external fun libcWindowsAccept(s: Long, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcWindowsBind(s: Long, name: Long, namelen: Int): Int

    @JvmStatic
    external fun libcWindowsConnect(s: Long, name: Long, namelen: Int): Int

    @JvmStatic
    external fun libcWindowsGetpeername(s: Long, name: Long, nameln: Long): Int

    @JvmStatic
    external fun libcWindowsGetsockname(s: Long, name: Long, nameln: Long): Int

    @JvmStatic
    external fun libcWindowsGetsockopt(s: Long, level: Int, optname: Int, optval: Long, optlen: Long): Int

    @JvmStatic
    external fun libcWindowsRecvfrom(s: Long, buf: Long, len: Int, flags: Int, from: Long, fromlen: Long): Int

    @JvmStatic
    external fun libcWindowsSendto(s: Long, buf: Long, len: Int, flags: Int, to: Long, tolen: Int): Int

    @JvmStatic
    external fun libcWindowsSetsockopt(s: Long, level: Int, optname: Int, optval: Long, optlen: Int): Int

    @JvmStatic
    external fun libcWindowsSocket(af: Int, socketType: Int, protocol: Int): Long
}

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    WindowsJniBridge.libcWindowsPrintf(format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    WindowsJniBridge.libcWindowsFprintf(stream.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun isalnum(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsalnum(c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsalpha(c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIscntrl(c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsdigit(c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsgraph(c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIslower(c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsprint(c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIspunct(c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsspace(c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsupper(c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsxdigit(c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    WindowsJniBridge.libcWindowsIsblank(c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    WindowsJniBridge.libcWindowsTolower(c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    WindowsJniBridge.libcWindowsToupper(c.toInt()).toCInt()

public actual fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?) {
    WindowsJniBridge.libcWindowsQsort(base.rawAddress, num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L))
}

public actual fun qsortS(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    WindowsJniBridge.libcWindowsQsortS(base.rawAddress, num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L), arg.rawAddress)
}

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsFopen(filename.rawAddress, mode.rawAddress))

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsFreopen(filename.rawAddress, mode.rawAddress, file.rawAddress))

public actual fun fflush(file: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFflush(file.rawAddress).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFclose(file.rawAddress).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsRemove(filename.rawAddress).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsRename(oldname.rawAddress, newname.rawAddress).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsTmpfile())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    WindowsJniBridge.libcWindowsSetvbuf(stream.rawAddress, buffer.rawAddress, mode.toInt(), size.toLong()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    WindowsJniBridge.libcWindowsSetbuf(stream.rawAddress, buf.rawAddress)
}

public actual fun getchar(): CInt =
    WindowsJniBridge.libcWindowsGetchar().toCInt()

public actual fun putchar(c: CInt): CInt =
    WindowsJniBridge.libcWindowsPutchar(c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFgetc(stream.rawAddress).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsFgets(buf.rawAddress, n.toInt(), stream.rawAddress))

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFputc(c.toInt(), stream.rawAddress).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFputs(s.rawAddress, stream.rawAddress).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsPuts(s.rawAddress).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsUngetc(c.toInt(), stream.rawAddress).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    WindowsJniBridge.libcWindowsFread(ptr.rawAddress, size.toLong(), nobj.toLong(), stream.rawAddress).toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    WindowsJniBridge.libcWindowsFwrite(ptr.rawAddress, size.toLong(), nobj.toLong(), stream.rawAddress).toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    WindowsJniBridge.libcWindowsFseek(stream.rawAddress, offset.toLong(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    WindowsJniBridge.libcWindowsFtell(stream.rawAddress).toCLong()

public actual fun rewind(stream: MutPtr) {
    WindowsJniBridge.libcWindowsRewind(stream.rawAddress)
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFgetpos(stream.rawAddress, ptr.rawAddress).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsFsetpos(stream.rawAddress, ptr.rawAddress).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFeof(stream.rawAddress).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFerror(stream.rawAddress).toCInt()

public actual fun perror(s: ConstPtr) {
    WindowsJniBridge.libcWindowsPerror(s.rawAddress)
}

public actual fun atof(s: ConstPtr): CDouble =
    WindowsJniBridge.libcWindowsAtof(s.rawAddress).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsAtoi(s.rawAddress).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    WindowsJniBridge.libcWindowsAtol(s.rawAddress).toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    WindowsJniBridge.libcWindowsAtoll(s.rawAddress).toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    WindowsJniBridge.libcWindowsStrtod(s.rawAddress, endp.rawAddress).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    WindowsJniBridge.libcWindowsStrtof(s.rawAddress, endp.rawAddress).toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    WindowsJniBridge.libcWindowsStrtol(s.rawAddress, endp.rawAddress, base.toInt()).toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    WindowsJniBridge.libcWindowsStrtoll(s.rawAddress, endp.rawAddress, base.toInt()).toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    WindowsJniBridge.libcWindowsStrtoul(s.rawAddress, endp.rawAddress, base.toInt()).toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    WindowsJniBridge.libcWindowsStrtoull(s.rawAddress, endp.rawAddress, base.toInt()).toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsCalloc(nobj.toLong(), size.toLong()))

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsMalloc(size.toLong()))

public actual fun msize(p: MutPtr): SizeT =
    WindowsJniBridge.libcWindowsMsize(p.rawAddress).toUsize()

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsRealloc(p.rawAddress, size.toLong()))

public actual fun free(p: MutPtr) {
    WindowsJniBridge.libcWindowsFree(p.rawAddress)
}

public actual fun abort(): Nothing {
    WindowsJniBridge.libcWindowsAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    WindowsJniBridge.libcWindowsExit(status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    WindowsJniBridge.libcWindowsAtexit(cb.rawAddress).toCInt()

public actual fun system(s: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsSystem(s.rawAddress).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsGetenv(s.rawAddress))

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrcpy(dst.rawAddress, src.rawAddress))

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrncpy(dst.rawAddress, src.rawAddress, n.toLong()))

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrcat(s.rawAddress, ct.rawAddress))

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrncat(s.rawAddress, ct.rawAddress, n.toLong()))

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsStrcmp(cs.rawAddress, ct.rawAddress).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    WindowsJniBridge.libcWindowsStrncmp(cs.rawAddress, ct.rawAddress, n.toLong()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsStrcoll(cs.rawAddress, ct.rawAddress).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrchr(cs.rawAddress, c.toInt()))

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrrchr(cs.rawAddress, c.toInt()))

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    WindowsJniBridge.libcWindowsStrspn(cs.rawAddress, ct.rawAddress).toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    WindowsJniBridge.libcWindowsStrcspn(cs.rawAddress, ct.rawAddress).toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrdup(cs.rawAddress))

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrpbrk(cs.rawAddress, ct.rawAddress))

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrstr(cs.rawAddress, ct.rawAddress))

public actual fun strlen(cs: ConstPtr): SizeT =
    WindowsJniBridge.libcWindowsStrlen(cs.rawAddress).toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    WindowsJniBridge.libcWindowsStrnlen(cs.rawAddress, maxlen.toLong()).toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrerror(n.toInt()))

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsStrtok(s.rawAddress, t.rawAddress))

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    WindowsJniBridge.libcWindowsStrxfrm(s.rawAddress, ct.rawAddress, n.toLong()).toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    WindowsJniBridge.libcWindowsWcslen(buf.rawAddress).toUsize()

public actual fun wcsnlen(str: ConstPtr, numberOfElements: SizeT): SizeT =
    WindowsJniBridge.libcWindowsWcsnlen(str.rawAddress, numberOfElements.toLong()).toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    WindowsJniBridge.libcWindowsWcstombs(dest.rawAddress, src.rawAddress, n.toLong()).toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsMemchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    WindowsJniBridge.libcWindowsMemcmp(cx.rawAddress, ct.rawAddress, n.toLong()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsMemcpy(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsMemmove(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsMemset(dest.rawAddress, c.toInt(), n.toLong()))

public actual fun abs(i: CInt): CInt =
    WindowsJniBridge.libcWindowsAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    WindowsJniBridge.libcWindowsLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    WindowsJniBridge.libcWindowsRand().toCInt()

public actual fun srand(seed: CUint) {
    WindowsJniBridge.libcWindowsSrand(seed.toInt())
}

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    WindowsJniBridge.libcWindowsSignal(signum.toInt(), handler.toLong()).toUsize()

public actual fun raise(signum: CInt): CInt =
    WindowsJniBridge.libcWindowsRaise(signum.toInt()).toCInt()

public actual fun clock(): ClockT =
    WindowsJniBridge.libcWindowsClock()

public actual fun ctime(sourceTime: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsCtime(sourceTime.rawAddress))

public actual fun difftime(timeEnd: TimeT, timeStart: TimeT): CDouble =
    WindowsJniBridge.libcWindowsDifftime(timeEnd, timeStart).toCDouble()

public actual fun gmtimeS(destTime: MutPtr, srcTime: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsGmtimeS(destTime.rawAddress, srcTime.rawAddress).toCInt()

public actual fun getDaylight(hours: MutPtr): ErrnoT =
    WindowsJniBridge.libcWindowsGetDaylight(hours.rawAddress).toCInt()

public actual fun getDstbias(seconds: MutPtr): ErrnoT =
    WindowsJniBridge.libcWindowsGetDstbias(seconds.rawAddress).toCInt()

public actual fun getTimezone(seconds: MutPtr): ErrnoT =
    WindowsJniBridge.libcWindowsGetTimezone(seconds.rawAddress).toCInt()

public actual fun getTzname(pReturnValue: MutPtr, timeZoneName: MutPtr, sizeInBytes: SizeT, index: CInt): ErrnoT =
    WindowsJniBridge.libcWindowsGetTzname(pReturnValue.rawAddress, timeZoneName.rawAddress, sizeInBytes.toLong(), index.toInt()).toCInt()

public actual fun localtimeS(tmDest: MutPtr, sourceTime: ConstPtr): ErrnoT =
    WindowsJniBridge.libcWindowsLocaltimeS(tmDest.rawAddress, sourceTime.rawAddress).toCInt()

public actual fun time(destTime: MutPtr): TimeT =
    WindowsJniBridge.libcWindowsTime(destTime.rawAddress)

public actual fun tzset() {
    WindowsJniBridge.libcWindowsTzset()
}

public actual fun chmod(path: ConstPtr, mode: CInt): CInt =
    WindowsJniBridge.libcWindowsChmod(path.rawAddress, mode.toInt()).toCInt()

public actual fun wchmod(path: ConstPtr, mode: CInt): CInt =
    WindowsJniBridge.libcWindowsWchmod(path.rawAddress, mode.toInt()).toCInt()

public actual fun mkdir(path: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsMkdir(path.rawAddress).toCInt()

public actual fun wrmdir(path: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsWrmdir(path.rawAddress).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFstat(fildes.toInt(), buf.rawAddress).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    WindowsJniBridge.libcWindowsStat(path.rawAddress, buf.rawAddress).toCInt()

public actual fun wstat(path: ConstPtr, buf: MutPtr): CInt =
    WindowsJniBridge.libcWindowsWstat(path.rawAddress, buf.rawAddress).toCInt()

public actual fun wutime(file: ConstPtr, buf: MutPtr): CInt =
    WindowsJniBridge.libcWindowsWutime(file.rawAddress, buf.rawAddress).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsPopen(command.rawAddress, mode.rawAddress))

public actual fun pclose(stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsPclose(stream.rawAddress).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsFdopen(fd.toInt(), mode.rawAddress))

public actual fun fileno(stream: MutPtr): CInt =
    WindowsJniBridge.libcWindowsFileno(stream.rawAddress).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    WindowsJniBridge.libcWindowsOpen(path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun wopen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    WindowsJniBridge.libcWindowsWopen(path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun creat(path: ConstPtr, mode: CInt): CInt =
    WindowsJniBridge.libcWindowsCreat(path.rawAddress, mode.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    WindowsJniBridge.libcWindowsAccess(path.rawAddress, amode.toInt()).toCInt()

public actual fun chdir(dir: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsChdir(dir.rawAddress).toCInt()

public actual fun close(fd: CInt): CInt =
    WindowsJniBridge.libcWindowsClose(fd.toInt()).toCInt()

public actual fun dup(fd: CInt): CInt =
    WindowsJniBridge.libcWindowsDup(fd.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    WindowsJniBridge.libcWindowsDup2(src.toInt(), dst.toInt()).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsExecl(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun wexecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsWexecl(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsExecle(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun wexecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsWexecle(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun execlp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsExeclp(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun wexeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsWexeclp(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun execlpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsExeclpe(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun wexeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    WindowsJniBridge.libcWindowsWexeclpe(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toIsize()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    WindowsJniBridge.libcWindowsExecv(prog.rawAddress, argv.rawAddress).toIsize()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsExecve(prog.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsExecvp(c.rawAddress, argv.rawAddress).toCInt()

public actual fun execvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsExecvpe(c.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun wexecv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    WindowsJniBridge.libcWindowsWexecv(prog.rawAddress, argv.rawAddress).toIsize()

public actual fun wexecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    WindowsJniBridge.libcWindowsWexecve(prog.rawAddress, argv.rawAddress, envp.rawAddress).toIsize()

public actual fun wexecvp(c: ConstPtr, argv: ConstPtr): IntptrT =
    WindowsJniBridge.libcWindowsWexecvp(c.rawAddress, argv.rawAddress).toIsize()

public actual fun wexecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    WindowsJniBridge.libcWindowsWexecvpe(c.rawAddress, argv.rawAddress, envp.rawAddress).toIsize()

public actual fun getcwd(buf: MutPtr, size: CInt): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsGetcwd(buf.rawAddress, size.toInt()))

public actual fun getpid(): CInt =
    WindowsJniBridge.libcWindowsGetpid().toCInt()

public actual fun isatty(fd: CInt): CInt =
    WindowsJniBridge.libcWindowsIsatty(fd.toInt()).toCInt()

public actual fun lseek(fd: CInt, offset: CLong, origin: CInt): CLong =
    WindowsJniBridge.libcWindowsLseek(fd.toInt(), offset.toLong(), origin.toInt()).toCLong()

public actual fun lseek64(fd: CInt, offset: CLonglong, origin: CInt): CLonglong =
    WindowsJniBridge.libcWindowsLseek64(fd.toInt(), offset.toLong(), origin.toInt()).toCLonglong()

public actual fun pipe(fds: MutPtr, psize: CUint, textmode: CInt): CInt =
    WindowsJniBridge.libcWindowsPipe(fds.rawAddress, psize.toInt(), textmode.toInt()).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: CUint): CInt =
    WindowsJniBridge.libcWindowsRead(fd.toInt(), buf.rawAddress, count.toInt()).toCInt()

public actual fun rmdir(path: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsRmdir(path.rawAddress).toCInt()

public actual fun unlink(c: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsUnlink(c.rawAddress).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: CUint): CInt =
    WindowsJniBridge.libcWindowsWrite(fd.toInt(), buf.rawAddress, count.toInt()).toCInt()

public actual fun commit(fd: CInt): CInt =
    WindowsJniBridge.libcWindowsCommit(fd.toInt()).toCInt()

public actual fun getOsfhandle(fd: CInt): IntptrT =
    WindowsJniBridge.libcWindowsGetOsfhandle(fd.toInt()).toIsize()

public actual fun openOsfhandle(osfhandle: IntptrT, flags: CInt): CInt =
    WindowsJniBridge.libcWindowsOpenOsfhandle(osfhandle.toLong(), flags.toInt()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsSetlocale(category.toInt(), locale.rawAddress))

public actual fun wsetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsWsetlocale(category.toInt(), locale.rawAddress))

public actual fun alignedMalloc(size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsAlignedMalloc(size.toLong(), alignment.toLong()))

public actual fun alignedFree(ptr: MutPtr) {
    WindowsJniBridge.libcWindowsAlignedFree(ptr.rawAddress)
}

public actual fun alignedRealloc(memblock: MutPtr, size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(WindowsJniBridge.libcWindowsAlignedRealloc(memblock.rawAddress, size.toLong(), alignment.toLong()))

public actual fun putenv(envstring: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsPutenv(envstring.rawAddress).toCInt()

public actual fun wputenv(envstring: ConstPtr): CInt =
    WindowsJniBridge.libcWindowsWputenv(envstring.rawAddress).toCInt()

public actual fun putenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    WindowsJniBridge.libcWindowsPutenvS(envstring.rawAddress, valueString.rawAddress).toCInt()

public actual fun wputenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    WindowsJniBridge.libcWindowsWputenvS(envstring.rawAddress, valueString.rawAddress).toCInt()

public actual fun listen(s: Socket, backlog: CInt): CInt =
    WindowsJniBridge.libcWindowsListen(s.toLong(), backlog.toInt()).toCInt()

public actual fun accept(s: Socket, addr: MutPtr, addrlen: MutPtr): Socket =
    WindowsJniBridge.libcWindowsAccept(s.toLong(), addr.rawAddress, addrlen.rawAddress).toUsize()

public actual fun bind(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    WindowsJniBridge.libcWindowsBind(s.toLong(), name.rawAddress, namelen.toInt()).toCInt()

public actual fun connect(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    WindowsJniBridge.libcWindowsConnect(s.toLong(), name.rawAddress, namelen.toInt()).toCInt()

public actual fun getpeername(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    WindowsJniBridge.libcWindowsGetpeername(s.toLong(), name.rawAddress, nameln.rawAddress).toCInt()

public actual fun getsockname(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    WindowsJniBridge.libcWindowsGetsockname(s.toLong(), name.rawAddress, nameln.rawAddress).toCInt()

public actual fun getsockopt(s: Socket, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    WindowsJniBridge.libcWindowsGetsockopt(s.toLong(), level.toInt(), optname.toInt(), optval.rawAddress, optlen.rawAddress).toCInt()

public actual fun recvfrom(s: Socket, buf: MutPtr, len: CInt, flags: CInt, from: MutPtr, fromlen: MutPtr): CInt =
    WindowsJniBridge.libcWindowsRecvfrom(s.toLong(), buf.rawAddress, len.toInt(), flags.toInt(), from.rawAddress, fromlen.rawAddress).toCInt()

public actual fun sendto(s: Socket, buf: ConstPtr, len: CInt, flags: CInt, to: ConstPtr, tolen: CInt): CInt =
    WindowsJniBridge.libcWindowsSendto(s.toLong(), buf.rawAddress, len.toInt(), flags.toInt(), to.rawAddress, tolen.toInt()).toCInt()

public actual fun setsockopt(s: Socket, level: CInt, optname: CInt, optval: ConstPtr, optlen: CInt): CInt =
    WindowsJniBridge.libcWindowsSetsockopt(s.toLong(), level.toInt(), optname.toInt(), optval.rawAddress, optlen.toInt()).toCInt()

public actual fun socket(af: CInt, socketType: CInt, protocol: CInt): Socket =
    WindowsJniBridge.libcWindowsSocket(af.toInt(), socketType.toInt(), protocol.toInt()).toUsize()
