@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpAffinityT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpRsrcT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixSolarishNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun abs(i: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAbs(i.toInt()) as Int).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAcct(filename.rawAddress.toString()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixSolarishNapiAddon.libcUnixSolarishLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixSolarishNapiAddon.libcUnixSolarishSrand(seed.toInt())
}

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun getrandom(bbuf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishGetrandom(bbuf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetifaddrs(ifap.rawAddress.toString()) as Int).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun stackGetbounds(sp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishStackGetbounds(sp.rawAddress.toString()) as Int).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetgrouplist(name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishInitgroups(name.rawAddress.toString(), basegid.toInt()) as Int).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSetgroups(ngroups.toInt(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun errno(): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishErrno() as String).toLong())

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishClockGetres(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishClockSettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun setpwent() {
    unixSolarishNapiAddon.libcUnixSolarishSetpwent()
}

public actual fun endpwent() {
    unixSolarishNapiAddon.libcUnixSolarishEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetpwent() as String).toLong())

public actual fun fdatasync(fd: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishFdatasync(fd.toInt()) as Int).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishNlLanginfoL(item.toInt(), locale.rawAddress.toString()) as String).toLong())

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixSolarishNapiAddon.libcUnixSolarishFreelocale(loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun getprogname(): ConstPtr =
    ConstPtr((unixSolarishNapiAddon.libcUnixSolarishGetprogname() as String).toLong())

public actual fun setprogname(name: ConstPtr) {
    unixSolarishNapiAddon.libcUnixSolarishSetprogname(name.rawAddress.toString())
}

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetloadavg(loadavg.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()) as Int).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSethostname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetnameNp(tid: PthreadT, name: MutPtr, len: SizeT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadGetnameNp(tid.toInt(), name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetnameNp(tid: PthreadT, name: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadSetnameNp(tid.toInt(), name.rawAddress.toString()) as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishGlobfree(pglob.rawAddress.toString())
}

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixFallocate(fd.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsInit(fileActions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsDestroy(fileActions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAddopen(fileActions.rawAddress.toString(), fildes.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAddclose(fileActions.rawAddress.toString(), fildes.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAdddup2(fileActions.rawAddress.toString(), fildes.toInt(), newfildes.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(fileActions: MutPtr, lowfiledes: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAddclosefromNp(fileActions.rawAddress.toString(), lowfiledes.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddchdir(fileActions: MutPtr, path: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAddchdir(fileActions.rawAddress.toString(), path.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(fileActions: MutPtr, path: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAddchdirNp(fileActions.rawAddress.toString(), path.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddfchdir(fileActions: MutPtr, fd: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnFileActionsAddfchdir(fileActions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetpgroup(attr.rawAddress.toString(), pgroup) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetpgroup(attr.rawAddress.toString(), pgroup.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), policy.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), policy.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetsigdefault(attr.rawAddress.toString(), sigdefault.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetsigdefault(attr.rawAddress.toString(), sigdefault.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigignoreNp(attr: MutPtr, sigignore: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetsigignoreNp(attr.rawAddress.toString(), sigignore.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigignoreNp(attr: ConstPtr, sigignore: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetsigignoreNp(attr.rawAddress.toString(), sigignore.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrSetsigmask(attr.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPosixSpawnattrGetsigmask(attr.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishShmget(key.toInt(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixSolarishNapiAddon.libcUnixSolarishSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixSolarishNapiAddon.libcUnixSolarishTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMkstemps(template.rawAddress.toString(), suffixlen.toInt()) as Int).toCInt()

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishFutimesat(fd.toInt(), path.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun futimens(dirfd: CInt, times: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishFutimens(dirfd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishNlLanginfo(item.toInt()) as String).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishSendmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishRecvmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun accept4(fd: CInt, address: MutPtr, addressLen: MutPtr, flags: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAccept4(fd.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishMqOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun mqClose(mqd: MqdT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMqClose(mqd.rawAddress.toString()) as Int).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMqUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishMqReceive(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishMqTimedreceive(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMqSend(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMqTimedsend(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMqGetattr(mqd.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMqSetattr(mqd.rawAddress.toString(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()) as Int).toCInt()

public actual fun portCreate(): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortCreate() as Int).toCInt()

public actual fun portAssociate(port: CInt, source: CInt, obj: UintptrT, events: CInt, user: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortAssociate(port.toInt(), source.toInt(), obj.toLong().toString(), events.toInt(), user.rawAddress.toString()) as Int).toCInt()

public actual fun portDissociate(port: CInt, source: CInt, obj: UintptrT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortDissociate(port.toInt(), source.toInt(), obj.toLong().toString()) as Int).toCInt()

public actual fun portGet(port: CInt, pe: MutPtr, timeout: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortGet(port.toInt(), pe.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun portGetn(port: CInt, peList: MutPtr, max: CUint, nget: MutPtr, timeout: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortGetn(port.toInt(), peList.rawAddress.toString(), max.toInt(), nget.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun portSend(port: CInt, events: CInt, user: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortSend(port.toInt(), events.toInt(), user.rawAddress.toString()) as Int).toCInt()

public actual fun portSendn(portList: MutPtr, errorList: MutPtr, nent: CUint, events: CInt, user: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPortSendn(portList.rawAddress.toString(), errorList.rawAddress.toString(), nent.toInt(), events.toInt(), user.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetdtablesize() as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun thrSelf(): ThreadT =
    (unixSolarishNapiAddon.libcUnixSolarishThrSelf() as Int).toCUint()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadKill(thread.toInt(), sig.toInt()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSchedGetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSchedSetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSchedGetscheduler(pid) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun nativeGetpwentR(pwd: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishNativeGetpwentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()) as String).toLong())

public actual fun nativeGetgrentR(grp: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishNativeGetgrentR(grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()) as String).toLong())

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetgrgid(gid.toInt()) as String).toLong())

public actual fun setgrent() {
    unixSolarishNapiAddon.libcUnixSolarishSetgrent()
}

public actual fun endgrent() {
    unixSolarishNapiAddon.libcUnixSolarishEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetgrent() as String).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishDup3(src.toInt(), dst.toInt(), flags.toInt()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun makeutx(ux: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishMakeutx(ux.rawAddress.toString()) as String).toLong())

public actual fun modutx(ux: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishModutx(ux.rawAddress.toString()) as String).toLong())

public actual fun updwtmpx(file: ConstPtr, ut: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishUpdwtmpx(file.rawAddress.toString(), ut.rawAddress.toString())
}

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishUtmpxname(file.rawAddress.toString()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixSolarishNapiAddon.libcUnixSolarishSetutxent()
}

public actual fun endutxent() {
    unixSolarishNapiAddon.libcUnixSolarishEndutxent()
}

public actual fun endutent() {
    unixSolarishNapiAddon.libcUnixSolarishEndutent()
}

public actual fun getutent(): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetutent() as String).toLong())

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetutid(u.rawAddress.toString()) as String).toLong())

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishGetutline(u.rawAddress.toString()) as String).toLong())

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishPututline(u.rawAddress.toString()) as String).toLong())

public actual fun setutent() {
    unixSolarishNapiAddon.libcUnixSolarishSetutent()
}

public actual fun utmpname(file: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishUtmpname(file.rawAddress.toString()) as Int).toCInt()

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishGetutmp(ux.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishGetutmpx(u.rawAddress.toString(), ux.rawAddress.toString())
}

public actual fun updwtmp(file: ConstPtr, u: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishUpdwtmp(file.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishNtpAdjtime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishNtpGettime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishTimerCreate(clockId.toInt(), evp.rawAddress.toString(), timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishTimerDelete(timerid.toInt()) as Int).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishTimerGetoverrun(timerid.toInt()) as Int).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishTimerGettime(timerid.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishTimerSettime(timerid.toInt(), flags.toInt(), value.rawAddress.toString(), ovalue.rawAddress.toString()) as Int).toCInt()

public actual fun ucredGet(pid: PidT): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishUcredGet(pid) as String).toLong())

public actual fun getpeerucred(fd: CInt, ucred: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetpeerucred(fd.toInt(), ucred.rawAddress.toString()) as Int).toCInt()

public actual fun ucredFree(ucred: MutPtr) {
    unixSolarishNapiAddon.libcUnixSolarishUcredFree(ucred.rawAddress.toString())
}

public actual fun ucredGeteuid(ucred: ConstPtr): UidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGeteuid(ucred.rawAddress.toString()) as Int).toUInt()

public actual fun ucredGetruid(ucred: ConstPtr): UidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetruid(ucred.rawAddress.toString()) as Int).toUInt()

public actual fun ucredGetsuid(ucred: ConstPtr): UidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetsuid(ucred.rawAddress.toString()) as Int).toUInt()

public actual fun ucredGetegid(ucred: ConstPtr): GidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetegid(ucred.rawAddress.toString()) as Int).toUInt()

public actual fun ucredGetrgid(ucred: ConstPtr): GidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetrgid(ucred.rawAddress.toString()) as Int).toUInt()

public actual fun ucredGetsgid(ucred: ConstPtr): GidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetsgid(ucred.rawAddress.toString()) as Int).toUInt()

public actual fun ucredGetgroups(ucred: ConstPtr, groups: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetgroups(ucred.rawAddress.toString(), groups.rawAddress.toString()) as Int).toCInt()

public actual fun ucredGetpid(ucred: ConstPtr): PidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetpid(ucred.rawAddress.toString()) as Int)

public actual fun ucredGetprojid(ucred: ConstPtr): ProjidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetprojid(ucred.rawAddress.toString()) as Int).toCInt()

public actual fun ucredGetzoneid(ucred: ConstPtr): ZoneidT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetzoneid(ucred.rawAddress.toString()) as Int).toCInt()

public actual fun ucredGetpflags(ucred: ConstPtr, flags: CUint): CUint =
    (unixSolarishNapiAddon.libcUnixSolarishUcredGetpflags(ucred.rawAddress.toString(), flags.toInt()) as Int).toCUint()

public actual fun ucredSize(): SizeT =
    (unixSolarishNapiAddon.libcUnixSolarishUcredSize() as String).toULong().toUsize()

public actual fun psetCreate(newpset: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetCreate(newpset.rawAddress.toString()) as Int).toCInt()

public actual fun psetDestroy(pset: PsetidT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetDestroy(pset.toInt()) as Int).toCInt()

public actual fun psetAssign(pset: PsetidT, cpu: ProcessoridT, opset: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetAssign(pset.toInt(), cpu.toInt(), opset.rawAddress.toString()) as Int).toCInt()

public actual fun psetInfo(pset: PsetidT, tpe: MutPtr, numcpus: MutPtr, cpulist: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetInfo(pset.toInt(), tpe.rawAddress.toString(), numcpus.rawAddress.toString(), cpulist.rawAddress.toString()) as Int).toCInt()

public actual fun psetBind(pset: PsetidT, idtype: IdtypeT, id: IdT, opset: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetBind(pset.toInt(), idtype.toInt(), id.toInt(), opset.rawAddress.toString()) as Int).toCInt()

public actual fun psetList(pset: MutPtr, numpsets: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetList(pset.rawAddress.toString(), numpsets.rawAddress.toString()) as Int).toCInt()

public actual fun psetSetattr(pset: PsetidT, attr: CUint): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetSetattr(pset.toInt(), attr.toInt()) as Int).toCInt()

public actual fun psetGetattr(pset: PsetidT, attr: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPsetGetattr(pset.toInt(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun processorBind(idtype: IdtypeT, id: IdT, newBinding: ProcessoridT, oldBinding: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishProcessorBind(idtype.toInt(), id.toInt(), newBinding.toInt(), oldBinding.rawAddress.toString()) as Int).toCInt()

public actual fun pOnline(processorid: ProcessoridT, flag: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishPOnline(processorid.toInt(), flag.toInt()) as Int).toCInt()

public actual fun processorInfo(processorid: ProcessoridT, infop: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishProcessorInfo(processorid.toInt(), infop.rawAddress.toString()) as Int).toCInt()

public actual fun getexecname(): ConstPtr =
    ConstPtr((unixSolarishNapiAddon.libcUnixSolarishGetexecname() as String).toLong())

public actual fun gethostid(): CLong =
    (unixSolarishNapiAddon.libcUnixSolarishGethostid() as String).toLong().toCLong()

public actual fun getpflags(flags: CUint): CUint =
    (unixSolarishNapiAddon.libcUnixSolarishGetpflags(flags.toInt()) as Int).toCUint()

public actual fun setpflags(flags: CUint, value: CUint): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSetpflags(flags.toInt(), value.toInt()) as Int).toCInt()

public actual fun sysinfo(command: CInt, buf: MutPtr, count: CLong): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishSysinfo(command.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as Int).toCInt()

public actual fun faccessat(fd: CInt, path: ConstPtr, amode: CInt, flag: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishFaccessat(fd.toInt(), path.rawAddress.toString(), amode.toInt(), flag.toInt()) as Int).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun getpagesize(): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetpagesize() as Int).toCInt()

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetpagesizes(pagesize.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun mmapobj(fd: CInt, flags: CUint, storage: MutPtr, elements: MutPtr, arg: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMmapobj(fd.toInt(), flags.toInt(), storage.rawAddress.toString(), elements.rawAddress.toString(), arg.rawAddress.toString()) as Int).toCInt()

public actual fun meminfo(inaddr: ConstPtr, addrCount: CInt, infoReq: ConstPtr, infoCount: CInt, outdata: MutPtr, validity: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishMeminfo(inaddr.rawAddress.toString(), addrCount.toInt(), infoReq.rawAddress.toString(), infoCount.toInt(), outdata.rawAddress.toString(), validity.rawAddress.toString()) as Int).toCInt()

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishStrsep(string.rawAddress.toString(), delim.rawAddress.toString()) as String).toLong())

public actual fun getisax(array: MutPtr, n: CUint): CUint =
    (unixSolarishNapiAddon.libcUnixSolarishGetisax(array.rawAddress.toString(), n.toInt()) as Int).toCUint()

public actual fun backtrace(buffer: MutPtr, size: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishBacktrace(buffer.rawAddress.toString(), size.toInt()) as Int).toCInt()

public actual fun backtraceSymbols(buffer: ConstPtr, size: CInt): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishBacktraceSymbols(buffer.rawAddress.toString(), size.toInt()) as String).toLong())

public actual fun backtraceSymbolsFd(buffer: ConstPtr, size: CInt, fd: CInt) {
    unixSolarishNapiAddon.libcUnixSolarishBacktraceSymbolsFd(buffer.rawAddress.toString(), size.toInt(), fd.toInt())
}

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishGetoptLong(argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()) as Int).toCInt()

public actual fun sync() {
    unixSolarishNapiAddon.libcUnixSolarishSync()
}

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioWaitn(aiocbList: MutPtr, nent: CUint, nwait: MutPtr, timeout: ConstPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioWaitn(aiocbList.rawAddress.toString(), nent.toInt(), nwait.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun externMajor(version: CInt, devnum: DevT): MajorT =
    (unixSolarishNapiAddon.libcUnixSolarishExternMajor(version.toInt(), devnum.toLong().toString()) as Int).toCUint()

public actual fun externMinor(version: CInt, devnum: DevT): MinorT =
    (unixSolarishNapiAddon.libcUnixSolarishExternMinor(version.toInt(), devnum.toLong().toString()) as Int).toCUint()

public actual fun externMakedev(version: CInt, majdev: MajorT, mindev: MinorT): DevT =
    (unixSolarishNapiAddon.libcUnixSolarishExternMakedev(version.toInt(), majdev.toInt(), mindev.toInt()) as String).toULong().toCUlong()

public actual fun arc4random(): UInt =
    (unixSolarishNapiAddon.libcUnixSolarishArc4random() as Int).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    unixSolarishNapiAddon.libcUnixSolarishArc4randomBuf(buf.rawAddress.toString(), nbytes.toLong().toString())
}

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    (unixSolarishNapiAddon.libcUnixSolarishArc4randomUniform(upperBound.toInt()) as Int).toUInt()

public actual fun secureGetenv(name: ConstPtr): MutPtr =
    MutPtr((unixSolarishNapiAddon.libcUnixSolarishSecureGetenv(name.rawAddress.toString()) as String).toLong())

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    (unixSolarishNapiAddon.libcUnixSolarishStrftime(s.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strftimeL(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, loc: LocaleT): SizeT =
    (unixSolarishNapiAddon.libcUnixSolarishStrftimeL(s.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString(), loc.rawAddress.toString()) as String).toULong().toUsize()

public actual fun sendfile(outFd: CInt, inFd: CInt, off: MutPtr, len: SizeT): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishSendfile(outFd.toInt(), inFd.toInt(), off.rawAddress.toString(), len.toLong().toString()) as String).toLong().toIsize()

public actual fun sendfilev(fildes: CInt, vec: ConstPtr, sfvcnt: CInt, xferred: MutPtr): SsizeT =
    (unixSolarishNapiAddon.libcUnixSolarishSendfilev(fildes.toInt(), vec.rawAddress.toString(), sfvcnt.toInt(), xferred.rawAddress.toString()) as String).toLong().toIsize()

public actual fun lgrpInit(view: LgrpViewT): LgrpCookieT =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpInit(view.toInt()) as String).toULong().toUsize()

public actual fun lgrpFini(cookie: LgrpCookieT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpFini(cookie.toLong().toString()) as Int).toCInt()

public actual fun lgrpAffinityGet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT): LgrpAffinityT =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpAffinityGet(idtype.toInt(), id.toInt(), lgrp.toInt()) as Int).toCInt()

public actual fun lgrpAffinitySet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT, aff: LgrpAffinityT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpAffinitySet(idtype.toInt(), id.toInt(), lgrp.toInt(), aff.toInt()) as Int).toCInt()

public actual fun lgrpCpus(cookie: LgrpCookieT, lgrp: LgrpIdT, cpuids: MutPtr, count: CUint, content: LgrpContentT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpCpus(cookie.toLong().toString(), lgrp.toInt(), cpuids.rawAddress.toString(), count.toInt(), content.toInt()) as Int).toCInt()

public actual fun lgrpMemSize(cookie: LgrpCookieT, lgrp: LgrpIdT, tpe: LgrpMemSizeFlagT, content: LgrpContentT): LgrpMemSizeT =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpMemSize(cookie.toLong().toString(), lgrp.toInt(), tpe.toInt(), content.toInt()) as String).toLong().toCLonglong()

public actual fun lgrpNlgrps(cookie: LgrpCookieT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpNlgrps(cookie.toLong().toString()) as Int).toCInt()

public actual fun lgrpView(cookie: LgrpCookieT): LgrpViewT =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpView(cookie.toLong().toString()) as Int).toCUint()

public actual fun lgrpHome(idtype: IdtypeT, id: IdT): LgrpIdT =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpHome(idtype.toInt(), id.toInt()) as Int).toCInt()

public actual fun lgrpVersion(version: CInt): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpVersion(version.toInt()) as Int).toCInt()

public actual fun lgrpResources(cookie: LgrpCookieT, lgrp: LgrpIdT, lgrps: MutPtr, count: CUint, tpe: LgrpRsrcT): CInt =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpResources(cookie.toLong().toString(), lgrp.toInt(), lgrps.rawAddress.toString(), count.toInt(), tpe.toInt()) as Int).toCInt()

public actual fun lgrpRoot(cookie: LgrpCookieT): LgrpIdT =
    (unixSolarishNapiAddon.libcUnixSolarishLgrpRoot(cookie.toLong().toString()) as Int).toCInt()
