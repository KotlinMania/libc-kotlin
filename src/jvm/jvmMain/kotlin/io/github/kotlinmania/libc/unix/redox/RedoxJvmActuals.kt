@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.redox

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixRedoxJniBridge {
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
                UnixRedoxJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixRedoxErrnoLocation(): Long

    @JvmStatic
    external fun libcUnixRedoxStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixRedoxDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPipe2(fds: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxGetdtablesize(): Int

    @JvmStatic
    external fun libcUnixRedoxGetresgid(rgid: Long, egid: Long, sgid: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetresuid(ruid: Long, euid: Long, suid: Long): Int

    @JvmStatic
    external fun libcUnixRedoxSetresgid(rgid: Int, egid: Int, sgid: Int): Int

    @JvmStatic
    external fun libcUnixRedoxSetresuid(ruid: Int, euid: Int, suid: Int): Int

    @JvmStatic
    external fun libcUnixRedoxGetgrent(): Long

    @JvmStatic
    external fun libcUnixRedoxSetgrent()

    @JvmStatic
    external fun libcUnixRedoxEndgrent()

    @JvmStatic
    external fun libcUnixRedoxGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcUnixRedoxGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcUnixRedoxGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetgrouplist(user: Long, group: Int, groups: Long, ngroups: Long): Int

    @JvmStatic
    external fun libcUnixRedoxMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixRedoxGetnameinfo(addr: Long, addrlen: Int, host: Long, hostlen: Int, serv: Long, servlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPthreadCreate(tid: Long, attr: Long, start: Long, arg: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcUnixRedoxOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetpwent(): Long

    @JvmStatic
    external fun libcUnixRedoxSetpwent()

    @JvmStatic
    external fun libcUnixRedoxEndpwent()

    @JvmStatic
    external fun libcUnixRedoxGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPthreadCancel(thread: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPthreadKill(thread: Long, sig: Int): Int

    @JvmStatic
    external fun libcUnixRedoxSigtimedwait(set: Long, sig: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixRedoxSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetsubopt(optionp: Long, tokens: Long, valuep: Long): Int

    @JvmStatic
    external fun libcUnixRedoxMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxReallocarray(ptr: Long, nmemb: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixRedoxRenameat2(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxExplicitBzero(p: Long, len: Long)

    @JvmStatic
    external fun libcUnixRedoxStrlcat(dst: Long, src: Long, siz: Long): Long

    @JvmStatic
    external fun libcUnixRedoxStrlcpy(dst: Long, src: Long, siz: Long): Long

    @JvmStatic
    external fun libcUnixRedoxEpollCreate(size: Int): Int

    @JvmStatic
    external fun libcUnixRedoxEpollCreate1(flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxEpollWait(epfd: Int, events: Long, maxevents: Int, timeout: Int): Int

    @JvmStatic
    external fun libcUnixRedoxEpollCtl(epfd: Int, op: Int, fd: Int, event: Long): Int

    @JvmStatic
    external fun libcUnixRedoxIoctl(fd: Int, request: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixRedoxMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixRedoxMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixRedoxMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixRedoxShmOpen(name: Long, oflag: Int, mode: Int): Int

    @JvmStatic
    external fun libcUnixRedoxShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixRedoxSetpriority(which: Int, who: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixRedoxGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixRedoxSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixRedoxCmsgData(cmsg: Long): Long

    @JvmStatic
    external fun libcUnixRedoxCmsgFirsthdr(mhdr: Long): Long

    @JvmStatic
    external fun libcUnixRedoxCmsgNxthdr(mhdr: Long, cmsg: Long): Long

    @JvmStatic
    external fun libcUnixRedoxBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixRedoxRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcUnixRedoxRecvmsg(socket: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixRedoxSendmsg(socket: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixRedoxFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixRedoxPreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixRedoxPwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixRedoxReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixRedoxWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixRedoxUname(utsname: Long): Int

    @JvmStatic
    external fun libcUnixRedoxGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixRedoxClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixRedoxStrftime(s: Long, max: Long, format: Long, tm: Long): Long

    @JvmStatic
    external fun libcUnixRedoxLoginTty(fd: Int): Int
}

public actual fun errnoLocation(): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxErrnoLocation())

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxDirfd(dirp.rawAddress).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPipe2(fds.rawAddress, flags.toInt()).toCInt()

public actual fun getdtablesize(): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetdtablesize().toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetresgid(rgid.rawAddress, egid.rawAddress, sgid.rawAddress).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetresuid(ruid.rawAddress, euid.rawAddress, suid.rawAddress).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxGetgrent())

public actual fun setgrent() {
    UnixRedoxJniBridge.libcUnixRedoxSetgrent()
}

public actual fun endgrent() {
    UnixRedoxJniBridge.libcUnixRedoxEndgrent()
}

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxGetgrgid(gid.toInt()))

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxGetgrnam(name.rawAddress))

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetgrouplist(user.rawAddress, group.toInt(), groups.rawAddress, ngroups.rawAddress).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxMemalign(align.toLong(), size.toLong()))

public actual fun getnameinfo(addr: ConstPtr, addrlen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetnameinfo(addr.rawAddress, addrlen.toInt(), host.rawAddress, hostlen.toInt(), serv.rawAddress, servlen.toInt(), flags.toInt()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadCreate(tid: MutPtr, attr: ConstPtr, start: CFnPtr, arg: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPthreadCreate(tid.rawAddress, attr.rawAddress, start.rawAddress, arg.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxGetpwent())

public actual fun setpwent() {
    UnixRedoxJniBridge.libcUnixRedoxSetpwent()
}

public actual fun endpwent() {
    UnixRedoxJniBridge.libcUnixRedoxEndpwent()
}

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPthreadCancel(thread.rawAddress).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxPthreadKill(thread.rawAddress, sig.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, sig: MutPtr, timeout: ConstPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxSigtimedwait(set.rawAddress, sig.rawAddress, timeout.rawAddress).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun getsubopt(optionp: MutPtr, tokens: ConstPtr, valuep: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetsubopt(optionp.rawAddress, tokens.rawAddress, valuep.rawAddress).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxReallocarray(ptr.rawAddress, nmemb.toLong(), size.toLong()))

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    UnixRedoxJniBridge.libcUnixRedoxRenameat2(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress, flags.toInt()).toCInt()

public actual fun explicitBzero(p: MutPtr, len: SizeT) {
    UnixRedoxJniBridge.libcUnixRedoxExplicitBzero(p.rawAddress, len.toLong())
}

public actual fun strlcat(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    UnixRedoxJniBridge.libcUnixRedoxStrlcat(dst.rawAddress, src.rawAddress, siz.toLong()).toUsize()

public actual fun strlcpy(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    UnixRedoxJniBridge.libcUnixRedoxStrlcpy(dst.rawAddress, src.rawAddress, siz.toLong()).toUsize()

public actual fun epollCreate(size: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxEpollCreate(size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxEpollCreate1(flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxEpollWait(epfd.toInt(), events.rawAddress, maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    UnixRedoxJniBridge.libcUnixRedoxIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxShmOpen(name.rawAddress, oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxShmUnlink(name.rawAddress).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun cmsgData(cmsg: ConstPtr): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxCmsgData(cmsg.rawAddress))

public actual fun cmsgFirsthdr(mhdr: ConstPtr): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxCmsgFirsthdr(mhdr.rawAddress))

public actual fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr =
    MutPtr(UnixRedoxJniBridge.libcUnixRedoxCmsgNxthdr(mhdr.rawAddress, cmsg.rawAddress))

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixRedoxJniBridge.libcUnixRedoxBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun recvmsg(socket: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxRecvmsg(socket.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun sendmsg(socket: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxSendmsg(socket.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxPreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxPwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixRedoxJniBridge.libcUnixRedoxWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun uname(utsname: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxUname(utsname.rawAddress).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixRedoxJniBridge.libcUnixRedoxClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    UnixRedoxJniBridge.libcUnixRedoxStrftime(s.rawAddress, max.toLong(), format.rawAddress, tm.rawAddress).toUsize()

public actual fun loginTty(fd: CInt): CInt =
    UnixRedoxJniBridge.libcUnixRedoxLoginTty(fd.toInt()).toCInt()
