@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetgrent")
private external fun wasiLibcUnixLinuxlikeAndroidSetgrent()

public actual fun setgrent() {
    wasiLibcUnixLinuxlikeAndroidSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEndgrent")
private external fun wasiLibcUnixLinuxlikeAndroidEndgrent()

public actual fun endgrent() {
    wasiLibcUnixLinuxlikeAndroidEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetgrent")
private external fun wasiLibcUnixLinuxlikeAndroidGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetrlimit64")
private external fun wasiLibcUnixLinuxlikeAndroidGetrlimit64(p0: Int, p1: Int): Int

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetrlimit64")
private external fun wasiLibcUnixLinuxlikeAndroidSetrlimit64(p0: Int, p1: Int): Int

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetrlimit")
private external fun wasiLibcUnixLinuxlikeAndroidGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetrlimit")
private external fun wasiLibcUnixLinuxlikeAndroidSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPrlimit")
private external fun wasiLibcUnixLinuxlikeAndroidPrlimit(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidPrlimit(pid, resource.toInt(), newLimit.rawAddress.toInt(), oldLimit.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPrlimit64")
private external fun wasiLibcUnixLinuxlikeAndroidPrlimit64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun prlimit64(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidPrlimit64(pid, resource.toInt(), newLimit.rawAddress.toInt(), oldLimit.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidStrerrorR")
private external fun wasiLibcUnixLinuxlikeAndroidStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikeAndroidStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGettimeofday")
private external fun wasiLibcUnixLinuxlikeAndroidGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMlock2")
private external fun wasiLibcUnixLinuxlikeAndroidMlock2(p0: Int, p1: Long, p2: Int): Int

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidMlock2(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMadvise")
private external fun wasiLibcUnixLinuxlikeAndroidMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMsync")
private external fun wasiLibcUnixLinuxlikeAndroidMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMprotect")
private external fun wasiLibcUnixLinuxlikeAndroidMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetnameinfo")
private external fun wasiLibcUnixLinuxlikeAndroidGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toLong(), serv.rawAddress.toInt(), servlen.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPreadv")
private external fun wasiLibcUnixLinuxlikeAndroidPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidPreadv(fd.toInt(), iov.rawAddress.toInt(), count.toInt(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPwritev")
private external fun wasiLibcUnixLinuxlikeAndroidPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidPwritev(fd.toInt(), iov.rawAddress.toInt(), count.toInt(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidProcessVmReadv")
private external fun wasiLibcUnixLinuxlikeAndroidProcessVmReadv(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long, p5: Long): Long

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    wasiLibcUnixLinuxlikeAndroidProcessVmReadv(pid, localIov.rawAddress.toInt(), localIovCount.toLong(), remoteIov.rawAddress.toInt(), remoteIovCount.toLong(), flags.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidProcessVmWritev")
private external fun wasiLibcUnixLinuxlikeAndroidProcessVmWritev(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long, p5: Long): Long

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    wasiLibcUnixLinuxlikeAndroidProcessVmWritev(pid, localIov.rawAddress.toInt(), localIovCount.toLong(), remoteIov.rawAddress.toInt(), remoteIovCount.toLong(), flags.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPtrace")
private external fun wasiLibcUnixLinuxlikeAndroidPtrace(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    wasiLibcUnixLinuxlikeAndroidPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetpriority")
private external fun wasiLibcUnixLinuxlikeAndroidGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixLinuxlikeAndroidGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetpriority")
private external fun wasiLibcUnixLinuxlikeAndroidSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedCpualloc")
private external fun wasiLibcUnixLinuxlikeAndroidSchedCpualloc(p0: Long): Int

public actual fun schedCpualloc(count: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidSchedCpualloc(count.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedCpufree")
private external fun wasiLibcUnixLinuxlikeAndroidSchedCpufree(p0: Int)

public actual fun schedCpufree(set: MutPtr) {
    wasiLibcUnixLinuxlikeAndroidSchedCpufree(set.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedCpucount")
private external fun wasiLibcUnixLinuxlikeAndroidSchedCpucount(p0: Long, p1: Int): Int

public actual fun schedCpucount(setsize: SizeT, set: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedCpucount(setsize.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedGetcpu")
private external fun wasiLibcUnixLinuxlikeAndroidSchedGetcpu(): Int

public actual fun schedGetcpu(): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedGetcpu().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMallinfo")
private external fun wasiLibcUnixLinuxlikeAndroidMallinfo(p0: Int)

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixLinuxlikeAndroidMallinfo(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMallocInfo")
private external fun wasiLibcUnixLinuxlikeAndroidMallocInfo(p0: Int, p1: Int): Int

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidMallocInfo(options.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMallocUsableSize")
private external fun wasiLibcUnixLinuxlikeAndroidMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    wasiLibcUnixLinuxlikeAndroidMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidUtmpname")
private external fun wasiLibcUnixLinuxlikeAndroidUtmpname(p0: Int): Int

public actual fun utmpname(name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidUtmpname(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetutent")
private external fun wasiLibcUnixLinuxlikeAndroidSetutent()

public actual fun setutent() {
    wasiLibcUnixLinuxlikeAndroidSetutent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetutent")
private external fun wasiLibcUnixLinuxlikeAndroidGetutent(): Int

public actual fun getutent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidGetutent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSeekdir")
private external fun wasiLibcUnixLinuxlikeAndroidSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixLinuxlikeAndroidSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidTelldir")
private external fun wasiLibcUnixLinuxlikeAndroidTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixLinuxlikeAndroidTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFallocate")
private external fun wasiLibcUnixLinuxlikeAndroidFallocate(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixLinuxlikeAndroidFallocate(fd.toInt(), mode.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFallocate64")
private external fun wasiLibcUnixLinuxlikeAndroidFallocate64(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixLinuxlikeAndroidFallocate64(fd.toInt(), mode.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPosixFallocate")
private external fun wasiLibcUnixLinuxlikeAndroidPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixLinuxlikeAndroidPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPosixFallocate64")
private external fun wasiLibcUnixLinuxlikeAndroidPosixFallocate64(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixLinuxlikeAndroidPosixFallocate64(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetxattr")
private external fun wasiLibcUnixLinuxlikeAndroidGetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidGetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidLgetxattr")
private external fun wasiLibcUnixLinuxlikeAndroidLgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidLgetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFgetxattr")
private external fun wasiLibcUnixLinuxlikeAndroidFgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidFgetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetxattr")
private external fun wasiLibcUnixLinuxlikeAndroidSetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidLsetxattr")
private external fun wasiLibcUnixLinuxlikeAndroidLsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidLsetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFsetxattr")
private external fun wasiLibcUnixLinuxlikeAndroidFsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidFsetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidListxattr")
private external fun wasiLibcUnixLinuxlikeAndroidListxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidListxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidLlistxattr")
private external fun wasiLibcUnixLinuxlikeAndroidLlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidLlistxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFlistxattr")
private external fun wasiLibcUnixLinuxlikeAndroidFlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidFlistxattr(filedes.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidRemovexattr")
private external fun wasiLibcUnixLinuxlikeAndroidRemovexattr(p0: Int, p1: Int): Int

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidRemovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidLremovexattr")
private external fun wasiLibcUnixLinuxlikeAndroidLremovexattr(p0: Int, p1: Int): Int

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidLremovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFremovexattr")
private external fun wasiLibcUnixLinuxlikeAndroidFremovexattr(p0: Int, p1: Int): Int

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidFremovexattr(filedes.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSignalfd")
private external fun wasiLibcUnixLinuxlikeAndroidSignalfd(p0: Int, p1: Int, p2: Int): Int

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSignalfd(fd.toInt(), mask.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidTimerfdCreate")
private external fun wasiLibcUnixLinuxlikeAndroidTimerfdCreate(p0: Int, p1: Int): Int

public actual fun timerfdCreate(clock: ClockidT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidTimerfdCreate(clock.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidTimerfdGettime")
private external fun wasiLibcUnixLinuxlikeAndroidTimerfdGettime(p0: Int, p1: Int): Int

public actual fun timerfdGettime(fd: CInt, currentValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidTimerfdGettime(fd.toInt(), currentValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidTimerfdSettime")
private external fun wasiLibcUnixLinuxlikeAndroidTimerfdSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSyscall")
private external fun wasiLibcUnixLinuxlikeAndroidSyscall(p0: Long, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    wasiLibcUnixLinuxlikeAndroidSyscall(num.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedGetaffinity")
private external fun wasiLibcUnixLinuxlikeAndroidSchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedGetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedSetaffinity")
private external fun wasiLibcUnixLinuxlikeAndroidSchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedSetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEpollCreate")
private external fun wasiLibcUnixLinuxlikeAndroidEpollCreate(p0: Int): Int

public actual fun epollCreate(size: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidEpollCreate(size.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEpollCreate1")
private external fun wasiLibcUnixLinuxlikeAndroidEpollCreate1(p0: Int): Int

public actual fun epollCreate1(flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidEpollCreate1(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEpollWait")
private external fun wasiLibcUnixLinuxlikeAndroidEpollWait(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidEpollWait(epfd.toInt(), events.rawAddress.toInt(), maxevents.toInt(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEpollCtl")
private external fun wasiLibcUnixLinuxlikeAndroidEpollCtl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidUnshare")
private external fun wasiLibcUnixLinuxlikeAndroidUnshare(p0: Int): Int

public actual fun unshare(flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidUnshare(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidUmount")
private external fun wasiLibcUnixLinuxlikeAndroidUmount(p0: Int): Int

public actual fun umount(target: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidUmount(target.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedGetPriorityMax")
private external fun wasiLibcUnixLinuxlikeAndroidSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidTee")
private external fun wasiLibcUnixLinuxlikeAndroidTee(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeAndroidTee(fdIn.toInt(), fdOut.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSettimeofday")
private external fun wasiLibcUnixLinuxlikeAndroidSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSplice")
private external fun wasiLibcUnixLinuxlikeAndroidSplice(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Long

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeAndroidSplice(fdIn.toInt(), offIn.rawAddress.toInt(), fdOut.toInt(), offOut.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEventfd")
private external fun wasiLibcUnixLinuxlikeAndroidEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidEventfd(initval.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEventfdRead")
private external fun wasiLibcUnixLinuxlikeAndroidEventfdRead(p0: Int, p1: Int): Int

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidEventfdRead(fd.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidEventfdWrite")
private external fun wasiLibcUnixLinuxlikeAndroidEventfdWrite(p0: Int, p1: Long): Int

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    wasiLibcUnixLinuxlikeAndroidEventfdWrite(fd.toInt(), value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedRrGetInterval")
private external fun wasiLibcUnixLinuxlikeAndroidSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedRrGetInterval(pid, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSemTimedwait")
private external fun wasiLibcUnixLinuxlikeAndroidSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSemGetvalue")
private external fun wasiLibcUnixLinuxlikeAndroidSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedSetparam")
private external fun wasiLibcUnixLinuxlikeAndroidSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetns")
private external fun wasiLibcUnixLinuxlikeAndroidSetns(p0: Int, p1: Int): Int

public actual fun setns(fd: CInt, nstype: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSetns(fd.toInt(), nstype.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSwapoff")
private external fun wasiLibcUnixLinuxlikeAndroidSwapoff(p0: Int): Int

public actual fun swapoff(puath: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSwapoff(puath.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidVmsplice")
private external fun wasiLibcUnixLinuxlikeAndroidVmsplice(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeAndroidVmsplice(fd.toInt(), iov.rawAddress.toInt(), nrSegs.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMount")
private external fun wasiLibcUnixLinuxlikeAndroidMount(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidMount(src.rawAddress.toInt(), target.rawAddress.toInt(), fstype.rawAddress.toInt(), flags.toLong(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPersonality")
private external fun wasiLibcUnixLinuxlikeAndroidPersonality(p0: Int): Int

public actual fun personality(persona: CUint): CInt =
    wasiLibcUnixLinuxlikeAndroidPersonality(persona.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPrctl")
private external fun wasiLibcUnixLinuxlikeAndroidPrctl(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeAndroidPrctl(option.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedGetparam")
private external fun wasiLibcUnixLinuxlikeAndroidSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPpoll")
private external fun wasiLibcUnixLinuxlikeAndroidPpoll(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidPpoll(fds.rawAddress.toInt(), nfds.toInt(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidClone")
private external fun wasiLibcUnixLinuxlikeAndroidClone(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long, p6: Long, p7: Long, p8: Long): Int

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeAndroidClone(cb.rawAddress.toInt(), childStack.rawAddress.toInt(), flags.toInt(), arg.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedGetscheduler")
private external fun wasiLibcUnixLinuxlikeAndroidSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidClockNanosleep")
private external fun wasiLibcUnixLinuxlikeAndroidClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSethostname")
private external fun wasiLibcUnixLinuxlikeAndroidSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixLinuxlikeAndroidSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedGetPriorityMin")
private external fun wasiLibcUnixLinuxlikeAndroidSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSysinfo")
private external fun wasiLibcUnixLinuxlikeAndroidSysinfo(p0: Int): Int

public actual fun sysinfo(info: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSysinfo(info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidUmount2")
private external fun wasiLibcUnixLinuxlikeAndroidUmount2(p0: Int, p1: Int): Int

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidUmount2(target.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSwapon")
private external fun wasiLibcUnixLinuxlikeAndroidSwapon(p0: Int, p1: Int): Int

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSwapon(path.rawAddress.toInt(), swapflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSchedSetscheduler")
private external fun wasiLibcUnixLinuxlikeAndroidSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSendfile")
private external fun wasiLibcUnixLinuxlikeAndroidSendfile(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidSendfile(outFd.toInt(), inFd.toInt(), offset.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSendfile64")
private external fun wasiLibcUnixLinuxlikeAndroidSendfile64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeAndroidSendfile64(outFd.toInt(), inFd.toInt(), offset.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetfsgid")
private external fun wasiLibcUnixLinuxlikeAndroidSetfsgid(p0: Int): Int

public actual fun setfsgid(gid: GidT): CInt =
    wasiLibcUnixLinuxlikeAndroidSetfsgid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSetfsuid")
private external fun wasiLibcUnixLinuxlikeAndroidSetfsuid(p0: Int): Int

public actual fun setfsuid(uid: UidT): CInt =
    wasiLibcUnixLinuxlikeAndroidSetfsuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSigsuspend")
private external fun wasiLibcUnixLinuxlikeAndroidSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetgrgidR")
private external fun wasiLibcUnixLinuxlikeAndroidGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSigaltstack")
private external fun wasiLibcUnixLinuxlikeAndroidSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSemClose")
private external fun wasiLibcUnixLinuxlikeAndroidSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetgrnamR")
private external fun wasiLibcUnixLinuxlikeAndroidGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSemOpen")
private external fun wasiLibcUnixLinuxlikeAndroidSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetgrnam")
private external fun wasiLibcUnixLinuxlikeAndroidGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSemUnlink")
private external fun wasiLibcUnixLinuxlikeAndroidSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidDaemon")
private external fun wasiLibcUnixLinuxlikeAndroidDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSigtimedwait")
private external fun wasiLibcUnixLinuxlikeAndroidSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSigwait")
private external fun wasiLibcUnixLinuxlikeAndroidSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetgrgid")
private external fun wasiLibcUnixLinuxlikeAndroidGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetgrouplist")
private external fun wasiLibcUnixLinuxlikeAndroidGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidInitgroups")
private external fun wasiLibcUnixLinuxlikeAndroidInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasiLibcUnixLinuxlikeAndroidInitgroups(user.rawAddress.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidPopen")
private external fun wasiLibcUnixLinuxlikeAndroidPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFaccessat")
private external fun wasiLibcUnixLinuxlikeAndroidFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidErrno")
private external fun wasiLibcUnixLinuxlikeAndroidErrno(): Int

public actual fun errno(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidErrno().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidInotifyRmWatch")
private external fun wasiLibcUnixLinuxlikeAndroidInotifyRmWatch(p0: Int, p1: Int): Int

public actual fun inotifyRmWatch(fd: CInt, wd: UInt): CInt =
    wasiLibcUnixLinuxlikeAndroidInotifyRmWatch(fd.toInt(), wd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidInotifyInit")
private external fun wasiLibcUnixLinuxlikeAndroidInotifyInit(): Int

public actual fun inotifyInit(): CInt =
    wasiLibcUnixLinuxlikeAndroidInotifyInit().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidInotifyInit1")
private external fun wasiLibcUnixLinuxlikeAndroidInotifyInit1(p0: Int): Int

public actual fun inotifyInit1(flags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidInotifyInit1(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidInotifyAddWatch")
private external fun wasiLibcUnixLinuxlikeAndroidInotifyAddWatch(p0: Int, p1: Int, p2: Int): Int

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    wasiLibcUnixLinuxlikeAndroidInotifyAddWatch(fd.toInt(), path.rawAddress.toInt(), mask.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidRegcomp")
private external fun wasiLibcUnixLinuxlikeAndroidRegcomp(p0: Int, p1: Int, p2: Int): Int

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidRegcomp(preg.rawAddress.toInt(), pattern.rawAddress.toInt(), cflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidRegexec")
private external fun wasiLibcUnixLinuxlikeAndroidRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidRegexec(preg.rawAddress.toInt(), input.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidRegerror")
private external fun wasiLibcUnixLinuxlikeAndroidRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixLinuxlikeAndroidRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidRegfree")
private external fun wasiLibcUnixLinuxlikeAndroidRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixLinuxlikeAndroidRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidAndroidSetAbortMessage")
private external fun wasiLibcUnixLinuxlikeAndroidAndroidSetAbortMessage(p0: Int)

public actual fun androidSetAbortMessage(msg: ConstPtr) {
    wasiLibcUnixLinuxlikeAndroidAndroidSetAbortMessage(msg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGettid")
private external fun wasiLibcUnixLinuxlikeAndroidGettid(): Int

public actual fun gettid(): PidT =
    wasiLibcUnixLinuxlikeAndroidGettid()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidTgkill")
private external fun wasiLibcUnixLinuxlikeAndroidTgkill(p0: Int, p1: Int, p2: Int): Int

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidTgkill(tgid, tid, sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetauxval")
private external fun wasiLibcUnixLinuxlikeAndroidGetauxval(p0: Long): Long

public actual fun getauxval(type: CUlong): CUlong =
    wasiLibcUnixLinuxlikeAndroidGetauxval(type.toLong()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetrandom")
private external fun wasiLibcUnixLinuxlikeAndroidGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeAndroidGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetentropy")
private external fun wasiLibcUnixLinuxlikeAndroidGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikeAndroidGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSystemPropertySet")
private external fun wasiLibcUnixLinuxlikeAndroidSystemPropertySet(p0: Int, p1: Int): Int

public actual fun systemPropertySet(name: ConstPtr, value: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSystemPropertySet(name.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSystemPropertyGet")
private external fun wasiLibcUnixLinuxlikeAndroidSystemPropertyGet(p0: Int, p1: Int): Int

public actual fun systemPropertyGet(name: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSystemPropertyGet(name.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSystemPropertyFind")
private external fun wasiLibcUnixLinuxlikeAndroidSystemPropertyFind(p0: Int): Int

public actual fun systemPropertyFind(name: ConstPtr): ConstPtr =
    ConstPtr(wasiLibcUnixLinuxlikeAndroidSystemPropertyFind(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSystemPropertyFindNth")
private external fun wasiLibcUnixLinuxlikeAndroidSystemPropertyFindNth(p0: Int): Int

public actual fun systemPropertyFindNth(n: CUint): ConstPtr =
    ConstPtr(wasiLibcUnixLinuxlikeAndroidSystemPropertyFindNth(n.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSystemPropertyForeach")
private external fun wasiLibcUnixLinuxlikeAndroidSystemPropertyForeach(p0: Int, p1: Int): Int

public actual fun systemPropertyForeach(callback: CFnPtr, cookie: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidSystemPropertyForeach(callback.rawAddress.toInt(), cookie.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidDlIteratePhdr")
private external fun wasiLibcUnixLinuxlikeAndroidDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidArc4random")
private external fun wasiLibcUnixLinuxlikeAndroidArc4random(): Int

public actual fun arc4random(): UInt =
    wasiLibcUnixLinuxlikeAndroidArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidArc4randomUniform")
private external fun wasiLibcUnixLinuxlikeAndroidArc4randomUniform(p0: Int): Int

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    wasiLibcUnixLinuxlikeAndroidArc4randomUniform(upperBound.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidArc4randomBuf")
private external fun wasiLibcUnixLinuxlikeAndroidArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    wasiLibcUnixLinuxlikeAndroidArc4randomBuf(buf.rawAddress.toInt(), n.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidReallocarray")
private external fun wasiLibcUnixLinuxlikeAndroidReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidDirname")
private external fun wasiLibcUnixLinuxlikeAndroidDirname(p0: Int): Int

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidBasename")
private external fun wasiLibcUnixLinuxlikeAndroidBasename(p0: Int): Int

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidGetoptLong")
private external fun wasiLibcUnixLinuxlikeAndroidGetoptLong(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidGetoptLong(argc.toInt(), argv.rawAddress.toInt(), optstring.rawAddress.toInt(), longopts.rawAddress.toInt(), longindex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSync")
private external fun wasiLibcUnixLinuxlikeAndroidSync()

public actual fun sync() {
    wasiLibcUnixLinuxlikeAndroidSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidSyncfs")
private external fun wasiLibcUnixLinuxlikeAndroidSyncfs(p0: Int): Int

public actual fun syncfs(fd: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidSyncfs(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMemmem")
private external fun wasiLibcUnixLinuxlikeAndroidMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFreadUnlocked")
private external fun wasiLibcUnixLinuxlikeAndroidFreadUnlocked(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcUnixLinuxlikeAndroidFreadUnlocked(buf.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFwriteUnlocked")
private external fun wasiLibcUnixLinuxlikeAndroidFwriteUnlocked(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwriteUnlocked(buf: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcUnixLinuxlikeAndroidFwriteUnlocked(buf.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFflushUnlocked")
private external fun wasiLibcUnixLinuxlikeAndroidFflushUnlocked(p0: Int): Int

public actual fun fflushUnlocked(stream: MutPtr): CInt =
    wasiLibcUnixLinuxlikeAndroidFflushUnlocked(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidFgetsUnlocked")
private external fun wasiLibcUnixLinuxlikeAndroidFgetsUnlocked(p0: Int, p1: Int, p2: Int): Int

public actual fun fgetsUnlocked(buf: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeAndroidFgetsUnlocked(buf.rawAddress.toInt(), size.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidKlogctl")
private external fun wasiLibcUnixLinuxlikeAndroidKlogctl(p0: Int, p1: Int, p2: Int): Int

public actual fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    wasiLibcUnixLinuxlikeAndroidKlogctl(syslogType.toInt(), bufp.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidMemfdCreate")
private external fun wasiLibcUnixLinuxlikeAndroidMemfdCreate(p0: Int, p1: Int): Int

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeAndroidMemfdCreate(name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAndroidRenameat2")
private external fun wasiLibcUnixLinuxlikeAndroidRenameat2(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeAndroidRenameat2(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()
