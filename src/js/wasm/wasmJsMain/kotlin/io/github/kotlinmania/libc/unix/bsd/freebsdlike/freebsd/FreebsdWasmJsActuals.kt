@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.KeyT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.DevT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdFreebsdlikeFreebsdNapiAddon(): JsAny?

private val unixBsdFreebsdlikeFreebsdNapiAddon: JsAny? = loadUnixBsdFreebsdlikeFreebsdNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdFhlink(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFhlink(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdFhlinkat(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFhlinkat(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdFhreadlink(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFhreadlink(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdGetfhat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetfhat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdError()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdError(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdAioCancel(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdAioError(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdAioFsync(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdAioRead(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdAioReadv(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioReadv(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdAioReturn(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdAioWrite(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdAioWritev(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioWritev(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdCopyFileRange(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCopyFileRange(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdDevnameR(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevnameR(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrGetFd(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrGetFd(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrGetFile(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrGetFile(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrGetLink(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrGetLink(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrListFd(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrListFd(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrListFile(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrListFile(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrListLink(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrListLink(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrSetFd(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrSetFd(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrSetFile(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrSetFile(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrSetLink(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrSetLink(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdFspacectl(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFspacectl(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdJail(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdJail(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdJailAttach(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdJailAttach(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdJailRemove(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdJailRemove(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdJailGet(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdJailGet(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdJailSet(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdJailSet(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdGetutxuser(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetutxuser(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdSetutxdb(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSetutxdb(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMqGetfdNp(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMqGetfdNp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdWaitid(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdPtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdFtok(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFtok(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdShmget(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdShmget(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdShmat(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdShmdt(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdShmctl(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSemget(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSemget(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixBsdFreebsdlikeFreebsdSemctl(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSemctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSemop(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSemop(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdMsgctl(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMsgctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdMsgget(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMsgget(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdMsgsnd(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMsgsnd(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdCfmakesane(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCfmakesane(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdPdfork(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPdfork(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdPdgetpid(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPdgetpid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdPdkill(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPdkill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdRtprioThread(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdRtprioThread(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdUuidgen(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdUuidgen(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdThrKill(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdThrKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdThrKill2(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdThrKill2(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdThrSelf(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdThrSelf(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdSchedGetcpu()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSchedGetcpu(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdStatfs(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdFstatfs(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdDup3(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdXuname(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdXuname(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdFhopen(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFhopen(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdFhstat(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFhstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdFhstatfs(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFhstatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdGetfh(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetfh(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdLgetfh(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdLgetfh(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdGetfsstat(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetfsstat(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdGetmntinfo(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetmntinfo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdMount(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMount(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdNmount(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdNmount(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdSetproctitle(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSetproctitle(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdRfork(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdRfork(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdCpuset(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCpuset(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdCpusetGetid(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCpusetGetid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdCpusetSetid(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCpusetSetid(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdCapEnter()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapEnter(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdCapGetmode(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapGetmode(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsInit(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsInit(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsGet(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsGet(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsSet(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsSet(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsClear(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsClear(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Boolean

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(addon: JsAny?, p0: String): Boolean

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsLimit(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsLimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsMerge(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsMerge(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsRemove(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsRemove(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdCapRightsContains(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsContains(addon: JsAny?, p0: String, p1: String): Boolean

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdCapSandboxed()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCapSandboxed(addon: JsAny?): Boolean

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFfs(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFfsl(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFfsl(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFfsll(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFfsll(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFls(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFls(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFlsl(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFlsl(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFlsll(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFlsll(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdMallctl(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMallctl(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdMallctlnametomib(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMallctlnametomib(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdMallctlbymib(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMallctlbymib(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdMallocx(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMallocx(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdRallocx(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdRallocx(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdXallocx(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdXallocx(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdSallocx(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSallocx(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdDallocx(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDallocx(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSdallocx(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSdallocx(addon: JsAny?, p0: String, p1: String, p2: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdNallocx(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdNallocx(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcctl(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdGetpagesize()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetpagesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdGetpagesizes(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetpagesizes(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdStrchrnul(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdStrchrnul(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdShmRename(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdShmRename(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdMemfdCreate(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemfdCreate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdSetaudit(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSetaudit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdEventfd(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdEventfd(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdEventfdRead(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdEventfdRead(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdEventfdWrite(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdEventfdWrite(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdFdatasync(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdElfAuxInfo(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdElfAuxInfo(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdSetproctitleFast(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSetproctitleFast(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdUmtxOp(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdUmtxOp(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdSctpPeeloff(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpPeeloff(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdSctpBindx(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpBindx(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdSctpConnectx(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpConnectx(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdSctpOptInfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpOptInfo(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixBsdFreebsdlikeFreebsdSctpSendv(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpSendv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String, p6: Int, p7: Int, p8: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixBsdFreebsdlikeFreebsdSctpRecvv(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdSctpRecvv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String, p7: String, p8: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdTimerfdCreate(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerfdCreate(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdTimerfdGettime(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerfdGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdTimerfdSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerfdSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdClosefrom(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdClosefrom(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdCloseRange(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdCloseRange(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdKcmp(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKcmp(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdDlvsym(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDlvsym(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatStrerror(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatStrerror(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdMemstatGetName(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdMemstatGetName(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetargv(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetargv(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetcptime(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetcptime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetenvv(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetenvv(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGeterr(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGeterr(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetncpus(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetncpus(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdKvmNative(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmNative(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKvmNlist(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmNlist(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKvmNlist2(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmNlist2(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdKvmRead2(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKvmRead2(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdRealhostname(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdRealhostname(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdRealhostnameSa(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdRealhostnameSa(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdKldIsloaded(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKldIsloaded(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdKldLoad(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKldLoad(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdHexdump(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdHexdump(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeFreebsdHumanizeNumber(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdHumanizeNumber(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdFreebsdlikeFreebsdFlopen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFlopen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixBsdFreebsdlikeFreebsdFlopenat(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdFlopenat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdGetlocalbase()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdGetlocalbase(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdPidfileOpen(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPidfileOpen(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPidfileWrite(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPidfileWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPidfileClose(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPidfileClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPidfileRemove(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPidfileRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdPidfileFileno(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdPidfileFileno(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl()")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatClose(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatClose(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetargv(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetargv(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetumask(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetumask(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerCreate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdTimerDelete(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeFreebsdTimerGettime(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeFreebsdTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdTimerSettime(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdDevstatGetversion(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevstatGetversion(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13) => addon.libcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String, p6: Int, p7: String, p8: Int, p9: String, p10: Int, p11: Int, p12: Int, p13: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual fun fhlink(fhp: MutPtr, to: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFhlink(unixBsdFreebsdlikeFreebsdNapiAddon, fhp.rawAddress.toString(), to.rawAddress.toString()).toCInt()

public actual fun fhlinkat(fhp: MutPtr, tofd: CInt, to: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFhlinkat(unixBsdFreebsdlikeFreebsdNapiAddon, fhp.rawAddress.toString(), tofd.toInt(), to.rawAddress.toString()).toCInt()

public actual fun fhreadlink(fhp: MutPtr, buf: MutPtr, bufsize: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFhreadlink(unixBsdFreebsdlikeFreebsdNapiAddon, fhp.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toLong().toString()).toCInt()

public actual fun getfhat(fd: CInt, path: MutPtr, fhp: MutPtr, flag: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdGetfhat(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), path.rawAddress.toString(), fhp.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun error(): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdError(unixBsdFreebsdlikeFreebsdNapiAddon).toLong())

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioCancel(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioError(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioFsync(unixBsdFreebsdlikeFreebsdNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioRead(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReadv(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioReadv(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioReturn(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioSuspend(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioWrite(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioWritev(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioWritev(unixBsdFreebsdlikeFreebsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun copyFileRange(infd: CInt, inoffp: MutPtr, outfd: CInt, outoffp: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdCopyFileRange(unixBsdFreebsdlikeFreebsdNapiAddon, infd.toInt(), inoffp.rawAddress.toString(), outfd.toInt(), outoffp.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdDevnameR(unixBsdFreebsdlikeFreebsdNapiAddon, dev.toInt(), mode.toInt(), buf.rawAddress.toString(), len.toInt()).toLong())

public actual fun extattrDeleteFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString()).toCInt()

public actual fun extattrDeleteFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()).toCInt()

public actual fun extattrDeleteLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()).toCInt()

public actual fun extattrGetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrGetFd(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrGetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrGetFile(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrGetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrGetLink(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrListFd(fd: CInt, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrListFd(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrListFile(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrListFile(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrListLink(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrListLink(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrSetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrSetFd(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrSetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrSetFile(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrSetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrSetLink(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun fspacectl(fd: CInt, cmd: CInt, rqsr: ConstPtr, flags: CInt, rmsr: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFspacectl(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), cmd.toInt(), rqsr.rawAddress.toString(), flags.toInt(), rmsr.rawAddress.toString()).toCInt()

public actual fun jail(jail: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdJail(unixBsdFreebsdlikeFreebsdNapiAddon, jail.rawAddress.toString()).toCInt()

public actual fun jailAttach(jid: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdJailAttach(unixBsdFreebsdlikeFreebsdNapiAddon, jid.toInt()).toCInt()

public actual fun jailRemove(jid: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdJailRemove(unixBsdFreebsdlikeFreebsdNapiAddon, jid.toInt()).toCInt()

public actual fun jailGet(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdJailGet(unixBsdFreebsdlikeFreebsdNapiAddon, iov.rawAddress.toString(), niov.toInt(), flags.toInt()).toCInt()

public actual fun jailSet(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdJailSet(unixBsdFreebsdlikeFreebsdNapiAddon, iov.rawAddress.toString(), niov.toInt(), flags.toInt()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdLioListio(unixBsdFreebsdlikeFreebsdNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun getutxuser(user: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdGetutxuser(unixBsdFreebsdlikeFreebsdNapiAddon, user.rawAddress.toString()).toLong())

public actual fun setutxdb(type: CInt, file: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSetutxdb(unixBsdFreebsdlikeFreebsdNapiAddon, type.toInt(), file.rawAddress.toString()).toCInt()

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(unixBsdFreebsdlikeFreebsdNapiAddon, iocbp.rawAddress.toString(), timeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqGetfdNp(mqd: MqdT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMqGetfdNp(unixBsdFreebsdlikeFreebsdNapiAddon, mqd.rawAddress.toString()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdWaitid(unixBsdFreebsdlikeFreebsdNapiAddon, idtype.toInt(), id.toString(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPtsnameR(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasmLibcUnixBsdFreebsdlikeFreebsdFtok(unixBsdFreebsdlikeFreebsdNapiAddon, pathname.rawAddress.toString(), projId.toInt()).toLong().toCLong()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdShmget(unixBsdFreebsdlikeFreebsdNapiAddon, key.toLong().toString(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdShmat(unixBsdFreebsdlikeFreebsdNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdShmdt(unixBsdFreebsdlikeFreebsdNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdShmctl(unixBsdFreebsdlikeFreebsdNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSemget(unixBsdFreebsdlikeFreebsdNapiAddon, key.toLong().toString(), nsems.toInt(), semflg.toInt()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSemctl(unixBsdFreebsdlikeFreebsdNapiAddon, semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSemop(unixBsdFreebsdlikeFreebsdNapiAddon, semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()).toCInt()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMsgctl(unixBsdFreebsdlikeFreebsdNapiAddon, msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMsgget(unixBsdFreebsdlikeFreebsdNapiAddon, key.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMsgsnd(unixBsdFreebsdlikeFreebsdNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun cfmakesane(termios: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdCfmakesane(unixBsdFreebsdlikeFreebsdNapiAddon, termios.rawAddress.toString())
}

public actual fun pdfork(fdp: MutPtr, flags: CInt): PidT =
    wasmLibcUnixBsdFreebsdlikeFreebsdPdfork(unixBsdFreebsdlikeFreebsdNapiAddon, fdp.rawAddress.toString(), flags.toInt())

public actual fun pdgetpid(fd: CInt, pidp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPdgetpid(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), pidp.rawAddress.toString()).toCInt()

public actual fun pdkill(fd: CInt, signum: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPdkill(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), signum.toInt()).toCInt()

public actual fun rtprioThread(function: CInt, lwpid: LwpidT, rtp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdRtprioThread(unixBsdFreebsdlikeFreebsdNapiAddon, function.toInt(), lwpid, rtp.rawAddress.toString()).toCInt()

public actual fun uuidgen(store: MutPtr, count: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdUuidgen(unixBsdFreebsdlikeFreebsdNapiAddon, store.rawAddress.toString(), count.toInt()).toCInt()

public actual fun thrKill(id: CLong, sig: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdThrKill(unixBsdFreebsdlikeFreebsdNapiAddon, id.toLong().toString(), sig.toInt()).toCInt()

public actual fun thrKill2(pid: PidT, id: CLong, sig: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdThrKill2(unixBsdFreebsdlikeFreebsdNapiAddon, pid, id.toLong().toString(), sig.toInt()).toCInt()

public actual fun thrSelf(tid: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdThrSelf(unixBsdFreebsdlikeFreebsdNapiAddon, tid.rawAddress.toString()).toCInt()

public actual fun pthreadGetthreadidNp(): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp(unixBsdFreebsdlikeFreebsdNapiAddon).toCInt()

public actual fun pthreadGetaffinityNp(td: PthreadT, cpusetsize: SizeT, cpusetp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(unixBsdFreebsdlikeFreebsdNapiAddon, td.toLong().toString(), cpusetsize.toLong().toString(), cpusetp.rawAddress.toString()).toCInt()

public actual fun pthreadSetaffinityNp(td: PthreadT, cpusetsize: SizeT, cpusetp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(unixBsdFreebsdlikeFreebsdNapiAddon, td.toLong().toString(), cpusetsize.toLong().toString(), cpusetp.rawAddress.toString()).toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsz: SizeT, cpuset: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(unixBsdFreebsdlikeFreebsdNapiAddon, pid, cpusetsz.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsz: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(unixBsdFreebsdlikeFreebsdNapiAddon, pid, cpusetsz.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun schedGetcpu(): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSchedGetcpu(unixBsdFreebsdlikeFreebsdNapiAddon).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(unixBsdFreebsdlikeFreebsdNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: MutPtr, robust: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(unixBsdFreebsdlikeFreebsdNapiAddon, attr.rawAddress.toString(), robust.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(unixBsdFreebsdlikeFreebsdNapiAddon, attr.rawAddress.toString(), robust.toInt()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(unixBsdFreebsdlikeFreebsdNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(unixBsdFreebsdlikeFreebsdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(unixBsdFreebsdlikeFreebsdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(unixBsdFreebsdlikeFreebsdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(unixBsdFreebsdlikeFreebsdNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(unixBsdFreebsdlikeFreebsdNapiAddon, thread.toLong().toString(), retval.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdStatfs(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFstatfs(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdDup3(unixBsdFreebsdlikeFreebsdNapiAddon, src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun xuname(nmln: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdXuname(unixBsdFreebsdlikeFreebsdNapiAddon, nmln.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: SizeT, flags: CInt): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdSendmmsg(unixBsdFreebsdlikeFreebsdNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: SizeT, flags: CInt, timeout: ConstPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdRecvmmsg(unixBsdFreebsdlikeFreebsdNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toLong().toString(), flags.toInt(), timeout.rawAddress.toString()).toLong().toIsize()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemmem(unixBsdFreebsdlikeFreebsdNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun fhopen(fhp: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFhopen(unixBsdFreebsdlikeFreebsdNapiAddon, fhp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun fhstat(fhp: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFhstat(unixBsdFreebsdlikeFreebsdNapiAddon, fhp.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fhstatfs(fhp: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFhstatfs(unixBsdFreebsdlikeFreebsdNapiAddon, fhp.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun getfh(path: ConstPtr, fhp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdGetfh(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), fhp.rawAddress.toString()).toCInt()

public actual fun lgetfh(path: ConstPtr, fhp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdLgetfh(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), fhp.rawAddress.toString()).toCInt()

public actual fun getfsstat(buf: MutPtr, bufsize: CLong, mode: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdGetfsstat(unixBsdFreebsdlikeFreebsdNapiAddon, buf.rawAddress.toString(), bufsize.toLong().toString(), mode.toInt()).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, mode: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdGetmntinfo(unixBsdFreebsdlikeFreebsdNapiAddon, mntbufp.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mount(type: ConstPtr, dir: ConstPtr, flags: CInt, data: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMount(unixBsdFreebsdlikeFreebsdNapiAddon, type.rawAddress.toString(), dir.rawAddress.toString(), flags.toInt(), data.rawAddress.toString()).toCInt()

public actual fun nmount(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdNmount(unixBsdFreebsdlikeFreebsdNapiAddon, iov.rawAddress.toString(), niov.toInt(), flags.toInt()).toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixBsdFreebsdlikeFreebsdSetproctitle(unixBsdFreebsdlikeFreebsdNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun rfork(flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdRfork(unixBsdFreebsdlikeFreebsdNapiAddon, flags.toInt()).toCInt()

public actual fun cpusetGetaffinity(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(unixBsdFreebsdlikeFreebsdNapiAddon, level.toInt(), which.toInt(), id.toString(), setsize.toLong().toString(), mask.rawAddress.toString()).toCInt()

public actual fun cpusetSetaffinity(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(unixBsdFreebsdlikeFreebsdNapiAddon, level.toInt(), which.toInt(), id.toString(), setsize.toLong().toString(), mask.rawAddress.toString()).toCInt()

public actual fun cpuset(setid: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCpuset(unixBsdFreebsdlikeFreebsdNapiAddon, setid.rawAddress.toString()).toCInt()

public actual fun cpusetGetid(level: CpulevelT, which: CpuwhichT, id: IdT, setid: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCpusetGetid(unixBsdFreebsdlikeFreebsdNapiAddon, level.toInt(), which.toInt(), id.toString(), setid.rawAddress.toString()).toCInt()

public actual fun cpusetSetid(which: CpuwhichT, id: IdT, setid: CpusetidT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCpusetSetid(unixBsdFreebsdlikeFreebsdNapiAddon, which.toInt(), id.toString(), setid.toInt()).toCInt()

public actual fun capEnter(): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapEnter(unixBsdFreebsdlikeFreebsdNapiAddon).toCInt()

public actual fun capGetmode(modep: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapGetmode(unixBsdFreebsdlikeFreebsdNapiAddon, modep.rawAddress.toString()).toCInt()

public actual fun capFcntlsGet(fd: CInt, fcntlrightsp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), fcntlrightsp.rawAddress.toString()).toCInt()

public actual fun capFcntlsLimit(fd: CInt, fcntlrights: kotlin.UInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), fcntlrights.toInt()).toCInt()

public actual fun capIoctlsGet(fd: CInt, cmds: MutPtr, maxcmds: Usize): Isize =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), cmds.rawAddress.toString(), maxcmds.toLong().toString()).toLong().toIsize()

public actual fun capIoctlsLimit(fd: CInt, cmds: ConstPtr, ncmds: Usize): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), cmds.rawAddress.toString(), ncmds.toLong().toString()).toCInt()

public actual fun capRightsInit(version: CInt, rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsInit(unixBsdFreebsdlikeFreebsdNapiAddon, version.toInt(), rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun capRightsGet(version: CInt, fd: CInt, rightsp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsGet(unixBsdFreebsdlikeFreebsdNapiAddon, version.toInt(), fd.toInt(), rightsp.rawAddress.toString()).toCInt()

public actual fun capRightsSet(rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsSet(unixBsdFreebsdlikeFreebsdNapiAddon, rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun capRightsClear(rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsClear(unixBsdFreebsdlikeFreebsdNapiAddon, rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun capRightsIsSet(rights: ConstPtr, vararg variadicArgs: Long): Boolean =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(unixBsdFreebsdlikeFreebsdNapiAddon, rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())

public actual fun capRightsIsValid(rights: ConstPtr): Boolean =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(unixBsdFreebsdlikeFreebsdNapiAddon, rights.rawAddress.toString())

public actual fun capRightsLimit(fd: CInt, rights: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsLimit(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), rights.rawAddress.toString()).toCInt()

public actual fun capRightsMerge(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsMerge(unixBsdFreebsdlikeFreebsdNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun capRightsRemove(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsRemove(unixBsdFreebsdlikeFreebsdNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString()).toLong())

public actual fun capRightsContains(big: ConstPtr, little: ConstPtr): Boolean =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapRightsContains(unixBsdFreebsdlikeFreebsdNapiAddon, big.rawAddress.toString(), little.rawAddress.toString())

public actual fun capSandboxed(): Boolean =
    wasmLibcUnixBsdFreebsdlikeFreebsdCapSandboxed(unixBsdFreebsdlikeFreebsdNapiAddon)

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdReallocarray(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun ffs(value: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFfs(unixBsdFreebsdlikeFreebsdNapiAddon, value.toInt()).toCInt()

public actual fun ffsl(value: CLong): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFfsl(unixBsdFreebsdlikeFreebsdNapiAddon, value.toLong().toString()).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFfsll(unixBsdFreebsdlikeFreebsdNapiAddon, value.toLong().toString()).toCInt()

public actual fun fls(value: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFls(unixBsdFreebsdlikeFreebsdNapiAddon, value.toInt()).toCInt()

public actual fun flsl(value: CLong): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFlsl(unixBsdFreebsdlikeFreebsdNapiAddon, value.toLong().toString()).toCInt()

public actual fun flsll(value: CLonglong): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFlsll(unixBsdFreebsdlikeFreebsdNapiAddon, value.toLong().toString()).toCInt()

public actual fun mallocStatsPrint(writeCb: CFnPtr, cbopaque: MutPtr, opt: ConstPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(unixBsdFreebsdlikeFreebsdNapiAddon, writeCb.rawAddress.toString(), cbopaque.rawAddress.toString(), opt.rawAddress.toString())
}

public actual fun mallctl(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMallctl(unixBsdFreebsdlikeFreebsdNapiAddon, name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun mallctlnametomib(name: ConstPtr, mibp: MutPtr, miplen: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMallctlnametomib(unixBsdFreebsdlikeFreebsdNapiAddon, name.rawAddress.toString(), mibp.rawAddress.toString(), miplen.rawAddress.toString()).toCInt()

public actual fun mallctlbymib(mib: ConstPtr, mible: SizeT, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMallctlbymib(unixBsdFreebsdlikeFreebsdNapiAddon, mib.rawAddress.toString(), mible.toLong().toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun mallocx(size: SizeT, flags: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMallocx(unixBsdFreebsdlikeFreebsdNapiAddon, size.toLong().toString(), flags.toInt()).toLong())

public actual fun rallocx(ptr: MutPtr, size: SizeT, flags: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdRallocx(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toLong())

public actual fun xallocx(ptr: MutPtr, size: SizeT, extra: SizeT, flags: CInt): SizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdXallocx(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), extra.toLong().toString(), flags.toInt()).toULong().toUsize()

public actual fun sallocx(ptr: ConstPtr, flags: CInt): SizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdSallocx(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), flags.toInt()).toULong().toUsize()

public actual fun dallocx(ptr: MutPtr, flags: CInt) {
    wasmLibcUnixBsdFreebsdlikeFreebsdDallocx(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), flags.toInt())
}

public actual fun sdallocx(ptr: MutPtr, size: SizeT, flags: CInt) {
    wasmLibcUnixBsdFreebsdlikeFreebsdSdallocx(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), flags.toInt())
}

public actual fun nallocx(size: SizeT, flags: CInt): SizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdNallocx(unixBsdFreebsdlikeFreebsdNapiAddon, size.toLong().toString(), flags.toInt()).toULong().toUsize()

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcctl(unixBsdFreebsdlikeFreebsdNapiAddon, idtype.toInt(), id.toString(), cmd.toInt(), data.rawAddress.toString()).toCInt()

public actual fun getpagesize(): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdGetpagesize(unixBsdFreebsdlikeFreebsdNapiAddon).toCInt()

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdGetpagesizes(unixBsdFreebsdlikeFreebsdNapiAddon, pagesize.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun clockGetcpuclockid2(arg1: IdT, arg2: CInt, arg3: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(unixBsdFreebsdlikeFreebsdNapiAddon, arg1.toString(), arg2.toInt(), arg3.rawAddress.toString()).toCInt()

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdStrchrnul(unixBsdFreebsdlikeFreebsdNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun shmCreateLargepage(path: ConstPtr, flags: CInt, psind: CInt, allocPolicy: CInt, mode: ModeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), flags.toInt(), psind.toInt(), allocPolicy.toInt(), mode.toInt()).toCInt()

public actual fun shmRename(pathFrom: ConstPtr, pathTo: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdShmRename(unixBsdFreebsdlikeFreebsdNapiAddon, pathFrom.rawAddress.toString(), pathTo.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMemfdCreate(unixBsdFreebsdlikeFreebsdNapiAddon, name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun setaudit(auditinfo: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSetaudit(unixBsdFreebsdlikeFreebsdNapiAddon, auditinfo.rawAddress.toString()).toCInt()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdEventfd(unixBsdFreebsdlikeFreebsdNapiAddon, initval.toInt(), flags.toInt()).toCInt()

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdEventfdRead(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), value.rawAddress.toString()).toCInt()

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdEventfdWrite(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), value.toLong().toString()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFdatasync(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt()).toCInt()

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdElfAuxInfo(unixBsdFreebsdlikeFreebsdNapiAddon, aux.toInt(), buf.rawAddress.toString(), buflen.toInt()).toCInt()

public actual fun setproctitleFast(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixBsdFreebsdlikeFreebsdSetproctitleFast(unixBsdFreebsdlikeFreebsdNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(unixBsdFreebsdlikeFreebsdNapiAddon, a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(unixBsdFreebsdlikeFreebsdNapiAddon, a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun umtxOp(obj: MutPtr, op: CInt, value: CUlong, uaddr: MutPtr, uaddr2: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdUmtxOp(unixBsdFreebsdlikeFreebsdNapiAddon, obj.rawAddress.toString(), op.toInt(), value.toLong().toString(), uaddr.rawAddress.toString(), uaddr2.rawAddress.toString()).toCInt()

public actual fun sctpPeeloff(s: CInt, id: SctpAssocT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpPeeloff(unixBsdFreebsdlikeFreebsdNapiAddon, s.toInt(), id.toInt()).toCInt()

public actual fun sctpBindx(s: CInt, addrs: MutPtr, num: CInt, tpe: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpBindx(unixBsdFreebsdlikeFreebsdNapiAddon, s.toInt(), addrs.rawAddress.toString(), num.toInt(), tpe.toInt()).toCInt()

public actual fun sctpConnectx(s: CInt, addrs: ConstPtr, addrcnt: CInt, id: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpConnectx(unixBsdFreebsdlikeFreebsdNapiAddon, s.toInt(), addrs.rawAddress.toString(), addrcnt.toInt(), id.rawAddress.toString()).toCInt()

public actual fun sctpGetaddrlen(family: SaFamilyT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(unixBsdFreebsdlikeFreebsdNapiAddon, family.toInt()).toCInt()

public actual fun sctpGetpaddrs(s: CInt, asocid: SctpAssocT, addrs: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(unixBsdFreebsdlikeFreebsdNapiAddon, s.toInt(), asocid.toInt(), addrs.rawAddress.toString()).toCInt()

public actual fun sctpFreepaddrs(addrs: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(unixBsdFreebsdlikeFreebsdNapiAddon, addrs.rawAddress.toString())
}

public actual fun sctpGetladdrs(s: CInt, asocid: SctpAssocT, addrs: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(unixBsdFreebsdlikeFreebsdNapiAddon, s.toInt(), asocid.toInt(), addrs.rawAddress.toString()).toCInt()

public actual fun sctpFreeladdrs(addrs: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(unixBsdFreebsdlikeFreebsdNapiAddon, addrs.rawAddress.toString())
}

public actual fun sctpOptInfo(s: CInt, id: SctpAssocT, opt: CInt, arg: MutPtr, size: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpOptInfo(unixBsdFreebsdlikeFreebsdNapiAddon, s.toInt(), id.toInt(), opt.toInt(), arg.rawAddress.toString(), size.rawAddress.toString()).toCInt()

public actual fun sctpSendv(sd: CInt, iov: ConstPtr, iovcnt: CInt, addrs: MutPtr, addrcnt: CInt, info: MutPtr, infolen: SocklenT, infotype: CUint, flags: CInt): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpSendv(unixBsdFreebsdlikeFreebsdNapiAddon, sd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), addrs.rawAddress.toString(), addrcnt.toInt(), info.rawAddress.toString(), infolen.toInt(), infotype.toInt(), flags.toInt()).toLong().toIsize()

public actual fun sctpRecvv(sd: CInt, iov: ConstPtr, iovcnt: CInt, from: MutPtr, fromlen: MutPtr, info: MutPtr, infolen: MutPtr, infotype: MutPtr, flags: MutPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdSctpRecvv(unixBsdFreebsdlikeFreebsdNapiAddon, sd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), from.rawAddress.toString(), fromlen.rawAddress.toString(), info.rawAddress.toString(), infolen.rawAddress.toString(), infotype.rawAddress.toString(), flags.rawAddress.toString()).toLong().toIsize()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerfdCreate(unixBsdFreebsdlikeFreebsdNapiAddon, clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerfdGettime(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerfdSettime(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun closefrom(lowfd: CInt) {
    wasmLibcUnixBsdFreebsdlikeFreebsdClosefrom(unixBsdFreebsdlikeFreebsdNapiAddon, lowfd.toInt())
}

public actual fun closeRange(lowfd: CUint, highfd: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdCloseRange(unixBsdFreebsdlikeFreebsdNapiAddon, lowfd.toInt(), highfd.toInt(), flags.toInt()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdExecvpe(unixBsdFreebsdlikeFreebsdNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun kcmp(pid1: PidT, pid2: PidT, type: CInt, idx1: CUlong, idx2: CUlong): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKcmp(unixBsdFreebsdlikeFreebsdNapiAddon, pid1, pid2, type.toInt(), idx1.toLong().toString(), idx2.toLong().toString()).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdDlvsym(unixBsdFreebsdlikeFreebsdNapiAddon, handle.rawAddress.toString(), symbol.rawAddress.toString(), version.rawAddress.toString()).toLong())

public actual fun memstatStrerror(error: CInt): ConstPtr =
    ConstPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemstatStrerror(unixBsdFreebsdlikeFreebsdNapiAddon, error.toInt()).toLong())

public actual fun memstatMtlAlloc(): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc(unixBsdFreebsdlikeFreebsdNapiAddon).toLong())

public actual fun memstatMtlFirst(list: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(unixBsdFreebsdlikeFreebsdNapiAddon, list.rawAddress.toString()).toLong())

public actual fun memstatMtlNext(mtp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(unixBsdFreebsdlikeFreebsdNapiAddon, mtp.rawAddress.toString()).toLong())

public actual fun memstatMtlFind(list: MutPtr, allocator: CInt, name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(unixBsdFreebsdlikeFreebsdNapiAddon, list.rawAddress.toString(), allocator.toInt(), name.rawAddress.toString()).toLong())

public actual fun memstatMtlFree(list: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(unixBsdFreebsdlikeFreebsdNapiAddon, list.rawAddress.toString())
}

public actual fun memstatMtlGeterror(list: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(unixBsdFreebsdlikeFreebsdNapiAddon, list.rawAddress.toString()).toCInt()

public actual fun memstatGetName(mtp: ConstPtr): ConstPtr =
    ConstPtr(wasmLibcUnixBsdFreebsdlikeFreebsdMemstatGetName(unixBsdFreebsdlikeFreebsdNapiAddon, mtp.rawAddress.toString()).toLong())

public actual fun kvmDpcpuSetcpu(kd: MutPtr, cpu: CUint): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), cpu.toInt()).toCInt()

public actual fun kvmGetargv(kd: MutPtr, p: ConstPtr, nchr: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetargv(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), p.rawAddress.toString(), nchr.toInt()).toLong())

public actual fun kvmGetcptime(kd: MutPtr, cpTime: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetcptime(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), cpTime.rawAddress.toString()).toCInt()

public actual fun kvmGetenvv(kd: MutPtr, p: ConstPtr, nchr: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetenvv(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), p.rawAddress.toString(), nchr.toInt()).toLong())

public actual fun kvmGeterr(kd: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdKvmGeterr(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toLong())

public actual fun kvmGetmaxcpu(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun kvmGetncpus(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetncpus(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun kvmGetpcpu(kd: MutPtr, cpu: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), cpu.toInt()).toLong())

public actual fun kvmCounterU64Fetch(kd: MutPtr, base: CUlong): kotlin.ULong =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), base.toLong().toString()).toULong()

public actual fun kvmGetswapinfo(kd: MutPtr, info: MutPtr, maxswap: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), info.rawAddress.toString(), maxswap.toInt(), flags.toInt()).toCInt()

public actual fun kvmNative(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmNative(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun kvmNlist(kd: MutPtr, nl: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmNlist(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), nl.rawAddress.toString()).toCInt()

public actual fun kvmNlist2(kd: MutPtr, nl: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmNlist2(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), nl.rawAddress.toString()).toCInt()

public actual fun kvmReadZpcpu(kd: MutPtr, base: CUlong, buf: MutPtr, size: SizeT, cpu: CInt): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), base.toLong().toString(), buf.rawAddress.toString(), size.toLong().toString(), cpu.toInt()).toLong().toIsize()

public actual fun kvmRead2(kd: MutPtr, addr: KvaddrT, buf: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdFreebsdlikeFreebsdKvmRead2(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString(), addr.toLong().toString(), buf.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrNamespaceToString(attrnamespace: CInt, string: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(unixBsdFreebsdlikeFreebsdNapiAddon, attrnamespace.toInt(), string.rawAddress.toString()).toCInt()

public actual fun extattrStringToNamespace(string: ConstPtr, attrnamespace: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(unixBsdFreebsdlikeFreebsdNapiAddon, string.rawAddress.toString(), attrnamespace.rawAddress.toString()).toCInt()

public actual fun realhostname(host: MutPtr, hsize: SizeT, ip: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdRealhostname(unixBsdFreebsdlikeFreebsdNapiAddon, host.rawAddress.toString(), hsize.toLong().toString(), ip.rawAddress.toString()).toCInt()

public actual fun realhostnameSa(host: MutPtr, hsize: SizeT, addr: MutPtr, addrlen: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdRealhostnameSa(unixBsdFreebsdlikeFreebsdNapiAddon, host.rawAddress.toString(), hsize.toLong().toString(), addr.rawAddress.toString(), addrlen.toInt()).toCInt()

public actual fun kldIsloaded(name: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKldIsloaded(unixBsdFreebsdlikeFreebsdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun kldLoad(name: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdKldLoad(unixBsdFreebsdlikeFreebsdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun kinfoGetvmmap(pid: PidT, cntp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(unixBsdFreebsdlikeFreebsdNapiAddon, pid, cntp.rawAddress.toString()).toLong())

public actual fun hexdump(ptr: ConstPtr, length: CInt, hdr: ConstPtr, flags: CInt) {
    wasmLibcUnixBsdFreebsdlikeFreebsdHexdump(unixBsdFreebsdlikeFreebsdNapiAddon, ptr.rawAddress.toString(), length.toInt(), hdr.rawAddress.toString(), flags.toInt())
}

public actual fun humanizeNumber(buf: MutPtr, len: SizeT, number: Long, suffix: ConstPtr, scale: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdHumanizeNumber(unixBsdFreebsdlikeFreebsdNapiAddon, buf.rawAddress.toString(), len.toLong().toString(), number.toString(), suffix.rawAddress.toString(), scale.toInt(), flags.toInt()).toCInt()

public actual fun flopen(path: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFlopen(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun flopenat(fd: CInt, path: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdFlopenat(unixBsdFreebsdlikeFreebsdNapiAddon, fd.toInt(), path.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getlocalbase(): ConstPtr =
    ConstPtr(wasmLibcUnixBsdFreebsdlikeFreebsdGetlocalbase(unixBsdFreebsdlikeFreebsdNapiAddon).toLong())

public actual fun pidfileOpen(path: ConstPtr, mode: ModeT, pidptr: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdPidfileOpen(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString(), mode.toInt(), pidptr.rawAddress.toString()).toLong())

public actual fun pidfileWrite(path: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPidfileWrite(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun pidfileClose(path: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPidfileClose(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun pidfileRemove(path: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPidfileRemove(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun pidfileFileno(path: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdPidfileFileno(unixBsdFreebsdlikeFreebsdNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun procstatOpenSysctl(): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl(unixBsdFreebsdlikeFreebsdNapiAddon).toLong())

public actual fun procstatGetfiles(procstat: MutPtr, kp: MutPtr, mmapped: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), mmapped.toInt()).toLong())

public actual fun procstatFreefiles(procstat: MutPtr, head: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), head.rawAddress.toString())
}

public actual fun procstatGetprocs(procstat: MutPtr, what: CInt, arg: CInt, count: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), what.toInt(), arg.toInt(), count.rawAddress.toString()).toLong())

public actual fun procstatFreeprocs(procstat: MutPtr, p: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), p.rawAddress.toString())
}

public actual fun procstatGetvmmap(procstat: MutPtr, kp: MutPtr, count: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), count.rawAddress.toString()).toLong())

public actual fun procstatFreevmmap(procstat: MutPtr, vmmap: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), vmmap.rawAddress.toString())
}

public actual fun procstatClose(procstat: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatClose(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString())
}

public actual fun procstatFreeargv(procstat: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString())
}

public actual fun procstatFreeenvv(procstat: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString())
}

public actual fun procstatFreegroups(procstat: MutPtr, groups: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), groups.rawAddress.toString())
}

public actual fun procstatFreeptlwpinfo(procstat: MutPtr, pl: MutPtr) {
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), pl.rawAddress.toString())
}

public actual fun procstatGetargv(procstat: MutPtr, kp: MutPtr, nchr: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetargv(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), nchr.toLong().toString()).toLong())

public actual fun procstatGetenvv(procstat: MutPtr, kp: MutPtr, nchr: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), nchr.toLong().toString()).toLong())

public actual fun procstatGetgroups(procstat: MutPtr, kp: MutPtr, count: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), count.rawAddress.toString()).toLong())

public actual fun procstatGetosrel(procstat: MutPtr, kp: MutPtr, osrelp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), osrelp.rawAddress.toString()).toCInt()

public actual fun procstatGetpathname(procstat: MutPtr, kp: MutPtr, pathname: MutPtr, maxlen: SizeT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), pathname.rawAddress.toString(), maxlen.toLong().toString()).toCInt()

public actual fun procstatGetrlimit(procstat: MutPtr, kp: MutPtr, which: CInt, rlimit: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), which.toInt(), rlimit.rawAddress.toString()).toCInt()

public actual fun procstatGetumask(procstat: MutPtr, kp: MutPtr, maskp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetumask(unixBsdFreebsdlikeFreebsdNapiAddon, procstat.rawAddress.toString(), kp.rawAddress.toString(), maskp.rawAddress.toString()).toCInt()

public actual fun procstatOpenCore(filename: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(unixBsdFreebsdlikeFreebsdNapiAddon, filename.rawAddress.toString()).toLong())

public actual fun procstatOpenKvm(nlistf: ConstPtr, memf: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(unixBsdFreebsdlikeFreebsdNapiAddon, nlistf.rawAddress.toString(), memf.rawAddress.toString()).toLong())

public actual fun procstatGetSocketInfo(proc: MutPtr, fst: MutPtr, sock: MutPtr, errbuf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(unixBsdFreebsdlikeFreebsdNapiAddon, proc.rawAddress.toString(), fst.rawAddress.toString(), sock.rawAddress.toString(), errbuf.rawAddress.toString()).toCInt()

public actual fun procstatGetVnodeInfo(proc: MutPtr, fst: MutPtr, vn: MutPtr, errbuf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(unixBsdFreebsdlikeFreebsdNapiAddon, proc.rawAddress.toString(), fst.rawAddress.toString(), vn.rawAddress.toString(), errbuf.rawAddress.toString()).toCInt()

public actual fun procstatGetPtsInfo(proc: MutPtr, fst: MutPtr, pts: MutPtr, errbuf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(unixBsdFreebsdlikeFreebsdNapiAddon, proc.rawAddress.toString(), fst.rawAddress.toString(), pts.rawAddress.toString(), errbuf.rawAddress.toString()).toCInt()

public actual fun procstatGetShmInfo(proc: MutPtr, fst: MutPtr, shm: MutPtr, errbuf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(unixBsdFreebsdlikeFreebsdNapiAddon, proc.rawAddress.toString(), fst.rawAddress.toString(), shm.rawAddress.toString(), errbuf.rawAddress.toString()).toCInt()

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerCreate(unixBsdFreebsdlikeFreebsdNapiAddon, clockId.toInt(), evp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerDelete(unixBsdFreebsdlikeFreebsdNapiAddon, timerid.rawAddress.toString()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(unixBsdFreebsdlikeFreebsdNapiAddon, timerid.rawAddress.toString()).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerGettime(unixBsdFreebsdlikeFreebsdNapiAddon, timerid.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdTimerSettime(unixBsdFreebsdlikeFreebsdNapiAddon, timerid.rawAddress.toString(), flags.toInt(), value.rawAddress.toString(), ovalue.rawAddress.toString()).toCInt()

public actual fun devstatGetnumdevs(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun devstatGetgeneration(kd: MutPtr): CLong =
    wasmLibcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toLong().toCLong()

public actual fun devstatGetversion(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdDevstatGetversion(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun devstatCheckversion(kd: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(unixBsdFreebsdlikeFreebsdNapiAddon, kd.rawAddress.toString()).toCInt()

public actual fun devstatSelectdevs(devSelect: MutPtr, numSelected: MutPtr, numSelections: MutPtr, selectGeneration: MutPtr, currentGeneration: CLong, devices: MutPtr, numdevs: CInt, matches: MutPtr, numMatches: CInt, devSelections: MutPtr, numDevSelections: CInt, selectMode: DevstatSelectMode, maxshowdevs: CInt, perfSelect: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(unixBsdFreebsdlikeFreebsdNapiAddon, devSelect.rawAddress.toString(), numSelected.rawAddress.toString(), numSelections.rawAddress.toString(), selectGeneration.rawAddress.toString(), currentGeneration.toLong().toString(), devices.rawAddress.toString(), numdevs.toInt(), matches.rawAddress.toString(), numMatches.toInt(), devSelections.rawAddress.toString(), numDevSelections.toInt(), selectMode.toInt(), maxshowdevs.toInt(), perfSelect.toInt()).toCInt()

public actual fun devstatBuildmatch(matchStr: MutPtr, matches: MutPtr, numMatches: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(unixBsdFreebsdlikeFreebsdNapiAddon, matchStr.rawAddress.toString(), matches.rawAddress.toString(), numMatches.rawAddress.toString()).toCInt()
