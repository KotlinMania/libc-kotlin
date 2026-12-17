// port-lint: source unix/bsd/netbsdlike/netbsd/arm.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.arm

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

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 5.toCInt()

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 6.toCInt()

public val REG_R0: CInt = 0.toCInt()

public val REG_R1: CInt = 1.toCInt()

public val REG_R2: CInt = 2.toCInt()

public val REG_R3: CInt = 3.toCInt()

public val REG_R4: CInt = 4.toCInt()

public val REG_R5: CInt = 5.toCInt()

public val REG_R6: CInt = 6.toCInt()

public val REG_R7: CInt = 7.toCInt()

public val REG_R8: CInt = 8.toCInt()

public val REG_R9: CInt = 9.toCInt()

public val REG_R10: CInt = 10.toCInt()

public val REG_R11: CInt = 11.toCInt()

public val REG_R12: CInt = 12.toCInt()

public val REG_R13: CInt = 13.toCInt()

public val REG_R14: CInt = 14.toCInt()

public val REG_R15: CInt = 15.toCInt()

public val REG_CPSR: CInt = 16.toCInt()

public val REG_X0: CInt = 0.toCInt()

public val REG_X1: CInt = 1.toCInt()

public val REG_X2: CInt = 2.toCInt()

public val REG_X3: CInt = 3.toCInt()

public val REG_X4: CInt = 4.toCInt()

public val REG_X5: CInt = 5.toCInt()

public val REG_X6: CInt = 6.toCInt()

public val REG_X7: CInt = 7.toCInt()

public val REG_X8: CInt = 8.toCInt()

public val REG_X9: CInt = 9.toCInt()

public val REG_X10: CInt = 10.toCInt()

public val REG_X11: CInt = 11.toCInt()

public val REG_X12: CInt = 12.toCInt()

public val REG_X13: CInt = 13.toCInt()

public val REG_X14: CInt = 14.toCInt()

public val REG_X15: CInt = 15.toCInt()

public val REG_X16: CInt = 16.toCInt()

public val REG_X17: CInt = 17.toCInt()

public val REG_X18: CInt = 18.toCInt()

public val REG_X19: CInt = 19.toCInt()

public val REG_X20: CInt = 20.toCInt()

public val REG_X21: CInt = 21.toCInt()

public val REG_X22: CInt = 22.toCInt()

public val REG_X23: CInt = 23.toCInt()

public val REG_X24: CInt = 24.toCInt()

public val REG_X25: CInt = 25.toCInt()

public val REG_X26: CInt = 26.toCInt()

public val REG_X27: CInt = 27.toCInt()

public val REG_X28: CInt = 28.toCInt()

public val REG_X29: CInt = 29.toCInt()

public val REG_X30: CInt = 30.toCInt()

public val REG_X31: CInt = 31.toCInt()

public val REG_ELR: CInt = 32.toCInt()

public val REG_SPSR: CInt = 33.toCInt()

public val REG_TPIDR: CInt = 34.toCInt()

public val REG_RV: CInt = REG_R0

public val REG_FP: CInt = REG_R11

public val REG_SP: CInt = REG_R13

public val REG_LR: CInt = REG_R14

public val REG_PC: CInt = REG_R15

public val ALIGNBYTES: Usize = sizeOf<CLonglong>(typeLayoutT = PrimitiveLayouts.C_LONGLONG) - 1u
