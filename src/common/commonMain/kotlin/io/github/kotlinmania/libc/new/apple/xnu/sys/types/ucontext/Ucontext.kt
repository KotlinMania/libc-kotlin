// port-lint: source new/apple/xnu/sys/_types/_ucontext.rs
package io.github.kotlinmania.libc.new.apple.xnu.sys.types.ucontext

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.xnu.arm.mcontext.McontextT
import io.github.kotlinmania.libc.unix.bsd.apple.SigsetT
import io.github.kotlinmania.libc.unix.bsd.apple.StackT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `sys / _types / _ucontext.h`

public open class DarwinUcontext internal constructor(
    public var ucOnstack: CInt,
    public var ucSigmask: SigsetT,
    public var ucStack: StackT,
    ucLinkCtorArg: MutPtr,
    public var ucMcsize: Usize,
    ucMcontextCtorArg: McontextT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): DarwinUcontext = DarwinUcontext(ucOnstack, ucSigmask, ucStack.clone(), ucLink, ucMcsize, ucMcontext)

    override fun toString(): String = "__darwin_ucontext { uc_onstack: $ucOnstack, uc_sigmask: $ucSigmask, uc_stack: $ucStack, uc_link: $ucLink, uc_mcsize: $ucMcsize, uc_mcontext: $ucMcontext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinUcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinUcontext",
                    fields =
                        listOf(
                            FieldSpec("ucOnstack", 4L, 4L),
                            FieldSpec("ucSigmask", 4L, 4L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucMcsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ucMcontext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinUcontext(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcsize")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.ucOnstack)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ucSigmask)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcsize"), value.ucMcsize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinUcontext> = TYPE_LAYOUT

        public operator fun invoke(
            ucOnstack: CInt,
            ucSigmask: SigsetT,
            ucStack: StackT,
            ucLink: MutPtr,
            ucMcsize: Usize,
            ucMcontext: McontextT,
        ): DarwinUcontext =
            DarwinUcontext(
                ucOnstack = ucOnstack,
                ucSigmask = ucSigmask,
                ucStack = ucStack,
                ucLinkCtorArg = ucLink,
                ucMcsize = ucMcsize,
                ucMcontextCtorArg = ucMcontext,
            )
    }
}

public typealias UcontextT = DarwinUcontext
