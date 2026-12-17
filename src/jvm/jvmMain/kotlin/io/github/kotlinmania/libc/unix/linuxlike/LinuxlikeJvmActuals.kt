@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixLinuxlikeJniBridge {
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
                UnixLinuxlikeJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixLinuxlikeIoctl(fd: Int, request: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLibcCurrentSigrtmax(): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLibcCurrentSigrtmin(): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSemDestroy(sem: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSemInit(sem: Long, pshared: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFdatasync(fd: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeMincore(addr: Long, len: Long, vec: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeClockGetres(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeClockGettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeClockSettime(clkId: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeClockGetcpuclockid(pid: Int, clkId: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeGetitimer(which: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSetitimer(which: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeMemalign(align: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeSetgroups(ngroups: Long, ptr: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikePipe2(fds: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeStatfs(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFstatfs(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeMemrchr(cx: Long, c: Int, n: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikePosixFadvise(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeUtimensat(dirfd: Int, path: Long, times: Long, flag: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeDuplocale(base: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeFreelocale(loc: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeNewlocale(mask: Int, locale: Long, base: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeUselocale(loc: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeMknodat(dirfd: Int, pathname: Long, mode: Int, dev: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikePtsnameR(fd: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeClearenv(): Int

    @JvmStatic
    external fun libcUnixLinuxlikeWaitid(idtype: Int, id: Int, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeGetresuid(ruid: Long, euid: Long, suid: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeGetresgid(rgid: Long, egid: Long, sgid: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeAcct(filename: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeBrk(addr: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSbrk(increment: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeVfork(): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSetresgid(rgid: Int, egid: Int, sgid: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSetresuid(ruid: Int, euid: Int, suid: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeWait4(pid: Int, status: Long, options: Int, rusage: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLoginTty(fd: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeExecvpe(file: Long, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFexecve(fd: Int, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeGetifaddrs(ifap: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFreeifaddrs(ifa: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeSendmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeRecvmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeStrchrnul(s: Long, c: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeStrftime(s: Long, max: Long, format: Long, tm: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeStrftimeL(s: Long, max: Long, format: Long, tm: Long, locale: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeStrptime(s: Long, format: Long, tm: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeMkostemp(template: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeMkostemps(template: Long, suffixlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeGetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeSetdomainname(name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeIfNameindex(): Long

    @JvmStatic
    external fun libcUnixLinuxlikeIfFreenameindex(ptr: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFstatfs64(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeStatvfs64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFstatvfs64(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeStatfs64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeCreat64(path: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFstat64(fildes: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFstatat64(dirfd: Int, pathname: Long, buf: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeFtruncate64(fd: Int, length: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLseek64(fd: Int, offset: Long, whence: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLstat64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeMmap64(addr: Long, len: Long, prot: Int, flags: Int, fd: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeOpen64(path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeOpenat64(fd: Int, path: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikePosixFadvise64(fd: Int, offset: Long, len: Long, advise: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikePread64(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikePwrite64(fd: Int, buf: Long, count: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeReaddir64(dirp: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeReaddir64R(dirp: Long, entry: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeStat64(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeTruncate64(path: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikePreadv64(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikePwritev64(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeForkpty(amaster: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeStatx(dirfd: Int, pathname: Long, flags: Int, mask: Int, statxbuf: Long): Int
}

public actual fun ioctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun libcCurrentSigrtmax(): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeLibcCurrentSigrtmax().toCInt()

public actual fun libcCurrentSigrtmin(): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeLibcCurrentSigrtmin().toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSemDestroy(sem.rawAddress).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSemInit(sem.rawAddress, pshared.toInt(), value.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFdatasync(fd.toInt()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeMincore(addr.rawAddress, len.toLong(), vec.rawAddress).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeClockGetres(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeClockGettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeClockSettime(clkId.toInt(), tp.rawAddress).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeClockGetcpuclockid(pid, clkId.rawAddress).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetitimer(which.toInt(), currValue.rawAddress).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSetitimer(which.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeDirfd(dirp.rawAddress).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeMemalign(align.toLong(), size.toLong()))

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSetgroups(ngroups.toLong(), ptr.rawAddress).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePipe2(fds.rawAddress, flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStatfs(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFstatfs(fd.toInt(), buf.rawAddress).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeMemrchr(cx.rawAddress, c.toInt(), n.toLong()))

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFutimens(fd.toInt(), times.rawAddress).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeUtimensat(dirfd.toInt(), path.rawAddress, times.rawAddress, flag.toInt()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeDuplocale(base.rawAddress))

public actual fun freelocale(loc: LocaleT) {
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFreelocale(loc.rawAddress)
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeNewlocale(mask.toInt(), locale.rawAddress, base.rawAddress))

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeUselocale(loc.rawAddress))

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeMknodat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), dev.toLong()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePtsnameR(fd.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun clearenv(): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeClearenv().toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeWaitid(idtype.toInt(), id.toInt(), infop.rawAddress, options.toInt()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetresuid(ruid.rawAddress, euid.rawAddress, suid.rawAddress).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetresgid(rgid.rawAddress, egid.rawAddress, sgid.rawAddress).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeAcct(filename.rawAddress).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeBrk(addr.rawAddress).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeSbrk(increment.toLong()))

public actual fun vfork(): PidT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeVfork()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeWait4(pid, status.rawAddress, options.toInt(), rusage.rawAddress)

public actual fun loginTty(fd: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeLoginTty(fd.toInt()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeExecvpe(file.rawAddress, argv.rawAddress, envp.rawAddress).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFexecve(fd.toInt(), argv.rawAddress, envp.rawAddress).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetifaddrs(ifap.rawAddress).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFreeifaddrs(ifa.rawAddress)
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSendmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeRecvmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun uname(buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeUname(buf.rawAddress).toCInt()

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeStrchrnul(s.rawAddress, c.toInt()))

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStrftime(s.rawAddress, max.toLong(), format.rawAddress, tm.rawAddress).toUsize()

public actual fun strftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStrftimeL(s.rawAddress, max.toLong(), format.rawAddress, tm.rawAddress, locale.rawAddress).toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeStrptime(s.rawAddress, format.rawAddress, tm.rawAddress))

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeMkostemp(template.rawAddress, flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeMkostemps(template.rawAddress, suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeSetdomainname(name.rawAddress, len.toLong()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeIfNameindex())

public actual fun ifFreenameindex(ptr: MutPtr) {
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeIfFreenameindex(ptr.rawAddress)
}

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFstatfs64(fd.toInt(), buf.rawAddress).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStatvfs64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFstatvfs64(fd.toInt(), buf.rawAddress).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStatfs64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeCreat64(path.rawAddress, mode.toInt()).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFstat64(fildes.toInt(), buf.rawAddress).toCInt()

public actual fun fstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFstatat64(dirfd.toInt(), pathname.rawAddress, buf.rawAddress, flags.toInt()).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeFtruncate64(fd.toInt(), length).toCInt()

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeLseek64(fd.toInt(), offset, whence.toInt())

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeLstat64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeMmap64(addr.rawAddress, len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset))

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeOpen64(path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun openat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeOpenat64(fd.toInt(), path.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePosixFadvise64(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePread64(fd.toInt(), buf.rawAddress, count.toLong(), offset).toIsize()

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePwrite64(fd.toInt(), buf.rawAddress, count.toLong(), offset).toIsize()

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeJniBridge.libcUnixLinuxlikeReaddir64(dirp.rawAddress))

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeReaddir64R(dirp.rawAddress, entry.rawAddress, result.rawAddress).toCInt()

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStat64(path.rawAddress, buf.rawAddress).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeTruncate64(path.rawAddress, length).toCInt()

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePreadv64(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikePwritev64(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeForkpty(amaster.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress)

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    UnixLinuxlikeJniBridge.libcUnixLinuxlikeStatx(dirfd.toInt(), pathname.rawAddress, flags.toInt(), mask.toInt(), statxbuf.rawAddress).toCInt()
