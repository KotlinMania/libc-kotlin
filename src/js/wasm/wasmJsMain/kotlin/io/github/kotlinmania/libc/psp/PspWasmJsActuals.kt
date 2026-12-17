@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.psp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadPspNapiAddon(): JsAny?

private val pspNapiAddon: JsAny? = loadPspNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioChReserve(p0, p1, p2)")
private external fun wasmLibcPspSceAudioChReserve(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceAudioChRelease(p0)")
private external fun wasmLibcPspSceAudioChRelease(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioOutput(p0, p1, p2)")
private external fun wasmLibcPspSceAudioOutput(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioOutputBlocking(p0, p1, p2)")
private external fun wasmLibcPspSceAudioOutputBlocking(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceAudioOutputPanned(p0, p1, p2, p3)")
private external fun wasmLibcPspSceAudioOutputPanned(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceAudioOutputPannedBlocking(p0, p1, p2, p3)")
private external fun wasmLibcPspSceAudioOutputPannedBlocking(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceAudioGetChannelRestLen(p0)")
private external fun wasmLibcPspSceAudioGetChannelRestLen(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceAudioGetChannelRestLength(p0)")
private external fun wasmLibcPspSceAudioGetChannelRestLength(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAudioSetChannelDataLen(p0, p1)")
private external fun wasmLibcPspSceAudioSetChannelDataLen(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAudioChangeChannelConfig(p0, p1)")
private external fun wasmLibcPspSceAudioChangeChannelConfig(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioChangeChannelVolume(p0, p1, p2)")
private external fun wasmLibcPspSceAudioChangeChannelVolume(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceAudioOutput2Reserve(p0)")
private external fun wasmLibcPspSceAudioOutput2Reserve(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceAudioOutput2Release()")
private external fun wasmLibcPspSceAudioOutput2Release(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceAudioOutput2ChangeLength(p0)")
private external fun wasmLibcPspSceAudioOutput2ChangeLength(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAudioOutput2OutputBlocking(p0, p1)")
private external fun wasmLibcPspSceAudioOutput2OutputBlocking(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcPspSceAudioOutput2GetRestSample()")
private external fun wasmLibcPspSceAudioOutput2GetRestSample(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioSRCChReserve(p0, p1, p2)")
private external fun wasmLibcPspSceAudioSRCChReserve(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon) => addon.libcPspSceAudioSRCChRelease()")
private external fun wasmLibcPspSceAudioSRCChRelease(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAudioSRCOutputBlocking(p0, p1)")
private external fun wasmLibcPspSceAudioSRCOutputBlocking(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioInputInit(p0, p1, p2)")
private external fun wasmLibcPspSceAudioInputInit(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceAudioInputInitEx(p0)")
private external fun wasmLibcPspSceAudioInputInitEx(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioInputBlocking(p0, p1, p2)")
private external fun wasmLibcPspSceAudioInputBlocking(addon: JsAny?, p0: Int, p1: Int, p2: String)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAudioInput(p0, p1, p2)")
private external fun wasmLibcPspSceAudioInput(addon: JsAny?, p0: Int, p1: Int, p2: String)

@JsFun("(addon) => addon.libcPspSceAudioGetInputLength()")
private external fun wasmLibcPspSceAudioGetInputLength(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceAudioWaitInputEnd()")
private external fun wasmLibcPspSceAudioWaitInputEnd(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceAudioPollInputEnd()")
private external fun wasmLibcPspSceAudioPollInputEnd(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceAtracGetAtracID(p0)")
private external fun wasmLibcPspSceAtracGetAtracID(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracSetDataAndGetID(p0, p1)")
private external fun wasmLibcPspSceAtracSetDataAndGetID(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceAtracDecodeData(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceAtracDecodeData(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetRemainFrame(p0, p1)")
private external fun wasmLibcPspSceAtracGetRemainFrame(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceAtracGetStreamDataInfo(p0, p1, p2, p3)")
private external fun wasmLibcPspSceAtracGetStreamDataInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracAddStreamData(p0, p1)")
private external fun wasmLibcPspSceAtracAddStreamData(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetBitrate(p0, p1)")
private external fun wasmLibcPspSceAtracGetBitrate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracSetLoopNum(p0, p1)")
private external fun wasmLibcPspSceAtracSetLoopNum(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceAtracReleaseAtracID(p0)")
private external fun wasmLibcPspSceAtracReleaseAtracID(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetNextSample(p0, p1)")
private external fun wasmLibcPspSceAtracGetNextSample(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetMaxSample(p0, p1)")
private external fun wasmLibcPspSceAtracGetMaxSample(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAtracGetBufferInfoForReseting(p0, p1, p2)")
private external fun wasmLibcPspSceAtracGetBufferInfoForReseting(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetChannel(p0, p1)")
private external fun wasmLibcPspSceAtracGetChannel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetInternalErrorInfo(p0, p1)")
private external fun wasmLibcPspSceAtracGetInternalErrorInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAtracGetLoopStatus(p0, p1, p2)")
private external fun wasmLibcPspSceAtracGetLoopStatus(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceAtracGetNextDecodePosition(p0, p1)")
private external fun wasmLibcPspSceAtracGetNextDecodePosition(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAtracGetSecondBufferInfo(p0, p1, p2)")
private external fun wasmLibcPspSceAtracGetSecondBufferInfo(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceAtracGetSoundSample(p0, p1, p2, p3)")
private external fun wasmLibcPspSceAtracGetSoundSample(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceAtracResetPlayPosition(p0, p1, p2, p3)")
private external fun wasmLibcPspSceAtracResetPlayPosition(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAtracSetData(p0, p1, p2)")
private external fun wasmLibcPspSceAtracSetData(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceAtracSetHalfwayBuffer(p0, p1, p2, p3)")
private external fun wasmLibcPspSceAtracSetHalfwayBuffer(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAtracSetHalfwayBufferAndGetID(p0, p1, p2)")
private external fun wasmLibcPspSceAtracSetHalfwayBufferAndGetID(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceAtracSetSecondBuffer(p0, p1, p2)")
private external fun wasmLibcPspSceAtracSetSecondBuffer(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceCtrlSetSamplingCycle(p0)")
private external fun wasmLibcPspSceCtrlSetSamplingCycle(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceCtrlGetSamplingCycle(p0)")
private external fun wasmLibcPspSceCtrlGetSamplingCycle(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceCtrlSetSamplingMode(p0)")
private external fun wasmLibcPspSceCtrlSetSamplingMode(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceCtrlGetSamplingMode(p0)")
private external fun wasmLibcPspSceCtrlGetSamplingMode(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceCtrlPeekBufferPositive(p0, p1)")
private external fun wasmLibcPspSceCtrlPeekBufferPositive(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceCtrlPeekBufferNegative(p0, p1)")
private external fun wasmLibcPspSceCtrlPeekBufferNegative(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceCtrlReadBufferPositive(p0, p1)")
private external fun wasmLibcPspSceCtrlReadBufferPositive(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceCtrlReadBufferNegative(p0, p1)")
private external fun wasmLibcPspSceCtrlReadBufferNegative(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceCtrlPeekLatch(p0)")
private external fun wasmLibcPspSceCtrlPeekLatch(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceCtrlReadLatch(p0)")
private external fun wasmLibcPspSceCtrlReadLatch(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceCtrlSetIdleCancelThreshold(p0, p1)")
private external fun wasmLibcPspSceCtrlSetIdleCancelThreshold(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceCtrlGetIdleCancelThreshold(p0, p1)")
private external fun wasmLibcPspSceCtrlGetIdleCancelThreshold(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceDisplaySetMode(p0, p1, p2)")
private external fun wasmLibcPspSceDisplaySetMode(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceDisplayGetMode(p0, p1, p2)")
private external fun wasmLibcPspSceDisplayGetMode(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceDisplaySetFrameBuf(p0, p1, p2, p3)")
private external fun wasmLibcPspSceDisplaySetFrameBuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceDisplayGetFrameBuf(p0, p1, p2, p3)")
private external fun wasmLibcPspSceDisplayGetFrameBuf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon) => addon.libcPspSceDisplayGetVcount()")
private external fun wasmLibcPspSceDisplayGetVcount(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayWaitVblank()")
private external fun wasmLibcPspSceDisplayWaitVblank(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayWaitVblankCB()")
private external fun wasmLibcPspSceDisplayWaitVblankCB(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayWaitVblankStart()")
private external fun wasmLibcPspSceDisplayWaitVblankStart(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayWaitVblankStartCB()")
private external fun wasmLibcPspSceDisplayWaitVblankStartCB(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayGetAccumulatedHcount()")
private external fun wasmLibcPspSceDisplayGetAccumulatedHcount(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayGetCurrentHcount()")
private external fun wasmLibcPspSceDisplayGetCurrentHcount(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayGetFramePerSec()")
private external fun wasmLibcPspSceDisplayGetFramePerSec(addon: JsAny?): Double

@JsFun("(addon) => addon.libcPspSceDisplayIsForeground()")
private external fun wasmLibcPspSceDisplayIsForeground(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceDisplayIsVblank()")
private external fun wasmLibcPspSceDisplayIsVblank(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceGeEdramGetSize()")
private external fun wasmLibcPspSceGeEdramGetSize(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceGeEdramGetAddr()")
private external fun wasmLibcPspSceGeEdramGetAddr(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcPspSceGeEdramSetAddrTranslation(p0)")
private external fun wasmLibcPspSceGeEdramSetAddrTranslation(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceGeGetCmd(p0)")
private external fun wasmLibcPspSceGeGetCmd(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceGeGetMtx(p0, p1)")
private external fun wasmLibcPspSceGeGetMtx(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceGeGetStack(p0, p1)")
private external fun wasmLibcPspSceGeGetStack(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceGeSaveContext(p0)")
private external fun wasmLibcPspSceGeSaveContext(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceGeRestoreContext(p0)")
private external fun wasmLibcPspSceGeRestoreContext(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGeListEnQueue(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGeListEnQueue(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGeListEnQueueHead(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGeListEnQueueHead(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceGeListDeQueue(p0)")
private external fun wasmLibcPspSceGeListDeQueue(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceGeListUpdateStallAddr(p0, p1)")
private external fun wasmLibcPspSceGeListUpdateStallAddr(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceGeListSync(p0, p1)")
private external fun wasmLibcPspSceGeListSync(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceGeDrawSync(p0)")
private external fun wasmLibcPspSceGeDrawSync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceGeBreak(p0, p1)")
private external fun wasmLibcPspSceGeBreak(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcPspSceGeContinue()")
private external fun wasmLibcPspSceGeContinue(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceGeSetCallback(p0)")
private external fun wasmLibcPspSceGeSetCallback(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceGeUnsetCallback(p0)")
private external fun wasmLibcPspSceGeUnsetCallback(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelExitGame()")
private external fun wasmLibcPspSceKernelExitGame(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcPspSceKernelRegisterExitCallback(p0)")
private external fun wasmLibcPspSceKernelRegisterExitCallback(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelLoadExec(p0, p1)")
private external fun wasmLibcPspSceKernelLoadExec(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelAllocPartitionMemory(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelAllocPartitionMemory(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetBlockHeadAddr(p0)")
private external fun wasmLibcPspSceKernelGetBlockHeadAddr(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcPspSceKernelFreePartitionMemory(p0)")
private external fun wasmLibcPspSceKernelFreePartitionMemory(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelTotalFreeMemSize()")
private external fun wasmLibcPspSceKernelTotalFreeMemSize(addon: JsAny?): String

@JsFun("(addon) => addon.libcPspSceKernelMaxFreeMemSize()")
private external fun wasmLibcPspSceKernelMaxFreeMemSize(addon: JsAny?): String

@JsFun("(addon) => addon.libcPspSceKernelDevkitVersion()")
private external fun wasmLibcPspSceKernelDevkitVersion(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelSetCompiledSdkVersion(p0)")
private external fun wasmLibcPspSceKernelSetCompiledSdkVersion(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelGetCompiledSdkVersion()")
private external fun wasmLibcPspSceKernelGetCompiledSdkVersion(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelLibcTime(p0)")
private external fun wasmLibcPspSceKernelLibcTime(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceKernelLibcClock()")
private external fun wasmLibcPspSceKernelLibcClock(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelLibcGettimeofday(p0, p1)")
private external fun wasmLibcPspSceKernelLibcGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcPspSceKernelDcacheWritebackAll()")
private external fun wasmLibcPspSceKernelDcacheWritebackAll(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceKernelDcacheWritebackInvalidateAll()")
private external fun wasmLibcPspSceKernelDcacheWritebackInvalidateAll(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelDcacheWritebackRange(p0, p1)")
private external fun wasmLibcPspSceKernelDcacheWritebackRange(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelDcacheWritebackInvalidateRange(p0, p1)")
private external fun wasmLibcPspSceKernelDcacheWritebackInvalidateRange(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelDcacheInvalidateRange(p0, p1)")
private external fun wasmLibcPspSceKernelDcacheInvalidateRange(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon) => addon.libcPspSceKernelIcacheInvalidateAll()")
private external fun wasmLibcPspSceKernelIcacheInvalidateAll(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelIcacheInvalidateRange(p0, p1)")
private external fun wasmLibcPspSceKernelIcacheInvalidateRange(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelUtilsMt19937Init(p0, p1)")
private external fun wasmLibcPspSceKernelUtilsMt19937Init(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelUtilsMt19937UInt(p0)")
private external fun wasmLibcPspSceKernelUtilsMt19937UInt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelUtilsMd5Digest(p0, p1, p2)")
private external fun wasmLibcPspSceKernelUtilsMd5Digest(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelUtilsMd5BlockInit(p0)")
private external fun wasmLibcPspSceKernelUtilsMd5BlockInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelUtilsMd5BlockUpdate(p0, p1, p2)")
private external fun wasmLibcPspSceKernelUtilsMd5BlockUpdate(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelUtilsMd5BlockResult(p0, p1)")
private external fun wasmLibcPspSceKernelUtilsMd5BlockResult(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelUtilsSha1Digest(p0, p1, p2)")
private external fun wasmLibcPspSceKernelUtilsSha1Digest(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelUtilsSha1BlockInit(p0)")
private external fun wasmLibcPspSceKernelUtilsSha1BlockInit(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelUtilsSha1BlockUpdate(p0, p1, p2)")
private external fun wasmLibcPspSceKernelUtilsSha1BlockUpdate(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelUtilsSha1BlockResult(p0, p1)")
private external fun wasmLibcPspSceKernelUtilsSha1BlockResult(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelRegisterSubIntrHandler(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelRegisterSubIntrHandler(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReleaseSubIntrHandler(p0, p1)")
private external fun wasmLibcPspSceKernelReleaseSubIntrHandler(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelEnableSubIntr(p0, p1)")
private external fun wasmLibcPspSceKernelEnableSubIntr(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelDisableSubIntr(p0, p1)")
private external fun wasmLibcPspSceKernelDisableSubIntr(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspQueryIntrHandlerInfo(p0, p1, p2)")
private external fun wasmLibcPspQueryIntrHandlerInfo(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcPspSceKernelCpuSuspendIntr()")
private external fun wasmLibcPspSceKernelCpuSuspendIntr(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelCpuResumeIntr(p0)")
private external fun wasmLibcPspSceKernelCpuResumeIntr(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceKernelCpuResumeIntrWithSync(p0)")
private external fun wasmLibcPspSceKernelCpuResumeIntrWithSync(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceKernelIsCpuIntrSuspended(p0)")
private external fun wasmLibcPspSceKernelIsCpuIntrSuspended(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelIsCpuIntrEnable()")
private external fun wasmLibcPspSceKernelIsCpuIntrEnable(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelLoadModule(p0, p1, p2)")
private external fun wasmLibcPspSceKernelLoadModule(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelLoadModuleMs(p0, p1, p2)")
private external fun wasmLibcPspSceKernelLoadModuleMs(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelLoadModuleByID(p0, p1, p2)")
private external fun wasmLibcPspSceKernelLoadModuleByID(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelLoadModuleBufferUsbWlan(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelLoadModuleBufferUsbWlan(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelStartModule(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelStartModule(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelStopModule(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelStopModule(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelUnloadModule(p0)")
private external fun wasmLibcPspSceKernelUnloadModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelSelfStopUnloadModule(p0, p1, p2)")
private external fun wasmLibcPspSceKernelSelfStopUnloadModule(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelStopUnloadSelfModule(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelStopUnloadSelfModule(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelQueryModuleInfo(p0, p1)")
private external fun wasmLibcPspSceKernelQueryModuleInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelGetModuleIdList(p0, p1, p2)")
private external fun wasmLibcPspSceKernelGetModuleIdList(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelVolatileMemLock(p0, p1, p2)")
private external fun wasmLibcPspSceKernelVolatileMemLock(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelVolatileMemTryLock(p0, p1, p2)")
private external fun wasmLibcPspSceKernelVolatileMemTryLock(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelVolatileMemUnlock(p0)")
private external fun wasmLibcPspSceKernelVolatileMemUnlock(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelStdin()")
private external fun wasmLibcPspSceKernelStdin(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceKernelStdout()")
private external fun wasmLibcPspSceKernelStdout(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceKernelStderr()")
private external fun wasmLibcPspSceKernelStderr(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetThreadmanIdType(p0)")
private external fun wasmLibcPspSceKernelGetThreadmanIdType(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceKernelCreateThread(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceKernelCreateThread(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteThread(p0)")
private external fun wasmLibcPspSceKernelDeleteThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelStartThread(p0, p1, p2)")
private external fun wasmLibcPspSceKernelStartThread(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelExitThread(p0)")
private external fun wasmLibcPspSceKernelExitThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelExitDeleteThread(p0)")
private external fun wasmLibcPspSceKernelExitDeleteThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelTerminateThread(p0)")
private external fun wasmLibcPspSceKernelTerminateThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelTerminateDeleteThread(p0)")
private external fun wasmLibcPspSceKernelTerminateDeleteThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelSuspendDispatchThread()")
private external fun wasmLibcPspSceKernelSuspendDispatchThread(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelResumeDispatchThread(p0)")
private external fun wasmLibcPspSceKernelResumeDispatchThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelSleepThread()")
private external fun wasmLibcPspSceKernelSleepThread(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceKernelSleepThreadCB()")
private external fun wasmLibcPspSceKernelSleepThreadCB(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelWakeupThread(p0)")
private external fun wasmLibcPspSceKernelWakeupThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelCancelWakeupThread(p0)")
private external fun wasmLibcPspSceKernelCancelWakeupThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelSuspendThread(p0)")
private external fun wasmLibcPspSceKernelSuspendThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelResumeThread(p0)")
private external fun wasmLibcPspSceKernelResumeThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelWaitThreadEnd(p0, p1)")
private external fun wasmLibcPspSceKernelWaitThreadEnd(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelWaitThreadEndCB(p0, p1)")
private external fun wasmLibcPspSceKernelWaitThreadEndCB(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDelayThread(p0)")
private external fun wasmLibcPspSceKernelDelayThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDelayThreadCB(p0)")
private external fun wasmLibcPspSceKernelDelayThreadCB(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDelaySysClockThread(p0)")
private external fun wasmLibcPspSceKernelDelaySysClockThread(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDelaySysClockThreadCB(p0)")
private external fun wasmLibcPspSceKernelDelaySysClockThreadCB(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelChangeCurrentThreadAttr(p0, p1)")
private external fun wasmLibcPspSceKernelChangeCurrentThreadAttr(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelChangeThreadPriority(p0, p1)")
private external fun wasmLibcPspSceKernelChangeThreadPriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelRotateThreadReadyQueue(p0)")
private external fun wasmLibcPspSceKernelRotateThreadReadyQueue(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelReleaseWaitThread(p0)")
private external fun wasmLibcPspSceKernelReleaseWaitThread(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelGetThreadId()")
private external fun wasmLibcPspSceKernelGetThreadId(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceKernelGetThreadCurrentPriority()")
private external fun wasmLibcPspSceKernelGetThreadCurrentPriority(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetThreadExitStatus(p0)")
private external fun wasmLibcPspSceKernelGetThreadExitStatus(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelCheckThreadStack()")
private external fun wasmLibcPspSceKernelCheckThreadStack(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetThreadStackFreeSize(p0)")
private external fun wasmLibcPspSceKernelGetThreadStackFreeSize(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferThreadStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferThreadStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferThreadRunStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferThreadRunStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelCreateSema(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelCreateSema(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteSema(p0)")
private external fun wasmLibcPspSceKernelDeleteSema(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelSignalSema(p0, p1)")
private external fun wasmLibcPspSceKernelSignalSema(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelWaitSema(p0, p1, p2)")
private external fun wasmLibcPspSceKernelWaitSema(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelWaitSemaCB(p0, p1, p2)")
private external fun wasmLibcPspSceKernelWaitSemaCB(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelPollSema(p0, p1)")
private external fun wasmLibcPspSceKernelPollSema(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferSemaStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferSemaStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelCreateEventFlag(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelCreateEventFlag(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelSetEventFlag(p0, p1)")
private external fun wasmLibcPspSceKernelSetEventFlag(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelClearEventFlag(p0, p1)")
private external fun wasmLibcPspSceKernelClearEventFlag(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelPollEventFlag(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelPollEventFlag(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelWaitEventFlag(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelWaitEventFlag(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelWaitEventFlagCB(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelWaitEventFlagCB(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteEventFlag(p0)")
private external fun wasmLibcPspSceKernelDeleteEventFlag(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferEventFlagStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferEventFlagStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelCreateMbx(p0, p1, p2)")
private external fun wasmLibcPspSceKernelCreateMbx(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteMbx(p0)")
private external fun wasmLibcPspSceKernelDeleteMbx(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelSendMbx(p0, p1)")
private external fun wasmLibcPspSceKernelSendMbx(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelReceiveMbx(p0, p1, p2)")
private external fun wasmLibcPspSceKernelReceiveMbx(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelReceiveMbxCB(p0, p1, p2)")
private external fun wasmLibcPspSceKernelReceiveMbxCB(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelPollMbx(p0, p1)")
private external fun wasmLibcPspSceKernelPollMbx(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelCancelReceiveMbx(p0, p1)")
private external fun wasmLibcPspSceKernelCancelReceiveMbx(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferMbxStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferMbxStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelSetAlarm(p0, p1, p2)")
private external fun wasmLibcPspSceKernelSetAlarm(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelSetSysClockAlarm(p0, p1, p2)")
private external fun wasmLibcPspSceKernelSetSysClockAlarm(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelCancelAlarm(p0)")
private external fun wasmLibcPspSceKernelCancelAlarm(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferAlarmStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferAlarmStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelCreateCallback(p0, p1, p2)")
private external fun wasmLibcPspSceKernelCreateCallback(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferCallbackStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferCallbackStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteCallback(p0)")
private external fun wasmLibcPspSceKernelDeleteCallback(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelNotifyCallback(p0, p1)")
private external fun wasmLibcPspSceKernelNotifyCallback(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelCancelCallback(p0)")
private external fun wasmLibcPspSceKernelCancelCallback(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetCallbackCount(p0)")
private external fun wasmLibcPspSceKernelGetCallbackCount(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceKernelCheckCallback()")
private external fun wasmLibcPspSceKernelCheckCallback(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelGetThreadmanIdList(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelGetThreadmanIdList(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelReferSystemStatus(p0)")
private external fun wasmLibcPspSceKernelReferSystemStatus(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelCreateMsgPipe(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelCreateMsgPipe(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteMsgPipe(p0)")
private external fun wasmLibcPspSceKernelDeleteMsgPipe(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceKernelSendMsgPipe(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceKernelSendMsgPipe(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceKernelSendMsgPipeCB(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceKernelSendMsgPipeCB(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelTrySendMsgPipe(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelTrySendMsgPipe(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceKernelReceiveMsgPipe(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceKernelReceiveMsgPipe(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceKernelReceiveMsgPipeCB(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceKernelReceiveMsgPipeCB(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelTryReceiveMsgPipe(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelTryReceiveMsgPipe(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelCancelMsgPipe(p0, p1, p2)")
private external fun wasmLibcPspSceKernelCancelMsgPipe(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferMsgPipeStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferMsgPipeStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelCreateVpl(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelCreateVpl(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteVpl(p0)")
private external fun wasmLibcPspSceKernelDeleteVpl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelAllocateVpl(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelAllocateVpl(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelAllocateVplCB(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelAllocateVplCB(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelTryAllocateVpl(p0, p1, p2)")
private external fun wasmLibcPspSceKernelTryAllocateVpl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelFreeVpl(p0, p1)")
private external fun wasmLibcPspSceKernelFreeVpl(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelCancelVpl(p0, p1)")
private external fun wasmLibcPspSceKernelCancelVpl(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferVplStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferVplStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceKernelCreateFpl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceKernelCreateFpl(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int, p4: Int, p5: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteFpl(p0)")
private external fun wasmLibcPspSceKernelDeleteFpl(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelAllocateFpl(p0, p1, p2)")
private external fun wasmLibcPspSceKernelAllocateFpl(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelAllocateFplCB(p0, p1, p2)")
private external fun wasmLibcPspSceKernelAllocateFplCB(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelTryAllocateFpl(p0, p1)")
private external fun wasmLibcPspSceKernelTryAllocateFpl(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelFreeFpl(p0, p1)")
private external fun wasmLibcPspSceKernelFreeFpl(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelCancelFpl(p0, p1)")
private external fun wasmLibcPspSceKernelCancelFpl(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferFplStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferFplStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelUSec2SysClock(p0, p1)")
private external fun wasmLibcPspSceKernelUSec2SysClock(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelUSec2SysClockWide(p0)")
private external fun wasmLibcPspSceKernelUSec2SysClockWide(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelSysClock2USec(p0, p1, p2)")
private external fun wasmLibcPspSceKernelSysClock2USec(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceKernelSysClock2USecWide(p0, p1, p2)")
private external fun wasmLibcPspSceKernelSysClock2USecWide(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetSystemTime(p0)")
private external fun wasmLibcPspSceKernelGetSystemTime(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceKernelGetSystemTimeWide()")
private external fun wasmLibcPspSceKernelGetSystemTimeWide(addon: JsAny?): String

@JsFun("(addon) => addon.libcPspSceKernelGetSystemTimeLow()")
private external fun wasmLibcPspSceKernelGetSystemTimeLow(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelCreateVTimer(p0, p1)")
private external fun wasmLibcPspSceKernelCreateVTimer(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelDeleteVTimer(p0)")
private external fun wasmLibcPspSceKernelDeleteVTimer(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelGetVTimerBase(p0, p1)")
private external fun wasmLibcPspSceKernelGetVTimerBase(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetVTimerBaseWide(p0)")
private external fun wasmLibcPspSceKernelGetVTimerBaseWide(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelGetVTimerTime(p0, p1)")
private external fun wasmLibcPspSceKernelGetVTimerTime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelGetVTimerTimeWide(p0)")
private external fun wasmLibcPspSceKernelGetVTimerTimeWide(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelSetVTimerTime(p0, p1)")
private external fun wasmLibcPspSceKernelSetVTimerTime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelSetVTimerTimeWide(p0, p1)")
private external fun wasmLibcPspSceKernelSetVTimerTimeWide(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0) => addon.libcPspSceKernelStartVTimer(p0)")
private external fun wasmLibcPspSceKernelStartVTimer(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelStopVTimer(p0)")
private external fun wasmLibcPspSceKernelStopVTimer(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelSetVTimerHandler(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelSetVTimerHandler(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceKernelSetVTimerHandlerWide(p0, p1, p2, p3)")
private external fun wasmLibcPspSceKernelSetVTimerHandlerWide(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelCancelVTimerHandler(p0)")
private external fun wasmLibcPspSceKernelCancelVTimerHandler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferVTimerStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferVTimerStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceKernelRegisterThreadEventHandler(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceKernelRegisterThreadEventHandler(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcPspSceKernelReleaseThreadEventHandler(p0)")
private external fun wasmLibcPspSceKernelReleaseThreadEventHandler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceKernelReferThreadEventHandlerStatus(p0, p1)")
private external fun wasmLibcPspSceKernelReferThreadEventHandlerStatus(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcPspSceKernelReferThreadProfiler()")
private external fun wasmLibcPspSceKernelReferThreadProfiler(addon: JsAny?): String

@JsFun("(addon) => addon.libcPspSceKernelReferGlobalProfiler()")
private external fun wasmLibcPspSceKernelReferGlobalProfiler(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceUsbStart(p0, p1, p2)")
private external fun wasmLibcPspSceUsbStart(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceUsbStop(p0, p1, p2)")
private external fun wasmLibcPspSceUsbStop(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbActivate(p0)")
private external fun wasmLibcPspSceUsbActivate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbDeactivate(p0)")
private external fun wasmLibcPspSceUsbDeactivate(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceUsbGetState()")
private external fun wasmLibcPspSceUsbGetState(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbGetDrvState(p0)")
private external fun wasmLibcPspSceUsbGetDrvState(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetupStill(p0)")
private external fun wasmLibcPspSceUsbCamSetupStill(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetupStillEx(p0)")
private external fun wasmLibcPspSceUsbCamSetupStillEx(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUsbCamStillInputBlocking(p0, p1)")
private external fun wasmLibcPspSceUsbCamStillInputBlocking(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUsbCamStillInput(p0, p1)")
private external fun wasmLibcPspSceUsbCamStillInput(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcPspSceUsbCamStillWaitInputEnd()")
private external fun wasmLibcPspSceUsbCamStillWaitInputEnd(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamStillPollInputEnd()")
private external fun wasmLibcPspSceUsbCamStillPollInputEnd(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamStillCancelInput()")
private external fun wasmLibcPspSceUsbCamStillCancelInput(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamStillGetInputLength()")
private external fun wasmLibcPspSceUsbCamStillGetInputLength(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceUsbCamSetupVideo(p0, p1, p2)")
private external fun wasmLibcPspSceUsbCamSetupVideo(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceUsbCamSetupVideoEx(p0, p1, p2)")
private external fun wasmLibcPspSceUsbCamSetupVideoEx(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcPspSceUsbCamStartVideo()")
private external fun wasmLibcPspSceUsbCamStartVideo(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamStopVideo()")
private external fun wasmLibcPspSceUsbCamStopVideo(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUsbCamReadVideoFrameBlocking(p0, p1)")
private external fun wasmLibcPspSceUsbCamReadVideoFrameBlocking(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUsbCamReadVideoFrame(p0, p1)")
private external fun wasmLibcPspSceUsbCamReadVideoFrame(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcPspSceUsbCamWaitReadVideoFrameEnd()")
private external fun wasmLibcPspSceUsbCamWaitReadVideoFrameEnd(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamPollReadVideoFrameEnd()")
private external fun wasmLibcPspSceUsbCamPollReadVideoFrameEnd(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamGetReadVideoFrameSize()")
private external fun wasmLibcPspSceUsbCamGetReadVideoFrameSize(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetSaturation(p0)")
private external fun wasmLibcPspSceUsbCamSetSaturation(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetBrightness(p0)")
private external fun wasmLibcPspSceUsbCamSetBrightness(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetContrast(p0)")
private external fun wasmLibcPspSceUsbCamSetContrast(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetSharpness(p0)")
private external fun wasmLibcPspSceUsbCamSetSharpness(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetImageEffectMode(p0)")
private external fun wasmLibcPspSceUsbCamSetImageEffectMode(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetEvLevel(p0)")
private external fun wasmLibcPspSceUsbCamSetEvLevel(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetReverseMode(p0)")
private external fun wasmLibcPspSceUsbCamSetReverseMode(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamSetZoom(p0)")
private external fun wasmLibcPspSceUsbCamSetZoom(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetSaturation(p0)")
private external fun wasmLibcPspSceUsbCamGetSaturation(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetBrightness(p0)")
private external fun wasmLibcPspSceUsbCamGetBrightness(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetContrast(p0)")
private external fun wasmLibcPspSceUsbCamGetContrast(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetSharpness(p0)")
private external fun wasmLibcPspSceUsbCamGetSharpness(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetImageEffectMode(p0)")
private external fun wasmLibcPspSceUsbCamGetImageEffectMode(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetEvLevel(p0)")
private external fun wasmLibcPspSceUsbCamGetEvLevel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetReverseMode(p0)")
private external fun wasmLibcPspSceUsbCamGetReverseMode(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamGetZoom(p0)")
private external fun wasmLibcPspSceUsbCamGetZoom(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbCamAutoImageReverseSW(p0)")
private external fun wasmLibcPspSceUsbCamAutoImageReverseSW(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceUsbCamGetAutoImageReverseState()")
private external fun wasmLibcPspSceUsbCamGetAutoImageReverseState(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUsbCamGetLensDirection()")
private external fun wasmLibcPspSceUsbCamGetLensDirection(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbstorBootRegisterNotify(p0)")
private external fun wasmLibcPspSceUsbstorBootRegisterNotify(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbstorBootUnregisterNotify(p0)")
private external fun wasmLibcPspSceUsbstorBootUnregisterNotify(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUsbstorBootSetCapacity(p0)")
private external fun wasmLibcPspSceUsbstorBootSetCapacity(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspScePowerRegisterCallback(p0, p1)")
private external fun wasmLibcPspScePowerRegisterCallback(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspScePowerUnregisterCallback(p0)")
private external fun wasmLibcPspScePowerUnregisterCallback(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspScePowerIsPowerOnline()")
private external fun wasmLibcPspScePowerIsPowerOnline(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerIsBatteryExist()")
private external fun wasmLibcPspScePowerIsBatteryExist(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerIsBatteryCharging()")
private external fun wasmLibcPspScePowerIsBatteryCharging(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBatteryChargingStatus()")
private external fun wasmLibcPspScePowerGetBatteryChargingStatus(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerIsLowBattery()")
private external fun wasmLibcPspScePowerIsLowBattery(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBatteryLifePercent()")
private external fun wasmLibcPspScePowerGetBatteryLifePercent(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBatteryLifeTime()")
private external fun wasmLibcPspScePowerGetBatteryLifeTime(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBatteryTemp()")
private external fun wasmLibcPspScePowerGetBatteryTemp(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBatteryElec()")
private external fun wasmLibcPspScePowerGetBatteryElec(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBatteryVolt()")
private external fun wasmLibcPspScePowerGetBatteryVolt(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspScePowerSetCpuClockFrequency(p0)")
private external fun wasmLibcPspScePowerSetCpuClockFrequency(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspScePowerSetBusClockFrequency(p0)")
private external fun wasmLibcPspScePowerSetBusClockFrequency(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspScePowerGetCpuClockFrequency()")
private external fun wasmLibcPspScePowerGetCpuClockFrequency(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetCpuClockFrequencyInt()")
private external fun wasmLibcPspScePowerGetCpuClockFrequencyInt(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetCpuClockFrequencyFloat()")
private external fun wasmLibcPspScePowerGetCpuClockFrequencyFloat(addon: JsAny?): Double

@JsFun("(addon) => addon.libcPspScePowerGetBusClockFrequency()")
private external fun wasmLibcPspScePowerGetBusClockFrequency(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBusClockFrequencyInt()")
private external fun wasmLibcPspScePowerGetBusClockFrequencyInt(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerGetBusClockFrequencyFloat()")
private external fun wasmLibcPspScePowerGetBusClockFrequencyFloat(addon: JsAny?): Double

@JsFun("(addon, p0, p1, p2) => addon.libcPspScePowerSetClockFrequency(p0, p1, p2)")
private external fun wasmLibcPspScePowerSetClockFrequency(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspScePowerLock(p0)")
private external fun wasmLibcPspScePowerLock(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspScePowerUnlock(p0)")
private external fun wasmLibcPspScePowerUnlock(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspScePowerTick(p0)")
private external fun wasmLibcPspScePowerTick(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspScePowerGetIdleTimer()")
private external fun wasmLibcPspScePowerGetIdleTimer(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspScePowerIdleTimerEnable(p0)")
private external fun wasmLibcPspScePowerIdleTimerEnable(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspScePowerIdleTimerDisable(p0)")
private external fun wasmLibcPspScePowerIdleTimerDisable(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspScePowerRequestStandby()")
private external fun wasmLibcPspScePowerRequestStandby(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspScePowerRequestSuspend()")
private external fun wasmLibcPspScePowerRequestSuspend(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceWlanDevIsPowerOn()")
private external fun wasmLibcPspSceWlanDevIsPowerOn(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceWlanGetSwitchState()")
private external fun wasmLibcPspSceWlanGetSwitchState(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceWlanGetEtherAddr(p0)")
private external fun wasmLibcPspSceWlanGetEtherAddr(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceWlanDevAttach()")
private external fun wasmLibcPspSceWlanDevAttach(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceWlanDevDetach()")
private external fun wasmLibcPspSceWlanDevDetach(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceRtcGetTickResolution()")
private external fun wasmLibcPspSceRtcGetTickResolution(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceRtcGetCurrentTick(p0)")
private external fun wasmLibcPspSceRtcGetCurrentTick(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetCurrentClock(p0, p1)")
private external fun wasmLibcPspSceRtcGetCurrentClock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceRtcGetCurrentClockLocalTime(p0)")
private external fun wasmLibcPspSceRtcGetCurrentClockLocalTime(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcConvertUtcToLocalTime(p0, p1)")
private external fun wasmLibcPspSceRtcConvertUtcToLocalTime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcConvertLocalTimeToUTC(p0, p1)")
private external fun wasmLibcPspSceRtcConvertLocalTimeToUTC(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceRtcIsLeapYear(p0)")
private external fun wasmLibcPspSceRtcIsLeapYear(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetDaysInMonth(p0, p1)")
private external fun wasmLibcPspSceRtcGetDaysInMonth(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcGetDayOfWeek(p0, p1, p2)")
private external fun wasmLibcPspSceRtcGetDayOfWeek(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceRtcCheckValid(p0)")
private external fun wasmLibcPspSceRtcCheckValid(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcSetTick(p0, p1)")
private external fun wasmLibcPspSceRtcSetTick(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetTick(p0, p1)")
private external fun wasmLibcPspSceRtcGetTick(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcCompareTick(p0, p1)")
private external fun wasmLibcPspSceRtcCompareTick(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddTicks(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddTicks(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddMicroseconds(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddMicroseconds(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddSeconds(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddSeconds(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddMinutes(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddMinutes(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddHours(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddHours(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddDays(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddDays(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddWeeks(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddWeeks(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddMonths(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddMonths(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcTickAddYears(p0, p1, p2)")
private external fun wasmLibcPspSceRtcTickAddYears(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcSetTimeT(p0, p1)")
private external fun wasmLibcPspSceRtcSetTimeT(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetTimeT(p0, p1)")
private external fun wasmLibcPspSceRtcGetTimeT(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcSetTime64T(p0, p1)")
private external fun wasmLibcPspSceRtcSetTime64T(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetTime64T(p0, p1)")
private external fun wasmLibcPspSceRtcGetTime64T(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcSetDosTime(p0, p1)")
private external fun wasmLibcPspSceRtcSetDosTime(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetDosTime(p0, p1)")
private external fun wasmLibcPspSceRtcGetDosTime(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcSetWin32FileTime(p0, p1)")
private external fun wasmLibcPspSceRtcSetWin32FileTime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcGetWin32FileTime(p0, p1)")
private external fun wasmLibcPspSceRtcGetWin32FileTime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcParseDateTime(p0, p1)")
private external fun wasmLibcPspSceRtcParseDateTime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcFormatRFC3339(p0, p1, p2)")
private external fun wasmLibcPspSceRtcFormatRFC3339(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcFormatRFC3339LocalTime(p0, p1)")
private external fun wasmLibcPspSceRtcFormatRFC3339LocalTime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcParseRFC3339(p0, p1)")
private external fun wasmLibcPspSceRtcParseRFC3339(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRtcFormatRFC2822(p0, p1, p2)")
private external fun wasmLibcPspSceRtcFormatRFC2822(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRtcFormatRFC2822LocalTime(p0, p1)")
private external fun wasmLibcPspSceRtcFormatRFC2822LocalTime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoOpen(p0, p1, p2)")
private external fun wasmLibcPspSceIoOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoOpenAsync(p0, p1, p2)")
private external fun wasmLibcPspSceIoOpenAsync(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceIoClose(p0)")
private external fun wasmLibcPspSceIoClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceIoCloseAsync(p0)")
private external fun wasmLibcPspSceIoCloseAsync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoRead(p0, p1, p2)")
private external fun wasmLibcPspSceIoRead(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoReadAsync(p0, p1, p2)")
private external fun wasmLibcPspSceIoReadAsync(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoWrite(p0, p1, p2)")
private external fun wasmLibcPspSceIoWrite(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoWriteAsync(p0, p1, p2)")
private external fun wasmLibcPspSceIoWriteAsync(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoLseek(p0, p1, p2)")
private external fun wasmLibcPspSceIoLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoLseekAsync(p0, p1, p2)")
private external fun wasmLibcPspSceIoLseekAsync(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoLseek32(p0, p1, p2)")
private external fun wasmLibcPspSceIoLseek32(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoLseek32Async(p0, p1, p2)")
private external fun wasmLibcPspSceIoLseek32Async(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceIoRemove(p0)")
private external fun wasmLibcPspSceIoRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoMkdir(p0, p1)")
private external fun wasmLibcPspSceIoMkdir(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceIoRmdir(p0)")
private external fun wasmLibcPspSceIoRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceIoChdir(p0)")
private external fun wasmLibcPspSceIoChdir(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoRename(p0, p1)")
private external fun wasmLibcPspSceIoRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceIoDopen(p0)")
private external fun wasmLibcPspSceIoDopen(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoDread(p0, p1)")
private external fun wasmLibcPspSceIoDread(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceIoDclose(p0)")
private external fun wasmLibcPspSceIoDclose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceIoDevctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceIoDevctl(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceIoAssign(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceIoAssign(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceIoUnassign(p0)")
private external fun wasmLibcPspSceIoUnassign(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoGetstat(p0, p1)")
private external fun wasmLibcPspSceIoGetstat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoChstat(p0, p1, p2)")
private external fun wasmLibcPspSceIoChstat(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceIoIoctl(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceIoIoctl(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceIoIoctlAsync(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceIoIoctlAsync(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoSync(p0, p1)")
private external fun wasmLibcPspSceIoSync(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoWaitAsync(p0, p1)")
private external fun wasmLibcPspSceIoWaitAsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoWaitAsyncCB(p0, p1)")
private external fun wasmLibcPspSceIoWaitAsyncCB(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoPollAsync(p0, p1)")
private external fun wasmLibcPspSceIoPollAsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoGetAsyncStat(p0, p1, p2)")
private external fun wasmLibcPspSceIoGetAsyncStat(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceIoCancel(p0)")
private external fun wasmLibcPspSceIoCancel(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceIoGetDevType(p0)")
private external fun wasmLibcPspSceIoGetDevType(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceIoChangeAsyncPriority(p0, p1)")
private external fun wasmLibcPspSceIoChangeAsyncPriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceIoSetAsyncCallback(p0, p1, p2)")
private external fun wasmLibcPspSceIoSetAsyncCallback(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcPspSceJpegInitMJpeg()")
private external fun wasmLibcPspSceJpegInitMJpeg(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceJpegFinishMJpeg()")
private external fun wasmLibcPspSceJpegFinishMJpeg(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceJpegCreateMJpeg(p0, p1)")
private external fun wasmLibcPspSceJpegCreateMJpeg(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcPspSceJpegDeleteMJpeg()")
private external fun wasmLibcPspSceJpegDeleteMJpeg(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceJpegDecodeMJpeg(p0, p1, p2, p3)")
private external fun wasmLibcPspSceJpegDecodeMJpeg(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon) => addon.libcPspSceUmdCheckMedium()")
private external fun wasmLibcPspSceUmdCheckMedium(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUmdGetDiscInfo(p0)")
private external fun wasmLibcPspSceUmdGetDiscInfo(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUmdActivate(p0, p1)")
private external fun wasmLibcPspSceUmdActivate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUmdDeactivate(p0, p1)")
private external fun wasmLibcPspSceUmdDeactivate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUmdWaitDriveStat(p0)")
private external fun wasmLibcPspSceUmdWaitDriveStat(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUmdWaitDriveStatWithTimer(p0, p1)")
private external fun wasmLibcPspSceUmdWaitDriveStatWithTimer(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUmdWaitDriveStatCB(p0, p1)")
private external fun wasmLibcPspSceUmdWaitDriveStatCB(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcPspSceUmdCancelWaitDriveStat()")
private external fun wasmLibcPspSceUmdCancelWaitDriveStat(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUmdGetDriveStat()")
private external fun wasmLibcPspSceUmdGetDriveStat(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUmdGetErrorStat()")
private external fun wasmLibcPspSceUmdGetErrorStat(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUmdRegisterUMDCallBack(p0)")
private external fun wasmLibcPspSceUmdRegisterUMDCallBack(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUmdUnRegisterUMDCallBack(p0)")
private external fun wasmLibcPspSceUmdUnRegisterUMDCallBack(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceUmdReplacePermit()")
private external fun wasmLibcPspSceUmdReplacePermit(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUmdReplaceProhibit()")
private external fun wasmLibcPspSceUmdReplaceProhibit(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceMpegInit()")
private external fun wasmLibcPspSceMpegInit(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceMpegFinish()")
private external fun wasmLibcPspSceMpegFinish(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcPspSceMpegRingbufferQueryMemSize(p0)")
private external fun wasmLibcPspSceMpegRingbufferQueryMemSize(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceMpegRingbufferConstruct(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceMpegRingbufferConstruct(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcPspSceMpegRingbufferDestruct(p0)")
private external fun wasmLibcPspSceMpegRingbufferDestruct(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceMpegRingbufferAvailableSize(p0)")
private external fun wasmLibcPspSceMpegRingbufferAvailableSize(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceMpegRingbufferPut(p0, p1, p2)")
private external fun wasmLibcPspSceMpegRingbufferPut(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMpegQueryMemSize(p0)")
private external fun wasmLibcPspSceMpegQueryMemSize(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceMpegCreate(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceMpegCreate(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: Int, p5: Int, p6: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMpegDelete(p0)")
private external fun wasmLibcPspSceMpegDelete(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceMpegQueryStreamOffset(p0, p1, p2)")
private external fun wasmLibcPspSceMpegQueryStreamOffset(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceMpegQueryStreamSize(p0, p1)")
private external fun wasmLibcPspSceMpegQueryStreamSize(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceMpegRegistStream(p0, p1, p2)")
private external fun wasmLibcPspSceMpegRegistStream(addon: JsAny?, p0: String, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcPspSceMpegUnRegistStream(p0, p1)")
private external fun wasmLibcPspSceMpegUnRegistStream(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcPspSceMpegFlushAllStream(p0)")
private external fun wasmLibcPspSceMpegFlushAllStream(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceMpegMallocAvcEsBuf(p0)")
private external fun wasmLibcPspSceMpegMallocAvcEsBuf(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcPspSceMpegFreeAvcEsBuf(p0, p1)")
private external fun wasmLibcPspSceMpegFreeAvcEsBuf(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceMpegQueryAtracEsSize(p0, p1, p2)")
private external fun wasmLibcPspSceMpegQueryAtracEsSize(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceMpegInitAu(p0, p1, p2)")
private external fun wasmLibcPspSceMpegInitAu(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceMpegGetAvcAu(p0, p1, p2, p3)")
private external fun wasmLibcPspSceMpegGetAvcAu(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceMpegAvcDecodeMode(p0, p1)")
private external fun wasmLibcPspSceMpegAvcDecodeMode(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceMpegAvcDecode(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceMpegAvcDecode(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceMpegAvcDecodeStop(p0, p1, p2, p3)")
private external fun wasmLibcPspSceMpegAvcDecodeStop(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceMpegGetAtracAu(p0, p1, p2, p3)")
private external fun wasmLibcPspSceMpegGetAtracAu(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceMpegAtracDecode(p0, p1, p2, p3)")
private external fun wasmLibcPspSceMpegAtracDecode(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceMpegBaseYCrCbCopyVme(p0, p1, p2)")
private external fun wasmLibcPspSceMpegBaseYCrCbCopyVme(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMpegBaseCscInit(p0)")
private external fun wasmLibcPspSceMpegBaseCscInit(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceMpegBaseCscVme(p0, p1, p2, p3)")
private external fun wasmLibcPspSceMpegBaseCscVme(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceMpegbaseBea18f91(p0)")
private external fun wasmLibcPspSceMpegbaseBea18f91(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceHprmPeekCurrentKey(p0)")
private external fun wasmLibcPspSceHprmPeekCurrentKey(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceHprmPeekLatch(p0)")
private external fun wasmLibcPspSceHprmPeekLatch(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceHprmReadLatch(p0)")
private external fun wasmLibcPspSceHprmReadLatch(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceHprmIsHeadphoneExist()")
private external fun wasmLibcPspSceHprmIsHeadphoneExist(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceHprmIsRemoteExist()")
private external fun wasmLibcPspSceHprmIsRemoteExist(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceHprmIsMicrophoneExist()")
private external fun wasmLibcPspSceHprmIsMicrophoneExist(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceGuDepthBuffer(p0, p1)")
private external fun wasmLibcPspSceGuDepthBuffer(addon: JsAny?, p0: String, p1: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuDispBuffer(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuDispBuffer(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuDrawBuffer(p0, p1, p2)")
private external fun wasmLibcPspSceGuDrawBuffer(addon: JsAny?, p0: Int, p1: String, p2: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuDrawBufferList(p0, p1, p2)")
private external fun wasmLibcPspSceGuDrawBufferList(addon: JsAny?, p0: Int, p1: String, p2: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuDisplay(p0)")
private external fun wasmLibcPspSceGuDisplay(addon: JsAny?, p0: Boolean): Boolean

@JsFun("(addon, p0) => addon.libcPspSceGuDepthFunc(p0)")
private external fun wasmLibcPspSceGuDepthFunc(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuDepthMask(p0)")
private external fun wasmLibcPspSceGuDepthMask(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuDepthOffset(p0)")
private external fun wasmLibcPspSceGuDepthOffset(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuDepthRange(p0, p1)")
private external fun wasmLibcPspSceGuDepthRange(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuFog(p0, p1, p2)")
private external fun wasmLibcPspSceGuFog(addon: JsAny?, p0: Double, p1: Double, p2: Int)

@JsFun("(addon) => addon.libcPspSceGuInit()")
private external fun wasmLibcPspSceGuInit(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceGuTerm()")
private external fun wasmLibcPspSceGuTerm(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcPspSceGuBreak(p0)")
private external fun wasmLibcPspSceGuBreak(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcPspSceGuContinue()")
private external fun wasmLibcPspSceGuContinue(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSetCallback(p0, p1)")
private external fun wasmLibcPspSceGuSetCallback(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSignal(p0, p1)")
private external fun wasmLibcPspSceGuSignal(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSendCommandf(p0, p1)")
private external fun wasmLibcPspSceGuSendCommandf(addon: JsAny?, p0: Int, p1: Double)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSendCommandi(p0, p1)")
private external fun wasmLibcPspSceGuSendCommandi(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuGetMemory(p0)")
private external fun wasmLibcPspSceGuGetMemory(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcPspSceGuStart(p0, p1)")
private external fun wasmLibcPspSceGuStart(addon: JsAny?, p0: Int, p1: String)

@JsFun("(addon) => addon.libcPspSceGuFinish()")
private external fun wasmLibcPspSceGuFinish(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceGuFinishId(p0)")
private external fun wasmLibcPspSceGuFinishId(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceGuCallList(p0)")
private external fun wasmLibcPspSceGuCallList(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceGuCallMode(p0)")
private external fun wasmLibcPspSceGuCallMode(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcPspSceGuCheckList()")
private external fun wasmLibcPspSceGuCheckList(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuSendList(p0, p1, p2)")
private external fun wasmLibcPspSceGuSendList(addon: JsAny?, p0: Int, p1: String, p2: String)

@JsFun("(addon) => addon.libcPspSceGuSwapBuffers()")
private external fun wasmLibcPspSceGuSwapBuffers(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSync(p0, p1)")
private external fun wasmLibcPspSceGuSync(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceGuDrawArray(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceGuDrawArray(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuBeginObject(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuBeginObject(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String)

@JsFun("(addon) => addon.libcPspSceGuEndObject()")
private external fun wasmLibcPspSceGuEndObject(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSetStatus(p0, p1)")
private external fun wasmLibcPspSceGuSetStatus(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuGetStatus(p0)")
private external fun wasmLibcPspSceGuGetStatus(addon: JsAny?, p0: Int): Boolean

@JsFun("(addon, p0) => addon.libcPspSceGuSetAllStatus(p0)")
private external fun wasmLibcPspSceGuSetAllStatus(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcPspSceGuGetAllStatus()")
private external fun wasmLibcPspSceGuGetAllStatus(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceGuEnable(p0)")
private external fun wasmLibcPspSceGuEnable(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuDisable(p0)")
private external fun wasmLibcPspSceGuDisable(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuLight(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuLight(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuLightAtt(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuLightAtt(addon: JsAny?, p0: Int, p1: Double, p2: Double, p3: Double)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuLightColor(p0, p1, p2)")
private external fun wasmLibcPspSceGuLightColor(addon: JsAny?, p0: Int, p1: Int, p2: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuLightMode(p0)")
private external fun wasmLibcPspSceGuLightMode(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuLightSpot(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuLightSpot(addon: JsAny?, p0: Int, p1: String, p2: Double, p3: Double)

@JsFun("(addon, p0) => addon.libcPspSceGuClear(p0)")
private external fun wasmLibcPspSceGuClear(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuClearColor(p0)")
private external fun wasmLibcPspSceGuClearColor(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuClearDepth(p0)")
private external fun wasmLibcPspSceGuClearDepth(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuClearStencil(p0)")
private external fun wasmLibcPspSceGuClearStencil(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuPixelMask(p0)")
private external fun wasmLibcPspSceGuPixelMask(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuColor(p0)")
private external fun wasmLibcPspSceGuColor(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuColorFunc(p0, p1, p2)")
private external fun wasmLibcPspSceGuColorFunc(addon: JsAny?, p0: Int, p1: Int, p2: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuColorMaterial(p0)")
private external fun wasmLibcPspSceGuColorMaterial(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuAlphaFunc(p0, p1, p2)")
private external fun wasmLibcPspSceGuAlphaFunc(addon: JsAny?, p0: Int, p1: Int, p2: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuAmbient(p0)")
private external fun wasmLibcPspSceGuAmbient(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuAmbientColor(p0)")
private external fun wasmLibcPspSceGuAmbientColor(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceGuBlendFunc(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceGuBlendFunc(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuMaterial(p0, p1)")
private external fun wasmLibcPspSceGuMaterial(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuModelColor(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuModelColor(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuStencilFunc(p0, p1, p2)")
private external fun wasmLibcPspSceGuStencilFunc(addon: JsAny?, p0: Int, p1: Int, p2: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuStencilOp(p0, p1, p2)")
private external fun wasmLibcPspSceGuStencilOp(addon: JsAny?, p0: Int, p1: Int, p2: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuSpecular(p0)")
private external fun wasmLibcPspSceGuSpecular(addon: JsAny?, p0: Double)

@JsFun("(addon, p0) => addon.libcPspSceGuFrontFace(p0)")
private external fun wasmLibcPspSceGuFrontFace(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuLogicalOp(p0)")
private external fun wasmLibcPspSceGuLogicalOp(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuSetDither(p0)")
private external fun wasmLibcPspSceGuSetDither(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceGuShadeModel(p0)")
private external fun wasmLibcPspSceGuShadeModel(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10) => addon.libcPspSceGuCopyImage(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10)")
private external fun wasmLibcPspSceGuCopyImage(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: String, p7: Int, p8: Int, p9: Int, p10: String)

@JsFun("(addon, p0) => addon.libcPspSceGuTexEnvColor(p0)")
private external fun wasmLibcPspSceGuTexEnvColor(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuTexFilter(p0, p1)")
private external fun wasmLibcPspSceGuTexFilter(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon) => addon.libcPspSceGuTexFlush()")
private external fun wasmLibcPspSceGuTexFlush(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuTexFunc(p0, p1)")
private external fun wasmLibcPspSceGuTexFunc(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceGuTexImage(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceGuTexImage(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuTexLevelMode(p0, p1)")
private external fun wasmLibcPspSceGuTexLevelMode(addon: JsAny?, p0: Int, p1: Double)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGuTexMapMode(p0, p1, p2)")
private external fun wasmLibcPspSceGuTexMapMode(addon: JsAny?, p0: Int, p1: Int, p2: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuTexMode(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuTexMode(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuTexOffset(p0, p1)")
private external fun wasmLibcPspSceGuTexOffset(addon: JsAny?, p0: Double, p1: Double)

@JsFun("(addon, p0) => addon.libcPspSceGuTexProjMapMode(p0)")
private external fun wasmLibcPspSceGuTexProjMapMode(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuTexScale(p0, p1)")
private external fun wasmLibcPspSceGuTexScale(addon: JsAny?, p0: Double, p1: Double)

@JsFun("(addon, p0) => addon.libcPspSceGuTexSlope(p0)")
private external fun wasmLibcPspSceGuTexSlope(addon: JsAny?, p0: Double)

@JsFun("(addon) => addon.libcPspSceGuTexSync()")
private external fun wasmLibcPspSceGuTexSync(addon: JsAny?)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuTexWrap(p0, p1)")
private external fun wasmLibcPspSceGuTexWrap(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuClutLoad(p0, p1)")
private external fun wasmLibcPspSceGuClutLoad(addon: JsAny?, p0: Int, p1: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuClutMode(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuClutMode(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuOffset(p0, p1)")
private external fun wasmLibcPspSceGuOffset(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuScissor(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuScissor(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGuViewport(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGuViewport(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceGuDrawBezier(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceGuDrawBezier(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuPatchDivide(p0, p1)")
private external fun wasmLibcPspSceGuPatchDivide(addon: JsAny?, p0: Int, p1: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuPatchFrontFace(p0)")
private external fun wasmLibcPspSceGuPatchFrontFace(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGuPatchPrim(p0)")
private external fun wasmLibcPspSceGuPatchPrim(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceGuDrawSpline(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceGuDrawSpline(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: String, p6: String)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuSetMatrix(p0, p1)")
private external fun wasmLibcPspSceGuSetMatrix(addon: JsAny?, p0: Int, p1: String)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuBoneMatrix(p0, p1)")
private external fun wasmLibcPspSceGuBoneMatrix(addon: JsAny?, p0: Int, p1: String)

@JsFun("(addon, p0, p1) => addon.libcPspSceGuMorphWeight(p0, p1)")
private external fun wasmLibcPspSceGuMorphWeight(addon: JsAny?, p0: Int, p1: Double)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceGuDrawArrayN(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceGuDrawArrayN(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceGumDrawArray(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceGumDrawArray(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceGumDrawArrayN(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceGumDrawArrayN(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: String, p5: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceGumDrawBezier(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceGumDrawBezier(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceGumDrawSpline(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceGumDrawSpline(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: String, p6: String)

@JsFun("(addon) => addon.libcPspSceGumFastInverse()")
private external fun wasmLibcPspSceGumFastInverse(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceGumFullInverse()")
private external fun wasmLibcPspSceGumFullInverse(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceGumLoadIdentity()")
private external fun wasmLibcPspSceGumLoadIdentity(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcPspSceGumLoadMatrix(p0)")
private external fun wasmLibcPspSceGumLoadMatrix(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceGumLookAt(p0, p1, p2)")
private external fun wasmLibcPspSceGumLookAt(addon: JsAny?, p0: String, p1: String, p2: String)

@JsFun("(addon, p0) => addon.libcPspSceGumMatrixMode(p0)")
private external fun wasmLibcPspSceGumMatrixMode(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceGumMultMatrix(p0)")
private external fun wasmLibcPspSceGumMultMatrix(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceGumOrtho(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceGumOrtho(addon: JsAny?, p0: Double, p1: Double, p2: Double, p3: Double, p4: Double, p5: Double)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceGumPerspective(p0, p1, p2, p3)")
private external fun wasmLibcPspSceGumPerspective(addon: JsAny?, p0: Double, p1: Double, p2: Double, p3: Double)

@JsFun("(addon) => addon.libcPspSceGumPopMatrix()")
private external fun wasmLibcPspSceGumPopMatrix(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceGumPushMatrix()")
private external fun wasmLibcPspSceGumPushMatrix(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcPspSceGumRotateX(p0)")
private external fun wasmLibcPspSceGumRotateX(addon: JsAny?, p0: Double)

@JsFun("(addon, p0) => addon.libcPspSceGumRotateY(p0)")
private external fun wasmLibcPspSceGumRotateY(addon: JsAny?, p0: Double)

@JsFun("(addon, p0) => addon.libcPspSceGumRotateZ(p0)")
private external fun wasmLibcPspSceGumRotateZ(addon: JsAny?, p0: Double)

@JsFun("(addon, p0) => addon.libcPspSceGumRotateXYZ(p0)")
private external fun wasmLibcPspSceGumRotateXYZ(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceGumRotateZYX(p0)")
private external fun wasmLibcPspSceGumRotateZYX(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceGumScale(p0)")
private external fun wasmLibcPspSceGumScale(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceGumStoreMatrix(p0)")
private external fun wasmLibcPspSceGumStoreMatrix(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcPspSceGumTranslate(p0)")
private external fun wasmLibcPspSceGumTranslate(addon: JsAny?, p0: String)

@JsFun("(addon) => addon.libcPspSceGumUpdateMatrix()")
private external fun wasmLibcPspSceGumUpdateMatrix(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcPspSceMp3ReserveMp3Handle(p0)")
private external fun wasmLibcPspSceMp3ReserveMp3Handle(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3ReleaseMp3Handle(p0)")
private external fun wasmLibcPspSceMp3ReleaseMp3Handle(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceMp3InitResource()")
private external fun wasmLibcPspSceMp3InitResource(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceMp3TermResource()")
private external fun wasmLibcPspSceMp3TermResource(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3Init(p0)")
private external fun wasmLibcPspSceMp3Init(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceMp3Decode(p0, p1)")
private external fun wasmLibcPspSceMp3Decode(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceMp3GetInfoToAddStreamData(p0, p1, p2, p3)")
private external fun wasmLibcPspSceMp3GetInfoToAddStreamData(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceMp3NotifyAddStreamData(p0, p1)")
private external fun wasmLibcPspSceMp3NotifyAddStreamData(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3CheckStreamDataNeeded(p0)")
private external fun wasmLibcPspSceMp3CheckStreamDataNeeded(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceMp3SetLoopNum(p0, p1)")
private external fun wasmLibcPspSceMp3SetLoopNum(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3GetLoopNum(p0)")
private external fun wasmLibcPspSceMp3GetLoopNum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3GetSumDecodedSample(p0)")
private external fun wasmLibcPspSceMp3GetSumDecodedSample(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3GetMaxOutputSample(p0)")
private external fun wasmLibcPspSceMp3GetMaxOutputSample(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3GetSamplingRate(p0)")
private external fun wasmLibcPspSceMp3GetSamplingRate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3GetBitRate(p0)")
private external fun wasmLibcPspSceMp3GetBitRate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3GetMp3ChannelNum(p0)")
private external fun wasmLibcPspSceMp3GetMp3ChannelNum(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceMp3ResetPlayPosition(p0)")
private external fun wasmLibcPspSceMp3ResetPlayPosition(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRegOpenRegistry(p0, p1, p2)")
private external fun wasmLibcPspSceRegOpenRegistry(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceRegFlushRegistry(p0)")
private external fun wasmLibcPspSceRegFlushRegistry(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceRegCloseRegistry(p0)")
private external fun wasmLibcPspSceRegCloseRegistry(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceRegOpenCategory(p0, p1, p2, p3)")
private external fun wasmLibcPspSceRegOpenCategory(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRegRemoveCategory(p0, p1)")
private external fun wasmLibcPspSceRegRemoveCategory(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceRegCloseCategory(p0)")
private external fun wasmLibcPspSceRegCloseCategory(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceRegFlushCategory(p0)")
private external fun wasmLibcPspSceRegFlushCategory(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceRegGetKeyInfo(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceRegGetKeyInfo(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceRegGetKeyInfoByName(p0, p1, p2, p3)")
private external fun wasmLibcPspSceRegGetKeyInfoByName(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceRegGetKeyValue(p0, p1, p2, p3)")
private external fun wasmLibcPspSceRegGetKeyValue(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceRegGetKeyValueByName(p0, p1, p2, p3)")
private external fun wasmLibcPspSceRegGetKeyValueByName(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceRegSetKeyValue(p0, p1, p2, p3)")
private external fun wasmLibcPspSceRegSetKeyValue(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceRegGetKeysNum(p0, p1)")
private external fun wasmLibcPspSceRegGetKeysNum(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceRegGetKeys(p0, p1, p2)")
private external fun wasmLibcPspSceRegGetKeys(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceRegCreateKey(p0, p1, p2, p3)")
private external fun wasmLibcPspSceRegCreateKey(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceRegRemoveRegistry(p0)")
private external fun wasmLibcPspSceRegRemoveRegistry(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceOpenPSIDGetOpenPSID(p0)")
private external fun wasmLibcPspSceOpenPSIDGetOpenPSID(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityMsgDialogInitStart(p0)")
private external fun wasmLibcPspSceUtilityMsgDialogInitStart(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceUtilityMsgDialogShutdownStart()")
private external fun wasmLibcPspSceUtilityMsgDialogShutdownStart(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceUtilityMsgDialogGetStatus()")
private external fun wasmLibcPspSceUtilityMsgDialogGetStatus(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityMsgDialogUpdate(p0)")
private external fun wasmLibcPspSceUtilityMsgDialogUpdate(addon: JsAny?, p0: Int)

@JsFun("(addon) => addon.libcPspSceUtilityMsgDialogAbort()")
private external fun wasmLibcPspSceUtilityMsgDialogAbort(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityNetconfInitStart(p0)")
private external fun wasmLibcPspSceUtilityNetconfInitStart(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceUtilityNetconfShutdownStart()")
private external fun wasmLibcPspSceUtilityNetconfShutdownStart(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityNetconfUpdate(p0)")
private external fun wasmLibcPspSceUtilityNetconfUpdate(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceUtilityNetconfGetStatus()")
private external fun wasmLibcPspSceUtilityNetconfGetStatus(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityCheckNetParam(p0)")
private external fun wasmLibcPspSceUtilityCheckNetParam(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceUtilityGetNetParam(p0, p1, p2)")
private external fun wasmLibcPspSceUtilityGetNetParam(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilitySavedataInitStart(p0)")
private external fun wasmLibcPspSceUtilitySavedataInitStart(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceUtilitySavedataGetStatus()")
private external fun wasmLibcPspSceUtilitySavedataGetStatus(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceUtilitySavedataShutdownStart()")
private external fun wasmLibcPspSceUtilitySavedataShutdownStart(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilitySavedataUpdate(p0)")
private external fun wasmLibcPspSceUtilitySavedataUpdate(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceUtilityGameSharingInitStart(p0)")
private external fun wasmLibcPspSceUtilityGameSharingInitStart(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceUtilityGameSharingShutdownStart()")
private external fun wasmLibcPspSceUtilityGameSharingShutdownStart(addon: JsAny?)

@JsFun("(addon) => addon.libcPspSceUtilityGameSharingGetStatus()")
private external fun wasmLibcPspSceUtilityGameSharingGetStatus(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityGameSharingUpdate(p0)")
private external fun wasmLibcPspSceUtilityGameSharingUpdate(addon: JsAny?, p0: Int)

@JsFun("(addon, p0) => addon.libcPspSceUtilityHtmlViewerInitStart(p0)")
private external fun wasmLibcPspSceUtilityHtmlViewerInitStart(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceUtilityHtmlViewerShutdownStart()")
private external fun wasmLibcPspSceUtilityHtmlViewerShutdownStart(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityHtmlViewerUpdate(p0)")
private external fun wasmLibcPspSceUtilityHtmlViewerUpdate(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceUtilityHtmlViewerGetStatus()")
private external fun wasmLibcPspSceUtilityHtmlViewerGetStatus(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUtilitySetSystemParamInt(p0, p1)")
private external fun wasmLibcPspSceUtilitySetSystemParamInt(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUtilitySetSystemParamString(p0, p1)")
private external fun wasmLibcPspSceUtilitySetSystemParamString(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUtilityGetSystemParamInt(p0, p1)")
private external fun wasmLibcPspSceUtilityGetSystemParamInt(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceUtilityGetSystemParamString(p0, p1, p2)")
private external fun wasmLibcPspSceUtilityGetSystemParamString(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityOskInitStart(p0)")
private external fun wasmLibcPspSceUtilityOskInitStart(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceUtilityOskShutdownStart()")
private external fun wasmLibcPspSceUtilityOskShutdownStart(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityOskUpdate(p0)")
private external fun wasmLibcPspSceUtilityOskUpdate(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceUtilityOskGetStatus()")
private external fun wasmLibcPspSceUtilityOskGetStatus(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityLoadNetModule(p0)")
private external fun wasmLibcPspSceUtilityLoadNetModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityUnloadNetModule(p0)")
private external fun wasmLibcPspSceUtilityUnloadNetModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityLoadAvModule(p0)")
private external fun wasmLibcPspSceUtilityLoadAvModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityUnloadAvModule(p0)")
private external fun wasmLibcPspSceUtilityUnloadAvModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityLoadUsbModule(p0)")
private external fun wasmLibcPspSceUtilityLoadUsbModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityUnloadUsbModule(p0)")
private external fun wasmLibcPspSceUtilityUnloadUsbModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityLoadModule(p0)")
private external fun wasmLibcPspSceUtilityLoadModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityUnloadModule(p0)")
private external fun wasmLibcPspSceUtilityUnloadModule(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityCreateNetParam(p0)")
private external fun wasmLibcPspSceUtilityCreateNetParam(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUtilitySetNetParam(p0, p1)")
private external fun wasmLibcPspSceUtilitySetNetParam(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceUtilityCopyNetParam(p0, p1)")
private external fun wasmLibcPspSceUtilityCopyNetParam(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceUtilityDeleteNetParam(p0)")
private external fun wasmLibcPspSceUtilityDeleteNetParam(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetInit(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetInit(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon) => addon.libcPspSceNetTerm()")
private external fun wasmLibcPspSceNetTerm(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceNetFreeThreadinfo(p0)")
private external fun wasmLibcPspSceNetFreeThreadinfo(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceNetThreadAbort(p0)")
private external fun wasmLibcPspSceNetThreadAbort(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetEtherStrton(p0, p1)")
private external fun wasmLibcPspSceNetEtherStrton(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1) => addon.libcPspSceNetEtherNtostr(p0, p1)")
private external fun wasmLibcPspSceNetEtherNtostr(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcPspSceNetGetLocalEtherAddr(p0)")
private external fun wasmLibcPspSceNetGetLocalEtherAddr(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetGetMallocStat(p0)")
private external fun wasmLibcPspSceNetGetMallocStat(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocctlInit(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocctlInit(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocctlTerm()")
private external fun wasmLibcPspSceNetAdhocctlTerm(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlConnect(p0)")
private external fun wasmLibcPspSceNetAdhocctlConnect(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocctlDisconnect()")
private external fun wasmLibcPspSceNetAdhocctlDisconnect(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlGetState(p0)")
private external fun wasmLibcPspSceNetAdhocctlGetState(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlCreate(p0)")
private external fun wasmLibcPspSceNetAdhocctlCreate(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlJoin(p0)")
private external fun wasmLibcPspSceNetAdhocctlJoin(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlGetAdhocId(p0)")
private external fun wasmLibcPspSceNetAdhocctlGetAdhocId(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceNetAdhocctlCreateEnterGameMode(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceNetAdhocctlCreateEnterGameMode(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetAdhocctlJoinEnterGameMode(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetAdhocctlJoinEnterGameMode(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlGetGameModeInfo(p0)")
private external fun wasmLibcPspSceNetAdhocctlGetGameModeInfo(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocctlExitGameMode()")
private external fun wasmLibcPspSceNetAdhocctlExitGameMode(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocctlGetPeerList(p0, p1)")
private external fun wasmLibcPspSceNetAdhocctlGetPeerList(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocctlGetPeerInfo(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocctlGetPeerInfo(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocctlScan()")
private external fun wasmLibcPspSceNetAdhocctlScan(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocctlGetScanInfo(p0, p1)")
private external fun wasmLibcPspSceNetAdhocctlGetScanInfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocctlAddHandler(p0, p1)")
private external fun wasmLibcPspSceNetAdhocctlAddHandler(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlDelHandler(p0)")
private external fun wasmLibcPspSceNetAdhocctlDelHandler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocctlGetNameByAddr(p0, p1)")
private external fun wasmLibcPspSceNetAdhocctlGetNameByAddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocctlGetAddrByName(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocctlGetAddrByName(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocctlGetParameter(p0)")
private external fun wasmLibcPspSceNetAdhocctlGetParameter(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocInit()")
private external fun wasmLibcPspSceNetAdhocInit(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocTerm()")
private external fun wasmLibcPspSceNetAdhocTerm(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetAdhocPdpCreate(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetAdhocPdpCreate(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocPdpDelete(p0, p1)")
private external fun wasmLibcPspSceNetAdhocPdpDelete(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceNetAdhocPdpSend(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceNetAdhocPdpSend(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceNetAdhocPdpRecv(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceNetAdhocPdpRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocGetPdpStat(p0, p1)")
private external fun wasmLibcPspSceNetAdhocGetPdpStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocGameModeCreateMaster(p0, p1)")
private external fun wasmLibcPspSceNetAdhocGameModeCreateMaster(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocGameModeCreateReplica(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocGameModeCreateReplica(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocGameModeUpdateMaster()")
private external fun wasmLibcPspSceNetAdhocGameModeUpdateMaster(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocGameModeUpdateReplica(p0, p1)")
private external fun wasmLibcPspSceNetAdhocGameModeUpdateReplica(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocGameModeDeleteMaster()")
private external fun wasmLibcPspSceNetAdhocGameModeDeleteMaster(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocGameModeDeleteReplica(p0)")
private external fun wasmLibcPspSceNetAdhocGameModeDeleteReplica(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcPspSceNetAdhocPtpOpen(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcPspSceNetAdhocPtpOpen(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocPtpConnect(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocPtpConnect(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceNetAdhocPtpListen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceNetAdhocPtpListen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetAdhocPtpAccept(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetAdhocPtpAccept(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetAdhocPtpSend(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetAdhocPtpSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetAdhocPtpRecv(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetAdhocPtpRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocPtpFlush(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocPtpFlush(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocPtpClose(p0, p1)")
private external fun wasmLibcPspSceNetAdhocPtpClose(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocGetPtpStat(p0, p1)")
private external fun wasmLibcPspSceNetAdhocGetPtpStat(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocMatchingInit(p0)")
private external fun wasmLibcPspSceNetAdhocMatchingInit(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocMatchingTerm()")
private external fun wasmLibcPspSceNetAdhocMatchingTerm(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7, p8) => addon.libcPspSceNetAdhocMatchingCreate(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmLibcPspSceNetAdhocMatchingCreate(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocMatchingDelete(p0)")
private external fun wasmLibcPspSceNetAdhocMatchingDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcPspSceNetAdhocMatchingStart(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcPspSceNetAdhocMatchingStart(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocMatchingStop(p0)")
private external fun wasmLibcPspSceNetAdhocMatchingStop(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetAdhocMatchingSelectTarget(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetAdhocMatchingSelectTarget(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocMatchingCancelTarget(p0, p1)")
private external fun wasmLibcPspSceNetAdhocMatchingCancelTarget(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetAdhocMatchingCancelTargetWithOpt(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetAdhocMatchingCancelTargetWithOpt(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetAdhocMatchingSendData(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetAdhocMatchingSendData(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetAdhocMatchingAbortSendData(p0, p1)")
private external fun wasmLibcPspSceNetAdhocMatchingAbortSendData(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocMatchingSetHelloOpt(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocMatchingSetHelloOpt(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocMatchingGetHelloOpt(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocMatchingGetHelloOpt(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetAdhocMatchingGetMembers(p0, p1, p2)")
private external fun wasmLibcPspSceNetAdhocMatchingGetMembers(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcPspSceNetAdhocMatchingGetPoolMaxAlloc()")
private external fun wasmLibcPspSceNetAdhocMatchingGetPoolMaxAlloc(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceNetAdhocMatchingGetPoolStat(p0)")
private external fun wasmLibcPspSceNetAdhocMatchingGetPoolStat(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetApctlInit(p0, p1)")
private external fun wasmLibcPspSceNetApctlInit(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon) => addon.libcPspSceNetApctlTerm()")
private external fun wasmLibcPspSceNetApctlTerm(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetApctlGetInfo(p0, p1)")
private external fun wasmLibcPspSceNetApctlGetInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetApctlAddHandler(p0, p1)")
private external fun wasmLibcPspSceNetApctlAddHandler(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcPspSceNetApctlDelHandler(p0)")
private external fun wasmLibcPspSceNetApctlDelHandler(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceNetApctlConnect(p0)")
private external fun wasmLibcPspSceNetApctlConnect(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceNetApctlDisconnect()")
private external fun wasmLibcPspSceNetApctlDisconnect(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceNetApctlGetState(p0)")
private external fun wasmLibcPspSceNetApctlGetState(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcPspSceNetInetInit()")
private external fun wasmLibcPspSceNetInetInit(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceNetInetTerm()")
private external fun wasmLibcPspSceNetInetTerm(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetInetAccept(p0, p1, p2)")
private external fun wasmLibcPspSceNetInetAccept(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetInetBind(p0, p1, p2)")
private external fun wasmLibcPspSceNetInetBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetInetConnect(p0, p1, p2)")
private external fun wasmLibcPspSceNetInetConnect(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetInetGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetInetGetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetInetListen(p0, p1)")
private external fun wasmLibcPspSceNetInetListen(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetInetRecv(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetInetRecv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceNetInetRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceNetInetRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceNetInetSend(p0, p1, p2, p3)")
private external fun wasmLibcPspSceNetInetSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceNetInetSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceNetInetSendto(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetInetSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetInetSetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceNetInetShutdown(p0, p1)")
private external fun wasmLibcPspSceNetInetShutdown(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetInetSocket(p0, p1, p2)")
private external fun wasmLibcPspSceNetInetSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceNetInetClose(p0)")
private external fun wasmLibcPspSceNetInetClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceNetInetGetErrno()")
private external fun wasmLibcPspSceNetInetGetErrno(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceSslInit(p0)")
private external fun wasmLibcPspSceSslInit(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceSslEnd()")
private external fun wasmLibcPspSceSslEnd(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcPspSceSslGetUsedMemoryMax(p0)")
private external fun wasmLibcPspSceSslGetUsedMemoryMax(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceSslGetUsedMemoryCurrent(p0)")
private external fun wasmLibcPspSceSslGetUsedMemoryCurrent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpInit(p0)")
private external fun wasmLibcPspSceHttpInit(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceHttpEnd()")
private external fun wasmLibcPspSceHttpEnd(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceHttpCreateTemplate(p0, p1, p2)")
private external fun wasmLibcPspSceHttpCreateTemplate(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDeleteTemplate(p0)")
private external fun wasmLibcPspSceHttpDeleteTemplate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceHttpCreateConnection(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceHttpCreateConnection(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceHttpCreateConnectionWithURL(p0, p1, p2)")
private external fun wasmLibcPspSceHttpCreateConnectionWithURL(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDeleteConnection(p0)")
private external fun wasmLibcPspSceHttpDeleteConnection(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceHttpCreateRequest(p0, p1, p2, p3)")
private external fun wasmLibcPspSceHttpCreateRequest(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceHttpCreateRequestWithURL(p0, p1, p2, p3)")
private external fun wasmLibcPspSceHttpCreateRequestWithURL(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDeleteRequest(p0)")
private external fun wasmLibcPspSceHttpDeleteRequest(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceHttpSendRequest(p0, p1, p2)")
private external fun wasmLibcPspSceHttpSendRequest(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpAbortRequest(p0)")
private external fun wasmLibcPspSceHttpAbortRequest(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceHttpReadData(p0, p1, p2)")
private external fun wasmLibcPspSceHttpReadData(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpGetContentLength(p0, p1)")
private external fun wasmLibcPspSceHttpGetContentLength(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpGetStatusCode(p0, p1)")
private external fun wasmLibcPspSceHttpGetStatusCode(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetResolveTimeOut(p0, p1)")
private external fun wasmLibcPspSceHttpSetResolveTimeOut(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetResolveRetry(p0, p1)")
private external fun wasmLibcPspSceHttpSetResolveRetry(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetConnectTimeOut(p0, p1)")
private external fun wasmLibcPspSceHttpSetConnectTimeOut(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetSendTimeOut(p0, p1)")
private external fun wasmLibcPspSceHttpSetSendTimeOut(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetRecvTimeOut(p0, p1)")
private external fun wasmLibcPspSceHttpSetRecvTimeOut(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpEnableKeepAlive(p0)")
private external fun wasmLibcPspSceHttpEnableKeepAlive(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDisableKeepAlive(p0)")
private external fun wasmLibcPspSceHttpDisableKeepAlive(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpEnableRedirect(p0)")
private external fun wasmLibcPspSceHttpEnableRedirect(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDisableRedirect(p0)")
private external fun wasmLibcPspSceHttpDisableRedirect(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpEnableCookie(p0)")
private external fun wasmLibcPspSceHttpEnableCookie(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDisableCookie(p0)")
private external fun wasmLibcPspSceHttpDisableCookie(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceHttpSaveSystemCookie()")
private external fun wasmLibcPspSceHttpSaveSystemCookie(addon: JsAny?): Int

@JsFun("(addon) => addon.libcPspSceHttpLoadSystemCookie()")
private external fun wasmLibcPspSceHttpLoadSystemCookie(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceHttpAddExtraHeader(p0, p1, p2, p3)")
private external fun wasmLibcPspSceHttpAddExtraHeader(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpDeleteHeader(p0, p1)")
private external fun wasmLibcPspSceHttpDeleteHeader(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcPspSceHttpsInit(p0, p1, p2, p3)")
private external fun wasmLibcPspSceHttpsInit(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon) => addon.libcPspSceHttpsEnd()")
private external fun wasmLibcPspSceHttpsEnd(addon: JsAny?): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpsLoadDefaultCert(p0, p1)")
private external fun wasmLibcPspSceHttpsLoadDefaultCert(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDisableAuth(p0)")
private external fun wasmLibcPspSceHttpDisableAuth(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpDisableCache(p0)")
private external fun wasmLibcPspSceHttpDisableCache(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpEnableAuth(p0)")
private external fun wasmLibcPspSceHttpEnableAuth(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpEnableCache(p0)")
private external fun wasmLibcPspSceHttpEnableCache(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceHttpEndCache()")
private external fun wasmLibcPspSceHttpEndCache(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceHttpGetAllHeader(p0, p1, p2)")
private external fun wasmLibcPspSceHttpGetAllHeader(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpGetNetworkErrno(p0, p1)")
private external fun wasmLibcPspSceHttpGetNetworkErrno(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceHttpGetProxy(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceHttpGetProxy(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcPspSceHttpInitCache(p0)")
private external fun wasmLibcPspSceHttpInitCache(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetAuthInfoCB(p0, p1)")
private external fun wasmLibcPspSceHttpSetAuthInfoCB(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceHttpSetProxy(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceHttpSetProxy(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcPspSceHttpSetResHeaderMaxSize(p0, p1)")
private external fun wasmLibcPspSceHttpSetResHeaderMaxSize(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceHttpSetMallocFunction(p0, p1, p2)")
private external fun wasmLibcPspSceHttpSetMallocFunction(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcPspSceNetResolverInit()")
private external fun wasmLibcPspSceNetResolverInit(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcPspSceNetResolverCreate(p0, p1, p2)")
private external fun wasmLibcPspSceNetResolverCreate(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceNetResolverDelete(p0)")
private external fun wasmLibcPspSceNetResolverDelete(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcPspSceNetResolverStartNtoA(p0, p1, p2, p3, p4)")
private external fun wasmLibcPspSceNetResolverStartNtoA(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcPspSceNetResolverStartAtoN(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcPspSceNetResolverStartAtoN(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int, p5: Int): Int

@JsFun("(addon, p0) => addon.libcPspSceNetResolverStop(p0)")
private external fun wasmLibcPspSceNetResolverStop(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcPspSceNetResolverTerm()")
private external fun wasmLibcPspSceNetResolverTerm(addon: JsAny?): Int

public actual fun sceAudioChReserve(channel: Int, sampleCount: Int, format: AudioFormat): Int =
    wasmLibcPspSceAudioChReserve(pspNapiAddon, channel, sampleCount, format.toInt())

public actual fun sceAudioChRelease(channel: Int): Int =
    wasmLibcPspSceAudioChRelease(pspNapiAddon, channel)

public actual fun sceAudioOutput(channel: Int, vol: Int, buf: MutPtr): Int =
    wasmLibcPspSceAudioOutput(pspNapiAddon, channel, vol, buf.rawAddress.toString())

public actual fun sceAudioOutputBlocking(channel: Int, vol: Int, buf: MutPtr): Int =
    wasmLibcPspSceAudioOutputBlocking(pspNapiAddon, channel, vol, buf.rawAddress.toString())

public actual fun sceAudioOutputPanned(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    wasmLibcPspSceAudioOutputPanned(pspNapiAddon, channel, leftVol, rightVol, buf.rawAddress.toString())

public actual fun sceAudioOutputPannedBlocking(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    wasmLibcPspSceAudioOutputPannedBlocking(pspNapiAddon, channel, leftVol, rightVol, buf.rawAddress.toString())

public actual fun sceAudioGetChannelRestLen(channel: Int): Int =
    wasmLibcPspSceAudioGetChannelRestLen(pspNapiAddon, channel)

public actual fun sceAudioGetChannelRestLength(channel: Int): Int =
    wasmLibcPspSceAudioGetChannelRestLength(pspNapiAddon, channel)

public actual fun sceAudioSetChannelDataLen(channel: Int, sampleCount: Int): Int =
    wasmLibcPspSceAudioSetChannelDataLen(pspNapiAddon, channel, sampleCount)

public actual fun sceAudioChangeChannelConfig(channel: Int, format: AudioFormat): Int =
    wasmLibcPspSceAudioChangeChannelConfig(pspNapiAddon, channel, format.toInt())

public actual fun sceAudioChangeChannelVolume(channel: Int, leftVol: Int, rightVol: Int): Int =
    wasmLibcPspSceAudioChangeChannelVolume(pspNapiAddon, channel, leftVol, rightVol)

public actual fun sceAudioOutput2Reserve(sampleCount: Int): Int =
    wasmLibcPspSceAudioOutput2Reserve(pspNapiAddon, sampleCount)

public actual fun sceAudioOutput2Release(): Int =
    wasmLibcPspSceAudioOutput2Release(pspNapiAddon)

public actual fun sceAudioOutput2ChangeLength(sampleCount: Int): Int =
    wasmLibcPspSceAudioOutput2ChangeLength(pspNapiAddon, sampleCount)

public actual fun sceAudioOutput2OutputBlocking(vol: Int, buf: MutPtr): Int =
    wasmLibcPspSceAudioOutput2OutputBlocking(pspNapiAddon, vol, buf.rawAddress.toString())

public actual fun sceAudioOutput2GetRestSample(): Int =
    wasmLibcPspSceAudioOutput2GetRestSample(pspNapiAddon)

public actual fun sceAudioSRCChReserve(sampleCount: Int, freq: AudioOutputFrequency, channels: Int): Int =
    wasmLibcPspSceAudioSRCChReserve(pspNapiAddon, sampleCount, freq.toInt(), channels)

public actual fun sceAudioSRCChRelease(): Int =
    wasmLibcPspSceAudioSRCChRelease(pspNapiAddon)

public actual fun sceAudioSRCOutputBlocking(vol: Int, buf: MutPtr): Int =
    wasmLibcPspSceAudioSRCOutputBlocking(pspNapiAddon, vol, buf.rawAddress.toString())

public actual fun sceAudioInputInit(unknown1: Int, gain: Int, unknown2: Int): Int =
    wasmLibcPspSceAudioInputInit(pspNapiAddon, unknown1, gain, unknown2)

public actual fun sceAudioInputInitEx(params: MutPtr): Int =
    wasmLibcPspSceAudioInputInitEx(pspNapiAddon, params.rawAddress.toString())

public actual fun sceAudioInputBlocking(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    wasmLibcPspSceAudioInputBlocking(pspNapiAddon, sampleCount, freq.toInt(), buf.rawAddress.toString())
}

public actual fun sceAudioInput(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    wasmLibcPspSceAudioInput(pspNapiAddon, sampleCount, freq.toInt(), buf.rawAddress.toString())
}

public actual fun sceAudioGetInputLength(): Int =
    wasmLibcPspSceAudioGetInputLength(pspNapiAddon)

public actual fun sceAudioWaitInputEnd(): Int =
    wasmLibcPspSceAudioWaitInputEnd(pspNapiAddon)

public actual fun sceAudioPollInputEnd(): Int =
    wasmLibcPspSceAudioPollInputEnd(pspNapiAddon)

public actual fun sceAtracGetAtracID(uiCodecType: UInt): Int =
    wasmLibcPspSceAtracGetAtracID(pspNapiAddon, uiCodecType.toInt())

public actual fun sceAtracSetDataAndGetID(buf: MutPtr, bufsize: Usize): Int =
    wasmLibcPspSceAtracSetDataAndGetID(pspNapiAddon, buf.rawAddress.toString(), bufsize.toLong().toString())

public actual fun sceAtracDecodeData(atracId: Int, outSamples: MutPtr, outN: MutPtr, outEnd: MutPtr, outRemainFrame: MutPtr): Int =
    wasmLibcPspSceAtracDecodeData(pspNapiAddon, atracId, outSamples.rawAddress.toString(), outN.rawAddress.toString(), outEnd.rawAddress.toString(), outRemainFrame.rawAddress.toString())

public actual fun sceAtracGetRemainFrame(atracId: Int, outRemainFrame: MutPtr): Int =
    wasmLibcPspSceAtracGetRemainFrame(pspNapiAddon, atracId, outRemainFrame.rawAddress.toString())

public actual fun sceAtracGetStreamDataInfo(atracId: Int, writePointer: MutPtr, availableBytes: MutPtr, readOffset: MutPtr): Int =
    wasmLibcPspSceAtracGetStreamDataInfo(pspNapiAddon, atracId, writePointer.rawAddress.toString(), availableBytes.rawAddress.toString(), readOffset.rawAddress.toString())

public actual fun sceAtracAddStreamData(atracId: Int, bytesToAdd: UInt): Int =
    wasmLibcPspSceAtracAddStreamData(pspNapiAddon, atracId, bytesToAdd.toInt())

public actual fun sceAtracGetBitrate(atracId: Int, outBitrate: MutPtr): Int =
    wasmLibcPspSceAtracGetBitrate(pspNapiAddon, atracId, outBitrate.rawAddress.toString())

public actual fun sceAtracSetLoopNum(atracId: Int, nloops: Int): Int =
    wasmLibcPspSceAtracSetLoopNum(pspNapiAddon, atracId, nloops)

public actual fun sceAtracReleaseAtracID(atracId: Int): Int =
    wasmLibcPspSceAtracReleaseAtracID(pspNapiAddon, atracId)

public actual fun sceAtracGetNextSample(atracId: Int, outN: MutPtr): Int =
    wasmLibcPspSceAtracGetNextSample(pspNapiAddon, atracId, outN.rawAddress.toString())

public actual fun sceAtracGetMaxSample(atracId: Int, outMax: MutPtr): Int =
    wasmLibcPspSceAtracGetMaxSample(pspNapiAddon, atracId, outMax.rawAddress.toString())

public actual fun sceAtracGetBufferInfoForReseting(atracId: Int, uiSample: UInt, pbufferInfo: MutPtr): Int =
    wasmLibcPspSceAtracGetBufferInfoForReseting(pspNapiAddon, atracId, uiSample.toInt(), pbufferInfo.rawAddress.toString())

public actual fun sceAtracGetChannel(atracId: Int, puiChannel: MutPtr): Int =
    wasmLibcPspSceAtracGetChannel(pspNapiAddon, atracId, puiChannel.rawAddress.toString())

public actual fun sceAtracGetInternalErrorInfo(atracId: Int, piResult: MutPtr): Int =
    wasmLibcPspSceAtracGetInternalErrorInfo(pspNapiAddon, atracId, piResult.rawAddress.toString())

public actual fun sceAtracGetLoopStatus(atracId: Int, piLoopNum: MutPtr, puiLoopStatus: MutPtr): Int =
    wasmLibcPspSceAtracGetLoopStatus(pspNapiAddon, atracId, piLoopNum.rawAddress.toString(), puiLoopStatus.rawAddress.toString())

public actual fun sceAtracGetNextDecodePosition(atracId: Int, puiSamplePosition: MutPtr): Int =
    wasmLibcPspSceAtracGetNextDecodePosition(pspNapiAddon, atracId, puiSamplePosition.rawAddress.toString())

public actual fun sceAtracGetSecondBufferInfo(atracId: Int, puiPosition: MutPtr, puiDataByte: MutPtr): Int =
    wasmLibcPspSceAtracGetSecondBufferInfo(pspNapiAddon, atracId, puiPosition.rawAddress.toString(), puiDataByte.rawAddress.toString())

public actual fun sceAtracGetSoundSample(atracId: Int, piEndSample: MutPtr, piLoopStartSample: MutPtr, piLoopEndSample: MutPtr): Int =
    wasmLibcPspSceAtracGetSoundSample(pspNapiAddon, atracId, piEndSample.rawAddress.toString(), piLoopStartSample.rawAddress.toString(), piLoopEndSample.rawAddress.toString())

public actual fun sceAtracResetPlayPosition(atracId: Int, uiSample: UInt, uiWriteByteFirstBuf: UInt, uiWriteByteSecondBuf: UInt): Int =
    wasmLibcPspSceAtracResetPlayPosition(pspNapiAddon, atracId, uiSample.toInt(), uiWriteByteFirstBuf.toInt(), uiWriteByteSecondBuf.toInt())

public actual fun sceAtracSetData(atracId: Int, pucBufferAddr: MutPtr, uiBufferByte: UInt): Int =
    wasmLibcPspSceAtracSetData(pspNapiAddon, atracId, pucBufferAddr.rawAddress.toString(), uiBufferByte.toInt())

public actual fun sceAtracSetHalfwayBuffer(atracId: Int, pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    wasmLibcPspSceAtracSetHalfwayBuffer(pspNapiAddon, atracId, pucBufferAddr.rawAddress.toString(), uiReadByte.toInt(), uiBufferByte.toInt())

public actual fun sceAtracSetHalfwayBufferAndGetID(pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    wasmLibcPspSceAtracSetHalfwayBufferAndGetID(pspNapiAddon, pucBufferAddr.rawAddress.toString(), uiReadByte.toInt(), uiBufferByte.toInt())

public actual fun sceAtracSetSecondBuffer(atracId: Int, pucSecondBufferAddr: MutPtr, uiSecondBufferByte: UInt): Int =
    wasmLibcPspSceAtracSetSecondBuffer(pspNapiAddon, atracId, pucSecondBufferAddr.rawAddress.toString(), uiSecondBufferByte.toInt())

public actual fun sceCtrlSetSamplingCycle(cycle: Int): Int =
    wasmLibcPspSceCtrlSetSamplingCycle(pspNapiAddon, cycle)

public actual fun sceCtrlGetSamplingCycle(pcycle: MutPtr): Int =
    wasmLibcPspSceCtrlGetSamplingCycle(pspNapiAddon, pcycle.rawAddress.toString())

public actual fun sceCtrlSetSamplingMode(mode: CtrlMode): Int =
    wasmLibcPspSceCtrlSetSamplingMode(pspNapiAddon, mode.toInt())

public actual fun sceCtrlGetSamplingMode(pmode: MutPtr): Int =
    wasmLibcPspSceCtrlGetSamplingMode(pspNapiAddon, pmode.rawAddress.toString())

public actual fun sceCtrlPeekBufferPositive(padData: MutPtr, count: Int): Int =
    wasmLibcPspSceCtrlPeekBufferPositive(pspNapiAddon, padData.rawAddress.toString(), count)

public actual fun sceCtrlPeekBufferNegative(padData: MutPtr, count: Int): Int =
    wasmLibcPspSceCtrlPeekBufferNegative(pspNapiAddon, padData.rawAddress.toString(), count)

public actual fun sceCtrlReadBufferPositive(padData: MutPtr, count: Int): Int =
    wasmLibcPspSceCtrlReadBufferPositive(pspNapiAddon, padData.rawAddress.toString(), count)

public actual fun sceCtrlReadBufferNegative(padData: MutPtr, count: Int): Int =
    wasmLibcPspSceCtrlReadBufferNegative(pspNapiAddon, padData.rawAddress.toString(), count)

public actual fun sceCtrlPeekLatch(latchData: MutPtr): Int =
    wasmLibcPspSceCtrlPeekLatch(pspNapiAddon, latchData.rawAddress.toString())

public actual fun sceCtrlReadLatch(latchData: MutPtr): Int =
    wasmLibcPspSceCtrlReadLatch(pspNapiAddon, latchData.rawAddress.toString())

public actual fun sceCtrlSetIdleCancelThreshold(idlereset: Int, idleback: Int): Int =
    wasmLibcPspSceCtrlSetIdleCancelThreshold(pspNapiAddon, idlereset, idleback)

public actual fun sceCtrlGetIdleCancelThreshold(idlereset: MutPtr, idleback: MutPtr): Int =
    wasmLibcPspSceCtrlGetIdleCancelThreshold(pspNapiAddon, idlereset.rawAddress.toString(), idleback.rawAddress.toString())

public actual fun sceDisplaySetMode(mode: DisplayMode, width: Usize, height: Usize): UInt =
    wasmLibcPspSceDisplaySetMode(pspNapiAddon, mode.toInt(), width.toLong().toString(), height.toLong().toString()).toUInt()

public actual fun sceDisplayGetMode(pmode: MutPtr, pwidth: MutPtr, pheight: MutPtr): Int =
    wasmLibcPspSceDisplayGetMode(pspNapiAddon, pmode.rawAddress.toString(), pwidth.rawAddress.toString(), pheight.rawAddress.toString())

public actual fun sceDisplaySetFrameBuf(topAddr: ConstPtr, bufferWidth: Usize, pixelFormat: DisplayPixelFormat, sync: DisplaySetBufSync): UInt =
    wasmLibcPspSceDisplaySetFrameBuf(pspNapiAddon, topAddr.rawAddress.toString(), bufferWidth.toLong().toString(), pixelFormat.toInt(), sync.toInt()).toUInt()

public actual fun sceDisplayGetFrameBuf(topAddr: MutPtr, bufferWidth: MutPtr, pixelFormat: MutPtr, sync: DisplaySetBufSync): Int =
    wasmLibcPspSceDisplayGetFrameBuf(pspNapiAddon, topAddr.rawAddress.toString(), bufferWidth.rawAddress.toString(), pixelFormat.rawAddress.toString(), sync.toInt())

public actual fun sceDisplayGetVcount(): UInt =
    wasmLibcPspSceDisplayGetVcount(pspNapiAddon).toUInt()

public actual fun sceDisplayWaitVblank(): Int =
    wasmLibcPspSceDisplayWaitVblank(pspNapiAddon)

public actual fun sceDisplayWaitVblankCB(): Int =
    wasmLibcPspSceDisplayWaitVblankCB(pspNapiAddon)

public actual fun sceDisplayWaitVblankStart(): Int =
    wasmLibcPspSceDisplayWaitVblankStart(pspNapiAddon)

public actual fun sceDisplayWaitVblankStartCB(): Int =
    wasmLibcPspSceDisplayWaitVblankStartCB(pspNapiAddon)

public actual fun sceDisplayGetAccumulatedHcount(): Int =
    wasmLibcPspSceDisplayGetAccumulatedHcount(pspNapiAddon)

public actual fun sceDisplayGetCurrentHcount(): Int =
    wasmLibcPspSceDisplayGetCurrentHcount(pspNapiAddon)

public actual fun sceDisplayGetFramePerSec(): Float =
    wasmLibcPspSceDisplayGetFramePerSec(pspNapiAddon).toFloat()

public actual fun sceDisplayIsForeground(): Int =
    wasmLibcPspSceDisplayIsForeground(pspNapiAddon)

public actual fun sceDisplayIsVblank(): Int =
    wasmLibcPspSceDisplayIsVblank(pspNapiAddon)

public actual fun sceGeEdramGetSize(): UInt =
    wasmLibcPspSceGeEdramGetSize(pspNapiAddon).toUInt()

public actual fun sceGeEdramGetAddr(): MutPtr =
    MutPtr(wasmLibcPspSceGeEdramGetAddr(pspNapiAddon).toLong())

public actual fun sceGeEdramSetAddrTranslation(width: Int): Int =
    wasmLibcPspSceGeEdramSetAddrTranslation(pspNapiAddon, width)

public actual fun sceGeGetCmd(cmd: Int): UInt =
    wasmLibcPspSceGeGetCmd(pspNapiAddon, cmd).toUInt()

public actual fun sceGeGetMtx(type: GeMatrixType, matrix: MutPtr): Int =
    wasmLibcPspSceGeGetMtx(pspNapiAddon, type.toInt(), matrix.rawAddress.toString())

public actual fun sceGeGetStack(stackId: Int, stack: MutPtr): Int =
    wasmLibcPspSceGeGetStack(pspNapiAddon, stackId, stack.rawAddress.toString())

public actual fun sceGeSaveContext(context: MutPtr): Int =
    wasmLibcPspSceGeSaveContext(pspNapiAddon, context.rawAddress.toString())

public actual fun sceGeRestoreContext(context: ConstPtr): Int =
    wasmLibcPspSceGeRestoreContext(pspNapiAddon, context.rawAddress.toString())

public actual fun sceGeListEnQueue(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    wasmLibcPspSceGeListEnQueue(pspNapiAddon, list.rawAddress.toString(), stall.rawAddress.toString(), cbid, arg.rawAddress.toString())

public actual fun sceGeListEnQueueHead(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    wasmLibcPspSceGeListEnQueueHead(pspNapiAddon, list.rawAddress.toString(), stall.rawAddress.toString(), cbid, arg.rawAddress.toString())

public actual fun sceGeListDeQueue(qid: Int): Int =
    wasmLibcPspSceGeListDeQueue(pspNapiAddon, qid)

public actual fun sceGeListUpdateStallAddr(qid: Int, stall: MutPtr): Int =
    wasmLibcPspSceGeListUpdateStallAddr(pspNapiAddon, qid, stall.rawAddress.toString())

public actual fun sceGeListSync(qid: Int, syncType: Int): GeListState =
    GeListState.fromValue(wasmLibcPspSceGeListSync(pspNapiAddon, qid, syncType))

public actual fun sceGeDrawSync(syncType: Int): GeListState =
    GeListState.fromValue(wasmLibcPspSceGeDrawSync(pspNapiAddon, syncType))

public actual fun sceGeBreak(mode: Int, pParam: MutPtr): Int =
    wasmLibcPspSceGeBreak(pspNapiAddon, mode, pParam.rawAddress.toString())

public actual fun sceGeContinue(): Int =
    wasmLibcPspSceGeContinue(pspNapiAddon)

public actual fun sceGeSetCallback(cb: MutPtr): Int =
    wasmLibcPspSceGeSetCallback(pspNapiAddon, cb.rawAddress.toString())

public actual fun sceGeUnsetCallback(cbid: Int): Int =
    wasmLibcPspSceGeUnsetCallback(pspNapiAddon, cbid)

public actual fun sceKernelExitGame() {
    wasmLibcPspSceKernelExitGame(pspNapiAddon)
}

public actual fun sceKernelRegisterExitCallback(id: SceUid): Int =
    wasmLibcPspSceKernelRegisterExitCallback(pspNapiAddon, id.value)

public actual fun sceKernelLoadExec(file: ConstPtr, param: MutPtr): Int =
    wasmLibcPspSceKernelLoadExec(pspNapiAddon, file.rawAddress.toString(), param.rawAddress.toString())

public actual fun sceKernelAllocPartitionMemory(partition: SceSysMemPartitionId, name: ConstPtr, type: SceSysMemBlockTypes, size: UInt, addr: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelAllocPartitionMemory(pspNapiAddon, partition.toInt(), name.rawAddress.toString(), type.toInt(), size.toInt(), addr.rawAddress.toString()))

public actual fun sceKernelGetBlockHeadAddr(blockid: SceUid): MutPtr =
    MutPtr(wasmLibcPspSceKernelGetBlockHeadAddr(pspNapiAddon, blockid.value).toLong())

public actual fun sceKernelFreePartitionMemory(blockid: SceUid): Int =
    wasmLibcPspSceKernelFreePartitionMemory(pspNapiAddon, blockid.value)

public actual fun sceKernelTotalFreeMemSize(): Usize =
    wasmLibcPspSceKernelTotalFreeMemSize(pspNapiAddon).toULong().toUsize()

public actual fun sceKernelMaxFreeMemSize(): Usize =
    wasmLibcPspSceKernelMaxFreeMemSize(pspNapiAddon).toULong().toUsize()

public actual fun sceKernelDevkitVersion(): UInt =
    wasmLibcPspSceKernelDevkitVersion(pspNapiAddon).toUInt()

public actual fun sceKernelSetCompiledSdkVersion(version: UInt): Int =
    wasmLibcPspSceKernelSetCompiledSdkVersion(pspNapiAddon, version.toInt())

public actual fun sceKernelGetCompiledSdkVersion(): UInt =
    wasmLibcPspSceKernelGetCompiledSdkVersion(pspNapiAddon).toUInt()

public actual fun sceKernelLibcTime(t: MutPtr): Int =
    wasmLibcPspSceKernelLibcTime(pspNapiAddon, t.rawAddress.toString())

public actual fun sceKernelLibcClock(): UInt =
    wasmLibcPspSceKernelLibcClock(pspNapiAddon).toUInt()

public actual fun sceKernelLibcGettimeofday(tp: MutPtr, tzp: MutPtr): Int =
    wasmLibcPspSceKernelLibcGettimeofday(pspNapiAddon, tp.rawAddress.toString(), tzp.rawAddress.toString())

public actual fun sceKernelDcacheWritebackAll() {
    wasmLibcPspSceKernelDcacheWritebackAll(pspNapiAddon)
}

public actual fun sceKernelDcacheWritebackInvalidateAll() {
    wasmLibcPspSceKernelDcacheWritebackInvalidateAll(pspNapiAddon)
}

public actual fun sceKernelDcacheWritebackRange(p: ConstPtr, size: UInt) {
    wasmLibcPspSceKernelDcacheWritebackRange(pspNapiAddon, p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelDcacheWritebackInvalidateRange(p: ConstPtr, size: UInt) {
    wasmLibcPspSceKernelDcacheWritebackInvalidateRange(pspNapiAddon, p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelDcacheInvalidateRange(p: ConstPtr, size: UInt) {
    wasmLibcPspSceKernelDcacheInvalidateRange(pspNapiAddon, p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelIcacheInvalidateAll() {
    wasmLibcPspSceKernelIcacheInvalidateAll(pspNapiAddon)
}

public actual fun sceKernelIcacheInvalidateRange(p: ConstPtr, size: UInt) {
    wasmLibcPspSceKernelIcacheInvalidateRange(pspNapiAddon, p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelUtilsMt19937Init(ctx: MutPtr, seed: UInt): Int =
    wasmLibcPspSceKernelUtilsMt19937Init(pspNapiAddon, ctx.rawAddress.toString(), seed.toInt())

public actual fun sceKernelUtilsMt19937UInt(ctx: MutPtr): UInt =
    wasmLibcPspSceKernelUtilsMt19937UInt(pspNapiAddon, ctx.rawAddress.toString()).toUInt()

public actual fun sceKernelUtilsMd5Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    wasmLibcPspSceKernelUtilsMd5Digest(pspNapiAddon, data.rawAddress.toString(), size.toInt(), digest.rawAddress.toString())

public actual fun sceKernelUtilsMd5BlockInit(ctx: MutPtr): Int =
    wasmLibcPspSceKernelUtilsMd5BlockInit(pspNapiAddon, ctx.rawAddress.toString())

public actual fun sceKernelUtilsMd5BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    wasmLibcPspSceKernelUtilsMd5BlockUpdate(pspNapiAddon, ctx.rawAddress.toString(), data.rawAddress.toString(), size.toInt())

public actual fun sceKernelUtilsMd5BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    wasmLibcPspSceKernelUtilsMd5BlockResult(pspNapiAddon, ctx.rawAddress.toString(), digest.rawAddress.toString())

public actual fun sceKernelUtilsSha1Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    wasmLibcPspSceKernelUtilsSha1Digest(pspNapiAddon, data.rawAddress.toString(), size.toInt(), digest.rawAddress.toString())

public actual fun sceKernelUtilsSha1BlockInit(ctx: MutPtr): Int =
    wasmLibcPspSceKernelUtilsSha1BlockInit(pspNapiAddon, ctx.rawAddress.toString())

public actual fun sceKernelUtilsSha1BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    wasmLibcPspSceKernelUtilsSha1BlockUpdate(pspNapiAddon, ctx.rawAddress.toString(), data.rawAddress.toString(), size.toInt())

public actual fun sceKernelUtilsSha1BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    wasmLibcPspSceKernelUtilsSha1BlockResult(pspNapiAddon, ctx.rawAddress.toString(), digest.rawAddress.toString())

public actual fun sceKernelRegisterSubIntrHandler(intNo: Int, no: Int, handler: MutPtr, arg: MutPtr): Int =
    wasmLibcPspSceKernelRegisterSubIntrHandler(pspNapiAddon, intNo, no, handler.rawAddress.toString(), arg.rawAddress.toString())

public actual fun sceKernelReleaseSubIntrHandler(intNo: Int, no: Int): Int =
    wasmLibcPspSceKernelReleaseSubIntrHandler(pspNapiAddon, intNo, no)

public actual fun sceKernelEnableSubIntr(intNo: Int, no: Int): Int =
    wasmLibcPspSceKernelEnableSubIntr(pspNapiAddon, intNo, no)

public actual fun sceKernelDisableSubIntr(intNo: Int, no: Int): Int =
    wasmLibcPspSceKernelDisableSubIntr(pspNapiAddon, intNo, no)

public actual fun queryIntrHandlerInfo(intrCode: SceUid, subIntrCode: SceUid, data: MutPtr): Int =
    wasmLibcPspQueryIntrHandlerInfo(pspNapiAddon, intrCode.value, subIntrCode.value, data.rawAddress.toString())

public actual fun sceKernelCpuSuspendIntr(): UInt =
    wasmLibcPspSceKernelCpuSuspendIntr(pspNapiAddon).toUInt()

public actual fun sceKernelCpuResumeIntr(flags: UInt) {
    wasmLibcPspSceKernelCpuResumeIntr(pspNapiAddon, flags.toInt())
}

public actual fun sceKernelCpuResumeIntrWithSync(flags: UInt) {
    wasmLibcPspSceKernelCpuResumeIntrWithSync(pspNapiAddon, flags.toInt())
}

public actual fun sceKernelIsCpuIntrSuspended(flags: UInt): Int =
    wasmLibcPspSceKernelIsCpuIntrSuspended(pspNapiAddon, flags.toInt())

public actual fun sceKernelIsCpuIntrEnable(): Int =
    wasmLibcPspSceKernelIsCpuIntrEnable(pspNapiAddon)

public actual fun sceKernelLoadModule(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelLoadModule(pspNapiAddon, path.rawAddress.toString(), flags, option.rawAddress.toString()))

public actual fun sceKernelLoadModuleMs(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelLoadModuleMs(pspNapiAddon, path.rawAddress.toString(), flags, option.rawAddress.toString()))

public actual fun sceKernelLoadModuleByID(fid: SceUid, flags: Int, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelLoadModuleByID(pspNapiAddon, fid.value, flags, option.rawAddress.toString()))

public actual fun sceKernelLoadModuleBufferUsbWlan(bufSize: Usize, buf: MutPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelLoadModuleBufferUsbWlan(pspNapiAddon, bufSize.toLong().toString(), buf.rawAddress.toString(), flags, option.rawAddress.toString()))

public actual fun sceKernelStartModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    wasmLibcPspSceKernelStartModule(pspNapiAddon, modId.value, argSize.toLong().toString(), argp.rawAddress.toString(), status.rawAddress.toString(), option.rawAddress.toString())

public actual fun sceKernelStopModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    wasmLibcPspSceKernelStopModule(pspNapiAddon, modId.value, argSize.toLong().toString(), argp.rawAddress.toString(), status.rawAddress.toString(), option.rawAddress.toString())

public actual fun sceKernelUnloadModule(modId: SceUid): Int =
    wasmLibcPspSceKernelUnloadModule(pspNapiAddon, modId.value)

public actual fun sceKernelSelfStopUnloadModule(unknown: Int, argSize: Usize, argp: MutPtr): Int =
    wasmLibcPspSceKernelSelfStopUnloadModule(pspNapiAddon, unknown, argSize.toLong().toString(), argp.rawAddress.toString())

public actual fun sceKernelStopUnloadSelfModule(argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    wasmLibcPspSceKernelStopUnloadSelfModule(pspNapiAddon, argSize.toLong().toString(), argp.rawAddress.toString(), status.rawAddress.toString(), option.rawAddress.toString())

public actual fun sceKernelQueryModuleInfo(modId: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelQueryModuleInfo(pspNapiAddon, modId.value, info.rawAddress.toString())

public actual fun sceKernelGetModuleIdList(readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    wasmLibcPspSceKernelGetModuleIdList(pspNapiAddon, readBuf.rawAddress.toString(), readBufSize, idCount.rawAddress.toString())

public actual fun sceKernelVolatileMemLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    wasmLibcPspSceKernelVolatileMemLock(pspNapiAddon, unk, ptr.rawAddress.toString(), size.rawAddress.toString())

public actual fun sceKernelVolatileMemTryLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    wasmLibcPspSceKernelVolatileMemTryLock(pspNapiAddon, unk, ptr.rawAddress.toString(), size.rawAddress.toString())

public actual fun sceKernelVolatileMemUnlock(unk: Int): Int =
    wasmLibcPspSceKernelVolatileMemUnlock(pspNapiAddon, unk)

public actual fun sceKernelStdin(): SceUid =
    SceUid(wasmLibcPspSceKernelStdin(pspNapiAddon))

public actual fun sceKernelStdout(): SceUid =
    SceUid(wasmLibcPspSceKernelStdout(pspNapiAddon))

public actual fun sceKernelStderr(): SceUid =
    SceUid(wasmLibcPspSceKernelStderr(pspNapiAddon))

public actual fun sceKernelGetThreadmanIdType(uid: SceUid): SceKernelIdListType =
    SceKernelIdListType.fromValue(wasmLibcPspSceKernelGetThreadmanIdType(pspNapiAddon, uid.value).toUInt())

public actual fun sceKernelCreateThread(name: ConstPtr, entry: CFnPtr, initPriority: Int, stackSize: Int, attr: Int, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateThread(pspNapiAddon, name.rawAddress.toString(), entry.rawAddress.toString(), initPriority, stackSize, attr, option.rawAddress.toString()))

public actual fun sceKernelDeleteThread(thid: SceUid): Int =
    wasmLibcPspSceKernelDeleteThread(pspNapiAddon, thid.value)

public actual fun sceKernelStartThread(id: SceUid, argLen: Usize, argP: MutPtr): Int =
    wasmLibcPspSceKernelStartThread(pspNapiAddon, id.value, argLen.toLong().toString(), argP.rawAddress.toString())

public actual fun sceKernelExitThread(status: Int): Int =
    wasmLibcPspSceKernelExitThread(pspNapiAddon, status)

public actual fun sceKernelExitDeleteThread(status: Int): Int =
    wasmLibcPspSceKernelExitDeleteThread(pspNapiAddon, status)

public actual fun sceKernelTerminateThread(thid: SceUid): Int =
    wasmLibcPspSceKernelTerminateThread(pspNapiAddon, thid.value)

public actual fun sceKernelTerminateDeleteThread(thid: SceUid): Int =
    wasmLibcPspSceKernelTerminateDeleteThread(pspNapiAddon, thid.value)

public actual fun sceKernelSuspendDispatchThread(): Int =
    wasmLibcPspSceKernelSuspendDispatchThread(pspNapiAddon)

public actual fun sceKernelResumeDispatchThread(state: Int): Int =
    wasmLibcPspSceKernelResumeDispatchThread(pspNapiAddon, state)

public actual fun sceKernelSleepThread(): Int =
    wasmLibcPspSceKernelSleepThread(pspNapiAddon)

public actual fun sceKernelSleepThreadCB(): Int =
    wasmLibcPspSceKernelSleepThreadCB(pspNapiAddon)

public actual fun sceKernelWakeupThread(thid: SceUid): Int =
    wasmLibcPspSceKernelWakeupThread(pspNapiAddon, thid.value)

public actual fun sceKernelCancelWakeupThread(thid: SceUid): Int =
    wasmLibcPspSceKernelCancelWakeupThread(pspNapiAddon, thid.value)

public actual fun sceKernelSuspendThread(thid: SceUid): Int =
    wasmLibcPspSceKernelSuspendThread(pspNapiAddon, thid.value)

public actual fun sceKernelResumeThread(thid: SceUid): Int =
    wasmLibcPspSceKernelResumeThread(pspNapiAddon, thid.value)

public actual fun sceKernelWaitThreadEnd(thid: SceUid, timeout: MutPtr): Int =
    wasmLibcPspSceKernelWaitThreadEnd(pspNapiAddon, thid.value, timeout.rawAddress.toString())

public actual fun sceKernelWaitThreadEndCB(thid: SceUid, timeout: MutPtr): Int =
    wasmLibcPspSceKernelWaitThreadEndCB(pspNapiAddon, thid.value, timeout.rawAddress.toString())

public actual fun sceKernelDelayThread(delay: UInt): Int =
    wasmLibcPspSceKernelDelayThread(pspNapiAddon, delay.toInt())

public actual fun sceKernelDelayThreadCB(delay: UInt): Int =
    wasmLibcPspSceKernelDelayThreadCB(pspNapiAddon, delay.toInt())

public actual fun sceKernelDelaySysClockThread(delay: MutPtr): Int =
    wasmLibcPspSceKernelDelaySysClockThread(pspNapiAddon, delay.rawAddress.toString())

public actual fun sceKernelDelaySysClockThreadCB(delay: MutPtr): Int =
    wasmLibcPspSceKernelDelaySysClockThreadCB(pspNapiAddon, delay.rawAddress.toString())

public actual fun sceKernelChangeCurrentThreadAttr(unknown: Int, attr: Int): Int =
    wasmLibcPspSceKernelChangeCurrentThreadAttr(pspNapiAddon, unknown, attr)

public actual fun sceKernelChangeThreadPriority(thid: SceUid, priority: Int): Int =
    wasmLibcPspSceKernelChangeThreadPriority(pspNapiAddon, thid.value, priority)

public actual fun sceKernelRotateThreadReadyQueue(priority: Int): Int =
    wasmLibcPspSceKernelRotateThreadReadyQueue(pspNapiAddon, priority)

public actual fun sceKernelReleaseWaitThread(thid: SceUid): Int =
    wasmLibcPspSceKernelReleaseWaitThread(pspNapiAddon, thid.value)

public actual fun sceKernelGetThreadId(): Int =
    wasmLibcPspSceKernelGetThreadId(pspNapiAddon)

public actual fun sceKernelGetThreadCurrentPriority(): Int =
    wasmLibcPspSceKernelGetThreadCurrentPriority(pspNapiAddon)

public actual fun sceKernelGetThreadExitStatus(thid: SceUid): Int =
    wasmLibcPspSceKernelGetThreadExitStatus(pspNapiAddon, thid.value)

public actual fun sceKernelCheckThreadStack(): Int =
    wasmLibcPspSceKernelCheckThreadStack(pspNapiAddon)

public actual fun sceKernelGetThreadStackFreeSize(thid: SceUid): Int =
    wasmLibcPspSceKernelGetThreadStackFreeSize(pspNapiAddon, thid.value)

public actual fun sceKernelReferThreadStatus(thid: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferThreadStatus(pspNapiAddon, thid.value, info.rawAddress.toString())

public actual fun sceKernelReferThreadRunStatus(thid: SceUid, status: MutPtr): Int =
    wasmLibcPspSceKernelReferThreadRunStatus(pspNapiAddon, thid.value, status.rawAddress.toString())

public actual fun sceKernelCreateSema(name: ConstPtr, attr: UInt, initVal: Int, maxVal: Int, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateSema(pspNapiAddon, name.rawAddress.toString(), attr.toInt(), initVal, maxVal, option.rawAddress.toString()))

public actual fun sceKernelDeleteSema(semaId: SceUid): Int =
    wasmLibcPspSceKernelDeleteSema(pspNapiAddon, semaId.value)

public actual fun sceKernelSignalSema(semaId: SceUid, signal: Int): Int =
    wasmLibcPspSceKernelSignalSema(pspNapiAddon, semaId.value, signal)

public actual fun sceKernelWaitSema(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    wasmLibcPspSceKernelWaitSema(pspNapiAddon, semaId.value, signal, timeout.rawAddress.toString())

public actual fun sceKernelWaitSemaCB(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    wasmLibcPspSceKernelWaitSemaCB(pspNapiAddon, semaId.value, signal, timeout.rawAddress.toString())

public actual fun sceKernelPollSema(semaId: SceUid, signal: Int): Int =
    wasmLibcPspSceKernelPollSema(pspNapiAddon, semaId.value, signal)

public actual fun sceKernelReferSemaStatus(semaId: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferSemaStatus(pspNapiAddon, semaId.value, info.rawAddress.toString())

public actual fun sceKernelCreateEventFlag(name: ConstPtr, attr: Int, bits: Int, opt: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateEventFlag(pspNapiAddon, name.rawAddress.toString(), attr, bits, opt.rawAddress.toString()))

public actual fun sceKernelSetEventFlag(evId: SceUid, bits: UInt): Int =
    wasmLibcPspSceKernelSetEventFlag(pspNapiAddon, evId.value, bits.toInt())

public actual fun sceKernelClearEventFlag(evId: SceUid, bits: UInt): Int =
    wasmLibcPspSceKernelClearEventFlag(pspNapiAddon, evId.value, bits.toInt())

public actual fun sceKernelPollEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr): Int =
    wasmLibcPspSceKernelPollEventFlag(pspNapiAddon, evId.value, bits.toInt(), wait, outBits.rawAddress.toString())

public actual fun sceKernelWaitEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelWaitEventFlag(pspNapiAddon, evId.value, bits.toInt(), wait, outBits.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelWaitEventFlagCB(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelWaitEventFlagCB(pspNapiAddon, evId.value, bits.toInt(), wait, outBits.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelDeleteEventFlag(evId: SceUid): Int =
    wasmLibcPspSceKernelDeleteEventFlag(pspNapiAddon, evId.value)

public actual fun sceKernelReferEventFlagStatus(event: SceUid, status: MutPtr): Int =
    wasmLibcPspSceKernelReferEventFlagStatus(pspNapiAddon, event.value, status.rawAddress.toString())

public actual fun sceKernelCreateMbx(name: ConstPtr, attr: UInt, option: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateMbx(pspNapiAddon, name.rawAddress.toString(), attr.toInt(), option.rawAddress.toString()))

public actual fun sceKernelDeleteMbx(mbxId: SceUid): Int =
    wasmLibcPspSceKernelDeleteMbx(pspNapiAddon, mbxId.value)

public actual fun sceKernelSendMbx(mbxId: SceUid, message: MutPtr): Int =
    wasmLibcPspSceKernelSendMbx(pspNapiAddon, mbxId.value, message.rawAddress.toString())

public actual fun sceKernelReceiveMbx(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelReceiveMbx(pspNapiAddon, mbxId.value, message.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelReceiveMbxCB(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelReceiveMbxCB(pspNapiAddon, mbxId.value, message.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelPollMbx(mbxId: SceUid, pmessage: MutPtr): Int =
    wasmLibcPspSceKernelPollMbx(pspNapiAddon, mbxId.value, pmessage.rawAddress.toString())

public actual fun sceKernelCancelReceiveMbx(mbxId: SceUid, num: MutPtr): Int =
    wasmLibcPspSceKernelCancelReceiveMbx(pspNapiAddon, mbxId.value, num.rawAddress.toString())

public actual fun sceKernelReferMbxStatus(mbxId: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferMbxStatus(pspNapiAddon, mbxId.value, info.rawAddress.toString())

public actual fun sceKernelSetAlarm(clock: UInt, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelSetAlarm(pspNapiAddon, clock.toInt(), handler.rawAddress.toString(), common.rawAddress.toString()))

public actual fun sceKernelSetSysClockAlarm(clock: MutPtr, handler: MutPtr, common: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelSetSysClockAlarm(pspNapiAddon, clock.rawAddress.toString(), handler.rawAddress.toString(), common.rawAddress.toString()))

public actual fun sceKernelCancelAlarm(alarmId: SceUid): Int =
    wasmLibcPspSceKernelCancelAlarm(pspNapiAddon, alarmId.value)

public actual fun sceKernelReferAlarmStatus(alarmId: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferAlarmStatus(pspNapiAddon, alarmId.value, info.rawAddress.toString())

public actual fun sceKernelCreateCallback(name: ConstPtr, func: CFnPtr, arg: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateCallback(pspNapiAddon, name.rawAddress.toString(), func.rawAddress.toString(), arg.rawAddress.toString()))

public actual fun sceKernelReferCallbackStatus(cb: SceUid, status: MutPtr): Int =
    wasmLibcPspSceKernelReferCallbackStatus(pspNapiAddon, cb.value, status.rawAddress.toString())

public actual fun sceKernelDeleteCallback(cb: SceUid): Int =
    wasmLibcPspSceKernelDeleteCallback(pspNapiAddon, cb.value)

public actual fun sceKernelNotifyCallback(cb: SceUid, arg2: Int): Int =
    wasmLibcPspSceKernelNotifyCallback(pspNapiAddon, cb.value, arg2)

public actual fun sceKernelCancelCallback(cb: SceUid): Int =
    wasmLibcPspSceKernelCancelCallback(pspNapiAddon, cb.value)

public actual fun sceKernelGetCallbackCount(cb: SceUid): Int =
    wasmLibcPspSceKernelGetCallbackCount(pspNapiAddon, cb.value)

public actual fun sceKernelCheckCallback(): Int =
    wasmLibcPspSceKernelCheckCallback(pspNapiAddon)

public actual fun sceKernelGetThreadmanIdList(type: SceKernelIdListType, readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    wasmLibcPspSceKernelGetThreadmanIdList(pspNapiAddon, type.toInt(), readBuf.rawAddress.toString(), readBufSize, idCount.rawAddress.toString())

public actual fun sceKernelReferSystemStatus(status: MutPtr): Int =
    wasmLibcPspSceKernelReferSystemStatus(pspNapiAddon, status.rawAddress.toString())

public actual fun sceKernelCreateMsgPipe(name: ConstPtr, part: Int, attr: Int, unk1: MutPtr, opt: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateMsgPipe(pspNapiAddon, name.rawAddress.toString(), part, attr, unk1.rawAddress.toString(), opt.rawAddress.toString()))

public actual fun sceKernelDeleteMsgPipe(uid: SceUid): Int =
    wasmLibcPspSceKernelDeleteMsgPipe(pspNapiAddon, uid.value)

public actual fun sceKernelSendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelSendMsgPipe(pspNapiAddon, uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelSendMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelSendMsgPipeCB(pspNapiAddon, uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelTrySendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    wasmLibcPspSceKernelTrySendMsgPipe(pspNapiAddon, uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString())

public actual fun sceKernelReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelReceiveMsgPipe(pspNapiAddon, uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelReceiveMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelReceiveMsgPipeCB(pspNapiAddon, uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelTryReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    wasmLibcPspSceKernelTryReceiveMsgPipe(pspNapiAddon, uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString())

public actual fun sceKernelCancelMsgPipe(uid: SceUid, send: MutPtr, recv: MutPtr): Int =
    wasmLibcPspSceKernelCancelMsgPipe(pspNapiAddon, uid.value, send.rawAddress.toString(), recv.rawAddress.toString())

public actual fun sceKernelReferMsgPipeStatus(uid: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferMsgPipeStatus(pspNapiAddon, uid.value, info.rawAddress.toString())

public actual fun sceKernelCreateVpl(name: ConstPtr, part: Int, attr: Int, size: UInt, opt: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateVpl(pspNapiAddon, name.rawAddress.toString(), part, attr, size.toInt(), opt.rawAddress.toString()))

public actual fun sceKernelDeleteVpl(uid: SceUid): Int =
    wasmLibcPspSceKernelDeleteVpl(pspNapiAddon, uid.value)

public actual fun sceKernelAllocateVpl(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelAllocateVpl(pspNapiAddon, uid.value, size.toInt(), data.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelAllocateVplCB(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelAllocateVplCB(pspNapiAddon, uid.value, size.toInt(), data.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelTryAllocateVpl(uid: SceUid, size: UInt, data: MutPtr): Int =
    wasmLibcPspSceKernelTryAllocateVpl(pspNapiAddon, uid.value, size.toInt(), data.rawAddress.toString())

public actual fun sceKernelFreeVpl(uid: SceUid, data: MutPtr): Int =
    wasmLibcPspSceKernelFreeVpl(pspNapiAddon, uid.value, data.rawAddress.toString())

public actual fun sceKernelCancelVpl(uid: SceUid, num: MutPtr): Int =
    wasmLibcPspSceKernelCancelVpl(pspNapiAddon, uid.value, num.rawAddress.toString())

public actual fun sceKernelReferVplStatus(uid: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferVplStatus(pspNapiAddon, uid.value, info.rawAddress.toString())

public actual fun sceKernelCreateFpl(name: ConstPtr, part: Int, attr: Int, size: UInt, blocks: UInt, opt: MutPtr): Int =
    wasmLibcPspSceKernelCreateFpl(pspNapiAddon, name.rawAddress.toString(), part, attr, size.toInt(), blocks.toInt(), opt.rawAddress.toString())

public actual fun sceKernelDeleteFpl(uid: SceUid): Int =
    wasmLibcPspSceKernelDeleteFpl(pspNapiAddon, uid.value)

public actual fun sceKernelAllocateFpl(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelAllocateFpl(pspNapiAddon, uid.value, data.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelAllocateFplCB(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    wasmLibcPspSceKernelAllocateFplCB(pspNapiAddon, uid.value, data.rawAddress.toString(), timeout.rawAddress.toString())

public actual fun sceKernelTryAllocateFpl(uid: SceUid, data: MutPtr): Int =
    wasmLibcPspSceKernelTryAllocateFpl(pspNapiAddon, uid.value, data.rawAddress.toString())

public actual fun sceKernelFreeFpl(uid: SceUid, data: MutPtr): Int =
    wasmLibcPspSceKernelFreeFpl(pspNapiAddon, uid.value, data.rawAddress.toString())

public actual fun sceKernelCancelFpl(uid: SceUid, pnum: MutPtr): Int =
    wasmLibcPspSceKernelCancelFpl(pspNapiAddon, uid.value, pnum.rawAddress.toString())

public actual fun sceKernelReferFplStatus(uid: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferFplStatus(pspNapiAddon, uid.value, info.rawAddress.toString())

public actual fun sceKernelUSec2SysClock(usec: UInt, clock: MutPtr): Int =
    wasmLibcPspSceKernelUSec2SysClock(pspNapiAddon, usec.toInt(), clock.rawAddress.toString())

public actual fun sceKernelUSec2SysClockWide(usec: UInt): Long =
    wasmLibcPspSceKernelUSec2SysClockWide(pspNapiAddon, usec.toInt()).toLong()

public actual fun sceKernelSysClock2USec(clock: MutPtr, low: MutPtr, high: MutPtr): Int =
    wasmLibcPspSceKernelSysClock2USec(pspNapiAddon, clock.rawAddress.toString(), low.rawAddress.toString(), high.rawAddress.toString())

public actual fun sceKernelSysClock2USecWide(clock: Long, low: MutPtr, high: MutPtr): Int =
    wasmLibcPspSceKernelSysClock2USecWide(pspNapiAddon, clock.toString(), low.rawAddress.toString(), high.rawAddress.toString())

public actual fun sceKernelGetSystemTime(time: MutPtr): Int =
    wasmLibcPspSceKernelGetSystemTime(pspNapiAddon, time.rawAddress.toString())

public actual fun sceKernelGetSystemTimeWide(): Long =
    wasmLibcPspSceKernelGetSystemTimeWide(pspNapiAddon).toLong()

public actual fun sceKernelGetSystemTimeLow(): UInt =
    wasmLibcPspSceKernelGetSystemTimeLow(pspNapiAddon).toUInt()

public actual fun sceKernelCreateVTimer(name: ConstPtr, opt: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelCreateVTimer(pspNapiAddon, name.rawAddress.toString(), opt.rawAddress.toString()))

public actual fun sceKernelDeleteVTimer(uid: SceUid): Int =
    wasmLibcPspSceKernelDeleteVTimer(pspNapiAddon, uid.value)

public actual fun sceKernelGetVTimerBase(uid: SceUid, base: MutPtr): Int =
    wasmLibcPspSceKernelGetVTimerBase(pspNapiAddon, uid.value, base.rawAddress.toString())

public actual fun sceKernelGetVTimerBaseWide(uid: SceUid): Long =
    wasmLibcPspSceKernelGetVTimerBaseWide(pspNapiAddon, uid.value).toLong()

public actual fun sceKernelGetVTimerTime(uid: SceUid, time: MutPtr): Int =
    wasmLibcPspSceKernelGetVTimerTime(pspNapiAddon, uid.value, time.rawAddress.toString())

public actual fun sceKernelGetVTimerTimeWide(uid: SceUid): Long =
    wasmLibcPspSceKernelGetVTimerTimeWide(pspNapiAddon, uid.value).toLong()

public actual fun sceKernelSetVTimerTime(uid: SceUid, time: MutPtr): Int =
    wasmLibcPspSceKernelSetVTimerTime(pspNapiAddon, uid.value, time.rawAddress.toString())

public actual fun sceKernelSetVTimerTimeWide(uid: SceUid, time: Long): Long =
    wasmLibcPspSceKernelSetVTimerTimeWide(pspNapiAddon, uid.value, time.toString()).toLong()

public actual fun sceKernelStartVTimer(uid: SceUid): Int =
    wasmLibcPspSceKernelStartVTimer(pspNapiAddon, uid.value)

public actual fun sceKernelStopVTimer(uid: SceUid): Int =
    wasmLibcPspSceKernelStopVTimer(pspNapiAddon, uid.value)

public actual fun sceKernelSetVTimerHandler(uid: SceUid, time: MutPtr, handler: CFnPtr, common: MutPtr): Int =
    wasmLibcPspSceKernelSetVTimerHandler(pspNapiAddon, uid.value, time.rawAddress.toString(), handler.rawAddress.toString(), common.rawAddress.toString())

public actual fun sceKernelSetVTimerHandlerWide(uid: SceUid, time: Long, handler: CFnPtr, common: MutPtr): Int =
    wasmLibcPspSceKernelSetVTimerHandlerWide(pspNapiAddon, uid.value, time.toString(), handler.rawAddress.toString(), common.rawAddress.toString())

public actual fun sceKernelCancelVTimerHandler(uid: SceUid): Int =
    wasmLibcPspSceKernelCancelVTimerHandler(pspNapiAddon, uid.value)

public actual fun sceKernelReferVTimerStatus(uid: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferVTimerStatus(pspNapiAddon, uid.value, info.rawAddress.toString())

public actual fun sceKernelRegisterThreadEventHandler(name: ConstPtr, threadId: SceUid, mask: Int, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid(wasmLibcPspSceKernelRegisterThreadEventHandler(pspNapiAddon, name.rawAddress.toString(), threadId.value, mask, handler.rawAddress.toString(), common.rawAddress.toString()))

public actual fun sceKernelReleaseThreadEventHandler(uid: SceUid): Int =
    wasmLibcPspSceKernelReleaseThreadEventHandler(pspNapiAddon, uid.value)

public actual fun sceKernelReferThreadEventHandlerStatus(uid: SceUid, info: MutPtr): Int =
    wasmLibcPspSceKernelReferThreadEventHandlerStatus(pspNapiAddon, uid.value, info.rawAddress.toString())

public actual fun sceKernelReferThreadProfiler(): MutPtr =
    MutPtr(wasmLibcPspSceKernelReferThreadProfiler(pspNapiAddon).toLong())

public actual fun sceKernelReferGlobalProfiler(): MutPtr =
    MutPtr(wasmLibcPspSceKernelReferGlobalProfiler(pspNapiAddon).toLong())

public actual fun sceUsbStart(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    wasmLibcPspSceUsbStart(pspNapiAddon, driverName.rawAddress.toString(), size, args.rawAddress.toString())

public actual fun sceUsbStop(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    wasmLibcPspSceUsbStop(pspNapiAddon, driverName.rawAddress.toString(), size, args.rawAddress.toString())

public actual fun sceUsbActivate(pid: UInt): Int =
    wasmLibcPspSceUsbActivate(pspNapiAddon, pid.toInt())

public actual fun sceUsbDeactivate(pid: UInt): Int =
    wasmLibcPspSceUsbDeactivate(pspNapiAddon, pid.toInt())

public actual fun sceUsbGetState(): Int =
    wasmLibcPspSceUsbGetState(pspNapiAddon)

public actual fun sceUsbGetDrvState(driverName: ConstPtr): Int =
    wasmLibcPspSceUsbGetDrvState(pspNapiAddon, driverName.rawAddress.toString())

public actual fun sceUsbCamSetupStill(param: MutPtr): Int =
    wasmLibcPspSceUsbCamSetupStill(pspNapiAddon, param.rawAddress.toString())

public actual fun sceUsbCamSetupStillEx(param: MutPtr): Int =
    wasmLibcPspSceUsbCamSetupStillEx(pspNapiAddon, param.rawAddress.toString())

public actual fun sceUsbCamStillInputBlocking(buf: MutPtr, size: Usize): Int =
    wasmLibcPspSceUsbCamStillInputBlocking(pspNapiAddon, buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceUsbCamStillInput(buf: MutPtr, size: Usize): Int =
    wasmLibcPspSceUsbCamStillInput(pspNapiAddon, buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceUsbCamStillWaitInputEnd(): Int =
    wasmLibcPspSceUsbCamStillWaitInputEnd(pspNapiAddon)

public actual fun sceUsbCamStillPollInputEnd(): Int =
    wasmLibcPspSceUsbCamStillPollInputEnd(pspNapiAddon)

public actual fun sceUsbCamStillCancelInput(): Int =
    wasmLibcPspSceUsbCamStillCancelInput(pspNapiAddon)

public actual fun sceUsbCamStillGetInputLength(): Int =
    wasmLibcPspSceUsbCamStillGetInputLength(pspNapiAddon)

public actual fun sceUsbCamSetupVideo(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    wasmLibcPspSceUsbCamSetupVideo(pspNapiAddon, param.rawAddress.toString(), workArea.rawAddress.toString(), workAreaSize)

public actual fun sceUsbCamSetupVideoEx(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    wasmLibcPspSceUsbCamSetupVideoEx(pspNapiAddon, param.rawAddress.toString(), workArea.rawAddress.toString(), workAreaSize)

public actual fun sceUsbCamStartVideo(): Int =
    wasmLibcPspSceUsbCamStartVideo(pspNapiAddon)

public actual fun sceUsbCamStopVideo(): Int =
    wasmLibcPspSceUsbCamStopVideo(pspNapiAddon)

public actual fun sceUsbCamReadVideoFrameBlocking(buf: MutPtr, size: Usize): Int =
    wasmLibcPspSceUsbCamReadVideoFrameBlocking(pspNapiAddon, buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceUsbCamReadVideoFrame(buf: MutPtr, size: Usize): Int =
    wasmLibcPspSceUsbCamReadVideoFrame(pspNapiAddon, buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceUsbCamWaitReadVideoFrameEnd(): Int =
    wasmLibcPspSceUsbCamWaitReadVideoFrameEnd(pspNapiAddon)

public actual fun sceUsbCamPollReadVideoFrameEnd(): Int =
    wasmLibcPspSceUsbCamPollReadVideoFrameEnd(pspNapiAddon)

public actual fun sceUsbCamGetReadVideoFrameSize(): Int =
    wasmLibcPspSceUsbCamGetReadVideoFrameSize(pspNapiAddon)

public actual fun sceUsbCamSetSaturation(saturation: Int): Int =
    wasmLibcPspSceUsbCamSetSaturation(pspNapiAddon, saturation)

public actual fun sceUsbCamSetBrightness(brightness: Int): Int =
    wasmLibcPspSceUsbCamSetBrightness(pspNapiAddon, brightness)

public actual fun sceUsbCamSetContrast(contrast: Int): Int =
    wasmLibcPspSceUsbCamSetContrast(pspNapiAddon, contrast)

public actual fun sceUsbCamSetSharpness(sharpness: Int): Int =
    wasmLibcPspSceUsbCamSetSharpness(pspNapiAddon, sharpness)

public actual fun sceUsbCamSetImageEffectMode(effectMode: UsbCamEffectMode): Int =
    wasmLibcPspSceUsbCamSetImageEffectMode(pspNapiAddon, effectMode.toInt())

public actual fun sceUsbCamSetEvLevel(exposureLevel: UsbCamEvLevel): Int =
    wasmLibcPspSceUsbCamSetEvLevel(pspNapiAddon, exposureLevel.toInt())

public actual fun sceUsbCamSetReverseMode(reverseFlags: Int): Int =
    wasmLibcPspSceUsbCamSetReverseMode(pspNapiAddon, reverseFlags)

public actual fun sceUsbCamSetZoom(zoom: Int): Int =
    wasmLibcPspSceUsbCamSetZoom(pspNapiAddon, zoom)

public actual fun sceUsbCamGetSaturation(saturation: MutPtr): Int =
    wasmLibcPspSceUsbCamGetSaturation(pspNapiAddon, saturation.rawAddress.toString())

public actual fun sceUsbCamGetBrightness(brightness: MutPtr): Int =
    wasmLibcPspSceUsbCamGetBrightness(pspNapiAddon, brightness.rawAddress.toString())

public actual fun sceUsbCamGetContrast(contrast: MutPtr): Int =
    wasmLibcPspSceUsbCamGetContrast(pspNapiAddon, contrast.rawAddress.toString())

public actual fun sceUsbCamGetSharpness(sharpness: MutPtr): Int =
    wasmLibcPspSceUsbCamGetSharpness(pspNapiAddon, sharpness.rawAddress.toString())

public actual fun sceUsbCamGetImageEffectMode(effectMode: MutPtr): Int =
    wasmLibcPspSceUsbCamGetImageEffectMode(pspNapiAddon, effectMode.rawAddress.toString())

public actual fun sceUsbCamGetEvLevel(exposureLevel: MutPtr): Int =
    wasmLibcPspSceUsbCamGetEvLevel(pspNapiAddon, exposureLevel.rawAddress.toString())

public actual fun sceUsbCamGetReverseMode(reverseFlags: MutPtr): Int =
    wasmLibcPspSceUsbCamGetReverseMode(pspNapiAddon, reverseFlags.rawAddress.toString())

public actual fun sceUsbCamGetZoom(zoom: MutPtr): Int =
    wasmLibcPspSceUsbCamGetZoom(pspNapiAddon, zoom.rawAddress.toString())

public actual fun sceUsbCamAutoImageReverseSW(on: Int): Int =
    wasmLibcPspSceUsbCamAutoImageReverseSW(pspNapiAddon, on)

public actual fun sceUsbCamGetAutoImageReverseState(): Int =
    wasmLibcPspSceUsbCamGetAutoImageReverseState(pspNapiAddon)

public actual fun sceUsbCamGetLensDirection(): Int =
    wasmLibcPspSceUsbCamGetLensDirection(pspNapiAddon)

public actual fun sceUsbstorBootRegisterNotify(eventFlag: SceUid): Int =
    wasmLibcPspSceUsbstorBootRegisterNotify(pspNapiAddon, eventFlag.value)

public actual fun sceUsbstorBootUnregisterNotify(eventFlag: UInt): Int =
    wasmLibcPspSceUsbstorBootUnregisterNotify(pspNapiAddon, eventFlag.toInt())

public actual fun sceUsbstorBootSetCapacity(size: UInt): Int =
    wasmLibcPspSceUsbstorBootSetCapacity(pspNapiAddon, size.toInt())

public actual fun scePowerRegisterCallback(slot: Int, cbid: SceUid): Int =
    wasmLibcPspScePowerRegisterCallback(pspNapiAddon, slot, cbid.value)

public actual fun scePowerUnregisterCallback(slot: Int): Int =
    wasmLibcPspScePowerUnregisterCallback(pspNapiAddon, slot)

public actual fun scePowerIsPowerOnline(): Int =
    wasmLibcPspScePowerIsPowerOnline(pspNapiAddon)

public actual fun scePowerIsBatteryExist(): Int =
    wasmLibcPspScePowerIsBatteryExist(pspNapiAddon)

public actual fun scePowerIsBatteryCharging(): Int =
    wasmLibcPspScePowerIsBatteryCharging(pspNapiAddon)

public actual fun scePowerGetBatteryChargingStatus(): Int =
    wasmLibcPspScePowerGetBatteryChargingStatus(pspNapiAddon)

public actual fun scePowerIsLowBattery(): Int =
    wasmLibcPspScePowerIsLowBattery(pspNapiAddon)

public actual fun scePowerGetBatteryLifePercent(): Int =
    wasmLibcPspScePowerGetBatteryLifePercent(pspNapiAddon)

public actual fun scePowerGetBatteryLifeTime(): Int =
    wasmLibcPspScePowerGetBatteryLifeTime(pspNapiAddon)

public actual fun scePowerGetBatteryTemp(): Int =
    wasmLibcPspScePowerGetBatteryTemp(pspNapiAddon)

public actual fun scePowerGetBatteryElec(): Int =
    wasmLibcPspScePowerGetBatteryElec(pspNapiAddon)

public actual fun scePowerGetBatteryVolt(): Int =
    wasmLibcPspScePowerGetBatteryVolt(pspNapiAddon)

public actual fun scePowerSetCpuClockFrequency(cpufreq: Int): Int =
    wasmLibcPspScePowerSetCpuClockFrequency(pspNapiAddon, cpufreq)

public actual fun scePowerSetBusClockFrequency(busfreq: Int): Int =
    wasmLibcPspScePowerSetBusClockFrequency(pspNapiAddon, busfreq)

public actual fun scePowerGetCpuClockFrequency(): Int =
    wasmLibcPspScePowerGetCpuClockFrequency(pspNapiAddon)

public actual fun scePowerGetCpuClockFrequencyInt(): Int =
    wasmLibcPspScePowerGetCpuClockFrequencyInt(pspNapiAddon)

public actual fun scePowerGetCpuClockFrequencyFloat(): Float =
    wasmLibcPspScePowerGetCpuClockFrequencyFloat(pspNapiAddon).toFloat()

public actual fun scePowerGetBusClockFrequency(): Int =
    wasmLibcPspScePowerGetBusClockFrequency(pspNapiAddon)

public actual fun scePowerGetBusClockFrequencyInt(): Int =
    wasmLibcPspScePowerGetBusClockFrequencyInt(pspNapiAddon)

public actual fun scePowerGetBusClockFrequencyFloat(): Float =
    wasmLibcPspScePowerGetBusClockFrequencyFloat(pspNapiAddon).toFloat()

public actual fun scePowerSetClockFrequency(pllfreq: Int, cpufreq: Int, busfreq: Int): Int =
    wasmLibcPspScePowerSetClockFrequency(pspNapiAddon, pllfreq, cpufreq, busfreq)

public actual fun scePowerLock(unknown: Int): Int =
    wasmLibcPspScePowerLock(pspNapiAddon, unknown)

public actual fun scePowerUnlock(unknown: Int): Int =
    wasmLibcPspScePowerUnlock(pspNapiAddon, unknown)

public actual fun scePowerTick(t: PowerTick): Int =
    wasmLibcPspScePowerTick(pspNapiAddon, t.toInt())

public actual fun scePowerGetIdleTimer(): Int =
    wasmLibcPspScePowerGetIdleTimer(pspNapiAddon)

public actual fun scePowerIdleTimerEnable(unknown: Int): Int =
    wasmLibcPspScePowerIdleTimerEnable(pspNapiAddon, unknown)

public actual fun scePowerIdleTimerDisable(unknown: Int): Int =
    wasmLibcPspScePowerIdleTimerDisable(pspNapiAddon, unknown)

public actual fun scePowerRequestStandby(): Int =
    wasmLibcPspScePowerRequestStandby(pspNapiAddon)

public actual fun scePowerRequestSuspend(): Int =
    wasmLibcPspScePowerRequestSuspend(pspNapiAddon)

public actual fun sceWlanDevIsPowerOn(): Int =
    wasmLibcPspSceWlanDevIsPowerOn(pspNapiAddon)

public actual fun sceWlanGetSwitchState(): Int =
    wasmLibcPspSceWlanGetSwitchState(pspNapiAddon)

public actual fun sceWlanGetEtherAddr(etherAddr: MutPtr): Int =
    wasmLibcPspSceWlanGetEtherAddr(pspNapiAddon, etherAddr.rawAddress.toString())

public actual fun sceWlanDevAttach(): Int =
    wasmLibcPspSceWlanDevAttach(pspNapiAddon)

public actual fun sceWlanDevDetach(): Int =
    wasmLibcPspSceWlanDevDetach(pspNapiAddon)

public actual fun sceRtcGetTickResolution(): UInt =
    wasmLibcPspSceRtcGetTickResolution(pspNapiAddon).toUInt()

public actual fun sceRtcGetCurrentTick(tick: MutPtr): Int =
    wasmLibcPspSceRtcGetCurrentTick(pspNapiAddon, tick.rawAddress.toString())

public actual fun sceRtcGetCurrentClock(tm: MutPtr, tz: Int): Int =
    wasmLibcPspSceRtcGetCurrentClock(pspNapiAddon, tm.rawAddress.toString(), tz)

public actual fun sceRtcGetCurrentClockLocalTime(tm: MutPtr): Int =
    wasmLibcPspSceRtcGetCurrentClockLocalTime(pspNapiAddon, tm.rawAddress.toString())

public actual fun sceRtcConvertUtcToLocalTime(tickUtc: ConstPtr, tickLocal: MutPtr): Int =
    wasmLibcPspSceRtcConvertUtcToLocalTime(pspNapiAddon, tickUtc.rawAddress.toString(), tickLocal.rawAddress.toString())

public actual fun sceRtcConvertLocalTimeToUTC(tickLocal: ConstPtr, tickUtc: MutPtr): Int =
    wasmLibcPspSceRtcConvertLocalTimeToUTC(pspNapiAddon, tickLocal.rawAddress.toString(), tickUtc.rawAddress.toString())

public actual fun sceRtcIsLeapYear(year: Int): Int =
    wasmLibcPspSceRtcIsLeapYear(pspNapiAddon, year)

public actual fun sceRtcGetDaysInMonth(year: Int, month: Int): Int =
    wasmLibcPspSceRtcGetDaysInMonth(pspNapiAddon, year, month)

public actual fun sceRtcGetDayOfWeek(year: Int, month: Int, day: Int): Int =
    wasmLibcPspSceRtcGetDayOfWeek(pspNapiAddon, year, month, day)

public actual fun sceRtcCheckValid(date: ConstPtr): Int =
    wasmLibcPspSceRtcCheckValid(pspNapiAddon, date.rawAddress.toString())

public actual fun sceRtcSetTick(date: MutPtr, tick: ConstPtr): Int =
    wasmLibcPspSceRtcSetTick(pspNapiAddon, date.rawAddress.toString(), tick.rawAddress.toString())

public actual fun sceRtcGetTick(date: ConstPtr, tick: MutPtr): Int =
    wasmLibcPspSceRtcGetTick(pspNapiAddon, date.rawAddress.toString(), tick.rawAddress.toString())

public actual fun sceRtcCompareTick(tick1: ConstPtr, tick2: ConstPtr): Int =
    wasmLibcPspSceRtcCompareTick(pspNapiAddon, tick1.rawAddress.toString(), tick2.rawAddress.toString())

public actual fun sceRtcTickAddTicks(destTick: MutPtr, srcTick: ConstPtr, numTicks: ULong): Int =
    wasmLibcPspSceRtcTickAddTicks(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numTicks.toLong().toString())

public actual fun sceRtcTickAddMicroseconds(destTick: MutPtr, srcTick: ConstPtr, numMs: ULong): Int =
    wasmLibcPspSceRtcTickAddMicroseconds(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numMs.toLong().toString())

public actual fun sceRtcTickAddSeconds(destTick: MutPtr, srcTick: ConstPtr, numSeconds: ULong): Int =
    wasmLibcPspSceRtcTickAddSeconds(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numSeconds.toLong().toString())

public actual fun sceRtcTickAddMinutes(destTick: MutPtr, srcTick: ConstPtr, numMinutes: ULong): Int =
    wasmLibcPspSceRtcTickAddMinutes(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numMinutes.toLong().toString())

public actual fun sceRtcTickAddHours(destTick: MutPtr, srcTick: ConstPtr, numHours: ULong): Int =
    wasmLibcPspSceRtcTickAddHours(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numHours.toLong().toString())

public actual fun sceRtcTickAddDays(destTick: MutPtr, srcTick: ConstPtr, numDays: ULong): Int =
    wasmLibcPspSceRtcTickAddDays(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numDays.toLong().toString())

public actual fun sceRtcTickAddWeeks(destTick: MutPtr, srcTick: ConstPtr, numWeeks: ULong): Int =
    wasmLibcPspSceRtcTickAddWeeks(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numWeeks.toLong().toString())

public actual fun sceRtcTickAddMonths(destTick: MutPtr, srcTick: ConstPtr, numMonths: ULong): Int =
    wasmLibcPspSceRtcTickAddMonths(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numMonths.toLong().toString())

public actual fun sceRtcTickAddYears(destTick: MutPtr, srcTick: ConstPtr, numYears: ULong): Int =
    wasmLibcPspSceRtcTickAddYears(pspNapiAddon, destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numYears.toLong().toString())

public actual fun sceRtcSetTimeT(date: MutPtr, time: UInt): Int =
    wasmLibcPspSceRtcSetTimeT(pspNapiAddon, date.rawAddress.toString(), time.toInt())

public actual fun sceRtcGetTimeT(date: ConstPtr, time: MutPtr): Int =
    wasmLibcPspSceRtcGetTimeT(pspNapiAddon, date.rawAddress.toString(), time.rawAddress.toString())

public actual fun sceRtcSetTime64T(date: MutPtr, time: ULong): Int =
    wasmLibcPspSceRtcSetTime64T(pspNapiAddon, date.rawAddress.toString(), time.toLong().toString())

public actual fun sceRtcGetTime64T(date: ConstPtr, time: MutPtr): Int =
    wasmLibcPspSceRtcGetTime64T(pspNapiAddon, date.rawAddress.toString(), time.rawAddress.toString())

public actual fun sceRtcSetDosTime(date: MutPtr, dosTime: UInt): Int =
    wasmLibcPspSceRtcSetDosTime(pspNapiAddon, date.rawAddress.toString(), dosTime.toInt())

public actual fun sceRtcGetDosTime(date: MutPtr, dosTime: UInt): Int =
    wasmLibcPspSceRtcGetDosTime(pspNapiAddon, date.rawAddress.toString(), dosTime.toInt())

public actual fun sceRtcSetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    wasmLibcPspSceRtcSetWin32FileTime(pspNapiAddon, date.rawAddress.toString(), time.rawAddress.toString())

public actual fun sceRtcGetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    wasmLibcPspSceRtcGetWin32FileTime(pspNapiAddon, date.rawAddress.toString(), time.rawAddress.toString())

public actual fun sceRtcParseDateTime(destTick: MutPtr, dateString: ConstPtr): Int =
    wasmLibcPspSceRtcParseDateTime(pspNapiAddon, destTick.rawAddress.toString(), dateString.rawAddress.toString())

public actual fun sceRtcFormatRFC3339(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    wasmLibcPspSceRtcFormatRFC3339(pspNapiAddon, pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString(), timeZoneMinutes)

public actual fun sceRtcFormatRFC3339LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    wasmLibcPspSceRtcFormatRFC3339LocalTime(pspNapiAddon, pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString())

public actual fun sceRtcParseRFC3339(pUtc: MutPtr, pszDateTime: ConstPtr): Int =
    wasmLibcPspSceRtcParseRFC3339(pspNapiAddon, pUtc.rawAddress.toString(), pszDateTime.rawAddress.toString())

public actual fun sceRtcFormatRFC2822(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    wasmLibcPspSceRtcFormatRFC2822(pspNapiAddon, pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString(), timeZoneMinutes)

public actual fun sceRtcFormatRFC2822LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    wasmLibcPspSceRtcFormatRFC2822LocalTime(pspNapiAddon, pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString())

public actual fun sceIoOpen(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid(wasmLibcPspSceIoOpen(pspNapiAddon, file.rawAddress.toString(), flags, permissions))

public actual fun sceIoOpenAsync(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid(wasmLibcPspSceIoOpenAsync(pspNapiAddon, file.rawAddress.toString(), flags, permissions))

public actual fun sceIoClose(fd: SceUid): Int =
    wasmLibcPspSceIoClose(pspNapiAddon, fd.value)

public actual fun sceIoCloseAsync(fd: SceUid): Int =
    wasmLibcPspSceIoCloseAsync(pspNapiAddon, fd.value)

public actual fun sceIoRead(fd: SceUid, data: MutPtr, size: UInt): Int =
    wasmLibcPspSceIoRead(pspNapiAddon, fd.value, data.rawAddress.toString(), size.toInt())

public actual fun sceIoReadAsync(fd: SceUid, data: MutPtr, size: UInt): Int =
    wasmLibcPspSceIoReadAsync(pspNapiAddon, fd.value, data.rawAddress.toString(), size.toInt())

public actual fun sceIoWrite(fd: SceUid, data: ConstPtr, size: Usize): Int =
    wasmLibcPspSceIoWrite(pspNapiAddon, fd.value, data.rawAddress.toString(), size.toLong().toString())

public actual fun sceIoWriteAsync(fd: SceUid, data: ConstPtr, size: UInt): Int =
    wasmLibcPspSceIoWriteAsync(pspNapiAddon, fd.value, data.rawAddress.toString(), size.toInt())

public actual fun sceIoLseek(fd: SceUid, offset: Long, whence: IoWhence): Long =
    wasmLibcPspSceIoLseek(pspNapiAddon, fd.value, offset.toString(), whence.toInt()).toLong()

public actual fun sceIoLseekAsync(fd: SceUid, offset: Long, whence: IoWhence): Int =
    wasmLibcPspSceIoLseekAsync(pspNapiAddon, fd.value, offset.toString(), whence.toInt())

public actual fun sceIoLseek32(fd: SceUid, offset: Int, whence: IoWhence): Int =
    wasmLibcPspSceIoLseek32(pspNapiAddon, fd.value, offset, whence.toInt())

public actual fun sceIoLseek32Async(fd: SceUid, offset: Int, whence: IoWhence): Int =
    wasmLibcPspSceIoLseek32Async(pspNapiAddon, fd.value, offset, whence.toInt())

public actual fun sceIoRemove(file: ConstPtr): Int =
    wasmLibcPspSceIoRemove(pspNapiAddon, file.rawAddress.toString())

public actual fun sceIoMkdir(dir: ConstPtr, mode: IoPermissions): Int =
    wasmLibcPspSceIoMkdir(pspNapiAddon, dir.rawAddress.toString(), mode)

public actual fun sceIoRmdir(path: ConstPtr): Int =
    wasmLibcPspSceIoRmdir(pspNapiAddon, path.rawAddress.toString())

public actual fun sceIoChdir(path: ConstPtr): Int =
    wasmLibcPspSceIoChdir(pspNapiAddon, path.rawAddress.toString())

public actual fun sceIoRename(oldname: ConstPtr, newname: ConstPtr): Int =
    wasmLibcPspSceIoRename(pspNapiAddon, oldname.rawAddress.toString(), newname.rawAddress.toString())

public actual fun sceIoDopen(dirname: ConstPtr): SceUid =
    SceUid(wasmLibcPspSceIoDopen(pspNapiAddon, dirname.rawAddress.toString()))

public actual fun sceIoDread(fd: SceUid, dir: MutPtr): Int =
    wasmLibcPspSceIoDread(pspNapiAddon, fd.value, dir.rawAddress.toString())

public actual fun sceIoDclose(fd: SceUid): Int =
    wasmLibcPspSceIoDclose(pspNapiAddon, fd.value)

public actual fun sceIoDevctl(dev: ConstPtr, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    wasmLibcPspSceIoDevctl(pspNapiAddon, dev.rawAddress.toString(), cmd.toInt(), indata.rawAddress.toString(), inlen, outdata.rawAddress.toString(), outlen)

public actual fun sceIoAssign(dev1: ConstPtr, dev2: ConstPtr, dev3: ConstPtr, mode: IoAssignPerms, unk1: MutPtr, unk2: Int): Int =
    wasmLibcPspSceIoAssign(pspNapiAddon, dev1.rawAddress.toString(), dev2.rawAddress.toString(), dev3.rawAddress.toString(), mode.toInt(), unk1.rawAddress.toString(), unk2)

public actual fun sceIoUnassign(dev: ConstPtr): Int =
    wasmLibcPspSceIoUnassign(pspNapiAddon, dev.rawAddress.toString())

public actual fun sceIoGetstat(file: ConstPtr, stat: MutPtr): Int =
    wasmLibcPspSceIoGetstat(pspNapiAddon, file.rawAddress.toString(), stat.rawAddress.toString())

public actual fun sceIoChstat(file: ConstPtr, stat: MutPtr, bits: Int): Int =
    wasmLibcPspSceIoChstat(pspNapiAddon, file.rawAddress.toString(), stat.rawAddress.toString(), bits)

public actual fun sceIoIoctl(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    wasmLibcPspSceIoIoctl(pspNapiAddon, fd.value, cmd.toInt(), indata.rawAddress.toString(), inlen, outdata.rawAddress.toString(), outlen)

public actual fun sceIoIoctlAsync(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    wasmLibcPspSceIoIoctlAsync(pspNapiAddon, fd.value, cmd.toInt(), indata.rawAddress.toString(), inlen, outdata.rawAddress.toString(), outlen)

public actual fun sceIoSync(device: ConstPtr, unk: UInt): Int =
    wasmLibcPspSceIoSync(pspNapiAddon, device.rawAddress.toString(), unk.toInt())

public actual fun sceIoWaitAsync(fd: SceUid, res: MutPtr): Int =
    wasmLibcPspSceIoWaitAsync(pspNapiAddon, fd.value, res.rawAddress.toString())

public actual fun sceIoWaitAsyncCB(fd: SceUid, res: MutPtr): Int =
    wasmLibcPspSceIoWaitAsyncCB(pspNapiAddon, fd.value, res.rawAddress.toString())

public actual fun sceIoPollAsync(fd: SceUid, res: MutPtr): Int =
    wasmLibcPspSceIoPollAsync(pspNapiAddon, fd.value, res.rawAddress.toString())

public actual fun sceIoGetAsyncStat(fd: SceUid, poll: Int, res: MutPtr): Int =
    wasmLibcPspSceIoGetAsyncStat(pspNapiAddon, fd.value, poll, res.rawAddress.toString())

public actual fun sceIoCancel(fd: SceUid): Int =
    wasmLibcPspSceIoCancel(pspNapiAddon, fd.value)

public actual fun sceIoGetDevType(fd: SceUid): Int =
    wasmLibcPspSceIoGetDevType(pspNapiAddon, fd.value)

public actual fun sceIoChangeAsyncPriority(fd: SceUid, pri: Int): Int =
    wasmLibcPspSceIoChangeAsyncPriority(pspNapiAddon, fd.value, pri)

public actual fun sceIoSetAsyncCallback(fd: SceUid, cb: SceUid, argp: MutPtr): Int =
    wasmLibcPspSceIoSetAsyncCallback(pspNapiAddon, fd.value, cb.value, argp.rawAddress.toString())

public actual fun sceJpegInitMJpeg(): Int =
    wasmLibcPspSceJpegInitMJpeg(pspNapiAddon)

public actual fun sceJpegFinishMJpeg(): Int =
    wasmLibcPspSceJpegFinishMJpeg(pspNapiAddon)

public actual fun sceJpegCreateMJpeg(width: Int, height: Int): Int =
    wasmLibcPspSceJpegCreateMJpeg(pspNapiAddon, width, height)

public actual fun sceJpegDeleteMJpeg(): Int =
    wasmLibcPspSceJpegDeleteMJpeg(pspNapiAddon)

public actual fun sceJpegDecodeMJpeg(jpegBuf: MutPtr, size: Usize, rgba: MutPtr, unk: UInt): Int =
    wasmLibcPspSceJpegDecodeMJpeg(pspNapiAddon, jpegBuf.rawAddress.toString(), size.toLong().toString(), rgba.rawAddress.toString(), unk.toInt())

public actual fun sceUmdCheckMedium(): Int =
    wasmLibcPspSceUmdCheckMedium(pspNapiAddon)

public actual fun sceUmdGetDiscInfo(info: MutPtr): Int =
    wasmLibcPspSceUmdGetDiscInfo(pspNapiAddon, info.rawAddress.toString())

public actual fun sceUmdActivate(unit: Int, drive: ConstPtr): Int =
    wasmLibcPspSceUmdActivate(pspNapiAddon, unit, drive.rawAddress.toString())

public actual fun sceUmdDeactivate(unit: Int, drive: ConstPtr): Int =
    wasmLibcPspSceUmdDeactivate(pspNapiAddon, unit, drive.rawAddress.toString())

public actual fun sceUmdWaitDriveStat(state: Int): Int =
    wasmLibcPspSceUmdWaitDriveStat(pspNapiAddon, state)

public actual fun sceUmdWaitDriveStatWithTimer(state: Int, timeout: UInt): Int =
    wasmLibcPspSceUmdWaitDriveStatWithTimer(pspNapiAddon, state, timeout.toInt())

public actual fun sceUmdWaitDriveStatCB(state: Int, timeout: UInt): Int =
    wasmLibcPspSceUmdWaitDriveStatCB(pspNapiAddon, state, timeout.toInt())

public actual fun sceUmdCancelWaitDriveStat(): Int =
    wasmLibcPspSceUmdCancelWaitDriveStat(pspNapiAddon)

public actual fun sceUmdGetDriveStat(): Int =
    wasmLibcPspSceUmdGetDriveStat(pspNapiAddon)

public actual fun sceUmdGetErrorStat(): Int =
    wasmLibcPspSceUmdGetErrorStat(pspNapiAddon)

public actual fun sceUmdRegisterUMDCallBack(cbid: Int): Int =
    wasmLibcPspSceUmdRegisterUMDCallBack(pspNapiAddon, cbid)

public actual fun sceUmdUnRegisterUMDCallBack(cbid: Int): Int =
    wasmLibcPspSceUmdUnRegisterUMDCallBack(pspNapiAddon, cbid)

public actual fun sceUmdReplacePermit(): Int =
    wasmLibcPspSceUmdReplacePermit(pspNapiAddon)

public actual fun sceUmdReplaceProhibit(): Int =
    wasmLibcPspSceUmdReplaceProhibit(pspNapiAddon)

public actual fun sceMpegInit(): Int =
    wasmLibcPspSceMpegInit(pspNapiAddon)

public actual fun sceMpegFinish() {
    wasmLibcPspSceMpegFinish(pspNapiAddon)
}

public actual fun sceMpegRingbufferQueryMemSize(packets: Int): Int =
    wasmLibcPspSceMpegRingbufferQueryMemSize(pspNapiAddon, packets)

public actual fun sceMpegRingbufferConstruct(ringbuffer: MutPtr, packets: Int, data: MutPtr, size: Int, callback: CFnPtr?, cbParam: MutPtr): Int =
    wasmLibcPspSceMpegRingbufferConstruct(pspNapiAddon, ringbuffer.rawAddress.toString(), packets, data.rawAddress.toString(), size, (callback?.rawAddress ?: 0L).toString(), cbParam.rawAddress.toString())

public actual fun sceMpegRingbufferDestruct(ringbuffer: MutPtr) {
    wasmLibcPspSceMpegRingbufferDestruct(pspNapiAddon, ringbuffer.rawAddress.toString())
}

public actual fun sceMpegRingbufferAvailableSize(ringbuffer: MutPtr): Int =
    wasmLibcPspSceMpegRingbufferAvailableSize(pspNapiAddon, ringbuffer.rawAddress.toString())

public actual fun sceMpegRingbufferPut(ringbuffer: MutPtr, numPackets: Int, available: Int): Int =
    wasmLibcPspSceMpegRingbufferPut(pspNapiAddon, ringbuffer.rawAddress.toString(), numPackets, available)

public actual fun sceMpegQueryMemSize(unk: Int): Int =
    wasmLibcPspSceMpegQueryMemSize(pspNapiAddon, unk)

public actual fun sceMpegCreate(handle: SceMpeg, data: MutPtr, size: Int, ringbuffer: MutPtr, frameWidth: Int, unk1: Int, unk2: Int): Int =
    wasmLibcPspSceMpegCreate(pspNapiAddon, handle.value.rawAddress.toString(), data.rawAddress.toString(), size, ringbuffer.rawAddress.toString(), frameWidth, unk1, unk2)

public actual fun sceMpegDelete(handle: SceMpeg) {
    wasmLibcPspSceMpegDelete(pspNapiAddon, handle.value.rawAddress.toString())
}

public actual fun sceMpegQueryStreamOffset(handle: SceMpeg, buffer: MutPtr, offset: MutPtr): Int =
    wasmLibcPspSceMpegQueryStreamOffset(pspNapiAddon, handle.value.rawAddress.toString(), buffer.rawAddress.toString(), offset.rawAddress.toString())

public actual fun sceMpegQueryStreamSize(buffer: MutPtr, size: MutPtr): Int =
    wasmLibcPspSceMpegQueryStreamSize(pspNapiAddon, buffer.rawAddress.toString(), size.rawAddress.toString())

public actual fun sceMpegRegistStream(handle: SceMpeg, streamId: Int, unk: Int): SceMpegStream =
    SceMpegStream(MutPtr(wasmLibcPspSceMpegRegistStream(pspNapiAddon, handle.value.rawAddress.toString(), streamId, unk).toLong()))

public actual fun sceMpegUnRegistStream(handle: SceMpeg, stream: SceMpegStream) {
    wasmLibcPspSceMpegUnRegistStream(pspNapiAddon, handle.value.rawAddress.toString(), stream.value.rawAddress.toString())
}

public actual fun sceMpegFlushAllStream(handle: SceMpeg): Int =
    wasmLibcPspSceMpegFlushAllStream(pspNapiAddon, handle.value.rawAddress.toString())

public actual fun sceMpegMallocAvcEsBuf(handle: SceMpeg): MutPtr =
    MutPtr(wasmLibcPspSceMpegMallocAvcEsBuf(pspNapiAddon, handle.value.rawAddress.toString()).toLong())

public actual fun sceMpegFreeAvcEsBuf(handle: SceMpeg, buf: MutPtr) {
    wasmLibcPspSceMpegFreeAvcEsBuf(pspNapiAddon, handle.value.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun sceMpegQueryAtracEsSize(handle: SceMpeg, esSize: MutPtr, outSize: MutPtr): Int =
    wasmLibcPspSceMpegQueryAtracEsSize(pspNapiAddon, handle.value.rawAddress.toString(), esSize.rawAddress.toString(), outSize.rawAddress.toString())

public actual fun sceMpegInitAu(handle: SceMpeg, esBuffer: MutPtr, au: MutPtr): Int =
    wasmLibcPspSceMpegInitAu(pspNapiAddon, handle.value.rawAddress.toString(), esBuffer.rawAddress.toString(), au.rawAddress.toString())

public actual fun sceMpegGetAvcAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    wasmLibcPspSceMpegGetAvcAu(pspNapiAddon, handle.value.rawAddress.toString(), stream.value.rawAddress.toString(), au.rawAddress.toString(), unk.rawAddress.toString())

public actual fun sceMpegAvcDecodeMode(handle: SceMpeg, mode: MutPtr): Int =
    wasmLibcPspSceMpegAvcDecodeMode(pspNapiAddon, handle.value.rawAddress.toString(), mode.rawAddress.toString())

public actual fun sceMpegAvcDecode(handle: SceMpeg, au: MutPtr, iframeWidth: Int, buffer: MutPtr, init: MutPtr): Int =
    wasmLibcPspSceMpegAvcDecode(pspNapiAddon, handle.value.rawAddress.toString(), au.rawAddress.toString(), iframeWidth, buffer.rawAddress.toString(), init.rawAddress.toString())

public actual fun sceMpegAvcDecodeStop(handle: SceMpeg, frameWidth: Int, buffer: MutPtr, status: MutPtr): Int =
    wasmLibcPspSceMpegAvcDecodeStop(pspNapiAddon, handle.value.rawAddress.toString(), frameWidth, buffer.rawAddress.toString(), status.rawAddress.toString())

public actual fun sceMpegGetAtracAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    wasmLibcPspSceMpegGetAtracAu(pspNapiAddon, handle.value.rawAddress.toString(), stream.value.rawAddress.toString(), au.rawAddress.toString(), unk.rawAddress.toString())

public actual fun sceMpegAtracDecode(handle: SceMpeg, au: MutPtr, buffer: MutPtr, init: Int): Int =
    wasmLibcPspSceMpegAtracDecode(pspNapiAddon, handle.value.rawAddress.toString(), au.rawAddress.toString(), buffer.rawAddress.toString(), init)

public actual fun sceMpegBaseYCrCbCopyVme(yuvBuffer: MutPtr, buffer: MutPtr, type: Int): Int =
    wasmLibcPspSceMpegBaseYCrCbCopyVme(pspNapiAddon, yuvBuffer.rawAddress.toString(), buffer.rawAddress.toString(), type)

public actual fun sceMpegBaseCscInit(width: Int): Int =
    wasmLibcPspSceMpegBaseCscInit(pspNapiAddon, width)

public actual fun sceMpegBaseCscVme(rgbBuffer: MutPtr, rgbBuffer2: MutPtr, width: Int, yCrCbBuffer: MutPtr): Int =
    wasmLibcPspSceMpegBaseCscVme(pspNapiAddon, rgbBuffer.rawAddress.toString(), rgbBuffer2.rawAddress.toString(), width, yCrCbBuffer.rawAddress.toString())

public actual fun sceMpegbaseBea18f91(lli: MutPtr): Int =
    wasmLibcPspSceMpegbaseBea18f91(pspNapiAddon, lli.rawAddress.toString())

public actual fun sceHprmPeekCurrentKey(key: MutPtr): Int =
    wasmLibcPspSceHprmPeekCurrentKey(pspNapiAddon, key.rawAddress.toString())

public actual fun sceHprmPeekLatch(latch: MutPtr): Int =
    wasmLibcPspSceHprmPeekLatch(pspNapiAddon, latch.rawAddress.toString())

public actual fun sceHprmReadLatch(latch: MutPtr): Int =
    wasmLibcPspSceHprmReadLatch(pspNapiAddon, latch.rawAddress.toString())

public actual fun sceHprmIsHeadphoneExist(): Int =
    wasmLibcPspSceHprmIsHeadphoneExist(pspNapiAddon)

public actual fun sceHprmIsRemoteExist(): Int =
    wasmLibcPspSceHprmIsRemoteExist(pspNapiAddon)

public actual fun sceHprmIsMicrophoneExist(): Int =
    wasmLibcPspSceHprmIsMicrophoneExist(pspNapiAddon)

public actual fun sceGuDepthBuffer(zbp: MutPtr, zbw: Int) {
    wasmLibcPspSceGuDepthBuffer(pspNapiAddon, zbp.rawAddress.toString(), zbw)
}

public actual fun sceGuDispBuffer(width: Int, height: Int, dispbp: MutPtr, dispbw: Int) {
    wasmLibcPspSceGuDispBuffer(pspNapiAddon, width, height, dispbp.rawAddress.toString(), dispbw)
}

public actual fun sceGuDrawBuffer(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    wasmLibcPspSceGuDrawBuffer(pspNapiAddon, psm.toInt(), fbp.rawAddress.toString(), fbw)
}

public actual fun sceGuDrawBufferList(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    wasmLibcPspSceGuDrawBufferList(pspNapiAddon, psm.toInt(), fbp.rawAddress.toString(), fbw)
}

public actual fun sceGuDisplay(state: Boolean): Boolean =
    wasmLibcPspSceGuDisplay(pspNapiAddon, state)

public actual fun sceGuDepthFunc(function: DepthFunc) {
    wasmLibcPspSceGuDepthFunc(pspNapiAddon, function.toInt())
}

public actual fun sceGuDepthMask(mask: Int) {
    wasmLibcPspSceGuDepthMask(pspNapiAddon, mask)
}

public actual fun sceGuDepthOffset(offset: Int) {
    wasmLibcPspSceGuDepthOffset(pspNapiAddon, offset)
}

public actual fun sceGuDepthRange(near: Int, far: Int) {
    wasmLibcPspSceGuDepthRange(pspNapiAddon, near, far)
}

public actual fun sceGuFog(near: Float, far: Float, color: UInt) {
    wasmLibcPspSceGuFog(pspNapiAddon, near.toDouble(), far.toDouble(), color.toInt())
}

public actual fun sceGuInit() {
    wasmLibcPspSceGuInit(pspNapiAddon)
}

public actual fun sceGuTerm() {
    wasmLibcPspSceGuTerm(pspNapiAddon)
}

public actual fun sceGuBreak(mode: Int) {
    wasmLibcPspSceGuBreak(pspNapiAddon, mode)
}

public actual fun sceGuContinue() {
    wasmLibcPspSceGuContinue(pspNapiAddon)
}

public actual fun sceGuSetCallback(signal: GuCallbackId, callback: CFnPtr?): CFnPtr? =
    (wasmLibcPspSceGuSetCallback(pspNapiAddon, signal.toInt(), (callback?.rawAddress ?: 0L).toString()).toLong()).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

public actual fun sceGuSignal(behavior: SignalBehavior, signal: Int) {
    wasmLibcPspSceGuSignal(pspNapiAddon, behavior.toInt(), signal)
}

public actual fun sceGuSendCommandf(cmd: GeCommand, argument: Float) {
    wasmLibcPspSceGuSendCommandf(pspNapiAddon, cmd.toInt(), argument.toDouble())
}

public actual fun sceGuSendCommandi(cmd: GeCommand, argument: Int) {
    wasmLibcPspSceGuSendCommandi(pspNapiAddon, cmd.toInt(), argument)
}

public actual fun sceGuGetMemory(size: Int): MutPtr =
    MutPtr(wasmLibcPspSceGuGetMemory(pspNapiAddon, size).toLong())

public actual fun sceGuStart(contextType: GuContextType, list: MutPtr) {
    wasmLibcPspSceGuStart(pspNapiAddon, contextType.toInt(), list.rawAddress.toString())
}

public actual fun sceGuFinish(): Int =
    wasmLibcPspSceGuFinish(pspNapiAddon)

public actual fun sceGuFinishId(id: UInt): Int =
    wasmLibcPspSceGuFinishId(pspNapiAddon, id.toInt())

public actual fun sceGuCallList(list: ConstPtr) {
    wasmLibcPspSceGuCallList(pspNapiAddon, list.rawAddress.toString())
}

public actual fun sceGuCallMode(mode: Int) {
    wasmLibcPspSceGuCallMode(pspNapiAddon, mode)
}

public actual fun sceGuCheckList(): Int =
    wasmLibcPspSceGuCheckList(pspNapiAddon)

public actual fun sceGuSendList(mode: GuQueueMode, list: ConstPtr, context: MutPtr) {
    wasmLibcPspSceGuSendList(pspNapiAddon, mode.toInt(), list.rawAddress.toString(), context.rawAddress.toString())
}

public actual fun sceGuSwapBuffers(): MutPtr =
    MutPtr(wasmLibcPspSceGuSwapBuffers(pspNapiAddon).toLong())

public actual fun sceGuSync(mode: GuSyncMode, behavior: GuSyncBehavior): GeListState =
    GeListState.fromValue(wasmLibcPspSceGuSync(pspNapiAddon, mode.toInt(), behavior.toInt()))

public actual fun sceGuDrawArray(prim: GuPrimitive, vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGuDrawArray(pspNapiAddon, prim.toInt(), vtype, count, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuBeginObject(vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGuBeginObject(pspNapiAddon, vtype, count, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuEndObject() {
    wasmLibcPspSceGuEndObject(pspNapiAddon)
}

public actual fun sceGuSetStatus(state: GuState, status: Int) {
    wasmLibcPspSceGuSetStatus(pspNapiAddon, state.toInt(), status)
}

public actual fun sceGuGetStatus(state: GuState): Boolean =
    wasmLibcPspSceGuGetStatus(pspNapiAddon, state.toInt())

public actual fun sceGuSetAllStatus(status: Int) {
    wasmLibcPspSceGuSetAllStatus(pspNapiAddon, status)
}

public actual fun sceGuGetAllStatus(): Int =
    wasmLibcPspSceGuGetAllStatus(pspNapiAddon)

public actual fun sceGuEnable(state: GuState) {
    wasmLibcPspSceGuEnable(pspNapiAddon, state.toInt())
}

public actual fun sceGuDisable(state: GuState) {
    wasmLibcPspSceGuDisable(pspNapiAddon, state.toInt())
}

public actual fun sceGuLight(light: Int, type: LightType, components: Int, position: ScePspFVector3) {
    val positionLayout = ScePspFVector3.TYPE_LAYOUT
    val positionSize = maxOf(1L, positionLayout.sizeBytes)
    val positionAlign = maxOf(1L, positionLayout.alignBytes)
    var positionAddr = 0L
    try {
        positionAddr = kmAlloc(positionSize, positionAlign)
        positionLayout.writeNative(positionAddr, position)
        wasmLibcPspSceGuLight(pspNapiAddon, light, type.toInt(), components, positionAddr.toString())
    } finally {
        if (positionAddr != 0L) kmDealloc(positionAddr, positionSize, positionAlign)
    }
}

public actual fun sceGuLightAtt(light: Int, atten0: Float, atten1: Float, atten2: Float) {
    wasmLibcPspSceGuLightAtt(pspNapiAddon, light, atten0.toDouble(), atten1.toDouble(), atten2.toDouble())
}

public actual fun sceGuLightColor(light: Int, component: Int, color: UInt) {
    wasmLibcPspSceGuLightColor(pspNapiAddon, light, component, color.toInt())
}

public actual fun sceGuLightMode(mode: LightMode) {
    wasmLibcPspSceGuLightMode(pspNapiAddon, mode.toInt())
}

public actual fun sceGuLightSpot(light: Int, direction: ScePspFVector3, exponent: Float, cutoff: Float) {
    val directionLayout = ScePspFVector3.TYPE_LAYOUT
    val directionSize = maxOf(1L, directionLayout.sizeBytes)
    val directionAlign = maxOf(1L, directionLayout.alignBytes)
    var directionAddr = 0L
    try {
        directionAddr = kmAlloc(directionSize, directionAlign)
        directionLayout.writeNative(directionAddr, direction)
        wasmLibcPspSceGuLightSpot(pspNapiAddon, light, directionAddr.toString(), exponent.toDouble(), cutoff.toDouble())
    } finally {
        if (directionAddr != 0L) kmDealloc(directionAddr, directionSize, directionAlign)
    }
}

public actual fun sceGuClear(flags: Int) {
    wasmLibcPspSceGuClear(pspNapiAddon, flags)
}

public actual fun sceGuClearColor(color: UInt) {
    wasmLibcPspSceGuClearColor(pspNapiAddon, color.toInt())
}

public actual fun sceGuClearDepth(depth: UInt) {
    wasmLibcPspSceGuClearDepth(pspNapiAddon, depth.toInt())
}

public actual fun sceGuClearStencil(stencil: UInt) {
    wasmLibcPspSceGuClearStencil(pspNapiAddon, stencil.toInt())
}

public actual fun sceGuPixelMask(mask: UInt) {
    wasmLibcPspSceGuPixelMask(pspNapiAddon, mask.toInt())
}

public actual fun sceGuColor(color: UInt) {
    wasmLibcPspSceGuColor(pspNapiAddon, color.toInt())
}

public actual fun sceGuColorFunc(func: ColorFunc, color: UInt, mask: UInt) {
    wasmLibcPspSceGuColorFunc(pspNapiAddon, func.toInt(), color.toInt(), mask.toInt())
}

public actual fun sceGuColorMaterial(components: Int) {
    wasmLibcPspSceGuColorMaterial(pspNapiAddon, components)
}

public actual fun sceGuAlphaFunc(func: AlphaFunc, value: Int, mask: Int) {
    wasmLibcPspSceGuAlphaFunc(pspNapiAddon, func.toInt(), value, mask)
}

public actual fun sceGuAmbient(color: UInt) {
    wasmLibcPspSceGuAmbient(pspNapiAddon, color.toInt())
}

public actual fun sceGuAmbientColor(color: UInt) {
    wasmLibcPspSceGuAmbientColor(pspNapiAddon, color.toInt())
}

public actual fun sceGuBlendFunc(op: BlendOp, src: BlendSrc, dest: BlendDst, srcFix: UInt, destFix: UInt) {
    wasmLibcPspSceGuBlendFunc(pspNapiAddon, op.toInt(), src.toInt(), dest.toInt(), srcFix.toInt(), destFix.toInt())
}

public actual fun sceGuMaterial(components: Int, color: UInt) {
    wasmLibcPspSceGuMaterial(pspNapiAddon, components, color.toInt())
}

public actual fun sceGuModelColor(emissive: UInt, ambient: UInt, diffuse: UInt, specular: UInt) {
    wasmLibcPspSceGuModelColor(pspNapiAddon, emissive.toInt(), ambient.toInt(), diffuse.toInt(), specular.toInt())
}

public actual fun sceGuStencilFunc(func: StencilFunc, ref: Int, mask: Int) {
    wasmLibcPspSceGuStencilFunc(pspNapiAddon, func.toInt(), ref, mask)
}

public actual fun sceGuStencilOp(fail: StencilOperation, zfail: StencilOperation, zpass: StencilOperation) {
    wasmLibcPspSceGuStencilOp(pspNapiAddon, fail.toInt(), zfail.toInt(), zpass.toInt())
}

public actual fun sceGuSpecular(power: Float) {
    wasmLibcPspSceGuSpecular(pspNapiAddon, power.toDouble())
}

public actual fun sceGuFrontFace(order: FrontFaceDirection) {
    wasmLibcPspSceGuFrontFace(pspNapiAddon, order.toInt())
}

public actual fun sceGuLogicalOp(op: LogicalOperation) {
    wasmLibcPspSceGuLogicalOp(pspNapiAddon, op.toInt())
}

public actual fun sceGuSetDither(matrix: ScePspIMatrix4) {
    val matrixLayout = ScePspIMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        wasmLibcPspSceGuSetDither(pspNapiAddon, matrixAddr.toString())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuShadeModel(mode: ShadingModel) {
    wasmLibcPspSceGuShadeModel(pspNapiAddon, mode.toInt())
}

public actual fun sceGuCopyImage(psm: DisplayPixelFormat, sx: Int, sy: Int, width: Int, height: Int, srcw: Int, src: MutPtr, dx: Int, dy: Int, destw: Int, dest: MutPtr) {
    wasmLibcPspSceGuCopyImage(pspNapiAddon, psm.toInt(), sx, sy, width, height, srcw, src.rawAddress.toString(), dx, dy, destw, dest.rawAddress.toString())
}

public actual fun sceGuTexEnvColor(color: UInt) {
    wasmLibcPspSceGuTexEnvColor(pspNapiAddon, color.toInt())
}

public actual fun sceGuTexFilter(min: TextureFilter, mag: TextureFilter) {
    wasmLibcPspSceGuTexFilter(pspNapiAddon, min.toInt(), mag.toInt())
}

public actual fun sceGuTexFlush() {
    wasmLibcPspSceGuTexFlush(pspNapiAddon)
}

public actual fun sceGuTexFunc(tfx: TextureEffect, tcc: TextureColorComponent) {
    wasmLibcPspSceGuTexFunc(pspNapiAddon, tfx.toInt(), tcc.toInt())
}

public actual fun sceGuTexImage(mipmap: MipmapLevel, width: Int, height: Int, tbw: Int, tbp: ConstPtr) {
    wasmLibcPspSceGuTexImage(pspNapiAddon, mipmap.toInt(), width, height, tbw, tbp.rawAddress.toString())
}

public actual fun sceGuTexLevelMode(mode: TextureLevelMode, bias: Float) {
    wasmLibcPspSceGuTexLevelMode(pspNapiAddon, mode.toInt(), bias.toDouble())
}

public actual fun sceGuTexMapMode(mode: TextureMapMode, a1: UInt, a2: UInt) {
    wasmLibcPspSceGuTexMapMode(pspNapiAddon, mode.toInt(), a1.toInt(), a2.toInt())
}

public actual fun sceGuTexMode(tpsm: TexturePixelFormat, maxmips: Int, a2: Int, swizzle: Int) {
    wasmLibcPspSceGuTexMode(pspNapiAddon, tpsm.toInt(), maxmips, a2, swizzle)
}

public actual fun sceGuTexOffset(u: Float, v: Float) {
    wasmLibcPspSceGuTexOffset(pspNapiAddon, u.toDouble(), v.toDouble())
}

public actual fun sceGuTexProjMapMode(mode: TextureProjectionMapMode) {
    wasmLibcPspSceGuTexProjMapMode(pspNapiAddon, mode.toInt())
}

public actual fun sceGuTexScale(u: Float, v: Float) {
    wasmLibcPspSceGuTexScale(pspNapiAddon, u.toDouble(), v.toDouble())
}

public actual fun sceGuTexSlope(slope: Float) {
    wasmLibcPspSceGuTexSlope(pspNapiAddon, slope.toDouble())
}

public actual fun sceGuTexSync() {
    wasmLibcPspSceGuTexSync(pspNapiAddon)
}

public actual fun sceGuTexWrap(u: GuTexWrapMode, v: GuTexWrapMode) {
    wasmLibcPspSceGuTexWrap(pspNapiAddon, u.toInt(), v.toInt())
}

public actual fun sceGuClutLoad(numBlocks: Int, cbp: ConstPtr) {
    wasmLibcPspSceGuClutLoad(pspNapiAddon, numBlocks, cbp.rawAddress.toString())
}

public actual fun sceGuClutMode(cpsm: ClutPixelFormat, shift: UInt, mask: UInt, a3: UInt) {
    wasmLibcPspSceGuClutMode(pspNapiAddon, cpsm.toInt(), shift.toInt(), mask.toInt(), a3.toInt())
}

public actual fun sceGuOffset(x: UInt, y: UInt) {
    wasmLibcPspSceGuOffset(pspNapiAddon, x.toInt(), y.toInt())
}

public actual fun sceGuScissor(x: Int, y: Int, w: Int, h: Int) {
    wasmLibcPspSceGuScissor(pspNapiAddon, x, y, w, h)
}

public actual fun sceGuViewport(cx: Int, cy: Int, width: Int, height: Int) {
    wasmLibcPspSceGuViewport(pspNapiAddon, cx, cy, width, height)
}

public actual fun sceGuDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGuDrawBezier(pspNapiAddon, vType, uCount, vCount, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuPatchDivide(ulevel: UInt, vlevel: UInt) {
    wasmLibcPspSceGuPatchDivide(pspNapiAddon, ulevel.toInt(), vlevel.toInt())
}

public actual fun sceGuPatchFrontFace(a0: UInt) {
    wasmLibcPspSceGuPatchFrontFace(pspNapiAddon, a0.toInt())
}

public actual fun sceGuPatchPrim(prim: PatchPrimitive) {
    wasmLibcPspSceGuPatchPrim(pspNapiAddon, prim.toInt())
}

public actual fun sceGuDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGuDrawSpline(pspNapiAddon, vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuSetMatrix(type: MatrixMode, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        wasmLibcPspSceGuSetMatrix(pspNapiAddon, type.toInt(), matrixAddr.toString())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuBoneMatrix(index: UInt, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        wasmLibcPspSceGuBoneMatrix(pspNapiAddon, index.toInt(), matrixAddr.toString())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuMorphWeight(index: Int, weight: Float) {
    wasmLibcPspSceGuMorphWeight(pspNapiAddon, index, weight.toDouble())
}

public actual fun sceGuDrawArrayN(primitiveType: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGuDrawArrayN(pspNapiAddon, primitiveType.toInt(), vType, count, a3, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawArray(prim: GuPrimitive, vType: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGumDrawArray(pspNapiAddon, prim.toInt(), vType, count, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawArrayN(prim: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGumDrawArrayN(pspNapiAddon, prim.toInt(), vType, count, a3, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGumDrawBezier(pspNapiAddon, vType, uCount, vCount, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasmLibcPspSceGumDrawSpline(pspNapiAddon, vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumFastInverse() {
    wasmLibcPspSceGumFastInverse(pspNapiAddon)
}

public actual fun sceGumFullInverse() {
    wasmLibcPspSceGumFullInverse(pspNapiAddon)
}

public actual fun sceGumLoadIdentity() {
    wasmLibcPspSceGumLoadIdentity(pspNapiAddon)
}

public actual fun sceGumLoadMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        wasmLibcPspSceGumLoadMatrix(pspNapiAddon, mAddr.toString())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumLookAt(eye: ScePspFVector3, center: ScePspFVector3, up: ScePspFVector3) {
    val eyeLayout = ScePspFVector3.TYPE_LAYOUT
    val eyeSize = maxOf(1L, eyeLayout.sizeBytes)
    val eyeAlign = maxOf(1L, eyeLayout.alignBytes)
    var eyeAddr = 0L
    val centerLayout = ScePspFVector3.TYPE_LAYOUT
    val centerSize = maxOf(1L, centerLayout.sizeBytes)
    val centerAlign = maxOf(1L, centerLayout.alignBytes)
    var centerAddr = 0L
    val upLayout = ScePspFVector3.TYPE_LAYOUT
    val upSize = maxOf(1L, upLayout.sizeBytes)
    val upAlign = maxOf(1L, upLayout.alignBytes)
    var upAddr = 0L
    try {
        eyeAddr = kmAlloc(eyeSize, eyeAlign)
        eyeLayout.writeNative(eyeAddr, eye)
        centerAddr = kmAlloc(centerSize, centerAlign)
        centerLayout.writeNative(centerAddr, center)
        upAddr = kmAlloc(upSize, upAlign)
        upLayout.writeNative(upAddr, up)
        wasmLibcPspSceGumLookAt(pspNapiAddon, eyeAddr.toString(), centerAddr.toString(), upAddr.toString())
    } finally {
        if (upAddr != 0L) kmDealloc(upAddr, upSize, upAlign)
        if (centerAddr != 0L) kmDealloc(centerAddr, centerSize, centerAlign)
        if (eyeAddr != 0L) kmDealloc(eyeAddr, eyeSize, eyeAlign)
    }
}

public actual fun sceGumMatrixMode(mode: MatrixMode) {
    wasmLibcPspSceGumMatrixMode(pspNapiAddon, mode.toInt())
}

public actual fun sceGumMultMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        wasmLibcPspSceGumMultMatrix(pspNapiAddon, mAddr.toString())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumOrtho(left: Float, right: Float, bottom: Float, top: Float, near: Float, far: Float) {
    wasmLibcPspSceGumOrtho(pspNapiAddon, left.toDouble(), right.toDouble(), bottom.toDouble(), top.toDouble(), near.toDouble(), far.toDouble())
}

public actual fun sceGumPerspective(fovy: Float, aspect: Float, near: Float, far: Float) {
    wasmLibcPspSceGumPerspective(pspNapiAddon, fovy.toDouble(), aspect.toDouble(), near.toDouble(), far.toDouble())
}

public actual fun sceGumPopMatrix() {
    wasmLibcPspSceGumPopMatrix(pspNapiAddon)
}

public actual fun sceGumPushMatrix() {
    wasmLibcPspSceGumPushMatrix(pspNapiAddon)
}

public actual fun sceGumRotateX(angle: Float) {
    wasmLibcPspSceGumRotateX(pspNapiAddon, angle.toDouble())
}

public actual fun sceGumRotateY(angle: Float) {
    wasmLibcPspSceGumRotateY(pspNapiAddon, angle.toDouble())
}

public actual fun sceGumRotateZ(angle: Float) {
    wasmLibcPspSceGumRotateZ(pspNapiAddon, angle.toDouble())
}

public actual fun sceGumRotateXYZ(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasmLibcPspSceGumRotateXYZ(pspNapiAddon, vAddr.toString())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumRotateZYX(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasmLibcPspSceGumRotateZYX(pspNapiAddon, vAddr.toString())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumScale(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasmLibcPspSceGumScale(pspNapiAddon, vAddr.toString())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumStoreMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        wasmLibcPspSceGumStoreMatrix(pspNapiAddon, mAddr.toString())
        val mAfter = mLayout.readNative(mAddr)
        m.x = mAfter.x
        m.y = mAfter.y
        m.z = mAfter.z
        m.w = mAfter.w
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumTranslate(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasmLibcPspSceGumTranslate(pspNapiAddon, vAddr.toString())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumUpdateMatrix() {
    wasmLibcPspSceGumUpdateMatrix(pspNapiAddon)
}

public actual fun sceMp3ReserveMp3Handle(args: MutPtr): Int =
    wasmLibcPspSceMp3ReserveMp3Handle(pspNapiAddon, args.rawAddress.toString())

public actual fun sceMp3ReleaseMp3Handle(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3ReleaseMp3Handle(pspNapiAddon, handle.value)

public actual fun sceMp3InitResource(): Int =
    wasmLibcPspSceMp3InitResource(pspNapiAddon)

public actual fun sceMp3TermResource(): Int =
    wasmLibcPspSceMp3TermResource(pspNapiAddon)

public actual fun sceMp3Init(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3Init(pspNapiAddon, handle.value)

public actual fun sceMp3Decode(handle: Mp3Handle, dst: MutPtr): Int =
    wasmLibcPspSceMp3Decode(pspNapiAddon, handle.value, dst.rawAddress.toString())

public actual fun sceMp3GetInfoToAddStreamData(handle: Mp3Handle, dst: MutPtr, toWrite: MutPtr, srcPos: MutPtr): Int =
    wasmLibcPspSceMp3GetInfoToAddStreamData(pspNapiAddon, handle.value, dst.rawAddress.toString(), toWrite.rawAddress.toString(), srcPos.rawAddress.toString())

public actual fun sceMp3NotifyAddStreamData(handle: Mp3Handle, size: Int): Int =
    wasmLibcPspSceMp3NotifyAddStreamData(pspNapiAddon, handle.value, size)

public actual fun sceMp3CheckStreamDataNeeded(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3CheckStreamDataNeeded(pspNapiAddon, handle.value)

public actual fun sceMp3SetLoopNum(handle: Mp3Handle, loop: Int): Int =
    wasmLibcPspSceMp3SetLoopNum(pspNapiAddon, handle.value, loop)

public actual fun sceMp3GetLoopNum(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3GetLoopNum(pspNapiAddon, handle.value)

public actual fun sceMp3GetSumDecodedSample(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3GetSumDecodedSample(pspNapiAddon, handle.value)

public actual fun sceMp3GetMaxOutputSample(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3GetMaxOutputSample(pspNapiAddon, handle.value)

public actual fun sceMp3GetSamplingRate(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3GetSamplingRate(pspNapiAddon, handle.value)

public actual fun sceMp3GetBitRate(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3GetBitRate(pspNapiAddon, handle.value)

public actual fun sceMp3GetMp3ChannelNum(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3GetMp3ChannelNum(pspNapiAddon, handle.value)

public actual fun sceMp3ResetPlayPosition(handle: Mp3Handle): Int =
    wasmLibcPspSceMp3ResetPlayPosition(pspNapiAddon, handle.value)

public actual fun sceRegOpenRegistry(reg: MutPtr, mode: Int, handle: MutPtr): Int =
    wasmLibcPspSceRegOpenRegistry(pspNapiAddon, reg.rawAddress.toString(), mode, handle.rawAddress.toString())

public actual fun sceRegFlushRegistry(handle: RegHandle): Int =
    wasmLibcPspSceRegFlushRegistry(pspNapiAddon, handle.value.toInt())

public actual fun sceRegCloseRegistry(handle: RegHandle): Int =
    wasmLibcPspSceRegCloseRegistry(pspNapiAddon, handle.value.toInt())

public actual fun sceRegOpenCategory(handle: RegHandle, name: ConstPtr, mode: Int, dirHandle: MutPtr): Int =
    wasmLibcPspSceRegOpenCategory(pspNapiAddon, handle.value.toInt(), name.rawAddress.toString(), mode, dirHandle.rawAddress.toString())

public actual fun sceRegRemoveCategory(handle: RegHandle, name: ConstPtr): Int =
    wasmLibcPspSceRegRemoveCategory(pspNapiAddon, handle.value.toInt(), name.rawAddress.toString())

public actual fun sceRegCloseCategory(dirHandle: RegHandle): Int =
    wasmLibcPspSceRegCloseCategory(pspNapiAddon, dirHandle.value.toInt())

public actual fun sceRegFlushCategory(dirHandle: RegHandle): Int =
    wasmLibcPspSceRegFlushCategory(pspNapiAddon, dirHandle.value.toInt())

public actual fun sceRegGetKeyInfo(dirHandle: RegHandle, name: ConstPtr, keyHandle: MutPtr, type: MutPtr, size: MutPtr): Int =
    wasmLibcPspSceRegGetKeyInfo(pspNapiAddon, dirHandle.value.toInt(), name.rawAddress.toString(), keyHandle.rawAddress.toString(), type.rawAddress.toString(), size.rawAddress.toString())

public actual fun sceRegGetKeyInfoByName(dirHandle: RegHandle, name: ConstPtr, type: MutPtr, size: MutPtr): Int =
    wasmLibcPspSceRegGetKeyInfoByName(pspNapiAddon, dirHandle.value.toInt(), name.rawAddress.toString(), type.rawAddress.toString(), size.rawAddress.toString())

public actual fun sceRegGetKeyValue(dirHandle: RegHandle, keyHandle: RegHandle, buf: MutPtr, size: Usize): Int =
    wasmLibcPspSceRegGetKeyValue(pspNapiAddon, dirHandle.value.toInt(), keyHandle.value.toInt(), buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceRegGetKeyValueByName(dirHandle: RegHandle, name: ConstPtr, buf: MutPtr, size: Usize): Int =
    wasmLibcPspSceRegGetKeyValueByName(pspNapiAddon, dirHandle.value.toInt(), name.rawAddress.toString(), buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceRegSetKeyValue(dirHandle: RegHandle, name: ConstPtr, buf: ConstPtr, size: Usize): Int =
    wasmLibcPspSceRegSetKeyValue(pspNapiAddon, dirHandle.value.toInt(), name.rawAddress.toString(), buf.rawAddress.toString(), size.toLong().toString())

public actual fun sceRegGetKeysNum(dirHandle: RegHandle, num: MutPtr): Int =
    wasmLibcPspSceRegGetKeysNum(pspNapiAddon, dirHandle.value.toInt(), num.rawAddress.toString())

public actual fun sceRegGetKeys(dirHandle: RegHandle, buf: MutPtr, num: Int): Int =
    wasmLibcPspSceRegGetKeys(pspNapiAddon, dirHandle.value.toInt(), buf.rawAddress.toString(), num)

public actual fun sceRegCreateKey(dirHandle: RegHandle, name: ConstPtr, type: Int, size: Usize): Int =
    wasmLibcPspSceRegCreateKey(pspNapiAddon, dirHandle.value.toInt(), name.rawAddress.toString(), type, size.toLong().toString())

public actual fun sceRegRemoveRegistry(key: MutPtr): Int =
    wasmLibcPspSceRegRemoveRegistry(pspNapiAddon, key.rawAddress.toString())

public actual fun sceOpenPSIDGetOpenPSID(openpsid: MutPtr): Int =
    wasmLibcPspSceOpenPSIDGetOpenPSID(pspNapiAddon, openpsid.rawAddress.toString())

public actual fun sceUtilityMsgDialogInitStart(params: MutPtr): Int =
    wasmLibcPspSceUtilityMsgDialogInitStart(pspNapiAddon, params.rawAddress.toString())

public actual fun sceUtilityMsgDialogShutdownStart() {
    wasmLibcPspSceUtilityMsgDialogShutdownStart(pspNapiAddon)
}

public actual fun sceUtilityMsgDialogGetStatus(): Int =
    wasmLibcPspSceUtilityMsgDialogGetStatus(pspNapiAddon)

public actual fun sceUtilityMsgDialogUpdate(n: Int) {
    wasmLibcPspSceUtilityMsgDialogUpdate(pspNapiAddon, n)
}

public actual fun sceUtilityMsgDialogAbort(): Int =
    wasmLibcPspSceUtilityMsgDialogAbort(pspNapiAddon)

public actual fun sceUtilityNetconfInitStart(data: MutPtr): Int =
    wasmLibcPspSceUtilityNetconfInitStart(pspNapiAddon, data.rawAddress.toString())

public actual fun sceUtilityNetconfShutdownStart(): Int =
    wasmLibcPspSceUtilityNetconfShutdownStart(pspNapiAddon)

public actual fun sceUtilityNetconfUpdate(unknown: Int): Int =
    wasmLibcPspSceUtilityNetconfUpdate(pspNapiAddon, unknown)

public actual fun sceUtilityNetconfGetStatus(): Int =
    wasmLibcPspSceUtilityNetconfGetStatus(pspNapiAddon)

public actual fun sceUtilityCheckNetParam(id: Int): Int =
    wasmLibcPspSceUtilityCheckNetParam(pspNapiAddon, id)

public actual fun sceUtilityGetNetParam(conf: Int, param: NetParam, data: MutPtr): Int =
    wasmLibcPspSceUtilityGetNetParam(pspNapiAddon, conf, param.toInt(), data.rawAddress.toString())

public actual fun sceUtilitySavedataInitStart(params: MutPtr): Int =
    wasmLibcPspSceUtilitySavedataInitStart(pspNapiAddon, params.rawAddress.toString())

public actual fun sceUtilitySavedataGetStatus(): Int =
    wasmLibcPspSceUtilitySavedataGetStatus(pspNapiAddon)

public actual fun sceUtilitySavedataShutdownStart(): Int =
    wasmLibcPspSceUtilitySavedataShutdownStart(pspNapiAddon)

public actual fun sceUtilitySavedataUpdate(unknown: Int) {
    wasmLibcPspSceUtilitySavedataUpdate(pspNapiAddon, unknown)
}

public actual fun sceUtilityGameSharingInitStart(params: MutPtr): Int =
    wasmLibcPspSceUtilityGameSharingInitStart(pspNapiAddon, params.rawAddress.toString())

public actual fun sceUtilityGameSharingShutdownStart() {
    wasmLibcPspSceUtilityGameSharingShutdownStart(pspNapiAddon)
}

public actual fun sceUtilityGameSharingGetStatus(): Int =
    wasmLibcPspSceUtilityGameSharingGetStatus(pspNapiAddon)

public actual fun sceUtilityGameSharingUpdate(n: Int) {
    wasmLibcPspSceUtilityGameSharingUpdate(pspNapiAddon, n)
}

public actual fun sceUtilityHtmlViewerInitStart(params: MutPtr): Int =
    wasmLibcPspSceUtilityHtmlViewerInitStart(pspNapiAddon, params.rawAddress.toString())

public actual fun sceUtilityHtmlViewerShutdownStart(): Int =
    wasmLibcPspSceUtilityHtmlViewerShutdownStart(pspNapiAddon)

public actual fun sceUtilityHtmlViewerUpdate(n: Int): Int =
    wasmLibcPspSceUtilityHtmlViewerUpdate(pspNapiAddon, n)

public actual fun sceUtilityHtmlViewerGetStatus(): Int =
    wasmLibcPspSceUtilityHtmlViewerGetStatus(pspNapiAddon)

public actual fun sceUtilitySetSystemParamInt(id: SystemParamId, value: Int): Int =
    wasmLibcPspSceUtilitySetSystemParamInt(pspNapiAddon, id.toInt(), value)

public actual fun sceUtilitySetSystemParamString(id: SystemParamId, str: ConstPtr): Int =
    wasmLibcPspSceUtilitySetSystemParamString(pspNapiAddon, id.toInt(), str.rawAddress.toString())

public actual fun sceUtilityGetSystemParamInt(id: SystemParamId, value: MutPtr): Int =
    wasmLibcPspSceUtilityGetSystemParamInt(pspNapiAddon, id.toInt(), value.rawAddress.toString())

public actual fun sceUtilityGetSystemParamString(id: SystemParamId, str: MutPtr, len: Int): Int =
    wasmLibcPspSceUtilityGetSystemParamString(pspNapiAddon, id.toInt(), str.rawAddress.toString(), len)

public actual fun sceUtilityOskInitStart(params: MutPtr): Int =
    wasmLibcPspSceUtilityOskInitStart(pspNapiAddon, params.rawAddress.toString())

public actual fun sceUtilityOskShutdownStart(): Int =
    wasmLibcPspSceUtilityOskShutdownStart(pspNapiAddon)

public actual fun sceUtilityOskUpdate(n: Int): Int =
    wasmLibcPspSceUtilityOskUpdate(pspNapiAddon, n)

public actual fun sceUtilityOskGetStatus(): Int =
    wasmLibcPspSceUtilityOskGetStatus(pspNapiAddon)

public actual fun sceUtilityLoadNetModule(module: NetModule): Int =
    wasmLibcPspSceUtilityLoadNetModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityUnloadNetModule(module: NetModule): Int =
    wasmLibcPspSceUtilityUnloadNetModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityLoadAvModule(module: AvModule): Int =
    wasmLibcPspSceUtilityLoadAvModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityUnloadAvModule(module: AvModule): Int =
    wasmLibcPspSceUtilityUnloadAvModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityLoadUsbModule(module: UsbModule): Int =
    wasmLibcPspSceUtilityLoadUsbModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityUnloadUsbModule(module: UsbModule): Int =
    wasmLibcPspSceUtilityUnloadUsbModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityLoadModule(module: Module): Int =
    wasmLibcPspSceUtilityLoadModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityUnloadModule(module: Module): Int =
    wasmLibcPspSceUtilityUnloadModule(pspNapiAddon, module.toInt())

public actual fun sceUtilityCreateNetParam(conf: Int): Int =
    wasmLibcPspSceUtilityCreateNetParam(pspNapiAddon, conf)

public actual fun sceUtilitySetNetParam(param: NetParam, value: ConstPtr): Int =
    wasmLibcPspSceUtilitySetNetParam(pspNapiAddon, param.toInt(), value.rawAddress.toString())

public actual fun sceUtilityCopyNetParam(src: Int, dest: Int): Int =
    wasmLibcPspSceUtilityCopyNetParam(pspNapiAddon, src, dest)

public actual fun sceUtilityDeleteNetParam(conf: Int): Int =
    wasmLibcPspSceUtilityDeleteNetParam(pspNapiAddon, conf)

public actual fun sceNetInit(poolsize: Int, calloutprio: Int, calloutstack: Int, netintrprio: Int, netintrstack: Int): Int =
    wasmLibcPspSceNetInit(pspNapiAddon, poolsize, calloutprio, calloutstack, netintrprio, netintrstack)

public actual fun sceNetTerm(): Int =
    wasmLibcPspSceNetTerm(pspNapiAddon)

public actual fun sceNetFreeThreadinfo(thid: Int): Int =
    wasmLibcPspSceNetFreeThreadinfo(pspNapiAddon, thid)

public actual fun sceNetThreadAbort(thid: Int): Int =
    wasmLibcPspSceNetThreadAbort(pspNapiAddon, thid)

public actual fun sceNetEtherStrton(name: MutPtr, mac: MutPtr) {
    wasmLibcPspSceNetEtherStrton(pspNapiAddon, name.rawAddress.toString(), mac.rawAddress.toString())
}

public actual fun sceNetEtherNtostr(mac: MutPtr, name: MutPtr) {
    wasmLibcPspSceNetEtherNtostr(pspNapiAddon, mac.rawAddress.toString(), name.rawAddress.toString())
}

public actual fun sceNetGetLocalEtherAddr(mac: MutPtr): Int =
    wasmLibcPspSceNetGetLocalEtherAddr(pspNapiAddon, mac.rawAddress.toString())

public actual fun sceNetGetMallocStat(stat: MutPtr): Int =
    wasmLibcPspSceNetGetMallocStat(pspNapiAddon, stat.rawAddress.toString())

public actual fun sceNetAdhocctlInit(stacksize: Int, priority: Int, adhocId: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlInit(pspNapiAddon, stacksize, priority, adhocId.rawAddress.toString())

public actual fun sceNetAdhocctlTerm(): Int =
    wasmLibcPspSceNetAdhocctlTerm(pspNapiAddon)

public actual fun sceNetAdhocctlConnect(name: ConstPtr): Int =
    wasmLibcPspSceNetAdhocctlConnect(pspNapiAddon, name.rawAddress.toString())

public actual fun sceNetAdhocctlDisconnect(): Int =
    wasmLibcPspSceNetAdhocctlDisconnect(pspNapiAddon)

public actual fun sceNetAdhocctlGetState(event: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetState(pspNapiAddon, event.rawAddress.toString())

public actual fun sceNetAdhocctlCreate(name: ConstPtr): Int =
    wasmLibcPspSceNetAdhocctlCreate(pspNapiAddon, name.rawAddress.toString())

public actual fun sceNetAdhocctlJoin(scaninfo: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlJoin(pspNapiAddon, scaninfo.rawAddress.toString())

public actual fun sceNetAdhocctlGetAdhocId(id: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetAdhocId(pspNapiAddon, id.rawAddress.toString())

public actual fun sceNetAdhocctlCreateEnterGameMode(name: ConstPtr, unknown: Int, num: Int, macs: MutPtr, timeout: UInt, unknown2: Int): Int =
    wasmLibcPspSceNetAdhocctlCreateEnterGameMode(pspNapiAddon, name.rawAddress.toString(), unknown, num, macs.rawAddress.toString(), timeout.toInt(), unknown2)

public actual fun sceNetAdhocctlJoinEnterGameMode(name: ConstPtr, hostmac: MutPtr, timeout: UInt, unknown: Int): Int =
    wasmLibcPspSceNetAdhocctlJoinEnterGameMode(pspNapiAddon, name.rawAddress.toString(), hostmac.rawAddress.toString(), timeout.toInt(), unknown)

public actual fun sceNetAdhocctlGetGameModeInfo(gamemodeinfo: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetGameModeInfo(pspNapiAddon, gamemodeinfo.rawAddress.toString())

public actual fun sceNetAdhocctlExitGameMode(): Int =
    wasmLibcPspSceNetAdhocctlExitGameMode(pspNapiAddon)

public actual fun sceNetAdhocctlGetPeerList(length: MutPtr, buf: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetPeerList(pspNapiAddon, length.rawAddress.toString(), buf.rawAddress.toString())

public actual fun sceNetAdhocctlGetPeerInfo(mac: MutPtr, size: Int, peerinfo: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetPeerInfo(pspNapiAddon, mac.rawAddress.toString(), size, peerinfo.rawAddress.toString())

public actual fun sceNetAdhocctlScan(): Int =
    wasmLibcPspSceNetAdhocctlScan(pspNapiAddon)

public actual fun sceNetAdhocctlGetScanInfo(length: MutPtr, buf: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetScanInfo(pspNapiAddon, length.rawAddress.toString(), buf.rawAddress.toString())

public actual fun sceNetAdhocctlAddHandler(handler: CFnPtr?, unknown: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlAddHandler(pspNapiAddon, (handler?.rawAddress ?: 0L).toString(), unknown.rawAddress.toString())

public actual fun sceNetAdhocctlDelHandler(id: Int): Int =
    wasmLibcPspSceNetAdhocctlDelHandler(pspNapiAddon, id)

public actual fun sceNetAdhocctlGetNameByAddr(mac: MutPtr, nickname: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetNameByAddr(pspNapiAddon, mac.rawAddress.toString(), nickname.rawAddress.toString())

public actual fun sceNetAdhocctlGetAddrByName(nickname: MutPtr, length: MutPtr, buf: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetAddrByName(pspNapiAddon, nickname.rawAddress.toString(), length.rawAddress.toString(), buf.rawAddress.toString())

public actual fun sceNetAdhocctlGetParameter(params: MutPtr): Int =
    wasmLibcPspSceNetAdhocctlGetParameter(pspNapiAddon, params.rawAddress.toString())

public actual fun sceNetAdhocInit(): Int =
    wasmLibcPspSceNetAdhocInit(pspNapiAddon)

public actual fun sceNetAdhocTerm(): Int =
    wasmLibcPspSceNetAdhocTerm(pspNapiAddon)

public actual fun sceNetAdhocPdpCreate(mac: MutPtr, port: UShort, bufSize: UInt, unk1: Int): Int =
    wasmLibcPspSceNetAdhocPdpCreate(pspNapiAddon, mac.rawAddress.toString(), port.toInt(), bufSize.toInt(), unk1)

public actual fun sceNetAdhocPdpDelete(id: Int, unk1: Int): Int =
    wasmLibcPspSceNetAdhocPdpDelete(pspNapiAddon, id, unk1)

public actual fun sceNetAdhocPdpSend(id: Int, destMacAddr: MutPtr, port: UShort, data: MutPtr, len: UInt, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPdpSend(pspNapiAddon, id, destMacAddr.rawAddress.toString(), port.toInt(), data.rawAddress.toString(), len.toInt(), timeout.toInt(), nonblock)

public actual fun sceNetAdhocPdpRecv(id: Int, srcMacAddr: MutPtr, port: MutPtr, data: MutPtr, dataLength: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPdpRecv(pspNapiAddon, id, srcMacAddr.rawAddress.toString(), port.rawAddress.toString(), data.rawAddress.toString(), dataLength.rawAddress.toString(), timeout.toInt(), nonblock)

public actual fun sceNetAdhocGetPdpStat(size: MutPtr, stat: MutPtr): Int =
    wasmLibcPspSceNetAdhocGetPdpStat(pspNapiAddon, size.rawAddress.toString(), stat.rawAddress.toString())

public actual fun sceNetAdhocGameModeCreateMaster(data: MutPtr, size: Int): Int =
    wasmLibcPspSceNetAdhocGameModeCreateMaster(pspNapiAddon, data.rawAddress.toString(), size)

public actual fun sceNetAdhocGameModeCreateReplica(mac: MutPtr, data: MutPtr, size: Int): Int =
    wasmLibcPspSceNetAdhocGameModeCreateReplica(pspNapiAddon, mac.rawAddress.toString(), data.rawAddress.toString(), size)

public actual fun sceNetAdhocGameModeUpdateMaster(): Int =
    wasmLibcPspSceNetAdhocGameModeUpdateMaster(pspNapiAddon)

public actual fun sceNetAdhocGameModeUpdateReplica(id: Int, unk1: Int): Int =
    wasmLibcPspSceNetAdhocGameModeUpdateReplica(pspNapiAddon, id, unk1)

public actual fun sceNetAdhocGameModeDeleteMaster(): Int =
    wasmLibcPspSceNetAdhocGameModeDeleteMaster(pspNapiAddon)

public actual fun sceNetAdhocGameModeDeleteReplica(id: Int): Int =
    wasmLibcPspSceNetAdhocGameModeDeleteReplica(pspNapiAddon, id)

public actual fun sceNetAdhocPtpOpen(srcmac: MutPtr, srcport: UShort, destmac: MutPtr, destport: UShort, bufSize: UInt, delay: UInt, count: Int, unk1: Int): Int =
    wasmLibcPspSceNetAdhocPtpOpen(pspNapiAddon, srcmac.rawAddress.toString(), srcport.toInt(), destmac.rawAddress.toString(), destport.toInt(), bufSize.toInt(), delay.toInt(), count, unk1)

public actual fun sceNetAdhocPtpConnect(id: Int, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPtpConnect(pspNapiAddon, id, timeout.toInt(), nonblock)

public actual fun sceNetAdhocPtpListen(srcmac: MutPtr, srcport: UShort, bufSize: UInt, delay: UInt, count: Int, queue: Int, unk1: Int): Int =
    wasmLibcPspSceNetAdhocPtpListen(pspNapiAddon, srcmac.rawAddress.toString(), srcport.toInt(), bufSize.toInt(), delay.toInt(), count, queue, unk1)

public actual fun sceNetAdhocPtpAccept(id: Int, mac: MutPtr, port: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPtpAccept(pspNapiAddon, id, mac.rawAddress.toString(), port.rawAddress.toString(), timeout.toInt(), nonblock)

public actual fun sceNetAdhocPtpSend(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPtpSend(pspNapiAddon, id, data.rawAddress.toString(), dataSize.rawAddress.toString(), timeout.toInt(), nonblock)

public actual fun sceNetAdhocPtpRecv(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPtpRecv(pspNapiAddon, id, data.rawAddress.toString(), dataSize.rawAddress.toString(), timeout.toInt(), nonblock)

public actual fun sceNetAdhocPtpFlush(id: Int, timeout: UInt, nonblock: Int): Int =
    wasmLibcPspSceNetAdhocPtpFlush(pspNapiAddon, id, timeout.toInt(), nonblock)

public actual fun sceNetAdhocPtpClose(id: Int, unk1: Int): Int =
    wasmLibcPspSceNetAdhocPtpClose(pspNapiAddon, id, unk1)

public actual fun sceNetAdhocGetPtpStat(size: MutPtr, stat: MutPtr): Int =
    wasmLibcPspSceNetAdhocGetPtpStat(pspNapiAddon, size.rawAddress.toString(), stat.rawAddress.toString())

public actual fun sceNetAdhocMatchingInit(memsize: Int): Int =
    wasmLibcPspSceNetAdhocMatchingInit(pspNapiAddon, memsize)

public actual fun sceNetAdhocMatchingTerm(): Int =
    wasmLibcPspSceNetAdhocMatchingTerm(pspNapiAddon)

public actual fun sceNetAdhocMatchingCreate(mode: AdhocMatchingMode, maxPeers: Int, port: UShort, bufSize: Int, helloDelay: UInt, pingDelay: UInt, initCount: Int, msgDelay: UInt, callback: CFnPtr?): Int =
    wasmLibcPspSceNetAdhocMatchingCreate(pspNapiAddon, mode.toInt(), maxPeers, port.toInt(), bufSize, helloDelay.toInt(), pingDelay.toInt(), initCount, msgDelay.toInt(), (callback?.rawAddress ?: 0L).toString())

public actual fun sceNetAdhocMatchingDelete(matchingId: Int): Int =
    wasmLibcPspSceNetAdhocMatchingDelete(pspNapiAddon, matchingId)

public actual fun sceNetAdhocMatchingStart(matchingId: Int, evthPri: Int, evthStack: Int, inthPri: Int, inthStack: Int, optLen: Int, optData: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingStart(pspNapiAddon, matchingId, evthPri, evthStack, inthPri, inthStack, optLen, optData.rawAddress.toString())

public actual fun sceNetAdhocMatchingStop(matchingId: Int): Int =
    wasmLibcPspSceNetAdhocMatchingStop(pspNapiAddon, matchingId)

public actual fun sceNetAdhocMatchingSelectTarget(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingSelectTarget(pspNapiAddon, matchingId, mac.rawAddress.toString(), optLen, optData.rawAddress.toString())

public actual fun sceNetAdhocMatchingCancelTarget(matchingId: Int, mac: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingCancelTarget(pspNapiAddon, matchingId, mac.rawAddress.toString())

public actual fun sceNetAdhocMatchingCancelTargetWithOpt(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingCancelTargetWithOpt(pspNapiAddon, matchingId, mac.rawAddress.toString(), optLen, optData.rawAddress.toString())

public actual fun sceNetAdhocMatchingSendData(matchingId: Int, mac: MutPtr, dataLen: Int, data: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingSendData(pspNapiAddon, matchingId, mac.rawAddress.toString(), dataLen, data.rawAddress.toString())

public actual fun sceNetAdhocMatchingAbortSendData(matchingId: Int, mac: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingAbortSendData(pspNapiAddon, matchingId, mac.rawAddress.toString())

public actual fun sceNetAdhocMatchingSetHelloOpt(matchingId: Int, optLen: Int, optData: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingSetHelloOpt(pspNapiAddon, matchingId, optLen, optData.rawAddress.toString())

public actual fun sceNetAdhocMatchingGetHelloOpt(matchingId: Int, optLen: MutPtr, optData: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingGetHelloOpt(pspNapiAddon, matchingId, optLen.rawAddress.toString(), optData.rawAddress.toString())

public actual fun sceNetAdhocMatchingGetMembers(matchingId: Int, length: MutPtr, buf: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingGetMembers(pspNapiAddon, matchingId, length.rawAddress.toString(), buf.rawAddress.toString())

public actual fun sceNetAdhocMatchingGetPoolMaxAlloc(): Int =
    wasmLibcPspSceNetAdhocMatchingGetPoolMaxAlloc(pspNapiAddon)

public actual fun sceNetAdhocMatchingGetPoolStat(poolstat: MutPtr): Int =
    wasmLibcPspSceNetAdhocMatchingGetPoolStat(pspNapiAddon, poolstat.rawAddress.toString())

public actual fun sceNetApctlInit(stackSize: Int, initPriority: Int): Int =
    wasmLibcPspSceNetApctlInit(pspNapiAddon, stackSize, initPriority)

public actual fun sceNetApctlTerm(): Int =
    wasmLibcPspSceNetApctlTerm(pspNapiAddon)

public actual fun sceNetApctlGetInfo(code: ApctlInfo, pinfo: MutPtr): Int =
    wasmLibcPspSceNetApctlGetInfo(pspNapiAddon, code.toInt(), pinfo.rawAddress.toString())

public actual fun sceNetApctlAddHandler(handler: CFnPtr?, parg: MutPtr): Int =
    wasmLibcPspSceNetApctlAddHandler(pspNapiAddon, (handler?.rawAddress ?: 0L).toString(), parg.rawAddress.toString())

public actual fun sceNetApctlDelHandler(handlerId: Int): Int =
    wasmLibcPspSceNetApctlDelHandler(pspNapiAddon, handlerId)

public actual fun sceNetApctlConnect(connIndex: Int): Int =
    wasmLibcPspSceNetApctlConnect(pspNapiAddon, connIndex)

public actual fun sceNetApctlDisconnect(): Int =
    wasmLibcPspSceNetApctlDisconnect(pspNapiAddon)

public actual fun sceNetApctlGetState(pstate: MutPtr): Int =
    wasmLibcPspSceNetApctlGetState(pspNapiAddon, pstate.rawAddress.toString())

public actual fun sceNetInetInit(): Int =
    wasmLibcPspSceNetInetInit(pspNapiAddon)

public actual fun sceNetInetTerm(): Int =
    wasmLibcPspSceNetInetTerm(pspNapiAddon)

public actual fun sceNetInetAccept(s: Int, addr: MutPtr, addrLen: MutPtr): Int =
    wasmLibcPspSceNetInetAccept(pspNapiAddon, s, addr.rawAddress.toString(), addrLen.rawAddress.toString())

public actual fun sceNetInetBind(s: Int, myAddr: ConstPtr, addrLen: SocklenT): Int =
    wasmLibcPspSceNetInetBind(pspNapiAddon, s, myAddr.rawAddress.toString(), addrLen.toInt())

public actual fun sceNetInetConnect(s: Int, servAddr: ConstPtr, addrLen: SocklenT): Int =
    wasmLibcPspSceNetInetConnect(pspNapiAddon, s, servAddr.rawAddress.toString(), addrLen.toInt())

public actual fun sceNetInetGetsockopt(s: Int, level: Int, optName: Int, optVal: MutPtr, optlEn: MutPtr): Int =
    wasmLibcPspSceNetInetGetsockopt(pspNapiAddon, s, level, optName, optVal.rawAddress.toString(), optlEn.rawAddress.toString())

public actual fun sceNetInetListen(s: Int, backlog: Int): Int =
    wasmLibcPspSceNetInetListen(pspNapiAddon, s, backlog)

public actual fun sceNetInetRecv(s: Int, buf: MutPtr, len: Usize, flags: Int): Usize =
    wasmLibcPspSceNetInetRecv(pspNapiAddon, s, buf.rawAddress.toString(), len.toLong().toString(), flags).toULong().toUsize()

public actual fun sceNetInetRecvfrom(s: Int, buf: MutPtr, flags: Usize, arg1: Int, from: MutPtr, fromLen: MutPtr): Usize =
    wasmLibcPspSceNetInetRecvfrom(pspNapiAddon, s, buf.rawAddress.toString(), flags.toLong().toString(), arg1, from.rawAddress.toString(), fromLen.rawAddress.toString()).toULong().toUsize()

public actual fun sceNetInetSend(s: Int, buf: ConstPtr, len: Usize, flags: Int): Usize =
    wasmLibcPspSceNetInetSend(pspNapiAddon, s, buf.rawAddress.toString(), len.toLong().toString(), flags).toULong().toUsize()

public actual fun sceNetInetSendto(s: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, toLen: SocklenT): Usize =
    wasmLibcPspSceNetInetSendto(pspNapiAddon, s, buf.rawAddress.toString(), len.toLong().toString(), flags, to.rawAddress.toString(), toLen.toInt()).toULong().toUsize()

public actual fun sceNetInetSetsockopt(s: Int, level: Int, optName: Int, optVal: ConstPtr, optLen: SocklenT): Int =
    wasmLibcPspSceNetInetSetsockopt(pspNapiAddon, s, level, optName, optVal.rawAddress.toString(), optLen.toInt())

public actual fun sceNetInetShutdown(s: Int, how: Int): Int =
    wasmLibcPspSceNetInetShutdown(pspNapiAddon, s, how)

public actual fun sceNetInetSocket(domain: Int, type: Int, protocol: Int): Int =
    wasmLibcPspSceNetInetSocket(pspNapiAddon, domain, type, protocol)

public actual fun sceNetInetClose(s: Int): Int =
    wasmLibcPspSceNetInetClose(pspNapiAddon, s)

public actual fun sceNetInetGetErrno(): Int =
    wasmLibcPspSceNetInetGetErrno(pspNapiAddon)

public actual fun sceSslInit(unknown1: Int): Int =
    wasmLibcPspSceSslInit(pspNapiAddon, unknown1)

public actual fun sceSslEnd(): Int =
    wasmLibcPspSceSslEnd(pspNapiAddon)

public actual fun sceSslGetUsedMemoryMax(memory: MutPtr): Int =
    wasmLibcPspSceSslGetUsedMemoryMax(pspNapiAddon, memory.rawAddress.toString())

public actual fun sceSslGetUsedMemoryCurrent(memory: MutPtr): Int =
    wasmLibcPspSceSslGetUsedMemoryCurrent(pspNapiAddon, memory.rawAddress.toString())

public actual fun sceHttpInit(unknown1: UInt): Int =
    wasmLibcPspSceHttpInit(pspNapiAddon, unknown1.toInt())

public actual fun sceHttpEnd(): Int =
    wasmLibcPspSceHttpEnd(pspNapiAddon)

public actual fun sceHttpCreateTemplate(agent: MutPtr, unknown1: Int, unknown2: Int): Int =
    wasmLibcPspSceHttpCreateTemplate(pspNapiAddon, agent.rawAddress.toString(), unknown1, unknown2)

public actual fun sceHttpDeleteTemplate(templateid: Int): Int =
    wasmLibcPspSceHttpDeleteTemplate(pspNapiAddon, templateid)

public actual fun sceHttpCreateConnection(templateid: Int, host: MutPtr, unknown1: MutPtr, port: UShort, unknown2: Int): Int =
    wasmLibcPspSceHttpCreateConnection(pspNapiAddon, templateid, host.rawAddress.toString(), unknown1.rawAddress.toString(), port.toInt(), unknown2)

public actual fun sceHttpCreateConnectionWithURL(templateid: Int, url: ConstPtr, unknown1: Int): Int =
    wasmLibcPspSceHttpCreateConnectionWithURL(pspNapiAddon, templateid, url.rawAddress.toString(), unknown1)

public actual fun sceHttpDeleteConnection(connectionId: Int): Int =
    wasmLibcPspSceHttpDeleteConnection(pspNapiAddon, connectionId)

public actual fun sceHttpCreateRequest(connectionId: Int, method: HttpMethod, path: MutPtr, contentLength: ULong): Int =
    wasmLibcPspSceHttpCreateRequest(pspNapiAddon, connectionId, method.toInt(), path.rawAddress.toString(), contentLength.toLong().toString())

public actual fun sceHttpCreateRequestWithURL(connectionId: Int, method: HttpMethod, url: MutPtr, contentLength: ULong): Int =
    wasmLibcPspSceHttpCreateRequestWithURL(pspNapiAddon, connectionId, method.toInt(), url.rawAddress.toString(), contentLength.toLong().toString())

public actual fun sceHttpDeleteRequest(requestId: Int): Int =
    wasmLibcPspSceHttpDeleteRequest(pspNapiAddon, requestId)

public actual fun sceHttpSendRequest(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    wasmLibcPspSceHttpSendRequest(pspNapiAddon, requestId, data.rawAddress.toString(), dataSize.toInt())

public actual fun sceHttpAbortRequest(requestId: Int): Int =
    wasmLibcPspSceHttpAbortRequest(pspNapiAddon, requestId)

public actual fun sceHttpReadData(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    wasmLibcPspSceHttpReadData(pspNapiAddon, requestId, data.rawAddress.toString(), dataSize.toInt())

public actual fun sceHttpGetContentLength(requestId: Int, contentLength: MutPtr): Int =
    wasmLibcPspSceHttpGetContentLength(pspNapiAddon, requestId, contentLength.rawAddress.toString())

public actual fun sceHttpGetStatusCode(requestId: Int, statusCode: MutPtr): Int =
    wasmLibcPspSceHttpGetStatusCode(pspNapiAddon, requestId, statusCode.rawAddress.toString())

public actual fun sceHttpSetResolveTimeOut(id: Int, timeout: UInt): Int =
    wasmLibcPspSceHttpSetResolveTimeOut(pspNapiAddon, id, timeout.toInt())

public actual fun sceHttpSetResolveRetry(id: Int, count: Int): Int =
    wasmLibcPspSceHttpSetResolveRetry(pspNapiAddon, id, count)

public actual fun sceHttpSetConnectTimeOut(id: Int, timeout: UInt): Int =
    wasmLibcPspSceHttpSetConnectTimeOut(pspNapiAddon, id, timeout.toInt())

public actual fun sceHttpSetSendTimeOut(id: Int, timeout: UInt): Int =
    wasmLibcPspSceHttpSetSendTimeOut(pspNapiAddon, id, timeout.toInt())

public actual fun sceHttpSetRecvTimeOut(id: Int, timeout: UInt): Int =
    wasmLibcPspSceHttpSetRecvTimeOut(pspNapiAddon, id, timeout.toInt())

public actual fun sceHttpEnableKeepAlive(id: Int): Int =
    wasmLibcPspSceHttpEnableKeepAlive(pspNapiAddon, id)

public actual fun sceHttpDisableKeepAlive(id: Int): Int =
    wasmLibcPspSceHttpDisableKeepAlive(pspNapiAddon, id)

public actual fun sceHttpEnableRedirect(id: Int): Int =
    wasmLibcPspSceHttpEnableRedirect(pspNapiAddon, id)

public actual fun sceHttpDisableRedirect(id: Int): Int =
    wasmLibcPspSceHttpDisableRedirect(pspNapiAddon, id)

public actual fun sceHttpEnableCookie(id: Int): Int =
    wasmLibcPspSceHttpEnableCookie(pspNapiAddon, id)

public actual fun sceHttpDisableCookie(id: Int): Int =
    wasmLibcPspSceHttpDisableCookie(pspNapiAddon, id)

public actual fun sceHttpSaveSystemCookie(): Int =
    wasmLibcPspSceHttpSaveSystemCookie(pspNapiAddon)

public actual fun sceHttpLoadSystemCookie(): Int =
    wasmLibcPspSceHttpLoadSystemCookie(pspNapiAddon)

public actual fun sceHttpAddExtraHeader(id: Int, name: MutPtr, value: MutPtr, unknown1: Int): Int =
    wasmLibcPspSceHttpAddExtraHeader(pspNapiAddon, id, name.rawAddress.toString(), value.rawAddress.toString(), unknown1)

public actual fun sceHttpDeleteHeader(id: Int, name: ConstPtr): Int =
    wasmLibcPspSceHttpDeleteHeader(pspNapiAddon, id, name.rawAddress.toString())

public actual fun sceHttpsInit(unknown1: Int, unknown2: Int, unknown3: Int, unknown4: Int): Int =
    wasmLibcPspSceHttpsInit(pspNapiAddon, unknown1, unknown2, unknown3, unknown4)

public actual fun sceHttpsEnd(): Int =
    wasmLibcPspSceHttpsEnd(pspNapiAddon)

public actual fun sceHttpsLoadDefaultCert(unknown1: Int, unknown2: Int): Int =
    wasmLibcPspSceHttpsLoadDefaultCert(pspNapiAddon, unknown1, unknown2)

public actual fun sceHttpDisableAuth(id: Int): Int =
    wasmLibcPspSceHttpDisableAuth(pspNapiAddon, id)

public actual fun sceHttpDisableCache(id: Int): Int =
    wasmLibcPspSceHttpDisableCache(pspNapiAddon, id)

public actual fun sceHttpEnableAuth(id: Int): Int =
    wasmLibcPspSceHttpEnableAuth(pspNapiAddon, id)

public actual fun sceHttpEnableCache(id: Int): Int =
    wasmLibcPspSceHttpEnableCache(pspNapiAddon, id)

public actual fun sceHttpEndCache(): Int =
    wasmLibcPspSceHttpEndCache(pspNapiAddon)

public actual fun sceHttpGetAllHeader(request: Int, header: MutPtr, headerSize: MutPtr): Int =
    wasmLibcPspSceHttpGetAllHeader(pspNapiAddon, request, header.rawAddress.toString(), headerSize.rawAddress.toString())

public actual fun sceHttpGetNetworkErrno(request: Int, errNum: MutPtr): Int =
    wasmLibcPspSceHttpGetNetworkErrno(pspNapiAddon, request, errNum.rawAddress.toString())

public actual fun sceHttpGetProxy(id: Int, activateFlag: MutPtr, mode: MutPtr, proxyHost: MutPtr, len: Usize, proxyPort: MutPtr): Int =
    wasmLibcPspSceHttpGetProxy(pspNapiAddon, id, activateFlag.rawAddress.toString(), mode.rawAddress.toString(), proxyHost.rawAddress.toString(), len.toLong().toString(), proxyPort.rawAddress.toString())

public actual fun sceHttpInitCache(maxSize: Usize): Int =
    wasmLibcPspSceHttpInitCache(pspNapiAddon, maxSize.toLong().toString())

public actual fun sceHttpSetAuthInfoCB(id: Int, cbfunc: CFnPtr?): Int =
    wasmLibcPspSceHttpSetAuthInfoCB(pspNapiAddon, id, (cbfunc?.rawAddress ?: 0L).toString())

public actual fun sceHttpSetProxy(id: Int, activateFlag: Int, mode: Int, newProxyHost: ConstPtr, newProxyPort: UShort): Int =
    wasmLibcPspSceHttpSetProxy(pspNapiAddon, id, activateFlag, mode, newProxyHost.rawAddress.toString(), newProxyPort.toInt())

public actual fun sceHttpSetResHeaderMaxSize(id: Int, headerSize: UInt): Int =
    wasmLibcPspSceHttpSetResHeaderMaxSize(pspNapiAddon, id, headerSize.toInt())

public actual fun sceHttpSetMallocFunction(mallocFunc: CFnPtr?, freeFunc: CFnPtr?, reallocFunc: CFnPtr?): Int =
    wasmLibcPspSceHttpSetMallocFunction(pspNapiAddon, (mallocFunc?.rawAddress ?: 0L).toString(), (freeFunc?.rawAddress ?: 0L).toString(), (reallocFunc?.rawAddress ?: 0L).toString())

public actual fun sceNetResolverInit(): Int =
    wasmLibcPspSceNetResolverInit(pspNapiAddon)

public actual fun sceNetResolverCreate(rid: MutPtr, buf: MutPtr, bufLength: UInt): Int =
    wasmLibcPspSceNetResolverCreate(pspNapiAddon, rid.rawAddress.toString(), buf.rawAddress.toString(), bufLength.toInt())

public actual fun sceNetResolverDelete(rid: Int): Int =
    wasmLibcPspSceNetResolverDelete(pspNapiAddon, rid)

public actual fun sceNetResolverStartNtoA(rid: Int, hostname: ConstPtr, addr: MutPtr, timeout: UInt, retry: Int): Int =
    wasmLibcPspSceNetResolverStartNtoA(pspNapiAddon, rid, hostname.rawAddress.toString(), addr.rawAddress.toString(), timeout.toInt(), retry)

public actual fun sceNetResolverStartAtoN(rid: Int, addr: ConstPtr, hostname: MutPtr, hostnameLen: UInt, timeout: UInt, retry: Int): Int =
    wasmLibcPspSceNetResolverStartAtoN(pspNapiAddon, rid, addr.rawAddress.toString(), hostname.rawAddress.toString(), hostnameLen.toInt(), timeout.toInt(), retry)

public actual fun sceNetResolverStop(rid: Int): Int =
    wasmLibcPspSceNetResolverStop(pspNapiAddon, rid)

public actual fun sceNetResolverTerm(): Int =
    wasmLibcPspSceNetResolverTerm(pspNapiAddon)
