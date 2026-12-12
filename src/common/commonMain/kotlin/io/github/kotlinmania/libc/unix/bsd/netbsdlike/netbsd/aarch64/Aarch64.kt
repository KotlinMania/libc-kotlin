// port-lint: source unix/bsd/netbsdlike/netbsd/aarch64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.StackT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.PT_FIRSTMACH
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SigsetT
import io.github.kotlinmania.rustlang.core.U128
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias GregT = ULong

public typealias CpuSimpleLockNvT = CUchar

public open class Fregset(
    public var qregs: List<CAnonymousFreg>,
    public var fpcr: UInt,
    public var fpsr: UInt,
) {
    public open fun clone(): Fregset = Fregset(qregs, fpcr, fpsr)

    override fun toString(): String = "Fregset(qregs=$qregs, fpcr=$fpcr, fpsr=$fpsr)"

    public companion object
}

public open class McontextT(
    public var gregs: ULongArray,
    public var fregs: Fregset,
    public var spare: ULongArray,
) {
    public open fun clone(): McontextT = McontextT(gregs, fregs, spare)

    override fun toString(): String = "McontextT(gregs=$gregs, fregs=$fregs, spare=$spare)"

    public companion object
}

public open class UcontextT internal constructor(
    public var ucFlags: CUint,
    ucLinkCtorArg: MutPtr,
    public var ucSigmask: SigsetT,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucSigmask, ucStack, ucMcontext)

    override fun toString(): String = "UcontextT(ucFlags=$ucFlags, ucLink=$ucLink, ucSigmask=$ucSigmask, ucStack=$ucStack, ucMcontext=$ucMcontext)"

    public companion object {
        public operator fun invoke(
            ucFlags: CUint,
            ucLink: MutPtr,
            ucSigmask: SigsetT,
            ucStack: StackT,
            ucMcontext: McontextT,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucSigmask = ucSigmask,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
            )
    }
}

public open class CAnonymousFreg(
    public var b8: UByteArray? = null,
    public var h16: UShortArray? = null,
    public var s32: UIntArray? = null,
    public var d64: ULongArray? = null,
    public var q128: List<U128>? = null,
) {
    public open fun eq(other: CAnonymousFreg): Boolean = this.b8.contentEquals(other.b8) || this.h16.contentEquals(other.h16) || this.s32.contentEquals(other.s32) || this.d64.contentEquals(other.d64) || this.q128 == other.q128

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.b8!!).hashCode()
            state = 31 * state + (this.h16!!).hashCode()
            state = 31 * state + (this.s32!!).hashCode()
            state = 31 * state + (this.d64!!).hashCode()
            state = 31 * state + (this.q128!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousFreg -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousFreg> =
            object : TypeLayout<CAnonymousFreg> {
                override val alignBytes: Long = listOf((PrimitiveArrayLayouts.uByteArray(16)).alignBytes, (PrimitiveArrayLayouts.uShortArray(8)).alignBytes, (PrimitiveArrayLayouts.uIntArray(4)).alignBytes, (PrimitiveArrayLayouts.uLongArray(2)).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.U128, 1)).alignBytes, 16L).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveArrayLayouts.uByteArray(16)).sizeBytes, (PrimitiveArrayLayouts.uShortArray(8)).sizeBytes, (PrimitiveArrayLayouts.uIntArray(4)).sizeBytes, (PrimitiveArrayLayouts.uLongArray(2)).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.U128, 1)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousFreg =
                    CAnonymousFreg(b8 = (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr), h16 = (PrimitiveArrayLayouts.uShortArray(8)).readNative(addr), s32 = (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr), d64 = (PrimitiveArrayLayouts.uLongArray(2)).readNative(addr), q128 = (fixedListTypeLayout(PrimitiveLayouts.U128, 1)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousFreg) {
                    value.b8?.let { (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, it) }
                    value.h16?.let { (PrimitiveArrayLayouts.uShortArray(8)).writeNative(addr, it) }
                    value.s32?.let { (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, it) }
                    value.d64?.let { (PrimitiveArrayLayouts.uLongArray(2)).writeNative(addr, it) }
                    value.q128?.let { (fixedListTypeLayout(PrimitiveLayouts.U128, 1)).writeNative(addr, it) }
                }
            }
    }
}

public val PT_GETREGS: CInt = PT_FIRSTMACH + 0

public val PT_SETREGS: CInt = PT_FIRSTMACH + 1

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 2

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 3

public val REG_R0: CInt = 0

public val REG_R1: CInt = 1

public val REG_R2: CInt = 2

public val REG_R3: CInt = 3

public val REG_R4: CInt = 4

public val REG_R5: CInt = 5

public val REG_R6: CInt = 6

public val REG_R7: CInt = 7

public val REG_R8: CInt = 8

public val REG_R9: CInt = 9

public val REG_R10: CInt = 10

public val REG_R11: CInt = 11

public val REG_R12: CInt = 12

public val REG_R13: CInt = 13

public val REG_R14: CInt = 14

public val REG_R15: CInt = 15

public val REG_CPSR: CInt = 16

public val REG_X0: CInt = 0

public val REG_X1: CInt = 1

public val REG_X2: CInt = 2

public val REG_X3: CInt = 3

public val REG_X4: CInt = 4

public val REG_X5: CInt = 5

public val REG_X6: CInt = 6

public val REG_X7: CInt = 7

public val REG_X8: CInt = 8

public val REG_X9: CInt = 9

public val REG_X10: CInt = 10

public val REG_X11: CInt = 11

public val REG_X12: CInt = 12

public val REG_X13: CInt = 13

public val REG_X14: CInt = 14

public val REG_X15: CInt = 15

public val REG_X16: CInt = 16

public val REG_X17: CInt = 17

public val REG_X18: CInt = 18

public val REG_X19: CInt = 19

public val REG_X20: CInt = 20

public val REG_X21: CInt = 21

public val REG_X22: CInt = 22

public val REG_X23: CInt = 23

public val REG_X24: CInt = 24

public val REG_X25: CInt = 25

public val REG_X26: CInt = 26

public val REG_X27: CInt = 27

public val REG_X28: CInt = 28

public val REG_X29: CInt = 29

public val REG_X30: CInt = 30

public val REG_X31: CInt = 31

public val REG_ELR: CInt = 32

public val REG_SPSR: CInt = 33

public val REG_TIPDR: CInt = 34

public val REG_RV: CInt = REG_X0

public val REG_FP: CInt = REG_X29

public val REG_LR: CInt = REG_X30

public val REG_SP: CInt = REG_X31

public val REG_PC: CInt = REG_ELR

public val ALIGNBYTES: Int = sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.I32) - 1
