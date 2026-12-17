@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ClockidT
import io.github.kotlinmania.libc.new.qurt.PthreadKeyT
import io.github.kotlinmania.libc.new.qurt.PthreadT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object NewQurtPthreadJniBridge {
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
                NewQurtPthreadJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcNewQurtPthreadPthreadCreate(thread: Long, attr: Long, startRoutine: Long, arg: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadJoin(thread: Int, retval: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadDetach(thread: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadExit(retval: Long)

    @JvmStatic
    external fun libcNewQurtPthreadPthreadSelf(): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadEqual(t1: Int, t2: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrInit(attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrSetstacksize(attr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrGetstacksize(attr: Long, stacksize: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrSetdetachstate(attr: Long, detachstate: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrGetdetachstate(attr: Long, detachstate: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexInit(mutex: Long, attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexDestroy(mutex: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexLock(mutex: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexTrylock(mutex: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexUnlock(mutex: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexattrInit(attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexattrSettype(attr: Long, kind: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadMutexattrGettype(attr: Long, kind: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondInit(cond: Long, attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondDestroy(cond: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondWait(cond: Long, mutex: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondTimedwait(cond: Long, mutex: Long, abstime: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondSignal(cond: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondBroadcast(cond: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondattrInit(attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondattrDestroy(attr: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadCondattrSetclock(attr: Long, clockId: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadKeyCreate(key: Long, destructor: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadKeyDelete(key: Int): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadGetspecific(key: Int): Long

    @JvmStatic
    external fun libcNewQurtPthreadPthreadSetspecific(key: Int, value: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadOnce(onceControl: Long, initRoutine: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadGetnameNp(thread: Int, name: Long, len: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrSetaffinityNp(attr: Long, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPthreadAttrGetaffinityNp(attr: Long, cpusetsize: Long, cpuset: Long): Int

    @JvmStatic
    external fun libcNewQurtPthreadPosixMemalign(memptr: Long, alignment: Long, size: Long): Int
}

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCreate(thread.rawAddress, attr.rawAddress, startRoutine.rawAddress, arg.rawAddress).toCInt()

public actual fun pthreadJoin(thread: PthreadT, retval: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadJoin(thread.toInt(), retval.rawAddress).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadDetach(thread.toInt()).toCInt()

public actual fun pthreadExit(retval: MutPtr): Nothing {
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadExit(retval.rawAddress)
    kmAbort()
}

public actual fun pthreadSelf(): PthreadT =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadSelf().toCUint()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadEqual(t1.toInt(), t2.toInt()).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrInit(attr.rawAddress).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrSetstacksize(attr.rawAddress, stacksize.toLong()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrGetstacksize(attr.rawAddress, stacksize.rawAddress).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, detachstate: CInt): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrSetdetachstate(attr.rawAddress, detachstate.toInt()).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrGetdetachstate(attr.rawAddress, detachstate.rawAddress).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexInit(mutex.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexDestroy(mutex.rawAddress).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexLock(mutex.rawAddress).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexTrylock(mutex.rawAddress).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexUnlock(mutex.rawAddress).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexattrInit(attr.rawAddress).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, kind: CInt): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexattrSettype(attr.rawAddress, kind.toInt()).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, kind: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadMutexattrGettype(attr.rawAddress, kind.rawAddress).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondInit(cond.rawAddress, attr.rawAddress).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondDestroy(cond.rawAddress).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondWait(cond.rawAddress, mutex.rawAddress).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondTimedwait(cond.rawAddress, mutex.rawAddress, abstime.rawAddress).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondSignal(cond.rawAddress).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondBroadcast(cond.rawAddress).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondattrInit(attr.rawAddress).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondattrDestroy(attr.rawAddress).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadCondattrSetclock(attr.rawAddress, clockId.toInt()).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, destructor: CFnPtr?): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadKeyCreate(key.rawAddress, (destructor?.rawAddress ?: 0L)).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadKeyDelete(key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadGetspecific(key.toInt()))

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadSetspecific(key.toInt(), value.rawAddress).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadOnce(onceControl.rawAddress, initRoutine.rawAddress).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadGetnameNp(thread.toInt(), name.rawAddress, len.toLong()).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrSetaffinityNp(attr.rawAddress, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun pthreadAttrGetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPthreadAttrGetaffinityNp(attr.rawAddress, cpusetsize.toLong(), cpuset.rawAddress).toCInt()

public actual fun posixMemalign(memptr: MutPtr, alignment: SizeT, size: SizeT): CInt =
    NewQurtPthreadJniBridge.libcNewQurtPthreadPosixMemalign(memptr.rawAddress, alignment.toLong(), size.toLong()).toCInt()
