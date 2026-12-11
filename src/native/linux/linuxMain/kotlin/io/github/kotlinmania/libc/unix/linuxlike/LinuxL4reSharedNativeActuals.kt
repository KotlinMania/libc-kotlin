@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAbs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAddmntent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioCancel
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioError
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioFsync
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioRead
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioReturn
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioSuspend
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioWrite
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternCopyFileRange
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDaemon
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDlIteratePhdr
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDrand48
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndgrent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndmntent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndpwent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndspent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternErand48
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternErrnoLocation
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFaccessat
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFreopen64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFseeko64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFsetpos64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFtello64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFutimes
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrgid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrgidR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrnam
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrnamR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetloadavg
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetmntent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetnameinfo
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetoptLong
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetpwent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetspent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetspnam
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGettid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGlob
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGlobfree
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternHasmntopt
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconvClose
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconvOpen
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternInitgroups
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIoperm
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIopl
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternJrand48
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLabs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLioListio
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLrand48
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMadvise
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMemmem
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMount
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMprotect
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMremap
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMsync
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNlLanginfo
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNlLanginfoL
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNrand48
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPopen
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPpoll
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPrctl
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPreadv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternProcessVmReadv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternProcessVmWritev
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPwritev
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRand
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRecvfrom
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegcomp
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegerror
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegexec
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegfree
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetaffinity
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetcpu
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSeekdir
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemClose
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemGetvalue
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemOpen
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemTimedwait
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemUnlink
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetgrent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSethostname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetmntent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetpwent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetspent
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmat
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmctl
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmdt
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmget
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSigsuspend
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSigwait
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSrand
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSrand48
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternStrerrorR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSysinfo
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTelldir
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerCreate
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerDelete
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerGetoverrun
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerGettime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerSettime
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NlItem
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externIopl(level: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIopl(level)

internal fun externIoperm(from: CUlong, num: CUlong, turnOn: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIoperm(from, num, turnOn)

internal fun externAioRead(aiocbp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioRead(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioWrite(aiocbp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioWrite(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioFsync(op: CInt, aiocbp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioFsync(op, aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioError(aiocbp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioError(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioReturn(aiocbp: MutPtr): SsizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioReturn(aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externAioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioSuspend(aiocbList.rawAddress.toCPointer<ByteVar>(), nitems, timeout.rawAddress.toCPointer<ByteVar>())

internal fun externAioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioCancel(fd, aiocbp.rawAddress.toCPointer<ByteVar>())

internal fun externLioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLioListio(mode, aiocbList.rawAddress.toCPointer<ByteVar>(), nitems, sevp.rawAddress.toCPointer<ByteVar>())

internal fun externPwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPwritev(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externPreadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPreadv(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externGetnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen, serv.rawAddress.toCPointer<ByteVar>(), servlen, flags)

internal fun externGetloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetloadavg(loadavg.rawAddress.toCPointer<ByteVar>(), nelem)

internal fun externProcessVmReadv(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Long =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternProcessVmReadv(pid, localIov.rawAddress.toCPointer<ByteVar>(), liovcnt, remoteIov.rawAddress.toCPointer<ByteVar>(), riovcnt, flags)

internal fun externProcessVmWritev(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Long =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternProcessVmWritev(pid, localIov.rawAddress.toCPointer<ByteVar>(), liovcnt, remoteIov.rawAddress.toCPointer<ByteVar>(), riovcnt, flags)

internal fun externFutimes(fd: CInt, times: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFutimes(fd, times.rawAddress.toCPointer<ByteVar>())

internal fun externStrerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternStrerrorR(errnum, buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externAbs(i: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAbs(i)

internal fun externLabs(i: CLong): CLong =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLabs(i)

internal fun externRand(): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRand()

internal fun externSrand(seed: CUint) {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSrand(seed)
}

internal fun externDrand48(): CDouble =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDrand48()

internal fun externErand48(xseed: MutPtr): CDouble =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternErand48(xseed.rawAddress.toCPointer<ByteVar>())

internal fun externLrand48(): CLong =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLrand48()

internal fun externNrand48(xseed: MutPtr): CLong =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNrand48(xseed.rawAddress.toCPointer<ByteVar>())

internal fun externJrand48(xseed: MutPtr): CLong =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternJrand48(xseed.rawAddress.toCPointer<ByteVar>())

internal fun externSrand48(seed: CLong) {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSrand48(seed)
}

internal fun externSetpwent() {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetpwent()
}

internal fun externEndpwent() {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndpwent()
}

internal fun externGetpwent(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetpwent()?.toLong() ?: 0L)

internal fun externSetgrent() {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetgrent()
}

internal fun externEndgrent() {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndgrent()
}

internal fun externGetgrent(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrent()?.toLong() ?: 0L)

internal fun externSetspent() {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetspent()
}

internal fun externEndspent() {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndspent()
}

internal fun externGetspent(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetspent()?.toLong() ?: 0L)

internal fun externGetspnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetspnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externShmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmget(key, size, shmflg)

internal fun externShmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmat(shmid, shmaddr.rawAddress.toCPointer<ByteVar>(), shmflg)?.toLong() ?: 0L)

internal fun externShmdt(shmaddr: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmdt(shmaddr.rawAddress.toCPointer<ByteVar>())

internal fun externShmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmctl(shmid, cmd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externMprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMprotect(addr.rawAddress.toCPointer<ByteVar>(), len, prot)

internal fun externErrnoLocation(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternErrnoLocation()?.toLong() ?: 0L)

internal fun externMremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMremap(addr.rawAddress.toCPointer<ByteVar>(), len, newLen, flags, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

internal fun externGlob(pattern: ConstPtr, flags: CInt, errfunc: GlobErrfuncCallback?, pglob: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGlob(pattern.rawAddress.toCPointer<ByteVar>(), flags, 0L.toCPointer<ByteVar>(), pglob.rawAddress.toCPointer<ByteVar>())

internal fun externGlobfree(pglob: MutPtr) {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGlobfree(pglob.rawAddress.toCPointer<ByteVar>())
}

internal fun externSeekdir(dirp: MutPtr, loc: CLong) {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc)
}

internal fun externTelldir(dirp: MutPtr): CLong =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTelldir(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMadvise(addr.rawAddress.toCPointer<ByteVar>(), len, advice)

internal fun externMsync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMsync(addr.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externRecvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRecvfrom(socket, buf.rawAddress.toCPointer<ByteVar>(), len, flags, addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>())

internal fun externNlLanginfo(item: NlItem): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNlLanginfo(item)?.toLong() ?: 0L)

internal fun externNlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNlLanginfoL(item, locale.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSchedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetaffinity(pid, cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externSchedGetPriorityMax(policy: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetPriorityMax(policy)

internal fun externSettimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSettimeofday(tv.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>())

internal fun externSemTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemTimedwait(sem.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externSemGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemGetvalue(sem.rawAddress.toCPointer<ByteVar>(), sval.rawAddress.toCPointer<ByteVar>())

internal fun externMount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMount(src.rawAddress.toCPointer<ByteVar>(), target.rawAddress.toCPointer<ByteVar>(), fstype.rawAddress.toCPointer<ByteVar>(), flags, data.rawAddress.toCPointer<ByteVar>())

internal fun externPrctl(option: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPrctl(option, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externPpoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPpoll(fds.rawAddress.toCPointer<ByteVar>(), nfds, timeout.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>())

internal fun externSethostname(name: ConstPtr, len: SizeT): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSethostname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externSchedGetPriorityMin(policy: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetPriorityMin(policy)

internal fun externSysinfo(info: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSysinfo(info.rawAddress.toCPointer<ByteVar>())

internal fun externSigsuspend(mask: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSigsuspend(mask.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externSemClose(sem: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemClose(sem.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externInitgroups(user: ConstPtr, group: GidT): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternInitgroups(user.rawAddress.toCPointer<ByteVar>(), group)

internal fun externSemOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

internal fun externGetgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSemUnlink(name: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemUnlink(name.rawAddress.toCPointer<ByteVar>())

internal fun externDaemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDaemon(nochdir, noclose)

internal fun externSigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrgid(gid)?.toLong() ?: 0L)

internal fun externPopen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFaccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFaccessat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, flags)

internal fun externDlIteratePhdr(callback: DlIteratePhdrCallbackCallback?, data: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDlIteratePhdr(0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())

internal fun externSetmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetmntent(filename.rawAddress.toCPointer<ByteVar>(), ty.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetmntent(stream: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetmntent(stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externAddmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAddmntent(stream.rawAddress.toCPointer<ByteVar>(), mnt.rawAddress.toCPointer<ByteVar>())

internal fun externEndmntent(streamp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndmntent(streamp.rawAddress.toCPointer<ByteVar>())

internal fun externHasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternHasmntopt(mnt.rawAddress.toCPointer<ByteVar>(), opt.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externRegcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegcomp(preg.rawAddress.toCPointer<ByteVar>(), pattern.rawAddress.toCPointer<ByteVar>(), cflags)

internal fun externRegexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegexec(preg.rawAddress.toCPointer<ByteVar>(), input.rawAddress.toCPointer<ByteVar>(), nmatch, pmatch.rawAddress.toCPointer<ByteVar>(), eflags)

internal fun externRegerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegerror(errcode, preg.rawAddress.toCPointer<ByteVar>(), errbuf.rawAddress.toCPointer<ByteVar>(), errbufSize)

internal fun externRegfree(preg: MutPtr) {
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegfree(preg.rawAddress.toCPointer<ByteVar>())
}

internal fun externIconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconvOpen(tocode.rawAddress.toCPointer<ByteVar>(), fromcode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externIconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconv(cd.rawAddress.toCPointer<ByteVar>(), inbuf.rawAddress.toCPointer<ByteVar>(), inbytesleft.rawAddress.toCPointer<ByteVar>(), outbuf.rawAddress.toCPointer<ByteVar>(), outbytesleft.rawAddress.toCPointer<ByteVar>())

internal fun externIconvClose(cd: IconvT): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconvClose(cd.rawAddress.toCPointer<ByteVar>())

internal fun externGettid(): PidT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGettid()

internal fun externTimerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerCreate(clockid, sevp.rawAddress.toCPointer<ByteVar>(), timerid.rawAddress.toCPointer<ByteVar>())

internal fun externTimerDelete(timerid: TimerT): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerDelete(timerid.rawAddress.toCPointer<ByteVar>())

internal fun externTimerGetoverrun(timerid: TimerT): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerGetoverrun(timerid.rawAddress.toCPointer<ByteVar>())

internal fun externTimerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerGettime(timerid.rawAddress.toCPointer<ByteVar>(), currValue.rawAddress.toCPointer<ByteVar>())

internal fun externTimerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerSettime(timerid.rawAddress.toCPointer<ByteVar>(), flags, newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>())

internal fun externMemmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMemmem(haystack.rawAddress.toCPointer<ByteVar>(), haystacklen, needle.rawAddress.toCPointer<ByteVar>(), needlelen)?.toLong() ?: 0L)

internal fun externSchedGetcpu(): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetcpu()

internal fun externGetoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetoptLong(argc, argv.rawAddress.toCPointer<ByteVar>(), optstring.rawAddress.toCPointer<ByteVar>(), longopts.rawAddress.toCPointer<ByteVar>(), longindex.rawAddress.toCPointer<ByteVar>())

internal fun externCopyFileRange(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternCopyFileRange(fdIn, offIn.rawAddress.toCPointer<ByteVar>(), fdOut, offOut.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externFreopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFreopen64(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFseeko64(stream.rawAddress.toCPointer<ByteVar>(), offset, whence)

internal fun externFsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFsetpos64(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externFtello64(stream: MutPtr): Off64T =
    libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFtello64(stream.rawAddress.toCPointer<ByteVar>())
