@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.apple

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.apple.b64.aarch64.BooleanT
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioCancel
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioError
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioFsync
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioRead
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioReturn
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioSuspend
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAioWrite
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAsctime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternAsctimeR
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBacktrace
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBacktraceAsync
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBacktraceFromFp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBacktraceImageOffsets
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBacktraceSymbols
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBacktraceSymbolsFd
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBasename
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternBrk
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCCRandomGenerateBytes
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternChflags
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternClockGetres
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternClockGettime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternClockSettime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternClonefile
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternClonefileat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternConnectx
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCopyfile
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCopyfileStateAlloc
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCopyfileStateFree
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCopyfileStateGet
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCopyfileStateSet
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCtime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternCtimeR
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDaemon
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDirfd
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDirname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDisconnectx
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDuplocale
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDyldGetImageHeader
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDyldGetImageName
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDyldGetImageVmaddrSlide
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternDyldImageCount
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternEndutxent
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternError
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternExecvP
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFchflags
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFclonefileat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFcopyfile
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFgetattrlist
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFgetxattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFlistxattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFmount
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternForkpty
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFreadlink
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFreelocale
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFremovexattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFsetattrlist
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFsetxattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFstatfs
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFtok
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternFutimens
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetattrlist
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetattrlistat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetattrlistbulk
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetdate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetdomainname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetentropy
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetfsstat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetgrouplist
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGethostid
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGethostuuid
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetmntinfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetnameinfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetpriority
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGettimeofday
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetutxent
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetutxid
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetutxline
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternGetxattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternHostProcessorInfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternHostStatistics
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternHostStatistics64
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternIconv
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternIconvClose
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternIconvOpen
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternInitgroups
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternKevent
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternKevent64
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternLioListio
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternListxattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternLocaleconvL
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternLoginTty
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternLutimes
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMachAbsoluteTime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMachErrorString
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMachHostSelf
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMachThreadSelf
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMachTimebaseInfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMachVmMap
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocDefaultZone
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocGoodSize
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocPrintf
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocSize
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneCalloc
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneCheck
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneFree
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneFromPtr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneLog
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneMalloc
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZonePrint
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZonePrintPtrInfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneRealloc
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneStatistics
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMallocZoneValloc
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMemmem
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMemsetPattern16
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMemsetPattern4
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMemsetPattern8
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMemsetS
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMincore
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMkfifoat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMknodat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMount
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternMprotect
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNewlocale
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNsgetArgc
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNsgetArgv
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNsgetEnviron
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNsgetExecutablePath
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNsgetProgname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNtpAdjtime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternNtpGettime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOpenpty
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsLogCreate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsLogTypeEnabled
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSignpostEnabled
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSignpostIdGenerate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSignpostIdMakeWithPointer
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSyncWaitOnAddress
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSyncWaitOnAddressWithDeadline
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSyncWaitOnAddressWithTimeout
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSyncWakeByAddressAll
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsSyncWakeByAddressAny
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsUnfairLockAssertNotOwner
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsUnfairLockAssertOwner
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsUnfairLockLock
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsUnfairLockTrylock
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternOsUnfairLockUnlock
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawn
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsAddclose
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsAdddup2
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsAddopen
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsDestroy
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsInit
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrDestroy
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrGetarchprefNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrGetbinprefNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrGetflags
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrGetpgroup
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrGetsigdefault
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrGetsigmask
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrInit
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrSetarchprefNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrSetbinprefNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrSetflags
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrSetpgroup
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrSetsigdefault
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnattrSetsigmask
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPosixSpawnp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPreadv
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcKmsgbuf
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcLibversion
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcListallpids
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcListchildpids
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcListpgrppids
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcListpids
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcName
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcPidRusage
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcPidfdinfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcPidfileportinfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcPidinfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcPidpath
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcRegionfilename
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcSetCsm
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcSetNoSmt
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcSetthreadCsm
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternProcSetthreadNoSmt
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadAttrGetdetachstate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadAttrGetscope
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadAttrGetstackaddr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadAttrSetscope
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadAttrSetstackaddr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadCondTimedwaitRelativeNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadCpuNumberNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadFromMachThreadNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadGetStackaddrNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadGetStacksizeNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadGetnameNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadJitWriteFreezeCallbacksNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadJitWriteProtectNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadJitWriteProtectSupportedNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadJitWriteWithCallbackNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadMachThreadNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadMainNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadSetnameNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPthreadThreadidNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPtrace
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPututxline
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternPwritev
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternQsortR
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternQuerylocale
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternQuotactl
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternRemovexattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternRenameatxNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternRenamexNp
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSbrk
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSemDestroy
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSemInit
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSemctl
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSemget
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSemop
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSendfile
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetattrlist
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetattrlistat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetdomainname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetgrent
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSethostid
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSethostname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetpriority
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSettimeofday
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetutxent
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSetxattr
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternShmOpen
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternShmat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternShmctl
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternShmdt
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternShmget
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternStatfs
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternStrptime
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternStrtonum
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSysctl
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSysctlbyname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSysctlnametomib
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSysdirGetNextSearchPathEnumeration
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternSysdirStartSearchPathEnumeration
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternTaskCreate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternTaskForPid
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternTaskInfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternTaskSetInfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternTaskTerminate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternTaskThreads
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternThreadInfo
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternThreadPolicyGet
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternThreadPolicySet
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternUname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternUselocale
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternUtimensat
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternUtmpxname
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternVmAllocate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternVmDeallocate
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainExternWaitid
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainGetExternMACHTASKSELF
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainGetExternVMPAGESIZE
import io.github.kotlinmania.libc.unix.bsd.apple.cinterop.libcUnixBsdAppleAppleMainSetExternMACHTASKSELF
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal var externMACH_TASK_SELF: MachPortT
    get() = libcUnixBsdAppleAppleMainGetExternMACHTASKSELF()
    set(value) {
        libcUnixBsdAppleAppleMainSetExternMACHTASKSELF(value)
    }

