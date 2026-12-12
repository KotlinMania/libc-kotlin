@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.cygwin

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
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset

private val unixCygwinNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int)

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int)

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSigmask(how, set.rawAddress.toString(), oldset.rawAddress.toString()) as Int)

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSigsuspend(mask.rawAddress.toString()) as Int)

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int)

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadKill(thread.rawAddress.toString(), sig) as Int)

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    (unixCygwinNapiAddon.libcUnixCygwinStrftime(s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toULong()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinAsctimeR(tm.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinCtimeR(timep.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinStrptime(s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toLong())

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinClockSettime(clkId.toLong().toString(), tp.rawAddress.toString()) as Int)

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinClockGettime(clkId.toLong().toString(), tp.rawAddress.toString()) as Int)

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinClockGetres(clkId.toLong().toString(), tp.rawAddress.toString()) as Int)

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimerCreate(clockid.toLong().toString(), sevp.rawAddress.toString(), timerid.rawAddress.toString()) as Int)

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimerDelete(timerid.toLong().toString()) as Int)

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimerSettime(timerid.toLong().toString(), flags, newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int)

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimerGettime(timerid.toLong().toString(), currValue.rawAddress.toString()) as Int)

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimerGetoverrun(timerid.toLong().toString()) as Int)

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinClockNanosleep(clkId.toLong().toString(), flags, rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int)

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinClockGetcpuclockid(pid, clkId.rawAddress.toString()) as Int)

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFutimes(fd, times.rawAddress.toString()) as Int)

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int)

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int)

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetitimer(which, currValue.rawAddress.toString()) as Int)

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSetitimer(which, newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int)

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int)

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFutimesat(fd, path.rawAddress.toString(), times.rawAddress.toString()) as Int)

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetrlimit(resource, rlim.rawAddress.toString()) as Int)

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSetrlimit(resource, rlim.rawAddress.toString()) as Int)

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetpriority(which, who.toInt()) as Int)

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSetpriority(which, who.toInt(), prio) as Int)

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun getpwent(): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinGetpwent() as String).toLong())

public actual fun setpwent() {
    unixCygwinNapiAddon.libcUnixCygwinSetpwent()
}

public actual fun endpwent() {
    unixCygwinNapiAddon.libcUnixCygwinEndpwent()
}

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixCygwinNapiAddon.libcUnixCygwinIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixCygwinNapiAddon.libcUnixCygwinReadv(fd, iov.rawAddress.toString(), iovcnt) as String).toLong()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixCygwinNapiAddon.libcUnixCygwinWritev(fd, iov.rawAddress.toString(), iovcnt) as String).toLong()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMkfifoat(dirfd, pathname.rawAddress.toString(), mode.toInt()) as Int)

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMknodat(dirfd, pathname.rawAddress.toString(), mode.toInt(), dev.toInt()) as Int)

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinUtimensat(dirfd, path.rawAddress.toString(), times.rawAddress.toString(), flag) as Int)

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFutimens(fd, times.rawAddress.toString()) as Int)

public actual fun dlfork(value: CInt) {
    unixCygwinNapiAddon.libcUnixCygwinDlfork(value)
}

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinAccept4(s, addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags) as Int)

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinBind(socket, address.rawAddress.toString(), addressLen) as Int)

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixCygwinNapiAddon.libcUnixCygwinRecvfrom(socket, buf.rawAddress.toString(), len.toLong().toString(), flags, addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixCygwinNapiAddon.libcUnixCygwinRecvmsg(fd, msg.rawAddress.toString(), flags) as String).toLong()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixCygwinNapiAddon.libcUnixCygwinSendmsg(fd, msg.rawAddress.toString(), flags) as String).toLong()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, sevlen: SocklenT, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetnameinfo(sa.rawAddress.toString(), salen, host.rawAddress.toString(), hostlen, serv.rawAddress.toString(), sevlen, flags) as Int)

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPpoll(fds.rawAddress.toString(), nfds.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int)

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinNewlocale(mask, locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixCygwinNapiAddon.libcUnixCygwinFreelocale(loc.rawAddress.toString())
}

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSemInit(sem.rawAddress.toString(), pshared, value.toInt()) as Int)

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSemDestroy(sem.rawAddress.toString()) as Int)

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinSemOpen(name.rawAddress.toString(), oflag, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun semClose(sem: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSemClose(sem.rawAddress.toString()) as Int)

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSemUnlink(name.rawAddress.toString()) as Int)

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int)

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int)

public actual fun clearenv(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinClearenv() as Int)

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPtsnameR(fd, buf.rawAddress.toString(), buflen.toLong().toString()) as Int)

public actual fun getpt(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetpt() as Int)

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetloadavg(loadavg.rawAddress.toString(), nelem) as Int)

public actual fun abs(i: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinAbs(i) as Int)

public actual fun arc4random(): kotlin.UInt =
    (unixCygwinNapiAddon.libcUnixCygwinArc4random() as Int).toUInt()

