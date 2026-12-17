@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd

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
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.ModeT
import io.github.kotlinmania.libc.unix.bsd.apple.NlItem
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetrlimit")
private external fun wasiLibcUnixBsdGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixBsdGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSetrlimit")
private external fun wasiLibcUnixBsdSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixBsdSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdStrerrorR")
private external fun wasiLibcUnixBsdStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixBsdStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAbs")
private external fun wasiLibcUnixBsdAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixBsdAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdLabs")
private external fun wasiLibcUnixBsdLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixBsdLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRand")
private external fun wasiLibcUnixBsdRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixBsdRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSrand")
private external fun wasiLibcUnixBsdSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixBsdSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetifaddrs")
private external fun wasiLibcUnixBsdGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcUnixBsdGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreeifaddrs")
private external fun wasiLibcUnixBsdFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcUnixBsdFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSetgroups")
private external fun wasiLibcUnixBsdSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasiLibcUnixBsdSetgroups(ngroups.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSetlogin")
private external fun wasiLibcUnixBsdSetlogin(p0: Int): Int

public actual fun setlogin(name: ConstPtr): CInt =
    wasiLibcUnixBsdSetlogin(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdIoctl")
private external fun wasiLibcUnixBsdIoctl(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdKqueue")
private external fun wasiLibcUnixBsdKqueue(): Int

public actual fun kqueue(): CInt =
    wasiLibcUnixBsdKqueue().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdUnmount")
private external fun wasiLibcUnixBsdUnmount(p0: Int, p1: Int): Int

public actual fun unmount(target: ConstPtr, arg: CInt): CInt =
    wasiLibcUnixBsdUnmount(target.rawAddress.toInt(), arg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSyscall")
private external fun wasiLibcUnixBsdSyscall(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun syscall(num: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdSyscall(num.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetpwent")
private external fun wasiLibcUnixBsdGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixBsdGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSetpwent")
private external fun wasiLibcUnixBsdSetpwent()

public actual fun setpwent() {
    wasiLibcUnixBsdSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdEndpwent")
private external fun wasiLibcUnixBsdEndpwent()

public actual fun endpwent() {
    wasiLibcUnixBsdEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdEndgrent")
private external fun wasiLibcUnixBsdEndgrent()

public actual fun endgrent() {
    wasiLibcUnixBsdEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetgrent")
private external fun wasiLibcUnixBsdGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixBsdGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetprogname")
private external fun wasiLibcUnixBsdGetprogname(): Int

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasiLibcUnixBsdGetprogname().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSetprogname")
private external fun wasiLibcUnixBsdSetprogname(p0: Int)

public actual fun setprogname(name: ConstPtr) {
    wasiLibcUnixBsdSetprogname(name.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetloadavg")
private external fun wasiLibcUnixBsdGetloadavg(p0: Int, p1: Int): Int

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixBsdGetloadavg(loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdIfNameindex")
private external fun wasiLibcUnixBsdIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixBsdIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdIfFreenameindex")
private external fun wasiLibcUnixBsdIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixBsdIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetpeereid")
private external fun wasiLibcUnixBsdGetpeereid(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasiLibcUnixBsdGetpeereid(socket.toInt(), euid.rawAddress.toInt(), egid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGlob")
private external fun wasiLibcUnixBsdGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixBsdGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGlobfree")
private external fun wasiLibcUnixBsdGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixBsdGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPosixMadvise")
private external fun wasiLibcUnixBsdPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixBsdPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdShmUnlink")
private external fun wasiLibcUnixBsdShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixBsdShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSeekdir")
private external fun wasiLibcUnixBsdSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixBsdSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdTelldir")
private external fun wasiLibcUnixBsdTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixBsdTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdMadvise")
private external fun wasiLibcUnixBsdMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixBsdMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdMsync")
private external fun wasiLibcUnixBsdMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixBsdMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRecvfrom")
private external fun wasiLibcUnixBsdRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixBsdRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdMkstemps")
private external fun wasiLibcUnixBsdMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixBsdMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFutimes")
private external fun wasiLibcUnixBsdFutimes(p0: Int, p1: Int): Int

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixBsdFutimes(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNlLanginfo")
private external fun wasiLibcUnixBsdNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixBsdNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdBind")
private external fun wasiLibcUnixBsdBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixBsdBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdWritev")
private external fun wasiLibcUnixBsdWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixBsdWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdReadv")
private external fun wasiLibcUnixBsdReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixBsdReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSendmsg")
private external fun wasiLibcUnixBsdSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixBsdSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRecvmsg")
private external fun wasiLibcUnixBsdRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixBsdRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSync")
private external fun wasiLibcUnixBsdSync()

public actual fun sync() {
    wasiLibcUnixBsdSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetgrgidR")
private external fun wasiLibcUnixBsdGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSigaltstack")
private external fun wasiLibcUnixBsdSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixBsdSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSigsuspend")
private external fun wasiLibcUnixBsdSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixBsdSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSemClose")
private external fun wasiLibcUnixBsdSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixBsdSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetdtablesize")
private external fun wasiLibcUnixBsdGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixBsdGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetgrnamR")
private external fun wasiLibcUnixBsdGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPthreadSigmask")
private external fun wasiLibcUnixBsdPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixBsdPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSemOpen")
private external fun wasiLibcUnixBsdSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixBsdSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetgrnam")
private external fun wasiLibcUnixBsdGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPthreadCancel")
private external fun wasiLibcUnixBsdPthreadCancel(p0: Long): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcUnixBsdPthreadCancel(thread.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPthreadKill")
private external fun wasiLibcUnixBsdPthreadKill(p0: Long, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixBsdPthreadKill(thread.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSchedGetPriorityMin")
private external fun wasiLibcUnixBsdSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixBsdSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSchedGetPriorityMax")
private external fun wasiLibcUnixBsdSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixBsdSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSemUnlink")
private external fun wasiLibcUnixBsdSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixBsdSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetpwnamR")
private external fun wasiLibcUnixBsdGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetpwuidR")
private external fun wasiLibcUnixBsdGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSigwait")
private external fun wasiLibcUnixBsdSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixBsdSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPthreadAtfork")
private external fun wasiLibcUnixBsdPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixBsdPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetgrgid")
private external fun wasiLibcUnixBsdGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixBsdGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPopen")
private external fun wasiLibcUnixBsdPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFaccessat")
private external fun wasiLibcUnixBsdFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdPthreadCreate")
private external fun wasiLibcUnixBsdPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixBsdPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdAcct")
private external fun wasiLibcUnixBsdAcct(p0: Int): Int

public actual fun acct(filename: ConstPtr): CInt =
    wasiLibcUnixBsdAcct(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdWait4")
private external fun wasiLibcUnixBsdWait4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasiLibcUnixBsdWait4(pid, status.rawAddress.toInt(), options.toInt(), rusage.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetitimer")
private external fun wasiLibcUnixBsdGetitimer(p0: Int, p1: Int): Int

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixBsdGetitimer(which.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSetitimer")
private external fun wasiLibcUnixBsdSetitimer(p0: Int, p1: Int, p2: Int): Int

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixBsdSetitimer(which.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRegcomp")
private external fun wasiLibcUnixBsdRegcomp(p0: Int, p1: Int, p2: Int): Int

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasiLibcUnixBsdRegcomp(preg.rawAddress.toInt(), pattern.rawAddress.toInt(), cflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRegexec")
private external fun wasiLibcUnixBsdRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixBsdRegexec(preg.rawAddress.toInt(), input.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRegerror")
private external fun wasiLibcUnixBsdRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixBsdRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdRegfree")
private external fun wasiLibcUnixBsdRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixBsdRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdArc4random")
private external fun wasiLibcUnixBsdArc4random(): Int

public actual fun arc4random(): UInt =
    wasiLibcUnixBsdArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdArc4randomBuf")
private external fun wasiLibcUnixBsdArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(buf: MutPtr, size: SizeT) {
    wasiLibcUnixBsdArc4randomBuf(buf.rawAddress.toInt(), size.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdArc4randomUniform")
private external fun wasiLibcUnixBsdArc4randomUniform(p0: Int): Int

public actual fun arc4randomUniform(l: UInt): UInt =
    wasiLibcUnixBsdArc4randomUniform(l.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdDrand48")
private external fun wasiLibcUnixBsdDrand48(): Double

public actual fun drand48(): CDouble =
    wasiLibcUnixBsdDrand48().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdErand48")
private external fun wasiLibcUnixBsdErand48(p0: Int): Double

public actual fun erand48(xseed: MutPtr): CDouble =
    wasiLibcUnixBsdErand48(xseed.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdLrand48")
private external fun wasiLibcUnixBsdLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcUnixBsdLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNrand48")
private external fun wasiLibcUnixBsdNrand48(p0: Int): Long

public actual fun nrand48(xseed: MutPtr): CLong =
    wasiLibcUnixBsdNrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdMrand48")
private external fun wasiLibcUnixBsdMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcUnixBsdMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdJrand48")
private external fun wasiLibcUnixBsdJrand48(p0: Int): Long

public actual fun jrand48(xseed: MutPtr): CLong =
    wasiLibcUnixBsdJrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSrand48")
private external fun wasiLibcUnixBsdSrand48(p0: Long)

public actual fun srand48(seed: CLong) {
    wasiLibcUnixBsdSrand48(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdSeed48")
private external fun wasiLibcUnixBsdSeed48(p0: Int): Int

public actual fun seed48(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdSeed48(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdLcong48")
private external fun wasiLibcUnixBsdLcong48(p0: Int)

public actual fun lcong48(p: MutPtr) {
    wasiLibcUnixBsdLcong48(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdGetoptLong")
private external fun wasiLibcUnixBsdGetoptLong(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasiLibcUnixBsdGetoptLong(argc.toInt(), argv.rawAddress.toInt(), optstring.rawAddress.toInt(), longopts.rawAddress.toInt(), longindex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdStrftime")
private external fun wasiLibcUnixBsdStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    wasiLibcUnixBsdStrftime(buf.rawAddress.toInt(), maxsize.toLong(), format.rawAddress.toInt(), timeptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdStrftimeL")
private external fun wasiLibcUnixBsdStrftimeL(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Long

public actual fun strftimeL(buf: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, locale: LocaleT): SizeT =
    wasiLibcUnixBsdStrftimeL(buf.rawAddress.toInt(), maxsize.toLong(), format.rawAddress.toInt(), timeptr.rawAddress.toInt(), locale.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdDevname")
private external fun wasiLibcUnixBsdDevname(p0: Int, p1: Int): Int

public actual fun devname(dev: DevT, modeT: ModeT): MutPtr =
    MutPtr(wasiLibcUnixBsdDevname(dev, modeT.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdIssetugid")
private external fun wasiLibcUnixBsdIssetugid(): Int

public actual fun issetugid(): CInt =
    wasiLibcUnixBsdIssetugid().toCInt()
