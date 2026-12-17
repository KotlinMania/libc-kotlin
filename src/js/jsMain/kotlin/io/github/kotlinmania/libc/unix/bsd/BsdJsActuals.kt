@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd

import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.ModeT
import io.github.kotlinmania.libc.unix.bsd.apple.NlItem
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixBsdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixBsdNapiAddon.libcUnixBsdStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun abs(i: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixBsdNapiAddon.libcUnixBsdLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixBsdNapiAddon.libcUnixBsdRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixBsdNapiAddon.libcUnixBsdSrand(seed.toInt())
}

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetifaddrs(ifap.rawAddress.toString()) as Int).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    unixBsdNapiAddon.libcUnixBsdFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSetgroups(ngroups.toInt(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun setlogin(name: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSetlogin(name.rawAddress.toString()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    (unixBsdNapiAddon.libcUnixBsdIoctl(fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun kqueue(): CInt =
    (unixBsdNapiAddon.libcUnixBsdKqueue() as Int).toCInt()

public actual fun unmount(target: ConstPtr, arg: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdUnmount(target.rawAddress.toString(), arg.toInt()) as Int).toCInt()

public actual fun syscall(num: CInt, vararg variadicArgs: Long): CInt =
    (unixBsdNapiAddon.libcUnixBsdSyscall(num.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdGetpwent() as String).toLong())

public actual fun setpwent() {
    unixBsdNapiAddon.libcUnixBsdSetpwent()
}

public actual fun endpwent() {
    unixBsdNapiAddon.libcUnixBsdEndpwent()
}

public actual fun endgrent() {
    unixBsdNapiAddon.libcUnixBsdEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdGetgrent() as String).toLong())

public actual fun getprogname(): ConstPtr =
    ConstPtr((unixBsdNapiAddon.libcUnixBsdGetprogname() as String).toLong())

public actual fun setprogname(name: ConstPtr) {
    unixBsdNapiAddon.libcUnixBsdSetprogname(name.rawAddress.toString())
}

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetloadavg(loadavg.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixBsdNapiAddon.libcUnixBsdIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetpeereid(socket.toInt(), euid.rawAddress.toString(), egid.rawAddress.toString()) as Int).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixBsdNapiAddon.libcUnixBsdGlobfree(pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixBsdNapiAddon.libcUnixBsdSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixBsdNapiAddon.libcUnixBsdTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixBsdNapiAddon.libcUnixBsdRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdMkstemps(template.rawAddress.toString(), suffixlen.toInt()) as Int).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdFutimes(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdNlLanginfo(item.toInt()) as String).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixBsdNapiAddon.libcUnixBsdBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixBsdNapiAddon.libcUnixBsdWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixBsdNapiAddon.libcUnixBsdReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixBsdNapiAddon.libcUnixBsdSendmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixBsdNapiAddon.libcUnixBsdRecvmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun sync() {
    unixBsdNapiAddon.libcUnixBsdSync()
}

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetdtablesize() as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (unixBsdNapiAddon.libcUnixBsdPthreadCancel(thread.toLong().toString()) as Int).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdPthreadKill(thread.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixBsdNapiAddon.libcUnixBsdPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdGetgrgid(gid.toInt()) as String).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdAcct(filename.rawAddress.toString()) as Int).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    (unixBsdNapiAddon.libcUnixBsdWait4(pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString()) as Int)

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetitimer(which.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdSetitimer(which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdRegcomp(preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()) as Int).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixBsdNapiAddon.libcUnixBsdRegexec(preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()) as Int).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixBsdNapiAddon.libcUnixBsdRegerror(errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    unixBsdNapiAddon.libcUnixBsdRegfree(preg.rawAddress.toString())
}

public actual fun arc4random(): UInt =
    (unixBsdNapiAddon.libcUnixBsdArc4random() as Int).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    unixBsdNapiAddon.libcUnixBsdArc4randomBuf(buf.rawAddress.toString(), size.toLong().toString())
}

public actual fun arc4randomUniform(l: UInt): UInt =
    (unixBsdNapiAddon.libcUnixBsdArc4randomUniform(l.toInt()) as Int).toUInt()

public actual fun drand48(): CDouble =
    (unixBsdNapiAddon.libcUnixBsdDrand48() as Double).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    (unixBsdNapiAddon.libcUnixBsdErand48(xseed.rawAddress.toString()) as Double).toCDouble()

public actual fun lrand48(): CLong =
    (unixBsdNapiAddon.libcUnixBsdLrand48() as String).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    (unixBsdNapiAddon.libcUnixBsdNrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun mrand48(): CLong =
    (unixBsdNapiAddon.libcUnixBsdMrand48() as String).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    (unixBsdNapiAddon.libcUnixBsdJrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    unixBsdNapiAddon.libcUnixBsdSrand48(seed.toLong().toString())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdSeed48(xseed.rawAddress.toString()) as String).toLong())

public actual fun lcong48(p: MutPtr) {
    unixBsdNapiAddon.libcUnixBsdLcong48(p.rawAddress.toString())
}

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    (unixBsdNapiAddon.libcUnixBsdGetoptLong(argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()) as Int).toCInt()

public actual fun strftime(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    (unixBsdNapiAddon.libcUnixBsdStrftime(buf.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strftimeL(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, locale: LocaleT): SizeT =
    (unixBsdNapiAddon.libcUnixBsdStrftimeL(buf.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString(), locale.rawAddress.toString()) as String).toULong().toUsize()

public actual fun devname(dev: DevT, modeT: ModeT): MutPtr =
    MutPtr((unixBsdNapiAddon.libcUnixBsdDevname(dev, modeT.toInt()) as String).toLong())

public actual fun issetugid(): CInt =
    (unixBsdNapiAddon.libcUnixBsdIssetugid() as Int).toCInt()
