@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.get
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixNtoJniBridge {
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
                UnixNtoJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixNtoGetSYSPAGEPTR(): Long

    @JvmStatic
    external fun libcUnixNtoSetSYSPAGEPTR(value: Long)

    @JvmStatic
    external fun libcUnixNtoGetAtexitExternDSOHANDLE(): Long

    @JvmStatic
    external fun libcUnixNtoSendmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoRecvmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixNtoSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixNtoSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixNtoFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcUnixNtoGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixNtoSetpriority(which: Int, who: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixNtoMkfifoat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixNtoMknodat(fd: Int, pathname: Long, mode: Int, dev: Int): Int

    @JvmStatic
    external fun libcUnixNtoClockGetres(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixNtoClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixNtoClockSettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixNtoClockGetcpuclockid(pid: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixNtoMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixNtoSetgroups(ngroups: Int, ptr: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixNtoFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixNtoNlLanginfo(item: Int): Long

    @JvmStatic
    external fun libcUnixNtoUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadCondattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadMutexattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadRwlockattrGetpshared(attr: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadRwlockattrSetpshared(attr: Long, value: Int): Int

    @JvmStatic
    external fun libcUnixNtoPtsnameR(fd: Int, buf: Long, buflen: Long): Long

    @JvmStatic
    external fun libcUnixNtoClearenv(): Int

    @JvmStatic
    external fun libcUnixNtoWaitid(idtype: Int, id: Int, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcUnixNtoWait4(pid: Int, status: Long, options: Int, rusage: Long): Int

    @JvmStatic
    external fun libcUnixNtoExecvpe(file: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetifaddrs(ifap: Long): Int

    @JvmStatic
    external fun libcUnixNtoFreeifaddrs(ifa: Long)

    @JvmStatic
    external fun libcUnixNtoBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixNtoWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixNtoReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixNtoSendmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNtoRecvmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNtoOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixNtoForkpty(amaster: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixNtoLoginTty(fd: Int): Int

    @JvmStatic
    external fun libcUnixNtoUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetpeereid(socket: Int, euid: Long, egid: Long): Int

    @JvmStatic
    external fun libcUnixNtoStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixNtoAbs(i: Int): Int

    @JvmStatic
    external fun libcUnixNtoLabs(i: Long): Long

    @JvmStatic
    external fun libcUnixNtoRand(): Int

    @JvmStatic
    external fun libcUnixNtoSrand(seed: Int)

    @JvmStatic
    external fun libcUnixNtoSetpwent()

    @JvmStatic
    external fun libcUnixNtoEndpwent()

    @JvmStatic
    external fun libcUnixNtoGetpwent(): Long

    @JvmStatic
    external fun libcUnixNtoSetgrent()

    @JvmStatic
    external fun libcUnixNtoEndgrent()

    @JvmStatic
    external fun libcUnixNtoGetgrent(): Long

    @JvmStatic
    external fun libcUnixNtoSetspent()

    @JvmStatic
    external fun libcUnixNtoEndspent()

    @JvmStatic
    external fun libcUnixNtoShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixNtoFtok(pathname: Long, projId: Int): Int

    @JvmStatic
    external fun libcUnixNtoMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixNtoPosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixNtoMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoSigtimedwait(set: Long, info: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixNtoSigwaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSetschedprio(native: Int, priority: Int): Int

    @JvmStatic
    external fun libcUnixNtoIfNameindex(): Long

    @JvmStatic
    external fun libcUnixNtoIfFreenameindex(ptr: Long)

    @JvmStatic
    external fun libcUnixNtoGlob(pattern: Long, flags: Int, errfunc: Long, pglob: Long): Int

    @JvmStatic
    external fun libcUnixNtoGlobfree(pglob: Long)

    @JvmStatic
    external fun libcUnixNtoPosixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixNtoShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixNtoSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcUnixNtoTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcUnixNtoMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcUnixNtoMkstemps(template: Long, suffixlen: Int): Int

    @JvmStatic
    external fun libcUnixNtoGetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixNtoSetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixNtoSync()

    @JvmStatic
    external fun libcUnixNtoPthreadGetschedparam(native: Int, policy: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoUmount(target: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoSchedGetPriorityMax(policy: Int): Int

    @JvmStatic
    external fun libcUnixNtoSettimeofday(tv: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixNtoSchedRrGetInterval(pid: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixNtoSemTimedwait(sem: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixNtoSemGetvalue(sem: Long, sval: Long): Int

    @JvmStatic
    external fun libcUnixNtoSchedSetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoMount(specialDevice: Long, mountDirectory: Long, flags: Int, mountType: Long, mountData: Long, mountDatalen: Int): Int

    @JvmStatic
    external fun libcUnixNtoSchedGetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadMutexConsistent(mutex: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSpinUnlock(lock: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierInit(barrier: Long, attr: Long, count: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierDestroy(barrier: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadBarrierWait(barrier: Long): Int

    @JvmStatic
    external fun libcUnixNtoSchedGetscheduler(pid: Int): Int

    @JvmStatic
    external fun libcUnixNtoClockNanosleep(clkId: Int, flags: Int, rqtp: Long, rmtp: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadAttrSetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixNtoSethostname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixNtoSchedGetPriorityMin(policy: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadCondattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSetschedparam(native: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoSchedSetscheduler(pid: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixNtoSemClose(sem: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetdtablesize(): Int

    @JvmStatic
    external fun libcUnixNtoGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixNtoInitgroups(user: Long, group: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixNtoSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixNtoGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcUnixNtoPthreadCancel(thread: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadKill(thread: Int, sig: Int): Int

    @JvmStatic
    external fun libcUnixNtoSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixNtoDaemon(nochdir: Int, noclose: Int): Int

    @JvmStatic
    external fun libcUnixNtoGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixNtoSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcUnixNtoGetgrouplist(user: Long, group: Int, groups: Long, ngroups: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadMutexattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadMutexattrGetrobust(attr: Long, robustness: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadMutexattrSetrobust(attr: Long, robustness: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetitimer(which: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixNtoSetitimer(which: Int, value: Long, ovalue: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawn(pid: Long, path: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnp(pid: Long, file: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrGetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrSetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrGetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrSetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrGetflags(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrSetflags(attr: Long, flags: Short): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrGetpgroup(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrSetpgroup(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrGetschedpolicy(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrSetschedpolicy(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnattrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnFileActionsInit(actions: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnFileActionsDestroy(actions: Long): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnFileActionsAddopen(actions: Long, fd: Int, path: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnFileActionsAddclose(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixNtoPosixSpawnFileActionsAdddup2(actions: Long, fd: Int, newfd: Int): Int

    @JvmStatic
    external fun libcUnixNtoPopen(command: Long, mode: Long): Long

    @JvmStatic
    external fun libcUnixNtoFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoInotifyRmWatch(fd: Int, wd: Int): Int

    @JvmStatic
    external fun libcUnixNtoInotifyInit(): Int

    @JvmStatic
    external fun libcUnixNtoInotifyAddWatch(fd: Int, path: Long, mask: Int): Int

    @JvmStatic
    external fun libcUnixNtoGettid(): Int

    @JvmStatic
    external fun libcUnixNtoPthreadGetcpuclockid(thread: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetnameinfo(sa: Long, salen: Int, host: Long, hostlen: Int, serv: Long, servlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoMallopt(param: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixNtoCtermid(s: Long): Long

    @JvmStatic
    external fun libcUnixNtoIoctl(fd: Int, request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixNtoMallinfo(kmRetAddr: Long)

    @JvmStatic
    external fun libcUnixNtoGetpwentR(pwd: Long, buf: Long, bufsize: Int, result: Long): Int

    @JvmStatic
    external fun libcUnixNtoPthreadGetnameNp(thread: Int, name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixNtoPthreadSetnameNp(thread: Int, name: Long): Int

    @JvmStatic
    external fun libcUnixNtoSysctl(arg0: Long, arg1: Int, arg2: Long, arg3: Long, arg4: Long, arg5: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixNtoSetrlimit(resource: Int, rlp: Long): Int

    @JvmStatic
    external fun libcUnixNtoLioListio(mode: Int, list: Long, nent: Int, sig: Long): Int

    @JvmStatic
    external fun libcUnixNtoDlIteratePhdr(callback: Long, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoMemsetS(s: Long, smax: Long, c: Int, n: Long): Int

    @JvmStatic
    external fun libcUnixNtoRegcomp(preg: Long, pattern: Long, cflags: Int): Int

    @JvmStatic
    external fun libcUnixNtoRegexec(preg: Long, str: Long, nmatch: Long, pmatch: Long, eflags: Int): Int

    @JvmStatic
    external fun libcUnixNtoRegerror(errcode: Int, preg: Long, errbuf: Long, errbufSize: Long): Long

    @JvmStatic
    external fun libcUnixNtoRegfree(preg: Long)

    @JvmStatic
    external fun libcUnixNtoDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixNtoDircntl(dir: Long, cmd: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixNtoAioCancel(fd: Int, aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixNtoAioError(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixNtoAioFsync(operation: Int, aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixNtoAioRead(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixNtoAioReturn(aiocpb: Long): Long

    @JvmStatic
    external fun libcUnixNtoAioSuspend(list: Long, nent: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixNtoAioWrite(aiocpb: Long): Int

    @JvmStatic
    external fun libcUnixNtoMqClose(mqdes: Int): Int

    @JvmStatic
    external fun libcUnixNtoMqGetattr(mqdes: Int, mqstat: Long): Int

    @JvmStatic
    external fun libcUnixNtoMqNotify(mqdes: Int, notification: Long): Int

    @JvmStatic
    external fun libcUnixNtoMqOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixNtoMqReceive(mqdes: Int, msgPtr: Long, msgLen: Long, msgPrio: Long): Long

    @JvmStatic
    external fun libcUnixNtoMqSend(mqdes: Int, msgPtr: Long, msgLen: Long, msgPrio: Int): Int

    @JvmStatic
    external fun libcUnixNtoMqSetattr(mqdes: Int, mqstat: Long, omqstat: Long): Int

    @JvmStatic
    external fun libcUnixNtoMqTimedreceive(mqdes: Int, msgPtr: Long, msgLen: Long, msgPrio: Long, absTimeout: Long): Long

    @JvmStatic
    external fun libcUnixNtoMqTimedsend(mqdes: Int, msgPtr: Long, msgLen: Long, msgPrio: Int, absTimeout: Long): Int

    @JvmStatic
    external fun libcUnixNtoMqUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixNtoGetErrnoPtr(): Long

    @JvmStatic
    external fun libcUnixNtoMyThreadExit(valuePtr: Long)

    @JvmStatic
    external fun libcUnixNtoAtexitExternCxaAtexit(cb1: Long, arg: Long, dso: Long): Int
}

public actual var SYSPAGE_PTR: MutPtr
    get() = MutPtr(UnixNtoJniBridge.libcUnixNtoGetSYSPAGEPTR())
    set(value) {
        UnixNtoJniBridge.libcUnixNtoSetSYSPAGEPTR(value.rawAddress)
    }

internal actual val atexitExternDSO_HANDLE: MutPtr
    get() = MutPtr(UnixNtoJniBridge.libcUnixNtoGetAtexitExternDSOHANDLE())

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    UnixNtoJniBridge.libcUnixNtoSendmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoRecvmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt(), timeout.rawAddress).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSemDestroy(sem.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixNtoJniBridge.libcUnixNtoSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoFdatasync(fd.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    UnixNtoJniBridge.libcUnixNtoGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    UnixNtoJniBridge.libcUnixNtoMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun mknodat(fd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixNtoJniBridge.libcUnixNtoMknodat(fd.toInt(), pathname.rawAddress, mode.toInt(), dev.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoClockGetres(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoClockSettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoClockGetcpuclockid(pid, clkId.rawAddress).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoMemalign(align.toLong(), size.toLong()))

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSetgroups(ngroups.toInt(), ptr.rawAddress).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoNlLanginfo(item.toInt()))

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadCondattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadMutexattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadRwlockattrGetpshared(attr.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadRwlockattrSetpshared(attr.rawAddress, value.toInt()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoPtsnameR(fd.toInt(), buf.rawAddress, buflen.toLong()))

public actual fun clearenv(): CInt =
    UnixNtoJniBridge.libcUnixNtoClearenv().toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoWaitid(idtype.toInt(), id.toInt(), infop.rawAddress, options.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    UnixNtoJniBridge.libcUnixNtoWait4(pid, status.rawAddress, options.toInt(), rusage.rawAddress)

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoExecvpe(file.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetifaddrs(ifap.rawAddress).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    UnixNtoJniBridge.libcUnixNtoFreeifaddrs(ifa.rawAddress)
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixNtoJniBridge.libcUnixNtoBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixNtoJniBridge.libcUnixNtoWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixNtoJniBridge.libcUnixNtoReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixNtoJniBridge.libcUnixNtoSendmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixNtoJniBridge.libcUnixNtoRecvmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    UnixNtoJniBridge.libcUnixNtoForkpty(amaster.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress)

public actual fun loginTty(fd: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoLoginTty(fd.toInt()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoUname(buf.rawAddress).toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetpeereid(socket.toInt(), euid.rawAddress, egid.rawAddress).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun abs(i: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    UnixNtoJniBridge.libcUnixNtoLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    UnixNtoJniBridge.libcUnixNtoRand().toCInt()

public actual fun srand(seed: CUint) {
    UnixNtoJniBridge.libcUnixNtoSrand(seed.toInt())
}

public actual fun setpwent() {
    UnixNtoJniBridge.libcUnixNtoSetpwent()
}

public actual fun endpwent() {
    UnixNtoJniBridge.libcUnixNtoEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoGetpwent())

public actual fun setgrent() {
    UnixNtoJniBridge.libcUnixNtoSetgrent()
}

public actual fun endgrent() {
    UnixNtoJniBridge.libcUnixNtoEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoGetgrent())

public actual fun setspent() {
    UnixNtoJniBridge.libcUnixNtoSetspent()
}

public actual fun endspent() {
    UnixNtoJniBridge.libcUnixNtoEndspent()
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixNtoJniBridge.libcUnixNtoShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    UnixNtoJniBridge.libcUnixNtoFtok(pathname.rawAddress, projId.toInt()).toCUint()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixFallocate(fd.toInt(), offset, len).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSigwaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSetschedprio(native.toInt(), priority.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoIfNameindex())

public actual fun ifFreenameindex(ptr: MutPtr) {
    UnixNtoJniBridge.libcUnixNtoIfFreenameindex(ptr.rawAddress)
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGlob(pattern.rawAddress, flags.toInt(), (errfunc?.rawAddress ?: 0L), pglob.rawAddress).toCInt()

public actual fun globfree(pglob: MutPtr) {
    UnixNtoJniBridge.libcUnixNtoGlobfree(pglob.rawAddress)
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoShmUnlink(name.rawAddress).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    UnixNtoJniBridge.libcUnixNtoSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    UnixNtoJniBridge.libcUnixNtoTelldir(dirp.rawAddress).toCLong()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    UnixNtoJniBridge.libcUnixNtoRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoMkstemps(template.rawAddress, suffixlen.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoGetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoSetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun sync() {
    UnixNtoJniBridge.libcUnixNtoSync()
}

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadGetschedparam(native.toInt(), policy.rawAddress, param.rawAddress).toCInt()

public actual fun umount(target: ConstPtr, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoUmount(target.rawAddress, flags.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSettimeofday(tv.rawAddress, tz.rawAddress).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedRrGetInterval(pid, tp.rawAddress).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSemTimedwait(sem.rawAddress, abstime.rawAddress).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSemGetvalue(sem.rawAddress, sval.rawAddress).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedSetparam(pid, param.rawAddress).toCInt()

public actual fun mount(specialDevice: ConstPtr, mountDirectory: ConstPtr, flags: CInt, mountType: ConstPtr, mountData: ConstPtr, mountDatalen: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoMount(specialDevice.rawAddress, mountDirectory.rawAddress, flags.toInt(), mountType.rawAddress, mountData.rawAddress, mountDatalen.toInt()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedGetparam(pid, param.rawAddress).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadMutexConsistent(mutex.rawAddress).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSpinUnlock(lock.rawAddress).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierattrInit(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierInit(barrier.rawAddress, attr.rawAddress, count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierDestroy(barrier.rawAddress).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadBarrierWait(barrier.rawAddress).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedGetscheduler(pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress, rmtp.rawAddress).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadAttrSetguardsize(attr.rawAddress, guardsize.toLong()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoSethostname(name.rawAddress, len.toLong()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadCondattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSetschedparam(native.toInt(), policy.toInt(), param.rawAddress).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSchedSetscheduler(pid, policy.toInt(), param.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSigsuspend(mask.rawAddress).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSemClose(sem.rawAddress).toCInt()

public actual fun getdtablesize(): CInt =
    UnixNtoJniBridge.libcUnixNtoGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    UnixNtoJniBridge.libcUnixNtoInitgroups(user.rawAddress, group.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoGetgrnam(name.rawAddress))

public actual fun pthreadCancel(thread: PthreadT): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadCancel(thread.toInt()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadKill(thread.toInt(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSemUnlink(name.rawAddress).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoGetgrgid(gid.toInt()))

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetgrouplist(user.rawAddress, group.toInt(), groups.rawAddress, ngroups.rawAddress).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadMutexattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadMutexattrGetrobust(attr.rawAddress, robustness.rawAddress).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadMutexattrSetrobust(attr.rawAddress, robustness.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetitimer(which.toInt(), currValue.rawAddress).toCInt()

public actual fun setitimer(which: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSetitimer(which.toInt(), value.rawAddress, ovalue.rawAddress).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawn(pid.rawAddress, path.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnp(pid.rawAddress, file.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrInit(attr.rawAddress).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrDestroy(attr.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrGetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrSetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrGetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrSetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrGetflags(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrSetflags(attr.rawAddress, flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrGetpgroup(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrSetpgroup(attr.rawAddress, flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrGetschedpolicy(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrSetschedpolicy(attr.rawAddress, flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnattrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnFileActionsInit(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnFileActionsDestroy(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnFileActionsAddopen(actions.rawAddress, fd.toInt(), path.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnFileActionsAddclose(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPosixSpawnFileActionsAdddup2(actions.rawAddress, fd.toInt(), newfd.toInt()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoPopen(command.rawAddress, mode.rawAddress))

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoInotifyRmWatch(fd.toInt(), wd.toInt()).toCInt()

public actual fun inotifyInit(): CInt =
    UnixNtoJniBridge.libcUnixNtoInotifyInit().toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    UnixNtoJniBridge.libcUnixNtoInotifyAddWatch(fd.toInt(), path.rawAddress, mask.toInt()).toCInt()

public actual fun gettid(): PidT =
    UnixNtoJniBridge.libcUnixNtoGettid()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadGetcpuclockid(thread.toInt(), clkId.rawAddress).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoGetnameinfo(sa.rawAddress, salen.toInt(), host.rawAddress, hostlen.toInt(), serv.rawAddress, servlen.toInt(), flags.toInt()).toCInt()

public actual fun mallopt(param: CInt, value: Long): CInt =
    UnixNtoJniBridge.libcUnixNtoMallopt(param.toInt(), value).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoCtermid(s.rawAddress))

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    UnixNtoJniBridge.libcUnixNtoIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        UnixNtoJniBridge.libcUnixNtoMallinfo(kmRetAddr)
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, bufsize: CInt, result: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetpwentR(pwd.rawAddress, buf.rawAddress, bufsize.toInt(), result.rawAddress).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadGetnameNp(thread.toInt(), name.rawAddress, len.toInt()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoPthreadSetnameNp(thread.toInt(), name.rawAddress).toCInt()

public actual fun sysctl(arg0: ConstPtr, arg1: CUint, arg2: MutPtr, arg3: MutPtr, arg4: ConstPtr, arg5: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoSysctl(arg0.rawAddress, arg1.toInt(), arg2.rawAddress, arg3.rawAddress, arg4.rawAddress, arg5.toLong()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: CInt, rlp: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoSetrlimit(resource.toInt(), rlp.rawAddress).toCInt()

public actual fun lioListio(mode: CInt, list: ConstPtr, nent: CInt, sig: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoLioListio(mode.toInt(), list.rawAddress, nent.toInt(), sig.rawAddress).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoDlIteratePhdr((callback?.rawAddress ?: 0L), data.rawAddress).toCInt()

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    UnixNtoJniBridge.libcUnixNtoMemsetS(s.rawAddress, smax.toLong(), c.toInt(), n.toLong()).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoRegcomp(preg.rawAddress, pattern.rawAddress, cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, str: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    UnixNtoJniBridge.libcUnixNtoRegexec(preg.rawAddress, str.rawAddress, nmatch.toLong(), pmatch.rawAddress, eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    UnixNtoJniBridge.libcUnixNtoRegerror(errcode.toInt(), preg.rawAddress, errbuf.rawAddress, errbufSize.toLong()).toUsize()

public actual fun regfree(preg: MutPtr) {
    UnixNtoJniBridge.libcUnixNtoRegfree(preg.rawAddress)
}

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoDirfd(dirp.rawAddress).toCInt()

public actual fun dircntl(dir: MutPtr, cmd: CInt, vararg variadicArgs: Long): CInt =
    UnixNtoJniBridge.libcUnixNtoDircntl(dir.rawAddress, cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAioCancel(fd.toInt(), aiocbp.rawAddress).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAioError(aiocbp.rawAddress).toCInt()

public actual fun aioFsync(operation: CInt, aiocbp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAioFsync(operation.toInt(), aiocbp.rawAddress).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAioRead(aiocbp.rawAddress).toCInt()

public actual fun aioReturn(aiocpb: MutPtr): SsizeT =
    UnixNtoJniBridge.libcUnixNtoAioReturn(aiocpb.rawAddress).toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAioSuspend(list.rawAddress, nent.toInt(), timeout.rawAddress).toCInt()

public actual fun aioWrite(aiocpb: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAioWrite(aiocpb.rawAddress).toCInt()

public actual fun mqClose(mqdes: MqdT): CInt =
    UnixNtoJniBridge.libcUnixNtoMqClose(mqdes.toInt()).toCInt()

public actual fun mqGetattr(mqdes: MqdT, mqstat: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoMqGetattr(mqdes.toInt(), mqstat.rawAddress).toCInt()

public actual fun mqNotify(mqdes: MqdT, notification: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoMqNotify(mqdes.toInt(), notification.rawAddress).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    UnixNtoJniBridge.libcUnixNtoMqOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mqReceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    UnixNtoJniBridge.libcUnixNtoMqReceive(mqdes.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.rawAddress).toIsize()

public actual fun mqSend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    UnixNtoJniBridge.libcUnixNtoMqSend(mqdes.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqdes: MqdT, mqstat: ConstPtr, omqstat: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoMqSetattr(mqdes.toInt(), mqstat.rawAddress, omqstat.rawAddress).toCInt()

public actual fun mqTimedreceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    UnixNtoJniBridge.libcUnixNtoMqTimedreceive(mqdes.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.rawAddress, absTimeout.rawAddress).toIsize()

public actual fun mqTimedsend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoMqTimedsend(mqdes.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoMqUnlink(name.rawAddress).toCInt()

public actual fun getErrnoPtr(): MutPtr =
    MutPtr(UnixNtoJniBridge.libcUnixNtoGetErrnoPtr())

public actual fun myThreadExit(valuePtr: MutPtr) {
    UnixNtoJniBridge.libcUnixNtoMyThreadExit(valuePtr.rawAddress)
}

internal actual fun atexitExternCxaAtexit(cb1: CFnPtr, arg: MutPtr, dso: MutPtr): CInt =
    UnixNtoJniBridge.libcUnixNtoAtexitExternCxaAtexit(cb1.rawAddress, arg.rawAddress, dso.rawAddress).toCInt()
