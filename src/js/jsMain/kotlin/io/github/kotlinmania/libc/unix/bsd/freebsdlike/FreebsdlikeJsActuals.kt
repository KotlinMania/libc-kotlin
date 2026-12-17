@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike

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

private val unixBsdFreebsdlikeNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeAccept4(s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeChflags(path.rawAddress.toString(), flags.toLong().toString()) as Int).toCInt()

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUlong, atflag: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeChflagsat(fd.toInt(), path.rawAddress.toString(), flags.toLong().toString(), atflag.toInt()) as Int).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeClockGetres(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeClockSettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeClockGetcpuclockid(pid, clkId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadGetcpuclockid(thread.toLong().toString(), clkId.rawAddress.toString()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun endutxent() {
    unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeEndutxent()
}

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeFchflags(fd.toInt(), flags.toLong().toString()) as Int).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetdomainname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetgrentR(grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetpwentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetgrouplist(name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetresgid(rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()) as Int).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetresuid(ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeInitgroups(name.rawAddress.toString(), basegid.toInt()) as Int).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKevent(kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeLchflags(path.rawAddress.toString(), flags.toLong().toString()) as Int).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toInt()) as Int).toCInt()

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeNlLanginfoL(item.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixFallocate(fd.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixFadvise(fd.toInt(), offset.toString(), len.toString(), advise.toInt()) as Int).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePpoll(fds.rawAddress.toString(), nfds.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun pthreadAttrGetNp(tid: PthreadT, attr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadAttrGetNp(tid.toLong().toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadCondattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadCondattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadMainNp(): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadMainNp() as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadMutexattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(attr.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(attr.rawAddress.toString(), value.toInt()) as Int).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(attr.rawAddress.toString(), shared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(attr.rawAddress.toString(), shared.toInt()) as Int).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierInit(barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierDestroy(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadBarrierWait(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadGetNameNp(tid.toLong().toString(), name.rawAddress.toString(), len.toLong().toString())
}

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadSetNameNp(tid.toLong().toString(), name.rawAddress.toString())
}

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadGetnameNp(thread.toLong().toString(), buffer.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadSetnameNp(thread.toLong().toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadSetschedparam(native.toLong().toString(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePthreadGetschedparam(native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePtrace(request.toInt(), pid, addr.rawAddress.toString(), data.toInt()) as Int).toCInt()

public actual fun utrace(addr: ConstPtr, len: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeUtrace(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeQuerylocale(mask.toInt(), loc.rawAddress.toString()) as String).toLong())

public actual fun rtprio(function: CInt, pid: PidT, rtp: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeRtprio(function.toInt(), pid, rtp.rawAddress.toString()) as Int).toCInt()

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSchedRrGetInterval(pid, t.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSchedGetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSchedSetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSchedGetscheduler(pid) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, nbytes: SizeT, hdtr: MutPtr, sbytes: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSendfile(fd.toInt(), s.toInt(), offset.toString(), nbytes.toLong().toString(), hdtr.rawAddress.toString(), sbytes.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSetdomainname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSethostname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()) as Int).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()) as Int).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun setutxent() {
    unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSetutxent()
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSysctl(name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSysctlbyname(name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSysctlnametomib(name.rawAddress.toString(), mibp.rawAddress.toString(), sizep.rawAddress.toString()) as Int).toCInt()

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeNtpAdjtime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeNtpGettime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeIconvOpen(tocode.rawAddress.toString(), fromcode.rawAddress.toString()) as String).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeIconv(cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()) as String).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeIconvClose(cd.rawAddress.toString()) as Int).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeExplicitBzero(s.rawAddress.toString(), len.toLong().toString())
}

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMemsetS(s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()) as Int).toCInt()

public actual fun gethostid(): CLong =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGethostid() as String).toLong().toCLong()

public actual fun sethostid(hostid: CLong) {
    unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeSethostid(hostid.toLong().toString())
}

public actual fun eui64Aton(a: ConstPtr, e: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeEui64Aton(a.rawAddress.toString(), e.rawAddress.toString()) as Int).toCInt()

public actual fun eui64Ntoa(id: ConstPtr, a: MutPtr, len: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeEui64Ntoa(id.rawAddress.toString(), a.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun eui64Ntohost(hostname: MutPtr, len: SizeT, id: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeEui64Ntohost(hostname.rawAddress.toString(), len.toLong().toString(), id.rawAddress.toString()) as Int).toCInt()

public actual fun eui64Hostton(hostname: ConstPtr, id: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeEui64Hostton(hostname.rawAddress.toString(), id.rawAddress.toString()) as Int).toCInt()

public actual fun eaccess(path: ConstPtr, mode: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeEaccess(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun kenv(action: CInt, name: ConstPtr, value: MutPtr, len: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKenv(action.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun reboot(howto: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeReboot(howto.toInt()) as Int).toCInt()

public actual fun exect(path: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeExect(path.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeExecvP(file.rawAddress.toString(), searchPath.rawAddress.toString(), argv.rawAddress.toString()) as Int).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMkostemp(template.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMkostemps(template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags) as Int).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd.toInt(), newfd.toInt()) as Int).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqClose(mqd.rawAddress.toString()) as Int).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqGetattr(mqd.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqNotify(mqd.rawAddress.toString(), notification.rawAddress.toString()) as Int).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqReceive(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqSend(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqSetattr(mqd.rawAddress.toString(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()) as Int).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqTimedreceive(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqTimedsend(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeMqUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun loginTty(fd: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeLoginTty(fd.toInt()) as Int).toCInt()

public actual fun fparseln(stream: MutPtr, len: MutPtr, lineno: MutPtr, delim: ConstPtr, flags: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeFparseln(stream.rawAddress.toString(), len.rawAddress.toString(), lineno.rawAddress.toString(), delim.rawAddress.toString(), flags.toInt()) as String).toLong())

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeBacktrace(addrlist.rawAddress.toString(), len.toLong().toString()) as String).toULong().toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeBacktraceSymbols(addrlist.rawAddress.toString(), len.toLong().toString()) as String).toLong())

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeBacktraceSymbolsFd(addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt()) as Int).toCInt()

public actual fun kvmOpen(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errstr: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmOpen(execfile.rawAddress.toString(), corefile.rawAddress.toString(), swapfile.rawAddress.toString(), flags.toInt(), errstr.rawAddress.toString()) as String).toLong())

public actual fun kvmClose(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmClose(kd.rawAddress.toString()) as Int).toCInt()

public actual fun kvmGetprocs(kd: MutPtr, op: CInt, arg: CInt, cnt: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmGetprocs(kd.rawAddress.toString(), op.toInt(), arg.toInt(), cnt.rawAddress.toString()) as String).toLong())

public actual fun kvmGetloadavg(kd: MutPtr, loadavg: MutPtr, nelem: CInt): CInt =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmGetloadavg(kd.rawAddress.toString(), loadavg.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun kvmOpenfiles(execfile: ConstPtr, corefile: ConstPtr, swapfile: ConstPtr, flags: CInt, errbuf: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmOpenfiles(execfile.rawAddress.toString(), corefile.rawAddress.toString(), swapfile.rawAddress.toString(), flags.toInt(), errbuf.rawAddress.toString()) as String).toLong())

public actual fun kvmRead(kd: MutPtr, addr: CUlong, buf: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmRead(kd.rawAddress.toString(), addr.toLong().toString(), buf.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun kvmWrite(kd: MutPtr, addr: CUlong, buf: ConstPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeNapiAddon.libcUnixBsdFreebsdlikeKvmWrite(kd.rawAddress.toString(), addr.toLong().toString(), buf.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()
