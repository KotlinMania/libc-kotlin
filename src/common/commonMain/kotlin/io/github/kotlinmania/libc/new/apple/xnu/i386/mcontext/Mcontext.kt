// port-lint: source new/apple/xnu/i386/_mcontext.rs
package io.github.kotlinmania.libc.new.apple.xnu.i386.mcontext

import io.github.kotlinmania.libc.new.apple.xnu.mach.i386.structs.DarwinX86ExceptionState64
import io.github.kotlinmania.libc.new.apple.xnu.mach.i386.structs.DarwinX86FloatState64
import io.github.kotlinmania.libc.new.apple.xnu.mach.i386.structs.DarwinX86ThreadState64
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `i386 / _mcontext.h`
//
// <https://github.com/apple-oss-distributions/xnu/blob/main/bsd/i386/_mcontext.h>

public open class DarwinMcontext64(
    public var es: DarwinX86ExceptionState64,
    public var ss: DarwinX86ThreadState64,
    public var fs: DarwinX86FloatState64,
) {
    public open fun clone(): DarwinMcontext64 = DarwinMcontext64(es.clone(), ss.clone(), fs.clone())

    override fun toString(): String = "__darwin_mcontext64 { __es: $es, __ss: $ss, __fs: $fs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinMcontext64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinMcontext64",
                    fields =
                        listOf(
                            FieldSpec("es", DarwinX86ExceptionState64.typeLayout().sizeBytes, DarwinX86ExceptionState64.typeLayout().alignBytes),
                            FieldSpec("ss", DarwinX86ThreadState64.typeLayout().sizeBytes, DarwinX86ThreadState64.typeLayout().alignBytes),
                            FieldSpec("fs", DarwinX86FloatState64.typeLayout().sizeBytes, DarwinX86FloatState64.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinMcontext64(
                        (DarwinX86ExceptionState64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("es")),
                        (DarwinX86ThreadState64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss")),
                        (DarwinX86FloatState64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fs")),
                    )
                },
                { addr, value ->
                    (DarwinX86ExceptionState64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("es"), value.es)
                    (DarwinX86ThreadState64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss"), value.ss)
                    (DarwinX86FloatState64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fs"), value.fs)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinMcontext64> = TYPE_LAYOUT
    }
}

public typealias McontextT = MutPtr
