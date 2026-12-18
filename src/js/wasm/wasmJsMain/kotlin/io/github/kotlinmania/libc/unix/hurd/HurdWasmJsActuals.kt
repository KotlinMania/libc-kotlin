@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.hurd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixHurdNapiAddon(): JsAny?

private val unixHurdNapiAddon: JsAny? = loadUnixHurdNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixHurdLutimes(p0, p1)")
private external fun wasmLibcUnixHurdLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFutimes(p0, p1)")
private external fun wasmLibcUnixHurdFutimes(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFutimens(p0, p1)")
private external fun wasmLibcUnixHurdFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixHurdMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon) => addon.libcUnixHurdLibcCurrentSigrtmin()")
private external fun wasmLibcUnixHurdLibcCurrentSigrtmin(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixHurdLibcCurrentSigrtmax()")
private external fun wasmLibcUnixHurdLibcCurrentSigrtmax(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdWait4(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSigwait(p0, p1)")
private external fun wasmLibcUnixHurdSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdSigsuspend(p0)")
private external fun wasmLibcUnixHurdSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixHurdSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixHurdSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSigaltstack(p0, p1)")
private external fun wasmLibcUnixHurdSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHurdIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHurdIoctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPipe2(p0, p1)")
private external fun wasmLibcUnixHurdPipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdDup3(p0, p1, p2)")
private external fun wasmLibcUnixHurdDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPread64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPread64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPwrite64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPwrite64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdReadv(p0, p1, p2)")
private external fun wasmLibcUnixHurdReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdWritev(p0, p1, p2)")
private external fun wasmLibcUnixHurdWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPreadv64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPreadv64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPwritev64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPwritev64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdFreadUnlocked(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdFreadUnlocked(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdAioRead(p0)")
private external fun wasmLibcUnixHurdAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdAioWrite(p0)")
private external fun wasmLibcUnixHurdAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdAioFsync(p0, p1)")
private external fun wasmLibcUnixHurdAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdAioError(p0)")
private external fun wasmLibcUnixHurdAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdAioReturn(p0)")
private external fun wasmLibcUnixHurdAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixHurdAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdAioCancel(p0, p1)")
private external fun wasmLibcUnixHurdAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHurdMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHurdMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdMqClose(p0)")
private external fun wasmLibcUnixHurdMqClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdMqUnlink(p0)")
private external fun wasmLibcUnixHurdMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdMqReceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdMqTimedreceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdMqSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdMqTimedsend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdMqGetattr(p0, p1)")
private external fun wasmLibcUnixHurdMqGetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixHurdMqSetattr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdLseek64(p0, p1, p2)")
private external fun wasmLibcUnixHurdLseek64(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdLseek(p0, p1, p2)")
private external fun wasmLibcUnixHurdLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFgetpos64(p0, p1)")
private external fun wasmLibcUnixHurdFgetpos64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdFseeko64(p0, p1, p2)")
private external fun wasmLibcUnixHurdFseeko64(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFsetpos64(p0, p1)")
private external fun wasmLibcUnixHurdFsetpos64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdFtello64(p0)")
private external fun wasmLibcUnixHurdFtello64(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdBind(p0, p1, p2)")
private external fun wasmLibcUnixHurdBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPpoll(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixHurdRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixHurdSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHurdRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHurdRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdSendfile(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdSendfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdSendfile64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdSendfile64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdShutdown(p0, p1)")
private external fun wasmLibcUnixHurdShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSethostname(p0, p1)")
private external fun wasmLibcUnixHurdSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGetdomainname(p0, p1)")
private external fun wasmLibcUnixHurdGetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSetdomainname(p0, p1)")
private external fun wasmLibcUnixHurdSetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixHurdIfNameindex()")
private external fun wasmLibcUnixHurdIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHurdIfFreenameindex(p0)")
private external fun wasmLibcUnixHurdIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHurdGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHurdGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdGetifaddrs(p0)")
private external fun wasmLibcUnixHurdGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdFreeifaddrs(p0)")
private external fun wasmLibcUnixHurdFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHurdUname(p0)")
private external fun wasmLibcUnixHurdUname(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHurdGethostid()")
private external fun wasmLibcUnixHurdGethostid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHurdSethostid(p0)")
private external fun wasmLibcUnixHurdSethostid(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHurdSetpwent()")
private external fun wasmLibcUnixHurdSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdEndpwent()")
private external fun wasmLibcUnixHurdEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdGetpwent()")
private external fun wasmLibcUnixHurdGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHurdSetgrent()")
private external fun wasmLibcUnixHurdSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdEndgrent()")
private external fun wasmLibcUnixHurdEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdGetgrent()")
private external fun wasmLibcUnixHurdGetgrent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHurdSetspent()")
private external fun wasmLibcUnixHurdSetspent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdEndspent()")
private external fun wasmLibcUnixHurdEndspent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdGetspent()")
private external fun wasmLibcUnixHurdGetspent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHurdGetspnam(p0)")
private external fun wasmLibcUnixHurdGetspnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGetpwentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGetpwentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGetgrentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGetgrentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdFgetpwentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdFgetpwentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdFgetgrentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdFgetgrentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPutpwent(p0, p1)")
private external fun wasmLibcUnixHurdPutpwent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPutgrent(p0, p1)")
private external fun wasmLibcUnixHurdPutgrent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdFgetspentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdFgetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdSgetspentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdSgetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGetspentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdGetspnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdGetspnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGetmntentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGetmntentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0) => addon.libcUnixHurdUtmpname(p0)")
private external fun wasmLibcUnixHurdUtmpname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdUtmpxname(p0)")
private external fun wasmLibcUnixHurdUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHurdGetutxent()")
private external fun wasmLibcUnixHurdGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHurdGetutxid(p0)")
private external fun wasmLibcUnixHurdGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdGetutxline(p0)")
private external fun wasmLibcUnixHurdGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdPututxline(p0)")
private external fun wasmLibcUnixHurdPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHurdSetutxent()")
private external fun wasmLibcUnixHurdSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHurdEndutxent()")
private external fun wasmLibcUnixHurdEndutxent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdGetresuid(p0, p1, p2)")
private external fun wasmLibcUnixHurdGetresuid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdGetresgid(p0, p1, p2)")
private external fun wasmLibcUnixHurdGetresgid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSetresuid(p0, p1, p2)")
private external fun wasmLibcUnixHurdSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSetresgid(p0, p1, p2)")
private external fun wasmLibcUnixHurdSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdInitgroups(p0, p1)")
private external fun wasmLibcUnixHurdInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdGetgrgid(p0)")
private external fun wasmLibcUnixHurdGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdGetgrnam(p0)")
private external fun wasmLibcUnixHurdGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSetgroups(p0, p1)")
private external fun wasmLibcUnixHurdSetgroups(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdAcct(p0)")
private external fun wasmLibcUnixHurdAcct(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSetmntent(p0, p1)")
private external fun wasmLibcUnixHurdSetmntent(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdGetmntent(p0)")
private external fun wasmLibcUnixHurdGetmntent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdAddmntent(p0, p1)")
private external fun wasmLibcUnixHurdAddmntent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdEndmntent(p0)")
private external fun wasmLibcUnixHurdEndmntent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdHasmntopt(p0, p1)")
private external fun wasmLibcUnixHurdHasmntopt(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadKill(p0, p1)")
private external fun wasmLibcUnixHurdPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadCancel(p0)")
private external fun wasmLibcUnixHurdPthreadCancel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadEqual(p0, p1)")
private external fun wasmLibcUnixHurdPthreadEqual(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadGetattrNp(p0, p1)")
private external fun wasmLibcUnixHurdPthreadGetattrNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixHurdPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixHurdPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixHurdPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadMutexattrGetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadMutexattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixHurdPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadRwlockattrGetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadRwlockattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadRwlockattrSetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadRwlockattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixHurdPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixHurdPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadCondattrGetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadCondattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadCondattrSetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadCondattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadOnce(p0, p1)")
private external fun wasmLibcUnixHurdPthreadOnce(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadBarrierattrInit(p0)")
private external fun wasmLibcUnixHurdPthreadBarrierattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadBarrierattrDestroy(p0)")
private external fun wasmLibcUnixHurdPthreadBarrierattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadBarrierattrGetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadBarrierattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadBarrierattrSetpshared(p0, p1)")
private external fun wasmLibcUnixHurdPthreadBarrierattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPthreadBarrierInit(p0, p1, p2)")
private external fun wasmLibcUnixHurdPthreadBarrierInit(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadBarrierDestroy(p0)")
private external fun wasmLibcUnixHurdPthreadBarrierDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadBarrierWait(p0)")
private external fun wasmLibcUnixHurdPthreadBarrierWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixHurdPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixHurdPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadSpinLock(p0)")
private external fun wasmLibcUnixHurdPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixHurdPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixHurdPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixHurdPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixHurdPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSchedGetparam(p0, p1)")
private external fun wasmLibcUnixHurdSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSchedSetparam(p0, p1)")
private external fun wasmLibcUnixHurdSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdSchedGetscheduler(p0)")
private external fun wasmLibcUnixHurdSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixHurdSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixHurdPthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixHurdPthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPthreadGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixHurdPthreadGetcpuclockid(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSemInit(p0, p1, p2)")
private external fun wasmLibcUnixHurdSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdSemDestroy(p0)")
private external fun wasmLibcUnixHurdSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSemTimedwait(p0, p1)")
private external fun wasmLibcUnixHurdSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSemGetvalue(p0, p1)")
private external fun wasmLibcUnixHurdSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdClockGetres(p0, p1)")
private external fun wasmLibcUnixHurdClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdClockGettime(p0, p1)")
private external fun wasmLibcUnixHurdClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdClockSettime(p0, p1)")
private external fun wasmLibcUnixHurdClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixHurdClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGettimeofday(p0, p1)")
private external fun wasmLibcUnixHurdGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSettimeofday(p0, p1)")
private external fun wasmLibcUnixHurdSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdAsctimeR(p0, p1)")
private external fun wasmLibcUnixHurdAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdCtimeR(p0, p1)")
private external fun wasmLibcUnixHurdCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdStrptime(p0, p1, p2)")
private external fun wasmLibcUnixHurdStrptime(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixHurdTimerCreate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdTimerDelete(p0)")
private external fun wasmLibcUnixHurdTimerDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdTimerGetoverrun(p0)")
private external fun wasmLibcUnixHurdTimerGetoverrun(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdTimerGettime(p0, p1)")
private external fun wasmLibcUnixHurdTimerGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdTimerSettime(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFstat(p0, p1)")
private external fun wasmLibcUnixHurdFstat(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFstat64(p0, p1)")
private external fun wasmLibcUnixHurdFstat64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdFstatat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdFstatat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdFstatat64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdFstatat64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdStatx(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdStatx(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFtruncate(p0, p1)")
private external fun wasmLibcUnixHurdFtruncate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFtruncate64(p0, p1)")
private external fun wasmLibcUnixHurdFtruncate64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdTruncate64(p0, p1)")
private external fun wasmLibcUnixHurdTruncate64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdLstat(p0, p1)")
private external fun wasmLibcUnixHurdLstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdLstat64(p0, p1)")
private external fun wasmLibcUnixHurdLstat64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStatfs(p0, p1)")
private external fun wasmLibcUnixHurdStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStatfs64(p0, p1)")
private external fun wasmLibcUnixHurdStatfs64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFstatfs(p0, p1)")
private external fun wasmLibcUnixHurdFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFstatfs64(p0, p1)")
private external fun wasmLibcUnixHurdFstatfs64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStatvfs(p0, p1)")
private external fun wasmLibcUnixHurdStatvfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStatvfs64(p0, p1)")
private external fun wasmLibcUnixHurdStatvfs64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFstatvfs(p0, p1)")
private external fun wasmLibcUnixHurdFstatvfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFstatvfs64(p0, p1)")
private external fun wasmLibcUnixHurdFstatvfs64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHurdOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHurdOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHurdOpen64(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHurdOpen64(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixHurdOpenat(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixHurdOpenat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixHurdOpenat64(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixHurdOpenat64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFopen64(p0, p1)")
private external fun wasmLibcUnixHurdFopen64(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdFreopen64(p0, p1, p2)")
private external fun wasmLibcUnixHurdFreopen64(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdCreat64(p0, p1)")
private external fun wasmLibcUnixHurdCreat64(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdMkostemp(p0, p1)")
private external fun wasmLibcUnixHurdMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixHurdMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdMkstemps(p0, p1)")
private external fun wasmLibcUnixHurdMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixHurdTmpfile64()")
private external fun wasmLibcUnixHurdTmpfile64(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPopen(p0, p1)")
private external fun wasmLibcUnixHurdPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon) => addon.libcUnixHurdGetdtablesize()")
private external fun wasmLibcUnixHurdGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdCloseRange(p0, p1, p2)")
private external fun wasmLibcUnixHurdCloseRange(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixHurdGetpt()")
private external fun wasmLibcUnixHurdGetpt(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixHurdPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdLoginTty(p0)")
private external fun wasmLibcUnixHurdLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdCtermid(p0)")
private external fun wasmLibcUnixHurdCtermid(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHurdClearenv()")
private external fun wasmLibcUnixHurdClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdExecveat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdExecveat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixHurdExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdFexecve(p0, p1, p2)")
private external fun wasmLibcUnixHurdFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdDaemon(p0, p1)")
private external fun wasmLibcUnixHurdDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHurdPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHurdPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHurdPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHurdPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixHurdPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixHurdPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnFileActionsAddchdirNp(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAddchdirNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnFileActionsAddfchdirNp(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAddfchdirNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnFileActionsAddclosefromNp(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAddclosefromNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(p0, p1)")
private external fun wasmLibcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixHurdShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdShmUnlink(p0)")
private external fun wasmLibcUnixHurdShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdEuidaccess(p0, p1)")
private external fun wasmLibcUnixHurdEuidaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdEaccess(p0, p1)")
private external fun wasmLibcUnixHurdEaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStat(p0, p1)")
private external fun wasmLibcUnixHurdStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStat64(p0, p1)")
private external fun wasmLibcUnixHurdStat64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdReaddir(p0)")
private external fun wasmLibcUnixHurdReaddir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdReaddir64(p0)")
private external fun wasmLibcUnixHurdReaddir64(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdReaddirR(p0, p1, p2)")
private external fun wasmLibcUnixHurdReaddirR(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdReaddir64R(p0, p1, p2)")
private external fun wasmLibcUnixHurdReaddir64R(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSeekdir(p0, p1)")
private external fun wasmLibcUnixHurdSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixHurdTelldir(p0)")
private external fun wasmLibcUnixHurdTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdDirfd(p0)")
private external fun wasmLibcUnixHurdDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixHurdStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixHurdErrnoLocation()")
private external fun wasmLibcUnixHurdErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHurdMmap64(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHurdMmap64(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixHurdMremap(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixHurdMremap(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: Int, p5: String, p6: String, p7: String, p8: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMprotect(p0, p1, p2)")
private external fun wasmLibcUnixHurdMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMsync(p0, p1, p2)")
private external fun wasmLibcUnixHurdMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixHurdSync()")
private external fun wasmLibcUnixHurdSync(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixHurdSyncfs(p0)")
private external fun wasmLibcUnixHurdSyncfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdFdatasync(p0)")
private external fun wasmLibcUnixHurdFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdFallocate64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdFallocate64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixHurdPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPosixFallocate64(p0, p1, p2)")
private external fun wasmLibcUnixHurdPosixFallocate64(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdPosixFadvise64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdPosixFadvise64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMadvise(p0, p1, p2)")
private external fun wasmLibcUnixHurdMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixHurdPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGetrlimit(p0, p1)")
private external fun wasmLibcUnixHurdGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGetrlimit64(p0, p1)")
private external fun wasmLibcUnixHurdGetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSetrlimit(p0, p1)")
private external fun wasmLibcUnixHurdSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdSetrlimit64(p0, p1)")
private external fun wasmLibcUnixHurdSetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGetpriority(p0, p1)")
private external fun wasmLibcUnixHurdGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixHurdSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixHurdGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGetentropy(p0, p1)")
private external fun wasmLibcUnixHurdGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdMemrchr(p0, p1, p2)")
private external fun wasmLibcUnixHurdMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdStrchrnul(p0, p1)")
private external fun wasmLibcUnixHurdStrchrnul(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixHurdAbs(p0)")
private external fun wasmLibcUnixHurdAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdLabs(p0)")
private external fun wasmLibcUnixHurdLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHurdRand()")
private external fun wasmLibcUnixHurdRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixHurdSrand(p0)")
private external fun wasmLibcUnixHurdSrand(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcUnixHurdDrand48()")
private external fun wasmLibcUnixHurdDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcUnixHurdErand48(p0)")
private external fun wasmLibcUnixHurdErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon) => addon.libcUnixHurdLrand48()")
private external fun wasmLibcUnixHurdLrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHurdNrand48(p0)")
private external fun wasmLibcUnixHurdNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHurdMrand48()")
private external fun wasmLibcUnixHurdMrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHurdJrand48(p0)")
private external fun wasmLibcUnixHurdJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdSrand48(p0)")
private external fun wasmLibcUnixHurdSrand48(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHurdSeed48(p0)")
private external fun wasmLibcUnixHurdSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdLcong48(p0)")
private external fun wasmLibcUnixHurdLcong48(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdQsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdQsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0) => addon.libcUnixHurdBrk(p0)")
private external fun wasmLibcUnixHurdBrk(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdSbrk(p0)")
private external fun wasmLibcUnixHurdSbrk(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdMemalign(p0, p1)")
private external fun wasmLibcUnixHurdMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdMallopt(p0, p1)")
private external fun wasmLibcUnixHurdMallopt(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdMallinfo(p0)")
private external fun wasmLibcUnixHurdMallinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHurdMallinfo2(p0)")
private external fun wasmLibcUnixHurdMallinfo2(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixHurdMallocInfo(p0, p1)")
private external fun wasmLibcUnixHurdMallocInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdMallocUsableSize(p0)")
private external fun wasmLibcUnixHurdMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdMallocTrim(p0)")
private external fun wasmLibcUnixHurdMallocTrim(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdIconvOpen(p0, p1)")
private external fun wasmLibcUnixHurdIconvOpen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdIconv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdIconv(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdIconvClose(p0)")
private external fun wasmLibcUnixHurdIconvClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdGetoptLong(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdGetoptLong(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdBacktrace(p0, p1)")
private external fun wasmLibcUnixHurdBacktrace(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdReboot(p0)")
private external fun wasmLibcUnixHurdReboot(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdGetloadavg(p0, p1)")
private external fun wasmLibcUnixHurdGetloadavg(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdRegfree(p0)")
private external fun wasmLibcUnixHurdRegfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdGlobfree(p0)")
private external fun wasmLibcUnixHurdGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGlob64(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGlob64(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdGlobfree64(p0)")
private external fun wasmLibcUnixHurdGlobfree64(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdGetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdGetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdLgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdLgetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdFgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdFgetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdSetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdSetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdLsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdLsetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHurdFsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHurdFsetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdListxattr(p0, p1, p2)")
private external fun wasmLibcUnixHurdListxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdLlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixHurdLlistxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdFlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixHurdFlistxattr(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdRemovexattr(p0, p1)")
private external fun wasmLibcUnixHurdRemovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdLremovexattr(p0, p1)")
private external fun wasmLibcUnixHurdLremovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHurdFremovexattr(p0, p1)")
private external fun wasmLibcUnixHurdFremovexattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHurdDirname(p0)")
private external fun wasmLibcUnixHurdDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdPosixBasename(p0)")
private external fun wasmLibcUnixHurdPosixBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdGnuBasename(p0)")
private external fun wasmLibcUnixHurdGnuBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdDlmopen(p0, p1, p2)")
private external fun wasmLibcUnixHurdDlmopen(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdDlinfo(p0, p1, p2)")
private external fun wasmLibcUnixHurdDlinfo(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHurdDladdr1(p0, p1, p2, p3)")
private external fun wasmLibcUnixHurdDladdr1(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHurdDuplocale(p0)")
private external fun wasmLibcUnixHurdDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdFreelocale(p0)")
private external fun wasmLibcUnixHurdFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHurdNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixHurdNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdUselocale(p0)")
private external fun wasmLibcUnixHurdUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHurdNlLanginfo(p0)")
private external fun wasmLibcUnixHurdNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdNlLanginfoL(p0, p1)")
private external fun wasmLibcUnixHurdNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHurdDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixHurdDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixHurdGnuGetLibcRelease()")
private external fun wasmLibcUnixHurdGnuGetLibcRelease(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHurdGnuGetLibcVersion()")
private external fun wasmLibcUnixHurdGnuGetLibcVersion(addon: JsAny?): String

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixHurdLutimes(unixHurdNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixHurdFutimes(unixHurdNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixHurdFutimens(unixHurdNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixHurdUtimensat(unixHurdNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun mkfifoat(fd: CInt, path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixHurdMkfifoat(unixHurdNapiAddon, fd.toInt(), path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixHurdMknodat(unixHurdNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()).toCInt()

public actual fun libcCurrentSigrtmin(): CInt =
    wasmLibcUnixHurdLibcCurrentSigrtmin(unixHurdNapiAddon).toCInt()

public actual fun libcCurrentSigrtmax(): CInt =
    wasmLibcUnixHurdLibcCurrentSigrtmax(unixHurdNapiAddon).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasmLibcUnixHurdWait4(unixHurdNapiAddon, pid.toInt(), status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixHurdWaitid(unixHurdNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixHurdSigwait(unixHurdNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixHurdSigsuspend(unixHurdNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixHurdSigtimedwait(unixHurdNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixHurdSigwaitinfo(unixHurdNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixHurdSigaltstack(unixHurdNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHurdIoctl(unixHurdNapiAddon, fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixHurdPipe2(unixHurdNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasmLibcUnixHurdDup3(unixHurdNapiAddon, oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    wasmLibcUnixHurdPread64(unixHurdNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()).toLong().toCLong()

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    wasmLibcUnixHurdPwrite64(unixHurdNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toLong().toString()).toLong().toCLong()

public actual fun readv(fd: CInt, iovec: ConstPtr, count: CInt): SsizeT =
    wasmLibcUnixHurdReadv(unixHurdNapiAddon, fd.toInt(), iovec.rawAddress.toString(), count.toInt()).toLong().toCLong()

public actual fun writev(fd: CInt, iovec: ConstPtr, count: CInt): SsizeT =
    wasmLibcUnixHurdWritev(unixHurdNapiAddon, fd.toInt(), iovec.rawAddress.toString(), count.toInt()).toLong().toCLong()

public actual fun preadv(fd: CInt, iovec: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasmLibcUnixHurdPreadv(unixHurdNapiAddon, fd.toInt(), iovec.rawAddress.toString(), count.toInt(), offset.toLong().toString()).toLong().toCLong()

public actual fun pwritev(fd: CInt, iovec: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasmLibcUnixHurdPwritev(unixHurdNapiAddon, fd.toInt(), iovec.rawAddress.toString(), count.toInt(), offset.toLong().toString()).toLong().toCLong()

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixHurdPreadv64(unixHurdNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toCLong()

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixHurdPwritev64(unixHurdNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toCLong()

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcUnixHurdFreadUnlocked(unixHurdNapiAddon, buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixHurdAioRead(unixHurdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixHurdAioWrite(unixHurdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixHurdAioFsync(unixHurdNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixHurdAioError(unixHurdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixHurdAioReturn(unixHurdNapiAddon, aiocbp.rawAddress.toString()).toLong().toCLong()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixHurdAioSuspend(unixHurdNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixHurdAioCancel(unixHurdNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixHurdLioListio(unixHurdNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasmLibcUnixHurdMqOpen(unixHurdNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcUnixHurdMqClose(unixHurdNapiAddon, mqd.toInt()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixHurdMqUnlink(unixHurdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixHurdMqReceive(unixHurdNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toCLong()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixHurdMqTimedreceive(unixHurdNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toCLong()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixHurdMqSend(unixHurdNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixHurdMqTimedsend(unixHurdNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcUnixHurdMqGetattr(unixHurdNapiAddon, mqd.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcUnixHurdMqSetattr(unixHurdNapiAddon, mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    wasmLibcUnixHurdLseek64(unixHurdNapiAddon, fd.toInt(), offset.toLong().toString(), whence.toInt()).toLong().toCLong()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasmLibcUnixHurdLseek(unixHurdNapiAddon, fd.toInt(), offset.toLong().toString(), whence.toInt()).toLong().toCLong()

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcUnixHurdFgetpos64(unixHurdNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    wasmLibcUnixHurdFseeko64(unixHurdNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcUnixHurdFsetpos64(unixHurdNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    wasmLibcUnixHurdFtello64(unixHurdNapiAddon, stream.rawAddress.toString()).toLong().toCLong()

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    wasmLibcUnixHurdBind(unixHurdNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.toInt()).toCInt()

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasmLibcUnixHurdAccept4(unixHurdNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixHurdPpoll(unixHurdNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun recvmsg(fd: CInt, message: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixHurdRecvmsg(unixHurdNapiAddon, fd.toInt(), message.rawAddress.toString(), flags.toInt()).toLong().toCLong()

public actual fun sendmsg(fd: CInt, message: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixHurdSendmsg(unixHurdNapiAddon, fd.toInt(), message.rawAddress.toString(), flags.toInt()).toLong().toCLong()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixHurdRecvfrom(unixHurdNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toCLong()

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixHurdSendfile(unixHurdNapiAddon, outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()).toLong().toCLong()

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixHurdSendfile64(unixHurdNapiAddon, outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()).toLong().toCLong()

public actual fun shutdown(fd: CInt, how: CInt): CInt =
    wasmLibcUnixHurdShutdown(unixHurdNapiAddon, fd.toInt(), how.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixHurdSethostname(unixHurdNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixHurdGetdomainname(unixHurdNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixHurdSetdomainname(unixHurdNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixHurdIfNameindex(unixHurdNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixHurdIfFreenameindex(unixHurdNapiAddon, ptr.rawAddress.toString())
}

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixHurdGetnameinfo(unixHurdNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcUnixHurdGetifaddrs(unixHurdNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcUnixHurdFreeifaddrs(unixHurdNapiAddon, ifa.rawAddress.toString())
}

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixHurdUname(unixHurdNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun gethostid(): CLong =
    wasmLibcUnixHurdGethostid(unixHurdNapiAddon).toLong().toCLong()

public actual fun sethostid(hostid: CLong): CInt =
    wasmLibcUnixHurdSethostid(unixHurdNapiAddon, hostid.toLong().toString()).toCInt()

public actual fun setpwent() {
    wasmLibcUnixHurdSetpwent(unixHurdNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixHurdEndpwent(unixHurdNapiAddon)
}

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixHurdGetpwent(unixHurdNapiAddon).toLong())

public actual fun setgrent() {
    wasmLibcUnixHurdSetgrent(unixHurdNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixHurdEndgrent(unixHurdNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixHurdGetgrent(unixHurdNapiAddon).toLong())

public actual fun setspent() {
    wasmLibcUnixHurdSetspent(unixHurdNapiAddon)
}

public actual fun endspent() {
    wasmLibcUnixHurdEndspent(unixHurdNapiAddon)
}

public actual fun getspent(): MutPtr =
    MutPtr(wasmLibcUnixHurdGetspent(unixHurdNapiAddon).toLong())

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdGetspnam(unixHurdNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdGetpwentR(unixHurdNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdGetgrentR(unixHurdNapiAddon, grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdFgetpwentR(unixHurdNapiAddon, stream.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdFgetgrentR(unixHurdNapiAddon, stream.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    wasmLibcUnixHurdPutpwent(unixHurdNapiAddon, p.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    wasmLibcUnixHurdPutgrent(unixHurdNapiAddon, grp.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdGetpwnamR(unixHurdNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdGetpwuidR(unixHurdNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixHurdFgetspentR(unixHurdNapiAddon, fp.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixHurdSgetspentR(unixHurdNapiAddon, s.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixHurdGetspentR(unixHurdNapiAddon, spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun getspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixHurdGetspnamR(unixHurdNapiAddon, name.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasmLibcUnixHurdGetmntentR(unixHurdNapiAddon, stream.rawAddress.toString(), mntbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()).toLong())

public actual fun utmpname(file: ConstPtr): CInt =
    wasmLibcUnixHurdUtmpname(unixHurdNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixHurdUtmpxname(unixHurdNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixHurdGetutxent(unixHurdNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdGetutxid(unixHurdNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdGetutxline(unixHurdNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdPututxline(unixHurdNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixHurdSetutxent(unixHurdNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixHurdEndutxent(unixHurdNapiAddon)
}

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasmLibcUnixHurdGetresuid(unixHurdNapiAddon, ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasmLibcUnixHurdGetresgid(unixHurdNapiAddon, rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasmLibcUnixHurdSetresuid(unixHurdNapiAddon, ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasmLibcUnixHurdSetresgid(unixHurdNapiAddon, rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasmLibcUnixHurdInitgroups(unixHurdNapiAddon, user.rawAddress.toString(), group.toInt()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixHurdGetgrgid(unixHurdNapiAddon, gid.toInt()).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdGetgrgidR(unixHurdNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdGetgrnam(unixHurdNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHurdGetgrnamR(unixHurdNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixHurdGetgrouplist(unixHurdNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    wasmLibcUnixHurdSetgroups(unixHurdNapiAddon, ngroups.toLong().toString(), ptr.rawAddress.toString()).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    wasmLibcUnixHurdAcct(unixHurdNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdSetmntent(unixHurdNapiAddon, filename.rawAddress.toString(), ty.rawAddress.toString()).toLong())

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdGetmntent(unixHurdNapiAddon, stream.rawAddress.toString()).toLong())

public actual fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    wasmLibcUnixHurdAddmntent(unixHurdNapiAddon, stream.rawAddress.toString(), mnt.rawAddress.toString()).toCInt()

public actual fun endmntent(streamp: MutPtr): CInt =
    wasmLibcUnixHurdEndmntent(unixHurdNapiAddon, streamp.rawAddress.toString()).toCInt()

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdHasmntopt(unixHurdNapiAddon, mnt.rawAddress.toString(), opt.rawAddress.toString()).toLong())

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixHurdPthreadCreate(unixHurdNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadKill(threadid: PthreadT, signo: CInt): CInt =
    wasmLibcUnixHurdPthreadKill(unixHurdNapiAddon, threadid.toLong().toString(), signo.toInt()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcUnixHurdPthreadCancel(unixHurdNapiAddon, thread.toLong().toString()).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    wasmLibcUnixHurdPthreadEqual(unixHurdNapiAddon, t1.toLong().toString(), t2.toLong().toString()).toCInt()

public actual fun pthreadGetattrNp(thr: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixHurdPthreadGetattrNp(unixHurdNapiAddon, thr.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixHurdPthreadAttrGetguardsize(unixHurdNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixHurdPthreadAttrSetguardsize(unixHurdNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixHurdPthreadAttrGetstack(unixHurdNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixHurdPthreadMutexattrGetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixHurdPthreadMutexattrSetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixHurdPthreadMutexTimedlock(unixHurdNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixHurdPthreadRwlockattrGetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixHurdPthreadRwlockattrSetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixHurdPthreadCondattrGetclock(unixHurdNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixHurdPthreadCondattrSetclock(unixHurdNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixHurdPthreadCondattrGetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixHurdPthreadCondattrSetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadOnce(control: MutPtr, routine: CFnPtr): CInt =
    wasmLibcUnixHurdPthreadOnce(unixHurdNapiAddon, control.rawAddress.toString(), routine.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasmLibcUnixHurdPthreadBarrierattrInit(unixHurdNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixHurdPthreadBarrierattrDestroy(unixHurdNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasmLibcUnixHurdPthreadBarrierattrGetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), shared.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasmLibcUnixHurdPthreadBarrierattrSetpshared(unixHurdNapiAddon, attr.rawAddress.toString(), shared.toInt()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasmLibcUnixHurdPthreadBarrierInit(unixHurdNapiAddon, barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasmLibcUnixHurdPthreadBarrierDestroy(unixHurdNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasmLibcUnixHurdPthreadBarrierWait(unixHurdNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixHurdPthreadSpinInit(unixHurdNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixHurdPthreadSpinDestroy(unixHurdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixHurdPthreadSpinLock(unixHurdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixHurdPthreadSpinTrylock(unixHurdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixHurdPthreadSpinUnlock(unixHurdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixHurdPthreadAtfork(unixHurdNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadSigmask(how: CInt, newmask: ConstPtr, oldmask: MutPtr): CInt =
    wasmLibcUnixHurdPthreadSigmask(unixHurdNapiAddon, how.toInt(), newmask.rawAddress.toString(), oldmask.rawAddress.toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixHurdSchedGetparam(unixHurdNapiAddon, pid.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixHurdSchedSetparam(unixHurdNapiAddon, pid.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixHurdSchedGetscheduler(unixHurdNapiAddon, pid.toInt()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixHurdSchedSetscheduler(unixHurdNapiAddon, pid.toInt(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixHurdPthreadGetschedparam(unixHurdNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixHurdPthreadSetschedparam(unixHurdNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasmLibcUnixHurdPthreadGetcpuclockid(unixHurdNapiAddon, thread.toLong().toString(), clkId.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixHurdSemInit(unixHurdNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixHurdSemDestroy(unixHurdNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixHurdSemTimedwait(unixHurdNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixHurdSemGetvalue(unixHurdNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    wasmLibcUnixHurdClockGetres(unixHurdNapiAddon, clockId.toInt(), res.rawAddress.toString()).toCInt()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixHurdClockGettime(unixHurdNapiAddon, clockId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixHurdClockSettime(unixHurdNapiAddon, clockId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixHurdClockGetcpuclockid(unixHurdNapiAddon, pid.toInt(), clkId.rawAddress.toString()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixHurdClockNanosleep(unixHurdNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixHurdGettimeofday(unixHurdNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixHurdSettimeofday(unixHurdNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdAsctimeR(unixHurdNapiAddon, tm.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdCtimeR(unixHurdNapiAddon, timep.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasmLibcUnixHurdStrftime(unixHurdNapiAddon, s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toULong().toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdStrptime(unixHurdNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toLong())

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixHurdTimerCreate(unixHurdNapiAddon, clockid.toInt(), sevp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixHurdTimerDelete(unixHurdNapiAddon, timerid.toLong().toString()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixHurdTimerGetoverrun(unixHurdNapiAddon, timerid.toLong().toString()).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasmLibcUnixHurdTimerGettime(unixHurdNapiAddon, timerid.toLong().toString(), currValue.rawAddress.toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixHurdTimerSettime(unixHurdNapiAddon, timerid.toLong().toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun fstat(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHurdFstat(unixHurdNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstat64(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHurdFstat64(unixHurdNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatat(fd: CInt, file: ConstPtr, buf: MutPtr, flag: CInt): CInt =
    wasmLibcUnixHurdFstatat(unixHurdNapiAddon, fd.toInt(), file.rawAddress.toString(), buf.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun fstatat64(fd: CInt, file: ConstPtr, buf: MutPtr, flag: CInt): CInt =
    wasmLibcUnixHurdFstatat64(unixHurdNapiAddon, fd.toInt(), file.rawAddress.toString(), buf.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    wasmLibcUnixHurdStatx(unixHurdNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), mask.toInt(), statxbuf.rawAddress.toString()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasmLibcUnixHurdFtruncate(unixHurdNapiAddon, fd.toInt(), length.toLong().toString()).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    wasmLibcUnixHurdFtruncate64(unixHurdNapiAddon, fd.toInt(), length.toLong().toString()).toCInt()

public actual fun truncate64(file: ConstPtr, length: Off64T): CInt =
    wasmLibcUnixHurdTruncate64(unixHurdNapiAddon, file.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun lstat(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdLstat(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun lstat64(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdLstat64(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdStatfs(unixHurdNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun statfs64(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdStatfs64(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHurdFstatfs(unixHurdNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs64(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHurdFstatfs64(unixHurdNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun statvfs(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdStatvfs(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun statvfs64(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdStatvfs64(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatvfs(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHurdFstatvfs(unixHurdNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatvfs64(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHurdFstatvfs64(unixHurdNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun open(file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHurdOpen(unixHurdNapiAddon, file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun open64(file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHurdOpen64(unixHurdNapiAddon, file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun openat(fd: CInt, file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHurdOpenat(unixHurdNapiAddon, fd.toInt(), file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun openat64(fd: CInt, file: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHurdOpenat64(unixHurdNapiAddon, fd.toInt(), file.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdFopen64(unixHurdNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdFreopen64(unixHurdNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixHurdCreat64(unixHurdNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixHurdMkostemp(unixHurdNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixHurdMkostemps(unixHurdNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixHurdMkstemps(unixHurdNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun tmpfile64(): MutPtr =
    MutPtr(wasmLibcUnixHurdTmpfile64(unixHurdNapiAddon).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdPopen(unixHurdNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun getdtablesize(): CInt =
    wasmLibcUnixHurdGetdtablesize(unixHurdNapiAddon).toCInt()

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    wasmLibcUnixHurdCloseRange(unixHurdNapiAddon, first.toInt(), last.toInt(), flags.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasmLibcUnixHurdOpenpty(unixHurdNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasmLibcUnixHurdForkpty(unixHurdNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun getpt(): CInt =
    wasmLibcUnixHurdGetpt(unixHurdNapiAddon).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixHurdPtsnameR(unixHurdNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixHurdLoginTty(unixHurdNapiAddon, fd.toInt()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdCtermid(unixHurdNapiAddon, s.rawAddress.toString()).toLong())

public actual fun clearenv(): CInt =
    wasmLibcUnixHurdClearenv(unixHurdNapiAddon).toCInt()

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixHurdExecveat(unixHurdNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixHurdExecvpe(unixHurdNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixHurdFexecve(unixHurdNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixHurdDaemon(unixHurdNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixHurdPosixSpawn(unixHurdNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixHurdPosixSpawnp(unixHurdNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrInit(unixHurdNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrDestroy(unixHurdNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrGetsigdefault(unixHurdNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrSetsigdefault(unixHurdNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrGetsigmask(unixHurdNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrSetsigmask(unixHurdNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrGetflags(unixHurdNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixHurdPosixSpawnattrSetflags(unixHurdNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrGetpgroup(unixHurdNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixHurdPosixSpawnattrSetpgroup(unixHurdNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrGetschedpolicy(unixHurdNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixHurdPosixSpawnattrSetschedpolicy(unixHurdNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrGetschedparam(unixHurdNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixHurdPosixSpawnattrSetschedparam(unixHurdNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsInit(unixHurdNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsDestroy(unixHurdNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAddopen(unixHurdNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAddclose(unixHurdNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAdddup2(unixHurdNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAddchdirNp(unixHurdNapiAddon, actions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAddfchdirNp(unixHurdNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAddclosefromNp(unixHurdNapiAddon, actions.rawAddress.toString(), from.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    wasmLibcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(unixHurdNapiAddon, actions.rawAddress.toString(), tcfd.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixHurdShmOpen(unixHurdNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixHurdShmUnlink(unixHurdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixHurdEuidaccess(unixHurdNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixHurdEaccess(unixHurdNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixHurdFaccessat(unixHurdNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun stat(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdStat(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun stat64(file: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixHurdStat64(unixHurdNapiAddon, file.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun readdir(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdReaddir(unixHurdNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdReaddir64(unixHurdNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasmLibcUnixHurdReaddirR(unixHurdNapiAddon, dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()).toCInt()

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasmLibcUnixHurdReaddir64R(unixHurdNapiAddon, dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixHurdSeekdir(unixHurdNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixHurdTelldir(unixHurdNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixHurdDirfd(unixHurdNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixHurdStrerrorR(unixHurdNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcUnixHurdErrnoLocation(unixHurdNapiAddon).toLong())

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(wasmLibcUnixHurdMmap64(unixHurdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong().toString()).toLong())

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixHurdMremap(unixHurdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), newLen.toLong().toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixHurdMprotect(unixHurdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixHurdMsync(unixHurdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun sync() {
    wasmLibcUnixHurdSync(unixHurdNapiAddon)
}

public actual fun syncfs(fd: CInt): CInt =
    wasmLibcUnixHurdSyncfs(unixHurdNapiAddon, fd.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixHurdFdatasync(unixHurdNapiAddon, fd.toInt()).toCInt()

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixHurdFallocate64(unixHurdNapiAddon, fd.toInt(), mode.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixHurdPosixFallocate(unixHurdNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixHurdPosixFallocate64(unixHurdNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcUnixHurdPosixFadvise(unixHurdNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    wasmLibcUnixHurdPosixFadvise64(unixHurdNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixHurdMadvise(unixHurdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixHurdPosixMadvise(unixHurdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixHurdGetrlimit(unixHurdNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasmLibcUnixHurdGetrlimit64(unixHurdNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixHurdSetrlimit(unixHurdNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasmLibcUnixHurdSetrlimit64(unixHurdNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getpriority(which: PriorityWhich, who: IdT): CInt =
    wasmLibcUnixHurdGetpriority(unixHurdNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: PriorityWhich, who: IdT, prio: CInt): CInt =
    wasmLibcUnixHurdSetpriority(unixHurdNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getrandom(buffer: MutPtr, length: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixHurdGetrandom(unixHurdNapiAddon, buffer.rawAddress.toString(), length.toLong().toString(), flags.toInt()).toLong().toCLong()

public actual fun getentropy(buffer: MutPtr, length: SizeT): CInt =
    wasmLibcUnixHurdGetentropy(unixHurdNapiAddon, buffer.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHurdMemrchr(unixHurdNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHurdMemmem(unixHurdNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcUnixHurdStrchrnul(unixHurdNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixHurdAbs(unixHurdNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixHurdLabs(unixHurdNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixHurdRand(unixHurdNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixHurdSrand(unixHurdNapiAddon, seed.toInt())
}

public actual fun drand48(): CDouble =
    wasmLibcUnixHurdDrand48(unixHurdNapiAddon).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    wasmLibcUnixHurdErand48(unixHurdNapiAddon, xseed.rawAddress.toString()).toCDouble()

public actual fun lrand48(): CLong =
    wasmLibcUnixHurdLrand48(unixHurdNapiAddon).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    wasmLibcUnixHurdNrand48(unixHurdNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun mrand48(): CLong =
    wasmLibcUnixHurdMrand48(unixHurdNapiAddon).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    wasmLibcUnixHurdJrand48(unixHurdNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    wasmLibcUnixHurdSrand48(unixHurdNapiAddon, seed.toLong().toString())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdSeed48(unixHurdNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun lcong48(p: MutPtr) {
    wasmLibcUnixHurdLcong48(unixHurdNapiAddon, p.rawAddress.toString())
}

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasmLibcUnixHurdQsortR(unixHurdNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun brk(addr: MutPtr): CInt =
    wasmLibcUnixHurdBrk(unixHurdNapiAddon, addr.rawAddress.toString()).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasmLibcUnixHurdSbrk(unixHurdNapiAddon, increment.toLong().toString()).toLong())

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHurdMemalign(unixHurdNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun mallopt(param: CInt, value: CInt): CInt =
    wasmLibcUnixHurdMallopt(unixHurdNapiAddon, param.toInt(), value.toInt()).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixHurdMallinfo(unixHurdNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallinfo2(): Mallinfo2 {
    val kmRetLayout = Mallinfo2.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixHurdMallinfo2(unixHurdNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    wasmLibcUnixHurdMallocInfo(unixHurdNapiAddon, options.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasmLibcUnixHurdMallocUsableSize(unixHurdNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun mallocTrim(pad: SizeT): CInt =
    wasmLibcUnixHurdMallocTrim(unixHurdNapiAddon, pad.toLong().toString()).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasmLibcUnixHurdIconvOpen(unixHurdNapiAddon, tocode.rawAddress.toString(), fromcode.rawAddress.toString()).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasmLibcUnixHurdIconv(unixHurdNapiAddon, cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    wasmLibcUnixHurdIconvClose(unixHurdNapiAddon, cd.rawAddress.toString()).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasmLibcUnixHurdGetoptLong(unixHurdNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()).toCInt()

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    wasmLibcUnixHurdBacktrace(unixHurdNapiAddon, buf.rawAddress.toString(), sz.toInt()).toCInt()

public actual fun reboot(howTo: CInt): CInt =
    wasmLibcUnixHurdReboot(unixHurdNapiAddon, howTo.toInt()).toCInt()

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixHurdGetloadavg(unixHurdNapiAddon, loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixHurdRegexec(unixHurdNapiAddon, preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixHurdRegerror(unixHurdNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixHurdRegfree(unixHurdNapiAddon, preg.rawAddress.toString())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixHurdGlob(unixHurdNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixHurdGlobfree(unixHurdNapiAddon, pglob.rawAddress.toString())
}

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixHurdGlob64(unixHurdNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree64(pglob: MutPtr) {
    wasmLibcUnixHurdGlobfree64(unixHurdNapiAddon, pglob.rawAddress.toString())
}

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixHurdGetxattr(unixHurdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toCLong()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixHurdLgetxattr(unixHurdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toCLong()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixHurdFgetxattr(unixHurdNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toCLong()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixHurdSetxattr(unixHurdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixHurdLsetxattr(unixHurdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixHurdFsetxattr(unixHurdNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixHurdListxattr(unixHurdNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toCLong()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixHurdLlistxattr(unixHurdNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toCLong()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixHurdFlistxattr(unixHurdNapiAddon, filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()).toLong().toCLong()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixHurdRemovexattr(unixHurdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixHurdLremovexattr(unixHurdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    wasmLibcUnixHurdFremovexattr(unixHurdNapiAddon, filedes.toInt(), name.rawAddress.toString()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdDirname(unixHurdNapiAddon, path.rawAddress.toString()).toLong())

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdPosixBasename(unixHurdNapiAddon, path.rawAddress.toString()).toLong())

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHurdGnuBasename(unixHurdNapiAddon, path.rawAddress.toString()).toLong())

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasmLibcUnixHurdDlmopen(unixHurdNapiAddon, lmid.toLong().toString(), filename.rawAddress.toString(), flag.toInt()).toLong())

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    wasmLibcUnixHurdDlinfo(unixHurdNapiAddon, handle.rawAddress.toString(), request.toInt(), info.rawAddress.toString()).toCInt()

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    wasmLibcUnixHurdDladdr1(unixHurdNapiAddon, addr.rawAddress.toString(), info.rawAddress.toString(), extraInfo.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixHurdDuplocale(unixHurdNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixHurdFreelocale(unixHurdNapiAddon, loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixHurdNewlocale(unixHurdNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixHurdUselocale(unixHurdNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixHurdNlLanginfo(unixHurdNapiAddon, item.toInt()).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixHurdNlLanginfoL(unixHurdNapiAddon, item.toInt(), locale.rawAddress.toString()).toLong())

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixHurdDlIteratePhdr(unixHurdNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr(wasmLibcUnixHurdGnuGetLibcRelease(unixHurdNapiAddon).toLong())

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr(wasmLibcUnixHurdGnuGetLibcVersion(unixHurdNapiAddon).toLong())
