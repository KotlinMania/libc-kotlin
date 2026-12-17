@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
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
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NlItem
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixLinuxlikeLinuxL4reSharedNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun iopl(level: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedIopl(level.toInt()) as Int).toCInt()

public actual fun ioperm(from: CUlong, num: CUlong, turnOn: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedIoperm(from.toLong().toString(), num.toLong().toString(), turnOn.toInt()) as Int).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetloadavg(loadavg.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(pid, localIov.rawAddress.toString(), liovcnt.toLong().toString(), remoteIov.rawAddress.toString(), riovcnt.toLong().toString(), flags.toLong().toString()) as String).toLong().toIsize()

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(pid, localIov.rawAddress.toString(), liovcnt.toLong().toString(), remoteIov.rawAddress.toString(), riovcnt.toLong().toString(), flags.toLong().toString()) as String).toLong().toIsize()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedFutimes(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun abs(i: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSrand(seed.toInt())
}

public actual fun drand48(): CDouble =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedDrand48() as Double).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedErand48(xseed.rawAddress.toString()) as Double).toCDouble()

public actual fun lrand48(): CLong =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedLrand48() as String).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedNrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedJrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSrand48(seed.toLong().toString())
}

public actual fun setpwent() {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSetpwent()
}

public actual fun endpwent() {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetpwent() as String).toLong())

public actual fun setgrent() {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSetgrent()
}

public actual fun endgrent() {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetgrent() as String).toLong())

public actual fun setspent() {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSetspent()
}

public actual fun endspent() {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedEndspent()
}

public actual fun getspent(): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetspent() as String).toLong())

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetspnam(name.rawAddress.toString()) as String).toLong())

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedShmget(key.toInt(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedErrnoLocation() as String).toLong())

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedMremap(addr.rawAddress.toString(), len.toLong().toString(), newLen.toLong().toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGlobfree(pglob.rawAddress.toString())
}

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedNlLanginfo(item.toInt()) as String).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(item.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedMount(src.rawAddress.toString(), target.rawAddress.toString(), fstype.rawAddress.toString(), flags.toLong().toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedPrctl(option.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedPpoll(fds.rawAddress.toString(), nfds.toLong().toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun sysinfo(info: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSysinfo(info.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedInitgroups(user.rawAddress.toString(), group.toInt()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetgrgid(gid.toInt()) as String).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSetmntent(filename.rawAddress.toString(), ty.rawAddress.toString()) as String).toLong())

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetmntent(stream.rawAddress.toString()) as String).toLong())

public actual fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedAddmntent(stream.rawAddress.toString(), mnt.rawAddress.toString()) as Int).toCInt()

public actual fun endmntent(streamp: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedEndmntent(streamp.rawAddress.toString()) as Int).toCInt()

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedHasmntopt(mnt.rawAddress.toString(), opt.rawAddress.toString()) as String).toLong())

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedRegcomp(preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()) as Int).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedRegexec(preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()) as Int).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedRegerror(errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedRegfree(preg.rawAddress.toString())
}

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedIconvOpen(tocode.rawAddress.toString(), fromcode.rawAddress.toString()) as String).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedIconv(cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()) as String).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedIconvClose(cd.rawAddress.toString()) as Int).toCInt()

public actual fun gettid(): PidT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGettid() as Int)

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedTimerCreate(clockid.toInt(), sevp.rawAddress.toString(), timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedTimerDelete(timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedTimerGettime(timerid.rawAddress.toString(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedTimerSettime(timerid.rawAddress.toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun schedGetcpu(): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedSchedGetcpu() as Int).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedGetoptLong(argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()) as Int).toCInt()

public actual fun copyFileRange(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedCopyFileRange(fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedFreopen64(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedFseeko64(stream.rawAddress.toString(), offset.toString(), whence.toInt()) as Int).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedFsetpos64(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    (unixLinuxlikeLinuxL4reSharedNapiAddon.libcUnixLinuxlikeLinuxL4reSharedFtello64(stream.rawAddress.toString()) as String).toLong()
