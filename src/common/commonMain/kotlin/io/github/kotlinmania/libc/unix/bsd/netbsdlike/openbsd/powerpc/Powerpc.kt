// port-lint: source unix/bsd/netbsdlike/openbsd/powerpc.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.powerpc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public val MAX_PAGE_SHIFT: UInt = 12u

public val ALIGNBYTES: Usize = sizeOf<CDouble>(typeLayoutT = PrimitiveLayouts.C_DOUBLE) - 1u
