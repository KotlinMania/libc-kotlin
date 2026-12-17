@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.time

import io.github.kotlinmania.libc.*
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

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtTimeNapiAddon(): JsAny?

private val newQurtTimeNapiAddon: JsAny? = loadNewQurtTimeNapiAddon()

@JsFun("(addon, p0) => addon.libcNewQurtTimeTime(p0)")
private external fun wasmLibcNewQurtTimeTime(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcNewQurtTimeClock()")
private external fun wasmLibcNewQurtTimeClock(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeDifftime(p0, p1)")
private external fun wasmLibcNewQurtTimeDifftime(addon: JsAny?, p0: String, p1: String): Double

@JsFun("(addon, p0) => addon.libcNewQurtTimeMktime(p0)")
private external fun wasmLibcNewQurtTimeMktime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtTimeGmtime(p0)")
private external fun wasmLibcNewQurtTimeGmtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeGmtimeR(p0, p1)")
private external fun wasmLibcNewQurtTimeGmtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtTimeLocaltime(p0)")
private external fun wasmLibcNewQurtTimeLocaltime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeLocaltimeR(p0, p1)")
private external fun wasmLibcNewQurtTimeLocaltimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtTimeAsctime(p0)")
private external fun wasmLibcNewQurtTimeAsctime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeAsctimeR(p0, p1)")
private external fun wasmLibcNewQurtTimeAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtTimeCtime(p0)")
private external fun wasmLibcNewQurtTimeCtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeCtimeR(p0, p1)")
private external fun wasmLibcNewQurtTimeCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtTimeStrftime(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtTimeStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtTimeStrptime(p0, p1, p2)")
private external fun wasmLibcNewQurtTimeStrptime(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeClockGettime(p0, p1)")
private external fun wasmLibcNewQurtTimeClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtTimeNanosleep(p0, p1)")
private external fun wasmLibcNewQurtTimeNanosleep(addon: JsAny?, p0: String, p1: String): Int

public actual fun time(tloc: MutPtr): TimeT =
    wasmLibcNewQurtTimeTime(newQurtTimeNapiAddon, tloc.rawAddress.toString()).toLong().toCLong()

public actual fun clock(): ClockT =
    wasmLibcNewQurtTimeClock(newQurtTimeNapiAddon).toLong().toCLong()

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    wasmLibcNewQurtTimeDifftime(newQurtTimeNapiAddon, time1.toLong().toString(), time0.toLong().toString()).toCDouble()

public actual fun mktime(tm: MutPtr): TimeT =
    wasmLibcNewQurtTimeMktime(newQurtTimeNapiAddon, tm.rawAddress.toString()).toLong().toCLong()

public actual fun gmtime(timep: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeGmtime(newQurtTimeNapiAddon, timep.rawAddress.toString()).toLong())

public actual fun gmtimeR(timep: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeGmtimeR(newQurtTimeNapiAddon, timep.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun localtime(timep: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeLocaltime(newQurtTimeNapiAddon, timep.rawAddress.toString()).toLong())

public actual fun localtimeR(timep: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeLocaltimeR(newQurtTimeNapiAddon, timep.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun asctime(tm: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeAsctime(newQurtTimeNapiAddon, tm.rawAddress.toString()).toLong())

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeAsctimeR(newQurtTimeNapiAddon, tm.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun ctime(timep: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeCtime(newQurtTimeNapiAddon, timep.rawAddress.toString()).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeCtimeR(newQurtTimeNapiAddon, timep.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    wasmLibcNewQurtTimeStrftime(newQurtTimeNapiAddon, s.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()).toULong().toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtTimeStrptime(newQurtTimeNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toLong())

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcNewQurtTimeClockGettime(newQurtTimeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun nanosleep(req: ConstPtr, rem: MutPtr): CInt =
    wasmLibcNewQurtTimeNanosleep(newQurtTimeNapiAddon, req.rawAddress.toString(), rem.rawAddress.toString()).toCInt()
