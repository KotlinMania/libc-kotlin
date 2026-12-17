@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.apple.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAtfork")
private external fun wasiLibcNewCommonPosixPthreadPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrGetguardsize")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrGetinheritsched")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrGetinheritsched(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrGetinheritsched(attr.rawAddress.toInt(), inheritsched.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrGetschedparam")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrGetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrGetschedpolicy")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrGetschedpolicy(attr.rawAddress.toInt(), policy.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrGetstack")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrSetguardsize")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrSetinheritsched")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrSetinheritsched(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrSetinheritsched(attr.rawAddress.toInt(), inheritsched.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrSetschedparam")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrSetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrSetschedpolicy")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrSetschedpolicy(attr.rawAddress.toInt(), policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadAttrSetstack")
private external fun wasiLibcNewCommonPosixPthreadPthreadAttrSetstack(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasiLibcNewCommonPosixPthreadPthreadAttrSetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierDestroy")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierDestroy(p0: Int): Int

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierDestroy(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierInit")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierInit(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierInit(barrier.rawAddress.toInt(), attr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierWait")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierWait(p0: Int): Int

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierWait(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierattrDestroy")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierattrDestroy(p0: Int): Int

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierattrGetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierattrGetpshared(attr.rawAddress.toInt(), shared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierattrInit")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierattrInit(p0: Int): Int

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadBarrierattrSetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadBarrierattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadBarrierattrSetpshared(attr.rawAddress.toInt(), shared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadCancel")
private external fun wasiLibcNewCommonPosixPthreadPthreadCancel(p0: Long): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcNewCommonPosixPthreadPthreadCancel(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadCondattrGetclock")
private external fun wasiLibcNewCommonPosixPthreadPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadCondattrGetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadCondattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadCondattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadCondattrSetclock")
private external fun wasiLibcNewCommonPosixPthreadPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcNewCommonPosixPthreadPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadCondattrSetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadCondattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadCondattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadCreate")
private external fun wasiLibcNewCommonPosixPthreadPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadGetcpuclockid")
private external fun wasiLibcNewCommonPosixPthreadPthreadGetcpuclockid(p0: Long, p1: Int): Int

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadGetcpuclockid(thread.toLong(), clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadGetschedparam")
private external fun wasiLibcNewCommonPosixPthreadPthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadKill")
private external fun wasiLibcNewCommonPosixPthreadPthreadKill(p0: Long, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadKill(thread.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexConsistent")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexConsistent(p0: Int): Int

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexConsistent(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexTimedlock")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexattrGetprotocol")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexattrGetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexattrGetprotocol(attr.rawAddress.toInt(), protocol.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexattrGetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexattrGetrobust")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexattrGetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexattrGetrobust(attr.rawAddress.toInt(), robustness.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexattrSetprotocol")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexattrSetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexattrSetprotocol(attr.rawAddress.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexattrSetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadMutexattrSetrobust")
private external fun wasiLibcNewCommonPosixPthreadPthreadMutexattrSetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadMutexattrSetrobust(attr.rawAddress.toInt(), robustness.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadRwlockattrGetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadRwlockattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadRwlockattrGetpshared(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadRwlockattrSetpshared")
private external fun wasiLibcNewCommonPosixPthreadPthreadRwlockattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadRwlockattrSetpshared(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadOnce")
private external fun wasiLibcNewCommonPosixPthreadPthreadOnce(p0: Int, p1: Int): Int

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadOnce(control.rawAddress.toInt(), routine.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSetschedparam")
private external fun wasiLibcNewCommonPosixPthreadPthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSetschedprio")
private external fun wasiLibcNewCommonPosixPthreadPthreadSetschedprio(p0: Long, p1: Int): Int

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSetschedprio(native.toLong(), priority.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSigmask")
private external fun wasiLibcNewCommonPosixPthreadPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSpinDestroy")
private external fun wasiLibcNewCommonPosixPthreadPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSpinInit")
private external fun wasiLibcNewCommonPosixPthreadPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSpinLock")
private external fun wasiLibcNewCommonPosixPthreadPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSpinTrylock")
private external fun wasiLibcNewCommonPosixPthreadPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonPosixPthreadPthreadSpinUnlock")
private external fun wasiLibcNewCommonPosixPthreadPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcNewCommonPosixPthreadPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()
