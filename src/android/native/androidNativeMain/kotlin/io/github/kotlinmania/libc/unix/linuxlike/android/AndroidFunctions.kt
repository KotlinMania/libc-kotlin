package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.Cmsghdr
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.Msghdr
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.CMSG_ALIGN
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.sizeOfVal
import io.github.kotlinmania.rustlang.core.num.countOnes
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset

public fun interface CloneCbCallback {
    public operator fun invoke(arg0: MutPtr): CInt
}

public fun interface SystemPropertyForeachCallbackCallback {
    public operator fun invoke(pi: ConstPtr, cookie: MutPtr)
}

public fun interface DlIteratePhdrCallbackCallback {
    public operator fun invoke(info: MutPtr, size: ULong, data: MutPtr): CInt
}

// Most `* _SUPER_MAGIC` constants are defined at the `linuxLike` level; the
// following are only available on newer Linux versions than the versions
// currently used in CI in some configurations, so we define them here.
public fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr {
    val next = MutPtr((cmsg.rawAddress.toInt() + CMSG_ALIGN(((UnresolvedTypeLayout<Cmsghdr>()).readNative((cmsg).rawAddress).cmsgLen).toInt())).toLong())
    val max = ((UnresolvedTypeLayout<Msghdr>()).readNative((mhdr).rawAddress).msgControl).rawAddress.toInt() + ((UnresolvedTypeLayout<Msghdr>()).readNative((mhdr).rawAddress).msgControllen).toInt()
    return if ((next.offset(1, UnresolvedTypeLayout<Cmsghdr>())).rawAddress.toInt() > max) {
        MutPtr(0L)
    } else {
        next
    }
}

public fun cpuAllocSize(count: CInt): SizeT {
    val dummy: CpuSetT = run { val ptr = kmAllocZeroed(maxOf(1L, (CpuSetT.typeLayout()).sizeBytes), maxOf(1L, (CpuSetT.typeLayout()).alignBytes)); val res = (CpuSetT.typeLayout()).readNative(ptr); kmDealloc(ptr, maxOf(1L, (CpuSetT.typeLayout()).sizeBytes), maxOf(1L, (CpuSetT.typeLayout()).alignBytes)); res }
    val sizeInBits = 8 * sizeOfVal(dummy.bits[0])
    return ((count.toULong() + sizeInBits.toULong() - 1uL) / 8uL)
}

public fun cpuZero(cpuset: CpuSetT) {
    for (idx in cpuset.bits.indices) {
        cpuset.bits[idx] = 0uL
    }
}

public fun cpuSet(cpu: Int, cpuset: CpuSetT) {
    val sizeInBits = 8 * sizeOfVal(cpuset.bits[0])
    // 32, 64 etc
    val (idx, offset) = Pair(cpu / sizeInBits, cpu % sizeInBits)
    cpuset.bits[idx] = cpuset.bits[idx] or (1uL shl offset)
}

public fun cpuClr(cpu: Int, cpuset: CpuSetT) {
    val sizeInBits = 8 * sizeOfVal(cpuset.bits[0])
    // 32, 64 etc
    val (idx, offset) = Pair(cpu / sizeInBits, cpu % sizeInBits)
    cpuset.bits[idx] = cpuset.bits[idx] and (1uL shl offset).inv()
}

public fun cpuIsset(cpu: Int, cpuset: CpuSetT): Boolean {
    val sizeInBits = 8 * sizeOfVal(cpuset.bits[0])
    val (idx, offset) = Pair(cpu / sizeInBits, cpu % sizeInBits)
    return 0uL != (cpuset.bits[idx] and (1uL shl offset))
}

public fun cpuCountS(size: Int, cpuset: CpuSetT): CInt {
    var s: UInt = 0u
    val sizeOfMask = sizeOfVal(cpuset.bits[0])
    for (i in ((cpuset.bits).sliceArray(0 until (size / sizeOfMask)))) {
        s += i.countOnes()
    }
    return s.toInt()
}

public fun cpuCount(cpuset: ConstPtr): CInt = cpuCountS(sizeOf<CpuSetT>(typeLayoutT = CpuSetT.typeLayout()), cpuset)

public fun cpuEqual(set1: CpuSetT, set2: CpuSetT): Boolean = set1.bits.contentEquals(set2.bits)

public fun nlaAlign(len: CInt): CInt = ((len) + NLA_ALIGNTO - 1) and (NLA_ALIGNTO - 1).inv()

