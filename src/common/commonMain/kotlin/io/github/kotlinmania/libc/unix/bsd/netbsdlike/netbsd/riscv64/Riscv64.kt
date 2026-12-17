// port-lint: source unix/bsd/netbsdlike/netbsd/riscv64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.riscv64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.PT_FIRSTMACH
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.toUsize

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
                override val alignBytes: Long = listOf((PrimitiveLayouts.U64).alignBytes, (PrimitiveLayouts.C_DOUBLE).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.U64).sizeBytes, (PrimitiveLayouts.C_DOUBLE).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Fpreg =
                    Fpreg(uU64 = (PrimitiveLayouts.U64).readNative(addr), uD = (PrimitiveLayouts.C_DOUBLE).readNative(addr))
                override fun writeNative(addr: Long, value: Fpreg) {
                    value.uU64?.let { (PrimitiveLayouts.U64).writeNative(addr, it) }
                    value.uD?.let { (PrimitiveLayouts.C_DOUBLE).writeNative(addr, it) }
                }
            }
    }
}

public open class McontextT(
    public var gregs: GregsetT,
    public var fregs: FregsetT,
    public var spare: ULongArray,
) {
    public open fun clone(): McontextT = McontextT(gregs.copyOf(), fregs, spare.copyOf())

    override fun toString(): String = "mcontext_t { __gregs: $gregs, __fregs: $fregs, __spare: ${spare.asList()} }"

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
                        (PrimitiveArrayLayouts.uLongArray(NGREG.toIndex())).readNative(addr),
                        (fixedListTypeLayout(Fpreg.typeLayout(), NFREG.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fregs")),
                        (PrimitiveArrayLayouts.uLongArray(7)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare")),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(NGREG.toIndex())).writeNative(addr, value.gregs)
                    (fixedListTypeLayout(Fpreg.typeLayout(), NFREG.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fregs"), value.fregs)
                    (PrimitiveArrayLayouts.uLongArray(7)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("spare"), value.spare)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

// gcc for riscv64 defines `BIGGEST_ALIGNMENT`, but it's mesured in bits.
public val BIGGEST_ALIGNMENT_IN_BITS: Usize = 128u.toUsize()

// `_ALIGNBYTES` is measured in, well, bytes.
public val ALIGNBYTES: Usize = (BIGGEST_ALIGNMENT_IN_BITS / 8u) - 1u

public val PT_GETREGS: CInt = PT_FIRSTMACH + 0.toCInt()

public val PT_SETREGS: CInt = PT_FIRSTMACH + 1.toCInt()

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 2.toCInt()

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 3.toCInt()

public val NGREG: Usize = 32u.toUsize()

public val NFREG: Usize = 33u.toUsize()

public val REG_X1: CInt = 0.toCInt()

public val REG_X2: CInt = 1.toCInt()

public val REG_X3: CInt = 2.toCInt()

public val REG_X4: CInt = 3.toCInt()

public val REG_X5: CInt = 4.toCInt()

public val REG_X6: CInt = 5.toCInt()

public val REG_X7: CInt = 6.toCInt()

public val REG_X8: CInt = 7.toCInt()

public val REG_X9: CInt = 8.toCInt()

public val REG_X10: CInt = 9.toCInt()

public val REG_X11: CInt = 10.toCInt()

public val REG_X12: CInt = 11.toCInt()

public val REG_X13: CInt = 12.toCInt()

public val REG_X14: CInt = 13.toCInt()

public val REG_X15: CInt = 14.toCInt()

public val REG_X16: CInt = 15.toCInt()

public val REG_X17: CInt = 16.toCInt()

public val REG_X18: CInt = 17.toCInt()

public val REG_X19: CInt = 18.toCInt()

public val REG_X20: CInt = 19.toCInt()

public val REG_X21: CInt = 20.toCInt()

public val REG_X22: CInt = 21.toCInt()

public val REG_X23: CInt = 22.toCInt()

public val REG_X24: CInt = 23.toCInt()

public val REG_X25: CInt = 24.toCInt()

public val REG_X26: CInt = 25.toCInt()

public val REG_X27: CInt = 26.toCInt()

public val REG_X28: CInt = 27.toCInt()

public val REG_X29: CInt = 28.toCInt()

public val REG_X30: CInt = 29.toCInt()

public val REG_X31: CInt = 30.toCInt()

public val REG_PC: CInt = 31.toCInt()

public val REG_RA: CInt = REG_X1

public val REG_SP: CInt = REG_X2

public val REG_GP: CInt = REG_X3

public val REG_TP: CInt = REG_X4

public val REG_S0: CInt = REG_X8

public val REG_RV: CInt = REG_X10

public val REG_A0: CInt = REG_X10

public val REG_F0: CInt = 0.toCInt()

public val REG_FPCSR: CInt = 32.toCInt()
