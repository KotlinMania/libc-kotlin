@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAtfork
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetguardsize
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetinheritsched
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetstack
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetguardsize
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetinheritsched
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetstack
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierWait
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrGetclock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrSetclock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCreate
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadGetcpuclockid
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadGetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadKill
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexTimedlock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadRwlockattrGetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadRwlockattrSetpshared
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSetschedparam
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSigmask
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinDestroy
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinInit
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinLock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinTrylock
import io.github.kotlinmania.libc.new.common.posix.pthread.cinterop.libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinUnlock
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.android.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externPthreadAtfork(prepare: PthreadAtforkPrepareCallback?, parent: PthreadAtforkPrepareCallback?, child: PthreadAtforkPrepareCallback?): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAtfork(0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externPthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize)

internal fun externPthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched)

internal fun externPthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize)

internal fun externPthreadBarrierDestroy(barrier: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierDestroy(barrier.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierInit(barrier.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), count)

internal fun externPthreadBarrierWait(barrier: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierWait(barrier.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrDestroy(attr: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), shared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrInit(attr: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), shared)

internal fun externPthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrGetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId)

internal fun externPthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadCreate(native: MutPtr, attr: ConstPtr, f: PthreadCreateFCallback, value: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadGetcpuclockid(thread, clkId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadGetschedparam(native, policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadKill(thread, sig)

internal fun externPthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexTimedlock(lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadRwlockattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadRwlockattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), value)

internal fun externPthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSetschedparam(native, policy, param.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSigmask(how, set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinDestroy(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared)

internal fun externPthreadSpinLock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinTrylock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSpinUnlock(lock: MutPtr): CInt =
    libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>())
