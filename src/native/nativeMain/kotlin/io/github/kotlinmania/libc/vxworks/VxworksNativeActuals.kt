@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.vxworks

import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.vxworks.aarch64.WcharT
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAbort
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAccept
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAccess
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAlarm
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAlignedAlloc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAtexit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAtof
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAtoi
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAtol
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksAtoll
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksBind
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCalloc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCfgetospeed
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCfmakeraw
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCfsetispeed
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCfsetospeed
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksChdir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksChmod
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksChown
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksClockGetres
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksClockGettime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksClockNanosleep
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksClockSettime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksClose
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksClosedir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCloselog
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksConfstr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksConnect
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksCreat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDifftime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDladdr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDlclose
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDlerror
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDlopen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDlsym
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDup
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksDup2
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksErrnoGet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksErrnoSet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksExit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFchdir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFchmod
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFchmodat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFchown
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFchownat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFclose
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFcntl
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFdopen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFeof
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFerror
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFflush
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFgetc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFgetpos
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFgets
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFileno
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFnmatch
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFopen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFpathconf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFprintf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFputc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFputs
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFread
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFree
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFreeaddrinfo
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFreopen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFscanf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFseek
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFseeko
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFsetpos
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFstat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFsync
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFtell
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFtello
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFtruncate
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFutimens
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksFwrite
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGaiStrerror
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetaddrinfo
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetchar
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetcharUnlocked
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetcwd
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetegid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetenv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGeteuid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetgid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetgroups
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGethostname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetline
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetlogin
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetopt
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetpeername
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetpid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetppid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetprotobyname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetprotobynumber
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetservbyname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetsockname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetsockopt
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGettimeofday
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGetuid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGmtime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksGmtimeR
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIoctl
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsalnum
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsalpha
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsatty
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsblank
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIscntrl
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsdigit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsgraph
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIslower
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsprint
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIspunct
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsspace
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsupper
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksIsxdigit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksKill
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLink
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLinkat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksListen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLocaleconv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLocaltime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLocaltimeR
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLseek
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksLstat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMalloc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemalign
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemccpy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemchr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemcmp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemcpy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemmove
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMemset
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMkdir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMkdtemp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMkfifo
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMkstemp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMktime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMlockall
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMmap
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMprotect
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqClose
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqGetattr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqOpen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqReceive
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqSend
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqSetattr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqTimedreceive
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqTimedsend
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMqUnlink
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMsync
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMunlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMunlockall
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksMunmap
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksNanosleep
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksOpen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksOpendir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksOpenlog
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPathIsAbsolute
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPathconf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPause
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPclose
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPerror
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPipe
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPoll
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPrintf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAtfork
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrGetname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrGetstacksize
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrSetdetachstate
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrSetinheritsched
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrSetname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrSetschedpolicy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadAttrSetstacksize
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondBroadcast
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondSignal
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondTimedwait
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondWait
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondattrDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondattrGetclock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondattrInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCondattrSetclock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadCreate
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadDetach
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadEqual
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadExit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadGetschedparam
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadGetspecific
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadJoin
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadKeyCreate
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadKeyDelete
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexLock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexTimedlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexTrylock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexUnlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexattrDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexattrInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadMutexattrSettype
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockRdlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockTimedrdlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockTimedwrlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockTryrdlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockTrywrlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockUnlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockWrlock
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockattrDestroy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockattrInit
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadRwlockattrSetmaxreaders
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadSelf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadSetschedparam
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadSetspecific
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPthreadSigmask
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPutchar
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPutcharUnlocked
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPutenv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksPuts
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRaise
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRandABytes
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRandBytes
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRandSecure
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRandUBytes
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRead
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksReaddir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksReaddirR
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksReadlink
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksReadv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRealloc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRealpath
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRecv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRecvfrom
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRecvmsg
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRemove
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRename
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRewind
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRewinddir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRmdir
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRtpInfoGet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksRtpSpawn
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksScanf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedGetPriorityMax
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedGetPriorityMin
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedGetparam
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedGetscheduler
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedRrGetInterval
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedSetparam
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedSetscheduler
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSchedYield
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSend
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSendmsg
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSendto
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetbuf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetegid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetenv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSeteuid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetgid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetlocale
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetlogmask
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetpgid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetsockopt
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetuid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSetvbuf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksShmOpen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksShmUnlink
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksShutdown
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigaction
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigaddset
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigdelset
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigemptyset
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigfillset
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigismember
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSignal
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigpending
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigprocmask
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSigqueue
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSleep
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSnprintf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSocket
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSprintf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSscanf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrcasecmp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrcat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrchr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrcmp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrcoll
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrcpy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrcspn
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrdup
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrerror
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrerrorR
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrlen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrncasecmp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrncat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrncmp
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrncpy
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrnlen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrpbrk
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrrchr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrspn
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrstr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtod
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtof
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtok
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtol
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtoll
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtoul
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrtoull
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksStrxfrm
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSymlink
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSymlinkat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSysconf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSyslog
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksSystem
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTaskDelay
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTaskIdSelf
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTaskKill
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTaskNameGet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTaskNameSet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTcflush
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTcgetattr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTcsendbreak
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTcsetattr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTimegm
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTimes
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTmpfile
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTmpnam
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTolower
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksToupper
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTruncate
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksTtyname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUmask
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUname
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUngetc
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUnlink
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUnlinkat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUnsetenv
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUsleep
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUtime
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUtimensat
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksUtimes
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksVxCpuConfiguredGet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksVxCpuEnabledGet
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWait
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWaitpid
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWcslen
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWcstombs
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWmemchr
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWrite
import io.github.kotlinmania.libc.vxworks.cinterop.libcVxworksWritev
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCFloat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun isalnum(c: CInt): CInt =
    libcVxworksIsalnum(c.toInt()).toCInt()

