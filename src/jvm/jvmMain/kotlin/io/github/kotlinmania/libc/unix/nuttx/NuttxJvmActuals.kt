@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixNuttxJniBridge {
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
                UnixNuttxJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixNuttxErrno(): Long

    @JvmStatic
    external fun libcUnixNuttxBind(sockfd: Int, addr: Long, addrlen: Int): Int

    @JvmStatic
    external fun libcUnixNuttxIoctl(fd: Int, request: Int, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long): Int

    @JvmStatic
    external fun libcUnixNuttxDirfd(dirp: Long): Int

    @JvmStatic
    external fun libcUnixNuttxRecvfrom(sockfd: Int, buf: Long, len: Long, flags: Int, srcAddr: Long, addrlen: Long): Int

    @JvmStatic
    external fun libcUnixNuttxPthreadCreate(thread: Long, attr: Long, startRoutine: Long, arg: Long): Int

    @JvmStatic
    external fun libcUnixNuttxClockGettime(clockid: Int, tp: Long): Int

    @JvmStatic
    external fun libcUnixNuttxFutimens(fd: Int, times: Long): Int

    @JvmStatic
    external fun libcUnixNuttxPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcUnixNuttxPthreadSetnameNp(thread: Int, name: Long): Int

    @JvmStatic
    external fun libcUnixNuttxPthreadGetnameNp(thread: Int, name: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixNuttxGetrandom(buf: Long, buflen: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNuttxArc4random(): Int

    @JvmStatic
    external fun libcUnixNuttxArc4randomBuf(bytes: Long, nbytes: Long)
}

public actual fun errno(): MutPtr =
    MutPtr(UnixNuttxJniBridge.libcUnixNuttxErrno())

public actual fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int =
    UnixNuttxJniBridge.libcUnixNuttxBind(sockfd, addr.rawAddress, addrlen.toInt())

public actual fun ioctl(fd: Int, request: Int, vararg variadicArgs: Long): Int =
    UnixNuttxJniBridge.libcUnixNuttxIoctl(fd, request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

public actual fun dirfd(dirp: MutPtr): Int =
    UnixNuttxJniBridge.libcUnixNuttxDirfd(dirp.rawAddress)

public actual fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, srcAddr: MutPtr, addrlen: MutPtr): Int =
    UnixNuttxJniBridge.libcUnixNuttxRecvfrom(sockfd, buf.rawAddress, len.toLong(), flags, srcAddr.rawAddress, addrlen.rawAddress)

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): Int =
    UnixNuttxJniBridge.libcUnixNuttxPthreadCreate(thread.rawAddress, attr.rawAddress, startRoutine.rawAddress, arg.rawAddress)

public actual fun clockGettime(clockid: ClockidT, tp: MutPtr): Int =
    UnixNuttxJniBridge.libcUnixNuttxClockGettime(clockid, tp.rawAddress)

public actual fun futimens(fd: Int, times: ConstPtr): Int =
    UnixNuttxJniBridge.libcUnixNuttxFutimens(fd, times.rawAddress)

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): Int =
    UnixNuttxJniBridge.libcUnixNuttxPthreadCondattrSetclock(attr.rawAddress, clockId)

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): Int =
    UnixNuttxJniBridge.libcUnixNuttxPthreadSetnameNp(thread, name.rawAddress)

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: Usize): Int =
    UnixNuttxJniBridge.libcUnixNuttxPthreadGetnameNp(thread, name.rawAddress, len.toLong())

public actual fun getrandom(buf: MutPtr, buflen: Usize, flags: UInt): Isize =
    UnixNuttxJniBridge.libcUnixNuttxGetrandom(buf.rawAddress, buflen.toLong(), flags.toInt()).toIsize()

public actual fun arc4random(): UInt =
    UnixNuttxJniBridge.libcUnixNuttxArc4random().toUInt()

public actual fun arc4randomBuf(bytes: MutPtr, nbytes: Usize) {
    UnixNuttxJniBridge.libcUnixNuttxArc4randomBuf(bytes.rawAddress, nbytes.toLong())
}
