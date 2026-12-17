@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.dragonfly

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.KeyT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixBsdFreebsdlikeDragonflyJniBridge {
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
                UnixBsdFreebsdlikeDragonflyJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixBsdFreebsdlikeDragonflyErrnoLocation(): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySetgrent()

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyMprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySetutxdb(type: Int, file: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(iocbp: Long, timeout: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyDevnameR(dev: Int, mode: Short, buf: Long, len: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyWaitid(idtype: Int, id: Long, infop: Long, options: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyFreelocale(loc: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyLwpRtprio(function: Int, pid: Int, lwpid: Int, rtp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyStatfs(path: Long, buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyFstatfs(fd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyUname(buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyMemmem(haystack: Long, haystacklen: Long, needle: Long, needlelen: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(lock: Long, pshared: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(lock: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySchedGetaffinity(pid: Int, cpusetsize: Long, mask: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySchedSetaffinity(pid: Int, cpusetsize: Long, mask: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySchedGetcpu(): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySetproctitle(fmt: Long, kmVac: Int, kmVa0: Long, kmVa1: Long, kmVa2: Long, kmVa3: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyShmget(key: Long, size: Long, shmflg: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyShmat(shmid: Int, shmaddr: Long, shmflg: Int): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyShmdt(shmaddr: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyShmctl(shmid: Int, cmd: Int, buf: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyProcctl(idtype: Int, id: Long, cmd: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyUpdwtmpx(file: Long, ut: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyGetlastlogx(fname: Long, uid: Int, ll: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyUpdlastlogx(fname: Long, uid: Int, ll: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyGetutxuser(name: Long, kmRetAddr: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyUtmpxname(file: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflySysCheckpoint(tpe: Int, fd: Int, pid: Int, retval: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyUmtxSleep(ptr: Long, value: Int, timeout: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyUmtxWakeup(ptr: Long, count: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyDirname(path: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyBasename(path: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyGetmntinfo(mntbufp: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyGetmntvinfo(mntbufp: Long, mntvbufp: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyClosefrom(lowfd: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioCancel(fd: Int, aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioError(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioFsync(op: Int, aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioRead(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioReturn(aiocbp: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioSuspend(aiocbList: Long, nitems: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyAioWrite(aiocbp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyLioListio(mode: Int, aiocbList: Long, nitems: Int, sevp: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyReallocf(ptr: Long, size: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyFreezero(ptr: Long, size: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(kvm: Long, map: Long, entry: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(kvm: Long, map: Long, entry: Long): Long
}

public actual fun errnoLocation(): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyErrnoLocation())

public actual fun setgrent() {
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySetgrent()
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyMprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun setutxdb(type: CUint, file: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySetutxdb(type.toInt(), file.rawAddress).toCInt()

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(iocbp.rawAddress, timeout.rawAddress).toCInt()

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: SizeT): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyDevnameR(dev.toInt(), mode.toShort(), buf.rawAddress, len.toLong()))

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyWaitid(idtype.toInt(), id, infop.rawAddress, options.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT) {
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyFreelocale(loc.rawAddress)
}

public actual fun lwpRtprio(function: CInt, pid: PidT, lwpid: LwpidT, rtp: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyLwpRtprio(function.toInt(), pid, lwpid, rtp.rawAddress).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyStatfs(path.rawAddress, buf.rawAddress).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyFstatfs(fd.toInt(), buf.rawAddress).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyUname(buf.rawAddress).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyMemmem(haystack.rawAddress, haystacklen.toLong(), needle.rawAddress, needlelen.toLong()))

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(lock.rawAddress, pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(lock.rawAddress).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(lock.rawAddress).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(lock.rawAddress).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(lock.rawAddress).toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySchedGetaffinity(pid, cpusetsize.toLong(), mask.rawAddress).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, mask: ConstPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySchedSetaffinity(pid, cpusetsize.toLong(), mask.rawAddress).toCInt()

public actual fun schedGetcpu(): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySchedGetcpu().toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySetproctitle(fmt.rawAddress, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyShmget(key.toLong(), size.toLong(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyShmat(shmid.toInt(), shmaddr.rawAddress, shmflg.toInt()))

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyShmdt(shmaddr.rawAddress).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress).toCInt()

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyProcctl(idtype.toInt(), id, cmd.toInt(), data.rawAddress).toCInt()

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyUpdwtmpx(file.rawAddress, ut.rawAddress).toCInt()

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyGetlastlogx(fname.rawAddress, uid.toInt(), ll.rawAddress))

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyUpdlastlogx(fname.rawAddress, uid.toInt(), ll.rawAddress).toCInt()

public actual fun getutxuser(name: ConstPtr): Utmpx {
    val kmRetLayout = Utmpx.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyGetutxuser(name.rawAddress, kmRetAddr)
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun utmpxname(file: ConstPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyUtmpxname(file.rawAddress).toCInt()

public actual fun sysCheckpoint(tpe: CInt, fd: CInt, pid: PidT, retval: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflySysCheckpoint(tpe.toInt(), fd.toInt(), pid, retval.toInt()).toCInt()

public actual fun umtxSleep(ptr: ConstPtr, value: CInt, timeout: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyUmtxSleep(ptr.rawAddress, value.toInt(), timeout.toInt()).toCInt()

public actual fun umtxWakeup(ptr: ConstPtr, count: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyUmtxWakeup(ptr.rawAddress, count.toInt()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyDirname(path.rawAddress))

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyBasename(path.rawAddress))

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyGetmntinfo(mntbufp.rawAddress, flags.toInt()).toCInt()

public actual fun getmntvinfo(mntbufp: MutPtr, mntvbufp: MutPtr, flags: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyGetmntvinfo(mntbufp.rawAddress, mntvbufp.rawAddress, flags.toInt()).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyClosefrom(lowfd.toInt()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioCancel(fd.toInt(), aiocbp.rawAddress).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioError(aiocbp.rawAddress).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioFsync(op.toInt(), aiocbp.rawAddress).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioRead(aiocbp.rawAddress).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioReturn(aiocbp.rawAddress).toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioSuspend(aiocbList.rawAddress, nitems.toInt(), timeout.rawAddress).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyAioWrite(aiocbp.rawAddress).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyLioListio(mode.toInt(), aiocbList.rawAddress, nitems.toInt(), sevp.rawAddress).toCInt()

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyReallocf(ptr.rawAddress, size.toLong()))

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyFreezero(ptr.rawAddress, size.toLong())
}

public actual fun kvmVmMapEntryFirst(kvm: MutPtr, map: VmMapT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(kvm.rawAddress, map.rawAddress, entry.rawAddress))

public actual fun kvmVmMapEntryNext(kvm: MutPtr, map: VmMapEntryT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr(UnixBsdFreebsdlikeDragonflyJniBridge.libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(kvm.rawAddress, map.rawAddress, entry.rawAddress))
