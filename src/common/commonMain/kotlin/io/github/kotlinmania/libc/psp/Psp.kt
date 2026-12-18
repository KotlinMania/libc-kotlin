// port-lint: source psp.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.psp

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.U128
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// PSP C type definitions
//
// These type declarations are not enough, as they must be ultimately resolved
// by the linker. Crates that use these definitions must, somewhere in the
// crate graph, include a Note provider crate such as the `psp` crate.

public fun interface FnCallback {
    public operator fun invoke(args: Usize, argp: MutPtr): Int
}

public fun interface FnCallback1 {
    public operator fun invoke(common: MutPtr): UInt
}

public fun interface FnCallback2 {
    public operator fun invoke(arg1: Int, arg2: Int, arg: MutPtr): Int
}

public fun interface FnCallback3 {
    public operator fun invoke(uid: SceUid, arg1: MutPtr, arg2: MutPtr, arg3: MutPtr): UInt
}

public fun interface FnCallback4 {
    public operator fun invoke(uid: SceUid, arg1: Long, arg2: Long, arg3: MutPtr): UInt
}

public fun interface FnCallback5 {
    public operator fun invoke(mask: Int, thid: SceUid, common: MutPtr): Int
}

public fun interface FnCallback6 {
    public operator fun invoke(data: MutPtr, numPackets: Int, param: MutPtr): Int
}

public fun interface FnCallback7 {
    public operator fun invoke(id: Int, arg: MutPtr)
}

public fun interface FnCallback8 {
    public operator fun invoke(flag: Int, error: Int, unknown: MutPtr)
}

public fun interface FnCallback9 {
    public operator fun invoke(matchingId: Int, event: Int, mac: MutPtr, optLen: Int, optData: MutPtr)
}

public fun interface FnCallback10 {
    public operator fun invoke(oldState: Int, newState: Int, event: Int, error: Int, pArg: MutPtr)
}

public fun interface FnCallback11 {
    public operator fun invoke(request: Int, authType: HttpAuthType, realm: ConstPtr, username: MutPtr, password: MutPtr, needEntity: Int, entityBody: MutPtr, entitySize: MutPtr, save: MutPtr): Int
}

public fun interface FnCallback12 {
    public operator fun invoke(size: Usize): MutPtr
}

public fun interface FnCallback13 {
    public operator fun invoke(p: MutPtr)
}

public fun interface FnCallback14 {
    public operator fun invoke(p: MutPtr, size: Usize): MutPtr
}

public typealias IntmaxT = Long

public typealias UintmaxT = ULong

public typealias SizeT = Usize

public typealias PtrdiffT = Isize

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias SsizeT = Isize

public fun interface SceKernelVTimerHandler {
    public operator fun invoke(uid: SceUid, arg1: MutPtr, arg2: MutPtr, arg3: MutPtr): UInt
}

public fun interface SceKernelVTimerHandlerWide {
    public operator fun invoke(uid: SceUid, arg1: Long, arg2: Long, arg3: MutPtr): UInt
}

public fun interface SceKernelThreadEventHandler {
    public operator fun invoke(mask: Int, thid: SceUid, common: MutPtr): Int
}

public fun interface SceKernelAlarmHandler {
    public operator fun invoke(common: MutPtr): UInt
}

public fun interface SceKernelCallbackFunction {
    public operator fun invoke(arg1: Int, arg2: Int, arg: MutPtr): Int
}

public fun interface SceKernelThreadEntry {
    public operator fun invoke(args: Usize, argp: MutPtr): Int
}

public fun interface PowerCallback {
    public operator fun invoke(unknown: Int, powerInfo: Int)
}

public typealias IoPermissions = Int

public fun interface UmdCallback {
    public operator fun invoke(unknown: Int, event: Int): Int
}

public fun interface SceMpegRingbufferCbFn {
    public operator fun invoke(data: MutPtr, numPackets: Int, param: MutPtr): Int
}

public typealias SceMpegRingbufferCb = SceMpegRingbufferCbFn?

public fun interface GuCallbackFn {
    public operator fun invoke(id: Int, arg: MutPtr)
}

public typealias GuCallback = GuCallbackFn?

public fun interface GuSwapBuffersCallbackFn {
    public operator fun invoke(display: MutPtr, render: MutPtr)
}

public typealias GuSwapBuffersCallback = GuSwapBuffersCallbackFn?

public fun interface SceNetAdhocctlHandlerFn {
    public operator fun invoke(flag: Int, error: Int, unknown: MutPtr)
}

public typealias SceNetAdhocctlHandler = SceNetAdhocctlHandlerFn?

public fun interface AdhocMatchingCallbackFn {
    public operator fun invoke(matchingId: Int, event: Int, mac: MutPtr, optLen: Int, optData: MutPtr)
}

public typealias AdhocMatchingCallback = AdhocMatchingCallbackFn?

public fun interface SceNetApctlHandlerFn {
    public operator fun invoke(oldState: Int, newState: Int, event: Int, error: Int, pArg: MutPtr)
}

public typealias SceNetApctlHandler = SceNetApctlHandlerFn?

public fun interface HttpMallocFunctionFn {
    public operator fun invoke(size: Usize): MutPtr
}

public typealias HttpMallocFunction = HttpMallocFunctionFn?

public fun interface HttpReallocFunctionFn {
    public operator fun invoke(p: MutPtr, size: Usize): MutPtr
}

public typealias HttpReallocFunction = HttpReallocFunctionFn?

public fun interface HttpFreeFunctionFn {
    public operator fun invoke(p: MutPtr)
}

public typealias HttpFreeFunction = HttpFreeFunctionFn?

public fun interface HttpPasswordCBFn {
    public operator fun invoke(request: Int, authType: HttpAuthType, realm: ConstPtr, username: MutPtr, password: MutPtr, needEntity: Int, entityBody: MutPtr, entitySize: MutPtr, save: MutPtr): Int
}

public typealias HttpPasswordCB = HttpPasswordCBFn?

public typealias SocklenT = UInt

public sealed class AudioFormat(
    public val value: UInt,
) {
    public data object Stereo : AudioFormat(0u)
    public data object Mono : AudioFormat(0x10u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): AudioFormat =
            when (value) {
                AudioFormat.Stereo.value -> AudioFormat.Stereo
                AudioFormat.Mono.value -> AudioFormat.Mono
                else -> throw IllegalArgumentException("Invalid AudioFormat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<AudioFormat> =
            TransparentTypeLayout<AudioFormat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DisplayMode(
    public val value: UInt,
) {
    public data object Lcd : DisplayMode(0u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): DisplayMode =
            when (value) {
                DisplayMode.Lcd.value -> DisplayMode.Lcd
                else -> throw IllegalArgumentException("Invalid DisplayMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DisplayMode> =
            TransparentTypeLayout<DisplayMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DisplayPixelFormat(
    public val value: UInt,
) {
    public data object Psm5650 : DisplayPixelFormat(0u)
    public data object Psm5551 : DisplayPixelFormat(1u)
    public data object Psm4444 : DisplayPixelFormat(2u)
    public data object Psm8888 : DisplayPixelFormat(3u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): DisplayPixelFormat =
            when (value) {
                DisplayPixelFormat.Psm5650.value -> DisplayPixelFormat.Psm5650
                DisplayPixelFormat.Psm5551.value -> DisplayPixelFormat.Psm5551
                DisplayPixelFormat.Psm4444.value -> DisplayPixelFormat.Psm4444
                DisplayPixelFormat.Psm8888.value -> DisplayPixelFormat.Psm8888
                else -> throw IllegalArgumentException("Invalid DisplayPixelFormat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DisplayPixelFormat> =
            TransparentTypeLayout<DisplayPixelFormat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DisplaySetBufSync(
    public val value: UInt,
) {
    public data object Immediate : DisplaySetBufSync(0u)
    public data object NextFrame : DisplaySetBufSync(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): DisplaySetBufSync =
            when (value) {
                DisplaySetBufSync.Immediate.value -> DisplaySetBufSync.Immediate
                DisplaySetBufSync.NextFrame.value -> DisplaySetBufSync.NextFrame
                else -> throw IllegalArgumentException("Invalid DisplaySetBufSync discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DisplaySetBufSync> =
            TransparentTypeLayout<DisplaySetBufSync, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class AudioOutputFrequency(
    public val value: Int,
) {
    public data object Khz48 : AudioOutputFrequency(48000)
    public data object Khz441 : AudioOutputFrequency(44100)
    public data object Khz32 : AudioOutputFrequency(32000)
    public data object Khz24 : AudioOutputFrequency(24000)
    public data object Khz2205 : AudioOutputFrequency(22050)
    public data object Khz16 : AudioOutputFrequency(16000)
    public data object Khz12 : AudioOutputFrequency(12000)
    public data object Khz11025 : AudioOutputFrequency(11025)
    public data object Khz8 : AudioOutputFrequency(8000)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Khz48 -> "Khz48"
            Khz441 -> "Khz44_1"
            Khz32 -> "Khz32"
            Khz24 -> "Khz24"
            Khz2205 -> "Khz22_05"
            Khz16 -> "Khz16"
            Khz12 -> "Khz12"
            Khz11025 -> "Khz11_025"
            Khz8 -> "Khz8"
        }

    public companion object {
        public fun fromValue(value: Int): AudioOutputFrequency =
            when (value) {
                AudioOutputFrequency.Khz48.value -> AudioOutputFrequency.Khz48
                AudioOutputFrequency.Khz441.value -> AudioOutputFrequency.Khz441
                AudioOutputFrequency.Khz32.value -> AudioOutputFrequency.Khz32
                AudioOutputFrequency.Khz24.value -> AudioOutputFrequency.Khz24
                AudioOutputFrequency.Khz2205.value -> AudioOutputFrequency.Khz2205
                AudioOutputFrequency.Khz16.value -> AudioOutputFrequency.Khz16
                AudioOutputFrequency.Khz12.value -> AudioOutputFrequency.Khz12
                AudioOutputFrequency.Khz11025.value -> AudioOutputFrequency.Khz11025
                AudioOutputFrequency.Khz8.value -> AudioOutputFrequency.Khz8
                else -> throw IllegalArgumentException("Invalid AudioOutputFrequency discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<AudioOutputFrequency> =
            TransparentTypeLayout<AudioOutputFrequency, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class AudioInputFrequency(
    public val value: Int,
) {
    public data object Khz441 : AudioInputFrequency(44100)
    public data object Khz2205 : AudioInputFrequency(22050)
    public data object Khz11025 : AudioInputFrequency(11025)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Khz441 -> "Khz44_1"
            Khz2205 -> "Khz22_05"
            Khz11025 -> "Khz11_025"
        }

    public companion object {
        public fun fromValue(value: Int): AudioInputFrequency =
            when (value) {
                AudioInputFrequency.Khz441.value -> AudioInputFrequency.Khz441
                AudioInputFrequency.Khz2205.value -> AudioInputFrequency.Khz2205
                AudioInputFrequency.Khz11025.value -> AudioInputFrequency.Khz11025
                else -> throw IllegalArgumentException("Invalid AudioInputFrequency discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<AudioInputFrequency> =
            TransparentTypeLayout<AudioInputFrequency, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class CtrlMode(
    public val value: UInt,
) {
    public data object Digital : CtrlMode(0u)
    public data object Analog : CtrlMode(Digital.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): CtrlMode =
            when (value) {
                CtrlMode.Digital.value -> CtrlMode.Digital
                CtrlMode.Analog.value -> CtrlMode.Analog
                else -> throw IllegalArgumentException("Invalid CtrlMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<CtrlMode> =
            TransparentTypeLayout<CtrlMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GeMatrixType(
    public val value: Int,
) {
    public data object Bone0 : GeMatrixType(0)
    public data object Bone1 : GeMatrixType(Bone0.value + 1)
    public data object Bone2 : GeMatrixType(Bone1.value + 1)
    public data object Bone3 : GeMatrixType(Bone2.value + 1)
    public data object Bone4 : GeMatrixType(Bone3.value + 1)
    public data object Bone5 : GeMatrixType(Bone4.value + 1)
    public data object Bone6 : GeMatrixType(Bone5.value + 1)
    public data object Bone7 : GeMatrixType(Bone6.value + 1)
    public data object World : GeMatrixType(Bone7.value + 1)
    public data object View : GeMatrixType(World.value + 1)
    public data object Projection : GeMatrixType(View.value + 1)
    public data object TexGen : GeMatrixType(Projection.value + 1)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): GeMatrixType =
            when (value) {
                GeMatrixType.Bone0.value -> GeMatrixType.Bone0
                GeMatrixType.Bone1.value -> GeMatrixType.Bone1
                GeMatrixType.Bone2.value -> GeMatrixType.Bone2
                GeMatrixType.Bone3.value -> GeMatrixType.Bone3
                GeMatrixType.Bone4.value -> GeMatrixType.Bone4
                GeMatrixType.Bone5.value -> GeMatrixType.Bone5
                GeMatrixType.Bone6.value -> GeMatrixType.Bone6
                GeMatrixType.Bone7.value -> GeMatrixType.Bone7
                GeMatrixType.World.value -> GeMatrixType.World
                GeMatrixType.View.value -> GeMatrixType.View
                GeMatrixType.Projection.value -> GeMatrixType.Projection
                GeMatrixType.TexGen.value -> GeMatrixType.TexGen
                else -> throw IllegalArgumentException("Invalid GeMatrixType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GeMatrixType> =
            TransparentTypeLayout<GeMatrixType, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class GeListState(
    public val value: Int,
) {
    public data object Done : GeListState(0)
    public data object Queued : GeListState(Done.value + 1)
    public data object DrawingDone : GeListState(Queued.value + 1)
    public data object StallReached : GeListState(DrawingDone.value + 1)
    public data object CancelDone : GeListState(StallReached.value + 1)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): GeListState =
            when (value) {
                GeListState.Done.value -> GeListState.Done
                GeListState.Queued.value -> GeListState.Queued
                GeListState.DrawingDone.value -> GeListState.DrawingDone
                GeListState.StallReached.value -> GeListState.StallReached
                GeListState.CancelDone.value -> GeListState.CancelDone
                else -> throw IllegalArgumentException("Invalid GeListState discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GeListState> =
            TransparentTypeLayout<GeListState, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class GeCommand(
    public val value: UByte,
) {
    public data object Nop : GeCommand(0u.toUByte())
    public data object Vaddr : GeCommand(0x1u.toUByte())
    public data object Iaddr : GeCommand(0x2u.toUByte())
    public data object Prim : GeCommand(0x4u.toUByte())
    public data object Bezier : GeCommand(0x5u.toUByte())
    public data object Spline : GeCommand(0x6u.toUByte())
    public data object BoundingBox : GeCommand(0x7u.toUByte())
    public data object Jump : GeCommand(0x8u.toUByte())
    public data object BJump : GeCommand(0x9u.toUByte())
    public data object Call : GeCommand(0xau.toUByte())
    public data object Ret : GeCommand(0xbu.toUByte())
    public data object End : GeCommand(0xcu.toUByte())
    public data object Signal : GeCommand(0xeu.toUByte())
    public data object Finish : GeCommand(0xfu.toUByte())
    public data object Base : GeCommand(0x10u.toUByte())
    public data object VertexType : GeCommand(0x12u.toUByte())
    public data object OffsetAddr : GeCommand(0x13u.toUByte())
    public data object Origin : GeCommand(0x14u.toUByte())
    public data object Region1 : GeCommand(0x15u.toUByte())
    public data object Region2 : GeCommand(0x16u.toUByte())
    public data object LightingEnable : GeCommand(0x17u.toUByte())
    public data object LightEnable0 : GeCommand(0x18u.toUByte())
    public data object LightEnable1 : GeCommand(0x19u.toUByte())
    public data object LightEnable2 : GeCommand(0x1au.toUByte())
    public data object LightEnable3 : GeCommand(0x1bu.toUByte())
    public data object DepthClampEnable : GeCommand(0x1cu.toUByte())
    public data object CullFaceEnable : GeCommand(0x1du.toUByte())
    public data object TextureMapEnable : GeCommand(0x1eu.toUByte())
    public data object FogEnable : GeCommand(0x1fu.toUByte())
    public data object DitherEnable : GeCommand(0x20u.toUByte())
    public data object AlphaBlendEnable : GeCommand(0x21u.toUByte())
    public data object AlphaTestEnable : GeCommand(0x22u.toUByte())
    public data object ZTestEnable : GeCommand(0x23u.toUByte())
    public data object StencilTestEnable : GeCommand(0x24u.toUByte())
    public data object AntiAliasEnable : GeCommand(0x25u.toUByte())
    public data object PatchCullEnable : GeCommand(0x26u.toUByte())
    public data object ColorTestEnable : GeCommand(0x27u.toUByte())
    public data object LogicOpEnable : GeCommand(0x28u.toUByte())
    public data object BoneMatrixNumber : GeCommand(0x2au.toUByte())
    public data object BoneMatrixData : GeCommand(0x2bu.toUByte())
    public data object MorphWeight0 : GeCommand(0x2cu.toUByte())
    public data object MorphWeight1 : GeCommand(0x2du.toUByte())
    public data object MorphWeight2 : GeCommand(0x2eu.toUByte())
    public data object MorphWeight3 : GeCommand(0x2fu.toUByte())
    public data object MorphWeight4 : GeCommand(0x30u.toUByte())
    public data object MorphWeight5 : GeCommand(0x31u.toUByte())
    public data object MorphWeight6 : GeCommand(0x32u.toUByte())
    public data object MorphWeight7 : GeCommand(0x33u.toUByte())
    public data object PatchDivision : GeCommand(0x36u.toUByte())
    public data object PatchPrimitive : GeCommand(0x37u.toUByte())
    public data object PatchFacing : GeCommand(0x38u.toUByte())
    public data object WorldMatrixNumber : GeCommand(0x3au.toUByte())
    public data object WorldMatrixData : GeCommand(0x3bu.toUByte())
    public data object ViewMatrixNumber : GeCommand(0x3cu.toUByte())
    public data object ViewMatrixData : GeCommand(0x3du.toUByte())
    public data object ProjMatrixNumber : GeCommand(0x3eu.toUByte())
    public data object ProjMatrixData : GeCommand(0x3fu.toUByte())
    public data object TGenMatrixNumber : GeCommand(0x40u.toUByte())
    public data object TGenMatrixData : GeCommand(0x41u.toUByte())
    public data object ViewportXScale : GeCommand(0x42u.toUByte())
    public data object ViewportYScale : GeCommand(0x43u.toUByte())
    public data object ViewportZScale : GeCommand(0x44u.toUByte())
    public data object ViewportXCenter : GeCommand(0x45u.toUByte())
    public data object ViewportYCenter : GeCommand(0x46u.toUByte())
    public data object ViewportZCenter : GeCommand(0x47u.toUByte())
    public data object TexScaleU : GeCommand(0x48u.toUByte())
    public data object TexScaleV : GeCommand(0x49u.toUByte())
    public data object TexOffsetU : GeCommand(0x4au.toUByte())
    public data object TexOffsetV : GeCommand(0x4bu.toUByte())
    public data object OffsetX : GeCommand(0x4cu.toUByte())
    public data object OffsetY : GeCommand(0x4du.toUByte())
    public data object ShadeMode : GeCommand(0x50u.toUByte())
    public data object ReverseNormal : GeCommand(0x51u.toUByte())
    public data object MaterialUpdate : GeCommand(0x53u.toUByte())
    public data object MaterialEmissive : GeCommand(0x54u.toUByte())
    public data object MaterialAmbient : GeCommand(0x55u.toUByte())
    public data object MaterialDiffuse : GeCommand(0x56u.toUByte())
    public data object MaterialSpecular : GeCommand(0x57u.toUByte())
    public data object MaterialAlpha : GeCommand(0x58u.toUByte())
    public data object MaterialSpecularCoef : GeCommand(0x5bu.toUByte())
    public data object AmbientColor : GeCommand(0x5cu.toUByte())
    public data object AmbientAlpha : GeCommand(0x5du.toUByte())
    public data object LightMode : GeCommand(0x5eu.toUByte())
    public data object LightType0 : GeCommand(0x5fu.toUByte())
    public data object LightType1 : GeCommand(0x60u.toUByte())
    public data object LightType2 : GeCommand(0x61u.toUByte())
    public data object LightType3 : GeCommand(0x62u.toUByte())
    public data object Light0X : GeCommand(0x63u.toUByte())
    public data object Light0Y : GeCommand((Light0X.value + 1u).toUByte())
    public data object Light0Z : GeCommand((Light0Y.value + 1u).toUByte())
    public data object Light1X : GeCommand((Light0Z.value + 1u).toUByte())
    public data object Light1Y : GeCommand((Light1X.value + 1u).toUByte())
    public data object Light1Z : GeCommand((Light1Y.value + 1u).toUByte())
    public data object Light2X : GeCommand((Light1Z.value + 1u).toUByte())
    public data object Light2Y : GeCommand((Light2X.value + 1u).toUByte())
    public data object Light2Z : GeCommand((Light2Y.value + 1u).toUByte())
    public data object Light3X : GeCommand((Light2Z.value + 1u).toUByte())
    public data object Light3Y : GeCommand((Light3X.value + 1u).toUByte())
    public data object Light3Z : GeCommand((Light3Y.value + 1u).toUByte())
    public data object Light0DirectionX : GeCommand(0x6fu.toUByte())
    public data object Light0DirectionY : GeCommand((Light0DirectionX.value + 1u).toUByte())
    public data object Light0DirectionZ : GeCommand((Light0DirectionY.value + 1u).toUByte())
    public data object Light1DirectionX : GeCommand((Light0DirectionZ.value + 1u).toUByte())
    public data object Light1DirectionY : GeCommand((Light1DirectionX.value + 1u).toUByte())
    public data object Light1DirectionZ : GeCommand((Light1DirectionY.value + 1u).toUByte())
    public data object Light2DirectionX : GeCommand((Light1DirectionZ.value + 1u).toUByte())
    public data object Light2DirectionY : GeCommand((Light2DirectionX.value + 1u).toUByte())
    public data object Light2DirectionZ : GeCommand((Light2DirectionY.value + 1u).toUByte())
    public data object Light3DirectionX : GeCommand((Light2DirectionZ.value + 1u).toUByte())
    public data object Light3DirectionY : GeCommand((Light3DirectionX.value + 1u).toUByte())
    public data object Light3DirectionZ : GeCommand((Light3DirectionY.value + 1u).toUByte())
    public data object Light0ConstantAtten : GeCommand(0x7bu.toUByte())
    public data object Light0LinearAtten : GeCommand((Light0ConstantAtten.value + 1u).toUByte())
    public data object Light0QuadtraticAtten : GeCommand((Light0LinearAtten.value + 1u).toUByte())
    public data object Light1ConstantAtten : GeCommand((Light0QuadtraticAtten.value + 1u).toUByte())
    public data object Light1LinearAtten : GeCommand((Light1ConstantAtten.value + 1u).toUByte())
    public data object Light1QuadtraticAtten : GeCommand((Light1LinearAtten.value + 1u).toUByte())
    public data object Light2ConstantAtten : GeCommand((Light1QuadtraticAtten.value + 1u).toUByte())
    public data object Light2LinearAtten : GeCommand((Light2ConstantAtten.value + 1u).toUByte())
    public data object Light2QuadtraticAtten : GeCommand((Light2LinearAtten.value + 1u).toUByte())
    public data object Light3ConstantAtten : GeCommand((Light2QuadtraticAtten.value + 1u).toUByte())
    public data object Light3LinearAtten : GeCommand((Light3ConstantAtten.value + 1u).toUByte())
    public data object Light3QuadtraticAtten : GeCommand((Light3LinearAtten.value + 1u).toUByte())
    public data object Light0ExponentAtten : GeCommand(0x87u.toUByte())
    public data object Light1ExponentAtten : GeCommand((Light0ExponentAtten.value + 1u).toUByte())
    public data object Light2ExponentAtten : GeCommand((Light1ExponentAtten.value + 1u).toUByte())
    public data object Light3ExponentAtten : GeCommand((Light2ExponentAtten.value + 1u).toUByte())
    public data object Light0CutoffAtten : GeCommand(0x8bu.toUByte())
    public data object Light1CutoffAtten : GeCommand((Light0CutoffAtten.value + 1u).toUByte())
    public data object Light2CutoffAtten : GeCommand((Light1CutoffAtten.value + 1u).toUByte())
    public data object Light3CutoffAtten : GeCommand((Light2CutoffAtten.value + 1u).toUByte())
    public data object Light0Ambient : GeCommand(0x8fu.toUByte())
    public data object Light0Diffuse : GeCommand((Light0Ambient.value + 1u).toUByte())
    public data object Light0Specular : GeCommand((Light0Diffuse.value + 1u).toUByte())
    public data object Light1Ambient : GeCommand((Light0Specular.value + 1u).toUByte())
    public data object Light1Diffuse : GeCommand((Light1Ambient.value + 1u).toUByte())
    public data object Light1Specular : GeCommand((Light1Diffuse.value + 1u).toUByte())
    public data object Light2Ambient : GeCommand((Light1Specular.value + 1u).toUByte())
    public data object Light2Diffuse : GeCommand((Light2Ambient.value + 1u).toUByte())
    public data object Light2Specular : GeCommand((Light2Diffuse.value + 1u).toUByte())
    public data object Light3Ambient : GeCommand((Light2Specular.value + 1u).toUByte())
    public data object Light3Diffuse : GeCommand((Light3Ambient.value + 1u).toUByte())
    public data object Light3Specular : GeCommand((Light3Diffuse.value + 1u).toUByte())
    public data object Cull : GeCommand(0x9bu.toUByte())
    public data object FrameBufPtr : GeCommand(0x9cu.toUByte())
    public data object FrameBufWidth : GeCommand(0x9du.toUByte())
    public data object ZBufPtr : GeCommand(0x9eu.toUByte())
    public data object ZBufWidth : GeCommand(0x9fu.toUByte())
    public data object TexAddr0 : GeCommand(0xa0u.toUByte())
    public data object TexAddr1 : GeCommand((TexAddr0.value + 1u).toUByte())
    public data object TexAddr2 : GeCommand((TexAddr1.value + 1u).toUByte())
    public data object TexAddr3 : GeCommand((TexAddr2.value + 1u).toUByte())
    public data object TexAddr4 : GeCommand((TexAddr3.value + 1u).toUByte())
    public data object TexAddr5 : GeCommand((TexAddr4.value + 1u).toUByte())
    public data object TexAddr6 : GeCommand((TexAddr5.value + 1u).toUByte())
    public data object TexAddr7 : GeCommand((TexAddr6.value + 1u).toUByte())
    public data object TexBufWidth0 : GeCommand(0xa8u.toUByte())
    public data object TexBufWidth1 : GeCommand((TexBufWidth0.value + 1u).toUByte())
    public data object TexBufWidth2 : GeCommand((TexBufWidth1.value + 1u).toUByte())
    public data object TexBufWidth3 : GeCommand((TexBufWidth2.value + 1u).toUByte())
    public data object TexBufWidth4 : GeCommand((TexBufWidth3.value + 1u).toUByte())
    public data object TexBufWidth5 : GeCommand((TexBufWidth4.value + 1u).toUByte())
    public data object TexBufWidth6 : GeCommand((TexBufWidth5.value + 1u).toUByte())
    public data object TexBufWidth7 : GeCommand((TexBufWidth6.value + 1u).toUByte())
    public data object ClutAddr : GeCommand(0xb0u.toUByte())
    public data object ClutAddrUpper : GeCommand(0xb1u.toUByte())
    public data object TransferSrc : GeCommand((ClutAddrUpper.value + 1u).toUByte())
    public data object TransferSrcW : GeCommand((TransferSrc.value + 1u).toUByte())
    public data object TransferDst : GeCommand((TransferSrcW.value + 1u).toUByte())
    public data object TransferDstW : GeCommand((TransferDst.value + 1u).toUByte())
    public data object TexSize0 : GeCommand(0xb8u.toUByte())
    public data object TexSize1 : GeCommand((TexSize0.value + 1u).toUByte())
    public data object TexSize2 : GeCommand((TexSize1.value + 1u).toUByte())
    public data object TexSize3 : GeCommand((TexSize2.value + 1u).toUByte())
    public data object TexSize4 : GeCommand((TexSize3.value + 1u).toUByte())
    public data object TexSize5 : GeCommand((TexSize4.value + 1u).toUByte())
    public data object TexSize6 : GeCommand((TexSize5.value + 1u).toUByte())
    public data object TexSize7 : GeCommand((TexSize6.value + 1u).toUByte())
    public data object TexMapMode : GeCommand(0xc0u.toUByte())
    public data object TexShadeLs : GeCommand(0xc1u.toUByte())
    public data object TexMode : GeCommand(0xc2u.toUByte())
    public data object TexFormat : GeCommand(0xc3u.toUByte())
    public data object LoadClut : GeCommand(0xc4u.toUByte())
    public data object ClutFormat : GeCommand(0xc5u.toUByte())
    public data object TexFilter : GeCommand(0xc6u.toUByte())
    public data object TexWrap : GeCommand(0xc7u.toUByte())
    public data object TexLevel : GeCommand(0xc8u.toUByte())
    public data object TexFunc : GeCommand(0xc9u.toUByte())
    public data object TexEnvColor : GeCommand(0xcau.toUByte())
    public data object TexFlush : GeCommand(0xcbu.toUByte())
    public data object TexSync : GeCommand(0xccu.toUByte())
    public data object Fog1 : GeCommand(0xcdu.toUByte())
    public data object Fog2 : GeCommand(0xceu.toUByte())
    public data object FogColor : GeCommand(0xcfu.toUByte())
    public data object TexLodSlope : GeCommand(0xd0u.toUByte())
    public data object FramebufPixFormat : GeCommand(0xd2u.toUByte())
    public data object ClearMode : GeCommand(0xd3u.toUByte())
    public data object Scissor1 : GeCommand(0xd4u.toUByte())
    public data object Scissor2 : GeCommand(0xd5u.toUByte())
    public data object MinZ : GeCommand(0xd6u.toUByte())
    public data object MaxZ : GeCommand(0xd7u.toUByte())
    public data object ColorTest : GeCommand(0xd8u.toUByte())
    public data object ColorRef : GeCommand(0xd9u.toUByte())
    public data object ColorTestmask : GeCommand(0xdau.toUByte())
    public data object AlphaTest : GeCommand(0xdbu.toUByte())
    public data object StencilTest : GeCommand(0xdcu.toUByte())
    public data object StencilOp : GeCommand(0xddu.toUByte())
    public data object ZTest : GeCommand(0xdeu.toUByte())
    public data object BlendMode : GeCommand(0xdfu.toUByte())
    public data object BlendFixedA : GeCommand(0xe0u.toUByte())
    public data object BlendFixedB : GeCommand(0xe1u.toUByte())
    public data object Dith0 : GeCommand(0xe2u.toUByte())
    public data object Dith1 : GeCommand((Dith0.value + 1u).toUByte())
    public data object Dith2 : GeCommand((Dith1.value + 1u).toUByte())
    public data object Dith3 : GeCommand((Dith2.value + 1u).toUByte())
    public data object LogicOp : GeCommand(0xe6u.toUByte())
    public data object ZWriteDisable : GeCommand(0xe7u.toUByte())
    public data object MaskRgb : GeCommand(0xe8u.toUByte())
    public data object MaskAlpha : GeCommand(0xe9u.toUByte())
    public data object TransferStart : GeCommand(0xeau.toUByte())
    public data object TransferSrcPos : GeCommand(0xebu.toUByte())
    public data object TransferDstPos : GeCommand(0xecu.toUByte())
    public data object TransferSize : GeCommand(0xeeu.toUByte())
    public data object Vscx : GeCommand(0xf0u.toUByte())
    public data object Vscy : GeCommand(0xf1u.toUByte())
    public data object Vscz : GeCommand(0xf2u.toUByte())
    public data object Vtcs : GeCommand(0xf3u.toUByte())
    public data object Vtct : GeCommand(0xf4u.toUByte())
    public data object Vtcq : GeCommand(0xf5u.toUByte())
    public data object Vcv : GeCommand(0xf6u.toUByte())
    public data object Vap : GeCommand(0xf7u.toUByte())
    public data object Vfc : GeCommand(0xf8u.toUByte())
    public data object Vscv : GeCommand(0xf9u.toUByte())
    public data object Unknown03 : GeCommand(0x03u.toUByte())
    public data object Unknown0D : GeCommand(0x0du.toUByte())
    public data object Unknown11 : GeCommand(0x11u.toUByte())
    public data object Unknown29 : GeCommand(0x29u.toUByte())
    public data object Unknown34 : GeCommand(0x34u.toUByte())
    public data object Unknown35 : GeCommand(0x35u.toUByte())
    public data object Unknown39 : GeCommand(0x39u.toUByte())
    public data object Unknown4E : GeCommand(0x4eu.toUByte())
    public data object Unknown4F : GeCommand(0x4fu.toUByte())
    public data object Unknown52 : GeCommand(0x52u.toUByte())
    public data object Unknown59 : GeCommand(0x59u.toUByte())
    public data object Unknown5A : GeCommand(0x5au.toUByte())
    public data object UnknownB6 : GeCommand(0xb6u.toUByte())
    public data object UnknownB7 : GeCommand(0xb7u.toUByte())
    public data object UnknownD1 : GeCommand(0xd1u.toUByte())
    public data object UnknownED : GeCommand(0xedu.toUByte())
    public data object UnknownEF : GeCommand(0xefu.toUByte())
    public data object UnknownFA : GeCommand(0xfau.toUByte())
    public data object UnknownFB : GeCommand(0xfbu.toUByte())
    public data object UnknownFC : GeCommand(0xfcu.toUByte())
    public data object UnknownFD : GeCommand(0xfdu.toUByte())
    public data object UnknownFE : GeCommand(0xfeu.toUByte())
    public data object NopFF : GeCommand(0xffu.toUByte())

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UByte): GeCommand =
            when (value) {
                GeCommand.Nop.value -> GeCommand.Nop
                GeCommand.Vaddr.value -> GeCommand.Vaddr
                GeCommand.Iaddr.value -> GeCommand.Iaddr
                GeCommand.Prim.value -> GeCommand.Prim
                GeCommand.Bezier.value -> GeCommand.Bezier
                GeCommand.Spline.value -> GeCommand.Spline
                GeCommand.BoundingBox.value -> GeCommand.BoundingBox
                GeCommand.Jump.value -> GeCommand.Jump
                GeCommand.BJump.value -> GeCommand.BJump
                GeCommand.Call.value -> GeCommand.Call
                GeCommand.Ret.value -> GeCommand.Ret
                GeCommand.End.value -> GeCommand.End
                GeCommand.Signal.value -> GeCommand.Signal
                GeCommand.Finish.value -> GeCommand.Finish
                GeCommand.Base.value -> GeCommand.Base
                GeCommand.VertexType.value -> GeCommand.VertexType
                GeCommand.OffsetAddr.value -> GeCommand.OffsetAddr
                GeCommand.Origin.value -> GeCommand.Origin
                GeCommand.Region1.value -> GeCommand.Region1
                GeCommand.Region2.value -> GeCommand.Region2
                GeCommand.LightingEnable.value -> GeCommand.LightingEnable
                GeCommand.LightEnable0.value -> GeCommand.LightEnable0
                GeCommand.LightEnable1.value -> GeCommand.LightEnable1
                GeCommand.LightEnable2.value -> GeCommand.LightEnable2
                GeCommand.LightEnable3.value -> GeCommand.LightEnable3
                GeCommand.DepthClampEnable.value -> GeCommand.DepthClampEnable
                GeCommand.CullFaceEnable.value -> GeCommand.CullFaceEnable
                GeCommand.TextureMapEnable.value -> GeCommand.TextureMapEnable
                GeCommand.FogEnable.value -> GeCommand.FogEnable
                GeCommand.DitherEnable.value -> GeCommand.DitherEnable
                GeCommand.AlphaBlendEnable.value -> GeCommand.AlphaBlendEnable
                GeCommand.AlphaTestEnable.value -> GeCommand.AlphaTestEnable
                GeCommand.ZTestEnable.value -> GeCommand.ZTestEnable
                GeCommand.StencilTestEnable.value -> GeCommand.StencilTestEnable
                GeCommand.AntiAliasEnable.value -> GeCommand.AntiAliasEnable
                GeCommand.PatchCullEnable.value -> GeCommand.PatchCullEnable
                GeCommand.ColorTestEnable.value -> GeCommand.ColorTestEnable
                GeCommand.LogicOpEnable.value -> GeCommand.LogicOpEnable
                GeCommand.BoneMatrixNumber.value -> GeCommand.BoneMatrixNumber
                GeCommand.BoneMatrixData.value -> GeCommand.BoneMatrixData
                GeCommand.MorphWeight0.value -> GeCommand.MorphWeight0
                GeCommand.MorphWeight1.value -> GeCommand.MorphWeight1
                GeCommand.MorphWeight2.value -> GeCommand.MorphWeight2
                GeCommand.MorphWeight3.value -> GeCommand.MorphWeight3
                GeCommand.MorphWeight4.value -> GeCommand.MorphWeight4
                GeCommand.MorphWeight5.value -> GeCommand.MorphWeight5
                GeCommand.MorphWeight6.value -> GeCommand.MorphWeight6
                GeCommand.MorphWeight7.value -> GeCommand.MorphWeight7
                GeCommand.PatchDivision.value -> GeCommand.PatchDivision
                GeCommand.PatchPrimitive.value -> GeCommand.PatchPrimitive
                GeCommand.PatchFacing.value -> GeCommand.PatchFacing
                GeCommand.WorldMatrixNumber.value -> GeCommand.WorldMatrixNumber
                GeCommand.WorldMatrixData.value -> GeCommand.WorldMatrixData
                GeCommand.ViewMatrixNumber.value -> GeCommand.ViewMatrixNumber
                GeCommand.ViewMatrixData.value -> GeCommand.ViewMatrixData
                GeCommand.ProjMatrixNumber.value -> GeCommand.ProjMatrixNumber
                GeCommand.ProjMatrixData.value -> GeCommand.ProjMatrixData
                GeCommand.TGenMatrixNumber.value -> GeCommand.TGenMatrixNumber
                GeCommand.TGenMatrixData.value -> GeCommand.TGenMatrixData
                GeCommand.ViewportXScale.value -> GeCommand.ViewportXScale
                GeCommand.ViewportYScale.value -> GeCommand.ViewportYScale
                GeCommand.ViewportZScale.value -> GeCommand.ViewportZScale
                GeCommand.ViewportXCenter.value -> GeCommand.ViewportXCenter
                GeCommand.ViewportYCenter.value -> GeCommand.ViewportYCenter
                GeCommand.ViewportZCenter.value -> GeCommand.ViewportZCenter
                GeCommand.TexScaleU.value -> GeCommand.TexScaleU
                GeCommand.TexScaleV.value -> GeCommand.TexScaleV
                GeCommand.TexOffsetU.value -> GeCommand.TexOffsetU
                GeCommand.TexOffsetV.value -> GeCommand.TexOffsetV
                GeCommand.OffsetX.value -> GeCommand.OffsetX
                GeCommand.OffsetY.value -> GeCommand.OffsetY
                GeCommand.ShadeMode.value -> GeCommand.ShadeMode
                GeCommand.ReverseNormal.value -> GeCommand.ReverseNormal
                GeCommand.MaterialUpdate.value -> GeCommand.MaterialUpdate
                GeCommand.MaterialEmissive.value -> GeCommand.MaterialEmissive
                GeCommand.MaterialAmbient.value -> GeCommand.MaterialAmbient
                GeCommand.MaterialDiffuse.value -> GeCommand.MaterialDiffuse
                GeCommand.MaterialSpecular.value -> GeCommand.MaterialSpecular
                GeCommand.MaterialAlpha.value -> GeCommand.MaterialAlpha
                GeCommand.MaterialSpecularCoef.value -> GeCommand.MaterialSpecularCoef
                GeCommand.AmbientColor.value -> GeCommand.AmbientColor
                GeCommand.AmbientAlpha.value -> GeCommand.AmbientAlpha
                GeCommand.LightMode.value -> GeCommand.LightMode
                GeCommand.LightType0.value -> GeCommand.LightType0
                GeCommand.LightType1.value -> GeCommand.LightType1
                GeCommand.LightType2.value -> GeCommand.LightType2
                GeCommand.LightType3.value -> GeCommand.LightType3
                GeCommand.Light0X.value -> GeCommand.Light0X
                GeCommand.Light0Y.value -> GeCommand.Light0Y
                GeCommand.Light0Z.value -> GeCommand.Light0Z
                GeCommand.Light1X.value -> GeCommand.Light1X
                GeCommand.Light1Y.value -> GeCommand.Light1Y
                GeCommand.Light1Z.value -> GeCommand.Light1Z
                GeCommand.Light2X.value -> GeCommand.Light2X
                GeCommand.Light2Y.value -> GeCommand.Light2Y
                GeCommand.Light2Z.value -> GeCommand.Light2Z
                GeCommand.Light3X.value -> GeCommand.Light3X
                GeCommand.Light3Y.value -> GeCommand.Light3Y
                GeCommand.Light3Z.value -> GeCommand.Light3Z
                GeCommand.Light0DirectionX.value -> GeCommand.Light0DirectionX
                GeCommand.Light0DirectionY.value -> GeCommand.Light0DirectionY
                GeCommand.Light0DirectionZ.value -> GeCommand.Light0DirectionZ
                GeCommand.Light1DirectionX.value -> GeCommand.Light1DirectionX
                GeCommand.Light1DirectionY.value -> GeCommand.Light1DirectionY
                GeCommand.Light1DirectionZ.value -> GeCommand.Light1DirectionZ
                GeCommand.Light2DirectionX.value -> GeCommand.Light2DirectionX
                GeCommand.Light2DirectionY.value -> GeCommand.Light2DirectionY
                GeCommand.Light2DirectionZ.value -> GeCommand.Light2DirectionZ
                GeCommand.Light3DirectionX.value -> GeCommand.Light3DirectionX
                GeCommand.Light3DirectionY.value -> GeCommand.Light3DirectionY
                GeCommand.Light3DirectionZ.value -> GeCommand.Light3DirectionZ
                GeCommand.Light0ConstantAtten.value -> GeCommand.Light0ConstantAtten
                GeCommand.Light0LinearAtten.value -> GeCommand.Light0LinearAtten
                GeCommand.Light0QuadtraticAtten.value -> GeCommand.Light0QuadtraticAtten
                GeCommand.Light1ConstantAtten.value -> GeCommand.Light1ConstantAtten
                GeCommand.Light1LinearAtten.value -> GeCommand.Light1LinearAtten
                GeCommand.Light1QuadtraticAtten.value -> GeCommand.Light1QuadtraticAtten
                GeCommand.Light2ConstantAtten.value -> GeCommand.Light2ConstantAtten
                GeCommand.Light2LinearAtten.value -> GeCommand.Light2LinearAtten
                GeCommand.Light2QuadtraticAtten.value -> GeCommand.Light2QuadtraticAtten
                GeCommand.Light3ConstantAtten.value -> GeCommand.Light3ConstantAtten
                GeCommand.Light3LinearAtten.value -> GeCommand.Light3LinearAtten
                GeCommand.Light3QuadtraticAtten.value -> GeCommand.Light3QuadtraticAtten
                GeCommand.Light0ExponentAtten.value -> GeCommand.Light0ExponentAtten
                GeCommand.Light1ExponentAtten.value -> GeCommand.Light1ExponentAtten
                GeCommand.Light2ExponentAtten.value -> GeCommand.Light2ExponentAtten
                GeCommand.Light3ExponentAtten.value -> GeCommand.Light3ExponentAtten
                GeCommand.Light0CutoffAtten.value -> GeCommand.Light0CutoffAtten
                GeCommand.Light1CutoffAtten.value -> GeCommand.Light1CutoffAtten
                GeCommand.Light2CutoffAtten.value -> GeCommand.Light2CutoffAtten
                GeCommand.Light3CutoffAtten.value -> GeCommand.Light3CutoffAtten
                GeCommand.Light0Ambient.value -> GeCommand.Light0Ambient
                GeCommand.Light0Diffuse.value -> GeCommand.Light0Diffuse
                GeCommand.Light0Specular.value -> GeCommand.Light0Specular
                GeCommand.Light1Ambient.value -> GeCommand.Light1Ambient
                GeCommand.Light1Diffuse.value -> GeCommand.Light1Diffuse
                GeCommand.Light1Specular.value -> GeCommand.Light1Specular
                GeCommand.Light2Ambient.value -> GeCommand.Light2Ambient
                GeCommand.Light2Diffuse.value -> GeCommand.Light2Diffuse
                GeCommand.Light2Specular.value -> GeCommand.Light2Specular
                GeCommand.Light3Ambient.value -> GeCommand.Light3Ambient
                GeCommand.Light3Diffuse.value -> GeCommand.Light3Diffuse
                GeCommand.Light3Specular.value -> GeCommand.Light3Specular
                GeCommand.Cull.value -> GeCommand.Cull
                GeCommand.FrameBufPtr.value -> GeCommand.FrameBufPtr
                GeCommand.FrameBufWidth.value -> GeCommand.FrameBufWidth
                GeCommand.ZBufPtr.value -> GeCommand.ZBufPtr
                GeCommand.ZBufWidth.value -> GeCommand.ZBufWidth
                GeCommand.TexAddr0.value -> GeCommand.TexAddr0
                GeCommand.TexAddr1.value -> GeCommand.TexAddr1
                GeCommand.TexAddr2.value -> GeCommand.TexAddr2
                GeCommand.TexAddr3.value -> GeCommand.TexAddr3
                GeCommand.TexAddr4.value -> GeCommand.TexAddr4
                GeCommand.TexAddr5.value -> GeCommand.TexAddr5
                GeCommand.TexAddr6.value -> GeCommand.TexAddr6
                GeCommand.TexAddr7.value -> GeCommand.TexAddr7
                GeCommand.TexBufWidth0.value -> GeCommand.TexBufWidth0
                GeCommand.TexBufWidth1.value -> GeCommand.TexBufWidth1
                GeCommand.TexBufWidth2.value -> GeCommand.TexBufWidth2
                GeCommand.TexBufWidth3.value -> GeCommand.TexBufWidth3
                GeCommand.TexBufWidth4.value -> GeCommand.TexBufWidth4
                GeCommand.TexBufWidth5.value -> GeCommand.TexBufWidth5
                GeCommand.TexBufWidth6.value -> GeCommand.TexBufWidth6
                GeCommand.TexBufWidth7.value -> GeCommand.TexBufWidth7
                GeCommand.ClutAddr.value -> GeCommand.ClutAddr
                GeCommand.ClutAddrUpper.value -> GeCommand.ClutAddrUpper
                GeCommand.TransferSrc.value -> GeCommand.TransferSrc
                GeCommand.TransferSrcW.value -> GeCommand.TransferSrcW
                GeCommand.TransferDst.value -> GeCommand.TransferDst
                GeCommand.TransferDstW.value -> GeCommand.TransferDstW
                GeCommand.TexSize0.value -> GeCommand.TexSize0
                GeCommand.TexSize1.value -> GeCommand.TexSize1
                GeCommand.TexSize2.value -> GeCommand.TexSize2
                GeCommand.TexSize3.value -> GeCommand.TexSize3
                GeCommand.TexSize4.value -> GeCommand.TexSize4
                GeCommand.TexSize5.value -> GeCommand.TexSize5
                GeCommand.TexSize6.value -> GeCommand.TexSize6
                GeCommand.TexSize7.value -> GeCommand.TexSize7
                GeCommand.TexMapMode.value -> GeCommand.TexMapMode
                GeCommand.TexShadeLs.value -> GeCommand.TexShadeLs
                GeCommand.TexMode.value -> GeCommand.TexMode
                GeCommand.TexFormat.value -> GeCommand.TexFormat
                GeCommand.LoadClut.value -> GeCommand.LoadClut
                GeCommand.ClutFormat.value -> GeCommand.ClutFormat
                GeCommand.TexFilter.value -> GeCommand.TexFilter
                GeCommand.TexWrap.value -> GeCommand.TexWrap
                GeCommand.TexLevel.value -> GeCommand.TexLevel
                GeCommand.TexFunc.value -> GeCommand.TexFunc
                GeCommand.TexEnvColor.value -> GeCommand.TexEnvColor
                GeCommand.TexFlush.value -> GeCommand.TexFlush
                GeCommand.TexSync.value -> GeCommand.TexSync
                GeCommand.Fog1.value -> GeCommand.Fog1
                GeCommand.Fog2.value -> GeCommand.Fog2
                GeCommand.FogColor.value -> GeCommand.FogColor
                GeCommand.TexLodSlope.value -> GeCommand.TexLodSlope
                GeCommand.FramebufPixFormat.value -> GeCommand.FramebufPixFormat
                GeCommand.ClearMode.value -> GeCommand.ClearMode
                GeCommand.Scissor1.value -> GeCommand.Scissor1
                GeCommand.Scissor2.value -> GeCommand.Scissor2
                GeCommand.MinZ.value -> GeCommand.MinZ
                GeCommand.MaxZ.value -> GeCommand.MaxZ
                GeCommand.ColorTest.value -> GeCommand.ColorTest
                GeCommand.ColorRef.value -> GeCommand.ColorRef
                GeCommand.ColorTestmask.value -> GeCommand.ColorTestmask
                GeCommand.AlphaTest.value -> GeCommand.AlphaTest
                GeCommand.StencilTest.value -> GeCommand.StencilTest
                GeCommand.StencilOp.value -> GeCommand.StencilOp
                GeCommand.ZTest.value -> GeCommand.ZTest
                GeCommand.BlendMode.value -> GeCommand.BlendMode
                GeCommand.BlendFixedA.value -> GeCommand.BlendFixedA
                GeCommand.BlendFixedB.value -> GeCommand.BlendFixedB
                GeCommand.Dith0.value -> GeCommand.Dith0
                GeCommand.Dith1.value -> GeCommand.Dith1
                GeCommand.Dith2.value -> GeCommand.Dith2
                GeCommand.Dith3.value -> GeCommand.Dith3
                GeCommand.LogicOp.value -> GeCommand.LogicOp
                GeCommand.ZWriteDisable.value -> GeCommand.ZWriteDisable
                GeCommand.MaskRgb.value -> GeCommand.MaskRgb
                GeCommand.MaskAlpha.value -> GeCommand.MaskAlpha
                GeCommand.TransferStart.value -> GeCommand.TransferStart
                GeCommand.TransferSrcPos.value -> GeCommand.TransferSrcPos
                GeCommand.TransferDstPos.value -> GeCommand.TransferDstPos
                GeCommand.TransferSize.value -> GeCommand.TransferSize
                GeCommand.Vscx.value -> GeCommand.Vscx
                GeCommand.Vscy.value -> GeCommand.Vscy
                GeCommand.Vscz.value -> GeCommand.Vscz
                GeCommand.Vtcs.value -> GeCommand.Vtcs
                GeCommand.Vtct.value -> GeCommand.Vtct
                GeCommand.Vtcq.value -> GeCommand.Vtcq
                GeCommand.Vcv.value -> GeCommand.Vcv
                GeCommand.Vap.value -> GeCommand.Vap
                GeCommand.Vfc.value -> GeCommand.Vfc
                GeCommand.Vscv.value -> GeCommand.Vscv
                GeCommand.Unknown03.value -> GeCommand.Unknown03
                GeCommand.Unknown0D.value -> GeCommand.Unknown0D
                GeCommand.Unknown11.value -> GeCommand.Unknown11
                GeCommand.Unknown29.value -> GeCommand.Unknown29
                GeCommand.Unknown34.value -> GeCommand.Unknown34
                GeCommand.Unknown35.value -> GeCommand.Unknown35
                GeCommand.Unknown39.value -> GeCommand.Unknown39
                GeCommand.Unknown4E.value -> GeCommand.Unknown4E
                GeCommand.Unknown4F.value -> GeCommand.Unknown4F
                GeCommand.Unknown52.value -> GeCommand.Unknown52
                GeCommand.Unknown59.value -> GeCommand.Unknown59
                GeCommand.Unknown5A.value -> GeCommand.Unknown5A
                GeCommand.UnknownB6.value -> GeCommand.UnknownB6
                GeCommand.UnknownB7.value -> GeCommand.UnknownB7
                GeCommand.UnknownD1.value -> GeCommand.UnknownD1
                GeCommand.UnknownED.value -> GeCommand.UnknownED
                GeCommand.UnknownEF.value -> GeCommand.UnknownEF
                GeCommand.UnknownFA.value -> GeCommand.UnknownFA
                GeCommand.UnknownFB.value -> GeCommand.UnknownFB
                GeCommand.UnknownFC.value -> GeCommand.UnknownFC
                GeCommand.UnknownFD.value -> GeCommand.UnknownFD
                GeCommand.UnknownFE.value -> GeCommand.UnknownFE
                GeCommand.NopFF.value -> GeCommand.NopFF
                else -> throw IllegalArgumentException("Invalid GeCommand discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GeCommand> =
            TransparentTypeLayout<GeCommand, UByte>(PrimitiveLayouts.U8, ::fromValue, { it.value })
    }
}

public sealed class SceSysMemPartitionId(
    public val value: Int,
) {
    public data object SceKernelUnknownPartition : SceSysMemPartitionId(0)
    public data object SceKernelPrimaryKernelPartition : SceSysMemPartitionId(1)
    public data object SceKernelPrimaryUserPartition : SceSysMemPartitionId(2)
    public data object SceKernelOtherKernelPartition1 : SceSysMemPartitionId(3)
    public data object SceKernelOtherKernelPartition2 : SceSysMemPartitionId(4)
    public data object SceKernelVshellPARTITION : SceSysMemPartitionId(5)
    public data object SceKernelScUserPartition : SceSysMemPartitionId(6)
    public data object SceKernelMeUserPartition : SceSysMemPartitionId(7)
    public data object SceKernelExtendedScKernelPartition : SceSysMemPartitionId(8)
    public data object SceKernelExtendedSc2KernelPartition : SceSysMemPartitionId(9)
    public data object SceKernelExtendedMeKernelPartition : SceSysMemPartitionId(10)
    public data object SceKernelVshellKernelPartition : SceSysMemPartitionId(11)
    public data object SceKernelExtendedKernelPartition : SceSysMemPartitionId(12)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): SceSysMemPartitionId =
            when (value) {
                SceSysMemPartitionId.SceKernelUnknownPartition.value -> SceSysMemPartitionId.SceKernelUnknownPartition
                SceSysMemPartitionId.SceKernelPrimaryKernelPartition.value -> SceSysMemPartitionId.SceKernelPrimaryKernelPartition
                SceSysMemPartitionId.SceKernelPrimaryUserPartition.value -> SceSysMemPartitionId.SceKernelPrimaryUserPartition
                SceSysMemPartitionId.SceKernelOtherKernelPartition1.value -> SceSysMemPartitionId.SceKernelOtherKernelPartition1
                SceSysMemPartitionId.SceKernelOtherKernelPartition2.value -> SceSysMemPartitionId.SceKernelOtherKernelPartition2
                SceSysMemPartitionId.SceKernelVshellPARTITION.value -> SceSysMemPartitionId.SceKernelVshellPARTITION
                SceSysMemPartitionId.SceKernelScUserPartition.value -> SceSysMemPartitionId.SceKernelScUserPartition
                SceSysMemPartitionId.SceKernelMeUserPartition.value -> SceSysMemPartitionId.SceKernelMeUserPartition
                SceSysMemPartitionId.SceKernelExtendedScKernelPartition.value -> SceSysMemPartitionId.SceKernelExtendedScKernelPartition
                SceSysMemPartitionId.SceKernelExtendedSc2KernelPartition.value -> SceSysMemPartitionId.SceKernelExtendedSc2KernelPartition
                SceSysMemPartitionId.SceKernelExtendedMeKernelPartition.value -> SceSysMemPartitionId.SceKernelExtendedMeKernelPartition
                SceSysMemPartitionId.SceKernelVshellKernelPartition.value -> SceSysMemPartitionId.SceKernelVshellKernelPartition
                SceSysMemPartitionId.SceKernelExtendedKernelPartition.value -> SceSysMemPartitionId.SceKernelExtendedKernelPartition
                else -> throw IllegalArgumentException("Invalid SceSysMemPartitionId discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceSysMemPartitionId> =
            TransparentTypeLayout<SceSysMemPartitionId, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class SceSysMemBlockTypes(
    public val value: Int,
) {
    public data object Low : SceSysMemBlockTypes(0)
    public data object High : SceSysMemBlockTypes(Low.value + 1)
    public data object Addr : SceSysMemBlockTypes(High.value + 1)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): SceSysMemBlockTypes =
            when (value) {
                SceSysMemBlockTypes.Low.value -> SceSysMemBlockTypes.Low
                SceSysMemBlockTypes.High.value -> SceSysMemBlockTypes.High
                SceSysMemBlockTypes.Addr.value -> SceSysMemBlockTypes.Addr
                else -> throw IllegalArgumentException("Invalid SceSysMemBlockTypes discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceSysMemBlockTypes> =
            TransparentTypeLayout<SceSysMemBlockTypes, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public enum class Interrupt(
    public val value: UInt,
) {
    Gpio(4u),
    Ata(5u),
    Umd(6u),
    Mscm0(7u),
    Wlan(8u),
    Audio(10u),
    I2c(12u),
    Sircs(14u),
    Systimer0(15u),
    Systimer1(16u),
    Systimer2(17u),
    Systimer3(18u),
    Thread0(19u),
    Nand(20u),
    Dmacplus(21u),
    Dma0(22u),
    Dma1(23u),
    Memlmd(24u),
    Ge(25u),
    Vblank(30u),
    Mecodec(31u),
    Hpremote(36u),
    Mscm1(60u),
    Mscm2(61u),
    Thread1(65u),
    InterruptVariant(66u),
    ;

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): Interrupt =
            when (value) {
                Interrupt.Gpio.value -> Interrupt.Gpio
                Interrupt.Ata.value -> Interrupt.Ata
                Interrupt.Umd.value -> Interrupt.Umd
                Interrupt.Mscm0.value -> Interrupt.Mscm0
                Interrupt.Wlan.value -> Interrupt.Wlan
                Interrupt.Audio.value -> Interrupt.Audio
                Interrupt.I2c.value -> Interrupt.I2c
                Interrupt.Sircs.value -> Interrupt.Sircs
                Interrupt.Systimer0.value -> Interrupt.Systimer0
                Interrupt.Systimer1.value -> Interrupt.Systimer1
                Interrupt.Systimer2.value -> Interrupt.Systimer2
                Interrupt.Systimer3.value -> Interrupt.Systimer3
                Interrupt.Thread0.value -> Interrupt.Thread0
                Interrupt.Nand.value -> Interrupt.Nand
                Interrupt.Dmacplus.value -> Interrupt.Dmacplus
                Interrupt.Dma0.value -> Interrupt.Dma0
                Interrupt.Dma1.value -> Interrupt.Dma1
                Interrupt.Memlmd.value -> Interrupt.Memlmd
                Interrupt.Ge.value -> Interrupt.Ge
                Interrupt.Vblank.value -> Interrupt.Vblank
                Interrupt.Mecodec.value -> Interrupt.Mecodec
                Interrupt.Hpremote.value -> Interrupt.Hpremote
                Interrupt.Mscm1.value -> Interrupt.Mscm1
                Interrupt.Mscm2.value -> Interrupt.Mscm2
                Interrupt.Thread1.value -> Interrupt.Thread1
                Interrupt.InterruptVariant.value -> Interrupt.InterruptVariant
                else -> throw IllegalArgumentException("Invalid Interrupt discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<Interrupt> =
            TransparentTypeLayout<Interrupt, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SubInterrupt(
    public val value: UInt,
) {
    public data object Gpio : SubInterrupt(Interrupt.Gpio.value)
    public data object Ata : SubInterrupt(Interrupt.Ata.value)
    public data object Umd : SubInterrupt(Interrupt.Umd.value)
    public data object Dmacplus : SubInterrupt(Interrupt.Dmacplus.value)
    public data object Ge : SubInterrupt(Interrupt.Ge.value)
    public data object Display : SubInterrupt(Interrupt.Vblank.value)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SubInterrupt =
            when (value) {
                SubInterrupt.Gpio.value -> SubInterrupt.Gpio
                SubInterrupt.Ata.value -> SubInterrupt.Ata
                SubInterrupt.Umd.value -> SubInterrupt.Umd
                SubInterrupt.Dmacplus.value -> SubInterrupt.Dmacplus
                SubInterrupt.Ge.value -> SubInterrupt.Ge
                SubInterrupt.Display.value -> SubInterrupt.Display
                else -> throw IllegalArgumentException("Invalid SubInterrupt discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SubInterrupt> =
            TransparentTypeLayout<SubInterrupt, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SceKernelIdListType(
    public val value: UInt,
) {
    public data object Thread : SceKernelIdListType(1u)
    public data object Semaphore : SceKernelIdListType(2u)
    public data object EventFlag : SceKernelIdListType(3u)
    public data object Mbox : SceKernelIdListType(4u)
    public data object Vpl : SceKernelIdListType(5u)
    public data object Fpl : SceKernelIdListType(6u)
    public data object Mpipe : SceKernelIdListType(7u)
    public data object Callback : SceKernelIdListType(8u)
    public data object ThreadEventHandler : SceKernelIdListType(9u)
    public data object Alarm : SceKernelIdListType(10u)
    public data object VTimer : SceKernelIdListType(11u)
    public data object SleepThread : SceKernelIdListType(64u)
    public data object DelayThread : SceKernelIdListType(65u)
    public data object SuspendThread : SceKernelIdListType(66u)
    public data object DormantThread : SceKernelIdListType(67u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SceKernelIdListType =
            when (value) {
                SceKernelIdListType.Thread.value -> SceKernelIdListType.Thread
                SceKernelIdListType.Semaphore.value -> SceKernelIdListType.Semaphore
                SceKernelIdListType.EventFlag.value -> SceKernelIdListType.EventFlag
                SceKernelIdListType.Mbox.value -> SceKernelIdListType.Mbox
                SceKernelIdListType.Vpl.value -> SceKernelIdListType.Vpl
                SceKernelIdListType.Fpl.value -> SceKernelIdListType.Fpl
                SceKernelIdListType.Mpipe.value -> SceKernelIdListType.Mpipe
                SceKernelIdListType.Callback.value -> SceKernelIdListType.Callback
                SceKernelIdListType.ThreadEventHandler.value -> SceKernelIdListType.ThreadEventHandler
                SceKernelIdListType.Alarm.value -> SceKernelIdListType.Alarm
                SceKernelIdListType.VTimer.value -> SceKernelIdListType.VTimer
                SceKernelIdListType.SleepThread.value -> SceKernelIdListType.SleepThread
                SceKernelIdListType.DelayThread.value -> SceKernelIdListType.DelayThread
                SceKernelIdListType.SuspendThread.value -> SceKernelIdListType.SuspendThread
                SceKernelIdListType.DormantThread.value -> SceKernelIdListType.DormantThread
                else -> throw IllegalArgumentException("Invalid SceKernelIdListType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceKernelIdListType> =
            TransparentTypeLayout<SceKernelIdListType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamResolution(
    public val value: Int,
) {
    public data object Px160120 : UsbCamResolution(0)
    public data object Px176144 : UsbCamResolution(1)
    public data object Px320240 : UsbCamResolution(2)
    public data object Px352288 : UsbCamResolution(3)
    public data object Px640480 : UsbCamResolution(4)
    public data object Px1024768 : UsbCamResolution(5)
    public data object Px1280960 : UsbCamResolution(6)
    public data object Px480272 : UsbCamResolution(7)
    public data object Px360272 : UsbCamResolution(8)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Px160120 -> "Px160_120"
            Px176144 -> "Px176_144"
            Px320240 -> "Px320_240"
            Px352288 -> "Px352_288"
            Px640480 -> "Px640_480"
            Px1024768 -> "Px1024_768"
            Px1280960 -> "Px1280_960"
            Px480272 -> "Px480_272"
            Px360272 -> "Px360_272"
        }

    public companion object {
        public fun fromValue(value: Int): UsbCamResolution =
            when (value) {
                UsbCamResolution.Px160120.value -> UsbCamResolution.Px160120
                UsbCamResolution.Px176144.value -> UsbCamResolution.Px176144
                UsbCamResolution.Px320240.value -> UsbCamResolution.Px320240
                UsbCamResolution.Px352288.value -> UsbCamResolution.Px352288
                UsbCamResolution.Px640480.value -> UsbCamResolution.Px640480
                UsbCamResolution.Px1024768.value -> UsbCamResolution.Px1024768
                UsbCamResolution.Px1280960.value -> UsbCamResolution.Px1280960
                UsbCamResolution.Px480272.value -> UsbCamResolution.Px480272
                UsbCamResolution.Px360272.value -> UsbCamResolution.Px360272
                else -> throw IllegalArgumentException("Invalid UsbCamResolution discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamResolution> =
            TransparentTypeLayout<UsbCamResolution, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamResolutionEx(
    public val value: Int,
) {
    public data object Px160120 : UsbCamResolutionEx(0)
    public data object Px176144 : UsbCamResolutionEx(1)
    public data object Px320240 : UsbCamResolutionEx(2)
    public data object Px352288 : UsbCamResolutionEx(3)
    public data object Px360272 : UsbCamResolutionEx(4)
    public data object Px480272 : UsbCamResolutionEx(5)
    public data object Px640480 : UsbCamResolutionEx(6)
    public data object Px1024768 : UsbCamResolutionEx(7)
    public data object Px1280960 : UsbCamResolutionEx(8)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Px160120 -> "Px160_120"
            Px176144 -> "Px176_144"
            Px320240 -> "Px320_240"
            Px352288 -> "Px352_288"
            Px360272 -> "Px360_272"
            Px480272 -> "Px480_272"
            Px640480 -> "Px640_480"
            Px1024768 -> "Px1024_768"
            Px1280960 -> "Px1280_960"
        }

    public companion object {
        public fun fromValue(value: Int): UsbCamResolutionEx =
            when (value) {
                UsbCamResolutionEx.Px160120.value -> UsbCamResolutionEx.Px160120
                UsbCamResolutionEx.Px176144.value -> UsbCamResolutionEx.Px176144
                UsbCamResolutionEx.Px320240.value -> UsbCamResolutionEx.Px320240
                UsbCamResolutionEx.Px352288.value -> UsbCamResolutionEx.Px352288
                UsbCamResolutionEx.Px360272.value -> UsbCamResolutionEx.Px360272
                UsbCamResolutionEx.Px480272.value -> UsbCamResolutionEx.Px480272
                UsbCamResolutionEx.Px640480.value -> UsbCamResolutionEx.Px640480
                UsbCamResolutionEx.Px1024768.value -> UsbCamResolutionEx.Px1024768
                UsbCamResolutionEx.Px1280960.value -> UsbCamResolutionEx.Px1280960
                else -> throw IllegalArgumentException("Invalid UsbCamResolutionEx discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamResolutionEx> =
            TransparentTypeLayout<UsbCamResolutionEx, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamDelay(
    public val value: Int,
) {
    public data object NoDelay : UsbCamDelay(0)
    public data object Delay10Sec : UsbCamDelay(1)
    public data object Delay20Sec : UsbCamDelay(2)
    public data object Delay30Sec : UsbCamDelay(3)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): UsbCamDelay =
            when (value) {
                UsbCamDelay.NoDelay.value -> UsbCamDelay.NoDelay
                UsbCamDelay.Delay10Sec.value -> UsbCamDelay.Delay10Sec
                UsbCamDelay.Delay20Sec.value -> UsbCamDelay.Delay20Sec
                UsbCamDelay.Delay30Sec.value -> UsbCamDelay.Delay30Sec
                else -> throw IllegalArgumentException("Invalid UsbCamDelay discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamDelay> =
            TransparentTypeLayout<UsbCamDelay, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamFrameRate(
    public val value: Int,
) {
    public data object Fps375 : UsbCamFrameRate(0)
    public data object Fps5 : UsbCamFrameRate(1)
    public data object Fps75 : UsbCamFrameRate(2)
    public data object Fps10 : UsbCamFrameRate(3)
    public data object Fps15 : UsbCamFrameRate(4)
    public data object Fps20 : UsbCamFrameRate(5)
    public data object Fps30 : UsbCamFrameRate(6)
    public data object Fps60 : UsbCamFrameRate(7)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Fps375 -> "Fps3_75"
            Fps5 -> "Fps5"
            Fps75 -> "Fps7_5"
            Fps10 -> "Fps10"
            Fps15 -> "Fps15"
            Fps20 -> "Fps20"
            Fps30 -> "Fps30"
            Fps60 -> "Fps60"
        }

    public companion object {
        public fun fromValue(value: Int): UsbCamFrameRate =
            when (value) {
                UsbCamFrameRate.Fps375.value -> UsbCamFrameRate.Fps375
                UsbCamFrameRate.Fps5.value -> UsbCamFrameRate.Fps5
                UsbCamFrameRate.Fps75.value -> UsbCamFrameRate.Fps75
                UsbCamFrameRate.Fps10.value -> UsbCamFrameRate.Fps10
                UsbCamFrameRate.Fps15.value -> UsbCamFrameRate.Fps15
                UsbCamFrameRate.Fps20.value -> UsbCamFrameRate.Fps20
                UsbCamFrameRate.Fps30.value -> UsbCamFrameRate.Fps30
                UsbCamFrameRate.Fps60.value -> UsbCamFrameRate.Fps60
                else -> throw IllegalArgumentException("Invalid UsbCamFrameRate discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamFrameRate> =
            TransparentTypeLayout<UsbCamFrameRate, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamWb(
    public val value: Int,
) {
    public data object Auto : UsbCamWb(0)
    public data object Daylight : UsbCamWb(1)
    public data object Fluorescent : UsbCamWb(2)
    public data object Incadescent : UsbCamWb(3)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): UsbCamWb =
            when (value) {
                UsbCamWb.Auto.value -> UsbCamWb.Auto
                UsbCamWb.Daylight.value -> UsbCamWb.Daylight
                UsbCamWb.Fluorescent.value -> UsbCamWb.Fluorescent
                UsbCamWb.Incadescent.value -> UsbCamWb.Incadescent
                else -> throw IllegalArgumentException("Invalid UsbCamWb discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamWb> =
            TransparentTypeLayout<UsbCamWb, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamEffectMode(
    public val value: Int,
) {
    public data object Normal : UsbCamEffectMode(0)
    public data object Negative : UsbCamEffectMode(1)
    public data object Blackwhite : UsbCamEffectMode(2)
    public data object Sepia : UsbCamEffectMode(3)
    public data object Blue : UsbCamEffectMode(4)
    public data object Red : UsbCamEffectMode(5)
    public data object Green : UsbCamEffectMode(6)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): UsbCamEffectMode =
            when (value) {
                UsbCamEffectMode.Normal.value -> UsbCamEffectMode.Normal
                UsbCamEffectMode.Negative.value -> UsbCamEffectMode.Negative
                UsbCamEffectMode.Blackwhite.value -> UsbCamEffectMode.Blackwhite
                UsbCamEffectMode.Sepia.value -> UsbCamEffectMode.Sepia
                UsbCamEffectMode.Blue.value -> UsbCamEffectMode.Blue
                UsbCamEffectMode.Red.value -> UsbCamEffectMode.Red
                UsbCamEffectMode.Green.value -> UsbCamEffectMode.Green
                else -> throw IllegalArgumentException("Invalid UsbCamEffectMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamEffectMode> =
            TransparentTypeLayout<UsbCamEffectMode, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class UsbCamEvLevel(
    public val value: Int,
) {
    public data object Pos20 : UsbCamEvLevel(0)
    public data object Pos17 : UsbCamEvLevel(1)
    public data object Pos15 : UsbCamEvLevel(2)
    public data object Pos13 : UsbCamEvLevel(3)
    public data object Pos10 : UsbCamEvLevel(4)
    public data object Pos07 : UsbCamEvLevel(5)
    public data object Pos05 : UsbCamEvLevel(6)
    public data object Pos03 : UsbCamEvLevel(7)
    public data object Zero : UsbCamEvLevel(8)
    public data object Neg03 : UsbCamEvLevel(Zero.value + 1)
    public data object Neg05 : UsbCamEvLevel(Neg03.value + 1)
    public data object Neg07 : UsbCamEvLevel(Neg05.value + 1)
    public data object Neg10 : UsbCamEvLevel(Neg07.value + 1)
    public data object Neg13 : UsbCamEvLevel(Neg10.value + 1)
    public data object Neg15 : UsbCamEvLevel(Neg13.value + 1)
    public data object Neg17 : UsbCamEvLevel(Neg15.value + 1)
    public data object Neg20 : UsbCamEvLevel(Neg17.value + 1)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Pos20 -> "Pos2_0"
            Pos17 -> "Pos1_7"
            Pos15 -> "Pos1_5"
            Pos13 -> "Pos1_3"
            Pos10 -> "Pos1_0"
            Pos07 -> "Pos0_7"
            Pos05 -> "Pos0_5"
            Pos03 -> "Pos0_3"
            Zero -> "Zero"
            Neg03 -> "Neg0_3"
            Neg05 -> "Neg0_5"
            Neg07 -> "Neg0_7"
            Neg10 -> "Neg1_0"
            Neg13 -> "Neg1_3"
            Neg15 -> "Neg1_5"
            Neg17 -> "Neg1_7"
            Neg20 -> "Neg2_0"
        }

    public companion object {
        public fun fromValue(value: Int): UsbCamEvLevel =
            when (value) {
                UsbCamEvLevel.Pos20.value -> UsbCamEvLevel.Pos20
                UsbCamEvLevel.Pos17.value -> UsbCamEvLevel.Pos17
                UsbCamEvLevel.Pos15.value -> UsbCamEvLevel.Pos15
                UsbCamEvLevel.Pos13.value -> UsbCamEvLevel.Pos13
                UsbCamEvLevel.Pos10.value -> UsbCamEvLevel.Pos10
                UsbCamEvLevel.Pos07.value -> UsbCamEvLevel.Pos07
                UsbCamEvLevel.Pos05.value -> UsbCamEvLevel.Pos05
                UsbCamEvLevel.Pos03.value -> UsbCamEvLevel.Pos03
                UsbCamEvLevel.Zero.value -> UsbCamEvLevel.Zero
                UsbCamEvLevel.Neg03.value -> UsbCamEvLevel.Neg03
                UsbCamEvLevel.Neg05.value -> UsbCamEvLevel.Neg05
                UsbCamEvLevel.Neg07.value -> UsbCamEvLevel.Neg07
                UsbCamEvLevel.Neg10.value -> UsbCamEvLevel.Neg10
                UsbCamEvLevel.Neg13.value -> UsbCamEvLevel.Neg13
                UsbCamEvLevel.Neg15.value -> UsbCamEvLevel.Neg15
                UsbCamEvLevel.Neg17.value -> UsbCamEvLevel.Neg17
                UsbCamEvLevel.Neg20.value -> UsbCamEvLevel.Neg20
                else -> throw IllegalArgumentException("Invalid UsbCamEvLevel discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbCamEvLevel> =
            TransparentTypeLayout<UsbCamEvLevel, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class RtcCheckValidError(
    public val value: Int,
) {
    public data object InvalidYear : RtcCheckValidError(-1)
    public data object InvalidMonth : RtcCheckValidError(-2)
    public data object InvalidDay : RtcCheckValidError(-3)
    public data object InvalidHour : RtcCheckValidError(-4)
    public data object InvalidMinutes : RtcCheckValidError(-5)
    public data object InvalidSeconds : RtcCheckValidError(-6)
    public data object InvalidMicroseconds : RtcCheckValidError(-7)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: Int): RtcCheckValidError =
            when (value) {
                RtcCheckValidError.InvalidYear.value -> RtcCheckValidError.InvalidYear
                RtcCheckValidError.InvalidMonth.value -> RtcCheckValidError.InvalidMonth
                RtcCheckValidError.InvalidDay.value -> RtcCheckValidError.InvalidDay
                RtcCheckValidError.InvalidHour.value -> RtcCheckValidError.InvalidHour
                RtcCheckValidError.InvalidMinutes.value -> RtcCheckValidError.InvalidMinutes
                RtcCheckValidError.InvalidSeconds.value -> RtcCheckValidError.InvalidSeconds
                RtcCheckValidError.InvalidMicroseconds.value -> RtcCheckValidError.InvalidMicroseconds
                else -> throw IllegalArgumentException("Invalid RtcCheckValidError discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<RtcCheckValidError> =
            TransparentTypeLayout<RtcCheckValidError, Int>(PrimitiveLayouts.I32, ::fromValue, { it.value })
    }
}

public sealed class PowerTick(
    public val value: UInt,
) {
    public data object All : PowerTick(0u)
    public data object Suspend : PowerTick(1u)
    public data object Display : PowerTick(6u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): PowerTick =
            when (value) {
                PowerTick.All.value -> PowerTick.All
                PowerTick.Suspend.value -> PowerTick.Suspend
                PowerTick.Display.value -> PowerTick.Display
                else -> throw IllegalArgumentException("Invalid PowerTick discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<PowerTick> =
            TransparentTypeLayout<PowerTick, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class IoAssignPerms(
    public val value: UInt,
) {
    public data object RdWr : IoAssignPerms(0u)
    public data object RdOnly : IoAssignPerms(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): IoAssignPerms =
            when (value) {
                IoAssignPerms.RdWr.value -> IoAssignPerms.RdWr
                IoAssignPerms.RdOnly.value -> IoAssignPerms.RdOnly
                else -> throw IllegalArgumentException("Invalid IoAssignPerms discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<IoAssignPerms> =
            TransparentTypeLayout<IoAssignPerms, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class IoWhence(
    public val value: UInt,
) {
    public data object Set : IoWhence(0u)
    public data object Cur : IoWhence(1u)
    public data object End : IoWhence(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): IoWhence =
            when (value) {
                IoWhence.Set.value -> IoWhence.Set
                IoWhence.Cur.value -> IoWhence.Cur
                IoWhence.End.value -> IoWhence.End
                else -> throw IllegalArgumentException("Invalid IoWhence discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<IoWhence> =
            TransparentTypeLayout<IoWhence, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UmdType(
    public val value: UInt,
) {
    public data object Game : UmdType(0x10u)
    public data object Video : UmdType(0x20u)
    public data object Audio : UmdType(0x40u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UmdType =
            when (value) {
                UmdType.Game.value -> UmdType.Game
                UmdType.Video.value -> UmdType.Video
                UmdType.Audio.value -> UmdType.Audio
                else -> throw IllegalArgumentException("Invalid UmdType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UmdType> =
            TransparentTypeLayout<UmdType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuPrimitive(
    public val value: UInt,
) {
    public data object Points : GuPrimitive(0u)
    public data object Lines : GuPrimitive(1u)
    public data object LineStrip : GuPrimitive(2u)
    public data object Triangles : GuPrimitive(3u)
    public data object TriangleStrip : GuPrimitive(4u)
    public data object TriangleFan : GuPrimitive(5u)
    public data object Sprites : GuPrimitive(6u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuPrimitive =
            when (value) {
                GuPrimitive.Points.value -> GuPrimitive.Points
                GuPrimitive.Lines.value -> GuPrimitive.Lines
                GuPrimitive.LineStrip.value -> GuPrimitive.LineStrip
                GuPrimitive.Triangles.value -> GuPrimitive.Triangles
                GuPrimitive.TriangleStrip.value -> GuPrimitive.TriangleStrip
                GuPrimitive.TriangleFan.value -> GuPrimitive.TriangleFan
                GuPrimitive.Sprites.value -> GuPrimitive.Sprites
                else -> throw IllegalArgumentException("Invalid GuPrimitive discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuPrimitive> =
            TransparentTypeLayout<GuPrimitive, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class PatchPrimitive(
    public val value: UInt,
) {
    public data object Points : PatchPrimitive(0u)
    public data object LineStrip : PatchPrimitive(2u)
    public data object TriangleStrip : PatchPrimitive(4u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): PatchPrimitive =
            when (value) {
                PatchPrimitive.Points.value -> PatchPrimitive.Points
                PatchPrimitive.LineStrip.value -> PatchPrimitive.LineStrip
                PatchPrimitive.TriangleStrip.value -> PatchPrimitive.TriangleStrip
                else -> throw IllegalArgumentException("Invalid PatchPrimitive discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<PatchPrimitive> =
            TransparentTypeLayout<PatchPrimitive, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuState(
    public val value: UInt,
) {
    public data object AlphaTest : GuState(0u)
    public data object DepthTest : GuState(1u)
    public data object ScissorTest : GuState(2u)
    public data object StencilTest : GuState(3u)
    public data object Blend : GuState(4u)
    public data object CullFace : GuState(5u)
    public data object Dither : GuState(6u)
    public data object Fog : GuState(7u)
    public data object ClipPlanes : GuState(8u)
    public data object Texture2D : GuState(9u)
    public data object Lighting : GuState(10u)
    public data object Light0 : GuState(11u)
    public data object Light1 : GuState(12u)
    public data object Light2 : GuState(13u)
    public data object Light3 : GuState(14u)
    public data object LineSmooth : GuState(15u)
    public data object PatchCullFace : GuState(16u)
    public data object ColorTest : GuState(17u)
    public data object ColorLogicOp : GuState(18u)
    public data object FaceNormalReverse : GuState(19u)
    public data object PatchFace : GuState(20u)
    public data object Fragment2X : GuState(21u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuState =
            when (value) {
                GuState.AlphaTest.value -> GuState.AlphaTest
                GuState.DepthTest.value -> GuState.DepthTest
                GuState.ScissorTest.value -> GuState.ScissorTest
                GuState.StencilTest.value -> GuState.StencilTest
                GuState.Blend.value -> GuState.Blend
                GuState.CullFace.value -> GuState.CullFace
                GuState.Dither.value -> GuState.Dither
                GuState.Fog.value -> GuState.Fog
                GuState.ClipPlanes.value -> GuState.ClipPlanes
                GuState.Texture2D.value -> GuState.Texture2D
                GuState.Lighting.value -> GuState.Lighting
                GuState.Light0.value -> GuState.Light0
                GuState.Light1.value -> GuState.Light1
                GuState.Light2.value -> GuState.Light2
                GuState.Light3.value -> GuState.Light3
                GuState.LineSmooth.value -> GuState.LineSmooth
                GuState.PatchCullFace.value -> GuState.PatchCullFace
                GuState.ColorTest.value -> GuState.ColorTest
                GuState.ColorLogicOp.value -> GuState.ColorLogicOp
                GuState.FaceNormalReverse.value -> GuState.FaceNormalReverse
                GuState.PatchFace.value -> GuState.PatchFace
                GuState.Fragment2X.value -> GuState.Fragment2X
                else -> throw IllegalArgumentException("Invalid GuState discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuState> =
            TransparentTypeLayout<GuState, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class MatrixMode(
    public val value: UInt,
) {
    public data object Projection : MatrixMode(0u)
    public data object View : MatrixMode(1u)
    public data object Model : MatrixMode(2u)
    public data object Texture : MatrixMode(3u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): MatrixMode =
            when (value) {
                MatrixMode.Projection.value -> MatrixMode.Projection
                MatrixMode.View.value -> MatrixMode.View
                MatrixMode.Model.value -> MatrixMode.Model
                MatrixMode.Texture.value -> MatrixMode.Texture
                else -> throw IllegalArgumentException("Invalid MatrixMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<MatrixMode> =
            TransparentTypeLayout<MatrixMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TexturePixelFormat(
    public val value: UInt,
) {
    public data object Psm5650 : TexturePixelFormat(0u)
    public data object Psm5551 : TexturePixelFormat(1u)
    public data object Psm4444 : TexturePixelFormat(2u)
    public data object Psm8888 : TexturePixelFormat(3u)
    public data object PsmT4 : TexturePixelFormat(4u)
    public data object PsmT8 : TexturePixelFormat(5u)
    public data object PsmT16 : TexturePixelFormat(6u)
    public data object PsmT32 : TexturePixelFormat(7u)
    public data object PsmDxt1 : TexturePixelFormat(8u)
    public data object PsmDxt3 : TexturePixelFormat(9u)
    public data object PsmDxt5 : TexturePixelFormat(10u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TexturePixelFormat =
            when (value) {
                TexturePixelFormat.Psm5650.value -> TexturePixelFormat.Psm5650
                TexturePixelFormat.Psm5551.value -> TexturePixelFormat.Psm5551
                TexturePixelFormat.Psm4444.value -> TexturePixelFormat.Psm4444
                TexturePixelFormat.Psm8888.value -> TexturePixelFormat.Psm8888
                TexturePixelFormat.PsmT4.value -> TexturePixelFormat.PsmT4
                TexturePixelFormat.PsmT8.value -> TexturePixelFormat.PsmT8
                TexturePixelFormat.PsmT16.value -> TexturePixelFormat.PsmT16
                TexturePixelFormat.PsmT32.value -> TexturePixelFormat.PsmT32
                TexturePixelFormat.PsmDxt1.value -> TexturePixelFormat.PsmDxt1
                TexturePixelFormat.PsmDxt3.value -> TexturePixelFormat.PsmDxt3
                TexturePixelFormat.PsmDxt5.value -> TexturePixelFormat.PsmDxt5
                else -> throw IllegalArgumentException("Invalid TexturePixelFormat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TexturePixelFormat> =
            TransparentTypeLayout<TexturePixelFormat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SplineMode(
    public val value: UInt,
) {
    public data object FillFill : SplineMode(0u)
    public data object OpenFill : SplineMode(1u)
    public data object FillOpen : SplineMode(2u)
    public data object OpenOpen : SplineMode(3u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SplineMode =
            when (value) {
                SplineMode.FillFill.value -> SplineMode.FillFill
                SplineMode.OpenFill.value -> SplineMode.OpenFill
                SplineMode.FillOpen.value -> SplineMode.FillOpen
                SplineMode.OpenOpen.value -> SplineMode.OpenOpen
                else -> throw IllegalArgumentException("Invalid SplineMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SplineMode> =
            TransparentTypeLayout<SplineMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ShadingModel(
    public val value: UInt,
) {
    public data object Flat : ShadingModel(0u)
    public data object Smooth : ShadingModel(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ShadingModel =
            when (value) {
                ShadingModel.Flat.value -> ShadingModel.Flat
                ShadingModel.Smooth.value -> ShadingModel.Smooth
                else -> throw IllegalArgumentException("Invalid ShadingModel discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ShadingModel> =
            TransparentTypeLayout<ShadingModel, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class LogicalOperation(
    public val value: UInt,
) {
    public data object Clear : LogicalOperation(0u)
    public data object And : LogicalOperation(1u)
    public data object AndReverse : LogicalOperation(2u)
    public data object Copy : LogicalOperation(3u)
    public data object AndInverted : LogicalOperation(4u)
    public data object Noop : LogicalOperation(5u)
    public data object Xor : LogicalOperation(6u)
    public data object Or : LogicalOperation(7u)
    public data object Nor : LogicalOperation(8u)
    public data object Equiv : LogicalOperation(9u)
    public data object Inverted : LogicalOperation(10u)
    public data object OrReverse : LogicalOperation(11u)
    public data object CopyInverted : LogicalOperation(12u)
    public data object OrInverted : LogicalOperation(13u)
    public data object Nand : LogicalOperation(14u)
    public data object Set : LogicalOperation(15u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): LogicalOperation =
            when (value) {
                LogicalOperation.Clear.value -> LogicalOperation.Clear
                LogicalOperation.And.value -> LogicalOperation.And
                LogicalOperation.AndReverse.value -> LogicalOperation.AndReverse
                LogicalOperation.Copy.value -> LogicalOperation.Copy
                LogicalOperation.AndInverted.value -> LogicalOperation.AndInverted
                LogicalOperation.Noop.value -> LogicalOperation.Noop
                LogicalOperation.Xor.value -> LogicalOperation.Xor
                LogicalOperation.Or.value -> LogicalOperation.Or
                LogicalOperation.Nor.value -> LogicalOperation.Nor
                LogicalOperation.Equiv.value -> LogicalOperation.Equiv
                LogicalOperation.Inverted.value -> LogicalOperation.Inverted
                LogicalOperation.OrReverse.value -> LogicalOperation.OrReverse
                LogicalOperation.CopyInverted.value -> LogicalOperation.CopyInverted
                LogicalOperation.OrInverted.value -> LogicalOperation.OrInverted
                LogicalOperation.Nand.value -> LogicalOperation.Nand
                LogicalOperation.Set.value -> LogicalOperation.Set
                else -> throw IllegalArgumentException("Invalid LogicalOperation discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<LogicalOperation> =
            TransparentTypeLayout<LogicalOperation, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TextureFilter(
    public val value: UInt,
) {
    public data object Nearest : TextureFilter(0u)
    public data object Linear : TextureFilter(1u)
    public data object NearestMipmapNearest : TextureFilter(4u)
    public data object LinearMipmapNearest : TextureFilter(5u)
    public data object NearestMipmapLinear : TextureFilter(6u)
    public data object LinearMipmapLinear : TextureFilter(7u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TextureFilter =
            when (value) {
                TextureFilter.Nearest.value -> TextureFilter.Nearest
                TextureFilter.Linear.value -> TextureFilter.Linear
                TextureFilter.NearestMipmapNearest.value -> TextureFilter.NearestMipmapNearest
                TextureFilter.LinearMipmapNearest.value -> TextureFilter.LinearMipmapNearest
                TextureFilter.NearestMipmapLinear.value -> TextureFilter.NearestMipmapLinear
                TextureFilter.LinearMipmapLinear.value -> TextureFilter.LinearMipmapLinear
                else -> throw IllegalArgumentException("Invalid TextureFilter discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TextureFilter> =
            TransparentTypeLayout<TextureFilter, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TextureMapMode(
    public val value: UInt,
) {
    public data object TextureCoords : TextureMapMode(0u)
    public data object TextureMatrix : TextureMapMode(1u)
    public data object EnvironmentMap : TextureMapMode(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TextureMapMode =
            when (value) {
                TextureMapMode.TextureCoords.value -> TextureMapMode.TextureCoords
                TextureMapMode.TextureMatrix.value -> TextureMapMode.TextureMatrix
                TextureMapMode.EnvironmentMap.value -> TextureMapMode.EnvironmentMap
                else -> throw IllegalArgumentException("Invalid TextureMapMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TextureMapMode> =
            TransparentTypeLayout<TextureMapMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TextureLevelMode(
    public val value: UInt,
) {
    public data object Auto : TextureLevelMode(0u)
    public data object Const : TextureLevelMode(1u)
    public data object Slope : TextureLevelMode(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TextureLevelMode =
            when (value) {
                TextureLevelMode.Auto.value -> TextureLevelMode.Auto
                TextureLevelMode.Const.value -> TextureLevelMode.Const
                TextureLevelMode.Slope.value -> TextureLevelMode.Slope
                else -> throw IllegalArgumentException("Invalid TextureLevelMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TextureLevelMode> =
            TransparentTypeLayout<TextureLevelMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TextureProjectionMapMode(
    public val value: UInt,
) {
    public data object Position : TextureProjectionMapMode(0u)
    public data object Uv : TextureProjectionMapMode(1u)
    public data object NormalizedNormal : TextureProjectionMapMode(2u)
    public data object Normal : TextureProjectionMapMode(3u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TextureProjectionMapMode =
            when (value) {
                TextureProjectionMapMode.Position.value -> TextureProjectionMapMode.Position
                TextureProjectionMapMode.Uv.value -> TextureProjectionMapMode.Uv
                TextureProjectionMapMode.NormalizedNormal.value -> TextureProjectionMapMode.NormalizedNormal
                TextureProjectionMapMode.Normal.value -> TextureProjectionMapMode.Normal
                else -> throw IllegalArgumentException("Invalid TextureProjectionMapMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TextureProjectionMapMode> =
            TransparentTypeLayout<TextureProjectionMapMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuTexWrapMode(
    public val value: UInt,
) {
    public data object Repeat : GuTexWrapMode(0u)
    public data object Clamp : GuTexWrapMode(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuTexWrapMode =
            when (value) {
                GuTexWrapMode.Repeat.value -> GuTexWrapMode.Repeat
                GuTexWrapMode.Clamp.value -> GuTexWrapMode.Clamp
                else -> throw IllegalArgumentException("Invalid GuTexWrapMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuTexWrapMode> =
            TransparentTypeLayout<GuTexWrapMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class FrontFaceDirection(
    public val value: UInt,
) {
    public data object Clockwise : FrontFaceDirection(0u)
    public data object CounterClockwise : FrontFaceDirection(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): FrontFaceDirection =
            when (value) {
                FrontFaceDirection.Clockwise.value -> FrontFaceDirection.Clockwise
                FrontFaceDirection.CounterClockwise.value -> FrontFaceDirection.CounterClockwise
                else -> throw IllegalArgumentException("Invalid FrontFaceDirection discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<FrontFaceDirection> =
            TransparentTypeLayout<FrontFaceDirection, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class AlphaFunc(
    public val value: UInt,
) {
    public data object Never : AlphaFunc(0u)
    public data object Always : AlphaFunc(Never.value + 1u)
    public data object Equal : AlphaFunc(Always.value + 1u)
    public data object NotEqual : AlphaFunc(Equal.value + 1u)
    public data object Less : AlphaFunc(NotEqual.value + 1u)
    public data object LessOrEqual : AlphaFunc(Less.value + 1u)
    public data object Greater : AlphaFunc(LessOrEqual.value + 1u)
    public data object GreaterOrEqual : AlphaFunc(Greater.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): AlphaFunc =
            when (value) {
                AlphaFunc.Never.value -> AlphaFunc.Never
                AlphaFunc.Always.value -> AlphaFunc.Always
                AlphaFunc.Equal.value -> AlphaFunc.Equal
                AlphaFunc.NotEqual.value -> AlphaFunc.NotEqual
                AlphaFunc.Less.value -> AlphaFunc.Less
                AlphaFunc.LessOrEqual.value -> AlphaFunc.LessOrEqual
                AlphaFunc.Greater.value -> AlphaFunc.Greater
                AlphaFunc.GreaterOrEqual.value -> AlphaFunc.GreaterOrEqual
                else -> throw IllegalArgumentException("Invalid AlphaFunc discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<AlphaFunc> =
            TransparentTypeLayout<AlphaFunc, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class StencilFunc(
    public val value: UInt,
) {
    public data object Never : StencilFunc(0u)
    public data object Always : StencilFunc(Never.value + 1u)
    public data object Equal : StencilFunc(Always.value + 1u)
    public data object NotEqual : StencilFunc(Equal.value + 1u)
    public data object Less : StencilFunc(NotEqual.value + 1u)
    public data object LessOrEqual : StencilFunc(Less.value + 1u)
    public data object Greater : StencilFunc(LessOrEqual.value + 1u)
    public data object GreaterOrEqual : StencilFunc(Greater.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): StencilFunc =
            when (value) {
                StencilFunc.Never.value -> StencilFunc.Never
                StencilFunc.Always.value -> StencilFunc.Always
                StencilFunc.Equal.value -> StencilFunc.Equal
                StencilFunc.NotEqual.value -> StencilFunc.NotEqual
                StencilFunc.Less.value -> StencilFunc.Less
                StencilFunc.LessOrEqual.value -> StencilFunc.LessOrEqual
                StencilFunc.Greater.value -> StencilFunc.Greater
                StencilFunc.GreaterOrEqual.value -> StencilFunc.GreaterOrEqual
                else -> throw IllegalArgumentException("Invalid StencilFunc discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<StencilFunc> =
            TransparentTypeLayout<StencilFunc, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ColorFunc(
    public val value: UInt,
) {
    public data object Never : ColorFunc(0u)
    public data object Always : ColorFunc(Never.value + 1u)
    public data object Equal : ColorFunc(Always.value + 1u)
    public data object NotEqual : ColorFunc(Equal.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ColorFunc =
            when (value) {
                ColorFunc.Never.value -> ColorFunc.Never
                ColorFunc.Always.value -> ColorFunc.Always
                ColorFunc.Equal.value -> ColorFunc.Equal
                ColorFunc.NotEqual.value -> ColorFunc.NotEqual
                else -> throw IllegalArgumentException("Invalid ColorFunc discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ColorFunc> =
            TransparentTypeLayout<ColorFunc, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class DepthFunc(
    public val value: UInt,
) {
    public data object Never : DepthFunc(0u)
    public data object Always : DepthFunc(Never.value + 1u)
    public data object Equal : DepthFunc(Always.value + 1u)
    public data object NotEqual : DepthFunc(Equal.value + 1u)
    public data object Less : DepthFunc(NotEqual.value + 1u)
    public data object LessOrEqual : DepthFunc(Less.value + 1u)
    public data object Greater : DepthFunc(LessOrEqual.value + 1u)
    public data object GreaterOrEqual : DepthFunc(Greater.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): DepthFunc =
            when (value) {
                DepthFunc.Never.value -> DepthFunc.Never
                DepthFunc.Always.value -> DepthFunc.Always
                DepthFunc.Equal.value -> DepthFunc.Equal
                DepthFunc.NotEqual.value -> DepthFunc.NotEqual
                DepthFunc.Less.value -> DepthFunc.Less
                DepthFunc.LessOrEqual.value -> DepthFunc.LessOrEqual
                DepthFunc.Greater.value -> DepthFunc.Greater
                DepthFunc.GreaterOrEqual.value -> DepthFunc.GreaterOrEqual
                else -> throw IllegalArgumentException("Invalid DepthFunc discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<DepthFunc> =
            TransparentTypeLayout<DepthFunc, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TextureEffect(
    public val value: UInt,
) {
    public data object Modulate : TextureEffect(0u)
    public data object Decal : TextureEffect(1u)
    public data object Blend : TextureEffect(2u)
    public data object Replace : TextureEffect(3u)
    public data object Add : TextureEffect(4u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TextureEffect =
            when (value) {
                TextureEffect.Modulate.value -> TextureEffect.Modulate
                TextureEffect.Decal.value -> TextureEffect.Decal
                TextureEffect.Blend.value -> TextureEffect.Blend
                TextureEffect.Replace.value -> TextureEffect.Replace
                TextureEffect.Add.value -> TextureEffect.Add
                else -> throw IllegalArgumentException("Invalid TextureEffect discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TextureEffect> =
            TransparentTypeLayout<TextureEffect, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class TextureColorComponent(
    public val value: UInt,
) {
    public data object Rgb : TextureColorComponent(0u)
    public data object Rgba : TextureColorComponent(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): TextureColorComponent =
            when (value) {
                TextureColorComponent.Rgb.value -> TextureColorComponent.Rgb
                TextureColorComponent.Rgba.value -> TextureColorComponent.Rgba
                else -> throw IllegalArgumentException("Invalid TextureColorComponent discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<TextureColorComponent> =
            TransparentTypeLayout<TextureColorComponent, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class MipmapLevel(
    public val value: UInt,
) {
    public data object None : MipmapLevel(0u)
    public data object Level1 : MipmapLevel(None.value + 1u)
    public data object Level2 : MipmapLevel(Level1.value + 1u)
    public data object Level3 : MipmapLevel(Level2.value + 1u)
    public data object Level4 : MipmapLevel(Level3.value + 1u)
    public data object Level5 : MipmapLevel(Level4.value + 1u)
    public data object Level6 : MipmapLevel(Level5.value + 1u)
    public data object Level7 : MipmapLevel(Level6.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): MipmapLevel =
            when (value) {
                MipmapLevel.None.value -> MipmapLevel.None
                MipmapLevel.Level1.value -> MipmapLevel.Level1
                MipmapLevel.Level2.value -> MipmapLevel.Level2
                MipmapLevel.Level3.value -> MipmapLevel.Level3
                MipmapLevel.Level4.value -> MipmapLevel.Level4
                MipmapLevel.Level5.value -> MipmapLevel.Level5
                MipmapLevel.Level6.value -> MipmapLevel.Level6
                MipmapLevel.Level7.value -> MipmapLevel.Level7
                else -> throw IllegalArgumentException("Invalid MipmapLevel discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<MipmapLevel> =
            TransparentTypeLayout<MipmapLevel, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class BlendOp(
    public val value: UInt,
) {
    public data object Add : BlendOp(0u)
    public data object Subtract : BlendOp(1u)
    public data object ReverseSubtract : BlendOp(2u)
    public data object Min : BlendOp(3u)
    public data object Max : BlendOp(4u)
    public data object Abs : BlendOp(5u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): BlendOp =
            when (value) {
                BlendOp.Add.value -> BlendOp.Add
                BlendOp.Subtract.value -> BlendOp.Subtract
                BlendOp.ReverseSubtract.value -> BlendOp.ReverseSubtract
                BlendOp.Min.value -> BlendOp.Min
                BlendOp.Max.value -> BlendOp.Max
                BlendOp.Abs.value -> BlendOp.Abs
                else -> throw IllegalArgumentException("Invalid BlendOp discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<BlendOp> =
            TransparentTypeLayout<BlendOp, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class BlendSrc(
    public val value: UInt,
) {
    public data object SrcColor : BlendSrc(0u)
    public data object OneMinusSrcColor : BlendSrc(1u)
    public data object SrcAlpha : BlendSrc(2u)
    public data object OneMinusSrcAlpha : BlendSrc(3u)
    public data object Fix : BlendSrc(10u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): BlendSrc =
            when (value) {
                BlendSrc.SrcColor.value -> BlendSrc.SrcColor
                BlendSrc.OneMinusSrcColor.value -> BlendSrc.OneMinusSrcColor
                BlendSrc.SrcAlpha.value -> BlendSrc.SrcAlpha
                BlendSrc.OneMinusSrcAlpha.value -> BlendSrc.OneMinusSrcAlpha
                BlendSrc.Fix.value -> BlendSrc.Fix
                else -> throw IllegalArgumentException("Invalid BlendSrc discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<BlendSrc> =
            TransparentTypeLayout<BlendSrc, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class BlendDst(
    public val value: UInt,
) {
    public data object DstColor : BlendDst(0u)
    public data object OneMinusDstColor : BlendDst(1u)
    public data object DstAlpha : BlendDst(4u)
    public data object OneMinusDstAlpha : BlendDst(5u)
    public data object Fix : BlendDst(10u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): BlendDst =
            when (value) {
                BlendDst.DstColor.value -> BlendDst.DstColor
                BlendDst.OneMinusDstColor.value -> BlendDst.OneMinusDstColor
                BlendDst.DstAlpha.value -> BlendDst.DstAlpha
                BlendDst.OneMinusDstAlpha.value -> BlendDst.OneMinusDstAlpha
                BlendDst.Fix.value -> BlendDst.Fix
                else -> throw IllegalArgumentException("Invalid BlendDst discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<BlendDst> =
            TransparentTypeLayout<BlendDst, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class StencilOperation(
    public val value: UInt,
) {
    public data object Keep : StencilOperation(0u)
    public data object Zero : StencilOperation(1u)
    public data object Replace : StencilOperation(2u)
    public data object Invert : StencilOperation(3u)
    public data object Incr : StencilOperation(4u)
    public data object Decr : StencilOperation(5u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): StencilOperation =
            when (value) {
                StencilOperation.Keep.value -> StencilOperation.Keep
                StencilOperation.Zero.value -> StencilOperation.Zero
                StencilOperation.Replace.value -> StencilOperation.Replace
                StencilOperation.Invert.value -> StencilOperation.Invert
                StencilOperation.Incr.value -> StencilOperation.Incr
                StencilOperation.Decr.value -> StencilOperation.Decr
                else -> throw IllegalArgumentException("Invalid StencilOperation discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<StencilOperation> =
            TransparentTypeLayout<StencilOperation, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class LightMode(
    public val value: UInt,
) {
    public data object SingleColor : LightMode(0u)
    public data object SeparateSpecularColor : LightMode(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): LightMode =
            when (value) {
                LightMode.SingleColor.value -> LightMode.SingleColor
                LightMode.SeparateSpecularColor.value -> LightMode.SeparateSpecularColor
                else -> throw IllegalArgumentException("Invalid LightMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<LightMode> =
            TransparentTypeLayout<LightMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class LightType(
    public val value: UInt,
) {
    public data object Directional : LightType(0u)
    public data object Pointlight : LightType(1u)
    public data object Spotlight : LightType(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): LightType =
            when (value) {
                LightType.Directional.value -> LightType.Directional
                LightType.Pointlight.value -> LightType.Pointlight
                LightType.Spotlight.value -> LightType.Spotlight
                else -> throw IllegalArgumentException("Invalid LightType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<LightType> =
            TransparentTypeLayout<LightType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuContextType(
    public val value: UInt,
) {
    public data object Direct : GuContextType(0u)
    public data object Call : GuContextType(1u)
    public data object Send : GuContextType(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuContextType =
            when (value) {
                GuContextType.Direct.value -> GuContextType.Direct
                GuContextType.Call.value -> GuContextType.Call
                GuContextType.Send.value -> GuContextType.Send
                else -> throw IllegalArgumentException("Invalid GuContextType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuContextType> =
            TransparentTypeLayout<GuContextType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuQueueMode(
    public val value: UInt,
) {
    public data object Tail : GuQueueMode(0u)
    public data object Head : GuQueueMode(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuQueueMode =
            when (value) {
                GuQueueMode.Tail.value -> GuQueueMode.Tail
                GuQueueMode.Head.value -> GuQueueMode.Head
                else -> throw IllegalArgumentException("Invalid GuQueueMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuQueueMode> =
            TransparentTypeLayout<GuQueueMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuSyncMode(
    public val value: UInt,
) {
    public data object Finish : GuSyncMode(0u)
    public data object Signal : GuSyncMode(1u)
    public data object Done : GuSyncMode(2u)
    public data object List : GuSyncMode(3u)
    public data object Send : GuSyncMode(4u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuSyncMode =
            when (value) {
                GuSyncMode.Finish.value -> GuSyncMode.Finish
                GuSyncMode.Signal.value -> GuSyncMode.Signal
                GuSyncMode.Done.value -> GuSyncMode.Done
                GuSyncMode.List.value -> GuSyncMode.List
                GuSyncMode.Send.value -> GuSyncMode.Send
                else -> throw IllegalArgumentException("Invalid GuSyncMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuSyncMode> =
            TransparentTypeLayout<GuSyncMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuSyncBehavior(
    public val value: UInt,
) {
    public data object Wait : GuSyncBehavior(0u)
    public data object NoWait : GuSyncBehavior(1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuSyncBehavior =
            when (value) {
                GuSyncBehavior.Wait.value -> GuSyncBehavior.Wait
                GuSyncBehavior.NoWait.value -> GuSyncBehavior.NoWait
                else -> throw IllegalArgumentException("Invalid GuSyncBehavior discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuSyncBehavior> =
            TransparentTypeLayout<GuSyncBehavior, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class GuCallbackId(
    public val value: UInt,
) {
    public data object Signal : GuCallbackId(1u)
    public data object Finish : GuCallbackId(4u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): GuCallbackId =
            when (value) {
                GuCallbackId.Signal.value -> GuCallbackId.Signal
                GuCallbackId.Finish.value -> GuCallbackId.Finish
                else -> throw IllegalArgumentException("Invalid GuCallbackId discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<GuCallbackId> =
            TransparentTypeLayout<GuCallbackId, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SignalBehavior(
    public val value: UInt,
) {
    public data object Suspend : SignalBehavior(1u)
    public data object Continue : SignalBehavior(2u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SignalBehavior =
            when (value) {
                SignalBehavior.Suspend.value -> SignalBehavior.Suspend
                SignalBehavior.Continue.value -> SignalBehavior.Continue
                else -> throw IllegalArgumentException("Invalid SignalBehavior discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SignalBehavior> =
            TransparentTypeLayout<SignalBehavior, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ClutPixelFormat(
    public val value: UInt,
) {
    public data object Psm5650 : ClutPixelFormat(0u)
    public data object Psm5551 : ClutPixelFormat(1u)
    public data object Psm4444 : ClutPixelFormat(2u)
    public data object Psm8888 : ClutPixelFormat(3u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ClutPixelFormat =
            when (value) {
                ClutPixelFormat.Psm5650.value -> ClutPixelFormat.Psm5650
                ClutPixelFormat.Psm5551.value -> ClutPixelFormat.Psm5551
                ClutPixelFormat.Psm4444.value -> ClutPixelFormat.Psm4444
                ClutPixelFormat.Psm8888.value -> ClutPixelFormat.Psm8888
                else -> throw IllegalArgumentException("Invalid ClutPixelFormat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ClutPixelFormat> =
            TransparentTypeLayout<ClutPixelFormat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class KeyType(
    public val value: Int,
) {
    public data object Directory : KeyType(1)
    public data object Integer : KeyType(2)
    public data object String : KeyType(3)
    public data object Bytes : KeyType(4)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()
}

public sealed class UtilityMsgDialogMode(
    public val value: UInt,
) {
    public data object Error : UtilityMsgDialogMode(0u)
    public data object Text : UtilityMsgDialogMode(Error.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityMsgDialogMode =
            when (value) {
                UtilityMsgDialogMode.Error.value -> UtilityMsgDialogMode.Error
                UtilityMsgDialogMode.Text.value -> UtilityMsgDialogMode.Text
                else -> throw IllegalArgumentException("Invalid UtilityMsgDialogMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityMsgDialogMode> =
            TransparentTypeLayout<UtilityMsgDialogMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityMsgDialogPressed(
    public val value: UInt,
) {
    public data object Unknown1 : UtilityMsgDialogPressed(0u)
    public data object Yes : UtilityMsgDialogPressed(Unknown1.value + 1u)
    public data object No : UtilityMsgDialogPressed(Yes.value + 1u)
    public data object Back : UtilityMsgDialogPressed(No.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityMsgDialogPressed =
            when (value) {
                UtilityMsgDialogPressed.Unknown1.value -> UtilityMsgDialogPressed.Unknown1
                UtilityMsgDialogPressed.Yes.value -> UtilityMsgDialogPressed.Yes
                UtilityMsgDialogPressed.No.value -> UtilityMsgDialogPressed.No
                UtilityMsgDialogPressed.Back.value -> UtilityMsgDialogPressed.Back
                else -> throw IllegalArgumentException("Invalid UtilityMsgDialogPressed discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityMsgDialogPressed> =
            TransparentTypeLayout<UtilityMsgDialogPressed, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityDialogButtonAccept(
    public val value: UInt,
) {
    public data object Circle : UtilityDialogButtonAccept(0u)
    public data object Cross : UtilityDialogButtonAccept(Circle.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityDialogButtonAccept =
            when (value) {
                UtilityDialogButtonAccept.Circle.value -> UtilityDialogButtonAccept.Circle
                UtilityDialogButtonAccept.Cross.value -> UtilityDialogButtonAccept.Cross
                else -> throw IllegalArgumentException("Invalid UtilityDialogButtonAccept discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityDialogButtonAccept> =
            TransparentTypeLayout<UtilityDialogButtonAccept, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SceUtilityOskInputLanguage(
    public val value: UInt,
) {
    public data object Default : SceUtilityOskInputLanguage(0u)
    public data object Japanese : SceUtilityOskInputLanguage(Default.value + 1u)
    public data object English : SceUtilityOskInputLanguage(Japanese.value + 1u)
    public data object French : SceUtilityOskInputLanguage(English.value + 1u)
    public data object Spanish : SceUtilityOskInputLanguage(French.value + 1u)
    public data object German : SceUtilityOskInputLanguage(Spanish.value + 1u)
    public data object Italian : SceUtilityOskInputLanguage(German.value + 1u)
    public data object Dutch : SceUtilityOskInputLanguage(Italian.value + 1u)
    public data object Portugese : SceUtilityOskInputLanguage(Dutch.value + 1u)
    public data object Russian : SceUtilityOskInputLanguage(Portugese.value + 1u)
    public data object Korean : SceUtilityOskInputLanguage(Russian.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SceUtilityOskInputLanguage =
            when (value) {
                SceUtilityOskInputLanguage.Default.value -> SceUtilityOskInputLanguage.Default
                SceUtilityOskInputLanguage.Japanese.value -> SceUtilityOskInputLanguage.Japanese
                SceUtilityOskInputLanguage.English.value -> SceUtilityOskInputLanguage.English
                SceUtilityOskInputLanguage.French.value -> SceUtilityOskInputLanguage.French
                SceUtilityOskInputLanguage.Spanish.value -> SceUtilityOskInputLanguage.Spanish
                SceUtilityOskInputLanguage.German.value -> SceUtilityOskInputLanguage.German
                SceUtilityOskInputLanguage.Italian.value -> SceUtilityOskInputLanguage.Italian
                SceUtilityOskInputLanguage.Dutch.value -> SceUtilityOskInputLanguage.Dutch
                SceUtilityOskInputLanguage.Portugese.value -> SceUtilityOskInputLanguage.Portugese
                SceUtilityOskInputLanguage.Russian.value -> SceUtilityOskInputLanguage.Russian
                SceUtilityOskInputLanguage.Korean.value -> SceUtilityOskInputLanguage.Korean
                else -> throw IllegalArgumentException("Invalid SceUtilityOskInputLanguage discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceUtilityOskInputLanguage> =
            TransparentTypeLayout<SceUtilityOskInputLanguage, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SceUtilityOskInputType(
    public val value: UInt,
) {
    public data object All : SceUtilityOskInputType(0u)
    public data object LatinDigit : SceUtilityOskInputType(All.value + 1u)
    public data object LatinSymbol : SceUtilityOskInputType(LatinDigit.value + 1u)
    public data object LatinLowercase : SceUtilityOskInputType(4u)
    public data object LatinUppercase : SceUtilityOskInputType(8u)
    public data object JapaneseDigit : SceUtilityOskInputType(0x100u)
    public data object JapaneseSymbol : SceUtilityOskInputType(0x200u)
    public data object JapaneseLowercase : SceUtilityOskInputType(0x400u)
    public data object JapaneseUppercase : SceUtilityOskInputType(0x800u)
    public data object JapaneseHiragana : SceUtilityOskInputType(0x1000u)
    public data object JapaneseHalfWidthKatakana : SceUtilityOskInputType(0x2000u)
    public data object JapaneseKatakana : SceUtilityOskInputType(0x4000u)
    public data object JapaneseKanji : SceUtilityOskInputType(0x8000u)
    public data object RussianLowercase : SceUtilityOskInputType(0x10000u)
    public data object RussianUppercase : SceUtilityOskInputType(0x20000u)
    public data object Korean : SceUtilityOskInputType(0x40000u)
    public data object Url : SceUtilityOskInputType(0x80000u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SceUtilityOskInputType =
            when (value) {
                SceUtilityOskInputType.All.value -> SceUtilityOskInputType.All
                SceUtilityOskInputType.LatinDigit.value -> SceUtilityOskInputType.LatinDigit
                SceUtilityOskInputType.LatinSymbol.value -> SceUtilityOskInputType.LatinSymbol
                SceUtilityOskInputType.LatinLowercase.value -> SceUtilityOskInputType.LatinLowercase
                SceUtilityOskInputType.LatinUppercase.value -> SceUtilityOskInputType.LatinUppercase
                SceUtilityOskInputType.JapaneseDigit.value -> SceUtilityOskInputType.JapaneseDigit
                SceUtilityOskInputType.JapaneseSymbol.value -> SceUtilityOskInputType.JapaneseSymbol
                SceUtilityOskInputType.JapaneseLowercase.value -> SceUtilityOskInputType.JapaneseLowercase
                SceUtilityOskInputType.JapaneseUppercase.value -> SceUtilityOskInputType.JapaneseUppercase
                SceUtilityOskInputType.JapaneseHiragana.value -> SceUtilityOskInputType.JapaneseHiragana
                SceUtilityOskInputType.JapaneseHalfWidthKatakana.value -> SceUtilityOskInputType.JapaneseHalfWidthKatakana
                SceUtilityOskInputType.JapaneseKatakana.value -> SceUtilityOskInputType.JapaneseKatakana
                SceUtilityOskInputType.JapaneseKanji.value -> SceUtilityOskInputType.JapaneseKanji
                SceUtilityOskInputType.RussianLowercase.value -> SceUtilityOskInputType.RussianLowercase
                SceUtilityOskInputType.RussianUppercase.value -> SceUtilityOskInputType.RussianUppercase
                SceUtilityOskInputType.Korean.value -> SceUtilityOskInputType.Korean
                SceUtilityOskInputType.Url.value -> SceUtilityOskInputType.Url
                else -> throw IllegalArgumentException("Invalid SceUtilityOskInputType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceUtilityOskInputType> =
            TransparentTypeLayout<SceUtilityOskInputType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SceUtilityOskState(
    public val value: UInt,
) {
    public data object None : SceUtilityOskState(0u)
    public data object Initializing : SceUtilityOskState(None.value + 1u)
    public data object Initialized : SceUtilityOskState(Initializing.value + 1u)
    public data object Visible : SceUtilityOskState(Initialized.value + 1u)
    public data object Quit : SceUtilityOskState(Visible.value + 1u)
    public data object Finished : SceUtilityOskState(Quit.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SceUtilityOskState =
            when (value) {
                SceUtilityOskState.None.value -> SceUtilityOskState.None
                SceUtilityOskState.Initializing.value -> SceUtilityOskState.Initializing
                SceUtilityOskState.Initialized.value -> SceUtilityOskState.Initialized
                SceUtilityOskState.Visible.value -> SceUtilityOskState.Visible
                SceUtilityOskState.Quit.value -> SceUtilityOskState.Quit
                SceUtilityOskState.Finished.value -> SceUtilityOskState.Finished
                else -> throw IllegalArgumentException("Invalid SceUtilityOskState discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceUtilityOskState> =
            TransparentTypeLayout<SceUtilityOskState, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SceUtilityOskResult(
    public val value: UInt,
) {
    public data object Unchanged : SceUtilityOskResult(0u)
    public data object Cancelled : SceUtilityOskResult(Unchanged.value + 1u)
    public data object Changed : SceUtilityOskResult(Cancelled.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SceUtilityOskResult =
            when (value) {
                SceUtilityOskResult.Unchanged.value -> SceUtilityOskResult.Unchanged
                SceUtilityOskResult.Cancelled.value -> SceUtilityOskResult.Cancelled
                SceUtilityOskResult.Changed.value -> SceUtilityOskResult.Changed
                else -> throw IllegalArgumentException("Invalid SceUtilityOskResult discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SceUtilityOskResult> =
            TransparentTypeLayout<SceUtilityOskResult, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamLanguage(
    public val value: UInt,
) {
    public data object Japanese : SystemParamLanguage(0u)
    public data object English : SystemParamLanguage(Japanese.value + 1u)
    public data object French : SystemParamLanguage(English.value + 1u)
    public data object Spanish : SystemParamLanguage(French.value + 1u)
    public data object German : SystemParamLanguage(Spanish.value + 1u)
    public data object Italian : SystemParamLanguage(German.value + 1u)
    public data object Dutch : SystemParamLanguage(Italian.value + 1u)
    public data object Portugese : SystemParamLanguage(Dutch.value + 1u)
    public data object Russian : SystemParamLanguage(Portugese.value + 1u)
    public data object Korean : SystemParamLanguage(Russian.value + 1u)
    public data object ChineseTraditional : SystemParamLanguage(Korean.value + 1u)
    public data object ChineseSimplified : SystemParamLanguage(ChineseTraditional.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SystemParamLanguage =
            when (value) {
                SystemParamLanguage.Japanese.value -> SystemParamLanguage.Japanese
                SystemParamLanguage.English.value -> SystemParamLanguage.English
                SystemParamLanguage.French.value -> SystemParamLanguage.French
                SystemParamLanguage.Spanish.value -> SystemParamLanguage.Spanish
                SystemParamLanguage.German.value -> SystemParamLanguage.German
                SystemParamLanguage.Italian.value -> SystemParamLanguage.Italian
                SystemParamLanguage.Dutch.value -> SystemParamLanguage.Dutch
                SystemParamLanguage.Portugese.value -> SystemParamLanguage.Portugese
                SystemParamLanguage.Russian.value -> SystemParamLanguage.Russian
                SystemParamLanguage.Korean.value -> SystemParamLanguage.Korean
                SystemParamLanguage.ChineseTraditional.value -> SystemParamLanguage.ChineseTraditional
                SystemParamLanguage.ChineseSimplified.value -> SystemParamLanguage.ChineseSimplified
                else -> throw IllegalArgumentException("Invalid SystemParamLanguage discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamLanguage> =
            TransparentTypeLayout<SystemParamLanguage, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamId(
    public val value: UInt,
) {
    public data object StringNickname : SystemParamId(1u)
    public data object AdhocChannel : SystemParamId(StringNickname.value + 1u)
    public data object WlanPowerSave : SystemParamId(AdhocChannel.value + 1u)
    public data object DateFormat : SystemParamId(WlanPowerSave.value + 1u)
    public data object TimeFormat : SystemParamId(DateFormat.value + 1u)
    public data object Timezone : SystemParamId(TimeFormat.value + 1u)
    public data object DaylightSavings : SystemParamId(Timezone.value + 1u)
    public data object Language : SystemParamId(DaylightSavings.value + 1u)
    public data object Unknown : SystemParamId(Language.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SystemParamId =
            when (value) {
                SystemParamId.StringNickname.value -> SystemParamId.StringNickname
                SystemParamId.AdhocChannel.value -> SystemParamId.AdhocChannel
                SystemParamId.WlanPowerSave.value -> SystemParamId.WlanPowerSave
                SystemParamId.DateFormat.value -> SystemParamId.DateFormat
                SystemParamId.TimeFormat.value -> SystemParamId.TimeFormat
                SystemParamId.Timezone.value -> SystemParamId.Timezone
                SystemParamId.DaylightSavings.value -> SystemParamId.DaylightSavings
                SystemParamId.Language.value -> SystemParamId.Language
                SystemParamId.Unknown.value -> SystemParamId.Unknown
                else -> throw IllegalArgumentException("Invalid SystemParamId discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamId> =
            TransparentTypeLayout<SystemParamId, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamAdhocChannel(
    public val value: UInt,
) {
    public data object ChannelAutomatic : SystemParamAdhocChannel(0u)
    public data object Channel1 : SystemParamAdhocChannel(1u)
    public data object Channel6 : SystemParamAdhocChannel(6u)
    public data object Channel11 : SystemParamAdhocChannel(11u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SystemParamAdhocChannel =
            when (value) {
                SystemParamAdhocChannel.ChannelAutomatic.value -> SystemParamAdhocChannel.ChannelAutomatic
                SystemParamAdhocChannel.Channel1.value -> SystemParamAdhocChannel.Channel1
                SystemParamAdhocChannel.Channel6.value -> SystemParamAdhocChannel.Channel6
                SystemParamAdhocChannel.Channel11.value -> SystemParamAdhocChannel.Channel11
                else -> throw IllegalArgumentException("Invalid SystemParamAdhocChannel discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamAdhocChannel> =
            TransparentTypeLayout<SystemParamAdhocChannel, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamWlanPowerSaveState(
    public val value: UInt,
) {
    public data object Off : SystemParamWlanPowerSaveState(0u)
    public data object On : SystemParamWlanPowerSaveState(Off.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SystemParamWlanPowerSaveState =
            when (value) {
                SystemParamWlanPowerSaveState.Off.value -> SystemParamWlanPowerSaveState.Off
                SystemParamWlanPowerSaveState.On.value -> SystemParamWlanPowerSaveState.On
                else -> throw IllegalArgumentException("Invalid SystemParamWlanPowerSaveState discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamWlanPowerSaveState> =
            TransparentTypeLayout<SystemParamWlanPowerSaveState, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamDateFormat(
    public val value: UInt,
) {
    public data object Yyyymmdd : SystemParamDateFormat(0u)
    public data object Mmddyyyy : SystemParamDateFormat(Yyyymmdd.value + 1u)
    public data object Ddmmyyyy : SystemParamDateFormat(Mmddyyyy.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    final override fun toString(): String =
        when (this) {
            Yyyymmdd -> "YYYYMMDD"
            Mmddyyyy -> "MMDDYYYY"
            Ddmmyyyy -> "DDMMYYYY"
        }

    public companion object {
        public fun fromValue(value: UInt): SystemParamDateFormat =
            when (value) {
                SystemParamDateFormat.Yyyymmdd.value -> SystemParamDateFormat.Yyyymmdd
                SystemParamDateFormat.Mmddyyyy.value -> SystemParamDateFormat.Mmddyyyy
                SystemParamDateFormat.Ddmmyyyy.value -> SystemParamDateFormat.Ddmmyyyy
                else -> throw IllegalArgumentException("Invalid SystemParamDateFormat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamDateFormat> =
            TransparentTypeLayout<SystemParamDateFormat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamTimeFormat(
    public val value: UInt,
) {
    public data object Hour24 : SystemParamTimeFormat(0u)
    public data object Hour12 : SystemParamTimeFormat(Hour24.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SystemParamTimeFormat =
            when (value) {
                SystemParamTimeFormat.Hour24.value -> SystemParamTimeFormat.Hour24
                SystemParamTimeFormat.Hour12.value -> SystemParamTimeFormat.Hour12
                else -> throw IllegalArgumentException("Invalid SystemParamTimeFormat discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamTimeFormat> =
            TransparentTypeLayout<SystemParamTimeFormat, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class SystemParamDaylightSavings(
    public val value: UInt,
) {
    public data object Std : SystemParamDaylightSavings(0u)
    public data object Dst : SystemParamDaylightSavings(Std.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): SystemParamDaylightSavings =
            when (value) {
                SystemParamDaylightSavings.Std.value -> SystemParamDaylightSavings.Std
                SystemParamDaylightSavings.Dst.value -> SystemParamDaylightSavings.Dst
                else -> throw IllegalArgumentException("Invalid SystemParamDaylightSavings discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<SystemParamDaylightSavings> =
            TransparentTypeLayout<SystemParamDaylightSavings, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class AvModule(
    public val value: UInt,
) {
    public data object AvCodec : AvModule(0u)
    public data object SasCore : AvModule(AvCodec.value + 1u)
    public data object Atrac3Plus : AvModule(SasCore.value + 1u)
    public data object MpegBase : AvModule(Atrac3Plus.value + 1u)
    public data object Mp3 : AvModule(MpegBase.value + 1u)
    public data object Vaudio : AvModule(Mp3.value + 1u)
    public data object Aac : AvModule(Vaudio.value + 1u)
    public data object G729 : AvModule(Aac.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): AvModule =
            when (value) {
                AvModule.AvCodec.value -> AvModule.AvCodec
                AvModule.SasCore.value -> AvModule.SasCore
                AvModule.Atrac3Plus.value -> AvModule.Atrac3Plus
                AvModule.MpegBase.value -> AvModule.MpegBase
                AvModule.Mp3.value -> AvModule.Mp3
                AvModule.Vaudio.value -> AvModule.Vaudio
                AvModule.Aac.value -> AvModule.Aac
                AvModule.G729.value -> AvModule.G729
                else -> throw IllegalArgumentException("Invalid AvModule discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<AvModule> =
            TransparentTypeLayout<AvModule, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class Module(
    public val value: UInt,
) {
    public data object NetCommon : Module(0x100u)
    public data object NetAdhoc : Module(NetCommon.value + 1u)
    public data object NetInet : Module(NetAdhoc.value + 1u)
    public data object NetParseUri : Module(NetInet.value + 1u)
    public data object NetHttp : Module(NetParseUri.value + 1u)
    public data object NetSsl : Module(NetHttp.value + 1u)
    public data object UsbPspCm : Module(0x200u)
    public data object UsbMic : Module(UsbPspCm.value + 1u)
    public data object UsbCam : Module(UsbMic.value + 1u)
    public data object UsbGps : Module(UsbCam.value + 1u)
    public data object AvCodec : Module(0x300u)
    public data object AvSascore : Module(AvCodec.value + 1u)
    public data object AvAtrac3Plus : Module(AvSascore.value + 1u)
    public data object AvMpegBase : Module(AvAtrac3Plus.value + 1u)
    public data object AvMp3 : Module(AvMpegBase.value + 1u)
    public data object AvVaudio : Module(AvMp3.value + 1u)
    public data object AvAac : Module(AvVaudio.value + 1u)
    public data object AvG729 : Module(AvAac.value + 1u)
    public data object NpCommon : Module(0x400u)
    public data object NpService : Module(NpCommon.value + 1u)
    public data object NpMatching2 : Module(NpService.value + 1u)
    public data object NpDrm : Module(0x500u)
    public data object Irda : Module(0x600u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): Module =
            when (value) {
                Module.NetCommon.value -> Module.NetCommon
                Module.NetAdhoc.value -> Module.NetAdhoc
                Module.NetInet.value -> Module.NetInet
                Module.NetParseUri.value -> Module.NetParseUri
                Module.NetHttp.value -> Module.NetHttp
                Module.NetSsl.value -> Module.NetSsl
                Module.UsbPspCm.value -> Module.UsbPspCm
                Module.UsbMic.value -> Module.UsbMic
                Module.UsbCam.value -> Module.UsbCam
                Module.UsbGps.value -> Module.UsbGps
                Module.AvCodec.value -> Module.AvCodec
                Module.AvSascore.value -> Module.AvSascore
                Module.AvAtrac3Plus.value -> Module.AvAtrac3Plus
                Module.AvMpegBase.value -> Module.AvMpegBase
                Module.AvMp3.value -> Module.AvMp3
                Module.AvVaudio.value -> Module.AvVaudio
                Module.AvAac.value -> Module.AvAac
                Module.AvG729.value -> Module.AvG729
                Module.NpCommon.value -> Module.NpCommon
                Module.NpService.value -> Module.NpService
                Module.NpMatching2.value -> Module.NpMatching2
                Module.NpDrm.value -> Module.NpDrm
                Module.Irda.value -> Module.Irda
                else -> throw IllegalArgumentException("Invalid Module discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<Module> =
            TransparentTypeLayout<Module, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class NetModule(
    public val value: UInt,
) {
    public data object NetCommon : NetModule(1u)
    public data object NetAdhoc : NetModule(NetCommon.value + 1u)
    public data object NetInet : NetModule(NetAdhoc.value + 1u)
    public data object NetParseUri : NetModule(NetInet.value + 1u)
    public data object NetHttp : NetModule(NetParseUri.value + 1u)
    public data object NetSsl : NetModule(NetHttp.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): NetModule =
            when (value) {
                NetModule.NetCommon.value -> NetModule.NetCommon
                NetModule.NetAdhoc.value -> NetModule.NetAdhoc
                NetModule.NetInet.value -> NetModule.NetInet
                NetModule.NetParseUri.value -> NetModule.NetParseUri
                NetModule.NetHttp.value -> NetModule.NetHttp
                NetModule.NetSsl.value -> NetModule.NetSsl
                else -> throw IllegalArgumentException("Invalid NetModule discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<NetModule> =
            TransparentTypeLayout<NetModule, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UsbModule(
    public val value: UInt,
) {
    public data object UsbPspCm : UsbModule(1u)
    public data object UsbAcc : UsbModule(UsbPspCm.value + 1u)
    public data object UsbMic : UsbModule(UsbAcc.value + 1u)
    public data object UsbCam : UsbModule(UsbMic.value + 1u)
    public data object UsbGps : UsbModule(UsbCam.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UsbModule =
            when (value) {
                UsbModule.UsbPspCm.value -> UsbModule.UsbPspCm
                UsbModule.UsbAcc.value -> UsbModule.UsbAcc
                UsbModule.UsbMic.value -> UsbModule.UsbMic
                UsbModule.UsbCam.value -> UsbModule.UsbCam
                UsbModule.UsbGps.value -> UsbModule.UsbGps
                else -> throw IllegalArgumentException("Invalid UsbModule discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UsbModule> =
            TransparentTypeLayout<UsbModule, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class NetParam(
    public val value: UInt,
) {
    public data object Name : NetParam(0u)
    public data object Ssid : NetParam(Name.value + 1u)
    public data object Secure : NetParam(Ssid.value + 1u)
    public data object WepKey : NetParam(Secure.value + 1u)
    public data object IsStaticIp : NetParam(WepKey.value + 1u)
    public data object Ip : NetParam(IsStaticIp.value + 1u)
    public data object NetMask : NetParam(Ip.value + 1u)
    public data object Route : NetParam(NetMask.value + 1u)
    public data object ManualDns : NetParam(Route.value + 1u)
    public data object PrimaryDns : NetParam(ManualDns.value + 1u)
    public data object SecondaryDns : NetParam(PrimaryDns.value + 1u)
    public data object ProxyUser : NetParam(SecondaryDns.value + 1u)
    public data object ProxyPass : NetParam(ProxyUser.value + 1u)
    public data object UseProxy : NetParam(ProxyPass.value + 1u)
    public data object ProxyServer : NetParam(UseProxy.value + 1u)
    public data object ProxyPort : NetParam(ProxyServer.value + 1u)
    public data object Unknown1 : NetParam(ProxyPort.value + 1u)
    public data object Unknown2 : NetParam(Unknown1.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): NetParam =
            when (value) {
                NetParam.Name.value -> NetParam.Name
                NetParam.Ssid.value -> NetParam.Ssid
                NetParam.Secure.value -> NetParam.Secure
                NetParam.WepKey.value -> NetParam.WepKey
                NetParam.IsStaticIp.value -> NetParam.IsStaticIp
                NetParam.Ip.value -> NetParam.Ip
                NetParam.NetMask.value -> NetParam.NetMask
                NetParam.Route.value -> NetParam.Route
                NetParam.ManualDns.value -> NetParam.ManualDns
                NetParam.PrimaryDns.value -> NetParam.PrimaryDns
                NetParam.SecondaryDns.value -> NetParam.SecondaryDns
                NetParam.ProxyUser.value -> NetParam.ProxyUser
                NetParam.ProxyPass.value -> NetParam.ProxyPass
                NetParam.UseProxy.value -> NetParam.UseProxy
                NetParam.ProxyServer.value -> NetParam.ProxyServer
                NetParam.ProxyPort.value -> NetParam.ProxyPort
                NetParam.Unknown1.value -> NetParam.Unknown1
                NetParam.Unknown2.value -> NetParam.Unknown2
                else -> throw IllegalArgumentException("Invalid NetParam discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<NetParam> =
            TransparentTypeLayout<NetParam, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityNetconfAction(
    public val value: UInt,
) {
    public data object ConnectAP : UtilityNetconfAction(0u)
    public data object DisplayStatus : UtilityNetconfAction(ConnectAP.value + 1u)
    public data object ConnectAdhoc : UtilityNetconfAction(DisplayStatus.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityNetconfAction =
            when (value) {
                UtilityNetconfAction.ConnectAP.value -> UtilityNetconfAction.ConnectAP
                UtilityNetconfAction.DisplayStatus.value -> UtilityNetconfAction.DisplayStatus
                UtilityNetconfAction.ConnectAdhoc.value -> UtilityNetconfAction.ConnectAdhoc
                else -> throw IllegalArgumentException("Invalid UtilityNetconfAction discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityNetconfAction> =
            TransparentTypeLayout<UtilityNetconfAction, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilitySavedataMode(
    public val value: UInt,
) {
    public data object AutoLoad : UtilitySavedataMode(0u)
    public data object AutoSave : UtilitySavedataMode(AutoLoad.value + 1u)
    public data object Load : UtilitySavedataMode(AutoSave.value + 1u)
    public data object Save : UtilitySavedataMode(Load.value + 1u)
    public data object ListLoad : UtilitySavedataMode(Save.value + 1u)
    public data object ListSave : UtilitySavedataMode(ListLoad.value + 1u)
    public data object ListDelete : UtilitySavedataMode(ListSave.value + 1u)
    public data object Delete : UtilitySavedataMode(ListDelete.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilitySavedataMode =
            when (value) {
                UtilitySavedataMode.AutoLoad.value -> UtilitySavedataMode.AutoLoad
                UtilitySavedataMode.AutoSave.value -> UtilitySavedataMode.AutoSave
                UtilitySavedataMode.Load.value -> UtilitySavedataMode.Load
                UtilitySavedataMode.Save.value -> UtilitySavedataMode.Save
                UtilitySavedataMode.ListLoad.value -> UtilitySavedataMode.ListLoad
                UtilitySavedataMode.ListSave.value -> UtilitySavedataMode.ListSave
                UtilitySavedataMode.ListDelete.value -> UtilitySavedataMode.ListDelete
                UtilitySavedataMode.Delete.value -> UtilitySavedataMode.Delete
                else -> throw IllegalArgumentException("Invalid UtilitySavedataMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilitySavedataMode> =
            TransparentTypeLayout<UtilitySavedataMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilitySavedataFocus(
    public val value: UInt,
) {
    public data object Unknown1 : UtilitySavedataFocus(0u)
    public data object FirstList : UtilitySavedataFocus(Unknown1.value + 1u)
    public data object LastList : UtilitySavedataFocus(FirstList.value + 1u)
    public data object Latest : UtilitySavedataFocus(LastList.value + 1u)
    public data object Oldest : UtilitySavedataFocus(Latest.value + 1u)
    public data object Unknown2 : UtilitySavedataFocus(Oldest.value + 1u)
    public data object Unknown3 : UtilitySavedataFocus(Unknown2.value + 1u)
    public data object FirstEmpty : UtilitySavedataFocus(Unknown3.value + 1u)
    public data object LastEmpty : UtilitySavedataFocus(FirstEmpty.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilitySavedataFocus =
            when (value) {
                UtilitySavedataFocus.Unknown1.value -> UtilitySavedataFocus.Unknown1
                UtilitySavedataFocus.FirstList.value -> UtilitySavedataFocus.FirstList
                UtilitySavedataFocus.LastList.value -> UtilitySavedataFocus.LastList
                UtilitySavedataFocus.Latest.value -> UtilitySavedataFocus.Latest
                UtilitySavedataFocus.Oldest.value -> UtilitySavedataFocus.Oldest
                UtilitySavedataFocus.Unknown2.value -> UtilitySavedataFocus.Unknown2
                UtilitySavedataFocus.Unknown3.value -> UtilitySavedataFocus.Unknown3
                UtilitySavedataFocus.FirstEmpty.value -> UtilitySavedataFocus.FirstEmpty
                UtilitySavedataFocus.LastEmpty.value -> UtilitySavedataFocus.LastEmpty
                else -> throw IllegalArgumentException("Invalid UtilitySavedataFocus discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilitySavedataFocus> =
            TransparentTypeLayout<UtilitySavedataFocus, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityGameSharingMode(
    public val value: UInt,
) {
    public data object Single : UtilityGameSharingMode(1u)
    public data object Multiple : UtilityGameSharingMode(Single.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityGameSharingMode =
            when (value) {
                UtilityGameSharingMode.Single.value -> UtilityGameSharingMode.Single
                UtilityGameSharingMode.Multiple.value -> UtilityGameSharingMode.Multiple
                else -> throw IllegalArgumentException("Invalid UtilityGameSharingMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityGameSharingMode> =
            TransparentTypeLayout<UtilityGameSharingMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityGameSharingDataType(
    public val value: UInt,
) {
    public data object File : UtilityGameSharingDataType(1u)
    public data object Memory : UtilityGameSharingDataType(File.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityGameSharingDataType =
            when (value) {
                UtilityGameSharingDataType.File.value -> UtilityGameSharingDataType.File
                UtilityGameSharingDataType.Memory.value -> UtilityGameSharingDataType.Memory
                else -> throw IllegalArgumentException("Invalid UtilityGameSharingDataType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityGameSharingDataType> =
            TransparentTypeLayout<UtilityGameSharingDataType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityHtmlViewerInterfaceMode(
    public val value: UInt,
) {
    public data object Full : UtilityHtmlViewerInterfaceMode(0u)
    public data object Limited : UtilityHtmlViewerInterfaceMode(Full.value + 1u)
    public data object None : UtilityHtmlViewerInterfaceMode(Limited.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityHtmlViewerInterfaceMode =
            when (value) {
                UtilityHtmlViewerInterfaceMode.Full.value -> UtilityHtmlViewerInterfaceMode.Full
                UtilityHtmlViewerInterfaceMode.Limited.value -> UtilityHtmlViewerInterfaceMode.Limited
                UtilityHtmlViewerInterfaceMode.None.value -> UtilityHtmlViewerInterfaceMode.None
                else -> throw IllegalArgumentException("Invalid UtilityHtmlViewerInterfaceMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityHtmlViewerInterfaceMode> =
            TransparentTypeLayout<UtilityHtmlViewerInterfaceMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityHtmlViewerCookieMode(
    public val value: UInt,
) {
    public data object Disabled : UtilityHtmlViewerCookieMode(0u)
    public data object Enabled : UtilityHtmlViewerCookieMode(Disabled.value + 1u)
    public data object Confirm : UtilityHtmlViewerCookieMode(Enabled.value + 1u)
    public data object Default : UtilityHtmlViewerCookieMode(Confirm.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityHtmlViewerCookieMode =
            when (value) {
                UtilityHtmlViewerCookieMode.Disabled.value -> UtilityHtmlViewerCookieMode.Disabled
                UtilityHtmlViewerCookieMode.Enabled.value -> UtilityHtmlViewerCookieMode.Enabled
                UtilityHtmlViewerCookieMode.Confirm.value -> UtilityHtmlViewerCookieMode.Confirm
                UtilityHtmlViewerCookieMode.Default.value -> UtilityHtmlViewerCookieMode.Default
                else -> throw IllegalArgumentException("Invalid UtilityHtmlViewerCookieMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityHtmlViewerCookieMode> =
            TransparentTypeLayout<UtilityHtmlViewerCookieMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityHtmlViewerTextSize(
    public val value: UInt,
) {
    public data object Large : UtilityHtmlViewerTextSize(0u)
    public data object Normal : UtilityHtmlViewerTextSize(Large.value + 1u)
    public data object Small : UtilityHtmlViewerTextSize(Normal.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityHtmlViewerTextSize =
            when (value) {
                UtilityHtmlViewerTextSize.Large.value -> UtilityHtmlViewerTextSize.Large
                UtilityHtmlViewerTextSize.Normal.value -> UtilityHtmlViewerTextSize.Normal
                UtilityHtmlViewerTextSize.Small.value -> UtilityHtmlViewerTextSize.Small
                else -> throw IllegalArgumentException("Invalid UtilityHtmlViewerTextSize discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityHtmlViewerTextSize> =
            TransparentTypeLayout<UtilityHtmlViewerTextSize, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityHtmlViewerDisplayMode(
    public val value: UInt,
) {
    public data object Normal : UtilityHtmlViewerDisplayMode(0u)
    public data object Fit : UtilityHtmlViewerDisplayMode(Normal.value + 1u)
    public data object SmartFit : UtilityHtmlViewerDisplayMode(Fit.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityHtmlViewerDisplayMode =
            when (value) {
                UtilityHtmlViewerDisplayMode.Normal.value -> UtilityHtmlViewerDisplayMode.Normal
                UtilityHtmlViewerDisplayMode.Fit.value -> UtilityHtmlViewerDisplayMode.Fit
                UtilityHtmlViewerDisplayMode.SmartFit.value -> UtilityHtmlViewerDisplayMode.SmartFit
                else -> throw IllegalArgumentException("Invalid UtilityHtmlViewerDisplayMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityHtmlViewerDisplayMode> =
            TransparentTypeLayout<UtilityHtmlViewerDisplayMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityHtmlViewerConnectMode(
    public val value: UInt,
) {
    public data object Last : UtilityHtmlViewerConnectMode(0u)
    public data object ManualOnce : UtilityHtmlViewerConnectMode(Last.value + 1u)
    public data object ManualAll : UtilityHtmlViewerConnectMode(ManualOnce.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityHtmlViewerConnectMode =
            when (value) {
                UtilityHtmlViewerConnectMode.Last.value -> UtilityHtmlViewerConnectMode.Last
                UtilityHtmlViewerConnectMode.ManualOnce.value -> UtilityHtmlViewerConnectMode.ManualOnce
                UtilityHtmlViewerConnectMode.ManualAll.value -> UtilityHtmlViewerConnectMode.ManualAll
                else -> throw IllegalArgumentException("Invalid UtilityHtmlViewerConnectMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityHtmlViewerConnectMode> =
            TransparentTypeLayout<UtilityHtmlViewerConnectMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class UtilityHtmlViewerDisconnectMode(
    public val value: UInt,
) {
    public data object Enable : UtilityHtmlViewerDisconnectMode(0u)
    public data object Disable : UtilityHtmlViewerDisconnectMode(Enable.value + 1u)
    public data object Confirm : UtilityHtmlViewerDisconnectMode(Disable.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): UtilityHtmlViewerDisconnectMode =
            when (value) {
                UtilityHtmlViewerDisconnectMode.Enable.value -> UtilityHtmlViewerDisconnectMode.Enable
                UtilityHtmlViewerDisconnectMode.Disable.value -> UtilityHtmlViewerDisconnectMode.Disable
                UtilityHtmlViewerDisconnectMode.Confirm.value -> UtilityHtmlViewerDisconnectMode.Confirm
                else -> throw IllegalArgumentException("Invalid UtilityHtmlViewerDisconnectMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<UtilityHtmlViewerDisconnectMode> =
            TransparentTypeLayout<UtilityHtmlViewerDisconnectMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ScePspnetAdhocPtpState(
    public val value: UInt,
) {
    public data object Closed : ScePspnetAdhocPtpState(0u)
    public data object Listen : ScePspnetAdhocPtpState(Closed.value + 1u)
    public data object SynSent : ScePspnetAdhocPtpState(Listen.value + 1u)
    public data object SynReceived : ScePspnetAdhocPtpState(SynSent.value + 1u)
    public data object Established : ScePspnetAdhocPtpState(SynReceived.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ScePspnetAdhocPtpState =
            when (value) {
                ScePspnetAdhocPtpState.Closed.value -> ScePspnetAdhocPtpState.Closed
                ScePspnetAdhocPtpState.Listen.value -> ScePspnetAdhocPtpState.Listen
                ScePspnetAdhocPtpState.SynSent.value -> ScePspnetAdhocPtpState.SynSent
                ScePspnetAdhocPtpState.SynReceived.value -> ScePspnetAdhocPtpState.SynReceived
                ScePspnetAdhocPtpState.Established.value -> ScePspnetAdhocPtpState.Established
                else -> throw IllegalArgumentException("Invalid ScePspnetAdhocPtpState discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ScePspnetAdhocPtpState> =
            TransparentTypeLayout<ScePspnetAdhocPtpState, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class AdhocMatchingMode(
    public val value: UInt,
) {
    public data object Host : AdhocMatchingMode(1u)
    public data object Client : AdhocMatchingMode(Host.value + 1u)
    public data object Ptp : AdhocMatchingMode(Client.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): AdhocMatchingMode =
            when (value) {
                AdhocMatchingMode.Host.value -> AdhocMatchingMode.Host
                AdhocMatchingMode.Client.value -> AdhocMatchingMode.Client
                AdhocMatchingMode.Ptp.value -> AdhocMatchingMode.Ptp
                else -> throw IllegalArgumentException("Invalid AdhocMatchingMode discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<AdhocMatchingMode> =
            TransparentTypeLayout<AdhocMatchingMode, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ApctlState(
    public val value: UInt,
) {
    public data object Disconnected : ApctlState(0u)
    public data object Scanning : ApctlState(Disconnected.value + 1u)
    public data object Joining : ApctlState(Scanning.value + 1u)
    public data object GettingIp : ApctlState(Joining.value + 1u)
    public data object GotIp : ApctlState(GettingIp.value + 1u)
    public data object EapAuth : ApctlState(GotIp.value + 1u)
    public data object KeyExchange : ApctlState(EapAuth.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ApctlState =
            when (value) {
                ApctlState.Disconnected.value -> ApctlState.Disconnected
                ApctlState.Scanning.value -> ApctlState.Scanning
                ApctlState.Joining.value -> ApctlState.Joining
                ApctlState.GettingIp.value -> ApctlState.GettingIp
                ApctlState.GotIp.value -> ApctlState.GotIp
                ApctlState.EapAuth.value -> ApctlState.EapAuth
                ApctlState.KeyExchange.value -> ApctlState.KeyExchange
                else -> throw IllegalArgumentException("Invalid ApctlState discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ApctlState> =
            TransparentTypeLayout<ApctlState, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ApctlEvent(
    public val value: UInt,
) {
    public data object ConnectRequest : ApctlEvent(0u)
    public data object ScanRequest : ApctlEvent(ConnectRequest.value + 1u)
    public data object ScanComplete : ApctlEvent(ScanRequest.value + 1u)
    public data object Established : ApctlEvent(ScanComplete.value + 1u)
    public data object GetIp : ApctlEvent(Established.value + 1u)
    public data object DisconnectRequest : ApctlEvent(GetIp.value + 1u)
    public data object Error : ApctlEvent(DisconnectRequest.value + 1u)
    public data object Info : ApctlEvent(Error.value + 1u)
    public data object EapAuth : ApctlEvent(Info.value + 1u)
    public data object KeyExchange : ApctlEvent(EapAuth.value + 1u)
    public data object Reconnect : ApctlEvent(KeyExchange.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ApctlEvent =
            when (value) {
                ApctlEvent.ConnectRequest.value -> ApctlEvent.ConnectRequest
                ApctlEvent.ScanRequest.value -> ApctlEvent.ScanRequest
                ApctlEvent.ScanComplete.value -> ApctlEvent.ScanComplete
                ApctlEvent.Established.value -> ApctlEvent.Established
                ApctlEvent.GetIp.value -> ApctlEvent.GetIp
                ApctlEvent.DisconnectRequest.value -> ApctlEvent.DisconnectRequest
                ApctlEvent.Error.value -> ApctlEvent.Error
                ApctlEvent.Info.value -> ApctlEvent.Info
                ApctlEvent.EapAuth.value -> ApctlEvent.EapAuth
                ApctlEvent.KeyExchange.value -> ApctlEvent.KeyExchange
                ApctlEvent.Reconnect.value -> ApctlEvent.Reconnect
                else -> throw IllegalArgumentException("Invalid ApctlEvent discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ApctlEvent> =
            TransparentTypeLayout<ApctlEvent, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ApctlInfo(
    public val value: UInt,
) {
    public data object ProfileName : ApctlInfo(0u)
    public data object Bssid : ApctlInfo(ProfileName.value + 1u)
    public data object Ssid : ApctlInfo(Bssid.value + 1u)
    public data object SsidLength : ApctlInfo(Ssid.value + 1u)
    public data object SecurityType : ApctlInfo(SsidLength.value + 1u)
    public data object Strength : ApctlInfo(SecurityType.value + 1u)
    public data object Channel : ApctlInfo(Strength.value + 1u)
    public data object PowerSave : ApctlInfo(Channel.value + 1u)
    public data object Ip : ApctlInfo(PowerSave.value + 1u)
    public data object SubnetMask : ApctlInfo(Ip.value + 1u)
    public data object Gateway : ApctlInfo(SubnetMask.value + 1u)
    public data object PrimaryDns : ApctlInfo(Gateway.value + 1u)
    public data object SecondaryDns : ApctlInfo(PrimaryDns.value + 1u)
    public data object UseProxy : ApctlInfo(SecondaryDns.value + 1u)
    public data object ProxyUrl : ApctlInfo(UseProxy.value + 1u)
    public data object ProxyPort : ApctlInfo(ProxyUrl.value + 1u)
    public data object EapType : ApctlInfo(ProxyPort.value + 1u)
    public data object StartBrowser : ApctlInfo(EapType.value + 1u)
    public data object Wifisp : ApctlInfo(StartBrowser.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ApctlInfo =
            when (value) {
                ApctlInfo.ProfileName.value -> ApctlInfo.ProfileName
                ApctlInfo.Bssid.value -> ApctlInfo.Bssid
                ApctlInfo.Ssid.value -> ApctlInfo.Ssid
                ApctlInfo.SsidLength.value -> ApctlInfo.SsidLength
                ApctlInfo.SecurityType.value -> ApctlInfo.SecurityType
                ApctlInfo.Strength.value -> ApctlInfo.Strength
                ApctlInfo.Channel.value -> ApctlInfo.Channel
                ApctlInfo.PowerSave.value -> ApctlInfo.PowerSave
                ApctlInfo.Ip.value -> ApctlInfo.Ip
                ApctlInfo.SubnetMask.value -> ApctlInfo.SubnetMask
                ApctlInfo.Gateway.value -> ApctlInfo.Gateway
                ApctlInfo.PrimaryDns.value -> ApctlInfo.PrimaryDns
                ApctlInfo.SecondaryDns.value -> ApctlInfo.SecondaryDns
                ApctlInfo.UseProxy.value -> ApctlInfo.UseProxy
                ApctlInfo.ProxyUrl.value -> ApctlInfo.ProxyUrl
                ApctlInfo.ProxyPort.value -> ApctlInfo.ProxyPort
                ApctlInfo.EapType.value -> ApctlInfo.EapType
                ApctlInfo.StartBrowser.value -> ApctlInfo.StartBrowser
                ApctlInfo.Wifisp.value -> ApctlInfo.Wifisp
                else -> throw IllegalArgumentException("Invalid ApctlInfo discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ApctlInfo> =
            TransparentTypeLayout<ApctlInfo, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class ApctlInfoSecurityType(
    public val value: UInt,
) {
    public data object None : ApctlInfoSecurityType(0u)
    public data object Wep : ApctlInfoSecurityType(None.value + 1u)
    public data object Wpa : ApctlInfoSecurityType(Wep.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): ApctlInfoSecurityType =
            when (value) {
                ApctlInfoSecurityType.None.value -> ApctlInfoSecurityType.None
                ApctlInfoSecurityType.Wep.value -> ApctlInfoSecurityType.Wep
                ApctlInfoSecurityType.Wpa.value -> ApctlInfoSecurityType.Wpa
                else -> throw IllegalArgumentException("Invalid ApctlInfoSecurityType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<ApctlInfoSecurityType> =
            TransparentTypeLayout<ApctlInfoSecurityType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class HttpMethod(
    public val value: UInt,
) {
    public data object Get : HttpMethod(0u)
    public data object Post : HttpMethod(Get.value + 1u)
    public data object Head : HttpMethod(Post.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): HttpMethod =
            when (value) {
                HttpMethod.Get.value -> HttpMethod.Get
                HttpMethod.Post.value -> HttpMethod.Post
                HttpMethod.Head.value -> HttpMethod.Head
                else -> throw IllegalArgumentException("Invalid HttpMethod discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<HttpMethod> =
            TransparentTypeLayout<HttpMethod, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public sealed class HttpAuthType(
    public val value: UInt,
) {
    public data object Basic : HttpAuthType(0u)
    public data object Digest : HttpAuthType(Basic.value + 1u)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public fun toIsize(): Isize = value.toIsize()

    public fun toUsize(): Usize = value.toUsize()

    public companion object {
        public fun fromValue(value: UInt): HttpAuthType =
            when (value) {
                HttpAuthType.Basic.value -> HttpAuthType.Basic
                HttpAuthType.Digest.value -> HttpAuthType.Digest
                else -> throw IllegalArgumentException("Invalid HttpAuthType discriminant: " + value)
            }

        public fun typeLayout(): TypeLayout<HttpAuthType> =
            TransparentTypeLayout<HttpAuthType, UInt>(PrimitiveLayouts.U32, ::fromValue, { it.value })
    }
}

public open class SceUid internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32,
) {
    public var field0: Int
        get() = value
        set(v) {
            value = v
        }

    public var value: Int
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(value: Int, fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<SceUid> = TransparentTypeLayout(fieldLayout, { ptr, layout -> SceUid(ptr, layout) }, { it.value })

    public open fun clone(): SceUid = SceUid(value, fieldLayout)

    public companion object {
        public operator fun invoke(value: Int, fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32): SceUid = SceUid(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32): SceUid = SceUid(fieldStorage, fieldLayout)

        public fun typeLayout(fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32): TypeLayout<SceUid> = TransparentTypeLayout(fieldLayout, { ptr, layout -> SceUid(ptr, layout) }, { it.value })
    }
}

public open class SceMpeg internal constructor(
    valueCtorArg: MutPtr,
) {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): SceMpeg = SceMpeg(value)

    override fun toString(): String = "SceMpeg($value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceMpeg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceMpeg",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 8L),
                        ),
                    repr = ReprKind.TRANSPARENT,
                ),
                { addr ->
                    SceMpeg(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceMpeg> = TYPE_LAYOUT

        public operator fun invoke(
            value: MutPtr,
        ): SceMpeg =
            SceMpeg(
                valueCtorArg = value,
            )
    }
}

public open class SceMpegStream internal constructor(
    valueCtorArg: MutPtr,
) {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): SceMpegStream = SceMpegStream(value)

    override fun toString(): String = "SceMpegStream($value)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceMpegStream> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceMpegStream",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 8L),
                        ),
                    repr = ReprKind.TRANSPARENT,
                ),
                { addr ->
                    SceMpegStream(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceMpegStream> = TYPE_LAYOUT

        public operator fun invoke(
            value: MutPtr,
        ): SceMpegStream =
            SceMpegStream(
                valueCtorArg = value,
            )
    }
}

public open class Mp3Handle internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32,
) {
    public var field0: Int
        get() = value
        set(v) {
            value = v
        }

    public var value: Int
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(value: Int, fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<Mp3Handle> = TransparentTypeLayout(fieldLayout, { ptr, layout -> Mp3Handle(ptr, layout) }, { it.value })

    public open fun clone(): Mp3Handle = Mp3Handle(value, fieldLayout)

    public companion object {
        public operator fun invoke(value: Int, fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32): Mp3Handle = Mp3Handle(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32): Mp3Handle = Mp3Handle(fieldStorage, fieldLayout)

        public fun typeLayout(fieldLayout: TypeLayout<Int> = PrimitiveLayouts.I32): TypeLayout<Mp3Handle> = TransparentTypeLayout(fieldLayout, { ptr, layout -> Mp3Handle(ptr, layout) }, { it.value })
    }
}

public open class RegHandle internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UInt> = PrimitiveLayouts.U32,
) {
    public var field0: UInt
        get() = value
        set(v) {
            value = v
        }

    public var value: UInt
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(value: UInt, fieldLayout: TypeLayout<UInt> = PrimitiveLayouts.U32) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<RegHandle> = TransparentTypeLayout(fieldLayout, { ptr, layout -> RegHandle(ptr, layout) }, { it.value })

    public open fun clone(): RegHandle = RegHandle(value, fieldLayout)

    public companion object {
        public operator fun invoke(value: UInt, fieldLayout: TypeLayout<UInt> = PrimitiveLayouts.U32): RegHandle = RegHandle(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UInt> = PrimitiveLayouts.U32): RegHandle = RegHandle(fieldStorage, fieldLayout)

        public fun typeLayout(fieldLayout: TypeLayout<UInt> = PrimitiveLayouts.U32): TypeLayout<RegHandle> = TransparentTypeLayout(fieldLayout, { ptr, layout -> RegHandle(ptr, layout) }, { it.value })
    }
}

public open class Sockaddr(
    public var saLen: UByte,
    public var saFamily: UByte,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData.copyOf())

    override fun toString(): String = "sockaddr { sa_len: $saLen, sa_family: $saFamily, sa_data: ${saData.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saLen", 1L, 1L),
                            FieldSpec("saFamily", 1L, 1L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class InAddr(
    public var sAddr: UInt,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "in_addr { s_addr: $sAddr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InAddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InAddr",
                    fields =
                        listOf(
                            FieldSpec("sAddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InAddr(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.sAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr> = TYPE_LAYOUT
    }
}

public open class AudioInputParams(
    public var unknown1: Int,
    public var gain: Int,
    public var unknown2: Int,
    public var unknown3: Int,
    public var unknown4: Int,
    public var unknown5: Int,
) {
    public open fun clone(): AudioInputParams = AudioInputParams(unknown1, gain, unknown2, unknown3, unknown4, unknown5)

    override fun toString(): String = "AudioInputParams { unknown1: $unknown1, gain: $gain, unknown2: $unknown2, unknown3: $unknown3, unknown4: $unknown4, unknown5: $unknown5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AudioInputParams> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AudioInputParams",
                    fields =
                        listOf(
                            FieldSpec("unknown1", 4L, 4L),
                            FieldSpec("gain", 4L, 4L),
                            FieldSpec("unknown2", 4L, 4L),
                            FieldSpec("unknown3", 4L, 4L),
                            FieldSpec("unknown4", 4L, 4L),
                            FieldSpec("unknown5", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AudioInputParams(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.unknown1)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.gain)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.unknown2)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.unknown3)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.unknown4)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.unknown5)
                },
            )

        public fun typeLayout(): StructTypeLayout<AudioInputParams> = TYPE_LAYOUT
    }
}

public open class Atrac3BufferInfo internal constructor(
    pucWritePositionFirstBufCtorArg: MutPtr,
    public var uiWritableByteFirstBuf: UInt,
    public var uiMinWriteByteFirstBuf: UInt,
    public var uiReadPositionFirstBuf: UInt,
    pucWritePositionSecondBufCtorArg: MutPtr,
    public var uiWritableByteSecondBuf: UInt,
    public var uiMinWriteByteSecondBuf: UInt,
    public var uiReadPositionSecondBuf: UInt,
) {
    public var pucWritePositionFirstBuf: MutPtr = pucWritePositionFirstBufCtorArg
        internal set

    public var pucWritePositionSecondBuf: MutPtr = pucWritePositionSecondBufCtorArg
        internal set

    public open fun clone(): Atrac3BufferInfo = Atrac3BufferInfo(pucWritePositionFirstBuf, uiWritableByteFirstBuf, uiMinWriteByteFirstBuf, uiReadPositionFirstBuf, pucWritePositionSecondBuf, uiWritableByteSecondBuf, uiMinWriteByteSecondBuf, uiReadPositionSecondBuf)

    override fun toString(): String = "Atrac3BufferInfo { puc_write_position_first_buf: $pucWritePositionFirstBuf, ui_writable_byte_first_buf: $uiWritableByteFirstBuf, ui_min_write_byte_first_buf: $uiMinWriteByteFirstBuf, ui_read_position_first_buf: $uiReadPositionFirstBuf, puc_write_position_second_buf: $pucWritePositionSecondBuf, ui_writable_byte_second_buf: $uiWritableByteSecondBuf, ui_min_write_byte_second_buf: $uiMinWriteByteSecondBuf, ui_read_position_second_buf: $uiReadPositionSecondBuf }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Atrac3BufferInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Atrac3BufferInfo",
                    fields =
                        listOf(
                            FieldSpec("pucWritePositionFirstBuf", 8L, 8L),
                            FieldSpec("uiWritableByteFirstBuf", 4L, 4L),
                            FieldSpec("uiMinWriteByteFirstBuf", 4L, 4L),
                            FieldSpec("uiReadPositionFirstBuf", 4L, 4L),
                            FieldSpec("pucWritePositionSecondBuf", 8L, 8L),
                            FieldSpec("uiWritableByteSecondBuf", 4L, 4L),
                            FieldSpec("uiMinWriteByteSecondBuf", 4L, 4L),
                            FieldSpec("uiReadPositionSecondBuf", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Atrac3BufferInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pucWritePositionFirstBuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uiWritableByteFirstBuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.uiMinWriteByteFirstBuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.uiReadPositionFirstBuf)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.pucWritePositionSecondBuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.uiWritableByteSecondBuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.uiMinWriteByteSecondBuf)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.uiReadPositionSecondBuf)
                },
            )

        public fun typeLayout(): StructTypeLayout<Atrac3BufferInfo> = TYPE_LAYOUT

        public operator fun invoke(
            pucWritePositionFirstBuf: MutPtr,
            uiWritableByteFirstBuf: UInt,
            uiMinWriteByteFirstBuf: UInt,
            uiReadPositionFirstBuf: UInt,
            pucWritePositionSecondBuf: MutPtr,
            uiWritableByteSecondBuf: UInt,
            uiMinWriteByteSecondBuf: UInt,
            uiReadPositionSecondBuf: UInt,
        ): Atrac3BufferInfo =
            Atrac3BufferInfo(
                pucWritePositionFirstBufCtorArg = pucWritePositionFirstBuf,
                uiWritableByteFirstBuf = uiWritableByteFirstBuf,
                uiMinWriteByteFirstBuf = uiMinWriteByteFirstBuf,
                uiReadPositionFirstBuf = uiReadPositionFirstBuf,
                pucWritePositionSecondBufCtorArg = pucWritePositionSecondBuf,
                uiWritableByteSecondBuf = uiWritableByteSecondBuf,
                uiMinWriteByteSecondBuf = uiMinWriteByteSecondBuf,
                uiReadPositionSecondBuf = uiReadPositionSecondBuf,
            )
    }
}

public open class SceCtrlData(
    public var timestamp: UInt,
    public var buttons: Int,
    public var lx: UByte,
    public var ly: UByte,
    public var rsrv: UByteArray,
) {
    public open fun clone(): SceCtrlData = SceCtrlData(timestamp, buttons, lx, ly, rsrv.copyOf())

    override fun toString(): String = "SceCtrlData { timestamp: $timestamp, buttons: $buttons, lx: $lx, ly: $ly, rsrv: ${rsrv.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceCtrlData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceCtrlData",
                    fields =
                        listOf(
                            FieldSpec("timestamp", 4L, 4L),
                            FieldSpec("buttons", 4L, 4L),
                            FieldSpec("lx", 1L, 1L),
                            FieldSpec("ly", 1L, 1L),
                            FieldSpec("rsrv", 6L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceCtrlData(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + 9L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.timestamp)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.buttons)
                    (PrimitiveLayouts.U8).writeNative(addr + 8L, value.lx)
                    (PrimitiveLayouts.U8).writeNative(addr + 9L, value.ly)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 10L, value.rsrv)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceCtrlData> = TYPE_LAYOUT
    }
}

public open class SceCtrlLatch(
    public var uiMake: UInt,
    public var uiBreak: UInt,
    public var uiPress: UInt,
    public var uiRelease: UInt,
) {
    public open fun clone(): SceCtrlLatch = SceCtrlLatch(uiMake, uiBreak, uiPress, uiRelease)

    override fun toString(): String = "SceCtrlLatch { ui_make: $uiMake, ui_break: $uiBreak, ui_press: $uiPress, ui_release: $uiRelease }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceCtrlLatch> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceCtrlLatch",
                    fields =
                        listOf(
                            FieldSpec("uiMake", 4L, 4L),
                            FieldSpec("uiBreak", 4L, 4L),
                            FieldSpec("uiPress", 4L, 4L),
                            FieldSpec("uiRelease", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceCtrlLatch(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.uiMake)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uiBreak)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uiPress)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.uiRelease)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceCtrlLatch> = TYPE_LAYOUT
    }
}

public open class GeStack(
    public var stack: UIntArray,
) {
    public open fun clone(): GeStack = GeStack(stack.copyOf())

    override fun toString(): String = "GeStack { stack: ${stack.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GeStack> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GeStack",
                    fields =
                        listOf(
                            FieldSpec("stack", 32L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GeStack(
                        (PrimitiveArrayLayouts.uIntArray(8)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(8)).writeNative(addr, value.stack)
                },
            )

        public fun typeLayout(): StructTypeLayout<GeStack> = TYPE_LAYOUT
    }
}

public open class GeCallbackData internal constructor(
    public var signalFunc: CFnPtr?,
    signalArgCtorArg: MutPtr,
    public var finishFunc: CFnPtr?,
    finishArgCtorArg: MutPtr,
) {
    public var signalArg: MutPtr = signalArgCtorArg
        internal set

    public var finishArg: MutPtr = finishArgCtorArg
        internal set

    public open fun clone(): GeCallbackData = GeCallbackData(signalFunc, signalArg, finishFunc, finishArg)

    override fun toString(): String = "GeCallbackData { signal_func: ${signalFunc?.let { "Some($it)" } ?: "None"}, signal_arg: $signalArg, finish_func: ${finishFunc?.let { "Some($it)" } ?: "None"}, finish_arg: $finishArg }"

    public companion object {
        public operator fun invoke(
            signalFunc: CFnPtr?,
            signalArg: MutPtr,
            finishFunc: CFnPtr?,
            finishArg: MutPtr,
        ): GeCallbackData =
            GeCallbackData(
                signalFunc = signalFunc,
                signalArgCtorArg = signalArg,
                finishFunc = finishFunc,
                finishArgCtorArg = finishArg,
            )
    }
}

public open class GeListArgs internal constructor(
    public var size: UInt,
    contextCtorArg: MutPtr,
    public var numStacks: UInt,
    stacksCtorArg: MutPtr,
) {
    public var context: MutPtr = contextCtorArg
        internal set

    public var stacks: MutPtr = stacksCtorArg
        internal set

    public open fun clone(): GeListArgs = GeListArgs(size, context, numStacks, stacks)

    override fun toString(): String = "GeListArgs { size: $size, context: $context, num_stacks: $numStacks, stacks: $stacks }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GeListArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GeListArgs",
                    fields =
                        listOf(
                            FieldSpec("size", 4L, 4L),
                            FieldSpec("context", 8L, 8L),
                            FieldSpec("numStacks", 4L, 4L),
                            FieldSpec("stacks", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GeListArgs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.size)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.context)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.numStacks)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.stacks)
                },
            )

        public fun typeLayout(): StructTypeLayout<GeListArgs> = TYPE_LAYOUT

        public operator fun invoke(
            size: UInt,
            context: MutPtr,
            numStacks: UInt,
            stacks: MutPtr,
        ): GeListArgs =
            GeListArgs(
                size = size,
                contextCtorArg = context,
                numStacks = numStacks,
                stacksCtorArg = stacks,
            )
    }
}

public open class GeBreakParam(
    public var buf: UIntArray,
) {
    public open fun clone(): GeBreakParam = GeBreakParam(buf.copyOf())

    override fun toString(): String = "GeBreakParam { buf: ${buf.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GeBreakParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GeBreakParam",
                    fields =
                        listOf(
                            FieldSpec("buf", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GeBreakParam(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.buf)
                },
            )

        public fun typeLayout(): StructTypeLayout<GeBreakParam> = TYPE_LAYOUT
    }
}

public open class SceKernelLoadExecParam internal constructor(
    public var size: Usize,
    public var args: Usize,
    argpCtorArg: MutPtr,
    keyCtorArg: ConstPtr,
) {
    public var argp: MutPtr = argpCtorArg
        internal set

    public var key: ConstPtr = keyCtorArg
        internal set

    public open fun clone(): SceKernelLoadExecParam = SceKernelLoadExecParam(size, args, argp, key)

    override fun toString(): String = "SceKernelLoadExecParam { size: $size, args: $args, argp: $argp, key: $key }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelLoadExecParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelLoadExecParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("args", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("argp", 8L, 8L),
                            FieldSpec("key", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelLoadExecParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("args")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("argp")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("args"), value.args)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("argp"), value.argp)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("key"), value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelLoadExecParam> = TYPE_LAYOUT

        public operator fun invoke(
            size: Usize,
            args: Usize,
            argp: MutPtr,
            key: ConstPtr,
        ): SceKernelLoadExecParam =
            SceKernelLoadExecParam(
                size = size,
                args = args,
                argpCtorArg = argp,
                keyCtorArg = key,
            )
    }
}

public open class Timeval(
    public var tvSec: Int,
    public var tvUsec: Int,
) {
    public open fun clone(): Timeval = Timeval(tvSec, tvUsec)

    override fun toString(): String = "timeval { tv_sec: $tvSec, tv_usec: $tvUsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 4L, 4L),
                            FieldSpec("tvUsec", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval> = TYPE_LAYOUT
    }
}

public open class Timezone(
    public var tzMinutesWest: Int,
    public var tzDstTime: Int,
) {
    public open fun clone(): Timezone = Timezone(tzMinutesWest, tzDstTime)

    override fun toString(): String = "timezone { tz_minutes_west: $tzMinutesWest, tz_dst_time: $tzDstTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timezone> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timezone",
                    fields =
                        listOf(
                            FieldSpec("tzMinutesWest", 4L, 4L),
                            FieldSpec("tzDstTime", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timezone(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tzMinutesWest)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tzDstTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timezone> = TYPE_LAYOUT
    }
}

public open class IntrHandlerOptionParam(
    public var size: Int,
    public var entry: UInt,
    public var common: UInt,
    public var gp: UInt,
    public var intrCode: UShort,
    public var subCount: UShort,
    public var intrLevel: UShort,
    public var enabled: UShort,
    public var calls: UInt,
    public var field1c: UInt,
    public var totalClockLo: UInt,
    public var totalClockHi: UInt,
    public var minClockLo: UInt,
    public var minClockHi: UInt,
    public var maxClockLo: UInt,
    public var maxClockHi: UInt,
) {
    public open fun clone(): IntrHandlerOptionParam = IntrHandlerOptionParam(size, entry, common, gp, intrCode, subCount, intrLevel, enabled, calls, field1c, totalClockLo, totalClockHi, minClockLo, minClockHi, maxClockLo, maxClockHi)

    override fun toString(): String = "IntrHandlerOptionParam { size: $size, entry: $entry, common: $common, gp: $gp, intr_code: $intrCode, sub_count: $subCount, intr_level: $intrLevel, enabled: $enabled, calls: $calls, field_1c: $field1c, total_clock_lo: $totalClockLo, total_clock_hi: $totalClockHi, min_clock_lo: $minClockLo, min_clock_hi: $minClockHi, max_clock_lo: $maxClockLo, max_clock_hi: $maxClockHi }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IntrHandlerOptionParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IntrHandlerOptionParam",
                    fields =
                        listOf(
                            FieldSpec("size", 4L, 4L),
                            FieldSpec("entry", 4L, 4L),
                            FieldSpec("common", 4L, 4L),
                            FieldSpec("gp", 4L, 4L),
                            FieldSpec("intrCode", 2L, 2L),
                            FieldSpec("subCount", 2L, 2L),
                            FieldSpec("intrLevel", 2L, 2L),
                            FieldSpec("enabled", 2L, 2L),
                            FieldSpec("calls", 4L, 4L),
                            FieldSpec("field1c", 4L, 4L),
                            FieldSpec("totalClockLo", 4L, 4L),
                            FieldSpec("totalClockHi", 4L, 4L),
                            FieldSpec("minClockLo", 4L, 4L),
                            FieldSpec("minClockHi", 4L, 4L),
                            FieldSpec("maxClockLo", 4L, 4L),
                            FieldSpec("maxClockHi", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IntrHandlerOptionParam(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.entry)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.common)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gp)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.intrCode)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.subCount)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.intrLevel)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.enabled)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.calls)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.field1c)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.totalClockLo)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.totalClockHi)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.minClockLo)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.minClockHi)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.maxClockLo)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.maxClockHi)
                },
            )

        public fun typeLayout(): StructTypeLayout<IntrHandlerOptionParam> = TYPE_LAYOUT
    }
}

public open class SceKernelLMOption(
    public var size: Usize,
    public var mPidText: SceUid,
    public var mPidData: SceUid,
    public var flags: UInt,
    public var position: UByte,
    public var access: UByte,
    public var cReserved: UByteArray,
) {
    public open fun clone(): SceKernelLMOption = SceKernelLMOption(size, mPidText, mPidData, flags, position, access, cReserved.copyOf())

    override fun toString(): String = "SceKernelLMOption { size: $size, m_pid_text: $mPidText, m_pid_data: $mPidData, flags: $flags, position: $position, access: $access, c_reserved: ${cReserved.asList()} }"

    public companion object
}

public open class SceKernelSMOption(
    public var size: Usize,
    public var mPidStack: SceUid,
    public var stackSize: Usize,
    public var priority: Int,
    public var attribute: UInt,
) {
    public open fun clone(): SceKernelSMOption = SceKernelSMOption(size, mPidStack, stackSize, priority, attribute)

    override fun toString(): String = "SceKernelSMOption { size: $size, m_pid_stack: $mPidStack, stack_size: $stackSize, priority: $priority, attribute: $attribute }"

    public companion object
}

public open class SceKernelModuleInfo(
    public var size: Usize,
    public var nSegment: UByte,
    public var reserved: UByteArray,
    public var segmentAddr: IntArray,
    public var segmentSize: IntArray,
    public var entryAddr: UInt,
    public var gpValue: UInt,
    public var textAddr: UInt,
    public var textSize: UInt,
    public var dataSize: UInt,
    public var bssSize: UInt,
    public var attribute: UShort,
    public var version: UByteArray,
    public var name: UByteArray,
) {
    public open fun clone(): SceKernelModuleInfo = SceKernelModuleInfo(size, nSegment, reserved.copyOf(), segmentAddr.copyOf(), segmentSize.copyOf(), entryAddr, gpValue, textAddr, textSize, dataSize, bssSize, attribute, version.copyOf(), name.copyOf())

    override fun toString(): String = "SceKernelModuleInfo { size: $size, n_segment: $nSegment, reserved: ${reserved.asList()}, segment_addr: ${segmentAddr.asList()}, segment_size: ${segmentSize.asList()}, entry_addr: $entryAddr, gp_value: $gpValue, text_addr: $textAddr, text_size: $textSize, data_size: $dataSize, bss_size: $bssSize, attribute: $attribute, version: ${version.asList()}, name: ${name.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelModuleInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelModuleInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("nSegment", 1L, 1L),
                            FieldSpec("reserved", 3L, 1L),
                            FieldSpec("segmentAddr", 16L, 4L),
                            FieldSpec("segmentSize", 16L, 4L),
                            FieldSpec("entryAddr", 4L, 4L),
                            FieldSpec("gpValue", 4L, 4L),
                            FieldSpec("textAddr", 4L, 4L),
                            FieldSpec("textSize", 4L, 4L),
                            FieldSpec("dataSize", 4L, 4L),
                            FieldSpec("bssSize", 4L, 4L),
                            FieldSpec("attribute", 2L, 2L),
                            FieldSpec("version", 2L, 1L),
                            FieldSpec("name", 28L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelModuleInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nSegment")),
                        (PrimitiveArrayLayouts.uByteArray(3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("segmentAddr")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("segmentSize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("entryAddr")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gpValue")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textAddr")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textSize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dataSize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssSize")),
                        (PrimitiveLayouts.U16).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attribute")),
                        (PrimitiveArrayLayouts.uByteArray(2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version")),
                        (PrimitiveArrayLayouts.uByteArray(28)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("nSegment"), value.nSegment)
                    (PrimitiveArrayLayouts.uByteArray(3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("segmentAddr"), value.segmentAddr)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("segmentSize"), value.segmentSize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("entryAddr"), value.entryAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gpValue"), value.gpValue)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textAddr"), value.textAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textSize"), value.textSize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dataSize"), value.dataSize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bssSize"), value.bssSize)
                    (PrimitiveLayouts.U16).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attribute"), value.attribute)
                    (PrimitiveArrayLayouts.uByteArray(2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("version"), value.version)
                    (PrimitiveArrayLayouts.uByteArray(28)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelModuleInfo> = TYPE_LAYOUT
    }
}

public open class DebugProfilerRegs(
    public var enable: UInt,
    public var systemck: UInt,
    public var cpuck: UInt,
    public var internal: UInt,
    public var memory: UInt,
    public var copz: UInt,
    public var vfpu: UInt,
    public var sleep: UInt,
    public var busAccess: UInt,
    public var uncachedLoad: UInt,
    public var uncachedStore: UInt,
    public var cachedLoad: UInt,
    public var cachedStore: UInt,
    public var iMiss: UInt,
    public var dMiss: UInt,
    public var dWriteback: UInt,
    public var cop0Inst: UInt,
    public var fpuInst: UInt,
    public var vfpuInst: UInt,
    public var localBus: UInt,
) {
    public open fun clone(): DebugProfilerRegs = DebugProfilerRegs(enable, systemck, cpuck, internal, memory, copz, vfpu, sleep, busAccess, uncachedLoad, uncachedStore, cachedLoad, cachedStore, iMiss, dMiss, dWriteback, cop0Inst, fpuInst, vfpuInst, localBus)

    override fun toString(): String = "DebugProfilerRegs { enable: $enable, systemck: $systemck, cpuck: $cpuck, internal: $internal, memory: $memory, copz: $copz, vfpu: $vfpu, sleep: $sleep, bus_access: $busAccess, uncached_load: $uncachedLoad, uncached_store: $uncachedStore, cached_load: $cachedLoad, cached_store: $cachedStore, i_miss: $iMiss, d_miss: $dMiss, d_writeback: $dWriteback, cop0_inst: $cop0Inst, fpu_inst: $fpuInst, vfpu_inst: $vfpuInst, local_bus: $localBus }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DebugProfilerRegs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DebugProfilerRegs",
                    fields =
                        listOf(
                            FieldSpec("enable", 4L, 4L),
                            FieldSpec("systemck", 4L, 4L),
                            FieldSpec("cpuck", 4L, 4L),
                            FieldSpec("internal", 4L, 4L),
                            FieldSpec("memory", 4L, 4L),
                            FieldSpec("copz", 4L, 4L),
                            FieldSpec("vfpu", 4L, 4L),
                            FieldSpec("sleep", 4L, 4L),
                            FieldSpec("busAccess", 4L, 4L),
                            FieldSpec("uncachedLoad", 4L, 4L),
                            FieldSpec("uncachedStore", 4L, 4L),
                            FieldSpec("cachedLoad", 4L, 4L),
                            FieldSpec("cachedStore", 4L, 4L),
                            FieldSpec("iMiss", 4L, 4L),
                            FieldSpec("dMiss", 4L, 4L),
                            FieldSpec("dWriteback", 4L, 4L),
                            FieldSpec("cop0Inst", 4L, 4L),
                            FieldSpec("fpuInst", 4L, 4L),
                            FieldSpec("vfpuInst", 4L, 4L),
                            FieldSpec("localBus", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DebugProfilerRegs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                        (PrimitiveLayouts.U32).readNative(addr + 56L),
                        (PrimitiveLayouts.U32).readNative(addr + 60L),
                        (PrimitiveLayouts.U32).readNative(addr + 64L),
                        (PrimitiveLayouts.U32).readNative(addr + 68L),
                        (PrimitiveLayouts.U32).readNative(addr + 72L),
                        (PrimitiveLayouts.U32).readNative(addr + 76L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.enable)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.systemck)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cpuck)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.internal)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.memory)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.copz)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.vfpu)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.sleep)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.busAccess)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.uncachedLoad)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.uncachedStore)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.cachedLoad)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.cachedStore)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.iMiss)
                    (PrimitiveLayouts.U32).writeNative(addr + 56L, value.dMiss)
                    (PrimitiveLayouts.U32).writeNative(addr + 60L, value.dWriteback)
                    (PrimitiveLayouts.U32).writeNative(addr + 64L, value.cop0Inst)
                    (PrimitiveLayouts.U32).writeNative(addr + 68L, value.fpuInst)
                    (PrimitiveLayouts.U32).writeNative(addr + 72L, value.vfpuInst)
                    (PrimitiveLayouts.U32).writeNative(addr + 76L, value.localBus)
                },
            )

        public fun typeLayout(): StructTypeLayout<DebugProfilerRegs> = TYPE_LAYOUT
    }
}

public open class SceKernelSysClock(
    public var low: UInt,
    public var hi: UInt,
) {
    public open fun clone(): SceKernelSysClock = SceKernelSysClock(low, hi)

    override fun toString(): String = "SceKernelSysClock { low: $low, hi: $hi }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelSysClock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelSysClock",
                    fields =
                        listOf(
                            FieldSpec("low", 4L, 4L),
                            FieldSpec("hi", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelSysClock(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.low)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.hi)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelSysClock> = TYPE_LAYOUT
    }
}

public open class SceKernelThreadOptParam(
    public var size: Usize,
    public var stackMpid: SceUid,
) {
    public open fun clone(): SceKernelThreadOptParam = SceKernelThreadOptParam(size, stackMpid)

    override fun toString(): String = "SceKernelThreadOptParam { size: $size, stack_mpid: $stackMpid }"

    public companion object
}

public open class SceKernelThreadInfo internal constructor(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var status: Int,
    public var entry: CFnPtr,
    stackCtorArg: MutPtr,
    public var stackSize: Int,
    gpRegCtorArg: MutPtr,
    public var initPriority: Int,
    public var currentPriority: Int,
    public var waitType: Int,
    public var waitId: SceUid,
    public var wakeupCount: Int,
    public var exitStatus: Int,
    public var runClocks: SceKernelSysClock,
    public var intrPreemptCount: UInt,
    public var threadPreemptCount: UInt,
    public var releaseCount: UInt,
) {
    public var stack: MutPtr = stackCtorArg
        internal set

    public var gpReg: MutPtr = gpRegCtorArg
        internal set

    public open fun clone(): SceKernelThreadInfo = SceKernelThreadInfo(size, name.copyOf(), attr, status, entry, stack, stackSize, gpReg, initPriority, currentPriority, waitType, waitId, wakeupCount, exitStatus, runClocks, intrPreemptCount, threadPreemptCount, releaseCount)

    override fun toString(): String = "SceKernelThreadInfo { size: $size, name: ${name.asList()}, attr: $attr, status: $status, entry: $entry, stack: $stack, stack_size: $stackSize, gp_reg: $gpReg, init_priority: $initPriority, current_priority: $currentPriority, wait_type: $waitType, wait_id: $waitId, wakeup_count: $wakeupCount, exit_status: $exitStatus, run_clocks: $runClocks, intr_preempt_count: $intrPreemptCount, thread_preempt_count: $threadPreemptCount, release_count: $releaseCount }"

    public companion object {
        public operator fun invoke(
            size: Usize,
            name: UByteArray,
            attr: UInt,
            status: Int,
            entry: CFnPtr,
            stack: MutPtr,
            stackSize: Int,
            gpReg: MutPtr,
            initPriority: Int,
            currentPriority: Int,
            waitType: Int,
            waitId: SceUid,
            wakeupCount: Int,
            exitStatus: Int,
            runClocks: SceKernelSysClock,
            intrPreemptCount: UInt,
            threadPreemptCount: UInt,
            releaseCount: UInt,
        ): SceKernelThreadInfo =
            SceKernelThreadInfo(
                size = size,
                name = name,
                attr = attr,
                status = status,
                entry = entry,
                stackCtorArg = stack,
                stackSize = stackSize,
                gpRegCtorArg = gpReg,
                initPriority = initPriority,
                currentPriority = currentPriority,
                waitType = waitType,
                waitId = waitId,
                wakeupCount = wakeupCount,
                exitStatus = exitStatus,
                runClocks = runClocks,
                intrPreemptCount = intrPreemptCount,
                threadPreemptCount = threadPreemptCount,
                releaseCount = releaseCount,
            )
    }
}

public open class SceKernelThreadRunStatus(
    public var size: Usize,
    public var status: Int,
    public var currentPriority: Int,
    public var waitType: Int,
    public var waitId: Int,
    public var wakeupCount: Int,
    public var runClocks: SceKernelSysClock,
    public var intrPreemptCount: UInt,
    public var threadPreemptCount: UInt,
    public var releaseCount: UInt,
) {
    public open fun clone(): SceKernelThreadRunStatus = SceKernelThreadRunStatus(size, status, currentPriority, waitType, waitId, wakeupCount, runClocks, intrPreemptCount, threadPreemptCount, releaseCount)

    override fun toString(): String = "SceKernelThreadRunStatus { size: $size, status: $status, current_priority: $currentPriority, wait_type: $waitType, wait_id: $waitId, wakeup_count: $wakeupCount, run_clocks: $runClocks, intr_preempt_count: $intrPreemptCount, thread_preempt_count: $threadPreemptCount, release_count: $releaseCount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelThreadRunStatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelThreadRunStatus",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("currentPriority", 4L, 4L),
                            FieldSpec("waitType", 4L, 4L),
                            FieldSpec("waitId", 4L, 4L),
                            FieldSpec("wakeupCount", 4L, 4L),
                            FieldSpec("runClocks", 8L, 4L),
                            FieldSpec("intrPreemptCount", 4L, 4L),
                            FieldSpec("threadPreemptCount", 4L, 4L),
                            FieldSpec("releaseCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelThreadRunStatus(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("currentPriority")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("waitType")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("waitId")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("wakeupCount")),
                        (SceKernelSysClock.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("runClocks")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("intrPreemptCount")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("threadPreemptCount")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("releaseCount")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("currentPriority"), value.currentPriority)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("waitType"), value.waitType)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("waitId"), value.waitId)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("wakeupCount"), value.wakeupCount)
                    (SceKernelSysClock.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("runClocks"), value.runClocks)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("intrPreemptCount"), value.intrPreemptCount)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("threadPreemptCount"), value.threadPreemptCount)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("releaseCount"), value.releaseCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelThreadRunStatus> = TYPE_LAYOUT
    }
}

public open class SceKernelSemaOptParam(
    public var size: Usize,
) {
    public open fun clone(): SceKernelSemaOptParam = SceKernelSemaOptParam(size)

    override fun toString(): String = "SceKernelSemaOptParam { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelSemaOptParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelSemaOptParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelSemaOptParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelSemaOptParam> = TYPE_LAYOUT
    }
}

public open class SceKernelSemaInfo(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var initCount: Int,
    public var currentCount: Int,
    public var maxCount: Int,
    public var numWaitThreads: Int,
) {
    public open fun clone(): SceKernelSemaInfo = SceKernelSemaInfo(size, name.copyOf(), attr, initCount, currentCount, maxCount, numWaitThreads)

    override fun toString(): String = "SceKernelSemaInfo { size: $size, name: ${name.asList()}, attr: $attr, init_count: $initCount, current_count: $currentCount, max_count: $maxCount, num_wait_threads: $numWaitThreads }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelSemaInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelSemaInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("initCount", 4L, 4L),
                            FieldSpec("currentCount", 4L, 4L),
                            FieldSpec("maxCount", 4L, 4L),
                            FieldSpec("numWaitThreads", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelSemaInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("initCount")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("currentCount")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxCount")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr"), value.attr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("initCount"), value.initCount)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("currentCount"), value.currentCount)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxCount"), value.maxCount)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads"), value.numWaitThreads)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelSemaInfo> = TYPE_LAYOUT
    }
}

public open class SceKernelEventFlagInfo(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var initPattern: UInt,
    public var currentPattern: UInt,
    public var numWaitThreads: Int,
) {
    public open fun clone(): SceKernelEventFlagInfo = SceKernelEventFlagInfo(size, name.copyOf(), attr, initPattern, currentPattern, numWaitThreads)

    override fun toString(): String = "SceKernelEventFlagInfo { size: $size, name: ${name.asList()}, attr: $attr, init_pattern: $initPattern, current_pattern: $currentPattern, num_wait_threads: $numWaitThreads }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelEventFlagInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelEventFlagInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("initPattern", 4L, 4L),
                            FieldSpec("currentPattern", 4L, 4L),
                            FieldSpec("numWaitThreads", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelEventFlagInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("initPattern")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("currentPattern")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr"), value.attr)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("initPattern"), value.initPattern)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("currentPattern"), value.currentPattern)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads"), value.numWaitThreads)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelEventFlagInfo> = TYPE_LAYOUT
    }
}

public open class SceKernelEventFlagOptParam(
    public var size: Usize,
) {
    public open fun clone(): SceKernelEventFlagOptParam = SceKernelEventFlagOptParam(size)

    override fun toString(): String = "SceKernelEventFlagOptParam { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelEventFlagOptParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelEventFlagOptParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelEventFlagOptParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelEventFlagOptParam> = TYPE_LAYOUT
    }
}

public open class SceKernelMbxOptParam(
    public var size: Usize,
) {
    public open fun clone(): SceKernelMbxOptParam = SceKernelMbxOptParam(size)

    override fun toString(): String = "SceKernelMbxOptParam { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelMbxOptParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelMbxOptParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelMbxOptParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelMbxOptParam> = TYPE_LAYOUT
    }
}

public open class SceKernelMbxInfo internal constructor(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var numWaitThreads: Int,
    public var numMessages: Int,
    firstMessageCtorArg: MutPtr,
) {
    public var firstMessage: MutPtr = firstMessageCtorArg
        internal set

    public open fun clone(): SceKernelMbxInfo = SceKernelMbxInfo(size, name.copyOf(), attr, numWaitThreads, numMessages, firstMessage)

    override fun toString(): String = "SceKernelMbxInfo { size: $size, name: ${name.asList()}, attr: $attr, num_wait_threads: $numWaitThreads, num_messages: $numMessages, first_message: $firstMessage }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelMbxInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelMbxInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("numWaitThreads", 4L, 4L),
                            FieldSpec("numMessages", 4L, 4L),
                            FieldSpec("firstMessage", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelMbxInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numMessages")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("firstMessage")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr"), value.attr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads"), value.numWaitThreads)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numMessages"), value.numMessages)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("firstMessage"), value.firstMessage)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelMbxInfo> = TYPE_LAYOUT

        public operator fun invoke(
            size: Usize,
            name: UByteArray,
            attr: UInt,
            numWaitThreads: Int,
            numMessages: Int,
            firstMessage: MutPtr,
        ): SceKernelMbxInfo =
            SceKernelMbxInfo(
                size = size,
                name = name,
                attr = attr,
                numWaitThreads = numWaitThreads,
                numMessages = numMessages,
                firstMessageCtorArg = firstMessage,
            )
    }
}

public open class SceKernelVTimerInfo internal constructor(
    public var size: Usize,
    public var name: UByteArray,
    public var active: Int,
    public var base: SceKernelSysClock,
    public var current: SceKernelSysClock,
    public var schedule: SceKernelSysClock,
    public var handler: CFnPtr,
    commonCtorArg: MutPtr,
) {
    public var common: MutPtr = commonCtorArg
        internal set

    public open fun clone(): SceKernelVTimerInfo = SceKernelVTimerInfo(size, name.copyOf(), active, base, current, schedule, handler, common)

    override fun toString(): String = "SceKernelVTimerInfo { size: $size, name: ${name.asList()}, active: $active, base: $base, current: $current, schedule: $schedule, handler: $handler, common: $common }"

    public companion object {
        public operator fun invoke(
            size: Usize,
            name: UByteArray,
            active: Int,
            base: SceKernelSysClock,
            current: SceKernelSysClock,
            schedule: SceKernelSysClock,
            handler: CFnPtr,
            common: MutPtr,
        ): SceKernelVTimerInfo =
            SceKernelVTimerInfo(
                size = size,
                name = name,
                active = active,
                base = base,
                current = current,
                schedule = schedule,
                handler = handler,
                commonCtorArg = common,
            )
    }
}

public open class SceKernelThreadEventHandlerInfo internal constructor(
    public var size: Usize,
    public var name: UByteArray,
    public var threadId: SceUid,
    public var mask: Int,
    public var handler: CFnPtr,
    commonCtorArg: MutPtr,
) {
    public var common: MutPtr = commonCtorArg
        internal set

    public open fun clone(): SceKernelThreadEventHandlerInfo = SceKernelThreadEventHandlerInfo(size, name.copyOf(), threadId, mask, handler, common)

    override fun toString(): String = "SceKernelThreadEventHandlerInfo { size: $size, name: ${name.asList()}, thread_id: $threadId, mask: $mask, handler: $handler, common: $common }"

    public companion object {
        public operator fun invoke(
            size: Usize,
            name: UByteArray,
            threadId: SceUid,
            mask: Int,
            handler: CFnPtr,
            common: MutPtr,
        ): SceKernelThreadEventHandlerInfo =
            SceKernelThreadEventHandlerInfo(
                size = size,
                name = name,
                threadId = threadId,
                mask = mask,
                handler = handler,
                commonCtorArg = common,
            )
    }
}

public open class SceKernelAlarmInfo internal constructor(
    public var size: Usize,
    public var schedule: SceKernelSysClock,
    public var handler: CFnPtr,
    commonCtorArg: MutPtr,
) {
    public var common: MutPtr = commonCtorArg
        internal set

    public open fun clone(): SceKernelAlarmInfo = SceKernelAlarmInfo(size, schedule, handler, common)

    override fun toString(): String = "SceKernelAlarmInfo { size: $size, schedule: $schedule, handler: $handler, common: $common }"

    public companion object {
        public operator fun invoke(
            size: Usize,
            schedule: SceKernelSysClock,
            handler: CFnPtr,
            common: MutPtr,
        ): SceKernelAlarmInfo =
            SceKernelAlarmInfo(
                size = size,
                schedule = schedule,
                handler = handler,
                commonCtorArg = common,
            )
    }
}

public open class SceKernelSystemStatus(
    public var size: Usize,
    public var status: UInt,
    public var idleClocks: SceKernelSysClock,
    public var comesOutOfIdleCount: UInt,
    public var threadSwitchCount: UInt,
    public var vfpuSwitchCount: UInt,
) {
    public open fun clone(): SceKernelSystemStatus = SceKernelSystemStatus(size, status, idleClocks, comesOutOfIdleCount, threadSwitchCount, vfpuSwitchCount)

    override fun toString(): String = "SceKernelSystemStatus { size: $size, status: $status, idle_clocks: $idleClocks, comes_out_of_idle_count: $comesOutOfIdleCount, thread_switch_count: $threadSwitchCount, vfpu_switch_count: $vfpuSwitchCount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelSystemStatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelSystemStatus",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("idleClocks", 8L, 4L),
                            FieldSpec("comesOutOfIdleCount", 4L, 4L),
                            FieldSpec("threadSwitchCount", 4L, 4L),
                            FieldSpec("vfpuSwitchCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelSystemStatus(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (SceKernelSysClock.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("idleClocks")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("comesOutOfIdleCount")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("threadSwitchCount")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vfpuSwitchCount")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (SceKernelSysClock.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("idleClocks"), value.idleClocks)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("comesOutOfIdleCount"), value.comesOutOfIdleCount)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("threadSwitchCount"), value.threadSwitchCount)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("vfpuSwitchCount"), value.vfpuSwitchCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelSystemStatus> = TYPE_LAYOUT
    }
}

public open class SceKernelMppInfo(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var bufSize: Int,
    public var freeSize: Int,
    public var numSendWaitThreads: Int,
    public var numReceiveWaitThreads: Int,
) {
    public open fun clone(): SceKernelMppInfo = SceKernelMppInfo(size, name.copyOf(), attr, bufSize, freeSize, numSendWaitThreads, numReceiveWaitThreads)

    override fun toString(): String = "SceKernelMppInfo { size: $size, name: ${name.asList()}, attr: $attr, buf_size: $bufSize, free_size: $freeSize, num_send_wait_threads: $numSendWaitThreads, num_receive_wait_threads: $numReceiveWaitThreads }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelMppInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelMppInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("bufSize", 4L, 4L),
                            FieldSpec("freeSize", 4L, 4L),
                            FieldSpec("numSendWaitThreads", 4L, 4L),
                            FieldSpec("numReceiveWaitThreads", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelMppInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numSendWaitThreads")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numReceiveWaitThreads")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr"), value.attr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufSize"), value.bufSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeSize"), value.freeSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numSendWaitThreads"), value.numSendWaitThreads)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numReceiveWaitThreads"), value.numReceiveWaitThreads)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelMppInfo> = TYPE_LAYOUT
    }
}

public open class SceKernelVplOptParam(
    public var size: Usize,
) {
    public open fun clone(): SceKernelVplOptParam = SceKernelVplOptParam(size)

    override fun toString(): String = "SceKernelVplOptParam { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelVplOptParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelVplOptParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelVplOptParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelVplOptParam> = TYPE_LAYOUT
    }
}

public open class SceKernelVplInfo(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var poolSize: Int,
    public var freeSize: Int,
    public var numWaitThreads: Int,
) {
    public open fun clone(): SceKernelVplInfo = SceKernelVplInfo(size, name.copyOf(), attr, poolSize, freeSize, numWaitThreads)

    override fun toString(): String = "SceKernelVplInfo { size: $size, name: ${name.asList()}, attr: $attr, pool_size: $poolSize, free_size: $freeSize, num_wait_threads: $numWaitThreads }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelVplInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelVplInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("poolSize", 4L, 4L),
                            FieldSpec("freeSize", 4L, 4L),
                            FieldSpec("numWaitThreads", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelVplInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("poolSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr"), value.attr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("poolSize"), value.poolSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeSize"), value.freeSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads"), value.numWaitThreads)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelVplInfo> = TYPE_LAYOUT
    }
}

public open class SceKernelFplOptParam(
    public var size: Usize,
) {
    public open fun clone(): SceKernelFplOptParam = SceKernelFplOptParam(size)

    override fun toString(): String = "SceKernelFplOptParam { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelFplOptParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelFplOptParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelFplOptParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelFplOptParam> = TYPE_LAYOUT
    }
}

public open class SceKernelFplInfo(
    public var size: Usize,
    public var name: UByteArray,
    public var attr: UInt,
    public var blockSize: Int,
    public var numBlocks: Int,
    public var freeBlocks: Int,
    public var numWaitThreads: Int,
) {
    public open fun clone(): SceKernelFplInfo = SceKernelFplInfo(size, name.copyOf(), attr, blockSize, numBlocks, freeBlocks, numWaitThreads)

    override fun toString(): String = "SceKernelFplInfo { size: $size, name: ${name.asList()}, attr: $attr, block_size: $blockSize, num_blocks: $numBlocks, free_blocks: $freeBlocks, num_wait_threads: $numWaitThreads }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelFplInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelFplInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("attr", 4L, 4L),
                            FieldSpec("blockSize", 4L, 4L),
                            FieldSpec("numBlocks", 4L, 4L),
                            FieldSpec("freeBlocks", 4L, 4L),
                            FieldSpec("numWaitThreads", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelFplInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("blockSize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("name"), value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("attr"), value.attr)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("blockSize"), value.blockSize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numBlocks"), value.numBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freeBlocks"), value.freeBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("numWaitThreads"), value.numWaitThreads)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelFplInfo> = TYPE_LAYOUT
    }
}

public open class SceKernelVTimerOptParam(
    public var size: Usize,
) {
    public open fun clone(): SceKernelVTimerOptParam = SceKernelVTimerOptParam(size)

    override fun toString(): String = "SceKernelVTimerOptParam { size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelVTimerOptParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelVTimerOptParam",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelVTimerOptParam(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelVTimerOptParam> = TYPE_LAYOUT
    }
}

public open class SceKernelCallbackInfo internal constructor(
    public var size: Usize,
    public var name: UByteArray,
    public var threadId: SceUid,
    public var callback: CFnPtr,
    commonCtorArg: MutPtr,
    public var notifyCount: Int,
    public var notifyArg: Int,
) {
    public var common: MutPtr = commonCtorArg
        internal set

    public open fun clone(): SceKernelCallbackInfo = SceKernelCallbackInfo(size, name.copyOf(), threadId, callback, common, notifyCount, notifyArg)

    override fun toString(): String = "SceKernelCallbackInfo { size: $size, name: ${name.asList()}, thread_id: $threadId, callback: $callback, common: $common, notify_count: $notifyCount, notify_arg: $notifyArg }"

    public companion object {
        public operator fun invoke(
            size: Usize,
            name: UByteArray,
            threadId: SceUid,
            callback: CFnPtr,
            common: MutPtr,
            notifyCount: Int,
            notifyArg: Int,
        ): SceKernelCallbackInfo =
            SceKernelCallbackInfo(
                size = size,
                name = name,
                threadId = threadId,
                callback = callback,
                commonCtorArg = common,
                notifyCount = notifyCount,
                notifyArg = notifyArg,
            )
    }
}

public open class UsbCamSetupStillParam(
    public var size: Int,
    public var resolution: UsbCamResolution,
    public var jpegSize: Int,
    public var reverseFlags: Int,
    public var delay: UsbCamDelay,
    public var compLevel: Int,
) {
    public open fun clone(): UsbCamSetupStillParam = UsbCamSetupStillParam(size, resolution, jpegSize, reverseFlags, delay, compLevel)

    override fun toString(): String = "UsbCamSetupStillParam { size: $size, resolution: $resolution, jpeg_size: $jpegSize, reverse_flags: $reverseFlags, delay: $delay, comp_level: $compLevel }"

    public companion object
}

public open class UsbCamSetupStillExParam(
    public var size: Int,
    public var unk: UInt,
    public var resolution: UsbCamResolutionEx,
    public var jpegSize: Int,
    public var compLevel: Int,
    public var unk2: UInt,
    public var unk3: UInt,
    public var flip: Int,
    public var mirror: Int,
    public var delay: UsbCamDelay,
    public var unk4: UIntArray,
) {
    public open fun clone(): UsbCamSetupStillExParam = UsbCamSetupStillExParam(size, unk, resolution, jpegSize, compLevel, unk2, unk3, flip, mirror, delay, unk4.copyOf())

    override fun toString(): String = "UsbCamSetupStillExParam { size: $size, unk: $unk, resolution: $resolution, jpeg_size: $jpegSize, comp_level: $compLevel, unk2: $unk2, unk3: $unk3, flip: $flip, mirror: $mirror, delay: $delay, unk4: ${unk4.asList()} }"

    public companion object
}

public open class UsbCamSetupVideoParam(
    public var size: Int,
    public var resolution: UsbCamResolution,
    public var framerate: UsbCamFrameRate,
    public var whiteBalance: UsbCamWb,
    public var saturation: Int,
    public var brightness: Int,
    public var contrast: Int,
    public var sharpness: Int,
    public var effectMode: UsbCamEffectMode,
    public var frameSize: Int,
    public var unk: UInt,
    public var evlEvel: UsbCamEvLevel,
) {
    public open fun clone(): UsbCamSetupVideoParam = UsbCamSetupVideoParam(size, resolution, framerate, whiteBalance, saturation, brightness, contrast, sharpness, effectMode, frameSize, unk, evlEvel)

    override fun toString(): String = "UsbCamSetupVideoParam { size: $size, resolution: $resolution, framerate: $framerate, white_balance: $whiteBalance, saturation: $saturation, brightness: $brightness, contrast: $contrast, sharpness: $sharpness, effect_mode: $effectMode, frame_size: $frameSize, unk: $unk, evl_evel: $evlEvel }"

    public companion object
}

public open class UsbCamSetupVideoExParam(
    public var size: Int,
    public var unk: UInt,
    public var resolution: UsbCamResolutionEx,
    public var framerate: UsbCamFrameRate,
    public var unk2: UInt,
    public var unk3: UInt,
    public var whiteBalance: UsbCamWb,
    public var saturation: Int,
    public var brightness: Int,
    public var contrast: Int,
    public var sharpness: Int,
    public var unk4: UInt,
    public var unk5: UInt,
    public var unk6: UIntArray,
    public var effectMode: UsbCamEffectMode,
    public var unk7: UInt,
    public var unk8: UInt,
    public var unk9: UInt,
    public var unk10: UInt,
    public var unk11: UInt,
    public var frameSize: Int,
    public var unk12: UInt,
    public var evLevel: UsbCamEvLevel,
) {
    public open fun clone(): UsbCamSetupVideoExParam = UsbCamSetupVideoExParam(size, unk, resolution, framerate, unk2, unk3, whiteBalance, saturation, brightness, contrast, sharpness, unk4, unk5, unk6.copyOf(), effectMode, unk7, unk8, unk9, unk10, unk11, frameSize, unk12, evLevel)

    override fun toString(): String = "UsbCamSetupVideoExParam { size: $size, unk: $unk, resolution: $resolution, framerate: $framerate, unk2: $unk2, unk3: $unk3, white_balance: $whiteBalance, saturation: $saturation, brightness: $brightness, contrast: $contrast, sharpness: $sharpness, unk4: $unk4, unk5: $unk5, unk6: ${unk6.asList()}, effect_mode: $effectMode, unk7: $unk7, unk8: $unk8, unk9: $unk9, unk10: $unk10, unk11: $unk11, frame_size: $frameSize, unk12: $unk12, ev_level: $evLevel }"

    public companion object
}

public open class ScePspDateTime(
    public var year: UShort,
    public var month: UShort,
    public var day: UShort,
    public var hour: UShort,
    public var minutes: UShort,
    public var seconds: UShort,
    public var microseconds: UInt,
) {
    public open fun clone(): ScePspDateTime = ScePspDateTime(year, month, day, hour, minutes, seconds, microseconds)

    override fun toString(): String = "ScePspDateTime { year: $year, month: $month, day: $day, hour: $hour, minutes: $minutes, seconds: $seconds, microseconds: $microseconds }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspDateTime> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspDateTime",
                    fields =
                        listOf(
                            FieldSpec("year", 2L, 2L),
                            FieldSpec("month", 2L, 2L),
                            FieldSpec("day", 2L, 2L),
                            FieldSpec("hour", 2L, 2L),
                            FieldSpec("minutes", 2L, 2L),
                            FieldSpec("seconds", 2L, 2L),
                            FieldSpec("microseconds", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspDateTime(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.year)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.month)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.day)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.hour)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.minutes)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.seconds)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.microseconds)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspDateTime> = TYPE_LAYOUT
    }
}

public open class SceIoStat(
    public var stMode: Int,
    public var stAttr: Int,
    public var stSize: Long,
    public var stCtime: ScePspDateTime,
    public var stAtime: ScePspDateTime,
    public var stMtime: ScePspDateTime,
    public var stPrivate: UIntArray,
) {
    public open fun clone(): SceIoStat = SceIoStat(stMode, stAttr, stSize, stCtime, stAtime, stMtime, stPrivate.copyOf())

    override fun toString(): String = "SceIoStat { st_mode: $stMode, st_attr: $stAttr, st_size: $stSize, st_ctime: $stCtime, st_atime: $stAtime, st_mtime: $stMtime, st_private: ${stPrivate.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceIoStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceIoStat",
                    fields =
                        listOf(
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stAttr", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stCtime", 16L, 4L),
                            FieldSpec("stAtime", 16L, 4L),
                            FieldSpec("stMtime", 16L, 4L),
                            FieldSpec("stPrivate", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceIoStat(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (ScePspDateTime.typeLayout()).readNative(addr + 16L),
                        (ScePspDateTime.typeLayout()).readNative(addr + 32L),
                        (ScePspDateTime.typeLayout()).readNative(addr + 48L),
                        (PrimitiveArrayLayouts.uIntArray(6)).readNative(addr + 64L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.stMode)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.stAttr)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.stSize)
                    (ScePspDateTime.typeLayout()).writeNative(addr + 16L, value.stCtime)
                    (ScePspDateTime.typeLayout()).writeNative(addr + 32L, value.stAtime)
                    (ScePspDateTime.typeLayout()).writeNative(addr + 48L, value.stMtime)
                    (PrimitiveArrayLayouts.uIntArray(6)).writeNative(addr + 64L, value.stPrivate)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceIoStat> = TYPE_LAYOUT
    }
}

public open class UmdInfo(
    public var size: UInt,
    public var type: UmdType,
) {
    public open fun clone(): UmdInfo = UmdInfo(size, type)

    override fun toString(): String = "UmdInfo { size: $size, type_: $type }"

    public companion object
}

public open class SceMpegRingbuffer internal constructor(
    public var packets: Int,
    public var unk0: UInt,
    public var unk1: UInt,
    public var unk2: UInt,
    public var unk3: UInt,
    dataCtorArg: MutPtr,
    public var callback: CFnPtr?,
    cbParamCtorArg: MutPtr,
    public var unk4: UInt,
    public var unk5: UInt,
    sceMpegCtorArg: MutPtr,
) {
    public var data: MutPtr = dataCtorArg
        internal set

    public var cbParam: MutPtr = cbParamCtorArg
        internal set

    public var sceMpeg: MutPtr = sceMpegCtorArg
        internal set

    public open fun clone(): SceMpegRingbuffer = SceMpegRingbuffer(packets, unk0, unk1, unk2, unk3, data, callback, cbParam, unk4, unk5, sceMpeg)

    override fun toString(): String = "SceMpegRingbuffer { packets: $packets, unk0: $unk0, unk1: $unk1, unk2: $unk2, unk3: $unk3, data: $data, callback: $callback, cb_param: $cbParam, unk4: $unk4, unk5: $unk5, sce_mpeg: $sceMpeg }"

    public companion object {
        public operator fun invoke(
            packets: Int,
            unk0: UInt,
            unk1: UInt,
            unk2: UInt,
            unk3: UInt,
            data: MutPtr,
            callback: CFnPtr?,
            cbParam: MutPtr,
            unk4: UInt,
            unk5: UInt,
            sceMpeg: MutPtr,
        ): SceMpegRingbuffer =
            SceMpegRingbuffer(
                packets = packets,
                unk0 = unk0,
                unk1 = unk1,
                unk2 = unk2,
                unk3 = unk3,
                dataCtorArg = data,
                callback = callback,
                cbParamCtorArg = cbParam,
                unk4 = unk4,
                unk5 = unk5,
                sceMpegCtorArg = sceMpeg,
            )
    }
}

public open class SceMpegAu(
    public var ptsMsb: UInt,
    public var pts: UInt,
    public var dtsMsb: UInt,
    public var dts: UInt,
    public var esBuffer: UInt,
    public var auSize: UInt,
) {
    public open fun clone(): SceMpegAu = SceMpegAu(ptsMsb, pts, dtsMsb, dts, esBuffer, auSize)

    override fun toString(): String = "SceMpegAu { pts_msb: $ptsMsb, pts: $pts, dts_msb: $dtsMsb, dts: $dts, es_buffer: $esBuffer, au_size: $auSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceMpegAu> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceMpegAu",
                    fields =
                        listOf(
                            FieldSpec("ptsMsb", 4L, 4L),
                            FieldSpec("pts", 4L, 4L),
                            FieldSpec("dtsMsb", 4L, 4L),
                            FieldSpec("dts", 4L, 4L),
                            FieldSpec("esBuffer", 4L, 4L),
                            FieldSpec("auSize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceMpegAu(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ptsMsb)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pts)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.dtsMsb)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.dts)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.esBuffer)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.auSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceMpegAu> = TYPE_LAYOUT
    }
}

public open class SceMpegAvcMode(
    public var unk0: Int,
    public var pixelFormat: DisplayPixelFormat,
) {
    public open fun clone(): SceMpegAvcMode = SceMpegAvcMode(unk0, pixelFormat)

    override fun toString(): String = "SceMpegAvcMode { unk0: $unk0, pixel_format: $pixelFormat }"

    public companion object
}

public open class SceMpegLLI internal constructor(
    srcCtorArg: MutPtr,
    dstCtorArg: MutPtr,
    nextCtorArg: MutPtr,
    public var size: Int,
) {
    public var src: MutPtr = srcCtorArg
        internal set

    public var dst: MutPtr = dstCtorArg
        internal set

    public var next: MutPtr = nextCtorArg
        internal set

    public open fun clone(): SceMpegLLI = SceMpegLLI(src, dst, next, size)

    override fun toString(): String = "SceMpegLLI { src: $src, dst: $dst, next: $next, size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceMpegLLI> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceMpegLLI",
                    fields =
                        listOf(
                            FieldSpec("src", 8L, 8L),
                            FieldSpec("dst", 8L, 8L),
                            FieldSpec("next", 8L, 8L),
                            FieldSpec("size", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 64L,
                ),
                { addr ->
                    SceMpegLLI(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.src)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.dst)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.next)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceMpegLLI> = TYPE_LAYOUT

        public operator fun invoke(
            src: MutPtr,
            dst: MutPtr,
            next: MutPtr,
            size: Int,
        ): SceMpegLLI =
            SceMpegLLI(
                srcCtorArg = src,
                dstCtorArg = dst,
                nextCtorArg = next,
                size = size,
            )
    }
}

public open class SceMpegYCrCbBuffer internal constructor(
    public var frameBufferHeight16: Int,
    public var frameBufferWidth16: Int,
    public var unknown: Int,
    public var unknown2: Int,
    yBufferCtorArg: MutPtr,
    yBuffer2CtorArg: MutPtr,
    crBufferCtorArg: MutPtr,
    cbBufferCtorArg: MutPtr,
    crBuffer2CtorArg: MutPtr,
    cbBuffer2CtorArg: MutPtr,
    public var frameHeight: Int,
    public var frameWidth: Int,
    public var frameBufferWidth: Int,
    public var unknown3: IntArray,
) {
    public var yBuffer: MutPtr = yBufferCtorArg
        internal set

    public var yBuffer2: MutPtr = yBuffer2CtorArg
        internal set

    public var crBuffer: MutPtr = crBufferCtorArg
        internal set

    public var cbBuffer: MutPtr = cbBufferCtorArg
        internal set

    public var crBuffer2: MutPtr = crBuffer2CtorArg
        internal set

    public var cbBuffer2: MutPtr = cbBuffer2CtorArg
        internal set

    public open fun clone(): SceMpegYCrCbBuffer = SceMpegYCrCbBuffer(frameBufferHeight16, frameBufferWidth16, unknown, unknown2, yBuffer, yBuffer2, crBuffer, cbBuffer, crBuffer2, cbBuffer2, frameHeight, frameWidth, frameBufferWidth, unknown3.copyOf())

    override fun toString(): String = "SceMpegYCrCbBuffer { frame_buffer_height16: $frameBufferHeight16, frame_buffer_width16: $frameBufferWidth16, unknown: $unknown, unknown2: $unknown2, y_buffer: $yBuffer, y_buffer2: $yBuffer2, cr_buffer: $crBuffer, cb_buffer: $cbBuffer, cr_buffer2: $crBuffer2, cb_buffer2: $cbBuffer2, frame_height: $frameHeight, frame_width: $frameWidth, frame_buffer_width: $frameBufferWidth, unknown3: ${unknown3.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceMpegYCrCbBuffer> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceMpegYCrCbBuffer",
                    fields =
                        listOf(
                            FieldSpec("frameBufferHeight16", 4L, 4L),
                            FieldSpec("frameBufferWidth16", 4L, 4L),
                            FieldSpec("unknown", 4L, 4L),
                            FieldSpec("unknown2", 4L, 4L),
                            FieldSpec("yBuffer", 8L, 8L),
                            FieldSpec("yBuffer2", 8L, 8L),
                            FieldSpec("crBuffer", 8L, 8L),
                            FieldSpec("cbBuffer", 8L, 8L),
                            FieldSpec("crBuffer2", 8L, 8L),
                            FieldSpec("cbBuffer2", 8L, 8L),
                            FieldSpec("frameHeight", 4L, 4L),
                            FieldSpec("frameWidth", 4L, 4L),
                            FieldSpec("frameBufferWidth", 4L, 4L),
                            FieldSpec("unknown3", 44L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 64L,
                ),
                { addr ->
                    SceMpegYCrCbBuffer(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 56L),
                        (PrimitiveLayouts.I32).readNative(addr + 64L),
                        (PrimitiveLayouts.I32).readNative(addr + 68L),
                        (PrimitiveLayouts.I32).readNative(addr + 72L),
                        (PrimitiveArrayLayouts.intArray(11)).readNative(addr + 76L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.frameBufferHeight16)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.frameBufferWidth16)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.unknown)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.unknown2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.yBuffer)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.yBuffer2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.crBuffer)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.cbBuffer)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.crBuffer2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 56L, value.cbBuffer2)
                    (PrimitiveLayouts.I32).writeNative(addr + 64L, value.frameHeight)
                    (PrimitiveLayouts.I32).writeNative(addr + 68L, value.frameWidth)
                    (PrimitiveLayouts.I32).writeNative(addr + 72L, value.frameBufferWidth)
                    (PrimitiveArrayLayouts.intArray(11)).writeNative(addr + 76L, value.unknown3)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceMpegYCrCbBuffer> = TYPE_LAYOUT

        public operator fun invoke(
            frameBufferHeight16: Int,
            frameBufferWidth16: Int,
            unknown: Int,
            unknown2: Int,
            yBuffer: MutPtr,
            yBuffer2: MutPtr,
            crBuffer: MutPtr,
            cbBuffer: MutPtr,
            crBuffer2: MutPtr,
            cbBuffer2: MutPtr,
            frameHeight: Int,
            frameWidth: Int,
            frameBufferWidth: Int,
            unknown3: IntArray,
        ): SceMpegYCrCbBuffer =
            SceMpegYCrCbBuffer(
                frameBufferHeight16 = frameBufferHeight16,
                frameBufferWidth16 = frameBufferWidth16,
                unknown = unknown,
                unknown2 = unknown2,
                yBufferCtorArg = yBuffer,
                yBuffer2CtorArg = yBuffer2,
                crBufferCtorArg = crBuffer,
                cbBufferCtorArg = cbBuffer,
                crBuffer2CtorArg = crBuffer2,
                cbBuffer2CtorArg = cbBuffer2,
                frameHeight = frameHeight,
                frameWidth = frameWidth,
                frameBufferWidth = frameBufferWidth,
                unknown3 = unknown3,
            )
    }
}

public open class ScePspSRect(
    public var x: Short,
    public var y: Short,
    public var w: Short,
    public var h: Short,
) {
    public open fun clone(): ScePspSRect = ScePspSRect(x, y, w, h)

    override fun toString(): String = "ScePspSRect { x: $x, y: $y, w: $w, h: $h }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspSRect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspSRect",
                    fields =
                        listOf(
                            FieldSpec("x", 2L, 2L),
                            FieldSpec("y", 2L, 2L),
                            FieldSpec("w", 2L, 2L),
                            FieldSpec("h", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspSRect(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.x)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.y)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.w)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.h)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspSRect> = TYPE_LAYOUT
    }
}

public open class ScePspIRect(
    public var x: Int,
    public var y: Int,
    public var w: Int,
    public var h: Int,
) {
    public open fun clone(): ScePspIRect = ScePspIRect(x, y, w, h)

    override fun toString(): String = "ScePspIRect { x: $x, y: $y, w: $w, h: $h }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIRect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIRect",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("w", 4L, 4L),
                            FieldSpec("h", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIRect(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.x)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.w)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.h)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIRect> = TYPE_LAYOUT
    }
}

public open class ScePspL64Rect(
    public var x: ULong,
    public var y: ULong,
    public var w: ULong,
    public var h: ULong,
) {
    public open fun clone(): ScePspL64Rect = ScePspL64Rect(x, y, w, h)

    override fun toString(): String = "ScePspL64Rect { x: $x, y: $y, w: $w, h: $h }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspL64Rect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspL64Rect",
                    fields =
                        listOf(
                            FieldSpec("x", 8L, 8L),
                            FieldSpec("y", 8L, 8L),
                            FieldSpec("w", 8L, 8L),
                            FieldSpec("h", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspL64Rect(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.x)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.y)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.w)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.h)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspL64Rect> = TYPE_LAYOUT
    }
}

public open class ScePspSVector2(
    public var x: Short,
    public var y: Short,
) {
    public open fun clone(): ScePspSVector2 = ScePspSVector2(x, y)

    override fun toString(): String = "ScePspSVector2 { x: $x, y: $y }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspSVector2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspSVector2",
                    fields =
                        listOf(
                            FieldSpec("x", 2L, 2L),
                            FieldSpec("y", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspSVector2(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.x)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.y)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspSVector2> = TYPE_LAYOUT
    }
}

public open class ScePspIVector2(
    public var x: Int,
    public var y: Int,
) {
    public open fun clone(): ScePspIVector2 = ScePspIVector2(x, y)

    override fun toString(): String = "ScePspIVector2 { x: $x, y: $y }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIVector2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIVector2",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIVector2(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.x)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.y)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIVector2> = TYPE_LAYOUT
    }
}

public open class ScePspL64Vector2(
    public var x: ULong,
    public var y: ULong,
) {
    public open fun clone(): ScePspL64Vector2 = ScePspL64Vector2(x, y)

    override fun toString(): String = "ScePspL64Vector2 { x: $x, y: $y }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspL64Vector2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspL64Vector2",
                    fields =
                        listOf(
                            FieldSpec("x", 8L, 8L),
                            FieldSpec("y", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspL64Vector2(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.x)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.y)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspL64Vector2> = TYPE_LAYOUT
    }
}

public open class ScePspSVector3(
    public var x: Short,
    public var y: Short,
    public var z: Short,
) {
    public open fun clone(): ScePspSVector3 = ScePspSVector3(x, y, z)

    override fun toString(): String = "ScePspSVector3 { x: $x, y: $y, z: $z }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspSVector3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspSVector3",
                    fields =
                        listOf(
                            FieldSpec("x", 2L, 2L),
                            FieldSpec("y", 2L, 2L),
                            FieldSpec("z", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspSVector3(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.x)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.y)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.z)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspSVector3> = TYPE_LAYOUT
    }
}

public open class ScePspIVector3(
    public var x: Int,
    public var y: Int,
    public var z: Int,
) {
    public open fun clone(): ScePspIVector3 = ScePspIVector3(x, y, z)

    override fun toString(): String = "ScePspIVector3 { x: $x, y: $y, z: $z }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIVector3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIVector3",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("z", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIVector3(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.x)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.z)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIVector3> = TYPE_LAYOUT
    }
}

public open class ScePspL64Vector3(
    public var x: ULong,
    public var y: ULong,
    public var z: ULong,
) {
    public open fun clone(): ScePspL64Vector3 = ScePspL64Vector3(x, y, z)

    override fun toString(): String = "ScePspL64Vector3 { x: $x, y: $y, z: $z }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspL64Vector3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspL64Vector3",
                    fields =
                        listOf(
                            FieldSpec("x", 8L, 8L),
                            FieldSpec("y", 8L, 8L),
                            FieldSpec("z", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspL64Vector3(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.x)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.y)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.z)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspL64Vector3> = TYPE_LAYOUT
    }
}

public open class ScePspSVector4(
    public var x: Short,
    public var y: Short,
    public var z: Short,
    public var w: Short,
) {
    public open fun clone(): ScePspSVector4 = ScePspSVector4(x, y, z, w)

    override fun toString(): String = "ScePspSVector4 { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspSVector4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspSVector4",
                    fields =
                        listOf(
                            FieldSpec("x", 2L, 2L),
                            FieldSpec("y", 2L, 2L),
                            FieldSpec("z", 2L, 2L),
                            FieldSpec("w", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspSVector4(
                        (PrimitiveLayouts.I16).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 2L),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I16).writeNative(addr, value.x)
                    (PrimitiveLayouts.I16).writeNative(addr + 2L, value.y)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.z)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspSVector4> = TYPE_LAYOUT
    }
}

public open class ScePspIVector4(
    public var x: Int,
    public var y: Int,
    public var z: Int,
    public var w: Int,
) {
    public open fun clone(): ScePspIVector4 = ScePspIVector4(x, y, z, w)

    override fun toString(): String = "ScePspIVector4 { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIVector4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIVector4",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("z", 4L, 4L),
                            FieldSpec("w", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIVector4(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.x)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.z)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIVector4> = TYPE_LAYOUT
    }
}

public open class ScePspL64Vector4(
    public var x: ULong,
    public var y: ULong,
    public var z: ULong,
    public var w: ULong,
) {
    public open fun clone(): ScePspL64Vector4 = ScePspL64Vector4(x, y, z, w)

    override fun toString(): String = "ScePspL64Vector4 { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspL64Vector4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspL64Vector4",
                    fields =
                        listOf(
                            FieldSpec("x", 8L, 8L),
                            FieldSpec("y", 8L, 8L),
                            FieldSpec("z", 8L, 8L),
                            FieldSpec("w", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspL64Vector4(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.x)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.y)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.z)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspL64Vector4> = TYPE_LAYOUT
    }
}

public open class ScePspIMatrix2(
    public var x: ScePspIVector2,
    public var y: ScePspIVector2,
) {
    public open fun clone(): ScePspIMatrix2 = ScePspIMatrix2(x, y)

    override fun toString(): String = "ScePspIMatrix2 { x: $x, y: $y }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIMatrix2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIMatrix2",
                    fields =
                        listOf(
                            FieldSpec("x", 8L, 4L),
                            FieldSpec("y", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIMatrix2(
                        (ScePspIVector2.typeLayout()).readNative(addr),
                        (ScePspIVector2.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (ScePspIVector2.typeLayout()).writeNative(addr, value.x)
                    (ScePspIVector2.typeLayout()).writeNative(addr + 8L, value.y)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIMatrix2> = TYPE_LAYOUT
    }
}

public open class ScePspIMatrix3(
    public var x: ScePspIVector3,
    public var y: ScePspIVector3,
    public var z: ScePspIVector3,
) {
    public open fun clone(): ScePspIMatrix3 = ScePspIMatrix3(x, y, z)

    override fun toString(): String = "ScePspIMatrix3 { x: $x, y: $y, z: $z }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIMatrix3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIMatrix3",
                    fields =
                        listOf(
                            FieldSpec("x", 12L, 4L),
                            FieldSpec("y", 12L, 4L),
                            FieldSpec("z", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIMatrix3(
                        (ScePspIVector3.typeLayout()).readNative(addr),
                        (ScePspIVector3.typeLayout()).readNative(addr + 12L),
                        (ScePspIVector3.typeLayout()).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (ScePspIVector3.typeLayout()).writeNative(addr, value.x)
                    (ScePspIVector3.typeLayout()).writeNative(addr + 12L, value.y)
                    (ScePspIVector3.typeLayout()).writeNative(addr + 24L, value.z)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIMatrix3> = TYPE_LAYOUT
    }
}

public open class ScePspIMatrix4(
    public var x: ScePspIVector4,
    public var y: ScePspIVector4,
    public var z: ScePspIVector4,
    public var w: ScePspIVector4,
) {
    public open fun clone(): ScePspIMatrix4 = ScePspIMatrix4(x, y, z, w)

    override fun toString(): String = "ScePspIMatrix4 { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIMatrix4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIMatrix4",
                    fields =
                        listOf(
                            FieldSpec("x", 16L, 4L),
                            FieldSpec("y", 16L, 4L),
                            FieldSpec("z", 16L, 4L),
                            FieldSpec("w", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    ScePspIMatrix4(
                        (ScePspIVector4.typeLayout()).readNative(addr),
                        (ScePspIVector4.typeLayout()).readNative(addr + 16L),
                        (ScePspIVector4.typeLayout()).readNative(addr + 32L),
                        (ScePspIVector4.typeLayout()).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (ScePspIVector4.typeLayout()).writeNative(addr, value.x)
                    (ScePspIVector4.typeLayout()).writeNative(addr + 16L, value.y)
                    (ScePspIVector4.typeLayout()).writeNative(addr + 32L, value.z)
                    (ScePspIVector4.typeLayout()).writeNative(addr + 48L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIMatrix4> = TYPE_LAYOUT
    }
}

public open class ScePspIMatrix4Unaligned(
    public var x: ScePspIVector4,
    public var y: ScePspIVector4,
    public var z: ScePspIVector4,
    public var w: ScePspIVector4,
) {
    public open fun clone(): ScePspIMatrix4Unaligned = ScePspIMatrix4Unaligned(x, y, z, w)

    override fun toString(): String = "ScePspIMatrix4Unaligned { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspIMatrix4Unaligned> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspIMatrix4Unaligned",
                    fields =
                        listOf(
                            FieldSpec("x", 16L, 4L),
                            FieldSpec("y", 16L, 4L),
                            FieldSpec("z", 16L, 4L),
                            FieldSpec("w", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspIMatrix4Unaligned(
                        (ScePspIVector4.typeLayout()).readNative(addr),
                        (ScePspIVector4.typeLayout()).readNative(addr + 16L),
                        (ScePspIVector4.typeLayout()).readNative(addr + 32L),
                        (ScePspIVector4.typeLayout()).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (ScePspIVector4.typeLayout()).writeNative(addr, value.x)
                    (ScePspIVector4.typeLayout()).writeNative(addr + 16L, value.y)
                    (ScePspIVector4.typeLayout()).writeNative(addr + 32L, value.z)
                    (ScePspIVector4.typeLayout()).writeNative(addr + 48L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspIMatrix4Unaligned> = TYPE_LAYOUT
    }
}

public open class SceMp3InitArg internal constructor(
    public var mp3StreamStart: UInt,
    public var unk1: UInt,
    public var mp3StreamEnd: UInt,
    public var unk2: UInt,
    mp3BufCtorArg: MutPtr,
    public var mp3BufSize: Int,
    pcmBufCtorArg: MutPtr,
    public var pcmBufSize: Int,
) {
    public var mp3Buf: MutPtr = mp3BufCtorArg
        internal set

    public var pcmBuf: MutPtr = pcmBufCtorArg
        internal set

    public open fun clone(): SceMp3InitArg = SceMp3InitArg(mp3StreamStart, unk1, mp3StreamEnd, unk2, mp3Buf, mp3BufSize, pcmBuf, pcmBufSize)

    override fun toString(): String = "SceMp3InitArg { mp3_stream_start: $mp3StreamStart, unk1: $unk1, mp3_stream_end: $mp3StreamEnd, unk2: $unk2, mp3_buf: $mp3Buf, mp3_buf_size: $mp3BufSize, pcm_buf: $pcmBuf, pcm_buf_size: $pcmBufSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceMp3InitArg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceMp3InitArg",
                    fields =
                        listOf(
                            FieldSpec("mp3StreamStart", 4L, 4L),
                            FieldSpec("unk1", 4L, 4L),
                            FieldSpec("mp3StreamEnd", 4L, 4L),
                            FieldSpec("unk2", 4L, 4L),
                            FieldSpec("mp3Buf", 8L, 8L),
                            FieldSpec("mp3BufSize", 4L, 4L),
                            FieldSpec("pcmBuf", 8L, 8L),
                            FieldSpec("pcmBufSize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceMp3InitArg(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.mp3StreamStart)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.unk1)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.mp3StreamEnd)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.unk2)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.mp3Buf)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.mp3BufSize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.pcmBuf)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.pcmBufSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceMp3InitArg> = TYPE_LAYOUT

        public operator fun invoke(
            mp3StreamStart: UInt,
            unk1: UInt,
            mp3StreamEnd: UInt,
            unk2: UInt,
            mp3Buf: MutPtr,
            mp3BufSize: Int,
            pcmBuf: MutPtr,
            pcmBufSize: Int,
        ): SceMp3InitArg =
            SceMp3InitArg(
                mp3StreamStart = mp3StreamStart,
                unk1 = unk1,
                mp3StreamEnd = mp3StreamEnd,
                unk2 = unk2,
                mp3BufCtorArg = mp3Buf,
                mp3BufSize = mp3BufSize,
                pcmBufCtorArg = pcmBuf,
                pcmBufSize = pcmBufSize,
            )
    }
}

public open class OpenPSID(
    public var data: UByteArray,
) {
    public open fun clone(): OpenPSID = OpenPSID(data.copyOf())

    override fun toString(): String = "OpenPSID { data: ${data.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<OpenPSID> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "OpenPSID",
                    fields =
                        listOf(
                            FieldSpec("data", 16L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    OpenPSID(
                        (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, value.data)
                },
            )

        public fun typeLayout(): StructTypeLayout<OpenPSID> = TYPE_LAYOUT
    }
}

public open class UtilityDialogCommon(
    public var size: UInt,
    public var language: SystemParamLanguage,
    public var buttonAccept: UtilityDialogButtonAccept,
    public var graphicsThread: Int,
    public var accessThread: Int,
    public var fontThread: Int,
    public var soundThread: Int,
    public var result: Int,
    public var reserved: IntArray,
) {
    public open fun clone(): UtilityDialogCommon = UtilityDialogCommon(size, language, buttonAccept, graphicsThread, accessThread, fontThread, soundThread, result, reserved.copyOf())

    override fun toString(): String = "UtilityDialogCommon { size: $size, language: $language, button_accept: $buttonAccept, graphics_thread: $graphicsThread, access_thread: $accessThread, font_thread: $fontThread, sound_thread: $soundThread, result: $result, reserved: ${reserved.asList()} }"

    public companion object
}

public open class UtilityNetconfAdhoc(
    public var name: UByteArray,
    public var timeout: UInt,
) {
    public open fun clone(): UtilityNetconfAdhoc = UtilityNetconfAdhoc(name.copyOf(), timeout)

    override fun toString(): String = "UtilityNetconfAdhoc { name: ${name.asList()}, timeout: $timeout }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UtilityNetconfAdhoc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UtilityNetconfAdhoc",
                    fields =
                        listOf(
                            FieldSpec("name", 8L, 1L),
                            FieldSpec("timeout", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UtilityNetconfAdhoc(
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr, value.name)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.timeout)
                },
            )

        public fun typeLayout(): StructTypeLayout<UtilityNetconfAdhoc> = TYPE_LAYOUT
    }
}

public open class UtilityNetconfData internal constructor(
    public var base: UtilityDialogCommon,
    public var action: UtilityNetconfAction,
    adhocparamCtorArg: MutPtr,
    public var hotspot: Int,
    public var hotspotConnected: Int,
    public var wifisp: Int,
) {
    public var adhocparam: MutPtr = adhocparamCtorArg
        internal set

    public open fun clone(): UtilityNetconfData = UtilityNetconfData(base, action, adhocparam, hotspot, hotspotConnected, wifisp)

    override fun toString(): String = "UtilityNetconfData { base: $base, action: $action, adhocparam: $adhocparam, hotspot: $hotspot, hotspot_connected: $hotspotConnected, wifisp: $wifisp }"

    public companion object {
        public operator fun invoke(
            base: UtilityDialogCommon,
            action: UtilityNetconfAction,
            adhocparam: MutPtr,
            hotspot: Int,
            hotspotConnected: Int,
            wifisp: Int,
        ): UtilityNetconfData =
            UtilityNetconfData(
                base = base,
                action = action,
                adhocparamCtorArg = adhocparam,
                hotspot = hotspot,
                hotspotConnected = hotspotConnected,
                wifisp = wifisp,
            )
    }
}

public open class UtilitySavedataFileData internal constructor(
    bufCtorArg: MutPtr,
    public var bufSize: Usize,
    public var size: Usize,
    public var unknown: Int,
) {
    public var buf: MutPtr = bufCtorArg
        internal set

    public open fun clone(): UtilitySavedataFileData = UtilitySavedataFileData(buf, bufSize, size, unknown)

    override fun toString(): String = "UtilitySavedataFileData { buf: $buf, buf_size: $bufSize, size: $size, unknown: $unknown }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UtilitySavedataFileData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UtilitySavedataFileData",
                    fields =
                        listOf(
                            FieldSpec("buf", 8L, 8L),
                            FieldSpec("bufSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("unknown", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UtilitySavedataFileData(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufSize")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unknown")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.buf)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bufSize"), value.bufSize)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unknown"), value.unknown)
                },
            )

        public fun typeLayout(): StructTypeLayout<UtilitySavedataFileData> = TYPE_LAYOUT

        public operator fun invoke(
            buf: MutPtr,
            bufSize: Usize,
            size: Usize,
            unknown: Int,
        ): UtilitySavedataFileData =
            UtilitySavedataFileData(
                bufCtorArg = buf,
                bufSize = bufSize,
                size = size,
                unknown = unknown,
            )
    }
}

public open class UtilitySavedataListSaveNewData internal constructor(
    public var icon0: UtilitySavedataFileData,
    titleCtorArg: MutPtr,
) {
    public var title: MutPtr = titleCtorArg
        internal set

    public open fun clone(): UtilitySavedataListSaveNewData = UtilitySavedataListSaveNewData(icon0, title)

    override fun toString(): String = "UtilitySavedataListSaveNewData { icon0: $icon0, title: $title }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UtilitySavedataListSaveNewData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UtilitySavedataListSaveNewData",
                    fields =
                        listOf(
                            FieldSpec("icon0", UtilitySavedataFileData.typeLayout().sizeBytes, UtilitySavedataFileData.typeLayout().alignBytes),
                            FieldSpec("title", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UtilitySavedataListSaveNewData(
                        (UtilitySavedataFileData.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("icon0")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("title")),
                    )
                },
                { addr, value ->
                    (UtilitySavedataFileData.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("icon0"), value.icon0)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("title"), value.title)
                },
            )

        public fun typeLayout(): StructTypeLayout<UtilitySavedataListSaveNewData> = TYPE_LAYOUT

        public operator fun invoke(
            icon0: UtilitySavedataFileData,
            title: MutPtr,
        ): UtilitySavedataListSaveNewData =
            UtilitySavedataListSaveNewData(
                icon0 = icon0,
                titleCtorArg = title,
            )
    }
}

public open class UtilityGameSharingParams internal constructor(
    public var base: UtilityDialogCommon,
    public var unknown1: Int,
    public var unknown2: Int,
    public var name: UByteArray,
    public var unknown3: Int,
    public var unknown4: Int,
    public var unknown5: Int,
    public var result: Int,
    filepathCtorArg: MutPtr,
    public var mode: UtilityGameSharingMode,
    public var datatype: UtilityGameSharingDataType,
    dataCtorArg: MutPtr,
    public var datasize: UInt,
) {
    public var filepath: MutPtr = filepathCtorArg
        internal set

    public var data: MutPtr = dataCtorArg
        internal set

    public open fun clone(): UtilityGameSharingParams = UtilityGameSharingParams(base, unknown1, unknown2, name.copyOf(), unknown3, unknown4, unknown5, result, filepath, mode, datatype, data, datasize)

    override fun toString(): String = "UtilityGameSharingParams { base: $base, unknown1: $unknown1, unknown2: $unknown2, name: ${name.asList()}, unknown3: $unknown3, unknown4: $unknown4, unknown5: $unknown5, result: $result, filepath: $filepath, mode: $mode, datatype: $datatype, data: $data, datasize: $datasize }"

    public companion object {
        public operator fun invoke(
            base: UtilityDialogCommon,
            unknown1: Int,
            unknown2: Int,
            name: UByteArray,
            unknown3: Int,
            unknown4: Int,
            unknown5: Int,
            result: Int,
            filepath: MutPtr,
            mode: UtilityGameSharingMode,
            datatype: UtilityGameSharingDataType,
            data: MutPtr,
            datasize: UInt,
        ): UtilityGameSharingParams =
            UtilityGameSharingParams(
                base = base,
                unknown1 = unknown1,
                unknown2 = unknown2,
                name = name,
                unknown3 = unknown3,
                unknown4 = unknown4,
                unknown5 = unknown5,
                result = result,
                filepathCtorArg = filepath,
                mode = mode,
                datatype = datatype,
                dataCtorArg = data,
                datasize = datasize,
            )
    }
}

public open class UtilityHtmlViewerParam internal constructor(
    public var base: UtilityDialogCommon,
    memaddrCtorArg: MutPtr,
    public var memsize: UInt,
    public var unknown1: Int,
    public var unknown2: Int,
    initialurlCtorArg: MutPtr,
    public var numtabs: UInt,
    public var interfacemode: UtilityHtmlViewerInterfaceMode,
    public var options: Int,
    dldirnameCtorArg: MutPtr,
    dlfilenameCtorArg: MutPtr,
    uldirnameCtorArg: MutPtr,
    ulfilenameCtorArg: MutPtr,
    public var cookiemode: UtilityHtmlViewerCookieMode,
    public var unknown3: UInt,
    homeurlCtorArg: MutPtr,
    public var textsize: UtilityHtmlViewerTextSize,
    public var displaymode: UtilityHtmlViewerDisplayMode,
    public var connectmode: UtilityHtmlViewerConnectMode,
    public var disconnectmode: UtilityHtmlViewerDisconnectMode,
    public var memused: UInt,
    public var unknown4: IntArray,
) {
    public var memaddr: MutPtr = memaddrCtorArg
        internal set

    public var initialurl: MutPtr = initialurlCtorArg
        internal set

    public var dldirname: MutPtr = dldirnameCtorArg
        internal set

    public var dlfilename: MutPtr = dlfilenameCtorArg
        internal set

    public var uldirname: MutPtr = uldirnameCtorArg
        internal set

    public var ulfilename: MutPtr = ulfilenameCtorArg
        internal set

    public var homeurl: MutPtr = homeurlCtorArg
        internal set

    public open fun clone(): UtilityHtmlViewerParam = UtilityHtmlViewerParam(base, memaddr, memsize, unknown1, unknown2, initialurl, numtabs, interfacemode, options, dldirname, dlfilename, uldirname, ulfilename, cookiemode, unknown3, homeurl, textsize, displaymode, connectmode, disconnectmode, memused, unknown4.copyOf())

    override fun toString(): String = "UtilityHtmlViewerParam { base: $base, memaddr: $memaddr, memsize: $memsize, unknown1: $unknown1, unknown2: $unknown2, initialurl: $initialurl, numtabs: $numtabs, interfacemode: $interfacemode, options: $options, dldirname: $dldirname, dlfilename: $dlfilename, uldirname: $uldirname, ulfilename: $ulfilename, cookiemode: $cookiemode, unknown3: $unknown3, homeurl: $homeurl, textsize: $textsize, displaymode: $displaymode, connectmode: $connectmode, disconnectmode: $disconnectmode, memused: $memused, unknown4: ${unknown4.asList()} }"

    public companion object {
        public operator fun invoke(
            base: UtilityDialogCommon,
            memaddr: MutPtr,
            memsize: UInt,
            unknown1: Int,
            unknown2: Int,
            initialurl: MutPtr,
            numtabs: UInt,
            interfacemode: UtilityHtmlViewerInterfaceMode,
            options: Int,
            dldirname: MutPtr,
            dlfilename: MutPtr,
            uldirname: MutPtr,
            ulfilename: MutPtr,
            cookiemode: UtilityHtmlViewerCookieMode,
            unknown3: UInt,
            homeurl: MutPtr,
            textsize: UtilityHtmlViewerTextSize,
            displaymode: UtilityHtmlViewerDisplayMode,
            connectmode: UtilityHtmlViewerConnectMode,
            disconnectmode: UtilityHtmlViewerDisconnectMode,
            memused: UInt,
            unknown4: IntArray,
        ): UtilityHtmlViewerParam =
            UtilityHtmlViewerParam(
                base = base,
                memaddrCtorArg = memaddr,
                memsize = memsize,
                unknown1 = unknown1,
                unknown2 = unknown2,
                initialurlCtorArg = initialurl,
                numtabs = numtabs,
                interfacemode = interfacemode,
                options = options,
                dldirnameCtorArg = dldirname,
                dlfilenameCtorArg = dlfilename,
                uldirnameCtorArg = uldirname,
                ulfilenameCtorArg = ulfilename,
                cookiemode = cookiemode,
                unknown3 = unknown3,
                homeurlCtorArg = homeurl,
                textsize = textsize,
                displaymode = displaymode,
                connectmode = connectmode,
                disconnectmode = disconnectmode,
                memused = memused,
                unknown4 = unknown4,
            )
    }
}

public open class SceUtilityOskData internal constructor(
    public var unk00: Int,
    public var unk04: Int,
    public var language: SceUtilityOskInputLanguage,
    public var unk12: Int,
    public var inputtype: SceUtilityOskInputType,
    public var lines: Int,
    public var unk24: Int,
    descCtorArg: MutPtr,
    intextCtorArg: MutPtr,
    public var outtextlength: Int,
    outtextCtorArg: MutPtr,
    public var result: SceUtilityOskResult,
    public var outtextlimit: Int,
) {
    public var desc: MutPtr = descCtorArg
        internal set

    public var intext: MutPtr = intextCtorArg
        internal set

    public var outtext: MutPtr = outtextCtorArg
        internal set

    public open fun clone(): SceUtilityOskData = SceUtilityOskData(unk00, unk04, language, unk12, inputtype, lines, unk24, desc, intext, outtextlength, outtext, result, outtextlimit)

    override fun toString(): String = "SceUtilityOskData { unk_00: $unk00, unk_04: $unk04, language: $language, unk_12: $unk12, inputtype: $inputtype, lines: $lines, unk_24: $unk24, desc: $desc, intext: $intext, outtextlength: $outtextlength, outtext: $outtext, result: $result, outtextlimit: $outtextlimit }"

    public companion object {
        public operator fun invoke(
            unk00: Int,
            unk04: Int,
            language: SceUtilityOskInputLanguage,
            unk12: Int,
            inputtype: SceUtilityOskInputType,
            lines: Int,
            unk24: Int,
            desc: MutPtr,
            intext: MutPtr,
            outtextlength: Int,
            outtext: MutPtr,
            result: SceUtilityOskResult,
            outtextlimit: Int,
        ): SceUtilityOskData =
            SceUtilityOskData(
                unk00 = unk00,
                unk04 = unk04,
                language = language,
                unk12 = unk12,
                inputtype = inputtype,
                lines = lines,
                unk24 = unk24,
                descCtorArg = desc,
                intextCtorArg = intext,
                outtextlength = outtextlength,
                outtextCtorArg = outtext,
                result = result,
                outtextlimit = outtextlimit,
            )
    }
}

public open class SceUtilityOskParams internal constructor(
    public var base: UtilityDialogCommon,
    public var datacount: Int,
    dataCtorArg: MutPtr,
    public var state: SceUtilityOskState,
    public var unk60: Int,
) {
    public var data: MutPtr = dataCtorArg
        internal set

    public open fun clone(): SceUtilityOskParams = SceUtilityOskParams(base, datacount, data, state, unk60)

    override fun toString(): String = "SceUtilityOskParams { base: $base, datacount: $datacount, data: $data, state: $state, unk_60: $unk60 }"

    public companion object {
        public operator fun invoke(
            base: UtilityDialogCommon,
            datacount: Int,
            data: MutPtr,
            state: SceUtilityOskState,
            unk60: Int,
        ): SceUtilityOskParams =
            SceUtilityOskParams(
                base = base,
                datacount = datacount,
                dataCtorArg = data,
                state = state,
                unk60 = unk60,
            )
    }
}

public open class SceNetMallocStat(
    public var pool: Int,
    public var maximum: Int,
    public var free: Int,
) {
    public open fun clone(): SceNetMallocStat = SceNetMallocStat(pool, maximum, free)

    override fun toString(): String = "SceNetMallocStat { pool: $pool, maximum: $maximum, free: $free }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetMallocStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetMallocStat",
                    fields =
                        listOf(
                            FieldSpec("pool", 4L, 4L),
                            FieldSpec("maximum", 4L, 4L),
                            FieldSpec("free", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetMallocStat(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.pool)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.maximum)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.free)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetMallocStat> = TYPE_LAYOUT
    }
}

public open class SceNetAdhocctlAdhocId(
    public var unknown: Int,
    public var adhocId: UByteArray,
    public var unk: UByteArray,
) {
    public open fun clone(): SceNetAdhocctlAdhocId = SceNetAdhocctlAdhocId(unknown, adhocId.copyOf(), unk.copyOf())

    override fun toString(): String = "SceNetAdhocctlAdhocId { unknown: $unknown, adhoc_id: ${adhocId.asList()}, unk: ${unk.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetAdhocctlAdhocId> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetAdhocctlAdhocId",
                    fields =
                        listOf(
                            FieldSpec("unknown", 4L, 4L),
                            FieldSpec("adhocId", 9L, 1L),
                            FieldSpec("unk", 3L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetAdhocctlAdhocId(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(9)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(3)).readNative(addr + 13L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.unknown)
                    (PrimitiveArrayLayouts.uByteArray(9)).writeNative(addr + 4L, value.adhocId)
                    (PrimitiveArrayLayouts.uByteArray(3)).writeNative(addr + 13L, value.unk)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetAdhocctlAdhocId> = TYPE_LAYOUT
    }
}

public open class SceNetAdhocctlScanInfo internal constructor(
    nextCtorArg: MutPtr,
    public var channel: Int,
    public var name: UByteArray,
    public var bssid: UByteArray,
    public var unknown: UByteArray,
    public var unknown2: Int,
) {
    public var next: MutPtr = nextCtorArg
        internal set

    public open fun clone(): SceNetAdhocctlScanInfo = SceNetAdhocctlScanInfo(next, channel, name.copyOf(), bssid.copyOf(), unknown.copyOf(), unknown2)

    override fun toString(): String = "SceNetAdhocctlScanInfo { next: $next, channel: $channel, name: ${name.asList()}, bssid: ${bssid.asList()}, unknown: ${unknown.asList()}, unknown2: $unknown2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetAdhocctlScanInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetAdhocctlScanInfo",
                    fields =
                        listOf(
                            FieldSpec("next", 8L, 8L),
                            FieldSpec("channel", 4L, 4L),
                            FieldSpec("name", 8L, 1L),
                            FieldSpec("bssid", 6L, 1L),
                            FieldSpec("unknown", 2L, 1L),
                            FieldSpec("unknown2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetAdhocctlScanInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uByteArray(2)).readNative(addr + 26L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.next)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.channel)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 12L, value.name)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 20L, value.bssid)
                    (PrimitiveArrayLayouts.uByteArray(2)).writeNative(addr + 26L, value.unknown)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.unknown2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetAdhocctlScanInfo> = TYPE_LAYOUT

        public operator fun invoke(
            next: MutPtr,
            channel: Int,
            name: UByteArray,
            bssid: UByteArray,
            unknown: UByteArray,
            unknown2: Int,
        ): SceNetAdhocctlScanInfo =
            SceNetAdhocctlScanInfo(
                nextCtorArg = next,
                channel = channel,
                name = name,
                bssid = bssid,
                unknown = unknown,
                unknown2 = unknown2,
            )
    }
}

public open class SceNetAdhocctlGameModeInfo(
    public var count: Int,
    public var macs: List<UByteArray>,
) {
    public open fun clone(): SceNetAdhocctlGameModeInfo = SceNetAdhocctlGameModeInfo(count, macs)

    override fun toString(): String = "SceNetAdhocctlGameModeInfo { count: $count, macs: $macs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetAdhocctlGameModeInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetAdhocctlGameModeInfo",
                    fields =
                        listOf(
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("macs", 96L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetAdhocctlGameModeInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(6), 16)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.count)
                    (fixedListTypeLayout(PrimitiveArrayLayouts.uByteArray(6), 16)).writeNative(addr + 4L, value.macs)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetAdhocctlGameModeInfo> = TYPE_LAYOUT
    }
}

public open class SceNetAdhocPtpStat internal constructor(
    nextCtorArg: MutPtr,
    public var ptpId: Int,
    public var mac: UByteArray,
    public var peermac: UByteArray,
    public var port: UShort,
    public var peerport: UShort,
    public var sentData: UInt,
    public var rcvdData: UInt,
    public var state: ScePspnetAdhocPtpState,
) {
    public var next: MutPtr = nextCtorArg
        internal set

    public open fun clone(): SceNetAdhocPtpStat = SceNetAdhocPtpStat(next, ptpId, mac.copyOf(), peermac.copyOf(), port, peerport, sentData, rcvdData, state)

    override fun toString(): String = "SceNetAdhocPtpStat { next: $next, ptp_id: $ptpId, mac: ${mac.asList()}, peermac: ${peermac.asList()}, port: $port, peerport: $peerport, sent_data: $sentData, rcvd_data: $rcvdData, state: $state }"

    public companion object {
        public operator fun invoke(
            next: MutPtr,
            ptpId: Int,
            mac: UByteArray,
            peermac: UByteArray,
            port: UShort,
            peerport: UShort,
            sentData: UInt,
            rcvdData: UInt,
            state: ScePspnetAdhocPtpState,
        ): SceNetAdhocPtpStat =
            SceNetAdhocPtpStat(
                nextCtorArg = next,
                ptpId = ptpId,
                mac = mac,
                peermac = peermac,
                port = port,
                peerport = peerport,
                sentData = sentData,
                rcvdData = rcvdData,
                state = state,
            )
    }
}

public open class SceNetAdhocPdpStat internal constructor(
    nextCtorArg: MutPtr,
    public var pdpId: Int,
    public var mac: UByteArray,
    public var port: UShort,
    public var rcvdData: UInt,
) {
    public var next: MutPtr = nextCtorArg
        internal set

    public open fun clone(): SceNetAdhocPdpStat = SceNetAdhocPdpStat(next, pdpId, mac.copyOf(), port, rcvdData)

    override fun toString(): String = "SceNetAdhocPdpStat { next: $next, pdp_id: $pdpId, mac: ${mac.asList()}, port: $port, rcvd_data: $rcvdData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetAdhocPdpStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetAdhocPdpStat",
                    fields =
                        listOf(
                            FieldSpec("next", 8L, 8L),
                            FieldSpec("pdpId", 4L, 4L),
                            FieldSpec("mac", 6L, 1L),
                            FieldSpec("port", 2L, 2L),
                            FieldSpec("rcvdData", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetAdhocPdpStat(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 12L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.next)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.pdpId)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 12L, value.mac)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.port)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.rcvdData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetAdhocPdpStat> = TYPE_LAYOUT

        public operator fun invoke(
            next: MutPtr,
            pdpId: Int,
            mac: UByteArray,
            port: UShort,
            rcvdData: UInt,
        ): SceNetAdhocPdpStat =
            SceNetAdhocPdpStat(
                nextCtorArg = next,
                pdpId = pdpId,
                mac = mac,
                port = port,
                rcvdData = rcvdData,
            )
    }
}

public open class AdhocPoolStat(
    public var size: Int,
    public var maxsize: Int,
    public var freesize: Int,
) {
    public open fun clone(): AdhocPoolStat = AdhocPoolStat(size, maxsize, freesize)

    override fun toString(): String = "AdhocPoolStat { size: $size, maxsize: $maxsize, freesize: $freesize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AdhocPoolStat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AdhocPoolStat",
                    fields =
                        listOf(
                            FieldSpec("size", 4L, 4L),
                            FieldSpec("maxsize", 4L, 4L),
                            FieldSpec("freesize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AdhocPoolStat(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.size)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.maxsize)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.freesize)
                },
            )

        public fun typeLayout(): StructTypeLayout<AdhocPoolStat> = TYPE_LAYOUT
    }
}

public open class GeContext(
    public var context: UIntArray,
) {
    public open fun clone(): GeContext = GeContext(context.copyOf())

    override fun toString(): String = "GeContext { context: ${context.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<GeContext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "GeContext",
                    fields =
                        listOf(
                            FieldSpec("context", 2048L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    GeContext(
                        (PrimitiveArrayLayouts.uIntArray(512)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(512)).writeNative(addr, value.context)
                },
            )

        public fun typeLayout(): StructTypeLayout<GeContext> = TYPE_LAYOUT
    }
}

public open class SceKernelUtilsSha1Context(
    public var h: UIntArray,
    public var usRemains: UShort,
    public var usComputed: UShort,
    public var ullTotalLen: ULong,
    public var buf: UByteArray,
) {
    public open fun clone(): SceKernelUtilsSha1Context = SceKernelUtilsSha1Context(h.copyOf(), usRemains, usComputed, ullTotalLen, buf.copyOf())

    override fun toString(): String = "SceKernelUtilsSha1Context { h: ${h.asList()}, us_remains: $usRemains, us_computed: $usComputed, ull_total_len: $ullTotalLen, buf: ${buf.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelUtilsSha1Context> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelUtilsSha1Context",
                    fields =
                        listOf(
                            FieldSpec("h", 20L, 4L),
                            FieldSpec("usRemains", 2L, 2L),
                            FieldSpec("usComputed", 2L, 2L),
                            FieldSpec("ullTotalLen", 8L, 8L),
                            FieldSpec("buf", 64L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelUtilsSha1Context(
                        (PrimitiveArrayLayouts.uIntArray(5)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(5)).writeNative(addr, value.h)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.usRemains)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.usComputed)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ullTotalLen)
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr + 32L, value.buf)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelUtilsSha1Context> = TYPE_LAYOUT
    }
}

public open class SceKernelUtilsMt19937Context(
    public var count: UInt,
    public var state: UIntArray,
) {
    public open fun clone(): SceKernelUtilsMt19937Context = SceKernelUtilsMt19937Context(count, state.copyOf())

    override fun toString(): String = "SceKernelUtilsMt19937Context { count: $count, state: ${state.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelUtilsMt19937Context> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelUtilsMt19937Context",
                    fields =
                        listOf(
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("state", 2496L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelUtilsMt19937Context(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveArrayLayouts.uIntArray(624)).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.count)
                    (PrimitiveArrayLayouts.uIntArray(624)).writeNative(addr + 4L, value.state)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelUtilsMt19937Context> = TYPE_LAYOUT
    }
}

public open class SceKernelUtilsMd5Context(
    public var h: UIntArray,
    public var pad: UInt,
    public var usRemains: UShort,
    public var usComputed: UShort,
    public var ullTotalLen: ULong,
    public var buf: UByteArray,
) {
    public open fun clone(): SceKernelUtilsMd5Context = SceKernelUtilsMd5Context(h.copyOf(), pad, usRemains, usComputed, ullTotalLen, buf.copyOf())

    override fun toString(): String = "SceKernelUtilsMd5Context { h: ${h.asList()}, pad: $pad, us_remains: $usRemains, us_computed: $usComputed, ull_total_len: $ullTotalLen, buf: ${buf.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceKernelUtilsMd5Context> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceKernelUtilsMd5Context",
                    fields =
                        listOf(
                            FieldSpec("h", 16L, 4L),
                            FieldSpec("pad", 4L, 4L),
                            FieldSpec("usRemains", 2L, 2L),
                            FieldSpec("usComputed", 2L, 2L),
                            FieldSpec("ullTotalLen", 8L, 8L),
                            FieldSpec("buf", 64L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceKernelUtilsMd5Context(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.U16).readNative(addr + 22L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.h)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pad)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.usRemains)
                    (PrimitiveLayouts.U16).writeNative(addr + 22L, value.usComputed)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.ullTotalLen)
                    (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr + 32L, value.buf)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceKernelUtilsMd5Context> = TYPE_LAYOUT
    }
}

public open class SceIoDirent internal constructor(
    public var dStat: SceIoStat,
    public var dName: UByteArray,
    dPrivateCtorArg: MutPtr,
    public var dummy: Int,
) {
    public var dPrivate: MutPtr = dPrivateCtorArg
        internal set

    public open fun clone(): SceIoDirent = SceIoDirent(dStat, dName.copyOf(), dPrivate, dummy)

    override fun toString(): String = "SceIoDirent { d_stat: $dStat, d_name: ${dName.asList()}, d_private: $dPrivate, dummy: $dummy }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceIoDirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceIoDirent",
                    fields =
                        listOf(
                            FieldSpec("dStat", 88L, 8L),
                            FieldSpec("dName", 256L, 1L),
                            FieldSpec("dPrivate", 8L, 8L),
                            FieldSpec("dummy", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceIoDirent(
                        (SceIoStat.typeLayout()).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 88L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 344L),
                        (PrimitiveLayouts.I32).readNative(addr + 352L),
                    )
                },
                { addr, value ->
                    (SceIoStat.typeLayout()).writeNative(addr, value.dStat)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 88L, value.dName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 344L, value.dPrivate)
                    (PrimitiveLayouts.I32).writeNative(addr + 352L, value.dummy)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceIoDirent> = TYPE_LAYOUT

        public operator fun invoke(
            dStat: SceIoStat,
            dName: UByteArray,
            dPrivate: MutPtr,
            dummy: Int,
        ): SceIoDirent =
            SceIoDirent(
                dStat = dStat,
                dName = dName,
                dPrivateCtorArg = dPrivate,
                dummy = dummy,
            )
    }
}

public open class ScePspFRect(
    public var x: Float,
    public var y: Float,
    public var w: Float,
    public var h: Float,
) {
    public open fun clone(): ScePspFRect = ScePspFRect(x, y, w, h)

    override fun toString(): String = "ScePspFRect { x: $x, y: $y, w: $w, h: $h }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFRect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFRect",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("w", 4L, 4L),
                            FieldSpec("h", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspFRect(
                        (PrimitiveLayouts.F32).readNative(addr),
                        (PrimitiveLayouts.F32).readNative(addr + 4L),
                        (PrimitiveLayouts.F32).readNative(addr + 8L),
                        (PrimitiveLayouts.F32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F32).writeNative(addr, value.x)
                    (PrimitiveLayouts.F32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.F32).writeNative(addr + 8L, value.w)
                    (PrimitiveLayouts.F32).writeNative(addr + 12L, value.h)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFRect> = TYPE_LAYOUT
    }
}

public open class ScePspFVector3(
    public var x: Float,
    public var y: Float,
    public var z: Float,
) {
    public open fun clone(): ScePspFVector3 = ScePspFVector3(x, y, z)

    override fun toString(): String = "ScePspFVector3 { x: $x, y: $y, z: $z }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFVector3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFVector3",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("z", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    ScePspFVector3(
                        (PrimitiveLayouts.F32).readNative(addr),
                        (PrimitiveLayouts.F32).readNative(addr + 4L),
                        (PrimitiveLayouts.F32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F32).writeNative(addr, value.x)
                    (PrimitiveLayouts.F32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.F32).writeNative(addr + 8L, value.z)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFVector3> = TYPE_LAYOUT
    }
}

public open class ScePspFVector4(
    public var x: Float,
    public var y: Float,
    public var z: Float,
    public var w: Float,
) {
    public open fun clone(): ScePspFVector4 = ScePspFVector4(x, y, z, w)

    override fun toString(): String = "ScePspFVector4 { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFVector4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFVector4",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("z", 4L, 4L),
                            FieldSpec("w", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    ScePspFVector4(
                        (PrimitiveLayouts.F32).readNative(addr),
                        (PrimitiveLayouts.F32).readNative(addr + 4L),
                        (PrimitiveLayouts.F32).readNative(addr + 8L),
                        (PrimitiveLayouts.F32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F32).writeNative(addr, value.x)
                    (PrimitiveLayouts.F32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.F32).writeNative(addr + 8L, value.z)
                    (PrimitiveLayouts.F32).writeNative(addr + 12L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFVector4> = TYPE_LAYOUT
    }
}

public open class ScePspFVector4Unaligned(
    public var x: Float,
    public var y: Float,
    public var z: Float,
    public var w: Float,
) {
    public open fun clone(): ScePspFVector4Unaligned = ScePspFVector4Unaligned(x, y, z, w)

    override fun toString(): String = "ScePspFVector4Unaligned { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFVector4Unaligned> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFVector4Unaligned",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                            FieldSpec("z", 4L, 4L),
                            FieldSpec("w", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspFVector4Unaligned(
                        (PrimitiveLayouts.F32).readNative(addr),
                        (PrimitiveLayouts.F32).readNative(addr + 4L),
                        (PrimitiveLayouts.F32).readNative(addr + 8L),
                        (PrimitiveLayouts.F32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F32).writeNative(addr, value.x)
                    (PrimitiveLayouts.F32).writeNative(addr + 4L, value.y)
                    (PrimitiveLayouts.F32).writeNative(addr + 8L, value.z)
                    (PrimitiveLayouts.F32).writeNative(addr + 12L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFVector4Unaligned> = TYPE_LAYOUT
    }
}

public open class ScePspFVector2(
    public var x: Float,
    public var y: Float,
) {
    public open fun clone(): ScePspFVector2 = ScePspFVector2(x, y)

    override fun toString(): String = "ScePspFVector2 { x: $x, y: $y }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFVector2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFVector2",
                    fields =
                        listOf(
                            FieldSpec("x", 4L, 4L),
                            FieldSpec("y", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspFVector2(
                        (PrimitiveLayouts.F32).readNative(addr),
                        (PrimitiveLayouts.F32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.F32).writeNative(addr, value.x)
                    (PrimitiveLayouts.F32).writeNative(addr + 4L, value.y)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFVector2> = TYPE_LAYOUT
    }
}

public open class ScePspFMatrix2(
    public var x: ScePspFVector2,
    public var y: ScePspFVector2,
) {
    public open fun clone(): ScePspFMatrix2 = ScePspFMatrix2(x, y)

    override fun toString(): String = "ScePspFMatrix2 { x: $x, y: $y }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFMatrix2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFMatrix2",
                    fields =
                        listOf(
                            FieldSpec("x", 8L, 4L),
                            FieldSpec("y", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspFMatrix2(
                        (ScePspFVector2.typeLayout()).readNative(addr),
                        (ScePspFVector2.typeLayout()).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (ScePspFVector2.typeLayout()).writeNative(addr, value.x)
                    (ScePspFVector2.typeLayout()).writeNative(addr + 8L, value.y)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFMatrix2> = TYPE_LAYOUT
    }
}

public open class ScePspFMatrix3(
    public var x: ScePspFVector3,
    public var y: ScePspFVector3,
    public var z: ScePspFVector3,
) {
    public open fun clone(): ScePspFMatrix3 = ScePspFMatrix3(x, y, z)

    override fun toString(): String = "ScePspFMatrix3 { x: $x, y: $y, z: $z }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFMatrix3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFMatrix3",
                    fields =
                        listOf(
                            FieldSpec("x", 16L, 16L),
                            FieldSpec("y", 16L, 16L),
                            FieldSpec("z", 16L, 16L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspFMatrix3(
                        (ScePspFVector3.typeLayout()).readNative(addr),
                        (ScePspFVector3.typeLayout()).readNative(addr + 16L),
                        (ScePspFVector3.typeLayout()).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (ScePspFVector3.typeLayout()).writeNative(addr, value.x)
                    (ScePspFVector3.typeLayout()).writeNative(addr + 16L, value.y)
                    (ScePspFVector3.typeLayout()).writeNative(addr + 32L, value.z)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFMatrix3> = TYPE_LAYOUT
    }
}

public open class ScePspFMatrix4(
    public var x: ScePspFVector4,
    public var y: ScePspFVector4,
    public var z: ScePspFVector4,
    public var w: ScePspFVector4,
) {
    public open fun clone(): ScePspFMatrix4 = ScePspFMatrix4(x, y, z, w)

    override fun toString(): String = "ScePspFMatrix4 { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFMatrix4> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFMatrix4",
                    fields =
                        listOf(
                            FieldSpec("x", 16L, 16L),
                            FieldSpec("y", 16L, 16L),
                            FieldSpec("z", 16L, 16L),
                            FieldSpec("w", 16L, 16L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    ScePspFMatrix4(
                        (ScePspFVector4.typeLayout()).readNative(addr),
                        (ScePspFVector4.typeLayout()).readNative(addr + 16L),
                        (ScePspFVector4.typeLayout()).readNative(addr + 32L),
                        (ScePspFVector4.typeLayout()).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (ScePspFVector4.typeLayout()).writeNative(addr, value.x)
                    (ScePspFVector4.typeLayout()).writeNative(addr + 16L, value.y)
                    (ScePspFVector4.typeLayout()).writeNative(addr + 32L, value.z)
                    (ScePspFVector4.typeLayout()).writeNative(addr + 48L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFMatrix4> = TYPE_LAYOUT
    }
}

public open class ScePspFMatrix4Unaligned(
    public var x: ScePspFVector4,
    public var y: ScePspFVector4,
    public var z: ScePspFVector4,
    public var w: ScePspFVector4,
) {
    public open fun clone(): ScePspFMatrix4Unaligned = ScePspFMatrix4Unaligned(x, y, z, w)

    override fun toString(): String = "ScePspFMatrix4Unaligned { x: $x, y: $y, z: $z, w: $w }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ScePspFMatrix4Unaligned> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ScePspFMatrix4Unaligned",
                    fields =
                        listOf(
                            FieldSpec("x", 16L, 16L),
                            FieldSpec("y", 16L, 16L),
                            FieldSpec("z", 16L, 16L),
                            FieldSpec("w", 16L, 16L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ScePspFMatrix4Unaligned(
                        (ScePspFVector4.typeLayout()).readNative(addr),
                        (ScePspFVector4.typeLayout()).readNative(addr + 16L),
                        (ScePspFVector4.typeLayout()).readNative(addr + 32L),
                        (ScePspFVector4.typeLayout()).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (ScePspFVector4.typeLayout()).writeNative(addr, value.x)
                    (ScePspFVector4.typeLayout()).writeNative(addr + 16L, value.y)
                    (ScePspFVector4.typeLayout()).writeNative(addr + 32L, value.z)
                    (ScePspFVector4.typeLayout()).writeNative(addr + 48L, value.w)
                },
            )

        public fun typeLayout(): StructTypeLayout<ScePspFMatrix4Unaligned> = TYPE_LAYOUT
    }
}

public open class ScePspVector3(
    public var fv: ScePspFVector3? = null,
    public var iv: ScePspIVector3? = null,
    public var f: FloatArray? = null,
    public var i: IntArray? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<ScePspVector3> =
            object : TypeLayout<ScePspVector3> {
                override val alignBytes: Long = listOf((ScePspFVector3.typeLayout()).alignBytes, (ScePspIVector3.typeLayout()).alignBytes, (PrimitiveArrayLayouts.floatArray(3)).alignBytes, (PrimitiveArrayLayouts.intArray(3)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((ScePspFVector3.typeLayout()).sizeBytes, (ScePspIVector3.typeLayout()).sizeBytes, (PrimitiveArrayLayouts.floatArray(3)).sizeBytes, (PrimitiveArrayLayouts.intArray(3)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): ScePspVector3 =
                    ScePspVector3(fv = (ScePspFVector3.typeLayout()).readNative(addr), iv = (ScePspIVector3.typeLayout()).readNative(addr), f = (PrimitiveArrayLayouts.floatArray(3)).readNative(addr), i = (PrimitiveArrayLayouts.intArray(3)).readNative(addr))
                override fun writeNative(addr: Long, value: ScePspVector3) {
                    value.fv?.let { (ScePspFVector3.typeLayout()).writeNative(addr, it) }
                    value.iv?.let { (ScePspIVector3.typeLayout()).writeNative(addr, it) }
                    value.f?.let { (PrimitiveArrayLayouts.floatArray(3)).writeNative(addr, it) }
                    value.i?.let { (PrimitiveArrayLayouts.intArray(3)).writeNative(addr, it) }
                }
            }
    }
}

public open class ScePspVector4(
    public var fv: ScePspFVector4? = null,
    public var iv: ScePspIVector4? = null,
    public var qw: U128? = null,
    public var f: FloatArray? = null,
    public var i: IntArray? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<ScePspVector4> =
            object : TypeLayout<ScePspVector4> {
                override val alignBytes: Long = listOf((ScePspFVector4.typeLayout()).alignBytes, (ScePspIVector4.typeLayout()).alignBytes, (PrimitiveLayouts.U128).alignBytes, (PrimitiveArrayLayouts.floatArray(4)).alignBytes, (PrimitiveArrayLayouts.intArray(4)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((ScePspFVector4.typeLayout()).sizeBytes, (ScePspIVector4.typeLayout()).sizeBytes, (PrimitiveLayouts.U128).sizeBytes, (PrimitiveArrayLayouts.floatArray(4)).sizeBytes, (PrimitiveArrayLayouts.intArray(4)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): ScePspVector4 =
                    ScePspVector4(fv = (ScePspFVector4.typeLayout()).readNative(addr), iv = (ScePspIVector4.typeLayout()).readNative(addr), qw = (PrimitiveLayouts.U128).readNative(addr), f = (PrimitiveArrayLayouts.floatArray(4)).readNative(addr), i = (PrimitiveArrayLayouts.intArray(4)).readNative(addr))
                override fun writeNative(addr: Long, value: ScePspVector4) {
                    value.fv?.let { (ScePspFVector4.typeLayout()).writeNative(addr, it) }
                    value.iv?.let { (ScePspIVector4.typeLayout()).writeNative(addr, it) }
                    value.qw?.let { (PrimitiveLayouts.U128).writeNative(addr, it) }
                    value.f?.let { (PrimitiveArrayLayouts.floatArray(4)).writeNative(addr, it) }
                    value.i?.let { (PrimitiveArrayLayouts.intArray(4)).writeNative(addr, it) }
                }
            }
    }
}

public open class ScePspMatrix2(
    public var fm: ScePspFMatrix2? = null,
    public var im: ScePspIMatrix2? = null,
    public var fv: List<ScePspFVector2>? = null,
    public var iv: List<ScePspIVector2>? = null,
    public var v: List<ScePspVector2>? = null,
    public var f: List<FloatArray>? = null,
    public var i: List<IntArray>? = null,
)

public open class ScePspMatrix3(
    public var fm: ScePspFMatrix3? = null,
    public var im: ScePspIMatrix3? = null,
    public var fv: List<ScePspFVector3>? = null,
    public var iv: List<ScePspIVector3>? = null,
    public var v: List<ScePspVector3>? = null,
    public var f: List<FloatArray>? = null,
    public var i: List<IntArray>? = null,
)

public open class ScePspVector2(
    public var fv: ScePspFVector2? = null,
    public var iv: ScePspIVector2? = null,
    public var f: FloatArray? = null,
    public var i: IntArray? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<ScePspVector2> =
            object : TypeLayout<ScePspVector2> {
                override val alignBytes: Long = listOf((ScePspFVector2.typeLayout()).alignBytes, (ScePspIVector2.typeLayout()).alignBytes, (PrimitiveArrayLayouts.floatArray(2)).alignBytes, (PrimitiveArrayLayouts.intArray(2)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((ScePspFVector2.typeLayout()).sizeBytes, (ScePspIVector2.typeLayout()).sizeBytes, (PrimitiveArrayLayouts.floatArray(2)).sizeBytes, (PrimitiveArrayLayouts.intArray(2)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): ScePspVector2 =
                    ScePspVector2(fv = (ScePspFVector2.typeLayout()).readNative(addr), iv = (ScePspIVector2.typeLayout()).readNative(addr), f = (PrimitiveArrayLayouts.floatArray(2)).readNative(addr), i = (PrimitiveArrayLayouts.intArray(2)).readNative(addr))
                override fun writeNative(addr: Long, value: ScePspVector2) {
                    value.fv?.let { (ScePspFVector2.typeLayout()).writeNative(addr, it) }
                    value.iv?.let { (ScePspIVector2.typeLayout()).writeNative(addr, it) }
                    value.f?.let { (PrimitiveArrayLayouts.floatArray(2)).writeNative(addr, it) }
                    value.i?.let { (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, it) }
                }
            }
    }
}

public open class ScePspMatrix4(
    public var fm: ScePspFMatrix4? = null,
    public var im: ScePspIMatrix4? = null,
    public var fv: List<ScePspFVector4>? = null,
    public var iv: List<ScePspIVector4>? = null,
    public var v: List<ScePspVector4>? = null,
    public var f: List<FloatArray>? = null,
    public var i: List<IntArray>? = null,
)

public open class Key(
    public var keyType: KeyType,
    public var name: UByteArray,
    public var nameLen: UInt,
    public var unk2: UInt,
    public var unk3: UInt,
) {
    public open fun clone(): Key = Key(keyType, name.copyOf(), nameLen, unk2, unk3)

    override fun toString(): String = "Key { key_type: $keyType, name: ${name.asList()}, name_len: $nameLen, unk2: $unk2, unk3: $unk3 }"

    public companion object
}

public open class UtilityMsgDialogParams(
    public var base: UtilityDialogCommon,
    public var unknown: Int,
    public var mode: UtilityMsgDialogMode,
    public var errorValue: UInt,
    public var message: UByteArray,
    public var options: Int,
    public var buttonPressed: UtilityMsgDialogPressed,
) {
    public open fun clone(): UtilityMsgDialogParams = UtilityMsgDialogParams(base, unknown, mode, errorValue, message.copyOf(), options, buttonPressed)

    override fun toString(): String = "UtilityMsgDialogParams { base: $base, unknown: $unknown, mode: $mode, error_value: $errorValue, message: ${message.asList()}, options: $options, button_pressed: $buttonPressed }"

    public companion object
}

public open class UtilityNetData(
    public var asUint: UInt? = null,
    public var asString: UByteArray? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<UtilityNetData> =
            object : TypeLayout<UtilityNetData> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.U32).alignBytes, (PrimitiveArrayLayouts.uByteArray(128)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.U32).sizeBytes, (PrimitiveArrayLayouts.uByteArray(128)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): UtilityNetData =
                    UtilityNetData(asUint = (PrimitiveLayouts.U32).readNative(addr), asString = (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr))
                override fun writeNative(addr: Long, value: UtilityNetData) {
                    value.asUint?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.asString?.let { (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr, it) }
                }
            }
    }
}

public open class UtilitySavedataSFOParam(
    public var title: UByteArray,
    public var savedataTitle: UByteArray,
    public var detail: UByteArray,
    public var parentalLevel: UByte,
    public var unknown: UByteArray,
) {
    public open fun clone(): UtilitySavedataSFOParam = UtilitySavedataSFOParam(title.copyOf(), savedataTitle.copyOf(), detail.copyOf(), parentalLevel, unknown.copyOf())

    override fun toString(): String = "UtilitySavedataSFOParam { title: ${title.asList()}, savedata_title: ${savedataTitle.asList()}, detail: ${detail.asList()}, parental_level: $parentalLevel, unknown: ${unknown.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UtilitySavedataSFOParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UtilitySavedataSFOParam",
                    fields =
                        listOf(
                            FieldSpec("title", 128L, 1L),
                            FieldSpec("savedataTitle", 128L, 1L),
                            FieldSpec("detail", 1024L, 1L),
                            FieldSpec("parentalLevel", 1L, 1L),
                            FieldSpec("unknown", 3L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UtilitySavedataSFOParam(
                        (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr + 128L),
                        (PrimitiveArrayLayouts.uByteArray(1024)).readNative(addr + 256L),
                        (PrimitiveLayouts.U8).readNative(addr + 1280L),
                        (PrimitiveArrayLayouts.uByteArray(3)).readNative(addr + 1281L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr, value.title)
                    (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr + 128L, value.savedataTitle)
                    (PrimitiveArrayLayouts.uByteArray(1024)).writeNative(addr + 256L, value.detail)
                    (PrimitiveLayouts.U8).writeNative(addr + 1280L, value.parentalLevel)
                    (PrimitiveArrayLayouts.uByteArray(3)).writeNative(addr + 1281L, value.unknown)
                },
            )

        public fun typeLayout(): StructTypeLayout<UtilitySavedataSFOParam> = TYPE_LAYOUT
    }
}

public open class SceUtilitySavedataParam internal constructor(
    public var base: UtilityDialogCommon,
    public var mode: UtilitySavedataMode,
    public var unknown1: Int,
    public var overwrite: Int,
    public var gameName: UByteArray,
    public var reserved: UByteArray,
    public var saveName: UByteArray,
    saveNameListCtorArg: MutPtr,
    public var fileName: UByteArray,
    public var reserved1: UByteArray,
    dataBufCtorArg: MutPtr,
    public var dataBufSize: Usize,
    public var dataSize: Usize,
    public var sfoParam: UtilitySavedataSFOParam,
    public var icon0FileData: UtilitySavedataFileData,
    public var icon1FileData: UtilitySavedataFileData,
    public var pic1FileData: UtilitySavedataFileData,
    public var snd0FileData: UtilitySavedataFileData,
    newDataCtorArg: MutPtr,
    public var focus: UtilitySavedataFocus,
    public var unknown2: IntArray,
    public var key: UByteArray,
    public var unknown3: UByteArray,
) {
    public var saveNameList: MutPtr = saveNameListCtorArg
        internal set

    public var dataBuf: MutPtr = dataBufCtorArg
        internal set

    public var newData: MutPtr = newDataCtorArg
        internal set

    public open fun clone(): SceUtilitySavedataParam = SceUtilitySavedataParam(base, mode, unknown1, overwrite, gameName.copyOf(), reserved.copyOf(), saveName.copyOf(), saveNameList, fileName.copyOf(), reserved1.copyOf(), dataBuf, dataBufSize, dataSize, sfoParam, icon0FileData, icon1FileData, pic1FileData, snd0FileData, newData, focus, unknown2.copyOf(), key.copyOf(), unknown3.copyOf())

    override fun toString(): String = "SceUtilitySavedataParam { base: $base, mode: $mode, unknown1: $unknown1, overwrite: $overwrite, game_name: ${gameName.asList()}, reserved: ${reserved.asList()}, save_name: ${saveName.asList()}, save_name_list: $saveNameList, file_name: ${fileName.asList()}, reserved1: ${reserved1.asList()}, data_buf: $dataBuf, data_buf_size: $dataBufSize, data_size: $dataSize, sfo_param: $sfoParam, icon0_file_data: $icon0FileData, icon1_file_data: $icon1FileData, pic1_file_data: $pic1FileData, snd0_file_data: $snd0FileData, new_data: $newData, focus: $focus, unknown2: ${unknown2.asList()}, key: ${key.asList()}, unknown3: ${unknown3.asList()} }"

    public companion object {
        public operator fun invoke(
            base: UtilityDialogCommon,
            mode: UtilitySavedataMode,
            unknown1: Int,
            overwrite: Int,
            gameName: UByteArray,
            reserved: UByteArray,
            saveName: UByteArray,
            saveNameList: MutPtr,
            fileName: UByteArray,
            reserved1: UByteArray,
            dataBuf: MutPtr,
            dataBufSize: Usize,
            dataSize: Usize,
            sfoParam: UtilitySavedataSFOParam,
            icon0FileData: UtilitySavedataFileData,
            icon1FileData: UtilitySavedataFileData,
            pic1FileData: UtilitySavedataFileData,
            snd0FileData: UtilitySavedataFileData,
            newData: MutPtr,
            focus: UtilitySavedataFocus,
            unknown2: IntArray,
            key: UByteArray,
            unknown3: UByteArray,
        ): SceUtilitySavedataParam =
            SceUtilitySavedataParam(
                base = base,
                mode = mode,
                unknown1 = unknown1,
                overwrite = overwrite,
                gameName = gameName,
                reserved = reserved,
                saveName = saveName,
                saveNameListCtorArg = saveNameList,
                fileName = fileName,
                reserved1 = reserved1,
                dataBufCtorArg = dataBuf,
                dataBufSize = dataBufSize,
                dataSize = dataSize,
                sfoParam = sfoParam,
                icon0FileData = icon0FileData,
                icon1FileData = icon1FileData,
                pic1FileData = pic1FileData,
                snd0FileData = snd0FileData,
                newDataCtorArg = newData,
                focus = focus,
                unknown2 = unknown2,
                key = key,
                unknown3 = unknown3,
            )
    }
}

public open class SceNetAdhocctlPeerInfo internal constructor(
    nextCtorArg: MutPtr,
    public var nickname: UByteArray,
    public var mac: UByteArray,
    public var unknown: UByteArray,
    public var timestamp: UInt,
) {
    public var next: MutPtr = nextCtorArg
        internal set

    public open fun clone(): SceNetAdhocctlPeerInfo = SceNetAdhocctlPeerInfo(next, nickname.copyOf(), mac.copyOf(), unknown.copyOf(), timestamp)

    override fun toString(): String = "SceNetAdhocctlPeerInfo { next: $next, nickname: ${nickname.asList()}, mac: ${mac.asList()}, unknown: ${unknown.asList()}, timestamp: $timestamp }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetAdhocctlPeerInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetAdhocctlPeerInfo",
                    fields =
                        listOf(
                            FieldSpec("next", 8L, 8L),
                            FieldSpec("nickname", 128L, 1L),
                            FieldSpec("mac", 6L, 1L),
                            FieldSpec("unknown", 6L, 1L),
                            FieldSpec("timestamp", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetAdhocctlPeerInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 136L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 142L),
                        (PrimitiveLayouts.U32).readNative(addr + 148L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.next)
                    (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr + 8L, value.nickname)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 136L, value.mac)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 142L, value.unknown)
                    (PrimitiveLayouts.U32).writeNative(addr + 148L, value.timestamp)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetAdhocctlPeerInfo> = TYPE_LAYOUT

        public operator fun invoke(
            next: MutPtr,
            nickname: UByteArray,
            mac: UByteArray,
            unknown: UByteArray,
            timestamp: UInt,
        ): SceNetAdhocctlPeerInfo =
            SceNetAdhocctlPeerInfo(
                nextCtorArg = next,
                nickname = nickname,
                mac = mac,
                unknown = unknown,
                timestamp = timestamp,
            )
    }
}

public open class SceNetAdhocctlParams(
    public var channel: Int,
    public var name: UByteArray,
    public var bssid: UByteArray,
    public var nickname: UByteArray,
) {
    public open fun clone(): SceNetAdhocctlParams = SceNetAdhocctlParams(channel, name.copyOf(), bssid.copyOf(), nickname.copyOf())

    override fun toString(): String = "SceNetAdhocctlParams { channel: $channel, name: ${name.asList()}, bssid: ${bssid.asList()}, nickname: ${nickname.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SceNetAdhocctlParams> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SceNetAdhocctlParams",
                    fields =
                        listOf(
                            FieldSpec("channel", 4L, 4L),
                            FieldSpec("name", 8L, 1L),
                            FieldSpec("bssid", 6L, 1L),
                            FieldSpec("nickname", 128L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SceNetAdhocctlParams(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr + 18L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.channel)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 4L, value.name)
                    (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr + 12L, value.bssid)
                    (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr + 18L, value.nickname)
                },
            )

        public fun typeLayout(): StructTypeLayout<SceNetAdhocctlParams> = TYPE_LAYOUT
    }
}

public open class SceNetApctlInfo(
    public var name: UByteArray? = null,
    public var bssid: UByteArray? = null,
    public var ssid: UByteArray? = null,
    public var ssidLength: UInt? = null,
    public var securityType: UInt? = null,
    public var strength: UByte? = null,
    public var channel: UByte? = null,
    public var powerSave: UByte? = null,
    public var ip: UByteArray? = null,
    public var subNetMask: UByteArray? = null,
    public var gateway: UByteArray? = null,
    public var primaryDns: UByteArray? = null,
    public var secondaryDns: UByteArray? = null,
    public var useProxy: UInt? = null,
    public var proxyUrl: UByteArray? = null,
    public var proxyPort: UShort? = null,
    public var eapType: UInt? = null,
    public var startBrowser: UInt? = null,
    public var wifisp: UInt? = null,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<SceNetApctlInfo> =
            object : TypeLayout<SceNetApctlInfo> {
                override val alignBytes: Long = listOf((PrimitiveArrayLayouts.uByteArray(64)).alignBytes, (PrimitiveArrayLayouts.uByteArray(6)).alignBytes, (PrimitiveArrayLayouts.uByteArray(32)).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U8).alignBytes, (PrimitiveLayouts.U8).alignBytes, (PrimitiveLayouts.U8).alignBytes, (PrimitiveArrayLayouts.uByteArray(16)).alignBytes, (PrimitiveArrayLayouts.uByteArray(16)).alignBytes, (PrimitiveArrayLayouts.uByteArray(16)).alignBytes, (PrimitiveArrayLayouts.uByteArray(16)).alignBytes, (PrimitiveArrayLayouts.uByteArray(16)).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveArrayLayouts.uByteArray(128)).alignBytes, (PrimitiveLayouts.U16).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U32).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveArrayLayouts.uByteArray(64)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(6)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(32)).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U8).sizeBytes, (PrimitiveLayouts.U8).sizeBytes, (PrimitiveLayouts.U8).sizeBytes, (PrimitiveArrayLayouts.uByteArray(16)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(16)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(16)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(16)).sizeBytes, (PrimitiveArrayLayouts.uByteArray(16)).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveArrayLayouts.uByteArray(128)).sizeBytes, (PrimitiveLayouts.U16).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U32).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): SceNetApctlInfo =
                    SceNetApctlInfo(name = (PrimitiveArrayLayouts.uByteArray(64)).readNative(addr), bssid = (PrimitiveArrayLayouts.uByteArray(6)).readNative(addr), ssid = (PrimitiveArrayLayouts.uByteArray(32)).readNative(addr), ssidLength = (PrimitiveLayouts.U32).readNative(addr), securityType = (PrimitiveLayouts.U32).readNative(addr), strength = (PrimitiveLayouts.U8).readNative(addr), channel = (PrimitiveLayouts.U8).readNative(addr), powerSave = (PrimitiveLayouts.U8).readNative(addr), ip = (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr), subNetMask = (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr), gateway = (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr), primaryDns = (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr), secondaryDns = (PrimitiveArrayLayouts.uByteArray(16)).readNative(addr), useProxy = (PrimitiveLayouts.U32).readNative(addr), proxyUrl = (PrimitiveArrayLayouts.uByteArray(128)).readNative(addr), proxyPort = (PrimitiveLayouts.U16).readNative(addr), eapType = (PrimitiveLayouts.U32).readNative(addr), startBrowser = (PrimitiveLayouts.U32).readNative(addr), wifisp = (PrimitiveLayouts.U32).readNative(addr))
                override fun writeNative(addr: Long, value: SceNetApctlInfo) {
                    value.name?.let { (PrimitiveArrayLayouts.uByteArray(64)).writeNative(addr, it) }
                    value.bssid?.let { (PrimitiveArrayLayouts.uByteArray(6)).writeNative(addr, it) }
                    value.ssid?.let { (PrimitiveArrayLayouts.uByteArray(32)).writeNative(addr, it) }
                    value.ssidLength?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.securityType?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.strength?.let { (PrimitiveLayouts.U8).writeNative(addr, it) }
                    value.channel?.let { (PrimitiveLayouts.U8).writeNative(addr, it) }
                    value.powerSave?.let { (PrimitiveLayouts.U8).writeNative(addr, it) }
                    value.ip?.let { (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, it) }
                    value.subNetMask?.let { (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, it) }
                    value.gateway?.let { (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, it) }
                    value.primaryDns?.let { (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, it) }
                    value.secondaryDns?.let { (PrimitiveArrayLayouts.uByteArray(16)).writeNative(addr, it) }
                    value.useProxy?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.proxyUrl?.let { (PrimitiveArrayLayouts.uByteArray(128)).writeNative(addr, it) }
                    value.proxyPort?.let { (PrimitiveLayouts.U16).writeNative(addr, it) }
                    value.eapType?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.startBrowser?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.wifisp?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                }
            }
    }
}

public val INT_MIN: CInt = -2147483648L.toCInt()

public val INT_MAX: CInt = 2147483647.toCInt()

public val AUDIO_VOLUME_MAX: UInt = 0x8000u

public val AUDIO_CHANNEL_MAX: UInt = 8u

public val AUDIO_NEXT_CHANNEL: Int = -1

public val AUDIO_SAMPLE_MIN: UInt = 64u

public val AUDIO_SAMPLE_MAX: UInt = 65472u

public val PSP_CTRL_SELECT: Int = 0x000001

public val PSP_CTRL_START: Int = 0x000008

public val PSP_CTRL_UP: Int = 0x000010

public val PSP_CTRL_RIGHT: Int = 0x000020

public val PSP_CTRL_DOWN: Int = 0x000040

public val PSP_CTRL_LEFT: Int = 0x000080

public val PSP_CTRL_LTRIGGER: Int = 0x000100

public val PSP_CTRL_RTRIGGER: Int = 0x000200

public val PSP_CTRL_TRIANGLE: Int = 0x001000

public val PSP_CTRL_CIRCLE: Int = 0x002000

public val PSP_CTRL_CROSS: Int = 0x004000

public val PSP_CTRL_SQUARE: Int = 0x008000

public val PSP_CTRL_HOME: Int = 0x010000

public val PSP_CTRL_HOLD: Int = 0x020000

public val PSP_CTRL_NOTE: Int = 0x800000

public val PSP_CTRL_SCREEN: Int = 0x400000

public val PSP_CTRL_VOLUP: Int = 0x100000

public val PSP_CTRL_VOLDOWN: Int = 0x200000

public val PSP_CTRL_WLAN_UP: Int = 0x040000

public val PSP_CTRL_REMOTE: Int = 0x080000

public val PSP_CTRL_DISC: Int = 0x1000000

public val PSP_CTRL_MS: Int = 0x2000000

public val USB_CAM_PID: Int = 0x282

public val USB_BUS_DRIVER_NAME: String = "USBBusDriver"

public val USB_CAM_DRIVER_NAME: String = "USBCamDriver"

public val USB_CAM_MIC_DRIVER_NAME: String = "USBCamMicDriver"

public val USB_STOR_DRIVER_NAME: String = "USBStor_Driver"

public val ACTIVATED: Int = 0x200

public val CONNECTED: Int = 0x020

public val ESTABLISHED: Int = 0x002

public val USB_CAM_FLIP: Int = 1

public val USB_CAM_MIRROR: Int = 0x100

public val THREAD_ATTR_VFPU: Int = 0x00004000

public val THREAD_ATTR_USER: Int = 0x80000000.toInt()

public val THREAD_ATTR_USBWLAN: Int = 0xa0000000.toInt()

public val THREAD_ATTR_VSH: Int = 0xc0000000.toInt()

public val THREAD_ATTR_SCRATCH_SRAM: Int = 0x00008000

public val THREAD_ATTR_NO_FILLSTACK: Int = 0x00100000

public val THREAD_ATTR_CLEAR_STACK: Int = 0x00200000

public val EVENT_WAIT_MULTIPLE: Int = 0x200

public val EVENT_WAIT_AND: Int = 0

public val EVENT_WAIT_OR: Int = 1

public val EVENT_WAIT_CLEAR: Int = 0x20

public val POWER_INFO_POWER_SWITCH: Int = 0x80000000.toInt()

public val POWER_INFO_HOLD_SWITCH: Int = 0x40000000

public val POWER_INFO_STANDBY: Int = 0x00080000

public val POWER_INFO_RESUME_COMPLETE: Int = 0x00040000

public val POWER_INFO_RESUMING: Int = 0x00020000

public val POWER_INFO_SUSPENDING: Int = 0x00010000

public val POWER_INFO_AC_POWER: Int = 0x00001000

public val POWER_INFO_BATTERY_LOW: Int = 0x00000100

public val POWER_INFO_BATTERY_EXIST: Int = 0x00000080

public val POWER_INFO_BATTERY_POWER: Int = 0x0000007

public val FIO_S_IFLNK: Int = 0x4000

public val FIO_S_IFDIR: Int = 0x1000

public val FIO_S_IFREG: Int = 0x2000

public val FIO_S_ISUID: Int = 0x0800

public val FIO_S_ISGID: Int = 0x0400

public val FIO_S_ISVTX: Int = 0x0200

public val FIO_S_IRUSR: Int = 0x0100

public val FIO_S_IWUSR: Int = 0x0080

public val FIO_S_IXUSR: Int = 0x0040

public val FIO_S_IRGRP: Int = 0x0020

public val FIO_S_IWGRP: Int = 0x0010

public val FIO_S_IXGRP: Int = 0x0008

public val FIO_S_IROTH: Int = 0x0004

public val FIO_S_IWOTH: Int = 0x0002

public val FIO_S_IXOTH: Int = 0x0001

public val FIO_SO_IFLNK: Int = 0x0008

public val FIO_SO_IFDIR: Int = 0x0010

public val FIO_SO_IFREG: Int = 0x0020

public val FIO_SO_IROTH: Int = 0x0004

public val FIO_SO_IWOTH: Int = 0x0002

public val FIO_SO_IXOTH: Int = 0x0001

public val PSP_O_RD_ONLY: Int = 0x0001

public val PSP_O_WR_ONLY: Int = 0x0002

public val PSP_O_RD_WR: Int = 0x0003

public val PSP_O_NBLOCK: Int = 0x0004

public val PSP_O_DIR: Int = 0x0008

public val PSP_O_APPEND: Int = 0x0100

public val PSP_O_CREAT: Int = 0x0200

public val PSP_O_TRUNC: Int = 0x0400

public val PSP_O_EXCL: Int = 0x0800

public val PSP_O_NO_WAIT: Int = 0x8000

public val UMD_NOT_PRESENT: Int = 0x01

public val UMD_PRESENT: Int = 0x02

public val UMD_CHANGED: Int = 0x04

public val UMD_INITING: Int = 0x08

public val UMD_INITED: Int = 0x10

public val UMD_READY: Int = 0x20

public val PLAY_PAUSE: Int = 0x1

public val FORWARD: Int = 0x4

public val BACK: Int = 0x8

public val VOL_UP: Int = 0x10

public val VOL_DOWN: Int = 0x20

public val HOLD: Int = 0x80

public val GU_PI: Float = 3.141593f

public val GU_TEXTURE_8BIT: Int = 1

public val GU_TEXTURE_16BIT: Int = 2

public val GU_TEXTURE_32BITF: Int = 3

public val GU_COLOR_5650: Int = 4 shl 2

public val GU_COLOR_5551: Int = 5 shl 2

public val GU_COLOR_4444: Int = 6 shl 2

public val GU_COLOR_8888: Int = 7 shl 2

public val GU_NORMAL_8BIT: Int = 1 shl 5

public val GU_NORMAL_16BIT: Int = 2 shl 5

public val GU_NORMAL_32BITF: Int = 3 shl 5

public val GU_VERTEX_8BIT: Int = 1 shl 7

public val GU_VERTEX_16BIT: Int = 2 shl 7

public val GU_VERTEX_32BITF: Int = 3 shl 7

public val GU_WEIGHT_8BIT: Int = 1 shl 9

public val GU_WEIGHT_16BIT: Int = 2 shl 9

public val GU_WEIGHT_32BITF: Int = 3 shl 9

public val GU_INDEX_8BIT: Int = 1 shl 11

public val GU_INDEX_16BIT: Int = 2 shl 11

public val GU_WEIGHTS1: Int = (((1 - 1) and 7) shl 14)

public val GU_WEIGHTS2: Int = (((2 - 1) and 7) shl 14)

public val GU_WEIGHTS3: Int = (((3 - 1) and 7) shl 14)

public val GU_WEIGHTS4: Int = (((4 - 1) and 7) shl 14)

public val GU_WEIGHTS5: Int = (((5 - 1) and 7) shl 14)

public val GU_WEIGHTS6: Int = (((6 - 1) and 7) shl 14)

public val GU_WEIGHTS7: Int = (((7 - 1) and 7) shl 14)

public val GU_WEIGHTS8: Int = (((8 - 1) and 7) shl 14)

public val GU_VERTICES1: Int = (((1 - 1) and 7) shl 18)

public val GU_VERTICES2: Int = (((2 - 1) and 7) shl 18)

public val GU_VERTICES3: Int = (((3 - 1) and 7) shl 18)

public val GU_VERTICES4: Int = (((4 - 1) and 7) shl 18)

public val GU_VERTICES5: Int = (((5 - 1) and 7) shl 18)

public val GU_VERTICES6: Int = (((6 - 1) and 7) shl 18)

public val GU_VERTICES7: Int = (((7 - 1) and 7) shl 18)

public val GU_VERTICES8: Int = (((8 - 1) and 7) shl 18)

public val GU_TRANSFORM_2D: Int = 1 shl 23

public val GU_TRANSFORM_3D: Int = 0

public val GU_COLOR_BUFFER_BIT: Int = 1

public val GU_STENCIL_BUFFER_BIT: Int = 2

public val GU_DEPTH_BUFFER_BIT: Int = 4

public val GU_FAST_CLEAR_BIT: Int = 16

public val GU_AMBIENT: Int = 1

public val GU_DIFFUSE: Int = 2

public val GU_SPECULAR: Int = 4

public val GU_UNKNOWN_LIGHT_COMPONENT: Int = 8

public val SYSTEM_REGISTRY: UByteArray = "/system".encodeToByteArray().toUByteArray()

public val REG_KEYNAME_SIZE: UInt = 27u

public val UTILITY_MSGDIALOG_ERROR: Int = 0

public val UTILITY_MSGDIALOG_TEXT: Int = 1

public val UTILITY_MSGDIALOG_YES_NO_BUTTONS: Int = 0x10

public val UTILITY_MSGDIALOG_DEFAULT_NO: Int = 0x100

public val UTILITY_HTMLVIEWER_OPEN_SCE_START_PAGE: Int = 0x000001

public val UTILITY_HTMLVIEWER_DISABLE_STARTUP_LIMITS: Int = 0x000002

public val UTILITY_HTMLVIEWER_DISABLE_EXIT_DIALOG: Int = 0x000004

public val UTILITY_HTMLVIEWER_DISABLE_CURSOR: Int = 0x000008

public val UTILITY_HTMLVIEWER_DISABLE_DOWNLOAD_COMPLETE_DIALOG: Int = 0x000010

public val UTILITY_HTMLVIEWER_DISABLE_DOWNLOAD_START_DIALOG: Int = 0x000020

public val UTILITY_HTMLVIEWER_DISABLE_DOWNLOAD_DESTINATION_DIALOG: Int = 0x000040

public val UTILITY_HTMLVIEWER_LOCK_DOWNLOAD_DESTINATION_DIALOG: Int = 0x000080

public val UTILITY_HTMLVIEWER_DISABLE_TAB_DISPLAY: Int = 0x000100

public val UTILITY_HTMLVIEWER_ENABLE_ANALOG_HOLD: Int = 0x000200

public val UTILITY_HTMLVIEWER_ENABLE_FLASH: Int = 0x000400

public val UTILITY_HTMLVIEWER_DISABLE_LRTRIGGER: Int = 0x000800

public expect fun sceAudioChReserve(channel: Int, sampleCount: Int, format: AudioFormat): Int

public expect fun sceAudioChRelease(channel: Int): Int

public expect fun sceAudioOutput(channel: Int, vol: Int, buf: MutPtr): Int

public expect fun sceAudioOutputBlocking(channel: Int, vol: Int, buf: MutPtr): Int

public expect fun sceAudioOutputPanned(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int

public expect fun sceAudioOutputPannedBlocking(channel: Int, leftVol: Int, rightVol: Int, buf: MutPtr): Int

public expect fun sceAudioGetChannelRestLen(channel: Int): Int

public expect fun sceAudioGetChannelRestLength(channel: Int): Int

public expect fun sceAudioSetChannelDataLen(channel: Int, sampleCount: Int): Int

public expect fun sceAudioChangeChannelConfig(channel: Int, format: AudioFormat): Int

public expect fun sceAudioChangeChannelVolume(channel: Int, leftVol: Int, rightVol: Int): Int

public expect fun sceAudioOutput2Reserve(sampleCount: Int): Int

public expect fun sceAudioOutput2Release(): Int

public expect fun sceAudioOutput2ChangeLength(sampleCount: Int): Int

public expect fun sceAudioOutput2OutputBlocking(vol: Int, buf: MutPtr): Int

public expect fun sceAudioOutput2GetRestSample(): Int

public expect fun sceAudioSRCChReserve(sampleCount: Int, freq: AudioOutputFrequency, channels: Int): Int

public expect fun sceAudioSRCChRelease(): Int

public expect fun sceAudioSRCOutputBlocking(vol: Int, buf: MutPtr): Int

public expect fun sceAudioInputInit(unknown1: Int, gain: Int, unknown2: Int): Int

public expect fun sceAudioInputInitEx(params: MutPtr): Int

public expect fun sceAudioInputBlocking(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr)

public expect fun sceAudioInput(sampleCount: Int, freq: AudioInputFrequency, buf: MutPtr)

public expect fun sceAudioGetInputLength(): Int

public expect fun sceAudioWaitInputEnd(): Int

public expect fun sceAudioPollInputEnd(): Int

public expect fun sceAtracGetAtracID(uiCodecType: UInt): Int

public expect fun sceAtracSetDataAndGetID(buf: MutPtr, bufsize: Usize): Int

public expect fun sceAtracDecodeData(atracId: Int, outSamples: MutPtr, outN: MutPtr, outEnd: MutPtr, outRemainFrame: MutPtr): Int

public expect fun sceAtracGetRemainFrame(atracId: Int, outRemainFrame: MutPtr): Int

public expect fun sceAtracGetStreamDataInfo(atracId: Int, writePointer: MutPtr, availableBytes: MutPtr, readOffset: MutPtr): Int

public expect fun sceAtracAddStreamData(atracId: Int, bytesToAdd: UInt): Int

public expect fun sceAtracGetBitrate(atracId: Int, outBitrate: MutPtr): Int

public expect fun sceAtracSetLoopNum(atracId: Int, nloops: Int): Int

public expect fun sceAtracReleaseAtracID(atracId: Int): Int

public expect fun sceAtracGetNextSample(atracId: Int, outN: MutPtr): Int

public expect fun sceAtracGetMaxSample(atracId: Int, outMax: MutPtr): Int

public expect fun sceAtracGetBufferInfoForReseting(atracId: Int, uiSample: UInt, pbufferInfo: MutPtr): Int

public expect fun sceAtracGetChannel(atracId: Int, puiChannel: MutPtr): Int

public expect fun sceAtracGetInternalErrorInfo(atracId: Int, piResult: MutPtr): Int

public expect fun sceAtracGetLoopStatus(atracId: Int, piLoopNum: MutPtr, puiLoopStatus: MutPtr): Int

public expect fun sceAtracGetNextDecodePosition(atracId: Int, puiSamplePosition: MutPtr): Int

public expect fun sceAtracGetSecondBufferInfo(atracId: Int, puiPosition: MutPtr, puiDataByte: MutPtr): Int

public expect fun sceAtracGetSoundSample(atracId: Int, piEndSample: MutPtr, piLoopStartSample: MutPtr, piLoopEndSample: MutPtr): Int

public expect fun sceAtracResetPlayPosition(atracId: Int, uiSample: UInt, uiWriteByteFirstBuf: UInt, uiWriteByteSecondBuf: UInt): Int

public expect fun sceAtracSetData(atracId: Int, pucBufferAddr: MutPtr, uiBufferByte: UInt): Int

public expect fun sceAtracSetHalfwayBuffer(atracId: Int, pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int

public expect fun sceAtracSetHalfwayBufferAndGetID(pucBufferAddr: MutPtr, uiReadByte: UInt, uiBufferByte: UInt): Int

public expect fun sceAtracSetSecondBuffer(atracId: Int, pucSecondBufferAddr: MutPtr, uiSecondBufferByte: UInt): Int

public expect fun sceCtrlSetSamplingCycle(cycle: Int): Int

public expect fun sceCtrlGetSamplingCycle(pcycle: MutPtr): Int

public expect fun sceCtrlSetSamplingMode(mode: CtrlMode): Int

public expect fun sceCtrlGetSamplingMode(pmode: MutPtr): Int

public expect fun sceCtrlPeekBufferPositive(padData: MutPtr, count: Int): Int

public expect fun sceCtrlPeekBufferNegative(padData: MutPtr, count: Int): Int

public expect fun sceCtrlReadBufferPositive(padData: MutPtr, count: Int): Int

public expect fun sceCtrlReadBufferNegative(padData: MutPtr, count: Int): Int

public expect fun sceCtrlPeekLatch(latchData: MutPtr): Int

public expect fun sceCtrlReadLatch(latchData: MutPtr): Int

public expect fun sceCtrlSetIdleCancelThreshold(idlereset: Int, idleback: Int): Int

public expect fun sceCtrlGetIdleCancelThreshold(idlereset: MutPtr, idleback: MutPtr): Int

public expect fun sceDisplaySetMode(mode: DisplayMode, width: Usize, height: Usize): UInt

public expect fun sceDisplayGetMode(pmode: MutPtr, pwidth: MutPtr, pheight: MutPtr): Int

public expect fun sceDisplaySetFrameBuf(topAddr: ConstPtr, bufferWidth: Usize, pixelFormat: DisplayPixelFormat, sync: DisplaySetBufSync): UInt

public expect fun sceDisplayGetFrameBuf(topAddr: MutPtr, bufferWidth: MutPtr, pixelFormat: MutPtr, sync: DisplaySetBufSync): Int

public expect fun sceDisplayGetVcount(): UInt

public expect fun sceDisplayWaitVblank(): Int

public expect fun sceDisplayWaitVblankCB(): Int

public expect fun sceDisplayWaitVblankStart(): Int

public expect fun sceDisplayWaitVblankStartCB(): Int

public expect fun sceDisplayGetAccumulatedHcount(): Int

public expect fun sceDisplayGetCurrentHcount(): Int

public expect fun sceDisplayGetFramePerSec(): Float

public expect fun sceDisplayIsForeground(): Int

public expect fun sceDisplayIsVblank(): Int

public expect fun sceGeEdramGetSize(): UInt

public expect fun sceGeEdramGetAddr(): MutPtr

public expect fun sceGeEdramSetAddrTranslation(width: Int): Int

public expect fun sceGeGetCmd(cmd: Int): UInt

public expect fun sceGeGetMtx(type: GeMatrixType, matrix: MutPtr): Int

public expect fun sceGeGetStack(stackId: Int, stack: MutPtr): Int

public expect fun sceGeSaveContext(context: MutPtr): Int

public expect fun sceGeRestoreContext(context: ConstPtr): Int

public expect fun sceGeListEnQueue(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int

public expect fun sceGeListEnQueueHead(list: ConstPtr, stall: MutPtr, cbid: Int, arg: MutPtr): Int

public expect fun sceGeListDeQueue(qid: Int): Int

public expect fun sceGeListUpdateStallAddr(qid: Int, stall: MutPtr): Int

public expect fun sceGeListSync(qid: Int, syncType: Int): GeListState

public expect fun sceGeDrawSync(syncType: Int): GeListState

public expect fun sceGeBreak(mode: Int, pParam: MutPtr): Int

public expect fun sceGeContinue(): Int

public expect fun sceGeSetCallback(cb: MutPtr): Int

public expect fun sceGeUnsetCallback(cbid: Int): Int

public expect fun sceKernelExitGame()

public expect fun sceKernelRegisterExitCallback(id: SceUid): Int

public expect fun sceKernelLoadExec(file: ConstPtr, param: MutPtr): Int

public expect fun sceKernelAllocPartitionMemory(partition: SceSysMemPartitionId, name: ConstPtr, type: SceSysMemBlockTypes, size: UInt, addr: MutPtr): SceUid

public expect fun sceKernelGetBlockHeadAddr(blockid: SceUid): MutPtr

public expect fun sceKernelFreePartitionMemory(blockid: SceUid): Int

public expect fun sceKernelTotalFreeMemSize(): Usize

public expect fun sceKernelMaxFreeMemSize(): Usize

public expect fun sceKernelDevkitVersion(): UInt

public expect fun sceKernelSetCompiledSdkVersion(version: UInt): Int

public expect fun sceKernelGetCompiledSdkVersion(): UInt

public expect fun sceKernelLibcTime(t: MutPtr): Int

public expect fun sceKernelLibcClock(): UInt

public expect fun sceKernelLibcGettimeofday(tp: MutPtr, tzp: MutPtr): Int

public expect fun sceKernelDcacheWritebackAll()

public expect fun sceKernelDcacheWritebackInvalidateAll()

public expect fun sceKernelDcacheWritebackRange(p: ConstPtr, size: UInt)

public expect fun sceKernelDcacheWritebackInvalidateRange(p: ConstPtr, size: UInt)

public expect fun sceKernelDcacheInvalidateRange(p: ConstPtr, size: UInt)

public expect fun sceKernelIcacheInvalidateAll()

public expect fun sceKernelIcacheInvalidateRange(p: ConstPtr, size: UInt)

public expect fun sceKernelUtilsMt19937Init(ctx: MutPtr, seed: UInt): Int

public expect fun sceKernelUtilsMt19937UInt(ctx: MutPtr): UInt

public expect fun sceKernelUtilsMd5Digest(data: MutPtr, size: UInt, digest: MutPtr): Int

public expect fun sceKernelUtilsMd5BlockInit(ctx: MutPtr): Int

public expect fun sceKernelUtilsMd5BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int

public expect fun sceKernelUtilsMd5BlockResult(ctx: MutPtr, digest: MutPtr): Int

public expect fun sceKernelUtilsSha1Digest(data: MutPtr, size: UInt, digest: MutPtr): Int

public expect fun sceKernelUtilsSha1BlockInit(ctx: MutPtr): Int

public expect fun sceKernelUtilsSha1BlockUpdate(ctx: MutPtr, data: MutPtr, size: UInt): Int

public expect fun sceKernelUtilsSha1BlockResult(ctx: MutPtr, digest: MutPtr): Int

public expect fun sceKernelRegisterSubIntrHandler(intNo: Int, no: Int, handler: MutPtr, arg: MutPtr): Int

public expect fun sceKernelReleaseSubIntrHandler(intNo: Int, no: Int): Int

public expect fun sceKernelEnableSubIntr(intNo: Int, no: Int): Int

public expect fun sceKernelDisableSubIntr(intNo: Int, no: Int): Int

public expect fun queryIntrHandlerInfo(intrCode: SceUid, subIntrCode: SceUid, data: MutPtr): Int

public expect fun sceKernelCpuSuspendIntr(): UInt

public expect fun sceKernelCpuResumeIntr(flags: UInt)

public expect fun sceKernelCpuResumeIntrWithSync(flags: UInt)

public expect fun sceKernelIsCpuIntrSuspended(flags: UInt): Int

public expect fun sceKernelIsCpuIntrEnable(): Int

public expect fun sceKernelLoadModule(path: ConstPtr, flags: Int, option: MutPtr): SceUid

public expect fun sceKernelLoadModuleMs(path: ConstPtr, flags: Int, option: MutPtr): SceUid

public expect fun sceKernelLoadModuleByID(fid: SceUid, flags: Int, option: MutPtr): SceUid

public expect fun sceKernelLoadModuleBufferUsbWlan(bufSize: Usize, buf: MutPtr, flags: Int, option: MutPtr): SceUid

public expect fun sceKernelStartModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int

public expect fun sceKernelStopModule(modId: SceUid, argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int

public expect fun sceKernelUnloadModule(modId: SceUid): Int

public expect fun sceKernelSelfStopUnloadModule(unknown: Int, argSize: Usize, argp: MutPtr): Int

public expect fun sceKernelStopUnloadSelfModule(argSize: Usize, argp: MutPtr, status: MutPtr, option: MutPtr): Int

public expect fun sceKernelQueryModuleInfo(modId: SceUid, info: MutPtr): Int

public expect fun sceKernelGetModuleIdList(readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int

public expect fun sceKernelVolatileMemLock(unk: Int, ptr: MutPtr, size: MutPtr): Int

public expect fun sceKernelVolatileMemTryLock(unk: Int, ptr: MutPtr, size: MutPtr): Int

public expect fun sceKernelVolatileMemUnlock(unk: Int): Int

public expect fun sceKernelStdin(): SceUid

public expect fun sceKernelStdout(): SceUid

public expect fun sceKernelStderr(): SceUid

public expect fun sceKernelGetThreadmanIdType(uid: SceUid): SceKernelIdListType

public expect fun sceKernelCreateThread(name: ConstPtr, entry: CFnPtr, initPriority: Int, stackSize: Int, attr: Int, option: MutPtr): SceUid

public expect fun sceKernelDeleteThread(thid: SceUid): Int

public expect fun sceKernelStartThread(id: SceUid, argLen: Usize, argP: MutPtr): Int

public expect fun sceKernelExitThread(status: Int): Int

public expect fun sceKernelExitDeleteThread(status: Int): Int

public expect fun sceKernelTerminateThread(thid: SceUid): Int

public expect fun sceKernelTerminateDeleteThread(thid: SceUid): Int

public expect fun sceKernelSuspendDispatchThread(): Int

public expect fun sceKernelResumeDispatchThread(state: Int): Int

public expect fun sceKernelSleepThread(): Int

public expect fun sceKernelSleepThreadCB(): Int

public expect fun sceKernelWakeupThread(thid: SceUid): Int

public expect fun sceKernelCancelWakeupThread(thid: SceUid): Int

public expect fun sceKernelSuspendThread(thid: SceUid): Int

public expect fun sceKernelResumeThread(thid: SceUid): Int

public expect fun sceKernelWaitThreadEnd(thid: SceUid, timeout: MutPtr): Int

public expect fun sceKernelWaitThreadEndCB(thid: SceUid, timeout: MutPtr): Int

public expect fun sceKernelDelayThread(delay: UInt): Int

public expect fun sceKernelDelayThreadCB(delay: UInt): Int

public expect fun sceKernelDelaySysClockThread(delay: MutPtr): Int

public expect fun sceKernelDelaySysClockThreadCB(delay: MutPtr): Int

public expect fun sceKernelChangeCurrentThreadAttr(unknown: Int, attr: Int): Int

public expect fun sceKernelChangeThreadPriority(thid: SceUid, priority: Int): Int

public expect fun sceKernelRotateThreadReadyQueue(priority: Int): Int

public expect fun sceKernelReleaseWaitThread(thid: SceUid): Int

public expect fun sceKernelGetThreadId(): Int

public expect fun sceKernelGetThreadCurrentPriority(): Int

public expect fun sceKernelGetThreadExitStatus(thid: SceUid): Int

public expect fun sceKernelCheckThreadStack(): Int

public expect fun sceKernelGetThreadStackFreeSize(thid: SceUid): Int

public expect fun sceKernelReferThreadStatus(thid: SceUid, info: MutPtr): Int

public expect fun sceKernelReferThreadRunStatus(thid: SceUid, status: MutPtr): Int

public expect fun sceKernelCreateSema(name: ConstPtr, attr: UInt, initVal: Int, maxVal: Int, option: MutPtr): SceUid

public expect fun sceKernelDeleteSema(semaId: SceUid): Int

public expect fun sceKernelSignalSema(semaId: SceUid, signal: Int): Int

public expect fun sceKernelWaitSema(semaId: SceUid, signal: Int, timeout: MutPtr): Int

public expect fun sceKernelWaitSemaCB(semaId: SceUid, signal: Int, timeout: MutPtr): Int

public expect fun sceKernelPollSema(semaId: SceUid, signal: Int): Int

public expect fun sceKernelReferSemaStatus(semaId: SceUid, info: MutPtr): Int

public expect fun sceKernelCreateEventFlag(name: ConstPtr, attr: Int, bits: Int, opt: MutPtr): SceUid

public expect fun sceKernelSetEventFlag(evId: SceUid, bits: UInt): Int

public expect fun sceKernelClearEventFlag(evId: SceUid, bits: UInt): Int

public expect fun sceKernelPollEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr): Int

public expect fun sceKernelWaitEventFlag(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelWaitEventFlagCB(evId: SceUid, bits: UInt, wait: Int, outBits: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelDeleteEventFlag(evId: SceUid): Int

public expect fun sceKernelReferEventFlagStatus(event: SceUid, status: MutPtr): Int

public expect fun sceKernelCreateMbx(name: ConstPtr, attr: UInt, option: MutPtr): SceUid

public expect fun sceKernelDeleteMbx(mbxId: SceUid): Int

public expect fun sceKernelSendMbx(mbxId: SceUid, message: MutPtr): Int

public expect fun sceKernelReceiveMbx(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelReceiveMbxCB(mbxId: SceUid, message: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelPollMbx(mbxId: SceUid, pmessage: MutPtr): Int

public expect fun sceKernelCancelReceiveMbx(mbxId: SceUid, num: MutPtr): Int

public expect fun sceKernelReferMbxStatus(mbxId: SceUid, info: MutPtr): Int

public expect fun sceKernelSetAlarm(clock: UInt, handler: CFnPtr, common: MutPtr): SceUid

public expect fun sceKernelSetSysClockAlarm(clock: MutPtr, handler: MutPtr, common: MutPtr): SceUid

public expect fun sceKernelCancelAlarm(alarmId: SceUid): Int

public expect fun sceKernelReferAlarmStatus(alarmId: SceUid, info: MutPtr): Int

public expect fun sceKernelCreateCallback(name: ConstPtr, func: CFnPtr, arg: MutPtr): SceUid

public expect fun sceKernelReferCallbackStatus(cb: SceUid, status: MutPtr): Int

public expect fun sceKernelDeleteCallback(cb: SceUid): Int

public expect fun sceKernelNotifyCallback(cb: SceUid, arg2: Int): Int

public expect fun sceKernelCancelCallback(cb: SceUid): Int

public expect fun sceKernelGetCallbackCount(cb: SceUid): Int

public expect fun sceKernelCheckCallback(): Int

public expect fun sceKernelGetThreadmanIdList(type: SceKernelIdListType, readBuf: MutPtr, readBufSize: Int, idCount: MutPtr): Int

public expect fun sceKernelReferSystemStatus(status: MutPtr): Int

public expect fun sceKernelCreateMsgPipe(name: ConstPtr, part: Int, attr: Int, unk1: MutPtr, opt: MutPtr): SceUid

public expect fun sceKernelDeleteMsgPipe(uid: SceUid): Int

public expect fun sceKernelSendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelSendMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelTrySendMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int

public expect fun sceKernelReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelReceiveMsgPipeCB(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelTryReceiveMsgPipe(uid: SceUid, message: MutPtr, size: UInt, unk1: Int, unk2: MutPtr): Int

public expect fun sceKernelCancelMsgPipe(uid: SceUid, send: MutPtr, recv: MutPtr): Int

public expect fun sceKernelReferMsgPipeStatus(uid: SceUid, info: MutPtr): Int

public expect fun sceKernelCreateVpl(name: ConstPtr, part: Int, attr: Int, size: UInt, opt: MutPtr): SceUid

public expect fun sceKernelDeleteVpl(uid: SceUid): Int

public expect fun sceKernelAllocateVpl(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelAllocateVplCB(uid: SceUid, size: UInt, data: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelTryAllocateVpl(uid: SceUid, size: UInt, data: MutPtr): Int

public expect fun sceKernelFreeVpl(uid: SceUid, data: MutPtr): Int

public expect fun sceKernelCancelVpl(uid: SceUid, num: MutPtr): Int

public expect fun sceKernelReferVplStatus(uid: SceUid, info: MutPtr): Int

public expect fun sceKernelCreateFpl(name: ConstPtr, part: Int, attr: Int, size: UInt, blocks: UInt, opt: MutPtr): Int

public expect fun sceKernelDeleteFpl(uid: SceUid): Int

public expect fun sceKernelAllocateFpl(uid: SceUid, data: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelAllocateFplCB(uid: SceUid, data: MutPtr, timeout: MutPtr): Int

public expect fun sceKernelTryAllocateFpl(uid: SceUid, data: MutPtr): Int

public expect fun sceKernelFreeFpl(uid: SceUid, data: MutPtr): Int

public expect fun sceKernelCancelFpl(uid: SceUid, pnum: MutPtr): Int

public expect fun sceKernelReferFplStatus(uid: SceUid, info: MutPtr): Int

public expect fun sceKernelUSec2SysClock(usec: UInt, clock: MutPtr): Int

public expect fun sceKernelUSec2SysClockWide(usec: UInt): Long

public expect fun sceKernelSysClock2USec(clock: MutPtr, low: MutPtr, high: MutPtr): Int

public expect fun sceKernelSysClock2USecWide(clock: Long, low: MutPtr, high: MutPtr): Int

public expect fun sceKernelGetSystemTime(time: MutPtr): Int

public expect fun sceKernelGetSystemTimeWide(): Long

public expect fun sceKernelGetSystemTimeLow(): UInt

public expect fun sceKernelCreateVTimer(name: ConstPtr, opt: MutPtr): SceUid

public expect fun sceKernelDeleteVTimer(uid: SceUid): Int

public expect fun sceKernelGetVTimerBase(uid: SceUid, base: MutPtr): Int

public expect fun sceKernelGetVTimerBaseWide(uid: SceUid): Long

public expect fun sceKernelGetVTimerTime(uid: SceUid, time: MutPtr): Int

public expect fun sceKernelGetVTimerTimeWide(uid: SceUid): Long

public expect fun sceKernelSetVTimerTime(uid: SceUid, time: MutPtr): Int

public expect fun sceKernelSetVTimerTimeWide(uid: SceUid, time: Long): Long

public expect fun sceKernelStartVTimer(uid: SceUid): Int

public expect fun sceKernelStopVTimer(uid: SceUid): Int

public expect fun sceKernelSetVTimerHandler(uid: SceUid, time: MutPtr, handler: CFnPtr, common: MutPtr): Int

public expect fun sceKernelSetVTimerHandlerWide(uid: SceUid, time: Long, handler: CFnPtr, common: MutPtr): Int

public expect fun sceKernelCancelVTimerHandler(uid: SceUid): Int

public expect fun sceKernelReferVTimerStatus(uid: SceUid, info: MutPtr): Int

public expect fun sceKernelRegisterThreadEventHandler(name: ConstPtr, threadId: SceUid, mask: Int, handler: CFnPtr, common: MutPtr): SceUid

public expect fun sceKernelReleaseThreadEventHandler(uid: SceUid): Int

public expect fun sceKernelReferThreadEventHandlerStatus(uid: SceUid, info: MutPtr): Int

public expect fun sceKernelReferThreadProfiler(): MutPtr

public expect fun sceKernelReferGlobalProfiler(): MutPtr

public expect fun sceUsbStart(driverName: ConstPtr, size: Int, args: MutPtr): Int

public expect fun sceUsbStop(driverName: ConstPtr, size: Int, args: MutPtr): Int

public expect fun sceUsbActivate(pid: UInt): Int

public expect fun sceUsbDeactivate(pid: UInt): Int

public expect fun sceUsbGetState(): Int

public expect fun sceUsbGetDrvState(driverName: ConstPtr): Int

public expect fun sceUsbCamSetupStill(param: MutPtr): Int

public expect fun sceUsbCamSetupStillEx(param: MutPtr): Int

public expect fun sceUsbCamStillInputBlocking(buf: MutPtr, size: Usize): Int

public expect fun sceUsbCamStillInput(buf: MutPtr, size: Usize): Int

public expect fun sceUsbCamStillWaitInputEnd(): Int

public expect fun sceUsbCamStillPollInputEnd(): Int

public expect fun sceUsbCamStillCancelInput(): Int

public expect fun sceUsbCamStillGetInputLength(): Int

public expect fun sceUsbCamSetupVideo(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int

public expect fun sceUsbCamSetupVideoEx(param: MutPtr, workArea: MutPtr, workAreaSize: Int): Int

public expect fun sceUsbCamStartVideo(): Int

public expect fun sceUsbCamStopVideo(): Int

public expect fun sceUsbCamReadVideoFrameBlocking(buf: MutPtr, size: Usize): Int

public expect fun sceUsbCamReadVideoFrame(buf: MutPtr, size: Usize): Int

public expect fun sceUsbCamWaitReadVideoFrameEnd(): Int

public expect fun sceUsbCamPollReadVideoFrameEnd(): Int

public expect fun sceUsbCamGetReadVideoFrameSize(): Int

public expect fun sceUsbCamSetSaturation(saturation: Int): Int

public expect fun sceUsbCamSetBrightness(brightness: Int): Int

public expect fun sceUsbCamSetContrast(contrast: Int): Int

public expect fun sceUsbCamSetSharpness(sharpness: Int): Int

public expect fun sceUsbCamSetImageEffectMode(effectMode: UsbCamEffectMode): Int

public expect fun sceUsbCamSetEvLevel(exposureLevel: UsbCamEvLevel): Int

public expect fun sceUsbCamSetReverseMode(reverseFlags: Int): Int

public expect fun sceUsbCamSetZoom(zoom: Int): Int

public expect fun sceUsbCamGetSaturation(saturation: MutPtr): Int

public expect fun sceUsbCamGetBrightness(brightness: MutPtr): Int

public expect fun sceUsbCamGetContrast(contrast: MutPtr): Int

public expect fun sceUsbCamGetSharpness(sharpness: MutPtr): Int

public expect fun sceUsbCamGetImageEffectMode(effectMode: MutPtr): Int

public expect fun sceUsbCamGetEvLevel(exposureLevel: MutPtr): Int

public expect fun sceUsbCamGetReverseMode(reverseFlags: MutPtr): Int

public expect fun sceUsbCamGetZoom(zoom: MutPtr): Int

public expect fun sceUsbCamAutoImageReverseSW(on: Int): Int

public expect fun sceUsbCamGetAutoImageReverseState(): Int

public expect fun sceUsbCamGetLensDirection(): Int

public expect fun sceUsbstorBootRegisterNotify(eventFlag: SceUid): Int

public expect fun sceUsbstorBootUnregisterNotify(eventFlag: UInt): Int

public expect fun sceUsbstorBootSetCapacity(size: UInt): Int

public expect fun scePowerRegisterCallback(slot: Int, cbid: SceUid): Int

public expect fun scePowerUnregisterCallback(slot: Int): Int

public expect fun scePowerIsPowerOnline(): Int

public expect fun scePowerIsBatteryExist(): Int

public expect fun scePowerIsBatteryCharging(): Int

public expect fun scePowerGetBatteryChargingStatus(): Int

public expect fun scePowerIsLowBattery(): Int

public expect fun scePowerGetBatteryLifePercent(): Int

public expect fun scePowerGetBatteryLifeTime(): Int

public expect fun scePowerGetBatteryTemp(): Int

public expect fun scePowerGetBatteryElec(): Int

public expect fun scePowerGetBatteryVolt(): Int

public expect fun scePowerSetCpuClockFrequency(cpufreq: Int): Int

public expect fun scePowerSetBusClockFrequency(busfreq: Int): Int

public expect fun scePowerGetCpuClockFrequency(): Int

public expect fun scePowerGetCpuClockFrequencyInt(): Int

public expect fun scePowerGetCpuClockFrequencyFloat(): Float

public expect fun scePowerGetBusClockFrequency(): Int

public expect fun scePowerGetBusClockFrequencyInt(): Int

public expect fun scePowerGetBusClockFrequencyFloat(): Float

public expect fun scePowerSetClockFrequency(pllfreq: Int, cpufreq: Int, busfreq: Int): Int

public expect fun scePowerLock(unknown: Int): Int

public expect fun scePowerUnlock(unknown: Int): Int

public expect fun scePowerTick(t: PowerTick): Int

public expect fun scePowerGetIdleTimer(): Int

public expect fun scePowerIdleTimerEnable(unknown: Int): Int

public expect fun scePowerIdleTimerDisable(unknown: Int): Int

public expect fun scePowerRequestStandby(): Int

public expect fun scePowerRequestSuspend(): Int

public expect fun sceWlanDevIsPowerOn(): Int

public expect fun sceWlanGetSwitchState(): Int

public expect fun sceWlanGetEtherAddr(etherAddr: MutPtr): Int

public expect fun sceWlanDevAttach(): Int

public expect fun sceWlanDevDetach(): Int

public expect fun sceRtcGetTickResolution(): UInt

public expect fun sceRtcGetCurrentTick(tick: MutPtr): Int

public expect fun sceRtcGetCurrentClock(tm: MutPtr, tz: Int): Int

public expect fun sceRtcGetCurrentClockLocalTime(tm: MutPtr): Int

public expect fun sceRtcConvertUtcToLocalTime(tickUtc: ConstPtr, tickLocal: MutPtr): Int

public expect fun sceRtcConvertLocalTimeToUTC(tickLocal: ConstPtr, tickUtc: MutPtr): Int

public expect fun sceRtcIsLeapYear(year: Int): Int

public expect fun sceRtcGetDaysInMonth(year: Int, month: Int): Int

public expect fun sceRtcGetDayOfWeek(year: Int, month: Int, day: Int): Int

public expect fun sceRtcCheckValid(date: ConstPtr): Int

public expect fun sceRtcSetTick(date: MutPtr, tick: ConstPtr): Int

public expect fun sceRtcGetTick(date: ConstPtr, tick: MutPtr): Int

public expect fun sceRtcCompareTick(tick1: ConstPtr, tick2: ConstPtr): Int

public expect fun sceRtcTickAddTicks(destTick: MutPtr, srcTick: ConstPtr, numTicks: ULong): Int

public expect fun sceRtcTickAddMicroseconds(destTick: MutPtr, srcTick: ConstPtr, numMs: ULong): Int

public expect fun sceRtcTickAddSeconds(destTick: MutPtr, srcTick: ConstPtr, numSeconds: ULong): Int

public expect fun sceRtcTickAddMinutes(destTick: MutPtr, srcTick: ConstPtr, numMinutes: ULong): Int

public expect fun sceRtcTickAddHours(destTick: MutPtr, srcTick: ConstPtr, numHours: ULong): Int

public expect fun sceRtcTickAddDays(destTick: MutPtr, srcTick: ConstPtr, numDays: ULong): Int

public expect fun sceRtcTickAddWeeks(destTick: MutPtr, srcTick: ConstPtr, numWeeks: ULong): Int

public expect fun sceRtcTickAddMonths(destTick: MutPtr, srcTick: ConstPtr, numMonths: ULong): Int

public expect fun sceRtcTickAddYears(destTick: MutPtr, srcTick: ConstPtr, numYears: ULong): Int

public expect fun sceRtcSetTimeT(date: MutPtr, time: UInt): Int

public expect fun sceRtcGetTimeT(date: ConstPtr, time: MutPtr): Int

public expect fun sceRtcSetTime64T(date: MutPtr, time: ULong): Int

public expect fun sceRtcGetTime64T(date: ConstPtr, time: MutPtr): Int

public expect fun sceRtcSetDosTime(date: MutPtr, dosTime: UInt): Int

public expect fun sceRtcGetDosTime(date: MutPtr, dosTime: UInt): Int

public expect fun sceRtcSetWin32FileTime(date: MutPtr, time: MutPtr): Int

public expect fun sceRtcGetWin32FileTime(date: MutPtr, time: MutPtr): Int

public expect fun sceRtcParseDateTime(destTick: MutPtr, dateString: ConstPtr): Int

public expect fun sceRtcFormatRFC3339(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int

public expect fun sceRtcFormatRFC3339LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int

public expect fun sceRtcParseRFC3339(pUtc: MutPtr, pszDateTime: ConstPtr): Int

public expect fun sceRtcFormatRFC2822(pszDateTime: MutPtr, pUtc: ConstPtr, timeZoneMinutes: Int): Int

public expect fun sceRtcFormatRFC2822LocalTime(pszDateTime: MutPtr, pUtc: ConstPtr): Int

public expect fun sceIoOpen(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid

public expect fun sceIoOpenAsync(file: ConstPtr, flags: Int, permissions: IoPermissions): SceUid

public expect fun sceIoClose(fd: SceUid): Int

public expect fun sceIoCloseAsync(fd: SceUid): Int

public expect fun sceIoRead(fd: SceUid, data: MutPtr, size: UInt): Int

public expect fun sceIoReadAsync(fd: SceUid, data: MutPtr, size: UInt): Int

public expect fun sceIoWrite(fd: SceUid, data: ConstPtr, size: Usize): Int

public expect fun sceIoWriteAsync(fd: SceUid, data: ConstPtr, size: UInt): Int

public expect fun sceIoLseek(fd: SceUid, offset: Long, whence: IoWhence): Long

public expect fun sceIoLseekAsync(fd: SceUid, offset: Long, whence: IoWhence): Int

public expect fun sceIoLseek32(fd: SceUid, offset: Int, whence: IoWhence): Int

public expect fun sceIoLseek32Async(fd: SceUid, offset: Int, whence: IoWhence): Int

public expect fun sceIoRemove(file: ConstPtr): Int

public expect fun sceIoMkdir(dir: ConstPtr, mode: IoPermissions): Int

public expect fun sceIoRmdir(path: ConstPtr): Int

public expect fun sceIoChdir(path: ConstPtr): Int

public expect fun sceIoRename(oldname: ConstPtr, newname: ConstPtr): Int

public expect fun sceIoDopen(dirname: ConstPtr): SceUid

public expect fun sceIoDread(fd: SceUid, dir: MutPtr): Int

public expect fun sceIoDclose(fd: SceUid): Int

public expect fun sceIoDevctl(dev: ConstPtr, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int

public expect fun sceIoAssign(dev1: ConstPtr, dev2: ConstPtr, dev3: ConstPtr, mode: IoAssignPerms, unk1: MutPtr, unk2: Int): Int

public expect fun sceIoUnassign(dev: ConstPtr): Int

public expect fun sceIoGetstat(file: ConstPtr, stat: MutPtr): Int

public expect fun sceIoChstat(file: ConstPtr, stat: MutPtr, bits: Int): Int

public expect fun sceIoIoctl(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int

public expect fun sceIoIoctlAsync(fd: SceUid, cmd: UInt, indata: MutPtr, inlen: Int, outdata: MutPtr, outlen: Int): Int

public expect fun sceIoSync(device: ConstPtr, unk: UInt): Int

public expect fun sceIoWaitAsync(fd: SceUid, res: MutPtr): Int

public expect fun sceIoWaitAsyncCB(fd: SceUid, res: MutPtr): Int

public expect fun sceIoPollAsync(fd: SceUid, res: MutPtr): Int

public expect fun sceIoGetAsyncStat(fd: SceUid, poll: Int, res: MutPtr): Int

public expect fun sceIoCancel(fd: SceUid): Int

public expect fun sceIoGetDevType(fd: SceUid): Int

public expect fun sceIoChangeAsyncPriority(fd: SceUid, pri: Int): Int

public expect fun sceIoSetAsyncCallback(fd: SceUid, cb: SceUid, argp: MutPtr): Int

public expect fun sceJpegInitMJpeg(): Int

public expect fun sceJpegFinishMJpeg(): Int

public expect fun sceJpegCreateMJpeg(width: Int, height: Int): Int

public expect fun sceJpegDeleteMJpeg(): Int

public expect fun sceJpegDecodeMJpeg(jpegBuf: MutPtr, size: Usize, rgba: MutPtr, unk: UInt): Int

public expect fun sceUmdCheckMedium(): Int

public expect fun sceUmdGetDiscInfo(info: MutPtr): Int

public expect fun sceUmdActivate(unit: Int, drive: ConstPtr): Int

public expect fun sceUmdDeactivate(unit: Int, drive: ConstPtr): Int

public expect fun sceUmdWaitDriveStat(state: Int): Int

public expect fun sceUmdWaitDriveStatWithTimer(state: Int, timeout: UInt): Int

public expect fun sceUmdWaitDriveStatCB(state: Int, timeout: UInt): Int

public expect fun sceUmdCancelWaitDriveStat(): Int

public expect fun sceUmdGetDriveStat(): Int

public expect fun sceUmdGetErrorStat(): Int

public expect fun sceUmdRegisterUMDCallBack(cbid: Int): Int

public expect fun sceUmdUnRegisterUMDCallBack(cbid: Int): Int

public expect fun sceUmdReplacePermit(): Int

public expect fun sceUmdReplaceProhibit(): Int

public expect fun sceMpegInit(): Int

public expect fun sceMpegFinish()

public expect fun sceMpegRingbufferQueryMemSize(packets: Int): Int

public expect fun sceMpegRingbufferConstruct(ringbuffer: MutPtr, packets: Int, data: MutPtr, size: Int, callback: CFnPtr?, cbParam: MutPtr): Int

public expect fun sceMpegRingbufferDestruct(ringbuffer: MutPtr)

public expect fun sceMpegRingbufferAvailableSize(ringbuffer: MutPtr): Int

public expect fun sceMpegRingbufferPut(ringbuffer: MutPtr, numPackets: Int, available: Int): Int

public expect fun sceMpegQueryMemSize(unk: Int): Int

public expect fun sceMpegCreate(handle: SceMpeg, data: MutPtr, size: Int, ringbuffer: MutPtr, frameWidth: Int, unk1: Int, unk2: Int): Int

public expect fun sceMpegDelete(handle: SceMpeg)

public expect fun sceMpegQueryStreamOffset(handle: SceMpeg, buffer: MutPtr, offset: MutPtr): Int

public expect fun sceMpegQueryStreamSize(buffer: MutPtr, size: MutPtr): Int

public expect fun sceMpegRegistStream(handle: SceMpeg, streamId: Int, unk: Int): SceMpegStream

public expect fun sceMpegUnRegistStream(handle: SceMpeg, stream: SceMpegStream)

public expect fun sceMpegFlushAllStream(handle: SceMpeg): Int

public expect fun sceMpegMallocAvcEsBuf(handle: SceMpeg): MutPtr

public expect fun sceMpegFreeAvcEsBuf(handle: SceMpeg, buf: MutPtr)

public expect fun sceMpegQueryAtracEsSize(handle: SceMpeg, esSize: MutPtr, outSize: MutPtr): Int

public expect fun sceMpegInitAu(handle: SceMpeg, esBuffer: MutPtr, au: MutPtr): Int

public expect fun sceMpegGetAvcAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int

public expect fun sceMpegAvcDecodeMode(handle: SceMpeg, mode: MutPtr): Int

public expect fun sceMpegAvcDecode(handle: SceMpeg, au: MutPtr, iframeWidth: Int, buffer: MutPtr, init: MutPtr): Int

public expect fun sceMpegAvcDecodeStop(handle: SceMpeg, frameWidth: Int, buffer: MutPtr, status: MutPtr): Int

public expect fun sceMpegGetAtracAu(handle: SceMpeg, stream: SceMpegStream, au: MutPtr, unk: MutPtr): Int

public expect fun sceMpegAtracDecode(handle: SceMpeg, au: MutPtr, buffer: MutPtr, init: Int): Int

public expect fun sceMpegBaseYCrCbCopyVme(yuvBuffer: MutPtr, buffer: MutPtr, type: Int): Int

public expect fun sceMpegBaseCscInit(width: Int): Int

public expect fun sceMpegBaseCscVme(rgbBuffer: MutPtr, rgbBuffer2: MutPtr, width: Int, yCrCbBuffer: MutPtr): Int

public expect fun sceMpegbaseBea18f91(lli: MutPtr): Int

public expect fun sceHprmPeekCurrentKey(key: MutPtr): Int

public expect fun sceHprmPeekLatch(latch: MutPtr): Int

public expect fun sceHprmReadLatch(latch: MutPtr): Int

public expect fun sceHprmIsHeadphoneExist(): Int

public expect fun sceHprmIsRemoteExist(): Int

public expect fun sceHprmIsMicrophoneExist(): Int

public expect fun sceGuDepthBuffer(zbp: MutPtr, zbw: Int)

public expect fun sceGuDispBuffer(width: Int, height: Int, dispbp: MutPtr, dispbw: Int)

public expect fun sceGuDrawBuffer(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int)

public expect fun sceGuDrawBufferList(psm: DisplayPixelFormat, fbp: MutPtr, fbw: Int)

public expect fun sceGuDisplay(state: Boolean): Boolean

public expect fun sceGuDepthFunc(function: DepthFunc)

public expect fun sceGuDepthMask(mask: Int)

public expect fun sceGuDepthOffset(offset: Int)

public expect fun sceGuDepthRange(near: Int, far: Int)

public expect fun sceGuFog(near: Float, far: Float, color: UInt)

public expect fun sceGuInit()

public expect fun sceGuTerm()

public expect fun sceGuBreak(mode: Int)

public expect fun sceGuContinue()

public expect fun sceGuSetCallback(signal: GuCallbackId, callback: CFnPtr?): CFnPtr?

public expect fun sceGuSignal(behavior: SignalBehavior, signal: Int)

public expect fun sceGuSendCommandf(cmd: GeCommand, argument: Float)

public expect fun sceGuSendCommandi(cmd: GeCommand, argument: Int)

public expect fun sceGuGetMemory(size: Int): MutPtr

public expect fun sceGuStart(contextType: GuContextType, list: MutPtr)

public expect fun sceGuFinish(): Int

public expect fun sceGuFinishId(id: UInt): Int

public expect fun sceGuCallList(list: ConstPtr)

public expect fun sceGuCallMode(mode: Int)

public expect fun sceGuCheckList(): Int

public expect fun sceGuSendList(mode: GuQueueMode, list: ConstPtr, context: MutPtr)

public expect fun sceGuSwapBuffers(): MutPtr

public expect fun sceGuSync(mode: GuSyncMode, behavior: GuSyncBehavior): GeListState

public expect fun sceGuDrawArray(prim: GuPrimitive, vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGuBeginObject(vtype: Int, count: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGuEndObject()

public expect fun sceGuSetStatus(state: GuState, status: Int)

public expect fun sceGuGetStatus(state: GuState): Boolean

public expect fun sceGuSetAllStatus(status: Int)

public expect fun sceGuGetAllStatus(): Int

public expect fun sceGuEnable(state: GuState)

public expect fun sceGuDisable(state: GuState)

public expect fun sceGuLight(light: Int, type: LightType, components: Int, position: ScePspFVector3)

public expect fun sceGuLightAtt(light: Int, atten0: Float, atten1: Float, atten2: Float)

public expect fun sceGuLightColor(light: Int, component: Int, color: UInt)

public expect fun sceGuLightMode(mode: LightMode)

public expect fun sceGuLightSpot(light: Int, direction: ScePspFVector3, exponent: Float, cutoff: Float)

public expect fun sceGuClear(flags: Int)

public expect fun sceGuClearColor(color: UInt)

public expect fun sceGuClearDepth(depth: UInt)

public expect fun sceGuClearStencil(stencil: UInt)

public expect fun sceGuPixelMask(mask: UInt)

public expect fun sceGuColor(color: UInt)

public expect fun sceGuColorFunc(func: ColorFunc, color: UInt, mask: UInt)

public expect fun sceGuColorMaterial(components: Int)

public expect fun sceGuAlphaFunc(func: AlphaFunc, value: Int, mask: Int)

public expect fun sceGuAmbient(color: UInt)

public expect fun sceGuAmbientColor(color: UInt)

public expect fun sceGuBlendFunc(op: BlendOp, src: BlendSrc, dest: BlendDst, srcFix: UInt, destFix: UInt)

public expect fun sceGuMaterial(components: Int, color: UInt)

public expect fun sceGuModelColor(emissive: UInt, ambient: UInt, diffuse: UInt, specular: UInt)

public expect fun sceGuStencilFunc(func: StencilFunc, ref: Int, mask: Int)

public expect fun sceGuStencilOp(fail: StencilOperation, zfail: StencilOperation, zpass: StencilOperation)

public expect fun sceGuSpecular(power: Float)

public expect fun sceGuFrontFace(order: FrontFaceDirection)

public expect fun sceGuLogicalOp(op: LogicalOperation)

public expect fun sceGuSetDither(matrix: ScePspIMatrix4)

public expect fun sceGuShadeModel(mode: ShadingModel)

public expect fun sceGuCopyImage(psm: DisplayPixelFormat, sx: Int, sy: Int, width: Int, height: Int, srcw: Int, src: MutPtr, dx: Int, dy: Int, destw: Int, dest: MutPtr)

public expect fun sceGuTexEnvColor(color: UInt)

public expect fun sceGuTexFilter(min: TextureFilter, mag: TextureFilter)

public expect fun sceGuTexFlush()

public expect fun sceGuTexFunc(tfx: TextureEffect, tcc: TextureColorComponent)

public expect fun sceGuTexImage(mipmap: MipmapLevel, width: Int, height: Int, tbw: Int, tbp: ConstPtr)

public expect fun sceGuTexLevelMode(mode: TextureLevelMode, bias: Float)

public expect fun sceGuTexMapMode(mode: TextureMapMode, a1: UInt, a2: UInt)

public expect fun sceGuTexMode(tpsm: TexturePixelFormat, maxmips: Int, a2: Int, swizzle: Int)

public expect fun sceGuTexOffset(u: Float, v: Float)

public expect fun sceGuTexProjMapMode(mode: TextureProjectionMapMode)

public expect fun sceGuTexScale(u: Float, v: Float)

public expect fun sceGuTexSlope(slope: Float)

public expect fun sceGuTexSync()

public expect fun sceGuTexWrap(u: GuTexWrapMode, v: GuTexWrapMode)

public expect fun sceGuClutLoad(numBlocks: Int, cbp: ConstPtr)

public expect fun sceGuClutMode(cpsm: ClutPixelFormat, shift: UInt, mask: UInt, a3: UInt)

public expect fun sceGuOffset(x: UInt, y: UInt)

public expect fun sceGuScissor(x: Int, y: Int, w: Int, h: Int)

public expect fun sceGuViewport(cx: Int, cy: Int, width: Int, height: Int)

public expect fun sceGuDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGuPatchDivide(ulevel: UInt, vlevel: UInt)

public expect fun sceGuPatchFrontFace(a0: UInt)

public expect fun sceGuPatchPrim(prim: PatchPrimitive)

public expect fun sceGuDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGuSetMatrix(type: MatrixMode, matrix: ScePspFMatrix4)

public expect fun sceGuBoneMatrix(index: UInt, matrix: ScePspFMatrix4)

public expect fun sceGuMorphWeight(index: Int, weight: Float)

public expect fun sceGuDrawArrayN(primitiveType: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGumDrawArray(prim: GuPrimitive, vType: Int, count: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGumDrawArrayN(prim: GuPrimitive, vType: Int, count: Int, a3: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGumDrawBezier(vType: Int, uCount: Int, vCount: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGumDrawSpline(vType: Int, uCount: Int, vCount: Int, uEdge: Int, vEdge: Int, indices: ConstPtr, vertices: ConstPtr)

public expect fun sceGumFastInverse()

public expect fun sceGumFullInverse()

public expect fun sceGumLoadIdentity()

public expect fun sceGumLoadMatrix(m: ScePspFMatrix4)

public expect fun sceGumLookAt(eye: ScePspFVector3, center: ScePspFVector3, up: ScePspFVector3)

public expect fun sceGumMatrixMode(mode: MatrixMode)

public expect fun sceGumMultMatrix(m: ScePspFMatrix4)

public expect fun sceGumOrtho(left: Float, right: Float, bottom: Float, top: Float, near: Float, far: Float)

public expect fun sceGumPerspective(fovy: Float, aspect: Float, near: Float, far: Float)

public expect fun sceGumPopMatrix()

public expect fun sceGumPushMatrix()

public expect fun sceGumRotateX(angle: Float)

public expect fun sceGumRotateY(angle: Float)

public expect fun sceGumRotateZ(angle: Float)

public expect fun sceGumRotateXYZ(v: ScePspFVector3)

public expect fun sceGumRotateZYX(v: ScePspFVector3)

public expect fun sceGumScale(v: ScePspFVector3)

public expect fun sceGumStoreMatrix(m: ScePspFMatrix4)

public expect fun sceGumTranslate(v: ScePspFVector3)

public expect fun sceGumUpdateMatrix()

public expect fun sceMp3ReserveMp3Handle(args: MutPtr): Int

public expect fun sceMp3ReleaseMp3Handle(handle: Mp3Handle): Int

public expect fun sceMp3InitResource(): Int

public expect fun sceMp3TermResource(): Int

public expect fun sceMp3Init(handle: Mp3Handle): Int

public expect fun sceMp3Decode(handle: Mp3Handle, dst: MutPtr): Int

public expect fun sceMp3GetInfoToAddStreamData(handle: Mp3Handle, dst: MutPtr, toWrite: MutPtr, srcPos: MutPtr): Int

public expect fun sceMp3NotifyAddStreamData(handle: Mp3Handle, size: Int): Int

public expect fun sceMp3CheckStreamDataNeeded(handle: Mp3Handle): Int

public expect fun sceMp3SetLoopNum(handle: Mp3Handle, loop: Int): Int

public expect fun sceMp3GetLoopNum(handle: Mp3Handle): Int

public expect fun sceMp3GetSumDecodedSample(handle: Mp3Handle): Int

public expect fun sceMp3GetMaxOutputSample(handle: Mp3Handle): Int

public expect fun sceMp3GetSamplingRate(handle: Mp3Handle): Int

public expect fun sceMp3GetBitRate(handle: Mp3Handle): Int

public expect fun sceMp3GetMp3ChannelNum(handle: Mp3Handle): Int

public expect fun sceMp3ResetPlayPosition(handle: Mp3Handle): Int

public expect fun sceRegOpenRegistry(reg: MutPtr, mode: Int, handle: MutPtr): Int

public expect fun sceRegFlushRegistry(handle: RegHandle): Int

public expect fun sceRegCloseRegistry(handle: RegHandle): Int

public expect fun sceRegOpenCategory(handle: RegHandle, name: ConstPtr, mode: Int, dirHandle: MutPtr): Int

public expect fun sceRegRemoveCategory(handle: RegHandle, name: ConstPtr): Int

public expect fun sceRegCloseCategory(dirHandle: RegHandle): Int

public expect fun sceRegFlushCategory(dirHandle: RegHandle): Int

public expect fun sceRegGetKeyInfo(dirHandle: RegHandle, name: ConstPtr, keyHandle: MutPtr, type: MutPtr, size: MutPtr): Int

public expect fun sceRegGetKeyInfoByName(dirHandle: RegHandle, name: ConstPtr, type: MutPtr, size: MutPtr): Int

public expect fun sceRegGetKeyValue(dirHandle: RegHandle, keyHandle: RegHandle, buf: MutPtr, size: Usize): Int

public expect fun sceRegGetKeyValueByName(dirHandle: RegHandle, name: ConstPtr, buf: MutPtr, size: Usize): Int

public expect fun sceRegSetKeyValue(dirHandle: RegHandle, name: ConstPtr, buf: ConstPtr, size: Usize): Int

public expect fun sceRegGetKeysNum(dirHandle: RegHandle, num: MutPtr): Int

public expect fun sceRegGetKeys(dirHandle: RegHandle, buf: MutPtr, num: Int): Int

public expect fun sceRegCreateKey(dirHandle: RegHandle, name: ConstPtr, type: Int, size: Usize): Int

public expect fun sceRegRemoveRegistry(key: MutPtr): Int

public expect fun sceOpenPSIDGetOpenPSID(openpsid: MutPtr): Int

public expect fun sceUtilityMsgDialogInitStart(params: MutPtr): Int

public expect fun sceUtilityMsgDialogShutdownStart()

public expect fun sceUtilityMsgDialogGetStatus(): Int

public expect fun sceUtilityMsgDialogUpdate(n: Int)

public expect fun sceUtilityMsgDialogAbort(): Int

public expect fun sceUtilityNetconfInitStart(data: MutPtr): Int

public expect fun sceUtilityNetconfShutdownStart(): Int

public expect fun sceUtilityNetconfUpdate(unknown: Int): Int

public expect fun sceUtilityNetconfGetStatus(): Int

public expect fun sceUtilityCheckNetParam(id: Int): Int

public expect fun sceUtilityGetNetParam(conf: Int, param: NetParam, data: MutPtr): Int

public expect fun sceUtilitySavedataInitStart(params: MutPtr): Int

public expect fun sceUtilitySavedataGetStatus(): Int

public expect fun sceUtilitySavedataShutdownStart(): Int

public expect fun sceUtilitySavedataUpdate(unknown: Int)

public expect fun sceUtilityGameSharingInitStart(params: MutPtr): Int

public expect fun sceUtilityGameSharingShutdownStart()

public expect fun sceUtilityGameSharingGetStatus(): Int

public expect fun sceUtilityGameSharingUpdate(n: Int)

public expect fun sceUtilityHtmlViewerInitStart(params: MutPtr): Int

public expect fun sceUtilityHtmlViewerShutdownStart(): Int

public expect fun sceUtilityHtmlViewerUpdate(n: Int): Int

public expect fun sceUtilityHtmlViewerGetStatus(): Int

public expect fun sceUtilitySetSystemParamInt(id: SystemParamId, value: Int): Int

public expect fun sceUtilitySetSystemParamString(id: SystemParamId, str: ConstPtr): Int

public expect fun sceUtilityGetSystemParamInt(id: SystemParamId, value: MutPtr): Int

public expect fun sceUtilityGetSystemParamString(id: SystemParamId, str: MutPtr, len: Int): Int

public expect fun sceUtilityOskInitStart(params: MutPtr): Int

public expect fun sceUtilityOskShutdownStart(): Int

public expect fun sceUtilityOskUpdate(n: Int): Int

public expect fun sceUtilityOskGetStatus(): Int

public expect fun sceUtilityLoadNetModule(module: NetModule): Int

public expect fun sceUtilityUnloadNetModule(module: NetModule): Int

public expect fun sceUtilityLoadAvModule(module: AvModule): Int

public expect fun sceUtilityUnloadAvModule(module: AvModule): Int

public expect fun sceUtilityLoadUsbModule(module: UsbModule): Int

public expect fun sceUtilityUnloadUsbModule(module: UsbModule): Int

public expect fun sceUtilityLoadModule(module: Module): Int

public expect fun sceUtilityUnloadModule(module: Module): Int

public expect fun sceUtilityCreateNetParam(conf: Int): Int

public expect fun sceUtilitySetNetParam(param: NetParam, value: ConstPtr): Int

public expect fun sceUtilityCopyNetParam(src: Int, dest: Int): Int

public expect fun sceUtilityDeleteNetParam(conf: Int): Int

public expect fun sceNetInit(poolsize: Int, calloutprio: Int, calloutstack: Int, netintrprio: Int, netintrstack: Int): Int

public expect fun sceNetTerm(): Int

public expect fun sceNetFreeThreadinfo(thid: Int): Int

public expect fun sceNetThreadAbort(thid: Int): Int

public expect fun sceNetEtherStrton(name: MutPtr, mac: MutPtr)

public expect fun sceNetEtherNtostr(mac: MutPtr, name: MutPtr)

public expect fun sceNetGetLocalEtherAddr(mac: MutPtr): Int

public expect fun sceNetGetMallocStat(stat: MutPtr): Int

public expect fun sceNetAdhocctlInit(stacksize: Int, priority: Int, adhocId: MutPtr): Int

public expect fun sceNetAdhocctlTerm(): Int

public expect fun sceNetAdhocctlConnect(name: ConstPtr): Int

public expect fun sceNetAdhocctlDisconnect(): Int

public expect fun sceNetAdhocctlGetState(event: MutPtr): Int

public expect fun sceNetAdhocctlCreate(name: ConstPtr): Int

public expect fun sceNetAdhocctlJoin(scaninfo: MutPtr): Int

public expect fun sceNetAdhocctlGetAdhocId(id: MutPtr): Int

public expect fun sceNetAdhocctlCreateEnterGameMode(name: ConstPtr, unknown: Int, num: Int, macs: MutPtr, timeout: UInt, unknown2: Int): Int

public expect fun sceNetAdhocctlJoinEnterGameMode(name: ConstPtr, hostmac: MutPtr, timeout: UInt, unknown: Int): Int

public expect fun sceNetAdhocctlGetGameModeInfo(gamemodeinfo: MutPtr): Int

public expect fun sceNetAdhocctlExitGameMode(): Int

public expect fun sceNetAdhocctlGetPeerList(length: MutPtr, buf: MutPtr): Int

public expect fun sceNetAdhocctlGetPeerInfo(mac: MutPtr, size: Int, peerinfo: MutPtr): Int

public expect fun sceNetAdhocctlScan(): Int

public expect fun sceNetAdhocctlGetScanInfo(length: MutPtr, buf: MutPtr): Int

public expect fun sceNetAdhocctlAddHandler(handler: CFnPtr?, unknown: MutPtr): Int

public expect fun sceNetAdhocctlDelHandler(id: Int): Int

public expect fun sceNetAdhocctlGetNameByAddr(mac: MutPtr, nickname: MutPtr): Int

public expect fun sceNetAdhocctlGetAddrByName(nickname: MutPtr, length: MutPtr, buf: MutPtr): Int

public expect fun sceNetAdhocctlGetParameter(params: MutPtr): Int

public expect fun sceNetAdhocInit(): Int

public expect fun sceNetAdhocTerm(): Int

public expect fun sceNetAdhocPdpCreate(mac: MutPtr, port: UShort, bufSize: UInt, unk1: Int): Int

public expect fun sceNetAdhocPdpDelete(id: Int, unk1: Int): Int

public expect fun sceNetAdhocPdpSend(id: Int, destMacAddr: MutPtr, port: UShort, data: MutPtr, len: UInt, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocPdpRecv(id: Int, srcMacAddr: MutPtr, port: MutPtr, data: MutPtr, dataLength: MutPtr, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocGetPdpStat(size: MutPtr, stat: MutPtr): Int

public expect fun sceNetAdhocGameModeCreateMaster(data: MutPtr, size: Int): Int

public expect fun sceNetAdhocGameModeCreateReplica(mac: MutPtr, data: MutPtr, size: Int): Int

public expect fun sceNetAdhocGameModeUpdateMaster(): Int

public expect fun sceNetAdhocGameModeUpdateReplica(id: Int, unk1: Int): Int

public expect fun sceNetAdhocGameModeDeleteMaster(): Int

public expect fun sceNetAdhocGameModeDeleteReplica(id: Int): Int

public expect fun sceNetAdhocPtpOpen(srcmac: MutPtr, srcport: UShort, destmac: MutPtr, destport: UShort, bufSize: UInt, delay: UInt, count: Int, unk1: Int): Int

public expect fun sceNetAdhocPtpConnect(id: Int, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocPtpListen(srcmac: MutPtr, srcport: UShort, bufSize: UInt, delay: UInt, count: Int, queue: Int, unk1: Int): Int

public expect fun sceNetAdhocPtpAccept(id: Int, mac: MutPtr, port: MutPtr, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocPtpSend(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocPtpRecv(id: Int, data: MutPtr, dataSize: MutPtr, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocPtpFlush(id: Int, timeout: UInt, nonblock: Int): Int

public expect fun sceNetAdhocPtpClose(id: Int, unk1: Int): Int

public expect fun sceNetAdhocGetPtpStat(size: MutPtr, stat: MutPtr): Int

public expect fun sceNetAdhocMatchingInit(memsize: Int): Int

public expect fun sceNetAdhocMatchingTerm(): Int

public expect fun sceNetAdhocMatchingCreate(mode: AdhocMatchingMode, maxPeers: Int, port: UShort, bufSize: Int, helloDelay: UInt, pingDelay: UInt, initCount: Int, msgDelay: UInt, callback: CFnPtr?): Int

public expect fun sceNetAdhocMatchingDelete(matchingId: Int): Int

public expect fun sceNetAdhocMatchingStart(matchingId: Int, evthPri: Int, evthStack: Int, inthPri: Int, inthStack: Int, optLen: Int, optData: MutPtr): Int

public expect fun sceNetAdhocMatchingStop(matchingId: Int): Int

public expect fun sceNetAdhocMatchingSelectTarget(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int

public expect fun sceNetAdhocMatchingCancelTarget(matchingId: Int, mac: MutPtr): Int

public expect fun sceNetAdhocMatchingCancelTargetWithOpt(matchingId: Int, mac: MutPtr, optLen: Int, optData: MutPtr): Int

public expect fun sceNetAdhocMatchingSendData(matchingId: Int, mac: MutPtr, dataLen: Int, data: MutPtr): Int

public expect fun sceNetAdhocMatchingAbortSendData(matchingId: Int, mac: MutPtr): Int

public expect fun sceNetAdhocMatchingSetHelloOpt(matchingId: Int, optLen: Int, optData: MutPtr): Int

public expect fun sceNetAdhocMatchingGetHelloOpt(matchingId: Int, optLen: MutPtr, optData: MutPtr): Int

public expect fun sceNetAdhocMatchingGetMembers(matchingId: Int, length: MutPtr, buf: MutPtr): Int

public expect fun sceNetAdhocMatchingGetPoolMaxAlloc(): Int

public expect fun sceNetAdhocMatchingGetPoolStat(poolstat: MutPtr): Int

public expect fun sceNetApctlInit(stackSize: Int, initPriority: Int): Int

public expect fun sceNetApctlTerm(): Int

public expect fun sceNetApctlGetInfo(code: ApctlInfo, pinfo: MutPtr): Int

public expect fun sceNetApctlAddHandler(handler: CFnPtr?, parg: MutPtr): Int

public expect fun sceNetApctlDelHandler(handlerId: Int): Int

public expect fun sceNetApctlConnect(connIndex: Int): Int

public expect fun sceNetApctlDisconnect(): Int

public expect fun sceNetApctlGetState(pstate: MutPtr): Int

public expect fun sceNetInetInit(): Int

public expect fun sceNetInetTerm(): Int

public expect fun sceNetInetAccept(s: Int, addr: MutPtr, addrLen: MutPtr): Int

public expect fun sceNetInetBind(s: Int, myAddr: ConstPtr, addrLen: SocklenT): Int

public expect fun sceNetInetConnect(s: Int, servAddr: ConstPtr, addrLen: SocklenT): Int

public expect fun sceNetInetGetsockopt(s: Int, level: Int, optName: Int, optVal: MutPtr, optlEn: MutPtr): Int

public expect fun sceNetInetListen(s: Int, backlog: Int): Int

public expect fun sceNetInetRecv(s: Int, buf: MutPtr, len: Usize, flags: Int): Usize

public expect fun sceNetInetRecvfrom(s: Int, buf: MutPtr, flags: Usize, arg1: Int, from: MutPtr, fromLen: MutPtr): Usize

public expect fun sceNetInetSend(s: Int, buf: ConstPtr, len: Usize, flags: Int): Usize

public expect fun sceNetInetSendto(s: Int, buf: ConstPtr, len: Usize, flags: Int, to: ConstPtr, toLen: SocklenT): Usize

public expect fun sceNetInetSetsockopt(s: Int, level: Int, optName: Int, optVal: ConstPtr, optLen: SocklenT): Int

public expect fun sceNetInetShutdown(s: Int, how: Int): Int

public expect fun sceNetInetSocket(domain: Int, type: Int, protocol: Int): Int

public expect fun sceNetInetClose(s: Int): Int

public expect fun sceNetInetGetErrno(): Int

public expect fun sceSslInit(unknown1: Int): Int

public expect fun sceSslEnd(): Int

public expect fun sceSslGetUsedMemoryMax(memory: MutPtr): Int

public expect fun sceSslGetUsedMemoryCurrent(memory: MutPtr): Int

public expect fun sceHttpInit(unknown1: UInt): Int

public expect fun sceHttpEnd(): Int

public expect fun sceHttpCreateTemplate(agent: MutPtr, unknown1: Int, unknown2: Int): Int

public expect fun sceHttpDeleteTemplate(templateid: Int): Int

public expect fun sceHttpCreateConnection(templateid: Int, host: MutPtr, unknown1: MutPtr, port: UShort, unknown2: Int): Int

public expect fun sceHttpCreateConnectionWithURL(templateid: Int, url: ConstPtr, unknown1: Int): Int

public expect fun sceHttpDeleteConnection(connectionId: Int): Int

public expect fun sceHttpCreateRequest(connectionId: Int, method: HttpMethod, path: MutPtr, contentLength: ULong): Int

public expect fun sceHttpCreateRequestWithURL(connectionId: Int, method: HttpMethod, url: MutPtr, contentLength: ULong): Int

public expect fun sceHttpDeleteRequest(requestId: Int): Int

public expect fun sceHttpSendRequest(requestId: Int, data: MutPtr, dataSize: UInt): Int

public expect fun sceHttpAbortRequest(requestId: Int): Int

public expect fun sceHttpReadData(requestId: Int, data: MutPtr, dataSize: UInt): Int

public expect fun sceHttpGetContentLength(requestId: Int, contentLength: MutPtr): Int

public expect fun sceHttpGetStatusCode(requestId: Int, statusCode: MutPtr): Int

public expect fun sceHttpSetResolveTimeOut(id: Int, timeout: UInt): Int

public expect fun sceHttpSetResolveRetry(id: Int, count: Int): Int

public expect fun sceHttpSetConnectTimeOut(id: Int, timeout: UInt): Int

public expect fun sceHttpSetSendTimeOut(id: Int, timeout: UInt): Int

public expect fun sceHttpSetRecvTimeOut(id: Int, timeout: UInt): Int

public expect fun sceHttpEnableKeepAlive(id: Int): Int

public expect fun sceHttpDisableKeepAlive(id: Int): Int

public expect fun sceHttpEnableRedirect(id: Int): Int

public expect fun sceHttpDisableRedirect(id: Int): Int

public expect fun sceHttpEnableCookie(id: Int): Int

public expect fun sceHttpDisableCookie(id: Int): Int

public expect fun sceHttpSaveSystemCookie(): Int

public expect fun sceHttpLoadSystemCookie(): Int

public expect fun sceHttpAddExtraHeader(id: Int, name: MutPtr, value: MutPtr, unknown1: Int): Int

public expect fun sceHttpDeleteHeader(id: Int, name: ConstPtr): Int

public expect fun sceHttpsInit(unknown1: Int, unknown2: Int, unknown3: Int, unknown4: Int): Int

public expect fun sceHttpsEnd(): Int

public expect fun sceHttpsLoadDefaultCert(unknown1: Int, unknown2: Int): Int

public expect fun sceHttpDisableAuth(id: Int): Int

public expect fun sceHttpDisableCache(id: Int): Int

public expect fun sceHttpEnableAuth(id: Int): Int

public expect fun sceHttpEnableCache(id: Int): Int

public expect fun sceHttpEndCache(): Int

public expect fun sceHttpGetAllHeader(request: Int, header: MutPtr, headerSize: MutPtr): Int

public expect fun sceHttpGetNetworkErrno(request: Int, errNum: MutPtr): Int

public expect fun sceHttpGetProxy(id: Int, activateFlag: MutPtr, mode: MutPtr, proxyHost: MutPtr, len: Usize, proxyPort: MutPtr): Int

public expect fun sceHttpInitCache(maxSize: Usize): Int

public expect fun sceHttpSetAuthInfoCB(id: Int, cbfunc: CFnPtr?): Int

public expect fun sceHttpSetProxy(id: Int, activateFlag: Int, mode: Int, newProxyHost: ConstPtr, newProxyPort: UShort): Int

public expect fun sceHttpSetResHeaderMaxSize(id: Int, headerSize: UInt): Int

public expect fun sceHttpSetMallocFunction(mallocFunc: CFnPtr?, freeFunc: CFnPtr?, reallocFunc: CFnPtr?): Int

public expect fun sceNetResolverInit(): Int

public expect fun sceNetResolverCreate(rid: MutPtr, buf: MutPtr, bufLength: UInt): Int

public expect fun sceNetResolverDelete(rid: Int): Int

public expect fun sceNetResolverStartNtoA(rid: Int, hostname: ConstPtr, addr: MutPtr, timeout: UInt, retry: Int): Int

public expect fun sceNetResolverStartAtoN(rid: Int, addr: ConstPtr, hostname: MutPtr, hostnameLen: UInt, timeout: UInt, retry: Int): Int

public expect fun sceNetResolverStop(rid: Int): Int

public expect fun sceNetResolverTerm(): Int
