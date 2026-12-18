@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetrlimit")
private external fun wasiLibcUnixHaikuGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixHaikuGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetrlimit")
private external fun wasiLibcUnixHaikuSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixHaikuSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetpriority")
private external fun wasiLibcUnixHaikuGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixHaikuGetpriority(which.toInt(), who).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetpriority")
private external fun wasiLibcUnixHaikuSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    wasiLibcUnixHaikuSetpriority(which.toInt(), who, priority.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuEndusershell")
private external fun wasiLibcUnixHaikuEndusershell()

public actual fun endusershell() {
    wasiLibcUnixHaikuEndusershell()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetpass")
private external fun wasiLibcUnixHaikuGetpass(p0: Int): Int

public actual fun getpass(prompt: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetpass(prompt.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetusershell")
private external fun wasiLibcUnixHaikuGetusershell(): Int

public actual fun getusershell(): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetusershell().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuIssetugid")
private external fun wasiLibcUnixHaikuIssetugid(): Int

public actual fun issetugid(): CInt =
    wasiLibcUnixHaikuIssetugid().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetusershell")
private external fun wasiLibcUnixHaikuSetusershell()

public actual fun setusershell() {
    wasiLibcUnixHaikuSetusershell()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuUtimensat")
private external fun wasiLibcUnixHaikuUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(fd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixHaikuUtimensat(fd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuFutimens")
private external fun wasiLibcUnixHaikuFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixHaikuFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuStrerrorR")
private external fun wasiLibcUnixHaikuStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixHaikuStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuErrnop")
private external fun wasiLibcUnixHaikuErrnop(): Int

public actual fun errnop(): MutPtr =
    MutPtr(wasiLibcUnixHaikuErrnop().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuAbs")
private external fun wasiLibcUnixHaikuAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixHaikuAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuLabs")
private external fun wasiLibcUnixHaikuLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixHaikuLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRand")
private external fun wasiLibcUnixHaikuRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixHaikuRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSrand")
private external fun wasiLibcUnixHaikuSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixHaikuSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetifaddrs")
private external fun wasiLibcUnixHaikuGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcUnixHaikuGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuFreeifaddrs")
private external fun wasiLibcUnixHaikuFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcUnixHaikuFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPpoll")
private external fun wasiLibcUnixHaikuPpoll(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, numfds: NfdsT, timeout: ConstPtr, sigMask: ConstPtr): CInt =
    wasiLibcUnixHaikuPpoll(fds.rawAddress.toInt(), numfds.toLong(), timeout.rawAddress.toInt(), sigMask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetspent")
private external fun wasiLibcUnixHaikuGetspent(): Int

public actual fun getspent(): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetspent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetspentR")
private external fun wasiLibcUnixHaikuGetspentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getspentR(pwd: MutPtr, buf: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasiLibcUnixHaikuGetspentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), bufferSize.toLong(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetspent")
private external fun wasiLibcUnixHaikuSetspent()

public actual fun setspent() {
    wasiLibcUnixHaikuSetspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuEndspent")
private external fun wasiLibcUnixHaikuEndspent()

public actual fun endspent() {
    wasiLibcUnixHaikuEndspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetspnam")
private external fun wasiLibcUnixHaikuGetspnam(p0: Int): Int

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetspnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetspnamR")
private external fun wasiLibcUnixHaikuGetspnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getspnamR(name: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasiLibcUnixHaikuGetspnamR(name.rawAddress.toInt(), spwd.rawAddress.toInt(), buffer.rawAddress.toInt(), bufferSize.toLong(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSgetspent")
private external fun wasiLibcUnixHaikuSgetspent(p0: Int): Int

public actual fun sgetspent(line: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuSgetspent(line.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSgetspentR")
private external fun wasiLibcUnixHaikuSgetspentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun sgetspentR(line: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasiLibcUnixHaikuSgetspentR(line.rawAddress.toInt(), spwd.rawAddress.toInt(), buffer.rawAddress.toInt(), bufferSize.toLong(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuFgetspent")
private external fun wasiLibcUnixHaikuFgetspent(p0: Int): Int

public actual fun fgetspent(file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuFgetspent(file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuFgetspentR")
private external fun wasiLibcUnixHaikuFgetspentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetspentR(file: MutPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasiLibcUnixHaikuFgetspentR(file.rawAddress.toInt(), spwd.rawAddress.toInt(), buffer.rawAddress.toInt(), bufferSize.toLong(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMkfifoat")
private external fun wasiLibcUnixHaikuMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixHaikuMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMknodat")
private external fun wasiLibcUnixHaikuMknodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixHaikuMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemDestroy")
private external fun wasiLibcUnixHaikuSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixHaikuSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemInit")
private external fun wasiLibcUnixHaikuSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixHaikuSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuClockGetres")
private external fun wasiLibcUnixHaikuClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixHaikuClockGetres(clkId, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuClockGettime")
private external fun wasiLibcUnixHaikuClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixHaikuClockGettime(clkId, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuClockSettime")
private external fun wasiLibcUnixHaikuClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixHaikuClockSettime(clkId, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuClockGetcpuclockid")
private external fun wasiLibcUnixHaikuClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixHaikuClockGetcpuclockid(pid, clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadCreate")
private external fun wasiLibcUnixHaikuPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadCreate(thread.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadAttrGetguardsize")
private external fun wasiLibcUnixHaikuPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadAttrSetguardsize")
private external fun wasiLibcUnixHaikuPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixHaikuPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadAttrGetstack")
private external fun wasiLibcUnixHaikuPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadCondattrGetclock")
private external fun wasiLibcUnixHaikuPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadCondattrSetclock")
private external fun wasiLibcUnixHaikuPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixHaikuPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuValloc")
private external fun wasiLibcUnixHaikuValloc(p0: Long): Int

public actual fun valloc(numBytes: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHaikuValloc(numBytes.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMallocUsableSize")
private external fun wasiLibcUnixHaikuMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasiLibcUnixHaikuMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMemalign")
private external fun wasiLibcUnixHaikuMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHaikuMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetgroups")
private external fun wasiLibcUnixHaikuSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasiLibcUnixHaikuSetgroups(ngroups.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuInitgroups")
private external fun wasiLibcUnixHaikuInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasiLibcUnixHaikuInitgroups(name.rawAddress.toInt(), basegid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuIoctl")
private external fun wasiLibcUnixHaikuIoctl(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHaikuIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMprotect")
private external fun wasiLibcUnixHaikuMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixHaikuMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuDirfd")
private external fun wasiLibcUnixHaikuDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixHaikuDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetnameinfo")
private external fun wasiLibcUnixHaikuGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixHaikuGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadMutexTimedlock")
private external fun wasiLibcUnixHaikuPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixHaikuPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSigqueue")
private external fun wasiLibcUnixHaikuPthreadSigqueue(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasiLibcUnixHaikuPthreadSigqueue(thread.toLong(), sig.toInt(), valueAddr.toInt()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSpinInit")
private external fun wasiLibcUnixHaikuPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixHaikuPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSpinDestroy")
private external fun wasiLibcUnixHaikuPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSpinLock")
private external fun wasiLibcUnixHaikuPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSpinTrylock")
private external fun wasiLibcUnixHaikuPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSpinUnlock")
private external fun wasiLibcUnixHaikuPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuWaitid")
private external fun wasiLibcUnixHaikuWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixHaikuWaitid(idtype.toInt(), id, infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGlob")
private external fun wasiLibcUnixHaikuGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixHaikuGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGlobfree")
private external fun wasiLibcUnixHaikuGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixHaikuGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGettimeofday")
private external fun wasiLibcUnixHaikuGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixHaikuGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixMadvise")
private external fun wasiLibcUnixHaikuPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixHaikuPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixFadvise")
private external fun wasiLibcUnixHaikuPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    wasiLibcUnixHaikuPosixFadvise(fd.toInt(), offset, len, advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixFallocate")
private external fun wasiLibcUnixHaikuPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixHaikuPosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuShmOpen")
private external fun wasiLibcUnixHaikuShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixHaikuShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuShmUnlink")
private external fun wasiLibcUnixHaikuShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixHaikuShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSeekdir")
private external fun wasiLibcUnixHaikuSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixHaikuSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuTelldir")
private external fun wasiLibcUnixHaikuTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixHaikuTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMadvise")
private external fun wasiLibcUnixHaikuMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixHaikuMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMsync")
private external fun wasiLibcUnixHaikuMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixHaikuMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRecvfrom")
private external fun wasiLibcUnixHaikuRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixHaikuRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNlLanginfo")
private external fun wasiLibcUnixHaikuNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixHaikuNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBind")
private external fun wasiLibcUnixHaikuBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixHaikuBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuAccept4")
private external fun wasiLibcUnixHaikuAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(socket: CInt, address: MutPtr, addressLength: MutPtr, flags: CInt): CInt =
    wasiLibcUnixHaikuAccept4(socket.toInt(), address.rawAddress.toInt(), addressLength.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuWritev")
private external fun wasiLibcUnixHaikuWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    wasiLibcUnixHaikuWritev(fd.toInt(), iov.rawAddress.toInt(), count.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuReadv")
private external fun wasiLibcUnixHaikuReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    wasiLibcUnixHaikuReadv(fd.toInt(), iov.rawAddress.toInt(), count.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSendmsg")
private external fun wasiLibcUnixHaikuSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixHaikuSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRecvmsg")
private external fun wasiLibcUnixHaikuRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixHaikuRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuExecvpe")
private external fun wasiLibcUnixHaikuExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, environment: ConstPtr): CInt =
    wasiLibcUnixHaikuExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), environment.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetgrgidR")
private external fun wasiLibcUnixHaikuGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHaikuGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetgrouplist")
private external fun wasiLibcUnixHaikuGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, basegroup: GidT, grouplist: MutPtr, groupcount: MutPtr): CInt =
    wasiLibcUnixHaikuGetgrouplist(user.rawAddress.toInt(), basegroup.toInt(), grouplist.rawAddress.toInt(), groupcount.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSigaltstack")
private external fun wasiLibcUnixHaikuSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixHaikuSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSigsuspend")
private external fun wasiLibcUnixHaikuSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixHaikuSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemClose")
private external fun wasiLibcUnixHaikuSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixHaikuSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetdtablesize")
private external fun wasiLibcUnixHaikuGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixHaikuGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetgrnamR")
private external fun wasiLibcUnixHaikuGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHaikuGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSigmask")
private external fun wasiLibcUnixHaikuPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemOpen")
private external fun wasiLibcUnixHaikuSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixHaikuSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetgrnam")
private external fun wasiLibcUnixHaikuGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadKill")
private external fun wasiLibcUnixHaikuPthreadKill(p0: Long, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixHaikuPthreadKill(thread.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemUnlink")
private external fun wasiLibcUnixHaikuSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixHaikuSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetpwnamR")
private external fun wasiLibcUnixHaikuGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHaikuGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetpwuidR")
private external fun wasiLibcUnixHaikuGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixHaikuGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetpwent")
private external fun wasiLibcUnixHaikuGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetpwent")
private external fun wasiLibcUnixHaikuSetpwent()

public actual fun setpwent() {
    wasiLibcUnixHaikuSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuEndpwent")
private external fun wasiLibcUnixHaikuEndpwent()

public actual fun endpwent() {
    wasiLibcUnixHaikuEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuEndgrent")
private external fun wasiLibcUnixHaikuEndgrent()

public actual fun endgrent() {
    wasiLibcUnixHaikuEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetgrent")
private external fun wasiLibcUnixHaikuGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetgrent")
private external fun wasiLibcUnixHaikuSetgrent()

public actual fun setgrent() {
    wasiLibcUnixHaikuSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSigwait")
private external fun wasiLibcUnixHaikuSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixHaikuSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadAtfork")
private external fun wasiLibcUnixHaikuPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixHaikuPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetgrgid")
private external fun wasiLibcUnixHaikuGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPopen")
private external fun wasiLibcUnixHaikuPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSethostname")
private external fun wasiLibcUnixHaikuSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixHaikuSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuUname")
private external fun wasiLibcUnixHaikuUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixHaikuUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetutxent")
private external fun wasiLibcUnixHaikuGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetutxid")
private external fun wasiLibcUnixHaikuGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetutxline")
private external fun wasiLibcUnixHaikuGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPututxline")
private external fun wasiLibcUnixHaikuPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetutxent")
private external fun wasiLibcUnixHaikuSetutxent()

public actual fun setutxent() {
    wasiLibcUnixHaikuSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuEndutxent")
private external fun wasiLibcUnixHaikuEndutxent()

public actual fun endutxent() {
    wasiLibcUnixHaikuEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuFaccessat")
private external fun wasiLibcUnixHaikuFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixHaikuFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSigtimedwait")
private external fun wasiLibcUnixHaikuSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixHaikuSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSigwaitinfo")
private external fun wasiLibcUnixHaikuSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixHaikuSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetitimer")
private external fun wasiLibcUnixHaikuGetitimer(p0: Int, p1: Int): Int

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixHaikuGetitimer(which.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSetitimer")
private external fun wasiLibcUnixHaikuSetitimer(p0: Int, p1: Int, p2: Int): Int

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixHaikuSetitimer(which.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRegcomp")
private external fun wasiLibcUnixHaikuRegcomp(p0: Int, p1: Int, p2: Int): Int

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasiLibcUnixHaikuRegcomp(preg.rawAddress.toInt(), pattern.rawAddress.toInt(), cflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRegexec")
private external fun wasiLibcUnixHaikuRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixHaikuRegexec(preg.rawAddress.toInt(), input.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRegerror")
private external fun wasiLibcUnixHaikuRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixHaikuRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuRegfree")
private external fun wasiLibcUnixHaikuRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixHaikuRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMsgctl")
private external fun wasiLibcUnixHaikuMsgctl(p0: Int, p1: Int, p2: Int): Int

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixHaikuMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMsgget")
private external fun wasiLibcUnixHaikuMsgget(p0: Int, p1: Int): Int

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasiLibcUnixHaikuMsgget(key, msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMsgrcv")
private external fun wasiLibcUnixHaikuMsgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtype: CLong, msgflg: CInt): SsizeT =
    wasiLibcUnixHaikuMsgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtype.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMsgsnd")
private external fun wasiLibcUnixHaikuMsgsnd(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasiLibcUnixHaikuMsgsnd(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemget")
private external fun wasiLibcUnixHaikuSemget(p0: Int, p1: Int, p2: Int): Int

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    wasiLibcUnixHaikuSemget(key, nsems.toInt(), semflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemctl")
private external fun wasiLibcUnixHaikuSemctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixHaikuSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSemop")
private external fun wasiLibcUnixHaikuSemop(p0: Int, p1: Int, p2: Long): Int

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasiLibcUnixHaikuSemop(semid.toInt(), sops.rawAddress.toInt(), nsops.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuFtok")
private external fun wasiLibcUnixHaikuFtok(p0: Int, p1: Int): Int

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasiLibcUnixHaikuFtok(pathname.rawAddress.toInt(), projId.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMemrchr")
private external fun wasiLibcUnixHaikuMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHaikuMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuLsearch")
private external fun wasiLibcUnixHaikuLsearch(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixHaikuLsearch(key.rawAddress.toInt(), base.rawAddress.toInt(), nelp.rawAddress.toInt(), width.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuLfind")
private external fun wasiLibcUnixHaikuLfind(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixHaikuLfind(key.rawAddress.toInt(), base.rawAddress.toInt(), nelp.rawAddress.toInt(), width.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuHcreate")
private external fun wasiLibcUnixHaikuHcreate(p0: Long): Int

public actual fun hcreate(nelt: SizeT): CInt =
    wasiLibcUnixHaikuHcreate(nelt.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuHdestroy")
private external fun wasiLibcUnixHaikuHdestroy()

public actual fun hdestroy() {
    wasiLibcUnixHaikuHdestroy()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuHsearch")
private external fun wasiLibcUnixHaikuHsearch(p0: Int, p1: Int): Int

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(wasiLibcUnixHaikuHsearch(entryAddr.toInt(), action.toInt()).toUInt().toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuDrand48")
private external fun wasiLibcUnixHaikuDrand48(): Double

public actual fun drand48(): CDouble =
    wasiLibcUnixHaikuDrand48().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuErand48")
private external fun wasiLibcUnixHaikuErand48(p0: Int): Double

public actual fun erand48(xseed: MutPtr): CDouble =
    wasiLibcUnixHaikuErand48(xseed.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuLrand48")
private external fun wasiLibcUnixHaikuLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcUnixHaikuLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNrand48")
private external fun wasiLibcUnixHaikuNrand48(p0: Int): Long

public actual fun nrand48(xseed: MutPtr): CLong =
    wasiLibcUnixHaikuNrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMrand48")
private external fun wasiLibcUnixHaikuMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcUnixHaikuMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuJrand48")
private external fun wasiLibcUnixHaikuJrand48(p0: Int): Long

public actual fun jrand48(xseed: MutPtr): CLong =
    wasiLibcUnixHaikuJrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSrand48")
private external fun wasiLibcUnixHaikuSrand48(p0: Long)

public actual fun srand48(seed: CLong) {
    wasiLibcUnixHaikuSrand48(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSeed48")
private external fun wasiLibcUnixHaikuSeed48(p0: Int): Int

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuSeed48(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuLcong48")
private external fun wasiLibcUnixHaikuLcong48(p0: Int)

public actual fun lcong48(p: MutPtr) {
    wasiLibcUnixHaikuLcong48(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuClearenv")
private external fun wasiLibcUnixHaikuClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcUnixHaikuClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuCtermid")
private external fun wasiLibcUnixHaikuCtermid(p0: Int): Int

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuCtermid(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSync")
private external fun wasiLibcUnixHaikuSync()

public actual fun sync() {
    wasiLibcUnixHaikuSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetpagesize")
private external fun wasiLibcUnixHaikuGetpagesize(): Int

public actual fun getpagesize(): CInt =
    wasiLibcUnixHaikuGetpagesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBrk")
private external fun wasiLibcUnixHaikuBrk(p0: Int): Int

public actual fun brk(addr: MutPtr): CInt =
    wasiLibcUnixHaikuBrk(addr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuSbrk")
private external fun wasiLibcUnixHaikuSbrk(p0: Long): Int

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasiLibcUnixHaikuSbrk(increment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawn")
private external fun wasiLibcUnixHaikuPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixHaikuPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnp")
private external fun wasiLibcUnixHaikuPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnFileActionsInit")
private external fun wasiLibcUnixHaikuPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnFileActionsInit(fileActions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixHaikuPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnFileActionsDestroy(fileActions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixHaikuPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixHaikuPosixSpawnFileActionsAddopen(fileActions.rawAddress.toInt(), fildes.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixHaikuPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    wasiLibcUnixHaikuPosixSpawnFileActionsAddclose(fileActions.rawAddress.toInt(), fildes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixHaikuPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    wasiLibcUnixHaikuPosixSpawnFileActionsAdddup2(fileActions.rawAddress.toInt(), fildes.toInt(), newfildes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrInit")
private external fun wasiLibcUnixHaikuPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrDestroy")
private external fun wasiLibcUnixHaikuPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrGetflags")
private external fun wasiLibcUnixHaikuPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrSetflags")
private external fun wasiLibcUnixHaikuPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixHaikuPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixHaikuPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), pgroup.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixHaikuPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    wasiLibcUnixHaikuPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), pgroup).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixHaikuPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), sigdefault.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixHaikuPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), sigdefault.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixHaikuPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixHaikuPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixHaikuPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetoptLong")
private external fun wasiLibcUnixHaikuGetoptLong(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasiLibcUnixHaikuGetoptLong(argc.toInt(), argv.rawAddress.toInt(), optstring.rawAddress.toInt(), longopts.rawAddress.toInt(), longindex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuStrcasecmpL")
private external fun wasiLibcUnixHaikuStrcasecmpL(p0: Int, p1: Int, p2: Int): Int

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    wasiLibcUnixHaikuStrcasecmpL(string1.rawAddress.toInt(), string2.rawAddress.toInt(), locale.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuStrncasecmpL")
private external fun wasiLibcUnixHaikuStrncasecmpL(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    wasiLibcUnixHaikuStrncasecmpL(string1.rawAddress.toInt(), string2.rawAddress.toInt(), length.toLong(), locale.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuGetentropy")
private external fun wasiLibcUnixHaikuGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixHaikuGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuMemmem")
private external fun wasiLibcUnixHaikuMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(source: ConstPtr, sourceLength: SizeT, search: ConstPtr, searchLength: SizeT): MutPtr =
    MutPtr(wasiLibcUnixHaikuMemmem(source.rawAddress.toInt(), sourceLength.toLong(), search.rawAddress.toInt(), searchLength.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadGetattrNp")
private external fun wasiLibcUnixHaikuPthreadGetattrNp(p0: Long, p1: Int): Int

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixHaikuPthreadGetattrNp(thread.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadGetnameNp")
private external fun wasiLibcUnixHaikuPthreadGetnameNp(p0: Long, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    wasiLibcUnixHaikuPthreadGetnameNp(thread.toLong(), buffer.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuPthreadSetnameNp")
private external fun wasiLibcUnixHaikuPthreadSetnameNp(p0: Long, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasiLibcUnixHaikuPthreadSetnameNp(thread.toLong(), name.rawAddress.toInt()).toCInt()
