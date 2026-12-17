@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.redox

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixRedoxErrnoLocation")
private external fun wasiLibcUnixRedoxErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcUnixRedoxErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxStrerrorR")
private external fun wasiLibcUnixRedoxStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixRedoxStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxDirfd")
private external fun wasiLibcUnixRedoxDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixRedoxDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPipe2")
private external fun wasiLibcUnixRedoxPipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixRedoxPipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetdtablesize")
private external fun wasiLibcUnixRedoxGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixRedoxGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetresgid")
private external fun wasiLibcUnixRedoxGetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasiLibcUnixRedoxGetresgid(rgid.rawAddress.toInt(), egid.rawAddress.toInt(), sgid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetresuid")
private external fun wasiLibcUnixRedoxGetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasiLibcUnixRedoxGetresuid(ruid.rawAddress.toInt(), euid.rawAddress.toInt(), suid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSetresgid")
private external fun wasiLibcUnixRedoxSetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasiLibcUnixRedoxSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSetresuid")
private external fun wasiLibcUnixRedoxSetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasiLibcUnixRedoxSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetgrent")
private external fun wasiLibcUnixRedoxGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixRedoxGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSetgrent")
private external fun wasiLibcUnixRedoxSetgrent()

public actual fun setgrent() {
    wasiLibcUnixRedoxSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxEndgrent")
private external fun wasiLibcUnixRedoxEndgrent()

public actual fun endgrent() {
    wasiLibcUnixRedoxEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetgrgid")
private external fun wasiLibcUnixRedoxGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixRedoxGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetgrgidR")
private external fun wasiLibcUnixRedoxGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixRedoxGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetgrnam")
private external fun wasiLibcUnixRedoxGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixRedoxGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetgrnamR")
private external fun wasiLibcUnixRedoxGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixRedoxGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetgrouplist")
private external fun wasiLibcUnixRedoxGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixRedoxGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxMemalign")
private external fun wasiLibcUnixRedoxMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixRedoxMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetnameinfo")
private external fun wasiLibcUnixRedoxGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(addr: ConstPtr, addrlen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixRedoxGetnameinfo(addr.rawAddress.toInt(), addrlen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPthreadAtfork")
private external fun wasiLibcUnixRedoxPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixRedoxPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPthreadCreate")
private external fun wasiLibcUnixRedoxPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(tid: MutPtr, attr: ConstPtr, start: CFnPtr, arg: MutPtr): CInt =
    wasiLibcUnixRedoxPthreadCreate(tid.rawAddress.toInt(), attr.rawAddress.toInt(), start.rawAddress.toInt(), arg.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPthreadCondattrSetclock")
private external fun wasiLibcUnixRedoxPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixRedoxPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxOpenpty")
private external fun wasiLibcUnixRedoxOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasiLibcUnixRedoxOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetpwent")
private external fun wasiLibcUnixRedoxGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixRedoxGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSetpwent")
private external fun wasiLibcUnixRedoxSetpwent()

public actual fun setpwent() {
    wasiLibcUnixRedoxSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxEndpwent")
private external fun wasiLibcUnixRedoxEndpwent()

public actual fun endpwent() {
    wasiLibcUnixRedoxEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetpwnamR")
private external fun wasiLibcUnixRedoxGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixRedoxGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetpwuidR")
private external fun wasiLibcUnixRedoxGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixRedoxGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPthreadSigmask")
private external fun wasiLibcUnixRedoxPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixRedoxPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPthreadCancel")
private external fun wasiLibcUnixRedoxPthreadCancel(p0: Int): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcUnixRedoxPthreadCancel(thread.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPthreadKill")
private external fun wasiLibcUnixRedoxPthreadKill(p0: Int, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixRedoxPthreadKill(thread.rawAddress.toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSigtimedwait")
private external fun wasiLibcUnixRedoxSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, sig: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixRedoxSigtimedwait(set.rawAddress.toInt(), sig.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSigwait")
private external fun wasiLibcUnixRedoxSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixRedoxSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetsubopt")
private external fun wasiLibcUnixRedoxGetsubopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getsubopt(optionp: MutPtr, tokens: ConstPtr, valuep: MutPtr): CInt =
    wasiLibcUnixRedoxGetsubopt(optionp.rawAddress.toInt(), tokens.rawAddress.toInt(), valuep.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxMkostemp")
private external fun wasiLibcUnixRedoxMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixRedoxMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxMkostemps")
private external fun wasiLibcUnixRedoxMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixRedoxMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxReallocarray")
private external fun wasiLibcUnixRedoxReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixRedoxReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxRenameat2")
private external fun wasiLibcUnixRedoxRenameat2(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixRedoxRenameat2(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxExplicitBzero")
private external fun wasiLibcUnixRedoxExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(p: MutPtr, len: SizeT) {
    wasiLibcUnixRedoxExplicitBzero(p.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxStrlcat")
private external fun wasiLibcUnixRedoxStrlcat(p0: Int, p1: Int, p2: Long): Long

public actual fun strlcat(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    wasiLibcUnixRedoxStrlcat(dst.rawAddress.toInt(), src.rawAddress.toInt(), siz.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxStrlcpy")
private external fun wasiLibcUnixRedoxStrlcpy(p0: Int, p1: Int, p2: Long): Long

public actual fun strlcpy(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    wasiLibcUnixRedoxStrlcpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), siz.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxEpollCreate")
private external fun wasiLibcUnixRedoxEpollCreate(p0: Int): Int

public actual fun epollCreate(size: CInt): CInt =
    wasiLibcUnixRedoxEpollCreate(size.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxEpollCreate1")
private external fun wasiLibcUnixRedoxEpollCreate1(p0: Int): Int

public actual fun epollCreate1(flags: CInt): CInt =
    wasiLibcUnixRedoxEpollCreate1(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxEpollWait")
private external fun wasiLibcUnixRedoxEpollWait(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasiLibcUnixRedoxEpollWait(epfd.toInt(), events.rawAddress.toInt(), maxevents.toInt(), timeout.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxEpollCtl")
private external fun wasiLibcUnixRedoxEpollCtl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasiLibcUnixRedoxEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxIoctl")
private external fun wasiLibcUnixRedoxIoctl(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasiLibcUnixRedoxIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxMadvise")
private external fun wasiLibcUnixRedoxMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixRedoxMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxMsync")
private external fun wasiLibcUnixRedoxMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixRedoxMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxMprotect")
private external fun wasiLibcUnixRedoxMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixRedoxMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxShmOpen")
private external fun wasiLibcUnixRedoxShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixRedoxShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxShmUnlink")
private external fun wasiLibcUnixRedoxShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixRedoxShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetpriority")
private external fun wasiLibcUnixRedoxGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixRedoxGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSetpriority")
private external fun wasiLibcUnixRedoxSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixRedoxSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGetrlimit")
private external fun wasiLibcUnixRedoxGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixRedoxGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSetrlimit")
private external fun wasiLibcUnixRedoxSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixRedoxSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxCmsgData")
private external fun wasiLibcUnixRedoxCmsgData(p0: Int): Int

public actual fun cmsgData(cmsg: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixRedoxCmsgData(cmsg.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxCmsgFirsthdr")
private external fun wasiLibcUnixRedoxCmsgFirsthdr(p0: Int): Int

public actual fun cmsgFirsthdr(mhdr: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixRedoxCmsgFirsthdr(mhdr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxCmsgNxthdr")
private external fun wasiLibcUnixRedoxCmsgNxthdr(p0: Int, p1: Int): Int

public actual fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixRedoxCmsgNxthdr(mhdr.rawAddress.toInt(), cmsg.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxBind")
private external fun wasiLibcUnixRedoxBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixRedoxBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxRecvfrom")
private external fun wasiLibcUnixRedoxRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixRedoxRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxRecvmsg")
private external fun wasiLibcUnixRedoxRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(socket: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixRedoxRecvmsg(socket.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxSendmsg")
private external fun wasiLibcUnixRedoxSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(socket: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixRedoxSendmsg(socket.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxFutimens")
private external fun wasiLibcUnixRedoxFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixRedoxFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPreadv")
private external fun wasiLibcUnixRedoxPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixRedoxPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxPwritev")
private external fun wasiLibcUnixRedoxPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixRedoxPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxReadv")
private external fun wasiLibcUnixRedoxReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixRedoxReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxWritev")
private external fun wasiLibcUnixRedoxWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixRedoxWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxUname")
private external fun wasiLibcUnixRedoxUname(p0: Int): Int

public actual fun uname(utsname: MutPtr): CInt =
    wasiLibcUnixRedoxUname(utsname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxGettimeofday")
private external fun wasiLibcUnixRedoxGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixRedoxGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxClockGettime")
private external fun wasiLibcUnixRedoxClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixRedoxClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxStrftime")
private external fun wasiLibcUnixRedoxStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasiLibcUnixRedoxStrftime(s.rawAddress.toInt(), max.toLong(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixRedoxLoginTty")
private external fun wasiLibcUnixRedoxLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixRedoxLoginTty(fd.toInt()).toCInt()
