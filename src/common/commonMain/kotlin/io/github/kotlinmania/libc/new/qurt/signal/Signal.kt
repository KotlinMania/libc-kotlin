// port-lint: source new/qurt/signal.rs
package io.github.kotlinmania.libc.new.qurt.signal

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.SigsetT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `signal.h`

public fun interface FnCallback {
    public operator fun invoke(arg0: Sigval)
}

public fun interface FnCallback1 {
    public operator fun invoke(arg0: CInt)
}

// Standard signal numbers
public val SIGHUP: CInt = 1

public val SIGINT: CInt = 2

public val SIGQUIT: CInt = 3

public val SIGILL: CInt = 4

public val SIGTRAP: CInt = 5

public val SIGABRT: CInt = 6

public val SIGBUS: CInt = 7

public val SIGFPE: CInt = 8

public val SIGKILL: CInt = 9

public val SIGUSR1: CInt = 10

public val SIGSEGV: CInt = 11

public val SIGUSR2: CInt = 12

public val SIGPIPE: CInt = 13

public val SIGALRM: CInt = 14

public val SIGTERM: CInt = 15

public val SIGSTKFLT: CInt = 16

public val SIGCHLD: CInt = 17

public val SIGCONT: CInt = 18

public val SIGSTOP: CInt = 19

public val SIGTSTP: CInt = 20

public val SIGTTIN: CInt = 21

public val SIGTTOU: CInt = 22

public val SIGURG: CInt = 23

public val SIGXCPU: CInt = 24

public val SIGXFSZ: CInt = 25

public val SIGVTALRM: CInt = 26

public val SIGPROF: CInt = 27

public val SIGWINCH: CInt = 28

public val SIGIO: CInt = 29

public val SIGPWR: CInt = 30

public val SIGSYS: CInt = 31

// Signal handling constants
public val SIG_DFL: SighandlerT = 0.toULong()

public val SIG_IGN: SighandlerT = 1.toULong()

public val SIG_ERR: SighandlerT = (0.inv()).toULong()

// Signal mask operations (QuRT uses different values than Linux)
public val SIG_BLOCK: CInt = 1

public val SIG_UNBLOCK: CInt = 2

public val SIG_SETMASK: CInt = 3

// QuRT-specific signal constants
public val POSIX_MSG: CInt = 7

public val POSIX_NOTIF: CInt = 8

public val SIGRTMIN: CInt = 10

public val SIGRTMAX: CInt = 32

// Notification types (from QuRT signal.h)
public val SIGEV_NONE: CInt = 0

public val SIGEV_SIGNAL: CInt = 1

public val SIGEV_THREAD: CInt = 2

public val SA_SIGINFO: CInt = 1

public typealias SighandlerT = SizeT

// Signal structures based on QuRT SDK headers
public open class Sigval internal constructor(
    public var sivalInt: CInt,
    sivalPtrCtorArg: MutPtr,
) {
    public var sivalPtr: MutPtr = sivalPtrCtorArg
        internal set

    public open fun clone(): Sigval = Sigval(sivalInt, sivalPtr)

    override fun toString(): String = "Sigval(sivalInt=$sivalInt, sivalPtr=$sivalPtr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigval",
                    fields =
                        listOf(
                            FieldSpec("sivalInt", 4L, 4L),
                            FieldSpec("sivalPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigval(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.sivalInt)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.sivalPtr)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigval> = TYPE_LAYOUT

        public operator fun invoke(
            sivalInt: CInt,
            sivalPtr: MutPtr,
        ): Sigval =
            Sigval(
                sivalInt = sivalInt,
                sivalPtrCtorArg = sivalPtr,
            )
    }
}

public open class Sigevent internal constructor(
    public var sigevNotify: CInt,
    public var sigevSigno: CInt,
    public var sigevValue: Sigval,
    public var sigevNotifyFunction: CFnPtr?,
    sigevNotifyAttributesCtorArg: MutPtr,
) {
    public var sigevNotifyAttributes: MutPtr = sigevNotifyAttributesCtorArg
        internal set

    public open fun clone(): Sigevent = Sigevent(sigevNotify, sigevSigno, sigevValue, sigevNotifyFunction, sigevNotifyAttributes)

    override fun toString(): String = "Sigevent(sigevNotify=$sigevNotify, sigevSigno=$sigevSigno, sigevValue=$sigevValue, sigevNotifyFunction=$sigevNotifyFunction, sigevNotifyAttributes=$sigevNotifyAttributes)"

    public companion object {
        public operator fun invoke(
            sigevNotify: CInt,
            sigevSigno: CInt,
            sigevValue: Sigval,
            sigevNotifyFunction: CFnPtr?,
            sigevNotifyAttributes: MutPtr,
        ): Sigevent =
            Sigevent(
                sigevNotify = sigevNotify,
                sigevSigno = sigevSigno,
                sigevValue = sigevValue,
                sigevNotifyFunction = sigevNotifyFunction,
                sigevNotifyAttributesCtorArg = sigevNotifyAttributes,
            )
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siCode: CInt,
    public var siValue: Sigval,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siValue)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siCode=$siCode, siValue=$siValue)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siValue", 16L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (Sigval.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.siCode)
                    (Sigval.typeLayout()).writeNative(addr + 8L, value.siValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saHandler: CFnPtr?,
    public var saMask: SigsetT,
    public var saFlags: CInt,
    public var saSigaction: CFnPtr?,
) {
    public open fun clone(): Sigaction = Sigaction(saHandler, saMask, saFlags, saSigaction)

    override fun toString(): String = "Sigaction(saHandler=$saHandler, saMask=$saMask, saFlags=$saFlags, saSigaction=$saSigaction)"

    public companion object
}

public expect fun signal(sig: CInt, handler: SighandlerT): SighandlerT

public expect fun kill(pid: PidT, sig: CInt): CInt

public expect fun raise(sig: CInt): CInt

public expect fun alarm(seconds: CUint): CUint

public expect fun pause(): CInt

// Signal mask functions
public expect fun sigemptyset(set: MutPtr): CInt

public expect fun sigfillset(set: MutPtr): CInt

public expect fun sigaddset(set: MutPtr, signum: CInt): CInt

public expect fun sigdelset(set: MutPtr, signum: CInt): CInt

public expect fun sigismember(set: ConstPtr, signum: CInt): CInt

public expect fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt

public expect fun sigpending(set: MutPtr): CInt

public expect fun sigsuspend(mask: ConstPtr): CInt

// QuRT-specific signal functions
public expect fun sigwait(set: ConstPtr, sig: MutPtr): CInt

public expect fun sigaction(sig: CInt, act: ConstPtr, oact: MutPtr): CInt

public expect fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt
