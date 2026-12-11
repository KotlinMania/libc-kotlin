@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternAccept4
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternClockNanosleep
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternClone
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternDup3
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEpollCreate
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEpollCreate1
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEpollCtl
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEpollPwait
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEpollWait
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEventfd
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEventfdRead
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternEventfdWrite
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFallocate
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFallocate64
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFanotifyInit
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFgetpos64
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFgetxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFlistxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFopen64
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFreadUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFremovexattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFsetxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternFtok
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternGetdtablesize
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternGetgrouplist
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternGethostid
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternGetspnamR
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternGetxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternInotifyAddWatch
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternInotifyInit
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternInotifyInit1
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternInotifyRmWatch
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternKlogctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternLcong48
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternLgetxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternListxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternLlistxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternLremovexattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternLsetxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternLutimes
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMkfifoat
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMkstemps
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqClose
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqGetattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqOpen
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqReceive
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqSend
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqSetattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqTimedreceive
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqTimedsend
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMqUnlink
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMrand48
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMsgctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMsgget
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMsgrcv
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternMsgsnd
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPersonality
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixFallocate
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixFallocate64
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixMadvise
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawn
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAddclose
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAdddup2
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAddopen
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsDestroy
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsInit
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrDestroy
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetflags
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetpgroup
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetschedparam
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetschedpolicy
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetsigdefault
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetsigmask
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrInit
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetflags
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetpgroup
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetschedparam
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetschedpolicy
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetsigdefault
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetsigmask
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnp
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternQuotactl
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternReadahead
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternReboot
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternRemapFilePages
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternRemovexattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSchedGetparam
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSchedGetscheduler
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSchedRrGetInterval
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSchedSetaffinity
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSchedSetparam
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSchedSetscheduler
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSeed48
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSemctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSemget
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSemop
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSendfile
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSendfile64
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSetfsgid
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSetfsuid
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSetns
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSetxattr
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternShmOpen
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternShmUnlink
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSigaltstack
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSignalfd
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSigtimedwait
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSigwaitinfo
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSplice
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSwapoff
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSwapon
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSync
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSyncFileRange
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSyncfs
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternSyscall
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternTee
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternTimerfdCreate
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternTimerfdGettime
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternTimerfdSettime
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternTmpfile64
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternUmount
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternUmount2
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternUnshare
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternVhangup
import io.github.kotlinmania.libc.unix.linuxlike.linux.cinterop.libcUnixLinuxlikeLinuxLinuxMainExternVmsplice
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externGetspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternGetspnamR(name.rawAddress.toCPointer<ByteVar>(), spbuf.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, spbufp.rawAddress.toCPointer<ByteVar>())

