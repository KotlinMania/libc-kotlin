@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixHaikuBsdNapiAddon(): JsAny?

private val unixHaikuBsdNapiAddon: JsAny? = loadUnixHaikuBsdNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdDaemon(p0, p1)")
private external fun wasmLibcUnixHaikuBsdDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixHaikuBsdGetprogname()")
private external fun wasmLibcUnixHaikuBsdGetprogname(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHaikuBsdSetprogname(p0)")
private external fun wasmLibcUnixHaikuBsdSetprogname(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixHaikuBsdArc4random()")
private external fun wasmLibcUnixHaikuBsdArc4random(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuBsdArc4randomUniform(p0)")
private external fun wasmLibcUnixHaikuBsdArc4randomUniform(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixHaikuBsdArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdMkstemps(p0, p1)")
private external fun wasmLibcUnixHaikuBsdMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuBsdStrtonum(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuBsdStrtonum(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuBsdOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuBsdOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuBsdLoginTty(p0)")
private external fun wasmLibcUnixHaikuBsdLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuBsdForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuBsdForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdStrsep(p0, p1)")
private external fun wasmLibcUnixHaikuBsdStrsep(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdExplicitBzero(p0, p1)")
private external fun wasmLibcUnixHaikuBsdExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon) => addon.libcUnixHaikuBsdSlInit()")
private external fun wasmLibcUnixHaikuBsdSlInit(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdSlAdd(p0, p1)")
private external fun wasmLibcUnixHaikuBsdSlAdd(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdSlFree(p0, p1)")
private external fun wasmLibcUnixHaikuBsdSlFree(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdSlFind(p0, p1)")
private external fun wasmLibcUnixHaikuBsdSlFind(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon) => addon.libcUnixHaikuBsdKqueue()")
private external fun wasmLibcUnixHaikuBsdKqueue(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuBsdKevent(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuBsdKevent(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixHaikuBsdDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuBsdLutimes(p0, p1)")
private external fun wasmLibcUnixHaikuBsdLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuBsdPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuBsdPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuBsdPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuBsdPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuBsdWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuBsdWait4(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixHaikuBsdDaemon(unixHaikuBsdNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasmLibcUnixHaikuBsdGetprogname(unixHaikuBsdNapiAddon).toLong())

public actual fun setprogname(progname: ConstPtr) {
    wasmLibcUnixHaikuBsdSetprogname(unixHaikuBsdNapiAddon, progname.rawAddress.toString())
}

public actual fun arc4random(): UInt =
    wasmLibcUnixHaikuBsdArc4random(unixHaikuBsdNapiAddon).toUInt()

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    wasmLibcUnixHaikuBsdArc4randomUniform(unixHaikuBsdNapiAddon, upperBound.toInt()).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    wasmLibcUnixHaikuBsdArc4randomBuf(unixHaikuBsdNapiAddon, buf.rawAddress.toString(), n.toLong().toString())
}

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixHaikuBsdMkstemps(unixHaikuBsdNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    wasmLibcUnixHaikuBsdStrtonum(unixHaikuBsdNapiAddon, nptr.rawAddress.toString(), minval.toLong().toString(), maxval.toLong().toString(), errstr.rawAddress.toString()).toLong().toCLonglong()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixHaikuBsdOpenpty(unixHaikuBsdNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixHaikuBsdLoginTty(unixHaikuBsdNapiAddon, fd.toInt()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixHaikuBsdForkpty(unixHaikuBsdNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun strsep(string: MutPtr, delimiters: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuBsdStrsep(unixHaikuBsdNapiAddon, string.rawAddress.toString(), delimiters.rawAddress.toString()).toLong())

public actual fun explicitBzero(buf: MutPtr, len: SizeT) {
    wasmLibcUnixHaikuBsdExplicitBzero(unixHaikuBsdNapiAddon, buf.rawAddress.toString(), len.toLong().toString())
}

public actual fun slInit(): MutPtr =
    MutPtr(wasmLibcUnixHaikuBsdSlInit(unixHaikuBsdNapiAddon).toLong())

public actual fun slAdd(sl: MutPtr, n: MutPtr): CInt =
    wasmLibcUnixHaikuBsdSlAdd(unixHaikuBsdNapiAddon, sl.rawAddress.toString(), n.rawAddress.toString()).toCInt()

public actual fun slFree(sl: MutPtr, i: CInt) {
    wasmLibcUnixHaikuBsdSlFree(unixHaikuBsdNapiAddon, sl.rawAddress.toString(), i.toInt())
}

public actual fun slFind(sl: MutPtr, n: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuBsdSlFind(unixHaikuBsdNapiAddon, sl.rawAddress.toString(), n.rawAddress.toString()).toLong())

public actual fun kqueue(): CInt =
    wasmLibcUnixHaikuBsdKqueue(unixHaikuBsdNapiAddon).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixHaikuBsdKevent(unixHaikuBsdNapiAddon, kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixHaikuBsdDlIteratePhdr(unixHaikuBsdNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixHaikuBsdLutimes(unixHaikuBsdNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixHaikuBsdPreadv(unixHaikuBsdNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixHaikuBsdPwritev(unixHaikuBsdNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasmLibcUnixHaikuBsdWait4(unixHaikuBsdNapiAddon, pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString())
