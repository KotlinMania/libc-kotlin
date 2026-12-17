@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixHaikuJniBridge {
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
                UnixHaikuJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixHaikuGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixHaikuSetpriority(which: Int, who: Int, priority: Int): Int

    @JvmStatic
    external fun libcUnixHaikuEndusershell()

    @JvmStatic
    external fun libcUnixHaikuGetpass(prompt: Long): Long

    @JvmStatic
    external fun libcUnixHaikuGetusershell(): Long

    @JvmStatic
    external fun libcUnixHaikuIssetugid(): Int

    @JvmStatic
    external fun libcUnixHaikuSetusershell()

    @JvmStatic
    external fun libcUnixHaikuUtimensat(fd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixHaikuFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixHaikuStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixHaikuErrnop(): Long

    @JvmStatic
    external fun libcUnixHaikuAbs(i: Int): Int

    @JvmStatic
    external fun libcUnixHaikuLabs(i: Long): Long

    @JvmStatic
    external fun libcUnixHaikuRand(): Int

    @JvmStatic
    external fun libcUnixHaikuSrand(seed: Int)

    @JvmStatic
    external fun libcUnixHaikuGetifaddrs(ifap: Long): Int

    @JvmStatic
    external fun libcUnixHaikuFreeifaddrs(ifa: Long)

    @JvmStatic
    external fun libcUnixHaikuPpoll(fds: Long, numfds: Long, timeout: Long, sigMask: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetspent(): Long

    @JvmStatic
    external fun libcUnixHaikuGetspentR(pwd: Long, buf: Long, bufferSize: Long, res: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSetspent()

    @JvmStatic
    external fun libcUnixHaikuEndspent()

    @JvmStatic
    external fun libcUnixHaikuGetspnam(name: Long): Long

    @JvmStatic
    external fun libcUnixHaikuGetspnamR(name: Long, spwd: Long, buffer: Long, bufferSize: Long, res: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSgetspent(line: Long): Long

    @JvmStatic
    external fun libcUnixHaikuSgetspentR(line: Long, spwd: Long, buffer: Long, bufferSize: Long, res: Long): Int

    @JvmStatic
    external fun libcUnixHaikuFgetspent(file: Long): Long

    @JvmStatic
    external fun libcUnixHaikuFgetspentR(file: Long, spwd: Long, buffer: Long, bufferSize: Long, res: Long): Int

    @JvmStatic
    external fun libcUnixHaikuMkfifoat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixHaikuMknodat(dirfd: Int, pathname: Long, mode: Int, dev: Int): Int

    @JvmStatic
    external fun libcUnixHaikuSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixHaikuClockGetres(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixHaikuClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixHaikuClockSettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixHaikuClockGetcpuclockid(pid: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadCreate(thread: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadAttrSetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcUnixHaikuValloc(numBytes: Long): Long

    @JvmStatic
    external fun libcUnixHaikuMallocUsableSize(ptr: Long): Long

    @JvmStatic
    external fun libcUnixHaikuMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixHaikuSetgroups(ngroups: Int, ptr: Long): Int

    @JvmStatic
    external fun libcUnixHaikuInitgroups(name: Long, basegid: Int): Int

    @JvmStatic
    external fun libcUnixHaikuIoctl(fd: Int, request: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixHaikuMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixHaikuDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetnameinfo(sa: Long, salen: Int, host: Long, hostlen: Int, serv: Long, servlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSigqueue(thread: Long, sig: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSpinUnlock(lock: Long): Int

    @JvmStatic
    external fun libcUnixHaikuWaitid(idtype: Int, id: Int, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcUnixHaikuGlob(pattern: Long, flags: Int, errfunc: Long, pglob: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGlobfree(pglob: Long)

    @JvmStatic
    external fun libcUnixHaikuGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPosixFadvise(fd: Int, offset: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixHaikuShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixHaikuShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcUnixHaikuTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcUnixHaikuMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixHaikuMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNlLanginfo(item: Int): Long

    @JvmStatic
    external fun libcUnixHaikuBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixHaikuAccept4(socket: Int, address: Long, addressLength: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuWritev(fd: Int, iov: Long, count: Int): Long

    @JvmStatic
    external fun libcUnixHaikuReadv(fd: Int, iov: Long, count: Int): Long

    @JvmStatic
    external fun libcUnixHaikuSendmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixHaikuRecvmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixHaikuExecvpe(file: Long, argv: Long, environment: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetgrouplist(user: Long, basegroup: Int, grouplist: Long, groupcount: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSigaltstack(ss: Long, oss: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSemClose(sem: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetdtablesize(): Int

    @JvmStatic
    external fun libcUnixHaikuGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixHaikuGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcUnixHaikuPthreadKill(thread: Long, sig: Int): Int

    @JvmStatic
    external fun libcUnixHaikuSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetpwent(): Long

    @JvmStatic
    external fun libcUnixHaikuSetpwent()

    @JvmStatic
    external fun libcUnixHaikuEndpwent()

    @JvmStatic
    external fun libcUnixHaikuEndgrent()

    @JvmStatic
    external fun libcUnixHaikuGetgrent(): Long

    @JvmStatic
    external fun libcUnixHaikuSetgrent()

    @JvmStatic
    external fun libcUnixHaikuSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcUnixHaikuPopen(command: Long, mode: Long): Long

    @JvmStatic
    external fun libcUnixHaikuSethostname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixHaikuUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetutxent(): Long

    @JvmStatic
    external fun libcUnixHaikuGetutxid(ut: Long): Long

    @JvmStatic
    external fun libcUnixHaikuGetutxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixHaikuPututxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixHaikuSetutxent()

    @JvmStatic
    external fun libcUnixHaikuEndutxent()

    @JvmStatic
    external fun libcUnixHaikuFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuSigtimedwait(set: Long, info: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSigwaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetitimer(which: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSetitimer(which: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixHaikuRegcomp(preg: Long, pattern: Long, cflags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuRegexec(preg: Long, input: Long, nmatch: Long, pmatch: Long, eflags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuRegerror(errcode: Int, preg: Long, errbuf: Long, errbufSize: Long): Long

    @JvmStatic
    external fun libcUnixHaikuRegfree(preg: Long)

    @JvmStatic
    external fun libcUnixHaikuMsgctl(msqid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixHaikuMsgget(key: Int, msgflg: Int): Int

    @JvmStatic
    external fun libcUnixHaikuMsgrcv(msqid: Int, msgp: Long, msgsz: Long, msgtype: Long, msgflg: Int): Long

    @JvmStatic
    external fun libcUnixHaikuMsgsnd(msqid: Int, msgp: Long, msgsz: Long, msgflg: Int): Int

    @JvmStatic
    external fun libcUnixHaikuSemget(key: Int, nsems: Int, semflg: Int): Int

    @JvmStatic
    external fun libcUnixHaikuSemctl(semid: Int, semnum: Int, cmd: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSemop(semid: Int, sops: Long, nsops: Long): Int

    @JvmStatic
    external fun libcUnixHaikuFtok(pathname: Long, projId: Int): Int

    @JvmStatic
    external fun libcUnixHaikuMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcUnixHaikuLsearch(key: Long, base: Long, nelp: Long, width: Long, compar: Long): Long

    @JvmStatic
    external fun libcUnixHaikuLfind(key: Long, base: Long, nelp: Long, width: Long, compar: Long): Long

    @JvmStatic
    external fun libcUnixHaikuHcreate(nelt: Long): Int

    @JvmStatic
    external fun libcUnixHaikuHdestroy()

    @JvmStatic
    external fun libcUnixHaikuHsearch(entry: Long, action: Int): Long

    @JvmStatic
    external fun libcUnixHaikuDrand48(): Double

    @JvmStatic
    external fun libcUnixHaikuErand48(xseed: Long): Double

    @JvmStatic
    external fun libcUnixHaikuLrand48(): Long

    @JvmStatic
    external fun libcUnixHaikuNrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixHaikuMrand48(): Long

    @JvmStatic
    external fun libcUnixHaikuJrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixHaikuSrand48(seed: Long)

    @JvmStatic
    external fun libcUnixHaikuSeed48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixHaikuLcong48(p: Long)

    @JvmStatic
    external fun libcUnixHaikuClearenv(): Int

    @JvmStatic
    external fun libcUnixHaikuCtermid(s: Long): Long

    @JvmStatic
    external fun libcUnixHaikuSync()

    @JvmStatic
    external fun libcUnixHaikuGetpagesize(): Int

    @JvmStatic
    external fun libcUnixHaikuBrk(addr: Long): Int

    @JvmStatic
    external fun libcUnixHaikuSbrk(increment: Long): Long

    @JvmStatic
    external fun libcUnixHaikuPosixSpawn(pid: Long, path: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnp(pid: Long, file: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnFileActionsInit(fileActions: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnFileActionsDestroy(fileActions: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnFileActionsAddopen(fileActions: Long, fildes: Int, path: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnFileActionsAddclose(fileActions: Long, fildes: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnFileActionsAdddup2(fileActions: Long, fildes: Int, newfildes: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrGetflags(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrSetflags(attr: Long, flags: Short): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrGetpgroup(attr: Long, pgroup: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrSetpgroup(attr: Long, pgroup: Int): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrGetsigdefault(attr: Long, sigdefault: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrSetsigdefault(attr: Long, sigdefault: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrGetsigmask(attr: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPosixSpawnattrSetsigmask(attr: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetoptLong(argc: Int, argv: Long, optstring: Long, longopts: Long, longindex: Long): Int

    @JvmStatic
    external fun libcUnixHaikuStrcasecmpL(string1: Long, string2: Long, locale: Long): Int

    @JvmStatic
    external fun libcUnixHaikuStrncasecmpL(string1: Long, string2: Long, length: Long, locale: Long): Int

    @JvmStatic
    external fun libcUnixHaikuGetentropy(buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixHaikuMemmem(source: Long, sourceLength: Long, search: Long, searchLength: Long): Long

    @JvmStatic
    external fun libcUnixHaikuPthreadGetattrNp(thread: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadGetnameNp(thread: Long, buffer: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixHaikuPthreadSetnameNp(thread: Long, name: Long): Int
}

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetpriority(which.toInt(), who).toCInt()

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSetpriority(which.toInt(), who, priority.toInt()).toCInt()

public actual fun endusershell() {
    UnixHaikuJniBridge.libcUnixHaikuEndusershell()
}

public actual fun getpass(prompt: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetpass(prompt.rawAddress))

public actual fun getusershell(): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetusershell())

public actual fun issetugid(): CInt =
    UnixHaikuJniBridge.libcUnixHaikuIssetugid().toCInt()

public actual fun setusershell() {
    UnixHaikuJniBridge.libcUnixHaikuSetusershell()
}

public actual fun utimensat(fd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuUtimensat(fd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun errnop(): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuErrnop())

public actual fun abs(i: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    UnixHaikuJniBridge.libcUnixHaikuLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    UnixHaikuJniBridge.libcUnixHaikuRand().toCInt()

public actual fun srand(seed: CUint) {
    UnixHaikuJniBridge.libcUnixHaikuSrand(seed.toInt())
}

public actual fun getifaddrs(ifap: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetifaddrs(ifap.rawAddress).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    UnixHaikuJniBridge.libcUnixHaikuFreeifaddrs(ifa.rawAddress)
}

public actual fun ppoll(fds: MutPtr, numfds: NfdsT, timeout: ConstPtr, sigMask: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPpoll(fds.rawAddress, numfds.toLong(), timeout.rawAddress, sigMask.rawAddress).toCInt()

public actual fun getspent(): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetspent())

public actual fun getspentR(pwd: MutPtr, buf: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetspentR(pwd.rawAddress, buf.rawAddress, bufferSize.toLong(), res.rawAddress).toCInt()

public actual fun setspent() {
    UnixHaikuJniBridge.libcUnixHaikuSetspent()
}

public actual fun endspent() {
    UnixHaikuJniBridge.libcUnixHaikuEndspent()
}

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetspnam(name.rawAddress))

public actual fun getspnamR(name: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetspnamR(name.rawAddress, spwd.rawAddress, buffer.rawAddress, bufferSize.toLong(), res.rawAddress).toCInt()

public actual fun sgetspent(line: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuSgetspent(line.rawAddress))

public actual fun sgetspentR(line: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSgetspentR(line.rawAddress, spwd.rawAddress, buffer.rawAddress, bufferSize.toLong(), res.rawAddress).toCInt()

public actual fun fgetspent(file: MutPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuFgetspent(file.rawAddress))

public actual fun fgetspentR(file: MutPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuFgetspentR(file.rawAddress, spwd.rawAddress, buffer.rawAddress, bufferSize.toLong(), res.rawAddress).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMknodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), dev).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemDestroy(sem.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuClockGetres(clkId, tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuClockGettime(clkId, tp.rawAddress).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuClockSettime(clkId, tp.rawAddress).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuClockGetcpuclockid(pid, clkId.rawAddress).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadCreate(thread.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadAttrSetguardsize(attr.rawAddress, guardsize.toLong()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadCondattrSetclock(attr.rawAddress, clockId).toCInt()

public actual fun valloc(numBytes: SizeT): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuValloc(numBytes.toLong()))

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    UnixHaikuJniBridge.libcUnixHaikuMallocUsableSize(ptr.rawAddress).toUsize()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuMemalign(align.toLong(), size.toLong()))

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSetgroups(ngroups.toInt(), ptr.rawAddress).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuInitgroups(name.rawAddress, basegid.toInt()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    UnixHaikuJniBridge.libcUnixHaikuIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuDirfd(dirp.rawAddress).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetnameinfo(sa.rawAddress, salen.toInt(), host.rawAddress, hostlen.toInt(), serv.rawAddress, servlen.toInt(), flags.toInt()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = UnixHaikuJniBridge.libcUnixHaikuPthreadSigqueue(thread.toLong(), sig.toInt(), valueAddr).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSpinUnlock(lock.rawAddress).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuWaitid(idtype.toInt(), id, infop.rawAddress, options.toInt()).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGlob(pattern.rawAddress, flags.toInt(), (errfunc?.rawAddress ?: 0L), pglob.rawAddress).toCInt()

public actual fun globfree(pglob: MutPtr) {
    UnixHaikuJniBridge.libcUnixHaikuGlobfree(pglob.rawAddress)
}

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixFadvise(fd.toInt(), offset, len, advice.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixFallocate(fd.toInt(), offset, len).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuShmUnlink(name.rawAddress).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    UnixHaikuJniBridge.libcUnixHaikuSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    UnixHaikuJniBridge.libcUnixHaikuTelldir(dirp.rawAddress).toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    UnixHaikuJniBridge.libcUnixHaikuRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuNlLanginfo(item.toInt()))

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun accept4(socket: CInt, address: MutPtr, addressLength: MutPtr, flags: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuAccept4(socket.toInt(), address.rawAddress, addressLength.rawAddress, flags.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    UnixHaikuJniBridge.libcUnixHaikuWritev(fd.toInt(), iov.rawAddress, count.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    UnixHaikuJniBridge.libcUnixHaikuReadv(fd.toInt(), iov.rawAddress, count.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixHaikuJniBridge.libcUnixHaikuSendmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixHaikuJniBridge.libcUnixHaikuRecvmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, environment: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuExecvpe(file.rawAddress, argv.rawAddress, environment.rawAddress).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrouplist(user: ConstPtr, basegroup: GidT, grouplist: MutPtr, groupcount: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetgrouplist(user.rawAddress, basegroup.toInt(), grouplist.rawAddress, groupcount.rawAddress).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSigaltstack(ss.rawAddress, oss.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSigsuspend(mask.rawAddress).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemClose(sem.rawAddress).toCInt()

public actual fun getdtablesize(): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetgrnam(name.rawAddress))

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadKill(thread.toLong(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemUnlink(name.rawAddress).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetpwent())

public actual fun setpwent() {
    UnixHaikuJniBridge.libcUnixHaikuSetpwent()
}

public actual fun endpwent() {
    UnixHaikuJniBridge.libcUnixHaikuEndpwent()
}

public actual fun endgrent() {
    UnixHaikuJniBridge.libcUnixHaikuEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetgrent())

public actual fun setgrent() {
    UnixHaikuJniBridge.libcUnixHaikuSetgrent()
}

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetgrgid(gid.toInt()))

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuPopen(command.rawAddress, mode.rawAddress))

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSethostname(name.rawAddress, len.toLong()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuUname(buf.rawAddress).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetutxent())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetutxid(ut.rawAddress))

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuGetutxline(ut.rawAddress))

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuPututxline(ut.rawAddress))

public actual fun setutxent() {
    UnixHaikuJniBridge.libcUnixHaikuSetutxent()
}

public actual fun endutxent() {
    UnixHaikuJniBridge.libcUnixHaikuEndutxent()
}

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSigwaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetitimer(which.toInt(), currValue.rawAddress).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSetitimer(which.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuRegcomp(preg.rawAddress, pattern.rawAddress, cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuRegexec(preg.rawAddress, input.rawAddress, nmatch.toLong(), pmatch.rawAddress, eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    UnixHaikuJniBridge.libcUnixHaikuRegerror(errcode.toInt(), preg.rawAddress, errbuf.rawAddress, errbufSize.toLong()).toUsize()

public actual fun regfree(preg: MutPtr) {
    UnixHaikuJniBridge.libcUnixHaikuRegfree(preg.rawAddress)
}

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMsgget(key, msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtype: CLong, msgflg: CInt): SsizeT =
    UnixHaikuJniBridge.libcUnixHaikuMsgrcv(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgtype.toLong(), msgflg.toInt()).toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuMsgsnd(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgflg.toInt()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemget(key, nsems.toInt(), semflg.toInt()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuSemop(semid.toInt(), sops.rawAddress, nsops.toLong()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    UnixHaikuJniBridge.libcUnixHaikuFtok(pathname.rawAddress, projId.toInt())

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuLsearch(key.rawAddress, base.rawAddress, nelp.rawAddress, width.toLong(), (compar?.rawAddress ?: 0L)))

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuLfind(key.rawAddress, base.rawAddress, nelp.rawAddress, width.toLong(), (compar?.rawAddress ?: 0L)))

public actual fun hcreate(nelt: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuHcreate(nelt.toLong()).toCInt()

public actual fun hdestroy() {
    UnixHaikuJniBridge.libcUnixHaikuHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(UnixHaikuJniBridge.libcUnixHaikuHsearch(entryAddr, action.toInt()))
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun drand48(): CDouble =
    UnixHaikuJniBridge.libcUnixHaikuDrand48().toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    UnixHaikuJniBridge.libcUnixHaikuErand48(xseed.rawAddress).toCDouble()

public actual fun lrand48(): CLong =
    UnixHaikuJniBridge.libcUnixHaikuLrand48().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    UnixHaikuJniBridge.libcUnixHaikuNrand48(xseed.rawAddress).toCLong()

public actual fun mrand48(): CLong =
    UnixHaikuJniBridge.libcUnixHaikuMrand48().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    UnixHaikuJniBridge.libcUnixHaikuJrand48(xseed.rawAddress).toCLong()

public actual fun srand48(seed: CLong) {
    UnixHaikuJniBridge.libcUnixHaikuSrand48(seed.toLong())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuSeed48(xseed.rawAddress))

public actual fun lcong48(p: MutPtr) {
    UnixHaikuJniBridge.libcUnixHaikuLcong48(p.rawAddress)
}

public actual fun clearenv(): CInt =
    UnixHaikuJniBridge.libcUnixHaikuClearenv().toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuCtermid(s.rawAddress))

public actual fun sync() {
    UnixHaikuJniBridge.libcUnixHaikuSync()
}

public actual fun getpagesize(): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetpagesize().toCInt()

public actual fun brk(addr: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuBrk(addr.rawAddress).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuSbrk(increment.toLong()))

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawn(pid.rawAddress, path.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnp(pid.rawAddress, file.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnFileActionsInit(fileActions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnFileActionsDestroy(fileActions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnFileActionsAddopen(fileActions.rawAddress, fildes.toInt(), path.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnFileActionsAddclose(fileActions.rawAddress, fildes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnFileActionsAdddup2(fileActions.rawAddress, fildes.toInt(), newfildes.toInt()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrInit(attr.rawAddress).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrDestroy(attr.rawAddress).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrGetflags(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrSetflags(attr.rawAddress, flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrGetpgroup(attr.rawAddress, pgroup.rawAddress).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrSetpgroup(attr.rawAddress, pgroup).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrGetsigdefault(attr.rawAddress, sigdefault.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrSetsigdefault(attr.rawAddress, sigdefault.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrGetsigmask(attr.rawAddress, sigmask.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPosixSpawnattrSetsigmask(attr.rawAddress, sigmask.rawAddress).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetoptLong(argc.toInt(), argv.rawAddress, optstring.rawAddress, longopts.rawAddress, longindex.rawAddress).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuStrcasecmpL(string1.rawAddress, string2.rawAddress, locale.rawAddress).toCInt()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuStrncasecmpL(string1.rawAddress, string2.rawAddress, length.toLong(), locale.rawAddress).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuGetentropy(buf.rawAddress, buflen.toLong()).toCInt()

public actual fun memmem(source: ConstPtr, sourceLength: SizeT, search: ConstPtr, searchLength: SizeT): MutPtr =
    MutPtr(UnixHaikuJniBridge.libcUnixHaikuMemmem(source.rawAddress, sourceLength.toLong(), search.rawAddress, searchLength.toLong()))

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadGetattrNp(thread.toLong(), attr.rawAddress).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadGetnameNp(thread.toLong(), buffer.rawAddress, length.toLong()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    UnixHaikuJniBridge.libcUnixHaikuPthreadSetnameNp(thread.toLong(), name.rawAddress).toCInt()
