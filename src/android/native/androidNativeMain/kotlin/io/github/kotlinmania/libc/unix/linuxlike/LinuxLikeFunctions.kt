package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.Cmsghdr
import io.github.kotlinmania.libc.new.bioniclibc.sys.socket.Msghdr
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
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.sizeOfVal
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset

// intentionally not public, only used for fdSet
// https://github.com/search?q=repo%3Atorvalds%2Flinux+%22%23define+_IOC_NONE%22&type=code
// LFS64 extensions
//
// * musl and Emscripten has 64-bit versions only so aliases the LFS64 symbols to the standard ones
// * ulibc doesn't have preadv64/pwritev64
// The statx syscall, available on some libcs.
// adapted from https://github.com/torvalds/linux/blob/8a696a29c6905594e4abf78eaafcb62165ac61f1/rust/kernel/ioctl.rs

/**
 * Build an ioctl number, analogous to the C macro of the same name.
 */
internal fun ioc(dir: UInt, ty: UInt, nr: UInt, size: Int): Ioctl {
    check(dir <= IOC_DIRMASK)
    check(ty <= IOC_TYPEMASK)
    check(nr <= IOC_NRMASK)
    check(size <= (IOC_SIZEMASK.toInt()))
    return ((dir shl IOC_DIRSHIFT.toInt()) or (ty shl IOC_TYPESHIFT.toInt()) or (nr shl IOC_NRSHIFT.toInt()) or ((size.toUInt()) shl IOC_SIZESHIFT.toInt())).toInt()
}

/**
 * Build an ioctl number for an argumentless ioctl.
 */
public fun io(ty: UInt, nr: UInt): Ioctl = ioc(IOC_NONE, ty, nr, 0)

/**
 * Build an ioctl number for an read-only ioctl.
 */
public fun <T> ior(ty: UInt, nr: UInt, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): Ioctl = ioc(IOC_READ, ty, nr, sizeOf<T>(typeLayoutT = typeLayoutT))

/**
 * Build an ioctl number for an write-only ioctl.
 */
public fun <T> iow(ty: UInt, nr: UInt, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): Ioctl = ioc(IOC_WRITE, ty, nr, sizeOf<T>(typeLayoutT = typeLayoutT))

/**
 * Build an ioctl number for a read-write ioctl.
 */
public fun <T> iowr(ty: UInt, nr: UInt, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): Ioctl = ioc(IOC_READ or IOC_WRITE, ty, nr, sizeOf<T>(typeLayoutT = typeLayoutT))

public fun ioctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt = externIoctl(fd, request, *variadicArgs)

internal fun cmsgAlign(len: Int): Int = (len + sizeOf<Int>(typeLayoutT = PrimitiveLayouts.USIZE32) - 1) and (sizeOf<Int>(typeLayoutT = PrimitiveLayouts.USIZE32) - 1).inv()

public fun cmsgFirsthdr(mhdr: ConstPtr): MutPtr =
    if (((UnresolvedTypeLayout<Msghdr>()).readNative((mhdr).rawAddress).msgControllen).toInt() >= sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>())) {
        ((UnresolvedTypeLayout<Msghdr>()).readNative((mhdr).rawAddress).msgControl).cast()
    } else {
        MutPtr(0L)
    }

public fun cmsgData(cmsg: ConstPtr): MutPtr = (cmsg.offset(1, UnresolvedTypeLayout<Cmsghdr>())).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

public fun cmsgSpace(length: CUint): CUint = (cmsgAlign(length.toInt()) + cmsgAlign(sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>()))).toUInt()

public fun cmsgLen(length: CUint): CUint = cmsgAlign(sizeOf<Cmsghdr>(typeLayoutT = UnresolvedTypeLayout<Cmsghdr>())).toUInt() + length

