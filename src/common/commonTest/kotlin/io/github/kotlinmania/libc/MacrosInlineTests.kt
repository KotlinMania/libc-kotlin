// port-lint: tests macros.rs
package io.github.kotlinmania.libc

import io.github.kotlinmania.libc.types.CEnumRepr
import io.github.kotlinmania.priv1.*
import io.github.kotlinmania.priv2.*
import io.github.kotlinmania.rustlang.core.RustTypeId
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout

// A macro for defining @cfg if-else statements.
//
// This is similar to the `if / elif` C preprocessor macro by allowing definition
// of a cascade of `@cfg` cases, emitting the implementation which matches
// first.
//
// This allows you to conveniently provide a long list @cfgd blocks of code
// without having to rewrite each clause multiple times.
//
// Create an internal crate prelude with `core` reexports and common types.
//
// Implement `Clone`, `Copy`, and `Debug` for one or more structs, as well as `PartialEq`, `Eq`,
// and `Hash` if the `extraTraits` feature is enabled.
//
// Also mark the type with `repr(C)`.
//
// Use [sNoExtraTraits] for structs where the `extraTraits` feature does not
// make sense, and for unions.
//
// Implement `Clone`, `Copy`, and `Debug` for a tuple struct, as well as `PartialEq`, `Eq`,
// and `Hash` if the `extraTraits` feature is enabled.
//
// Unlike `s`, this does *not* mark the type with `repr(C)`. Users should provide their own
// `repr` attribute via `$ attr` as necessary.
//
// Implement `Clone`, `Copy`, and `Debug` for one or more structs/unions, but exclude `PartialEq`,
// `Eq`, and `Hash`.
//
// Also mark the type with `repr(C)`.
//
// Most structs will prefer to use [s].
//
// Create an uninhabited type that can't be constructed. It implements `Debug`, `Clone`,
// and `Copy`, but these aren't meaningful for extern types so they should eventually
// be removed.
//
// Really what we want here is something that also can't be named without indirection (in
// ADTs or function signatures), but this doesn't exist.
//
// Implement `Clone` and `Copy` for an enum, as well as `Debug`, `Eq`, `Hash`, and
// `PartialEq` if the `extraTraits` feature is enabled.
//
// Represent a C enum as Rust constants and a type.
//
// C enums can't soundly be mapped to Rust enums since C enums are allowed to have duplicates or
// unlisted values, but this is UB in Rust. This enum doesn't implement any traits, its main
// purpose is to calculate the correct enum values.
//
// Use the magic name `# anon` if the C enum doesn't create a type.
//
// See <https://github.com/rust-lang/libc/issues/4419> for more.
//
// Define a `unchecked` function.
//
// Define a safe function.
//
// Polyfill for std's `offsetOf`.

public typealias E = CEnumRepr

public typealias E1 = UByte

public typealias E2 = UShort

internal inline fun <reified T> typeIdOfVal(arg0: T): RustTypeId = RustTypeId.of<T>()

public class MacrosInlineTests {
    @kotlin.test.Test
    public fun cEnumBasic() {
        val VAR0: E = 0
        val VAR1: E = VAR0 + 1
        val VAR2: E = VAR1 + 1
        val ANON0: CEnumRepr = 0
        val ANON1: CEnumRepr = ANON0 + 1
        val ANON2: CEnumRepr = ANON1 + 1
        check(RustTypeId.of<E>() == RustTypeId.of<CEnumRepr>())
        check(VAR0 == 0)
        check(VAR1 == 1)
        check(VAR2 == 2)
        check(typeIdOfVal(ANON0) == RustTypeId.of<CEnumRepr>())
        check(ANON0 == 0)
        check(ANON1 == 1)
        check(ANON2 == 2)
    }

