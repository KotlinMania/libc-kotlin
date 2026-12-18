@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.wasi

import io.github.kotlinmania.libc.*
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

private object WasiJniBridge {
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
                WasiJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcWasiGetENVIRON(): Long

    @JvmStatic
    external fun libcWasiSetENVIRON(value: Long)

    @JvmStatic
    external fun libcWasiGetCLOCKMONOTONIC1(): Byte

    @JvmStatic
    external fun libcWasiGetCLOCKREALTIME1(): Byte

    @JvmStatic
    external fun libcWasiExit(code: Int)

    @JvmStatic
    external fun libcWasiAbort()

    @JvmStatic
    external fun libcWasiAlignedAlloc(a: Long, b: Long): Long

    @JvmStatic
    external fun libcWasiCalloc(amt: Long, amt2: Long): Long

    @JvmStatic
    external fun libcWasiFree(ptr: Long)

    @JvmStatic
    external fun libcWasiGetenv(s: Long): Long

    @JvmStatic
    external fun libcWasiMalloc(amt: Long): Long

    @JvmStatic
    external fun libcWasiMallocUsableSize(ptr: Long): Long

    @JvmStatic
    external fun libcWasiSbrk(increment: Long): Long

    @JvmStatic
    external fun libcWasiRand(): Int

    @JvmStatic
    external fun libcWasiRead(fd: Int, ptr: Long, size: Long): Long

    @JvmStatic
    external fun libcWasiRealloc(ptr: Long, amt: Long): Long

    @JvmStatic
    external fun libcWasiSetenv(k: Long, v: Long, a: Int): Int

    @JvmStatic
    external fun libcWasiUnsetenv(k: Long): Int

    @JvmStatic
    external fun libcWasiClearenv(): Int

    @JvmStatic
    external fun libcWasiWrite(fd: Int, ptr: Long, size: Long): Long

    @JvmStatic
    external fun libcWasiFopen(a: Long, b: Long): Long

    @JvmStatic
    external fun libcWasiFreopen(a: Long, b: Long, f: Long): Long

    @JvmStatic
    external fun libcWasiFclose(f: Long): Int

    @JvmStatic
    external fun libcWasiRemove(a: Long): Int

    @JvmStatic
    external fun libcWasiRename(a: Long, b: Long): Int

    @JvmStatic
    external fun libcWasiFeof(f: Long): Int

    @JvmStatic
    external fun libcWasiFerror(f: Long): Int

    @JvmStatic
    external fun libcWasiFflush(f: Long): Int

    @JvmStatic
    external fun libcWasiClearerr(f: Long)

    @JvmStatic
    external fun libcWasiFseek(f: Long, b: Long, c: Int): Int

    @JvmStatic
    external fun libcWasiFtell(f: Long): Long

    @JvmStatic
    external fun libcWasiRewind(f: Long)

    @JvmStatic
    external fun libcWasiFgetpos(f: Long, pos: Long): Int

    @JvmStatic
    external fun libcWasiFsetpos(f: Long, pos: Long): Int

    @JvmStatic
    external fun libcWasiFread(buf: Long, a: Long, b: Long, f: Long): Long

    @JvmStatic
    external fun libcWasiFwrite(buf: Long, a: Long, b: Long, f: Long): Long

    @JvmStatic
    external fun libcWasiFgetc(f: Long): Int

    @JvmStatic
    external fun libcWasiGetc(f: Long): Int

    @JvmStatic
    external fun libcWasiGetchar(): Int

    @JvmStatic
    external fun libcWasiUngetc(a: Int, f: Long): Int

    @JvmStatic
    external fun libcWasiFputc(a: Int, f: Long): Int

    @JvmStatic
    external fun libcWasiPutc(a: Int, f: Long): Int

    @JvmStatic
    external fun libcWasiPutchar(a: Int): Int

    @JvmStatic
    external fun libcWasiFputs(a: Long, f: Long): Int

    @JvmStatic
    external fun libcWasiPuts(a: Long): Int

    @JvmStatic
    external fun libcWasiPerror(a: Long)

    @JvmStatic
    external fun libcWasiSrand(a: Int)

    @JvmStatic
    external fun libcWasiAtexit(a: Long): Int

    @JvmStatic
    external fun libcWasiAtQuickExit(a: Long): Int

    @JvmStatic
    external fun libcWasiQuickExit(a: Int)

    @JvmStatic
    external fun libcWasiPosixMemalign(a: Long, b: Long, c: Long): Int

    @JvmStatic
    external fun libcWasiRandR(a: Long): Int

    @JvmStatic
    external fun libcWasiRandom(): Long

    @JvmStatic
    external fun libcWasiSrandom(a: Int)

    @JvmStatic
    external fun libcWasiPutenv(a: Long): Int

    @JvmStatic
    external fun libcWasiClock(): Long

    @JvmStatic
    external fun libcWasiTime(a: Long): Long

    @JvmStatic
    external fun libcWasiDifftime(a: Long, b: Long): Double

    @JvmStatic
    external fun libcWasiMktime(a: Long): Long

    @JvmStatic
    external fun libcWasiStrftime(a: Long, b: Long, c: Long, d: Long): Long

    @JvmStatic
    external fun libcWasiGmtime(a: Long): Long

    @JvmStatic
    external fun libcWasiGmtimeR(a: Long, b: Long): Long

    @JvmStatic
    external fun libcWasiLocaltime(a: Long): Long

    @JvmStatic
    external fun libcWasiLocaltimeR(a: Long, b: Long): Long

    @JvmStatic
    external fun libcWasiAsctimeR(a: Long, b: Long): Long

    @JvmStatic
    external fun libcWasiCtimeR(a: Long, b: Long): Long

    @JvmStatic
    external fun libcWasiNanosleep(a: Long, b: Long): Int

    @JvmStatic
    external fun libcWasiClockGetres(a: Long, b: Long): Int

    @JvmStatic
    external fun libcWasiClockGettime(a: Long, b: Long): Int

