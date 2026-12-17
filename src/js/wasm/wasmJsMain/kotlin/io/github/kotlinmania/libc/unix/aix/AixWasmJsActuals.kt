@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.aix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixAixNapiAddon(): JsAny?

private val unixAixNapiAddon: JsAny? = loadUnixAixNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixAixThrKill(p0, p1)")
private external fun wasmLibcUnixAixThrKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixAixThrSelf()")
private external fun wasmLibcUnixAixThrSelf(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetdetachstate(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetdetachstate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetinheritsched(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetinheritsched(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetschedparam(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetstackaddr(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetstackaddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrGetscope(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrGetscope(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrSetinheritsched(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrSetinheritsched(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrSetschedparam(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrSetscope(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrSetscope(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadAttrSetstack(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadAttrSetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadAttrSetstackaddr(p0, p1)")
private external fun wasmLibcUnixAixPthreadAttrSetstackaddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadBarrierattrDestroy(p0)")
private external fun wasmLibcUnixAixPthreadBarrierattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadBarrierattrGetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadBarrierattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadBarrierattrInit(p0)")
private external fun wasmLibcUnixAixPthreadBarrierattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadBarrierattrSetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadBarrierattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadBarrierDestroy(p0)")
private external fun wasmLibcUnixAixPthreadBarrierDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadBarrierInit(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadBarrierInit(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadBarrierWait(p0)")
private external fun wasmLibcUnixAixPthreadBarrierWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadCancel(p0)")
private external fun wasmLibcUnixAixPthreadCancel(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadCleanupPop(p0)")
private external fun wasmLibcUnixAixPthreadCleanupPop(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadCleanupPush(p0, p1)")
private external fun wasmLibcUnixAixPthreadCleanupPush(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixAixPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadCondattrGetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadCondattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixAixPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadCondattrSetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadCondattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixAixPthreadGetconcurrency()")
private external fun wasmLibcUnixAixPthreadGetconcurrency(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixAixPthreadGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadGetschedparam(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadKill(p0, p1)")
private external fun wasmLibcUnixAixPthreadKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrGetprioceiling(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrGetprioceiling(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrGetprotocol(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrGetprotocol(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrGetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrGetrobust(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrGetrobust(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrGettype(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrGettype(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrSetprioceiling(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrSetprioceiling(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrSetprotocol(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrSetprotocol(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexattrSetrobust(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexattrSetrobust(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadMutexConsistent(p0)")
private external fun wasmLibcUnixAixPthreadMutexConsistent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexGetprioceiling(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexGetprioceiling(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadMutexSetprioceiling(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadMutexSetprioceiling(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixAixPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadOnce(p0, p1)")
private external fun wasmLibcUnixAixPthreadOnce(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadRwlockattrGetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadRwlockattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadRwlockattrSetpshared(p0, p1)")
private external fun wasmLibcUnixAixPthreadRwlockattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadRwlockTimedrdlock(p0, p1)")
private external fun wasmLibcUnixAixPthreadRwlockTimedrdlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadRwlockTimedwrlock(p0, p1)")
private external fun wasmLibcUnixAixPthreadRwlockTimedwrlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadSetcancelstate(p0, p1)")
private external fun wasmLibcUnixAixPthreadSetcancelstate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadSetcanceltype(p0, p1)")
private external fun wasmLibcUnixAixPthreadSetcanceltype(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadSetconcurrency(p0)")
private external fun wasmLibcUnixAixPthreadSetconcurrency(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadSetschedparam(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadSetschedprio(p0, p1)")
private external fun wasmLibcUnixAixPthreadSetschedprio(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixAixPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixAixPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixAixPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadSpinLock(p0)")
private external fun wasmLibcUnixAixPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixAixPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixAixPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixAixPthreadTestcancel()")
private external fun wasmLibcUnixAixPthreadTestcancel(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixIconv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixIconv(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixAixIconvClose(p0)")
private external fun wasmLibcUnixAixIconvClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixIconvOpen(p0, p1)")
private external fun wasmLibcUnixAixIconvOpen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixAixAcct(p0)")
private external fun wasmLibcUnixAixAcct(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixAioCancel(p0, p1)")
private external fun wasmLibcUnixAixAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixAioError(p0)")
private external fun wasmLibcUnixAixAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixAioFsync(p0, p1)")
private external fun wasmLibcUnixAixAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixAioRead(p0)")
private external fun wasmLibcUnixAixAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixAioReturn(p0)")
private external fun wasmLibcUnixAixAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixAixAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixAioWrite(p0)")
private external fun wasmLibcUnixAixAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixBasename(p0)")
private external fun wasmLibcUnixAixBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixBind(p0, p1, p2)")
private external fun wasmLibcUnixAixBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixBrk(p0)")
private external fun wasmLibcUnixAixBrk(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixAixClearenv()")
private external fun wasmLibcUnixAixClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixAixClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixClockGetres(p0, p1)")
private external fun wasmLibcUnixAixClockGetres(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixClockGettime(p0, p1)")
private external fun wasmLibcUnixAixClockGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixClockNanosleep(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixClockSettime(p0, p1)")
private external fun wasmLibcUnixAixClockSettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixCreat64(p0, p1)")
private external fun wasmLibcUnixAixCreat64(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixCtermid(p0)")
private external fun wasmLibcUnixAixCtermid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAixDirfd(p0)")
private external fun wasmLibcUnixAixDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixDirname(p0)")
private external fun wasmLibcUnixAixDirname(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixAixDrand48()")
private external fun wasmLibcUnixAixDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcUnixAixDuplocale(p0)")
private external fun wasmLibcUnixAixDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixAixEndgrent()")
private external fun wasmLibcUnixAixEndgrent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixAixEndmntent(p0)")
private external fun wasmLibcUnixAixEndmntent(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixAixEndpwent()")
private external fun wasmLibcUnixAixEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixAixEndutent()")
private external fun wasmLibcUnixAixEndutent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixAixEndutxent()")
private external fun wasmLibcUnixAixEndutxent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixAixErand48(p0)")
private external fun wasmLibcUnixAixErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFattach(p0, p1)")
private external fun wasmLibcUnixAixFattach(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixFdatasync(p0)")
private external fun wasmLibcUnixAixFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixFexecve(p0, p1, p2)")
private external fun wasmLibcUnixAixFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixFfs(p0)")
private external fun wasmLibcUnixAixFfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixFfsl(p0)")
private external fun wasmLibcUnixAixFfsl(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixFfsll(p0)")
private external fun wasmLibcUnixAixFfsll(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixFgetgrent(p0)")
private external fun wasmLibcUnixAixFgetgrent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixFgetpos64(p0, p1)")
private external fun wasmLibcUnixAixFgetpos64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixFgetpwent(p0)")
private external fun wasmLibcUnixAixFgetpwent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixFopen64(p0, p1)")
private external fun wasmLibcUnixAixFopen64(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixAixFreelocale(p0)")
private external fun wasmLibcUnixAixFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixFreopen64(p0, p1, p2)")
private external fun wasmLibcUnixAixFreopen64(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixFseeko64(p0, p1, p2)")
private external fun wasmLibcUnixAixFseeko64(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFsetpos64(p0, p1)")
private external fun wasmLibcUnixAixFsetpos64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFstat64(p0, p1)")
private external fun wasmLibcUnixAixFstat64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFstatfs(p0, p1)")
private external fun wasmLibcUnixAixFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFstatfs64(p0, p1)")
private external fun wasmLibcUnixAixFstatfs64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFstatvfs64(p0, p1)")
private external fun wasmLibcUnixAixFstatvfs64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixFtello64(p0)")
private external fun wasmLibcUnixAixFtello64(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixFtok(p0, p1)")
private external fun wasmLibcUnixAixFtok(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFtruncate64(p0, p1)")
private external fun wasmLibcUnixAixFtruncate64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixFutimens(p0, p1)")
private external fun wasmLibcUnixAixFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixGetcontext(p0)")
private external fun wasmLibcUnixAixGetcontext(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixGetdomainname(p0, p1)")
private external fun wasmLibcUnixAixGetdomainname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixAixGetdtablesize()")
private external fun wasmLibcUnixAixGetdtablesize(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixAixGetgrent()")
private external fun wasmLibcUnixAixGetgrent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixAixGetgrgid(p0)")
private external fun wasmLibcUnixAixGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixGetgrnam(p0)")
private external fun wasmLibcUnixAixGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixGetgrset(p0)")
private external fun wasmLibcUnixAixGetgrset(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixAixGethostid()")
private external fun wasmLibcUnixAixGethostid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixAixGetmntent(p0)")
private external fun wasmLibcUnixAixGetmntent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixAixGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixAixGetnameinfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String, p6: Int): Int

@JsFun("(addon) => addon.libcUnixAixGetpagesize()")
private external fun wasmLibcUnixAixGetpagesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixGetpeereid(p0, p1, p2)")
private external fun wasmLibcUnixAixGetpeereid(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixGetpriority(p0, p1)")
private external fun wasmLibcUnixAixGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixAixGetpwent()")
private external fun wasmLibcUnixAixGetpwent(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixGetrlimit(p0, p1)")
private external fun wasmLibcUnixAixGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixGetrlimit64(p0, p1)")
private external fun wasmLibcUnixAixGetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixGettimeofday(p0, p1)")
private external fun wasmLibcUnixAixGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixGetitimer(p0, p1)")
private external fun wasmLibcUnixAixGetitimer(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixAixGetutent()")
private external fun wasmLibcUnixAixGetutent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixAixGetutid(p0)")
private external fun wasmLibcUnixAixGetutid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAixGetutline(p0)")
private external fun wasmLibcUnixAixGetutline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixAixGetutxent()")
private external fun wasmLibcUnixAixGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixAixGetutxid(p0)")
private external fun wasmLibcUnixAixGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAixGetutxline(p0)")
private external fun wasmLibcUnixAixGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixGlobfree(p0)")
private external fun wasmLibcUnixAixGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixAixHasmntopt(p0, p1)")
private external fun wasmLibcUnixAixHasmntopt(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixAixHcreate(p0)")
private external fun wasmLibcUnixAixHcreate(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixAixHdestroy()")
private external fun wasmLibcUnixAixHdestroy(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixAixHsearch(p0, p1)")
private external fun wasmLibcUnixAixHsearch(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixAixIfFreenameindex(p0)")
private external fun wasmLibcUnixAixIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixAixIfNameindex()")
private external fun wasmLibcUnixAixIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixInitgroups(p0, p1)")
private external fun wasmLibcUnixAixInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixAixIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixAixIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixJrand48(p0)")
private external fun wasmLibcUnixAixJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAixLcong48(p0)")
private external fun wasmLibcUnixAixLcong48(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixLfind(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixLfind(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixAixLoadquery(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixAixLoadquery(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixLparGetInfo(p0, p1, p2)")
private external fun wasmLibcUnixAixLparGetInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixLparSetResources(p0, p1)")
private external fun wasmLibcUnixAixLparSetResources(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixAixLrand48()")
private external fun wasmLibcUnixAixLrand48(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixLsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixLsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixLseek64(p0, p1, p2)")
private external fun wasmLibcUnixAixLseek64(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixLstat64(p0, p1)")
private external fun wasmLibcUnixAixLstat64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixAixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixAixMakecontext(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixAixMakecontext(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String)

@JsFun("(addon, p0) => addon.libcUnixAixMallinfo(p0)")
private external fun wasmLibcUnixAixMallinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixAixMallopt(p0, p1)")
private external fun wasmLibcUnixAixMallopt(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixMemsetS(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixMemsetS(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMincore(p0, p1, p2)")
private external fun wasmLibcUnixAixMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixAixMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMount(p0, p1, p2)")
private external fun wasmLibcUnixAixMount(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMprotect(p0, p1, p2)")
private external fun wasmLibcUnixAixMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixMqClose(p0)")
private external fun wasmLibcUnixAixMqClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixMqGetattr(p0, p1)")
private external fun wasmLibcUnixAixMqGetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixMqNotify(p0, p1)")
private external fun wasmLibcUnixAixMqNotify(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixAixMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixAixMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixMqReceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixMqSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixAixMqSetattr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixMqTimedreceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixMqTimedsend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixMqUnlink(p0)")
private external fun wasmLibcUnixAixMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixAixMrand48()")
private external fun wasmLibcUnixAixMrand48(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMsgctl(p0, p1, p2)")
private external fun wasmLibcUnixAixMsgctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixMsgget(p0, p1)")
private external fun wasmLibcUnixAixMsgget(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixMsgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixMsgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixMsgsnd(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixMsgsnd(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixMsync(p0, p1, p2)")
private external fun wasmLibcUnixAixMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixAixNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixAixNlLanginfo(p0)")
private external fun wasmLibcUnixAixNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixNlLanginfoL(p0, p1)")
private external fun wasmLibcUnixAixNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixAixNrand48(p0)")
private external fun wasmLibcUnixAixNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixAixOpen64(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixAixOpen64(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPollsetCreate(p0)")
private external fun wasmLibcUnixAixPollsetCreate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPollsetCtl(p0, p1, p2)")
private external fun wasmLibcUnixAixPollsetCtl(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPollsetDestroy(p0)")
private external fun wasmLibcUnixAixPollsetDestroy(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPollsetPoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPollsetPoll(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPollsetQuery(p0, p1)")
private external fun wasmLibcUnixAixPollsetQuery(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPopen(p0, p1)")
private external fun wasmLibcUnixAixPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPosixFadvise64(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPosixFadvise64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixAixPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPosixFallocate64(p0, p1, p2)")
private external fun wasmLibcUnixAixPosixFallocate64(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixAixPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixAixPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixAixPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixAixPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixAixPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixAixPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixAixPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixAixPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixAixPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixAixPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixAixPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPread64(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPread64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixPtrace64(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixPtrace64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixPututline(p0)")
private external fun wasmLibcUnixAixPututline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAixPututxline(p0)")
private external fun wasmLibcUnixAixPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPwrite64(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPwrite64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixQuotactl(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixQuotactl(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon) => addon.libcUnixAixRand()")
private external fun wasmLibcUnixAixRand(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixReadv(p0, p1, p2)")
private external fun wasmLibcUnixAixReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixAixRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixAixRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixAixRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixRegcomp(p0, p1, p2)")
private external fun wasmLibcUnixAixRegcomp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixRegfree(p0)")
private external fun wasmLibcUnixAixRegfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixAixSbrk(p0)")
private external fun wasmLibcUnixAixSbrk(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixSchedGetparam(p0, p1)")
private external fun wasmLibcUnixAixSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSchedGetscheduler(p0)")
private external fun wasmLibcUnixAixSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixAixSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixAixSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixAixSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSchedSetparam(p0, p1)")
private external fun wasmLibcUnixAixSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixAixSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixAixSctpOptInfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixAixSctpOptInfo(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSctpPeeloff(p0, p1)")
private external fun wasmLibcUnixAixSctpPeeloff(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSeed48(p0)")
private external fun wasmLibcUnixAixSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixSeekdir(p0, p1)")
private external fun wasmLibcUnixAixSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixAixSemClose(p0)")
private external fun wasmLibcUnixAixSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSemDestroy(p0)")
private external fun wasmLibcUnixAixSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSemGetvalue(p0, p1)")
private external fun wasmLibcUnixAixSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSemInit(p0, p1, p2)")
private external fun wasmLibcUnixAixSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixAixSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixAixSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixSemTimedwait(p0, p1)")
private external fun wasmLibcUnixAixSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSemUnlink(p0)")
private external fun wasmLibcUnixAixSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixAixSemctl(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixAixSemctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSemget(p0, p1, p2)")
private external fun wasmLibcUnixAixSemget(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSemop(p0, p1, p2)")
private external fun wasmLibcUnixAixSemop(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSendFile(p0, p1, p2)")
private external fun wasmLibcUnixAixSendFile(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixAixSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixAixSetcontext(p0)")
private external fun wasmLibcUnixAixSetcontext(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSetdomainname(p0, p1)")
private external fun wasmLibcUnixAixSetdomainname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSetgroups(p0, p1)")
private external fun wasmLibcUnixAixSetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixAixSetgrent()")
private external fun wasmLibcUnixAixSetgrent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixAixSethostid(p0)")
private external fun wasmLibcUnixAixSethostid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSethostname(p0, p1)")
private external fun wasmLibcUnixAixSethostname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSetmntent(p0, p1)")
private external fun wasmLibcUnixAixSetmntent(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixAixSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon) => addon.libcUnixAixSetpwent()")
private external fun wasmLibcUnixAixSetpwent(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixAixSetrlimit(p0, p1)")
private external fun wasmLibcUnixAixSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSetrlimit64(p0, p1)")
private external fun wasmLibcUnixAixSetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSettimeofday(p0, p1)")
private external fun wasmLibcUnixAixSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixAixSetitimer(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixAixSetutent()")
private external fun wasmLibcUnixAixSetutent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixAixSetutxent()")
private external fun wasmLibcUnixAixSetutxent(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixAixSigaltstack(p0, p1)")
private external fun wasmLibcUnixAixSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSigsuspend(p0)")
private external fun wasmLibcUnixAixSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixAixSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSigwait(p0, p1)")
private external fun wasmLibcUnixAixSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixAixSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixShmat(p0, p1, p2)")
private external fun wasmLibcUnixAixShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixAixShmdt(p0)")
private external fun wasmLibcUnixAixShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixShmctl(p0, p1, p2)")
private external fun wasmLibcUnixAixShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixShmget(p0, p1, p2)")
private external fun wasmLibcUnixAixShmget(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixAixShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixShmUnlink(p0)")
private external fun wasmLibcUnixAixShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixSplice(p0, p1, p2)")
private external fun wasmLibcUnixAixSplice(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixAixSrand(p0)")
private external fun wasmLibcUnixAixSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcUnixAixSrand48(p0)")
private external fun wasmLibcUnixAixSrand48(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixAixStat64(p0, p1)")
private external fun wasmLibcUnixAixStat64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixStat64at(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixStat64at(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixStatfs(p0, p1)")
private external fun wasmLibcUnixAixStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixStatfs64(p0, p1)")
private external fun wasmLibcUnixAixStatfs64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixStatvfs64(p0, p1)")
private external fun wasmLibcUnixAixStatvfs64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixStatx(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixStatx(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixStrcasecmpL(p0, p1, p2)")
private external fun wasmLibcUnixAixStrcasecmpL(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixAixStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixStrncasecmpL(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixStrncasecmpL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixStrptime(p0, p1, p2)")
private external fun wasmLibcUnixAixStrptime(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixStrsep(p0, p1)")
private external fun wasmLibcUnixAixStrsep(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixAixSwapcontext(p0, p1)")
private external fun wasmLibcUnixAixSwapcontext(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSwapoff(p0)")
private external fun wasmLibcUnixAixSwapoff(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixSwapon(p0)")
private external fun wasmLibcUnixAixSwapon(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixAixSync()")
private external fun wasmLibcUnixAixSync(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixAixTelldir(p0)")
private external fun wasmLibcUnixAixTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixAixTimerCreate(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixTimerDelete(p0)")
private external fun wasmLibcUnixAixTimerDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixTimerGetoverrun(p0)")
private external fun wasmLibcUnixAixTimerGetoverrun(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixTimerGettime(p0, p1)")
private external fun wasmLibcUnixAixTimerGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixTimerSettime(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixTruncate64(p0, p1)")
private external fun wasmLibcUnixAixTruncate64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixAixUname(p0)")
private external fun wasmLibcUnixAixUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixAixUpdwtmp(p0, p1)")
private external fun wasmLibcUnixAixUpdwtmp(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixAixUselocale(p0)")
private external fun wasmLibcUnixAixUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixAixUtmpname(p0)")
private external fun wasmLibcUnixAixUtmpname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixWait4(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixAixWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixAixWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixAixWritev(p0, p1, p2)")
private external fun wasmLibcUnixAixWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon) => addon.libcUnixAixErrno()")
private external fun wasmLibcUnixAixErrno(addon: JsAny?): String

public actual fun thrKill(id: ThreadT, sig: CInt): CInt =
    wasmLibcUnixAixThrKill(unixAixNapiAddon, id.toLong().toString(), sig.toInt()).toCInt()

public actual fun thrSelf(): ThreadT =
    wasmLibcUnixAixThrSelf(unixAixNapiAddon).toLong().toCUint()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixAixPthreadAtfork(unixAixNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetdetachstate(unixAixNapiAddon, attr.rawAddress.toString(), detachstate.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetguardsize(unixAixNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetinheritsched(unixAixNapiAddon, attr.rawAddress.toString(), inheritsched.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetschedparam(unixAixNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetstackaddr(unixAixNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetschedpolicy(unixAixNapiAddon, attr.rawAddress.toString(), policy.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetscope(unixAixNapiAddon, attr.rawAddress.toString(), contentionscope.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrGetstack(unixAixNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixAixPthreadAttrSetguardsize(unixAixNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    wasmLibcUnixAixPthreadAttrSetinheritsched(unixAixNapiAddon, attr.rawAddress.toString(), inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixAixPthreadAttrSetschedparam(unixAixNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasmLibcUnixAixPthreadAttrSetschedpolicy(unixAixNapiAddon, attr.rawAddress.toString(), policy.toInt()).toCInt()

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    wasmLibcUnixAixPthreadAttrSetscope(unixAixNapiAddon, attr.rawAddress.toString(), contentionscope.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasmLibcUnixAixPthreadAttrSetstack(unixAixNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    wasmLibcUnixAixPthreadAttrSetstackaddr(unixAixNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixAixPthreadBarrierattrDestroy(unixAixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixAixPthreadBarrierattrGetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasmLibcUnixAixPthreadBarrierattrInit(unixAixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixAixPthreadBarrierattrSetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasmLibcUnixAixPthreadBarrierDestroy(unixAixNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasmLibcUnixAixPthreadBarrierInit(unixAixNapiAddon, barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasmLibcUnixAixPthreadBarrierWait(unixAixNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcUnixAixPthreadCancel(unixAixNapiAddon, thread.toInt()).toCInt()

public actual fun pthreadCleanupPop(execute: CInt) {
    wasmLibcUnixAixPthreadCleanupPop(unixAixNapiAddon, execute.toInt())
}

public actual fun pthreadCleanupPush(routine: CFnPtr?, arg: MutPtr) {
    wasmLibcUnixAixPthreadCleanupPush(unixAixNapiAddon, (routine?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixAixPthreadCondattrGetclock(unixAixNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixAixPthreadCondattrGetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixAixPthreadCondattrSetclock(unixAixNapiAddon, attr.rawAddress.toString(), clockId.toLong().toString()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixAixPthreadCondattrSetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    wasmLibcUnixAixPthreadCreate(unixAixNapiAddon, thread.rawAddress.toString(), attr.rawAddress.toString(), startRoutine.rawAddress.toString(), arg.rawAddress.toString()).toCInt()

public actual fun pthreadGetconcurrency(): CInt =
    wasmLibcUnixAixPthreadGetconcurrency(unixAixNapiAddon).toCInt()

public actual fun pthreadGetcpuclockid(threadId: PthreadT, clockId: MutPtr): CInt =
    wasmLibcUnixAixPthreadGetcpuclockid(unixAixNapiAddon, threadId.toInt(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(thread: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixAixPthreadGetschedparam(unixAixNapiAddon, thread.toInt(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixAixPthreadKill(unixAixNapiAddon, thread.toInt(), sig.toInt()).toCInt()

public actual fun pthreadMutexattrGetprioceiling(attr: ConstPtr, prioceiling: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexattrGetprioceiling(unixAixNapiAddon, attr.rawAddress.toString(), prioceiling.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexattrGetprotocol(unixAixNapiAddon, attr.rawAddress.toString(), protocol.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexattrGetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robust: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexattrGetrobust(unixAixNapiAddon, attr.rawAddress.toString(), robust.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, type: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexattrGettype(unixAixNapiAddon, attr.rawAddress.toString(), type.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetprioceiling(attr: MutPtr, prioceiling: CInt): CInt =
    wasmLibcUnixAixPthreadMutexattrSetprioceiling(unixAixNapiAddon, attr.rawAddress.toString(), prioceiling.toInt()).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    wasmLibcUnixAixPthreadMutexattrSetprotocol(unixAixNapiAddon, attr.rawAddress.toString(), protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixAixPthreadMutexattrSetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    wasmLibcUnixAixPthreadMutexattrSetrobust(unixAixNapiAddon, attr.rawAddress.toString(), robust.toInt()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexConsistent(unixAixNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexGetprioceiling(mutex: ConstPtr, prioceiling: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexGetprioceiling(unixAixNapiAddon, mutex.rawAddress.toString(), prioceiling.rawAddress.toString()).toCInt()

public actual fun pthreadMutexSetprioceiling(mutex: MutPtr, prioceiling: CInt, oldCeiling: MutPtr): CInt =
    wasmLibcUnixAixPthreadMutexSetprioceiling(unixAixNapiAddon, mutex.rawAddress.toString(), prioceiling.toInt(), oldCeiling.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(mutex: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixAixPthreadMutexTimedlock(unixAixNapiAddon, mutex.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr?): CInt =
    wasmLibcUnixAixPthreadOnce(unixAixNapiAddon, onceControl.rawAddress.toString(), (initRoutine?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixAixPthreadRwlockattrGetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixAixPthreadRwlockattrSetpshared(unixAixNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadRwlockTimedrdlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixAixPthreadRwlockTimedrdlock(unixAixNapiAddon, rwlock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockTimedwrlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixAixPthreadRwlockTimedwrlock(unixAixNapiAddon, rwlock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadSetcancelstate(state: CInt, oldstate: MutPtr): CInt =
    wasmLibcUnixAixPthreadSetcancelstate(unixAixNapiAddon, state.toInt(), oldstate.rawAddress.toString()).toCInt()

public actual fun pthreadSetcanceltype(type: CInt, oldtype: MutPtr): CInt =
    wasmLibcUnixAixPthreadSetcanceltype(unixAixNapiAddon, type.toInt(), oldtype.rawAddress.toString()).toCInt()

public actual fun pthreadSetconcurrency(newLevel: CInt): CInt =
    wasmLibcUnixAixPthreadSetconcurrency(unixAixNapiAddon, newLevel.toInt()).toCInt()

public actual fun pthreadSetschedparam(thread: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixAixPthreadSetschedparam(unixAixNapiAddon, thread.toInt(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedprio(thread: PthreadT, prio: CInt): CInt =
    wasmLibcUnixAixPthreadSetschedprio(unixAixNapiAddon, thread.toInt(), prio.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    wasmLibcUnixAixPthreadSigmask(unixAixNapiAddon, how.toInt(), set.rawAddress.toString(), oset.rawAddress.toString()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixAixPthreadSpinDestroy(unixAixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixAixPthreadSpinInit(unixAixNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixAixPthreadSpinLock(unixAixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixAixPthreadSpinTrylock(unixAixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixAixPthreadSpinUnlock(unixAixNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadTestcancel() {
    wasmLibcUnixAixPthreadTestcancel(unixAixNapiAddon)
}

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasmLibcUnixAixIconv(unixAixNapiAddon, cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    wasmLibcUnixAixIconvClose(unixAixNapiAddon, cd.rawAddress.toString()).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasmLibcUnixAixIconvOpen(unixAixNapiAddon, tocode.rawAddress.toString(), fromcode.rawAddress.toString()).toLong())

public actual fun acct(filename: MutPtr): CInt =
    wasmLibcUnixAixAcct(unixAixNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun aioCancel(fildes: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixAixAioCancel(unixAixNapiAddon, fildes.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixAixAioError(unixAixNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixAixAioFsync(unixAixNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixAixAioRead(unixAixNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixAixAioReturn(unixAixNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixAixAioSuspend(unixAixNapiAddon, list.rawAddress.toString(), nent.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixAixAioWrite(unixAixNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixBasename(unixAixNapiAddon, path.rawAddress.toString()).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixAixBind(unixAixNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    wasmLibcUnixAixBrk(unixAixNapiAddon, addr.rawAddress.toString()).toCInt()

public actual fun clearenv(): CInt =
    wasmLibcUnixAixClearenv(unixAixNapiAddon).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixAixClockGetcpuclockid(unixAixNapiAddon, pid, clkId.rawAddress.toString()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixAixClockGetres(unixAixNapiAddon, clkId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixAixClockGettime(unixAixNapiAddon, clkId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixAixClockNanosleep(unixAixNapiAddon, clkId.toLong().toString(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixAixClockSettime(unixAixNapiAddon, clockId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixAixCreat64(unixAixNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixCtermid(unixAixNapiAddon, s.rawAddress.toString()).toLong())

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixAixDirfd(unixAixNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixDirname(unixAixNapiAddon, path.rawAddress.toString()).toLong())

public actual fun drand48(): CDouble =
    wasmLibcUnixAixDrand48(unixAixNapiAddon).toCDouble()

public actual fun duplocale(arg1: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixAixDuplocale(unixAixNapiAddon, arg1.rawAddress.toString()).toLong())

public actual fun endgrent() {
    wasmLibcUnixAixEndgrent(unixAixNapiAddon)
}

public actual fun endmntent(streamp: MutPtr): CInt =
    wasmLibcUnixAixEndmntent(unixAixNapiAddon, streamp.rawAddress.toString()).toCInt()

public actual fun endpwent() {
    wasmLibcUnixAixEndpwent(unixAixNapiAddon)
}

public actual fun endutent() {
    wasmLibcUnixAixEndutent(unixAixNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixAixEndutxent(unixAixNapiAddon)
}

public actual fun erand48(xseed: MutPtr): CDouble =
    wasmLibcUnixAixErand48(unixAixNapiAddon, xseed.rawAddress.toString()).toCDouble()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixAixFaccessat(unixAixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    wasmLibcUnixAixFattach(unixAixNapiAddon, fildes.toInt(), path.rawAddress.toString()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixAixFdatasync(unixAixNapiAddon, fd.toInt()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixAixFexecve(unixAixNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun ffs(value: CInt): CInt =
    wasmLibcUnixAixFfs(unixAixNapiAddon, value.toInt()).toCInt()

public actual fun ffsl(value: CLong): CInt =
    wasmLibcUnixAixFfsl(unixAixNapiAddon, value.toLong().toString()).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    wasmLibcUnixAixFfsll(unixAixNapiAddon, value.toLong().toString()).toCInt()

public actual fun fgetgrent(file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixFgetgrent(unixAixNapiAddon, file.rawAddress.toString()).toLong())

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcUnixAixFgetpos64(unixAixNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fgetpwent(file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixFgetpwent(unixAixNapiAddon, file.rawAddress.toString()).toLong())

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixFopen64(unixAixNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixAixFreelocale(unixAixNapiAddon, loc.rawAddress.toString())
}

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixFreopen64(unixAixNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    wasmLibcUnixAixFseeko64(unixAixNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcUnixAixFsetpos64(unixAixNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcUnixAixFstat64(unixAixNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixAixFstatfs(unixAixNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixAixFstatfs64(unixAixNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixAixFstatvfs64(unixAixNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    wasmLibcUnixAixFtello64(unixAixNapiAddon, stream.rawAddress.toString()).toLong().toCLonglong()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    wasmLibcUnixAixFtok(unixAixNapiAddon, path.rawAddress.toString(), id.toInt()).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    wasmLibcUnixAixFtruncate64(unixAixNapiAddon, fd.toInt(), length.toLong().toString()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixAixFutimens(unixAixNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun getcontext(ucp: MutPtr): CInt =
    wasmLibcUnixAixGetcontext(unixAixNapiAddon, ucp.rawAddress.toString()).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    wasmLibcUnixAixGetdomainname(unixAixNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixAixGetdtablesize(unixAixNapiAddon).toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixAixGetgrent(unixAixNapiAddon).toLong())

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixAixGetgrgid(unixAixNapiAddon, gid.toInt()).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixAixGetgrgidR(unixAixNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetgrnam(unixAixNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixAixGetgrnamR(unixAixNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrset(user: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetgrset(unixAixNapiAddon, user.rawAddress.toString()).toLong())

public actual fun gethostid(): CLong =
    wasmLibcUnixAixGethostid(unixAixNapiAddon).toLong().toCLong()

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetmntent(unixAixNapiAddon, stream.rawAddress.toString()).toLong())

public actual fun getnameinfo(sa: ConstPtr, salen: SizeT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasmLibcUnixAixGetnameinfo(unixAixNapiAddon, sa.rawAddress.toString(), salen.toLong().toString(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()).toCInt()

public actual fun getpagesize(): CInt =
    wasmLibcUnixAixGetpagesize(unixAixNapiAddon).toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasmLibcUnixAixGetpeereid(unixAixNapiAddon, socket.toInt(), euid.rawAddress.toString(), egid.rawAddress.toString()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixAixGetpriority(unixAixNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixAixGetpwent(unixAixNapiAddon).toLong())

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixAixGetpwnamR(unixAixNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixAixGetpwuidR(unixAixNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixAixGetrlimit(unixAixNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixAixGetrlimit64(unixAixNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixAixGettimeofday(unixAixNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixAixGetitimer(unixAixNapiAddon, which.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun getutent(): MutPtr =
    MutPtr(wasmLibcUnixAixGetutent(unixAixNapiAddon).toLong())

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetutid(unixAixNapiAddon, u.rawAddress.toString()).toLong())

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetutline(unixAixNapiAddon, u.rawAddress.toString()).toLong())

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixAixGetutxent(unixAixNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetutxid(unixAixNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixGetutxline(unixAixNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixAixGlob(unixAixNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixAixGlobfree(unixAixNapiAddon, pglob.rawAddress.toString())
}

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixHasmntopt(unixAixNapiAddon, mnt.rawAddress.toString(), opt.rawAddress.toString()).toLong())

public actual fun hcreate(nelt: SizeT): CInt =
    wasmLibcUnixAixHcreate(unixAixNapiAddon, nelt.toLong().toString()).toCInt()

public actual fun hdestroy() {
    wasmLibcUnixAixHdestroy(unixAixNapiAddon)
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(wasmLibcUnixAixHsearch(unixAixNapiAddon, entryAddr.toString(), action.toInt()).toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixAixIfFreenameindex(unixAixNapiAddon, ptr.rawAddress.toString())
}

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixAixIfNameindex(unixAixNapiAddon).toLong())

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasmLibcUnixAixInitgroups(unixAixNapiAddon, name.rawAddress.toString(), basegid.toInt()).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixAixIoctl(unixAixNapiAddon, fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun jrand48(xseed: MutPtr): CLong =
    wasmLibcUnixAixJrand48(unixAixNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun lcong48(p: MutPtr) {
    wasmLibcUnixAixLcong48(unixAixNapiAddon, p.rawAddress.toString())
}

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixAixLfind(unixAixNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nent: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixAixLioListio(unixAixNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nent.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun loadquery(flags: CInt, buf: MutPtr, buflen: CUint, vararg variadicArgs: Long): CInt =
    wasmLibcUnixAixLoadquery(unixAixNapiAddon, flags.toInt(), buf.rawAddress.toString(), buflen.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun lparGetInfo(command: CInt, buf: MutPtr, bufsize: SizeT): CInt =
    wasmLibcUnixAixLparGetInfo(unixAixNapiAddon, command.toInt(), buf.rawAddress.toString(), bufsize.toLong().toString()).toCInt()

public actual fun lparSetResources(id: CInt, resource: MutPtr): CInt =
    wasmLibcUnixAixLparSetResources(unixAixNapiAddon, id.toInt(), resource.rawAddress.toString()).toCInt()

public actual fun lrand48(): CLong =
    wasmLibcUnixAixLrand48(unixAixNapiAddon).toLong().toCLong()

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixAixLsearch(unixAixNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    wasmLibcUnixAixLseek64(unixAixNapiAddon, fd.toInt(), offset.toLong().toString(), whence.toInt()).toLong().toCLonglong()

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixAixLstat64(unixAixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun madvise(addr: CaddrT, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixAixMadvise(unixAixNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    wasmLibcUnixAixMakecontext(unixAixNapiAddon, ucp.rawAddress.toString(), func.rawAddress.toString(), argc.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixAixMallinfo(unixAixNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallopt(param: CInt, value: CInt): CInt =
    wasmLibcUnixAixMallopt(unixAixNapiAddon, param.toInt(), value.toInt()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixAixMemmem(unixAixNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasmLibcUnixAixMemsetS(unixAixNapiAddon, s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixAixMincore(unixAixNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixAixMkfifoat(unixAixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixAixMknodat(unixAixNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()).toCInt()

public actual fun mount(device: ConstPtr, path: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixAixMount(unixAixNapiAddon, device.rawAddress.toString(), path.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixAixMprotect(unixAixNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcUnixAixMqClose(unixAixNapiAddon, mqd.toInt()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcUnixAixMqGetattr(unixAixNapiAddon, mqd.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    wasmLibcUnixAixMqNotify(unixAixNapiAddon, mqd.toInt(), notification.rawAddress.toString()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasmLibcUnixAixMqOpen(unixAixNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixAixMqReceive(unixAixNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixAixMqSend(unixAixNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcUnixAixMqSetattr(unixAixNapiAddon, mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixAixMqTimedreceive(unixAixNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixAixMqTimedsend(unixAixNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixAixMqUnlink(unixAixNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun mrand48(): CLong =
    wasmLibcUnixAixMrand48(unixAixNapiAddon).toLong().toCLong()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixAixMsgctl(unixAixNapiAddon, msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasmLibcUnixAixMsgget(unixAixNapiAddon, key.toInt(), msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasmLibcUnixAixMsgrcv(unixAixNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasmLibcUnixAixMsgsnd(unixAixNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixAixMsync(unixAixNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixAixNewlocale(unixAixNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixAixNlLanginfo(unixAixNapiAddon, item.toInt()).toLong())

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixAixNlLanginfoL(unixAixNapiAddon, item.toInt(), loc.rawAddress.toString()).toLong())

public actual fun nrand48(xseed: MutPtr): CLong =
    wasmLibcUnixAixNrand48(unixAixNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixAixOpen64(unixAixNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun pollsetCreate(maxfd: CInt): PollsetT =
    wasmLibcUnixAixPollsetCreate(unixAixNapiAddon, maxfd.toInt()).toCInt()

public actual fun pollsetCtl(ps: PollsetT, pollctlArray: MutPtr, arrayLength: CInt): CInt =
    wasmLibcUnixAixPollsetCtl(unixAixNapiAddon, ps.toInt(), pollctlArray.rawAddress.toString(), arrayLength.toInt()).toCInt()

public actual fun pollsetDestroy(ps: PollsetT): CInt =
    wasmLibcUnixAixPollsetDestroy(unixAixNapiAddon, ps.toInt()).toCInt()

public actual fun pollsetPoll(ps: PollsetT, polldataArray: MutPtr, arrayLength: CInt, timeout: CInt): CInt =
    wasmLibcUnixAixPollsetPoll(unixAixNapiAddon, ps.toInt(), polldataArray.rawAddress.toString(), arrayLength.toInt(), timeout.toInt()).toCInt()

public actual fun pollsetQuery(ps: PollsetT, pollfdQuery: MutPtr): CInt =
    wasmLibcUnixAixPollsetQuery(unixAixNapiAddon, ps.toInt(), pollfdQuery.rawAddress.toString()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixPopen(unixAixNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcUnixAixPosixFadvise(unixAixNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    wasmLibcUnixAixPosixFadvise64(unixAixNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixAixPosixFallocate(unixAixNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixAixPosixFallocate64(unixAixNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixAixPosixMadvise(unixAixNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixAixPosixSpawn(unixAixNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixAixPosixSpawnFileActionsAddclose(unixAixNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixAixPosixSpawnFileActionsAdddup2(unixAixNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixAixPosixSpawnFileActionsAddopen(unixAixNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnFileActionsDestroy(unixAixNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnFileActionsInit(unixAixNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrDestroy(unixAixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrGetflags(unixAixNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrGetpgroup(unixAixNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrGetschedparam(unixAixNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrGetschedpolicy(unixAixNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrGetsigdefault(unixAixNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrGetsigmask(unixAixNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrInit(unixAixNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixAixPosixSpawnattrSetflags(unixAixNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixAixPosixSpawnattrSetpgroup(unixAixNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrSetschedparam(unixAixNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixAixPosixSpawnattrSetschedpolicy(unixAixNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrSetsigdefault(unixAixNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixAixPosixSpawnattrSetsigmask(unixAixNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixAixPosixSpawnp(unixAixNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    wasmLibcUnixAixPread64(unixAixNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    wasmLibcUnixAixPreadv(unixAixNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun ptrace64(request: CInt, id: CLonglong, addr: CLonglong, data: CInt, buff: MutPtr): CInt =
    wasmLibcUnixAixPtrace64(unixAixNapiAddon, request.toInt(), id.toLong().toString(), addr.toLong().toString(), data.toInt(), buff.rawAddress.toString()).toCInt()

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixPututline(unixAixNapiAddon, u.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixPututxline(unixAixNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    wasmLibcUnixAixPwrite64(unixAixNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    wasmLibcUnixAixPwritev(unixAixNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun quotactl(cmd: MutPtr, special: CInt, id: CInt, data: CaddrT): CInt =
    wasmLibcUnixAixQuotactl(unixAixNapiAddon, cmd.rawAddress.toString(), special.toInt(), id.toInt(), data.rawAddress.toString()).toCInt()

public actual fun rand(): CInt =
    wasmLibcUnixAixRand(unixAixNapiAddon).toCInt()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixAixReadv(unixAixNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixAixRecvfrom(unixAixNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasmLibcUnixAixRecvmmsg(unixAixNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun recvmsg(sockfd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixAixRecvmsg(unixAixNapiAddon, sockfd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasmLibcUnixAixRegcomp(unixAixNapiAddon, preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixAixRegerror(unixAixNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixAixRegexec(unixAixNapiAddon, preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixAixRegfree(unixAixNapiAddon, preg.rawAddress.toString())
}

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasmLibcUnixAixSbrk(unixAixNapiAddon, increment.toLong().toString()).toLong())

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixAixSchedGetparam(unixAixNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixAixSchedGetscheduler(unixAixNapiAddon, pid).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixAixSchedGetPriorityMax(unixAixNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixAixSchedGetPriorityMin(unixAixNapiAddon, policy.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasmLibcUnixAixSchedRrGetInterval(unixAixNapiAddon, pid, tp.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixAixSchedSetparam(unixAixNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixAixSchedSetscheduler(unixAixNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun sctpOptInfo(sd: CInt, id: SctpAssocT, opt: CInt, argSize: MutPtr, size: MutPtr): CInt =
    wasmLibcUnixAixSctpOptInfo(unixAixNapiAddon, sd.toInt(), id.toInt(), opt.toInt(), argSize.rawAddress.toString(), size.rawAddress.toString()).toCInt()

public actual fun sctpPeeloff(s: CInt, id: MutPtr): CInt =
    wasmLibcUnixAixSctpPeeloff(unixAixNapiAddon, s.toInt(), id.rawAddress.toString()).toCInt()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixSeed48(unixAixNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixAixSeekdir(unixAixNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixAixSemClose(unixAixNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixAixSemDestroy(unixAixNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixAixSemGetvalue(unixAixNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixAixSemInit(unixAixNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixAixSemOpen(unixAixNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixAixSemTimedwait(unixAixNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixAixSemUnlink(unixAixNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixAixSemctl(unixAixNapiAddon, semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    wasmLibcUnixAixSemget(unixAixNapiAddon, key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasmLibcUnixAixSemop(unixAixNapiAddon, semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()).toCInt()

public actual fun sendFile(socket: MutPtr, iobuf: MutPtr, flags: CUint): SsizeT =
    wasmLibcUnixAixSendFile(unixAixNapiAddon, socket.rawAddress.toString(), iobuf.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasmLibcUnixAixSendmmsg(unixAixNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun sendmsg(sockfd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixAixSendmsg(unixAixNapiAddon, sockfd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun setcontext(ucp: ConstPtr): CInt =
    wasmLibcUnixAixSetcontext(unixAixNapiAddon, ucp.rawAddress.toString()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixAixSetdomainname(unixAixNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasmLibcUnixAixSetgroups(unixAixNapiAddon, ngroups.toInt(), ptr.rawAddress.toString()).toCInt()

public actual fun setgrent() {
    wasmLibcUnixAixSetgrent(unixAixNapiAddon)
}

public actual fun sethostid(hostid: CInt): CInt =
    wasmLibcUnixAixSethostid(unixAixNapiAddon, hostid.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixAixSethostname(unixAixNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixSetmntent(unixAixNapiAddon, filename.rawAddress.toString(), ty.rawAddress.toString()).toLong())

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    wasmLibcUnixAixSetpriority(unixAixNapiAddon, which.toInt(), who.toInt(), priority.toInt()).toCInt()

public actual fun setpwent() {
    wasmLibcUnixAixSetpwent(unixAixNapiAddon)
}

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixAixSetrlimit(unixAixNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixAixSetrlimit64(unixAixNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixAixSettimeofday(unixAixNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixAixSetitimer(unixAixNapiAddon, which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun setutent() {
    wasmLibcUnixAixSetutent(unixAixNapiAddon)
}

public actual fun setutxent() {
    wasmLibcUnixAixSetutxent(unixAixNapiAddon)
}

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixAixSigaltstack(unixAixNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixAixSigsuspend(unixAixNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixAixSigtimedwait(unixAixNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixAixSigwait(unixAixNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixAixSigwaitinfo(unixAixNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixAixShmat(unixAixNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixAixShmdt(unixAixNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixAixShmctl(unixAixNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixAixShmget(unixAixNapiAddon, key.toInt(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixAixShmOpen(unixAixNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixAixShmUnlink(unixAixNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun splice(socket1: CInt, socket2: CInt, flags: CInt): CInt =
    wasmLibcUnixAixSplice(unixAixNapiAddon, socket1.toInt(), socket2.toInt(), flags.toInt()).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixAixSrand(unixAixNapiAddon, seed.toInt())
}

public actual fun srand48(seed: CLong) {
    wasmLibcUnixAixSrand48(unixAixNapiAddon, seed.toLong().toString())
}

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixAixStat64(unixAixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun stat64at(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcUnixAixStat64at(unixAixNapiAddon, dirfd.toInt(), path.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixAixStatfs(unixAixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixAixStatfs64(unixAixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixAixStatvfs64(unixAixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun statx(path: ConstPtr, buf: MutPtr, length: CInt, command: CInt): CInt =
    wasmLibcUnixAixStatx(unixAixNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString(), length.toInt(), command.toInt()).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    wasmLibcUnixAixStrcasecmpL(unixAixNapiAddon, string1.rawAddress.toString(), string2.rawAddress.toString(), locale.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixAixStrerrorR(unixAixNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    wasmLibcUnixAixStrftime(unixAixNapiAddon, arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()).toULong().toUsize()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    wasmLibcUnixAixStrncasecmpL(unixAixNapiAddon, string1.rawAddress.toString(), string2.rawAddress.toString(), length.toLong().toString(), locale.rawAddress.toString()).toCInt()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixAixStrptime(unixAixNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toLong())

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixAixStrsep(unixAixNapiAddon, string.rawAddress.toString(), delim.rawAddress.toString()).toLong())

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    wasmLibcUnixAixSwapcontext(unixAixNapiAddon, uocp.rawAddress.toString(), ucp.rawAddress.toString()).toCInt()

public actual fun swapoff(path: ConstPtr): CInt =
    wasmLibcUnixAixSwapoff(unixAixNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun swapon(path: ConstPtr): CInt =
    wasmLibcUnixAixSwapon(unixAixNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun sync() {
    wasmLibcUnixAixSync(unixAixNapiAddon)
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixAixTelldir(unixAixNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixAixTimerCreate(unixAixNapiAddon, clockid.toLong().toString(), sevp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixAixTimerDelete(unixAixNapiAddon, timerid.toLong().toString()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixAixTimerGetoverrun(unixAixNapiAddon, timerid.toLong().toString()).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    wasmLibcUnixAixTimerGettime(unixAixNapiAddon, timerid.toLong().toString(), value.rawAddress.toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixAixTimerSettime(unixAixNapiAddon, timerid.toLong().toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    wasmLibcUnixAixTruncate64(unixAixNapiAddon, path.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixAixUname(unixAixNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun updwtmp(file: ConstPtr, u: ConstPtr) {
    wasmLibcUnixAixUpdwtmp(unixAixNapiAddon, file.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixAixUselocale(unixAixNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun utmpname(file: ConstPtr): CInt =
    wasmLibcUnixAixUtmpname(unixAixNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixAixUtimensat(unixAixNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasmLibcUnixAixWait4(unixAixNapiAddon, pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString())

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixAixWaitid(unixAixNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixAixWritev(unixAixNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun errno(): MutPtr =
    MutPtr(wasmLibcUnixAixErrno(unixAixNapiAddon).toLong())
