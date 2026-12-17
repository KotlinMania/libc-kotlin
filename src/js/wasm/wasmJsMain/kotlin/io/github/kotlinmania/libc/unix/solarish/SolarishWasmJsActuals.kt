@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpAffinityT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpRsrcT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixSolarishNapiAddon(): JsAny?

private val unixSolarishNapiAddon: JsAny? = loadUnixSolarishNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetrlimit(p0, p1)")
private external fun wasmLibcUnixSolarishGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSetrlimit(p0, p1)")
private external fun wasmLibcUnixSolarishSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixSolarishStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSemDestroy(p0)")
private external fun wasmLibcUnixSolarishSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSemInit(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishAbs(p0)")
private external fun wasmLibcUnixSolarishAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishAcct(p0)")
private external fun wasmLibcUnixSolarishAcct(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishDirfd(p0)")
private external fun wasmLibcUnixSolarishDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishLabs(p0)")
private external fun wasmLibcUnixSolarishLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixSolarishRand()")
private external fun wasmLibcUnixSolarishRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSrand(p0)")
private external fun wasmLibcUnixSolarishSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetentropy(p0, p1)")
private external fun wasmLibcUnixSolarishGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixSolarishGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGettimeofday(p0, p1)")
private external fun wasmLibcUnixSolarishGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSettimeofday(p0, p1)")
private external fun wasmLibcUnixSolarishSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishGetifaddrs(p0)")
private external fun wasmLibcUnixSolarishGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishFreeifaddrs(p0)")
private external fun wasmLibcUnixSolarishFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixSolarishStackGetbounds(p0)")
private external fun wasmLibcUnixSolarishStackGetbounds(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishInitgroups(p0, p1)")
private external fun wasmLibcUnixSolarishInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSetgroups(p0, p1)")
private external fun wasmLibcUnixSolarishSetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSolarishIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSolarishIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishMprotect(p0, p1, p2)")
private external fun wasmLibcUnixSolarishMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixSolarishErrno()")
private external fun wasmLibcUnixSolarishErrno(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishClockGetres(p0, p1)")
private external fun wasmLibcUnixSolarishClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishClockGettime(p0, p1)")
private external fun wasmLibcUnixSolarishClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishClockSettime(p0, p1)")
private external fun wasmLibcUnixSolarishClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSolarishGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSolarishGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon) => addon.libcUnixSolarishSetpwent()")
private external fun wasmLibcUnixSolarishSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishEndpwent()")
private external fun wasmLibcUnixSolarishEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishGetpwent()")
private external fun wasmLibcUnixSolarishGetpwent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishFdatasync(p0)")
private external fun wasmLibcUnixSolarishFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishNlLanginfoL(p0, p1)")
private external fun wasmLibcUnixSolarishNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishDuplocale(p0)")
private external fun wasmLibcUnixSolarishDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishFreelocale(p0)")
private external fun wasmLibcUnixSolarishFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixSolarishNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishUselocale(p0)")
private external fun wasmLibcUnixSolarishUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixSolarishGetprogname()")
private external fun wasmLibcUnixSolarishGetprogname(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishSetprogname(p0)")
private external fun wasmLibcUnixSolarishSetprogname(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetloadavg(p0, p1)")
private external fun wasmLibcUnixSolarishGetloadavg(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetpriority(p0, p1)")
private external fun wasmLibcUnixSolarishGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixSolarishMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSethostname(p0, p1)")
private external fun wasmLibcUnixSolarishSethostname(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixSolarishIfNameindex()")
private external fun wasmLibcUnixSolarishIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishIfFreenameindex(p0)")
private external fun wasmLibcUnixSolarishIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixSolarishPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixSolarishPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSemTimedwait(p0, p1)")
private external fun wasmLibcUnixSolarishSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSemGetvalue(p0, p1)")
private external fun wasmLibcUnixSolarishSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixSolarishPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPthreadGetnameNp(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPthreadSetnameNp(p0, p1)")
private external fun wasmLibcUnixSolarishPthreadSetnameNp(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishGlobfree(p0)")
private external fun wasmLibcUnixSolarishGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixSolarishPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixSolarishPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixSolarishPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixSolarishPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnFileActionsAddclosefromNp(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAddclosefromNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnFileActionsAddchdir(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAddchdir(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnFileActionsAddchdirNp(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAddchdirNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnFileActionsAddfchdir(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnFileActionsAddfchdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixSolarishPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixSolarishPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetsigignoreNp(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetsigignoreNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetsigignoreNp(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetsigignoreNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixSolarishPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishShmat(p0, p1, p2)")
private external fun wasmLibcUnixSolarishShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishShmctl(p0, p1, p2)")
private external fun wasmLibcUnixSolarishShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishShmdt(p0)")
private external fun wasmLibcUnixSolarishShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishShmget(p0, p1, p2)")
private external fun wasmLibcUnixSolarishShmget(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixSolarishShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishShmUnlink(p0)")
private external fun wasmLibcUnixSolarishShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSeekdir(p0, p1)")
private external fun wasmLibcUnixSolarishSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixSolarishTelldir(p0)")
private external fun wasmLibcUnixSolarishTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishMadvise(p0, p1, p2)")
private external fun wasmLibcUnixSolarishMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishMsync(p0, p1, p2)")
private external fun wasmLibcUnixSolarishMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishMemalign(p0, p1)")
private external fun wasmLibcUnixSolarishMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixSolarishRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixSolarishRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishMkstemps(p0, p1)")
private external fun wasmLibcUnixSolarishMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishFutimesat(p0, p1, p2)")
private external fun wasmLibcUnixSolarishFutimesat(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishFutimens(p0, p1)")
private external fun wasmLibcUnixSolarishFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishNlLanginfo(p0)")
private external fun wasmLibcUnixSolarishNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishBind(p0, p1, p2)")
private external fun wasmLibcUnixSolarishBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishWritev(p0, p1, p2)")
private external fun wasmLibcUnixSolarishWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishReadv(p0, p1, p2)")
private external fun wasmLibcUnixSolarishReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixSolarishRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSolarishMqOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSolarishMqOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishMqClose(p0)")
private external fun wasmLibcUnixSolarishMqClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishMqUnlink(p0)")
private external fun wasmLibcUnixSolarishMqUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishMqReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishMqReceive(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishMqTimedreceive(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishMqTimedreceive(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishMqSend(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishMqSend(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishMqTimedsend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishMqTimedsend(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishMqGetattr(p0, p1)")
private external fun wasmLibcUnixSolarishMqGetattr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishMqSetattr(p0, p1, p2)")
private external fun wasmLibcUnixSolarishMqSetattr(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixSolarishPortCreate()")
private external fun wasmLibcUnixSolarishPortCreate(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishPortAssociate(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishPortAssociate(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPortDissociate(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPortDissociate(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPortGet(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPortGet(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishPortGetn(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishPortGetn(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPortSend(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPortSend(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishPortSendn(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishPortSendn(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSigaltstack(p0, p1)")
private external fun wasmLibcUnixSolarishSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSigsuspend(p0)")
private external fun wasmLibcUnixSolarishSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSemClose(p0)")
private external fun wasmLibcUnixSolarishSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixSolarishGetdtablesize()")
private external fun wasmLibcUnixSolarishGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixSolarishThrSelf()")
private external fun wasmLibcUnixSolarishThrSelf(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixSolarishSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixSolarishSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishGetgrnam(p0)")
private external fun wasmLibcUnixSolarishGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPthreadKill(p0, p1)")
private external fun wasmLibcUnixSolarishPthreadKill(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixSolarishSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixSolarishSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSchedGetparam(p0, p1)")
private external fun wasmLibcUnixSolarishSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSchedSetparam(p0, p1)")
private external fun wasmLibcUnixSolarishSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSchedGetscheduler(p0)")
private external fun wasmLibcUnixSolarishSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSemUnlink(p0)")
private external fun wasmLibcUnixSolarishSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishDaemon(p0, p1)")
private external fun wasmLibcUnixSolarishDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishNativeGetpwentR(p0, p1, p2)")
private external fun wasmLibcUnixSolarishNativeGetpwentR(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishNativeGetgrentR(p0, p1, p2)")
private external fun wasmLibcUnixSolarishNativeGetgrentR(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSigwait(p0, p1)")
private external fun wasmLibcUnixSolarishSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishGetgrgid(p0)")
private external fun wasmLibcUnixSolarishGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcUnixSolarishSetgrent()")
private external fun wasmLibcUnixSolarishSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishEndgrent()")
private external fun wasmLibcUnixSolarishEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishGetgrent()")
private external fun wasmLibcUnixSolarishGetgrent(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPopen(p0, p1)")
private external fun wasmLibcUnixSolarishPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishDup3(p0, p1, p2)")
private external fun wasmLibcUnixSolarishDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUname(p0)")
private external fun wasmLibcUnixSolarishUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPipe2(p0, p1)")
private external fun wasmLibcUnixSolarishPipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishMakeutx(p0)")
private external fun wasmLibcUnixSolarishMakeutx(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishModutx(p0)")
private external fun wasmLibcUnixSolarishModutx(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishUpdwtmpx(p0, p1)")
private external fun wasmLibcUnixSolarishUpdwtmpx(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixSolarishUtmpxname(p0)")
private external fun wasmLibcUnixSolarishUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixSolarishGetutxent()")
private external fun wasmLibcUnixSolarishGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishGetutxid(p0)")
private external fun wasmLibcUnixSolarishGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishGetutxline(p0)")
private external fun wasmLibcUnixSolarishGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishPututxline(p0)")
private external fun wasmLibcUnixSolarishPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixSolarishSetutxent()")
private external fun wasmLibcUnixSolarishSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishEndutxent()")
private external fun wasmLibcUnixSolarishEndutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishEndutent()")
private external fun wasmLibcUnixSolarishEndutent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixSolarishGetutent()")
private external fun wasmLibcUnixSolarishGetutent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishGetutid(p0)")
private external fun wasmLibcUnixSolarishGetutid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishGetutline(p0)")
private external fun wasmLibcUnixSolarishGetutline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishPututline(p0)")
private external fun wasmLibcUnixSolarishPututline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixSolarishSetutent()")
private external fun wasmLibcUnixSolarishSetutent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixSolarishUtmpname(p0)")
private external fun wasmLibcUnixSolarishUtmpname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetutmp(p0, p1)")
private external fun wasmLibcUnixSolarishGetutmp(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetutmpx(p0, p1)")
private external fun wasmLibcUnixSolarishGetutmpx(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishUpdwtmp(p0, p1)")
private external fun wasmLibcUnixSolarishUpdwtmp(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixSolarishNtpAdjtime(p0)")
private external fun wasmLibcUnixSolarishNtpAdjtime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishNtpGettime(p0)")
private external fun wasmLibcUnixSolarishNtpGettime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixSolarishTimerCreate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishTimerDelete(p0)")
private external fun wasmLibcUnixSolarishTimerDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishTimerGetoverrun(p0)")
private external fun wasmLibcUnixSolarishTimerGetoverrun(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishTimerGettime(p0, p1)")
private external fun wasmLibcUnixSolarishTimerGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishTimerSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGet(p0)")
private external fun wasmLibcUnixSolarishUcredGet(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetpeerucred(p0, p1)")
private external fun wasmLibcUnixSolarishGetpeerucred(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredFree(p0)")
private external fun wasmLibcUnixSolarishUcredFree(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGeteuid(p0)")
private external fun wasmLibcUnixSolarishUcredGeteuid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetruid(p0)")
private external fun wasmLibcUnixSolarishUcredGetruid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetsuid(p0)")
private external fun wasmLibcUnixSolarishUcredGetsuid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetegid(p0)")
private external fun wasmLibcUnixSolarishUcredGetegid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetrgid(p0)")
private external fun wasmLibcUnixSolarishUcredGetrgid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetsgid(p0)")
private external fun wasmLibcUnixSolarishUcredGetsgid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishUcredGetgroups(p0, p1)")
private external fun wasmLibcUnixSolarishUcredGetgroups(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetpid(p0)")
private external fun wasmLibcUnixSolarishUcredGetpid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetprojid(p0)")
private external fun wasmLibcUnixSolarishUcredGetprojid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishUcredGetzoneid(p0)")
private external fun wasmLibcUnixSolarishUcredGetzoneid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishUcredGetpflags(p0, p1)")
private external fun wasmLibcUnixSolarishUcredGetpflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixSolarishUcredSize()")
private external fun wasmLibcUnixSolarishUcredSize(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishPsetCreate(p0)")
private external fun wasmLibcUnixSolarishPsetCreate(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishPsetDestroy(p0)")
private external fun wasmLibcUnixSolarishPsetDestroy(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishPsetAssign(p0, p1, p2)")
private external fun wasmLibcUnixSolarishPsetAssign(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishPsetInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishPsetInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishPsetBind(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishPsetBind(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPsetList(p0, p1)")
private external fun wasmLibcUnixSolarishPsetList(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPsetSetattr(p0, p1)")
private external fun wasmLibcUnixSolarishPsetSetattr(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPsetGetattr(p0, p1)")
private external fun wasmLibcUnixSolarishPsetGetattr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishProcessorBind(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishProcessorBind(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishPOnline(p0, p1)")
private external fun wasmLibcUnixSolarishPOnline(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishProcessorInfo(p0, p1)")
private external fun wasmLibcUnixSolarishProcessorInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixSolarishGetexecname()")
private external fun wasmLibcUnixSolarishGetexecname(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixSolarishGethostid()")
private external fun wasmLibcUnixSolarishGethostid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixSolarishGetpflags(p0)")
private external fun wasmLibcUnixSolarishGetpflags(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSetpflags(p0, p1)")
private external fun wasmLibcUnixSolarishSetpflags(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSysinfo(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSysinfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixSolarishDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixSolarishGetpagesize()")
private external fun wasmLibcUnixSolarishGetpagesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetpagesizes(p0, p1)")
private external fun wasmLibcUnixSolarishGetpagesizes(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishMmapobj(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishMmapobj(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixSolarishMeminfo(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixSolarishMeminfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishStrsep(p0, p1)")
private external fun wasmLibcUnixSolarishStrsep(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishGetisax(p0, p1)")
private external fun wasmLibcUnixSolarishGetisax(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishBacktrace(p0, p1)")
private external fun wasmLibcUnixSolarishBacktrace(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishBacktraceSymbols(p0, p1)")
private external fun wasmLibcUnixSolarishBacktraceSymbols(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishBacktraceSymbolsFd(p0, p1, p2)")
private external fun wasmLibcUnixSolarishBacktraceSymbolsFd(addon: JsAny?, p0: String, p1: Int, p2: Int)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishGetoptLong(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishGetoptLong(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixSolarishSync()")
private external fun wasmLibcUnixSolarishSync(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishAioCancel(p0, p1)")
private external fun wasmLibcUnixSolarishAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishAioError(p0)")
private external fun wasmLibcUnixSolarishAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishAioFsync(p0, p1)")
private external fun wasmLibcUnixSolarishAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishAioRead(p0)")
private external fun wasmLibcUnixSolarishAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishAioReturn(p0)")
private external fun wasmLibcUnixSolarishAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixSolarishAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishAioWaitn(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishAioWaitn(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishAioWrite(p0)")
private external fun wasmLibcUnixSolarishAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishExternMajor(p0, p1)")
private external fun wasmLibcUnixSolarishExternMajor(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishExternMinor(p0, p1)")
private external fun wasmLibcUnixSolarishExternMinor(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishExternMakedev(p0, p1, p2)")
private external fun wasmLibcUnixSolarishExternMakedev(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon) => addon.libcUnixSolarishArc4random()")
private external fun wasmLibcUnixSolarishArc4random(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixSolarishArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixSolarishArc4randomUniform(p0)")
private external fun wasmLibcUnixSolarishArc4randomUniform(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishSecureGetenv(p0)")
private external fun wasmLibcUnixSolarishSecureGetenv(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishStrftimeL(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishStrftimeL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishSendfile(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishSendfile(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishSendfilev(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishSendfilev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixSolarishLgrpInit(p0)")
private external fun wasmLibcUnixSolarishLgrpInit(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixSolarishLgrpFini(p0)")
private external fun wasmLibcUnixSolarishLgrpFini(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishLgrpAffinityGet(p0, p1, p2)")
private external fun wasmLibcUnixSolarishLgrpAffinityGet(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishLgrpAffinitySet(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishLgrpAffinitySet(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishLgrpCpus(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishLgrpCpus(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishLgrpMemSize(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishLgrpMemSize(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0) => addon.libcUnixSolarishLgrpNlgrps(p0)")
private external fun wasmLibcUnixSolarishLgrpNlgrps(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishLgrpView(p0)")
private external fun wasmLibcUnixSolarishLgrpView(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishLgrpHome(p0, p1)")
private external fun wasmLibcUnixSolarishLgrpHome(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishLgrpVersion(p0)")
private external fun wasmLibcUnixSolarishLgrpVersion(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishLgrpResources(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishLgrpResources(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishLgrpRoot(p0)")
private external fun wasmLibcUnixSolarishLgrpRoot(addon: JsAny?, p0: String): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixSolarishGetrlimit(unixSolarishNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixSolarishSetrlimit(unixSolarishNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixSolarishStrerrorR(unixSolarishNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixSolarishSemDestroy(unixSolarishNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixSolarishSemInit(unixSolarishNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixSolarishAbs(unixSolarishNapiAddon, i.toInt()).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    wasmLibcUnixSolarishAcct(unixSolarishNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixSolarishDirfd(unixSolarishNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixSolarishLabs(unixSolarishNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixSolarishRand(unixSolarishNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixSolarishSrand(unixSolarishNapiAddon, seed.toInt())
}

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixSolarishGetentropy(unixSolarishNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun getrandom(bbuf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixSolarishGetrandom(unixSolarishNapiAddon, bbuf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixSolarishGettimeofday(unixSolarishNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixSolarishSettimeofday(unixSolarishNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcUnixSolarishGetifaddrs(unixSolarishNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcUnixSolarishFreeifaddrs(unixSolarishNapiAddon, ifa.rawAddress.toString())
}

public actual fun stackGetbounds(sp: MutPtr): CInt =
    wasmLibcUnixSolarishStackGetbounds(unixSolarishNapiAddon, sp.rawAddress.toString()).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixSolarishGetgrouplist(unixSolarishNapiAddon, name.rawAddress.toString(), basegid.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasmLibcUnixSolarishInitgroups(unixSolarishNapiAddon, name.rawAddress.toString(), basegid.toInt()).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasmLibcUnixSolarishSetgroups(unixSolarishNapiAddon, ngroups.toInt(), ptr.rawAddress.toString()).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixSolarishIoctl(unixSolarishNapiAddon, fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixSolarishMprotect(unixSolarishNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(wasmLibcUnixSolarishErrno(unixSolarishNapiAddon).toLong())

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixSolarishClockGetres(unixSolarishNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixSolarishClockGettime(unixSolarishNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixSolarishClockNanosleep(unixSolarishNapiAddon, clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixSolarishClockSettime(unixSolarishNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixSolarishGetnameinfo(unixSolarishNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun setpwent() {
    wasmLibcUnixSolarishSetpwent(unixSolarishNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixSolarishEndpwent(unixSolarishNapiAddon)
}

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetpwent(unixSolarishNapiAddon).toLong())

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixSolarishFdatasync(unixSolarishNapiAddon, fd.toInt()).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixSolarishNlLanginfoL(unixSolarishNapiAddon, item.toInt(), locale.rawAddress.toString()).toLong())

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixSolarishDuplocale(unixSolarishNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixSolarishFreelocale(unixSolarishNapiAddon, loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixSolarishNewlocale(unixSolarishNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixSolarishUselocale(unixSolarishNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasmLibcUnixSolarishGetprogname(unixSolarishNapiAddon).toLong())

public actual fun setprogname(name: ConstPtr) {
    wasmLibcUnixSolarishSetprogname(unixSolarishNapiAddon, name.rawAddress.toString())
}

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixSolarishGetloadavg(unixSolarishNapiAddon, loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: CInt): CInt =
    wasmLibcUnixSolarishGetpriority(unixSolarishNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    wasmLibcUnixSolarishSetpriority(unixSolarishNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixSolarishMknodat(unixSolarishNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixSolarishMkfifoat(unixSolarishNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasmLibcUnixSolarishSethostname(unixSolarishNapiAddon, name.rawAddress.toString(), len.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixSolarishIfNameindex(unixSolarishNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixSolarishIfFreenameindex(unixSolarishNapiAddon, ptr.rawAddress.toString())
}

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixSolarishPthreadCreate(unixSolarishNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixSolarishPthreadAttrGetstack(unixSolarishNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixSolarishPthreadCondattrGetclock(unixSolarishNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixSolarishPthreadCondattrSetclock(unixSolarishNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixSolarishSemTimedwait(unixSolarishNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixSolarishSemGetvalue(unixSolarishNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixSolarishPthreadMutexTimedlock(unixSolarishNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(tid: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixSolarishPthreadGetnameNp(unixSolarishNapiAddon, tid.toInt(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadSetnameNp(tid: PthreadT, name: ConstPtr): CInt =
    wasmLibcUnixSolarishPthreadSetnameNp(unixSolarishNapiAddon, tid.toInt(), name.rawAddress.toString()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixSolarishWaitid(unixSolarishNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixSolarishGlob(unixSolarishNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixSolarishGlobfree(unixSolarishNapiAddon, pglob.rawAddress.toString())
}

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixSolarishPosixFallocate(unixSolarishNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixSolarishPosixMadvise(unixSolarishNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawn(unixSolarishNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnp(unixSolarishNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsInit(unixSolarishNapiAddon, fileActions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsDestroy(unixSolarishNapiAddon, fileActions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAddopen(unixSolarishNapiAddon, fileActions.rawAddress.toString(), fildes.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAddclose(unixSolarishNapiAddon, fileActions.rawAddress.toString(), fildes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAdddup2(unixSolarishNapiAddon, fileActions.rawAddress.toString(), fildes.toInt(), newfildes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(fileActions: MutPtr, lowfiledes: CInt): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAddclosefromNp(unixSolarishNapiAddon, fileActions.rawAddress.toString(), lowfiledes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdir(fileActions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAddchdir(unixSolarishNapiAddon, fileActions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(fileActions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAddchdirNp(unixSolarishNapiAddon, fileActions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddfchdir(fileActions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixSolarishPosixSpawnFileActionsAddfchdir(unixSolarishNapiAddon, fileActions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrInit(unixSolarishNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrDestroy(unixSolarishNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetflags(unixSolarishNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetflags(unixSolarishNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetpgroup(unixSolarishNapiAddon, attr.rawAddress.toString(), pgroup).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetpgroup(unixSolarishNapiAddon, attr.rawAddress.toString(), pgroup.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetschedparam(unixSolarishNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetschedparam(unixSolarishNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetschedpolicy(unixSolarishNapiAddon, attr.rawAddress.toString(), policy.toInt()).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetschedpolicy(unixSolarishNapiAddon, attr.rawAddress.toString(), policy.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetsigdefault(unixSolarishNapiAddon, attr.rawAddress.toString(), sigdefault.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetsigdefault(unixSolarishNapiAddon, attr.rawAddress.toString(), sigdefault.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigignoreNp(attr: MutPtr, sigignore: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetsigignoreNp(unixSolarishNapiAddon, attr.rawAddress.toString(), sigignore.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigignoreNp(attr: ConstPtr, sigignore: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetsigignoreNp(unixSolarishNapiAddon, attr.rawAddress.toString(), sigignore.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrSetsigmask(unixSolarishNapiAddon, attr.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    wasmLibcUnixSolarishPosixSpawnattrGetsigmask(unixSolarishNapiAddon, attr.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixSolarishShmat(unixSolarishNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixSolarishShmctl(unixSolarishNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixSolarishShmdt(unixSolarishNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixSolarishShmget(unixSolarishNapiAddon, key.toInt(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixSolarishShmOpen(unixSolarishNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixSolarishShmUnlink(unixSolarishNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixSolarishSeekdir(unixSolarishNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixSolarishTelldir(unixSolarishNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixSolarishMadvise(unixSolarishNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixSolarishMsync(unixSolarishNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixSolarishMemalign(unixSolarishNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixSolarishRecvfrom(unixSolarishNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixSolarishMkstemps(unixSolarishNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixSolarishFutimesat(unixSolarishNapiAddon, fd.toInt(), path.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun futimens(dirfd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixSolarishFutimens(unixSolarishNapiAddon, dirfd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixSolarishUtimensat(unixSolarishNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixSolarishNlLanginfo(unixSolarishNapiAddon, item.toInt()).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixSolarishBind(unixSolarishNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixSolarishWritev(unixSolarishNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixSolarishReadv(unixSolarishNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixSolarishSendmsg(unixSolarishNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixSolarishRecvmsg(unixSolarishNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun accept4(fd: CInt, address: MutPtr, addressLen: MutPtr, flags: CInt): CInt =
    wasmLibcUnixSolarishAccept4(unixSolarishNapiAddon, fd.toInt(), address.rawAddress.toString(), addressLen.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(wasmLibcUnixSolarishMqOpen(unixSolarishNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun mqClose(mqd: MqdT): CInt =
    wasmLibcUnixSolarishMqClose(unixSolarishNapiAddon, mqd.rawAddress.toString()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasmLibcUnixSolarishMqUnlink(unixSolarishNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasmLibcUnixSolarishMqReceive(unixSolarishNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()).toLong().toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasmLibcUnixSolarishMqTimedreceive(unixSolarishNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasmLibcUnixSolarishMqSend(unixSolarishNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasmLibcUnixSolarishMqTimedsend(unixSolarishNapiAddon, mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasmLibcUnixSolarishMqGetattr(unixSolarishNapiAddon, mqd.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasmLibcUnixSolarishMqSetattr(unixSolarishNapiAddon, mqd.rawAddress.toString(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()).toCInt()

public actual fun portCreate(): CInt =
    wasmLibcUnixSolarishPortCreate(unixSolarishNapiAddon).toCInt()

public actual fun portAssociate(port: CInt, source: CInt, obj: UintptrT, events: CInt, user: MutPtr): CInt =
    wasmLibcUnixSolarishPortAssociate(unixSolarishNapiAddon, port.toInt(), source.toInt(), obj.toLong().toString(), events.toInt(), user.rawAddress.toString()).toCInt()

public actual fun portDissociate(port: CInt, source: CInt, obj: UintptrT): CInt =
    wasmLibcUnixSolarishPortDissociate(unixSolarishNapiAddon, port.toInt(), source.toInt(), obj.toLong().toString()).toCInt()

public actual fun portGet(port: CInt, pe: MutPtr, timeout: MutPtr): CInt =
    wasmLibcUnixSolarishPortGet(unixSolarishNapiAddon, port.toInt(), pe.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun portGetn(port: CInt, peList: MutPtr, max: CUint, nget: MutPtr, timeout: MutPtr): CInt =
    wasmLibcUnixSolarishPortGetn(unixSolarishNapiAddon, port.toInt(), peList.rawAddress.toString(), max.toInt(), nget.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun portSend(port: CInt, events: CInt, user: MutPtr): CInt =
    wasmLibcUnixSolarishPortSend(unixSolarishNapiAddon, port.toInt(), events.toInt(), user.rawAddress.toString()).toCInt()

public actual fun portSendn(portList: MutPtr, errorList: MutPtr, nent: CUint, events: CInt, user: MutPtr): CInt =
    wasmLibcUnixSolarishPortSendn(unixSolarishNapiAddon, portList.rawAddress.toString(), errorList.rawAddress.toString(), nent.toInt(), events.toInt(), user.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixSolarishGetgrgidR(unixSolarishNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixSolarishSigaltstack(unixSolarishNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixSolarishSigsuspend(unixSolarishNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixSolarishSemClose(unixSolarishNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixSolarishGetdtablesize(unixSolarishNapiAddon).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixSolarishGetgrnamR(unixSolarishNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun thrSelf(): ThreadT =
    wasmLibcUnixSolarishThrSelf(unixSolarishNapiAddon).toCUint()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixSolarishPthreadSigmask(unixSolarishNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixSolarishSemOpen(unixSolarishNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetgrnam(unixSolarishNapiAddon, name.rawAddress.toString()).toLong())

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixSolarishPthreadKill(unixSolarishNapiAddon, thread.toInt(), sig.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixSolarishSchedGetPriorityMin(unixSolarishNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixSolarishSchedGetPriorityMax(unixSolarishNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixSolarishSchedGetparam(unixSolarishNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixSolarishSchedSetparam(unixSolarishNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixSolarishSchedGetscheduler(unixSolarishNapiAddon, pid).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixSolarishSchedSetscheduler(unixSolarishNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixSolarishSemUnlink(unixSolarishNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixSolarishDaemon(unixSolarishNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixSolarishGetpwnamR(unixSolarishNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixSolarishGetpwuidR(unixSolarishNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun nativeGetpwentR(pwd: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasmLibcUnixSolarishNativeGetpwentR(unixSolarishNapiAddon, pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()).toLong())

public actual fun nativeGetgrentR(grp: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasmLibcUnixSolarishNativeGetgrentR(unixSolarishNapiAddon, grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()).toLong())

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixSolarishSigwait(unixSolarishNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixSolarishPthreadAtfork(unixSolarishNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetgrgid(unixSolarishNapiAddon, gid.toInt()).toLong())

public actual fun setgrent() {
    wasmLibcUnixSolarishSetgrent(unixSolarishNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixSolarishEndgrent(unixSolarishNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetgrent(unixSolarishNapiAddon).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishPopen(unixSolarishNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasmLibcUnixSolarishDup3(unixSolarishNapiAddon, src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixSolarishUname(unixSolarishNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixSolarishPipe2(unixSolarishNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun makeutx(ux: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishMakeutx(unixSolarishNapiAddon, ux.rawAddress.toString()).toLong())

public actual fun modutx(ux: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishModutx(unixSolarishNapiAddon, ux.rawAddress.toString()).toLong())

public actual fun updwtmpx(file: ConstPtr, ut: MutPtr) {
    wasmLibcUnixSolarishUpdwtmpx(unixSolarishNapiAddon, file.rawAddress.toString(), ut.rawAddress.toString())
}

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixSolarishUtmpxname(unixSolarishNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetutxent(unixSolarishNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetutxid(unixSolarishNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetutxline(unixSolarishNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishPututxline(unixSolarishNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixSolarishSetutxent(unixSolarishNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixSolarishEndutxent(unixSolarishNapiAddon)
}

public actual fun endutent() {
    wasmLibcUnixSolarishEndutent(unixSolarishNapiAddon)
}

public actual fun getutent(): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetutent(unixSolarishNapiAddon).toLong())

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetutid(unixSolarishNapiAddon, u.rawAddress.toString()).toLong())

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishGetutline(unixSolarishNapiAddon, u.rawAddress.toString()).toLong())

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishPututline(unixSolarishNapiAddon, u.rawAddress.toString()).toLong())

public actual fun setutent() {
    wasmLibcUnixSolarishSetutent(unixSolarishNapiAddon)
}

public actual fun utmpname(file: ConstPtr): CInt =
    wasmLibcUnixSolarishUtmpname(unixSolarishNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    wasmLibcUnixSolarishGetutmp(unixSolarishNapiAddon, ux.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    wasmLibcUnixSolarishGetutmpx(unixSolarishNapiAddon, u.rawAddress.toString(), ux.rawAddress.toString())
}

public actual fun updwtmp(file: ConstPtr, u: MutPtr) {
    wasmLibcUnixSolarishUpdwtmp(unixSolarishNapiAddon, file.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasmLibcUnixSolarishNtpAdjtime(unixSolarishNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasmLibcUnixSolarishNtpGettime(unixSolarishNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixSolarishTimerCreate(unixSolarishNapiAddon, clockId.toInt(), evp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixSolarishTimerDelete(unixSolarishNapiAddon, timerid.toInt()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixSolarishTimerGetoverrun(unixSolarishNapiAddon, timerid.toInt()).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    wasmLibcUnixSolarishTimerGettime(unixSolarishNapiAddon, timerid.toInt(), value.rawAddress.toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    wasmLibcUnixSolarishTimerSettime(unixSolarishNapiAddon, timerid.toInt(), flags.toInt(), value.rawAddress.toString(), ovalue.rawAddress.toString()).toCInt()

public actual fun ucredGet(pid: PidT): MutPtr =
    MutPtr(wasmLibcUnixSolarishUcredGet(unixSolarishNapiAddon, pid).toLong())

public actual fun getpeerucred(fd: CInt, ucred: MutPtr): CInt =
    wasmLibcUnixSolarishGetpeerucred(unixSolarishNapiAddon, fd.toInt(), ucred.rawAddress.toString()).toCInt()

public actual fun ucredFree(ucred: MutPtr) {
    wasmLibcUnixSolarishUcredFree(unixSolarishNapiAddon, ucred.rawAddress.toString())
}

public actual fun ucredGeteuid(ucred: ConstPtr): UidT =
    wasmLibcUnixSolarishUcredGeteuid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toUInt()

public actual fun ucredGetruid(ucred: ConstPtr): UidT =
    wasmLibcUnixSolarishUcredGetruid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toUInt()

public actual fun ucredGetsuid(ucred: ConstPtr): UidT =
    wasmLibcUnixSolarishUcredGetsuid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toUInt()

public actual fun ucredGetegid(ucred: ConstPtr): GidT =
    wasmLibcUnixSolarishUcredGetegid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toUInt()

public actual fun ucredGetrgid(ucred: ConstPtr): GidT =
    wasmLibcUnixSolarishUcredGetrgid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toUInt()

public actual fun ucredGetsgid(ucred: ConstPtr): GidT =
    wasmLibcUnixSolarishUcredGetsgid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toUInt()

public actual fun ucredGetgroups(ucred: ConstPtr, groups: MutPtr): CInt =
    wasmLibcUnixSolarishUcredGetgroups(unixSolarishNapiAddon, ucred.rawAddress.toString(), groups.rawAddress.toString()).toCInt()

public actual fun ucredGetpid(ucred: ConstPtr): PidT =
    wasmLibcUnixSolarishUcredGetpid(unixSolarishNapiAddon, ucred.rawAddress.toString())

public actual fun ucredGetprojid(ucred: ConstPtr): ProjidT =
    wasmLibcUnixSolarishUcredGetprojid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toCInt()

public actual fun ucredGetzoneid(ucred: ConstPtr): ZoneidT =
    wasmLibcUnixSolarishUcredGetzoneid(unixSolarishNapiAddon, ucred.rawAddress.toString()).toCInt()

public actual fun ucredGetpflags(ucred: ConstPtr, flags: CUint): CUint =
    wasmLibcUnixSolarishUcredGetpflags(unixSolarishNapiAddon, ucred.rawAddress.toString(), flags.toInt()).toCUint()

public actual fun ucredSize(): SizeT =
    wasmLibcUnixSolarishUcredSize(unixSolarishNapiAddon).toULong().toUsize()

public actual fun psetCreate(newpset: MutPtr): CInt =
    wasmLibcUnixSolarishPsetCreate(unixSolarishNapiAddon, newpset.rawAddress.toString()).toCInt()

public actual fun psetDestroy(pset: PsetidT): CInt =
    wasmLibcUnixSolarishPsetDestroy(unixSolarishNapiAddon, pset.toInt()).toCInt()

public actual fun psetAssign(pset: PsetidT, cpu: ProcessoridT, opset: MutPtr): CInt =
    wasmLibcUnixSolarishPsetAssign(unixSolarishNapiAddon, pset.toInt(), cpu.toInt(), opset.rawAddress.toString()).toCInt()

public actual fun psetInfo(pset: PsetidT, tpe: MutPtr, numcpus: MutPtr, cpulist: MutPtr): CInt =
    wasmLibcUnixSolarishPsetInfo(unixSolarishNapiAddon, pset.toInt(), tpe.rawAddress.toString(), numcpus.rawAddress.toString(), cpulist.rawAddress.toString()).toCInt()

public actual fun psetBind(pset: PsetidT, idtype: IdtypeT, id: IdT, opset: MutPtr): CInt =
    wasmLibcUnixSolarishPsetBind(unixSolarishNapiAddon, pset.toInt(), idtype.toInt(), id.toInt(), opset.rawAddress.toString()).toCInt()

public actual fun psetList(pset: MutPtr, numpsets: MutPtr): CInt =
    wasmLibcUnixSolarishPsetList(unixSolarishNapiAddon, pset.rawAddress.toString(), numpsets.rawAddress.toString()).toCInt()

public actual fun psetSetattr(pset: PsetidT, attr: CUint): CInt =
    wasmLibcUnixSolarishPsetSetattr(unixSolarishNapiAddon, pset.toInt(), attr.toInt()).toCInt()

public actual fun psetGetattr(pset: PsetidT, attr: MutPtr): CInt =
    wasmLibcUnixSolarishPsetGetattr(unixSolarishNapiAddon, pset.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun processorBind(idtype: IdtypeT, id: IdT, newBinding: ProcessoridT, oldBinding: MutPtr): CInt =
    wasmLibcUnixSolarishProcessorBind(unixSolarishNapiAddon, idtype.toInt(), id.toInt(), newBinding.toInt(), oldBinding.rawAddress.toString()).toCInt()

public actual fun pOnline(processorid: ProcessoridT, flag: CInt): CInt =
    wasmLibcUnixSolarishPOnline(unixSolarishNapiAddon, processorid.toInt(), flag.toInt()).toCInt()

public actual fun processorInfo(processorid: ProcessoridT, infop: MutPtr): CInt =
    wasmLibcUnixSolarishProcessorInfo(unixSolarishNapiAddon, processorid.toInt(), infop.rawAddress.toString()).toCInt()

public actual fun getexecname(): ConstPtr =
    ConstPtr(wasmLibcUnixSolarishGetexecname(unixSolarishNapiAddon).toLong())

public actual fun gethostid(): CLong =
    wasmLibcUnixSolarishGethostid(unixSolarishNapiAddon).toLong().toCLong()

public actual fun getpflags(flags: CUint): CUint =
    wasmLibcUnixSolarishGetpflags(unixSolarishNapiAddon, flags.toInt()).toCUint()

public actual fun setpflags(flags: CUint, value: CUint): CInt =
    wasmLibcUnixSolarishSetpflags(unixSolarishNapiAddon, flags.toInt(), value.toInt()).toCInt()

public actual fun sysinfo(command: CInt, buf: MutPtr, count: CLong): CInt =
    wasmLibcUnixSolarishSysinfo(unixSolarishNapiAddon, command.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toCInt()

public actual fun faccessat(fd: CInt, path: ConstPtr, amode: CInt, flag: CInt): CInt =
    wasmLibcUnixSolarishFaccessat(unixSolarishNapiAddon, fd.toInt(), path.rawAddress.toString(), amode.toInt(), flag.toInt()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixSolarishDlIteratePhdr(unixSolarishNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun getpagesize(): CInt =
    wasmLibcUnixSolarishGetpagesize(unixSolarishNapiAddon).toCInt()

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixSolarishGetpagesizes(unixSolarishNapiAddon, pagesize.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun mmapobj(fd: CInt, flags: CUint, storage: MutPtr, elements: MutPtr, arg: MutPtr): CInt =
    wasmLibcUnixSolarishMmapobj(unixSolarishNapiAddon, fd.toInt(), flags.toInt(), storage.rawAddress.toString(), elements.rawAddress.toString(), arg.rawAddress.toString()).toCInt()

public actual fun meminfo(inaddr: ConstPtr, addrCount: CInt, infoReq: ConstPtr, infoCount: CInt, outdata: MutPtr, validity: MutPtr): CInt =
    wasmLibcUnixSolarishMeminfo(unixSolarishNapiAddon, inaddr.rawAddress.toString(), addrCount.toInt(), infoReq.rawAddress.toString(), infoCount.toInt(), outdata.rawAddress.toString(), validity.rawAddress.toString()).toCInt()

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishStrsep(unixSolarishNapiAddon, string.rawAddress.toString(), delim.rawAddress.toString()).toLong())

public actual fun getisax(array: MutPtr, n: CUint): CUint =
    wasmLibcUnixSolarishGetisax(unixSolarishNapiAddon, array.rawAddress.toString(), n.toInt()).toCUint()

public actual fun backtrace(buffer: MutPtr, size: CInt): CInt =
    wasmLibcUnixSolarishBacktrace(unixSolarishNapiAddon, buffer.rawAddress.toString(), size.toInt()).toCInt()

public actual fun backtraceSymbols(buffer: ConstPtr, size: CInt): MutPtr =
    MutPtr(wasmLibcUnixSolarishBacktraceSymbols(unixSolarishNapiAddon, buffer.rawAddress.toString(), size.toInt()).toLong())

public actual fun backtraceSymbolsFd(buffer: ConstPtr, size: CInt, fd: CInt) {
    wasmLibcUnixSolarishBacktraceSymbolsFd(unixSolarishNapiAddon, buffer.rawAddress.toString(), size.toInt(), fd.toInt())
}

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasmLibcUnixSolarishGetoptLong(unixSolarishNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()).toCInt()

public actual fun sync() {
    wasmLibcUnixSolarishSync(unixSolarishNapiAddon)
}

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixSolarishAioCancel(unixSolarishNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixSolarishAioError(unixSolarishNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixSolarishAioFsync(unixSolarishNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixSolarishAioRead(unixSolarishNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixSolarishAioReturn(unixSolarishNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixSolarishAioSuspend(unixSolarishNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioWaitn(aiocbList: MutPtr, nent: CUint, nwait: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixSolarishAioWaitn(unixSolarishNapiAddon, aiocbList.rawAddress.toString(), nent.toInt(), nwait.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixSolarishAioWrite(unixSolarishNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixSolarishLioListio(unixSolarishNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun externMajor(version: CInt, devnum: DevT): MajorT =
    wasmLibcUnixSolarishExternMajor(unixSolarishNapiAddon, version.toInt(), devnum.toLong().toString()).toCUint()

public actual fun externMinor(version: CInt, devnum: DevT): MinorT =
    wasmLibcUnixSolarishExternMinor(unixSolarishNapiAddon, version.toInt(), devnum.toLong().toString()).toCUint()

public actual fun externMakedev(version: CInt, majdev: MajorT, mindev: MinorT): DevT =
    wasmLibcUnixSolarishExternMakedev(unixSolarishNapiAddon, version.toInt(), majdev.toInt(), mindev.toInt()).toULong().toCUlong()

public actual fun arc4random(): UInt =
    wasmLibcUnixSolarishArc4random(unixSolarishNapiAddon).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    wasmLibcUnixSolarishArc4randomBuf(unixSolarishNapiAddon, buf.rawAddress.toString(), nbytes.toLong().toString())
}

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    wasmLibcUnixSolarishArc4randomUniform(unixSolarishNapiAddon, upperBound.toInt()).toUInt()

public actual fun secureGetenv(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixSolarishSecureGetenv(unixSolarishNapiAddon, name.rawAddress.toString()).toLong())

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    wasmLibcUnixSolarishStrftime(unixSolarishNapiAddon, s.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()).toULong().toUsize()

public actual fun strftimeL(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, loc: LocaleT): SizeT =
    wasmLibcUnixSolarishStrftimeL(unixSolarishNapiAddon, s.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString(), loc.rawAddress.toString()).toULong().toUsize()

public actual fun sendfile(outFd: CInt, inFd: CInt, off: MutPtr, len: SizeT): SsizeT =
    wasmLibcUnixSolarishSendfile(unixSolarishNapiAddon, outFd.toInt(), inFd.toInt(), off.rawAddress.toString(), len.toLong().toString()).toLong().toIsize()

public actual fun sendfilev(fildes: CInt, vec: ConstPtr, sfvcnt: CInt, xferred: MutPtr): SsizeT =
    wasmLibcUnixSolarishSendfilev(unixSolarishNapiAddon, fildes.toInt(), vec.rawAddress.toString(), sfvcnt.toInt(), xferred.rawAddress.toString()).toLong().toIsize()

public actual fun lgrpInit(view: LgrpViewT): LgrpCookieT =
    wasmLibcUnixSolarishLgrpInit(unixSolarishNapiAddon, view.toInt()).toULong().toUsize()

public actual fun lgrpFini(cookie: LgrpCookieT): CInt =
    wasmLibcUnixSolarishLgrpFini(unixSolarishNapiAddon, cookie.toLong().toString()).toCInt()

public actual fun lgrpAffinityGet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT): LgrpAffinityT =
    wasmLibcUnixSolarishLgrpAffinityGet(unixSolarishNapiAddon, idtype.toInt(), id.toInt(), lgrp.toInt()).toCInt()

public actual fun lgrpAffinitySet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT, aff: LgrpAffinityT): CInt =
    wasmLibcUnixSolarishLgrpAffinitySet(unixSolarishNapiAddon, idtype.toInt(), id.toInt(), lgrp.toInt(), aff.toInt()).toCInt()

public actual fun lgrpCpus(cookie: LgrpCookieT, lgrp: LgrpIdT, cpuids: MutPtr, count: CUint, content: LgrpContentT): CInt =
    wasmLibcUnixSolarishLgrpCpus(unixSolarishNapiAddon, cookie.toLong().toString(), lgrp.toInt(), cpuids.rawAddress.toString(), count.toInt(), content.toInt()).toCInt()

public actual fun lgrpMemSize(cookie: LgrpCookieT, lgrp: LgrpIdT, tpe: LgrpMemSizeFlagT, content: LgrpContentT): LgrpMemSizeT =
    wasmLibcUnixSolarishLgrpMemSize(unixSolarishNapiAddon, cookie.toLong().toString(), lgrp.toInt(), tpe.toInt(), content.toInt()).toLong().toCLonglong()

public actual fun lgrpNlgrps(cookie: LgrpCookieT): CInt =
    wasmLibcUnixSolarishLgrpNlgrps(unixSolarishNapiAddon, cookie.toLong().toString()).toCInt()

public actual fun lgrpView(cookie: LgrpCookieT): LgrpViewT =
    wasmLibcUnixSolarishLgrpView(unixSolarishNapiAddon, cookie.toLong().toString()).toCUint()

public actual fun lgrpHome(idtype: IdtypeT, id: IdT): LgrpIdT =
    wasmLibcUnixSolarishLgrpHome(unixSolarishNapiAddon, idtype.toInt(), id.toInt()).toCInt()

public actual fun lgrpVersion(version: CInt): CInt =
    wasmLibcUnixSolarishLgrpVersion(unixSolarishNapiAddon, version.toInt()).toCInt()

public actual fun lgrpResources(cookie: LgrpCookieT, lgrp: LgrpIdT, lgrps: MutPtr, count: CUint, tpe: LgrpRsrcT): CInt =
    wasmLibcUnixSolarishLgrpResources(unixSolarishNapiAddon, cookie.toLong().toString(), lgrp.toInt(), lgrps.rawAddress.toString(), count.toInt(), tpe.toInt()).toCInt()

public actual fun lgrpRoot(cookie: LgrpCookieT): LgrpIdT =
    wasmLibcUnixSolarishLgrpRoot(unixSolarishNapiAddon, cookie.toLong().toString()).toCInt()
