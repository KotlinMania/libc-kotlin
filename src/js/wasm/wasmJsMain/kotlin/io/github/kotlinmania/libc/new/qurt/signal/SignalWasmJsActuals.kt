@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.signal

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtSignalNapiAddon(): JsAny?

private val newQurtSignalNapiAddon: JsAny? = loadNewQurtSignalNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcNewQurtSignalSignal(p0, p1)")
private external fun wasmLibcNewQurtSignalSignal(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtSignalKill(p0, p1)")
private external fun wasmLibcNewQurtSignalKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtSignalRaise(p0)")
private external fun wasmLibcNewQurtSignalRaise(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtSignalAlarm(p0)")
private external fun wasmLibcNewQurtSignalAlarm(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcNewQurtSignalPause()")
private external fun wasmLibcNewQurtSignalPause(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcNewQurtSignalSigemptyset(p0)")
private external fun wasmLibcNewQurtSignalSigemptyset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSignalSigfillset(p0)")
private external fun wasmLibcNewQurtSignalSigfillset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSignalSigaddset(p0, p1)")
private external fun wasmLibcNewQurtSignalSigaddset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSignalSigdelset(p0, p1)")
private external fun wasmLibcNewQurtSignalSigdelset(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSignalSigismember(p0, p1)")
private external fun wasmLibcNewQurtSignalSigismember(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtSignalSigprocmask(p0, p1, p2)")
private external fun wasmLibcNewQurtSignalSigprocmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSignalSigpending(p0)")
private external fun wasmLibcNewQurtSignalSigpending(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSignalSigsuspend(p0)")
private external fun wasmLibcNewQurtSignalSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSignalSigwait(p0, p1)")
private external fun wasmLibcNewQurtSignalSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtSignalSigaction(p0, p1, p2)")
private external fun wasmLibcNewQurtSignalSigaction(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtSignalSigtimedwait(p0, p1, p2)")
private external fun wasmLibcNewQurtSignalSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual fun signal(sig: CInt, handler: SighandlerT): SighandlerT =
    wasmLibcNewQurtSignalSignal(newQurtSignalNapiAddon, sig.toInt(), handler.toLong().toString()).toULong().toUsize()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    wasmLibcNewQurtSignalKill(newQurtSignalNapiAddon, pid.toInt(), sig.toInt()).toCInt()

public actual fun raise(sig: CInt): CInt =
    wasmLibcNewQurtSignalRaise(newQurtSignalNapiAddon, sig.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    wasmLibcNewQurtSignalAlarm(newQurtSignalNapiAddon, seconds.toInt()).toCUint()

public actual fun pause(): CInt =
    wasmLibcNewQurtSignalPause(newQurtSignalNapiAddon).toCInt()

public actual fun sigemptyset(set: MutPtr): CInt =
    wasmLibcNewQurtSignalSigemptyset(newQurtSignalNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    wasmLibcNewQurtSignalSigfillset(newQurtSignalNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    wasmLibcNewQurtSignalSigaddset(newQurtSignalNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    wasmLibcNewQurtSignalSigdelset(newQurtSignalNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    wasmLibcNewQurtSignalSigismember(newQurtSignalNapiAddon, set.rawAddress.toString(), signum.toInt()).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcNewQurtSignalSigprocmask(newQurtSignalNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    wasmLibcNewQurtSignalSigpending(newQurtSignalNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcNewQurtSignalSigsuspend(newQurtSignalNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcNewQurtSignalSigwait(newQurtSignalNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun sigaction(sig: CInt, act: ConstPtr, oact: MutPtr): CInt =
    wasmLibcNewQurtSignalSigaction(newQurtSignalNapiAddon, sig.toInt(), act.rawAddress.toString(), oact.rawAddress.toString()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcNewQurtSignalSigtimedwait(newQurtSignalNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()
