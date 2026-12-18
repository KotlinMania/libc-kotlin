@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.get
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetSYSPAGEPTR")
private external fun wasiLibcUnixNtoGetSYSPAGEPTR(): Int

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetSYSPAGEPTR")
private external fun wasiLibcUnixNtoSetSYSPAGEPTR(p0: Int)

public actual var SYSPAGE_PTR: MutPtr
    get() = MutPtr(wasiLibcUnixNtoGetSYSPAGEPTR().toUInt().toLong())
    set(value) {
        wasiLibcUnixNtoSetSYSPAGEPTR(value.rawAddress.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetAtexitExternDSOHANDLE")
private external fun wasiLibcUnixNtoGetAtexitExternDSOHANDLE(): Int

internal actual val atexitExternDSO_HANDLE: MutPtr
    get() = MutPtr(wasiLibcUnixNtoGetAtexitExternDSOHANDLE().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSendmmsg")
private external fun wasiLibcUnixNtoSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    wasiLibcUnixNtoSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRecvmmsg")
private external fun wasiLibcUnixNtoRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    wasiLibcUnixNtoRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemDestroy")
private external fun wasiLibcUnixNtoSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixNtoSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemInit")
private external fun wasiLibcUnixNtoSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixNtoSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoFdatasync")
private external fun wasiLibcUnixNtoFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixNtoFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetpriority")
private external fun wasiLibcUnixNtoGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixNtoGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetpriority")
private external fun wasiLibcUnixNtoSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixNtoSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMkfifoat")
private external fun wasiLibcUnixNtoMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixNtoMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMknodat")
private external fun wasiLibcUnixNtoMknodat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mknodat(fd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixNtoMknodat(fd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoClockGetres")
private external fun wasiLibcUnixNtoClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixNtoClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoClockGettime")
private external fun wasiLibcUnixNtoClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixNtoClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoClockSettime")
private external fun wasiLibcUnixNtoClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixNtoClockSettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoClockGetcpuclockid")
private external fun wasiLibcUnixNtoClockGetcpuclockid(p0: Int, p1: Int): Int

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasiLibcUnixNtoClockGetcpuclockid(pid, clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadAttrGetstack")
private external fun wasiLibcUnixNtoPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixNtoPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMemalign")
private external fun wasiLibcUnixNtoMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixNtoMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetgroups")
private external fun wasiLibcUnixNtoSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasiLibcUnixNtoSetgroups(ngroups.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixFadvise")
private external fun wasiLibcUnixNtoPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasiLibcUnixNtoPosixFadvise(fd.toInt(), offset, len, advise.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoFutimens")
private external fun wasiLibcUnixNtoFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixNtoFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoNlLanginfo")
private external fun wasiLibcUnixNtoNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixNtoNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoUtimensat")
private external fun wasiLibcUnixNtoUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixNtoUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadCondattrGetclock")
private external fun wasiLibcUnixNtoPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixNtoPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadCondattrSetclock")
private external fun wasiLibcUnixNtoPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixNtoPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadCondattrSetpshared")
private external fun wasiLibcUnixNtoPthreadCondattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixNtoPthreadCondattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadMutexattrSetpshared")
private external fun wasiLibcUnixNtoPthreadMutexattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixNtoPthreadMutexattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadRwlockattrGetpshared")
private external fun wasiLibcUnixNtoPthreadRwlockattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetpshared(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixNtoPthreadRwlockattrGetpshared(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadRwlockattrSetpshared")
private external fun wasiLibcUnixNtoPthreadRwlockattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetpshared(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixNtoPthreadRwlockattrSetpshared(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPtsnameR")
private external fun wasiLibcUnixNtoPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixNtoPtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoClearenv")
private external fun wasiLibcUnixNtoClearenv(): Int

public actual fun clearenv(): CInt =
    wasiLibcUnixNtoClearenv().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoWaitid")
private external fun wasiLibcUnixNtoWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixNtoWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoWait4")
private external fun wasiLibcUnixNtoWait4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasiLibcUnixNtoWait4(pid, status.rawAddress.toInt(), options.toInt(), rusage.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoExecvpe")
private external fun wasiLibcUnixNtoExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixNtoExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetifaddrs")
private external fun wasiLibcUnixNtoGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcUnixNtoGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoFreeifaddrs")
private external fun wasiLibcUnixNtoFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcUnixNtoFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoBind")
private external fun wasiLibcUnixNtoBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixNtoBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoWritev")
private external fun wasiLibcUnixNtoWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixNtoWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoReadv")
private external fun wasiLibcUnixNtoReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixNtoReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSendmsg")
private external fun wasiLibcUnixNtoSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixNtoSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRecvmsg")
private external fun wasiLibcUnixNtoRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixNtoRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoOpenpty")
private external fun wasiLibcUnixNtoOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixNtoOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoForkpty")
private external fun wasiLibcUnixNtoForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixNtoForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoLoginTty")
private external fun wasiLibcUnixNtoLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixNtoLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoUname")
private external fun wasiLibcUnixNtoUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixNtoUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetpeereid")
private external fun wasiLibcUnixNtoGetpeereid(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeereid(socket: CInt, euid: MutPtr, egid: MutPtr): CInt =
    wasiLibcUnixNtoGetpeereid(socket.toInt(), euid.rawAddress.toInt(), egid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoStrerrorR")
private external fun wasiLibcUnixNtoStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixNtoStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAbs")
private external fun wasiLibcUnixNtoAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixNtoAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoLabs")
private external fun wasiLibcUnixNtoLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixNtoLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRand")
private external fun wasiLibcUnixNtoRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixNtoRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSrand")
private external fun wasiLibcUnixNtoSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixNtoSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetpwent")
private external fun wasiLibcUnixNtoSetpwent()

public actual fun setpwent() {
    wasiLibcUnixNtoSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoEndpwent")
private external fun wasiLibcUnixNtoEndpwent()

public actual fun endpwent() {
    wasiLibcUnixNtoEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetpwent")
private external fun wasiLibcUnixNtoGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixNtoGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetgrent")
private external fun wasiLibcUnixNtoSetgrent()

public actual fun setgrent() {
    wasiLibcUnixNtoSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoEndgrent")
private external fun wasiLibcUnixNtoEndgrent()

public actual fun endgrent() {
    wasiLibcUnixNtoEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetgrent")
private external fun wasiLibcUnixNtoGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixNtoGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetspent")
private external fun wasiLibcUnixNtoSetspent()

public actual fun setspent() {
    wasiLibcUnixNtoSetspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoEndspent")
private external fun wasiLibcUnixNtoEndspent()

public actual fun endspent() {
    wasiLibcUnixNtoEndspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoShmOpen")
private external fun wasiLibcUnixNtoShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixNtoShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoFtok")
private external fun wasiLibcUnixNtoFtok(p0: Int, p1: Int): Int

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasiLibcUnixNtoFtok(pathname.rawAddress.toInt(), projId.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMprotect")
private external fun wasiLibcUnixNtoMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixNtoMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixFallocate")
private external fun wasiLibcUnixNtoPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixNtoPosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMkostemp")
private external fun wasiLibcUnixNtoMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasiLibcUnixNtoMkostemp(template.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMkostemps")
private external fun wasiLibcUnixNtoMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasiLibcUnixNtoMkostemps(template.rawAddress.toInt(), suffixlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSigtimedwait")
private external fun wasiLibcUnixNtoSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixNtoSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSigwaitinfo")
private external fun wasiLibcUnixNtoSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixNtoSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSetschedprio")
private external fun wasiLibcUnixNtoPthreadSetschedprio(p0: Int, p1: Int): Int

public actual fun pthreadSetschedprio(native: PthreadT, priority: CInt): CInt =
    wasiLibcUnixNtoPthreadSetschedprio(native.toInt(), priority.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoIfNameindex")
private external fun wasiLibcUnixNtoIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixNtoIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoIfFreenameindex")
private external fun wasiLibcUnixNtoIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixNtoIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGlob")
private external fun wasiLibcUnixNtoGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixNtoGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGlobfree")
private external fun wasiLibcUnixNtoGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixNtoGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixMadvise")
private external fun wasiLibcUnixNtoPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixNtoPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoShmUnlink")
private external fun wasiLibcUnixNtoShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixNtoShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSeekdir")
private external fun wasiLibcUnixNtoSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixNtoSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoTelldir")
private external fun wasiLibcUnixNtoTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixNtoTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMsync")
private external fun wasiLibcUnixNtoMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixNtoMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRecvfrom")
private external fun wasiLibcUnixNtoRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixNtoRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMkstemps")
private external fun wasiLibcUnixNtoMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixNtoMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetdomainname")
private external fun wasiLibcUnixNtoGetdomainname(p0: Int, p1: Long): Int

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixNtoGetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetdomainname")
private external fun wasiLibcUnixNtoSetdomainname(p0: Int, p1: Long): Int

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixNtoSetdomainname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSync")
private external fun wasiLibcUnixNtoSync()

public actual fun sync() {
    wasiLibcUnixNtoSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadGetschedparam")
private external fun wasiLibcUnixNtoPthreadGetschedparam(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixNtoPthreadGetschedparam(native.toInt(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoUmount")
private external fun wasiLibcUnixNtoUmount(p0: Int, p1: Int): Int

public actual fun umount(target: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixNtoUmount(target.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedGetPriorityMax")
private external fun wasiLibcUnixNtoSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixNtoSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSettimeofday")
private external fun wasiLibcUnixNtoSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixNtoSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedRrGetInterval")
private external fun wasiLibcUnixNtoSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    wasiLibcUnixNtoSchedRrGetInterval(pid, tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemTimedwait")
private external fun wasiLibcUnixNtoSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixNtoSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemGetvalue")
private external fun wasiLibcUnixNtoSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixNtoSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedSetparam")
private external fun wasiLibcUnixNtoSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixNtoSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMount")
private external fun wasiLibcUnixNtoMount(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun mount(specialDevice: ConstPtr, mountDirectory: ConstPtr, flags: CInt, mountType: ConstPtr, mountData: ConstPtr, mountDatalen: CInt): CInt =
    wasiLibcUnixNtoMount(specialDevice.rawAddress.toInt(), mountDirectory.rawAddress.toInt(), flags.toInt(), mountType.rawAddress.toInt(), mountData.rawAddress.toInt(), mountDatalen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedGetparam")
private external fun wasiLibcUnixNtoSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixNtoSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadMutexConsistent")
private external fun wasiLibcUnixNtoPthreadMutexConsistent(p0: Int): Int

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasiLibcUnixNtoPthreadMutexConsistent(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadMutexTimedlock")
private external fun wasiLibcUnixNtoPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixNtoPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSpinInit")
private external fun wasiLibcUnixNtoPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixNtoPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSpinDestroy")
private external fun wasiLibcUnixNtoPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixNtoPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSpinLock")
private external fun wasiLibcUnixNtoPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixNtoPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSpinTrylock")
private external fun wasiLibcUnixNtoPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixNtoPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSpinUnlock")
private external fun wasiLibcUnixNtoPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixNtoPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierattrInit")
private external fun wasiLibcUnixNtoPthreadBarrierattrInit(p0: Int): Int

public actual fun pthreadBarrierattrInit(attr: MutPtr): CInt =
    wasiLibcUnixNtoPthreadBarrierattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierattrDestroy")
private external fun wasiLibcUnixNtoPthreadBarrierattrDestroy(p0: Int): Int

public actual fun pthreadBarrierattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixNtoPthreadBarrierattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierattrGetpshared")
private external fun wasiLibcUnixNtoPthreadBarrierattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixNtoPthreadBarrierattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierattrSetpshared")
private external fun wasiLibcUnixNtoPthreadBarrierattrSetpshared(p0: Int, p1: Int): Int

public actual fun pthreadBarrierattrSetpshared(attr: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixNtoPthreadBarrierattrSetpshared(attr.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierInit")
private external fun wasiLibcUnixNtoPthreadBarrierInit(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadBarrierInit(barrier: MutPtr, attr: ConstPtr, count: CUint): CInt =
    wasiLibcUnixNtoPthreadBarrierInit(barrier.rawAddress.toInt(), attr.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierDestroy")
private external fun wasiLibcUnixNtoPthreadBarrierDestroy(p0: Int): Int

public actual fun pthreadBarrierDestroy(barrier: MutPtr): CInt =
    wasiLibcUnixNtoPthreadBarrierDestroy(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadBarrierWait")
private external fun wasiLibcUnixNtoPthreadBarrierWait(p0: Int): Int

public actual fun pthreadBarrierWait(barrier: MutPtr): CInt =
    wasiLibcUnixNtoPthreadBarrierWait(barrier.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedGetscheduler")
private external fun wasiLibcUnixNtoSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixNtoSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoClockNanosleep")
private external fun wasiLibcUnixNtoClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixNtoClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadAttrGetguardsize")
private external fun wasiLibcUnixNtoPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixNtoPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadAttrSetguardsize")
private external fun wasiLibcUnixNtoPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixNtoPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSethostname")
private external fun wasiLibcUnixNtoSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixNtoSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedGetPriorityMin")
private external fun wasiLibcUnixNtoSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixNtoSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadCondattrGetpshared")
private external fun wasiLibcUnixNtoPthreadCondattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixNtoPthreadCondattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSetschedparam")
private external fun wasiLibcUnixNtoPthreadSetschedparam(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixNtoPthreadSetschedparam(native.toInt(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSchedSetscheduler")
private external fun wasiLibcUnixNtoSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixNtoSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSigsuspend")
private external fun wasiLibcUnixNtoSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixNtoSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetgrgidR")
private external fun wasiLibcUnixNtoGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNtoGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemClose")
private external fun wasiLibcUnixNtoSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixNtoSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetdtablesize")
private external fun wasiLibcUnixNtoGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixNtoGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetgrnamR")
private external fun wasiLibcUnixNtoGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNtoGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoInitgroups")
private external fun wasiLibcUnixNtoInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasiLibcUnixNtoInitgroups(user.rawAddress.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSigmask")
private external fun wasiLibcUnixNtoPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixNtoPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemOpen")
private external fun wasiLibcUnixNtoSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixNtoSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetgrnam")
private external fun wasiLibcUnixNtoGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixNtoGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadCancel")
private external fun wasiLibcUnixNtoPthreadCancel(p0: Int): Int

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasiLibcUnixNtoPthreadCancel(thread.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadKill")
private external fun wasiLibcUnixNtoPthreadKill(p0: Int, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixNtoPthreadKill(thread.toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSemUnlink")
private external fun wasiLibcUnixNtoSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixNtoSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoDaemon")
private external fun wasiLibcUnixNtoDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixNtoDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetpwnamR")
private external fun wasiLibcUnixNtoGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNtoGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetpwuidR")
private external fun wasiLibcUnixNtoGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNtoGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSigwait")
private external fun wasiLibcUnixNtoSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixNtoSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadAtfork")
private external fun wasiLibcUnixNtoPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixNtoPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetgrgid")
private external fun wasiLibcUnixNtoGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixNtoGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetgrouplist")
private external fun wasiLibcUnixNtoGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixNtoGetgrouplist(user.rawAddress.toInt(), group.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadMutexattrGetpshared")
private external fun wasiLibcUnixNtoPthreadMutexattrGetpshared(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetpshared(attr: ConstPtr, pshared: MutPtr): CInt =
    wasiLibcUnixNtoPthreadMutexattrGetpshared(attr.rawAddress.toInt(), pshared.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadMutexattrGetrobust")
private external fun wasiLibcUnixNtoPthreadMutexattrGetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetrobust(attr: ConstPtr, robustness: MutPtr): CInt =
    wasiLibcUnixNtoPthreadMutexattrGetrobust(attr.rawAddress.toInt(), robustness.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadMutexattrSetrobust")
private external fun wasiLibcUnixNtoPthreadMutexattrSetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robustness: CInt): CInt =
    wasiLibcUnixNtoPthreadMutexattrSetrobust(attr.rawAddress.toInt(), robustness.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadCreate")
private external fun wasiLibcUnixNtoPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixNtoPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetitimer")
private external fun wasiLibcUnixNtoGetitimer(p0: Int, p1: Int): Int

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixNtoGetitimer(which.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetitimer")
private external fun wasiLibcUnixNtoSetitimer(p0: Int, p1: Int, p2: Int): Int

public actual fun setitimer(which: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    wasiLibcUnixNtoSetitimer(which.toInt(), value.rawAddress.toInt(), ovalue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawn")
private external fun wasiLibcUnixNtoPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixNtoPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnp")
private external fun wasiLibcUnixNtoPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixNtoPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrInit")
private external fun wasiLibcUnixNtoPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrDestroy")
private external fun wasiLibcUnixNtoPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixNtoPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixNtoPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixNtoPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, default: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixNtoPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, default: ConstPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), default.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrGetflags")
private external fun wasiLibcUnixNtoPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrSetflags")
private external fun wasiLibcUnixNtoPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixNtoPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixNtoPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixNtoPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, flags: PidT): CInt =
    wasiLibcUnixNtoPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), flags).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixNtoPosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixNtoPosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, flags: CInt): CInt =
    wasiLibcUnixNtoPosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrGetschedparam")
private external fun wasiLibcUnixNtoPosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnattrSetschedparam")
private external fun wasiLibcUnixNtoPosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixNtoPosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnFileActionsInit")
private external fun wasiLibcUnixNtoPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(actions: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnFileActionsInit(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixNtoPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(actions: MutPtr): CInt =
    wasiLibcUnixNtoPosixSpawnFileActionsDestroy(actions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixNtoPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(actions: MutPtr, fd: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixNtoPosixSpawnFileActionsAddopen(actions.rawAddress.toInt(), fd.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixNtoPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixNtoPosixSpawnFileActionsAddclose(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixNtoPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(actions: MutPtr, fd: CInt, newfd: CInt): CInt =
    wasiLibcUnixNtoPosixSpawnFileActionsAdddup2(actions.rawAddress.toInt(), fd.toInt(), newfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPopen")
private external fun wasiLibcUnixNtoPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixNtoPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoFaccessat")
private external fun wasiLibcUnixNtoFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixNtoFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoInotifyRmWatch")
private external fun wasiLibcUnixNtoInotifyRmWatch(p0: Int, p1: Int): Int

public actual fun inotifyRmWatch(fd: CInt, wd: CInt): CInt =
    wasiLibcUnixNtoInotifyRmWatch(fd.toInt(), wd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoInotifyInit")
private external fun wasiLibcUnixNtoInotifyInit(): Int

public actual fun inotifyInit(): CInt =
    wasiLibcUnixNtoInotifyInit().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoInotifyAddWatch")
private external fun wasiLibcUnixNtoInotifyAddWatch(p0: Int, p1: Int, p2: Int): Int

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    wasiLibcUnixNtoInotifyAddWatch(fd.toInt(), path.rawAddress.toInt(), mask.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGettid")
private external fun wasiLibcUnixNtoGettid(): Int

public actual fun gettid(): PidT =
    wasiLibcUnixNtoGettid()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadGetcpuclockid")
private external fun wasiLibcUnixNtoPthreadGetcpuclockid(p0: Int, p1: Int): Int

public actual fun pthreadGetcpuclockid(thread: PthreadT, clkId: MutPtr): CInt =
    wasiLibcUnixNtoPthreadGetcpuclockid(thread.toInt(), clkId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetnameinfo")
private external fun wasiLibcUnixNtoGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixNtoGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMallopt")
private external fun wasiLibcUnixNtoMallopt(p0: Int, p1: Long): Int

public actual fun mallopt(param: CInt, value: Long): CInt =
    wasiLibcUnixNtoMallopt(param.toInt(), value).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGettimeofday")
private external fun wasiLibcUnixNtoGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixNtoGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoCtermid")
private external fun wasiLibcUnixNtoCtermid(p0: Int): Int

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixNtoCtermid(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoIoctl")
private external fun wasiLibcUnixNtoIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixNtoIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMallinfo")
private external fun wasiLibcUnixNtoMallinfo(p0: Int)

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixNtoMallinfo(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetpwentR")
private external fun wasiLibcUnixNtoGetpwentR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, bufsize: CInt, result: MutPtr): CInt =
    wasiLibcUnixNtoGetpwentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), bufsize.toInt(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadGetnameNp")
private external fun wasiLibcUnixNtoPthreadGetnameNp(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: CInt): CInt =
    wasiLibcUnixNtoPthreadGetnameNp(thread.toInt(), name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoPthreadSetnameNp")
private external fun wasiLibcUnixNtoPthreadSetnameNp(p0: Int, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasiLibcUnixNtoPthreadSetnameNp(thread.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSysctl")
private external fun wasiLibcUnixNtoSysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(arg0: ConstPtr, arg1: CUint, arg2: MutPtr, arg3: MutPtr, arg4: ConstPtr, arg5: SizeT): CInt =
    wasiLibcUnixNtoSysctl(arg0.rawAddress.toInt(), arg1.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt(), arg4.rawAddress.toInt(), arg5.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetrlimit")
private external fun wasiLibcUnixNtoGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixNtoGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoSetrlimit")
private external fun wasiLibcUnixNtoSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlp: ConstPtr): CInt =
    wasiLibcUnixNtoSetrlimit(resource.toInt(), rlp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoLioListio")
private external fun wasiLibcUnixNtoLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, list: ConstPtr, nent: CInt, sig: MutPtr): CInt =
    wasiLibcUnixNtoLioListio(mode.toInt(), list.rawAddress.toInt(), nent.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoDlIteratePhdr")
private external fun wasiLibcUnixNtoDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixNtoDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMemsetS")
private external fun wasiLibcUnixNtoMemsetS(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memsetS(s: MutPtr, smax: SizeT, c: CInt, n: SizeT): CInt =
    wasiLibcUnixNtoMemsetS(s.rawAddress.toInt(), smax.toLong(), c.toInt(), n.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRegcomp")
private external fun wasiLibcUnixNtoRegcomp(p0: Int, p1: Int, p2: Int): Int

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasiLibcUnixNtoRegcomp(preg.rawAddress.toInt(), pattern.rawAddress.toInt(), cflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRegexec")
private external fun wasiLibcUnixNtoRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, str: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixNtoRegexec(preg.rawAddress.toInt(), str.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRegerror")
private external fun wasiLibcUnixNtoRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixNtoRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoRegfree")
private external fun wasiLibcUnixNtoRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixNtoRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoDirfd")
private external fun wasiLibcUnixNtoDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixNtoDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoDircntl")
private external fun wasiLibcUnixNtoDircntl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun dircntl(dir: MutPtr, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixNtoDircntl(dir.rawAddress.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioCancel")
private external fun wasiLibcUnixNtoAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixNtoAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioError")
private external fun wasiLibcUnixNtoAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixNtoAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioFsync")
private external fun wasiLibcUnixNtoAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(operation: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixNtoAioFsync(operation.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioRead")
private external fun wasiLibcUnixNtoAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixNtoAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioReturn")
private external fun wasiLibcUnixNtoAioReturn(p0: Int): Long

public actual fun aioReturn(aiocpb: MutPtr): SsizeT =
    wasiLibcUnixNtoAioReturn(aiocpb.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioSuspend")
private external fun wasiLibcUnixNtoAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(list: ConstPtr, nent: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixNtoAioSuspend(list.rawAddress.toInt(), nent.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAioWrite")
private external fun wasiLibcUnixNtoAioWrite(p0: Int): Int

public actual fun aioWrite(aiocpb: MutPtr): CInt =
    wasiLibcUnixNtoAioWrite(aiocpb.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqClose")
private external fun wasiLibcUnixNtoMqClose(p0: Int): Int

public actual fun mqClose(mqdes: MqdT): CInt =
    wasiLibcUnixNtoMqClose(mqdes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqGetattr")
private external fun wasiLibcUnixNtoMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqdes: MqdT, mqstat: MutPtr): CInt =
    wasiLibcUnixNtoMqGetattr(mqdes.toInt(), mqstat.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqNotify")
private external fun wasiLibcUnixNtoMqNotify(p0: Int, p1: Int): Int

public actual fun mqNotify(mqdes: MqdT, notification: ConstPtr): CInt =
    wasiLibcUnixNtoMqNotify(mqdes.toInt(), notification.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqOpen")
private external fun wasiLibcUnixNtoMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    wasiLibcUnixNtoMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqReceive")
private external fun wasiLibcUnixNtoMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixNtoMqReceive(mqdes.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqSend")
private external fun wasiLibcUnixNtoMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixNtoMqSend(mqdes.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqSetattr")
private external fun wasiLibcUnixNtoMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqdes: MqdT, mqstat: ConstPtr, omqstat: MutPtr): CInt =
    wasiLibcUnixNtoMqSetattr(mqdes.toInt(), mqstat.rawAddress.toInt(), omqstat.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqTimedreceive")
private external fun wasiLibcUnixNtoMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqdes: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixNtoMqTimedreceive(mqdes.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqTimedsend")
private external fun wasiLibcUnixNtoMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqdes: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixNtoMqTimedsend(mqdes.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMqUnlink")
private external fun wasiLibcUnixNtoMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixNtoMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNtoGetErrnoPtr")
private external fun wasiLibcUnixNtoGetErrnoPtr(): Int

public actual fun getErrnoPtr(): MutPtr =
    MutPtr(wasiLibcUnixNtoGetErrnoPtr().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNtoMyThreadExit")
private external fun wasiLibcUnixNtoMyThreadExit(p0: Int)

public actual fun myThreadExit(valuePtr: MutPtr) {
    wasiLibcUnixNtoMyThreadExit(valuePtr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNtoAtexitExternCxaAtexit")
private external fun wasiLibcUnixNtoAtexitExternCxaAtexit(p0: Int, p1: Int, p2: Int): Int

internal actual fun atexitExternCxaAtexit(cb1: CFnPtr, arg: MutPtr, dso: MutPtr): CInt =
    wasiLibcUnixNtoAtexitExternCxaAtexit(cb1.rawAddress.toInt(), arg.rawAddress.toInt(), dso.rawAddress.toInt()).toCInt()
