@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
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
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixHaikuNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetpriority(which.toInt(), who) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSetpriority(which.toInt(), who, priority.toInt()) as Int).toCInt()

public actual fun endusershell() {
    unixHaikuNapiAddon.libcUnixHaikuEndusershell()
}

public actual fun getpass(prompt: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetpass(prompt.rawAddress.toString()) as String).toLong())

public actual fun getusershell(): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetusershell() as String).toLong())

public actual fun issetugid(): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuIssetugid() as Int).toCInt()

public actual fun setusershell() {
    unixHaikuNapiAddon.libcUnixHaikuSetusershell()
}

public actual fun utimensat(fd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuUtimensat(fd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun errnop(): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuErrnop() as String).toLong())

public actual fun abs(i: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixHaikuNapiAddon.libcUnixHaikuLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixHaikuNapiAddon.libcUnixHaikuSrand(seed.toInt())
}

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetifaddrs(ifap.rawAddress.toString()) as Int).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    unixHaikuNapiAddon.libcUnixHaikuFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun ppoll(fds: MutPtr, numfds: NfdsT, timeout: ConstPtr, sigMask: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPpoll(fds.rawAddress.toString(), numfds.toLong().toString(), timeout.rawAddress.toString(), sigMask.rawAddress.toString()) as Int).toCInt()

public actual fun getspent(): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetspent() as String).toLong())

public actual fun getspentR(pwd: MutPtr, buf: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetspentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun setspent() {
    unixHaikuNapiAddon.libcUnixHaikuSetspent()
}

public actual fun endspent() {
    unixHaikuNapiAddon.libcUnixHaikuEndspent()
}

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetspnam(name.rawAddress.toString()) as String).toLong())

