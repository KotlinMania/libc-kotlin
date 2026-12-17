@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelConnectAttr
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelCreate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelCreateExt
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelCreatePulsePool
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelCreateR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoChannelDestroyR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClientInfoExtFree
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockAdjust
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockAdjustR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockId
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockIdR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockPeriod
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockPeriodR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockTime
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoClockTimeR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectAttach
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectAttachR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectClientInfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectClientInfoAble
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectClientInfoExt
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectClientInfoExtraArgs
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectClientInfoExtraArgsR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectClientInfoR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectDetach
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectDetachR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectFlags
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectFlagsR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectServerInfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoConnectServerInfoR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptAttach
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptAttachArray
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptAttachArrayR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptAttachEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptAttachEventR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptAttachR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptCharacteristic
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptCharacteristicR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptDetach
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptDetachR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptHookIdle
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptHookIdle2
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptHookOverdriveEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptHookTrace
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptMask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptUnmask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptWait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoInterruptWaitR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgCurrent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgCurrentR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgDeliverEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgDeliverEventR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgError
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgErrorR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgInfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgInfoR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgKeyData
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgKeyDataR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgPause
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgPauseR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgRead
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReadR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReadiov
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReadiovR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReadv
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReadvR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceive
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceiveAsync
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceiveAsyncGbl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceivePulse
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceivePulseR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceivePulsev
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceivePulsevR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceiveR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceivev
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReceivevR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgRegisterEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgRegisterEventR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReply
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReplyR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReplyv
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgReplyvR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSend
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendAsync
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendAsyncGbl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendPulse
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendPulsePtr
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendPulsePtrR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendPulseR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendnc
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendncR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendsv
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendsvR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendsvnc
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendsvncR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendv
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvnc
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvncR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvs
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvsR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvsnc
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgSendvsncR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgUnregisterEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgUnregisterEventR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgVerifyEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgVerifyEventR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgWrite
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgWriteR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgWritev
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoMsgWritevR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedCtl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedCtlR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedGet
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedGetCpuNum
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedGetR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedInfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedInfoR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedJobCreate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedJobCreateR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedJobDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedJobDestroyR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedSet
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedSetR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedWaypoint
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedWaypointR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedYield
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSchedYieldR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalAction
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalActionR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalFault
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalKill
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalKillR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalKillSigval
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalKillSigvalR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalProcmask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalProcmaskR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalReturn
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalSuspend
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalSuspendR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalWaitinfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalWaitinfoMask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalWaitinfoMaskR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSignalWaitinfoR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncCondvarSignal
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncCondvarSignalR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncCondvarWait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncCondvarWaitR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncCtl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncCtlR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncDestroyR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexEvent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexEventR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexLock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexLockR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexRevive
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexReviveR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexUnlock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncMutexUnlockR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncSemPost
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncSemPostR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncSemWait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncSemWaitR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncTypeCreate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoSyncTypeCreateR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCancel
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCancelR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCreate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCreateR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCtl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCtlExt
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCtlExtR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadCtlR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadDestroyR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadDetach
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadDetachR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadJoin
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoThreadJoinR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerAlarm
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerAlarmR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerCreate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerCreateR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerDestroyR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerInfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerInfoR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerSettime
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerSettimeR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerTimeout
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNeutrinoTimerTimeoutR
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun channelCreate(flags: CUint): CInt =
    libcUnixNtoNeutrinoChannelCreate(flags.toUInt()).toCInt()

public actual fun channelCreateR(flags: CUint): CInt =
    libcUnixNtoNeutrinoChannelCreateR(flags.toUInt()).toCInt()

