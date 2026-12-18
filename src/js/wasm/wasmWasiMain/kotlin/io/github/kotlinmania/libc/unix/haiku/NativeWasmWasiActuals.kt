@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeCreateArea")
private external fun wasiLibcUnixHaikuNativeCreateArea(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Int): Int

public actual fun createArea(name: ConstPtr, startAddress: MutPtr, addressSpec: UInt, size: Usize, lock: UInt, protection: UInt): AreaId =
    wasiLibcUnixHaikuNativeCreateArea(name.rawAddress.toInt(), startAddress.rawAddress.toInt(), addressSpec.toInt(), size.toLong(), lock.toInt(), protection.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeCloneArea")
private external fun wasiLibcUnixHaikuNativeCloneArea(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun cloneArea(name: ConstPtr, destAddress: MutPtr, addressSpec: UInt, protection: UInt, source: AreaId): AreaId =
    wasiLibcUnixHaikuNativeCloneArea(name.rawAddress.toInt(), destAddress.rawAddress.toInt(), addressSpec.toInt(), protection.toInt(), source)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindArea")
private external fun wasiLibcUnixHaikuNativeFindArea(p0: Int): Int

public actual fun findArea(name: ConstPtr): AreaId =
    wasiLibcUnixHaikuNativeFindArea(name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeAreaFor")
private external fun wasiLibcUnixHaikuNativeAreaFor(p0: Int): Int

public actual fun areaFor(address: MutPtr): AreaId =
    wasiLibcUnixHaikuNativeAreaFor(address.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeDeleteArea")
private external fun wasiLibcUnixHaikuNativeDeleteArea(p0: Int): Int

public actual fun deleteArea(id: AreaId): StatusT =
    wasiLibcUnixHaikuNativeDeleteArea(id)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeResizeArea")
private external fun wasiLibcUnixHaikuNativeResizeArea(p0: Int, p1: Long): Int

public actual fun resizeArea(id: AreaId, newSize: Usize): StatusT =
    wasiLibcUnixHaikuNativeResizeArea(id, newSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetAreaProtection")
private external fun wasiLibcUnixHaikuNativeSetAreaProtection(p0: Int, p1: Int): Int

public actual fun setAreaProtection(id: AreaId, newProtection: UInt): StatusT =
    wasiLibcUnixHaikuNativeSetAreaProtection(id, newProtection.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetAreaInfo")
private external fun wasiLibcUnixHaikuNativeExternGetAreaInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetAreaInfo(id: AreaId, areaInfo: MutPtr, size: Usize): StatusT =
    wasiLibcUnixHaikuNativeExternGetAreaInfo(id, areaInfo.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetNextAreaInfo")
private external fun wasiLibcUnixHaikuNativeExternGetNextAreaInfo(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun externGetNextAreaInfo(team: TeamId, cookie: MutPtr, areaInfo: MutPtr, size: Usize): StatusT =
    wasiLibcUnixHaikuNativeExternGetNextAreaInfo(team, cookie.rawAddress.toInt(), areaInfo.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeCreatePort")
private external fun wasiLibcUnixHaikuNativeCreatePort(p0: Int, p1: Int): Int

public actual fun createPort(capacity: Int, name: ConstPtr): PortId =
    wasiLibcUnixHaikuNativeCreatePort(capacity, name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPort")
private external fun wasiLibcUnixHaikuNativeFindPort(p0: Int): Int

public actual fun findPort(name: ConstPtr): PortId =
    wasiLibcUnixHaikuNativeFindPort(name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeReadPort")
private external fun wasiLibcUnixHaikuNativeReadPort(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun readPort(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT): SsizeT =
    wasiLibcUnixHaikuNativeReadPort(port, code.rawAddress.toInt(), buffer.rawAddress.toInt(), bufferSize.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeReadPortEtc")
private external fun wasiLibcUnixHaikuNativeReadPortEtc(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long): Long

public actual fun readPortEtc(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): SsizeT =
    wasiLibcUnixHaikuNativeReadPortEtc(port, code.rawAddress.toInt(), buffer.rawAddress.toInt(), bufferSize.toLong(), flags.toInt(), timeout).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeWritePort")
private external fun wasiLibcUnixHaikuNativeWritePort(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun writePort(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeWritePort(port, code, buffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeWritePortEtc")
private external fun wasiLibcUnixHaikuNativeWritePortEtc(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long): Int

public actual fun writePortEtc(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    wasiLibcUnixHaikuNativeWritePortEtc(port, code, buffer.rawAddress.toInt(), bufferSize.toLong(), flags.toInt(), timeout)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeClosePort")
private external fun wasiLibcUnixHaikuNativeClosePort(p0: Int): Int

public actual fun closePort(port: PortId): StatusT =
    wasiLibcUnixHaikuNativeClosePort(port)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeDeletePort")
private external fun wasiLibcUnixHaikuNativeDeletePort(p0: Int): Int

public actual fun deletePort(port: PortId): StatusT =
    wasiLibcUnixHaikuNativeDeletePort(port)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativePortBufferSize")
private external fun wasiLibcUnixHaikuNativePortBufferSize(p0: Int): Long

public actual fun portBufferSize(port: PortId): SsizeT =
    wasiLibcUnixHaikuNativePortBufferSize(port).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativePortBufferSizeEtc")
private external fun wasiLibcUnixHaikuNativePortBufferSizeEtc(p0: Int, p1: Int, p2: Long): Long

public actual fun portBufferSizeEtc(port: PortId, flags: UInt, timeout: BigtimeT): SsizeT =
    wasiLibcUnixHaikuNativePortBufferSizeEtc(port, flags.toInt(), timeout).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativePortCount")
private external fun wasiLibcUnixHaikuNativePortCount(p0: Int): Long

public actual fun portCount(port: PortId): SsizeT =
    wasiLibcUnixHaikuNativePortCount(port).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetPortOwner")
private external fun wasiLibcUnixHaikuNativeSetPortOwner(p0: Int, p1: Int): Int

public actual fun setPortOwner(port: PortId, team: TeamId): StatusT =
    wasiLibcUnixHaikuNativeSetPortOwner(port, team)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetPortInfo")
private external fun wasiLibcUnixHaikuNativeExternGetPortInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetPortInfo(port: PortId, buf: MutPtr, portInfoSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetPortInfo(port, buf.rawAddress.toInt(), portInfoSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetNextPortInfo")
private external fun wasiLibcUnixHaikuNativeExternGetNextPortInfo(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun externGetNextPortInfo(port: PortId, cookie: MutPtr, portInfo: MutPtr, portInfoSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetNextPortInfo(port, cookie.rawAddress.toInt(), portInfo.rawAddress.toInt(), portInfoSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetPortMessageInfoEtc")
private external fun wasiLibcUnixHaikuNativeExternGetPortMessageInfoEtc(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long): Int

public actual fun externGetPortMessageInfoEtc(port: PortId, info: MutPtr, infoSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetPortMessageInfoEtc(port, info.rawAddress.toInt(), infoSize.toLong(), flags.toInt(), timeout)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeCreateSem")
private external fun wasiLibcUnixHaikuNativeCreateSem(p0: Int, p1: Int): Int

public actual fun createSem(count: Int, name: ConstPtr): SemId =
    wasiLibcUnixHaikuNativeCreateSem(count, name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeDeleteSem")
private external fun wasiLibcUnixHaikuNativeDeleteSem(p0: Int): Int

public actual fun deleteSem(id: SemId): StatusT =
    wasiLibcUnixHaikuNativeDeleteSem(id)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeAcquireSem")
private external fun wasiLibcUnixHaikuNativeAcquireSem(p0: Int): Int

public actual fun acquireSem(id: SemId): StatusT =
    wasiLibcUnixHaikuNativeAcquireSem(id)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeAcquireSemEtc")
private external fun wasiLibcUnixHaikuNativeAcquireSemEtc(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun acquireSemEtc(id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    wasiLibcUnixHaikuNativeAcquireSemEtc(id, count, flags.toInt(), timeout)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeReleaseSem")
private external fun wasiLibcUnixHaikuNativeReleaseSem(p0: Int): Int

public actual fun releaseSem(id: SemId): StatusT =
    wasiLibcUnixHaikuNativeReleaseSem(id)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeReleaseSemEtc")
private external fun wasiLibcUnixHaikuNativeReleaseSemEtc(p0: Int, p1: Int, p2: Int): Int

public actual fun releaseSemEtc(id: SemId, count: Int, flags: UInt): StatusT =
    wasiLibcUnixHaikuNativeReleaseSemEtc(id, count, flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSwitchSem")
private external fun wasiLibcUnixHaikuNativeSwitchSem(p0: Int, p1: Int): Int

public actual fun switchSem(semToBeReleased: SemId, id: SemId): StatusT =
    wasiLibcUnixHaikuNativeSwitchSem(semToBeReleased, id)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSwitchSemEtc")
private external fun wasiLibcUnixHaikuNativeSwitchSemEtc(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun switchSemEtc(semToBeReleased: SemId, id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    wasiLibcUnixHaikuNativeSwitchSemEtc(semToBeReleased, id, count, flags.toInt(), timeout)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetSemCount")
private external fun wasiLibcUnixHaikuNativeGetSemCount(p0: Int, p1: Int): Int

public actual fun getSemCount(id: SemId, threadCount: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeGetSemCount(id, threadCount.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetSemOwner")
private external fun wasiLibcUnixHaikuNativeSetSemOwner(p0: Int, p1: Int): Int

public actual fun setSemOwner(id: SemId, team: TeamId): StatusT =
    wasiLibcUnixHaikuNativeSetSemOwner(id, team)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetSemInfo")
private external fun wasiLibcUnixHaikuNativeExternGetSemInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetSemInfo(id: SemId, info: MutPtr, infoSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetSemInfo(id, info.rawAddress.toInt(), infoSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetNextSemInfo")
private external fun wasiLibcUnixHaikuNativeExternGetNextSemInfo(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun externGetNextSemInfo(team: TeamId, cookie: MutPtr, info: MutPtr, infoSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetNextSemInfo(team, cookie.rawAddress.toInt(), info.rawAddress.toInt(), infoSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeKillTeam")
private external fun wasiLibcUnixHaikuNativeKillTeam(p0: Int): Int

public actual fun killTeam(team: TeamId): StatusT =
    wasiLibcUnixHaikuNativeKillTeam(team)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetTeamInfo")
private external fun wasiLibcUnixHaikuNativeExternGetTeamInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetTeamInfo(team: TeamId, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetTeamInfo(team, info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetNextTeamInfo")
private external fun wasiLibcUnixHaikuNativeExternGetNextTeamInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetNextTeamInfo(cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetNextTeamInfo(cookie.rawAddress.toInt(), info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSpawnThread")
private external fun wasiLibcUnixHaikuNativeSpawnThread(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun spawnThread(func: CFnPtr, name: ConstPtr, priority: Int, data: MutPtr): ThreadId =
    wasiLibcUnixHaikuNativeSpawnThread(func.rawAddress.toInt(), name.rawAddress.toInt(), priority, data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeKillThread")
private external fun wasiLibcUnixHaikuNativeKillThread(p0: Int): Int

public actual fun killThread(thread: ThreadId): StatusT =
    wasiLibcUnixHaikuNativeKillThread(thread)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeResumeThread")
private external fun wasiLibcUnixHaikuNativeResumeThread(p0: Int): Int

public actual fun resumeThread(thread: ThreadId): StatusT =
    wasiLibcUnixHaikuNativeResumeThread(thread)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSuspendThread")
private external fun wasiLibcUnixHaikuNativeSuspendThread(p0: Int): Int

public actual fun suspendThread(thread: ThreadId): StatusT =
    wasiLibcUnixHaikuNativeSuspendThread(thread)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeRenameThread")
private external fun wasiLibcUnixHaikuNativeRenameThread(p0: Int, p1: Int): Int

public actual fun renameThread(thread: ThreadId, newName: ConstPtr): StatusT =
    wasiLibcUnixHaikuNativeRenameThread(thread, newName.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetThreadPriority")
private external fun wasiLibcUnixHaikuNativeSetThreadPriority(p0: Int, p1: Int): Int

public actual fun setThreadPriority(thread: ThreadId, newPriority: Int): StatusT =
    wasiLibcUnixHaikuNativeSetThreadPriority(thread, newPriority)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSuggestThreadPriority")
private external fun wasiLibcUnixHaikuNativeSuggestThreadPriority(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun suggestThreadPriority(what: UInt, period: Int, jitter: BigtimeT, length: BigtimeT): Int =
    wasiLibcUnixHaikuNativeSuggestThreadPriority(what.toInt(), period, jitter, length)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeEstimateMaxSchedulingLatency")
private external fun wasiLibcUnixHaikuNativeEstimateMaxSchedulingLatency(p0: Int): Long

public actual fun estimateMaxSchedulingLatency(th: ThreadId): BigtimeT =
    wasiLibcUnixHaikuNativeEstimateMaxSchedulingLatency(th)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExitThread")
private external fun wasiLibcUnixHaikuNativeExitThread(p0: Int)

public actual fun exitThread(status: StatusT) {
    wasiLibcUnixHaikuNativeExitThread(status)
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeWaitForThread")
private external fun wasiLibcUnixHaikuNativeWaitForThread(p0: Int, p1: Int): Int

public actual fun waitForThread(thread: ThreadId, returnValue: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeWaitForThread(thread, returnValue.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeOnExitThread")
private external fun wasiLibcUnixHaikuNativeOnExitThread(p0: Int, p1: Int): Int

public actual fun onExitThread(callback: CFnPtr, data: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeOnExitThread(callback.rawAddress.toInt(), data.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindThread")
private external fun wasiLibcUnixHaikuNativeFindThread(p0: Int): Int

public actual fun findThread(name: ConstPtr): ThreadId =
    wasiLibcUnixHaikuNativeFindThread(name.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetSchedulerMode")
private external fun wasiLibcUnixHaikuNativeGetSchedulerMode(): Int

public actual fun getSchedulerMode(): Int =
    wasiLibcUnixHaikuNativeGetSchedulerMode()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetSchedulerMode")
private external fun wasiLibcUnixHaikuNativeSetSchedulerMode(p0: Int): Int

public actual fun setSchedulerMode(mode: Int): StatusT =
    wasiLibcUnixHaikuNativeSetSchedulerMode(mode)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSendData")
private external fun wasiLibcUnixHaikuNativeSendData(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun sendData(thread: ThreadId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeSendData(thread, code, buffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeReceiveData")
private external fun wasiLibcUnixHaikuNativeReceiveData(p0: Int, p1: Int, p2: Long): Int

public actual fun receiveData(sender: MutPtr, buffer: MutPtr, bufferSize: SizeT): Int =
    wasiLibcUnixHaikuNativeReceiveData(sender.rawAddress.toInt(), buffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeHasData")
private external fun wasiLibcUnixHaikuNativeHasData(p0: Int): Int

public actual fun hasData(thread: ThreadId): Boolean =
    (wasiLibcUnixHaikuNativeHasData(thread) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSnooze")
private external fun wasiLibcUnixHaikuNativeSnooze(p0: Long): Int

public actual fun snooze(amount: BigtimeT): StatusT =
    wasiLibcUnixHaikuNativeSnooze(amount)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSnoozeEtc")
private external fun wasiLibcUnixHaikuNativeSnoozeEtc(p0: Long, p1: Int, p2: Int): Int

public actual fun snoozeEtc(amount: BigtimeT, timeBase: CInt, flags: UInt): StatusT =
    wasiLibcUnixHaikuNativeSnoozeEtc(amount, timeBase.toInt(), flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSnoozeUntil")
private external fun wasiLibcUnixHaikuNativeSnoozeUntil(p0: Long, p1: Int): Int

public actual fun snoozeUntil(time: BigtimeT, timeBase: CInt): StatusT =
    wasiLibcUnixHaikuNativeSnoozeUntil(time, timeBase.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetThreadInfo")
private external fun wasiLibcUnixHaikuNativeExternGetThreadInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetThreadInfo(id: ThreadId, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetThreadInfo(id, info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetNextThreadInfo")
private external fun wasiLibcUnixHaikuNativeExternGetNextThreadInfo(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun externGetNextThreadInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetNextThreadInfo(team, cookie.rawAddress.toInt(), info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetPthreadThreadId")
private external fun wasiLibcUnixHaikuNativeGetPthreadThreadId(p0: Long): Int

public actual fun getPthreadThreadId(thread: PthreadT): ThreadId =
    wasiLibcUnixHaikuNativeGetPthreadThreadId(thread.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetTeamUsageInfo")
private external fun wasiLibcUnixHaikuNativeExternGetTeamUsageInfo(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun externGetTeamUsageInfo(team: TeamId, who: Int, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetTeamUsageInfo(team, who, info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeRealTimeClock")
private external fun wasiLibcUnixHaikuNativeRealTimeClock(): Long

public actual fun realTimeClock(): CUlong =
    wasiLibcUnixHaikuNativeRealTimeClock().toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetRealTimeClock")
private external fun wasiLibcUnixHaikuNativeSetRealTimeClock(p0: Long)

public actual fun setRealTimeClock(secsSinceJan1st1970: CUlong) {
    wasiLibcUnixHaikuNativeSetRealTimeClock(secsSinceJan1st1970.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeRealTimeClockUsecs")
private external fun wasiLibcUnixHaikuNativeRealTimeClockUsecs(): Long

public actual fun realTimeClockUsecs(): BigtimeT =
    wasiLibcUnixHaikuNativeRealTimeClockUsecs()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSystemTime")
private external fun wasiLibcUnixHaikuNativeSystemTime(): Long

public actual fun systemTime(): BigtimeT =
    wasiLibcUnixHaikuNativeSystemTime()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSystemTimeNsecs")
private external fun wasiLibcUnixHaikuNativeSystemTimeNsecs(): Long

public actual fun systemTimeNsecs(): NanotimeT =
    wasiLibcUnixHaikuNativeSystemTimeNsecs()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetAlarm")
private external fun wasiLibcUnixHaikuNativeSetAlarm(p0: Long, p1: Int): Long

public actual fun setAlarm(whenBranch: BigtimeT, flags: UInt): BigtimeT =
    wasiLibcUnixHaikuNativeSetAlarm(whenBranch, flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeDebugger")
private external fun wasiLibcUnixHaikuNativeDebugger(p0: Int)

public actual fun debugger(message: ConstPtr) {
    wasiLibcUnixHaikuNativeDebugger(message.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeDisableDebugger")
private external fun wasiLibcUnixHaikuNativeDisableDebugger(p0: Int): Int

public actual fun disableDebugger(state: CInt): CInt =
    wasiLibcUnixHaikuNativeDisableDebugger(state.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetSystemInfo")
private external fun wasiLibcUnixHaikuNativeGetSystemInfo(p0: Int): Int

public actual fun getSystemInfo(info: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeGetSystemInfo(info.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetCpuInfoEtc")
private external fun wasiLibcUnixHaikuNativeGetCpuInfoEtc(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun getCpuInfoEtc(firstCPU: UInt, cpuCount: UInt, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeGetCpuInfoEtc(firstCPU.toInt(), cpuCount.toInt(), info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetCpuTopologyInfo")
private external fun wasiLibcUnixHaikuNativeGetCpuTopologyInfo(p0: Int, p1: Int): Int

public actual fun getCpuTopologyInfo(topologyInfos: MutPtr, topologyInfoCount: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeGetCpuTopologyInfo(topologyInfos.rawAddress.toInt(), topologyInfoCount.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeIsComputerOn")
private external fun wasiLibcUnixHaikuNativeIsComputerOn(): Int

public actual fun isComputerOn(): Int =
    wasiLibcUnixHaikuNativeIsComputerOn()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeIsComputerOnFire")
private external fun wasiLibcUnixHaikuNativeIsComputerOnFire(): Double

public actual fun isComputerOnFire(): CDouble =
    wasiLibcUnixHaikuNativeIsComputerOnFire().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSendSignal")
private external fun wasiLibcUnixHaikuNativeSendSignal(p0: Int, p1: Int): Int

public actual fun sendSignal(threadID: ThreadId, signal: CUint): CInt =
    wasiLibcUnixHaikuNativeSendSignal(threadID, signal.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeSetSignalStack")
private external fun wasiLibcUnixHaikuNativeSetSignalStack(p0: Int, p1: Long)

public actual fun setSignalStack(base: MutPtr, size: SizeT) {
    wasiLibcUnixHaikuNativeSetSignalStack(base.rawAddress.toInt(), size.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeWaitForObjects")
private external fun wasiLibcUnixHaikuNativeWaitForObjects(p0: Int, p1: Int): Long

public actual fun waitForObjects(infos: MutPtr, numInfos: CInt): SsizeT =
    wasiLibcUnixHaikuNativeWaitForObjects(infos.rawAddress.toInt(), numInfos.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeWaitForObjectsEtc")
private external fun wasiLibcUnixHaikuNativeWaitForObjectsEtc(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun waitForObjectsEtc(infos: MutPtr, numInfos: CInt, flags: UInt, timeout: BigtimeT): SsizeT =
    wasiLibcUnixHaikuNativeWaitForObjectsEtc(infos.rawAddress.toInt(), numInfos.toInt(), flags.toInt(), timeout).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsReadAttr")
private external fun wasiLibcUnixHaikuNativeFsReadAttr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long): Long

public actual fun fsReadAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: MutPtr, readBytes: SizeT): SsizeT =
    wasiLibcUnixHaikuNativeFsReadAttr(fd.toInt(), attribute.rawAddress.toInt(), type.toInt(), pos, buffer.rawAddress.toInt(), readBytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsWriteAttr")
private external fun wasiLibcUnixHaikuNativeFsWriteAttr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long): Long

public actual fun fsWriteAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: ConstPtr, writeBytes: SizeT): SsizeT =
    wasiLibcUnixHaikuNativeFsWriteAttr(fd.toInt(), attribute.rawAddress.toInt(), type.toInt(), pos, buffer.rawAddress.toInt(), writeBytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsRemoveAttr")
private external fun wasiLibcUnixHaikuNativeFsRemoveAttr(p0: Int, p1: Int): Int

public actual fun fsRemoveAttr(fd: CInt, attribute: ConstPtr): CInt =
    wasiLibcUnixHaikuNativeFsRemoveAttr(fd.toInt(), attribute.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsStatAttr")
private external fun wasiLibcUnixHaikuNativeFsStatAttr(p0: Int, p1: Int, p2: Int): Int

public actual fun fsStatAttr(fd: CInt, attribute: ConstPtr, attrInfo: MutPtr): CInt =
    wasiLibcUnixHaikuNativeFsStatAttr(fd.toInt(), attribute.rawAddress.toInt(), attrInfo.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsOpenAttr")
private external fun wasiLibcUnixHaikuNativeFsOpenAttr(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fsOpenAttr(path: ConstPtr, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    wasiLibcUnixHaikuNativeFsOpenAttr(path.rawAddress.toInt(), attribute.rawAddress.toInt(), type.toInt(), openMode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsFopenAttr")
private external fun wasiLibcUnixHaikuNativeFsFopenAttr(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fsFopenAttr(fd: CInt, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    wasiLibcUnixHaikuNativeFsFopenAttr(fd.toInt(), attribute.rawAddress.toInt(), type.toInt(), openMode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsCloseAttr")
private external fun wasiLibcUnixHaikuNativeFsCloseAttr(p0: Int): Int

public actual fun fsCloseAttr(fd: CInt): CInt =
    wasiLibcUnixHaikuNativeFsCloseAttr(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsOpenAttrDir")
private external fun wasiLibcUnixHaikuNativeFsOpenAttrDir(p0: Int): Int

public actual fun fsOpenAttrDir(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsOpenAttrDir(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsLopenAttrDir")
private external fun wasiLibcUnixHaikuNativeFsLopenAttrDir(p0: Int): Int

public actual fun fsLopenAttrDir(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsLopenAttrDir(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsFopenAttrDir")
private external fun wasiLibcUnixHaikuNativeFsFopenAttrDir(p0: Int): Int

public actual fun fsFopenAttrDir(fd: CInt): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsFopenAttrDir(fd.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsCloseAttrDir")
private external fun wasiLibcUnixHaikuNativeFsCloseAttrDir(p0: Int): Int

public actual fun fsCloseAttrDir(dir: MutPtr): CInt =
    wasiLibcUnixHaikuNativeFsCloseAttrDir(dir.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsReadAttrDir")
private external fun wasiLibcUnixHaikuNativeFsReadAttrDir(p0: Int): Int

public actual fun fsReadAttrDir(dir: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsReadAttrDir(dir.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsRewindAttrDir")
private external fun wasiLibcUnixHaikuNativeFsRewindAttrDir(p0: Int)

public actual fun fsRewindAttrDir(dir: MutPtr) {
    wasiLibcUnixHaikuNativeFsRewindAttrDir(dir.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsCreateIndex")
private external fun wasiLibcUnixHaikuNativeFsCreateIndex(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fsCreateIndex(device: DevT, name: ConstPtr, type: UInt, flags: UInt): CInt =
    wasiLibcUnixHaikuNativeFsCreateIndex(device, name.rawAddress.toInt(), type.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsRemoveIndex")
private external fun wasiLibcUnixHaikuNativeFsRemoveIndex(p0: Int, p1: Int): Int

public actual fun fsRemoveIndex(device: DevT, name: ConstPtr): CInt =
    wasiLibcUnixHaikuNativeFsRemoveIndex(device, name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsStatIndex")
private external fun wasiLibcUnixHaikuNativeFsStatIndex(p0: Int, p1: Int, p2: Int): Int

public actual fun fsStatIndex(device: DevT, name: ConstPtr, indexInfo: MutPtr): CInt =
    wasiLibcUnixHaikuNativeFsStatIndex(device, name.rawAddress.toInt(), indexInfo.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsOpenIndexDir")
private external fun wasiLibcUnixHaikuNativeFsOpenIndexDir(p0: Int): Int

public actual fun fsOpenIndexDir(device: DevT): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsOpenIndexDir(device).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsCloseIndexDir")
private external fun wasiLibcUnixHaikuNativeFsCloseIndexDir(p0: Int): Int

public actual fun fsCloseIndexDir(indexDirectory: MutPtr): CInt =
    wasiLibcUnixHaikuNativeFsCloseIndexDir(indexDirectory.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsReadIndexDir")
private external fun wasiLibcUnixHaikuNativeFsReadIndexDir(p0: Int): Int

public actual fun fsReadIndexDir(indexDirectory: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsReadIndexDir(indexDirectory.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsRewindIndexDir")
private external fun wasiLibcUnixHaikuNativeFsRewindIndexDir(p0: Int)

public actual fun fsRewindIndexDir(indexDirectory: MutPtr) {
    wasiLibcUnixHaikuNativeFsRewindIndexDir(indexDirectory.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeDevForPath")
private external fun wasiLibcUnixHaikuNativeDevForPath(p0: Int): Int

public actual fun devForPath(path: ConstPtr): DevT =
    wasiLibcUnixHaikuNativeDevForPath(path.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeNextDev")
private external fun wasiLibcUnixHaikuNativeNextDev(p0: Int): Int

public actual fun nextDev(pos: MutPtr): DevT =
    wasiLibcUnixHaikuNativeNextDev(pos.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsStatDev")
private external fun wasiLibcUnixHaikuNativeFsStatDev(p0: Int, p1: Int): Int

public actual fun fsStatDev(dev: DevT, info: MutPtr): CInt =
    wasiLibcUnixHaikuNativeFsStatDev(dev, info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsOpenQuery")
private external fun wasiLibcUnixHaikuNativeFsOpenQuery(p0: Int, p1: Int, p2: Int): Int

public actual fun fsOpenQuery(device: DevT, query: ConstPtr, flags: UInt): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsOpenQuery(device, query.rawAddress.toInt(), flags.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsOpenLiveQuery")
private external fun wasiLibcUnixHaikuNativeFsOpenLiveQuery(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fsOpenLiveQuery(device: DevT, query: ConstPtr, flags: UInt, port: PortId, token: Int): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsOpenLiveQuery(device, query.rawAddress.toInt(), flags.toInt(), port, token).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsCloseQuery")
private external fun wasiLibcUnixHaikuNativeFsCloseQuery(p0: Int): Int

public actual fun fsCloseQuery(d: MutPtr): CInt =
    wasiLibcUnixHaikuNativeFsCloseQuery(d.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsReadQuery")
private external fun wasiLibcUnixHaikuNativeFsReadQuery(p0: Int): Int

public actual fun fsReadQuery(d: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuNativeFsReadQuery(d.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetPathForDirent")
private external fun wasiLibcUnixHaikuNativeGetPathForDirent(p0: Int, p1: Int, p2: Long): Int

public actual fun getPathForDirent(dent: MutPtr, buf: MutPtr, len: SizeT): StatusT =
    wasiLibcUnixHaikuNativeGetPathForDirent(dent.rawAddress.toInt(), buf.rawAddress.toInt(), len.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsMountVolume")
private external fun wasiLibcUnixHaikuNativeFsMountVolume(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fsMountVolume(where: ConstPtr, device: ConstPtr, filesystem: ConstPtr, flags: UInt, parameters: ConstPtr): DevT =
    wasiLibcUnixHaikuNativeFsMountVolume(where.rawAddress.toInt(), device.rawAddress.toInt(), filesystem.rawAddress.toInt(), flags.toInt(), parameters.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFsUnmountVolume")
private external fun wasiLibcUnixHaikuNativeFsUnmountVolume(p0: Int, p1: Int): Int

public actual fun fsUnmountVolume(path: ConstPtr, flags: UInt): StatusT =
    wasiLibcUnixHaikuNativeFsUnmountVolume(path.rawAddress.toInt(), flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeLoadImage")
private external fun wasiLibcUnixHaikuNativeLoadImage(p0: Int, p1: Int, p2: Int): Int

public actual fun loadImage(argc: Int, argv: MutPtr, environ: MutPtr): ThreadId =
    wasiLibcUnixHaikuNativeLoadImage(argc, argv.rawAddress.toInt(), environ.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeLoadAddOn")
private external fun wasiLibcUnixHaikuNativeLoadAddOn(p0: Int): Int

public actual fun loadAddOn(path: ConstPtr): ImageId =
    wasiLibcUnixHaikuNativeLoadAddOn(path.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeUnloadAddOn")
private external fun wasiLibcUnixHaikuNativeUnloadAddOn(p0: Int): Int

public actual fun unloadAddOn(image: ImageId): StatusT =
    wasiLibcUnixHaikuNativeUnloadAddOn(image)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetImageSymbol")
private external fun wasiLibcUnixHaikuNativeGetImageSymbol(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getImageSymbol(image: ImageId, name: ConstPtr, symbolType: Int, symbolLocation: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeGetImageSymbol(image, name.rawAddress.toInt(), symbolType, symbolLocation.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetNthImageSymbol")
private external fun wasiLibcUnixHaikuNativeGetNthImageSymbol(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun getNthImageSymbol(image: ImageId, n: Int, nameBuffer: MutPtr, nameLength: MutPtr, symbolType: MutPtr, symbolLocation: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeGetNthImageSymbol(image, n, nameBuffer.rawAddress.toInt(), nameLength.rawAddress.toInt(), symbolType.rawAddress.toInt(), symbolLocation.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeClearCaches")
private external fun wasiLibcUnixHaikuNativeClearCaches(p0: Int, p1: Long, p2: Int)

public actual fun clearCaches(address: MutPtr, length: SizeT, flags: UInt) {
    wasiLibcUnixHaikuNativeClearCaches(address.rawAddress.toInt(), length.toLong(), flags.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetImageInfo")
private external fun wasiLibcUnixHaikuNativeExternGetImageInfo(p0: Int, p1: Int, p2: Long): Int

public actual fun externGetImageInfo(image: ImageId, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetImageInfo(image, info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeExternGetNextImageInfo")
private external fun wasiLibcUnixHaikuNativeExternGetNextImageInfo(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun externGetNextImageInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    wasiLibcUnixHaikuNativeExternGetNextImageInfo(team, cookie.rawAddress.toInt(), info.rawAddress.toInt(), size.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPath")
private external fun wasiLibcUnixHaikuNativeFindPath(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun findPath(codePointer: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: Usize): StatusT =
    wasiLibcUnixHaikuNativeFindPath(codePointer.rawAddress.toInt(), baseDirectory.toInt(), subPath.rawAddress.toInt(), pathBuffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPathEtc")
private external fun wasiLibcUnixHaikuNativeFindPathEtc(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Long): Int

public actual fun findPathEtc(codePointer: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeFindPathEtc(codePointer.rawAddress.toInt(), dependency.rawAddress.toInt(), architecture.rawAddress.toInt(), baseDirectory.toInt(), subPath.rawAddress.toInt(), flags.toInt(), pathBuffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPathForPath")
private external fun wasiLibcUnixHaikuNativeFindPathForPath(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun findPathForPath(path: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeFindPathForPath(path.rawAddress.toInt(), baseDirectory.toInt(), subPath.rawAddress.toInt(), pathBuffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPathForPathEtc")
private external fun wasiLibcUnixHaikuNativeFindPathForPathEtc(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Long): Int

public actual fun findPathForPathEtc(path: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    wasiLibcUnixHaikuNativeFindPathForPathEtc(path.rawAddress.toInt(), dependency.rawAddress.toInt(), architecture.rawAddress.toInt(), baseDirectory.toInt(), subPath.rawAddress.toInt(), flags.toInt(), pathBuffer.rawAddress.toInt(), bufferSize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPaths")
private external fun wasiLibcUnixHaikuNativeFindPaths(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun findPaths(baseDirectory: PathBaseDirectory, subPath: ConstPtr, paths: MutPtr, pathCount: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeFindPaths(baseDirectory.toInt(), subPath.rawAddress.toInt(), paths.rawAddress.toInt(), pathCount.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindPathsEtc")
private external fun wasiLibcUnixHaikuNativeFindPathsEtc(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun findPathsEtc(architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, paths: MutPtr, pathCount: MutPtr): StatusT =
    wasiLibcUnixHaikuNativeFindPathsEtc(architecture.rawAddress.toInt(), baseDirectory.toInt(), subPath.rawAddress.toInt(), flags.toInt(), paths.rawAddress.toInt(), pathCount.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeFindDirectory")
private external fun wasiLibcUnixHaikuNativeFindDirectory(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun findDirectory(which: DirectoryWhich, volume: DevT, createIt: Boolean, pathString: MutPtr, length: Int): StatusT =
    wasiLibcUnixHaikuNativeFindDirectory(which.toInt(), volume, if (createIt) 1 else 0, pathString.rawAddress.toInt(), length)

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuNativeGetCpuid")
private external fun wasiLibcUnixHaikuNativeGetCpuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getCpuid(info: MutPtr, eaxRegister: UInt, cpuNum: UInt): StatusT =
    wasiLibcUnixHaikuNativeGetCpuid(info.rawAddress.toInt(), eaxRegister.toInt(), cpuNum.toInt())
