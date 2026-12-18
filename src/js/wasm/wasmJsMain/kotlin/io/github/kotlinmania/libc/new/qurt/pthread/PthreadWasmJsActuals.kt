@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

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

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtPthreadNapiAddon(): JsAny?

private val newQurtPthreadNapiAddon: JsAny? = loadNewQurtPthreadNapiAddon()

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtPthreadPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtPthreadPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadJoin(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadJoin(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadDetach(p0)")
private external fun wasmLibcNewQurtPthreadPthreadDetach(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadExit(p0)")
private external fun wasmLibcNewQurtPthreadPthreadExit(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcNewQurtPthreadPthreadSelf()")
private external fun wasmLibcNewQurtPthreadPthreadSelf(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadEqual(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadEqual(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadAttrInit(p0)")
private external fun wasmLibcNewQurtPthreadPthreadAttrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadAttrDestroy(p0)")
private external fun wasmLibcNewQurtPthreadPthreadAttrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadAttrSetstacksize(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadAttrSetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadAttrGetstacksize(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadAttrGetstacksize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadAttrSetdetachstate(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadAttrSetdetachstate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadAttrGetdetachstate(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadAttrGetdetachstate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadMutexInit(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadMutexInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadMutexDestroy(p0)")
private external fun wasmLibcNewQurtPthreadPthreadMutexDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadMutexLock(p0)")
private external fun wasmLibcNewQurtPthreadPthreadMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadMutexTrylock(p0)")
private external fun wasmLibcNewQurtPthreadPthreadMutexTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadMutexUnlock(p0)")
private external fun wasmLibcNewQurtPthreadPthreadMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadMutexattrInit(p0)")
private external fun wasmLibcNewQurtPthreadPthreadMutexattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadMutexattrDestroy(p0)")
private external fun wasmLibcNewQurtPthreadPthreadMutexattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadMutexattrSettype(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadMutexattrSettype(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadMutexattrGettype(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadMutexattrGettype(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadCondInit(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadCondInit(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadCondDestroy(p0)")
private external fun wasmLibcNewQurtPthreadPthreadCondDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadCondWait(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadCondWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadPthreadCondTimedwait(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadPthreadCondTimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadCondSignal(p0)")
private external fun wasmLibcNewQurtPthreadPthreadCondSignal(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadCondBroadcast(p0)")
private external fun wasmLibcNewQurtPthreadPthreadCondBroadcast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadCondattrInit(p0)")
private external fun wasmLibcNewQurtPthreadPthreadCondattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadCondattrDestroy(p0)")
private external fun wasmLibcNewQurtPthreadPthreadCondattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadKeyCreate(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadKeyCreate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadKeyDelete(p0)")
private external fun wasmLibcNewQurtPthreadPthreadKeyDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtPthreadPthreadGetspecific(p0)")
private external fun wasmLibcNewQurtPthreadPthreadGetspecific(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadSetspecific(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadSetspecific(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtPthreadPthreadOnce(p0, p1)")
private external fun wasmLibcNewQurtPthreadPthreadOnce(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadPthreadGetnameNp(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadPthreadAttrSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadPthreadAttrSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadPthreadAttrGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadPthreadAttrGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtPthreadPosixMemalign(p0, p1, p2)")
private external fun wasmLibcNewQurtPthreadPosixMemalign(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCreate(newQurtPthreadNapiAddon, thread.rawAddress.toString(), attr.rawAddress.toString(), startRoutine.rawAddress.toString(), arg.rawAddress.toString()).toCInt()

public actual fun pthreadJoin(thread: PthreadT, retval: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadJoin(newQurtPthreadNapiAddon, thread.toInt(), retval.rawAddress.toString()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    wasmLibcNewQurtPthreadPthreadDetach(newQurtPthreadNapiAddon, thread.toInt()).toCInt()

public actual fun pthreadExit(retval: MutPtr): Nothing {
    wasmLibcNewQurtPthreadPthreadExit(newQurtPthreadNapiAddon, retval.rawAddress.toString())
    kmAbort()
}

public actual fun pthreadSelf(): PthreadT =
    wasmLibcNewQurtPthreadPthreadSelf(newQurtPthreadNapiAddon).toCUint()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasmLibcNewQurtPthreadPthreadEqual(newQurtPthreadNapiAddon, t1.toInt(), t2.toInt()).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadAttrInit(newQurtPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrDestroy(attr: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadAttrDestroy(newQurtPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    wasmLibcNewQurtPthreadPthreadAttrSetstacksize(newQurtPthreadNapiAddon, attr.rawAddress.toString(), stacksize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadAttrGetstacksize(newQurtPthreadNapiAddon, attr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, detachstate: CInt): CInt =
    wasmLibcNewQurtPthreadPthreadAttrSetdetachstate(newQurtPthreadNapiAddon, attr.rawAddress.toString(), detachstate.toInt()).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadAttrGetdetachstate(newQurtPthreadNapiAddon, attr.rawAddress.toString(), detachstate.rawAddress.toString()).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexInit(newQurtPthreadNapiAddon, mutex.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexDestroy(newQurtPthreadNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexLock(newQurtPthreadNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexTrylock(newQurtPthreadNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexUnlock(newQurtPthreadNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexattrInit(newQurtPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexattrDestroy(newQurtPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSettype(attr: MutPtr, kind: CInt): CInt =
    wasmLibcNewQurtPthreadPthreadMutexattrSettype(newQurtPthreadNapiAddon, attr.rawAddress.toString(), kind.toInt()).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, kind: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadMutexattrGettype(newQurtPthreadNapiAddon, attr.rawAddress.toString(), kind.rawAddress.toString()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondInit(newQurtPthreadNapiAddon, cond.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondDestroy(newQurtPthreadNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondWait(newQurtPthreadNapiAddon, cond.rawAddress.toString(), mutex.rawAddress.toString()).toCInt()

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondTimedwait(newQurtPthreadNapiAddon, cond.rawAddress.toString(), mutex.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondSignal(newQurtPthreadNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondBroadcast(newQurtPthreadNapiAddon, cond.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondattrInit(newQurtPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadCondattrDestroy(newQurtPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcNewQurtPthreadPthreadCondattrSetclock(newQurtPthreadNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, destructor: CFnPtr?): CInt =
    wasmLibcNewQurtPthreadPthreadKeyCreate(newQurtPthreadNapiAddon, key.rawAddress.toString(), (destructor?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    wasmLibcNewQurtPthreadPthreadKeyDelete(newQurtPthreadNapiAddon, key.toInt()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(wasmLibcNewQurtPthreadPthreadGetspecific(newQurtPthreadNapiAddon, key.toInt()).toLong())

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    wasmLibcNewQurtPthreadPthreadSetspecific(newQurtPthreadNapiAddon, key.toInt(), value.rawAddress.toString()).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr): CInt =
    wasmLibcNewQurtPthreadPthreadOnce(newQurtPthreadNapiAddon, onceControl.rawAddress.toString(), initRoutine.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcNewQurtPthreadPthreadGetnameNp(newQurtPthreadNapiAddon, thread.toInt(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcNewQurtPthreadPthreadAttrSetaffinityNp(newQurtPthreadNapiAddon, attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcNewQurtPthreadPthreadAttrGetaffinityNp(newQurtPthreadNapiAddon, attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun posixMemalign(memptr: MutPtr, alignment: SizeT, size: SizeT): CInt =
    wasmLibcNewQurtPthreadPosixMemalign(newQurtPthreadNapiAddon, memptr.rawAddress.toString(), alignment.toLong().toString(), size.toLong().toString()).toCInt()
