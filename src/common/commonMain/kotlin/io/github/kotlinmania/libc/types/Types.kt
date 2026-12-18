// port-lint: source types.rs
package io.github.kotlinmania.libc.types

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.toUsize

// Platform-agnostic support types.

// This is restricted to `Copy` types since that's a loose indicator that zeros is actually
// a valid bitpattern. There is no technical reason this is required, though, so it could be
// lifted in the future if it becomes a problem.

/**
 * A transparent wrapper over `MaybeUninit<T>` to represent uninitialized padding
 * while providing `Default`.
 */
public open class Padding<T> internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<MaybeUninit<T>> = NativeHandleTypeLayout(),
) {
    public var field0: MaybeUninit<T>
        get() = value
        set(v) {
            value = v
        }

    public var value: MaybeUninit<T>
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(value: MaybeUninit<T>, fieldLayout: TypeLayout<MaybeUninit<T>> = NativeHandleTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<Padding<T>> = TransparentTypeLayout(fieldLayout, { ptr, layout -> Padding<T>(ptr, layout) }, { it.value })

    public open fun clone(): Padding<T> = Padding<T>(value, fieldLayout)

    public open fun fmt(f: StringBuilder): Result<Unit, Error> {
        // Taken frmo `MaybeUninit`s debug implementation
        // NB: there is no `.padFmt` so we can't use a simpler `formatArgs("Padding<(..)>").
        val fullName = "Padding"
        val prefixLen = (fullName.indexOf("Padding").takeIf { it >= 0 }?.toUsize())!!
        return run {
            f.append(fullName.substring(prefixLen.toIndex()))
            Result.Ok<Unit, Error>(Unit)
        }
    }

    /**
     * Do nothing when hashing to ignore the existence of padding fields.
     */
    public override fun hashCode(): Int = 0

    /**
     * Padding fields are all equal, regardless of what is inside them, so they do not affect anything.
     */
    public open fun eq(other: Padding<T>): Boolean = true

    /**
     * Mark that `Padding` implements `Eq` so that it can be used in types that implement it.
     */

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    @Suppress("UNCHECKED_CAST")
    override fun equals(other: Any?): Boolean =
        when (other) {
            is Padding<*> -> this.eq(other as Padding<T>)
            else -> false
        }

    public companion object {
        public operator fun <T> invoke(value: MaybeUninit<T>, fieldLayout: TypeLayout<MaybeUninit<T>> = NativeHandleTypeLayout()): Padding<T> = Padding<T>(value, fieldLayout)

        public fun <T> fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<MaybeUninit<T>> = NativeHandleTypeLayout()): Padding<T> = Padding<T>(fieldStorage, fieldLayout)

        public fun <T> default(fieldLayout: TypeLayout<MaybeUninit<T>> = NativeHandleTypeLayout()): Padding<T> = Padding(MaybeUninit.zeroed(NativeHandleTypeLayout<T>()), fieldLayout = fieldLayout)

        // Note: Change this into zeroed() and use MaybeUninit.zeroed()
        // when we depend on rustc 1.75.0.

        /**
         * Const constructor for uninitialized padding in const contexts.
         */
        public fun <T> uninit(fieldLayout: TypeLayout<MaybeUninit<T>> = NativeHandleTypeLayout()): Padding<T> {
            // We can still safely use uninit here, since padding is something
            // that is not meant to be read or written anyways.
            return Padding(MaybeUninit.uninit(NativeHandleTypeLayout<T>()), fieldLayout = fieldLayout)
        }
    }
}

/**
 * The default repr type used for C style enums in Rust.
 */
public typealias CEnumRepr = CInt
