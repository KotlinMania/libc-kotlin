package io.github.kotlinmania.libc.unix.bsd.apple

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CMSG_FIRSTHDR
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.Cmsghdr
import io.github.kotlinmania.libc.unix.bsd.Msghdr
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64.BooleanT
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull

public fun interface QsortRComparCallback {
    public operator fun invoke(arg0: MutPtr, arg1: ConstPtr, arg2: ConstPtr): CInt
}

internal fun darwinAlign32(p: Int): Int {
    val DARWIN_ALIGNBYTES32: Int = sizeOf<UInt>(typeLayoutT = PrimitiveLayouts.U32) - 1
    return (p + DARWIN_ALIGNBYTES32) and DARWIN_ALIGNBYTES32.inv()
}

public fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr {
    if (cmsg.isNull()) {
        return CMSG_FIRSTHDR(mhdr)
    }
    val cmsgLen = ((UnresolvedTypeLayout<Cmsghdr>()).readNative((cmsg).rawAddress).cmsgLen).toInt()
    val next = cmsg.rawAddress.toInt() + darwinAlign32(cmsgLen)
    val max = ((UnresolvedTypeLayout<Msghdr>()).readNative((mhdr).rawAddress).msgControl).rawAddress.toInt() + ((UnresolvedTypeLayout<Msghdr>()).readNative((mhdr).rawAddress).msgControllen).toInt()
    return if (next + darwinAlign32(sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>())) > max) {
        MutPtr(0L)
    } else {
        MutPtr(next.toLong())
    }
}

public fun cmsgData(cmsg: ConstPtr): MutPtr = (MutPtr(cmsg.rawAddress, cmsg.rawMeta)).add(darwinAlign32(sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>())), PrimitiveLayouts.U8)

public fun cmsgSpace(length: CUint): CUint = (darwinAlign32(sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>())) + darwinAlign32(length.toInt())).toUInt()

public fun cmsgLen(length: CUint): CUint = (darwinAlign32(sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>())) + length.toInt()).toUInt()

public fun vmMakeTag(id: UByte): UInt = (id.toUInt()) shl 24u.toInt()

public fun wstopsig(status: CInt): CInt = status shr 8

public fun wstatus(status: CInt): CInt = status and 0x7f

public fun wifcontinued(status: CInt): Boolean = wstatus(status) == WSTOPPED1 && wstopsig(status) == 0x13

public fun wifsignaled(status: CInt): Boolean = wstatus(status) != WSTOPPED1 && wstatus(status) != 0

public fun wifstopped(status: CInt): Boolean = wstatus(status) == WSTOPPED1 && wstopsig(status) != 0x13

public fun makedev(major: Int, minor: Int): DevT = (major shl 24) or minor

public fun major(dev: DevT): Int = (dev shr 24) and 0xff

public fun minor(dev: DevT): Int = dev and 0xffffff

public fun setgrent() = externSetgrent()

public fun daemon(nochdir: CInt, noclose: CInt): CInt = externDaemon(nochdir, noclose)

public fun semDestroy(sem: MutPtr): CInt = externSemDestroy(sem)

public fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt = externSemInit(sem, pshared, value)

public fun aioRead(aiocbp: MutPtr): CInt = externAioRead(aiocbp)

public fun aioWrite(aiocbp: MutPtr): CInt = externAioWrite(aiocbp)

public fun aioFsync(op: CInt, aiocbp: MutPtr): CInt = externAioFsync(op, aiocbp)

public fun aioError(aiocbp: ConstPtr): CInt = externAioError(aiocbp)

public fun aioReturn(aiocbp: MutPtr): SsizeT = externAioReturn(aiocbp)

public fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt = externAioSuspend(aiocbList, nitems, timeout)

public fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt = externAioCancel(fd, aiocbp)

public fun chflags(path: ConstPtr, flags: CUint): CInt = externChflags(path, flags)

public fun fchflags(fd: CInt, flags: CUint): CInt = externFchflags(fd, flags)

public fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt = externClockGetres(clkId, tp)

public fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt = externClockGettime(clkId, tp)

public fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt = externLioListio(mode, aiocbList, nitems, sevp)

public fun dirfd(dirp: MutPtr): CInt = externDirfd(dirp)