public actual fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt =
    libcUnixNtoNeutrinoChannelCreatePulsePool(flags.toUInt(), config.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: Usize, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt =
    libcUnixNtoNeutrinoChannelCreateExt(flags.toUInt(), mode, bufsize.toULong(), maxnumbuf.toUInt(), ev.rawAddress.toCPointer<ByteVar>(), cred.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun channelDestroy(chid: CInt): CInt =
    libcUnixNtoNeutrinoChannelDestroy(chid.toInt()).toCInt()

public actual fun channelDestroyR(chid: CInt): CInt =
    libcUnixNtoNeutrinoChannelDestroyR(chid.toInt()).toCInt()

public actual fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    libcUnixNtoNeutrinoConnectAttach(nd, pid, chid.toInt(), index.toUInt(), flags.toInt()).toCInt()

public actual fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    libcUnixNtoNeutrinoConnectAttachR(nd, pid, chid.toInt(), index.toUInt(), flags.toInt()).toCInt()

public actual fun connectDetach(coid: CInt): CInt =
    libcUnixNtoNeutrinoConnectDetach(coid.toInt()).toCInt()

public actual fun connectDetachR(coid: CInt): CInt =
    libcUnixNtoNeutrinoConnectDetachR(coid.toInt()).toCInt()

public actual fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoConnectServerInfo(pid, coid.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoConnectServerInfoR(pid, coid.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    libcUnixNtoNeutrinoConnectClientInfoExtraArgs(scoid.toInt(), infoPp.rawAddress.toCPointer<ByteVar>(), ngroups.toInt(), abilities.rawAddress.toCPointer<ByteVar>(), nable.toInt(), typeId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(scoid.toInt(), infoPp.rawAddress.toCPointer<ByteVar>(), ngroups.toInt(), abilities.rawAddress.toCPointer<ByteVar>(), nable.toInt(), typeId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    libcUnixNtoNeutrinoConnectClientInfo(scoid.toInt(), info.rawAddress.toCPointer<ByteVar>(), ngroups.toInt()).toCInt()

public actual fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    libcUnixNtoNeutrinoConnectClientInfoR(scoid.toInt(), info.rawAddress.toCPointer<ByteVar>(), ngroups.toInt()).toCInt()

public actual fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt =
    libcUnixNtoNeutrinoConnectClientInfoExt(scoid.toInt(), infoPp.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun clientInfoExtFree(infoPp: MutPtr): CInt =
    libcUnixNtoNeutrinoClientInfoExtFree(infoPp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt =
    libcUnixNtoNeutrinoConnectClientInfoAble(scoid.toInt(), infoPp.rawAddress.toCPointer<ByteVar>(), flags.toInt(), abilities.rawAddress.toCPointer<ByteVar>(), nable.toInt()).toCInt()

public actual fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    libcUnixNtoNeutrinoConnectFlags(pid, coid.toInt(), mask.toUInt(), bits.toUInt()).toCInt()

public actual fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    libcUnixNtoNeutrinoConnectFlagsR(pid, coid.toInt(), mask.toUInt(), bits.toUInt()).toCInt()

public actual fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt =
    libcUnixNtoNeutrinoChannelConnectAttr(id.toUInt(), oldAttr.rawAddress.toCPointer<ByteVar>(), newAttr.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSend(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendR(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendnc(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendncR(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendsv(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendsvR(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendsvnc(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendsvncR(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvs(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvsR(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvsnc(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvsncR(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong()).toCLong()

public actual fun msgSendv(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendv(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvR(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvnc(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    libcUnixNtoNeutrinoMsgSendvncR(coid.toInt(), siov.rawAddress.toCPointer<ByteVar>(), sparts.toULong(), riov.rawAddress.toCPointer<ByteVar>(), rparts.toULong()).toCLong()

public actual fun msgReceive(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceive(chid.toInt(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceiveR(chid.toInt(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceivev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceivev(chid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceivevR(chid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceivePulse(chid.toInt(), pulse.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceivePulseR(chid.toInt(), pulse.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceivePulsev(chid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgReceivePulsevR(chid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    libcUnixNtoNeutrinoMsgReply(rcvid.toInt(), status.toLong(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong()).toCInt()

public actual fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    libcUnixNtoNeutrinoMsgReplyR(rcvid.toInt(), status.toLong(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong()).toCInt()

public actual fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    libcUnixNtoNeutrinoMsgReplyv(rcvid.toInt(), status.toLong(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong()).toCInt()

public actual fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    libcUnixNtoNeutrinoMsgReplyvR(rcvid.toInt(), status.toLong(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong()).toCInt()

public actual fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    libcUnixNtoNeutrinoMsgReadiov(rcvid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), offset.toULong(), flags.toInt()).toIsize()

public actual fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    libcUnixNtoNeutrinoMsgReadiovR(rcvid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), offset.toULong(), flags.toInt()).toIsize()

public actual fun msgRead(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgRead(rcvid.toInt(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), offset.toULong()).toIsize()

public actual fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgReadR(rcvid.toInt(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), offset.toULong()).toIsize()

public actual fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgReadv(rcvid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), offset.toULong()).toIsize()

public actual fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgReadvR(rcvid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), offset.toULong()).toIsize()

public actual fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgWrite(rcvid.toInt(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), offset.toULong()).toIsize()

public actual fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgWriteR(rcvid.toInt(), msg.rawAddress.toCPointer<ByteVar>(), bytes.toULong(), offset.toULong()).toIsize()

public actual fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgWritev(rcvid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), offset.toULong()).toIsize()

public actual fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    libcUnixNtoNeutrinoMsgWritevR(rcvid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toULong(), offset.toULong()).toIsize()

public actual fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    libcUnixNtoNeutrinoMsgSendPulse(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    libcUnixNtoNeutrinoMsgSendPulseR(coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgSendPulsePtr(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgSendPulsePtrR(coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt =
    libcUnixNtoNeutrinoMsgDeliverEvent(rcvid.toInt(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt =
    libcUnixNtoNeutrinoMsgDeliverEventR(rcvid.toInt(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt =
    libcUnixNtoNeutrinoMsgVerifyEvent(rcvid.toInt(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt =
    libcUnixNtoNeutrinoMsgVerifyEventR(rcvid.toInt(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt =
    libcUnixNtoNeutrinoMsgRegisterEvent(event.rawAddress.toCPointer<ByteVar>(), coid.toInt()).toCInt()

public actual fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt =
    libcUnixNtoNeutrinoMsgRegisterEventR(event.rawAddress.toCPointer<ByteVar>(), coid.toInt()).toCInt()

public actual fun msgUnregisterEvent(event: ConstPtr): CInt =
    libcUnixNtoNeutrinoMsgUnregisterEvent(event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgUnregisterEventR(event: ConstPtr): CInt =
    libcUnixNtoNeutrinoMsgUnregisterEventR(event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgInfo(rcvid: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgInfo(rcvid.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgInfoR(rcvid: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoMsgInfoR(rcvid.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    libcUnixNtoNeutrinoMsgKeyData(rcvid.toInt(), oper.toInt(), key, newkey.rawAddress.toCPointer<ByteVar>(), iov.rawAddress.toCPointer<ByteVar>(), parts.toInt()).toCInt()

public actual fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    libcUnixNtoNeutrinoMsgKeyDataR(rcvid.toInt(), oper.toInt(), key, newkey.rawAddress.toCPointer<ByteVar>(), iov.rawAddress.toCPointer<ByteVar>(), parts.toInt()).toCInt()

public actual fun msgError(rcvid: CInt, err: CInt): CInt =
    libcUnixNtoNeutrinoMsgError(rcvid.toInt(), err.toInt()).toCInt()

public actual fun msgErrorR(rcvid: CInt, err: CInt): CInt =
    libcUnixNtoNeutrinoMsgErrorR(rcvid.toInt(), err.toInt()).toCInt()

public actual fun msgCurrent(rcvid: CInt): CInt =
    libcUnixNtoNeutrinoMsgCurrent(rcvid.toInt()).toCInt()

public actual fun msgCurrentR(rcvid: CInt): CInt =
    libcUnixNtoNeutrinoMsgCurrentR(rcvid.toInt()).toCInt()

public actual fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: Usize, msgPrio: CUint): CInt =
    libcUnixNtoNeutrinoMsgSendAsyncGbl(coid.toInt(), smsg.rawAddress.toCPointer<ByteVar>(), sbytes.toULong(), msgPrio.toUInt()).toCInt()

public actual fun msgSendAsync(coid: CInt): CInt =
    libcUnixNtoNeutrinoMsgSendAsync(coid.toInt()).toCInt()

public actual fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: Usize, info: MutPtr, coid: CInt): CInt =
    libcUnixNtoNeutrinoMsgReceiveAsyncGbl(chid.toInt(), rmsg.rawAddress.toCPointer<ByteVar>(), rbytes.toULong(), info.rawAddress.toCPointer<ByteVar>(), coid.toInt()).toCInt()

public actual fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt =
    libcUnixNtoNeutrinoMsgReceiveAsync(chid.toInt(), iov.rawAddress.toCPointer<ByteVar>(), parts.toUInt()).toCInt()

public actual fun msgPause(rcvid: CInt, cookie: CUint): CInt =
    libcUnixNtoNeutrinoMsgPause(rcvid.toInt(), cookie.toUInt()).toCInt()

public actual fun msgPauseR(rcvid: CInt, cookie: CUint): CInt =
    libcUnixNtoNeutrinoMsgPauseR(rcvid.toInt(), cookie.toUInt()).toCInt()

public actual fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    libcUnixNtoNeutrinoSignalKill(nd, pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    libcUnixNtoNeutrinoSignalKillR(nd, pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    libcUnixNtoNeutrinoSignalKillSigval(nd, pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    libcUnixNtoNeutrinoSignalKillSigvalR(nd, pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalReturn(info: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalReturn(info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: Usize): CInt =
    libcUnixNtoNeutrinoSignalFault(sigcode.toUInt(), regs.rawAddress.toCPointer<ByteVar>(), refaddr.toULong()).toCInt()

public actual fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalAction(pid, sigstub.rawAddress.toCPointer<ByteVar>(), signo.toInt(), act.rawAddress.toCPointer<ByteVar>(), oact.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalActionR(pid, sigstub.rawAddress.toCPointer<ByteVar>(), signo.toInt(), act.rawAddress.toCPointer<ByteVar>(), oact.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalProcmask(pid, tid.toInt(), how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalProcmaskR(pid, tid.toInt(), how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalSuspend(set: ConstPtr): CInt =
    libcUnixNtoNeutrinoSignalSuspend(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalSuspendR(set: ConstPtr): CInt =
    libcUnixNtoNeutrinoSignalSuspendR(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalWaitinfo(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt =
    libcUnixNtoNeutrinoSignalWaitinfoR(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    libcUnixNtoNeutrinoSignalWaitinfoMask(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    libcUnixNtoNeutrinoSignalWaitinfoMaskR(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    libcUnixNtoNeutrinoThreadCreate(pid, func.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    libcUnixNtoNeutrinoThreadCreateR(pid, func.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadDestroy(tid.toInt(), priority.toInt(), status.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadDestroyR(tid.toInt(), priority.toInt(), status.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadDetach(tid: CInt): CInt =
    libcUnixNtoNeutrinoThreadDetach(tid.toInt()).toCInt()

public actual fun threadDetachR(tid: CInt): CInt =
    libcUnixNtoNeutrinoThreadDetachR(tid.toInt()).toCInt()

public actual fun threadJoin(tid: CInt, status: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadJoin(tid.toInt(), status.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadJoinR(tid: CInt, status: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadJoinR(tid.toInt(), status.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCancel(tid: CInt, canstub: CFnPtr): CInt =
    libcUnixNtoNeutrinoThreadCancel(tid.toInt(), canstub.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt =
    libcUnixNtoNeutrinoThreadCancelR(tid.toInt(), canstub.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCtl(cmd: CInt, data: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadCtl(cmd.toInt(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCtlR(cmd: CInt, data: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadCtlR(cmd.toInt(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadCtlExt(pid, tid.toInt(), cmd.toInt(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    libcUnixNtoNeutrinoThreadCtlExtR(pid, tid.toInt(), cmd.toInt(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptHookTrace((handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptHookIdle((handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptHookIdle2((handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptHookOverdriveEvent(event.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptAttachEvent(intr.toInt(), event.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptAttachEventR(intr.toInt(), event.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptAttach(intr.toInt(), (handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), area.rawAddress.toCPointer<ByteVar>(), size.toInt(), flags.toUInt()).toCInt()

public actual fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptAttachR(intr.toInt(), (handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), area.rawAddress.toCPointer<ByteVar>(), size.toInt(), flags.toUInt()).toCInt()

public actual fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptAttachArray(intr.toInt(), (handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), area.rawAddress.toCPointer<ByteVar>(), size.toInt(), flags.toUInt()).toCInt()

public actual fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    libcUnixNtoNeutrinoInterruptAttachArrayR(intr.toInt(), (handler?.rawAddress ?: 0L).toCPointer<ByteVar>(), area.rawAddress.toCPointer<ByteVar>(), size.toInt(), flags.toUInt()).toCInt()

public actual fun interruptDetach(id: CInt): CInt =
    libcUnixNtoNeutrinoInterruptDetach(id.toInt()).toCInt()

public actual fun interruptDetachR(id: CInt): CInt =
    libcUnixNtoNeutrinoInterruptDetachR(id.toInt()).toCInt()

public actual fun interruptWait(flags: CInt, timeout: ConstPtr): CInt =
    libcUnixNtoNeutrinoInterruptWait(flags.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt =
    libcUnixNtoNeutrinoInterruptWaitR(flags.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoInterruptCharacteristic(type.toInt(), id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoInterruptCharacteristicR(type.toInt(), id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedGet(pid, tid.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedGetR(pid, tid.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetCpuNum(): CUint =
    libcUnixNtoNeutrinoSchedGetCpuNum().toCUint()

public actual fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    libcUnixNtoNeutrinoSchedSet(pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    libcUnixNtoNeutrinoSchedSetR(pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedInfo(pid, algorithm.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedInfoR(pid, algorithm.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedYield(): CInt =
    libcUnixNtoNeutrinoSchedYield().toCInt()

public actual fun schedYieldR(): CInt =
    libcUnixNtoNeutrinoSchedYieldR().toCInt()

public actual fun schedCtl(cmd: CInt, data: MutPtr, length: Usize): CInt =
    libcUnixNtoNeutrinoSchedCtl(cmd.toInt(), data.rawAddress.toCPointer<ByteVar>(), length.toULong()).toCInt()

public actual fun schedCtlR(cmd: CInt, data: MutPtr, length: Usize): CInt =
    libcUnixNtoNeutrinoSchedCtlR(cmd.toInt(), data.rawAddress.toCPointer<ByteVar>(), length.toULong()).toCInt()

public actual fun schedJobCreate(job: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedJobCreate(job.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedJobCreateR(job: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedJobCreateR(job.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedJobDestroy(job: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedJobDestroy(job.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedJobDestroyR(job: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedJobDestroyR(job.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedWaypoint(job.rawAddress.toCPointer<ByteVar>(), new.rawAddress.toCPointer<ByteVar>(), max.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoSchedWaypointR(job.rawAddress.toCPointer<ByteVar>(), new.rawAddress.toCPointer<ByteVar>(), max.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerCreate(id: ClockidT, notify: ConstPtr): CInt =
    libcUnixNtoNeutrinoTimerCreate(id.toInt(), notify.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt =
    libcUnixNtoNeutrinoTimerCreateR(id.toInt(), notify.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerDestroy(id: TimerT): CInt =
    libcUnixNtoNeutrinoTimerDestroy(id.toInt()).toCInt()

public actual fun timerDestroyR(id: TimerT): CInt =
    libcUnixNtoNeutrinoTimerDestroyR(id.toInt()).toCInt()

public actual fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerSettime(id.toInt(), flags.toInt(), itime.rawAddress.toCPointer<ByteVar>(), oitime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerSettimeR(id.toInt(), flags.toInt(), itime.rawAddress.toCPointer<ByteVar>(), oitime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerInfo(pid, id.toInt(), flags.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerInfoR(pid, id.toInt(), flags.toInt(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerAlarm(id.toInt(), itime.rawAddress.toCPointer<ByteVar>(), otime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerAlarmR(id.toInt(), itime.rawAddress.toCPointer<ByteVar>(), otime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerTimeout(id.toInt(), flags.toInt(), notify.rawAddress.toCPointer<ByteVar>(), ntime.rawAddress.toCPointer<ByteVar>(), otime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    libcUnixNtoNeutrinoTimerTimeoutR(id.toInt(), flags.toInt(), notify.rawAddress.toCPointer<ByteVar>(), ntime.rawAddress.toCPointer<ByteVar>(), otime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    libcUnixNtoNeutrinoSyncTypeCreate(type.toUInt(), sync.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    libcUnixNtoNeutrinoSyncTypeCreateR(type.toUInt(), sync.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncDestroy(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncDestroy(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncDestroyR(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncDestroyR(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncCtl(cmd.toInt(), sync.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncCtlR(cmd.toInt(), sync.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexEvent(sync.rawAddress.toCPointer<ByteVar>(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexEventR(sync.rawAddress.toCPointer<ByteVar>(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexLock(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexLock(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexLockR(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexLockR(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexUnlock(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexUnlock(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexUnlockR(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexUnlockR(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexRevive(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexRevive(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncMutexReviveR(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncMutexReviveR(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncCondvarWait(sync.rawAddress.toCPointer<ByteVar>(), mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncCondvarWaitR(sync.rawAddress.toCPointer<ByteVar>(), mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt =
    libcUnixNtoNeutrinoSyncCondvarSignal(sync.rawAddress.toCPointer<ByteVar>(), all.toInt()).toCInt()

public actual fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt =
    libcUnixNtoNeutrinoSyncCondvarSignalR(sync.rawAddress.toCPointer<ByteVar>(), all.toInt()).toCInt()

public actual fun syncSemPost(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncSemPost(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncSemPostR(sync: MutPtr): CInt =
    libcUnixNtoNeutrinoSyncSemPostR(sync.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syncSemWait(sync: MutPtr, tryto: CInt): CInt =
    libcUnixNtoNeutrinoSyncSemWait(sync.rawAddress.toCPointer<ByteVar>(), tryto.toInt()).toCInt()

public actual fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt =
    libcUnixNtoNeutrinoSyncSemWaitR(sync.rawAddress.toCPointer<ByteVar>(), tryto.toInt()).toCInt()

public actual fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoClockTime(id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoClockTimeR(id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoClockAdjust(id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    libcUnixNtoNeutrinoClockAdjustR(id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    libcUnixNtoNeutrinoClockPeriod(id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>(), reserved.toInt()).toCInt()

public actual fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    libcUnixNtoNeutrinoClockPeriodR(id.toInt(), new.rawAddress.toCPointer<ByteVar>(), old.rawAddress.toCPointer<ByteVar>(), reserved.toInt()).toCInt()

public actual fun clockId(pid: PidT, tid: CInt): CInt =
    libcUnixNtoNeutrinoClockId(pid, tid.toInt()).toCInt()

public actual fun clockIdR(pid: PidT, tid: CInt): CInt =
    libcUnixNtoNeutrinoClockIdR(pid, tid.toInt()).toCInt()

public actual fun interruptMask(intr: CInt, id: CInt): CInt =
    libcUnixNtoNeutrinoInterruptMask(intr.toInt(), id.toInt()).toCInt()

public actual fun interruptUnmask(intr: CInt, id: CInt): CInt =
    libcUnixNtoNeutrinoInterruptUnmask(intr.toInt(), id.toInt()).toCInt()
