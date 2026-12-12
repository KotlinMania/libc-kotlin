// port-lint: source unix/bsd/netbsdlike/netbsd/x86_64.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.StackT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.PT_FIRSTMACH
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SigsetT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias CGregT = ULong

public typealias CpuSimpleLockNvT = CUchar

// Note(alignment): Type is `__aligned(8)`
public typealias FpregsetT = UByteArray

public open class McontextT(
    public var gregs: ULongArray,
    public var mcTlsbase: CGregT,
    public var fpregs: FpregsetT,
) {
    public open fun clone(): McontextT = McontextT(gregs, mcTlsbase, fpregs)

    override fun toString(): String = "McontextT(gregs=$gregs, mcTlsbase=$mcTlsbase, fpregs=$fpregs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 208L, 8L),
                            FieldSpec("mcTlsbase", 8L, 8L),
                            FieldSpec("fpregs", 512L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.uLongArray(26)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 208L),
                        (PrimitiveArrayLayouts.uByteArray(512)).readNative(addr + 216L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(26)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.U64).writeNative(addr + 208L, value.mcTlsbase)
                    (PrimitiveArrayLayouts.uByteArray(512)).writeNative(addr + 216L, value.fpregs)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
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
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucFlags", 4L, 4L),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucMcontext", 728L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ucLink)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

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

public val PT_STEP: CInt = PT_FIRSTMACH + 0

public val PT_GETREGS: CInt = PT_FIRSTMACH + 1

public val PT_SETREGS: CInt = PT_FIRSTMACH + 2

public val PT_GETFPREGS: CInt = PT_FIRSTMACH + 3

public val PT_SETFPREGS: CInt = PT_FIRSTMACH + 4

public val REG_RDI: CInt = 0

public val REG_RSI: CInt = 1

public val REG_RDX: CInt = 2

public val REG_RCX: CInt = 3

public val REG_R8: CInt = 4

public val REG_R9: CInt = 5

public val REG_R10: CInt = 6

public val REG_R11: CInt = 7

public val REG_R12: CInt = 8

public val REG_R13: CInt = 9

public val REG_R14: CInt = 10

public val REG_R15: CInt = 11

public val REG_RBP: CInt = 12

public val REG_RBX: CInt = 13

public val REG_RAX: CInt = 14

public val REG_GS: CInt = 15

public val REG_FS: CInt = 16

public val REG_ES: CInt = 17

public val REG_DS: CInt = 18

public val REG_TRAPNO: CInt = 19

public val REG_ERR: CInt = 20

public val REG_RIP: CInt = 21

public val REG_CS: CInt = 22

public val REG_RFLAGS: CInt = 23

public val REG_RSP: CInt = 24

public val REG_SS: CInt = 25

public val ALIGNBYTES: Int = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.I64) - 1
