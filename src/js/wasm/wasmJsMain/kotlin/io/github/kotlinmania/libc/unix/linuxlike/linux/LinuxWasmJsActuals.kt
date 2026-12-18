@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxNapiAddon(): JsAny?

private val unixLinuxlikeLinuxNapiAddon: JsAny? = loadUnixLinuxlikeLinuxNapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxGetspnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxGetspnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeLinuxMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeLinuxMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMqClose(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMqClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMqUnlink(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMqReceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMqTimedreceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMqSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMqTimedsend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMqGetattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMqGetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMqSetattr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMrand48()")
private external fun wasmLibcUnixLinuxlikeLinuxMrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxSeed48(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxLcong48(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxLcong48(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxLutimes(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxShmUnlink(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxFtok(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxFtok(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxSemget(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxSemget(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxSemop(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxSemop(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixLinuxlikeLinuxSemctl(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixLinuxlikeLinuxSemctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMsgctl(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMsgctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMsgget(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMsgget(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMsgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMsgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMsgsnd(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMsgsnd(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxFallocate(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxFallocate(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxReadahead(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxReadahead(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxLgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxLgetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxFgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxFgetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxSetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxSetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxLsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxLsetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxFsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxFsetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxListxattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxListxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxLlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxLlistxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxFlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxFlistxattr(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxRemovexattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxRemovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxLremovexattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxLremovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxFremovexattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxFremovexattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxSignalfd(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxSignalfd(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxTimerfdCreate(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxTimerfdCreate(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxTimerfdGettime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxTimerfdGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxTimerfdSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxTimerfdSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxQuotactl(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxQuotactl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxEpollPwait(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxEpollPwait(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxDup3(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxReboot(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxReboot(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxSetfsgid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxSetfsgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxSetfsuid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxSetfsuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxSyncFileRange(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxSyncFileRange(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxRemapFilePages(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxRemapFilePages(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMkstemps(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxVhangup()")
private external fun wasmLibcUnixLinuxlikeLinuxVhangup(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxSync()")
private external fun wasmLibcUnixLinuxlikeLinuxSync(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxSyncfs(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxSyncfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxSyscall(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxSyscall(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxSchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxSchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxEpollCreate(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxEpollCreate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxEpollCreate1(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxEpollCreate1(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxEpollWait(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxEpollWait(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxEpollCtl(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxEpollCtl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxUnshare(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxUnshare(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxUmount(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxUmount(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxTee(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxTee(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxSplice(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxSplice(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxEventfd(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxEventfd(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxEventfdRead(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxEventfdRead(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxEventfdWrite(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxEventfdWrite(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSchedSetparam(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSetns(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSetns(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxSwapoff(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxSwapoff(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxVmsplice(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxVmsplice(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxPersonality(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxPersonality(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSchedGetparam(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixLinuxlikeLinuxClone(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixLinuxlikeLinuxClone(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: Int, p5: String, p6: String, p7: String, p8: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxSchedGetscheduler(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxUmount2(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxUmount2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSwapon(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSwapon(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxSendfile(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxSendfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxSigaltstack(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGetdtablesize()")
private external fun wasmLibcUnixLinuxlikeLinuxGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxFreadUnlocked(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxFreadUnlocked(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxInotifyRmWatch(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxInotifyRmWatch(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxInotifyInit()")
private external fun wasmLibcUnixLinuxlikeLinuxInotifyInit(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxInotifyInit1(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxInotifyInit1(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxInotifyAddWatch(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxInotifyAddWatch(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxFanotifyInit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxFanotifyInit(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxGethostid()")
private external fun wasmLibcUnixLinuxlikeLinuxGethostid(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxKlogctl(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxKlogctl(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxFallocate64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxFallocate64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxFgetpos64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxFgetpos64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxFopen64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxFopen64(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxPosixFallocate64(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxPosixFallocate64(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxSendfile64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxSendfile64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxTmpfile64()")
private external fun wasmLibcUnixLinuxlikeLinuxTmpfile64(addon: JsAny?): String

public actual fun getspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGetspnamR(unixLinuxlikeLinuxNapiAddon, name.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasmLibcUnixLinuxlikeLinuxMqOpen(unixLinuxlikeLinuxNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcUnixLinuxlikeLinuxMqClose(unixLinuxlikeLinuxNapiAddon, mqd.toInt()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMqUnlink(unixLinuxlikeLinuxNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixLinuxlikeLinuxMqReceive(unixLinuxlikeLinuxNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixLinuxlikeLinuxMqTimedreceive(unixLinuxlikeLinuxNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxMqSend(unixLinuxlikeLinuxNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMqTimedsend(unixLinuxlikeLinuxNapiAddon, mqd.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMqGetattr(unixLinuxlikeLinuxNapiAddon, mqd.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMqSetattr(unixLinuxlikeLinuxNapiAddon, mqd.toInt(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun mrand48(): CLong =
    wasmLibcUnixLinuxlikeLinuxMrand48(unixLinuxlikeLinuxNapiAddon).toLong().toCLong()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxSeed48(unixLinuxlikeLinuxNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun lcong48(p: MutPtr) {
    wasmLibcUnixLinuxlikeLinuxLcong48(unixLinuxlikeLinuxNapiAddon, p.rawAddress.toString())
}

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxLutimes(unixLinuxlikeLinuxNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixLinuxlikeLinuxShmOpen(unixLinuxlikeLinuxNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxShmUnlink(unixLinuxlikeLinuxNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasmLibcUnixLinuxlikeLinuxFtok(unixLinuxlikeLinuxNapiAddon, pathname.rawAddress.toString(), projId.toInt()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxSemget(unixLinuxlikeLinuxNapiAddon, key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxSemop(unixLinuxlikeLinuxNapiAddon, semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeLinuxSemctl(unixLinuxlikeLinuxNapiAddon, semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMsgctl(unixLinuxlikeLinuxNapiAddon, msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMsgget(unixLinuxlikeLinuxNapiAddon, key.toInt(), msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxMsgrcv(unixLinuxlikeLinuxNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtyp.toLong().toString(), msgflg.toInt()).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMsgsnd(unixLinuxlikeLinuxNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixLinuxlikeLinuxFallocate(unixLinuxlikeLinuxNapiAddon, fd.toInt(), mode.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixFallocate(unixLinuxlikeLinuxNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxReadahead(unixLinuxlikeLinuxNapiAddon, fd.toInt(), offset.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxGetxattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxLgetxattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxFgetxattr(unixLinuxlikeLinuxNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxSetxattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxLsetxattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxFsetxattr(unixLinuxlikeLinuxNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxListxattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxLlistxattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxFlistxattr(unixLinuxlikeLinuxNapiAddon, filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxRemovexattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxLremovexattr(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxFremovexattr(unixLinuxlikeLinuxNapiAddon, filedes.toInt(), name.rawAddress.toString()).toCInt()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxSignalfd(unixLinuxlikeLinuxNapiAddon, fd.toInt(), mask.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun timerfdCreate(clockid: ClockidT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxTimerfdCreate(unixLinuxlikeLinuxNapiAddon, clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxTimerfdGettime(unixLinuxlikeLinuxNapiAddon, fd.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxTimerfdSettime(unixLinuxlikeLinuxNapiAddon, fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxQuotactl(unixLinuxlikeLinuxNapiAddon, cmd.toInt(), special.rawAddress.toString(), id.toInt(), data.rawAddress.toString()).toCInt()

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxEpollPwait(unixLinuxlikeLinuxNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt(), sigmask.rawAddress.toString()).toCInt()

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxDup3(unixLinuxlikeLinuxNapiAddon, oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSigtimedwait(unixLinuxlikeLinuxNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSigwaitinfo(unixLinuxlikeLinuxNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxAccept4(unixLinuxlikeLinuxNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.rawAddress.toString(), flg.toInt()).toCInt()

public actual fun reboot(howTo: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxReboot(unixLinuxlikeLinuxNapiAddon, howTo.toInt()).toCInt()

public actual fun setfsgid(gid: GidT): CInt =
    wasmLibcUnixLinuxlikeLinuxSetfsgid(unixLinuxlikeLinuxNapiAddon, gid.toInt()).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    wasmLibcUnixLinuxlikeLinuxSetfsuid(unixLinuxlikeLinuxNapiAddon, uid.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixLinuxlikeLinuxMkfifoat(unixLinuxlikeLinuxNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxSyncFileRange(unixLinuxlikeLinuxNapiAddon, fd.toInt(), offset.toString(), nbytes.toString(), flags.toInt()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixMadvise(unixLinuxlikeLinuxNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun remapFilePages(addr: MutPtr, size: SizeT, prot: CInt, pgoff: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxRemapFilePages(unixLinuxlikeLinuxNapiAddon, addr.rawAddress.toString(), size.toLong().toString(), prot.toInt(), pgoff.toLong().toString(), flags.toInt()).toCInt()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMkstemps(unixLinuxlikeLinuxNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun vhangup(): CInt =
    wasmLibcUnixLinuxlikeLinuxVhangup(unixLinuxlikeLinuxNapiAddon).toCInt()

public actual fun sync() {
    wasmLibcUnixLinuxlikeLinuxSync(unixLinuxlikeLinuxNapiAddon)
}

public actual fun syncfs(fd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxSyncfs(unixLinuxlikeLinuxNapiAddon, fd.toInt()).toCInt()

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxSyscall(unixLinuxlikeLinuxNapiAddon, num.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSchedSetaffinity(unixLinuxlikeLinuxNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxEpollCreate(unixLinuxlikeLinuxNapiAddon, size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxEpollCreate1(unixLinuxlikeLinuxNapiAddon, flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxEpollWait(unixLinuxlikeLinuxNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxEpollCtl(unixLinuxlikeLinuxNapiAddon, epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toString()).toCInt()

public actual fun unshare(flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxUnshare(unixLinuxlikeLinuxNapiAddon, flags.toInt()).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxUmount(unixLinuxlikeLinuxNapiAddon, target.rawAddress.toString()).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeLinuxTee(unixLinuxlikeLinuxNapiAddon, fdIn.toInt(), fdOut.toInt(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeLinuxSplice(unixLinuxlikeLinuxNapiAddon, fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxEventfd(unixLinuxlikeLinuxNapiAddon, initval.toInt(), flags.toInt()).toCInt()

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxEventfdRead(unixLinuxlikeLinuxNapiAddon, fd.toInt(), value.rawAddress.toString()).toCInt()

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    wasmLibcUnixLinuxlikeLinuxEventfdWrite(unixLinuxlikeLinuxNapiAddon, fd.toInt(), value.toLong().toString()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSchedRrGetInterval(unixLinuxlikeLinuxNapiAddon, pid, tp.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSchedSetparam(unixLinuxlikeLinuxNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun setns(fd: CInt, nstype: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxSetns(unixLinuxlikeLinuxNapiAddon, fd.toInt(), nstype.toInt()).toCInt()

public actual fun swapoff(path: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSwapoff(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeLinuxVmsplice(unixLinuxlikeLinuxNapiAddon, fd.toInt(), iov.rawAddress.toString(), nrSegs.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun personality(persona: CUlong): CInt =
    wasmLibcUnixLinuxlikeLinuxPersonality(unixLinuxlikeLinuxNapiAddon, persona.toLong().toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSchedGetparam(unixLinuxlikeLinuxNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeLinuxClone(unixLinuxlikeLinuxNapiAddon, cb.rawAddress.toString(), childStack.rawAddress.toString(), flags.toInt(), arg.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixLinuxlikeLinuxSchedGetscheduler(unixLinuxlikeLinuxNapiAddon, pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxClockNanosleep(unixLinuxlikeLinuxNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxUmount2(unixLinuxlikeLinuxNapiAddon, target.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxSwapon(unixLinuxlikeLinuxNapiAddon, path.rawAddress.toString(), swapflags.toInt()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSchedSetscheduler(unixLinuxlikeLinuxNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxSendfile(unixLinuxlikeLinuxNapiAddon, outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxSigaltstack(unixLinuxlikeLinuxNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixLinuxlikeLinuxGetdtablesize(unixLinuxlikeLinuxNapiAddon).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxGetgrouplist(unixLinuxlikeLinuxNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawn(unixLinuxlikeLinuxNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnp(unixLinuxlikeLinuxNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrInit(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrDestroy(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetflags(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetflags(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam(unixLinuxlikeLinuxNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsInit(unixLinuxlikeLinuxNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy(unixLinuxlikeLinuxNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen(unixLinuxlikeLinuxNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose(unixLinuxlikeLinuxNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2(unixLinuxlikeLinuxNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcUnixLinuxlikeLinuxFreadUnlocked(unixLinuxlikeLinuxNapiAddon, buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxInotifyRmWatch(unixLinuxlikeLinuxNapiAddon, fd.toInt(), wd.toInt()).toCInt()

public actual fun inotifyInit(): CInt =
    wasmLibcUnixLinuxlikeLinuxInotifyInit(unixLinuxlikeLinuxNapiAddon).toCInt()

public actual fun inotifyInit1(flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxInotifyInit1(unixLinuxlikeLinuxNapiAddon, flags.toInt()).toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    wasmLibcUnixLinuxlikeLinuxInotifyAddWatch(unixLinuxlikeLinuxNapiAddon, fd.toInt(), path.rawAddress.toString(), mask.toInt()).toCInt()

public actual fun fanotifyInit(flags: CUint, eventFFlags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxFanotifyInit(unixLinuxlikeLinuxNapiAddon, flags.toInt(), eventFFlags.toInt()).toCInt()

public actual fun gethostid(): CLong =
    wasmLibcUnixLinuxlikeLinuxGethostid(unixLinuxlikeLinuxNapiAddon).toLong().toCLong()

public actual fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxKlogctl(unixLinuxlikeLinuxNapiAddon, syslogType.toInt(), bufp.rawAddress.toString(), len.toInt()).toCInt()

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixLinuxlikeLinuxFallocate64(unixLinuxlikeLinuxNapiAddon, fd.toInt(), mode.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxFgetpos64(unixLinuxlikeLinuxNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxFopen64(unixLinuxlikeLinuxNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixLinuxlikeLinuxPosixFallocate64(unixLinuxlikeLinuxNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxSendfile64(unixLinuxlikeLinuxNapiAddon, outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun tmpfile64(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxTmpfile64(unixLinuxlikeLinuxNapiAddon).toLong())
