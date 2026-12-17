@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.apple

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64.BooleanT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdAppleNapiAddon(): JsAny?

private val unixBsdAppleNapiAddon: JsAny? = loadUnixBsdAppleNapiAddon()

@JsFun("(addon) => addon.libcUnixBsdAppleGetMACHTASKSELF()")
private external fun wasmLibcUnixBsdAppleGetMACHTASKSELF(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleSetMACHTASKSELF(p0)")
private external fun wasmLibcUnixBsdAppleSetMACHTASKSELF(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcUnixBsdAppleGetVMPAGESIZE()")
private external fun wasmLibcUnixBsdAppleGetVMPAGESIZE(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdAppleSetgrent()")
private external fun wasmLibcUnixBsdAppleSetgrent(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleDaemon(p0, p1)")
private external fun wasmLibcUnixBsdAppleDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleSemDestroy(p0)")
private external fun wasmLibcUnixBsdAppleSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleSemInit(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleAioRead(p0)")
private external fun wasmLibcUnixBsdAppleAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleAioWrite(p0)")
private external fun wasmLibcUnixBsdAppleAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleAioFsync(p0, p1)")
private external fun wasmLibcUnixBsdAppleAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleAioError(p0)")
private external fun wasmLibcUnixBsdAppleAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleAioReturn(p0)")
private external fun wasmLibcUnixBsdAppleAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleAioCancel(p0, p1)")
private external fun wasmLibcUnixBsdAppleAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleChflags(p0, p1)")
private external fun wasmLibcUnixBsdAppleChflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleFchflags(p0, p1)")
private external fun wasmLibcUnixBsdAppleFchflags(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleClockGetres(p0, p1)")
private external fun wasmLibcUnixBsdAppleClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleClockGettime(p0, p1)")
private external fun wasmLibcUnixBsdAppleClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleDirfd(p0)")
private external fun wasmLibcUnixBsdAppleDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleLutimes(p0, p1)")
private external fun wasmLibcUnixBsdAppleLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleGettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdAppleGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleGetutxent()")
private external fun wasmLibcUnixBsdAppleGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleGetutxid(p0)")
private external fun wasmLibcUnixBsdAppleGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleGetutxline(p0)")
private external fun wasmLibcUnixBsdAppleGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdApplePututxline(p0)")
private external fun wasmLibcUnixBsdApplePututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixBsdAppleSetutxent()")
private external fun wasmLibcUnixBsdAppleSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixBsdAppleEndutxent()")
private external fun wasmLibcUnixBsdAppleEndutxent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixBsdAppleUtmpxname(p0)")
private external fun wasmLibcUnixBsdAppleUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleAsctime(p0)")
private external fun wasmLibcUnixBsdAppleAsctime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleCtime(p0)")
private external fun wasmLibcUnixBsdAppleCtime(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleGetdate(p0)")
private external fun wasmLibcUnixBsdAppleGetdate(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleStrptime(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleStrptime(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleAsctimeR(p0, p1)")
private external fun wasmLibcUnixBsdAppleAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleCtimeR(p0, p1)")
private external fun wasmLibcUnixBsdAppleCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdAppleGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdAppleGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMincore(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleSysctlnametomib(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleSysctlnametomib(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleSemget(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleSemget(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixBsdAppleSemctl(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixBsdAppleSemctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleSemop(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleSemop(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdAppleShmOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdAppleShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleFtok(p0, p1)")
private external fun wasmLibcUnixBsdAppleFtok(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleShmat(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleShmdt(p0)")
private external fun wasmLibcUnixBsdAppleShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleShmctl(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleShmget(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleShmget(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleSysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleSysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleSysctlbyname(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleSysctlbyname(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleMachAbsoluteTime()")
private external fun wasmLibcUnixBsdAppleMachAbsoluteTime(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMachTimebaseInfo(p0)")
private external fun wasmLibcUnixBsdAppleMachTimebaseInfo(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleMachHostSelf()")
private external fun wasmLibcUnixBsdAppleMachHostSelf(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixBsdAppleMachThreadSelf()")
private external fun wasmLibcUnixBsdAppleMachThreadSelf(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdApplePthreadCondTimedwaitRelativeNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdApplePthreadCondTimedwaitRelativeNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadAttrGetscope(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadAttrGetscope(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadAttrGetstackaddr(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadAttrGetstackaddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadAttrGetdetachstate(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadAttrGetdetachstate(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadAttrSetscope(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadAttrSetscope(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadAttrSetstackaddr(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadAttrSetstackaddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadSetnameNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadSetnameNp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdApplePthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdApplePthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadMachThreadNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadMachThreadNp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadFromMachThreadNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadFromMachThreadNp(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadGetStackaddrNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadGetStackaddrNp(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadGetStacksizeNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadGetStacksizeNp(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixBsdApplePthreadMainNp()")
private external fun wasmLibcUnixBsdApplePthreadMainNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadThreadidNp(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadThreadidNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadJitWriteProtectNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadJitWriteProtectNp(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcUnixBsdApplePthreadJitWriteProtectSupportedNp()")
private external fun wasmLibcUnixBsdApplePthreadJitWriteProtectSupportedNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePthreadJitWriteWithCallbackNp(p0, p1)")
private external fun wasmLibcUnixBsdApplePthreadJitWriteWithCallbackNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdApplePthreadJitWriteFreezeCallbacksNp()")
private external fun wasmLibcUnixBsdApplePthreadJitWriteFreezeCallbacksNp(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixBsdApplePthreadCpuNumberNp(p0)")
private external fun wasmLibcUnixBsdApplePthreadCpuNumberNp(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleOsSyncWaitOnAddress(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleOsSyncWaitOnAddress(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleOsSyncWakeByAddressAny(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleOsSyncWakeByAddressAny(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleOsSyncWakeByAddressAll(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleOsSyncWakeByAddressAll(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsUnfairLockLock(p0)")
private external fun wasmLibcUnixBsdAppleOsUnfairLockLock(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsUnfairLockTrylock(p0)")
private external fun wasmLibcUnixBsdAppleOsUnfairLockTrylock(addon: JsAny?, p0: String): Boolean

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsUnfairLockUnlock(p0)")
private external fun wasmLibcUnixBsdAppleOsUnfairLockUnlock(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsUnfairLockAssertOwner(p0)")
private external fun wasmLibcUnixBsdAppleOsUnfairLockAssertOwner(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsUnfairLockAssertNotOwner(p0)")
private external fun wasmLibcUnixBsdAppleOsUnfairLockAssertNotOwner(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleOsLogCreate(p0, p1)")
private external fun wasmLibcUnixBsdAppleOsLogCreate(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleOsLogTypeEnabled(p0, p1)")
private external fun wasmLibcUnixBsdAppleOsLogTypeEnabled(addon: JsAny?, p0: String, p1: Int): Boolean

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleOsSignpostIdMakeWithPointer(p0, p1)")
private external fun wasmLibcUnixBsdAppleOsSignpostIdMakeWithPointer(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsSignpostIdGenerate(p0)")
private external fun wasmLibcUnixBsdAppleOsSignpostIdGenerate(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleOsSignpostEnabled(p0)")
private external fun wasmLibcUnixBsdAppleOsSignpostEnabled(addon: JsAny?, p0: String): Boolean

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleThreadPolicySet(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleThreadPolicySet(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleThreadPolicyGet(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleThreadPolicyGet(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleThreadInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleThreadInfo(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleError()")
private external fun wasmLibcUnixBsdAppleError(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleBacktrace(p0, p1)")
private external fun wasmLibcUnixBsdAppleBacktrace(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleBacktraceSymbols(p0, p1)")
private external fun wasmLibcUnixBsdAppleBacktraceSymbols(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleBacktraceSymbolsFd(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleBacktraceSymbolsFd(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleBacktraceFromFp(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleBacktraceFromFp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleBacktraceImageOffsets(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleBacktraceImageOffsets(addon: JsAny?, p0: String, p1: String, p2: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleBacktraceAsync(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleBacktraceAsync(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleStatfs(p0, p1)")
private external fun wasmLibcUnixBsdAppleStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleFstatfs(p0, p1)")
private external fun wasmLibcUnixBsdAppleFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleKevent(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleKevent(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdAppleKevent64(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdAppleKevent64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: Int, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleMount(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleMount(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleFmount(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleFmount(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdApplePtrace(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdApplePtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleQuotactl(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleQuotactl(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleSethostname(p0, p1)")
private external fun wasmLibcUnixBsdAppleSethostname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleSendfile(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleSendfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleFutimens(p0, p1)")
private external fun wasmLibcUnixBsdAppleFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleLoginTty(p0)")
private external fun wasmLibcUnixBsdAppleLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleDuplocale(p0)")
private external fun wasmLibcUnixBsdAppleDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleFreelocale(p0)")
private external fun wasmLibcUnixBsdAppleFreelocale(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleLocaleconvL(p0)")
private external fun wasmLibcUnixBsdAppleLocaleconvL(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleUselocale(p0)")
private external fun wasmLibcUnixBsdAppleUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleQuerylocale(p0, p1)")
private external fun wasmLibcUnixBsdAppleQuerylocale(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleGetpriority(p0, p1)")
private external fun wasmLibcUnixBsdAppleGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleGetdomainname(p0, p1)")
private external fun wasmLibcUnixBsdAppleGetdomainname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleSetdomainname(p0, p1)")
private external fun wasmLibcUnixBsdAppleSetdomainname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdApplePreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdApplePreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdApplePwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdApplePwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleGetxattr(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleGetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleFgetxattr(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleFgetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleSetxattr(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleSetxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleFsetxattr(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleFsetxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleListxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleListxattr(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleFlistxattr(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleFlistxattr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleRemovexattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleRemovexattr(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleRenamexNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleRenamexNp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleRenameatxNp(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleRenameatxNp(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleFremovexattr(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleFremovexattr(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleInitgroups(p0, p1)")
private external fun wasmLibcUnixBsdAppleInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleBrk(p0)")
private external fun wasmLibcUnixBsdAppleBrk(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleSbrk(p0)")
private external fun wasmLibcUnixBsdAppleSbrk(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleSettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdAppleSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleDyldImageCount()")
private external fun wasmLibcUnixBsdAppleDyldImageCount(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleDyldGetImageHeader(p0)")
private external fun wasmLibcUnixBsdAppleDyldGetImageHeader(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleDyldGetImageVmaddrSlide(p0)")
private external fun wasmLibcUnixBsdAppleDyldGetImageVmaddrSlide(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleDyldGetImageName(p0)")
private external fun wasmLibcUnixBsdAppleDyldGetImageName(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdApplePosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdApplePosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdApplePosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdApplePosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePosixSpawnattrInit(p0)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdApplePosixSpawnattrSetarchprefNp(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrSetarchprefNp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdApplePosixSpawnattrGetarchprefNp(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrGetarchprefNp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdApplePosixSpawnattrGetbinprefNp(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrGetbinprefNp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdApplePosixSpawnattrSetbinprefNp(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdApplePosixSpawnattrSetbinprefNp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixBsdApplePosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdApplePosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixBsdApplePosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdApplePosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdApplePosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdApplePosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixBsdApplePosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdApplePosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixBsdApplePosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleUname(p0)")
private external fun wasmLibcUnixBsdAppleUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixBsdAppleConnectx(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixBsdAppleConnectx(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: Int, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleDisconnectx(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleDisconnectx(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleNtpAdjtime(p0)")
private external fun wasmLibcUnixBsdAppleNtpAdjtime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleNtpGettime(p0)")
private external fun wasmLibcUnixBsdAppleNtpGettime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleGetmntinfo(p0, p1)")
private external fun wasmLibcUnixBsdAppleGetmntinfo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleGetfsstat(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleGetfsstat(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleClonefile(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleClonefile(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleClonefileat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleClonefileat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleFclonefileat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleFclonefileat(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleCopyfile(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleCopyfile(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleFcopyfile(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleFcopyfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleCopyfileStateFree(p0)")
private external fun wasmLibcUnixBsdAppleCopyfileStateFree(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleCopyfileStateAlloc()")
private external fun wasmLibcUnixBsdAppleCopyfileStateAlloc(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleCopyfileStateGet(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleCopyfileStateGet(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleCopyfileStateSet(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleCopyfileStateSet(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMachErrorString(p0)")
private external fun wasmLibcUnixBsdAppleMachErrorString(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleMemsetS(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleMemsetS(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMemsetPattern4(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMemsetPattern4(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMemsetPattern8(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMemsetPattern8(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMemsetPattern16(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMemsetPattern16(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleStrtonum(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleStrtonum(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMstats(p0)")
private external fun wasmLibcUnixBsdAppleMstats(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleMallocPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleMallocPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String)

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMallocZoneCheck(p0)")
private external fun wasmLibcUnixBsdAppleMallocZoneCheck(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleMallocZonePrint(p0, p1)")
private external fun wasmLibcUnixBsdAppleMallocZonePrint(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleMallocZoneStatistics(p0, p1)")
private external fun wasmLibcUnixBsdAppleMallocZoneStatistics(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleMallocZoneLog(p0, p1)")
private external fun wasmLibcUnixBsdAppleMallocZoneLog(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMallocZonePrintPtrInfo(p0)")
private external fun wasmLibcUnixBsdAppleMallocZonePrintPtrInfo(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixBsdAppleMallocDefaultZone()")
private external fun wasmLibcUnixBsdAppleMallocDefaultZone(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMallocZoneFromPtr(p0)")
private external fun wasmLibcUnixBsdAppleMallocZoneFromPtr(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleMallocZoneMalloc(p0, p1)")
private external fun wasmLibcUnixBsdAppleMallocZoneMalloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleMallocZoneValloc(p0, p1)")
private external fun wasmLibcUnixBsdAppleMallocZoneValloc(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMallocZoneCalloc(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMallocZoneCalloc(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMallocZoneRealloc(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMallocZoneRealloc(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleMallocZoneFree(p0, p1)")
private external fun wasmLibcUnixBsdAppleMallocZoneFree(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleProcListpids(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleProcListpids(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleProcListallpids(p0, p1)")
private external fun wasmLibcUnixBsdAppleProcListallpids(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleProcListpgrppids(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleProcListpgrppids(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleProcListchildpids(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleProcListchildpids(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleProcPidinfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleProcPidinfo(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleProcPidfdinfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleProcPidfdinfo(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleProcPidfileportinfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleProcPidfileportinfo(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleProcPidpath(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleProcPidpath(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleProcName(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleProcName(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleProcRegionfilename(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleProcRegionfilename(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleProcKmsgbuf(p0, p1)")
private external fun wasmLibcUnixBsdAppleProcKmsgbuf(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleProcLibversion(p0, p1)")
private external fun wasmLibcUnixBsdAppleProcLibversion(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleProcPidRusage(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleProcPidRusage(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleProcSetNoSmt()")
private external fun wasmLibcUnixBsdAppleProcSetNoSmt(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixBsdAppleProcSetthreadNoSmt()")
private external fun wasmLibcUnixBsdAppleProcSetthreadNoSmt(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleProcSetCsm(p0)")
private external fun wasmLibcUnixBsdAppleProcSetCsm(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleProcSetthreadCsm(p0)")
private external fun wasmLibcUnixBsdAppleProcSetthreadCsm(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleGethostuuid(p0, p1)")
private external fun wasmLibcUnixBsdAppleGethostuuid(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleGethostid()")
private external fun wasmLibcUnixBsdAppleGethostid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleSethostid(p0)")
private external fun wasmLibcUnixBsdAppleSethostid(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleCCRandomGenerateBytes(p0, p1)")
private external fun wasmLibcUnixBsdAppleCCRandomGenerateBytes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleGetentropy(p0, p1)")
private external fun wasmLibcUnixBsdAppleGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleNsgetExecutablePath(p0, p1)")
private external fun wasmLibcUnixBsdAppleNsgetExecutablePath(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdAppleNsgetArgv()")
private external fun wasmLibcUnixBsdAppleNsgetArgv(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdAppleNsgetArgc()")
private external fun wasmLibcUnixBsdAppleNsgetArgc(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdAppleNsgetEnviron()")
private external fun wasmLibcUnixBsdAppleNsgetEnviron(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdAppleNsgetProgname()")
private external fun wasmLibcUnixBsdAppleNsgetProgname(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10) => addon.libcUnixBsdAppleMachVmMap(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10)")
private external fun wasmLibcUnixBsdAppleMachVmMap(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int, p5: Int, p6: String, p7: Int, p8: Int, p9: Int, p10: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleVmAllocate(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleVmAllocate(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleVmDeallocate(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleVmDeallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleHostStatistics64(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleHostStatistics64(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleHostProcessorInfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleHostProcessorInfo(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleTaskForPid(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleTaskForPid(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleTaskInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleTaskInfo(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleTaskCreate(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleTaskCreate(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleTaskTerminate(p0)")
private external fun wasmLibcUnixBsdAppleTaskTerminate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleTaskThreads(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleTaskThreads(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleHostStatistics(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleHostStatistics(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleSysdirStartSearchPathEnumeration(p0, p1)")
private external fun wasmLibcUnixBsdAppleSysdirStartSearchPathEnumeration(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleSysdirGetNextSearchPathEnumeration(p0, p1)")
private external fun wasmLibcUnixBsdAppleSysdirGetNextSearchPathEnumeration(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleGetattrlist(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleGetattrlist(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleFgetattrlist(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleFgetattrlist(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleGetattrlistat(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleGetattrlistat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleSetattrlist(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleSetattrlist(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleFsetattrlist(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleFsetattrlist(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdAppleSetattrlistat(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdAppleSetattrlistat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleGetattrlistbulk(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleGetattrlistbulk(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMallocSize(p0)")
private external fun wasmLibcUnixBsdAppleMallocSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleMallocGoodSize(p0)")
private external fun wasmLibcUnixBsdAppleMallocGoodSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleDirname(p0)")
private external fun wasmLibcUnixBsdAppleDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleBasename(p0)")
private external fun wasmLibcUnixBsdAppleBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleFreadlink(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleFreadlink(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdAppleExecvP(p0, p1, p2)")
private external fun wasmLibcUnixBsdAppleExecvP(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleQsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleQsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleClockSettime(p0, p1)")
private external fun wasmLibcUnixBsdAppleClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdAppleTaskSetInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdAppleTaskSetInfo(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdAppleIconvOpen(p0, p1)")
private external fun wasmLibcUnixBsdAppleIconvOpen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdAppleIconv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdAppleIconv(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdAppleIconvClose(p0)")
private external fun wasmLibcUnixBsdAppleIconvClose(addon: JsAny?, p0: String): Int

public actual var MACH_TASK_SELF: MachPortT
    get() = wasmLibcUnixBsdAppleGetMACHTASKSELF(unixBsdAppleNapiAddon).toCUint()
    set(value) {
        wasmLibcUnixBsdAppleSetMACHTASKSELF(unixBsdAppleNapiAddon, value.toInt())
    }

public actual val VM_PAGE_SIZE: VmSizeT
    get() = wasmLibcUnixBsdAppleGetVMPAGESIZE(unixBsdAppleNapiAddon).toULong().toUsize()

public actual fun setgrent() {
    wasmLibcUnixBsdAppleSetgrent(unixBsdAppleNapiAddon)
}

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixBsdAppleDaemon(unixBsdAppleNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixBsdAppleSemDestroy(unixBsdAppleNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixBsdAppleSemInit(unixBsdAppleNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdAppleAioRead(unixBsdAppleNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdAppleAioWrite(unixBsdAppleNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdAppleAioFsync(unixBsdAppleNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixBsdAppleAioError(unixBsdAppleNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixBsdAppleAioReturn(unixBsdAppleNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdAppleAioSuspend(unixBsdAppleNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdAppleAioCancel(unixBsdAppleNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixBsdAppleChflags(unixBsdAppleNapiAddon, path.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    wasmLibcUnixBsdAppleFchflags(unixBsdAppleNapiAddon, fd.toInt(), flags.toInt()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixBsdAppleClockGetres(unixBsdAppleNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixBsdAppleClockGettime(unixBsdAppleNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixBsdAppleLioListio(unixBsdAppleNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixBsdAppleDirfd(unixBsdAppleNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixBsdAppleLutimes(unixBsdAppleNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixBsdAppleGettimeofday(unixBsdAppleNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleGetutxent(unixBsdAppleNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleGetutxid(unixBsdAppleNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleGetutxline(unixBsdAppleNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdApplePututxline(unixBsdAppleNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixBsdAppleSetutxent(unixBsdAppleNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixBsdAppleEndutxent(unixBsdAppleNapiAddon)
}

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixBsdAppleUtmpxname(unixBsdAppleNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun asctime(tm: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleAsctime(unixBsdAppleNapiAddon, tm.rawAddress.toString()).toLong())

public actual fun ctime(clock: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleCtime(unixBsdAppleNapiAddon, clock.rawAddress.toString()).toLong())

public actual fun getdate(datestr: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleGetdate(unixBsdAppleNapiAddon, datestr.rawAddress.toString()).toLong())

public actual fun strptime(buf: ConstPtr, format: ConstPtr, timeptr: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleStrptime(unixBsdAppleNapiAddon, buf.rawAddress.toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()).toLong())

public actual fun asctimeR(tm: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleAsctimeR(unixBsdAppleNapiAddon, tm.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun ctimeR(clock: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleCtimeR(unixBsdAppleNapiAddon, clock.rawAddress.toString(), result.rawAddress.toString()).toLong())

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixBsdAppleGetnameinfo(unixBsdAppleNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun mincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixBsdAppleMincore(unixBsdAppleNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun sysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    wasmLibcUnixBsdAppleSysctlnametomib(unixBsdAppleNapiAddon, name.rawAddress.toString(), mibp.rawAddress.toString(), sizep.rawAddress.toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdAppleMprotect(unixBsdAppleNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    wasmLibcUnixBsdAppleSemget(unixBsdAppleNapiAddon, key.toInt(), nsems.toInt(), semflg.toInt()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdAppleSemctl(unixBsdAppleNapiAddon, semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasmLibcUnixBsdAppleSemop(unixBsdAppleNapiAddon, semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdAppleShmOpen(unixBsdAppleNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasmLibcUnixBsdAppleFtok(unixBsdAppleNapiAddon, pathname.rawAddress.toString(), projId.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleShmat(unixBsdAppleNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixBsdAppleShmdt(unixBsdAppleNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdAppleShmctl(unixBsdAppleNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixBsdAppleShmget(unixBsdAppleNapiAddon, key.toInt(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun sysctl(name: MutPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdAppleSysctl(unixBsdAppleNapiAddon, name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdAppleSysctlbyname(unixBsdAppleNapiAddon, name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun machAbsoluteTime(): ULong =
    wasmLibcUnixBsdAppleMachAbsoluteTime(unixBsdAppleNapiAddon).toULong()

public actual fun machTimebaseInfo(info: MutPtr): CInt =
    wasmLibcUnixBsdAppleMachTimebaseInfo(unixBsdAppleNapiAddon, info.rawAddress.toString()).toCInt()

public actual fun machHostSelf(): MachPortT =
    wasmLibcUnixBsdAppleMachHostSelf(unixBsdAppleNapiAddon).toCUint()

public actual fun machThreadSelf(): MachPortT =
    wasmLibcUnixBsdAppleMachThreadSelf(unixBsdAppleNapiAddon).toCUint()

public actual fun pthreadCondTimedwaitRelativeNp(cond: MutPtr, lock: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdApplePthreadCondTimedwaitRelativeNp(unixBsdAppleNapiAddon, cond.rawAddress.toString(), lock.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadAttrGetscope(unixBsdAppleNapiAddon, attr.rawAddress.toString(), contentionscope.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadAttrGetstackaddr(unixBsdAppleNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadAttrGetdetachstate(unixBsdAppleNapiAddon, attr.rawAddress.toString(), detachstate.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    wasmLibcUnixBsdApplePthreadAttrSetscope(unixBsdAppleNapiAddon, attr.rawAddress.toString(), contentionscope.toInt()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadAttrSetstackaddr(unixBsdAppleNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString()).toCInt()

public actual fun pthreadSetnameNp(name: ConstPtr): CInt =
    wasmLibcUnixBsdApplePthreadSetnameNp(unixBsdAppleNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixBsdApplePthreadGetnameNp(unixBsdAppleNapiAddon, thread.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadMachThreadNp(thread: PthreadT): MachPortT =
    wasmLibcUnixBsdApplePthreadMachThreadNp(unixBsdAppleNapiAddon, thread.toLong().toString()).toCUint()

public actual fun pthreadFromMachThreadNp(port: MachPortT): PthreadT =
    wasmLibcUnixBsdApplePthreadFromMachThreadNp(unixBsdAppleNapiAddon, port.toInt()).toULong().toUsize()

public actual fun pthreadGetStackaddrNp(thread: PthreadT): MutPtr =
    MutPtr(wasmLibcUnixBsdApplePthreadGetStackaddrNp(unixBsdAppleNapiAddon, thread.toLong().toString()).toLong())

public actual fun pthreadGetStacksizeNp(thread: PthreadT): SizeT =
    wasmLibcUnixBsdApplePthreadGetStacksizeNp(unixBsdAppleNapiAddon, thread.toLong().toString()).toULong().toUsize()

public actual fun pthreadMainNp(): CInt =
    wasmLibcUnixBsdApplePthreadMainNp(unixBsdAppleNapiAddon).toCInt()

public actual fun pthreadThreadidNp(thread: PthreadT, threadId: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadThreadidNp(unixBsdAppleNapiAddon, thread.toLong().toString(), threadId.rawAddress.toString()).toCInt()

public actual fun pthreadJitWriteProtectNp(enabled: CInt) {
    wasmLibcUnixBsdApplePthreadJitWriteProtectNp(unixBsdAppleNapiAddon, enabled.toInt())
}

public actual fun pthreadJitWriteProtectSupportedNp(): CInt =
    wasmLibcUnixBsdApplePthreadJitWriteProtectSupportedNp(unixBsdAppleNapiAddon).toCInt()

public actual fun pthreadJitWriteWithCallbackNp(callback: CFnPtr?, ctx: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadJitWriteWithCallbackNp(unixBsdAppleNapiAddon, (callback?.rawAddress ?: 0L).toString(), ctx.rawAddress.toString()).toCInt()

public actual fun pthreadJitWriteFreezeCallbacksNp() {
    wasmLibcUnixBsdApplePthreadJitWriteFreezeCallbacksNp(unixBsdAppleNapiAddon)
}

public actual fun pthreadCpuNumberNp(cpuNumberOut: MutPtr): CInt =
    wasmLibcUnixBsdApplePthreadCpuNumberNp(unixBsdAppleNapiAddon, cpuNumberOut.rawAddress.toString()).toCInt()

public actual fun osSyncWaitOnAddress(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT): CInt =
    wasmLibcUnixBsdAppleOsSyncWaitOnAddress(unixBsdAppleNapiAddon, addr.rawAddress.toString(), value.toLong().toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun osSyncWaitOnAddressWithDeadline(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, deadline: ULong): CInt =
    wasmLibcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(unixBsdAppleNapiAddon, addr.rawAddress.toString(), value.toLong().toString(), size.toLong().toString(), flags.toInt(), clockid.toInt(), deadline.toLong().toString()).toCInt()

public actual fun osSyncWaitOnAddressWithTimeout(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, timeoutNs: ULong): CInt =
    wasmLibcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(unixBsdAppleNapiAddon, addr.rawAddress.toString(), value.toLong().toString(), size.toLong().toString(), flags.toInt(), clockid.toInt(), timeoutNs.toLong().toString()).toCInt()

public actual fun osSyncWakeByAddressAny(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    wasmLibcUnixBsdAppleOsSyncWakeByAddressAny(unixBsdAppleNapiAddon, addr.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun osSyncWakeByAddressAll(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    wasmLibcUnixBsdAppleOsSyncWakeByAddressAll(unixBsdAppleNapiAddon, addr.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun osUnfairLockLock(lock: OsUnfairLockT) {
    wasmLibcUnixBsdAppleOsUnfairLockLock(unixBsdAppleNapiAddon, lock.rawAddress.toString())
}

public actual fun osUnfairLockTrylock(lock: OsUnfairLockT): Boolean =
    wasmLibcUnixBsdAppleOsUnfairLockTrylock(unixBsdAppleNapiAddon, lock.rawAddress.toString())

public actual fun osUnfairLockUnlock(lock: OsUnfairLockT) {
    wasmLibcUnixBsdAppleOsUnfairLockUnlock(unixBsdAppleNapiAddon, lock.rawAddress.toString())
}

public actual fun osUnfairLockAssertOwner(lock: OsUnfairLockT) {
    wasmLibcUnixBsdAppleOsUnfairLockAssertOwner(unixBsdAppleNapiAddon, lock.rawAddress.toString())
}

public actual fun osUnfairLockAssertNotOwner(lock: OsUnfairLockT) {
    wasmLibcUnixBsdAppleOsUnfairLockAssertNotOwner(unixBsdAppleNapiAddon, lock.rawAddress.toString())
}

public actual fun osLogCreate(subsystem: ConstPtr, category: ConstPtr): OsLogT =
    MutPtr(wasmLibcUnixBsdAppleOsLogCreate(unixBsdAppleNapiAddon, subsystem.rawAddress.toString(), category.rawAddress.toString()).toLong())

public actual fun osLogTypeEnabled(oslog: OsLogT, tpe: OsLogTypeT): Boolean =
    wasmLibcUnixBsdAppleOsLogTypeEnabled(unixBsdAppleNapiAddon, oslog.rawAddress.toString(), tpe.toInt())

public actual fun osSignpostIdMakeWithPointer(log: OsLogT, ptr: ConstPtr): OsSignpostIdT =
    wasmLibcUnixBsdAppleOsSignpostIdMakeWithPointer(unixBsdAppleNapiAddon, log.rawAddress.toString(), ptr.rawAddress.toString()).toULong()

public actual fun osSignpostIdGenerate(log: OsLogT): OsSignpostIdT =
    wasmLibcUnixBsdAppleOsSignpostIdGenerate(unixBsdAppleNapiAddon, log.rawAddress.toString()).toULong()

public actual fun osSignpostEnabled(log: OsLogT): Boolean =
    wasmLibcUnixBsdAppleOsSignpostEnabled(unixBsdAppleNapiAddon, log.rawAddress.toString())

public actual fun threadPolicySet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MachMsgTypeNumberT): KernReturnT =
    wasmLibcUnixBsdAppleThreadPolicySet(unixBsdAppleNapiAddon, thread.toInt(), flavor.toInt(), policyInfo.rawAddress.toString(), count.toInt()).toCInt()

public actual fun threadPolicyGet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MutPtr, getDefault: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleThreadPolicyGet(unixBsdAppleNapiAddon, thread.toInt(), flavor.toInt(), policyInfo.rawAddress.toString(), count.rawAddress.toString(), getDefault.rawAddress.toString()).toCInt()

public actual fun threadInfo(targetAct: ThreadInspectT, flavor: ThreadFlavorT, threadInfoOut: ThreadInfoT, threadInfoOutCnt: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleThreadInfo(unixBsdAppleNapiAddon, targetAct.toInt(), flavor.toInt(), threadInfoOut.rawAddress.toString(), threadInfoOutCnt.rawAddress.toString()).toCInt()

public actual fun error(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleError(unixBsdAppleNapiAddon).toLong())

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    wasmLibcUnixBsdAppleBacktrace(unixBsdAppleNapiAddon, buf.rawAddress.toString(), sz.toInt()).toCInt()

public actual fun backtraceSymbols(addrs: ConstPtr, sz: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleBacktraceSymbols(unixBsdAppleNapiAddon, addrs.rawAddress.toString(), sz.toInt()).toLong())

public actual fun backtraceSymbolsFd(addrs: ConstPtr, sz: CInt, fd: CInt) {
    wasmLibcUnixBsdAppleBacktraceSymbolsFd(unixBsdAppleNapiAddon, addrs.rawAddress.toString(), sz.toInt(), fd.toInt())
}

public actual fun backtraceFromFp(startfp: MutPtr, array: MutPtr, size: CInt): CInt =
    wasmLibcUnixBsdAppleBacktraceFromFp(unixBsdAppleNapiAddon, startfp.rawAddress.toString(), array.rawAddress.toString(), size.toInt()).toCInt()

public actual fun backtraceImageOffsets(array: ConstPtr, imageOffsets: MutPtr, size: CInt) {
    wasmLibcUnixBsdAppleBacktraceImageOffsets(unixBsdAppleNapiAddon, array.rawAddress.toString(), imageOffsets.rawAddress.toString(), size.toInt())
}

public actual fun backtraceAsync(array: MutPtr, length: SizeT, taskId: MutPtr): SizeT =
    wasmLibcUnixBsdAppleBacktraceAsync(unixBsdAppleNapiAddon, array.rawAddress.toString(), length.toLong().toString(), taskId.rawAddress.toString()).toULong().toUsize()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixBsdAppleStatfs(unixBsdAppleNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdAppleFstatfs(unixBsdAppleNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdAppleKevent(unixBsdAppleNapiAddon, kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun kevent64(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, flags: CUint, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdAppleKevent64(unixBsdAppleNapiAddon, kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr): CInt =
    wasmLibcUnixBsdAppleMount(unixBsdAppleNapiAddon, src.rawAddress.toString(), target.rawAddress.toString(), flags.toInt(), data.rawAddress.toString()).toCInt()

public actual fun fmount(src: ConstPtr, fd: CInt, flags: CInt, data: MutPtr): CInt =
    wasmLibcUnixBsdAppleFmount(unixBsdAppleNapiAddon, src.rawAddress.toString(), fd.toInt(), flags.toInt(), data.rawAddress.toString()).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    wasmLibcUnixBsdApplePtrace(unixBsdAppleNapiAddon, request.toInt(), pid, addr.rawAddress.toString(), data.toInt()).toCInt()

public actual fun quotactl(special: ConstPtr, cmd: CInt, id: CInt, data: MutPtr): CInt =
    wasmLibcUnixBsdAppleQuotactl(unixBsdAppleNapiAddon, special.rawAddress.toString(), cmd.toInt(), id.toInt(), data.rawAddress.toString()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixBsdAppleSethostname(unixBsdAppleNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun sendfile(fd: CInt, s: CInt, offset: OffT, len: MutPtr, hdtr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdAppleSendfile(unixBsdAppleNapiAddon, fd.toInt(), s.toInt(), offset.toString(), len.rawAddress.toString(), hdtr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixBsdAppleFutimens(unixBsdAppleNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixBsdAppleUtimensat(unixBsdAppleNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixBsdAppleOpenpty(unixBsdAppleNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixBsdAppleForkpty(unixBsdAppleNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixBsdAppleLoginTty(unixBsdAppleNapiAddon, fd.toInt()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdAppleDuplocale(unixBsdAppleNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT): CInt =
    wasmLibcUnixBsdAppleFreelocale(unixBsdAppleNapiAddon, loc.rawAddress.toString()).toCInt()

public actual fun localeconvL(loc: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleLocaleconvL(unixBsdAppleNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdAppleNewlocale(unixBsdAppleNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdAppleUselocale(unixBsdAppleNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun querylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr(wasmLibcUnixBsdAppleQuerylocale(unixBsdAppleNapiAddon, mask.toInt(), loc.rawAddress.toString()).toLong())

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixBsdAppleGetpriority(unixBsdAppleNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixBsdAppleSetpriority(unixBsdAppleNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    wasmLibcUnixBsdAppleGetdomainname(unixBsdAppleNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixBsdAppleSetdomainname(unixBsdAppleNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixBsdApplePreadv(unixBsdAppleNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixBsdApplePwritev(unixBsdAppleNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    wasmLibcUnixBsdAppleGetxattr(unixBsdAppleNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    wasmLibcUnixBsdAppleFgetxattr(unixBsdAppleNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    wasmLibcUnixBsdAppleSetxattr(unixBsdAppleNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    wasmLibcUnixBsdAppleFsetxattr(unixBsdAppleNapiAddon, filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), position.toInt(), flags.toInt()).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    wasmLibcUnixBsdAppleListxattr(unixBsdAppleNapiAddon, path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    wasmLibcUnixBsdAppleFlistxattr(unixBsdAppleNapiAddon, filedes.toInt(), list.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixBsdAppleRemovexattr(unixBsdAppleNapiAddon, path.rawAddress.toString(), name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun renamexNp(from: ConstPtr, to: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixBsdAppleRenamexNp(unixBsdAppleNapiAddon, from.rawAddress.toString(), to.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun renameatxNp(fromfd: CInt, from: ConstPtr, tofd: CInt, to: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixBsdAppleRenameatxNp(unixBsdAppleNapiAddon, fromfd.toInt(), from.rawAddress.toString(), tofd.toInt(), to.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr, flags: CInt): CInt =
    wasmLibcUnixBsdAppleFremovexattr(unixBsdAppleNapiAddon, filedes.toInt(), name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: CInt, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixBsdAppleGetgrouplist(unixBsdAppleNapiAddon, name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun initgroups(user: ConstPtr, basegroup: CInt): CInt =
    wasmLibcUnixBsdAppleInitgroups(unixBsdAppleNapiAddon, user.rawAddress.toString(), basegroup.toInt()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixBsdAppleWaitid(unixBsdAppleNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun brk(addr: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleBrk(unixBsdAppleNapiAddon, addr.rawAddress.toString()).toLong())

public actual fun sbrk(increment: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleSbrk(unixBsdAppleNapiAddon, increment.toInt()).toLong())

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixBsdAppleSettimeofday(unixBsdAppleNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun dyldImageCount(): UInt =
    wasmLibcUnixBsdAppleDyldImageCount(unixBsdAppleNapiAddon).toUInt()

public actual fun dyldGetImageHeader(imageIndex: UInt): ConstPtr =
    ConstPtr(wasmLibcUnixBsdAppleDyldGetImageHeader(unixBsdAppleNapiAddon, imageIndex.toInt()).toLong())

public actual fun dyldGetImageVmaddrSlide(imageIndex: UInt): IntptrT =
    wasmLibcUnixBsdAppleDyldGetImageVmaddrSlide(unixBsdAppleNapiAddon, imageIndex.toInt()).toLong().toIsize()

public actual fun dyldGetImageName(imageIndex: UInt): ConstPtr =
    ConstPtr(wasmLibcUnixBsdAppleDyldGetImageName(unixBsdAppleNapiAddon, imageIndex.toInt()).toLong())

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawn(unixBsdAppleNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnp(unixBsdAppleNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrInit(unixBsdAppleNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrDestroy(unixBsdAppleNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrGetsigdefault(unixBsdAppleNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrSetsigdefault(unixBsdAppleNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrGetsigmask(unixBsdAppleNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrSetsigmask(unixBsdAppleNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrGetflags(unixBsdAppleNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrSetflags(unixBsdAppleNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrGetpgroup(unixBsdAppleNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrSetpgroup(unixBsdAppleNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrSetarchprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrSetarchprefNp(unixBsdAppleNapiAddon, attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), subpref.rawAddress.toString(), ocount.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetarchprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrGetarchprefNp(unixBsdAppleNapiAddon, attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), subpref.rawAddress.toString(), ocount.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetbinprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrGetbinprefNp(unixBsdAppleNapiAddon, attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), ocount.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetbinprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnattrSetbinprefNp(unixBsdAppleNapiAddon, attr.rawAddress.toString(), count.toLong().toString(), pref.rawAddress.toString(), ocount.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnFileActionsInit(unixBsdAppleNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixBsdApplePosixSpawnFileActionsDestroy(unixBsdAppleNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixBsdApplePosixSpawnFileActionsAddopen(unixBsdAppleNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixBsdApplePosixSpawnFileActionsAddclose(unixBsdAppleNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixBsdApplePosixSpawnFileActionsAdddup2(unixBsdAppleNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixBsdAppleUname(unixBsdAppleNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun connectx(socket: CInt, endpoints: ConstPtr, associd: SaeAssocidT, flags: CUint, iov: ConstPtr, iovcnt: CUint, len: MutPtr, connid: MutPtr): CInt =
    wasmLibcUnixBsdAppleConnectx(unixBsdAppleNapiAddon, socket.toInt(), endpoints.rawAddress.toString(), associd.toInt(), flags.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), len.rawAddress.toString(), connid.rawAddress.toString()).toCInt()

public actual fun disconnectx(socket: CInt, associd: SaeAssocidT, connid: SaeConnidT): CInt =
    wasmLibcUnixBsdAppleDisconnectx(unixBsdAppleNapiAddon, socket.toInt(), associd.toInt(), connid.toInt()).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasmLibcUnixBsdAppleNtpAdjtime(unixBsdAppleNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasmLibcUnixBsdAppleNtpGettime(unixBsdAppleNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdAppleGetmntinfo(unixBsdAppleNapiAddon, mntbufp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getfsstat(mntbufp: MutPtr, bufsize: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdAppleGetfsstat(unixBsdAppleNapiAddon, mntbufp.rawAddress.toString(), bufsize.toInt(), flags.toInt()).toCInt()

public actual fun clonefile(src: ConstPtr, dst: ConstPtr, flags: UInt): CInt =
    wasmLibcUnixBsdAppleClonefile(unixBsdAppleNapiAddon, src.rawAddress.toString(), dst.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun clonefileat(srcDirfd: CInt, src: ConstPtr, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    wasmLibcUnixBsdAppleClonefileat(unixBsdAppleNapiAddon, srcDirfd.toInt(), src.rawAddress.toString(), dstDirfd.toInt(), dst.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun fclonefileat(srcfd: CInt, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    wasmLibcUnixBsdAppleFclonefileat(unixBsdAppleNapiAddon, srcfd.toInt(), dstDirfd.toInt(), dst.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun copyfile(from: ConstPtr, to: ConstPtr, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    wasmLibcUnixBsdAppleCopyfile(unixBsdAppleNapiAddon, from.rawAddress.toString(), to.rawAddress.toString(), state.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun fcopyfile(from: CInt, to: CInt, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    wasmLibcUnixBsdAppleFcopyfile(unixBsdAppleNapiAddon, from.toInt(), to.toInt(), state.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun copyfileStateFree(s: CopyfileStateT): CInt =
    wasmLibcUnixBsdAppleCopyfileStateFree(unixBsdAppleNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun copyfileStateAlloc(): CopyfileStateT =
    MutPtr(wasmLibcUnixBsdAppleCopyfileStateAlloc(unixBsdAppleNapiAddon).toLong())

public actual fun copyfileStateGet(s: CopyfileStateT, flags: UInt, dst: MutPtr): CInt =
    wasmLibcUnixBsdAppleCopyfileStateGet(unixBsdAppleNapiAddon, s.rawAddress.toString(), flags.toInt(), dst.rawAddress.toString()).toCInt()

public actual fun copyfileStateSet(s: CopyfileStateT, flags: UInt, src: ConstPtr): CInt =
    wasmLibcUnixBsdAppleCopyfileStateSet(unixBsdAppleNapiAddon, s.rawAddress.toString(), flags.toInt(), src.rawAddress.toString()).toCInt()

public actual fun machErrorString(errorValue: MachErrorT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMachErrorString(unixBsdAppleNapiAddon, errorValue.toInt()).toLong())

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasmLibcUnixBsdAppleMemsetS(unixBsdAppleNapiAddon, s.rawAddress.toString(), smax.toLong().toString(), c.toInt(), n.toLong().toString()).toCInt()

public actual fun memsetPattern4(b: MutPtr, pattern4: ConstPtr, len: SizeT) {
    wasmLibcUnixBsdAppleMemsetPattern4(unixBsdAppleNapiAddon, b.rawAddress.toString(), pattern4.rawAddress.toString(), len.toLong().toString())
}

public actual fun memsetPattern8(b: MutPtr, pattern8: ConstPtr, len: SizeT) {
    wasmLibcUnixBsdAppleMemsetPattern8(unixBsdAppleNapiAddon, b.rawAddress.toString(), pattern8.rawAddress.toString(), len.toLong().toString())
}

public actual fun memsetPattern16(b: MutPtr, pattern16: ConstPtr, len: SizeT) {
    wasmLibcUnixBsdAppleMemsetPattern16(unixBsdAppleNapiAddon, b.rawAddress.toString(), pattern16.rawAddress.toString(), len.toLong().toString())
}

public actual fun strtonum(numstr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstrp: MutPtr): CLonglong =
    wasmLibcUnixBsdAppleStrtonum(unixBsdAppleNapiAddon, numstr.rawAddress.toString(), minval.toLong().toString(), maxval.toLong().toString(), errstrp.rawAddress.toString()).toLong().toCLonglong()

public actual fun mstats(): Mstats {
    val kmRetLayout = Mstats.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixBsdAppleMstats(unixBsdAppleNapiAddon, kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocPrintf(format: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixBsdAppleMallocPrintf(unixBsdAppleNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun mallocZoneCheck(zone: MutPtr): BooleanT =
    wasmLibcUnixBsdAppleMallocZoneCheck(unixBsdAppleNapiAddon, zone.rawAddress.toString()).toCInt()

public actual fun mallocZonePrint(zone: MutPtr, verbose: BooleanT) {
    wasmLibcUnixBsdAppleMallocZonePrint(unixBsdAppleNapiAddon, zone.rawAddress.toString(), verbose.toInt())
}

public actual fun mallocZoneStatistics(zone: MutPtr, stats: MutPtr) {
    wasmLibcUnixBsdAppleMallocZoneStatistics(unixBsdAppleNapiAddon, zone.rawAddress.toString(), stats.rawAddress.toString())
}

public actual fun mallocZoneLog(zone: MutPtr, address: MutPtr) {
    wasmLibcUnixBsdAppleMallocZoneLog(unixBsdAppleNapiAddon, zone.rawAddress.toString(), address.rawAddress.toString())
}

public actual fun mallocZonePrintPtrInfo(ptr: MutPtr) {
    wasmLibcUnixBsdAppleMallocZonePrintPtrInfo(unixBsdAppleNapiAddon, ptr.rawAddress.toString())
}

public actual fun mallocDefaultZone(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMallocDefaultZone(unixBsdAppleNapiAddon).toLong())

public actual fun mallocZoneFromPtr(ptr: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMallocZoneFromPtr(unixBsdAppleNapiAddon, ptr.rawAddress.toString()).toLong())

public actual fun mallocZoneMalloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMallocZoneMalloc(unixBsdAppleNapiAddon, zone.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun mallocZoneValloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMallocZoneValloc(unixBsdAppleNapiAddon, zone.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun mallocZoneCalloc(zone: MutPtr, numItems: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMallocZoneCalloc(unixBsdAppleNapiAddon, zone.rawAddress.toString(), numItems.toLong().toString(), size.toLong().toString()).toLong())

public actual fun mallocZoneRealloc(zone: MutPtr, ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMallocZoneRealloc(unixBsdAppleNapiAddon, zone.rawAddress.toString(), ptr.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun mallocZoneFree(zone: MutPtr, ptr: MutPtr) {
    wasmLibcUnixBsdAppleMallocZoneFree(unixBsdAppleNapiAddon, zone.rawAddress.toString(), ptr.rawAddress.toString())
}

public actual fun procListpids(t: UInt, typeinfo: UInt, buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcListpids(unixBsdAppleNapiAddon, t.toInt(), typeinfo.toInt(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procListallpids(buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcListallpids(unixBsdAppleNapiAddon, buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procListpgrppids(pgrpid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcListpgrppids(unixBsdAppleNapiAddon, pgrpid, buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procListchildpids(ppid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcListchildpids(unixBsdAppleNapiAddon, ppid, buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procPidinfo(pid: CInt, flavor: CInt, arg: ULong, buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcPidinfo(unixBsdAppleNapiAddon, pid.toInt(), flavor.toInt(), arg.toLong().toString(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procPidfdinfo(pid: CInt, fd: CInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcPidfdinfo(unixBsdAppleNapiAddon, pid.toInt(), fd.toInt(), flavor.toInt(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procPidfileportinfo(pid: CInt, fileport: UInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    wasmLibcUnixBsdAppleProcPidfileportinfo(unixBsdAppleNapiAddon, pid.toInt(), fileport.toInt(), flavor.toInt(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procPidpath(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    wasmLibcUnixBsdAppleProcPidpath(unixBsdAppleNapiAddon, pid.toInt(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procName(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    wasmLibcUnixBsdAppleProcName(unixBsdAppleNapiAddon, pid.toInt(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procRegionfilename(pid: CInt, address: ULong, buffer: MutPtr, buffersize: UInt): CInt =
    wasmLibcUnixBsdAppleProcRegionfilename(unixBsdAppleNapiAddon, pid.toInt(), address.toLong().toString(), buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procKmsgbuf(buffer: MutPtr, buffersize: UInt): CInt =
    wasmLibcUnixBsdAppleProcKmsgbuf(unixBsdAppleNapiAddon, buffer.rawAddress.toString(), buffersize.toInt()).toCInt()

public actual fun procLibversion(major: MutPtr, minor: MutPtr): CInt =
    wasmLibcUnixBsdAppleProcLibversion(unixBsdAppleNapiAddon, major.rawAddress.toString(), minor.rawAddress.toString()).toCInt()

public actual fun procPidRusage(pid: CInt, flavor: CInt, buffer: MutPtr): CInt =
    wasmLibcUnixBsdAppleProcPidRusage(unixBsdAppleNapiAddon, pid.toInt(), flavor.toInt(), buffer.rawAddress.toString()).toCInt()

public actual fun procSetNoSmt(): CInt =
    wasmLibcUnixBsdAppleProcSetNoSmt(unixBsdAppleNapiAddon).toCInt()

public actual fun procSetthreadNoSmt(): CInt =
    wasmLibcUnixBsdAppleProcSetthreadNoSmt(unixBsdAppleNapiAddon).toCInt()

public actual fun procSetCsm(flags: UInt): CInt =
    wasmLibcUnixBsdAppleProcSetCsm(unixBsdAppleNapiAddon, flags.toInt()).toCInt()

public actual fun procSetthreadCsm(flags: UInt): CInt =
    wasmLibcUnixBsdAppleProcSetthreadCsm(unixBsdAppleNapiAddon, flags.toInt()).toCInt()

public actual fun gethostuuid(id: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdAppleGethostuuid(unixBsdAppleNapiAddon, id.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun gethostid(): CLong =
    wasmLibcUnixBsdAppleGethostid(unixBsdAppleNapiAddon).toLong().toCLong()

public actual fun sethostid(hostid: CLong) {
    wasmLibcUnixBsdAppleSethostid(unixBsdAppleNapiAddon, hostid.toLong().toString())
}

public actual fun cCRandomGenerateBytes(bytes: MutPtr, size: SizeT): CCRNGStatus =
    wasmLibcUnixBsdAppleCCRandomGenerateBytes(unixBsdAppleNapiAddon, bytes.rawAddress.toString(), size.toLong().toString())

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixBsdAppleGetentropy(unixBsdAppleNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun nsgetExecutablePath(buf: MutPtr, bufsize: MutPtr): CInt =
    wasmLibcUnixBsdAppleNsgetExecutablePath(unixBsdAppleNapiAddon, buf.rawAddress.toString(), bufsize.rawAddress.toString()).toCInt()

public actual fun nsgetArgv(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleNsgetArgv(unixBsdAppleNapiAddon).toLong())

public actual fun nsgetArgc(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleNsgetArgc(unixBsdAppleNapiAddon).toLong())

public actual fun nsgetEnviron(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleNsgetEnviron(unixBsdAppleNapiAddon).toLong())

public actual fun nsgetProgname(): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleNsgetProgname(unixBsdAppleNapiAddon).toLong())

public actual fun machVmMap(targetTask: VmMapT, address: MutPtr, size: MachVmSizeT, mask: MachVmOffsetT, flags: CInt, obj: MemEntryNamePortT, offset: MemoryObjectOffsetT, copy: BooleanT, curProtection: VmProtT, maxProtection: VmProtT, inheritance: VmInheritT): KernReturnT =
    wasmLibcUnixBsdAppleMachVmMap(unixBsdAppleNapiAddon, targetTask.toInt(), address.rawAddress.toString(), size.toLong().toString(), mask.toLong().toString(), flags.toInt(), obj.toInt(), offset.toLong().toString(), copy.toInt(), curProtection.toInt(), maxProtection.toInt(), inheritance.toInt()).toCInt()

public actual fun vmAllocate(targetTask: VmMapT, address: MutPtr, size: VmSizeT, flags: CInt): KernReturnT =
    wasmLibcUnixBsdAppleVmAllocate(unixBsdAppleNapiAddon, targetTask.toInt(), address.rawAddress.toString(), size.toLong().toString(), flags.toInt()).toCInt()

public actual fun vmDeallocate(targetTask: VmMapT, address: VmAddressT, size: VmSizeT): KernReturnT =
    wasmLibcUnixBsdAppleVmDeallocate(unixBsdAppleNapiAddon, targetTask.toInt(), address.toLong().toString(), size.toLong().toString()).toCInt()

public actual fun hostStatistics64(hostPriv: HostT, flavor: HostFlavorT, hostInfo64Out: HostInfo64T, hostInfo64OutCnt: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleHostStatistics64(unixBsdAppleNapiAddon, hostPriv.toInt(), flavor.toInt(), hostInfo64Out.rawAddress.toString(), hostInfo64OutCnt.rawAddress.toString()).toCInt()

public actual fun hostProcessorInfo(host: HostT, flavor: ProcessorFlavorT, outProcessorCount: MutPtr, outProcessorInfo: MutPtr, outProcessorInfoCnt: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleHostProcessorInfo(unixBsdAppleNapiAddon, host.toInt(), flavor.toInt(), outProcessorCount.rawAddress.toString(), outProcessorInfo.rawAddress.toString(), outProcessorInfoCnt.rawAddress.toString()).toCInt()

public actual fun taskForPid(host: MachPortT, pid: PidT, task: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleTaskForPid(unixBsdAppleNapiAddon, host.toInt(), pid, task.rawAddress.toString()).toCInt()

public actual fun taskInfo(host: MachPortT, flavor: TaskFlavorT, taskInfoOut: TaskInfoT, taskInfoCount: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleTaskInfo(unixBsdAppleNapiAddon, host.toInt(), flavor.toInt(), taskInfoOut.rawAddress.toString(), taskInfoCount.rawAddress.toString()).toCInt()

public actual fun taskCreate(targetTask: TaskT, ledgers: LedgerArrayT, ledgersCnt: MachMsgTypeNumberT, inheritMemory: BooleanT, childTask: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleTaskCreate(unixBsdAppleNapiAddon, targetTask.toInt(), ledgers.rawAddress.toString(), ledgersCnt.toInt(), inheritMemory.toInt(), childTask.rawAddress.toString()).toCInt()

public actual fun taskTerminate(targetTask: TaskT): KernReturnT =
    wasmLibcUnixBsdAppleTaskTerminate(unixBsdAppleNapiAddon, targetTask.toInt()).toCInt()

public actual fun taskThreads(targetTask: TaskInspectT, actList: MutPtr, actListCnt: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleTaskThreads(unixBsdAppleNapiAddon, targetTask.toInt(), actList.rawAddress.toString(), actListCnt.rawAddress.toString()).toCInt()

public actual fun hostStatistics(hostPriv: HostT, flavor: HostFlavorT, hostInfoOut: HostInfoT, hostInfoOutCnt: MutPtr): KernReturnT =
    wasmLibcUnixBsdAppleHostStatistics(unixBsdAppleNapiAddon, hostPriv.toInt(), flavor.toInt(), hostInfoOut.rawAddress.toString(), hostInfoOutCnt.rawAddress.toString()).toCInt()

public actual fun sysdirStartSearchPathEnumeration(dir: SysdirSearchPathDirectoryT, domainMask: SysdirSearchPathDomainMaskT): SysdirSearchPathEnumerationState =
    wasmLibcUnixBsdAppleSysdirStartSearchPathEnumeration(unixBsdAppleNapiAddon, dir.toInt(), domainMask.toInt()).toCUint()

public actual fun sysdirGetNextSearchPathEnumeration(state: SysdirSearchPathEnumerationState, path: MutPtr): SysdirSearchPathEnumerationState =
    wasmLibcUnixBsdAppleSysdirGetNextSearchPathEnumeration(unixBsdAppleNapiAddon, state.toInt(), path.rawAddress.toString()).toCUint()

public actual fun getattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasmLibcUnixBsdAppleGetattrlist(unixBsdAppleNapiAddon, path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()).toCInt()

public actual fun fgetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasmLibcUnixBsdAppleFgetattrlist(unixBsdAppleNapiAddon, fd.toInt(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()).toCInt()

public actual fun getattrlistat(fd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: CUlong): CInt =
    wasmLibcUnixBsdAppleGetattrlistat(unixBsdAppleNapiAddon, fd.toInt(), path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toLong().toString()).toCInt()

public actual fun setattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasmLibcUnixBsdAppleSetattrlist(unixBsdAppleNapiAddon, path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()).toCInt()

public actual fun fsetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasmLibcUnixBsdAppleFsetattrlist(unixBsdAppleNapiAddon, fd.toInt(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()).toCInt()

public actual fun setattrlistat(dirFd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    wasmLibcUnixBsdAppleSetattrlistat(unixBsdAppleNapiAddon, dirFd.toInt(), path.rawAddress.toString(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toInt()).toCInt()

public actual fun getattrlistbulk(dirfd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: ULong): CInt =
    wasmLibcUnixBsdAppleGetattrlistbulk(unixBsdAppleNapiAddon, dirfd.toInt(), attrList.rawAddress.toString(), attrBuf.rawAddress.toString(), attrBufSize.toLong().toString(), options.toLong().toString()).toCInt()

public actual fun mallocSize(ptr: ConstPtr): SizeT =
    wasmLibcUnixBsdAppleMallocSize(unixBsdAppleNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun mallocGoodSize(size: SizeT): SizeT =
    wasmLibcUnixBsdAppleMallocGoodSize(unixBsdAppleNapiAddon, size.toLong().toString()).toULong().toUsize()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleDirname(unixBsdAppleNapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleBasename(unixBsdAppleNapiAddon, path.rawAddress.toString()).toLong())

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixBsdAppleMkfifoat(unixBsdAppleNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixBsdAppleMknodat(unixBsdAppleNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev).toCInt()

public actual fun freadlink(fd: CInt, buf: MutPtr, size: SizeT): CInt =
    wasmLibcUnixBsdAppleFreadlink(unixBsdAppleNapiAddon, fd.toInt(), buf.rawAddress.toString(), size.toLong().toString()).toCInt()

public actual fun execvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    wasmLibcUnixBsdAppleExecvP(unixBsdAppleNapiAddon, file.rawAddress.toString(), searchPath.rawAddress.toString(), argv.rawAddress.toString()).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasmLibcUnixBsdAppleQsortR(unixBsdAppleNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), arg.rawAddress.toString(), (compar?.rawAddress ?: 0L).toString())
}

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixBsdAppleClockSettime(unixBsdAppleNapiAddon, clockId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdAppleMemmem(unixBsdAppleNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun taskSetInfo(targetTask: TaskT, flavor: TaskFlavorT, taskInfoIn: TaskInfoT, taskInfoInCnt: MachMsgTypeNumberT): KernReturnT =
    wasmLibcUnixBsdAppleTaskSetInfo(unixBsdAppleNapiAddon, targetTask.toInt(), flavor.toInt(), taskInfoIn.rawAddress.toString(), taskInfoInCnt.toInt()).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasmLibcUnixBsdAppleIconvOpen(unixBsdAppleNapiAddon, tocode.rawAddress.toString(), fromcode.rawAddress.toString()).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasmLibcUnixBsdAppleIconv(unixBsdAppleNapiAddon, cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    wasmLibcUnixBsdAppleIconvClose(unixBsdAppleNapiAddon, cd.rawAddress.toString()).toCInt()
