// port-lint: source unix/bsd/netbsdlike/openbsd/x86_64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.PT_FIRSTMACH
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias UcontextT = Sigcontext

public open class Sigcontext internal constructor(
    public var scRdi: CLong,
    public var scRsi: CLong,
    public var scRdx: CLong,
    public var scRcx: CLong,
    public var scR8: CLong,
    public var scR9: CLong,
    public var scR10: CLong,
    public var scR11: CLong,
    public var scR12: CLong,
    public var scR13: CLong,
    public var scR14: CLong,
    public var scR15: CLong,
    public var scRbp: CLong,
    public var scRbx: CLong,
    public var scRax: CLong,
    public var scGs: CLong,
    public var scFs: CLong,
    public var scEs: CLong,
    public var scDs: CLong,
    public var scTrapno: CLong,
    public var scErr: CLong,
    public var scRip: CLong,
    public var scCs: CLong,
    public var scRflags: CLong,
    public var scRsp: CLong,
    public var scSs: CLong,
    scFpstateCtorArg: MutPtr,
    public var scUnused: CInt,
    public var scMask: CInt,
    public var scCookie: CLong,
) {
    public var scFpstate: MutPtr = scFpstateCtorArg
        internal set

    public open fun clone(): Sigcontext = Sigcontext(scRdi, scRsi, scRdx, scRcx, scR8, scR9, scR10, scR11, scR12, scR13, scR14, scR15, scRbp, scRbx, scRax, scGs, scFs, scEs, scDs, scTrapno, scErr, scRip, scCs, scRflags, scRsp, scSs, scFpstate, scUnused, scMask, scCookie)

    override fun toString(): String = "Sigcontext(scRdi=$scRdi, scRsi=$scRsi, scRdx=$scRdx, scRcx=$scRcx, scR8=$scR8, scR9=$scR9, scR10=$scR10, scR11=$scR11, scR12=$scR12, scR13=$scR13, scR14=$scR14, scR15=$scR15, scRbp=$scRbp, scRbx=$scRbx, scRax=$scRax, scGs=$scGs, scFs=$scFs, scEs=$scEs, scDs=$scDs, scTrapno=$scTrapno, scErr=$scErr, scRip=$scRip, scCs=$scCs, scRflags=$scRflags, scRsp=$scRsp, scSs=$scSs, scFpstate=$scFpstate, scUnused=$scUnused, scMask=$scMask, scCookie=$scCookie)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("scRdi", 8L, 8L),
                            FieldSpec("scRsi", 8L, 8L),
                            FieldSpec("scRdx", 8L, 8L),
                            FieldSpec("scRcx", 8L, 8L),
                            FieldSpec("scR8", 8L, 8L),
                            FieldSpec("scR9", 8L, 8L),
                            FieldSpec("scR10", 8L, 8L),
                            FieldSpec("scR11", 8L, 8L),
                            FieldSpec("scR12", 8L, 8L),
                            FieldSpec("scR13", 8L, 8L),
                            FieldSpec("scR14", 8L, 8L),
                            FieldSpec("scR15", 8L, 8L),
                            FieldSpec("scRbp", 8L, 8L),
                            FieldSpec("scRbx", 8L, 8L),
                            FieldSpec("scRax", 8L, 8L),
                            FieldSpec("scGs", 8L, 8L),
                            FieldSpec("scFs", 8L, 8L),
                            FieldSpec("scEs", 8L, 8L),
                            FieldSpec("scDs", 8L, 8L),
                            FieldSpec("scTrapno", 8L, 8L),
                            FieldSpec("scErr", 8L, 8L),
                            FieldSpec("scRip", 8L, 8L),
                            FieldSpec("scCs", 8L, 8L),
                            FieldSpec("scRflags", 8L, 8L),
                            FieldSpec("scRsp", 8L, 8L),
                            FieldSpec("scSs", 8L, 8L),
                            FieldSpec("scFpstate", 8L, 8L),
                            FieldSpec("scUnused", 4L, 4L),
                            FieldSpec("scMask", 4L, 4L),
                            FieldSpec("scCookie", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I64).readNative(addr + 144L),
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
                        (PrimitiveLayouts.I64).readNative(addr + 168L),
                        (PrimitiveLayouts.I64).readNative(addr + 176L),
                        (PrimitiveLayouts.I64).readNative(addr + 184L),
                        (PrimitiveLayouts.I64).readNative(addr + 192L),
                        (PrimitiveLayouts.I64).readNative(addr + 200L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 208L),
                        (PrimitiveLayouts.I32).readNative(addr + 216L),
                        (PrimitiveLayouts.I32).readNative(addr + 220L),
                        (PrimitiveLayouts.I64).readNative(addr + 224L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.scRdi)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.scRsi)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.scRdx)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.scRcx)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.scR8)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.scR9)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.scR10)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.scR11)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.scR12)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.scR13)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.scR14)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.scR15)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.scRbp)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.scRbx)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.scRax)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.scGs)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.scFs)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.scEs)
                    (PrimitiveLayouts.I64).writeNative(addr + 144L, value.scDs)
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.scTrapno)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.scErr)
                    (PrimitiveLayouts.I64).writeNative(addr + 168L, value.scRip)
                    (PrimitiveLayouts.I64).writeNative(addr + 176L, value.scCs)
                    (PrimitiveLayouts.I64).writeNative(addr + 184L, value.scRflags)
                    (PrimitiveLayouts.I64).writeNative(addr + 192L, value.scRsp)
                    (PrimitiveLayouts.I64).writeNative(addr + 200L, value.scSs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 208L, value.scFpstate)
                    (PrimitiveLayouts.I32).writeNative(addr + 216L, value.scUnused)
                    (PrimitiveLayouts.I32).writeNative(addr + 220L, value.scMask)
                    (PrimitiveLayouts.I64).writeNative(addr + 224L, value.scCookie)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigcontext> = TYPE_LAYOUT

        public operator fun invoke(
            scRdi: CLong,
            scRsi: CLong,
            scRdx: CLong,
            scRcx: CLong,
            scR8: CLong,
            scR9: CLong,
            scR10: CLong,
            scR11: CLong,
            scR12: CLong,
            scR13: CLong,
            scR14: CLong,
            scR15: CLong,
            scRbp: CLong,
            scRbx: CLong,
            scRax: CLong,
            scGs: CLong,
            scFs: CLong,
            scEs: CLong,
            scDs: CLong,
            scTrapno: CLong,
            scErr: CLong,
            scRip: CLong,
            scCs: CLong,
            scRflags: CLong,
            scRsp: CLong,
            scSs: CLong,
            scFpstate: MutPtr,
            scUnused: CInt,
            scMask: CInt,
            scCookie: CLong,
        ): Sigcontext =
            Sigcontext(
                scRdi = scRdi,
                scRsi = scRsi,
                scRdx = scRdx,
                scRcx = scRcx,
                scR8 = scR8,
                scR9 = scR9,
                scR10 = scR10,
                scR11 = scR11,
                scR12 = scR12,
                scR13 = scR13,
                scR14 = scR14,
                scR15 = scR15,
                scRbp = scRbp,
                scRbx = scRbx,
                scRax = scRax,
                scGs = scGs,
                scFs = scFs,
                scEs = scEs,
                scDs = scDs,
                scTrapno = scTrapno,
                scErr = scErr,
                scRip = scRip,
                scCs = scCs,
                scRflags = scRflags,
                scRsp = scRsp,
                scSs = scSs,
                scFpstateCtorArg = scFpstate,
                scUnused = scUnused,
                scMask = scMask,
                scCookie = scCookie,
            )
    }
}

