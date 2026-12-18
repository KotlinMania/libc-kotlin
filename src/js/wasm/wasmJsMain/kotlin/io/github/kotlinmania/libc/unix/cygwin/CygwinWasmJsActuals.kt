@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.cygwin

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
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
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixCygwinNapiAddon(): JsAny?

private val unixCygwinNapiAddon: JsAny? = loadUnixCygwinNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSigwait(p0, p1)")
private external fun wasmLibcUnixCygwinSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSigwaitinfo(p0, p1)")
private external fun wasmLibcUnixCygwinSigwaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSigsuspend(p0)")
private external fun wasmLibcUnixCygwinSigsuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSigaltstack(p0, p1)")
private external fun wasmLibcUnixCygwinSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadKill(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinAsctimeR(p0, p1)")
private external fun wasmLibcUnixCygwinAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinCtimeR(p0, p1)")
private external fun wasmLibcUnixCygwinCtimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinStrptime(p0, p1, p2)")
private external fun wasmLibcUnixCygwinStrptime(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinClockSettime(p0, p1)")
private external fun wasmLibcUnixCygwinClockSettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinClockGettime(p0, p1)")
private external fun wasmLibcUnixCygwinClockGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinClockGetres(p0, p1)")
private external fun wasmLibcUnixCygwinClockGetres(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinTimerCreate(p0, p1, p2)")
private external fun wasmLibcUnixCygwinTimerCreate(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinTimerDelete(p0)")
private external fun wasmLibcUnixCygwinTimerDelete(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinTimerSettime(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinTimerGettime(p0, p1)")
private external fun wasmLibcUnixCygwinTimerGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinTimerGetoverrun(p0)")
private external fun wasmLibcUnixCygwinTimerGetoverrun(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinClockNanosleep(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixCygwinClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinFutimes(p0, p1)")
private external fun wasmLibcUnixCygwinFutimes(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinLutimes(p0, p1)")
private external fun wasmLibcUnixCygwinLutimes(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSettimeofday(p0, p1)")
private external fun wasmLibcUnixCygwinSettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGetitimer(p0, p1)")
private external fun wasmLibcUnixCygwinGetitimer(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSetitimer(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGettimeofday(p0, p1)")
private external fun wasmLibcUnixCygwinGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinFutimesat(p0, p1, p2)")
private external fun wasmLibcUnixCygwinFutimesat(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGetrlimit(p0, p1)")
private external fun wasmLibcUnixCygwinGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSetrlimit(p0, p1)")
private external fun wasmLibcUnixCygwinSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGetpriority(p0, p1)")
private external fun wasmLibcUnixCygwinGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixCygwinGetpwent()")
private external fun wasmLibcUnixCygwinGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixCygwinSetpwent()")
private external fun wasmLibcUnixCygwinSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixCygwinEndpwent()")
private external fun wasmLibcUnixCygwinEndpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixCygwinIfNameindex()")
private external fun wasmLibcUnixCygwinIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixCygwinIfFreenameindex(p0)")
private external fun wasmLibcUnixCygwinIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinReadv(p0, p1, p2)")
private external fun wasmLibcUnixCygwinReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinWritev(p0, p1, p2)")
private external fun wasmLibcUnixCygwinWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMkfifoat(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMkfifoat(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinFutimens(p0, p1)")
private external fun wasmLibcUnixCygwinFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinDlfork(p0)")
private external fun wasmLibcUnixCygwinDlfork(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinAccept4(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinBind(p0, p1, p2)")
private external fun wasmLibcUnixCygwinBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixCygwinRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixCygwinRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixCygwinRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixCygwinGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixCygwinGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinPpoll(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinPpoll(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixCygwinNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinFreelocale(p0)")
private external fun wasmLibcUnixCygwinFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixCygwinDuplocale(p0)")
private external fun wasmLibcUnixCygwinDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinUselocale(p0)")
private external fun wasmLibcUnixCygwinUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSemInit(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSemDestroy(p0)")
private external fun wasmLibcUnixCygwinSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixCygwinSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixCygwinSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinSemClose(p0)")
private external fun wasmLibcUnixCygwinSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSemUnlink(p0)")
private external fun wasmLibcUnixCygwinSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSemTimedwait(p0, p1)")
private external fun wasmLibcUnixCygwinSemTimedwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSemGetvalue(p0, p1)")
private external fun wasmLibcUnixCygwinSemGetvalue(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixCygwinClearenv()")
private external fun wasmLibcUnixCygwinClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixCygwinGetpt()")
private external fun wasmLibcUnixCygwinGetpt(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinMemalign(p0, p1)")
private external fun wasmLibcUnixCygwinMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGetloadavg(p0, p1)")
private external fun wasmLibcUnixCygwinGetloadavg(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinAbs(p0)")
private external fun wasmLibcUnixCygwinAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcUnixCygwinArc4random()")
private external fun wasmLibcUnixCygwinArc4random(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinArc4randomUniform(p0)")
private external fun wasmLibcUnixCygwinArc4randomUniform(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinArc4randomBuf(p0, p1)")
private external fun wasmLibcUnixCygwinArc4randomBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixCygwinLabs(p0)")
private external fun wasmLibcUnixCygwinLabs(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinMkostemp(p0, p1)")
private external fun wasmLibcUnixCygwinMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinMkstemps(p0, p1)")
private external fun wasmLibcUnixCygwinMkstemps(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixCygwinRand()")
private external fun wasmLibcUnixCygwinRand(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixCygwinReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinReallocf(p0, p1)")
private external fun wasmLibcUnixCygwinReallocf(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinSrand(p0)")
private external fun wasmLibcUnixCygwinSrand(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcUnixCygwinDrand48()")
private external fun wasmLibcUnixCygwinDrand48(addon: JsAny?): Double

@JsFun("(addon, p0) => addon.libcUnixCygwinErand48(p0)")
private external fun wasmLibcUnixCygwinErand48(addon: JsAny?, p0: String): Double

@JsFun("(addon, p0) => addon.libcUnixCygwinJrand48(p0)")
private external fun wasmLibcUnixCygwinJrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinLcong48(p0)")
private external fun wasmLibcUnixCygwinLcong48(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixCygwinLrand48()")
private external fun wasmLibcUnixCygwinLrand48(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixCygwinMrand48()")
private external fun wasmLibcUnixCygwinMrand48(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixCygwinNrand48(p0)")
private external fun wasmLibcUnixCygwinNrand48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinSeed48(p0)")
private external fun wasmLibcUnixCygwinSeed48(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinSrand48(p0)")
private external fun wasmLibcUnixCygwinSrand48(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinQsortR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinQsortR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMprotect(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMsync(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPosixMadvise(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPosixMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMadvise(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixCygwinShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinShmUnlink(p0)")
private external fun wasmLibcUnixCygwinShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinExplicitBzero(p0, p1)")
private external fun wasmLibcUnixCygwinExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixCygwinFfs(p0)")
private external fun wasmLibcUnixCygwinFfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinFfsl(p0)")
private external fun wasmLibcUnixCygwinFfsl(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinFfsll(p0)")
private external fun wasmLibcUnixCygwinFfsll(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinFls(p0)")
private external fun wasmLibcUnixCygwinFls(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinFlsl(p0)")
private external fun wasmLibcUnixCygwinFlsl(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinFlsll(p0)")
private external fun wasmLibcUnixCygwinFlsll(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinStrcasecmpL(p0, p1, p2)")
private external fun wasmLibcUnixCygwinStrcasecmpL(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinStrncasecmpL(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinStrncasecmpL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinTimingsafeBcmp(p0, p1, p2)")
private external fun wasmLibcUnixCygwinTimingsafeBcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinTimingsafeMemcmp(p0, p1, p2)")
private external fun wasmLibcUnixCygwinTimingsafeMemcmp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMemrchr(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixCygwinStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinStrsep(p0, p1)")
private external fun wasmLibcUnixCygwinStrsep(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinBasename(p0)")
private external fun wasmLibcUnixCygwinBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinDaemon(p0, p1)")
private external fun wasmLibcUnixCygwinDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinDup3(p0, p1, p2)")
private external fun wasmLibcUnixCygwinDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinEaccess(p0, p1)")
private external fun wasmLibcUnixCygwinEaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinEuidaccess(p0, p1)")
private external fun wasmLibcUnixCygwinEuidaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixCygwinExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinFaccessat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinFexecve(p0, p1, p2)")
private external fun wasmLibcUnixCygwinFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinFdatasync(p0)")
private external fun wasmLibcUnixCygwinFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGetdomainname(p0, p1)")
private external fun wasmLibcUnixCygwinGetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinGetentropy(p0, p1)")
private external fun wasmLibcUnixCygwinGetentropy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixCygwinGethostid()")
private external fun wasmLibcUnixCygwinGethostid(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixCygwinGetpagesize()")
private external fun wasmLibcUnixCygwinGetpagesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinGetpeereid(p0, p1, p2)")
private external fun wasmLibcUnixCygwinGetpeereid(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPipe2(p0, p1)")
private external fun wasmLibcUnixCygwinPipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSbrk(p0)")
private external fun wasmLibcUnixCygwinSbrk(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSetgroups(p0, p1)")
private external fun wasmLibcUnixCygwinSetgroups(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSethostname(p0, p1)")
private external fun wasmLibcUnixCygwinSethostname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixCygwinVhangup()")
private external fun wasmLibcUnixCygwinVhangup(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixCygwinGetdtablesize()")
private external fun wasmLibcUnixCygwinGetdtablesize(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixCygwinSync()")
private external fun wasmLibcUnixCygwinSync(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixCygwinErrno()")
private external fun wasmLibcUnixCygwinErrno(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSchedSetparam(p0, p1)")
private external fun wasmLibcUnixCygwinSchedSetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSchedGetparam(p0, p1)")
private external fun wasmLibcUnixCygwinSchedGetparam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSchedSetscheduler(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSchedSetscheduler(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSchedGetscheduler(p0)")
private external fun wasmLibcUnixCygwinSchedGetscheduler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSchedGetPriorityMax(p0)")
private external fun wasmLibcUnixCygwinSchedGetPriorityMax(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinSchedGetPriorityMin(p0)")
private external fun wasmLibcUnixCygwinSchedGetPriorityMin(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSchedRrGetInterval(p0, p1)")
private external fun wasmLibcUnixCygwinSchedRrGetInterval(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcUnixCygwinSchedGetcpu()")
private external fun wasmLibcUnixCygwinSchedGetcpu(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinSchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixCygwinSchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadAttrGetguardsize(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadAttrGetguardsize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadAttrGetschedparam(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadAttrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadAttrSetschedparam(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadAttrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadAttrGetstack(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadAttrGetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadCancel(p0)")
private external fun wasmLibcUnixCygwinPthreadCancel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadCondattrGetclock(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadCondattrGetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadCondattrGetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadCondattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadCondattrSetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadCondattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadBarrierattrInit(p0)")
private external fun wasmLibcUnixCygwinPthreadBarrierattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadBarrierattrSetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadBarrierattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadBarrierattrGetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadBarrierattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadBarrierattrDestroy(p0)")
private external fun wasmLibcUnixCygwinPthreadBarrierattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadBarrierInit(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadBarrierInit(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadBarrierDestroy(p0)")
private external fun wasmLibcUnixCygwinPthreadBarrierDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadBarrierWait(p0)")
private external fun wasmLibcUnixCygwinPthreadBarrierWait(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadGetcpuclockid(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadGetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadGetschedparam(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadMutexTimedlock(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadMutexTimedlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadMutexattrGetprotocol(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadMutexattrGetprotocol(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadMutexattrGetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadMutexattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadMutexattrSetprotocol(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadMutexattrSetprotocol(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadMutexattrSetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadMutexattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixCygwinPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadSpinLock(p0)")
private external fun wasmLibcUnixCygwinPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixCygwinPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixCygwinPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadRwlockattrGetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadRwlockattrGetpshared(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadRwlockattrSetpshared(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadRwlockattrSetpshared(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadSetschedparam(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadSetschedparam(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadSetschedprio(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadSetschedprio(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadGetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadGetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadGetattrNp(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadGetattrNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadGetnameNp(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadGetnameNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadSetaffinityNp(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadSetaffinityNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPthreadSetnameNp(p0, p1)")
private external fun wasmLibcUnixCygwinPthreadSetnameNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPthreadSigqueue(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPthreadSigqueue(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixCygwinIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixCygwinIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixCygwinGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinMount(p0, p1, p2)")
private external fun wasmLibcUnixCygwinMount(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinUmount(p0)")
private external fun wasmLibcUnixCygwinUmount(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinCygwinUmount(p0, p1)")
private external fun wasmLibcUnixCygwinCygwinUmount(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinDirfd(p0)")
private external fun wasmLibcUnixCygwinDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinSeekdir(p0, p1)")
private external fun wasmLibcUnixCygwinSeekdir(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixCygwinTelldir(p0)")
private external fun wasmLibcUnixCygwinTelldir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinUname(p0)")
private external fun wasmLibcUnixCygwinUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixCygwinPosixSpawn(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixCygwinPosixSpawn(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixCygwinPosixSpawnp(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixCygwinPosixSpawnp(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPosixSpawnattrInit(p0)")
private external fun wasmLibcUnixCygwinPosixSpawnattrInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPosixSpawnattrDestroy(p0)")
private external fun wasmLibcUnixCygwinPosixSpawnattrDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrGetsigdefault(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrGetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrSetsigdefault(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrSetsigdefault(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrGetsigmask(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrGetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrSetsigmask(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrSetsigmask(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrGetflags(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrGetflags(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrSetflags(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrSetflags(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrGetpgroup(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrGetpgroup(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrSetpgroup(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrSetpgroup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrGetschedpolicy(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrGetschedpolicy(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrSetschedpolicy(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrSetschedpolicy(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrGetschedparam(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrGetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnattrSetschedparam(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnattrSetschedparam(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPosixSpawnFileActionsInit(p0)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinPosixSpawnFileActionsDestroy(p0)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinPosixSpawnFileActionsAddopen(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAddopen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnFileActionsAddclose(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAddclose(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPosixSpawnFileActionsAdddup2(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAdddup2(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnFileActionsAddchdir(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAddchdir(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnFileActionsAddfchdir(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAddfchdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnFileActionsAddchdirNp(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAddchdirNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinPosixSpawnFileActionsAddfchdirNp(p0, p1)")
private external fun wasmLibcUnixCygwinPosixSpawnFileActionsAddfchdirNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinGetgrgid(p0)")
private external fun wasmLibcUnixCygwinGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixCygwinGetgrnam(p0)")
private external fun wasmLibcUnixCygwinGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixCygwinGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixCygwinGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinInitgroups(p0, p1)")
private external fun wasmLibcUnixCygwinInitgroups(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinStatfs(p0, p1)")
private external fun wasmLibcUnixCygwinStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinFstatfs(p0, p1)")
private external fun wasmLibcUnixCygwinFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixCygwinPosixFallocate(p0, p1, p2)")
private external fun wasmLibcUnixCygwinPosixFallocate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixCygwinFallocate(p0, p1, p2, p3)")
private external fun wasmLibcUnixCygwinFallocate(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixCygwinEndutxent()")
private external fun wasmLibcUnixCygwinEndutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixCygwinGetutxent()")
private external fun wasmLibcUnixCygwinGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixCygwinGetutxid(p0)")
private external fun wasmLibcUnixCygwinGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinGetutxline(p0)")
private external fun wasmLibcUnixCygwinGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixCygwinPututxline(p0)")
private external fun wasmLibcUnixCygwinPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixCygwinSetutxent()")
private external fun wasmLibcUnixCygwinSetutxent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixCygwinUtmpxname(p0)")
private external fun wasmLibcUnixCygwinUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixCygwinUpdwtmpx(p0, p1)")
private external fun wasmLibcUnixCygwinUpdwtmpx(addon: JsAny?, p0: String, p1: String)

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixCygwinSigwait(unixCygwinNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixCygwinSigwaitinfo(unixCygwinNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadSigmask(unixCygwinNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasmLibcUnixCygwinSigsuspend(unixCygwinNapiAddon, mask.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixCygwinSigaltstack(unixCygwinNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixCygwinPthreadKill(unixCygwinNapiAddon, thread.rawAddress.toString(), sig.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixCygwinSigtimedwait(unixCygwinNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasmLibcUnixCygwinStrftime(unixCygwinNapiAddon, s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toULong().toUsize()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinAsctimeR(unixCygwinNapiAddon, tm.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinCtimeR(unixCygwinNapiAddon, timep.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinStrptime(unixCygwinNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toLong())

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixCygwinClockSettime(unixCygwinNapiAddon, clkId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixCygwinClockGettime(unixCygwinNapiAddon, clkId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixCygwinClockGetres(unixCygwinNapiAddon, clkId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasmLibcUnixCygwinTimerCreate(unixCygwinNapiAddon, clockid.toLong().toString(), sevp.rawAddress.toString(), timerid.rawAddress.toString()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    wasmLibcUnixCygwinTimerDelete(unixCygwinNapiAddon, timerid.toLong().toString()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixCygwinTimerSettime(unixCygwinNapiAddon, timerid.toLong().toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasmLibcUnixCygwinTimerGettime(unixCygwinNapiAddon, timerid.toLong().toString(), currValue.rawAddress.toString()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasmLibcUnixCygwinTimerGetoverrun(unixCygwinNapiAddon, timerid.toLong().toString()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasmLibcUnixCygwinClockNanosleep(unixCygwinNapiAddon, clkId.toLong().toString(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixCygwinClockGetcpuclockid(unixCygwinNapiAddon, pid, clkId.rawAddress.toString()).toCInt()

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixCygwinFutimes(unixCygwinNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixCygwinLutimes(unixCygwinNapiAddon, file.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasmLibcUnixCygwinSettimeofday(unixCygwinNapiAddon, tv.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixCygwinGetitimer(unixCygwinNapiAddon, which.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixCygwinSetitimer(unixCygwinNapiAddon, which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixCygwinGettimeofday(unixCygwinNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    wasmLibcUnixCygwinFutimesat(unixCygwinNapiAddon, fd.toInt(), path.rawAddress.toString(), times.rawAddress.toString()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixCygwinGetrlimit(unixCygwinNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixCygwinSetrlimit(unixCygwinNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixCygwinGetpriority(unixCygwinNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixCygwinSetpriority(unixCygwinNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixCygwinGetpwnamR(unixCygwinNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixCygwinGetpwuidR(unixCygwinNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixCygwinGetpwent(unixCygwinNapiAddon).toLong())

public actual fun setpwent() {
    wasmLibcUnixCygwinSetpwent(unixCygwinNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixCygwinEndpwent(unixCygwinNapiAddon)
}

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixCygwinIfNameindex(unixCygwinNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixCygwinIfFreenameindex(unixCygwinNapiAddon, ptr.rawAddress.toString())
}

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixCygwinReadv(unixCygwinNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixCygwinWritev(unixCygwinNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixCygwinMkfifoat(unixCygwinNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixCygwinMknodat(unixCygwinNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toInt()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixCygwinUtimensat(unixCygwinNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixCygwinFutimens(unixCygwinNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun dlfork(value: CInt) {
    wasmLibcUnixCygwinDlfork(unixCygwinNapiAddon, value.toInt())
}

public actual fun accept4(s: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasmLibcUnixCygwinAccept4(unixCygwinNapiAddon, s.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixCygwinBind(unixCygwinNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixCygwinRecvfrom(unixCygwinNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixCygwinRecvmsg(unixCygwinNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixCygwinSendmsg(unixCygwinNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, sevlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixCygwinGetnameinfo(unixCygwinNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), sevlen.toInt(), flags.toInt()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasmLibcUnixCygwinPpoll(unixCygwinNapiAddon, fds.rawAddress.toString(), nfds.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixCygwinNewlocale(unixCygwinNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixCygwinFreelocale(unixCygwinNapiAddon, loc.rawAddress.toString())
}

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixCygwinDuplocale(unixCygwinNapiAddon, base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixCygwinUselocale(unixCygwinNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixCygwinSemInit(unixCygwinNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixCygwinSemDestroy(unixCygwinNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixCygwinSemOpen(unixCygwinNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixCygwinSemClose(unixCygwinNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixCygwinSemUnlink(unixCygwinNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixCygwinSemTimedwait(unixCygwinNapiAddon, sem.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasmLibcUnixCygwinSemGetvalue(unixCygwinNapiAddon, sem.rawAddress.toString(), sval.rawAddress.toString()).toCInt()

public actual fun clearenv(): CInt =
    wasmLibcUnixCygwinClearenv(unixCygwinNapiAddon).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixCygwinPtsnameR(unixCygwinNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun getpt(): CInt =
    wasmLibcUnixCygwinGetpt(unixCygwinNapiAddon).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixCygwinMemalign(unixCygwinNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixCygwinGetloadavg(unixCygwinNapiAddon, loadavg.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixCygwinAbs(unixCygwinNapiAddon, i.toInt()).toCInt()

public actual fun arc4random(): kotlin.UInt =
    wasmLibcUnixCygwinArc4random(unixCygwinNapiAddon).toUInt()

public actual fun arc4randomUniform(l: kotlin.UInt): kotlin.UInt =
    wasmLibcUnixCygwinArc4randomUniform(unixCygwinNapiAddon, l.toInt()).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    wasmLibcUnixCygwinArc4randomBuf(unixCygwinNapiAddon, buf.rawAddress.toString(), size.toLong().toString())
}

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixCygwinLabs(unixCygwinNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixCygwinMkostemp(unixCygwinNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixCygwinMkostemps(unixCygwinNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasmLibcUnixCygwinMkstemps(unixCygwinNapiAddon, template.rawAddress.toString(), suffixlen.toInt()).toCInt()

public actual fun rand(): CInt =
    wasmLibcUnixCygwinRand(unixCygwinNapiAddon).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixCygwinReallocarray(unixCygwinNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixCygwinReallocf(unixCygwinNapiAddon, ptr.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun srand(seed: CUint) {
    wasmLibcUnixCygwinSrand(unixCygwinNapiAddon, seed.toInt())
}

public actual fun drand48(): CDouble =
    wasmLibcUnixCygwinDrand48(unixCygwinNapiAddon).toCDouble()

public actual fun erand48(xseed: MutPtr): CDouble =
    wasmLibcUnixCygwinErand48(unixCygwinNapiAddon, xseed.rawAddress.toString()).toCDouble()

public actual fun jrand48(xseed: MutPtr): CLong =
    wasmLibcUnixCygwinJrand48(unixCygwinNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun lcong48(p: MutPtr) {
    wasmLibcUnixCygwinLcong48(unixCygwinNapiAddon, p.rawAddress.toString())
}

public actual fun lrand48(): CLong =
    wasmLibcUnixCygwinLrand48(unixCygwinNapiAddon).toLong().toCLong()

public actual fun mrand48(): CLong =
    wasmLibcUnixCygwinMrand48(unixCygwinNapiAddon).toLong().toCLong()

public actual fun nrand48(xseed: MutPtr): CLong =
    wasmLibcUnixCygwinNrand48(unixCygwinNapiAddon, xseed.rawAddress.toString()).toLong().toCLong()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinSeed48(unixCygwinNapiAddon, xseed.rawAddress.toString()).toLong())

public actual fun srand48(seed: CLong) {
    wasmLibcUnixCygwinSrand48(unixCygwinNapiAddon, seed.toLong().toString())
}

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasmLibcUnixCygwinQsortR(unixCygwinNapiAddon, base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixCygwinMprotect(unixCygwinNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixCygwinMsync(unixCygwinNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixCygwinPosixMadvise(unixCygwinNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixCygwinMadvise(unixCygwinNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixCygwinShmOpen(unixCygwinNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixCygwinShmUnlink(unixCygwinNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasmLibcUnixCygwinExplicitBzero(unixCygwinNapiAddon, s.rawAddress.toString(), len.toLong().toString())
}

public actual fun ffs(value: CInt): CInt =
    wasmLibcUnixCygwinFfs(unixCygwinNapiAddon, value.toInt()).toCInt()

public actual fun ffsl(value: CLong): CInt =
    wasmLibcUnixCygwinFfsl(unixCygwinNapiAddon, value.toLong().toString()).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    wasmLibcUnixCygwinFfsll(unixCygwinNapiAddon, value.toLong().toString()).toCInt()

public actual fun fls(value: CInt): CInt =
    wasmLibcUnixCygwinFls(unixCygwinNapiAddon, value.toInt()).toCInt()

public actual fun flsl(value: CLong): CInt =
    wasmLibcUnixCygwinFlsl(unixCygwinNapiAddon, value.toLong().toString()).toCInt()

public actual fun flsll(value: CLonglong): CInt =
    wasmLibcUnixCygwinFlsll(unixCygwinNapiAddon, value.toLong().toString()).toCInt()

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    wasmLibcUnixCygwinStrcasecmpL(unixCygwinNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), loc.rawAddress.toString()).toCInt()

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    wasmLibcUnixCygwinStrncasecmpL(unixCygwinNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString(), loc.rawAddress.toString()).toCInt()

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixCygwinTimingsafeBcmp(unixCygwinNapiAddon, a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixCygwinTimingsafeMemcmp(unixCygwinNapiAddon, a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixCygwinMemmem(unixCygwinNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixCygwinMemrchr(unixCygwinNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixCygwinStrerrorR(unixCygwinNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinStrsep(unixCygwinNapiAddon, string.rawAddress.toString(), delim.rawAddress.toString()).toLong())

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinBasename(unixCygwinNapiAddon, path.rawAddress.toString()).toLong())

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixCygwinDaemon(unixCygwinNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasmLibcUnixCygwinDup3(unixCygwinNapiAddon, src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixCygwinEaccess(unixCygwinNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixCygwinEuidaccess(unixCygwinNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixCygwinExecvpe(unixCygwinNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasmLibcUnixCygwinFaccessat(unixCygwinNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixCygwinFexecve(unixCygwinNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixCygwinFdatasync(unixCygwinNapiAddon, fd.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixCygwinGetdomainname(unixCygwinNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixCygwinGetentropy(unixCygwinNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun gethostid(): CLong =
    wasmLibcUnixCygwinGethostid(unixCygwinNapiAddon).toLong().toCLong()

public actual fun getpagesize(): CInt =
    wasmLibcUnixCygwinGetpagesize(unixCygwinNapiAddon).toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasmLibcUnixCygwinGetpeereid(unixCygwinNapiAddon, socket.toInt(), euid.rawAddress.toString(), egid.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixCygwinPthreadAtfork(unixCygwinNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixCygwinPipe2(unixCygwinNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasmLibcUnixCygwinSbrk(unixCygwinNapiAddon, increment.toLong().toString()).toLong())

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasmLibcUnixCygwinSetgroups(unixCygwinNapiAddon, ngroups.toInt(), ptr.rawAddress.toString()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixCygwinSethostname(unixCygwinNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun vhangup(): CInt =
    wasmLibcUnixCygwinVhangup(unixCygwinNapiAddon).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixCygwinGetdtablesize(unixCygwinNapiAddon).toCInt()

public actual fun sync() {
    wasmLibcUnixCygwinSync(unixCygwinNapiAddon)
}

public actual fun errno(): MutPtr =
    MutPtr(wasmLibcUnixCygwinErrno(unixCygwinNapiAddon).toLong())

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasmLibcUnixCygwinSchedSetparam(unixCygwinNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasmLibcUnixCygwinSchedGetparam(unixCygwinNapiAddon, pid, param.rawAddress.toString()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixCygwinSchedSetscheduler(unixCygwinNapiAddon, pid, policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasmLibcUnixCygwinSchedGetscheduler(unixCygwinNapiAddon, pid).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasmLibcUnixCygwinSchedGetPriorityMax(unixCygwinNapiAddon, policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasmLibcUnixCygwinSchedGetPriorityMin(unixCygwinNapiAddon, policy.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    wasmLibcUnixCygwinSchedRrGetInterval(unixCygwinNapiAddon, pid, t.rawAddress.toString()).toCInt()

public actual fun schedGetcpu(): CInt =
    wasmLibcUnixCygwinSchedGetcpu(unixCygwinNapiAddon).toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    wasmLibcUnixCygwinSchedGetaffinity(unixCygwinNapiAddon, pid, cpusetsize.toLong().toString(), mask.rawAddress.toString()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixCygwinSchedSetaffinity(unixCygwinNapiAddon, pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadAttrGetguardsize(unixCygwinNapiAddon, attr.rawAddress.toString(), guardsize.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadAttrGetschedparam(unixCygwinNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixCygwinPthreadAttrSetschedparam(unixCygwinNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadAttrGetstack(unixCygwinNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcUnixCygwinPthreadCancel(unixCygwinNapiAddon, thread.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadCondattrGetclock(unixCygwinNapiAddon, attr.rawAddress.toString(), clockId.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadCondattrGetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixCygwinPthreadCondattrSetclock(unixCygwinNapiAddon, attr.rawAddress.toString(), clockId.toLong().toString()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixCygwinPthreadCondattrSetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadBarrierattrInit(unixCygwinNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, shared: CInt): CInt =
    wasmLibcUnixCygwinPthreadBarrierattrSetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), shared.toInt()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, shared: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadBarrierattrGetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), shared.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadBarrierattrDestroy(unixCygwinNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasmLibcUnixCygwinPthreadBarrierInit(unixCygwinNapiAddon, barrier.rawAddress.toString(), attr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadBarrierDestroy(unixCygwinNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadBarrierWait(unixCygwinNapiAddon, barrier.rawAddress.toString()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadCreate(unixCygwinNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadGetcpuclockid(unixCygwinNapiAddon, thread.rawAddress.toString(), clkId.rawAddress.toString()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadGetschedparam(unixCygwinNapiAddon, native.rawAddress.toString(), policy.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixCygwinPthreadMutexTimedlock(unixCygwinNapiAddon, lock.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadMutexattrGetprotocol(unixCygwinNapiAddon, attr.rawAddress.toString(), protocol.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadMutexattrGetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), pshared.rawAddress.toString()).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    wasmLibcUnixCygwinPthreadMutexattrSetprotocol(unixCygwinNapiAddon, attr.rawAddress.toString(), protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixCygwinPthreadMutexattrSetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadSpinDestroy(unixCygwinNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixCygwinPthreadSpinInit(unixCygwinNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadSpinLock(unixCygwinNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadSpinTrylock(unixCygwinNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadSpinUnlock(unixCygwinNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadRwlockattrGetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), value.rawAddress.toString()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasmLibcUnixCygwinPthreadRwlockattrSetpshared(unixCygwinNapiAddon, attr.rawAddress.toString(), value.toInt()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasmLibcUnixCygwinPthreadSetschedparam(unixCygwinNapiAddon, native.rawAddress.toString(), policy.toInt(), param.rawAddress.toString()).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasmLibcUnixCygwinPthreadSetschedprio(unixCygwinNapiAddon, native.rawAddress.toString(), priority.toInt()).toCInt()

public actual fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadGetaffinityNp(unixCygwinNapiAddon, thread.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixCygwinPthreadGetattrNp(unixCygwinNapiAddon, native.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixCygwinPthreadGetnameNp(unixCygwinNapiAddon, thread.rawAddress.toString(), name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasmLibcUnixCygwinPthreadSetaffinityNp(unixCygwinNapiAddon, thread.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasmLibcUnixCygwinPthreadSetnameNp(unixCygwinNapiAddon, thread.rawAddress.toString(), name.rawAddress.toString()).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasmLibcUnixCygwinPthreadSigqueue(unixCygwinNapiAddon, thread.rawAddress.toString(), sig.toInt(), valueAddr.toString()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixCygwinIoctl(unixCygwinNapiAddon, fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixCygwinGetrandom(unixCygwinNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixCygwinMount(unixCygwinNapiAddon, src.rawAddress.toString(), target.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    wasmLibcUnixCygwinUmount(unixCygwinNapiAddon, target.rawAddress.toString()).toCInt()

public actual fun cygwinUmount(target: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixCygwinCygwinUmount(unixCygwinNapiAddon, target.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixCygwinDirfd(unixCygwinNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasmLibcUnixCygwinSeekdir(unixCygwinNapiAddon, dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    wasmLibcUnixCygwinTelldir(unixCygwinNapiAddon, dirp.rawAddress.toString()).toLong().toCLong()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixCygwinUname(unixCygwinNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawn(unixCygwinNapiAddon, pid.rawAddress.toString(), path.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnp(unixCygwinNapiAddon, pid.rawAddress.toString(), file.rawAddress.toString(), fileActions.rawAddress.toString(), attrp.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrInit(unixCygwinNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrDestroy(unixCygwinNapiAddon, attr.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrGetsigdefault(unixCygwinNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrSetsigdefault(unixCygwinNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrGetsigmask(unixCygwinNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrSetsigmask(unixCygwinNapiAddon, attr.rawAddress.toString(), default.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrGetflags(unixCygwinNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasmLibcUnixCygwinPosixSpawnattrSetflags(unixCygwinNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrGetpgroup(unixCygwinNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasmLibcUnixCygwinPosixSpawnattrSetpgroup(unixCygwinNapiAddon, attr.rawAddress.toString(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrGetschedpolicy(unixCygwinNapiAddon, attr.rawAddress.toString(), flags.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasmLibcUnixCygwinPosixSpawnattrSetschedpolicy(unixCygwinNapiAddon, attr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrGetschedparam(unixCygwinNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnattrSetschedparam(unixCygwinNapiAddon, attr.rawAddress.toString(), param.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsInit(unixCygwinNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsDestroy(unixCygwinNapiAddon, actions.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAddopen(unixCygwinNapiAddon, actions.rawAddress.toString(), fd.toInt(), path.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAddclose(unixCygwinNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAdddup2(unixCygwinNapiAddon, actions.rawAddress.toString(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdir(actions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAddchdir(unixCygwinNapiAddon, actions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddfchdir(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAddfchdir(unixCygwinNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAddchdirNp(unixCygwinNapiAddon, actions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixCygwinPosixSpawnFileActionsAddfchdirNp(unixCygwinNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasmLibcUnixCygwinForkpty(unixCygwinNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasmLibcUnixCygwinOpenpty(unixCygwinNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixCygwinGetgrgid(unixCygwinNapiAddon, gid.toInt()).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixCygwinGetgrgidR(unixCygwinNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixCygwinGetgrouplist(unixCygwinNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinGetgrnam(unixCygwinNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixCygwinGetgrnamR(unixCygwinNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasmLibcUnixCygwinInitgroups(unixCygwinNapiAddon, user.rawAddress.toString(), group.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixCygwinStatfs(unixCygwinNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixCygwinFstatfs(unixCygwinNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcUnixCygwinPosixFadvise(unixCygwinNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advise.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixCygwinPosixFallocate(unixCygwinNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasmLibcUnixCygwinFallocate(unixCygwinNapiAddon, fd.toInt(), mode.toInt(), offset.toLong().toString(), len.toLong().toString()).toCInt()

public actual fun endutxent() {
    wasmLibcUnixCygwinEndutxent(unixCygwinNapiAddon)
}

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixCygwinGetutxent(unixCygwinNapiAddon).toLong())

public actual fun getutxid(id: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinGetutxid(unixCygwinNapiAddon, id.rawAddress.toString()).toLong())

public actual fun getutxline(line: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinGetutxline(unixCygwinNapiAddon, line.rawAddress.toString()).toLong())

public actual fun pututxline(utmpx: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixCygwinPututxline(unixCygwinNapiAddon, utmpx.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixCygwinSetutxent(unixCygwinNapiAddon)
}

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixCygwinUtmpxname(unixCygwinNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun updwtmpx(file: ConstPtr, utmpx: ConstPtr) {
    wasmLibcUnixCygwinUpdwtmpx(unixCygwinNapiAddon, file.rawAddress.toString(), utmpx.rawAddress.toString())
}
