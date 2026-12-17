@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixHaikuNapiAddon(): JsAny?

private val unixHaikuNapiAddon: JsAny? = loadUnixHaikuNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuGetrlimit(p0, p1)")
private external fun wasmLibcUnixHaikuGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSetrlimit(p0, p1)")
private external fun wasmLibcUnixHaikuSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuGetpriority(p0, p1)")
private external fun wasmLibcUnixHaikuGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon) => addon.libcUnixHaikuEndusershell()")
private external fun wasmLibcUnixHaikuEndusershell(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixHaikuGetpass(p0)")
private external fun wasmLibcUnixHaikuGetpass(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHaikuGetusershell()")
private external fun wasmLibcUnixHaikuGetusershell(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHaikuIssetugid()")
private external fun wasmLibcUnixHaikuIssetugid(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixHaikuSetusershell()")
private external fun wasmLibcUnixHaikuSetusershell(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuFutimens(p0, p1)")
private external fun wasmLibcUnixHaikuFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixHaikuStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixHaikuErrnop()")
private external fun wasmLibcUnixHaikuErrnop(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHaikuAbs(p0)")
private external fun wasmLibcUnixHaikuAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuLabs(p0)")
private external fun wasmLibcUnixHaikuLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHaikuRand()")
private external fun wasmLibcUnixHaikuRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSrand(p0)")
private external fun wasmLibcUnixHaikuSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcUnixHaikuGetifaddrs(p0)")
private external fun wasmLibcUnixHaikuGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuFreeifaddrs(p0)")
private external fun wasmLibcUnixHaikuFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuPpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuPpoll(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixHaikuGetspent()")
private external fun wasmLibcUnixHaikuGetspent(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuGetspentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuGetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixHaikuSetspent()")
private external fun wasmLibcUnixHaikuSetspent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHaikuEndspent()")
private external fun wasmLibcUnixHaikuEndspent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixHaikuGetspnam(p0)")
private external fun wasmLibcUnixHaikuGetspnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuGetspnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuGetspnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSgetspent(p0)")
private external fun wasmLibcUnixHaikuSgetspent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuSgetspentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuSgetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuFgetspent(p0)")
private external fun wasmLibcUnixHaikuFgetspent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuFgetspentR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuFgetspentR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixHaikuMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSemDestroy(p0)")
private external fun wasmLibcUnixHaikuSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSemInit(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuClockGetres(p0, p1)")
private external fun wasmLibcUnixHaikuClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuClockGettime(p0, p1)")
private external fun wasmLibcUnixHaikuClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuClockSettime(p0, p1)")
private external fun wasmLibcUnixHaikuClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixHaikuClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuValloc(p0)")
private external fun wasmLibcUnixHaikuValloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuMallocUsableSize(p0)")
private external fun wasmLibcUnixHaikuMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuMemalign(p0, p1)")
private external fun wasmLibcUnixHaikuMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSetgroups(p0, p1)")
private external fun wasmLibcUnixHaikuSetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuInitgroups(p0, p1)")
private external fun wasmLibcUnixHaikuInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHaikuIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHaikuIoctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuMprotect(p0, p1, p2)")
private external fun wasmLibcUnixHaikuMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuDirfd(p0)")
private external fun wasmLibcUnixHaikuDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHaikuGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHaikuGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPthreadSigqueue(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPthreadSigqueue(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixHaikuPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPthreadSpinLock(p0)")
private external fun wasmLibcUnixHaikuPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixHaikuPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixHaikuPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuGlobfree(p0)")
private external fun wasmLibcUnixHaikuGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuGettimeofday(p0, p1)")
private external fun wasmLibcUnixHaikuGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixHaikuShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuShmUnlink(p0)")
private external fun wasmLibcUnixHaikuShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSeekdir(p0, p1)")
private external fun wasmLibcUnixHaikuSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixHaikuTelldir(p0)")
private external fun wasmLibcUnixHaikuTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuMadvise(p0, p1, p2)")
private external fun wasmLibcUnixHaikuMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuMsync(p0, p1, p2)")
private external fun wasmLibcUnixHaikuMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNlLanginfo(p0)")
private external fun wasmLibcUnixHaikuNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuBind(p0, p1, p2)")
private external fun wasmLibcUnixHaikuBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuWritev(p0, p1, p2)")
private external fun wasmLibcUnixHaikuWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuReadv(p0, p1, p2)")
private external fun wasmLibcUnixHaikuReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixHaikuRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixHaikuExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSigaltstack(p0, p1)")
private external fun wasmLibcUnixHaikuSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSigsuspend(p0)")
private external fun wasmLibcUnixHaikuSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSemClose(p0)")
private external fun wasmLibcUnixHaikuSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHaikuGetdtablesize()")
private external fun wasmLibcUnixHaikuGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixHaikuSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixHaikuSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuGetgrnam(p0)")
private external fun wasmLibcUnixHaikuGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadKill(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSemUnlink(p0)")
private external fun wasmLibcUnixHaikuSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixHaikuGetpwent()")
private external fun wasmLibcUnixHaikuGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHaikuSetpwent()")
private external fun wasmLibcUnixHaikuSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHaikuEndpwent()")
private external fun wasmLibcUnixHaikuEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHaikuEndgrent()")
private external fun wasmLibcUnixHaikuEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHaikuGetgrent()")
private external fun wasmLibcUnixHaikuGetgrent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHaikuSetgrent()")
private external fun wasmLibcUnixHaikuSetgrent(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSigwait(p0, p1)")
private external fun wasmLibcUnixHaikuSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuGetgrgid(p0)")
private external fun wasmLibcUnixHaikuGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPopen(p0, p1)")
private external fun wasmLibcUnixHaikuPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSethostname(p0, p1)")
private external fun wasmLibcUnixHaikuSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuUname(p0)")
private external fun wasmLibcUnixHaikuUname(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHaikuGetutxent()")
private external fun wasmLibcUnixHaikuGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHaikuGetutxid(p0)")
private external fun wasmLibcUnixHaikuGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuGetutxline(p0)")
private external fun wasmLibcUnixHaikuGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuPututxline(p0)")
private external fun wasmLibcUnixHaikuPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHaikuSetutxent()")
private external fun wasmLibcUnixHaikuSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHaikuEndutxent()")
private external fun wasmLibcUnixHaikuEndutxent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixHaikuSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuGetitimer(p0, p1)")
private external fun wasmLibcUnixHaikuGetitimer(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSetitimer(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuRegcomp(p0, p1, p2)")
private external fun wasmLibcUnixHaikuRegcomp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuRegfree(p0)")
private external fun wasmLibcUnixHaikuRegfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuMsgctl(p0, p1, p2)")
private external fun wasmLibcUnixHaikuMsgctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuMsgget(p0, p1)")
private external fun wasmLibcUnixHaikuMsgget(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuMsgrcv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuMsgrcv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuMsgsnd(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuMsgsnd(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSemget(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSemget(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixHaikuSemctl(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixHaikuSemctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuSemop(p0, p1, p2)")
private external fun wasmLibcUnixHaikuSemop(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuFtok(p0, p1)")
private external fun wasmLibcUnixHaikuFtok(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuMemrchr(p0, p1, p2)")
private external fun wasmLibcUnixHaikuMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuLsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuLsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuLfind(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuLfind(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuHcreate(p0)")
private external fun wasmLibcUnixHaikuHcreate(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHaikuHdestroy()")
private external fun wasmLibcUnixHaikuHdestroy(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuHsearch(p0, p1)")
private external fun wasmLibcUnixHaikuHsearch(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon) => addon.libcUnixHaikuDrand48()")
private external fun wasmLibcUnixHaikuDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcUnixHaikuErand48(p0)")
private external fun wasmLibcUnixHaikuErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon) => addon.libcUnixHaikuLrand48()")
private external fun wasmLibcUnixHaikuLrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNrand48(p0)")
private external fun wasmLibcUnixHaikuNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHaikuMrand48()")
private external fun wasmLibcUnixHaikuMrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHaikuJrand48(p0)")
private external fun wasmLibcUnixHaikuJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuSrand48(p0)")
private external fun wasmLibcUnixHaikuSrand48(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHaikuSeed48(p0)")
private external fun wasmLibcUnixHaikuSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuLcong48(p0)")
private external fun wasmLibcUnixHaikuLcong48(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixHaikuClearenv()")
private external fun wasmLibcUnixHaikuClearenv(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuCtermid(p0)")
private external fun wasmLibcUnixHaikuCtermid(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixHaikuSync()")
private external fun wasmLibcUnixHaikuSync(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixHaikuGetpagesize()")
private external fun wasmLibcUnixHaikuGetpagesize(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuBrk(p0)")
private external fun wasmLibcUnixHaikuBrk(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuSbrk(p0)")
private external fun wasmLibcUnixHaikuSbrk(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixHaikuPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixHaikuPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixHaikuPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixHaikuPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixHaikuPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuGetoptLong(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuGetoptLong(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuStrcasecmpL(p0, p1, p2)")
private external fun wasmLibcUnixHaikuStrcasecmpL(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuStrncasecmpL(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuStrncasecmpL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuGetentropy(p0, p1)")
private external fun wasmLibcUnixHaikuGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadGetattrNp(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadGetattrNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixHaikuPthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuPthreadSetnameNp(p0, p1)")
private external fun wasmLibcUnixHaikuPthreadSetnameNp(addon: JsAny?, p0: String, p1: String): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixHaikuGetrlimit(unixHaikuNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixHaikuSetrlimit(unixHaikuNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixHaikuGetpriority(unixHaikuNapiAddon, which.toInt(), who).toCInt()

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    wasmLibcUnixHaikuSetpriority(unixHaikuNapiAddon, which.toInt(), who, priority.toInt()).toCInt()

public actual fun endusershell() {
    wasmLibcUnixHaikuEndusershell(unixHaikuNapiAddon)
}

public actual fun getpass(prompt: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetpass(unixHaikuNapiAddon, prompt.rawAddress.toString()).toLong())

public actual fun getusershell(): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetusershell(unixHaikuNapiAddon).toLong())

public actual fun issetugid(): CInt =
    wasmLibcUnixHaikuIssetugid(unixHaikuNapiAddon).toCInt()

public actual fun setusershell() {
    wasmLibcUnixHaikuSetusershell(unixHaikuNapiAddon)
}

public actual fun utimensat(fd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixHaikuUtimensat(unixHaikuNapiAddon, fd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixHaikuFutimens(unixHaikuNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixHaikuStrerrorR(unixHaikuNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun errnop(): MutPtr =
    MutPtr(wasmLibcUnixHaikuErrnop(unixHaikuNapiAddon).toLong())

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixHaikuAbs(unixHaikuNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixHaikuLabs(unixHaikuNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixHaikuRand(unixHaikuNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixHaikuSrand(unixHaikuNapiAddon, seed.toInt())
}

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcUnixHaikuGetifaddrs(unixHaikuNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcUnixHaikuFreeifaddrs(unixHaikuNapiAddon, ifa.rawAddress.toString())
}

public actual fun ppoll(fds: MutPtr, numfds: NfdsT, timeout: ConstPtr, sigMask: ConstPtr): CInt =
    wasmLibcUnixHaikuPpoll(unixHaikuNapiAddon, fds.rawAddress.toString(), numfds.toLong().toString(), timeout.rawAddress.toString(), sigMask.rawAddress.toString()).toCInt()

public actual fun getspent(): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetspent(unixHaikuNapiAddon).toLong())

public actual fun getspentR(pwd: MutPtr, buf: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasmLibcUnixHaikuGetspentR(unixHaikuNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()).toCInt()

public actual fun setspent() {
    wasmLibcUnixHaikuSetspent(unixHaikuNapiAddon)
}

public actual fun endspent() {
    wasmLibcUnixHaikuEndspent(unixHaikuNapiAddon)
}

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetspnam(unixHaikuNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getspnamR(name: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasmLibcUnixHaikuGetspnamR(unixHaikuNapiAddon, name.rawAddress.toString(), spwd.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()).toCInt()

public actual fun sgetspent(line: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuSgetspent(unixHaikuNapiAddon, line.rawAddress.toString()).toLong())

public actual fun sgetspentR(line: ConstPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasmLibcUnixHaikuSgetspentR(unixHaikuNapiAddon, line.rawAddress.toString(), spwd.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()).toCInt()

public actual fun fgetspent(file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuFgetspent(unixHaikuNapiAddon, file.rawAddress.toString()).toLong())

public actual fun fgetspentR(file: MutPtr, spwd: MutPtr, buffer: MutPtr, bufferSize: SizeT, res: MutPtr): CInt =
    wasmLibcUnixHaikuFgetspentR(unixHaikuNapiAddon, file.rawAddress.toString(), spwd.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), res.rawAddress.toString()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixHaikuMkfifoat(unixHaikuNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixHaikuMknodat(unixHaikuNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixHaikuSemDestroy(unixHaikuNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixHaikuSemInit(unixHaikuNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixHaikuClockGetres(unixHaikuNapiAddon, clkId, tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixHaikuClockGettime(unixHaikuNapiAddon, clkId, tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixHaikuClockSettime(unixHaikuNapiAddon, clkId, tp.rawAddress.toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixHaikuClockGetcpuclockid(unixHaikuNapiAddon, pid, clkId.rawAddress.toString()).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadCreate(unixHaikuNapiAddon, thread.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadAttrGetguardsize(unixHaikuNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixHaikuPthreadAttrSetguardsize(unixHaikuNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadAttrGetstack(unixHaikuNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadCondattrGetclock(unixHaikuNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixHaikuPthreadCondattrSetclock(unixHaikuNapiAddon, attr.rawAddress.toString(), clockId).toCInt()

public actual fun valloc(numBytes: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHaikuValloc(unixHaikuNapiAddon, numBytes.toLong().toString()).toLong())

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasmLibcUnixHaikuMallocUsableSize(unixHaikuNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHaikuMemalign(unixHaikuNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasmLibcUnixHaikuSetgroups(unixHaikuNapiAddon, ngroups.toInt(), ptr.rawAddress.toString()).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasmLibcUnixHaikuInitgroups(unixHaikuNapiAddon, name.rawAddress.toString(), basegid.toInt()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHaikuIoctl(unixHaikuNapiAddon, fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixHaikuMprotect(unixHaikuNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixHaikuDirfd(unixHaikuNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixHaikuGetnameinfo(unixHaikuNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixHaikuPthreadMutexTimedlock(unixHaikuNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasmLibcUnixHaikuPthreadSigqueue(unixHaikuNapiAddon, thread.toLong().toString(), sig.toInt(), valueAddr.toString()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixHaikuPthreadSpinInit(unixHaikuNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadSpinDestroy(unixHaikuNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadSpinLock(unixHaikuNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadSpinTrylock(unixHaikuNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadSpinUnlock(unixHaikuNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixHaikuWaitid(unixHaikuNapiAddon, idtype.toInt(), id, infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixHaikuGlob(unixHaikuNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixHaikuGlobfree(unixHaikuNapiAddon, pglob.rawAddress.toString())
}

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixHaikuGettimeofday(unixHaikuNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixHaikuPosixMadvise(unixHaikuNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    wasmLibcUnixHaikuPosixFadvise(unixHaikuNapiAddon, fd.toInt(), offset.toString(), len.toString(), advice.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixHaikuPosixFallocate(unixHaikuNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixHaikuShmOpen(unixHaikuNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixHaikuShmUnlink(unixHaikuNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixHaikuSeekdir(unixHaikuNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixHaikuTelldir(unixHaikuNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixHaikuMadvise(unixHaikuNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixHaikuMsync(unixHaikuNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixHaikuRecvfrom(unixHaikuNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixHaikuNlLanginfo(unixHaikuNapiAddon, item.toInt()).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixHaikuBind(unixHaikuNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun accept4(socket: CInt, address: MutPtr, addressLength: MutPtr, flags: CInt): CInt =
    wasmLibcUnixHaikuAccept4(unixHaikuNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLength.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    wasmLibcUnixHaikuWritev(unixHaikuNapiAddon, fd.toInt(), iov.rawAddress.toString(), count.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, count: CInt): SsizeT =
    wasmLibcUnixHaikuReadv(unixHaikuNapiAddon, fd.toInt(), iov.rawAddress.toString(), count.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixHaikuSendmsg(unixHaikuNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixHaikuRecvmsg(unixHaikuNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, environment: ConstPtr): CInt =
    wasmLibcUnixHaikuExecvpe(unixHaikuNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), environment.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHaikuGetgrgidR(unixHaikuNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrouplist(user: ConstPtr, basegroup: GidT, grouplist: MutPtr, groupcount: MutPtr): CInt =
    wasmLibcUnixHaikuGetgrouplist(unixHaikuNapiAddon, user.rawAddress.toString(), basegroup.toInt(), grouplist.rawAddress.toString(), groupcount.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixHaikuSigaltstack(unixHaikuNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixHaikuSigsuspend(unixHaikuNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixHaikuSemClose(unixHaikuNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixHaikuGetdtablesize(unixHaikuNapiAddon).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHaikuGetgrnamR(unixHaikuNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadSigmask(unixHaikuNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixHaikuSemOpen(unixHaikuNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetgrnam(unixHaikuNapiAddon, name.rawAddress.toString()).toLong())

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixHaikuPthreadKill(unixHaikuNapiAddon, thread.toLong().toString(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixHaikuSemUnlink(unixHaikuNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHaikuGetpwnamR(unixHaikuNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixHaikuGetpwuidR(unixHaikuNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetpwent(unixHaikuNapiAddon).toLong())

public actual fun setpwent() {
    wasmLibcUnixHaikuSetpwent(unixHaikuNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixHaikuEndpwent(unixHaikuNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixHaikuEndgrent(unixHaikuNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetgrent(unixHaikuNapiAddon).toLong())

public actual fun setgrent() {
    wasmLibcUnixHaikuSetgrent(unixHaikuNapiAddon)
}

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixHaikuSigwait(unixHaikuNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixHaikuPthreadAtfork(unixHaikuNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetgrgid(unixHaikuNapiAddon, gid.toInt()).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuPopen(unixHaikuNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixHaikuSethostname(unixHaikuNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixHaikuUname(unixHaikuNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetutxent(unixHaikuNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetutxid(unixHaikuNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuGetutxline(unixHaikuNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuPututxline(unixHaikuNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixHaikuSetutxent(unixHaikuNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixHaikuEndutxent(unixHaikuNapiAddon)
}

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixHaikuFaccessat(unixHaikuNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixHaikuSigtimedwait(unixHaikuNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixHaikuSigwaitinfo(unixHaikuNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixHaikuGetitimer(unixHaikuNapiAddon, which.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixHaikuSetitimer(unixHaikuNapiAddon, which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasmLibcUnixHaikuRegcomp(unixHaikuNapiAddon, preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixHaikuRegexec(unixHaikuNapiAddon, preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixHaikuRegerror(unixHaikuNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixHaikuRegfree(unixHaikuNapiAddon, preg.rawAddress.toString())
}

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixHaikuMsgctl(unixHaikuNapiAddon, msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasmLibcUnixHaikuMsgget(unixHaikuNapiAddon, key, msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtype: CLong, msgflg: CInt): SsizeT =
    wasmLibcUnixHaikuMsgrcv(unixHaikuNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgtype.toLong().toString(), msgflg.toInt()).toLong().toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasmLibcUnixHaikuMsgsnd(unixHaikuNapiAddon, msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    wasmLibcUnixHaikuSemget(unixHaikuNapiAddon, key, nsems.toInt(), semflg.toInt()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixHaikuSemctl(unixHaikuNapiAddon, semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasmLibcUnixHaikuSemop(unixHaikuNapiAddon, semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasmLibcUnixHaikuFtok(unixHaikuNapiAddon, pathname.rawAddress.toString(), projId.toInt())

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHaikuMemrchr(unixHaikuNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixHaikuLsearch(unixHaikuNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixHaikuLfind(unixHaikuNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun hcreate(nelt: SizeT): CInt =
    wasmLibcUnixHaikuHcreate(unixHaikuNapiAddon, nelt.toLong().toString()).toCInt()

public actual fun hdestroy() {
    wasmLibcUnixHaikuHdestroy(unixHaikuNapiAddon)
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(wasmLibcUnixHaikuHsearch(unixHaikuNapiAddon, entryAddr.toString(), action.toInt()).toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun drand48(): CDouble =
    wasmLibcUnixHaikuDrand48(unixHaikuNapiAddon).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    wasmLibcUnixHaikuErand48(unixHaikuNapiAddon, xseed.rawAddress.toString()).toCDouble()

public actual fun lrand48(): CLong =
    wasmLibcUnixHaikuLrand48(unixHaikuNapiAddon).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    wasmLibcUnixHaikuNrand48(unixHaikuNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun mrand48(): CLong =
    wasmLibcUnixHaikuMrand48(unixHaikuNapiAddon).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    wasmLibcUnixHaikuJrand48(unixHaikuNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    wasmLibcUnixHaikuSrand48(unixHaikuNapiAddon, seed.toLong().toString())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuSeed48(unixHaikuNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun lcong48(p: MutPtr) {
    wasmLibcUnixHaikuLcong48(unixHaikuNapiAddon, p.rawAddress.toString())
}

public actual fun clearenv(): CInt =
    wasmLibcUnixHaikuClearenv(unixHaikuNapiAddon).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuCtermid(unixHaikuNapiAddon, s.rawAddress.toString()).toLong())

public actual fun sync() {
    wasmLibcUnixHaikuSync(unixHaikuNapiAddon)
}

public actual fun getpagesize(): CInt =
    wasmLibcUnixHaikuGetpagesize(unixHaikuNapiAddon).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    wasmLibcUnixHaikuBrk(unixHaikuNapiAddon, addr.rawAddress.toString()).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasmLibcUnixHaikuSbrk(unixHaikuNapiAddon, increment.toLong().toString()).toLong())

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixHaikuPosixSpawn(unixHaikuNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnp(unixHaikuNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnFileActionsInit(unixHaikuNapiAddon, fileActions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnFileActionsDestroy(unixHaikuNapiAddon, fileActions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixHaikuPosixSpawnFileActionsAddopen(unixHaikuNapiAddon, fileActions.rawAddress.toString(), fildes.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    wasmLibcUnixHaikuPosixSpawnFileActionsAddclose(unixHaikuNapiAddon, fileActions.rawAddress.toString(), fildes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    wasmLibcUnixHaikuPosixSpawnFileActionsAdddup2(unixHaikuNapiAddon, fileActions.rawAddress.toString(), fildes.toInt(), newfildes.toInt()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrInit(unixHaikuNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrDestroy(unixHaikuNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrGetflags(unixHaikuNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixHaikuPosixSpawnattrSetflags(unixHaikuNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrGetpgroup(unixHaikuNapiAddon, attr.rawAddress.toString(), pgroup.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    wasmLibcUnixHaikuPosixSpawnattrSetpgroup(unixHaikuNapiAddon, attr.rawAddress.toString(), pgroup).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrGetsigdefault(unixHaikuNapiAddon, attr.rawAddress.toString(), sigdefault.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrSetsigdefault(unixHaikuNapiAddon, attr.rawAddress.toString(), sigdefault.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrGetsigmask(unixHaikuNapiAddon, attr.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixHaikuPosixSpawnattrSetsigmask(unixHaikuNapiAddon, attr.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasmLibcUnixHaikuGetoptLong(unixHaikuNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    wasmLibcUnixHaikuStrcasecmpL(unixHaikuNapiAddon, string1.rawAddress.toString(), string2.rawAddress.toString(), locale.rawAddress.toString()).toCInt()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    wasmLibcUnixHaikuStrncasecmpL(unixHaikuNapiAddon, string1.rawAddress.toString(), string2.rawAddress.toString(), length.toLong().toString(), locale.rawAddress.toString()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixHaikuGetentropy(unixHaikuNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun memmem(source: ConstPtr, sourceLength: SizeT, search: ConstPtr, searchLength: SizeT): MutPtr =
    MutPtr(wasmLibcUnixHaikuMemmem(unixHaikuNapiAddon, source.rawAddress.toString(), sourceLength.toLong().toString(), search.rawAddress.toString(), searchLength.toLong().toString()).toLong())

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixHaikuPthreadGetattrNp(unixHaikuNapiAddon, thread.toLong().toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, buffer: MutPtr, length: SizeT): CInt =
    wasmLibcUnixHaikuPthreadGetnameNp(unixHaikuNapiAddon, thread.toLong().toString(), buffer.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasmLibcUnixHaikuPthreadSetnameNp(unixHaikuNapiAddon, thread.toLong().toString(), name.rawAddress.toString()).toCInt()
