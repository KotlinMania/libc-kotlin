package io.github.kotlinmania.libc.unix.linuxlike.linux

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.SockFilter
import io.github.kotlinmania.libc.unix.linuxlike.SockaddrUn
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.strlen
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.asPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.constptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.write

public fun interface CloneCbCallback {
    public operator fun invoke(arg0: MutPtr): CInt
}

internal fun issecureMask(x: CInt): CInt = 1 shl x

public fun futexOp(op: CInt, oparg: CInt, cmp: CInt, cmparg: CInt): CInt = ((op and 0xf) shl 28) or ((cmp and 0xf) shl 24) or ((oparg and 0xfff) shl 12) or (cmparg and 0xfff)

// linux/cnProc.h
// These functions are not available on OpenHarmony
// LFS64 extensions
//
// * musl has 64-bit versions only so aliases the LFS64 symbols to the standard ones
public fun sctpPrIndex(policy: CInt): CInt = policy shr (4 - 1).toInt()

public fun sctpPrPolicy(policy: CInt): CInt = policy and SCTP_PR_SCTP_MASK

public fun sctpPrSetPolicy(flags: RustMutableReference<CInt>, policy: CInt) {
    val flags1 = flags
    (flags1).let { targetPlace -> var currentValue = targetPlace.read(); currentValue = currentValue and (SCTP_PR_SCTP_MASK.inv()); targetPlace.write(currentValue) }
    (flags1).let { targetPlace -> var currentValue = targetPlace.read(); currentValue = currentValue or (policy); targetPlace.write(currentValue) }
}

public fun soEeOffender(ee: ConstPtr): MutPtr = (ee.offset(1, SockExtendedErr.typeLayout())).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

public fun tpacketAlign(x: Int): Int = (x + TPACKET_ALIGNMENT - 1) and (TPACKET_ALIGNMENT - 1).inv()

public fun bpfClass(code: U32): U32 = code and 0x07u

public fun bpfSize(code: U32): U32 = code and 0x18u

public fun bpfMode(code: U32): U32 = code and 0xe0u

public fun bpfOp(code: U32): U32 = code and 0xf0u

public fun bpfSrc(code: U32): U32 = code and 0x08u

public fun bpfRval(code: U32): U32 = code and 0x18u

public fun bpfMiscop(code: U32): U32 = code and 0xf8u

public fun bpfStmt(code: U16, k: U32): SockFilter = SockFilter(code = code, jt = 0u.toUByte(), jf = 0u.toUByte(), k = k)

public fun bpfJump(code: U16, k: U32, jt: U8, jf: U8): SockFilter = SockFilter(code = code, jt = jt, jf = jf, k = k)

public fun sunLen(s: SockaddrUn): Int = 0 + strlen(s.sunPath.asPtr()).toInt()

public fun sctpPrTtlEnabled(policy: CInt): Boolean = policy == SCTP_PR_SCTP_TTL

public fun sctpPrRtxEnabled(policy: CInt): Boolean = policy == SCTP_PR_SCTP_RTX

public fun sctpPrPrioEnabled(policy: CInt): Boolean = policy == SCTP_PR_SCTP_PRIO

// Only `getspnamR` is implemented for musl, out of all of the reenterant
// functions from `shadow.h`.
// https://git.musl-libc.org/cgit/musl/tree/include/shadow.h
public fun getspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt = externGetspnamR(name, spbuf, buf, buflen, spbufp)

public fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT = externMqOpen(name, oflag, *variadicArgs)

public fun mqClose(mqd: MqdT): CInt = externMqClose(mqd)

public fun mqUnlink(name: ConstPtr): CInt = externMqUnlink(name)

public fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT = externMqReceive(mqd, msgPtr, msgLen, msgPrio)

public fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT = externMqTimedreceive(mqd, msgPtr, msgLen, msgPrio, absTimeout)

public fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt = externMqSend(mqd, msgPtr, msgLen, msgPrio)

public fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt = externMqTimedsend(mqd, msgPtr, msgLen, msgPrio, absTimeout)

public fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt = externMqGetattr(mqd, attr)

public fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt = externMqSetattr(mqd, newattr, oldattr)

public fun mrand48(): CLong = externMrand48()

public fun seed48(xseed: MutPtr): MutPtr = externSeed48(xseed)

public fun lcong48(p: MutPtr) = externLcong48(p)

