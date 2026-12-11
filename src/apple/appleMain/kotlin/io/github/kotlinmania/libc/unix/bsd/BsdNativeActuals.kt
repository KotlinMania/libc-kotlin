@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd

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
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.ModeT
import io.github.kotlinmania.libc.unix.bsd.apple.NlItem
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternAbs
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternAcct
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternArc4random
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternArc4randomBuf
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternArc4randomUniform
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternBind
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternDevname
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternDrand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternEndgrent
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternEndpwent
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternErand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternFaccessat
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternFreeifaddrs
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternFutimes
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetdtablesize
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetgrent
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetgrgid
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetgrgidR
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetgrnam
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetgrnamR
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetifaddrs
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetitimer
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetloadavg
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetoptLong
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetpeereid
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetprogname
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetpwent
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetpwnamR
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetpwuidR
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGetrlimit
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGlob
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternGlobfree
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternIfFreenameindex
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternIfNameindex
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternIoctl
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternIssetugid
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternJrand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternKqueue
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternLabs
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternLcong48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternLrand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternMadvise
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternMkstemps
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternMrand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternMsync
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternNlLanginfo
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternNrand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPopen
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPosixMadvise
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPthreadAtfork
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPthreadCancel
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPthreadCreate
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPthreadKill
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternPthreadSigmask
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRand
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternReadv
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRecvfrom
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRecvmsg
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRegcomp
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRegerror
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRegexec
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternRegfree
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSchedGetPriorityMax
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSchedGetPriorityMin
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSeed48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSeekdir
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSemClose
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSemOpen
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSemUnlink
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSendmsg
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSetgroups
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSetitimer
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSetlogin
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSetprogname
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSetpwent
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSetrlimit
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternShmUnlink
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSigaltstack
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSigsuspend
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSigwait
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSrand
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSrand48
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternStrerrorR
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternStrftime
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternStrftimeL
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSync
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternSyscall
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternTelldir
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternUnmount
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternWait4
import io.github.kotlinmania.libc.unix.bsd.cinterop.libcUnixBsdAppleMainExternWritev
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externGetrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetrlimit(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externSetrlimit(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixBsdAppleMainExternSetrlimit(resource, rlim.rawAddress.toCPointer<ByteVar>())

internal fun externStrerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixBsdAppleMainExternStrerrorR(errnum, buf.rawAddress.toCPointer<ByteVar>(), buflen)

internal fun externAbs(i: CInt): CInt =
    libcUnixBsdAppleMainExternAbs(i)

internal fun externLabs(i: CLong): CLong =
    libcUnixBsdAppleMainExternLabs(i)

internal fun externRand(): CInt =
    libcUnixBsdAppleMainExternRand()

internal fun externSrand(seed: CUint) {
    libcUnixBsdAppleMainExternSrand(seed)
}

internal fun externGetifaddrs(ifap: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetifaddrs(ifap.rawAddress.toCPointer<ByteVar>())

internal fun externFreeifaddrs(ifa: MutPtr) {
    libcUnixBsdAppleMainExternFreeifaddrs(ifa.rawAddress.toCPointer<ByteVar>())
}

internal fun externSetgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    libcUnixBsdAppleMainExternSetgroups(ngroups, ptr.rawAddress.toCPointer<ByteVar>())

internal fun externSetlogin(name: ConstPtr): CInt =
    libcUnixBsdAppleMainExternSetlogin(name.rawAddress.toCPointer<ByteVar>())

internal fun externIoctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    libcUnixBsdAppleMainExternIoctl(fd, request, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externKqueue(): CInt =
    libcUnixBsdAppleMainExternKqueue()

internal fun externUnmount(target: ConstPtr, arg: CInt): CInt =
    libcUnixBsdAppleMainExternUnmount(target.rawAddress.toCPointer<ByteVar>(), arg)

internal fun externSyscall(num: CInt, vararg variadicArgs: Long): CInt =
    libcUnixBsdAppleMainExternSyscall(num, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externGetpwent(): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternGetpwent()?.toLong() ?: 0L)

internal fun externSetpwent() {
    libcUnixBsdAppleMainExternSetpwent()
}

internal fun externEndpwent() {
    libcUnixBsdAppleMainExternEndpwent()
}

internal fun externEndgrent() {
    libcUnixBsdAppleMainExternEndgrent()
}

internal fun externGetgrent(): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternGetgrent()?.toLong() ?: 0L)

internal fun externGetprogname(): ConstPtr =
    ConstPtr(libcUnixBsdAppleMainExternGetprogname()?.toLong() ?: 0L)

internal fun externSetprogname(name: ConstPtr) {
    libcUnixBsdAppleMainExternSetprogname(name.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    libcUnixBsdAppleMainExternGetloadavg(loadavg.rawAddress.toCPointer<ByteVar>(), nelem)

internal fun externIfNameindex(): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternIfNameindex()?.toLong() ?: 0L)

internal fun externIfFreenameindex(ptr: MutPtr) {
    libcUnixBsdAppleMainExternIfFreenameindex(ptr.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetpeereid(socket, euid.rawAddress.toCPointer<ByteVar>(), egid.rawAddress.toCPointer<ByteVar>())

internal fun externGlob(pattern: ConstPtr, flags: CInt, errfunc: GlobErrfuncCallback?, pglob: MutPtr): CInt =
    libcUnixBsdAppleMainExternGlob(pattern.rawAddress.toCPointer<ByteVar>(), flags, 0L.toCPointer<ByteVar>(), pglob.rawAddress.toCPointer<ByteVar>())

internal fun externGlobfree(pglob: MutPtr) {
    libcUnixBsdAppleMainExternGlobfree(pglob.rawAddress.toCPointer<ByteVar>())
}

internal fun externPosixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixBsdAppleMainExternPosixMadvise(addr.rawAddress.toCPointer<ByteVar>(), len, advice)

internal fun externShmUnlink(name: ConstPtr): CInt =
    libcUnixBsdAppleMainExternShmUnlink(name.rawAddress.toCPointer<ByteVar>())

internal fun externSeekdir(dirp: MutPtr, loc: CLong) {
    libcUnixBsdAppleMainExternSeekdir(dirp.rawAddress.toCPointer<ByteVar>(), loc)
}

internal fun externTelldir(dirp: MutPtr): CLong =
    libcUnixBsdAppleMainExternTelldir(dirp.rawAddress.toCPointer<ByteVar>())

internal fun externMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    libcUnixBsdAppleMainExternMadvise(addr.rawAddress.toCPointer<ByteVar>(), len, advice)

internal fun externMsync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    libcUnixBsdAppleMainExternMsync(addr.rawAddress.toCPointer<ByteVar>(), len, flags)

internal fun externRecvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcUnixBsdAppleMainExternRecvfrom(socket, buf.rawAddress.toCPointer<ByteVar>(), len, flags, addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>())

internal fun externMkstemps(template: MutPtr, suffixlen: CInt): CInt =
    libcUnixBsdAppleMainExternMkstemps(template.rawAddress.toCPointer<ByteVar>(), suffixlen)

internal fun externFutimes(fd: CInt, times: ConstPtr): CInt =
    libcUnixBsdAppleMainExternFutimes(fd, times.rawAddress.toCPointer<ByteVar>())

internal fun externNlLanginfo(item: NlItem): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternNlLanginfo(item)?.toLong() ?: 0L)

internal fun externBind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    libcUnixBsdAppleMainExternBind(socket, address.rawAddress.toCPointer<ByteVar>(), addressLen)

internal fun externWritev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixBsdAppleMainExternWritev(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt)

internal fun externReadv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixBsdAppleMainExternReadv(fd, iov.rawAddress.toCPointer<ByteVar>(), iovcnt)

internal fun externSendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    libcUnixBsdAppleMainExternSendmsg(fd, msg.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externRecvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    libcUnixBsdAppleMainExternRecvmsg(fd, msg.rawAddress.toCPointer<ByteVar>(), flags)

internal fun externSync() {
    libcUnixBsdAppleMainExternSync()
}

internal fun externGetgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externSigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixBsdAppleMainExternSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>())

internal fun externSigsuspend(mask: ConstPtr): CInt =
    libcUnixBsdAppleMainExternSigsuspend(mask.rawAddress.toCPointer<ByteVar>())

internal fun externSemClose(sem: MutPtr): CInt =
    libcUnixBsdAppleMainExternSemClose(sem.rawAddress.toCPointer<ByteVar>())

internal fun externGetdtablesize(): CInt =
    libcUnixBsdAppleMainExternGetdtablesize()

internal fun externGetgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixBsdAppleMainExternPthreadSigmask(how, set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>())

internal fun externSemOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

internal fun externGetgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPthreadCancel(thread: PthreadT): CInt =
    libcUnixBsdAppleMainExternPthreadCancel(thread.toLong().toCPointer<ByteVar>())

internal fun externPthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcUnixBsdAppleMainExternPthreadKill(thread.toLong().toCPointer<ByteVar>(), sig)

internal fun externSchedGetPriorityMin(policy: CInt): CInt =
    libcUnixBsdAppleMainExternSchedGetPriorityMin(policy)

internal fun externSchedGetPriorityMax(policy: CInt): CInt =
    libcUnixBsdAppleMainExternSchedGetPriorityMax(policy)

internal fun externSemUnlink(name: ConstPtr): CInt =
    libcUnixBsdAppleMainExternSemUnlink(name.rawAddress.toCPointer<ByteVar>())

internal fun externGetpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externGetpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen, result.rawAddress.toCPointer<ByteVar>())

internal fun externSigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixBsdAppleMainExternSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadAtfork(prepare: PthreadAtforkPrepareCallback?, parent: PthreadAtforkPrepareCallback?, child: PthreadAtforkPrepareCallback?): CInt =
    libcUnixBsdAppleMainExternPthreadAtfork(0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

internal fun externGetgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternGetgrgid(gid)?.toLong() ?: 0L)

internal fun externPopen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFaccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    libcUnixBsdAppleMainExternFaccessat(dirfd, pathname.rawAddress.toCPointer<ByteVar>(), mode, flags)

internal fun externPthreadCreate(native: MutPtr, attr: ConstPtr, f: PthreadCreateFCallback, value: MutPtr): CInt =
    libcUnixBsdAppleMainExternPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

internal fun externAcct(filename: ConstPtr): CInt =
    libcUnixBsdAppleMainExternAcct(filename.rawAddress.toCPointer<ByteVar>())

internal fun externWait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    libcUnixBsdAppleMainExternWait4(pid, status.rawAddress.toCPointer<ByteVar>(), options, rusage.rawAddress.toCPointer<ByteVar>())

internal fun externGetitimer(which: CInt, currValue: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetitimer(which, currValue.rawAddress.toCPointer<ByteVar>())

internal fun externSetitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixBsdAppleMainExternSetitimer(which, newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>())

internal fun externRegcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    libcUnixBsdAppleMainExternRegcomp(preg.rawAddress.toCPointer<ByteVar>(), pattern.rawAddress.toCPointer<ByteVar>(), cflags)

internal fun externRegexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    libcUnixBsdAppleMainExternRegexec(preg.rawAddress.toCPointer<ByteVar>(), input.rawAddress.toCPointer<ByteVar>(), nmatch, pmatch.rawAddress.toCPointer<ByteVar>(), eflags)

internal fun externRegerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    libcUnixBsdAppleMainExternRegerror(errcode, preg.rawAddress.toCPointer<ByteVar>(), errbuf.rawAddress.toCPointer<ByteVar>(), errbufSize)

internal fun externRegfree(preg: MutPtr) {
    libcUnixBsdAppleMainExternRegfree(preg.rawAddress.toCPointer<ByteVar>())
}

internal fun externArc4random(): UInt =
    libcUnixBsdAppleMainExternArc4random()

internal fun externArc4randomBuf(buf: MutPtr, size: SizeT) {
    libcUnixBsdAppleMainExternArc4randomBuf(buf.rawAddress.toCPointer<ByteVar>(), size)
}

internal fun externArc4randomUniform(l: UInt): UInt =
    libcUnixBsdAppleMainExternArc4randomUniform(l)

internal fun externDrand48(): CDouble =
    libcUnixBsdAppleMainExternDrand48()

internal fun externErand48(xseed: MutPtr): CDouble =
    libcUnixBsdAppleMainExternErand48(xseed.rawAddress.toCPointer<ByteVar>())

internal fun externLrand48(): CLong =
    libcUnixBsdAppleMainExternLrand48()

internal fun externNrand48(xseed: MutPtr): CLong =
    libcUnixBsdAppleMainExternNrand48(xseed.rawAddress.toCPointer<ByteVar>())

internal fun externMrand48(): CLong =
    libcUnixBsdAppleMainExternMrand48()

internal fun externJrand48(xseed: MutPtr): CLong =
    libcUnixBsdAppleMainExternJrand48(xseed.rawAddress.toCPointer<ByteVar>())

internal fun externSrand48(seed: CLong) {
    libcUnixBsdAppleMainExternSrand48(seed)
}

internal fun externSeed48(xseed: MutPtr): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternSeed48(xseed.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externLcong48(p: MutPtr) {
    libcUnixBsdAppleMainExternLcong48(p.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    libcUnixBsdAppleMainExternGetoptLong(argc, argv.rawAddress.toCPointer<ByteVar>(), optstring.rawAddress.toCPointer<ByteVar>(), longopts.rawAddress.toCPointer<ByteVar>(), longindex.rawAddress.toCPointer<ByteVar>())

internal fun externStrftime(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    libcUnixBsdAppleMainExternStrftime(buf.rawAddress.toCPointer<ByteVar>(), maxsize, format.rawAddress.toCPointer<ByteVar>(), timeptr.rawAddress.toCPointer<ByteVar>())

internal fun externStrftimeL(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, locale: LocaleT): SizeT =
    libcUnixBsdAppleMainExternStrftimeL(buf.rawAddress.toCPointer<ByteVar>(), maxsize, format.rawAddress.toCPointer<ByteVar>(), timeptr.rawAddress.toCPointer<ByteVar>(), locale.rawAddress.toCPointer<ByteVar>())

internal fun externDevname(dev: DevT, modeT: ModeT): MutPtr =
    MutPtr(libcUnixBsdAppleMainExternDevname(dev, modeT)?.toLong() ?: 0L)

internal fun externIssetugid(): CInt =
    libcUnixBsdAppleMainExternIssetugid()
