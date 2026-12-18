@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.ClockidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MqdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.DevT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixBsdFreebsdlikeJniBridge {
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
                UnixBsdFreebsdlikeJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixBsdFreebsdlikeSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDaemon(nochdir: Int, noclose: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeAccept4(s: Int, addr: Long, addrlen: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeChflags(path: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeChflagsat(fd: Int, path: Long, flags: Long, atflag: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeClockNanosleep(clkId: Int, flags: Int, rqtp: Long, rmtp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeClockGetres(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeClockSettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeClockGetcpuclockid(pid: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadGetcpuclockid(thread: Long, clkId: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDuplocale(base: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeEndutxent()

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFchflags(fd: Int, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFexecve(fd: Int, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetdomainname(name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetgrentR(grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetpwentR(pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetgrouplist(name: Long, basegid: Int, groups: Long, ngroups: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetnameinfo(sa: Long, salen: Int, host: Long, hostlen: Long, serv: Long, servlen: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetresgid(rgid: Long, egid: Long, sgid: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetresuid(ruid: Long, euid: Long, suid: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetutxent(): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetutxid(ut: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetutxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeInitgroups(name: Long, basegid: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKevent(kq: Int, changelist: Long, nchanges: Int, eventlist: Long, nevents: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeLchflags(path: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeLutimes(file: Long, times: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMkfifoat(dirfd: Int, pathname: Long, mode: Short): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMknodat(dirfd: Int, pathname: Long, mode: Short, dev: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMallocUsableSize(ptr: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMincore(addr: Long, len: Long, vec: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeNewlocale(mask: Int, locale: Long, base: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeNlLanginfoL(item: Int, locale: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePipe2(fds: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePpoll(fds: Long, nfds: Int, timeout: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadAttrGetNp(tid: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadAttrSetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadCondattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadCondattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadMainNp(): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadMutexattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadMutexattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(attr: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(attr: Long, value: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(attr: Long, shared: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(attr: Long, shared: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierInit(barrier: Long, attr: Long, count: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierDestroy(barrier: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadBarrierWait(barrier: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadGetNameNp(tid: Long, name: Long, len: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadSetNameNp(tid: Long, name: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadGetnameNp(thread: Long, buffer: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadSetnameNp(thread: Long, name: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadSetschedparam(native: Long, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePthreadGetschedparam(native: Long, policy: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePtrace(request: Int, pid: Int, addr: Long, data: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeUtrace(addr: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePututxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeQuerylocale(mask: Int, loc: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeRtprio(function: Int, pid: Int, rtp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSchedRrGetInterval(pid: Int, t: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSchedGetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSchedSetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSchedGetscheduler(pid: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSchedSetscheduler(pid: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSemGetvalue(sem: Long, sval: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSemTimedwait(sem: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSendfile(fd: Int, s: Int, offset: Long, nbytes: Long, hdtr: Long, sbytes: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSetdomainname(name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSethostname(name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSetpriority(which: Int, who: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSetresgid(rgid: Int, egid: Int, sgid: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSetresuid(ruid: Int, euid: Int, suid: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSettimeofday(tv: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSetutxent()

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeShmOpen(name: Long, oflag: Int, mode: Short): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSigtimedwait(set: Long, info: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSigwaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSysctl(name: Long, namelen: Int, oldp: Long, oldlenp: Long, newp: Long, newlen: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSysctlbyname(name: Long, oldp: Long, oldlenp: Long, newp: Long, newlen: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSysctlnametomib(name: Long, mibp: Long, sizep: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeUselocale(loc: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeNtpAdjtime(buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeNtpGettime(buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDlIteratePhdr(callback: Long, data: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeIconvOpen(tocode: Long, fromcode: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeIconv(cd: Long, inbuf: Long, inbytesleft: Long, outbuf: Long, outbytesleft: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeIconvClose(cd: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeExplicitBzero(s: Long, len: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMemsetS(s: Long, smax: Long, c: Int, n: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGethostid(): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeSethostid(hostid: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeEui64Aton(a: Long, e: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeEui64Ntoa(id: Long, a: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeEui64Ntohost(hostname: Long, len: Long, id: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeEui64Hostton(hostname: Long, id: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeEaccess(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKenv(action: Int, name: Long, value: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeReboot(howto: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeExect(path: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeExecvP(file: Long, searchPath: Long, argv: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawn(pid: Long, path: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnp(pid: Long, file: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrGetflags(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrSetflags(attr: Long, flags: Short): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnFileActionsInit(actions: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(actions: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(actions: Long, fd: Int, path: Long, oflag: Int, mode: Short): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(actions: Long, fd: Int, newfd: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqClose(mqd: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqGetattr(mqd: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqNotify(mqd: Long, notification: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqReceive(mqd: Long, msgPtr: Long, msgLen: Long, msgPrio: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqSend(mqd: Long, msgPtr: Long, msgLen: Long, msgPrio: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqSetattr(mqd: Long, newattr: Long, oldattr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqTimedreceive(mqd: Long, msgPtr: Long, msgLen: Long, msgPrio: Long, absTimeout: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqTimedsend(mqd: Long, msgPtr: Long, msgLen: Long, msgPrio: Int, absTimeout: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeMqUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetrandom(buf: Long, buflen: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeGetentropy(buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeForkpty(amaster: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeLoginTty(fd: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFparseln(stream: Long, len: Long, lineno: Long, delim: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeBacktrace(addrlist: Long, len: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeBacktraceSymbols(addrlist: Long, len: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeBacktraceSymbolsFd(addrlist: Long, len: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmOpen(execfile: Long, corefile: Long, swapfile: Long, flags: Int, errstr: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmClose(kd: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmGetprocs(kd: Long, op: Int, arg: Int, cnt: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmGetloadavg(kd: Long, loadavg: Long, nelem: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmOpenfiles(execfile: Long, corefile: Long, swapfile: Long, flags: Int, errbuf: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmRead(kd: Long, addr: Long, buf: Long, nbytes: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeKvmWrite(kd: Long, addr: Long, buf: Long, nbytes: Long): Long
}

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSemDestroy(sem.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeAccept4(s.toInt(), addr.rawAddress, addrlen.rawAddress, flags.toInt()).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeChflags(path.rawAddress, flags.toLong()).toCInt()

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUlong, atflag: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeChflagsat(fd.toInt(), path.rawAddress, flags.toLong(), atflag.toInt()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress, rmtp.rawAddress).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeClockGetres(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeClockSettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeClockGetcpuclockid(pid, clkId.rawAddress).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadGetcpuclockid(thread.toLong(), clkId.rawAddress).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeDirfd(dirp.rawAddress).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeDuplocale(base.rawAddress))

public actual fun endutxent() {
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeEndutxent()
}

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeFchflags(fd.toInt(), flags.toLong()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeFexecve(fd.toInt(), argv.rawAddress, envp.rawAddress).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetdomainname(name.rawAddress, len.toInt()).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetgrentR(grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetpwentR(pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetgrouplist(name.rawAddress, basegid.toInt(), groups.rawAddress, ngroups.rawAddress).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetnameinfo(sa.rawAddress, salen.toInt(), host.rawAddress, hostlen.toLong(), serv.rawAddress, servlen.toLong(), flags.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetresgid(rgid.rawAddress, egid.rawAddress, sgid.rawAddress).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetresuid(ruid.rawAddress, euid.rawAddress, suid.rawAddress).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetutxent())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetutxid(ut.rawAddress))

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetutxline(ut.rawAddress))

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeInitgroups(name.rawAddress, basegid.toInt()).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKevent(kq.toInt(), changelist.rawAddress, nchanges.toInt(), eventlist.rawAddress, nevents.toInt(), timeout.rawAddress).toCInt()

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeLchflags(path.rawAddress, flags.toLong()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeLutimes(file.rawAddress, times.rawAddress).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toShort()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMknodat(dirfd.toInt(), pathname.rawAddress, mode.toShort(), dev.toInt()).toCInt()

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMallocUsableSize(ptr.rawAddress).toUsize()

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMincore(addr.rawAddress, len.toLong(), vec.rawAddress).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeNewlocale(mask.toInt(), locale.rawAddress, base.rawAddress))

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeNlLanginfoL(item.toInt(), locale.rawAddress))

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePipe2(fds.rawAddress, flags.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixFallocate(fd.toInt(), offset, len).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePpoll(fds.rawAddress, nfds.toInt(), timeout.rawAddress, sigmask.rawAddress).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun pthreadAttrGetNp(tid: PthreadT, attr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadAttrGetNp(tid.toLong(), attr.rawAddress).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadAttrSetguardsize(attr.rawAddress, guardsize.toLong()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadCondattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadCondattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadMainNp(): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadMainNp().toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadMutexattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadMutexattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(attr.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(attr.rawAddress, value.toInt()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierattrInit(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(attr.rawAddress, shared.rawAddress).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(attr.rawAddress, shared.toInt()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierInit(barrier.rawAddress, attr.rawAddress, count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierDestroy(barrier.rawAddress).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadBarrierWait(barrier.rawAddress).toCInt()

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadGetNameNp(tid.toLong(), name.rawAddress, len.toLong())
}

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadSetNameNp(tid.toLong(), name.rawAddress)
}

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadGetnameNp(thread.toLong(), buffer.rawAddress, length.toLong()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadSetnameNp(thread.toLong(), name.rawAddress).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePthreadGetschedparam(native.toLong(), policy.rawAddress, param.rawAddress).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePtrace(request.toInt(), pid, addr.rawAddress, data.toInt()).toCInt()

public actual fun utrace(addr: ConstPtr, len: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeUtrace(addr.rawAddress, len.toLong()).toCInt()

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePututxline(ut.rawAddress))

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeQuerylocale(mask.toInt(), loc.rawAddress))

public actual fun rtprio(function: CInt, pid: PidT, rtp: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeRtprio(function.toInt(), pid, rtp.rawAddress).toCInt()

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSchedRrGetInterval(pid, t.rawAddress).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSchedGetparam(pid, param.rawAddress).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSchedSetparam(pid, param.rawAddress).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSchedGetscheduler(pid).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSchedSetscheduler(pid, policy.toInt(), param.rawAddress).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSemGetvalue(sem.rawAddress, sval.rawAddress).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSemTimedwait(sem.rawAddress, abstime.rawAddress).toCInt()

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, nbytes: SizeT, hdtr: MutPtr, sbytes: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSendfile(fd.toInt(), s.toInt(), offset, nbytes.toLong(), hdtr.rawAddress, sbytes.rawAddress, flags.toInt()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSetdomainname(name.rawAddress, len.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSethostname(name.rawAddress, len.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSettimeofday(tv.rawAddress, tz.rawAddress).toCInt()

public actual fun setutxent() {
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSetutxent()
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeShmOpen(name.rawAddress, oflag.toInt(), mode.toShort()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSigwaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSysctl(name.rawAddress, namelen.toInt(), oldp.rawAddress, oldlenp.rawAddress, newp.rawAddress, newlen.toLong()).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSysctlbyname(name.rawAddress, oldp.rawAddress, oldlenp.rawAddress, newp.rawAddress, newlen.toLong()).toCInt()

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSysctlnametomib(name.rawAddress, mibp.rawAddress, sizep.rawAddress).toCInt()

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeUselocale(loc.rawAddress))

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeNtpAdjtime(buf.rawAddress).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeNtpGettime(buf.rawAddress).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeDlIteratePhdr((callback?.rawAddress ?: 0L), data.rawAddress).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeIconvOpen(tocode.rawAddress, fromcode.rawAddress))

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeIconv(cd.rawAddress, inbuf.rawAddress, inbytesleft.rawAddress, outbuf.rawAddress, outbytesleft.rawAddress).toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeIconvClose(cd.rawAddress).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeExplicitBzero(s.rawAddress, len.toLong())
}

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMemsetS(s.rawAddress, smax.toLong(), c.toInt(), n.toLong()).toCInt()

public actual fun gethostid(): CLong =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGethostid().toCLong()

public actual fun sethostid(hostid: CLong) {
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeSethostid(hostid.toLong())
}

public actual fun eui64Aton(a: ConstPtr, e: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeEui64Aton(a.rawAddress, e.rawAddress).toCInt()

public actual fun eui64Ntoa(id: ConstPtr, a: MutPtr, len: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeEui64Ntoa(id.rawAddress, a.rawAddress, len.toLong()).toCInt()

public actual fun eui64Ntohost(hostname: MutPtr, len: SizeT, id: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeEui64Ntohost(hostname.rawAddress, len.toLong(), id.rawAddress).toCInt()

public actual fun eui64Hostton(hostname: ConstPtr, id: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeEui64Hostton(hostname.rawAddress, id.rawAddress).toCInt()

public actual fun eaccess(path: ConstPtr, mode: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeEaccess(path.rawAddress, mode.toInt()).toCInt()

public actual fun kenv(action: CInt, name: ConstPtr, value: MutPtr, len: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKenv(action.toInt(), name.rawAddress, value.rawAddress, len.toInt()).toCInt()

public actual fun reboot(howto: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeReboot(howto.toInt()).toCInt()

public actual fun exect(path: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeExect(path.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeExecvP(file.rawAddress, searchPath.rawAddress, argv.rawAddress).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawn(pid.rawAddress, path.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnp(pid.rawAddress, file.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrInit(attr.rawAddress).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrDestroy(attr.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrGetflags(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrSetflags(attr.rawAddress, flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(attr.rawAddress, flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress, flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnFileActionsInit(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(actions.rawAddress, fd.toInt(), path.rawAddress, oflag.toInt(), mode.toShort()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress, fd.toInt(), newfd.toInt()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqClose(mqd.rawAddress).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqGetattr(mqd.rawAddress, attr.rawAddress).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqNotify(mqd.rawAddress, notification.rawAddress).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqReceive(mqd.rawAddress, msgPtr.rawAddress, msgLen.toLong(), msgPrio.rawAddress).toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqSend(mqd.rawAddress, msgPtr.rawAddress, msgLen.toLong(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqSetattr(mqd.rawAddress, newattr.rawAddress, oldattr.rawAddress).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqTimedreceive(mqd.rawAddress, msgPtr.rawAddress, msgLen.toLong(), msgPrio.rawAddress, absTimeout.rawAddress).toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqTimedsend(mqd.rawAddress, msgPtr.rawAddress, msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeMqUnlink(name.rawAddress).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetrandom(buf.rawAddress, buflen.toLong(), flags.toInt()).toIsize()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeGetentropy(buf.rawAddress, buflen.toLong()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeForkpty(amaster.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress)

public actual fun loginTty(fd: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeLoginTty(fd.toInt()).toCInt()

public actual fun fparseln(stream: MutPtr, len: MutPtr, lineno: MutPtr, delim: ConstPtr, flags: CInt): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeFparseln(stream.rawAddress, len.rawAddress, lineno.rawAddress, delim.rawAddress, flags.toInt()))

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeBacktrace(addrlist.rawAddress, len.toLong()).toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeBacktraceSymbols(addrlist.rawAddress, len.toLong()))

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeBacktraceSymbolsFd(addrlist.rawAddress, len.toLong(), fd.toInt()).toCInt()

public actual fun kvmOpen(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errstr: ConstPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmOpen(execfile.rawAddress, corefile.rawAddress, swapfile.rawAddress, flags.toInt(), errstr.rawAddress))

public actual fun kvmClose(kd: MutPtr): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmClose(kd.rawAddress).toCInt()

public actual fun kvmGetprocs(kd: MutPtr, op: CInt, arg: CInt, cnt: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmGetprocs(kd.rawAddress, op.toInt(), arg.toInt(), cnt.rawAddress))

public actual fun kvmGetloadavg(kd: MutPtr, loadavg: MutPtr, nelem: CInt): CInt =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmGetloadavg(kd.rawAddress, loadavg.rawAddress, nelem.toInt()).toCInt()

public actual fun kvmOpenfiles(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errbuf: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmOpenfiles(execfile.rawAddress, corefile.rawAddress, swapfile.rawAddress, flags.toInt(), errbuf.rawAddress))

public actual fun kvmRead(kd: MutPtr, addr: CUlong, buf: MutPtr, nbytes: SizeT): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmRead(kd.rawAddress, addr.toLong(), buf.rawAddress, nbytes.toLong()).toIsize()

public actual fun kvmWrite(kd: MutPtr, addr: CUlong, buf: ConstPtr, nbytes: SizeT): SsizeT =
    UnixBsdFreebsdlikeJniBridge.libcUnixBsdFreebsdlikeKvmWrite(kd.rawAddress, addr.toLong(), buf.rawAddress, nbytes.toLong()).toIsize()