    @kotlin.test.Test
    public fun cEnumRepr() {
        val VAR0: E = 0u.toUShort()
        val ANON0: UShort = 0u.toUShort()
        check(RustTypeId.of<E>() == RustTypeId.of<UShort>())
        check(VAR0 == 0u.toUShort())
        check(typeIdOfVal(ANON0) == RustTypeId.of<UShort>())
        check(ANON0 == 0u.toUShort())
    }

    @kotlin.test.Test
    public fun cEnumSetValue() {
        val VAR2: E = 2
        val VAR3: E = VAR2 + 1
        val VAR4: E = VAR3 + 1
        check(VAR2 == 2)
        check(VAR3 == 3)
        check(VAR4 == 4)
    }

    @kotlin.test.Test
    public fun cEnumMultipleSetValue() {
        val VAR0: E = 0
        val VAR2_0: E = 2
        val VAR3_0: E = VAR2_0 + 1
        val VAR4_0: E = VAR3_0 + 1
        val VAR2_1: E = 2
        val VAR3_1: E = VAR2_1 + 1
        val VAR4_1: E = VAR3_1 + 1
        check(VAR0 == 0)
        check(VAR2_0 == 2)
        check(VAR3_0 == 3)
        check(VAR4_0 == 4)
        check(VAR2_1 == 2)
        check(VAR3_1 == 3)
        check(VAR4_1 == 4)
    }

    @kotlin.test.Test
    public fun cEnumVis() {
        val PRIV_ON_1: E1 = 10

            // Variant should still be usable within its visibility
        val PUB1: E1 = PRIV_ON_1 * 2
        val PRIV_ON_11: E2 = 42

        val PUB2: E2 = PRIV_ON_1 * 2
        check(RustTypeId.of<E1>() == RustTypeId.of<UByte>())
        check(RustTypeId.of<E2>() == RustTypeId.of<UShort>())
        check(PUB1 == 10u.toUByte() * 2u.toUByte())
        check(PUB2 == 42u.toUShort() * 2u.toUShort())
        // Verify that the default is private. If `PRIV_ON_1` was actually public in `priv1`, this
        // would be an ambiguous import and/or type mismatch error.
        check(PRIV_ON_1 == 42u.toUShort())
    }

    @kotlin.test.Test
    public fun testOffsetOf() {
        TestOffsetOfScope.run()
    }
}

public open class S1(
    public var a: UInt,
    public var b: UInt,
) {
    public open fun clone(): S1 = S1(a, b)

    public companion object {
        public fun typeLayout(): TypeLayout<S1> =
            object : TypeLayout<S1> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): S1 =
                    S1(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                override fun writeNative(addr: Long, value: S1) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.a)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.b)
                }
                override fun readBytes(buf: ByteArray, offset: Int): S1 =
                    S1(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                        (PrimitiveLayouts.U32).readBytes(buf, offset + 4),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: S1) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.a)
                    (PrimitiveLayouts.U32).writeBytes(buf, offset + 4, value.b)
                }
            }
    }
}

public open class S1Priv(
    public var a: UInt,
    public var b: UInt,
) {
    public open fun clone(): S1Priv = S1Priv(a, b)

    public companion object {
        public fun typeLayout(): TypeLayout<S1Priv> =
            object : TypeLayout<S1Priv> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): S1Priv =
                    S1Priv(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                override fun writeNative(addr: Long, value: S1Priv) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.a)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.b)
                }
                override fun readBytes(buf: ByteArray, offset: Int): S1Priv =
                    S1Priv(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                        (PrimitiveLayouts.U32).readBytes(buf, offset + 4),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: S1Priv) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.a)
                    (PrimitiveLayouts.U32).writeBytes(buf, offset + 4, value.b)
                }
            }
    }
}

public open class S2(
    public var a: UInt,
    public var b: UInt,
) {
    public open fun clone(): S2 = S2(a, b)

    public companion object {
        public fun typeLayout(): TypeLayout<S2> =
            object : TypeLayout<S2> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): S2 =
                    S2(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                override fun writeNative(addr: Long, value: S2) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.a)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.b)
                }
                override fun readBytes(buf: ByteArray, offset: Int): S2 =
                    S2(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                        (PrimitiveLayouts.U32).readBytes(buf, offset + 4),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: S2) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.a)
                    (PrimitiveLayouts.U32).writeBytes(buf, offset + 4, value.b)
                }
            }
    }
}

