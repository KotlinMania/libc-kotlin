// port-lint: source unix/bsd/netbsdlike/netbsd/riscv64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.riscv64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.PT_FIRSTMACH
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public typealias GregT = ULong

public typealias CpuSimpleLockNvT = CUint

public typealias GregsetT = ULongArray

public typealias FregsetT = List<Fpreg>

public open class Fpreg(
    public var uU64: ULong? = null,
    public var uD: CDouble? = null,
) {
    public open fun eq(other: Fpreg): Boolean = this.uU64 == other.uU64 || this.uD == other.uD

    public override fun hashCode(): Int {
        var state = 0
        run {
            state = 31 * state + (this.uU64!!).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Fpreg -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<Fpreg> =
            object : TypeLayout<Fpreg> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.U64).alignBytes, (PrimitiveLayouts.F64).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.U64).sizeBytes, (PrimitiveLayouts.F64).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Fpreg =
                    Fpreg(uU64 = (PrimitiveLayouts.U64).readNative(addr), uD = (PrimitiveLayouts.F64).readNative(addr))
                override fun writeNative(addr: Long, value: Fpreg) {
                    value.uU64?.let { (PrimitiveLayouts.U64).writeNative(addr, it) }
                    value.uD?.let { (PrimitiveLayouts.F64).writeNative(addr, it) }
                }
            }
    }
}

public open class McontextT(
    public var gregs: GregsetT,
    public var fregs: FregsetT,
    public var spare: ULongArray,
) {
    public open fun clone(): McontextT = McontextT(gregs, fregs, spare)

    override fun toString(): String = "McontextT(gregs=$gregs, fregs=$fregs, spare=$spare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", ((NGREG).toLong() * (PrimitiveLayouts.U64).strideBytes), 8L),
                            FieldSpec("fregs", ((NFREG).toLong() * (Fpreg.typeLayout()).strideBytes), Fpreg.typeLayout().alignBytes),
                            FieldSpec("spare", 56L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.uLongArray(NGREG)).readNative(addr),
                        (fixedListTypeLayout(Fpreg.typeLayout(), NFREG)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fregs")),
                        (PrimitiveArrayLayouts.uLongArray(7)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(NGREG)).writeNative(addr, value.gregs)
                    (fixedListTypeLayout(Fpreg.typeLayout(), NFREG)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fregs"), value.fregs)
                    (PrimitiveArrayLayouts.uLongArray(7)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare"), value.spare)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

// gcc for riscv64 defines `BIGGEST_ALIGNMENT`, but it's mesured in bits.
public val BIGGEST_ALIGNMENT_IN_BITS: Int = 128

// `_ALIGNBYTES` is measured in, well, bytes.
public val ALIGNBYTES: Int = (BIGGEST_ALIGNMENT_IN_BITS / 8) - 1

public val PT_GETREGS: CInt = PT_FIRSTMACH + 0

public val PT_SETREGS: CInt = PT_FIRSTMACH + 1

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 2

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 3

public val NGREG: Int = 32

public val NFREG: Int = 33

public val REG_X1: CInt = 0

public val REG_X2: CInt = 1

public val REG_X3: CInt = 2

public val REG_X4: CInt = 3

public val REG_X5: CInt = 4

public val REG_X6: CInt = 5

public val REG_X7: CInt = 6

public val REG_X8: CInt = 7

public val REG_X9: CInt = 8

public val REG_X10: CInt = 9

public val REG_X11: CInt = 10

public val REG_X12: CInt = 11

public val REG_X13: CInt = 12

public val REG_X14: CInt = 13

public val REG_X15: CInt = 14

public val REG_X16: CInt = 15

public val REG_X17: CInt = 16

public val REG_X18: CInt = 17

public val REG_X19: CInt = 18

public val REG_X20: CInt = 19

public val REG_X21: CInt = 20

public val REG_X22: CInt = 21

public val REG_X23: CInt = 22

public val REG_X24: CInt = 23

public val REG_X25: CInt = 24

public val REG_X26: CInt = 25

public val REG_X27: CInt = 26

public val REG_X28: CInt = 27

public val REG_X29: CInt = 28

public val REG_X30: CInt = 29

public val REG_X31: CInt = 30

public val REG_PC: CInt = 31

public val REG_RA: CInt = REG_X1

public val REG_SP: CInt = REG_X2

public val REG_GP: CInt = REG_X3

public val REG_TP: CInt = REG_X4

public val REG_S0: CInt = REG_X8

public val REG_RV: CInt = REG_X10

public val REG_A0: CInt = REG_X10

public val REG_F0: CInt = 0

public val REG_FPCSR: CInt = 32