public fun soEeOffender(ee: ConstPtr): MutPtr = (ee.offset(1, SockExtendedErr.typeLayout())).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

public fun makedev(ma: CUint, mi: CUint): DevT {
    val ma1 = ma.toULong()
    val mi1 = mi.toULong()
    return ((ma1 and 0xfffuL) shl 8) or (mi1 and 0xffuL) or ((mi1 and 0xfff00uL) shl 12)
}

public fun major(dev: DevT): CInt = ((dev shr 8) and 0xfffuL).toInt()

public fun minor(dev: DevT): CInt = ((dev and 0xffuL) or ((dev shr 12) and 0xfff00uL)).toInt()

public fun setgrent() = externSetgrent()

public fun endgrent() = externEndgrent()

public fun getgrent(): MutPtr = externGetgrent()

public fun getrlimit64(resource: CInt, rlim: MutPtr): CInt = externGetrlimit64(resource, rlim)

public fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt = externSetrlimit64(resource, rlim)

public fun getrlimit(resource: CInt, rlim: MutPtr): CInt = externGetrlimit(resource, rlim)

public fun setrlimit(resource: CInt, rlim: ConstPtr): CInt = externSetrlimit(resource, rlim)

public fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt = externPrlimit(pid, resource, newLimit, oldLimit)

