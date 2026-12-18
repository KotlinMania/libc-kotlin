package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.toUsize

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 24u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 20u.toUsize()