internal fun externMqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    libcUnixLinuxlikeLinuxLinuxMainExternMqOpen(name.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externMqClose(mqd: MqdT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMqClose(mqd)

internal fun externMqUnlink(name: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMqUnlink(name.rawAddress.toCPointer<ByteVar>())

internal fun externMqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternMqReceive(mqd, msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen, msgPrio.rawAddress.toCPointer<ByteVar>())

internal fun externMqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternMqTimedreceive(mqd, msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen, msgPrio.rawAddress.toCPointer<ByteVar>(), absTimeout.rawAddress.toCPointer<ByteVar>())

internal fun externMqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMqSend(mqd, msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen, msgPrio)

internal fun externMqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMqTimedsend(mqd, msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen, msgPrio, absTimeout.rawAddress.toCPointer<ByteVar>())

internal fun externMqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMqGetattr(mqd, attr.rawAddress.toCPointer<ByteVar>())

internal fun externMqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMqSetattr(mqd, newattr.rawAddress.toCPointer<ByteVar>(), oldattr.rawAddress.toCPointer<ByteVar>())

internal fun externMrand48(): CLong =
    libcUnixLinuxlikeLinuxLinuxMainExternMrand48()

internal fun externSeed48(xseed: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxLinuxMainExternSeed48(xseed.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externLcong48(p: MutPtr) {
    libcUnixLinuxlikeLinuxLinuxMainExternLcong48(p.rawAddress.toCPointer<ByteVar>())
}

internal fun externLutimes(file: ConstPtr, times: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternLutimes(file.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>())

internal fun externShmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag, mode)

internal fun externShmUnlink(name: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternShmUnlink(name.rawAddress.toCPointer<ByteVar>())

internal fun externFtok(pathname: ConstPtr, projId: CInt): KeyT =
    libcUnixLinuxlikeLinuxLinuxMainExternFtok(pathname.rawAddress.toCPointer<ByteVar>(), projId)

internal fun externSemget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSemget(key, nsems, semflag)

internal fun externSemop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSemop(semid, sops.rawAddress.toCPointer<ByteVar>(), nsops)

internal fun externSemctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSemctl(semid, semnum, cmd, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externMsgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMsgctl(msqid, cmd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externMsgget(key: KeyT, msgflg: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMsgget(key, msgflg)

internal fun externMsgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternMsgrcv(msqid, msgp.rawAddress.toCPointer<ByteVar>(), msgsz, msgtyp, msgflg)

internal fun externMsgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMsgsnd(msqid, msgp.rawAddress.toCPointer<ByteVar>(), msgsz, msgflg)

internal fun externFallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternFallocate(fd, mode, offset, len)

internal fun externPosixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixFallocate(fd, offset, len)

internal fun externReadahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternReadahead(fd, offset, count)

internal fun externGetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternGetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size)

internal fun externLgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternLgetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size)

internal fun externFgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternFgetxattr(filedes, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size)

internal fun externSetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externLsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternLsetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externFsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternFsetxattr(filedes, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externListxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternListxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size)

internal fun externLlistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternLlistxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size)

internal fun externFlistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternFlistxattr(filedes, list.rawAddress.toCPointer<ByteVar>(), size)

internal fun externRemovexattr(path: ConstPtr, name: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternRemovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())

internal fun externLremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternLremovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())

internal fun externFremovexattr(filedes: CInt, name: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternFremovexattr(filedes, name.rawAddress.toCPointer<ByteVar>())

internal fun externSignalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSignalfd(fd, mask.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externTimerfdCreate(clockid: ClockidT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternTimerfdCreate(clockid, flags)

internal fun externTimerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternTimerfdGettime(fd, currValue.rawAddress.toCPointer<ByteVar>())

internal fun externTimerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternTimerfdSettime(fd, flags, newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>())

internal fun externQuotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternQuotactl(cmd, special.rawAddress.toCPointer<ByteVar>(), id, data.rawAddress.toCPointer<ByteVar>())

internal fun externEpollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEpollPwait(epfd, events.rawAddress.toCPointer<ByteVar>(), maxevents, timeout, sigmask.rawAddress.toCPointer<ByteVar>())

internal fun externDup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternDup3(oldfd, newfd, flags)

internal fun externSigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSigtimedwait(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

internal fun externSigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSigwaitinfo(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>())

internal fun externAccept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternAccept4(fd, addr.rawAddress.toCPointer<ByteVar>(), len.rawAddress.toCPointer<ByteVar>(), flg)

internal fun externReboot(howTo: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternReboot(howTo)

internal fun externSetfsgid(gid: GidT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSetfsgid(gid)

internal fun externSetfsuid(uid: UidT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSetfsuid(uid)

internal fun externMkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMkfifoat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externSyncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSyncFileRange(fd, offset, nbytes, flags)

internal fun externPosixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixMadvise(addr.rawAddress.toCPointer<ByteVar>(), len, advice)

internal fun externRemapFilePages(addr: MutPtr, size: SizeT, prot: CInt, pgoff: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternRemapFilePages(addr.rawAddress.toCPointer<ByteVar>(), size, prot, pgoff, flags)

internal fun externMkstemps(template: MutPtr, suffixlen: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternMkstemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen)

internal fun externVhangup(): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternVhangup()

internal fun externSync() {
    libcUnixLinuxlikeLinuxLinuxMainExternSync()
}

internal fun externSyncfs(fd: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSyncfs(fd)

internal fun externSyscall(num: CLong, vararg variadicArgs: Long): CLong =
    libcUnixLinuxlikeLinuxLinuxMainExternSyscall(num, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSchedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSchedSetaffinity(pid, cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externEpollCreate(size: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEpollCreate(size)

internal fun externEpollCreate1(flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEpollCreate1(flags)

internal fun externEpollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEpollWait(epfd, events.rawAddress.toCPointer<ByteVar>(), maxevents, timeout)

internal fun externEpollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEpollCtl(epfd, op, fd, event.rawAddress.toCPointer<ByteVar>())

internal fun externUnshare(flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternUnshare(flags)

internal fun externUmount(target: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternUmount(target.rawAddress.toCPointer<ByteVar>())

internal fun externTee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternTee(fdIn, fdOut, len, flags)

internal fun externSplice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternSplice(fdIn, offIn.rawAddress.toCPointer<ByteVar>(), fdOut, offOut.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externEventfd(initval: CUint, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEventfd(initval, flags)

internal fun externEventfdRead(fd: CInt, value: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEventfdRead(fd, value.rawAddress.toCPointer<ByteVar>())

internal fun externEventfdWrite(fd: CInt, value: EventfdT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternEventfdWrite(fd, value)

internal fun externSchedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSchedRrGetInterval(pid, tp.rawAddress.toCPointer<ByteVar>())

internal fun externSchedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSchedSetparam(pid, param.rawAddress.toCPointer<ByteVar>())

internal fun externSetns(fd: CInt, nstype: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSetns(fd, nstype)

internal fun externSwapoff(path: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSwapoff(path.rawAddress.toCPointer<ByteVar>())

internal fun externVmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternVmsplice(fd, iov.rawAddress.toCPointer<ByteVar>(), nrSegs, flags)

internal fun externPersonality(persona: CUlong): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPersonality(persona)

internal fun externSchedGetparam(pid: PidT, param: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSchedGetparam(pid, param.rawAddress.toCPointer<ByteVar>())

internal fun externClone(cb: CloneCbCallback, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternClone(0L.toCPointer<ByteVar>(), childStack.rawAddress.toCPointer<ByteVar>(), flags, arg.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSchedGetscheduler(pid: PidT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSchedGetscheduler(pid)

internal fun externClockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternClockNanosleep(clkId, flags, rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>())

internal fun externUmount2(target: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternUmount2(target.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externSwapon(path: ConstPtr, swapflags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSwapon(path.rawAddress.toCPointer<ByteVar>(), swapflags)

internal fun externSchedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSchedSetscheduler(pid, policy, param.rawAddress.toCPointer<ByteVar>())

internal fun externSendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternSendfile(outFd, inFd, offset.rawAddress.toCPointer<ByteVar>(), count)

internal fun externSigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>())

internal fun externGetdtablesize(): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternGetdtablesize()

internal fun externGetgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternGetgrouplist(user.rawAddress.toCPointer<ByteVar>(), group, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawn(pid.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnp(pid.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrInit(attr: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrDestroy(attr: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetflags(attr.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externPosixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externPosixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externPosixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsInit(actions: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsInit(actions.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsDestroy(actions.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAddopen(actions.rawAddress.toCPointer<ByteVar>(), fd, path.rawAddress.toCPointer<ByteVar>(), oflag, mode)

internal fun externPosixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAddclose(actions.rawAddress.toCPointer<ByteVar>(), fd)

internal fun externPosixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAdddup2(actions.rawAddress.toCPointer<ByteVar>(), fd, newfd)

internal fun externFreadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternFreadUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externInotifyRmWatch(fd: CInt, wd: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternInotifyRmWatch(fd, wd)

internal fun externInotifyInit(): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternInotifyInit()

internal fun externInotifyInit1(flags: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternInotifyInit1(flags)

internal fun externInotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternInotifyAddWatch(fd, path.rawAddress.toCPointer<ByteVar>(), mask)

internal fun externFanotifyInit(flags: CUint, eventFFlags: CUint): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternFanotifyInit(flags, eventFFlags)

internal fun externGethostid(): CLong =
    libcUnixLinuxlikeLinuxLinuxMainExternGethostid()

internal fun externKlogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternKlogctl(syslogType, bufp.rawAddress.toCPointer<ByteVar>(), len)

internal fun externFallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternFallocate64(fd, mode, offset, len)

internal fun externFgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternFgetpos64(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externFopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxLinuxMainExternFopen64(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPosixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixLinuxlikeLinuxLinuxMainExternPosixFallocate64(fd, offset, len)

internal fun externSendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    libcUnixLinuxlikeLinuxLinuxMainExternSendfile64(outFd, inFd, offset.rawAddress.toCPointer<ByteVar>(), count)

internal fun externTmpfile64(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxLinuxMainExternTmpfile64()?.toLong() ?: 0L)
