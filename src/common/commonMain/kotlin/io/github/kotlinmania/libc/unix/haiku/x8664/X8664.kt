// port-lint: source unix/haiku/x86_64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.haiku.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.haiku.SigsetT
import io.github.kotlinmania.libc.unix.haiku.StackT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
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
    public var fpreg: List<UByteArray>,
    public var xmm: List<UByteArray>,
    public var reserved416511: UByteArray,
) {
    public open fun clone(): FpuState = FpuState(control, status, tag, opcode, rip, rdp, mxcsr, mscsrMask, fpreg, xmm, reserved416511)

    override fun toString(): String = "FpuState(control=$control, status=$status, tag=$tag, opcode=$opcode, rip=$rip, rdp=$rdp, mxcsr=$mxcsr, mscsrMask=$mscsrMask, fpreg=$fpreg, xmm=$xmm, reserved416511=$reserved416511)"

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
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("rdp", 8L, 8L),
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
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(8), 16)).readNative(addr + 32L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 16)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uByteArray(96)).readNative(addr + 416L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.control)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.status)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.tag)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.opcode)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rip)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.rdp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mxcsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.mscsrMask)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(8), 16)).writeNative(addr + 32L, value.fpreg)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 16)).writeNative(addr + 160L, value.xmm)
                    (PrimitiveArrayLayouts.uByteArray(96)).writeNative(addr + 416L, value.reserved416511)
                },
            )

        public fun typeLayout(): StructTypeLayout<FpuState> = TYPE_LAYOUT
    }
}

public open class XstateHdr(
    public var bv: CUlong,
    public var xcompBv: CUlong,
    public var reserved: UByteArray,
) {
    public open fun clone(): XstateHdr = XstateHdr(bv, xcompBv, reserved)

    override fun toString(): String = "XstateHdr(bv=$bv, xcompBv=$xcompBv, reserved=$reserved)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<XstateHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "XstateHdr",
                    fields =
                        listOf(
                            FieldSpec("bv", 8L, 8L),
                            FieldSpec("xcompBv", 8L, 8L),
                            FieldSpec("reserved", 48L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    XstateHdr(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(48)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.bv)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.xcompBv)
                    (PrimitiveArrayLayouts.uByteArray(48)).writeNative(addr + 16L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<XstateHdr> = TYPE_LAYOUT
    }
}

public open class Savefpu(
    public var fpFxsave: FpuState,
    public var fpXstate: XstateHdr,
    public var fpYmm: List<UByteArray>,
) {
    public open fun clone(): Savefpu = Savefpu(fpFxsave, fpXstate, fpYmm)

    override fun toString(): String = "Savefpu(fpFxsave=$fpFxsave, fpXstate=$fpXstate, fpYmm=$fpYmm)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Savefpu> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Savefpu",
                    fields =
                        listOf(
                            FieldSpec("fpFxsave", 512L, 8L),
                            FieldSpec("fpXstate", 64L, 8L),
                            FieldSpec("fpYmm", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Savefpu(
                        (FpuState.typeLayout()).readNative(addr),
                        (XstateHdr.typeLayout()).readNative(addr + 512L),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 16)).readNative(addr + 576L),
                    )
                },
                { addr, value ->
                    (FpuState.typeLayout()).writeNative(addr, value.fpFxsave)
                    (XstateHdr.typeLayout()).writeNative(addr + 512L, value.fpXstate)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 16)).writeNative(addr + 576L, value.fpYmm)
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

    override fun toString(): String = "McontextT(rax=$rax, rbx=$rbx, rcx=$rcx, rdx=$rdx, rdi=$rdi, rsi=$rsi, rbp=$rbp, r8=$r8, r9=$r9, r10=$r10, r11=$r11, r12=$r12, r13=$r13, r14=$r14, r15=$r15, rsp=$rsp, rip=$rip, rflags=$rflags, fpu=$fpu)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("rax", 8L, 8L),
                            FieldSpec("rbx", 8L, 8L),
                            FieldSpec("rcx", 8L, 8L),
                            FieldSpec("rdx", 8L, 8L),
                            FieldSpec("rdi", 8L, 8L),
                            FieldSpec("rsi", 8L, 8L),
                            FieldSpec("rbp", 8L, 8L),
                            FieldSpec("r8", 8L, 8L),
                            FieldSpec("r9", 8L, 8L),
                            FieldSpec("r10", 8L, 8L),
                            FieldSpec("r11", 8L, 8L),
                            FieldSpec("r12", 8L, 8L),
                            FieldSpec("r13", 8L, 8L),
                            FieldSpec("r14", 8L, 8L),
                            FieldSpec("r15", 8L, 8L),
                            FieldSpec("rsp", 8L, 8L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("rflags", 8L, 8L),
                            FieldSpec("fpu", 832L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (Savefpu.typeLayout()).readNative(addr + 144L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rax)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rbx)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.rcx)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.rdx)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.rdi)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.rsi)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.rbp)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.r8)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.r9)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.r10)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.r11)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.r12)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.r13)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.r14)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.r15)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.rsp)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.rip)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.rflags)
                    (Savefpu.typeLayout()).writeNative(addr + 144L, value.fpu)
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

    override fun toString(): String = "UcontextT(ucLink=$ucLink, ucSigmask=$ucSigmask, ucStack=$ucStack, ucMcontext=$ucMcontext)"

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
                            FieldSpec("ucMcontext", 976L, 8L),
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
