@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.DevT
import io.github.kotlinmania.libc.unix.linuxlike.android.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.android.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.android.OffT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternAcct
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternBind
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternBrk
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternClearenv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternClockGetcpuclockid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternClockGetres
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternClockGettime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternClockSettime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternCreat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternDirfd
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternDuplocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternExecvpe
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFdatasync
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFexecve
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternForkpty
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFreeifaddrs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFreelocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFstat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFstatat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFstatfs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFstatfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFstatvfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFtruncate64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternFutimens
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetdomainname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetifaddrs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetitimer
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetpwnamR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetpwuidR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetresgid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternGetresuid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternIfFreenameindex
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternIfNameindex
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternIoctl
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternLibcCurrentSigrtmax
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternLibcCurrentSigrtmin
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternLoginTty
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternLseek64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternLstat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMemalign
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMemrchr
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMincore
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMknodat
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMkostemp
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMkostemps
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternMmap64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternNewlocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternOpen64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternOpenat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternOpenpty
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPipe2
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPosixFadvise
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPosixFadvise64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPread64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPreadv64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPtsnameR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPwrite64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternPwritev64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternReaddir64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternReaddir64R
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternReadv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternRecvmsg
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSbrk
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSemDestroy
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSemInit
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSendmsg
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSetdomainname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSetgroups
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSetitimer
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSetresgid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternSetresuid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStatfs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStatfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStatvfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStatx
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStrchrnul
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStrftime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStrftimeL
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternStrptime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternTruncate64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternUname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternUselocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternUtimensat
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternVfork
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternWait4
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternWaitid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeAndroidNativeMainExternWritev
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externIoctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternIoctl(fd, request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externLibcCurrentSigrtmax(): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternLibcCurrentSigrtmax()

internal fun externLibcCurrentSigrtmin(): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternLibcCurrentSigrtmin()

internal fun externSemDestroy(sem: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSemDestroy(sem.rawAddress.toCPointer<ByteVar>())

internal fun externSemInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared, value)

internal fun externFdatasync(fd: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFdatasync(fd)

internal fun externMincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternMincore(addr.rawAddress.toCPointer<ByteVar>(), len, vec.rawAddress.toCPointer<ByteVar>())

internal fun externClockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternClockGetres(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternClockGettime(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternClockSettime(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternClockGetcpuclockid(pid, clkId.rawAddress.toCPointer<ByteVar>())

internal fun externGetitimer(which: CInt, currValue: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetitimer(which, currValue.rawAddress.toCPointer<ByteVar>())

internal fun externSetitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSetitimer(which, newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>())

internal fun externDirfd(dirp: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternDirfd(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externMemalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternMemalign(align, size)?.toLong() ?: 0L)

internal fun externSetgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSetgroups(ngroups, ptr.rawAddress.toCPointer<ByteVar>())

internal fun externPipe2(fds: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternPipe2(fds.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externStatfs(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternStatfs(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatfs(fd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFstatfs(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externMemrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternMemrchr(cx.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externPosixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternPosixFadvise(fd, offset, len, advise)

internal fun externFutimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFutimens(fd, times.rawAddress.toCPointer<ByteVar>())

internal fun externUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternUtimensat(dirfd, path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag)

internal fun externDuplocale(base: LocaleT): LocaleT =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternDuplocale(base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFreelocale(loc: LocaleT) {
    libcUnixLinuxlikeAndroidNativeMainExternFreelocale(loc.rawAddress.toCPointer<ByteVar>())
}

internal fun externNewlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternNewlocale(mask, locale.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externUselocale(loc: LocaleT): LocaleT =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternUselocale(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternMknodat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, dev)

internal fun externPtsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternPtsnameR(fd, buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externClearenv(): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternClearenv()

internal fun externWaitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternWaitid(idtype, id, infop.rawAddress.toCPointer<ByteVar>(), options)

internal fun externGetresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetresuid(ruid.rawAddress.toCPointer<ByteVar>(), euid.rawAddress.toCPointer<ByteVar>(), suid.rawAddress.toCPointer<ByteVar>())

internal fun externGetresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetresgid(rgid.rawAddress.toCPointer<ByteVar>(), egid.rawAddress.toCPointer<ByteVar>(), sgid.rawAddress.toCPointer<ByteVar>())

internal fun externAcct(filename: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternAcct(filename.rawAddress.toCPointer<ByteVar>())

internal fun externBrk(addr: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternBrk(addr.rawAddress.toCPointer<ByteVar>())

internal fun externSbrk(increment: IntptrT): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternSbrk(increment)?.toLong() ?: 0L)

internal fun externVfork(): PidT =
    libcUnixLinuxlikeAndroidNativeMainExternVfork()

internal fun externSetresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSetresgid(rgid, egid, sgid)

internal fun externSetresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSetresuid(ruid, euid, suid)

internal fun externWait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    libcUnixLinuxlikeAndroidNativeMainExternWait4(pid, status.rawAddress.toCPointer<ByteVar>(), options, rusage.rawAddress.toCPointer<ByteVar>())

internal fun externLoginTty(fd: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternLoginTty(fd)

internal fun externExecvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternExecvpe(file.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externFexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFexecve(fd, argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externGetifaddrs(ifap: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetifaddrs(ifap.rawAddress.toCPointer<ByteVar>())

internal fun externFreeifaddrs(ifa: MutPtr) {
    libcUnixLinuxlikeAndroidNativeMainExternFreeifaddrs(ifa.rawAddress.toCPointer<ByteVar>())
}

internal fun externBind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternBind(socket, address.rawAddress.toCPointer<ByteVar>(), addressLen)

internal fun externWritev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternWritev(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt)

internal fun externReadv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternReadv(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt)

internal fun externSendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternSendmsg(fd, msg.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRecvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternRecvmsg(fd, msg.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externUname(buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternUname(buf.rawAddress.toCPointer<ByteVar>())

internal fun externStrchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternStrchrnul(s.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

internal fun externStrftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    libcUnixLinuxlikeAndroidNativeMainExternStrftime(s.rawAddress.toCPointer<ByteVar>(), max, format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>())

internal fun externStrftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT =
    libcUnixLinuxlikeAndroidNativeMainExternStrftimeL(s.rawAddress.toCPointer<ByteVar>(), max, format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>(), locale.rawAddress.toCPointer<ByteVar>())

internal fun externStrptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternStrptime(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMkostemp(template: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternMkostemp(template.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externMkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternMkostemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen, flags)

internal fun externGetdomainname(name: MutPtr, len: SizeT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetdomainname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externSetdomainname(name: ConstPtr, len: SizeT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternSetdomainname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externIfNameindex(): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternIfNameindex()?.toLong() ?: 0L)

internal fun externIfFreenameindex(ptr: MutPtr) {
    libcUnixLinuxlikeAndroidNativeMainExternIfFreenameindex(ptr.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externGetpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externFstatfs64(fd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFstatfs64(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externStatvfs64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternStatvfs64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatvfs64(fd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFstatvfs64(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externStatfs64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternStatfs64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externCreat64(path: ConstPtr, mode: ModeT): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternCreat64(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externFstat64(fildes: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFstat64(fildes, buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFstatat64(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFtruncate64(fd: CInt, length: Off64T): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternFtruncate64(fd, length)

internal fun externLseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    libcUnixLinuxlikeAndroidNativeMainExternLseek64(fd, offset, whence)

internal fun externLstat64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternLstat64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externMmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternMmap64(addr.rawAddress.toCPointer<ByteVar>(), len, prot, flags, fd, offset)?.toLong() ?: 0L)

internal fun externOpen64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternOpen64(path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externOpenat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternOpenat64(fd, path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externPosixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternPosixFadvise64(fd, offset, len, advise)

internal fun externPread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternPread64(fd, buf.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externPwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternPwrite64(fd, buf.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externReaddir64(dirp: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeAndroidNativeMainExternReaddir64(dirp.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externReaddir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternReaddir64R(dirp.rawAddress.toCPointer<ByteVar>(), entry.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())

internal fun externStat64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternStat64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externTruncate64(path: ConstPtr, length: Off64T): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternTruncate64(path.rawAddress.toCPointer<ByteVar>(), length)

internal fun externPreadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternPreadv64(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externPwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    libcUnixLinuxlikeAndroidNativeMainExternPwritev64(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externForkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    libcUnixLinuxlikeAndroidNativeMainExternForkpty(amaster.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

internal fun externOpenpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternOpenpty(amaster.rawAddress.toCPointer<ByteVar>(), aslave.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

internal fun externStatx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    libcUnixLinuxlikeAndroidNativeMainExternStatx(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), flags, mask, statxbuf.rawAddress.toCPointer<ByteVar>())
