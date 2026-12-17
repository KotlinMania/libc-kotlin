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

private object UnixHaikuNativeJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "libc_jni.dll"
                "macos" -> "liblibc_jni.dylib"
                else -> "liblibc_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) continue
            val candidate = java.io.File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val preferDebug =
            System.getProperty("kotlinmania.ffi.debug", "").equals("true", ignoreCase = true) ||
                System.getenv("KOTLINMANIA_FFI_DEBUG").let { it == "1" || it.equals("true", ignoreCase = true) }
        val resourcePaths =
            if (preferDebug) {
                listOf(
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/debug/$libFileName",
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/$libFileName",
                )
            } else {
                listOf(
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/$libFileName",
                    "io/github/kotlinmania/libc/native/$hostPlatform-$hostArch/debug/$libFileName",
                )
            }
        val stream =
            resourcePaths.firstNotNullOfOrNull { path ->
                UnixHaikuNativeJniBridge::class.java.classLoader?.getResourceAsStream(path)
            }
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted =
                java.nio.file.Files
                    .createTempFile("libc_jni-", suffix)
                    .toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
        }
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcUnixHaikuNativeCreateArea(name: Long, startAddress: Long, addressSpec: Int, size: Long, lock: Int, protection: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeCloneArea(name: Long, destAddress: Long, addressSpec: Int, protection: Int, source: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindArea(name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeAreaFor(address: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeDeleteArea(id: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeResizeArea(id: Int, newSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSetAreaProtection(id: Int, newProtection: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetAreaInfo(id: Int, areaInfo: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetNextAreaInfo(team: Int, cookie: Long, areaInfo: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeCreatePort(capacity: Int, name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPort(name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeReadPort(port: Int, code: Long, buffer: Long, bufferSize: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeReadPortEtc(port: Int, code: Long, buffer: Long, bufferSize: Long, flags: Int, timeout: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeWritePort(port: Int, code: Int, buffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeWritePortEtc(port: Int, code: Int, buffer: Long, bufferSize: Long, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeClosePort(port: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeDeletePort(port: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativePortBufferSize(port: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativePortBufferSizeEtc(port: Int, flags: Int, timeout: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativePortCount(port: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeSetPortOwner(port: Int, team: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetPortInfo(port: Int, buf: Long, portInfoSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetNextPortInfo(port: Int, cookie: Long, portInfo: Long, portInfoSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetPortMessageInfoEtc(port: Int, info: Long, infoSize: Long, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeCreateSem(count: Int, name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeDeleteSem(id: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeAcquireSem(id: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeAcquireSemEtc(id: Int, count: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeReleaseSem(id: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeReleaseSemEtc(id: Int, count: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSwitchSem(semToBeReleased: Int, id: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSwitchSemEtc(semToBeReleased: Int, id: Int, count: Int, flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetSemCount(id: Int, threadCount: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSetSemOwner(id: Int, team: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetSemInfo(id: Int, info: Long, infoSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetNextSemInfo(team: Int, cookie: Long, info: Long, infoSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeKillTeam(team: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetTeamInfo(team: Int, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetNextTeamInfo(cookie: Long, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSpawnThread(func: Long, name: Long, priority: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeKillThread(thread: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeResumeThread(thread: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSuspendThread(thread: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeRenameThread(thread: Int, newName: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSetThreadPriority(thread: Int, newPriority: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSuggestThreadPriority(what: Int, period: Int, jitter: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeEstimateMaxSchedulingLatency(th: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeExitThread(status: Int)

    @JvmStatic
    external fun libcUnixHaikuNativeWaitForThread(thread: Int, returnValue: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeOnExitThread(callback: Long, data: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindThread(name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetSchedulerMode(): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSetSchedulerMode(mode: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSendData(thread: Int, code: Int, buffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeReceiveData(sender: Long, buffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeHasData(thread: Int): Boolean

    @JvmStatic
    external fun libcUnixHaikuNativeSnooze(amount: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSnoozeEtc(amount: Long, timeBase: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSnoozeUntil(time: Long, timeBase: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetThreadInfo(id: Int, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetNextThreadInfo(team: Int, cookie: Long, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetPthreadThreadId(thread: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetTeamUsageInfo(team: Int, who: Int, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeRealTimeClock(): Long

    @JvmStatic
    external fun libcUnixHaikuNativeSetRealTimeClock(secsSinceJan1st1970: Long)

    @JvmStatic
    external fun libcUnixHaikuNativeRealTimeClockUsecs(): Long

    @JvmStatic
    external fun libcUnixHaikuNativeSystemTime(): Long

    @JvmStatic
    external fun libcUnixHaikuNativeSystemTimeNsecs(): Long

    @JvmStatic
    external fun libcUnixHaikuNativeSetAlarm(whenBranch: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeDebugger(message: Long)

    @JvmStatic
    external fun libcUnixHaikuNativeDisableDebugger(state: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetSystemInfo(info: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetCpuInfoEtc(firstCPU: Int, cpuCount: Int, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetCpuTopologyInfo(topologyInfos: Long, topologyInfoCount: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeIsComputerOn(): Int

    @JvmStatic
    external fun libcUnixHaikuNativeIsComputerOnFire(): Double

    @JvmStatic
    external fun libcUnixHaikuNativeSendSignal(threadID: Int, signal: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeSetSignalStack(base: Long, size: Long)

    @JvmStatic
    external fun libcUnixHaikuNativeWaitForObjects(infos: Long, numInfos: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeWaitForObjectsEtc(infos: Long, numInfos: Int, flags: Int, timeout: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsReadAttr(fd: Int, attribute: Long, type: Int, pos: Long, buffer: Long, readBytes: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsWriteAttr(fd: Int, attribute: Long, type: Int, pos: Long, buffer: Long, writeBytes: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsRemoveAttr(fd: Int, attribute: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsStatAttr(fd: Int, attribute: Long, attrInfo: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsOpenAttr(path: Long, attribute: Long, type: Int, openMode: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsFopenAttr(fd: Int, attribute: Long, type: Int, openMode: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsCloseAttr(fd: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsOpenAttrDir(path: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsLopenAttrDir(path: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsFopenAttrDir(fd: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsCloseAttrDir(dir: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsReadAttrDir(dir: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsRewindAttrDir(dir: Long)

    @JvmStatic
    external fun libcUnixHaikuNativeFsCreateIndex(device: Int, name: Long, type: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsRemoveIndex(device: Int, name: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsStatIndex(device: Int, name: Long, indexInfo: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsOpenIndexDir(device: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsCloseIndexDir(indexDirectory: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsReadIndexDir(indexDirectory: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsRewindIndexDir(indexDirectory: Long)

    @JvmStatic
    external fun libcUnixHaikuNativeDevForPath(path: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeNextDev(pos: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsStatDev(dev: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsOpenQuery(device: Int, query: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsOpenLiveQuery(device: Int, query: Long, flags: Int, port: Int, token: Int): Long

    @JvmStatic
    external fun libcUnixHaikuNativeFsCloseQuery(d: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsReadQuery(d: Long): Long

    @JvmStatic
    external fun libcUnixHaikuNativeGetPathForDirent(dent: Long, buf: Long, len: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsMountVolume(where: Long, device: Long, filesystem: Long, flags: Int, parameters: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFsUnmountVolume(path: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeLoadImage(argc: Int, argv: Long, environ: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeLoadAddOn(path: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeUnloadAddOn(image: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetImageSymbol(image: Int, name: Long, symbolType: Int, symbolLocation: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetNthImageSymbol(image: Int, n: Int, nameBuffer: Long, nameLength: Long, symbolType: Long, symbolLocation: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeClearCaches(address: Long, length: Long, flags: Int)

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetImageInfo(image: Int, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeExternGetNextImageInfo(team: Int, cookie: Long, info: Long, size: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPath(codePointer: Long, baseDirectory: Int, subPath: Long, pathBuffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPathEtc(codePointer: Long, dependency: Long, architecture: Long, baseDirectory: Int, subPath: Long, flags: Int, pathBuffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPathForPath(path: Long, baseDirectory: Int, subPath: Long, pathBuffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPathForPathEtc(path: Long, dependency: Long, architecture: Long, baseDirectory: Int, subPath: Long, flags: Int, pathBuffer: Long, bufferSize: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPaths(baseDirectory: Int, subPath: Long, paths: Long, pathCount: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindPathsEtc(architecture: Long, baseDirectory: Int, subPath: Long, flags: Int, paths: Long, pathCount: Long): Int

    @JvmStatic
    external fun libcUnixHaikuNativeFindDirectory(which: Int, volume: Int, createIt: Boolean, pathString: Long, length: Int): Int

    @JvmStatic
    external fun libcUnixHaikuNativeGetCpuid(info: Long, eaxRegister: Int, cpuNum: Int): Int
}

public actual fun createArea(name: ConstPtr, startAddress: MutPtr, addressSpec: UInt, size: Usize, lock: UInt, protection: UInt): AreaId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeCreateArea(name.rawAddress, startAddress.rawAddress, addressSpec.toInt(), size.toLong(), lock.toInt(), protection.toInt())

public actual fun cloneArea(name: ConstPtr, destAddress: MutPtr, addressSpec: UInt, protection: UInt, source: AreaId): AreaId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeCloneArea(name.rawAddress, destAddress.rawAddress, addressSpec.toInt(), protection.toInt(), source)

public actual fun findArea(name: ConstPtr): AreaId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindArea(name.rawAddress)

public actual fun areaFor(address: MutPtr): AreaId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeAreaFor(address.rawAddress)

public actual fun deleteArea(id: AreaId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeDeleteArea(id)

public actual fun resizeArea(id: AreaId, newSize: Usize): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeResizeArea(id, newSize.toLong())

public actual fun setAreaProtection(id: AreaId, newProtection: UInt): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetAreaProtection(id, newProtection.toInt())

public actual fun externGetAreaInfo(id: AreaId, areaInfo: MutPtr, size: Usize): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetAreaInfo(id, areaInfo.rawAddress, size.toLong())

public actual fun externGetNextAreaInfo(team: TeamId, cookie: MutPtr, areaInfo: MutPtr, size: Usize): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetNextAreaInfo(team, cookie.rawAddress, areaInfo.rawAddress, size.toLong())

public actual fun createPort(capacity: Int, name: ConstPtr): PortId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeCreatePort(capacity, name.rawAddress)

public actual fun findPort(name: ConstPtr): PortId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPort(name.rawAddress)

public actual fun readPort(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeReadPort(port, code.rawAddress, buffer.rawAddress, bufferSize.toLong()).toIsize()

public actual fun readPortEtc(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeReadPortEtc(port, code.rawAddress, buffer.rawAddress, bufferSize.toLong(), flags.toInt(), timeout).toIsize()

public actual fun writePort(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeWritePort(port, code, buffer.rawAddress, bufferSize.toLong())

public actual fun writePortEtc(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeWritePortEtc(port, code, buffer.rawAddress, bufferSize.toLong(), flags.toInt(), timeout)

public actual fun closePort(port: PortId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeClosePort(port)

public actual fun deletePort(port: PortId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeDeletePort(port)

public actual fun portBufferSize(port: PortId): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativePortBufferSize(port).toIsize()

public actual fun portBufferSizeEtc(port: PortId, flags: UInt, timeout: BigtimeT): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativePortBufferSizeEtc(port, flags.toInt(), timeout).toIsize()

public actual fun portCount(port: PortId): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativePortCount(port).toIsize()

public actual fun setPortOwner(port: PortId, team: TeamId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetPortOwner(port, team)

public actual fun externGetPortInfo(port: PortId, buf: MutPtr, portInfoSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetPortInfo(port, buf.rawAddress, portInfoSize.toLong())

public actual fun externGetNextPortInfo(port: PortId, cookie: MutPtr, portInfo: MutPtr, portInfoSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetNextPortInfo(port, cookie.rawAddress, portInfo.rawAddress, portInfoSize.toLong())

public actual fun externGetPortMessageInfoEtc(port: PortId, info: MutPtr, infoSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetPortMessageInfoEtc(port, info.rawAddress, infoSize.toLong(), flags.toInt(), timeout)

public actual fun createSem(count: Int, name: ConstPtr): SemId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeCreateSem(count, name.rawAddress)

public actual fun deleteSem(id: SemId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeDeleteSem(id)

public actual fun acquireSem(id: SemId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeAcquireSem(id)

public actual fun acquireSemEtc(id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeAcquireSemEtc(id, count, flags.toInt(), timeout)

public actual fun releaseSem(id: SemId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeReleaseSem(id)

public actual fun releaseSemEtc(id: SemId, count: Int, flags: UInt): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeReleaseSemEtc(id, count, flags.toInt())

public actual fun switchSem(semToBeReleased: SemId, id: SemId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSwitchSem(semToBeReleased, id)

public actual fun switchSemEtc(semToBeReleased: SemId, id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSwitchSemEtc(semToBeReleased, id, count, flags.toInt(), timeout)

public actual fun getSemCount(id: SemId, threadCount: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetSemCount(id, threadCount.rawAddress)

public actual fun setSemOwner(id: SemId, team: TeamId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetSemOwner(id, team)

public actual fun externGetSemInfo(id: SemId, info: MutPtr, infoSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetSemInfo(id, info.rawAddress, infoSize.toLong())

public actual fun externGetNextSemInfo(team: TeamId, cookie: MutPtr, info: MutPtr, infoSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetNextSemInfo(team, cookie.rawAddress, info.rawAddress, infoSize.toLong())

public actual fun killTeam(team: TeamId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeKillTeam(team)

public actual fun externGetTeamInfo(team: TeamId, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetTeamInfo(team, info.rawAddress, size.toLong())

public actual fun externGetNextTeamInfo(cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetNextTeamInfo(cookie.rawAddress, info.rawAddress, size.toLong())

public actual fun spawnThread(func: CFnPtr, name: ConstPtr, priority: Int, data: MutPtr): ThreadId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSpawnThread(func.rawAddress, name.rawAddress, priority, data.rawAddress)

public actual fun killThread(thread: ThreadId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeKillThread(thread)

public actual fun resumeThread(thread: ThreadId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeResumeThread(thread)

public actual fun suspendThread(thread: ThreadId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSuspendThread(thread)

public actual fun renameThread(thread: ThreadId, newName: ConstPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeRenameThread(thread, newName.rawAddress)

public actual fun setThreadPriority(thread: ThreadId, newPriority: Int): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetThreadPriority(thread, newPriority)

public actual fun suggestThreadPriority(what: UInt, period: Int, jitter: BigtimeT, length: BigtimeT): Int =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSuggestThreadPriority(what.toInt(), period, jitter, length)

public actual fun estimateMaxSchedulingLatency(th: ThreadId): BigtimeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeEstimateMaxSchedulingLatency(th)

public actual fun exitThread(status: StatusT) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExitThread(status)
}

public actual fun waitForThread(thread: ThreadId, returnValue: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeWaitForThread(thread, returnValue.rawAddress)

public actual fun onExitThread(callback: CFnPtr, data: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeOnExitThread(callback.rawAddress, data.rawAddress)

public actual fun findThread(name: ConstPtr): ThreadId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindThread(name.rawAddress)

public actual fun getSchedulerMode(): Int =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetSchedulerMode()

public actual fun setSchedulerMode(mode: Int): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetSchedulerMode(mode)

public actual fun sendData(thread: ThreadId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSendData(thread, code, buffer.rawAddress, bufferSize.toLong())

public actual fun receiveData(sender: MutPtr, buffer: MutPtr, bufferSize: SizeT): Int =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeReceiveData(sender.rawAddress, buffer.rawAddress, bufferSize.toLong())

public actual fun hasData(thread: ThreadId): Boolean =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeHasData(thread)

public actual fun snooze(amount: BigtimeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSnooze(amount)

public actual fun snoozeEtc(amount: BigtimeT, timeBase: CInt, flags: UInt): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSnoozeEtc(amount, timeBase.toInt(), flags.toInt())

public actual fun snoozeUntil(time: BigtimeT, timeBase: CInt): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSnoozeUntil(time, timeBase.toInt())

public actual fun externGetThreadInfo(id: ThreadId, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetThreadInfo(id, info.rawAddress, size.toLong())

public actual fun externGetNextThreadInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetNextThreadInfo(team, cookie.rawAddress, info.rawAddress, size.toLong())

public actual fun getPthreadThreadId(thread: PthreadT): ThreadId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetPthreadThreadId(thread.toLong())

public actual fun externGetTeamUsageInfo(team: TeamId, who: Int, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetTeamUsageInfo(team, who, info.rawAddress, size.toLong())

public actual fun realTimeClock(): CUlong =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeRealTimeClock().toCUlong()

public actual fun setRealTimeClock(secsSinceJan1st1970: CUlong) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetRealTimeClock(secsSinceJan1st1970.toLong())
}

public actual fun realTimeClockUsecs(): BigtimeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeRealTimeClockUsecs()

public actual fun systemTime(): BigtimeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSystemTime()

public actual fun systemTimeNsecs(): NanotimeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSystemTimeNsecs()

public actual fun setAlarm(whenBranch: BigtimeT, flags: UInt): BigtimeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetAlarm(whenBranch, flags.toInt())

public actual fun debugger(message: ConstPtr) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeDebugger(message.rawAddress)
}

public actual fun disableDebugger(state: CInt): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeDisableDebugger(state.toInt()).toCInt()

public actual fun getSystemInfo(info: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetSystemInfo(info.rawAddress)

public actual fun getCpuInfoEtc(firstCPU: UInt, cpuCount: UInt, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetCpuInfoEtc(firstCPU.toInt(), cpuCount.toInt(), info.rawAddress, size.toLong())

public actual fun getCpuTopologyInfo(topologyInfos: MutPtr, topologyInfoCount: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetCpuTopologyInfo(topologyInfos.rawAddress, topologyInfoCount.rawAddress)

public actual fun isComputerOn(): Int =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeIsComputerOn()

public actual fun isComputerOnFire(): CDouble =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeIsComputerOnFire().toCDouble()

public actual fun sendSignal(threadID: ThreadId, signal: CUint): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSendSignal(threadID, signal.toInt()).toCInt()

public actual fun setSignalStack(base: MutPtr, size: SizeT) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeSetSignalStack(base.rawAddress, size.toLong())
}

public actual fun waitForObjects(infos: MutPtr, numInfos: CInt): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeWaitForObjects(infos.rawAddress, numInfos.toInt()).toIsize()

public actual fun waitForObjectsEtc(infos: MutPtr, numInfos: CInt, flags: UInt, timeout: BigtimeT): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeWaitForObjectsEtc(infos.rawAddress, numInfos.toInt(), flags.toInt(), timeout).toIsize()

public actual fun fsReadAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: MutPtr, readBytes: SizeT): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsReadAttr(fd.toInt(), attribute.rawAddress, type.toInt(), pos, buffer.rawAddress, readBytes.toLong()).toIsize()

public actual fun fsWriteAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: ConstPtr, writeBytes: SizeT): SsizeT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsWriteAttr(fd.toInt(), attribute.rawAddress, type.toInt(), pos, buffer.rawAddress, writeBytes.toLong()).toIsize()

public actual fun fsRemoveAttr(fd: CInt, attribute: ConstPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsRemoveAttr(fd.toInt(), attribute.rawAddress).toCInt()

public actual fun fsStatAttr(fd: CInt, attribute: ConstPtr, attrInfo: MutPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsStatAttr(fd.toInt(), attribute.rawAddress, attrInfo.rawAddress).toCInt()

public actual fun fsOpenAttr(path: ConstPtr, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsOpenAttr(path.rawAddress, attribute.rawAddress, type.toInt(), openMode.toInt()).toCInt()

public actual fun fsFopenAttr(fd: CInt, attribute: ConstPtr, type: UInt, openMode: CInt): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsFopenAttr(fd.toInt(), attribute.rawAddress, type.toInt(), openMode.toInt()).toCInt()

public actual fun fsCloseAttr(fd: CInt): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsCloseAttr(fd.toInt()).toCInt()

public actual fun fsOpenAttrDir(path: ConstPtr): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsOpenAttrDir(path.rawAddress))

public actual fun fsLopenAttrDir(path: ConstPtr): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsLopenAttrDir(path.rawAddress))

public actual fun fsFopenAttrDir(fd: CInt): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsFopenAttrDir(fd.toInt()))

public actual fun fsCloseAttrDir(dir: MutPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsCloseAttrDir(dir.rawAddress).toCInt()

public actual fun fsReadAttrDir(dir: MutPtr): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsReadAttrDir(dir.rawAddress))

public actual fun fsRewindAttrDir(dir: MutPtr) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsRewindAttrDir(dir.rawAddress)
}

public actual fun fsCreateIndex(device: DevT, name: ConstPtr, type: UInt, flags: UInt): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsCreateIndex(device, name.rawAddress, type.toInt(), flags.toInt()).toCInt()

public actual fun fsRemoveIndex(device: DevT, name: ConstPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsRemoveIndex(device, name.rawAddress).toCInt()

public actual fun fsStatIndex(device: DevT, name: ConstPtr, indexInfo: MutPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsStatIndex(device, name.rawAddress, indexInfo.rawAddress).toCInt()

public actual fun fsOpenIndexDir(device: DevT): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsOpenIndexDir(device))

public actual fun fsCloseIndexDir(indexDirectory: MutPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsCloseIndexDir(indexDirectory.rawAddress).toCInt()

public actual fun fsReadIndexDir(indexDirectory: MutPtr): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsReadIndexDir(indexDirectory.rawAddress))

public actual fun fsRewindIndexDir(indexDirectory: MutPtr) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsRewindIndexDir(indexDirectory.rawAddress)
}

public actual fun devForPath(path: ConstPtr): DevT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeDevForPath(path.rawAddress)

public actual fun nextDev(pos: MutPtr): DevT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeNextDev(pos.rawAddress)

public actual fun fsStatDev(dev: DevT, info: MutPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsStatDev(dev, info.rawAddress).toCInt()

public actual fun fsOpenQuery(device: DevT, query: ConstPtr, flags: UInt): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsOpenQuery(device, query.rawAddress, flags.toInt()))

public actual fun fsOpenLiveQuery(device: DevT, query: ConstPtr, flags: UInt, port: PortId, token: Int): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsOpenLiveQuery(device, query.rawAddress, flags.toInt(), port, token))

public actual fun fsCloseQuery(d: MutPtr): CInt =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsCloseQuery(d.rawAddress).toCInt()

public actual fun fsReadQuery(d: MutPtr): MutPtr =
    MutPtr(UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsReadQuery(d.rawAddress))

public actual fun getPathForDirent(dent: MutPtr, buf: MutPtr, len: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetPathForDirent(dent.rawAddress, buf.rawAddress, len.toLong())

public actual fun fsMountVolume(where: ConstPtr, device: ConstPtr, filesystem: ConstPtr, flags: UInt, parameters: ConstPtr): DevT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsMountVolume(where.rawAddress, device.rawAddress, filesystem.rawAddress, flags.toInt(), parameters.rawAddress)

public actual fun fsUnmountVolume(path: ConstPtr, flags: UInt): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFsUnmountVolume(path.rawAddress, flags.toInt())

public actual fun loadImage(argc: Int, argv: MutPtr, environ: MutPtr): ThreadId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeLoadImage(argc, argv.rawAddress, environ.rawAddress)

public actual fun loadAddOn(path: ConstPtr): ImageId =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeLoadAddOn(path.rawAddress)

public actual fun unloadAddOn(image: ImageId): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeUnloadAddOn(image)

public actual fun getImageSymbol(image: ImageId, name: ConstPtr, symbolType: Int, symbolLocation: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetImageSymbol(image, name.rawAddress, symbolType, symbolLocation.rawAddress)

public actual fun getNthImageSymbol(image: ImageId, n: Int, nameBuffer: MutPtr, nameLength: MutPtr, symbolType: MutPtr, symbolLocation: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetNthImageSymbol(image, n, nameBuffer.rawAddress, nameLength.rawAddress, symbolType.rawAddress, symbolLocation.rawAddress)

public actual fun clearCaches(address: MutPtr, length: SizeT, flags: UInt) {
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeClearCaches(address.rawAddress, length.toLong(), flags.toInt())
}

public actual fun externGetImageInfo(image: ImageId, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetImageInfo(image, info.rawAddress, size.toLong())

public actual fun externGetNextImageInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeExternGetNextImageInfo(team, cookie.rawAddress, info.rawAddress, size.toLong())

public actual fun findPath(codePointer: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: Usize): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPath(codePointer.rawAddress, baseDirectory.toInt(), subPath.rawAddress, pathBuffer.rawAddress, bufferSize.toLong())

public actual fun findPathEtc(codePointer: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPathEtc(codePointer.rawAddress, dependency.rawAddress, architecture.rawAddress, baseDirectory.toInt(), subPath.rawAddress, flags.toInt(), pathBuffer.rawAddress, bufferSize.toLong())

public actual fun findPathForPath(path: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPathForPath(path.rawAddress, baseDirectory.toInt(), subPath.rawAddress, pathBuffer.rawAddress, bufferSize.toLong())

public actual fun findPathForPathEtc(path: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPathForPathEtc(path.rawAddress, dependency.rawAddress, architecture.rawAddress, baseDirectory.toInt(), subPath.rawAddress, flags.toInt(), pathBuffer.rawAddress, bufferSize.toLong())

public actual fun findPaths(baseDirectory: PathBaseDirectory, subPath: ConstPtr, paths: MutPtr, pathCount: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPaths(baseDirectory.toInt(), subPath.rawAddress, paths.rawAddress, pathCount.rawAddress)

public actual fun findPathsEtc(architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, paths: MutPtr, pathCount: MutPtr): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindPathsEtc(architecture.rawAddress, baseDirectory.toInt(), subPath.rawAddress, flags.toInt(), paths.rawAddress, pathCount.rawAddress)

public actual fun findDirectory(which: DirectoryWhich, volume: DevT, createIt: Boolean, pathString: MutPtr, length: Int): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeFindDirectory(which.toInt(), volume, createIt, pathString.rawAddress, length)

public actual fun getCpuid(info: MutPtr, eaxRegister: UInt, cpuNum: UInt): StatusT =
    UnixHaikuNativeJniBridge.libcUnixHaikuNativeGetCpuid(info.rawAddress, eaxRegister.toInt(), cpuNum.toInt())
