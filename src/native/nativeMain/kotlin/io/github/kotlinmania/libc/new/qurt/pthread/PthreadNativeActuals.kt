@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.pthread

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ClockidT
import io.github.kotlinmania.libc.new.qurt.PthreadKeyT
import io.github.kotlinmania.libc.new.qurt.PthreadT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPosixMemalign
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrDestroy
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrGetaffinityNp
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrGetdetachstate
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrGetstacksize
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrInit
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrSetaffinityNp
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrSetdetachstate
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadAttrSetstacksize
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondBroadcast
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondDestroy
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondInit
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondSignal
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondTimedwait
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondWait
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondattrDestroy
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondattrInit
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCondattrSetclock
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadCreate
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadDetach
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadEqual
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadExit
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadGetnameNp
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadGetspecific
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadJoin
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadKeyCreate
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadKeyDelete
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexDestroy
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexInit
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexLock
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexTrylock
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexUnlock
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexattrDestroy
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexattrGettype
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexattrInit
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadMutexattrSettype
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadOnce
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadSelf
import io.github.kotlinmania.libc.new.qurt.pthread.cinterop.libcNewQurtPthreadPthreadSetspecific
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    libcNewQurtPthreadPthreadCreate(thread.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), startRoutine.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadJoin(thread: PthreadT, retval: MutPtr): CInt =
    libcNewQurtPthreadPthreadJoin(thread.toUInt(), retval.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    libcNewQurtPthreadPthreadDetach(thread.toUInt()).toCInt()

public actual fun pthreadExit(retval: MutPtr): Nothing {
    libcNewQurtPthreadPthreadExit(retval.rawAddress.toCPointer<ByteVar>())
    kmAbort()
}

public actual fun pthreadSelf(): PthreadT =
    libcNewQurtPthreadPthreadSelf().toCUint()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    libcNewQurtPthreadPthreadEqual(t1.toUInt(), t2.toUInt()).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    libcNewQurtPthreadPthreadAttrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    libcNewQurtPthreadPthreadAttrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    libcNewQurtPthreadPthreadAttrSetstacksize(attr.rawAddress.toCPointer<ByteVar>(), stacksize.toULong()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    libcNewQurtPthreadPthreadAttrGetstacksize(attr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, detachstate: CInt): CInt =
    libcNewQurtPthreadPthreadAttrSetdetachstate(attr.rawAddress.toCPointer<ByteVar>(), detachstate.toInt()).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    libcNewQurtPthreadPthreadAttrGetdetachstate(attr.rawAddress.toCPointer<ByteVar>(), detachstate.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    libcNewQurtPthreadPthreadMutexInit(mutex.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexDestroy(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexLock(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexTrylock(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexUnlock(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, kind: CInt): CInt =
    libcNewQurtPthreadPthreadMutexattrSettype(attr.rawAddress.toCPointer<ByteVar>(), kind.toInt()).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, kind: MutPtr): CInt =
    libcNewQurtPthreadPthreadMutexattrGettype(attr.rawAddress.toCPointer<ByteVar>(), kind.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    libcNewQurtPthreadPthreadCondInit(cond.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    libcNewQurtPthreadPthreadCondDestroy(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    libcNewQurtPthreadPthreadCondWait(cond.rawAddress.toCPointer<ByteVar>(), mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    libcNewQurtPthreadPthreadCondTimedwait(cond.rawAddress.toCPointer<ByteVar>(), mutex.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    libcNewQurtPthreadPthreadCondSignal(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    libcNewQurtPthreadPthreadCondBroadcast(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    libcNewQurtPthreadPthreadCondattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    libcNewQurtPthreadPthreadCondattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcNewQurtPthreadPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.toInt()).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, destructor: CFnPtr?): CInt =
    libcNewQurtPthreadPthreadKeyCreate(key.rawAddress.toCPointer<ByteVar>(), (destructor?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    libcNewQurtPthreadPthreadKeyDelete(key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(libcNewQurtPthreadPthreadGetspecific(key.toInt())?.toLong() ?: 0L)

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    libcNewQurtPthreadPthreadSetspecific(key.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr): CInt =
    libcNewQurtPthreadPthreadOnce(onceControl.rawAddress.toCPointer<ByteVar>(), initRoutine.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    libcNewQurtPthreadPthreadGetnameNp(thread.toUInt(), name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcNewQurtPthreadPthreadAttrSetaffinityNp(attr.rawAddress.toCPointer<ByteVar>(), cpusetsize.toULong(), cpuset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcNewQurtPthreadPthreadAttrGetaffinityNp(attr.rawAddress.toCPointer<ByteVar>(), cpusetsize.toULong(), cpuset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixMemalign(memptr: MutPtr, alignment: SizeT, size: SizeT): CInt =
    libcNewQurtPthreadPosixMemalign(memptr.rawAddress.toCPointer<ByteVar>(), alignment.toULong(), size.toULong()).toCInt()
