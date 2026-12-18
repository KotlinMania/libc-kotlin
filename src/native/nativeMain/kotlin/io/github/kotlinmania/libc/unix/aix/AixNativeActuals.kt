@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.aix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAcct
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioCancel
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioError
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioFsync
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioRead
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioReturn
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioSuspend
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixAioWrite
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixBasename
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixBind
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixBrk
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixClearenv
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixClockGetcpuclockid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixClockGetres
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixClockGettime
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixClockNanosleep
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixClockSettime
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixCreat64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixCtermid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixDirfd
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixDirname
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixDrand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixDuplocale
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixEndgrent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixEndmntent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixEndpwent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixEndutent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixEndutxent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixErand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixErrno
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFaccessat
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFattach
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFdatasync
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFexecve
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFfs
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFfsl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFfsll
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFgetgrent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFgetpos64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFgetpwent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFopen64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFreelocale
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFreopen64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFseeko64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFsetpos64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFstat64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFstatfs
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFstatfs64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFstatvfs64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFtello64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFtok
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFtruncate64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixFutimens
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetcontext
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetdomainname
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetdtablesize
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetgrent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetgrgid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetgrgidR
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetgrnam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetgrnamR
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetgrset
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGethostid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetitimer
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetmntent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetnameinfo
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetpagesize
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetpeereid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetpriority
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetpwent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetpwnamR
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetpwuidR
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetrlimit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetrlimit64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGettimeofday
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetutent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetutid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetutline
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetutxent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetutxid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGetutxline
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGlob
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixGlobfree
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixHasmntopt
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixHcreate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixHdestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixHsearch
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixIconv
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixIconvClose
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixIconvOpen
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixIfFreenameindex
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixIfNameindex
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixInitgroups
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixIoctl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixJrand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLcong48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLfind
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLioListio
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLoadquery
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLparGetInfo
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLparSetResources
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLrand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLsearch
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLseek64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixLstat64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMadvise
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMakecontext
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMallinfo
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMallopt
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMemmem
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMemsetS
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMincore
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMkfifoat
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMknodat
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMount
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMprotect
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqClose
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqGetattr
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqNotify
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqOpen
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqReceive
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqSend
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqSetattr
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqTimedreceive
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqTimedsend
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMqUnlink
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMrand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMsgctl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMsgget
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMsgrcv
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMsgsnd
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixMsync
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixNewlocale
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixNlLanginfo
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixNlLanginfoL
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixNrand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixOpen64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPollsetCreate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPollsetCtl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPollsetDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPollsetPoll
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPollsetQuery
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPopen
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixFadvise
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixFadvise64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixFallocate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixFallocate64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixMadvise
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawn
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnFileActionsAddclose
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnFileActionsAdddup2
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnFileActionsAddopen
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnFileActionsDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnFileActionsInit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrGetflags
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrGetpgroup
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrGetschedparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrGetschedpolicy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrGetsigdefault
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrGetsigmask
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrInit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrSetflags
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrSetpgroup
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrSetschedparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrSetschedpolicy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrSetsigdefault
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnattrSetsigmask
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPosixSpawnp
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPread64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPreadv
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAtfork
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetdetachstate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetguardsize
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetinheritsched
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetschedparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetschedpolicy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetscope
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetstack
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrGetstackaddr
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetguardsize
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetinheritsched
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetschedparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetschedpolicy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetscope
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetstack
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadAttrSetstackaddr
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierInit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierWait
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierattrDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierattrGetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierattrInit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadBarrierattrSetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCancel
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCleanupPop
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCleanupPush
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCondattrGetclock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCondattrGetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCondattrSetclock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCondattrSetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadCreate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadGetconcurrency
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadGetcpuclockid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadGetschedparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadKill
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexConsistent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexGetprioceiling
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexSetprioceiling
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexTimedlock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrGetprioceiling
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrGetprotocol
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrGetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrGetrobust
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrGettype
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrSetprioceiling
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrSetprotocol
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrSetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadMutexattrSetrobust
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadOnce
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadRwlockTimedrdlock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadRwlockTimedwrlock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadRwlockattrGetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadRwlockattrSetpshared
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSetcancelstate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSetcanceltype
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSetconcurrency
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSetschedparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSetschedprio
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSigmask
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSpinDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSpinInit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSpinLock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSpinTrylock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadSpinUnlock
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPthreadTestcancel
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPtrace64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPututline
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPututxline
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPwrite64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixPwritev
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixQuotactl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRand
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixReadv
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRecvfrom
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRecvmmsg
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRecvmsg
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRegcomp
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRegerror
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRegexec
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixRegfree
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSbrk
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedGetparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedGetscheduler
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedRrGetInterval
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedSetparam
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSchedSetscheduler
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSctpOptInfo
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSctpPeeloff
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSeed48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSeekdir
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemClose
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemDestroy
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemGetvalue
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemInit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemOpen
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemTimedwait
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemUnlink
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemctl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemget
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSemop
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSendFile
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSendmmsg
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSendmsg
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetcontext
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetdomainname
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetgrent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetgroups
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSethostid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSethostname
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetitimer
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetmntent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetpriority
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetpwent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetrlimit
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetrlimit64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSettimeofday
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetutent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSetutxent
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixShmOpen
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixShmUnlink
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixShmat
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixShmctl
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixShmdt
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixShmget
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSigaltstack
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSigsuspend
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSigtimedwait
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSigwait
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSigwaitinfo
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSplice
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSrand
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSrand48
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStat64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStat64at
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStatfs
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStatfs64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStatvfs64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStatx
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStrcasecmpL
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStrerrorR
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStrftime
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStrncasecmpL
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStrptime
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixStrsep
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSwapcontext
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSwapoff
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSwapon
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixSync
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTelldir
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixThrKill
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixThrSelf
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTimerCreate
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTimerDelete
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTimerGetoverrun
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTimerGettime
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTimerSettime
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixTruncate64
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixUname
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixUpdwtmp
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixUselocale
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixUtimensat
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixUtmpname
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixWait4
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixWaitid
import io.github.kotlinmania.libc.unix.aix.cinterop.libcUnixAixWritev
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun thrKill(id: ThreadT, sig: CInt): CInt =
    libcUnixAixThrKill(id.toLong().toCPointer<ByteVar>(), sig.toInt()).toCInt()

