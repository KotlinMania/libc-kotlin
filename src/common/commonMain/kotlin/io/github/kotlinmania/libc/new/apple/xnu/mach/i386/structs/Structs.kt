// port-lint: source new/apple/xnu/mach/i386/_structs.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.xnu.mach.i386.structs

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Header: `i386 / _structs.h`
//
// <https://github.com/apple-oss-distributions/xnu/blob/main/osfmk/mach/i386/_structs.h>

public open class DarwinMmstReg(
    public var mmstReg: UByteArray,
    public var mmstRsrv: UByteArray,
) {
    public open fun clone(): DarwinMmstReg = DarwinMmstReg(mmstReg, mmstRsrv)

    override fun toString(): String = "DarwinMmstReg(mmstReg=$mmstReg, mmstRsrv=$mmstRsrv)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinMmstReg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinMmstReg",
                    fields =
                        listOf(
                            FieldSpec("mmstReg", 10L, 1L),
                            FieldSpec("mmstRsrv", 6L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinMmstReg(
                        (PrimitiveArrayLayouts.uByteArray(10)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(10)).writeNative(addr, value.mmstReg)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 10L, value.mmstRsrv)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinMmstReg> = TYPE_LAYOUT
    }
}

public open class DarwinXmmReg(
    public var xmmReg: UByteArray,
) {
    public open fun clone(): DarwinXmmReg = DarwinXmmReg(xmmReg)

    override fun toString(): String = "DarwinXmmReg(xmmReg=$xmmReg)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinXmmReg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinXmmReg",
                    fields =
                        listOf(
                            FieldSpec("xmmReg", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinXmmReg(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.xmmReg)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinXmmReg> = TYPE_LAYOUT
    }
}

public open class DarwinX86ThreadState64(
    public var rax: ULong,
    public var rbx: ULong,
    public var rcx: ULong,
    public var rdx: ULong,
    public var rdi: ULong,
    public var rsi: ULong,
    public var rbp: ULong,
    public var rsp: ULong,
    public var r8: ULong,
    public var r9: ULong,
    public var r10: ULong,
    public var r11: ULong,
    public var r12: ULong,
    public var r13: ULong,
    public var r14: ULong,
    public var r15: ULong,
    public var rip: ULong,
    public var rflags: ULong,
    public var cs: ULong,
    public var fs: ULong,
    public var gs: ULong,
) {
    public open fun clone(): DarwinX86ThreadState64 = DarwinX86ThreadState64(rax, rbx, rcx, rdx, rdi, rsi, rbp, rsp, r8, r9, r10, r11, r12, r13, r14, r15, rip, rflags, cs, fs, gs)

    override fun toString(): String = "DarwinX86ThreadState64(rax=$rax, rbx=$rbx, rcx=$rcx, rdx=$rdx, rdi=$rdi, rsi=$rsi, rbp=$rbp, rsp=$rsp, r8=$r8, r9=$r9, r10=$r10, r11=$r11, r12=$r12, r13=$r13, r14=$r14, r15=$r15, rip=$rip, rflags=$rflags, cs=$cs, fs=$fs, gs=$gs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinX86ThreadState64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinX86ThreadState64",
                    fields =
                        listOf(
                            FieldSpec("rax", 8L, 8L),
                            FieldSpec("rbx", 8L, 8L),
                            FieldSpec("rcx", 8L, 8L),
                            FieldSpec("rdx", 8L, 8L),
                            FieldSpec("rdi", 8L, 8L),
                            FieldSpec("rsi", 8L, 8L),
                            FieldSpec("rbp", 8L, 8L),
                            FieldSpec("rsp", 8L, 8L),
                            FieldSpec("r8", 8L, 8L),
                            FieldSpec("r9", 8L, 8L),
                            FieldSpec("r10", 8L, 8L),
                            FieldSpec("r11", 8L, 8L),
                            FieldSpec("r12", 8L, 8L),
                            FieldSpec("r13", 8L, 8L),
                            FieldSpec("r14", 8L, 8L),
                            FieldSpec("r15", 8L, 8L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("rflags", 8L, 8L),
                            FieldSpec("cs", 8L, 8L),
                            FieldSpec("fs", 8L, 8L),
                            FieldSpec("gs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinX86ThreadState64(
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
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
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
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.rsp)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.r8)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.r9)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.r10)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.r11)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.r12)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.r13)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.r14)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.r15)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.rip)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.rflags)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.cs)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.fs)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.gs)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinX86ThreadState64> = TYPE_LAYOUT
    }
}

