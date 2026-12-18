@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.new.netbsd.sys.types.CpuidT
import io.github.kotlinmania.libc.unix.FILE
import io.github.kotlinmania.libc.unix.IntmaxT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UintmaxT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LwpidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MqdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.TimerT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.ClockidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdNetbsdlikeNetbsdNapiAddon(): JsAny?

private val unixBsdNetbsdlikeNetbsdNapiAddon: JsAny? = loadUnixBsdNetbsdlikeNetbsdNapiAddon()

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdReallocarr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdReallocarr(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdChflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdChflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdFchflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFchflags(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdLchflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLchflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrListFd(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrListFd(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrListFile(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrListFile(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrListLink(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrListLink(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrGetFd(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrGetFd(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrGetFile(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrGetFile(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrGetLink(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrGetLink(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrSetFd(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrSetFd(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrSetFile(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrSetFile(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrSetLink(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrSetLink(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdPtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdLutimes(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdGettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdNetbsdlikeNetbsdGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdMprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeNetbsdSysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdSysctlbyname(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSysctlbyname(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdSysctlnametomib(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSysctlnametomib(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeNetbsdKevent(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdKevent(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdMount(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMount(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdNetbsdlikeNetbsdMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdMqClose(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdMqGetattr(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqGetattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdMqNotify(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqNotify(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqReceive(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqSend(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqSetattr(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqTimedreceive(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqTimedsend(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdMqUnlink(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdPtrace(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdUtrace(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdUtrace(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetCreate()")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetCreate(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetDestroy(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetDestroy(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetClr(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetClr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetSet(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetSet(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetIsset(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetIsset(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetSize(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdCpusetZero(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdCpusetZero(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdDuplocale(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdFreelocale(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdLocaleconvL(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLocaleconvL(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdSettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdDup3(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdKqueue1(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdKqueue1(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeNetbsdLwpSelf()")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLwpSelf(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeNetbsdDlauxinfo()")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdDlauxinfo(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdIconvOpen(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdIconvOpen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdIconv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdIconv(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdIconvClose(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdIconvClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerCreate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdTimerDelete(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdTimerGettime(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerSettime(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdDlvsym(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdDlvsym(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdExplicitMemset(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdExplicitMemset(addon: JsAny?, p0: String, p1: Int, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeNetbsdSetproctitle(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSetproctitle(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdMremap(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdMremap(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdSchedSetparam(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdSchedGetparam(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdPollts(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdPollts(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdReboot(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdReboot(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeNetbsdLwpPark(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLwpPark(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdLwpUnpark(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLwpUnpark(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdGetmntinfo(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetmntinfo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdGetvfsstat(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetvfsstat(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdEventfd(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEventfd(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdEventfdRead(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEventfdRead(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdEventfdWrite(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEventfdWrite(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdTimerfdCreate(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerfdCreate(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdTimerfdGettime(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerfdGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdTimerfdSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdTimerfdSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdQsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdQsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdAioRead(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdAioWrite(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdAioFsync(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdAioError(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdAioReturn(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdAioCancel(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdGetpwentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetpwentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdGetgrentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetgrentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdEfopen(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEfopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdEmalloc(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEmalloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdEcalloc(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEcalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdErealloc(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdErealloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdEreallocarr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEreallocarr(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdEstrdup(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEstrdup(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdEstrndup(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEstrndup(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdEstrlcpy(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEstrlcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdEstrlcat(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEstrlcat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdEstrtoi(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEstrtoi(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdEstrtou(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEstrtou(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdNetbsdlikeNetbsdEasprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEasprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdNetbsdlikeNetbsdEvasprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEvasprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdEsetfunc(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdEsetfunc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdSecurePath(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSecurePath(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdSnprintb(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSnprintb(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdSnprintbM(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSnprintbM(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeNetbsdGetbootfile()")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetbootfile(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeNetbsdGetbyteorder()")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetbyteorder(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdGetdiskrawname(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetdiskrawname(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdGetfsspecname(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetfsspecname(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdStrpct(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdStrpct(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdStrspct(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdStrspct(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdLogin(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLogin(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdLoginx(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLoginx(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeNetbsdLogout(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLogout(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdLogoutx(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLogoutx(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdLogwtmp(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLogwtmp(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdLogwtmpx(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLogwtmpx(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdGetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdGetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdLgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLgetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdFgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFgetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdSetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdSetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdLsetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLsetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeNetbsdFsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFsetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdListxattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdListxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdLlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLlistxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdFlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFlistxattr(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdRemovexattr(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdRemovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdLremovexattr(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdLremovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdFremovexattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFremovexattr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdStringToFlags(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdStringToFlags(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdFlagsToString(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdFlagsToString(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdBacktrace(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdBacktrace(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdClockNanosleep(unixBsdNetbsdlikeNetbsdNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun reallocarr(ptr: MutPtr, number: SizeT, size: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdReallocarr(unixBsdNetbsdlikeNetbsdNapiAddon, ptr.rawAddress.toString(), number.toLong().toString(), size.toLong().toString()).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdChflags(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), flags.toLong().toString()).toCInt()

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdFchflags(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), flags.toLong().toString()).toCInt()

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLchflags(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), flags.toLong().toString()).toCInt()

public actual fun extattrListFd(fd: CInt, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrListFd(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrListFile(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrListFile(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrListLink(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrListLink(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrDeleteFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString()).toCInt()

public actual fun extattrDeleteFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()).toCInt()

public actual fun extattrDeleteLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()).toCInt()

public actual fun extattrGetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrGetFd(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrGetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrGetFile(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrGetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrGetLink(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toLong().toIsize()

public actual fun extattrNamespaceToString(attrnamespace: CInt, string: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(unixBsdNetbsdlikeNetbsdNapiAddon, attrnamespace.toInt(), string.rawAddress.toString()).toCInt()

public actual fun extattrSetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrSetFd(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toCInt()

public actual fun extattrSetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrSetFile(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toCInt()

public actual fun extattrSetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrSetLink(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()).toCInt()

public actual fun extattrStringToNamespace(string: ConstPtr, attrnamespace: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(unixBsdNetbsdlikeNetbsdNapiAddon, string.rawAddress.toString(), attrnamespace.rawAddress.toString()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdOpenpty(unixBsdNetbsdlikeNetbsdNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixBsdNetbsdlikeNetbsdForkpty(unixBsdNetbsdlikeNetbsdNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPtsnameR(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLutimes(unixBsdNetbsdlikeNetbsdNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGettimeofday(unixBsdNetbsdlikeNetbsdNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetnameinfo(unixBsdNetbsdlikeNetbsdNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMprotect(unixBsdNetbsdlikeNetbsdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSysctl(unixBsdNetbsdlikeNetbsdNapiAddon, name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSysctlbyname(unixBsdNetbsdlikeNetbsdNapiAddon, name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun sysctlnametomib(sname: ConstPtr, name: MutPtr, namelenp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSysctlnametomib(unixBsdNetbsdlikeNetbsdNapiAddon, sname.rawAddress.toString(), name.rawAddress.toString(), namelenp.rawAddress.toString()).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: SizeT, eventlist: MutPtr, nevents: SizeT, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdKevent(unixBsdNetbsdlikeNetbsdNapiAddon, kq.toInt(), changelist.rawAddress.toString(), nchanges.toLong().toString(), eventlist.rawAddress.toString(), nevents.toLong().toString(), timeout.rawAddress.toString()).toCInt()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr, size: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMount(unixBsdNetbsdlikeNetbsdNapiAddon, src.rawAddress.toString(), target.rawAddress.toString(), flags.toInt(), data.rawAddress.toString(), size.toLong().toString()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdMqOpen(unixBsdNetbsdlikeNetbsdNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqClose(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqGetattr(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqNotify(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), notification.rawAddress.toString()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqReceive(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqSend(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqSetattr(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqTimedreceive(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqTimedsend(unixBsdNetbsdlikeNetbsdNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdMqUnlink(unixBsdNetbsdlikeNetbsdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPtrace(unixBsdNetbsdlikeNetbsdNapiAddon, request.toInt(), pid, addr.rawAddress.toString(), data.toInt()).toCInt()

public actual fun utrace(label: ConstPtr, addr: MutPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdUtrace(unixBsdNetbsdlikeNetbsdNapiAddon, label.rawAddress.toString(), addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadGetnameNp(t: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(unixBsdNetbsdlikeNetbsdNapiAddon, t.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadSetnameNp(t: PthreadT, name: ConstPtr, arg: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(unixBsdNetbsdlikeNetbsdNapiAddon, t.toLong().toString(), name.rawAddress.toString(), arg.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(unixBsdNetbsdlikeNetbsdNapiAddon, thread.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(unixBsdNetbsdlikeNetbsdNapiAddon, native.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(unixBsdNetbsdlikeNetbsdNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(unixBsdNetbsdlikeNetbsdNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(unixBsdNetbsdlikeNetbsdNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadGetaffinityNp(thread: PthreadT, size: SizeT, set: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(unixBsdNetbsdlikeNetbsdNapiAddon, thread.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun pthreadSetaffinityNp(thread: PthreadT, size: SizeT, set: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(unixBsdNetbsdlikeNetbsdNapiAddon, thread.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun cpusetCreate(): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdCpusetCreate(unixBsdNetbsdlikeNetbsdNapiAddon).toLong())

public actual fun cpusetDestroy(set: MutPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdCpusetDestroy(unixBsdNetbsdlikeNetbsdNapiAddon, set.rawAddress.toString())
}

public actual fun cpusetClr(cpu: CpuidT, set: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdCpusetClr(unixBsdNetbsdlikeNetbsdNapiAddon, cpu.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun cpusetSet(cpu: CpuidT, set: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdCpusetSet(unixBsdNetbsdlikeNetbsdNapiAddon, cpu.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun cpusetIsset(cpu: CpuidT, set: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdCpusetIsset(unixBsdNetbsdlikeNetbsdNapiAddon, cpu.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun cpusetSize(set: ConstPtr): SizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdCpusetSize(unixBsdNetbsdlikeNetbsdNapiAddon, set.rawAddress.toString()).toULong().toUsize()

public actual fun cpusetZero(set: MutPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdCpusetZero(unixBsdNetbsdlikeNetbsdNapiAddon, set.rawAddress.toString())
}

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSigtimedwait(unixBsdNetbsdlikeNetbsdNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSigwaitinfo(unixBsdNetbsdlikeNetbsdNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdDuplocale(unixBsdNetbsdlikeNetbsdNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixBsdNetbsdlikeNetbsdFreelocale(unixBsdNetbsdlikeNetbsdNapiAddon, loc.rawAddress.toString())
}

public actual fun localeconvL(loc: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdLocaleconvL(unixBsdNetbsdlikeNetbsdNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdNewlocale(unixBsdNetbsdlikeNetbsdNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSettimeofday(unixBsdNetbsdlikeNetbsdNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdDup3(unixBsdNetbsdlikeNetbsdNapiAddon, src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun kqueue1(flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdKqueue1(unixBsdNetbsdlikeNetbsdNapiAddon, flags.toInt()).toCInt()

public actual fun lwpSelf(): LwpidT =
    wasmLibcUnixBsdNetbsdlikeNetbsdLwpSelf(unixBsdNetbsdlikeNetbsdNapiAddon)

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdMemmem(unixBsdNetbsdlikeNetbsdNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdDlIteratePhdr(unixBsdNetbsdlikeNetbsdNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun dlauxinfo(): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdDlauxinfo(unixBsdNetbsdlikeNetbsdNapiAddon).toLong())

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdIconvOpen(unixBsdNetbsdlikeNetbsdNapiAddon, tocode.rawAddress.toString(), fromcode.rawAddress.toString()).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdIconv(unixBsdNetbsdlikeNetbsdNapiAddon, cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdIconvClose(unixBsdNetbsdlikeNetbsdNapiAddon, cd.rawAddress.toString()).toCInt()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerCreate(unixBsdNetbsdlikeNetbsdNapiAddon, clockid.toInt(), sevp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerDelete(unixBsdNetbsdlikeNetbsdNapiAddon, timerid.rawAddress.toString()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(unixBsdNetbsdlikeNetbsdNapiAddon, timerid.rawAddress.toString()).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerGettime(unixBsdNetbsdlikeNetbsdNapiAddon, timerid.rawAddress.toString(), currValue.rawAddress.toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerSettime(unixBsdNetbsdlikeNetbsdNapiAddon, timerid.rawAddress.toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdDlvsym(unixBsdNetbsdlikeNetbsdNapiAddon, handle.rawAddress.toString(), symbol.rawAddress.toString(), version.rawAddress.toString()).toLong())

public actual fun explicitMemset(b: MutPtr, c: CInt, len: SizeT) {
    wasmLibcUnixBsdNetbsdlikeNetbsdExplicitMemset(unixBsdNetbsdlikeNetbsdNapiAddon, b.rawAddress.toString(), c.toInt(), len.toLong().toString())
}

public actual fun consttimeMemequal(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(unixBsdNetbsdlikeNetbsdNapiAddon, a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixBsdNetbsdlikeNetbsdSetproctitle(unixBsdNetbsdlikeNetbsdNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun mremap(oldp: MutPtr, oldsize: SizeT, newp: MutPtr, newsize: SizeT, flags: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdMremap(unixBsdNetbsdlikeNetbsdNapiAddon, oldp.rawAddress.toString(), oldsize.toLong().toString(), newp.rawAddress.toString(), newsize.toLong().toString(), flags.toInt()).toLong())

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(unixBsdNetbsdlikeNetbsdNapiAddon, pid, t.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSchedSetparam(unixBsdNetbsdlikeNetbsdNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSchedGetparam(unixBsdNetbsdlikeNetbsdNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(unixBsdNetbsdlikeNetbsdNapiAddon, pid).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(unixBsdNetbsdlikeNetbsdNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pollts(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdPollts(unixBsdNetbsdlikeNetbsdNapiAddon, fds.rawAddress.toString(), nfds.toInt(), ts.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetrandom(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun reboot(mode: CInt, bootstr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdReboot(unixBsdNetbsdlikeNetbsdNapiAddon, mode.toInt(), bootstr.rawAddress.toString()).toCInt()

public actual fun lwpPark(clock: ClockidT, flags: CInt, ts: ConstPtr, unpark: LwpidT, hint: ConstPtr, unparkhint: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLwpPark(unixBsdNetbsdlikeNetbsdNapiAddon, clock.toInt(), flags.toInt(), ts.rawAddress.toString(), unpark, hint.rawAddress.toString(), unparkhint.rawAddress.toString()).toCInt()

public actual fun lwpUnpark(lwp: LwpidT, hint: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLwpUnpark(unixBsdNetbsdlikeNetbsdNapiAddon, lwp, hint.rawAddress.toString()).toCInt()

public actual fun lwpUnparkAll(targets: ConstPtr, ntargets: SizeT, hint: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(unixBsdNetbsdlikeNetbsdNapiAddon, targets.rawAddress.toString(), ntargets.toLong().toString(), hint.rawAddress.toString()).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetmntinfo(unixBsdNetbsdlikeNetbsdNapiAddon, mntbufp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getvfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetvfsstat(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), bufsize.toLong().toString(), flags.toInt()).toCInt()

public actual fun eventfd(value: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdEventfd(unixBsdNetbsdlikeNetbsdNapiAddon, value.toInt(), flags.toInt()).toCInt()

public actual fun eventfdRead(efd: CInt, valp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdEventfdRead(unixBsdNetbsdlikeNetbsdNapiAddon, efd.toInt(), valp.rawAddress.toString()).toCInt()

public actual fun eventfdWrite(efd: CInt, value: EventfdT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdEventfdWrite(unixBsdNetbsdlikeNetbsdNapiAddon, efd.toInt(), value.toLong().toString()).toCInt()

public actual fun timerfdCreate(clockid: ClockidT, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerfdCreate(unixBsdNetbsdlikeNetbsdNapiAddon, clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerfdGettime(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdTimerfdSettime(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdQsortR(unixBsdNetbsdlikeNetbsdNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioRead(unixBsdNetbsdlikeNetbsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioWrite(unixBsdNetbsdlikeNetbsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioFsync(unixBsdNetbsdlikeNetbsdNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioError(unixBsdNetbsdlikeNetbsdNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioReturn(unixBsdNetbsdlikeNetbsdNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioSuspend(unixBsdNetbsdlikeNetbsdNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdAioCancel(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLioListio(unixBsdNetbsdlikeNetbsdNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetpwentR(unixBsdNetbsdlikeNetbsdNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetgrentR(unixBsdNetbsdlikeNetbsdNapiAddon, grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun efopen(p: ConstPtr, m: ConstPtr): FILE =
    FILE(wasmLibcUnixBsdNetbsdlikeNetbsdEfopen(unixBsdNetbsdlikeNetbsdNapiAddon, p.rawAddress.toString(), m.rawAddress.toString()).toLong())

public actual fun emalloc(n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdEmalloc(unixBsdNetbsdlikeNetbsdNapiAddon, n.toLong().toString()).toLong())

public actual fun ecalloc(n: SizeT, c: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdEcalloc(unixBsdNetbsdlikeNetbsdNapiAddon, n.toLong().toString(), c.toLong().toString()).toLong())

public actual fun erealloc(p: MutPtr, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdErealloc(unixBsdNetbsdlikeNetbsdNapiAddon, p.rawAddress.toString(), n.toLong().toString()).toLong())

public actual fun ereallocarr(p: MutPtr, n: SizeT, s: SizeT) {
    wasmLibcUnixBsdNetbsdlikeNetbsdEreallocarr(unixBsdNetbsdlikeNetbsdNapiAddon, p.rawAddress.toString(), n.toLong().toString(), s.toLong().toString())
}

public actual fun estrdup(s: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdEstrdup(unixBsdNetbsdlikeNetbsdNapiAddon, s.rawAddress.toString()).toLong())

public actual fun estrndup(s: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdEstrndup(unixBsdNetbsdlikeNetbsdNapiAddon, s.rawAddress.toString(), len.toLong().toString()).toLong())

public actual fun estrlcpy(dst: MutPtr, src: ConstPtr, len: SizeT): SizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdEstrlcpy(unixBsdNetbsdlikeNetbsdNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun estrlcat(dst: MutPtr, src: ConstPtr, len: SizeT): SizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdEstrlcat(unixBsdNetbsdlikeNetbsdNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun estrtoi(nptr: ConstPtr, base: CInt, lo: IntmaxT, hi: IntmaxT): IntmaxT =
    wasmLibcUnixBsdNetbsdlikeNetbsdEstrtoi(unixBsdNetbsdlikeNetbsdNapiAddon, nptr.rawAddress.toString(), base.toInt(), lo.toString(), hi.toString()).toLong()

public actual fun estrtou(nptr: ConstPtr, base: CInt, lo: UintmaxT, hi: UintmaxT): UintmaxT =
    wasmLibcUnixBsdNetbsdlikeNetbsdEstrtou(unixBsdNetbsdlikeNetbsdNapiAddon, nptr.rawAddress.toString(), base.toInt(), lo.toLong().toString(), hi.toLong().toString()).toULong()

public actual fun easprintf(string: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdEasprintf(unixBsdNetbsdlikeNetbsdNapiAddon, string.rawAddress.toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun evasprintf(string: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdEvasprintf(unixBsdNetbsdlikeNetbsdNapiAddon, string.rawAddress.toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun esetfunc(cb: CFnPtr?): CFnPtr? =
    (wasmLibcUnixBsdNetbsdlikeNetbsdEsetfunc(unixBsdNetbsdlikeNetbsdNapiAddon, (cb?.rawAddress ?: 0L).toString()).toLong()).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

public actual fun securePath(path: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSecurePath(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString()).toCInt()

public actual fun snprintb(buf: MutPtr, buflen: SizeT, fmt: ConstPtr, value: ULong): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSnprintb(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), fmt.rawAddress.toString(), value.toLong().toString()).toCInt()

public actual fun snprintbM(buf: MutPtr, buflen: SizeT, fmt: ConstPtr, value: ULong, max: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSnprintbM(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), fmt.rawAddress.toString(), value.toLong().toString(), max.toLong().toString()).toCInt()

public actual fun getbootfile(): ConstPtr =
    ConstPtr(wasmLibcUnixBsdNetbsdlikeNetbsdGetbootfile(unixBsdNetbsdlikeNetbsdNapiAddon).toLong())

public actual fun getbyteorder(): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetbyteorder(unixBsdNetbsdlikeNetbsdNapiAddon).toCInt()

public actual fun getdiskrawname(buf: MutPtr, buflen: SizeT, name: ConstPtr): ConstPtr =
    ConstPtr(wasmLibcUnixBsdNetbsdlikeNetbsdGetdiskrawname(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), name.rawAddress.toString()).toLong())

public actual fun getdiskcookedname(buf: MutPtr, buflen: SizeT, name: ConstPtr): ConstPtr =
    ConstPtr(wasmLibcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), name.rawAddress.toString()).toLong())

public actual fun getfsspecname(buf: MutPtr, buflen: SizeT, spec: ConstPtr): ConstPtr =
    ConstPtr(wasmLibcUnixBsdNetbsdlikeNetbsdGetfsspecname(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), spec.rawAddress.toString()).toLong())

public actual fun strpct(buf: MutPtr, bufsiz: SizeT, numerator: UintmaxT, denominator: UintmaxT, precision: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdStrpct(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), bufsiz.toLong().toString(), numerator.toLong().toString(), denominator.toLong().toString(), precision.toLong().toString()).toLong())

public actual fun strspct(buf: MutPtr, bufsiz: SizeT, numerator: IntmaxT, denominator: IntmaxT, precision: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdStrspct(unixBsdNetbsdlikeNetbsdNapiAddon, buf.rawAddress.toString(), bufsiz.toLong().toString(), numerator.toString(), denominator.toString(), precision.toLong().toString()).toLong())

public actual fun login(ut: ConstPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdLogin(unixBsdNetbsdlikeNetbsdNapiAddon, ut.rawAddress.toString())
}

public actual fun loginx(ut: ConstPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdLoginx(unixBsdNetbsdlikeNetbsdNapiAddon, ut.rawAddress.toString())
}

public actual fun logout(line: ConstPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdLogout(unixBsdNetbsdlikeNetbsdNapiAddon, line.rawAddress.toString())
}

public actual fun logoutx(line: ConstPtr, status: CInt, tpe: CInt) {
    wasmLibcUnixBsdNetbsdlikeNetbsdLogoutx(unixBsdNetbsdlikeNetbsdNapiAddon, line.rawAddress.toString(), status.toInt(), tpe.toInt())
}

public actual fun logwtmp(line: ConstPtr, name: ConstPtr, host: ConstPtr) {
    wasmLibcUnixBsdNetbsdlikeNetbsdLogwtmp(unixBsdNetbsdlikeNetbsdNapiAddon, line.rawAddress.toString(), name.rawAddress.toString(), host.rawAddress.toString())
}

public actual fun logwtmpx(line: ConstPtr, name: ConstPtr, host: ConstPtr, status: CInt, tpe: CInt) {
    wasmLibcUnixBsdNetbsdlikeNetbsdLogwtmpx(unixBsdNetbsdlikeNetbsdNapiAddon, line.rawAddress.toString(), name.rawAddress.toString(), host.rawAddress.toString(), status.toInt(), tpe.toInt())
}

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdGetxattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdLgetxattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdFgetxattr(unixBsdNetbsdlikeNetbsdNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdSetxattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLsetxattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdFsetxattr(unixBsdNetbsdlikeNetbsdNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdListxattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdLlistxattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdFlistxattr(unixBsdNetbsdlikeNetbsdNapiAddon, filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdRemovexattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdLremovexattr(unixBsdNetbsdlikeNetbsdNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun fremovexattr(fd: CInt, path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdFremovexattr(unixBsdNetbsdlikeNetbsdNapiAddon, fd.toInt(), path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun stringToFlags(stringP: MutPtr, setp: MutPtr, clrp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdStringToFlags(unixBsdNetbsdlikeNetbsdNapiAddon, stringP.rawAddress.toString(), setp.rawAddress.toString(), clrp.rawAddress.toString()).toCInt()

public actual fun flagsToString(flags: CUlong, def: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdFlagsToString(unixBsdNetbsdlikeNetbsdNapiAddon, flags.toLong().toString(), def.rawAddress.toString()).toCInt()

public actual fun kinfoGetvmmap(pid: PidT, cntp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(unixBsdNetbsdlikeNetbsdNapiAddon, pid, cntp.rawAddress.toString()).toLong())

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    wasmLibcUnixBsdNetbsdlikeNetbsdBacktrace(unixBsdNetbsdlikeNetbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(unixBsdNetbsdlikeNetbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString()).toLong())

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(unixBsdNetbsdlikeNetbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt()).toCInt()

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(unixBsdNetbsdlikeNetbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString(), fmt.rawAddress.toString()).toLong())

public actual fun backtraceSymbolsFdFmt(addrlist: ConstPtr, len: SizeT, fd: CInt, fmt: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(unixBsdNetbsdlikeNetbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt(), fmt.rawAddress.toString()).toCInt()
