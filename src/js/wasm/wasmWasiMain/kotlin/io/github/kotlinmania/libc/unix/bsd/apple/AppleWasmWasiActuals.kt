@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.apple

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64.BooleanT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetMACHTASKSELF")
private external fun wasiLibcUnixBsdAppleGetMACHTASKSELF(): Int

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetMACHTASKSELF")
private external fun wasiLibcUnixBsdAppleSetMACHTASKSELF(p0: Int)

public actual var MACH_TASK_SELF: MachPortT
    get() = wasiLibcUnixBsdAppleGetMACHTASKSELF().toCUint()
    set(value) {
        wasiLibcUnixBsdAppleSetMACHTASKSELF(value.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetVMPAGESIZE")
private external fun wasiLibcUnixBsdAppleGetVMPAGESIZE(): Long

public actual val VM_PAGE_SIZE: VmSizeT
    get() = wasiLibcUnixBsdAppleGetVMPAGESIZE().toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetgrent")
private external fun wasiLibcUnixBsdAppleSetgrent()

public actual fun setgrent() {
    wasiLibcUnixBsdAppleSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDaemon")
private external fun wasiLibcUnixBsdAppleDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixBsdAppleDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSemDestroy")
private external fun wasiLibcUnixBsdAppleSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixBsdAppleSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSemInit")
private external fun wasiLibcUnixBsdAppleSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixBsdAppleSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioRead")
private external fun wasiLibcUnixBsdAppleAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdAppleAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioWrite")
private external fun wasiLibcUnixBsdAppleAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdAppleAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioFsync")
private external fun wasiLibcUnixBsdAppleAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdAppleAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioError")
private external fun wasiLibcUnixBsdAppleAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixBsdAppleAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioReturn")
private external fun wasiLibcUnixBsdAppleAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixBsdAppleAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioSuspend")
private external fun wasiLibcUnixBsdAppleAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdAppleAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAioCancel")
private external fun wasiLibcUnixBsdAppleAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdAppleAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleChflags")
private external fun wasiLibcUnixBsdAppleChflags(p0: Int, p1: Int): Int

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixBsdAppleChflags(path.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFchflags")
private external fun wasiLibcUnixBsdAppleFchflags(p0: Int, p1: Int): Int

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    wasiLibcUnixBsdAppleFchflags(fd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleClockGetres")
private external fun wasiLibcUnixBsdAppleClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixBsdAppleClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleClockGettime")
private external fun wasiLibcUnixBsdAppleClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixBsdAppleClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleLioListio")
private external fun wasiLibcUnixBsdAppleLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixBsdAppleLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDirfd")
private external fun wasiLibcUnixBsdAppleDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixBsdAppleDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleLutimes")
private external fun wasiLibcUnixBsdAppleLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixBsdAppleLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGettimeofday")
private external fun wasiLibcUnixBsdAppleGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixBsdAppleGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetutxent")
private external fun wasiLibcUnixBsdAppleGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetutxid")
private external fun wasiLibcUnixBsdAppleGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetutxline")
private external fun wasiLibcUnixBsdAppleGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePututxline")
private external fun wasiLibcUnixBsdApplePututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdApplePututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetutxent")
private external fun wasiLibcUnixBsdAppleSetutxent()

public actual fun setutxent() {
    wasiLibcUnixBsdAppleSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleEndutxent")
private external fun wasiLibcUnixBsdAppleEndutxent()

public actual fun endutxent() {
    wasiLibcUnixBsdAppleEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleUtmpxname")
private external fun wasiLibcUnixBsdAppleUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixBsdAppleUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAsctime")
private external fun wasiLibcUnixBsdAppleAsctime(p0: Int): Int

public actual fun asctime(tm: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleAsctime(tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCtime")
private external fun wasiLibcUnixBsdAppleCtime(p0: Int): Int

public actual fun ctime(clock: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleCtime(clock.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetdate")
private external fun wasiLibcUnixBsdAppleGetdate(p0: Int): Int

public actual fun getdate(datestr: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleGetdate(datestr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleStrptime")
private external fun wasiLibcUnixBsdAppleStrptime(p0: Int, p1: Int, p2: Int): Int

public actual fun strptime(buf: ConstPtr, format: ConstPtr, timeptr: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleStrptime(buf.rawAddress.toInt(), format.rawAddress.toInt(), timeptr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleAsctimeR")
private external fun wasiLibcUnixBsdAppleAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(tm: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleAsctimeR(tm.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCtimeR")
private external fun wasiLibcUnixBsdAppleCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(clock: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleCtimeR(clock.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetnameinfo")
private external fun wasiLibcUnixBsdAppleGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixBsdAppleGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMincore")
private external fun wasiLibcUnixBsdAppleMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixBsdAppleMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSysctlnametomib")
private external fun wasiLibcUnixBsdAppleSysctlnametomib(p0: Int, p1: Int, p2: Int): Int

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    wasiLibcUnixBsdAppleSysctlnametomib(name.rawAddress.toInt(), mibp.rawAddress.toInt(), sizep.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMprotect")
private external fun wasiLibcUnixBsdAppleMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdAppleMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSemget")
private external fun wasiLibcUnixBsdAppleSemget(p0: Int, p1: Int, p2: Int): Int

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    wasiLibcUnixBsdAppleSemget(key.toInt(), nsems.toInt(), semflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSemctl")
private external fun wasiLibcUnixBsdAppleSemctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdAppleSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSemop")
private external fun wasiLibcUnixBsdAppleSemop(p0: Int, p1: Int, p2: Long): Int

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasiLibcUnixBsdAppleSemop(semid.toInt(), sops.rawAddress.toInt(), nsops.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleShmOpen")
private external fun wasiLibcUnixBsdAppleShmOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdAppleShmOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFtok")
private external fun wasiLibcUnixBsdAppleFtok(p0: Int, p1: Int): Int

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasiLibcUnixBsdAppleFtok(pathname.rawAddress.toInt(), projId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleShmat")
private external fun wasiLibcUnixBsdAppleShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleShmdt")
private external fun wasiLibcUnixBsdAppleShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixBsdAppleShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleShmctl")
private external fun wasiLibcUnixBsdAppleShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdAppleShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleShmget")
private external fun wasiLibcUnixBsdAppleShmget(p0: Int, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixBsdAppleShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSysctl")
private external fun wasiLibcUnixBsdAppleSysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(name: MutPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdAppleSysctl(name.rawAddress.toInt(), namelen.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSysctlbyname")
private external fun wasiLibcUnixBsdAppleSysctlbyname(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdAppleSysctlbyname(name.rawAddress.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMachAbsoluteTime")
private external fun wasiLibcUnixBsdAppleMachAbsoluteTime(): Long

public actual fun machAbsoluteTime(): ULong =
    wasiLibcUnixBsdAppleMachAbsoluteTime().toULong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMachTimebaseInfo")
private external fun wasiLibcUnixBsdAppleMachTimebaseInfo(p0: Int): Int

public actual fun machTimebaseInfo(info: MutPtr): CInt =
    wasiLibcUnixBsdAppleMachTimebaseInfo(info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMachHostSelf")
private external fun wasiLibcUnixBsdAppleMachHostSelf(): Int

public actual fun machHostSelf(): MachPortT =
    wasiLibcUnixBsdAppleMachHostSelf().toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMachThreadSelf")
private external fun wasiLibcUnixBsdAppleMachThreadSelf(): Int

public actual fun machThreadSelf(): MachPortT =
    wasiLibcUnixBsdAppleMachThreadSelf().toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadCondTimedwaitRelativeNp")
private external fun wasiLibcUnixBsdApplePthreadCondTimedwaitRelativeNp(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwaitRelativeNp(cond: MutPtr, lock: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdApplePthreadCondTimedwaitRelativeNp(cond.rawAddress.toInt(), lock.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadAttrGetscope")
private external fun wasiLibcUnixBsdApplePthreadAttrGetscope(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadAttrGetscope(attr.rawAddress.toInt(), contentionscope.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadAttrGetstackaddr")
private external fun wasiLibcUnixBsdApplePthreadAttrGetstackaddr(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadAttrGetstackaddr(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadAttrGetdetachstate")
private external fun wasiLibcUnixBsdApplePthreadAttrGetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadAttrGetdetachstate(attr.rawAddress.toInt(), detachstate.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadAttrSetscope")
private external fun wasiLibcUnixBsdApplePthreadAttrSetscope(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    wasiLibcUnixBsdApplePthreadAttrSetscope(attr.rawAddress.toInt(), contentionscope.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadAttrSetstackaddr")
private external fun wasiLibcUnixBsdApplePthreadAttrSetstackaddr(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadAttrSetstackaddr(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadSetnameNp")
private external fun wasiLibcUnixBsdApplePthreadSetnameNp(p0: Int): Int

public actual fun pthreadSetnameNp(name: ConstPtr): CInt =
    wasiLibcUnixBsdApplePthreadSetnameNp(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadGetnameNp")
private external fun wasiLibcUnixBsdApplePthreadGetnameNp(p0: Long, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixBsdApplePthreadGetnameNp(thread.toLong(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadMachThreadNp")
private external fun wasiLibcUnixBsdApplePthreadMachThreadNp(p0: Long): Int

public actual fun pthreadMachThreadNp(thread: PthreadT): MachPortT =
    wasiLibcUnixBsdApplePthreadMachThreadNp(thread.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadFromMachThreadNp")
private external fun wasiLibcUnixBsdApplePthreadFromMachThreadNp(p0: Int): Long

public actual fun pthreadFromMachThreadNp(port: MachPortT): PthreadT =
    wasiLibcUnixBsdApplePthreadFromMachThreadNp(port.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadGetStackaddrNp")
private external fun wasiLibcUnixBsdApplePthreadGetStackaddrNp(p0: Long): Int

public actual fun pthreadGetStackaddrNp(thread: PthreadT): MutPtr =
    MutPtr(wasiLibcUnixBsdApplePthreadGetStackaddrNp(thread.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadGetStacksizeNp")
private external fun wasiLibcUnixBsdApplePthreadGetStacksizeNp(p0: Long): Long

public actual fun pthreadGetStacksizeNp(thread: PthreadT): SizeT =
    wasiLibcUnixBsdApplePthreadGetStacksizeNp(thread.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadMainNp")
private external fun wasiLibcUnixBsdApplePthreadMainNp(): Int

public actual fun pthreadMainNp(): CInt =
    wasiLibcUnixBsdApplePthreadMainNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadThreadidNp")
private external fun wasiLibcUnixBsdApplePthreadThreadidNp(p0: Long, p1: Int): Int

public actual fun pthreadThreadidNp(thread: PthreadT, threadId: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadThreadidNp(thread.toLong(), threadId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadJitWriteProtectNp")
private external fun wasiLibcUnixBsdApplePthreadJitWriteProtectNp(p0: Int)

public actual fun pthreadJitWriteProtectNp(enabled: CInt) {
    wasiLibcUnixBsdApplePthreadJitWriteProtectNp(enabled.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadJitWriteProtectSupportedNp")
private external fun wasiLibcUnixBsdApplePthreadJitWriteProtectSupportedNp(): Int

public actual fun pthreadJitWriteProtectSupportedNp(): CInt =
    wasiLibcUnixBsdApplePthreadJitWriteProtectSupportedNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadJitWriteWithCallbackNp")
private external fun wasiLibcUnixBsdApplePthreadJitWriteWithCallbackNp(p0: Int, p1: Int): Int

public actual fun pthreadJitWriteWithCallbackNp(callback: CFnPtr?, ctx: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadJitWriteWithCallbackNp((callback?.rawAddress ?: 0L).toInt(), ctx.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadJitWriteFreezeCallbacksNp")
private external fun wasiLibcUnixBsdApplePthreadJitWriteFreezeCallbacksNp()

public actual fun pthreadJitWriteFreezeCallbacksNp() {
    wasiLibcUnixBsdApplePthreadJitWriteFreezeCallbacksNp()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePthreadCpuNumberNp")
private external fun wasiLibcUnixBsdApplePthreadCpuNumberNp(p0: Int): Int

public actual fun pthreadCpuNumberNp(cpuNumberOut: MutPtr): CInt =
    wasiLibcUnixBsdApplePthreadCpuNumberNp(cpuNumberOut.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSyncWaitOnAddress")
private external fun wasiLibcUnixBsdAppleOsSyncWaitOnAddress(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun osSyncWaitOnAddress(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT): CInt =
    wasiLibcUnixBsdAppleOsSyncWaitOnAddress(addr.rawAddress.toInt(), value.toLong(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSyncWaitOnAddressWithDeadline")
private external fun wasiLibcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Long): Int

public actual fun osSyncWaitOnAddressWithDeadline(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, deadline: ULong): CInt =
    wasiLibcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(addr.rawAddress.toInt(), value.toLong(), size.toLong(), flags.toInt(), clockid.toInt(), deadline.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSyncWaitOnAddressWithTimeout")
private external fun wasiLibcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Long): Int

public actual fun osSyncWaitOnAddressWithTimeout(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, timeoutNs: ULong): CInt =
    wasiLibcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(addr.rawAddress.toInt(), value.toLong(), size.toLong(), flags.toInt(), clockid.toInt(), timeoutNs.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSyncWakeByAddressAny")
private external fun wasiLibcUnixBsdAppleOsSyncWakeByAddressAny(p0: Int, p1: Long, p2: Int): Int

public actual fun osSyncWakeByAddressAny(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    wasiLibcUnixBsdAppleOsSyncWakeByAddressAny(addr.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSyncWakeByAddressAll")
private external fun wasiLibcUnixBsdAppleOsSyncWakeByAddressAll(p0: Int, p1: Long, p2: Int): Int

public actual fun osSyncWakeByAddressAll(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    wasiLibcUnixBsdAppleOsSyncWakeByAddressAll(addr.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsUnfairLockLock")
private external fun wasiLibcUnixBsdAppleOsUnfairLockLock(p0: Int)

public actual fun osUnfairLockLock(lock: OsUnfairLockT) {
    wasiLibcUnixBsdAppleOsUnfairLockLock(lock.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsUnfairLockTrylock")
private external fun wasiLibcUnixBsdAppleOsUnfairLockTrylock(p0: Int): Int

public actual fun osUnfairLockTrylock(lock: OsUnfairLockT): Boolean =
    (wasiLibcUnixBsdAppleOsUnfairLockTrylock(lock.rawAddress.toInt()) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsUnfairLockUnlock")
private external fun wasiLibcUnixBsdAppleOsUnfairLockUnlock(p0: Int)

public actual fun osUnfairLockUnlock(lock: OsUnfairLockT) {
    wasiLibcUnixBsdAppleOsUnfairLockUnlock(lock.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsUnfairLockAssertOwner")
private external fun wasiLibcUnixBsdAppleOsUnfairLockAssertOwner(p0: Int)

public actual fun osUnfairLockAssertOwner(lock: OsUnfairLockT) {
    wasiLibcUnixBsdAppleOsUnfairLockAssertOwner(lock.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsUnfairLockAssertNotOwner")
private external fun wasiLibcUnixBsdAppleOsUnfairLockAssertNotOwner(p0: Int)

public actual fun osUnfairLockAssertNotOwner(lock: OsUnfairLockT) {
    wasiLibcUnixBsdAppleOsUnfairLockAssertNotOwner(lock.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsLogCreate")
private external fun wasiLibcUnixBsdAppleOsLogCreate(p0: Int, p1: Int): Int

public actual fun osLogCreate(subsystem: ConstPtr, category: ConstPtr): OsLogT =
    MutPtr(wasiLibcUnixBsdAppleOsLogCreate(subsystem.rawAddress.toInt(), category.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsLogTypeEnabled")
private external fun wasiLibcUnixBsdAppleOsLogTypeEnabled(p0: Int, p1: Int): Int

public actual fun osLogTypeEnabled(oslog: OsLogT, tpe: OsLogTypeT): Boolean =
    (wasiLibcUnixBsdAppleOsLogTypeEnabled(oslog.rawAddress.toInt(), tpe.toInt()) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSignpostIdMakeWithPointer")
private external fun wasiLibcUnixBsdAppleOsSignpostIdMakeWithPointer(p0: Int, p1: Int): Long

public actual fun osSignpostIdMakeWithPointer(log: OsLogT, ptr: ConstPtr): OsSignpostIdT =
    wasiLibcUnixBsdAppleOsSignpostIdMakeWithPointer(log.rawAddress.toInt(), ptr.rawAddress.toInt()).toULong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSignpostIdGenerate")
private external fun wasiLibcUnixBsdAppleOsSignpostIdGenerate(p0: Int): Long

public actual fun osSignpostIdGenerate(log: OsLogT): OsSignpostIdT =
    wasiLibcUnixBsdAppleOsSignpostIdGenerate(log.rawAddress.toInt()).toULong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOsSignpostEnabled")
private external fun wasiLibcUnixBsdAppleOsSignpostEnabled(p0: Int): Int

public actual fun osSignpostEnabled(log: OsLogT): Boolean =
    (wasiLibcUnixBsdAppleOsSignpostEnabled(log.rawAddress.toInt()) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleThreadPolicySet")
private external fun wasiLibcUnixBsdAppleThreadPolicySet(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun threadPolicySet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MachMsgTypeNumberT): KernReturnT =
    wasiLibcUnixBsdAppleThreadPolicySet(thread.toInt(), flavor.toInt(), policyInfo.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleThreadPolicyGet")
private external fun wasiLibcUnixBsdAppleThreadPolicyGet(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun threadPolicyGet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MutPtr, getDefault: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleThreadPolicyGet(thread.toInt(), flavor.toInt(), policyInfo.rawAddress.toInt(), count.rawAddress.toInt(), getDefault.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleThreadInfo")
private external fun wasiLibcUnixBsdAppleThreadInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun threadInfo(targetAct: ThreadInspectT, flavor: ThreadFlavorT, threadInfoOut: ThreadInfoT, threadInfoOutCnt: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleThreadInfo(targetAct.toInt(), flavor.toInt(), threadInfoOut.rawAddress.toInt(), threadInfoOutCnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleError")
private external fun wasiLibcUnixBsdAppleError(): Int

public actual fun error(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleError().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBacktrace")
private external fun wasiLibcUnixBsdAppleBacktrace(p0: Int, p1: Int): Int

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    wasiLibcUnixBsdAppleBacktrace(buf.rawAddress.toInt(), sz.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBacktraceSymbols")
private external fun wasiLibcUnixBsdAppleBacktraceSymbols(p0: Int, p1: Int): Int

public actual fun backtraceSymbols(addrs: ConstPtr, sz: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleBacktraceSymbols(addrs.rawAddress.toInt(), sz.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBacktraceSymbolsFd")
private external fun wasiLibcUnixBsdAppleBacktraceSymbolsFd(p0: Int, p1: Int, p2: Int)

public actual fun backtraceSymbolsFd(addrs: ConstPtr, sz: CInt, fd: CInt) {
    wasiLibcUnixBsdAppleBacktraceSymbolsFd(addrs.rawAddress.toInt(), sz.toInt(), fd.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBacktraceFromFp")
private external fun wasiLibcUnixBsdAppleBacktraceFromFp(p0: Int, p1: Int, p2: Int): Int

public actual fun backtraceFromFp(startfp: MutPtr, array: MutPtr, size: CInt): CInt =
    wasiLibcUnixBsdAppleBacktraceFromFp(startfp.rawAddress.toInt(), array.rawAddress.toInt(), size.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBacktraceImageOffsets")
private external fun wasiLibcUnixBsdAppleBacktraceImageOffsets(p0: Int, p1: Int, p2: Int)

public actual fun backtraceImageOffsets(array: ConstPtr, imageOffsets: MutPtr, size: CInt) {
    wasiLibcUnixBsdAppleBacktraceImageOffsets(array.rawAddress.toInt(), imageOffsets.rawAddress.toInt(), size.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBacktraceAsync")
private external fun wasiLibcUnixBsdAppleBacktraceAsync(p0: Int, p1: Long, p2: Int): Long

public actual fun backtraceAsync(array: MutPtr, length: SizeT, taskId: MutPtr): SizeT =
    wasiLibcUnixBsdAppleBacktraceAsync(array.rawAddress.toInt(), length.toLong(), taskId.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleStatfs")
private external fun wasiLibcUnixBsdAppleStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixBsdAppleStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFstatfs")
private external fun wasiLibcUnixBsdAppleFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdAppleFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleKevent")
private external fun wasiLibcUnixBsdAppleKevent(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdAppleKevent(kq.toInt(), changelist.rawAddress.toInt(), nchanges.toInt(), eventlist.rawAddress.toInt(), nevents.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleKevent64")
private external fun wasiLibcUnixBsdAppleKevent64(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun kevent64(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, flags: CUint, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdAppleKevent64(kq.toInt(), changelist.rawAddress.toInt(), nchanges.toInt(), eventlist.rawAddress.toInt(), nevents.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMount")
private external fun wasiLibcUnixBsdAppleMount(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr): CInt =
    wasiLibcUnixBsdAppleMount(src.rawAddress.toInt(), target.rawAddress.toInt(), flags.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFmount")
private external fun wasiLibcUnixBsdAppleFmount(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fmount(src: ConstPtr, fd: CInt, flags: CInt, data: MutPtr): CInt =
    wasiLibcUnixBsdAppleFmount(src.rawAddress.toInt(), fd.toInt(), flags.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePtrace")
private external fun wasiLibcUnixBsdApplePtrace(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    wasiLibcUnixBsdApplePtrace(request.toInt(), pid, addr.rawAddress.toInt(), data.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleQuotactl")
private external fun wasiLibcUnixBsdAppleQuotactl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun quotactl(special: ConstPtr, cmd: CInt, id: CInt, data: MutPtr): CInt =
    wasiLibcUnixBsdAppleQuotactl(special.rawAddress.toInt(), cmd.toInt(), id.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSethostname")
private external fun wasiLibcUnixBsdAppleSethostname(p0: Int, p1: Int): Int

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixBsdAppleSethostname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSendfile")
private external fun wasiLibcUnixBsdAppleSendfile(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Int

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, len: MutPtr, hdtr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdAppleSendfile(fd.toInt(), s.toInt(), offset, len.rawAddress.toInt(), hdtr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFutimens")
private external fun wasiLibcUnixBsdAppleFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixBsdAppleFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleUtimensat")
private external fun wasiLibcUnixBsdAppleUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixBsdAppleUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleOpenpty")
private external fun wasiLibcUnixBsdAppleOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixBsdAppleOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleForkpty")
private external fun wasiLibcUnixBsdAppleForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixBsdAppleForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleLoginTty")
private external fun wasiLibcUnixBsdAppleLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixBsdAppleLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDuplocale")
private external fun wasiLibcUnixBsdAppleDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdAppleDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFreelocale")
private external fun wasiLibcUnixBsdAppleFreelocale(p0: Int): Int

public actual fun freelocale(loc: LocaleT): CInt =
    wasiLibcUnixBsdAppleFreelocale(loc.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleLocaleconvL")
private external fun wasiLibcUnixBsdAppleLocaleconvL(p0: Int): Int

public actual fun localeconvL(loc: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleLocaleconvL(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNewlocale")
private external fun wasiLibcUnixBsdAppleNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdAppleNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleUselocale")
private external fun wasiLibcUnixBsdAppleUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdAppleUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleQuerylocale")
private external fun wasiLibcUnixBsdAppleQuerylocale(p0: Int, p1: Int): Int

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr(wasiLibcUnixBsdAppleQuerylocale(mask.toInt(), loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetpriority")
private external fun wasiLibcUnixBsdAppleGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixBsdAppleGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetpriority")
private external fun wasiLibcUnixBsdAppleSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixBsdAppleSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetdomainname")
private external fun wasiLibcUnixBsdAppleGetdomainname(p0: Int, p1: Int): Int

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    wasiLibcUnixBsdAppleGetdomainname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetdomainname")
private external fun wasiLibcUnixBsdAppleSetdomainname(p0: Int, p1: Int): Int

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixBsdAppleSetdomainname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePreadv")
private external fun wasiLibcUnixBsdApplePreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixBsdApplePreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePwritev")
private external fun wasiLibcUnixBsdApplePwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixBsdApplePwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetxattr")
private external fun wasiLibcUnixBsdAppleGetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Int): Long

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    wasiLibcUnixBsdAppleGetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), position.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFgetxattr")
private external fun wasiLibcUnixBsdAppleFgetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Int): Long

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    wasiLibcUnixBsdAppleFgetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), position.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetxattr")
private external fun wasiLibcUnixBsdAppleSetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Int): Int

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    wasiLibcUnixBsdAppleSetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), position.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFsetxattr")
private external fun wasiLibcUnixBsdAppleFsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Int): Int

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    wasiLibcUnixBsdAppleFsetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), position.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleListxattr")
private external fun wasiLibcUnixBsdAppleListxattr(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    wasiLibcUnixBsdAppleListxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFlistxattr")
private external fun wasiLibcUnixBsdAppleFlistxattr(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    wasiLibcUnixBsdAppleFlistxattr(filedes.toInt(), list.rawAddress.toInt(), size.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleRemovexattr")
private external fun wasiLibcUnixBsdAppleRemovexattr(p0: Int, p1: Int, p2: Int): Int

public actual fun removexattr(path: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixBsdAppleRemovexattr(path.rawAddress.toInt(), name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleRenamexNp")
private external fun wasiLibcUnixBsdAppleRenamexNp(p0: Int, p1: Int, p2: Int): Int

public actual fun renamexNp(from: ConstPtr, to: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixBsdAppleRenamexNp(from.rawAddress.toInt(), to.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleRenameatxNp")
private external fun wasiLibcUnixBsdAppleRenameatxNp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun renameatxNp(fromfd: CInt, from: ConstPtr, tofd: CInt, to: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixBsdAppleRenameatxNp(fromfd.toInt(), from.rawAddress.toInt(), tofd.toInt(), to.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFremovexattr")
private external fun wasiLibcUnixBsdAppleFremovexattr(p0: Int, p1: Int, p2: Int): Int

public actual fun fremovexattr(filedes: CInt, name: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixBsdAppleFremovexattr(filedes.toInt(), name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetgrouplist")
private external fun wasiLibcUnixBsdAppleGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(name: ConstPtr, basegid: CInt, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixBsdAppleGetgrouplist(name.rawAddress.toInt(), basegid.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleInitgroups")
private external fun wasiLibcUnixBsdAppleInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, basegroup: CInt): CInt =
    wasiLibcUnixBsdAppleInitgroups(user.rawAddress.toInt(), basegroup.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleWaitid")
private external fun wasiLibcUnixBsdAppleWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixBsdAppleWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBrk")
private external fun wasiLibcUnixBsdAppleBrk(p0: Int): Int

public actual fun brk(addr: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleBrk(addr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSbrk")
private external fun wasiLibcUnixBsdAppleSbrk(p0: Int): Int

public actual fun sbrk(increment: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleSbrk(increment.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSettimeofday")
private external fun wasiLibcUnixBsdAppleSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixBsdAppleSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDyldImageCount")
private external fun wasiLibcUnixBsdAppleDyldImageCount(): Int

public actual fun dyldImageCount(): UInt =
    wasiLibcUnixBsdAppleDyldImageCount().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDyldGetImageHeader")
private external fun wasiLibcUnixBsdAppleDyldGetImageHeader(p0: Int): Int

public actual fun dyldGetImageHeader(imageIndex: UInt): ConstPtr =
    ConstPtr(wasiLibcUnixBsdAppleDyldGetImageHeader(imageIndex.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDyldGetImageVmaddrSlide")
private external fun wasiLibcUnixBsdAppleDyldGetImageVmaddrSlide(p0: Int): Long

public actual fun dyldGetImageVmaddrSlide(imageIndex: UInt): IntptrT =
    wasiLibcUnixBsdAppleDyldGetImageVmaddrSlide(imageIndex.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDyldGetImageName")
private external fun wasiLibcUnixBsdAppleDyldGetImageName(p0: Int): Int

public actual fun dyldGetImageName(imageIndex: UInt): ConstPtr =
    ConstPtr(wasiLibcUnixBsdAppleDyldGetImageName(imageIndex.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawn")
private external fun wasiLibcUnixBsdApplePosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnp")
private external fun wasiLibcUnixBsdApplePosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrInit")
private external fun wasiLibcUnixBsdApplePosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrDestroy")
private external fun wasiLibcUnixBsdApplePosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixBsdApplePosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixBsdApplePosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrGetsigmask")
private external fun wasiLibcUnixBsdApplePosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrSetsigmask")
private external fun wasiLibcUnixBsdApplePosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrGetflags")
private external fun wasiLibcUnixBsdApplePosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrSetflags")
private external fun wasiLibcUnixBsdApplePosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrGetpgroup")
private external fun wasiLibcUnixBsdApplePosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrSetpgroup")
private external fun wasiLibcUnixBsdApplePosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrSetarchprefNp")
private external fun wasiLibcUnixBsdApplePosixSpawnattrSetarchprefNp(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnattrSetarchprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrSetarchprefNp(attr.rawAddress.toInt(), count.toLong(), pref.rawAddress.toInt(), subpref.rawAddress.toInt(), ocount.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrGetarchprefNp")
private external fun wasiLibcUnixBsdApplePosixSpawnattrGetarchprefNp(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnattrGetarchprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrGetarchprefNp(attr.rawAddress.toInt(), count.toLong(), pref.rawAddress.toInt(), subpref.rawAddress.toInt(), ocount.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrGetbinprefNp")
private external fun wasiLibcUnixBsdApplePosixSpawnattrGetbinprefNp(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun posixSpawnattrGetbinprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrGetbinprefNp(attr.rawAddress.toInt(), count.toLong(), pref.rawAddress.toInt(), ocount.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnattrSetbinprefNp")
private external fun wasiLibcUnixBsdApplePosixSpawnattrSetbinprefNp(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun posixSpawnattrSetbinprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnattrSetbinprefNp(attr.rawAddress.toInt(), count.toLong(), pref.rawAddress.toInt(), ocount.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnFileActionsInit")
private external fun wasiLibcUnixBsdApplePosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixBsdApplePosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixBsdApplePosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixBsdApplePosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixBsdApplePosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixBsdApplePosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixBsdApplePosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdApplePosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixBsdApplePosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixBsdApplePosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleUname")
private external fun wasiLibcUnixBsdAppleUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixBsdAppleUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleConnectx")
private external fun wasiLibcUnixBsdAppleConnectx(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int): Int

public actual fun connectx(socket: CInt, endpoints: ConstPtr, associd: SaeAssocidT, flags: CUint, iov: ConstPtr, iovcnt: CUint, len: MutPtr, connid: MutPtr): CInt =
    wasiLibcUnixBsdAppleConnectx(socket.toInt(), endpoints.rawAddress.toInt(), associd.toInt(), flags.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), len.rawAddress.toInt(), connid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDisconnectx")
private external fun wasiLibcUnixBsdAppleDisconnectx(p0: Int, p1: Int, p2: Int): Int

public actual fun disconnectx(socket: CInt, associd: SaeAssocidT, connid: SaeConnidT): CInt =
    wasiLibcUnixBsdAppleDisconnectx(socket.toInt(), associd.toInt(), connid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNtpAdjtime")
private external fun wasiLibcUnixBsdAppleNtpAdjtime(p0: Int): Int

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasiLibcUnixBsdAppleNtpAdjtime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNtpGettime")
private external fun wasiLibcUnixBsdAppleNtpGettime(p0: Int): Int

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasiLibcUnixBsdAppleNtpGettime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetmntinfo")
private external fun wasiLibcUnixBsdAppleGetmntinfo(p0: Int, p1: Int): Int

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdAppleGetmntinfo(mntbufp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetfsstat")
private external fun wasiLibcUnixBsdAppleGetfsstat(p0: Int, p1: Int, p2: Int): Int

public actual fun getfsstat(mntbufp: MutPtr, bufsize: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdAppleGetfsstat(mntbufp.rawAddress.toInt(), bufsize.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleClonefile")
private external fun wasiLibcUnixBsdAppleClonefile(p0: Int, p1: Int, p2: Int): Int

public actual fun clonefile(src: ConstPtr, dst: ConstPtr, flags: UInt): CInt =
    wasiLibcUnixBsdAppleClonefile(src.rawAddress.toInt(), dst.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleClonefileat")
private external fun wasiLibcUnixBsdAppleClonefileat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun clonefileat(srcDirfd: CInt, src: ConstPtr, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    wasiLibcUnixBsdAppleClonefileat(srcDirfd.toInt(), src.rawAddress.toInt(), dstDirfd.toInt(), dst.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFclonefileat")
private external fun wasiLibcUnixBsdAppleFclonefileat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fclonefileat(srcfd: CInt, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    wasiLibcUnixBsdAppleFclonefileat(srcfd.toInt(), dstDirfd.toInt(), dst.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCopyfile")
private external fun wasiLibcUnixBsdAppleCopyfile(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun copyfile(from: ConstPtr, to: ConstPtr, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    wasiLibcUnixBsdAppleCopyfile(from.rawAddress.toInt(), to.rawAddress.toInt(), state.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFcopyfile")
private external fun wasiLibcUnixBsdAppleFcopyfile(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fcopyfile(from: CInt, to: CInt, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    wasiLibcUnixBsdAppleFcopyfile(from.toInt(), to.toInt(), state.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCopyfileStateFree")
private external fun wasiLibcUnixBsdAppleCopyfileStateFree(p0: Int): Int

public actual fun copyfileStateFree(s: CopyfileStateT): CInt =
    wasiLibcUnixBsdAppleCopyfileStateFree(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCopyfileStateAlloc")
private external fun wasiLibcUnixBsdAppleCopyfileStateAlloc(): Int

public actual fun copyfileStateAlloc(): CopyfileStateT =
    MutPtr(wasiLibcUnixBsdAppleCopyfileStateAlloc().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCopyfileStateGet")
private external fun wasiLibcUnixBsdAppleCopyfileStateGet(p0: Int, p1: Int, p2: Int): Int

public actual fun copyfileStateGet(s: CopyfileStateT, flags: UInt, dst: MutPtr): CInt =
    wasiLibcUnixBsdAppleCopyfileStateGet(s.rawAddress.toInt(), flags.toInt(), dst.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCopyfileStateSet")
private external fun wasiLibcUnixBsdAppleCopyfileStateSet(p0: Int, p1: Int, p2: Int): Int

public actual fun copyfileStateSet(s: CopyfileStateT, flags: UInt, src: ConstPtr): CInt =
    wasiLibcUnixBsdAppleCopyfileStateSet(s.rawAddress.toInt(), flags.toInt(), src.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMachErrorString")
private external fun wasiLibcUnixBsdAppleMachErrorString(p0: Int): Int

public actual fun machErrorString(errorValue: MachErrorT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMachErrorString(errorValue.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMemsetS")
private external fun wasiLibcUnixBsdAppleMemsetS(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasiLibcUnixBsdAppleMemsetS(s.rawAddress.toInt(), smax.toLong(), c.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMemsetPattern4")
private external fun wasiLibcUnixBsdAppleMemsetPattern4(p0: Int, p1: Int, p2: Long)

public actual fun memsetPattern4(b: MutPtr, pattern4: ConstPtr, len: SizeT) {
    wasiLibcUnixBsdAppleMemsetPattern4(b.rawAddress.toInt(), pattern4.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMemsetPattern8")
private external fun wasiLibcUnixBsdAppleMemsetPattern8(p0: Int, p1: Int, p2: Long)

public actual fun memsetPattern8(b: MutPtr, pattern8: ConstPtr, len: SizeT) {
    wasiLibcUnixBsdAppleMemsetPattern8(b.rawAddress.toInt(), pattern8.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMemsetPattern16")
private external fun wasiLibcUnixBsdAppleMemsetPattern16(p0: Int, p1: Int, p2: Long)

public actual fun memsetPattern16(b: MutPtr, pattern16: ConstPtr, len: SizeT) {
    wasiLibcUnixBsdAppleMemsetPattern16(b.rawAddress.toInt(), pattern16.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleStrtonum")
private external fun wasiLibcUnixBsdAppleStrtonum(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun strtonum(numstr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstrp: MutPtr): CLonglong =
    wasiLibcUnixBsdAppleStrtonum(numstr.rawAddress.toInt(), minval.toLong(), maxval.toLong(), errstrp.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMstats")
private external fun wasiLibcUnixBsdAppleMstats(p0: Int)

public actual fun mstats(): Mstats {
    val kmRetLayout = Mstats.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixBsdAppleMstats(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocPrintf")
private external fun wasiLibcUnixBsdAppleMallocPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long)

public actual fun mallocPrintf(format: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixBsdAppleMallocPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneCheck")
private external fun wasiLibcUnixBsdAppleMallocZoneCheck(p0: Int): Int

public actual fun mallocZoneCheck(zone: MutPtr): BooleanT =
    wasiLibcUnixBsdAppleMallocZoneCheck(zone.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZonePrint")
private external fun wasiLibcUnixBsdAppleMallocZonePrint(p0: Int, p1: Int)

public actual fun mallocZonePrint(zone: MutPtr, verbose: BooleanT) {
    wasiLibcUnixBsdAppleMallocZonePrint(zone.rawAddress.toInt(), verbose.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneStatistics")
private external fun wasiLibcUnixBsdAppleMallocZoneStatistics(p0: Int, p1: Int)

public actual fun mallocZoneStatistics(zone: MutPtr, stats: MutPtr) {
    wasiLibcUnixBsdAppleMallocZoneStatistics(zone.rawAddress.toInt(), stats.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneLog")
private external fun wasiLibcUnixBsdAppleMallocZoneLog(p0: Int, p1: Int)

public actual fun mallocZoneLog(zone: MutPtr, address: MutPtr) {
    wasiLibcUnixBsdAppleMallocZoneLog(zone.rawAddress.toInt(), address.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZonePrintPtrInfo")
private external fun wasiLibcUnixBsdAppleMallocZonePrintPtrInfo(p0: Int)

public actual fun mallocZonePrintPtrInfo(ptr: MutPtr) {
    wasiLibcUnixBsdAppleMallocZonePrintPtrInfo(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocDefaultZone")
private external fun wasiLibcUnixBsdAppleMallocDefaultZone(): Int

public actual fun mallocDefaultZone(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMallocDefaultZone().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneFromPtr")
private external fun wasiLibcUnixBsdAppleMallocZoneFromPtr(p0: Int): Int

public actual fun mallocZoneFromPtr(ptr: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMallocZoneFromPtr(ptr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneMalloc")
private external fun wasiLibcUnixBsdAppleMallocZoneMalloc(p0: Int, p1: Long): Int

public actual fun mallocZoneMalloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMallocZoneMalloc(zone.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneValloc")
private external fun wasiLibcUnixBsdAppleMallocZoneValloc(p0: Int, p1: Long): Int

public actual fun mallocZoneValloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMallocZoneValloc(zone.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneCalloc")
private external fun wasiLibcUnixBsdAppleMallocZoneCalloc(p0: Int, p1: Long, p2: Long): Int

public actual fun mallocZoneCalloc(zone: MutPtr, numItems: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMallocZoneCalloc(zone.rawAddress.toInt(), numItems.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneRealloc")
private external fun wasiLibcUnixBsdAppleMallocZoneRealloc(p0: Int, p1: Int, p2: Long): Int

public actual fun mallocZoneRealloc(zone: MutPtr, ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMallocZoneRealloc(zone.rawAddress.toInt(), ptr.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocZoneFree")
private external fun wasiLibcUnixBsdAppleMallocZoneFree(p0: Int, p1: Int)

public actual fun mallocZoneFree(zone: MutPtr, ptr: MutPtr) {
    wasiLibcUnixBsdAppleMallocZoneFree(zone.rawAddress.toInt(), ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcListpids")
private external fun wasiLibcUnixBsdAppleProcListpids(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procListpids(t: UInt, typeinfo: UInt, buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcListpids(t.toInt(), typeinfo.toInt(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcListallpids")
private external fun wasiLibcUnixBsdAppleProcListallpids(p0: Int, p1: Int): Int

public actual fun procListallpids(buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcListallpids(buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcListpgrppids")
private external fun wasiLibcUnixBsdAppleProcListpgrppids(p0: Int, p1: Int, p2: Int): Int

public actual fun procListpgrppids(pgrpid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcListpgrppids(pgrpid, buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcListchildpids")
private external fun wasiLibcUnixBsdAppleProcListchildpids(p0: Int, p1: Int, p2: Int): Int

public actual fun procListchildpids(ppid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcListchildpids(ppid, buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcPidinfo")
private external fun wasiLibcUnixBsdAppleProcPidinfo(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun procPidinfo(pid: CInt, flavor: CInt, arg: ULong, buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcPidinfo(pid.toInt(), flavor.toInt(), arg.toLong(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcPidfdinfo")
private external fun wasiLibcUnixBsdAppleProcPidfdinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun procPidfdinfo(pid: CInt, fd: CInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcPidfdinfo(pid.toInt(), fd.toInt(), flavor.toInt(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcPidfileportinfo")
private external fun wasiLibcUnixBsdAppleProcPidfileportinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun procPidfileportinfo(pid: CInt, fileport: UInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    wasiLibcUnixBsdAppleProcPidfileportinfo(pid.toInt(), fileport.toInt(), flavor.toInt(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcPidpath")
private external fun wasiLibcUnixBsdAppleProcPidpath(p0: Int, p1: Int, p2: Int): Int

public actual fun procPidpath(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    wasiLibcUnixBsdAppleProcPidpath(pid.toInt(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcName")
private external fun wasiLibcUnixBsdAppleProcName(p0: Int, p1: Int, p2: Int): Int

public actual fun procName(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    wasiLibcUnixBsdAppleProcName(pid.toInt(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcRegionfilename")
private external fun wasiLibcUnixBsdAppleProcRegionfilename(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun procRegionfilename(pid: CInt, address: ULong, buffer: MutPtr, buffersize: UInt): CInt =
    wasiLibcUnixBsdAppleProcRegionfilename(pid.toInt(), address.toLong(), buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcKmsgbuf")
private external fun wasiLibcUnixBsdAppleProcKmsgbuf(p0: Int, p1: Int): Int

public actual fun procKmsgbuf(buffer: MutPtr, buffersize: UInt): CInt =
    wasiLibcUnixBsdAppleProcKmsgbuf(buffer.rawAddress.toInt(), buffersize.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcLibversion")
private external fun wasiLibcUnixBsdAppleProcLibversion(p0: Int, p1: Int): Int

public actual fun procLibversion(major: MutPtr, minor: MutPtr): CInt =
    wasiLibcUnixBsdAppleProcLibversion(major.rawAddress.toInt(), minor.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcPidRusage")
private external fun wasiLibcUnixBsdAppleProcPidRusage(p0: Int, p1: Int, p2: Int): Int

public actual fun procPidRusage(pid: CInt, flavor: CInt, buffer: MutPtr): CInt =
    wasiLibcUnixBsdAppleProcPidRusage(pid.toInt(), flavor.toInt(), buffer.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcSetNoSmt")
private external fun wasiLibcUnixBsdAppleProcSetNoSmt(): Int

public actual fun procSetNoSmt(): CInt =
    wasiLibcUnixBsdAppleProcSetNoSmt().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcSetthreadNoSmt")
private external fun wasiLibcUnixBsdAppleProcSetthreadNoSmt(): Int

public actual fun procSetthreadNoSmt(): CInt =
    wasiLibcUnixBsdAppleProcSetthreadNoSmt().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcSetCsm")
private external fun wasiLibcUnixBsdAppleProcSetCsm(p0: Int): Int

public actual fun procSetCsm(flags: UInt): CInt =
    wasiLibcUnixBsdAppleProcSetCsm(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleProcSetthreadCsm")
private external fun wasiLibcUnixBsdAppleProcSetthreadCsm(p0: Int): Int

public actual fun procSetthreadCsm(flags: UInt): CInt =
    wasiLibcUnixBsdAppleProcSetthreadCsm(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGethostuuid")
private external fun wasiLibcUnixBsdAppleGethostuuid(p0: Int, p1: Int): Int

public actual fun gethostuuid(id: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdAppleGethostuuid(id.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGethostid")
private external fun wasiLibcUnixBsdAppleGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixBsdAppleGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSethostid")
private external fun wasiLibcUnixBsdAppleSethostid(p0: Long)

public actual fun sethostid(hostid: CLong) {
    wasiLibcUnixBsdAppleSethostid(hostid.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleCCRandomGenerateBytes")
private external fun wasiLibcUnixBsdAppleCCRandomGenerateBytes(p0: Int, p1: Long): Int

public actual fun cCRandomGenerateBytes(bytes: MutPtr, size: SizeT): CCRNGStatus =
    wasiLibcUnixBsdAppleCCRandomGenerateBytes(bytes.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetentropy")
private external fun wasiLibcUnixBsdAppleGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixBsdAppleGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNsgetExecutablePath")
private external fun wasiLibcUnixBsdAppleNsgetExecutablePath(p0: Int, p1: Int): Int

public actual fun nsgetExecutablePath(buf: MutPtr, bufsize: MutPtr): CInt =
    wasiLibcUnixBsdAppleNsgetExecutablePath(buf.rawAddress.toInt(), bufsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNsgetArgv")
private external fun wasiLibcUnixBsdAppleNsgetArgv(): Int

public actual fun nsgetArgv(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleNsgetArgv().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNsgetArgc")
private external fun wasiLibcUnixBsdAppleNsgetArgc(): Int

public actual fun nsgetArgc(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleNsgetArgc().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNsgetEnviron")
private external fun wasiLibcUnixBsdAppleNsgetEnviron(): Int

public actual fun nsgetEnviron(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleNsgetEnviron().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleNsgetProgname")
private external fun wasiLibcUnixBsdAppleNsgetProgname(): Int

public actual fun nsgetProgname(): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleNsgetProgname().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMachVmMap")
private external fun wasiLibcUnixBsdAppleMachVmMap(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Int, p6: Long, p7: Int, p8: Int, p9: Int, p10: Int): Int

public actual fun machVmMap(targetTask: VmMapT, address: MutPtr, size: MachVmSizeT, mask: MachVmOffsetT, flags: CInt, obj: MemEntryNamePortT, offset: MemoryObjectOffsetT, copy: BooleanT, curProtection: VmProtT, maxProtection: VmProtT, inheritance: VmInheritT): KernReturnT =
    wasiLibcUnixBsdAppleMachVmMap(targetTask.toInt(), address.rawAddress.toInt(), size.toLong(), mask.toLong(), flags.toInt(), obj.toInt(), offset.toLong(), copy.toInt(), curProtection.toInt(), maxProtection.toInt(), inheritance.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleVmAllocate")
private external fun wasiLibcUnixBsdAppleVmAllocate(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun vmAllocate(targetTask: VmMapT, address: MutPtr, size: VmSizeT, flags: CInt): KernReturnT =
    wasiLibcUnixBsdAppleVmAllocate(targetTask.toInt(), address.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleVmDeallocate")
private external fun wasiLibcUnixBsdAppleVmDeallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun vmDeallocate(targetTask: VmMapT, address: VmAddressT, size: VmSizeT): KernReturnT =
    wasiLibcUnixBsdAppleVmDeallocate(targetTask.toInt(), address.toLong(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleHostStatistics64")
private external fun wasiLibcUnixBsdAppleHostStatistics64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun hostStatistics64(hostPriv: HostT, flavor: HostFlavorT, hostInfo64Out: HostInfo64T, hostInfo64OutCnt: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleHostStatistics64(hostPriv.toInt(), flavor.toInt(), hostInfo64Out.rawAddress.toInt(), hostInfo64OutCnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleHostProcessorInfo")
private external fun wasiLibcUnixBsdAppleHostProcessorInfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun hostProcessorInfo(host: HostT, flavor: ProcessorFlavorT, outProcessorCount: MutPtr, outProcessorInfo: MutPtr, outProcessorInfoCnt: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleHostProcessorInfo(host.toInt(), flavor.toInt(), outProcessorCount.rawAddress.toInt(), outProcessorInfo.rawAddress.toInt(), outProcessorInfoCnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleTaskForPid")
private external fun wasiLibcUnixBsdAppleTaskForPid(p0: Int, p1: Int, p2: Int): Int

public actual fun taskForPid(host: MachPortT, pid: PidT, task: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleTaskForPid(host.toInt(), pid, task.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleTaskInfo")
private external fun wasiLibcUnixBsdAppleTaskInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun taskInfo(host: MachPortT, flavor: TaskFlavorT, taskInfoOut: TaskInfoT, taskInfoCount: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleTaskInfo(host.toInt(), flavor.toInt(), taskInfoOut.rawAddress.toInt(), taskInfoCount.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleTaskCreate")
private external fun wasiLibcUnixBsdAppleTaskCreate(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun taskCreate(targetTask: TaskT, ledgers: LedgerArrayT, ledgersCnt: MachMsgTypeNumberT, inheritMemory: BooleanT, childTask: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleTaskCreate(targetTask.toInt(), ledgers.rawAddress.toInt(), ledgersCnt.toInt(), inheritMemory.toInt(), childTask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleTaskTerminate")
private external fun wasiLibcUnixBsdAppleTaskTerminate(p0: Int): Int

public actual fun taskTerminate(targetTask: TaskT): KernReturnT =
    wasiLibcUnixBsdAppleTaskTerminate(targetTask.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleTaskThreads")
private external fun wasiLibcUnixBsdAppleTaskThreads(p0: Int, p1: Int, p2: Int): Int

public actual fun taskThreads(targetTask: TaskInspectT, actList: MutPtr, actListCnt: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleTaskThreads(targetTask.toInt(), actList.rawAddress.toInt(), actListCnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleHostStatistics")
private external fun wasiLibcUnixBsdAppleHostStatistics(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun hostStatistics(hostPriv: HostT, flavor: HostFlavorT, hostInfoOut: HostInfoT, hostInfoOutCnt: MutPtr): KernReturnT =
    wasiLibcUnixBsdAppleHostStatistics(hostPriv.toInt(), flavor.toInt(), hostInfoOut.rawAddress.toInt(), hostInfoOutCnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSysdirStartSearchPathEnumeration")
private external fun wasiLibcUnixBsdAppleSysdirStartSearchPathEnumeration(p0: Int, p1: Int): Int

public actual fun sysdirStartSearchPathEnumeration(dir: SysdirSearchPathDirectoryT, domainMask: SysdirSearchPathDomainMaskT): SysdirSearchPathEnumerationState =
    wasiLibcUnixBsdAppleSysdirStartSearchPathEnumeration(dir.toInt(), domainMask.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSysdirGetNextSearchPathEnumeration")
private external fun wasiLibcUnixBsdAppleSysdirGetNextSearchPathEnumeration(p0: Int, p1: Int): Int

public actual fun sysdirGetNextSearchPathEnumeration(state: SysdirSearchPathEnumerationState, path: MutPtr): SysdirSearchPathEnumerationState =
    wasiLibcUnixBsdAppleSysdirGetNextSearchPathEnumeration(state.toInt(), path.rawAddress.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetattrlist")
private external fun wasiLibcUnixBsdAppleGetattrlist(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasiLibcUnixBsdAppleGetattrlist(path.rawAddress.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFgetattrlist")
private external fun wasiLibcUnixBsdAppleFgetattrlist(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasiLibcUnixBsdAppleFgetattrlist(fd.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetattrlistat")
private external fun wasiLibcUnixBsdAppleGetattrlistat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long): Int

public actual fun getattrlistat(fd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: CUlong): CInt =
    wasiLibcUnixBsdAppleGetattrlistat(fd.toInt(), path.rawAddress.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetattrlist")
private external fun wasiLibcUnixBsdAppleSetattrlist(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun setattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasiLibcUnixBsdAppleSetattrlist(path.rawAddress.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFsetattrlist")
private external fun wasiLibcUnixBsdAppleFsetattrlist(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fsetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasiLibcUnixBsdAppleFsetattrlist(fd.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleSetattrlistat")
private external fun wasiLibcUnixBsdAppleSetattrlistat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Int

public actual fun setattrlistat(dirFd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasiLibcUnixBsdAppleSetattrlistat(dirFd.toInt(), path.rawAddress.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleGetattrlistbulk")
private external fun wasiLibcUnixBsdAppleGetattrlistbulk(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long): Int

public actual fun getattrlistbulk(dirfd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: ULong): CInt =
    wasiLibcUnixBsdAppleGetattrlistbulk(dirfd.toInt(), attrList.rawAddress.toInt(), attrBuf.rawAddress.toInt(), attrBufSize.toLong(), options.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocSize")
private external fun wasiLibcUnixBsdAppleMallocSize(p0: Int): Long

public actual fun mallocSize(ptr: ConstPtr): SizeT =
    wasiLibcUnixBsdAppleMallocSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMallocGoodSize")
private external fun wasiLibcUnixBsdAppleMallocGoodSize(p0: Long): Long

public actual fun mallocGoodSize(size: SizeT): SizeT =
    wasiLibcUnixBsdAppleMallocGoodSize(size.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleDirname")
private external fun wasiLibcUnixBsdAppleDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleBasename")
private external fun wasiLibcUnixBsdAppleBasename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMkfifoat")
private external fun wasiLibcUnixBsdAppleMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixBsdAppleMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMknodat")
private external fun wasiLibcUnixBsdAppleMknodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixBsdAppleMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleFreadlink")
private external fun wasiLibcUnixBsdAppleFreadlink(p0: Int, p1: Int, p2: Long): Int

public actual fun freadlink(fd: CInt, buf: MutPtr, size: SizeT): CInt =
    wasiLibcUnixBsdAppleFreadlink(fd.toInt(), buf.rawAddress.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleExecvP")
private external fun wasiLibcUnixBsdAppleExecvP(p0: Int, p1: Int, p2: Int): Int

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcUnixBsdAppleExecvP(file.rawAddress.toInt(), searchPath.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleQsortR")
private external fun wasiLibcUnixBsdAppleQsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasiLibcUnixBsdAppleQsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), arg.rawAddress.toInt(), (compar?.rawAddress ?: 0L).toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleClockSettime")
private external fun wasiLibcUnixBsdAppleClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixBsdAppleClockSettime(clockId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleMemmem")
private external fun wasiLibcUnixBsdAppleMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdAppleMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleTaskSetInfo")
private external fun wasiLibcUnixBsdAppleTaskSetInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun taskSetInfo(targetTask: TaskT, flavor: TaskFlavorT, taskInfoIn: TaskInfoT, taskInfoInCnt: MachMsgTypeNumberT): KernReturnT =
    wasiLibcUnixBsdAppleTaskSetInfo(targetTask.toInt(), flavor.toInt(), taskInfoIn.rawAddress.toInt(), taskInfoInCnt.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleIconvOpen")
private external fun wasiLibcUnixBsdAppleIconvOpen(p0: Int, p1: Int): Int

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasiLibcUnixBsdAppleIconvOpen(tocode.rawAddress.toInt(), fromcode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleIconv")
private external fun wasiLibcUnixBsdAppleIconv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Long

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasiLibcUnixBsdAppleIconv(cd.rawAddress.toInt(), inbuf.rawAddress.toInt(), inbytesleft.rawAddress.toInt(), outbuf.rawAddress.toInt(), outbytesleft.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAppleIconvClose")
private external fun wasiLibcUnixBsdAppleIconvClose(p0: Int): Int

public actual fun iconvClose(cd: IconvT): CInt =
    wasiLibcUnixBsdAppleIconvClose(cd.rawAddress.toInt()).toCInt()