public fun lutimes(file: ConstPtr, times: ConstPtr): CInt = externLutimes(file, times)

public fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt = externShmOpen(name, oflag, mode)

public fun shmUnlink(name: ConstPtr): CInt = externShmUnlink(name)

// System V IPC
public fun ftok(pathname: ConstPtr, projId: CInt): KeyT = externFtok(pathname, projId)

public fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt = externSemget(key, nsems, semflag)

public fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt = externSemop(semid, sops, nsops)

public fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt = externSemctl(semid, semnum, cmd, *variadicArgs)

public fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt = externMsgctl(msqid, cmd, buf)

public fun msgget(key: KeyT, msgflg: CInt): CInt = externMsgget(key, msgflg)

public fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT = externMsgrcv(msqid, msgp, msgsz, msgtyp, msgflg)

public fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt = externMsgsnd(msqid, msgp, msgsz, msgflg)

public fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt = externFallocate(fd, mode, offset, len)

public fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt = externPosixFallocate(fd, offset, len)

public fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT = externReadahead(fd, offset, count)

public fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT = externGetxattr(path, name, value, size)

public fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT = externLgetxattr(path, name, value, size)

public fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT = externFgetxattr(filedes, name, value, size)

public fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt = externSetxattr(path, name, value, size, flags)

public fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt = externLsetxattr(path, name, value, size, flags)

public fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt = externFsetxattr(filedes, name, value, size, flags)

public fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT = externListxattr(path, list, size)

public fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT = externLlistxattr(path, list, size)

public fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT = externFlistxattr(filedes, list, size)

public fun removexattr(path: ConstPtr, name: ConstPtr): CInt = externRemovexattr(path, name)

public fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt = externLremovexattr(path, name)

public fun fremovexattr(filedes: CInt, name: ConstPtr): CInt = externFremovexattr(filedes, name)

public fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt = externSignalfd(fd, mask, flags)

public fun timerfdCreate(clockid: ClockidT, flags: CInt): CInt = externTimerfdCreate(clockid, flags)

public fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt = externTimerfdGettime(fd, currValue)

public fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt = externTimerfdSettime(fd, flags, newValue, oldValue)

public fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt = externQuotactl(cmd, special, id, data)

public fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt = externEpollPwait(epfd, events, maxevents, timeout, sigmask)

public fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt = externDup3(oldfd, newfd, flags)

public fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt = externSigtimedwait(set, info, timeout)

public fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt = externSigwaitinfo(set, info)

public fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt = externAccept4(fd, addr, len, flg)

public fun reboot(howTo: CInt): CInt = externReboot(howTo)

public fun setfsgid(gid: GidT): CInt = externSetfsgid(gid)

public fun setfsuid(uid: UidT): CInt = externSetfsuid(uid)

// Not available now on Android
public fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt = externMkfifoat(dirfd, pathname, mode)

public fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt = externSyncFileRange(fd, offset, nbytes, flags)

public fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt = externPosixMadvise(addr, len, advice)

public fun remapFilePages(addr: MutPtr, size: SizeT, prot: CInt, pgoff: SizeT, flags: CInt): CInt = externRemapFilePages(addr, size, prot, pgoff, flags)

public fun mkstemps(template: MutPtr, suffixlen: CInt): CInt = externMkstemps(template, suffixlen)

public fun vhangup(): CInt = externVhangup()

public fun sync() = externSync()

public fun syncfs(fd: CInt): CInt = externSyncfs(fd)

public fun syscall(num: CLong, vararg variadicArgs: Long): CLong = externSyscall(num, *variadicArgs)

public fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt = externSchedSetaffinity(pid, cpusetsize, cpuset)

public fun epollCreate(size: CInt): CInt = externEpollCreate(size)

public fun epollCreate1(flags: CInt): CInt = externEpollCreate1(flags)

public fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt = externEpollWait(epfd, events, maxevents, timeout)

public fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt = externEpollCtl(epfd, op, fd, event)

public fun unshare(flags: CInt): CInt = externUnshare(flags)

public fun umount(target: ConstPtr): CInt = externUmount(target)

public fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT = externTee(fdIn, fdOut, len, flags)

public fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT = externSplice(fdIn, offIn, fdOut, offOut, len, flags)

public fun eventfd(initval: CUint, flags: CInt): CInt = externEventfd(initval, flags)

