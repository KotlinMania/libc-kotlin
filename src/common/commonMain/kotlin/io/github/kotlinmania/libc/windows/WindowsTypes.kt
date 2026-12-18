package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize

public typealias IntmaxT = Long

public typealias UintmaxT = ULong

public typealias SizeT = Usize

public typealias PtrdiffT = Isize

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias SsizeT = Isize

public typealias SighandlerT = Usize

public typealias WcharT = UShort

public typealias ClockT = Int

public typealias ErrnoT = CInt

// Special handling for all print and scan type functions because of https://github.com/rust-lang/libc/issues/2860
public typealias TimeT = Long

public typealias OffT = Int

public typealias DevT = UInt

public typealias InoT = UShort

public open class Timezone(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public typealias Time64T = Long

public typealias Socket = UintptrT

public open class FILE(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public open class FposT(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}
