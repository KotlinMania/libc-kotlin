@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.teeos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcTeeosCalloc")
private external fun wasiLibcTeeosCalloc(p0: Long, p1: Long): Int

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosCalloc(nobj.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosMalloc")
private external fun wasiLibcTeeosMalloc(p0: Long): Int

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosMalloc(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosRealloc")
private external fun wasiLibcTeeosRealloc(p0: Int, p1: Long): Int

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosRealloc(p.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosAlignedAlloc")
private external fun wasiLibcTeeosAlignedAlloc(p0: Long, p1: Long): Int

public actual fun alignedAlloc(align: SizeT, len: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosAlignedAlloc(align.toLong(), len.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosFree")
private external fun wasiLibcTeeosFree(p0: Int)

public actual fun free(p: MutPtr) {
    wasiLibcTeeosFree(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcTeeosPosixMemalign")
private external fun wasiLibcTeeosPosixMemalign(p0: Int, p1: Long, p2: Long): Int

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    wasiLibcTeeosPosixMemalign(memptr.rawAddress.toInt(), align.toLong(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosMemchr")
private external fun wasiLibcTeeosMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosMemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosWmemchr")
private external fun wasiLibcTeeosWmemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosWmemchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosMemcmp")
private external fun wasiLibcTeeosMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    wasiLibcTeeosMemcmp(cx.rawAddress.toInt(), ct.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosMemcpy")
private external fun wasiLibcTeeosMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosMemcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosMemmove")
private external fun wasiLibcTeeosMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosMemmove(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosMemset")
private external fun wasiLibcTeeosMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosMemset(dest.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSelf")
private external fun wasiLibcTeeosPthreadSelf(): Long

public actual fun pthreadSelf(): PthreadT =
    wasiLibcTeeosPthreadSelf().toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadJoin")
private external fun wasiLibcTeeosPthreadJoin(p0: Long, p1: Int): Int

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    wasiLibcTeeosPthreadJoin(native.toLong(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadExit")
private external fun wasiLibcTeeosPthreadExit(p0: Int)

public actual fun pthreadExit(value: MutPtr): Nothing {
    wasiLibcTeeosPthreadExit(value.rawAddress.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrInit")
private external fun wasiLibcTeeosPthreadAttrInit(p0: Int): Int

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasiLibcTeeosPthreadAttrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrDestroy")
private external fun wasiLibcTeeosPthreadAttrDestroy(p0: Int): Int

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasiLibcTeeosPthreadAttrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrGetstack")
private external fun wasiLibcTeeosPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcTeeosPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrSetstacksize")
private external fun wasiLibcTeeosPthreadAttrSetstacksize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    wasiLibcTeeosPthreadAttrSetstacksize(attr.rawAddress.toInt(), stackSize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrGetstacksize")
private external fun wasiLibcTeeosPthreadAttrGetstacksize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    wasiLibcTeeosPthreadAttrGetstacksize(attr.rawAddress.toInt(), size.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrSettee")
private external fun wasiLibcTeeosPthreadAttrSettee(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadAttrSettee(attr: MutPtr, ca: CInt, taskId: CInt, shadow: CInt): CInt =
    wasiLibcTeeosPthreadAttrSettee(attr.rawAddress.toInt(), ca.toInt(), taskId.toInt(), shadow.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSchedYield")
private external fun wasiLibcTeeosSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcTeeosSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadKeyCreate")
private external fun wasiLibcTeeosPthreadKeyCreate(p0: Int, p1: Int): Int

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    wasiLibcTeeosPthreadKeyCreate(key.rawAddress.toInt(), (dtor?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadKeyDelete")
private external fun wasiLibcTeeosPthreadKeyDelete(p0: Int): Int

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasiLibcTeeosPthreadKeyDelete(key.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadGetspecific")
private external fun wasiLibcTeeosPthreadGetspecific(p0: Int): Int

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcTeeosPthreadGetspecific(key.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSetspecific")
private external fun wasiLibcTeeosPthreadSetspecific(p0: Int, p1: Int): Int

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcTeeosPthreadSetspecific(key.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexDestroy")
private external fun wasiLibcTeeosPthreadMutexDestroy(p0: Int): Int

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadMutexDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexInit")
private external fun wasiLibcTeeosPthreadMutexInit(p0: Int, p1: Int): Int

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    wasiLibcTeeosPthreadMutexInit(lock.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexLock")
private external fun wasiLibcTeeosPthreadMutexLock(p0: Int): Int

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadMutexLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexTrylock")
private external fun wasiLibcTeeosPthreadMutexTrylock(p0: Int): Int

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadMutexTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexUnlock")
private external fun wasiLibcTeeosPthreadMutexUnlock(p0: Int): Int

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadMutexUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexattrDestroy")
private external fun wasiLibcTeeosPthreadMutexattrDestroy(p0: Int): Int

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasiLibcTeeosPthreadMutexattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexattrInit")
private external fun wasiLibcTeeosPthreadMutexattrInit(p0: Int): Int

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasiLibcTeeosPthreadMutexattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexattrSettype")
private external fun wasiLibcTeeosPthreadMutexattrSettype(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    wasiLibcTeeosPthreadMutexattrSettype(attr.rawAddress.toInt(), type.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexattrSetpshared")
private external fun wasiLibcTeeosPthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcTeeosPthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCondBroadcast")
private external fun wasiLibcTeeosPthreadCondBroadcast(p0: Int): Int

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasiLibcTeeosPthreadCondBroadcast(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCondDestroy")
private external fun wasiLibcTeeosPthreadCondDestroy(p0: Int): Int

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasiLibcTeeosPthreadCondDestroy(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCondInit")
private external fun wasiLibcTeeosPthreadCondInit(p0: Int, p1: Int): Int

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasiLibcTeeosPthreadCondInit(cond.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCondSignal")
private external fun wasiLibcTeeosPthreadCondSignal(p0: Int): Int

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasiLibcTeeosPthreadCondSignal(cond.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCondWait")
private external fun wasiLibcTeeosPthreadCondWait(p0: Int, p1: Int): Int

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    wasiLibcTeeosPthreadCondWait(cond.rawAddress.toInt(), lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCondTimedwait")
private external fun wasiLibcTeeosPthreadCondTimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcTeeosPthreadCondTimedwait(cond.rawAddress.toInt(), lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexattrSetrobust")
private external fun wasiLibcTeeosPthreadMutexattrSetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    wasiLibcTeeosPthreadMutexattrSetrobust(attr.rawAddress.toInt(), robustness.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadCreate")
private external fun wasiLibcTeeosPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcTeeosPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSpinInit")
private external fun wasiLibcTeeosPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcTeeosPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSpinDestroy")
private external fun wasiLibcTeeosPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSpinLock")
private external fun wasiLibcTeeosPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSpinTrylock")
private external fun wasiLibcTeeosPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSpinUnlock")
private external fun wasiLibcTeeosPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcTeeosPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSetschedprio")
private external fun wasiLibcTeeosPthreadSetschedprio(p0: Long, p1: Int): Int

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasiLibcTeeosPthreadSetschedprio(native.toLong(), priority.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadOnce")
private external fun wasiLibcTeeosPthreadOnce(p0: Int, p1: Int): Int

public actual fun pthreadOnce(pot: MutPtr, f: CFnPtr?): CInt =
    wasiLibcTeeosPthreadOnce(pot.rawAddress.toInt(), (f?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadEqual")
private external fun wasiLibcTeeosPthreadEqual(p0: Long, p1: Long): Int

public actual fun pthreadEqual(p1: PthreadT, p2: PthreadT): CInt =
    wasiLibcTeeosPthreadEqual(p1.toLong(), p2.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadMutexattrSetprotocol")
private external fun wasiLibcTeeosPthreadMutexattrSetprotocol(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetprotocol(a: MutPtr, protocol: CInt): CInt =
    wasiLibcTeeosPthreadMutexattrSetprotocol(a.rawAddress.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadAttrSetstack")
private external fun wasiLibcTeeosPthreadAttrSetstack(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadAttrSetstack(attr: MutPtr, stack: MutPtr, size: SizeT): CInt =
    wasiLibcTeeosPthreadAttrSetstack(attr.rawAddress.toInt(), stack.rawAddress.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadSetaffinityNp")
private external fun wasiLibcTeeosPthreadSetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadSetaffinityNp(td: PthreadT, size: SizeT, set: ConstPtr): CInt =
    wasiLibcTeeosPthreadSetaffinityNp(td.toLong(), size.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPthreadGetaffinityNp")
private external fun wasiLibcTeeosPthreadGetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadGetaffinityNp(td: PthreadT, size: SizeT, set: MutPtr): CInt =
    wasiLibcTeeosPthreadGetaffinityNp(td.toLong(), size.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosPrintf")
private external fun wasiLibcTeeosPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcTeeosPrintf(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosScanf")
private external fun wasiLibcTeeosScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcTeeosScanf(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSnprintf")
private external fun wasiLibcTeeosSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcTeeosSnprintf(s.rawAddress.toInt(), n.toLong(), fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSprintf")
private external fun wasiLibcTeeosSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(s: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcTeeosSprintf(s.rawAddress.toInt(), fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosVsnprintf")
private external fun wasiLibcTeeosVsnprintf(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun vsnprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, ap: VaList): CInt =
    wasiLibcTeeosVsnprintf(s.rawAddress.toInt(), n.toLong(), fmt.rawAddress.toInt(), ap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosVsprintf")
private external fun wasiLibcTeeosVsprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vsprintf(s: MutPtr, fmt: ConstPtr, ap: VaList): CInt =
    wasiLibcTeeosVsprintf(s.rawAddress.toInt(), fmt.rawAddress.toInt(), ap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosAbort")
private external fun wasiLibcTeeosAbort()

public actual fun abort(): Nothing {
    wasiLibcTeeosAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcTeeosSchedGetaffinity")
private external fun wasiLibcTeeosSchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcTeeosSchedGetaffinity(pid.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSchedSetaffinity")
private external fun wasiLibcTeeosSchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcTeeosSchedSetaffinity(pid.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSysconf")
private external fun wasiLibcTeeosSysconf(p0: Int): Long

public actual fun sysconf(name: CInt): CLong =
    wasiLibcTeeosSysconf(name.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcTeeosMmap")
private external fun wasiLibcTeeosMmap(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasiLibcTeeosMmap(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosMunmap")
private external fun wasiLibcTeeosMunmap(p0: Int, p1: Long): Int

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasiLibcTeeosMunmap(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosErrnoLocation")
private external fun wasiLibcTeeosErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcTeeosErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosStrerror")
private external fun wasiLibcTeeosStrerror(p0: Int): Int

public actual fun strerror(e: CInt): MutPtr =
    MutPtr(wasiLibcTeeosStrerror(e.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosClockGettime")
private external fun wasiLibcTeeosClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasiLibcTeeosClockGettime(clockId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosGetpid")
private external fun wasiLibcTeeosGetpid(): Int

public actual fun getpid(): PidT =
    wasiLibcTeeosGetpid().toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosGettimeofday")
private external fun wasiLibcTeeosGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tv: MutPtr, tz: MutPtr): CInt =
    wasiLibcTeeosGettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrftime")
private external fun wasiLibcTeeosStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(restrict: MutPtr, sz: SizeT, restrict1: ConstPtr, restrict2: ConstPtr): SizeT =
    wasiLibcTeeosStrftime(restrict.rawAddress.toInt(), sz.toLong(), restrict1.rawAddress.toInt(), restrict2.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosTime")
private external fun wasiLibcTeeosTime(p0: Int): Long

public actual fun time(t: MutPtr): TimeT =
    wasiLibcTeeosTime(t.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemClose")
private external fun wasiLibcTeeosSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcTeeosSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemDestroy")
private external fun wasiLibcTeeosSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcTeeosSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemGetvalue")
private external fun wasiLibcTeeosSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, valp: MutPtr): CInt =
    wasiLibcTeeosSemGetvalue(sem.rawAddress.toInt(), valp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemInit")
private external fun wasiLibcTeeosSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcTeeosSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemOpen")
private external fun wasiLibcTeeosSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcTeeosSemOpen(name.rawAddress.toInt(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosSemPost")
private external fun wasiLibcTeeosSemPost(p0: Int): Int

public actual fun semPost(sem: MutPtr): CInt =
    wasiLibcTeeosSemPost(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemUnlink")
private external fun wasiLibcTeeosSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcTeeosSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSemWait")
private external fun wasiLibcTeeosSemWait(p0: Int): Int

public actual fun semWait(sem: MutPtr): CInt =
    wasiLibcTeeosSemWait(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSetlocale")
private external fun wasiLibcTeeosSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(cat: CInt, name: ConstPtr): MutPtr =
    MutPtr(wasiLibcTeeosSetlocale(cat.toInt(), name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosStrcoll")
private external fun wasiLibcTeeosStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(l: ConstPtr, r: ConstPtr): CInt =
    wasiLibcTeeosStrcoll(l.rawAddress.toInt(), r.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrxfrm")
private external fun wasiLibcTeeosStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    wasiLibcTeeosStrxfrm(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrtod")
private external fun wasiLibcTeeosStrtod(p0: Int, p1: Int): Double

public actual fun strtod(s: ConstPtr, p: MutPtr): CDouble =
    wasiLibcTeeosStrtod(s.rawAddress.toInt(), p.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosMbrtowc")
private external fun wasiLibcTeeosMbrtowc(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mbrtowc(wc: MutPtr, src: ConstPtr, n: SizeT, st: MutPtr): SizeT =
    wasiLibcTeeosMbrtowc(wc.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong(), st.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosWcrtomb")
private external fun wasiLibcTeeosWcrtomb(p0: Int, p1: Int, p2: Int): Long

public actual fun wcrtomb(s: MutPtr, wc: WcharT, st: MutPtr): SizeT =
    wasiLibcTeeosWcrtomb(s.rawAddress.toInt(), wc.toInt(), st.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosWctob")
private external fun wasiLibcTeeosWctob(p0: Int): Int

public actual fun wctob(c: WintT): CInt =
    wasiLibcTeeosWctob(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosSrandom")
private external fun wasiLibcTeeosSrandom(p0: Int)

public actual fun srandom(seed: CUint) {
    wasiLibcTeeosSrandom(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcTeeosInitstate")
private external fun wasiLibcTeeosInitstate(p0: Int, p1: Int, p2: Long): Int

public actual fun initstate(seed: CUint, state: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosInitstate(seed.toInt(), state.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosSetstate")
private external fun wasiLibcTeeosSetstate(p0: Int): Int

public actual fun setstate(state: MutPtr): MutPtr =
    MutPtr(wasiLibcTeeosSetstate(state.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosRandom")
private external fun wasiLibcTeeosRandom(): Long

public actual fun random(): CLong =
    wasiLibcTeeosRandom().toCLong()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrchr")
private external fun wasiLibcTeeosStrchr(p0: Int, p1: Int): Int

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcTeeosStrchr(s.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosStrlen")
private external fun wasiLibcTeeosStrlen(p0: Int): Long

public actual fun strlen(cs: ConstPtr): SizeT =
    wasiLibcTeeosStrlen(cs.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrcmp")
private external fun wasiLibcTeeosStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(l: ConstPtr, r: ConstPtr): CInt =
    wasiLibcTeeosStrcmp(l.rawAddress.toInt(), r.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrcpy")
private external fun wasiLibcTeeosStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcTeeosStrcpy(dest.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosStrncmp")
private external fun wasiLibcTeeosStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(l: ConstPtr, r: ConstPtr, n: SizeT): CInt =
    wasiLibcTeeosStrncmp(l.rawAddress.toInt(), r.rawAddress.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrncpy")
private external fun wasiLibcTeeosStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcTeeosStrncpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosStrnlen")
private external fun wasiLibcTeeosStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    wasiLibcTeeosStrnlen(cs.rawAddress.toInt(), n.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrrchr")
private external fun wasiLibcTeeosStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcTeeosStrrchr(s.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosStrstr")
private external fun wasiLibcTeeosStrstr(p0: Int, p1: Int): Int

public actual fun strstr(h: ConstPtr, n: ConstPtr): MutPtr =
    MutPtr(wasiLibcTeeosStrstr(h.rawAddress.toInt(), n.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosWcschr")
private external fun wasiLibcTeeosWcschr(p0: Int, p1: Int): Int

public actual fun wcschr(s: ConstPtr, c: WcharT): MutPtr =
    MutPtr(wasiLibcTeeosWcschr(s.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosWcslen")
private external fun wasiLibcTeeosWcslen(p0: Int): Long

public actual fun wcslen(s: ConstPtr): SizeT =
    wasiLibcTeeosWcslen(s.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcTeeosIsalpha")
private external fun wasiLibcTeeosIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcTeeosIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIsascii")
private external fun wasiLibcTeeosIsascii(p0: Int): Int

public actual fun isascii(c: CInt): CInt =
    wasiLibcTeeosIsascii(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIsdigit")
private external fun wasiLibcTeeosIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcTeeosIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIslower")
private external fun wasiLibcTeeosIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcTeeosIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIsprint")
private external fun wasiLibcTeeosIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcTeeosIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIsspace")
private external fun wasiLibcTeeosIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcTeeosIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIswctype")
private external fun wasiLibcTeeosIswctype(p0: Int, p1: Long): Int

public actual fun iswctype(wc: WintT, ttype: WctypeT): CInt =
    wasiLibcTeeosIswctype(wc.toInt(), ttype.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIswdigit")
private external fun wasiLibcTeeosIswdigit(p0: Int): Int

public actual fun iswdigit(wc: WintT): CInt =
    wasiLibcTeeosIswdigit(wc.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIswlower")
private external fun wasiLibcTeeosIswlower(p0: Int): Int

public actual fun iswlower(wc: WintT): CInt =
    wasiLibcTeeosIswlower(wc.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIswspace")
private external fun wasiLibcTeeosIswspace(p0: Int): Int

public actual fun iswspace(wc: WintT): CInt =
    wasiLibcTeeosIswspace(wc.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosIswupper")
private external fun wasiLibcTeeosIswupper(p0: Int): Int

public actual fun iswupper(wc: WintT): CInt =
    wasiLibcTeeosIswupper(wc.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosTowupper")
private external fun wasiLibcTeeosTowupper(p0: Int): Int

public actual fun towupper(wc: WintT): WintT =
    wasiLibcTeeosTowupper(wc.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcTeeosTowlower")
private external fun wasiLibcTeeosTowlower(p0: Int): Int

public actual fun towlower(wc: WintT): WintT =
    wasiLibcTeeosTowlower(wc.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcTeeosAtan")
private external fun wasiLibcTeeosAtan(p0: Double): Double

public actual fun atan(x: CDouble): CDouble =
    wasiLibcTeeosAtan(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosCeil")
private external fun wasiLibcTeeosCeil(p0: Double): Double

public actual fun ceil(x: CDouble): CDouble =
    wasiLibcTeeosCeil(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosCeilf")
private external fun wasiLibcTeeosCeilf(p0: Float): Float

public actual fun ceilf(x: CFloat): CFloat =
    wasiLibcTeeosCeilf(x.toFloat()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcTeeosExp")
private external fun wasiLibcTeeosExp(p0: Double): Double

public actual fun exp(x: CDouble): CDouble =
    wasiLibcTeeosExp(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosFabs")
private external fun wasiLibcTeeosFabs(p0: Double): Double

public actual fun fabs(x: CDouble): CDouble =
    wasiLibcTeeosFabs(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosFloor")
private external fun wasiLibcTeeosFloor(p0: Double): Double

public actual fun floor(x: CDouble): CDouble =
    wasiLibcTeeosFloor(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosFrexp")
private external fun wasiLibcTeeosFrexp(p0: Double, p1: Int): Double

public actual fun frexp(x: CDouble, e: MutPtr): CDouble =
    wasiLibcTeeosFrexp(x.toDouble(), e.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosLog")
private external fun wasiLibcTeeosLog(p0: Double): Double

public actual fun log(x: CDouble): CDouble =
    wasiLibcTeeosLog(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosLog2")
private external fun wasiLibcTeeosLog2(p0: Double): Double

public actual fun log2(x: CDouble): CDouble =
    wasiLibcTeeosLog2(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosPow")
private external fun wasiLibcTeeosPow(p0: Double, p1: Double): Double

public actual fun pow(x: CDouble, y: CDouble): CDouble =
    wasiLibcTeeosPow(x.toDouble(), y.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosRoundf")
private external fun wasiLibcTeeosRoundf(p0: Float): Float

public actual fun roundf(x: CFloat): CFloat =
    wasiLibcTeeosRoundf(x.toFloat()).toCFloat()

@kotlin.wasm.WasmImport("libc", "libcTeeosScalbn")
private external fun wasiLibcTeeosScalbn(p0: Double, p1: Int): Double

public actual fun scalbn(x: CDouble, n: CInt): CDouble =
    wasiLibcTeeosScalbn(x.toDouble(), n.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosSqrt")
private external fun wasiLibcTeeosSqrt(p0: Double): Double

public actual fun sqrt(x: CDouble): CDouble =
    wasiLibcTeeosSqrt(x.toDouble()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosAbs")
private external fun wasiLibcTeeosAbs(p0: Int): Int

public actual fun abs(x: CInt): CInt =
    wasiLibcTeeosAbs(x.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosAtof")
private external fun wasiLibcTeeosAtof(p0: Int): Double

public actual fun atof(s: ConstPtr): CDouble =
    wasiLibcTeeosAtof(s.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcTeeosAtoi")
private external fun wasiLibcTeeosAtoi(p0: Int): Int

public actual fun atoi(s: ConstPtr): CInt =
    wasiLibcTeeosAtoi(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcTeeosAtol")
private external fun wasiLibcTeeosAtol(p0: Int): Long

public actual fun atol(s: ConstPtr): CLong =
    wasiLibcTeeosAtol(s.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcTeeosAtoll")
private external fun wasiLibcTeeosAtoll(p0: Int): Long

public actual fun atoll(s: ConstPtr): CLonglong =
    wasiLibcTeeosAtoll(s.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcTeeosBsearch")
private external fun wasiLibcTeeosBsearch(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nel: SizeT, width: SizeT, cmp: CFnPtr): MutPtr =
    MutPtr(wasiLibcTeeosBsearch(key.rawAddress.toInt(), base.rawAddress.toInt(), nel.toLong(), width.toLong(), cmp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosDiv")
private external fun wasiLibcTeeosDiv(p0: Int, p1: Int, p2: Int)

public actual fun div(num: CInt, den: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcTeeosDiv(num.toInt(), den.toInt(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcTeeosEcvt")
private external fun wasiLibcTeeosEcvt(p0: Double, p1: Int, p2: Int, p3: Int): Int

public actual fun ecvt(x: CDouble, n: CInt, dp: MutPtr, sign: MutPtr): MutPtr =
    MutPtr(wasiLibcTeeosEcvt(x.toDouble(), n.toInt(), dp.rawAddress.toInt(), sign.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcTeeosImaxabs")
private external fun wasiLibcTeeosImaxabs(p0: Long): Long

public actual fun imaxabs(a: IntmaxT): IntmaxT =
    wasiLibcTeeosImaxabs(a)

@kotlin.wasm.WasmImport("libc", "libcTeeosLlabs")
private external fun wasiLibcTeeosLlabs(p0: Long): Long

public actual fun llabs(a: CLonglong): CLonglong =
    wasiLibcTeeosLlabs(a.toLong()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcTeeosQsort")
private external fun wasiLibcTeeosQsort(p0: Int, p1: Long, p2: Long, p3: Int)

public actual fun qsort(base: MutPtr, nel: SizeT, width: SizeT, cmp: CFnPtr) {
    wasiLibcTeeosQsort(base.rawAddress.toInt(), nel.toLong(), width.toLong(), cmp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcTeeosStrtoul")
private external fun wasiLibcTeeosStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(s: ConstPtr, p: MutPtr, base: CInt): CUlong =
    wasiLibcTeeosStrtoul(s.rawAddress.toInt(), p.rawAddress.toInt(), base.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcTeeosStrtol")
private external fun wasiLibcTeeosStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(s: ConstPtr, p: MutPtr, base: CInt): CLong =
    wasiLibcTeeosStrtol(s.rawAddress.toInt(), p.rawAddress.toInt(), base.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcTeeosWcstod")
private external fun wasiLibcTeeosWcstod(p0: Int, p1: Int): Double

public actual fun wcstod(s: ConstPtr, p: MutPtr): CDouble =
    wasiLibcTeeosWcstod(s.rawAddress.toInt(), p.rawAddress.toInt()).toCDouble()
