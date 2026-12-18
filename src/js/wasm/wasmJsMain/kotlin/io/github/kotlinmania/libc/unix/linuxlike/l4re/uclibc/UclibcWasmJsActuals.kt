@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.l4re.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeL4reUclibcNapiAddon(): JsAny?

private val unixLinuxlikeL4reUclibcNapiAddon: JsAny? = loadUnixLinuxlikeL4reUclibcNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcGettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeL4reUclibcOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeL4reUclibcGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeL4reUclibcPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeL4reUclibcPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcGetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcGetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcSetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcSetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeL4reUclibcSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeL4reUclibcGetauxval(p0)")
private external fun wasmLibcUnixLinuxlikeL4reUclibcGetauxval(addon: JsAny?, p0: String): String

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcGettimeofday(unixLinuxlikeL4reUclibcNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(unixLinuxlikeL4reUclibcNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(unixLinuxlikeL4reUclibcNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcOpenpty(unixLinuxlikeL4reUclibcNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcGetnameinfo(unixLinuxlikeL4reUclibcNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikeL4reUclibcPwritev(unixLinuxlikeL4reUclibcNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikeL4reUclibcPreadv(unixLinuxlikeL4reUclibcNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcGetrlimit64(unixLinuxlikeL4reUclibcNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcSetrlimit64(unixLinuxlikeL4reUclibcNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcGetrlimit(unixLinuxlikeL4reUclibcNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeL4reUclibcSetrlimit(unixLinuxlikeL4reUclibcNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    wasmLibcUnixLinuxlikeL4reUclibcGetauxval(unixLinuxlikeL4reUclibcNapiAddon, type.toLong().toString()).toULong().toCUlong()
