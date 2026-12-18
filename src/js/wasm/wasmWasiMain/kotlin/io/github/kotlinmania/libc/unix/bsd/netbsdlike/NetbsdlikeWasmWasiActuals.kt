@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.*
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
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.IdtypeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.DevT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSetgrent")
private external fun wasiLibcUnixBsdNetbsdlikeSetgrent()

public actual fun setgrent() {
    wasiLibcUnixBsdNetbsdlikeSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSemDestroy")
private external fun wasiLibcUnixBsdNetbsdlikeSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSemInit")
private external fun wasiLibcUnixBsdNetbsdlikeSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixBsdNetbsdlikeSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeDaemon")
private external fun wasiLibcUnixBsdNetbsdlikeDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeAccept4")
private external fun wasiLibcUnixBsdNetbsdlikeAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeAccept4(s.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeMincore")
private external fun wasiLibcUnixBsdNetbsdlikeMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeClockGetres")
private external fun wasiLibcUnixBsdNetbsdlikeClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeClockGettime")
private external fun wasiLibcUnixBsdNetbsdlikeClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeClockSettime")
private external fun wasiLibcUnixBsdNetbsdlikeClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeClockSettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeErrno")
private external fun wasiLibcUnixBsdNetbsdlikeErrno(): Int

public actual fun errno(): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeErrno().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeShmOpen")
private external fun wasiLibcUnixBsdNetbsdlikeShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixBsdNetbsdlikeShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeMemrchr")
private external fun wasiLibcUnixBsdNetbsdlikeMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeMkostemp")
private external fun wasiLibcUnixBsdNetbsdlikeMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeMkostemps")
private external fun wasiLibcUnixBsdNetbsdlikeMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePwritev")
private external fun wasiLibcUnixBsdNetbsdlikePwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixBsdNetbsdlikePwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePreadv")
private external fun wasiLibcUnixBsdNetbsdlikePreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixBsdNetbsdlikePreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeFutimens")
private external fun wasiLibcUnixBsdNetbsdlikeFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeUtimensat")
private external fun wasiLibcUnixBsdNetbsdlikeUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeFdatasync")
private external fun wasiLibcUnixBsdNetbsdlikeFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeLoginTty")
private external fun wasiLibcUnixBsdNetbsdlikeLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeGetpriority")
private external fun wasiLibcUnixBsdNetbsdlikeGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixBsdNetbsdlikeGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSetpriority")
private external fun wasiLibcUnixBsdNetbsdlikeSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeMknodat")
private external fun wasiLibcUnixBsdNetbsdlikeMknodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixBsdNetbsdlikeMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeMkfifoat")
private external fun wasiLibcUnixBsdNetbsdlikeMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixBsdNetbsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSemTimedwait")
private external fun wasiLibcUnixBsdNetbsdlikeSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSemGetvalue")
private external fun wasiLibcUnixBsdNetbsdlikeSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadCondattrSetclock")
private external fun wasiLibcUnixBsdNetbsdlikePthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSethostname")
private external fun wasiLibcUnixBsdNetbsdlikeSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadMutexTimedlock")
private external fun wasiLibcUnixBsdNetbsdlikePthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadSpinInit")
private external fun wasiLibcUnixBsdNetbsdlikePthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadSpinDestroy")
private external fun wasiLibcUnixBsdNetbsdlikePthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadSpinLock")
private external fun wasiLibcUnixBsdNetbsdlikePthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadSpinTrylock")
private external fun wasiLibcUnixBsdNetbsdlikePthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadSpinUnlock")
private external fun wasiLibcUnixBsdNetbsdlikePthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadSetschedparam")
private external fun wasiLibcUnixBsdNetbsdlikePthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePthreadGetschedparam")
private external fun wasiLibcUnixBsdNetbsdlikePthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePipe2")
private external fun wasiLibcUnixBsdNetbsdlikePipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikePipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePpoll")
private external fun wasiLibcUnixBsdNetbsdlikePpoll(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePpoll(fds.rawAddress.toInt(), nfds.toInt(), ts.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeGetgrouplist")
private external fun wasiLibcUnixBsdNetbsdlikeGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeGetgrouplist(name.rawAddress.toInt(), basegid.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeInitgroups")
private external fun wasiLibcUnixBsdNetbsdlikeInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasiLibcUnixBsdNetbsdlikeInitgroups(name.rawAddress.toInt(), basegid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeGetdomainname")
private external fun wasiLibcUnixBsdNetbsdlikeGetdomainname(p0: Int, p1: Long): Int

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeGetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSetdomainname")
private external fun wasiLibcUnixBsdNetbsdlikeSetdomainname(p0: Int, p1: Long): Int

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeSetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeUname")
private external fun wasiLibcUnixBsdNetbsdlikeUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeShmget")
private external fun wasiLibcUnixBsdNetbsdlikeShmget(p0: Long, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeShmget(key.toLong(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeShmat")
private external fun wasiLibcUnixBsdNetbsdlikeShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeShmdt")
private external fun wasiLibcUnixBsdNetbsdlikeShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeShmctl")
private external fun wasiLibcUnixBsdNetbsdlikeShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeExecvpe")
private external fun wasiLibcUnixBsdNetbsdlikeExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeWaitid")
private external fun wasiLibcUnixBsdNetbsdlikeWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawn")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnp")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrInit")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrDestroy")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrGetflags")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrSetflags")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnFileActionsInit")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeReallocarray")
private external fun wasiLibcUnixBsdNetbsdlikeReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeGethostid")
private external fun wasiLibcUnixBsdNetbsdlikeGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixBsdNetbsdlikeGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSethostid")
private external fun wasiLibcUnixBsdNetbsdlikeSethostid(p0: Long): Int

public actual fun sethostid(hostid: CLong): CInt =
    wasiLibcUnixBsdNetbsdlikeSethostid(hostid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeFtok")
private external fun wasiLibcUnixBsdNetbsdlikeFtok(p0: Int, p1: Int): Long

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    wasiLibcUnixBsdNetbsdlikeFtok(path.rawAddress.toInt(), id.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeDirname")
private external fun wasiLibcUnixBsdNetbsdlikeDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeBasename")
private external fun wasiLibcUnixBsdNetbsdlikeBasename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeGetentropy")
private external fun wasiLibcUnixBsdNetbsdlikeGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeSendmmsg")
private external fun wasiLibcUnixBsdNetbsdlikeSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeSendmmsg(sockfd.toInt(), mmsg.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeRecvmmsg")
private external fun wasiLibcUnixBsdNetbsdlikeRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeRecvmmsg(sockfd.toInt(), mmsg.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeClosefrom")
private external fun wasiLibcUnixBsdNetbsdlikeClosefrom(p0: Int): Int

public actual fun closefrom(lowfd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeClosefrom(lowfd.toInt()).toCInt()
