@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.ModeT
import io.github.kotlinmania.libc.unix.bsd.apple.NlItem
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdNapiAddon(): JsAny?

private val unixBsdNapiAddon: JsAny? = loadUnixBsdNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixBsdGetrlimit(p0, p1)")
private external fun wasmLibcUnixBsdGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdSetrlimit(p0, p1)")
private external fun wasmLibcUnixBsdSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixBsdStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAbs(p0)")
private external fun wasmLibcUnixBsdAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdLabs(p0)")
private external fun wasmLibcUnixBsdLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixBsdRand()")
private external fun wasmLibcUnixBsdRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSrand(p0)")
private external fun wasmLibcUnixBsdSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcUnixBsdGetifaddrs(p0)")
private external fun wasmLibcUnixBsdGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreeifaddrs(p0)")
private external fun wasmLibcUnixBsdFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdSetgroups(p0, p1)")
private external fun wasmLibcUnixBsdSetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSetlogin(p0)")
private external fun wasmLibcUnixBsdSetlogin(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdIoctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcUnixBsdKqueue()")
private external fun wasmLibcUnixBsdKqueue(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdUnmount(p0, p1)")
private external fun wasmLibcUnixBsdUnmount(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdSyscall(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdSyscall(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon) => addon.libcUnixBsdGetpwent()")
private external fun wasmLibcUnixBsdGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdSetpwent()")
private external fun wasmLibcUnixBsdSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixBsdEndpwent()")
private external fun wasmLibcUnixBsdEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixBsdEndgrent()")
private external fun wasmLibcUnixBsdEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixBsdGetgrent()")
private external fun wasmLibcUnixBsdGetgrent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdGetprogname()")
private external fun wasmLibcUnixBsdGetprogname(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdSetprogname(p0)")
private external fun wasmLibcUnixBsdSetprogname(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixBsdGetloadavg(p0, p1)")
private external fun wasmLibcUnixBsdGetloadavg(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixBsdIfNameindex()")
private external fun wasmLibcUnixBsdIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdIfFreenameindex(p0)")
private external fun wasmLibcUnixBsdIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdGetpeereid(p0, p1, p2)")
private external fun wasmLibcUnixBsdGetpeereid(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdGlobfree(p0)")
private external fun wasmLibcUnixBsdGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixBsdPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdShmUnlink(p0)")
private external fun wasmLibcUnixBsdShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdSeekdir(p0, p1)")
private external fun wasmLibcUnixBsdSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixBsdTelldir(p0)")
private external fun wasmLibcUnixBsdTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdMadvise(p0, p1, p2)")
private external fun wasmLibcUnixBsdMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdMsync(p0, p1, p2)")
private external fun wasmLibcUnixBsdMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdMkstemps(p0, p1)")
private external fun wasmLibcUnixBsdMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFutimes(p0, p1)")
private external fun wasmLibcUnixBsdFutimes(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdNlLanginfo(p0)")
private external fun wasmLibcUnixBsdNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdBind(p0, p1, p2)")
private external fun wasmLibcUnixBsdBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdWritev(p0, p1, p2)")
private external fun wasmLibcUnixBsdWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdReadv(p0, p1, p2)")
private external fun wasmLibcUnixBsdReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixBsdSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixBsdRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon) => addon.libcUnixBsdSync()")
private external fun wasmLibcUnixBsdSync(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdSigaltstack(p0, p1)")
private external fun wasmLibcUnixBsdSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSigsuspend(p0)")
private external fun wasmLibcUnixBsdSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSemClose(p0)")
private external fun wasmLibcUnixBsdSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixBsdGetdtablesize()")
private external fun wasmLibcUnixBsdGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixBsdPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixBsdSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixBsdSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdGetgrnam(p0)")
private external fun wasmLibcUnixBsdGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdPthreadCancel(p0)")
private external fun wasmLibcUnixBsdPthreadCancel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdPthreadKill(p0, p1)")
private external fun wasmLibcUnixBsdPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixBsdSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixBsdSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdSemUnlink(p0)")
private external fun wasmLibcUnixBsdSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdSigwait(p0, p1)")
private external fun wasmLibcUnixBsdSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixBsdPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdGetgrgid(p0)")
private external fun wasmLibcUnixBsdGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdPopen(p0, p1)")
private external fun wasmLibcUnixBsdPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdAcct(p0)")
private external fun wasmLibcUnixBsdAcct(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdWait4(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdGetitimer(p0, p1)")
private external fun wasmLibcUnixBsdGetitimer(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixBsdSetitimer(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdRegcomp(p0, p1, p2)")
private external fun wasmLibcUnixBsdRegcomp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdRegfree(p0)")
private external fun wasmLibcUnixBsdRegfree(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixBsdArc4random()")
private external fun wasmLibcUnixBsdArc4random(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixBsdArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixBsdArc4randomUniform(p0)")
private external fun wasmLibcUnixBsdArc4randomUniform(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcUnixBsdDrand48()")
private external fun wasmLibcUnixBsdDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcUnixBsdErand48(p0)")
private external fun wasmLibcUnixBsdErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon) => addon.libcUnixBsdLrand48()")
private external fun wasmLibcUnixBsdLrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdNrand48(p0)")
private external fun wasmLibcUnixBsdNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixBsdMrand48()")
private external fun wasmLibcUnixBsdMrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixBsdJrand48(p0)")
private external fun wasmLibcUnixBsdJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdSrand48(p0)")
private external fun wasmLibcUnixBsdSrand48(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixBsdSeed48(p0)")
private external fun wasmLibcUnixBsdSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdLcong48(p0)")
private external fun wasmLibcUnixBsdLcong48(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdGetoptLong(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdGetoptLong(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixBsdStrftimeL(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixBsdStrftimeL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdDevname(p0, p1)")
private external fun wasmLibcUnixBsdDevname(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon) => addon.libcUnixBsdIssetugid()")
private external fun wasmLibcUnixBsdIssetugid(addon: JsAny?): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixBsdGetrlimit(unixBsdNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixBsdSetrlimit(unixBsdNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixBsdStrerrorR(unixBsdNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixBsdAbs(unixBsdNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixBsdLabs(unixBsdNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixBsdRand(unixBsdNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixBsdSrand(unixBsdNapiAddon, seed.toInt())
}

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcUnixBsdGetifaddrs(unixBsdNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcUnixBsdFreeifaddrs(unixBsdNapiAddon, ifa.rawAddress.toString())
}

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasmLibcUnixBsdSetgroups(unixBsdNapiAddon, ngroups.toInt(), ptr.rawAddress.toString()).toCInt()

public actual fun setlogin(name: ConstPtr): CInt =
    wasmLibcUnixBsdSetlogin(unixBsdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdIoctl(unixBsdNapiAddon, fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun kqueue(): CInt =
    wasmLibcUnixBsdKqueue(unixBsdNapiAddon).toCInt()

public actual fun unmount(target: ConstPtr, arg: CInt): CInt =
    wasmLibcUnixBsdUnmount(unixBsdNapiAddon, target.rawAddress.toString(), arg.toInt()).toCInt()

public actual fun syscall(num: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixBsdSyscall(unixBsdNapiAddon, num.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixBsdGetpwent(unixBsdNapiAddon).toLong())

public actual fun setpwent() {
    wasmLibcUnixBsdSetpwent(unixBsdNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixBsdEndpwent(unixBsdNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixBsdEndgrent(unixBsdNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixBsdGetgrent(unixBsdNapiAddon).toLong())

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasmLibcUnixBsdGetprogname(unixBsdNapiAddon).toLong())

public actual fun setprogname(name: ConstPtr) {
    wasmLibcUnixBsdSetprogname(unixBsdNapiAddon, name.rawAddress.toString())
}

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixBsdGetloadavg(unixBsdNapiAddon, loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixBsdIfNameindex(unixBsdNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixBsdIfFreenameindex(unixBsdNapiAddon, ptr.rawAddress.toString())
}

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasmLibcUnixBsdGetpeereid(unixBsdNapiAddon, socket.toInt(), euid.rawAddress.toString(), egid.rawAddress.toString()).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixBsdGlob(unixBsdNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixBsdGlobfree(unixBsdNapiAddon, pglob.rawAddress.toString())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixBsdPosixMadvise(unixBsdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixBsdShmUnlink(unixBsdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixBsdSeekdir(unixBsdNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixBsdTelldir(unixBsdNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixBsdMadvise(unixBsdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixBsdMsync(unixBsdNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixBsdRecvfrom(unixBsdNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixBsdMkstemps(unixBsdNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixBsdFutimes(unixBsdNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixBsdNlLanginfo(unixBsdNapiAddon, item.toInt()).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixBsdBind(unixBsdNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixBsdWritev(unixBsdNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixBsdReadv(unixBsdNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixBsdSendmsg(unixBsdNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixBsdRecvmsg(unixBsdNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun sync() {
    wasmLibcUnixBsdSync(unixBsdNapiAddon)
}

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdGetgrgidR(unixBsdNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixBsdSigaltstack(unixBsdNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixBsdSigsuspend(unixBsdNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixBsdSemClose(unixBsdNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixBsdGetdtablesize(unixBsdNapiAddon).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdGetgrnamR(unixBsdNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixBsdPthreadSigmask(unixBsdNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixBsdSemOpen(unixBsdNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdGetgrnam(unixBsdNapiAddon, name.rawAddress.toString()).toLong())

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcUnixBsdPthreadCancel(unixBsdNapiAddon, thread.toLong().toString()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixBsdPthreadKill(unixBsdNapiAddon, thread.toLong().toString(), sig.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixBsdSchedGetPriorityMin(unixBsdNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixBsdSchedGetPriorityMax(unixBsdNapiAddon, policy.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixBsdSemUnlink(unixBsdNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdGetpwnamR(unixBsdNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixBsdGetpwuidR(unixBsdNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixBsdSigwait(unixBsdNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixBsdPthreadAtfork(unixBsdNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixBsdGetgrgid(unixBsdNapiAddon, gid.toInt()).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdPopen(unixBsdNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixBsdFaccessat(unixBsdNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixBsdPthreadCreate(unixBsdNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    wasmLibcUnixBsdAcct(unixBsdNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasmLibcUnixBsdWait4(unixBsdNapiAddon, pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString())

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixBsdGetitimer(unixBsdNapiAddon, which.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixBsdSetitimer(unixBsdNapiAddon, which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasmLibcUnixBsdRegcomp(unixBsdNapiAddon, preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixBsdRegexec(unixBsdNapiAddon, preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixBsdRegerror(unixBsdNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixBsdRegfree(unixBsdNapiAddon, preg.rawAddress.toString())
}

public actual fun arc4random(): UInt =
    wasmLibcUnixBsdArc4random(unixBsdNapiAddon).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    wasmLibcUnixBsdArc4randomBuf(unixBsdNapiAddon, buf.rawAddress.toString(), size.toLong().toString())
}

public actual fun arc4randomUniform(l: UInt): UInt =
    wasmLibcUnixBsdArc4randomUniform(unixBsdNapiAddon, l.toInt()).toUInt()

public actual fun drand48(): CDouble =
    wasmLibcUnixBsdDrand48(unixBsdNapiAddon).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    wasmLibcUnixBsdErand48(unixBsdNapiAddon, xseed.rawAddress.toString()).toCDouble()

public actual fun lrand48(): CLong =
    wasmLibcUnixBsdLrand48(unixBsdNapiAddon).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    wasmLibcUnixBsdNrand48(unixBsdNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun mrand48(): CLong =
    wasmLibcUnixBsdMrand48(unixBsdNapiAddon).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    wasmLibcUnixBsdJrand48(unixBsdNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    wasmLibcUnixBsdSrand48(unixBsdNapiAddon, seed.toLong().toString())
}

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdSeed48(unixBsdNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun lcong48(p: MutPtr) {
    wasmLibcUnixBsdLcong48(unixBsdNapiAddon, p.rawAddress.toString())
}

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasmLibcUnixBsdGetoptLong(unixBsdNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()).toCInt()

public actual fun strftime(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    wasmLibcUnixBsdStrftime(unixBsdNapiAddon, buf.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString()).toULong().toUsize()

public actual fun strftimeL(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, locale: LocaleT): SizeT =
    wasmLibcUnixBsdStrftimeL(unixBsdNapiAddon, buf.rawAddress.toString(), maxsize.toLong().toString(), format.rawAddress.toString(), timeptr.rawAddress.toString(), locale.rawAddress.toString()).toULong().toUsize()

public actual fun devname(dev: DevT, modeT: ModeT): MutPtr =
    MutPtr(wasmLibcUnixBsdDevname(unixBsdNapiAddon, dev, modeT.toInt()).toLong())

public actual fun issetugid(): CInt =
    wasmLibcUnixBsdIssetugid(unixBsdNapiAddon).toCInt()
