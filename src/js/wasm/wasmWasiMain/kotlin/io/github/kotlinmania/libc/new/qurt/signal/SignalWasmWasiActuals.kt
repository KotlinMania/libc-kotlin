@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.signal

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSignal")
private external fun wasiLibcNewQurtSignalSignal(p0: Int, p1: Long): Long

public actual fun signal(sig: CInt, handler: SighandlerT): SighandlerT =
    wasiLibcNewQurtSignalSignal(sig.toInt(), handler.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalKill")
private external fun wasiLibcNewQurtSignalKill(p0: Int, p1: Int): Int

public actual fun kill(pid: PidT, sig: CInt): CInt =
    wasiLibcNewQurtSignalKill(pid.toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalRaise")
private external fun wasiLibcNewQurtSignalRaise(p0: Int): Int

public actual fun raise(sig: CInt): CInt =
    wasiLibcNewQurtSignalRaise(sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalAlarm")
private external fun wasiLibcNewQurtSignalAlarm(p0: Int): Int

public actual fun alarm(seconds: CUint): CUint =
    wasiLibcNewQurtSignalAlarm(seconds.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalPause")
private external fun wasiLibcNewQurtSignalPause(): Int

public actual fun pause(): CInt =
    wasiLibcNewQurtSignalPause().toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigemptyset")
private external fun wasiLibcNewQurtSignalSigemptyset(p0: Int): Int

public actual fun sigemptyset(set: MutPtr): CInt =
    wasiLibcNewQurtSignalSigemptyset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigfillset")
private external fun wasiLibcNewQurtSignalSigfillset(p0: Int): Int

public actual fun sigfillset(set: MutPtr): CInt =
    wasiLibcNewQurtSignalSigfillset(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigaddset")
private external fun wasiLibcNewQurtSignalSigaddset(p0: Int, p1: Int): Int

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasiLibcNewQurtSignalSigaddset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigdelset")
private external fun wasiLibcNewQurtSignalSigdelset(p0: Int, p1: Int): Int

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasiLibcNewQurtSignalSigdelset(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigismember")
private external fun wasiLibcNewQurtSignalSigismember(p0: Int, p1: Int): Int

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasiLibcNewQurtSignalSigismember(set.rawAddress.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigprocmask")
private external fun wasiLibcNewQurtSignalSigprocmask(p0: Int, p1: Int, p2: Int): Int

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcNewQurtSignalSigprocmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigpending")
private external fun wasiLibcNewQurtSignalSigpending(p0: Int): Int

public actual fun sigpending(set: MutPtr): CInt =
    wasiLibcNewQurtSignalSigpending(set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigsuspend")
private external fun wasiLibcNewQurtSignalSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcNewQurtSignalSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigwait")
private external fun wasiLibcNewQurtSignalSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcNewQurtSignalSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigaction")
private external fun wasiLibcNewQurtSignalSigaction(p0: Int, p1: Int, p2: Int): Int

public actual fun sigaction(sig: CInt, act: ConstPtr, oact: MutPtr): CInt =
    wasiLibcNewQurtSignalSigaction(sig.toInt(), act.rawAddress.toInt(), oact.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSignalSigtimedwait")
private external fun wasiLibcNewQurtSignalSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcNewQurtSignalSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()
