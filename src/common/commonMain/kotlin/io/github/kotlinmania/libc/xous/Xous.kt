// port-lint: source xous.rs
package io.github.kotlinmania.libc.xous

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

// Xous C type definitions

public typealias IntmaxT = Long

public typealias UintmaxT = ULong

public typealias SizeT = Usize

public typealias PtrdiffT = Isize

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias SsizeT = Isize

public typealias OffT = Long

public typealias WcharT = UInt

public val INT_MIN: CInt = -2147483648L.toCInt()

public val INT_MAX: CInt = 2147483647.toCInt()
