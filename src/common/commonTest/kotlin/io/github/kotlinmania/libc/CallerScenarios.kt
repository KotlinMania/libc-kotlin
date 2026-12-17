// Upstream Rust test parity notes:
// - `tmp/libc/src/macros.rs` `#[cfg(test)] mod tests` (`c_enum_basic`, `c_enum_repr`, `c_enum_set_value`,
//   `c_enum_multiple_set_value`, `c_enum_vis`, `test_offset_of`): omitted because they test Rust
//   `macro_rules!` compile-time token expansion, function-local `type`/`const`/`mod` visibility hygiene,
//   and the `offset_of!` macro polyfill, which have no Kotlin equivalent.
// - `tmp/libc/tests/const_fn.rs`: omitted because Kotlin has no Rust compile-time `const fn` evaluation
//   for `const val` (`CMSG_SPACE(1)`).
package io.github.kotlinmania.libc

import io.github.kotlinmania.libc.unix.bsearch
import io.github.kotlinmania.libc.unix.calloc
import io.github.kotlinmania.libc.unix.dlsym
import io.github.kotlinmania.libc.unix.free
import io.github.kotlinmania.libc.unix.malloc
import io.github.kotlinmania.libc.unix.memcmp
import io.github.kotlinmania.libc.unix.memcpy
import io.github.kotlinmania.libc.unix.memset
import io.github.kotlinmania.libc.unix.qsort
import io.github.kotlinmania.libc.unix.realloc
import io.github.kotlinmania.libc.unix.strlen
import io.github.kotlinmania.rustlang.alloc.ffi.cstr.CString
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.castConst
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.toUsize
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals

internal inline fun <R> withCString(
    text: String,
    block: (ConstPtr) -> R,
): R {
    val cstr = CString.new(text).unwrap()
    return try {
        block(cstr.asPtr())
    } finally {
        cstr.drop()
    }
}

/**
 * Shared memory scenarios derived from RUST_CALLERS.md caller patterns.
 *
 * Callers (codex, memmap2, getrandom) use malloc/free/calloc/realloc/memcpy/memset/memcmp
 * to manage heap memory and buffer contents. These scenarios exercise the same
 * FFI paths those callers depend on.
 */
internal fun verifyCallerMemory() {
    var source = malloc(64uL.toUsize())
    assertFalse(source.isNull())
    val destination = calloc(64uL.toUsize(), 1uL.toUsize())
    assertFalse(destination.isNull())
    try {
        assertEquals(source.rawAddress, memset(source, 0xAB.toCInt(), 64uL.toUsize()).rawAddress)
        assertNotEquals(0, memcmp(source.castConst(), destination.castConst(), 64uL.toUsize()).toInt())
        assertEquals(destination.rawAddress, memcpy(destination, source.castConst(), 64uL.toUsize()).rawAddress)
        assertEquals(0, memcmp(source.castConst(), destination.castConst(), 64uL.toUsize()).toInt())
        source = realloc(source, 128uL.toUsize())
        assertFalse(source.isNull())
        assertEquals(0, memcmp(source.castConst(), destination.castConst(), 64uL.toUsize()).toInt())
    } finally {
        free(source)
        free(destination)
    }
    free(MutPtr(0L))
}

/**
 * String scenarios: callers (core-foundation, openssl-sys) use strlen
 * to measure C-string lengths at FFI boundaries.
 */
internal fun verifyCallerString() {
    withCString("") { assertEquals(0uL, strlen(it).toULong()) }
    withCString("hello") { assertEquals(5uL, strlen(it).toULong()) }
    withCString("hello, world!") { assertEquals(13uL, strlen(it).toULong()) }
}

/**
 * Function-pointer callback scenario: resolve native `strcmp` via dlsym, wrap
 * its address in [CFnPtr], and verify `qsort` + `bsearch` invoke the callback.
 */
internal fun verifyCallerCFnPtrQsort() {
    val strcmpSym =
        withCString("strcmp") { sym ->
            dlsym(MutPtr(0L), sym).takeUnless { it.isNull() }
                ?: dlsym(MutPtr(-2L), sym)
        }
    if (strcmpSym.isNull()) return

    val buf = calloc(6uL.toUsize(), 1uL.toUsize())
    assertFalse(buf.isNull())
    val expected = calloc(6uL.toUsize(), 1uL.toUsize())
    assertFalse(expected.isNull())
    val key = calloc(2uL.toUsize(), 1uL.toUsize())
    assertFalse(key.isNull())
    try {
        memset(buf, 0x63.toCInt(), 1uL.toUsize())
        memset(MutPtr(buf.rawAddress + 2L), 0x61.toCInt(), 1uL.toUsize())
        memset(MutPtr(buf.rawAddress + 4L), 0x62.toCInt(), 1uL.toUsize())

        memset(expected, 0x61.toCInt(), 1uL.toUsize())
        memset(MutPtr(expected.rawAddress + 2L), 0x62.toCInt(), 1uL.toUsize())
        memset(MutPtr(expected.rawAddress + 4L), 0x63.toCInt(), 1uL.toUsize())

        memset(key, 0x62.toCInt(), 1uL.toUsize())

        val strcmpFn = CFnPtr.fromRawAddress(strcmpSym.rawAddress)
        qsort(buf, 3uL.toUsize(), 2uL.toUsize(), strcmpFn)
        assertEquals(0, memcmp(buf.castConst(), expected.castConst(), 6uL.toUsize()).toInt())

        val found = bsearch(key.castConst(), buf.castConst(), 3uL.toUsize(), 2uL.toUsize(), strcmpFn)
        assertEquals(buf.rawAddress + 2L, found.rawAddress)
    } finally {
        free(buf)
        free(expected)
        free(key)
    }
}
