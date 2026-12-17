@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.IdtypeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.DevT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixBsdNetbsdlikeJniBridge {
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
                UnixBsdNetbsdlikeJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixBsdNetbsdlikeSetgrent()

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeDaemon(nochdir: Int, noclose: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeAccept4(s: Int, addr: Long, addrlen: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeMincore(addr: Long, len: Long, vec: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeClockGetres(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeClockSettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeErrno(): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeLoginTty(fd: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSetpriority(which: Int, who: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeMknodat(dirfd: Int, pathname: Long, mode: Int, dev: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeMkfifoat(dirfd: Int, pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSemTimedwait(sem: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSemGetvalue(sem: Long, sval: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSethostname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadSpinUnlock(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadSetschedparam(native: Long, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePthreadGetschedparam(native: Long, policy: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePipe2(fds: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePpoll(fds: Long, nfds: Int, ts: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeGetgrouplist(name: Long, basegid: Int, groups: Long, ngroups: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeInitgroups(name: Long, basegid: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeGetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeShmget(key: Long, size: Long, shmflg: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeShmat(shmid: Int, shmaddr: Long, shmflg: Int): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeShmdt(shmaddr: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeShmctl(shmid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeExecvpe(file: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeWaitid(idtype: Int, id: Int, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawn(pid: Long, path: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnp(pid: Long, file: Long, fileActions: Long, attrp: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrInit(attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(attr: Long, default: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrGetflags(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrSetflags(attr: Long, flags: Short): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(attr: Long, flags: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(attr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnFileActionsInit(actions: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(actions: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(actions: Long, fd: Int, path: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(actions: Long, fd: Int, newfd: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeReallocarray(ptr: Long, nmemb: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeGethostid(): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSethostid(hostid: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeFtok(path: Long, id: Int): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeDirname(path: Long): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeBasename(path: Long): Long

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeGetentropy(buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeSendmmsg(sockfd: Int, mmsg: Long, vlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeRecvmmsg(sockfd: Int, mmsg: Long, vlen: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixBsdNetbsdlikeClosefrom(lowfd: Int): Int
}

public actual fun setgrent() {
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSetgrent()
}

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSemDestroy(sem.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeAccept4(s.toInt(), addr.rawAddress, addrlen.rawAddress, flags.toInt()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeMincore(addr.rawAddress, len.toLong(), vec.rawAddress).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeClockGetres(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeClockSettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeErrno())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeFdatasync(fd.toInt()).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeLoginTty(fd.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeMknodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), dev).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress, mode.toInt()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSemTimedwait(sem.rawAddress, abstime.rawAddress).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSemGetvalue(sem.rawAddress, sval.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSethostname(name.rawAddress, len.toLong()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadSpinUnlock(lock.rawAddress).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePthreadGetschedparam(native.toLong(), policy.rawAddress, param.rawAddress).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePipe2(fds.rawAddress, flags.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePpoll(fds.rawAddress, nfds.toInt(), ts.rawAddress, sigmask.rawAddress).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeGetgrouplist(name.rawAddress, basegid.toInt(), groups.rawAddress, ngroups.rawAddress).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeInitgroups(name.rawAddress, basegid.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeGetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeUname(buf.rawAddress).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeShmget(key.toLong(), size.toLong(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeShmat(shmid.toInt(), shmaddr.rawAddress, shmflg.toInt()))

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeShmdt(shmaddr.rawAddress).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeExecvpe(file.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeWaitid(idtype.toInt(), id.toInt(), infop.rawAddress, options.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawn(pid.rawAddress, path.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnp(pid.rawAddress, file.rawAddress, fileActions.rawAddress, attrp.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrInit(attr.rawAddress).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrDestroy(attr.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(attr.rawAddress, default.rawAddress).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrGetflags(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrSetflags(attr.rawAddress, flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(attr.rawAddress, flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress, flags.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress, flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnFileActionsInit(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(actions.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(actions.rawAddress, fd.toInt(), path.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress, fd.toInt(), newfd.toInt()).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeReallocarray(ptr.rawAddress, nmemb.toLong(), size.toLong()))

public actual fun gethostid(): CLong =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeGethostid().toCLong()

public actual fun sethostid(hostid: CLong): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSethostid(hostid.toLong()).toCInt()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeFtok(path.rawAddress, id.toInt()).toCLong()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeDirname(path.rawAddress))

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeBasename(path.rawAddress))

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeGetentropy(buf.rawAddress, buflen.toLong()).toCInt()

public actual fun sendmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeSendmmsg(sockfd.toInt(), mmsg.rawAddress, vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeRecvmmsg(sockfd.toInt(), mmsg.rawAddress, vlen.toInt(), flags.toInt(), timeout.rawAddress).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    UnixBsdNetbsdlikeJniBridge.libcUnixBsdNetbsdlikeClosefrom(lowfd.toInt()).toCInt()
