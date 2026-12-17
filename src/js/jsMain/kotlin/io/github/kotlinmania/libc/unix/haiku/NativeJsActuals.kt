@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val unixHaikuNativeNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun createArea(name: ConstPtr, startAddress: MutPtr, addressSpec: UInt, size: Usize, lock: UInt, protection: UInt): AreaId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeCreateArea(name.rawAddress.toString(), startAddress.rawAddress.toString(), addressSpec.toInt(), size.toLong().toString(), lock.toInt(), protection.toInt()) as Int)

public actual fun cloneArea(name: ConstPtr, destAddress: MutPtr, addressSpec: UInt, protection: UInt, source: AreaId): AreaId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeCloneArea(name.rawAddress.toString(), destAddress.rawAddress.toString(), addressSpec.toInt(), protection.toInt(), source) as Int)

public actual fun findArea(name: ConstPtr): AreaId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindArea(name.rawAddress.toString()) as Int)

public actual fun areaFor(address: MutPtr): AreaId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeAreaFor(address.rawAddress.toString()) as Int)

public actual fun deleteArea(id: AreaId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeDeleteArea(id) as Int)

public actual fun resizeArea(id: AreaId, newSize: Usize): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeResizeArea(id, newSize.toLong().toString()) as Int)

public actual fun setAreaProtection(id: AreaId, newProtection: UInt): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetAreaProtection(id, newProtection.toInt()) as Int)

public actual fun externGetAreaInfo(id: AreaId, areaInfo: MutPtr, size: Usize): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetAreaInfo(id, areaInfo.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun externGetNextAreaInfo(team: TeamId, cookie: MutPtr, areaInfo: MutPtr, size: Usize): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetNextAreaInfo(team, cookie.rawAddress.toString(), areaInfo.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun createPort(capacity: Int, name: ConstPtr): PortId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeCreatePort(capacity, name.rawAddress.toString()) as Int)

public actual fun findPort(name: ConstPtr): PortId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPort(name.rawAddress.toString()) as Int)

public actual fun readPort(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeReadPort(port, code.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString()) as String).toLong().toIsize()

public actual fun readPortEtc(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeReadPortEtc(port, code.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString(), flags.toInt(), timeout.toString()) as String).toLong().toIsize()

public actual fun writePort(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeWritePort(port, code, buffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun writePortEtc(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeWritePortEtc(port, code, buffer.rawAddress.toString(), bufferSize.toLong().toString(), flags.toInt(), timeout.toString()) as Int)

public actual fun closePort(port: PortId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeClosePort(port) as Int)

public actual fun deletePort(port: PortId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeDeletePort(port) as Int)

public actual fun portBufferSize(port: PortId): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativePortBufferSize(port) as String).toLong().toIsize()

public actual fun portBufferSizeEtc(port: PortId, flags: UInt, timeout: BigtimeT): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativePortBufferSizeEtc(port, flags.toInt(), timeout.toString()) as String).toLong().toIsize()

public actual fun portCount(port: PortId): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativePortCount(port) as String).toLong().toIsize()

public actual fun setPortOwner(port: PortId, team: TeamId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetPortOwner(port, team) as Int)

public actual fun externGetPortInfo(port: PortId, buf: MutPtr, portInfoSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetPortInfo(port, buf.rawAddress.toString(), portInfoSize.toLong().toString()) as Int)

public actual fun externGetNextPortInfo(port: PortId, cookie: MutPtr, portInfo: MutPtr, portInfoSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetNextPortInfo(port, cookie.rawAddress.toString(), portInfo.rawAddress.toString(), portInfoSize.toLong().toString()) as Int)

public actual fun externGetPortMessageInfoEtc(port: PortId, info: MutPtr, infoSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetPortMessageInfoEtc(port, info.rawAddress.toString(), infoSize.toLong().toString(), flags.toInt(), timeout.toString()) as Int)

public actual fun createSem(count: Int, name: ConstPtr): SemId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeCreateSem(count, name.rawAddress.toString()) as Int)

