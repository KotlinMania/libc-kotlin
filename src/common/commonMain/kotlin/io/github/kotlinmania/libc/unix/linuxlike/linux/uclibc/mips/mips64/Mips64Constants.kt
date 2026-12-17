package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc.mips.mips64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.toUsize

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

public val SYS_GETTID: CLong = 5178.toCLong()
