@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.aix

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
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixAixJniBridge {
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
                UnixAixJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixAixThrKill(id: Long, sig: Int): Int

    @JvmStatic
    external fun libcUnixAixThrSelf(): Long

    @JvmStatic
    external fun libcUnixAixPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetdetachstate(attr: Long, detachstate: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetinheritsched(attr: Long, inheritsched: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetstackaddr(attr: Long, stackaddr: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetschedpolicy(attr: Long, policy: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetscope(attr: Long, contentionscope: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetinheritsched(attr: Long, inheritsched: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetschedpolicy(attr: Long, policy: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetscope(attr: Long, contentionscope: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadAttrSetstackaddr(attr: Long, stackaddr: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierDestroy(barrier: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierInit(barrier: Long, attr: Long, count: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadBarrierWait(barrier: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadCancel(thread: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadCleanupPop(execute: Int)

    @JvmStatic
    external fun libcUnixAixPthreadCleanupPush(routine: Long, arg: Long)

    @JvmStatic
    external fun libcUnixAixPthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadCondattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadCondattrSetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadCondattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadCreate(thread: Long, attr: Long, startRoutine: Long, arg: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadGetconcurrency(): Int

    @JvmStatic
    external fun libcUnixAixPthreadGetcpuclockid(threadId: Int, clockId: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadGetschedparam(thread: Int, policy: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadKill(thread: Int, sig: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrGetprioceiling(attr: Long, prioceiling: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrGetprotocol(attr: Long, protocol: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrGetrobust(attr: Long, robust: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrGettype(attr: Long, type: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrSetprioceiling(attr: Long, prioceiling: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrSetprotocol(attr: Long, protocol: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexattrSetrobust(attr: Long, robust: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexConsistent(mutex: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexGetprioceiling(mutex: Long, prioceiling: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexSetprioceiling(mutex: Long, prioceiling: Int, oldCeiling: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadMutexTimedlock(mutex: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadOnce(onceControl: Long, initRoutine: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadRwlockattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadRwlockattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadRwlockTimedrdlock(rwlock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadRwlockTimedwrlock(rwlock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSetcancelstate(state: Int, oldstate: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSetcanceltype(type: Int, oldtype: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSetconcurrency(newLevel: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadSetschedparam(thread: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSetschedprio(thread: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadSigmask(how: Int, set: Long, oset: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixAixPthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadSpinUnlock(lock: Long): Int

    @JvmStatic
    external fun libcUnixAixPthreadTestcancel()

    @JvmStatic
    external fun libcUnixAixIconv(cd: Long, inbuf: Long, inbytesleft: Long, outbuf: Long, outbytesleft: Long): Long

    @JvmStatic
    external fun libcUnixAixIconvClose(cd: Long): Int

    @JvmStatic
    external fun libcUnixAixIconvOpen(tocode: Long, fromcode: Long): Long

    @JvmStatic
    external fun libcUnixAixAcct(filename: Long): Int

    @JvmStatic
    external fun libcUnixAixAioCancel(fildes: Int, aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixAixAioError(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixAixAioFsync(op: Int, aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixAixAioRead(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixAixAioReturn(aiocbp: Long): Long

    @JvmStatic
    external fun libcUnixAixAioSuspend(list: Long, nent: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixAixAioWrite(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixAixBasename(path: Long): Long

    @JvmStatic
    external fun libcUnixAixBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixAixBrk(addr: Long): Int

    @JvmStatic
    external fun libcUnixAixClearenv(): Int

    @JvmStatic
    external fun libcUnixAixClockGetcpuclockid(pid: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixAixClockGetres(clkId: Long, tp: Long): Int

    @JvmStatic
    external fun libcUnixAixClockGettime(clkId: Long, tp: Long): Int

    @JvmStatic
    external fun libcUnixAixClockNanosleep(clkId: Long, flags: Int, rqtp: Long, rmtp: Long): Int

    @JvmStatic
    external fun libcUnixAixClockSettime(clockId: Long, tp: Long): Int

    @JvmStatic
    external fun libcUnixAixCreat64(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixAixCtermid(s: Long): Long

    @JvmStatic
    external fun libcUnixAixDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixAixDirname(path: Long): Long

    @JvmStatic
    external fun libcUnixAixDrand48(): Double

    @JvmStatic
    external fun libcUnixAixDuplocale(arg1: Long): Long

    @JvmStatic
    external fun libcUnixAixEndgrent()

    @JvmStatic
    external fun libcUnixAixEndmntent(streamp: Long): Int

    @JvmStatic
    external fun libcUnixAixEndpwent()

    @JvmStatic
    external fun libcUnixAixEndutent()

    @JvmStatic
    external fun libcUnixAixEndutxent()

    @JvmStatic
    external fun libcUnixAixErand48(xseed: Long): Double

    @JvmStatic
    external fun libcUnixAixFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixFattach(fildes: Int, path: Long): Int

    @JvmStatic
    external fun libcUnixAixFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcUnixAixFexecve(fd: Int, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixAixFfs(value: Int): Int

    @JvmStatic
    external fun libcUnixAixFfsl(value: Long): Int

    @JvmStatic
    external fun libcUnixAixFfsll(value: Long): Int

    @JvmStatic
    external fun libcUnixAixFgetgrent(file: Long): Long

    @JvmStatic
    external fun libcUnixAixFgetpos64(stream: Long, ptr: Long): Int

    @JvmStatic
    external fun libcUnixAixFgetpwent(file: Long): Long

    @JvmStatic
    external fun libcUnixAixFopen64(filename: Long, mode: Long): Long

    @JvmStatic
    external fun libcUnixAixFreelocale(loc: Long)

    @JvmStatic
    external fun libcUnixAixFreopen64(filename: Long, mode: Long, file: Long): Long

    @JvmStatic
    external fun libcUnixAixFseeko64(stream: Long, offset: Long, whence: Int): Int

    @JvmStatic
    external fun libcUnixAixFsetpos64(stream: Long, ptr: Long): Int

    @JvmStatic
    external fun libcUnixAixFstat64(fildes: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixFstatfs(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixFstatfs64(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixFstatvfs64(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixFtello64(stream: Long): Long

    @JvmStatic
    external fun libcUnixAixFtok(path: Long, id: Int): Int

    @JvmStatic
    external fun libcUnixAixFtruncate64(fd: Int, length: Long): Int

    @JvmStatic
    external fun libcUnixAixFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixAixGetcontext(ucp: Long): Int

    @JvmStatic
    external fun libcUnixAixGetdomainname(name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixAixGetdtablesize(): Int

    @JvmStatic
    external fun libcUnixAixGetgrent(): Long

    @JvmStatic
    external fun libcUnixAixGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcUnixAixGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixAixGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcUnixAixGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixAixGetgrset(user: Long): Long

    @JvmStatic
    external fun libcUnixAixGethostid(): Long

    @JvmStatic
    external fun libcUnixAixGetmntent(stream: Long): Long

    @JvmStatic
    external fun libcUnixAixGetnameinfo(sa: Long, salen: Long, host: Long, hostlen: Long, serv: Long, servlen: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixGetpagesize(): Int

    @JvmStatic
    external fun libcUnixAixGetpeereid(socket: Int, euid: Long, egid: Long): Int

    @JvmStatic
    external fun libcUnixAixGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixAixGetpwent(): Long

    @JvmStatic
    external fun libcUnixAixGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixAixGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixAixGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixAixGetrlimit64(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixAixGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixAixGetitimer(which: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixAixGetutent(): Long

    @JvmStatic
    external fun libcUnixAixGetutid(u: Long): Long

    @JvmStatic
    external fun libcUnixAixGetutline(u: Long): Long

    @JvmStatic
    external fun libcUnixAixGetutxent(): Long

    @JvmStatic
    external fun libcUnixAixGetutxid(ut: Long): Long

    @JvmStatic
    external fun libcUnixAixGetutxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixAixGlob(pattern: Long, flags: Int, errfunc: Long, pglob: Long): Int

    @JvmStatic
    external fun libcUnixAixGlobfree(pglob: Long)

    @JvmStatic
    external fun libcUnixAixHasmntopt(mnt: Long, opt: Long): Long

    @JvmStatic
    external fun libcUnixAixHcreate(nelt: Long): Int

    @JvmStatic
    external fun libcUnixAixHdestroy()

    @JvmStatic
    external fun libcUnixAixHsearch(entry: Long, action: Int): Long

    @JvmStatic
    external fun libcUnixAixIfFreenameindex(ptr: Long)

    @JvmStatic
    external fun libcUnixAixIfNameindex(): Long

    @JvmStatic
    external fun libcUnixAixInitgroups(name: Long, basegid: Int): Int

    @JvmStatic
    external fun libcUnixAixIoctl(fildes: Int, request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixAixJrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixAixLcong48(p: Long)

    @JvmStatic
    external fun libcUnixAixLfind(key: Long, base: Long, nelp: Long, width: Long, compar: Long): Long

    @JvmStatic
    external fun libcUnixAixLioListio(mode: Int, aiocbList: Long, nent: Int, sevp: Long): Int

    @JvmStatic
    external fun libcUnixAixLoadquery(flags: Int, buf: Long, buflen: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixAixLparGetInfo(command: Int, buf: Long, bufsize: Long): Int

    @JvmStatic
    external fun libcUnixAixLparSetResources(id: Int, resource: Long): Int

    @JvmStatic
    external fun libcUnixAixLrand48(): Long

    @JvmStatic
    external fun libcUnixAixLsearch(key: Long, base: Long, nelp: Long, width: Long, compar: Long): Long

    @JvmStatic
    external fun libcUnixAixLseek64(fd: Int, offset: Long, whence: Int): Long

    @JvmStatic
    external fun libcUnixAixLstat64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixAixMakecontext(ucp: Long, func: Long, argc: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long)

    @JvmStatic
    external fun libcUnixAixMallinfo(kmRetAddr: Long)

    @JvmStatic
    external fun libcUnixAixMallopt(param: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixAixMemmem(haystack: Long, haystacklen: Long, needle: Long, needlelen: Long): Long

    @JvmStatic
    external fun libcUnixAixMemsetS(s: Long, smax: Long, c: Int, n: Long): Int

    @JvmStatic
    external fun libcUnixAixMincore(addr: Long, len: Long, vec: Long): Int

    @JvmStatic
    external fun libcUnixAixMkfifoat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixAixMknodat(dirfd: Int, pathname: Long, mode: Int, dev: Long): Int

    @JvmStatic
    external fun libcUnixAixMount(device: Long, path: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixAixMqClose(mqd: Int): Int

    @JvmStatic
    external fun libcUnixAixMqGetattr(mqd: Int, attr: Long): Int

    @JvmStatic
    external fun libcUnixAixMqNotify(mqd: Int, notification: Long): Int

    @JvmStatic
    external fun libcUnixAixMqOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixAixMqReceive(mqd: Int, msgPtr: Long, msgLen: Long, msgPrio: Long): Long

    @JvmStatic
    external fun libcUnixAixMqSend(mqd: Int, msgPtr: Long, msgLen: Long, msgPrio: Int): Int

    @JvmStatic
    external fun libcUnixAixMqSetattr(mqd: Int, newattr: Long, oldattr: Long): Int

    @JvmStatic
    external fun libcUnixAixMqTimedreceive(mqd: Int, msgPtr: Long, msgLen: Long, msgPrio: Long, absTimeout: Long): Long

    @JvmStatic
    external fun libcUnixAixMqTimedsend(mqd: Int, msgPtr: Long, msgLen: Long, msgPrio: Int, absTimeout: Long): Int

    @JvmStatic
    external fun libcUnixAixMqUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixAixMrand48(): Long

    @JvmStatic
    external fun libcUnixAixMsgctl(msqid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixMsgget(key: Int, msgflg: Int): Int

    @JvmStatic
    external fun libcUnixAixMsgrcv(msqid: Int, msgp: Long, msgsz: Long, msgtyp: Long, msgflg: Int): Long

    @JvmStatic
    external fun libcUnixAixMsgsnd(msqid: Int, msgp: Long, msgsz: Long, msgflg: Int): Int

    @JvmStatic
    external fun libcUnixAixMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixNewlocale(mask: Int, locale: Long, base: Long): Long

    @JvmStatic
    external fun libcUnixAixNlLanginfo(item: Int): Long

    @JvmStatic
    external fun libcUnixAixNlLanginfoL(item: Int, loc: Long): Long

    @JvmStatic
    external fun libcUnixAixNrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixAixOpen64(path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixAixPollsetCreate(maxfd: Int): Int

    @JvmStatic
    external fun libcUnixAixPollsetCtl(ps: Int, pollctlArray: Long, arrayLength: Int): Int

    @JvmStatic
    external fun libcUnixAixPollsetDestroy(ps: Int): Int

    @JvmStatic
    external fun libcUnixAixPollsetPoll(ps: Int, polldataArray: Long, arrayLength: Int, timeout: Int): Int

    @JvmStatic
    external fun libcUnixAixPollsetQuery(ps: Int, pollfdQuery: Long): Int

    @JvmStatic
    external fun libcUnixAixPopen(command: Long, mode: Long): Long

    @JvmStatic
    external fun libcUnixAixPosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixFadvise64(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixFallocate(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixFallocate64(fd: Int, offset: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawn(pid: Long, path: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnFileActionsAddclose(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnFileActionsAdddup2(actions: Long, fd: Int, newfd: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnFileActionsAddopen(actions: Long, fd: Int, path: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnFileActionsDestroy(actions: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnFileActionsInit(actions: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrGetflags(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrGetpgroup(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrGetschedpolicy(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrGetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrGetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrSetflags(attr: Long, flags: Short): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrSetpgroup(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrSetschedpolicy(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrSetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnattrSetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixAixPosixSpawnp(pid: Long, file: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixAixPread64(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixAixPreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixAixPtrace64(request: Int, id: Long, addr: Long, data: Int, buff: Long): Int

    @JvmStatic
    external fun libcUnixAixPututline(u: Long): Long

    @JvmStatic
    external fun libcUnixAixPututxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixAixPwrite64(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixAixPwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixAixQuotactl(cmd: Long, special: Int, id: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixAixRand(): Int

    @JvmStatic
    external fun libcUnixAixReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixAixRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcUnixAixRecvmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixAixRecvmsg(sockfd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixAixRegcomp(preg: Long, pattern: Long, cflags: Int): Int

    @JvmStatic
    external fun libcUnixAixRegerror(errcode: Int, preg: Long, errbuf: Long, errbufSize: Long): Long

    @JvmStatic
    external fun libcUnixAixRegexec(preg: Long, input: Long, nmatch: Long, pmatch: Long, eflags: Int): Int

    @JvmStatic
    external fun libcUnixAixRegfree(preg: Long)

    @JvmStatic
    external fun libcUnixAixSbrk(increment: Long): Long

    @JvmStatic
    external fun libcUnixAixSchedGetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixAixSchedGetscheduler(pid: Int): Int

    @JvmStatic
    external fun libcUnixAixSchedGetPriorityMax(policy: Int): Int

    @JvmStatic
    external fun libcUnixAixSchedGetPriorityMin(policy: Int): Int

    @JvmStatic
    external fun libcUnixAixSchedRrGetInterval(pid: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixAixSchedSetparam(pid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixAixSchedSetscheduler(pid: Int, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixAixSctpOptInfo(sd: Int, id: Int, opt: Int, argSize: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixAixSctpPeeloff(s: Int, id: Long): Int

    @JvmStatic
    external fun libcUnixAixSeed48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixAixSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcUnixAixSemClose(sem: Long): Int

    @JvmStatic
    external fun libcUnixAixSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixAixSemGetvalue(sem: Long, sval: Long): Int

    @JvmStatic
    external fun libcUnixAixSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixAixSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixAixSemTimedwait(sem: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixAixSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixAixSemctl(semid: Int, semnum: Int, cmd: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixAixSemget(key: Int, nsems: Int, semflag: Int): Int

    @JvmStatic
    external fun libcUnixAixSemop(semid: Int, sops: Long, nsops: Long): Int

    @JvmStatic
    external fun libcUnixAixSendFile(socket: Long, iobuf: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixAixSendmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixSendmsg(sockfd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixAixSetcontext(ucp: Long): Int

    @JvmStatic
    external fun libcUnixAixSetdomainname(name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixAixSetgroups(ngroups: Int, ptr: Long): Int

    @JvmStatic
    external fun libcUnixAixSetgrent()

    @JvmStatic
    external fun libcUnixAixSethostid(hostid: Int): Int

    @JvmStatic
    external fun libcUnixAixSethostname(name: Long, len: Int): Int

    @JvmStatic
    external fun libcUnixAixSetmntent(filename: Long, ty: Long): Long

    @JvmStatic
    external fun libcUnixAixSetpriority(which: Int, who: Int, priority: Int): Int

    @JvmStatic
    external fun libcUnixAixSetpwent()

    @JvmStatic
    external fun libcUnixAixSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixAixSetrlimit64(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixAixSettimeofday(tv: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixAixSetitimer(which: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixAixSetutent()

    @JvmStatic
    external fun libcUnixAixSetutxent()

    @JvmStatic
    external fun libcUnixAixSigaltstack(ss: Long, oss: Long): Int

    @JvmStatic
    external fun libcUnixAixSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcUnixAixSigtimedwait(set: Long, info: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixAixSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcUnixAixSigwaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixAixShmat(shmid: Int, shmaddr: Long, shmflg: Int): Long

    @JvmStatic
    external fun libcUnixAixShmdt(shmaddr: Long): Int

    @JvmStatic
    external fun libcUnixAixShmctl(shmid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixShmget(key: Int, size: Long, shmflg: Int): Int

    @JvmStatic
    external fun libcUnixAixShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixAixShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixAixSplice(socket1: Int, socket2: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixSrand(seed: Int)

    @JvmStatic
    external fun libcUnixAixSrand48(seed: Long)

    @JvmStatic
    external fun libcUnixAixStat64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixStat64at(dirfd: Int, path: Long, buf: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixAixStatfs(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixStatfs64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixStatvfs64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixAixStatx(path: Long, buf: Long, length: Int, command: Int): Int

    @JvmStatic
    external fun libcUnixAixStrcasecmpL(string1: Long, string2: Long, locale: Long): Int

    @JvmStatic
    external fun libcUnixAixStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixAixStrftime(arg1: Long, arg2: Long, arg3: Long, arg4: Long): Long

    @JvmStatic
    external fun libcUnixAixStrncasecmpL(string1: Long, string2: Long, length: Long, locale: Long): Int

    @JvmStatic
    external fun libcUnixAixStrptime(s: Long, format: Long, tm: Long): Long

    @JvmStatic
    external fun libcUnixAixStrsep(string: Long, delim: Long): Long

    @JvmStatic
    external fun libcUnixAixSwapcontext(uocp: Long, ucp: Long): Int

    @JvmStatic
    external fun libcUnixAixSwapoff(path: Long): Int

    @JvmStatic
    external fun libcUnixAixSwapon(path: Long): Int

    @JvmStatic
    external fun libcUnixAixSync()

    @JvmStatic
    external fun libcUnixAixTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcUnixAixTimerCreate(clockid: Long, sevp: Long, timerid: Long): Int

    @JvmStatic
    external fun libcUnixAixTimerDelete(timerid: Long): Int

    @JvmStatic
    external fun libcUnixAixTimerGetoverrun(timerid: Long): Int

    @JvmStatic
    external fun libcUnixAixTimerGettime(timerid: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixAixTimerSettime(timerid: Long, flags: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixAixTruncate64(path: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixAixUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixAixUpdwtmp(file: Long, u: Long)

    @JvmStatic
    external fun libcUnixAixUselocale(loc: Long): Long

    @JvmStatic
    external fun libcUnixAixUtmpname(file: Long): Int

    @JvmStatic
    external fun libcUnixAixUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixAixWait4(pid: Int, status: Long, options: Int, rusage: Long): Int

    @JvmStatic
    external fun libcUnixAixWaitid(idtype: Int, id: Int, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcUnixAixWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixAixErrno(): Long
}

public actual fun thrKill(id: ThreadT, sig: CInt): CInt =
    UnixAixJniBridge.libcUnixAixThrKill(id.toLong(), sig.toInt()).toCInt()

public actual fun thrSelf(): ThreadT =
    UnixAixJniBridge.libcUnixAixThrSelf().toCUint()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetdetachstate(attr.rawAddress, detachstate.rawAddress).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetinheritsched(attr.rawAddress, inheritsched.rawAddress).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetstackaddr(attr.rawAddress, stackaddr.rawAddress).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetschedpolicy(attr.rawAddress, policy.rawAddress).toCInt()

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetscope(attr.rawAddress, contentionscope.rawAddress).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetguardsize(attr.rawAddress, guardsize.toLong()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetinheritsched(attr.rawAddress, inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetschedpolicy(attr.rawAddress, policy.toInt()).toCInt()

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetscope(attr.rawAddress, contentionscope.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.toLong()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadAttrSetstackaddr(attr.rawAddress, stackaddr.rawAddress).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierattrInit(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierDestroy(barrier.rawAddress).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierInit(barrier.rawAddress, attr.rawAddress, count.toInt()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadBarrierWait(barrier.rawAddress).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    UnixAixJniBridge.libcUnixAixPthreadCancel(thread.toInt()).toCInt()

public actual fun pthreadCleanupPop(execute: CInt) {
    UnixAixJniBridge.libcUnixAixPthreadCleanupPop(execute.toInt())
}

public actual fun pthreadCleanupPush(routine: CFnPtr?, arg: MutPtr) {
    UnixAixJniBridge.libcUnixAixPthreadCleanupPush((routine?.rawAddress ?: 0L), arg.rawAddress)
}

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadCondattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixAixJniBridge.libcUnixAixPthreadCondattrSetclock(attr.rawAddress, clockId.toLong()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadCondattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadCreate(thread.rawAddress, attr.rawAddress, startRoutine.rawAddress, arg.rawAddress).toCInt()

public actual fun pthreadGetconcurrency(): CInt =
    UnixAixJniBridge.libcUnixAixPthreadGetconcurrency().toCInt()

public actual fun pthreadGetcpuclockid(threadId: PthreadT, clockId: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadGetcpuclockid(threadId.toInt(), clockId.rawAddress).toCInt()

public actual fun pthreadGetschedparam(thread: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadGetschedparam(thread.toInt(), policy.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadKill(thread.toInt(), sig.toInt()).toCInt()

public actual fun pthreadMutexattrGetprioceiling(attr: ConstPtr, prioceiling: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrGetprioceiling(attr.rawAddress, prioceiling.rawAddress).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrGetprotocol(attr.rawAddress, protocol.rawAddress).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robust: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrGetrobust(attr.rawAddress, robust.rawAddress).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, type: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrGettype(attr.rawAddress, type.rawAddress).toCInt()

public actual fun pthreadMutexattrSetprioceiling(attr: MutPtr, prioceiling: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrSetprioceiling(attr.rawAddress, prioceiling.toInt()).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrSetprotocol(attr.rawAddress, protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexattrSetrobust(attr.rawAddress, robust.toInt()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexConsistent(mutex.rawAddress).toCInt()

public actual fun pthreadMutexGetprioceiling(mutex: ConstPtr, prioceiling: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexGetprioceiling(mutex.rawAddress, prioceiling.rawAddress).toCInt()

public actual fun pthreadMutexSetprioceiling(mutex: MutPtr, prioceiling: CInt, oldCeiling: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexSetprioceiling(mutex.rawAddress, prioceiling.toInt(), oldCeiling.rawAddress).toCInt()

public actual fun pthreadMutexTimedlock(mutex: MutPtr, abstime: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadMutexTimedlock(mutex.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr?): CInt =
    UnixAixJniBridge.libcUnixAixPthreadOnce(onceControl.rawAddress, (initRoutine?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadRwlockattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadRwlockattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadRwlockTimedrdlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadRwlockTimedrdlock(rwlock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadRwlockTimedwrlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadRwlockTimedwrlock(rwlock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadSetcancelstate(state: CInt, oldstate: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSetcancelstate(state.toInt(), oldstate.rawAddress).toCInt()

public actual fun pthreadSetcanceltype(type: CInt, oldtype: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSetcanceltype(type.toInt(), oldtype.rawAddress).toCInt()

public actual fun pthreadSetconcurrency(newLevel: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSetconcurrency(newLevel.toInt()).toCInt()

public actual fun pthreadSetschedparam(thread: PthreadT, policy: CInt, param: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSetschedparam(thread.toInt(), policy.toInt(), param.rawAddress).toCInt()

public actual fun pthreadSetschedprio(thread: PthreadT, prio: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSetschedprio(thread.toInt(), prio.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSigmask(how.toInt(), set.rawAddress, oset.rawAddress).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPthreadSpinUnlock(lock.rawAddress).toCInt()

public actual fun pthreadTestcancel() {
    UnixAixJniBridge.libcUnixAixPthreadTestcancel()
}

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    UnixAixJniBridge.libcUnixAixIconv(cd.rawAddress, inbuf.rawAddress, inbytesleft.rawAddress, outbuf.rawAddress, outbytesleft.rawAddress).toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    UnixAixJniBridge.libcUnixAixIconvClose(cd.rawAddress).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(UnixAixJniBridge.libcUnixAixIconvOpen(tocode.rawAddress, fromcode.rawAddress))

public actual fun acct(filename: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixAcct(filename.rawAddress).toCInt()

public actual fun aioCancel(fildes: CInt, aiocbp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixAioCancel(fildes.toInt(), aiocbp.rawAddress).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixAioError(aiocbp.rawAddress).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixAioFsync(op.toInt(), aiocbp.rawAddress).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixAioRead(aiocbp.rawAddress).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    UnixAixJniBridge.libcUnixAixAioReturn(aiocbp.rawAddress).toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixAioSuspend(list.rawAddress, nent.toInt(), timeout.rawAddress).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixAioWrite(aiocbp.rawAddress).toCInt()

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixBasename(path.rawAddress))

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixAixJniBridge.libcUnixAixBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixBrk(addr.rawAddress).toCInt()

public actual fun clearenv(): CInt =
    UnixAixJniBridge.libcUnixAixClearenv().toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixClockGetcpuclockid(pid, clkId.rawAddress).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixClockGetres(clkId.toLong(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixClockGettime(clkId.toLong(), tp.rawAddress).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixClockNanosleep(clkId.toLong(), flags.toInt(), rqtp.rawAddress, rmtp.rawAddress).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixClockSettime(clockId.toLong(), tp.rawAddress).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    UnixAixJniBridge.libcUnixAixCreat64(path.rawAddress, mode.toInt()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixCtermid(s.rawAddress))

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixDirfd(dirp.rawAddress).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixDirname(path.rawAddress))

public actual fun drand48(): CDouble =
    UnixAixJniBridge.libcUnixAixDrand48().toCDouble()

public actual fun duplocale(arg1: LocaleT): LocaleT =
    MutPtr(UnixAixJniBridge.libcUnixAixDuplocale(arg1.rawAddress))

public actual fun endgrent() {
    UnixAixJniBridge.libcUnixAixEndgrent()
}

public actual fun endmntent(streamp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixEndmntent(streamp.rawAddress).toCInt()

public actual fun endpwent() {
    UnixAixJniBridge.libcUnixAixEndpwent()
}

public actual fun endutent() {
    UnixAixJniBridge.libcUnixAixEndutent()
}

public actual fun endutxent() {
    UnixAixJniBridge.libcUnixAixEndutxent()
}

public actual fun erand48(xseed: MutPtr): CDouble =
    UnixAixJniBridge.libcUnixAixErand48(xseed.rawAddress).toCDouble()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixFattach(fildes.toInt(), path.rawAddress).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    UnixAixJniBridge.libcUnixAixFdatasync(fd.toInt()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixFexecve(fd.toInt(), argv.rawAddress, envp.rawAddress).toCInt()

public actual fun ffs(value: CInt): CInt =
    UnixAixJniBridge.libcUnixAixFfs(value.toInt()).toCInt()

public actual fun ffsl(value: CLong): CInt =
    UnixAixJniBridge.libcUnixAixFfsl(value.toLong()).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    UnixAixJniBridge.libcUnixAixFfsll(value.toLong()).toCInt()

public actual fun fgetgrent(file: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixFgetgrent(file.rawAddress))

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixFgetpos64(stream.rawAddress, ptr.rawAddress).toCInt()

public actual fun fgetpwent(file: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixFgetpwent(file.rawAddress))

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixFopen64(filename.rawAddress, mode.rawAddress))

public actual fun freelocale(loc: LocaleT) {
    UnixAixJniBridge.libcUnixAixFreelocale(loc.rawAddress)
}

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixFreopen64(filename.rawAddress, mode.rawAddress, file.rawAddress))

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    UnixAixJniBridge.libcUnixAixFseeko64(stream.rawAddress, offset.toLong(), whence.toInt()).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixFsetpos64(stream.rawAddress, ptr.rawAddress).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixFstat64(fildes.toInt(), buf.rawAddress).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixFstatfs(fd.toInt(), buf.rawAddress).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixFstatfs64(fd.toInt(), buf.rawAddress).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixFstatvfs64(fd.toInt(), buf.rawAddress).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    UnixAixJniBridge.libcUnixAixFtello64(stream.rawAddress).toCLonglong()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    UnixAixJniBridge.libcUnixAixFtok(path.rawAddress, id.toInt()).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    UnixAixJniBridge.libcUnixAixFtruncate64(fd.toInt(), length.toLong()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun getcontext(ucp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetcontext(ucp.rawAddress).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    UnixAixJniBridge.libcUnixAixGetdomainname(name.rawAddress, len.toInt()).toCInt()

public actual fun getdtablesize(): CInt =
    UnixAixJniBridge.libcUnixAixGetdtablesize().toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetgrent())

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetgrgid(gid.toInt()))

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetgrnam(name.rawAddress))

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrset(user: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetgrset(user.rawAddress))

public actual fun gethostid(): CLong =
    UnixAixJniBridge.libcUnixAixGethostid().toCLong()

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetmntent(stream.rawAddress))

public actual fun getnameinfo(sa: ConstPtr, salen: SizeT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixGetnameinfo(sa.rawAddress, salen.toLong(), host.rawAddress, hostlen.toLong(), serv.rawAddress, servlen.toLong(), flags.toInt()).toCInt()

public actual fun getpagesize(): CInt =
    UnixAixJniBridge.libcUnixAixGetpagesize().toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetpeereid(socket.toInt(), euid.rawAddress, egid.rawAddress).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    UnixAixJniBridge.libcUnixAixGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetpwent())

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetrlimit64(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGetitimer(which.toInt(), currValue.rawAddress).toCInt()

public actual fun getutent(): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetutent())

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetutid(u.rawAddress))

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetutline(u.rawAddress))

public actual fun getutxent(): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetutxent())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetutxid(ut.rawAddress))

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixGetutxline(ut.rawAddress))

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixGlob(pattern.rawAddress, flags.toInt(), (errfunc?.rawAddress ?: 0L), pglob.rawAddress).toCInt()

public actual fun globfree(pglob: MutPtr) {
    UnixAixJniBridge.libcUnixAixGlobfree(pglob.rawAddress)
}

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixHasmntopt(mnt.rawAddress, opt.rawAddress))

public actual fun hcreate(nelt: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixHcreate(nelt.toLong()).toCInt()

public actual fun hdestroy() {
    UnixAixJniBridge.libcUnixAixHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(UnixAixJniBridge.libcUnixAixHsearch(entryAddr, action.toInt()))
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun ifFreenameindex(ptr: MutPtr) {
    UnixAixJniBridge.libcUnixAixIfFreenameindex(ptr.rawAddress)
}

public actual fun ifNameindex(): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixIfNameindex())

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    UnixAixJniBridge.libcUnixAixInitgroups(name.rawAddress, basegid.toInt()).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    UnixAixJniBridge.libcUnixAixIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun jrand48(xseed: MutPtr): CLong =
    UnixAixJniBridge.libcUnixAixJrand48(xseed.rawAddress).toCLong()

public actual fun lcong48(p: MutPtr) {
    UnixAixJniBridge.libcUnixAixLcong48(p.rawAddress)
}

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixLfind(key.rawAddress, base.rawAddress, nelp.rawAddress, width.toLong(), (compar?.rawAddress ?: 0L)))

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nent: CInt, sevp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixLioListio(mode.toInt(), aiocbList.rawAddress, nent.toInt(), sevp.rawAddress).toCInt()

public actual fun loadquery(flags: CInt, buf: MutPtr, buflen: CUint, vararg variadicArgs: Long): CInt =
    UnixAixJniBridge.libcUnixAixLoadquery(flags.toInt(), buf.rawAddress, buflen.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun lparGetInfo(command: CInt, buf: MutPtr, bufsize: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixLparGetInfo(command.toInt(), buf.rawAddress, bufsize.toLong()).toCInt()

public actual fun lparSetResources(id: CInt, resource: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixLparSetResources(id.toInt(), resource.rawAddress).toCInt()

public actual fun lrand48(): CLong =
    UnixAixJniBridge.libcUnixAixLrand48().toCLong()

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixLsearch(key.rawAddress, base.rawAddress, nelp.rawAddress, width.toLong(), (compar?.rawAddress ?: 0L)))

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    UnixAixJniBridge.libcUnixAixLseek64(fd.toInt(), offset.toLong(), whence.toInt()).toCLonglong()

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixLstat64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun madvise(addr: CaddrT, len: SizeT, advice: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    UnixAixJniBridge.libcUnixAixMakecontext(ucp.rawAddress, func.rawAddress, argc.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        UnixAixJniBridge.libcUnixAixMallinfo(kmRetAddr)
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallopt(param: CInt, value: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMallopt(param.toInt(), value.toInt()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixMemmem(haystack.rawAddress, haystacklen.toLong(), needle.rawAddress, needlelen.toLong()))

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixMemsetS(s.rawAddress, smax.toLong(), c.toInt(), n.toLong()).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixMincore(addr.rawAddress, len.toLong(), vec.rawAddress).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    UnixAixJniBridge.libcUnixAixMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixAixJniBridge.libcUnixAixMknodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), dev.toLong()).toCInt()

public actual fun mount(device: ConstPtr, path: ConstPtr, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMount(device.rawAddress, path.rawAddress, flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    UnixAixJniBridge.libcUnixAixMqClose(mqd.toInt()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixMqGetattr(mqd.toInt(), attr.rawAddress).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixMqNotify(mqd.toInt(), notification.rawAddress).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    UnixAixJniBridge.libcUnixAixMqOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    UnixAixJniBridge.libcUnixAixMqReceive(mqd.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.rawAddress).toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    UnixAixJniBridge.libcUnixAixMqSend(mqd.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixMqSetattr(mqd.toInt(), newattr.rawAddress, oldattr.rawAddress).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    UnixAixJniBridge.libcUnixAixMqTimedreceive(mqd.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.rawAddress, absTimeout.rawAddress).toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixMqTimedsend(mqd.toInt(), msgPtr.rawAddress, msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixMqUnlink(name.rawAddress).toCInt()

public actual fun mrand48(): CLong =
    UnixAixJniBridge.libcUnixAixMrand48().toCLong()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMsgget(key.toInt(), msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    UnixAixJniBridge.libcUnixAixMsgrcv(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMsgsnd(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgflg.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(UnixAixJniBridge.libcUnixAixNewlocale(mask.toInt(), locale.rawAddress, base.rawAddress))

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixNlLanginfo(item.toInt()))

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixNlLanginfoL(item.toInt(), loc.rawAddress))

public actual fun nrand48(xseed: MutPtr): CLong =
    UnixAixJniBridge.libcUnixAixNrand48(xseed.rawAddress).toCLong()

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    UnixAixJniBridge.libcUnixAixOpen64(path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun pollsetCreate(maxfd: CInt): PollsetT =
    UnixAixJniBridge.libcUnixAixPollsetCreate(maxfd.toInt()).toCInt()

public actual fun pollsetCtl(ps: PollsetT, pollctlArray: MutPtr, arrayLength: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPollsetCtl(ps.toInt(), pollctlArray.rawAddress, arrayLength.toInt()).toCInt()

public actual fun pollsetDestroy(ps: PollsetT): CInt =
    UnixAixJniBridge.libcUnixAixPollsetDestroy(ps.toInt()).toCInt()

public actual fun pollsetPoll(ps: PollsetT, polldataArray: MutPtr, arrayLength: CInt, timeout: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPollsetPoll(ps.toInt(), polldataArray.rawAddress, arrayLength.toInt(), timeout.toInt()).toCInt()

public actual fun pollsetQuery(ps: PollsetT, pollfdQuery: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPollsetQuery(ps.toInt(), pollfdQuery.rawAddress).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixPopen(command.rawAddress, mode.rawAddress))

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPosixFadvise64(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    UnixAixJniBridge.libcUnixAixPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    UnixAixJniBridge.libcUnixAixPosixFallocate64(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPosixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawn(pid.rawAddress, path.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnFileActionsAddclose(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnFileActionsAdddup2(actions.rawAddress, fd.toInt(), newfd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnFileActionsAddopen(actions.rawAddress, fd.toInt(), path.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnFileActionsDestroy(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnFileActionsInit(actions.rawAddress).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrDestroy(attr.rawAddress).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrGetflags(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrGetpgroup(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrGetschedpolicy(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrGetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrGetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrInit(attr.rawAddress).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrSetflags(attr.rawAddress, flags.toShort()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrSetpgroup(attr.rawAddress, flags).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrSetschedpolicy(attr.rawAddress, flags.toInt()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrSetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnattrSetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixPosixSpawnp(pid.rawAddress, file.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    UnixAixJniBridge.libcUnixAixPread64(fd.toInt(), buf.rawAddress, count.toLong(), offset.toLong()).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    UnixAixJniBridge.libcUnixAixPreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun ptrace64(request: CInt, id: CLonglong, addr: CLonglong, data: CInt, buff: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixPtrace64(request.toInt(), id.toLong(), addr.toLong(), data.toInt(), buff.rawAddress).toCInt()

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixPututline(u.rawAddress))

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixPututxline(ut.rawAddress))

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    UnixAixJniBridge.libcUnixAixPwrite64(fd.toInt(), buf.rawAddress, count.toLong(), offset.toLong()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    UnixAixJniBridge.libcUnixAixPwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun quotactl(cmd: MutPtr, special: CInt, id: CInt, data: CaddrT): CInt =
    UnixAixJniBridge.libcUnixAixQuotactl(cmd.rawAddress, special.toInt(), id.toInt(), data.rawAddress).toCInt()

public actual fun rand(): CInt =
    UnixAixJniBridge.libcUnixAixRand().toCInt()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixAixJniBridge.libcUnixAixReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    UnixAixJniBridge.libcUnixAixRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixRecvmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt(), timeout.rawAddress).toCInt()

public actual fun recvmsg(sockfd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixAixJniBridge.libcUnixAixRecvmsg(sockfd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixRegcomp(preg.rawAddress, pattern.rawAddress, cflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    UnixAixJniBridge.libcUnixAixRegerror(errcode.toInt(), preg.rawAddress, errbuf.rawAddress, errbufSize.toLong()).toUsize()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixRegexec(preg.rawAddress, input.rawAddress, nmatch.toLong(), pmatch.rawAddress, eflags.toInt()).toCInt()

public actual fun regfree(preg: MutPtr) {
    UnixAixJniBridge.libcUnixAixRegfree(preg.rawAddress)
}

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixSbrk(increment.toLong()))

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSchedGetparam(pid, param.rawAddress).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    UnixAixJniBridge.libcUnixAixSchedGetscheduler(pid).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSchedRrGetInterval(pid, tp.rawAddress).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSchedSetparam(pid, param.rawAddress).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSchedSetscheduler(pid, policy.toInt(), param.rawAddress).toCInt()

public actual fun sctpOptInfo(sd: CInt, id: SctpAssocT, opt: CInt, argSize: MutPtr, size: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSctpOptInfo(sd.toInt(), id.toInt(), opt.toInt(), argSize.rawAddress, size.rawAddress).toCInt()

public actual fun sctpPeeloff(s: CInt, id: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSctpPeeloff(s.toInt(), id.rawAddress).toCInt()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixSeed48(xseed.rawAddress))

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    UnixAixJniBridge.libcUnixAixSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun semClose(sem: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSemClose(sem.rawAddress).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSemDestroy(sem.rawAddress).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSemGetvalue(sem.rawAddress, sval.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixAixJniBridge.libcUnixAixSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSemTimedwait(sem.rawAddress, abstime.rawAddress).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSemUnlink(name.rawAddress).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    UnixAixJniBridge.libcUnixAixSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSemget(key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixSemop(semid.toInt(), sops.rawAddress, nsops.toLong()).toCInt()

public actual fun sendFile(socket: MutPtr, iobuf: MutPtr, flags: CUint): SsizeT =
    UnixAixJniBridge.libcUnixAixSendFile(socket.rawAddress, iobuf.rawAddress, flags.toInt()).toIsize()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSendmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt()).toCInt()

public actual fun sendmsg(sockfd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixAixJniBridge.libcUnixAixSendmsg(sockfd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun setcontext(ucp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSetcontext(ucp.rawAddress).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSetdomainname(name.rawAddress, len.toInt()).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSetgroups(ngroups.toInt(), ptr.rawAddress).toCInt()

public actual fun setgrent() {
    UnixAixJniBridge.libcUnixAixSetgrent()
}

public actual fun sethostid(hostid: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSethostid(hostid.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSethostname(name.rawAddress, len.toInt()).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixSetmntent(filename.rawAddress, ty.rawAddress))

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSetpriority(which.toInt(), who.toInt(), priority.toInt()).toCInt()

public actual fun setpwent() {
    UnixAixJniBridge.libcUnixAixSetpwent()
}

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSetrlimit64(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSettimeofday(tv.rawAddress, tz.rawAddress).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSetitimer(which.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun setutent() {
    UnixAixJniBridge.libcUnixAixSetutent()
}

public actual fun setutxent() {
    UnixAixJniBridge.libcUnixAixSetutxent()
}

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSigaltstack(ss.rawAddress, oss.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSigsuspend(mask.rawAddress).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixSigwaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixShmat(shmid.toInt(), shmaddr.rawAddress, shmflg.toInt()))

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixShmdt(shmaddr.rawAddress).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    UnixAixJniBridge.libcUnixAixShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixAixJniBridge.libcUnixAixShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixShmUnlink(name.rawAddress).toCInt()

public actual fun splice(socket1: CInt, socket2: CInt, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixSplice(socket1.toInt(), socket2.toInt(), flags.toInt()).toCInt()

public actual fun srand(seed: CUint) {
    UnixAixJniBridge.libcUnixAixSrand(seed.toInt())
}

public actual fun srand48(seed: CLong) {
    UnixAixJniBridge.libcUnixAixSrand48(seed.toLong())
}

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixStat64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun stat64at(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    UnixAixJniBridge.libcUnixAixStat64at(dirfd.toInt(), path.rawAddress, buf.rawAddress, flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixStatfs(path.rawAddress, buf.rawAddress).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixStatfs64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixStatvfs64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun statx(path: ConstPtr, buf: MutPtr, length: CInt, command: CInt): CInt =
    UnixAixJniBridge.libcUnixAixStatx(path.rawAddress, buf.rawAddress, length.toInt(), command.toInt()).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    UnixAixJniBridge.libcUnixAixStrcasecmpL(string1.rawAddress, string2.rawAddress, locale.rawAddress).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixAixJniBridge.libcUnixAixStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    UnixAixJniBridge.libcUnixAixStrftime(arg1.rawAddress, arg2.toLong(), arg3.rawAddress, arg4.rawAddress).toUsize()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    UnixAixJniBridge.libcUnixAixStrncasecmpL(string1.rawAddress, string2.rawAddress, length.toLong(), locale.rawAddress).toCInt()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixStrptime(s.rawAddress, format.rawAddress, tm.rawAddress))

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixStrsep(string.rawAddress, delim.rawAddress))

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSwapcontext(uocp.rawAddress, ucp.rawAddress).toCInt()

public actual fun swapoff(path: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSwapoff(path.rawAddress).toCInt()

public actual fun swapon(path: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixSwapon(path.rawAddress).toCInt()

public actual fun sync() {
    UnixAixJniBridge.libcUnixAixSync()
}

public actual fun telldir(dirp: MutPtr): CLong =
    UnixAixJniBridge.libcUnixAixTelldir(dirp.rawAddress).toCLong()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixTimerCreate(clockid.toLong(), sevp.rawAddress, timerid.rawAddress).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    UnixAixJniBridge.libcUnixAixTimerDelete(timerid.toLong()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    UnixAixJniBridge.libcUnixAixTimerGetoverrun(timerid.toLong()).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixTimerGettime(timerid.toLong(), value.rawAddress).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixTimerSettime(timerid.toLong(), flags.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    UnixAixJniBridge.libcUnixAixTruncate64(path.rawAddress, length.toLong()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    UnixAixJniBridge.libcUnixAixUname(buf.rawAddress).toCInt()

public actual fun updwtmp(file: ConstPtr, u: ConstPtr) {
    UnixAixJniBridge.libcUnixAixUpdwtmp(file.rawAddress, u.rawAddress)
}

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(UnixAixJniBridge.libcUnixAixUselocale(loc.rawAddress))

public actual fun utmpname(file: ConstPtr): CInt =
    UnixAixJniBridge.libcUnixAixUtmpname(file.rawAddress).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixAixJniBridge.libcUnixAixUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    UnixAixJniBridge.libcUnixAixWait4(pid, status.rawAddress, options.toInt(), rusage.rawAddress)

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    UnixAixJniBridge.libcUnixAixWaitid(idtype.toInt(), id.toInt(), infop.rawAddress, options.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixAixJniBridge.libcUnixAixWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun errno(): MutPtr =
    MutPtr(UnixAixJniBridge.libcUnixAixErrno())