public actual fun deleteSem(id: SemId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeDeleteSem(id) as Int)

public actual fun acquireSem(id: SemId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeAcquireSem(id) as Int)

public actual fun acquireSemEtc(id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeAcquireSemEtc(id, count, flags.toInt(), timeout.toString()) as Int)

public actual fun releaseSem(id: SemId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeReleaseSem(id) as Int)

public actual fun releaseSemEtc(id: SemId, count: Int, flags: UInt): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeReleaseSemEtc(id, count, flags.toInt()) as Int)

public actual fun switchSem(semToBeReleased: SemId, id: SemId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSwitchSem(semToBeReleased, id) as Int)

public actual fun switchSemEtc(semToBeReleased: SemId, id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSwitchSemEtc(semToBeReleased, id, count, flags.toInt(), timeout.toString()) as Int)

public actual fun getSemCount(id: SemId, threadCount: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetSemCount(id, threadCount.rawAddress.toString()) as Int)

public actual fun setSemOwner(id: SemId, team: TeamId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetSemOwner(id, team) as Int)

public actual fun externGetSemInfo(id: SemId, info: MutPtr, infoSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetSemInfo(id, info.rawAddress.toString(), infoSize.toLong().toString()) as Int)

public actual fun externGetNextSemInfo(team: TeamId, cookie: MutPtr, info: MutPtr, infoSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetNextSemInfo(team, cookie.rawAddress.toString(), info.rawAddress.toString(), infoSize.toLong().toString()) as Int)

public actual fun killTeam(team: TeamId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeKillTeam(team) as Int)

public actual fun externGetTeamInfo(team: TeamId, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetTeamInfo(team, info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun externGetNextTeamInfo(cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetNextTeamInfo(cookie.rawAddress.toString(), info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun spawnThread(func: CFnPtr, name: ConstPtr, priority: Int, data: MutPtr): ThreadId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSpawnThread(func.rawAddress.toString(), name.rawAddress.toString(), priority, data.rawAddress.toString()) as Int)

public actual fun killThread(thread: ThreadId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeKillThread(thread) as Int)

public actual fun resumeThread(thread: ThreadId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeResumeThread(thread) as Int)

public actual fun suspendThread(thread: ThreadId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSuspendThread(thread) as Int)

public actual fun renameThread(thread: ThreadId, newName: ConstPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeRenameThread(thread, newName.rawAddress.toString()) as Int)

public actual fun setThreadPriority(thread: ThreadId, newPriority: Int): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetThreadPriority(thread, newPriority) as Int)

public actual fun suggestThreadPriority(what: UInt, period: Int, jitter: BigtimeT, length: BigtimeT): Int =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSuggestThreadPriority(what.toInt(), period, jitter.toString(), length.toString()) as Int)

public actual fun estimateMaxSchedulingLatency(th: ThreadId): BigtimeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeEstimateMaxSchedulingLatency(th) as String).toLong()

public actual fun exitThread(status: StatusT) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeExitThread(status)
}

public actual fun waitForThread(thread: ThreadId, returnValue: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeWaitForThread(thread, returnValue.rawAddress.toString()) as Int)

public actual fun onExitThread(callback: CFnPtr, data: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeOnExitThread(callback.rawAddress.toString(), data.rawAddress.toString()) as Int)

public actual fun findThread(name: ConstPtr): ThreadId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindThread(name.rawAddress.toString()) as Int)

public actual fun getSchedulerMode(): Int =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetSchedulerMode() as Int)

public actual fun setSchedulerMode(mode: Int): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetSchedulerMode(mode) as Int)

