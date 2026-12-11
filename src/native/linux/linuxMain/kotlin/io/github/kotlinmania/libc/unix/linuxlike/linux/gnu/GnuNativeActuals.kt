@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.MqdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternAdjtimex
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternAsctimeR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktrace
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktraceSymbols
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktraceSymbolsFd
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternClockAdjtime
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternCloseRange
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternCtermid
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternCtimeR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternDirname
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternDladdr1
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternDlinfo
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternDlmopen
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternDlvsym
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternEaccess
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternEndutxent
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternEpollPwait2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternEuidaccess
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternExecveat
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternExplicitBzero
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternFanotifyMark
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetgrentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetpwentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetspentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetauxval
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetentropy
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetgrentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetmntentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpriority
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpt
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpwentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrandom
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetspentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxent
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxid
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxline
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGlob64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGlobfree64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuBasename
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuGetLibcRelease
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuGetLibcVersion
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocInfo
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocStats
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocTrim
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocUsableSize
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMallopt
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMemfdCreate
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMempcpy
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMlock2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternMqNotify
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternNtpAdjtime
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternNtpGettime
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixBasename
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddchdirNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddclosefromNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddfchdirNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddtcsetpgrpNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPreadv2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPreadv64v2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPrlimit
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadAttrGetaffinityNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadAttrSetaffinityNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadRwlockattrGetkindNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadRwlockattrSetkindNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadTimedjoinNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadTryjoinNp
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPtrace
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPutgrent
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPutpwent
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPututxline
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPwritev2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternPwritev64v2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternQsortR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternReallocarray
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternRecvmmsg
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternRenameat2
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSendmmsg
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSethostid
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSetpriority
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSetutxent
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternSgetspentR
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternTgkill
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternUtmpname
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.cinterop.libcUnixLinuxlikeLinuxGnuLinuxMainExternUtmpxname
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externFgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetspentR(fp.rawAddress.toCPointer<ByteVar>(), spbuf.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, spbufp.rawAddress.toCPointer<ByteVar>())

internal fun externSgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSgetspentR(s.rawAddress.toCPointer<ByteVar>(), spbuf.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, spbufp.rawAddress.toCPointer<ByteVar>())

internal fun externGetspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetspentR(spbuf.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, spbufp.rawAddress.toCPointer<ByteVar>())

internal fun externQsortR(base: MutPtr, num: SizeT, size: SizeT, compar: QsortRComparCallback?, arg: MutPtr) {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternQsortR(base.rawAddress.toCPointer<ByteVar>(), num, size, 0L.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>())
}

internal fun externSendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSendmmsg(sockfd, msgvec.rawAddress.toCPointer<ByteVar>(), vlen, flags)

internal fun externRecvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternRecvmmsg(sockfd, msgvec.rawAddress.toCPointer<ByteVar>(), vlen, flags, timeout.rawAddress.toCPointer<ByteVar>())

