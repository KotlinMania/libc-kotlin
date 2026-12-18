// port-lint: source unix/haiku/x86_64.rs
package io.github.kotlinmania.libc.unix.haiku.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.haiku.SigsetT
import io.github.kotlinmania.libc.unix.haiku.StackT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class FpuState(
    public var control: CUshort,
    public var status: CUshort,
    public var tag: CUshort,
    public var opcode: CUshort,
    public var rip: CUlong,
    public var rdp: CUlong,
    public var mxcsr: CUint,
    public var mscsrMask: CUint,
    public var fpreg: List<MutableList<CUchar>>,
    public var xmm: List<MutableList<CUchar>>,
    public var reserved416511: MutableList<CUchar>,
) {
    public open fun clone(): FpuState = FpuState(control, status, tag, opcode, rip, rdp, mxcsr, mscsrMask, fpreg, xmm, reserved416511.toMutableList())

    override fun toString(): String = "fpu_state { control: $control, status: $status, tag: $tag, opcode: $opcode, rip: $rip, rdp: $rdp, mxcsr: $mxcsr, mscsr_mask: $mscsrMask, _fpreg: $fpreg, _xmm: $xmm, _reserved_416_511: $reserved416511 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FpuState> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FpuState",
                    fields =
                        listOf(
                            FieldSpec("control", 2L, 2L),
                            FieldSpec("status", 2L, 2L),
                            FieldSpec("tag", 2L, 2L),
                            FieldSpec("opcode", 2L, 2L),
                            FieldSpec("rip", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rdp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("mscsrMask", 4L, 4L),
                            FieldSpec("fpreg", 128L, 1L),
                            FieldSpec("xmm", 256L, 1L),
                            FieldSpec("reserved416511", 96L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FpuState(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdp")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mxcsr")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mscsrMask")),
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 8), 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpreg")).map { it.toMutableList() },
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xmm")).map { it.toMutableList() },
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 96)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved416511")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.control)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.status)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.tag)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.opcode)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip"), value.rip)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdp"), value.rdp)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mxcsr"), value.mxcsr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mscsrMask"), value.mscsrMask)
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 8), 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpreg"), value.fpreg)
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xmm"), value.xmm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 96)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved416511"), value.reserved416511)
                },
            )

        public fun typeLayout(): StructTypeLayout<FpuState> = TYPE_LAYOUT
    }
}

public open class XstateHdr(
    public var bv: CUlong,
    public var xcompBv: CUlong,
    public var reserved: MutableList<CUchar>,
) {
    public open fun clone(): XstateHdr = XstateHdr(bv, xcompBv, reserved.toMutableList())

    override fun toString(): String = "xstate_hdr { bv: $bv, xcomp_bv: $xcompBv, _reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XstateHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XstateHdr",
                    fields =
                        listOf(
                            FieldSpec("bv", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("xcompBv", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("reserved", 48L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XstateHdr(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bv")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xcompBv")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 48)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bv"), value.bv)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xcompBv"), value.xcompBv)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 48)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<XstateHdr> = TYPE_LAYOUT
    }
}

public open class Savefpu(
    public var fpFxsave: FpuState,
    public var fpXstate: XstateHdr,
    public var fpYmm: List<MutableList<CUchar>>,
) {
    public open fun clone(): Savefpu = Savefpu(fpFxsave, fpXstate, fpYmm)

    override fun toString(): String = "savefpu { fp_fxsave: $fpFxsave, fp_xstate: $fpXstate, _fp_ymm: $fpYmm }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Savefpu> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Savefpu",
                    fields =
                        listOf(
                            FieldSpec("fpFxsave", FpuState.typeLayout().sizeBytes, FpuState.typeLayout().alignBytes),
                            FieldSpec("fpXstate", XstateHdr.typeLayout().sizeBytes, XstateHdr.typeLayout().alignBytes),
                            FieldSpec("fpYmm", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Savefpu(
                        (FpuState.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpFxsave")),
                        (XstateHdr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpXstate")),
                        (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpYmm")).map { it.toMutableList() },
                    )
                },
                { addr, value ->
                    (FpuState.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpFxsave"), value.fpFxsave)
                    (XstateHdr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpXstate"), value.fpXstate)
                    (fixedListTypeLayout(fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16), 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpYmm"), value.fpYmm)
                },
            )

        public fun typeLayout(): StructTypeLayout<Savefpu> = TYPE_LAYOUT
    }
}

public open class McontextT(
    public var rax: CUlong,
    public var rbx: CUlong,
    public var rcx: CUlong,
    public var rdx: CUlong,
    public var rdi: CUlong,
    public var rsi: CUlong,
    public var rbp: CUlong,
    public var r8: CUlong,
    public var r9: CUlong,
    public var r10: CUlong,
    public var r11: CUlong,
    public var r12: CUlong,
    public var r13: CUlong,
    public var r14: CUlong,
    public var r15: CUlong,
    public var rsp: CUlong,
    public var rip: CUlong,
    public var rflags: CUlong,
    public var fpu: Savefpu,
) {
    public open fun clone(): McontextT = McontextT(rax, rbx, rcx, rdx, rdi, rsi, rbp, r8, r9, r10, r11, r12, r13, r14, r15, rsp, rip, rflags, fpu)

    override fun toString(): String = "mcontext_t { rax: $rax, rbx: $rbx, rcx: $rcx, rdx: $rdx, rdi: $rdi, rsi: $rsi, rbp: $rbp, r8: $r8, r9: $r9, r10: $r10, r11: $r11, r12: $r12, r13: $r13, r14: $r14, r15: $r15, rsp: $rsp, rip: $rip, rflags: $rflags, fpu: $fpu }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("rax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rbx", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rcx", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rdx", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rdi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rsi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rbp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r8", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r9", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r10", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r11", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r12", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r13", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r14", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r15", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rsp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rip", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rflags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fpu", Savefpu.typeLayout().sizeBytes, Savefpu.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rax")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbx")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rcx")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdx")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r8")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r9")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r10")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r11")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r12")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r13")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r14")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r15")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rflags")),
                        (Savefpu.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpu")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rax"), value.rax)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbx"), value.rbx)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rcx"), value.rcx)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdx"), value.rdx)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdi"), value.rdi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsi"), value.rsi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbp"), value.rbp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r8"), value.r8)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r9"), value.r9)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r10"), value.r10)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r11"), value.r11)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r12"), value.r12)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r13"), value.r13)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r14"), value.r14)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r15"), value.r15)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsp"), value.rsp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip"), value.rip)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rflags"), value.rflags)
                    (Savefpu.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fpu"), value.fpu)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    ucLinkCtorArg: MutPtr,
    public var ucSigmask: SigsetT,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucLink, ucSigmask, ucStack, ucMcontext)

    override fun toString(): String = "ucontext_t { uc_link: $ucLink, uc_sigmask: $ucSigmask, uc_stack: $ucStack, uc_mcontext: $ucMcontext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucSigmask", 8L, 8L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucMcontext", McontextT.typeLayout().sizeBytes, McontextT.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ucLink)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ucSigmask)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucLink: MutPtr,
            ucSigmask: SigsetT,
            ucStack: StackT,
            ucMcontext: McontextT,
        ): UcontextT =
            UcontextT(
                ucLinkCtorArg = ucLink,
                ucSigmask = ucSigmask,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
            )
    }
}
