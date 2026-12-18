// port-lint: source new/qurt/sys/sched.rs
package io.github.kotlinmania.libc.new.qurt.sys.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `sys / sched.h`
//
// QuRT scheduling parameters and functions.

// Scheduling policies (from QuRT sys/sched.h)
public val SCHED_FIFO: CInt = 0.toCInt()

public val SCHED_RR: CInt = 1.toCInt()

public val SCHED_SPORADIC: CInt = 2.toCInt()

public val SCHED_OTHER: CInt = 3.toCInt()

public open class SchedParam internal constructor(
    unsupportedBranchCtorArg: MutPtr,
    public var schedPriority: CInt,
) {
    public var unsupportedBranch: MutPtr = unsupportedBranchCtorArg
        internal set

    public open fun clone(): SchedParam = SchedParam(unsupportedBranch, schedPriority)

    override fun toString(): String = "sched_param { unimplemented: $unsupportedBranch, sched_priority: $schedPriority }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("unsupportedBranch", 8L, 8L),
                            FieldSpec("schedPriority", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.unsupportedBranch)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.schedPriority)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT

        public operator fun invoke(
            unsupportedBranch: MutPtr,
            schedPriority: CInt,
        ): SchedParam =
            SchedParam(
                unsupportedBranchCtorArg = unsupportedBranch,
                schedPriority = schedPriority,
            )
    }
}

public expect fun schedYield(): CInt

public expect fun schedGetPriorityMax(policy: CInt): CInt

public expect fun schedGetPriorityMin(policy: CInt): CInt
