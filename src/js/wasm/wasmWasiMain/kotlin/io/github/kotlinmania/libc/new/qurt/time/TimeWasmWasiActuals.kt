@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.time

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ClockT
import io.github.kotlinmania.libc.new.qurt.ClockidT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.TimeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeTime")
private external fun wasiLibcNewQurtTimeTime(p0: Int): Long

public actual fun time(tloc: MutPtr): TimeT =
    wasiLibcNewQurtTimeTime(tloc.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeClock")
private external fun wasiLibcNewQurtTimeClock(): Long

public actual fun clock(): ClockT =
    wasiLibcNewQurtTimeClock().toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeDifftime")
private external fun wasiLibcNewQurtTimeDifftime(p0: Long, p1: Long): Double

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    wasiLibcNewQurtTimeDifftime(time1.toLong(), time0.toLong()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeMktime")
private external fun wasiLibcNewQurtTimeMktime(p0: Int): Long

public actual fun mktime(tm: MutPtr): TimeT =
    wasiLibcNewQurtTimeMktime(tm.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeGmtime")
private external fun wasiLibcNewQurtTimeGmtime(p0: Int): Int

public actual fun gmtime(timep: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeGmtime(timep.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeGmtimeR")
private external fun wasiLibcNewQurtTimeGmtimeR(p0: Int, p1: Int): Int

public actual fun gmtimeR(timep: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeGmtimeR(timep.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeLocaltime")
private external fun wasiLibcNewQurtTimeLocaltime(p0: Int): Int

public actual fun localtime(timep: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeLocaltime(timep.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeLocaltimeR")
private external fun wasiLibcNewQurtTimeLocaltimeR(p0: Int, p1: Int): Int

public actual fun localtimeR(timep: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeLocaltimeR(timep.rawAddress.toInt(), result.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeAsctime")
private external fun wasiLibcNewQurtTimeAsctime(p0: Int): Int

public actual fun asctime(tm: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeAsctime(tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeAsctimeR")
private external fun wasiLibcNewQurtTimeAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeAsctimeR(tm.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeCtime")
private external fun wasiLibcNewQurtTimeCtime(p0: Int): Int

public actual fun ctime(timep: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeCtime(timep.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeCtimeR")
private external fun wasiLibcNewQurtTimeCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeCtimeR(timep.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeStrftime")
private external fun wasiLibcNewQurtTimeStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    wasiLibcNewQurtTimeStrftime(s.rawAddress.toInt(), maxsize.toLong(), format.rawAddress.toInt(), timeptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeStrptime")
private external fun wasiLibcNewQurtTimeStrptime(p0: Int, p1: Int, p2: Int): Int

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtTimeStrptime(s.rawAddress.toInt(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeClockGettime")
private external fun wasiLibcNewQurtTimeClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcNewQurtTimeClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtTimeNanosleep")
private external fun wasiLibcNewQurtTimeNanosleep(p0: Int, p1: Int): Int

public actual fun nanosleep(req: ConstPtr, rem: MutPtr): CInt =
    wasiLibcNewQurtTimeNanosleep(req.rawAddress.toInt(), rem.rawAddress.toInt()).toCInt()
