@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike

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

private val unixBsdNetbsdlikeNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun setgrent() {
    unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSetgrent()
}

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeAccept4(s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeClockGetres(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeClockSettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun errno(): MutPtr =
    MutPtr((unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeErrno() as String).toLong())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeMkostemp(template.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeMkostemps(template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeFdatasync(fd.toInt()) as Int).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeLoginTty(fd.toInt()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev) as Int).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadSetschedparam(native.toLong().toString(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePthreadGetschedparam(native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePpoll(fds.rawAddress.toString(), nfds.toInt(), ts.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeGetgrouplist(name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeInitgroups(name.rawAddress.toString(), basegid.toInt()) as Int).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeGetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeShmget(key.toLong().toString(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags) as Int).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd.toInt(), newfd.toInt()) as Int).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun gethostid(): CLong =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeGethostid() as String).toLong().toCLong()

public actual fun sethostid(hostid: CLong): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSethostid(hostid.toLong().toString()) as Int).toCInt()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeFtok(path.rawAddress.toString(), id.toInt()) as String).toLong().toCLong()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeDirname(path.rawAddress.toString()) as String).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeBasename(path.rawAddress.toString()) as String).toLong())

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun sendmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeSendmmsg(sockfd.toInt(), mmsg.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun recvmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeRecvmmsg(sockfd.toInt(), mmsg.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    (unixBsdNetbsdlikeNapiAddon.libcUnixBsdNetbsdlikeClosefrom(lowfd.toInt()) as Int).toCInt()
