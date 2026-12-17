@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAbs
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioCancel
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioError
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioFsync
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioRead
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioReturn
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioSuspend
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAioWrite
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoAtexitExternCxaAtexit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoBind
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoClearenv
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoClockGetcpuclockid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoClockGetres
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoClockGettime
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoClockNanosleep
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoClockSettime
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoCtermid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoDaemon
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoDircntl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoDirfd
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoDlIteratePhdr
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoEndgrent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoEndpwent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoEndspent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoExecvpe
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoFaccessat
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoFdatasync
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoForkpty
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoFreeifaddrs
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoFtok
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoFutimens
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetAtexitExternDSOHANDLE
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetErrnoPtr
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetSYSPAGEPTR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetdomainname
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetdtablesize
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetgrent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetgrgid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetgrgidR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetgrnam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetgrnamR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetgrouplist
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetifaddrs
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetitimer
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetnameinfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetpeereid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetpriority
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetpwent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetpwentR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetpwnamR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetpwuidR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGetrlimit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGettid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGettimeofday
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGlob
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoGlobfree
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoIfFreenameindex
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoIfNameindex
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoInitgroups
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoInotifyAddWatch
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoInotifyInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoInotifyRmWatch
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoIoctl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoLabs
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoLioListio
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoLoginTty
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMallinfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMallopt
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMemalign
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMemsetS
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMkfifoat
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMknodat
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMkostemp
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMkostemps
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMkstemps
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMount
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMprotect
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqClose
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqGetattr
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqNotify
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqOpen
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqReceive
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqSend
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqSetattr
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqTimedreceive
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqTimedsend
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMqUnlink
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMsync
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoMyThreadExit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoNlLanginfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoOpenpty
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPopen
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixFadvise
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixFallocate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixMadvise
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawn
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnFileActionsAddclose
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnFileActionsAdddup2
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnFileActionsAddopen
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnFileActionsDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnFileActionsInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrGetflags
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrGetpgroup
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrGetschedparam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrGetschedpolicy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrGetsigdefault
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrGetsigmask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrSetflags
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrSetpgroup
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrSetschedparam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrSetschedpolicy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrSetsigdefault
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnattrSetsigmask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPosixSpawnp
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadAtfork
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadAttrGetguardsize
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadAttrGetstack
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadAttrSetguardsize
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierWait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierattrDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierattrGetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierattrInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadBarrierattrSetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadCancel
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadCondattrGetclock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadCondattrGetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadCondattrSetclock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadCondattrSetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadCreate
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadGetcpuclockid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadGetnameNp
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadGetschedparam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadKill
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadMutexConsistent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadMutexTimedlock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadMutexattrGetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadMutexattrGetrobust
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadMutexattrSetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadMutexattrSetrobust
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadRwlockattrGetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadRwlockattrSetpshared
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSetnameNp
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSetschedparam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSetschedprio
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSigmask
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSpinDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSpinInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSpinLock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSpinTrylock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPthreadSpinUnlock
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoPtsnameR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRand
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoReadv
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRecvfrom
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRecvmmsg
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRecvmsg
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRegcomp
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRegerror
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRegexec
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoRegfree
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedGetparam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedGetscheduler
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedRrGetInterval
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedSetparam
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSchedSetscheduler
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSeekdir
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemClose
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemDestroy
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemGetvalue
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemInit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemOpen
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemTimedwait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSemUnlink
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSendmmsg
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSendmsg
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetSYSPAGEPTR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetdomainname
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetgrent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetgroups
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSethostname
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetitimer
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetpriority
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetpwent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetrlimit
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSetspent
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSettimeofday
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoShmOpen
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoShmUnlink
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSigsuspend
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSigtimedwait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSigwait
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSigwaitinfo
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSrand
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoStrerrorR
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSync
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoSysctl
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoTelldir
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoUmount
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoUname
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoUtimensat
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoWait4
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoWaitid
import io.github.kotlinmania.libc.unix.nto.cinterop.libcUnixNtoWritev
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.get
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual var SYSPAGE_PTR: MutPtr
    get() = MutPtr(libcUnixNtoGetSYSPAGEPTR()?.toLong() ?: 0L)
    set(value) {
        libcUnixNtoSetSYSPAGEPTR(value.rawAddress.toCPointer<ByteVar>())
    }

