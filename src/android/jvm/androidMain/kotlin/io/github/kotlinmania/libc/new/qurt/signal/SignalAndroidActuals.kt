@file:OptIn(ExperimentalUnsignedTypes::class)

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

private object NewQurtSignalJniBridge {
    init {
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcNewQurtSignalSignal(sig: Int, handler: Long): Long

    @JvmStatic
    external fun libcNewQurtSignalKill(pid: Int, sig: Int): Int

    @JvmStatic
    external fun libcNewQurtSignalRaise(sig: Int): Int

    @JvmStatic
    external fun libcNewQurtSignalAlarm(seconds: Int): Int

    @JvmStatic
    external fun libcNewQurtSignalPause(): Int

    @JvmStatic
    external fun libcNewQurtSignalSigemptyset(set: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigfillset(set: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigaddset(set: Long, signum: Int): Int

    @JvmStatic
    external fun libcNewQurtSignalSigdelset(set: Long, signum: Int): Int

    @JvmStatic
    external fun libcNewQurtSignalSigismember(set: Long, signum: Int): Int

    @JvmStatic
    external fun libcNewQurtSignalSigprocmask(how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigpending(set: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigsuspend(mask: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigwait(set: Long, sig: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigaction(sig: Int, act: Long, oact: Long): Int

    @JvmStatic
    external fun libcNewQurtSignalSigtimedwait(set: Long, info: Long, timeout: Long): Int
}

public actual fun signal(sig: CInt, handler: SighandlerT): SighandlerT =
    NewQurtSignalJniBridge.libcNewQurtSignalSignal(sig.toInt(), handler.toLong()).toUsize()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalKill(pid.toInt(), sig.toInt()).toCInt()

public actual fun raise(sig: CInt): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalRaise(sig.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    NewQurtSignalJniBridge.libcNewQurtSignalAlarm(seconds.toInt()).toCUint()

public actual fun pause(): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalPause().toCInt()

public actual fun sigemptyset(set: MutPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigemptyset(set.rawAddress).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigfillset(set.rawAddress).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigaddset(set.rawAddress, signum.toInt()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigdelset(set.rawAddress, signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigismember(set.rawAddress, signum.toInt()).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigprocmask(how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigpending(set.rawAddress).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigsuspend(mask.rawAddress).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigwait(set.rawAddress, sig.rawAddress).toCInt()

public actual fun sigaction(sig: CInt, act: ConstPtr, oact: MutPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigaction(sig.toInt(), act.rawAddress, oact.rawAddress).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    NewQurtSignalJniBridge.libcNewQurtSignalSigtimedwait(set.rawAddress, info.rawAddress, timeout.rawAddress).toCInt()
