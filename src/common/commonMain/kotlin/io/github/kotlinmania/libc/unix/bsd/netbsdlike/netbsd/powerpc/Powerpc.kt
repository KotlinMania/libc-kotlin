// port-lint: source unix/bsd/netbsdlike/netbsd/powerpc.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.powerpc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.PT_FIRSTMACH
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public typealias CpuSimpleLockNvT = CInt

public val PT_STEP: CInt = PT_FIRSTMACH + 0.toCInt()

public val PT_GETREGS: CInt = PT_FIRSTMACH + 1.toCInt()

public val PT_SETREGS: CInt = PT_FIRSTMACH + 2.toCInt()

public val ALIGNBYTES: Usize = sizeOf<CDouble>(typeLayoutT = PrimitiveLayouts.C_DOUBLE) - 1u
