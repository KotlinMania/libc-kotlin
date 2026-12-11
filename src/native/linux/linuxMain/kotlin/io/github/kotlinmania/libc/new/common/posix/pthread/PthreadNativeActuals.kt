@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAtfork
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetguardsize
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetinheritsched
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetschedpolicy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetstack
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetguardsize
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetinheritsched
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetschedpolicy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetstack
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierWait
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadCancel
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrGetclock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrSetclock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadCreate
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadGetcpuclockid
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadGetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadKill
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexConsistent
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexTimedlock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetprotocol
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetrobust
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetprotocol
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetrobust
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadOnce
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadRwlockattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadRwlockattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSetschedprio
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSigmask
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSpinDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSpinInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSpinLock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSpinTrylock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadLinuxMainExternPthreadSpinUnlock
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externPthreadAtfork(prepare: PthreadAtforkPrepareCallback?, parent: PthreadAtforkPrepareCallback?, child: PthreadAtforkPrepareCallback?): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAtfork(0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externPthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize)

internal fun externPthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched)

internal fun externPthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy)

internal fun externPthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize)

internal fun externPthreadBarrierDestroy(barrier: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierDestroy(barrier.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierInit(barrier.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), count)

internal fun externPthreadBarrierWait(barrier: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierWait(barrier.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrDestroy(attr: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), shared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrInit(attr: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), shared)

internal fun externPthreadCancel(thread: PthreadT): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadCancel(thread)

internal fun externPthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrGetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId)

internal fun externPthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadCreate(native: MutPtr, attr: ConstPtr, f: PthreadCreateFCallback, value: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadGetcpuclockid(thread, clkId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadGetschedparam(native, policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadKill(thread, sig)

internal fun externPthreadMutexConsistent(mutex: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexConsistent(mutex.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexTimedlock(lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetprotocol(attr.rawAddress.toCPointer<ByteVar>(), protocol.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetprotocol(attr.rawAddress.toCPointer<ByteVar>(), protocol)

internal fun externPthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness)

internal fun externPthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadRwlockattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadRwlockattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), value)

internal fun externPthreadOnce(control: MutPtr, routine: PthreadAtforkPrepareCallback): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadOnce(control.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externPthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSetschedparam(native, policy, param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSetschedprio(native, priority)

internal fun externPthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSigmask(how, set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinDestroy(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadSpinLock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinTrylock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinUnlock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadLinuxMainExternPthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>())
