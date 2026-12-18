@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.IdtypeT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.DevT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdNetbsdlikeNapiAddon(): JsAny?

private val unixBsdNetbsdlikeNapiAddon: JsAny? = loadUnixBsdNetbsdlikeNapiAddon()

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeSetgrent()")
private external fun wasmLibcUnixBsdNetbsdlikeSetgrent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeSemDestroy(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeSemInit(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeDaemon(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeMincore(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeClockGetres(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeClockGettime(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeClockSettime(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeErrno()")
private external fun wasmLibcUnixBsdNetbsdlikeErrno(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeMemrchr(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeMkostemp(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikePwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikePwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikePreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikePreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeFutimens(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeFdatasync(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeLoginTty(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeGetpriority(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeSemTimedwait(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeSemGetvalue(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeSethostname(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePthreadSpinDestroy(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePthreadSpinLock(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePthreadSpinTrylock(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePthreadSpinUnlock(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikePthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikePthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikePthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePipe2(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikePpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikePpoll(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeInitgroups(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeGetdomainname(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeGetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeSetdomainname(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeSetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeUname(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeShmget(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeShmget(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeShmat(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeShmdt(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeShmctl(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikePosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikePosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePosixSpawnattrInit(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeGethostid()")
private external fun wasmLibcUnixBsdNetbsdlikeGethostid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeSethostid(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeSethostid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeFtok(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeFtok(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeDirname(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeBasename(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeGetentropy(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeSendmmsg(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeSendmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeRecvmmsg(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeRecvmmsg(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeClosefrom(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeClosefrom(addon: JsAny?, p0: Int): Int

public actual fun setgrent() {
    wasmLibcUnixBsdNetbsdlikeSetgrent(unixBsdNetbsdlikeNapiAddon)
}

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeSemDestroy(unixBsdNetbsdlikeNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixBsdNetbsdlikeSemInit(unixBsdNetbsdlikeNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeDaemon(unixBsdNetbsdlikeNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeAccept4(unixBsdNetbsdlikeNapiAddon, s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeMincore(unixBsdNetbsdlikeNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeClockGetres(unixBsdNetbsdlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeClockGettime(unixBsdNetbsdlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeClockSettime(unixBsdNetbsdlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeErrno(unixBsdNetbsdlikeNapiAddon).toLong())

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixBsdNetbsdlikeShmOpen(unixBsdNetbsdlikeNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeMemrchr(unixBsdNetbsdlikeNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeMkostemp(unixBsdNetbsdlikeNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeMkostemps(unixBsdNetbsdlikeNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixBsdNetbsdlikePwritev(unixBsdNetbsdlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixBsdNetbsdlikePreadv(unixBsdNetbsdlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeFutimens(unixBsdNetbsdlikeNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeUtimensat(unixBsdNetbsdlikeNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeFdatasync(unixBsdNetbsdlikeNapiAddon, fd.toInt()).toCInt()

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeLoginTty(unixBsdNetbsdlikeNapiAddon, fd.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixBsdNetbsdlikeGetpriority(unixBsdNetbsdlikeNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeSetpriority(unixBsdNetbsdlikeNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixBsdNetbsdlikeMknodat(unixBsdNetbsdlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixBsdNetbsdlikeMkfifoat(unixBsdNetbsdlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeSemTimedwait(unixBsdNetbsdlikeNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeSemGetvalue(unixBsdNetbsdlikeNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadCondattrSetclock(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeSethostname(unixBsdNetbsdlikeNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadMutexTimedlock(unixBsdNetbsdlikeNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadSpinInit(unixBsdNetbsdlikeNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadSpinDestroy(unixBsdNetbsdlikeNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadSpinLock(unixBsdNetbsdlikeNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadSpinTrylock(unixBsdNetbsdlikeNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadSpinUnlock(unixBsdNetbsdlikeNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadSetschedparam(unixBsdNetbsdlikeNapiAddon, native.toLong().toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePthreadGetschedparam(unixBsdNetbsdlikeNapiAddon, native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikePipe2(unixBsdNetbsdlikeNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePpoll(unixBsdNetbsdlikeNapiAddon, fds.rawAddress.toString(), nfds.toInt(), ts.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeGetgrouplist(unixBsdNetbsdlikeNapiAddon, name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasmLibcUnixBsdNetbsdlikeInitgroups(unixBsdNetbsdlikeNapiAddon, name.rawAddress.toString(), basegid.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeGetdomainname(unixBsdNetbsdlikeNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeSetdomainname(unixBsdNetbsdlikeNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeUname(unixBsdNetbsdlikeNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeShmget(unixBsdNetbsdlikeNapiAddon, key.toLong().toString(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeShmat(unixBsdNetbsdlikeNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeShmdt(unixBsdNetbsdlikeNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeShmctl(unixBsdNetbsdlikeNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeExecvpe(unixBsdNetbsdlikeNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeWaitid(unixBsdNetbsdlikeNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawn(unixBsdNetbsdlikeNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnp(unixBsdNetbsdlikeNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrInit(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrDestroy(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetflags(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetflags(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(unixBsdNetbsdlikeNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsInit(unixBsdNetbsdlikeNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(unixBsdNetbsdlikeNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(unixBsdNetbsdlikeNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(unixBsdNetbsdlikeNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(unixBsdNetbsdlikeNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeReallocarray(unixBsdNetbsdlikeNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun gethostid(): CLong =
    wasmLibcUnixBsdNetbsdlikeGethostid(unixBsdNetbsdlikeNapiAddon).toLong().toCLong()

public actual fun sethostid(hostid: CLong): CInt =
    wasmLibcUnixBsdNetbsdlikeSethostid(unixBsdNetbsdlikeNapiAddon, hostid.toLong().toString()).toCInt()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    wasmLibcUnixBsdNetbsdlikeFtok(unixBsdNetbsdlikeNapiAddon, path.rawAddress.toString(), id.toInt()).toLong().toCLong()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeDirname(unixBsdNetbsdlikeNapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeBasename(unixBsdNetbsdlikeNapiAddon, path.rawAddress.toString()).toLong())

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeGetentropy(unixBsdNetbsdlikeNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun sendmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeSendmmsg(unixBsdNetbsdlikeNapiAddon, sockfd.toInt(), mmsg.rawAddress.toString(), vlen.toInt(), flags.toInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, mmsg: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeRecvmmsg(unixBsdNetbsdlikeNapiAddon, sockfd.toInt(), mmsg.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeClosefrom(unixBsdNetbsdlikeNapiAddon, lowfd.toInt()).toCInt()