public fun lutimes(file: ConstPtr, times: ConstPtr): CInt = externLutimes(file, times)

public fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt = externGettimeofday(tp, tz)

public fun getutxent(): MutPtr = externGetutxent()

public fun getutxid(ut: ConstPtr): MutPtr = externGetutxid(ut)

public fun getutxline(ut: ConstPtr): MutPtr = externGetutxline(ut)

public fun pututxline(ut: ConstPtr): MutPtr = externPututxline(ut)

public fun setutxent() = externSetutxent()

public fun endutxent() = externEndutxent()

public fun utmpxname(file: ConstPtr): CInt = externUtmpxname(file)

public fun asctime(tm: ConstPtr): MutPtr = externAsctime(tm)

public fun ctime(clock: ConstPtr): MutPtr = externCtime(clock)

public fun getdate(datestr: ConstPtr): MutPtr = externGetdate(datestr)

public fun strptime(buf: ConstPtr, format: ConstPtr, timeptr: MutPtr): MutPtr = externStrptime(buf, format, timeptr)

public fun asctimeR(tm: ConstPtr, result: MutPtr): MutPtr = externAsctimeR(tm, result)

public fun ctimeR(clock: ConstPtr, result: MutPtr): MutPtr = externCtimeR(clock, result)

public fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt = externGetnameinfo(sa, salen, host, hostlen, serv, servlen, flags)

public fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt = externMincore(addr, len, vec)

public fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt = externSysctlnametomib(name, mibp, sizep)

public fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt = externMprotect(addr, len, prot)

public fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt = externSemget(key, nsems, semflg)

public fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt = externSemctl(semid, semnum, cmd, *variadicArgs)

public fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt = externSemop(semid, sops, nsops)

public fun shmOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt = externShmOpen(name, oflag, *variadicArgs)

public fun ftok(pathname: ConstPtr, projId: CInt): KeyT = externFtok(pathname, projId)

public fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr = externShmat(shmid, shmaddr, shmflg)

public fun shmdt(shmaddr: ConstPtr): CInt = externShmdt(shmaddr)

public fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt = externShmctl(shmid, cmd, buf)

public fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt = externShmget(key, size, shmflg)

