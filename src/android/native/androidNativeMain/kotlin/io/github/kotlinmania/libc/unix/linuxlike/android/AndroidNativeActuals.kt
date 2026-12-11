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
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternAndroidSetAbortMessage
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4random
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4randomBuf
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4randomUniform
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternBasename
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternClockNanosleep
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternClone
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternDaemon
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternDirname
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternDlIteratePhdr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEndgrent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCreate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCreate1
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCtl
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollWait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternErrno
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfd
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfdRead
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfdWrite
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFaccessat
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFallocate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFallocate64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFflushUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFgetsUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFgetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFlistxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFreadUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFremovexattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFsetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternFwriteUnlocked
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetauxval
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetentropy
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrgid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrgidR
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrnam
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrnamR
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrouplist
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetnameinfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetoptLong
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetpriority
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrandom
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGettid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetutent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternGetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternInitgroups
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyAddWatch
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyInit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyInit1
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyRmWatch
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternKlogctl
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternLgetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternListxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternLlistxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternLremovexattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternLsetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMadvise
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMallocInfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMallocUsableSize
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMemfdCreate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMemmem
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMlock2
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMount
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMprotect
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternMsync
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPersonality
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPopen
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPosixFallocate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPosixFallocate64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPpoll
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPrctl
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPreadv
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPrlimit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternProcessVmReadv
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternProcessVmWritev
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPtrace
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternPwritev
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternReallocarray
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternRegcomp
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternRegerror
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternRegexec
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternRegfree
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternRemovexattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternRenameat2
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpualloc
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpucount
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpufree
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetaffinity
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetcpu
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetparam
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetscheduler
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedRrGetInterval
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetaffinity
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetparam
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetscheduler
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSeekdir
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSemClose
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSemGetvalue
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSemOpen
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSemTimedwait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSemUnlink
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSendfile
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSendfile64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetfsgid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetfsuid
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetgrent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSethostname
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetns
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetpriority
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetutent
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSetxattr
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSigaltstack
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSignalfd
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSigsuspend
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSigtimedwait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSigwait
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSplice
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternStrerrorR
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSwapoff
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSwapon
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSync
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSyncfs
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSyscall
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSysinfo
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyFind
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyFindNth
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyForeach
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyGet
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertySet
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternTee
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternTelldir
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternTgkill
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdCreate
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdGettime
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdSettime
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternUmount
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternUmount2
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternUnshare
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternUtmpname
import io.github.kotlinmania.libc.unix.linuxlike.android.cinterop.libcUnixLinuxlikeAndroidAndroidNativeMainExternVmsplice
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externSetgrent() {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetgrent()
}

internal fun externEndgrent() {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEndgrent()
}

internal fun externGetgrent(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrent()?.toLong() ?: 0L)

