@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.apple

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64.BooleanT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixBsdAppleNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual var MACH_TASK_SELF: MachPortT
    get() = (unixBsdAppleNapiAddon.libcUnixBsdAppleGetMACHTASKSELF() as Int).toCUint()
    set(value) {
        unixBsdAppleNapiAddon.libcUnixBsdAppleSetMACHTASKSELF(value.toInt())
    }

public actual val VM_PAGE_SIZE: VmSizeT
    get() = (unixBsdAppleNapiAddon.libcUnixBsdAppleGetVMPAGESIZE() as String).toULong().toUsize()

public actual fun setgrent() {
    unixBsdAppleNapiAddon.libcUnixBsdAppleSetgrent()
}

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleChflags(path.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFchflags(fd.toInt(), flags.toInt()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleClockGetres(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdApplePututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixBsdAppleNapiAddon.libcUnixBsdAppleSetutxent()
}

public actual fun endutxent() {
    unixBsdAppleNapiAddon.libcUnixBsdAppleEndutxent()
}

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleUtmpxname(file.rawAddress.toString()) as Int).toCInt()

public actual fun asctime(tm: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleAsctime(tm.rawAddress.toString()) as String).toLong())

public actual fun ctime(clock: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleCtime(clock.rawAddress.toString()) as String).toLong())

public actual fun getdate(datestr: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleGetdate(datestr.rawAddress.toString()) as String).toLong())

public actual fun strptime(buf: ConstPtr, format: ConstPtr, timeptr: MutPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleStrptime(buf.rawAddress.toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()) as String).toLong())

