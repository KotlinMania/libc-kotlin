@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.signal

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalAlarm
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalKill
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalPause
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalRaise
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigaction
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigaddset
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigdelset
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigemptyset
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigfillset
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigismember
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSignal
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigpending
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigprocmask
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigsuspend
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigtimedwait
import io.github.kotlinmania.libc.new.qurt.signal.cinterop.libcNewQurtSignalSigwait
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun signal(sig: CInt, handler: SighandlerT): SighandlerT =
    libcNewQurtSignalSignal(sig.toInt(), handler.toULong()).toUsize()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    libcNewQurtSignalKill(pid.toInt(), sig.toInt()).toCInt()

public actual fun raise(sig: CInt): CInt =
    libcNewQurtSignalRaise(sig.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    libcNewQurtSignalAlarm(seconds.toUInt()).toCUint()

public actual fun pause(): CInt =
    libcNewQurtSignalPause().toCInt()

public actual fun sigemptyset(set: MutPtr): CInt =
    libcNewQurtSignalSigemptyset(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    libcNewQurtSignalSigfillset(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    libcNewQurtSignalSigaddset(set.rawAddress.toCPointer<ByteVar>(), signum.toInt()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    libcNewQurtSignalSigdelset(set.rawAddress.toCPointer<ByteVar>(), signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    libcNewQurtSignalSigismember(set.rawAddress.toCPointer<ByteVar>(), signum.toInt()).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcNewQurtSignalSigprocmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    libcNewQurtSignalSigpending(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    libcNewQurtSignalSigsuspend(mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcNewQurtSignalSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigaction(sig: CInt, act: ConstPtr, oact: MutPtr): CInt =
    libcNewQurtSignalSigaction(sig.toInt(), act.rawAddress.toCPointer<ByteVar>(), oact.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    libcNewQurtSignalSigtimedwait(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()