public actual fun thrSelf(): ThreadT =
    (libcUnixAixThrSelf()?.toLong() ?: 0L).toCUint()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    libcUnixAixPthreadAtfork((prepare?.rawAddress ?: 0L).toCPointer<ByteVar>(), (parent?.rawAddress ?: 0L).toCPointer<ByteVar>(), (child?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    libcUnixAixPthreadAttrGetdetachstate(attr.rawAddress.toCPointer<ByteVar>(), detachstate.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    libcUnixAixPthreadAttrGetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetinheritsched(attr: ConstPtr, inheritsched: MutPtr): CInt =
    libcUnixAixPthreadAttrGetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcUnixAixPthreadAttrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    libcUnixAixPthreadAttrGetstackaddr(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    libcUnixAixPthreadAttrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    libcUnixAixPthreadAttrGetscope(attr.rawAddress.toCPointer<ByteVar>(), contentionscope.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcUnixAixPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    libcUnixAixPthreadAttrSetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.toULong()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    libcUnixAixPthreadAttrSetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcUnixAixPthreadAttrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    libcUnixAixPthreadAttrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.toInt()).toCInt()

public actual fun pthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    libcUnixAixPthreadAttrSetscope(attr.rawAddress.toCPointer<ByteVar>(), contentionscope.toInt()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    libcUnixAixPthreadAttrSetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.toULong()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    libcUnixAixPthreadAttrSetstackaddr(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    libcUnixAixPthreadBarrierattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixAixPthreadBarrierattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    libcUnixAixPthreadBarrierattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixAixPthreadBarrierattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    libcUnixAixPthreadBarrierDestroy(barrier.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    libcUnixAixPthreadBarrierInit(barrier.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), count.toUInt()).toCInt()

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    libcUnixAixPthreadBarrierWait(barrier.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    libcUnixAixPthreadCancel(thread.toUInt()).toCInt()

public actual fun pthreadCleanupPop(execute: CInt) {
    libcUnixAixPthreadCleanupPop(execute.toInt())
}

public actual fun pthreadCleanupPush(routine: CFnPtr?, arg: MutPtr) {
    libcUnixAixPthreadCleanupPush((routine?.rawAddress ?: 0L).toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>())
}

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    libcUnixAixPthreadCondattrGetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixAixPthreadCondattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcUnixAixPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.toLong()).toCInt()

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixAixPthreadCondattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): CInt =
    libcUnixAixPthreadCreate(thread.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), startRoutine.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetconcurrency(): CInt =
    libcUnixAixPthreadGetconcurrency().toCInt()

public actual fun pthreadGetcpuclockid(threadId: PthreadT, clockId: MutPtr): CInt =
    libcUnixAixPthreadGetcpuclockid(threadId.toUInt(), clockId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetschedparam(thread: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcUnixAixPthreadGetschedparam(thread.toUInt(), policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcUnixAixPthreadKill(thread.toUInt(), sig.toInt()).toCInt()

public actual fun pthreadMutexattrGetprioceiling(attr: ConstPtr, prioceiling: MutPtr): CInt =
    libcUnixAixPthreadMutexattrGetprioceiling(attr.rawAddress.toCPointer<ByteVar>(), prioceiling.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrGetprotocol(attr: ConstPtr, protocol: MutPtr): CInt =
    libcUnixAixPthreadMutexattrGetprotocol(attr.rawAddress.toCPointer<ByteVar>(), protocol.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixAixPthreadMutexattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robust: MutPtr): CInt =
    libcUnixAixPthreadMutexattrGetrobust(attr.rawAddress.toCPointer<ByteVar>(), robust.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrGettype(attr: ConstPtr, type: MutPtr): CInt =
    libcUnixAixPthreadMutexattrGettype(attr.rawAddress.toCPointer<ByteVar>(), type.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrSetprioceiling(attr: MutPtr, prioceiling: CInt): CInt =
    libcUnixAixPthreadMutexattrSetprioceiling(attr.rawAddress.toCPointer<ByteVar>(), prioceiling.toInt()).toCInt()

public actual fun pthreadMutexattrSetprotocol(attr: MutPtr, protocol: CInt): CInt =
    libcUnixAixPthreadMutexattrSetprotocol(attr.rawAddress.toCPointer<ByteVar>(), protocol.toInt()).toCInt()

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixAixPthreadMutexattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    libcUnixAixPthreadMutexattrSetrobust(attr.rawAddress.toCPointer<ByteVar>(), robust.toInt()).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    libcUnixAixPthreadMutexConsistent(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexGetprioceiling(mutex: ConstPtr, prioceiling: MutPtr): CInt =
    libcUnixAixPthreadMutexGetprioceiling(mutex.rawAddress.toCPointer<ByteVar>(), prioceiling.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexSetprioceiling(mutex: MutPtr, prioceiling: CInt, oldCeiling: MutPtr): CInt =
    libcUnixAixPthreadMutexSetprioceiling(mutex.rawAddress.toCPointer<ByteVar>(), prioceiling.toInt(), oldCeiling.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTimedlock(mutex: MutPtr, abstime: ConstPtr): CInt =
    libcUnixAixPthreadMutexTimedlock(mutex.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadOnce(onceControl: MutPtr, initRoutine: CFnPtr?): CInt =
    libcUnixAixPthreadOnce(onceControl.rawAddress.toCPointer<ByteVar>(), (initRoutine?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    libcUnixAixPthreadRwlockattrGetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    libcUnixAixPthreadRwlockattrSetpshared(attr.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadRwlockTimedrdlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    libcUnixAixPthreadRwlockTimedrdlock(rwlock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockTimedwrlock(rwlock: MutPtr, abstime: ConstPtr): CInt =
    libcUnixAixPthreadRwlockTimedwrlock(rwlock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetcancelstate(state: CInt, oldstate: MutPtr): CInt =
    libcUnixAixPthreadSetcancelstate(state.toInt(), oldstate.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetcanceltype(type: CInt, oldtype: MutPtr): CInt =
    libcUnixAixPthreadSetcanceltype(type.toInt(), oldtype.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetconcurrency(newLevel: CInt): CInt =
    libcUnixAixPthreadSetconcurrency(newLevel.toInt()).toCInt()

public actual fun pthreadSetschedparam(thread: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcUnixAixPthreadSetschedparam(thread.toUInt(), policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetschedprio(thread: PthreadT, prio: CInt): CInt =
    libcUnixAixPthreadSetschedprio(thread.toUInt(), prio.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    libcUnixAixPthreadSigmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    libcUnixAixPthreadSpinDestroy(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    libcUnixAixPthreadSpinInit(lock.rawAddress.toCPointer<ByteVar>(), pshared.toInt()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    libcUnixAixPthreadSpinLock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    libcUnixAixPthreadSpinTrylock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    libcUnixAixPthreadSpinUnlock(lock.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadTestcancel() {
    libcUnixAixPthreadTestcancel()
}

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    libcUnixAixIconv(cd.rawAddress.toCPointer<ByteVar>(), inbuf.rawAddress.toCPointer<ByteVar>(), inbytesleft.rawAddress.toCPointer<ByteVar>(), outbuf.rawAddress.toCPointer<ByteVar>(), outbytesleft.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    libcUnixAixIconvClose(cd.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(libcUnixAixIconvOpen(tocode.rawAddress.toCPointer<ByteVar>(), fromcode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun acct(filename: MutPtr): CInt =
    libcUnixAixAcct(filename.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioCancel(fildes: CInt, aiocbp: MutPtr): CInt =
    libcUnixAixAioCancel(fildes.toInt(), aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    libcUnixAixAioError(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    libcUnixAixAioFsync(op.toInt(), aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    libcUnixAixAioRead(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    libcUnixAixAioReturn(aiocbp.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    libcUnixAixAioSuspend(list.rawAddress.toCPointer<ByteVar>(), nent.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    libcUnixAixAioWrite(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(libcUnixAixBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    libcUnixAixBind(socket.toInt(), address.rawAddress.toCPointer<ByteVar>(), addressLen.toUInt()).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    libcUnixAixBrk(addr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clearenv(): CInt =
    libcUnixAixClearenv().toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    libcUnixAixClockGetcpuclockid(pid, clkId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixAixClockGetres(clkId.toLong(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixAixClockGettime(clkId.toLong(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixAixClockNanosleep(clkId.toLong(), flags.toInt(), rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    libcUnixAixClockSettime(clockId.toLong(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    libcUnixAixCreat64(path.rawAddress.toCPointer<ByteVar>(), mode.toUInt()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(libcUnixAixCtermid(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun dirfd(dirp: MutPtr): CInt =
    libcUnixAixDirfd(dirp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(libcUnixAixDirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun drand48(): CDouble =
    libcUnixAixDrand48().toCDouble()

public actual fun duplocale(arg1: LocaleT): LocaleT =
    MutPtr(libcUnixAixDuplocale(arg1.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun endgrent() {
    libcUnixAixEndgrent()
}

public actual fun endmntent(streamp: MutPtr): CInt =
    libcUnixAixEndmntent(streamp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun endpwent() {
    libcUnixAixEndpwent()
}

public actual fun endutent() {
    libcUnixAixEndutent()
}

public actual fun endutxent() {
    libcUnixAixEndutxent()
}

public actual fun erand48(xseed: MutPtr): CDouble =
    libcUnixAixErand48(xseed.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    libcUnixAixFaccessat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toInt(), flags.toInt()).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    libcUnixAixFattach(fildes.toInt(), path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    libcUnixAixFdatasync(fd.toInt()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixAixFexecve(fd.toInt(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ffs(value: CInt): CInt =
    libcUnixAixFfs(value.toInt()).toCInt()

public actual fun ffsl(value: CLong): CInt =
    libcUnixAixFfsl(value.toLong()).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    libcUnixAixFfsll(value.toLong()).toCInt()

public actual fun fgetgrent(file: MutPtr): MutPtr =
    MutPtr(libcUnixAixFgetgrent(file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    libcUnixAixFgetpos64(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fgetpwent(file: MutPtr): MutPtr =
    MutPtr(libcUnixAixFgetpwent(file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixAixFopen64(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun freelocale(loc: LocaleT) {
    libcUnixAixFreelocale(loc.rawAddress.toCPointer<ByteVar>())
}

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(libcUnixAixFreopen64(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    libcUnixAixFseeko64(stream.rawAddress.toCPointer<ByteVar>(), offset.toLong(), whence.toInt()).toCInt()

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    libcUnixAixFsetpos64(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    libcUnixAixFstat64(fildes.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    libcUnixAixFstatfs(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    libcUnixAixFstatfs64(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    libcUnixAixFstatvfs64(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ftello64(stream: MutPtr): Off64T =
    libcUnixAixFtello64(stream.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun ftok(path: ConstPtr, id: CInt): KeyT =
    libcUnixAixFtok(path.rawAddress.toCPointer<ByteVar>(), id.toInt()).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    libcUnixAixFtruncate64(fd.toInt(), length.toLong()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixAixFutimens(fd.toInt(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getcontext(ucp: MutPtr): CInt =
    libcUnixAixGetcontext(ucp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getdomainname(name: MutPtr, len: CInt): CInt =
    libcUnixAixGetdomainname(name.rawAddress.toCPointer<ByteVar>(), len.toInt()).toCInt()

public actual fun getdtablesize(): CInt =
    libcUnixAixGetdtablesize().toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr(libcUnixAixGetgrent()?.toLong() ?: 0L)

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixAixGetgrgid(gid)?.toLong() ?: 0L)

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixAixGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixAixGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixAixGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrset(user: ConstPtr): MutPtr =
    MutPtr(libcUnixAixGetgrset(user.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun gethostid(): CLong =
    libcUnixAixGethostid().toCLong()

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(libcUnixAixGetmntent(stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getnameinfo(sa: ConstPtr, salen: SizeT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    libcUnixAixGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen.toULong(), host.rawAddress.toCPointer<ByteVar>(), hostlen.toULong(), serv.rawAddress.toCPointer<ByteVar>(), servlen.toULong(), flags.toInt()).toCInt()

public actual fun getpagesize(): CInt =
    libcUnixAixGetpagesize().toCInt()

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    libcUnixAixGetpeereid(socket.toInt(), euid.rawAddress.toCPointer<ByteVar>(), egid.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    libcUnixAixGetpriority(which.toInt(), who.toUInt()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(libcUnixAixGetpwent()?.toLong() ?: 0L)

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixAixGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixAixGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixAixGetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    libcUnixAixGetrlimit64(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixAixGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    libcUnixAixGetitimer(which.toInt(), currValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getutent(): MutPtr =
    MutPtr(libcUnixAixGetutent()?.toLong() ?: 0L)

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(libcUnixAixGetutid(u.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(libcUnixAixGetutline(u.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getutxent(): MutPtr =
    MutPtr(libcUnixAixGetutxent()?.toLong() ?: 0L)

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixAixGetutxid(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixAixGetutxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    libcUnixAixGlob(pattern.rawAddress.toCPointer<ByteVar>(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toCPointer<ByteVar>(), pglob.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    libcUnixAixGlobfree(pglob.rawAddress.toCPointer<ByteVar>())
}

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(libcUnixAixHasmntopt(mnt.rawAddress.toCPointer<ByteVar>(), opt.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun hcreate(nelt: SizeT): CInt =
    libcUnixAixHcreate(nelt.toULong()).toCInt()

public actual fun hdestroy() {
    libcUnixAixHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(libcUnixAixHsearch(entryAddr.toCPointer<ByteVar>(), action.toUInt())?.toLong() ?: 0L)
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun ifFreenameindex(ptr: MutPtr) {
    libcUnixAixIfFreenameindex(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun ifNameindex(): MutPtr =
    MutPtr(libcUnixAixIfNameindex()?.toLong() ?: 0L)

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    libcUnixAixInitgroups(name.rawAddress.toCPointer<ByteVar>(), basegid).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    libcUnixAixIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun jrand48(xseed: MutPtr): CLong =
    libcUnixAixJrand48(xseed.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun lcong48(p: MutPtr) {
    libcUnixAixLcong48(p.rawAddress.toCPointer<ByteVar>())
}

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(libcUnixAixLfind(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), nelp.rawAddress.toCPointer<ByteVar>(), width.toULong(), (compar?.rawAddress ?: 0L).toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nent: CInt, sevp: MutPtr): CInt =
    libcUnixAixLioListio(mode.toInt(), aiocbList.rawAddress.toCPointer<ByteVar>(), nent.toInt(), sevp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun loadquery(flags: CInt, buf: MutPtr, buflen: CUint, vararg variadicArgs: Long): CInt =
    libcUnixAixLoadquery(flags.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toUInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun lparGetInfo(command: CInt, buf: MutPtr, bufsize: SizeT): CInt =
    libcUnixAixLparGetInfo(command.toInt(), buf.rawAddress.toCPointer<ByteVar>(), bufsize.toULong()).toCInt()

public actual fun lparSetResources(id: CInt, resource: MutPtr): CInt =
    libcUnixAixLparSetResources(id.toInt(), resource.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun lrand48(): CLong =
    libcUnixAixLrand48().toCLong()

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(libcUnixAixLsearch(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), nelp.rawAddress.toCPointer<ByteVar>(), width.toULong(), (compar?.rawAddress ?: 0L).toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    libcUnixAixLseek64(fd.toInt(), offset.toLong(), whence.toInt()).toCLonglong()

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixAixLstat64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun madvise(addr: CaddrT, len: SizeT, advice: CInt): CInt =
    libcUnixAixMadvise(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), advice.toInt()).toCInt()

public actual fun makecontext(ucp: MutPtr, func: CFnPtr, argc: CInt, vararg variadicArgs: Long) {
    libcUnixAixMakecontext(ucp.rawAddress.toCPointer<ByteVar>(), func.rawAddress.toCPointer<ByteVar>(), argc.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        libcUnixAixMallinfo(kmRetAddr.toCPointer<ByteVar>())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallopt(param: CInt, value: CInt): CInt =
    libcUnixAixMallopt(param.toInt(), value.toInt()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(libcUnixAixMemmem(haystack.rawAddress.toCPointer<ByteVar>(), haystacklen.toULong(), needle.rawAddress.toCPointer<ByteVar>(), needlelen.toULong())?.toLong() ?: 0L)

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    libcUnixAixMemsetS(s.rawAddress.toCPointer<ByteVar>(), smax.toULong(), c.toInt(), n.toULong()).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    libcUnixAixMincore(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), vec.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixAixMkfifoat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toUInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixAixMknodat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toUInt(), dev.toULong()).toCInt()

public actual fun mount(device: ConstPtr, path: ConstPtr, flags: CInt): CInt =
    libcUnixAixMount(device.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixAixMprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    libcUnixAixMqClose(mqd.toInt()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    libcUnixAixMqGetattr(mqd.toInt(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    libcUnixAixMqNotify(mqd.toInt(), notification.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    libcUnixAixMqOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    libcUnixAixMqReceive(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    libcUnixAixMqSend(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    libcUnixAixMqSetattr(mqd.toInt(), newattr.rawAddress.toCPointer<ByteVar>(), oldattr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    libcUnixAixMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>(), absTimeout.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    libcUnixAixMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt(), absTimeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    libcUnixAixMqUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mrand48(): CLong =
    libcUnixAixMrand48().toCLong()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixAixMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    libcUnixAixMsgget(key.toInt(), msgflg.toInt()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    libcUnixAixMsgrcv(msqid.toInt(), msgp.rawAddress.toCPointer<ByteVar>(), msgsz.toULong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    libcUnixAixMsgsnd(msqid.toInt(), msgp.rawAddress.toCPointer<ByteVar>(), msgsz.toULong(), msgflg.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixAixMsync(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toCInt()

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(libcUnixAixNewlocale(mask.toInt(), locale.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(libcUnixAixNlLanginfo(item.toInt())?.toLong() ?: 0L)

public actual fun nlLanginfoL(item: NlItem, loc: LocaleT): MutPtr =
    MutPtr(libcUnixAixNlLanginfoL(item.toInt(), loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun nrand48(xseed: MutPtr): CLong =
    libcUnixAixNrand48(xseed.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixAixOpen64(path.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun pollsetCreate(maxfd: CInt): PollsetT =
    libcUnixAixPollsetCreate(maxfd.toInt()).toCInt()

public actual fun pollsetCtl(ps: PollsetT, pollctlArray: MutPtr, arrayLength: CInt): CInt =
    libcUnixAixPollsetCtl(ps.toInt(), pollctlArray.rawAddress.toCPointer<ByteVar>(), arrayLength.toInt()).toCInt()

public actual fun pollsetDestroy(ps: PollsetT): CInt =
    libcUnixAixPollsetDestroy(ps.toInt()).toCInt()

public actual fun pollsetPoll(ps: PollsetT, polldataArray: MutPtr, arrayLength: CInt, timeout: CInt): CInt =
    libcUnixAixPollsetPoll(ps.toInt(), polldataArray.rawAddress.toCPointer<ByteVar>(), arrayLength.toInt(), timeout.toInt()).toCInt()

public actual fun pollsetQuery(ps: PollsetT, pollfdQuery: MutPtr): CInt =
    libcUnixAixPollsetQuery(ps.toInt(), pollfdQuery.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixAixPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    libcUnixAixPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    libcUnixAixPosixFadvise64(fd.toInt(), offset.toLong(), len.toLong(), advise.toInt()).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    libcUnixAixPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixAixPosixFallocate64(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixAixPosixMadvise(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), advice.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixAixPosixSpawn(pid.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    libcUnixAixPosixSpawnFileActionsAddclose(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    libcUnixAixPosixSpawnFileActionsAdddup2(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt(), newfd.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixAixPosixSpawnFileActionsAddopen(actions.rawAddress.toCPointer<ByteVar>(), fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode.toUInt()).toCInt()

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    libcUnixAixPosixSpawnFileActionsDestroy(actions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    libcUnixAixPosixSpawnFileActionsInit(actions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    libcUnixAixPosixSpawnattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixAixPosixSpawnattrGetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixAixPosixSpawnattrGetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcUnixAixPosixSpawnattrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixAixPosixSpawnattrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixAixPosixSpawnattrGetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixAixPosixSpawnattrGetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    libcUnixAixPosixSpawnattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    libcUnixAixPosixSpawnattrSetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.toShort()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    libcUnixAixPosixSpawnattrSetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcUnixAixPosixSpawnattrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    libcUnixAixPosixSpawnattrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixAixPosixSpawnattrSetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixAixPosixSpawnattrSetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixAixPosixSpawnp(pid.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    libcUnixAixPread64(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), count.toULong(), offset.toLong()).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    libcUnixAixPreadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun ptrace64(request: CInt, id: CLonglong, addr: CLonglong, data: CInt, buff: MutPtr): CInt =
    libcUnixAixPtrace64(request.toInt(), id.toLong(), addr.toLong(), data.toInt(), buff.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(libcUnixAixPututline(u.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixAixPututxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    libcUnixAixPwrite64(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), count.toULong(), offset.toLong()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffsetT): SsizeT =
    libcUnixAixPwritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun quotactl(cmd: MutPtr, special: CInt, id: CInt, data: CaddrT): CInt =
    libcUnixAixQuotactl(cmd.rawAddress.toCPointer<ByteVar>(), special.toInt(), id.toInt(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun rand(): CInt =
    libcUnixAixRand().toCInt()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixAixReadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcUnixAixRecvfrom(socket.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    libcUnixAixRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun recvmsg(sockfd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    libcUnixAixRecvmsg(sockfd.toInt(), msg.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    libcUnixAixRegcomp(preg.rawAddress.toCPointer<ByteVar>(), pattern.rawAddress.toCPointer<ByteVar>(), cflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    libcUnixAixRegerror(errcode.toInt(), preg.rawAddress.toCPointer<ByteVar>(), errbuf.rawAddress.toCPointer<ByteVar>(), errbufSize.toULong()).toUsize()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    libcUnixAixRegexec(preg.rawAddress.toCPointer<ByteVar>(), input.rawAddress.toCPointer<ByteVar>(), nmatch.toULong(), pmatch.rawAddress.toCPointer<ByteVar>(), eflags.toInt()).toCInt()

public actual fun regfree(preg: MutPtr) {
    libcUnixAixRegfree(preg.rawAddress.toCPointer<ByteVar>())
}

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(libcUnixAixSbrk(increment.toLong())?.toLong() ?: 0L)

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    libcUnixAixSchedGetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    libcUnixAixSchedGetscheduler(pid).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    libcUnixAixSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    libcUnixAixSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    libcUnixAixSchedRrGetInterval(pid, tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcUnixAixSchedSetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcUnixAixSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sctpOptInfo(sd: CInt, id: SctpAssocT, opt: CInt, argSize: MutPtr, size: MutPtr): CInt =
    libcUnixAixSctpOptInfo(sd.toInt(), id.toUInt(), opt.toInt(), argSize.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sctpPeeloff(s: CInt, id: MutPtr): CInt =
    libcUnixAixSctpPeeloff(s.toInt(), id.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(libcUnixAixSeed48(xseed.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    libcUnixAixSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc.toLong())
}

public actual fun semClose(sem: MutPtr): CInt =
    libcUnixAixSemClose(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    libcUnixAixSemDestroy(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixAixSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixAixSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared.toInt(), value.toUInt()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixAixSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixAixSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    libcUnixAixSemUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    libcUnixAixSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    libcUnixAixSemget(key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    libcUnixAixSemop(semid.toInt(), sops.rawAddress.toCPointer<ByteVar>(), nsops.toULong()).toCInt()

public actual fun sendFile(socket: MutPtr, iobuf: MutPtr, flags: CUint): SsizeT =
    libcUnixAixSendFile(socket.rawAddress.toCPointer<ByteVar>(), iobuf.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toIsize()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    libcUnixAixSendmmsg(sockfd.toInt(), msgvec.rawAddress.toCPointer<ByteVar>(), vlen.toUInt(), flags.toInt()).toCInt()

public actual fun sendmsg(sockfd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    libcUnixAixSendmsg(sockfd.toInt(), msg.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun setcontext(ucp: ConstPtr): CInt =
    libcUnixAixSetcontext(ucp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: CInt): CInt =
    libcUnixAixSetdomainname(name.rawAddress.toCPointer<ByteVar>(), len.toInt()).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    libcUnixAixSetgroups(ngroups.toInt(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setgrent() {
    libcUnixAixSetgrent()
}

public actual fun sethostid(hostid: CInt): CInt =
    libcUnixAixSethostid(hostid.toInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    libcUnixAixSethostname(name.rawAddress.toCPointer<ByteVar>(), len.toInt()).toCInt()

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(libcUnixAixSetmntent(filename.rawAddress.toCPointer<ByteVar>(), ty.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun setpriority(which: CInt, who: IdT, priority: CInt): CInt =
    libcUnixAixSetpriority(which.toInt(), who.toUInt(), priority.toInt()).toCInt()

public actual fun setpwent() {
    libcUnixAixSetpwent()
}

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixAixSetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixAixSetrlimit64(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    libcUnixAixSettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixAixSetitimer(which.toInt(), newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setutent() {
    libcUnixAixSetutent()
}

public actual fun setutxent() {
    libcUnixAixSetutxent()
}

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixAixSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    libcUnixAixSigsuspend(mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    libcUnixAixSigtimedwait(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixAixSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    libcUnixAixSigwaitinfo(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(libcUnixAixShmat(shmid.toInt(), shmaddr.rawAddress.toCPointer<ByteVar>(), shmflg.toInt())?.toLong() ?: 0L)

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    libcUnixAixShmdt(shmaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixAixShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    libcUnixAixShmget(key.toInt(), size.toULong(), shmflg.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixAixShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode.toUInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    libcUnixAixShmUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun splice(socket1: CInt, socket2: CInt, flags: CInt): CInt =
    libcUnixAixSplice(socket1.toInt(), socket2.toInt(), flags.toInt()).toCInt()

public actual fun srand(seed: CUint) {
    libcUnixAixSrand(seed.toUInt())
}

public actual fun srand48(seed: CLong) {
    libcUnixAixSrand48(seed.toLong())
}

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixAixStat64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun stat64at(dirfd: CInt, path: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    libcUnixAixStat64at(dirfd.toInt(), path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixAixStatfs(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixAixStatfs64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixAixStatvfs64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun statx(path: ConstPtr, buf: MutPtr, length: CInt, command: CInt): CInt =
    libcUnixAixStatx(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), length.toInt(), command.toInt()).toCInt()

public actual fun strcasecmpL(string1: ConstPtr, string2: ConstPtr, locale: LocaleT): CInt =
    libcUnixAixStrcasecmpL(string1.rawAddress.toCPointer<ByteVar>(), string2.rawAddress.toCPointer<ByteVar>(), locale.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixAixStrerrorR(errnum.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    libcUnixAixStrftime(arg1.rawAddress.toCPointer<ByteVar>(), arg2.toULong(), arg3.rawAddress.toCPointer<ByteVar>(), arg4.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun strncasecmpL(string1: ConstPtr, string2: ConstPtr, length: SizeT, locale: LocaleT): CInt =
    libcUnixAixStrncasecmpL(string1.rawAddress.toCPointer<ByteVar>(), string2.rawAddress.toCPointer<ByteVar>(), length.toULong(), locale.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(libcUnixAixStrptime(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(libcUnixAixStrsep(string.rawAddress.toCPointer<ByteVar>(), delim.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt =
    libcUnixAixSwapcontext(uocp.rawAddress.toCPointer<ByteVar>(), ucp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun swapoff(path: ConstPtr): CInt =
    libcUnixAixSwapoff(path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun swapon(path: ConstPtr): CInt =
    libcUnixAixSwapon(path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sync() {
    libcUnixAixSync()
}

public actual fun telldir(dirp: MutPtr): CLong =
    libcUnixAixTelldir(dirp.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    libcUnixAixTimerCreate(clockid.toLong(), sevp.rawAddress.toCPointer<ByteVar>(), timerid.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    libcUnixAixTimerDelete(timerid.toLong()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    libcUnixAixTimerGetoverrun(timerid.toLong()).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    libcUnixAixTimerGettime(timerid.toLong(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixAixTimerSettime(timerid.toLong(), flags.toInt(), newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    libcUnixAixTruncate64(path.rawAddress.toCPointer<ByteVar>(), length.toLong()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    libcUnixAixUname(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun updwtmp(file: ConstPtr, u: ConstPtr) {
    libcUnixAixUpdwtmp(file.rawAddress.toCPointer<ByteVar>(), u.rawAddress.toCPointer<ByteVar>())
}

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(libcUnixAixUselocale(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun utmpname(file: ConstPtr): CInt =
    libcUnixAixUtmpname(file.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixAixUtimensat(dirfd.toInt(), path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    libcUnixAixWait4(pid, status.rawAddress.toCPointer<ByteVar>(), options.toInt(), rusage.rawAddress.toCPointer<ByteVar>())

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixAixWaitid(idtype.toUInt(), id.toUInt(), infop.rawAddress.toCPointer<ByteVar>(), options.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixAixWritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun errno(): MutPtr =
    MutPtr(libcUnixAixErrno()?.toLong() ?: 0L)
