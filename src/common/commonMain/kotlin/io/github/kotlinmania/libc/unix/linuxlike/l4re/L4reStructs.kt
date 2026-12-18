package io.github.kotlinmania.libc.unix.linuxlike.l4re

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.SchedParam
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

/**
 * CPU sets.
 */
public open class L4SchedCpuSetT(
    // from the L4Re docs
    /**
     * Combination of granularity and offset.
     *
     * The granularity defines how many CPUs each bit in map describes.
     * The offset is the number of the first CPU described by the first
     * bit in the bitmap.
     * offset must be a multiple of 2^graularity.
     *
     * | MSB              |                 LSB |
     * | ---------------- | ------------------- |
     * | 8bit granularity | 24bit offset ..     |
     */
    public var granOffset: L4UmwordT,
    /**
     * Bitmap of CPUs.
     */
    public var map: L4UmwordT,
) {
    public open fun clone(): L4SchedCpuSetT = L4SchedCpuSetT(granOffset, map)

    override fun toString(): String = "l4_sched_cpu_set_t { gran_offset: $granOffset, map: $map }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<L4SchedCpuSetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "L4SchedCpuSetT",
                    fields =
                        listOf(
                            FieldSpec("granOffset", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("map", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    L4SchedCpuSetT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("granOffset")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("map")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("granOffset"), value.granOffset)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("map"), value.map)
                },
            )

        public fun typeLayout(): StructTypeLayout<L4SchedCpuSetT> = TYPE_LAYOUT
    }
}

public open class PthreadAttrT internal constructor(
    public var detachstate: CInt,
    public var schedpolicy: CInt,
    public var schedparam: SchedParam,
    public var inheritsched: CInt,
    public var scope: CInt,
    public var guardsize: SizeT,
    public var stackaddrSet: CInt,
    stackaddrCtorArg: MutPtr,
    // better don't use it
    public var stacksize: SizeT,
    // L4Re specifics
    public var affinity: L4SchedCpuSetT,
    public var createFlags: CUint,
) {
    public var stackaddr: MutPtr = stackaddrCtorArg
        internal set

    public open fun clone(): PthreadAttrT = PthreadAttrT(detachstate, schedpolicy, schedparam, inheritsched, scope, guardsize, stackaddrSet, stackaddr, stacksize, affinity, createFlags)

    override fun toString(): String = "pthread_attr_t { __detachstate: $detachstate, __schedpolicy: $schedpolicy, __schedparam: $schedparam, __inheritsched: $inheritsched, __scope: $scope, __guardsize: $guardsize, __stackaddr_set: $stackaddrSet, __stackaddr: $stackaddr, __stacksize: $stacksize, affinity: $affinity, create_flags: $createFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("detachstate", 4L, 4L),
                            FieldSpec("schedpolicy", 4L, 4L),
                            FieldSpec("schedparam", SchedParam.typeLayout().sizeBytes, SchedParam.typeLayout().alignBytes),
                            FieldSpec("inheritsched", 4L, 4L),
                            FieldSpec("scope", 4L, 4L),
                            FieldSpec("guardsize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("stackaddrSet", 4L, 4L),
                            FieldSpec("stackaddr", 8L, 8L),
                            FieldSpec("stacksize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("affinity", L4SchedCpuSetT.typeLayout().sizeBytes, L4SchedCpuSetT.typeLayout().alignBytes),
                            FieldSpec("createFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (SchedParam.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedparam")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("inheritsched")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scope")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("guardsize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackaddrSet")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackaddr")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stacksize")),
                        (L4SchedCpuSetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("affinity")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("createFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.detachstate)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.schedpolicy)
                    (SchedParam.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("schedparam"), value.schedparam)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("inheritsched"), value.inheritsched)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("scope"), value.scope)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("guardsize"), value.guardsize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackaddrSet"), value.stackaddrSet)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackaddr"), value.stackaddr)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stacksize"), value.stacksize)
                    (L4SchedCpuSetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("affinity"), value.affinity)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("createFlags"), value.createFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT

        public operator fun invoke(
            detachstate: CInt,
            schedpolicy: CInt,
            schedparam: SchedParam,
            inheritsched: CInt,
            scope: CInt,
            guardsize: SizeT,
            stackaddrSet: CInt,
            stackaddr: MutPtr,
            stacksize: SizeT,
            affinity: L4SchedCpuSetT,
            createFlags: CUint,
        ): PthreadAttrT =
            PthreadAttrT(
                detachstate = detachstate,
                schedpolicy = schedpolicy,
                schedparam = schedparam,
                inheritsched = inheritsched,
                scope = scope,
                guardsize = guardsize,
                stackaddrSet = stackaddrSet,
                stackaddrCtorArg = stackaddr,
                stacksize = stacksize,
                affinity = affinity,
                createFlags = createFlags,
            )
    }
}
