package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd15

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.toUsize

public val RAND_MAX: CInt = 0x7fffffff.toCInt()

public val ELAST: CInt = 97.toCInt()

public val KF_TYPE_EVENTFD: CInt = 13.toCInt()

/**
 * max length of devicename
 */
public val SPECNAMELEN: CInt = 255.toCInt()

public val KI_NSPARE_PTR: Usize = 4u.toUsize()

/**
 * domainset policies
 */
public val DOMAINSET_POLICY_INVALID: CInt = 0.toCInt()

public val DOMAINSET_POLICY_ROUNDROBIN: CInt = 1.toCInt()

public val DOMAINSET_POLICY_FIRSTTOUCH: CInt = 2.toCInt()

public val DOMAINSET_POLICY_PREFER: CInt = 3.toCInt()

public val DOMAINSET_POLICY_INTERLEAVE: CInt = 4.toCInt()

public val MINCORE_SUPER: CInt = 0x60.toCInt()
