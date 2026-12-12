@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android.b32.x86

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.linuxlike.android.StackT
import io.github.kotlinmania.libc.unix.linuxlike.android.b32.Sigset64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b32.SigsetT
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public open class LibcFpreg(
    public var significand: UShortArray,
    public var exponent: UShort,
) {
    public open fun clone(): LibcFpreg = LibcFpreg(significand, exponent)

    override fun toString(): String = "LibcFpreg(significand=$significand, exponent=$exponent)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpreg",
                    fields =
                        listOf(
                            FieldSpec("significand", 8L, 2L),
                            FieldSpec("exponent", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpreg(
                        (PrimitiveArrayLayouts.uShortArray(4)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uShortArray(4)).writeNative(addr, value.significand)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.exponent)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpreg> = TYPE_LAYOUT
    }
}

public open class LibcFpstate(
    public var cw: CUlong,
    public var sw: CUlong,
    public var tag: CUlong,
    public var ipoff: CUlong,
    public var cssel: CUlong,
    public var dataoff: CUlong,
    public var datasel: CUlong,
    public var st: List<LibcFpreg>,
    public var status: CUlong,
) {
    public open fun clone(): LibcFpstate = LibcFpstate(cw, sw, tag, ipoff, cssel, dataoff, datasel, st, status)

    override fun toString(): String = "LibcFpstate(cw=$cw, sw=$sw, tag=$tag, ipoff=$ipoff, cssel=$cssel, dataoff=$dataoff, datasel=$datasel, st=$st, status=$status)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpstate> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpstate",
                    fields =
                        listOf(
                            FieldSpec("cw", 8L, 8L),
                            FieldSpec("sw", 8L, 8L),
                            FieldSpec("tag", 8L, 8L),
                            FieldSpec("ipoff", 8L, 8L),
                            FieldSpec("cssel", 8L, 8L),
                            FieldSpec("dataoff", 8L, 8L),
                            FieldSpec("datasel", 8L, 8L),
                            FieldSpec("st", 80L, 2L),
                            FieldSpec("status", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpstate(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (fixedListTypeLayout(LibcFpreg.typeLayout(), 8)).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.cw)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.sw)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.tag)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ipoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.cssel)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.dataoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.datasel)
                    (fixedListTypeLayout(LibcFpreg.typeLayout(), 8)).writeNative(addr + 56L, value.st)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.status)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpstate> = TYPE_LAYOUT
    }
}

public open class McontextT internal constructor(
    public var gregs: IntArray,
    fpregsCtorArg: MutPtr,
    public var oldmask: CUlong,
    public var cr2: CUlong,
) {
    public var fpregs: MutPtr = fpregsCtorArg
        internal set

    public open fun clone(): McontextT = McontextT(gregs, fpregs, oldmask, cr2)

    override fun toString(): String = "McontextT(gregs=$gregs, fpregs=$fpregs, oldmask=$oldmask, cr2=$cr2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 76L, 4L),
                            FieldSpec("fpregs", 8L, 8L),
                            FieldSpec("oldmask", 8L, 8L),
                            FieldSpec("cr2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.intArray(19)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.intArray(19)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 80L, value.fpregs)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.oldmask)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.cr2)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT

        public operator fun invoke(
            gregs: IntArray,
            fpregs: MutPtr,
            oldmask: CUlong,
            cr2: CUlong,
        ): McontextT =
            McontextT(
                gregs = gregs,
                fpregsCtorArg = fpregs,
                oldmask = oldmask,
                cr2 = cr2,
            )
    }
}

public open class CAnonymousUcSigmaskWithPadding(
    public var ucSigmask: SigsetT,
    // Android has a wrong (smaller) sigsetT on x86.
    public var paddingRtSigset: UInt,
) {
    public open fun clone(): CAnonymousUcSigmaskWithPadding = CAnonymousUcSigmaskWithPadding(ucSigmask, paddingRtSigset)

    override fun toString(): String = "CAnonymousUcSigmaskWithPadding(ucSigmask=$ucSigmask, paddingRtSigset=$paddingRtSigset)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousUcSigmaskWithPadding> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousUcSigmaskWithPadding",
                    fields =
                        listOf(
                            FieldSpec("ucSigmask", 8L, 8L),
                            FieldSpec("paddingRtSigset", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousUcSigmaskWithPadding(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ucSigmask)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.paddingRtSigset)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousUcSigmaskWithPadding> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmaskCAnonymousUnion: CAnonymousUcSigmask,
    public var paddingRtSigset: UInt,
    public var fpregsMem: LibcFpstate,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack, ucMcontext, ucSigmaskCAnonymousUnion, paddingRtSigset, fpregsMem)

    override fun toString(): String = "UcontextT(ucFlags=$ucFlags, ucLink=$ucLink, ucStack=$ucStack, ucMcontext=$ucMcontext, ucSigmaskCAnonymousUnion=$ucSigmaskCAnonymousUnion, paddingRtSigset=$paddingRtSigset, fpregsMem=$fpregsMem)"

    public companion object {
        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmaskCAnonymousUnion: CAnonymousUcSigmask,
            paddingRtSigset: UInt,
            fpregsMem: LibcFpstate,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmaskCAnonymousUnion = ucSigmaskCAnonymousUnion,
                paddingRtSigset = paddingRtSigset,
                fpregsMem = fpregsMem,
            )
    }
}

public open class CAnonymousUcSigmask(
    public var ucSigmask: CAnonymousUcSigmaskWithPadding? = null,
    public var ucSigmask64: Sigset64T? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_uc_sigmask").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousUcSigmask): Boolean = this.ucSigmask == other.ucSigmask

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.ucSigmask!!).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousUcSigmask -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousUcSigmask> =
            object : TypeLayout<CAnonymousUcSigmask> {
                override val alignBytes: Long = listOf((CAnonymousUcSigmaskWithPadding.typeLayout()).alignBytes, (Sigset64T.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CAnonymousUcSigmaskWithPadding.typeLayout()).sizeBytes, (Sigset64T.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousUcSigmask =
                    CAnonymousUcSigmask(ucSigmask = (CAnonymousUcSigmaskWithPadding.typeLayout()).readNative(addr), ucSigmask64 = (Sigset64T.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousUcSigmask) {
                    value.ucSigmask?.let { (CAnonymousUcSigmaskWithPadding.typeLayout()).writeNative(addr, it) }
                    value.ucSigmask64?.let { (Sigset64T.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout(),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(2), 8L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