public actual fun asctimeR(tm: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleAsctimeR(tm.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(clock: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleCtimeR(clock.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int).toCInt()

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSysctlnametomib(name.rawAddress.toString(), mibp.rawAddress.toString(), sizep.rawAddress.toString()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSemget(key.toInt(), nsems.toInt(), semflg.toInt()) as Int).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSemop(semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleShmOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFtok(pathname.rawAddress.toString(), projId.toInt()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleShmget(key.toInt(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun sysctl(name: MutPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSysctl(name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSysctlbyname(name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun machAbsoluteTime(): ULong =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMachAbsoluteTime() as String).toULong()

public actual fun machTimebaseInfo(info: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMachTimebaseInfo(info.rawAddress.toString()) as Int).toCInt()

public actual fun machHostSelf(): MachPortT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMachHostSelf() as Int).toCUint()

public actual fun machThreadSelf(): MachPortT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMachThreadSelf() as Int).toCUint()

public actual fun pthreadCondTimedwaitRelativeNp(cond: MutPtr, lock: MutPtr, timeout: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadCondTimedwaitRelativeNp(cond.rawAddress.toString(), lock.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadAttrGetscope(attr.rawAddress.toString(), contentionscope.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadAttrGetstackaddr(attr.rawAddress.toString(), stackaddr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadAttrGetdetachstate(attr.rawAddress.toString(), detachstate.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadAttrSetscope(attr.rawAddress.toString(), contentionscope.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadAttrSetstackaddr(attr.rawAddress.toString(), stackaddr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetnameNp(name: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadSetnameNp(name.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadGetnameNp(thread.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadMachThreadNp(thread: PthreadT): MachPortT =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadMachThreadNp(thread.toLong().toString()) as Int).toCUint()

public actual fun pthreadFromMachThreadNp(port: MachPortT): PthreadT =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadFromMachThreadNp(port.toInt()) as String).toULong().toUsize()

public actual fun pthreadGetStackaddrNp(thread: PthreadT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdApplePthreadGetStackaddrNp(thread.toLong().toString()) as String).toLong())

public actual fun pthreadGetStacksizeNp(thread: PthreadT): SizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadGetStacksizeNp(thread.toLong().toString()) as String).toULong().toUsize()

public actual fun pthreadMainNp(): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadMainNp() as Int).toCInt()

public actual fun pthreadThreadidNp(thread: PthreadT, threadId: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadThreadidNp(thread.toLong().toString(), threadId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadJitWriteProtectNp(enabled: CInt) {
    unixBsdAppleNapiAddon.libcUnixBsdApplePthreadJitWriteProtectNp(enabled.toInt())
}

public actual fun pthreadJitWriteProtectSupportedNp(): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadJitWriteProtectSupportedNp() as Int).toCInt()

public actual fun pthreadJitWriteWithCallbackNp(callback: CFnPtr?, ctx: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadJitWriteWithCallbackNp((callback?.rawAddress ?: 0L).toString(), ctx.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadJitWriteFreezeCallbacksNp() {
    unixBsdAppleNapiAddon.libcUnixBsdApplePthreadJitWriteFreezeCallbacksNp()
}

public actual fun pthreadCpuNumberNp(cpuNumberOut: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePthreadCpuNumberNp(cpuNumberOut.rawAddress.toString()) as Int).toCInt()

public actual fun osSyncWaitOnAddress(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSyncWaitOnAddress(addr.rawAddress.toString(), value.toLong().toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun osSyncWaitOnAddressWithDeadline(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, deadline: ULong): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(addr.rawAddress.toString(), value.toLong().toString(), size.toLong().toString(), flags.toInt(), clockid.toInt(), deadline.toLong().toString()) as Int).toCInt()

public actual fun osSyncWaitOnAddressWithTimeout(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, timeoutNs: ULong): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(addr.rawAddress.toString(), value.toLong().toString(), size.toLong().toString(), flags.toInt(), clockid.toInt(), timeoutNs.toLong().toString()) as Int).toCInt()

public actual fun osSyncWakeByAddressAny(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSyncWakeByAddressAny(addr.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun osSyncWakeByAddressAll(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSyncWakeByAddressAll(addr.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun osUnfairLockLock(lock: OsUnfairLockT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleOsUnfairLockLock(lock.rawAddress.toString())
}

public actual fun osUnfairLockTrylock(lock: OsUnfairLockT): Boolean =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsUnfairLockTrylock(lock.rawAddress.toString()) as Boolean)

public actual fun osUnfairLockUnlock(lock: OsUnfairLockT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleOsUnfairLockUnlock(lock.rawAddress.toString())
}

public actual fun osUnfairLockAssertOwner(lock: OsUnfairLockT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleOsUnfairLockAssertOwner(lock.rawAddress.toString())
}

public actual fun osUnfairLockAssertNotOwner(lock: OsUnfairLockT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleOsUnfairLockAssertNotOwner(lock.rawAddress.toString())
}

public actual fun osLogCreate(subsystem: ConstPtr, category: ConstPtr): OsLogT =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleOsLogCreate(subsystem.rawAddress.toString(), category.rawAddress.toString()) as String).toLong())

public actual fun osLogTypeEnabled(oslog: OsLogT, tpe: OsLogTypeT): Boolean =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsLogTypeEnabled(oslog.rawAddress.toString(), tpe.toInt()) as Boolean)

public actual fun osSignpostIdMakeWithPointer(log: OsLogT, ptr: ConstPtr): OsSignpostIdT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSignpostIdMakeWithPointer(log.rawAddress.toString(), ptr.rawAddress.toString()) as String).toULong()

public actual fun osSignpostIdGenerate(log: OsLogT): OsSignpostIdT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSignpostIdGenerate(log.rawAddress.toString()) as String).toULong()

public actual fun osSignpostEnabled(log: OsLogT): Boolean =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOsSignpostEnabled(log.rawAddress.toString()) as Boolean)

public actual fun threadPolicySet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MachMsgTypeNumberT): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleThreadPolicySet(thread.toInt(), flavor.toInt(), policyInfo.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun threadPolicyGet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MutPtr, getDefault: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleThreadPolicyGet(thread.toInt(), flavor.toInt(), policyInfo.rawAddress.toString(), count.rawAddress.toString(), getDefault.rawAddress.toString()) as Int).toCInt()

public actual fun threadInfo(targetAct: ThreadInspectT, flavor: ThreadFlavorT, threadInfoOut: ThreadInfoT, threadInfoOutCnt: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleThreadInfo(targetAct.toInt(), flavor.toInt(), threadInfoOut.rawAddress.toString(), threadInfoOutCnt.rawAddress.toString()) as Int).toCInt()

public actual fun error(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleError() as String).toLong())

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleBacktrace(buf.rawAddress.toString(), sz.toInt()) as Int).toCInt()

public actual fun backtraceSymbols(addrs: ConstPtr, sz: CInt): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleBacktraceSymbols(addrs.rawAddress.toString(), sz.toInt()) as String).toLong())

public actual fun backtraceSymbolsFd(addrs: ConstPtr, sz: CInt, fd: CInt) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleBacktraceSymbolsFd(addrs.rawAddress.toString(), sz.toInt(), fd.toInt())
}

public actual fun backtraceFromFp(startfp: MutPtr, array: MutPtr, size: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleBacktraceFromFp(startfp.rawAddress.toString(), array.rawAddress.toString(), size.toInt()) as Int).toCInt()

public actual fun backtraceImageOffsets(array: ConstPtr, imageOffsets: MutPtr, size: CInt) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleBacktraceImageOffsets(array.rawAddress.toString(), imageOffsets.rawAddress.toString(), size.toInt())
}

public actual fun backtraceAsync(array: MutPtr, length: SizeT, taskId: MutPtr): SizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleBacktraceAsync(array.rawAddress.toString(), length.toLong().toString(), taskId.rawAddress.toString()) as String).toULong().toUsize()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleKevent(kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun kevent64(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, flags: CUint, timeout: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleKevent64(kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMount(src.rawAddress.toString(), target.rawAddress.toString(), flags.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun fmount(src: ConstPtr, fd: CInt, flags: CInt, data: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFmount(src.rawAddress.toString(), fd.toInt(), flags.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePtrace(request.toInt(), pid, addr.rawAddress.toString(), data.toInt()) as Int).toCInt()

public actual fun quotactl(special: ConstPtr, cmd: CInt, id: CInt, data: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleQuotactl(special.rawAddress.toString(), cmd.toInt(), id.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSethostname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, len: MutPtr, hdtr: MutPtr, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSendfile(fd.toInt(), s.toInt(), offset.toString(), len.rawAddress.toString(), hdtr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun loginTty(fd: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleLoginTty(fd.toInt()) as Int).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFreelocale(loc.rawAddress.toString()) as Int).toCInt()

public actual fun localeconvL(loc: LocaleT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleLocaleconvL(loc.rawAddress.toString()) as String).toLong())

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleQuerylocale(mask.toInt(), loc.rawAddress.toString()) as String).toLong())

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetdomainname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSetdomainname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()) as String).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFgetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()) as String).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()) as Int).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFsetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()) as Int).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleListxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFlistxattr(filedes.toInt(), list.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleRemovexattr(path.rawAddress.toString(), name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun renamexNp(from: ConstPtr, to: ConstPtr, flags: CUint): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleRenamexNp(from.rawAddress.toString(), to.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun renameatxNp(fromfd: CInt, from: ConstPtr, tofd: CInt, to: ConstPtr, flags: CUint): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleRenameatxNp(fromfd.toInt(), from.rawAddress.toString(), tofd.toInt(), to.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFremovexattr(filedes.toInt(), name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: CInt, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetgrouplist(name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(user: ConstPtr, basegroup: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleInitgroups(user.rawAddress.toString(), basegroup.toInt()) as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun brk(addr: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleBrk(addr.rawAddress.toString()) as String).toLong())

public actual fun sbrk(increment: CInt): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleSbrk(increment.toInt()) as String).toLong())

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun dyldImageCount(): UInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleDyldImageCount() as Int).toUInt()

public actual fun dyldGetImageHeader(imageIndex: UInt): ConstPtr =
    ConstPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleDyldGetImageHeader(imageIndex.toInt()) as String).toLong())

public actual fun dyldGetImageVmaddrSlide(imageIndex: UInt): IntptrT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleDyldGetImageVmaddrSlide(imageIndex.toInt()) as String).toLong().toIsize()