public actual fun sendData(thread: ThreadId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSendData(thread, code, buffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun receiveData(sender: MutPtr, buffer: MutPtr, bufferSize: SizeT): Int =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeReceiveData(sender.rawAddress.toString(), buffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun hasData(thread: ThreadId): Boolean =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeHasData(thread) as Boolean)

public actual fun snooze(amount: BigtimeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSnooze(amount.toString()) as Int)

public actual fun snoozeEtc(amount: BigtimeT, timeBase: CInt, flags: UInt): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSnoozeEtc(amount.toString(), timeBase.toInt(), flags.toInt()) as Int)

public actual fun snoozeUntil(time: BigtimeT, timeBase: CInt): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSnoozeUntil(time.toString(), timeBase.toInt()) as Int)

public actual fun externGetThreadInfo(id: ThreadId, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetThreadInfo(id, info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun externGetNextThreadInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetNextThreadInfo(team, cookie.rawAddress.toString(), info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun getPthreadThreadId(thread: PthreadT): ThreadId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetPthreadThreadId(thread.toLong().toString()) as Int)

public actual fun externGetTeamUsageInfo(team: TeamId, who: Int, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetTeamUsageInfo(team, who, info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun realTimeClock(): CUlong =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeRealTimeClock() as String).toULong().toCUlong()

public actual fun setRealTimeClock(secsSinceJan1st1970: CUlong) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetRealTimeClock(secsSinceJan1st1970.toLong().toString())
}

public actual fun realTimeClockUsecs(): BigtimeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeRealTimeClockUsecs() as String).toLong()

public actual fun systemTime(): BigtimeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSystemTime() as String).toLong()

public actual fun systemTimeNsecs(): NanotimeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSystemTimeNsecs() as String).toLong()

public actual fun setAlarm(whenBranch: BigtimeT, flags: UInt): BigtimeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetAlarm(whenBranch.toString(), flags.toInt()) as String).toLong()

public actual fun debugger(message: ConstPtr) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeDebugger(message.rawAddress.toString())
}

public actual fun disableDebugger(state: CInt): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeDisableDebugger(state.toInt()) as Int).toCInt()

public actual fun getSystemInfo(info: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetSystemInfo(info.rawAddress.toString()) as Int)

public actual fun getCpuInfoEtc(firstCPU: UInt, cpuCount: UInt, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetCpuInfoEtc(firstCPU.toInt(), cpuCount.toInt(), info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun getCpuTopologyInfo(topologyInfos: MutPtr, topologyInfoCount: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetCpuTopologyInfo(topologyInfos.rawAddress.toString(), topologyInfoCount.rawAddress.toString()) as Int)

public actual fun isComputerOn(): Int =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeIsComputerOn() as Int)

public actual fun isComputerOnFire(): CDouble =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeIsComputerOnFire() as Double).toCDouble()

public actual fun sendSignal(threadID: ThreadId, signal: CUint): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeSendSignal(threadID, signal.toInt()) as Int).toCInt()

public actual fun setSignalStack(base: MutPtr, size: SizeT) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeSetSignalStack(base.rawAddress.toString(), size.toLong().toString())
}

public actual fun waitForObjects(infos: MutPtr, numInfos: CInt): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeWaitForObjects(infos.rawAddress.toString(), numInfos.toInt()) as String).toLong().toIsize()

public actual fun waitForObjectsEtc(infos: MutPtr, numInfos: CInt, flags: UInt, timeout: BigtimeT): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeWaitForObjectsEtc(infos.rawAddress.toString(), numInfos.toInt(), flags.toInt(), timeout.toString()) as String).toLong().toIsize()

public actual fun fsReadAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: MutPtr, readBytes: SizeT): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsReadAttr(fd.toInt(), attribute.rawAddress.toString(), type.toInt(), pos.toString(), buffer.rawAddress.toString(), readBytes.toLong().toString()) as String).toLong().toIsize()

public actual fun fsWriteAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: ConstPtr, writeBytes: SizeT): SsizeT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsWriteAttr(fd.toInt(), attribute.rawAddress.toString(), type.toInt(), pos.toString(), buffer.rawAddress.toString(), writeBytes.toLong().toString()) as String).toLong().toIsize()

