package io.github.kotlinmania.libc.unix.newlib.rtems

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public val AF_UNIX: CInt = 1.toCInt()

public val RTLD_DEFAULT: MutPtr = MutPtr((-2.toIsize()).toLong())

public val UTIME_OMIT: CLong = -1.toCLong()

public val AT_FDCWD: CInt = -2.toCInt()

public val O_DIRECTORY: CInt = 0x200000.toCInt()

public val O_NOFOLLOW: CInt = 0x100000.toCInt()

public val AT_EACCESS: CInt = 1.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 2.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 4.toCInt()

public val AT_REMOVEDIR: CInt = 8.toCInt()

// signal.h
public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val SIG_SETMASK: CInt = 0.toCInt()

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

public val SIGWINCH: CInt = 24.toCInt()

public val SIGUSR1: CInt = 25.toCInt()

public val SIGUSR2: CInt = 26.toCInt()

public val SIGRTMIN: CInt = 27.toCInt()

public val SIGRTMAX: CInt = 31.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SA_NOCLDSTOP: CUlong = 0x00000001u.toCUlong()

public val SA_SIGINFO: CUlong = 0x00000002u.toCUlong()

public val SA_ONSTACK: CUlong = 0x00000004u.toCUlong()

public val EAI_AGAIN: CInt = 2.toCInt()

public val EAI_BADFLAGS: CInt = 3.toCInt()

public val EAI_FAIL: CInt = 4.toCInt()

public val EAI_SERVICE: CInt = 9.toCInt()

public val EAI_SYSTEM: CInt = 11.toCInt()

public val EAI_OVERFLOW: CInt = 14.toCInt()

public val PTHREAD_STACK_MIN: SizeT = 0u.toUsize()

// sys/wait.h
public val WNOHANG: CInt = 1.toCInt()

public val WUNTRACED: CInt = 2.toCInt()

// sys/socket.h
public val SOMAXCONN: CInt = 128.toCInt()
