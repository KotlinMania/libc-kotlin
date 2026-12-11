@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.SpeedT
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAbort
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAccept
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAccess
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAdjtime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAlarm
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAlignedAlloc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAtexit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAtof
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAtoi
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAtol
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternAtoll
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternBsearch
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCalloc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCfgetispeed
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCfgetospeed
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCfmakeraw
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCfsetispeed
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCfsetospeed
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCfsetspeed
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternChdir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternChmod
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternChown
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternChroot
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternClearerr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternClose
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternClosedir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCloselog
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternConfstr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternConnect
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternCreat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDifftime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDladdr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDlclose
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDlerror
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDlopen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDlsym
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDup
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternDup2
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternEndservent
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExecl
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExecle
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExeclp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExecv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExecve
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExecvp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternExit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFchdir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFchmod
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFchmodat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFchown
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFchownat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFclose
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFcntl
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFdopen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFdopendir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFeof
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFerror
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFflush
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFgetc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFgetpos
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFgets
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFileno
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFmemopen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFnmatch
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFopen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFork
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFpathconf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFprintf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFputc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFputs
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFread
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFree
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFreeaddrinfo
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFreopen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFscanf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFseek
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFseeko
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFsetpos
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFstat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFstatat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFstatvfs
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFsync
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFtell
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFtello
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFtruncate
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternFwrite
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGaiStrerror
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetaddrinfo
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetchar
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetcharUnlocked
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetcwd
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetegid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetenv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGeteuid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetgid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetgroups
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGethostname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetline
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetlogin
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetopt
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetpeername
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetpgid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetpgrp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetpid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetppid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetprotobyname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetprotobynumber
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetpwnam
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetpwuid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetrusage
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetservbyname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetservbyport
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetservent
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetsid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetsockname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetsockopt
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGetuid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGmtime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGmtimeR
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternGrantpt
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternHstrerror
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIfIndextoname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIfNametoindex
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsalnum
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsalpha
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsatty
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsblank
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIscntrl
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsdigit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsgraph
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIslower
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsprint
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIspunct
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsspace
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsupper
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternIsxdigit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternKill
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternKillpg
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLchown
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLink
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLinkat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternListen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLocaleconv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLocaltime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLocaltimeR
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLockf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLseek
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternLstat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMalloc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMemccpy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMemchr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMemcmp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMemcpy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMemmove
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMemset
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMkdir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMkdirat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMkdtemp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMkfifo
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMknod
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMkstemp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMktime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMlockall
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMmap
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMunlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMunlockall
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternMunmap
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternNanosleep
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternNice
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternOpen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternOpenMemstream
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternOpenWmemstream
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternOpenat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternOpendir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternOpenlog
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPathconf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPause
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPclose
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPerror
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPipe
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPoll
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPosixMemalign
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPosixOpenpt
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPread
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPrintf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPselect
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadAttrDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadAttrGetstacksize
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadAttrInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadAttrSetdetachstate
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadAttrSetstacksize
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondBroadcast
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondSignal
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondTimedwait
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondWait
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondattrDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadCondattrInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadDetach
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadEqual
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadExit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadGetspecific
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadJoin
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadKeyCreate
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadKeyDelete
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexLock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexTrylock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexUnlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexattrDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexattrInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadMutexattrSettype
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockRdlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockTryrdlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockTrywrlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockUnlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockWrlock
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockattrDestroy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadRwlockattrInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadSelf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPthreadSetspecific
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPtsname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPutchar
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPutcharUnlocked
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPutenv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPuts
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternPwrite
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternQsort
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRaise
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRead
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternReaddir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternReaddirR
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternReadlink
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternReadlinkat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRealloc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRealpath
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRecv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRemove
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRename
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRenameat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternResInit
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRewind
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRewinddir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternRmdir
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternScanf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSchedYield
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSelect
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSemPost
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSemTrywait
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSemWait
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSend
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSendto
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetbuf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetegid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetenv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSeteuid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetgid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetlocale
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetlogmask
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetpgid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetregid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetreuid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetservent
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetsid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetsockopt
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetuid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSetvbuf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternShutdown
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigaction
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigaddset
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigdelset
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigemptyset
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigfillset
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigismember
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSignal
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigpending
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSigprocmask
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSleep
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSnprintf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSocket
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSocketpair
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSprintf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSscanf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStatvfs
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStpcpy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStpncpy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcasecmp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcasestr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrchr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcmp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcoll
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcpy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrcspn
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrdup
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrerror
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrlen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrncasecmp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrncat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrncmp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrncpy
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrndup
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrnlen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrpbrk
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrrchr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrsignal
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrspn
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrstr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtod
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtof
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtok
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtokR
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtol
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtoll
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtoul
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrtoull
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternStrxfrm
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSymlink
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSymlinkat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSysconf
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSyslog
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternSystem
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcdrain
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcflow
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcflush
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcgetattr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcgetpgrp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcgetsid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcsendbreak
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcsetattr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTcsetpgrp
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTimegm
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTimes
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTmpfile
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTmpnam
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTolower
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternToupper
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTruncate
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTtyname
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternTtynameR
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUmask
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUngetc
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUnlink
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUnlinkat
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUnlockpt
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUnsetenv
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUsleep
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUtime
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternUtimes
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternWait
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternWaitpid
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternWcslen
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternWcstombs
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternWmemchr
import io.github.kotlinmania.libc.unix.cinterop.libcUnixPosixMainExternWrite
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.ClockT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.WcharT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal val externIN6ADDR_LOOPBACK: In6Addr
    get() = throw UnsupportedOperationException("Unsupported C ABI static bridge for externIN6ADDR_LOOPBACK")

internal val externIN6ADDR_ANY: In6Addr
    get() = throw UnsupportedOperationException("Unsupported C ABI static bridge for externIN6ADDR_ANY")

