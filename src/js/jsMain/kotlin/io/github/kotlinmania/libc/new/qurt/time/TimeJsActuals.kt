@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.time

import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ClockT
import io.github.kotlinmania.libc.new.qurt.ClockidT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.TimeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

private val newQurtTimeNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun time(tloc: MutPtr): TimeT =
    (newQurtTimeNapiAddon.libcNewQurtTimeTime(tloc.rawAddress.toString()) as String).toLong().toCLong()

public actual fun clock(): ClockT =
    (newQurtTimeNapiAddon.libcNewQurtTimeClock() as String).toLong().toCLong()

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    (newQurtTimeNapiAddon.libcNewQurtTimeDifftime(time1.toLong().toString(), time0.toLong().toString()) as Double).toCDouble()

public actual fun mktime(tm: MutPtr): TimeT =
    (newQurtTimeNapiAddon.libcNewQurtTimeMktime(tm.rawAddress.toString()) as String).toLong().toCLong()

public actual fun gmtime(timep: ConstPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeGmtime(timep.rawAddress.toString()) as String).toLong())

public actual fun gmtimeR(timep: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeGmtimeR(timep.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun localtime(timep: ConstPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeLocaltime(timep.rawAddress.toString()) as String).toLong())

public actual fun localtimeR(timep: ConstPtr, result: MutPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeLocaltimeR(timep.rawAddress.toString(), result.rawAddress.toString()) as String).toLong())

public actual fun asctime(tm: ConstPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeAsctime(tm.rawAddress.toString()) as String).toLong())

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeAsctimeR(tm.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun ctime(timep: ConstPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeCtime(timep.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeCtimeR(timep.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    (newQurtTimeNapiAddon.libcNewQurtTimeStrftime(s.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr((newQurtTimeNapiAddon.libcNewQurtTimeStrptime(s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toLong())

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (newQurtTimeNapiAddon.libcNewQurtTimeClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun nanosleep(req: ConstPtr, rem: MutPtr): CInt =
    (newQurtTimeNapiAddon.libcNewQurtTimeNanosleep(req.rawAddress.toString(), rem.rawAddress.toString()) as Int).toCInt()
