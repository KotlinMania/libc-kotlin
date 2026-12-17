@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.psp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

private val pspNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun sceAudioChReserve(channel: Int, sampleCount: Int, format: AudioFormat): Int =
    (pspNapiAddon.libcPspSceAudioChReserve(channel, sampleCount, format.toInt()) as Int)

public actual fun sceAudioChRelease(channel: Int): Int =
    (pspNapiAddon.libcPspSceAudioChRelease(channel) as Int)

public actual fun sceAudioOutput(channel: Int, vol: Int, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioOutput(channel, vol, buf.rawAddress.toString()) as Int)

public actual fun sceAudioOutputBlocking(channel: Int, vol: Int, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioOutputBlocking(channel, vol, buf.rawAddress.toString()) as Int)

public actual fun sceAudioOutputPanned(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioOutputPanned(channel, leftVol, rightVol, buf.rawAddress.toString()) as Int)

public actual fun sceAudioOutputPannedBlocking(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioOutputPannedBlocking(channel, leftVol, rightVol, buf.rawAddress.toString()) as Int)

public actual fun sceAudioGetChannelRestLen(channel: Int): Int =
    (pspNapiAddon.libcPspSceAudioGetChannelRestLen(channel) as Int)

public actual fun sceAudioGetChannelRestLength(channel: Int): Int =
    (pspNapiAddon.libcPspSceAudioGetChannelRestLength(channel) as Int)

public actual fun sceAudioSetChannelDataLen(channel: Int, sampleCount: Int): Int =
    (pspNapiAddon.libcPspSceAudioSetChannelDataLen(channel, sampleCount) as Int)

public actual fun sceAudioChangeChannelConfig(channel: Int, format: AudioFormat): Int =
    (pspNapiAddon.libcPspSceAudioChangeChannelConfig(channel, format.toInt()) as Int)

public actual fun sceAudioChangeChannelVolume(channel: Int, leftVol: Int, rightVol: Int): Int =
    (pspNapiAddon.libcPspSceAudioChangeChannelVolume(channel, leftVol, rightVol) as Int)

public actual fun sceAudioOutput2Reserve(sampleCount: Int): Int =
    (pspNapiAddon.libcPspSceAudioOutput2Reserve(sampleCount) as Int)

public actual fun sceAudioOutput2Release(): Int =
    (pspNapiAddon.libcPspSceAudioOutput2Release() as Int)

public actual fun sceAudioOutput2ChangeLength(sampleCount: Int): Int =
    (pspNapiAddon.libcPspSceAudioOutput2ChangeLength(sampleCount) as Int)

public actual fun sceAudioOutput2OutputBlocking(vol: Int, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioOutput2OutputBlocking(vol, buf.rawAddress.toString()) as Int)

public actual fun sceAudioOutput2GetRestSample(): Int =
    (pspNapiAddon.libcPspSceAudioOutput2GetRestSample() as Int)

public actual fun sceAudioSRCChReserve(sampleCount: Int, freq: AudioOutputFrequency, channels: Int): Int =
    (pspNapiAddon.libcPspSceAudioSRCChReserve(sampleCount, freq.toInt(), channels) as Int)

public actual fun sceAudioSRCChRelease(): Int =
    (pspNapiAddon.libcPspSceAudioSRCChRelease() as Int)

public actual fun sceAudioSRCOutputBlocking(vol: Int, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioSRCOutputBlocking(vol, buf.rawAddress.toString()) as Int)

public actual fun sceAudioInputInit(unknown1: Int, gain: Int, unknown2: Int): Int =
    (pspNapiAddon.libcPspSceAudioInputInit(unknown1, gain, unknown2) as Int)

public actual fun sceAudioInputInitEx(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceAudioInputInitEx(params.rawAddress.toString()) as Int)

public actual fun sceAudioInputBlocking(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    pspNapiAddon.libcPspSceAudioInputBlocking(sampleCount, freq.toInt(), buf.rawAddress.toString())
}

public actual fun sceAudioInput(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    pspNapiAddon.libcPspSceAudioInput(sampleCount, freq.toInt(), buf.rawAddress.toString())
}

public actual fun sceAudioGetInputLength(): Int =
    (pspNapiAddon.libcPspSceAudioGetInputLength() as Int)

public actual fun sceAudioWaitInputEnd(): Int =
    (pspNapiAddon.libcPspSceAudioWaitInputEnd() as Int)

public actual fun sceAudioPollInputEnd(): Int =
    (pspNapiAddon.libcPspSceAudioPollInputEnd() as Int)

public actual fun sceAtracGetAtracID(uiCodecType: UInt): Int =
    (pspNapiAddon.libcPspSceAtracGetAtracID(uiCodecType.toInt()) as Int)

public actual fun sceAtracSetDataAndGetID(buf: MutPtr, bufsize: Usize): Int =
    (pspNapiAddon.libcPspSceAtracSetDataAndGetID(buf.rawAddress.toString(), bufsize.toLong().toString()) as Int)

public actual fun sceAtracDecodeData(atracId: Int, outSamples: MutPtr, outN: MutPtr, outEnd: MutPtr, outRemainFrame: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracDecodeData(atracId, outSamples.rawAddress.toString(), outN.rawAddress.toString(), outEnd.rawAddress.toString(), outRemainFrame.rawAddress.toString()) as Int)

public actual fun sceAtracGetRemainFrame(atracId: Int, outRemainFrame: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetRemainFrame(atracId, outRemainFrame.rawAddress.toString()) as Int)

public actual fun sceAtracGetStreamDataInfo(atracId: Int, writePointer: MutPtr, availableBytes: MutPtr, readOffset: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetStreamDataInfo(atracId, writePointer.rawAddress.toString(), availableBytes.rawAddress.toString(), readOffset.rawAddress.toString()) as Int)

public actual fun sceAtracAddStreamData(atracId: Int, bytesToAdd: UInt): Int =
    (pspNapiAddon.libcPspSceAtracAddStreamData(atracId, bytesToAdd.toInt()) as Int)

public actual fun sceAtracGetBitrate(atracId: Int, outBitrate: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetBitrate(atracId, outBitrate.rawAddress.toString()) as Int)

public actual fun sceAtracSetLoopNum(atracId: Int, nloops: Int): Int =
    (pspNapiAddon.libcPspSceAtracSetLoopNum(atracId, nloops) as Int)

public actual fun sceAtracReleaseAtracID(atracId: Int): Int =
    (pspNapiAddon.libcPspSceAtracReleaseAtracID(atracId) as Int)

public actual fun sceAtracGetNextSample(atracId: Int, outN: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetNextSample(atracId, outN.rawAddress.toString()) as Int)

public actual fun sceAtracGetMaxSample(atracId: Int, outMax: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetMaxSample(atracId, outMax.rawAddress.toString()) as Int)

public actual fun sceAtracGetBufferInfoForReseting(atracId: Int, uiSample: UInt, pbufferInfo: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetBufferInfoForReseting(atracId, uiSample.toInt(), pbufferInfo.rawAddress.toString()) as Int)

public actual fun sceAtracGetChannel(atracId: Int, puiChannel: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetChannel(atracId, puiChannel.rawAddress.toString()) as Int)

public actual fun sceAtracGetInternalErrorInfo(atracId: Int, piResult: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetInternalErrorInfo(atracId, piResult.rawAddress.toString()) as Int)

public actual fun sceAtracGetLoopStatus(atracId: Int, piLoopNum: MutPtr, puiLoopStatus: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetLoopStatus(atracId, piLoopNum.rawAddress.toString(), puiLoopStatus.rawAddress.toString()) as Int)

public actual fun sceAtracGetNextDecodePosition(atracId: Int, puiSamplePosition: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetNextDecodePosition(atracId, puiSamplePosition.rawAddress.toString()) as Int)

public actual fun sceAtracGetSecondBufferInfo(atracId: Int, puiPosition: MutPtr, puiDataByte: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetSecondBufferInfo(atracId, puiPosition.rawAddress.toString(), puiDataByte.rawAddress.toString()) as Int)

public actual fun sceAtracGetSoundSample(atracId: Int, piEndSample: MutPtr, piLoopStartSample: MutPtr, piLoopEndSample: MutPtr): Int =
    (pspNapiAddon.libcPspSceAtracGetSoundSample(atracId, piEndSample.rawAddress.toString(), piLoopStartSample.rawAddress.toString(), piLoopEndSample.rawAddress.toString()) as Int)

public actual fun sceAtracResetPlayPosition(atracId: Int, uiSample: UInt, uiWriteByteFirstBuf: UInt, uiWriteByteSecondBuf: UInt): Int =
    (pspNapiAddon.libcPspSceAtracResetPlayPosition(atracId, uiSample.toInt(), uiWriteByteFirstBuf.toInt(), uiWriteByteSecondBuf.toInt()) as Int)

public actual fun sceAtracSetData(atracId: Int, pucBufferAddr: MutPtr, uiBufferByte: UInt): Int =
    (pspNapiAddon.libcPspSceAtracSetData(atracId, pucBufferAddr.rawAddress.toString(), uiBufferByte.toInt()) as Int)

public actual fun sceAtracSetHalfwayBuffer(atracId: Int, pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    (pspNapiAddon.libcPspSceAtracSetHalfwayBuffer(atracId, pucBufferAddr.rawAddress.toString(), uiReadByte.toInt(), uiBufferByte.toInt()) as Int)

public actual fun sceAtracSetHalfwayBufferAndGetID(pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    (pspNapiAddon.libcPspSceAtracSetHalfwayBufferAndGetID(pucBufferAddr.rawAddress.toString(), uiReadByte.toInt(), uiBufferByte.toInt()) as Int)

public actual fun sceAtracSetSecondBuffer(atracId: Int, pucSecondBufferAddr: MutPtr, uiSecondBufferByte: UInt): Int =
    (pspNapiAddon.libcPspSceAtracSetSecondBuffer(atracId, pucSecondBufferAddr.rawAddress.toString(), uiSecondBufferByte.toInt()) as Int)

public actual fun sceCtrlSetSamplingCycle(cycle: Int): Int =
    (pspNapiAddon.libcPspSceCtrlSetSamplingCycle(cycle) as Int)

public actual fun sceCtrlGetSamplingCycle(pcycle: MutPtr): Int =
    (pspNapiAddon.libcPspSceCtrlGetSamplingCycle(pcycle.rawAddress.toString()) as Int)

public actual fun sceCtrlSetSamplingMode(mode: CtrlMode): Int =
    (pspNapiAddon.libcPspSceCtrlSetSamplingMode(mode.toInt()) as Int)

public actual fun sceCtrlGetSamplingMode(pmode: MutPtr): Int =
    (pspNapiAddon.libcPspSceCtrlGetSamplingMode(pmode.rawAddress.toString()) as Int)

public actual fun sceCtrlPeekBufferPositive(padData: MutPtr, count: Int): Int =
    (pspNapiAddon.libcPspSceCtrlPeekBufferPositive(padData.rawAddress.toString(), count) as Int)

public actual fun sceCtrlPeekBufferNegative(padData: MutPtr, count: Int): Int =
    (pspNapiAddon.libcPspSceCtrlPeekBufferNegative(padData.rawAddress.toString(), count) as Int)

public actual fun sceCtrlReadBufferPositive(padData: MutPtr, count: Int): Int =
    (pspNapiAddon.libcPspSceCtrlReadBufferPositive(padData.rawAddress.toString(), count) as Int)

public actual fun sceCtrlReadBufferNegative(padData: MutPtr, count: Int): Int =
    (pspNapiAddon.libcPspSceCtrlReadBufferNegative(padData.rawAddress.toString(), count) as Int)

public actual fun sceCtrlPeekLatch(latchData: MutPtr): Int =
    (pspNapiAddon.libcPspSceCtrlPeekLatch(latchData.rawAddress.toString()) as Int)

public actual fun sceCtrlReadLatch(latchData: MutPtr): Int =
    (pspNapiAddon.libcPspSceCtrlReadLatch(latchData.rawAddress.toString()) as Int)

public actual fun sceCtrlSetIdleCancelThreshold(idlereset: Int, idleback: Int): Int =
    (pspNapiAddon.libcPspSceCtrlSetIdleCancelThreshold(idlereset, idleback) as Int)

public actual fun sceCtrlGetIdleCancelThreshold(idlereset: MutPtr, idleback: MutPtr): Int =
    (pspNapiAddon.libcPspSceCtrlGetIdleCancelThreshold(idlereset.rawAddress.toString(), idleback.rawAddress.toString()) as Int)

public actual fun sceDisplaySetMode(mode: DisplayMode, width: Usize, height: Usize): UInt =
    (pspNapiAddon.libcPspSceDisplaySetMode(mode.toInt(), width.toLong().toString(), height.toLong().toString()) as Int).toUInt()

public actual fun sceDisplayGetMode(pmode: MutPtr, pwidth: MutPtr, pheight: MutPtr): Int =
    (pspNapiAddon.libcPspSceDisplayGetMode(pmode.rawAddress.toString(), pwidth.rawAddress.toString(), pheight.rawAddress.toString()) as Int)

public actual fun sceDisplaySetFrameBuf(topAddr: ConstPtr, bufferWidth: Usize, pixelFormat: DisplayPixelFormat, sync: DisplaySetBufSync): UInt =
    (pspNapiAddon.libcPspSceDisplaySetFrameBuf(topAddr.rawAddress.toString(), bufferWidth.toLong().toString(), pixelFormat.toInt(), sync.toInt()) as Int).toUInt()

public actual fun sceDisplayGetFrameBuf(topAddr: MutPtr, bufferWidth: MutPtr, pixelFormat: MutPtr, sync: DisplaySetBufSync): Int =
    (pspNapiAddon.libcPspSceDisplayGetFrameBuf(topAddr.rawAddress.toString(), bufferWidth.rawAddress.toString(), pixelFormat.rawAddress.toString(), sync.toInt()) as Int)

public actual fun sceDisplayGetVcount(): UInt =
    (pspNapiAddon.libcPspSceDisplayGetVcount() as Int).toUInt()

public actual fun sceDisplayWaitVblank(): Int =
    (pspNapiAddon.libcPspSceDisplayWaitVblank() as Int)

public actual fun sceDisplayWaitVblankCB(): Int =
    (pspNapiAddon.libcPspSceDisplayWaitVblankCB() as Int)

public actual fun sceDisplayWaitVblankStart(): Int =
    (pspNapiAddon.libcPspSceDisplayWaitVblankStart() as Int)

public actual fun sceDisplayWaitVblankStartCB(): Int =
    (pspNapiAddon.libcPspSceDisplayWaitVblankStartCB() as Int)

public actual fun sceDisplayGetAccumulatedHcount(): Int =
    (pspNapiAddon.libcPspSceDisplayGetAccumulatedHcount() as Int)

public actual fun sceDisplayGetCurrentHcount(): Int =
    (pspNapiAddon.libcPspSceDisplayGetCurrentHcount() as Int)

public actual fun sceDisplayGetFramePerSec(): Float =
    (pspNapiAddon.libcPspSceDisplayGetFramePerSec() as Double).toFloat()

public actual fun sceDisplayIsForeground(): Int =
    (pspNapiAddon.libcPspSceDisplayIsForeground() as Int)

public actual fun sceDisplayIsVblank(): Int =
    (pspNapiAddon.libcPspSceDisplayIsVblank() as Int)

public actual fun sceGeEdramGetSize(): UInt =
    (pspNapiAddon.libcPspSceGeEdramGetSize() as Int).toUInt()

public actual fun sceGeEdramGetAddr(): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceGeEdramGetAddr() as String).toLong())

public actual fun sceGeEdramSetAddrTranslation(width: Int): Int =
    (pspNapiAddon.libcPspSceGeEdramSetAddrTranslation(width) as Int)

public actual fun sceGeGetCmd(cmd: Int): UInt =
    (pspNapiAddon.libcPspSceGeGetCmd(cmd) as Int).toUInt()

public actual fun sceGeGetMtx(type: GeMatrixType, matrix: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeGetMtx(type.toInt(), matrix.rawAddress.toString()) as Int)

public actual fun sceGeGetStack(stackId: Int, stack: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeGetStack(stackId, stack.rawAddress.toString()) as Int)

public actual fun sceGeSaveContext(context: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeSaveContext(context.rawAddress.toString()) as Int)

public actual fun sceGeRestoreContext(context: ConstPtr): Int =
    (pspNapiAddon.libcPspSceGeRestoreContext(context.rawAddress.toString()) as Int)

public actual fun sceGeListEnQueue(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeListEnQueue(list.rawAddress.toString(), stall.rawAddress.toString(), cbid, arg.rawAddress.toString()) as Int)

public actual fun sceGeListEnQueueHead(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeListEnQueueHead(list.rawAddress.toString(), stall.rawAddress.toString(), cbid, arg.rawAddress.toString()) as Int)

public actual fun sceGeListDeQueue(qid: Int): Int =
    (pspNapiAddon.libcPspSceGeListDeQueue(qid) as Int)

public actual fun sceGeListUpdateStallAddr(qid: Int, stall: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeListUpdateStallAddr(qid, stall.rawAddress.toString()) as Int)

public actual fun sceGeListSync(qid: Int, syncType: Int): GeListState =
    GeListState.fromValue((pspNapiAddon.libcPspSceGeListSync(qid, syncType) as Int))

public actual fun sceGeDrawSync(syncType: Int): GeListState =
    GeListState.fromValue((pspNapiAddon.libcPspSceGeDrawSync(syncType) as Int))

public actual fun sceGeBreak(mode: Int, pParam: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeBreak(mode, pParam.rawAddress.toString()) as Int)

