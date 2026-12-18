// port-lint: source primitives.rs
package io.github.kotlinmania.libc

import io.github.kotlinmania.rustlang.core.I128
import io.github.kotlinmania.rustlang.core.U128

// This module contains type aliases for C's platform-specific types
// and fixed-width integer types.
//
// The platform-specific types definitions were taken from rust-lang/rust in
// library/core/src/ffi/primitives.rs
//
// The fixed-width integer aliases are deprecated: use the Rust types instead.

public typealias CSchar = io.github.kotlinmania.rustlang.core.ffi.primitives.CSchar

public typealias CUchar = io.github.kotlinmania.rustlang.core.ffi.primitives.CUchar

public typealias CShort = io.github.kotlinmania.rustlang.core.ffi.primitives.CShort

public typealias CUshort = io.github.kotlinmania.rustlang.core.ffi.primitives.CUshort

public typealias CLonglong = io.github.kotlinmania.rustlang.core.ffi.primitives.CLonglong

public typealias CUlonglong = io.github.kotlinmania.rustlang.core.ffi.primitives.CUlonglong

public typealias CFloat = io.github.kotlinmania.rustlang.core.ffi.primitives.CFloat

public typealias CDouble = io.github.kotlinmania.rustlang.core.ffi.primitives.CDouble

public typealias CChar = io.github.kotlinmania.rustlang.core.ffi.primitives.CChar

public typealias CInt = io.github.kotlinmania.rustlang.core.ffi.primitives.CInt

public typealias CUint = io.github.kotlinmania.rustlang.core.ffi.primitives.CUint

public typealias CLong = io.github.kotlinmania.rustlang.core.ffi.primitives.CLong

public typealias CUlong = io.github.kotlinmania.rustlang.core.ffi.primitives.CUlong

public typealias Int8T = Byte

public typealias Int16T = Short

public typealias Int32T = Int

public typealias Int64T = Long

public typealias Uint8T = UByte

public typealias Uint16T = UShort

public typealias Uint32T = UInt

public typealias Uint64T = ULong

/**
 * C `__int128` (a GCC extension that's part of many ABIs)
 */
public typealias Int128 = I128

/**
 * C `unsigned __int128` (a GCC extension that's part of many ABIs)
 */
public typealias Uint128 = U128

/**
 * C __int128_t (alternate name for [__int128][])
 */
public typealias Int128T = I128

/**
 * C __uint128_t (alternate name for [__uint128][])
 */
public typealias Uint128T = U128
