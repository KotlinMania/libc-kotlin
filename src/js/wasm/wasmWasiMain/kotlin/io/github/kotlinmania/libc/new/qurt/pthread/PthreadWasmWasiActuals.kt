@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ClockidT
import io.github.kotlinmania.libc.new.qurt.PthreadKeyT
import io.github.kotlinmania.libc.new.qurt.PthreadT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCreate")
private external fun wasiLibcNewQurtPthreadPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCreate(thread.rawAddress.toInt(), attr.rawAddress.toInt(), startRoutine.rawAddress.toInt(), arg.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadJoin")
private external fun wasiLibcNewQurtPthreadPthreadJoin(p0: Int, p1: Int): Int

public actual fun pthreadJoin(thread: PthreadT, retval: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadJoin(thread.toInt(), retval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadDetach")
private external fun wasiLibcNewQurtPthreadPthreadDetach(p0: Int): Int

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasiLibcNewQurtPthreadPthreadDetach(thread.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadExit")
private external fun wasiLibcNewQurtPthreadPthreadExit(p0: Int)

public actual fun pthreadExit(retval: MutPtr): Nothing {
    wasiLibcNewQurtPthreadPthreadExit(retval.rawAddress.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadSelf")
private external fun wasiLibcNewQurtPthreadPthreadSelf(): Int

public actual fun pthreadSelf(): PthreadT =
    wasiLibcNewQurtPthreadPthreadSelf().toCUint()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadEqual")
private external fun wasiLibcNewQurtPthreadPthreadEqual(p0: Int, p1: Int): Int

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasiLibcNewQurtPthreadPthreadEqual(t1.toInt(), t2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrInit")
private external fun wasiLibcNewQurtPthreadPthreadAttrInit(p0: Int): Int

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadAttrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrDestroy")
private external fun wasiLibcNewQurtPthreadPthreadAttrDestroy(p0: Int): Int

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadAttrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrSetstacksize")
private external fun wasiLibcNewQurtPthreadPthreadAttrSetstacksize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    wasiLibcNewQurtPthreadPthreadAttrSetstacksize(attr.rawAddress.toInt(), stacksize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrGetstacksize")
private external fun wasiLibcNewQurtPthreadPthreadAttrGetstacksize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadAttrGetstacksize(attr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrSetdetachstate")
private external fun wasiLibcNewQurtPthreadPthreadAttrSetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, detachstate: CInt): CInt =
    wasiLibcNewQurtPthreadPthreadAttrSetdetachstate(attr.rawAddress.toInt(), detachstate.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrGetdetachstate")
private external fun wasiLibcNewQurtPthreadPthreadAttrGetdetachstate(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadAttrGetdetachstate(attr.rawAddress.toInt(), detachstate.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexInit")
private external fun wasiLibcNewQurtPthreadPthreadMutexInit(p0: Int, p1: Int): Int

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexInit(mutex.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexDestroy")
private external fun wasiLibcNewQurtPthreadPthreadMutexDestroy(p0: Int): Int

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexDestroy(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexLock")
private external fun wasiLibcNewQurtPthreadPthreadMutexLock(p0: Int): Int

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexLock(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexTrylock")
private external fun wasiLibcNewQurtPthreadPthreadMutexTrylock(p0: Int): Int

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexTrylock(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexUnlock")
private external fun wasiLibcNewQurtPthreadPthreadMutexUnlock(p0: Int): Int

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexUnlock(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexattrInit")
private external fun wasiLibcNewQurtPthreadPthreadMutexattrInit(p0: Int): Int

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexattrDestroy")
private external fun wasiLibcNewQurtPthreadPthreadMutexattrDestroy(p0: Int): Int

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexattrSettype")
private external fun wasiLibcNewQurtPthreadPthreadMutexattrSettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSettype(attr: MutPtr, kind: CInt): CInt =
    wasiLibcNewQurtPthreadPthreadMutexattrSettype(attr.rawAddress.toInt(), kind.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadMutexattrGettype")
private external fun wasiLibcNewQurtPthreadPthreadMutexattrGettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGettype(attr: ConstPtr, kind: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadMutexattrGettype(attr.rawAddress.toInt(), kind.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondInit")
private external fun wasiLibcNewQurtPthreadPthreadCondInit(p0: Int, p1: Int): Int

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondInit(cond.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondDestroy")
private external fun wasiLibcNewQurtPthreadPthreadCondDestroy(p0: Int): Int

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondDestroy(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondWait")
private external fun wasiLibcNewQurtPthreadPthreadCondWait(p0: Int, p1: Int): Int

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondWait(cond.rawAddress.toInt(), mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondTimedwait")
private external fun wasiLibcNewQurtPthreadPthreadCondTimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondTimedwait(cond.rawAddress.toInt(), mutex.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondSignal")
private external fun wasiLibcNewQurtPthreadPthreadCondSignal(p0: Int): Int

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondSignal(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondBroadcast")
private external fun wasiLibcNewQurtPthreadPthreadCondBroadcast(p0: Int): Int

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondBroadcast(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondattrInit")
private external fun wasiLibcNewQurtPthreadPthreadCondattrInit(p0: Int): Int

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondattrDestroy")
private external fun wasiLibcNewQurtPthreadPthreadCondattrDestroy(p0: Int): Int

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadCondattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadCondattrSetclock")
private external fun wasiLibcNewQurtPthreadPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcNewQurtPthreadPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadKeyCreate")
private external fun wasiLibcNewQurtPthreadPthreadKeyCreate(p0: Int, p1: Int): Int

public actual fun pthreadKeyCreate(key: MutPtr, destructor: CFnPtr?): CInt =
    wasiLibcNewQurtPthreadPthreadKeyCreate(key.rawAddress.toInt(), (destructor?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadKeyDelete")
private external fun wasiLibcNewQurtPthreadPthreadKeyDelete(p0: Int): Int

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasiLibcNewQurtPthreadPthreadKeyDelete(key.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadGetspecific")
private external fun wasiLibcNewQurtPthreadPthreadGetspecific(p0: Int): Int

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcNewQurtPthreadPthreadGetspecific(key.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadSetspecific")
private external fun wasiLibcNewQurtPthreadPthreadSetspecific(p0: Int, p1: Int): Int

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcNewQurtPthreadPthreadSetspecific(key.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadOnce")
private external fun wasiLibcNewQurtPthreadPthreadOnce(p0: Int, p1: Int): Int

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr): CInt =
    wasiLibcNewQurtPthreadPthreadOnce(onceControl.rawAddress.toInt(), initRoutine.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadGetnameNp")
private external fun wasiLibcNewQurtPthreadPthreadGetnameNp(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcNewQurtPthreadPthreadGetnameNp(thread.toInt(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrSetaffinityNp")
private external fun wasiLibcNewQurtPthreadPthreadAttrSetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcNewQurtPthreadPthreadAttrSetaffinityNp(attr.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPthreadAttrGetaffinityNp")
private external fun wasiLibcNewQurtPthreadPthreadAttrGetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadAttrGetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcNewQurtPthreadPthreadAttrGetaffinityNp(attr.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtPthreadPosixMemalign")
private external fun wasiLibcNewQurtPthreadPosixMemalign(p0: Int, p1: Long, p2: Long): Int

public actual fun posixMemalign(memptr: MutPtr, alignment: SizeT, size: SizeT): CInt =
    wasiLibcNewQurtPthreadPosixMemalign(memptr.rawAddress.toInt(), alignment.toLong(), size.toLong()).toCInt()
