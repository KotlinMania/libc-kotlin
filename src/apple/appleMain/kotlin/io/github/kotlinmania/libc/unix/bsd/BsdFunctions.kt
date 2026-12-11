package io.github.kotlinmania.libc.unix.bsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.ModeT
import io.github.kotlinmania.libc.unix.bsd.apple.NlItem
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.sizeOfVal
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast

public fun interface GlobErrfuncCallback {
    public operator fun invoke(epath: ConstPtr, errnum: CInt): CInt
}

public fun interface PthreadAtforkPrepareCallback {
    public operator fun invoke()
}

public fun interface PthreadCreateFCallback {
    public operator fun invoke(arg0: MutPtr): MutPtr
}

public fun cmsgFirsthdr(mhdr: ConstPtr): MutPtr =
    if (((Msghdr.typeLayout()).readNative((mhdr).rawAddress).msgControllen).toInt() >= sizeOf<Cmsghdr>(typeLayoutT = Cmsghdr.typeLayout())) {
        ((Msghdr.typeLayout()).readNative((mhdr).rawAddress).msgControl).cast()
    } else {
        MutPtr(0L)
    }

public fun fdClr(fd: CInt, set: MutPtr) {
    val bits = sizeOfVal((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[0]) * 8
    val fd1 = fd
    (set).let { targetPtr -> val targetLayout = FdSet.typeLayout(); val currentValue = targetLayout.readNative(targetPtr.rawAddress); currentValue.fdsBits[fd1 / bits] = currentValue.fdsBits[fd1 / bits] and ((1 shl (fd1 % bits)).inv()); targetLayout.writeNative(targetPtr.rawAddress, currentValue) }
    return
}

public fun fdIsset(fd: CInt, set: ConstPtr): Boolean {
    val bits = sizeOfVal((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[0]) * 8
    val fd1 = fd
    return ((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[fd1 / bits] and (1 shl (fd1 % bits))) != 0
}

public fun fdSet(fd: CInt, set: MutPtr) {
    val bits = sizeOfVal((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[0]) * 8
    val fd1 = fd
    (set).let { targetPtr -> val targetLayout = FdSet.typeLayout(); val currentValue = targetLayout.readNative(targetPtr.rawAddress); currentValue.fdsBits[fd1 / bits] = currentValue.fdsBits[fd1 / bits] or (1 shl (fd1 % bits)); targetLayout.writeNative(targetPtr.rawAddress, currentValue) }
    return
}

public fun fdZero(set: MutPtr) {
    for (idx in ((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits).indices) {
        ((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits)[idx] = 0
    }
}

public fun wtermsig(status: CInt): CInt = status and 127

public fun wifexited(status: CInt): Boolean = (status and 127) == 0

public fun wexitstatus(status: CInt): CInt = (status shr 8) and 0x00ff

public fun wcoredump(status: CInt): Boolean = (status and 128) != 0

public fun qcmd(cmd: CInt, type: CInt): CInt = (cmd shl 8) or (type and 0x00ff)

public fun getrlimit(resource: CInt, rlim: MutPtr): CInt = externGetrlimit(resource, rlim)

public fun setrlimit(resource: CInt, rlim: ConstPtr): CInt = externSetrlimit(resource, rlim)

public fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt = externStrerrorR(errnum, buf, buflen)

public fun abs(i: CInt): CInt = externAbs(i)

public fun labs(i: CLong): CLong = externLabs(i)

public fun rand(): CInt = externRand()

public fun srand(seed: CUint) = externSrand(seed)

public fun getifaddrs(ifap: MutPtr): CInt = externGetifaddrs(ifap)

public fun freeifaddrs(ifa: MutPtr) = externFreeifaddrs(ifa)

public fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt = externSetgroups(ngroups, ptr)

public fun setlogin(name: ConstPtr): CInt = externSetlogin(name)

public fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt = externIoctl(fd, request, *variadicArgs)

public fun kqueue(): CInt = externKqueue()

public fun unmount(target: ConstPtr, arg: CInt): CInt = externUnmount(target, arg)

public fun syscall(num: CInt, vararg variadicArgs: Long): CInt = externSyscall(num, *variadicArgs)

public fun getpwent(): MutPtr = externGetpwent()

public fun setpwent() = externSetpwent()

public fun endpwent() = externEndpwent()

public fun endgrent() = externEndgrent()

public fun getgrent(): MutPtr = externGetgrent()

public fun getprogname(): ConstPtr = externGetprogname()

public fun setprogname(name: ConstPtr) = externSetprogname(name)

public fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt = externGetloadavg(loadavg, nelem)

public fun ifNameindex(): MutPtr = externIfNameindex()

public fun ifFreenameindex(ptr: MutPtr) = externIfFreenameindex(ptr)

public fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt = externGetpeereid(socket, euid, egid)

public fun glob(pattern: ConstPtr, flags: CInt, errfunc: GlobErrfuncCallback?, pglob: MutPtr): CInt = externGlob(pattern, flags, errfunc, pglob)

public fun globfree(pglob: MutPtr) = externGlobfree(pglob)

public fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt = externPosixMadvise(addr, len, advice)

public fun shmUnlink(name: ConstPtr): CInt = externShmUnlink(name)

public fun seekdir(dirp: MutPtr, loc: CLong) = externSeekdir(dirp, loc)

public fun telldir(dirp: MutPtr): CLong = externTelldir(dirp)

public fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt = externMadvise(addr, len, advice)

public fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt = externMsync(addr, len, flags)

public fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT = externRecvfrom(socket, buf, len, flags, addr, addrlen)

public fun mkstemps(template: MutPtr, suffixlen: CInt): CInt = externMkstemps(template, suffixlen)

public fun futimes(fd: CInt, times: ConstPtr): CInt = externFutimes(fd, times)

public fun nlLanginfo(item: NlItem): MutPtr = externNlLanginfo(item)

public fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt = externBind(socket, address, addressLen)

public fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT = externWritev(fd, iov, iovcnt)

public fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT = externReadv(fd, iov, iovcnt)

public fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT = externSendmsg(fd, msg, flags)

public fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT = externRecvmsg(fd, msg, flags)

public fun sync() = externSync()

public fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetgrgidR(gid, grp, buf, buflen, result)

public fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt = externSigaltstack(ss, oss)

public fun sigsuspend(mask: ConstPtr): CInt = externSigsuspend(mask)

public fun semClose(sem: MutPtr): CInt = externSemClose(sem)

public fun getdtablesize(): CInt = externGetdtablesize()

public fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetgrnamR(name, grp, buf, buflen, result)

public fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt = externPthreadSigmask(how, set, oldset)

public fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr = externSemOpen(name, oflag, *variadicArgs)

public fun getgrnam(name: ConstPtr): MutPtr = externGetgrnam(name)

public fun pthreadCancel(thread: PthreadT): CInt = externPthreadCancel(thread)

public fun pthreadKill(thread: PthreadT, sig: CInt): CInt = externPthreadKill(thread, sig)

public fun schedGetPriorityMin(policy: CInt): CInt = externSchedGetPriorityMin(policy)

public fun schedGetPriorityMax(policy: CInt): CInt = externSchedGetPriorityMax(policy)

public fun semUnlink(name: ConstPtr): CInt = externSemUnlink(name)

public fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetpwnamR(name, pwd, buf, buflen, result)

public fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetpwuidR(uid, pwd, buf, buflen, result)

public fun sigwait(set: ConstPtr, sig: MutPtr): CInt = externSigwait(set, sig)

public fun pthreadAtfork(prepare: PthreadAtforkPrepareCallback?, parent: PthreadAtforkPrepareCallback?, child: PthreadAtforkPrepareCallback?): CInt = externPthreadAtfork(prepare, parent, child)

public fun getgrgid(gid: GidT): MutPtr = externGetgrgid(gid)

public fun popen(command: ConstPtr, mode: ConstPtr): MutPtr = externPopen(command, mode)

public fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt = externFaccessat(dirfd, pathname, mode, flags)

public fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: PthreadCreateFCallback, value: MutPtr): CInt = externPthreadCreate(native, attr, f, value)

public fun acct(filename: ConstPtr): CInt = externAcct(filename)

public fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT = externWait4(pid, status, options, rusage)

public fun getitimer(which: CInt, currValue: MutPtr): CInt = externGetitimer(which, currValue)

public fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt = externSetitimer(which, newValue, oldValue)

public fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt = externRegcomp(preg, pattern, cflags)

public fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt = externRegexec(preg, input, nmatch, pmatch, eflags)

public fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT = externRegerror(errcode, preg, errbuf, errbufSize)

public fun regfree(preg: MutPtr) = externRegfree(preg)

public fun arc4random(): UInt = externArc4random()

public fun arc4randomBuf(buf: MutPtr, size: SizeT) = externArc4randomBuf(buf, size)

public fun arc4randomUniform(l: UInt): UInt = externArc4randomUniform(l)

public fun drand48(): CDouble = externDrand48()

public fun erand48(xseed: MutPtr): CDouble = externErand48(xseed)

public fun lrand48(): CLong = externLrand48()

public fun nrand48(xseed: MutPtr): CLong = externNrand48(xseed)

public fun mrand48(): CLong = externMrand48()

public fun jrand48(xseed: MutPtr): CLong = externJrand48(xseed)

public fun srand48(seed: CLong) = externSrand48(seed)

public fun seed48(xseed: MutPtr): MutPtr = externSeed48(xseed)

public fun lcong48(p: MutPtr) = externLcong48(p)

public fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt = externGetoptLong(argc, argv, optstring, longopts, longindex)

public fun strftime(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT = externStrftime(buf, maxsize, format, timeptr)

public fun strftimeL(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, locale: LocaleT): SizeT = externStrftimeL(buf, maxsize, format, timeptr, locale)

public fun devname(dev: DevT, modeT: ModeT): MutPtr = externDevname(dev, modeT)

public fun issetugid(): CInt = externIssetugid()
