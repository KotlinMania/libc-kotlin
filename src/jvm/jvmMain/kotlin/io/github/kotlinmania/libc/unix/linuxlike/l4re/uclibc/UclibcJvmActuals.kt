@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.l4re.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixLinuxlikeL4reUclibcJniBridge {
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
                UnixLinuxlikeL4reUclibcJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixLinuxlikeL4reUclibcGettimeofday(tp: Long, tz: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(attr: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(attr: Long, value: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcOpenpty(amaster: Long, aslave: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcGetnameinfo(sa: Long, salen: Int, host: Long, hostlen: Int, serv: Long, servlen: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcPwritev(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcPreadv(fd: Int, iov: Long, iovcnt: Int, offset: Long): Long

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcGetrlimit64(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcSetrlimit64(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcGetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcSetrlimit(resource: Int, rlim: Long): Int

    @JvmStatic
    external fun libcUnixLinuxlikeL4reUclibcGetauxval(type: Long): Long
}

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcGettimeofday(tp.rawAddress, tz.rawAddress).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(attr.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(attr.rawAddress, value.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcOpenpty(amaster.rawAddress, aslave.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcGetnameinfo(sa.rawAddress, salen.toInt(), host.rawAddress, hostlen.toInt(), serv.rawAddress, servlen.toInt(), flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcPwritev(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcPreadv(fd.toInt(), iov.rawAddress, iovcnt.toInt(), offset).toIsize()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcGetrlimit64(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcSetrlimit64(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcGetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcSetrlimit(resource.toInt(), rlim.rawAddress).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    UnixLinuxlikeL4reUclibcJniBridge.libcUnixLinuxlikeL4reUclibcGetauxval(type.toLong()).toCUlong()
