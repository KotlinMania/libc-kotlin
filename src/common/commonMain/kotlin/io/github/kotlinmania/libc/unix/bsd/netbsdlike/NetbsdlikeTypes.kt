package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias WcharT = Int

public typealias TimeT = Long

public typealias ModeT = UInt

public typealias NlinkT = UInt

public typealias InoT = ULong

public typealias PthreadKeyT = CInt

public typealias RlimT = ULong

public typealias SpeedT = CUint

public typealias TcflagT = CUint

public typealias NlItem = CLong

public typealias ClockidT = CInt

public typealias IdT = UInt

public typealias SemT = MutPtr

public typealias KeyT = CLong

public open class Timezone(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public open class Sem(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}
