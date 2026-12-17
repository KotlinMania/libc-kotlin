@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val teeosNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosCalloc(nobj.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosMalloc(size.toLong().toString()) as String).toLong())

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosRealloc(p.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun alignedAlloc(align: SizeT, len: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosAlignedAlloc(align.toLong().toString(), len.toLong().toString()) as String).toLong())

public actual fun free(p: MutPtr) {
    teeosNapiAddon.libcTeeosFree(p.rawAddress.toString())
}

public actual fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    (teeosNapiAddon.libcTeeosPosixMemalign(memptr.rawAddress.toString(), align.toLong().toString(), size.toLong().toString()) as Int).toCInt()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosMemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosWmemchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    (teeosNapiAddon.libcTeeosMemcmp(cx.rawAddress.toString(), ct.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosMemcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosMemmove(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosMemset(dest.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun pthreadSelf(): PthreadT =
    (teeosNapiAddon.libcTeeosPthreadSelf() as String).toULong().toCUlong()

public actual fun pthreadJoin(native: PthreadT, value: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadJoin(native.toLong().toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    teeosNapiAddon.libcTeeosPthreadExit(value.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrSetstacksize(attr.rawAddress.toString(), stackSize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrGetstacksize(attr.rawAddress.toString(), size.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSettee(attr: MutPtr, ca: CInt, taskId: CInt, shadow: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrSettee(attr.rawAddress.toString(), ca.toInt(), taskId.toInt(), shadow.toInt()) as Int).toCInt()

public actual fun schedYield(): CInt =
    (teeosNapiAddon.libcTeeosSchedYield() as Int).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    (teeosNapiAddon.libcTeeosPthreadKeyCreate(key.rawAddress.toString(), (dtor?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    (teeosNapiAddon.libcTeeosPthreadKeyDelete(key.toInt()) as Int).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosPthreadGetspecific(key.toInt()) as String).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadSetspecific(key.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexDestroy(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexInit(lock.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexLock(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTrylock(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexUnlock(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexattrSettype(attr.rawAddress.toString(), type.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCondBroadcast(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCondDestroy(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCondInit(cond.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCondSignal(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCondWait(cond.rawAddress.toString(), lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCondTimedwait(cond.rawAddress.toString(), lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexattrSetrobust(attr.rawAddress.toString(), robustness.toInt()) as Int).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadSetschedprio(native.toLong().toString(), priority.toInt()) as Int).toCInt()

public actual fun pthreadOnce(pot: MutPtr, f: CFnPtr?): CInt =
    (teeosNapiAddon.libcTeeosPthreadOnce(pot.rawAddress.toString(), (f?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadEqual(p1: PthreadT, p2: PthreadT): CInt =
    (teeosNapiAddon.libcTeeosPthreadEqual(p1.toLong().toString(), p2.toLong().toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetprotocol(a: MutPtr, protocol: CInt): CInt =
    (teeosNapiAddon.libcTeeosPthreadMutexattrSetprotocol(a.rawAddress.toString(), protocol.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stack: MutPtr, size: SizeT): CInt =
    (teeosNapiAddon.libcTeeosPthreadAttrSetstack(attr.rawAddress.toString(), stack.rawAddress.toString(), size.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetaffinityNp(td: PthreadT, size: SizeT, set: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadSetaffinityNp(td.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetaffinityNp(td: PthreadT, size: SizeT, set: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosPthreadGetaffinityNp(td.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun printf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    (teeosNapiAddon.libcTeeosPrintf(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun scanf(fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    (teeosNapiAddon.libcTeeosScanf(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    (teeosNapiAddon.libcTeeosSnprintf(s.rawAddress.toString(), n.toLong().toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sprintf(s: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    (teeosNapiAddon.libcTeeosSprintf(s.rawAddress.toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun vsnprintf(s: MutPtr, n: SizeT, fmt: ConstPtr, ap: VaList): CInt =
    (teeosNapiAddon.libcTeeosVsnprintf(s.rawAddress.toString(), n.toLong().toString(), fmt.rawAddress.toString(), ap.rawAddress.toString()) as Int).toCInt()

public actual fun vsprintf(s: MutPtr, fmt: ConstPtr, ap: VaList): CInt =
    (teeosNapiAddon.libcTeeosVsprintf(s.rawAddress.toString(), fmt.rawAddress.toString(), ap.rawAddress.toString()) as Int).toCInt()

public actual fun abort(): Nothing {
    teeosNapiAddon.libcTeeosAbort()
    kmAbort()
}

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosSchedGetaffinity(pid.toInt(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosSchedSetaffinity(pid.toInt(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun sysconf(name: CInt): CLong =
    (teeosNapiAddon.libcTeeosSysconf(name.toInt()) as String).toLong().toCLong()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosMmap(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()) as String).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    (teeosNapiAddon.libcTeeosMunmap(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosErrnoLocation() as String).toLong())

public actual fun strerror(e: CInt): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosStrerror(e.toInt()) as String).toLong())

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosClockGettime(clockId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun getpid(): PidT =
    (teeosNapiAddon.libcTeeosGetpid() as Int).toCInt()

public actual fun gettimeofday(tv: MutPtr, tz: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosGettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun strftime(restrict: MutPtr, sz: SizeT, restrict1: ConstPtr, restrict2: ConstPtr): SizeT =
    (teeosNapiAddon.libcTeeosStrftime(restrict.rawAddress.toString(), sz.toLong().toString(), restrict1.rawAddress.toString(), restrict2.rawAddress.toString()) as String).toULong().toUsize()

public actual fun time(t: MutPtr): TimeT =
    (teeosNapiAddon.libcTeeosTime(t.rawAddress.toString()) as String).toLong().toCLong()

public actual fun semClose(sem: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, valp: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosSemGetvalue(sem.rawAddress.toString(), valp.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (teeosNapiAddon.libcTeeosSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosSemOpen(name.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun semPost(sem: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosSemPost(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun semWait(sem: MutPtr): CInt =
    (teeosNapiAddon.libcTeeosSemWait(sem.rawAddress.toString()) as Int).toCInt()

public actual fun setlocale(cat: CInt, name: ConstPtr): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosSetlocale(cat.toInt(), name.rawAddress.toString()) as String).toLong())

public actual fun strcoll(l: ConstPtr, r: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosStrcoll(l.rawAddress.toString(), r.rawAddress.toString()) as Int).toCInt()

public actual fun strxfrm(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    (teeosNapiAddon.libcTeeosStrxfrm(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun strtod(s: ConstPtr, p: MutPtr): CDouble =
    (teeosNapiAddon.libcTeeosStrtod(s.rawAddress.toString(), p.rawAddress.toString()) as Double).toCDouble()

public actual fun mbrtowc(wc: MutPtr, src: ConstPtr, n: SizeT, st: MutPtr): SizeT =
    (teeosNapiAddon.libcTeeosMbrtowc(wc.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString(), st.rawAddress.toString()) as String).toULong().toUsize()

public actual fun wcrtomb(s: MutPtr, wc: WcharT, st: MutPtr): SizeT =
    (teeosNapiAddon.libcTeeosWcrtomb(s.rawAddress.toString(), wc.toInt(), st.rawAddress.toString()) as String).toULong().toUsize()

public actual fun wctob(c: WintT): CInt =
    (teeosNapiAddon.libcTeeosWctob(c.toInt()) as Int).toCInt()

public actual fun srandom(seed: CUint) {
    teeosNapiAddon.libcTeeosSrandom(seed.toInt())
}

public actual fun initstate(seed: CUint, state: MutPtr, size: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosInitstate(seed.toInt(), state.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun setstate(state: MutPtr): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosSetstate(state.rawAddress.toString()) as String).toLong())

public actual fun random(): CLong =
    (teeosNapiAddon.libcTeeosRandom() as String).toLong().toCLong()

public actual fun strchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosStrchr(s.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strlen(cs: ConstPtr): SizeT =
    (teeosNapiAddon.libcTeeosStrlen(cs.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strcmp(l: ConstPtr, r: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosStrcmp(l.rawAddress.toString(), r.rawAddress.toString()) as Int).toCInt()

public actual fun strcpy(dest: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosStrcpy(dest.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun strncmp(l: ConstPtr, r: ConstPtr, n: SizeT): CInt =
    (teeosNapiAddon.libcTeeosStrncmp(l.rawAddress.toString(), r.rawAddress.toString(), n.toLong().toString()) as Int).toCInt()

public actual fun strncpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosStrncpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    (teeosNapiAddon.libcTeeosStrnlen(cs.rawAddress.toString(), n.toLong().toString()) as String).toULong().toUsize()

public actual fun strrchr(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosStrrchr(s.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strstr(h: ConstPtr, n: ConstPtr): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosStrstr(h.rawAddress.toString(), n.rawAddress.toString()) as String).toLong())

public actual fun wcschr(s: ConstPtr, c: WcharT): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosWcschr(s.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun wcslen(s: ConstPtr): SizeT =
    (teeosNapiAddon.libcTeeosWcslen(s.rawAddress.toString()) as String).toULong().toUsize()

public actual fun isalpha(c: CInt): CInt =
    (teeosNapiAddon.libcTeeosIsalpha(c.toInt()) as Int).toCInt()

public actual fun isascii(c: CInt): CInt =
    (teeosNapiAddon.libcTeeosIsascii(c.toInt()) as Int).toCInt()

public actual fun isdigit(c: CInt): CInt =
    (teeosNapiAddon.libcTeeosIsdigit(c.toInt()) as Int).toCInt()

public actual fun islower(c: CInt): CInt =
    (teeosNapiAddon.libcTeeosIslower(c.toInt()) as Int).toCInt()

public actual fun isprint(c: CInt): CInt =
    (teeosNapiAddon.libcTeeosIsprint(c.toInt()) as Int).toCInt()

public actual fun isspace(c: CInt): CInt =
    (teeosNapiAddon.libcTeeosIsspace(c.toInt()) as Int).toCInt()

public actual fun iswctype(wc: WintT, ttype: WctypeT): CInt =
    (teeosNapiAddon.libcTeeosIswctype(wc.toInt(), ttype.toLong().toString()) as Int).toCInt()

public actual fun iswdigit(wc: WintT): CInt =
    (teeosNapiAddon.libcTeeosIswdigit(wc.toInt()) as Int).toCInt()

public actual fun iswlower(wc: WintT): CInt =
    (teeosNapiAddon.libcTeeosIswlower(wc.toInt()) as Int).toCInt()

public actual fun iswspace(wc: WintT): CInt =
    (teeosNapiAddon.libcTeeosIswspace(wc.toInt()) as Int).toCInt()

public actual fun iswupper(wc: WintT): CInt =
    (teeosNapiAddon.libcTeeosIswupper(wc.toInt()) as Int).toCInt()

public actual fun towupper(wc: WintT): WintT =
    (teeosNapiAddon.libcTeeosTowupper(wc.toInt()) as Int).toCUint()

public actual fun towlower(wc: WintT): WintT =
    (teeosNapiAddon.libcTeeosTowlower(wc.toInt()) as Int).toCUint()

public actual fun atan(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosAtan(x.toDouble()) as Double).toCDouble()

public actual fun ceil(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosCeil(x.toDouble()) as Double).toCDouble()

public actual fun ceilf(x: CFloat): CFloat =
    (teeosNapiAddon.libcTeeosCeilf(x.toDouble()) as Double).toFloat().toCFloat()

public actual fun exp(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosExp(x.toDouble()) as Double).toCDouble()

public actual fun fabs(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosFabs(x.toDouble()) as Double).toCDouble()

public actual fun floor(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosFloor(x.toDouble()) as Double).toCDouble()

public actual fun frexp(x: CDouble, e: MutPtr): CDouble =
    (teeosNapiAddon.libcTeeosFrexp(x.toDouble(), e.rawAddress.toString()) as Double).toCDouble()

public actual fun log(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosLog(x.toDouble()) as Double).toCDouble()

public actual fun log2(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosLog2(x.toDouble()) as Double).toCDouble()

public actual fun pow(x: CDouble, y: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosPow(x.toDouble(), y.toDouble()) as Double).toCDouble()

public actual fun roundf(x: CFloat): CFloat =
    (teeosNapiAddon.libcTeeosRoundf(x.toDouble()) as Double).toFloat().toCFloat()

public actual fun scalbn(x: CDouble, n: CInt): CDouble =
    (teeosNapiAddon.libcTeeosScalbn(x.toDouble(), n.toInt()) as Double).toCDouble()

public actual fun sqrt(x: CDouble): CDouble =
    (teeosNapiAddon.libcTeeosSqrt(x.toDouble()) as Double).toCDouble()

public actual fun abs(x: CInt): CInt =
    (teeosNapiAddon.libcTeeosAbs(x.toInt()) as Int).toCInt()

public actual fun atof(s: ConstPtr): CDouble =
    (teeosNapiAddon.libcTeeosAtof(s.rawAddress.toString()) as Double).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    (teeosNapiAddon.libcTeeosAtoi(s.rawAddress.toString()) as Int).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    (teeosNapiAddon.libcTeeosAtol(s.rawAddress.toString()) as String).toLong().toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    (teeosNapiAddon.libcTeeosAtoll(s.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun bsearch(key: ConstPtr, base: ConstPtr, nel: SizeT, width: SizeT, cmp: CFnPtr): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosBsearch(key.rawAddress.toString(), base.rawAddress.toString(), nel.toLong().toString(), width.toLong().toString(), cmp.rawAddress.toString()) as String).toLong())

public actual fun div(num: CInt, den: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        teeosNapiAddon.libcTeeosDiv(num.toInt(), den.toInt(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun ecvt(x: CDouble, n: CInt, dp: MutPtr, sign: MutPtr): MutPtr =
    MutPtr((teeosNapiAddon.libcTeeosEcvt(x.toDouble(), n.toInt(), dp.rawAddress.toString(), sign.rawAddress.toString()) as String).toLong())

public actual fun imaxabs(a: IntmaxT): IntmaxT =
    (teeosNapiAddon.libcTeeosImaxabs(a.toString()) as String).toLong()

public actual fun llabs(a: CLonglong): CLonglong =
    (teeosNapiAddon.libcTeeosLlabs(a.toLong().toString()) as String).toLong().toCLonglong()

public actual fun qsort(base: MutPtr, nel: SizeT, width: SizeT, cmp: CFnPtr) {
    teeosNapiAddon.libcTeeosQsort(base.rawAddress.toString(), nel.toLong().toString(), width.toLong().toString(), cmp.rawAddress.toString())
}

public actual fun strtoul(s: ConstPtr, p: MutPtr, base: CInt): CUlong =
    (teeosNapiAddon.libcTeeosStrtoul(s.rawAddress.toString(), p.rawAddress.toString(), base.toInt()) as String).toULong().toCUlong()

public actual fun strtol(s: ConstPtr, p: MutPtr, base: CInt): CLong =
    (teeosNapiAddon.libcTeeosStrtol(s.rawAddress.toString(), p.rawAddress.toString(), base.toInt()) as String).toLong().toCLong()

public actual fun wcstod(s: ConstPtr, p: MutPtr): CDouble =
    (teeosNapiAddon.libcTeeosWcstod(s.rawAddress.toString(), p.rawAddress.toString()) as Double).toCDouble()