public fun fdClr(fd: CInt, set: MutPtr) {
    val fd1 = fd
    val size = sizeOfVal((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[0]) * 8
    (set).let { targetPtr -> val targetLayout = FdSet.typeLayout(); val currentValue = targetLayout.readNative(targetPtr.rawAddress); currentValue.fdsBits[fd1 / size] = currentValue.fdsBits[fd1 / size] and ((1uL shl (fd1 % size)).inv()); targetLayout.writeNative(targetPtr.rawAddress, currentValue) }
    return
}

public fun fdIsset(fd: CInt, set: ConstPtr): Boolean {
    val fd1 = fd
    val size = sizeOfVal((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[0]) * 8
    return ((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[fd1 / size] and (1uL shl (fd1 % size))) != 0uL
}

public fun fdSet(fd: CInt, set: MutPtr) {
    val fd1 = fd
    val size = sizeOfVal((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits[0]) * 8
    (set).let { targetPtr -> val targetLayout = FdSet.typeLayout(); val currentValue = targetLayout.readNative(targetPtr.rawAddress); currentValue.fdsBits[fd1 / size] = currentValue.fdsBits[fd1 / size] or (1uL shl (fd1 % size)); targetLayout.writeNative(targetPtr.rawAddress, currentValue) }
    return
}

public fun fdZero(set: MutPtr) {
    for (idx in ((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits).indices) {
        ((FdSet.typeLayout()).readNative((set).rawAddress).fdsBits)[idx] = 0uL
    }
}

public fun sigrtmax(): CInt = libcCurrentSigrtmax()

public fun sigrtmin(): CInt = libcCurrentSigrtmin()

public fun wifstopped(status: CInt): Boolean = (status and 0xff) == 0x7f

public fun wstopsig(status: CInt): CInt = (status shr 8) and 0xff

public fun wifcontinued(status: CInt): Boolean = status == 0xffff

public fun wifsignaled(status: CInt): Boolean = ((status and 0x7f) + 1).toByte() >= 2.toByte()

public fun wtermsig(status: CInt): CInt = status and 0x7f

public fun wifexited(status: CInt): Boolean = (status and 0x7f) == 0

public fun wexitstatus(status: CInt): CInt = (status shr 8) and 0xff

public fun wcoredump(status: CInt): Boolean = (status and 0x80) != 0

public fun wExitcode(ret: CInt, sig: CInt): CInt = (ret shl 8) or sig

public fun wStopcode(sig: CInt): CInt = (sig shl 8) or 0x7f

public fun qcmd(cmd: CInt, type: CInt): CInt = (cmd shl 8) or (type and 0x00ff)

public fun ipoptCopied(o: UByte): UByte = o and IPOPT_COPY

public fun ipoptClass(o: UByte): UByte = o and IPOPT_CLASS_MASK

public fun ipoptNumber(o: UByte): UByte = o and IPOPT_NUMBER_MASK

public fun iptosEcn(x: UByte): UByte = x and IPTOS_ECN_MASK

public fun kernelVersion(a: UInt, b: UInt, c: UInt): UInt =
    ((a shl 16) + (b shl 8)) +
        if (c > 255u) {
            255u
        } else {
            c
        }

public fun libcCurrentSigrtmax(): CInt = externLibcCurrentSigrtmax()

public fun libcCurrentSigrtmin(): CInt = externLibcCurrentSigrtmin()

public fun semDestroy(sem: MutPtr): CInt = externSemDestroy(sem)

public fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt = externSemInit(sem, pshared, value)

public fun fdatasync(fd: CInt): CInt = externFdatasync(fd)

public fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt = externMincore(addr, len, vec)

public fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt = externClockGetres(clkId, tp)

public fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt = externClockGettime(clkId, tp)

public fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt = externClockSettime(clkId, tp)

public fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt = externClockGetcpuclockid(pid, clkId)

public fun getitimer(which: CInt, currValue: MutPtr): CInt = externGetitimer(which, currValue)

public fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt = externSetitimer(which, newValue, oldValue)

public fun dirfd(dirp: MutPtr): CInt = externDirfd(dirp)

public fun memalign(align: SizeT, size: SizeT): MutPtr = externMemalign(align, size)

public fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt = externSetgroups(ngroups, ptr)

public fun pipe2(fds: MutPtr, flags: CInt): CInt = externPipe2(fds, flags)

public fun statfs(path: ConstPtr, buf: MutPtr): CInt = externStatfs(path, buf)

public fun fstatfs(fd: CInt, buf: MutPtr): CInt = externFstatfs(fd, buf)

public fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr = externMemrchr(cx, c, n)

public fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt = externPosixFadvise(fd, offset, len, advise)

public fun futimens(fd: CInt, times: ConstPtr): CInt = externFutimens(fd, times)

public fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt = externUtimensat(dirfd, path, times, flag)

public fun duplocale(base: LocaleT): LocaleT = externDuplocale(base)

public fun freelocale(loc: LocaleT) = externFreelocale(loc)

public fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT = externNewlocale(mask, locale, base)

public fun uselocale(loc: LocaleT): LocaleT = externUselocale(loc)

public fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt = externMknodat(dirfd, pathname, mode, dev)

public fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt = externPtsnameR(fd, buf, buflen)

public fun clearenv(): CInt = externClearenv()

public fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt = externWaitid(idtype, id, infop, options)

public fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt = externGetresuid(ruid, euid, suid)

public fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt = externGetresgid(rgid, egid, sgid)

public fun acct(filename: ConstPtr): CInt = externAcct(filename)

public fun brk(addr: MutPtr): CInt = externBrk(addr)

public fun sbrk(increment: IntptrT): MutPtr = externSbrk(increment)

public fun vfork(): PidT = externVfork()

public fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt = externSetresgid(rgid, egid, sgid)

public fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt = externSetresuid(ruid, euid, suid)

public fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT = externWait4(pid, status, options, rusage)

public fun loginTty(fd: CInt): CInt = externLoginTty(fd)

// DIFF(main): changed to `* const *` in e77f551de9
public fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externExecvpe(file, argv, envp)

public fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt = externFexecve(fd, argv, envp)

public fun getifaddrs(ifap: MutPtr): CInt = externGetifaddrs(ifap)

public fun freeifaddrs(ifa: MutPtr) = externFreeifaddrs(ifa)

public fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt = externBind(socket, address, addressLen)

public fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT = externWritev(fd, iov, iovcnt)

public fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT = externReadv(fd, iov, iovcnt)

public fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT = externSendmsg(fd, msg, flags)

public fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT = externRecvmsg(fd, msg, flags)

public fun uname(buf: MutPtr): CInt = externUname(buf)

public fun strchrnul(s: ConstPtr, c: CInt): MutPtr = externStrchrnul(s, c)

public fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT = externStrftime(s, max, format, tm)

public fun strftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT = externStrftimeL(s, max, format, tm, locale)

public fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr = externStrptime(s, format, tm)

public fun mkostemp(template: MutPtr, flags: CInt): CInt = externMkostemp(template, flags)

public fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt = externMkostemps(template, suffixlen, flags)

public fun getdomainname(name: MutPtr, len: SizeT): CInt = externGetdomainname(name, len)

public fun setdomainname(name: ConstPtr, len: SizeT): CInt = externSetdomainname(name, len)

public fun ifNameindex(): MutPtr = externIfNameindex()

public fun ifFreenameindex(ptr: MutPtr) = externIfFreenameindex(ptr)

public fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetpwnamR(name, pwd, buf, buflen, result)

public fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt = externGetpwuidR(uid, pwd, buf, buflen, result)

public fun fstatfs64(fd: CInt, buf: MutPtr): CInt = externFstatfs64(fd, buf)

public fun statvfs64(path: ConstPtr, buf: MutPtr): CInt = externStatvfs64(path, buf)

public fun fstatvfs64(fd: CInt, buf: MutPtr): CInt = externFstatvfs64(fd, buf)

public fun statfs64(path: ConstPtr, buf: MutPtr): CInt = externStatfs64(path, buf)

public fun creat64(path: ConstPtr, mode: ModeT): CInt = externCreat64(path, mode)

public fun fstat64(fildes: CInt, buf: MutPtr): CInt = externFstat64(fildes, buf)

public fun fstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt = externFstatat64(dirfd, pathname, buf, flags)

public fun ftruncate64(fd: CInt, length: Off64T): CInt = externFtruncate64(fd, length)

public fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T = externLseek64(fd, offset, whence)

public fun lstat64(path: ConstPtr, buf: MutPtr): CInt = externLstat64(path, buf)

public fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr = externMmap64(addr, len, prot, flags, fd, offset)

public fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt = externOpen64(path, oflag, *variadicArgs)

public fun openat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt = externOpenat64(fd, path, oflag, *variadicArgs)

public fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt = externPosixFadvise64(fd, offset, len, advise)

public fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT = externPread64(fd, buf, count, offset)

public fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT = externPwrite64(fd, buf, count, offset)

public fun readdir64(dirp: MutPtr): MutPtr = externReaddir64(dirp)

public fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt = externReaddir64R(dirp, entry, result)

public fun stat64(path: ConstPtr, buf: MutPtr): CInt = externStat64(path, buf)

public fun truncate64(path: ConstPtr, length: Off64T): CInt = externTruncate64(path, length)

public fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT = externPreadv64(fd, iov, iovcnt, offset)

public fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT = externPwritev64(fd, iov, iovcnt, offset)

// uclibc has separate non-const version of this function
public fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT = externForkpty(amaster, name, termp, winp)

// uclibc has separate non-const version of this function
public fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt = externOpenpty(amaster, aslave, name, termp, winp)

public fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt = externStatx(dirfd, pathname, flags, mask, statxbuf)