    @JvmStatic
    external fun libcWasiClockNanosleep(a: Long, a2: Int, b: Long, c: Long): Int

    @JvmStatic
    external fun libcWasiIsalnum(c: Int): Int

    @JvmStatic
    external fun libcWasiIsalpha(c: Int): Int

    @JvmStatic
    external fun libcWasiIscntrl(c: Int): Int

    @JvmStatic
    external fun libcWasiIsdigit(c: Int): Int

    @JvmStatic
    external fun libcWasiIsgraph(c: Int): Int

    @JvmStatic
    external fun libcWasiIslower(c: Int): Int

    @JvmStatic
    external fun libcWasiIsprint(c: Int): Int

    @JvmStatic
    external fun libcWasiIspunct(c: Int): Int

    @JvmStatic
    external fun libcWasiIsspace(c: Int): Int

    @JvmStatic
    external fun libcWasiIsupper(c: Int): Int

    @JvmStatic
    external fun libcWasiIsxdigit(c: Int): Int

    @JvmStatic
    external fun libcWasiIsblank(c: Int): Int

    @JvmStatic
    external fun libcWasiTolower(c: Int): Int

    @JvmStatic
    external fun libcWasiToupper(c: Int): Int

    @JvmStatic
    external fun libcWasiSetvbuf(stream: Long, buffer: Long, mode: Int, size: Long): Int

    @JvmStatic
    external fun libcWasiSetbuf(stream: Long, buf: Long)

    @JvmStatic
    external fun libcWasiFgets(buf: Long, n: Int, stream: Long): Long

    @JvmStatic
    external fun libcWasiAtof(s: Long): Double

    @JvmStatic
    external fun libcWasiAtoi(s: Long): Int

    @JvmStatic
    external fun libcWasiAtol(s: Long): Long

    @JvmStatic
    external fun libcWasiAtoll(s: Long): Long

    @JvmStatic
    external fun libcWasiStrtod(s: Long, endp: Long): Double

    @JvmStatic
    external fun libcWasiStrtof(s: Long, endp: Long): Float

