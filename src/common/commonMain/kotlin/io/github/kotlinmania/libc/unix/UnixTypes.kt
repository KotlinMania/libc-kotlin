package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias IntmaxT = Long

public typealias UintmaxT = ULong

public typealias SizeT = Usize

public typealias PtrdiffT = Isize

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias SsizeT = Isize

public typealias PidT = Int

public typealias InAddrT = UInt

public typealias InPortT = UShort

public typealias SighandlerT = SizeT

public typealias CcT = CUchar

public typealias UidT = UInt

public typealias GidT = UInt

public open class DIR(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public typealias LocaleT = MutPtr

public open class FposT(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public open class FILE(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}
