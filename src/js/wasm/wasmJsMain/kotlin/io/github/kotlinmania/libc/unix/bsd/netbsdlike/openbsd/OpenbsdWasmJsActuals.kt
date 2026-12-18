@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdNetbsdlikeOpenbsdNapiAddon(): JsAny?

private val unixBsdNetbsdlikeOpenbsdNapiAddon: JsAny? = loadUnixBsdNetbsdlikeOpenbsdNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdGettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdSettimeofday(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdPledge(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPledge(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdUnveil(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdUnveil(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeOpenbsdStrtonum(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdStrtonum(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdDup3(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdChflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdChflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdFchflags(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdFchflags(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeOpenbsdChflagsat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdChflagsat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdDirfd(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdNetbsdlikeOpenbsdGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String, p6: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdGetresgid(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGetresgid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdGetresuid(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGetresuid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeOpenbsdKevent(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdKevent(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdMprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeOpenbsdGetthrid()")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGetthrid(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadMainNp()")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadMainNp(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeOpenbsdOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeOpenbsdForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeOpenbsdSysctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSysctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdSetresgid(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdSetresuid(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeOpenbsdPtrace(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdPtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdUtrace(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdUtrace(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdNetbsdlikeOpenbsdMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdUselocale(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdFreelocale(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdDuplocale(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdExplicitBzero(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdNetbsdlikeOpenbsdSetproctitle(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSetproctitle(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdFreezero(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdFreezero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdMallocConceal(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdMallocConceal(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdCallocConceal(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdCallocConceal(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeOpenbsdLsearch(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdLsearch(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeOpenbsdLfind(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdLfind(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdHcreate(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdHcreate(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixBsdNetbsdlikeOpenbsdHdestroy()")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdHdestroy(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdHsearch(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdHsearch(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdNetbsdlikeOpenbsdFutex(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdFutex(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdMimmutable(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdMimmutable(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNetbsdlikeOpenbsdReboot(p0)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdReboot(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdStatfs(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdFstatfs(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdGetmntinfo(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGetmntinfo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdGetfsstat(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdGetfsstat(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdBacktrace(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdBacktrace(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(p0, p1)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(p0, p1, p2)")
private external fun wasmLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(addon: JsAny?, p0: String, p1: String, p2: String): String

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGettimeofday(unixBsdNetbsdlikeOpenbsdNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdSettimeofday(unixBsdNetbsdlikeOpenbsdNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun pledge(promises: ConstPtr, execpromises: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPledge(unixBsdNetbsdlikeOpenbsdNapiAddon, promises.rawAddress.toString(), execpromises.rawAddress.toString()).toCInt()

public actual fun unveil(path: ConstPtr, permissions: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdUnveil(unixBsdNetbsdlikeOpenbsdNapiAddon, path.rawAddress.toString(), permissions.rawAddress.toString()).toCInt()

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    wasmLibcUnixBsdNetbsdlikeOpenbsdStrtonum(unixBsdNetbsdlikeOpenbsdNapiAddon, nptr.rawAddress.toString(), minval.toLong().toString(), maxval.toLong().toString(), errstr.rawAddress.toString()).toLong().toCLonglong()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdDup3(unixBsdNetbsdlikeOpenbsdNapiAddon, src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdChflags(unixBsdNetbsdlikeOpenbsdNapiAddon, path.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdFchflags(unixBsdNetbsdlikeOpenbsdNapiAddon, fd.toInt(), flags.toInt()).toCInt()

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUint, atflag: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdChflagsat(unixBsdNetbsdlikeOpenbsdNapiAddon, fd.toInt(), path.rawAddress.toString(), flags.toInt(), atflag.toInt()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdDirfd(unixBsdNetbsdlikeOpenbsdNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGetnameinfo(unixBsdNetbsdlikeOpenbsdNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGetresgid(unixBsdNetbsdlikeOpenbsdNapiAddon, rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGetresuid(unixBsdNetbsdlikeOpenbsdNapiAddon, ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdKevent(unixBsdNetbsdlikeOpenbsdNapiAddon, kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdMprotect(unixBsdNetbsdlikeOpenbsdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun getthrid(): PidT =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGetthrid(unixBsdNetbsdlikeOpenbsdNapiAddon)

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(unixBsdNetbsdlikeOpenbsdNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(unixBsdNetbsdlikeOpenbsdNapiAddon, attr.rawAddress.toString(), guardsize.toLong().toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(unixBsdNetbsdlikeOpenbsdNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadMainNp(): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadMainNp(unixBsdNetbsdlikeOpenbsdNapiAddon).toCInt()

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(unixBsdNetbsdlikeOpenbsdNapiAddon, tid.toLong().toString(), name.rawAddress.toString(), len.toLong().toString())
}

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(unixBsdNetbsdlikeOpenbsdNapiAddon, tid.toLong().toString(), name.rawAddress.toString())
}

public actual fun pthreadStacksegNp(thread: PthreadT, sinfo: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(unixBsdNetbsdlikeOpenbsdNapiAddon, thread.toLong().toString(), sinfo.rawAddress.toString()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdOpenpty(unixBsdNetbsdlikeOpenbsdNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasmLibcUnixBsdNetbsdlikeOpenbsdForkpty(unixBsdNetbsdlikeOpenbsdNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdSysctl(unixBsdNetbsdlikeOpenbsdNapiAddon, name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdSetresgid(unixBsdNetbsdlikeOpenbsdNapiAddon, rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdSetresuid(unixBsdNetbsdlikeOpenbsdNapiAddon, ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: CaddrT, data: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdPtrace(unixBsdNetbsdlikeOpenbsdNapiAddon, request.toInt(), pid, addr.rawAddress.toString(), data.toInt()).toCInt()

public actual fun utrace(label: ConstPtr, addr: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdUtrace(unixBsdNetbsdlikeOpenbsdNapiAddon, label.rawAddress.toString(), addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdMemmem(unixBsdNetbsdlikeOpenbsdNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr(unixBsdNetbsdlikeOpenbsdNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdUselocale(unixBsdNetbsdlikeOpenbsdNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdFreelocale(unixBsdNetbsdlikeOpenbsdNapiAddon, loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdNewlocale(unixBsdNetbsdlikeOpenbsdNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdDuplocale(unixBsdNetbsdlikeOpenbsdNapiAddon, base.rawAddress.toString()).toLong())

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdExplicitBzero(unixBsdNetbsdlikeOpenbsdNapiAddon, s.rawAddress.toString(), len.toLong().toString())
}

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdSetproctitle(unixBsdNetbsdlikeOpenbsdNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdFreezero(unixBsdNetbsdlikeOpenbsdNapiAddon, ptr.rawAddress.toString(), size.toLong().toString())
}

public actual fun mallocConceal(size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdMallocConceal(unixBsdNetbsdlikeOpenbsdNapiAddon, size.toLong().toString()).toLong())

public actual fun callocConceal(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdCallocConceal(unixBsdNetbsdlikeOpenbsdNapiAddon, nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun srand48Deterministic(seed: CLong) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(unixBsdNetbsdlikeOpenbsdNapiAddon, seed.toLong().toString())
}

public actual fun seed48Deterministic(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(unixBsdNetbsdlikeOpenbsdNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun lcong48Deterministic(p: MutPtr) {
    wasmLibcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(unixBsdNetbsdlikeOpenbsdNapiAddon, p.rawAddress.toString())
}

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdLsearch(unixBsdNetbsdlikeOpenbsdNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdLfind(unixBsdNetbsdlikeOpenbsdNapiAddon, key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()).toLong())

public actual fun hcreate(nelt: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdHcreate(unixBsdNetbsdlikeOpenbsdNapiAddon, nelt.toLong().toString()).toCInt()

public actual fun hdestroy() {
    wasmLibcUnixBsdNetbsdlikeOpenbsdHdestroy(unixBsdNetbsdlikeOpenbsdNapiAddon)
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdHsearch(unixBsdNetbsdlikeOpenbsdNapiAddon, entryAddr.toString(), action.toInt()).toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun futex(uaddr: MutPtr, op: CInt, value: CInt, timeout: ConstPtr, uaddr2: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdFutex(unixBsdNetbsdlikeOpenbsdNapiAddon, uaddr.rawAddress.toString(), op.toInt(), value.toInt(), timeout.rawAddress.toString(), uaddr2.rawAddress.toString()).toCInt()

public actual fun mimmutable(addr: MutPtr, len: SizeT): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdMimmutable(unixBsdNetbsdlikeOpenbsdNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun reboot(mode: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdReboot(unixBsdNetbsdlikeOpenbsdNapiAddon, mode.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdStatfs(unixBsdNetbsdlikeOpenbsdNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdFstatfs(unixBsdNetbsdlikeOpenbsdNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGetmntinfo(unixBsdNetbsdlikeOpenbsdNapiAddon, mntbufp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdGetfsstat(unixBsdNetbsdlikeOpenbsdNapiAddon, buf.rawAddress.toString(), bufsize.toLong().toString(), flags.toInt()).toCInt()

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(unixBsdNetbsdlikeOpenbsdNapiAddon, aux.toInt(), buf.rawAddress.toString(), buflen.toInt()).toCInt()

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    wasmLibcUnixBsdNetbsdlikeOpenbsdBacktrace(unixBsdNetbsdlikeOpenbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString()).toULong().toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(unixBsdNetbsdlikeOpenbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString()).toLong())

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    wasmLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(unixBsdNetbsdlikeOpenbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt()).toCInt()

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(unixBsdNetbsdlikeOpenbsdNapiAddon, addrlist.rawAddress.toString(), len.toLong().toString(), fmt.rawAddress.toString()).toLong())
