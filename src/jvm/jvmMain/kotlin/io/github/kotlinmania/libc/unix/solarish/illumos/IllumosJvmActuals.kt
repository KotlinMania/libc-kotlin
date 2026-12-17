@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.illumos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.solarish.CaddrT
import io.github.kotlinmania.libc.unix.solarish.IdT
import io.github.kotlinmania.libc.unix.solarish.OffT
import io.github.kotlinmania.libc.unix.solarish.PsetidT
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixSolarishIllumosJniBridge {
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
                UnixSolarishIllumosJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixSolarishIllumosEventfd(initval: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosEpollPwait(epfd: Int, events: Long, maxevents: Int, timeout: Int, sigmask: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosEpollCreate(size: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosEpollCreate1(flags: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosEpollWait(epfd: Int, events: Long, maxevents: Int, timeout: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosEpollCtl(epfd: Int, op: Int, fd: Int, event: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosMincore(addr: Long, len: Long, vec: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPsetBindLwp(pset: Int, id: Int, pid: Int, opset: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPsetGetloadavg(pset: Int, load: Long, num: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPthreadAttrGetNp(thread: Int, attr: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPthreadAttrGetstackaddr(attr: Long, stackaddr: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPthreadAttrSetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPthreadAttrSetstackaddr(attr: Long, stackaddr: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPosixFadvise(fd: Int, offset: Long, len: Long, advice: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixSolarishIllumosPwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixSolarishIllumosGetpagesizes2(pagesize: Long, nelem: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(fileActions: Long, fd: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosPtsnameR(fildes: Int, name: Long, namelen: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosSyncfs(fd: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosStrcasecmpL(s1: Long, s2: Long, loc: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosStrncasecmpL(s1: Long, s2: Long, n: Long, loc: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosTimerfdCreate(clockid: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosTimerfdGettime(fd: Int, currValue: Long): Int

    @JvmStatic
    external fun libcUnixSolarishIllumosTimerfdSettime(fd: Int, flags: Int, newValue: Long, oldValue: Long): Int
}

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosEventfd(initval.toInt(), flags.toInt()).toCInt()

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosEpollPwait(epfd.toInt(), events.rawAddress, maxevents.toInt(), timeout.toInt(), sigmask.rawAddress).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosEpollCreate(size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosEpollCreate1(flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosEpollWait(epfd.toInt(), events.rawAddress, maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosMincore(addr.rawAddress, len.toLong(), vec.rawAddress).toCInt()

public actual fun psetBindLwp(pset: PsetidT, id: IdT, pid: PidT, opset: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPsetBindLwp(pset.toInt(), id.toInt(), pid, opset.rawAddress).toCInt()

public actual fun psetGetloadavg(pset: PsetidT, load: MutPtr, num: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPsetGetloadavg(pset.toInt(), load.rawAddress, num.toInt()).toCInt()

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPthreadAttrGetNp(thread.toInt(), attr.rawAddress).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPthreadAttrGetstackaddr(attr.rawAddress, stackaddr.rawAddress).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPthreadAttrSetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.toLong()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPthreadAttrSetstackaddr(attr.rawAddress, stackaddr.rawAddress).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advice.toInt()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun getpagesizes2(pagesize: MutPtr, nelem: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosGetpagesizes2(pagesize.rawAddress, nelem.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(fileActions: MutPtr, fd: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(fileActions.rawAddress, fd.toInt()).toCInt()

public actual fun ptsnameR(fildes: CInt, name: MutPtr, namelen: SizeT): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosPtsnameR(fildes.toInt(), name.rawAddress, namelen.toLong()).toCInt()

public actual fun syncfs(fd: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosSyncfs(fd.toInt()).toCInt()

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosStrcasecmpL(s1.rawAddress, s2.rawAddress, loc.rawAddress).toCInt()

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosStrncasecmpL(s1.rawAddress, s2.rawAddress, n.toLong(), loc.rawAddress).toCInt()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosTimerfdGettime(fd.toInt(), currValue.rawAddress).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    UnixSolarishIllumosJniBridge.libcUnixSolarishIllumosTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress, oldValue.rawAddress).toCInt()
