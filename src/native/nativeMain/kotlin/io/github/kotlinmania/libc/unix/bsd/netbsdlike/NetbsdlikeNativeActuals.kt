@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeAccept4
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeBasename
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeClockGetres
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeClockGettime
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeClockSettime
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeClosefrom
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeDaemon
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeDirname
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeErrno
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeExecvpe
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeFdatasync
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeFtok
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeFutimens
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeGetdomainname
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeGetentropy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeGetgrouplist
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeGethostid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeGetpriority
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeInitgroups
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeLoginTty
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeMemrchr
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeMincore
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeMkfifoat
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeMknodat
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeMkostemp
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeMkostemps
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePipe2
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawn
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnFileActionsInit
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrDestroy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrGetflags
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrInit
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrSetflags
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePosixSpawnp
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePpoll
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePreadv
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadCondattrSetclock
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadGetschedparam
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadMutexTimedlock
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadSetschedparam
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadSpinDestroy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadSpinInit
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadSpinLock
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadSpinTrylock
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePthreadSpinUnlock
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikePwritev
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeReallocarray
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeRecvmmsg
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSemDestroy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSemGetvalue
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSemInit
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSemTimedwait
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSendmmsg
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSetdomainname
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSetgrent
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSethostid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSethostname
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeSetpriority
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeShmOpen
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeShmat
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeShmctl
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeShmdt
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeShmget
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeUname
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeUtimensat
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.cinterop.libcUnixBsdNetbsdlikeWaitid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.IdtypeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.DevT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun setgrent() {
    libcUnixBsdNetbsdlikeSetgrent()
}

public actual fun semDestroy(sem: MutPtr): CInt =
    libcUnixBsdNetbsdlikeSemDestroy(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixBsdNetbsdlikeSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared.toInt(), value.toUInt()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixBsdNetbsdlikeDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeAccept4(s.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    libcUnixBsdNetbsdlikeMincore(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), vec.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixBsdNetbsdlikeClockGetres(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixBsdNetbsdlikeClockGettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeClockSettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeErrno()?.toLong() ?: 0L)

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixBsdNetbsdlikeShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeMemrchr(cx.rawAddress.toCPointer<ByteVar>(), c.toInt(), n.toULong())?.toLong() ?: 0L)

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeMkostemp(template.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeMkostemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixBsdNetbsdlikePwritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixBsdNetbsdlikePreadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset).toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeFutimens(fd.toInt(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixBsdNetbsdlikeUtimensat(dirfd.toInt(), path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    libcUnixBsdNetbsdlikeFdatasync(fd.toInt()).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    libcUnixBsdNetbsdlikeLoginTty(fd.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    libcUnixBsdNetbsdlikeGetpriority(which.toInt(), who).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    libcUnixBsdNetbsdlikeSetpriority(which.toInt(), who, prio.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixBsdNetbsdlikeMknodat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode, dev).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixBsdNetbsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixBsdNetbsdlikeSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcUnixBsdNetbsdlikePthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    libcUnixBsdNetbsdlikeSethostname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePthreadMutexTimedlock(lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcUnixBsdNetbsdlikePthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    libcUnixBsdNetbsdlikePthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    libcUnixBsdNetbsdlikePthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    libcUnixBsdNetbsdlikePthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    libcUnixBsdNetbsdlikePthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePthreadSetschedparam(native.toULong(), policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcUnixBsdNetbsdlikePthreadGetschedparam(native.toULong(), policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    libcUnixBsdNetbsdlikePipe2(fds.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePpoll(fds.rawAddress.toCPointer<ByteVar>(), nfds.toUInt(), ts.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixBsdNetbsdlikeGetgrouplist(name.rawAddress.toCPointer<ByteVar>(), basegid, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    libcUnixBsdNetbsdlikeInitgroups(name.rawAddress.toCPointer<ByteVar>(), basegid).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    libcUnixBsdNetbsdlikeGetdomainname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    libcUnixBsdNetbsdlikeSetdomainname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    libcUnixBsdNetbsdlikeUname(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    libcUnixBsdNetbsdlikeShmget(key.toLong(), size.toULong(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeShmat(shmid.toInt(), shmaddr.rawAddress.toCPointer<ByteVar>(), shmflg.toInt())?.toLong() ?: 0L)

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeShmdt(shmaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixBsdNetbsdlikeShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeExecvpe(file.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixBsdNetbsdlikeWaitid(idtype.toInt(), id, infop.rawAddress.toCPointer<ByteVar>(), options.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawn(pid.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnp(pid.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrGetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrSetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnFileActionsInit(actions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(actions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeReallocarray(ptr.rawAddress.toCPointer<ByteVar>(), nmemb.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun gethostid(): CLong =
    libcUnixBsdNetbsdlikeGethostid().toCLong()

public actual fun sethostid(hostid: CLong): CInt =
    libcUnixBsdNetbsdlikeSethostid(hostid.toLong()).toCInt()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    libcUnixBsdNetbsdlikeFtok(path.rawAddress.toCPointer<ByteVar>(), id.toInt()).toCLong()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeDirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixBsdNetbsdlikeGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun sendmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeSendmmsg(sockfd.toInt(), mmsg.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    libcUnixBsdNetbsdlikeRecvmmsg(sockfd.toInt(), mmsg.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    libcUnixBsdNetbsdlikeClosefrom(lowfd.toInt()).toCInt()