    @JvmStatic
    external fun libcWasiStrtol(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWasiStrtoll(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWasiStrtoul(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWasiStrtoull(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcWasiStrcpy(dst: Long, src: Long): Long

    @JvmStatic
    external fun libcWasiStrncpy(dst: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWasiStrcat(s: Long, ct: Long): Long

    @JvmStatic
    external fun libcWasiStrncat(s: Long, ct: Long, n: Long): Long

    @JvmStatic
    external fun libcWasiStrcmp(cs: Long, ct: Long): Int

    @JvmStatic
    external fun libcWasiStrncmp(cs: Long, ct: Long, n: Long): Int

    @JvmStatic
    external fun libcWasiStrcoll(cs: Long, ct: Long): Int

    @JvmStatic
    external fun libcWasiStrchr(cs: Long, c: Int): Long

    @JvmStatic
    external fun libcWasiStrrchr(cs: Long, c: Int): Long

    @JvmStatic
    external fun libcWasiStrspn(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWasiStrcspn(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWasiStrdup(cs: Long): Long

    @JvmStatic
    external fun libcWasiStrndup(cs: Long, n: Long): Long

    @JvmStatic
    external fun libcWasiStrpbrk(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWasiStrstr(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWasiStrcasecmp(s1: Long, s2: Long): Int

    @JvmStatic
    external fun libcWasiStrncasecmp(s1: Long, s2: Long, n: Long): Int

    @JvmStatic
    external fun libcWasiStrlen(cs: Long): Long

    @JvmStatic
    external fun libcWasiStrnlen(cs: Long, maxlen: Long): Long

    @JvmStatic
    external fun libcWasiStrerror(n: Int): Long

    @JvmStatic
    external fun libcWasiStrtok(s: Long, t: Long): Long

    @JvmStatic
    external fun libcWasiStrxfrm(s: Long, ct: Long, n: Long): Long

    @JvmStatic
    external fun libcWasiMemchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcWasiMemcmp(cx: Long, ct: Long, n: Long): Int

    @JvmStatic
    external fun libcWasiMemcpy(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWasiMemmove(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcWasiMemset(dest: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcWasiFprintf(stream: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiPrintf(format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiSnprintf(s: Long, n: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiSprintf(s: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiFscanf(stream: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiScanf(format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiSscanf(s: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiGetcharUnlocked(): Int

    @JvmStatic
    external fun libcWasiPutcharUnlocked(c: Int): Int

    @JvmStatic
    external fun libcWasiShutdown(socket: Int, how: Int): Int

    @JvmStatic
    external fun libcWasiFstat(fildes: Int, buf: Long): Int

    @JvmStatic
    external fun libcWasiMkdir(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcWasiStat(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcWasiFdopen(fd: Int, mode: Long): Long

    @JvmStatic
    external fun libcWasiFileno(stream: Long): Int

    @JvmStatic
    external fun libcWasiOpen(path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiCreat(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcWasiFcntl(fd: Int, cmd: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiOpendir(dirname: Long): Long

    @JvmStatic
    external fun libcWasiFdopendir(fd: Int): Long

    @JvmStatic
    external fun libcWasiReaddir(dirp: Long): Long

    @JvmStatic
    external fun libcWasiClosedir(dirp: Long): Int

    @JvmStatic
    external fun libcWasiRewinddir(dirp: Long)

    @JvmStatic
    external fun libcWasiDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcWasiSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcWasiTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcWasiOpenat(dirfd: Int, pathname: Long, flags: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiFstatat(dirfd: Int, pathname: Long, buf: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiLinkat(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiMkdirat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcWasiReadlinkat(dirfd: Int, pathname: Long, buf: Long, bufsiz: Long): Long

    @JvmStatic
    external fun libcWasiRenameat(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long): Int

    @JvmStatic
    external fun libcWasiSymlinkat(target: Long, newdirfd: Int, linkpath: Long): Int

    @JvmStatic
    external fun libcWasiUnlinkat(dirfd: Int, pathname: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiAccess(path: Long, amode: Int): Int

    @JvmStatic
    external fun libcWasiClose(fd: Int): Int

    @JvmStatic
    external fun libcWasiFpathconf(filedes: Int, name: Int): Long

    @JvmStatic
    external fun libcWasiGetopt(argc: Int, argv: Long, optstr: Long): Int

    @JvmStatic
    external fun libcWasiIsatty(fd: Int): Int

    @JvmStatic
    external fun libcWasiLink(src: Long, dst: Long): Int

    @JvmStatic
    external fun libcWasiLseek(fd: Int, offset: Long, whence: Int): Long

    @JvmStatic
    external fun libcWasiPathconf(path: Long, name: Int): Long

    @JvmStatic
    external fun libcWasiRmdir(path: Long): Int

    @JvmStatic
    external fun libcWasiSleep(secs: Int): Int

    @JvmStatic
    external fun libcWasiUnlink(c: Long): Int

    @JvmStatic
    external fun libcWasiPread(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcWasiPwrite(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcWasiLstat(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcWasiFsync(fd: Int): Int

    @JvmStatic
    external fun libcWasiFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcWasiSymlink(path1: Long, path2: Long): Int

    @JvmStatic
    external fun libcWasiTruncate(path: Long, length: Long): Int

    @JvmStatic
    external fun libcWasiFtruncate(fd: Int, length: Long): Int

    @JvmStatic
    external fun libcWasiGetrusage(resource: Int, usage: Long): Int

    @JvmStatic
    external fun libcWasiGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcWasiTimes(buf: Long): Long

    @JvmStatic
    external fun libcWasiStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcWasiUsleep(secs: Int): Int

    @JvmStatic
    external fun libcWasiSend(socket: Int, buf: Long, len: Long, flags: Int): Long

    @JvmStatic
    external fun libcWasiRecv(socket: Int, buf: Long, len: Long, flags: Int): Long

    @JvmStatic
    external fun libcWasiPoll(fds: Long, nfds: Long, timeout: Int): Int

    @JvmStatic
    external fun libcWasiSetlocale(category: Int, locale: Long): Long

    @JvmStatic
    external fun libcWasiLocaleconv(): Long

    @JvmStatic
    external fun libcWasiReadlink(path: Long, buf: Long, bufsz: Long): Long

    @JvmStatic
    external fun libcWasiTimegm(tm: Long): Long

    @JvmStatic
    external fun libcWasiSysconf(name: Int): Long

    @JvmStatic
    external fun libcWasiIoctl(fd: Int, request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcWasiFseeko(stream: Long, offset: Long, whence: Int): Int

    @JvmStatic
    external fun libcWasiFtello(stream: Long): Long

    @JvmStatic
    external fun libcWasiPosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcWasiStrcasestr(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcWasiGetline(lineptr: Long, n: Long, stream: Long): Long

    @JvmStatic
    external fun libcWasiFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcWasiWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcWasiReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcWasiPwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcWasiPreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcWasiPosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcWasiFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcWasiUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcWasiGetentropy(buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcWasiMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcWasiAbs(i: Int): Int

    @JvmStatic
    external fun libcWasiLabs(i: Long): Long

    @JvmStatic
    external fun libcWasiDuplocale(base: Long): Long

    @JvmStatic
    external fun libcWasiFreelocale(loc: Long)

    @JvmStatic
    external fun libcWasiNewlocale(mask: Int, locale: Long, base: Long): Long

    @JvmStatic
    external fun libcWasiUselocale(loc: Long): Long

    @JvmStatic
    external fun libcWasiSchedYield(): Int

    @JvmStatic
    external fun libcWasiGetcwd(buf: Long, size: Long): Long

    @JvmStatic
    external fun libcWasiChdir(dir: Long): Int

    @JvmStatic
    external fun libcWasiNlLanginfo(item: Int): Long

    @JvmStatic
    external fun libcWasiNlLanginfoL(item: Int, loc: Long): Long

    @JvmStatic
    external fun libcWasiSelect(nfds: Int, readfds: Long, writefds: Long, errorfds: Long, timeout: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcRegisterPreopenedFd(fd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcFdRenumber(fd: Int, newfd: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcUnlinkat(fd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcRmdirat(fd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcFindRelpath(path: Long, absPrefix: Long, relativePath: Long, relativePathLen: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcTell(fd: Int): Long

    @JvmStatic
    external fun libcWasiWasilibcNocwdWasilibcUnlinkat(dirfd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdWasilibcRmdirat(dirfd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdLinkat(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdSymlinkat(target: Long, dirfd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdReadlinkat(dirfd: Int, path: Long, buf: Long, bufsize: Long): Long

    @JvmStatic
    external fun libcWasiWasilibcNocwdFaccessat(dirfd: Int, path: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdRenameat(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdOpenatNomode(dirfd: Int, path: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdFstatat(dirfd: Int, path: Long, buf: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdMkdiratNomode(dirfd: Int, path: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdUtimensat(dirfd: Int, path: Long, times: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcNocwdOpendirat(dirfd: Int, path: Long): Long

    @JvmStatic
    external fun libcWasiWasilibcAccess(pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcStat(pathname: Long, buf: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcUtimens(pathname: Long, times: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcLink(oldpath: Long, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcLinkOldat(olddirfd: Int, oldpath: Long, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcLinkNewat(oldpath: Long, newdirfd: Int, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcWasiWasilibcRenameOldat(olddirfd: Int, oldpath: Long, newpath: Long): Int

    @JvmStatic
    external fun libcWasiWasilibcRenameNewat(oldpath: Long, newdirfd: Int, newpath: Long): Int

    @JvmStatic
    external fun libcWasiArc4random(): Int

    @JvmStatic
    external fun libcWasiArc4randomBuf(a: Long, b: Long)

    @JvmStatic
    external fun libcWasiArc4randomUniform(a: Int): Int

    @JvmStatic
    external fun libcWasiErrnoLocation(): Long

    @JvmStatic
    external fun libcWasiChmod(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcWasiFchmod(fd: Int, mode: Int): Int

    @JvmStatic
    external fun libcWasiRealpath(pathname: Long, resolved: Long): Long

    @JvmStatic
    external fun libcWasiPthreadSelf(): Long

    @JvmStatic
    external fun libcWasiPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcWasiPthreadEqual(t1: Long, t2: Long): Int

    @JvmStatic
    external fun libcWasiPthreadJoin(native: Long, value: Long): Int

    @JvmStatic
    external fun libcWasiPthreadAttrInit(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadAttrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadAttrGetstacksize(attr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcWasiPthreadAttrSetstacksize(attr: Long, stackSize: Long): Int

    @JvmStatic
    external fun libcWasiPthreadAttrSetdetachstate(attr: Long, state: Int): Int

    @JvmStatic
    external fun libcWasiPthreadDetach(thread: Long): Int

    @JvmStatic
    external fun libcWasiPthreadKeyCreate(key: Long, dtor: Long): Int

    @JvmStatic
    external fun libcWasiPthreadKeyDelete(key: Int): Int

    @JvmStatic
    external fun libcWasiPthreadGetspecific(key: Int): Long

    @JvmStatic
    external fun libcWasiPthreadSetspecific(key: Int, value: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexInit(lock: Long, attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexDestroy(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexLock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexTrylock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexUnlock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexattrInit(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadMutexattrSettype(attr: Long, type: Int): Int

    @JvmStatic
    external fun libcWasiPthreadCondInit(cond: Long, attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondWait(cond: Long, lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondTimedwait(cond: Long, lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondSignal(cond: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondBroadcast(cond: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondDestroy(cond: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondattrInit(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadCondattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockInit(lock: Long, attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockDestroy(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockRdlock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockTryrdlock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockWrlock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockTrywrlock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockUnlock(lock: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockattrInit(attr: Long): Int

    @JvmStatic
    external fun libcWasiPthreadRwlockattrDestroy(attr: Long): Int
}

public actual var ENVIRON: MutPtr
    get() = MutPtr(WasiJniBridge.libcWasiGetENVIRON())
    set(value) {
        WasiJniBridge.libcWasiSetENVIRON(value.rawAddress)
    }

public actual val CLOCK_MONOTONIC1: UByte
    get() = WasiJniBridge.libcWasiGetCLOCKMONOTONIC1().toUByte()

public actual val CLOCK_REALTIME1: UByte
    get() = WasiJniBridge.libcWasiGetCLOCKREALTIME1().toUByte()

public actual fun exit(code: CInt): Nothing {
    WasiJniBridge.libcWasiExit(code.toInt())
    kmAbort()
}

public actual fun abort(): Nothing {
    WasiJniBridge.libcWasiAbort()
    kmAbort()
}

public actual fun alignedAlloc(a: SizeT, b: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiAlignedAlloc(a.toLong(), b.toLong()))

public actual fun calloc(amt: SizeT, amt2: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiCalloc(amt.toLong(), amt2.toLong()))

public actual fun free(ptr: MutPtr) {
    WasiJniBridge.libcWasiFree(ptr.rawAddress)
}

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiGetenv(s.rawAddress))

public actual fun malloc(amt: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiMalloc(amt.toLong()))

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    WasiJniBridge.libcWasiMallocUsableSize(ptr.rawAddress).toUsize()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiSbrk(increment.toLong()))

public actual fun rand(): CInt =
    WasiJniBridge.libcWasiRand().toCInt()

public actual fun read(fd: CInt, ptr: MutPtr, size: SizeT): SsizeT =
    WasiJniBridge.libcWasiRead(fd.toInt(), ptr.rawAddress, size.toLong()).toIsize()

public actual fun realloc(ptr: MutPtr, amt: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiRealloc(ptr.rawAddress, amt.toLong()))

public actual fun setenv(k: ConstPtr, v: ConstPtr, a: CInt): CInt =
    WasiJniBridge.libcWasiSetenv(k.rawAddress, v.rawAddress, a.toInt()).toCInt()

public actual fun unsetenv(k: ConstPtr): CInt =
    WasiJniBridge.libcWasiUnsetenv(k.rawAddress).toCInt()

public actual fun clearenv(): CInt =
    WasiJniBridge.libcWasiClearenv().toCInt()

public actual fun write(fd: CInt, ptr: ConstPtr, size: SizeT): SsizeT =
    WasiJniBridge.libcWasiWrite(fd.toInt(), ptr.rawAddress, size.toLong()).toIsize()

public actual fun fopen(a: ConstPtr, b: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiFopen(a.rawAddress, b.rawAddress))

public actual fun freopen(a: ConstPtr, b: ConstPtr, f: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiFreopen(a.rawAddress, b.rawAddress, f.rawAddress))

public actual fun fclose(f: MutPtr): CInt =
    WasiJniBridge.libcWasiFclose(f.rawAddress).toCInt()

public actual fun remove(a: ConstPtr): CInt =
    WasiJniBridge.libcWasiRemove(a.rawAddress).toCInt()

public actual fun rename(a: ConstPtr, b: ConstPtr): CInt =
    WasiJniBridge.libcWasiRename(a.rawAddress, b.rawAddress).toCInt()

public actual fun feof(f: MutPtr): CInt =
    WasiJniBridge.libcWasiFeof(f.rawAddress).toCInt()

public actual fun ferror(f: MutPtr): CInt =
    WasiJniBridge.libcWasiFerror(f.rawAddress).toCInt()

public actual fun fflush(f: MutPtr): CInt =
    WasiJniBridge.libcWasiFflush(f.rawAddress).toCInt()

public actual fun clearerr(f: MutPtr) {
    WasiJniBridge.libcWasiClearerr(f.rawAddress)
}

public actual fun fseek(f: MutPtr, b: CLong, c: CInt): CInt =
    WasiJniBridge.libcWasiFseek(f.rawAddress, b.toLong(), c.toInt()).toCInt()

public actual fun ftell(f: MutPtr): CLong =
    WasiJniBridge.libcWasiFtell(f.rawAddress).toCLong()

public actual fun rewind(f: MutPtr) {
    WasiJniBridge.libcWasiRewind(f.rawAddress)
}

public actual fun fgetpos(f: MutPtr, pos: MutPtr): CInt =
    WasiJniBridge.libcWasiFgetpos(f.rawAddress, pos.rawAddress).toCInt()

public actual fun fsetpos(f: MutPtr, pos: ConstPtr): CInt =
    WasiJniBridge.libcWasiFsetpos(f.rawAddress, pos.rawAddress).toCInt()

public actual fun fread(buf: MutPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    WasiJniBridge.libcWasiFread(buf.rawAddress, a.toLong(), b.toLong(), f.rawAddress).toUsize()

public actual fun fwrite(buf: ConstPtr, a: SizeT, b: SizeT, f: MutPtr): SizeT =
    WasiJniBridge.libcWasiFwrite(buf.rawAddress, a.toLong(), b.toLong(), f.rawAddress).toUsize()

public actual fun fgetc(f: MutPtr): CInt =
    WasiJniBridge.libcWasiFgetc(f.rawAddress).toCInt()

public actual fun getc(f: MutPtr): CInt =
    WasiJniBridge.libcWasiGetc(f.rawAddress).toCInt()

public actual fun getchar(): CInt =
    WasiJniBridge.libcWasiGetchar().toCInt()

public actual fun ungetc(a: CInt, f: MutPtr): CInt =
    WasiJniBridge.libcWasiUngetc(a.toInt(), f.rawAddress).toCInt()

public actual fun fputc(a: CInt, f: MutPtr): CInt =
    WasiJniBridge.libcWasiFputc(a.toInt(), f.rawAddress).toCInt()

public actual fun putc(a: CInt, f: MutPtr): CInt =
    WasiJniBridge.libcWasiPutc(a.toInt(), f.rawAddress).toCInt()

public actual fun putchar(a: CInt): CInt =
    WasiJniBridge.libcWasiPutchar(a.toInt()).toCInt()

public actual fun fputs(a: ConstPtr, f: MutPtr): CInt =
    WasiJniBridge.libcWasiFputs(a.rawAddress, f.rawAddress).toCInt()

public actual fun puts(a: ConstPtr): CInt =
    WasiJniBridge.libcWasiPuts(a.rawAddress).toCInt()

public actual fun perror(a: ConstPtr) {
    WasiJniBridge.libcWasiPerror(a.rawAddress)
}

public actual fun srand(a: CUint) {
    WasiJniBridge.libcWasiSrand(a.toInt())
}

public actual fun atexit(a: CFnPtr): CInt =
    WasiJniBridge.libcWasiAtexit(a.rawAddress).toCInt()

public actual fun atQuickExit(a: CFnPtr): CInt =
    WasiJniBridge.libcWasiAtQuickExit(a.rawAddress).toCInt()

public actual fun quickExit(a: CInt): Nothing {
    WasiJniBridge.libcWasiQuickExit(a.toInt())
    kmAbort()
}

public actual fun posixMemalign(a: MutPtr, b: SizeT, c: SizeT): CInt =
    WasiJniBridge.libcWasiPosixMemalign(a.rawAddress, b.toLong(), c.toLong()).toCInt()

public actual fun randR(a: MutPtr): CInt =
    WasiJniBridge.libcWasiRandR(a.rawAddress).toCInt()

public actual fun random(): CLong =
    WasiJniBridge.libcWasiRandom().toCLong()

public actual fun srandom(a: CUint) {
    WasiJniBridge.libcWasiSrandom(a.toInt())
}

public actual fun putenv(a: MutPtr): CInt =
    WasiJniBridge.libcWasiPutenv(a.rawAddress).toCInt()

public actual fun clock(): ClockT =
    WasiJniBridge.libcWasiClock().toCLonglong()

public actual fun time(a: MutPtr): TimeT =
    WasiJniBridge.libcWasiTime(a.rawAddress).toCLonglong()

public actual fun difftime(a: TimeT, b: TimeT): CDouble =
    WasiJniBridge.libcWasiDifftime(a.toLong(), b.toLong()).toCDouble()

public actual fun mktime(a: MutPtr): TimeT =
    WasiJniBridge.libcWasiMktime(a.rawAddress).toCLonglong()

public actual fun strftime(a: MutPtr, b: SizeT, c: ConstPtr, d: ConstPtr): SizeT =
    WasiJniBridge.libcWasiStrftime(a.rawAddress, b.toLong(), c.rawAddress, d.rawAddress).toUsize()

public actual fun gmtime(a: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiGmtime(a.rawAddress))

public actual fun gmtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiGmtimeR(a.rawAddress, b.rawAddress))

public actual fun localtime(a: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiLocaltime(a.rawAddress))

public actual fun localtimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiLocaltimeR(a.rawAddress, b.rawAddress))

public actual fun asctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiAsctimeR(a.rawAddress, b.rawAddress))

public actual fun ctimeR(a: ConstPtr, b: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiCtimeR(a.rawAddress, b.rawAddress))

public actual fun nanosleep(a: ConstPtr, b: MutPtr): CInt =
    WasiJniBridge.libcWasiNanosleep(a.rawAddress, b.rawAddress).toCInt()

public actual fun clockGetres(a: ClockidT, b: MutPtr): CInt =
    WasiJniBridge.libcWasiClockGetres(a.value.rawAddress, b.rawAddress).toCInt()

public actual fun clockGettime(a: ClockidT, b: MutPtr): CInt =
    WasiJniBridge.libcWasiClockGettime(a.value.rawAddress, b.rawAddress).toCInt()

public actual fun clockNanosleep(a: ClockidT, a2: CInt, b: ConstPtr, c: MutPtr): CInt =
    WasiJniBridge.libcWasiClockNanosleep(a.value.rawAddress, a2.toInt(), b.rawAddress, c.rawAddress).toCInt()

public actual fun isalnum(c: CInt): CInt =
    WasiJniBridge.libcWasiIsalnum(c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    WasiJniBridge.libcWasiIsalpha(c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    WasiJniBridge.libcWasiIscntrl(c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    WasiJniBridge.libcWasiIsdigit(c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    WasiJniBridge.libcWasiIsgraph(c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    WasiJniBridge.libcWasiIslower(c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    WasiJniBridge.libcWasiIsprint(c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    WasiJniBridge.libcWasiIspunct(c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    WasiJniBridge.libcWasiIsspace(c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    WasiJniBridge.libcWasiIsupper(c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    WasiJniBridge.libcWasiIsxdigit(c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    WasiJniBridge.libcWasiIsblank(c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    WasiJniBridge.libcWasiTolower(c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    WasiJniBridge.libcWasiToupper(c.toInt()).toCInt()

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    WasiJniBridge.libcWasiSetvbuf(stream.rawAddress, buffer.rawAddress, mode.toInt(), size.toLong()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    WasiJniBridge.libcWasiSetbuf(stream.rawAddress, buf.rawAddress)
}

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiFgets(buf.rawAddress, n.toInt(), stream.rawAddress))

public actual fun atof(s: ConstPtr): CDouble =
    WasiJniBridge.libcWasiAtof(s.rawAddress).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    WasiJniBridge.libcWasiAtoi(s.rawAddress).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    WasiJniBridge.libcWasiAtol(s.rawAddress).toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    WasiJniBridge.libcWasiAtoll(s.rawAddress).toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    WasiJniBridge.libcWasiStrtod(s.rawAddress, endp.rawAddress).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    WasiJniBridge.libcWasiStrtof(s.rawAddress, endp.rawAddress).toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    WasiJniBridge.libcWasiStrtol(s.rawAddress, endp.rawAddress, base.toInt()).toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    WasiJniBridge.libcWasiStrtoll(s.rawAddress, endp.rawAddress, base.toInt()).toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    WasiJniBridge.libcWasiStrtoul(s.rawAddress, endp.rawAddress, base.toInt()).toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    WasiJniBridge.libcWasiStrtoull(s.rawAddress, endp.rawAddress, base.toInt()).toCUlonglong()

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrcpy(dst.rawAddress, src.rawAddress))

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrncpy(dst.rawAddress, src.rawAddress, n.toLong()))

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrcat(s.rawAddress, ct.rawAddress))

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrncat(s.rawAddress, ct.rawAddress, n.toLong()))

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    WasiJniBridge.libcWasiStrcmp(cs.rawAddress, ct.rawAddress).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    WasiJniBridge.libcWasiStrncmp(cs.rawAddress, ct.rawAddress, n.toLong()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    WasiJniBridge.libcWasiStrcoll(cs.rawAddress, ct.rawAddress).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrchr(cs.rawAddress, c.toInt()))

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrrchr(cs.rawAddress, c.toInt()))

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    WasiJniBridge.libcWasiStrspn(cs.rawAddress, ct.rawAddress).toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    WasiJniBridge.libcWasiStrcspn(cs.rawAddress, ct.rawAddress).toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrdup(cs.rawAddress))

public actual fun strndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrndup(cs.rawAddress, n.toLong()))

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrpbrk(cs.rawAddress, ct.rawAddress))

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrstr(cs.rawAddress, ct.rawAddress))

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    WasiJniBridge.libcWasiStrcasecmp(s1.rawAddress, s2.rawAddress).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    WasiJniBridge.libcWasiStrncasecmp(s1.rawAddress, s2.rawAddress, n.toLong()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    WasiJniBridge.libcWasiStrlen(cs.rawAddress).toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    WasiJniBridge.libcWasiStrnlen(cs.rawAddress, maxlen.toLong()).toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrerror(n.toInt()))

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrtok(s.rawAddress, t.rawAddress))

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    WasiJniBridge.libcWasiStrxfrm(s.rawAddress, ct.rawAddress, n.toLong()).toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiMemchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    WasiJniBridge.libcWasiMemcmp(cx.rawAddress, ct.rawAddress, n.toLong()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiMemcpy(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiMemmove(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiMemset(dest.rawAddress, c.toInt(), n.toLong()))

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiFprintf(stream.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiPrintf(format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiSnprintf(s.rawAddress, n.toLong(), format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiSprintf(s.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiFscanf(stream.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiScanf(format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiSscanf(s.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun getcharUnlocked(): CInt =
    WasiJniBridge.libcWasiGetcharUnlocked().toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    WasiJniBridge.libcWasiPutcharUnlocked(c.toInt()).toCInt()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    WasiJniBridge.libcWasiShutdown(socket.toInt(), how.toInt()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    WasiJniBridge.libcWasiFstat(fildes.toInt(), buf.rawAddress).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    WasiJniBridge.libcWasiMkdir(path.rawAddress, mode.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    WasiJniBridge.libcWasiStat(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiFdopen(fd.toInt(), mode.rawAddress))

public actual fun fileno(stream: MutPtr): CInt =
    WasiJniBridge.libcWasiFileno(stream.rawAddress).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiOpen(path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    WasiJniBridge.libcWasiCreat(path.rawAddress, mode.toInt()).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiOpendir(dirname.rawAddress))

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(WasiJniBridge.libcWasiFdopendir(fd.toInt()))

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiReaddir(dirp.rawAddress))

public actual fun closedir(dirp: MutPtr): CInt =
    WasiJniBridge.libcWasiClosedir(dirp.rawAddress).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    WasiJniBridge.libcWasiRewinddir(dirp.rawAddress)
}

public actual fun dirfd(dirp: MutPtr): CInt =
    WasiJniBridge.libcWasiDirfd(dirp.rawAddress).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    WasiJniBridge.libcWasiSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    WasiJniBridge.libcWasiTelldir(dirp.rawAddress).toCLong()

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiOpenat(dirfd.toInt(), pathname.rawAddress, flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiFstatat(dirfd.toInt(), pathname.rawAddress, buf.rawAddress, flags.toInt()).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiLinkat(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress, flags.toInt()).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    WasiJniBridge.libcWasiMkdirat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    WasiJniBridge.libcWasiReadlinkat(dirfd.toInt(), pathname.rawAddress, buf.rawAddress, bufsiz.toLong()).toIsize()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    WasiJniBridge.libcWasiRenameat(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    WasiJniBridge.libcWasiSymlinkat(target.rawAddress, newdirfd.toInt(), linkpath.rawAddress).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiUnlinkat(dirfd.toInt(), pathname.rawAddress, flags.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    WasiJniBridge.libcWasiAccess(path.rawAddress, amode.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    WasiJniBridge.libcWasiClose(fd.toInt()).toCInt()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    WasiJniBridge.libcWasiFpathconf(filedes.toInt(), name.toInt()).toCLong()

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    WasiJniBridge.libcWasiGetopt(argc.toInt(), argv.rawAddress, optstr.rawAddress).toCInt()

public actual fun isatty(fd: CInt): CInt =
    WasiJniBridge.libcWasiIsatty(fd.toInt()).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    WasiJniBridge.libcWasiLink(src.rawAddress, dst.rawAddress).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    WasiJniBridge.libcWasiLseek(fd.toInt(), offset, whence.toInt())

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    WasiJniBridge.libcWasiPathconf(path.rawAddress, name.toInt()).toCLong()

public actual fun rmdir(path: ConstPtr): CInt =
    WasiJniBridge.libcWasiRmdir(path.rawAddress).toCInt()

public actual fun sleep(secs: CUint): CUint =
    WasiJniBridge.libcWasiSleep(secs.toInt()).toCUint()

public actual fun unlink(c: ConstPtr): CInt =
    WasiJniBridge.libcWasiUnlink(c.rawAddress).toCInt()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    WasiJniBridge.libcWasiPread(fd.toInt(), buf.rawAddress, count.toLong(), offset).toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    WasiJniBridge.libcWasiPwrite(fd.toInt(), buf.rawAddress, count.toLong(), offset).toIsize()

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    WasiJniBridge.libcWasiLstat(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fsync(fd: CInt): CInt =
    WasiJniBridge.libcWasiFsync(fd.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    WasiJniBridge.libcWasiFdatasync(fd.toInt()).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    WasiJniBridge.libcWasiSymlink(path1.rawAddress, path2.rawAddress).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    WasiJniBridge.libcWasiTruncate(path.rawAddress, length).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    WasiJniBridge.libcWasiFtruncate(fd.toInt(), length).toCInt()

public actual fun getrusage(resource: CInt, usage: MutPtr): CInt =
    WasiJniBridge.libcWasiGetrusage(resource.toInt(), usage.rawAddress).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    WasiJniBridge.libcWasiGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    WasiJniBridge.libcWasiTimes(buf.rawAddress).toCLonglong()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    WasiJniBridge.libcWasiStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun usleep(secs: CUint): CInt =
    WasiJniBridge.libcWasiUsleep(secs.toInt()).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    WasiJniBridge.libcWasiSend(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt()).toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    WasiJniBridge.libcWasiRecv(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt()).toIsize()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    WasiJniBridge.libcWasiPoll(fds.rawAddress, nfds.toLong(), timeout.toInt()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiSetlocale(category.toInt(), locale.rawAddress))

public actual fun localeconv(): MutPtr =
    MutPtr(WasiJniBridge.libcWasiLocaleconv())

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    WasiJniBridge.libcWasiReadlink(path.rawAddress, buf.rawAddress, bufsz.toLong()).toIsize()

public actual fun timegm(tm: MutPtr): TimeT =
    WasiJniBridge.libcWasiTimegm(tm.rawAddress).toCLonglong()

public actual fun sysconf(name: CInt): CLong =
    WasiJniBridge.libcWasiSysconf(name.toInt()).toCLong()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    WasiJniBridge.libcWasiIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    WasiJniBridge.libcWasiFseeko(stream.rawAddress, offset, whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    WasiJniBridge.libcWasiFtello(stream.rawAddress)

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    WasiJniBridge.libcWasiPosixFallocate(fd.toInt(), offset, len).toCInt()

public actual fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiStrcasestr(cs.rawAddress, ct.rawAddress))

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    WasiJniBridge.libcWasiGetline(lineptr.rawAddress, n.rawAddress, stream.rawAddress).toIsize()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    WasiJniBridge.libcWasiFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    WasiJniBridge.libcWasiWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    WasiJniBridge.libcWasiReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    WasiJniBridge.libcWasiPwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    WasiJniBridge.libcWasiPreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    WasiJniBridge.libcWasiPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    WasiJniBridge.libcWasiFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    WasiJniBridge.libcWasiUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    WasiJniBridge.libcWasiGetentropy(buf.rawAddress, buflen.toLong()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun abs(i: CInt): CInt =
    WasiJniBridge.libcWasiAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    WasiJniBridge.libcWasiLabs(i.toLong()).toCLong()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(WasiJniBridge.libcWasiDuplocale(base.rawAddress))

public actual fun freelocale(loc: LocaleT) {
    WasiJniBridge.libcWasiFreelocale(loc.rawAddress)
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(WasiJniBridge.libcWasiNewlocale(mask.toInt(), locale.rawAddress, base.rawAddress))

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(WasiJniBridge.libcWasiUselocale(loc.rawAddress))

public actual fun schedYield(): CInt =
    WasiJniBridge.libcWasiSchedYield().toCInt()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiGetcwd(buf.rawAddress, size.toLong()))

public actual fun chdir(dir: ConstPtr): CInt =
    WasiJniBridge.libcWasiChdir(dir.rawAddress).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(WasiJniBridge.libcWasiNlLanginfo(item.toInt()))

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiNlLanginfoL(item.toInt(), loc.rawAddress))

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr): CInt =
    WasiJniBridge.libcWasiSelect(nfds.toInt(), readfds.rawAddress, writefds.rawAddress, errorfds.rawAddress, timeout.rawAddress).toCInt()

public actual fun wasilibcRegisterPreopenedFd(fd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcRegisterPreopenedFd(fd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcFdRenumber(fd: CInt, newfd: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcFdRenumber(fd.toInt(), newfd.toInt()).toCInt()

public actual fun wasilibcUnlinkat(fd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcUnlinkat(fd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcRmdirat(fd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcRmdirat(fd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcFindRelpath(path: ConstPtr, absPrefix: MutPtr, relativePath: MutPtr, relativePathLen: Usize): CInt =
    WasiJniBridge.libcWasiWasilibcFindRelpath(path.rawAddress, absPrefix.rawAddress, relativePath.rawAddress, relativePathLen.toLong()).toCInt()

public actual fun wasilibcTell(fd: CInt): OffT =
    WasiJniBridge.libcWasiWasilibcTell(fd.toInt())

public actual fun wasilibcNocwdWasilibcUnlinkat(dirfd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdWasilibcUnlinkat(dirfd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcNocwdWasilibcRmdirat(dirfd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdWasilibcRmdirat(dirfd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcNocwdLinkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdLinkat(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcNocwdSymlinkat(target: ConstPtr, dirfd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdSymlinkat(target.rawAddress, dirfd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcNocwdReadlinkat(dirfd: CInt, path: ConstPtr, buf: MutPtr, bufsize: Usize): Isize =
    WasiJniBridge.libcWasiWasilibcNocwdReadlinkat(dirfd.toInt(), path.rawAddress, buf.rawAddress, bufsize.toLong()).toIsize()

public actual fun wasilibcNocwdFaccessat(dirfd: CInt, path: ConstPtr, mode: CInt, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdFaccessat(dirfd.toInt(), path.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun wasilibcNocwdRenameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdRenameat(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress).toCInt()

public actual fun wasilibcNocwdOpenatNomode(dirfd: CInt, path: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdOpenatNomode(dirfd.toInt(), path.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcNocwdFstatat(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdFstatat(dirfd.toInt(), path.rawAddress, buf.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcNocwdMkdiratNomode(dirfd: CInt, path: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdMkdiratNomode(dirfd.toInt(), path.rawAddress).toCInt()

public actual fun wasilibcNocwdUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcNocwdUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcNocwdOpendirat(dirfd: CInt, path: ConstPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiWasilibcNocwdOpendirat(dirfd.toInt(), path.rawAddress))

public actual fun wasilibcAccess(pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcAccess(pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun wasilibcStat(pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcStat(pathname.rawAddress, buf.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcUtimens(pathname: ConstPtr, times: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcUtimens(pathname.rawAddress, times.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcLink(oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcLink(oldpath.rawAddress, newpath.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcLinkOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcLinkOldat(olddirfd.toInt(), oldpath.rawAddress, newpath.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcLinkNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    WasiJniBridge.libcWasiWasilibcLinkNewat(oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress, flags.toInt()).toCInt()

public actual fun wasilibcRenameOldat(olddirfd: CInt, oldpath: ConstPtr, newpath: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcRenameOldat(olddirfd.toInt(), oldpath.rawAddress, newpath.rawAddress).toCInt()

public actual fun wasilibcRenameNewat(oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    WasiJniBridge.libcWasiWasilibcRenameNewat(oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress).toCInt()

public actual fun arc4random(): UInt =
    WasiJniBridge.libcWasiArc4random().toUInt()

public actual fun arc4randomBuf(a: MutPtr, b: SizeT) {
    WasiJniBridge.libcWasiArc4randomBuf(a.rawAddress, b.toLong())
}

public actual fun arc4randomUniform(a: UInt): UInt =
    WasiJniBridge.libcWasiArc4randomUniform(a.toInt()).toUInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(WasiJniBridge.libcWasiErrnoLocation())

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    WasiJniBridge.libcWasiChmod(path.rawAddress, mode.toInt()).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    WasiJniBridge.libcWasiFchmod(fd.toInt(), mode.toInt()).toCInt()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(WasiJniBridge.libcWasiRealpath(pathname.rawAddress, resolved.rawAddress))

public actual fun pthreadSelf(): PthreadT =
    MutPtr(WasiJniBridge.libcWasiPthreadSelf())

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    WasiJniBridge.libcWasiPthreadEqual(t1.rawAddress, t2.rawAddress).toCInt()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadJoin(native.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadAttrInit(attr.rawAddress).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadAttrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadAttrGetstacksize(attr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    WasiJniBridge.libcWasiPthreadAttrSetstacksize(attr.rawAddress, stackSize.toLong()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    WasiJniBridge.libcWasiPthreadAttrSetdetachstate(attr.rawAddress, state.toInt()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    WasiJniBridge.libcWasiPthreadDetach(thread.rawAddress).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    WasiJniBridge.libcWasiPthreadKeyCreate(key.rawAddress, (dtor?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    WasiJniBridge.libcWasiPthreadKeyDelete(key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(WasiJniBridge.libcWasiPthreadGetspecific(key.toInt()))

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    WasiJniBridge.libcWasiPthreadSetspecific(key.toInt(), value.rawAddress).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexInit(lock.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexDestroy(lock.rawAddress).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexLock(lock.rawAddress).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexTrylock(lock.rawAddress).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexUnlock(lock.rawAddress).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexattrInit(attr.rawAddress).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadMutexattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    WasiJniBridge.libcWasiPthreadMutexattrSettype(attr.rawAddress, type.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondInit(cond.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondWait(cond.rawAddress, lock.rawAddress).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondTimedwait(cond.rawAddress, lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondSignal(cond.rawAddress).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondBroadcast(cond.rawAddress).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondDestroy(cond.rawAddress).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondattrInit(attr.rawAddress).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadCondattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockInit(lock.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockDestroy(lock.rawAddress).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockRdlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockTryrdlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockWrlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockTrywrlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockUnlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockattrInit(attr.rawAddress).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    WasiJniBridge.libcWasiPthreadRwlockattrDestroy(attr.rawAddress).toCInt()
