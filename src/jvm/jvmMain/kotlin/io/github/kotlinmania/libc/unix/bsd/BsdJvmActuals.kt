@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.ModeT
import io.github.kotlinmania.libc.unix.bsd.apple.NlItem
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixBsdJniBridge {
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
                UnixBsdJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixBsdGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixBsdSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixBsdStrerrorR(errnum: Int, buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixBsdAbs(i: Int): Int

    @JvmStatic
    external fun libcUnixBsdLabs(i: Long): Long

    @JvmStatic
    external fun libcUnixBsdRand(): Int

    @JvmStatic
    external fun libcUnixBsdSrand(seed: Int)

    @JvmStatic
    external fun libcUnixBsdGetifaddrs(ifap: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreeifaddrs(ifa: Long)

    @JvmStatic
    external fun libcUnixBsdSetgroups(ngroups: Int, ptr: Long): Int

    @JvmStatic
    external fun libcUnixBsdSetlogin(name: Long): Int

    @JvmStatic
    external fun libcUnixBsdIoctl(fd: Int, request: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixBsdKqueue(): Int

    @JvmStatic
    external fun libcUnixBsdUnmount(target: Long, arg: Int): Int

    @JvmStatic
    external fun libcUnixBsdSyscall(num: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixBsdGetpwent(): Long

    @JvmStatic
    external fun libcUnixBsdSetpwent()

    @JvmStatic
    external fun libcUnixBsdEndpwent()

    @JvmStatic
    external fun libcUnixBsdEndgrent()

    @JvmStatic
    external fun libcUnixBsdGetgrent(): Long

    @JvmStatic
    external fun libcUnixBsdGetprogname(): Long

    @JvmStatic
    external fun libcUnixBsdSetprogname(name: Long)

    @JvmStatic
    external fun libcUnixBsdGetloadavg(loadavg: Long, nelem: Int): Int

    @JvmStatic
    external fun libcUnixBsdIfNameindex(): Long

    @JvmStatic
    external fun libcUnixBsdIfFreenameindex(ptr: Long)

    @JvmStatic
    external fun libcUnixBsdGetpeereid(socket: Int, euid: Long, egid: Long): Int

    @JvmStatic
    external fun libcUnixBsdGlob(pattern: Long, flags: Int, errfunc: Long, pglob: Long): Int

    @JvmStatic
    external fun libcUnixBsdGlobfree(pglob: Long)

    @JvmStatic
    external fun libcUnixBsdPosixMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixBsdShmUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixBsdSeekdir(dirp: Long, loc: Long)

    @JvmStatic
    external fun libcUnixBsdTelldir(dirp: Long): Long

    @JvmStatic
    external fun libcUnixBsdMadvise(addr: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixBsdMsync(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdRecvfrom(socket: Int, buf: Long, len: Long, flags: Int, addr: Long, addrlen: Long): Long

    @JvmStatic
    external fun libcUnixBsdMkstemps(template: Long, suffixlen: Int): Int

    @JvmStatic
    external fun libcUnixBsdFutimes(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixBsdNlLanginfo(item: Int): Long

    @JvmStatic
    external fun libcUnixBsdBind(socket: Int, address: Long, addressLen: Int): Int

    @JvmStatic
    external fun libcUnixBsdWritev(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixBsdReadv(fd: Int, iov: Long, iovcnt: Int): Long

    @JvmStatic
    external fun libcUnixBsdSendmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixBsdRecvmsg(fd: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixBsdSync()

    @JvmStatic
    external fun libcUnixBsdGetgrgidR(gid: Int, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixBsdSigaltstack(ss: Long, oss: Long): Int

    @JvmStatic
    external fun libcUnixBsdSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcUnixBsdSemClose(sem: Long): Int

    @JvmStatic
    external fun libcUnixBsdGetdtablesize(): Int

    @JvmStatic
    external fun libcUnixBsdGetgrnamR(name: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixBsdPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixBsdSemOpen(name: Long, oflag: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixBsdGetgrnam(name: Long): Long

    @JvmStatic
    external fun libcUnixBsdPthreadCancel(thread: Long): Int

    @JvmStatic
    external fun libcUnixBsdPthreadKill(thread: Long, sig: Int): Int

    @JvmStatic
    external fun libcUnixBsdSchedGetPriorityMin(policy: Int): Int

    @JvmStatic
    external fun libcUnixBsdSchedGetPriorityMax(policy: Int): Int

    @JvmStatic
    external fun libcUnixBsdSemUnlink(name: Long): Int

    @JvmStatic
    external fun libcUnixBsdGetpwnamR(name: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixBsdGetpwuidR(uid: Int, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixBsdSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcUnixBsdPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcUnixBsdGetgrgid(gid: Int): Long

    @JvmStatic
    external fun libcUnixBsdPopen(command: Long, mode: Long): Long

    @JvmStatic
    external fun libcUnixBsdFaccessat(dirfd: Int, pathname: Long, mode: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixBsdAcct(filename: Long): Int

    @JvmStatic
    external fun libcUnixBsdWait4(pid: Int, status: Long, options: Int, rusage: Long): Int

    @JvmStatic
    external fun libcUnixBsdGetitimer(which: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixBsdSetitimer(which: Int, newValue: Long, oldValue: Long): Int

    @JvmStatic
    external fun libcUnixBsdRegcomp(preg: Long, pattern: Long, cflags: Int): Int

    @JvmStatic
    external fun libcUnixBsdRegexec(preg: Long, input: Long, nmatch: Long, pmatch: Long, eflags: Int): Int

    @JvmStatic
    external fun libcUnixBsdRegerror(errcode: Int, preg: Long, errbuf: Long, errbufSize: Long): Long

    @JvmStatic
    external fun libcUnixBsdRegfree(preg: Long)

    @JvmStatic
    external fun libcUnixBsdArc4random(): Int

    @JvmStatic
    external fun libcUnixBsdArc4randomBuf(buf: Long, size: Long)

    @JvmStatic
    external fun libcUnixBsdArc4randomUniform(l: Int): Int

    @JvmStatic
    external fun libcUnixBsdDrand48(): Double

    @JvmStatic
    external fun libcUnixBsdErand48(xseed: Long): Double

    @JvmStatic
    external fun libcUnixBsdLrand48(): Long

    @JvmStatic
    external fun libcUnixBsdNrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixBsdMrand48(): Long

    @JvmStatic
    external fun libcUnixBsdJrand48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixBsdSrand48(seed: Long)

    @JvmStatic
    external fun libcUnixBsdSeed48(xseed: Long): Long

    @JvmStatic
    external fun libcUnixBsdLcong48(p: Long)

    @JvmStatic
    external fun libcUnixBsdGetoptLong(argc: Int, argv: Long, optstring: Long, longopts: Long, longindex: Long): Int

    @JvmStatic
    external fun libcUnixBsdStrftime(buf: Long, maxsize: Long, format: Long, timeptr: Long): Long

    @JvmStatic
    external fun libcUnixBsdStrftimeL(buf: Long, maxsize: Long, format: Long, timeptr: Long, locale: Long): Long

    @JvmStatic
    external fun libcUnixBsdDevname(dev: Int, modeT: Short): Long

    @JvmStatic
    external fun libcUnixBsdIssetugid(): Int
}

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    UnixBsdJniBridge.libcUnixBsdStrerrorR(errnum.toInt(), buf.rawAddress, buflen.toLong()).toCInt()

public actual fun abs(i: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    UnixBsdJniBridge.libcUnixBsdLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    UnixBsdJniBridge.libcUnixBsdRand().toCInt()

public actual fun srand(seed: CUint) {
    UnixBsdJniBridge.libcUnixBsdSrand(seed.toInt())
}

public actual fun getifaddrs(ifap: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetifaddrs(ifap.rawAddress).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    UnixBsdJniBridge.libcUnixBsdFreeifaddrs(ifa.rawAddress)
}

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSetgroups(ngroups.toInt(), ptr.rawAddress).toCInt()

public actual fun setlogin(name: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSetlogin(name.rawAddress).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    UnixBsdJniBridge.libcUnixBsdIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun kqueue(): CInt =
    UnixBsdJniBridge.libcUnixBsdKqueue().toCInt()

public actual fun unmount(target: ConstPtr, arg: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdUnmount(target.rawAddress, arg.toInt()).toCInt()

public actual fun syscall(num: CInt, vararg variadicArgs: Long): CInt =
    UnixBsdJniBridge.libcUnixBsdSyscall(num.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdGetpwent())

public actual fun setpwent() {
    UnixBsdJniBridge.libcUnixBsdSetpwent()
}

public actual fun endpwent() {
    UnixBsdJniBridge.libcUnixBsdEndpwent()
}

public actual fun endgrent() {
    UnixBsdJniBridge.libcUnixBsdEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdGetgrent())

public actual fun getprogname(): ConstPtr =
    ConstPtr(UnixBsdJniBridge.libcUnixBsdGetprogname())

public actual fun setprogname(name: ConstPtr) {
    UnixBsdJniBridge.libcUnixBsdSetprogname(name.rawAddress)
}

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdGetloadavg(loadavg.rawAddress, nelem.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdIfNameindex())

public actual fun ifFreenameindex(ptr: MutPtr) {
    UnixBsdJniBridge.libcUnixBsdIfFreenameindex(ptr.rawAddress)
}

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetpeereid(socket.toInt(), euid.rawAddress, egid.rawAddress).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGlob(pattern.rawAddress, flags.toInt(), (errfunc?.rawAddress ?: 0L), pglob.rawAddress).toCInt()

public actual fun globfree(pglob: MutPtr) {
    UnixBsdJniBridge.libcUnixBsdGlobfree(pglob.rawAddress)
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdPosixMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdShmUnlink(name.rawAddress).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    UnixBsdJniBridge.libcUnixBsdSeekdir(dirp.rawAddress, loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    UnixBsdJniBridge.libcUnixBsdTelldir(dirp.rawAddress).toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdMadvise(addr.rawAddress, len.toLong(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdMsync(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    UnixBsdJniBridge.libcUnixBsdRecvfrom(socket.toInt(), buf.rawAddress, len.toLong(), flags.toInt(), addr.rawAddress, addrlen.rawAddress).toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdMkstemps(template.rawAddress, suffixlen.toInt()).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdFutimes(fd.toInt(), times.rawAddress).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdNlLanginfo(item.toInt()))

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    UnixBsdJniBridge.libcUnixBsdBind(socket.toInt(), address.rawAddress, addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixBsdJniBridge.libcUnixBsdWritev(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    UnixBsdJniBridge.libcUnixBsdReadv(fd.toInt(), iov.rawAddress, iovcnt.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixBsdJniBridge.libcUnixBsdSendmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixBsdJniBridge.libcUnixBsdRecvmsg(fd.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun sync() {
    UnixBsdJniBridge.libcUnixBsdSync()
}

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetgrgidR(gid.toInt(), grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSigaltstack(ss.rawAddress, oss.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSigsuspend(mask.rawAddress).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSemClose(sem.rawAddress).toCInt()

public actual fun getdtablesize(): CInt =
    UnixBsdJniBridge.libcUnixBsdGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetgrnamR(name.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdSemOpen(name.rawAddress, oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L))

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdGetgrnam(name.rawAddress))

public actual fun pthreadCancel(thread: PthreadT): CInt =
    UnixBsdJniBridge.libcUnixBsdPthreadCancel(thread.toLong()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdPthreadKill(thread.toLong(), sig.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSemUnlink(name.rawAddress).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetpwnamR(name.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetpwuidR(uid.toInt(), pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    UnixBsdJniBridge.libcUnixBsdPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdGetgrgid(gid.toInt()))

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdPopen(command.rawAddress, mode.rawAddress))

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdFaccessat(dirfd.toInt(), pathname.rawAddress, mode.toInt(), flags.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdAcct(filename.rawAddress).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    UnixBsdJniBridge.libcUnixBsdWait4(pid, status.rawAddress, options.toInt(), rusage.rawAddress)

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetitimer(which.toInt(), currValue.rawAddress).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdSetitimer(which.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdRegcomp(preg.rawAddress, pattern.rawAddress, cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    UnixBsdJniBridge.libcUnixBsdRegexec(preg.rawAddress, input.rawAddress, nmatch.toLong(), pmatch.rawAddress, eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    UnixBsdJniBridge.libcUnixBsdRegerror(errcode.toInt(), preg.rawAddress, errbuf.rawAddress, errbufSize.toLong()).toUsize()

public actual fun regfree(preg: MutPtr) {
    UnixBsdJniBridge.libcUnixBsdRegfree(preg.rawAddress)
}

public actual fun arc4random(): UInt =
    UnixBsdJniBridge.libcUnixBsdArc4random().toUInt()

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    UnixBsdJniBridge.libcUnixBsdArc4randomBuf(buf.rawAddress, size.toLong())
}

public actual fun arc4randomUniform(l: UInt): UInt =
    UnixBsdJniBridge.libcUnixBsdArc4randomUniform(l.toInt()).toUInt()

public actual fun drand48(): CDouble =
    UnixBsdJniBridge.libcUnixBsdDrand48().toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    UnixBsdJniBridge.libcUnixBsdErand48(xseed.rawAddress).toCDouble()

public actual fun lrand48(): CLong =
    UnixBsdJniBridge.libcUnixBsdLrand48().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    UnixBsdJniBridge.libcUnixBsdNrand48(xseed.rawAddress).toCLong()

public actual fun mrand48(): CLong =
    UnixBsdJniBridge.libcUnixBsdMrand48().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    UnixBsdJniBridge.libcUnixBsdJrand48(xseed.rawAddress).toCLong()

public actual fun srand48(seed: CLong) {
    UnixBsdJniBridge.libcUnixBsdSrand48(seed.toLong())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdSeed48(xseed.rawAddress))

public actual fun lcong48(p: MutPtr) {
    UnixBsdJniBridge.libcUnixBsdLcong48(p.rawAddress)
}

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    UnixBsdJniBridge.libcUnixBsdGetoptLong(argc.toInt(), argv.rawAddress, optstring.rawAddress, longopts.rawAddress, longindex.rawAddress).toCInt()

public actual fun strftime(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    UnixBsdJniBridge.libcUnixBsdStrftime(buf.rawAddress, maxsize.toLong(), format.rawAddress, timeptr.rawAddress).toUsize()

public actual fun strftimeL(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, locale: LocaleT): SizeT =
    UnixBsdJniBridge.libcUnixBsdStrftimeL(buf.rawAddress, maxsize.toLong(), format.rawAddress, timeptr.rawAddress, locale.rawAddress).toUsize()

public actual fun devname(dev: DevT, modeT: ModeT): MutPtr =
    MutPtr(UnixBsdJniBridge.libcUnixBsdDevname(dev, modeT.toShort()))

public actual fun issetugid(): CInt =
    UnixBsdJniBridge.libcUnixBsdIssetugid().toCInt()