public actual fun sceGeContinue(): Int =
    (pspNapiAddon.libcPspSceGeContinue() as Int)

public actual fun sceGeSetCallback(cb: MutPtr): Int =
    (pspNapiAddon.libcPspSceGeSetCallback(cb.rawAddress.toString()) as Int)

public actual fun sceGeUnsetCallback(cbid: Int): Int =
    (pspNapiAddon.libcPspSceGeUnsetCallback(cbid) as Int)

public actual fun sceKernelExitGame() {
    pspNapiAddon.libcPspSceKernelExitGame()
}

public actual fun sceKernelRegisterExitCallback(id: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelRegisterExitCallback(id.value) as Int)

public actual fun sceKernelLoadExec(file: ConstPtr, param: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelLoadExec(file.rawAddress.toString(), param.rawAddress.toString()) as Int)

public actual fun sceKernelAllocPartitionMemory(partition: SceSysMemPartitionId, name: ConstPtr, type: SceSysMemBlockTypes, size: UInt, addr: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelAllocPartitionMemory(partition.toInt(), name.rawAddress.toString(), type.toInt(), size.toInt(), addr.rawAddress.toString()) as Int))

public actual fun sceKernelGetBlockHeadAddr(blockid: SceUid): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceKernelGetBlockHeadAddr(blockid.value) as String).toLong())

public actual fun sceKernelFreePartitionMemory(blockid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelFreePartitionMemory(blockid.value) as Int)

public actual fun sceKernelTotalFreeMemSize(): Usize =
    (pspNapiAddon.libcPspSceKernelTotalFreeMemSize() as String).toULong().toUsize()

public actual fun sceKernelMaxFreeMemSize(): Usize =
    (pspNapiAddon.libcPspSceKernelMaxFreeMemSize() as String).toULong().toUsize()

public actual fun sceKernelDevkitVersion(): UInt =
    (pspNapiAddon.libcPspSceKernelDevkitVersion() as Int).toUInt()

public actual fun sceKernelSetCompiledSdkVersion(version: UInt): Int =
    (pspNapiAddon.libcPspSceKernelSetCompiledSdkVersion(version.toInt()) as Int)

public actual fun sceKernelGetCompiledSdkVersion(): UInt =
    (pspNapiAddon.libcPspSceKernelGetCompiledSdkVersion() as Int).toUInt()

public actual fun sceKernelLibcTime(t: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelLibcTime(t.rawAddress.toString()) as Int)

public actual fun sceKernelLibcClock(): UInt =
    (pspNapiAddon.libcPspSceKernelLibcClock() as Int).toUInt()

public actual fun sceKernelLibcGettimeofday(tp: MutPtr, tzp: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelLibcGettimeofday(tp.rawAddress.toString(), tzp.rawAddress.toString()) as Int)

public actual fun sceKernelDcacheWritebackAll() {
    pspNapiAddon.libcPspSceKernelDcacheWritebackAll()
}

public actual fun sceKernelDcacheWritebackInvalidateAll() {
    pspNapiAddon.libcPspSceKernelDcacheWritebackInvalidateAll()
}

public actual fun sceKernelDcacheWritebackRange(p: ConstPtr, size: UInt) {
    pspNapiAddon.libcPspSceKernelDcacheWritebackRange(p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelDcacheWritebackInvalidateRange(p: ConstPtr, size: UInt) {
    pspNapiAddon.libcPspSceKernelDcacheWritebackInvalidateRange(p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelDcacheInvalidateRange(p: ConstPtr, size: UInt) {
    pspNapiAddon.libcPspSceKernelDcacheInvalidateRange(p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelIcacheInvalidateAll() {
    pspNapiAddon.libcPspSceKernelIcacheInvalidateAll()
}

public actual fun sceKernelIcacheInvalidateRange(p: ConstPtr, size: UInt) {
    pspNapiAddon.libcPspSceKernelIcacheInvalidateRange(p.rawAddress.toString(), size.toInt())
}

public actual fun sceKernelUtilsMt19937Init(ctx: MutPtr, seed: UInt): Int =
    (pspNapiAddon.libcPspSceKernelUtilsMt19937Init(ctx.rawAddress.toString(), seed.toInt()) as Int)

public actual fun sceKernelUtilsMt19937UInt(ctx: MutPtr): UInt =
    (pspNapiAddon.libcPspSceKernelUtilsMt19937UInt(ctx.rawAddress.toString()) as Int).toUInt()

public actual fun sceKernelUtilsMd5Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUtilsMd5Digest(data.rawAddress.toString(), size.toInt(), digest.rawAddress.toString()) as Int)

public actual fun sceKernelUtilsMd5BlockInit(ctx: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUtilsMd5BlockInit(ctx.rawAddress.toString()) as Int)

public actual fun sceKernelUtilsMd5BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    (pspNapiAddon.libcPspSceKernelUtilsMd5BlockUpdate(ctx.rawAddress.toString(), data.rawAddress.toString(), size.toInt()) as Int)

public actual fun sceKernelUtilsMd5BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUtilsMd5BlockResult(ctx.rawAddress.toString(), digest.rawAddress.toString()) as Int)

public actual fun sceKernelUtilsSha1Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUtilsSha1Digest(data.rawAddress.toString(), size.toInt(), digest.rawAddress.toString()) as Int)

public actual fun sceKernelUtilsSha1BlockInit(ctx: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUtilsSha1BlockInit(ctx.rawAddress.toString()) as Int)

public actual fun sceKernelUtilsSha1BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    (pspNapiAddon.libcPspSceKernelUtilsSha1BlockUpdate(ctx.rawAddress.toString(), data.rawAddress.toString(), size.toInt()) as Int)

public actual fun sceKernelUtilsSha1BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUtilsSha1BlockResult(ctx.rawAddress.toString(), digest.rawAddress.toString()) as Int)

public actual fun sceKernelRegisterSubIntrHandler(intNo: Int, no: Int, handler: MutPtr, arg: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelRegisterSubIntrHandler(intNo, no, handler.rawAddress.toString(), arg.rawAddress.toString()) as Int)

public actual fun sceKernelReleaseSubIntrHandler(intNo: Int, no: Int): Int =
    (pspNapiAddon.libcPspSceKernelReleaseSubIntrHandler(intNo, no) as Int)

public actual fun sceKernelEnableSubIntr(intNo: Int, no: Int): Int =
    (pspNapiAddon.libcPspSceKernelEnableSubIntr(intNo, no) as Int)

public actual fun sceKernelDisableSubIntr(intNo: Int, no: Int): Int =
    (pspNapiAddon.libcPspSceKernelDisableSubIntr(intNo, no) as Int)

public actual fun queryIntrHandlerInfo(intrCode: SceUid, subIntrCode: SceUid, data: MutPtr): Int =
    (pspNapiAddon.libcPspQueryIntrHandlerInfo(intrCode.value, subIntrCode.value, data.rawAddress.toString()) as Int)

public actual fun sceKernelCpuSuspendIntr(): UInt =
    (pspNapiAddon.libcPspSceKernelCpuSuspendIntr() as Int).toUInt()

public actual fun sceKernelCpuResumeIntr(flags: UInt) {
    pspNapiAddon.libcPspSceKernelCpuResumeIntr(flags.toInt())
}

public actual fun sceKernelCpuResumeIntrWithSync(flags: UInt) {
    pspNapiAddon.libcPspSceKernelCpuResumeIntrWithSync(flags.toInt())
}

public actual fun sceKernelIsCpuIntrSuspended(flags: UInt): Int =
    (pspNapiAddon.libcPspSceKernelIsCpuIntrSuspended(flags.toInt()) as Int)

public actual fun sceKernelIsCpuIntrEnable(): Int =
    (pspNapiAddon.libcPspSceKernelIsCpuIntrEnable() as Int)

public actual fun sceKernelLoadModule(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelLoadModule(path.rawAddress.toString(), flags, option.rawAddress.toString()) as Int))

public actual fun sceKernelLoadModuleMs(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelLoadModuleMs(path.rawAddress.toString(), flags, option.rawAddress.toString()) as Int))

public actual fun sceKernelLoadModuleByID(fid: SceUid, flags: Int, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelLoadModuleByID(fid.value, flags, option.rawAddress.toString()) as Int))

public actual fun sceKernelLoadModuleBufferUsbWlan(bufSize: Usize, buf: MutPtr, flags: Int, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelLoadModuleBufferUsbWlan(bufSize.toLong().toString(), buf.rawAddress.toString(), flags, option.rawAddress.toString()) as Int))

public actual fun sceKernelStartModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelStartModule(modId.value, argSize.toLong().toString(), argp.rawAddress.toString(), status.rawAddress.toString(), option.rawAddress.toString()) as Int)

public actual fun sceKernelStopModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelStopModule(modId.value, argSize.toLong().toString(), argp.rawAddress.toString(), status.rawAddress.toString(), option.rawAddress.toString()) as Int)

public actual fun sceKernelUnloadModule(modId: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelUnloadModule(modId.value) as Int)

public actual fun sceKernelSelfStopUnloadModule(unknown: Int, argSize: Usize, argp: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSelfStopUnloadModule(unknown, argSize.toLong().toString(), argp.rawAddress.toString()) as Int)

public actual fun sceKernelStopUnloadSelfModule(argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelStopUnloadSelfModule(argSize.toLong().toString(), argp.rawAddress.toString(), status.rawAddress.toString(), option.rawAddress.toString()) as Int)

public actual fun sceKernelQueryModuleInfo(modId: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelQueryModuleInfo(modId.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelGetModuleIdList(readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelGetModuleIdList(readBuf.rawAddress.toString(), readBufSize, idCount.rawAddress.toString()) as Int)

public actual fun sceKernelVolatileMemLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelVolatileMemLock(unk, ptr.rawAddress.toString(), size.rawAddress.toString()) as Int)

public actual fun sceKernelVolatileMemTryLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelVolatileMemTryLock(unk, ptr.rawAddress.toString(), size.rawAddress.toString()) as Int)

public actual fun sceKernelVolatileMemUnlock(unk: Int): Int =
    (pspNapiAddon.libcPspSceKernelVolatileMemUnlock(unk) as Int)

public actual fun sceKernelStdin(): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelStdin() as Int))

public actual fun sceKernelStdout(): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelStdout() as Int))

public actual fun sceKernelStderr(): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelStderr() as Int))

public actual fun sceKernelGetThreadmanIdType(uid: SceUid): SceKernelIdListType =
    SceKernelIdListType.fromValue((pspNapiAddon.libcPspSceKernelGetThreadmanIdType(uid.value) as Int).toUInt())

public actual fun sceKernelCreateThread(name: ConstPtr, entry: CFnPtr, initPriority: Int, stackSize: Int, attr: Int, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateThread(name.rawAddress.toString(), entry.rawAddress.toString(), initPriority, stackSize, attr, option.rawAddress.toString()) as Int))

public actual fun sceKernelDeleteThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteThread(thid.value) as Int)

public actual fun sceKernelStartThread(id: SceUid, argLen: Usize, argP: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelStartThread(id.value, argLen.toLong().toString(), argP.rawAddress.toString()) as Int)

public actual fun sceKernelExitThread(status: Int): Int =
    (pspNapiAddon.libcPspSceKernelExitThread(status) as Int)

public actual fun sceKernelExitDeleteThread(status: Int): Int =
    (pspNapiAddon.libcPspSceKernelExitDeleteThread(status) as Int)

public actual fun sceKernelTerminateThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelTerminateThread(thid.value) as Int)

public actual fun sceKernelTerminateDeleteThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelTerminateDeleteThread(thid.value) as Int)

public actual fun sceKernelSuspendDispatchThread(): Int =
    (pspNapiAddon.libcPspSceKernelSuspendDispatchThread() as Int)

public actual fun sceKernelResumeDispatchThread(state: Int): Int =
    (pspNapiAddon.libcPspSceKernelResumeDispatchThread(state) as Int)

public actual fun sceKernelSleepThread(): Int =
    (pspNapiAddon.libcPspSceKernelSleepThread() as Int)

public actual fun sceKernelSleepThreadCB(): Int =
    (pspNapiAddon.libcPspSceKernelSleepThreadCB() as Int)

public actual fun sceKernelWakeupThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelWakeupThread(thid.value) as Int)

public actual fun sceKernelCancelWakeupThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelCancelWakeupThread(thid.value) as Int)

public actual fun sceKernelSuspendThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelSuspendThread(thid.value) as Int)

public actual fun sceKernelResumeThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelResumeThread(thid.value) as Int)

public actual fun sceKernelWaitThreadEnd(thid: SceUid, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelWaitThreadEnd(thid.value, timeout.rawAddress.toString()) as Int)

public actual fun sceKernelWaitThreadEndCB(thid: SceUid, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelWaitThreadEndCB(thid.value, timeout.rawAddress.toString()) as Int)

public actual fun sceKernelDelayThread(delay: UInt): Int =
    (pspNapiAddon.libcPspSceKernelDelayThread(delay.toInt()) as Int)

public actual fun sceKernelDelayThreadCB(delay: UInt): Int =
    (pspNapiAddon.libcPspSceKernelDelayThreadCB(delay.toInt()) as Int)

public actual fun sceKernelDelaySysClockThread(delay: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelDelaySysClockThread(delay.rawAddress.toString()) as Int)

public actual fun sceKernelDelaySysClockThreadCB(delay: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelDelaySysClockThreadCB(delay.rawAddress.toString()) as Int)

public actual fun sceKernelChangeCurrentThreadAttr(unknown: Int, attr: Int): Int =
    (pspNapiAddon.libcPspSceKernelChangeCurrentThreadAttr(unknown, attr) as Int)

public actual fun sceKernelChangeThreadPriority(thid: SceUid, priority: Int): Int =
    (pspNapiAddon.libcPspSceKernelChangeThreadPriority(thid.value, priority) as Int)

public actual fun sceKernelRotateThreadReadyQueue(priority: Int): Int =
    (pspNapiAddon.libcPspSceKernelRotateThreadReadyQueue(priority) as Int)

public actual fun sceKernelReleaseWaitThread(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelReleaseWaitThread(thid.value) as Int)

public actual fun sceKernelGetThreadId(): Int =
    (pspNapiAddon.libcPspSceKernelGetThreadId() as Int)

public actual fun sceKernelGetThreadCurrentPriority(): Int =
    (pspNapiAddon.libcPspSceKernelGetThreadCurrentPriority() as Int)

public actual fun sceKernelGetThreadExitStatus(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelGetThreadExitStatus(thid.value) as Int)

public actual fun sceKernelCheckThreadStack(): Int =
    (pspNapiAddon.libcPspSceKernelCheckThreadStack() as Int)

public actual fun sceKernelGetThreadStackFreeSize(thid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelGetThreadStackFreeSize(thid.value) as Int)

