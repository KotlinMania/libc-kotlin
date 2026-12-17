@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidSetAbortMessage
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidArc4random
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidArc4randomBuf
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidArc4randomUniform
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidBasename
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidClockNanosleep
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidClone
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidDaemon
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidDirname
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidDlIteratePhdr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEndgrent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEpollCreate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEpollCreate1
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEpollCtl
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEpollWait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidErrno
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEventfd
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEventfdRead
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidEventfdWrite
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFaccessat
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFallocate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFallocate64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFflushUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFgetsUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFgetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFlistxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFreadUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFremovexattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFsetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidFwriteUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetauxval
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetentropy
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetgrent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetgrgid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetgrgidR
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetgrnam
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetgrnamR
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetgrouplist
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetnameinfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetoptLong
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetpriority
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetrandom
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGettid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetutent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidGetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidInitgroups
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidInotifyAddWatch
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidInotifyInit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidInotifyInit1
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidInotifyRmWatch
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidKlogctl
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidLgetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidListxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidLlistxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidLremovexattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidLsetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMadvise
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMallinfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMallocInfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMallocUsableSize
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMemfdCreate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMemmem
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMlock2
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMount
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMprotect
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidMsync
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPersonality
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPopen
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPosixFallocate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPosixFallocate64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPpoll
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPrctl
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPreadv
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPrlimit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidProcessVmReadv
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidProcessVmWritev
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPtrace
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidPwritev
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidReallocarray
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidRegcomp
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidRegerror
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidRegexec
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidRegfree
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidRemovexattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidRenameat2
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedCpualloc
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedCpucount
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedCpufree
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedGetaffinity
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedGetcpu
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedGetparam
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedGetscheduler
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedRrGetInterval
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedSetaffinity
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedSetparam
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSchedSetscheduler
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSeekdir
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSemClose
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSemGetvalue
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSemOpen
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSemTimedwait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSemUnlink
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSendfile
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSendfile64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetfsgid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetfsuid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetgrent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSethostname
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetns
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetpriority
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetutent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSigaltstack
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSignalfd
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSigsuspend
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSigtimedwait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSigwait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSplice
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidStrerrorR
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSwapoff
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSwapon
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSync
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSyncfs
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSyscall
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSysinfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSystemPropertyFind
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSystemPropertyFindNth
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSystemPropertyForeach
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSystemPropertyGet
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidSystemPropertySet
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidTee
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidTelldir
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidTgkill
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidTimerfdCreate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidTimerfdGettime
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidTimerfdSettime
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidUmount
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidUmount2
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidUnshare
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidUtmpname
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidVmsplice
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun setgrent() {
    libcUnixLinuxlikeAndroidSetgrent()
}

