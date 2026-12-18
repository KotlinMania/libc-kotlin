@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGetspnamR")
private external fun wasiLibcUnixLinuxlikeLinuxGetspnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getspnamR(name: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGetspnamR(name.rawAddress.toInt(), spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqOpen")
private external fun wasiLibcUnixLinuxlikeLinuxMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasiLibcUnixLinuxlikeLinuxMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqClose")
private external fun wasiLibcUnixLinuxlikeLinuxMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcUnixLinuxlikeLinuxMqClose(mqd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqUnlink")
private external fun wasiLibcUnixLinuxlikeLinuxMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqReceive")
private external fun wasiLibcUnixLinuxlikeLinuxMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixLinuxlikeLinuxMqReceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqTimedreceive")
private external fun wasiLibcUnixLinuxlikeLinuxMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixLinuxlikeLinuxMqTimedreceive(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqSend")
private external fun wasiLibcUnixLinuxlikeLinuxMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxMqSend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqTimedsend")
private external fun wasiLibcUnixLinuxlikeLinuxMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMqTimedsend(mqd.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqGetattr")
private external fun wasiLibcUnixLinuxlikeLinuxMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMqGetattr(mqd.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMqSetattr")
private external fun wasiLibcUnixLinuxlikeLinuxMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMqSetattr(mqd.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMrand48")
private external fun wasiLibcUnixLinuxlikeLinuxMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcUnixLinuxlikeLinuxMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSeed48")
private external fun wasiLibcUnixLinuxlikeLinuxSeed48(p0: Int): Int

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxSeed48(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxLcong48")
private external fun wasiLibcUnixLinuxlikeLinuxLcong48(p0: Int)

public actual fun lcong48(p: MutPtr) {
    wasiLibcUnixLinuxlikeLinuxLcong48(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxLutimes")
private external fun wasiLibcUnixLinuxlikeLinuxLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxShmOpen")
private external fun wasiLibcUnixLinuxlikeLinuxShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixLinuxlikeLinuxShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxShmUnlink")
private external fun wasiLibcUnixLinuxlikeLinuxShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFtok")
private external fun wasiLibcUnixLinuxlikeLinuxFtok(p0: Int, p1: Int): Int

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasiLibcUnixLinuxlikeLinuxFtok(pathname.rawAddress.toInt(), projId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSemget")
private external fun wasiLibcUnixLinuxlikeLinuxSemget(p0: Int, p1: Int, p2: Int): Int

public actual fun semget(key: KeyT, nsems: CInt, semflag: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxSemget(key.toInt(), nsems.toInt(), semflag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSemop")
private external fun wasiLibcUnixLinuxlikeLinuxSemop(p0: Int, p1: Int, p2: Long): Int

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxSemop(semid.toInt(), sops.rawAddress.toInt(), nsops.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSemctl")
private external fun wasiLibcUnixLinuxlikeLinuxSemctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeLinuxSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMsgctl")
private external fun wasiLibcUnixLinuxlikeLinuxMsgctl(p0: Int, p1: Int, p2: Int): Int

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMsgget")
private external fun wasiLibcUnixLinuxlikeLinuxMsgget(p0: Int, p1: Int): Int

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMsgget(key.toInt(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMsgrcv")
private external fun wasiLibcUnixLinuxlikeLinuxMsgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxMsgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMsgsnd")
private external fun wasiLibcUnixLinuxlikeLinuxMsgsnd(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMsgsnd(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFallocate")
private external fun wasiLibcUnixLinuxlikeLinuxFallocate(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixLinuxlikeLinuxFallocate(fd.toInt(), mode.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixFallocate")
private external fun wasiLibcUnixLinuxlikeLinuxPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxReadahead")
private external fun wasiLibcUnixLinuxlikeLinuxReadahead(p0: Int, p1: Long, p2: Long): Long

public actual fun readahead(fd: CInt, offset: Off64T, count: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxReadahead(fd.toInt(), offset, count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGetxattr")
private external fun wasiLibcUnixLinuxlikeLinuxGetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxGetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxLgetxattr")
private external fun wasiLibcUnixLinuxlikeLinuxLgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxLgetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFgetxattr")
private external fun wasiLibcUnixLinuxlikeLinuxFgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxFgetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSetxattr")
private external fun wasiLibcUnixLinuxlikeLinuxSetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxSetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxLsetxattr")
private external fun wasiLibcUnixLinuxlikeLinuxLsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxLsetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFsetxattr")
private external fun wasiLibcUnixLinuxlikeLinuxFsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxFsetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxListxattr")
private external fun wasiLibcUnixLinuxlikeLinuxListxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxListxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxLlistxattr")
private external fun wasiLibcUnixLinuxlikeLinuxLlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxLlistxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFlistxattr")
private external fun wasiLibcUnixLinuxlikeLinuxFlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxFlistxattr(filedes.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxRemovexattr")
private external fun wasiLibcUnixLinuxlikeLinuxRemovexattr(p0: Int, p1: Int): Int

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxRemovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxLremovexattr")
private external fun wasiLibcUnixLinuxlikeLinuxLremovexattr(p0: Int, p1: Int): Int

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxLremovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFremovexattr")
private external fun wasiLibcUnixLinuxlikeLinuxFremovexattr(p0: Int, p1: Int): Int

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxFremovexattr(filedes.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSignalfd")
private external fun wasiLibcUnixLinuxlikeLinuxSignalfd(p0: Int, p1: Int, p2: Int): Int

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxSignalfd(fd.toInt(), mask.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxTimerfdCreate")
private external fun wasiLibcUnixLinuxlikeLinuxTimerfdCreate(p0: Int, p1: Int): Int

public actual fun timerfdCreate(clockid: ClockidT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxTimerfdGettime")
private external fun wasiLibcUnixLinuxlikeLinuxTimerfdGettime(p0: Int, p1: Int): Int

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxTimerfdGettime(fd.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxTimerfdSettime")
private external fun wasiLibcUnixLinuxlikeLinuxTimerfdSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxQuotactl")
private external fun wasiLibcUnixLinuxlikeLinuxQuotactl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun quotactl(cmd: CInt, special: ConstPtr, id: CInt, data: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxQuotactl(cmd.toInt(), special.rawAddress.toInt(), id.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEpollPwait")
private external fun wasiLibcUnixLinuxlikeLinuxEpollPwait(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxEpollPwait(epfd.toInt(), events.rawAddress.toInt(), maxevents.toInt(), timeout.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxDup3")
private external fun wasiLibcUnixLinuxlikeLinuxDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSigtimedwait")
private external fun wasiLibcUnixLinuxlikeLinuxSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSigwaitinfo")
private external fun wasiLibcUnixLinuxlikeLinuxSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxAccept4")
private external fun wasiLibcUnixLinuxlikeLinuxAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxAccept4(fd.toInt(), addr.rawAddress.toInt(), len.rawAddress.toInt(), flg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxReboot")
private external fun wasiLibcUnixLinuxlikeLinuxReboot(p0: Int): Int

public actual fun reboot(howTo: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxReboot(howTo.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSetfsgid")
private external fun wasiLibcUnixLinuxlikeLinuxSetfsgid(p0: Int): Int

public actual fun setfsgid(gid: GidT): CInt =
    wasiLibcUnixLinuxlikeLinuxSetfsgid(gid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSetfsuid")
private external fun wasiLibcUnixLinuxlikeLinuxSetfsuid(p0: Int): Int

public actual fun setfsuid(uid: UidT): CInt =
    wasiLibcUnixLinuxlikeLinuxSetfsuid(uid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMkfifoat")
private external fun wasiLibcUnixLinuxlikeLinuxMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixLinuxlikeLinuxMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSyncFileRange")
private external fun wasiLibcUnixLinuxlikeLinuxSyncFileRange(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun syncFileRange(fd: CInt, offset: Off64T, nbytes: Off64T, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxSyncFileRange(fd.toInt(), offset, nbytes, flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixMadvise")
private external fun wasiLibcUnixLinuxlikeLinuxPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxRemapFilePages")
private external fun wasiLibcUnixLinuxlikeLinuxRemapFilePages(p0: Int, p1: Long, p2: Int, p3: Long, p4: Int): Int

public actual fun remapFilePages(addr: MutPtr, size: SizeT, prot: CInt, pgoff: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxRemapFilePages(addr.rawAddress.toInt(), size.toLong(), prot.toInt(), pgoff.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMkstemps")
private external fun wasiLibcUnixLinuxlikeLinuxMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxVhangup")
private external fun wasiLibcUnixLinuxlikeLinuxVhangup(): Int

public actual fun vhangup(): CInt =
    wasiLibcUnixLinuxlikeLinuxVhangup().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSync")
private external fun wasiLibcUnixLinuxlikeLinuxSync()

public actual fun sync() {
    wasiLibcUnixLinuxlikeLinuxSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSyncfs")
private external fun wasiLibcUnixLinuxlikeLinuxSyncfs(p0: Int): Int

public actual fun syncfs(fd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxSyncfs(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSyscall")
private external fun wasiLibcUnixLinuxlikeLinuxSyscall(p0: Long, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    wasiLibcUnixLinuxlikeLinuxSyscall(num.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSchedSetaffinity")
private external fun wasiLibcUnixLinuxlikeLinuxSchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSchedSetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEpollCreate")
private external fun wasiLibcUnixLinuxlikeLinuxEpollCreate(p0: Int): Int

public actual fun epollCreate(size: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxEpollCreate(size.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEpollCreate1")
private external fun wasiLibcUnixLinuxlikeLinuxEpollCreate1(p0: Int): Int

public actual fun epollCreate1(flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxEpollCreate1(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEpollWait")
private external fun wasiLibcUnixLinuxlikeLinuxEpollWait(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxEpollWait(epfd.toInt(), events.rawAddress.toInt(), maxevents.toInt(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEpollCtl")
private external fun wasiLibcUnixLinuxlikeLinuxEpollCtl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUnshare")
private external fun wasiLibcUnixLinuxlikeLinuxUnshare(p0: Int): Int

public actual fun unshare(flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxUnshare(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUmount")
private external fun wasiLibcUnixLinuxlikeLinuxUmount(p0: Int): Int

public actual fun umount(target: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUmount(target.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxTee")
private external fun wasiLibcUnixLinuxlikeLinuxTee(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeLinuxTee(fdIn.toInt(), fdOut.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSplice")
private external fun wasiLibcUnixLinuxlikeLinuxSplice(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Long

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeLinuxSplice(fdIn.toInt(), offIn.rawAddress.toInt(), fdOut.toInt(), offOut.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEventfd")
private external fun wasiLibcUnixLinuxlikeLinuxEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxEventfd(initval.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEventfdRead")
private external fun wasiLibcUnixLinuxlikeLinuxEventfdRead(p0: Int, p1: Int): Int

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxEventfdRead(fd.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxEventfdWrite")
private external fun wasiLibcUnixLinuxlikeLinuxEventfdWrite(p0: Int, p1: Long): Int

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    wasiLibcUnixLinuxlikeLinuxEventfdWrite(fd.toInt(), value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSchedRrGetInterval")
private external fun wasiLibcUnixLinuxlikeLinuxSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSchedRrGetInterval(pid, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSchedSetparam")
private external fun wasiLibcUnixLinuxlikeLinuxSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSetns")
private external fun wasiLibcUnixLinuxlikeLinuxSetns(p0: Int, p1: Int): Int

public actual fun setns(fd: CInt, nstype: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxSetns(fd.toInt(), nstype.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSwapoff")
private external fun wasiLibcUnixLinuxlikeLinuxSwapoff(p0: Int): Int

public actual fun swapoff(path: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSwapoff(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxVmsplice")
private external fun wasiLibcUnixLinuxlikeLinuxVmsplice(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeLinuxVmsplice(fd.toInt(), iov.rawAddress.toInt(), nrSegs.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPersonality")
private external fun wasiLibcUnixLinuxlikeLinuxPersonality(p0: Long): Int

public actual fun personality(persona: CUlong): CInt =
    wasiLibcUnixLinuxlikeLinuxPersonality(persona.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSchedGetparam")
private external fun wasiLibcUnixLinuxlikeLinuxSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxClone")
private external fun wasiLibcUnixLinuxlikeLinuxClone(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long, p6: Long, p7: Long, p8: Long): Int

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeLinuxClone(cb.rawAddress.toInt(), childStack.rawAddress.toInt(), flags.toInt(), arg.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSchedGetscheduler")
private external fun wasiLibcUnixLinuxlikeLinuxSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixLinuxlikeLinuxSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxClockNanosleep")
private external fun wasiLibcUnixLinuxlikeLinuxClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUmount2")
private external fun wasiLibcUnixLinuxlikeLinuxUmount2(p0: Int, p1: Int): Int

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxUmount2(target.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSwapon")
private external fun wasiLibcUnixLinuxlikeLinuxSwapon(p0: Int, p1: Int): Int

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxSwapon(path.rawAddress.toInt(), swapflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSchedSetscheduler")
private external fun wasiLibcUnixLinuxlikeLinuxSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSendfile")
private external fun wasiLibcUnixLinuxlikeLinuxSendfile(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxSendfile(outFd.toInt(), inFd.toInt(), offset.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSigaltstack")
private external fun wasiLibcUnixLinuxlikeLinuxSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGetdtablesize")
private external fun wasiLibcUnixLinuxlikeLinuxGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixLinuxlikeLinuxGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGetgrouplist")
private external fun wasiLibcUnixLinuxlikeLinuxGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawn")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnp")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrInit")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrDestroy")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrGetflags")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrSetflags")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnFileActionsInit")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFreadUnlocked")
private external fun wasiLibcUnixLinuxlikeLinuxFreadUnlocked(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    wasiLibcUnixLinuxlikeLinuxFreadUnlocked(buf.rawAddress.toInt(), size.toLong(), nobj.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxInotifyRmWatch")
private external fun wasiLibcUnixLinuxlikeLinuxInotifyRmWatch(p0: Int, p1: Int): Int

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxInotifyRmWatch(fd.toInt(), wd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxInotifyInit")
private external fun wasiLibcUnixLinuxlikeLinuxInotifyInit(): Int

public actual fun inotifyInit(): CInt =
    wasiLibcUnixLinuxlikeLinuxInotifyInit().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxInotifyInit1")
private external fun wasiLibcUnixLinuxlikeLinuxInotifyInit1(p0: Int): Int

public actual fun inotifyInit1(flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxInotifyInit1(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxInotifyAddWatch")
private external fun wasiLibcUnixLinuxlikeLinuxInotifyAddWatch(p0: Int, p1: Int, p2: Int): Int

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    wasiLibcUnixLinuxlikeLinuxInotifyAddWatch(fd.toInt(), path.rawAddress.toInt(), mask.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFanotifyInit")
private external fun wasiLibcUnixLinuxlikeLinuxFanotifyInit(p0: Int, p1: Int): Int

public actual fun fanotifyInit(flags: CUint, eventFFlags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxFanotifyInit(flags.toInt(), eventFFlags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGethostid")
private external fun wasiLibcUnixLinuxlikeLinuxGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixLinuxlikeLinuxGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxKlogctl")
private external fun wasiLibcUnixLinuxlikeLinuxKlogctl(p0: Int, p1: Int, p2: Int): Int

public actual fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxKlogctl(syslogType.toInt(), bufp.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFallocate64")
private external fun wasiLibcUnixLinuxlikeLinuxFallocate64(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixLinuxlikeLinuxFallocate64(fd.toInt(), mode.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFgetpos64")
private external fun wasiLibcUnixLinuxlikeLinuxFgetpos64(p0: Int, p1: Int): Int

public actual fun fgetpos64(stream: MutPtr, ptr: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxFgetpos64(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxFopen64")
private external fun wasiLibcUnixLinuxlikeLinuxFopen64(p0: Int, p1: Int): Int

public actual fun fopen64(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxFopen64(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxPosixFallocate64")
private external fun wasiLibcUnixLinuxlikeLinuxPosixFallocate64(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    wasiLibcUnixLinuxlikeLinuxPosixFallocate64(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxSendfile64")
private external fun wasiLibcUnixLinuxlikeLinuxSendfile64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxSendfile64(outFd.toInt(), inFd.toInt(), offset.rawAddress.toInt(), count.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxTmpfile64")
private external fun wasiLibcUnixLinuxlikeLinuxTmpfile64(): Int

public actual fun tmpfile64(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxTmpfile64().toUInt().toLong())