public fun prlimit64(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt = externPrlimit64(pid, resource, newLimit, oldLimit)

public fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt = externStrerrorR(errnum, buf, buflen)

public fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt = externGettimeofday(tp, tz)

public fun mlock2(addr: ConstPtr, len: SizeT, flags: CInt): CInt = externMlock2(addr, len, flags)

public fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt = externMadvise(addr, len, advice)

public fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt = externMsync(addr, len, flags)

public fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt = externMprotect(addr, len, prot)

public fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt = externGetnameinfo(sa, salen, host, hostlen, serv, servlen, flags)

public fun preadv(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT = externPreadv(fd, iov, count, offset)

public fun pwritev(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT = externPwritev(fd, iov, count, offset)

public fun processVmReadv(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT = externProcessVmReadv(pid, localIov, localIovCount, remoteIov, remoteIovCount, flags)

public fun processVmWritev(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT = externProcessVmWritev(pid, localIov, localIovCount, remoteIov, remoteIovCount, flags)

public fun ptrace(request: CInt, vararg variadicArgs: Long): CLong = externPtrace(request, *variadicArgs)

public fun getpriority(which: CInt, who: IdT): CInt = externGetpriority(which, who)

public fun setpriority(which: CInt, who: IdT, prio: CInt): CInt = externSetpriority(which, who, prio)

public fun schedCpualloc(count: SizeT): MutPtr = externSchedCpualloc(count)

public fun schedCpufree(set: MutPtr) = externSchedCpufree(set)

public fun schedCpucount(setsize: SizeT, set: ConstPtr): CInt = externSchedCpucount(setsize, set)

public fun schedGetcpu(): CInt = externSchedGetcpu()

public fun mallinfo(): Mallinfo = externMallinfo()

// available from API 23
public fun mallocInfo(options: CInt, stream: MutPtr): CInt = externMallocInfo(options, stream)

public fun mallocUsableSize(ptr: ConstPtr): SizeT = externMallocUsableSize(ptr)

public fun utmpname(name: ConstPtr): CInt = externUtmpname(name)

public fun setutent() = externSetutent()

public fun getutent(): MutPtr = externGetutent()

public fun seekdir(dirp: MutPtr, loc: CLong) = externSeekdir(dirp, loc)

public fun telldir(dirp: MutPtr): CLong = externTelldir(dirp)

public fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt = externFallocate(fd, mode, offset, len)

public fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt = externFallocate64(fd, mode, offset, len)

public fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt = externPosixFallocate(fd, offset, len)

public fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt = externPosixFallocate64(fd, offset, len)

public fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT = externGetxattr(path, name, value, size)

public fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT = externLgetxattr(path, name, value, size)

public fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT = externFgetxattr(filedes, name, value, size)

public fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt = externSetxattr(path, name, value, size, flags)

public fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt = externLsetxattr(path, name, value, size, flags)

public fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt = externFsetxattr(filedes, name, value, size, flags)

public fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT = externListxattr(path, list, size)

public fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT = externLlistxattr(path, list, size)

public fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT = externFlistxattr(filedes, list, size)

public fun removexattr(path: ConstPtr, name: ConstPtr): CInt = externRemovexattr(path, name)

public fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt = externLremovexattr(path, name)

public fun fremovexattr(filedes: CInt, name: ConstPtr): CInt = externFremovexattr(filedes, name)

public fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt = externSignalfd(fd, mask, flags)

public fun timerfdCreate(clock: ClockidT, flags: CInt): CInt = externTimerfdCreate(clock, flags)

public fun timerfdGettime(fd: CInt, currentValue: MutPtr): CInt = externTimerfdGettime(fd, currentValue)

public fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt = externTimerfdSettime(fd, flags, newValue, oldValue)

public fun syscall(num: CLong, vararg variadicArgs: Long): CLong = externSyscall(num, *variadicArgs)

public fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt = externSchedGetaffinity(pid, cpusetsize, cpuset)

public fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt = externSchedSetaffinity(pid, cpusetsize, cpuset)

public fun epollCreate(size: CInt): CInt = externEpollCreate(size)

public fun epollCreate1(flags: CInt): CInt = externEpollCreate1(flags)

public fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt = externEpollWait(epfd, events, maxevents, timeout)

public fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt = externEpollCtl(epfd, op, fd, event)

public fun unshare(flags: CInt): CInt = externUnshare(flags)

public fun umount(target: ConstPtr): CInt = externUmount(target)

public fun schedGetPriorityMax(policy: CInt): CInt = externSchedGetPriorityMax(policy)

public fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT = externTee(fdIn, fdOut, len, flags)

public fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt = externSettimeofday(tv, tz)

public fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT = externSplice(fdIn, offIn, fdOut, offOut, len, flags)

public fun eventfd(initval: CUint, flags: CInt): CInt = externEventfd(initval, flags)

public fun eventfdRead(fd: CInt, value: MutPtr): CInt = externEventfdRead(fd, value)

public fun eventfdWrite(fd: CInt, value: EventfdT): CInt = externEventfdWrite(fd, value)

public fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt = externSchedRrGetInterval(pid, tp)

public fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt = externSemTimedwait(sem, abstime)

public fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt = externSemGetvalue(sem, sval)

public fun schedSetparam(pid: PidT, param: ConstPtr): CInt = externSchedSetparam(pid, param)

public fun setns(fd: CInt, nstype: CInt): CInt = externSetns(fd, nstype)

public fun swapoff(puath: ConstPtr): CInt = externSwapoff(puath)

public fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT = externVmsplice(fd, iov, nrSegs, flags)

public fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt = externMount(src, target, fstype, flags, data)

public fun personality(persona: CUint): CInt = externPersonality(persona)

public fun prctl(option: CInt, vararg variadicArgs: Long): CInt = externPrctl(option, *variadicArgs)

public fun schedGetparam(pid: PidT, param: MutPtr): CInt = externSchedGetparam(pid, param)

public fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt = externPpoll(fds, nfds, timeout, sigmask)

public fun clone(cb: CloneCbCallback, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt = externClone(cb, childStack, flags, arg, *variadicArgs)

public fun schedGetscheduler(pid: PidT): CInt = externSchedGetscheduler(pid)

public fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt = externClockNanosleep(clkId, flags, rqtp, rmtp)

public fun sethostname(name: ConstPtr, len: SizeT): CInt = externSethostname(name, len)

public fun schedGetPriorityMin(policy: CInt): CInt = externSchedGetPriorityMin(policy)

public fun sysinfo(info: MutPtr): CInt = externSysinfo(info)

public fun umount2(target: ConstPtr, flags: CInt): CInt = externUmount2(target, flags)

public fun swapon(path: ConstPtr, swapflags: CInt): CInt = externSwapon(path, swapflags)

public fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt = externSchedSetscheduler(pid, policy, param)

public fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT = externSendfile(outFd, inFd, offset, count)

public fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT = externSendfile64(outFd, inFd, offset, count)

public fun setfsgid(gid: GidT): CInt = externSetfsgid(gid)

public fun setfsuid(uid: UidT): CInt = externSetfsuid(uid)

public fun sigsuspend(mask: ConstPtr): CInt = externSigsuspend(mask)

public fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetgrgidR(gid, grp, buf, buflen, result)

public fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt = externSigaltstack(ss, oss)

public fun semClose(sem: MutPtr): CInt = externSemClose(sem)

public fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetgrnamR(name, grp, buf, buflen, result)

public fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr = externSemOpen(name, oflag, *variadicArgs)

public fun getgrnam(name: ConstPtr): MutPtr = externGetgrnam(name)

public fun semUnlink(name: ConstPtr): CInt = externSemUnlink(name)

public fun daemon(nochdir: CInt, noclose: CInt): CInt = externDaemon(nochdir, noclose)

public fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt = externSigtimedwait(set, info, timeout)

public fun sigwait(set: ConstPtr, sig: MutPtr): CInt = externSigwait(set, sig)

public fun getgrgid(gid: GidT): MutPtr = externGetgrgid(gid)

public fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt = externGetgrouplist(user, group, groups, ngroups)

public fun initgroups(user: ConstPtr, group: GidT): CInt = externInitgroups(user, group)

public fun popen(command: ConstPtr, mode: ConstPtr): MutPtr = externPopen(command, mode)

public fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt = externFaccessat(dirfd, pathname, mode, flags)

public fun errno(): MutPtr = externErrno()

public fun inotifyRmWatch(fd: CInt, wd: UInt): CInt = externInotifyRmWatch(fd, wd)

public fun inotifyInit(): CInt = externInotifyInit()

public fun inotifyInit1(flags: CInt): CInt = externInotifyInit1(flags)

public fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt = externInotifyAddWatch(fd, path, mask)

public fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt = externRegcomp(preg, pattern, cflags)

public fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt = externRegexec(preg, input, nmatch, pmatch, eflags)

public fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT = externRegerror(errcode, preg, errbuf, errbufSize)

public fun regfree(preg: MutPtr) = externRegfree(preg)

public fun androidSetAbortMessage(msg: ConstPtr) = externAndroidSetAbortMessage(msg)

public fun gettid(): PidT = externGettid()

public fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt = externTgkill(tgid, tid, sig)

public fun getauxval(type: CUlong): CUlong = externGetauxval(type)

/**
 * Only available in API Version 28+
 */
public fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT = externGetrandom(buf, buflen, flags)

public fun getentropy(buf: MutPtr, buflen: SizeT): CInt = externGetentropy(buf, buflen)

public fun systemPropertySet(name: ConstPtr, value: ConstPtr): CInt = externSystemPropertySet(name, value)

public fun systemPropertyGet(name: ConstPtr, value: MutPtr): CInt = externSystemPropertyGet(name, value)

public fun systemPropertyFind(name: ConstPtr): ConstPtr = externSystemPropertyFind(name)

public fun systemPropertyFindNth(n: CUint): ConstPtr = externSystemPropertyFindNth(n)

public fun systemPropertyForeach(callback: SystemPropertyForeachCallbackCallback, cookie: MutPtr): CInt = externSystemPropertyForeach(callback, cookie)

// #include <link.h>

/**
 * Only available in API Version 21+
 */
public fun dlIteratePhdr(callback: DlIteratePhdrCallbackCallback?, data: MutPtr): CInt = externDlIteratePhdr(callback, data)

public fun arc4random(): UInt = externArc4random()

public fun arc4randomUniform(upperBound: UInt): UInt = externArc4randomUniform(upperBound)

public fun arc4randomBuf(buf: MutPtr, n: SizeT) = externArc4randomBuf(buf, n)

public fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr = externReallocarray(ptr, nmemb, size)

public fun dirname(path: ConstPtr): MutPtr = externDirname(path)

public fun basename(path: ConstPtr): MutPtr = externBasename(path)

public fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt = externGetoptLong(argc, argv, optstring, longopts, longindex)

public fun sync() = externSync()

public fun syncfs(fd: CInt): CInt = externSyncfs(fd)

public fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr = externMemmem(haystack, haystacklen, needle, needlelen)

public fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT = externFreadUnlocked(buf, size, nobj, stream)

public fun fwriteUnlocked(buf: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT = externFwriteUnlocked(buf, size, nobj, stream)

public fun fflushUnlocked(stream: MutPtr): CInt = externFflushUnlocked(stream)

public fun fgetsUnlocked(buf: MutPtr, size: CInt, stream: MutPtr): MutPtr = externFgetsUnlocked(buf, size, stream)

public fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt = externKlogctl(syslogType, bufp, len)

public fun memfdCreate(name: ConstPtr, flags: CUint): CInt = externMemfdCreate(name, flags)

public fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt = externRenameat2(olddirfd, oldpath, newdirfd, newpath, flags)