public fun sysctl(name: MutPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt = externSysctl(name, namelen, oldp, oldlenp, newp, newlen)

public fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt = externSysctlbyname(name, oldp, oldlenp, newp, newlen)

public fun machAbsoluteTime(): ULong = externMachAbsoluteTime()

public fun machTimebaseInfo(info: MutPtr): CInt = externMachTimebaseInfo(info)

public fun machHostSelf(): MachPortT = externMachHostSelf()

public fun machThreadSelf(): MachPortT = externMachThreadSelf()

public fun pthreadCondTimedwaitRelativeNp(cond: MutPtr, lock: MutPtr, timeout: ConstPtr): CInt = externPthreadCondTimedwaitRelativeNp(cond, lock, timeout)

public fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt = externPthreadAttrGetscope(attr, contentionscope)

public fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt = externPthreadAttrGetstackaddr(attr, stackaddr)

public fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt = externPthreadAttrGetdetachstate(attr, detachstate)

public fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt = externPthreadAttrSetscope(attr, contentionscope)

public fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt = externPthreadAttrSetstackaddr(attr, stackaddr)

public fun pthreadSetnameNp(name: ConstPtr): CInt = externPthreadSetnameNp(name)

public fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt = externPthreadGetnameNp(thread, name, len)

public fun pthreadMachThreadNp(thread: PthreadT): MachPortT = externPthreadMachThreadNp(thread)

public fun pthreadFromMachThreadNp(port: MachPortT): PthreadT = externPthreadFromMachThreadNp(port)

public fun pthreadGetStackaddrNp(thread: PthreadT): MutPtr = externPthreadGetStackaddrNp(thread)

public fun pthreadGetStacksizeNp(thread: PthreadT): SizeT = externPthreadGetStacksizeNp(thread)

public fun pthreadMainNp(): CInt = externPthreadMainNp()

public fun pthreadThreadidNp(thread: PthreadT, threadId: MutPtr): CInt = externPthreadThreadidNp(thread, threadId)

public fun pthreadJitWriteProtectNp(enabled: CInt) = externPthreadJitWriteProtectNp(enabled)

public fun pthreadJitWriteProtectSupportedNp(): CInt = externPthreadJitWriteProtectSupportedNp()

// An array of pthreadJitWriteWithCallbackNp must declare
// the list of callbacks e.g.
// @linkSection= "__DATA_CONST,__pth_jit_func"
// static callbacks: [libc.pthreadJitWriteCallbackT; 2] = [nativeJitWriteCb,
// std.mem.transmute::<libc.pthreadJitWriteCallbackT>(std.ptr.nullVal())];
// (a handy PTHREAD_JIT_WRITE_CALLBACK_NP macro for other languages).
public fun pthreadJitWriteWithCallbackNp(callback: PthreadJitWriteCallbackT, ctx: MutPtr): CInt = externPthreadJitWriteWithCallbackNp(callback, ctx)

public fun pthreadJitWriteFreezeCallbacksNp() = externPthreadJitWriteFreezeCallbacksNp()

public fun pthreadCpuNumberNp(cpuNumberOut: MutPtr): CInt = externPthreadCpuNumberNp(cpuNumberOut)

// Available starting with macOS 14.4.
public fun osSyncWaitOnAddress(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT): CInt = externOsSyncWaitOnAddress(addr, value, size, flags)

public fun osSyncWaitOnAddressWithDeadline(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, deadline: ULong): CInt = externOsSyncWaitOnAddressWithDeadline(addr, value, size, flags, clockid, deadline)

public fun osSyncWaitOnAddressWithTimeout(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, timeoutNs: ULong): CInt = externOsSyncWaitOnAddressWithTimeout(addr, value, size, flags, clockid, timeoutNs)

public fun osSyncWakeByAddressAny(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt = externOsSyncWakeByAddressAny(addr, size, flags)

public fun osSyncWakeByAddressAll(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt = externOsSyncWakeByAddressAll(addr, size, flags)

public fun osUnfairLockLock(lock: OsUnfairLockT) = externOsUnfairLockLock(lock)

public fun osUnfairLockTrylock(lock: OsUnfairLockT): Boolean = externOsUnfairLockTrylock(lock)

public fun osUnfairLockUnlock(lock: OsUnfairLockT) = externOsUnfairLockUnlock(lock)

public fun osUnfairLockAssertOwner(lock: OsUnfairLockT) = externOsUnfairLockAssertOwner(lock)

public fun osUnfairLockAssertNotOwner(lock: OsUnfairLockT) = externOsUnfairLockAssertNotOwner(lock)

public fun osLogCreate(subsystem: ConstPtr, category: ConstPtr): OsLogT = externOsLogCreate(subsystem, category)

public fun osLogTypeEnabled(oslog: OsLogT, tpe: OsLogTypeT): Boolean = externOsLogTypeEnabled(oslog, tpe)

public fun osSignpostIdMakeWithPointer(log: OsLogT, ptr: ConstPtr): OsSignpostIdT = externOsSignpostIdMakeWithPointer(log, ptr)

public fun osSignpostIdGenerate(log: OsLogT): OsSignpostIdT = externOsSignpostIdGenerate(log)

public fun osSignpostEnabled(log: OsLogT): Boolean = externOsSignpostEnabled(log)

public fun threadPolicySet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MachMsgTypeNumberT): KernReturnT = externThreadPolicySet(thread, flavor, policyInfo, count)

public fun threadPolicyGet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MutPtr, getDefault: MutPtr): KernReturnT = externThreadPolicyGet(thread, flavor, policyInfo, count, getDefault)

public fun threadInfo(targetAct: ThreadInspectT, flavor: ThreadFlavorT, threadInfoOut: ThreadInfoT, threadInfoOutCnt: MutPtr): KernReturnT = externThreadInfo(targetAct, flavor, threadInfoOut, threadInfoOutCnt)

public fun error(): MutPtr = externError()

public fun backtrace(buf: MutPtr, sz: CInt): CInt = externBacktrace(buf, sz)

public fun backtraceSymbols(addrs: ConstPtr, sz: CInt): MutPtr = externBacktraceSymbols(addrs, sz)

public fun backtraceSymbolsFd(addrs: ConstPtr, sz: CInt, fd: CInt) = externBacktraceSymbolsFd(addrs, sz, fd)

public fun backtraceFromFp(startfp: MutPtr, array: MutPtr, size: CInt): CInt = externBacktraceFromFp(startfp, array, size)

public fun backtraceImageOffsets(array: ConstPtr, imageOffsets: MutPtr, size: CInt) = externBacktraceImageOffsets(array, imageOffsets, size)

public fun backtraceAsync(array: MutPtr, length: SizeT, taskId: MutPtr): SizeT = externBacktraceAsync(array, length, taskId)

public fun statfs(path: ConstPtr, buf: MutPtr): CInt = externStatfs(path, buf)

public fun fstatfs(fd: CInt, buf: MutPtr): CInt = externFstatfs(fd, buf)

public fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt = externKevent(kq, changelist, nchanges, eventlist, nevents, timeout)

public fun kevent64(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, flags: CUint, timeout: ConstPtr): CInt = externKevent64(kq, changelist, nchanges, eventlist, nevents, flags, timeout)

public fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr): CInt = externMount(src, target, flags, data)

