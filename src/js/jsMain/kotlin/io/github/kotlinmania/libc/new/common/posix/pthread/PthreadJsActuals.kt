@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.common.posix.pthread

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.apple.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val newCommonPosixPthreadNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrGetinheritsched(attr.rawAddress.toString(), inheritsched.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrGetschedpolicy(attr.rawAddress.toString(), policy.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrSetinheritsched(attr.rawAddress.toString(), inheritsched.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrSetschedpolicy(attr.rawAddress.toString(), policy.toInt()) as Int).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadAttrSetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()) as Int).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierDestroy(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierInit(barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierWait(barrier.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierattrDestroy(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierattrGetpshared(attr.rawAddress.toString(), shared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierattrInit(attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadBarrierattrSetpshared(attr.rawAddress.toString(), shared.toInt()) as Int).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadCancel(thread.toLong().toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadCondattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toInt()) as Int).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadCondattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadGetcpuclockid(thread.toLong().toString(), clkId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadGetschedparam(native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadKill(thread.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexConsistent(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexTimedlock(lock.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexattrGetprotocol(attr.rawAddress.toString(), protocol.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexattrGetpshared(attr.rawAddress.toString(), pshared.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexattrGetrobust(attr.rawAddress.toString(), robustness.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexattrSetprotocol(attr.rawAddress.toString(), protocol.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexattrSetpshared(attr.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadMutexattrSetrobust(attr.rawAddress.toString(), robustness.toInt()) as Int).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadRwlockattrGetpshared(attr.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadRwlockattrSetpshared(attr.rawAddress.toString(), value.toInt()) as Int).toCInt()

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadOnce(control.rawAddress.toString(), routine.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSetschedparam(native.toLong().toString(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSetschedprio(native.toLong().toString(), priority.toInt()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (newCommonPosixPthreadNapiAddon.libcNewCommonPosixPthreadPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()
