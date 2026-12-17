@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val unixHaikuBsdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun getprogname(): ConstPtr =
    ConstPtr((unixHaikuBsdNapiAddon.libcUnixHaikuBsdGetprogname() as String).toLong())

public actual fun setprogname(progname: ConstPtr) {
    unixHaikuBsdNapiAddon.libcUnixHaikuBsdSetprogname(progname.rawAddress.toString())
}

public actual fun arc4random(): UInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdArc4random() as Int).toUInt()

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdArc4randomUniform(upperBound.toInt()) as Int).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    unixHaikuBsdNapiAddon.libcUnixHaikuBsdArc4randomBuf(buf.rawAddress.toString(), n.toLong().toString())
}

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdMkstemps(template.rawAddress.toString(), suffixlen.toInt()) as Int).toCInt()

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdStrtonum(nptr.rawAddress.toString(), minval.toLong().toString(), maxval.toLong().toString(), errstr.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdLoginTty(fd.toInt()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun strsep(string: MutPtr, delimiters: ConstPtr): MutPtr =
    MutPtr((unixHaikuBsdNapiAddon.libcUnixHaikuBsdStrsep(string.rawAddress.toString(), delimiters.rawAddress.toString()) as String).toLong())

public actual fun explicitBzero(buf: MutPtr, len: SizeT) {
    unixHaikuBsdNapiAddon.libcUnixHaikuBsdExplicitBzero(buf.rawAddress.toString(), len.toLong().toString())
}

public actual fun slInit(): MutPtr =
    MutPtr((unixHaikuBsdNapiAddon.libcUnixHaikuBsdSlInit() as String).toLong())

public actual fun slAdd(sl: MutPtr, n: MutPtr): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdSlAdd(sl.rawAddress.toString(), n.rawAddress.toString()) as Int).toCInt()

public actual fun slFree(sl: MutPtr, i: CInt) {
    unixHaikuBsdNapiAddon.libcUnixHaikuBsdSlFree(sl.rawAddress.toString(), i.toInt())
}

public actual fun slFind(sl: MutPtr, n: MutPtr): MutPtr =
    MutPtr((unixHaikuBsdNapiAddon.libcUnixHaikuBsdSlFind(sl.rawAddress.toString(), n.rawAddress.toString()) as String).toLong())

public actual fun kqueue(): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdKqueue() as Int).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdKevent(kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdPreadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdPwritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    (unixHaikuBsdNapiAddon.libcUnixHaikuBsdWait4(pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString()) as Int)
