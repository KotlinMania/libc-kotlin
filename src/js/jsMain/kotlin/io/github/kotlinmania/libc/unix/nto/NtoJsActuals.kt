@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset

private val unixNtoNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual var SYSPAGE_PTR: MutPtr
    get() = MutPtr((unixNtoNapiAddon.libcUnixNtoGetSYSPAGEPTR() as String).toLong())
    set(value) {
        unixNtoNapiAddon.libcUnixNtoSetSYSPAGEPTR(value.rawAddress.toString())
    }

internal actual val atexitExternDSO_HANDLE: MutPtr
    get() = MutPtr((unixNtoNapiAddon.libcUnixNtoGetAtexitExternDSOHANDLE() as String).toLong())

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    (unixNtoNapiAddon.libcUnixNtoSendmmsg(sockfd, msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int)

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoRecvmmsg(sockfd, msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int)

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSemDestroy(sem.rawAddress.toString()) as Int)

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixNtoNapiAddon.libcUnixNtoSemInit(sem.rawAddress.toString(), pshared, value.toInt()) as Int)

public actual fun fdatasync(fd: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoFdatasync(fd) as Int)

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetpriority(which, who) as Int)

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoSetpriority(which, who, prio) as Int)

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoMkfifoat(dirfd, pathname.rawAddress.toString(), mode.toInt()) as Int)

public actual fun mknodat(fd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixNtoNapiAddon.libcUnixNtoMknodat(fd, pathname.rawAddress.toString(), mode.toInt(), dev.toInt()) as Int)

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoClockGetres(clkId, tp.rawAddress.toString()) as Int)

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoClockGettime(clkId, tp.rawAddress.toString()) as Int)

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoClockSettime(clkId, tp.rawAddress.toString()) as Int)

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoClockGetcpuclockid(pid, clkId.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int)

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSetgroups(ngroups, ptr.rawAddress.toString()) as Int)

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixFadvise(fd, offset.toString(), len.toString(), advise) as Int)

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoFutimens(fd, times.rawAddress.toString()) as Int)

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoNlLanginfo(item) as String).toLong())

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoUtimensat(dirfd, path.rawAddress.toString(), times.rawAddress.toString(), flag) as Int)

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int)

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadCondattrSetclock(attr.rawAddress.toString(), clockId) as Int)

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadCondattrSetpshared(attr.rawAddress.toString(), pshared) as Int)

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared) as Int)

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadRwlockattrGetpshared(attr.rawAddress.toString(), value.rawAddress.toString()) as Int)

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadRwlockattrSetpshared(attr.rawAddress.toString(), value) as Int)

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoPtsnameR(fd, buf.rawAddress.toString(), buflen.toLong().toString()) as String).toLong())

public actual fun clearenv(): CInt =
    (unixNtoNapiAddon.libcUnixNtoClearenv() as Int)

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoWaitid(idtype.toInt(), id, infop.rawAddress.toString(), options) as Int)

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    (unixNtoNapiAddon.libcUnixNtoWait4(pid, status.rawAddress.toString(), options, rusage.rawAddress.toString()) as Int)

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetifaddrs(ifap.rawAddress.toString()) as Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    unixNtoNapiAddon.libcUnixNtoFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixNtoNapiAddon.libcUnixNtoBind(socket, address.rawAddress.toString(), addressLen.toInt()) as Int)

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoWritev(fd, iov.rawAddress.toString(), iovcnt) as String).toLong()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoReadv(fd, iov.rawAddress.toString(), iovcnt) as String).toLong()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoSendmsg(fd, msg.rawAddress.toString(), flags) as String).toLong()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoRecvmsg(fd, msg.rawAddress.toString(), flags) as String).toLong()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixNtoNapiAddon.libcUnixNtoForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun loginTty(fd: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoLoginTty(fd) as Int)