public open class Fxsave64(
    public var fxFcw: UShort,
    public var fxFsw: UShort,
    public var fxFtw: UByte,
    public var fxUnused1: UByte,
    public var fxFop: UShort,
    public var fxRip: ULong,
    public var fxRdp: ULong,
    public var fxMxcsr: UInt,
    public var fxMxcsrMask: UInt,
    public var fxSt: List<ULongArray>,
    public var fxXmm: List<ULongArray>,
    public var fxUnused3: UByteArray,
) {
    public open fun clone(): Fxsave64 = Fxsave64(fxFcw, fxFsw, fxFtw, fxUnused1, fxFop, fxRip, fxRdp, fxMxcsr, fxMxcsrMask, fxSt, fxXmm, fxUnused3)

    override fun toString(): String = "Fxsave64(fxFcw=$fxFcw, fxFsw=$fxFsw, fxFtw=$fxFtw, fxUnused1=$fxUnused1, fxFop=$fxFop, fxRip=$fxRip, fxRdp=$fxRdp, fxMxcsr=$fxMxcsr, fxMxcsrMask=$fxMxcsrMask, fxSt=$fxSt, fxXmm=$fxXmm, fxUnused3=$fxUnused3)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Fxsave64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Fxsave64",
                    fields =
                        listOf(
                            FieldSpec("fxFcw", 2L, 2L),
                            FieldSpec("fxFsw", 2L, 2L),
                            FieldSpec("fxFtw", 1L, 1L),
                            FieldSpec("fxUnused1", 1L, 1L),
                            FieldSpec("fxFop", 2L, 2L),
                            FieldSpec("fxRip", 8L, 8L),
                            FieldSpec("fxRdp", 8L, 8L),
                            FieldSpec("fxMxcsr", 4L, 4L),
                            FieldSpec("fxMxcsrMask", 4L, 4L),
                            FieldSpec("fxSt", 128L, 8L),
                            FieldSpec("fxXmm", 256L, 8L),
                            FieldSpec("fxUnused3", 96L, 1L),
                        ),
                    repr = ReprKind.C,
                    packedAlign = 1L,
                ),
                { addr ->
                    Fxsave64(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uLongArray(2), 8)).readNative(addr + 32L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uLongArray(2), 16)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uByteArray(96)).readNative(addr + 416L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.fxFcw)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.fxFsw)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.fxFtw)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.fxUnused1)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fxFop)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fxRip)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fxRdp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.fxMxcsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.fxMxcsrMask)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uLongArray(2), 8)).writeNative(addr + 32L, value.fxSt)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uLongArray(2), 16)).writeNative(addr + 160L, value.fxXmm)
                    (PrimitiveArrayLayouts.uByteArray(96)).writeNative(addr + 416L, value.fxUnused3)
                },
            )

        public fun typeLayout(): StructTypeLayout<Fxsave64> = TYPE_LAYOUT
    }
}

public val MAX_PAGE_SHIFT: UInt = 12u

public val PT_STEP: CInt = PT_FIRSTMACH + 0

public val PT_GETREGS: CInt = PT_FIRSTMACH + 1

public val PT_SETREGS: CInt = PT_FIRSTMACH + 2

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 3

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 4

public val ALIGNBYTES: Int = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.I64) - 1