internal fun externIsalnum(c: CInt): CInt =
    libcUnixPosixMainExternIsalnum(c)

internal fun externIsalpha(c: CInt): CInt =
    libcUnixPosixMainExternIsalpha(c)

internal fun externIscntrl(c: CInt): CInt =
    libcUnixPosixMainExternIscntrl(c)

internal fun externIsdigit(c: CInt): CInt =
    libcUnixPosixMainExternIsdigit(c)

internal fun externIsgraph(c: CInt): CInt =
    libcUnixPosixMainExternIsgraph(c)

internal fun externIslower(c: CInt): CInt =
    libcUnixPosixMainExternIslower(c)

internal fun externIsprint(c: CInt): CInt =
    libcUnixPosixMainExternIsprint(c)

internal fun externIspunct(c: CInt): CInt =
    libcUnixPosixMainExternIspunct(c)

internal fun externIsspace(c: CInt): CInt =
    libcUnixPosixMainExternIsspace(c)

internal fun externIsupper(c: CInt): CInt =
    libcUnixPosixMainExternIsupper(c)

internal fun externIsxdigit(c: CInt): CInt =
    libcUnixPosixMainExternIsxdigit(c)

internal fun externIsblank(c: CInt): CInt =
    libcUnixPosixMainExternIsblank(c)

internal fun externTolower(c: CInt): CInt =
    libcUnixPosixMainExternTolower(c)

internal fun externToupper(c: CInt): CInt =
    libcUnixPosixMainExternToupper(c)

internal fun externQsort(base: MutPtr, num: SizeT, size: SizeT, compar: QsortComparCallback?) {
    libcUnixPosixMainExternQsort(base.rawAddress.toCPointer<ByteVar>(), num, size, 0L.toCPointer<ByteVar>())
}

internal fun externBsearch(key: ConstPtr, base: ConstPtr, num: SizeT, size: SizeT, compar: QsortComparCallback?): MutPtr =
    MutPtr(libcUnixPosixMainExternBsearch(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), num, size, 0L.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternFopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFreopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternFreopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFflush(file: MutPtr): CInt =
    libcUnixPosixMainExternFflush(file.rawAddress.toCPointer<ByteVar>())

internal fun externFclose(file: MutPtr): CInt =
    libcUnixPosixMainExternFclose(file.rawAddress.toCPointer<ByteVar>())

internal fun externRemove(filename: ConstPtr): CInt =
    libcUnixPosixMainExternRemove(filename.rawAddress.toCPointer<ByteVar>())

internal fun externRename(oldname: ConstPtr, newname: ConstPtr): CInt =
    libcUnixPosixMainExternRename(oldname.rawAddress.toCPointer<ByteVar>(), newname.rawAddress.toCPointer<ByteVar>())

internal fun externTmpfile(): MutPtr =
    MutPtr(libcUnixPosixMainExternTmpfile()?.toLong() ?: 0L)

internal fun externSetvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    libcUnixPosixMainExternSetvbuf(stream.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), mode, size)

