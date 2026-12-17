package io.github.kotlinmania.libc.unix.cygwin

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias WcharT = CUshort

public typealias BlkcntT = Long

public typealias BlksizeT = Int

public typealias DevT = kotlin.UInt

public typealias FsblkcntT = CUlong

public typealias FsfilcntT = CUlong

public typealias InoT = kotlin.ULong

public typealias KeyT = CLonglong

public typealias SaFamilyT = kotlin.UShort

public typealias SocklenT = CInt

public typealias OffT = CLong

public typealias IdT = kotlin.UInt

public typealias ModeT = kotlin.UInt

public typealias Off64T = CLonglong

public typealias LoffT = Off64T

public typealias IconvT = MutPtr

public typealias ClockT = CUlong

public typealias TimeT = CLong

public typealias ClockidT = CUlong

public typealias TimerT = CUlong

public typealias NlItem = CInt

public typealias NlinkT = CUshort

public typealias SusecondsT = CLong

public typealias UsecondsT = CUlong

public open class Timezone(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public typealias SigsetT = CUlong

public typealias FdMask = CUlong

public typealias PthreadT = MutPtr

public typealias PthreadMutexT = MutPtr

// Must be Usize due to libstd/sysCommon/threadLocal.rs,
// should technically be *mut cVoid
public typealias PthreadKeyT = Usize

public typealias PthreadAttrT = MutPtr

public typealias PthreadMutexattrT = MutPtr

public typealias PthreadCondattrT = MutPtr

public typealias PthreadCondT = MutPtr

// The following ones should be *mut cVoid
public typealias PthreadBarrierattrT = Usize

public typealias PthreadBarrierT = Usize

public typealias PthreadSpinlockT = Usize

public typealias PthreadRwlockT = MutPtr

public typealias PthreadRwlockattrT = MutPtr

public typealias RegisterT = IntptrT

public typealias UChar = CUchar

public typealias UShort = CUshort

public typealias ULong = CUlong

public typealias UInt = CUint

public typealias CaddrT = MutPtr

public typealias VmSizeT = CUlong

public typealias RlimT = CUlong

public typealias NfdsT = CUint

public typealias SemT = MutPtr

public open class Sem(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public typealias TcflagT = CUint

public typealias SpeedT = CUint

public typealias VmOffsetT = CUlong

public typealias PosixSpawnFileActionsT = MutPtr

public typealias PosixSpawnattrT = MutPtr
