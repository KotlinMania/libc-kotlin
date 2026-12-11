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
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternAcct
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternBind
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternBrk
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternClearenv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternClockGetcpuclockid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternClockGetres
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternClockGettime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternClockSettime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternCreat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternDirfd
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternDuplocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternExecvpe
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFdatasync
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFexecve
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternForkpty
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFreeifaddrs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFreelocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFstat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFstatat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFstatfs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFstatfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFstatvfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFtruncate64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternFutimens
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetdomainname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetifaddrs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetitimer
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetpwnamR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetpwuidR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetresgid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternGetresuid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternIfFreenameindex
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternIfNameindex
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternIoctl
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternLibcCurrentSigrtmax
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternLibcCurrentSigrtmin
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternLoginTty
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternLseek64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternLstat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMemalign
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMemrchr
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMincore
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMknodat
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMkostemp
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMkostemps
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternMmap64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternNewlocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternOpen64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternOpenat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternOpenpty
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPipe2
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPosixFadvise
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPosixFadvise64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPread64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPreadv64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPtsnameR
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPwrite64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternPwritev64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternReaddir64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternReaddir64R
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternReadv
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternRecvmsg
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSbrk
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSemDestroy
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSemInit
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSendmsg
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSetdomainname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSetgroups
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSetitimer
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSetresgid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternSetresuid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStat64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStatfs
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStatfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStatvfs64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStatx
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStrchrnul
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStrftime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStrftimeL
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternStrptime
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternTruncate64
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternUname
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternUselocale
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternUtimensat
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternVfork
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternWait4
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternWaitid
import io.github.kotlinmania.libc.unix.linuxlike.cinterop.libcUnixLinuxlikeLinuxMainExternWritev
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externIoctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeLinuxMainExternIoctl(fd, request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externLibcCurrentSigrtmax(): CInt =
    libcUnixLinuxlikeLinuxMainExternLibcCurrentSigrtmax()

internal fun externLibcCurrentSigrtmin(): CInt =
    libcUnixLinuxlikeLinuxMainExternLibcCurrentSigrtmin()

internal fun externSemDestroy(sem: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternSemDestroy(sem.rawAddress.toCPointer<ByteVar>())

internal fun externSemInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixLinuxlikeLinuxMainExternSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared, value)

internal fun externFdatasync(fd: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternFdatasync(fd)

internal fun externMincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternMincore(addr.rawAddress.toCPointer<ByteVar>(), len, vec.rawAddress.toCPointer<ByteVar>())

internal fun externClockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternClockGetres(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternClockGettime(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternClockSettime(clkId, tp.rawAddress.toCPointer<ByteVar>())

internal fun externClockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternClockGetcpuclockid(pid, clkId.rawAddress.toCPointer<ByteVar>())

internal fun externGetitimer(which: CInt, currValue: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternGetitimer(which, currValue.rawAddress.toCPointer<ByteVar>())

internal fun externSetitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternSetitimer(which, newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>())

internal fun externDirfd(dirp: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternDirfd(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externMemalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternMemalign(align, size)?.toLong() ?: 0L)

internal fun externSetgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternSetgroups(ngroups, ptr.rawAddress.toCPointer<ByteVar>())

internal fun externPipe2(fds: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternPipe2(fds.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externStatfs(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternStatfs(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatfs(fd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternFstatfs(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externMemrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternMemrchr(cx.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externPosixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternPosixFadvise(fd, offset, len, advise)

internal fun externFutimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternFutimens(fd, times.rawAddress.toCPointer<ByteVar>())

internal fun externUtimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternUtimensat(dirfd, path.rawAddress.toCPointer<ByteVar>(), times.rawAddress.toCPointer<ByteVar>(), flag)

internal fun externDuplocale(base: LocaleT): LocaleT =
    MutPtr(libcUnixLinuxlikeLinuxMainExternDuplocale(base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFreelocale(loc: LocaleT) {
    libcUnixLinuxlikeLinuxMainExternFreelocale(loc.rawAddress.toCPointer<ByteVar>())
}

internal fun externNewlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(libcUnixLinuxlikeLinuxMainExternNewlocale(mask, locale.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externUselocale(loc: LocaleT): LocaleT =
    MutPtr(libcUnixLinuxlikeLinuxMainExternUselocale(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    libcUnixLinuxlikeLinuxMainExternMknodat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, dev)

internal fun externPtsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixLinuxlikeLinuxMainExternPtsnameR(fd, buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externClearenv(): CInt =
    libcUnixLinuxlikeLinuxMainExternClearenv()

internal fun externWaitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternWaitid(idtype, id, infop.rawAddress.toCPointer<ByteVar>(), options)

internal fun externGetresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternGetresuid(ruid.rawAddress.toCPointer<ByteVar>(), euid.rawAddress.toCPointer<ByteVar>(), suid.rawAddress.toCPointer<ByteVar>())

internal fun externGetresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternGetresgid(rgid.rawAddress.toCPointer<ByteVar>(), egid.rawAddress.toCPointer<ByteVar>(), sgid.rawAddress.toCPointer<ByteVar>())

internal fun externAcct(filename: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternAcct(filename.rawAddress.toCPointer<ByteVar>())

internal fun externBrk(addr: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternBrk(addr.rawAddress.toCPointer<ByteVar>())

internal fun externSbrk(increment: IntptrT): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternSbrk(increment)?.toLong() ?: 0L)

internal fun externVfork(): PidT =
    libcUnixLinuxlikeLinuxMainExternVfork()

internal fun externSetresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    libcUnixLinuxlikeLinuxMainExternSetresgid(rgid, egid, sgid)

internal fun externSetresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    libcUnixLinuxlikeLinuxMainExternSetresuid(ruid, euid, suid)

internal fun externWait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    libcUnixLinuxlikeLinuxMainExternWait4(pid, status.rawAddress.toCPointer<ByteVar>(), options, rusage.rawAddress.toCPointer<ByteVar>())

internal fun externLoginTty(fd: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternLoginTty(fd)

internal fun externExecvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternExecvpe(file.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externFexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternFexecve(fd, argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externGetifaddrs(ifap: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternGetifaddrs(ifap.rawAddress.toCPointer<ByteVar>())

internal fun externFreeifaddrs(ifa: MutPtr) {
    libcUnixLinuxlikeLinuxMainExternFreeifaddrs(ifa.rawAddress.toCPointer<ByteVar>())
}

internal fun externBind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    libcUnixLinuxlikeLinuxMainExternBind(socket, address.rawAddress.toCPointer<ByteVar>(), addressLen)

internal fun externWritev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixLinuxlikeLinuxMainExternWritev(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt)

internal fun externReadv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixLinuxlikeLinuxMainExternReadv(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt)

internal fun externSendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    libcUnixLinuxlikeLinuxMainExternSendmsg(fd, msg.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRecvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    libcUnixLinuxlikeLinuxMainExternRecvmsg(fd, msg.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externUname(buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternUname(buf.rawAddress.toCPointer<ByteVar>())

internal fun externStrchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternStrchrnul(s.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

internal fun externStrftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    libcUnixLinuxlikeLinuxMainExternStrftime(s.rawAddress.toCPointer<ByteVar>(), max, format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>())

internal fun externStrftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT =
    libcUnixLinuxlikeLinuxMainExternStrftimeL(s.rawAddress.toCPointer<ByteVar>(), max, format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>(), locale.rawAddress.toCPointer<ByteVar>())

internal fun externStrptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternStrptime(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), tm.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externMkostemp(template: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternMkostemp(template.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externMkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternMkostemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen, flags)

internal fun externGetdomainname(name: MutPtr, len: SizeT): CInt =
    libcUnixLinuxlikeLinuxMainExternGetdomainname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externSetdomainname(name: ConstPtr, len: SizeT): CInt =
    libcUnixLinuxlikeLinuxMainExternSetdomainname(name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externIfNameindex(): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternIfNameindex()?.toLong() ?: 0L)

internal fun externIfFreenameindex(ptr: MutPtr) {
    libcUnixLinuxlikeLinuxMainExternIfFreenameindex(ptr.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externGetpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externFstatfs64(fd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternFstatfs64(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externStatvfs64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternStatvfs64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatvfs64(fd: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternFstatvfs64(fd, buf.rawAddress.toCPointer<ByteVar>())

internal fun externStatfs64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternStatfs64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externCreat64(path: ConstPtr, mode: ModeT): CInt =
    libcUnixLinuxlikeLinuxMainExternCreat64(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externFstat64(fildes: CInt, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternFstat64(fildes, buf.rawAddress.toCPointer<ByteVar>())

internal fun externFstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternFstatat64(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externFtruncate64(fd: CInt, length: Off64T): CInt =
    libcUnixLinuxlikeLinuxMainExternFtruncate64(fd, length)

internal fun externLseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    libcUnixLinuxlikeLinuxMainExternLseek64(fd, offset, whence)

internal fun externLstat64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternLstat64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externMmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternMmap64(addr.rawAddress.toCPointer<ByteVar>(), len, prot, flags, fd, offset)?.toLong() ?: 0L)

internal fun externOpen64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeLinuxMainExternOpen64(path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externOpenat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcUnixLinuxlikeLinuxMainExternOpenat64(fd, path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externPosixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    libcUnixLinuxlikeLinuxMainExternPosixFadvise64(fd, offset, len, advise)

internal fun externPread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    libcUnixLinuxlikeLinuxMainExternPread64(fd, buf.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externPwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    libcUnixLinuxlikeLinuxMainExternPwrite64(fd, buf.rawAddress.toCPointer<ByteVar>(), count, offset)

internal fun externReaddir64(dirp: MutPtr): MutPtr =
    MutPtr(libcUnixLinuxlikeLinuxMainExternReaddir64(dirp.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externReaddir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternReaddir64R(dirp.rawAddress.toCPointer<ByteVar>(), entry.rawAddress.toCPointer<ByteVar>(), result.rawAddress.toCPointer<ByteVar>())

internal fun externStat64(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternStat64(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externTruncate64(path: ConstPtr, length: Off64T): CInt =
    libcUnixLinuxlikeLinuxMainExternTruncate64(path.rawAddress.toCPointer<ByteVar>(), length)

internal fun externPreadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    libcUnixLinuxlikeLinuxMainExternPreadv64(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externPwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    libcUnixLinuxlikeLinuxMainExternPwritev64(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt, offset)

internal fun externForkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    libcUnixLinuxlikeLinuxMainExternForkpty(amaster.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

internal fun externOpenpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternOpenpty(amaster.rawAddress.toCPointer<ByteVar>(), aslave.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

internal fun externStatx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    libcUnixLinuxlikeLinuxMainExternStatx(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), flags, mask, statxbuf.rawAddress.toCPointer<ByteVar>())
