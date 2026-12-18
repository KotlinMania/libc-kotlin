@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.pthread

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

private val newQurtPthreadNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCreate(thread.rawAddress.toString(), attr.rawAddress.toString(), startRoutine.rawAddress.toString(), arg.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadJoin(thread: PthreadT, retval: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadJoin(thread.toInt(), retval.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadDetach(thread.toInt()) as Int).toCInt()

public actual fun pthreadExit(retval: MutPtr): Nothing {
    newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadExit(retval.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadSelf(): PthreadT =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadSelf() as Int).toCUint()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadEqual(t1.toInt(), t2.toInt()) as Int).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrSetstacksize(attr.rawAddress.toString(), stacksize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrGetstacksize(attr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, detachstate: CInt): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrSetdetachstate(attr.rawAddress.toString(), detachstate.toInt()) as Int).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrGetdetachstate(attr.rawAddress.toString(), detachstate.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexInit(mutex.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexDestroy(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexLock(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexTrylock(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexUnlock(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, kind: CInt): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexattrSettype(attr.rawAddress.toString(), kind.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, kind: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadMutexattrGettype(attr.rawAddress.toString(), kind.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondInit(cond.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondDestroy(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondWait(cond.rawAddress.toString(), mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondTimedwait(cond.rawAddress.toString(), mutex.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondSignal(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondBroadcast(cond.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, destructor: CFnPtr?): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadKeyCreate(key.rawAddress.toString(), (destructor?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadKeyDelete(key.toInt()) as Int).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr((newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadGetspecific(key.toInt()) as String).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadSetspecific(key.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadOnce(onceControl.rawAddress.toString(), initRoutine.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadGetnameNp(thread.toInt(), name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrSetaffinityNp(attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPthreadAttrGetaffinityNp(attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun posixMemalign(memptr: MutPtr, alignment: SizeT, size: SizeT): CInt =
    (newQurtPthreadNapiAddon.libcNewQurtPthreadPosixMemalign(memptr.rawAddress.toString(), alignment.toLong().toString(), size.toLong().toString()) as Int).toCInt()
