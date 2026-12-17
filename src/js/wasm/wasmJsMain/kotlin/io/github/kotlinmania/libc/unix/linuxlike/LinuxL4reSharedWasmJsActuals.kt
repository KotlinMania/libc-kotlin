@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike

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
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NlItem
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.Isize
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
private external fun loadUnixLinuxlikeLinuxL4reSharedNapiAddon(): JsAny?

private val unixLinuxlikeLinuxL4reSharedNapiAddon: JsAny? = loadUnixLinuxlikeLinuxL4reSharedNapiAddon()

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedIopl(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedIopl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedIoperm(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedIoperm(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedAioRead(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedAioWrite(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedAioFsync(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedAioError(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedAioReturn(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedAioCancel(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeLinuxL4reSharedGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedGetloadavg(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetloadavg(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedFutimes(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedFutimes(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedAbs(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedLabs(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedRand()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSrand(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSrand(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedDrand48()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedErand48(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedLrand48()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedLrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedNrand48(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedJrand48(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSrand48(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSrand48(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedSetpwent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedEndpwent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedGetpwent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedSetgrent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedEndgrent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedEndgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedGetgrent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedSetspent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSetspent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedEndspent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedEndspent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedGetspent()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetspent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedGetspnam(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetspnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedShmget(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedShmget(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedShmat(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedShmdt(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedShmctl(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedMprotect(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedErrnoLocation()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcUnixLinuxlikeLinuxL4reSharedMremap(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedMremap(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: Int, p5: String, p6: String, p7: String, p8: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedGlob(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGlob(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedGlobfree(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGlobfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSeekdir(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedTelldir(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedMadvise(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedMsync(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxL4reSharedRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedNlLanginfo(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedNlLanginfo(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSemTimedwait(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSemGetvalue(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxL4reSharedMount(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedMount(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxL4reSharedPrctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedPrctl(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedPpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedPpoll(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSethostname(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSysinfo(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSysinfo(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSigsuspend(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxL4reSharedGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSemClose(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxL4reSharedGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedInitgroups(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeLinuxL4reSharedSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedGetgrnam(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedSemUnlink(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedDaemon(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSigwait(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedGetgrgid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedPopen(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedSetmntent(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSetmntent(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedGetmntent(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetmntent(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedAddmntent(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedAddmntent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedEndmntent(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedEndmntent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedHasmntopt(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedHasmntopt(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedRegcomp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedRegcomp(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxL4reSharedRegexec(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedRegexec(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedRegerror(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedRegerror(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedRegfree(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedRegfree(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedIconvOpen(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedIconvOpen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxL4reSharedIconv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedIconv(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedIconvClose(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedIconvClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedGettid()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGettid(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedTimerCreate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedTimerDelete(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedTimerDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedTimerGettime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedTimerGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedTimerSettime(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxL4reSharedMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxL4reSharedSchedGetcpu()")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetcpu(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxL4reSharedGetoptLong(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedGetoptLong(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxL4reSharedCopyFileRange(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedCopyFileRange(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedFreopen64(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedFreopen64(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxL4reSharedFseeko64(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedFseeko64(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxL4reSharedFsetpos64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedFsetpos64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxL4reSharedFtello64(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxL4reSharedFtello64(addon: JsAny?, p0: String): String

public actual fun iopl(level: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedIopl(unixLinuxlikeLinuxL4reSharedNapiAddon, level.toInt()).toCInt()

public actual fun ioperm(from: CUlong, num: CUlong, turnOn: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedIoperm(unixLinuxlikeLinuxL4reSharedNapiAddon, from.toLong().toString(), num.toLong().toString(), turnOn.toInt()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioRead(unixLinuxlikeLinuxL4reSharedNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioWrite(unixLinuxlikeLinuxL4reSharedNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioFsync(unixLinuxlikeLinuxL4reSharedNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioError(unixLinuxlikeLinuxL4reSharedNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioReturn(unixLinuxlikeLinuxL4reSharedNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioSuspend(unixLinuxlikeLinuxL4reSharedNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAioCancel(unixLinuxlikeLinuxL4reSharedNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedLioListio(unixLinuxlikeLinuxL4reSharedNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedPwritev(unixLinuxlikeLinuxL4reSharedNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedPreadv(unixLinuxlikeLinuxL4reSharedNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGetnameinfo(unixLinuxlikeLinuxL4reSharedNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGetloadavg(unixLinuxlikeLinuxL4reSharedNapiAddon, loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize =
    wasmLibcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(unixLinuxlikeLinuxL4reSharedNapiAddon, pid, localIov.rawAddress.toString(), liovcnt.toLong().toString(), remoteIov.rawAddress.toString(), riovcnt.toLong().toString(), flags.toLong().toString()).toLong().toIsize()

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize =
    wasmLibcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(unixLinuxlikeLinuxL4reSharedNapiAddon, pid, localIov.rawAddress.toString(), liovcnt.toLong().toString(), remoteIov.rawAddress.toString(), riovcnt.toLong().toString(), flags.toLong().toString()).toLong().toIsize()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedFutimes(unixLinuxlikeLinuxL4reSharedNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedStrerrorR(unixLinuxlikeLinuxL4reSharedNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAbs(unixLinuxlikeLinuxL4reSharedNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixLinuxlikeLinuxL4reSharedLabs(unixLinuxlikeLinuxL4reSharedNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedRand(unixLinuxlikeLinuxL4reSharedNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixLinuxlikeLinuxL4reSharedSrand(unixLinuxlikeLinuxL4reSharedNapiAddon, seed.toInt())
}

public actual fun drand48(): CDouble =
    wasmLibcUnixLinuxlikeLinuxL4reSharedDrand48(unixLinuxlikeLinuxL4reSharedNapiAddon).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    wasmLibcUnixLinuxlikeLinuxL4reSharedErand48(unixLinuxlikeLinuxL4reSharedNapiAddon, xseed.rawAddress.toString()).toCDouble()

public actual fun lrand48(): CLong =
    wasmLibcUnixLinuxlikeLinuxL4reSharedLrand48(unixLinuxlikeLinuxL4reSharedNapiAddon).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    wasmLibcUnixLinuxlikeLinuxL4reSharedNrand48(unixLinuxlikeLinuxL4reSharedNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun jrand48(xseed: MutPtr): CLong =
    wasmLibcUnixLinuxlikeLinuxL4reSharedJrand48(unixLinuxlikeLinuxL4reSharedNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun srand48(seed: CLong) {
    wasmLibcUnixLinuxlikeLinuxL4reSharedSrand48(unixLinuxlikeLinuxL4reSharedNapiAddon, seed.toLong().toString())
}

public actual fun setpwent() {
    wasmLibcUnixLinuxlikeLinuxL4reSharedSetpwent(unixLinuxlikeLinuxL4reSharedNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixLinuxlikeLinuxL4reSharedEndpwent(unixLinuxlikeLinuxL4reSharedNapiAddon)
}

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetpwent(unixLinuxlikeLinuxL4reSharedNapiAddon).toLong())

public actual fun setgrent() {
    wasmLibcUnixLinuxlikeLinuxL4reSharedSetgrent(unixLinuxlikeLinuxL4reSharedNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixLinuxlikeLinuxL4reSharedEndgrent(unixLinuxlikeLinuxL4reSharedNapiAddon)
}

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrent(unixLinuxlikeLinuxL4reSharedNapiAddon).toLong())

public actual fun setspent() {
    wasmLibcUnixLinuxlikeLinuxL4reSharedSetspent(unixLinuxlikeLinuxL4reSharedNapiAddon)
}

public actual fun endspent() {
    wasmLibcUnixLinuxlikeLinuxL4reSharedEndspent(unixLinuxlikeLinuxL4reSharedNapiAddon)
}

public actual fun getspent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetspent(unixLinuxlikeLinuxL4reSharedNapiAddon).toLong())

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetspnam(unixLinuxlikeLinuxL4reSharedNapiAddon, name.rawAddress.toString()).toLong())

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedShmget(unixLinuxlikeLinuxL4reSharedNapiAddon, key.toInt(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedShmat(unixLinuxlikeLinuxL4reSharedNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedShmdt(unixLinuxlikeLinuxL4reSharedNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedShmctl(unixLinuxlikeLinuxL4reSharedNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedMprotect(unixLinuxlikeLinuxL4reSharedNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedErrnoLocation(unixLinuxlikeLinuxL4reSharedNapiAddon).toLong())

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedMremap(unixLinuxlikeLinuxL4reSharedNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), newLen.toLong().toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGlob(unixLinuxlikeLinuxL4reSharedNapiAddon, pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    wasmLibcUnixLinuxlikeLinuxL4reSharedGlobfree(unixLinuxlikeLinuxL4reSharedNapiAddon, pglob.rawAddress.toString())
}

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixLinuxlikeLinuxL4reSharedSeekdir(unixLinuxlikeLinuxL4reSharedNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixLinuxlikeLinuxL4reSharedTelldir(unixLinuxlikeLinuxL4reSharedNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedMadvise(unixLinuxlikeLinuxL4reSharedNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedMsync(unixLinuxlikeLinuxL4reSharedNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedRecvfrom(unixLinuxlikeLinuxL4reSharedNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedNlLanginfo(unixLinuxlikeLinuxL4reSharedNapiAddon, item.toInt()).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(unixLinuxlikeLinuxL4reSharedNapiAddon, item.toInt(), locale.rawAddress.toString()).toLong())

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(unixLinuxlikeLinuxL4reSharedNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(unixLinuxlikeLinuxL4reSharedNapiAddon, policy.toInt()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSettimeofday(unixLinuxlikeLinuxL4reSharedNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSemTimedwait(unixLinuxlikeLinuxL4reSharedNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSemGetvalue(unixLinuxlikeLinuxL4reSharedNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedMount(unixLinuxlikeLinuxL4reSharedNapiAddon, src.rawAddress.toString(), target.rawAddress.toString(), fstype.rawAddress.toString(), flags.toLong().toString(), data.rawAddress.toString()).toCInt()

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedPrctl(unixLinuxlikeLinuxL4reSharedNapiAddon, option.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedPpoll(unixLinuxlikeLinuxL4reSharedNapiAddon, fds.rawAddress.toString(), nfds.toLong().toString(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSethostname(unixLinuxlikeLinuxL4reSharedNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(unixLinuxlikeLinuxL4reSharedNapiAddon, policy.toInt()).toCInt()

public actual fun sysinfo(info: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSysinfo(unixLinuxlikeLinuxL4reSharedNapiAddon, info.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSigsuspend(unixLinuxlikeLinuxL4reSharedNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrgidR(unixLinuxlikeLinuxL4reSharedNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSemClose(unixLinuxlikeLinuxL4reSharedNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrnamR(unixLinuxlikeLinuxL4reSharedNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedInitgroups(unixLinuxlikeLinuxL4reSharedNapiAddon, user.rawAddress.toString(), group.toInt()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedSemOpen(unixLinuxlikeLinuxL4reSharedNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrnam(unixLinuxlikeLinuxL4reSharedNapiAddon, name.rawAddress.toString()).toLong())

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSemUnlink(unixLinuxlikeLinuxL4reSharedNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedDaemon(unixLinuxlikeLinuxL4reSharedNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSigwait(unixLinuxlikeLinuxL4reSharedNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetgrgid(unixLinuxlikeLinuxL4reSharedNapiAddon, gid.toInt()).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedPopen(unixLinuxlikeLinuxL4reSharedNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedFaccessat(unixLinuxlikeLinuxL4reSharedNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr(unixLinuxlikeLinuxL4reSharedNapiAddon, (callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedSetmntent(unixLinuxlikeLinuxL4reSharedNapiAddon, filename.rawAddress.toString(), ty.rawAddress.toString()).toLong())

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedGetmntent(unixLinuxlikeLinuxL4reSharedNapiAddon, stream.rawAddress.toString()).toLong())

public actual fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedAddmntent(unixLinuxlikeLinuxL4reSharedNapiAddon, stream.rawAddress.toString(), mnt.rawAddress.toString()).toCInt()

public actual fun endmntent(streamp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedEndmntent(unixLinuxlikeLinuxL4reSharedNapiAddon, streamp.rawAddress.toString()).toCInt()

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedHasmntopt(unixLinuxlikeLinuxL4reSharedNapiAddon, mnt.rawAddress.toString(), opt.rawAddress.toString()).toLong())

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedRegcomp(unixLinuxlikeLinuxL4reSharedNapiAddon, preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedRegexec(unixLinuxlikeLinuxL4reSharedNapiAddon, preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedRegerror(unixLinuxlikeLinuxL4reSharedNapiAddon, errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    wasmLibcUnixLinuxlikeLinuxL4reSharedRegfree(unixLinuxlikeLinuxL4reSharedNapiAddon, preg.rawAddress.toString())
}

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedIconvOpen(unixLinuxlikeLinuxL4reSharedNapiAddon, tocode.rawAddress.toString(), fromcode.rawAddress.toString()).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedIconv(unixLinuxlikeLinuxL4reSharedNapiAddon, cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedIconvClose(unixLinuxlikeLinuxL4reSharedNapiAddon, cd.rawAddress.toString()).toCInt()

public actual fun gettid(): PidT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGettid(unixLinuxlikeLinuxL4reSharedNapiAddon)

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedTimerCreate(unixLinuxlikeLinuxL4reSharedNapiAddon, clockid.toInt(), sevp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedTimerDelete(unixLinuxlikeLinuxL4reSharedNapiAddon, timerid.rawAddress.toString()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(unixLinuxlikeLinuxL4reSharedNapiAddon, timerid.rawAddress.toString()).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedTimerGettime(unixLinuxlikeLinuxL4reSharedNapiAddon, timerid.rawAddress.toString(), currValue.rawAddress.toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedTimerSettime(unixLinuxlikeLinuxL4reSharedNapiAddon, timerid.rawAddress.toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedMemmem(unixLinuxlikeLinuxL4reSharedNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun schedGetcpu(): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedSchedGetcpu(unixLinuxlikeLinuxL4reSharedNapiAddon).toCInt()

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedGetoptLong(unixLinuxlikeLinuxL4reSharedNapiAddon, argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()).toCInt()

public actual fun copyFileRange(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeLinuxL4reSharedCopyFileRange(unixLinuxlikeLinuxL4reSharedNapiAddon, fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxL4reSharedFreopen64(unixLinuxlikeLinuxL4reSharedNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), file.rawAddress.toString()).toLong())

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedFseeko64(unixLinuxlikeLinuxL4reSharedNapiAddon, stream.rawAddress.toString(), offset.toString(), whence.toInt()).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxL4reSharedFsetpos64(unixLinuxlikeLinuxL4reSharedNapiAddon, stream.rawAddress.toString(), ptr.rawAddress.toString()).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    wasmLibcUnixLinuxlikeLinuxL4reSharedFtello64(unixLinuxlikeLinuxL4reSharedNapiAddon, stream.rawAddress.toString()).toLong()