internal fun externGetrlimit64(resource: CInt, rlim: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrlimit64(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externSetrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetrlimit64(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externGetrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrlimit(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externSetrlimit(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetrlimit(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externPrlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPrlimit(pid, resource, newLimit.rawAddress.toCPointer<ByteVar>(), oldLimit.rawAddress.toCPointer<ByteVar>())

internal fun externPrlimit64(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPrlimit64(pid, resource, newLimit.rawAddress.toCPointer<ByteVar>(), oldLimit.rawAddress.toCPointer<ByteVar>())

internal fun externStrerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternStrerrorR(errnum, buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externGettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>())

internal fun externMlock2(addr: ConstPtr, len: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMlock2(addr.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMadvise(addr.rawAddress.toCPointer<ByteVar>(), len, advice)

internal fun externMsync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMsync(addr.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externMprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMprotect(addr.rawAddress.toCPointer<ByteVar>(), len, prot)

internal fun externGetnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen, serv.rawAddress.toCPointer<ByteVar>(), servlen, flags)

internal fun externPreadv(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPreadv(fd, iov.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externPwritev(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPwritev(fd, iov.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externProcessVmReadv(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternProcessVmReadv(pid, localIov.rawAddress.toCPointer<ByteVar>(), localIovCount, remoteIov.rawAddress.toCPointer<ByteVar>(), remoteIovCount, flags)

internal fun externProcessVmWritev(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternProcessVmWritev(pid, localIov.rawAddress.toCPointer<ByteVar>(), localIovCount, remoteIov.rawAddress.toCPointer<ByteVar>(), remoteIovCount, flags)

internal fun externPtrace(request: CInt, vararg variadicArgs: Long): CLong =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPtrace(request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externGetpriority(which: CInt, who: IdT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetpriority(which, who)

internal fun externSetpriority(which: CInt, who: IdT, prio: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetpriority(which, who, prio)

internal fun externSchedCpualloc(count: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpualloc(count)?.toLong() ?: 0L)

internal fun externSchedCpufree(set: MutPtr) {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpufree(set.rawAddress.toCPointer<ByteVar>())
}

internal fun externSchedCpucount(setsize: SizeT, set: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpucount(setsize, set.rawAddress.toCPointer<ByteVar>())

internal fun externSchedGetcpu(): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetcpu()

internal fun externMallinfo(): Mallinfo =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externMallinfo")

internal fun externMallocInfo(options: CInt, stream: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMallocInfo(options, stream.rawAddress.toCPointer<ByteVar>())

internal fun externMallocUsableSize(ptr: ConstPtr): SizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMallocUsableSize(ptr.rawAddress.toCPointer<ByteVar>())

internal fun externUtmpname(name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternUtmpname(name.rawAddress.toCPointer<ByteVar>())

internal fun externSetutent() {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetutent()
}

internal fun externGetutent(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternGetutent()?.toLong() ?: 0L)

internal fun externSeekdir(dirp: MutPtr, loc: CLong) {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc)
}

internal fun externTelldir(dirp: MutPtr): CLong =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternTelldir(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externFallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFallocate(fd, mode, offset, len)

internal fun externFallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFallocate64(fd, mode, offset, len)

internal fun externPosixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPosixFallocate(fd, offset, len)

internal fun externPosixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPosixFallocate64(fd, offset, len)

internal fun externGetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size)

internal fun externLgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternLgetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size)

internal fun externFgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFgetxattr(filedes, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size)

internal fun externSetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externLsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternLsetxattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externFsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFsetxattr(filedes, name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), size, flags)

internal fun externListxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternListxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size)

internal fun externLlistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternLlistxattr(path.rawAddress.toCPointer<ByteVar>(), list.rawAddress.toCPointer<ByteVar>(), size)

internal fun externFlistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFlistxattr(filedes, list.rawAddress.toCPointer<ByteVar>(), size)

internal fun externRemovexattr(path: ConstPtr, name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternRemovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())

internal fun externLremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternLremovexattr(path.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())

internal fun externFremovexattr(filedes: CInt, name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFremovexattr(filedes, name.rawAddress.toCPointer<ByteVar>())

internal fun externSignalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSignalfd(fd, mask.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externTimerfdCreate(clock: ClockidT, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdCreate(clock, flags)

internal fun externTimerfdGettime(fd: CInt, currentValue: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdGettime(fd, currentValue.rawAddress.toCPointer<ByteVar>())

internal fun externTimerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdSettime(fd, flags, newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>())

internal fun externSyscall(num: CLong, vararg variadicArgs: Long): CLong =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSyscall(num, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSchedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetaffinity(pid, cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externSchedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetaffinity(pid, cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externEpollCreate(size: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCreate(size)

internal fun externEpollCreate1(flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCreate1(flags)

internal fun externEpollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollWait(epfd, events.rawAddress.toCPointer<ByteVar>(), maxevents, timeout)

internal fun externEpollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCtl(epfd, op, fd, event.rawAddress.toCPointer<ByteVar>())

internal fun externUnshare(flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternUnshare(flags)

internal fun externUmount(target: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternUmount(target.rawAddress.toCPointer<ByteVar>())

internal fun externSchedGetPriorityMax(policy: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetPriorityMax(policy)

internal fun externTee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternTee(fdIn, fdOut, len, flags)

internal fun externSettimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>())

internal fun externSplice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSplice(fdIn, offIn.rawAddress.toCPointer<ByteVar>(), fdOut, offOut.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externEventfd(initval: CUint, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfd(initval, flags)

internal fun externEventfdRead(fd: CInt, value: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfdRead(fd, value.rawAddress.toCPointer<ByteVar>())

internal fun externEventfdWrite(fd: CInt, value: EventfdT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfdWrite(fd, value)

internal fun externSchedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedRrGetInterval(pid, tp.rawAddress.toCPointer<ByteVar>())

internal fun externSemTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externSemGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>())

internal fun externSchedSetparam(pid: PidT, param: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetparam(pid, param.rawAddress.toCPointer<ByteVar>())

internal fun externSetns(fd: CInt, nstype: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetns(fd, nstype)

internal fun externSwapoff(puath: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSwapoff(puath.rawAddress.toCPointer<ByteVar>())

internal fun externVmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternVmsplice(fd, iov.rawAddress.toCPointer<ByteVar>(), nrSegs, flags)

internal fun externMount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMount(src.rawAddress.toCPointer<ByteVar>(), target.rawAddress.toCPointer<ByteVar>(), fstype.rawAddress.toCPointer<ByteVar>(), flags, data.rawAddress.toCPointer<ByteVar>())

internal fun externPersonality(persona: CUint): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPersonality(persona)

internal fun externPrctl(option: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPrctl(option, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSchedGetparam(pid: PidT, param: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetparam(pid, param.rawAddress.toCPointer<ByteVar>())

internal fun externPpoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternPpoll(fds.rawAddress.toCPointer<ByteVar>(), nfds, timeout.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>())

internal fun externClone(cb: CloneCbCallback, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternClone(0L.toCPointer<ByteVar>(), childStack.rawAddress.toCPointer<ByteVar>(), flags, arg.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externSchedGetscheduler(pid: PidT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetscheduler(pid)

internal fun externClockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternClockNanosleep(clkId, flags, rqtp.rawAddress.toCPointer<ByteVar>(), rmtp.rawAddress.toCPointer<ByteVar>())

internal fun externSethostname(name: ConstPtr, len: SizeT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSethostname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externSchedGetPriorityMin(policy: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetPriorityMin(policy)

internal fun externSysinfo(info: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSysinfo(info.rawAddress.toCPointer<ByteVar>())

internal fun externUmount2(target: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternUmount2(target.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externSwapon(path: ConstPtr, swapflags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSwapon(path.rawAddress.toCPointer<ByteVar>(), swapflags)

internal fun externSchedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetscheduler(pid, policy, param.rawAddress.toCPointer<ByteVar>())

internal fun externSendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSendfile(outFd, inFd, offset.rawAddress.toCPointer<ByteVar>(), count)

internal fun externSendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSendfile64(outFd, inFd, offset.rawAddress.toCPointer<ByteVar>(), count)

internal fun externSetfsgid(gid: GidT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetfsgid(gid)

internal fun externSetfsuid(uid: UidT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSetfsuid(uid)

internal fun externSigsuspend(mask: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSigsuspend(mask.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externSigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>())

internal fun externSemClose(sem: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSemClose(sem.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externSemOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

internal fun externGetgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSemUnlink(name: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSemUnlink(name.rawAddress.toCPointer<ByteVar>())

internal fun externDaemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternDaemon(nochdir, noclose)

internal fun externSigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSigtimedwait(set.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), timeout.rawAddress.toCPointer<ByteVar>())

internal fun externSigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrgid(gid)?.toLong() ?: 0L)

internal fun externGetgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrouplist(user.rawAddress.toCPointer<ByteVar>(), group, groups.rawAddress.toCPointer<ByteVar>(), ngroups.rawAddress.toCPointer<ByteVar>())

internal fun externInitgroups(user: ConstPtr, group: GidT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternInitgroups(user.rawAddress.toCPointer<ByteVar>(), group)

internal fun externPopen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFaccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFaccessat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, flags)

internal fun externErrno(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternErrno()?.toLong() ?: 0L)

internal fun externInotifyRmWatch(fd: CInt, wd: UInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyRmWatch(fd, wd)

internal fun externInotifyInit(): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyInit()

internal fun externInotifyInit1(flags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyInit1(flags)

internal fun externInotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyAddWatch(fd, path.rawAddress.toCPointer<ByteVar>(), mask)

internal fun externRegcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternRegcomp(preg.rawAddress.toCPointer<ByteVar>(), pattern.rawAddress.toCPointer<ByteVar>(), cflags)

internal fun externRegexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternRegexec(preg.rawAddress.toCPointer<ByteVar>(), input.rawAddress.toCPointer<ByteVar>(), nmatch, pmatch.rawAddress.toCPointer<ByteVar>(), eflags)

internal fun externRegerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternRegerror(errcode, preg.rawAddress.toCPointer<ByteVar>(), errbuf.rawAddress.toCPointer<ByteVar>(), errbufSize)

internal fun externRegfree(preg: MutPtr) {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternRegfree(preg.rawAddress.toCPointer<ByteVar>())
}

internal fun externAndroidSetAbortMessage(msg: ConstPtr) {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternAndroidSetAbortMessage(msg.rawAddress.toCPointer<ByteVar>())
}

internal fun externGettid(): PidT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGettid()

internal fun externTgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternTgkill(tgid, tid, sig)

internal fun externGetauxval(type: CUlong): CUlong =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetauxval(type)

internal fun externGetrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrandom(buf.rawAddress.toCPointer<ByteVar>(), buflen, flags)

internal fun externGetentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externSystemPropertySet(name: ConstPtr, value: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertySet(name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externSystemPropertyGet(name: ConstPtr, value: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyGet(name.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externSystemPropertyFind(name: ConstPtr): ConstPtr =
    ConstPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyFind(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSystemPropertyFindNth(n: CUint): ConstPtr =
    ConstPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyFindNth(n)?.toLong() ?: 0L)

internal fun externSystemPropertyForeach(callback: SystemPropertyForeachCallbackCallback, cookie: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyForeach(0L.toCPointer<ByteVar>(), cookie.rawAddress.toCPointer<ByteVar>())

internal fun externDlIteratePhdr(callback: DlIteratePhdrCallbackCallback?, data: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternDlIteratePhdr(0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())

internal fun externArc4random(): UInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4random()

internal fun externArc4randomUniform(upperBound: UInt): UInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4randomUniform(upperBound)

internal fun externArc4randomBuf(buf: MutPtr, n: SizeT) {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4randomBuf(buf.rawAddress.toCPointer<ByteVar>(), n)
}

internal fun externReallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternReallocarray(ptr.rawAddress.toCPointer<ByteVar>(), nmemb, size)?.toLong() ?: 0L)

internal fun externDirname(path: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternDirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externBasename(path: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternGetoptLong(argc, argv.rawAddress.toCPointer<ByteVar>(), optstring.rawAddress.toCPointer<ByteVar>(), longopts.rawAddress.toCPointer<ByteVar>(), longindex.rawAddress.toCPointer<ByteVar>())

internal fun externSync() {
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSync()
}

internal fun externSyncfs(fd: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternSyncfs(fd)

internal fun externMemmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternMemmem(haystack.rawAddress.toCPointer<ByteVar>(), haystacklen, needle.rawAddress.toCPointer<ByteVar>(), needlelen)?.toLong() ?: 0L)

internal fun externFreadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFreadUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFwriteUnlocked(buf: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFwriteUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFflushUnlocked(stream: MutPtr): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternFflushUnlocked(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFgetsUnlocked(buf: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidAndroidNativeMainExternFgetsUnlocked(buf.rawAddress.toCPointer<ByteVar>(), size, stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externKlogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternKlogctl(syslogType, bufp.rawAddress.toCPointer<ByteVar>(), len)

internal fun externMemfdCreate(name: ConstPtr, flags: CUint): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternMemfdCreate(name.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRenameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    libcUnixLinuxlikeAndroidAndroidNativeMainExternRenameat2(olddirfd, oldpath.rawAddress.toCPointer<ByteVar>(), newdirfd, newpath.rawAddress.toCPointer<ByteVar>(), flags)