public actual fun uname(buf: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoUname(buf.rawAddress.toString()) as Int)

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetpeereid(socket, euid.rawAddress.toString(), egid.rawAddress.toString()) as Int)

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoStrerrorR(errnum, buf.rawAddress.toString(), buflen.toLong().toString()) as Int)

public actual fun abs(i: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoAbs(i) as Int)

public actual fun labs(i: CLong): CLong =
    (unixNtoNapiAddon.libcUnixNtoLabs(i.toString()) as String).toLong()

public actual fun rand(): CInt =
    (unixNtoNapiAddon.libcUnixNtoRand() as Int)

public actual fun srand(seed: CUint) {
    unixNtoNapiAddon.libcUnixNtoSrand(seed.toInt())
}

public actual fun setpwent() {
    unixNtoNapiAddon.libcUnixNtoSetpwent()
}

public actual fun endpwent() {
    unixNtoNapiAddon.libcUnixNtoEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoGetpwent() as String).toLong())

public actual fun setgrent() {
    unixNtoNapiAddon.libcUnixNtoSetgrent()
}

public actual fun endgrent() {
    unixNtoNapiAddon.libcUnixNtoEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoGetgrent() as String).toLong())

public actual fun setspent() {
    unixNtoNapiAddon.libcUnixNtoSetspent()
}

public actual fun endspent() {
    unixNtoNapiAddon.libcUnixNtoEndspent()
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoShmOpen(name.rawAddress.toString(), oflag, mode.toInt()) as Int)

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    (unixNtoNapiAddon.libcUnixNtoFtok(pathname.rawAddress.toString(), projId) as Int).toUInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot) as Int)

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixFallocate(fd, offset.toString(), len.toString()) as Int)

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoMkostemp(template.rawAddress.toString(), flags) as Int)

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoMkostemps(template.rawAddress.toString(), suffixlen, flags) as Int)

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int)

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSetschedprio(native, priority) as Int)

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixNtoNapiAddon.libcUnixNtoIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGlob(pattern.rawAddress.toString(), flags, (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int)

public actual fun globfree(pglob: MutPtr) {
    unixNtoNapiAddon.libcUnixNtoGlobfree(pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice) as Int)

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoShmUnlink(name.rawAddress.toString()) as Int)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixNtoNapiAddon.libcUnixNtoSeekdir(dirp.rawAddress.toString(), loc.toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixNtoNapiAddon.libcUnixNtoTelldir(dirp.rawAddress.toString()) as String).toLong()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoMsync(addr.rawAddress.toString(), len.toLong().toString(), flags) as Int)

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoRecvfrom(socket, buf.rawAddress.toString(), len.toLong().toString(), flags, addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoMkstemps(template.rawAddress.toString(), suffixlen) as Int)

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoSetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun sync() {
    unixNtoNapiAddon.libcUnixNtoSync()
}

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadGetschedparam(native, policy.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun umount(target: ConstPtr, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoUmount(target.rawAddress.toString(), flags) as Int)

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedGetPriorityMax(policy) as Int)

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int)

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedRrGetInterval(pid, tp.rawAddress.toString()) as Int)

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int)

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int)

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedSetparam(pid, param.rawAddress.toString()) as Int)

