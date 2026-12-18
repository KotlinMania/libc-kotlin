@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.ClockidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MqdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.DevT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSemDestroy")
private external fun wasiLibcUnixBsdFreebsdlikeSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSemInit")
private external fun wasiLibcUnixBsdFreebsdlikeSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixBsdFreebsdlikeSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDaemon")
private external fun wasiLibcUnixBsdFreebsdlikeDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGettimeofday")
private external fun wasiLibcUnixBsdFreebsdlikeGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeAccept4")
private external fun wasiLibcUnixBsdFreebsdlikeAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeAccept4(s.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeChflags")
private external fun wasiLibcUnixBsdFreebsdlikeChflags(p0: Int, p1: Long): Int

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    wasiLibcUnixBsdFreebsdlikeChflags(path.rawAddress.toInt(), flags.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeChflagsat")
private external fun wasiLibcUnixBsdFreebsdlikeChflagsat(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUlong, atflag: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeChflagsat(fd.toInt(), path.rawAddress.toInt(), flags.toLong(), atflag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeClockNanosleep")
private external fun wasiLibcUnixBsdFreebsdlikeClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeClockGetres")
private external fun wasiLibcUnixBsdFreebsdlikeClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeClockGettime")
private external fun wasiLibcUnixBsdFreebsdlikeClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeClockSettime")
private external fun wasiLibcUnixBsdFreebsdlikeClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeClockSettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeClockGetcpuclockid")
private external fun wasiLibcUnixBsdFreebsdlikeClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeClockGetcpuclockid(pid, clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadGetcpuclockid")
private external fun wasiLibcUnixBsdFreebsdlikePthreadGetcpuclockid(p0: Long, p1: Int): Int

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadGetcpuclockid(thread.toLong(), clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDirfd")
private external fun wasiLibcUnixBsdFreebsdlikeDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDuplocale")
private external fun wasiLibcUnixBsdFreebsdlikeDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeEndutxent")
private external fun wasiLibcUnixBsdFreebsdlikeEndutxent()

public actual fun endutxent() {
    wasiLibcUnixBsdFreebsdlikeEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFchflags")
private external fun wasiLibcUnixBsdFreebsdlikeFchflags(p0: Int, p1: Long): Int

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    wasiLibcUnixBsdFreebsdlikeFchflags(fd.toInt(), flags.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFexecve")
private external fun wasiLibcUnixBsdFreebsdlikeFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFutimens")
private external fun wasiLibcUnixBsdFreebsdlikeFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetdomainname")
private external fun wasiLibcUnixBsdFreebsdlikeGetdomainname(p0: Int, p1: Int): Int

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeGetdomainname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetgrentR")
private external fun wasiLibcUnixBsdFreebsdlikeGetgrentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeGetgrentR(grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetpwentR")
private external fun wasiLibcUnixBsdFreebsdlikeGetpwentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeGetpwentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetgrouplist")
private external fun wasiLibcUnixBsdFreebsdlikeGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeGetgrouplist(name.rawAddress.toInt(), basegid.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetnameinfo")
private external fun wasiLibcUnixBsdFreebsdlikeGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toLong(), serv.rawAddress.toInt(), servlen.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetpriority")
private external fun wasiLibcUnixBsdFreebsdlikeGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetresgid")
private external fun wasiLibcUnixBsdFreebsdlikeGetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeGetresgid(rgid.rawAddress.toInt(), egid.rawAddress.toInt(), sgid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetresuid")
private external fun wasiLibcUnixBsdFreebsdlikeGetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeGetresuid(ruid.rawAddress.toInt(), euid.rawAddress.toInt(), suid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetutxent")
private external fun wasiLibcUnixBsdFreebsdlikeGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetutxid")
private external fun wasiLibcUnixBsdFreebsdlikeGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetutxline")
private external fun wasiLibcUnixBsdFreebsdlikeGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeInitgroups")
private external fun wasiLibcUnixBsdFreebsdlikeInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasiLibcUnixBsdFreebsdlikeInitgroups(name.rawAddress.toInt(), basegid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKevent")
private external fun wasiLibcUnixBsdFreebsdlikeKevent(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeKevent(kq.toInt(), changelist.rawAddress.toInt(), nchanges.toInt(), eventlist.rawAddress.toInt(), nevents.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeLchflags")
private external fun wasiLibcUnixBsdFreebsdlikeLchflags(p0: Int, p1: Long): Int

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    wasiLibcUnixBsdFreebsdlikeLchflags(path.rawAddress.toInt(), flags.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeLutimes")
private external fun wasiLibcUnixBsdFreebsdlikeLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMemrchr")
private external fun wasiLibcUnixBsdFreebsdlikeMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMkfifoat")
private external fun wasiLibcUnixBsdFreebsdlikeMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixBsdFreebsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMknodat")
private external fun wasiLibcUnixBsdFreebsdlikeMknodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixBsdFreebsdlikeMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMallocUsableSize")
private external fun wasiLibcUnixBsdFreebsdlikeMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    wasiLibcUnixBsdFreebsdlikeMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMincore")
private external fun wasiLibcUnixBsdFreebsdlikeMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeNewlocale")
private external fun wasiLibcUnixBsdFreebsdlikeNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeNlLanginfoL")
private external fun wasiLibcUnixBsdFreebsdlikeNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeNlLanginfoL(item.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePipe2")
private external fun wasiLibcUnixBsdFreebsdlikePipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixFallocate")
private external fun wasiLibcUnixBsdFreebsdlikePosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixBsdFreebsdlikePosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixFadvise")
private external fun wasiLibcUnixBsdFreebsdlikePosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePpoll")
private external fun wasiLibcUnixBsdFreebsdlikePpoll(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePpoll(fds.rawAddress.toInt(), nfds.toInt(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePreadv")
private external fun wasiLibcUnixBsdFreebsdlikePreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixBsdFreebsdlikePreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadAttrGetNp")
private external fun wasiLibcUnixBsdFreebsdlikePthreadAttrGetNp(p0: Long, p1: Int): Int

public actual fun pthreadAttrGetNp(tid: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadAttrGetNp(tid.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadAttrGetguardsize")
private external fun wasiLibcUnixBsdFreebsdlikePthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadAttrSetguardsize")
private external fun wasiLibcUnixBsdFreebsdlikePthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadAttrGetstack")
private external fun wasiLibcUnixBsdFreebsdlikePthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadCondattrGetclock")
private external fun wasiLibcUnixBsdFreebsdlikePthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadCondattrGetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadCondattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadCondattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadCondattrSetclock")
private external fun wasiLibcUnixBsdFreebsdlikePthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadCondattrSetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadCondattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadCondattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadMainNp")
private external fun wasiLibcUnixBsdFreebsdlikePthreadMainNp(): Int

public actual fun pthreadMainNp(): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadMainNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadMutexTimedlock")
private external fun wasiLibcUnixBsdFreebsdlikePthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadMutexattrGetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadMutexattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadMutexattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadMutexattrSetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadRwlockattrGetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadRwlockattrSetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierattrInit")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierattrInit(p0: Int): Int

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierattrDestroy")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierattrDestroy(p0: Int): Int

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierattrGetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(attr.rawAddress.toInt(), shared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierattrSetpshared")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(attr.rawAddress.toInt(), shared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierInit")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierInit(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierInit(barrier.rawAddress.toInt(), attr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierDestroy")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierDestroy(p0: Int): Int

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierDestroy(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadBarrierWait")
private external fun wasiLibcUnixBsdFreebsdlikePthreadBarrierWait(p0: Int): Int

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadBarrierWait(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadGetNameNp")
private external fun wasiLibcUnixBsdFreebsdlikePthreadGetNameNp(p0: Long, p1: Int, p2: Long)

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    wasiLibcUnixBsdFreebsdlikePthreadGetNameNp(tid.toLong(), name.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadSetNameNp")
private external fun wasiLibcUnixBsdFreebsdlikePthreadSetNameNp(p0: Long, p1: Int)

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    wasiLibcUnixBsdFreebsdlikePthreadSetNameNp(tid.toLong(), name.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadGetnameNp")
private external fun wasiLibcUnixBsdFreebsdlikePthreadGetnameNp(p0: Long, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadGetnameNp(thread.toLong(), buffer.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadSetnameNp")
private external fun wasiLibcUnixBsdFreebsdlikePthreadSetnameNp(p0: Long, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadSetnameNp(thread.toLong(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadSetschedparam")
private external fun wasiLibcUnixBsdFreebsdlikePthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePthreadGetschedparam")
private external fun wasiLibcUnixBsdFreebsdlikePthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePtrace")
private external fun wasiLibcUnixBsdFreebsdlikePtrace(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePtrace(request.toInt(), pid, addr.rawAddress.toInt(), data.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeUtrace")
private external fun wasiLibcUnixBsdFreebsdlikeUtrace(p0: Int, p1: Long): Int

public actual fun utrace(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeUtrace(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePututxline")
private external fun wasiLibcUnixBsdFreebsdlikePututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikePututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePwritev")
private external fun wasiLibcUnixBsdFreebsdlikePwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixBsdFreebsdlikePwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeQuerylocale")
private external fun wasiLibcUnixBsdFreebsdlikeQuerylocale(p0: Int, p1: Int): Int

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr(wasiLibcUnixBsdFreebsdlikeQuerylocale(mask.toInt(), loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeRtprio")
private external fun wasiLibcUnixBsdFreebsdlikeRtprio(p0: Int, p1: Int, p2: Int): Int

public actual fun rtprio(function: CInt, pid: PidT, rtp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeRtprio(function.toInt(), pid, rtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSchedRrGetInterval")
private external fun wasiLibcUnixBsdFreebsdlikeSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSchedRrGetInterval(pid, t.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSchedGetparam")
private external fun wasiLibcUnixBsdFreebsdlikeSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSchedSetparam")
private external fun wasiLibcUnixBsdFreebsdlikeSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSchedGetscheduler")
private external fun wasiLibcUnixBsdFreebsdlikeSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixBsdFreebsdlikeSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSchedSetscheduler")
private external fun wasiLibcUnixBsdFreebsdlikeSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSemGetvalue")
private external fun wasiLibcUnixBsdFreebsdlikeSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSemTimedwait")
private external fun wasiLibcUnixBsdFreebsdlikeSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSendfile")
private external fun wasiLibcUnixBsdFreebsdlikeSendfile(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Int, p6: Int): Int

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, nbytes: SizeT, hdtr: MutPtr, sbytes: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeSendfile(fd.toInt(), s.toInt(), offset, nbytes.toLong(), hdtr.rawAddress.toInt(), sbytes.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSetdomainname")
private external fun wasiLibcUnixBsdFreebsdlikeSetdomainname(p0: Int, p1: Int): Int

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeSetdomainname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSethostname")
private external fun wasiLibcUnixBsdFreebsdlikeSethostname(p0: Int, p1: Int): Int

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeSethostname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSetpriority")
private external fun wasiLibcUnixBsdFreebsdlikeSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSetresgid")
private external fun wasiLibcUnixBsdFreebsdlikeSetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasiLibcUnixBsdFreebsdlikeSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSetresuid")
private external fun wasiLibcUnixBsdFreebsdlikeSetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasiLibcUnixBsdFreebsdlikeSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSettimeofday")
private external fun wasiLibcUnixBsdFreebsdlikeSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSetutxent")
private external fun wasiLibcUnixBsdFreebsdlikeSetutxent()

public actual fun setutxent() {
    wasiLibcUnixBsdFreebsdlikeSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeShmOpen")
private external fun wasiLibcUnixBsdFreebsdlikeShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixBsdFreebsdlikeShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSigtimedwait")
private external fun wasiLibcUnixBsdFreebsdlikeSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSigwaitinfo")
private external fun wasiLibcUnixBsdFreebsdlikeSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSysctl")
private external fun wasiLibcUnixBsdFreebsdlikeSysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeSysctl(name.rawAddress.toInt(), namelen.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSysctlbyname")
private external fun wasiLibcUnixBsdFreebsdlikeSysctlbyname(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeSysctlbyname(name.rawAddress.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSysctlnametomib")
private external fun wasiLibcUnixBsdFreebsdlikeSysctlnametomib(p0: Int, p1: Int, p2: Int): Int

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeSysctlnametomib(name.rawAddress.toInt(), mibp.rawAddress.toInt(), sizep.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeUselocale")
private external fun wasiLibcUnixBsdFreebsdlikeUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeUtimensat")
private external fun wasiLibcUnixBsdFreebsdlikeUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeNtpAdjtime")
private external fun wasiLibcUnixBsdFreebsdlikeNtpAdjtime(p0: Int): Int

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeNtpAdjtime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeNtpGettime")
private external fun wasiLibcUnixBsdFreebsdlikeNtpGettime(p0: Int): Int

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeNtpGettime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeDlIteratePhdr")
private external fun wasiLibcUnixBsdFreebsdlikeDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeIconvOpen")
private external fun wasiLibcUnixBsdFreebsdlikeIconvOpen(p0: Int, p1: Int): Int

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeIconvOpen(tocode.rawAddress.toInt(), fromcode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeIconv")
private external fun wasiLibcUnixBsdFreebsdlikeIconv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Long

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasiLibcUnixBsdFreebsdlikeIconv(cd.rawAddress.toInt(), inbuf.rawAddress.toInt(), inbytesleft.rawAddress.toInt(), outbuf.rawAddress.toInt(), outbytesleft.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeIconvClose")
private external fun wasiLibcUnixBsdFreebsdlikeIconvClose(p0: Int): Int

public actual fun iconvClose(cd: IconvT): CInt =
    wasiLibcUnixBsdFreebsdlikeIconvClose(cd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeExplicitBzero")
private external fun wasiLibcUnixBsdFreebsdlikeExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasiLibcUnixBsdFreebsdlikeExplicitBzero(s.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMemsetS")
private external fun wasiLibcUnixBsdFreebsdlikeMemsetS(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeMemsetS(s.rawAddress.toInt(), smax.toLong(), c.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGethostid")
private external fun wasiLibcUnixBsdFreebsdlikeGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixBsdFreebsdlikeGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeSethostid")
private external fun wasiLibcUnixBsdFreebsdlikeSethostid(p0: Long)

public actual fun sethostid(hostid: CLong) {
    wasiLibcUnixBsdFreebsdlikeSethostid(hostid.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeEui64Aton")
private external fun wasiLibcUnixBsdFreebsdlikeEui64Aton(p0: Int, p1: Int): Int

public actual fun eui64Aton(a: ConstPtr, e: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeEui64Aton(a.rawAddress.toInt(), e.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeEui64Ntoa")
private external fun wasiLibcUnixBsdFreebsdlikeEui64Ntoa(p0: Int, p1: Int, p2: Long): Int

public actual fun eui64Ntoa(id: ConstPtr, a: MutPtr, len: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeEui64Ntoa(id.rawAddress.toInt(), a.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeEui64Ntohost")
private external fun wasiLibcUnixBsdFreebsdlikeEui64Ntohost(p0: Int, p1: Long, p2: Int): Int

public actual fun eui64Ntohost(hostname: MutPtr, len: SizeT, id: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeEui64Ntohost(hostname.rawAddress.toInt(), len.toLong(), id.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeEui64Hostton")
private external fun wasiLibcUnixBsdFreebsdlikeEui64Hostton(p0: Int, p1: Int): Int

public actual fun eui64Hostton(hostname: ConstPtr, id: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeEui64Hostton(hostname.rawAddress.toInt(), id.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeEaccess")
private external fun wasiLibcUnixBsdFreebsdlikeEaccess(p0: Int, p1: Int): Int

public actual fun eaccess(path: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeEaccess(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKenv")
private external fun wasiLibcUnixBsdFreebsdlikeKenv(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun kenv(action: CInt, name: ConstPtr, value: MutPtr, len: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeKenv(action.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeReboot")
private external fun wasiLibcUnixBsdFreebsdlikeReboot(p0: Int): Int

public actual fun reboot(howto: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeReboot(howto.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeExect")
private external fun wasiLibcUnixBsdFreebsdlikeExect(p0: Int, p1: Int, p2: Int): Int

public actual fun exect(path: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeExect(path.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeExecvP")
private external fun wasiLibcUnixBsdFreebsdlikeExecvP(p0: Int, p1: Int, p2: Int): Int

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeExecvP(file.rawAddress.toInt(), searchPath.rawAddress.toInt(), argv.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMkostemp")
private external fun wasiLibcUnixBsdFreebsdlikeMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMkostemps")
private external fun wasiLibcUnixBsdFreebsdlikeMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawn")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnp")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrInit")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrDestroy")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrGetsigmask")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrSetsigmask")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrGetflags")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrSetflags")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrGetpgroup")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrSetpgroup")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrGetschedparam")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnattrSetschedparam")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnFileActionsInit")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqClose")
private external fun wasiLibcUnixBsdFreebsdlikeMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcUnixBsdFreebsdlikeMqClose(mqd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqGetattr")
private external fun wasiLibcUnixBsdFreebsdlikeMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeMqGetattr(mqd.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqNotify")
private external fun wasiLibcUnixBsdFreebsdlikeMqNotify(p0: Int, p1: Int): Int

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeMqNotify(mqd.rawAddress.toInt(), notification.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqOpen")
private external fun wasiLibcUnixBsdFreebsdlikeMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(wasiLibcUnixBsdFreebsdlikeMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqReceive")
private external fun wasiLibcUnixBsdFreebsdlikeMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeMqReceive(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqSend")
private external fun wasiLibcUnixBsdFreebsdlikeMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixBsdFreebsdlikeMqSend(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqSetattr")
private external fun wasiLibcUnixBsdFreebsdlikeMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeMqSetattr(mqd.rawAddress.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqTimedreceive")
private external fun wasiLibcUnixBsdFreebsdlikeMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeMqTimedreceive(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqTimedsend")
private external fun wasiLibcUnixBsdFreebsdlikeMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeMqTimedsend(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeMqUnlink")
private external fun wasiLibcUnixBsdFreebsdlikeMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetrandom")
private external fun wasiLibcUnixBsdFreebsdlikeGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixBsdFreebsdlikeGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeGetentropy")
private external fun wasiLibcUnixBsdFreebsdlikeGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeOpenpty")
private external fun wasiLibcUnixBsdFreebsdlikeOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeForkpty")
private external fun wasiLibcUnixBsdFreebsdlikeForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixBsdFreebsdlikeForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeLoginTty")
private external fun wasiLibcUnixBsdFreebsdlikeLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFparseln")
private external fun wasiLibcUnixBsdFreebsdlikeFparseln(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fparseln(stream: MutPtr, len: MutPtr, lineno: MutPtr, delim: ConstPtr, flags: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFparseln(stream.rawAddress.toInt(), len.rawAddress.toInt(), lineno.rawAddress.toInt(), delim.rawAddress.toInt(), flags.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeBacktrace")
private external fun wasiLibcUnixBsdFreebsdlikeBacktrace(p0: Int, p1: Long): Long

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    wasiLibcUnixBsdFreebsdlikeBacktrace(addrlist.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeBacktraceSymbols")
private external fun wasiLibcUnixBsdFreebsdlikeBacktraceSymbols(p0: Int, p1: Long): Int

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeBacktraceSymbols(addrlist.rawAddress.toInt(), len.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeBacktraceSymbolsFd")
private external fun wasiLibcUnixBsdFreebsdlikeBacktraceSymbolsFd(p0: Int, p1: Long, p2: Int): Int

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeBacktraceSymbolsFd(addrlist.rawAddress.toInt(), len.toLong(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmOpen")
private external fun wasiLibcUnixBsdFreebsdlikeKvmOpen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun kvmOpen(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errstr: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeKvmOpen(execfile.rawAddress.toInt(), corefile.rawAddress.toInt(), swapfile.rawAddress.toInt(), flags.toInt(), errstr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmClose")
private external fun wasiLibcUnixBsdFreebsdlikeKvmClose(p0: Int): Int

public actual fun kvmClose(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeKvmClose(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmGetprocs")
private external fun wasiLibcUnixBsdFreebsdlikeKvmGetprocs(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun kvmGetprocs(kd: MutPtr, op: CInt, arg: CInt, cnt: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeKvmGetprocs(kd.rawAddress.toInt(), op.toInt(), arg.toInt(), cnt.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmGetloadavg")
private external fun wasiLibcUnixBsdFreebsdlikeKvmGetloadavg(p0: Int, p1: Int, p2: Int): Int

public actual fun kvmGetloadavg(kd: MutPtr, loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeKvmGetloadavg(kd.rawAddress.toInt(), loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmOpenfiles")
private external fun wasiLibcUnixBsdFreebsdlikeKvmOpenfiles(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun kvmOpenfiles(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errbuf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeKvmOpenfiles(execfile.rawAddress.toInt(), corefile.rawAddress.toInt(), swapfile.rawAddress.toInt(), flags.toInt(), errbuf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmRead")
private external fun wasiLibcUnixBsdFreebsdlikeKvmRead(p0: Int, p1: Long, p2: Int, p3: Long): Long

public actual fun kvmRead(kd: MutPtr, addr: CUlong, buf: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeKvmRead(kd.rawAddress.toInt(), addr.toLong(), buf.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeKvmWrite")
private external fun wasiLibcUnixBsdFreebsdlikeKvmWrite(p0: Int, p1: Long, p2: Int, p3: Long): Long

public actual fun kvmWrite(kd: MutPtr, addr: CUlong, buf: ConstPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeKvmWrite(kd.rawAddress.toInt(), addr.toLong(), buf.rawAddress.toInt(), nbytes.toLong()).toIsize()
