package io.github.kotlinmania.libc.unix.newlib.horizon

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val SIGEV_NONE: CInt = 1.toCInt()

public val SIGEV_SIGNAL: CInt = 2.toCInt()

public val SIGEV_THREAD: CInt = 3.toCInt()

public val SA_NOCLDSTOP: CInt = 1.toCInt()

public val MINSIGSTKSZ: CInt = 2048.toCInt()

public val SIGSTKSZ: CInt = 8192.toCInt()

public val SS_ONSTACK: CInt = 1.toCInt()

public val SS_DISABLE: CInt = 2.toCInt()

public val SIG_SETMASK: CInt = 0.toCInt()

public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGTRAP: CInt = 5.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGSYS: CInt = 12.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGURG: CInt = 16.toCInt()

public val SIGSTOP: CInt = 17.toCInt()

public val SIGTSTP: CInt = 18.toCInt()

public val SIGCONT: CInt = 19.toCInt()

public val SIGCHLD: CInt = 20.toCInt()

public val SIGCLD: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGIO: CInt = 23.toCInt()

public val SIGPOLL: CInt = 23.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGLOST: CInt = 29.toCInt()

public val SIGUSR1: CInt = 30.toCInt()

public val SIGUSR2: CInt = 31.toCInt()

public val NSIG: CInt = 32.toCInt()

public val CLOCK_ENABLED: CUint = 1u.toCUint()

public val CLOCK_DISABLED: CUint = 0u.toCUint()

public val CLOCK_ALLOWED: CUint = 1u.toCUint()

public val CLOCK_DISALLOWED: CUint = 0u.toCUint()

public val TIMER_ABSTIME: CUint = 4u.toCUint()

public val SOL_SOCKET: CInt = 65535.toCInt()

public val MSG_OOB: CInt = 1.toCInt()

public val MSG_PEEK: CInt = 2.toCInt()

public val MSG_DONTWAIT: CInt = 4.toCInt()

public val MSG_DONTROUTE: CInt = 0.toCInt()

public val MSG_WAITALL: CInt = 0.toCInt()

public val MSG_MORE: CInt = 0.toCInt()

public val MSG_NOSIGNAL: CInt = 0.toCInt()

public val SOL_CONFIG: CUint = 65534u.toCUint()

public val PTHREAD_STACK_MIN: SizeT = 4096u.toUsize()

public val WNOHANG: CInt = 1.toCInt()

public val POLLIN: CShort = 0x0001.toCShort()

public val POLLPRI: CShort = 0x0002.toCShort()

public val POLLOUT: CShort = 0x0004.toCShort()

public val POLLRDNORM: CShort = 0x0040.toCShort()

public val POLLWRNORM: CShort = POLLOUT

public val POLLRDBAND: CShort = 0x0080.toCShort()

public val POLLWRBAND: CShort = 0x0100.toCShort()

public val POLLERR: CShort = 0x0008.toCShort()

public val POLLHUP: CShort = 0x0010.toCShort()

public val POLLNVAL: CShort = 0x0020.toCShort()

public val EAI_AGAIN: CInt = 2.toCInt()

public val EAI_BADFLAGS: CInt = 3.toCInt()

public val EAI_FAIL: CInt = 4.toCInt()

public val EAI_SERVICE: CInt = 9.toCInt()

public val EAI_SYSTEM: CInt = 11.toCInt()

public val EAI_BADHINTS: CInt = 12.toCInt()

public val EAI_PROTOCOL: CInt = 13.toCInt()

public val EAI_OVERFLOW: CInt = 14.toCInt()

public val EAI_MAX: CInt = 15.toCInt()

public val AF_UNIX: CInt = 1.toCInt()

public val AF_INET6: CInt = 23.toCInt()

public val FIONBIO: CUlong = 1u.toCUlong()

// For pthread get/setschedparam
public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

// For getrandom()
public val GRND_NONBLOCK: CUint = 0x1u.toCUint()

public val GRND_RANDOM: CUint = 0x2u.toCUint()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)