public actual fun mount(specialDevice: ConstPtr, mountDirectory: ConstPtr, flags: CInt, mountType: ConstPtr, mountData: ConstPtr, mountDatalen: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoMount(specialDevice.rawAddress.toString(), mountDirectory.rawAddress.toString(), flags, mountType.rawAddress.toString(), mountData.rawAddress.toString(), mountDatalen) as Int)

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedGetparam(pid, param.rawAddress.toString()) as Int)

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadMutexConsistent(mutex.rawAddress.toString()) as Int)

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int)

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSpinInit(lock.rawAddress.toString(), pshared) as Int)

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSpinDestroy(lock.rawAddress.toString()) as Int)

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSpinLock(lock.rawAddress.toString()) as Int)

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSpinTrylock(lock.rawAddress.toString()) as Int)

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSpinUnlock(lock.rawAddress.toString()) as Int)

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierattrInit(attr.rawAddress.toString()) as Int)

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int)

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierattrSetpshared(attr.rawAddress.toString(), pshared) as Int)

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierInit(barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()) as Int)

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierDestroy(barrier.rawAddress.toString()) as Int)

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadBarrierWait(barrier.rawAddress.toString()) as Int)

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedGetscheduler(pid) as Int)

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoClockNanosleep(clkId, flags, rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int)

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int)

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedGetPriorityMin(policy) as Int)

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadCondattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int)

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSetschedparam(native, policy, param.rawAddress.toString()) as Int)

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSchedSetscheduler(pid, policy, param.rawAddress.toString()) as Int)

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSigsuspend(mask.rawAddress.toString()) as Int)

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun semClose(sem: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSemClose(sem.rawAddress.toString()) as Int)

public actual fun getdtablesize(): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetdtablesize() as Int)

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    (unixNtoNapiAddon.libcUnixNtoInitgroups(user.rawAddress.toString(), group.toInt()) as Int)

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSigmask(how, set.rawAddress.toString(), oldset.rawAddress.toString()) as Int)

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoSemOpen(name.rawAddress.toString(), oflag, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadCancel(thread) as Int)

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadKill(thread, sig) as Int)

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSemUnlink(name.rawAddress.toString()) as Int)

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoDaemon(nochdir, noclose) as Int)

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int)

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int)

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int)

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetgrouplist(user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadMutexattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadMutexattrGetrobust(attr.rawAddress.toString(), robustness.rawAddress.toString()) as Int)

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadMutexattrSetrobust(attr.rawAddress.toString(), robustness) as Int)

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int)

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetitimer(which, currValue.rawAddress.toString()) as Int)

public actual fun setitimer(which: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSetitimer(which, value.rawAddress.toString(), ovalue.rawAddress.toString()) as Int)

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int)

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrInit(attr.rawAddress.toString()) as Int)

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrDestroy(attr.rawAddress.toString()) as Int)

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int)

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int)

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags) as Int)

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), flags) as Int)

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int)

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd, path.rawAddress.toString(), oflag, mode.toInt()) as Int)

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd) as Int)

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd, newfd) as Int)

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoFaccessat(dirfd, pathname.rawAddress.toString(), mode, flags) as Int)

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoInotifyRmWatch(fd, wd) as Int)

public actual fun inotifyInit(): CInt =
    (unixNtoNapiAddon.libcUnixNtoInotifyInit() as Int)

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoInotifyAddWatch(fd, path.rawAddress.toString(), mask.toInt()) as Int)

public actual fun gettid(): PidT =
    (unixNtoNapiAddon.libcUnixNtoGettid() as Int)

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadGetcpuclockid(thread, clkId.rawAddress.toString()) as Int)

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags) as Int)

public actual fun mallopt(param: CInt, value: Long): CInt =
    (unixNtoNapiAddon.libcUnixNtoMallopt(param, value.toString()) as Int)

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int)

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoCtermid(s.rawAddress.toString()) as String).toLong())

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (unixNtoNapiAddon.libcUnixNtoIoctl(fd, request, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixNtoNapiAddon.libcUnixNtoMallinfo(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, bufsize: CInt, result: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetpwentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), bufsize, result.rawAddress.toString()) as Int)

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadGetnameNp(thread, name.rawAddress.toString(), len) as Int)

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoPthreadSetnameNp(thread, name.rawAddress.toString()) as Int)

public actual fun sysctl(arg0: ConstPtr, arg1: CUint, arg2: MutPtr, arg3: MutPtr, arg4: ConstPtr, arg5: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoSysctl(arg0.rawAddress.toString(), arg1.toInt(), arg2.rawAddress.toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString(), arg5.toLong().toString()) as Int)

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoGetrlimit(resource, rlim.rawAddress.toString()) as Int)

