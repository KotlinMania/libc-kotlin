@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.psp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcPspSceAudioChReserve")
private external fun wasiLibcPspSceAudioChReserve(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAudioChReserve(channel: Int, sampleCount: Int, format: AudioFormat): Int =
    wasiLibcPspSceAudioChReserve(channel, sampleCount, format.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioChRelease")
private external fun wasiLibcPspSceAudioChRelease(p0: Int): Int

public actual fun sceAudioChRelease(channel: Int): Int =
    wasiLibcPspSceAudioChRelease(channel)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutput")
private external fun wasiLibcPspSceAudioOutput(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAudioOutput(channel: Int, vol: Int, buf: MutPtr): Int =
    wasiLibcPspSceAudioOutput(channel, vol, buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutputBlocking")
private external fun wasiLibcPspSceAudioOutputBlocking(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAudioOutputBlocking(channel: Int, vol: Int, buf: MutPtr): Int =
    wasiLibcPspSceAudioOutputBlocking(channel, vol, buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutputPanned")
private external fun wasiLibcPspSceAudioOutputPanned(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceAudioOutputPanned(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    wasiLibcPspSceAudioOutputPanned(channel, leftVol, rightVol, buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutputPannedBlocking")
private external fun wasiLibcPspSceAudioOutputPannedBlocking(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceAudioOutputPannedBlocking(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int =
    wasiLibcPspSceAudioOutputPannedBlocking(channel, leftVol, rightVol, buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioGetChannelRestLen")
private external fun wasiLibcPspSceAudioGetChannelRestLen(p0: Int): Int

public actual fun sceAudioGetChannelRestLen(channel: Int): Int =
    wasiLibcPspSceAudioGetChannelRestLen(channel)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioGetChannelRestLength")
private external fun wasiLibcPspSceAudioGetChannelRestLength(p0: Int): Int

public actual fun sceAudioGetChannelRestLength(channel: Int): Int =
    wasiLibcPspSceAudioGetChannelRestLength(channel)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioSetChannelDataLen")
private external fun wasiLibcPspSceAudioSetChannelDataLen(p0: Int, p1: Int): Int

public actual fun sceAudioSetChannelDataLen(channel: Int, sampleCount: Int): Int =
    wasiLibcPspSceAudioSetChannelDataLen(channel, sampleCount)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioChangeChannelConfig")
private external fun wasiLibcPspSceAudioChangeChannelConfig(p0: Int, p1: Int): Int

public actual fun sceAudioChangeChannelConfig(channel: Int, format: AudioFormat): Int =
    wasiLibcPspSceAudioChangeChannelConfig(channel, format.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioChangeChannelVolume")
private external fun wasiLibcPspSceAudioChangeChannelVolume(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAudioChangeChannelVolume(channel: Int, leftVol: Int, rightVol: Int): Int =
    wasiLibcPspSceAudioChangeChannelVolume(channel, leftVol, rightVol)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutput2Reserve")
private external fun wasiLibcPspSceAudioOutput2Reserve(p0: Int): Int

public actual fun sceAudioOutput2Reserve(sampleCount: Int): Int =
    wasiLibcPspSceAudioOutput2Reserve(sampleCount)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutput2Release")
private external fun wasiLibcPspSceAudioOutput2Release(): Int

public actual fun sceAudioOutput2Release(): Int =
    wasiLibcPspSceAudioOutput2Release()

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutput2ChangeLength")
private external fun wasiLibcPspSceAudioOutput2ChangeLength(p0: Int): Int

public actual fun sceAudioOutput2ChangeLength(sampleCount: Int): Int =
    wasiLibcPspSceAudioOutput2ChangeLength(sampleCount)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutput2OutputBlocking")
private external fun wasiLibcPspSceAudioOutput2OutputBlocking(p0: Int, p1: Int): Int

public actual fun sceAudioOutput2OutputBlocking(vol: Int, buf: MutPtr): Int =
    wasiLibcPspSceAudioOutput2OutputBlocking(vol, buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioOutput2GetRestSample")
private external fun wasiLibcPspSceAudioOutput2GetRestSample(): Int

public actual fun sceAudioOutput2GetRestSample(): Int =
    wasiLibcPspSceAudioOutput2GetRestSample()

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioSRCChReserve")
private external fun wasiLibcPspSceAudioSRCChReserve(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAudioSRCChReserve(sampleCount: Int, freq: AudioOutputFrequency, channels: Int): Int =
    wasiLibcPspSceAudioSRCChReserve(sampleCount, freq.toInt(), channels)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioSRCChRelease")
private external fun wasiLibcPspSceAudioSRCChRelease(): Int

public actual fun sceAudioSRCChRelease(): Int =
    wasiLibcPspSceAudioSRCChRelease()

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioSRCOutputBlocking")
private external fun wasiLibcPspSceAudioSRCOutputBlocking(p0: Int, p1: Int): Int

public actual fun sceAudioSRCOutputBlocking(vol: Int, buf: MutPtr): Int =
    wasiLibcPspSceAudioSRCOutputBlocking(vol, buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioInputInit")
private external fun wasiLibcPspSceAudioInputInit(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAudioInputInit(unknown1: Int, gain: Int, unknown2: Int): Int =
    wasiLibcPspSceAudioInputInit(unknown1, gain, unknown2)

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioInputInitEx")
private external fun wasiLibcPspSceAudioInputInitEx(p0: Int): Int

public actual fun sceAudioInputInitEx(params: MutPtr): Int =
    wasiLibcPspSceAudioInputInitEx(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioInputBlocking")
private external fun wasiLibcPspSceAudioInputBlocking(p0: Int, p1: Int, p2: Int)

public actual fun sceAudioInputBlocking(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    wasiLibcPspSceAudioInputBlocking(sampleCount, freq.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioInput")
private external fun wasiLibcPspSceAudioInput(p0: Int, p1: Int, p2: Int)

public actual fun sceAudioInput(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr) {
    wasiLibcPspSceAudioInput(sampleCount, freq.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioGetInputLength")
private external fun wasiLibcPspSceAudioGetInputLength(): Int

public actual fun sceAudioGetInputLength(): Int =
    wasiLibcPspSceAudioGetInputLength()

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioWaitInputEnd")
private external fun wasiLibcPspSceAudioWaitInputEnd(): Int

public actual fun sceAudioWaitInputEnd(): Int =
    wasiLibcPspSceAudioWaitInputEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceAudioPollInputEnd")
private external fun wasiLibcPspSceAudioPollInputEnd(): Int

public actual fun sceAudioPollInputEnd(): Int =
    wasiLibcPspSceAudioPollInputEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetAtracID")
private external fun wasiLibcPspSceAtracGetAtracID(p0: Int): Int

public actual fun sceAtracGetAtracID(uiCodecType: UInt): Int =
    wasiLibcPspSceAtracGetAtracID(uiCodecType.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracSetDataAndGetID")
private external fun wasiLibcPspSceAtracSetDataAndGetID(p0: Int, p1: Long): Int

public actual fun sceAtracSetDataAndGetID(buf: MutPtr, bufsize: Usize): Int =
    wasiLibcPspSceAtracSetDataAndGetID(buf.rawAddress.toInt(), bufsize.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracDecodeData")
private external fun wasiLibcPspSceAtracDecodeData(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceAtracDecodeData(atracId: Int, outSamples: MutPtr, outN: MutPtr, outEnd: MutPtr, outRemainFrame: MutPtr): Int =
    wasiLibcPspSceAtracDecodeData(atracId, outSamples.rawAddress.toInt(), outN.rawAddress.toInt(), outEnd.rawAddress.toInt(), outRemainFrame.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetRemainFrame")
private external fun wasiLibcPspSceAtracGetRemainFrame(p0: Int, p1: Int): Int

public actual fun sceAtracGetRemainFrame(atracId: Int, outRemainFrame: MutPtr): Int =
    wasiLibcPspSceAtracGetRemainFrame(atracId, outRemainFrame.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetStreamDataInfo")
private external fun wasiLibcPspSceAtracGetStreamDataInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceAtracGetStreamDataInfo(atracId: Int, writePointer: MutPtr, availableBytes: MutPtr, readOffset: MutPtr): Int =
    wasiLibcPspSceAtracGetStreamDataInfo(atracId, writePointer.rawAddress.toInt(), availableBytes.rawAddress.toInt(), readOffset.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracAddStreamData")
private external fun wasiLibcPspSceAtracAddStreamData(p0: Int, p1: Int): Int

public actual fun sceAtracAddStreamData(atracId: Int, bytesToAdd: UInt): Int =
    wasiLibcPspSceAtracAddStreamData(atracId, bytesToAdd.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetBitrate")
private external fun wasiLibcPspSceAtracGetBitrate(p0: Int, p1: Int): Int

public actual fun sceAtracGetBitrate(atracId: Int, outBitrate: MutPtr): Int =
    wasiLibcPspSceAtracGetBitrate(atracId, outBitrate.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracSetLoopNum")
private external fun wasiLibcPspSceAtracSetLoopNum(p0: Int, p1: Int): Int

public actual fun sceAtracSetLoopNum(atracId: Int, nloops: Int): Int =
    wasiLibcPspSceAtracSetLoopNum(atracId, nloops)

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracReleaseAtracID")
private external fun wasiLibcPspSceAtracReleaseAtracID(p0: Int): Int

public actual fun sceAtracReleaseAtracID(atracId: Int): Int =
    wasiLibcPspSceAtracReleaseAtracID(atracId)

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetNextSample")
private external fun wasiLibcPspSceAtracGetNextSample(p0: Int, p1: Int): Int

public actual fun sceAtracGetNextSample(atracId: Int, outN: MutPtr): Int =
    wasiLibcPspSceAtracGetNextSample(atracId, outN.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetMaxSample")
private external fun wasiLibcPspSceAtracGetMaxSample(p0: Int, p1: Int): Int

public actual fun sceAtracGetMaxSample(atracId: Int, outMax: MutPtr): Int =
    wasiLibcPspSceAtracGetMaxSample(atracId, outMax.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetBufferInfoForReseting")
private external fun wasiLibcPspSceAtracGetBufferInfoForReseting(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAtracGetBufferInfoForReseting(atracId: Int, uiSample: UInt, pbufferInfo: MutPtr): Int =
    wasiLibcPspSceAtracGetBufferInfoForReseting(atracId, uiSample.toInt(), pbufferInfo.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetChannel")
private external fun wasiLibcPspSceAtracGetChannel(p0: Int, p1: Int): Int

public actual fun sceAtracGetChannel(atracId: Int, puiChannel: MutPtr): Int =
    wasiLibcPspSceAtracGetChannel(atracId, puiChannel.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetInternalErrorInfo")
private external fun wasiLibcPspSceAtracGetInternalErrorInfo(p0: Int, p1: Int): Int

public actual fun sceAtracGetInternalErrorInfo(atracId: Int, piResult: MutPtr): Int =
    wasiLibcPspSceAtracGetInternalErrorInfo(atracId, piResult.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetLoopStatus")
private external fun wasiLibcPspSceAtracGetLoopStatus(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAtracGetLoopStatus(atracId: Int, piLoopNum: MutPtr, puiLoopStatus: MutPtr): Int =
    wasiLibcPspSceAtracGetLoopStatus(atracId, piLoopNum.rawAddress.toInt(), puiLoopStatus.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetNextDecodePosition")
private external fun wasiLibcPspSceAtracGetNextDecodePosition(p0: Int, p1: Int): Int

public actual fun sceAtracGetNextDecodePosition(atracId: Int, puiSamplePosition: MutPtr): Int =
    wasiLibcPspSceAtracGetNextDecodePosition(atracId, puiSamplePosition.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetSecondBufferInfo")
private external fun wasiLibcPspSceAtracGetSecondBufferInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAtracGetSecondBufferInfo(atracId: Int, puiPosition: MutPtr, puiDataByte: MutPtr): Int =
    wasiLibcPspSceAtracGetSecondBufferInfo(atracId, puiPosition.rawAddress.toInt(), puiDataByte.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracGetSoundSample")
private external fun wasiLibcPspSceAtracGetSoundSample(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceAtracGetSoundSample(atracId: Int, piEndSample: MutPtr, piLoopStartSample: MutPtr, piLoopEndSample: MutPtr): Int =
    wasiLibcPspSceAtracGetSoundSample(atracId, piEndSample.rawAddress.toInt(), piLoopStartSample.rawAddress.toInt(), piLoopEndSample.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracResetPlayPosition")
private external fun wasiLibcPspSceAtracResetPlayPosition(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceAtracResetPlayPosition(atracId: Int, uiSample: UInt, uiWriteByteFirstBuf: UInt, uiWriteByteSecondBuf: UInt): Int =
    wasiLibcPspSceAtracResetPlayPosition(atracId, uiSample.toInt(), uiWriteByteFirstBuf.toInt(), uiWriteByteSecondBuf.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracSetData")
private external fun wasiLibcPspSceAtracSetData(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAtracSetData(atracId: Int, pucBufferAddr: MutPtr, uiBufferByte: UInt): Int =
    wasiLibcPspSceAtracSetData(atracId, pucBufferAddr.rawAddress.toInt(), uiBufferByte.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracSetHalfwayBuffer")
private external fun wasiLibcPspSceAtracSetHalfwayBuffer(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceAtracSetHalfwayBuffer(atracId: Int, pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    wasiLibcPspSceAtracSetHalfwayBuffer(atracId, pucBufferAddr.rawAddress.toInt(), uiReadByte.toInt(), uiBufferByte.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracSetHalfwayBufferAndGetID")
private external fun wasiLibcPspSceAtracSetHalfwayBufferAndGetID(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAtracSetHalfwayBufferAndGetID(pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int =
    wasiLibcPspSceAtracSetHalfwayBufferAndGetID(pucBufferAddr.rawAddress.toInt(), uiReadByte.toInt(), uiBufferByte.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceAtracSetSecondBuffer")
private external fun wasiLibcPspSceAtracSetSecondBuffer(p0: Int, p1: Int, p2: Int): Int

public actual fun sceAtracSetSecondBuffer(atracId: Int, pucSecondBufferAddr: MutPtr, uiSecondBufferByte: UInt): Int =
    wasiLibcPspSceAtracSetSecondBuffer(atracId, pucSecondBufferAddr.rawAddress.toInt(), uiSecondBufferByte.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlSetSamplingCycle")
private external fun wasiLibcPspSceCtrlSetSamplingCycle(p0: Int): Int

public actual fun sceCtrlSetSamplingCycle(cycle: Int): Int =
    wasiLibcPspSceCtrlSetSamplingCycle(cycle)

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlGetSamplingCycle")
private external fun wasiLibcPspSceCtrlGetSamplingCycle(p0: Int): Int

public actual fun sceCtrlGetSamplingCycle(pcycle: MutPtr): Int =
    wasiLibcPspSceCtrlGetSamplingCycle(pcycle.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlSetSamplingMode")
private external fun wasiLibcPspSceCtrlSetSamplingMode(p0: Int): Int

public actual fun sceCtrlSetSamplingMode(mode: CtrlMode): Int =
    wasiLibcPspSceCtrlSetSamplingMode(mode.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlGetSamplingMode")
private external fun wasiLibcPspSceCtrlGetSamplingMode(p0: Int): Int

public actual fun sceCtrlGetSamplingMode(pmode: MutPtr): Int =
    wasiLibcPspSceCtrlGetSamplingMode(pmode.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlPeekBufferPositive")
private external fun wasiLibcPspSceCtrlPeekBufferPositive(p0: Int, p1: Int): Int

public actual fun sceCtrlPeekBufferPositive(padData: MutPtr, count: Int): Int =
    wasiLibcPspSceCtrlPeekBufferPositive(padData.rawAddress.toInt(), count)

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlPeekBufferNegative")
private external fun wasiLibcPspSceCtrlPeekBufferNegative(p0: Int, p1: Int): Int

public actual fun sceCtrlPeekBufferNegative(padData: MutPtr, count: Int): Int =
    wasiLibcPspSceCtrlPeekBufferNegative(padData.rawAddress.toInt(), count)

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlReadBufferPositive")
private external fun wasiLibcPspSceCtrlReadBufferPositive(p0: Int, p1: Int): Int

public actual fun sceCtrlReadBufferPositive(padData: MutPtr, count: Int): Int =
    wasiLibcPspSceCtrlReadBufferPositive(padData.rawAddress.toInt(), count)

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlReadBufferNegative")
private external fun wasiLibcPspSceCtrlReadBufferNegative(p0: Int, p1: Int): Int

public actual fun sceCtrlReadBufferNegative(padData: MutPtr, count: Int): Int =
    wasiLibcPspSceCtrlReadBufferNegative(padData.rawAddress.toInt(), count)

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlPeekLatch")
private external fun wasiLibcPspSceCtrlPeekLatch(p0: Int): Int

public actual fun sceCtrlPeekLatch(latchData: MutPtr): Int =
    wasiLibcPspSceCtrlPeekLatch(latchData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlReadLatch")
private external fun wasiLibcPspSceCtrlReadLatch(p0: Int): Int

public actual fun sceCtrlReadLatch(latchData: MutPtr): Int =
    wasiLibcPspSceCtrlReadLatch(latchData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlSetIdleCancelThreshold")
private external fun wasiLibcPspSceCtrlSetIdleCancelThreshold(p0: Int, p1: Int): Int

public actual fun sceCtrlSetIdleCancelThreshold(idlereset: Int, idleback: Int): Int =
    wasiLibcPspSceCtrlSetIdleCancelThreshold(idlereset, idleback)

@kotlin.wasm.WasmImport("libc", "libcPspSceCtrlGetIdleCancelThreshold")
private external fun wasiLibcPspSceCtrlGetIdleCancelThreshold(p0: Int, p1: Int): Int

public actual fun sceCtrlGetIdleCancelThreshold(idlereset: MutPtr, idleback: MutPtr): Int =
    wasiLibcPspSceCtrlGetIdleCancelThreshold(idlereset.rawAddress.toInt(), idleback.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplaySetMode")
private external fun wasiLibcPspSceDisplaySetMode(p0: Int, p1: Long, p2: Long): Int

public actual fun sceDisplaySetMode(mode: DisplayMode, width: Usize, height: Usize): UInt =
    wasiLibcPspSceDisplaySetMode(mode.toInt(), width.toLong(), height.toLong()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayGetMode")
private external fun wasiLibcPspSceDisplayGetMode(p0: Int, p1: Int, p2: Int): Int

public actual fun sceDisplayGetMode(pmode: MutPtr, pwidth: MutPtr, pheight: MutPtr): Int =
    wasiLibcPspSceDisplayGetMode(pmode.rawAddress.toInt(), pwidth.rawAddress.toInt(), pheight.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplaySetFrameBuf")
private external fun wasiLibcPspSceDisplaySetFrameBuf(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun sceDisplaySetFrameBuf(topAddr: ConstPtr, bufferWidth: Usize, pixelFormat: DisplayPixelFormat, sync: DisplaySetBufSync): UInt =
    wasiLibcPspSceDisplaySetFrameBuf(topAddr.rawAddress.toInt(), bufferWidth.toLong(), pixelFormat.toInt(), sync.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayGetFrameBuf")
private external fun wasiLibcPspSceDisplayGetFrameBuf(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceDisplayGetFrameBuf(topAddr: MutPtr, bufferWidth: MutPtr, pixelFormat: MutPtr, sync: DisplaySetBufSync): Int =
    wasiLibcPspSceDisplayGetFrameBuf(topAddr.rawAddress.toInt(), bufferWidth.rawAddress.toInt(), pixelFormat.rawAddress.toInt(), sync.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayGetVcount")
private external fun wasiLibcPspSceDisplayGetVcount(): Int

public actual fun sceDisplayGetVcount(): UInt =
    wasiLibcPspSceDisplayGetVcount().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayWaitVblank")
private external fun wasiLibcPspSceDisplayWaitVblank(): Int

public actual fun sceDisplayWaitVblank(): Int =
    wasiLibcPspSceDisplayWaitVblank()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayWaitVblankCB")
private external fun wasiLibcPspSceDisplayWaitVblankCB(): Int

public actual fun sceDisplayWaitVblankCB(): Int =
    wasiLibcPspSceDisplayWaitVblankCB()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayWaitVblankStart")
private external fun wasiLibcPspSceDisplayWaitVblankStart(): Int

public actual fun sceDisplayWaitVblankStart(): Int =
    wasiLibcPspSceDisplayWaitVblankStart()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayWaitVblankStartCB")
private external fun wasiLibcPspSceDisplayWaitVblankStartCB(): Int

public actual fun sceDisplayWaitVblankStartCB(): Int =
    wasiLibcPspSceDisplayWaitVblankStartCB()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayGetAccumulatedHcount")
private external fun wasiLibcPspSceDisplayGetAccumulatedHcount(): Int

public actual fun sceDisplayGetAccumulatedHcount(): Int =
    wasiLibcPspSceDisplayGetAccumulatedHcount()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayGetCurrentHcount")
private external fun wasiLibcPspSceDisplayGetCurrentHcount(): Int

public actual fun sceDisplayGetCurrentHcount(): Int =
    wasiLibcPspSceDisplayGetCurrentHcount()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayGetFramePerSec")
private external fun wasiLibcPspSceDisplayGetFramePerSec(): Float

public actual fun sceDisplayGetFramePerSec(): Float =
    wasiLibcPspSceDisplayGetFramePerSec()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayIsForeground")
private external fun wasiLibcPspSceDisplayIsForeground(): Int

public actual fun sceDisplayIsForeground(): Int =
    wasiLibcPspSceDisplayIsForeground()

@kotlin.wasm.WasmImport("libc", "libcPspSceDisplayIsVblank")
private external fun wasiLibcPspSceDisplayIsVblank(): Int

public actual fun sceDisplayIsVblank(): Int =
    wasiLibcPspSceDisplayIsVblank()

@kotlin.wasm.WasmImport("libc", "libcPspSceGeEdramGetSize")
private external fun wasiLibcPspSceGeEdramGetSize(): Int

public actual fun sceGeEdramGetSize(): UInt =
    wasiLibcPspSceGeEdramGetSize().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceGeEdramGetAddr")
private external fun wasiLibcPspSceGeEdramGetAddr(): Int

public actual fun sceGeEdramGetAddr(): MutPtr =
    MutPtr(wasiLibcPspSceGeEdramGetAddr().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeEdramSetAddrTranslation")
private external fun wasiLibcPspSceGeEdramSetAddrTranslation(p0: Int): Int

public actual fun sceGeEdramSetAddrTranslation(width: Int): Int =
    wasiLibcPspSceGeEdramSetAddrTranslation(width)

@kotlin.wasm.WasmImport("libc", "libcPspSceGeGetCmd")
private external fun wasiLibcPspSceGeGetCmd(p0: Int): Int

public actual fun sceGeGetCmd(cmd: Int): UInt =
    wasiLibcPspSceGeGetCmd(cmd).toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceGeGetMtx")
private external fun wasiLibcPspSceGeGetMtx(p0: Int, p1: Int): Int

public actual fun sceGeGetMtx(type: GeMatrixType, matrix: MutPtr): Int =
    wasiLibcPspSceGeGetMtx(type.toInt(), matrix.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeGetStack")
private external fun wasiLibcPspSceGeGetStack(p0: Int, p1: Int): Int

public actual fun sceGeGetStack(stackId: Int, stack: MutPtr): Int =
    wasiLibcPspSceGeGetStack(stackId, stack.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeSaveContext")
private external fun wasiLibcPspSceGeSaveContext(p0: Int): Int

public actual fun sceGeSaveContext(context: MutPtr): Int =
    wasiLibcPspSceGeSaveContext(context.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeRestoreContext")
private external fun wasiLibcPspSceGeRestoreContext(p0: Int): Int

public actual fun sceGeRestoreContext(context: ConstPtr): Int =
    wasiLibcPspSceGeRestoreContext(context.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeListEnQueue")
private external fun wasiLibcPspSceGeListEnQueue(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceGeListEnQueue(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    wasiLibcPspSceGeListEnQueue(list.rawAddress.toInt(), stall.rawAddress.toInt(), cbid, arg.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeListEnQueueHead")
private external fun wasiLibcPspSceGeListEnQueueHead(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceGeListEnQueueHead(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int =
    wasiLibcPspSceGeListEnQueueHead(list.rawAddress.toInt(), stall.rawAddress.toInt(), cbid, arg.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeListDeQueue")
private external fun wasiLibcPspSceGeListDeQueue(p0: Int): Int

public actual fun sceGeListDeQueue(qid: Int): Int =
    wasiLibcPspSceGeListDeQueue(qid)

@kotlin.wasm.WasmImport("libc", "libcPspSceGeListUpdateStallAddr")
private external fun wasiLibcPspSceGeListUpdateStallAddr(p0: Int, p1: Int): Int

public actual fun sceGeListUpdateStallAddr(qid: Int, stall: MutPtr): Int =
    wasiLibcPspSceGeListUpdateStallAddr(qid, stall.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeListSync")
private external fun wasiLibcPspSceGeListSync(p0: Int, p1: Int): Int

public actual fun sceGeListSync(qid: Int, syncType: Int): GeListState =
    GeListState.fromValue(wasiLibcPspSceGeListSync(qid, syncType))

@kotlin.wasm.WasmImport("libc", "libcPspSceGeDrawSync")
private external fun wasiLibcPspSceGeDrawSync(p0: Int): Int

public actual fun sceGeDrawSync(syncType: Int): GeListState =
    GeListState.fromValue(wasiLibcPspSceGeDrawSync(syncType))

@kotlin.wasm.WasmImport("libc", "libcPspSceGeBreak")
private external fun wasiLibcPspSceGeBreak(p0: Int, p1: Int): Int

public actual fun sceGeBreak(mode: Int, pParam: MutPtr): Int =
    wasiLibcPspSceGeBreak(mode, pParam.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeContinue")
private external fun wasiLibcPspSceGeContinue(): Int

public actual fun sceGeContinue(): Int =
    wasiLibcPspSceGeContinue()

@kotlin.wasm.WasmImport("libc", "libcPspSceGeSetCallback")
private external fun wasiLibcPspSceGeSetCallback(p0: Int): Int

public actual fun sceGeSetCallback(cb: MutPtr): Int =
    wasiLibcPspSceGeSetCallback(cb.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGeUnsetCallback")
private external fun wasiLibcPspSceGeUnsetCallback(p0: Int): Int

public actual fun sceGeUnsetCallback(cbid: Int): Int =
    wasiLibcPspSceGeUnsetCallback(cbid)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelExitGame")
private external fun wasiLibcPspSceKernelExitGame()

public actual fun sceKernelExitGame() {
    wasiLibcPspSceKernelExitGame()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelRegisterExitCallback")
private external fun wasiLibcPspSceKernelRegisterExitCallback(p0: Int): Int

public actual fun sceKernelRegisterExitCallback(id: SceUid): Int =
    wasiLibcPspSceKernelRegisterExitCallback(id.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLoadExec")
private external fun wasiLibcPspSceKernelLoadExec(p0: Int, p1: Int): Int

public actual fun sceKernelLoadExec(file: ConstPtr, param: MutPtr): Int =
    wasiLibcPspSceKernelLoadExec(file.rawAddress.toInt(), param.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelAllocPartitionMemory")
private external fun wasiLibcPspSceKernelAllocPartitionMemory(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelAllocPartitionMemory(partition: SceSysMemPartitionId, name: ConstPtr, type: SceSysMemBlockTypes, size: UInt, addr: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelAllocPartitionMemory(partition.toInt(), name.rawAddress.toInt(), type.toInt(), size.toInt(), addr.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetBlockHeadAddr")
private external fun wasiLibcPspSceKernelGetBlockHeadAddr(p0: Int): Int

public actual fun sceKernelGetBlockHeadAddr(blockid: SceUid): MutPtr =
    MutPtr(wasiLibcPspSceKernelGetBlockHeadAddr(blockid.value).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelFreePartitionMemory")
private external fun wasiLibcPspSceKernelFreePartitionMemory(p0: Int): Int

public actual fun sceKernelFreePartitionMemory(blockid: SceUid): Int =
    wasiLibcPspSceKernelFreePartitionMemory(blockid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTotalFreeMemSize")
private external fun wasiLibcPspSceKernelTotalFreeMemSize(): Long

public actual fun sceKernelTotalFreeMemSize(): Usize =
    wasiLibcPspSceKernelTotalFreeMemSize().toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelMaxFreeMemSize")
private external fun wasiLibcPspSceKernelMaxFreeMemSize(): Long

public actual fun sceKernelMaxFreeMemSize(): Usize =
    wasiLibcPspSceKernelMaxFreeMemSize().toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDevkitVersion")
private external fun wasiLibcPspSceKernelDevkitVersion(): Int

public actual fun sceKernelDevkitVersion(): UInt =
    wasiLibcPspSceKernelDevkitVersion().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetCompiledSdkVersion")
private external fun wasiLibcPspSceKernelSetCompiledSdkVersion(p0: Int): Int

public actual fun sceKernelSetCompiledSdkVersion(version: UInt): Int =
    wasiLibcPspSceKernelSetCompiledSdkVersion(version.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetCompiledSdkVersion")
private external fun wasiLibcPspSceKernelGetCompiledSdkVersion(): Int

public actual fun sceKernelGetCompiledSdkVersion(): UInt =
    wasiLibcPspSceKernelGetCompiledSdkVersion().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLibcTime")
private external fun wasiLibcPspSceKernelLibcTime(p0: Int): Int

public actual fun sceKernelLibcTime(t: MutPtr): Int =
    wasiLibcPspSceKernelLibcTime(t.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLibcClock")
private external fun wasiLibcPspSceKernelLibcClock(): Int

public actual fun sceKernelLibcClock(): UInt =
    wasiLibcPspSceKernelLibcClock().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLibcGettimeofday")
private external fun wasiLibcPspSceKernelLibcGettimeofday(p0: Int, p1: Int): Int

public actual fun sceKernelLibcGettimeofday(tp: MutPtr, tzp: MutPtr): Int =
    wasiLibcPspSceKernelLibcGettimeofday(tp.rawAddress.toInt(), tzp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDcacheWritebackAll")
private external fun wasiLibcPspSceKernelDcacheWritebackAll()

public actual fun sceKernelDcacheWritebackAll() {
    wasiLibcPspSceKernelDcacheWritebackAll()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDcacheWritebackInvalidateAll")
private external fun wasiLibcPspSceKernelDcacheWritebackInvalidateAll()

public actual fun sceKernelDcacheWritebackInvalidateAll() {
    wasiLibcPspSceKernelDcacheWritebackInvalidateAll()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDcacheWritebackRange")
private external fun wasiLibcPspSceKernelDcacheWritebackRange(p0: Int, p1: Int)

public actual fun sceKernelDcacheWritebackRange(p: ConstPtr, size: UInt) {
    wasiLibcPspSceKernelDcacheWritebackRange(p.rawAddress.toInt(), size.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDcacheWritebackInvalidateRange")
private external fun wasiLibcPspSceKernelDcacheWritebackInvalidateRange(p0: Int, p1: Int)

public actual fun sceKernelDcacheWritebackInvalidateRange(p: ConstPtr, size: UInt) {
    wasiLibcPspSceKernelDcacheWritebackInvalidateRange(p.rawAddress.toInt(), size.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDcacheInvalidateRange")
private external fun wasiLibcPspSceKernelDcacheInvalidateRange(p0: Int, p1: Int)

public actual fun sceKernelDcacheInvalidateRange(p: ConstPtr, size: UInt) {
    wasiLibcPspSceKernelDcacheInvalidateRange(p.rawAddress.toInt(), size.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelIcacheInvalidateAll")
private external fun wasiLibcPspSceKernelIcacheInvalidateAll()

public actual fun sceKernelIcacheInvalidateAll() {
    wasiLibcPspSceKernelIcacheInvalidateAll()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelIcacheInvalidateRange")
private external fun wasiLibcPspSceKernelIcacheInvalidateRange(p0: Int, p1: Int)

public actual fun sceKernelIcacheInvalidateRange(p: ConstPtr, size: UInt) {
    wasiLibcPspSceKernelIcacheInvalidateRange(p.rawAddress.toInt(), size.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsMt19937Init")
private external fun wasiLibcPspSceKernelUtilsMt19937Init(p0: Int, p1: Int): Int

public actual fun sceKernelUtilsMt19937Init(ctx: MutPtr, seed: UInt): Int =
    wasiLibcPspSceKernelUtilsMt19937Init(ctx.rawAddress.toInt(), seed.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsMt19937UInt")
private external fun wasiLibcPspSceKernelUtilsMt19937UInt(p0: Int): Int

public actual fun sceKernelUtilsMt19937UInt(ctx: MutPtr): UInt =
    wasiLibcPspSceKernelUtilsMt19937UInt(ctx.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsMd5Digest")
private external fun wasiLibcPspSceKernelUtilsMd5Digest(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelUtilsMd5Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    wasiLibcPspSceKernelUtilsMd5Digest(data.rawAddress.toInt(), size.toInt(), digest.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsMd5BlockInit")
private external fun wasiLibcPspSceKernelUtilsMd5BlockInit(p0: Int): Int

public actual fun sceKernelUtilsMd5BlockInit(ctx: MutPtr): Int =
    wasiLibcPspSceKernelUtilsMd5BlockInit(ctx.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsMd5BlockUpdate")
private external fun wasiLibcPspSceKernelUtilsMd5BlockUpdate(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelUtilsMd5BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    wasiLibcPspSceKernelUtilsMd5BlockUpdate(ctx.rawAddress.toInt(), data.rawAddress.toInt(), size.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsMd5BlockResult")
private external fun wasiLibcPspSceKernelUtilsMd5BlockResult(p0: Int, p1: Int): Int

public actual fun sceKernelUtilsMd5BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    wasiLibcPspSceKernelUtilsMd5BlockResult(ctx.rawAddress.toInt(), digest.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsSha1Digest")
private external fun wasiLibcPspSceKernelUtilsSha1Digest(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelUtilsSha1Digest(data: MutPtr, size: UInt, digest: MutPtr): Int =
    wasiLibcPspSceKernelUtilsSha1Digest(data.rawAddress.toInt(), size.toInt(), digest.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsSha1BlockInit")
private external fun wasiLibcPspSceKernelUtilsSha1BlockInit(p0: Int): Int

public actual fun sceKernelUtilsSha1BlockInit(ctx: MutPtr): Int =
    wasiLibcPspSceKernelUtilsSha1BlockInit(ctx.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsSha1BlockUpdate")
private external fun wasiLibcPspSceKernelUtilsSha1BlockUpdate(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelUtilsSha1BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int =
    wasiLibcPspSceKernelUtilsSha1BlockUpdate(ctx.rawAddress.toInt(), data.rawAddress.toInt(), size.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUtilsSha1BlockResult")
private external fun wasiLibcPspSceKernelUtilsSha1BlockResult(p0: Int, p1: Int): Int

public actual fun sceKernelUtilsSha1BlockResult(ctx: MutPtr, digest: MutPtr): Int =
    wasiLibcPspSceKernelUtilsSha1BlockResult(ctx.rawAddress.toInt(), digest.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelRegisterSubIntrHandler")
private external fun wasiLibcPspSceKernelRegisterSubIntrHandler(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelRegisterSubIntrHandler(intNo: Int, no: Int, handler: MutPtr, arg: MutPtr): Int =
    wasiLibcPspSceKernelRegisterSubIntrHandler(intNo, no, handler.rawAddress.toInt(), arg.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReleaseSubIntrHandler")
private external fun wasiLibcPspSceKernelReleaseSubIntrHandler(p0: Int, p1: Int): Int

public actual fun sceKernelReleaseSubIntrHandler(intNo: Int, no: Int): Int =
    wasiLibcPspSceKernelReleaseSubIntrHandler(intNo, no)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelEnableSubIntr")
private external fun wasiLibcPspSceKernelEnableSubIntr(p0: Int, p1: Int): Int

public actual fun sceKernelEnableSubIntr(intNo: Int, no: Int): Int =
    wasiLibcPspSceKernelEnableSubIntr(intNo, no)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDisableSubIntr")
private external fun wasiLibcPspSceKernelDisableSubIntr(p0: Int, p1: Int): Int

public actual fun sceKernelDisableSubIntr(intNo: Int, no: Int): Int =
    wasiLibcPspSceKernelDisableSubIntr(intNo, no)

@kotlin.wasm.WasmImport("libc", "libcPspQueryIntrHandlerInfo")
private external fun wasiLibcPspQueryIntrHandlerInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun queryIntrHandlerInfo(intrCode: SceUid, subIntrCode: SceUid, data: MutPtr): Int =
    wasiLibcPspQueryIntrHandlerInfo(intrCode.value, subIntrCode.value, data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCpuSuspendIntr")
private external fun wasiLibcPspSceKernelCpuSuspendIntr(): Int

public actual fun sceKernelCpuSuspendIntr(): UInt =
    wasiLibcPspSceKernelCpuSuspendIntr().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCpuResumeIntr")
private external fun wasiLibcPspSceKernelCpuResumeIntr(p0: Int)

public actual fun sceKernelCpuResumeIntr(flags: UInt) {
    wasiLibcPspSceKernelCpuResumeIntr(flags.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCpuResumeIntrWithSync")
private external fun wasiLibcPspSceKernelCpuResumeIntrWithSync(p0: Int)

public actual fun sceKernelCpuResumeIntrWithSync(flags: UInt) {
    wasiLibcPspSceKernelCpuResumeIntrWithSync(flags.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelIsCpuIntrSuspended")
private external fun wasiLibcPspSceKernelIsCpuIntrSuspended(p0: Int): Int

public actual fun sceKernelIsCpuIntrSuspended(flags: UInt): Int =
    wasiLibcPspSceKernelIsCpuIntrSuspended(flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelIsCpuIntrEnable")
private external fun wasiLibcPspSceKernelIsCpuIntrEnable(): Int

public actual fun sceKernelIsCpuIntrEnable(): Int =
    wasiLibcPspSceKernelIsCpuIntrEnable()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLoadModule")
private external fun wasiLibcPspSceKernelLoadModule(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelLoadModule(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelLoadModule(path.rawAddress.toInt(), flags, option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLoadModuleMs")
private external fun wasiLibcPspSceKernelLoadModuleMs(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelLoadModuleMs(path: ConstPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelLoadModuleMs(path.rawAddress.toInt(), flags, option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLoadModuleByID")
private external fun wasiLibcPspSceKernelLoadModuleByID(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelLoadModuleByID(fid: SceUid, flags: Int, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelLoadModuleByID(fid.value, flags, option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelLoadModuleBufferUsbWlan")
private external fun wasiLibcPspSceKernelLoadModuleBufferUsbWlan(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelLoadModuleBufferUsbWlan(bufSize: Usize, buf: MutPtr, flags: Int, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelLoadModuleBufferUsbWlan(bufSize.toLong(), buf.rawAddress.toInt(), flags, option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStartModule")
private external fun wasiLibcPspSceKernelStartModule(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelStartModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    wasiLibcPspSceKernelStartModule(modId.value, argSize.toLong(), argp.rawAddress.toInt(), status.rawAddress.toInt(), option.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStopModule")
private external fun wasiLibcPspSceKernelStopModule(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelStopModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    wasiLibcPspSceKernelStopModule(modId.value, argSize.toLong(), argp.rawAddress.toInt(), status.rawAddress.toInt(), option.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUnloadModule")
private external fun wasiLibcPspSceKernelUnloadModule(p0: Int): Int

public actual fun sceKernelUnloadModule(modId: SceUid): Int =
    wasiLibcPspSceKernelUnloadModule(modId.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSelfStopUnloadModule")
private external fun wasiLibcPspSceKernelSelfStopUnloadModule(p0: Int, p1: Long, p2: Int): Int

public actual fun sceKernelSelfStopUnloadModule(unknown: Int, argSize: Usize, argp: MutPtr): Int =
    wasiLibcPspSceKernelSelfStopUnloadModule(unknown, argSize.toLong(), argp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStopUnloadSelfModule")
private external fun wasiLibcPspSceKernelStopUnloadSelfModule(p0: Long, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelStopUnloadSelfModule(argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int =
    wasiLibcPspSceKernelStopUnloadSelfModule(argSize.toLong(), argp.rawAddress.toInt(), status.rawAddress.toInt(), option.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelQueryModuleInfo")
private external fun wasiLibcPspSceKernelQueryModuleInfo(p0: Int, p1: Int): Int

public actual fun sceKernelQueryModuleInfo(modId: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelQueryModuleInfo(modId.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetModuleIdList")
private external fun wasiLibcPspSceKernelGetModuleIdList(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelGetModuleIdList(readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    wasiLibcPspSceKernelGetModuleIdList(readBuf.rawAddress.toInt(), readBufSize, idCount.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelVolatileMemLock")
private external fun wasiLibcPspSceKernelVolatileMemLock(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelVolatileMemLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    wasiLibcPspSceKernelVolatileMemLock(unk, ptr.rawAddress.toInt(), size.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelVolatileMemTryLock")
private external fun wasiLibcPspSceKernelVolatileMemTryLock(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelVolatileMemTryLock(unk: Int, ptr: MutPtr, size: MutPtr): Int =
    wasiLibcPspSceKernelVolatileMemTryLock(unk, ptr.rawAddress.toInt(), size.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelVolatileMemUnlock")
private external fun wasiLibcPspSceKernelVolatileMemUnlock(p0: Int): Int

public actual fun sceKernelVolatileMemUnlock(unk: Int): Int =
    wasiLibcPspSceKernelVolatileMemUnlock(unk)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStdin")
private external fun wasiLibcPspSceKernelStdin(): Int

public actual fun sceKernelStdin(): SceUid =
    SceUid(wasiLibcPspSceKernelStdin())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStdout")
private external fun wasiLibcPspSceKernelStdout(): Int

public actual fun sceKernelStdout(): SceUid =
    SceUid(wasiLibcPspSceKernelStdout())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStderr")
private external fun wasiLibcPspSceKernelStderr(): Int

public actual fun sceKernelStderr(): SceUid =
    SceUid(wasiLibcPspSceKernelStderr())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetThreadmanIdType")
private external fun wasiLibcPspSceKernelGetThreadmanIdType(p0: Int): Int

public actual fun sceKernelGetThreadmanIdType(uid: SceUid): SceKernelIdListType =
    SceKernelIdListType.fromValue(wasiLibcPspSceKernelGetThreadmanIdType(uid.value).toUInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateThread")
private external fun wasiLibcPspSceKernelCreateThread(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceKernelCreateThread(name: ConstPtr, entry: CFnPtr, initPriority: Int, stackSize: Int, attr: Int, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateThread(name.rawAddress.toInt(), entry.rawAddress.toInt(), initPriority, stackSize, attr, option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteThread")
private external fun wasiLibcPspSceKernelDeleteThread(p0: Int): Int

public actual fun sceKernelDeleteThread(thid: SceUid): Int =
    wasiLibcPspSceKernelDeleteThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStartThread")
private external fun wasiLibcPspSceKernelStartThread(p0: Int, p1: Long, p2: Int): Int

public actual fun sceKernelStartThread(id: SceUid, argLen: Usize, argP: MutPtr): Int =
    wasiLibcPspSceKernelStartThread(id.value, argLen.toLong(), argP.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelExitThread")
private external fun wasiLibcPspSceKernelExitThread(p0: Int): Int

public actual fun sceKernelExitThread(status: Int): Int =
    wasiLibcPspSceKernelExitThread(status)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelExitDeleteThread")
private external fun wasiLibcPspSceKernelExitDeleteThread(p0: Int): Int

public actual fun sceKernelExitDeleteThread(status: Int): Int =
    wasiLibcPspSceKernelExitDeleteThread(status)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTerminateThread")
private external fun wasiLibcPspSceKernelTerminateThread(p0: Int): Int

public actual fun sceKernelTerminateThread(thid: SceUid): Int =
    wasiLibcPspSceKernelTerminateThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTerminateDeleteThread")
private external fun wasiLibcPspSceKernelTerminateDeleteThread(p0: Int): Int

public actual fun sceKernelTerminateDeleteThread(thid: SceUid): Int =
    wasiLibcPspSceKernelTerminateDeleteThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSuspendDispatchThread")
private external fun wasiLibcPspSceKernelSuspendDispatchThread(): Int

public actual fun sceKernelSuspendDispatchThread(): Int =
    wasiLibcPspSceKernelSuspendDispatchThread()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelResumeDispatchThread")
private external fun wasiLibcPspSceKernelResumeDispatchThread(p0: Int): Int

public actual fun sceKernelResumeDispatchThread(state: Int): Int =
    wasiLibcPspSceKernelResumeDispatchThread(state)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSleepThread")
private external fun wasiLibcPspSceKernelSleepThread(): Int

public actual fun sceKernelSleepThread(): Int =
    wasiLibcPspSceKernelSleepThread()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSleepThreadCB")
private external fun wasiLibcPspSceKernelSleepThreadCB(): Int

public actual fun sceKernelSleepThreadCB(): Int =
    wasiLibcPspSceKernelSleepThreadCB()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWakeupThread")
private external fun wasiLibcPspSceKernelWakeupThread(p0: Int): Int

public actual fun sceKernelWakeupThread(thid: SceUid): Int =
    wasiLibcPspSceKernelWakeupThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelWakeupThread")
private external fun wasiLibcPspSceKernelCancelWakeupThread(p0: Int): Int

public actual fun sceKernelCancelWakeupThread(thid: SceUid): Int =
    wasiLibcPspSceKernelCancelWakeupThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSuspendThread")
private external fun wasiLibcPspSceKernelSuspendThread(p0: Int): Int

public actual fun sceKernelSuspendThread(thid: SceUid): Int =
    wasiLibcPspSceKernelSuspendThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelResumeThread")
private external fun wasiLibcPspSceKernelResumeThread(p0: Int): Int

public actual fun sceKernelResumeThread(thid: SceUid): Int =
    wasiLibcPspSceKernelResumeThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWaitThreadEnd")
private external fun wasiLibcPspSceKernelWaitThreadEnd(p0: Int, p1: Int): Int

public actual fun sceKernelWaitThreadEnd(thid: SceUid, timeout: MutPtr): Int =
    wasiLibcPspSceKernelWaitThreadEnd(thid.value, timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWaitThreadEndCB")
private external fun wasiLibcPspSceKernelWaitThreadEndCB(p0: Int, p1: Int): Int

public actual fun sceKernelWaitThreadEndCB(thid: SceUid, timeout: MutPtr): Int =
    wasiLibcPspSceKernelWaitThreadEndCB(thid.value, timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDelayThread")
private external fun wasiLibcPspSceKernelDelayThread(p0: Int): Int

public actual fun sceKernelDelayThread(delay: UInt): Int =
    wasiLibcPspSceKernelDelayThread(delay.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDelayThreadCB")
private external fun wasiLibcPspSceKernelDelayThreadCB(p0: Int): Int

public actual fun sceKernelDelayThreadCB(delay: UInt): Int =
    wasiLibcPspSceKernelDelayThreadCB(delay.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDelaySysClockThread")
private external fun wasiLibcPspSceKernelDelaySysClockThread(p0: Int): Int

public actual fun sceKernelDelaySysClockThread(delay: MutPtr): Int =
    wasiLibcPspSceKernelDelaySysClockThread(delay.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDelaySysClockThreadCB")
private external fun wasiLibcPspSceKernelDelaySysClockThreadCB(p0: Int): Int

public actual fun sceKernelDelaySysClockThreadCB(delay: MutPtr): Int =
    wasiLibcPspSceKernelDelaySysClockThreadCB(delay.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelChangeCurrentThreadAttr")
private external fun wasiLibcPspSceKernelChangeCurrentThreadAttr(p0: Int, p1: Int): Int

public actual fun sceKernelChangeCurrentThreadAttr(unknown: Int, attr: Int): Int =
    wasiLibcPspSceKernelChangeCurrentThreadAttr(unknown, attr)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelChangeThreadPriority")
private external fun wasiLibcPspSceKernelChangeThreadPriority(p0: Int, p1: Int): Int

public actual fun sceKernelChangeThreadPriority(thid: SceUid, priority: Int): Int =
    wasiLibcPspSceKernelChangeThreadPriority(thid.value, priority)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelRotateThreadReadyQueue")
private external fun wasiLibcPspSceKernelRotateThreadReadyQueue(p0: Int): Int

public actual fun sceKernelRotateThreadReadyQueue(priority: Int): Int =
    wasiLibcPspSceKernelRotateThreadReadyQueue(priority)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReleaseWaitThread")
private external fun wasiLibcPspSceKernelReleaseWaitThread(p0: Int): Int

public actual fun sceKernelReleaseWaitThread(thid: SceUid): Int =
    wasiLibcPspSceKernelReleaseWaitThread(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetThreadId")
private external fun wasiLibcPspSceKernelGetThreadId(): Int

public actual fun sceKernelGetThreadId(): Int =
    wasiLibcPspSceKernelGetThreadId()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetThreadCurrentPriority")
private external fun wasiLibcPspSceKernelGetThreadCurrentPriority(): Int

public actual fun sceKernelGetThreadCurrentPriority(): Int =
    wasiLibcPspSceKernelGetThreadCurrentPriority()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetThreadExitStatus")
private external fun wasiLibcPspSceKernelGetThreadExitStatus(p0: Int): Int

public actual fun sceKernelGetThreadExitStatus(thid: SceUid): Int =
    wasiLibcPspSceKernelGetThreadExitStatus(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCheckThreadStack")
private external fun wasiLibcPspSceKernelCheckThreadStack(): Int

public actual fun sceKernelCheckThreadStack(): Int =
    wasiLibcPspSceKernelCheckThreadStack()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetThreadStackFreeSize")
private external fun wasiLibcPspSceKernelGetThreadStackFreeSize(p0: Int): Int

public actual fun sceKernelGetThreadStackFreeSize(thid: SceUid): Int =
    wasiLibcPspSceKernelGetThreadStackFreeSize(thid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferThreadStatus")
private external fun wasiLibcPspSceKernelReferThreadStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferThreadStatus(thid: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferThreadStatus(thid.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferThreadRunStatus")
private external fun wasiLibcPspSceKernelReferThreadRunStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferThreadRunStatus(thid: SceUid, status: MutPtr): Int =
    wasiLibcPspSceKernelReferThreadRunStatus(thid.value, status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateSema")
private external fun wasiLibcPspSceKernelCreateSema(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelCreateSema(name: ConstPtr, attr: UInt, initVal: Int, maxVal: Int, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateSema(name.rawAddress.toInt(), attr.toInt(), initVal, maxVal, option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteSema")
private external fun wasiLibcPspSceKernelDeleteSema(p0: Int): Int

public actual fun sceKernelDeleteSema(semaId: SceUid): Int =
    wasiLibcPspSceKernelDeleteSema(semaId.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSignalSema")
private external fun wasiLibcPspSceKernelSignalSema(p0: Int, p1: Int): Int

public actual fun sceKernelSignalSema(semaId: SceUid, signal: Int): Int =
    wasiLibcPspSceKernelSignalSema(semaId.value, signal)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWaitSema")
private external fun wasiLibcPspSceKernelWaitSema(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelWaitSema(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    wasiLibcPspSceKernelWaitSema(semaId.value, signal, timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWaitSemaCB")
private external fun wasiLibcPspSceKernelWaitSemaCB(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelWaitSemaCB(semaId: SceUid, signal: Int, timeout: MutPtr): Int =
    wasiLibcPspSceKernelWaitSemaCB(semaId.value, signal, timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelPollSema")
private external fun wasiLibcPspSceKernelPollSema(p0: Int, p1: Int): Int

public actual fun sceKernelPollSema(semaId: SceUid, signal: Int): Int =
    wasiLibcPspSceKernelPollSema(semaId.value, signal)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferSemaStatus")
private external fun wasiLibcPspSceKernelReferSemaStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferSemaStatus(semaId: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferSemaStatus(semaId.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateEventFlag")
private external fun wasiLibcPspSceKernelCreateEventFlag(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelCreateEventFlag(name: ConstPtr, attr: Int, bits: Int, opt: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateEventFlag(name.rawAddress.toInt(), attr, bits, opt.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetEventFlag")
private external fun wasiLibcPspSceKernelSetEventFlag(p0: Int, p1: Int): Int

public actual fun sceKernelSetEventFlag(evId: SceUid, bits: UInt): Int =
    wasiLibcPspSceKernelSetEventFlag(evId.value, bits.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelClearEventFlag")
private external fun wasiLibcPspSceKernelClearEventFlag(p0: Int, p1: Int): Int

public actual fun sceKernelClearEventFlag(evId: SceUid, bits: UInt): Int =
    wasiLibcPspSceKernelClearEventFlag(evId.value, bits.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelPollEventFlag")
private external fun wasiLibcPspSceKernelPollEventFlag(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelPollEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr): Int =
    wasiLibcPspSceKernelPollEventFlag(evId.value, bits.toInt(), wait, outBits.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWaitEventFlag")
private external fun wasiLibcPspSceKernelWaitEventFlag(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelWaitEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelWaitEventFlag(evId.value, bits.toInt(), wait, outBits.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelWaitEventFlagCB")
private external fun wasiLibcPspSceKernelWaitEventFlagCB(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelWaitEventFlagCB(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelWaitEventFlagCB(evId.value, bits.toInt(), wait, outBits.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteEventFlag")
private external fun wasiLibcPspSceKernelDeleteEventFlag(p0: Int): Int

public actual fun sceKernelDeleteEventFlag(evId: SceUid): Int =
    wasiLibcPspSceKernelDeleteEventFlag(evId.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferEventFlagStatus")
private external fun wasiLibcPspSceKernelReferEventFlagStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferEventFlagStatus(event: SceUid, status: MutPtr): Int =
    wasiLibcPspSceKernelReferEventFlagStatus(event.value, status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateMbx")
private external fun wasiLibcPspSceKernelCreateMbx(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelCreateMbx(name: ConstPtr, attr: UInt, option: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateMbx(name.rawAddress.toInt(), attr.toInt(), option.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteMbx")
private external fun wasiLibcPspSceKernelDeleteMbx(p0: Int): Int

public actual fun sceKernelDeleteMbx(mbxId: SceUid): Int =
    wasiLibcPspSceKernelDeleteMbx(mbxId.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSendMbx")
private external fun wasiLibcPspSceKernelSendMbx(p0: Int, p1: Int): Int

public actual fun sceKernelSendMbx(mbxId: SceUid, message: MutPtr): Int =
    wasiLibcPspSceKernelSendMbx(mbxId.value, message.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReceiveMbx")
private external fun wasiLibcPspSceKernelReceiveMbx(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelReceiveMbx(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelReceiveMbx(mbxId.value, message.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReceiveMbxCB")
private external fun wasiLibcPspSceKernelReceiveMbxCB(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelReceiveMbxCB(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelReceiveMbxCB(mbxId.value, message.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelPollMbx")
private external fun wasiLibcPspSceKernelPollMbx(p0: Int, p1: Int): Int

public actual fun sceKernelPollMbx(mbxId: SceUid, pmessage: MutPtr): Int =
    wasiLibcPspSceKernelPollMbx(mbxId.value, pmessage.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelReceiveMbx")
private external fun wasiLibcPspSceKernelCancelReceiveMbx(p0: Int, p1: Int): Int

public actual fun sceKernelCancelReceiveMbx(mbxId: SceUid, num: MutPtr): Int =
    wasiLibcPspSceKernelCancelReceiveMbx(mbxId.value, num.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferMbxStatus")
private external fun wasiLibcPspSceKernelReferMbxStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferMbxStatus(mbxId: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferMbxStatus(mbxId.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetAlarm")
private external fun wasiLibcPspSceKernelSetAlarm(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelSetAlarm(clock: UInt, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelSetAlarm(clock.toInt(), handler.rawAddress.toInt(), common.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetSysClockAlarm")
private external fun wasiLibcPspSceKernelSetSysClockAlarm(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelSetSysClockAlarm(clock: MutPtr, handler: MutPtr, common: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelSetSysClockAlarm(clock.rawAddress.toInt(), handler.rawAddress.toInt(), common.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelAlarm")
private external fun wasiLibcPspSceKernelCancelAlarm(p0: Int): Int

public actual fun sceKernelCancelAlarm(alarmId: SceUid): Int =
    wasiLibcPspSceKernelCancelAlarm(alarmId.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferAlarmStatus")
private external fun wasiLibcPspSceKernelReferAlarmStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferAlarmStatus(alarmId: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferAlarmStatus(alarmId.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateCallback")
private external fun wasiLibcPspSceKernelCreateCallback(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelCreateCallback(name: ConstPtr, func: CFnPtr, arg: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateCallback(name.rawAddress.toInt(), func.rawAddress.toInt(), arg.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferCallbackStatus")
private external fun wasiLibcPspSceKernelReferCallbackStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferCallbackStatus(cb: SceUid, status: MutPtr): Int =
    wasiLibcPspSceKernelReferCallbackStatus(cb.value, status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteCallback")
private external fun wasiLibcPspSceKernelDeleteCallback(p0: Int): Int

public actual fun sceKernelDeleteCallback(cb: SceUid): Int =
    wasiLibcPspSceKernelDeleteCallback(cb.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelNotifyCallback")
private external fun wasiLibcPspSceKernelNotifyCallback(p0: Int, p1: Int): Int

public actual fun sceKernelNotifyCallback(cb: SceUid, arg2: Int): Int =
    wasiLibcPspSceKernelNotifyCallback(cb.value, arg2)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelCallback")
private external fun wasiLibcPspSceKernelCancelCallback(p0: Int): Int

public actual fun sceKernelCancelCallback(cb: SceUid): Int =
    wasiLibcPspSceKernelCancelCallback(cb.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetCallbackCount")
private external fun wasiLibcPspSceKernelGetCallbackCount(p0: Int): Int

public actual fun sceKernelGetCallbackCount(cb: SceUid): Int =
    wasiLibcPspSceKernelGetCallbackCount(cb.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCheckCallback")
private external fun wasiLibcPspSceKernelCheckCallback(): Int

public actual fun sceKernelCheckCallback(): Int =
    wasiLibcPspSceKernelCheckCallback()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetThreadmanIdList")
private external fun wasiLibcPspSceKernelGetThreadmanIdList(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelGetThreadmanIdList(type: SceKernelIdListType, readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int =
    wasiLibcPspSceKernelGetThreadmanIdList(type.toInt(), readBuf.rawAddress.toInt(), readBufSize, idCount.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferSystemStatus")
private external fun wasiLibcPspSceKernelReferSystemStatus(p0: Int): Int

public actual fun sceKernelReferSystemStatus(status: MutPtr): Int =
    wasiLibcPspSceKernelReferSystemStatus(status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateMsgPipe")
private external fun wasiLibcPspSceKernelCreateMsgPipe(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelCreateMsgPipe(name: ConstPtr, part: Int, attr: Int, unk1: MutPtr, opt: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateMsgPipe(name.rawAddress.toInt(), part, attr, unk1.rawAddress.toInt(), opt.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteMsgPipe")
private external fun wasiLibcPspSceKernelDeleteMsgPipe(p0: Int): Int

public actual fun sceKernelDeleteMsgPipe(uid: SceUid): Int =
    wasiLibcPspSceKernelDeleteMsgPipe(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSendMsgPipe")
private external fun wasiLibcPspSceKernelSendMsgPipe(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceKernelSendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelSendMsgPipe(uid.value, message.rawAddress.toInt(), size.toInt(), unk1, unk2.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSendMsgPipeCB")
private external fun wasiLibcPspSceKernelSendMsgPipeCB(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceKernelSendMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelSendMsgPipeCB(uid.value, message.rawAddress.toInt(), size.toInt(), unk1, unk2.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTrySendMsgPipe")
private external fun wasiLibcPspSceKernelTrySendMsgPipe(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelTrySendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    wasiLibcPspSceKernelTrySendMsgPipe(uid.value, message.rawAddress.toInt(), size.toInt(), unk1, unk2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReceiveMsgPipe")
private external fun wasiLibcPspSceKernelReceiveMsgPipe(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceKernelReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelReceiveMsgPipe(uid.value, message.rawAddress.toInt(), size.toInt(), unk1, unk2.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReceiveMsgPipeCB")
private external fun wasiLibcPspSceKernelReceiveMsgPipeCB(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceKernelReceiveMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelReceiveMsgPipeCB(uid.value, message.rawAddress.toInt(), size.toInt(), unk1, unk2.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTryReceiveMsgPipe")
private external fun wasiLibcPspSceKernelTryReceiveMsgPipe(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelTryReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int =
    wasiLibcPspSceKernelTryReceiveMsgPipe(uid.value, message.rawAddress.toInt(), size.toInt(), unk1, unk2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelMsgPipe")
private external fun wasiLibcPspSceKernelCancelMsgPipe(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelCancelMsgPipe(uid: SceUid, send: MutPtr, recv: MutPtr): Int =
    wasiLibcPspSceKernelCancelMsgPipe(uid.value, send.rawAddress.toInt(), recv.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferMsgPipeStatus")
private external fun wasiLibcPspSceKernelReferMsgPipeStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferMsgPipeStatus(uid: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferMsgPipeStatus(uid.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateVpl")
private external fun wasiLibcPspSceKernelCreateVpl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelCreateVpl(name: ConstPtr, part: Int, attr: Int, size: UInt, opt: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateVpl(name.rawAddress.toInt(), part, attr, size.toInt(), opt.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteVpl")
private external fun wasiLibcPspSceKernelDeleteVpl(p0: Int): Int

public actual fun sceKernelDeleteVpl(uid: SceUid): Int =
    wasiLibcPspSceKernelDeleteVpl(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelAllocateVpl")
private external fun wasiLibcPspSceKernelAllocateVpl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelAllocateVpl(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelAllocateVpl(uid.value, size.toInt(), data.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelAllocateVplCB")
private external fun wasiLibcPspSceKernelAllocateVplCB(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelAllocateVplCB(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelAllocateVplCB(uid.value, size.toInt(), data.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTryAllocateVpl")
private external fun wasiLibcPspSceKernelTryAllocateVpl(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelTryAllocateVpl(uid: SceUid, size: UInt, data: MutPtr): Int =
    wasiLibcPspSceKernelTryAllocateVpl(uid.value, size.toInt(), data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelFreeVpl")
private external fun wasiLibcPspSceKernelFreeVpl(p0: Int, p1: Int): Int

public actual fun sceKernelFreeVpl(uid: SceUid, data: MutPtr): Int =
    wasiLibcPspSceKernelFreeVpl(uid.value, data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelVpl")
private external fun wasiLibcPspSceKernelCancelVpl(p0: Int, p1: Int): Int

public actual fun sceKernelCancelVpl(uid: SceUid, num: MutPtr): Int =
    wasiLibcPspSceKernelCancelVpl(uid.value, num.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferVplStatus")
private external fun wasiLibcPspSceKernelReferVplStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferVplStatus(uid: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferVplStatus(uid.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateFpl")
private external fun wasiLibcPspSceKernelCreateFpl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceKernelCreateFpl(name: ConstPtr, part: Int, attr: Int, size: UInt, blocks: UInt, opt: MutPtr): Int =
    wasiLibcPspSceKernelCreateFpl(name.rawAddress.toInt(), part, attr, size.toInt(), blocks.toInt(), opt.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteFpl")
private external fun wasiLibcPspSceKernelDeleteFpl(p0: Int): Int

public actual fun sceKernelDeleteFpl(uid: SceUid): Int =
    wasiLibcPspSceKernelDeleteFpl(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelAllocateFpl")
private external fun wasiLibcPspSceKernelAllocateFpl(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelAllocateFpl(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelAllocateFpl(uid.value, data.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelAllocateFplCB")
private external fun wasiLibcPspSceKernelAllocateFplCB(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelAllocateFplCB(uid: SceUid, data: MutPtr, timeout: MutPtr): Int =
    wasiLibcPspSceKernelAllocateFplCB(uid.value, data.rawAddress.toInt(), timeout.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelTryAllocateFpl")
private external fun wasiLibcPspSceKernelTryAllocateFpl(p0: Int, p1: Int): Int

public actual fun sceKernelTryAllocateFpl(uid: SceUid, data: MutPtr): Int =
    wasiLibcPspSceKernelTryAllocateFpl(uid.value, data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelFreeFpl")
private external fun wasiLibcPspSceKernelFreeFpl(p0: Int, p1: Int): Int

public actual fun sceKernelFreeFpl(uid: SceUid, data: MutPtr): Int =
    wasiLibcPspSceKernelFreeFpl(uid.value, data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelFpl")
private external fun wasiLibcPspSceKernelCancelFpl(p0: Int, p1: Int): Int

public actual fun sceKernelCancelFpl(uid: SceUid, pnum: MutPtr): Int =
    wasiLibcPspSceKernelCancelFpl(uid.value, pnum.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferFplStatus")
private external fun wasiLibcPspSceKernelReferFplStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferFplStatus(uid: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferFplStatus(uid.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUSec2SysClock")
private external fun wasiLibcPspSceKernelUSec2SysClock(p0: Int, p1: Int): Int

public actual fun sceKernelUSec2SysClock(usec: UInt, clock: MutPtr): Int =
    wasiLibcPspSceKernelUSec2SysClock(usec.toInt(), clock.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelUSec2SysClockWide")
private external fun wasiLibcPspSceKernelUSec2SysClockWide(p0: Int): Long

public actual fun sceKernelUSec2SysClockWide(usec: UInt): Long =
    wasiLibcPspSceKernelUSec2SysClockWide(usec.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSysClock2USec")
private external fun wasiLibcPspSceKernelSysClock2USec(p0: Int, p1: Int, p2: Int): Int

public actual fun sceKernelSysClock2USec(clock: MutPtr, low: MutPtr, high: MutPtr): Int =
    wasiLibcPspSceKernelSysClock2USec(clock.rawAddress.toInt(), low.rawAddress.toInt(), high.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSysClock2USecWide")
private external fun wasiLibcPspSceKernelSysClock2USecWide(p0: Long, p1: Int, p2: Int): Int

public actual fun sceKernelSysClock2USecWide(clock: Long, low: MutPtr, high: MutPtr): Int =
    wasiLibcPspSceKernelSysClock2USecWide(clock, low.rawAddress.toInt(), high.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetSystemTime")
private external fun wasiLibcPspSceKernelGetSystemTime(p0: Int): Int

public actual fun sceKernelGetSystemTime(time: MutPtr): Int =
    wasiLibcPspSceKernelGetSystemTime(time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetSystemTimeWide")
private external fun wasiLibcPspSceKernelGetSystemTimeWide(): Long

public actual fun sceKernelGetSystemTimeWide(): Long =
    wasiLibcPspSceKernelGetSystemTimeWide()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetSystemTimeLow")
private external fun wasiLibcPspSceKernelGetSystemTimeLow(): Int

public actual fun sceKernelGetSystemTimeLow(): UInt =
    wasiLibcPspSceKernelGetSystemTimeLow().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCreateVTimer")
private external fun wasiLibcPspSceKernelCreateVTimer(p0: Int, p1: Int): Int

public actual fun sceKernelCreateVTimer(name: ConstPtr, opt: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelCreateVTimer(name.rawAddress.toInt(), opt.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelDeleteVTimer")
private external fun wasiLibcPspSceKernelDeleteVTimer(p0: Int): Int

public actual fun sceKernelDeleteVTimer(uid: SceUid): Int =
    wasiLibcPspSceKernelDeleteVTimer(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetVTimerBase")
private external fun wasiLibcPspSceKernelGetVTimerBase(p0: Int, p1: Int): Int

public actual fun sceKernelGetVTimerBase(uid: SceUid, base: MutPtr): Int =
    wasiLibcPspSceKernelGetVTimerBase(uid.value, base.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetVTimerBaseWide")
private external fun wasiLibcPspSceKernelGetVTimerBaseWide(p0: Int): Long

public actual fun sceKernelGetVTimerBaseWide(uid: SceUid): Long =
    wasiLibcPspSceKernelGetVTimerBaseWide(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetVTimerTime")
private external fun wasiLibcPspSceKernelGetVTimerTime(p0: Int, p1: Int): Int

public actual fun sceKernelGetVTimerTime(uid: SceUid, time: MutPtr): Int =
    wasiLibcPspSceKernelGetVTimerTime(uid.value, time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelGetVTimerTimeWide")
private external fun wasiLibcPspSceKernelGetVTimerTimeWide(p0: Int): Long

public actual fun sceKernelGetVTimerTimeWide(uid: SceUid): Long =
    wasiLibcPspSceKernelGetVTimerTimeWide(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetVTimerTime")
private external fun wasiLibcPspSceKernelSetVTimerTime(p0: Int, p1: Int): Int

public actual fun sceKernelSetVTimerTime(uid: SceUid, time: MutPtr): Int =
    wasiLibcPspSceKernelSetVTimerTime(uid.value, time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetVTimerTimeWide")
private external fun wasiLibcPspSceKernelSetVTimerTimeWide(p0: Int, p1: Long): Long

public actual fun sceKernelSetVTimerTimeWide(uid: SceUid, time: Long): Long =
    wasiLibcPspSceKernelSetVTimerTimeWide(uid.value, time)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStartVTimer")
private external fun wasiLibcPspSceKernelStartVTimer(p0: Int): Int

public actual fun sceKernelStartVTimer(uid: SceUid): Int =
    wasiLibcPspSceKernelStartVTimer(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelStopVTimer")
private external fun wasiLibcPspSceKernelStopVTimer(p0: Int): Int

public actual fun sceKernelStopVTimer(uid: SceUid): Int =
    wasiLibcPspSceKernelStopVTimer(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetVTimerHandler")
private external fun wasiLibcPspSceKernelSetVTimerHandler(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceKernelSetVTimerHandler(uid: SceUid, time: MutPtr, handler: CFnPtr, common: MutPtr): Int =
    wasiLibcPspSceKernelSetVTimerHandler(uid.value, time.rawAddress.toInt(), handler.rawAddress.toInt(), common.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelSetVTimerHandlerWide")
private external fun wasiLibcPspSceKernelSetVTimerHandlerWide(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun sceKernelSetVTimerHandlerWide(uid: SceUid, time: Long, handler: CFnPtr, common: MutPtr): Int =
    wasiLibcPspSceKernelSetVTimerHandlerWide(uid.value, time, handler.rawAddress.toInt(), common.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelCancelVTimerHandler")
private external fun wasiLibcPspSceKernelCancelVTimerHandler(p0: Int): Int

public actual fun sceKernelCancelVTimerHandler(uid: SceUid): Int =
    wasiLibcPspSceKernelCancelVTimerHandler(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferVTimerStatus")
private external fun wasiLibcPspSceKernelReferVTimerStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferVTimerStatus(uid: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferVTimerStatus(uid.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelRegisterThreadEventHandler")
private external fun wasiLibcPspSceKernelRegisterThreadEventHandler(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceKernelRegisterThreadEventHandler(name: ConstPtr, threadId: SceUid, mask: Int, handler: CFnPtr, common: MutPtr): SceUid =
    SceUid(wasiLibcPspSceKernelRegisterThreadEventHandler(name.rawAddress.toInt(), threadId.value, mask, handler.rawAddress.toInt(), common.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReleaseThreadEventHandler")
private external fun wasiLibcPspSceKernelReleaseThreadEventHandler(p0: Int): Int

public actual fun sceKernelReleaseThreadEventHandler(uid: SceUid): Int =
    wasiLibcPspSceKernelReleaseThreadEventHandler(uid.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferThreadEventHandlerStatus")
private external fun wasiLibcPspSceKernelReferThreadEventHandlerStatus(p0: Int, p1: Int): Int

public actual fun sceKernelReferThreadEventHandlerStatus(uid: SceUid, info: MutPtr): Int =
    wasiLibcPspSceKernelReferThreadEventHandlerStatus(uid.value, info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferThreadProfiler")
private external fun wasiLibcPspSceKernelReferThreadProfiler(): Int

public actual fun sceKernelReferThreadProfiler(): MutPtr =
    MutPtr(wasiLibcPspSceKernelReferThreadProfiler().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceKernelReferGlobalProfiler")
private external fun wasiLibcPspSceKernelReferGlobalProfiler(): Int

public actual fun sceKernelReferGlobalProfiler(): MutPtr =
    MutPtr(wasiLibcPspSceKernelReferGlobalProfiler().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbStart")
private external fun wasiLibcPspSceUsbStart(p0: Int, p1: Int, p2: Int): Int

public actual fun sceUsbStart(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    wasiLibcPspSceUsbStart(driverName.rawAddress.toInt(), size, args.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbStop")
private external fun wasiLibcPspSceUsbStop(p0: Int, p1: Int, p2: Int): Int

public actual fun sceUsbStop(driverName: ConstPtr, size: Int, args: MutPtr): Int =
    wasiLibcPspSceUsbStop(driverName.rawAddress.toInt(), size, args.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbActivate")
private external fun wasiLibcPspSceUsbActivate(p0: Int): Int

public actual fun sceUsbActivate(pid: UInt): Int =
    wasiLibcPspSceUsbActivate(pid.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbDeactivate")
private external fun wasiLibcPspSceUsbDeactivate(p0: Int): Int

public actual fun sceUsbDeactivate(pid: UInt): Int =
    wasiLibcPspSceUsbDeactivate(pid.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbGetState")
private external fun wasiLibcPspSceUsbGetState(): Int

public actual fun sceUsbGetState(): Int =
    wasiLibcPspSceUsbGetState()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbGetDrvState")
private external fun wasiLibcPspSceUsbGetDrvState(p0: Int): Int

public actual fun sceUsbGetDrvState(driverName: ConstPtr): Int =
    wasiLibcPspSceUsbGetDrvState(driverName.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetupStill")
private external fun wasiLibcPspSceUsbCamSetupStill(p0: Int): Int

public actual fun sceUsbCamSetupStill(param: MutPtr): Int =
    wasiLibcPspSceUsbCamSetupStill(param.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetupStillEx")
private external fun wasiLibcPspSceUsbCamSetupStillEx(p0: Int): Int

public actual fun sceUsbCamSetupStillEx(param: MutPtr): Int =
    wasiLibcPspSceUsbCamSetupStillEx(param.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStillInputBlocking")
private external fun wasiLibcPspSceUsbCamStillInputBlocking(p0: Int, p1: Long): Int

public actual fun sceUsbCamStillInputBlocking(buf: MutPtr, size: Usize): Int =
    wasiLibcPspSceUsbCamStillInputBlocking(buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStillInput")
private external fun wasiLibcPspSceUsbCamStillInput(p0: Int, p1: Long): Int

public actual fun sceUsbCamStillInput(buf: MutPtr, size: Usize): Int =
    wasiLibcPspSceUsbCamStillInput(buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStillWaitInputEnd")
private external fun wasiLibcPspSceUsbCamStillWaitInputEnd(): Int

public actual fun sceUsbCamStillWaitInputEnd(): Int =
    wasiLibcPspSceUsbCamStillWaitInputEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStillPollInputEnd")
private external fun wasiLibcPspSceUsbCamStillPollInputEnd(): Int

public actual fun sceUsbCamStillPollInputEnd(): Int =
    wasiLibcPspSceUsbCamStillPollInputEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStillCancelInput")
private external fun wasiLibcPspSceUsbCamStillCancelInput(): Int

public actual fun sceUsbCamStillCancelInput(): Int =
    wasiLibcPspSceUsbCamStillCancelInput()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStillGetInputLength")
private external fun wasiLibcPspSceUsbCamStillGetInputLength(): Int

public actual fun sceUsbCamStillGetInputLength(): Int =
    wasiLibcPspSceUsbCamStillGetInputLength()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetupVideo")
private external fun wasiLibcPspSceUsbCamSetupVideo(p0: Int, p1: Int, p2: Int): Int

public actual fun sceUsbCamSetupVideo(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    wasiLibcPspSceUsbCamSetupVideo(param.rawAddress.toInt(), workArea.rawAddress.toInt(), workAreaSize)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetupVideoEx")
private external fun wasiLibcPspSceUsbCamSetupVideoEx(p0: Int, p1: Int, p2: Int): Int

public actual fun sceUsbCamSetupVideoEx(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int =
    wasiLibcPspSceUsbCamSetupVideoEx(param.rawAddress.toInt(), workArea.rawAddress.toInt(), workAreaSize)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStartVideo")
private external fun wasiLibcPspSceUsbCamStartVideo(): Int

public actual fun sceUsbCamStartVideo(): Int =
    wasiLibcPspSceUsbCamStartVideo()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamStopVideo")
private external fun wasiLibcPspSceUsbCamStopVideo(): Int

public actual fun sceUsbCamStopVideo(): Int =
    wasiLibcPspSceUsbCamStopVideo()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamReadVideoFrameBlocking")
private external fun wasiLibcPspSceUsbCamReadVideoFrameBlocking(p0: Int, p1: Long): Int

public actual fun sceUsbCamReadVideoFrameBlocking(buf: MutPtr, size: Usize): Int =
    wasiLibcPspSceUsbCamReadVideoFrameBlocking(buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamReadVideoFrame")
private external fun wasiLibcPspSceUsbCamReadVideoFrame(p0: Int, p1: Long): Int

public actual fun sceUsbCamReadVideoFrame(buf: MutPtr, size: Usize): Int =
    wasiLibcPspSceUsbCamReadVideoFrame(buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamWaitReadVideoFrameEnd")
private external fun wasiLibcPspSceUsbCamWaitReadVideoFrameEnd(): Int

public actual fun sceUsbCamWaitReadVideoFrameEnd(): Int =
    wasiLibcPspSceUsbCamWaitReadVideoFrameEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamPollReadVideoFrameEnd")
private external fun wasiLibcPspSceUsbCamPollReadVideoFrameEnd(): Int

public actual fun sceUsbCamPollReadVideoFrameEnd(): Int =
    wasiLibcPspSceUsbCamPollReadVideoFrameEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetReadVideoFrameSize")
private external fun wasiLibcPspSceUsbCamGetReadVideoFrameSize(): Int

public actual fun sceUsbCamGetReadVideoFrameSize(): Int =
    wasiLibcPspSceUsbCamGetReadVideoFrameSize()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetSaturation")
private external fun wasiLibcPspSceUsbCamSetSaturation(p0: Int): Int

public actual fun sceUsbCamSetSaturation(saturation: Int): Int =
    wasiLibcPspSceUsbCamSetSaturation(saturation)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetBrightness")
private external fun wasiLibcPspSceUsbCamSetBrightness(p0: Int): Int

public actual fun sceUsbCamSetBrightness(brightness: Int): Int =
    wasiLibcPspSceUsbCamSetBrightness(brightness)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetContrast")
private external fun wasiLibcPspSceUsbCamSetContrast(p0: Int): Int

public actual fun sceUsbCamSetContrast(contrast: Int): Int =
    wasiLibcPspSceUsbCamSetContrast(contrast)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetSharpness")
private external fun wasiLibcPspSceUsbCamSetSharpness(p0: Int): Int

public actual fun sceUsbCamSetSharpness(sharpness: Int): Int =
    wasiLibcPspSceUsbCamSetSharpness(sharpness)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetImageEffectMode")
private external fun wasiLibcPspSceUsbCamSetImageEffectMode(p0: Int): Int

public actual fun sceUsbCamSetImageEffectMode(effectMode: UsbCamEffectMode): Int =
    wasiLibcPspSceUsbCamSetImageEffectMode(effectMode.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetEvLevel")
private external fun wasiLibcPspSceUsbCamSetEvLevel(p0: Int): Int

public actual fun sceUsbCamSetEvLevel(exposureLevel: UsbCamEvLevel): Int =
    wasiLibcPspSceUsbCamSetEvLevel(exposureLevel.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetReverseMode")
private external fun wasiLibcPspSceUsbCamSetReverseMode(p0: Int): Int

public actual fun sceUsbCamSetReverseMode(reverseFlags: Int): Int =
    wasiLibcPspSceUsbCamSetReverseMode(reverseFlags)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamSetZoom")
private external fun wasiLibcPspSceUsbCamSetZoom(p0: Int): Int

public actual fun sceUsbCamSetZoom(zoom: Int): Int =
    wasiLibcPspSceUsbCamSetZoom(zoom)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetSaturation")
private external fun wasiLibcPspSceUsbCamGetSaturation(p0: Int): Int

public actual fun sceUsbCamGetSaturation(saturation: MutPtr): Int =
    wasiLibcPspSceUsbCamGetSaturation(saturation.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetBrightness")
private external fun wasiLibcPspSceUsbCamGetBrightness(p0: Int): Int

public actual fun sceUsbCamGetBrightness(brightness: MutPtr): Int =
    wasiLibcPspSceUsbCamGetBrightness(brightness.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetContrast")
private external fun wasiLibcPspSceUsbCamGetContrast(p0: Int): Int

public actual fun sceUsbCamGetContrast(contrast: MutPtr): Int =
    wasiLibcPspSceUsbCamGetContrast(contrast.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetSharpness")
private external fun wasiLibcPspSceUsbCamGetSharpness(p0: Int): Int

public actual fun sceUsbCamGetSharpness(sharpness: MutPtr): Int =
    wasiLibcPspSceUsbCamGetSharpness(sharpness.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetImageEffectMode")
private external fun wasiLibcPspSceUsbCamGetImageEffectMode(p0: Int): Int

public actual fun sceUsbCamGetImageEffectMode(effectMode: MutPtr): Int =
    wasiLibcPspSceUsbCamGetImageEffectMode(effectMode.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetEvLevel")
private external fun wasiLibcPspSceUsbCamGetEvLevel(p0: Int): Int

public actual fun sceUsbCamGetEvLevel(exposureLevel: MutPtr): Int =
    wasiLibcPspSceUsbCamGetEvLevel(exposureLevel.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetReverseMode")
private external fun wasiLibcPspSceUsbCamGetReverseMode(p0: Int): Int

public actual fun sceUsbCamGetReverseMode(reverseFlags: MutPtr): Int =
    wasiLibcPspSceUsbCamGetReverseMode(reverseFlags.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetZoom")
private external fun wasiLibcPspSceUsbCamGetZoom(p0: Int): Int

public actual fun sceUsbCamGetZoom(zoom: MutPtr): Int =
    wasiLibcPspSceUsbCamGetZoom(zoom.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamAutoImageReverseSW")
private external fun wasiLibcPspSceUsbCamAutoImageReverseSW(p0: Int): Int

public actual fun sceUsbCamAutoImageReverseSW(on: Int): Int =
    wasiLibcPspSceUsbCamAutoImageReverseSW(on)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetAutoImageReverseState")
private external fun wasiLibcPspSceUsbCamGetAutoImageReverseState(): Int

public actual fun sceUsbCamGetAutoImageReverseState(): Int =
    wasiLibcPspSceUsbCamGetAutoImageReverseState()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbCamGetLensDirection")
private external fun wasiLibcPspSceUsbCamGetLensDirection(): Int

public actual fun sceUsbCamGetLensDirection(): Int =
    wasiLibcPspSceUsbCamGetLensDirection()

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbstorBootRegisterNotify")
private external fun wasiLibcPspSceUsbstorBootRegisterNotify(p0: Int): Int

public actual fun sceUsbstorBootRegisterNotify(eventFlag: SceUid): Int =
    wasiLibcPspSceUsbstorBootRegisterNotify(eventFlag.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbstorBootUnregisterNotify")
private external fun wasiLibcPspSceUsbstorBootUnregisterNotify(p0: Int): Int

public actual fun sceUsbstorBootUnregisterNotify(eventFlag: UInt): Int =
    wasiLibcPspSceUsbstorBootUnregisterNotify(eventFlag.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUsbstorBootSetCapacity")
private external fun wasiLibcPspSceUsbstorBootSetCapacity(p0: Int): Int

public actual fun sceUsbstorBootSetCapacity(size: UInt): Int =
    wasiLibcPspSceUsbstorBootSetCapacity(size.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspScePowerRegisterCallback")
private external fun wasiLibcPspScePowerRegisterCallback(p0: Int, p1: Int): Int

public actual fun scePowerRegisterCallback(slot: Int, cbid: SceUid): Int =
    wasiLibcPspScePowerRegisterCallback(slot, cbid.value)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerUnregisterCallback")
private external fun wasiLibcPspScePowerUnregisterCallback(p0: Int): Int

public actual fun scePowerUnregisterCallback(slot: Int): Int =
    wasiLibcPspScePowerUnregisterCallback(slot)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerIsPowerOnline")
private external fun wasiLibcPspScePowerIsPowerOnline(): Int

public actual fun scePowerIsPowerOnline(): Int =
    wasiLibcPspScePowerIsPowerOnline()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerIsBatteryExist")
private external fun wasiLibcPspScePowerIsBatteryExist(): Int

public actual fun scePowerIsBatteryExist(): Int =
    wasiLibcPspScePowerIsBatteryExist()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerIsBatteryCharging")
private external fun wasiLibcPspScePowerIsBatteryCharging(): Int

public actual fun scePowerIsBatteryCharging(): Int =
    wasiLibcPspScePowerIsBatteryCharging()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBatteryChargingStatus")
private external fun wasiLibcPspScePowerGetBatteryChargingStatus(): Int

public actual fun scePowerGetBatteryChargingStatus(): Int =
    wasiLibcPspScePowerGetBatteryChargingStatus()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerIsLowBattery")
private external fun wasiLibcPspScePowerIsLowBattery(): Int

public actual fun scePowerIsLowBattery(): Int =
    wasiLibcPspScePowerIsLowBattery()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBatteryLifePercent")
private external fun wasiLibcPspScePowerGetBatteryLifePercent(): Int

public actual fun scePowerGetBatteryLifePercent(): Int =
    wasiLibcPspScePowerGetBatteryLifePercent()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBatteryLifeTime")
private external fun wasiLibcPspScePowerGetBatteryLifeTime(): Int

public actual fun scePowerGetBatteryLifeTime(): Int =
    wasiLibcPspScePowerGetBatteryLifeTime()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBatteryTemp")
private external fun wasiLibcPspScePowerGetBatteryTemp(): Int

public actual fun scePowerGetBatteryTemp(): Int =
    wasiLibcPspScePowerGetBatteryTemp()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBatteryElec")
private external fun wasiLibcPspScePowerGetBatteryElec(): Int

public actual fun scePowerGetBatteryElec(): Int =
    wasiLibcPspScePowerGetBatteryElec()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBatteryVolt")
private external fun wasiLibcPspScePowerGetBatteryVolt(): Int

public actual fun scePowerGetBatteryVolt(): Int =
    wasiLibcPspScePowerGetBatteryVolt()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerSetCpuClockFrequency")
private external fun wasiLibcPspScePowerSetCpuClockFrequency(p0: Int): Int

public actual fun scePowerSetCpuClockFrequency(cpufreq: Int): Int =
    wasiLibcPspScePowerSetCpuClockFrequency(cpufreq)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerSetBusClockFrequency")
private external fun wasiLibcPspScePowerSetBusClockFrequency(p0: Int): Int

public actual fun scePowerSetBusClockFrequency(busfreq: Int): Int =
    wasiLibcPspScePowerSetBusClockFrequency(busfreq)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetCpuClockFrequency")
private external fun wasiLibcPspScePowerGetCpuClockFrequency(): Int

public actual fun scePowerGetCpuClockFrequency(): Int =
    wasiLibcPspScePowerGetCpuClockFrequency()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetCpuClockFrequencyInt")
private external fun wasiLibcPspScePowerGetCpuClockFrequencyInt(): Int

public actual fun scePowerGetCpuClockFrequencyInt(): Int =
    wasiLibcPspScePowerGetCpuClockFrequencyInt()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetCpuClockFrequencyFloat")
private external fun wasiLibcPspScePowerGetCpuClockFrequencyFloat(): Float

public actual fun scePowerGetCpuClockFrequencyFloat(): Float =
    wasiLibcPspScePowerGetCpuClockFrequencyFloat()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBusClockFrequency")
private external fun wasiLibcPspScePowerGetBusClockFrequency(): Int

public actual fun scePowerGetBusClockFrequency(): Int =
    wasiLibcPspScePowerGetBusClockFrequency()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBusClockFrequencyInt")
private external fun wasiLibcPspScePowerGetBusClockFrequencyInt(): Int

public actual fun scePowerGetBusClockFrequencyInt(): Int =
    wasiLibcPspScePowerGetBusClockFrequencyInt()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetBusClockFrequencyFloat")
private external fun wasiLibcPspScePowerGetBusClockFrequencyFloat(): Float

public actual fun scePowerGetBusClockFrequencyFloat(): Float =
    wasiLibcPspScePowerGetBusClockFrequencyFloat()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerSetClockFrequency")
private external fun wasiLibcPspScePowerSetClockFrequency(p0: Int, p1: Int, p2: Int): Int

public actual fun scePowerSetClockFrequency(pllfreq: Int, cpufreq: Int, busfreq: Int): Int =
    wasiLibcPspScePowerSetClockFrequency(pllfreq, cpufreq, busfreq)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerLock")
private external fun wasiLibcPspScePowerLock(p0: Int): Int

public actual fun scePowerLock(unknown: Int): Int =
    wasiLibcPspScePowerLock(unknown)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerUnlock")
private external fun wasiLibcPspScePowerUnlock(p0: Int): Int

public actual fun scePowerUnlock(unknown: Int): Int =
    wasiLibcPspScePowerUnlock(unknown)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerTick")
private external fun wasiLibcPspScePowerTick(p0: Int): Int

public actual fun scePowerTick(t: PowerTick): Int =
    wasiLibcPspScePowerTick(t.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspScePowerGetIdleTimer")
private external fun wasiLibcPspScePowerGetIdleTimer(): Int

public actual fun scePowerGetIdleTimer(): Int =
    wasiLibcPspScePowerGetIdleTimer()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerIdleTimerEnable")
private external fun wasiLibcPspScePowerIdleTimerEnable(p0: Int): Int

public actual fun scePowerIdleTimerEnable(unknown: Int): Int =
    wasiLibcPspScePowerIdleTimerEnable(unknown)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerIdleTimerDisable")
private external fun wasiLibcPspScePowerIdleTimerDisable(p0: Int): Int

public actual fun scePowerIdleTimerDisable(unknown: Int): Int =
    wasiLibcPspScePowerIdleTimerDisable(unknown)

@kotlin.wasm.WasmImport("libc", "libcPspScePowerRequestStandby")
private external fun wasiLibcPspScePowerRequestStandby(): Int

public actual fun scePowerRequestStandby(): Int =
    wasiLibcPspScePowerRequestStandby()

@kotlin.wasm.WasmImport("libc", "libcPspScePowerRequestSuspend")
private external fun wasiLibcPspScePowerRequestSuspend(): Int

public actual fun scePowerRequestSuspend(): Int =
    wasiLibcPspScePowerRequestSuspend()

@kotlin.wasm.WasmImport("libc", "libcPspSceWlanDevIsPowerOn")
private external fun wasiLibcPspSceWlanDevIsPowerOn(): Int

public actual fun sceWlanDevIsPowerOn(): Int =
    wasiLibcPspSceWlanDevIsPowerOn()

@kotlin.wasm.WasmImport("libc", "libcPspSceWlanGetSwitchState")
private external fun wasiLibcPspSceWlanGetSwitchState(): Int

public actual fun sceWlanGetSwitchState(): Int =
    wasiLibcPspSceWlanGetSwitchState()

@kotlin.wasm.WasmImport("libc", "libcPspSceWlanGetEtherAddr")
private external fun wasiLibcPspSceWlanGetEtherAddr(p0: Int): Int

public actual fun sceWlanGetEtherAddr(etherAddr: MutPtr): Int =
    wasiLibcPspSceWlanGetEtherAddr(etherAddr.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceWlanDevAttach")
private external fun wasiLibcPspSceWlanDevAttach(): Int

public actual fun sceWlanDevAttach(): Int =
    wasiLibcPspSceWlanDevAttach()

@kotlin.wasm.WasmImport("libc", "libcPspSceWlanDevDetach")
private external fun wasiLibcPspSceWlanDevDetach(): Int

public actual fun sceWlanDevDetach(): Int =
    wasiLibcPspSceWlanDevDetach()

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetTickResolution")
private external fun wasiLibcPspSceRtcGetTickResolution(): Int

public actual fun sceRtcGetTickResolution(): UInt =
    wasiLibcPspSceRtcGetTickResolution().toUInt()

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetCurrentTick")
private external fun wasiLibcPspSceRtcGetCurrentTick(p0: Int): Int

public actual fun sceRtcGetCurrentTick(tick: MutPtr): Int =
    wasiLibcPspSceRtcGetCurrentTick(tick.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetCurrentClock")
private external fun wasiLibcPspSceRtcGetCurrentClock(p0: Int, p1: Int): Int

public actual fun sceRtcGetCurrentClock(tm: MutPtr, tz: Int): Int =
    wasiLibcPspSceRtcGetCurrentClock(tm.rawAddress.toInt(), tz)

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetCurrentClockLocalTime")
private external fun wasiLibcPspSceRtcGetCurrentClockLocalTime(p0: Int): Int

public actual fun sceRtcGetCurrentClockLocalTime(tm: MutPtr): Int =
    wasiLibcPspSceRtcGetCurrentClockLocalTime(tm.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcConvertUtcToLocalTime")
private external fun wasiLibcPspSceRtcConvertUtcToLocalTime(p0: Int, p1: Int): Int

public actual fun sceRtcConvertUtcToLocalTime(tickUtc: ConstPtr, tickLocal: MutPtr): Int =
    wasiLibcPspSceRtcConvertUtcToLocalTime(tickUtc.rawAddress.toInt(), tickLocal.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcConvertLocalTimeToUTC")
private external fun wasiLibcPspSceRtcConvertLocalTimeToUTC(p0: Int, p1: Int): Int

public actual fun sceRtcConvertLocalTimeToUTC(tickLocal: ConstPtr, tickUtc: MutPtr): Int =
    wasiLibcPspSceRtcConvertLocalTimeToUTC(tickLocal.rawAddress.toInt(), tickUtc.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcIsLeapYear")
private external fun wasiLibcPspSceRtcIsLeapYear(p0: Int): Int

public actual fun sceRtcIsLeapYear(year: Int): Int =
    wasiLibcPspSceRtcIsLeapYear(year)

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetDaysInMonth")
private external fun wasiLibcPspSceRtcGetDaysInMonth(p0: Int, p1: Int): Int

public actual fun sceRtcGetDaysInMonth(year: Int, month: Int): Int =
    wasiLibcPspSceRtcGetDaysInMonth(year, month)

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetDayOfWeek")
private external fun wasiLibcPspSceRtcGetDayOfWeek(p0: Int, p1: Int, p2: Int): Int

public actual fun sceRtcGetDayOfWeek(year: Int, month: Int, day: Int): Int =
    wasiLibcPspSceRtcGetDayOfWeek(year, month, day)

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcCheckValid")
private external fun wasiLibcPspSceRtcCheckValid(p0: Int): Int

public actual fun sceRtcCheckValid(date: ConstPtr): Int =
    wasiLibcPspSceRtcCheckValid(date.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcSetTick")
private external fun wasiLibcPspSceRtcSetTick(p0: Int, p1: Int): Int

public actual fun sceRtcSetTick(date: MutPtr, tick: ConstPtr): Int =
    wasiLibcPspSceRtcSetTick(date.rawAddress.toInt(), tick.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetTick")
private external fun wasiLibcPspSceRtcGetTick(p0: Int, p1: Int): Int

public actual fun sceRtcGetTick(date: ConstPtr, tick: MutPtr): Int =
    wasiLibcPspSceRtcGetTick(date.rawAddress.toInt(), tick.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcCompareTick")
private external fun wasiLibcPspSceRtcCompareTick(p0: Int, p1: Int): Int

public actual fun sceRtcCompareTick(tick1: ConstPtr, tick2: ConstPtr): Int =
    wasiLibcPspSceRtcCompareTick(tick1.rawAddress.toInt(), tick2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddTicks")
private external fun wasiLibcPspSceRtcTickAddTicks(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddTicks(destTick: MutPtr, srcTick: ConstPtr, numTicks: ULong): Int =
    wasiLibcPspSceRtcTickAddTicks(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numTicks.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddMicroseconds")
private external fun wasiLibcPspSceRtcTickAddMicroseconds(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddMicroseconds(destTick: MutPtr, srcTick: ConstPtr, numMs: ULong): Int =
    wasiLibcPspSceRtcTickAddMicroseconds(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numMs.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddSeconds")
private external fun wasiLibcPspSceRtcTickAddSeconds(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddSeconds(destTick: MutPtr, srcTick: ConstPtr, numSeconds: ULong): Int =
    wasiLibcPspSceRtcTickAddSeconds(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numSeconds.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddMinutes")
private external fun wasiLibcPspSceRtcTickAddMinutes(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddMinutes(destTick: MutPtr, srcTick: ConstPtr, numMinutes: ULong): Int =
    wasiLibcPspSceRtcTickAddMinutes(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numMinutes.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddHours")
private external fun wasiLibcPspSceRtcTickAddHours(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddHours(destTick: MutPtr, srcTick: ConstPtr, numHours: ULong): Int =
    wasiLibcPspSceRtcTickAddHours(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numHours.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddDays")
private external fun wasiLibcPspSceRtcTickAddDays(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddDays(destTick: MutPtr, srcTick: ConstPtr, numDays: ULong): Int =
    wasiLibcPspSceRtcTickAddDays(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numDays.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddWeeks")
private external fun wasiLibcPspSceRtcTickAddWeeks(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddWeeks(destTick: MutPtr, srcTick: ConstPtr, numWeeks: ULong): Int =
    wasiLibcPspSceRtcTickAddWeeks(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numWeeks.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddMonths")
private external fun wasiLibcPspSceRtcTickAddMonths(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddMonths(destTick: MutPtr, srcTick: ConstPtr, numMonths: ULong): Int =
    wasiLibcPspSceRtcTickAddMonths(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numMonths.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcTickAddYears")
private external fun wasiLibcPspSceRtcTickAddYears(p0: Int, p1: Int, p2: Long): Int

public actual fun sceRtcTickAddYears(destTick: MutPtr, srcTick: ConstPtr, numYears: ULong): Int =
    wasiLibcPspSceRtcTickAddYears(destTick.rawAddress.toInt(), srcTick.rawAddress.toInt(), numYears.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcSetTimeT")
private external fun wasiLibcPspSceRtcSetTimeT(p0: Int, p1: Int): Int

public actual fun sceRtcSetTimeT(date: MutPtr, time: UInt): Int =
    wasiLibcPspSceRtcSetTimeT(date.rawAddress.toInt(), time.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetTimeT")
private external fun wasiLibcPspSceRtcGetTimeT(p0: Int, p1: Int): Int

public actual fun sceRtcGetTimeT(date: ConstPtr, time: MutPtr): Int =
    wasiLibcPspSceRtcGetTimeT(date.rawAddress.toInt(), time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcSetTime64T")
private external fun wasiLibcPspSceRtcSetTime64T(p0: Int, p1: Long): Int

public actual fun sceRtcSetTime64T(date: MutPtr, time: ULong): Int =
    wasiLibcPspSceRtcSetTime64T(date.rawAddress.toInt(), time.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetTime64T")
private external fun wasiLibcPspSceRtcGetTime64T(p0: Int, p1: Int): Int

public actual fun sceRtcGetTime64T(date: ConstPtr, time: MutPtr): Int =
    wasiLibcPspSceRtcGetTime64T(date.rawAddress.toInt(), time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcSetDosTime")
private external fun wasiLibcPspSceRtcSetDosTime(p0: Int, p1: Int): Int

public actual fun sceRtcSetDosTime(date: MutPtr, dosTime: UInt): Int =
    wasiLibcPspSceRtcSetDosTime(date.rawAddress.toInt(), dosTime.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetDosTime")
private external fun wasiLibcPspSceRtcGetDosTime(p0: Int, p1: Int): Int

public actual fun sceRtcGetDosTime(date: MutPtr, dosTime: UInt): Int =
    wasiLibcPspSceRtcGetDosTime(date.rawAddress.toInt(), dosTime.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcSetWin32FileTime")
private external fun wasiLibcPspSceRtcSetWin32FileTime(p0: Int, p1: Int): Int

public actual fun sceRtcSetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    wasiLibcPspSceRtcSetWin32FileTime(date.rawAddress.toInt(), time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcGetWin32FileTime")
private external fun wasiLibcPspSceRtcGetWin32FileTime(p0: Int, p1: Int): Int

public actual fun sceRtcGetWin32FileTime(date: MutPtr, time: MutPtr): Int =
    wasiLibcPspSceRtcGetWin32FileTime(date.rawAddress.toInt(), time.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcParseDateTime")
private external fun wasiLibcPspSceRtcParseDateTime(p0: Int, p1: Int): Int

public actual fun sceRtcParseDateTime(destTick: MutPtr, dateString: ConstPtr): Int =
    wasiLibcPspSceRtcParseDateTime(destTick.rawAddress.toInt(), dateString.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcFormatRFC3339")
private external fun wasiLibcPspSceRtcFormatRFC3339(p0: Int, p1: Int, p2: Int): Int

public actual fun sceRtcFormatRFC3339(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    wasiLibcPspSceRtcFormatRFC3339(pszDateTime.rawAddress.toInt(), pUtc.rawAddress.toInt(), timeZoneMinutes)

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcFormatRFC3339LocalTime")
private external fun wasiLibcPspSceRtcFormatRFC3339LocalTime(p0: Int, p1: Int): Int

public actual fun sceRtcFormatRFC3339LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    wasiLibcPspSceRtcFormatRFC3339LocalTime(pszDateTime.rawAddress.toInt(), pUtc.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcParseRFC3339")
private external fun wasiLibcPspSceRtcParseRFC3339(p0: Int, p1: Int): Int

public actual fun sceRtcParseRFC3339(pUtc: MutPtr, pszDateTime: ConstPtr): Int =
    wasiLibcPspSceRtcParseRFC3339(pUtc.rawAddress.toInt(), pszDateTime.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcFormatRFC2822")
private external fun wasiLibcPspSceRtcFormatRFC2822(p0: Int, p1: Int, p2: Int): Int

public actual fun sceRtcFormatRFC2822(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int =
    wasiLibcPspSceRtcFormatRFC2822(pszDateTime.rawAddress.toInt(), pUtc.rawAddress.toInt(), timeZoneMinutes)

@kotlin.wasm.WasmImport("libc", "libcPspSceRtcFormatRFC2822LocalTime")
private external fun wasiLibcPspSceRtcFormatRFC2822LocalTime(p0: Int, p1: Int): Int

public actual fun sceRtcFormatRFC2822LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int =
    wasiLibcPspSceRtcFormatRFC2822LocalTime(pszDateTime.rawAddress.toInt(), pUtc.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoOpen")
private external fun wasiLibcPspSceIoOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoOpen(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid(wasiLibcPspSceIoOpen(file.rawAddress.toInt(), flags, permissions))

@kotlin.wasm.WasmImport("libc", "libcPspSceIoOpenAsync")
private external fun wasiLibcPspSceIoOpenAsync(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoOpenAsync(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid =
    SceUid(wasiLibcPspSceIoOpenAsync(file.rawAddress.toInt(), flags, permissions))

@kotlin.wasm.WasmImport("libc", "libcPspSceIoClose")
private external fun wasiLibcPspSceIoClose(p0: Int): Int

public actual fun sceIoClose(fd: SceUid): Int =
    wasiLibcPspSceIoClose(fd.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoCloseAsync")
private external fun wasiLibcPspSceIoCloseAsync(p0: Int): Int

public actual fun sceIoCloseAsync(fd: SceUid): Int =
    wasiLibcPspSceIoCloseAsync(fd.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoRead")
private external fun wasiLibcPspSceIoRead(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoRead(fd: SceUid, data: MutPtr, size: UInt): Int =
    wasiLibcPspSceIoRead(fd.value, data.rawAddress.toInt(), size.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoReadAsync")
private external fun wasiLibcPspSceIoReadAsync(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoReadAsync(fd: SceUid, data: MutPtr, size: UInt): Int =
    wasiLibcPspSceIoReadAsync(fd.value, data.rawAddress.toInt(), size.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoWrite")
private external fun wasiLibcPspSceIoWrite(p0: Int, p1: Int, p2: Long): Int

public actual fun sceIoWrite(fd: SceUid, data: ConstPtr, size: Usize): Int =
    wasiLibcPspSceIoWrite(fd.value, data.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoWriteAsync")
private external fun wasiLibcPspSceIoWriteAsync(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoWriteAsync(fd: SceUid, data: ConstPtr, size: UInt): Int =
    wasiLibcPspSceIoWriteAsync(fd.value, data.rawAddress.toInt(), size.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoLseek")
private external fun wasiLibcPspSceIoLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun sceIoLseek(fd: SceUid, offset: Long, whence: IoWhence): Long =
    wasiLibcPspSceIoLseek(fd.value, offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoLseekAsync")
private external fun wasiLibcPspSceIoLseekAsync(p0: Int, p1: Long, p2: Int): Int

public actual fun sceIoLseekAsync(fd: SceUid, offset: Long, whence: IoWhence): Int =
    wasiLibcPspSceIoLseekAsync(fd.value, offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoLseek32")
private external fun wasiLibcPspSceIoLseek32(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoLseek32(fd: SceUid, offset: Int, whence: IoWhence): Int =
    wasiLibcPspSceIoLseek32(fd.value, offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoLseek32Async")
private external fun wasiLibcPspSceIoLseek32Async(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoLseek32Async(fd: SceUid, offset: Int, whence: IoWhence): Int =
    wasiLibcPspSceIoLseek32Async(fd.value, offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoRemove")
private external fun wasiLibcPspSceIoRemove(p0: Int): Int

public actual fun sceIoRemove(file: ConstPtr): Int =
    wasiLibcPspSceIoRemove(file.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoMkdir")
private external fun wasiLibcPspSceIoMkdir(p0: Int, p1: Int): Int

public actual fun sceIoMkdir(dir: ConstPtr, mode: IoPermissions): Int =
    wasiLibcPspSceIoMkdir(dir.rawAddress.toInt(), mode)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoRmdir")
private external fun wasiLibcPspSceIoRmdir(p0: Int): Int

public actual fun sceIoRmdir(path: ConstPtr): Int =
    wasiLibcPspSceIoRmdir(path.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoChdir")
private external fun wasiLibcPspSceIoChdir(p0: Int): Int

public actual fun sceIoChdir(path: ConstPtr): Int =
    wasiLibcPspSceIoChdir(path.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoRename")
private external fun wasiLibcPspSceIoRename(p0: Int, p1: Int): Int

public actual fun sceIoRename(oldname: ConstPtr, newname: ConstPtr): Int =
    wasiLibcPspSceIoRename(oldname.rawAddress.toInt(), newname.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoDopen")
private external fun wasiLibcPspSceIoDopen(p0: Int): Int

public actual fun sceIoDopen(dirname: ConstPtr): SceUid =
    SceUid(wasiLibcPspSceIoDopen(dirname.rawAddress.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceIoDread")
private external fun wasiLibcPspSceIoDread(p0: Int, p1: Int): Int

public actual fun sceIoDread(fd: SceUid, dir: MutPtr): Int =
    wasiLibcPspSceIoDread(fd.value, dir.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoDclose")
private external fun wasiLibcPspSceIoDclose(p0: Int): Int

public actual fun sceIoDclose(fd: SceUid): Int =
    wasiLibcPspSceIoDclose(fd.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoDevctl")
private external fun wasiLibcPspSceIoDevctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceIoDevctl(dev: ConstPtr, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    wasiLibcPspSceIoDevctl(dev.rawAddress.toInt(), cmd.toInt(), indata.rawAddress.toInt(), inlen, outdata.rawAddress.toInt(), outlen)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoAssign")
private external fun wasiLibcPspSceIoAssign(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceIoAssign(dev1: ConstPtr, dev2: ConstPtr, dev3: ConstPtr, mode: IoAssignPerms, unk1: MutPtr, unk2: Int): Int =
    wasiLibcPspSceIoAssign(dev1.rawAddress.toInt(), dev2.rawAddress.toInt(), dev3.rawAddress.toInt(), mode.toInt(), unk1.rawAddress.toInt(), unk2)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoUnassign")
private external fun wasiLibcPspSceIoUnassign(p0: Int): Int

public actual fun sceIoUnassign(dev: ConstPtr): Int =
    wasiLibcPspSceIoUnassign(dev.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoGetstat")
private external fun wasiLibcPspSceIoGetstat(p0: Int, p1: Int): Int

public actual fun sceIoGetstat(file: ConstPtr, stat: MutPtr): Int =
    wasiLibcPspSceIoGetstat(file.rawAddress.toInt(), stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoChstat")
private external fun wasiLibcPspSceIoChstat(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoChstat(file: ConstPtr, stat: MutPtr, bits: Int): Int =
    wasiLibcPspSceIoChstat(file.rawAddress.toInt(), stat.rawAddress.toInt(), bits)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoIoctl")
private external fun wasiLibcPspSceIoIoctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceIoIoctl(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    wasiLibcPspSceIoIoctl(fd.value, cmd.toInt(), indata.rawAddress.toInt(), inlen, outdata.rawAddress.toInt(), outlen)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoIoctlAsync")
private external fun wasiLibcPspSceIoIoctlAsync(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceIoIoctlAsync(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int =
    wasiLibcPspSceIoIoctlAsync(fd.value, cmd.toInt(), indata.rawAddress.toInt(), inlen, outdata.rawAddress.toInt(), outlen)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoSync")
private external fun wasiLibcPspSceIoSync(p0: Int, p1: Int): Int

public actual fun sceIoSync(device: ConstPtr, unk: UInt): Int =
    wasiLibcPspSceIoSync(device.rawAddress.toInt(), unk.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoWaitAsync")
private external fun wasiLibcPspSceIoWaitAsync(p0: Int, p1: Int): Int

public actual fun sceIoWaitAsync(fd: SceUid, res: MutPtr): Int =
    wasiLibcPspSceIoWaitAsync(fd.value, res.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoWaitAsyncCB")
private external fun wasiLibcPspSceIoWaitAsyncCB(p0: Int, p1: Int): Int

public actual fun sceIoWaitAsyncCB(fd: SceUid, res: MutPtr): Int =
    wasiLibcPspSceIoWaitAsyncCB(fd.value, res.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoPollAsync")
private external fun wasiLibcPspSceIoPollAsync(p0: Int, p1: Int): Int

public actual fun sceIoPollAsync(fd: SceUid, res: MutPtr): Int =
    wasiLibcPspSceIoPollAsync(fd.value, res.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoGetAsyncStat")
private external fun wasiLibcPspSceIoGetAsyncStat(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoGetAsyncStat(fd: SceUid, poll: Int, res: MutPtr): Int =
    wasiLibcPspSceIoGetAsyncStat(fd.value, poll, res.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceIoCancel")
private external fun wasiLibcPspSceIoCancel(p0: Int): Int

public actual fun sceIoCancel(fd: SceUid): Int =
    wasiLibcPspSceIoCancel(fd.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoGetDevType")
private external fun wasiLibcPspSceIoGetDevType(p0: Int): Int

public actual fun sceIoGetDevType(fd: SceUid): Int =
    wasiLibcPspSceIoGetDevType(fd.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoChangeAsyncPriority")
private external fun wasiLibcPspSceIoChangeAsyncPriority(p0: Int, p1: Int): Int

public actual fun sceIoChangeAsyncPriority(fd: SceUid, pri: Int): Int =
    wasiLibcPspSceIoChangeAsyncPriority(fd.value, pri)

@kotlin.wasm.WasmImport("libc", "libcPspSceIoSetAsyncCallback")
private external fun wasiLibcPspSceIoSetAsyncCallback(p0: Int, p1: Int, p2: Int): Int

public actual fun sceIoSetAsyncCallback(fd: SceUid, cb: SceUid, argp: MutPtr): Int =
    wasiLibcPspSceIoSetAsyncCallback(fd.value, cb.value, argp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceJpegInitMJpeg")
private external fun wasiLibcPspSceJpegInitMJpeg(): Int

public actual fun sceJpegInitMJpeg(): Int =
    wasiLibcPspSceJpegInitMJpeg()

@kotlin.wasm.WasmImport("libc", "libcPspSceJpegFinishMJpeg")
private external fun wasiLibcPspSceJpegFinishMJpeg(): Int

public actual fun sceJpegFinishMJpeg(): Int =
    wasiLibcPspSceJpegFinishMJpeg()

@kotlin.wasm.WasmImport("libc", "libcPspSceJpegCreateMJpeg")
private external fun wasiLibcPspSceJpegCreateMJpeg(p0: Int, p1: Int): Int

public actual fun sceJpegCreateMJpeg(width: Int, height: Int): Int =
    wasiLibcPspSceJpegCreateMJpeg(width, height)

@kotlin.wasm.WasmImport("libc", "libcPspSceJpegDeleteMJpeg")
private external fun wasiLibcPspSceJpegDeleteMJpeg(): Int

public actual fun sceJpegDeleteMJpeg(): Int =
    wasiLibcPspSceJpegDeleteMJpeg()

@kotlin.wasm.WasmImport("libc", "libcPspSceJpegDecodeMJpeg")
private external fun wasiLibcPspSceJpegDecodeMJpeg(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun sceJpegDecodeMJpeg(jpegBuf: MutPtr, size: Usize, rgba: MutPtr, unk: UInt): Int =
    wasiLibcPspSceJpegDecodeMJpeg(jpegBuf.rawAddress.toInt(), size.toLong(), rgba.rawAddress.toInt(), unk.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdCheckMedium")
private external fun wasiLibcPspSceUmdCheckMedium(): Int

public actual fun sceUmdCheckMedium(): Int =
    wasiLibcPspSceUmdCheckMedium()

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdGetDiscInfo")
private external fun wasiLibcPspSceUmdGetDiscInfo(p0: Int): Int

public actual fun sceUmdGetDiscInfo(info: MutPtr): Int =
    wasiLibcPspSceUmdGetDiscInfo(info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdActivate")
private external fun wasiLibcPspSceUmdActivate(p0: Int, p1: Int): Int

public actual fun sceUmdActivate(unit: Int, drive: ConstPtr): Int =
    wasiLibcPspSceUmdActivate(unit, drive.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdDeactivate")
private external fun wasiLibcPspSceUmdDeactivate(p0: Int, p1: Int): Int

public actual fun sceUmdDeactivate(unit: Int, drive: ConstPtr): Int =
    wasiLibcPspSceUmdDeactivate(unit, drive.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdWaitDriveStat")
private external fun wasiLibcPspSceUmdWaitDriveStat(p0: Int): Int

public actual fun sceUmdWaitDriveStat(state: Int): Int =
    wasiLibcPspSceUmdWaitDriveStat(state)

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdWaitDriveStatWithTimer")
private external fun wasiLibcPspSceUmdWaitDriveStatWithTimer(p0: Int, p1: Int): Int

public actual fun sceUmdWaitDriveStatWithTimer(state: Int, timeout: UInt): Int =
    wasiLibcPspSceUmdWaitDriveStatWithTimer(state, timeout.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdWaitDriveStatCB")
private external fun wasiLibcPspSceUmdWaitDriveStatCB(p0: Int, p1: Int): Int

public actual fun sceUmdWaitDriveStatCB(state: Int, timeout: UInt): Int =
    wasiLibcPspSceUmdWaitDriveStatCB(state, timeout.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdCancelWaitDriveStat")
private external fun wasiLibcPspSceUmdCancelWaitDriveStat(): Int

public actual fun sceUmdCancelWaitDriveStat(): Int =
    wasiLibcPspSceUmdCancelWaitDriveStat()

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdGetDriveStat")
private external fun wasiLibcPspSceUmdGetDriveStat(): Int

public actual fun sceUmdGetDriveStat(): Int =
    wasiLibcPspSceUmdGetDriveStat()

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdGetErrorStat")
private external fun wasiLibcPspSceUmdGetErrorStat(): Int

public actual fun sceUmdGetErrorStat(): Int =
    wasiLibcPspSceUmdGetErrorStat()

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdRegisterUMDCallBack")
private external fun wasiLibcPspSceUmdRegisterUMDCallBack(p0: Int): Int

public actual fun sceUmdRegisterUMDCallBack(cbid: Int): Int =
    wasiLibcPspSceUmdRegisterUMDCallBack(cbid)

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdUnRegisterUMDCallBack")
private external fun wasiLibcPspSceUmdUnRegisterUMDCallBack(p0: Int): Int

public actual fun sceUmdUnRegisterUMDCallBack(cbid: Int): Int =
    wasiLibcPspSceUmdUnRegisterUMDCallBack(cbid)

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdReplacePermit")
private external fun wasiLibcPspSceUmdReplacePermit(): Int

public actual fun sceUmdReplacePermit(): Int =
    wasiLibcPspSceUmdReplacePermit()

@kotlin.wasm.WasmImport("libc", "libcPspSceUmdReplaceProhibit")
private external fun wasiLibcPspSceUmdReplaceProhibit(): Int

public actual fun sceUmdReplaceProhibit(): Int =
    wasiLibcPspSceUmdReplaceProhibit()

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegInit")
private external fun wasiLibcPspSceMpegInit(): Int

public actual fun sceMpegInit(): Int =
    wasiLibcPspSceMpegInit()

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegFinish")
private external fun wasiLibcPspSceMpegFinish()

public actual fun sceMpegFinish() {
    wasiLibcPspSceMpegFinish()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegRingbufferQueryMemSize")
private external fun wasiLibcPspSceMpegRingbufferQueryMemSize(p0: Int): Int

public actual fun sceMpegRingbufferQueryMemSize(packets: Int): Int =
    wasiLibcPspSceMpegRingbufferQueryMemSize(packets)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegRingbufferConstruct")
private external fun wasiLibcPspSceMpegRingbufferConstruct(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceMpegRingbufferConstruct(ringbuffer: MutPtr, packets: Int, data: MutPtr, size: Int, callback: CFnPtr?, cbParam: MutPtr): Int =
    wasiLibcPspSceMpegRingbufferConstruct(ringbuffer.rawAddress.toInt(), packets, data.rawAddress.toInt(), size, (callback?.rawAddress ?: 0L).toInt(), cbParam.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegRingbufferDestruct")
private external fun wasiLibcPspSceMpegRingbufferDestruct(p0: Int)

public actual fun sceMpegRingbufferDestruct(ringbuffer: MutPtr) {
    wasiLibcPspSceMpegRingbufferDestruct(ringbuffer.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegRingbufferAvailableSize")
private external fun wasiLibcPspSceMpegRingbufferAvailableSize(p0: Int): Int

public actual fun sceMpegRingbufferAvailableSize(ringbuffer: MutPtr): Int =
    wasiLibcPspSceMpegRingbufferAvailableSize(ringbuffer.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegRingbufferPut")
private external fun wasiLibcPspSceMpegRingbufferPut(p0: Int, p1: Int, p2: Int): Int

public actual fun sceMpegRingbufferPut(ringbuffer: MutPtr, numPackets: Int, available: Int): Int =
    wasiLibcPspSceMpegRingbufferPut(ringbuffer.rawAddress.toInt(), numPackets, available)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegQueryMemSize")
private external fun wasiLibcPspSceMpegQueryMemSize(p0: Int): Int

public actual fun sceMpegQueryMemSize(unk: Int): Int =
    wasiLibcPspSceMpegQueryMemSize(unk)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegCreate")
private external fun wasiLibcPspSceMpegCreate(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun sceMpegCreate(handle: SceMpeg, data: MutPtr, size: Int, ringbuffer: MutPtr, frameWidth: Int, unk1: Int, unk2: Int): Int =
    wasiLibcPspSceMpegCreate(handle.value.rawAddress.toInt(), data.rawAddress.toInt(), size, ringbuffer.rawAddress.toInt(), frameWidth, unk1, unk2)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegDelete")
private external fun wasiLibcPspSceMpegDelete(p0: Int)

public actual fun sceMpegDelete(handle: SceMpeg) {
    wasiLibcPspSceMpegDelete(handle.value.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegQueryStreamOffset")
private external fun wasiLibcPspSceMpegQueryStreamOffset(p0: Int, p1: Int, p2: Int): Int

public actual fun sceMpegQueryStreamOffset(handle: SceMpeg, buffer: MutPtr, offset: MutPtr): Int =
    wasiLibcPspSceMpegQueryStreamOffset(handle.value.rawAddress.toInt(), buffer.rawAddress.toInt(), offset.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegQueryStreamSize")
private external fun wasiLibcPspSceMpegQueryStreamSize(p0: Int, p1: Int): Int

public actual fun sceMpegQueryStreamSize(buffer: MutPtr, size: MutPtr): Int =
    wasiLibcPspSceMpegQueryStreamSize(buffer.rawAddress.toInt(), size.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegRegistStream")
private external fun wasiLibcPspSceMpegRegistStream(p0: Int, p1: Int, p2: Int): Int

public actual fun sceMpegRegistStream(handle: SceMpeg, streamId: Int, unk: Int): SceMpegStream =
    SceMpegStream(MutPtr(wasiLibcPspSceMpegRegistStream(handle.value.rawAddress.toInt(), streamId, unk).toUInt().toLong()))

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegUnRegistStream")
private external fun wasiLibcPspSceMpegUnRegistStream(p0: Int, p1: Int)

public actual fun sceMpegUnRegistStream(handle: SceMpeg, stream: SceMpegStream) {
    wasiLibcPspSceMpegUnRegistStream(handle.value.rawAddress.toInt(), stream.value.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegFlushAllStream")
private external fun wasiLibcPspSceMpegFlushAllStream(p0: Int): Int

public actual fun sceMpegFlushAllStream(handle: SceMpeg): Int =
    wasiLibcPspSceMpegFlushAllStream(handle.value.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegMallocAvcEsBuf")
private external fun wasiLibcPspSceMpegMallocAvcEsBuf(p0: Int): Int

public actual fun sceMpegMallocAvcEsBuf(handle: SceMpeg): MutPtr =
    MutPtr(wasiLibcPspSceMpegMallocAvcEsBuf(handle.value.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegFreeAvcEsBuf")
private external fun wasiLibcPspSceMpegFreeAvcEsBuf(p0: Int, p1: Int)

public actual fun sceMpegFreeAvcEsBuf(handle: SceMpeg, buf: MutPtr) {
    wasiLibcPspSceMpegFreeAvcEsBuf(handle.value.rawAddress.toInt(), buf.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegQueryAtracEsSize")
private external fun wasiLibcPspSceMpegQueryAtracEsSize(p0: Int, p1: Int, p2: Int): Int

public actual fun sceMpegQueryAtracEsSize(handle: SceMpeg, esSize: MutPtr, outSize: MutPtr): Int =
    wasiLibcPspSceMpegQueryAtracEsSize(handle.value.rawAddress.toInt(), esSize.rawAddress.toInt(), outSize.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegInitAu")
private external fun wasiLibcPspSceMpegInitAu(p0: Int, p1: Int, p2: Int): Int

public actual fun sceMpegInitAu(handle: SceMpeg, esBuffer: MutPtr, au: MutPtr): Int =
    wasiLibcPspSceMpegInitAu(handle.value.rawAddress.toInt(), esBuffer.rawAddress.toInt(), au.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegGetAvcAu")
private external fun wasiLibcPspSceMpegGetAvcAu(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceMpegGetAvcAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    wasiLibcPspSceMpegGetAvcAu(handle.value.rawAddress.toInt(), stream.value.rawAddress.toInt(), au.rawAddress.toInt(), unk.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegAvcDecodeMode")
private external fun wasiLibcPspSceMpegAvcDecodeMode(p0: Int, p1: Int): Int

public actual fun sceMpegAvcDecodeMode(handle: SceMpeg, mode: MutPtr): Int =
    wasiLibcPspSceMpegAvcDecodeMode(handle.value.rawAddress.toInt(), mode.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegAvcDecode")
private external fun wasiLibcPspSceMpegAvcDecode(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceMpegAvcDecode(handle: SceMpeg, au: MutPtr, iframeWidth: Int, buffer: MutPtr, init: MutPtr): Int =
    wasiLibcPspSceMpegAvcDecode(handle.value.rawAddress.toInt(), au.rawAddress.toInt(), iframeWidth, buffer.rawAddress.toInt(), init.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegAvcDecodeStop")
private external fun wasiLibcPspSceMpegAvcDecodeStop(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceMpegAvcDecodeStop(handle: SceMpeg, frameWidth: Int, buffer: MutPtr, status: MutPtr): Int =
    wasiLibcPspSceMpegAvcDecodeStop(handle.value.rawAddress.toInt(), frameWidth, buffer.rawAddress.toInt(), status.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegGetAtracAu")
private external fun wasiLibcPspSceMpegGetAtracAu(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceMpegGetAtracAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int =
    wasiLibcPspSceMpegGetAtracAu(handle.value.rawAddress.toInt(), stream.value.rawAddress.toInt(), au.rawAddress.toInt(), unk.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegAtracDecode")
private external fun wasiLibcPspSceMpegAtracDecode(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceMpegAtracDecode(handle: SceMpeg, au: MutPtr, buffer: MutPtr, init: Int): Int =
    wasiLibcPspSceMpegAtracDecode(handle.value.rawAddress.toInt(), au.rawAddress.toInt(), buffer.rawAddress.toInt(), init)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegBaseYCrCbCopyVme")
private external fun wasiLibcPspSceMpegBaseYCrCbCopyVme(p0: Int, p1: Int, p2: Int): Int

public actual fun sceMpegBaseYCrCbCopyVme(yuvBuffer: MutPtr, buffer: MutPtr, type: Int): Int =
    wasiLibcPspSceMpegBaseYCrCbCopyVme(yuvBuffer.rawAddress.toInt(), buffer.rawAddress.toInt(), type)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegBaseCscInit")
private external fun wasiLibcPspSceMpegBaseCscInit(p0: Int): Int

public actual fun sceMpegBaseCscInit(width: Int): Int =
    wasiLibcPspSceMpegBaseCscInit(width)

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegBaseCscVme")
private external fun wasiLibcPspSceMpegBaseCscVme(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceMpegBaseCscVme(rgbBuffer: MutPtr, rgbBuffer2: MutPtr, width: Int, yCrCbBuffer: MutPtr): Int =
    wasiLibcPspSceMpegBaseCscVme(rgbBuffer.rawAddress.toInt(), rgbBuffer2.rawAddress.toInt(), width, yCrCbBuffer.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMpegbaseBea18f91")
private external fun wasiLibcPspSceMpegbaseBea18f91(p0: Int): Int

public actual fun sceMpegbaseBea18f91(lli: MutPtr): Int =
    wasiLibcPspSceMpegbaseBea18f91(lli.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHprmPeekCurrentKey")
private external fun wasiLibcPspSceHprmPeekCurrentKey(p0: Int): Int

public actual fun sceHprmPeekCurrentKey(key: MutPtr): Int =
    wasiLibcPspSceHprmPeekCurrentKey(key.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHprmPeekLatch")
private external fun wasiLibcPspSceHprmPeekLatch(p0: Int): Int

public actual fun sceHprmPeekLatch(latch: MutPtr): Int =
    wasiLibcPspSceHprmPeekLatch(latch.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHprmReadLatch")
private external fun wasiLibcPspSceHprmReadLatch(p0: Int): Int

public actual fun sceHprmReadLatch(latch: MutPtr): Int =
    wasiLibcPspSceHprmReadLatch(latch.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHprmIsHeadphoneExist")
private external fun wasiLibcPspSceHprmIsHeadphoneExist(): Int

public actual fun sceHprmIsHeadphoneExist(): Int =
    wasiLibcPspSceHprmIsHeadphoneExist()

@kotlin.wasm.WasmImport("libc", "libcPspSceHprmIsRemoteExist")
private external fun wasiLibcPspSceHprmIsRemoteExist(): Int

public actual fun sceHprmIsRemoteExist(): Int =
    wasiLibcPspSceHprmIsRemoteExist()

@kotlin.wasm.WasmImport("libc", "libcPspSceHprmIsMicrophoneExist")
private external fun wasiLibcPspSceHprmIsMicrophoneExist(): Int

public actual fun sceHprmIsMicrophoneExist(): Int =
    wasiLibcPspSceHprmIsMicrophoneExist()

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDepthBuffer")
private external fun wasiLibcPspSceGuDepthBuffer(p0: Int, p1: Int)

public actual fun sceGuDepthBuffer(zbp: MutPtr, zbw: Int) {
    wasiLibcPspSceGuDepthBuffer(zbp.rawAddress.toInt(), zbw)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDispBuffer")
private external fun wasiLibcPspSceGuDispBuffer(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuDispBuffer(width: Int, height: Int, dispbp: MutPtr, dispbw: Int) {
    wasiLibcPspSceGuDispBuffer(width, height, dispbp.rawAddress.toInt(), dispbw)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDrawBuffer")
private external fun wasiLibcPspSceGuDrawBuffer(p0: Int, p1: Int, p2: Int)

public actual fun sceGuDrawBuffer(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    wasiLibcPspSceGuDrawBuffer(psm.toInt(), fbp.rawAddress.toInt(), fbw)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDrawBufferList")
private external fun wasiLibcPspSceGuDrawBufferList(p0: Int, p1: Int, p2: Int)

public actual fun sceGuDrawBufferList(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int) {
    wasiLibcPspSceGuDrawBufferList(psm.toInt(), fbp.rawAddress.toInt(), fbw)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDisplay")
private external fun wasiLibcPspSceGuDisplay(p0: Int): Int

public actual fun sceGuDisplay(state: Boolean): Boolean =
    (wasiLibcPspSceGuDisplay(if (state) 1 else 0) != 0)

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDepthFunc")
private external fun wasiLibcPspSceGuDepthFunc(p0: Int)

public actual fun sceGuDepthFunc(function: DepthFunc) {
    wasiLibcPspSceGuDepthFunc(function.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDepthMask")
private external fun wasiLibcPspSceGuDepthMask(p0: Int)

public actual fun sceGuDepthMask(mask: Int) {
    wasiLibcPspSceGuDepthMask(mask)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDepthOffset")
private external fun wasiLibcPspSceGuDepthOffset(p0: Int)

public actual fun sceGuDepthOffset(offset: Int) {
    wasiLibcPspSceGuDepthOffset(offset)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDepthRange")
private external fun wasiLibcPspSceGuDepthRange(p0: Int, p1: Int)

public actual fun sceGuDepthRange(near: Int, far: Int) {
    wasiLibcPspSceGuDepthRange(near, far)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuFog")
private external fun wasiLibcPspSceGuFog(p0: Float, p1: Float, p2: Int)

public actual fun sceGuFog(near: Float, far: Float, color: UInt) {
    wasiLibcPspSceGuFog(near, far, color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuInit")
private external fun wasiLibcPspSceGuInit()

public actual fun sceGuInit() {
    wasiLibcPspSceGuInit()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTerm")
private external fun wasiLibcPspSceGuTerm()

public actual fun sceGuTerm() {
    wasiLibcPspSceGuTerm()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuBreak")
private external fun wasiLibcPspSceGuBreak(p0: Int)

public actual fun sceGuBreak(mode: Int) {
    wasiLibcPspSceGuBreak(mode)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuContinue")
private external fun wasiLibcPspSceGuContinue()

public actual fun sceGuContinue() {
    wasiLibcPspSceGuContinue()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSetCallback")
private external fun wasiLibcPspSceGuSetCallback(p0: Int, p1: Int): Int

public actual fun sceGuSetCallback(signal: GuCallbackId, callback: CFnPtr?): CFnPtr? =
    (wasiLibcPspSceGuSetCallback(signal.toInt(), (callback?.rawAddress ?: 0L).toInt()).toUInt().toLong()).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSignal")
private external fun wasiLibcPspSceGuSignal(p0: Int, p1: Int)

public actual fun sceGuSignal(behavior: SignalBehavior, signal: Int) {
    wasiLibcPspSceGuSignal(behavior.toInt(), signal)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSendCommandf")
private external fun wasiLibcPspSceGuSendCommandf(p0: Int, p1: Float)

public actual fun sceGuSendCommandf(cmd: GeCommand, argument: Float) {
    wasiLibcPspSceGuSendCommandf(cmd.toInt(), argument)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSendCommandi")
private external fun wasiLibcPspSceGuSendCommandi(p0: Int, p1: Int)

public actual fun sceGuSendCommandi(cmd: GeCommand, argument: Int) {
    wasiLibcPspSceGuSendCommandi(cmd.toInt(), argument)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuGetMemory")
private external fun wasiLibcPspSceGuGetMemory(p0: Int): Int

public actual fun sceGuGetMemory(size: Int): MutPtr =
    MutPtr(wasiLibcPspSceGuGetMemory(size).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceGuStart")
private external fun wasiLibcPspSceGuStart(p0: Int, p1: Int)

public actual fun sceGuStart(contextType: GuContextType, list: MutPtr) {
    wasiLibcPspSceGuStart(contextType.toInt(), list.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuFinish")
private external fun wasiLibcPspSceGuFinish(): Int

public actual fun sceGuFinish(): Int =
    wasiLibcPspSceGuFinish()

@kotlin.wasm.WasmImport("libc", "libcPspSceGuFinishId")
private external fun wasiLibcPspSceGuFinishId(p0: Int): Int

public actual fun sceGuFinishId(id: UInt): Int =
    wasiLibcPspSceGuFinishId(id.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceGuCallList")
private external fun wasiLibcPspSceGuCallList(p0: Int)

public actual fun sceGuCallList(list: ConstPtr) {
    wasiLibcPspSceGuCallList(list.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuCallMode")
private external fun wasiLibcPspSceGuCallMode(p0: Int)

public actual fun sceGuCallMode(mode: Int) {
    wasiLibcPspSceGuCallMode(mode)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuCheckList")
private external fun wasiLibcPspSceGuCheckList(): Int

public actual fun sceGuCheckList(): Int =
    wasiLibcPspSceGuCheckList()

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSendList")
private external fun wasiLibcPspSceGuSendList(p0: Int, p1: Int, p2: Int)

public actual fun sceGuSendList(mode: GuQueueMode, list: ConstPtr, context: MutPtr) {
    wasiLibcPspSceGuSendList(mode.toInt(), list.rawAddress.toInt(), context.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSwapBuffers")
private external fun wasiLibcPspSceGuSwapBuffers(): Int

public actual fun sceGuSwapBuffers(): MutPtr =
    MutPtr(wasiLibcPspSceGuSwapBuffers().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSync")
private external fun wasiLibcPspSceGuSync(p0: Int, p1: Int): Int

public actual fun sceGuSync(mode: GuSyncMode, behavior: GuSyncBehavior): GeListState =
    GeListState.fromValue(wasiLibcPspSceGuSync(mode.toInt(), behavior.toInt()))

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDrawArray")
private external fun wasiLibcPspSceGuDrawArray(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun sceGuDrawArray(prim: GuPrimitive, vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGuDrawArray(prim.toInt(), vtype, count, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuBeginObject")
private external fun wasiLibcPspSceGuBeginObject(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuBeginObject(vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGuBeginObject(vtype, count, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuEndObject")
private external fun wasiLibcPspSceGuEndObject()

public actual fun sceGuEndObject() {
    wasiLibcPspSceGuEndObject()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSetStatus")
private external fun wasiLibcPspSceGuSetStatus(p0: Int, p1: Int)

public actual fun sceGuSetStatus(state: GuState, status: Int) {
    wasiLibcPspSceGuSetStatus(state.toInt(), status)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuGetStatus")
private external fun wasiLibcPspSceGuGetStatus(p0: Int): Int

public actual fun sceGuGetStatus(state: GuState): Boolean =
    (wasiLibcPspSceGuGetStatus(state.toInt()) != 0)

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSetAllStatus")
private external fun wasiLibcPspSceGuSetAllStatus(p0: Int)

public actual fun sceGuSetAllStatus(status: Int) {
    wasiLibcPspSceGuSetAllStatus(status)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuGetAllStatus")
private external fun wasiLibcPspSceGuGetAllStatus(): Int

public actual fun sceGuGetAllStatus(): Int =
    wasiLibcPspSceGuGetAllStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceGuEnable")
private external fun wasiLibcPspSceGuEnable(p0: Int)

public actual fun sceGuEnable(state: GuState) {
    wasiLibcPspSceGuEnable(state.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDisable")
private external fun wasiLibcPspSceGuDisable(p0: Int)

public actual fun sceGuDisable(state: GuState) {
    wasiLibcPspSceGuDisable(state.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuLight")
private external fun wasiLibcPspSceGuLight(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuLight(light: Int, type: LightType, components: Int, position: ScePspFVector3) {
    val positionLayout = ScePspFVector3.TYPE_LAYOUT
    val positionSize = maxOf(1L, positionLayout.sizeBytes)
    val positionAlign = maxOf(1L, positionLayout.alignBytes)
    var positionAddr = 0L
    try {
        positionAddr = kmAlloc(positionSize, positionAlign)
        positionLayout.writeNative(positionAddr, position)
        wasiLibcPspSceGuLight(light, type.toInt(), components, positionAddr.toInt())
    } finally {
        if (positionAddr != 0L) kmDealloc(positionAddr, positionSize, positionAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuLightAtt")
private external fun wasiLibcPspSceGuLightAtt(p0: Int, p1: Float, p2: Float, p3: Float)

public actual fun sceGuLightAtt(light: Int, atten0: Float, atten1: Float, atten2: Float) {
    wasiLibcPspSceGuLightAtt(light, atten0, atten1, atten2)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuLightColor")
private external fun wasiLibcPspSceGuLightColor(p0: Int, p1: Int, p2: Int)

public actual fun sceGuLightColor(light: Int, component: Int, color: UInt) {
    wasiLibcPspSceGuLightColor(light, component, color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuLightMode")
private external fun wasiLibcPspSceGuLightMode(p0: Int)

public actual fun sceGuLightMode(mode: LightMode) {
    wasiLibcPspSceGuLightMode(mode.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuLightSpot")
private external fun wasiLibcPspSceGuLightSpot(p0: Int, p1: Int, p2: Float, p3: Float)

public actual fun sceGuLightSpot(light: Int, direction: ScePspFVector3, exponent: Float, cutoff: Float) {
    val directionLayout = ScePspFVector3.TYPE_LAYOUT
    val directionSize = maxOf(1L, directionLayout.sizeBytes)
    val directionAlign = maxOf(1L, directionLayout.alignBytes)
    var directionAddr = 0L
    try {
        directionAddr = kmAlloc(directionSize, directionAlign)
        directionLayout.writeNative(directionAddr, direction)
        wasiLibcPspSceGuLightSpot(light, directionAddr.toInt(), exponent, cutoff)
    } finally {
        if (directionAddr != 0L) kmDealloc(directionAddr, directionSize, directionAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuClear")
private external fun wasiLibcPspSceGuClear(p0: Int)

public actual fun sceGuClear(flags: Int) {
    wasiLibcPspSceGuClear(flags)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuClearColor")
private external fun wasiLibcPspSceGuClearColor(p0: Int)

public actual fun sceGuClearColor(color: UInt) {
    wasiLibcPspSceGuClearColor(color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuClearDepth")
private external fun wasiLibcPspSceGuClearDepth(p0: Int)

public actual fun sceGuClearDepth(depth: UInt) {
    wasiLibcPspSceGuClearDepth(depth.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuClearStencil")
private external fun wasiLibcPspSceGuClearStencil(p0: Int)

public actual fun sceGuClearStencil(stencil: UInt) {
    wasiLibcPspSceGuClearStencil(stencil.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuPixelMask")
private external fun wasiLibcPspSceGuPixelMask(p0: Int)

public actual fun sceGuPixelMask(mask: UInt) {
    wasiLibcPspSceGuPixelMask(mask.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuColor")
private external fun wasiLibcPspSceGuColor(p0: Int)

public actual fun sceGuColor(color: UInt) {
    wasiLibcPspSceGuColor(color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuColorFunc")
private external fun wasiLibcPspSceGuColorFunc(p0: Int, p1: Int, p2: Int)

public actual fun sceGuColorFunc(func: ColorFunc, color: UInt, mask: UInt) {
    wasiLibcPspSceGuColorFunc(func.toInt(), color.toInt(), mask.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuColorMaterial")
private external fun wasiLibcPspSceGuColorMaterial(p0: Int)

public actual fun sceGuColorMaterial(components: Int) {
    wasiLibcPspSceGuColorMaterial(components)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuAlphaFunc")
private external fun wasiLibcPspSceGuAlphaFunc(p0: Int, p1: Int, p2: Int)

public actual fun sceGuAlphaFunc(func: AlphaFunc, value: Int, mask: Int) {
    wasiLibcPspSceGuAlphaFunc(func.toInt(), value, mask)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuAmbient")
private external fun wasiLibcPspSceGuAmbient(p0: Int)

public actual fun sceGuAmbient(color: UInt) {
    wasiLibcPspSceGuAmbient(color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuAmbientColor")
private external fun wasiLibcPspSceGuAmbientColor(p0: Int)

public actual fun sceGuAmbientColor(color: UInt) {
    wasiLibcPspSceGuAmbientColor(color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuBlendFunc")
private external fun wasiLibcPspSceGuBlendFunc(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun sceGuBlendFunc(op: BlendOp, src: BlendSrc, dest: BlendDst, srcFix: UInt, destFix: UInt) {
    wasiLibcPspSceGuBlendFunc(op.toInt(), src.toInt(), dest.toInt(), srcFix.toInt(), destFix.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuMaterial")
private external fun wasiLibcPspSceGuMaterial(p0: Int, p1: Int)

public actual fun sceGuMaterial(components: Int, color: UInt) {
    wasiLibcPspSceGuMaterial(components, color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuModelColor")
private external fun wasiLibcPspSceGuModelColor(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuModelColor(emissive: UInt, ambient: UInt, diffuse: UInt, specular: UInt) {
    wasiLibcPspSceGuModelColor(emissive.toInt(), ambient.toInt(), diffuse.toInt(), specular.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuStencilFunc")
private external fun wasiLibcPspSceGuStencilFunc(p0: Int, p1: Int, p2: Int)

public actual fun sceGuStencilFunc(func: StencilFunc, ref: Int, mask: Int) {
    wasiLibcPspSceGuStencilFunc(func.toInt(), ref, mask)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuStencilOp")
private external fun wasiLibcPspSceGuStencilOp(p0: Int, p1: Int, p2: Int)

public actual fun sceGuStencilOp(fail: StencilOperation, zfail: StencilOperation, zpass: StencilOperation) {
    wasiLibcPspSceGuStencilOp(fail.toInt(), zfail.toInt(), zpass.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSpecular")
private external fun wasiLibcPspSceGuSpecular(p0: Float)

public actual fun sceGuSpecular(power: Float) {
    wasiLibcPspSceGuSpecular(power)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuFrontFace")
private external fun wasiLibcPspSceGuFrontFace(p0: Int)

public actual fun sceGuFrontFace(order: FrontFaceDirection) {
    wasiLibcPspSceGuFrontFace(order.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuLogicalOp")
private external fun wasiLibcPspSceGuLogicalOp(p0: Int)

public actual fun sceGuLogicalOp(op: LogicalOperation) {
    wasiLibcPspSceGuLogicalOp(op.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSetDither")
private external fun wasiLibcPspSceGuSetDither(p0: Int)

public actual fun sceGuSetDither(matrix: ScePspIMatrix4) {
    val matrixLayout = ScePspIMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        wasiLibcPspSceGuSetDither(matrixAddr.toInt())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuShadeModel")
private external fun wasiLibcPspSceGuShadeModel(p0: Int)

public actual fun sceGuShadeModel(mode: ShadingModel) {
    wasiLibcPspSceGuShadeModel(mode.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuCopyImage")
private external fun wasiLibcPspSceGuCopyImage(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: Int, p9: Int, p10: Int)

public actual fun sceGuCopyImage(psm: DisplayPixelFormat, sx: Int, sy: Int, width: Int, height: Int, srcw: Int, src: MutPtr, dx: Int, dy: Int, destw: Int, dest: MutPtr) {
    wasiLibcPspSceGuCopyImage(psm.toInt(), sx, sy, width, height, srcw, src.rawAddress.toInt(), dx, dy, destw, dest.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexEnvColor")
private external fun wasiLibcPspSceGuTexEnvColor(p0: Int)

public actual fun sceGuTexEnvColor(color: UInt) {
    wasiLibcPspSceGuTexEnvColor(color.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexFilter")
private external fun wasiLibcPspSceGuTexFilter(p0: Int, p1: Int)

public actual fun sceGuTexFilter(min: TextureFilter, mag: TextureFilter) {
    wasiLibcPspSceGuTexFilter(min.toInt(), mag.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexFlush")
private external fun wasiLibcPspSceGuTexFlush()

public actual fun sceGuTexFlush() {
    wasiLibcPspSceGuTexFlush()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexFunc")
private external fun wasiLibcPspSceGuTexFunc(p0: Int, p1: Int)

public actual fun sceGuTexFunc(tfx: TextureEffect, tcc: TextureColorComponent) {
    wasiLibcPspSceGuTexFunc(tfx.toInt(), tcc.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexImage")
private external fun wasiLibcPspSceGuTexImage(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun sceGuTexImage(mipmap: MipmapLevel, width: Int, height: Int, tbw: Int, tbp: ConstPtr) {
    wasiLibcPspSceGuTexImage(mipmap.toInt(), width, height, tbw, tbp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexLevelMode")
private external fun wasiLibcPspSceGuTexLevelMode(p0: Int, p1: Float)

public actual fun sceGuTexLevelMode(mode: TextureLevelMode, bias: Float) {
    wasiLibcPspSceGuTexLevelMode(mode.toInt(), bias)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexMapMode")
private external fun wasiLibcPspSceGuTexMapMode(p0: Int, p1: Int, p2: Int)

public actual fun sceGuTexMapMode(mode: TextureMapMode, a1: UInt, a2: UInt) {
    wasiLibcPspSceGuTexMapMode(mode.toInt(), a1.toInt(), a2.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexMode")
private external fun wasiLibcPspSceGuTexMode(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuTexMode(tpsm: TexturePixelFormat, maxmips: Int, a2: Int, swizzle: Int) {
    wasiLibcPspSceGuTexMode(tpsm.toInt(), maxmips, a2, swizzle)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexOffset")
private external fun wasiLibcPspSceGuTexOffset(p0: Float, p1: Float)

public actual fun sceGuTexOffset(u: Float, v: Float) {
    wasiLibcPspSceGuTexOffset(u, v)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexProjMapMode")
private external fun wasiLibcPspSceGuTexProjMapMode(p0: Int)

public actual fun sceGuTexProjMapMode(mode: TextureProjectionMapMode) {
    wasiLibcPspSceGuTexProjMapMode(mode.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexScale")
private external fun wasiLibcPspSceGuTexScale(p0: Float, p1: Float)

public actual fun sceGuTexScale(u: Float, v: Float) {
    wasiLibcPspSceGuTexScale(u, v)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexSlope")
private external fun wasiLibcPspSceGuTexSlope(p0: Float)

public actual fun sceGuTexSlope(slope: Float) {
    wasiLibcPspSceGuTexSlope(slope)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexSync")
private external fun wasiLibcPspSceGuTexSync()

public actual fun sceGuTexSync() {
    wasiLibcPspSceGuTexSync()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuTexWrap")
private external fun wasiLibcPspSceGuTexWrap(p0: Int, p1: Int)

public actual fun sceGuTexWrap(u: GuTexWrapMode, v: GuTexWrapMode) {
    wasiLibcPspSceGuTexWrap(u.toInt(), v.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuClutLoad")
private external fun wasiLibcPspSceGuClutLoad(p0: Int, p1: Int)

public actual fun sceGuClutLoad(numBlocks: Int, cbp: ConstPtr) {
    wasiLibcPspSceGuClutLoad(numBlocks, cbp.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuClutMode")
private external fun wasiLibcPspSceGuClutMode(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuClutMode(cpsm: ClutPixelFormat, shift: UInt, mask: UInt, a3: UInt) {
    wasiLibcPspSceGuClutMode(cpsm.toInt(), shift.toInt(), mask.toInt(), a3.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuOffset")
private external fun wasiLibcPspSceGuOffset(p0: Int, p1: Int)

public actual fun sceGuOffset(x: UInt, y: UInt) {
    wasiLibcPspSceGuOffset(x.toInt(), y.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuScissor")
private external fun wasiLibcPspSceGuScissor(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuScissor(x: Int, y: Int, w: Int, h: Int) {
    wasiLibcPspSceGuScissor(x, y, w, h)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuViewport")
private external fun wasiLibcPspSceGuViewport(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun sceGuViewport(cx: Int, cy: Int, width: Int, height: Int) {
    wasiLibcPspSceGuViewport(cx, cy, width, height)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDrawBezier")
private external fun wasiLibcPspSceGuDrawBezier(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun sceGuDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGuDrawBezier(vType, uCount, vCount, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuPatchDivide")
private external fun wasiLibcPspSceGuPatchDivide(p0: Int, p1: Int)

public actual fun sceGuPatchDivide(ulevel: UInt, vlevel: UInt) {
    wasiLibcPspSceGuPatchDivide(ulevel.toInt(), vlevel.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuPatchFrontFace")
private external fun wasiLibcPspSceGuPatchFrontFace(p0: Int)

public actual fun sceGuPatchFrontFace(a0: UInt) {
    wasiLibcPspSceGuPatchFrontFace(a0.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuPatchPrim")
private external fun wasiLibcPspSceGuPatchPrim(p0: Int)

public actual fun sceGuPatchPrim(prim: PatchPrimitive) {
    wasiLibcPspSceGuPatchPrim(prim.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDrawSpline")
private external fun wasiLibcPspSceGuDrawSpline(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int)

public actual fun sceGuDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGuDrawSpline(vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuSetMatrix")
private external fun wasiLibcPspSceGuSetMatrix(p0: Int, p1: Int)

public actual fun sceGuSetMatrix(type: MatrixMode, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        wasiLibcPspSceGuSetMatrix(type.toInt(), matrixAddr.toInt())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuBoneMatrix")
private external fun wasiLibcPspSceGuBoneMatrix(p0: Int, p1: Int)

public actual fun sceGuBoneMatrix(index: UInt, matrix: ScePspFMatrix4) {
    val matrixLayout = ScePspFMatrix4.TYPE_LAYOUT
    val matrixSize = maxOf(1L, matrixLayout.sizeBytes)
    val matrixAlign = maxOf(1L, matrixLayout.alignBytes)
    var matrixAddr = 0L
    try {
        matrixAddr = kmAlloc(matrixSize, matrixAlign)
        matrixLayout.writeNative(matrixAddr, matrix)
        wasiLibcPspSceGuBoneMatrix(index.toInt(), matrixAddr.toInt())
    } finally {
        if (matrixAddr != 0L) kmDealloc(matrixAddr, matrixSize, matrixAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuMorphWeight")
private external fun wasiLibcPspSceGuMorphWeight(p0: Int, p1: Float)

public actual fun sceGuMorphWeight(index: Int, weight: Float) {
    wasiLibcPspSceGuMorphWeight(index, weight)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGuDrawArrayN")
private external fun wasiLibcPspSceGuDrawArrayN(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int)

public actual fun sceGuDrawArrayN(primitiveType: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGuDrawArrayN(primitiveType.toInt(), vType, count, a3, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumDrawArray")
private external fun wasiLibcPspSceGumDrawArray(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun sceGumDrawArray(prim: GuPrimitive, vType: Int, count: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGumDrawArray(prim.toInt(), vType, count, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumDrawArrayN")
private external fun wasiLibcPspSceGumDrawArrayN(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int)

public actual fun sceGumDrawArrayN(prim: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGumDrawArrayN(prim.toInt(), vType, count, a3, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumDrawBezier")
private external fun wasiLibcPspSceGumDrawBezier(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun sceGumDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGumDrawBezier(vType, uCount, vCount, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumDrawSpline")
private external fun wasiLibcPspSceGumDrawSpline(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int)

public actual fun sceGumDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr) {
    wasiLibcPspSceGumDrawSpline(vType, uCount, vCount, uEdge, vEdge, indices.rawAddress.toInt(), vertices.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumFastInverse")
private external fun wasiLibcPspSceGumFastInverse()

public actual fun sceGumFastInverse() {
    wasiLibcPspSceGumFastInverse()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumFullInverse")
private external fun wasiLibcPspSceGumFullInverse()

public actual fun sceGumFullInverse() {
    wasiLibcPspSceGumFullInverse()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumLoadIdentity")
private external fun wasiLibcPspSceGumLoadIdentity()

public actual fun sceGumLoadIdentity() {
    wasiLibcPspSceGumLoadIdentity()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumLoadMatrix")
private external fun wasiLibcPspSceGumLoadMatrix(p0: Int)

public actual fun sceGumLoadMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        wasiLibcPspSceGumLoadMatrix(mAddr.toInt())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumLookAt")
private external fun wasiLibcPspSceGumLookAt(p0: Int, p1: Int, p2: Int)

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
        wasiLibcPspSceGumLookAt(eyeAddr.toInt(), centerAddr.toInt(), upAddr.toInt())
    } finally {
        if (upAddr != 0L) kmDealloc(upAddr, upSize, upAlign)
        if (centerAddr != 0L) kmDealloc(centerAddr, centerSize, centerAlign)
        if (eyeAddr != 0L) kmDealloc(eyeAddr, eyeSize, eyeAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumMatrixMode")
private external fun wasiLibcPspSceGumMatrixMode(p0: Int)

public actual fun sceGumMatrixMode(mode: MatrixMode) {
    wasiLibcPspSceGumMatrixMode(mode.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumMultMatrix")
private external fun wasiLibcPspSceGumMultMatrix(p0: Int)

public actual fun sceGumMultMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        wasiLibcPspSceGumMultMatrix(mAddr.toInt())
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumOrtho")
private external fun wasiLibcPspSceGumOrtho(p0: Float, p1: Float, p2: Float, p3: Float, p4: Float, p5: Float)

public actual fun sceGumOrtho(left: Float, right: Float, bottom: Float, top: Float, near: Float, far: Float) {
    wasiLibcPspSceGumOrtho(left, right, bottom, top, near, far)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumPerspective")
private external fun wasiLibcPspSceGumPerspective(p0: Float, p1: Float, p2: Float, p3: Float)

public actual fun sceGumPerspective(fovy: Float, aspect: Float, near: Float, far: Float) {
    wasiLibcPspSceGumPerspective(fovy, aspect, near, far)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumPopMatrix")
private external fun wasiLibcPspSceGumPopMatrix()

public actual fun sceGumPopMatrix() {
    wasiLibcPspSceGumPopMatrix()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumPushMatrix")
private external fun wasiLibcPspSceGumPushMatrix()

public actual fun sceGumPushMatrix() {
    wasiLibcPspSceGumPushMatrix()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumRotateX")
private external fun wasiLibcPspSceGumRotateX(p0: Float)

public actual fun sceGumRotateX(angle: Float) {
    wasiLibcPspSceGumRotateX(angle)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumRotateY")
private external fun wasiLibcPspSceGumRotateY(p0: Float)

public actual fun sceGumRotateY(angle: Float) {
    wasiLibcPspSceGumRotateY(angle)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumRotateZ")
private external fun wasiLibcPspSceGumRotateZ(p0: Float)

public actual fun sceGumRotateZ(angle: Float) {
    wasiLibcPspSceGumRotateZ(angle)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumRotateXYZ")
private external fun wasiLibcPspSceGumRotateXYZ(p0: Int)

public actual fun sceGumRotateXYZ(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasiLibcPspSceGumRotateXYZ(vAddr.toInt())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumRotateZYX")
private external fun wasiLibcPspSceGumRotateZYX(p0: Int)

public actual fun sceGumRotateZYX(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasiLibcPspSceGumRotateZYX(vAddr.toInt())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumScale")
private external fun wasiLibcPspSceGumScale(p0: Int)

public actual fun sceGumScale(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasiLibcPspSceGumScale(vAddr.toInt())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumStoreMatrix")
private external fun wasiLibcPspSceGumStoreMatrix(p0: Int)

public actual fun sceGumStoreMatrix(m: ScePspFMatrix4) {
    val mLayout = ScePspFMatrix4.TYPE_LAYOUT
    val mSize = maxOf(1L, mLayout.sizeBytes)
    val mAlign = maxOf(1L, mLayout.alignBytes)
    var mAddr = 0L
    try {
        mAddr = kmAlloc(mSize, mAlign)
        mLayout.writeNative(mAddr, m)
        wasiLibcPspSceGumStoreMatrix(mAddr.toInt())
        val mAfter = mLayout.readNative(mAddr)
        m.x = mAfter.x
        m.y = mAfter.y
        m.z = mAfter.z
        m.w = mAfter.w
    } finally {
        if (mAddr != 0L) kmDealloc(mAddr, mSize, mAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumTranslate")
private external fun wasiLibcPspSceGumTranslate(p0: Int)

public actual fun sceGumTranslate(v: ScePspFVector3) {
    val vLayout = ScePspFVector3.TYPE_LAYOUT
    val vSize = maxOf(1L, vLayout.sizeBytes)
    val vAlign = maxOf(1L, vLayout.alignBytes)
    var vAddr = 0L
    try {
        vAddr = kmAlloc(vSize, vAlign)
        vLayout.writeNative(vAddr, v)
        wasiLibcPspSceGumTranslate(vAddr.toInt())
    } finally {
        if (vAddr != 0L) kmDealloc(vAddr, vSize, vAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcPspSceGumUpdateMatrix")
private external fun wasiLibcPspSceGumUpdateMatrix()

public actual fun sceGumUpdateMatrix() {
    wasiLibcPspSceGumUpdateMatrix()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3ReserveMp3Handle")
private external fun wasiLibcPspSceMp3ReserveMp3Handle(p0: Int): Int

public actual fun sceMp3ReserveMp3Handle(args: MutPtr): Int =
    wasiLibcPspSceMp3ReserveMp3Handle(args.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3ReleaseMp3Handle")
private external fun wasiLibcPspSceMp3ReleaseMp3Handle(p0: Int): Int

public actual fun sceMp3ReleaseMp3Handle(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3ReleaseMp3Handle(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3InitResource")
private external fun wasiLibcPspSceMp3InitResource(): Int

public actual fun sceMp3InitResource(): Int =
    wasiLibcPspSceMp3InitResource()

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3TermResource")
private external fun wasiLibcPspSceMp3TermResource(): Int

public actual fun sceMp3TermResource(): Int =
    wasiLibcPspSceMp3TermResource()

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3Init")
private external fun wasiLibcPspSceMp3Init(p0: Int): Int

public actual fun sceMp3Init(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3Init(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3Decode")
private external fun wasiLibcPspSceMp3Decode(p0: Int, p1: Int): Int

public actual fun sceMp3Decode(handle: Mp3Handle, dst: MutPtr): Int =
    wasiLibcPspSceMp3Decode(handle.value, dst.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetInfoToAddStreamData")
private external fun wasiLibcPspSceMp3GetInfoToAddStreamData(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceMp3GetInfoToAddStreamData(handle: Mp3Handle, dst: MutPtr, toWrite: MutPtr, srcPos: MutPtr): Int =
    wasiLibcPspSceMp3GetInfoToAddStreamData(handle.value, dst.rawAddress.toInt(), toWrite.rawAddress.toInt(), srcPos.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3NotifyAddStreamData")
private external fun wasiLibcPspSceMp3NotifyAddStreamData(p0: Int, p1: Int): Int

public actual fun sceMp3NotifyAddStreamData(handle: Mp3Handle, size: Int): Int =
    wasiLibcPspSceMp3NotifyAddStreamData(handle.value, size)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3CheckStreamDataNeeded")
private external fun wasiLibcPspSceMp3CheckStreamDataNeeded(p0: Int): Int

public actual fun sceMp3CheckStreamDataNeeded(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3CheckStreamDataNeeded(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3SetLoopNum")
private external fun wasiLibcPspSceMp3SetLoopNum(p0: Int, p1: Int): Int

public actual fun sceMp3SetLoopNum(handle: Mp3Handle, loop: Int): Int =
    wasiLibcPspSceMp3SetLoopNum(handle.value, loop)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetLoopNum")
private external fun wasiLibcPspSceMp3GetLoopNum(p0: Int): Int

public actual fun sceMp3GetLoopNum(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3GetLoopNum(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetSumDecodedSample")
private external fun wasiLibcPspSceMp3GetSumDecodedSample(p0: Int): Int

public actual fun sceMp3GetSumDecodedSample(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3GetSumDecodedSample(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetMaxOutputSample")
private external fun wasiLibcPspSceMp3GetMaxOutputSample(p0: Int): Int

public actual fun sceMp3GetMaxOutputSample(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3GetMaxOutputSample(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetSamplingRate")
private external fun wasiLibcPspSceMp3GetSamplingRate(p0: Int): Int

public actual fun sceMp3GetSamplingRate(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3GetSamplingRate(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetBitRate")
private external fun wasiLibcPspSceMp3GetBitRate(p0: Int): Int

public actual fun sceMp3GetBitRate(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3GetBitRate(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3GetMp3ChannelNum")
private external fun wasiLibcPspSceMp3GetMp3ChannelNum(p0: Int): Int

public actual fun sceMp3GetMp3ChannelNum(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3GetMp3ChannelNum(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceMp3ResetPlayPosition")
private external fun wasiLibcPspSceMp3ResetPlayPosition(p0: Int): Int

public actual fun sceMp3ResetPlayPosition(handle: Mp3Handle): Int =
    wasiLibcPspSceMp3ResetPlayPosition(handle.value)

@kotlin.wasm.WasmImport("libc", "libcPspSceRegOpenRegistry")
private external fun wasiLibcPspSceRegOpenRegistry(p0: Int, p1: Int, p2: Int): Int

public actual fun sceRegOpenRegistry(reg: MutPtr, mode: Int, handle: MutPtr): Int =
    wasiLibcPspSceRegOpenRegistry(reg.rawAddress.toInt(), mode, handle.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegFlushRegistry")
private external fun wasiLibcPspSceRegFlushRegistry(p0: Int): Int

public actual fun sceRegFlushRegistry(handle: RegHandle): Int =
    wasiLibcPspSceRegFlushRegistry(handle.value.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegCloseRegistry")
private external fun wasiLibcPspSceRegCloseRegistry(p0: Int): Int

public actual fun sceRegCloseRegistry(handle: RegHandle): Int =
    wasiLibcPspSceRegCloseRegistry(handle.value.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegOpenCategory")
private external fun wasiLibcPspSceRegOpenCategory(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceRegOpenCategory(handle: RegHandle, name: ConstPtr, mode: Int, dirHandle: MutPtr): Int =
    wasiLibcPspSceRegOpenCategory(handle.value.toInt(), name.rawAddress.toInt(), mode, dirHandle.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegRemoveCategory")
private external fun wasiLibcPspSceRegRemoveCategory(p0: Int, p1: Int): Int

public actual fun sceRegRemoveCategory(handle: RegHandle, name: ConstPtr): Int =
    wasiLibcPspSceRegRemoveCategory(handle.value.toInt(), name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegCloseCategory")
private external fun wasiLibcPspSceRegCloseCategory(p0: Int): Int

public actual fun sceRegCloseCategory(dirHandle: RegHandle): Int =
    wasiLibcPspSceRegCloseCategory(dirHandle.value.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegFlushCategory")
private external fun wasiLibcPspSceRegFlushCategory(p0: Int): Int

public actual fun sceRegFlushCategory(dirHandle: RegHandle): Int =
    wasiLibcPspSceRegFlushCategory(dirHandle.value.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegGetKeyInfo")
private external fun wasiLibcPspSceRegGetKeyInfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceRegGetKeyInfo(dirHandle: RegHandle, name: ConstPtr, keyHandle: MutPtr, type: MutPtr, size: MutPtr): Int =
    wasiLibcPspSceRegGetKeyInfo(dirHandle.value.toInt(), name.rawAddress.toInt(), keyHandle.rawAddress.toInt(), type.rawAddress.toInt(), size.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegGetKeyInfoByName")
private external fun wasiLibcPspSceRegGetKeyInfoByName(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceRegGetKeyInfoByName(dirHandle: RegHandle, name: ConstPtr, type: MutPtr, size: MutPtr): Int =
    wasiLibcPspSceRegGetKeyInfoByName(dirHandle.value.toInt(), name.rawAddress.toInt(), type.rawAddress.toInt(), size.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegGetKeyValue")
private external fun wasiLibcPspSceRegGetKeyValue(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sceRegGetKeyValue(dirHandle: RegHandle, keyHandle: RegHandle, buf: MutPtr, size: Usize): Int =
    wasiLibcPspSceRegGetKeyValue(dirHandle.value.toInt(), keyHandle.value.toInt(), buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegGetKeyValueByName")
private external fun wasiLibcPspSceRegGetKeyValueByName(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sceRegGetKeyValueByName(dirHandle: RegHandle, name: ConstPtr, buf: MutPtr, size: Usize): Int =
    wasiLibcPspSceRegGetKeyValueByName(dirHandle.value.toInt(), name.rawAddress.toInt(), buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegSetKeyValue")
private external fun wasiLibcPspSceRegSetKeyValue(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sceRegSetKeyValue(dirHandle: RegHandle, name: ConstPtr, buf: ConstPtr, size: Usize): Int =
    wasiLibcPspSceRegSetKeyValue(dirHandle.value.toInt(), name.rawAddress.toInt(), buf.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegGetKeysNum")
private external fun wasiLibcPspSceRegGetKeysNum(p0: Int, p1: Int): Int

public actual fun sceRegGetKeysNum(dirHandle: RegHandle, num: MutPtr): Int =
    wasiLibcPspSceRegGetKeysNum(dirHandle.value.toInt(), num.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegGetKeys")
private external fun wasiLibcPspSceRegGetKeys(p0: Int, p1: Int, p2: Int): Int

public actual fun sceRegGetKeys(dirHandle: RegHandle, buf: MutPtr, num: Int): Int =
    wasiLibcPspSceRegGetKeys(dirHandle.value.toInt(), buf.rawAddress.toInt(), num)

@kotlin.wasm.WasmImport("libc", "libcPspSceRegCreateKey")
private external fun wasiLibcPspSceRegCreateKey(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sceRegCreateKey(dirHandle: RegHandle, name: ConstPtr, type: Int, size: Usize): Int =
    wasiLibcPspSceRegCreateKey(dirHandle.value.toInt(), name.rawAddress.toInt(), type, size.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceRegRemoveRegistry")
private external fun wasiLibcPspSceRegRemoveRegistry(p0: Int): Int

public actual fun sceRegRemoveRegistry(key: MutPtr): Int =
    wasiLibcPspSceRegRemoveRegistry(key.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceOpenPSIDGetOpenPSID")
private external fun wasiLibcPspSceOpenPSIDGetOpenPSID(p0: Int): Int

public actual fun sceOpenPSIDGetOpenPSID(openpsid: MutPtr): Int =
    wasiLibcPspSceOpenPSIDGetOpenPSID(openpsid.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityMsgDialogInitStart")
private external fun wasiLibcPspSceUtilityMsgDialogInitStart(p0: Int): Int

public actual fun sceUtilityMsgDialogInitStart(params: MutPtr): Int =
    wasiLibcPspSceUtilityMsgDialogInitStart(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityMsgDialogShutdownStart")
private external fun wasiLibcPspSceUtilityMsgDialogShutdownStart()

public actual fun sceUtilityMsgDialogShutdownStart() {
    wasiLibcPspSceUtilityMsgDialogShutdownStart()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityMsgDialogGetStatus")
private external fun wasiLibcPspSceUtilityMsgDialogGetStatus(): Int

public actual fun sceUtilityMsgDialogGetStatus(): Int =
    wasiLibcPspSceUtilityMsgDialogGetStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityMsgDialogUpdate")
private external fun wasiLibcPspSceUtilityMsgDialogUpdate(p0: Int)

public actual fun sceUtilityMsgDialogUpdate(n: Int) {
    wasiLibcPspSceUtilityMsgDialogUpdate(n)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityMsgDialogAbort")
private external fun wasiLibcPspSceUtilityMsgDialogAbort(): Int

public actual fun sceUtilityMsgDialogAbort(): Int =
    wasiLibcPspSceUtilityMsgDialogAbort()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityNetconfInitStart")
private external fun wasiLibcPspSceUtilityNetconfInitStart(p0: Int): Int

public actual fun sceUtilityNetconfInitStart(data: MutPtr): Int =
    wasiLibcPspSceUtilityNetconfInitStart(data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityNetconfShutdownStart")
private external fun wasiLibcPspSceUtilityNetconfShutdownStart(): Int

public actual fun sceUtilityNetconfShutdownStart(): Int =
    wasiLibcPspSceUtilityNetconfShutdownStart()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityNetconfUpdate")
private external fun wasiLibcPspSceUtilityNetconfUpdate(p0: Int): Int

public actual fun sceUtilityNetconfUpdate(unknown: Int): Int =
    wasiLibcPspSceUtilityNetconfUpdate(unknown)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityNetconfGetStatus")
private external fun wasiLibcPspSceUtilityNetconfGetStatus(): Int

public actual fun sceUtilityNetconfGetStatus(): Int =
    wasiLibcPspSceUtilityNetconfGetStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityCheckNetParam")
private external fun wasiLibcPspSceUtilityCheckNetParam(p0: Int): Int

public actual fun sceUtilityCheckNetParam(id: Int): Int =
    wasiLibcPspSceUtilityCheckNetParam(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGetNetParam")
private external fun wasiLibcPspSceUtilityGetNetParam(p0: Int, p1: Int, p2: Int): Int

public actual fun sceUtilityGetNetParam(conf: Int, param: NetParam, data: MutPtr): Int =
    wasiLibcPspSceUtilityGetNetParam(conf, param.toInt(), data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySavedataInitStart")
private external fun wasiLibcPspSceUtilitySavedataInitStart(p0: Int): Int

public actual fun sceUtilitySavedataInitStart(params: MutPtr): Int =
    wasiLibcPspSceUtilitySavedataInitStart(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySavedataGetStatus")
private external fun wasiLibcPspSceUtilitySavedataGetStatus(): Int

public actual fun sceUtilitySavedataGetStatus(): Int =
    wasiLibcPspSceUtilitySavedataGetStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySavedataShutdownStart")
private external fun wasiLibcPspSceUtilitySavedataShutdownStart(): Int

public actual fun sceUtilitySavedataShutdownStart(): Int =
    wasiLibcPspSceUtilitySavedataShutdownStart()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySavedataUpdate")
private external fun wasiLibcPspSceUtilitySavedataUpdate(p0: Int)

public actual fun sceUtilitySavedataUpdate(unknown: Int) {
    wasiLibcPspSceUtilitySavedataUpdate(unknown)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGameSharingInitStart")
private external fun wasiLibcPspSceUtilityGameSharingInitStart(p0: Int): Int

public actual fun sceUtilityGameSharingInitStart(params: MutPtr): Int =
    wasiLibcPspSceUtilityGameSharingInitStart(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGameSharingShutdownStart")
private external fun wasiLibcPspSceUtilityGameSharingShutdownStart()

public actual fun sceUtilityGameSharingShutdownStart() {
    wasiLibcPspSceUtilityGameSharingShutdownStart()
}

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGameSharingGetStatus")
private external fun wasiLibcPspSceUtilityGameSharingGetStatus(): Int

public actual fun sceUtilityGameSharingGetStatus(): Int =
    wasiLibcPspSceUtilityGameSharingGetStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGameSharingUpdate")
private external fun wasiLibcPspSceUtilityGameSharingUpdate(p0: Int)

public actual fun sceUtilityGameSharingUpdate(n: Int) {
    wasiLibcPspSceUtilityGameSharingUpdate(n)
}

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityHtmlViewerInitStart")
private external fun wasiLibcPspSceUtilityHtmlViewerInitStart(p0: Int): Int

public actual fun sceUtilityHtmlViewerInitStart(params: MutPtr): Int =
    wasiLibcPspSceUtilityHtmlViewerInitStart(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityHtmlViewerShutdownStart")
private external fun wasiLibcPspSceUtilityHtmlViewerShutdownStart(): Int

public actual fun sceUtilityHtmlViewerShutdownStart(): Int =
    wasiLibcPspSceUtilityHtmlViewerShutdownStart()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityHtmlViewerUpdate")
private external fun wasiLibcPspSceUtilityHtmlViewerUpdate(p0: Int): Int

public actual fun sceUtilityHtmlViewerUpdate(n: Int): Int =
    wasiLibcPspSceUtilityHtmlViewerUpdate(n)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityHtmlViewerGetStatus")
private external fun wasiLibcPspSceUtilityHtmlViewerGetStatus(): Int

public actual fun sceUtilityHtmlViewerGetStatus(): Int =
    wasiLibcPspSceUtilityHtmlViewerGetStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySetSystemParamInt")
private external fun wasiLibcPspSceUtilitySetSystemParamInt(p0: Int, p1: Int): Int

public actual fun sceUtilitySetSystemParamInt(id: SystemParamId, value: Int): Int =
    wasiLibcPspSceUtilitySetSystemParamInt(id.toInt(), value)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySetSystemParamString")
private external fun wasiLibcPspSceUtilitySetSystemParamString(p0: Int, p1: Int): Int

public actual fun sceUtilitySetSystemParamString(id: SystemParamId, str: ConstPtr): Int =
    wasiLibcPspSceUtilitySetSystemParamString(id.toInt(), str.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGetSystemParamInt")
private external fun wasiLibcPspSceUtilityGetSystemParamInt(p0: Int, p1: Int): Int

public actual fun sceUtilityGetSystemParamInt(id: SystemParamId, value: MutPtr): Int =
    wasiLibcPspSceUtilityGetSystemParamInt(id.toInt(), value.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityGetSystemParamString")
private external fun wasiLibcPspSceUtilityGetSystemParamString(p0: Int, p1: Int, p2: Int): Int

public actual fun sceUtilityGetSystemParamString(id: SystemParamId, str: MutPtr, len: Int): Int =
    wasiLibcPspSceUtilityGetSystemParamString(id.toInt(), str.rawAddress.toInt(), len)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityOskInitStart")
private external fun wasiLibcPspSceUtilityOskInitStart(p0: Int): Int

public actual fun sceUtilityOskInitStart(params: MutPtr): Int =
    wasiLibcPspSceUtilityOskInitStart(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityOskShutdownStart")
private external fun wasiLibcPspSceUtilityOskShutdownStart(): Int

public actual fun sceUtilityOskShutdownStart(): Int =
    wasiLibcPspSceUtilityOskShutdownStart()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityOskUpdate")
private external fun wasiLibcPspSceUtilityOskUpdate(p0: Int): Int

public actual fun sceUtilityOskUpdate(n: Int): Int =
    wasiLibcPspSceUtilityOskUpdate(n)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityOskGetStatus")
private external fun wasiLibcPspSceUtilityOskGetStatus(): Int

public actual fun sceUtilityOskGetStatus(): Int =
    wasiLibcPspSceUtilityOskGetStatus()

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityLoadNetModule")
private external fun wasiLibcPspSceUtilityLoadNetModule(p0: Int): Int

public actual fun sceUtilityLoadNetModule(module: NetModule): Int =
    wasiLibcPspSceUtilityLoadNetModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityUnloadNetModule")
private external fun wasiLibcPspSceUtilityUnloadNetModule(p0: Int): Int

public actual fun sceUtilityUnloadNetModule(module: NetModule): Int =
    wasiLibcPspSceUtilityUnloadNetModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityLoadAvModule")
private external fun wasiLibcPspSceUtilityLoadAvModule(p0: Int): Int

public actual fun sceUtilityLoadAvModule(module: AvModule): Int =
    wasiLibcPspSceUtilityLoadAvModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityUnloadAvModule")
private external fun wasiLibcPspSceUtilityUnloadAvModule(p0: Int): Int

public actual fun sceUtilityUnloadAvModule(module: AvModule): Int =
    wasiLibcPspSceUtilityUnloadAvModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityLoadUsbModule")
private external fun wasiLibcPspSceUtilityLoadUsbModule(p0: Int): Int

public actual fun sceUtilityLoadUsbModule(module: UsbModule): Int =
    wasiLibcPspSceUtilityLoadUsbModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityUnloadUsbModule")
private external fun wasiLibcPspSceUtilityUnloadUsbModule(p0: Int): Int

public actual fun sceUtilityUnloadUsbModule(module: UsbModule): Int =
    wasiLibcPspSceUtilityUnloadUsbModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityLoadModule")
private external fun wasiLibcPspSceUtilityLoadModule(p0: Int): Int

public actual fun sceUtilityLoadModule(module: Module): Int =
    wasiLibcPspSceUtilityLoadModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityUnloadModule")
private external fun wasiLibcPspSceUtilityUnloadModule(p0: Int): Int

public actual fun sceUtilityUnloadModule(module: Module): Int =
    wasiLibcPspSceUtilityUnloadModule(module.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityCreateNetParam")
private external fun wasiLibcPspSceUtilityCreateNetParam(p0: Int): Int

public actual fun sceUtilityCreateNetParam(conf: Int): Int =
    wasiLibcPspSceUtilityCreateNetParam(conf)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilitySetNetParam")
private external fun wasiLibcPspSceUtilitySetNetParam(p0: Int, p1: Int): Int

public actual fun sceUtilitySetNetParam(param: NetParam, value: ConstPtr): Int =
    wasiLibcPspSceUtilitySetNetParam(param.toInt(), value.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityCopyNetParam")
private external fun wasiLibcPspSceUtilityCopyNetParam(p0: Int, p1: Int): Int

public actual fun sceUtilityCopyNetParam(src: Int, dest: Int): Int =
    wasiLibcPspSceUtilityCopyNetParam(src, dest)

@kotlin.wasm.WasmImport("libc", "libcPspSceUtilityDeleteNetParam")
private external fun wasiLibcPspSceUtilityDeleteNetParam(p0: Int): Int

public actual fun sceUtilityDeleteNetParam(conf: Int): Int =
    wasiLibcPspSceUtilityDeleteNetParam(conf)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInit")
private external fun wasiLibcPspSceNetInit(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetInit(poolsize: Int, calloutprio: Int, calloutstack: Int, netintrprio: Int, netintrstack: Int): Int =
    wasiLibcPspSceNetInit(poolsize, calloutprio, calloutstack, netintrprio, netintrstack)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetTerm")
private external fun wasiLibcPspSceNetTerm(): Int

public actual fun sceNetTerm(): Int =
    wasiLibcPspSceNetTerm()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetFreeThreadinfo")
private external fun wasiLibcPspSceNetFreeThreadinfo(p0: Int): Int

public actual fun sceNetFreeThreadinfo(thid: Int): Int =
    wasiLibcPspSceNetFreeThreadinfo(thid)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetThreadAbort")
private external fun wasiLibcPspSceNetThreadAbort(p0: Int): Int

public actual fun sceNetThreadAbort(thid: Int): Int =
    wasiLibcPspSceNetThreadAbort(thid)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetEtherStrton")
private external fun wasiLibcPspSceNetEtherStrton(p0: Int, p1: Int)

public actual fun sceNetEtherStrton(name: MutPtr, mac: MutPtr) {
    wasiLibcPspSceNetEtherStrton(name.rawAddress.toInt(), mac.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceNetEtherNtostr")
private external fun wasiLibcPspSceNetEtherNtostr(p0: Int, p1: Int)

public actual fun sceNetEtherNtostr(mac: MutPtr, name: MutPtr) {
    wasiLibcPspSceNetEtherNtostr(mac.rawAddress.toInt(), name.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcPspSceNetGetLocalEtherAddr")
private external fun wasiLibcPspSceNetGetLocalEtherAddr(p0: Int): Int

public actual fun sceNetGetLocalEtherAddr(mac: MutPtr): Int =
    wasiLibcPspSceNetGetLocalEtherAddr(mac.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetGetMallocStat")
private external fun wasiLibcPspSceNetGetMallocStat(p0: Int): Int

public actual fun sceNetGetMallocStat(stat: MutPtr): Int =
    wasiLibcPspSceNetGetMallocStat(stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlInit")
private external fun wasiLibcPspSceNetAdhocctlInit(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocctlInit(stacksize: Int, priority: Int, adhocId: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlInit(stacksize, priority, adhocId.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlTerm")
private external fun wasiLibcPspSceNetAdhocctlTerm(): Int

public actual fun sceNetAdhocctlTerm(): Int =
    wasiLibcPspSceNetAdhocctlTerm()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlConnect")
private external fun wasiLibcPspSceNetAdhocctlConnect(p0: Int): Int

public actual fun sceNetAdhocctlConnect(name: ConstPtr): Int =
    wasiLibcPspSceNetAdhocctlConnect(name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlDisconnect")
private external fun wasiLibcPspSceNetAdhocctlDisconnect(): Int

public actual fun sceNetAdhocctlDisconnect(): Int =
    wasiLibcPspSceNetAdhocctlDisconnect()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetState")
private external fun wasiLibcPspSceNetAdhocctlGetState(p0: Int): Int

public actual fun sceNetAdhocctlGetState(event: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetState(event.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlCreate")
private external fun wasiLibcPspSceNetAdhocctlCreate(p0: Int): Int

public actual fun sceNetAdhocctlCreate(name: ConstPtr): Int =
    wasiLibcPspSceNetAdhocctlCreate(name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlJoin")
private external fun wasiLibcPspSceNetAdhocctlJoin(p0: Int): Int

public actual fun sceNetAdhocctlJoin(scaninfo: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlJoin(scaninfo.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetAdhocId")
private external fun wasiLibcPspSceNetAdhocctlGetAdhocId(p0: Int): Int

public actual fun sceNetAdhocctlGetAdhocId(id: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetAdhocId(id.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlCreateEnterGameMode")
private external fun wasiLibcPspSceNetAdhocctlCreateEnterGameMode(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceNetAdhocctlCreateEnterGameMode(name: ConstPtr, unknown: Int, num: Int, macs: MutPtr, timeout: UInt, unknown2: Int): Int =
    wasiLibcPspSceNetAdhocctlCreateEnterGameMode(name.rawAddress.toInt(), unknown, num, macs.rawAddress.toInt(), timeout.toInt(), unknown2)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlJoinEnterGameMode")
private external fun wasiLibcPspSceNetAdhocctlJoinEnterGameMode(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceNetAdhocctlJoinEnterGameMode(name: ConstPtr, hostmac: MutPtr, timeout: UInt, unknown: Int): Int =
    wasiLibcPspSceNetAdhocctlJoinEnterGameMode(name.rawAddress.toInt(), hostmac.rawAddress.toInt(), timeout.toInt(), unknown)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetGameModeInfo")
private external fun wasiLibcPspSceNetAdhocctlGetGameModeInfo(p0: Int): Int

public actual fun sceNetAdhocctlGetGameModeInfo(gamemodeinfo: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetGameModeInfo(gamemodeinfo.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlExitGameMode")
private external fun wasiLibcPspSceNetAdhocctlExitGameMode(): Int

public actual fun sceNetAdhocctlExitGameMode(): Int =
    wasiLibcPspSceNetAdhocctlExitGameMode()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetPeerList")
private external fun wasiLibcPspSceNetAdhocctlGetPeerList(p0: Int, p1: Int): Int

public actual fun sceNetAdhocctlGetPeerList(length: MutPtr, buf: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetPeerList(length.rawAddress.toInt(), buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetPeerInfo")
private external fun wasiLibcPspSceNetAdhocctlGetPeerInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocctlGetPeerInfo(mac: MutPtr, size: Int, peerinfo: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetPeerInfo(mac.rawAddress.toInt(), size, peerinfo.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlScan")
private external fun wasiLibcPspSceNetAdhocctlScan(): Int

public actual fun sceNetAdhocctlScan(): Int =
    wasiLibcPspSceNetAdhocctlScan()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetScanInfo")
private external fun wasiLibcPspSceNetAdhocctlGetScanInfo(p0: Int, p1: Int): Int

public actual fun sceNetAdhocctlGetScanInfo(length: MutPtr, buf: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetScanInfo(length.rawAddress.toInt(), buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlAddHandler")
private external fun wasiLibcPspSceNetAdhocctlAddHandler(p0: Int, p1: Int): Int

public actual fun sceNetAdhocctlAddHandler(handler: CFnPtr?, unknown: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlAddHandler((handler?.rawAddress ?: 0L).toInt(), unknown.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlDelHandler")
private external fun wasiLibcPspSceNetAdhocctlDelHandler(p0: Int): Int

public actual fun sceNetAdhocctlDelHandler(id: Int): Int =
    wasiLibcPspSceNetAdhocctlDelHandler(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetNameByAddr")
private external fun wasiLibcPspSceNetAdhocctlGetNameByAddr(p0: Int, p1: Int): Int

public actual fun sceNetAdhocctlGetNameByAddr(mac: MutPtr, nickname: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetNameByAddr(mac.rawAddress.toInt(), nickname.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetAddrByName")
private external fun wasiLibcPspSceNetAdhocctlGetAddrByName(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocctlGetAddrByName(nickname: MutPtr, length: MutPtr, buf: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetAddrByName(nickname.rawAddress.toInt(), length.rawAddress.toInt(), buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocctlGetParameter")
private external fun wasiLibcPspSceNetAdhocctlGetParameter(p0: Int): Int

public actual fun sceNetAdhocctlGetParameter(params: MutPtr): Int =
    wasiLibcPspSceNetAdhocctlGetParameter(params.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocInit")
private external fun wasiLibcPspSceNetAdhocInit(): Int

public actual fun sceNetAdhocInit(): Int =
    wasiLibcPspSceNetAdhocInit()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocTerm")
private external fun wasiLibcPspSceNetAdhocTerm(): Int

public actual fun sceNetAdhocTerm(): Int =
    wasiLibcPspSceNetAdhocTerm()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPdpCreate")
private external fun wasiLibcPspSceNetAdhocPdpCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceNetAdhocPdpCreate(mac: MutPtr, port: UShort, bufSize: UInt, unk1: Int): Int =
    wasiLibcPspSceNetAdhocPdpCreate(mac.rawAddress.toInt(), port.toInt(), bufSize.toInt(), unk1)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPdpDelete")
private external fun wasiLibcPspSceNetAdhocPdpDelete(p0: Int, p1: Int): Int

public actual fun sceNetAdhocPdpDelete(id: Int, unk1: Int): Int =
    wasiLibcPspSceNetAdhocPdpDelete(id, unk1)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPdpSend")
private external fun wasiLibcPspSceNetAdhocPdpSend(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun sceNetAdhocPdpSend(id: Int, destMacAddr: MutPtr, port: UShort, data: MutPtr, len: UInt, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPdpSend(id, destMacAddr.rawAddress.toInt(), port.toInt(), data.rawAddress.toInt(), len.toInt(), timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPdpRecv")
private external fun wasiLibcPspSceNetAdhocPdpRecv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun sceNetAdhocPdpRecv(id: Int, srcMacAddr: MutPtr, port: MutPtr, data: MutPtr, dataLength: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPdpRecv(id, srcMacAddr.rawAddress.toInt(), port.rawAddress.toInt(), data.rawAddress.toInt(), dataLength.rawAddress.toInt(), timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGetPdpStat")
private external fun wasiLibcPspSceNetAdhocGetPdpStat(p0: Int, p1: Int): Int

public actual fun sceNetAdhocGetPdpStat(size: MutPtr, stat: MutPtr): Int =
    wasiLibcPspSceNetAdhocGetPdpStat(size.rawAddress.toInt(), stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGameModeCreateMaster")
private external fun wasiLibcPspSceNetAdhocGameModeCreateMaster(p0: Int, p1: Int): Int

public actual fun sceNetAdhocGameModeCreateMaster(data: MutPtr, size: Int): Int =
    wasiLibcPspSceNetAdhocGameModeCreateMaster(data.rawAddress.toInt(), size)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGameModeCreateReplica")
private external fun wasiLibcPspSceNetAdhocGameModeCreateReplica(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocGameModeCreateReplica(mac: MutPtr, data: MutPtr, size: Int): Int =
    wasiLibcPspSceNetAdhocGameModeCreateReplica(mac.rawAddress.toInt(), data.rawAddress.toInt(), size)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGameModeUpdateMaster")
private external fun wasiLibcPspSceNetAdhocGameModeUpdateMaster(): Int

public actual fun sceNetAdhocGameModeUpdateMaster(): Int =
    wasiLibcPspSceNetAdhocGameModeUpdateMaster()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGameModeUpdateReplica")
private external fun wasiLibcPspSceNetAdhocGameModeUpdateReplica(p0: Int, p1: Int): Int

public actual fun sceNetAdhocGameModeUpdateReplica(id: Int, unk1: Int): Int =
    wasiLibcPspSceNetAdhocGameModeUpdateReplica(id, unk1)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGameModeDeleteMaster")
private external fun wasiLibcPspSceNetAdhocGameModeDeleteMaster(): Int

public actual fun sceNetAdhocGameModeDeleteMaster(): Int =
    wasiLibcPspSceNetAdhocGameModeDeleteMaster()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGameModeDeleteReplica")
private external fun wasiLibcPspSceNetAdhocGameModeDeleteReplica(p0: Int): Int

public actual fun sceNetAdhocGameModeDeleteReplica(id: Int): Int =
    wasiLibcPspSceNetAdhocGameModeDeleteReplica(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpOpen")
private external fun wasiLibcPspSceNetAdhocPtpOpen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int): Int

public actual fun sceNetAdhocPtpOpen(srcmac: MutPtr, srcport: UShort, destmac: MutPtr, destport: UShort, bufSize: UInt, delay: UInt, count: Int, unk1: Int): Int =
    wasiLibcPspSceNetAdhocPtpOpen(srcmac.rawAddress.toInt(), srcport.toInt(), destmac.rawAddress.toInt(), destport.toInt(), bufSize.toInt(), delay.toInt(), count, unk1)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpConnect")
private external fun wasiLibcPspSceNetAdhocPtpConnect(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocPtpConnect(id: Int, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPtpConnect(id, timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpListen")
private external fun wasiLibcPspSceNetAdhocPtpListen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun sceNetAdhocPtpListen(srcmac: MutPtr, srcport: UShort, bufSize: UInt, delay: UInt, count: Int, queue: Int, unk1: Int): Int =
    wasiLibcPspSceNetAdhocPtpListen(srcmac.rawAddress.toInt(), srcport.toInt(), bufSize.toInt(), delay.toInt(), count, queue, unk1)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpAccept")
private external fun wasiLibcPspSceNetAdhocPtpAccept(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetAdhocPtpAccept(id: Int, mac: MutPtr, port: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPtpAccept(id, mac.rawAddress.toInt(), port.rawAddress.toInt(), timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpSend")
private external fun wasiLibcPspSceNetAdhocPtpSend(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetAdhocPtpSend(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPtpSend(id, data.rawAddress.toInt(), dataSize.rawAddress.toInt(), timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpRecv")
private external fun wasiLibcPspSceNetAdhocPtpRecv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetAdhocPtpRecv(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPtpRecv(id, data.rawAddress.toInt(), dataSize.rawAddress.toInt(), timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpFlush")
private external fun wasiLibcPspSceNetAdhocPtpFlush(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocPtpFlush(id: Int, timeout: UInt, nonblock: Int): Int =
    wasiLibcPspSceNetAdhocPtpFlush(id, timeout.toInt(), nonblock)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocPtpClose")
private external fun wasiLibcPspSceNetAdhocPtpClose(p0: Int, p1: Int): Int

public actual fun sceNetAdhocPtpClose(id: Int, unk1: Int): Int =
    wasiLibcPspSceNetAdhocPtpClose(id, unk1)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocGetPtpStat")
private external fun wasiLibcPspSceNetAdhocGetPtpStat(p0: Int, p1: Int): Int

public actual fun sceNetAdhocGetPtpStat(size: MutPtr, stat: MutPtr): Int =
    wasiLibcPspSceNetAdhocGetPtpStat(size.rawAddress.toInt(), stat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingInit")
private external fun wasiLibcPspSceNetAdhocMatchingInit(p0: Int): Int

public actual fun sceNetAdhocMatchingInit(memsize: Int): Int =
    wasiLibcPspSceNetAdhocMatchingInit(memsize)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingTerm")
private external fun wasiLibcPspSceNetAdhocMatchingTerm(): Int

public actual fun sceNetAdhocMatchingTerm(): Int =
    wasiLibcPspSceNetAdhocMatchingTerm()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingCreate")
private external fun wasiLibcPspSceNetAdhocMatchingCreate(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: Int): Int

public actual fun sceNetAdhocMatchingCreate(mode: AdhocMatchingMode, maxPeers: Int, port: UShort, bufSize: Int, helloDelay: UInt, pingDelay: UInt, initCount: Int, msgDelay: UInt, callback: CFnPtr?): Int =
    wasiLibcPspSceNetAdhocMatchingCreate(mode.toInt(), maxPeers, port.toInt(), bufSize, helloDelay.toInt(), pingDelay.toInt(), initCount, msgDelay.toInt(), (callback?.rawAddress ?: 0L).toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingDelete")
private external fun wasiLibcPspSceNetAdhocMatchingDelete(p0: Int): Int

public actual fun sceNetAdhocMatchingDelete(matchingId: Int): Int =
    wasiLibcPspSceNetAdhocMatchingDelete(matchingId)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingStart")
private external fun wasiLibcPspSceNetAdhocMatchingStart(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun sceNetAdhocMatchingStart(matchingId: Int, evthPri: Int, evthStack: Int, inthPri: Int, inthStack: Int, optLen: Int, optData: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingStart(matchingId, evthPri, evthStack, inthPri, inthStack, optLen, optData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingStop")
private external fun wasiLibcPspSceNetAdhocMatchingStop(p0: Int): Int

public actual fun sceNetAdhocMatchingStop(matchingId: Int): Int =
    wasiLibcPspSceNetAdhocMatchingStop(matchingId)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingSelectTarget")
private external fun wasiLibcPspSceNetAdhocMatchingSelectTarget(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceNetAdhocMatchingSelectTarget(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingSelectTarget(matchingId, mac.rawAddress.toInt(), optLen, optData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingCancelTarget")
private external fun wasiLibcPspSceNetAdhocMatchingCancelTarget(p0: Int, p1: Int): Int

public actual fun sceNetAdhocMatchingCancelTarget(matchingId: Int, mac: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingCancelTarget(matchingId, mac.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingCancelTargetWithOpt")
private external fun wasiLibcPspSceNetAdhocMatchingCancelTargetWithOpt(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceNetAdhocMatchingCancelTargetWithOpt(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingCancelTargetWithOpt(matchingId, mac.rawAddress.toInt(), optLen, optData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingSendData")
private external fun wasiLibcPspSceNetAdhocMatchingSendData(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceNetAdhocMatchingSendData(matchingId: Int, mac: MutPtr, dataLen: Int, data: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingSendData(matchingId, mac.rawAddress.toInt(), dataLen, data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingAbortSendData")
private external fun wasiLibcPspSceNetAdhocMatchingAbortSendData(p0: Int, p1: Int): Int

public actual fun sceNetAdhocMatchingAbortSendData(matchingId: Int, mac: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingAbortSendData(matchingId, mac.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingSetHelloOpt")
private external fun wasiLibcPspSceNetAdhocMatchingSetHelloOpt(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocMatchingSetHelloOpt(matchingId: Int, optLen: Int, optData: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingSetHelloOpt(matchingId, optLen, optData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingGetHelloOpt")
private external fun wasiLibcPspSceNetAdhocMatchingGetHelloOpt(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocMatchingGetHelloOpt(matchingId: Int, optLen: MutPtr, optData: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingGetHelloOpt(matchingId, optLen.rawAddress.toInt(), optData.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingGetMembers")
private external fun wasiLibcPspSceNetAdhocMatchingGetMembers(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetAdhocMatchingGetMembers(matchingId: Int, length: MutPtr, buf: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingGetMembers(matchingId, length.rawAddress.toInt(), buf.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingGetPoolMaxAlloc")
private external fun wasiLibcPspSceNetAdhocMatchingGetPoolMaxAlloc(): Int

public actual fun sceNetAdhocMatchingGetPoolMaxAlloc(): Int =
    wasiLibcPspSceNetAdhocMatchingGetPoolMaxAlloc()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetAdhocMatchingGetPoolStat")
private external fun wasiLibcPspSceNetAdhocMatchingGetPoolStat(p0: Int): Int

public actual fun sceNetAdhocMatchingGetPoolStat(poolstat: MutPtr): Int =
    wasiLibcPspSceNetAdhocMatchingGetPoolStat(poolstat.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlInit")
private external fun wasiLibcPspSceNetApctlInit(p0: Int, p1: Int): Int

public actual fun sceNetApctlInit(stackSize: Int, initPriority: Int): Int =
    wasiLibcPspSceNetApctlInit(stackSize, initPriority)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlTerm")
private external fun wasiLibcPspSceNetApctlTerm(): Int

public actual fun sceNetApctlTerm(): Int =
    wasiLibcPspSceNetApctlTerm()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlGetInfo")
private external fun wasiLibcPspSceNetApctlGetInfo(p0: Int, p1: Int): Int

public actual fun sceNetApctlGetInfo(code: ApctlInfo, pinfo: MutPtr): Int =
    wasiLibcPspSceNetApctlGetInfo(code.toInt(), pinfo.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlAddHandler")
private external fun wasiLibcPspSceNetApctlAddHandler(p0: Int, p1: Int): Int

public actual fun sceNetApctlAddHandler(handler: CFnPtr?, parg: MutPtr): Int =
    wasiLibcPspSceNetApctlAddHandler((handler?.rawAddress ?: 0L).toInt(), parg.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlDelHandler")
private external fun wasiLibcPspSceNetApctlDelHandler(p0: Int): Int

public actual fun sceNetApctlDelHandler(handlerId: Int): Int =
    wasiLibcPspSceNetApctlDelHandler(handlerId)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlConnect")
private external fun wasiLibcPspSceNetApctlConnect(p0: Int): Int

public actual fun sceNetApctlConnect(connIndex: Int): Int =
    wasiLibcPspSceNetApctlConnect(connIndex)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlDisconnect")
private external fun wasiLibcPspSceNetApctlDisconnect(): Int

public actual fun sceNetApctlDisconnect(): Int =
    wasiLibcPspSceNetApctlDisconnect()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetApctlGetState")
private external fun wasiLibcPspSceNetApctlGetState(p0: Int): Int

public actual fun sceNetApctlGetState(pstate: MutPtr): Int =
    wasiLibcPspSceNetApctlGetState(pstate.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetInit")
private external fun wasiLibcPspSceNetInetInit(): Int

public actual fun sceNetInetInit(): Int =
    wasiLibcPspSceNetInetInit()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetTerm")
private external fun wasiLibcPspSceNetInetTerm(): Int

public actual fun sceNetInetTerm(): Int =
    wasiLibcPspSceNetInetTerm()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetAccept")
private external fun wasiLibcPspSceNetInetAccept(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetInetAccept(s: Int, addr: MutPtr, addrLen: MutPtr): Int =
    wasiLibcPspSceNetInetAccept(s, addr.rawAddress.toInt(), addrLen.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetBind")
private external fun wasiLibcPspSceNetInetBind(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetInetBind(s: Int, myAddr: ConstPtr, addrLen: SocklenT): Int =
    wasiLibcPspSceNetInetBind(s, myAddr.rawAddress.toInt(), addrLen.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetConnect")
private external fun wasiLibcPspSceNetInetConnect(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetInetConnect(s: Int, servAddr: ConstPtr, addrLen: SocklenT): Int =
    wasiLibcPspSceNetInetConnect(s, servAddr.rawAddress.toInt(), addrLen.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetGetsockopt")
private external fun wasiLibcPspSceNetInetGetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetInetGetsockopt(s: Int, level: Int, optName: Int, optVal: MutPtr, optlEn: MutPtr): Int =
    wasiLibcPspSceNetInetGetsockopt(s, level, optName, optVal.rawAddress.toInt(), optlEn.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetListen")
private external fun wasiLibcPspSceNetInetListen(p0: Int, p1: Int): Int

public actual fun sceNetInetListen(s: Int, backlog: Int): Int =
    wasiLibcPspSceNetInetListen(s, backlog)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetRecv")
private external fun wasiLibcPspSceNetInetRecv(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun sceNetInetRecv(s: Int, buf: MutPtr, len: Usize, flags: Int): Usize =
    wasiLibcPspSceNetInetRecv(s, buf.rawAddress.toInt(), len.toLong(), flags).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetRecvfrom")
private external fun wasiLibcPspSceNetInetRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sceNetInetRecvfrom(s: Int, buf: MutPtr, flags: Usize, arg1: Int, from: MutPtr, fromLen: MutPtr): Usize =
    wasiLibcPspSceNetInetRecvfrom(s, buf.rawAddress.toInt(), flags.toLong(), arg1, from.rawAddress.toInt(), fromLen.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetSend")
private external fun wasiLibcPspSceNetInetSend(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun sceNetInetSend(s: Int, buf: ConstPtr, len: Usize, flags: Int): Usize =
    wasiLibcPspSceNetInetSend(s, buf.rawAddress.toInt(), len.toLong(), flags).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetSendto")
private external fun wasiLibcPspSceNetInetSendto(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sceNetInetSendto(s: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, toLen: SocklenT): Usize =
    wasiLibcPspSceNetInetSendto(s, buf.rawAddress.toInt(), len.toLong(), flags, to.rawAddress.toInt(), toLen.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetSetsockopt")
private external fun wasiLibcPspSceNetInetSetsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetInetSetsockopt(s: Int, level: Int, optName: Int, optVal: ConstPtr, optLen: SocklenT): Int =
    wasiLibcPspSceNetInetSetsockopt(s, level, optName, optVal.rawAddress.toInt(), optLen.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetShutdown")
private external fun wasiLibcPspSceNetInetShutdown(p0: Int, p1: Int): Int

public actual fun sceNetInetShutdown(s: Int, how: Int): Int =
    wasiLibcPspSceNetInetShutdown(s, how)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetSocket")
private external fun wasiLibcPspSceNetInetSocket(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetInetSocket(domain: Int, type: Int, protocol: Int): Int =
    wasiLibcPspSceNetInetSocket(domain, type, protocol)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetClose")
private external fun wasiLibcPspSceNetInetClose(p0: Int): Int

public actual fun sceNetInetClose(s: Int): Int =
    wasiLibcPspSceNetInetClose(s)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetInetGetErrno")
private external fun wasiLibcPspSceNetInetGetErrno(): Int

public actual fun sceNetInetGetErrno(): Int =
    wasiLibcPspSceNetInetGetErrno()

@kotlin.wasm.WasmImport("libc", "libcPspSceSslInit")
private external fun wasiLibcPspSceSslInit(p0: Int): Int

public actual fun sceSslInit(unknown1: Int): Int =
    wasiLibcPspSceSslInit(unknown1)

@kotlin.wasm.WasmImport("libc", "libcPspSceSslEnd")
private external fun wasiLibcPspSceSslEnd(): Int

public actual fun sceSslEnd(): Int =
    wasiLibcPspSceSslEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceSslGetUsedMemoryMax")
private external fun wasiLibcPspSceSslGetUsedMemoryMax(p0: Int): Int

public actual fun sceSslGetUsedMemoryMax(memory: MutPtr): Int =
    wasiLibcPspSceSslGetUsedMemoryMax(memory.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceSslGetUsedMemoryCurrent")
private external fun wasiLibcPspSceSslGetUsedMemoryCurrent(p0: Int): Int

public actual fun sceSslGetUsedMemoryCurrent(memory: MutPtr): Int =
    wasiLibcPspSceSslGetUsedMemoryCurrent(memory.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpInit")
private external fun wasiLibcPspSceHttpInit(p0: Int): Int

public actual fun sceHttpInit(unknown1: UInt): Int =
    wasiLibcPspSceHttpInit(unknown1.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEnd")
private external fun wasiLibcPspSceHttpEnd(): Int

public actual fun sceHttpEnd(): Int =
    wasiLibcPspSceHttpEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpCreateTemplate")
private external fun wasiLibcPspSceHttpCreateTemplate(p0: Int, p1: Int, p2: Int): Int

public actual fun sceHttpCreateTemplate(agent: MutPtr, unknown1: Int, unknown2: Int): Int =
    wasiLibcPspSceHttpCreateTemplate(agent.rawAddress.toInt(), unknown1, unknown2)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDeleteTemplate")
private external fun wasiLibcPspSceHttpDeleteTemplate(p0: Int): Int

public actual fun sceHttpDeleteTemplate(templateid: Int): Int =
    wasiLibcPspSceHttpDeleteTemplate(templateid)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpCreateConnection")
private external fun wasiLibcPspSceHttpCreateConnection(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceHttpCreateConnection(templateid: Int, host: MutPtr, unknown1: MutPtr, port: UShort, unknown2: Int): Int =
    wasiLibcPspSceHttpCreateConnection(templateid, host.rawAddress.toInt(), unknown1.rawAddress.toInt(), port.toInt(), unknown2)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpCreateConnectionWithURL")
private external fun wasiLibcPspSceHttpCreateConnectionWithURL(p0: Int, p1: Int, p2: Int): Int

public actual fun sceHttpCreateConnectionWithURL(templateid: Int, url: ConstPtr, unknown1: Int): Int =
    wasiLibcPspSceHttpCreateConnectionWithURL(templateid, url.rawAddress.toInt(), unknown1)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDeleteConnection")
private external fun wasiLibcPspSceHttpDeleteConnection(p0: Int): Int

public actual fun sceHttpDeleteConnection(connectionId: Int): Int =
    wasiLibcPspSceHttpDeleteConnection(connectionId)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpCreateRequest")
private external fun wasiLibcPspSceHttpCreateRequest(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sceHttpCreateRequest(connectionId: Int, method: HttpMethod, path: MutPtr, contentLength: ULong): Int =
    wasiLibcPspSceHttpCreateRequest(connectionId, method.toInt(), path.rawAddress.toInt(), contentLength.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpCreateRequestWithURL")
private external fun wasiLibcPspSceHttpCreateRequestWithURL(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sceHttpCreateRequestWithURL(connectionId: Int, method: HttpMethod, url: MutPtr, contentLength: ULong): Int =
    wasiLibcPspSceHttpCreateRequestWithURL(connectionId, method.toInt(), url.rawAddress.toInt(), contentLength.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDeleteRequest")
private external fun wasiLibcPspSceHttpDeleteRequest(p0: Int): Int

public actual fun sceHttpDeleteRequest(requestId: Int): Int =
    wasiLibcPspSceHttpDeleteRequest(requestId)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSendRequest")
private external fun wasiLibcPspSceHttpSendRequest(p0: Int, p1: Int, p2: Int): Int

public actual fun sceHttpSendRequest(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    wasiLibcPspSceHttpSendRequest(requestId, data.rawAddress.toInt(), dataSize.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpAbortRequest")
private external fun wasiLibcPspSceHttpAbortRequest(p0: Int): Int

public actual fun sceHttpAbortRequest(requestId: Int): Int =
    wasiLibcPspSceHttpAbortRequest(requestId)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpReadData")
private external fun wasiLibcPspSceHttpReadData(p0: Int, p1: Int, p2: Int): Int

public actual fun sceHttpReadData(requestId: Int, data: MutPtr, dataSize: UInt): Int =
    wasiLibcPspSceHttpReadData(requestId, data.rawAddress.toInt(), dataSize.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpGetContentLength")
private external fun wasiLibcPspSceHttpGetContentLength(p0: Int, p1: Int): Int

public actual fun sceHttpGetContentLength(requestId: Int, contentLength: MutPtr): Int =
    wasiLibcPspSceHttpGetContentLength(requestId, contentLength.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpGetStatusCode")
private external fun wasiLibcPspSceHttpGetStatusCode(p0: Int, p1: Int): Int

public actual fun sceHttpGetStatusCode(requestId: Int, statusCode: MutPtr): Int =
    wasiLibcPspSceHttpGetStatusCode(requestId, statusCode.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetResolveTimeOut")
private external fun wasiLibcPspSceHttpSetResolveTimeOut(p0: Int, p1: Int): Int

public actual fun sceHttpSetResolveTimeOut(id: Int, timeout: UInt): Int =
    wasiLibcPspSceHttpSetResolveTimeOut(id, timeout.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetResolveRetry")
private external fun wasiLibcPspSceHttpSetResolveRetry(p0: Int, p1: Int): Int

public actual fun sceHttpSetResolveRetry(id: Int, count: Int): Int =
    wasiLibcPspSceHttpSetResolveRetry(id, count)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetConnectTimeOut")
private external fun wasiLibcPspSceHttpSetConnectTimeOut(p0: Int, p1: Int): Int

public actual fun sceHttpSetConnectTimeOut(id: Int, timeout: UInt): Int =
    wasiLibcPspSceHttpSetConnectTimeOut(id, timeout.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetSendTimeOut")
private external fun wasiLibcPspSceHttpSetSendTimeOut(p0: Int, p1: Int): Int

public actual fun sceHttpSetSendTimeOut(id: Int, timeout: UInt): Int =
    wasiLibcPspSceHttpSetSendTimeOut(id, timeout.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetRecvTimeOut")
private external fun wasiLibcPspSceHttpSetRecvTimeOut(p0: Int, p1: Int): Int

public actual fun sceHttpSetRecvTimeOut(id: Int, timeout: UInt): Int =
    wasiLibcPspSceHttpSetRecvTimeOut(id, timeout.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEnableKeepAlive")
private external fun wasiLibcPspSceHttpEnableKeepAlive(p0: Int): Int

public actual fun sceHttpEnableKeepAlive(id: Int): Int =
    wasiLibcPspSceHttpEnableKeepAlive(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDisableKeepAlive")
private external fun wasiLibcPspSceHttpDisableKeepAlive(p0: Int): Int

public actual fun sceHttpDisableKeepAlive(id: Int): Int =
    wasiLibcPspSceHttpDisableKeepAlive(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEnableRedirect")
private external fun wasiLibcPspSceHttpEnableRedirect(p0: Int): Int

public actual fun sceHttpEnableRedirect(id: Int): Int =
    wasiLibcPspSceHttpEnableRedirect(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDisableRedirect")
private external fun wasiLibcPspSceHttpDisableRedirect(p0: Int): Int

public actual fun sceHttpDisableRedirect(id: Int): Int =
    wasiLibcPspSceHttpDisableRedirect(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEnableCookie")
private external fun wasiLibcPspSceHttpEnableCookie(p0: Int): Int

public actual fun sceHttpEnableCookie(id: Int): Int =
    wasiLibcPspSceHttpEnableCookie(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDisableCookie")
private external fun wasiLibcPspSceHttpDisableCookie(p0: Int): Int

public actual fun sceHttpDisableCookie(id: Int): Int =
    wasiLibcPspSceHttpDisableCookie(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSaveSystemCookie")
private external fun wasiLibcPspSceHttpSaveSystemCookie(): Int

public actual fun sceHttpSaveSystemCookie(): Int =
    wasiLibcPspSceHttpSaveSystemCookie()

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpLoadSystemCookie")
private external fun wasiLibcPspSceHttpLoadSystemCookie(): Int

public actual fun sceHttpLoadSystemCookie(): Int =
    wasiLibcPspSceHttpLoadSystemCookie()

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpAddExtraHeader")
private external fun wasiLibcPspSceHttpAddExtraHeader(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceHttpAddExtraHeader(id: Int, name: MutPtr, value: MutPtr, unknown1: Int): Int =
    wasiLibcPspSceHttpAddExtraHeader(id, name.rawAddress.toInt(), value.rawAddress.toInt(), unknown1)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDeleteHeader")
private external fun wasiLibcPspSceHttpDeleteHeader(p0: Int, p1: Int): Int

public actual fun sceHttpDeleteHeader(id: Int, name: ConstPtr): Int =
    wasiLibcPspSceHttpDeleteHeader(id, name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpsInit")
private external fun wasiLibcPspSceHttpsInit(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sceHttpsInit(unknown1: Int, unknown2: Int, unknown3: Int, unknown4: Int): Int =
    wasiLibcPspSceHttpsInit(unknown1, unknown2, unknown3, unknown4)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpsEnd")
private external fun wasiLibcPspSceHttpsEnd(): Int

public actual fun sceHttpsEnd(): Int =
    wasiLibcPspSceHttpsEnd()

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpsLoadDefaultCert")
private external fun wasiLibcPspSceHttpsLoadDefaultCert(p0: Int, p1: Int): Int

public actual fun sceHttpsLoadDefaultCert(unknown1: Int, unknown2: Int): Int =
    wasiLibcPspSceHttpsLoadDefaultCert(unknown1, unknown2)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDisableAuth")
private external fun wasiLibcPspSceHttpDisableAuth(p0: Int): Int

public actual fun sceHttpDisableAuth(id: Int): Int =
    wasiLibcPspSceHttpDisableAuth(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpDisableCache")
private external fun wasiLibcPspSceHttpDisableCache(p0: Int): Int

public actual fun sceHttpDisableCache(id: Int): Int =
    wasiLibcPspSceHttpDisableCache(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEnableAuth")
private external fun wasiLibcPspSceHttpEnableAuth(p0: Int): Int

public actual fun sceHttpEnableAuth(id: Int): Int =
    wasiLibcPspSceHttpEnableAuth(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEnableCache")
private external fun wasiLibcPspSceHttpEnableCache(p0: Int): Int

public actual fun sceHttpEnableCache(id: Int): Int =
    wasiLibcPspSceHttpEnableCache(id)

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpEndCache")
private external fun wasiLibcPspSceHttpEndCache(): Int

public actual fun sceHttpEndCache(): Int =
    wasiLibcPspSceHttpEndCache()

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpGetAllHeader")
private external fun wasiLibcPspSceHttpGetAllHeader(p0: Int, p1: Int, p2: Int): Int

public actual fun sceHttpGetAllHeader(request: Int, header: MutPtr, headerSize: MutPtr): Int =
    wasiLibcPspSceHttpGetAllHeader(request, header.rawAddress.toInt(), headerSize.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpGetNetworkErrno")
private external fun wasiLibcPspSceHttpGetNetworkErrno(p0: Int, p1: Int): Int

public actual fun sceHttpGetNetworkErrno(request: Int, errNum: MutPtr): Int =
    wasiLibcPspSceHttpGetNetworkErrno(request, errNum.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpGetProxy")
private external fun wasiLibcPspSceHttpGetProxy(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Int

public actual fun sceHttpGetProxy(id: Int, activateFlag: MutPtr, mode: MutPtr, proxyHost: MutPtr, len: Usize, proxyPort: MutPtr): Int =
    wasiLibcPspSceHttpGetProxy(id, activateFlag.rawAddress.toInt(), mode.rawAddress.toInt(), proxyHost.rawAddress.toInt(), len.toLong(), proxyPort.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpInitCache")
private external fun wasiLibcPspSceHttpInitCache(p0: Long): Int

public actual fun sceHttpInitCache(maxSize: Usize): Int =
    wasiLibcPspSceHttpInitCache(maxSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetAuthInfoCB")
private external fun wasiLibcPspSceHttpSetAuthInfoCB(p0: Int, p1: Int): Int

public actual fun sceHttpSetAuthInfoCB(id: Int, cbfunc: CFnPtr?): Int =
    wasiLibcPspSceHttpSetAuthInfoCB(id, (cbfunc?.rawAddress ?: 0L).toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetProxy")
private external fun wasiLibcPspSceHttpSetProxy(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceHttpSetProxy(id: Int, activateFlag: Int, mode: Int, newProxyHost: ConstPtr, newProxyPort: UShort): Int =
    wasiLibcPspSceHttpSetProxy(id, activateFlag, mode, newProxyHost.rawAddress.toInt(), newProxyPort.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetResHeaderMaxSize")
private external fun wasiLibcPspSceHttpSetResHeaderMaxSize(p0: Int, p1: Int): Int

public actual fun sceHttpSetResHeaderMaxSize(id: Int, headerSize: UInt): Int =
    wasiLibcPspSceHttpSetResHeaderMaxSize(id, headerSize.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceHttpSetMallocFunction")
private external fun wasiLibcPspSceHttpSetMallocFunction(p0: Int, p1: Int, p2: Int): Int

public actual fun sceHttpSetMallocFunction(mallocFunc: CFnPtr?, freeFunc: CFnPtr?, reallocFunc: CFnPtr?): Int =
    wasiLibcPspSceHttpSetMallocFunction((mallocFunc?.rawAddress ?: 0L).toInt(), (freeFunc?.rawAddress ?: 0L).toInt(), (reallocFunc?.rawAddress ?: 0L).toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverInit")
private external fun wasiLibcPspSceNetResolverInit(): Int

public actual fun sceNetResolverInit(): Int =
    wasiLibcPspSceNetResolverInit()

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverCreate")
private external fun wasiLibcPspSceNetResolverCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun sceNetResolverCreate(rid: MutPtr, buf: MutPtr, bufLength: UInt): Int =
    wasiLibcPspSceNetResolverCreate(rid.rawAddress.toInt(), buf.rawAddress.toInt(), bufLength.toInt())

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverDelete")
private external fun wasiLibcPspSceNetResolverDelete(p0: Int): Int

public actual fun sceNetResolverDelete(rid: Int): Int =
    wasiLibcPspSceNetResolverDelete(rid)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverStartNtoA")
private external fun wasiLibcPspSceNetResolverStartNtoA(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sceNetResolverStartNtoA(rid: Int, hostname: ConstPtr, addr: MutPtr, timeout: UInt, retry: Int): Int =
    wasiLibcPspSceNetResolverStartNtoA(rid, hostname.rawAddress.toInt(), addr.rawAddress.toInt(), timeout.toInt(), retry)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverStartAtoN")
private external fun wasiLibcPspSceNetResolverStartAtoN(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun sceNetResolverStartAtoN(rid: Int, addr: ConstPtr, hostname: MutPtr, hostnameLen: UInt, timeout: UInt, retry: Int): Int =
    wasiLibcPspSceNetResolverStartAtoN(rid, addr.rawAddress.toInt(), hostname.rawAddress.toInt(), hostnameLen.toInt(), timeout.toInt(), retry)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverStop")
private external fun wasiLibcPspSceNetResolverStop(p0: Int): Int

public actual fun sceNetResolverStop(rid: Int): Int =
    wasiLibcPspSceNetResolverStop(rid)

@kotlin.wasm.WasmImport("libc", "libcPspSceNetResolverTerm")
private external fun wasiLibcPspSceNetResolverTerm(): Int

public actual fun sceNetResolverTerm(): Int =
    wasiLibcPspSceNetResolverTerm()
