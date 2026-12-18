@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.apple.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object NewCommonPosixPthreadJniBridge {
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
                NewCommonPosixPthreadJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcNewCommonPosixPthreadPthreadAtfork(prepare: Long, parent: Long, child: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrGetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrGetinheritsched(attr: Long, inheritsched: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrGetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrGetschedpolicy(attr: Long, policy: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrGetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrSetguardsize(attr: Long, guardsize: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrSetinheritsched(attr: Long, inheritsched: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrSetschedparam(attr: Long, param: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrSetschedpolicy(attr: Long, policy: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadAttrSetstack(attr: Long, stackaddr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierDestroy(barrier: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierInit(barrier: Long, attr: Long, count: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierWait(barrier: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierattrGetpshared(attr: Long, shared: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierattrInit(attr: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadBarrierattrSetpshared(attr: Long, shared: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadCancel(thread: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadCondattrGetclock(attr: Long, clockId: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadCondattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadCondattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadGetcpuclockid(thread: Long, clkId: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadGetschedparam(native: Long, policy: Long, param: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadKill(thread: Long, sig: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexConsistent(mutex: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexTimedlock(lock: Long, abstime: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexattrGetprotocol(attr: Long, protocol: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexattrGetpshared(attr: Long, pshared: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexattrGetrobust(attr: Long, robustness: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexattrSetprotocol(attr: Long, protocol: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexattrSetpshared(attr: Long, pshared: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadMutexattrSetrobust(attr: Long, robustness: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadRwlockattrGetpshared(attr: Long, value: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadRwlockattrSetpshared(attr: Long, value: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadOnce(control: Long, routine: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSetschedparam(native: Long, policy: Int, param: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSetschedprio(native: Long, priority: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSigmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcNewCommonPosixPthreadPthreadSpinUnlock(lock: Long): Int
}

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAtfork((prepare?.rawAddress ?: 0L), (parent?.rawAddress ?: 0L), (child?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrGetguardsize(attr.rawAddress, guardsize.rawAddress).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrGetinheritsched(attr.rawAddress, inheritsched.rawAddress).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrGetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrGetschedpolicy(attr.rawAddress, policy.rawAddress).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrGetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrSetguardsize(attr.rawAddress, guardsize.toLong()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrSetinheritsched(attr.rawAddress, inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrSetschedparam(attr.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrSetschedpolicy(attr.rawAddress, policy.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadAttrSetstack(attr.rawAddress, stackaddr.rawAddress, stacksize.toLong()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierDestroy(barrier.rawAddress).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierInit(barrier.rawAddress, attr.rawAddress, count.toInt()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierWait(barrier.rawAddress).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierattrGetpshared(attr.rawAddress, shared.rawAddress).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierattrInit(attr.rawAddress).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadBarrierattrSetpshared(attr.rawAddress, shared.toInt()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadCancel(thread.toLong()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadCondattrGetclock(attr.rawAddress, clockId.rawAddress).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadCondattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadCondattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadGetcpuclockid(thread.toLong(), clkId.rawAddress).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadGetschedparam(native.toLong(), policy.rawAddress, param.rawAddress).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadKill(thread.toLong(), sig.toInt()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexConsistent(mutex.rawAddress).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexTimedlock(lock.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexattrGetprotocol(attr.rawAddress, protocol.rawAddress).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexattrGetpshared(attr.rawAddress, pshared.rawAddress).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexattrGetrobust(attr.rawAddress, robustness.rawAddress).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexattrSetprotocol(attr.rawAddress, protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexattrSetpshared(attr.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadMutexattrSetrobust(attr.rawAddress, robustness.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadRwlockattrGetpshared(attr.rawAddress, value.rawAddress).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadRwlockattrSetpshared(attr.rawAddress, value.toInt()).toCInt()

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadOnce(control.rawAddress, routine.rawAddress).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSetschedprio(native.toLong(), priority.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSigmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    NewCommonPosixPthreadJniBridge.libcNewCommonPosixPthreadPthreadSpinUnlock(lock.rawAddress).toCInt()
