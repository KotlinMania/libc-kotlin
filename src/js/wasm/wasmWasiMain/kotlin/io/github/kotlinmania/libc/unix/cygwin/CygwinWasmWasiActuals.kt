@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.cygwin

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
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
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSigwait")
private external fun wasiLibcUnixCygwinSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixCygwinSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSigwaitinfo")
private external fun wasiLibcUnixCygwinSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixCygwinSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSigmask")
private external fun wasiLibcUnixCygwinPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSigsuspend")
private external fun wasiLibcUnixCygwinSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixCygwinSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSigaltstack")
private external fun wasiLibcUnixCygwinSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixCygwinSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadKill")
private external fun wasiLibcUnixCygwinPthreadKill(p0: Int, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixCygwinPthreadKill(thread.rawAddress.toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSigtimedwait")
private external fun wasiLibcUnixCygwinSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixCygwinSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStrftime")
private external fun wasiLibcUnixCygwinStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasiLibcUnixCygwinStrftime(s.rawAddress.toInt(), max.toLong(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinAsctimeR")
private external fun wasiLibcUnixCygwinAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinAsctimeR(tm.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinCtimeR")
private external fun wasiLibcUnixCygwinCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinCtimeR(timep.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStrptime")
private external fun wasiLibcUnixCygwinStrptime(p0: Int, p1: Int, p2: Int): Int

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinStrptime(s.rawAddress.toInt(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinClockSettime")
private external fun wasiLibcUnixCygwinClockSettime(p0: Long, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixCygwinClockSettime(clkId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinClockGettime")
private external fun wasiLibcUnixCygwinClockGettime(p0: Long, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixCygwinClockGettime(clkId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinClockGetres")
private external fun wasiLibcUnixCygwinClockGetres(p0: Long, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixCygwinClockGetres(clkId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimerCreate")
private external fun wasiLibcUnixCygwinTimerCreate(p0: Long, p1: Int, p2: Int): Int

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixCygwinTimerCreate(clockid.toLong(), sevp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimerDelete")
private external fun wasiLibcUnixCygwinTimerDelete(p0: Long): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixCygwinTimerDelete(timerid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimerSettime")
private external fun wasiLibcUnixCygwinTimerSettime(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixCygwinTimerSettime(timerid.toLong(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimerGettime")
private external fun wasiLibcUnixCygwinTimerGettime(p0: Long, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasiLibcUnixCygwinTimerGettime(timerid.toLong(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimerGetoverrun")
private external fun wasiLibcUnixCygwinTimerGetoverrun(p0: Long): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixCygwinTimerGetoverrun(timerid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinClockNanosleep")
private external fun wasiLibcUnixCygwinClockNanosleep(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixCygwinClockNanosleep(clkId.toLong(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinClockGetcpuclockid")
private external fun wasiLibcUnixCygwinClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixCygwinClockGetcpuclockid(pid, clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFutimes")
private external fun wasiLibcUnixCygwinFutimes(p0: Int, p1: Int): Int

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixCygwinFutimes(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinLutimes")
private external fun wasiLibcUnixCygwinLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixCygwinLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSettimeofday")
private external fun wasiLibcUnixCygwinSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixCygwinSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetitimer")
private external fun wasiLibcUnixCygwinGetitimer(p0: Int, p1: Int): Int

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixCygwinGetitimer(which.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSetitimer")
private external fun wasiLibcUnixCygwinSetitimer(p0: Int, p1: Int, p2: Int): Int

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixCygwinSetitimer(which.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGettimeofday")
private external fun wasiLibcUnixCygwinGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixCygwinGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFutimesat")
private external fun wasiLibcUnixCygwinFutimesat(p0: Int, p1: Int, p2: Int): Int

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixCygwinFutimesat(fd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetrlimit")
private external fun wasiLibcUnixCygwinGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixCygwinGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSetrlimit")
private external fun wasiLibcUnixCygwinSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixCygwinSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpriority")
private external fun wasiLibcUnixCygwinGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixCygwinGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSetpriority")
private external fun wasiLibcUnixCygwinSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixCygwinSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpwnamR")
private external fun wasiLibcUnixCygwinGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixCygwinGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpwuidR")
private external fun wasiLibcUnixCygwinGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixCygwinGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpwent")
private external fun wasiLibcUnixCygwinGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixCygwinGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSetpwent")
private external fun wasiLibcUnixCygwinSetpwent()

public actual fun setpwent() {
    wasiLibcUnixCygwinSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinEndpwent")
private external fun wasiLibcUnixCygwinEndpwent()

public actual fun endpwent() {
    wasiLibcUnixCygwinEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinIfNameindex")
private external fun wasiLibcUnixCygwinIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixCygwinIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinIfFreenameindex")
private external fun wasiLibcUnixCygwinIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixCygwinIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinReadv")
private external fun wasiLibcUnixCygwinReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixCygwinReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinWritev")
private external fun wasiLibcUnixCygwinWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixCygwinWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMkfifoat")
private external fun wasiLibcUnixCygwinMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixCygwinMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMknodat")
private external fun wasiLibcUnixCygwinMknodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixCygwinMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinUtimensat")
private external fun wasiLibcUnixCygwinUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixCygwinUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFutimens")
private external fun wasiLibcUnixCygwinFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixCygwinFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinDlfork")
private external fun wasiLibcUnixCygwinDlfork(p0: Int)

public actual fun dlfork(value: CInt) {
    wasiLibcUnixCygwinDlfork(value.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinAccept4")
private external fun wasiLibcUnixCygwinAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasiLibcUnixCygwinAccept4(s.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinBind")
private external fun wasiLibcUnixCygwinBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixCygwinBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinRecvfrom")
private external fun wasiLibcUnixCygwinRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixCygwinRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinRecvmsg")
private external fun wasiLibcUnixCygwinRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixCygwinRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSendmsg")
private external fun wasiLibcUnixCygwinSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixCygwinSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetnameinfo")
private external fun wasiLibcUnixCygwinGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, sevlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixCygwinGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), sevlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPpoll")
private external fun wasiLibcUnixCygwinPpoll(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixCygwinPpoll(fds.rawAddress.toInt(), nfds.toInt(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinNewlocale")
private external fun wasiLibcUnixCygwinNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixCygwinNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFreelocale")
private external fun wasiLibcUnixCygwinFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixCygwinFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinDuplocale")
private external fun wasiLibcUnixCygwinDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixCygwinDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinUselocale")
private external fun wasiLibcUnixCygwinUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixCygwinUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemInit")
private external fun wasiLibcUnixCygwinSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixCygwinSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemDestroy")
private external fun wasiLibcUnixCygwinSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixCygwinSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemOpen")
private external fun wasiLibcUnixCygwinSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixCygwinSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemClose")
private external fun wasiLibcUnixCygwinSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixCygwinSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemUnlink")
private external fun wasiLibcUnixCygwinSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixCygwinSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemTimedwait")
private external fun wasiLibcUnixCygwinSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixCygwinSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSemGetvalue")
private external fun wasiLibcUnixCygwinSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixCygwinSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinClearenv")
private external fun wasiLibcUnixCygwinClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcUnixCygwinClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPtsnameR")
private external fun wasiLibcUnixCygwinPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixCygwinPtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpt")
private external fun wasiLibcUnixCygwinGetpt(): Int

public actual fun getpt(): CInt =
    wasiLibcUnixCygwinGetpt().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMemalign")
private external fun wasiLibcUnixCygwinMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixCygwinMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetloadavg")
private external fun wasiLibcUnixCygwinGetloadavg(p0: Int, p1: Int): Int

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixCygwinGetloadavg(loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinAbs")
private external fun wasiLibcUnixCygwinAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixCygwinAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinArc4random")
private external fun wasiLibcUnixCygwinArc4random(): Int

public actual fun arc4random(): kotlin.UInt =
    wasiLibcUnixCygwinArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinArc4randomUniform")
private external fun wasiLibcUnixCygwinArc4randomUniform(p0: Int): Int

public actual fun arc4randomUniform(l: kotlin.UInt): kotlin.UInt =
    wasiLibcUnixCygwinArc4randomUniform(l.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinArc4randomBuf")
private external fun wasiLibcUnixCygwinArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    wasiLibcUnixCygwinArc4randomBuf(buf.rawAddress.toInt(), size.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinLabs")
private external fun wasiLibcUnixCygwinLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixCygwinLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMkostemp")
private external fun wasiLibcUnixCygwinMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixCygwinMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMkostemps")
private external fun wasiLibcUnixCygwinMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixCygwinMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMkstemps")
private external fun wasiLibcUnixCygwinMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixCygwinMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinRand")
private external fun wasiLibcUnixCygwinRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixCygwinRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinReallocarray")
private external fun wasiLibcUnixCygwinReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixCygwinReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinReallocf")
private external fun wasiLibcUnixCygwinReallocf(p0: Int, p1: Long): Int

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixCygwinReallocf(ptr.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSrand")
private external fun wasiLibcUnixCygwinSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixCygwinSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinDrand48")
private external fun wasiLibcUnixCygwinDrand48(): Double

public actual fun drand48(): CDouble =
    wasiLibcUnixCygwinDrand48().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinErand48")
private external fun wasiLibcUnixCygwinErand48(p0: Int): Double

public actual fun erand48(xseed: MutPtr): CDouble =
    wasiLibcUnixCygwinErand48(xseed.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinJrand48")
private external fun wasiLibcUnixCygwinJrand48(p0: Int): Long

public actual fun jrand48(xseed: MutPtr): CLong =
    wasiLibcUnixCygwinJrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinLcong48")
private external fun wasiLibcUnixCygwinLcong48(p0: Int)

public actual fun lcong48(p: MutPtr) {
    wasiLibcUnixCygwinLcong48(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinLrand48")
private external fun wasiLibcUnixCygwinLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcUnixCygwinLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMrand48")
private external fun wasiLibcUnixCygwinMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcUnixCygwinMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinNrand48")
private external fun wasiLibcUnixCygwinNrand48(p0: Int): Long

public actual fun nrand48(xseed: MutPtr): CLong =
    wasiLibcUnixCygwinNrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSeed48")
private external fun wasiLibcUnixCygwinSeed48(p0: Int): Int

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinSeed48(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSrand48")
private external fun wasiLibcUnixCygwinSrand48(p0: Long)

public actual fun srand48(seed: CLong) {
    wasiLibcUnixCygwinSrand48(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinQsortR")
private external fun wasiLibcUnixCygwinQsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixCygwinQsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMprotect")
private external fun wasiLibcUnixCygwinMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixCygwinMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMsync")
private external fun wasiLibcUnixCygwinMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixCygwinMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixMadvise")
private external fun wasiLibcUnixCygwinPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixCygwinPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMadvise")
private external fun wasiLibcUnixCygwinMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixCygwinMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinShmOpen")
private external fun wasiLibcUnixCygwinShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixCygwinShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinShmUnlink")
private external fun wasiLibcUnixCygwinShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixCygwinShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinExplicitBzero")
private external fun wasiLibcUnixCygwinExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasiLibcUnixCygwinExplicitBzero(s.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFfs")
private external fun wasiLibcUnixCygwinFfs(p0: Int): Int

public actual fun ffs(value: CInt): CInt =
    wasiLibcUnixCygwinFfs(value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFfsl")
private external fun wasiLibcUnixCygwinFfsl(p0: Long): Int

public actual fun ffsl(value: CLong): CInt =
    wasiLibcUnixCygwinFfsl(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFfsll")
private external fun wasiLibcUnixCygwinFfsll(p0: Long): Int

public actual fun ffsll(value: CLonglong): CInt =
    wasiLibcUnixCygwinFfsll(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFls")
private external fun wasiLibcUnixCygwinFls(p0: Int): Int

public actual fun fls(value: CInt): CInt =
    wasiLibcUnixCygwinFls(value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFlsl")
private external fun wasiLibcUnixCygwinFlsl(p0: Long): Int

public actual fun flsl(value: CLong): CInt =
    wasiLibcUnixCygwinFlsl(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFlsll")
private external fun wasiLibcUnixCygwinFlsll(p0: Long): Int

public actual fun flsll(value: CLonglong): CInt =
    wasiLibcUnixCygwinFlsll(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStrcasecmpL")
private external fun wasiLibcUnixCygwinStrcasecmpL(p0: Int, p1: Int, p2: Int): Int

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    wasiLibcUnixCygwinStrcasecmpL(s1.rawAddress.toInt(), s2.rawAddress.toInt(), loc.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStrncasecmpL")
private external fun wasiLibcUnixCygwinStrncasecmpL(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    wasiLibcUnixCygwinStrncasecmpL(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong(), loc.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimingsafeBcmp")
private external fun wasiLibcUnixCygwinTimingsafeBcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixCygwinTimingsafeBcmp(a.rawAddress.toInt(), b.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTimingsafeMemcmp")
private external fun wasiLibcUnixCygwinTimingsafeMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixCygwinTimingsafeMemcmp(a.rawAddress.toInt(), b.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMemmem")
private external fun wasiLibcUnixCygwinMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixCygwinMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMemrchr")
private external fun wasiLibcUnixCygwinMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixCygwinMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStrerrorR")
private external fun wasiLibcUnixCygwinStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixCygwinStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStrsep")
private external fun wasiLibcUnixCygwinStrsep(p0: Int, p1: Int): Int

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinStrsep(string.rawAddress.toInt(), delim.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinBasename")
private external fun wasiLibcUnixCygwinBasename(p0: Int): Int

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinDaemon")
private external fun wasiLibcUnixCygwinDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixCygwinDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinDup3")
private external fun wasiLibcUnixCygwinDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasiLibcUnixCygwinDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinEaccess")
private external fun wasiLibcUnixCygwinEaccess(p0: Int, p1: Int): Int

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixCygwinEaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinEuidaccess")
private external fun wasiLibcUnixCygwinEuidaccess(p0: Int, p1: Int): Int

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixCygwinEuidaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinExecvpe")
private external fun wasiLibcUnixCygwinExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixCygwinExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFaccessat")
private external fun wasiLibcUnixCygwinFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixCygwinFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFexecve")
private external fun wasiLibcUnixCygwinFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixCygwinFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFdatasync")
private external fun wasiLibcUnixCygwinFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixCygwinFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetdomainname")
private external fun wasiLibcUnixCygwinGetdomainname(p0: Int, p1: Long): Int

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixCygwinGetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetentropy")
private external fun wasiLibcUnixCygwinGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixCygwinGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGethostid")
private external fun wasiLibcUnixCygwinGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixCygwinGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpagesize")
private external fun wasiLibcUnixCygwinGetpagesize(): Int

public actual fun getpagesize(): CInt =
    wasiLibcUnixCygwinGetpagesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetpeereid")
private external fun wasiLibcUnixCygwinGetpeereid(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasiLibcUnixCygwinGetpeereid(socket.toInt(), euid.rawAddress.toInt(), egid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadAtfork")
private external fun wasiLibcUnixCygwinPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixCygwinPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPipe2")
private external fun wasiLibcUnixCygwinPipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixCygwinPipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSbrk")
private external fun wasiLibcUnixCygwinSbrk(p0: Long): Int

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasiLibcUnixCygwinSbrk(increment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSetgroups")
private external fun wasiLibcUnixCygwinSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasiLibcUnixCygwinSetgroups(ngroups.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSethostname")
private external fun wasiLibcUnixCygwinSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixCygwinSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinVhangup")
private external fun wasiLibcUnixCygwinVhangup(): Int

public actual fun vhangup(): CInt =
    wasiLibcUnixCygwinVhangup().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetdtablesize")
private external fun wasiLibcUnixCygwinGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixCygwinGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSync")
private external fun wasiLibcUnixCygwinSync()

public actual fun sync() {
    wasiLibcUnixCygwinSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinErrno")
private external fun wasiLibcUnixCygwinErrno(): Int

public actual fun errno(): MutPtr =
    MutPtr(wasiLibcUnixCygwinErrno().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedSetparam")
private external fun wasiLibcUnixCygwinSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixCygwinSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedGetparam")
private external fun wasiLibcUnixCygwinSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixCygwinSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedSetscheduler")
private external fun wasiLibcUnixCygwinSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixCygwinSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedGetscheduler")
private external fun wasiLibcUnixCygwinSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixCygwinSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedGetPriorityMax")
private external fun wasiLibcUnixCygwinSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixCygwinSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedGetPriorityMin")
private external fun wasiLibcUnixCygwinSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixCygwinSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedRrGetInterval")
private external fun wasiLibcUnixCygwinSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    wasiLibcUnixCygwinSchedRrGetInterval(pid, t.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedGetcpu")
private external fun wasiLibcUnixCygwinSchedGetcpu(): Int

public actual fun schedGetcpu(): CInt =
    wasiLibcUnixCygwinSchedGetcpu().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedGetaffinity")
private external fun wasiLibcUnixCygwinSchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    wasiLibcUnixCygwinSchedGetaffinity(pid, cpusetsize.toLong(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSchedSetaffinity")
private external fun wasiLibcUnixCygwinSchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixCygwinSchedSetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadAttrGetguardsize")
private external fun wasiLibcUnixCygwinPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadAttrGetschedparam")
private external fun wasiLibcUnixCygwinPthreadAttrGetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadAttrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadAttrSetschedparam")
private external fun wasiLibcUnixCygwinPthreadAttrSetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixCygwinPthreadAttrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadAttrGetstack")
private external fun wasiLibcUnixCygwinPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadCancel")
private external fun wasiLibcUnixCygwinPthreadCancel(p0: Int): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcUnixCygwinPthreadCancel(thread.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadCondattrGetclock")
private external fun wasiLibcUnixCygwinPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadCondattrGetpshared")
private external fun wasiLibcUnixCygwinPthreadCondattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadCondattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadCondattrSetclock")
private external fun wasiLibcUnixCygwinPthreadCondattrSetclock(p0: Int, p1: Long): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixCygwinPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadCondattrSetpshared")
private external fun wasiLibcUnixCygwinPthreadCondattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixCygwinPthreadCondattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierattrInit")
private external fun wasiLibcUnixCygwinPthreadBarrierattrInit(p0: Int): Int

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadBarrierattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierattrSetpshared")
private external fun wasiLibcUnixCygwinPthreadBarrierattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasiLibcUnixCygwinPthreadBarrierattrSetpshared(attr.rawAddress.toInt(), shared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierattrGetpshared")
private external fun wasiLibcUnixCygwinPthreadBarrierattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadBarrierattrGetpshared(attr.rawAddress.toInt(), shared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierattrDestroy")
private external fun wasiLibcUnixCygwinPthreadBarrierattrDestroy(p0: Int): Int

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadBarrierattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierInit")
private external fun wasiLibcUnixCygwinPthreadBarrierInit(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasiLibcUnixCygwinPthreadBarrierInit(barrier.rawAddress.toInt(), attr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierDestroy")
private external fun wasiLibcUnixCygwinPthreadBarrierDestroy(p0: Int): Int

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadBarrierDestroy(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadBarrierWait")
private external fun wasiLibcUnixCygwinPthreadBarrierWait(p0: Int): Int

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadBarrierWait(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadCreate")
private external fun wasiLibcUnixCygwinPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadGetcpuclockid")
private external fun wasiLibcUnixCygwinPthreadGetcpuclockid(p0: Int, p1: Int): Int

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadGetcpuclockid(thread.rawAddress.toInt(), clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadGetschedparam")
private external fun wasiLibcUnixCygwinPthreadGetschedparam(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadGetschedparam(native.rawAddress.toInt(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadMutexTimedlock")
private external fun wasiLibcUnixCygwinPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixCygwinPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadMutexattrGetprotocol")
private external fun wasiLibcUnixCygwinPthreadMutexattrGetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadMutexattrGetprotocol(attr.rawAddress.toInt(), protocol.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadMutexattrGetpshared")
private external fun wasiLibcUnixCygwinPthreadMutexattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadMutexattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadMutexattrSetprotocol")
private external fun wasiLibcUnixCygwinPthreadMutexattrSetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    wasiLibcUnixCygwinPthreadMutexattrSetprotocol(attr.rawAddress.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadMutexattrSetpshared")
private external fun wasiLibcUnixCygwinPthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixCygwinPthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSpinDestroy")
private external fun wasiLibcUnixCygwinPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSpinInit")
private external fun wasiLibcUnixCygwinPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixCygwinPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSpinLock")
private external fun wasiLibcUnixCygwinPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSpinTrylock")
private external fun wasiLibcUnixCygwinPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSpinUnlock")
private external fun wasiLibcUnixCygwinPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadRwlockattrGetpshared")
private external fun wasiLibcUnixCygwinPthreadRwlockattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadRwlockattrGetpshared(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadRwlockattrSetpshared")
private external fun wasiLibcUnixCygwinPthreadRwlockattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixCygwinPthreadRwlockattrSetpshared(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSetschedparam")
private external fun wasiLibcUnixCygwinPthreadSetschedparam(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixCygwinPthreadSetschedparam(native.rawAddress.toInt(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSetschedprio")
private external fun wasiLibcUnixCygwinPthreadSetschedprio(p0: Int, p1: Int): Int

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasiLibcUnixCygwinPthreadSetschedprio(native.rawAddress.toInt(), priority.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadGetaffinityNp")
private external fun wasiLibcUnixCygwinPthreadGetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadGetaffinityNp(thread.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadGetattrNp")
private external fun wasiLibcUnixCygwinPthreadGetattrNp(p0: Int, p1: Int): Int

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixCygwinPthreadGetattrNp(native.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadGetnameNp")
private external fun wasiLibcUnixCygwinPthreadGetnameNp(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixCygwinPthreadGetnameNp(thread.rawAddress.toInt(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSetaffinityNp")
private external fun wasiLibcUnixCygwinPthreadSetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixCygwinPthreadSetaffinityNp(thread.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSetnameNp")
private external fun wasiLibcUnixCygwinPthreadSetnameNp(p0: Int, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasiLibcUnixCygwinPthreadSetnameNp(thread.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPthreadSigqueue")
private external fun wasiLibcUnixCygwinPthreadSigqueue(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasiLibcUnixCygwinPthreadSigqueue(thread.rawAddress.toInt(), sig.toInt(), valueAddr.toInt()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinIoctl")
private external fun wasiLibcUnixCygwinIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixCygwinIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetrandom")
private external fun wasiLibcUnixCygwinGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixCygwinGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinMount")
private external fun wasiLibcUnixCygwinMount(p0: Int, p1: Int, p2: Int): Int

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixCygwinMount(src.rawAddress.toInt(), target.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinUmount")
private external fun wasiLibcUnixCygwinUmount(p0: Int): Int

public actual fun umount(target: ConstPtr): CInt =
    wasiLibcUnixCygwinUmount(target.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinCygwinUmount")
private external fun wasiLibcUnixCygwinCygwinUmount(p0: Int, p1: Int): Int

public actual fun cygwinUmount(target: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixCygwinCygwinUmount(target.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinDirfd")
private external fun wasiLibcUnixCygwinDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixCygwinDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSeekdir")
private external fun wasiLibcUnixCygwinSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixCygwinSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinTelldir")
private external fun wasiLibcUnixCygwinTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixCygwinTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinUname")
private external fun wasiLibcUnixCygwinUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixCygwinUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawn")
private external fun wasiLibcUnixCygwinPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnp")
private external fun wasiLibcUnixCygwinPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrInit")
private external fun wasiLibcUnixCygwinPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrDestroy")
private external fun wasiLibcUnixCygwinPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixCygwinPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixCygwinPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixCygwinPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixCygwinPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrGetflags")
private external fun wasiLibcUnixCygwinPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrSetflags")
private external fun wasiLibcUnixCygwinPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixCygwinPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixCygwinPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixCygwinPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixCygwinPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixCygwinPosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixCygwinPosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixCygwinPosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrGetschedparam")
private external fun wasiLibcUnixCygwinPosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnattrSetschedparam")
private external fun wasiLibcUnixCygwinPosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsInit")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAddchdir")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAddchdir(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdir(actions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAddchdir(actions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAddfchdir")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAddfchdir(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdir(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAddfchdir(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAddchdirNp")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAddchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixSpawnFileActionsAddfchdirNp")
private external fun wasiLibcUnixCygwinPosixSpawnFileActionsAddfchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixCygwinPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinForkpty")
private external fun wasiLibcUnixCygwinForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasiLibcUnixCygwinForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinOpenpty")
private external fun wasiLibcUnixCygwinOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasiLibcUnixCygwinOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetgrgid")
private external fun wasiLibcUnixCygwinGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixCygwinGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetgrgidR")
private external fun wasiLibcUnixCygwinGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixCygwinGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetgrouplist")
private external fun wasiLibcUnixCygwinGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixCygwinGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetgrnam")
private external fun wasiLibcUnixCygwinGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetgrnamR")
private external fun wasiLibcUnixCygwinGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixCygwinGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinInitgroups")
private external fun wasiLibcUnixCygwinInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasiLibcUnixCygwinInitgroups(user.rawAddress.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinStatfs")
private external fun wasiLibcUnixCygwinStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixCygwinStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFstatfs")
private external fun wasiLibcUnixCygwinFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixCygwinFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixFadvise")
private external fun wasiLibcUnixCygwinPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcUnixCygwinPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPosixFallocate")
private external fun wasiLibcUnixCygwinPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixCygwinPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinFallocate")
private external fun wasiLibcUnixCygwinFallocate(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixCygwinFallocate(fd.toInt(), mode.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinEndutxent")
private external fun wasiLibcUnixCygwinEndutxent()

public actual fun endutxent() {
    wasiLibcUnixCygwinEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetutxent")
private external fun wasiLibcUnixCygwinGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixCygwinGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetutxid")
private external fun wasiLibcUnixCygwinGetutxid(p0: Int): Int

public actual fun getutxid(id: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinGetutxid(id.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinGetutxline")
private external fun wasiLibcUnixCygwinGetutxline(p0: Int): Int

public actual fun getutxline(line: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinGetutxline(line.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinPututxline")
private external fun wasiLibcUnixCygwinPututxline(p0: Int): Int

public actual fun pututxline(utmpx: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixCygwinPututxline(utmpx.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinSetutxent")
private external fun wasiLibcUnixCygwinSetutxent()

public actual fun setutxent() {
    wasiLibcUnixCygwinSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinUtmpxname")
private external fun wasiLibcUnixCygwinUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixCygwinUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixCygwinUpdwtmpx")
private external fun wasiLibcUnixCygwinUpdwtmpx(p0: Int, p1: Int)

public actual fun updwtmpx(file: ConstPtr, utmpx: ConstPtr) {
    wasiLibcUnixCygwinUpdwtmpx(file.rawAddress.toInt(), utmpx.rawAddress.toInt())
}