internal fun externSetbuf(stream: MutPtr, buf: MutPtr) {
    libcUnixPosixMainExternSetbuf(stream.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetchar(): CInt =
    libcUnixPosixMainExternGetchar()

internal fun externPutchar(c: CInt): CInt =
    libcUnixPosixMainExternPutchar(c)

internal fun externFgetc(stream: MutPtr): CInt =
    libcUnixPosixMainExternFgetc(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternFgets(buf.rawAddress.toCPointer<ByteVar>(), n, stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFputc(c: CInt, stream: MutPtr): CInt =
    libcUnixPosixMainExternFputc(c, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFputs(s: ConstPtr, stream: MutPtr): CInt =
    libcUnixPosixMainExternFputs(s.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>())

internal fun externPuts(s: ConstPtr): CInt =
    libcUnixPosixMainExternPuts(s.rawAddress.toCPointer<ByteVar>())

internal fun externUngetc(c: CInt, stream: MutPtr): CInt =
    libcUnixPosixMainExternUngetc(c, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixPosixMainExternFread(ptr.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixPosixMainExternFwrite(ptr.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    libcUnixPosixMainExternFseek(stream.rawAddress.toCPointer<ByteVar>(), offset, whence)

internal fun externFtell(stream: MutPtr): CLong =
    libcUnixPosixMainExternFtell(stream.rawAddress.toCPointer<ByteVar>())

internal fun externRewind(stream: MutPtr) {
    libcUnixPosixMainExternRewind(stream.rawAddress.toCPointer<ByteVar>())
}

internal fun externFgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    libcUnixPosixMainExternFgetpos(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externFsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    libcUnixPosixMainExternFsetpos(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externFeof(stream: MutPtr): CInt =
    libcUnixPosixMainExternFeof(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFerror(stream: MutPtr): CInt =
    libcUnixPosixMainExternFerror(stream.rawAddress.toCPointer<ByteVar>())

internal fun externClearerr(stream: MutPtr) {
    libcUnixPosixMainExternClearerr(stream.rawAddress.toCPointer<ByteVar>())
}

internal fun externPerror(s: ConstPtr) {
    libcUnixPosixMainExternPerror(s.rawAddress.toCPointer<ByteVar>())
}

internal fun externAtof(s: ConstPtr): CDouble =
    libcUnixPosixMainExternAtof(s.rawAddress.toCPointer<ByteVar>())

internal fun externAtoi(s: ConstPtr): CInt =
    libcUnixPosixMainExternAtoi(s.rawAddress.toCPointer<ByteVar>())

internal fun externAtol(s: ConstPtr): CLong =
    libcUnixPosixMainExternAtol(s.rawAddress.toCPointer<ByteVar>())

internal fun externAtoll(s: ConstPtr): CLonglong =
    libcUnixPosixMainExternAtoll(s.rawAddress.toCPointer<ByteVar>())

internal fun externStrtod(s: ConstPtr, endp: MutPtr): CDouble =
    libcUnixPosixMainExternStrtod(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>())

internal fun externStrtof(s: ConstPtr, endp: MutPtr): CFloat =
    libcUnixPosixMainExternStrtof(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>())

internal fun externStrtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    libcUnixPosixMainExternStrtol(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externStrtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    libcUnixPosixMainExternStrtoll(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externStrtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    libcUnixPosixMainExternStrtoul(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externStrtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    libcUnixPosixMainExternStrtoull(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externCalloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternCalloc(nobj, size)?.toLong() ?: 0L)

internal fun externMalloc(size: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternMalloc(size)?.toLong() ?: 0L)

internal fun externRealloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternRealloc(p.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externFree(p: MutPtr) {
    libcUnixPosixMainExternFree(p.rawAddress.toCPointer<ByteVar>())
}

internal fun externAbort(): Nothing {
    libcUnixPosixMainExternAbort()
    error("Unreachable noreturn C function externAbort")
}

internal fun externExit(status: CInt): Nothing {
    libcUnixPosixMainExternExit(status)
    error("Unreachable noreturn C function externExit")
}

internal fun externSystem(s: ConstPtr): CInt =
    libcUnixPosixMainExternSystem(s.rawAddress.toCPointer<ByteVar>())

internal fun externGetenv(s: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGetenv(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrcpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternStrncpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externStpcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStpcpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrcat(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternStrncat(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externStrcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    libcUnixPosixMainExternStrcmp(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcUnixPosixMainExternStrncmp(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)

internal fun externStrcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    libcUnixPosixMainExternStrcoll(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternStrchr(cs.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

internal fun externStrrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternStrrchr(cs.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

internal fun externStrspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    libcUnixPosixMainExternStrspn(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    libcUnixPosixMainExternStrcspn(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrdup(cs: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrdup(cs.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrndup(cs: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternStrndup(cs.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externStrpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrpbrk(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrstr(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrcasecmp(s1: ConstPtr, s2: ConstPtr): CInt =
    libcUnixPosixMainExternStrcasecmp(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>())

internal fun externStrncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt =
    libcUnixPosixMainExternStrncasecmp(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>(), n)

internal fun externStrlen(cs: ConstPtr): SizeT =
    libcUnixPosixMainExternStrlen(cs.rawAddress.toCPointer<ByteVar>())

internal fun externStrnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    libcUnixPosixMainExternStrnlen(cs.rawAddress.toCPointer<ByteVar>(), maxlen)

internal fun externStrerror(n: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternStrerror(n)?.toLong() ?: 0L)

internal fun externStrtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrtok(s.rawAddress.toCPointer<ByteVar>(), t.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrtokR(s: MutPtr, t: ConstPtr, p: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrtokR(s.rawAddress.toCPointer<ByteVar>(), t.rawAddress.toCPointer<ByteVar>(), p.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    libcUnixPosixMainExternStrxfrm(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)

internal fun externStrsignal(sig: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternStrsignal(sig)?.toLong() ?: 0L)

internal fun externWcslen(buf: ConstPtr): SizeT =
    libcUnixPosixMainExternWcslen(buf.rawAddress.toCPointer<ByteVar>())

internal fun externWcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    libcUnixPosixMainExternWcstombs(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)

internal fun externMemchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternMemchr(cx.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externWmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternWmemchr(cx.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externMemcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcUnixPosixMainExternMemcmp(cx.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)

internal fun externMemcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternMemcpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externMemmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternMemmove(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externMemset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternMemset(dest.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externMemccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternMemccpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externGetpwnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGetpwnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetpwuid(uid: UidT): MutPtr =
    MutPtr(libcUnixPosixMainExternGetpwuid(uid)?.toLong() ?: 0L)

internal fun externFprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternFprintf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externPrintf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternPrintf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSnprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternSnprintf(s.rawAddress.toCPointer<ByteVar>(), n, format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternSprintf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externFscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternFscanf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externScanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternScanf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternSscanf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externGetcharUnlocked(): CInt =
    libcUnixPosixMainExternGetcharUnlocked()

internal fun externPutcharUnlocked(c: CInt): CInt =
    libcUnixPosixMainExternPutcharUnlocked(c)

internal fun externSocket(domain: CInt, ty: CInt, protocol: CInt): CInt =
    libcUnixPosixMainExternSocket(domain, ty, protocol)

internal fun externConnect(socket: CInt, address: ConstPtr, len: SocklenT): CInt =
    libcUnixPosixMainExternConnect(socket, address.rawAddress.toCPointer<ByteVar>(), len)

internal fun externListen(socket: CInt, backlog: CInt): CInt =
    libcUnixPosixMainExternListen(socket, backlog)

internal fun externAccept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    libcUnixPosixMainExternAccept(socket, address.rawAddress.toCPointer<ByteVar>(), addressLen.rawAddress.toCPointer<ByteVar>())

internal fun externGetpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    libcUnixPosixMainExternGetpeername(socket, address.rawAddress.toCPointer<ByteVar>(), addressLen.rawAddress.toCPointer<ByteVar>())

internal fun externGetsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt =
    libcUnixPosixMainExternGetsockname(socket, address.rawAddress.toCPointer<ByteVar>(), addressLen.rawAddress.toCPointer<ByteVar>())

internal fun externSetsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt =
    libcUnixPosixMainExternSetsockopt(socket, level, name, value.rawAddress.toCPointer<ByteVar>(), optionLen)

internal fun externSocketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt =
    libcUnixPosixMainExternSocketpair(domain, type, protocol, socketVector.rawAddress.toCPointer<ByteVar>())

internal fun externSendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    libcUnixPosixMainExternSendto(socket, buf.rawAddress.toCPointer<ByteVar>(), len, flags, addr.rawAddress.toCPointer<ByteVar>(), addrlen)

internal fun externShutdown(socket: CInt, how: CInt): CInt =
    libcUnixPosixMainExternShutdown(socket, how)

internal fun externChmod(path: ConstPtr, mode: ModeT): CInt =
    libcUnixPosixMainExternChmod(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externFchmod(fd: CInt, mode: ModeT): CInt =
    libcUnixPosixMainExternFchmod(fd, mode)

internal fun externFstat(fildes: CInt, buf: MutPtr): CInt =
    libcUnixPosixMainExternFstat(fildes, buf.rawAddress.toCPointer<ByteVar>())

internal fun externMkdir(path: ConstPtr, mode: ModeT): CInt =
    libcUnixPosixMainExternMkdir(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externStat(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixPosixMainExternStat(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externPclose(stream: MutPtr): CInt =
    libcUnixPosixMainExternPclose(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternFdopen(fd, mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFileno(stream: MutPtr): CInt =
    libcUnixPosixMainExternFileno(stream.rawAddress.toCPointer<ByteVar>())

internal fun externOpen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternOpen(path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externCreat(path: ConstPtr, mode: ModeT): CInt =
    libcUnixPosixMainExternCreat(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externFcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternFcntl(fd, cmd, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externOpendir(dirname: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternOpendir(dirname.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externReaddir(dirp: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternReaddir(dirp.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externClosedir(dirp: MutPtr): CInt =
    libcUnixPosixMainExternClosedir(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externRewinddir(dirp: MutPtr) {
    libcUnixPosixMainExternRewinddir(dirp.rawAddress.toCPointer<ByteVar>())
}

internal fun externFchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt =
    libcUnixPosixMainExternFchmodat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, flags)

internal fun externFchown(fd: CInt, owner: UidT, group: GidT): CInt =
    libcUnixPosixMainExternFchown(fd, owner, group)

internal fun externFchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt =
    libcUnixPosixMainExternFchownat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), owner, group, flags)

internal fun externFstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    libcUnixPosixMainExternFstatat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externLinkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt =
    libcUnixPosixMainExternLinkat(olddirfd, oldpath.rawAddress.toCPointer<ByteVar>(), newdirfd, newpath.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRenameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt =
    libcUnixPosixMainExternRenameat(olddirfd, oldpath.rawAddress.toCPointer<ByteVar>(), newdirfd, newpath.rawAddress.toCPointer<ByteVar>())

internal fun externSymlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt =
    libcUnixPosixMainExternSymlinkat(target.rawAddress.toCPointer<ByteVar>(), newdirfd, linkpath.rawAddress.toCPointer<ByteVar>())

internal fun externUnlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt =
    libcUnixPosixMainExternUnlinkat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externAccess(path: ConstPtr, amode: CInt): CInt =
    libcUnixPosixMainExternAccess(path.rawAddress.toCPointer<ByteVar>(), amode)

internal fun externAlarm(seconds: CUint): CUint =
    libcUnixPosixMainExternAlarm(seconds)

internal fun externChdir(dir: ConstPtr): CInt =
    libcUnixPosixMainExternChdir(dir.rawAddress.toCPointer<ByteVar>())

internal fun externFchdir(dirfd: CInt): CInt =
    libcUnixPosixMainExternFchdir(dirfd)

internal fun externChown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    libcUnixPosixMainExternChown(path.rawAddress.toCPointer<ByteVar>(), uid, gid)

internal fun externLchown(path: ConstPtr, uid: UidT, gid: GidT): CInt =
    libcUnixPosixMainExternLchown(path.rawAddress.toCPointer<ByteVar>(), uid, gid)

internal fun externClose(fd: CInt): CInt =
    libcUnixPosixMainExternClose(fd)

internal fun externDup(fd: CInt): CInt =
    libcUnixPosixMainExternDup(fd)

internal fun externDup2(src: CInt, dst: CInt): CInt =
    libcUnixPosixMainExternDup2(src, dst)

internal fun externExecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternExecl(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternExecle(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExeclp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternExeclp(file.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExecv(prog: ConstPtr, argv: ConstPtr): CInt =
    libcUnixPosixMainExternExecv(prog.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externExecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixPosixMainExternExecve(prog.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externExecvp(c: ConstPtr, argv: ConstPtr): CInt =
    libcUnixPosixMainExternExecvp(c.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externFork(): PidT =
    libcUnixPosixMainExternFork()

internal fun externFpathconf(filedes: CInt, name: CInt): CLong =
    libcUnixPosixMainExternFpathconf(filedes, name)

internal fun externGetcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternGetcwd(buf.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externGetegid(): GidT =
    libcUnixPosixMainExternGetegid()

internal fun externGeteuid(): UidT =
    libcUnixPosixMainExternGeteuid()

internal fun externGetgid(): GidT =
    libcUnixPosixMainExternGetgid()

internal fun externGetgroups(ngroupsMax: CInt, groups: MutPtr): CInt =
    libcUnixPosixMainExternGetgroups(ngroupsMax, groups.rawAddress.toCPointer<ByteVar>())

internal fun externGetlogin(): MutPtr =
    MutPtr(libcUnixPosixMainExternGetlogin()?.toLong() ?: 0L)

internal fun externGetopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt =
    libcUnixPosixMainExternGetopt(argc, argv.rawAddress.toCPointer<ByteVar>(), optstr.rawAddress.toCPointer<ByteVar>())

internal fun externGetpgid(pid: PidT): PidT =
    libcUnixPosixMainExternGetpgid(pid)

internal fun externGetpgrp(): PidT =
    libcUnixPosixMainExternGetpgrp()

internal fun externGetpid(): PidT =
    libcUnixPosixMainExternGetpid()

internal fun externGetppid(): PidT =
    libcUnixPosixMainExternGetppid()

internal fun externGetuid(): UidT =
    libcUnixPosixMainExternGetuid()

internal fun externIsatty(fd: CInt): CInt =
    libcUnixPosixMainExternIsatty(fd)

internal fun externLink(src: ConstPtr, dst: ConstPtr): CInt =
    libcUnixPosixMainExternLink(src.rawAddress.toCPointer<ByteVar>(), dst.rawAddress.toCPointer<ByteVar>())

internal fun externLseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    libcUnixPosixMainExternLseek(fd, offset, whence)

internal fun externPathconf(path: ConstPtr, name: CInt): CLong =
    libcUnixPosixMainExternPathconf(path.rawAddress.toCPointer<ByteVar>(), name)

internal fun externPipe(fds: MutPtr): CInt =
    libcUnixPosixMainExternPipe(fds.rawAddress.toCPointer<ByteVar>())

internal fun externPosixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt =
    libcUnixPosixMainExternPosixMemalign(memptr.rawAddress.toCPointer<ByteVar>(), align, size)

internal fun externAlignedAlloc(alignment: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternAlignedAlloc(alignment, size)?.toLong() ?: 0L)

internal fun externRead(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    libcUnixPosixMainExternRead(fd, buf.rawAddress.toCPointer<ByteVar>(), count)

internal fun externRmdir(path: ConstPtr): CInt =
    libcUnixPosixMainExternRmdir(path.rawAddress.toCPointer<ByteVar>())

internal fun externSeteuid(uid: UidT): CInt =
    libcUnixPosixMainExternSeteuid(uid)

internal fun externSetegid(gid: GidT): CInt =
    libcUnixPosixMainExternSetegid(gid)

internal fun externSetgid(gid: GidT): CInt =
    libcUnixPosixMainExternSetgid(gid)

internal fun externSetpgid(pid: PidT, pgid: PidT): CInt =
    libcUnixPosixMainExternSetpgid(pid, pgid)

internal fun externSetsid(): PidT =
    libcUnixPosixMainExternSetsid()

internal fun externSetuid(uid: UidT): CInt =
    libcUnixPosixMainExternSetuid(uid)

internal fun externSetreuid(ruid: UidT, euid: UidT): CInt =
    libcUnixPosixMainExternSetreuid(ruid, euid)

internal fun externSetregid(rgid: GidT, egid: GidT): CInt =
    libcUnixPosixMainExternSetregid(rgid, egid)

internal fun externSleep(secs: CUint): CUint =
    libcUnixPosixMainExternSleep(secs)

internal fun externNanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixPosixMainExternNanosleep(rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>())

internal fun externTcgetpgrp(fd: CInt): PidT =
    libcUnixPosixMainExternTcgetpgrp(fd)

internal fun externTcsetpgrp(fd: CInt, pgrp: PidT): CInt =
    libcUnixPosixMainExternTcsetpgrp(fd, pgrp)

internal fun externTtyname(fd: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternTtyname(fd)?.toLong() ?: 0L)

internal fun externTtynameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixPosixMainExternTtynameR(fd, buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externUnlink(c: ConstPtr): CInt =
    libcUnixPosixMainExternUnlink(c.rawAddress.toCPointer<ByteVar>())

internal fun externWait(status: MutPtr): PidT =
    libcUnixPosixMainExternWait(status.rawAddress.toCPointer<ByteVar>())

internal fun externWaitpid(pid: PidT, status: MutPtr, options: CInt): PidT =
    libcUnixPosixMainExternWaitpid(pid, status.rawAddress.toCPointer<ByteVar>(), options)

internal fun externWrite(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    libcUnixPosixMainExternWrite(fd, buf.rawAddress.toCPointer<ByteVar>(), count)

internal fun externPread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT =
    libcUnixPosixMainExternPread(fd, buf.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externPwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT =
    libcUnixPosixMainExternPwrite(fd, buf.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externUmask(mask: ModeT): ModeT =
    libcUnixPosixMainExternUmask(mask)

internal fun externUtime(file: ConstPtr, buf: ConstPtr): CInt =
    libcUnixPosixMainExternUtime(file.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externKill(pid: PidT, sig: CInt): CInt =
    libcUnixPosixMainExternKill(pid, sig)

internal fun externKillpg(pgrp: PidT, sig: CInt): CInt =
    libcUnixPosixMainExternKillpg(pgrp, sig)

internal fun externMlock(addr: ConstPtr, len: SizeT): CInt =
    libcUnixPosixMainExternMlock(addr.rawAddress.toCPointer<ByteVar>(), len)

internal fun externMunlock(addr: ConstPtr, len: SizeT): CInt =
    libcUnixPosixMainExternMunlock(addr.rawAddress.toCPointer<ByteVar>(), len)

internal fun externMlockall(flags: CInt): CInt =
    libcUnixPosixMainExternMlockall(flags)

internal fun externMunlockall(): CInt =
    libcUnixPosixMainExternMunlockall()

internal fun externMmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(libcUnixPosixMainExternMmap(addr.rawAddress.toCPointer<ByteVar>(), len, prot, flags, fd, offset)?.toLong() ?: 0L)

internal fun externMunmap(addr: MutPtr, len: SizeT): CInt =
    libcUnixPosixMainExternMunmap(addr.rawAddress.toCPointer<ByteVar>(), len)

internal fun externIfNametoindex(ifname: ConstPtr): CUint =
    libcUnixPosixMainExternIfNametoindex(ifname.rawAddress.toCPointer<ByteVar>())

internal fun externIfIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternIfIndextoname(ifindex, ifname.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externLstat(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixPosixMainExternLstat(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFsync(fd: CInt): CInt =
    libcUnixPosixMainExternFsync(fd)

internal fun externSetenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt =
    libcUnixPosixMainExternSetenv(name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), overwrite)

internal fun externUnsetenv(name: ConstPtr): CInt =
    libcUnixPosixMainExternUnsetenv(name.rawAddress.toCPointer<ByteVar>())

internal fun externSymlink(path1: ConstPtr, path2: ConstPtr): CInt =
    libcUnixPosixMainExternSymlink(path1.rawAddress.toCPointer<ByteVar>(), path2.rawAddress.toCPointer<ByteVar>())

internal fun externTruncate(path: ConstPtr, length: OffT): CInt =
    libcUnixPosixMainExternTruncate(path.rawAddress.toCPointer<ByteVar>(), length)

internal fun externFtruncate(fd: CInt, length: OffT): CInt =
    libcUnixPosixMainExternFtruncate(fd, length)

internal fun externSignal(signum: CInt, handler: SighandlerT): SighandlerT =
    libcUnixPosixMainExternSignal(signum, handler)

internal fun externGetrusage(resource: CInt, usage: MutPtr): CInt =
    libcUnixPosixMainExternGetrusage(resource, usage.rawAddress.toCPointer<ByteVar>())

internal fun externRealpath(pathname: ConstPtr, resolved: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternRealpath(pathname.rawAddress.toCPointer<ByteVar>(), resolved.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externTimes(buf: MutPtr): ClockT =
    libcUnixPosixMainExternTimes(buf.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSelf(): PthreadT =
    (libcUnixPosixMainExternPthreadSelf()?.toLong() ?: 0L).toULong()

internal fun externPthreadEqual(t1: PthreadT, t2: PthreadT): CInt =
    libcUnixPosixMainExternPthreadEqual(t1.toLong().toCPointer<ByteVar>(), t2.toLong().toCPointer<ByteVar>())

internal fun externPthreadJoin(native: PthreadT, value: MutPtr): CInt =
    libcUnixPosixMainExternPthreadJoin(native.toLong().toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadExit(value: MutPtr): Nothing {
    libcUnixPosixMainExternPthreadExit(value.rawAddress.toCPointer<ByteVar>())
    error("Unreachable noreturn C function externPthreadExit")
}

internal fun externPthreadAttrInit(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadAttrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrDestroy(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadAttrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt =
    libcUnixPosixMainExternPthreadAttrGetstacksize(attr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt =
    libcUnixPosixMainExternPthreadAttrSetstacksize(attr.rawAddress.toCPointer<ByteVar>(), stackSize)

internal fun externPthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt =
    libcUnixPosixMainExternPthreadAttrSetdetachstate(attr.rawAddress.toCPointer<ByteVar>(), state)

internal fun externPthreadDetach(thread: PthreadT): CInt =
    libcUnixPosixMainExternPthreadDetach(thread.toLong().toCPointer<ByteVar>())

internal fun externSchedYield(): CInt =
    libcUnixPosixMainExternSchedYield()

internal fun externPthreadKeyCreate(key: MutPtr, dtor: PthreadKeyCreateDtorCallback?): CInt =
    libcUnixPosixMainExternPthreadKeyCreate(key.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externPthreadKeyDelete(key: PthreadKeyT): CInt =
    libcUnixPosixMainExternPthreadKeyDelete(key)

internal fun externPthreadGetspecific(key: PthreadKeyT): MutPtr =
    MutPtr(libcUnixPosixMainExternPthreadGetspecific(key)?.toLong() ?: 0L)

internal fun externPthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt =
    libcUnixPosixMainExternPthreadSetspecific(key, value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt =
    libcUnixPosixMainExternPthreadMutexInit(lock.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexDestroy(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadMutexDestroy(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexLock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadMutexLock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexTrylock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadMutexTrylock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexUnlock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadMutexUnlock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrInit(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadMutexattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrDestroy(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadMutexattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt =
    libcUnixPosixMainExternPthreadMutexattrSettype(attr.rawAddress.toCPointer<ByteVar>(), type)

internal fun externPthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt =
    libcUnixPosixMainExternPthreadCondInit(cond.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondWait(cond: MutPtr, lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadCondWait(cond.rawAddress.toCPointer<ByteVar>(), lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt =
    libcUnixPosixMainExternPthreadCondTimedwait(cond.rawAddress.toCPointer<ByteVar>(), lock.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondSignal(cond: MutPtr): CInt =
    libcUnixPosixMainExternPthreadCondSignal(cond.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondBroadcast(cond: MutPtr): CInt =
    libcUnixPosixMainExternPthreadCondBroadcast(cond.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondDestroy(cond: MutPtr): CInt =
    libcUnixPosixMainExternPthreadCondDestroy(cond.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrInit(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadCondattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadCondattrDestroy(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadCondattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockInit(lock.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockDestroy(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockDestroy(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockRdlock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockRdlock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockTryrdlock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockTryrdlock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockWrlock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockWrlock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockTrywrlock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockTrywrlock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockUnlock(lock: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockUnlock(lock.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockattrInit(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockattrInit(attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockattrDestroy(attr: MutPtr): CInt =
    libcUnixPosixMainExternPthreadRwlockattrDestroy(attr.rawAddress.toCPointer<ByteVar>())

internal fun externGetsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    libcUnixPosixMainExternGetsockopt(sockfd, level, optname, optval.rawAddress.toCPointer<ByteVar>(), optlen.rawAddress.toCPointer<ByteVar>())

internal fun externRaise(signum: CInt): CInt =
    libcUnixPosixMainExternRaise(signum)

internal fun externUtimes(filename: ConstPtr, times: ConstPtr): CInt =
    libcUnixPosixMainExternUtimes(filename.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>())

internal fun externDlopen(filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternDlopen(filename.rawAddress.toCPointer<ByteVar>(), flag)?.toLong() ?: 0L)

internal fun externDlerror(): MutPtr =
    MutPtr(libcUnixPosixMainExternDlerror()?.toLong() ?: 0L)

internal fun externDlsym(handle: MutPtr, symbol: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternDlsym(handle.rawAddress.toCPointer<ByteVar>(), symbol.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externDlclose(handle: MutPtr): CInt =
    libcUnixPosixMainExternDlclose(handle.rawAddress.toCPointer<ByteVar>())

internal fun externGetaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt =
    libcUnixPosixMainExternGetaddrinfo(node.rawAddress.toCPointer<ByteVar>(), service.rawAddress.toCPointer<ByteVar>(), hints.rawAddress.toCPointer<ByteVar>(), res.rawAddress.toCPointer<ByteVar>())

internal fun externFreeaddrinfo(res: MutPtr) {
    libcUnixPosixMainExternFreeaddrinfo(res.rawAddress.toCPointer<ByteVar>())
}

internal fun externHstrerror(errcode: CInt): ConstPtr =
    ConstPtr(libcUnixPosixMainExternHstrerror(errcode)?.toLong() ?: 0L)

internal fun externGaiStrerror(errcode: CInt): ConstPtr =
    ConstPtr(libcUnixPosixMainExternGaiStrerror(errcode)?.toLong() ?: 0L)

internal fun externResInit(): CInt =
    libcUnixPosixMainExternResInit()

internal fun externGmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGmtimeR(timeP.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externLocaltimeR(timeP: ConstPtr, result: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternLocaltimeR(timeP.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMktime(tm: MutPtr): TimeT =
    libcUnixPosixMainExternMktime(tm.rawAddress.toCPointer<ByteVar>())

internal fun externTime(time: MutPtr): TimeT =
    libcUnixPosixMainExternTime(time.rawAddress.toCPointer<ByteVar>())

internal fun externGmtime(timeP: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGmtime(timeP.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externLocaltime(timeP: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternLocaltime(timeP.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externDifftime(time1: TimeT, time0: TimeT): CDouble =
    libcUnixPosixMainExternDifftime(time1, time0)

internal fun externTimegm(tm: MutPtr): TimeT =
    libcUnixPosixMainExternTimegm(tm.rawAddress.toCPointer<ByteVar>())

internal fun externMknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixPosixMainExternMknod(pathname.rawAddress.toCPointer<ByteVar>(), mode, dev)

internal fun externGethostname(name: MutPtr, len: SizeT): CInt =
    libcUnixPosixMainExternGethostname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externEndservent() {
    libcUnixPosixMainExternEndservent()
}

internal fun externGetservbyname(name: ConstPtr, proto: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGetservbyname(name.rawAddress.toCPointer<ByteVar>(), proto.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetservbyport(port: CInt, proto: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGetservbyport(port, proto.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetservent(): MutPtr =
    MutPtr(libcUnixPosixMainExternGetservent()?.toLong() ?: 0L)

internal fun externSetservent(stayopen: CInt) {
    libcUnixPosixMainExternSetservent(stayopen)
}

internal fun externGetprotobyname(name: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternGetprotobyname(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetprotobynumber(proto: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternGetprotobynumber(proto)?.toLong() ?: 0L)

internal fun externChroot(name: ConstPtr): CInt =
    libcUnixPosixMainExternChroot(name.rawAddress.toCPointer<ByteVar>())

internal fun externUsleep(secs: CUint): CInt =
    libcUnixPosixMainExternUsleep(secs)

internal fun externSend(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT =
    libcUnixPosixMainExternSend(socket, buf.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externRecv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT =
    libcUnixPosixMainExternRecv(socket, buf.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externPutenv(string: MutPtr): CInt =
    libcUnixPosixMainExternPutenv(string.rawAddress.toCPointer<ByteVar>())

internal fun externPoll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt =
    libcUnixPosixMainExternPoll(fds.rawAddress.toCPointer<ByteVar>(), nfds, timeout)

internal fun externSelect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt =
    libcUnixPosixMainExternSelect(nfds, readfds.rawAddress.toCPointer<ByteVar>(), writefds.rawAddress.toCPointer<ByteVar>(), errorfds.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

internal fun externSetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternSetlocale(category, locale.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externLocaleconv(): MutPtr =
    MutPtr(libcUnixPosixMainExternLocaleconv()?.toLong() ?: 0L)

internal fun externSemWait(sem: MutPtr): CInt =
    libcUnixPosixMainExternSemWait(sem.rawAddress.toCPointer<ByteVar>())

internal fun externSemTrywait(sem: MutPtr): CInt =
    libcUnixPosixMainExternSemTrywait(sem.rawAddress.toCPointer<ByteVar>())

internal fun externSemPost(sem: MutPtr): CInt =
    libcUnixPosixMainExternSemPost(sem.rawAddress.toCPointer<ByteVar>())

internal fun externStatvfs(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixPosixMainExternStatvfs(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatvfs(fd: CInt, buf: MutPtr): CInt =
    libcUnixPosixMainExternFstatvfs(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externSigemptyset(set: MutPtr): CInt =
    libcUnixPosixMainExternSigemptyset(set.rawAddress.toCPointer<ByteVar>())

internal fun externSigaddset(set: MutPtr, signum: CInt): CInt =
    libcUnixPosixMainExternSigaddset(set.rawAddress.toCPointer<ByteVar>(), signum)

internal fun externSigfillset(set: MutPtr): CInt =
    libcUnixPosixMainExternSigfillset(set.rawAddress.toCPointer<ByteVar>())

internal fun externSigdelset(set: MutPtr, signum: CInt): CInt =
    libcUnixPosixMainExternSigdelset(set.rawAddress.toCPointer<ByteVar>(), signum)

internal fun externSigismember(set: ConstPtr, signum: CInt): CInt =
    libcUnixPosixMainExternSigismember(set.rawAddress.toCPointer<ByteVar>(), signum)

internal fun externSigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixPosixMainExternSigprocmask(how, set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>())

internal fun externSigpending(set: MutPtr): CInt =
    libcUnixPosixMainExternSigpending(set.rawAddress.toCPointer<ByteVar>())

internal fun externSysconf(name: CInt): CLong =
    libcUnixPosixMainExternSysconf(name)

internal fun externMkfifo(path: ConstPtr, mode: ModeT): CInt =
    libcUnixPosixMainExternMkfifo(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externFseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    libcUnixPosixMainExternFseeko(stream.rawAddress.toCPointer<ByteVar>(), offset, whence)

internal fun externFtello(stream: MutPtr): OffT =
    libcUnixPosixMainExternFtello(stream.rawAddress.toCPointer<ByteVar>())

internal fun externTcdrain(fd: CInt): CInt =
    libcUnixPosixMainExternTcdrain(fd)

internal fun externCfgetispeed(termios: ConstPtr): SpeedT =
    libcUnixPosixMainExternCfgetispeed(termios.rawAddress.toCPointer<ByteVar>())

internal fun externCfgetospeed(termios: ConstPtr): SpeedT =
    libcUnixPosixMainExternCfgetospeed(termios.rawAddress.toCPointer<ByteVar>())

internal fun externCfsetispeed(termios: MutPtr, speed: SpeedT): CInt =
    libcUnixPosixMainExternCfsetispeed(termios.rawAddress.toCPointer<ByteVar>(), speed)

internal fun externCfsetospeed(termios: MutPtr, speed: SpeedT): CInt =
    libcUnixPosixMainExternCfsetospeed(termios.rawAddress.toCPointer<ByteVar>(), speed)

internal fun externTcgetattr(fd: CInt, termios: MutPtr): CInt =
    libcUnixPosixMainExternTcgetattr(fd, termios.rawAddress.toCPointer<ByteVar>())

internal fun externTcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt =
    libcUnixPosixMainExternTcsetattr(fd, optionalActions, termios.rawAddress.toCPointer<ByteVar>())

internal fun externTcflow(fd: CInt, action: CInt): CInt =
    libcUnixPosixMainExternTcflow(fd, action)

internal fun externTcflush(fd: CInt, action: CInt): CInt =
    libcUnixPosixMainExternTcflush(fd, action)

internal fun externTcgetsid(fd: CInt): PidT =
    libcUnixPosixMainExternTcgetsid(fd)

internal fun externTcsendbreak(fd: CInt, duration: CInt): CInt =
    libcUnixPosixMainExternTcsendbreak(fd, duration)

internal fun externMkstemp(template: MutPtr): CInt =
    libcUnixPosixMainExternMkstemp(template.rawAddress.toCPointer<ByteVar>())

internal fun externMkdtemp(template: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternMkdtemp(template.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externTmpnam(ptr: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternTmpnam(ptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externOpenlog(ident: ConstPtr, logopt: CInt, facility: CInt) {
    libcUnixPosixMainExternOpenlog(ident.rawAddress.toCPointer<ByteVar>(), logopt, facility)
}

internal fun externCloselog() {
    libcUnixPosixMainExternCloselog()
}

internal fun externSetlogmask(maskpri: CInt): CInt =
    libcUnixPosixMainExternSetlogmask(maskpri)

internal fun externSyslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) {
    libcUnixPosixMainExternSyslog(priority, message.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

internal fun externNice(incr: CInt): CInt =
    libcUnixPosixMainExternNice(incr)

internal fun externGrantpt(fd: CInt): CInt =
    libcUnixPosixMainExternGrantpt(fd)

internal fun externPosixOpenpt(flags: CInt): CInt =
    libcUnixPosixMainExternPosixOpenpt(flags)

internal fun externPtsname(fd: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternPtsname(fd)?.toLong() ?: 0L)

internal fun externUnlockpt(fd: CInt): CInt =
    libcUnixPosixMainExternUnlockpt(fd)

internal fun externStrcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternStrcasestr(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT =
    libcUnixPosixMainExternGetline(lineptr.rawAddress.toCPointer<ByteVar>(), n.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>())

internal fun externLockf(fd: CInt, cmd: CInt, len: OffT): CInt =
    libcUnixPosixMainExternLockf(fd, cmd, len)

internal fun externAdjtime(delta: ConstPtr, olddelta: MutPtr): CInt =
    libcUnixPosixMainExternAdjtime(delta.rawAddress.toCPointer<ByteVar>(), olddelta.rawAddress.toCPointer<ByteVar>())

internal fun externStpncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixPosixMainExternStpncpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externSigqueue(pid: PidT, sig: CInt, value: Sigval): CInt =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externSigqueue")

internal fun externConfstr(name: CInt, buf: MutPtr, len: SizeT): SizeT =
    libcUnixPosixMainExternConfstr(name, buf.rawAddress.toCPointer<ByteVar>(), len)

internal fun externDladdr(addr: ConstPtr, info: MutPtr): CInt =
    libcUnixPosixMainExternDladdr(addr.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>())

internal fun externFlock(fd: CInt, operation: CInt): CInt =
    libcUnixPosixMainExternFlock(fd, operation)

internal fun externOpenWmemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternOpenWmemstream(ptr.rawAddress.toCPointer<ByteVar>(), sizeloc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetsid(pid: PidT): PidT =
    libcUnixPosixMainExternGetsid(pid)

internal fun externPause(): CInt =
    libcUnixPosixMainExternPause()

internal fun externMkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    libcUnixPosixMainExternMkdirat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externOpenat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    libcUnixPosixMainExternOpenat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), flags, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externFdopendir(fd: CInt): MutPtr =
    MutPtr(libcUnixPosixMainExternFdopendir(fd)?.toLong() ?: 0L)

internal fun externReaddirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    libcUnixPosixMainExternReaddirR(dirp.rawAddress.toCPointer<ByteVar>(), entry.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())

internal fun externReadlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT =
    libcUnixPosixMainExternReadlinkat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), bufsiz)

internal fun externFmemopen(buf: MutPtr, size: SizeT, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternFmemopen(buf.rawAddress.toCPointer<ByteVar>(), size, mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externOpenMemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr =
    MutPtr(libcUnixPosixMainExternOpenMemstream(ptr.rawAddress.toCPointer<ByteVar>(), sizeloc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externAtexit(cb: AtexitCbCallback): CInt =
    libcUnixPosixMainExternAtexit(0L.toCPointer<ByteVar>())

internal fun externSigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt =
    libcUnixPosixMainExternSigaction(signum, act.rawAddress.toCPointer<ByteVar>(), oldact.rawAddress.toCPointer<ByteVar>())

internal fun externReadlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT =
    libcUnixPosixMainExternReadlink(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), bufsz)

internal fun externPselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    libcUnixPosixMainExternPselect(nfds, readfds.rawAddress.toCPointer<ByteVar>(), writefds.rawAddress.toCPointer<ByteVar>(), errorfds.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>())

internal fun externCfmakeraw(termios: MutPtr) {
    libcUnixPosixMainExternCfmakeraw(termios.rawAddress.toCPointer<ByteVar>())
}

internal fun externCfsetspeed(termios: MutPtr, speed: SpeedT): CInt =
    libcUnixPosixMainExternCfsetspeed(termios.rawAddress.toCPointer<ByteVar>(), speed)

internal fun externFnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt =
    libcUnixPosixMainExternFnmatch(pattern.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), flags)