internal val externVM_PAGE_SIZE: VmSizeT
    get() = libcUnixBsdAppleAppleMainGetExternVMPAGESIZE()

internal fun externSetgrent() {
    libcUnixBsdAppleAppleMainExternSetgrent()
}

internal fun externDaemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixBsdAppleAppleMainExternDaemon(nochdir, noclose)

internal fun externSemDestroy(sem: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternSemDestroy(sem.rawAddress.toCPointer<ByteVar>())

internal fun externSemInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixBsdAppleAppleMainExternSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared, value)

internal fun externAioRead(aiocbp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternAioRead(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioWrite(aiocbp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternAioWrite(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioFsync(op: CInt, aiocbp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternAioFsync(op, aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioError(aiocbp: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternAioError(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioReturn(aiocbp: MutPtr): SsizeT =
    libcUnixBsdAppleAppleMainExternAioReturn(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternAioSuspend(aiocbList.rawAddress.toCPointer<ByteVar>(), nitems, timeout.rawAddress.toCPointer<ByteVar>())

internal fun externAioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternAioCancel(fd, aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externChflags(path: ConstPtr, flags: CUint): CInt =
    libcUnixBsdAppleAppleMainExternChflags(path.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFchflags(fd: CInt, flags: CUint): CInt =
    libcUnixBsdAppleAppleMainExternFchflags(fd, flags)

internal fun externClockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternClockGetres(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternClockGettime(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externLioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternLioListio(mode, aiocbList.rawAddress.toCPointer<ByteVar>(), nitems, sevp.rawAddress.toCPointer<ByteVar>())

internal fun externDirfd(dirp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternDirfd(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externLutimes(file: ConstPtr, times: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternLutimes(file.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>())

internal fun externGettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>())

internal fun externGetutxent(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternGetutxent()?.toLong() ?: 0L)

internal fun externGetutxid(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternGetutxid(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetutxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternGetutxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPututxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternPututxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSetutxent() {
    libcUnixBsdAppleAppleMainExternSetutxent()
}

internal fun externEndutxent() {
    libcUnixBsdAppleAppleMainExternEndutxent()
}

internal fun externUtmpxname(file: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternUtmpxname(file.rawAddress.toCPointer<ByteVar>())

internal fun externAsctime(tm: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternAsctime(tm.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externCtime(clock: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternCtime(clock.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetdate(datestr: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternGetdate(datestr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrptime(buf: ConstPtr, format: ConstPtr, timeptr: MutPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternStrptime(buf.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), timeptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externAsctimeR(tm: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternAsctimeR(tm.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externCtimeR(clock: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternCtimeR(clock.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen, serv.rawAddress.toCPointer<ByteVar>(), servlen, flags)

internal fun externMincore(addr: ConstPtr, len: SizeT, vec: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternMincore(addr.rawAddress.toCPointer<ByteVar>(), len, vec.rawAddress.toCPointer<ByteVar>())

internal fun externSysctlnametomib(name: ConstPtr, mibp: MutPtr, sizep: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternSysctlnametomib(name.rawAddress.toCPointer<ByteVar>(), mibp.rawAddress.toCPointer<ByteVar>(), sizep.rawAddress.toCPointer<ByteVar>())

internal fun externMprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixBsdAppleAppleMainExternMprotect(addr.rawAddress.toCPointer<ByteVar>(), len, prot)

internal fun externSemget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    libcUnixBsdAppleAppleMainExternSemget(key, nsems, semflg)

internal fun externSemctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    libcUnixBsdAppleAppleMainExternSemctl(semid, semnum, cmd, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSemop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternSemop(semid, sops.rawAddress.toCPointer<ByteVar>(), nsops)

internal fun externShmOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixBsdAppleAppleMainExternShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externFtok(pathname: ConstPtr, projId: CInt): KeyT =
    libcUnixBsdAppleAppleMainExternFtok(pathname.rawAddress.toCPointer<ByteVar>(), projId)

internal fun externShmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternShmat(shmid, shmaddr.rawAddress.toCPointer<ByteVar>(), shmflg)?.toLong() ?: 0L)

internal fun externShmdt(shmaddr: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternShmdt(shmaddr.rawAddress.toCPointer<ByteVar>())

internal fun externShmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternShmctl(shmid, cmd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externShmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    libcUnixBsdAppleAppleMainExternShmget(key, size, shmflg)

internal fun externSysctl(name: MutPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternSysctl(name.rawAddress.toCPointer<ByteVar>(), namelen, oldp.rawAddress.toCPointer<ByteVar>(), oldlenp.rawAddress.toCPointer<ByteVar>(), newp.rawAddress.toCPointer<ByteVar>(), newlen)

internal fun externSysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternSysctlbyname(name.rawAddress.toCPointer<ByteVar>(), oldp.rawAddress.toCPointer<ByteVar>(), oldlenp.rawAddress.toCPointer<ByteVar>(), newp.rawAddress.toCPointer<ByteVar>(), newlen)

internal fun externMachAbsoluteTime(): ULong =
    libcUnixBsdAppleAppleMainExternMachAbsoluteTime()

internal fun externMachTimebaseInfo(info: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternMachTimebaseInfo(info.rawAddress.toCPointer<ByteVar>())

internal fun externMachHostSelf(): MachPortT =
    libcUnixBsdAppleAppleMainExternMachHostSelf()

internal fun externMachThreadSelf(): MachPortT =
    libcUnixBsdAppleAppleMainExternMachThreadSelf()

internal fun externPthreadCondTimedwaitRelativeNp(cond: MutPtr, lock: MutPtr, timeout: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadCondTimedwaitRelativeNp(cond.rawAddress.toCPointer<ByteVar>(), lock.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetscope(attr: ConstPtr, contentionscope: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadAttrGetscope(attr.rawAddress.toCPointer<ByteVar>(), contentionscope.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadAttrGetstackaddr(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetdetachstate(attr: ConstPtr, detachstate: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadAttrGetdetachstate(attr.rawAddress.toCPointer<ByteVar>(), detachstate.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetscope(attr: MutPtr, contentionscope: CInt): CInt =
    libcUnixBsdAppleAppleMainExternPthreadAttrSetscope(attr.rawAddress.toCPointer<ByteVar>(), contentionscope)

internal fun externPthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadAttrSetstackaddr(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSetnameNp(name: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadSetnameNp(name.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternPthreadGetnameNp(thread.toLong().toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externPthreadMachThreadNp(thread: PthreadT): MachPortT =
    libcUnixBsdAppleAppleMainExternPthreadMachThreadNp(thread.toLong().toCPointer<ByteVar>())

internal fun externPthreadFromMachThreadNp(port: MachPortT): PthreadT =
    (libcUnixBsdAppleAppleMainExternPthreadFromMachThreadNp(port)?.toLong() ?: 0L).toULong()

internal fun externPthreadGetStackaddrNp(thread: PthreadT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternPthreadGetStackaddrNp(thread.toLong().toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPthreadGetStacksizeNp(thread: PthreadT): SizeT =
    libcUnixBsdAppleAppleMainExternPthreadGetStacksizeNp(thread.toLong().toCPointer<ByteVar>())

internal fun externPthreadMainNp(): CInt =
    libcUnixBsdAppleAppleMainExternPthreadMainNp()

internal fun externPthreadThreadidNp(thread: PthreadT, threadId: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadThreadidNp(thread.toLong().toCPointer<ByteVar>(), threadId.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadJitWriteProtectNp(enabled: CInt) {
    libcUnixBsdAppleAppleMainExternPthreadJitWriteProtectNp(enabled)
}

internal fun externPthreadJitWriteProtectSupportedNp(): CInt =
    libcUnixBsdAppleAppleMainExternPthreadJitWriteProtectSupportedNp()

internal fun externPthreadJitWriteWithCallbackNp(callback: PthreadJitWriteCallbackT, ctx: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadJitWriteWithCallbackNp(0L.toCPointer<ByteVar>(), ctx.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadJitWriteFreezeCallbacksNp() {
    libcUnixBsdAppleAppleMainExternPthreadJitWriteFreezeCallbacksNp()
}

internal fun externPthreadCpuNumberNp(cpuNumberOut: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPthreadCpuNumberNp(cpuNumberOut.rawAddress.toCPointer<ByteVar>())

internal fun externOsSyncWaitOnAddress(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT): CInt =
    libcUnixBsdAppleAppleMainExternOsSyncWaitOnAddress(addr.rawAddress.toCPointer<ByteVar>(), value, size, flags)

internal fun externOsSyncWaitOnAddressWithDeadline(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, deadline: ULong): CInt =
    libcUnixBsdAppleAppleMainExternOsSyncWaitOnAddressWithDeadline(addr.rawAddress.toCPointer<ByteVar>(), value, size, flags, clockid, deadline)

internal fun externOsSyncWaitOnAddressWithTimeout(addr: MutPtr, value: ULong, size: SizeT, flags: OsSyncWaitOnAddressFlagsT, clockid: OsClockidT, timeoutNs: ULong): CInt =
    libcUnixBsdAppleAppleMainExternOsSyncWaitOnAddressWithTimeout(addr.rawAddress.toCPointer<ByteVar>(), value, size, flags, clockid, timeoutNs)

internal fun externOsSyncWakeByAddressAny(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    libcUnixBsdAppleAppleMainExternOsSyncWakeByAddressAny(addr.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externOsSyncWakeByAddressAll(addr: MutPtr, size: SizeT, flags: OsSyncWakeByAddressFlagsT): CInt =
    libcUnixBsdAppleAppleMainExternOsSyncWakeByAddressAll(addr.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externOsUnfairLockLock(lock: OsUnfairLockT) {
    libcUnixBsdAppleAppleMainExternOsUnfairLockLock(lock.rawAddress.toCPointer<ByteVar>())
}

internal fun externOsUnfairLockTrylock(lock: OsUnfairLockT): Boolean =
    libcUnixBsdAppleAppleMainExternOsUnfairLockTrylock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externOsUnfairLockUnlock(lock: OsUnfairLockT) {
    libcUnixBsdAppleAppleMainExternOsUnfairLockUnlock(lock.rawAddress.toCPointer<ByteVar>())
}

internal fun externOsUnfairLockAssertOwner(lock: OsUnfairLockT) {
    libcUnixBsdAppleAppleMainExternOsUnfairLockAssertOwner(lock.rawAddress.toCPointer<ByteVar>())
}

internal fun externOsUnfairLockAssertNotOwner(lock: OsUnfairLockT) {
    libcUnixBsdAppleAppleMainExternOsUnfairLockAssertNotOwner(lock.rawAddress.toCPointer<ByteVar>())
}

internal fun externOsLogCreate(subsystem: ConstPtr, category: ConstPtr): OsLogT =
    MutPtr(libcUnixBsdAppleAppleMainExternOsLogCreate(subsystem.rawAddress.toCPointer<ByteVar>(), category.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externOsLogTypeEnabled(oslog: OsLogT, tpe: OsLogTypeT): Boolean =
    libcUnixBsdAppleAppleMainExternOsLogTypeEnabled(oslog.rawAddress.toCPointer<ByteVar>(), tpe)

internal fun externOsSignpostIdMakeWithPointer(log: OsLogT, ptr: ConstPtr): OsSignpostIdT =
    libcUnixBsdAppleAppleMainExternOsSignpostIdMakeWithPointer(log.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externOsSignpostIdGenerate(log: OsLogT): OsSignpostIdT =
    libcUnixBsdAppleAppleMainExternOsSignpostIdGenerate(log.rawAddress.toCPointer<ByteVar>())

internal fun externOsSignpostEnabled(log: OsLogT): Boolean =
    libcUnixBsdAppleAppleMainExternOsSignpostEnabled(log.rawAddress.toCPointer<ByteVar>())

internal fun externThreadPolicySet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MachMsgTypeNumberT): KernReturnT =
    libcUnixBsdAppleAppleMainExternThreadPolicySet(thread, flavor, policyInfo.rawAddress.toCPointer<ByteVar>(), count)

internal fun externThreadPolicyGet(thread: ThreadT, flavor: ThreadPolicyFlavorT, policyInfo: ThreadPolicyT, count: MutPtr, getDefault: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternThreadPolicyGet(thread, flavor, policyInfo.rawAddress.toCPointer<ByteVar>(), count.rawAddress.toCPointer<ByteVar>(), getDefault.rawAddress.toCPointer<ByteVar>())

internal fun externThreadInfo(targetAct: ThreadInspectT, flavor: ThreadFlavorT, threadInfoOut: ThreadInfoT, threadInfoOutCnt: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternThreadInfo(targetAct, flavor, threadInfoOut.rawAddress.toCPointer<ByteVar>(), threadInfoOutCnt.rawAddress.toCPointer<ByteVar>())

internal fun externError(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternError()?.toLong() ?: 0L)

internal fun externBacktrace(buf: MutPtr, sz: CInt): CInt =
    libcUnixBsdAppleAppleMainExternBacktrace(buf.rawAddress.toCPointer<ByteVar>(), sz)

internal fun externBacktraceSymbols(addrs: ConstPtr, sz: CInt): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternBacktraceSymbols(addrs.rawAddress.toCPointer<ByteVar>(), sz)?.toLong() ?: 0L)

internal fun externBacktraceSymbolsFd(addrs: ConstPtr, sz: CInt, fd: CInt) {
    libcUnixBsdAppleAppleMainExternBacktraceSymbolsFd(addrs.rawAddress.toCPointer<ByteVar>(), sz, fd)
}

internal fun externBacktraceFromFp(startfp: MutPtr, array: MutPtr, size: CInt): CInt =
    libcUnixBsdAppleAppleMainExternBacktraceFromFp(startfp.rawAddress.toCPointer<ByteVar>(), array.rawAddress.toCPointer<ByteVar>(), size)

internal fun externBacktraceImageOffsets(array: ConstPtr, imageOffsets: MutPtr, size: CInt) {
    libcUnixBsdAppleAppleMainExternBacktraceImageOffsets(array.rawAddress.toCPointer<ByteVar>(), imageOffsets.rawAddress.toCPointer<ByteVar>(), size)
}

internal fun externBacktraceAsync(array: MutPtr, length: SizeT, taskId: MutPtr): SizeT =
    libcUnixBsdAppleAppleMainExternBacktraceAsync(array.rawAddress.toCPointer<ByteVar>(), length, taskId.rawAddress.toCPointer<ByteVar>())

internal fun externStatfs(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternStatfs(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatfs(fd: CInt, buf: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternFstatfs(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externKevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternKevent(kq, changelist.rawAddress.toCPointer<ByteVar>(), nchanges, eventlist.rawAddress.toCPointer<ByteVar>(), nevents, timeout.rawAddress.toCPointer<ByteVar>())

internal fun externKevent64(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, flags: CUint, timeout: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternKevent64(kq, changelist.rawAddress.toCPointer<ByteVar>(), nchanges, eventlist.rawAddress.toCPointer<ByteVar>(), nevents, flags, timeout.rawAddress.toCPointer<ByteVar>())

internal fun externMount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternMount(src.rawAddress.toCPointer<ByteVar>(), target.rawAddress.toCPointer<ByteVar>(), flags, data.rawAddress.toCPointer<ByteVar>())

internal fun externFmount(src: ConstPtr, fd: CInt, flags: CInt, data: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternFmount(src.rawAddress.toCPointer<ByteVar>(), fd, flags, data.rawAddress.toCPointer<ByteVar>())

internal fun externPtrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    libcUnixBsdAppleAppleMainExternPtrace(request, pid, addr.rawAddress.toCPointer<ByteVar>(), data)

internal fun externQuotactl(special: ConstPtr, cmd: CInt, id: CInt, data: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternQuotactl(special.rawAddress.toCPointer<ByteVar>(), cmd, id, data.rawAddress.toCPointer<ByteVar>())

internal fun externSethostname(name: ConstPtr, len: CInt): CInt =
    libcUnixBsdAppleAppleMainExternSethostname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externSendfile(fd: CInt, s: CInt, offset: OffT, len: MutPtr, hdtr: MutPtr, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternSendfile(fd, s, offset, len.rawAddress.toCPointer<ByteVar>(), hdtr.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFutimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternFutimens(fd, times.rawAddress.toCPointer<ByteVar>())

internal fun externUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixBsdAppleAppleMainExternUtimensat(dirfd, path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag)

internal fun externOpenpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternOpenpty(amaster.rawAddress.toCPointer<ByteVar>(), aslave.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

internal fun externForkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    libcUnixBsdAppleAppleMainExternForkpty(amaster.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

internal fun externLoginTty(fd: CInt): CInt =
    libcUnixBsdAppleAppleMainExternLoginTty(fd)

internal fun externDuplocale(base: LocaleT): LocaleT =
    MutPtr(libcUnixBsdAppleAppleMainExternDuplocale(base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFreelocale(loc: LocaleT): CInt =
    libcUnixBsdAppleAppleMainExternFreelocale(loc.rawAddress.toCPointer<ByteVar>())

internal fun externLocaleconvL(loc: LocaleT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternLocaleconvL(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externNewlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(libcUnixBsdAppleAppleMainExternNewlocale(mask, locale.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externUselocale(loc: LocaleT): LocaleT =
    MutPtr(libcUnixBsdAppleAppleMainExternUselocale(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externQuerylocale(mask: CInt, loc: LocaleT): ConstPtr =
    ConstPtr(libcUnixBsdAppleAppleMainExternQuerylocale(mask, loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetpriority(which: CInt, who: IdT): CInt =
    libcUnixBsdAppleAppleMainExternGetpriority(which, who)

internal fun externSetpriority(which: CInt, who: IdT, prio: CInt): CInt =
    libcUnixBsdAppleAppleMainExternSetpriority(which, who, prio)

internal fun externGetdomainname(name: MutPtr, len: CInt): CInt =
    libcUnixBsdAppleAppleMainExternGetdomainname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externSetdomainname(name: ConstPtr, len: CInt): CInt =
    libcUnixBsdAppleAppleMainExternSetdomainname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externPreadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixBsdAppleAppleMainExternPreadv(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externPwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixBsdAppleAppleMainExternPwritev(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externGetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    libcUnixBsdAppleAppleMainExternGetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, position, flags)

internal fun externFgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT, position: UInt, flags: CInt): SsizeT =
    libcUnixBsdAppleAppleMainExternFgetxattr(filedes, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, position, flags)

internal fun externSetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternSetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, position, flags)

internal fun externFsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, position: UInt, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternFsetxattr(filedes, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, position, flags)

internal fun externListxattr(path: ConstPtr, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    libcUnixBsdAppleAppleMainExternListxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externFlistxattr(filedes: CInt, list: MutPtr, size: SizeT, flags: CInt): SsizeT =
    libcUnixBsdAppleAppleMainExternFlistxattr(filedes, list.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externRemovexattr(path: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternRemovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRenamexNp(from: ConstPtr, to: ConstPtr, flags: CUint): CInt =
    libcUnixBsdAppleAppleMainExternRenamexNp(from.rawAddress.toCPointer<ByteVar>(), to.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRenameatxNp(fromfd: CInt, from: ConstPtr, tofd: CInt, to: ConstPtr, flags: CUint): CInt =
    libcUnixBsdAppleAppleMainExternRenameatxNp(fromfd, from.rawAddress.toCPointer<ByteVar>(), tofd, to.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFremovexattr(filedes: CInt, name: ConstPtr, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternFremovexattr(filedes, name.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externGetgrouplist(name: ConstPtr, basegid: CInt, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternGetgrouplist(name.rawAddress.toCPointer<ByteVar>(), basegid, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>())

internal fun externInitgroups(user: ConstPtr, basegroup: CInt): CInt =
    libcUnixBsdAppleAppleMainExternInitgroups(user.rawAddress.toCPointer<ByteVar>(), basegroup)

internal fun externWaitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixBsdAppleAppleMainExternWaitid(idtype, id, infop.rawAddress.toCPointer<ByteVar>(), options)

internal fun externBrk(addr: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternBrk(addr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSbrk(increment: CInt): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternSbrk(increment)?.toLong() ?: 0L)

internal fun externSettimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternSettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>())

internal fun externDyldImageCount(): UInt =
    libcUnixBsdAppleAppleMainExternDyldImageCount()

internal fun externDyldGetImageHeader(imageIndex: UInt): ConstPtr =
    ConstPtr(libcUnixBsdAppleAppleMainExternDyldGetImageHeader(imageIndex)?.toLong() ?: 0L)

internal fun externDyldGetImageVmaddrSlide(imageIndex: UInt): IntptrT =
    libcUnixBsdAppleAppleMainExternDyldGetImageVmaddrSlide(imageIndex)

internal fun externDyldGetImageName(imageIndex: UInt): ConstPtr =
    ConstPtr(libcUnixBsdAppleAppleMainExternDyldGetImageName(imageIndex)?.toLong() ?: 0L)

internal fun externPosixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawn(pid.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnp(pid.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>(), fileActions.rawAddress.toCPointer<ByteVar>(), attrp.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrInit(attr: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrDestroy(attr: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrGetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrSetsigdefault(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrGetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrSetsigmask(attr.rawAddress.toCPointer<ByteVar>(), default.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrGetflags(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrSetflags(attr.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externPosixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrGetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrSetpgroup(attr.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externPosixSpawnattrSetarchprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrSetarchprefNp(attr.rawAddress.toCPointer<ByteVar>(), count, pref.rawAddress.toCPointer<ByteVar>(), subpref.rawAddress.toCPointer<ByteVar>(), ocount.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetarchprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, subpref: MutPtr, ocount: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrGetarchprefNp(attr.rawAddress.toCPointer<ByteVar>(), count, pref.rawAddress.toCPointer<ByteVar>(), subpref.rawAddress.toCPointer<ByteVar>(), ocount.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrGetbinprefNp(attr: ConstPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrGetbinprefNp(attr.rawAddress.toCPointer<ByteVar>(), count, pref.rawAddress.toCPointer<ByteVar>(), ocount.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnattrSetbinprefNp(attr: MutPtr, count: SizeT, pref: MutPtr, ocount: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnattrSetbinprefNp(attr.rawAddress.toCPointer<ByteVar>(), count, pref.rawAddress.toCPointer<ByteVar>(), ocount.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsInit(actions: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsInit(actions.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsDestroy(actions.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsAddopen(actions.rawAddress.toCPointer<ByteVar>(), fd, path.rawAddress.toCPointer<ByteVar>(), oflag, mode)

internal fun externPosixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsAddclose(actions.rawAddress.toCPointer<ByteVar>(), fd)

internal fun externPosixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    libcUnixBsdAppleAppleMainExternPosixSpawnFileActionsAdddup2(actions.rawAddress.toCPointer<ByteVar>(), fd, newfd)

internal fun externUname(buf: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternUname(buf.rawAddress.toCPointer<ByteVar>())

internal fun externConnectx(socket: CInt, endpoints: ConstPtr, associd: SaeAssocidT, flags: CUint, iov: ConstPtr, iovcnt: CUint, len: MutPtr, connid: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternConnectx(socket, endpoints.rawAddress.toCPointer<ByteVar>(), associd, flags, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, len.rawAddress.toCPointer<ByteVar>(), connid.rawAddress.toCPointer<ByteVar>())

internal fun externDisconnectx(socket: CInt, associd: SaeAssocidT, connid: SaeConnidT): CInt =
    libcUnixBsdAppleAppleMainExternDisconnectx(socket, associd, connid)

internal fun externNtpAdjtime(buf: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternNtpAdjtime(buf.rawAddress.toCPointer<ByteVar>())

internal fun externNtpGettime(buf: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternNtpGettime(buf.rawAddress.toCPointer<ByteVar>())

internal fun externGetmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternGetmntinfo(mntbufp.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externGetfsstat(mntbufp: MutPtr, bufsize: CInt, flags: CInt): CInt =
    libcUnixBsdAppleAppleMainExternGetfsstat(mntbufp.rawAddress.toCPointer<ByteVar>(), bufsize, flags)

internal fun externClonefile(src: ConstPtr, dst: ConstPtr, flags: UInt): CInt =
    libcUnixBsdAppleAppleMainExternClonefile(src.rawAddress.toCPointer<ByteVar>(), dst.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externClonefileat(srcDirfd: CInt, src: ConstPtr, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    libcUnixBsdAppleAppleMainExternClonefileat(srcDirfd, src.rawAddress.toCPointer<ByteVar>(), dstDirfd, dst.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFclonefileat(srcfd: CInt, dstDirfd: CInt, dst: ConstPtr, flags: UInt): CInt =
    libcUnixBsdAppleAppleMainExternFclonefileat(srcfd, dstDirfd, dst.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externCopyfile(from: ConstPtr, to: ConstPtr, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    libcUnixBsdAppleAppleMainExternCopyfile(from.rawAddress.toCPointer<ByteVar>(), to.rawAddress.toCPointer<ByteVar>(), state.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFcopyfile(from: CInt, to: CInt, state: CopyfileStateT, flags: CopyfileFlagsT): CInt =
    libcUnixBsdAppleAppleMainExternFcopyfile(from, to, state.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externCopyfileStateFree(s: CopyfileStateT): CInt =
    libcUnixBsdAppleAppleMainExternCopyfileStateFree(s.rawAddress.toCPointer<ByteVar>())

internal fun externCopyfileStateAlloc(): CopyfileStateT =
    MutPtr(libcUnixBsdAppleAppleMainExternCopyfileStateAlloc()?.toLong() ?: 0L)

internal fun externCopyfileStateGet(s: CopyfileStateT, flags: UInt, dst: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternCopyfileStateGet(s.rawAddress.toCPointer<ByteVar>(), flags, dst.rawAddress.toCPointer<ByteVar>())

internal fun externCopyfileStateSet(s: CopyfileStateT, flags: UInt, src: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternCopyfileStateSet(s.rawAddress.toCPointer<ByteVar>(), flags, src.rawAddress.toCPointer<ByteVar>())

internal fun externMachErrorString(errorValue: MachErrorT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMachErrorString(errorValue)?.toLong() ?: 0L)

internal fun externMemsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternMemsetS(s.rawAddress.toCPointer<ByteVar>(), smax, c, n)

internal fun externMemsetPattern4(b: MutPtr, pattern4: ConstPtr, len: SizeT) {
    libcUnixBsdAppleAppleMainExternMemsetPattern4(b.rawAddress.toCPointer<ByteVar>(), pattern4.rawAddress.toCPointer<ByteVar>(), len)
}

internal fun externMemsetPattern8(b: MutPtr, pattern8: ConstPtr, len: SizeT) {
    libcUnixBsdAppleAppleMainExternMemsetPattern8(b.rawAddress.toCPointer<ByteVar>(), pattern8.rawAddress.toCPointer<ByteVar>(), len)
}

internal fun externMemsetPattern16(b: MutPtr, pattern16: ConstPtr, len: SizeT) {
    libcUnixBsdAppleAppleMainExternMemsetPattern16(b.rawAddress.toCPointer<ByteVar>(), pattern16.rawAddress.toCPointer<ByteVar>(), len)
}

internal fun externStrtonum(numstr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstrp: MutPtr): CLonglong =
    libcUnixBsdAppleAppleMainExternStrtonum(numstr.rawAddress.toCPointer<ByteVar>(), minval, maxval, errstrp.rawAddress.toCPointer<ByteVar>())

internal fun externMstats(): Mstats =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externMstats")

internal fun externMallocPrintf(format: ConstPtr, vararg variadicArgs: Long) {
    libcUnixBsdAppleAppleMainExternMallocPrintf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

internal fun externMallocZoneCheck(zone: MutPtr): BooleanT =
    libcUnixBsdAppleAppleMainExternMallocZoneCheck(zone.rawAddress.toCPointer<ByteVar>())

internal fun externMallocZonePrint(zone: MutPtr, verbose: BooleanT) {
    libcUnixBsdAppleAppleMainExternMallocZonePrint(zone.rawAddress.toCPointer<ByteVar>(), verbose)
}

internal fun externMallocZoneStatistics(zone: MutPtr, stats: MutPtr) {
    libcUnixBsdAppleAppleMainExternMallocZoneStatistics(zone.rawAddress.toCPointer<ByteVar>(), stats.rawAddress.toCPointer<ByteVar>())
}

internal fun externMallocZoneLog(zone: MutPtr, address: MutPtr) {
    libcUnixBsdAppleAppleMainExternMallocZoneLog(zone.rawAddress.toCPointer<ByteVar>(), address.rawAddress.toCPointer<ByteVar>())
}

internal fun externMallocZonePrintPtrInfo(ptr: MutPtr) {
    libcUnixBsdAppleAppleMainExternMallocZonePrintPtrInfo(ptr.rawAddress.toCPointer<ByteVar>())
}

internal fun externMallocDefaultZone(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMallocDefaultZone()?.toLong() ?: 0L)

internal fun externMallocZoneFromPtr(ptr: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMallocZoneFromPtr(ptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMallocZoneMalloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMallocZoneMalloc(zone.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externMallocZoneValloc(zone: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMallocZoneValloc(zone.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externMallocZoneCalloc(zone: MutPtr, numItems: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMallocZoneCalloc(zone.rawAddress.toCPointer<ByteVar>(), numItems, size)?.toLong() ?: 0L)

internal fun externMallocZoneRealloc(zone: MutPtr, ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMallocZoneRealloc(zone.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externMallocZoneFree(zone: MutPtr, ptr: MutPtr) {
    libcUnixBsdAppleAppleMainExternMallocZoneFree(zone.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())
}

internal fun externProcListpids(t: UInt, typeinfo: UInt, buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcListpids(t, typeinfo, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcListallpids(buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcListallpids(buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcListpgrppids(pgrpid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcListpgrppids(pgrpid, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcListchildpids(ppid: PidT, buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcListchildpids(ppid, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcPidinfo(pid: CInt, flavor: CInt, arg: ULong, buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcPidinfo(pid, flavor, arg, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcPidfdinfo(pid: CInt, fd: CInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcPidfdinfo(pid, fd, flavor, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcPidfileportinfo(pid: CInt, fileport: UInt, flavor: CInt, buffer: MutPtr, buffersize: CInt): CInt =
    libcUnixBsdAppleAppleMainExternProcPidfileportinfo(pid, fileport, flavor, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcPidpath(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    libcUnixBsdAppleAppleMainExternProcPidpath(pid, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcName(pid: CInt, buffer: MutPtr, buffersize: UInt): CInt =
    libcUnixBsdAppleAppleMainExternProcName(pid, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcRegionfilename(pid: CInt, address: ULong, buffer: MutPtr, buffersize: UInt): CInt =
    libcUnixBsdAppleAppleMainExternProcRegionfilename(pid, address, buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcKmsgbuf(buffer: MutPtr, buffersize: UInt): CInt =
    libcUnixBsdAppleAppleMainExternProcKmsgbuf(buffer.rawAddress.toCPointer<ByteVar>(), buffersize)

internal fun externProcLibversion(major: MutPtr, minor: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternProcLibversion(major.rawAddress.toCPointer<ByteVar>(), minor.rawAddress.toCPointer<ByteVar>())

internal fun externProcPidRusage(pid: CInt, flavor: CInt, buffer: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternProcPidRusage(pid, flavor, buffer.rawAddress.toCPointer<ByteVar>())

internal fun externProcSetNoSmt(): CInt =
    libcUnixBsdAppleAppleMainExternProcSetNoSmt()

internal fun externProcSetthreadNoSmt(): CInt =
    libcUnixBsdAppleAppleMainExternProcSetthreadNoSmt()

internal fun externProcSetCsm(flags: UInt): CInt =
    libcUnixBsdAppleAppleMainExternProcSetCsm(flags)

internal fun externProcSetthreadCsm(flags: UInt): CInt =
    libcUnixBsdAppleAppleMainExternProcSetthreadCsm(flags)

internal fun externGethostuuid(id: MutPtr, timeout: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternGethostuuid(id.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

internal fun externGethostid(): CLong =
    libcUnixBsdAppleAppleMainExternGethostid()

internal fun externSethostid(hostid: CLong) {
    libcUnixBsdAppleAppleMainExternSethostid(hostid)
}

internal fun externCCRandomGenerateBytes(bytes: MutPtr, size: SizeT): CCRNGStatus =
    libcUnixBsdAppleAppleMainExternCCRandomGenerateBytes(bytes.rawAddress.toCPointer<ByteVar>(), size)

internal fun externGetentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externNsgetExecutablePath(buf: MutPtr, bufsize: MutPtr): CInt =
    libcUnixBsdAppleAppleMainExternNsgetExecutablePath(buf.rawAddress.toCPointer<ByteVar>(), bufsize.rawAddress.toCPointer<ByteVar>())

internal fun externNsgetArgv(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternNsgetArgv()?.toLong() ?: 0L)

internal fun externNsgetArgc(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternNsgetArgc()?.toLong() ?: 0L)

internal fun externNsgetEnviron(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternNsgetEnviron()?.toLong() ?: 0L)

internal fun externNsgetProgname(): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternNsgetProgname()?.toLong() ?: 0L)

internal fun externMachVmMap(targetTask: VmMapT, address: MutPtr, size: MachVmSizeT, mask: MachVmOffsetT, flags: CInt, obj: MemEntryNamePortT, offset: MemoryObjectOffsetT, copy: BooleanT, curProtection: VmProtT, maxProtection: VmProtT, inheritance: VmInheritT): KernReturnT =
    libcUnixBsdAppleAppleMainExternMachVmMap(targetTask, address.rawAddress.toCPointer<ByteVar>(), size, mask, flags, obj, offset, copy, curProtection, maxProtection, inheritance)

internal fun externVmAllocate(targetTask: VmMapT, address: MutPtr, size: VmSizeT, flags: CInt): KernReturnT =
    libcUnixBsdAppleAppleMainExternVmAllocate(targetTask, address.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externVmDeallocate(targetTask: VmMapT, address: VmAddressT, size: VmSizeT): KernReturnT =
    libcUnixBsdAppleAppleMainExternVmDeallocate(targetTask, address, size)

internal fun externHostStatistics64(hostPriv: HostT, flavor: HostFlavorT, hostInfo64Out: HostInfo64T, hostInfo64OutCnt: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternHostStatistics64(hostPriv, flavor, hostInfo64Out.rawAddress.toCPointer<ByteVar>(), hostInfo64OutCnt.rawAddress.toCPointer<ByteVar>())

internal fun externHostProcessorInfo(host: HostT, flavor: ProcessorFlavorT, outProcessorCount: MutPtr, outProcessorInfo: MutPtr, outProcessorInfoCnt: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternHostProcessorInfo(host, flavor, outProcessorCount.rawAddress.toCPointer<ByteVar>(), outProcessorInfo.rawAddress.toCPointer<ByteVar>(), outProcessorInfoCnt.rawAddress.toCPointer<ByteVar>())

internal fun externTaskForPid(host: MachPortT, pid: PidT, task: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternTaskForPid(host, pid, task.rawAddress.toCPointer<ByteVar>())

internal fun externTaskInfo(host: MachPortT, flavor: TaskFlavorT, taskInfoOut: TaskInfoT, taskInfoCount: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternTaskInfo(host, flavor, taskInfoOut.rawAddress.toCPointer<ByteVar>(), taskInfoCount.rawAddress.toCPointer<ByteVar>())

internal fun externTaskCreate(targetTask: TaskT, ledgers: LedgerArrayT, ledgersCnt: MachMsgTypeNumberT, inheritMemory: BooleanT, childTask: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternTaskCreate(targetTask, ledgers.rawAddress.toCPointer<ByteVar>(), ledgersCnt, inheritMemory, childTask.rawAddress.toCPointer<ByteVar>())

internal fun externTaskTerminate(targetTask: TaskT): KernReturnT =
    libcUnixBsdAppleAppleMainExternTaskTerminate(targetTask)

internal fun externTaskThreads(targetTask: TaskInspectT, actList: MutPtr, actListCnt: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternTaskThreads(targetTask, actList.rawAddress.toCPointer<ByteVar>(), actListCnt.rawAddress.toCPointer<ByteVar>())

internal fun externHostStatistics(hostPriv: HostT, flavor: HostFlavorT, hostInfoOut: HostInfoT, hostInfoOutCnt: MutPtr): KernReturnT =
    libcUnixBsdAppleAppleMainExternHostStatistics(hostPriv, flavor, hostInfoOut.rawAddress.toCPointer<ByteVar>(), hostInfoOutCnt.rawAddress.toCPointer<ByteVar>())

internal fun externSysdirStartSearchPathEnumeration(dir: SysdirSearchPathDirectoryT, domainMask: SysdirSearchPathDomainMaskT): SysdirSearchPathEnumerationState =
    libcUnixBsdAppleAppleMainExternSysdirStartSearchPathEnumeration(dir.toUInt(), domainMask.toUInt())

internal fun externSysdirGetNextSearchPathEnumeration(state: SysdirSearchPathEnumerationState, path: MutPtr): SysdirSearchPathEnumerationState =
    libcUnixBsdAppleAppleMainExternSysdirGetNextSearchPathEnumeration(state, path.rawAddress.toCPointer<ByteVar>())

internal fun externGetattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    libcUnixBsdAppleAppleMainExternGetattrlist(path.rawAddress.toCPointer<ByteVar>(), attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externFgetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    libcUnixBsdAppleAppleMainExternFgetattrlist(fd, attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externGetattrlistat(fd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: CUlong): CInt =
    libcUnixBsdAppleAppleMainExternGetattrlistat(fd, path.rawAddress.toCPointer<ByteVar>(), attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externSetattrlist(path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    libcUnixBsdAppleAppleMainExternSetattrlist(path.rawAddress.toCPointer<ByteVar>(), attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externFsetattrlist(fd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    libcUnixBsdAppleAppleMainExternFsetattrlist(fd, attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externSetattrlistat(dirFd: CInt, path: ConstPtr, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: UInt): CInt =
    libcUnixBsdAppleAppleMainExternSetattrlistat(dirFd, path.rawAddress.toCPointer<ByteVar>(), attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externGetattrlistbulk(dirfd: CInt, attrList: MutPtr, attrBuf: MutPtr, attrBufSize: SizeT, options: ULong): CInt =
    libcUnixBsdAppleAppleMainExternGetattrlistbulk(dirfd, attrList.rawAddress.toCPointer<ByteVar>(), attrBuf.rawAddress.toCPointer<ByteVar>(), attrBufSize, options)

internal fun externMallocSize(ptr: ConstPtr): SizeT =
    libcUnixBsdAppleAppleMainExternMallocSize(ptr.rawAddress.toCPointer<ByteVar>())

internal fun externMallocGoodSize(size: SizeT): SizeT =
    libcUnixBsdAppleAppleMainExternMallocGoodSize(size)

internal fun externDirname(path: MutPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternDirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externBasename(path: MutPtr): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixBsdAppleAppleMainExternMkfifoat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externMknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixBsdAppleAppleMainExternMknodat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, dev)

internal fun externFreadlink(fd: CInt, buf: MutPtr, size: SizeT): CInt =
    libcUnixBsdAppleAppleMainExternFreadlink(fd, buf.rawAddress.toCPointer<ByteVar>(), size)

internal fun externExecvP(file: ConstPtr, searchPath: ConstPtr, argv: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternExecvP(file.rawAddress.toCPointer<ByteVar>(), searchPath.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externQsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: QsortRComparCallback?) {
    libcUnixBsdAppleAppleMainExternQsortR(base.rawAddress.toCPointer<ByteVar>(), num, size, arg.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

internal fun externClockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    libcUnixBsdAppleAppleMainExternClockSettime(clockId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externMemmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(libcUnixBsdAppleAppleMainExternMemmem(haystack.rawAddress.toCPointer<ByteVar>(), haystacklen, needle.rawAddress.toCPointer<ByteVar>(), needlelen)?.toLong() ?: 0L)

internal fun externTaskSetInfo(targetTask: TaskT, flavor: TaskFlavorT, taskInfoIn: TaskInfoT, taskInfoInCnt: MachMsgTypeNumberT): KernReturnT =
    libcUnixBsdAppleAppleMainExternTaskSetInfo(targetTask, flavor, taskInfoIn.rawAddress.toCPointer<ByteVar>(), taskInfoInCnt)

internal fun externIconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(libcUnixBsdAppleAppleMainExternIconvOpen(tocode.rawAddress.toCPointer<ByteVar>(), fromcode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externIconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    libcUnixBsdAppleAppleMainExternIconv(cd.rawAddress.toCPointer<ByteVar>(), inbuf.rawAddress.toCPointer<ByteVar>(), inbytesleft.rawAddress.toCPointer<ByteVar>(), outbuf.rawAddress.toCPointer<ByteVar>(), outbytesleft.rawAddress.toCPointer<ByteVar>())

internal fun externIconvClose(cd: IconvT): CInt =
    libcUnixBsdAppleAppleMainExternIconvClose(cd.rawAddress.toCPointer<ByteVar>())