public actual fun isalpha(c: CInt): CInt =
    libcVxworksIsalpha(c.toInt()).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    libcVxworksIscntrl(c.toInt()).toCInt()

public actual fun isdigit(c: CInt): CInt =
    libcVxworksIsdigit(c.toInt()).toCInt()

public actual fun isgraph(c: CInt): CInt =
    libcVxworksIsgraph(c.toInt()).toCInt()

public actual fun islower(c: CInt): CInt =
    libcVxworksIslower(c.toInt()).toCInt()

public actual fun isprint(c: CInt): CInt =
    libcVxworksIsprint(c.toInt()).toCInt()

public actual fun ispunct(c: CInt): CInt =
    libcVxworksIspunct(c.toInt()).toCInt()

public actual fun isspace(c: CInt): CInt =
    libcVxworksIsspace(c.toInt()).toCInt()

public actual fun isupper(c: CInt): CInt =
    libcVxworksIsupper(c.toInt()).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    libcVxworksIsxdigit(c.toInt()).toCInt()

public actual fun isblank(c: CInt): CInt =
    libcVxworksIsblank(c.toInt()).toCInt()

public actual fun tolower(c: CInt): CInt =
    libcVxworksTolower(c.toInt()).toCInt()

public actual fun toupper(c: CInt): CInt =
    libcVxworksToupper(c.toInt()).toCInt()

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcVxworksFopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(libcVxworksFreopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fflush(file: MutPtr): CInt =
    libcVxworksFflush(file.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fclose(file: MutPtr): CInt =
    libcVxworksFclose(file.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun remove(filename: ConstPtr): CInt =
    libcVxworksRemove(filename.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun rename(oldname: ConstPtr, newname: ConstPtr): CInt =
    libcVxworksRename(oldname.rawAddress.toCPointer<ByteVar>(), newname.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(libcVxworksTmpfile()?.toLong() ?: 0L)

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    libcVxworksSetvbuf(stream.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), mode.toInt(), size.toULong()).toCInt()

public actual fun setbuf(stream: MutPtr, buf: MutPtr) {
    libcVxworksSetbuf(stream.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun getchar(): CInt =
    libcVxworksGetchar().toCInt()

public actual fun putchar(c: CInt): CInt =
    libcVxworksPutchar(c.toInt()).toCInt()

public actual fun fgetc(stream: MutPtr): CInt =
    libcVxworksFgetc(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(libcVxworksFgets(buf.rawAddress.toCPointer<ByteVar>(), n.toInt(), stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    libcVxworksFputc(c.toInt(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    libcVxworksFputs(s.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun puts(s: ConstPtr): CInt =
    libcVxworksPuts(s.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    libcVxworksUngetc(c.toInt(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcVxworksFread(ptr.rawAddress.toCPointer<ByteVar>(), size.toULong(), nobj.toULong(), stream.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcVxworksFwrite(ptr.rawAddress.toCPointer<ByteVar>(), size.toULong(), nobj.toULong(), stream.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    libcVxworksFseek(stream.rawAddress.toCPointer<ByteVar>(), offset.toLong(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    libcVxworksFtell(stream.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun rewind(stream: MutPtr) {
    libcVxworksRewind(stream.rawAddress.toCPointer<ByteVar>())
}

public actual fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    libcVxworksFgetpos(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    libcVxworksFsetpos(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun feof(stream: MutPtr): CInt =
    libcVxworksFeof(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    libcVxworksFerror(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun perror(s: ConstPtr) {
    libcVxworksPerror(s.rawAddress.toCPointer<ByteVar>())
}

public actual fun atof(s: ConstPtr): CDouble =
    libcVxworksAtof(s.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun atoi(s: ConstPtr): CInt =
    libcVxworksAtoi(s.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun atol(s: ConstPtr): CLong =
    libcVxworksAtol(s.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun atoll(s: ConstPtr): CLonglong =
    libcVxworksAtoll(s.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun strtod(s: ConstPtr, endp: MutPtr): CDouble =
    libcVxworksStrtod(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>()).toCDouble()

public actual fun strtof(s: ConstPtr, endp: MutPtr): CFloat =
    libcVxworksStrtof(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>()).toCFloat()

public actual fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    libcVxworksStrtol(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCLong()

public actual fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    libcVxworksStrtoll(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCLonglong()

public actual fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    libcVxworksStrtoul(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCUlong()

public actual fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    libcVxworksStrtoull(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base.toInt()).toCUlonglong()

public actual fun calloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(libcVxworksCalloc(nobj.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun malloc(size: SizeT): MutPtr =
    MutPtr(libcVxworksMalloc(size.toULong())?.toLong() ?: 0L)

public actual fun realloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcVxworksRealloc(p.rawAddress.toCPointer<ByteVar>(), size.toULong())?.toLong() ?: 0L)

public actual fun free(p: MutPtr) {
    libcVxworksFree(p.rawAddress.toCPointer<ByteVar>())
}

public actual fun abort(): Nothing {
    libcVxworksAbort()
    kmAbort()
}

public actual fun exit(status: CInt): Nothing {
    libcVxworksExit(status.toInt())
    kmAbort()
}

public actual fun atexit(cb: CFnPtr): CInt =
    libcVxworksAtexit(cb.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun system(s: ConstPtr): CInt =
    libcVxworksSystem(s.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getenv(s: ConstPtr): MutPtr =
    MutPtr(libcVxworksGetenv(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun cfgetospeed(termios: ConstPtr): SpeedT =
    libcVxworksCfgetospeed(termios.rawAddress.toCPointer<ByteVar>()).toCUint()

public actual fun cfmakeraw(termios: MutPtr): CInt =
    libcVxworksCfmakeraw(termios.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    libcVxworksCfsetispeed(termios.rawAddress.toCPointer<ByteVar>(), speed.toUInt()).toCInt()

public actual fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    libcVxworksCfsetospeed(termios.rawAddress.toCPointer<ByteVar>(), speed.toUInt()).toCInt()

public actual fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(libcVxworksStrcpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcVxworksStrncpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun strcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcVxworksStrcat(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcVxworksStrncat(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    libcVxworksStrcmp(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcVxworksStrncmp(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n.toULong()).toCInt()

public actual fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    libcVxworksStrcoll(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcVxworksStrchr(cs.rawAddress.toCPointer<ByteVar>(), c.toInt())?.toLong() ?: 0L)

public actual fun strrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcVxworksStrrchr(cs.rawAddress.toCPointer<ByteVar>(), c.toInt())?.toLong() ?: 0L)

public actual fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    libcVxworksStrspn(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    libcVxworksStrcspn(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun strdup(cs: ConstPtr): MutPtr =
    MutPtr(libcVxworksStrdup(cs.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcVxworksStrpbrk(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcVxworksStrstr(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    libcVxworksStrcasecmp(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    libcVxworksStrncasecmp(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>(), n.toULong()).toCInt()

public actual fun strlen(cs: ConstPtr): SizeT =
    libcVxworksStrlen(cs.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun strnlen(cs: ConstPtr, n: SizeT): SizeT =
    libcVxworksStrnlen(cs.rawAddress.toCPointer<ByteVar>(), n.toULong()).toUsize()

public actual fun strerror(n: CInt): MutPtr =
    MutPtr(libcVxworksStrerror(n.toInt())?.toLong() ?: 0L)

public actual fun strtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(libcVxworksStrtok(s.rawAddress.toCPointer<ByteVar>(), t.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    libcVxworksStrxfrm(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n.toULong()).toUsize()

public actual fun wcslen(buf: ConstPtr): SizeT =
    libcVxworksWcslen(buf.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    libcVxworksWcstombs(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong()).toUsize()

public actual fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcVxworksMemchr(cx.rawAddress.toCPointer<ByteVar>(), c.toInt(), n.toULong())?.toLong() ?: 0L)

public actual fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(libcVxworksWmemchr(cx.rawAddress.toCPointer<ByteVar>(), c, n.toULong())?.toLong() ?: 0L)

public actual fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcVxworksMemcmp(cx.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n.toULong()).toCInt()

public actual fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcVxworksMemcpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcVxworksMemccpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), c.toInt(), n.toULong())?.toLong() ?: 0L)

public actual fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcVxworksMemmove(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n.toULong())?.toLong() ?: 0L)

public actual fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcVxworksMemset(dest.rawAddress.toCPointer<ByteVar>(), c.toInt(), n.toULong())?.toLong() ?: 0L)

public actual fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(libcVxworksAlignedAlloc(alignment.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun uname(buf: MutPtr): CInt =
    libcVxworksUname(buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun times(buf: MutPtr): ClockT =
    libcVxworksTimes(buf.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun tcflush(fd: CInt, action: CInt): CInt =
    libcVxworksTcflush(fd.toInt(), action.toInt()).toCInt()

public actual fun pclose(stream: MutPtr): CInt =
    libcVxworksPclose(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mkdtemp(template: MutPtr): MutPtr =
    MutPtr(libcVxworksMkdtemp(template.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    libcVxworksLinkat(olddirfd.toInt(), oldpath.rawAddress.toCPointer<ByteVar>(), newdirfd.toInt(), newpath.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    libcVxworksUnlinkat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun getprotobyname(name: ConstPtr): MutPtr =
    MutPtr(libcVxworksGetprotobyname(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getprotobynumber(proto: CInt): MutPtr =
    MutPtr(libcVxworksGetprotobynumber(proto.toInt())?.toLong() ?: 0L)

public actual fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(libcVxworksGetservbyname(name.rawAddress.toCPointer<ByteVar>(), proto.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    libcVxworksFchownat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), owner.toUShort(), group.toUShort(), flags.toInt()).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksFprintf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksPrintf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksSnprintf(s.rawAddress.toCPointer<ByteVar>(), n.toULong(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksSprintf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksFscanf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksScanf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcVxworksSscanf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun getcharUnlocked(): CInt =
    libcVxworksGetcharUnlocked().toCInt()

public actual fun putcharUnlocked(c: CInt): CInt =
    libcVxworksPutcharUnlocked(c.toInt()).toCInt()

public actual fun stat(path: ConstPtr, buf: MutPtr): CInt =
    libcVxworksStat(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(libcVxworksFdopen(fd.toInt(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fileno(stream: MutPtr): CInt =
    libcVxworksFileno(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun creat(path: ConstPtr, mode: ModeT): CInt =
    libcVxworksCreat(path.rawAddress.toCPointer<ByteVar>(), mode.toInt()).toCInt()

public actual fun rewinddir(dirp: MutPtr) {
    libcVxworksRewinddir(dirp.rawAddress.toCPointer<ByteVar>())
}

public actual fun fchown(fd: CInt, owner: UidT, group: GidT): CInt =
    libcVxworksFchown(fd.toInt(), owner.toUShort(), group.toUShort()).toCInt()

public actual fun access(path: ConstPtr, amode: CInt): CInt =
    libcVxworksAccess(path.rawAddress.toCPointer<ByteVar>(), amode.toInt()).toCInt()

public actual fun alarm(seconds: CUint): CUint =
    libcVxworksAlarm(seconds.toUInt()).toCUint()

public actual fun fchdir(dirfd: CInt): CInt =
    libcVxworksFchdir(dirfd.toInt()).toCInt()

public actual fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    libcVxworksChown(path.rawAddress.toCPointer<ByteVar>(), uid.toUShort(), gid.toUShort()).toCInt()

public actual fun fpathconf(filedes: CInt, name: CInt): CLong =
    libcVxworksFpathconf(filedes.toInt(), name.toInt()).toCLong()

public actual fun getegid(): GidT =
    libcVxworksGetegid().toCUshort()

public actual fun geteuid(): UidT =
    libcVxworksGeteuid().toCUshort()

public actual fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    libcVxworksGetgroups(ngroupsMax.toInt(), groups.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getlogin(): MutPtr =
    MutPtr(libcVxworksGetlogin()?.toLong() ?: 0L)

public actual fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    libcVxworksGetopt(argc.toInt(), argv.rawAddress.toCPointer<ByteVar>(), optstr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pathconf(path: ConstPtr, name: CInt): CLong =
    libcVxworksPathconf(path.rawAddress.toCPointer<ByteVar>(), name.toInt()).toCLong()

public actual fun pause(): CInt =
    libcVxworksPause().toCInt()

public actual fun seteuid(uid: UidT): CInt =
    libcVxworksSeteuid(uid.toUShort()).toCInt()

public actual fun setegid(gid: GidT): CInt =
    libcVxworksSetegid(gid.toUShort()).toCInt()

public actual fun sleep(secs: CUint): CUint =
    libcVxworksSleep(secs.toUInt()).toCUint()

public actual fun ttyname(fd: CInt): MutPtr =
    MutPtr(libcVxworksTtyname(fd.toInt())?.toLong() ?: 0L)

public actual fun wait(status: MutPtr): PidT =
    libcVxworksWait(status.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun umask(mask: ModeT): ModeT =
    libcVxworksUmask(mask.toInt()).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    libcVxworksMlock(addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    libcVxworksMlockall(flags.toInt()).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    libcVxworksMunlock(addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun munlockall(): CInt =
    libcVxworksMunlockall().toCInt()

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(libcVxworksMmap(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong())?.toLong() ?: 0L)

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    libcVxworksMunmap(addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcVxworksMprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcVxworksMsync(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toCInt()

public actual fun truncate(path: ConstPtr, length: OffT): CInt =
    libcVxworksTruncate(path.rawAddress.toCPointer<ByteVar>(), length.toLong()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    libcVxworksShmOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    libcVxworksShmUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcVxworksGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadExit(value: MutPtr): Nothing {
    libcVxworksPthreadExit(value.rawAddress.toCPointer<ByteVar>())
    kmAbort()
}

public actual fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    libcVxworksPthreadAttrSetdetachstate(attr.rawAddress.toCPointer<ByteVar>(), state.toInt()).toCInt()

public actual fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    libcVxworksPthreadEqual(t1.toULong(), t2.toULong()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcVxworksStrerrorR(errnum.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun sigaddset(set: MutPtr, signum: CInt): CInt =
    libcVxworksSigaddset(set.rawAddress.toCPointer<ByteVar>(), signum.toInt()).toCInt()

public actual fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    libcVxworksSigaction(signum.toInt(), act.rawAddress.toCPointer<ByteVar>(), oldact.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun utimes(filename: ConstPtr, times: ConstPtr): CInt =
    libcVxworksUtimes(filename.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    libcVxworksFutimens(fd.toInt(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcVxworksUtimensat(dirfd.toInt(), path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag.toInt()).toCInt()

public actual fun dlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(libcVxworksDlopen(filename.rawAddress.toCPointer<ByteVar>(), flag.toInt())?.toLong() ?: 0L)

public actual fun dlerror(): MutPtr =
    MutPtr(libcVxworksDlerror()?.toLong() ?: 0L)

public actual fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(libcVxworksDlsym(handle.rawAddress.toCPointer<ByteVar>(), symbol.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun dlclose(handle: MutPtr): CInt =
    libcVxworksDlclose(handle.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun dladdr(addr: MutPtr, info: MutPtr): CInt =
    libcVxworksDladdr(addr.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(libcVxworksGmtimeR(timeP.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(libcVxworksLocaltimeR(timeP.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun mktime(tm: MutPtr): TimeT =
    libcVxworksMktime(tm.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun time(time: MutPtr): TimeT =
    libcVxworksTime(time.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun gmtime(timeP: ConstPtr): MutPtr =
    MutPtr(libcVxworksGmtime(timeP.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun localtime(timeP: ConstPtr): MutPtr =
    MutPtr(libcVxworksLocaltime(timeP.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun timegm(tm: MutPtr): TimeT =
    libcVxworksTimegm(tm.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun difftime(time1: TimeT, time0: TimeT): CDouble =
    libcVxworksDifftime(time1.toLong(), time0.toLong()).toCDouble()

public actual fun gethostname(name: MutPtr, len: SizeT): CInt =
    libcVxworksGethostname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun usleep(secs: UsecondsT): CInt =
    libcVxworksUsleep(secs.toULong()).toCInt()

public actual fun putenv(string: MutPtr): CInt =
    libcVxworksPutenv(string.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(libcVxworksSetlocale(category.toInt(), locale.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun localeconv(): MutPtr =
    MutPtr(libcVxworksLocaleconv()?.toLong() ?: 0L)

public actual fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcVxworksSigprocmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigpending(set: MutPtr): CInt =
    libcVxworksSigpending(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mkfifo(path: ConstPtr, mode: ModeT): CInt =
    libcVxworksMkfifo(path.rawAddress.toCPointer<ByteVar>(), mode.toInt()).toCInt()

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    libcVxworksFseeko(stream.rawAddress.toCPointer<ByteVar>(), offset.toLong(), whence.toInt()).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    libcVxworksFtello(stream.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun mkstemp(template: MutPtr): CInt =
    libcVxworksMkstemp(template.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun tmpnam(ptr: MutPtr): MutPtr =
    MutPtr(libcVxworksTmpnam(ptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    libcVxworksOpenlog(ident.rawAddress.toCPointer<ByteVar>(), logopt.toInt(), facility.toInt())
}

public actual fun closelog() {
    libcVxworksCloselog()
}

public actual fun setlogmask(maskpri: CInt): CInt =
    libcVxworksSetlogmask(maskpri.toInt()).toCInt()

public actual fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    libcVxworksSyslog(priority.toInt(), message.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

public actual fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    libcVxworksGetline(lineptr.rawAddress.toCPointer<ByteVar>(), n.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    libcVxworksTcsetattr(fd.toInt(), optionalActions.toInt(), termios.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun tcgetattr(fd: CInt, termios: MutPtr): CInt =
    libcVxworksTcgetattr(fd.toInt(), termios.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun tcsendbreak(fd: CInt, duration: CInt): CInt =
    libcVxworksTcsendbreak(fd.toInt(), duration.toInt()).toCInt()

public actual fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    libcVxworksConfstr(name.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong()).toUsize()

public actual fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    libcVxworksFnmatch(pattern.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    libcVxworksSymlinkat(target.rawAddress.toCPointer<ByteVar>(), newdirfd.toInt(), linkpath.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    libcVxworksFchmodat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toInt(), flags.toInt()).toCInt()

public actual fun utime(file: ConstPtr, buf: ConstPtr): CInt =
    libcVxworksUtime(file.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun memalign(blockSize: SizeT, sizeArg: SizeT): MutPtr =
    MutPtr(libcVxworksMemalign(blockSize.toULong(), sizeArg.toULong())?.toLong() ?: 0L)

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcVxworksGetcwd(buf.rawAddress.toCPointer<ByteVar>(), size.toULong())?.toLong() ?: 0L)

public actual fun chdir(attr: ConstPtr): CInt =
    libcVxworksChdir(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrInit(attr: MutPtr): CInt =
    libcVxworksPthreadMutexattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrDestroy(attr: MutPtr): CInt =
    libcVxworksPthreadMutexattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexattrSettype(pAttr: MutPtr, pType: CInt): CInt =
    libcVxworksPthreadMutexattrSettype(pAttr.rawAddress.toCPointer<ByteVar>(), pType.toInt()).toCInt()

public actual fun pthreadMutexInit(mutex: MutPtr, attr: ConstPtr): CInt =
    libcVxworksPthreadMutexInit(mutex.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexDestroy(mutex: MutPtr): CInt =
    libcVxworksPthreadMutexDestroy(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexLock(mutex: MutPtr): CInt =
    libcVxworksPthreadMutexLock(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTrylock(mutex: MutPtr): CInt =
    libcVxworksPthreadMutexTrylock(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexTimedlock(attr: MutPtr, spec: ConstPtr): CInt =
    libcVxworksPthreadMutexTimedlock(attr.rawAddress.toCPointer<ByteVar>(), spec.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMutexUnlock(mutex: MutPtr): CInt =
    libcVxworksPthreadMutexUnlock(mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetname(pAttr: MutPtr, name: MutPtr): CInt =
    libcVxworksPthreadAttrSetname(pAttr.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetstacksize(attr: MutPtr, stacksize: SizeT): CInt =
    libcVxworksPthreadAttrSetstacksize(attr.rawAddress.toCPointer<ByteVar>(), stacksize.toULong()).toCInt()

public actual fun pthreadAttrGetstacksize(attr: ConstPtr, size: MutPtr): CInt =
    libcVxworksPthreadAttrGetstacksize(attr.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrInit(attr: MutPtr): CInt =
    libcVxworksPthreadAttrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCreate(pThread: MutPtr, pAttr: ConstPtr, startRoutine: CFnPtr, value: MutPtr): CInt =
    libcVxworksPthreadCreate(pThread.rawAddress.toCPointer<ByteVar>(), pAttr.rawAddress.toCPointer<ByteVar>(), startRoutine.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    libcVxworksPthreadSetschedparam(native.toULong(), policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    libcVxworksPthreadGetschedparam(native.toULong(), policy.rawAddress.toCPointer<ByteVar>(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetinheritsched(attr: MutPtr, inheritsched: CInt): CInt =
    libcVxworksPthreadAttrSetinheritsched(attr.rawAddress.toCPointer<ByteVar>(), inheritsched.toInt()).toCInt()

public actual fun pthreadAttrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    libcVxworksPthreadAttrSetschedpolicy(attr.rawAddress.toCPointer<ByteVar>(), policy.toInt()).toCInt()

public actual fun pthreadAttrDestroy(thread: MutPtr): CInt =
    libcVxworksPthreadAttrDestroy(thread.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadDetach(thread: PthreadT): CInt =
    libcVxworksPthreadDetach(thread.toULong()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    libcVxworksPthreadAtfork((prepare?.rawAddress ?: 0L).toCPointer<ByteVar>(), (parent?.rawAddress ?: 0L).toCPointer<ByteVar>(), (child?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun fstat(fildes: CInt, buf: MutPtr): CInt =
    libcVxworksFstat(fildes.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun lstat(path: ConstPtr, buf: MutPtr): CInt =
    libcVxworksLstat(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    libcVxworksFtruncate(fd.toInt(), length.toLong()).toCInt()

public actual fun readdirR(pDir: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    libcVxworksReaddirR(pDir.rawAddress.toCPointer<ByteVar>(), entry.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun readdir(pDir: MutPtr): MutPtr =
    MutPtr(libcVxworksReaddir(pDir.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcVxworksOpen(path.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    libcVxworksPoll(fds.rawAddress.toCPointer<ByteVar>(), nfds.toUInt(), timeout.toInt()).toCInt()

public actual fun pthreadCondattrInit(attr: MutPtr): CInt =
    libcVxworksPthreadCondattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrDestroy(attr: MutPtr): CInt =
    libcVxworksPthreadCondattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrGetclock(pAttr: ConstPtr, pClockId: MutPtr): CInt =
    libcVxworksPthreadCondattrGetclock(pAttr.rawAddress.toCPointer<ByteVar>(), pClockId.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(pAttr: MutPtr, clockId: ClockidT): CInt =
    libcVxworksPthreadCondattrSetclock(pAttr.rawAddress.toCPointer<ByteVar>(), clockId.toInt()).toCInt()

public actual fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    libcVxworksPthreadCondInit(cond.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondDestroy(cond: MutPtr): CInt =
    libcVxworksPthreadCondDestroy(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondSignal(cond: MutPtr): CInt =
    libcVxworksPthreadCondSignal(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondBroadcast(cond: MutPtr): CInt =
    libcVxworksPthreadCondBroadcast(cond.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondWait(cond: MutPtr, mutex: MutPtr): CInt =
    libcVxworksPthreadCondWait(cond.rawAddress.toCPointer<ByteVar>(), mutex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrInit(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockattrInit(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrDestroy(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockattrDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrSetmaxreaders(attr: MutPtr, attr2: CUint): CInt =
    libcVxworksPthreadRwlockattrSetmaxreaders(attr.rawAddress.toCPointer<ByteVar>(), attr2.toUInt()).toCInt()

public actual fun pthreadRwlockInit(attr: MutPtr, host: ConstPtr): CInt =
    libcVxworksPthreadRwlockInit(attr.rawAddress.toCPointer<ByteVar>(), host.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockDestroy(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockDestroy(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockRdlock(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockRdlock(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockTryrdlock(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockTryrdlock(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockTimedrdlock(attr: MutPtr, host: ConstPtr): CInt =
    libcVxworksPthreadRwlockTimedrdlock(attr.rawAddress.toCPointer<ByteVar>(), host.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockWrlock(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockWrlock(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockTrywrlock(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockTrywrlock(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockTimedwrlock(attr: MutPtr, host: ConstPtr): CInt =
    libcVxworksPthreadRwlockTimedwrlock(attr.rawAddress.toCPointer<ByteVar>(), host.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockUnlock(attr: MutPtr): CInt =
    libcVxworksPthreadRwlockUnlock(attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadKeyCreate(key: MutPtr, dtor: CFnPtr?): CInt =
    libcVxworksPthreadKeyCreate(key.rawAddress.toCPointer<ByteVar>(), (dtor?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun pthreadKeyDelete(key: PthreadKeyT): CInt =
    libcVxworksPthreadKeyDelete(key.toULong()).toCInt()

public actual fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    libcVxworksPthreadSetspecific(key.toULong(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(libcVxworksPthreadGetspecific(key.toULong())?.toLong() ?: 0L)

public actual fun pthreadCondTimedwait(cond: MutPtr, mutex: MutPtr, abstime: ConstPtr): CInt =
    libcVxworksPthreadCondTimedwait(cond.rawAddress.toCPointer<ByteVar>(), mutex.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetname(attr: MutPtr, name: MutPtr): CInt =
    libcVxworksPthreadAttrGetname(attr.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadJoin(thread: PthreadT, status: MutPtr): CInt =
    libcVxworksPthreadJoin(thread.toULong(), status.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSelf(): PthreadT =
    libcVxworksPthreadSelf().toCUlong()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    libcVxworksClockGettime(clockId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    libcVxworksClockSettime(clockId.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    libcVxworksClockGetres(clockId.toInt(), res.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockNanosleep(clockId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcVxworksClockNanosleep(clockId.toInt(), flags.toInt(), rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcVxworksNanosleep(rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun accept(s: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    libcVxworksAccept(s.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    libcVxworksBind(fd.toInt(), addr.rawAddress.toCPointer<ByteVar>(), len.toUInt()).toCInt()

public actual fun connect(s: CInt, name: ConstPtr, namelen: SocklenT): CInt =
    libcVxworksConnect(s.toInt(), name.rawAddress.toCPointer<ByteVar>(), namelen.toUInt()).toCInt()

public actual fun getpeername(s: CInt, name: MutPtr, namelen: MutPtr): CInt =
    libcVxworksGetpeername(s.toInt(), name.rawAddress.toCPointer<ByteVar>(), namelen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    libcVxworksGetsockname(socket.toInt(), address.rawAddress.toCPointer<ByteVar>(), addressLen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    libcVxworksGetsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toCPointer<ByteVar>(), optlen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    libcVxworksListen(socket.toInt(), backlog.toInt()).toCInt()

public actual fun recv(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt): SsizeT =
    libcVxworksRecv(s.toInt(), buf.rawAddress.toCPointer<ByteVar>(), bufLen.toULong(), flags.toInt()).toIsize()

public actual fun recvfrom(s: CInt, buf: MutPtr, bufLen: SizeT, flags: CInt, from: MutPtr, pFromLen: MutPtr): SsizeT =
    libcVxworksRecvfrom(s.toInt(), buf.rawAddress.toCPointer<ByteVar>(), bufLen.toULong(), flags.toInt(), from.rawAddress.toCPointer<ByteVar>(), pFromLen.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun recvmsg(socket: CInt, mp: MutPtr, flags: CInt): SsizeT =
    libcVxworksRecvmsg(socket.toInt(), mp.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    libcVxworksSend(socket.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toIsize()

public actual fun sendmsg(socket: CInt, mp: ConstPtr, flags: CInt): SsizeT =
    libcVxworksSendmsg(socket.toInt(), mp.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toIsize()

public actual fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    libcVxworksSendto(socket.toInt(), buf.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.toUInt()).toIsize()

public actual fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    libcVxworksSetsockopt(socket.toInt(), level.toInt(), name.toInt(), value.rawAddress.toCPointer<ByteVar>(), optionLen.toUInt()).toCInt()

public actual fun shutdown(s: CInt, how: CInt): CInt =
    libcVxworksShutdown(s.toInt(), how.toInt()).toCInt()

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    libcVxworksSocket(domain.toInt(), type.toInt(), protocol.toInt()).toCInt()

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    libcVxworksIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    libcVxworksFcntl(fd.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun gaiStrerror(errcode: CInt): MutPtr =
    MutPtr(libcVxworksGaiStrerror(errcode.toInt())?.toLong() ?: 0L)

public actual fun close(fd: CInt): CInt =
    libcVxworksClose(fd.toInt()).toCInt()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    libcVxworksRead(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), count.toULong()).toIsize()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    libcVxworksWrite(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), count.toULong()).toIsize()

public actual fun isatty(fd: CInt): CInt =
    libcVxworksIsatty(fd.toInt()).toCInt()

public actual fun dup(src: CInt): CInt =
    libcVxworksDup(src.toInt()).toCInt()

public actual fun dup2(src: CInt, dst: CInt): CInt =
    libcVxworksDup2(src.toInt(), dst.toInt()).toCInt()

public actual fun pipe(fds: MutPtr): CInt =
    libcVxworksPipe(fds.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun unlink(pathname: ConstPtr): CInt =
    libcVxworksUnlink(pathname.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    libcVxworksLseek(fd.toInt(), offset.toLong(), whence.toInt()).toCLonglong()

public actual fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    libcVxworksGetaddrinfo(node.rawAddress.toCPointer<ByteVar>(), service.rawAddress.toCPointer<ByteVar>(), hints.rawAddress.toCPointer<ByteVar>(), res.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun freeaddrinfo(res: MutPtr) {
    libcVxworksFreeaddrinfo(res.rawAddress.toCPointer<ByteVar>())
}

public actual fun signal(signum: CInt, handler: SighandlerT): SighandlerT =
    libcVxworksSignal(signum.toInt(), handler.toULong()).toUsize()

public actual fun getpid(): PidT =
    libcVxworksGetpid().toCInt()

public actual fun getppid(): PidT =
    libcVxworksGetppid().toCInt()

public actual fun setpgid(pid: PidT, pgid: PidT): PidT =
    libcVxworksSetpgid(pid.toInt(), pgid.toInt()).toCInt()

public actual fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    libcVxworksWaitpid(pid.toInt(), status.rawAddress.toCPointer<ByteVar>(), options.toInt()).toCInt()

public actual fun sysconf(attr: CInt): CLong =
    libcVxworksSysconf(attr.toInt()).toCLong()

public actual fun setenv(envVarName: ConstPtr, envVarValue: ConstPtr, overwrite: CInt): CInt =
    libcVxworksSetenv(envVarName.rawAddress.toCPointer<ByteVar>(), envVarValue.rawAddress.toCPointer<ByteVar>(), overwrite.toInt()).toCInt()

public actual fun unsetenv(envVarName: ConstPtr): CInt =
    libcVxworksUnsetenv(envVarName.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun realpath(fileName: ConstPtr, resolvedName: MutPtr): MutPtr =
    MutPtr(libcVxworksRealpath(fileName.rawAddress.toCPointer<ByteVar>(), resolvedName.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun link(src: ConstPtr, dst: ConstPtr): CInt =
    libcVxworksLink(src.rawAddress.toCPointer<ByteVar>(), dst.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun readlink(path: ConstPtr, buf: MutPtr, bufsize: SizeT): SsizeT =
    libcVxworksReadlink(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), bufsize.toULong()).toIsize()

public actual fun symlink(path1: ConstPtr, path2: ConstPtr): CInt =
    libcVxworksSymlink(path1.rawAddress.toCPointer<ByteVar>(), path2.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun opendir(name: ConstPtr): MutPtr =
    MutPtr(libcVxworksOpendir(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun rmdir(path: ConstPtr): CInt =
    libcVxworksRmdir(path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mkdir(dirName: ConstPtr, mode: ModeT): CInt =
    libcVxworksMkdir(dirName.rawAddress.toCPointer<ByteVar>(), mode.toInt()).toCInt()

public actual fun chmod(path: ConstPtr, mode: ModeT): CInt =
    libcVxworksChmod(path.rawAddress.toCPointer<ByteVar>(), mode.toInt()).toCInt()

public actual fun fchmod(attr1: CInt, attr2: ModeT): CInt =
    libcVxworksFchmod(attr1.toInt(), attr2.toInt()).toCInt()

public actual fun fsync(fd: CInt): CInt =
    libcVxworksFsync(fd.toInt()).toCInt()

public actual fun closedir(ptr: MutPtr): CInt =
    libcVxworksClosedir(ptr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    libcVxworksSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    libcVxworksSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcVxworksSchedSetparam(pid.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    libcVxworksSchedGetparam(pid.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcVxworksSchedSetscheduler(pid.toInt(), policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    libcVxworksSchedGetscheduler(pid.toInt()).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    libcVxworksSchedRrGetInterval(pid.toInt(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedYield(): CInt =
    libcVxworksSchedYield().toCInt()

public actual fun errnoSet(err: CInt): CInt =
    libcVxworksErrnoSet(err.toInt()).toCInt()

public actual fun errnoGet(): CInt =
    libcVxworksErrnoGet().toCInt()

public actual fun setgid(gid: GidT): CInt =
    libcVxworksSetgid(gid.toUShort()).toCInt()

public actual fun getgid(): GidT =
    libcVxworksGetgid().toCUshort()

public actual fun setuid(uid: UidT): CInt =
    libcVxworksSetuid(uid.toUShort()).toCInt()

public actual fun getuid(): UidT =
    libcVxworksGetuid().toCUshort()

public actual fun sigemptyset(set: MutPtr): CInt =
    libcVxworksSigemptyset(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigfillset(set: MutPtr): CInt =
    libcVxworksSigfillset(set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigdelset(set: MutPtr, signum: CInt): CInt =
    libcVxworksSigdelset(set.rawAddress.toCPointer<ByteVar>(), signum.toInt()).toCInt()

public actual fun sigismember(set: ConstPtr, signum: CInt): CInt =
    libcVxworksSigismember(set.rawAddress.toCPointer<ByteVar>(), signum.toInt()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oset: MutPtr): CInt =
    libcVxworksPthreadSigmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun kill(pid: PidT, signo: CInt): CInt =
    libcVxworksKill(pid.toInt(), signo.toInt()).toCInt()

public actual fun sigqueue(pid: PidT, signo: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = libcVxworksSigqueue(pid.toInt(), signo.toInt(), valueAddr.toCPointer<ByteVar>()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun taskKill(taskId: TaskId, signo: CInt): CInt =
    libcVxworksTaskKill(taskId.toInt(), signo.toInt()).toCInt()

public actual fun raise(signo: CInt): CInt =
    libcVxworksRaise(signo.toInt()).toCInt()

public actual fun taskIdSelf(): TaskId =
    libcVxworksTaskIdSelf().toCInt()

public actual fun taskDelay(ticks: VxTicksT): CInt =
    libcVxworksTaskDelay(ticks.toUInt()).toCInt()

public actual fun taskNameSet(taskId: TaskId, taskName: MutPtr): CInt =
    libcVxworksTaskNameSet(taskId.toInt(), taskName.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun taskNameGet(taskId: TaskId, bufName: MutPtr, bufsize: SizeT): CInt =
    libcVxworksTaskNameGet(taskId.toInt(), bufName.rawAddress.toCPointer<ByteVar>(), bufsize.toULong()).toCInt()

public actual fun rtpInfoGet(rtpId: RtpId, rtpStruct: MutPtr): CInt =
    libcVxworksRtpInfoGet(rtpId.toInt(), rtpStruct.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun rtpSpawn(pubrtpFileName: ConstPtr, argv: MutPtr, envp: MutPtr, priority: CInt, uStackSize: SizeT, options: CInt, taskOptions: CInt): RtpId =
    libcVxworksRtpSpawn(pubrtpFileName.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>(), priority.toInt(), uStackSize.toULong(), options.toInt(), taskOptions.toInt()).toCInt()

public actual fun pathIsAbsolute(filepath: ConstPtr, pNameTail: MutPtr): Bool =
    libcVxworksPathIsAbsolute(filepath.rawAddress.toCPointer<ByteVar>(), pNameTail.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcVxworksWritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcVxworksReadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun randBytes(buf: MutPtr, length: CInt): CInt =
    libcVxworksRandBytes(buf.rawAddress.toCPointer<ByteVar>(), length.toInt()).toCInt()

public actual fun randABytes(buf: MutPtr, length: CInt): CInt =
    libcVxworksRandABytes(buf.rawAddress.toCPointer<ByteVar>(), length.toInt()).toCInt()

public actual fun randUBytes(buf: MutPtr, length: CInt): CInt =
    libcVxworksRandUBytes(buf.rawAddress.toCPointer<ByteVar>(), length.toInt()).toCInt()

public actual fun randSecure(): CInt =
    libcVxworksRandSecure().toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    libcVxworksMqOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun mqClose(mqd: MqdT): CInt =
    libcVxworksMqClose(mqd.toInt()).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    libcVxworksMqUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    libcVxworksMqReceive(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    libcVxworksMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.rawAddress.toCPointer<ByteVar>(), absTimeout.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    libcVxworksMqSend(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt()).toCInt()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    libcVxworksMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toCPointer<ByteVar>(), msgLen.toULong(), msgPrio.toUInt(), absTimeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    libcVxworksMqGetattr(mqd.toInt(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    libcVxworksMqSetattr(mqd.toInt(), newattr.rawAddress.toCPointer<ByteVar>(), oldattr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun vxCpuEnabledGet(): CpusetT =
    libcVxworksVxCpuEnabledGet()

public actual fun vxCpuConfiguredGet(): CpusetT =
    libcVxworksVxCpuConfiguredGet()
