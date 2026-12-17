@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.unistd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object NewQurtUnistdJniBridge {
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
                NewQurtUnistdJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcNewQurtUnistdAccess(pathname: Long, mode: Int): Int

    @JvmStatic
    external fun libcNewQurtUnistdClose(fd: Int): Int

    @JvmStatic
    external fun libcNewQurtUnistdLseek(fd: Int, offset: Long, whence: Int): Long

    @JvmStatic
    external fun libcNewQurtUnistdRead(fd: Int, buf: Long, count: Long): Int

    @JvmStatic
    external fun libcNewQurtUnistdWrite(fd: Int, buf: Long, count: Long): Int

    @JvmStatic
    external fun libcNewQurtUnistdFtruncate(fd: Int, length: Long): Int

    @JvmStatic
    external fun libcNewQurtUnistdUnlink(pathname: Long): Int

    @JvmStatic
    external fun libcNewQurtUnistdGetcwd(buf: Long, size: Long): Long

    @JvmStatic
    external fun libcNewQurtUnistdRmdir(pathname: Long): Int

    @JvmStatic
    external fun libcNewQurtUnistdGetpid(): Int

    @JvmStatic
    external fun libcNewQurtUnistdSleep(seconds: Int): Int

    @JvmStatic
    external fun libcNewQurtUnistdSysconf(name: Int): Long
}

public actual fun access(pathname: ConstPtr, mode: CInt): CInt =
    NewQurtUnistdJniBridge.libcNewQurtUnistdAccess(pathname.rawAddress, mode.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    NewQurtUnistdJniBridge.libcNewQurtUnistdClose(fd.toInt()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    NewQurtUnistdJniBridge.libcNewQurtUnistdLseek(fd.toInt(), offset.toLong(), whence.toInt()).toCLong()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    NewQurtUnistdJniBridge.libcNewQurtUnistdRead(fd.toInt(), buf.rawAddress, count.toLong()).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    NewQurtUnistdJniBridge.libcNewQurtUnistdWrite(fd.toInt(), buf.rawAddress, count.toLong()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    NewQurtUnistdJniBridge.libcNewQurtUnistdFtruncate(fd.toInt(), length.toLong()).toCInt()

public actual fun unlink(pathname: ConstPtr): CInt =
    NewQurtUnistdJniBridge.libcNewQurtUnistdUnlink(pathname.rawAddress).toCInt()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(NewQurtUnistdJniBridge.libcNewQurtUnistdGetcwd(buf.rawAddress, size.toLong()))

public actual fun rmdir(pathname: ConstPtr): CInt =
    NewQurtUnistdJniBridge.libcNewQurtUnistdRmdir(pathname.rawAddress).toCInt()

public actual fun getpid(): PidT =
    NewQurtUnistdJniBridge.libcNewQurtUnistdGetpid().toCInt()

public actual fun sleep(seconds: CUint): CUint =
    NewQurtUnistdJniBridge.libcNewQurtUnistdSleep(seconds.toInt()).toCUint()

public actual fun sysconf(name: CInt): CLong =
    NewQurtUnistdJniBridge.libcNewQurtUnistdSysconf(name.toInt()).toCLong()