public actual fun arc4randomUniform(l: kotlin.UInt): kotlin.UInt =
    (unixCygwinNapiAddon.libcUnixCygwinArc4randomUniform(l.toInt()) as Int).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    unixCygwinNapiAddon.libcUnixCygwinArc4randomBuf(buf.rawAddress.toString(), size.toLong().toString())
}

public actual fun labs(i: CLong): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinLabs(i.toString()) as String).toLong()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMkostemp(template.rawAddress.toString(), flags) as Int)

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMkostemps(template.rawAddress.toString(), suffixlen, flags) as Int)

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMkstemps(template.rawAddress.toString(), suffixlen) as Int)

public actual fun rand(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinRand() as Int)

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinReallocf(ptr.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun srand(seed: CUint) {
    unixCygwinNapiAddon.libcUnixCygwinSrand(seed.toInt())
}

public actual fun drand48(): CDouble =
    (unixCygwinNapiAddon.libcUnixCygwinDrand48() as Double)

public actual fun erand48(xseed: MutPtr): CDouble =
    (unixCygwinNapiAddon.libcUnixCygwinErand48(xseed.rawAddress.toString()) as Double)

public actual fun jrand48(xseed: MutPtr): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinJrand48(xseed.rawAddress.toString()) as String).toLong()

public actual fun lcong48(p: MutPtr) {
    unixCygwinNapiAddon.libcUnixCygwinLcong48(p.rawAddress.toString())
}

public actual fun lrand48(): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinLrand48() as String).toLong()

public actual fun mrand48(): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinMrand48() as String).toLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinNrand48(xseed.rawAddress.toString()) as String).toLong()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinSeed48(xseed.rawAddress.toString()) as String).toLong())

public actual fun srand48(seed: CLong) {
    unixCygwinNapiAddon.libcUnixCygwinSrand48(seed.toString())
}

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    unixCygwinNapiAddon.libcUnixCygwinQsortR(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot) as Int)

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMsync(addr.rawAddress.toString(), len.toLong().toString(), flags) as Int)

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice) as Int)

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice) as Int)

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinShmOpen(name.rawAddress.toString(), oflag, mode.toInt()) as Int)

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinShmUnlink(name.rawAddress.toString()) as Int)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    unixCygwinNapiAddon.libcUnixCygwinExplicitBzero(s.rawAddress.toString(), len.toLong().toString())
}

public actual fun ffs(value: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFfs(value) as Int)

public actual fun ffsl(value: CLong): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFfsl(value.toString()) as Int)

public actual fun ffsll(value: CLonglong): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFfsll(value.toString()) as Int)

public actual fun fls(value: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFls(value) as Int)

public actual fun flsl(value: CLong): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFlsl(value.toString()) as Int)

public actual fun flsll(value: CLonglong): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFlsll(value.toString()) as Int)

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinStrcasecmpL(s1.rawAddress.toString(), s2.rawAddress.toString(), loc.rawAddress.toString()) as Int)

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinStrncasecmpL(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString(), loc.rawAddress.toString()) as Int)

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimingsafeBcmp(a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinTimingsafeMemcmp(a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinMemrchr(cx.rawAddress.toString(), c, n.toLong().toString()) as String).toLong())

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinStrerrorR(errnum, buf.rawAddress.toString(), buflen.toLong().toString()) as Int)

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinStrsep(string.rawAddress.toString(), delim.rawAddress.toString()) as String).toLong())

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinBasename(path.rawAddress.toString()) as String).toLong())

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinDaemon(nochdir, noclose) as Int)

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinDup3(src, dst, flags) as Int)

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinEaccess(pathname.rawAddress.toString(), mode) as Int)

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinEuidaccess(pathname.rawAddress.toString(), mode) as Int)

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFaccessat(dirfd, pathname.rawAddress.toString(), mode, flags) as Int)

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFexecve(fd, argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun fdatasync(fd: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFdatasync(fd) as Int)

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int)

public actual fun gethostid(): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinGethostid() as String).toLong()

public actual fun getpagesize(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetpagesize() as Int)

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetpeereid(socket, euid.rawAddress.toString(), egid.rawAddress.toString()) as Int)

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int)

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPipe2(fds.rawAddress.toString(), flags) as Int)

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinSbrk(increment.toString()) as String).toLong())

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSetgroups(ngroups, ptr.rawAddress.toString()) as Int)

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun vhangup(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinVhangup() as Int)

public actual fun getdtablesize(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetdtablesize() as Int)

public actual fun sync() {
    unixCygwinNapiAddon.libcUnixCygwinSync()
}

public actual fun errno(): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinErrno() as String).toLong())

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedSetparam(pid, param.rawAddress.toString()) as Int)

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedGetparam(pid, param.rawAddress.toString()) as Int)

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedSetscheduler(pid, policy, param.rawAddress.toString()) as Int)

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedGetscheduler(pid) as Int)

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedGetPriorityMax(policy) as Int)

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedGetPriorityMin(policy) as Int)

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedRrGetInterval(pid, t.rawAddress.toString()) as Int)

