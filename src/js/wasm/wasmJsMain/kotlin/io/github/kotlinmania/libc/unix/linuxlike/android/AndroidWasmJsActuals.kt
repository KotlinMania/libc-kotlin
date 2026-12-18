@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeAndroidNapiAddon(): JsAny?

private val unixLinuxlikeAndroidNapiAddon: JsAny? = loadUnixLinuxlikeAndroidNapiAddon()

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidSetgrent()")
private external fun wasmLibcUnixLinuxlikeAndroidSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidEndgrent()")
private external fun wasmLibcUnixLinuxlikeAndroidEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidGetgrent()")
private external fun wasmLibcUnixLinuxlikeAndroidGetgrent(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidGetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidGetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSetrlimit64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSetrlimit64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidPrlimit(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidPrlimit(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidPrlimit64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidPrlimit64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidGettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidMlock2(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidMlock2(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidMadvise(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidMsync(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidMprotect(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeAndroidGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeAndroidGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String, p6: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeAndroidProcessVmReadv(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeAndroidProcessVmReadv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeAndroidProcessVmWritev(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeAndroidProcessVmWritev(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeAndroidPtrace(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeAndroidPtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidGetpriority(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSchedCpualloc(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedCpualloc(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSchedCpufree(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedCpufree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSchedCpucount(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedCpucount(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidSchedGetcpu()")
private external fun wasmLibcUnixLinuxlikeAndroidSchedGetcpu(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidMallinfo(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidMallinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidMallocInfo(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidMallocInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidMallocUsableSize(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidUtmpname(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidUtmpname(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidSetutent()")
private external fun wasmLibcUnixLinuxlikeAndroidSetutent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidGetutent()")
private external fun wasmLibcUnixLinuxlikeAndroidGetutent(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSeekdir(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidTelldir(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidFallocate(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidFallocate(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidFallocate64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidFallocate64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidPosixFallocate64(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidPosixFallocate64(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidGetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidGetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidLgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidLgetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidFgetxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidFgetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidSetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidSetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidLsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidLsetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidFsetxattr(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidFsetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidListxattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidListxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidLlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidLlistxattr(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidFlistxattr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidFlistxattr(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidRemovexattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidRemovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidLremovexattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidLremovexattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidFremovexattr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidFremovexattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidSignalfd(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidSignalfd(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidTimerfdCreate(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidTimerfdCreate(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidTimerfdGettime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidTimerfdGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidTimerfdSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidTimerfdSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeAndroidSyscall(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeAndroidSyscall(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidSchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidEpollCreate(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidEpollCreate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidEpollCreate1(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidEpollCreate1(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidEpollWait(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidEpollWait(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidEpollCtl(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidEpollCtl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidUnshare(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidUnshare(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidUmount(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidUmount(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidTee(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidTee(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeAndroidSplice(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeAndroidSplice(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidEventfd(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidEventfd(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidEventfdRead(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidEventfdRead(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidEventfdWrite(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidEventfdWrite(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSemTimedwait(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSemGetvalue(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSchedSetparam(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSetns(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSetns(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSwapoff(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSwapoff(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidVmsplice(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidVmsplice(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidMount(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidMount(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidPersonality(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidPersonality(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeAndroidPrctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeAndroidPrctl(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSchedGetparam(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidPpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidPpoll(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixLinuxlikeAndroidClone(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixLinuxlikeAndroidClone(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: Int, p5: String, p6: String, p7: String, p8: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSchedGetscheduler(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSethostname(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSysinfo(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSysinfo(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidUmount2(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidUmount2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSwapon(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSwapon(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidSendfile(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidSendfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidSendfile64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidSendfile64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSetfsgid(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSetfsgid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSetfsuid(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSetfsuid(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSigsuspend(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSigaltstack(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSemClose(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeAndroidSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeAndroidSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidGetgrnam(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSemUnlink(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidDaemon(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSigwait(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidGetgrgid(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidInitgroups(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidPopen(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidErrno()")
private external fun wasmLibcUnixLinuxlikeAndroidErrno(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidInotifyRmWatch(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidInotifyRmWatch(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidInotifyInit()")
private external fun wasmLibcUnixLinuxlikeAndroidInotifyInit(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidInotifyInit1(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidInotifyInit1(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidInotifyAddWatch(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidInotifyAddWatch(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidRegcomp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidRegcomp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidRegfree(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidRegfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidAndroidSetAbortMessage(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidAndroidSetAbortMessage(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidGettid()")
private external fun wasmLibcUnixLinuxlikeAndroidGettid(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidTgkill(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidTgkill(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidGetauxval(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidGetauxval(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidGetentropy(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSystemPropertySet(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSystemPropertySet(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSystemPropertyGet(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSystemPropertyGet(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSystemPropertyFind(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSystemPropertyFind(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSystemPropertyFindNth(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSystemPropertyFindNth(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidSystemPropertyForeach(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidSystemPropertyForeach(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidArc4random()")
private external fun wasmLibcUnixLinuxlikeAndroidArc4random(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidArc4randomUniform(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidArc4randomUniform(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidDirname(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidBasename(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidGetoptLong(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidGetoptLong(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeAndroidSync()")
private external fun wasmLibcUnixLinuxlikeAndroidSync(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidSyncfs(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidSyncfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidFreadUnlocked(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidFreadUnlocked(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeAndroidFwriteUnlocked(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeAndroidFwriteUnlocked(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAndroidFflushUnlocked(p0)")
private external fun wasmLibcUnixLinuxlikeAndroidFflushUnlocked(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidFgetsUnlocked(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidFgetsUnlocked(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeAndroidKlogctl(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeAndroidKlogctl(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeAndroidMemfdCreate(p0, p1)")
private external fun wasmLibcUnixLinuxlikeAndroidMemfdCreate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeAndroidRenameat2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeAndroidRenameat2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

public actual fun setgrent() {
    wasmLibcUnixLinuxlikeAndroidSetgrent(unixLinuxlikeAndroidNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixLinuxlikeAndroidEndgrent(unixLinuxlikeAndroidNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidGetgrent(unixLinuxlikeAndroidNapiAddon).toLong())

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGetrlimit64(unixLinuxlikeAndroidNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSetrlimit64(unixLinuxlikeAndroidNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGetrlimit(unixLinuxlikeAndroidNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSetrlimit(unixLinuxlikeAndroidNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidPrlimit(unixLinuxlikeAndroidNapiAddon, pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()).toCInt()

public actual fun prlimit64(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidPrlimit64(unixLinuxlikeAndroidNapiAddon, pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikeAndroidStrerrorR(unixLinuxlikeAndroidNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGettimeofday(unixLinuxlikeAndroidNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidMlock2(unixLinuxlikeAndroidNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidMadvise(unixLinuxlikeAndroidNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidMsync(unixLinuxlikeAndroidNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidMprotect(unixLinuxlikeAndroidNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidGetnameinfo(unixLinuxlikeAndroidNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidPreadv(unixLinuxlikeAndroidNapiAddon, fd.toInt(), iov.rawAddress.toString(), count.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidPwritev(unixLinuxlikeAndroidNapiAddon, fd.toInt(), iov.rawAddress.toString(), count.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    wasmLibcUnixLinuxlikeAndroidProcessVmReadv(unixLinuxlikeAndroidNapiAddon, pid, localIov.rawAddress.toString(), localIovCount.toLong().toString(), remoteIov.rawAddress.toString(), remoteIovCount.toLong().toString(), flags.toLong().toString()).toLong().toIsize()

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    wasmLibcUnixLinuxlikeAndroidProcessVmWritev(unixLinuxlikeAndroidNapiAddon, pid, localIov.rawAddress.toString(), localIovCount.toLong().toString(), remoteIov.rawAddress.toString(), remoteIovCount.toLong().toString(), flags.toLong().toString()).toLong().toIsize()

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    wasmLibcUnixLinuxlikeAndroidPtrace(unixLinuxlikeAndroidNapiAddon, request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixLinuxlikeAndroidGetpriority(unixLinuxlikeAndroidNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSetpriority(unixLinuxlikeAndroidNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun schedCpualloc(count: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidSchedCpualloc(unixLinuxlikeAndroidNapiAddon, count.toLong().toString()).toLong())

public actual fun schedCpufree(set: MutPtr) {
    wasmLibcUnixLinuxlikeAndroidSchedCpufree(unixLinuxlikeAndroidNapiAddon, set.rawAddress.toString())
}

public actual fun schedCpucount(setsize: SizeT, set: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedCpucount(unixLinuxlikeAndroidNapiAddon, setsize.toLong().toString(), set.rawAddress.toString()).toCInt()

public actual fun schedGetcpu(): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedGetcpu(unixLinuxlikeAndroidNapiAddon).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixLinuxlikeAndroidMallinfo(unixLinuxlikeAndroidNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidMallocInfo(unixLinuxlikeAndroidNapiAddon, options.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    wasmLibcUnixLinuxlikeAndroidMallocUsableSize(unixLinuxlikeAndroidNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun utmpname(name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidUtmpname(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun setutent() {
    wasmLibcUnixLinuxlikeAndroidSetutent(unixLinuxlikeAndroidNapiAddon)
}

public actual fun getutent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidGetutent(unixLinuxlikeAndroidNapiAddon).toLong())

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixLinuxlikeAndroidSeekdir(unixLinuxlikeAndroidNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixLinuxlikeAndroidTelldir(unixLinuxlikeAndroidNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixLinuxlikeAndroidFallocate(unixLinuxlikeAndroidNapiAddon, fd.toInt(), mode.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixLinuxlikeAndroidFallocate64(unixLinuxlikeAndroidNapiAddon, fd.toInt(), mode.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixLinuxlikeAndroidPosixFallocate(unixLinuxlikeAndroidNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasmLibcUnixLinuxlikeAndroidPosixFallocate64(unixLinuxlikeAndroidNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidGetxattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidLgetxattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidFgetxattr(unixLinuxlikeAndroidNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSetxattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidLsetxattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidFsetxattr(unixLinuxlikeAndroidNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidListxattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidLlistxattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidFlistxattr(unixLinuxlikeAndroidNapiAddon, filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidRemovexattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidLremovexattr(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidFremovexattr(unixLinuxlikeAndroidNapiAddon, filedes.toInt(), name.rawAddress.toString()).toCInt()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSignalfd(unixLinuxlikeAndroidNapiAddon, fd.toInt(), mask.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun timerfdCreate(clock: ClockidT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidTimerfdCreate(unixLinuxlikeAndroidNapiAddon, clock.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currentValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidTimerfdGettime(unixLinuxlikeAndroidNapiAddon, fd.toInt(), currentValue.rawAddress.toString()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidTimerfdSettime(unixLinuxlikeAndroidNapiAddon, fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    wasmLibcUnixLinuxlikeAndroidSyscall(unixLinuxlikeAndroidNapiAddon, num.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedGetaffinity(unixLinuxlikeAndroidNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedSetaffinity(unixLinuxlikeAndroidNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidEpollCreate(unixLinuxlikeAndroidNapiAddon, size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidEpollCreate1(unixLinuxlikeAndroidNapiAddon, flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidEpollWait(unixLinuxlikeAndroidNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidEpollCtl(unixLinuxlikeAndroidNapiAddon, epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toString()).toCInt()

public actual fun unshare(flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidUnshare(unixLinuxlikeAndroidNapiAddon, flags.toInt()).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidUmount(unixLinuxlikeAndroidNapiAddon, target.rawAddress.toString()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedGetPriorityMax(unixLinuxlikeAndroidNapiAddon, policy.toInt()).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeAndroidTee(unixLinuxlikeAndroidNapiAddon, fdIn.toInt(), fdOut.toInt(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSettimeofday(unixLinuxlikeAndroidNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeAndroidSplice(unixLinuxlikeAndroidNapiAddon, fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidEventfd(unixLinuxlikeAndroidNapiAddon, initval.toInt(), flags.toInt()).toCInt()

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidEventfdRead(unixLinuxlikeAndroidNapiAddon, fd.toInt(), value.rawAddress.toString()).toCInt()

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    wasmLibcUnixLinuxlikeAndroidEventfdWrite(unixLinuxlikeAndroidNapiAddon, fd.toInt(), value.toLong().toString()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedRrGetInterval(unixLinuxlikeAndroidNapiAddon, pid, tp.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSemTimedwait(unixLinuxlikeAndroidNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSemGetvalue(unixLinuxlikeAndroidNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedSetparam(unixLinuxlikeAndroidNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun setns(fd: CInt, nstype: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSetns(unixLinuxlikeAndroidNapiAddon, fd.toInt(), nstype.toInt()).toCInt()

public actual fun swapoff(puath: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSwapoff(unixLinuxlikeAndroidNapiAddon, puath.rawAddress.toString()).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeAndroidVmsplice(unixLinuxlikeAndroidNapiAddon, fd.toInt(), iov.rawAddress.toString(), nrSegs.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidMount(unixLinuxlikeAndroidNapiAddon, src.rawAddress.toString(), target.rawAddress.toString(), fstype.rawAddress.toString(), flags.toLong().toString(), data.rawAddress.toString()).toCInt()

public actual fun personality(persona: CUint): CInt =
    wasmLibcUnixLinuxlikeAndroidPersonality(unixLinuxlikeAndroidNapiAddon, persona.toInt()).toCInt()

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeAndroidPrctl(unixLinuxlikeAndroidNapiAddon, option.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedGetparam(unixLinuxlikeAndroidNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidPpoll(unixLinuxlikeAndroidNapiAddon, fds.rawAddress.toString(), nfds.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeAndroidClone(unixLinuxlikeAndroidNapiAddon, cb.rawAddress.toString(), childStack.rawAddress.toString(), flags.toInt(), arg.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedGetscheduler(unixLinuxlikeAndroidNapiAddon, pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidClockNanosleep(unixLinuxlikeAndroidNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixLinuxlikeAndroidSethostname(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedGetPriorityMin(unixLinuxlikeAndroidNapiAddon, policy.toInt()).toCInt()

public actual fun sysinfo(info: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSysinfo(unixLinuxlikeAndroidNapiAddon, info.rawAddress.toString()).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidUmount2(unixLinuxlikeAndroidNapiAddon, target.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSwapon(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString(), swapflags.toInt()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSchedSetscheduler(unixLinuxlikeAndroidNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidSendfile(unixLinuxlikeAndroidNapiAddon, outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasmLibcUnixLinuxlikeAndroidSendfile64(unixLinuxlikeAndroidNapiAddon, outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()).toLong().toIsize()

public actual fun setfsgid(gid: GidT): CInt =
    wasmLibcUnixLinuxlikeAndroidSetfsgid(unixLinuxlikeAndroidNapiAddon, gid.toInt()).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    wasmLibcUnixLinuxlikeAndroidSetfsuid(unixLinuxlikeAndroidNapiAddon, uid.toInt()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSigsuspend(unixLinuxlikeAndroidNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGetgrgidR(unixLinuxlikeAndroidNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSigaltstack(unixLinuxlikeAndroidNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSemClose(unixLinuxlikeAndroidNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGetgrnamR(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidSemOpen(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidGetgrnam(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString()).toLong())

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSemUnlink(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidDaemon(unixLinuxlikeAndroidNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSigtimedwait(unixLinuxlikeAndroidNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSigwait(unixLinuxlikeAndroidNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidGetgrgid(unixLinuxlikeAndroidNapiAddon, gid.toInt()).toLong())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGetgrouplist(unixLinuxlikeAndroidNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasmLibcUnixLinuxlikeAndroidInitgroups(unixLinuxlikeAndroidNapiAddon, user.rawAddress.toString(), group.toInt()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidPopen(unixLinuxlikeAndroidNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidFaccessat(unixLinuxlikeAndroidNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidErrno(unixLinuxlikeAndroidNapiAddon).toLong())

public actual fun inotifyRmWatch(fd: CInt, wd: UInt): CInt =
    wasmLibcUnixLinuxlikeAndroidInotifyRmWatch(unixLinuxlikeAndroidNapiAddon, fd.toInt(), wd.toInt()).toCInt()

public actual fun inotifyInit(): CInt =
    wasmLibcUnixLinuxlikeAndroidInotifyInit(unixLinuxlikeAndroidNapiAddon).toCInt()

public actual fun inotifyInit1(flags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidInotifyInit1(unixLinuxlikeAndroidNapiAddon, flags.toInt()).toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    wasmLibcUnixLinuxlikeAndroidInotifyAddWatch(unixLinuxlikeAndroidNapiAddon, fd.toInt(), path.rawAddress.toString(), mask.toInt()).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidRegcomp(unixLinuxlikeAndroidNapiAddon, preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidRegexec(unixLinuxlikeAndroidNapiAddon, preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixLinuxlikeAndroidRegerror(unixLinuxlikeAndroidNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixLinuxlikeAndroidRegfree(unixLinuxlikeAndroidNapiAddon, preg.rawAddress.toString())
}

public actual fun androidSetAbortMessage(msg: ConstPtr) {
    wasmLibcUnixLinuxlikeAndroidAndroidSetAbortMessage(unixLinuxlikeAndroidNapiAddon, msg.rawAddress.toString())
}

public actual fun gettid(): PidT =
    wasmLibcUnixLinuxlikeAndroidGettid(unixLinuxlikeAndroidNapiAddon)

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidTgkill(unixLinuxlikeAndroidNapiAddon, tgid, tid, sig.toInt()).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    wasmLibcUnixLinuxlikeAndroidGetauxval(unixLinuxlikeAndroidNapiAddon, type.toLong().toString()).toULong().toCUlong()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeAndroidGetrandom(unixLinuxlikeAndroidNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikeAndroidGetentropy(unixLinuxlikeAndroidNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun systemPropertySet(name: ConstPtr, value: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSystemPropertySet(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun systemPropertyGet(name: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSystemPropertyGet(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun systemPropertyFind(name: ConstPtr): ConstPtr =
    ConstPtr(wasmLibcUnixLinuxlikeAndroidSystemPropertyFind(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString()).toLong())

public actual fun systemPropertyFindNth(n: CUint): ConstPtr =
    ConstPtr(wasmLibcUnixLinuxlikeAndroidSystemPropertyFindNth(unixLinuxlikeAndroidNapiAddon, n.toInt()).toLong())

public actual fun systemPropertyForeach(callback: CFnPtr, cookie: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidSystemPropertyForeach(unixLinuxlikeAndroidNapiAddon, callback.rawAddress.toString(), cookie.rawAddress.toString()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidDlIteratePhdr(unixLinuxlikeAndroidNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun arc4random(): UInt =
    wasmLibcUnixLinuxlikeAndroidArc4random(unixLinuxlikeAndroidNapiAddon).toUInt()

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    wasmLibcUnixLinuxlikeAndroidArc4randomUniform(unixLinuxlikeAndroidNapiAddon, upperBound.toInt()).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    wasmLibcUnixLinuxlikeAndroidArc4randomBuf(unixLinuxlikeAndroidNapiAddon, buf.rawAddress.toString(), n.toLong().toString())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidReallocarray(unixLinuxlikeAndroidNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidDirname(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidBasename(unixLinuxlikeAndroidNapiAddon, path.rawAddress.toString()).toLong())

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidGetoptLong(unixLinuxlikeAndroidNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()).toCInt()

public actual fun sync() {
    wasmLibcUnixLinuxlikeAndroidSync(unixLinuxlikeAndroidNapiAddon)
}

public actual fun syncfs(fd: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidSyncfs(unixLinuxlikeAndroidNapiAddon, fd.toInt()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidMemmem(unixLinuxlikeAndroidNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcUnixLinuxlikeAndroidFreadUnlocked(unixLinuxlikeAndroidNapiAddon, buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fwriteUnlocked(buf: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasmLibcUnixLinuxlikeAndroidFwriteUnlocked(unixLinuxlikeAndroidNapiAddon, buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fflushUnlocked(stream: MutPtr): CInt =
    wasmLibcUnixLinuxlikeAndroidFflushUnlocked(unixLinuxlikeAndroidNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fgetsUnlocked(buf: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeAndroidFgetsUnlocked(unixLinuxlikeAndroidNapiAddon, buf.rawAddress.toString(), size.toInt(), stream.rawAddress.toString()).toLong())

public actual fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    wasmLibcUnixLinuxlikeAndroidKlogctl(unixLinuxlikeAndroidNapiAddon, syslogType.toInt(), bufp.rawAddress.toString(), len.toInt()).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeAndroidMemfdCreate(unixLinuxlikeAndroidNapiAddon, name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeAndroidRenameat2(unixLinuxlikeAndroidNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()
