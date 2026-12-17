@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.teeos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAbort
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAbs
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAlignedAlloc
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAtan
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAtof
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAtoi
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAtol
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosAtoll
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosBsearch
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosCalloc
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosCeil
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosCeilf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosClockGettime
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosDiv
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosEcvt
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosErrnoLocation
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosExp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosFabs
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosFloor
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosFree
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosFrexp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosGetpid
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosGettimeofday
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosImaxabs
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosInitstate
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIsalpha
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIsascii
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIsdigit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIslower
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIsprint
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIsspace
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIswctype
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIswdigit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIswlower
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIswspace
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosIswupper
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosLlabs
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosLog
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosLog2
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMalloc
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMbrtowc
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMemchr
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMemcmp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMemcpy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMemmove
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMemset
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMmap
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosMunmap
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPosixMemalign
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPow
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPrintf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrDestroy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrGetstack
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrGetstacksize
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrInit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrSetstack
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrSetstacksize
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadAttrSettee
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCondBroadcast
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCondDestroy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCondInit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCondSignal
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCondTimedwait
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCondWait
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadCreate
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadEqual
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadExit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadGetaffinityNp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadGetspecific
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadJoin
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadKeyCreate
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadKeyDelete
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexDestroy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexInit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexLock
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexTrylock
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexUnlock
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexattrDestroy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexattrInit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexattrSetprotocol
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexattrSetpshared
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexattrSetrobust
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadMutexattrSettype
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadOnce
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSelf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSetaffinityNp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSetschedprio
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSetspecific
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSpinDestroy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSpinInit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSpinLock
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSpinTrylock
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosPthreadSpinUnlock
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosQsort
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosRandom
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosRealloc
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosRoundf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosScalbn
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosScanf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSchedGetaffinity
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSchedSetaffinity
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSchedYield
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemClose
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemDestroy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemGetvalue
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemInit
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemOpen
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemPost
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemUnlink
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSemWait
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSetlocale
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSetstate
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSnprintf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSprintf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSqrt
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSrandom
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrchr
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrcmp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrcoll
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrcpy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrerror
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrftime
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrlen
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrncmp
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrncpy
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrnlen
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrrchr
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrstr
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrtod
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrtol
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrtoul
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosStrxfrm
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosSysconf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosTime
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosTowlower
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosTowupper
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosVsnprintf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosVsprintf
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosWcrtomb
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosWcschr
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosWcslen
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosWcstod
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosWctob
import io.github.kotlinmania.libc.teeos.cinterop.libcTeeosWmemchr
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(libcTeeosCalloc(nobj.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(libcTeeosMalloc(size.toULong())?.toLong() ?: 0L)

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcTeeosRealloc(p.rawAddress.toCPointer<ByteVar>(), size.toULong())?.toLong() ?: 0L)

public actual fun alignedAlloc(align: SizeT, len: SizeT): MutPtr =
    MutPtr(libcTeeosAlignedAlloc(align.toULong(), len.toULong())?.toLong() ?: 0L)

public actual fun free(p: MutPtr) {
    libcTeeosFree(p.rawAddress.toCPointer<ByteVar>())
}

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    libcTeeosPosixMemalign(memptr.rawAddress.toCPointer<ByteVar>(), align.toULong(), size.toULong()).toCInt()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcTeeosMemchr(cx.rawAddress.toCPointer<ByteVar>(), c.toInt(), n.toULong())?.toLong() ?: 0L)

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(libcTeeosWmemchr(cx.rawAddress.toCPointer<ByteVar>(), c, n.toULong())?.toLong() ?: 0L)

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcTeeosMemcmp(cx.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n.toULong()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcTeeosMemcpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcTeeosMemmove(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcTeeosMemset(dest.rawAddress.toCPointer<ByteVar>(), c.toInt(), n.toULong())?.toLong() ?: 0L)

public actual fun pthreadSelf(): PthreadT =
    libcTeeosPthreadSelf().toCUlong()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    libcTeeosPthreadJoin(native.toULong(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    libcTeeosPthreadExit(value.rawAddress.toCPointer<ByteVar>())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    libcTeeosPthreadAttrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    libcTeeosPthreadAttrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcTeeosPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    libcTeeosPthreadAttrSetstacksize(attr.rawAddress.toCPointer<ByteVar>(), stackSize.toULong()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    libcTeeosPthreadAttrGetstacksize(attr.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSettee(attr: MutPtr, ca: CInt, taskId: CInt, shadow: CInt): CInt =
    libcTeeosPthreadAttrSettee(attr.rawAddress.toCPointer<ByteVar>(), ca.toInt(), taskId.toInt(), shadow.toInt()).toCInt()

public actual fun schedYield(): CInt =
    libcTeeosSchedYield().toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    libcTeeosPthreadKeyCreate(key.rawAddress.toCPointer<ByteVar>(), (dtor?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    libcTeeosPthreadKeyDelete(key.toUInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(libcTeeosPthreadGetspecific(key.toUInt())?.toLong() ?: 0L)

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    libcTeeosPthreadSetspecific(key.toUInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    libcTeeosPthreadMutexDestroy(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    libcTeeosPthreadMutexInit(lock.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    libcTeeosPthreadMutexLock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    libcTeeosPthreadMutexTrylock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    libcTeeosPthreadMutexUnlock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    libcTeeosPthreadMutexattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    libcTeeosPthreadMutexattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    libcTeeosPthreadMutexattrSettype(attr.rawAddress.toCPointer<ByteVar>(), type.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcTeeosPthreadMutexattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    libcTeeosPthreadCondBroadcast(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    libcTeeosPthreadCondDestroy(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    libcTeeosPthreadCondInit(cond.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    libcTeeosPthreadCondSignal(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    libcTeeosPthreadCondWait(cond.rawAddress.toCPointer<ByteVar>(), lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    libcTeeosPthreadCondTimedwait(cond.rawAddress.toCPointer<ByteVar>(), lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    libcTeeosPthreadMutexattrSetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    libcTeeosPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), f.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcTeeosPthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    libcTeeosPthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    libcTeeosPthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    libcTeeosPthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    libcTeeosPthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    libcTeeosPthreadSetschedprio(native.toULong(), priority.toInt()).toCInt()

public actual fun pthreadOnce(pot: MutPtr, f: CFnPtr?): CInt =
    libcTeeosPthreadOnce(pot.rawAddress.toCPointer<ByteVar>(), (f?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun pthreadEqual(p1: PthreadT, p2: PthreadT): CInt =
    libcTeeosPthreadEqual(p1.toULong(), p2.toULong()).toCInt()

public actual fun pthreadMutexattrSetprotocol(a: MutPtr, protocol: CInt): CInt =
    libcTeeosPthreadMutexattrSetprotocol(a.rawAddress.toCPointer<ByteVar>(), protocol.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stack: MutPtr, size: SizeT): CInt =
    libcTeeosPthreadAttrSetstack(attr.rawAddress.toCPointer<ByteVar>(), stack.rawAddress.toCPointer<ByteVar>(), size.toULong()).toCInt()

public actual fun pthreadSetaffinityNp(td: PthreadT, size: SizeT, set: ConstPtr): CInt =
    libcTeeosPthreadSetaffinityNp(td.toULong(), size.toULong(), set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetaffinityNp(td: PthreadT, size: SizeT, set: MutPtr): CInt =
    libcTeeosPthreadGetaffinityNp(td.toULong(), size.toULong(), set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun printf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    libcTeeosPrintf(fmt.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun scanf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    libcTeeosScanf(fmt.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    libcTeeosSnprintf(s.rawAddress.toCPointer<ByteVar>(), n.toULong(), fmt.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sprintf(s: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    libcTeeosSprintf(s.rawAddress.toCPointer<ByteVar>(), fmt.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun vsnprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, ap: VaList): CInt =
    libcTeeosVsnprintf(s.rawAddress.toCPointer<ByteVar>(), n.toULong(), fmt.rawAddress.toCPointer<ByteVar>(), ap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun vsprintf(s: MutPtr, fmt: ConstPtr, ap: VaList): CInt =
    libcTeeosVsprintf(s.rawAddress.toCPointer<ByteVar>(), fmt.rawAddress.toCPointer<ByteVar>(), ap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun abort(): Nothing {
    libcTeeosAbort()
    kmAbort()
}

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcTeeosSchedGetaffinity(pid.toInt(), cpusetsize.toULong(), cpuset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcTeeosSchedSetaffinity(pid.toInt(), cpusetsize.toULong(), cpuset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sysconf(name: CInt): CLong =
    libcTeeosSysconf(name.toInt()).toCLong()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(libcTeeosMmap(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt(), flags.toInt(), fd.toInt(), offset)?.toLong() ?: 0L)

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    libcTeeosMunmap(addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(libcTeeosErrnoLocation()?.toLong() ?: 0L)

public actual fun strerror(e: CInt): MutPtr =
    MutPtr(libcTeeosStrerror(e.toInt())?.toLong() ?: 0L)

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    libcTeeosClockGettime(clockId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpid(): PidT =
    libcTeeosGetpid().toCInt()

public actual fun gettimeofday(tv: MutPtr, tz: MutPtr): CInt =
    libcTeeosGettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strftime(restrict: MutPtr, sz: SizeT, restrict1: ConstPtr, restrict2: ConstPtr): SizeT =
    libcTeeosStrftime(restrict.rawAddress.toCPointer<ByteVar>(), sz.toULong(), restrict1.rawAddress.toCPointer<ByteVar>(), restrict2.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun time(t: MutPtr): TimeT =
    libcTeeosTime(t.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun semClose(sem: MutPtr): CInt =
    libcTeeosSemClose(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    libcTeeosSemDestroy(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semGetvalue(sem: MutPtr, valp: MutPtr): CInt =
    libcTeeosSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), valp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcTeeosSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared.toInt(), value.toUInt()).toCInt()

public actual fun semOpen(name: ConstPtr, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcTeeosSemOpen(name.rawAddress.toCPointer<ByteVar>(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun semPost(sem: MutPtr): CInt =
    libcTeeosSemPost(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    libcTeeosSemUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    libcTeeosSemWait(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setlocale(cat: CInt, name: ConstPtr): MutPtr =
    MutPtr(libcTeeosSetlocale(cat.toInt(), name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strcoll(l: ConstPtr, r: ConstPtr): CInt =
    libcTeeosStrcoll(l.rawAddress.toCPointer<ByteVar>(), r.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    libcTeeosStrxfrm(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong()).toUsize()

public actual fun strtod(s: ConstPtr, p: MutPtr): CDouble =
    libcTeeosStrtod(s.rawAddress.toCPointer<ByteVar>(), p.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun mbrtowc(wc: MutPtr, src: ConstPtr, n: SizeT, st: MutPtr): SizeT =
    libcTeeosMbrtowc(wc.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong(), st.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun wcrtomb(s: MutPtr, wc: WcharT, st: MutPtr): SizeT =
    libcTeeosWcrtomb(s.rawAddress.toCPointer<ByteVar>(), wc, st.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun wctob(c: WintT): CInt =
    libcTeeosWctob(c.toUInt()).toCInt()

public actual fun srandom(seed: CUint) {
    libcTeeosSrandom(seed.toUInt())
}

public actual fun initstate(seed: CUint, state: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcTeeosInitstate(seed.toUInt(), state.rawAddress.toCPointer<ByteVar>(), size.toULong())?.toLong() ?: 0L)

public actual fun setstate(state: MutPtr): MutPtr =
    MutPtr(libcTeeosSetstate(state.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun random(): CLong =
    libcTeeosRandom().toCLong()

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcTeeosStrchr(s.rawAddress.toCPointer<ByteVar>(), c.toInt())?.toLong() ?: 0L)

public actual fun strlen(cs: ConstPtr): SizeT =
    libcTeeosStrlen(cs.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun strcmp(l: ConstPtr, r: ConstPtr): CInt =
    libcTeeosStrcmp(l.rawAddress.toCPointer<ByteVar>(), r.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(libcTeeosStrcpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strncmp(l: ConstPtr, r: ConstPtr, n: SizeT): CInt =
    libcTeeosStrncmp(l.rawAddress.toCPointer<ByteVar>(), r.rawAddress.toCPointer<ByteVar>(), n.toULong()).toCInt()

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcTeeosStrncpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    libcTeeosStrnlen(cs.rawAddress.toCPointer<ByteVar>(), n.toULong()).toUsize()

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcTeeosStrrchr(s.rawAddress.toCPointer<ByteVar>(), c.toInt())?.toLong() ?: 0L)

public actual fun strstr(h: ConstPtr, n: ConstPtr): MutPtr =
    MutPtr(libcTeeosStrstr(h.rawAddress.toCPointer<ByteVar>(), n.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun wcschr(s: ConstPtr, c: WcharT): MutPtr =
    MutPtr(libcTeeosWcschr(s.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

public actual fun wcslen(s: ConstPtr): SizeT =
    libcTeeosWcslen(s.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun isalpha(c: CInt): CInt =
    libcTeeosIsalpha(c.toInt()).toCInt()

public actual fun isascii(c: CInt): CInt =
    libcTeeosIsascii(c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    libcTeeosIsdigit(c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    libcTeeosIslower(c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    libcTeeosIsprint(c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    libcTeeosIsspace(c.toInt()).toCInt()

public actual fun iswctype(wc: WintT, ttype: WctypeT): CInt =
    libcTeeosIswctype(wc.toUInt(), ttype.toULong()).toCInt()

public actual fun iswdigit(wc: WintT): CInt =
    libcTeeosIswdigit(wc.toUInt()).toCInt()

public actual fun iswlower(wc: WintT): CInt =
    libcTeeosIswlower(wc.toUInt()).toCInt()

public actual fun iswspace(wc: WintT): CInt =
    libcTeeosIswspace(wc.toUInt()).toCInt()

public actual fun iswupper(wc: WintT): CInt =
    libcTeeosIswupper(wc.toUInt()).toCInt()

public actual fun towupper(wc: WintT): WintT =
    libcTeeosTowupper(wc.toUInt()).toCUint()

public actual fun towlower(wc: WintT): WintT =
    libcTeeosTowlower(wc.toUInt()).toCUint()

public actual fun atan(x: CDouble): CDouble =
    libcTeeosAtan(x.toDouble()).toCDouble()

public actual fun ceil(x: CDouble): CDouble =
    libcTeeosCeil(x.toDouble()).toCDouble()

public actual fun ceilf(x: CFloat): CFloat =
    libcTeeosCeilf(x.toFloat()).toCFloat()

public actual fun exp(x: CDouble): CDouble =
    libcTeeosExp(x.toDouble()).toCDouble()

public actual fun fabs(x: CDouble): CDouble =
    libcTeeosFabs(x.toDouble()).toCDouble()

public actual fun floor(x: CDouble): CDouble =
    libcTeeosFloor(x.toDouble()).toCDouble()

public actual fun frexp(x: CDouble, e: MutPtr): CDouble =
    libcTeeosFrexp(x.toDouble(), e.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun log(x: CDouble): CDouble =
    libcTeeosLog(x.toDouble()).toCDouble()

public actual fun log2(x: CDouble): CDouble =
    libcTeeosLog2(x.toDouble()).toCDouble()

public actual fun pow(x: CDouble, y: CDouble): CDouble =
    libcTeeosPow(x.toDouble(), y.toDouble()).toCDouble()

public actual fun roundf(x: CFloat): CFloat =
    libcTeeosRoundf(x.toFloat()).toCFloat()

public actual fun scalbn(x: CDouble, n: CInt): CDouble =
    libcTeeosScalbn(x.toDouble(), n.toInt()).toCDouble()

public actual fun sqrt(x: CDouble): CDouble =
    libcTeeosSqrt(x.toDouble()).toCDouble()

public actual fun abs(x: CInt): CInt =
    libcTeeosAbs(x.toInt()).toCInt()

public actual fun atof(s: ConstPtr): CDouble =
    libcTeeosAtof(s.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    libcTeeosAtoi(s.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    libcTeeosAtol(s.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    libcTeeosAtoll(s.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nel: SizeT, width: SizeT, cmp: CFnPtr): MutPtr =
    MutPtr(libcTeeosBsearch(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), nel.toULong(), width.toULong(), cmp.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun div(num: CInt, den: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        libcTeeosDiv(num.toInt(), den.toInt(), kmRetAddr.toCPointer<ByteVar>())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun ecvt(x: CDouble, n: CInt, dp: MutPtr, sign: MutPtr): MutPtr =
    MutPtr(libcTeeosEcvt(x.toDouble(), n.toInt(), dp.rawAddress.toCPointer<ByteVar>(), sign.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun imaxabs(a: IntmaxT): IntmaxT =
    libcTeeosImaxabs(a)

public actual fun llabs(a: CLonglong): CLonglong =
    libcTeeosLlabs(a.toLong()).toCLonglong()

public actual fun qsort(base: MutPtr, nel: SizeT, width: SizeT, cmp: CFnPtr) {
    libcTeeosQsort(base.rawAddress.toCPointer<ByteVar>(), nel.toULong(), width.toULong(), cmp.rawAddress.toCPointer<ByteVar>())
}

public actual fun strtoul(s: ConstPtr, p: MutPtr, base: CInt): CUlong =
    libcTeeosStrtoul(s.rawAddress.toCPointer<ByteVar>(), p.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCUlong()

public actual fun strtol(s: ConstPtr, p: MutPtr, base: CInt): CLong =
    libcTeeosStrtol(s.rawAddress.toCPointer<ByteVar>(), p.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCLong()

public actual fun wcstod(s: ConstPtr, p: MutPtr): CDouble =
    libcTeeosWcstod(s.rawAddress.toCPointer<ByteVar>(), p.rawAddress.toCPointer<ByteVar>()).toCDouble()