public actual fun dyldGetImageName(imageIndex: UInt): ConstPtr =
    ConstPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleDyldGetImageName(imageIndex.toInt()) as String).toLong())

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags) as Int).toCInt()

public actual fun posixSpawnattrSetarchprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrSetarchprefNp(attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), subpref.rawAddress.toString(), ocount.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetarchprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrGetarchprefNp(attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), subpref.rawAddress.toString(), ocount.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetbinprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrGetbinprefNp(attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), ocount.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetbinprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnattrSetbinprefNp(attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), ocount.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdApplePosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd.toInt(), newfd.toInt()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun connectx(socket: CInt, endpoints: ConstPtr, associd: SaeAssocidT, flags: CUint, iov: ConstPtr, iovcnt: CUint, len: MutPtr, connid: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleConnectx(socket.toInt(), endpoints.rawAddress.toString(), associd.toInt(), flags.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), len.rawAddress.toString(), connid.rawAddress.toString()) as Int).toCInt()

public actual fun disconnectx(socket: CInt, associd: SaeAssocidT, connid: SaeConnidT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleDisconnectx(socket.toInt(), associd.toInt(), connid.toInt()) as Int).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleNtpAdjtime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleNtpGettime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetmntinfo(mntbufp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getfsstat(mntbufp: MutPtr, bufsize: CInt, flags: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetfsstat(mntbufp.rawAddress.toString(), bufsize.toInt(), flags.toInt()) as Int).toCInt()

public actual fun clonefile(src: ConstPtr, dst: ConstPtr, flags: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleClonefile(src.rawAddress.toString(), dst.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun clonefileat(srcDirfd: CInt, src: ConstPtr, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleClonefileat(srcDirfd.toInt(), src.rawAddress.toString(), dstDirfd.toInt(), dst.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun fclonefileat(srcfd: CInt, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFclonefileat(srcfd.toInt(), dstDirfd.toInt(), dst.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun copyfile(from: ConstPtr, to: ConstPtr, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleCopyfile(from.rawAddress.toString(), to.rawAddress.toString(), state.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun fcopyfile(from: CInt, to: CInt, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFcopyfile(from.toInt(), to.toInt(), state.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun copyfileStateFree(s: CopyfileStateT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleCopyfileStateFree(s.rawAddress.toString()) as Int).toCInt()

public actual fun copyfileStateAlloc(): CopyfileStateT =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleCopyfileStateAlloc() as String).toLong())

public actual fun copyfileStateGet(s: CopyfileStateT, flags: UInt, dst: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleCopyfileStateGet(s.rawAddress.toString(), flags.toInt(), dst.rawAddress.toString()) as Int).toCInt()

public actual fun copyfileStateSet(s: CopyfileStateT, flags: UInt, src: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleCopyfileStateSet(s.rawAddress.toString(), flags.toInt(), src.rawAddress.toString()) as Int).toCInt()

public actual fun machErrorString(errorValue: MachErrorT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMachErrorString(errorValue.toInt()) as String).toLong())

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMemsetS(s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()) as Int).toCInt()

public actual fun memsetPattern4(b: MutPtr, pattern4: ConstPtr, len: SizeT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMemsetPattern4(b.rawAddress.toString(), pattern4.rawAddress.toString(), len.toLong().toString())
}

public actual fun memsetPattern8(b: MutPtr, pattern8: ConstPtr, len: SizeT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMemsetPattern8(b.rawAddress.toString(), pattern8.rawAddress.toString(), len.toLong().toString())
}

public actual fun memsetPattern16(b: MutPtr, pattern16: ConstPtr, len: SizeT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMemsetPattern16(b.rawAddress.toString(), pattern16.rawAddress.toString(), len.toLong().toString())
}

public actual fun strtonum(numstr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstrp: MutPtr): CLonglong =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleStrtonum(numstr.rawAddress.toString(), minval.toLong().toString(), maxval.toLong().toString(), errstrp.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun mstats(): Mstats {
    val kmRetLayout = Mstats.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixBsdAppleNapiAddon.libcUnixBsdAppleMstats(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocPrintf(format: ConstPtr, vararg variadicArgs: Long) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMallocPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun mallocZoneCheck(zone: MutPtr): BooleanT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneCheck(zone.rawAddress.toString()) as Int).toCInt()

public actual fun mallocZonePrint(zone: MutPtr, verbose: BooleanT) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZonePrint(zone.rawAddress.toString(), verbose.toInt())
}

public actual fun mallocZoneStatistics(zone: MutPtr, stats: MutPtr) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneStatistics(zone.rawAddress.toString(), stats.rawAddress.toString())
}

public actual fun mallocZoneLog(zone: MutPtr, address: MutPtr) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneLog(zone.rawAddress.toString(), address.rawAddress.toString())
}

public actual fun mallocZonePrintPtrInfo(ptr: MutPtr) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZonePrintPtrInfo(ptr.rawAddress.toString())
}

public actual fun mallocDefaultZone(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMallocDefaultZone() as String).toLong())

public actual fun mallocZoneFromPtr(ptr: ConstPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneFromPtr(ptr.rawAddress.toString()) as String).toLong())

public actual fun mallocZoneMalloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneMalloc(zone.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun mallocZoneValloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneValloc(zone.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun mallocZoneCalloc(zone: MutPtr, numItems: SizeT, size: SizeT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneCalloc(zone.rawAddress.toString(), numItems.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun mallocZoneRealloc(zone: MutPtr, ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneRealloc(zone.rawAddress.toString(), ptr.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun mallocZoneFree(zone: MutPtr, ptr: MutPtr) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleMallocZoneFree(zone.rawAddress.toString(), ptr.rawAddress.toString())
}

public actual fun procListpids(t: UInt, typeinfo: UInt, buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcListpids(t.toInt(), typeinfo.toInt(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procListallpids(buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcListallpids(buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procListpgrppids(pgrpid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcListpgrppids(pgrpid, buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procListchildpids(ppid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcListchildpids(ppid, buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procPidinfo(pid: CInt, flavor: CInt, arg: ULong, buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcPidinfo(pid.toInt(), flavor.toInt(), arg.toLong().toString(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procPidfdinfo(pid: CInt, fd: CInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcPidfdinfo(pid.toInt(), fd.toInt(), flavor.toInt(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procPidfileportinfo(pid: CInt, fileport: UInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcPidfileportinfo(pid.toInt(), fileport.toInt(), flavor.toInt(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procPidpath(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcPidpath(pid.toInt(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procName(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcName(pid.toInt(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procRegionfilename(pid: CInt, address: ULong, buffer: MutPtr, buffersize: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcRegionfilename(pid.toInt(), address.toLong().toString(), buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procKmsgbuf(buffer: MutPtr, buffersize: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcKmsgbuf(buffer.rawAddress.toString(), buffersize.toInt()) as Int).toCInt()

public actual fun procLibversion(major: MutPtr, minor: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcLibversion(major.rawAddress.toString(), minor.rawAddress.toString()) as Int).toCInt()

public actual fun procPidRusage(pid: CInt, flavor: CInt, buffer: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcPidRusage(pid.toInt(), flavor.toInt(), buffer.rawAddress.toString()) as Int).toCInt()

public actual fun procSetNoSmt(): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcSetNoSmt() as Int).toCInt()

public actual fun procSetthreadNoSmt(): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcSetthreadNoSmt() as Int).toCInt()

public actual fun procSetCsm(flags: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcSetCsm(flags.toInt()) as Int).toCInt()

public actual fun procSetthreadCsm(flags: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleProcSetthreadCsm(flags.toInt()) as Int).toCInt()

public actual fun gethostuuid(id: MutPtr, timeout: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGethostuuid(id.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun gethostid(): CLong =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGethostid() as String).toLong().toCLong()

public actual fun sethostid(hostid: CLong) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleSethostid(hostid.toLong().toString())
}

public actual fun cCRandomGenerateBytes(bytes: MutPtr, size: SizeT): CCRNGStatus =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleCCRandomGenerateBytes(bytes.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun nsgetExecutablePath(buf: MutPtr, bufsize: MutPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleNsgetExecutablePath(buf.rawAddress.toString(), bufsize.rawAddress.toString()) as Int).toCInt()

public actual fun nsgetArgv(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleNsgetArgv() as String).toLong())

public actual fun nsgetArgc(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleNsgetArgc() as String).toLong())

public actual fun nsgetEnviron(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleNsgetEnviron() as String).toLong())

public actual fun nsgetProgname(): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleNsgetProgname() as String).toLong())

public actual fun machVmMap(targetTask: VmMapT, address: MutPtr, size: MachVmSizeT, mask: MachVmOffsetT, flags: CInt, obj: MemEntryNamePortT, offset: MemoryObjectOffsetT, copy: BooleanT, curProtection: VmProtT, maxProtection: VmProtT, inheritance: VmInheritT): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMachVmMap(targetTask.toInt(), address.rawAddress.toString(), size.toLong().toString(), mask.toLong().toString(), flags.toInt(), obj.toInt(), offset.toLong().toString(), copy.toInt(), curProtection.toInt(), maxProtection.toInt(), inheritance.toInt()) as Int).toCInt()

public actual fun vmAllocate(targetTask: VmMapT, address: MutPtr, size: VmSizeT, flags: CInt): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleVmAllocate(targetTask.toInt(), address.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun vmDeallocate(targetTask: VmMapT, address: VmAddressT, size: VmSizeT): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleVmDeallocate(targetTask.toInt(), address.toLong().toString(), size.toLong().toString()) as Int).toCInt()

public actual fun hostStatistics64(hostPriv: HostT, flavor: HostFlavorT, hostInfo64Out: HostInfo64T, hostInfo64OutCnt: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleHostStatistics64(hostPriv.toInt(), flavor.toInt(), hostInfo64Out.rawAddress.toString(), hostInfo64OutCnt.rawAddress.toString()) as Int).toCInt()

public actual fun hostProcessorInfo(host: HostT, flavor: ProcessorFlavorT, outProcessorCount: MutPtr, outProcessorInfo: MutPtr, outProcessorInfoCnt: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleHostProcessorInfo(host.toInt(), flavor.toInt(), outProcessorCount.rawAddress.toString(), outProcessorInfo.rawAddress.toString(), outProcessorInfoCnt.rawAddress.toString()) as Int).toCInt()

public actual fun taskForPid(host: MachPortT, pid: PidT, task: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleTaskForPid(host.toInt(), pid, task.rawAddress.toString()) as Int).toCInt()

public actual fun taskInfo(host: MachPortT, flavor: TaskFlavorT, taskInfoOut: TaskInfoT, taskInfoCount: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleTaskInfo(host.toInt(), flavor.toInt(), taskInfoOut.rawAddress.toString(), taskInfoCount.rawAddress.toString()) as Int).toCInt()

public actual fun taskCreate(targetTask: TaskT, ledgers: LedgerArrayT, ledgersCnt: MachMsgTypeNumberT, inheritMemory: BooleanT, childTask: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleTaskCreate(targetTask.toInt(), ledgers.rawAddress.toString(), ledgersCnt.toInt(), inheritMemory.toInt(), childTask.rawAddress.toString()) as Int).toCInt()

public actual fun taskTerminate(targetTask: TaskT): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleTaskTerminate(targetTask.toInt()) as Int).toCInt()

public actual fun taskThreads(targetTask: TaskInspectT, actList: MutPtr, actListCnt: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleTaskThreads(targetTask.toInt(), actList.rawAddress.toString(), actListCnt.rawAddress.toString()) as Int).toCInt()

public actual fun hostStatistics(hostPriv: HostT, flavor: HostFlavorT, hostInfoOut: HostInfoT, hostInfoOutCnt: MutPtr): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleHostStatistics(hostPriv.toInt(), flavor.toInt(), hostInfoOut.rawAddress.toString(), hostInfoOutCnt.rawAddress.toString()) as Int).toCInt()

public actual fun sysdirStartSearchPathEnumeration(dir: SysdirSearchPathDirectoryT, domainMask: SysdirSearchPathDomainMaskT): SysdirSearchPathEnumerationState =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSysdirStartSearchPathEnumeration(dir.toInt(), domainMask.toInt()) as Int).toCUint()

public actual fun sysdirGetNextSearchPathEnumeration(state: SysdirSearchPathEnumerationState, path: MutPtr): SysdirSearchPathEnumerationState =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSysdirGetNextSearchPathEnumeration(state.toInt(), path.rawAddress.toString()) as Int).toCUint()

public actual fun getattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetattrlist(path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()) as Int).toCInt()

public actual fun fgetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFgetattrlist(fd.toInt(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()) as Int).toCInt()

public actual fun getattrlistat(fd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: CUlong): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetattrlistat(fd.toInt(), path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toLong().toString()) as Int).toCInt()

public actual fun setattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSetattrlist(path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()) as Int).toCInt()

public actual fun fsetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFsetattrlist(fd.toInt(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()) as Int).toCInt()

public actual fun setattrlistat(dirFd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleSetattrlistat(dirFd.toInt(), path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()) as Int).toCInt()

public actual fun getattrlistbulk(dirfd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: ULong): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleGetattrlistbulk(dirfd.toInt(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toLong().toString()) as Int).toCInt()

public actual fun mallocSize(ptr: ConstPtr): SizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMallocSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun mallocGoodSize(size: SizeT): SizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMallocGoodSize(size.toLong().toString()) as String).toULong().toUsize()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleDirname(path.rawAddress.toString()) as String).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleBasename(path.rawAddress.toString()) as String).toLong())

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev) as Int).toCInt()

public actual fun freadlink(fd: CInt, buf: MutPtr, size: SizeT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleFreadlink(fd.toInt(), buf.rawAddress.toString(), size.toLong().toString()) as Int).toCInt()

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleExecvP(file.rawAddress.toString(), searchPath.rawAddress.toString(), argv.rawAddress.toString()) as Int).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    unixBsdAppleNapiAddon.libcUnixBsdAppleQsortR(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), arg.rawAddress.toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleClockSettime(clockId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun taskSetInfo(targetTask: TaskT, flavor: TaskFlavorT, taskInfoIn: TaskInfoT, taskInfoInCnt: MachMsgTypeNumberT): KernReturnT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleTaskSetInfo(targetTask.toInt(), flavor.toInt(), taskInfoIn.rawAddress.toString(), taskInfoInCnt.toInt()) as Int).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr((unixBsdAppleNapiAddon.libcUnixBsdAppleIconvOpen(tocode.rawAddress.toString(), fromcode.rawAddress.toString()) as String).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleIconv(cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()) as String).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    (unixBsdAppleNapiAddon.libcUnixBsdAppleIconvClose(cd.rawAddress.toString()) as Int).toCInt()
