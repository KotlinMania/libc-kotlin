// port-lint: source unix/bsd/freebsdlike/freebsd/freebsd12/x86_64.rs
package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd12.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.PROC_PROCCTL_MD_MIN
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

public val PROC_KPTI_CTL: CInt = PROC_PROCCTL_MD_MIN

public val PROC_KPTI_CTL_ENABLE_ON_EXEC: CInt = 1.toCInt()

public val PROC_KPTI_CTL_DISABLE_ON_EXEC: CInt = 2.toCInt()

public val PROC_KPTI_STATUS: CInt = PROC_PROCCTL_MD_MIN + 1.toCInt()

public val PROC_KPTI_STATUS_ACTIVE: CInt = 0x80000000L.toCInt()
