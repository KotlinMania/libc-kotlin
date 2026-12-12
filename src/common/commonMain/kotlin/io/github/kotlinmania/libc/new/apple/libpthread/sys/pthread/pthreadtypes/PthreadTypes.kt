// port-lint: source new/apple/libpthread/sys/_pthread/_pthread_types.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Header: `sys / _pthread / _pthread_types.h`
//
// <https://github.com/apple-oss-distributions/libpthread/blob/main/include/sys/_pthread/_pthread_types.h>
//
// Note that the actual header defines `_opaque_pthread_ *` structs which are typedefed to
// `__darwin_pthread *` structs, and typedefed again in separate `_pthread_ *.h` files to their final
// `pthread_` name. This isn't useful for us so we simplify a bit and just define everything here.

public val PTHREAD_SIZE: Int = 8176

public val PTHREAD_ATTR_SIZE: Int = 56

public val PTHREAD_MUTEXATTR_SIZE: Int = 8

public val PTHREAD_MUTEX_SIZE: Int = 56

public val PTHREAD_CONDATTR_SIZE: Int = 8

public val PTHREAD_COND_SIZE: Int = 40

public val PTHREAD_ONCE_SIZE: Int = 8

public val PTHREAD_RWLOCK_SIZE: Int = 192

public val PTHREAD_RWLOCKATTR_SIZE: Int = 16

public open class PthreadAttrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadAttrT = PthreadAttrT(sig, opaque)

    override fun toString(): String = "PthreadAttrT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadAttrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadAttrT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_ATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadAttrT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_ATTR_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_ATTR_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadAttrT> = TYPE_LAYOUT
    }
}

public open class PthreadCondT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadCondT = PthreadCondT(sig, opaque)

    override fun toString(): String = "PthreadCondT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_COND_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT
    }
}

public open class PthreadCondattrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(sig, opaque)

    override fun toString(): String = "PthreadCondattrT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_CONDATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_CONDATTR_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadMutexT = PthreadMutexT(sig, opaque)

    override fun toString(): String = "PthreadMutexT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_MUTEX_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT
    }
}

public open class PthreadMutexattrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(sig, opaque)

    override fun toString(): String = "PthreadMutexattrT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_MUTEXATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEXATTR_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

public open class PthreadOnceT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadOnceT = PthreadOnceT(sig, opaque)

    override fun toString(): String = "PthreadOnceT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadOnceT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadOnceT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_ONCE_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadOnceT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_ONCE_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadOnceT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadRwlockT = PthreadRwlockT(sig, opaque)

    override fun toString(): String = "PthreadRwlockT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_RWLOCK_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT
    }
}

public open class PthreadRwlockattrT(
    public var sig: CLong,
    public var opaque: UByteArray,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(sig, opaque)

    override fun toString(): String = "PthreadRwlockattrT(sig=$sig, opaque=$opaque)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("sig", 8L, 8L),
                            FieldSpec("opaque", ((PTHREAD_RWLOCKATTR_SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.sig)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCKATTR_SIZE)).writeNative(addr + 8L, value.opaque)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

public typealias PthreadKeyT = CUlong
