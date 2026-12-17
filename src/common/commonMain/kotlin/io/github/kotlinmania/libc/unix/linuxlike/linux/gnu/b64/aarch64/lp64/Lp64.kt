// port-lint: source unix/linux_like/linux/gnu/b64/aarch64/lp64.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.lp64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadMutexT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.toUsize

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 48u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

public val PTHREAD_RECURSIVE_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                1.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val PTHREAD_ERRORCHECK_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                2.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val PTHREAD_ADAPTIVE_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                3.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val SYS_RENAMEAT: CLong = 38.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 84.toCLong()

public val SYS_GETRLIMIT: CLong = 163.toCLong()

public val SYS_SETRLIMIT: CLong = 164.toCLong()
