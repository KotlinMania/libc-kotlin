@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAtfork
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetguardsize
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetinheritsched
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetschedpolicy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetstack
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetguardsize
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetinheritsched
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetschedpolicy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetstack
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierWait
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadCancel
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadCondattrGetclock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadCondattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadCondattrSetclock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadCondattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadCreate
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadGetcpuclockid
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadGetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadKill
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexConsistent
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexTimedlock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetprotocol
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetrobust
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetprotocol
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetrobust
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadOnce
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadRwlockattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadRwlockattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSetschedprio
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSigmask
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSpinDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSpinInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSpinLock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSpinTrylock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAppleMainExternPthreadSpinUnlock
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.apple.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externPthreadAtfork(prepare: PthreadAtforkPrepareCallback?, parent: PthreadAtforkPrepareCallback?, child: PthreadAtforkPrepareCallback?): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAtfork(0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externPthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize)

internal fun externPthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched)

internal fun externPthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy)

internal fun externPthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize)

internal fun externPthreadBarrierDestroy(barrier: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierDestroy(barrier.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierInit(barrier.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), count)

internal fun externPthreadBarrierWait(barrier: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierWait(barrier.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrDestroy(attr: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), shared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrInit(attr: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), shared)

internal fun externPthreadCancel(thread: PthreadT): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadCancel(thread.toLong().toCPointer<ByteVar>())

internal fun externPthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadCondattrGetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadCondattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId)

internal fun externPthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadCondattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadCreate(native: MutPtr, attr: ConstPtr, f: PthreadCreateFCallback, value: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadGetcpuclockid(thread.toLong().toCPointer<ByteVar>(), clkId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadGetschedparam(native.toLong().toCPointer<ByteVar>(), policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadKill(thread.toLong().toCPointer<ByteVar>(), sig)

internal fun externPthreadMutexConsistent(mutex: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexConsistent(mutex.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexTimedlock(lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetprotocol(attr.rawAddress.toCPointer<ByteVar>(), protocol.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetprotocol(attr.rawAddress.toCPointer<ByteVar>(), protocol)

internal fun externPthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness)

internal fun externPthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadRwlockattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadRwlockattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), value)

internal fun externPthreadOnce(control: MutPtr, routine: PthreadAtforkPrepareCallback): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadOnce(control.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externPthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSetschedparam(native.toLong().toCPointer<ByteVar>(), policy, param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSetschedprio(native.toLong().toCPointer<ByteVar>(), priority)

internal fun externPthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSigmask(how, set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinDestroy(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadSpinLock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinTrylock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinUnlock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAppleMainExternPthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>())
