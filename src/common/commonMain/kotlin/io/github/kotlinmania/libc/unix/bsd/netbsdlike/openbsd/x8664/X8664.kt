// port-lint: source unix/bsd/netbsdlike/openbsd/x86_64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.PT_FIRSTMACH
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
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

    override fun toString(): String = "sigcontext { sc_rdi: $scRdi, sc_rsi: $scRsi, sc_rdx: $scRdx, sc_rcx: $scRcx, sc_r8: $scR8, sc_r9: $scR9, sc_r10: $scR10, sc_r11: $scR11, sc_r12: $scR12, sc_r13: $scR13, sc_r14: $scR14, sc_r15: $scR15, sc_rbp: $scRbp, sc_rbx: $scRbx, sc_rax: $scRax, sc_gs: $scGs, sc_fs: $scFs, sc_es: $scEs, sc_ds: $scDs, sc_trapno: $scTrapno, sc_err: $scErr, sc_rip: $scRip, sc_cs: $scCs, sc_rflags: $scRflags, sc_rsp: $scRsp, sc_ss: $scSs, sc_fpstate: $scFpstate, __sc_unused: $scUnused, sc_mask: $scMask, sc_cookie: $scCookie }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("scRdi", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRsi", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRdx", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRcx", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR8", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR9", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR10", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR11", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR12", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR13", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR14", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scR15", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRbp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRbx", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRax", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scGs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scFs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scEs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scDs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scTrapno", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scErr", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRip", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scCs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRflags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scRsp", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scSs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("scFpstate", 8L, 8L),
                            FieldSpec("scUnused", 4L, 4L),
                            FieldSpec("scMask", 4L, 4L),
                            FieldSpec("scCookie", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRdi")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRsi")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRdx")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRcx")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR8")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR9")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR10")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR11")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR12")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR13")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR14")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR15")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRbp")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRbx")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRax")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scGs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scFs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scEs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scDs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scTrapno")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scErr")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRip")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCs")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRflags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRsp")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSs")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scFpstate")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scUnused")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scMask")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCookie")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRdi"), value.scRdi)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRsi"), value.scRsi)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRdx"), value.scRdx)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRcx"), value.scRcx)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR8"), value.scR8)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR9"), value.scR9)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR10"), value.scR10)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR11"), value.scR11)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR12"), value.scR12)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR13"), value.scR13)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR14"), value.scR14)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scR15"), value.scR15)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRbp"), value.scRbp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRbx"), value.scRbx)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRax"), value.scRax)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scGs"), value.scGs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scFs"), value.scFs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scEs"), value.scEs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scDs"), value.scDs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scTrapno"), value.scTrapno)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scErr"), value.scErr)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRip"), value.scRip)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCs"), value.scCs)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRflags"), value.scRflags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scRsp"), value.scRsp)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scSs"), value.scSs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scFpstate"), value.scFpstate)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scUnused"), value.scUnused)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scMask"), value.scMask)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scCookie"), value.scCookie)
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
    public open fun clone(): Fxsave64 = Fxsave64(fxFcw, fxFsw, fxFtw, fxUnused1, fxFop, fxRip, fxRdp, fxMxcsr, fxMxcsrMask, fxSt, fxXmm, fxUnused3.copyOf())

    override fun toString(): String = "fxsave64 { fx_fcw: $fxFcw, fx_fsw: $fxFsw, fx_ftw: $fxFtw, __fx_unused1: $fxUnused1, fx_fop: $fxFop, fx_rip: $fxRip, fx_rdp: $fxRdp, fx_mxcsr: $fxMxcsr, fx_mxcsr_mask: $fxMxcsrMask, fx_st: $fxSt, fx_xmm: $fxXmm, __fx_unused3: ${fxUnused3.asList()} }"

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

public val PT_STEP: CInt = PT_FIRSTMACH + 0.toCInt()

public val PT_GETREGS: CInt = PT_FIRSTMACH + 1.toCInt()

public val PT_SETREGS: CInt = PT_FIRSTMACH + 2.toCInt()

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 3.toCInt()

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 4.toCInt()

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