public open class S2Priv(
    public var a: UInt,
    public var b: UInt,
) {
    public open fun clone(): S2Priv = S2Priv(a, b)

    public companion object {
        public fun typeLayout(): TypeLayout<S2Priv> =
            object : TypeLayout<S2Priv> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): S2Priv =
                    S2Priv(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                override fun writeNative(addr: Long, value: S2Priv) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.a)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.b)
                }
                override fun readBytes(buf: ByteArray, offset: Int): S2Priv =
                    S2Priv(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                        (PrimitiveLayouts.U32).readBytes(buf, offset + 4),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: S2Priv) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.a)
                    (PrimitiveLayouts.U32).writeBytes(buf, offset + 4, value.b)
                }
            }
    }
}

public open class U2(
    public var a: UInt? = null,
    public var b: Float? = null,
)

public open class U2Priv(
    public var a: UInt? = null,
    public var b: Float? = null,
)

private object TestOffsetOfScope {
    public open class Off1(
        public var a: UByte,
        public var b: UInt,
        public var c: Off2,
        public var d: ULong,
    ) {
        public companion object {
            public fun typeLayout(): TypeLayout<Off1> =
                object : TypeLayout<Off1> {
                    override val alignBytes: Long = 128L
                    override val sizeBytes: Long = 256L
                    override fun readNative(addr: Long): Off1 =
                        Off1(
                            (PrimitiveLayouts.U8).readNative(addr),
                            (PrimitiveLayouts.U32).readNative(addr + 4L),
                            (Off2.typeLayout()).readNative(addr + 128L),
                            (PrimitiveLayouts.U64).readNative(addr + 128L),
                        )
                    override fun writeNative(addr: Long, value: Off1) {
                        (PrimitiveLayouts.U8).writeNative(addr, value.a)
                        (PrimitiveLayouts.U32).writeNative(addr + 4L, value.b)
                        (Off2.typeLayout()).writeNative(addr + 128L, value.c)
                        (PrimitiveLayouts.U64).writeNative(addr + 128L, value.d)
                    }
                    override fun readBytes(buf: ByteArray, offset: Int): Off1 =
                        Off1(
                            (PrimitiveLayouts.U8).readBytes(buf, offset),
                            (PrimitiveLayouts.U32).readBytes(buf, offset + 4),
                            (Off2.typeLayout()).readBytes(buf, offset + 128),
                            (PrimitiveLayouts.U64).readBytes(buf, offset + 128),
                        )
                    override fun writeBytes(buf: ByteArray, offset: Int, value: Off1) {
                        (PrimitiveLayouts.U8).writeBytes(buf, offset, value.a)
                        (PrimitiveLayouts.U32).writeBytes(buf, offset + 4, value.b)
                        (Off2.typeLayout()).writeBytes(buf, offset + 128, value.c)
                        (PrimitiveLayouts.U64).writeBytes(buf, offset + 128, value.d)
                    }
                }
        }
    }

    public open class Off2 {
        public companion object {
            public fun typeLayout(): TypeLayout<Off2> =
                object : TypeLayout<Off2> {
                    override val alignBytes: Long = 128L
                    override val sizeBytes: Long = 0L
                    override fun readNative(addr: Long): Off2 =
                        Off2()
                    override fun writeNative(addr: Long, value: Off2) {
                    }
                    override fun readBytes(buf: ByteArray, offset: Int): Off2 =
                        Off2()
                    override fun writeBytes(buf: ByteArray, offset: Int, value: Off2) {
                    }
                }
        }
    }

    internal fun run() {
        check(0 == 0)
        check(0 == 0)
        check(0 == 0)
        check(0 == 0)
    }
}