public actual fun schedGetcpu(): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedGetcpu() as Int)

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedGetaffinity(pid, cpusetsize.toLong().toString(), mask.rawAddress.toString()) as Int)

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinSchedSetaffinity(pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadAttrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadAttrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int)

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadCancel(thread.rawAddress.toString()) as Int)

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int)

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadCondattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int)

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toLong().toString()) as Int)

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadCondattrSetpshared(attr.rawAddress.toString(), pshared) as Int)

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierattrInit(attr.rawAddress.toString()) as Int)

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierattrSetpshared(attr.rawAddress.toString(), shared) as Int)

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierattrGetpshared(attr.rawAddress.toString(), shared.rawAddress.toString()) as Int)

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierInit(barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()) as Int)

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierDestroy(barrier.rawAddress.toString()) as Int)

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadBarrierWait(barrier.rawAddress.toString()) as Int)

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int)

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadGetcpuclockid(thread.rawAddress.toString(), clkId.rawAddress.toString()) as Int)

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadGetschedparam(native.rawAddress.toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadMutexattrGetprotocol(attr.rawAddress.toString(), protocol.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadMutexattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadMutexattrSetprotocol(attr.rawAddress.toString(), protocol) as Int)

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared) as Int)

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSpinDestroy(lock.rawAddress.toString()) as Int)

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSpinInit(lock.rawAddress.toString(), pshared) as Int)

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSpinLock(lock.rawAddress.toString()) as Int)

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSpinTrylock(lock.rawAddress.toString()) as Int)

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSpinUnlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadRwlockattrGetpshared(attr.rawAddress.toString(), value.rawAddress.toString()) as Int)

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadRwlockattrSetpshared(attr.rawAddress.toString(), value) as Int)

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSetschedparam(native.rawAddress.toString(), policy, param.rawAddress.toString()) as Int)

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSetschedprio(native.rawAddress.toString(), priority) as Int)

public actual fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadGetaffinityNp(thread.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int)

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadGetattrNp(native.rawAddress.toString(), attr.rawAddress.toString()) as Int)

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadGetnameNp(thread.rawAddress.toString(), name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSetaffinityNp(thread.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int)

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPthreadSetnameNp(thread.rawAddress.toString(), name.rawAddress.toString()) as Int)

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = (unixCygwinNapiAddon.libcUnixCygwinPthreadSigqueue(thread.rawAddress.toString(), sig, valueAddr.toString()) as Int)
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinIoctl(fd, request, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixCygwinNapiAddon.libcUnixCygwinGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CUint): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinMount(src.rawAddress.toString(), target.rawAddress.toString(), flags.toInt()) as Int)

public actual fun umount(target: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinUmount(target.rawAddress.toString()) as Int)

public actual fun cygwinUmount(target: ConstPtr, flags: CUint): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinCygwinUmount(target.rawAddress.toString(), flags.toInt()) as Int)

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinDirfd(dirp.rawAddress.toString()) as Int)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixCygwinNapiAddon.libcUnixCygwinSeekdir(dirp.rawAddress.toString(), loc.toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixCygwinNapiAddon.libcUnixCygwinTelldir(dirp.rawAddress.toString()) as String).toLong()

public actual fun uname(buf: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinUname(buf.rawAddress.toString()) as Int)

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrInit(attr.rawAddress.toString()) as Int)

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int)

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags) as Int)

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), flags) as Int)

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd, path.rawAddress.toString(), oflag, mode.toInt()) as Int)

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd) as Int)

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd, newfd) as Int)

public actual fun posixSpawnFileActionsAddchdir(actions: MutPtr, path: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAddchdir(actions.rawAddress.toString(), path.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsAddfchdir(actions: MutPtr, fd: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAddfchdir(actions.rawAddress.toString(), fd) as Int)

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toString(), path.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toString(), fd) as Int)

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    (unixCygwinNapiAddon.libcUnixCygwinForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetgrouplist(user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int)

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinInitgroups(user.rawAddress.toString(), group.toInt()) as Int)

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFstatfs(fd, buf.rawAddress.toString()) as Int)

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixFadvise(fd, offset.toString(), len.toString(), advise) as Int)

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinPosixFallocate(fd, offset.toString(), len.toString()) as Int)

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinFallocate(fd, mode, offset.toString(), len.toString()) as Int)

public actual fun endutxent() {
    unixCygwinNapiAddon.libcUnixCygwinEndutxent()
}

public actual fun getutxent(): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinGetutxent() as String).toLong())

public actual fun getutxid(id: ConstPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinGetutxid(id.rawAddress.toString()) as String).toLong())

public actual fun getutxline(line: ConstPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinGetutxline(line.rawAddress.toString()) as String).toLong())

public actual fun pututxline(utmpx: ConstPtr): MutPtr =
    MutPtr((unixCygwinNapiAddon.libcUnixCygwinPututxline(utmpx.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixCygwinNapiAddon.libcUnixCygwinSetutxent()
}

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixCygwinNapiAddon.libcUnixCygwinUtmpxname(file.rawAddress.toString()) as Int)

public actual fun updwtmpx(file: ConstPtr, utmpx: ConstPtr) {
    unixCygwinNapiAddon.libcUnixCygwinUpdwtmpx(file.rawAddress.toString(), utmpx.rawAddress.toString())
}
