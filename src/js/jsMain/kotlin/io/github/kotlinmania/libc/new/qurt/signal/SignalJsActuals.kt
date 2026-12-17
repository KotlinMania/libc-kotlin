@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.signal

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

private val newQurtSignalNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun signal(sig: CInt, handler: SighandlerT): SighandlerT =
    (newQurtSignalNapiAddon.libcNewQurtSignalSignal(sig.toInt(), handler.toLong().toString()) as String).toULong().toUsize()

public actual fun kill(pid: PidT, sig: CInt): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalKill(pid.toInt(), sig.toInt()) as Int).toCInt()

public actual fun raise(sig: CInt): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalRaise(sig.toInt()) as Int).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    (newQurtSignalNapiAddon.libcNewQurtSignalAlarm(seconds.toInt()) as Int).toCUint()

public actual fun pause(): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalPause() as Int).toCInt()

public actual fun sigemptyset(set: MutPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigemptyset(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigfillset(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigaddset(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigdelset(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigismember(set.rawAddress.toString(), signum.toInt()) as Int).toCInt()

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigprocmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigpending(set.rawAddress.toString()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun sigaction(sig: CInt, act: ConstPtr, oact: MutPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigaction(sig.toInt(), act.rawAddress.toString(), oact.rawAddress.toString()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (newQurtSignalNapiAddon.libcNewQurtSignalSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()
