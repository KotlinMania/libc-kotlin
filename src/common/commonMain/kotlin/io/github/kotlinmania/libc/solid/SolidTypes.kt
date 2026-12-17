package io.github.kotlinmania.libc.solid

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias IntmaxT = Long

public typealias UintmaxT = kotlin.ULong

public typealias UintptrT = Usize

public typealias IntptrT = Isize

public typealias PtrdiffT = Isize

public typealias SizeT = UintptrT

public typealias SsizeT = IntptrT

public typealias ClockT = CUint

public typealias TimeT = Long

public typealias ClockidT = CInt

public typealias TimerT = CInt

public typealias SusecondsT = CInt

public typealias UsecondsT = CUint

public typealias SighandlerT = SizeT

// sys/ansi.h
public typealias CaddrT = MutPtr

public typealias GidT = kotlin.UInt

public typealias InAddrT = kotlin.UInt

public typealias InPortT = kotlin.UShort

public typealias ModeT = kotlin.UInt

public typealias OffT = Long

public typealias PidT = Int

public typealias SaFamilyT = UByte

public typealias SocklenT = CUint

public typealias UidT = kotlin.UInt

public typealias FsblkcntT = kotlin.ULong

public typealias FsfilcntT = kotlin.ULong

// locale.h
public typealias LocaleT = Usize

// nlTypes.h
public typealias NlItem = CLong

// sys/types.h
public typealias VaList = MutPtr

public typealias UInt8T = UByte

public typealias UInt16T = kotlin.UShort

public typealias UInt32T = kotlin.UInt

public typealias UInt64T = kotlin.ULong

public typealias UChar = CUchar

public typealias UShort = CUshort

public typealias UInt = CUint

public typealias ULong = CUlong

public typealias Unchar = CUchar

public typealias Ushort = CUshort

public typealias Uint = CUint

public typealias Ulong = CUlong

public typealias UQuadT = kotlin.ULong

public typealias QuadT = Long

public typealias QaddrT = MutPtr

public typealias LonglongT = Long

public typealias ULonglongT = kotlin.ULong

public typealias BlkcntT = Long

public typealias BlksizeT = Int

public typealias DaddrT = Long

public typealias DevT = kotlin.ULong

public typealias FixptT = kotlin.UInt

public typealias IdtypeT = CInt

public typealias IdT = kotlin.UInt

public typealias InoT = kotlin.ULong

public typealias KeyT = CLong

public typealias NlinkT = kotlin.UInt

public typealias LwpidT = Int

public typealias RlimT = kotlin.ULong

public typealias SegszT = Int

public typealias SwblkT = Int

public typealias MqdT = CInt

public typealias CpuidT = CUlong

public typealias PsetidT = CInt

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