public actual fun fsRemoveAttr(fd: CInt, attribute: ConstPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsRemoveAttr(fd.toInt(), attribute.rawAddress.toString()) as Int).toCInt()

public actual fun fsStatAttr(fd: CInt, attribute: ConstPtr, attrInfo: MutPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsStatAttr(fd.toInt(), attribute.rawAddress.toString(), attrInfo.rawAddress.toString()) as Int).toCInt()

public actual fun fsOpenAttr(path: ConstPtr, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsOpenAttr(path.rawAddress.toString(), attribute.rawAddress.toString(), type.toInt(), openMode.toInt()) as Int).toCInt()

public actual fun fsFopenAttr(fd: CInt, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsFopenAttr(fd.toInt(), attribute.rawAddress.toString(), type.toInt(), openMode.toInt()) as Int).toCInt()

public actual fun fsCloseAttr(fd: CInt): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsCloseAttr(fd.toInt()) as Int).toCInt()

public actual fun fsOpenAttrDir(path: ConstPtr): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsOpenAttrDir(path.rawAddress.toString()) as String).toLong())

public actual fun fsLopenAttrDir(path: ConstPtr): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsLopenAttrDir(path.rawAddress.toString()) as String).toLong())

public actual fun fsFopenAttrDir(fd: CInt): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsFopenAttrDir(fd.toInt()) as String).toLong())

public actual fun fsCloseAttrDir(dir: MutPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsCloseAttrDir(dir.rawAddress.toString()) as Int).toCInt()

public actual fun fsReadAttrDir(dir: MutPtr): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsReadAttrDir(dir.rawAddress.toString()) as String).toLong())

public actual fun fsRewindAttrDir(dir: MutPtr) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsRewindAttrDir(dir.rawAddress.toString())
}

public actual fun fsCreateIndex(device: DevT, name: ConstPtr, type: UInt, flags: UInt): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsCreateIndex(device, name.rawAddress.toString(), type.toInt(), flags.toInt()) as Int).toCInt()

public actual fun fsRemoveIndex(device: DevT, name: ConstPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsRemoveIndex(device, name.rawAddress.toString()) as Int).toCInt()

public actual fun fsStatIndex(device: DevT, name: ConstPtr, indexInfo: MutPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsStatIndex(device, name.rawAddress.toString(), indexInfo.rawAddress.toString()) as Int).toCInt()

public actual fun fsOpenIndexDir(device: DevT): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsOpenIndexDir(device) as String).toLong())

public actual fun fsCloseIndexDir(indexDirectory: MutPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsCloseIndexDir(indexDirectory.rawAddress.toString()) as Int).toCInt()

public actual fun fsReadIndexDir(indexDirectory: MutPtr): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsReadIndexDir(indexDirectory.rawAddress.toString()) as String).toLong())

public actual fun fsRewindIndexDir(indexDirectory: MutPtr) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsRewindIndexDir(indexDirectory.rawAddress.toString())
}

public actual fun devForPath(path: ConstPtr): DevT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeDevForPath(path.rawAddress.toString()) as Int)

public actual fun nextDev(pos: MutPtr): DevT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeNextDev(pos.rawAddress.toString()) as Int)

public actual fun fsStatDev(dev: DevT, info: MutPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsStatDev(dev, info.rawAddress.toString()) as Int).toCInt()

public actual fun fsOpenQuery(device: DevT, query: ConstPtr, flags: UInt): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsOpenQuery(device, query.rawAddress.toString(), flags.toInt()) as String).toLong())

public actual fun fsOpenLiveQuery(device: DevT, query: ConstPtr, flags: UInt, port: PortId, token: Int): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsOpenLiveQuery(device, query.rawAddress.toString(), flags.toInt(), port, token) as String).toLong())

public actual fun fsCloseQuery(d: MutPtr): CInt =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsCloseQuery(d.rawAddress.toString()) as Int).toCInt()

public actual fun fsReadQuery(d: MutPtr): MutPtr =
    MutPtr((unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsReadQuery(d.rawAddress.toString()) as String).toLong())

