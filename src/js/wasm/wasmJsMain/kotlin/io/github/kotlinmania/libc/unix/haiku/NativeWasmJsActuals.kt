@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixHaikuNativeNapiAddon(): JsAny?

private val unixHaikuNativeNapiAddon: JsAny? = loadUnixHaikuNativeNapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeCreateArea(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeCreateArea(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeCloneArea(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeCloneArea(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFindArea(p0)")
private external fun wasmLibcUnixHaikuNativeFindArea(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeAreaFor(p0)")
private external fun wasmLibcUnixHaikuNativeAreaFor(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeDeleteArea(p0)")
private external fun wasmLibcUnixHaikuNativeDeleteArea(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeResizeArea(p0, p1)")
private external fun wasmLibcUnixHaikuNativeResizeArea(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSetAreaProtection(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSetAreaProtection(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetAreaInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetAreaInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeExternGetNextAreaInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeExternGetNextAreaInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeCreatePort(p0, p1)")
private external fun wasmLibcUnixHaikuNativeCreatePort(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFindPort(p0)")
private external fun wasmLibcUnixHaikuNativeFindPort(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeReadPort(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeReadPort(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeReadPortEtc(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeReadPortEtc(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int, p5: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeWritePort(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeWritePort(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeWritePortEtc(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeWritePortEtc(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeClosePort(p0)")
private external fun wasmLibcUnixHaikuNativeClosePort(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeDeletePort(p0)")
private external fun wasmLibcUnixHaikuNativeDeletePort(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativePortBufferSize(p0)")
private external fun wasmLibcUnixHaikuNativePortBufferSize(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativePortBufferSizeEtc(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativePortBufferSizeEtc(addon: JsAny?, p0: Int, p1: Int, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativePortCount(p0)")
private external fun wasmLibcUnixHaikuNativePortCount(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSetPortOwner(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSetPortOwner(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetPortInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetPortInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeExternGetNextPortInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeExternGetNextPortInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeExternGetPortMessageInfoEtc(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeExternGetPortMessageInfoEtc(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeCreateSem(p0, p1)")
private external fun wasmLibcUnixHaikuNativeCreateSem(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeDeleteSem(p0)")
private external fun wasmLibcUnixHaikuNativeDeleteSem(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeAcquireSem(p0)")
private external fun wasmLibcUnixHaikuNativeAcquireSem(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeAcquireSemEtc(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeAcquireSemEtc(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeReleaseSem(p0)")
private external fun wasmLibcUnixHaikuNativeReleaseSem(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeReleaseSemEtc(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeReleaseSemEtc(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSwitchSem(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSwitchSem(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeSwitchSemEtc(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeSwitchSemEtc(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeGetSemCount(p0, p1)")
private external fun wasmLibcUnixHaikuNativeGetSemCount(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSetSemOwner(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSetSemOwner(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetSemInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetSemInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeExternGetNextSemInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeExternGetNextSemInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeKillTeam(p0)")
private external fun wasmLibcUnixHaikuNativeKillTeam(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetTeamInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetTeamInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetNextTeamInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetNextTeamInfo(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeSpawnThread(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeSpawnThread(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeKillThread(p0)")
private external fun wasmLibcUnixHaikuNativeKillThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeResumeThread(p0)")
private external fun wasmLibcUnixHaikuNativeResumeThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeSuspendThread(p0)")
private external fun wasmLibcUnixHaikuNativeSuspendThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeRenameThread(p0, p1)")
private external fun wasmLibcUnixHaikuNativeRenameThread(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSetThreadPriority(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSetThreadPriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeSuggestThreadPriority(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeSuggestThreadPriority(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeEstimateMaxSchedulingLatency(p0)")
private external fun wasmLibcUnixHaikuNativeEstimateMaxSchedulingLatency(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeExitThread(p0)")
private external fun wasmLibcUnixHaikuNativeExitThread(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeWaitForThread(p0, p1)")
private external fun wasmLibcUnixHaikuNativeWaitForThread(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeOnExitThread(p0, p1)")
private external fun wasmLibcUnixHaikuNativeOnExitThread(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFindThread(p0)")
private external fun wasmLibcUnixHaikuNativeFindThread(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixHaikuNativeGetSchedulerMode()")
private external fun wasmLibcUnixHaikuNativeGetSchedulerMode(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeSetSchedulerMode(p0)")
private external fun wasmLibcUnixHaikuNativeSetSchedulerMode(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeSendData(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeSendData(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeReceiveData(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeReceiveData(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeHasData(p0)")
private external fun wasmLibcUnixHaikuNativeHasData(addon: JsAny?, p0: Int): Boolean

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeSnooze(p0)")
private external fun wasmLibcUnixHaikuNativeSnooze(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeSnoozeEtc(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeSnoozeEtc(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSnoozeUntil(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSnoozeUntil(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetThreadInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetThreadInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeExternGetNextThreadInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeExternGetNextThreadInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeGetPthreadThreadId(p0)")
private external fun wasmLibcUnixHaikuNativeGetPthreadThreadId(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeExternGetTeamUsageInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeExternGetTeamUsageInfo(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon) => addon.libcUnixHaikuNativeRealTimeClock()")
private external fun wasmLibcUnixHaikuNativeRealTimeClock(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeSetRealTimeClock(p0)")
private external fun wasmLibcUnixHaikuNativeSetRealTimeClock(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcUnixHaikuNativeRealTimeClockUsecs()")
private external fun wasmLibcUnixHaikuNativeRealTimeClockUsecs(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHaikuNativeSystemTime()")
private external fun wasmLibcUnixHaikuNativeSystemTime(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixHaikuNativeSystemTimeNsecs()")
private external fun wasmLibcUnixHaikuNativeSystemTimeNsecs(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSetAlarm(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSetAlarm(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeDebugger(p0)")
private external fun wasmLibcUnixHaikuNativeDebugger(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeDisableDebugger(p0)")
private external fun wasmLibcUnixHaikuNativeDisableDebugger(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeGetSystemInfo(p0)")
private external fun wasmLibcUnixHaikuNativeGetSystemInfo(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeGetCpuInfoEtc(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeGetCpuInfoEtc(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeGetCpuTopologyInfo(p0, p1)")
private external fun wasmLibcUnixHaikuNativeGetCpuTopologyInfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixHaikuNativeIsComputerOn()")
private external fun wasmLibcUnixHaikuNativeIsComputerOn(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixHaikuNativeIsComputerOnFire()")
private external fun wasmLibcUnixHaikuNativeIsComputerOnFire(addon: JsAny?): Double

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSendSignal(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSendSignal(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeSetSignalStack(p0, p1)")
private external fun wasmLibcUnixHaikuNativeSetSignalStack(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeWaitForObjects(p0, p1)")
private external fun wasmLibcUnixHaikuNativeWaitForObjects(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeWaitForObjectsEtc(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeWaitForObjectsEtc(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeFsReadAttr(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeFsReadAttr(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeFsWriteAttr(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeFsWriteAttr(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeFsRemoveAttr(p0, p1)")
private external fun wasmLibcUnixHaikuNativeFsRemoveAttr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeFsStatAttr(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeFsStatAttr(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeFsOpenAttr(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeFsOpenAttr(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeFsFopenAttr(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeFsFopenAttr(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsCloseAttr(p0)")
private external fun wasmLibcUnixHaikuNativeFsCloseAttr(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsOpenAttrDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsOpenAttrDir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsLopenAttrDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsLopenAttrDir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsFopenAttrDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsFopenAttrDir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsCloseAttrDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsCloseAttrDir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsReadAttrDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsReadAttrDir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsRewindAttrDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsRewindAttrDir(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeFsCreateIndex(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeFsCreateIndex(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeFsRemoveIndex(p0, p1)")
private external fun wasmLibcUnixHaikuNativeFsRemoveIndex(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeFsStatIndex(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeFsStatIndex(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsOpenIndexDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsOpenIndexDir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsCloseIndexDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsCloseIndexDir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsReadIndexDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsReadIndexDir(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsRewindIndexDir(p0)")
private external fun wasmLibcUnixHaikuNativeFsRewindIndexDir(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeDevForPath(p0)")
private external fun wasmLibcUnixHaikuNativeDevForPath(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeNextDev(p0)")
private external fun wasmLibcUnixHaikuNativeNextDev(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeFsStatDev(p0, p1)")
private external fun wasmLibcUnixHaikuNativeFsStatDev(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeFsOpenQuery(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeFsOpenQuery(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeFsOpenLiveQuery(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeFsOpenLiveQuery(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsCloseQuery(p0)")
private external fun wasmLibcUnixHaikuNativeFsCloseQuery(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeFsReadQuery(p0)")
private external fun wasmLibcUnixHaikuNativeFsReadQuery(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeGetPathForDirent(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeGetPathForDirent(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeFsMountVolume(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeFsMountVolume(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixHaikuNativeFsUnmountVolume(p0, p1)")
private external fun wasmLibcUnixHaikuNativeFsUnmountVolume(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeLoadImage(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeLoadImage(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeLoadAddOn(p0)")
private external fun wasmLibcUnixHaikuNativeLoadAddOn(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixHaikuNativeUnloadAddOn(p0)")
private external fun wasmLibcUnixHaikuNativeUnloadAddOn(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeGetImageSymbol(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeGetImageSymbol(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeGetNthImageSymbol(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeGetNthImageSymbol(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeClearCaches(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeClearCaches(addon: JsAny?, p0: String, p1: String, p2: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeExternGetImageInfo(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeExternGetImageInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeExternGetNextImageInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeExternGetNextImageInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeFindPath(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeFindPath(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixHaikuNativeFindPathEtc(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixHaikuNativeFindPathEtc(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: Int, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeFindPathForPath(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeFindPathForPath(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixHaikuNativeFindPathForPathEtc(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixHaikuNativeFindPathForPathEtc(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: Int, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixHaikuNativeFindPaths(p0, p1, p2, p3)")
private external fun wasmLibcUnixHaikuNativeFindPaths(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixHaikuNativeFindPathsEtc(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixHaikuNativeFindPathsEtc(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixHaikuNativeFindDirectory(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixHaikuNativeFindDirectory(addon: JsAny?, p0: Int, p1: Int, p2: Boolean, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixHaikuNativeGetCpuid(p0, p1, p2)")
private external fun wasmLibcUnixHaikuNativeGetCpuid(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

public actual fun createArea(name: ConstPtr, startAddress: MutPtr, addressSpec: UInt, size: Usize, lock: UInt, protection: UInt): AreaId =
    wasmLibcUnixHaikuNativeCreateArea(unixHaikuNativeNapiAddon, name.rawAddress.toString(), startAddress.rawAddress.toString(), addressSpec.toInt(), size.toLong().toString(), lock.toInt(), protection.toInt())

public actual fun cloneArea(name: ConstPtr, destAddress: MutPtr, addressSpec: UInt, protection: UInt, source: AreaId): AreaId =
    wasmLibcUnixHaikuNativeCloneArea(unixHaikuNativeNapiAddon, name.rawAddress.toString(), destAddress.rawAddress.toString(), addressSpec.toInt(), protection.toInt(), source)

public actual fun findArea(name: ConstPtr): AreaId =
    wasmLibcUnixHaikuNativeFindArea(unixHaikuNativeNapiAddon, name.rawAddress.toString())

public actual fun areaFor(address: MutPtr): AreaId =
    wasmLibcUnixHaikuNativeAreaFor(unixHaikuNativeNapiAddon, address.rawAddress.toString())

public actual fun deleteArea(id: AreaId): StatusT =
    wasmLibcUnixHaikuNativeDeleteArea(unixHaikuNativeNapiAddon, id)

public actual fun resizeArea(id: AreaId, newSize: Usize): StatusT =
    wasmLibcUnixHaikuNativeResizeArea(unixHaikuNativeNapiAddon, id, newSize.toLong().toString())

public actual fun setAreaProtection(id: AreaId, newProtection: UInt): StatusT =
    wasmLibcUnixHaikuNativeSetAreaProtection(unixHaikuNativeNapiAddon, id, newProtection.toInt())

public actual fun externGetAreaInfo(id: AreaId, areaInfo: MutPtr, size: Usize): StatusT =
    wasmLibcUnixHaikuNativeExternGetAreaInfo(unixHaikuNativeNapiAddon, id, areaInfo.rawAddress.toString(), size.toLong().toString())

public actual fun externGetNextAreaInfo(team: TeamId, cookie: MutPtr, areaInfo: MutPtr, size: Usize): StatusT =
    wasmLibcUnixHaikuNativeExternGetNextAreaInfo(unixHaikuNativeNapiAddon, team, cookie.rawAddress.toString(), areaInfo.rawAddress.toString(), size.toLong().toString())

public actual fun createPort(capacity: Int, name: ConstPtr): PortId =
    wasmLibcUnixHaikuNativeCreatePort(unixHaikuNativeNapiAddon, capacity, name.rawAddress.toString())

public actual fun findPort(name: ConstPtr): PortId =
    wasmLibcUnixHaikuNativeFindPort(unixHaikuNativeNapiAddon, name.rawAddress.toString())

public actual fun readPort(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT): SsizeT =
    wasmLibcUnixHaikuNativeReadPort(unixHaikuNativeNapiAddon, port, code.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString()).toLong().toIsize()

public actual fun readPortEtc(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): SsizeT =
    wasmLibcUnixHaikuNativeReadPortEtc(unixHaikuNativeNapiAddon, port, code.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), flags.toInt(), timeout.toString()).toLong().toIsize()

public actual fun writePort(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeWritePort(unixHaikuNativeNapiAddon, port, code, buffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun writePortEtc(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    wasmLibcUnixHaikuNativeWritePortEtc(unixHaikuNativeNapiAddon, port, code, buffer.rawAddress.toString(), bufferSize.toLong().toString(), flags.toInt(), timeout.toString())

public actual fun closePort(port: PortId): StatusT =
    wasmLibcUnixHaikuNativeClosePort(unixHaikuNativeNapiAddon, port)

public actual fun deletePort(port: PortId): StatusT =
    wasmLibcUnixHaikuNativeDeletePort(unixHaikuNativeNapiAddon, port)

public actual fun portBufferSize(port: PortId): SsizeT =
    wasmLibcUnixHaikuNativePortBufferSize(unixHaikuNativeNapiAddon, port).toLong().toIsize()

public actual fun portBufferSizeEtc(port: PortId, flags: UInt, timeout: BigtimeT): SsizeT =
    wasmLibcUnixHaikuNativePortBufferSizeEtc(unixHaikuNativeNapiAddon, port, flags.toInt(), timeout.toString()).toLong().toIsize()

public actual fun portCount(port: PortId): SsizeT =
    wasmLibcUnixHaikuNativePortCount(unixHaikuNativeNapiAddon, port).toLong().toIsize()

public actual fun setPortOwner(port: PortId, team: TeamId): StatusT =
    wasmLibcUnixHaikuNativeSetPortOwner(unixHaikuNativeNapiAddon, port, team)

public actual fun externGetPortInfo(port: PortId, buf: MutPtr, portInfoSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetPortInfo(unixHaikuNativeNapiAddon, port, buf.rawAddress.toString(), portInfoSize.toLong().toString())

public actual fun externGetNextPortInfo(port: PortId, cookie: MutPtr, portInfo: MutPtr, portInfoSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetNextPortInfo(unixHaikuNativeNapiAddon, port, cookie.rawAddress.toString(), portInfo.rawAddress.toString(), portInfoSize.toLong().toString())

public actual fun externGetPortMessageInfoEtc(port: PortId, info: MutPtr, infoSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetPortMessageInfoEtc(unixHaikuNativeNapiAddon, port, info.rawAddress.toString(), infoSize.toLong().toString(), flags.toInt(), timeout.toString())

public actual fun createSem(count: Int, name: ConstPtr): SemId =
    wasmLibcUnixHaikuNativeCreateSem(unixHaikuNativeNapiAddon, count, name.rawAddress.toString())

public actual fun deleteSem(id: SemId): StatusT =
    wasmLibcUnixHaikuNativeDeleteSem(unixHaikuNativeNapiAddon, id)

public actual fun acquireSem(id: SemId): StatusT =
    wasmLibcUnixHaikuNativeAcquireSem(unixHaikuNativeNapiAddon, id)

public actual fun acquireSemEtc(id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    wasmLibcUnixHaikuNativeAcquireSemEtc(unixHaikuNativeNapiAddon, id, count, flags.toInt(), timeout.toString())

public actual fun releaseSem(id: SemId): StatusT =
    wasmLibcUnixHaikuNativeReleaseSem(unixHaikuNativeNapiAddon, id)

public actual fun releaseSemEtc(id: SemId, count: Int, flags: UInt): StatusT =
    wasmLibcUnixHaikuNativeReleaseSemEtc(unixHaikuNativeNapiAddon, id, count, flags.toInt())

public actual fun switchSem(semToBeReleased: SemId, id: SemId): StatusT =
    wasmLibcUnixHaikuNativeSwitchSem(unixHaikuNativeNapiAddon, semToBeReleased, id)

public actual fun switchSemEtc(semToBeReleased: SemId, id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    wasmLibcUnixHaikuNativeSwitchSemEtc(unixHaikuNativeNapiAddon, semToBeReleased, id, count, flags.toInt(), timeout.toString())

public actual fun getSemCount(id: SemId, threadCount: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeGetSemCount(unixHaikuNativeNapiAddon, id, threadCount.rawAddress.toString())

public actual fun setSemOwner(id: SemId, team: TeamId): StatusT =
    wasmLibcUnixHaikuNativeSetSemOwner(unixHaikuNativeNapiAddon, id, team)

public actual fun externGetSemInfo(id: SemId, info: MutPtr, infoSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetSemInfo(unixHaikuNativeNapiAddon, id, info.rawAddress.toString(), infoSize.toLong().toString())

public actual fun externGetNextSemInfo(team: TeamId, cookie: MutPtr, info: MutPtr, infoSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetNextSemInfo(unixHaikuNativeNapiAddon, team, cookie.rawAddress.toString(), info.rawAddress.toString(), infoSize.toLong().toString())

public actual fun killTeam(team: TeamId): StatusT =
    wasmLibcUnixHaikuNativeKillTeam(unixHaikuNativeNapiAddon, team)

public actual fun externGetTeamInfo(team: TeamId, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetTeamInfo(unixHaikuNativeNapiAddon, team, info.rawAddress.toString(), size.toLong().toString())

public actual fun externGetNextTeamInfo(cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetNextTeamInfo(unixHaikuNativeNapiAddon, cookie.rawAddress.toString(), info.rawAddress.toString(), size.toLong().toString())

public actual fun spawnThread(func: CFnPtr, name: ConstPtr, priority: Int, data: MutPtr): ThreadId =
    wasmLibcUnixHaikuNativeSpawnThread(unixHaikuNativeNapiAddon, func.rawAddress.toString(), name.rawAddress.toString(), priority, data.rawAddress.toString())

public actual fun killThread(thread: ThreadId): StatusT =
    wasmLibcUnixHaikuNativeKillThread(unixHaikuNativeNapiAddon, thread)

public actual fun resumeThread(thread: ThreadId): StatusT =
    wasmLibcUnixHaikuNativeResumeThread(unixHaikuNativeNapiAddon, thread)

public actual fun suspendThread(thread: ThreadId): StatusT =
    wasmLibcUnixHaikuNativeSuspendThread(unixHaikuNativeNapiAddon, thread)

public actual fun renameThread(thread: ThreadId, newName: ConstPtr): StatusT =
    wasmLibcUnixHaikuNativeRenameThread(unixHaikuNativeNapiAddon, thread, newName.rawAddress.toString())

public actual fun setThreadPriority(thread: ThreadId, newPriority: Int): StatusT =
    wasmLibcUnixHaikuNativeSetThreadPriority(unixHaikuNativeNapiAddon, thread, newPriority)

public actual fun suggestThreadPriority(what: UInt, period: Int, jitter: BigtimeT, length: BigtimeT): Int =
    wasmLibcUnixHaikuNativeSuggestThreadPriority(unixHaikuNativeNapiAddon, what.toInt(), period, jitter.toString(), length.toString())

public actual fun estimateMaxSchedulingLatency(th: ThreadId): BigtimeT =
    wasmLibcUnixHaikuNativeEstimateMaxSchedulingLatency(unixHaikuNativeNapiAddon, th).toLong()

public actual fun exitThread(status: StatusT) {
    wasmLibcUnixHaikuNativeExitThread(unixHaikuNativeNapiAddon, status)
}

public actual fun waitForThread(thread: ThreadId, returnValue: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeWaitForThread(unixHaikuNativeNapiAddon, thread, returnValue.rawAddress.toString())

public actual fun onExitThread(callback: CFnPtr, data: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeOnExitThread(unixHaikuNativeNapiAddon, callback.rawAddress.toString(), data.rawAddress.toString())

public actual fun findThread(name: ConstPtr): ThreadId =
    wasmLibcUnixHaikuNativeFindThread(unixHaikuNativeNapiAddon, name.rawAddress.toString())

public actual fun getSchedulerMode(): Int =
    wasmLibcUnixHaikuNativeGetSchedulerMode(unixHaikuNativeNapiAddon)

public actual fun setSchedulerMode(mode: Int): StatusT =
    wasmLibcUnixHaikuNativeSetSchedulerMode(unixHaikuNativeNapiAddon, mode)

public actual fun sendData(thread: ThreadId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeSendData(unixHaikuNativeNapiAddon, thread, code, buffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun receiveData(sender: MutPtr, buffer: MutPtr, bufferSize: SizeT): Int =
    wasmLibcUnixHaikuNativeReceiveData(unixHaikuNativeNapiAddon, sender.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun hasData(thread: ThreadId): Boolean =
    wasmLibcUnixHaikuNativeHasData(unixHaikuNativeNapiAddon, thread)

public actual fun snooze(amount: BigtimeT): StatusT =
    wasmLibcUnixHaikuNativeSnooze(unixHaikuNativeNapiAddon, amount.toString())

public actual fun snoozeEtc(amount: BigtimeT, timeBase: CInt, flags: UInt): StatusT =
    wasmLibcUnixHaikuNativeSnoozeEtc(unixHaikuNativeNapiAddon, amount.toString(), timeBase.toInt(), flags.toInt())

public actual fun snoozeUntil(time: BigtimeT, timeBase: CInt): StatusT =
    wasmLibcUnixHaikuNativeSnoozeUntil(unixHaikuNativeNapiAddon, time.toString(), timeBase.toInt())

public actual fun externGetThreadInfo(id: ThreadId, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetThreadInfo(unixHaikuNativeNapiAddon, id, info.rawAddress.toString(), size.toLong().toString())

public actual fun externGetNextThreadInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetNextThreadInfo(unixHaikuNativeNapiAddon, team, cookie.rawAddress.toString(), info.rawAddress.toString(), size.toLong().toString())

public actual fun getPthreadThreadId(thread: PthreadT): ThreadId =
    wasmLibcUnixHaikuNativeGetPthreadThreadId(unixHaikuNativeNapiAddon, thread.toLong().toString())

public actual fun externGetTeamUsageInfo(team: TeamId, who: Int, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetTeamUsageInfo(unixHaikuNativeNapiAddon, team, who, info.rawAddress.toString(), size.toLong().toString())

public actual fun realTimeClock(): CUlong =
    wasmLibcUnixHaikuNativeRealTimeClock(unixHaikuNativeNapiAddon).toULong().toCUlong()

public actual fun setRealTimeClock(secsSinceJan1st1970: CUlong) {
    wasmLibcUnixHaikuNativeSetRealTimeClock(unixHaikuNativeNapiAddon, secsSinceJan1st1970.toLong().toString())
}

public actual fun realTimeClockUsecs(): BigtimeT =
    wasmLibcUnixHaikuNativeRealTimeClockUsecs(unixHaikuNativeNapiAddon).toLong()

public actual fun systemTime(): BigtimeT =
    wasmLibcUnixHaikuNativeSystemTime(unixHaikuNativeNapiAddon).toLong()

public actual fun systemTimeNsecs(): NanotimeT =
    wasmLibcUnixHaikuNativeSystemTimeNsecs(unixHaikuNativeNapiAddon).toLong()

public actual fun setAlarm(whenBranch: BigtimeT, flags: UInt): BigtimeT =
    wasmLibcUnixHaikuNativeSetAlarm(unixHaikuNativeNapiAddon, whenBranch.toString(), flags.toInt()).toLong()

public actual fun debugger(message: ConstPtr) {
    wasmLibcUnixHaikuNativeDebugger(unixHaikuNativeNapiAddon, message.rawAddress.toString())
}

public actual fun disableDebugger(state: CInt): CInt =
    wasmLibcUnixHaikuNativeDisableDebugger(unixHaikuNativeNapiAddon, state.toInt()).toCInt()

public actual fun getSystemInfo(info: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeGetSystemInfo(unixHaikuNativeNapiAddon, info.rawAddress.toString())

public actual fun getCpuInfoEtc(firstCPU: UInt, cpuCount: UInt, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeGetCpuInfoEtc(unixHaikuNativeNapiAddon, firstCPU.toInt(), cpuCount.toInt(), info.rawAddress.toString(), size.toLong().toString())

public actual fun getCpuTopologyInfo(topologyInfos: MutPtr, topologyInfoCount: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeGetCpuTopologyInfo(unixHaikuNativeNapiAddon, topologyInfos.rawAddress.toString(), topologyInfoCount.rawAddress.toString())

public actual fun isComputerOn(): Int =
    wasmLibcUnixHaikuNativeIsComputerOn(unixHaikuNativeNapiAddon)

public actual fun isComputerOnFire(): CDouble =
    wasmLibcUnixHaikuNativeIsComputerOnFire(unixHaikuNativeNapiAddon).toCDouble()

public actual fun sendSignal(threadID: ThreadId, signal: CUint): CInt =
    wasmLibcUnixHaikuNativeSendSignal(unixHaikuNativeNapiAddon, threadID, signal.toInt()).toCInt()

public actual fun setSignalStack(base: MutPtr, size: SizeT) {
    wasmLibcUnixHaikuNativeSetSignalStack(unixHaikuNativeNapiAddon, base.rawAddress.toString(), size.toLong().toString())
}

public actual fun waitForObjects(infos: MutPtr, numInfos: CInt): SsizeT =
    wasmLibcUnixHaikuNativeWaitForObjects(unixHaikuNativeNapiAddon, infos.rawAddress.toString(), numInfos.toInt()).toLong().toIsize()

public actual fun waitForObjectsEtc(infos: MutPtr, numInfos: CInt, flags: UInt, timeout: BigtimeT): SsizeT =
    wasmLibcUnixHaikuNativeWaitForObjectsEtc(unixHaikuNativeNapiAddon, infos.rawAddress.toString(), numInfos.toInt(), flags.toInt(), timeout.toString()).toLong().toIsize()

public actual fun fsReadAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: MutPtr, readBytes: SizeT): SsizeT =
    wasmLibcUnixHaikuNativeFsReadAttr(unixHaikuNativeNapiAddon, fd.toInt(), attribute.rawAddress.toString(), type.toInt(), pos.toString(), buffer.rawAddress.toString(), readBytes.toLong().toString()).toLong().toIsize()

public actual fun fsWriteAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: ConstPtr, writeBytes: SizeT): SsizeT =
    wasmLibcUnixHaikuNativeFsWriteAttr(unixHaikuNativeNapiAddon, fd.toInt(), attribute.rawAddress.toString(), type.toInt(), pos.toString(), buffer.rawAddress.toString(), writeBytes.toLong().toString()).toLong().toIsize()

public actual fun fsRemoveAttr(fd: CInt, attribute: ConstPtr): CInt =
    wasmLibcUnixHaikuNativeFsRemoveAttr(unixHaikuNativeNapiAddon, fd.toInt(), attribute.rawAddress.toString()).toCInt()

public actual fun fsStatAttr(fd: CInt, attribute: ConstPtr, attrInfo: MutPtr): CInt =
    wasmLibcUnixHaikuNativeFsStatAttr(unixHaikuNativeNapiAddon, fd.toInt(), attribute.rawAddress.toString(), attrInfo.rawAddress.toString()).toCInt()

public actual fun fsOpenAttr(path: ConstPtr, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    wasmLibcUnixHaikuNativeFsOpenAttr(unixHaikuNativeNapiAddon, path.rawAddress.toString(), attribute.rawAddress.toString(), type.toInt(), openMode.toInt()).toCInt()

public actual fun fsFopenAttr(fd: CInt, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    wasmLibcUnixHaikuNativeFsFopenAttr(unixHaikuNativeNapiAddon, fd.toInt(), attribute.rawAddress.toString(), type.toInt(), openMode.toInt()).toCInt()

public actual fun fsCloseAttr(fd: CInt): CInt =
    wasmLibcUnixHaikuNativeFsCloseAttr(unixHaikuNativeNapiAddon, fd.toInt()).toCInt()

public actual fun fsOpenAttrDir(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsOpenAttrDir(unixHaikuNativeNapiAddon, path.rawAddress.toString()).toLong())

public actual fun fsLopenAttrDir(path: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsLopenAttrDir(unixHaikuNativeNapiAddon, path.rawAddress.toString()).toLong())

public actual fun fsFopenAttrDir(fd: CInt): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsFopenAttrDir(unixHaikuNativeNapiAddon, fd.toInt()).toLong())

public actual fun fsCloseAttrDir(dir: MutPtr): CInt =
    wasmLibcUnixHaikuNativeFsCloseAttrDir(unixHaikuNativeNapiAddon, dir.rawAddress.toString()).toCInt()

public actual fun fsReadAttrDir(dir: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsReadAttrDir(unixHaikuNativeNapiAddon, dir.rawAddress.toString()).toLong())

public actual fun fsRewindAttrDir(dir: MutPtr) {
    wasmLibcUnixHaikuNativeFsRewindAttrDir(unixHaikuNativeNapiAddon, dir.rawAddress.toString())
}

public actual fun fsCreateIndex(device: DevT, name: ConstPtr, type: UInt, flags: UInt): CInt =
    wasmLibcUnixHaikuNativeFsCreateIndex(unixHaikuNativeNapiAddon, device, name.rawAddress.toString(), type.toInt(), flags.toInt()).toCInt()

public actual fun fsRemoveIndex(device: DevT, name: ConstPtr): CInt =
    wasmLibcUnixHaikuNativeFsRemoveIndex(unixHaikuNativeNapiAddon, device, name.rawAddress.toString()).toCInt()

public actual fun fsStatIndex(device: DevT, name: ConstPtr, indexInfo: MutPtr): CInt =
    wasmLibcUnixHaikuNativeFsStatIndex(unixHaikuNativeNapiAddon, device, name.rawAddress.toString(), indexInfo.rawAddress.toString()).toCInt()

public actual fun fsOpenIndexDir(device: DevT): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsOpenIndexDir(unixHaikuNativeNapiAddon, device).toLong())

public actual fun fsCloseIndexDir(indexDirectory: MutPtr): CInt =
    wasmLibcUnixHaikuNativeFsCloseIndexDir(unixHaikuNativeNapiAddon, indexDirectory.rawAddress.toString()).toCInt()

public actual fun fsReadIndexDir(indexDirectory: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsReadIndexDir(unixHaikuNativeNapiAddon, indexDirectory.rawAddress.toString()).toLong())

public actual fun fsRewindIndexDir(indexDirectory: MutPtr) {
    wasmLibcUnixHaikuNativeFsRewindIndexDir(unixHaikuNativeNapiAddon, indexDirectory.rawAddress.toString())
}

public actual fun devForPath(path: ConstPtr): DevT =
    wasmLibcUnixHaikuNativeDevForPath(unixHaikuNativeNapiAddon, path.rawAddress.toString())

public actual fun nextDev(pos: MutPtr): DevT =
    wasmLibcUnixHaikuNativeNextDev(unixHaikuNativeNapiAddon, pos.rawAddress.toString())

public actual fun fsStatDev(dev: DevT, info: MutPtr): CInt =
    wasmLibcUnixHaikuNativeFsStatDev(unixHaikuNativeNapiAddon, dev, info.rawAddress.toString()).toCInt()

public actual fun fsOpenQuery(device: DevT, query: ConstPtr, flags: UInt): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsOpenQuery(unixHaikuNativeNapiAddon, device, query.rawAddress.toString(), flags.toInt()).toLong())

public actual fun fsOpenLiveQuery(device: DevT, query: ConstPtr, flags: UInt, port: PortId, token: Int): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsOpenLiveQuery(unixHaikuNativeNapiAddon, device, query.rawAddress.toString(), flags.toInt(), port, token).toLong())

public actual fun fsCloseQuery(d: MutPtr): CInt =
    wasmLibcUnixHaikuNativeFsCloseQuery(unixHaikuNativeNapiAddon, d.rawAddress.toString()).toCInt()

public actual fun fsReadQuery(d: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixHaikuNativeFsReadQuery(unixHaikuNativeNapiAddon, d.rawAddress.toString()).toLong())

public actual fun getPathForDirent(dent: MutPtr, buf: MutPtr, len: SizeT): StatusT =
    wasmLibcUnixHaikuNativeGetPathForDirent(unixHaikuNativeNapiAddon, dent.rawAddress.toString(), buf.rawAddress.toString(), len.toLong().toString())

public actual fun fsMountVolume(where: ConstPtr, device: ConstPtr, filesystem: ConstPtr, flags: UInt, parameters: ConstPtr): DevT =
    wasmLibcUnixHaikuNativeFsMountVolume(unixHaikuNativeNapiAddon, where.rawAddress.toString(), device.rawAddress.toString(), filesystem.rawAddress.toString(), flags.toInt(), parameters.rawAddress.toString())

public actual fun fsUnmountVolume(path: ConstPtr, flags: UInt): StatusT =
    wasmLibcUnixHaikuNativeFsUnmountVolume(unixHaikuNativeNapiAddon, path.rawAddress.toString(), flags.toInt())

public actual fun loadImage(argc: Int, argv: MutPtr, environ: MutPtr): ThreadId =
    wasmLibcUnixHaikuNativeLoadImage(unixHaikuNativeNapiAddon, argc, argv.rawAddress.toString(), environ.rawAddress.toString())

public actual fun loadAddOn(path: ConstPtr): ImageId =
    wasmLibcUnixHaikuNativeLoadAddOn(unixHaikuNativeNapiAddon, path.rawAddress.toString())

public actual fun unloadAddOn(image: ImageId): StatusT =
    wasmLibcUnixHaikuNativeUnloadAddOn(unixHaikuNativeNapiAddon, image)

public actual fun getImageSymbol(image: ImageId, name: ConstPtr, symbolType: Int, symbolLocation: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeGetImageSymbol(unixHaikuNativeNapiAddon, image, name.rawAddress.toString(), symbolType, symbolLocation.rawAddress.toString())

public actual fun getNthImageSymbol(image: ImageId, n: Int, nameBuffer: MutPtr, nameLength: MutPtr, symbolType: MutPtr, symbolLocation: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeGetNthImageSymbol(unixHaikuNativeNapiAddon, image, n, nameBuffer.rawAddress.toString(), nameLength.rawAddress.toString(), symbolType.rawAddress.toString(), symbolLocation.rawAddress.toString())

public actual fun clearCaches(address: MutPtr, length: SizeT, flags: UInt) {
    wasmLibcUnixHaikuNativeClearCaches(unixHaikuNativeNapiAddon, address.rawAddress.toString(), length.toLong().toString(), flags.toInt())
}

public actual fun externGetImageInfo(image: ImageId, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetImageInfo(unixHaikuNativeNapiAddon, image, info.rawAddress.toString(), size.toLong().toString())

public actual fun externGetNextImageInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    wasmLibcUnixHaikuNativeExternGetNextImageInfo(unixHaikuNativeNapiAddon, team, cookie.rawAddress.toString(), info.rawAddress.toString(), size.toLong().toString())

public actual fun findPath(codePointer: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: Usize): StatusT =
    wasmLibcUnixHaikuNativeFindPath(unixHaikuNativeNapiAddon, codePointer.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun findPathEtc(codePointer: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeFindPathEtc(unixHaikuNativeNapiAddon, codePointer.rawAddress.toString(), dependency.rawAddress.toString(), architecture.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), flags.toInt(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun findPathForPath(path: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeFindPathForPath(unixHaikuNativeNapiAddon, path.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun findPathForPathEtc(path: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    wasmLibcUnixHaikuNativeFindPathForPathEtc(unixHaikuNativeNapiAddon, path.rawAddress.toString(), dependency.rawAddress.toString(), architecture.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), flags.toInt(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString())

public actual fun findPaths(baseDirectory: PathBaseDirectory, subPath: ConstPtr, paths: MutPtr, pathCount: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeFindPaths(unixHaikuNativeNapiAddon, baseDirectory.toInt(), subPath.rawAddress.toString(), paths.rawAddress.toString(), pathCount.rawAddress.toString())

public actual fun findPathsEtc(architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, paths: MutPtr, pathCount: MutPtr): StatusT =
    wasmLibcUnixHaikuNativeFindPathsEtc(unixHaikuNativeNapiAddon, architecture.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), flags.toInt(), paths.rawAddress.toString(), pathCount.rawAddress.toString())

public actual fun findDirectory(which: DirectoryWhich, volume: DevT, createIt: Boolean, pathString: MutPtr, length: Int): StatusT =
    wasmLibcUnixHaikuNativeFindDirectory(unixHaikuNativeNapiAddon, which.toInt(), volume, createIt, pathString.rawAddress.toString(), length)

public actual fun getCpuid(info: MutPtr, eaxRegister: UInt, cpuNum: UInt): StatusT =
    wasmLibcUnixHaikuNativeGetCpuid(unixHaikuNativeNapiAddon, info.rawAddress.toString(), eaxRegister.toInt(), cpuNum.toInt())
