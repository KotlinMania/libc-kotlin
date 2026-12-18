// port-lint: source unix/bsd/freebsdlike/freebsd/x86.rs
package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.x86

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.toUsize

public typealias ClockT = CUlong

public typealias WcharT = Int

public typealias TimeT = Int

public typealias SusecondsT = Int

public typealias RegisterT = Int

public open class McontextT(
    public var mcOnstack: RegisterT,
    public var mcGs: RegisterT,
    public var mcFs: RegisterT,
    public var mcEs: RegisterT,
    public var mcDs: RegisterT,
    public var mcEdi: RegisterT,
    public var mcEsi: RegisterT,
    public var mcEbp: RegisterT,
    public var mcIsp: RegisterT,
    public var mcEbx: RegisterT,
    public var mcEdx: RegisterT,
    public var mcEcx: RegisterT,
    public var mcEax: RegisterT,
    public var mcTrapno: RegisterT,
    public var mcErr: RegisterT,
    public var mcEip: RegisterT,
    public var mcCs: RegisterT,
    public var mcEflags: RegisterT,
    public var mcEsp: RegisterT,
    public var mcSs: RegisterT,
    public var mcLen: CInt,
    public var mcFpformat: CInt,
    public var mcOwnedfp: CInt,
    public var mcFlags: RegisterT,
    public var mcFpstate: MutableList<CInt>,
    public var mcFsbase: RegisterT,
    public var mcGsbase: RegisterT,
    public var mcXfpustate: RegisterT,
    public var mcXfpustateLen: RegisterT,
    public var mcSpare2: MutableList<CInt>,
) {
    public open fun clone(): McontextT = McontextT(mcOnstack, mcGs, mcFs, mcEs, mcDs, mcEdi, mcEsi, mcEbp, mcIsp, mcEbx, mcEdx, mcEcx, mcEax, mcTrapno, mcErr, mcEip, mcCs, mcEflags, mcEsp, mcSs, mcLen, mcFpformat, mcOwnedfp, mcFlags, mcFpstate.toMutableList(), mcFsbase, mcGsbase, mcXfpustate, mcXfpustateLen, mcSpare2.toMutableList())

    override fun toString(): String = "mcontext_t { mc_onstack: $mcOnstack, mc_gs: $mcGs, mc_fs: $mcFs, mc_es: $mcEs, mc_ds: $mcDs, mc_edi: $mcEdi, mc_esi: $mcEsi, mc_ebp: $mcEbp, mc_isp: $mcIsp, mc_ebx: $mcEbx, mc_edx: $mcEdx, mc_ecx: $mcEcx, mc_eax: $mcEax, mc_trapno: $mcTrapno, mc_err: $mcErr, mc_eip: $mcEip, mc_cs: $mcCs, mc_eflags: $mcEflags, mc_esp: $mcEsp, mc_ss: $mcSs, mc_len: $mcLen, mc_fpformat: $mcFpformat, mc_ownedfp: $mcOwnedfp, mc_flags: $mcFlags, mc_fpstate: $mcFpstate, mc_fsbase: $mcFsbase, mc_gsbase: $mcGsbase, mc_xfpustate: $mcXfpustate, mc_xfpustate_len: $mcXfpustateLen, mc_spare2: $mcSpare2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("mcOnstack", 4L, 4L),
                            FieldSpec("mcGs", 4L, 4L),
                            FieldSpec("mcFs", 4L, 4L),
                            FieldSpec("mcEs", 4L, 4L),
                            FieldSpec("mcDs", 4L, 4L),
                            FieldSpec("mcEdi", 4L, 4L),
                            FieldSpec("mcEsi", 4L, 4L),
                            FieldSpec("mcEbp", 4L, 4L),
                            FieldSpec("mcIsp", 4L, 4L),
                            FieldSpec("mcEbx", 4L, 4L),
                            FieldSpec("mcEdx", 4L, 4L),
                            FieldSpec("mcEcx", 4L, 4L),
                            FieldSpec("mcEax", 4L, 4L),
                            FieldSpec("mcTrapno", 4L, 4L),
                            FieldSpec("mcErr", 4L, 4L),
                            FieldSpec("mcEip", 4L, 4L),
                            FieldSpec("mcCs", 4L, 4L),
                            FieldSpec("mcEflags", 4L, 4L),
                            FieldSpec("mcEsp", 4L, 4L),
                            FieldSpec("mcSs", 4L, 4L),
                            FieldSpec("mcLen", 4L, 4L),
                            FieldSpec("mcFpformat", 4L, 4L),
                            FieldSpec("mcOwnedfp", 4L, 4L),
                            FieldSpec("mcFlags", 4L, 4L),
                            FieldSpec("mcFpstate", 512L, 4L),
                            FieldSpec("mcFsbase", 4L, 4L),
                            FieldSpec("mcGsbase", 4L, 4L),
                            FieldSpec("mcXfpustate", 4L, 4L),
                            FieldSpec("mcXfpustateLen", 4L, 4L),
                            FieldSpec("mcSpare2", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I32).readNative(addr + 52L),
                        (PrimitiveLayouts.I32).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 60L),
                        (PrimitiveLayouts.I32).readNative(addr + 64L),
                        (PrimitiveLayouts.I32).readNative(addr + 68L),
                        (PrimitiveLayouts.I32).readNative(addr + 72L),
                        (PrimitiveLayouts.I32).readNative(addr + 76L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 80L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 84L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 88L),
                        (PrimitiveLayouts.I32).readNative(addr + 92L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 128)).readNative(addr + 96L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + 608L),
                        (PrimitiveLayouts.I32).readNative(addr + 612L),
                        (PrimitiveLayouts.I32).readNative(addr + 616L),
                        (PrimitiveLayouts.I32).readNative(addr + 620L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).readNative(addr + 624L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.mcOnstack)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.mcGs)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.mcFs)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.mcEs)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.mcDs)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.mcEdi)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.mcEsi)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.mcEbp)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.mcIsp)
                    (PrimitiveLayouts.I32).writeNative(addr + 36L, value.mcEbx)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.mcEdx)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.mcEcx)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.mcEax)
                    (PrimitiveLayouts.I32).writeNative(addr + 52L, value.mcTrapno)
                    (PrimitiveLayouts.I32).writeNative(addr + 56L, value.mcErr)
                    (PrimitiveLayouts.I32).writeNative(addr + 60L, value.mcEip)
                    (PrimitiveLayouts.I32).writeNative(addr + 64L, value.mcCs)
                    (PrimitiveLayouts.I32).writeNative(addr + 68L, value.mcEflags)
                    (PrimitiveLayouts.I32).writeNative(addr + 72L, value.mcEsp)
                    (PrimitiveLayouts.I32).writeNative(addr + 76L, value.mcSs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 80L, value.mcLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 84L, value.mcFpformat)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 88L, value.mcOwnedfp)
                    (PrimitiveLayouts.I32).writeNative(addr + 92L, value.mcFlags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 128)).writeNative(addr + 96L, value.mcFpstate)
                    (PrimitiveLayouts.I32).writeNative(addr + 608L, value.mcFsbase)
                    (PrimitiveLayouts.I32).writeNative(addr + 612L, value.mcGsbase)
                    (PrimitiveLayouts.I32).writeNative(addr + 616L, value.mcXfpustate)
                    (PrimitiveLayouts.I32).writeNative(addr + 620L, value.mcXfpustateLen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 4)).writeNative(addr + 624L, value.mcSpare2)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

// 512 * 4
public val BIOCSRTIMEOUT: CUlong = 0x8008426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4008426eu.toCUlong()

public val KINFO_FILE_SIZE: CInt = 1392.toCInt()

public val TIOCTIMESTAMP: CUlong = 0x40087459u.toCUlong()

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
