// port-lint: source new/apple/libpthread/sys/_pthread/_pthread_types.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.toUsize

// Header: `sys / _pthread / _pthread_types.h`
//
// <https://github.com/apple-oss-distributions/libpthread/blob/main/include/sys/_pthread/_pthread_types.h>
//
// Note that the actual header defines `_opaque_pthread_ *` structs which are typedefed to
// `__darwin_pthread *` structs, and typedefed again in separate `_pthread_ *.h` files to their final
// `pthread_` name. This isn't useful for us so we simplify a bit and just define everything here.

public val PTHREAD_SIZE: Usize = 8176u.toUsize()

public val PTHREAD_ATTR_SIZE: Usize = 56u.toUsize()

public val PTHREAD_MUTEXATTR_SIZE: Usize = 8u.toUsize()

public val PTHREAD_MUTEX_SIZE: Usize = 56u.toUsize()

public val PTHREAD_CONDATTR_SIZE: Usize = 8u.toUsize()

public val PTHREAD_COND_SIZE: Usize = 40u.toUsize()

public val PTHREAD_ONCE_SIZE: Usize = 8u.toUsize()

public val PTHREAD_RWLOCK_SIZE: Usize = 192u.toUsize()

public val PTHREAD_RWLOCKATTR_SIZE: Usize = 16u.toUsize()

public open class PthreadAttrT(
    public var sig: CLong,
    public var opaque: MutableList<CChar>,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(sig, opaque.toMutableList())

    override fun toString(): String = "pthread_attr_t { __sig: $sig, __opaque: $opaque }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_ATTR_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_ATTR_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_ATTR_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(sig, opaque.copyOf())

    override fun toString(): String = "pthread_cond_t { __sig: $sig, __opaque: ${opaque.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_COND_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(sig, opaque.copyOf())

    override fun toString(): String = "pthread_condattr_t { __sig: $sig, __opaque: ${opaque.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_CONDATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(sig, opaque.copyOf())

    override fun toString(): String = "pthread_mutex_t { __sig: $sig, __opaque: ${opaque.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_MUTEX_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(sig, opaque.copyOf())

    override fun toString(): String = "pthread_mutexattr_t { __sig: $sig, __opaque: ${opaque.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_MUTEXATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadOnceT(
    public var sig: CLong,
    public var opaque: MutableList<CChar>,
) {
    public open fun clone(): PthreadOnceT = PthreadOnceT(sig, opaque.toMutableList())

    override fun toString(): String = "pthread_once_t { __sig: $sig, __opaque: $opaque }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadOnceT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadOnceT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_ONCE_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadOnceT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_ONCE_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_ONCE_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadOnceT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(sig, opaque.copyOf())

    override fun toString(): String = "pthread_rwlock_t { __sig: $sig, __opaque: ${opaque.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_RWLOCK_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(sig, opaque.copyOf())

    override fun toString(): String = "pthread_rwlockattr_t { __sig: $sig, __opaque: ${opaque.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("sig", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("opaque", ((PTHREAD_RWLOCKATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig")),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sig"), value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("opaque"), value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public typealias PthreadKeyT = CUlong