public fun fmount(src: ConstPtr, fd: CInt, flags: CInt, data: MutPtr): CInt = externFmount(src, fd, flags, data)

public fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt = externPtrace(request, pid, addr, data)

public fun quotactl(special: ConstPtr, cmd: CInt, id: CInt, data: MutPtr): CInt = externQuotactl(special, cmd, id, data)

public fun sethostname(name: ConstPtr, len: CInt): CInt = externSethostname(name, len)

public fun sendfile(fd: CInt, s: CInt, offset: OffT, len: MutPtr, hdtr: MutPtr, flags: CInt): CInt = externSendfile(fd, s, offset, len, hdtr, flags)

public fun futimens(fd: CInt, times: ConstPtr): CInt = externFutimens(fd, times)

public fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt = externUtimensat(dirfd, path, times, flag)

public fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt = externOpenpty(amaster, aslave, name, termp, winp)

public fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT = externForkpty(amaster, name, termp, winp)

public fun loginTty(fd: CInt): CInt = externLoginTty(fd)

public fun duplocale(base: LocaleT): LocaleT = externDuplocale(base)

public fun freelocale(loc: LocaleT): CInt = externFreelocale(loc)

public fun localeconvL(loc: LocaleT): MutPtr = externLocaleconvL(loc)

public fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT = externNewlocale(mask, locale, base)

public fun uselocale(loc: LocaleT): LocaleT = externUselocale(loc)

public fun querylocale(mask: CInt, loc: LocaleT): ConstPtr = externQuerylocale(mask, loc)

public fun getpriority(which: CInt, who: IdT): CInt = externGetpriority(which, who)

public fun setpriority(which: CInt, who: IdT, prio: CInt): CInt = externSetpriority(which, who, prio)

public fun getdomainname(name: MutPtr, len: CInt): CInt = externGetdomainname(name, len)

public fun setdomainname(name: ConstPtr, len: CInt): CInt = externSetdomainname(name, len)

public fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT = externPreadv(fd, iov, iovcnt, offset)

public fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT = externPwritev(fd, iov, iovcnt, offset)

public fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT = externGetxattr(path, name, value, size, position, flags)

public fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT = externFgetxattr(filedes, name, value, size, position, flags)

public fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt = externSetxattr(path, name, value, size, position, flags)

public fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt = externFsetxattr(filedes, name, value, size, position, flags)

public fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT, flags: CInt): SsizeT = externListxattr(path, list, size, flags)

public fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT, flags: CInt): SsizeT = externFlistxattr(filedes, list, size, flags)

public fun removexattr(path: ConstPtr, name: ConstPtr, flags: CInt): CInt = externRemovexattr(path, name, flags)

public fun renamexNp(from: ConstPtr, to: ConstPtr, flags: CUint): CInt = externRenamexNp(from, to, flags)

public fun renameatxNp(fromfd: CInt, from: ConstPtr, tofd: CInt, to: ConstPtr, flags: CUint): CInt = externRenameatxNp(fromfd, from, tofd, to, flags)

public fun fremovexattr(filedes: CInt, name: ConstPtr, flags: CInt): CInt = externFremovexattr(filedes, name, flags)

public fun getgrouplist(name: ConstPtr, basegid: CInt, groups: MutPtr, ngroups: MutPtr): CInt = externGetgrouplist(name, basegid, groups, ngroups)