public fun eventfdRead(fd: CInt, value: MutPtr): CInt = externEventfdRead(fd, value)

public fun eventfdWrite(fd: CInt, value: EventfdT): CInt = externEventfdWrite(fd, value)

public fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt = externSchedRrGetInterval(pid, tp)

public fun schedSetparam(pid: PidT, param: ConstPtr): CInt = externSchedSetparam(pid, param)

public fun setns(fd: CInt, nstype: CInt): CInt = externSetns(fd, nstype)

public fun swapoff(path: ConstPtr): CInt = externSwapoff(path)

public fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT = externVmsplice(fd, iov, nrSegs, flags)

public fun personality(persona: CUlong): CInt = externPersonality(persona)

public fun schedGetparam(pid: PidT, param: MutPtr): CInt = externSchedGetparam(pid, param)

public fun clone(cb: CloneCbCallback, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt = externClone(cb, childStack, flags, arg, *variadicArgs)

public fun schedGetscheduler(pid: PidT): CInt = externSchedGetscheduler(pid)

public fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt = externClockNanosleep(clkId, flags, rqtp, rmtp)

public fun umount2(target: ConstPtr, flags: CInt): CInt = externUmount2(target, flags)

public fun swapon(path: ConstPtr, swapflags: CInt): CInt = externSwapon(path, swapflags)

public fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt = externSchedSetscheduler(pid, policy, param)

public fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT = externSendfile(outFd, inFd, offset, count)

public fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt = externSigaltstack(ss, oss)

public fun getdtablesize(): CInt = externGetdtablesize()

public fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt = externGetgrouplist(user, group, groups, ngroups)

public fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externPosixSpawn(pid, path, fileActions, attrp, argv, envp)

public fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externPosixSpawnp(pid, file, fileActions, attrp, argv, envp)

public fun posixSpawnattrInit(attr: MutPtr): CInt = externPosixSpawnattrInit(attr)

public fun posixSpawnattrDestroy(attr: MutPtr): CInt = externPosixSpawnattrDestroy(attr)

public fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt = externPosixSpawnattrGetsigdefault(attr, default)

public fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt = externPosixSpawnattrSetsigdefault(attr, default)

public fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt = externPosixSpawnattrGetsigmask(attr, default)

public fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt = externPosixSpawnattrSetsigmask(attr, default)

public fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt = externPosixSpawnattrGetflags(attr, flags)

public fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt = externPosixSpawnattrSetflags(attr, flags)

public fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt = externPosixSpawnattrGetpgroup(attr, flags)

public fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt = externPosixSpawnattrSetpgroup(attr, flags)

public fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt = externPosixSpawnattrGetschedpolicy(attr, flags)

public fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt = externPosixSpawnattrSetschedpolicy(attr, flags)

public fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt = externPosixSpawnattrGetschedparam(attr, param)

public fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt = externPosixSpawnattrSetschedparam(attr, param)

public fun posixSpawnFileActionsInit(actions: MutPtr): CInt = externPosixSpawnFileActionsInit(actions)

public fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt = externPosixSpawnFileActionsDestroy(actions)

public fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt = externPosixSpawnFileActionsAddopen(actions, fd, path, oflag, mode)

public fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt = externPosixSpawnFileActionsAddclose(actions, fd)

public fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt = externPosixSpawnFileActionsAdddup2(actions, fd, newfd)

public fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT = externFreadUnlocked(buf, size, nobj, stream)

public fun inotifyRmWatch(fd: CInt, wd: CInt): CInt = externInotifyRmWatch(fd, wd)

public fun inotifyInit(): CInt = externInotifyInit()

public fun inotifyInit1(flags: CInt): CInt = externInotifyInit1(flags)

public fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt = externInotifyAddWatch(fd, path, mask)

public fun fanotifyInit(flags: CUint, eventFFlags: CUint): CInt = externFanotifyInit(flags, eventFFlags)

public fun gethostid(): CLong = externGethostid()

public fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt = externKlogctl(syslogType, bufp, len)

public fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt = externFallocate64(fd, mode, offset, len)

public fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt = externFgetpos64(stream, ptr)

public fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr = externFopen64(filename, mode)

public fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt = externPosixFallocate64(fd, offset, len)

public fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT = externSendfile64(outFd, inFd, offset, count)

public fun tmpfile64(): MutPtr = externTmpfile64()