internal actual val atexitExternDSO_HANDLE: MutPtr
    get() = MutPtr(libcUnixNtoGetAtexitExternDSOHANDLE()?.toLong() ?: 0L)

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    libcUnixNtoSendmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toUInt()).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    libcUnixNtoRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toUInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    libcUnixNtoSemDestroy(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixNtoSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared.toInt(), value.toUInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    libcUnixNtoFdatasync(fd.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    libcUnixNtoGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    libcUnixNtoSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixNtoMkfifoat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode).toCInt()

public actual fun mknodat(fd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixNtoMknodat(fd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode, dev).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixNtoClockGetres(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixNtoClockGettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    libcUnixNtoClockSettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    libcUnixNtoClockGetcpuclockid(pid, clkId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcUnixNtoPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixNtoMemalign(align.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    libcUnixNtoSetgroups(ngroups.toInt(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    libcUnixNtoPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixNtoFutimens(fd.toInt(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(libcUnixNtoNlLanginfo(item.toInt())?.toLong() ?: 0L)

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixNtoUtimensat(dirfd.toInt(), path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag.toInt()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    libcUnixNtoPthreadCondattrGetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcUnixNtoPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.toInt()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixNtoPthreadCondattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixNtoPthreadMutexattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    libcUnixNtoPthreadRwlockattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    libcUnixNtoPthreadRwlockattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), value.toInt()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): MutPtr =
    MutPtr(libcUnixNtoPtsnameR(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong())?.toLong() ?: 0L)

public actual fun clearenv(): CInt =
    libcUnixNtoClearenv().toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixNtoWaitid(idtype.toUInt(), id.toInt(), infop.rawAddress.toCPointer<ByteVar>(), options.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    libcUnixNtoWait4(pid, status.rawAddress.toCPointer<ByteVar>(), options.toInt(), rusage.rawAddress.toCPointer<ByteVar>())

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixNtoExecvpe(file.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    libcUnixNtoGetifaddrs(ifap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    libcUnixNtoFreeifaddrs(ifa.rawAddress.toCPointer<ByteVar>())
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    libcUnixNtoBind(socket.toInt(), address.rawAddress.toCPointer<ByteVar>(), addressLen).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixNtoWritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixNtoReadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    libcUnixNtoSendmsg(fd.toInt(), msg.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    libcUnixNtoRecvmsg(fd.toInt(), msg.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    libcUnixNtoOpenpty(amaster.rawAddress.toCPointer<ByteVar>(), aslave.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    libcUnixNtoForkpty(amaster.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

public actual fun loginTty(fd: CInt): CInt =
    libcUnixNtoLoginTty(fd.toInt()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    libcUnixNtoUname(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    libcUnixNtoGetpeereid(socket.toInt(), euid.rawAddress.toCPointer<ByteVar>(), egid.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixNtoStrerrorR(errnum.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun abs(i: CInt): CInt =
    libcUnixNtoAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    libcUnixNtoLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    libcUnixNtoRand().toCInt()

public actual fun srand(seed: CUint) {
    libcUnixNtoSrand(seed.toUInt())
}

public actual fun setpwent() {
    libcUnixNtoSetpwent()
}

public actual fun endpwent() {
    libcUnixNtoEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr(libcUnixNtoGetpwent()?.toLong() ?: 0L)

public actual fun setgrent() {
    libcUnixNtoSetgrent()
}

public actual fun endgrent() {
    libcUnixNtoEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(libcUnixNtoGetgrent()?.toLong() ?: 0L)

public actual fun setspent() {
    libcUnixNtoSetspent()
}

public actual fun endspent() {
    libcUnixNtoEndspent()
}

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixNtoShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    libcUnixNtoFtok(pathname.rawAddress.toCPointer<ByteVar>(), projId.toInt()).toCUint()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixNtoMprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    libcUnixNtoPosixFallocate(fd.toInt(), offset, len).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    libcUnixNtoMkostemp(template.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    libcUnixNtoMkostemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    libcUnixNtoSigtimedwait(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    libcUnixNtoSigwaitinfo(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    libcUnixNtoPthreadSetschedprio(native.toInt(), priority.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(libcUnixNtoIfNameindex()?.toLong() ?: 0L)

public actual fun ifFreenameindex(ptr: MutPtr) {
    libcUnixNtoIfFreenameindex(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    libcUnixNtoGlob(pattern.rawAddress.toCPointer<ByteVar>(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toCPointer<ByteVar>(), pglob.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    libcUnixNtoGlobfree(pglob.rawAddress.toCPointer<ByteVar>())
}

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixNtoPosixMadvise(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), advice.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    libcUnixNtoShmUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    libcUnixNtoSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    libcUnixNtoTelldir(dirp.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixNtoMsync(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcUnixNtoRecvfrom(socket.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    libcUnixNtoMkstemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    libcUnixNtoGetdomainname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    libcUnixNtoSetdomainname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun sync() {
    libcUnixNtoSync()
}

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcUnixNtoPthreadGetschedparam(native.toInt(), policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun umount(target: ConstPtr, flags: CInt): CInt =
    libcUnixNtoUmount(target.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    libcUnixNtoSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    libcUnixNtoSettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    libcUnixNtoSchedRrGetInterval(pid, tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixNtoSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixNtoSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcUnixNtoSchedSetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mount(specialDevice: ConstPtr, mountDirectory: ConstPtr, flags: CInt, mountType: ConstPtr, mountData: ConstPtr, mountDatalen: CInt): CInt =
    libcUnixNtoMount(specialDevice.rawAddress.toCPointer<ByteVar>(), mountDirectory.rawAddress.toCPointer<ByteVar>(), flags.toInt(), mountType.rawAddress.toCPointer<ByteVar>(), mountData.rawAddress.toCPointer<ByteVar>(), mountDatalen.toInt()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    libcUnixNtoSchedGetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    libcUnixNtoPthreadMutexConsistent(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    libcUnixNtoPthreadMutexTimedlock(lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcUnixNtoPthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    libcUnixNtoPthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    libcUnixNtoPthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    libcUnixNtoPthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    libcUnixNtoPthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    libcUnixNtoPthreadBarrierattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    libcUnixNtoPthreadBarrierattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixNtoPthreadBarrierattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixNtoPthreadBarrierattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    libcUnixNtoPthreadBarrierInit(barrier.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), count.toUInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    libcUnixNtoPthreadBarrierDestroy(barrier.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    libcUnixNtoPthreadBarrierWait(barrier.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    libcUnixNtoSchedGetscheduler(pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixNtoClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    libcUnixNtoPthreadAttrGetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    libcUnixNtoPthreadAttrSetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.toULong()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    libcUnixNtoSethostname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    libcUnixNtoSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixNtoPthreadCondattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcUnixNtoPthreadSetschedparam(native.toInt(), policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcUnixNtoSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    libcUnixNtoSigsuspend(mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNtoGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    libcUnixNtoSemClose(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getdtablesize(): CInt =
    libcUnixNtoGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNtoGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    libcUnixNtoInitgroups(user.rawAddress.toCPointer<ByteVar>(), group).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixNtoPthreadSigmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixNtoSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixNtoGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pthreadCancel(thread: PthreadT): CInt =
    libcUnixNtoPthreadCancel(thread.toInt()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcUnixNtoPthreadKill(thread.toInt(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    libcUnixNtoSemUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixNtoDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNtoGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNtoGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixNtoSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    libcUnixNtoPthreadAtfork((prepare?.rawAddress ?: 0L).toCPointer<ByteVar>(), (parent?.rawAddress ?: 0L).toCPointer<ByteVar>(), (child?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixNtoGetgrgid(gid)?.toLong() ?: 0L)

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixNtoGetgrouplist(user.rawAddress.toCPointer<ByteVar>(), group, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixNtoPthreadMutexattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    libcUnixNtoPthreadMutexattrGetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    libcUnixNtoPthreadMutexattrSetrobust(attr.rawAddress.toCPointer<ByteVar>(), robustness.toInt()).toCInt()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    libcUnixNtoPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), f.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    libcUnixNtoGetitimer(which.toInt(), currValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setitimer(which: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    libcUnixNtoSetitimer(which.toInt(), value.rawAddress.toCPointer<ByteVar>(), ovalue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixNtoPosixSpawn(pid.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixNtoPosixSpawnp(pid.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrGetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixNtoPosixSpawnattrSetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrGetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixNtoPosixSpawnattrSetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrGetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    libcUnixNtoPosixSpawnattrSetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.toShort()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrGetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    libcUnixNtoPosixSpawnattrSetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    libcUnixNtoPosixSpawnattrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcUnixNtoPosixSpawnattrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcUnixNtoPosixSpawnattrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    libcUnixNtoPosixSpawnFileActionsInit(actions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    libcUnixNtoPosixSpawnFileActionsDestroy(actions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixNtoPosixSpawnFileActionsAddopen(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    libcUnixNtoPosixSpawnFileActionsAddclose(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    libcUnixNtoPosixSpawnFileActionsAdddup2(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixNtoPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    libcUnixNtoFaccessat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toInt(), flags.toInt()).toCInt()

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    libcUnixNtoInotifyRmWatch(fd.toInt(), wd.toInt()).toCInt()

public actual fun inotifyInit(): CInt =
    libcUnixNtoInotifyInit().toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    libcUnixNtoInotifyAddWatch(fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), mask).toCInt()

public actual fun gettid(): PidT =
    libcUnixNtoGettid()

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    libcUnixNtoPthreadGetcpuclockid(thread.toInt(), clkId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    libcUnixNtoGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen, serv.rawAddress.toCPointer<ByteVar>(), servlen, flags.toInt()).toCInt()

public actual fun mallopt(param: CInt, value: Long): CInt =
    libcUnixNtoMallopt(param.toInt(), value).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixNtoGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(libcUnixNtoCtermid(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    libcUnixNtoIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        libcUnixNtoMallinfo(kmRetAddr.toCPointer<ByteVar>())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, bufsize: CInt, result: MutPtr): CInt =
    libcUnixNtoGetpwentR(pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), bufsize.toInt(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: CInt): CInt =
    libcUnixNtoPthreadGetnameNp(thread.toInt(), name.rawAddress.toCPointer<ByteVar>(), len.toInt()).toCInt()

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    libcUnixNtoPthreadSetnameNp(thread.toInt(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sysctl(arg0: ConstPtr, arg1: CUint, arg2: MutPtr, arg3: MutPtr, arg4: ConstPtr, arg5: SizeT): CInt =
    libcUnixNtoSysctl(arg0.rawAddress.toCPointer<ByteVar>(), arg1.toUInt(), arg2.rawAddress.toCPointer<ByteVar>(), arg3.rawAddress.toCPointer<ByteVar>(), arg4.rawAddress.toCPointer<ByteVar>(), arg5.toULong()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixNtoGetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit(resource: CInt, rlp: ConstPtr): CInt =
    libcUnixNtoSetrlimit(resource.toInt(), rlp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun lioListio(mode: CInt, list: ConstPtr, nent: CInt, sig: MutPtr): CInt =
    libcUnixNtoLioListio(mode.toInt(), list.rawAddress.toCPointer<ByteVar>(), nent.toInt(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    libcUnixNtoDlIteratePhdr((callback?.rawAddress ?: 0L).toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    libcUnixNtoMemsetS(s.rawAddress.toCPointer<ByteVar>(), smax.toULong(), c.toInt(), n.toULong()).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    libcUnixNtoRegcomp(preg.rawAddress.toCPointer<ByteVar>(), pattern.rawAddress.toCPointer<ByteVar>(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, str: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    libcUnixNtoRegexec(preg.rawAddress.toCPointer<ByteVar>(), str.rawAddress.toCPointer<ByteVar>(), nmatch.toULong(), pmatch.rawAddress.toCPointer<ByteVar>(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    libcUnixNtoRegerror(errcode.toInt(), preg.rawAddress.toCPointer<ByteVar>(), errbuf.rawAddress.toCPointer<ByteVar>(), errbufSize.toULong()).toUsize()

public actual fun regfree(preg: MutPtr) {
    libcUnixNtoRegfree(preg.rawAddress.toCPointer<ByteVar>())
}

public actual fun dirfd(dirp: MutPtr): CInt =
    libcUnixNtoDirfd(dirp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun dircntl(dir: MutPtr, cmd: CInt, vararg variadicArgs: Long): CInt =
    libcUnixNtoDircntl(dir.rawAddress.toCPointer<ByteVar>(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    libcUnixNtoAioCancel(fd.toInt(), aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    libcUnixNtoAioError(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioFsync(operation: CInt, aiocbp: MutPtr): CInt =
    libcUnixNtoAioFsync(operation.toInt(), aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    libcUnixNtoAioRead(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioReturn(aiocpb: MutPtr): SsizeT =
    libcUnixNtoAioReturn(aiocpb.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    libcUnixNtoAioSuspend(list.rawAddress.toCPointer<ByteVar>(), nent.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioWrite(aiocpb: MutPtr): CInt =
    libcUnixNtoAioWrite(aiocpb.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqClose(mqdes: MqdT): CInt =
    libcUnixNtoMqClose(mqdes.toInt()).toCInt()

public actual fun mqGetattr(mqdes: MqdT, mqstat: MutPtr): CInt =
    libcUnixNtoMqGetattr(mqdes.toInt(), mqstat.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqNotify(mqdes: MqdT, notification: ConstPtr): CInt =
    libcUnixNtoMqNotify(mqdes.toInt(), notification.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    libcUnixNtoMqOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mqReceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    libcUnixNtoMqReceive(mqdes.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqSend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    libcUnixNtoMqSend(mqdes.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt()).toCInt()

public actual fun mqSetattr(mqdes: MqdT, mqstat: ConstPtr, omqstat: MutPtr): CInt =
    libcUnixNtoMqSetattr(mqdes.toInt(), mqstat.rawAddress.toCPointer<ByteVar>(), omqstat.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqTimedreceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    libcUnixNtoMqTimedreceive(mqdes.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>(), absTimeout.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqTimedsend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    libcUnixNtoMqTimedsend(mqdes.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt(), absTimeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    libcUnixNtoMqUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getErrnoPtr(): MutPtr =
    MutPtr(libcUnixNtoGetErrnoPtr()?.toLong() ?: 0L)

public actual fun myThreadExit(valuePtr: MutPtr) {
    libcUnixNtoMyThreadExit(valuePtr.rawAddress.toCPointer<ByteVar>())
}

internal actual fun atexitExternCxaAtexit(cb1: CFnPtr, arg: MutPtr, dso: MutPtr): CInt =
    libcUnixNtoAtexitExternCxaAtexit(cb1.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>(), dso.rawAddress.toCPointer<ByteVar>()).toCInt()