public actual fun endgrent() {
    libcUnixLinuxlikeAndroidEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidGetgrent()?.toLong() ?: 0L)

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGetrlimit64(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSetrlimit64(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    libcUnixLinuxlikeAndroidPrlimit(pid, resource.toInt(), newLimit.rawAddress.toCPointer<ByteVar>(), oldLimit.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun prlimit64(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    libcUnixLinuxlikeAndroidPrlimit64(pid, resource.toInt(), newLimit.rawAddress.toCPointer<ByteVar>(), oldLimit.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeAndroidStrerrorR(errnum.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidMlock2(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixLinuxlikeAndroidMadvise(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidMsync(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixLinuxlikeAndroidMprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen.toULong(), serv.rawAddress.toCPointer<ByteVar>(), servlen.toULong(), flags.toInt()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    libcUnixLinuxlikeAndroidPreadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), count.toInt(), offset.toLong()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    libcUnixLinuxlikeAndroidPwritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), count.toInt(), offset.toLong()).toIsize()

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    libcUnixLinuxlikeAndroidProcessVmReadv(pid, localIov.rawAddress.toCPointer<ByteVar>(), localIovCount.toULong(), remoteIov.rawAddress.toCPointer<ByteVar>(), remoteIovCount.toULong(), flags.toULong()).toIsize()

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    libcUnixLinuxlikeAndroidProcessVmWritev(pid, localIov.rawAddress.toCPointer<ByteVar>(), localIovCount.toULong(), remoteIov.rawAddress.toCPointer<ByteVar>(), remoteIovCount.toULong(), flags.toULong()).toIsize()

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    libcUnixLinuxlikeAndroidPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    libcUnixLinuxlikeAndroidGetpriority(which.toInt(), who.toUInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    libcUnixLinuxlikeAndroidSetpriority(which.toInt(), who.toUInt(), prio.toInt()).toCInt()

public actual fun schedCpualloc(count: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidSchedCpualloc(count.toULong())?.toLong() ?: 0L)

public actual fun schedCpufree(set: MutPtr) {
    libcUnixLinuxlikeAndroidSchedCpufree(set.rawAddress.toCPointer<ByteVar>())
}

public actual fun schedCpucount(setsize: SizeT, set: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSchedCpucount(setsize.toULong(), set.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetcpu(): CInt =
    libcUnixLinuxlikeAndroidSchedGetcpu().toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        libcUnixLinuxlikeAndroidMallinfo(kmRetAddr.toCPointer<ByteVar>())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    libcUnixLinuxlikeAndroidMallocInfo(options.toInt(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    libcUnixLinuxlikeAndroidMallocUsableSize(ptr.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun utmpname(name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidUtmpname(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setutent() {
    libcUnixLinuxlikeAndroidSetutent()
}

public actual fun getutent(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidGetutent()?.toLong() ?: 0L)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    libcUnixLinuxlikeAndroidSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc.toLong())
}

public actual fun telldir(dirp: MutPtr): CLong =
    libcUnixLinuxlikeAndroidTelldir(dirp.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    libcUnixLinuxlikeAndroidFallocate(fd.toInt(), mode.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixLinuxlikeAndroidFallocate64(fd.toInt(), mode.toInt(), offset, len).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    libcUnixLinuxlikeAndroidPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixLinuxlikeAndroidPosixFallocate64(fd.toInt(), offset, len).toCInt()

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidGetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size.toULong()).toIsize()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidLgetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size.toULong()).toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidFgetxattr(filedes.toInt(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size.toULong()).toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidSetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size.toULong(), flags.toInt()).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidLsetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size.toULong(), flags.toInt()).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidFsetxattr(filedes.toInt(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size.toULong(), flags.toInt()).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidListxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size.toULong()).toIsize()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidLlistxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size.toULong()).toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidFlistxattr(filedes.toInt(), list.rawAddress.toCPointer<ByteVar>(), size.toULong()).toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidRemovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidLremovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidFremovexattr(filedes.toInt(), name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidSignalfd(fd.toInt(), mask.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun timerfdCreate(clock: ClockidT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidTimerfdCreate(clock.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currentValue: MutPtr): CInt =
    libcUnixLinuxlikeAndroidTimerfdGettime(fd.toInt(), currentValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixLinuxlikeAndroidTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    libcUnixLinuxlikeAndroidSyscall(num.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSchedGetaffinity(pid, cpusetsize.toULong(), cpuset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSchedSetaffinity(pid, cpusetsize.toULong(), cpuset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    libcUnixLinuxlikeAndroidEpollCreate(size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    libcUnixLinuxlikeAndroidEpollCreate1(flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    libcUnixLinuxlikeAndroidEpollWait(epfd.toInt(), events.rawAddress.toCPointer<ByteVar>(), maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    libcUnixLinuxlikeAndroidEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun unshare(flags: CInt): CInt =
    libcUnixLinuxlikeAndroidUnshare(flags.toInt()).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidUmount(target.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    libcUnixLinuxlikeAndroidSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidTee(fdIn.toInt(), fdOut.toInt(), len.toULong(), flags.toUInt()).toIsize()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidSplice(fdIn.toInt(), offIn.rawAddress.toCPointer<ByteVar>(), fdOut.toInt(), offOut.rawAddress.toCPointer<ByteVar>(), len.toULong(), flags.toUInt()).toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidEventfd(initval.toUInt(), flags.toInt()).toCInt()

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    libcUnixLinuxlikeAndroidEventfdRead(fd.toInt(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    libcUnixLinuxlikeAndroidEventfdWrite(fd.toInt(), value).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSchedRrGetInterval(pid, tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSchedSetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setns(fd: CInt, nstype: CInt): CInt =
    libcUnixLinuxlikeAndroidSetns(fd.toInt(), nstype.toInt()).toCInt()

public actual fun swapoff(puath: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSwapoff(puath.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidVmsplice(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), nrSegs.toULong(), flags.toUInt()).toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidMount(src.rawAddress.toCPointer<ByteVar>(), target.rawAddress.toCPointer<ByteVar>(), fstype.rawAddress.toCPointer<ByteVar>(), flags.toULong(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun personality(persona: CUint): CInt =
    libcUnixLinuxlikeAndroidPersonality(persona.toUInt()).toCInt()

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidPrctl(option.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSchedGetparam(pid, param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidPpoll(fds.rawAddress.toCPointer<ByteVar>(), nfds.toUInt(), timeout.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidClone(cb.rawAddress.toCPointer<ByteVar>(), childStack.rawAddress.toCPointer<ByteVar>(), flags.toInt(), arg.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    libcUnixLinuxlikeAndroidSchedGetscheduler(pid).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    libcUnixLinuxlikeAndroidSethostname(name.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    libcUnixLinuxlikeAndroidSchedGetPriorityMin(policy.toInt()).toCInt()

public actual fun sysinfo(info: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSysinfo(info.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidUmount2(target.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    libcUnixLinuxlikeAndroidSwapon(path.rawAddress.toCPointer<ByteVar>(), swapflags.toInt()).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidSendfile(outFd.toInt(), inFd.toInt(), offset.rawAddress.toCPointer<ByteVar>(), count.toULong()).toIsize()

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidSendfile64(outFd.toInt(), inFd.toInt(), offset.rawAddress.toCPointer<ByteVar>(), count.toULong()).toIsize()

public actual fun setfsgid(gid: GidT): CInt =
    libcUnixLinuxlikeAndroidSetfsgid(gid).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    libcUnixLinuxlikeAndroidSetfsuid(uid).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSigsuspend(mask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSemClose(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun semUnlink(name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSemUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixLinuxlikeAndroidDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSigtimedwait(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidGetgrgid(gid)?.toLong() ?: 0L)

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGetgrouplist(user.rawAddress.toCPointer<ByteVar>(), group, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    libcUnixLinuxlikeAndroidInitgroups(user.rawAddress.toCPointer<ByteVar>(), group).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidFaccessat(dirfd.toInt(), pathname.rawAddress.toCPointer<ByteVar>(), mode.toInt(), flags.toInt()).toCInt()

public actual fun errno(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidErrno()?.toLong() ?: 0L)

public actual fun inotifyRmWatch(fd: CInt, wd: UInt): CInt =
    libcUnixLinuxlikeAndroidInotifyRmWatch(fd.toInt(), wd).toCInt()

public actual fun inotifyInit(): CInt =
    libcUnixLinuxlikeAndroidInotifyInit().toCInt()

public actual fun inotifyInit1(flags: CInt): CInt =
    libcUnixLinuxlikeAndroidInotifyInit1(flags.toInt()).toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    libcUnixLinuxlikeAndroidInotifyAddWatch(fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), mask).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    libcUnixLinuxlikeAndroidRegcomp(preg.rawAddress.toCPointer<ByteVar>(), pattern.rawAddress.toCPointer<ByteVar>(), cflags.toInt()).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    libcUnixLinuxlikeAndroidRegexec(preg.rawAddress.toCPointer<ByteVar>(), input.rawAddress.toCPointer<ByteVar>(), nmatch.toULong(), pmatch.rawAddress.toCPointer<ByteVar>(), eflags.toInt()).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    libcUnixLinuxlikeAndroidRegerror(errcode.toInt(), preg.rawAddress.toCPointer<ByteVar>(), errbuf.rawAddress.toCPointer<ByteVar>(), errbufSize.toULong()).toUsize()

public actual fun regfree(preg: MutPtr) {
    libcUnixLinuxlikeAndroidRegfree(preg.rawAddress.toCPointer<ByteVar>())
}

public actual fun androidSetAbortMessage(msg: ConstPtr) {
    libcUnixLinuxlikeAndroidAndroidSetAbortMessage(msg.rawAddress.toCPointer<ByteVar>())
}

public actual fun gettid(): PidT =
    libcUnixLinuxlikeAndroidGettid()

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    libcUnixLinuxlikeAndroidTgkill(tgid, tid, sig.toInt()).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    libcUnixLinuxlikeAndroidGetauxval(type.toULong()).toCUlong()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidGetrandom(buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), flags.toUInt()).toIsize()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeAndroidGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun systemPropertySet(name: ConstPtr, value: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidSystemPropertySet(name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun systemPropertyGet(name: ConstPtr, value: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSystemPropertyGet(name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun systemPropertyFind(name: ConstPtr): ConstPtr =
    ConstPtr(libcUnixLinuxlikeAndroidSystemPropertyFind(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun systemPropertyFindNth(n: CUint): ConstPtr =
    ConstPtr(libcUnixLinuxlikeAndroidSystemPropertyFindNth(n.toUInt())?.toLong() ?: 0L)

public actual fun systemPropertyForeach(callback: CFnPtr, cookie: MutPtr): CInt =
    libcUnixLinuxlikeAndroidSystemPropertyForeach(callback.rawAddress.toCPointer<ByteVar>(), cookie.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    libcUnixLinuxlikeAndroidDlIteratePhdr((callback?.rawAddress ?: 0L).toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun arc4random(): UInt =
    libcUnixLinuxlikeAndroidArc4random()

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    libcUnixLinuxlikeAndroidArc4randomUniform(upperBound)

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    libcUnixLinuxlikeAndroidArc4randomBuf(buf.rawAddress.toCPointer<ByteVar>(), n.toULong())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidReallocarray(ptr.rawAddress.toCPointer<ByteVar>(), nmemb.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidDirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    libcUnixLinuxlikeAndroidGetoptLong(argc.toInt(), argv.rawAddress.toCPointer<ByteVar>(), optstring.rawAddress.toCPointer<ByteVar>(), longopts.rawAddress.toCPointer<ByteVar>(), longindex.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sync() {
    libcUnixLinuxlikeAndroidSync()
}

public actual fun syncfs(fd: CInt): CInt =
    libcUnixLinuxlikeAndroidSyncfs(fd.toInt()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidMemmem(haystack.rawAddress.toCPointer<ByteVar>(), haystacklen.toULong(), needle.rawAddress.toCPointer<ByteVar>(), needlelen.toULong())?.toLong() ?: 0L)

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixLinuxlikeAndroidFreadUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size.toULong(), nobj.toULong(), stream.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun fwriteUnlocked(buf: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixLinuxlikeAndroidFwriteUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size.toULong(), nobj.toULong(), stream.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun fflushUnlocked(stream: MutPtr): CInt =
    libcUnixLinuxlikeAndroidFflushUnlocked(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fgetsUnlocked(buf: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidFgetsUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size.toInt(), stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    libcUnixLinuxlikeAndroidKlogctl(syslogType.toInt(), bufp.rawAddress.toCPointer<ByteVar>(), len.toInt()).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    libcUnixLinuxlikeAndroidMemfdCreate(name.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    libcUnixLinuxlikeAndroidRenameat2(olddirfd.toInt(), oldpath.rawAddress.toCPointer<ByteVar>(), newdirfd.toInt(), newpath.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()
