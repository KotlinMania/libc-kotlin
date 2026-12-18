package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.toUsize

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 8u.toUsize()

public val O_LARGEFILE: CInt = 0.toCInt()
