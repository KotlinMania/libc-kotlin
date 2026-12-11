package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.MqdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.SiginfoT
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast

public fun interface QsortRComparCallback {
    public operator fun invoke(arg0: ConstPtr, arg1: ConstPtr, arg2: MutPtr): CInt
}

public fun interface Glob64ErrfuncCallback {
    public operator fun invoke(epath: ConstPtr, errnum: CInt): CInt
}

public fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt = externFgetspentR(fp, spbuf, buf, buflen, spbufp)

public fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt = externSgetspentR(s, spbuf, buf, buflen, spbufp)

public fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt = externGetspentR(spbuf, buf, buflen, spbufp)

public fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: QsortRComparCallback?, arg: MutPtr) = externQsortR(base, num, size, compar, arg)

public fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt = externSendmmsg(sockfd, msgvec, vlen, flags)

public fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt = externRecvmmsg(sockfd, msgvec, vlen, flags, timeout)

public fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt = externGetrlimit64(resource, rlim)

public fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt = externSetrlimit64(resource, rlim)

public fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt = externGetrlimit(resource, rlim)

public fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt = externSetrlimit(resource, rlim)

public fun prlimit(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt = externPrlimit(pid, resource, newLimit, oldLimit)

public fun prlimit64(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt = externPrlimit64(pid, resource, newLimit, oldLimit)

public fun utmpname(file: ConstPtr): CInt = externUtmpname(file)

public fun utmpxname(file: ConstPtr): CInt = externUtmpxname(file)

public fun getutxent(): MutPtr = externGetutxent()

public fun getutxid(ut: ConstPtr): MutPtr = externGetutxid(ut)

public fun getutxline(ut: ConstPtr): MutPtr = externGetutxline(ut)

public fun pututxline(ut: ConstPtr): MutPtr = externPututxline(ut)

public fun setutxent() = externSetutxent()

public fun endutxent() = externEndutxent()

public fun getpt(): CInt = externGetpt()

public fun mallopt(param: CInt, value: CInt): CInt = externMallopt(param, value)

public fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt = externGettimeofday(tp, tz)

public fun getentropy(buf: MutPtr, buflen: SizeT): CInt = externGetentropy(buf, buflen)

public fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT = externGetrandom(buf, buflen, flags)

public fun getauxval(type: CUlong): CUlong = externGetauxval(type)

public fun adjtimex(buf: MutPtr): CInt = externAdjtimex(buf)

public fun ntpAdjtime(buf: MutPtr): CInt = externNtpAdjtime(buf)

public fun ntpGettime(buf: MutPtr): CInt = externNtpGettime(buf)

public fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt = externClockAdjtime(clkId, buf)

public fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt = externFanotifyMark(fd, flags, mask, dirfd, path)

public fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT = externPreadv2(fd, iov, iovcnt, offset, flags)

public fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT = externPwritev2(fd, iov, iovcnt, offset, flags)

public fun preadv64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT = externPreadv64v2(fd, iov, iovcnt, offset, flags)

public fun pwritev64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT = externPwritev64v2(fd, iov, iovcnt, offset, flags)

public fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt = externRenameat2(olddirfd, oldpath, newdirfd, newpath, flags)

// Added in `glibc` 2.25
public fun explicitBzero(s: MutPtr, len: SizeT) = externExplicitBzero(s, len)

// Added in `glibc` 2.29
public fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr = externReallocarray(ptr, nmemb, size)

public fun ctermid(s: MutPtr): MutPtr = externCtermid(s)

public fun backtrace(buf: MutPtr, sz: CInt): CInt = externBacktrace(buf, sz)

public fun backtraceSymbols(buffer: ConstPtr, len: CInt): MutPtr = externBacktraceSymbols(buffer, len)

public fun backtraceSymbolsFd(buffer: ConstPtr, len: CInt, fd: CInt) = externBacktraceSymbolsFd(buffer, len, fd)

public fun glob64(pattern: ConstPtr, flags: CInt, errfunc: Glob64ErrfuncCallback?, pglob: MutPtr): CInt = externGlob64(pattern, flags, errfunc, pglob)

public fun globfree64(pglob: MutPtr) = externGlobfree64(pglob)

public fun ptrace(request: CUint, vararg variadicArgs: Long): CLong = externPtrace(request, *variadicArgs)

public fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt = externPthreadAttrGetaffinityNp(attr, cpusetsize, cpuset)

public fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt = externPthreadAttrSetaffinityNp(attr, cpusetsize, cpuset)

public fun getpriority(which: PriorityWhichT, who: IdT): CInt = externGetpriority(which, who)

public fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt = externSetpriority(which, who, prio)

public fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt = externPthreadRwlockattrGetkindNp(attr, value)

public fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt = externPthreadRwlockattrSetkindNp(attr, value)

public fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt = externPthreadSigqueue(thread, sig, value)

public fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt = externPthreadTryjoinNp(thread, retval)

public fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt = externPthreadTimedjoinNp(thread, retval, abstime)

public fun mallinfo(): Mallinfo = externMallinfo()

public fun mallinfo2(): Mallinfo2 = externMallinfo2()

public fun mallocStats() = externMallocStats()

public fun mallocInfo(options: CInt, stream: MutPtr): CInt = externMallocInfo(options, stream)

public fun mallocUsableSize(ptr: MutPtr): SizeT = externMallocUsableSize(ptr)

public fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetpwentR(pwd, buf, buflen, result)

public fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetgrentR(grp, buf, buflen, result)

public fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externFgetpwentR(stream, pwd, buf, buflen, result)

public fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externFgetgrentR(stream, grp, buf, buflen, result)

public fun putpwent(p: ConstPtr, stream: MutPtr): CInt = externPutpwent(p, stream)

public fun putgrent(grp: ConstPtr, stream: MutPtr): CInt = externPutgrent(grp, stream)

public fun sethostid(hostid: CLong): CInt = externSethostid(hostid)

public fun memfdCreate(name: ConstPtr, flags: CUint): CInt = externMemfdCreate(name, flags)

public fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt = externMlock2(addr, len, flags)

public fun euidaccess(pathname: ConstPtr, mode: CInt): CInt = externEuidaccess(pathname, mode)

public fun eaccess(pathname: ConstPtr, mode: CInt): CInt = externEaccess(pathname, mode)

public fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr = externAsctimeR(tm, buf)

public fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr = externCtimeR(timep, buf)

public fun dirname(path: MutPtr): MutPtr = externDirname(path)

/**
 * POSIX version of `basename(3)`, defined in `libgen.h`.
 */
public fun posixBasename(path: MutPtr): MutPtr = externPosixBasename(path)

/**
 * GNU version of `basename(3)`, defined in `string.h`.
 */
public fun gnuBasename(path: ConstPtr): MutPtr = externGnuBasename(path)

public fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr = externDlmopen(lmid, filename, flag)

public fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt = externDlinfo(handle, request, info)

public fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt = externDladdr1(addr, info, extraInfo, flags)

public fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr = externDlvsym(handle, symbol, version)

public fun mallocTrim(pad: SizeT): CInt = externMallocTrim(pad)

public fun gnuGetLibcRelease(): ConstPtr = externGnuGetLibcRelease()

public fun gnuGetLibcVersion(): ConstPtr = externGnuGetLibcVersion()

// posix/spawn.h
// Added in `glibc` 2.29
public fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt = externPosixSpawnFileActionsAddchdirNp(actions, path)

// Added in `glibc` 2.29
public fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt = externPosixSpawnFileActionsAddfchdirNp(actions, fd)

// Added in `glibc` 2.34
public fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt = externPosixSpawnFileActionsAddclosefromNp(actions, from)

// Added in `glibc` 2.35
public fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt = externPosixSpawnFileActionsAddtcsetpgrpNp(actions, tcfd)

// mntent.h
public fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr = externGetmntentR(stream, mntbuf, buf, buflen)

public fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt = externExecveat(dirfd, pathname, argv, envp, flags)

// Added in `glibc` 2.34
public fun closeRange(first: CUint, last: CUint, flags: CInt): CInt = externCloseRange(first, last, flags)

public fun mqNotify(mqdes: MqdT, sevp: ConstPtr): CInt = externMqNotify(mqdes, sevp)

public fun epollPwait2(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: ConstPtr, sigmask: ConstPtr): CInt = externEpollPwait2(epfd, events, maxevents, timeout, sigmask)

public fun mempcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externMempcpy(dest, src, n)

public fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt = externTgkill(tgid, tid, sig)

public fun SiginfoT.siAddr(): MutPtr {
    open class SiginfoSigfault(
        public var siSigno: CInt,
        public var siErrno: CInt,
        public var siCode: CInt,
        public var siAddr: MutPtr,
    )
    fun localTypeLayoutL382C15(): TypeLayout<SiginfoSigfault> =
        object : TypeLayout<SiginfoSigfault> {
            override val alignBytes: Long = 8L
            override val sizeBytes: Long = 24L
            override fun readNative(addr: Long): SiginfoSigfault =
                SiginfoSigfault(
                    (PrimitiveLayouts.I32).readNative(addr),
                    (PrimitiveLayouts.I32).readNative(addr + 4L),
                    (PrimitiveLayouts.I32).readNative(addr + 8L),
                    (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                )
            override fun writeNative(addr: Long, value: SiginfoSigfault) {
                (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siErrno)
                (PrimitiveLayouts.I32).writeNative(addr + 8L, value.siCode)
                (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.siAddr)
            }
            override fun readBytes(buf: ByteArray, offset: Int): SiginfoSigfault =
                SiginfoSigfault(
                    (PrimitiveLayouts.I32).readBytes(buf, offset),
                    (PrimitiveLayouts.I32).readBytes(buf, offset + 4),
                    (PrimitiveLayouts.I32).readBytes(buf, offset + 8),
                    (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset + 16),
                )
            override fun writeBytes(buf: ByteArray, offset: Int, value: SiginfoSigfault) {
                (PrimitiveLayouts.I32).writeBytes(buf, offset, value.siSigno)
                (PrimitiveLayouts.I32).writeBytes(buf, offset + 4, value.siErrno)
                (PrimitiveLayouts.I32).writeBytes(buf, offset + 8, value.siCode)
                (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset + 16, value.siAddr)
            }
        }
    return (localTypeLayoutL382C15()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).siAddr
}

public fun SiginfoT.siValue(): Sigval {
    open class SiginfoTimer(
        public var siSigno: CInt,
        public var siErrno: CInt,
        public var siCode: CInt,
        public var siTid: CInt,
        public var siOverrun: CInt,
        public var siSigval: Sigval,
    )
    return (UnresolvedTypeLayout<SiginfoTimer>()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).siSigval
}

public fun SiginfoT.sifields(): Sifields = (UnresolvedTypeLayout<SiginfoF>()).readNative(((constPtrFromRustCast(this)).cast()).rawAddress).sifields

public fun SiginfoT.siPid(): PidT = this.sifields().sigchld.siPid

public fun SiginfoT.siUid(): UidT = this.sifields().sigchld.siUid

public fun SiginfoT.siStatus(): CInt = this.sifields().sigchld.siStatus

public fun SiginfoT.siUtime(): CLong = this.sifields().sigchld.siUtime

public fun SiginfoT.siStime(): CLong = this.sifields().sigchld.siStime
