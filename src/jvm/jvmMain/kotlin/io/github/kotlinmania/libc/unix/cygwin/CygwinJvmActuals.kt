@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.cygwin

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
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
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixCygwinJniBridge {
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
                UnixCygwinJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixCygwinSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSigwaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSigaltstack(ss: Long, oss: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadKill(thread: Long, sig: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSigtimedwait(set: Long, info: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixCygwinStrftime(s: Long, max: Long, format: Long, tm: Long): Long

    @JvmStatic
    external fun libcUnixCygwinAsctimeR(tm: Long, buf: Long): Long

    @JvmStatic
    external fun libcUnixCygwinCtimeR(timep: Long, buf: Long): Long

    @JvmStatic
    external fun libcUnixCygwinStrptime(s: Long, format: Long, tm: Long): Long

    @JvmStatic
    external fun libcUnixCygwinClockSettime(clkId: Long, tp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinClockGettime(clkId: Long, tp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinClockGetres(clkId: Long, tp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimerCreate(clockid: Long, sevp: Long, timerid: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimerDelete(timerid: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimerSettime(timerid: Long, flags: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimerGettime(timerid: Long, currValue: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimerGetoverrun(timerid: Long): Int

    @JvmStatic
    external fun libcUnixCygwinClockNanosleep(clkId: Long, flags: Int, rqtp: Long, rmtp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinClockGetcpuclockid(pid: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFutimes(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixCygwinLutimes(file: Long, times: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSettimeofday(tv: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetitimer(which: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSetitimer(which: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFutimesat(fd: Int, path: Long, times: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSetpriority(which: Int, who: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixCygwinGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetpwent(): Long

    @JvmStatic
    external fun libcUnixCygwinSetpwent()

    @JvmStatic
    external fun libcUnixCygwinEndpwent()

    @JvmStatic
    external fun libcUnixCygwinIfNameindex(): Long

    @JvmStatic
    external fun libcUnixCygwinIfFreenameindex(ptr: Long)

    @JvmStatic
    external fun libcUnixCygwinReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixCygwinWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixCygwinMkfifoat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixCygwinMknodat(dirfd: Int, pathname: Long, mode: Int, dev: Int): Int

    @JvmStatic
    external fun libcUnixCygwinUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixCygwinFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixCygwinDlfork(value: Int)

    @JvmStatic
    external fun libcUnixCygwinAccept4(s: Int, addr: Long, addrlen: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixCygwinRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcUnixCygwinRecvmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixCygwinSendmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixCygwinGetnameinfo(sa: Long, salen: Int, host: Long, hostlen: Int, serv: Long, sevlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPpoll(fds: Long, nfds: Int, timeout: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixCygwinNewlocale(mask: Int, locale: Long, base: Long): Long

    @JvmStatic
    external fun libcUnixCygwinFreelocale(loc: Long)

    @JvmStatic
    external fun libcUnixCygwinDuplocale(base: Long): Long

    @JvmStatic
    external fun libcUnixCygwinUselocale(loc: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSemClose(sem: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSemTimedwait(sem: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSemGetvalue(sem: Long, sval: Long): Int

    @JvmStatic
    external fun libcUnixCygwinClearenv(): Int

    @JvmStatic
    external fun libcUnixCygwinPtsnameR(fd: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetpt(): Int

    @JvmStatic
    external fun libcUnixCygwinMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixCygwinGetloadavg(loadavg: Long, nelem: Int): Int

    @JvmStatic
    external fun libcUnixCygwinAbs(i: Int): Int

    @JvmStatic
    external fun libcUnixCygwinArc4random(): Int

    @JvmStatic
    external fun libcUnixCygwinArc4randomUniform(l: Int): Int

    @JvmStatic
    external fun libcUnixCygwinArc4randomBuf(buf: Long, size: Long)

    @JvmStatic
    external fun libcUnixCygwinLabs(i: Long): Long

    @JvmStatic
    external fun libcUnixCygwinMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinMkstemps(template: Long, suffixlen: Int): Int

    @JvmStatic
    external fun libcUnixCygwinRand(): Int

    @JvmStatic
    external fun libcUnixCygwinReallocarray(ptr: Long, nmemb: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixCygwinReallocf(ptr: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSrand(seed: Int)

    @JvmStatic
    external fun libcUnixCygwinDrand48(): Double

    @JvmStatic
    external fun libcUnixCygwinErand48(xseed: Long): Double

    @JvmStatic
    external fun libcUnixCygwinJrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixCygwinLcong48(p: Long)

    @JvmStatic
    external fun libcUnixCygwinLrand48(): Long

    @JvmStatic
    external fun libcUnixCygwinMrand48(): Long

    @JvmStatic
    external fun libcUnixCygwinNrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSeed48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSrand48(seed: Long)

    @JvmStatic
    external fun libcUnixCygwinQsortR(base: Long, num: Long, size: Long, compar: Long, arg: Long)

    @JvmStatic
    external fun libcUnixCygwinMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixCygwinMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixCygwinMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixCygwinShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixCygwinShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixCygwinExplicitBzero(s: Long, len: Long)

    @JvmStatic
    external fun libcUnixCygwinFfs(value: Int): Int

    @JvmStatic
    external fun libcUnixCygwinFfsl(value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFfsll(value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFls(value: Int): Int

    @JvmStatic
    external fun libcUnixCygwinFlsl(value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFlsll(value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinStrcasecmpL(s1: Long, s2: Long, loc: Long): Int

    @JvmStatic
    external fun libcUnixCygwinStrncasecmpL(s1: Long, s2: Long, n: Long, loc: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimingsafeBcmp(a: Long, b: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinTimingsafeMemcmp(a: Long, b: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinMemmem(haystack: Long, haystacklen: Long, needle: Long, needlelen: Long): Long

    @JvmStatic
    external fun libcUnixCygwinMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcUnixCygwinStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixCygwinStrsep(string: Long, delim: Long): Long

    @JvmStatic
    external fun libcUnixCygwinBasename(path: Long): Long

    @JvmStatic
    external fun libcUnixCygwinDaemon(nochdir: Int, noclose: Int): Int

    @JvmStatic
    external fun libcUnixCygwinDup3(src: Int, dst: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinEaccess(pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixCygwinEuidaccess(pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixCygwinExecvpe(file: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinFexecve(fd: Int, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcUnixCygwinGetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetentropy(buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGethostid(): Long

    @JvmStatic
    external fun libcUnixCygwinGetpagesize(): Int

    @JvmStatic
    external fun libcUnixCygwinGetpeereid(socket: Int, euid: Long, egid: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPipe2(fds: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSbrk(increment: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSetgroups(ngroups: Int, ptr: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSethostname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinVhangup(): Int

    @JvmStatic
    external fun libcUnixCygwinGetdtablesize(): Int

    @JvmStatic
    external fun libcUnixCygwinSync()

    @JvmStatic
    external fun libcUnixCygwinErrno(): Long

    @JvmStatic
    external fun libcUnixCygwinSchedSetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSchedGetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSchedSetscheduler(pid: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSchedGetscheduler(pid: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSchedGetPriorityMax(policy: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSchedGetPriorityMin(policy: Int): Int

    @JvmStatic
    external fun libcUnixCygwinSchedRrGetInterval(pid: Int, t: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSchedGetcpu(): Int

    @JvmStatic
    external fun libcUnixCygwinSchedGetaffinity(pid: Int, cpusetsize: Long, mask: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSchedSetaffinity(pid: Int, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadAttrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadAttrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadCancel(thread: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadCondattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadCondattrSetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadCondattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierattrSetpshared(attr: Long, shared: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierattrGetpshared(attr: Long, shared: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierInit(barrier: Long, attr: Long, count: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierDestroy(barrier: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadBarrierWait(barrier: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadGetcpuclockid(thread: Long, clkId: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadGetschedparam(native: Long, policy: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadMutexattrGetprotocol(attr: Long, protocol: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadMutexattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadMutexattrSetprotocol(attr: Long, protocol: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadMutexattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSpinUnlock(lock: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadRwlockattrGetpshared(attr: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadRwlockattrSetpshared(attr: Long, value: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSetschedparam(native: Long, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSetschedprio(native: Long, priority: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadGetaffinityNp(thread: Long, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadGetattrNp(native: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadGetnameNp(thread: Long, name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSetaffinityNp(thread: Long, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSetnameNp(thread: Long, name: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPthreadSigqueue(thread: Long, sig: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixCygwinIoctl(fd: Int, request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetrandom(buf: Long, buflen: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixCygwinMount(src: Long, target: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinUmount(target: Long): Int

    @JvmStatic
    external fun libcUnixCygwinCygwinUmount(target: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcUnixCygwinTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcUnixCygwinUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawn(pid: Long, path: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnp(pid: Long, file: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrGetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrSetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrGetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrSetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrGetflags(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrSetflags(attr: Long, flags: Short): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrGetpgroup(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrSetpgroup(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrGetschedpolicy(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrSetschedpolicy(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnattrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsInit(actions: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsDestroy(actions: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAddopen(actions: Long, fd: Int, path: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAddclose(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAdddup2(actions: Long, fd: Int, newfd: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAddchdir(actions: Long, path: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAddfchdir(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAddchdirNp(actions: Long, path: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixSpawnFileActionsAddfchdirNp(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixCygwinForkpty(amaster: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcUnixCygwinGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetgrouplist(user: Long, group: Int, groups: Long, ngroups: Long): Int

    @JvmStatic
    external fun libcUnixCygwinGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcUnixCygwinGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixCygwinInitgroups(user: Long, group: Int): Int

    @JvmStatic
    external fun libcUnixCygwinStatfs(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFstatfs(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixCygwinPosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixCygwinPosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinFallocate(fd: Int, mode: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixCygwinEndutxent()

    @JvmStatic
    external fun libcUnixCygwinGetutxent(): Long

    @JvmStatic
    external fun libcUnixCygwinGetutxid(id: Long): Long

    @JvmStatic
    external fun libcUnixCygwinGetutxline(line: Long): Long

    @JvmStatic
    external fun libcUnixCygwinPututxline(utmpx: Long): Long

    @JvmStatic
    external fun libcUnixCygwinSetutxent()

    @JvmStatic
    external fun libcUnixCygwinUtmpxname(file: Long): Int

    @JvmStatic
    external fun libcUnixCygwinUpdwtmpx(file: Long, utmpx: Long)
}

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSigwaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSigsuspend(mask.rawAddress).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSigaltstack(ss.rawAddress, oss.rawAddress).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadKill(thread.rawAddress, sig.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    UnixCygwinJniBridge.libcUnixCygwinStrftime(s.rawAddress, max.toLong(), format.rawAddress, tm.rawAddress).toUsize()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinAsctimeR(tm.rawAddress, buf.rawAddress))

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinCtimeR(timep.rawAddress, buf.rawAddress))

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinStrptime(s.rawAddress, format.rawAddress, tm.rawAddress))

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinClockSettime(clkId.toLong(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinClockGettime(clkId.toLong(), tp.rawAddress).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinClockGetres(clkId.toLong(), tp.rawAddress).toCInt()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimerCreate(clockid.toLong(), sevp.rawAddress, timerid.rawAddress).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimerDelete(timerid.toLong()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimerSettime(timerid.toLong(), flags.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimerGettime(timerid.toLong(), currValue.rawAddress).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimerGetoverrun(timerid.toLong()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinClockNanosleep(clkId.toLong(), flags.toInt(), rqtp.rawAddress, rmtp.rawAddress).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinClockGetcpuclockid(pid, clkId.rawAddress).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFutimes(fd.toInt(), times.rawAddress).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinLutimes(file.rawAddress, times.rawAddress).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSettimeofday(tv.rawAddress, tz.rawAddress).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetitimer(which.toInt(), currValue.rawAddress).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSetitimer(which.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFutimesat(fd.toInt(), path.rawAddress, times.rawAddress).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinGetpwent())

public actual fun setpwent() {
    UnixCygwinJniBridge.libcUnixCygwinSetpwent()
}

public actual fun endpwent() {
    UnixCygwinJniBridge.libcUnixCygwinEndpwent()
}

public actual fun ifNameindex(): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinIfNameindex())

public actual fun ifFreenameindex(ptr: MutPtr) {
    UnixCygwinJniBridge.libcUnixCygwinIfFreenameindex(ptr.rawAddress)
}

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixCygwinJniBridge.libcUnixCygwinReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixCygwinJniBridge.libcUnixCygwinWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMknodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), dev.toInt()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun dlfork(value: CInt) {
    UnixCygwinJniBridge.libcUnixCygwinDlfork(value.toInt())
}

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinAccept4(s.toInt(), addr.rawAddress, addrlen.rawAddress, flags.toInt()).toCInt()

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    UnixCygwinJniBridge.libcUnixCygwinRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixCygwinJniBridge.libcUnixCygwinRecvmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixCygwinJniBridge.libcUnixCygwinSendmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, sevlen: SocklenT, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetnameinfo(sa.rawAddress, salen.toInt(), host.rawAddress, hostlen.toInt(), serv.rawAddress, sevlen.toInt(), flags.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPpoll(fds.rawAddress, nfds.toInt(), timeout.rawAddress, sigmask.rawAddress).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinNewlocale(mask.toInt(), locale.rawAddress, base.rawAddress))

public actual fun freelocale(loc: LocaleT) {
    UnixCygwinJniBridge.libcUnixCygwinFreelocale(loc.rawAddress)
}

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinDuplocale(base.rawAddress))

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinUselocale(loc.rawAddress))

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSemDestroy(sem.rawAddress).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun semClose(sem: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSemClose(sem.rawAddress).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSemUnlink(name.rawAddress).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSemTimedwait(sem.rawAddress, abstime.rawAddress).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSemGetvalue(sem.rawAddress, sval.rawAddress).toCInt()

public actual fun clearenv(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinClearenv().toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPtsnameR(fd.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun getpt(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetpt().toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinMemalign(align.toLong(), size.toLong()))

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetloadavg(loadavg.rawAddress, nelem.toInt()).toCInt()

public actual fun abs(i: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinAbs(i.toInt()).toCInt()

public actual fun arc4random(): kotlin.UInt =
    UnixCygwinJniBridge.libcUnixCygwinArc4random().toUInt()

public actual fun arc4randomUniform(l: kotlin.UInt): kotlin.UInt =
    UnixCygwinJniBridge.libcUnixCygwinArc4randomUniform(l.toInt()).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    UnixCygwinJniBridge.libcUnixCygwinArc4randomBuf(buf.rawAddress, size.toLong())
}

public actual fun labs(i: CLong): CLong =
    UnixCygwinJniBridge.libcUnixCygwinLabs(i.toLong()).toCLong()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMkstemps(template.rawAddress, suffixlen.toInt()).toCInt()

public actual fun rand(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinRand().toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinReallocarray(ptr.rawAddress, nmemb.toLong(), size.toLong()))

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinReallocf(ptr.rawAddress, size.toLong()))

public actual fun srand(seed: CUint) {
    UnixCygwinJniBridge.libcUnixCygwinSrand(seed.toInt())
}

public actual fun drand48(): CDouble =
    UnixCygwinJniBridge.libcUnixCygwinDrand48().toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    UnixCygwinJniBridge.libcUnixCygwinErand48(xseed.rawAddress).toCDouble()

public actual fun jrand48(xseed: MutPtr): CLong =
    UnixCygwinJniBridge.libcUnixCygwinJrand48(xseed.rawAddress).toCLong()

public actual fun lcong48(p: MutPtr) {
    UnixCygwinJniBridge.libcUnixCygwinLcong48(p.rawAddress)
}

public actual fun lrand48(): CLong =
    UnixCygwinJniBridge.libcUnixCygwinLrand48().toCLong()

public actual fun mrand48(): CLong =
    UnixCygwinJniBridge.libcUnixCygwinMrand48().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    UnixCygwinJniBridge.libcUnixCygwinNrand48(xseed.rawAddress).toCLong()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinSeed48(xseed.rawAddress))

public actual fun srand48(seed: CLong) {
    UnixCygwinJniBridge.libcUnixCygwinSrand48(seed.toLong())
}

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    UnixCygwinJniBridge.libcUnixCygwinQsortR(base.rawAddress, num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L), arg.rawAddress)
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinShmUnlink(name.rawAddress).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    UnixCygwinJniBridge.libcUnixCygwinExplicitBzero(s.rawAddress, len.toLong())
}

public actual fun ffs(value: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFfs(value.toInt()).toCInt()

public actual fun ffsl(value: CLong): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFfsl(value.toLong()).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFfsll(value.toLong()).toCInt()

public actual fun fls(value: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFls(value.toInt()).toCInt()

public actual fun flsl(value: CLong): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFlsl(value.toLong()).toCInt()

public actual fun flsll(value: CLonglong): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFlsll(value.toLong()).toCInt()

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinStrcasecmpL(s1.rawAddress, s2.rawAddress, loc.rawAddress).toCInt()

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinStrncasecmpL(s1.rawAddress, s2.rawAddress, n.toLong(), loc.rawAddress).toCInt()

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimingsafeBcmp(a.rawAddress, b.rawAddress, len.toLong()).toCInt()

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinTimingsafeMemcmp(a.rawAddress, b.rawAddress, len.toLong()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinMemmem(haystack.rawAddress, haystacklen.toLong(), needle.rawAddress, needlelen.toLong()))

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinStrsep(string.rawAddress, delim.rawAddress))

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinBasename(path.rawAddress))

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinEaccess(pathname.rawAddress, mode.toInt()).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinEuidaccess(pathname.rawAddress, mode.toInt()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinExecvpe(file.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFexecve(fd.toInt(), argv.rawAddress, envp.rawAddress).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFdatasync(fd.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetentropy(buf.rawAddress, buflen.toLong()).toCInt()

public actual fun gethostid(): CLong =
    UnixCygwinJniBridge.libcUnixCygwinGethostid().toCLong()

public actual fun getpagesize(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetpagesize().toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetpeereid(socket.toInt(), euid.rawAddress, egid.rawAddress).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPipe2(fds.rawAddress, flags.toInt()).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinSbrk(increment.toLong()))

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSetgroups(ngroups.toInt(), ptr.rawAddress).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSethostname(name.rawAddress, len.toLong()).toCInt()

public actual fun vhangup(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinVhangup().toCInt()

public actual fun getdtablesize(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetdtablesize().toCInt()

public actual fun sync() {
    UnixCygwinJniBridge.libcUnixCygwinSync()
}

public actual fun errno(): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinErrno())

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedSetparam(pid, param.rawAddress).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedGetparam(pid, param.rawAddress).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedSetscheduler(pid, policy.toInt(), param.rawAddress).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedGetscheduler(pid).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedRrGetInterval(pid, t.rawAddress).toCInt()

public actual fun schedGetcpu(): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedGetcpu().toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedGetaffinity(pid, cpusetsize.toLong(), mask.rawAddress).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinSchedSetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadAttrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadAttrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadCancel(thread.rawAddress).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadCondattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadCondattrSetclock(attr.rawAddress, clockId.toLong()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadCondattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierattrInit(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierattrSetpshared(attr.rawAddress, shared.toInt()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierattrGetpshared(attr.rawAddress, shared.rawAddress).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierInit(barrier.rawAddress, attr.rawAddress, count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierDestroy(barrier.rawAddress).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadBarrierWait(barrier.rawAddress).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadGetcpuclockid(thread.rawAddress, clkId.rawAddress).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadGetschedparam(native.rawAddress, policy.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadMutexattrGetprotocol(attr.rawAddress, protocol.rawAddress).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadMutexattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadMutexattrSetprotocol(attr.rawAddress, protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadMutexattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSpinUnlock(lock.rawAddress).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadRwlockattrGetpshared(attr.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadRwlockattrSetpshared(attr.rawAddress, value.toInt()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSetschedparam(native.rawAddress, policy.toInt(), param.rawAddress).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSetschedprio(native.rawAddress, priority.toInt()).toCInt()

public actual fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadGetaffinityNp(thread.rawAddress, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadGetattrNp(native.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadGetnameNp(thread.rawAddress, name.rawAddress, len.toLong()).toCInt()

public actual fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSetaffinityNp(thread.rawAddress, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPthreadSetnameNp(thread.rawAddress, name.rawAddress).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = UnixCygwinJniBridge.libcUnixCygwinPthreadSigqueue(thread.rawAddress, sig.toInt(), valueAddr).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    UnixCygwinJniBridge.libcUnixCygwinIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    UnixCygwinJniBridge.libcUnixCygwinGetrandom(buf.rawAddress, buflen.toLong(), flags.toInt()).toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CUint): CInt =
    UnixCygwinJniBridge.libcUnixCygwinMount(src.rawAddress, target.rawAddress, flags.toInt()).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinUmount(target.rawAddress).toCInt()

public actual fun cygwinUmount(target: ConstPtr, flags: CUint): CInt =
    UnixCygwinJniBridge.libcUnixCygwinCygwinUmount(target.rawAddress, flags.toInt()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinDirfd(dirp.rawAddress).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    UnixCygwinJniBridge.libcUnixCygwinSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    UnixCygwinJniBridge.libcUnixCygwinTelldir(dirp.rawAddress).toCLong()

public actual fun uname(buf: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinUname(buf.rawAddress).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawn(pid.rawAddress, path.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnp(pid.rawAddress, file.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrInit(attr.rawAddress).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrDestroy(attr.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrGetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrSetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrGetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrSetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrGetflags(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrSetflags(attr.rawAddress, flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrGetpgroup(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrSetpgroup(attr.rawAddress, flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrGetschedpolicy(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrSetschedpolicy(attr.rawAddress, flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnattrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsInit(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsDestroy(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAddopen(actions.rawAddress, fd.toInt(), path.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAddclose(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAdddup2(actions.rawAddress, fd.toInt(), newfd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdir(actions: MutPtr, path: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAddchdir(actions.rawAddress, path.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddfchdir(actions: MutPtr, fd: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAddfchdir(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAddchdirNp(actions.rawAddress, path.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixSpawnFileActionsAddfchdirNp(actions.rawAddress, fd.toInt()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    UnixCygwinJniBridge.libcUnixCygwinForkpty(amaster.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress)

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinGetgrgid(gid.toInt()))

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetgrouplist(user.rawAddress, group.toInt(), groups.rawAddress, ngroups.rawAddress).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinGetgrnam(name.rawAddress))

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinInitgroups(user.rawAddress, group.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinStatfs(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFstatfs(fd.toInt(), buf.rawAddress).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    UnixCygwinJniBridge.libcUnixCygwinFallocate(fd.toInt(), mode.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun endutxent() {
    UnixCygwinJniBridge.libcUnixCygwinEndutxent()
}

public actual fun getutxent(): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinGetutxent())

public actual fun getutxid(id: ConstPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinGetutxid(id.rawAddress))

public actual fun getutxline(line: ConstPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinGetutxline(line.rawAddress))

public actual fun pututxline(utmpx: ConstPtr): MutPtr =
    MutPtr(UnixCygwinJniBridge.libcUnixCygwinPututxline(utmpx.rawAddress))

public actual fun setutxent() {
    UnixCygwinJniBridge.libcUnixCygwinSetutxent()
}

public actual fun utmpxname(file: ConstPtr): CInt =
    UnixCygwinJniBridge.libcUnixCygwinUtmpxname(file.rawAddress).toCInt()

public actual fun updwtmpx(file: ConstPtr, utmpx: ConstPtr) {
    UnixCygwinJniBridge.libcUnixCygwinUpdwtmpx(file.rawAddress, utmpx.rawAddress)
}
