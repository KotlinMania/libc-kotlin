@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.MqdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private object UnixLinuxlikeLinuxGnuJniBridge {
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
                UnixLinuxlikeLinuxGnuJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixLinuxlikeLinuxGnuFgetspentR(fp: Long, spbuf: Long, buf: Long, buflen: Long, spbufp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSgetspentR(s: Long, spbuf: Long, buf: Long, buflen: Long, spbufp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetspentR(spbuf: Long, buf: Long, buflen: Long, spbufp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuQsortR(base: Long, num: Long, size: Long, compar: Long, arg: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSendmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuRecvmmsg(sockfd: Int, msgvec: Long, vlen: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetrlimit64(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSetrlimit64(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPrlimit(pid: Int, resource: Int, newLimit: Long, oldLimit: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPrlimit64(pid: Int, resource: Int, newLimit: Long, oldLimit: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuUtmpname(file: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuUtmpxname(file: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetutxent(): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetutxid(ut: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetutxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPututxline(ut: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSetutxent()

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuEndutxent()

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetpt(): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallopt(param: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetentropy(buf: Long, buflen: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetrandom(buf: Long, buflen: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetauxval(type: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuAdjtimex(buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuNtpAdjtime(buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuNtpGettime(buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuClockAdjtime(clkId: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuFanotifyMark(fd: Int, flags: Int, mask: Long, dirfd: Int, path: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPreadv2(fd: Int, iov: Long, iovcnt: Int, offset: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPwritev2(fd: Int, iov: Long, iovcnt: Int, offset: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPreadv64v2(fd: Int, iov: Long, iovcnt: Int, offset: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPwritev64v2(fd: Int, iov: Long, iovcnt: Int, offset: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuRenameat2(olddirfd: Int, oldpath: Long, newdirfd: Int, newpath: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuExplicitBzero(s: Long, len: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuReallocarray(ptr: Long, nmemb: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuCtermid(s: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuBacktrace(buf: Long, sz: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuBacktraceSymbols(buffer: Long, len: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(buffer: Long, len: Int, fd: Int)

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGlob64(pattern: Long, flags: Int, errfunc: Long, pglob: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGlobfree64(pglob: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPtrace(request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(attr: Long, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(attr: Long, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetpriority(which: Int, who: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSetpriority(which: Int, who: Int, prio: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(attr: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(attr: Long, value: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadSigqueue(thread: Long, sig: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(thread: Long, retval: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(thread: Long, retval: Long, abstime: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallinfo(kmRetAddr: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallinfo2(kmRetAddr: Long)

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallocStats()

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallocInfo(options: Int, stream: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallocUsableSize(ptr: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetpwentR(pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetgrentR(grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuFgetpwentR(stream: Long, pwd: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuFgetgrentR(stream: Long, grp: Long, buf: Long, buflen: Long, result: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPutpwent(p: Long, stream: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPutgrent(grp: Long, stream: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuSethostid(hostid: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMemfdCreate(name: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMlock2(addr: Long, len: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuEuidaccess(pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuEaccess(pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuAsctimeR(tm: Long, buf: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuCtimeR(timep: Long, buf: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuDirname(path: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPosixBasename(path: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGnuBasename(path: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuDlmopen(lmid: Long, filename: Long, flag: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuDlinfo(handle: Long, request: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuDladdr1(addr: Long, info: Long, extraInfo: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuDlvsym(handle: Long, symbol: Long, version: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMallocTrim(pad: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGnuGetLibcRelease(): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGnuGetLibcVersion(): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(actions: Long, path: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(actions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(actions: Long, from: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(actions: Long, tcfd: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuGetmntentR(stream: Long, mntbuf: Long, buf: Long, buflen: Int): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuExecveat(dirfd: Int, pathname: Long, argv: Long, envp: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuCloseRange(first: Int, last: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMqNotify(mqdes: Int, sevp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuEpollPwait2(epfd: Int, events: Long, maxevents: Int, timeout: Long, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuMempcpy(dest: Long, src: Long, n: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeLinuxGnuTgkill(tgid: Int, tid: Int, sig: Int): Int
}

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuFgetspentR(fp.rawAddress, spbuf.rawAddress, buf.rawAddress, buflen.toLong(), spbufp.rawAddress).toCInt()

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSgetspentR(s.rawAddress, spbuf.rawAddress, buf.rawAddress, buflen.toLong(), spbufp.rawAddress).toCInt()

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetspentR(spbuf.rawAddress, buf.rawAddress, buflen.toLong(), spbufp.rawAddress).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuQsortR(base.rawAddress, num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L), arg.rawAddress)
}

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSendmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuRecvmmsg(sockfd.toInt(), msgvec.rawAddress, vlen.toInt(), flags.toInt(), timeout.rawAddress).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetrlimit64(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSetrlimit64(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun prlimit(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPrlimit(pid, resource.toInt(), newLimit.rawAddress, oldLimit.rawAddress).toCInt()

public actual fun prlimit64(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPrlimit64(pid, resource.toInt(), newLimit.rawAddress, oldLimit.rawAddress).toCInt()

public actual fun utmpname(file: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuUtmpname(file.rawAddress).toCInt()

public actual fun utmpxname(file: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuUtmpxname(file.rawAddress).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetutxent())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetutxid(ut.rawAddress))

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetutxline(ut.rawAddress))

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPututxline(ut.rawAddress))

public actual fun setutxent() {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSetutxent()
}

public actual fun endutxent() {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuEndutxent()
}

public actual fun getpt(): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetpt().toCInt()

public actual fun mallopt(param: CInt, value: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallopt(param.toInt(), value.toInt()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetentropy(buf.rawAddress, buflen.toLong()).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetrandom(buf.rawAddress, buflen.toLong(), flags.toInt()).toIsize()

public actual fun getauxval(type: CUlong): CUlong =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetauxval(type.toLong()).toCUlong()

public actual fun adjtimex(buf: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuAdjtimex(buf.rawAddress).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuNtpAdjtime(buf.rawAddress).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuNtpGettime(buf.rawAddress).toCInt()

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuClockAdjtime(clkId.toInt(), buf.rawAddress).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong(), dirfd.toInt(), path.rawAddress).toCInt()

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPreadv2(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset, flags.toInt()).toIsize()

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPwritev2(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset, flags.toInt()).toIsize()

public actual fun preadv64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPreadv64v2(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset, flags.toInt()).toIsize()

public actual fun pwritev64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPwritev64v2(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset, flags.toInt()).toIsize()

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuRenameat2(olddirfd.toInt(), oldpath.rawAddress, newdirfd.toInt(), newpath.rawAddress, flags.toInt()).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuExplicitBzero(s.rawAddress, len.toLong())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuReallocarray(ptr.rawAddress, nmemb.toLong(), size.toLong()))

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuCtermid(s.rawAddress))

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuBacktrace(buf.rawAddress, sz.toInt()).toCInt()

public actual fun backtraceSymbols(buffer: ConstPtr, len: CInt): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuBacktraceSymbols(buffer.rawAddress, len.toInt()))

public actual fun backtraceSymbolsFd(buffer: ConstPtr, len: CInt, fd: CInt) {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(buffer.rawAddress, len.toInt(), fd.toInt())
}

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGlob64(pattern.rawAddress, flags.toInt(), (errfunc?.rawAddress ?: 0L), pglob.rawAddress).toCInt()

public actual fun globfree64(pglob: MutPtr) {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGlobfree64(pglob.rawAddress)
}

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

public actual fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(attr.rawAddress, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(attr.rawAddress, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(attr.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(attr.rawAddress, value.toInt()).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadSigqueue(thread.toLong(), sig.toInt(), valueAddr).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(thread.toLong(), retval.rawAddress).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(thread.toLong(), retval.rawAddress, abstime.rawAddress).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallinfo(kmRetAddr)
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallinfo2(): Mallinfo2 {
    val kmRetLayout = Mallinfo2.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallinfo2(kmRetAddr)
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocStats() {
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallocStats()
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallocInfo(options.toInt(), stream.rawAddress).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallocUsableSize(ptr.rawAddress).toUsize()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetpwentR(pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetgrentR(grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuFgetpwentR(stream.rawAddress, pwd.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuFgetgrentR(stream.rawAddress, grp.rawAddress, buf.rawAddress, buflen.toLong(), result.rawAddress).toCInt()

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPutpwent(p.rawAddress, stream.rawAddress).toCInt()

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPutgrent(grp.rawAddress, stream.rawAddress).toCInt()

public actual fun sethostid(hostid: CLong): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuSethostid(hostid.toLong()).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMemfdCreate(name.rawAddress, flags.toInt()).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMlock2(addr.rawAddress, len.toLong(), flags.toInt()).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuEuidaccess(pathname.rawAddress, mode.toInt()).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuEaccess(pathname.rawAddress, mode.toInt()).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuAsctimeR(tm.rawAddress, buf.rawAddress))

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuCtimeR(timep.rawAddress, buf.rawAddress))

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuDirname(path.rawAddress))

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPosixBasename(path.rawAddress))

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGnuBasename(path.rawAddress))

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuDlmopen(lmid.toLong(), filename.rawAddress, flag.toInt()))

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuDlinfo(handle.rawAddress, request.toInt(), info.rawAddress).toCInt()

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuDladdr1(addr.rawAddress, info.rawAddress, extraInfo.rawAddress, flags.toInt()).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuDlvsym(handle.rawAddress, symbol.rawAddress, version.rawAddress))

public actual fun mallocTrim(pad: SizeT): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMallocTrim(pad.toLong()).toCInt()

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGnuGetLibcRelease())

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGnuGetLibcVersion())

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(actions.rawAddress, path.rawAddress).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(actions.rawAddress, fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(actions.rawAddress, from.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(actions.rawAddress, tcfd.toInt()).toCInt()

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuGetmntentR(stream.rawAddress, mntbuf.rawAddress, buf.rawAddress, buflen.toInt()))

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuExecveat(dirfd.toInt(), pathname.rawAddress, argv.rawAddress, envp.rawAddress, flags.toInt()).toCInt()

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuCloseRange(first.toInt(), last.toInt(), flags.toInt()).toCInt()

public actual fun mqNotify(mqdes: MqdT, sevp: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMqNotify(mqdes.toInt(), sevp.rawAddress).toCInt()

public actual fun epollPwait2(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuEpollPwait2(epfd.toInt(), events.rawAddress, maxevents.toInt(), timeout.rawAddress, sigmask.rawAddress).toCInt()

public actual fun mempcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuMempcpy(dest.rawAddress, src.rawAddress, n.toLong()))

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    UnixLinuxlikeLinuxGnuJniBridge.libcUnixLinuxlikeLinuxGnuTgkill(tgid, tid, sig.toInt()).toCInt()
