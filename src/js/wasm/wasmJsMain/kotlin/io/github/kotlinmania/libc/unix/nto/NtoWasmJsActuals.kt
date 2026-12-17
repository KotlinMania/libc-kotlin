@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.get
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNtoNapiAddon(): JsAny?

private val unixNtoNapiAddon: JsAny? = loadUnixNtoNapiAddon()

@JsFun("(addon) => addon.libcUnixNtoGetSYSPAGEPTR()")
private external fun wasmLibcUnixNtoGetSYSPAGEPTR(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixNtoSetSYSPAGEPTR(p0)")
private external fun wasmLibcUnixNtoSetSYSPAGEPTR(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixNtoGetAtexitExternDSOHANDLE()")
private external fun wasmLibcUnixNtoGetAtexitExternDSOHANDLE(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSemDestroy(p0)")
private external fun wasmLibcUnixNtoSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoSemInit(p0, p1, p2)")
private external fun wasmLibcUnixNtoSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoFdatasync(p0)")
private external fun wasmLibcUnixNtoFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoGetpriority(p0, p1)")
private external fun wasmLibcUnixNtoGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixNtoSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixNtoMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoClockGetres(p0, p1)")
private external fun wasmLibcUnixNtoClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoClockGettime(p0, p1)")
private external fun wasmLibcUnixNtoClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoClockSettime(p0, p1)")
private external fun wasmLibcUnixNtoClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixNtoClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoMemalign(p0, p1)")
private external fun wasmLibcUnixNtoMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSetgroups(p0, p1)")
private external fun wasmLibcUnixNtoSetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoFutimens(p0, p1)")
private external fun wasmLibcUnixNtoFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNlLanginfo(p0)")
private external fun wasmLibcUnixNtoNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixNtoPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixNtoPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadCondattrSetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadCondattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadRwlockattrGetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadRwlockattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadRwlockattrSetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadRwlockattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixNtoPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon) => addon.libcUnixNtoClearenv()")
private external fun wasmLibcUnixNtoClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoWait4(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixNtoExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoGetifaddrs(p0)")
private external fun wasmLibcUnixNtoGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoFreeifaddrs(p0)")
private external fun wasmLibcUnixNtoFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoBind(p0, p1, p2)")
private external fun wasmLibcUnixNtoBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoWritev(p0, p1, p2)")
private external fun wasmLibcUnixNtoWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoReadv(p0, p1, p2)")
private external fun wasmLibcUnixNtoReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixNtoSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixNtoRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoLoginTty(p0)")
private external fun wasmLibcUnixNtoLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoUname(p0)")
private external fun wasmLibcUnixNtoUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoGetpeereid(p0, p1, p2)")
private external fun wasmLibcUnixNtoGetpeereid(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixNtoStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoAbs(p0)")
private external fun wasmLibcUnixNtoAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoLabs(p0)")
private external fun wasmLibcUnixNtoLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixNtoRand()")
private external fun wasmLibcUnixNtoRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSrand(p0)")
private external fun wasmLibcUnixNtoSrand(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcUnixNtoSetpwent()")
private external fun wasmLibcUnixNtoSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixNtoEndpwent()")
private external fun wasmLibcUnixNtoEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixNtoGetpwent()")
private external fun wasmLibcUnixNtoGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixNtoSetgrent()")
private external fun wasmLibcUnixNtoSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixNtoEndgrent()")
private external fun wasmLibcUnixNtoEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixNtoGetgrent()")
private external fun wasmLibcUnixNtoGetgrent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixNtoSetspent()")
private external fun wasmLibcUnixNtoSetspent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixNtoEndspent()")
private external fun wasmLibcUnixNtoEndspent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixNtoShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoFtok(p0, p1)")
private external fun wasmLibcUnixNtoFtok(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoMprotect(p0, p1, p2)")
private external fun wasmLibcUnixNtoMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixNtoPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoMkostemp(p0, p1)")
private external fun wasmLibcUnixNtoMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixNtoMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixNtoSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixNtoSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadSetschedprio(p0, p1)")
private external fun wasmLibcUnixNtoPthreadSetschedprio(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixNtoIfNameindex()")
private external fun wasmLibcUnixNtoIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixNtoIfFreenameindex(p0)")
private external fun wasmLibcUnixNtoIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoGlobfree(p0)")
private external fun wasmLibcUnixNtoGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixNtoPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoShmUnlink(p0)")
private external fun wasmLibcUnixNtoShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSeekdir(p0, p1)")
private external fun wasmLibcUnixNtoSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixNtoTelldir(p0)")
private external fun wasmLibcUnixNtoTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoMsync(p0, p1, p2)")
private external fun wasmLibcUnixNtoMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixNtoMkstemps(p0, p1)")
private external fun wasmLibcUnixNtoMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoGetdomainname(p0, p1)")
private external fun wasmLibcUnixNtoGetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSetdomainname(p0, p1)")
private external fun wasmLibcUnixNtoSetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixNtoSync()")
private external fun wasmLibcUnixNtoSync(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadGetschedparam(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoUmount(p0, p1)")
private external fun wasmLibcUnixNtoUmount(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixNtoSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSettimeofday(p0, p1)")
private external fun wasmLibcUnixNtoSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixNtoSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSemTimedwait(p0, p1)")
private external fun wasmLibcUnixNtoSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSemGetvalue(p0, p1)")
private external fun wasmLibcUnixNtoSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSchedSetparam(p0, p1)")
private external fun wasmLibcUnixNtoSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoMount(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoMount(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSchedGetparam(p0, p1)")
private external fun wasmLibcUnixNtoSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadMutexConsistent(p0)")
private external fun wasmLibcUnixNtoPthreadMutexConsistent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixNtoPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixNtoPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixNtoPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadSpinLock(p0)")
private external fun wasmLibcUnixNtoPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixNtoPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixNtoPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadBarrierattrInit(p0)")
private external fun wasmLibcUnixNtoPthreadBarrierattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadBarrierattrDestroy(p0)")
private external fun wasmLibcUnixNtoPthreadBarrierattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadBarrierattrGetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadBarrierattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadBarrierattrSetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadBarrierattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadBarrierInit(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadBarrierInit(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadBarrierDestroy(p0)")
private external fun wasmLibcUnixNtoPthreadBarrierDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadBarrierWait(p0)")
private external fun wasmLibcUnixNtoPthreadBarrierWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSchedGetscheduler(p0)")
private external fun wasmLibcUnixNtoSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixNtoPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixNtoPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSethostname(p0, p1)")
private external fun wasmLibcUnixNtoSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixNtoSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadCondattrGetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadCondattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadSetschedparam(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixNtoSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSigsuspend(p0)")
private external fun wasmLibcUnixNtoSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSemClose(p0)")
private external fun wasmLibcUnixNtoSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixNtoGetdtablesize()")
private external fun wasmLibcUnixNtoGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoInitgroups(p0, p1)")
private external fun wasmLibcUnixNtoInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNtoSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNtoSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixNtoGetgrnam(p0)")
private external fun wasmLibcUnixNtoGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixNtoPthreadCancel(p0)")
private external fun wasmLibcUnixNtoPthreadCancel(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadKill(p0, p1)")
private external fun wasmLibcUnixNtoPthreadKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoSemUnlink(p0)")
private external fun wasmLibcUnixNtoSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoDaemon(p0, p1)")
private external fun wasmLibcUnixNtoDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSigwait(p0, p1)")
private external fun wasmLibcUnixNtoSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoGetgrgid(p0)")
private external fun wasmLibcUnixNtoGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadMutexattrGetpshared(p0, p1)")
private external fun wasmLibcUnixNtoPthreadMutexattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadMutexattrGetrobust(p0, p1)")
private external fun wasmLibcUnixNtoPthreadMutexattrGetrobust(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadMutexattrSetrobust(p0, p1)")
private external fun wasmLibcUnixNtoPthreadMutexattrSetrobust(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoGetitimer(p0, p1)")
private external fun wasmLibcUnixNtoGetitimer(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixNtoSetitimer(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixNtoPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixNtoPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixNtoPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixNtoPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixNtoPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixNtoPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPopen(p0, p1)")
private external fun wasmLibcUnixNtoPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoInotifyRmWatch(p0, p1)")
private external fun wasmLibcUnixNtoInotifyRmWatch(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcUnixNtoInotifyInit()")
private external fun wasmLibcUnixNtoInotifyInit(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoInotifyAddWatch(p0, p1, p2)")
private external fun wasmLibcUnixNtoInotifyAddWatch(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixNtoGettid()")
private external fun wasmLibcUnixNtoGettid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixNtoPthreadGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNtoGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNtoGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoMallopt(p0, p1)")
private external fun wasmLibcUnixNtoMallopt(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoGettimeofday(p0, p1)")
private external fun wasmLibcUnixNtoGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoCtermid(p0)")
private external fun wasmLibcUnixNtoCtermid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNtoIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNtoIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoMallinfo(p0)")
private external fun wasmLibcUnixNtoMallinfo(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoGetpwentR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoGetpwentR(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixNtoPthreadGetnameNp(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoPthreadSetnameNp(p0, p1)")
private external fun wasmLibcUnixNtoPthreadSetnameNp(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoSysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoSysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoGetrlimit(p0, p1)")
private external fun wasmLibcUnixNtoGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoSetrlimit(p0, p1)")
private external fun wasmLibcUnixNtoSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixNtoDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoMemsetS(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoMemsetS(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoRegcomp(p0, p1, p2)")
private external fun wasmLibcUnixNtoRegcomp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixNtoRegfree(p0)")
private external fun wasmLibcUnixNtoRegfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixNtoDirfd(p0)")
private external fun wasmLibcUnixNtoDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNtoDircntl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNtoDircntl(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoAioCancel(p0, p1)")
private external fun wasmLibcUnixNtoAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoAioError(p0)")
private external fun wasmLibcUnixNtoAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoAioFsync(p0, p1)")
private external fun wasmLibcUnixNtoAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoAioRead(p0)")
private external fun wasmLibcUnixNtoAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoAioReturn(p0)")
private external fun wasmLibcUnixNtoAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixNtoAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoAioWrite(p0)")
private external fun wasmLibcUnixNtoAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoMqClose(p0)")
private external fun wasmLibcUnixNtoMqClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoMqGetattr(p0, p1)")
private external fun wasmLibcUnixNtoMqGetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoMqNotify(p0, p1)")
private external fun wasmLibcUnixNtoMqNotify(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNtoMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNtoMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoMqReceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoMqSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixNtoMqSetattr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoMqTimedreceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoMqTimedsend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoMqUnlink(p0)")
private external fun wasmLibcUnixNtoMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixNtoGetErrnoPtr()")
private external fun wasmLibcUnixNtoGetErrnoPtr(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixNtoMyThreadExit(p0)")
private external fun wasmLibcUnixNtoMyThreadExit(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoAtexitExternCxaAtexit(p0, p1, p2)")
private external fun wasmLibcUnixNtoAtexitExternCxaAtexit(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual var SYSPAGE_PTR: MutPtr
    get() = MutPtr(wasmLibcUnixNtoGetSYSPAGEPTR(unixNtoNapiAddon).toLong())
    set(value) {
        wasmLibcUnixNtoSetSYSPAGEPTR(unixNtoNapiAddon, value.rawAddress.toString())
    }

internal actual val atexitExternDSO_HANDLE: MutPtr
    get() = MutPtr(wasmLibcUnixNtoGetAtexitExternDSOHANDLE(unixNtoNapiAddon).toLong())

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    wasmLibcUnixNtoSendmmsg(unixNtoNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    wasmLibcUnixNtoRecvmmsg(unixNtoNapiAddon, sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixNtoSemDestroy(unixNtoNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixNtoSemInit(unixNtoNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixNtoFdatasync(unixNtoNapiAddon, fd.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixNtoGetpriority(unixNtoNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixNtoSetpriority(unixNtoNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixNtoMkfifoat(unixNtoNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(fd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixNtoMknodat(unixNtoNapiAddon, fd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixNtoClockGetres(unixNtoNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixNtoClockGettime(unixNtoNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixNtoClockSettime(unixNtoNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixNtoClockGetcpuclockid(unixNtoNapiAddon, pid, clkId.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixNtoPthreadAttrGetstack(unixNtoNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixNtoMemalign(unixNtoNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasmLibcUnixNtoSetgroups(unixNtoNapiAddon, ngroups.toInt(), ptr.rawAddress.toString()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcUnixNtoPosixFadvise(unixNtoNapiAddon, fd.toInt(), offset.toString(), len.toString(), advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixNtoFutimens(unixNtoNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixNtoNlLanginfo(unixNtoNapiAddon, item.toInt()).toLong())

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixNtoUtimensat(unixNtoNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixNtoPthreadCondattrGetclock(unixNtoNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixNtoPthreadCondattrSetclock(unixNtoNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixNtoPthreadCondattrSetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixNtoPthreadMutexattrSetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixNtoPthreadRwlockattrGetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixNtoPthreadRwlockattrSetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixNtoPtsnameR(unixNtoNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toLong())

public actual fun clearenv(): CInt =
    wasmLibcUnixNtoClearenv(unixNtoNapiAddon).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixNtoWaitid(unixNtoNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasmLibcUnixNtoWait4(unixNtoNapiAddon, pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString())

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixNtoExecvpe(unixNtoNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcUnixNtoGetifaddrs(unixNtoNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcUnixNtoFreeifaddrs(unixNtoNapiAddon, ifa.rawAddress.toString())
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixNtoBind(unixNtoNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixNtoWritev(unixNtoNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixNtoReadv(unixNtoNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixNtoSendmsg(unixNtoNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixNtoRecvmsg(unixNtoNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixNtoOpenpty(unixNtoNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixNtoForkpty(unixNtoNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixNtoLoginTty(unixNtoNapiAddon, fd.toInt()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixNtoUname(unixNtoNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasmLibcUnixNtoGetpeereid(unixNtoNapiAddon, socket.toInt(), euid.rawAddress.toString(), egid.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixNtoStrerrorR(unixNtoNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixNtoAbs(unixNtoNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixNtoLabs(unixNtoNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixNtoRand(unixNtoNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixNtoSrand(unixNtoNapiAddon, seed.toInt())
}

public actual fun setpwent() {
    wasmLibcUnixNtoSetpwent(unixNtoNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixNtoEndpwent(unixNtoNapiAddon)
}

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixNtoGetpwent(unixNtoNapiAddon).toLong())

public actual fun setgrent() {
    wasmLibcUnixNtoSetgrent(unixNtoNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixNtoEndgrent(unixNtoNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixNtoGetgrent(unixNtoNapiAddon).toLong())

public actual fun setspent() {
    wasmLibcUnixNtoSetspent(unixNtoNapiAddon)
}

public actual fun endspent() {
    wasmLibcUnixNtoEndspent(unixNtoNapiAddon)
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixNtoShmOpen(unixNtoNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasmLibcUnixNtoFtok(unixNtoNapiAddon, pathname.rawAddress.toString(), projId.toInt()).toCUint()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixNtoMprotect(unixNtoNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixNtoPosixFallocate(unixNtoNapiAddon, fd.toInt(), offset.toString(), len.toString()).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixNtoMkostemp(unixNtoNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixNtoMkostemps(unixNtoNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixNtoSigtimedwait(unixNtoNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixNtoSigwaitinfo(unixNtoNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasmLibcUnixNtoPthreadSetschedprio(unixNtoNapiAddon, native.toInt(), priority.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixNtoIfNameindex(unixNtoNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixNtoIfFreenameindex(unixNtoNapiAddon, ptr.rawAddress.toString())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixNtoGlob(unixNtoNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixNtoGlobfree(unixNtoNapiAddon, pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixNtoPosixMadvise(unixNtoNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixNtoShmUnlink(unixNtoNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixNtoSeekdir(unixNtoNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixNtoTelldir(unixNtoNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixNtoMsync(unixNtoNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixNtoRecvfrom(unixNtoNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixNtoMkstemps(unixNtoNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixNtoGetdomainname(unixNtoNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixNtoSetdomainname(unixNtoNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun sync() {
    wasmLibcUnixNtoSync(unixNtoNapiAddon)
}

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixNtoPthreadGetschedparam(unixNtoNapiAddon, native.toInt(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun umount(target: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixNtoUmount(unixNtoNapiAddon, target.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixNtoSchedGetPriorityMax(unixNtoNapiAddon, policy.toInt()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixNtoSettimeofday(unixNtoNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasmLibcUnixNtoSchedRrGetInterval(unixNtoNapiAddon, pid, tp.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixNtoSemTimedwait(unixNtoNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixNtoSemGetvalue(unixNtoNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixNtoSchedSetparam(unixNtoNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun mount(specialDevice: ConstPtr, mountDirectory: ConstPtr, flags: CInt, mountType: ConstPtr, mountData: ConstPtr, mountDatalen: CInt): CInt =
    wasmLibcUnixNtoMount(unixNtoNapiAddon, specialDevice.rawAddress.toString(), mountDirectory.rawAddress.toString(), flags.toInt(), mountType.rawAddress.toString(), mountData.rawAddress.toString(), mountDatalen.toInt()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixNtoSchedGetparam(unixNtoNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasmLibcUnixNtoPthreadMutexConsistent(unixNtoNapiAddon, mutex.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixNtoPthreadMutexTimedlock(unixNtoNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixNtoPthreadSpinInit(unixNtoNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixNtoPthreadSpinDestroy(unixNtoNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixNtoPthreadSpinLock(unixNtoNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixNtoPthreadSpinTrylock(unixNtoNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixNtoPthreadSpinUnlock(unixNtoNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasmLibcUnixNtoPthreadBarrierattrInit(unixNtoNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixNtoPthreadBarrierattrDestroy(unixNtoNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixNtoPthreadBarrierattrGetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixNtoPthreadBarrierattrSetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasmLibcUnixNtoPthreadBarrierInit(unixNtoNapiAddon, barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasmLibcUnixNtoPthreadBarrierDestroy(unixNtoNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasmLibcUnixNtoPthreadBarrierWait(unixNtoNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixNtoSchedGetscheduler(unixNtoNapiAddon, pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixNtoClockNanosleep(unixNtoNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixNtoPthreadAttrGetguardsize(unixNtoNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixNtoPthreadAttrSetguardsize(unixNtoNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixNtoSethostname(unixNtoNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixNtoSchedGetPriorityMin(unixNtoNapiAddon, policy.toInt()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixNtoPthreadCondattrGetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixNtoPthreadSetschedparam(unixNtoNapiAddon, native.toInt(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixNtoSchedSetscheduler(unixNtoNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixNtoSigsuspend(unixNtoNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNtoGetgrgidR(unixNtoNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixNtoSemClose(unixNtoNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixNtoGetdtablesize(unixNtoNapiAddon).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNtoGetgrnamR(unixNtoNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasmLibcUnixNtoInitgroups(unixNtoNapiAddon, user.rawAddress.toString(), group.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixNtoPthreadSigmask(unixNtoNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixNtoSemOpen(unixNtoNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixNtoGetgrnam(unixNtoNapiAddon, name.rawAddress.toString()).toLong())

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcUnixNtoPthreadCancel(unixNtoNapiAddon, thread.toInt()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixNtoPthreadKill(unixNtoNapiAddon, thread.toInt(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixNtoSemUnlink(unixNtoNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixNtoDaemon(unixNtoNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNtoGetpwnamR(unixNtoNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNtoGetpwuidR(unixNtoNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixNtoSigwait(unixNtoNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixNtoPthreadAtfork(unixNtoNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixNtoGetgrgid(unixNtoNapiAddon, gid.toInt()).toLong())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixNtoGetgrouplist(unixNtoNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixNtoPthreadMutexattrGetpshared(unixNtoNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    wasmLibcUnixNtoPthreadMutexattrGetrobust(unixNtoNapiAddon, attr.rawAddress.toString(), robustness.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    wasmLibcUnixNtoPthreadMutexattrSetrobust(unixNtoNapiAddon, attr.rawAddress.toString(), robustness.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixNtoPthreadCreate(unixNtoNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixNtoGetitimer(unixNtoNapiAddon, which.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun setitimer(which: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    wasmLibcUnixNtoSetitimer(unixNtoNapiAddon, which.toInt(), value.rawAddress.toString(), ovalue.rawAddress.toString()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixNtoPosixSpawn(unixNtoNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixNtoPosixSpawnp(unixNtoNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrInit(unixNtoNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrDestroy(unixNtoNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrGetsigdefault(unixNtoNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrSetsigdefault(unixNtoNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrGetsigmask(unixNtoNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrSetsigmask(unixNtoNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrGetflags(unixNtoNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixNtoPosixSpawnattrSetflags(unixNtoNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrGetpgroup(unixNtoNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixNtoPosixSpawnattrSetpgroup(unixNtoNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrGetschedpolicy(unixNtoNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixNtoPosixSpawnattrSetschedpolicy(unixNtoNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrGetschedparam(unixNtoNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixNtoPosixSpawnattrSetschedparam(unixNtoNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnFileActionsInit(unixNtoNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixNtoPosixSpawnFileActionsDestroy(unixNtoNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixNtoPosixSpawnFileActionsAddopen(unixNtoNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixNtoPosixSpawnFileActionsAddclose(unixNtoNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixNtoPosixSpawnFileActionsAdddup2(unixNtoNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixNtoPopen(unixNtoNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixNtoFaccessat(unixNtoNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    wasmLibcUnixNtoInotifyRmWatch(unixNtoNapiAddon, fd.toInt(), wd.toInt()).toCInt()

public actual fun inotifyInit(): CInt =
    wasmLibcUnixNtoInotifyInit(unixNtoNapiAddon).toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    wasmLibcUnixNtoInotifyAddWatch(unixNtoNapiAddon, fd.toInt(), path.rawAddress.toString(), mask.toInt()).toCInt()

public actual fun gettid(): PidT =
    wasmLibcUnixNtoGettid(unixNtoNapiAddon)

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasmLibcUnixNtoPthreadGetcpuclockid(unixNtoNapiAddon, thread.toInt(), clkId.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixNtoGetnameinfo(unixNtoNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun mallopt(param: CInt, value: Long): CInt =
    wasmLibcUnixNtoMallopt(unixNtoNapiAddon, param.toInt(), value.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixNtoGettimeofday(unixNtoNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixNtoCtermid(unixNtoNapiAddon, s.rawAddress.toString()).toLong())

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixNtoIoctl(unixNtoNapiAddon, fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixNtoMallinfo(unixNtoNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, bufsize: CInt, result: MutPtr): CInt =
    wasmLibcUnixNtoGetpwentR(unixNtoNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toInt(), result.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: CInt): CInt =
    wasmLibcUnixNtoPthreadGetnameNp(unixNtoNapiAddon, thread.toInt(), name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasmLibcUnixNtoPthreadSetnameNp(unixNtoNapiAddon, thread.toInt(), name.rawAddress.toString()).toCInt()

public actual fun sysctl(arg0: ConstPtr, arg1: CUint, arg2: MutPtr, arg3: MutPtr, arg4: ConstPtr, arg5: SizeT): CInt =
    wasmLibcUnixNtoSysctl(unixNtoNapiAddon, arg0.rawAddress.toString(), arg1.toInt(), arg2.rawAddress.toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString(), arg5.toLong().toString()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixNtoGetrlimit(unixNtoNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlp: ConstPtr): CInt =
    wasmLibcUnixNtoSetrlimit(unixNtoNapiAddon, resource.toInt(), rlp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, list: ConstPtr, nent: CInt, sig: MutPtr): CInt =
    wasmLibcUnixNtoLioListio(unixNtoNapiAddon, mode.toInt(), list.rawAddress.toString(), nent.toInt(), sig.rawAddress.toString()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixNtoDlIteratePhdr(unixNtoNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasmLibcUnixNtoMemsetS(unixNtoNapiAddon, s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasmLibcUnixNtoRegcomp(unixNtoNapiAddon, preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, str: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixNtoRegexec(unixNtoNapiAddon, preg.rawAddress.toString(), str.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixNtoRegerror(unixNtoNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixNtoRegfree(unixNtoNapiAddon, preg.rawAddress.toString())
}

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixNtoDirfd(unixNtoNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun dircntl(dir: MutPtr, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixNtoDircntl(unixNtoNapiAddon, dir.rawAddress.toString(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixNtoAioCancel(unixNtoNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixNtoAioError(unixNtoNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(operation: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixNtoAioFsync(unixNtoNapiAddon, operation.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixNtoAioRead(unixNtoNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocpb: MutPtr): SsizeT =
    wasmLibcUnixNtoAioReturn(unixNtoNapiAddon, aiocpb.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixNtoAioSuspend(unixNtoNapiAddon, list.rawAddress.toString(), nent.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocpb: MutPtr): CInt =
    wasmLibcUnixNtoAioWrite(unixNtoNapiAddon, aiocpb.rawAddress.toString()).toCInt()

public actual fun mqClose(mqdes: MqdT): CInt =
    wasmLibcUnixNtoMqClose(unixNtoNapiAddon, mqdes.toInt()).toCInt()

public actual fun mqGetattr(mqdes: MqdT, mqstat: MutPtr): CInt =
    wasmLibcUnixNtoMqGetattr(unixNtoNapiAddon, mqdes.toInt(), mqstat.rawAddress.toString()).toCInt()

public actual fun mqNotify(mqdes: MqdT, notification: ConstPtr): CInt =
    wasmLibcUnixNtoMqNotify(unixNtoNapiAddon, mqdes.toInt(), notification.rawAddress.toString()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasmLibcUnixNtoMqOpen(unixNtoNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mqReceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixNtoMqReceive(unixNtoNapiAddon, mqdes.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixNtoMqSend(unixNtoNapiAddon, mqdes.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqSetattr(mqdes: MqdT, mqstat: ConstPtr, omqstat: MutPtr): CInt =
    wasmLibcUnixNtoMqSetattr(unixNtoNapiAddon, mqdes.toInt(), mqstat.rawAddress.toString(), omqstat.rawAddress.toString()).toCInt()

public actual fun mqTimedreceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixNtoMqTimedreceive(unixNtoNapiAddon, mqdes.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedsend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixNtoMqTimedsend(unixNtoNapiAddon, mqdes.toInt(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixNtoMqUnlink(unixNtoNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun getErrnoPtr(): MutPtr =
    MutPtr(wasmLibcUnixNtoGetErrnoPtr(unixNtoNapiAddon).toLong())

public actual fun myThreadExit(valuePtr: MutPtr) {
    wasmLibcUnixNtoMyThreadExit(unixNtoNapiAddon, valuePtr.rawAddress.toString())
}

internal actual fun atexitExternCxaAtexit(cb1: CFnPtr, arg: MutPtr, dso: MutPtr): CInt =
    wasmLibcUnixNtoAtexitExternCxaAtexit(unixNtoNapiAddon, cb1.rawAddress.toString(), arg.rawAddress.toString(), dso.rawAddress.toString()).toCInt()