public open class DarwinX86ExceptionState64(
    public var trapno: UShort,
    public var cpu: UShort,
    public var err: UInt,
    public var faultvaddr: ULong,
) {
    public open fun clone(): DarwinX86ExceptionState64 = DarwinX86ExceptionState64(trapno, cpu, err, faultvaddr)

    override fun toString(): String = "DarwinX86ExceptionState64(trapno=$trapno, cpu=$cpu, err=$err, faultvaddr=$faultvaddr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinX86ExceptionState64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinX86ExceptionState64",
                    fields =
                        listOf(
                            FieldSpec("trapno", 2L, 2L),
                            FieldSpec("cpu", 2L, 2L),
                            FieldSpec("err", 4L, 4L),
                            FieldSpec("faultvaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinX86ExceptionState64(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.trapno)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.cpu)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.err)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.faultvaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinX86ExceptionState64> = TYPE_LAYOUT
    }
}

public open class DarwinX86FloatState64(
    public var fpuReserved: IntArray,
    public var fpuFcw: CShort,
    public var fpuFsw: CShort,
    public var fpuFtw: UByte,
    public var fpuRsrv1: UByte,
    public var fpuFop: UShort,
    public var fpuIp: UInt,
    public var fpuCs: UShort,
    public var fpuRsrv2: UShort,
    public var fpuDp: UInt,
    public var fpuDs: UShort,
    public var fpuRsrv3: UShort,
    public var fpuMxcsr: UInt,
    public var fpuMxcsrmask: UInt,
    public var fpuStmm0: DarwinMmstReg,
    public var fpuStmm1: DarwinMmstReg,
    public var fpuStmm2: DarwinMmstReg,
    public var fpuStmm3: DarwinMmstReg,
    public var fpuStmm4: DarwinMmstReg,
    public var fpuStmm5: DarwinMmstReg,
    public var fpuStmm6: DarwinMmstReg,
    public var fpuStmm7: DarwinMmstReg,
    public var fpuXmm0: DarwinXmmReg,
    public var fpuXmm1: DarwinXmmReg,
    public var fpuXmm2: DarwinXmmReg,
    public var fpuXmm3: DarwinXmmReg,
    public var fpuXmm4: DarwinXmmReg,
    public var fpuXmm5: DarwinXmmReg,
    public var fpuXmm6: DarwinXmmReg,
    public var fpuXmm7: DarwinXmmReg,
    public var fpuXmm8: DarwinXmmReg,
    public var fpuXmm9: DarwinXmmReg,
    public var fpuXmm10: DarwinXmmReg,
    public var fpuXmm11: DarwinXmmReg,
    public var fpuXmm12: DarwinXmmReg,
    public var fpuXmm13: DarwinXmmReg,
    public var fpuXmm14: DarwinXmmReg,
    public var fpuXmm15: DarwinXmmReg,
    // Note(apple): this field is actually [u8; 96], but defining it with a bigger type allows
    // us to auto-implement traits for it since the length of the array is less than 32
    public var fpuRsrv4: UIntArray,
    public var fpuReserved1: CInt,
) {
    public open fun clone(): DarwinX86FloatState64 = DarwinX86FloatState64(fpuReserved, fpuFcw, fpuFsw, fpuFtw, fpuRsrv1, fpuFop, fpuIp, fpuCs, fpuRsrv2, fpuDp, fpuDs, fpuRsrv3, fpuMxcsr, fpuMxcsrmask, fpuStmm0, fpuStmm1, fpuStmm2, fpuStmm3, fpuStmm4, fpuStmm5, fpuStmm6, fpuStmm7, fpuXmm0, fpuXmm1, fpuXmm2, fpuXmm3, fpuXmm4, fpuXmm5, fpuXmm6, fpuXmm7, fpuXmm8, fpuXmm9, fpuXmm10, fpuXmm11, fpuXmm12, fpuXmm13, fpuXmm14, fpuXmm15, fpuRsrv4, fpuReserved1)

    override fun toString(): String = "DarwinX86FloatState64(fpuReserved=$fpuReserved, fpuFcw=$fpuFcw, fpuFsw=$fpuFsw, fpuFtw=$fpuFtw, fpuRsrv1=$fpuRsrv1, fpuFop=$fpuFop, fpuIp=$fpuIp, fpuCs=$fpuCs, fpuRsrv2=$fpuRsrv2, fpuDp=$fpuDp, fpuDs=$fpuDs, fpuRsrv3=$fpuRsrv3, fpuMxcsr=$fpuMxcsr, fpuMxcsrmask=$fpuMxcsrmask, fpuStmm0=$fpuStmm0, fpuStmm1=$fpuStmm1, fpuStmm2=$fpuStmm2, fpuStmm3=$fpuStmm3, fpuStmm4=$fpuStmm4, fpuStmm5=$fpuStmm5, fpuStmm6=$fpuStmm6, fpuStmm7=$fpuStmm7, fpuXmm0=$fpuXmm0, fpuXmm1=$fpuXmm1, fpuXmm2=$fpuXmm2, fpuXmm3=$fpuXmm3, fpuXmm4=$fpuXmm4, fpuXmm5=$fpuXmm5, fpuXmm6=$fpuXmm6, fpuXmm7=$fpuXmm7, fpuXmm8=$fpuXmm8, fpuXmm9=$fpuXmm9, fpuXmm10=$fpuXmm10, fpuXmm11=$fpuXmm11, fpuXmm12=$fpuXmm12, fpuXmm13=$fpuXmm13, fpuXmm14=$fpuXmm14, fpuXmm15=$fpuXmm15, fpuRsrv4=$fpuRsrv4, fpuReserved1=$fpuReserved1)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinX86FloatState64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinX86FloatState64",
                    fields =
                        listOf(
                            FieldSpec("fpuReserved", 8L, 4L),
                            FieldSpec("fpuFcw", 2L, 2L),
                            FieldSpec("fpuFsw", 2L, 2L),
                            FieldSpec("fpuFtw", 1L, 1L),
                            FieldSpec("fpuRsrv1", 1L, 1L),
                            FieldSpec("fpuFop", 2L, 2L),
                            FieldSpec("fpuIp", 4L, 4L),
                            FieldSpec("fpuCs", 2L, 2L),
                            FieldSpec("fpuRsrv2", 2L, 2L),
                            FieldSpec("fpuDp", 4L, 4L),
                            FieldSpec("fpuDs", 2L, 2L),
                            FieldSpec("fpuRsrv3", 2L, 2L),
                            FieldSpec("fpuMxcsr", 4L, 4L),
                            FieldSpec("fpuMxcsrmask", 4L, 4L),
                            FieldSpec("fpuStmm0", 16L, 1L),
                            FieldSpec("fpuStmm1", 16L, 1L),
                            FieldSpec("fpuStmm2", 16L, 1L),
                            FieldSpec("fpuStmm3", 16L, 1L),
                            FieldSpec("fpuStmm4", 16L, 1L),
                            FieldSpec("fpuStmm5", 16L, 1L),
                            FieldSpec("fpuStmm6", 16L, 1L),
                            FieldSpec("fpuStmm7", 16L, 1L),
                            FieldSpec("fpuXmm0", 16L, 1L),
                            FieldSpec("fpuXmm1", 16L, 1L),
                            FieldSpec("fpuXmm2", 16L, 1L),
                            FieldSpec("fpuXmm3", 16L, 1L),
                            FieldSpec("fpuXmm4", 16L, 1L),
                            FieldSpec("fpuXmm5", 16L, 1L),
                            FieldSpec("fpuXmm6", 16L, 1L),
                            FieldSpec("fpuXmm7", 16L, 1L),
                            FieldSpec("fpuXmm8", 16L, 1L),
                            FieldSpec("fpuXmm9", 16L, 1L),
                            FieldSpec("fpuXmm10", 16L, 1L),
                            FieldSpec("fpuXmm11", 16L, 1L),
                            FieldSpec("fpuXmm12", 16L, 1L),
                            FieldSpec("fpuXmm13", 16L, 1L),
                            FieldSpec("fpuXmm14", 16L, 1L),
                            FieldSpec("fpuXmm15", 16L, 1L),
                            FieldSpec("fpuRsrv4", 96L, 4L),
                            FieldSpec("fpuReserved1", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinX86FloatState64(
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 8L),
                        (PrimitiveLayouts.I16).readNative(addr + 10L),
                        (PrimitiveLayouts.U8).readNative(addr + 12L),
                        (PrimitiveLayouts.U8).readNative(addr + 13L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U16).readNative(addr + 28L),
                        (PrimitiveLayouts.U16).readNative(addr + 30L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 40L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 56L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 72L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 88L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 104L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 120L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 136L),
                        (DarwinMmstReg.typeLayout()).readNative(addr + 152L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 168L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 184L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 200L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 216L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 232L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 248L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 264L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 280L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 296L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 312L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 328L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 344L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 360L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 376L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 392L),
                        (DarwinXmmReg.typeLayout()).readNative(addr + 408L),
                        (PrimitiveArrayLayouts.uIntArray(24)).readNative(addr + 424L),
                        (PrimitiveLayouts.I32).readNative(addr + 520L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, value.fpuReserved)
                    (PrimitiveLayouts.I16).writeNative(addr + 8L, value.fpuFcw)
                    (PrimitiveLayouts.I16).writeNative(addr + 10L, value.fpuFsw)
                    (PrimitiveLayouts.U8).writeNative(addr + 12L, value.fpuFtw)
                    (PrimitiveLayouts.U8).writeNative(addr + 13L, value.fpuRsrv1)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.fpuFop)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.fpuIp)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.fpuCs)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.fpuRsrv2)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.fpuDp)
                    (PrimitiveLayouts.U16).writeNative(addr + 28L, value.fpuDs)
                    (PrimitiveLayouts.U16).writeNative(addr + 30L, value.fpuRsrv3)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.fpuMxcsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.fpuMxcsrmask)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 40L, value.fpuStmm0)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 56L, value.fpuStmm1)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 72L, value.fpuStmm2)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 88L, value.fpuStmm3)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 104L, value.fpuStmm4)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 120L, value.fpuStmm5)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 136L, value.fpuStmm6)
                    (DarwinMmstReg.typeLayout()).writeNative(addr + 152L, value.fpuStmm7)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 168L, value.fpuXmm0)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 184L, value.fpuXmm1)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 200L, value.fpuXmm2)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 216L, value.fpuXmm3)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 232L, value.fpuXmm4)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 248L, value.fpuXmm5)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 264L, value.fpuXmm6)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 280L, value.fpuXmm7)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 296L, value.fpuXmm8)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 312L, value.fpuXmm9)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 328L, value.fpuXmm10)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 344L, value.fpuXmm11)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 360L, value.fpuXmm12)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 376L, value.fpuXmm13)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 392L, value.fpuXmm14)
                    (DarwinXmmReg.typeLayout()).writeNative(addr + 408L, value.fpuXmm15)
                    (PrimitiveArrayLayouts.uIntArray(24)).writeNative(addr + 424L, value.fpuRsrv4)
                    (PrimitiveLayouts.I32).writeNative(addr + 520L, value.fpuReserved1)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinX86FloatState64> = TYPE_LAYOUT
    }
}
