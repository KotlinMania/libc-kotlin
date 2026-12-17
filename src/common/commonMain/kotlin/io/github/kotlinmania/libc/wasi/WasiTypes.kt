package io.github.kotlinmania.libc.wasi

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias IntmaxT = Long

public typealias UintmaxT = ULong

public typealias SizeT = Usize

public typealias SsizeT = Isize

public typealias PtrdiffT = Isize

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias OffT = Long

public typealias PidT = Int

public typealias ClockT = CLonglong

public typealias TimeT = CLonglong

public typealias InoT = ULong

public typealias SigsetT = CUchar

public typealias SusecondsT = CLonglong

public typealias ModeT = UInt

public typealias DevT = ULong

public typealias UidT = UInt

public typealias GidT = UInt

public typealias NlinkT = ULong

public typealias BlksizeT = CLong

public typealias BlkcntT = Long

public typealias NfdsT = CUlong

public typealias WcharT = Int

public typealias NlItem = CInt

public typealias WasiRightsT = ULong

public typealias LocaleT = MutPtr

public typealias PthreadT = MutPtr

public typealias PthreadOnceT = CInt

public typealias PthreadKeyT = CUint

public typealias PthreadSpinlockT = CInt

public open class FILE(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public open class DIR(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public open class LocaleStruct(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}
