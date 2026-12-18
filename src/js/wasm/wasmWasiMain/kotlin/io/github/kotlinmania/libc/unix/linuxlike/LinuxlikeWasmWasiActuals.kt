@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeIoctl")
private external fun wasiLibcUnixLinuxlikeIoctl(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLibcCurrentSigrtmax")
private external fun wasiLibcUnixLinuxlikeLibcCurrentSigrtmax(): Int

public actual fun libcCurrentSigrtmax(): CInt =
    wasiLibcUnixLinuxlikeLibcCurrentSigrtmax().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLibcCurrentSigrtmin")
private external fun wasiLibcUnixLinuxlikeLibcCurrentSigrtmin(): Int

public actual fun libcCurrentSigrtmin(): CInt =
    wasiLibcUnixLinuxlikeLibcCurrentSigrtmin().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSemDestroy")
private external fun wasiLibcUnixLinuxlikeSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixLinuxlikeSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSemInit")
private external fun wasiLibcUnixLinuxlikeSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixLinuxlikeSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFdatasync")
private external fun wasiLibcUnixLinuxlikeFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixLinuxlikeFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMincore")
private external fun wasiLibcUnixLinuxlikeMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixLinuxlikeMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeClockGetres")
private external fun wasiLibcUnixLinuxlikeClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeClockGettime")
private external fun wasiLibcUnixLinuxlikeClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeClockSettime")
private external fun wasiLibcUnixLinuxlikeClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeClockSettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeClockGetcpuclockid")
private external fun wasiLibcUnixLinuxlikeClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixLinuxlikeClockGetcpuclockid(pid, clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetitimer")
private external fun wasiLibcUnixLinuxlikeGetitimer(p0: Int, p1: Int): Int

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeGetitimer(which.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSetitimer")
private external fun wasiLibcUnixLinuxlikeSetitimer(p0: Int, p1: Int, p2: Int): Int

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeSetitimer(which.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeDirfd")
private external fun wasiLibcUnixLinuxlikeDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMemalign")
private external fun wasiLibcUnixLinuxlikeMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSetgroups")
private external fun wasiLibcUnixLinuxlikeSetgroups(p0: Long, p1: Int): Int

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeSetgroups(ngroups.toLong(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePipe2")
private external fun wasiLibcUnixLinuxlikePipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikePipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStatfs")
private external fun wasiLibcUnixLinuxlikeStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFstatfs")
private external fun wasiLibcUnixLinuxlikeFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMemrchr")
private external fun wasiLibcUnixLinuxlikeMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeMemrchr(cx.rawAddress.toInt(), c.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePosixFadvise")
private external fun wasiLibcUnixLinuxlikePosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcUnixLinuxlikePosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFutimens")
private external fun wasiLibcUnixLinuxlikeFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeUtimensat")
private external fun wasiLibcUnixLinuxlikeUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixLinuxlikeUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeDuplocale")
private external fun wasiLibcUnixLinuxlikeDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixLinuxlikeDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFreelocale")
private external fun wasiLibcUnixLinuxlikeFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixLinuxlikeFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeNewlocale")
private external fun wasiLibcUnixLinuxlikeNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixLinuxlikeNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeUselocale")
private external fun wasiLibcUnixLinuxlikeUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixLinuxlikeUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMknodat")
private external fun wasiLibcUnixLinuxlikeMknodat(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixLinuxlikeMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePtsnameR")
private external fun wasiLibcUnixLinuxlikePtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikePtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeClearenv")
private external fun wasiLibcUnixLinuxlikeClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcUnixLinuxlikeClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeWaitid")
private external fun wasiLibcUnixLinuxlikeWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixLinuxlikeWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetresuid")
private external fun wasiLibcUnixLinuxlikeGetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasiLibcUnixLinuxlikeGetresuid(ruid.rawAddress.toInt(), euid.rawAddress.toInt(), suid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetresgid")
private external fun wasiLibcUnixLinuxlikeGetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasiLibcUnixLinuxlikeGetresgid(rgid.rawAddress.toInt(), egid.rawAddress.toInt(), sgid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeAcct")
private external fun wasiLibcUnixLinuxlikeAcct(p0: Int): Int

public actual fun acct(filename: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeAcct(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeBrk")
private external fun wasiLibcUnixLinuxlikeBrk(p0: Int): Int

public actual fun brk(addr: MutPtr): CInt =
    wasiLibcUnixLinuxlikeBrk(addr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSbrk")
private external fun wasiLibcUnixLinuxlikeSbrk(p0: Long): Int

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeSbrk(increment.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeVfork")
private external fun wasiLibcUnixLinuxlikeVfork(): Int

public actual fun vfork(): PidT =
    wasiLibcUnixLinuxlikeVfork()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSetresgid")
private external fun wasiLibcUnixLinuxlikeSetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasiLibcUnixLinuxlikeSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSetresuid")
private external fun wasiLibcUnixLinuxlikeSetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasiLibcUnixLinuxlikeSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeWait4")
private external fun wasiLibcUnixLinuxlikeWait4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasiLibcUnixLinuxlikeWait4(pid, status.rawAddress.toInt(), options.toInt(), rusage.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLoginTty")
private external fun wasiLibcUnixLinuxlikeLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixLinuxlikeLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeExecvpe")
private external fun wasiLibcUnixLinuxlikeExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFexecve")
private external fun wasiLibcUnixLinuxlikeFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetifaddrs")
private external fun wasiLibcUnixLinuxlikeGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcUnixLinuxlikeGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFreeifaddrs")
private external fun wasiLibcUnixLinuxlikeFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcUnixLinuxlikeFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeBind")
private external fun wasiLibcUnixLinuxlikeBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixLinuxlikeBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeWritev")
private external fun wasiLibcUnixLinuxlikeWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixLinuxlikeWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeReadv")
private external fun wasiLibcUnixLinuxlikeReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixLinuxlikeReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSendmsg")
private external fun wasiLibcUnixLinuxlikeSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeRecvmsg")
private external fun wasiLibcUnixLinuxlikeRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeUname")
private external fun wasiLibcUnixLinuxlikeUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStrchrnul")
private external fun wasiLibcUnixLinuxlikeStrchrnul(p0: Int, p1: Int): Int

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeStrchrnul(s.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStrftime")
private external fun wasiLibcUnixLinuxlikeStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasiLibcUnixLinuxlikeStrftime(s.rawAddress.toInt(), max.toLong(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStrftimeL")
private external fun wasiLibcUnixLinuxlikeStrftimeL(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Long

public actual fun strftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT =
    wasiLibcUnixLinuxlikeStrftimeL(s.rawAddress.toInt(), max.toLong(), format.rawAddress.toInt(), tm.rawAddress.toInt(), locale.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStrptime")
private external fun wasiLibcUnixLinuxlikeStrptime(p0: Int, p1: Int, p2: Int): Int

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeStrptime(s.rawAddress.toInt(), format.rawAddress.toInt(), tm.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMkostemp")
private external fun wasiLibcUnixLinuxlikeMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMkostemps")
private external fun wasiLibcUnixLinuxlikeMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetdomainname")
private external fun wasiLibcUnixLinuxlikeGetdomainname(p0: Int, p1: Long): Int

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixLinuxlikeGetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeSetdomainname")
private external fun wasiLibcUnixLinuxlikeSetdomainname(p0: Int, p1: Long): Int

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixLinuxlikeSetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeIfNameindex")
private external fun wasiLibcUnixLinuxlikeIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeIfFreenameindex")
private external fun wasiLibcUnixLinuxlikeIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixLinuxlikeIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetpwnamR")
private external fun wasiLibcUnixLinuxlikeGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeGetpwuidR")
private external fun wasiLibcUnixLinuxlikeGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFstatfs64")
private external fun wasiLibcUnixLinuxlikeFstatfs64(p0: Int, p1: Int): Int

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeFstatfs64(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStatvfs64")
private external fun wasiLibcUnixLinuxlikeStatvfs64(p0: Int, p1: Int): Int

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeStatvfs64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFstatvfs64")
private external fun wasiLibcUnixLinuxlikeFstatvfs64(p0: Int, p1: Int): Int

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeFstatvfs64(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStatfs64")
private external fun wasiLibcUnixLinuxlikeStatfs64(p0: Int, p1: Int): Int

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeStatfs64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeCreat64")
private external fun wasiLibcUnixLinuxlikeCreat64(p0: Int, p1: Int): Int

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixLinuxlikeCreat64(path.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFstat64")
private external fun wasiLibcUnixLinuxlikeFstat64(p0: Int, p1: Int): Int

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeFstat64(fildes.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFstatat64")
private external fun wasiLibcUnixLinuxlikeFstatat64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun fstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeFstatat64(dirfd.toInt(), pathname.rawAddress.toInt(), buf.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeFtruncate64")
private external fun wasiLibcUnixLinuxlikeFtruncate64(p0: Int, p1: Long): Int

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    wasiLibcUnixLinuxlikeFtruncate64(fd.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLseek64")
private external fun wasiLibcUnixLinuxlikeLseek64(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    wasiLibcUnixLinuxlikeLseek64(fd.toInt(), offset, whence.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLstat64")
private external fun wasiLibcUnixLinuxlikeLstat64(p0: Int, p1: Int): Int

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLstat64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeMmap64")
private external fun wasiLibcUnixLinuxlikeMmap64(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeMmap64(addr.rawAddress.toInt(), len.toLong(), prot.toInt(), flags.toInt(), fd.toInt(), offset).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeOpen64")
private external fun wasiLibcUnixLinuxlikeOpen64(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeOpen64(path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeOpenat64")
private external fun wasiLibcUnixLinuxlikeOpenat64(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun openat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeOpenat64(fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePosixFadvise64")
private external fun wasiLibcUnixLinuxlikePosixFadvise64(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    wasiLibcUnixLinuxlikePosixFadvise64(fd.toInt(), offset, len, advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePread64")
private external fun wasiLibcUnixLinuxlikePread64(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikePread64(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePwrite64")
private external fun wasiLibcUnixLinuxlikePwrite64(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikePwrite64(fd.toInt(), buf.rawAddress.toInt(), count.toLong(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeReaddir64")
private external fun wasiLibcUnixLinuxlikeReaddir64(p0: Int): Int

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeReaddir64(dirp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeReaddir64R")
private external fun wasiLibcUnixLinuxlikeReaddir64R(p0: Int, p1: Int, p2: Int): Int

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeReaddir64R(dirp.rawAddress.toInt(), entry.rawAddress.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStat64")
private external fun wasiLibcUnixLinuxlikeStat64(p0: Int, p1: Int): Int

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeStat64(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeTruncate64")
private external fun wasiLibcUnixLinuxlikeTruncate64(p0: Int, p1: Long): Int

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    wasiLibcUnixLinuxlikeTruncate64(path.rawAddress.toInt(), length).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePreadv64")
private external fun wasiLibcUnixLinuxlikePreadv64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikePreadv64(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikePwritev64")
private external fun wasiLibcUnixLinuxlikePwritev64(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikePwritev64(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeForkpty")
private external fun wasiLibcUnixLinuxlikeForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasiLibcUnixLinuxlikeForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeOpenpty")
private external fun wasiLibcUnixLinuxlikeOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeStatx")
private external fun wasiLibcUnixLinuxlikeStatx(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeStatx(dirfd.toInt(), pathname.rawAddress.toInt(), flags.toInt(), mask.toInt(), statxbuf.rawAddress.toInt()).toCInt()