internal fun externGetrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrlimit64(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externSetrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSetrlimit64(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externGetrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrlimit(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externSetrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSetrlimit(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externPrlimit(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPrlimit(pid, resource, newLimit.rawAddress.toCPointer<ByteVar>(), oldLimit.rawAddress.toCPointer<ByteVar>())

internal fun externPrlimit64(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPrlimit64(pid, resource, newLimit.rawAddress.toCPointer<ByteVar>(), oldLimit.rawAddress.toCPointer<ByteVar>())

internal fun externUtmpname(file: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternUtmpname(file.rawAddress.toCPointer<ByteVar>())

internal fun externUtmpxname(file: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternUtmpxname(file.rawAddress.toCPointer<ByteVar>())

internal fun externGetutxent(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxent()?.toLong() ?: 0L)

internal fun externGetutxid(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxid(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGetutxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPututxline(ut: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternPututxline(ut.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externSetutxent() {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSetutxent()
}

internal fun externEndutxent() {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternEndutxent()
}

internal fun externGetpt(): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpt()

internal fun externMallopt(param: CInt, value: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMallopt(param, value)

internal fun externGettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>())

internal fun externGetentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externGetrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrandom(buf.rawAddress.toCPointer<ByteVar>(), buflen, flags)

internal fun externGetauxval(type: CUlong): CUlong =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetauxval(type)

internal fun externAdjtimex(buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternAdjtimex(buf.rawAddress.toCPointer<ByteVar>())

internal fun externNtpAdjtime(buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternNtpAdjtime(buf.rawAddress.toCPointer<ByteVar>())

internal fun externNtpGettime(buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternNtpGettime(buf.rawAddress.toCPointer<ByteVar>())

internal fun externClockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternClockAdjtime(clkId, buf.rawAddress.toCPointer<ByteVar>())

internal fun externFanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternFanotifyMark(fd, flags, mask, dirfd, path.rawAddress.toCPointer<ByteVar>())

internal fun externPreadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPreadv2(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset, flags)

internal fun externPwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPwritev2(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset, flags)

internal fun externPreadv64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPreadv64v2(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset, flags)

internal fun externPwritev64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPwritev64v2(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset, flags)

internal fun externRenameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternRenameat2(olddirfd, oldpath.rawAddress.toCPointer<ByteVar>(), newdirfd, newpath.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externExplicitBzero(s: MutPtr, len: SizeT) {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternExplicitBzero(s.rawAddress.toCPointer<ByteVar>(), len)
}

internal fun externReallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternReallocarray(ptr.rawAddress.toCPointer<ByteVar>(), nmemb, size)?.toLong() ?: 0L)

internal fun externCtermid(s: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternCtermid(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externBacktrace(buf: MutPtr, sz: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktrace(buf.rawAddress.toCPointer<ByteVar>(), sz)

internal fun externBacktraceSymbols(buffer: ConstPtr, len: CInt): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktraceSymbols(buffer.rawAddress.toCPointer<ByteVar>(), len)?.toLong() ?: 0L)

internal fun externBacktraceSymbolsFd(buffer: ConstPtr, len: CInt, fd: CInt) {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktraceSymbolsFd(buffer.rawAddress.toCPointer<ByteVar>(), len, fd)
}

internal fun externGlob64(pattern: ConstPtr, flags: CInt, errfunc: Glob64ErrfuncCallback?, pglob: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGlob64(pattern.rawAddress.toCPointer<ByteVar>(), flags, 0L.toCPointer<ByteVar>(), pglob.rawAddress.toCPointer<ByteVar>())

internal fun externGlobfree64(pglob: MutPtr) {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGlobfree64(pglob.rawAddress.toCPointer<ByteVar>())
}

internal fun externPtrace(request: CUint, vararg variadicArgs: Long): CLong =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPtrace(request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externPthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadAttrGetaffinityNp(attr.rawAddress.toCPointer<ByteVar>(), cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadAttrSetaffinityNp(attr.rawAddress.toCPointer<ByteVar>(), cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externGetpriority(which: PriorityWhichT, who: IdT): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpriority(which, who)

internal fun externSetpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSetpriority(which, who, prio)

internal fun externPthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadRwlockattrGetkindNp(attr.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadRwlockattrSetkindNp(attr.rawAddress.toCPointer<ByteVar>(), value)

internal fun externPthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externPthreadSigqueue")

internal fun externPthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadTryjoinNp(thread, retval.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadTimedjoinNp(thread, retval.rawAddress.toCPointer<ByteVar>(), abstime.rawAddress.toCPointer<ByteVar>())

internal fun externMallinfo(): Mallinfo =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externMallinfo")

internal fun externMallinfo2(): Mallinfo2 =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externMallinfo2")

internal fun externMallocStats() {
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocStats()
}

internal fun externMallocInfo(options: CInt, stream: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocInfo(options, stream.rawAddress.toCPointer<ByteVar>())

internal fun externMallocUsableSize(ptr: MutPtr): SizeT =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocUsableSize(ptr.rawAddress.toCPointer<ByteVar>())

internal fun externGetpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpwentR(pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externGetgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternGetgrentR(grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externFgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetpwentR(stream.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externFgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetgrentR(stream.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externPutpwent(p: ConstPtr, stream: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPutpwent(p.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>())

internal fun externPutgrent(grp: ConstPtr, stream: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPutgrent(grp.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>())

internal fun externSethostid(hostid: CLong): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternSethostid(hostid)

internal fun externMemfdCreate(name: ConstPtr, flags: CUint): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMemfdCreate(name.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externMlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMlock2(addr.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externEuidaccess(pathname: ConstPtr, mode: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternEuidaccess(pathname.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externEaccess(pathname: ConstPtr, mode: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternEaccess(pathname.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externAsctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternAsctimeR(tm.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externCtimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternCtimeR(timep.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externDirname(path: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternDirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPosixBasename(path: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externGnuBasename(path: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuBasename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externDlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternDlmopen(lmid, filename.rawAddress.toCPointer<ByteVar>(), flag)?.toLong() ?: 0L)

internal fun externDlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternDlinfo(handle.rawAddress.toCPointer<ByteVar>(), request, info.rawAddress.toCPointer<ByteVar>())

internal fun externDladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternDladdr1(addr.rawAddress.toCPointer<ByteVar>(), info.rawAddress.toCPointer<ByteVar>(), extraInfo.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externDlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternDlvsym(handle.rawAddress.toCPointer<ByteVar>(), symbol.rawAddress.toCPointer<ByteVar>(), version.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMallocTrim(pad: SizeT): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocTrim(pad)

internal fun externGnuGetLibcRelease(): ConstPtr =
    ConstPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuGetLibcRelease()?.toLong() ?: 0L)

internal fun externGnuGetLibcVersion(): ConstPtr =
    ConstPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuGetLibcVersion()?.toLong() ?: 0L)

internal fun externPosixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toCPointer<ByteVar>(), path.rawAddress.toCPointer<ByteVar>())

internal fun externPosixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toCPointer<ByteVar>(), fd)

internal fun externPosixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddclosefromNp(actions.rawAddress.toCPointer<ByteVar>(), from)

internal fun externPosixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddtcsetpgrpNp(actions.rawAddress.toCPointer<ByteVar>(), tcfd)

internal fun externGetmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternGetmntentR(stream.rawAddress.toCPointer<ByteVar>(), mntbuf.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen)?.toLong() ?: 0L)

internal fun externExecveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternExecveat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externCloseRange(first: CUint, last: CUint, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternCloseRange(first, last, flags)

internal fun externMqNotify(mqdes: MqdT, sevp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternMqNotify(mqdes, sevp.rawAddress.toCPointer<ByteVar>())

internal fun externEpollPwait2(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternEpollPwait2(epfd, events.rawAddress.toCPointer<ByteVar>(), maxevents, timeout.rawAddress.toCPointer<ByteVar>(), sigmask.rawAddress.toCPointer<ByteVar>())

internal fun externMempcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxGnuLinuxMainExternMempcpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externTgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    libcUnixLinuxlikeLinuxGnuLinuxMainExternTgkill(tgid, tid, sig)