public actual fun sceKernelReferThreadStatus(thid: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferThreadStatus(thid.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelReferThreadRunStatus(thid: SceUid, status: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferThreadRunStatus(thid.value, status.rawAddress.toString()) as Int)

public actual fun sceKernelCreateSema(name: ConstPtr, attr: UInt, initVal: Int, maxVal: Int, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateSema(name.rawAddress.toString(), attr.toInt(), initVal, maxVal, option.rawAddress.toString()) as Int))

public actual fun sceKernelDeleteSema(semaId: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteSema(semaId.value) as Int)

public actual fun sceKernelSignalSema(semaId: SceUid, signal: Int): Int =
    (pspNapiAddon.libcPspSceKernelSignalSema(semaId.value, signal) as Int)

public actual fun sceKernelWaitSema(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelWaitSema(semaId.value, signal, timeout.rawAddress.toString()) as Int)

public actual fun sceKernelWaitSemaCB(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelWaitSemaCB(semaId.value, signal, timeout.rawAddress.toString()) as Int)

public actual fun sceKernelPollSema(semaId: SceUid, signal: Int): Int =
    (pspNapiAddon.libcPspSceKernelPollSema(semaId.value, signal) as Int)

public actual fun sceKernelReferSemaStatus(semaId: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferSemaStatus(semaId.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelCreateEventFlag(name: ConstPtr, attr: Int, bits: Int, opt: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateEventFlag(name.rawAddress.toString(), attr, bits, opt.rawAddress.toString()) as Int))

public actual fun sceKernelSetEventFlag(evId: SceUid, bits: UInt): Int =
    (pspNapiAddon.libcPspSceKernelSetEventFlag(evId.value, bits.toInt()) as Int)

public actual fun sceKernelClearEventFlag(evId: SceUid, bits: UInt): Int =
    (pspNapiAddon.libcPspSceKernelClearEventFlag(evId.value, bits.toInt()) as Int)

public actual fun sceKernelPollEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelPollEventFlag(evId.value, bits.toInt(), wait, outBits.rawAddress.toString()) as Int)

public actual fun sceKernelWaitEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelWaitEventFlag(evId.value, bits.toInt(), wait, outBits.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelWaitEventFlagCB(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelWaitEventFlagCB(evId.value, bits.toInt(), wait, outBits.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelDeleteEventFlag(evId: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteEventFlag(evId.value) as Int)

public actual fun sceKernelReferEventFlagStatus(event: SceUid, status: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferEventFlagStatus(event.value, status.rawAddress.toString()) as Int)

public actual fun sceKernelCreateMbx(name: ConstPtr, attr: UInt, option: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateMbx(name.rawAddress.toString(), attr.toInt(), option.rawAddress.toString()) as Int))

public actual fun sceKernelDeleteMbx(mbxId: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteMbx(mbxId.value) as Int)

public actual fun sceKernelSendMbx(mbxId: SceUid, message: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSendMbx(mbxId.value, message.rawAddress.toString()) as Int)

public actual fun sceKernelReceiveMbx(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReceiveMbx(mbxId.value, message.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelReceiveMbxCB(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReceiveMbxCB(mbxId.value, message.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelPollMbx(mbxId: SceUid, pmessage: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelPollMbx(mbxId.value, pmessage.rawAddress.toString()) as Int)

public actual fun sceKernelCancelReceiveMbx(mbxId: SceUid, num: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelCancelReceiveMbx(mbxId.value, num.rawAddress.toString()) as Int)

public actual fun sceKernelReferMbxStatus(mbxId: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferMbxStatus(mbxId.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelSetAlarm(clock: UInt, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelSetAlarm(clock.toInt(), handler.rawAddress.toString(), common.rawAddress.toString()) as Int))

public actual fun sceKernelSetSysClockAlarm(clock: MutPtr, handler: MutPtr, common: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelSetSysClockAlarm(clock.rawAddress.toString(), handler.rawAddress.toString(), common.rawAddress.toString()) as Int))

public actual fun sceKernelCancelAlarm(alarmId: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelCancelAlarm(alarmId.value) as Int)

public actual fun sceKernelReferAlarmStatus(alarmId: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferAlarmStatus(alarmId.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelCreateCallback(name: ConstPtr, func: CFnPtr, arg: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateCallback(name.rawAddress.toString(), func.rawAddress.toString(), arg.rawAddress.toString()) as Int))

public actual fun sceKernelReferCallbackStatus(cb: SceUid, status: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferCallbackStatus(cb.value, status.rawAddress.toString()) as Int)

public actual fun sceKernelDeleteCallback(cb: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteCallback(cb.value) as Int)

public actual fun sceKernelNotifyCallback(cb: SceUid, arg2: Int): Int =
    (pspNapiAddon.libcPspSceKernelNotifyCallback(cb.value, arg2) as Int)

public actual fun sceKernelCancelCallback(cb: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelCancelCallback(cb.value) as Int)

public actual fun sceKernelGetCallbackCount(cb: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelGetCallbackCount(cb.value) as Int)

public actual fun sceKernelCheckCallback(): Int =
    (pspNapiAddon.libcPspSceKernelCheckCallback() as Int)

public actual fun sceKernelGetThreadmanIdList(type: SceKernelIdListType, readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelGetThreadmanIdList(type.toInt(), readBuf.rawAddress.toString(), readBufSize, idCount.rawAddress.toString()) as Int)

public actual fun sceKernelReferSystemStatus(status: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferSystemStatus(status.rawAddress.toString()) as Int)

public actual fun sceKernelCreateMsgPipe(name: ConstPtr, part: Int, attr: Int, unk1: MutPtr, opt: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateMsgPipe(name.rawAddress.toString(), part, attr, unk1.rawAddress.toString(), opt.rawAddress.toString()) as Int))

public actual fun sceKernelDeleteMsgPipe(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteMsgPipe(uid.value) as Int)

public actual fun sceKernelSendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSendMsgPipe(uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelSendMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSendMsgPipeCB(uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelTrySendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelTrySendMsgPipe(uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString()) as Int)

public actual fun sceKernelReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReceiveMsgPipe(uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelReceiveMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReceiveMsgPipeCB(uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelTryReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelTryReceiveMsgPipe(uid.value, message.rawAddress.toString(), size.toInt(), unk1, unk2.rawAddress.toString()) as Int)

public actual fun sceKernelCancelMsgPipe(uid: SceUid, send: MutPtr, recv: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelCancelMsgPipe(uid.value, send.rawAddress.toString(), recv.rawAddress.toString()) as Int)

public actual fun sceKernelReferMsgPipeStatus(uid: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferMsgPipeStatus(uid.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelCreateVpl(name: ConstPtr, part: Int, attr: Int, size: UInt, opt: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateVpl(name.rawAddress.toString(), part, attr, size.toInt(), opt.rawAddress.toString()) as Int))

public actual fun sceKernelDeleteVpl(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteVpl(uid.value) as Int)

public actual fun sceKernelAllocateVpl(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelAllocateVpl(uid.value, size.toInt(), data.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelAllocateVplCB(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelAllocateVplCB(uid.value, size.toInt(), data.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelTryAllocateVpl(uid: SceUid, size: UInt, data: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelTryAllocateVpl(uid.value, size.toInt(), data.rawAddress.toString()) as Int)

public actual fun sceKernelFreeVpl(uid: SceUid, data: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelFreeVpl(uid.value, data.rawAddress.toString()) as Int)

public actual fun sceKernelCancelVpl(uid: SceUid, num: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelCancelVpl(uid.value, num.rawAddress.toString()) as Int)

public actual fun sceKernelReferVplStatus(uid: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferVplStatus(uid.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelCreateFpl(name: ConstPtr, part: Int, attr: Int, size: UInt, blocks: UInt, opt: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelCreateFpl(name.rawAddress.toString(), part, attr, size.toInt(), blocks.toInt(), opt.rawAddress.toString()) as Int)

public actual fun sceKernelDeleteFpl(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteFpl(uid.value) as Int)

public actual fun sceKernelAllocateFpl(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelAllocateFpl(uid.value, data.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelAllocateFplCB(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelAllocateFplCB(uid.value, data.rawAddress.toString(), timeout.rawAddress.toString()) as Int)

public actual fun sceKernelTryAllocateFpl(uid: SceUid, data: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelTryAllocateFpl(uid.value, data.rawAddress.toString()) as Int)

public actual fun sceKernelFreeFpl(uid: SceUid, data: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelFreeFpl(uid.value, data.rawAddress.toString()) as Int)

public actual fun sceKernelCancelFpl(uid: SceUid, pnum: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelCancelFpl(uid.value, pnum.rawAddress.toString()) as Int)

public actual fun sceKernelReferFplStatus(uid: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferFplStatus(uid.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelUSec2SysClock(usec: UInt, clock: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelUSec2SysClock(usec.toInt(), clock.rawAddress.toString()) as Int)

public actual fun sceKernelUSec2SysClockWide(usec: UInt): Long =
    (pspNapiAddon.libcPspSceKernelUSec2SysClockWide(usec.toInt()) as String).toLong()

public actual fun sceKernelSysClock2USec(clock: MutPtr, low: MutPtr, high: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSysClock2USec(clock.rawAddress.toString(), low.rawAddress.toString(), high.rawAddress.toString()) as Int)

public actual fun sceKernelSysClock2USecWide(clock: Long, low: MutPtr, high: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSysClock2USecWide(clock.toString(), low.rawAddress.toString(), high.rawAddress.toString()) as Int)

public actual fun sceKernelGetSystemTime(time: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelGetSystemTime(time.rawAddress.toString()) as Int)

public actual fun sceKernelGetSystemTimeWide(): Long =
    (pspNapiAddon.libcPspSceKernelGetSystemTimeWide() as String).toLong()

public actual fun sceKernelGetSystemTimeLow(): UInt =
    (pspNapiAddon.libcPspSceKernelGetSystemTimeLow() as Int).toUInt()

public actual fun sceKernelCreateVTimer(name: ConstPtr, opt: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelCreateVTimer(name.rawAddress.toString(), opt.rawAddress.toString()) as Int))

public actual fun sceKernelDeleteVTimer(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelDeleteVTimer(uid.value) as Int)

public actual fun sceKernelGetVTimerBase(uid: SceUid, base: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelGetVTimerBase(uid.value, base.rawAddress.toString()) as Int)

public actual fun sceKernelGetVTimerBaseWide(uid: SceUid): Long =
    (pspNapiAddon.libcPspSceKernelGetVTimerBaseWide(uid.value) as String).toLong()

public actual fun sceKernelGetVTimerTime(uid: SceUid, time: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelGetVTimerTime(uid.value, time.rawAddress.toString()) as Int)

public actual fun sceKernelGetVTimerTimeWide(uid: SceUid): Long =
    (pspNapiAddon.libcPspSceKernelGetVTimerTimeWide(uid.value) as String).toLong()

public actual fun sceKernelSetVTimerTime(uid: SceUid, time: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSetVTimerTime(uid.value, time.rawAddress.toString()) as Int)

public actual fun sceKernelSetVTimerTimeWide(uid: SceUid, time: Long): Long =
    (pspNapiAddon.libcPspSceKernelSetVTimerTimeWide(uid.value, time.toString()) as String).toLong()

public actual fun sceKernelStartVTimer(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelStartVTimer(uid.value) as Int)

public actual fun sceKernelStopVTimer(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelStopVTimer(uid.value) as Int)

public actual fun sceKernelSetVTimerHandler(uid: SceUid, time: MutPtr, handler: CFnPtr, common: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSetVTimerHandler(uid.value, time.rawAddress.toString(), handler.rawAddress.toString(), common.rawAddress.toString()) as Int)

public actual fun sceKernelSetVTimerHandlerWide(uid: SceUid, time: Long, handler: CFnPtr, common: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelSetVTimerHandlerWide(uid.value, time.toString(), handler.rawAddress.toString(), common.rawAddress.toString()) as Int)

public actual fun sceKernelCancelVTimerHandler(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelCancelVTimerHandler(uid.value) as Int)

public actual fun sceKernelReferVTimerStatus(uid: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferVTimerStatus(uid.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelRegisterThreadEventHandler(name: ConstPtr, threadId: SceUid, mask: Int, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceKernelRegisterThreadEventHandler(name.rawAddress.toString(), threadId.value, mask, handler.rawAddress.toString(), common.rawAddress.toString()) as Int))

public actual fun sceKernelReleaseThreadEventHandler(uid: SceUid): Int =
    (pspNapiAddon.libcPspSceKernelReleaseThreadEventHandler(uid.value) as Int)

public actual fun sceKernelReferThreadEventHandlerStatus(uid: SceUid, info: MutPtr): Int =
    (pspNapiAddon.libcPspSceKernelReferThreadEventHandlerStatus(uid.value, info.rawAddress.toString()) as Int)

public actual fun sceKernelReferThreadProfiler(): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceKernelReferThreadProfiler() as String).toLong())

public actual fun sceKernelReferGlobalProfiler(): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceKernelReferGlobalProfiler() as String).toLong())

public actual fun sceUsbStart(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbStart(driverName.rawAddress.toString(), size, args.rawAddress.toString()) as Int)

public actual fun sceUsbStop(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbStop(driverName.rawAddress.toString(), size, args.rawAddress.toString()) as Int)

public actual fun sceUsbActivate(pid: UInt): Int =
    (pspNapiAddon.libcPspSceUsbActivate(pid.toInt()) as Int)

public actual fun sceUsbDeactivate(pid: UInt): Int =
    (pspNapiAddon.libcPspSceUsbDeactivate(pid.toInt()) as Int)

public actual fun sceUsbGetState(): Int =
    (pspNapiAddon.libcPspSceUsbGetState() as Int)

public actual fun sceUsbGetDrvState(driverName: ConstPtr): Int =
    (pspNapiAddon.libcPspSceUsbGetDrvState(driverName.rawAddress.toString()) as Int)

public actual fun sceUsbCamSetupStill(param: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamSetupStill(param.rawAddress.toString()) as Int)

public actual fun sceUsbCamSetupStillEx(param: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamSetupStillEx(param.rawAddress.toString()) as Int)

public actual fun sceUsbCamStillInputBlocking(buf: MutPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceUsbCamStillInputBlocking(buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceUsbCamStillInput(buf: MutPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceUsbCamStillInput(buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceUsbCamStillWaitInputEnd(): Int =
    (pspNapiAddon.libcPspSceUsbCamStillWaitInputEnd() as Int)

public actual fun sceUsbCamStillPollInputEnd(): Int =
    (pspNapiAddon.libcPspSceUsbCamStillPollInputEnd() as Int)

public actual fun sceUsbCamStillCancelInput(): Int =
    (pspNapiAddon.libcPspSceUsbCamStillCancelInput() as Int)

public actual fun sceUsbCamStillGetInputLength(): Int =
    (pspNapiAddon.libcPspSceUsbCamStillGetInputLength() as Int)

public actual fun sceUsbCamSetupVideo(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetupVideo(param.rawAddress.toString(), workArea.rawAddress.toString(), workAreaSize) as Int)

public actual fun sceUsbCamSetupVideoEx(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetupVideoEx(param.rawAddress.toString(), workArea.rawAddress.toString(), workAreaSize) as Int)

public actual fun sceUsbCamStartVideo(): Int =
    (pspNapiAddon.libcPspSceUsbCamStartVideo() as Int)

public actual fun sceUsbCamStopVideo(): Int =
    (pspNapiAddon.libcPspSceUsbCamStopVideo() as Int)

public actual fun sceUsbCamReadVideoFrameBlocking(buf: MutPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceUsbCamReadVideoFrameBlocking(buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceUsbCamReadVideoFrame(buf: MutPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceUsbCamReadVideoFrame(buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceUsbCamWaitReadVideoFrameEnd(): Int =
    (pspNapiAddon.libcPspSceUsbCamWaitReadVideoFrameEnd() as Int)

public actual fun sceUsbCamPollReadVideoFrameEnd(): Int =
    (pspNapiAddon.libcPspSceUsbCamPollReadVideoFrameEnd() as Int)

public actual fun sceUsbCamGetReadVideoFrameSize(): Int =
    (pspNapiAddon.libcPspSceUsbCamGetReadVideoFrameSize() as Int)

public actual fun sceUsbCamSetSaturation(saturation: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetSaturation(saturation) as Int)

public actual fun sceUsbCamSetBrightness(brightness: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetBrightness(brightness) as Int)

public actual fun sceUsbCamSetContrast(contrast: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetContrast(contrast) as Int)

public actual fun sceUsbCamSetSharpness(sharpness: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetSharpness(sharpness) as Int)

public actual fun sceUsbCamSetImageEffectMode(effectMode: UsbCamEffectMode): Int =
    (pspNapiAddon.libcPspSceUsbCamSetImageEffectMode(effectMode.toInt()) as Int)

public actual fun sceUsbCamSetEvLevel(exposureLevel: UsbCamEvLevel): Int =
    (pspNapiAddon.libcPspSceUsbCamSetEvLevel(exposureLevel.toInt()) as Int)

public actual fun sceUsbCamSetReverseMode(reverseFlags: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetReverseMode(reverseFlags) as Int)

public actual fun sceUsbCamSetZoom(zoom: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamSetZoom(zoom) as Int)

public actual fun sceUsbCamGetSaturation(saturation: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetSaturation(saturation.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetBrightness(brightness: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetBrightness(brightness.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetContrast(contrast: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetContrast(contrast.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetSharpness(sharpness: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetSharpness(sharpness.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetImageEffectMode(effectMode: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetImageEffectMode(effectMode.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetEvLevel(exposureLevel: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetEvLevel(exposureLevel.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetReverseMode(reverseFlags: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetReverseMode(reverseFlags.rawAddress.toString()) as Int)

public actual fun sceUsbCamGetZoom(zoom: MutPtr): Int =
    (pspNapiAddon.libcPspSceUsbCamGetZoom(zoom.rawAddress.toString()) as Int)

public actual fun sceUsbCamAutoImageReverseSW(on: Int): Int =
    (pspNapiAddon.libcPspSceUsbCamAutoImageReverseSW(on) as Int)

public actual fun sceUsbCamGetAutoImageReverseState(): Int =
    (pspNapiAddon.libcPspSceUsbCamGetAutoImageReverseState() as Int)

public actual fun sceUsbCamGetLensDirection(): Int =
    (pspNapiAddon.libcPspSceUsbCamGetLensDirection() as Int)

public actual fun sceUsbstorBootRegisterNotify(eventFlag: SceUid): Int =
    (pspNapiAddon.libcPspSceUsbstorBootRegisterNotify(eventFlag.value) as Int)

public actual fun sceUsbstorBootUnregisterNotify(eventFlag: UInt): Int =
    (pspNapiAddon.libcPspSceUsbstorBootUnregisterNotify(eventFlag.toInt()) as Int)

public actual fun sceUsbstorBootSetCapacity(size: UInt): Int =
    (pspNapiAddon.libcPspSceUsbstorBootSetCapacity(size.toInt()) as Int)

public actual fun scePowerRegisterCallback(slot: Int, cbid: SceUid): Int =
    (pspNapiAddon.libcPspScePowerRegisterCallback(slot, cbid.value) as Int)

public actual fun scePowerUnregisterCallback(slot: Int): Int =
    (pspNapiAddon.libcPspScePowerUnregisterCallback(slot) as Int)

public actual fun scePowerIsPowerOnline(): Int =
    (pspNapiAddon.libcPspScePowerIsPowerOnline() as Int)

public actual fun scePowerIsBatteryExist(): Int =
    (pspNapiAddon.libcPspScePowerIsBatteryExist() as Int)

public actual fun scePowerIsBatteryCharging(): Int =
    (pspNapiAddon.libcPspScePowerIsBatteryCharging() as Int)

public actual fun scePowerGetBatteryChargingStatus(): Int =
    (pspNapiAddon.libcPspScePowerGetBatteryChargingStatus() as Int)

public actual fun scePowerIsLowBattery(): Int =
    (pspNapiAddon.libcPspScePowerIsLowBattery() as Int)

public actual fun scePowerGetBatteryLifePercent(): Int =
    (pspNapiAddon.libcPspScePowerGetBatteryLifePercent() as Int)

public actual fun scePowerGetBatteryLifeTime(): Int =
    (pspNapiAddon.libcPspScePowerGetBatteryLifeTime() as Int)

public actual fun scePowerGetBatteryTemp(): Int =
    (pspNapiAddon.libcPspScePowerGetBatteryTemp() as Int)

public actual fun scePowerGetBatteryElec(): Int =
    (pspNapiAddon.libcPspScePowerGetBatteryElec() as Int)

public actual fun scePowerGetBatteryVolt(): Int =
    (pspNapiAddon.libcPspScePowerGetBatteryVolt() as Int)

public actual fun scePowerSetCpuClockFrequency(cpufreq: Int): Int =
    (pspNapiAddon.libcPspScePowerSetCpuClockFrequency(cpufreq) as Int)

public actual fun scePowerSetBusClockFrequency(busfreq: Int): Int =
    (pspNapiAddon.libcPspScePowerSetBusClockFrequency(busfreq) as Int)

public actual fun scePowerGetCpuClockFrequency(): Int =
    (pspNapiAddon.libcPspScePowerGetCpuClockFrequency() as Int)

public actual fun scePowerGetCpuClockFrequencyInt(): Int =
    (pspNapiAddon.libcPspScePowerGetCpuClockFrequencyInt() as Int)

public actual fun scePowerGetCpuClockFrequencyFloat(): Float =
    (pspNapiAddon.libcPspScePowerGetCpuClockFrequencyFloat() as Double).toFloat()

public actual fun scePowerGetBusClockFrequency(): Int =
    (pspNapiAddon.libcPspScePowerGetBusClockFrequency() as Int)

public actual fun scePowerGetBusClockFrequencyInt(): Int =
    (pspNapiAddon.libcPspScePowerGetBusClockFrequencyInt() as Int)

public actual fun scePowerGetBusClockFrequencyFloat(): Float =
    (pspNapiAddon.libcPspScePowerGetBusClockFrequencyFloat() as Double).toFloat()

public actual fun scePowerSetClockFrequency(pllfreq: Int, cpufreq: Int, busfreq: Int): Int =
    (pspNapiAddon.libcPspScePowerSetClockFrequency(pllfreq, cpufreq, busfreq) as Int)

public actual fun scePowerLock(unknown: Int): Int =
    (pspNapiAddon.libcPspScePowerLock(unknown) as Int)

public actual fun scePowerUnlock(unknown: Int): Int =
    (pspNapiAddon.libcPspScePowerUnlock(unknown) as Int)

public actual fun scePowerTick(t: PowerTick): Int =
    (pspNapiAddon.libcPspScePowerTick(t.toInt()) as Int)

public actual fun scePowerGetIdleTimer(): Int =
    (pspNapiAddon.libcPspScePowerGetIdleTimer() as Int)

public actual fun scePowerIdleTimerEnable(unknown: Int): Int =
    (pspNapiAddon.libcPspScePowerIdleTimerEnable(unknown) as Int)

public actual fun scePowerIdleTimerDisable(unknown: Int): Int =
    (pspNapiAddon.libcPspScePowerIdleTimerDisable(unknown) as Int)

public actual fun scePowerRequestStandby(): Int =
    (pspNapiAddon.libcPspScePowerRequestStandby() as Int)

public actual fun scePowerRequestSuspend(): Int =
    (pspNapiAddon.libcPspScePowerRequestSuspend() as Int)

public actual fun sceWlanDevIsPowerOn(): Int =
    (pspNapiAddon.libcPspSceWlanDevIsPowerOn() as Int)

public actual fun sceWlanGetSwitchState(): Int =
    (pspNapiAddon.libcPspSceWlanGetSwitchState() as Int)

public actual fun sceWlanGetEtherAddr(etherAddr: MutPtr): Int =
    (pspNapiAddon.libcPspSceWlanGetEtherAddr(etherAddr.rawAddress.toString()) as Int)

public actual fun sceWlanDevAttach(): Int =
    (pspNapiAddon.libcPspSceWlanDevAttach() as Int)

public actual fun sceWlanDevDetach(): Int =
    (pspNapiAddon.libcPspSceWlanDevDetach() as Int)

public actual fun sceRtcGetTickResolution(): UInt =
    (pspNapiAddon.libcPspSceRtcGetTickResolution() as Int).toUInt()

public actual fun sceRtcGetCurrentTick(tick: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcGetCurrentTick(tick.rawAddress.toString()) as Int)

public actual fun sceRtcGetCurrentClock(tm: MutPtr, tz: Int): Int =
    (pspNapiAddon.libcPspSceRtcGetCurrentClock(tm.rawAddress.toString(), tz) as Int)

public actual fun sceRtcGetCurrentClockLocalTime(tm: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcGetCurrentClockLocalTime(tm.rawAddress.toString()) as Int)

public actual fun sceRtcConvertUtcToLocalTime(tickUtc: ConstPtr, tickLocal: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcConvertUtcToLocalTime(tickUtc.rawAddress.toString(), tickLocal.rawAddress.toString()) as Int)

public actual fun sceRtcConvertLocalTimeToUTC(tickLocal: ConstPtr, tickUtc: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcConvertLocalTimeToUTC(tickLocal.rawAddress.toString(), tickUtc.rawAddress.toString()) as Int)

public actual fun sceRtcIsLeapYear(year: Int): Int =
    (pspNapiAddon.libcPspSceRtcIsLeapYear(year) as Int)

public actual fun sceRtcGetDaysInMonth(year: Int, month: Int): Int =
    (pspNapiAddon.libcPspSceRtcGetDaysInMonth(year, month) as Int)

public actual fun sceRtcGetDayOfWeek(year: Int, month: Int, day: Int): Int =
    (pspNapiAddon.libcPspSceRtcGetDayOfWeek(year, month, day) as Int)

public actual fun sceRtcCheckValid(date: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcCheckValid(date.rawAddress.toString()) as Int)

public actual fun sceRtcSetTick(date: MutPtr, tick: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcSetTick(date.rawAddress.toString(), tick.rawAddress.toString()) as Int)

public actual fun sceRtcGetTick(date: ConstPtr, tick: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcGetTick(date.rawAddress.toString(), tick.rawAddress.toString()) as Int)

public actual fun sceRtcCompareTick(tick1: ConstPtr, tick2: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcCompareTick(tick1.rawAddress.toString(), tick2.rawAddress.toString()) as Int)

public actual fun sceRtcTickAddTicks(destTick: MutPtr, srcTick: ConstPtr, numTicks: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddTicks(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numTicks.toLong().toString()) as Int)

public actual fun sceRtcTickAddMicroseconds(destTick: MutPtr, srcTick: ConstPtr, numMs: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddMicroseconds(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numMs.toLong().toString()) as Int)

public actual fun sceRtcTickAddSeconds(destTick: MutPtr, srcTick: ConstPtr, numSeconds: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddSeconds(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numSeconds.toLong().toString()) as Int)

public actual fun sceRtcTickAddMinutes(destTick: MutPtr, srcTick: ConstPtr, numMinutes: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddMinutes(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numMinutes.toLong().toString()) as Int)

public actual fun sceRtcTickAddHours(destTick: MutPtr, srcTick: ConstPtr, numHours: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddHours(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numHours.toLong().toString()) as Int)

public actual fun sceRtcTickAddDays(destTick: MutPtr, srcTick: ConstPtr, numDays: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddDays(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numDays.toLong().toString()) as Int)

public actual fun sceRtcTickAddWeeks(destTick: MutPtr, srcTick: ConstPtr, numWeeks: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddWeeks(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numWeeks.toLong().toString()) as Int)

public actual fun sceRtcTickAddMonths(destTick: MutPtr, srcTick: ConstPtr, numMonths: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddMonths(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numMonths.toLong().toString()) as Int)

public actual fun sceRtcTickAddYears(destTick: MutPtr, srcTick: ConstPtr, numYears: ULong): Int =
    (pspNapiAddon.libcPspSceRtcTickAddYears(destTick.rawAddress.toString(), srcTick.rawAddress.toString(), numYears.toLong().toString()) as Int)

public actual fun sceRtcSetTimeT(date: MutPtr, time: UInt): Int =
    (pspNapiAddon.libcPspSceRtcSetTimeT(date.rawAddress.toString(), time.toInt()) as Int)

public actual fun sceRtcGetTimeT(date: ConstPtr, time: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcGetTimeT(date.rawAddress.toString(), time.rawAddress.toString()) as Int)

public actual fun sceRtcSetTime64T(date: MutPtr, time: ULong): Int =
    (pspNapiAddon.libcPspSceRtcSetTime64T(date.rawAddress.toString(), time.toLong().toString()) as Int)

public actual fun sceRtcGetTime64T(date: ConstPtr, time: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcGetTime64T(date.rawAddress.toString(), time.rawAddress.toString()) as Int)

public actual fun sceRtcSetDosTime(date: MutPtr, dosTime: UInt): Int =
    (pspNapiAddon.libcPspSceRtcSetDosTime(date.rawAddress.toString(), dosTime.toInt()) as Int)

public actual fun sceRtcGetDosTime(date: MutPtr, dosTime: UInt): Int =
    (pspNapiAddon.libcPspSceRtcGetDosTime(date.rawAddress.toString(), dosTime.toInt()) as Int)

public actual fun sceRtcSetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcSetWin32FileTime(date.rawAddress.toString(), time.rawAddress.toString()) as Int)

public actual fun sceRtcGetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    (pspNapiAddon.libcPspSceRtcGetWin32FileTime(date.rawAddress.toString(), time.rawAddress.toString()) as Int)

public actual fun sceRtcParseDateTime(destTick: MutPtr, dateString: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcParseDateTime(destTick.rawAddress.toString(), dateString.rawAddress.toString()) as Int)

public actual fun sceRtcFormatRFC3339(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    (pspNapiAddon.libcPspSceRtcFormatRFC3339(pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString(), timeZoneMinutes) as Int)

public actual fun sceRtcFormatRFC3339LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcFormatRFC3339LocalTime(pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString()) as Int)

public actual fun sceRtcParseRFC3339(pUtc: MutPtr, pszDateTime: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcParseRFC3339(pUtc.rawAddress.toString(), pszDateTime.rawAddress.toString()) as Int)

public actual fun sceRtcFormatRFC2822(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    (pspNapiAddon.libcPspSceRtcFormatRFC2822(pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString(), timeZoneMinutes) as Int)

public actual fun sceRtcFormatRFC2822LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRtcFormatRFC2822LocalTime(pszDateTime.rawAddress.toString(), pUtc.rawAddress.toString()) as Int)

public actual fun sceIoOpen(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid((pspNapiAddon.libcPspSceIoOpen(file.rawAddress.toString(), flags, permissions) as Int))

public actual fun sceIoOpenAsync(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid((pspNapiAddon.libcPspSceIoOpenAsync(file.rawAddress.toString(), flags, permissions) as Int))

public actual fun sceIoClose(fd: SceUid): Int =
    (pspNapiAddon.libcPspSceIoClose(fd.value) as Int)

public actual fun sceIoCloseAsync(fd: SceUid): Int =
    (pspNapiAddon.libcPspSceIoCloseAsync(fd.value) as Int)

public actual fun sceIoRead(fd: SceUid, data: MutPtr, size: UInt): Int =
    (pspNapiAddon.libcPspSceIoRead(fd.value, data.rawAddress.toString(), size.toInt()) as Int)

public actual fun sceIoReadAsync(fd: SceUid, data: MutPtr, size: UInt): Int =
    (pspNapiAddon.libcPspSceIoReadAsync(fd.value, data.rawAddress.toString(), size.toInt()) as Int)

public actual fun sceIoWrite(fd: SceUid, data: ConstPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceIoWrite(fd.value, data.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceIoWriteAsync(fd: SceUid, data: ConstPtr, size: UInt): Int =
    (pspNapiAddon.libcPspSceIoWriteAsync(fd.value, data.rawAddress.toString(), size.toInt()) as Int)

public actual fun sceIoLseek(fd: SceUid, offset: Long, whence: IoWhence): Long =
    (pspNapiAddon.libcPspSceIoLseek(fd.value, offset.toString(), whence.toInt()) as String).toLong()

public actual fun sceIoLseekAsync(fd: SceUid, offset: Long, whence: IoWhence): Int =
    (pspNapiAddon.libcPspSceIoLseekAsync(fd.value, offset.toString(), whence.toInt()) as Int)

public actual fun sceIoLseek32(fd: SceUid, offset: Int, whence: IoWhence): Int =
    (pspNapiAddon.libcPspSceIoLseek32(fd.value, offset, whence.toInt()) as Int)

public actual fun sceIoLseek32Async(fd: SceUid, offset: Int, whence: IoWhence): Int =
    (pspNapiAddon.libcPspSceIoLseek32Async(fd.value, offset, whence.toInt()) as Int)

public actual fun sceIoRemove(file: ConstPtr): Int =
    (pspNapiAddon.libcPspSceIoRemove(file.rawAddress.toString()) as Int)

public actual fun sceIoMkdir(dir: ConstPtr, mode: IoPermissions): Int =
    (pspNapiAddon.libcPspSceIoMkdir(dir.rawAddress.toString(), mode) as Int)

public actual fun sceIoRmdir(path: ConstPtr): Int =
    (pspNapiAddon.libcPspSceIoRmdir(path.rawAddress.toString()) as Int)

public actual fun sceIoChdir(path: ConstPtr): Int =
    (pspNapiAddon.libcPspSceIoChdir(path.rawAddress.toString()) as Int)

public actual fun sceIoRename(oldname: ConstPtr, newname: ConstPtr): Int =
    (pspNapiAddon.libcPspSceIoRename(oldname.rawAddress.toString(), newname.rawAddress.toString()) as Int)

public actual fun sceIoDopen(dirname: ConstPtr): SceUid =
    SceUid((pspNapiAddon.libcPspSceIoDopen(dirname.rawAddress.toString()) as Int))

public actual fun sceIoDread(fd: SceUid, dir: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoDread(fd.value, dir.rawAddress.toString()) as Int)

public actual fun sceIoDclose(fd: SceUid): Int =
    (pspNapiAddon.libcPspSceIoDclose(fd.value) as Int)

public actual fun sceIoDevctl(dev: ConstPtr, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    (pspNapiAddon.libcPspSceIoDevctl(dev.rawAddress.toString(), cmd.toInt(), indata.rawAddress.toString(), inlen, outdata.rawAddress.toString(), outlen) as Int)

public actual fun sceIoAssign(dev1: ConstPtr, dev2: ConstPtr, dev3: ConstPtr, mode: IoAssignPerms, unk1: MutPtr, unk2: Int): Int =
    (pspNapiAddon.libcPspSceIoAssign(dev1.rawAddress.toString(), dev2.rawAddress.toString(), dev3.rawAddress.toString(), mode.toInt(), unk1.rawAddress.toString(), unk2) as Int)

public actual fun sceIoUnassign(dev: ConstPtr): Int =
    (pspNapiAddon.libcPspSceIoUnassign(dev.rawAddress.toString()) as Int)

public actual fun sceIoGetstat(file: ConstPtr, stat: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoGetstat(file.rawAddress.toString(), stat.rawAddress.toString()) as Int)

public actual fun sceIoChstat(file: ConstPtr, stat: MutPtr, bits: Int): Int =
    (pspNapiAddon.libcPspSceIoChstat(file.rawAddress.toString(), stat.rawAddress.toString(), bits) as Int)

public actual fun sceIoIoctl(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    (pspNapiAddon.libcPspSceIoIoctl(fd.value, cmd.toInt(), indata.rawAddress.toString(), inlen, outdata.rawAddress.toString(), outlen) as Int)

public actual fun sceIoIoctlAsync(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    (pspNapiAddon.libcPspSceIoIoctlAsync(fd.value, cmd.toInt(), indata.rawAddress.toString(), inlen, outdata.rawAddress.toString(), outlen) as Int)

public actual fun sceIoSync(device: ConstPtr, unk: UInt): Int =
    (pspNapiAddon.libcPspSceIoSync(device.rawAddress.toString(), unk.toInt()) as Int)

public actual fun sceIoWaitAsync(fd: SceUid, res: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoWaitAsync(fd.value, res.rawAddress.toString()) as Int)

public actual fun sceIoWaitAsyncCB(fd: SceUid, res: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoWaitAsyncCB(fd.value, res.rawAddress.toString()) as Int)

public actual fun sceIoPollAsync(fd: SceUid, res: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoPollAsync(fd.value, res.rawAddress.toString()) as Int)

public actual fun sceIoGetAsyncStat(fd: SceUid, poll: Int, res: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoGetAsyncStat(fd.value, poll, res.rawAddress.toString()) as Int)

public actual fun sceIoCancel(fd: SceUid): Int =
    (pspNapiAddon.libcPspSceIoCancel(fd.value) as Int)

public actual fun sceIoGetDevType(fd: SceUid): Int =
    (pspNapiAddon.libcPspSceIoGetDevType(fd.value) as Int)

public actual fun sceIoChangeAsyncPriority(fd: SceUid, pri: Int): Int =
    (pspNapiAddon.libcPspSceIoChangeAsyncPriority(fd.value, pri) as Int)

public actual fun sceIoSetAsyncCallback(fd: SceUid, cb: SceUid, argp: MutPtr): Int =
    (pspNapiAddon.libcPspSceIoSetAsyncCallback(fd.value, cb.value, argp.rawAddress.toString()) as Int)

public actual fun sceJpegInitMJpeg(): Int =
    (pspNapiAddon.libcPspSceJpegInitMJpeg() as Int)

public actual fun sceJpegFinishMJpeg(): Int =
    (pspNapiAddon.libcPspSceJpegFinishMJpeg() as Int)

public actual fun sceJpegCreateMJpeg(width: Int, height: Int): Int =
    (pspNapiAddon.libcPspSceJpegCreateMJpeg(width, height) as Int)

public actual fun sceJpegDeleteMJpeg(): Int =
    (pspNapiAddon.libcPspSceJpegDeleteMJpeg() as Int)

public actual fun sceJpegDecodeMJpeg(jpegBuf: MutPtr, size: Usize, rgba: MutPtr, unk: UInt): Int =
    (pspNapiAddon.libcPspSceJpegDecodeMJpeg(jpegBuf.rawAddress.toString(), size.toLong().toString(), rgba.rawAddress.toString(), unk.toInt()) as Int)

public actual fun sceUmdCheckMedium(): Int =
    (pspNapiAddon.libcPspSceUmdCheckMedium() as Int)

public actual fun sceUmdGetDiscInfo(info: MutPtr): Int =
    (pspNapiAddon.libcPspSceUmdGetDiscInfo(info.rawAddress.toString()) as Int)

public actual fun sceUmdActivate(unit: Int, drive: ConstPtr): Int =
    (pspNapiAddon.libcPspSceUmdActivate(unit, drive.rawAddress.toString()) as Int)

public actual fun sceUmdDeactivate(unit: Int, drive: ConstPtr): Int =
    (pspNapiAddon.libcPspSceUmdDeactivate(unit, drive.rawAddress.toString()) as Int)

public actual fun sceUmdWaitDriveStat(state: Int): Int =
    (pspNapiAddon.libcPspSceUmdWaitDriveStat(state) as Int)

public actual fun sceUmdWaitDriveStatWithTimer(state: Int, timeout: UInt): Int =
    (pspNapiAddon.libcPspSceUmdWaitDriveStatWithTimer(state, timeout.toInt()) as Int)

public actual fun sceUmdWaitDriveStatCB(state: Int, timeout: UInt): Int =
    (pspNapiAddon.libcPspSceUmdWaitDriveStatCB(state, timeout.toInt()) as Int)

public actual fun sceUmdCancelWaitDriveStat(): Int =
    (pspNapiAddon.libcPspSceUmdCancelWaitDriveStat() as Int)

public actual fun sceUmdGetDriveStat(): Int =
    (pspNapiAddon.libcPspSceUmdGetDriveStat() as Int)

public actual fun sceUmdGetErrorStat(): Int =
    (pspNapiAddon.libcPspSceUmdGetErrorStat() as Int)

public actual fun sceUmdRegisterUMDCallBack(cbid: Int): Int =
    (pspNapiAddon.libcPspSceUmdRegisterUMDCallBack(cbid) as Int)

public actual fun sceUmdUnRegisterUMDCallBack(cbid: Int): Int =
    (pspNapiAddon.libcPspSceUmdUnRegisterUMDCallBack(cbid) as Int)

public actual fun sceUmdReplacePermit(): Int =
    (pspNapiAddon.libcPspSceUmdReplacePermit() as Int)

public actual fun sceUmdReplaceProhibit(): Int =
    (pspNapiAddon.libcPspSceUmdReplaceProhibit() as Int)

public actual fun sceMpegInit(): Int =
    (pspNapiAddon.libcPspSceMpegInit() as Int)

public actual fun sceMpegFinish() {
    pspNapiAddon.libcPspSceMpegFinish()
}

public actual fun sceMpegRingbufferQueryMemSize(packets: Int): Int =
    (pspNapiAddon.libcPspSceMpegRingbufferQueryMemSize(packets) as Int)

public actual fun sceMpegRingbufferConstruct(ringbuffer: MutPtr, packets: Int, data: MutPtr, size: Int, callback: CFnPtr?, cbParam: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegRingbufferConstruct(ringbuffer.rawAddress.toString(), packets, data.rawAddress.toString(), size, (callback?.rawAddress ?: 0L).toString(), cbParam.rawAddress.toString()) as Int)

public actual fun sceMpegRingbufferDestruct(ringbuffer: MutPtr) {
    pspNapiAddon.libcPspSceMpegRingbufferDestruct(ringbuffer.rawAddress.toString())
}

public actual fun sceMpegRingbufferAvailableSize(ringbuffer: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegRingbufferAvailableSize(ringbuffer.rawAddress.toString()) as Int)

public actual fun sceMpegRingbufferPut(ringbuffer: MutPtr, numPackets: Int, available: Int): Int =
    (pspNapiAddon.libcPspSceMpegRingbufferPut(ringbuffer.rawAddress.toString(), numPackets, available) as Int)

public actual fun sceMpegQueryMemSize(unk: Int): Int =
    (pspNapiAddon.libcPspSceMpegQueryMemSize(unk) as Int)

public actual fun sceMpegCreate(handle: SceMpeg, data: MutPtr, size: Int, ringbuffer: MutPtr, frameWidth: Int, unk1: Int, unk2: Int): Int =
    (pspNapiAddon.libcPspSceMpegCreate(handle.value.rawAddress.toString(), data.rawAddress.toString(), size, ringbuffer.rawAddress.toString(), frameWidth, unk1, unk2) as Int)

public actual fun sceMpegDelete(handle: SceMpeg) {
    pspNapiAddon.libcPspSceMpegDelete(handle.value.rawAddress.toString())
}

public actual fun sceMpegQueryStreamOffset(handle: SceMpeg, buffer: MutPtr, offset: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegQueryStreamOffset(handle.value.rawAddress.toString(), buffer.rawAddress.toString(), offset.rawAddress.toString()) as Int)

public actual fun sceMpegQueryStreamSize(buffer: MutPtr, size: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegQueryStreamSize(buffer.rawAddress.toString(), size.rawAddress.toString()) as Int)

public actual fun sceMpegRegistStream(handle: SceMpeg, streamId: Int, unk: Int): SceMpegStream =
    SceMpegStream(MutPtr((pspNapiAddon.libcPspSceMpegRegistStream(handle.value.rawAddress.toString(), streamId, unk) as String).toLong()))

public actual fun sceMpegUnRegistStream(handle: SceMpeg, stream: SceMpegStream) {
    pspNapiAddon.libcPspSceMpegUnRegistStream(handle.value.rawAddress.toString(), stream.value.rawAddress.toString())
}

public actual fun sceMpegFlushAllStream(handle: SceMpeg): Int =
    (pspNapiAddon.libcPspSceMpegFlushAllStream(handle.value.rawAddress.toString()) as Int)

public actual fun sceMpegMallocAvcEsBuf(handle: SceMpeg): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceMpegMallocAvcEsBuf(handle.value.rawAddress.toString()) as String).toLong())

public actual fun sceMpegFreeAvcEsBuf(handle: SceMpeg, buf: MutPtr) {
    pspNapiAddon.libcPspSceMpegFreeAvcEsBuf(handle.value.rawAddress.toString(), buf.rawAddress.toString())
}

public actual fun sceMpegQueryAtracEsSize(handle: SceMpeg, esSize: MutPtr, outSize: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegQueryAtracEsSize(handle.value.rawAddress.toString(), esSize.rawAddress.toString(), outSize.rawAddress.toString()) as Int)

public actual fun sceMpegInitAu(handle: SceMpeg, esBuffer: MutPtr, au: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegInitAu(handle.value.rawAddress.toString(), esBuffer.rawAddress.toString(), au.rawAddress.toString()) as Int)

public actual fun sceMpegGetAvcAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegGetAvcAu(handle.value.rawAddress.toString(), stream.value.rawAddress.toString(), au.rawAddress.toString(), unk.rawAddress.toString()) as Int)

public actual fun sceMpegAvcDecodeMode(handle: SceMpeg, mode: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegAvcDecodeMode(handle.value.rawAddress.toString(), mode.rawAddress.toString()) as Int)

public actual fun sceMpegAvcDecode(handle: SceMpeg, au: MutPtr, iframeWidth: Int, buffer: MutPtr, init: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegAvcDecode(handle.value.rawAddress.toString(), au.rawAddress.toString(), iframeWidth, buffer.rawAddress.toString(), init.rawAddress.toString()) as Int)

public actual fun sceMpegAvcDecodeStop(handle: SceMpeg, frameWidth: Int, buffer: MutPtr, status: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegAvcDecodeStop(handle.value.rawAddress.toString(), frameWidth, buffer.rawAddress.toString(), status.rawAddress.toString()) as Int)

public actual fun sceMpegGetAtracAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegGetAtracAu(handle.value.rawAddress.toString(), stream.value.rawAddress.toString(), au.rawAddress.toString(), unk.rawAddress.toString()) as Int)

public actual fun sceMpegAtracDecode(handle: SceMpeg, au: MutPtr, buffer: MutPtr, init: Int): Int =
    (pspNapiAddon.libcPspSceMpegAtracDecode(handle.value.rawAddress.toString(), au.rawAddress.toString(), buffer.rawAddress.toString(), init) as Int)

public actual fun sceMpegBaseYCrCbCopyVme(yuvBuffer: MutPtr, buffer: MutPtr, type: Int): Int =
    (pspNapiAddon.libcPspSceMpegBaseYCrCbCopyVme(yuvBuffer.rawAddress.toString(), buffer.rawAddress.toString(), type) as Int)

public actual fun sceMpegBaseCscInit(width: Int): Int =
    (pspNapiAddon.libcPspSceMpegBaseCscInit(width) as Int)

public actual fun sceMpegBaseCscVme(rgbBuffer: MutPtr, rgbBuffer2: MutPtr, width: Int, yCrCbBuffer: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegBaseCscVme(rgbBuffer.rawAddress.toString(), rgbBuffer2.rawAddress.toString(), width, yCrCbBuffer.rawAddress.toString()) as Int)

public actual fun sceMpegbaseBea18f91(lli: MutPtr): Int =
    (pspNapiAddon.libcPspSceMpegbaseBea18f91(lli.rawAddress.toString()) as Int)

public actual fun sceHprmPeekCurrentKey(key: MutPtr): Int =
    (pspNapiAddon.libcPspSceHprmPeekCurrentKey(key.rawAddress.toString()) as Int)

public actual fun sceHprmPeekLatch(latch: MutPtr): Int =
    (pspNapiAddon.libcPspSceHprmPeekLatch(latch.rawAddress.toString()) as Int)

public actual fun sceHprmReadLatch(latch: MutPtr): Int =
    (pspNapiAddon.libcPspSceHprmReadLatch(latch.rawAddress.toString()) as Int)

public actual fun sceHprmIsHeadphoneExist(): Int =
    (pspNapiAddon.libcPspSceHprmIsHeadphoneExist() as Int)

public actual fun sceHprmIsRemoteExist(): Int =
    (pspNapiAddon.libcPspSceHprmIsRemoteExist() as Int)

public actual fun sceHprmIsMicrophoneExist(): Int =
    (pspNapiAddon.libcPspSceHprmIsMicrophoneExist() as Int)

public actual fun sceGuDepthBuffer(zbp: MutPtr, zbw: Int) {
    pspNapiAddon.libcPspSceGuDepthBuffer(zbp.rawAddress.toString(), zbw)
}

public actual fun sceGuDispBuffer(width: Int, height: Int, dispbp: MutPtr, dispbw: Int) {
    pspNapiAddon.libcPspSceGuDispBuffer(width, height, dispbp.rawAddress.toString(), dispbw)
}

public actual fun sceGuDrawBuffer(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    pspNapiAddon.libcPspSceGuDrawBuffer(psm.toInt(), fbp.rawAddress.toString(), fbw)
}

public actual fun sceGuDrawBufferList(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    pspNapiAddon.libcPspSceGuDrawBufferList(psm.toInt(), fbp.rawAddress.toString(), fbw)
}

public actual fun sceGuDisplay(state: Boolean): Boolean =
    (pspNapiAddon.libcPspSceGuDisplay(state) as Boolean)

public actual fun sceGuDepthFunc(function: DepthFunc) {
    pspNapiAddon.libcPspSceGuDepthFunc(function.toInt())
}

public actual fun sceGuDepthMask(mask: Int) {
    pspNapiAddon.libcPspSceGuDepthMask(mask)
}

public actual fun sceGuDepthOffset(offset: Int) {
    pspNapiAddon.libcPspSceGuDepthOffset(offset)
}

public actual fun sceGuDepthRange(near: Int, far: Int) {
    pspNapiAddon.libcPspSceGuDepthRange(near, far)
}

public actual fun sceGuFog(near: Float, far: Float, color: UInt) {
    pspNapiAddon.libcPspSceGuFog(near.toDouble(), far.toDouble(), color.toInt())
}

public actual fun sceGuInit() {
    pspNapiAddon.libcPspSceGuInit()
}

public actual fun sceGuTerm() {
    pspNapiAddon.libcPspSceGuTerm()
}

public actual fun sceGuBreak(mode: Int) {
    pspNapiAddon.libcPspSceGuBreak(mode)
}

public actual fun sceGuContinue() {
    pspNapiAddon.libcPspSceGuContinue()
}

public actual fun sceGuSetCallback(signal: GuCallbackId, callback: CFnPtr?): CFnPtr? =
    ((pspNapiAddon.libcPspSceGuSetCallback(signal.toInt(), (callback?.rawAddress ?: 0L).toString()) as String).toLong()).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

public actual fun sceGuSignal(behavior: SignalBehavior, signal: Int) {
    pspNapiAddon.libcPspSceGuSignal(behavior.toInt(), signal)
}

public actual fun sceGuSendCommandf(cmd: GeCommand, argument: Float) {
    pspNapiAddon.libcPspSceGuSendCommandf(cmd.toInt(), argument.toDouble())
}

public actual fun sceGuSendCommandi(cmd: GeCommand, argument: Int) {
    pspNapiAddon.libcPspSceGuSendCommandi(cmd.toInt(), argument)
}

public actual fun sceGuGetMemory(size: Int): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceGuGetMemory(size) as String).toLong())

public actual fun sceGuStart(contextType: GuContextType, list: MutPtr) {
    pspNapiAddon.libcPspSceGuStart(contextType.toInt(), list.rawAddress.toString())
}

public actual fun sceGuFinish(): Int =
    (pspNapiAddon.libcPspSceGuFinish() as Int)

public actual fun sceGuFinishId(id: UInt): Int =
    (pspNapiAddon.libcPspSceGuFinishId(id.toInt()) as Int)

public actual fun sceGuCallList(list: ConstPtr) {
    pspNapiAddon.libcPspSceGuCallList(list.rawAddress.toString())
}

public actual fun sceGuCallMode(mode: Int) {
    pspNapiAddon.libcPspSceGuCallMode(mode)
}

public actual fun sceGuCheckList(): Int =
    (pspNapiAddon.libcPspSceGuCheckList() as Int)

public actual fun sceGuSendList(mode: GuQueueMode, list: ConstPtr, context: MutPtr) {
    pspNapiAddon.libcPspSceGuSendList(mode.toInt(), list.rawAddress.toString(), context.rawAddress.toString())
}

public actual fun sceGuSwapBuffers(): MutPtr =
    MutPtr((pspNapiAddon.libcPspSceGuSwapBuffers() as String).toLong())

public actual fun sceGuSync(mode: GuSyncMode, behavior: GuSyncBehavior): GeListState =
    GeListState.fromValue((pspNapiAddon.libcPspSceGuSync(mode.toInt(), behavior.toInt()) as Int))

public actual fun sceGuDrawArray(prim: GuPrimitive, vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGuDrawArray(prim.toInt(), vtype, count, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuBeginObject(vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGuBeginObject(vtype, count, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuEndObject() {
    pspNapiAddon.libcPspSceGuEndObject()
}

public actual fun sceGuSetStatus(state: GuState, status: Int) {
    pspNapiAddon.libcPspSceGuSetStatus(state.toInt(), status)
}

public actual fun sceGuGetStatus(state: GuState): Boolean =
    (pspNapiAddon.libcPspSceGuGetStatus(state.toInt()) as Boolean)

public actual fun sceGuSetAllStatus(status: Int) {
    pspNapiAddon.libcPspSceGuSetAllStatus(status)
}

public actual fun sceGuGetAllStatus(): Int =
    (pspNapiAddon.libcPspSceGuGetAllStatus() as Int)

public actual fun sceGuEnable(state: GuState) {
    pspNapiAddon.libcPspSceGuEnable(state.toInt())
}

public actual fun sceGuDisable(state: GuState) {
    pspNapiAddon.libcPspSceGuDisable(state.toInt())
}

public actual fun sceGuLight(light: Int, type: LightType, components: Int, position: ScePspFVector3) {
    val positionLayout = ScePspFVector3.TYPE_LAYOUT
    val positionSize = maxOf(1L, positionLayout.sizeBytes)
    val positionAlign = maxOf(1L, positionLayout.alignBytes)
    var positionAddr = 0L
    try {
        positionAddr = kmAlloc(positionSize, positionAlign)
        positionLayout.writeNative(positionAddr, position)
        pspNapiAddon.libcPspSceGuLight(light, type.toInt(), components, positionAddr.toString())
    } finally {
        if (positionAddr != 0L) kmDealloc(positionAddr, positionSize, positionAlign)
    }
}

public actual fun sceGuLightAtt(light: Int, atten0: Float, atten1: Float, atten2: Float) {
    pspNapiAddon.libcPspSceGuLightAtt(light, atten0.toDouble(), atten1.toDouble(), atten2.toDouble())
}

public actual fun sceGuLightColor(light: Int, component: Int, color: UInt) {
    pspNapiAddon.libcPspSceGuLightColor(light, component, color.toInt())
}

public actual fun sceGuLightMode(mode: LightMode) {
    pspNapiAddon.libcPspSceGuLightMode(mode.toInt())
}

public actual fun sceGuLightSpot(light: Int, direction: ScePspFVector3, exponent: Float, cutoff: Float) {
    val directionLayout = ScePspFVector3.TYPE_LAYOUT
    val directionSize = maxOf(1L, directionLayout.sizeBytes)
    val directionAlign = maxOf(1L, directionLayout.alignBytes)
    var directionAddr = 0L
    try {
        directionAddr = kmAlloc(directionSize, directionAlign)
        directionLayout.writeNative(directionAddr, direction)
        pspNapiAddon.libcPspSceGuLightSpot(light, directionAddr.toString(), exponent.toDouble(), cutoff.toDouble())
    } finally {
        if (directionAddr != 0L) kmDealloc(directionAddr, directionSize, directionAlign)
    }
}

public actual fun sceGuClear(flags: Int) {
    pspNapiAddon.libcPspSceGuClear(flags)
}

public actual fun sceGuClearColor(color: UInt) {
    pspNapiAddon.libcPspSceGuClearColor(color.toInt())
}

public actual fun sceGuClearDepth(depth: UInt) {
    pspNapiAddon.libcPspSceGuClearDepth(depth.toInt())
}

public actual fun sceGuClearStencil(stencil: UInt) {
    pspNapiAddon.libcPspSceGuClearStencil(stencil.toInt())
}

public actual fun sceGuPixelMask(mask: UInt) {
    pspNapiAddon.libcPspSceGuPixelMask(mask.toInt())
}

public actual fun sceGuColor(color: UInt) {
    pspNapiAddon.libcPspSceGuColor(color.toInt())
}

public actual fun sceGuColorFunc(func: ColorFunc, color: UInt, mask: UInt) {
    pspNapiAddon.libcPspSceGuColorFunc(func.toInt(), color.toInt(), mask.toInt())
}

public actual fun sceGuColorMaterial(components: Int) {
    pspNapiAddon.libcPspSceGuColorMaterial(components)
}

public actual fun sceGuAlphaFunc(func: AlphaFunc, value: Int, mask: Int) {
    pspNapiAddon.libcPspSceGuAlphaFunc(func.toInt(), value, mask)
}

public actual fun sceGuAmbient(color: UInt) {
    pspNapiAddon.libcPspSceGuAmbient(color.toInt())
}

public actual fun sceGuAmbientColor(color: UInt) {
    pspNapiAddon.libcPspSceGuAmbientColor(color.toInt())
}

public actual fun sceGuBlendFunc(op: BlendOp, src: BlendSrc, dest: BlendDst, srcFix: UInt, destFix: UInt) {
    pspNapiAddon.libcPspSceGuBlendFunc(op.toInt(), src.toInt(), dest.toInt(), srcFix.toInt(), destFix.toInt())
}

public actual fun sceGuMaterial(components: Int, color: UInt) {
    pspNapiAddon.libcPspSceGuMaterial(components, color.toInt())
}

public actual fun sceGuModelColor(emissive: UInt, ambient: UInt, diffuse: UInt, specular: UInt) {
    pspNapiAddon.libcPspSceGuModelColor(emissive.toInt(), ambient.toInt(), diffuse.toInt(), specular.toInt())
}

public actual fun sceGuStencilFunc(func: StencilFunc, ref: Int, mask: Int) {
    pspNapiAddon.libcPspSceGuStencilFunc(func.toInt(), ref, mask)
}

public actual fun sceGuStencilOp(fail: StencilOperation, zfail: StencilOperation, zpass: StencilOperation) {
    pspNapiAddon.libcPspSceGuStencilOp(fail.toInt(), zfail.toInt(), zpass.toInt())
}

public actual fun sceGuSpecular(power: Float) {
    pspNapiAddon.libcPspSceGuSpecular(power.toDouble())
}

public actual fun sceGuFrontFace(order: FrontFaceDirection) {
    pspNapiAddon.libcPspSceGuFrontFace(order.toInt())
}

public actual fun sceGuLogicalOp(op: LogicalOperation) {
    pspNapiAddon.libcPspSceGuLogicalOp(op.toInt())
}

public actual fun sceGuSetDither(matrix: ScePspIMatrix4) {
    val matrixLayout = ScePspIMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        pspNapiAddon.libcPspSceGuSetDither(matrixAddr.toString())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuShadeModel(mode: ShadingModel) {
    pspNapiAddon.libcPspSceGuShadeModel(mode.toInt())
}

public actual fun sceGuCopyImage(psm: DisplayPixelFormat, sx: Int, sy: Int, width: Int, height: Int, srcw: Int, src: MutPtr, dx: Int, dy: Int, destw: Int, dest: MutPtr) {
    pspNapiAddon.libcPspSceGuCopyImage(psm.toInt(), sx, sy, width, height, srcw, src.rawAddress.toString(), dx, dy, destw, dest.rawAddress.toString())
}

public actual fun sceGuTexEnvColor(color: UInt) {
    pspNapiAddon.libcPspSceGuTexEnvColor(color.toInt())
}

public actual fun sceGuTexFilter(min: TextureFilter, mag: TextureFilter) {
    pspNapiAddon.libcPspSceGuTexFilter(min.toInt(), mag.toInt())
}

public actual fun sceGuTexFlush() {
    pspNapiAddon.libcPspSceGuTexFlush()
}

public actual fun sceGuTexFunc(tfx: TextureEffect, tcc: TextureColorComponent) {
    pspNapiAddon.libcPspSceGuTexFunc(tfx.toInt(), tcc.toInt())
}

public actual fun sceGuTexImage(mipmap: MipmapLevel, width: Int, height: Int, tbw: Int, tbp: ConstPtr) {
    pspNapiAddon.libcPspSceGuTexImage(mipmap.toInt(), width, height, tbw, tbp.rawAddress.toString())
}

public actual fun sceGuTexLevelMode(mode: TextureLevelMode, bias: Float) {
    pspNapiAddon.libcPspSceGuTexLevelMode(mode.toInt(), bias.toDouble())
}

public actual fun sceGuTexMapMode(mode: TextureMapMode, a1: UInt, a2: UInt) {
    pspNapiAddon.libcPspSceGuTexMapMode(mode.toInt(), a1.toInt(), a2.toInt())
}

public actual fun sceGuTexMode(tpsm: TexturePixelFormat, maxmips: Int, a2: Int, swizzle: Int) {
    pspNapiAddon.libcPspSceGuTexMode(tpsm.toInt(), maxmips, a2, swizzle)
}

public actual fun sceGuTexOffset(u: Float, v: Float) {
    pspNapiAddon.libcPspSceGuTexOffset(u.toDouble(), v.toDouble())
}

public actual fun sceGuTexProjMapMode(mode: TextureProjectionMapMode) {
    pspNapiAddon.libcPspSceGuTexProjMapMode(mode.toInt())
}

public actual fun sceGuTexScale(u: Float, v: Float) {
    pspNapiAddon.libcPspSceGuTexScale(u.toDouble(), v.toDouble())
}

public actual fun sceGuTexSlope(slope: Float) {
    pspNapiAddon.libcPspSceGuTexSlope(slope.toDouble())
}

public actual fun sceGuTexSync() {
    pspNapiAddon.libcPspSceGuTexSync()
}

public actual fun sceGuTexWrap(u: GuTexWrapMode, v: GuTexWrapMode) {
    pspNapiAddon.libcPspSceGuTexWrap(u.toInt(), v.toInt())
}

public actual fun sceGuClutLoad(numBlocks: Int, cbp: ConstPtr) {
    pspNapiAddon.libcPspSceGuClutLoad(numBlocks, cbp.rawAddress.toString())
}

public actual fun sceGuClutMode(cpsm: ClutPixelFormat, shift: UInt, mask: UInt, a3: UInt) {
    pspNapiAddon.libcPspSceGuClutMode(cpsm.toInt(), shift.toInt(), mask.toInt(), a3.toInt())
}

public actual fun sceGuOffset(x: UInt, y: UInt) {
    pspNapiAddon.libcPspSceGuOffset(x.toInt(), y.toInt())
}

public actual fun sceGuScissor(x: Int, y: Int, w: Int, h: Int) {
    pspNapiAddon.libcPspSceGuScissor(x, y, w, h)
}

public actual fun sceGuViewport(cx: Int, cy: Int, width: Int, height: Int) {
    pspNapiAddon.libcPspSceGuViewport(cx, cy, width, height)
}

public actual fun sceGuDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGuDrawBezier(vType, uCount, vCount, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuPatchDivide(ulevel: UInt, vlevel: UInt) {
    pspNapiAddon.libcPspSceGuPatchDivide(ulevel.toInt(), vlevel.toInt())
}

public actual fun sceGuPatchFrontFace(a0: UInt) {
    pspNapiAddon.libcPspSceGuPatchFrontFace(a0.toInt())
}

public actual fun sceGuPatchPrim(prim: PatchPrimitive) {
    pspNapiAddon.libcPspSceGuPatchPrim(prim.toInt())
}

public actual fun sceGuDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGuDrawSpline(vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGuSetMatrix(type: MatrixMode, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        pspNapiAddon.libcPspSceGuSetMatrix(type.toInt(), matrixAddr.toString())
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
        pspNapiAddon.libcPspSceGuBoneMatrix(index.toInt(), matrixAddr.toString())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

public actual fun sceGuMorphWeight(index: Int, weight: Float) {
    pspNapiAddon.libcPspSceGuMorphWeight(index, weight.toDouble())
}

public actual fun sceGuDrawArrayN(primitiveType: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGuDrawArrayN(primitiveType.toInt(), vType, count, a3, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawArray(prim: GuPrimitive, vType: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGumDrawArray(prim.toInt(), vType, count, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawArrayN(prim: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGumDrawArrayN(prim.toInt(), vType, count, a3, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGumDrawBezier(vType, uCount, vCount, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    pspNapiAddon.libcPspSceGumDrawSpline(vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toString(), vertices.rawAddress.toString())
}

public actual fun sceGumFastInverse() {
    pspNapiAddon.libcPspSceGumFastInverse()
}

public actual fun sceGumFullInverse() {
    pspNapiAddon.libcPspSceGumFullInverse()
}

public actual fun sceGumLoadIdentity() {
    pspNapiAddon.libcPspSceGumLoadIdentity()
}

public actual fun sceGumLoadMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        pspNapiAddon.libcPspSceGumLoadMatrix(mAddr.toString())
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
        pspNapiAddon.libcPspSceGumLookAt(eyeAddr.toString(), centerAddr.toString(), upAddr.toString())
    } finally {
        if (upAddr != 0L) kmDealloc(upAddr, upSize, upAlign)
        if (centerAddr != 0L) kmDealloc(centerAddr, centerSize, centerAlign)
        if (eyeAddr != 0L) kmDealloc(eyeAddr, eyeSize, eyeAlign)
    }
}

public actual fun sceGumMatrixMode(mode: MatrixMode) {
    pspNapiAddon.libcPspSceGumMatrixMode(mode.toInt())
}

public actual fun sceGumMultMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        pspNapiAddon.libcPspSceGumMultMatrix(mAddr.toString())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

public actual fun sceGumOrtho(left: Float, right: Float, bottom: Float, top: Float, near: Float, far: Float) {
    pspNapiAddon.libcPspSceGumOrtho(left.toDouble(), right.toDouble(), bottom.toDouble(), top.toDouble(), near.toDouble(), far.toDouble())
}

public actual fun sceGumPerspective(fovy: Float, aspect: Float, near: Float, far: Float) {
    pspNapiAddon.libcPspSceGumPerspective(fovy.toDouble(), aspect.toDouble(), near.toDouble(), far.toDouble())
}

public actual fun sceGumPopMatrix() {
    pspNapiAddon.libcPspSceGumPopMatrix()
}

public actual fun sceGumPushMatrix() {
    pspNapiAddon.libcPspSceGumPushMatrix()
}

public actual fun sceGumRotateX(angle: Float) {
    pspNapiAddon.libcPspSceGumRotateX(angle.toDouble())
}

public actual fun sceGumRotateY(angle: Float) {
    pspNapiAddon.libcPspSceGumRotateY(angle.toDouble())
}

public actual fun sceGumRotateZ(angle: Float) {
    pspNapiAddon.libcPspSceGumRotateZ(angle.toDouble())
}

public actual fun sceGumRotateXYZ(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        pspNapiAddon.libcPspSceGumRotateXYZ(vAddr.toString())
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
        pspNapiAddon.libcPspSceGumRotateZYX(vAddr.toString())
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
        pspNapiAddon.libcPspSceGumScale(vAddr.toString())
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
        pspNapiAddon.libcPspSceGumStoreMatrix(mAddr.toString())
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
        pspNapiAddon.libcPspSceGumTranslate(vAddr.toString())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

public actual fun sceGumUpdateMatrix() {
    pspNapiAddon.libcPspSceGumUpdateMatrix()
}

public actual fun sceMp3ReserveMp3Handle(args: MutPtr): Int =
    (pspNapiAddon.libcPspSceMp3ReserveMp3Handle(args.rawAddress.toString()) as Int)

public actual fun sceMp3ReleaseMp3Handle(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3ReleaseMp3Handle(handle.value) as Int)

public actual fun sceMp3InitResource(): Int =
    (pspNapiAddon.libcPspSceMp3InitResource() as Int)

public actual fun sceMp3TermResource(): Int =
    (pspNapiAddon.libcPspSceMp3TermResource() as Int)

public actual fun sceMp3Init(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3Init(handle.value) as Int)

public actual fun sceMp3Decode(handle: Mp3Handle, dst: MutPtr): Int =
    (pspNapiAddon.libcPspSceMp3Decode(handle.value, dst.rawAddress.toString()) as Int)

public actual fun sceMp3GetInfoToAddStreamData(handle: Mp3Handle, dst: MutPtr, toWrite: MutPtr, srcPos: MutPtr): Int =
    (pspNapiAddon.libcPspSceMp3GetInfoToAddStreamData(handle.value, dst.rawAddress.toString(), toWrite.rawAddress.toString(), srcPos.rawAddress.toString()) as Int)

public actual fun sceMp3NotifyAddStreamData(handle: Mp3Handle, size: Int): Int =
    (pspNapiAddon.libcPspSceMp3NotifyAddStreamData(handle.value, size) as Int)

public actual fun sceMp3CheckStreamDataNeeded(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3CheckStreamDataNeeded(handle.value) as Int)

public actual fun sceMp3SetLoopNum(handle: Mp3Handle, loop: Int): Int =
    (pspNapiAddon.libcPspSceMp3SetLoopNum(handle.value, loop) as Int)

public actual fun sceMp3GetLoopNum(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3GetLoopNum(handle.value) as Int)

public actual fun sceMp3GetSumDecodedSample(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3GetSumDecodedSample(handle.value) as Int)

public actual fun sceMp3GetMaxOutputSample(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3GetMaxOutputSample(handle.value) as Int)

public actual fun sceMp3GetSamplingRate(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3GetSamplingRate(handle.value) as Int)

public actual fun sceMp3GetBitRate(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3GetBitRate(handle.value) as Int)

public actual fun sceMp3GetMp3ChannelNum(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3GetMp3ChannelNum(handle.value) as Int)

public actual fun sceMp3ResetPlayPosition(handle: Mp3Handle): Int =
    (pspNapiAddon.libcPspSceMp3ResetPlayPosition(handle.value) as Int)

public actual fun sceRegOpenRegistry(reg: MutPtr, mode: Int, handle: MutPtr): Int =
    (pspNapiAddon.libcPspSceRegOpenRegistry(reg.rawAddress.toString(), mode, handle.rawAddress.toString()) as Int)

public actual fun sceRegFlushRegistry(handle: RegHandle): Int =
    (pspNapiAddon.libcPspSceRegFlushRegistry(handle.value.toInt()) as Int)

public actual fun sceRegCloseRegistry(handle: RegHandle): Int =
    (pspNapiAddon.libcPspSceRegCloseRegistry(handle.value.toInt()) as Int)

public actual fun sceRegOpenCategory(handle: RegHandle, name: ConstPtr, mode: Int, dirHandle: MutPtr): Int =
    (pspNapiAddon.libcPspSceRegOpenCategory(handle.value.toInt(), name.rawAddress.toString(), mode, dirHandle.rawAddress.toString()) as Int)

public actual fun sceRegRemoveCategory(handle: RegHandle, name: ConstPtr): Int =
    (pspNapiAddon.libcPspSceRegRemoveCategory(handle.value.toInt(), name.rawAddress.toString()) as Int)

public actual fun sceRegCloseCategory(dirHandle: RegHandle): Int =
    (pspNapiAddon.libcPspSceRegCloseCategory(dirHandle.value.toInt()) as Int)

public actual fun sceRegFlushCategory(dirHandle: RegHandle): Int =
    (pspNapiAddon.libcPspSceRegFlushCategory(dirHandle.value.toInt()) as Int)

public actual fun sceRegGetKeyInfo(dirHandle: RegHandle, name: ConstPtr, keyHandle: MutPtr, type: MutPtr, size: MutPtr): Int =
    (pspNapiAddon.libcPspSceRegGetKeyInfo(dirHandle.value.toInt(), name.rawAddress.toString(), keyHandle.rawAddress.toString(), type.rawAddress.toString(), size.rawAddress.toString()) as Int)

public actual fun sceRegGetKeyInfoByName(dirHandle: RegHandle, name: ConstPtr, type: MutPtr, size: MutPtr): Int =
    (pspNapiAddon.libcPspSceRegGetKeyInfoByName(dirHandle.value.toInt(), name.rawAddress.toString(), type.rawAddress.toString(), size.rawAddress.toString()) as Int)

public actual fun sceRegGetKeyValue(dirHandle: RegHandle, keyHandle: RegHandle, buf: MutPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceRegGetKeyValue(dirHandle.value.toInt(), keyHandle.value.toInt(), buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceRegGetKeyValueByName(dirHandle: RegHandle, name: ConstPtr, buf: MutPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceRegGetKeyValueByName(dirHandle.value.toInt(), name.rawAddress.toString(), buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceRegSetKeyValue(dirHandle: RegHandle, name: ConstPtr, buf: ConstPtr, size: Usize): Int =
    (pspNapiAddon.libcPspSceRegSetKeyValue(dirHandle.value.toInt(), name.rawAddress.toString(), buf.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun sceRegGetKeysNum(dirHandle: RegHandle, num: MutPtr): Int =
    (pspNapiAddon.libcPspSceRegGetKeysNum(dirHandle.value.toInt(), num.rawAddress.toString()) as Int)

public actual fun sceRegGetKeys(dirHandle: RegHandle, buf: MutPtr, num: Int): Int =
    (pspNapiAddon.libcPspSceRegGetKeys(dirHandle.value.toInt(), buf.rawAddress.toString(), num) as Int)

public actual fun sceRegCreateKey(dirHandle: RegHandle, name: ConstPtr, type: Int, size: Usize): Int =
    (pspNapiAddon.libcPspSceRegCreateKey(dirHandle.value.toInt(), name.rawAddress.toString(), type, size.toLong().toString()) as Int)

public actual fun sceRegRemoveRegistry(key: MutPtr): Int =
    (pspNapiAddon.libcPspSceRegRemoveRegistry(key.rawAddress.toString()) as Int)

public actual fun sceOpenPSIDGetOpenPSID(openpsid: MutPtr): Int =
    (pspNapiAddon.libcPspSceOpenPSIDGetOpenPSID(openpsid.rawAddress.toString()) as Int)

public actual fun sceUtilityMsgDialogInitStart(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityMsgDialogInitStart(params.rawAddress.toString()) as Int)

public actual fun sceUtilityMsgDialogShutdownStart() {
    pspNapiAddon.libcPspSceUtilityMsgDialogShutdownStart()
}

public actual fun sceUtilityMsgDialogGetStatus(): Int =
    (pspNapiAddon.libcPspSceUtilityMsgDialogGetStatus() as Int)

public actual fun sceUtilityMsgDialogUpdate(n: Int) {
    pspNapiAddon.libcPspSceUtilityMsgDialogUpdate(n)
}

public actual fun sceUtilityMsgDialogAbort(): Int =
    (pspNapiAddon.libcPspSceUtilityMsgDialogAbort() as Int)

public actual fun sceUtilityNetconfInitStart(data: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityNetconfInitStart(data.rawAddress.toString()) as Int)

public actual fun sceUtilityNetconfShutdownStart(): Int =
    (pspNapiAddon.libcPspSceUtilityNetconfShutdownStart() as Int)

public actual fun sceUtilityNetconfUpdate(unknown: Int): Int =
    (pspNapiAddon.libcPspSceUtilityNetconfUpdate(unknown) as Int)

public actual fun sceUtilityNetconfGetStatus(): Int =
    (pspNapiAddon.libcPspSceUtilityNetconfGetStatus() as Int)

public actual fun sceUtilityCheckNetParam(id: Int): Int =
    (pspNapiAddon.libcPspSceUtilityCheckNetParam(id) as Int)

public actual fun sceUtilityGetNetParam(conf: Int, param: NetParam, data: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityGetNetParam(conf, param.toInt(), data.rawAddress.toString()) as Int)

public actual fun sceUtilitySavedataInitStart(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilitySavedataInitStart(params.rawAddress.toString()) as Int)

public actual fun sceUtilitySavedataGetStatus(): Int =
    (pspNapiAddon.libcPspSceUtilitySavedataGetStatus() as Int)

public actual fun sceUtilitySavedataShutdownStart(): Int =
    (pspNapiAddon.libcPspSceUtilitySavedataShutdownStart() as Int)

public actual fun sceUtilitySavedataUpdate(unknown: Int) {
    pspNapiAddon.libcPspSceUtilitySavedataUpdate(unknown)
}

public actual fun sceUtilityGameSharingInitStart(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityGameSharingInitStart(params.rawAddress.toString()) as Int)

public actual fun sceUtilityGameSharingShutdownStart() {
    pspNapiAddon.libcPspSceUtilityGameSharingShutdownStart()
}

public actual fun sceUtilityGameSharingGetStatus(): Int =
    (pspNapiAddon.libcPspSceUtilityGameSharingGetStatus() as Int)

public actual fun sceUtilityGameSharingUpdate(n: Int) {
    pspNapiAddon.libcPspSceUtilityGameSharingUpdate(n)
}

public actual fun sceUtilityHtmlViewerInitStart(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityHtmlViewerInitStart(params.rawAddress.toString()) as Int)

public actual fun sceUtilityHtmlViewerShutdownStart(): Int =
    (pspNapiAddon.libcPspSceUtilityHtmlViewerShutdownStart() as Int)

public actual fun sceUtilityHtmlViewerUpdate(n: Int): Int =
    (pspNapiAddon.libcPspSceUtilityHtmlViewerUpdate(n) as Int)

public actual fun sceUtilityHtmlViewerGetStatus(): Int =
    (pspNapiAddon.libcPspSceUtilityHtmlViewerGetStatus() as Int)

public actual fun sceUtilitySetSystemParamInt(id: SystemParamId, value: Int): Int =
    (pspNapiAddon.libcPspSceUtilitySetSystemParamInt(id.toInt(), value) as Int)

public actual fun sceUtilitySetSystemParamString(id: SystemParamId, str: ConstPtr): Int =
    (pspNapiAddon.libcPspSceUtilitySetSystemParamString(id.toInt(), str.rawAddress.toString()) as Int)

public actual fun sceUtilityGetSystemParamInt(id: SystemParamId, value: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityGetSystemParamInt(id.toInt(), value.rawAddress.toString()) as Int)

public actual fun sceUtilityGetSystemParamString(id: SystemParamId, str: MutPtr, len: Int): Int =
    (pspNapiAddon.libcPspSceUtilityGetSystemParamString(id.toInt(), str.rawAddress.toString(), len) as Int)

public actual fun sceUtilityOskInitStart(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceUtilityOskInitStart(params.rawAddress.toString()) as Int)

public actual fun sceUtilityOskShutdownStart(): Int =
    (pspNapiAddon.libcPspSceUtilityOskShutdownStart() as Int)

public actual fun sceUtilityOskUpdate(n: Int): Int =
    (pspNapiAddon.libcPspSceUtilityOskUpdate(n) as Int)

public actual fun sceUtilityOskGetStatus(): Int =
    (pspNapiAddon.libcPspSceUtilityOskGetStatus() as Int)

public actual fun sceUtilityLoadNetModule(module: NetModule): Int =
    (pspNapiAddon.libcPspSceUtilityLoadNetModule(module.toInt()) as Int)

public actual fun sceUtilityUnloadNetModule(module: NetModule): Int =
    (pspNapiAddon.libcPspSceUtilityUnloadNetModule(module.toInt()) as Int)

public actual fun sceUtilityLoadAvModule(module: AvModule): Int =
    (pspNapiAddon.libcPspSceUtilityLoadAvModule(module.toInt()) as Int)

public actual fun sceUtilityUnloadAvModule(module: AvModule): Int =
    (pspNapiAddon.libcPspSceUtilityUnloadAvModule(module.toInt()) as Int)

public actual fun sceUtilityLoadUsbModule(module: UsbModule): Int =
    (pspNapiAddon.libcPspSceUtilityLoadUsbModule(module.toInt()) as Int)

public actual fun sceUtilityUnloadUsbModule(module: UsbModule): Int =
    (pspNapiAddon.libcPspSceUtilityUnloadUsbModule(module.toInt()) as Int)

public actual fun sceUtilityLoadModule(module: Module): Int =
    (pspNapiAddon.libcPspSceUtilityLoadModule(module.toInt()) as Int)

public actual fun sceUtilityUnloadModule(module: Module): Int =
    (pspNapiAddon.libcPspSceUtilityUnloadModule(module.toInt()) as Int)

public actual fun sceUtilityCreateNetParam(conf: Int): Int =
    (pspNapiAddon.libcPspSceUtilityCreateNetParam(conf) as Int)

public actual fun sceUtilitySetNetParam(param: NetParam, value: ConstPtr): Int =
    (pspNapiAddon.libcPspSceUtilitySetNetParam(param.toInt(), value.rawAddress.toString()) as Int)

public actual fun sceUtilityCopyNetParam(src: Int, dest: Int): Int =
    (pspNapiAddon.libcPspSceUtilityCopyNetParam(src, dest) as Int)

public actual fun sceUtilityDeleteNetParam(conf: Int): Int =
    (pspNapiAddon.libcPspSceUtilityDeleteNetParam(conf) as Int)

public actual fun sceNetInit(poolsize: Int, calloutprio: Int, calloutstack: Int, netintrprio: Int, netintrstack: Int): Int =
    (pspNapiAddon.libcPspSceNetInit(poolsize, calloutprio, calloutstack, netintrprio, netintrstack) as Int)

public actual fun sceNetTerm(): Int =
    (pspNapiAddon.libcPspSceNetTerm() as Int)

public actual fun sceNetFreeThreadinfo(thid: Int): Int =
    (pspNapiAddon.libcPspSceNetFreeThreadinfo(thid) as Int)

public actual fun sceNetThreadAbort(thid: Int): Int =
    (pspNapiAddon.libcPspSceNetThreadAbort(thid) as Int)

public actual fun sceNetEtherStrton(name: MutPtr, mac: MutPtr) {
    pspNapiAddon.libcPspSceNetEtherStrton(name.rawAddress.toString(), mac.rawAddress.toString())
}

public actual fun sceNetEtherNtostr(mac: MutPtr, name: MutPtr) {
    pspNapiAddon.libcPspSceNetEtherNtostr(mac.rawAddress.toString(), name.rawAddress.toString())
}

public actual fun sceNetGetLocalEtherAddr(mac: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetGetLocalEtherAddr(mac.rawAddress.toString()) as Int)

public actual fun sceNetGetMallocStat(stat: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetGetMallocStat(stat.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlInit(stacksize: Int, priority: Int, adhocId: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlInit(stacksize, priority, adhocId.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlTerm(): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlTerm() as Int)

public actual fun sceNetAdhocctlConnect(name: ConstPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlConnect(name.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlDisconnect(): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlDisconnect() as Int)

public actual fun sceNetAdhocctlGetState(event: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetState(event.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlCreate(name: ConstPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlCreate(name.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlJoin(scaninfo: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlJoin(scaninfo.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlGetAdhocId(id: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetAdhocId(id.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlCreateEnterGameMode(name: ConstPtr, unknown: Int, num: Int, macs: MutPtr, timeout: UInt, unknown2: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlCreateEnterGameMode(name.rawAddress.toString(), unknown, num, macs.rawAddress.toString(), timeout.toInt(), unknown2) as Int)

public actual fun sceNetAdhocctlJoinEnterGameMode(name: ConstPtr, hostmac: MutPtr, timeout: UInt, unknown: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlJoinEnterGameMode(name.rawAddress.toString(), hostmac.rawAddress.toString(), timeout.toInt(), unknown) as Int)

public actual fun sceNetAdhocctlGetGameModeInfo(gamemodeinfo: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetGameModeInfo(gamemodeinfo.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlExitGameMode(): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlExitGameMode() as Int)

public actual fun sceNetAdhocctlGetPeerList(length: MutPtr, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetPeerList(length.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlGetPeerInfo(mac: MutPtr, size: Int, peerinfo: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetPeerInfo(mac.rawAddress.toString(), size, peerinfo.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlScan(): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlScan() as Int)

public actual fun sceNetAdhocctlGetScanInfo(length: MutPtr, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetScanInfo(length.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlAddHandler(handler: CFnPtr?, unknown: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlAddHandler((handler?.rawAddress ?: 0L).toString(), unknown.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlDelHandler(id: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlDelHandler(id) as Int)

public actual fun sceNetAdhocctlGetNameByAddr(mac: MutPtr, nickname: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetNameByAddr(mac.rawAddress.toString(), nickname.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlGetAddrByName(nickname: MutPtr, length: MutPtr, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetAddrByName(nickname.rawAddress.toString(), length.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun sceNetAdhocctlGetParameter(params: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocctlGetParameter(params.rawAddress.toString()) as Int)

public actual fun sceNetAdhocInit(): Int =
    (pspNapiAddon.libcPspSceNetAdhocInit() as Int)

public actual fun sceNetAdhocTerm(): Int =
    (pspNapiAddon.libcPspSceNetAdhocTerm() as Int)

public actual fun sceNetAdhocPdpCreate(mac: MutPtr, port: UShort, bufSize: UInt, unk1: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPdpCreate(mac.rawAddress.toString(), port.toInt(), bufSize.toInt(), unk1) as Int)

public actual fun sceNetAdhocPdpDelete(id: Int, unk1: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPdpDelete(id, unk1) as Int)

public actual fun sceNetAdhocPdpSend(id: Int, destMacAddr: MutPtr, port: UShort, data: MutPtr, len: UInt, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPdpSend(id, destMacAddr.rawAddress.toString(), port.toInt(), data.rawAddress.toString(), len.toInt(), timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocPdpRecv(id: Int, srcMacAddr: MutPtr, port: MutPtr, data: MutPtr, dataLength: MutPtr, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPdpRecv(id, srcMacAddr.rawAddress.toString(), port.rawAddress.toString(), data.rawAddress.toString(), dataLength.rawAddress.toString(), timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocGetPdpStat(size: MutPtr, stat: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocGetPdpStat(size.rawAddress.toString(), stat.rawAddress.toString()) as Int)

public actual fun sceNetAdhocGameModeCreateMaster(data: MutPtr, size: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocGameModeCreateMaster(data.rawAddress.toString(), size) as Int)

public actual fun sceNetAdhocGameModeCreateReplica(mac: MutPtr, data: MutPtr, size: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocGameModeCreateReplica(mac.rawAddress.toString(), data.rawAddress.toString(), size) as Int)

public actual fun sceNetAdhocGameModeUpdateMaster(): Int =
    (pspNapiAddon.libcPspSceNetAdhocGameModeUpdateMaster() as Int)

public actual fun sceNetAdhocGameModeUpdateReplica(id: Int, unk1: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocGameModeUpdateReplica(id, unk1) as Int)

public actual fun sceNetAdhocGameModeDeleteMaster(): Int =
    (pspNapiAddon.libcPspSceNetAdhocGameModeDeleteMaster() as Int)

public actual fun sceNetAdhocGameModeDeleteReplica(id: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocGameModeDeleteReplica(id) as Int)

public actual fun sceNetAdhocPtpOpen(srcmac: MutPtr, srcport: UShort, destmac: MutPtr, destport: UShort, bufSize: UInt, delay: UInt, count: Int, unk1: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpOpen(srcmac.rawAddress.toString(), srcport.toInt(), destmac.rawAddress.toString(), destport.toInt(), bufSize.toInt(), delay.toInt(), count, unk1) as Int)

public actual fun sceNetAdhocPtpConnect(id: Int, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpConnect(id, timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocPtpListen(srcmac: MutPtr, srcport: UShort, bufSize: UInt, delay: UInt, count: Int, queue: Int, unk1: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpListen(srcmac.rawAddress.toString(), srcport.toInt(), bufSize.toInt(), delay.toInt(), count, queue, unk1) as Int)

public actual fun sceNetAdhocPtpAccept(id: Int, mac: MutPtr, port: MutPtr, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpAccept(id, mac.rawAddress.toString(), port.rawAddress.toString(), timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocPtpSend(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpSend(id, data.rawAddress.toString(), dataSize.rawAddress.toString(), timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocPtpRecv(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpRecv(id, data.rawAddress.toString(), dataSize.rawAddress.toString(), timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocPtpFlush(id: Int, timeout: UInt, nonblock: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpFlush(id, timeout.toInt(), nonblock) as Int)

public actual fun sceNetAdhocPtpClose(id: Int, unk1: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocPtpClose(id, unk1) as Int)

public actual fun sceNetAdhocGetPtpStat(size: MutPtr, stat: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocGetPtpStat(size.rawAddress.toString(), stat.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingInit(memsize: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingInit(memsize) as Int)

public actual fun sceNetAdhocMatchingTerm(): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingTerm() as Int)

public actual fun sceNetAdhocMatchingCreate(mode: AdhocMatchingMode, maxPeers: Int, port: UShort, bufSize: Int, helloDelay: UInt, pingDelay: UInt, initCount: Int, msgDelay: UInt, callback: CFnPtr?): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingCreate(mode.toInt(), maxPeers, port.toInt(), bufSize, helloDelay.toInt(), pingDelay.toInt(), initCount, msgDelay.toInt(), (callback?.rawAddress ?: 0L).toString()) as Int)

public actual fun sceNetAdhocMatchingDelete(matchingId: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingDelete(matchingId) as Int)

public actual fun sceNetAdhocMatchingStart(matchingId: Int, evthPri: Int, evthStack: Int, inthPri: Int, inthStack: Int, optLen: Int, optData: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingStart(matchingId, evthPri, evthStack, inthPri, inthStack, optLen, optData.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingStop(matchingId: Int): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingStop(matchingId) as Int)

public actual fun sceNetAdhocMatchingSelectTarget(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingSelectTarget(matchingId, mac.rawAddress.toString(), optLen, optData.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingCancelTarget(matchingId: Int, mac: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingCancelTarget(matchingId, mac.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingCancelTargetWithOpt(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingCancelTargetWithOpt(matchingId, mac.rawAddress.toString(), optLen, optData.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingSendData(matchingId: Int, mac: MutPtr, dataLen: Int, data: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingSendData(matchingId, mac.rawAddress.toString(), dataLen, data.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingAbortSendData(matchingId: Int, mac: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingAbortSendData(matchingId, mac.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingSetHelloOpt(matchingId: Int, optLen: Int, optData: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingSetHelloOpt(matchingId, optLen, optData.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingGetHelloOpt(matchingId: Int, optLen: MutPtr, optData: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingGetHelloOpt(matchingId, optLen.rawAddress.toString(), optData.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingGetMembers(matchingId: Int, length: MutPtr, buf: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingGetMembers(matchingId, length.rawAddress.toString(), buf.rawAddress.toString()) as Int)

public actual fun sceNetAdhocMatchingGetPoolMaxAlloc(): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingGetPoolMaxAlloc() as Int)

public actual fun sceNetAdhocMatchingGetPoolStat(poolstat: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetAdhocMatchingGetPoolStat(poolstat.rawAddress.toString()) as Int)

public actual fun sceNetApctlInit(stackSize: Int, initPriority: Int): Int =
    (pspNapiAddon.libcPspSceNetApctlInit(stackSize, initPriority) as Int)

public actual fun sceNetApctlTerm(): Int =
    (pspNapiAddon.libcPspSceNetApctlTerm() as Int)

public actual fun sceNetApctlGetInfo(code: ApctlInfo, pinfo: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetApctlGetInfo(code.toInt(), pinfo.rawAddress.toString()) as Int)

public actual fun sceNetApctlAddHandler(handler: CFnPtr?, parg: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetApctlAddHandler((handler?.rawAddress ?: 0L).toString(), parg.rawAddress.toString()) as Int)

public actual fun sceNetApctlDelHandler(handlerId: Int): Int =
    (pspNapiAddon.libcPspSceNetApctlDelHandler(handlerId) as Int)

public actual fun sceNetApctlConnect(connIndex: Int): Int =
    (pspNapiAddon.libcPspSceNetApctlConnect(connIndex) as Int)

public actual fun sceNetApctlDisconnect(): Int =
    (pspNapiAddon.libcPspSceNetApctlDisconnect() as Int)

public actual fun sceNetApctlGetState(pstate: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetApctlGetState(pstate.rawAddress.toString()) as Int)

public actual fun sceNetInetInit(): Int =
    (pspNapiAddon.libcPspSceNetInetInit() as Int)

public actual fun sceNetInetTerm(): Int =
    (pspNapiAddon.libcPspSceNetInetTerm() as Int)

public actual fun sceNetInetAccept(s: Int, addr: MutPtr, addrLen: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetInetAccept(s, addr.rawAddress.toString(), addrLen.rawAddress.toString()) as Int)

public actual fun sceNetInetBind(s: Int, myAddr: ConstPtr, addrLen: SocklenT): Int =
    (pspNapiAddon.libcPspSceNetInetBind(s, myAddr.rawAddress.toString(), addrLen.toInt()) as Int)

public actual fun sceNetInetConnect(s: Int, servAddr: ConstPtr, addrLen: SocklenT): Int =
    (pspNapiAddon.libcPspSceNetInetConnect(s, servAddr.rawAddress.toString(), addrLen.toInt()) as Int)

public actual fun sceNetInetGetsockopt(s: Int, level: Int, optName: Int, optVal: MutPtr, optlEn: MutPtr): Int =
    (pspNapiAddon.libcPspSceNetInetGetsockopt(s, level, optName, optVal.rawAddress.toString(), optlEn.rawAddress.toString()) as Int)

public actual fun sceNetInetListen(s: Int, backlog: Int): Int =
    (pspNapiAddon.libcPspSceNetInetListen(s, backlog) as Int)

public actual fun sceNetInetRecv(s: Int, buf: MutPtr, len: Usize, flags: Int): Usize =
    (pspNapiAddon.libcPspSceNetInetRecv(s, buf.rawAddress.toString(), len.toLong().toString(), flags) as String).toULong().toUsize()

public actual fun sceNetInetRecvfrom(s: Int, buf: MutPtr, flags: Usize, arg1: Int, from: MutPtr, fromLen: MutPtr): Usize =
    (pspNapiAddon.libcPspSceNetInetRecvfrom(s, buf.rawAddress.toString(), flags.toLong().toString(), arg1, from.rawAddress.toString(), fromLen.rawAddress.toString()) as String).toULong().toUsize()

public actual fun sceNetInetSend(s: Int, buf: ConstPtr, len: Usize, flags: Int): Usize =
    (pspNapiAddon.libcPspSceNetInetSend(s, buf.rawAddress.toString(), len.toLong().toString(), flags) as String).toULong().toUsize()

public actual fun sceNetInetSendto(s: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, toLen: SocklenT): Usize =
    (pspNapiAddon.libcPspSceNetInetSendto(s, buf.rawAddress.toString(), len.toLong().toString(), flags, to.rawAddress.toString(), toLen.toInt()) as String).toULong().toUsize()

public actual fun sceNetInetSetsockopt(s: Int, level: Int, optName: Int, optVal: ConstPtr, optLen: SocklenT): Int =
    (pspNapiAddon.libcPspSceNetInetSetsockopt(s, level, optName, optVal.rawAddress.toString(), optLen.toInt()) as Int)

public actual fun sceNetInetShutdown(s: Int, how: Int): Int =
    (pspNapiAddon.libcPspSceNetInetShutdown(s, how) as Int)

public actual fun sceNetInetSocket(domain: Int, type: Int, protocol: Int): Int =
    (pspNapiAddon.libcPspSceNetInetSocket(domain, type, protocol) as Int)

public actual fun sceNetInetClose(s: Int): Int =
    (pspNapiAddon.libcPspSceNetInetClose(s) as Int)

public actual fun sceNetInetGetErrno(): Int =
    (pspNapiAddon.libcPspSceNetInetGetErrno() as Int)

public actual fun sceSslInit(unknown1: Int): Int =
    (pspNapiAddon.libcPspSceSslInit(unknown1) as Int)

public actual fun sceSslEnd(): Int =
    (pspNapiAddon.libcPspSceSslEnd() as Int)

public actual fun sceSslGetUsedMemoryMax(memory: MutPtr): Int =
    (pspNapiAddon.libcPspSceSslGetUsedMemoryMax(memory.rawAddress.toString()) as Int)

public actual fun sceSslGetUsedMemoryCurrent(memory: MutPtr): Int =
    (pspNapiAddon.libcPspSceSslGetUsedMemoryCurrent(memory.rawAddress.toString()) as Int)

public actual fun sceHttpInit(unknown1: UInt): Int =
    (pspNapiAddon.libcPspSceHttpInit(unknown1.toInt()) as Int)

public actual fun sceHttpEnd(): Int =
    (pspNapiAddon.libcPspSceHttpEnd() as Int)

public actual fun sceHttpCreateTemplate(agent: MutPtr, unknown1: Int, unknown2: Int): Int =
    (pspNapiAddon.libcPspSceHttpCreateTemplate(agent.rawAddress.toString(), unknown1, unknown2) as Int)

public actual fun sceHttpDeleteTemplate(templateid: Int): Int =
    (pspNapiAddon.libcPspSceHttpDeleteTemplate(templateid) as Int)

public actual fun sceHttpCreateConnection(templateid: Int, host: MutPtr, unknown1: MutPtr, port: UShort, unknown2: Int): Int =
    (pspNapiAddon.libcPspSceHttpCreateConnection(templateid, host.rawAddress.toString(), unknown1.rawAddress.toString(), port.toInt(), unknown2) as Int)

public actual fun sceHttpCreateConnectionWithURL(templateid: Int, url: ConstPtr, unknown1: Int): Int =
    (pspNapiAddon.libcPspSceHttpCreateConnectionWithURL(templateid, url.rawAddress.toString(), unknown1) as Int)

public actual fun sceHttpDeleteConnection(connectionId: Int): Int =
    (pspNapiAddon.libcPspSceHttpDeleteConnection(connectionId) as Int)

public actual fun sceHttpCreateRequest(connectionId: Int, method: HttpMethod, path: MutPtr, contentLength: ULong): Int =
    (pspNapiAddon.libcPspSceHttpCreateRequest(connectionId, method.toInt(), path.rawAddress.toString(), contentLength.toLong().toString()) as Int)

public actual fun sceHttpCreateRequestWithURL(connectionId: Int, method: HttpMethod, url: MutPtr, contentLength: ULong): Int =
    (pspNapiAddon.libcPspSceHttpCreateRequestWithURL(connectionId, method.toInt(), url.rawAddress.toString(), contentLength.toLong().toString()) as Int)

public actual fun sceHttpDeleteRequest(requestId: Int): Int =
    (pspNapiAddon.libcPspSceHttpDeleteRequest(requestId) as Int)

public actual fun sceHttpSendRequest(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    (pspNapiAddon.libcPspSceHttpSendRequest(requestId, data.rawAddress.toString(), dataSize.toInt()) as Int)

public actual fun sceHttpAbortRequest(requestId: Int): Int =
    (pspNapiAddon.libcPspSceHttpAbortRequest(requestId) as Int)

public actual fun sceHttpReadData(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    (pspNapiAddon.libcPspSceHttpReadData(requestId, data.rawAddress.toString(), dataSize.toInt()) as Int)

public actual fun sceHttpGetContentLength(requestId: Int, contentLength: MutPtr): Int =
    (pspNapiAddon.libcPspSceHttpGetContentLength(requestId, contentLength.rawAddress.toString()) as Int)

public actual fun sceHttpGetStatusCode(requestId: Int, statusCode: MutPtr): Int =
    (pspNapiAddon.libcPspSceHttpGetStatusCode(requestId, statusCode.rawAddress.toString()) as Int)

public actual fun sceHttpSetResolveTimeOut(id: Int, timeout: UInt): Int =
    (pspNapiAddon.libcPspSceHttpSetResolveTimeOut(id, timeout.toInt()) as Int)

public actual fun sceHttpSetResolveRetry(id: Int, count: Int): Int =
    (pspNapiAddon.libcPspSceHttpSetResolveRetry(id, count) as Int)

public actual fun sceHttpSetConnectTimeOut(id: Int, timeout: UInt): Int =
    (pspNapiAddon.libcPspSceHttpSetConnectTimeOut(id, timeout.toInt()) as Int)

public actual fun sceHttpSetSendTimeOut(id: Int, timeout: UInt): Int =
    (pspNapiAddon.libcPspSceHttpSetSendTimeOut(id, timeout.toInt()) as Int)

public actual fun sceHttpSetRecvTimeOut(id: Int, timeout: UInt): Int =
    (pspNapiAddon.libcPspSceHttpSetRecvTimeOut(id, timeout.toInt()) as Int)

public actual fun sceHttpEnableKeepAlive(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpEnableKeepAlive(id) as Int)

public actual fun sceHttpDisableKeepAlive(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpDisableKeepAlive(id) as Int)

public actual fun sceHttpEnableRedirect(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpEnableRedirect(id) as Int)

public actual fun sceHttpDisableRedirect(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpDisableRedirect(id) as Int)

public actual fun sceHttpEnableCookie(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpEnableCookie(id) as Int)

public actual fun sceHttpDisableCookie(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpDisableCookie(id) as Int)

public actual fun sceHttpSaveSystemCookie(): Int =
    (pspNapiAddon.libcPspSceHttpSaveSystemCookie() as Int)

public actual fun sceHttpLoadSystemCookie(): Int =
    (pspNapiAddon.libcPspSceHttpLoadSystemCookie() as Int)

public actual fun sceHttpAddExtraHeader(id: Int, name: MutPtr, value: MutPtr, unknown1: Int): Int =
    (pspNapiAddon.libcPspSceHttpAddExtraHeader(id, name.rawAddress.toString(), value.rawAddress.toString(), unknown1) as Int)

public actual fun sceHttpDeleteHeader(id: Int, name: ConstPtr): Int =
    (pspNapiAddon.libcPspSceHttpDeleteHeader(id, name.rawAddress.toString()) as Int)

public actual fun sceHttpsInit(unknown1: Int, unknown2: Int, unknown3: Int, unknown4: Int): Int =
    (pspNapiAddon.libcPspSceHttpsInit(unknown1, unknown2, unknown3, unknown4) as Int)

public actual fun sceHttpsEnd(): Int =
    (pspNapiAddon.libcPspSceHttpsEnd() as Int)

public actual fun sceHttpsLoadDefaultCert(unknown1: Int, unknown2: Int): Int =
    (pspNapiAddon.libcPspSceHttpsLoadDefaultCert(unknown1, unknown2) as Int)

public actual fun sceHttpDisableAuth(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpDisableAuth(id) as Int)

public actual fun sceHttpDisableCache(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpDisableCache(id) as Int)

public actual fun sceHttpEnableAuth(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpEnableAuth(id) as Int)

public actual fun sceHttpEnableCache(id: Int): Int =
    (pspNapiAddon.libcPspSceHttpEnableCache(id) as Int)

public actual fun sceHttpEndCache(): Int =
    (pspNapiAddon.libcPspSceHttpEndCache() as Int)

public actual fun sceHttpGetAllHeader(request: Int, header: MutPtr, headerSize: MutPtr): Int =
    (pspNapiAddon.libcPspSceHttpGetAllHeader(request, header.rawAddress.toString(), headerSize.rawAddress.toString()) as Int)

public actual fun sceHttpGetNetworkErrno(request: Int, errNum: MutPtr): Int =
    (pspNapiAddon.libcPspSceHttpGetNetworkErrno(request, errNum.rawAddress.toString()) as Int)

public actual fun sceHttpGetProxy(id: Int, activateFlag: MutPtr, mode: MutPtr, proxyHost: MutPtr, len: Usize, proxyPort: MutPtr): Int =
    (pspNapiAddon.libcPspSceHttpGetProxy(id, activateFlag.rawAddress.toString(), mode.rawAddress.toString(), proxyHost.rawAddress.toString(), len.toLong().toString(), proxyPort.rawAddress.toString()) as Int)

public actual fun sceHttpInitCache(maxSize: Usize): Int =
    (pspNapiAddon.libcPspSceHttpInitCache(maxSize.toLong().toString()) as Int)

public actual fun sceHttpSetAuthInfoCB(id: Int, cbfunc: CFnPtr?): Int =
    (pspNapiAddon.libcPspSceHttpSetAuthInfoCB(id, (cbfunc?.rawAddress ?: 0L).toString()) as Int)

public actual fun sceHttpSetProxy(id: Int, activateFlag: Int, mode: Int, newProxyHost: ConstPtr, newProxyPort: UShort): Int =
    (pspNapiAddon.libcPspSceHttpSetProxy(id, activateFlag, mode, newProxyHost.rawAddress.toString(), newProxyPort.toInt()) as Int)

public actual fun sceHttpSetResHeaderMaxSize(id: Int, headerSize: UInt): Int =
    (pspNapiAddon.libcPspSceHttpSetResHeaderMaxSize(id, headerSize.toInt()) as Int)

public actual fun sceHttpSetMallocFunction(mallocFunc: CFnPtr?, freeFunc: CFnPtr?, reallocFunc: CFnPtr?): Int =
    (pspNapiAddon.libcPspSceHttpSetMallocFunction((mallocFunc?.rawAddress ?: 0L).toString(), (freeFunc?.rawAddress ?: 0L).toString(), (reallocFunc?.rawAddress ?: 0L).toString()) as Int)

public actual fun sceNetResolverInit(): Int =
    (pspNapiAddon.libcPspSceNetResolverInit() as Int)

public actual fun sceNetResolverCreate(rid: MutPtr, buf: MutPtr, bufLength: UInt): Int =
    (pspNapiAddon.libcPspSceNetResolverCreate(rid.rawAddress.toString(), buf.rawAddress.toString(), bufLength.toInt()) as Int)

public actual fun sceNetResolverDelete(rid: Int): Int =
    (pspNapiAddon.libcPspSceNetResolverDelete(rid) as Int)

public actual fun sceNetResolverStartNtoA(rid: Int, hostname: ConstPtr, addr: MutPtr, timeout: UInt, retry: Int): Int =
    (pspNapiAddon.libcPspSceNetResolverStartNtoA(rid, hostname.rawAddress.toString(), addr.rawAddress.toString(), timeout.toInt(), retry) as Int)

public actual fun sceNetResolverStartAtoN(rid: Int, addr: ConstPtr, hostname: MutPtr, hostnameLen: UInt, timeout: UInt, retry: Int): Int =
    (pspNapiAddon.libcPspSceNetResolverStartAtoN(rid, addr.rawAddress.toString(), hostname.rawAddress.toString(), hostnameLen.toInt(), timeout.toInt(), retry) as Int)

public actual fun sceNetResolverStop(rid: Int): Int =
    (pspNapiAddon.libcPspSceNetResolverStop(rid) as Int)

public actual fun sceNetResolverTerm(): Int =
    (pspNapiAddon.libcPspSceNetResolverTerm() as Int)