public fun initgroups(user: ConstPtr, basegroup: CInt): CInt = externInitgroups(user, basegroup)

public fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt = externWaitid(idtype, id, infop, options)

public fun brk(addr: ConstPtr): MutPtr = externBrk(addr)

public fun sbrk(increment: CInt): MutPtr = externSbrk(increment)

public fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt = externSettimeofday(tv, tz)

public fun dyldImageCount(): UInt = externDyldImageCount()

public fun dyldGetImageHeader(imageIndex: UInt): ConstPtr = externDyldGetImageHeader(imageIndex)

public fun dyldGetImageVmaddrSlide(imageIndex: UInt): IntptrT = externDyldGetImageVmaddrSlide(imageIndex)

public fun dyldGetImageName(imageIndex: UInt): ConstPtr = externDyldGetImageName(imageIndex)

public fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externPosixSpawn(pid, path, fileActions, attrp, argv, envp)

public fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externPosixSpawnp(pid, file, fileActions, attrp, argv, envp)

public fun posixSpawnattrInit(attr: MutPtr): CInt = externPosixSpawnattrInit(attr)

public fun posixSpawnattrDestroy(attr: MutPtr): CInt = externPosixSpawnattrDestroy(attr)

public fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt = externPosixSpawnattrGetsigdefault(attr, default)

public fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt = externPosixSpawnattrSetsigdefault(attr, default)

public fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt = externPosixSpawnattrGetsigmask(attr, default)

public fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt = externPosixSpawnattrSetsigmask(attr, default)

public fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt = externPosixSpawnattrGetflags(attr, flags)

public fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt = externPosixSpawnattrSetflags(attr, flags)

public fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt = externPosixSpawnattrGetpgroup(attr, flags)

public fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt = externPosixSpawnattrSetpgroup(attr, flags)

public fun posixSpawnattrSetarchprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt = externPosixSpawnattrSetarchprefNp(attr, count, pref, subpref, ocount)

public fun posixSpawnattrGetarchprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt = externPosixSpawnattrGetarchprefNp(attr, count, pref, subpref, ocount)

public fun posixSpawnattrGetbinprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt = externPosixSpawnattrGetbinprefNp(attr, count, pref, ocount)

public fun posixSpawnattrSetbinprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt = externPosixSpawnattrSetbinprefNp(attr, count, pref, ocount)

public fun posixSpawnFileActionsInit(actions: MutPtr): CInt = externPosixSpawnFileActionsInit(actions)

public fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt = externPosixSpawnFileActionsDestroy(actions)

public fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt = externPosixSpawnFileActionsAddopen(actions, fd, path, oflag, mode)

public fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt = externPosixSpawnFileActionsAddclose(actions, fd)

public fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt = externPosixSpawnFileActionsAdddup2(actions, fd, newfd)

public fun uname(buf: MutPtr): CInt = externUname(buf)

public fun connectx(socket: CInt, endpoints: ConstPtr, associd: SaeAssocidT, flags: CUint, iov: ConstPtr, iovcnt: CUint, len: MutPtr, connid: MutPtr): CInt = externConnectx(socket, endpoints, associd, flags, iov, iovcnt, len, connid)

public fun disconnectx(socket: CInt, associd: SaeAssocidT, connid: SaeConnidT): CInt = externDisconnectx(socket, associd, connid)

public fun ntpAdjtime(buf: MutPtr): CInt = externNtpAdjtime(buf)

public fun ntpGettime(buf: MutPtr): CInt = externNtpGettime(buf)

public fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt = externGetmntinfo(mntbufp, flags)

public fun getfsstat(mntbufp: MutPtr, bufsize: CInt, flags: CInt): CInt = externGetfsstat(mntbufp, bufsize, flags)

// Copy-on-write functions.
// According to the man page `flags` is an `int` but in the header
// this is a `uint32T`.
public fun clonefile(src: ConstPtr, dst: ConstPtr, flags: UInt): CInt = externClonefile(src, dst, flags)