public actual fun getPathForDirent(dent: MutPtr, buf: MutPtr, len: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetPathForDirent(dent.rawAddress.toString(), buf.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun fsMountVolume(where: ConstPtr, device: ConstPtr, filesystem: ConstPtr, flags: UInt, parameters: ConstPtr): DevT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsMountVolume(where.rawAddress.toString(), device.rawAddress.toString(), filesystem.rawAddress.toString(), flags.toInt(), parameters.rawAddress.toString()) as Int)

public actual fun fsUnmountVolume(path: ConstPtr, flags: UInt): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFsUnmountVolume(path.rawAddress.toString(), flags.toInt()) as Int)

public actual fun loadImage(argc: Int, argv: MutPtr, environ: MutPtr): ThreadId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeLoadImage(argc, argv.rawAddress.toString(), environ.rawAddress.toString()) as Int)

public actual fun loadAddOn(path: ConstPtr): ImageId =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeLoadAddOn(path.rawAddress.toString()) as Int)

public actual fun unloadAddOn(image: ImageId): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeUnloadAddOn(image) as Int)

public actual fun getImageSymbol(image: ImageId, name: ConstPtr, symbolType: Int, symbolLocation: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetImageSymbol(image, name.rawAddress.toString(), symbolType, symbolLocation.rawAddress.toString()) as Int)

public actual fun getNthImageSymbol(image: ImageId, n: Int, nameBuffer: MutPtr, nameLength: MutPtr, symbolType: MutPtr, symbolLocation: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetNthImageSymbol(image, n, nameBuffer.rawAddress.toString(), nameLength.rawAddress.toString(), symbolType.rawAddress.toString(), symbolLocation.rawAddress.toString()) as Int)

public actual fun clearCaches(address: MutPtr, length: SizeT, flags: UInt) {
    unixHaikuNativeNapiAddon.libcUnixHaikuNativeClearCaches(address.rawAddress.toString(), length.toLong().toString(), flags.toInt())
}

public actual fun externGetImageInfo(image: ImageId, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetImageInfo(image, info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun externGetNextImageInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeExternGetNextImageInfo(team, cookie.rawAddress.toString(), info.rawAddress.toString(), size.toLong().toString()) as Int)

public actual fun findPath(codePointer: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: Usize): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPath(codePointer.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun findPathEtc(codePointer: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPathEtc(codePointer.rawAddress.toString(), dependency.rawAddress.toString(), architecture.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), flags.toInt(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun findPathForPath(path: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPathForPath(path.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun findPathForPathEtc(path: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPathForPathEtc(path.rawAddress.toString(), dependency.rawAddress.toString(), architecture.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), flags.toInt(), pathBuffer.rawAddress.toString(), bufferSize.toLong().toString()) as Int)

public actual fun findPaths(baseDirectory: PathBaseDirectory, subPath: ConstPtr, paths: MutPtr, pathCount: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPaths(baseDirectory.toInt(), subPath.rawAddress.toString(), paths.rawAddress.toString(), pathCount.rawAddress.toString()) as Int)

public actual fun findPathsEtc(architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, paths: MutPtr, pathCount: MutPtr): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindPathsEtc(architecture.rawAddress.toString(), baseDirectory.toInt(), subPath.rawAddress.toString(), flags.toInt(), paths.rawAddress.toString(), pathCount.rawAddress.toString()) as Int)

public actual fun findDirectory(which: DirectoryWhich, volume: DevT, createIt: Boolean, pathString: MutPtr, length: Int): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeFindDirectory(which.toInt(), volume, createIt, pathString.rawAddress.toString(), length) as Int)

public actual fun getCpuid(info: MutPtr, eaxRegister: UInt, cpuNum: UInt): StatusT =
    (unixHaikuNativeNapiAddon.libcUnixHaikuNativeGetCpuid(info.rawAddress.toString(), eaxRegister.toInt(), cpuNum.toInt()) as Int)
