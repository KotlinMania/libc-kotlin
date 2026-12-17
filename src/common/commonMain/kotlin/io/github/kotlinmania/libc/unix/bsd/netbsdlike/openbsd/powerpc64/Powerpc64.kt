// port-lint: source unix/bsd/netbsdlike/openbsd/powerpc64.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.powerpc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public val MAX_PAGE_SHIFT: UInt = 12u

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
