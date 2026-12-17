@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixAixThrKill")
private external fun wasiLibcUnixAixThrKill(p0: Int, p1: Int): Int

public actual fun thrKill(id: ThreadT, sig: CInt): CInt =
    wasiLibcUnixAixThrKill(id.toLong().toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixThrSelf")
private external fun wasiLibcUnixAixThrSelf(): Int

public actual fun thrSelf(): ThreadT =
    wasiLibcUnixAixThrSelf().toUInt().toLong().toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAtfork")
private external fun wasiLibcUnixAixPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixAixPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetdetachstate")
private external fun wasiLibcUnixAixPthreadAttrGetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetdetachstate(attr.rawAddress.toInt(), detachstate.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetguardsize")
private external fun wasiLibcUnixAixPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetinheritsched")
private external fun wasiLibcUnixAixPthreadAttrGetinheritsched(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetinheritsched(attr.rawAddress.toInt(), inheritsched.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetschedparam")
private external fun wasiLibcUnixAixPthreadAttrGetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetstackaddr")
private external fun wasiLibcUnixAixPthreadAttrGetstackaddr(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetstackaddr(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetschedpolicy")
private external fun wasiLibcUnixAixPthreadAttrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetschedpolicy(attr.rawAddress.toInt(), policy.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetscope")
private external fun wasiLibcUnixAixPthreadAttrGetscope(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetscope(attr.rawAddress.toInt(), contentionscope.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrGetstack")
private external fun wasiLibcUnixAixPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetguardsize")
private external fun wasiLibcUnixAixPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixAixPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetinheritsched")
private external fun wasiLibcUnixAixPthreadAttrSetinheritsched(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    wasiLibcUnixAixPthreadAttrSetinheritsched(attr.rawAddress.toInt(), inheritsched.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetschedparam")
private external fun wasiLibcUnixAixPthreadAttrSetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixAixPthreadAttrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetschedpolicy")
private external fun wasiLibcUnixAixPthreadAttrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasiLibcUnixAixPthreadAttrSetschedpolicy(attr.rawAddress.toInt(), policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetscope")
private external fun wasiLibcUnixAixPthreadAttrSetscope(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    wasiLibcUnixAixPthreadAttrSetscope(attr.rawAddress.toInt(), contentionscope.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetstack")
private external fun wasiLibcUnixAixPthreadAttrSetstack(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasiLibcUnixAixPthreadAttrSetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadAttrSetstackaddr")
private external fun wasiLibcUnixAixPthreadAttrSetstackaddr(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    wasiLibcUnixAixPthreadAttrSetstackaddr(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierattrDestroy")
private external fun wasiLibcUnixAixPthreadBarrierattrDestroy(p0: Int): Int

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixAixPthreadBarrierattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierattrGetpshared")
private external fun wasiLibcUnixAixPthreadBarrierattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixAixPthreadBarrierattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierattrInit")
private external fun wasiLibcUnixAixPthreadBarrierattrInit(p0: Int): Int

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasiLibcUnixAixPthreadBarrierattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierattrSetpshared")
private external fun wasiLibcUnixAixPthreadBarrierattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixAixPthreadBarrierattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierDestroy")
private external fun wasiLibcUnixAixPthreadBarrierDestroy(p0: Int): Int

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasiLibcUnixAixPthreadBarrierDestroy(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierInit")
private external fun wasiLibcUnixAixPthreadBarrierInit(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasiLibcUnixAixPthreadBarrierInit(barrier.rawAddress.toInt(), attr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadBarrierWait")
private external fun wasiLibcUnixAixPthreadBarrierWait(p0: Int): Int

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasiLibcUnixAixPthreadBarrierWait(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCancel")
private external fun wasiLibcUnixAixPthreadCancel(p0: Int): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcUnixAixPthreadCancel(thread.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCleanupPop")
private external fun wasiLibcUnixAixPthreadCleanupPop(p0: Int)

public actual fun pthreadCleanupPop(execute: CInt) {
    wasiLibcUnixAixPthreadCleanupPop(execute.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCleanupPush")
private external fun wasiLibcUnixAixPthreadCleanupPush(p0: Int, p1: Int)

public actual fun pthreadCleanupPush(routine: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixAixPthreadCleanupPush((routine?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCondattrGetclock")
private external fun wasiLibcUnixAixPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixAixPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCondattrGetpshared")
private external fun wasiLibcUnixAixPthreadCondattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixAixPthreadCondattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCondattrSetclock")
private external fun wasiLibcUnixAixPthreadCondattrSetclock(p0: Int, p1: Long): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixAixPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCondattrSetpshared")
private external fun wasiLibcUnixAixPthreadCondattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixAixPthreadCondattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadCreate")
private external fun wasiLibcUnixAixPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    wasiLibcUnixAixPthreadCreate(thread.rawAddress.toInt(), attr.rawAddress.toInt(), startRoutine.rawAddress.toInt(), arg.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadGetconcurrency")
private external fun wasiLibcUnixAixPthreadGetconcurrency(): Int

public actual fun pthreadGetconcurrency(): CInt =
    wasiLibcUnixAixPthreadGetconcurrency().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadGetcpuclockid")
private external fun wasiLibcUnixAixPthreadGetcpuclockid(p0: Int, p1: Int): Int

public actual fun pthreadGetcpuclockid(threadId: PthreadT, clockId: MutPtr): CInt =
    wasiLibcUnixAixPthreadGetcpuclockid(threadId.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadGetschedparam")
private external fun wasiLibcUnixAixPthreadGetschedparam(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(thread: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixAixPthreadGetschedparam(thread.toInt(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadKill")
private external fun wasiLibcUnixAixPthreadKill(p0: Int, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixAixPthreadKill(thread.toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrGetprioceiling")
private external fun wasiLibcUnixAixPthreadMutexattrGetprioceiling(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetprioceiling(attr: ConstPtr, prioceiling: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexattrGetprioceiling(attr.rawAddress.toInt(), prioceiling.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrGetprotocol")
private external fun wasiLibcUnixAixPthreadMutexattrGetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexattrGetprotocol(attr.rawAddress.toInt(), protocol.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrGetpshared")
private external fun wasiLibcUnixAixPthreadMutexattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrGetrobust")
private external fun wasiLibcUnixAixPthreadMutexattrGetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robust: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexattrGetrobust(attr.rawAddress.toInt(), robust.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrGettype")
private external fun wasiLibcUnixAixPthreadMutexattrGettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGettype(attr: ConstPtr, type: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexattrGettype(attr.rawAddress.toInt(), type.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrSetprioceiling")
private external fun wasiLibcUnixAixPthreadMutexattrSetprioceiling(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetprioceiling(attr: MutPtr, prioceiling: CInt): CInt =
    wasiLibcUnixAixPthreadMutexattrSetprioceiling(attr.rawAddress.toInt(), prioceiling.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrSetprotocol")
private external fun wasiLibcUnixAixPthreadMutexattrSetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    wasiLibcUnixAixPthreadMutexattrSetprotocol(attr.rawAddress.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrSetpshared")
private external fun wasiLibcUnixAixPthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixAixPthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexattrSetrobust")
private external fun wasiLibcUnixAixPthreadMutexattrSetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    wasiLibcUnixAixPthreadMutexattrSetrobust(attr.rawAddress.toInt(), robust.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexConsistent")
private external fun wasiLibcUnixAixPthreadMutexConsistent(p0: Int): Int

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexConsistent(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexGetprioceiling")
private external fun wasiLibcUnixAixPthreadMutexGetprioceiling(p0: Int, p1: Int): Int

public actual fun pthreadMutexGetprioceiling(mutex: ConstPtr, prioceiling: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexGetprioceiling(mutex.rawAddress.toInt(), prioceiling.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexSetprioceiling")
private external fun wasiLibcUnixAixPthreadMutexSetprioceiling(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadMutexSetprioceiling(mutex: MutPtr, prioceiling: CInt, oldCeiling: MutPtr): CInt =
    wasiLibcUnixAixPthreadMutexSetprioceiling(mutex.rawAddress.toInt(), prioceiling.toInt(), oldCeiling.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadMutexTimedlock")
private external fun wasiLibcUnixAixPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(mutex: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixAixPthreadMutexTimedlock(mutex.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadOnce")
private external fun wasiLibcUnixAixPthreadOnce(p0: Int, p1: Int): Int

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr?): CInt =
    wasiLibcUnixAixPthreadOnce(onceControl.rawAddress.toInt(), (initRoutine?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadRwlockattrGetpshared")
private external fun wasiLibcUnixAixPthreadRwlockattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixAixPthreadRwlockattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadRwlockattrSetpshared")
private external fun wasiLibcUnixAixPthreadRwlockattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixAixPthreadRwlockattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadRwlockTimedrdlock")
private external fun wasiLibcUnixAixPthreadRwlockTimedrdlock(p0: Int, p1: Int): Int

public actual fun pthreadRwlockTimedrdlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixAixPthreadRwlockTimedrdlock(rwlock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadRwlockTimedwrlock")
private external fun wasiLibcUnixAixPthreadRwlockTimedwrlock(p0: Int, p1: Int): Int

public actual fun pthreadRwlockTimedwrlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixAixPthreadRwlockTimedwrlock(rwlock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSetcancelstate")
private external fun wasiLibcUnixAixPthreadSetcancelstate(p0: Int, p1: Int): Int

public actual fun pthreadSetcancelstate(state: CInt, oldstate: MutPtr): CInt =
    wasiLibcUnixAixPthreadSetcancelstate(state.toInt(), oldstate.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSetcanceltype")
private external fun wasiLibcUnixAixPthreadSetcanceltype(p0: Int, p1: Int): Int

public actual fun pthreadSetcanceltype(type: CInt, oldtype: MutPtr): CInt =
    wasiLibcUnixAixPthreadSetcanceltype(type.toInt(), oldtype.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSetconcurrency")
private external fun wasiLibcUnixAixPthreadSetconcurrency(p0: Int): Int

public actual fun pthreadSetconcurrency(newLevel: CInt): CInt =
    wasiLibcUnixAixPthreadSetconcurrency(newLevel.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSetschedparam")
private external fun wasiLibcUnixAixPthreadSetschedparam(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(thread: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixAixPthreadSetschedparam(thread.toInt(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSetschedprio")
private external fun wasiLibcUnixAixPthreadSetschedprio(p0: Int, p1: Int): Int

public actual fun pthreadSetschedprio(thread: PthreadT, prio: CInt): CInt =
    wasiLibcUnixAixPthreadSetschedprio(thread.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSigmask")
private external fun wasiLibcUnixAixPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    wasiLibcUnixAixPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSpinDestroy")
private external fun wasiLibcUnixAixPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixAixPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSpinInit")
private external fun wasiLibcUnixAixPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixAixPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSpinLock")
private external fun wasiLibcUnixAixPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixAixPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSpinTrylock")
private external fun wasiLibcUnixAixPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixAixPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadSpinUnlock")
private external fun wasiLibcUnixAixPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixAixPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPthreadTestcancel")
private external fun wasiLibcUnixAixPthreadTestcancel()

public actual fun pthreadTestcancel() {
    wasiLibcUnixAixPthreadTestcancel()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixIconv")
private external fun wasiLibcUnixAixIconv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Long

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasiLibcUnixAixIconv(cd.rawAddress.toInt(), inbuf.rawAddress.toInt(), inbytesleft.rawAddress.toInt(), outbuf.rawAddress.toInt(), outbytesleft.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixIconvClose")
private external fun wasiLibcUnixAixIconvClose(p0: Int): Int

public actual fun iconvClose(cd: IconvT): CInt =
    wasiLibcUnixAixIconvClose(cd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixIconvOpen")
private external fun wasiLibcUnixAixIconvOpen(p0: Int, p1: Int): Int

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasiLibcUnixAixIconvOpen(tocode.rawAddress.toInt(), fromcode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixAcct")
private external fun wasiLibcUnixAixAcct(p0: Int): Int

public actual fun acct(filename: MutPtr): CInt =
    wasiLibcUnixAixAcct(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioCancel")
private external fun wasiLibcUnixAixAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fildes: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixAixAioCancel(fildes.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioError")
private external fun wasiLibcUnixAixAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixAixAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioFsync")
private external fun wasiLibcUnixAixAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixAixAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioRead")
private external fun wasiLibcUnixAixAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixAixAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioReturn")
private external fun wasiLibcUnixAixAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixAixAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioSuspend")
private external fun wasiLibcUnixAixAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixAixAioSuspend(list.rawAddress.toInt(), nent.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixAioWrite")
private external fun wasiLibcUnixAixAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixAixAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixBasename")
private external fun wasiLibcUnixAixBasename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixBind")
private external fun wasiLibcUnixAixBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixAixBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixBrk")
private external fun wasiLibcUnixAixBrk(p0: Int): Int

public actual fun brk(addr: MutPtr): CInt =
    wasiLibcUnixAixBrk(addr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixClearenv")
private external fun wasiLibcUnixAixClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcUnixAixClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixClockGetcpuclockid")
private external fun wasiLibcUnixAixClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixAixClockGetcpuclockid(pid, clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixClockGetres")
private external fun wasiLibcUnixAixClockGetres(p0: Long, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixAixClockGetres(clkId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixClockGettime")
private external fun wasiLibcUnixAixClockGettime(p0: Long, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixAixClockGettime(clkId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixClockNanosleep")
private external fun wasiLibcUnixAixClockNanosleep(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixAixClockNanosleep(clkId.toLong(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixClockSettime")
private external fun wasiLibcUnixAixClockSettime(p0: Long, p1: Int): Int

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixAixClockSettime(clockId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixCreat64")
private external fun wasiLibcUnixAixCreat64(p0: Int, p1: Int): Int

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixAixCreat64(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixCtermid")
private external fun wasiLibcUnixAixCtermid(p0: Int): Int

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixCtermid(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixDirfd")
private external fun wasiLibcUnixAixDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixAixDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixDirname")
private external fun wasiLibcUnixAixDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixDrand48")
private external fun wasiLibcUnixAixDrand48(): Double

public actual fun drand48(): CDouble =
    wasiLibcUnixAixDrand48().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixAixDuplocale")
private external fun wasiLibcUnixAixDuplocale(p0: Int): Int

public actual fun duplocale(arg1: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixAixDuplocale(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixEndgrent")
private external fun wasiLibcUnixAixEndgrent()

public actual fun endgrent() {
    wasiLibcUnixAixEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixEndmntent")
private external fun wasiLibcUnixAixEndmntent(p0: Int): Int

public actual fun endmntent(streamp: MutPtr): CInt =
    wasiLibcUnixAixEndmntent(streamp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixEndpwent")
private external fun wasiLibcUnixAixEndpwent()

public actual fun endpwent() {
    wasiLibcUnixAixEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixEndutent")
private external fun wasiLibcUnixAixEndutent()

public actual fun endutent() {
    wasiLibcUnixAixEndutent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixEndutxent")
private external fun wasiLibcUnixAixEndutxent()

public actual fun endutxent() {
    wasiLibcUnixAixEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixErand48")
private external fun wasiLibcUnixAixErand48(p0: Int): Double

public actual fun erand48(xseed: MutPtr): CDouble =
    wasiLibcUnixAixErand48(xseed.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFaccessat")
private external fun wasiLibcUnixAixFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixAixFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFattach")
private external fun wasiLibcUnixAixFattach(p0: Int, p1: Int): Int

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    wasiLibcUnixAixFattach(fildes.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFdatasync")
private external fun wasiLibcUnixAixFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixAixFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFexecve")
private external fun wasiLibcUnixAixFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixAixFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFfs")
private external fun wasiLibcUnixAixFfs(p0: Int): Int

public actual fun ffs(value: CInt): CInt =
    wasiLibcUnixAixFfs(value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFfsl")
private external fun wasiLibcUnixAixFfsl(p0: Long): Int

public actual fun ffsl(value: CLong): CInt =
    wasiLibcUnixAixFfsl(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFfsll")
private external fun wasiLibcUnixAixFfsll(p0: Long): Int

public actual fun ffsll(value: CLonglong): CInt =
    wasiLibcUnixAixFfsll(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFgetgrent")
private external fun wasiLibcUnixAixFgetgrent(p0: Int): Int

public actual fun fgetgrent(file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixFgetgrent(file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixFgetpos64")
private external fun wasiLibcUnixAixFgetpos64(p0: Int, p1: Int): Int

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcUnixAixFgetpos64(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFgetpwent")
private external fun wasiLibcUnixAixFgetpwent(p0: Int): Int

public actual fun fgetpwent(file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixFgetpwent(file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixFopen64")
private external fun wasiLibcUnixAixFopen64(p0: Int, p1: Int): Int

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixFopen64(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixFreelocale")
private external fun wasiLibcUnixAixFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixAixFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixFreopen64")
private external fun wasiLibcUnixAixFreopen64(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixFreopen64(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixFseeko64")
private external fun wasiLibcUnixAixFseeko64(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    wasiLibcUnixAixFseeko64(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFsetpos64")
private external fun wasiLibcUnixAixFsetpos64(p0: Int, p1: Int): Int

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcUnixAixFsetpos64(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFstat64")
private external fun wasiLibcUnixAixFstat64(p0: Int, p1: Int): Int

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcUnixAixFstat64(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFstatfs")
private external fun wasiLibcUnixAixFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixAixFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFstatfs64")
private external fun wasiLibcUnixAixFstatfs64(p0: Int, p1: Int): Int

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixAixFstatfs64(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFstatvfs64")
private external fun wasiLibcUnixAixFstatvfs64(p0: Int, p1: Int): Int

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixAixFstatvfs64(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFtello64")
private external fun wasiLibcUnixAixFtello64(p0: Int): Long

public actual fun ftello64(stream: MutPtr): Off64T =
    wasiLibcUnixAixFtello64(stream.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFtok")
private external fun wasiLibcUnixAixFtok(p0: Int, p1: Int): Int

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    wasiLibcUnixAixFtok(path.rawAddress.toInt(), id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFtruncate64")
private external fun wasiLibcUnixAixFtruncate64(p0: Int, p1: Long): Int

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    wasiLibcUnixAixFtruncate64(fd.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixFutimens")
private external fun wasiLibcUnixAixFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixAixFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetcontext")
private external fun wasiLibcUnixAixGetcontext(p0: Int): Int

public actual fun getcontext(ucp: MutPtr): CInt =
    wasiLibcUnixAixGetcontext(ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetdomainname")
private external fun wasiLibcUnixAixGetdomainname(p0: Int, p1: Int): Int

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    wasiLibcUnixAixGetdomainname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetdtablesize")
private external fun wasiLibcUnixAixGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixAixGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetgrent")
private external fun wasiLibcUnixAixGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixAixGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetgrgid")
private external fun wasiLibcUnixAixGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixAixGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetgrgidR")
private external fun wasiLibcUnixAixGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixAixGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetgrnam")
private external fun wasiLibcUnixAixGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetgrnamR")
private external fun wasiLibcUnixAixGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixAixGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetgrset")
private external fun wasiLibcUnixAixGetgrset(p0: Int): Int

public actual fun getgrset(user: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetgrset(user.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGethostid")
private external fun wasiLibcUnixAixGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixAixGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetmntent")
private external fun wasiLibcUnixAixGetmntent(p0: Int): Int

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetmntent(stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetnameinfo")
private external fun wasiLibcUnixAixGetnameinfo(p0: Int, p1: Long, p2: Int, p3: Long, p4: Int, p5: Long, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SizeT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasiLibcUnixAixGetnameinfo(sa.rawAddress.toInt(), salen.toLong(), host.rawAddress.toInt(), hostlen.toLong(), serv.rawAddress.toInt(), servlen.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetpagesize")
private external fun wasiLibcUnixAixGetpagesize(): Int

public actual fun getpagesize(): CInt =
    wasiLibcUnixAixGetpagesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetpeereid")
private external fun wasiLibcUnixAixGetpeereid(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasiLibcUnixAixGetpeereid(socket.toInt(), euid.rawAddress.toInt(), egid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetpriority")
private external fun wasiLibcUnixAixGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixAixGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetpwent")
private external fun wasiLibcUnixAixGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixAixGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetpwnamR")
private external fun wasiLibcUnixAixGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixAixGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetpwuidR")
private external fun wasiLibcUnixAixGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixAixGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetrlimit")
private external fun wasiLibcUnixAixGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixAixGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetrlimit64")
private external fun wasiLibcUnixAixGetrlimit64(p0: Int, p1: Int): Int

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixAixGetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGettimeofday")
private external fun wasiLibcUnixAixGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixAixGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetitimer")
private external fun wasiLibcUnixAixGetitimer(p0: Int, p1: Int): Int

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixAixGetitimer(which.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetutent")
private external fun wasiLibcUnixAixGetutent(): Int

public actual fun getutent(): MutPtr =
    MutPtr(wasiLibcUnixAixGetutent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetutid")
private external fun wasiLibcUnixAixGetutid(p0: Int): Int

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetutid(u.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetutline")
private external fun wasiLibcUnixAixGetutline(p0: Int): Int

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetutline(u.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetutxent")
private external fun wasiLibcUnixAixGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixAixGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetutxid")
private external fun wasiLibcUnixAixGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGetutxline")
private external fun wasiLibcUnixAixGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixGlob")
private external fun wasiLibcUnixAixGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixAixGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixGlobfree")
private external fun wasiLibcUnixAixGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixAixGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixHasmntopt")
private external fun wasiLibcUnixAixHasmntopt(p0: Int, p1: Int): Int

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixHasmntopt(mnt.rawAddress.toInt(), opt.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixHcreate")
private external fun wasiLibcUnixAixHcreate(p0: Long): Int

public actual fun hcreate(nelt: SizeT): CInt =
    wasiLibcUnixAixHcreate(nelt.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixHdestroy")
private external fun wasiLibcUnixAixHdestroy()

public actual fun hdestroy() {
    wasiLibcUnixAixHdestroy()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixHsearch")
private external fun wasiLibcUnixAixHsearch(p0: Int, p1: Int): Int

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(wasiLibcUnixAixHsearch(entryAddr.toInt(), action.toInt()).toUInt().toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixIfFreenameindex")
private external fun wasiLibcUnixAixIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixAixIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixIfNameindex")
private external fun wasiLibcUnixAixIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixAixIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixInitgroups")
private external fun wasiLibcUnixAixInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasiLibcUnixAixInitgroups(name.rawAddress.toInt(), basegid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixIoctl")
private external fun wasiLibcUnixAixIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixAixIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixJrand48")
private external fun wasiLibcUnixAixJrand48(p0: Int): Long

public actual fun jrand48(xseed: MutPtr): CLong =
    wasiLibcUnixAixJrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLcong48")
private external fun wasiLibcUnixAixLcong48(p0: Int)

public actual fun lcong48(p: MutPtr) {
    wasiLibcUnixAixLcong48(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixLfind")
private external fun wasiLibcUnixAixLfind(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixAixLfind(key.rawAddress.toInt(), base.rawAddress.toInt(), nelp.rawAddress.toInt(), width.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixLioListio")
private external fun wasiLibcUnixAixLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nent: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixAixLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nent.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLoadquery")
private external fun wasiLibcUnixAixLoadquery(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun loadquery(flags: CInt, buf: MutPtr, buflen: CUint, vararg variadicArgs: Long): CInt =
    wasiLibcUnixAixLoadquery(flags.toInt(), buf.rawAddress.toInt(), buflen.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLparGetInfo")
private external fun wasiLibcUnixAixLparGetInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun lparGetInfo(command: CInt, buf: MutPtr, bufsize: SizeT): CInt =
    wasiLibcUnixAixLparGetInfo(command.toInt(), buf.rawAddress.toInt(), bufsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLparSetResources")
private external fun wasiLibcUnixAixLparSetResources(p0: Int, p1: Int): Int

public actual fun lparSetResources(id: CInt, resource: MutPtr): CInt =
    wasiLibcUnixAixLparSetResources(id.toInt(), resource.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLrand48")
private external fun wasiLibcUnixAixLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcUnixAixLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLsearch")
private external fun wasiLibcUnixAixLsearch(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixAixLsearch(key.rawAddress.toInt(), base.rawAddress.toInt(), nelp.rawAddress.toInt(), width.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixLseek64")
private external fun wasiLibcUnixAixLseek64(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    wasiLibcUnixAixLseek64(fd.toInt(), offset.toLong(), whence.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixLstat64")
private external fun wasiLibcUnixAixLstat64(p0: Int, p1: Int): Int

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixAixLstat64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMadvise")
private external fun wasiLibcUnixAixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: CaddrT, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixAixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMakecontext")
private external fun wasiLibcUnixAixMakecontext(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long)

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    wasiLibcUnixAixMakecontext(ucp.rawAddress.toInt(), func.rawAddress.toInt(), argc.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixMallinfo")
private external fun wasiLibcUnixAixMallinfo(p0: Int)

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixAixMallinfo(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixMallopt")
private external fun wasiLibcUnixAixMallopt(p0: Int, p1: Int): Int

public actual fun mallopt(param: CInt, value: CInt): CInt =
    wasiLibcUnixAixMallopt(param.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMemmem")
private external fun wasiLibcUnixAixMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixAixMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixMemsetS")
private external fun wasiLibcUnixAixMemsetS(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasiLibcUnixAixMemsetS(s.rawAddress.toInt(), smax.toLong(), c.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMincore")
private external fun wasiLibcUnixAixMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixAixMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMkfifoat")
private external fun wasiLibcUnixAixMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixAixMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMknodat")
private external fun wasiLibcUnixAixMknodat(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixAixMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMount")
private external fun wasiLibcUnixAixMount(p0: Int, p1: Int, p2: Int): Int

public actual fun mount(device: ConstPtr, path: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixAixMount(device.rawAddress.toInt(), path.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMprotect")
private external fun wasiLibcUnixAixMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixAixMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqClose")
private external fun wasiLibcUnixAixMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcUnixAixMqClose(mqd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqGetattr")
private external fun wasiLibcUnixAixMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcUnixAixMqGetattr(mqd.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqNotify")
private external fun wasiLibcUnixAixMqNotify(p0: Int, p1: Int): Int

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    wasiLibcUnixAixMqNotify(mqd.toInt(), notification.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqOpen")
private external fun wasiLibcUnixAixMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasiLibcUnixAixMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqReceive")
private external fun wasiLibcUnixAixMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixAixMqReceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqSend")
private external fun wasiLibcUnixAixMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixAixMqSend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqSetattr")
private external fun wasiLibcUnixAixMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcUnixAixMqSetattr(mqd.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqTimedreceive")
private external fun wasiLibcUnixAixMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixAixMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqTimedsend")
private external fun wasiLibcUnixAixMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixAixMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMqUnlink")
private external fun wasiLibcUnixAixMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixAixMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMrand48")
private external fun wasiLibcUnixAixMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcUnixAixMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMsgctl")
private external fun wasiLibcUnixAixMsgctl(p0: Int, p1: Int, p2: Int): Int

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixAixMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMsgget")
private external fun wasiLibcUnixAixMsgget(p0: Int, p1: Int): Int

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasiLibcUnixAixMsgget(key.toInt(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMsgrcv")
private external fun wasiLibcUnixAixMsgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasiLibcUnixAixMsgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMsgsnd")
private external fun wasiLibcUnixAixMsgsnd(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasiLibcUnixAixMsgsnd(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixMsync")
private external fun wasiLibcUnixAixMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixAixMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixNewlocale")
private external fun wasiLibcUnixAixNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixAixNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixNlLanginfo")
private external fun wasiLibcUnixAixNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixAixNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixNlLanginfoL")
private external fun wasiLibcUnixAixNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixAixNlLanginfoL(item.toInt(), loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixNrand48")
private external fun wasiLibcUnixAixNrand48(p0: Int): Long

public actual fun nrand48(xseed: MutPtr): CLong =
    wasiLibcUnixAixNrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixOpen64")
private external fun wasiLibcUnixAixOpen64(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixAixOpen64(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPollsetCreate")
private external fun wasiLibcUnixAixPollsetCreate(p0: Int): Int

public actual fun pollsetCreate(maxfd: CInt): PollsetT =
    wasiLibcUnixAixPollsetCreate(maxfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPollsetCtl")
private external fun wasiLibcUnixAixPollsetCtl(p0: Int, p1: Int, p2: Int): Int

public actual fun pollsetCtl(ps: PollsetT, pollctlArray: MutPtr, arrayLength: CInt): CInt =
    wasiLibcUnixAixPollsetCtl(ps.toInt(), pollctlArray.rawAddress.toInt(), arrayLength.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPollsetDestroy")
private external fun wasiLibcUnixAixPollsetDestroy(p0: Int): Int

public actual fun pollsetDestroy(ps: PollsetT): CInt =
    wasiLibcUnixAixPollsetDestroy(ps.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPollsetPoll")
private external fun wasiLibcUnixAixPollsetPoll(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pollsetPoll(ps: PollsetT, polldataArray: MutPtr, arrayLength: CInt, timeout: CInt): CInt =
    wasiLibcUnixAixPollsetPoll(ps.toInt(), polldataArray.rawAddress.toInt(), arrayLength.toInt(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPollsetQuery")
private external fun wasiLibcUnixAixPollsetQuery(p0: Int, p1: Int): Int

public actual fun pollsetQuery(ps: PollsetT, pollfdQuery: MutPtr): CInt =
    wasiLibcUnixAixPollsetQuery(ps.toInt(), pollfdQuery.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPopen")
private external fun wasiLibcUnixAixPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixFadvise")
private external fun wasiLibcUnixAixPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcUnixAixPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixFadvise64")
private external fun wasiLibcUnixAixPosixFadvise64(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    wasiLibcUnixAixPosixFadvise64(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixFallocate")
private external fun wasiLibcUnixAixPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixAixPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixFallocate64")
private external fun wasiLibcUnixAixPosixFallocate64(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixAixPosixFallocate64(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixMadvise")
private external fun wasiLibcUnixAixPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixAixPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawn")
private external fun wasiLibcUnixAixPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixAixPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixAixPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixAixPosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixAixPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixAixPosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixAixPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixAixPosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixAixPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnFileActionsInit")
private external fun wasiLibcUnixAixPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrDestroy")
private external fun wasiLibcUnixAixPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrGetflags")
private external fun wasiLibcUnixAixPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixAixPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrGetschedparam")
private external fun wasiLibcUnixAixPosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixAixPosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixAixPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixAixPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrInit")
private external fun wasiLibcUnixAixPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrSetflags")
private external fun wasiLibcUnixAixPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixAixPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixAixPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixAixPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrSetschedparam")
private external fun wasiLibcUnixAixPosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixAixPosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixAixPosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixAixPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixAixPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixAixPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPosixSpawnp")
private external fun wasiLibcUnixAixPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixAixPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPread64")
private external fun wasiLibcUnixAixPread64(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    wasiLibcUnixAixPread64(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPreadv")
private external fun wasiLibcUnixAixPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    wasiLibcUnixAixPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPtrace64")
private external fun wasiLibcUnixAixPtrace64(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int): Int

public actual fun ptrace64(request: CInt, id: CLonglong, addr: CLonglong, data: CInt, buff: MutPtr): CInt =
    wasiLibcUnixAixPtrace64(request.toInt(), id.toLong(), addr.toLong(), data.toInt(), buff.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPututline")
private external fun wasiLibcUnixAixPututline(p0: Int): Int

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixPututline(u.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixPututxline")
private external fun wasiLibcUnixAixPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixPwrite64")
private external fun wasiLibcUnixAixPwrite64(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    wasiLibcUnixAixPwrite64(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixPwritev")
private external fun wasiLibcUnixAixPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    wasiLibcUnixAixPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixQuotactl")
private external fun wasiLibcUnixAixQuotactl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun quotactl(cmd: MutPtr, special: CInt, id: CInt, data: CaddrT): CInt =
    wasiLibcUnixAixQuotactl(cmd.rawAddress.toInt(), special.toInt(), id.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRand")
private external fun wasiLibcUnixAixRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixAixRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixReadv")
private external fun wasiLibcUnixAixReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixAixReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRecvfrom")
private external fun wasiLibcUnixAixRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixAixRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRecvmmsg")
private external fun wasiLibcUnixAixRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasiLibcUnixAixRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRecvmsg")
private external fun wasiLibcUnixAixRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(sockfd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixAixRecvmsg(sockfd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRegcomp")
private external fun wasiLibcUnixAixRegcomp(p0: Int, p1: Int, p2: Int): Int

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasiLibcUnixAixRegcomp(preg.rawAddress.toInt(), pattern.rawAddress.toInt(), cflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRegerror")
private external fun wasiLibcUnixAixRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixAixRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRegexec")
private external fun wasiLibcUnixAixRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixAixRegexec(preg.rawAddress.toInt(), input.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixRegfree")
private external fun wasiLibcUnixAixRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixAixRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSbrk")
private external fun wasiLibcUnixAixSbrk(p0: Long): Int

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasiLibcUnixAixSbrk(increment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedGetparam")
private external fun wasiLibcUnixAixSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixAixSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedGetscheduler")
private external fun wasiLibcUnixAixSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixAixSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedGetPriorityMax")
private external fun wasiLibcUnixAixSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixAixSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedGetPriorityMin")
private external fun wasiLibcUnixAixSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixAixSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedRrGetInterval")
private external fun wasiLibcUnixAixSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasiLibcUnixAixSchedRrGetInterval(pid, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedSetparam")
private external fun wasiLibcUnixAixSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixAixSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSchedSetscheduler")
private external fun wasiLibcUnixAixSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixAixSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSctpOptInfo")
private external fun wasiLibcUnixAixSctpOptInfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sctpOptInfo(sd: CInt, id: SctpAssocT, opt: CInt, argSize: MutPtr, size: MutPtr): CInt =
    wasiLibcUnixAixSctpOptInfo(sd.toInt(), id.toInt(), opt.toInt(), argSize.rawAddress.toInt(), size.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSctpPeeloff")
private external fun wasiLibcUnixAixSctpPeeloff(p0: Int, p1: Int): Int

public actual fun sctpPeeloff(s: CInt, id: MutPtr): CInt =
    wasiLibcUnixAixSctpPeeloff(s.toInt(), id.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSeed48")
private external fun wasiLibcUnixAixSeed48(p0: Int): Int

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixSeed48(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixSeekdir")
private external fun wasiLibcUnixAixSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixAixSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemClose")
private external fun wasiLibcUnixAixSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixAixSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemDestroy")
private external fun wasiLibcUnixAixSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixAixSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemGetvalue")
private external fun wasiLibcUnixAixSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixAixSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemInit")
private external fun wasiLibcUnixAixSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixAixSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemOpen")
private external fun wasiLibcUnixAixSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixAixSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemTimedwait")
private external fun wasiLibcUnixAixSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixAixSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemUnlink")
private external fun wasiLibcUnixAixSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixAixSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemctl")
private external fun wasiLibcUnixAixSemctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixAixSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemget")
private external fun wasiLibcUnixAixSemget(p0: Int, p1: Int, p2: Int): Int

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    wasiLibcUnixAixSemget(key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSemop")
private external fun wasiLibcUnixAixSemop(p0: Int, p1: Int, p2: Long): Int

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasiLibcUnixAixSemop(semid.toInt(), sops.rawAddress.toInt(), nsops.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSendFile")
private external fun wasiLibcUnixAixSendFile(p0: Int, p1: Int, p2: Int): Long

public actual fun sendFile(socket: MutPtr, iobuf: MutPtr, flags: CUint): SsizeT =
    wasiLibcUnixAixSendFile(socket.rawAddress.toInt(), iobuf.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSendmmsg")
private external fun wasiLibcUnixAixSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasiLibcUnixAixSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSendmsg")
private external fun wasiLibcUnixAixSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(sockfd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixAixSendmsg(sockfd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetcontext")
private external fun wasiLibcUnixAixSetcontext(p0: Int): Int

public actual fun setcontext(ucp: ConstPtr): CInt =
    wasiLibcUnixAixSetcontext(ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetdomainname")
private external fun wasiLibcUnixAixSetdomainname(p0: Int, p1: Int): Int

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixAixSetdomainname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetgroups")
private external fun wasiLibcUnixAixSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasiLibcUnixAixSetgroups(ngroups.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetgrent")
private external fun wasiLibcUnixAixSetgrent()

public actual fun setgrent() {
    wasiLibcUnixAixSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSethostid")
private external fun wasiLibcUnixAixSethostid(p0: Int): Int

public actual fun sethostid(hostid: CInt): CInt =
    wasiLibcUnixAixSethostid(hostid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSethostname")
private external fun wasiLibcUnixAixSethostname(p0: Int, p1: Int): Int

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixAixSethostname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetmntent")
private external fun wasiLibcUnixAixSetmntent(p0: Int, p1: Int): Int

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixSetmntent(filename.rawAddress.toInt(), ty.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetpriority")
private external fun wasiLibcUnixAixSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    wasiLibcUnixAixSetpriority(which.toInt(), who.toInt(), priority.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetpwent")
private external fun wasiLibcUnixAixSetpwent()

public actual fun setpwent() {
    wasiLibcUnixAixSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetrlimit")
private external fun wasiLibcUnixAixSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixAixSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetrlimit64")
private external fun wasiLibcUnixAixSetrlimit64(p0: Int, p1: Int): Int

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixAixSetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSettimeofday")
private external fun wasiLibcUnixAixSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixAixSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetitimer")
private external fun wasiLibcUnixAixSetitimer(p0: Int, p1: Int, p2: Int): Int

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixAixSetitimer(which.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetutent")
private external fun wasiLibcUnixAixSetutent()

public actual fun setutent() {
    wasiLibcUnixAixSetutent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSetutxent")
private external fun wasiLibcUnixAixSetutxent()

public actual fun setutxent() {
    wasiLibcUnixAixSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSigaltstack")
private external fun wasiLibcUnixAixSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixAixSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSigsuspend")
private external fun wasiLibcUnixAixSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixAixSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSigtimedwait")
private external fun wasiLibcUnixAixSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixAixSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSigwait")
private external fun wasiLibcUnixAixSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixAixSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSigwaitinfo")
private external fun wasiLibcUnixAixSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixAixSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixShmat")
private external fun wasiLibcUnixAixShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixAixShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixShmdt")
private external fun wasiLibcUnixAixShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixAixShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixShmctl")
private external fun wasiLibcUnixAixShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixAixShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixShmget")
private external fun wasiLibcUnixAixShmget(p0: Int, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixAixShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixShmOpen")
private external fun wasiLibcUnixAixShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixAixShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixShmUnlink")
private external fun wasiLibcUnixAixShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixAixShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSplice")
private external fun wasiLibcUnixAixSplice(p0: Int, p1: Int, p2: Int): Int

public actual fun splice(socket1: CInt, socket2: CInt, flags: CInt): CInt =
    wasiLibcUnixAixSplice(socket1.toInt(), socket2.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSrand")
private external fun wasiLibcUnixAixSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixAixSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixSrand48")
private external fun wasiLibcUnixAixSrand48(p0: Long)

public actual fun srand48(seed: CLong) {
    wasiLibcUnixAixSrand48(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixStat64")
private external fun wasiLibcUnixAixStat64(p0: Int, p1: Int): Int

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixAixStat64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStat64at")
private external fun wasiLibcUnixAixStat64at(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun stat64at(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcUnixAixStat64at(dirfd.toInt(), path.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStatfs")
private external fun wasiLibcUnixAixStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixAixStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStatfs64")
private external fun wasiLibcUnixAixStatfs64(p0: Int, p1: Int): Int

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixAixStatfs64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStatvfs64")
private external fun wasiLibcUnixAixStatvfs64(p0: Int, p1: Int): Int

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixAixStatvfs64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStatx")
private external fun wasiLibcUnixAixStatx(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun statx(path: ConstPtr, buf: MutPtr, length: CInt, command: CInt): CInt =
    wasiLibcUnixAixStatx(path.rawAddress.toInt(), buf.rawAddress.toInt(), length.toInt(), command.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStrcasecmpL")
private external fun wasiLibcUnixAixStrcasecmpL(p0: Int, p1: Int, p2: Int): Int

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    wasiLibcUnixAixStrcasecmpL(string1.rawAddress.toInt(), string2.rawAddress.toInt(), locale.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStrerrorR")
private external fun wasiLibcUnixAixStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixAixStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStrftime")
private external fun wasiLibcUnixAixStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    wasiLibcUnixAixStrftime(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), arg4.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStrncasecmpL")
private external fun wasiLibcUnixAixStrncasecmpL(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    wasiLibcUnixAixStrncasecmpL(string1.rawAddress.toInt(), string2.rawAddress.toInt(), length.toLong(), locale.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixStrptime")
private external fun wasiLibcUnixAixStrptime(p0: Int, p1: Int, p2: Int): Int

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixAixStrptime(s.rawAddress.toInt(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixStrsep")
private external fun wasiLibcUnixAixStrsep(p0: Int, p1: Int): Int

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixAixStrsep(string.rawAddress.toInt(), delim.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixSwapcontext")
private external fun wasiLibcUnixAixSwapcontext(p0: Int, p1: Int): Int

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    wasiLibcUnixAixSwapcontext(uocp.rawAddress.toInt(), ucp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSwapoff")
private external fun wasiLibcUnixAixSwapoff(p0: Int): Int

public actual fun swapoff(path: ConstPtr): CInt =
    wasiLibcUnixAixSwapoff(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSwapon")
private external fun wasiLibcUnixAixSwapon(p0: Int): Int

public actual fun swapon(path: ConstPtr): CInt =
    wasiLibcUnixAixSwapon(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixSync")
private external fun wasiLibcUnixAixSync()

public actual fun sync() {
    wasiLibcUnixAixSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixTelldir")
private external fun wasiLibcUnixAixTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixAixTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixAixTimerCreate")
private external fun wasiLibcUnixAixTimerCreate(p0: Long, p1: Int, p2: Int): Int

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixAixTimerCreate(clockid.toLong(), sevp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixTimerDelete")
private external fun wasiLibcUnixAixTimerDelete(p0: Long): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixAixTimerDelete(timerid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixTimerGetoverrun")
private external fun wasiLibcUnixAixTimerGetoverrun(p0: Long): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixAixTimerGetoverrun(timerid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixTimerGettime")
private external fun wasiLibcUnixAixTimerGettime(p0: Long, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    wasiLibcUnixAixTimerGettime(timerid.toLong(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixTimerSettime")
private external fun wasiLibcUnixAixTimerSettime(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixAixTimerSettime(timerid.toLong(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixTruncate64")
private external fun wasiLibcUnixAixTruncate64(p0: Int, p1: Long): Int

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    wasiLibcUnixAixTruncate64(path.rawAddress.toInt(), length.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixUname")
private external fun wasiLibcUnixAixUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixAixUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixUpdwtmp")
private external fun wasiLibcUnixAixUpdwtmp(p0: Int, p1: Int)

public actual fun updwtmp(file: ConstPtr, u: ConstPtr) {
    wasiLibcUnixAixUpdwtmp(file.rawAddress.toInt(), u.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixAixUselocale")
private external fun wasiLibcUnixAixUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixAixUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixAixUtmpname")
private external fun wasiLibcUnixAixUtmpname(p0: Int): Int

public actual fun utmpname(file: ConstPtr): CInt =
    wasiLibcUnixAixUtmpname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixUtimensat")
private external fun wasiLibcUnixAixUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixAixUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixWait4")
private external fun wasiLibcUnixAixWait4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasiLibcUnixAixWait4(pid, status.rawAddress.toInt(), options.toInt(), rusage.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixAixWaitid")
private external fun wasiLibcUnixAixWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixAixWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixAixWritev")
private external fun wasiLibcUnixAixWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixAixWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixAixErrno")
private external fun wasiLibcUnixAixErrno(): Int

public actual fun errno(): MutPtr =
    MutPtr(wasiLibcUnixAixErrno().toUInt().toLong())