public actual fun getspnamR(name: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetspnamR(name.rawAddress.toString(), spwd.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun sgetspent(line: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuSgetspent(line.rawAddress.toString()) as String).toLong())

public actual fun sgetspentR(line: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSgetspentR(line.rawAddress.toString(), spwd.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun fgetspent(file: MutPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuFgetspent(file.rawAddress.toString()) as String).toLong())

public actual fun fgetspentR(file: MutPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuFgetspentR(file.rawAddress.toString(), spwd.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuClockGetres(clkId, tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuClockGettime(clkId, tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuClockSettime(clkId, tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuClockGetcpuclockid(pid, clkId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadCreate(thread.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadCondattrSetclock(attr.rawAddress.toString(), clockId) as Int).toCInt()

public actual fun valloc(numBytes: SizeT): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuValloc(numBytes.toLong().toString()) as String).toLong())

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    (unixHaikuNapiAddon.libcUnixHaikuMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSetgroups(ngroups.toInt(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuInitgroups(name.rawAddress.toString(), basegid.toInt()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuIoctl(fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = (unixHaikuNapiAddon.libcUnixHaikuPthreadSigqueue(thread.toLong().toString(), sig.toInt(), valueAddr.toString()) as Int).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuWaitid(idtype.toInt(), id, infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixHaikuNapiAddon.libcUnixHaikuGlobfree(pglob.rawAddress.toString())
}

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixFadvise(fd.toInt(), offset.toString(), len.toString(), advice.toInt()) as Int).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixFallocate(fd.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixHaikuNapiAddon.libcUnixHaikuSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixHaikuNapiAddon.libcUnixHaikuTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixHaikuNapiAddon.libcUnixHaikuRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuNlLanginfo(item.toInt()) as String).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun accept4(socket: CInt, address: MutPtr, addressLength: MutPtr, flags: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuAccept4(socket.toInt(), address.rawAddress.toString(), addressLength.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    (unixHaikuNapiAddon.libcUnixHaikuWritev(fd.toInt(), iov.rawAddress.toString(), count.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    (unixHaikuNapiAddon.libcUnixHaikuReadv(fd.toInt(), iov.rawAddress.toString(), count.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixHaikuNapiAddon.libcUnixHaikuSendmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixHaikuNapiAddon.libcUnixHaikuRecvmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, environment: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), environment.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrouplist(user: ConstPtr, basegroup: GidT, grouplist: MutPtr, groupcount: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetgrouplist(user.rawAddress.toString(), basegroup.toInt(), grouplist.rawAddress.toString(), groupcount.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetdtablesize() as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadKill(thread.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetpwent() as String).toLong())

public actual fun setpwent() {
    unixHaikuNapiAddon.libcUnixHaikuSetpwent()
}

public actual fun endpwent() {
    unixHaikuNapiAddon.libcUnixHaikuEndpwent()
}

public actual fun endgrent() {
    unixHaikuNapiAddon.libcUnixHaikuEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetgrent() as String).toLong())

public actual fun setgrent() {
    unixHaikuNapiAddon.libcUnixHaikuSetgrent()
}

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetgrgid(gid.toInt()) as String).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixHaikuNapiAddon.libcUnixHaikuSetutxent()
}

public actual fun endutxent() {
    unixHaikuNapiAddon.libcUnixHaikuEndutxent()
}

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetitimer(which.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSetitimer(which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuRegcomp(preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()) as Int).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuRegexec(preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()) as Int).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixHaikuNapiAddon.libcUnixHaikuRegerror(errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    unixHaikuNapiAddon.libcUnixHaikuRegfree(preg.rawAddress.toString())
}

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMsgget(key, msgflg.toInt()) as Int).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtype: CLong, msgflg: CInt): SsizeT =
    (unixHaikuNapiAddon.libcUnixHaikuMsgrcv(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtype.toLong().toString(), msgflg.toInt()) as String).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuMsgsnd(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()) as Int).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemget(key, nsems.toInt(), semflg.toInt()) as Int).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuSemop(semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()) as Int).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    (unixHaikuNapiAddon.libcUnixHaikuFtok(pathname.rawAddress.toString(), projId.toInt()) as Int)

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuLsearch(key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuLfind(key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun hcreate(nelt: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuHcreate(nelt.toLong().toString()) as Int).toCInt()

public actual fun hdestroy() {
    unixHaikuNapiAddon.libcUnixHaikuHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr((unixHaikuNapiAddon.libcUnixHaikuHsearch(entryAddr.toString(), action.toInt()) as String).toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun drand48(): CDouble =
    (unixHaikuNapiAddon.libcUnixHaikuDrand48() as Double).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    (unixHaikuNapiAddon.libcUnixHaikuErand48(xseed.rawAddress.toString()) as Double).toCDouble()

public actual fun lrand48(): CLong =
    (unixHaikuNapiAddon.libcUnixHaikuLrand48() as String).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    (unixHaikuNapiAddon.libcUnixHaikuNrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun mrand48(): CLong =
    (unixHaikuNapiAddon.libcUnixHaikuMrand48() as String).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    (unixHaikuNapiAddon.libcUnixHaikuJrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    unixHaikuNapiAddon.libcUnixHaikuSrand48(seed.toLong().toString())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuSeed48(xseed.rawAddress.toString()) as String).toLong())

public actual fun lcong48(p: MutPtr) {
    unixHaikuNapiAddon.libcUnixHaikuLcong48(p.rawAddress.toString())
}

public actual fun clearenv(): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuClearenv() as Int).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuCtermid(s.rawAddress.toString()) as String).toLong())

public actual fun sync() {
    unixHaikuNapiAddon.libcUnixHaikuSync()
}

public actual fun getpagesize(): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetpagesize() as Int).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuBrk(addr.rawAddress.toString()) as Int).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuSbrk(increment.toLong().toString()) as String).toLong())

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnFileActionsInit(fileActions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnFileActionsDestroy(fileActions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnFileActionsAddopen(fileActions.rawAddress.toString(), fildes.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnFileActionsAddclose(fileActions.rawAddress.toString(), fildes.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnFileActionsAdddup2(fileActions.rawAddress.toString(), fildes.toInt(), newfildes.toInt()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrGetpgroup(attr.rawAddress.toString(), pgroup.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrSetpgroup(attr.rawAddress.toString(), pgroup) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrGetsigdefault(attr.rawAddress.toString(), sigdefault.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrSetsigdefault(attr.rawAddress.toString(), sigdefault.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrGetsigmask(attr.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPosixSpawnattrSetsigmask(attr.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetoptLong(argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()) as Int).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuStrcasecmpL(string1.rawAddress.toString(), string2.rawAddress.toString(), locale.rawAddress.toString()) as Int).toCInt()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuStrncasecmpL(string1.rawAddress.toString(), string2.rawAddress.toString(), length.toLong().toString(), locale.rawAddress.toString()) as Int).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun memmem(source: ConstPtr, sourceLength: SizeT, search: ConstPtr, searchLength: SizeT): MutPtr =
    MutPtr((unixHaikuNapiAddon.libcUnixHaikuMemmem(source.rawAddress.toString(), sourceLength.toLong().toString(), search.rawAddress.toString(), searchLength.toLong().toString()) as String).toLong())

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadGetattrNp(thread.toLong().toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadGetnameNp(thread.toLong().toString(), buffer.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    (unixHaikuNapiAddon.libcUnixHaikuPthreadSetnameNp(thread.toLong().toString(), name.rawAddress.toString()) as Int).toCInt()
