// port-lint: source unix/bsd/netbsdlike/netbsd/mips.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.mips

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.PT_FIRSTMACH
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf

public typealias CpuSimpleLockNvT = CInt

public val PT_GETREGS: CInt = PT_FIRSTMACH + 1.toCInt()

public val PT_SETREGS: CInt = PT_FIRSTMACH + 2.toCInt()

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 3.toCInt()

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 4.toCInt()

public val ALIGNBYTES: Usize = sizeOf<CLonglong>(typeLayoutT = PrimitiveLayouts.C_LONGLONG) - 1u
