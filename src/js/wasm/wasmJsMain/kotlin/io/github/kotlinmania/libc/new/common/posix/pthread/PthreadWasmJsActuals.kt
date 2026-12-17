@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.apple.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewCommonPosixPthreadNapiAddon(): JsAny?

private val newCommonPosixPthreadNapiAddon: JsAny? = loadNewCommonPosixPthreadNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrGetinheritsched(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrGetinheritsched(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrGetschedparam(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrGetschedpolicy(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrSetinheritsched(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrSetinheritsched(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrSetschedparam(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadAttrSetschedpolicy(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadAttrSetstack(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadAttrSetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadBarrierDestroy(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadBarrierInit(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierInit(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadBarrierWait(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadBarrierattrDestroy(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadBarrierattrGetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadBarrierattrInit(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadBarrierattrSetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadBarrierattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadCancel(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadCancel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadCondattrGetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadCondattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadCondattrSetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadCondattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewCommonPosixPthreadPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcNewCommonPosixPthreadPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadGetcpuclockid(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadGetcpuclockid(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadKill(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadMutexConsistent(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexConsistent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexattrGetprotocol(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexattrGetprotocol(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexattrGetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexattrGetrobust(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexattrGetrobust(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexattrSetprotocol(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexattrSetprotocol(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadMutexattrSetrobust(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadMutexattrSetrobust(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadRwlockattrGetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadRwlockattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadRwlockattrSetpshared(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadRwlockattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadOnce(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadOnce(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadSetschedprio(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSetschedprio(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewCommonPosixPthreadPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadSpinDestroy(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewCommonPosixPthreadPthreadSpinInit(p0, p1)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadSpinLock(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadSpinTrylock(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewCommonPosixPthreadPthreadSpinUnlock(p0)")
private external fun wasmLibcNewCommonPosixPthreadPthreadSpinUnlock(addon: JsAny?, p0: String): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAtfork(newCommonPosixPthreadNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrGetguardsize(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrGetinheritsched(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), inheritsched.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrGetschedparam(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrGetschedpolicy(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), policy.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrGetstack(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrSetguardsize(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrSetinheritsched(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrSetschedparam(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrSetschedpolicy(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), policy.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasmLibcNewCommonPosixPthreadPthreadAttrSetstack(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierDestroy(newCommonPosixPthreadNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierInit(newCommonPosixPthreadNapiAddon, barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierWait(newCommonPosixPthreadNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierattrDestroy(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierattrGetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), shared.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierattrInit(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadBarrierattrSetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), shared.toInt()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcNewCommonPosixPthreadPthreadCancel(newCommonPosixPthreadNapiAddon, thread.toLong().toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadCondattrGetclock(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadCondattrGetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcNewCommonPosixPthreadPthreadCondattrSetclock(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadCondattrSetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadCreate(newCommonPosixPthreadNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadGetcpuclockid(newCommonPosixPthreadNapiAddon, thread.toLong().toString(), clkId.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadGetschedparam(newCommonPosixPthreadNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadKill(newCommonPosixPthreadNapiAddon, thread.toLong().toString(), sig.toInt()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexConsistent(newCommonPosixPthreadNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexTimedlock(newCommonPosixPthreadNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexattrGetprotocol(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), protocol.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexattrGetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexattrGetrobust(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), robustness.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexattrSetprotocol(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexattrSetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadMutexattrSetrobust(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), robustness.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadRwlockattrGetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadRwlockattrSetpshared(newCommonPosixPthreadNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadOnce(newCommonPosixPthreadNapiAddon, control.rawAddress.toString(), routine.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSetschedparam(newCommonPosixPthreadNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSetschedprio(newCommonPosixPthreadNapiAddon, native.toLong().toString(), priority.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSigmask(newCommonPosixPthreadNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSpinDestroy(newCommonPosixPthreadNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSpinInit(newCommonPosixPthreadNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSpinLock(newCommonPosixPthreadNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSpinTrylock(newCommonPosixPthreadNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcNewCommonPosixPthreadPthreadSpinUnlock(newCommonPosixPthreadNapiAddon, lock.rawAddress.toString()).toCInt()
