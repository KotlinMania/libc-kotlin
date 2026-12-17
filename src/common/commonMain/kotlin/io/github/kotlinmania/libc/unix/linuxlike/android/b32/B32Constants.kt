package io.github.kotlinmania.libc.unix.linuxlike.android.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// These constants must be of the same type of sigaction.saFlags
public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00000002.toCInt()

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000004.toCInt()

public val RTLD_GLOBAL: CInt = 2.toCInt()

public val RTLD_NOW: CInt = 0.toCInt()

public val RTLD_DEFAULT: MutPtr = MutPtr((-1.toIsize()).toLong())

public val PTRACE_GETFPREGS: CInt = 14.toCInt()

public val PTRACE_SETFPREGS: CInt = 15.toCInt()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(value = 0.toCInt())

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(value = 0.toCInt())

public val PTHREAD_STACK_MIN: SizeT = 4096u.toUsize() * 2u.toUsize()

public val CPU_SETSIZE: SizeT = 32u.toUsize()

public val CPU_BITS: SizeT = 32u.toUsize()

public val UT_LINESIZE: Usize = 8u.toUsize()

public val UT_NAMESIZE: Usize = 8u.toUsize()

public val UT_HOSTSIZE: Usize = 16u.toUsize()

public val SIGSTKSZ: SizeT = 8192u.toUsize()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(lock = PTHREAD_MUTEX_INITIALIZER, cond = PTHREAD_COND_INITIALIZER, numLocks = 0.toCInt(), writerThreadId = 0.toCInt(), pendingReaders = 0.toCInt(), pendingWriters = 0.toCInt(), attr = 0, reserved = mutableListOf())