public actual fun setrlimit(resource: CInt, rlp: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoSetrlimit(resource, rlp.rawAddress.toString()) as Int)

public actual fun lioListio(mode: CInt, list: ConstPtr, nent: CInt, sig: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoLioListio(mode, list.rawAddress.toString(), nent, sig.rawAddress.toString()) as Int)

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int)

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    (unixNtoNapiAddon.libcUnixNtoMemsetS(s.rawAddress.toString(), smax.toLong().toString(), c, n.toLong().toString()) as Int)

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoRegcomp(preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags) as Int)

public actual fun regexec(preg: ConstPtr, str: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixNtoNapiAddon.libcUnixNtoRegexec(preg.rawAddress.toString(), str.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags) as Int)

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixNtoNapiAddon.libcUnixNtoRegerror(errcode, preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong()

public actual fun regfree(preg: MutPtr) {
    unixNtoNapiAddon.libcUnixNtoRegfree(preg.rawAddress.toString())
}

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoDirfd(dirp.rawAddress.toString()) as Int)

public actual fun dircntl(dir: MutPtr, cmd: CInt, vararg variadicArgs: Long): CInt =
    (unixNtoNapiAddon.libcUnixNtoDircntl(dir.rawAddress.toString(), cmd, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAioCancel(fd, aiocbp.rawAddress.toString()) as Int)

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAioError(aiocbp.rawAddress.toString()) as Int)

public actual fun aioFsync(operation: CInt, aiocbp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAioFsync(operation, aiocbp.rawAddress.toString()) as Int)

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAioRead(aiocbp.rawAddress.toString()) as Int)

public actual fun aioReturn(aiocpb: MutPtr): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoAioReturn(aiocpb.rawAddress.toString()) as String).toLong()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAioSuspend(list.rawAddress.toString(), nent, timeout.rawAddress.toString()) as Int)

public actual fun aioWrite(aiocpb: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAioWrite(aiocpb.rawAddress.toString()) as Int)

public actual fun mqClose(mqdes: MqdT): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqClose(mqdes) as Int)

public actual fun mqGetattr(mqdes: MqdT, mqstat: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqGetattr(mqdes, mqstat.rawAddress.toString()) as Int)

public actual fun mqNotify(mqdes: MqdT, notification: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqNotify(mqdes, notification.rawAddress.toString()) as Int)

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    (unixNtoNapiAddon.libcUnixNtoMqOpen(name.rawAddress.toString(), oflag, variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int)

public actual fun mqReceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoMqReceive(mqdes, msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong()

public actual fun mqSend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqSend(mqdes, msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int)

public actual fun mqSetattr(mqdes: MqdT, mqstat: ConstPtr, omqstat: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqSetattr(mqdes, mqstat.rawAddress.toString(), omqstat.rawAddress.toString()) as Int)

public actual fun mqTimedreceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (unixNtoNapiAddon.libcUnixNtoMqTimedreceive(mqdes, msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong()

public actual fun mqTimedsend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqTimedsend(mqdes, msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int)

public actual fun mqUnlink(name: ConstPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoMqUnlink(name.rawAddress.toString()) as Int)

public actual fun getErrnoPtr(): MutPtr =
    MutPtr((unixNtoNapiAddon.libcUnixNtoGetErrnoPtr() as String).toLong())

public actual fun myThreadExit(valuePtr: MutPtr) {
    unixNtoNapiAddon.libcUnixNtoMyThreadExit(valuePtr.rawAddress.toString())
}

internal actual fun atexitExternCxaAtexit(cb1: CFnPtr, arg: MutPtr, dso: MutPtr): CInt =
    (unixNtoNapiAddon.libcUnixNtoAtexitExternCxaAtexit(cb1.rawAddress.toString(), arg.rawAddress.toString(), dso.rawAddress.toString()) as Int)
