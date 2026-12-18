@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.new.netbsd.sys.types.CpuidT
import io.github.kotlinmania.libc.unix.FILE
import io.github.kotlinmania.libc.unix.IntmaxT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UintmaxT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LwpidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MqdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.TimerT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.ClockidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdClockNanosleep")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdReallocarr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdReallocarr(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarr(ptr: MutPtr, number: SizeT, size: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdReallocarr(ptr.rawAddress.toInt(), number.toLong(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdChflags")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdChflags(p0: Int, p1: Long): Int

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdChflags(path.rawAddress.toInt(), flags.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFchflags")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFchflags(p0: Int, p1: Long): Int

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdFchflags(fd.toInt(), flags.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLchflags")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLchflags(p0: Int, p1: Long): Int

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLchflags(path.rawAddress.toInt(), flags.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrListFd")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrListFd(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun extattrListFd(fd: CInt, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrListFd(fd.toInt(), attrnamespace.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrListFile")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrListFile(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun extattrListFile(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrListFile(path.rawAddress.toInt(), attrnamespace.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrListLink")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrListLink(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun extattrListLink(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrListLink(path.rawAddress.toInt(), attrnamespace.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(p0: Int, p1: Int, p2: Int): Int

public actual fun extattrDeleteFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(p0: Int, p1: Int, p2: Int): Int

public actual fun extattrDeleteFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(p0: Int, p1: Int, p2: Int): Int

public actual fun extattrDeleteLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrGetFd")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrGetFd(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrGetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrGetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrGetFile")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrGetFile(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrGetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrGetFile(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrGetLink")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrGetLink(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrGetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrGetLink(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(p0: Int, p1: Int): Int

public actual fun extattrNamespaceToString(attrnamespace: CInt, string: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(attrnamespace.toInt(), string.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrSetFd")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrSetFd(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun extattrSetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrSetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrSetFile")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrSetFile(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun extattrSetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrSetFile(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrSetLink")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrSetLink(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun extattrSetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrSetLink(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(p0: Int, p1: Int): Int

public actual fun extattrStringToNamespace(string: ConstPtr, attrnamespace: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(string.rawAddress.toInt(), attrnamespace.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdOpenpty")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdForkpty")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixBsdNetbsdlikeNetbsdForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPtsnameR")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLutimes")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGettimeofday")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetnameinfo")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMprotect")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSysctl")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSysctl(name.rawAddress.toInt(), namelen.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSysctlbyname")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSysctlbyname(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSysctlbyname(name.rawAddress.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSysctlnametomib")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSysctlnametomib(p0: Int, p1: Int, p2: Int): Int

public actual fun sysctlnametomib(sname: ConstPtr, name: MutPtr, namelenp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSysctlnametomib(sname.rawAddress.toInt(), name.rawAddress.toInt(), namelenp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdKevent")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdKevent(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long, p5: Int): Int

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: SizeT, eventlist: MutPtr, nevents: SizeT, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdKevent(kq.toInt(), changelist.rawAddress.toInt(), nchanges.toLong(), eventlist.rawAddress.toInt(), nevents.toLong(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMount")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMount(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr, size: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMount(src.rawAddress.toInt(), target.rawAddress.toInt(), flags.toInt(), data.rawAddress.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqOpen")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqClose")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqClose(mqd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqGetattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqGetattr(mqd.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqNotify")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqNotify(p0: Int, p1: Int): Int

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqNotify(mqd.rawAddress.toInt(), notification.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqReceive")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqReceive(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqSend")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqSend(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqSetattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqSetattr(mqd.rawAddress.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqTimedreceive")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqTimedreceive(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqTimedsend")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqTimedsend(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMqUnlink")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPtrace")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPtrace(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPtrace(request.toInt(), pid, addr.rawAddress.toInt(), data.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdUtrace")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdUtrace(p0: Int, p1: Int, p2: Long): Int

public actual fun utrace(label: ConstPtr, addr: MutPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdUtrace(label.rawAddress.toInt(), addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(p0: Long, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(t: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(t.toLong(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetnameNp(t: PthreadT, name: ConstPtr, arg: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(t.toLong(), name.rawAddress.toInt(), arg.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(p0: Long, p1: Int): Int

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(thread.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(p0: Long, p1: Int): Int

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(native.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadGetaffinityNp(thread: PthreadT, size: SizeT, set: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(thread.toLong(), size.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadSetaffinityNp(thread: PthreadT, size: SizeT, set: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(thread.toLong(), size.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetCreate")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetCreate(): Int

public actual fun cpusetCreate(): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdCpusetCreate().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetDestroy")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetDestroy(p0: Int)

public actual fun cpusetDestroy(set: MutPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdCpusetDestroy(set.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetClr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetClr(p0: Long, p1: Int): Int

public actual fun cpusetClr(cpu: CpuidT, set: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdCpusetClr(cpu.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetSet")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetSet(p0: Long, p1: Int): Int

public actual fun cpusetSet(cpu: CpuidT, set: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdCpusetSet(cpu.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetIsset")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetIsset(p0: Long, p1: Int): Int

public actual fun cpusetIsset(cpu: CpuidT, set: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdCpusetIsset(cpu.toLong(), set.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetSize")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetSize(p0: Int): Long

public actual fun cpusetSize(set: ConstPtr): SizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdCpusetSize(set.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdCpusetZero")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdCpusetZero(p0: Int)

public actual fun cpusetZero(set: MutPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdCpusetZero(set.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSigtimedwait")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSigtimedwait(p0: Int, p1: Int, p2: Int): Int

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSigtimedwait(set.rawAddress.toInt(), info.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSigwaitinfo")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSigwaitinfo(p0: Int, p1: Int): Int

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSigwaitinfo(set.rawAddress.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdDuplocale")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFreelocale")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixBsdNetbsdlikeNetbsdFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLocaleconvL")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLocaleconvL(p0: Int): Int

public actual fun localeconvL(loc: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdLocaleconvL(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdNewlocale")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSettimeofday")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdDup3")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdKqueue1")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdKqueue1(p0: Int): Int

public actual fun kqueue1(flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdKqueue1(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLwpSelf")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLwpSelf(): Int

public actual fun lwpSelf(): LwpidT =
    wasiLibcUnixBsdNetbsdlikeNetbsdLwpSelf()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMemmem")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdDlIteratePhdr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdDlauxinfo")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdDlauxinfo(): Int

public actual fun dlauxinfo(): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdDlauxinfo().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdIconvOpen")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdIconvOpen(p0: Int, p1: Int): Int

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdIconvOpen(tocode.rawAddress.toInt(), fromcode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdIconv")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdIconv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Long

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdIconv(cd.rawAddress.toInt(), inbuf.rawAddress.toInt(), inbytesleft.rawAddress.toInt(), outbuf.rawAddress.toInt(), outbytesleft.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdIconvClose")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdIconvClose(p0: Int): Int

public actual fun iconvClose(cd: IconvT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdIconvClose(cd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerCreate")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerCreate(clockid.toInt(), sevp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerDelete")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerDelete(p0: Int): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerDelete(timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerGetoverrun")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(p0: Int): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerGettime")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerGettime(p0: Int, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerGettime(timerid.rawAddress.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerSettime")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerSettime(timerid.rawAddress.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdDlvsym")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdDlvsym(p0: Int, p1: Int, p2: Int): Int

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdDlvsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt(), version.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdExplicitMemset")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdExplicitMemset(p0: Int, p1: Int, p2: Long)

public actual fun explicitMemset(b: MutPtr, c: CInt, len: SizeT) {
    wasiLibcUnixBsdNetbsdlikeNetbsdExplicitMemset(b.rawAddress.toInt(), c.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdConsttimeMemequal")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(p0: Int, p1: Int, p2: Long): Int

public actual fun consttimeMemequal(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(a.rawAddress.toInt(), b.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSetproctitle")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSetproctitle(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long)

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixBsdNetbsdlikeNetbsdSetproctitle(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdMremap")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdMremap(p0: Int, p1: Long, p2: Int, p3: Long, p4: Int): Int

public actual fun mremap(oldp: MutPtr, oldsize: SizeT, newp: MutPtr, newsize: SizeT, flags: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdMremap(oldp.rawAddress.toInt(), oldsize.toLong(), newp.rawAddress.toInt(), newsize.toLong(), flags.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(p0: Int, p1: Int): Int

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(pid, t.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSchedSetparam")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSchedGetparam")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSchedGetscheduler")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSchedSetscheduler")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdPollts")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdPollts(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pollts(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdPollts(fds.rawAddress.toInt(), nfds.toInt(), ts.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetrandom")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdReboot")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdReboot(p0: Int, p1: Int): Int

public actual fun reboot(mode: CInt, bootstr: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdReboot(mode.toInt(), bootstr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLwpPark")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLwpPark(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun lwpPark(clock: ClockidT, flags: CInt, ts: ConstPtr, unpark: LwpidT, hint: ConstPtr, unparkhint: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLwpPark(clock.toInt(), flags.toInt(), ts.rawAddress.toInt(), unpark, hint.rawAddress.toInt(), unparkhint.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLwpUnpark")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLwpUnpark(p0: Int, p1: Int): Int

public actual fun lwpUnpark(lwp: LwpidT, hint: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLwpUnpark(lwp, hint.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLwpUnparkAll")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(p0: Int, p1: Long, p2: Int): Int

public actual fun lwpUnparkAll(targets: ConstPtr, ntargets: SizeT, hint: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(targets.rawAddress.toInt(), ntargets.toLong(), hint.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetmntinfo")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetmntinfo(p0: Int, p1: Int): Int

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetmntinfo(mntbufp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetvfsstat")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetvfsstat(p0: Int, p1: Long, p2: Int): Int

public actual fun getvfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetvfsstat(buf.rawAddress.toInt(), bufsize.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEventfd")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(value: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdEventfd(value.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEventfdRead")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEventfdRead(p0: Int, p1: Int): Int

public actual fun eventfdRead(efd: CInt, valp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdEventfdRead(efd.toInt(), valp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEventfdWrite")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEventfdWrite(p0: Int, p1: Long): Int

public actual fun eventfdWrite(efd: CInt, value: EventfdT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdEventfdWrite(efd.toInt(), value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerfdCreate")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerfdCreate(p0: Int, p1: Int): Int

public actual fun timerfdCreate(clockid: ClockidT, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerfdGettime")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerfdGettime(p0: Int, p1: Int): Int

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerfdGettime(fd.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdTimerfdSettime")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdTimerfdSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdQsortR")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdQsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdQsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioRead")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioWrite")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioFsync")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioError")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioReturn")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioSuspend")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdAioCancel")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLioListio")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetpwentR")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetpwentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetpwentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetgrentR")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetgrentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetgrentR(grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEfopen")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEfopen(p0: Int, p1: Int): Int

public actual fun efopen(p: ConstPtr, m: ConstPtr): FILE =
    FILE(wasiLibcUnixBsdNetbsdlikeNetbsdEfopen(p.rawAddress.toInt(), m.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEmalloc")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEmalloc(p0: Long): Int

public actual fun emalloc(n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdEmalloc(n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEcalloc")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEcalloc(p0: Long, p1: Long): Int

public actual fun ecalloc(n: SizeT, c: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdEcalloc(n.toLong(), c.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdErealloc")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdErealloc(p0: Int, p1: Long): Int

public actual fun erealloc(p: MutPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdErealloc(p.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEreallocarr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEreallocarr(p0: Int, p1: Long, p2: Long)

public actual fun ereallocarr(p: MutPtr, n: SizeT, s: SizeT) {
    wasiLibcUnixBsdNetbsdlikeNetbsdEreallocarr(p.rawAddress.toInt(), n.toLong(), s.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEstrdup")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEstrdup(p0: Int): Int

public actual fun estrdup(s: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdEstrdup(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEstrndup")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEstrndup(p0: Int, p1: Long): Int

public actual fun estrndup(s: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdEstrndup(s.rawAddress.toInt(), len.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEstrlcpy")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEstrlcpy(p0: Int, p1: Int, p2: Long): Long

public actual fun estrlcpy(dst: MutPtr, src: ConstPtr, len: SizeT): SizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdEstrlcpy(dst.rawAddress.toInt(), src.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEstrlcat")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEstrlcat(p0: Int, p1: Int, p2: Long): Long

public actual fun estrlcat(dst: MutPtr, src: ConstPtr, len: SizeT): SizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdEstrlcat(dst.rawAddress.toInt(), src.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEstrtoi")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEstrtoi(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun estrtoi(nptr: ConstPtr, base: CInt, lo: IntmaxT, hi: IntmaxT): IntmaxT =
    wasiLibcUnixBsdNetbsdlikeNetbsdEstrtoi(nptr.rawAddress.toInt(), base.toInt(), lo, hi)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEstrtou")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEstrtou(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun estrtou(nptr: ConstPtr, base: CInt, lo: UintmaxT, hi: UintmaxT): UintmaxT =
    wasiLibcUnixBsdNetbsdlikeNetbsdEstrtou(nptr.rawAddress.toInt(), base.toInt(), lo.toLong(), hi.toLong()).toULong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEasprintf")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEasprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun easprintf(string: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdEasprintf(string.rawAddress.toInt(), fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEvasprintf")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEvasprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun evasprintf(string: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdEvasprintf(string.rawAddress.toInt(), fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdEsetfunc")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdEsetfunc(p0: Int): Int

public actual fun esetfunc(cb: CFnPtr?): CFnPtr? =
    (wasiLibcUnixBsdNetbsdlikeNetbsdEsetfunc((cb?.rawAddress ?: 0L).toInt()).toUInt().toLong()).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSecurePath")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSecurePath(p0: Int): Int

public actual fun securePath(path: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSecurePath(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSnprintb")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSnprintb(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun snprintb(buf: MutPtr, buflen: SizeT, fmt: ConstPtr, value: ULong): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSnprintb(buf.rawAddress.toInt(), buflen.toLong(), fmt.rawAddress.toInt(), value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSnprintbM")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSnprintbM(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long): Int

public actual fun snprintbM(buf: MutPtr, buflen: SizeT, fmt: ConstPtr, value: ULong, max: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSnprintbM(buf.rawAddress.toInt(), buflen.toLong(), fmt.rawAddress.toInt(), value.toLong(), max.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetbootfile")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetbootfile(): Int

public actual fun getbootfile(): ConstPtr =
    ConstPtr(wasiLibcUnixBsdNetbsdlikeNetbsdGetbootfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetbyteorder")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetbyteorder(): Int

public actual fun getbyteorder(): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetbyteorder().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetdiskrawname")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetdiskrawname(p0: Int, p1: Long, p2: Int): Int

public actual fun getdiskrawname(buf: MutPtr, buflen: SizeT, name: ConstPtr): ConstPtr =
    ConstPtr(wasiLibcUnixBsdNetbsdlikeNetbsdGetdiskrawname(buf.rawAddress.toInt(), buflen.toLong(), name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetdiskcookedname")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(p0: Int, p1: Long, p2: Int): Int

public actual fun getdiskcookedname(buf: MutPtr, buflen: SizeT, name: ConstPtr): ConstPtr =
    ConstPtr(wasiLibcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(buf.rawAddress.toInt(), buflen.toLong(), name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetfsspecname")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetfsspecname(p0: Int, p1: Long, p2: Int): Int

public actual fun getfsspecname(buf: MutPtr, buflen: SizeT, spec: ConstPtr): ConstPtr =
    ConstPtr(wasiLibcUnixBsdNetbsdlikeNetbsdGetfsspecname(buf.rawAddress.toInt(), buflen.toLong(), spec.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdStrpct")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdStrpct(p0: Int, p1: Long, p2: Long, p3: Long, p4: Long): Int

public actual fun strpct(buf: MutPtr, bufsiz: SizeT, numerator: UintmaxT, denominator: UintmaxT, precision: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdStrpct(buf.rawAddress.toInt(), bufsiz.toLong(), numerator.toLong(), denominator.toLong(), precision.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdStrspct")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdStrspct(p0: Int, p1: Long, p2: Long, p3: Long, p4: Long): Int

public actual fun strspct(buf: MutPtr, bufsiz: SizeT, numerator: IntmaxT, denominator: IntmaxT, precision: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdStrspct(buf.rawAddress.toInt(), bufsiz.toLong(), numerator, denominator, precision.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLogin")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLogin(p0: Int)

public actual fun login(ut: ConstPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdLogin(ut.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLoginx")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLoginx(p0: Int)

public actual fun loginx(ut: ConstPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdLoginx(ut.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLogout")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLogout(p0: Int)

public actual fun logout(line: ConstPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdLogout(line.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLogoutx")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLogoutx(p0: Int, p1: Int, p2: Int)

public actual fun logoutx(line: ConstPtr, status: CInt, tpe: CInt) {
    wasiLibcUnixBsdNetbsdlikeNetbsdLogoutx(line.rawAddress.toInt(), status.toInt(), tpe.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLogwtmp")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLogwtmp(p0: Int, p1: Int, p2: Int)

public actual fun logwtmp(line: ConstPtr, name: ConstPtr, host: ConstPtr) {
    wasiLibcUnixBsdNetbsdlikeNetbsdLogwtmp(line.rawAddress.toInt(), name.rawAddress.toInt(), host.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLogwtmpx")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLogwtmpx(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int)

public actual fun logwtmpx(line: ConstPtr, name: ConstPtr, host: ConstPtr, status: CInt, tpe: CInt) {
    wasiLibcUnixBsdNetbsdlikeNetbsdLogwtmpx(line.rawAddress.toInt(), name.rawAddress.toInt(), host.rawAddress.toInt(), status.toInt(), tpe.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdGetxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdGetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdGetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLgetxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdLgetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFgetxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFgetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdFgetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdSetxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdSetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdSetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLsetxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLsetxattr(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLsetxattr(path.rawAddress.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFsetxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFsetxattr(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdFsetxattr(filedes.toInt(), name.rawAddress.toInt(), value.rawAddress.toInt(), size.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdListxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdListxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdListxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLlistxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdLlistxattr(path.rawAddress.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFlistxattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFlistxattr(p0: Int, p1: Int, p2: Long): Long

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdFlistxattr(filedes.toInt(), list.rawAddress.toInt(), size.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdRemovexattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdRemovexattr(p0: Int, p1: Int): Int

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdRemovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdLremovexattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdLremovexattr(p0: Int, p1: Int): Int

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdLremovexattr(path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFremovexattr")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFremovexattr(p0: Int, p1: Int, p2: Int): Int

public actual fun fremovexattr(fd: CInt, path: ConstPtr, name: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdFremovexattr(fd.toInt(), path.rawAddress.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdStringToFlags")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdStringToFlags(p0: Int, p1: Int, p2: Int): Int

public actual fun stringToFlags(stringP: MutPtr, setp: MutPtr, clrp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdStringToFlags(stringP.rawAddress.toInt(), setp.rawAddress.toInt(), clrp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdFlagsToString")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdFlagsToString(p0: Long, p1: Int): Int

public actual fun flagsToString(flags: CUlong, def: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdFlagsToString(flags.toLong(), def.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(p0: Int, p1: Int): Int

public actual fun kinfoGetvmmap(pid: PidT, cntp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(pid, cntp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdBacktrace")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdBacktrace(p0: Int, p1: Long): Long

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    wasiLibcUnixBsdNetbsdlikeNetbsdBacktrace(addrlist.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdBacktraceSymbols")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(p0: Int, p1: Long): Int

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(addrlist.rawAddress.toInt(), len.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(p0: Int, p1: Long, p2: Int): Int

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(addrlist.rawAddress.toInt(), len.toLong(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(p0: Int, p1: Long, p2: Int): Int

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(addrlist.rawAddress.toInt(), len.toLong(), fmt.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt")
private external fun wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun backtraceSymbolsFdFmt(addrlist: ConstPtr, len: SizeT, fd: CInt, fmt: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(addrlist.rawAddress.toInt(), len.toLong(), fd.toInt(), fmt.rawAddress.toInt()).toCInt()
