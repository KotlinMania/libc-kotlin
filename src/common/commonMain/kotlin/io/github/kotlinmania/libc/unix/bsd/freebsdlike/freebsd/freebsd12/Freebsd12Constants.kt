package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd12

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.toUsize

public val RAND_MAX: CInt = 0x7ffffffd.toCInt()

public val ELAST: CInt = 97.toCInt()

/**
 * max length of devicename
 */
public val SPECNAMELEN: CInt = 63.toCInt()

public val KI_NSPARE_PTR: Usize = 6u.toUsize()

public val MINCORE_SUPER: CInt = 0x20.toCInt()
