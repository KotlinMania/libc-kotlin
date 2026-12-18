@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAbs
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAccept4
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAcct
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioCancel
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioError
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioFsync
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioRead
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioReturn
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioSuspend
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioWaitn
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishAioWrite
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishArc4random
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishArc4randomBuf
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishArc4randomUniform
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishBacktrace
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishBacktraceSymbols
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishBacktraceSymbolsFd
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishBind
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishClockGetres
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishClockGettime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishClockNanosleep
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishClockSettime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishDaemon
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishDirfd
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishDlIteratePhdr
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishDup3
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishDuplocale
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishEndgrent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishEndpwent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishEndutent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishEndutxent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishErrno
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishExternMajor
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishExternMakedev
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishExternMinor
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishFaccessat
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishFdatasync
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishFreeifaddrs
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishFreelocale
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishFutimens
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishFutimesat
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetdtablesize
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetentropy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetexecname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetgrent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetgrgid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetgrgidR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetgrnam
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetgrnamR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetgrouplist
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGethostid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetifaddrs
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetisax
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetloadavg
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetnameinfo
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetoptLong
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpagesize
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpagesizes
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpeerucred
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpflags
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpriority
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetprogname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpwent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpwnamR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetpwuidR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetrandom
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetrlimit
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGettimeofday
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutline
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutmp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutmpx
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutxent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutxid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGetutxline
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGlob
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishGlobfree
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishIfFreenameindex
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishIfNameindex
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishInitgroups
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishIoctl
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLabs
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpAffinityGet
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpAffinitySet
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpCpus
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpFini
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpHome
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpInit
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpMemSize
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpNlgrps
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpResources
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpRoot
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpVersion
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLgrpView
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishLioListio
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMadvise
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMakeutx
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMemalign
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMeminfo
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMkfifoat
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMknodat
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMkstemps
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMmapobj
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishModutx
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMprotect
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqClose
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqGetattr
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqOpen
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqReceive
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqSend
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqSetattr
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqTimedreceive
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqTimedsend
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMqUnlink
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishMsync
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNativeGetgrentR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNativeGetpwentR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNewlocale
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNlLanginfo
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNlLanginfoL
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNtpAdjtime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishNtpGettime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPOnline
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPipe2
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPopen
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortAssociate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortCreate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortDissociate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortGet
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortGetn
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortSend
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPortSendn
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixFallocate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixMadvise
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawn
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAddchdir
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAddchdirNp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAddclose
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAddclosefromNp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAdddup2
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAddfchdir
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsAddopen
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsDestroy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnFileActionsInit
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrDestroy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetflags
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetpgroup
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetschedparam
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetschedpolicy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetsigdefault
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetsigignoreNp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrGetsigmask
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrInit
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetflags
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetpgroup
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetschedparam
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetschedpolicy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetsigdefault
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetsigignoreNp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnattrSetsigmask
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPosixSpawnp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishProcessorBind
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishProcessorInfo
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetAssign
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetBind
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetCreate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetDestroy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetGetattr
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetInfo
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetList
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPsetSetattr
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadAtfork
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadAttrGetstack
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadCondattrGetclock
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadCondattrSetclock
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadCreate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadGetnameNp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadKill
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadMutexTimedlock
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadSetnameNp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPthreadSigmask
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPututline
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishPututxline
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishRand
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishReadv
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishRecvfrom
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishRecvmsg
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSchedGetparam
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSchedGetscheduler
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSchedSetparam
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSchedSetscheduler
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSecureGetenv
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSeekdir
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemClose
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemDestroy
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemGetvalue
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemInit
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemOpen
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemTimedwait
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSemUnlink
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSendfile
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSendfilev
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSendmsg
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetgrent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetgroups
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSethostname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetpflags
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetpriority
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetprogname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetpwent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetrlimit
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSettimeofday
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetutent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSetutxent
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishShmOpen
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishShmUnlink
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishShmat
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishShmctl
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishShmdt
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishShmget
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSigaltstack
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSigsuspend
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSigwait
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSrand
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishStackGetbounds
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishStrerrorR
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishStrftime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishStrftimeL
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishStrsep
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSync
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishSysinfo
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishTelldir
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishThrSelf
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishTimerCreate
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishTimerDelete
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishTimerGetoverrun
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishTimerGettime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishTimerSettime
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredFree
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGet
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetegid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGeteuid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetgroups
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetpflags
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetpid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetprojid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetrgid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetruid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetsgid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetsuid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredGetzoneid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUcredSize
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUpdwtmp
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUpdwtmpx
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUselocale
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUtimensat
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUtmpname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishUtmpxname
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishWaitid
import io.github.kotlinmania.libc.unix.solarish.cinterop.libcUnixSolarishWritev
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpAffinityT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpRsrcT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixSolarishGetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixSolarishSetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixSolarishStrerrorR(errnum.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    libcUnixSolarishSemDestroy(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixSolarishSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared.toInt(), value.toUInt()).toCInt()

public actual fun abs(i: CInt): CInt =
    libcUnixSolarishAbs(i.toInt()).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    libcUnixSolarishAcct(filename.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    libcUnixSolarishDirfd(dirp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun labs(i: CLong): CLong =
    libcUnixSolarishLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    libcUnixSolarishRand().toCInt()

public actual fun srand(seed: CUint) {
    libcUnixSolarishSrand(seed.toUInt())
}

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixSolarishGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun getrandom(bbuf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    libcUnixSolarishGetrandom(bbuf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), flags.toUInt()).toIsize()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixSolarishGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    libcUnixSolarishSettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    libcUnixSolarishGetifaddrs(ifap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    libcUnixSolarishFreeifaddrs(ifa.rawAddress.toCPointer<ByteVar>())
}

public actual fun stackGetbounds(sp: MutPtr): CInt =
    libcUnixSolarishStackGetbounds(sp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixSolarishGetgrouplist(name.rawAddress.toCPointer<ByteVar>(), basegid, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    libcUnixSolarishInitgroups(name.rawAddress.toCPointer<ByteVar>(), basegid).toCInt()

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    libcUnixSolarishSetgroups(ngroups.toInt(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    libcUnixSolarishIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixSolarishMprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(libcUnixSolarishErrno()?.toLong() ?: 0L)

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixSolarishClockGetres(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixSolarishClockGettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixSolarishClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    libcUnixSolarishClockSettime(clkId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    libcUnixSolarishGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen.toUInt(), host.rawAddress.toCPointer<ByteVar>(), hostlen.toUInt(), serv.rawAddress.toCPointer<ByteVar>(), servlen.toUInt(), flags.toInt()).toCInt()

public actual fun setpwent() {
    libcUnixSolarishSetpwent()
}

public actual fun endpwent() {
    libcUnixSolarishEndpwent()
}

public actual fun getpwent(): MutPtr =
    MutPtr(libcUnixSolarishGetpwent()?.toLong() ?: 0L)

public actual fun fdatasync(fd: CInt): CInt =
    libcUnixSolarishFdatasync(fd.toInt()).toCInt()

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(libcUnixSolarishNlLanginfoL(item.toInt(), locale.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(libcUnixSolarishDuplocale(base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun freelocale(loc: LocaleT) {
    libcUnixSolarishFreelocale(loc.rawAddress.toCPointer<ByteVar>())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(libcUnixSolarishNewlocale(mask.toInt(), locale.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(libcUnixSolarishUselocale(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getprogname(): ConstPtr =
    ConstPtr(libcUnixSolarishGetprogname()?.toLong() ?: 0L)

public actual fun setprogname(name: ConstPtr) {
    libcUnixSolarishSetprogname(name.rawAddress.toCPointer<ByteVar>())
}

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    libcUnixSolarishGetloadavg(loadavg.rawAddress.toCPointer<ByteVar>(), nelem.toInt()).toCInt()

public actual fun getpriority(which: CInt, who: CInt): CInt =
    libcUnixSolarishGetpriority(which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    libcUnixSolarishSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixSolarishMknodat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toUInt(), dev.toULong()).toCInt()

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixSolarishMkfifoat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toUInt()).toCInt()

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    libcUnixSolarishSethostname(name.rawAddress.toCPointer<ByteVar>(), len.toInt()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(libcUnixSolarishIfNameindex()?.toLong() ?: 0L)

public actual fun ifFreenameindex(ptr: MutPtr) {
    libcUnixSolarishIfFreenameindex(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    libcUnixSolarishPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), f.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcUnixSolarishPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    libcUnixSolarishPthreadCondattrGetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcUnixSolarishPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.toInt()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixSolarishSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixSolarishSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    libcUnixSolarishPthreadMutexTimedlock(lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetnameNp(tid: PthreadT, name: MutPtr, len: SizeT): CInt =
    libcUnixSolarishPthreadGetnameNp(tid.toUInt(), name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun pthreadSetnameNp(tid: PthreadT, name: ConstPtr): CInt =
    libcUnixSolarishPthreadSetnameNp(tid.toUInt(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixSolarishWaitid(idtype.toUInt(), id.toInt(), infop.rawAddress.toCPointer<ByteVar>(), options.toInt()).toCInt()

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    libcUnixSolarishGlob(pattern.rawAddress.toCPointer<ByteVar>(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toCPointer<ByteVar>(), pglob.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun globfree(pglob: MutPtr) {
    libcUnixSolarishGlobfree(pglob.rawAddress.toCPointer<ByteVar>())
}

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    libcUnixSolarishPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixSolarishPosixMadvise(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), advice.toInt()).toCInt()

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixSolarishPosixSpawn(pid.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnp(pid.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    libcUnixSolarishPosixSpawnFileActionsInit(fileActions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    libcUnixSolarishPosixSpawnFileActionsDestroy(fileActions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixSolarishPosixSpawnFileActionsAddopen(fileActions.rawAddress.toCPointer<ByteVar>(), fildes.toInt(), path.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode.toUInt()).toCInt()

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    libcUnixSolarishPosixSpawnFileActionsAddclose(fileActions.rawAddress.toCPointer<ByteVar>(), fildes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    libcUnixSolarishPosixSpawnFileActionsAdddup2(fileActions.rawAddress.toCPointer<ByteVar>(), fildes.toInt(), newfildes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(fileActions: MutPtr, lowfiledes: CInt): CInt =
    libcUnixSolarishPosixSpawnFileActionsAddclosefromNp(fileActions.rawAddress.toCPointer<ByteVar>(), lowfiledes.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddchdir(fileActions: MutPtr, path: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnFileActionsAddchdir(fileActions.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsAddchdirNp(fileActions: MutPtr, path: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnFileActionsAddchdirNp(fileActions.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnFileActionsAddfchdir(fileActions: MutPtr, fd: CInt): CInt =
    libcUnixSolarishPosixSpawnFileActionsAddfchdir(fileActions.rawAddress.toCPointer<ByteVar>(), fd.toInt()).toCInt()

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    libcUnixSolarishPosixSpawnattrSetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.toShort()).toCInt()

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    libcUnixSolarishPosixSpawnattrSetpgroup(attr.rawAddress.toCPointer<ByteVar>(), pgroup).toCInt()

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetpgroup(attr.rawAddress.toCPointer<ByteVar>(), pgroup.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnattrSetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetschedparam(attr.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    libcUnixSolarishPosixSpawnattrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.toInt()).toCInt()

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnattrSetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), sigdefault.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), sigdefault.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigignoreNp(attr: MutPtr, sigignore: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnattrSetsigignoreNp(attr.rawAddress.toCPointer<ByteVar>(), sigignore.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigignoreNp(attr: ConstPtr, sigignore: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetsigignoreNp(attr.rawAddress.toCPointer<ByteVar>(), sigignore.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    libcUnixSolarishPosixSpawnattrSetsigmask(attr.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    libcUnixSolarishPosixSpawnattrGetsigmask(attr.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(libcUnixSolarishShmat(shmid.toInt(), shmaddr.rawAddress.toCPointer<ByteVar>(), shmflg.toInt())?.toLong() ?: 0L)

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixSolarishShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    libcUnixSolarishShmdt(shmaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    libcUnixSolarishShmget(key.toInt(), size.toULong(), shmflg.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixSolarishShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode.toUInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    libcUnixSolarishShmUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    libcUnixSolarishSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    libcUnixSolarishTelldir(dirp.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixSolarishMadvise(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixSolarishMsync(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixSolarishMemalign(align.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcUnixSolarishRecvfrom(socket.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    libcUnixSolarishMkstemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen.toInt()).toCInt()

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    libcUnixSolarishFutimesat(fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun futimens(dirfd: CInt, times: ConstPtr): CInt =
    libcUnixSolarishFutimens(dirfd.toInt(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixSolarishUtimensat(dirfd.toInt(), path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag.toInt()).toCInt()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(libcUnixSolarishNlLanginfo(item.toInt())?.toLong() ?: 0L)

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    libcUnixSolarishBind(socket.toInt(), address.rawAddress.toCPointer<ByteVar>(), addressLen.toUInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixSolarishWritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixSolarishReadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    libcUnixSolarishSendmsg(fd.toInt(), msg.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    libcUnixSolarishRecvmsg(fd.toInt(), msg.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun accept4(fd: CInt, address: MutPtr, addressLen: MutPtr, flags: CInt): CInt =
    libcUnixSolarishAccept4(fd.toInt(), address.rawAddress.toCPointer<ByteVar>(), addressLen.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(libcUnixSolarishMqOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun mqClose(mqd: MqdT): CInt =
    libcUnixSolarishMqClose(mqd.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    libcUnixSolarishMqUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    libcUnixSolarishMqReceive(mqd.rawAddress.toCPointer<ByteVar>(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    libcUnixSolarishMqTimedreceive(mqd.rawAddress.toCPointer<ByteVar>(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>(), absTimeout.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    libcUnixSolarishMqSend(mqd.rawAddress.toCPointer<ByteVar>(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt()).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    libcUnixSolarishMqTimedsend(mqd.rawAddress.toCPointer<ByteVar>(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt(), absTimeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    libcUnixSolarishMqGetattr(mqd.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    libcUnixSolarishMqSetattr(mqd.rawAddress.toCPointer<ByteVar>(), newattr.rawAddress.toCPointer<ByteVar>(), oldattr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun portCreate(): CInt =
    libcUnixSolarishPortCreate().toCInt()

public actual fun portAssociate(port: CInt, source: CInt, obj: UintptrT, events: CInt, user: MutPtr): CInt =
    libcUnixSolarishPortAssociate(port.toInt(), source.toInt(), obj.toULong(), events.toInt(), user.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun portDissociate(port: CInt, source: CInt, obj: UintptrT): CInt =
    libcUnixSolarishPortDissociate(port.toInt(), source.toInt(), obj.toULong()).toCInt()

public actual fun portGet(port: CInt, pe: MutPtr, timeout: MutPtr): CInt =
    libcUnixSolarishPortGet(port.toInt(), pe.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun portGetn(port: CInt, peList: MutPtr, max: CUint, nget: MutPtr, timeout: MutPtr): CInt =
    libcUnixSolarishPortGetn(port.toInt(), peList.rawAddress.toCPointer<ByteVar>(), max.toUInt(), nget.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun portSend(port: CInt, events: CInt, user: MutPtr): CInt =
    libcUnixSolarishPortSend(port.toInt(), events.toInt(), user.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun portSendn(portList: MutPtr, errorList: MutPtr, nent: CUint, events: CInt, user: MutPtr): CInt =
    libcUnixSolarishPortSendn(portList.rawAddress.toCPointer<ByteVar>(), errorList.rawAddress.toCPointer<ByteVar>(), nent.toUInt(), events.toInt(), user.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixSolarishGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixSolarishSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    libcUnixSolarishSigsuspend(mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    libcUnixSolarishSemClose(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getdtablesize(): CInt =
    libcUnixSolarishGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixSolarishGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun thrSelf(): ThreadT =
    libcUnixSolarishThrSelf().toCUint()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixSolarishPthreadSigmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixSolarishSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcUnixSolarishPthreadKill(thread.toUInt(), sig.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    libcUnixSolarishSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    libcUnixSolarishSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    libcUnixSolarishSchedGetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcUnixSolarishSchedSetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    libcUnixSolarishSchedGetscheduler(pid).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcUnixSolarishSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    libcUnixSolarishSemUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixSolarishDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixSolarishGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixSolarishGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun nativeGetpwentR(pwd: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(libcUnixSolarishNativeGetpwentR(pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toInt())?.toLong() ?: 0L)

public actual fun nativeGetgrentR(grp: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(libcUnixSolarishNativeGetgrentR(grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toInt())?.toLong() ?: 0L)

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixSolarishSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    libcUnixSolarishPthreadAtfork((prepare?.rawAddress ?: 0L).toCPointer<ByteVar>(), (parent?.rawAddress ?: 0L).toCPointer<ByteVar>(), (child?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixSolarishGetgrgid(gid)?.toLong() ?: 0L)

public actual fun setgrent() {
    libcUnixSolarishSetgrent()
}

public actual fun endgrent() {
    libcUnixSolarishEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(libcUnixSolarishGetgrent()?.toLong() ?: 0L)

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    libcUnixSolarishDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    libcUnixSolarishUname(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    libcUnixSolarishPipe2(fds.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun makeutx(ux: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishMakeutx(ux.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun modutx(ux: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishModutx(ux.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun updwtmpx(file: ConstPtr, ut: MutPtr) {
    libcUnixSolarishUpdwtmpx(file.rawAddress.toCPointer<ByteVar>(), ut.rawAddress.toCPointer<ByteVar>())
}

public actual fun utmpxname(file: ConstPtr): CInt =
    libcUnixSolarishUtmpxname(file.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(libcUnixSolarishGetutxent()?.toLong() ?: 0L)

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishGetutxid(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishGetutxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishPututxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun setutxent() {
    libcUnixSolarishSetutxent()
}

public actual fun endutxent() {
    libcUnixSolarishEndutxent()
}

public actual fun endutent() {
    libcUnixSolarishEndutent()
}

public actual fun getutent(): MutPtr =
    MutPtr(libcUnixSolarishGetutent()?.toLong() ?: 0L)

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishGetutid(u.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishGetutline(u.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishPututline(u.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun setutent() {
    libcUnixSolarishSetutent()
}

public actual fun utmpname(file: ConstPtr): CInt =
    libcUnixSolarishUtmpname(file.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    libcUnixSolarishGetutmp(ux.rawAddress.toCPointer<ByteVar>(), u.rawAddress.toCPointer<ByteVar>())
}

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    libcUnixSolarishGetutmpx(u.rawAddress.toCPointer<ByteVar>(), ux.rawAddress.toCPointer<ByteVar>())
}

public actual fun updwtmp(file: ConstPtr, u: MutPtr) {
    libcUnixSolarishUpdwtmp(file.rawAddress.toCPointer<ByteVar>(), u.rawAddress.toCPointer<ByteVar>())
}

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    libcUnixSolarishNtpAdjtime(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    libcUnixSolarishNtpGettime(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    libcUnixSolarishTimerCreate(clockId.toInt(), evp.rawAddress.toCPointer<ByteVar>(), timerid.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    libcUnixSolarishTimerDelete(timerid.toInt()).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    libcUnixSolarishTimerGetoverrun(timerid.toInt()).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    libcUnixSolarishTimerGettime(timerid.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    libcUnixSolarishTimerSettime(timerid.toInt(), flags.toInt(), value.rawAddress.toCPointer<ByteVar>(), ovalue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ucredGet(pid: PidT): MutPtr =
    MutPtr(libcUnixSolarishUcredGet(pid)?.toLong() ?: 0L)

public actual fun getpeerucred(fd: CInt, ucred: MutPtr): CInt =
    libcUnixSolarishGetpeerucred(fd.toInt(), ucred.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ucredFree(ucred: MutPtr) {
    libcUnixSolarishUcredFree(ucred.rawAddress.toCPointer<ByteVar>())
}

public actual fun ucredGeteuid(ucred: ConstPtr): UidT =
    libcUnixSolarishUcredGeteuid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetruid(ucred: ConstPtr): UidT =
    libcUnixSolarishUcredGetruid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetsuid(ucred: ConstPtr): UidT =
    libcUnixSolarishUcredGetsuid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetegid(ucred: ConstPtr): GidT =
    libcUnixSolarishUcredGetegid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetrgid(ucred: ConstPtr): GidT =
    libcUnixSolarishUcredGetrgid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetsgid(ucred: ConstPtr): GidT =
    libcUnixSolarishUcredGetsgid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetgroups(ucred: ConstPtr, groups: MutPtr): CInt =
    libcUnixSolarishUcredGetgroups(ucred.rawAddress.toCPointer<ByteVar>(), groups.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ucredGetpid(ucred: ConstPtr): PidT =
    libcUnixSolarishUcredGetpid(ucred.rawAddress.toCPointer<ByteVar>())

public actual fun ucredGetprojid(ucred: ConstPtr): ProjidT =
    libcUnixSolarishUcredGetprojid(ucred.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ucredGetzoneid(ucred: ConstPtr): ZoneidT =
    libcUnixSolarishUcredGetzoneid(ucred.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ucredGetpflags(ucred: ConstPtr, flags: CUint): CUint =
    libcUnixSolarishUcredGetpflags(ucred.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCUint()

public actual fun ucredSize(): SizeT =
    libcUnixSolarishUcredSize().toUsize()

public actual fun psetCreate(newpset: MutPtr): CInt =
    libcUnixSolarishPsetCreate(newpset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetDestroy(pset: PsetidT): CInt =
    libcUnixSolarishPsetDestroy(pset.toInt()).toCInt()

public actual fun psetAssign(pset: PsetidT, cpu: ProcessoridT, opset: MutPtr): CInt =
    libcUnixSolarishPsetAssign(pset.toInt(), cpu.toInt(), opset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetInfo(pset: PsetidT, tpe: MutPtr, numcpus: MutPtr, cpulist: MutPtr): CInt =
    libcUnixSolarishPsetInfo(pset.toInt(), tpe.rawAddress.toCPointer<ByteVar>(), numcpus.rawAddress.toCPointer<ByteVar>(), cpulist.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetBind(pset: PsetidT, idtype: IdtypeT, id: IdT, opset: MutPtr): CInt =
    libcUnixSolarishPsetBind(pset.toInt(), idtype.toUInt(), id.toInt(), opset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetList(pset: MutPtr, numpsets: MutPtr): CInt =
    libcUnixSolarishPsetList(pset.rawAddress.toCPointer<ByteVar>(), numpsets.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetSetattr(pset: PsetidT, attr: CUint): CInt =
    libcUnixSolarishPsetSetattr(pset.toInt(), attr.toUInt()).toCInt()

public actual fun psetGetattr(pset: PsetidT, attr: MutPtr): CInt =
    libcUnixSolarishPsetGetattr(pset.toInt(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun processorBind(idtype: IdtypeT, id: IdT, newBinding: ProcessoridT, oldBinding: MutPtr): CInt =
    libcUnixSolarishProcessorBind(idtype.toUInt(), id.toInt(), newBinding.toInt(), oldBinding.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pOnline(processorid: ProcessoridT, flag: CInt): CInt =
    libcUnixSolarishPOnline(processorid.toInt(), flag.toInt()).toCInt()

public actual fun processorInfo(processorid: ProcessoridT, infop: MutPtr): CInt =
    libcUnixSolarishProcessorInfo(processorid.toInt(), infop.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getexecname(): ConstPtr =
    ConstPtr(libcUnixSolarishGetexecname()?.toLong() ?: 0L)

public actual fun gethostid(): CLong =
    libcUnixSolarishGethostid().toCLong()

public actual fun getpflags(flags: CUint): CUint =
    libcUnixSolarishGetpflags(flags.toUInt()).toCUint()

public actual fun setpflags(flags: CUint, value: CUint): CInt =
    libcUnixSolarishSetpflags(flags.toUInt(), value.toUInt()).toCInt()

public actual fun sysinfo(command: CInt, buf: MutPtr, count: CLong): CInt =
    libcUnixSolarishSysinfo(command.toInt(), buf.rawAddress.toCPointer<ByteVar>(), count.toLong()).toCInt()

public actual fun faccessat(fd: CInt, path: ConstPtr, amode: CInt, flag: CInt): CInt =
    libcUnixSolarishFaccessat(fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), amode.toInt(), flag.toInt()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    libcUnixSolarishDlIteratePhdr((callback?.rawAddress ?: 0L).toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpagesize(): CInt =
    libcUnixSolarishGetpagesize().toCInt()

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    libcUnixSolarishGetpagesizes(pagesize.rawAddress.toCPointer<ByteVar>(), nelem.toInt()).toCInt()

public actual fun mmapobj(fd: CInt, flags: CUint, storage: MutPtr, elements: MutPtr, arg: MutPtr): CInt =
    libcUnixSolarishMmapobj(fd.toInt(), flags.toUInt(), storage.rawAddress.toCPointer<ByteVar>(), elements.rawAddress.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun meminfo(inaddr: ConstPtr, addrCount: CInt, infoReq: ConstPtr, infoCount: CInt, outdata: MutPtr, validity: MutPtr): CInt =
    libcUnixSolarishMeminfo(inaddr.rawAddress.toCPointer<ByteVar>(), addrCount.toInt(), infoReq.rawAddress.toCPointer<ByteVar>(), infoCount.toInt(), outdata.rawAddress.toCPointer<ByteVar>(), validity.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishStrsep(string.rawAddress.toCPointer<ByteVar>(), delim.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getisax(array: MutPtr, n: CUint): CUint =
    libcUnixSolarishGetisax(array.rawAddress.toCPointer<ByteVar>(), n.toUInt()).toCUint()

public actual fun backtrace(buffer: MutPtr, size: CInt): CInt =
    libcUnixSolarishBacktrace(buffer.rawAddress.toCPointer<ByteVar>(), size.toInt()).toCInt()

public actual fun backtraceSymbols(buffer: ConstPtr, size: CInt): MutPtr =
    MutPtr(libcUnixSolarishBacktraceSymbols(buffer.rawAddress.toCPointer<ByteVar>(), size.toInt())?.toLong() ?: 0L)

public actual fun backtraceSymbolsFd(buffer: ConstPtr, size: CInt, fd: CInt) {
    libcUnixSolarishBacktraceSymbolsFd(buffer.rawAddress.toCPointer<ByteVar>(), size.toInt(), fd.toInt())
}

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    libcUnixSolarishGetoptLong(argc.toInt(), argv.rawAddress.toCPointer<ByteVar>(), optstring.rawAddress.toCPointer<ByteVar>(), longopts.rawAddress.toCPointer<ByteVar>(), longindex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sync() {
    libcUnixSolarishSync()
}

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    libcUnixSolarishAioCancel(fd.toInt(), aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    libcUnixSolarishAioError(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    libcUnixSolarishAioFsync(op.toInt(), aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    libcUnixSolarishAioRead(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    libcUnixSolarishAioReturn(aiocbp.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    libcUnixSolarishAioSuspend(aiocbList.rawAddress.toCPointer<ByteVar>(), nitems.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioWaitn(aiocbList: MutPtr, nent: CUint, nwait: MutPtr, timeout: ConstPtr): CInt =
    libcUnixSolarishAioWaitn(aiocbList.rawAddress.toCPointer<ByteVar>(), nent.toUInt(), nwait.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    libcUnixSolarishAioWrite(aiocbp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    libcUnixSolarishLioListio(mode.toInt(), aiocbList.rawAddress.toCPointer<ByteVar>(), nitems.toInt(), sevp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun externMajor(version: CInt, devnum: DevT): MajorT =
    libcUnixSolarishExternMajor(version.toInt(), devnum.toULong()).toCUint()

public actual fun externMinor(version: CInt, devnum: DevT): MinorT =
    libcUnixSolarishExternMinor(version.toInt(), devnum.toULong()).toCUint()

public actual fun externMakedev(version: CInt, majdev: MajorT, mindev: MinorT): DevT =
    libcUnixSolarishExternMakedev(version.toInt(), majdev.toUInt(), mindev.toUInt()).toCUlong()

public actual fun arc4random(): UInt =
    libcUnixSolarishArc4random()

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    libcUnixSolarishArc4randomBuf(buf.rawAddress.toCPointer<ByteVar>(), nbytes.toULong())
}

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    libcUnixSolarishArc4randomUniform(upperBound)

public actual fun secureGetenv(name: ConstPtr): MutPtr =
    MutPtr(libcUnixSolarishSecureGetenv(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    libcUnixSolarishStrftime(s.rawAddress.toCPointer<ByteVar>(), maxsize.toULong(), format.rawAddress.toCPointer<ByteVar>(), timeptr.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun strftimeL(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, loc: LocaleT): SizeT =
    libcUnixSolarishStrftimeL(s.rawAddress.toCPointer<ByteVar>(), maxsize.toULong(), format.rawAddress.toCPointer<ByteVar>(), timeptr.rawAddress.toCPointer<ByteVar>(), loc.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun sendfile(outFd: CInt, inFd: CInt, off: MutPtr, len: SizeT): SsizeT =
    libcUnixSolarishSendfile(outFd.toInt(), inFd.toInt(), off.rawAddress.toCPointer<ByteVar>(), len.toULong()).toIsize()

public actual fun sendfilev(fildes: CInt, vec: ConstPtr, sfvcnt: CInt, xferred: MutPtr): SsizeT =
    libcUnixSolarishSendfilev(fildes.toInt(), vec.rawAddress.toCPointer<ByteVar>(), sfvcnt.toInt(), xferred.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun lgrpInit(view: LgrpViewT): LgrpCookieT =
    libcUnixSolarishLgrpInit(view.toUInt()).toUsize()

public actual fun lgrpFini(cookie: LgrpCookieT): CInt =
    libcUnixSolarishLgrpFini(cookie.toULong()).toCInt()

public actual fun lgrpAffinityGet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT): LgrpAffinityT =
    libcUnixSolarishLgrpAffinityGet(idtype.toUInt(), id.toInt(), lgrp.toInt()).toCInt()

public actual fun lgrpAffinitySet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT, aff: LgrpAffinityT): CInt =
    libcUnixSolarishLgrpAffinitySet(idtype.toUInt(), id.toInt(), lgrp.toInt(), aff.toInt()).toCInt()

public actual fun lgrpCpus(cookie: LgrpCookieT, lgrp: LgrpIdT, cpuids: MutPtr, count: CUint, content: LgrpContentT): CInt =
    libcUnixSolarishLgrpCpus(cookie.toULong(), lgrp.toInt(), cpuids.rawAddress.toCPointer<ByteVar>(), count.toUInt(), content.toUInt()).toCInt()

public actual fun lgrpMemSize(cookie: LgrpCookieT, lgrp: LgrpIdT, tpe: LgrpMemSizeFlagT, content: LgrpContentT): LgrpMemSizeT =
    libcUnixSolarishLgrpMemSize(cookie.toULong(), lgrp.toInt(), tpe.toUInt(), content.toUInt()).toCLonglong()

public actual fun lgrpNlgrps(cookie: LgrpCookieT): CInt =
    libcUnixSolarishLgrpNlgrps(cookie.toULong()).toCInt()

public actual fun lgrpView(cookie: LgrpCookieT): LgrpViewT =
    libcUnixSolarishLgrpView(cookie.toULong()).toCUint()

public actual fun lgrpHome(idtype: IdtypeT, id: IdT): LgrpIdT =
    libcUnixSolarishLgrpHome(idtype.toUInt(), id.toInt()).toCInt()

public actual fun lgrpVersion(version: CInt): CInt =
    libcUnixSolarishLgrpVersion(version.toInt()).toCInt()

public actual fun lgrpResources(cookie: LgrpCookieT, lgrp: LgrpIdT, lgrps: MutPtr, count: CUint, tpe: LgrpRsrcT): CInt =
    libcUnixSolarishLgrpResources(cookie.toULong(), lgrp.toInt(), lgrps.rawAddress.toCPointer<ByteVar>(), count.toUInt(), tpe.toInt()).toCInt()

public actual fun lgrpRoot(cookie: LgrpCookieT): LgrpIdT =
    libcUnixSolarishLgrpRoot(cookie.toULong()).toCInt()
