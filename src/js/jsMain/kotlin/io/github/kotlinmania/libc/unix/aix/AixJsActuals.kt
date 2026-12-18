@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.aix

import io.github.kotlinmania.libc.*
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
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixAixNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun thrKill(id: ThreadT, sig: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixThrKill(id.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun thrSelf(): ThreadT =
    (unixAixNapiAddon.libcUnixAixThrSelf() as String).toLong().toCUint()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetdetachstate(attr.rawAddress.toString(), detachstate.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetinheritsched(attr.rawAddress.toString(), inheritsched.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetstackaddr(attr.rawAddress.toString(), stackaddr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetschedpolicy(attr.rawAddress.toString(), policy.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetscope(attr.rawAddress.toString(), contentionscope.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetinheritsched(attr.rawAddress.toString(), inheritsched.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetschedpolicy(attr.rawAddress.toString(), policy.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetscope(attr.rawAddress.toString(), contentionscope.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadAttrSetstackaddr(attr.rawAddress.toString(), stackaddr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierDestroy(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierInit(barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadBarrierWait(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadCancel(thread.toInt()) as Int).toCInt()

public actual fun pthreadCleanupPop(execute: CInt) {
    unixAixNapiAddon.libcUnixAixPthreadCleanupPop(execute.toInt())
}

public actual fun pthreadCleanupPush(routine: CFnPtr?, arg: MutPtr) {
    unixAixNapiAddon.libcUnixAixPthreadCleanupPush((routine?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadCondattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toLong().toString()) as Int).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadCondattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadCreate(thread.rawAddress.toString(), attr.rawAddress.toString(), startRoutine.rawAddress.toString(), arg.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetconcurrency(): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadGetconcurrency() as Int).toCInt()

public actual fun pthreadGetcpuclockid(threadId: PthreadT, clockId: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadGetcpuclockid(threadId.toInt(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetschedparam(thread: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadGetschedparam(thread.toInt(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadKill(thread.toInt(), sig.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrGetprioceiling(attr: ConstPtr, prioceiling: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrGetprioceiling(attr.rawAddress.toString(), prioceiling.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrGetprotocol(attr.rawAddress.toString(), protocol.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robust: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrGetrobust(attr.rawAddress.toString(), robust.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, type: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrGettype(attr.rawAddress.toString(), type.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetprioceiling(attr: MutPtr, prioceiling: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrSetprioceiling(attr.rawAddress.toString(), prioceiling.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrSetprotocol(attr.rawAddress.toString(), protocol.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexattrSetrobust(attr.rawAddress.toString(), robust.toInt()) as Int).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexConsistent(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexGetprioceiling(mutex: ConstPtr, prioceiling: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexGetprioceiling(mutex.rawAddress.toString(), prioceiling.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexSetprioceiling(mutex: MutPtr, prioceiling: CInt, oldCeiling: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexSetprioceiling(mutex.rawAddress.toString(), prioceiling.toInt(), oldCeiling.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(mutex: MutPtr, abstime: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadMutexTimedlock(mutex.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr?): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadOnce(onceControl.rawAddress.toString(), (initRoutine?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadRwlockattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadRwlockattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadRwlockTimedrdlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadRwlockTimedrdlock(rwlock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockTimedwrlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadRwlockTimedwrlock(rwlock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetcancelstate(state: CInt, oldstate: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSetcancelstate(state.toInt(), oldstate.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetcanceltype(type: CInt, oldtype: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSetcanceltype(type.toInt(), oldtype.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetconcurrency(newLevel: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSetconcurrency(newLevel.toInt()) as Int).toCInt()

public actual fun pthreadSetschedparam(thread: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSetschedparam(thread.toInt(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedprio(thread: PthreadT, prio: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSetschedprio(thread.toInt(), prio.toInt()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSigmask(how.toInt(), set.rawAddress.toString(), oset.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadTestcancel() {
    unixAixNapiAddon.libcUnixAixPthreadTestcancel()
}

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    (unixAixNapiAddon.libcUnixAixIconv(cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()) as String).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    (unixAixNapiAddon.libcUnixAixIconvClose(cd.rawAddress.toString()) as Int).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr((unixAixNapiAddon.libcUnixAixIconvOpen(tocode.rawAddress.toString(), fromcode.rawAddress.toString()) as String).toLong())

public actual fun acct(filename: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAcct(filename.rawAddress.toString()) as Int).toCInt()

public actual fun aioCancel(fildes: CInt, aiocbp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAioCancel(fildes.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixAixNapiAddon.libcUnixAixAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAioSuspend(list.rawAddress.toString(), nent.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixBasename(path.rawAddress.toString()) as String).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixAixNapiAddon.libcUnixAixBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixBrk(addr.rawAddress.toString()) as Int).toCInt()

public actual fun clearenv(): CInt =
    (unixAixNapiAddon.libcUnixAixClearenv() as Int).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixClockGetcpuclockid(pid, clkId.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixClockGetres(clkId.toLong().toString(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixClockGettime(clkId.toLong().toString(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixClockNanosleep(clkId.toLong().toString(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixClockSettime(clockId.toLong().toString(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    (unixAixNapiAddon.libcUnixAixCreat64(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixCtermid(s.rawAddress.toString()) as String).toLong())

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixDirname(path.rawAddress.toString()) as String).toLong())

public actual fun drand48(): CDouble =
    (unixAixNapiAddon.libcUnixAixDrand48() as Double).toCDouble()

public actual fun duplocale(arg1: LocaleT): LocaleT =
    MutPtr((unixAixNapiAddon.libcUnixAixDuplocale(arg1.rawAddress.toString()) as String).toLong())

public actual fun endgrent() {
    unixAixNapiAddon.libcUnixAixEndgrent()
}

public actual fun endmntent(streamp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixEndmntent(streamp.rawAddress.toString()) as Int).toCInt()

public actual fun endpwent() {
    unixAixNapiAddon.libcUnixAixEndpwent()
}

public actual fun endutent() {
    unixAixNapiAddon.libcUnixAixEndutent()
}

public actual fun endutxent() {
    unixAixNapiAddon.libcUnixAixEndutxent()
}

public actual fun erand48(xseed: MutPtr): CDouble =
    (unixAixNapiAddon.libcUnixAixErand48(xseed.rawAddress.toString()) as Double).toCDouble()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFattach(fildes.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixFdatasync(fd.toInt()) as Int).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun ffs(value: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixFfs(value.toInt()) as Int).toCInt()

public actual fun ffsl(value: CLong): CInt =
    (unixAixNapiAddon.libcUnixAixFfsl(value.toLong().toString()) as Int).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    (unixAixNapiAddon.libcUnixAixFfsll(value.toLong().toString()) as Int).toCInt()

public actual fun fgetgrent(file: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixFgetgrent(file.rawAddress.toString()) as String).toLong())

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFgetpos64(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun fgetpwent(file: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixFgetpwent(file.rawAddress.toString()) as String).toLong())

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixFopen64(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixAixNapiAddon.libcUnixAixFreelocale(loc.rawAddress.toString())
}

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixFreopen64(filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()) as String).toLong())

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixFseeko64(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFsetpos64(stream.rawAddress.toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFstat64(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFstatfs64(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFstatvfs64(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    (unixAixNapiAddon.libcUnixAixFtello64(stream.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    (unixAixNapiAddon.libcUnixAixFtok(path.rawAddress.toString(), id.toInt()) as Int).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    (unixAixNapiAddon.libcUnixAixFtruncate64(fd.toInt(), length.toLong().toString()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun getcontext(ucp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetcontext(ucp.rawAddress.toString()) as Int).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixGetdomainname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (unixAixNapiAddon.libcUnixAixGetdtablesize() as Int).toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetgrent() as String).toLong())

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrset(user: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetgrset(user.rawAddress.toString()) as String).toLong())

public actual fun gethostid(): CLong =
    (unixAixNapiAddon.libcUnixAixGethostid() as String).toLong().toCLong()

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetmntent(stream.rawAddress.toString()) as String).toLong())

public actual fun getnameinfo(sa: ConstPtr, salen: SizeT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixGetnameinfo(sa.rawAddress.toString(), salen.toLong().toString(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun getpagesize(): CInt =
    (unixAixNapiAddon.libcUnixAixGetpagesize() as Int).toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetpeereid(socket.toInt(), euid.rawAddress.toString(), egid.rawAddress.toString()) as Int).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixAixNapiAddon.libcUnixAixGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetpwent() as String).toLong())

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGetitimer(which.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun getutent(): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetutent() as String).toLong())

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetutid(u.rawAddress.toString()) as String).toLong())

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetutline(u.rawAddress.toString()) as String).toLong())

public actual fun getutxent(): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixGlob(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree(pglob: MutPtr) {
    unixAixNapiAddon.libcUnixAixGlobfree(pglob.rawAddress.toString())
}

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixHasmntopt(mnt.rawAddress.toString(), opt.rawAddress.toString()) as String).toLong())

public actual fun hcreate(nelt: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixHcreate(nelt.toLong().toString()) as Int).toCInt()

public actual fun hdestroy() {
    unixAixNapiAddon.libcUnixAixHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr((unixAixNapiAddon.libcUnixAixHsearch(entryAddr.toString(), action.toInt()) as String).toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixAixNapiAddon.libcUnixAixIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixIfNameindex() as String).toLong())

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    (unixAixNapiAddon.libcUnixAixInitgroups(name.rawAddress.toString(), basegid.toInt()) as Int).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    (unixAixNapiAddon.libcUnixAixIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun jrand48(xseed: MutPtr): CLong =
    (unixAixNapiAddon.libcUnixAixJrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun lcong48(p: MutPtr) {
    unixAixNapiAddon.libcUnixAixLcong48(p.rawAddress.toString())
}

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixLfind(key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nent: CInt, sevp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nent.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun loadquery(flags: CInt, buf: MutPtr, buflen: CUint, vararg variadicArgs: Long): CInt =
    (unixAixNapiAddon.libcUnixAixLoadquery(flags.toInt(), buf.rawAddress.toString(), buflen.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun lparGetInfo(command: CInt, buf: MutPtr, bufsize: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixLparGetInfo(command.toInt(), buf.rawAddress.toString(), bufsize.toLong().toString()) as Int).toCInt()

public actual fun lparSetResources(id: CInt, resource: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixLparSetResources(id.toInt(), resource.rawAddress.toString()) as Int).toCInt()

public actual fun lrand48(): CLong =
    (unixAixNapiAddon.libcUnixAixLrand48() as String).toLong().toCLong()

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixLsearch(key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    (unixAixNapiAddon.libcUnixAixLseek64(fd.toInt(), offset.toLong().toString(), whence.toInt()) as String).toLong().toCLonglong()

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixLstat64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun madvise(addr: CaddrT, len: SizeT, advice: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    unixAixNapiAddon.libcUnixAixMakecontext(ucp.rawAddress.toString(), func.rawAddress.toString(), argc.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixAixNapiAddon.libcUnixAixMallinfo(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallopt(param: CInt, value: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMallopt(param.toInt(), value.toInt()) as Int).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixMemsetS(s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()) as Int).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    (unixAixNapiAddon.libcUnixAixMkfifoat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixAixNapiAddon.libcUnixAixMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()) as Int).toCInt()

public actual fun mount(device: ConstPtr, path: ConstPtr, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMount(device.rawAddress.toString(), path.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    (unixAixNapiAddon.libcUnixAixMqClose(mqd.toInt()) as Int).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMqGetattr(mqd.toInt(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMqNotify(mqd.toInt(), notification.rawAddress.toString()) as Int).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    (unixAixNapiAddon.libcUnixAixMqOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (unixAixNapiAddon.libcUnixAixMqReceive(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (unixAixNapiAddon.libcUnixAixMqSend(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMqSetattr(mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()) as Int).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (unixAixNapiAddon.libcUnixAixMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMqUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun mrand48(): CLong =
    (unixAixNapiAddon.libcUnixAixMrand48() as String).toLong().toCLong()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMsgget(key.toInt(), msgflg.toInt()) as Int).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    (unixAixNapiAddon.libcUnixAixMsgrcv(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()) as String).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMsgsnd(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixAixNapiAddon.libcUnixAixNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixNlLanginfo(item.toInt()) as String).toLong())

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixNlLanginfoL(item.toInt(), loc.rawAddress.toString()) as String).toLong())

public actual fun nrand48(xseed: MutPtr): CLong =
    (unixAixNapiAddon.libcUnixAixNrand48(xseed.rawAddress.toString()) as String).toLong().toCLong()

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixAixNapiAddon.libcUnixAixOpen64(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun pollsetCreate(maxfd: CInt): PollsetT =
    (unixAixNapiAddon.libcUnixAixPollsetCreate(maxfd.toInt()) as Int).toCInt()

public actual fun pollsetCtl(ps: PollsetT, pollctlArray: MutPtr, arrayLength: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPollsetCtl(ps.toInt(), pollctlArray.rawAddress.toString(), arrayLength.toInt()) as Int).toCInt()

public actual fun pollsetDestroy(ps: PollsetT): CInt =
    (unixAixNapiAddon.libcUnixAixPollsetDestroy(ps.toInt()) as Int).toCInt()

public actual fun pollsetPoll(ps: PollsetT, polldataArray: MutPtr, arrayLength: CInt, timeout: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPollsetPoll(ps.toInt(), polldataArray.rawAddress.toString(), arrayLength.toInt(), timeout.toInt()) as Int).toCInt()

public actual fun pollsetQuery(ps: PollsetT, pollfdQuery: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPollsetQuery(ps.toInt(), pollfdQuery.rawAddress.toString()) as Int).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPosixFadvise(fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()) as Int).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPosixFadvise64(fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()) as Int).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixAixNapiAddon.libcUnixAixPosixFallocate(fd.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    (unixAixNapiAddon.libcUnixAixPosixFallocate64(fd.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPosixMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawn(pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnFileActionsAddclose(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnFileActionsAdddup2(actions.rawAddress.toString(), fd.toInt(), newfd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnFileActionsAddopen(actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnFileActionsDestroy(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnFileActionsInit(actions.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrGetflags(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrGetpgroup(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrGetschedpolicy(attr.rawAddress.toString(), flags.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrGetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrGetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrSetflags(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrSetpgroup(attr.rawAddress.toString(), flags) as Int).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrSetschedpolicy(attr.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrSetsigdefault(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnattrSetsigmask(attr.rawAddress.toString(), default.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPosixSpawnp(pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    (unixAixNapiAddon.libcUnixAixPread64(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    (unixAixNapiAddon.libcUnixAixPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun ptrace64(request: CInt, id: CLonglong, addr: CLonglong, data: CInt, buff: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixPtrace64(request.toInt(), id.toLong().toString(), addr.toLong().toString(), data.toInt(), buff.rawAddress.toString()) as Int).toCInt()

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixPututline(u.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    (unixAixNapiAddon.libcUnixAixPwrite64(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    (unixAixNapiAddon.libcUnixAixPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun quotactl(cmd: MutPtr, special: CInt, id: CInt, data: CaddrT): CInt =
    (unixAixNapiAddon.libcUnixAixQuotactl(cmd.rawAddress.toString(), special.toInt(), id.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun rand(): CInt =
    (unixAixNapiAddon.libcUnixAixRand() as Int).toCInt()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixAixNapiAddon.libcUnixAixReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (unixAixNapiAddon.libcUnixAixRecvfrom(socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun recvmsg(sockfd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixAixNapiAddon.libcUnixAixRecvmsg(sockfd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixRegcomp(preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()) as Int).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixAixNapiAddon.libcUnixAixRegerror(errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong().toUsize()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixRegexec(preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()) as Int).toCInt()

public actual fun regfree(preg: MutPtr) {
    unixAixNapiAddon.libcUnixAixRegfree(preg.rawAddress.toString())
}

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixSbrk(increment.toLong().toString()) as String).toLong())

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSchedGetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixAixNapiAddon.libcUnixAixSchedGetscheduler(pid) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSchedRrGetInterval(pid, tp.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSchedSetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun sctpOptInfo(sd: CInt, id: SctpAssocT, opt: CInt, argSize: MutPtr, size: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSctpOptInfo(sd.toInt(), id.toInt(), opt.toInt(), argSize.rawAddress.toString(), size.rawAddress.toString()) as Int).toCInt()

public actual fun sctpPeeloff(s: CInt, id: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSctpPeeloff(s.toInt(), id.rawAddress.toString()) as Int).toCInt()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixSeed48(xseed.rawAddress.toString()) as String).toLong())

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixAixNapiAddon.libcUnixAixSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun semClose(sem: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixAixNapiAddon.libcUnixAixSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (unixAixNapiAddon.libcUnixAixSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSemget(key.toInt(), nsems.toInt(), semflag.toInt()) as Int).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixSemop(semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()) as Int).toCInt()

public actual fun sendFile(socket: MutPtr, iobuf: MutPtr, flags: CUint): SsizeT =
    (unixAixNapiAddon.libcUnixAixSendFile(socket.rawAddress.toString(), iobuf.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSendmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun sendmsg(sockfd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixAixNapiAddon.libcUnixAixSendmsg(sockfd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun setcontext(ucp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSetcontext(ucp.rawAddress.toString()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSetdomainname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSetgroups(ngroups.toInt(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun setgrent() {
    unixAixNapiAddon.libcUnixAixSetgrent()
}

public actual fun sethostid(hostid: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSethostid(hostid.toInt()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSethostname(name.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixSetmntent(filename.rawAddress.toString(), ty.rawAddress.toString()) as String).toLong())

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSetpriority(which.toInt(), who.toInt(), priority.toInt()) as Int).toCInt()

public actual fun setpwent() {
    unixAixNapiAddon.libcUnixAixSetpwent()
}

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSetitimer(which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun setutent() {
    unixAixNapiAddon.libcUnixAixSetutent()
}

public actual fun setutxent() {
    unixAixNapiAddon.libcUnixAixSetutxent()
}

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixShmget(key.toInt(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    (unixAixNapiAddon.libcUnixAixShmOpen(name.rawAddress.toString(), oflag.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixShmUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun splice(socket1: CInt, socket2: CInt, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixSplice(socket1.toInt(), socket2.toInt(), flags.toInt()) as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixAixNapiAddon.libcUnixAixSrand(seed.toInt())
}

public actual fun srand48(seed: CLong) {
    unixAixNapiAddon.libcUnixAixSrand48(seed.toLong().toString())
}

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixStat64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun stat64at(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixStat64at(dirfd.toInt(), path.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixStatfs64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixStatvfs64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statx(path: ConstPtr, buf: MutPtr, length: CInt, command: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixStatx(path.rawAddress.toString(), buf.rawAddress.toString(), length.toInt(), command.toInt()) as Int).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    (unixAixNapiAddon.libcUnixAixStrcasecmpL(string1.rawAddress.toString(), string2.rawAddress.toString(), locale.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixAixNapiAddon.libcUnixAixStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    (unixAixNapiAddon.libcUnixAixStrftime(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    (unixAixNapiAddon.libcUnixAixStrncasecmpL(string1.rawAddress.toString(), string2.rawAddress.toString(), length.toLong().toString(), locale.rawAddress.toString()) as Int).toCInt()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixStrptime(s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toLong())

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixStrsep(string.rawAddress.toString(), delim.rawAddress.toString()) as String).toLong())

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSwapcontext(uocp.rawAddress.toString(), ucp.rawAddress.toString()) as Int).toCInt()

public actual fun swapoff(path: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSwapoff(path.rawAddress.toString()) as Int).toCInt()

public actual fun swapon(path: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixSwapon(path.rawAddress.toString()) as Int).toCInt()

public actual fun sync() {
    unixAixNapiAddon.libcUnixAixSync()
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixAixNapiAddon.libcUnixAixTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixTimerCreate(clockid.toLong().toString(), sevp.rawAddress.toString(), timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixAixNapiAddon.libcUnixAixTimerDelete(timerid.toLong().toString()) as Int).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixAixNapiAddon.libcUnixAixTimerGetoverrun(timerid.toLong().toString()) as Int).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixTimerGettime(timerid.toLong().toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixTimerSettime(timerid.toLong().toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    (unixAixNapiAddon.libcUnixAixTruncate64(path.rawAddress.toString(), length.toLong().toString()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (unixAixNapiAddon.libcUnixAixUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun updwtmp(file: ConstPtr, u: ConstPtr) {
    unixAixNapiAddon.libcUnixAixUpdwtmp(file.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixAixNapiAddon.libcUnixAixUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun utmpname(file: ConstPtr): CInt =
    (unixAixNapiAddon.libcUnixAixUtmpname(file.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    (unixAixNapiAddon.libcUnixAixWait4(pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString()) as Int)

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixAixNapiAddon.libcUnixAixWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixAixNapiAddon.libcUnixAixWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun errno(): MutPtr =
    MutPtr((unixAixNapiAddon.libcUnixAixErrno() as String).toLong())
