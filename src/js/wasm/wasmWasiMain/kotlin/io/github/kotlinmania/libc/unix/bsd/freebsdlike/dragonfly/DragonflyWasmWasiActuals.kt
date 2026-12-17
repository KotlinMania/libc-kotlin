@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyErrnoLocation")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySetgrent")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySetgrent()

public actual fun setgrent() {
    wasiLibcUnixBsdFreebsdlikeDragonflySetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyMprotect")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySetutxdb")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySetutxdb(p0: Int, p1: Int): Int

public actual fun setutxdb(type: CUint, file: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflySetutxdb(type.toInt(), file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioWaitcomplete")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(p0: Int, p1: Int): Int

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(iocbp.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyDevnameR")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyDevnameR(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyDevnameR(dev.toInt(), mode.toInt(), buf.rawAddress.toInt(), len.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyWaitid")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyWaitid(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyWaitid(idtype.toInt(), id, infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyFreelocale")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixBsdFreebsdlikeDragonflyFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyLwpRtprio")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyLwpRtprio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lwpRtprio(function: CInt, pid: PidT, lwpid: LwpidT, rtp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyLwpRtprio(function.toInt(), pid, lwpid, rtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyStatfs")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyFstatfs")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyUname")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyMemmem")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyPthreadSpinInit")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyPthreadSpinLock")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySchedGetaffinity")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflySchedGetaffinity(pid, cpusetsize.toLong(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySchedSetaffinity")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, mask: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflySchedSetaffinity(pid, cpusetsize.toLong(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySchedGetcpu")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySchedGetcpu(): Int

public actual fun schedGetcpu(): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflySchedGetcpu().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySetproctitle")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySetproctitle(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long)

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixBsdFreebsdlikeDragonflySetproctitle(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyShmget")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyShmget(p0: Long, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyShmget(key.toLong(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyShmat")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyShmdt")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyShmctl")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyProcctl")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyProcctl(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyProcctl(idtype.toInt(), id, cmd.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyUpdwtmpx")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyUpdwtmpx(p0: Int, p1: Int): Int

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyUpdwtmpx(file.rawAddress.toInt(), ut.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyGetlastlogx")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyGetlastlogx(p0: Int, p1: Int, p2: Int): Int

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyGetlastlogx(fname.rawAddress.toInt(), uid.toInt(), ll.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyUpdlastlogx")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyUpdlastlogx(p0: Int, p1: Int, p2: Int): Int

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyUpdlastlogx(fname.rawAddress.toInt(), uid.toInt(), ll.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyGetutxuser")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyGetutxuser(p0: Int, p1: Int)

public actual fun getutxuser(name: ConstPtr): Utmpx {
    val kmRetLayout = Utmpx.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixBsdFreebsdlikeDragonflyGetutxuser(name.rawAddress.toInt(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyUtmpxname")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflySysCheckpoint")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflySysCheckpoint(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sysCheckpoint(tpe: CInt, fd: CInt, pid: PidT, retval: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflySysCheckpoint(tpe.toInt(), fd.toInt(), pid, retval.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyUmtxSleep")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyUmtxSleep(p0: Int, p1: Int, p2: Int): Int

public actual fun umtxSleep(ptr: ConstPtr, value: CInt, timeout: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyUmtxSleep(ptr.rawAddress.toInt(), value.toInt(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyUmtxWakeup")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyUmtxWakeup(p0: Int, p1: Int): Int

public actual fun umtxWakeup(ptr: ConstPtr, count: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyUmtxWakeup(ptr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyDirname")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyBasename")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyBasename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyGetmntinfo")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyGetmntinfo(p0: Int, p1: Int): Int

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyGetmntinfo(mntbufp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyGetmntvinfo")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyGetmntvinfo(p0: Int, p1: Int, p2: Int): Int

public actual fun getmntvinfo(mntbufp: MutPtr, mntvbufp: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyGetmntvinfo(mntbufp.rawAddress.toInt(), mntvbufp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyClosefrom")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyClosefrom(p0: Int): Int

public actual fun closefrom(lowfd: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyClosefrom(lowfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioCancel")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioError")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioFsync")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioRead")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioReturn")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioSuspend")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyAioWrite")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyLioListio")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDragonflyLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyReallocf")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyReallocf(p0: Int, p1: Long): Int

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyReallocf(ptr.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyFreezero")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyFreezero(p0: Int, p1: Long)

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    wasiLibcUnixBsdFreebsdlikeDragonflyFreezero(ptr.rawAddress.toInt(), size.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(p0: Int, p1: Int, p2: Int): Int

public actual fun kvmVmMapEntryFirst(kvm: MutPtr, map: VmMapT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(kvm.rawAddress.toInt(), map.rawAddress.toInt(), entry.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext")
private external fun wasiLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(p0: Int, p1: Int, p2: Int): Int

public actual fun kvmVmMapEntryNext(kvm: MutPtr, map: VmMapEntryT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(kvm.rawAddress.toInt(), map.rawAddress.toInt(), entry.rawAddress.toInt()).toUInt().toLong())
