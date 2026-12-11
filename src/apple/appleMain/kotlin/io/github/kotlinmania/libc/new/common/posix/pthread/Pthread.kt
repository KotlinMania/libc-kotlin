// port-lint: source new/common/posix/pthread.rs
package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.apple.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `pthread.h`
//
// <https://pubs.opengroup.org/onlinepubs/9699919799/basedefs/pthread.h.html>

public fun interface PthreadAtforkPrepareCallback {
    public operator fun invoke()
}

public fun interface PthreadCreateFCallback {
    public operator fun invoke(arg0: MutPtr): MutPtr
}

public fun pthreadAtfork(prepare: PthreadAtforkPrepareCallback?, parent: PthreadAtforkPrepareCallback?, child: PthreadAtforkPrepareCallback?): CInt = externPthreadAtfork(prepare, parent, child)

public fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt = externPthreadAttrGetguardsize(attr, guardsize)

public fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt = externPthreadAttrGetinheritsched(attr, inheritsched)

public fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt = externPthreadAttrGetschedparam(attr, param)

public fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt = externPthreadAttrGetschedpolicy(attr, policy)

public fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt = externPthreadAttrGetstack(attr, stackaddr, stacksize)

public fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt = externPthreadAttrSetguardsize(attr, guardsize)

public fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt = externPthreadAttrSetinheritsched(attr, inheritsched)

public fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt = externPthreadAttrSetschedparam(attr, param)

public fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt = externPthreadAttrSetschedpolicy(attr, policy)

public fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt = externPthreadAttrSetstack(attr, stackaddr, stacksize)

public fun pthreadBarrierDestroy(barrier: MutPtr): CInt = externPthreadBarrierDestroy(barrier)

public fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt = externPthreadBarrierInit(barrier, attr, count)

public fun pthreadBarrierWait(barrier: MutPtr): CInt = externPthreadBarrierWait(barrier)

public fun pthreadBarrierattrDestroy(attr: MutPtr): CInt = externPthreadBarrierattrDestroy(attr)

public fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt = externPthreadBarrierattrGetpshared(attr, shared)

public fun pthreadBarrierattrInit(attr: MutPtr): CInt = externPthreadBarrierattrInit(attr)

public fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt = externPthreadBarrierattrSetpshared(attr, shared)

public fun pthreadCancel(thread: PthreadT): CInt = externPthreadCancel(thread)

public fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt = externPthreadCondattrGetclock(attr, clockId)

public fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt = externPthreadCondattrGetpshared(attr, pshared)

public fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt = externPthreadCondattrSetclock(attr, clockId)

public fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt = externPthreadCondattrSetpshared(attr, pshared)

public fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: PthreadCreateFCallback, value: MutPtr): CInt = externPthreadCreate(native, attr, f, value)

public fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt = externPthreadGetcpuclockid(thread, clkId)

public fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt = externPthreadGetschedparam(native, policy, param)

// Note(reorg): In recent POSIX versions, this is a signal.h function and not required
// in pthread.
public fun pthreadKill(thread: PthreadT, sig: CInt): CInt = externPthreadKill(thread, sig)

public fun pthreadMutexConsistent(mutex: MutPtr): CInt = externPthreadMutexConsistent(mutex)

public fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt = externPthreadMutexTimedlock(lock, abstime)

public fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt = externPthreadMutexattrGetprotocol(attr, protocol)

public fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt = externPthreadMutexattrGetpshared(attr, pshared)

public fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt = externPthreadMutexattrGetrobust(attr, robustness)

public fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt = externPthreadMutexattrSetprotocol(attr, protocol)

public fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt = externPthreadMutexattrSetpshared(attr, pshared)

public fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt = externPthreadMutexattrSetrobust(attr, robustness)

public fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt = externPthreadRwlockattrGetpshared(attr, value)

public fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt = externPthreadRwlockattrSetpshared(attr, value)

// Note(1.0): These shoul be combined to the version that takes an optional unchecked function.
public fun pthreadOnce(control: MutPtr, routine: PthreadAtforkPrepareCallback): CInt = externPthreadOnce(control, routine)

public fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt = externPthreadSetschedparam(native, policy, param)

public fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt = externPthreadSetschedprio(native, priority)

// Note(reorg): In recent POSIX versions, this is a signal.h function and not required
// in pthread.
public fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt = externPthreadSigmask(how, set, oldset)

public fun pthreadSpinDestroy(lock: MutPtr): CInt = externPthreadSpinDestroy(lock)

public fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt = externPthreadSpinInit(lock, pshared)

public fun pthreadSpinLock(lock: MutPtr): CInt = externPthreadSpinLock(lock)

public fun pthreadSpinTrylock(lock: MutPtr): CInt = externPthreadSpinTrylock(lock)

public fun pthreadSpinUnlock(lock: MutPtr): CInt = externPthreadSpinUnlock(lock)
