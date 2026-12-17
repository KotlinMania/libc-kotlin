@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.redox

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixRedoxNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun errnoLocation(): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxErrnoLocation() as String).toLong())

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetdtablesize() as Int).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetresgid(rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()) as Int).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetresuid(ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()) as Int).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()) as Int).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()) as Int).toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxGetgrent() as String).toLong())

public actual fun setgrent() {
    unixRedoxNapiAddon.libcUnixRedoxSetgrent()
}

public actual fun endgrent() {
    unixRedoxNapiAddon.libcUnixRedoxEndgrent()
}

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetgrouplist(user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun getnameinfo(addr: ConstPtr, addrlen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetnameinfo(addr.rawAddress.toString(), addrlen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadCreate(tid: MutPtr, attr: ConstPtr, start: CFnPtr, arg: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPthreadCreate(tid.rawAddress.toString(), attr.rawAddress.toString(), start.rawAddress.toString(), arg.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxGetpwent() as String).toLong())

public actual fun setpwent() {
    unixRedoxNapiAddon.libcUnixRedoxSetpwent()
}

public actual fun endpwent() {
    unixRedoxNapiAddon.libcUnixRedoxEndpwent()
}

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPthreadCancel(thread.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxPthreadKill(thread.rawAddress.toString(), sig.toInt()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, sig: MutPtr, timeout: ConstPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxSigtimedwait(set.rawAddress.toString(), sig.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun getsubopt(optionp: MutPtr, tokens: ConstPtr, valuep: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetsubopt(optionp.rawAddress.toString(), tokens.rawAddress.toString(), valuep.rawAddress.toString()) as Int).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxMkostemp(template.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxMkostemps(template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxRenameat2(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun explicitBzero(p: MutPtr, len: SizeT) {
    unixRedoxNapiAddon.libcUnixRedoxExplicitBzero(p.rawAddress.toString(), len.toLong().toString())
}

public actual fun strlcat(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    (unixRedoxNapiAddon.libcUnixRedoxStrlcat(dst.rawAddress.toString(), src.rawAddress.toString(), siz.toLong().toString()) as String).toULong().toUsize()

public actual fun strlcpy(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    (unixRedoxNapiAddon.libcUnixRedoxStrlcpy(dst.rawAddress.toString(), src.rawAddress.toString(), siz.toLong().toString()) as String).toULong().toUsize()

public actual fun epollCreate(size: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxEpollCreate(size.toInt()) as Int).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxEpollCreate1(flags.toInt()) as Int).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxEpollWait(epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt()) as Int).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toString()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxIoctl(fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun cmsgData(cmsg: ConstPtr): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxCmsgData(cmsg.rawAddress.toString()) as String).toLong())

public actual fun cmsgFirsthdr(mhdr: ConstPtr): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxCmsgFirsthdr(mhdr.rawAddress.toString()) as String).toLong())

public actual fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr =
    MutPtr((unixRedoxNapiAddon.libcUnixRedoxCmsgNxthdr(mhdr.rawAddress.toString(), cmsg.rawAddress.toString()) as String).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun recvmsg(socket: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxRecvmsg(socket.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(socket: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxSendmsg(socket.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixRedoxNapiAddon.libcUnixRedoxWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun uname(utsname: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxUname(utsname.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    (unixRedoxNapiAddon.libcUnixRedoxStrftime(s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toULong().toUsize()

public actual fun loginTty(fd: CInt): CInt =
    (unixRedoxNapiAddon.libcUnixRedoxLoginTty(fd.toInt()) as Int).toCInt()
