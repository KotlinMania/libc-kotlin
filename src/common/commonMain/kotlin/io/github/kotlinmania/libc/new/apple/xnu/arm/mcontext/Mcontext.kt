// port-lint: source new/apple/xnu/arm/_mcontext.rs
package io.github.kotlinmania.libc.new.apple.xnu.arm.mcontext

import io.github.kotlinmania.libc.new.apple.xnu.mach.arm.structs.DarwinArmExceptionState64
import io.github.kotlinmania.libc.new.apple.xnu.mach.arm.structs.DarwinArmNeonState64
import io.github.kotlinmania.libc.new.apple.xnu.mach.arm.structs.DarwinArmThreadState64
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `arm / _mcontext.h`
//
// <https://github.com/apple-oss-distributions/xnu/blob/main/bsd/arm/_mcontext.h>

public open class DarwinMcontext64(
    public var es: DarwinArmExceptionState64,
    public var ss: DarwinArmThreadState64,
    public var ns: DarwinArmNeonState64,
) {
    public open fun clone(): DarwinMcontext64 = DarwinMcontext64(es.clone(), ss.clone(), ns.clone())

    override fun toString(): String = "__darwin_mcontext64 { __es: $es, __ss: $ss, __ns: $ns }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DarwinMcontext64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DarwinMcontext64",
                    fields =
                        listOf(
                            FieldSpec("es", DarwinArmExceptionState64.typeLayout().sizeBytes, DarwinArmExceptionState64.typeLayout().alignBytes),
                            FieldSpec("ss", DarwinArmThreadState64.typeLayout().sizeBytes, DarwinArmThreadState64.typeLayout().alignBytes),
                            FieldSpec("ns", DarwinArmNeonState64.typeLayout().sizeBytes, DarwinArmNeonState64.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DarwinMcontext64(
                        (DarwinArmExceptionState64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("es")),
                        (DarwinArmThreadState64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss")),
                        (DarwinArmNeonState64.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ns")),
                    )
                },
                { addr, value ->
                    (DarwinArmExceptionState64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("es"), value.es)
                    (DarwinArmThreadState64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss"), value.ss)
                    (DarwinArmNeonState64.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ns"), value.ns)
                },
            )

        public fun typeLayout(): StructTypeLayout<DarwinMcontext64> = TYPE_LAYOUT
    }
}

public typealias McontextT = MutPtr