public fun clonefileat(srcDirfd: CInt, src: ConstPtr, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt = externClonefileat(srcDirfd, src, dstDirfd, dst, flags)

public fun fclonefileat(srcfd: CInt, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt = externFclonefileat(srcfd, dstDirfd, dst, flags)

public fun copyfile(from: ConstPtr, to: ConstPtr, state: CopyfileStateT, flags: CopyfileFlagsT): CInt = externCopyfile(from, to, state, flags)

public fun fcopyfile(from: CInt, to: CInt, state: CopyfileStateT, flags: CopyfileFlagsT): CInt = externFcopyfile(from, to, state, flags)

public fun copyfileStateFree(s: CopyfileStateT): CInt = externCopyfileStateFree(s)

public fun copyfileStateAlloc(): CopyfileStateT = externCopyfileStateAlloc()

public fun copyfileStateGet(s: CopyfileStateT, flags: UInt, dst: MutPtr): CInt = externCopyfileStateGet(s, flags, dst)

public fun copyfileStateSet(s: CopyfileStateT, flags: UInt, src: ConstPtr): CInt = externCopyfileStateSet(s, flags, src)

public fun machErrorString(errorValue: MachErrorT): MutPtr = externMachErrorString(errorValue)

// Added in macOS 10.13
// ISO/IEC 9899:2011 ("ISO C11") K.3.7.4.1
public fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt = externMemsetS(s, smax, c, n)

// Added in macOS 10.5
public fun memsetPattern4(b: MutPtr, pattern4: ConstPtr, len: SizeT) = externMemsetPattern4(b, pattern4, len)

public fun memsetPattern8(b: MutPtr, pattern8: ConstPtr, len: SizeT) = externMemsetPattern8(b, pattern8, len)

public fun memsetPattern16(b: MutPtr, pattern16: ConstPtr, len: SizeT) = externMemsetPattern16(b, pattern16, len)

// Inherited from BSD but available from Big Sur only
public fun strtonum(numstr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstrp: MutPtr): CLonglong = externStrtonum(numstr, minval, maxval, errstrp)

public fun mstats(): Mstats = externMstats()

public fun mallocPrintf(format: ConstPtr, vararg variadicArgs: Long) = externMallocPrintf(format, *variadicArgs)

public fun mallocZoneCheck(zone: MutPtr): BooleanT = externMallocZoneCheck(zone)

public fun mallocZonePrint(zone: MutPtr, verbose: BooleanT) = externMallocZonePrint(zone, verbose)

public fun mallocZoneStatistics(zone: MutPtr, stats: MutPtr) = externMallocZoneStatistics(zone, stats)

public fun mallocZoneLog(zone: MutPtr, address: MutPtr) = externMallocZoneLog(zone, address)

public fun mallocZonePrintPtrInfo(ptr: MutPtr) = externMallocZonePrintPtrInfo(ptr)

public fun mallocDefaultZone(): MutPtr = externMallocDefaultZone()

public fun mallocZoneFromPtr(ptr: ConstPtr): MutPtr = externMallocZoneFromPtr(ptr)

public fun mallocZoneMalloc(zone: MutPtr, size: SizeT): MutPtr = externMallocZoneMalloc(zone, size)

public fun mallocZoneValloc(zone: MutPtr, size: SizeT): MutPtr = externMallocZoneValloc(zone, size)

public fun mallocZoneCalloc(zone: MutPtr, numItems: SizeT, size: SizeT): MutPtr = externMallocZoneCalloc(zone, numItems, size)

public fun mallocZoneRealloc(zone: MutPtr, ptr: MutPtr, size: SizeT): MutPtr = externMallocZoneRealloc(zone, ptr, size)

public fun mallocZoneFree(zone: MutPtr, ptr: MutPtr) = externMallocZoneFree(zone, ptr)

public fun procListpids(t: UInt, typeinfo: UInt, buffer: MutPtr, buffersize: CInt): CInt = externProcListpids(t, typeinfo, buffer, buffersize)

public fun procListallpids(buffer: MutPtr, buffersize: CInt): CInt = externProcListallpids(buffer, buffersize)

public fun procListpgrppids(pgrpid: PidT, buffer: MutPtr, buffersize: CInt): CInt = externProcListpgrppids(pgrpid, buffer, buffersize)

public fun procListchildpids(ppid: PidT, buffer: MutPtr, buffersize: CInt): CInt = externProcListchildpids(ppid, buffer, buffersize)

public fun procPidinfo(pid: CInt, flavor: CInt, arg: ULong, buffer: MutPtr, buffersize: CInt): CInt = externProcPidinfo(pid, flavor, arg, buffer, buffersize)

public fun procPidfdinfo(pid: CInt, fd: CInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt = externProcPidfdinfo(pid, fd, flavor, buffer, buffersize)

public fun procPidfileportinfo(pid: CInt, fileport: UInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt = externProcPidfileportinfo(pid, fileport, flavor, buffer, buffersize)

public fun procPidpath(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt = externProcPidpath(pid, buffer, buffersize)

public fun procName(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt = externProcName(pid, buffer, buffersize)

public fun procRegionfilename(pid: CInt, address: ULong, buffer: MutPtr, buffersize: UInt): CInt = externProcRegionfilename(pid, address, buffer, buffersize)

public fun procKmsgbuf(buffer: MutPtr, buffersize: UInt): CInt = externProcKmsgbuf(buffer, buffersize)

public fun procLibversion(major: MutPtr, minor: MutPtr): CInt = externProcLibversion(major, minor)

public fun procPidRusage(pid: CInt, flavor: CInt, buffer: MutPtr): CInt = externProcPidRusage(pid, flavor, buffer)

// Available from Big Sur
public fun procSetNoSmt(): CInt = externProcSetNoSmt()

public fun procSetthreadNoSmt(): CInt = externProcSetthreadNoSmt()

public fun procSetCsm(flags: UInt): CInt = externProcSetCsm(flags)

public fun procSetthreadCsm(flags: UInt): CInt = externProcSetthreadCsm(flags)

/**
 * # Notes
 *
 * `id` is of type [uuidT].
 */
public fun gethostuuid(id: MutPtr, timeout: ConstPtr): CInt = externGethostuuid(id, timeout)

public fun gethostid(): CLong = externGethostid()

public fun sethostid(hostid: CLong) = externSethostid(hostid)

public fun cCRandomGenerateBytes(bytes: MutPtr, size: SizeT): CCRNGStatus = externCCRandomGenerateBytes(bytes, size)

public fun getentropy(buf: MutPtr, buflen: SizeT): CInt = externGetentropy(buf, buflen)

// Note(1.0): should this actually be deprecated?
public fun nsgetExecutablePath(buf: MutPtr, bufsize: MutPtr): CInt = externNsgetExecutablePath(buf, bufsize)

// crtExterns.h
public fun nsgetArgv(): MutPtr = externNsgetArgv()

public fun nsgetArgc(): MutPtr = externNsgetArgc()

public fun nsgetEnviron(): MutPtr = externNsgetEnviron()

public fun nsgetProgname(): MutPtr = externNsgetProgname()

public fun machVmMap(targetTask: VmMapT, address: MutPtr, size: MachVmSizeT, mask: MachVmOffsetT, flags: CInt, obj: MemEntryNamePortT, offset: MemoryObjectOffsetT, copy: BooleanT, curProtection: VmProtT, maxProtection: VmProtT, inheritance: VmInheritT): KernReturnT = externMachVmMap(targetTask, address, size, mask, flags, obj, offset, copy, curProtection, maxProtection, inheritance)

public fun vmAllocate(targetTask: VmMapT, address: MutPtr, size: VmSizeT, flags: CInt): KernReturnT = externVmAllocate(targetTask, address, size, flags)

public fun vmDeallocate(targetTask: VmMapT, address: VmAddressT, size: VmSizeT): KernReturnT = externVmDeallocate(targetTask, address, size)

public fun hostStatistics64(hostPriv: HostT, flavor: HostFlavorT, hostInfo64Out: HostInfo64T, hostInfo64OutCnt: MutPtr): KernReturnT = externHostStatistics64(hostPriv, flavor, hostInfo64Out, hostInfo64OutCnt)

public fun hostProcessorInfo(host: HostT, flavor: ProcessorFlavorT, outProcessorCount: MutPtr, outProcessorInfo: MutPtr, outProcessorInfoCnt: MutPtr): KernReturnT = externHostProcessorInfo(host, flavor, outProcessorCount, outProcessorInfo, outProcessorInfoCnt)

public var MACH_TASK_SELF: MachPortT
    get() = externMACH_TASK_SELF
    set(value) { externMACH_TASK_SELF = value }

public fun taskForPid(host: MachPortT, pid: PidT, task: MutPtr): KernReturnT = externTaskForPid(host, pid, task)

public fun taskInfo(host: MachPortT, flavor: TaskFlavorT, taskInfoOut: TaskInfoT, taskInfoCount: MutPtr): KernReturnT = externTaskInfo(host, flavor, taskInfoOut, taskInfoCount)

public fun taskCreate(targetTask: TaskT, ledgers: LedgerArrayT, ledgersCnt: MachMsgTypeNumberT, inheritMemory: BooleanT, childTask: MutPtr): KernReturnT = externTaskCreate(targetTask, ledgers, ledgersCnt, inheritMemory, childTask)

public fun taskTerminate(targetTask: TaskT): KernReturnT = externTaskTerminate(targetTask)

public fun taskThreads(targetTask: TaskInspectT, actList: MutPtr, actListCnt: MutPtr): KernReturnT = externTaskThreads(targetTask, actList, actListCnt)

public fun hostStatistics(hostPriv: HostT, flavor: HostFlavorT, hostInfoOut: HostInfoT, hostInfoOutCnt: MutPtr): KernReturnT = externHostStatistics(hostPriv, flavor, hostInfoOut, hostInfoOutCnt)

// sysdir.h
public fun sysdirStartSearchPathEnumeration(dir: SysdirSearchPathDirectoryT, domainMask: SysdirSearchPathDomainMaskT): SysdirSearchPathEnumerationState = externSysdirStartSearchPathEnumeration(dir, domainMask)

public fun sysdirGetNextSearchPathEnumeration(state: SysdirSearchPathEnumerationState, path: MutPtr): SysdirSearchPathEnumerationState = externSysdirGetNextSearchPathEnumeration(state, path)

public val VM_PAGE_SIZE: VmSizeT
    get() = externVM_PAGE_SIZE

public fun getattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt = externGetattrlist(path, attrList, attrBuf, attrBufSize, options)

public fun fgetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt = externFgetattrlist(fd, attrList, attrBuf, attrBufSize, options)

public fun getattrlistat(fd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: CUlong): CInt = externGetattrlistat(fd, path, attrList, attrBuf, attrBufSize, options)

public fun setattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt = externSetattrlist(path, attrList, attrBuf, attrBufSize, options)

public fun fsetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt = externFsetattrlist(fd, attrList, attrBuf, attrBufSize, options)

public fun setattrlistat(dirFd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt = externSetattrlistat(dirFd, path, attrList, attrBuf, attrBufSize, options)

public fun getattrlistbulk(dirfd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: ULong): CInt = externGetattrlistbulk(dirfd, attrList, attrBuf, attrBufSize, options)

public fun mallocSize(ptr: ConstPtr): SizeT = externMallocSize(ptr)

public fun mallocGoodSize(size: SizeT): SizeT = externMallocGoodSize(size)

public fun dirname(path: MutPtr): MutPtr = externDirname(path)

public fun basename(path: MutPtr): MutPtr = externBasename(path)

public fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt = externMkfifoat(dirfd, pathname, mode)

public fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt = externMknodat(dirfd, pathname, mode, dev)

public fun freadlink(fd: CInt, buf: MutPtr, size: SizeT): CInt = externFreadlink(fd, buf, size)

public fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt = externExecvP(file, searchPath, argv)

public fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: QsortRComparCallback?) = externQsortR(base, num, size, arg, compar)

public fun machTaskSelf(): MachPortT = MACH_TASK_SELF

public fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt = externClockSettime(clockId, tp)

public fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr = externMemmem(haystack, haystacklen, needle, needlelen)

public fun taskSetInfo(targetTask: TaskT, flavor: TaskFlavorT, taskInfoIn: TaskInfoT, taskInfoInCnt: MachMsgTypeNumberT): KernReturnT = externTaskSetInfo(targetTask, flavor, taskInfoIn, taskInfoInCnt)

// These require a dependency on `libiconv`, and including this when built as
// part of `std` means every Rust program gets it. Ideally we would have a link
// modifier to only include these if they are used, but we do not.
public fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT = externIconvOpen(tocode, fromcode)

public fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT = externIconv(cd, inbuf, inbytesleft, outbuf, outbytesleft)

public fun iconvClose(cd: IconvT): CInt = externIconvClose(cd)
