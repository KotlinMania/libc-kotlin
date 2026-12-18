@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixNtoNeutrinoJniBridge {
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
                UnixNtoNeutrinoJniBridge::class.java.classLoader?.getResourceAsStream(path)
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
    external fun libcUnixNtoNeutrinoChannelCreate(flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoChannelCreateR(flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoChannelCreatePulsePool(flags: Int, config: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoChannelCreateExt(flags: Int, mode: Int, bufsize: Long, maxnumbuf: Int, ev: Long, cred: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoChannelDestroy(chid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoChannelDestroyR(chid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectAttach(nd: Int, pid: Int, chid: Int, index: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectAttachR(nd: Int, pid: Int, chid: Int, index: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectDetach(coid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectDetachR(coid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectServerInfo(pid: Int, coid: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectServerInfoR(pid: Int, coid: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectClientInfoExtraArgs(scoid: Int, infoPp: Long, ngroups: Int, abilities: Long, nable: Int, typeId: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(scoid: Int, infoPp: Long, ngroups: Int, abilities: Long, nable: Int, typeId: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectClientInfo(scoid: Int, info: Long, ngroups: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectClientInfoR(scoid: Int, info: Long, ngroups: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectClientInfoExt(scoid: Int, infoPp: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClientInfoExtFree(infoPp: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectClientInfoAble(scoid: Int, infoPp: Long, flags: Int, abilities: Long, nable: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectFlags(pid: Int, coid: Int, mask: Int, bits: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoConnectFlagsR(pid: Int, coid: Int, mask: Int, bits: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoChannelConnectAttr(id: Int, oldAttr: Long, newAttr: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSend(coid: Int, smsg: Long, sbytes: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendR(coid: Int, smsg: Long, sbytes: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendnc(coid: Int, smsg: Long, sbytes: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendncR(coid: Int, smsg: Long, sbytes: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendsv(coid: Int, smsg: Long, sbytes: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendsvR(coid: Int, smsg: Long, sbytes: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendsvnc(coid: Int, smsg: Long, sbytes: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendsvncR(coid: Int, smsg: Long, sbytes: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvs(coid: Int, siov: Long, sparts: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvsR(coid: Int, siov: Long, sparts: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvsnc(coid: Int, siov: Long, sparts: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvsncR(coid: Int, siov: Long, sparts: Long, rmsg: Long, rbytes: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendv(coid: Int, siov: Long, sparts: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvR(coid: Int, siov: Long, sparts: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvnc(coid: Int, siov: Long, sparts: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendvncR(coid: Int, siov: Long, sparts: Long, riov: Long, rparts: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceive(chid: Int, msg: Long, bytes: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceiveR(chid: Int, msg: Long, bytes: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceivev(chid: Int, iov: Long, parts: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceivevR(chid: Int, iov: Long, parts: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceivePulse(chid: Int, pulse: Long, bytes: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceivePulseR(chid: Int, pulse: Long, bytes: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceivePulsev(chid: Int, iov: Long, parts: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceivePulsevR(chid: Int, iov: Long, parts: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReply(rcvid: Int, status: Long, msg: Long, bytes: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReplyR(rcvid: Int, status: Long, msg: Long, bytes: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReplyv(rcvid: Int, status: Long, iov: Long, parts: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReplyvR(rcvid: Int, status: Long, iov: Long, parts: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReadiov(rcvid: Int, iov: Long, parts: Long, offset: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReadiovR(rcvid: Int, iov: Long, parts: Long, offset: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgRead(rcvid: Int, msg: Long, bytes: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReadR(rcvid: Int, msg: Long, bytes: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReadv(rcvid: Int, iov: Long, parts: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReadvR(rcvid: Int, iov: Long, parts: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgWrite(rcvid: Int, msg: Long, bytes: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgWriteR(rcvid: Int, msg: Long, bytes: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgWritev(rcvid: Int, iov: Long, parts: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgWritevR(rcvid: Int, iov: Long, parts: Long, offset: Long): Long

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendPulse(coid: Int, priority: Int, code: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendPulseR(coid: Int, priority: Int, code: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendPulsePtr(coid: Int, priority: Int, code: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendPulsePtrR(coid: Int, priority: Int, code: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgDeliverEvent(rcvid: Int, event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgDeliverEventR(rcvid: Int, event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgVerifyEvent(rcvid: Int, event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgVerifyEventR(rcvid: Int, event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgRegisterEvent(event: Long, coid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgRegisterEventR(event: Long, coid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgUnregisterEvent(event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgUnregisterEventR(event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgInfo(rcvid: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgInfoR(rcvid: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgKeyData(rcvid: Int, oper: Int, key: Int, newkey: Long, iov: Long, parts: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgKeyDataR(rcvid: Int, oper: Int, key: Int, newkey: Long, iov: Long, parts: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgError(rcvid: Int, err: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgErrorR(rcvid: Int, err: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgCurrent(rcvid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgCurrentR(rcvid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendAsyncGbl(coid: Int, smsg: Long, sbytes: Long, msgPrio: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgSendAsync(coid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceiveAsyncGbl(chid: Int, rmsg: Long, rbytes: Long, info: Long, coid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgReceiveAsync(chid: Int, iov: Long, parts: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgPause(rcvid: Int, cookie: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoMsgPauseR(rcvid: Int, cookie: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalKill(nd: Int, pid: Int, tid: Int, signo: Int, code: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalKillR(nd: Int, pid: Int, tid: Int, signo: Int, code: Int, value: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalKillSigval(nd: Int, pid: Int, tid: Int, signo: Int, code: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalKillSigvalR(nd: Int, pid: Int, tid: Int, signo: Int, code: Int, value: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalReturn(info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalFault(sigcode: Int, regs: Long, refaddr: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalAction(pid: Int, sigstub: Long, signo: Int, act: Long, oact: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalActionR(pid: Int, sigstub: Long, signo: Int, act: Long, oact: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalProcmask(pid: Int, tid: Int, how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalProcmaskR(pid: Int, tid: Int, how: Int, set: Long, oldset: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalSuspend(set: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalSuspendR(set: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalWaitinfo(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalWaitinfoR(set: Long, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalWaitinfoMask(set: Long, info: Long, mask: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSignalWaitinfoMaskR(set: Long, info: Long, mask: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCreate(pid: Int, func: Long, arg: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCreateR(pid: Int, func: Long, arg: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadDestroy(tid: Int, priority: Int, status: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadDestroyR(tid: Int, priority: Int, status: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadDetach(tid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadDetachR(tid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadJoin(tid: Int, status: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadJoinR(tid: Int, status: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCancel(tid: Int, canstub: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCancelR(tid: Int, canstub: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCtl(cmd: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCtlR(cmd: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCtlExt(pid: Int, tid: Int, cmd: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoThreadCtlExtR(pid: Int, tid: Int, cmd: Int, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptHookTrace(handler: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptHookIdle(handler: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptHookIdle2(handler: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptHookOverdriveEvent(event: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptAttachEvent(intr: Int, event: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptAttachEventR(intr: Int, event: Long, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptAttach(intr: Int, handler: Long, area: Long, size: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptAttachR(intr: Int, handler: Long, area: Long, size: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptAttachArray(intr: Int, handler: Long, area: Long, size: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptAttachArrayR(intr: Int, handler: Long, area: Long, size: Int, flags: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptDetach(id: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptDetachR(id: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptWait(flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptWaitR(flags: Int, timeout: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptCharacteristic(type: Int, id: Int, new: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptCharacteristicR(type: Int, id: Int, new: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedGet(pid: Int, tid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedGetR(pid: Int, tid: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedGetCpuNum(): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedSet(pid: Int, tid: Int, algorithm: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedSetR(pid: Int, tid: Int, algorithm: Int, param: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedInfo(pid: Int, algorithm: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedInfoR(pid: Int, algorithm: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedYield(): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedYieldR(): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedCtl(cmd: Int, data: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedCtlR(cmd: Int, data: Long, length: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedJobCreate(job: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedJobCreateR(job: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedJobDestroy(job: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedJobDestroyR(job: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedWaypoint(job: Long, new: Long, max: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSchedWaypointR(job: Long, new: Long, max: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerCreate(id: Int, notify: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerCreateR(id: Int, notify: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerDestroy(id: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerDestroyR(id: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerSettime(id: Int, flags: Int, itime: Long, oitime: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerSettimeR(id: Int, flags: Int, itime: Long, oitime: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerInfo(pid: Int, id: Int, flags: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerInfoR(pid: Int, id: Int, flags: Int, info: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerAlarm(id: Int, itime: Long, otime: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerAlarmR(id: Int, itime: Long, otime: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerTimeout(id: Int, flags: Int, notify: Long, ntime: Long, otime: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoTimerTimeoutR(id: Int, flags: Int, notify: Long, ntime: Long, otime: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncTypeCreate(type: Int, sync: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncTypeCreateR(type: Int, sync: Long, attr: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncDestroy(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncDestroyR(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncCtl(cmd: Int, sync: Long, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncCtlR(cmd: Int, sync: Long, data: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexEvent(sync: Long, event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexEventR(sync: Long, event: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexLock(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexLockR(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexUnlock(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexUnlockR(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexRevive(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncMutexReviveR(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncCondvarWait(sync: Long, mutex: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncCondvarWaitR(sync: Long, mutex: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncCondvarSignal(sync: Long, all: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncCondvarSignalR(sync: Long, all: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncSemPost(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncSemPostR(sync: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncSemWait(sync: Long, tryto: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoSyncSemWaitR(sync: Long, tryto: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockTime(id: Int, new: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockTimeR(id: Int, new: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockAdjust(id: Int, new: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockAdjustR(id: Int, new: Long, old: Long): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockPeriod(id: Int, new: Long, old: Long, reserved: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockPeriodR(id: Int, new: Long, old: Long, reserved: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockId(pid: Int, tid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoClockIdR(pid: Int, tid: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptMask(intr: Int, id: Int): Int

    @JvmStatic
    external fun libcUnixNtoNeutrinoInterruptUnmask(intr: Int, id: Int): Int
}

public actual fun channelCreate(flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelCreate(flags.toInt()).toCInt()

public actual fun channelCreateR(flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelCreateR(flags.toInt()).toCInt()

public actual fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelCreatePulsePool(flags.toInt(), config.rawAddress).toCInt()

public actual fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: Usize, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelCreateExt(flags.toInt(), mode.toInt(), bufsize.toLong(), maxnumbuf.toInt(), ev.rawAddress, cred.rawAddress).toCInt()

public actual fun channelDestroy(chid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelDestroy(chid.toInt()).toCInt()

public actual fun channelDestroyR(chid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelDestroyR(chid.toInt()).toCInt()

public actual fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectAttach(nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()).toCInt()

public actual fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectAttachR(nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()).toCInt()

public actual fun connectDetach(coid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectDetach(coid.toInt()).toCInt()

public actual fun connectDetachR(coid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectDetachR(coid.toInt()).toCInt()

public actual fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectServerInfo(pid, coid.toInt(), info.rawAddress).toCInt()

public actual fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectServerInfoR(pid, coid.toInt(), info.rawAddress).toCInt()

public actual fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectClientInfoExtraArgs(scoid.toInt(), infoPp.rawAddress, ngroups.toInt(), abilities.rawAddress, nable.toInt(), typeId.rawAddress).toCInt()

public actual fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(scoid.toInt(), infoPp.rawAddress, ngroups.toInt(), abilities.rawAddress, nable.toInt(), typeId.rawAddress).toCInt()

public actual fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectClientInfo(scoid.toInt(), info.rawAddress, ngroups.toInt()).toCInt()

public actual fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectClientInfoR(scoid.toInt(), info.rawAddress, ngroups.toInt()).toCInt()

public actual fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectClientInfoExt(scoid.toInt(), infoPp.rawAddress, flags.toInt()).toCInt()

public actual fun clientInfoExtFree(infoPp: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClientInfoExtFree(infoPp.rawAddress).toCInt()

public actual fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectClientInfoAble(scoid.toInt(), infoPp.rawAddress, flags.toInt(), abilities.rawAddress, nable.toInt()).toCInt()

public actual fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectFlags(pid, coid.toInt(), mask.toInt(), bits.toInt()).toCInt()

public actual fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoConnectFlagsR(pid, coid.toInt(), mask.toInt(), bits.toInt()).toCInt()

public actual fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoChannelConnectAttr(id.toInt(), oldAttr.rawAddress, newAttr.rawAddress, flags.toInt()).toCInt()

public actual fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSend(coid.toInt(), smsg.rawAddress, sbytes.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendR(coid.toInt(), smsg.rawAddress, sbytes.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendnc(coid.toInt(), smsg.rawAddress, sbytes.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendncR(coid.toInt(), smsg.rawAddress, sbytes.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendsv(coid.toInt(), smsg.rawAddress, sbytes.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendsvR(coid.toInt(), smsg.rawAddress, sbytes.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendsvnc(coid.toInt(), smsg.rawAddress, sbytes.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendsvncR(coid.toInt(), smsg.rawAddress, sbytes.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvs(coid.toInt(), siov.rawAddress, sparts.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvsR(coid.toInt(), siov.rawAddress, sparts.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvsnc(coid.toInt(), siov.rawAddress, sparts.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvsncR(coid.toInt(), siov.rawAddress, sparts.toLong(), rmsg.rawAddress, rbytes.toLong()).toCLong()

public actual fun msgSendv(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendv(coid.toInt(), siov.rawAddress, sparts.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvR(coid.toInt(), siov.rawAddress, sparts.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvnc(coid.toInt(), siov.rawAddress, sparts.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendvncR(coid.toInt(), siov.rawAddress, sparts.toLong(), riov.rawAddress, rparts.toLong()).toCLong()

public actual fun msgReceive(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceive(chid.toInt(), msg.rawAddress, bytes.toLong(), info.rawAddress).toCInt()

public actual fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceiveR(chid.toInt(), msg.rawAddress, bytes.toLong(), info.rawAddress).toCInt()

public actual fun msgReceivev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceivev(chid.toInt(), iov.rawAddress, parts.toLong(), info.rawAddress).toCInt()

public actual fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceivevR(chid.toInt(), iov.rawAddress, parts.toLong(), info.rawAddress).toCInt()

public actual fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceivePulse(chid.toInt(), pulse.rawAddress, bytes.toLong(), info.rawAddress).toCInt()

public actual fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceivePulseR(chid.toInt(), pulse.rawAddress, bytes.toLong(), info.rawAddress).toCInt()

public actual fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceivePulsev(chid.toInt(), iov.rawAddress, parts.toLong(), info.rawAddress).toCInt()

public actual fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceivePulsevR(chid.toInt(), iov.rawAddress, parts.toLong(), info.rawAddress).toCInt()

public actual fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReply(rcvid.toInt(), status.toLong(), msg.rawAddress, bytes.toLong()).toCInt()

public actual fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReplyR(rcvid.toInt(), status.toLong(), msg.rawAddress, bytes.toLong()).toCInt()

public actual fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReplyv(rcvid.toInt(), status.toLong(), iov.rawAddress, parts.toLong()).toCInt()

public actual fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReplyvR(rcvid.toInt(), status.toLong(), iov.rawAddress, parts.toLong()).toCInt()

public actual fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReadiov(rcvid.toInt(), iov.rawAddress, parts.toLong(), offset.toLong(), flags.toInt()).toIsize()

public actual fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReadiovR(rcvid.toInt(), iov.rawAddress, parts.toLong(), offset.toLong(), flags.toInt()).toIsize()

public actual fun msgRead(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgRead(rcvid.toInt(), msg.rawAddress, bytes.toLong(), offset.toLong()).toIsize()

public actual fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReadR(rcvid.toInt(), msg.rawAddress, bytes.toLong(), offset.toLong()).toIsize()

public actual fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReadv(rcvid.toInt(), iov.rawAddress, parts.toLong(), offset.toLong()).toIsize()

public actual fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReadvR(rcvid.toInt(), iov.rawAddress, parts.toLong(), offset.toLong()).toIsize()

public actual fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgWrite(rcvid.toInt(), msg.rawAddress, bytes.toLong(), offset.toLong()).toIsize()

public actual fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgWriteR(rcvid.toInt(), msg.rawAddress, bytes.toLong(), offset.toLong()).toIsize()

public actual fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgWritev(rcvid.toInt(), iov.rawAddress, parts.toLong(), offset.toLong()).toIsize()

public actual fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgWritevR(rcvid.toInt(), iov.rawAddress, parts.toLong(), offset.toLong()).toIsize()

public actual fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendPulse(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendPulseR(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendPulsePtr(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress).toCInt()

public actual fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendPulsePtrR(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress).toCInt()

public actual fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgDeliverEvent(rcvid.toInt(), event.rawAddress).toCInt()

public actual fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgDeliverEventR(rcvid.toInt(), event.rawAddress).toCInt()

public actual fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgVerifyEvent(rcvid.toInt(), event.rawAddress).toCInt()

public actual fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgVerifyEventR(rcvid.toInt(), event.rawAddress).toCInt()

public actual fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgRegisterEvent(event.rawAddress, coid.toInt()).toCInt()

public actual fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgRegisterEventR(event.rawAddress, coid.toInt()).toCInt()

public actual fun msgUnregisterEvent(event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgUnregisterEvent(event.rawAddress).toCInt()

public actual fun msgUnregisterEventR(event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgUnregisterEventR(event.rawAddress).toCInt()

public actual fun msgInfo(rcvid: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgInfo(rcvid.toInt(), info.rawAddress).toCInt()

public actual fun msgInfoR(rcvid: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgInfoR(rcvid.toInt(), info.rawAddress).toCInt()

public actual fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgKeyData(rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress, iov.rawAddress, parts.toInt()).toCInt()

public actual fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgKeyDataR(rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress, iov.rawAddress, parts.toInt()).toCInt()

public actual fun msgError(rcvid: CInt, err: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgError(rcvid.toInt(), err.toInt()).toCInt()

public actual fun msgErrorR(rcvid: CInt, err: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgErrorR(rcvid.toInt(), err.toInt()).toCInt()

public actual fun msgCurrent(rcvid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgCurrent(rcvid.toInt()).toCInt()

public actual fun msgCurrentR(rcvid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgCurrentR(rcvid.toInt()).toCInt()

public actual fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: Usize, msgPrio: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendAsyncGbl(coid.toInt(), smsg.rawAddress, sbytes.toLong(), msgPrio.toInt()).toCInt()

public actual fun msgSendAsync(coid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgSendAsync(coid.toInt()).toCInt()

public actual fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: Usize, info: MutPtr, coid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceiveAsyncGbl(chid.toInt(), rmsg.rawAddress, rbytes.toLong(), info.rawAddress, coid.toInt()).toCInt()

public actual fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgReceiveAsync(chid.toInt(), iov.rawAddress, parts.toInt()).toCInt()

public actual fun msgPause(rcvid: CInt, cookie: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgPause(rcvid.toInt(), cookie.toInt()).toCInt()

public actual fun msgPauseR(rcvid: CInt, cookie: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoMsgPauseR(rcvid.toInt(), cookie.toInt()).toCInt()

public actual fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalKill(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalKillR(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalKillSigval(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress).toCInt()

public actual fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalKillSigvalR(nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress).toCInt()

public actual fun signalReturn(info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalReturn(info.rawAddress).toCInt()

public actual fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalFault(sigcode.toInt(), regs.rawAddress, refaddr.toLong()).toCInt()

public actual fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalAction(pid, sigstub.rawAddress, signo.toInt(), act.rawAddress, oact.rawAddress).toCInt()

public actual fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalActionR(pid, sigstub.rawAddress, signo.toInt(), act.rawAddress, oact.rawAddress).toCInt()

public actual fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalProcmask(pid, tid.toInt(), how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalProcmaskR(pid, tid.toInt(), how.toInt(), set.rawAddress, oldset.rawAddress).toCInt()

public actual fun signalSuspend(set: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalSuspend(set.rawAddress).toCInt()

public actual fun signalSuspendR(set: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalSuspendR(set.rawAddress).toCInt()

public actual fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalWaitinfo(set.rawAddress, info.rawAddress).toCInt()

public actual fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalWaitinfoR(set.rawAddress, info.rawAddress).toCInt()

public actual fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalWaitinfoMask(set.rawAddress, info.rawAddress, mask.rawAddress).toCInt()

public actual fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSignalWaitinfoMaskR(set.rawAddress, info.rawAddress, mask.rawAddress).toCInt()

public actual fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCreate(pid, func.rawAddress, arg.rawAddress, attr.rawAddress).toCInt()

public actual fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCreateR(pid, func.rawAddress, arg.rawAddress, attr.rawAddress).toCInt()

public actual fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadDestroy(tid.toInt(), priority.toInt(), status.rawAddress).toCInt()

public actual fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadDestroyR(tid.toInt(), priority.toInt(), status.rawAddress).toCInt()

public actual fun threadDetach(tid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadDetach(tid.toInt()).toCInt()

public actual fun threadDetachR(tid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadDetachR(tid.toInt()).toCInt()

public actual fun threadJoin(tid: CInt, status: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadJoin(tid.toInt(), status.rawAddress).toCInt()

public actual fun threadJoinR(tid: CInt, status: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadJoinR(tid.toInt(), status.rawAddress).toCInt()

public actual fun threadCancel(tid: CInt, canstub: CFnPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCancel(tid.toInt(), canstub.rawAddress).toCInt()

public actual fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCancelR(tid.toInt(), canstub.rawAddress).toCInt()

public actual fun threadCtl(cmd: CInt, data: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCtl(cmd.toInt(), data.rawAddress).toCInt()

public actual fun threadCtlR(cmd: CInt, data: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCtlR(cmd.toInt(), data.rawAddress).toCInt()

public actual fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCtlExt(pid, tid.toInt(), cmd.toInt(), data.rawAddress).toCInt()

public actual fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoThreadCtlExtR(pid, tid.toInt(), cmd.toInt(), data.rawAddress).toCInt()

public actual fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptHookTrace((handler?.rawAddress ?: 0L), flags.toInt()).toCInt()

public actual fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptHookIdle((handler?.rawAddress ?: 0L), flags.toInt()).toCInt()

public actual fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptHookIdle2((handler?.rawAddress ?: 0L), flags.toInt()).toCInt()

public actual fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptHookOverdriveEvent(event.rawAddress, flags.toInt()).toCInt()

public actual fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptAttachEvent(intr.toInt(), event.rawAddress, flags.toInt()).toCInt()

public actual fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptAttachEventR(intr.toInt(), event.rawAddress, flags.toInt()).toCInt()

public actual fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptAttach(intr.toInt(), (handler?.rawAddress ?: 0L), area.rawAddress, size.toInt(), flags.toInt()).toCInt()

public actual fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptAttachR(intr.toInt(), (handler?.rawAddress ?: 0L), area.rawAddress, size.toInt(), flags.toInt()).toCInt()

public actual fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptAttachArray(intr.toInt(), (handler?.rawAddress ?: 0L), area.rawAddress, size.toInt(), flags.toInt()).toCInt()

public actual fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptAttachArrayR(intr.toInt(), (handler?.rawAddress ?: 0L), area.rawAddress, size.toInt(), flags.toInt()).toCInt()

public actual fun interruptDetach(id: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptDetach(id.toInt()).toCInt()

public actual fun interruptDetachR(id: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptDetachR(id.toInt()).toCInt()

public actual fun interruptWait(flags: CInt, timeout: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptWait(flags.toInt(), timeout.rawAddress).toCInt()

public actual fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptWaitR(flags.toInt(), timeout.rawAddress).toCInt()

public actual fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptCharacteristic(type.toInt(), id.toInt(), new.rawAddress, old.rawAddress).toCInt()

public actual fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptCharacteristicR(type.toInt(), id.toInt(), new.rawAddress, old.rawAddress).toCInt()

public actual fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedGet(pid, tid.toInt(), param.rawAddress).toCInt()

public actual fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedGetR(pid, tid.toInt(), param.rawAddress).toCInt()

public actual fun schedGetCpuNum(): CUint =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedGetCpuNum().toCUint()

public actual fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedSet(pid, tid.toInt(), algorithm.toInt(), param.rawAddress).toCInt()

public actual fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedSetR(pid, tid.toInt(), algorithm.toInt(), param.rawAddress).toCInt()

public actual fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedInfo(pid, algorithm.toInt(), info.rawAddress).toCInt()

public actual fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedInfoR(pid, algorithm.toInt(), info.rawAddress).toCInt()

public actual fun schedYield(): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedYield().toCInt()

public actual fun schedYieldR(): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedYieldR().toCInt()

public actual fun schedCtl(cmd: CInt, data: MutPtr, length: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedCtl(cmd.toInt(), data.rawAddress, length.toLong()).toCInt()

public actual fun schedCtlR(cmd: CInt, data: MutPtr, length: Usize): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedCtlR(cmd.toInt(), data.rawAddress, length.toLong()).toCInt()

public actual fun schedJobCreate(job: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedJobCreate(job.rawAddress).toCInt()

public actual fun schedJobCreateR(job: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedJobCreateR(job.rawAddress).toCInt()

public actual fun schedJobDestroy(job: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedJobDestroy(job.rawAddress).toCInt()

public actual fun schedJobDestroyR(job: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedJobDestroyR(job.rawAddress).toCInt()

public actual fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedWaypoint(job.rawAddress, new.rawAddress, max.rawAddress, old.rawAddress).toCInt()

public actual fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSchedWaypointR(job.rawAddress, new.rawAddress, max.rawAddress, old.rawAddress).toCInt()

public actual fun timerCreate(id: ClockidT, notify: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerCreate(id.toInt(), notify.rawAddress).toCInt()

public actual fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerCreateR(id.toInt(), notify.rawAddress).toCInt()

public actual fun timerDestroy(id: TimerT): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerDestroy(id.toInt()).toCInt()

public actual fun timerDestroyR(id: TimerT): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerDestroyR(id.toInt()).toCInt()

public actual fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerSettime(id.toInt(), flags.toInt(), itime.rawAddress, oitime.rawAddress).toCInt()

public actual fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerSettimeR(id.toInt(), flags.toInt(), itime.rawAddress, oitime.rawAddress).toCInt()

public actual fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerInfo(pid, id.toInt(), flags.toInt(), info.rawAddress).toCInt()

public actual fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerInfoR(pid, id.toInt(), flags.toInt(), info.rawAddress).toCInt()

public actual fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerAlarm(id.toInt(), itime.rawAddress, otime.rawAddress).toCInt()

public actual fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerAlarmR(id.toInt(), itime.rawAddress, otime.rawAddress).toCInt()

public actual fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerTimeout(id.toInt(), flags.toInt(), notify.rawAddress, ntime.rawAddress, otime.rawAddress).toCInt()

public actual fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoTimerTimeoutR(id.toInt(), flags.toInt(), notify.rawAddress, ntime.rawAddress, otime.rawAddress).toCInt()

public actual fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncTypeCreate(type.toInt(), sync.rawAddress, attr.rawAddress).toCInt()

public actual fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncTypeCreateR(type.toInt(), sync.rawAddress, attr.rawAddress).toCInt()

public actual fun syncDestroy(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncDestroy(sync.rawAddress).toCInt()

public actual fun syncDestroyR(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncDestroyR(sync.rawAddress).toCInt()

public actual fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncCtl(cmd.toInt(), sync.rawAddress, data.rawAddress).toCInt()

public actual fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncCtlR(cmd.toInt(), sync.rawAddress, data.rawAddress).toCInt()

public actual fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexEvent(sync.rawAddress, event.rawAddress).toCInt()

public actual fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexEventR(sync.rawAddress, event.rawAddress).toCInt()

public actual fun syncMutexLock(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexLock(sync.rawAddress).toCInt()

public actual fun syncMutexLockR(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexLockR(sync.rawAddress).toCInt()

public actual fun syncMutexUnlock(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexUnlock(sync.rawAddress).toCInt()

public actual fun syncMutexUnlockR(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexUnlockR(sync.rawAddress).toCInt()

public actual fun syncMutexRevive(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexRevive(sync.rawAddress).toCInt()

public actual fun syncMutexReviveR(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncMutexReviveR(sync.rawAddress).toCInt()

public actual fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncCondvarWait(sync.rawAddress, mutex.rawAddress).toCInt()

public actual fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncCondvarWaitR(sync.rawAddress, mutex.rawAddress).toCInt()

public actual fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncCondvarSignal(sync.rawAddress, all.toInt()).toCInt()

public actual fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncCondvarSignalR(sync.rawAddress, all.toInt()).toCInt()

public actual fun syncSemPost(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncSemPost(sync.rawAddress).toCInt()

public actual fun syncSemPostR(sync: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncSemPostR(sync.rawAddress).toCInt()

public actual fun syncSemWait(sync: MutPtr, tryto: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncSemWait(sync.rawAddress, tryto.toInt()).toCInt()

public actual fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoSyncSemWaitR(sync.rawAddress, tryto.toInt()).toCInt()

public actual fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockTime(id.toInt(), new.rawAddress, old.rawAddress).toCInt()

public actual fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockTimeR(id.toInt(), new.rawAddress, old.rawAddress).toCInt()

public actual fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockAdjust(id.toInt(), new.rawAddress, old.rawAddress).toCInt()

public actual fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockAdjustR(id.toInt(), new.rawAddress, old.rawAddress).toCInt()

public actual fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockPeriod(id.toInt(), new.rawAddress, old.rawAddress, reserved.toInt()).toCInt()

public actual fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockPeriodR(id.toInt(), new.rawAddress, old.rawAddress, reserved.toInt()).toCInt()

public actual fun clockId(pid: PidT, tid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockId(pid, tid.toInt()).toCInt()

public actual fun clockIdR(pid: PidT, tid: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoClockIdR(pid, tid.toInt()).toCInt()

public actual fun interruptMask(intr: CInt, id: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptMask(intr.toInt(), id.toInt()).toCInt()

public actual fun interruptUnmask(intr: CInt, id: CInt): CInt =
    UnixNtoNeutrinoJniBridge.libcUnixNtoNeutrinoInterruptUnmask(intr.toInt(), id.toInt()).toCInt()
