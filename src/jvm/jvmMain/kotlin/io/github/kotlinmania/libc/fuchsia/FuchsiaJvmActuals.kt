@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.fuchsia

import io.github.kotlinmania.libc.*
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

private object FuchsiaJniBridge {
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
                FuchsiaJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcFuchsiaIsalnum(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsalpha(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIscntrl(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsdigit(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsgraph(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIslower(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsprint(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIspunct(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsspace(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsupper(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsxdigit(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaIsblank(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaTolower(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaToupper(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaFopen(filename: Long, mode: Long): Long

    @JvmStatic
    external fun libcFuchsiaFreopen(filename: Long, mode: Long, file: Long): Long

    @JvmStatic
    external fun libcFuchsiaFflush(file: Long): Int

    @JvmStatic
    external fun libcFuchsiaFclose(file: Long): Int

    @JvmStatic
    external fun libcFuchsiaRemove(filename: Long): Int

    @JvmStatic
    external fun libcFuchsiaRename(oldname: Long, newname: Long): Int

    @JvmStatic
    external fun libcFuchsiaTmpfile(): Long

    @JvmStatic
    external fun libcFuchsiaSetvbuf(stream: Long, buffer: Long, mode: Int, size: Long): Int

    @JvmStatic
    external fun libcFuchsiaSetbuf(stream: Long, buf: Long)

    @JvmStatic
    external fun libcFuchsiaGetchar(): Int

    @JvmStatic
    external fun libcFuchsiaPutchar(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaFgetc(stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaFgets(buf: Long, n: Int, stream: Long): Long

    @JvmStatic
    external fun libcFuchsiaFputc(c: Int, stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaFputs(s: Long, stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaPuts(s: Long): Int

    @JvmStatic
    external fun libcFuchsiaUngetc(c: Int, stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaFread(ptr: Long, size: Long, nobj: Long, stream: Long): Long

    @JvmStatic
    external fun libcFuchsiaFwrite(ptr: Long, size: Long, nobj: Long, stream: Long): Long

    @JvmStatic
    external fun libcFuchsiaFseek(stream: Long, offset: Long, whence: Int): Int

    @JvmStatic
    external fun libcFuchsiaFtell(stream: Long): Long

    @JvmStatic
    external fun libcFuchsiaRewind(stream: Long)

    @JvmStatic
    external fun libcFuchsiaFgetpos(stream: Long, ptr: Long): Int

    @JvmStatic
    external fun libcFuchsiaFsetpos(stream: Long, ptr: Long): Int

    @JvmStatic
    external fun libcFuchsiaFeof(stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaFerror(stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaPerror(s: Long)

    @JvmStatic
    external fun libcFuchsiaAtof(s: Long): Double

    @JvmStatic
    external fun libcFuchsiaAtoi(s: Long): Int

    @JvmStatic
    external fun libcFuchsiaAtol(s: Long): Long

    @JvmStatic
    external fun libcFuchsiaAtoll(s: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrtod(s: Long, endp: Long): Double

    @JvmStatic
    external fun libcFuchsiaStrtof(s: Long, endp: Long): Float

    @JvmStatic
    external fun libcFuchsiaStrtol(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcFuchsiaStrtoll(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcFuchsiaStrtoul(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcFuchsiaStrtoull(s: Long, endp: Long, base: Int): Long

    @JvmStatic
    external fun libcFuchsiaCalloc(nobj: Long, size: Long): Long

    @JvmStatic
    external fun libcFuchsiaMalloc(size: Long): Long

    @JvmStatic
    external fun libcFuchsiaRealloc(p: Long, size: Long): Long

    @JvmStatic
    external fun libcFuchsiaFree(p: Long)

    @JvmStatic
    external fun libcFuchsiaAbort()

    @JvmStatic
    external fun libcFuchsiaExit(status: Int)

    @JvmStatic
    external fun libcFuchsiaAtexit(cb: Long): Int

    @JvmStatic
    external fun libcFuchsiaSystem(s: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetenv(s: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrcpy(dst: Long, src: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrncpy(dst: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrcat(s: Long, ct: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrncat(s: Long, ct: Long, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrcmp(cs: Long, ct: Long): Int

    @JvmStatic
    external fun libcFuchsiaStrncmp(cs: Long, ct: Long, n: Long): Int

    @JvmStatic
    external fun libcFuchsiaStrcoll(cs: Long, ct: Long): Int

    @JvmStatic
    external fun libcFuchsiaStrchr(cs: Long, c: Int): Long

    @JvmStatic
    external fun libcFuchsiaStrrchr(cs: Long, c: Int): Long

    @JvmStatic
    external fun libcFuchsiaStrspn(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrcspn(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrdup(cs: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrpbrk(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrstr(cs: Long, ct: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrlen(cs: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrnlen(cs: Long, maxlen: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrerror(n: Int): Long

    @JvmStatic
    external fun libcFuchsiaStrtok(s: Long, t: Long): Long

    @JvmStatic
    external fun libcFuchsiaStrxfrm(s: Long, ct: Long, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaWcslen(buf: Long): Long

    @JvmStatic
    external fun libcFuchsiaWcstombs(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaMemchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaWmemchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaMemcmp(cx: Long, ct: Long, n: Long): Int

    @JvmStatic
    external fun libcFuchsiaMemcpy(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaMemmove(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaMemset(dest: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaAbs(i: Int): Int

    @JvmStatic
    external fun libcFuchsiaLabs(i: Long): Long

    @JvmStatic
    external fun libcFuchsiaRand(): Int

    @JvmStatic
    external fun libcFuchsiaSrand(seed: Int)

    @JvmStatic
    external fun libcFuchsiaGetpwnam(name: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetpwuid(uid: Int): Long

    @JvmStatic
    external fun libcFuchsiaFprintf(stream: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaPrintf(format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaSnprintf(s: Long, n: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaSprintf(s: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaFscanf(stream: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaScanf(format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaSscanf(s: Long, format: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetcharUnlocked(): Int

    @JvmStatic
    external fun libcFuchsiaPutcharUnlocked(c: Int): Int

    @JvmStatic
    external fun libcFuchsiaSocket(domain: Int, ty: Int, protocol: Int): Int

    @JvmStatic
    external fun libcFuchsiaConnect(socket: Int, address: Long, len: Int): Int

    @JvmStatic
    external fun libcFuchsiaListen(socket: Int, backlog: Int): Int

    @JvmStatic
    external fun libcFuchsiaAccept(socket: Int, address: Long, addressLen: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetpeername(socket: Int, address: Long, addressLen: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetsockname(socket: Int, address: Long, addressLen: Long): Int

    @JvmStatic
    external fun libcFuchsiaSetsockopt(socket: Int, level: Int, name: Int, value: Long, optionLen: Int): Int

    @JvmStatic
    external fun libcFuchsiaSocketpair(domain: Int, type: Int, protocol: Int, socketVector: Long): Int

    @JvmStatic
    external fun libcFuchsiaSendto(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Int): Long

    @JvmStatic
    external fun libcFuchsiaShutdown(socket: Int, how: Int): Int

    @JvmStatic
    external fun libcFuchsiaChmod(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaFchmod(fd: Int, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaFstat(fildes: Int, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaMkdir(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaStat(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaPclose(stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaFdopen(fd: Int, mode: Long): Long

    @JvmStatic
    external fun libcFuchsiaFileno(stream: Long): Int

    @JvmStatic
    external fun libcFuchsiaOpen(path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaCreat(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaFcntl(fd: Int, cmd: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaOpendir(dirname: Long): Long

    @JvmStatic
    external fun libcFuchsiaReaddir(dirp: Long): Long

    @JvmStatic
    external fun libcFuchsiaReaddirR(dirp: Long, entry: Long, result: Long): Int

    @JvmStatic
    external fun libcFuchsiaClosedir(dirp: Long): Int

    @JvmStatic
    external fun libcFuchsiaRewinddir(dirp: Long)

    @JvmStatic
    external fun libcFuchsiaOpenat(dirfd: Int, pathname: Long, flags: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaFchmodat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaFchown(fd: Int, owner: Int, group: Int): Int

    @JvmStatic
    external fun libcFuchsiaFchownat(dirfd: Int, pathname: Long, owner: Int, group: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaFstatat(dirfd: Int, pathname: Long, buf: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaLinkat(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaMkdirat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaReadlinkat(dirfd: Int, pathname: Long, buf: Long, bufsiz: Long): Long

    @JvmStatic
    external fun libcFuchsiaRenameat(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long): Int

    @JvmStatic
    external fun libcFuchsiaSymlinkat(target: Long, newdirfd: Int, linkpath: Long): Int

    @JvmStatic
    external fun libcFuchsiaUnlinkat(dirfd: Int, pathname: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaAccess(path: Long, amode: Int): Int

    @JvmStatic
    external fun libcFuchsiaAlarm(seconds: Int): Int

    @JvmStatic
    external fun libcFuchsiaChdir(dir: Long): Int

    @JvmStatic
    external fun libcFuchsiaChown(path: Long, uid: Int, gid: Int): Int

    @JvmStatic
    external fun libcFuchsiaLchown(path: Long, uid: Int, gid: Int): Int

    @JvmStatic
    external fun libcFuchsiaClose(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaDup(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaDup2(src: Int, dst: Int): Int

    @JvmStatic
    external fun libcFuchsiaExecl(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaExecle(path: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaExeclp(file: Long, arg0: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaExecv(prog: Long, argv: Long): Int

    @JvmStatic
    external fun libcFuchsiaExecve(prog: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcFuchsiaExecvp(c: Long, argv: Long): Int

    @JvmStatic
    external fun libcFuchsiaFork(): Int

    @JvmStatic
    external fun libcFuchsiaFpathconf(filedes: Int, name: Int): Long

    @JvmStatic
    external fun libcFuchsiaGetcwd(buf: Long, size: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetegid(): Int

    @JvmStatic
    external fun libcFuchsiaGeteuid(): Int

    @JvmStatic
    external fun libcFuchsiaGetgid(): Int

    @JvmStatic
    external fun libcFuchsiaGetgroups(ngroupsMax: Int, groups: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetlogin(): Long

    @JvmStatic
    external fun libcFuchsiaGetopt(argc: Int, argv: Long, optstr: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetpgid(pid: Int): Int

    @JvmStatic
    external fun libcFuchsiaGetpgrp(): Int

    @JvmStatic
    external fun libcFuchsiaGetpid(): Int

    @JvmStatic
    external fun libcFuchsiaGetppid(): Int

    @JvmStatic
    external fun libcFuchsiaGetuid(): Int

    @JvmStatic
    external fun libcFuchsiaIsatty(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaLink(src: Long, dst: Long): Int

    @JvmStatic
    external fun libcFuchsiaLseek(fd: Int, offset: Long, whence: Int): Long

    @JvmStatic
    external fun libcFuchsiaPathconf(path: Long, name: Int): Long

    @JvmStatic
    external fun libcFuchsiaPause(): Int

    @JvmStatic
    external fun libcFuchsiaPipe(fds: Long): Int

    @JvmStatic
    external fun libcFuchsiaPosixMemalign(memptr: Long, align: Long, size: Long): Int

    @JvmStatic
    external fun libcFuchsiaRead(fd: Int, buf: Long, count: Long): Long

    @JvmStatic
    external fun libcFuchsiaRmdir(path: Long): Int

    @JvmStatic
    external fun libcFuchsiaSeteuid(uid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetegid(gid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetgid(gid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetpgid(pid: Int, pgid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetsid(): Int

    @JvmStatic
    external fun libcFuchsiaSetuid(uid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSleep(secs: Int): Int

    @JvmStatic
    external fun libcFuchsiaNanosleep(rqtp: Long, rmtp: Long): Int

    @JvmStatic
    external fun libcFuchsiaTcgetpgrp(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaTcsetpgrp(fd: Int, pgrp: Int): Int

    @JvmStatic
    external fun libcFuchsiaTtyname(fd: Int): Long

    @JvmStatic
    external fun libcFuchsiaUnlink(c: Long): Int

    @JvmStatic
    external fun libcFuchsiaWait(status: Long): Int

    @JvmStatic
    external fun libcFuchsiaWaitpid(pid: Int, status: Long, options: Int): Int

    @JvmStatic
    external fun libcFuchsiaWrite(fd: Int, buf: Long, count: Long): Long

    @JvmStatic
    external fun libcFuchsiaPread(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcFuchsiaPwrite(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcFuchsiaUmask(mask: Int): Int

    @JvmStatic
    external fun libcFuchsiaUtime(file: Long, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaKill(pid: Int, sig: Int): Int

    @JvmStatic
    external fun libcFuchsiaMlock(addr: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaMunlock(addr: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaMlockall(flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaMunlockall(): Int

    @JvmStatic
    external fun libcFuchsiaMmap(addr: Long, len: Long, prot: Int, flags: Int, fd: Int, offset: Long): Long

    @JvmStatic
    external fun libcFuchsiaMunmap(addr: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaIfNametoindex(ifname: Long): Int

    @JvmStatic
    external fun libcFuchsiaIfIndextoname(ifindex: Int, ifname: Long): Long

    @JvmStatic
    external fun libcFuchsiaLstat(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaFsync(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetenv(name: Long, value: Long, overwrite: Int): Int

    @JvmStatic
    external fun libcFuchsiaUnsetenv(name: Long): Int

    @JvmStatic
    external fun libcFuchsiaSymlink(path1: Long, path2: Long): Int

    @JvmStatic
    external fun libcFuchsiaFtruncate(fd: Int, length: Long): Int

    @JvmStatic
    external fun libcFuchsiaSignal(signum: Int, handler: Long): Long

    @JvmStatic
    external fun libcFuchsiaRealpath(pathname: Long, resolved: Long): Long

    @JvmStatic
    external fun libcFuchsiaFlock(fd: Int, operation: Int): Int

    @JvmStatic
    external fun libcFuchsiaGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcFuchsiaTimes(buf: Long): Long

    @JvmStatic
    external fun libcFuchsiaPthreadSelf(): Long

    @JvmStatic
    external fun libcFuchsiaPthreadJoin(native: Long, value: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadExit(value: Long)

    @JvmStatic
    external fun libcFuchsiaPthreadAttrInit(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrGetstacksize(attr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrSetstacksize(attr: Long, stackSize: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrSetdetachstate(attr: Long, state: Int): Int

    @JvmStatic
    external fun libcFuchsiaPthreadDetach(thread: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedYield(): Int

    @JvmStatic
    external fun libcFuchsiaPthreadKeyCreate(key: Long, dtor: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadKeyDelete(key: Int): Int

    @JvmStatic
    external fun libcFuchsiaPthreadGetspecific(key: Int): Long

    @JvmStatic
    external fun libcFuchsiaPthreadSetspecific(key: Int, value: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexInit(lock: Long, attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexDestroy(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexLock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexTrylock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexUnlock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexattrInit(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexattrSettype(attr: Long, type: Int): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondInit(cond: Long, attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondWait(cond: Long, lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondTimedwait(cond: Long, lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondSignal(cond: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondBroadcast(cond: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondDestroy(cond: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondattrInit(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockInit(lock: Long, attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockDestroy(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockRdlock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockTryrdlock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockWrlock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockTrywrlock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockUnlock(lock: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockattrInit(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadRwlockattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadGetnameNp(thread: Long, name: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadSetnameNp(thread: Long, name: Long): Int

    @JvmStatic
    external fun libcFuchsiaStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetsockopt(sockfd: Int, level: Int, optname: Int, optval: Long, optlen: Long): Int

    @JvmStatic
    external fun libcFuchsiaRaise(signum: Int): Int

    @JvmStatic
    external fun libcFuchsiaSigaction(signum: Int, act: Long, oldact: Long): Int

    @JvmStatic
    external fun libcFuchsiaUtimes(filename: Long, times: Long): Int

    @JvmStatic
    external fun libcFuchsiaDlopen(filename: Long, flag: Int): Long

    @JvmStatic
    external fun libcFuchsiaDlerror(): Long

    @JvmStatic
    external fun libcFuchsiaDlsym(handle: Long, symbol: Long): Long

    @JvmStatic
    external fun libcFuchsiaDlclose(handle: Long): Int

    @JvmStatic
    external fun libcFuchsiaDladdr(addr: Long, info: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetaddrinfo(node: Long, service: Long, hints: Long, res: Long): Int

    @JvmStatic
    external fun libcFuchsiaFreeaddrinfo(res: Long)

    @JvmStatic
    external fun libcFuchsiaGaiStrerror(errcode: Int): Long

    @JvmStatic
    external fun libcFuchsiaResInit(): Int

    @JvmStatic
    external fun libcFuchsiaGmtimeR(timeP: Long, result: Long): Long

    @JvmStatic
    external fun libcFuchsiaLocaltimeR(timeP: Long, result: Long): Long

    @JvmStatic
    external fun libcFuchsiaMktime(tm: Long): Long

    @JvmStatic
    external fun libcFuchsiaTime(time: Long): Long

    @JvmStatic
    external fun libcFuchsiaGmtime(timeP: Long): Long

    @JvmStatic
    external fun libcFuchsiaLocaltime(timeP: Long): Long

    @JvmStatic
    external fun libcFuchsiaMknod(pathname: Long, mode: Int, dev: Long): Int

    @JvmStatic
    external fun libcFuchsiaUname(buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaGethostname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetservbyname(name: Long, proto: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetprotobyname(name: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetprotobynumber(proto: Int): Long

    @JvmStatic
    external fun libcFuchsiaUsleep(secs: Int): Int

    @JvmStatic
    external fun libcFuchsiaSend(socket: Int, buf: Long, len: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaRecv(socket: Int, buf: Long, len: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaPutenv(string: Long): Int

    @JvmStatic
    external fun libcFuchsiaPoll(fds: Long, nfds: Long, timeout: Int): Int

    @JvmStatic
    external fun libcFuchsiaSelect(nfds: Int, readfds: Long, writefds: Long, errorfds: Long, timeout: Long): Int

    @JvmStatic
    external fun libcFuchsiaSetlocale(category: Int, locale: Long): Long

    @JvmStatic
    external fun libcFuchsiaLocaleconv(): Long

    @JvmStatic
    external fun libcFuchsiaSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemWait(sem: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemTrywait(sem: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemPost(sem: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcFuchsiaStatvfs(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaFstatvfs(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaReadlink(path: Long, buf: Long, bufsz: Long): Long

    @JvmStatic
    external fun libcFuchsiaSigemptyset(set: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigaddset(set: Long, signum: Int): Int

    @JvmStatic
    external fun libcFuchsiaSigfillset(set: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigdelset(set: Long, signum: Int): Int

    @JvmStatic
    external fun libcFuchsiaSigismember(set: Long, signum: Int): Int

    @JvmStatic
    external fun libcFuchsiaSigprocmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigpending(set: Long): Int

    @JvmStatic
    external fun libcFuchsiaTimegm(tm: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetsid(pid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSysconf(name: Int): Long

    @JvmStatic
    external fun libcFuchsiaMkfifo(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaPselect(nfds: Int, readfds: Long, writefds: Long, errorfds: Long, timeout: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcFuchsiaFseeko(stream: Long, offset: Long, whence: Int): Int

    @JvmStatic
    external fun libcFuchsiaFtello(stream: Long): Long

    @JvmStatic
    external fun libcFuchsiaTcdrain(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaCfgetispeed(termios: Long): Int

    @JvmStatic
    external fun libcFuchsiaCfgetospeed(termios: Long): Int

    @JvmStatic
    external fun libcFuchsiaCfmakeraw(termios: Long)

    @JvmStatic
    external fun libcFuchsiaCfsetispeed(termios: Long, speed: Int): Int

    @JvmStatic
    external fun libcFuchsiaCfsetospeed(termios: Long, speed: Int): Int

    @JvmStatic
    external fun libcFuchsiaCfsetspeed(termios: Long, speed: Int): Int

    @JvmStatic
    external fun libcFuchsiaTcgetattr(fd: Int, termios: Long): Int

    @JvmStatic
    external fun libcFuchsiaTcsetattr(fd: Int, optionalActions: Int, termios: Long): Int

    @JvmStatic
    external fun libcFuchsiaTcflow(fd: Int, action: Int): Int

    @JvmStatic
    external fun libcFuchsiaTcflush(fd: Int, action: Int): Int

    @JvmStatic
    external fun libcFuchsiaTcgetsid(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaTcsendbreak(fd: Int, duration: Int): Int

    @JvmStatic
    external fun libcFuchsiaMkstemp(template: Long): Int

    @JvmStatic
    external fun libcFuchsiaMkdtemp(template: Long): Long

    @JvmStatic
    external fun libcFuchsiaTmpnam(ptr: Long): Long

    @JvmStatic
    external fun libcFuchsiaOpenlog(ident: Long, logopt: Int, facility: Int)

    @JvmStatic
    external fun libcFuchsiaCloselog()

    @JvmStatic
    external fun libcFuchsiaSetlogmask(maskpri: Int): Int

    @JvmStatic
    external fun libcFuchsiaSyslog(priority: Int, message: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long)

    @JvmStatic
    external fun libcFuchsiaGrantpt(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaPosixOpenpt(flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaPtsname(fd: Int): Long

    @JvmStatic
    external fun libcFuchsiaUnlockpt(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcFuchsiaClockGetres(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcFuchsiaClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcFuchsiaClockSettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcFuchsiaDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadGetattrNp(native: Long, attr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcFuchsiaMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcFuchsiaSetgroups(ngroups: Long, ptr: Long): Int

    @JvmStatic
    external fun libcFuchsiaPipe2(fds: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaStatfs(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaFstatfs(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcFuchsiaPosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcFuchsiaFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcFuchsiaUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcFuchsiaDuplocale(base: Long): Long

    @JvmStatic
    external fun libcFuchsiaFreelocale(loc: Long)

    @JvmStatic
    external fun libcFuchsiaNewlocale(mask: Int, locale: Long, base: Long): Long

    @JvmStatic
    external fun libcFuchsiaUselocale(loc: Long): Long

    @JvmStatic
    external fun libcFuchsiaFdopendir(fd: Int): Long

    @JvmStatic
    external fun libcFuchsiaMknodat(dirfd: Int, pathname: Long, mode: Int, dev: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcFuchsiaAccept4(fd: Int, addr: Long, len: Long, flg: Int): Int

    @JvmStatic
    external fun libcFuchsiaPtsnameR(fd: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcFuchsiaClearenv(): Int

    @JvmStatic
    external fun libcFuchsiaWaitid(idtype: Int, id: Int, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetreuid(ruid: Int, euid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetregid(rgid: Int, egid: Int): Int

    @JvmStatic
    external fun libcFuchsiaGetresuid(ruid: Long, euid: Long, suid: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetresgid(rgid: Long, egid: Long, sgid: Long): Int

    @JvmStatic
    external fun libcFuchsiaAcct(filename: Long): Int

    @JvmStatic
    external fun libcFuchsiaBrk(addr: Long): Int

    @JvmStatic
    external fun libcFuchsiaSetresgid(rgid: Int, egid: Int, sgid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetresuid(ruid: Int, euid: Int, suid: Int): Int

    @JvmStatic
    external fun libcFuchsiaOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcFuchsiaExecvpe(file: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcFuchsiaFexecve(fd: Int, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcFuchsiaIoctl(fd: Int, request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaLutimes(file: Long, times: Long): Int

    @JvmStatic
    external fun libcFuchsiaSetpwent()

    @JvmStatic
    external fun libcFuchsiaEndpwent()

    @JvmStatic
    external fun libcFuchsiaGetpwent(): Long

    @JvmStatic
    external fun libcFuchsiaShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaShmget(key: Int, size: Long, shmflg: Int): Int

    @JvmStatic
    external fun libcFuchsiaShmat(shmid: Int, shmaddr: Long, shmflg: Int): Long

    @JvmStatic
    external fun libcFuchsiaShmdt(shmaddr: Long): Int

    @JvmStatic
    external fun libcFuchsiaShmctl(shmid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaFtok(pathname: Long, projId: Int): Int

    @JvmStatic
    external fun libcFuchsiaSemget(key: Int, nsems: Int, semflag: Int): Int

    @JvmStatic
    external fun libcFuchsiaSemop(semid: Int, sops: Long, nsops: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemctl(semid: Int, semnum: Int, cmd: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaMsgctl(msqid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcFuchsiaMsgget(key: Int, msgflg: Int): Int

    @JvmStatic
    external fun libcFuchsiaMsgrcv(msqid: Int, msgp: Long, msgsz: Long, msgtyp: Long, msgflg: Int): Long

    @JvmStatic
    external fun libcFuchsiaMsgsnd(msqid: Int, msgp: Long, msgsz: Long, msgflg: Int): Int

    @JvmStatic
    external fun libcFuchsiaMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcFuchsiaErrnoLocation(): Long

    @JvmStatic
    external fun libcFuchsiaFallocate(fd: Int, mode: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaPosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaReadahead(fd: Int, offset: Long, count: Long): Long

    @JvmStatic
    external fun libcFuchsiaSignalfd(fd: Int, mask: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaTimerfdCreate(clockid: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaTimerfdGettime(fd: Int, currValue: Long): Int

    @JvmStatic
    external fun libcFuchsiaTimerfdSettime(fd: Int, flags: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcFuchsiaPwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcFuchsiaPreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcFuchsiaQuotactl(cmd: Int, special: Long, id: Int, data: Long): Int

    @JvmStatic
    external fun libcFuchsiaDup3(oldfd: Int, newfd: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaSigtimedwait(set: Long, info: Long, timeout: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigwaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcFuchsiaNlLanginfoL(item: Int, locale: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetnameinfo(sa: Long, salen: Int, host: Long, hostlen: Int, serv: Long, servlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaReboot(howTo: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetfsgid(gid: Int): Int

    @JvmStatic
    external fun libcFuchsiaSetfsuid(uid: Int): Int

    @JvmStatic
    external fun libcFuchsiaMkfifoat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcFuchsiaIfNameindex(): Long

    @JvmStatic
    external fun libcFuchsiaIfFreenameindex(ptr: Long)

    @JvmStatic
    external fun libcFuchsiaSyncFileRange(fd: Int, offset: Long, nbytes: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaGetifaddrs(ifap: Long): Int

    @JvmStatic
    external fun libcFuchsiaFreeifaddrs(ifa: Long)

    @JvmStatic
    external fun libcFuchsiaGlob(pattern: Long, flags: Int, errfunc: Long, pglob: Long): Int

    @JvmStatic
    external fun libcFuchsiaGlobfree(pglob: Long)

    @JvmStatic
    external fun libcFuchsiaPosixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcFuchsiaShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcFuchsiaSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcFuchsiaTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcFuchsiaMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcFuchsiaMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcFuchsiaMkstemps(template: Long, suffixlen: Int): Int

    @JvmStatic
    external fun libcFuchsiaFutimes(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcFuchsiaNlLanginfo(item: Int): Long

    @JvmStatic
    external fun libcFuchsiaBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcFuchsiaWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcFuchsiaReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcFuchsiaSendmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaRecvmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaGetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaSetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaVhangup(): Int

    @JvmStatic
    external fun libcFuchsiaSendmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaRecvmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcFuchsiaSync()

    @JvmStatic
    external fun libcFuchsiaSyscall(num: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcFuchsiaSchedGetaffinity(pid: Int, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedSetaffinity(pid: Int, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcFuchsiaUmount(target: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedGetPriorityMax(policy: Int): Int

    @JvmStatic
    external fun libcFuchsiaTee(fdIn: Int, fdOut: Int, len: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaSettimeofday(tv: Long, tz: Long): Int

    @JvmStatic
    external fun libcFuchsiaSplice(fdIn: Int, offIn: Long, fdOut: Int, offOut: Long, len: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaEventfd(initval: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaSchedRrGetInterval(pid: Int, tp: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemTimedwait(sem: Long, abstime: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemGetvalue(sem: Long, sval: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedSetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcFuchsiaSwapoff(puath: Long): Int

    @JvmStatic
    external fun libcFuchsiaVmsplice(fd: Int, iov: Long, nrSegs: Long, flags: Int): Long

    @JvmStatic
    external fun libcFuchsiaMount(src: Long, target: Long, fstype: Long, flags: Long, data: Long): Int

    @JvmStatic
    external fun libcFuchsiaPersonality(persona: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedGetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcFuchsiaPpoll(fds: Long, nfds: Long, timeout: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcFuchsiaClone(cb: Long, childStack: Long, flags: Int, arg: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedGetscheduler(pid: Int): Int

    @JvmStatic
    external fun libcFuchsiaClockNanosleep(clkId: Int, flags: Int, rqtp: Long, rmtp: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAttrSetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcFuchsiaSethostname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcFuchsiaSchedGetPriorityMin(policy: Int): Int

    @JvmStatic
    external fun libcFuchsiaUmount2(target: Long, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaSwapon(path: Long, swapflags: Int): Int

    @JvmStatic
    external fun libcFuchsiaSchedSetscheduler(pid: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigaltstack(ss: Long, oss: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemClose(sem: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetdtablesize(): Int

    @JvmStatic
    external fun libcFuchsiaGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcFuchsiaInitgroups(user: Long, group: Int): Int

    @JvmStatic
    external fun libcFuchsiaPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcFuchsiaSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcFuchsiaGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcFuchsiaPthreadCancel(thread: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadKill(thread: Long, sig: Int): Int

    @JvmStatic
    external fun libcFuchsiaSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcFuchsiaDaemon(nochdir: Int, noclose: Int): Int

    @JvmStatic
    external fun libcFuchsiaGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcFuchsiaSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcFuchsiaPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcFuchsiaGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcFuchsiaSetgrent()

    @JvmStatic
    external fun libcFuchsiaEndgrent()

    @JvmStatic
    external fun libcFuchsiaGetgrent(): Long

    @JvmStatic
    external fun libcFuchsiaGetgrouplist(user: Long, group: Int, groups: Long, ngroups: Long): Int

    @JvmStatic
    external fun libcFuchsiaPopen(command: Long, mode: Long): Long

    @JvmStatic
    external fun libcFuchsiaFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcFuchsiaPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcFuchsiaDlIteratePhdr(callback: Long, data: Long): Int
}

public actual fun isalnum(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsalnum(c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsalpha(c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIscntrl(c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsdigit(c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsgraph(c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIslower(c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsprint(c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIspunct(c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsspace(c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsupper(c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsxdigit(c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsblank(c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaTolower(c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaToupper(c.toInt()).toCInt()

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaFopen(filename.rawAddress, mode.rawAddress))

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaFreopen(filename.rawAddress, mode.rawAddress, file.rawAddress))

public actual fun fflush(file: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFflush(file.rawAddress).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFclose(file.rawAddress).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaRemove(filename.rawAddress).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaRename(oldname.rawAddress, newname.rawAddress).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaTmpfile())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetvbuf(stream.rawAddress, buffer.rawAddress, mode.toInt(), size.toLong()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaSetbuf(stream.rawAddress, buf.rawAddress)
}

public actual fun getchar(): CInt =
    FuchsiaJniBridge.libcFuchsiaGetchar().toCInt()

public actual fun putchar(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPutchar(c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFgetc(stream.rawAddress).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaFgets(buf.rawAddress, n.toInt(), stream.rawAddress))

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFputc(c.toInt(), stream.rawAddress).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFputs(s.rawAddress, stream.rawAddress).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPuts(s.rawAddress).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUngetc(c.toInt(), stream.rawAddress).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    FuchsiaJniBridge.libcFuchsiaFread(ptr.rawAddress, size.toLong(), nobj.toLong(), stream.rawAddress).toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    FuchsiaJniBridge.libcFuchsiaFwrite(ptr.rawAddress, size.toLong(), nobj.toLong(), stream.rawAddress).toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFseek(stream.rawAddress, offset.toLong(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    FuchsiaJniBridge.libcFuchsiaFtell(stream.rawAddress).toCLong()

public actual fun rewind(stream: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaRewind(stream.rawAddress)
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFgetpos(stream.rawAddress, ptr.rawAddress).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFsetpos(stream.rawAddress, ptr.rawAddress).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFeof(stream.rawAddress).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFerror(stream.rawAddress).toCInt()

public actual fun perror(s: ConstPtr) {
    FuchsiaJniBridge.libcFuchsiaPerror(s.rawAddress)
}

public actual fun atof(s: ConstPtr): CDouble =
    FuchsiaJniBridge.libcFuchsiaAtof(s.rawAddress).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaAtoi(s.rawAddress).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    FuchsiaJniBridge.libcFuchsiaAtol(s.rawAddress).toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    FuchsiaJniBridge.libcFuchsiaAtoll(s.rawAddress).toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    FuchsiaJniBridge.libcFuchsiaStrtod(s.rawAddress, endp.rawAddress).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    FuchsiaJniBridge.libcFuchsiaStrtof(s.rawAddress, endp.rawAddress).toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    FuchsiaJniBridge.libcFuchsiaStrtol(s.rawAddress, endp.rawAddress, base.toInt()).toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    FuchsiaJniBridge.libcFuchsiaStrtoll(s.rawAddress, endp.rawAddress, base.toInt()).toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    FuchsiaJniBridge.libcFuchsiaStrtoul(s.rawAddress, endp.rawAddress, base.toInt()).toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    FuchsiaJniBridge.libcFuchsiaStrtoull(s.rawAddress, endp.rawAddress, base.toInt()).toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaCalloc(nobj.toLong(), size.toLong()))

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMalloc(size.toLong()))

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaRealloc(p.rawAddress, size.toLong()))

public actual fun free(p: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaFree(p.rawAddress)
}

public actual fun abort(): Nothing {
    FuchsiaJniBridge.libcFuchsiaAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    FuchsiaJniBridge.libcFuchsiaExit(status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaAtexit(cb.rawAddress).toCInt()

public actual fun system(s: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSystem(s.rawAddress).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetenv(s.rawAddress))

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrcpy(dst.rawAddress, src.rawAddress))

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrncpy(dst.rawAddress, src.rawAddress, n.toLong()))

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrcat(s.rawAddress, ct.rawAddress))

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrncat(s.rawAddress, ct.rawAddress, n.toLong()))

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaStrcmp(cs.rawAddress, ct.rawAddress).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaStrncmp(cs.rawAddress, ct.rawAddress, n.toLong()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaStrcoll(cs.rawAddress, ct.rawAddress).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrchr(cs.rawAddress, c.toInt()))

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrrchr(cs.rawAddress, c.toInt()))

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    FuchsiaJniBridge.libcFuchsiaStrspn(cs.rawAddress, ct.rawAddress).toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    FuchsiaJniBridge.libcFuchsiaStrcspn(cs.rawAddress, ct.rawAddress).toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrdup(cs.rawAddress))

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrpbrk(cs.rawAddress, ct.rawAddress))

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrstr(cs.rawAddress, ct.rawAddress))

public actual fun strlen(cs: ConstPtr): SizeT =
    FuchsiaJniBridge.libcFuchsiaStrlen(cs.rawAddress).toUsize()

public actual fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    FuchsiaJniBridge.libcFuchsiaStrnlen(cs.rawAddress, maxlen.toLong()).toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrerror(n.toInt()))

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaStrtok(s.rawAddress, t.rawAddress))

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    FuchsiaJniBridge.libcFuchsiaStrxfrm(s.rawAddress, ct.rawAddress, n.toLong()).toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    FuchsiaJniBridge.libcFuchsiaWcslen(buf.rawAddress).toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    FuchsiaJniBridge.libcFuchsiaWcstombs(dest.rawAddress, src.rawAddress, n.toLong()).toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMemchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaWmemchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMemcmp(cx.rawAddress, ct.rawAddress, n.toLong()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMemcpy(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMemmove(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMemset(dest.rawAddress, c.toInt(), n.toLong()))

public actual fun abs(i: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    FuchsiaJniBridge.libcFuchsiaLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    FuchsiaJniBridge.libcFuchsiaRand().toCInt()

public actual fun srand(seed: CUint) {
    FuchsiaJniBridge.libcFuchsiaSrand(seed.toInt())
}

public actual fun getpwnam(name: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetpwnam(name.rawAddress))

public actual fun getpwuid(uid: UidT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetpwuid(uid.toInt()))

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaFprintf(stream.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaPrintf(format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaSnprintf(s.rawAddress, n.toLong(), format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaSprintf(s.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaFscanf(stream.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaScanf(format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaSscanf(s.rawAddress, format.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun getcharUnlocked(): CInt =
    FuchsiaJniBridge.libcFuchsiaGetcharUnlocked().toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPutcharUnlocked(c.toInt()).toCInt()

public actual fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSocket(domain.toInt(), ty.toInt(), protocol.toInt()).toCInt()

public actual fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    FuchsiaJniBridge.libcFuchsiaConnect(socket.toInt(), address.rawAddress, len.toInt()).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaListen(socket.toInt(), backlog.toInt()).toCInt()

public actual fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaAccept(socket.toInt(), address.rawAddress, addressLen.rawAddress).toCInt()

public actual fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetpeername(socket.toInt(), address.rawAddress, addressLen.rawAddress).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetsockname(socket.toInt(), address.rawAddress, addressLen.rawAddress).toCInt()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress, optionLen.toInt()).toCInt()

public actual fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSocketpair(domain.toInt(), type.toInt(), protocol.toInt(), socketVector.rawAddress).toCInt()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaSendto(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.toInt()).toIsize()

public actual fun shutdown(socket: CInt, how: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaShutdown(socket.toInt(), how.toInt()).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaChmod(path.rawAddress, mode.toInt()).toCInt()

public actual fun fchmod(fd: CInt, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaFchmod(fd.toInt(), mode.toInt()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFstat(fildes.toInt(), buf.rawAddress).toCInt()

public actual fun mkdir(path: ConstPtr, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMkdir(path.rawAddress, mode.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaStat(path.rawAddress, buf.rawAddress).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPclose(stream.rawAddress).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaFdopen(fd.toInt(), mode.rawAddress))

public actual fun fileno(stream: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFileno(stream.rawAddress).toCInt()

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaOpen(path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaCreat(path.rawAddress, mode.toInt()).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun opendir(dirname: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaOpendir(dirname.rawAddress))

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaReaddir(dirp.rawAddress))

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaReaddirR(dirp.rawAddress, entry.rawAddress, result.rawAddress).toCInt()

public actual fun closedir(dirp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaClosedir(dirp.rawAddress).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaRewinddir(dirp.rawAddress)
}

public actual fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaOpenat(dirfd.toInt(), pathname.rawAddress, flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFchmodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaFchown(fd.toInt(), owner.toInt(), group.toInt()).toCInt()

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFchownat(dirfd.toInt(), pathname.rawAddress, owner.toInt(), group.toInt(), flags.toInt()).toCInt()

public actual fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFstatat(dirfd.toInt(), pathname.rawAddress, buf.rawAddress, flags.toInt()).toCInt()

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaLinkat(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress, flags.toInt()).toCInt()

public actual fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMkdirat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaReadlinkat(dirfd.toInt(), pathname.rawAddress, buf.rawAddress, bufsiz.toLong()).toIsize()

public actual fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaRenameat(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSymlinkat(target.rawAddress, newdirfd.toInt(), linkpath.rawAddress).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaUnlinkat(dirfd.toInt(), pathname.rawAddress, flags.toInt()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaAccess(path.rawAddress, amode.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    FuchsiaJniBridge.libcFuchsiaAlarm(seconds.toInt()).toCUint()

public actual fun chdir(dir: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaChdir(dir.rawAddress).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaChown(path.rawAddress, uid.toInt(), gid.toInt()).toCInt()

public actual fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaLchown(path.rawAddress, uid.toInt(), gid.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaClose(fd.toInt()).toCInt()

public actual fun dup(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaDup(fd.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaDup2(src.toInt(), dst.toInt()).toCInt()

public actual fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaExecl(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaExecle(path.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaExeclp(file.rawAddress, arg0.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun execv(prog: ConstPtr, argv: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaExecv(prog.rawAddress, argv.rawAddress).toCInt()

public actual fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaExecve(prog.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun execvp(c: ConstPtr, argv: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaExecvp(c.rawAddress, argv.rawAddress).toCInt()

public actual fun fork(): PidT =
    FuchsiaJniBridge.libcFuchsiaFork()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    FuchsiaJniBridge.libcFuchsiaFpathconf(filedes.toInt(), name.toInt()).toCLong()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetcwd(buf.rawAddress, size.toLong()))

public actual fun getegid(): GidT =
    FuchsiaJniBridge.libcFuchsiaGetegid().toUInt()

public actual fun geteuid(): UidT =
    FuchsiaJniBridge.libcFuchsiaGeteuid().toUInt()

public actual fun getgid(): GidT =
    FuchsiaJniBridge.libcFuchsiaGetgid().toUInt()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetgroups(ngroupsMax.toInt(), groups.rawAddress).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetlogin())

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetopt(argc.toInt(), argv.rawAddress, optstr.rawAddress).toCInt()

public actual fun getpgid(pid: PidT): PidT =
    FuchsiaJniBridge.libcFuchsiaGetpgid(pid)

public actual fun getpgrp(): PidT =
    FuchsiaJniBridge.libcFuchsiaGetpgrp()

public actual fun getpid(): PidT =
    FuchsiaJniBridge.libcFuchsiaGetpid()

public actual fun getppid(): PidT =
    FuchsiaJniBridge.libcFuchsiaGetppid()

public actual fun getuid(): UidT =
    FuchsiaJniBridge.libcFuchsiaGetuid().toUInt()

public actual fun isatty(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaIsatty(fd.toInt()).toCInt()

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaLink(src.rawAddress, dst.rawAddress).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    FuchsiaJniBridge.libcFuchsiaLseek(fd.toInt(), offset, whence.toInt())

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    FuchsiaJniBridge.libcFuchsiaPathconf(path.rawAddress, name.toInt()).toCLong()

public actual fun pause(): CInt =
    FuchsiaJniBridge.libcFuchsiaPause().toCInt()

public actual fun pipe(fds: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPipe(fds.rawAddress).toCInt()

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaPosixMemalign(memptr.rawAddress, align.toLong(), size.toLong()).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaRead(fd.toInt(), buf.rawAddress, count.toLong()).toIsize()

public actual fun rmdir(path: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaRmdir(path.rawAddress).toCInt()

public actual fun seteuid(uid: UidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSeteuid(uid.toInt()).toCInt()

public actual fun setegid(gid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetegid(gid.toInt()).toCInt()

public actual fun setgid(gid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetgid(gid.toInt()).toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetpgid(pid, pgid).toCInt()

public actual fun setsid(): PidT =
    FuchsiaJniBridge.libcFuchsiaSetsid()

public actual fun setuid(uid: UidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetuid(uid.toInt()).toCInt()

public actual fun sleep(secs: CUint): CUint =
    FuchsiaJniBridge.libcFuchsiaSleep(secs.toInt()).toCUint()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaNanosleep(rqtp.rawAddress, rmtp.rawAddress).toCInt()

public actual fun tcgetpgrp(fd: CInt): PidT =
    FuchsiaJniBridge.libcFuchsiaTcgetpgrp(fd.toInt())

public actual fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    FuchsiaJniBridge.libcFuchsiaTcsetpgrp(fd.toInt(), pgrp).toCInt()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaTtyname(fd.toInt()))

public actual fun unlink(c: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUnlink(c.rawAddress).toCInt()

public actual fun wait(status: MutPtr): PidT =
    FuchsiaJniBridge.libcFuchsiaWait(status.rawAddress)

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    FuchsiaJniBridge.libcFuchsiaWaitpid(pid, status.rawAddress, options.toInt())

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaWrite(fd.toInt(), buf.rawAddress, count.toLong()).toIsize()

public actual fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaPread(fd.toInt(), buf.rawAddress, count.toLong(), offset).toIsize()

public actual fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaPwrite(fd.toInt(), buf.rawAddress, count.toLong(), offset).toIsize()

public actual fun umask(mask: ModeT): ModeT =
    FuchsiaJniBridge.libcFuchsiaUmask(mask.toInt()).toUInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUtime(file.rawAddress, buf.rawAddress).toCInt()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaKill(pid, sig.toInt()).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMlock(addr.rawAddress, len.toLong()).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMunlock(addr.rawAddress, len.toLong()).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMlockall(flags.toInt()).toCInt()

public actual fun munlockall(): CInt =
    FuchsiaJniBridge.libcFuchsiaMunlockall().toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMmap(addr.rawAddress, len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset))

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMunmap(addr.rawAddress, len.toLong()).toCInt()

public actual fun ifNametoindex(ifname: ConstPtr): CUint =
    FuchsiaJniBridge.libcFuchsiaIfNametoindex(ifname.rawAddress).toCUint()

public actual fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaIfIndextoname(ifindex.toInt(), ifname.rawAddress))

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaLstat(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fsync(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFsync(fd.toInt()).toCInt()

public actual fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSetenv(name.rawAddress, value.rawAddress, overwrite.toInt()).toCInt()

public actual fun unsetenv(name: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUnsetenv(name.rawAddress).toCInt()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSymlink(path1.rawAddress, path2.rawAddress).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    FuchsiaJniBridge.libcFuchsiaFtruncate(fd.toInt(), length).toCInt()

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    FuchsiaJniBridge.libcFuchsiaSignal(signum.toInt(), handler.toLong()).toUsize()

public actual fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaRealpath(pathname.rawAddress, resolved.rawAddress))

public actual fun flock(fd: CInt, operation: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFlock(fd.toInt(), operation.toInt()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    FuchsiaJniBridge.libcFuchsiaTimes(buf.rawAddress).toCLong()

public actual fun pthreadSelf(): PthreadT =
    FuchsiaJniBridge.libcFuchsiaPthreadSelf().toCUlong()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadJoin(native.toLong(), value.rawAddress).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    FuchsiaJniBridge.libcFuchsiaPthreadExit(value.rawAddress)
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrInit(attr.rawAddress).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrGetstacksize(attr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrSetstacksize(attr.rawAddress, stackSize.toLong()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrSetdetachstate(attr.rawAddress, state.toInt()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadDetach(thread.toLong()).toCInt()

public actual fun schedYield(): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedYield().toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadKeyCreate(key.rawAddress, (dtor?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadKeyDelete(key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaPthreadGetspecific(key.toInt()))

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadSetspecific(key.toInt(), value.rawAddress).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexInit(lock.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexDestroy(lock.rawAddress).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexLock(lock.rawAddress).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexTrylock(lock.rawAddress).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexUnlock(lock.rawAddress).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexattrInit(attr.rawAddress).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexattrSettype(attr.rawAddress, type.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondInit(cond.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondWait(cond.rawAddress, lock.rawAddress).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondTimedwait(cond.rawAddress, lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondSignal(cond.rawAddress).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondBroadcast(cond.rawAddress).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondDestroy(cond.rawAddress).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondattrInit(attr.rawAddress).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockInit(lock.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadRwlockDestroy(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockDestroy(lock.rawAddress).toCInt()

public actual fun pthreadRwlockRdlock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockRdlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockTryrdlock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockTryrdlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockWrlock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockWrlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockTrywrlock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockTrywrlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockUnlock(lock: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockUnlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockattrInit(attr.rawAddress).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadRwlockattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadGetnameNp(thread.toLong(), name.rawAddress, len.toLong()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadSetnameNp(thread.toLong(), name.rawAddress).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress, optlen.rawAddress).toCInt()

public actual fun raise(signum: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaRaise(signum.toInt()).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigaction(signum.toInt(), act.rawAddress, oldact.rawAddress).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUtimes(filename.rawAddress, times.rawAddress).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaDlopen(filename.rawAddress, flag.toInt()))

public actual fun dlerror(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaDlerror())

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaDlsym(handle.rawAddress, symbol.rawAddress))

public actual fun dlclose(handle: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaDlclose(handle.rawAddress).toCInt()

public actual fun dladdr(addr: ConstPtr, info: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaDladdr(addr.rawAddress, info.rawAddress).toCInt()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetaddrinfo(node.rawAddress, service.rawAddress, hints.rawAddress, res.rawAddress).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaFreeaddrinfo(res.rawAddress)
}

public actual fun gaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr(FuchsiaJniBridge.libcFuchsiaGaiStrerror(errcode.toInt()))

public actual fun resInit(): CInt =
    FuchsiaJniBridge.libcFuchsiaResInit().toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGmtimeR(timeP.rawAddress, result.rawAddress))

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaLocaltimeR(timeP.rawAddress, result.rawAddress))

public actual fun mktime(tm: MutPtr): TimeT =
    FuchsiaJniBridge.libcFuchsiaMktime(tm.rawAddress).toCLong()

public actual fun time(time: MutPtr): TimeT =
    FuchsiaJniBridge.libcFuchsiaTime(time.rawAddress).toCLong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGmtime(timeP.rawAddress))

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaLocaltime(timeP.rawAddress))

public actual fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    FuchsiaJniBridge.libcFuchsiaMknod(pathname.rawAddress, mode.toInt(), dev.toLong()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUname(buf.rawAddress).toCInt()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaGethostname(name.rawAddress, len.toLong()).toCInt()

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetservbyname(name.rawAddress, proto.rawAddress))

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetprotobyname(name.rawAddress))

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetprotobynumber(proto.toInt()))

public actual fun usleep(secs: CUint): CInt =
    FuchsiaJniBridge.libcFuchsiaUsleep(secs.toInt()).toCInt()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaSend(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt()).toIsize()

public actual fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaRecv(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt()).toIsize()

public actual fun putenv(string: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPutenv(string.rawAddress).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPoll(fds.rawAddress, nfds.toLong(), timeout.toInt()).toCInt()

public actual fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSelect(nfds.toInt(), readfds.rawAddress, writefds.rawAddress, errorfds.rawAddress, timeout.rawAddress).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaSetlocale(category.toInt(), locale.rawAddress))

public actual fun localeconv(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaLocaleconv())

public actual fun semDestroy(sem: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemDestroy(sem.rawAddress).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemWait(sem.rawAddress).toCInt()

public actual fun semTrywait(sem: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemTrywait(sem.rawAddress).toCInt()

public actual fun semPost(sem: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemPost(sem.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    FuchsiaJniBridge.libcFuchsiaSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun statvfs(path: ConstPtr, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaStatvfs(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fstatvfs(fd: CInt, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFstatvfs(fd.toInt(), buf.rawAddress).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaReadlink(path.rawAddress, buf.rawAddress, bufsz.toLong()).toIsize()

public actual fun sigemptyset(set: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigemptyset(set.rawAddress).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSigaddset(set.rawAddress, signum.toInt()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigfillset(set.rawAddress).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSigdelset(set.rawAddress, signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSigismember(set.rawAddress, signum.toInt()).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigprocmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigpending(set.rawAddress).toCInt()

public actual fun timegm(tm: MutPtr): TimeT =
    FuchsiaJniBridge.libcFuchsiaTimegm(tm.rawAddress).toCLong()

public actual fun getsid(pid: PidT): PidT =
    FuchsiaJniBridge.libcFuchsiaGetsid(pid)

public actual fun sysconf(name: CInt): CLong =
    FuchsiaJniBridge.libcFuchsiaSysconf(name.toInt()).toCLong()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMkfifo(path.rawAddress, mode.toInt()).toCInt()

public actual fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPselect(nfds.toInt(), readfds.rawAddress, writefds.rawAddress, errorfds.rawAddress, timeout.rawAddress, sigmask.rawAddress).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFseeko(stream.rawAddress, offset, whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    FuchsiaJniBridge.libcFuchsiaFtello(stream.rawAddress)

public actual fun tcdrain(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaTcdrain(fd.toInt()).toCInt()

public actual fun cfgetispeed(termios: ConstPtr): SpeedT =
    FuchsiaJniBridge.libcFuchsiaCfgetispeed(termios.rawAddress).toCUint()

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    FuchsiaJniBridge.libcFuchsiaCfgetospeed(termios.rawAddress).toCUint()

public actual fun cfmakeraw(termios: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaCfmakeraw(termios.rawAddress)
}

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    FuchsiaJniBridge.libcFuchsiaCfsetispeed(termios.rawAddress, speed.toInt()).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    FuchsiaJniBridge.libcFuchsiaCfsetospeed(termios.rawAddress, speed.toInt()).toCInt()

public actual fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    FuchsiaJniBridge.libcFuchsiaCfsetspeed(termios.rawAddress, speed.toInt()).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaTcgetattr(fd.toInt(), termios.rawAddress).toCInt()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress).toCInt()

public actual fun tcflow(fd: CInt, action: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaTcflow(fd.toInt(), action.toInt()).toCInt()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaTcflush(fd.toInt(), action.toInt()).toCInt()

public actual fun tcgetsid(fd: CInt): PidT =
    FuchsiaJniBridge.libcFuchsiaTcgetsid(fd.toInt())

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaTcsendbreak(fd.toInt(), duration.toInt()).toCInt()

public actual fun mkstemp(template: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaMkstemp(template.rawAddress).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMkdtemp(template.rawAddress))

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaTmpnam(ptr.rawAddress))

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    FuchsiaJniBridge.libcFuchsiaOpenlog(ident.rawAddress, logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    FuchsiaJniBridge.libcFuchsiaCloselog()
}

public actual fun setlogmask(maskpri: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSetlogmask(maskpri.toInt()).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    FuchsiaJniBridge.libcFuchsiaSyslog(priority.toInt(), message.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

public actual fun grantpt(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaGrantpt(fd.toInt()).toCInt()

public actual fun posixOpenpt(flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPosixOpenpt(flags.toInt()).toCInt()

public actual fun ptsname(fd: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaPtsname(fd.toInt()))

public actual fun unlockpt(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaUnlockpt(fd.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFdatasync(fd.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaClockGetres(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaClockSettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaDirfd(dirp.rawAddress).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadGetattrNp(native.toLong(), attr.rawAddress).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMemalign(align.toLong(), size.toLong()))

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSetgroups(ngroups.toLong(), ptr.rawAddress).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPipe2(fds.rawAddress, flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaStatfs(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFstatfs(fd.toInt(), buf.rawAddress).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(FuchsiaJniBridge.libcFuchsiaDuplocale(base.rawAddress))

public actual fun freelocale(loc: LocaleT) {
    FuchsiaJniBridge.libcFuchsiaFreelocale(loc.rawAddress)
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(FuchsiaJniBridge.libcFuchsiaNewlocale(mask.toInt(), locale.rawAddress, base.rawAddress))

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(FuchsiaJniBridge.libcFuchsiaUselocale(loc.rawAddress))

public actual fun fdopendir(fd: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaFdopendir(fd.toInt()))

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    FuchsiaJniBridge.libcFuchsiaMknodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), dev.toLong()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaAccept4(fd.toInt(), addr.rawAddress, len.rawAddress, flg.toInt()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaPtsnameR(fd.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun clearenv(): CInt =
    FuchsiaJniBridge.libcFuchsiaClearenv().toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaWaitid(idtype.toInt(), id.toInt(), infop.rawAddress, options.toInt()).toCInt()

public actual fun setreuid(ruid: UidT, euid: UidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetreuid(ruid.toInt(), euid.toInt()).toCInt()

public actual fun setregid(rgid: GidT, egid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetregid(rgid.toInt(), egid.toInt()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetresuid(ruid.rawAddress, euid.rawAddress, suid.rawAddress).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetresgid(rgid.rawAddress, egid.rawAddress, sgid.rawAddress).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaAcct(filename.rawAddress).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaBrk(addr.rawAddress).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaExecvpe(file.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFexecve(fd.toInt(), argv.rawAddress, envp.rawAddress).toCInt()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaLutimes(file.rawAddress, times.rawAddress).toCInt()

public actual fun setpwent() {
    FuchsiaJniBridge.libcFuchsiaSetpwent()
}

public actual fun endpwent() {
    FuchsiaJniBridge.libcFuchsiaEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetpwent())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaShmat(shmid.toInt(), shmaddr.rawAddress, shmflg.toInt()))

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaShmdt(shmaddr.rawAddress).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    FuchsiaJniBridge.libcFuchsiaFtok(pathname.rawAddress, projId.toInt()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSemget(key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaSemop(semid.toInt(), sops.rawAddress, nsops.toLong()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMsgget(key.toInt(), msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaMsgrcv(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMsgsnd(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgflg.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaErrnoLocation())

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    FuchsiaJniBridge.libcFuchsiaFallocate(fd.toInt(), mode.toInt(), offset, len).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    FuchsiaJniBridge.libcFuchsiaPosixFallocate(fd.toInt(), offset, len).toCInt()

public actual fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaReadahead(fd.toInt(), offset, count.toLong()).toIsize()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSignalfd(fd.toInt(), mask.rawAddress, flags.toInt()).toCInt()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaTimerfdGettime(fd.toInt(), currValue.rawAddress).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaPwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    FuchsiaJniBridge.libcFuchsiaPreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaQuotactl(cmd.toInt(), special.rawAddress, id.toInt(), data.rawAddress).toCInt()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigwaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaNlLanginfoL(item.toInt(), locale.rawAddress))

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaGetnameinfo(sa.rawAddress, salen.toInt(), host.rawAddress, hostlen.toInt(), serv.rawAddress, servlen.toInt(), flags.toInt()).toCInt()

public actual fun reboot(howTo: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaReboot(howTo.toInt()).toCInt()

public actual fun setfsgid(gid: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetfsgid(gid.toInt()).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetfsuid(uid.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    FuchsiaJniBridge.libcFuchsiaMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaIfNameindex())

public actual fun ifFreenameindex(ptr: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaIfFreenameindex(ptr.rawAddress)
}

public actual fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    FuchsiaJniBridge.libcFuchsiaSyncFileRange(fd.toInt(), offset, nbytes, flags.toInt()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetifaddrs(ifap.rawAddress).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaFreeifaddrs(ifa.rawAddress)
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGlob(pattern.rawAddress, flags.toInt(), (errfunc?.rawAddress ?: 0L), pglob.rawAddress).toCInt()

public actual fun globfree(pglob: MutPtr) {
    FuchsiaJniBridge.libcFuchsiaGlobfree(pglob.rawAddress)
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPosixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaShmUnlink(name.rawAddress).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    FuchsiaJniBridge.libcFuchsiaSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    FuchsiaJniBridge.libcFuchsiaTelldir(dirp.rawAddress).toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    FuchsiaJniBridge.libcFuchsiaRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaMkstemps(template.rawAddress, suffixlen.toInt()).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaFutimes(fd.toInt(), times.rawAddress).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaNlLanginfo(item.toInt()))

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    FuchsiaJniBridge.libcFuchsiaBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaSendmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    FuchsiaJniBridge.libcFuchsiaRecvmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaGetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaSetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun vhangup(): CInt =
    FuchsiaJniBridge.libcFuchsiaVhangup().toCInt()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSendmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaRecvmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt(), timeout.rawAddress).toCInt()

public actual fun sync() {
    FuchsiaJniBridge.libcFuchsiaSync()
}

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    FuchsiaJniBridge.libcFuchsiaSyscall(num.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedGetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedSetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaUmount(target.rawAddress).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    FuchsiaJniBridge.libcFuchsiaTee(fdIn.toInt(), fdOut.toInt(), len.toLong(), flags.toInt()).toIsize()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSettimeofday(tv.rawAddress, tz.rawAddress).toCInt()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    FuchsiaJniBridge.libcFuchsiaSplice(fdIn.toInt(), offIn.rawAddress, fdOut.toInt(), offOut.rawAddress, len.toLong(), flags.toInt()).toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaEventfd(initval.toInt(), flags.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedRrGetInterval(pid, tp.rawAddress).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemTimedwait(sem.rawAddress, abstime.rawAddress).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemGetvalue(sem.rawAddress, sval.rawAddress).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedSetparam(pid, param.rawAddress).toCInt()

public actual fun swapoff(puath: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSwapoff(puath.rawAddress).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    FuchsiaJniBridge.libcFuchsiaVmsplice(fd.toInt(), iov.rawAddress, nrSegs.toLong(), flags.toInt()).toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaMount(src.rawAddress, target.rawAddress, fstype.rawAddress, flags.toLong(), data.rawAddress).toCInt()

public actual fun personality(persona: CUlong): CInt =
    FuchsiaJniBridge.libcFuchsiaPersonality(persona.toLong()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedGetparam(pid, param.rawAddress).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPpoll(fds.rawAddress, nfds.toLong(), timeout.rawAddress, sigmask.rawAddress).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    FuchsiaJniBridge.libcFuchsiaClone(cb.rawAddress, childStack.rawAddress, flags.toInt(), arg.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedGetscheduler(pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress, rmtp.rawAddress).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAttrSetguardsize(attr.rawAddress, guardsize.toLong()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    FuchsiaJniBridge.libcFuchsiaSethostname(name.rawAddress, len.toLong()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaUmount2(target.rawAddress, flags.toInt()).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaSwapon(path.rawAddress, swapflags.toInt()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSchedSetscheduler(pid, policy.toInt(), param.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigsuspend(mask.rawAddress).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigaltstack(ss.rawAddress, oss.rawAddress).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemClose(sem.rawAddress).toCInt()

public actual fun getdtablesize(): CInt =
    FuchsiaJniBridge.libcFuchsiaGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    FuchsiaJniBridge.libcFuchsiaInitgroups(user.rawAddress, group.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetgrnam(name.rawAddress))

public actual fun pthreadCancel(thread: PthreadT): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCancel(thread.toLong()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadKill(thread.toLong(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSemUnlink(name.rawAddress).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetgrgid(gid.toInt()))

public actual fun setgrent() {
    FuchsiaJniBridge.libcFuchsiaSetgrent()
}

public actual fun endgrent() {
    FuchsiaJniBridge.libcFuchsiaEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaGetgrent())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaGetgrouplist(user.rawAddress, group.toInt(), groups.rawAddress, ngroups.rawAddress).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(FuchsiaJniBridge.libcFuchsiaPopen(command.rawAddress, mode.rawAddress))

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    FuchsiaJniBridge.libcFuchsiaFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    FuchsiaJniBridge.libcFuchsiaDlIteratePhdr((callback?.rawAddress ?: 0L), data.rawAddress).toCInt()
