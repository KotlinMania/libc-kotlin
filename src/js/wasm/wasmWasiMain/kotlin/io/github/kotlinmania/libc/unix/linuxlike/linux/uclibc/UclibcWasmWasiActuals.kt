@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcGettimeofday")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcPtrace")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcPtrace(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    wasiLibcUnixLinuxlikeLinuxUclibcPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcSendmmsg")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcRecvmmsg")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcOpenpty")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcForkpty")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixLinuxlikeLinuxUclibcForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcGetnameinfo")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcPwritev")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikeLinuxUclibcPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcPreadv")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikeLinuxUclibcPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcSethostid")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcSethostid(p0: Long): Int

public actual fun sethostid(hostid: CLong): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcSethostid(hostid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcFanotifyMark")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcFanotifyMark(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong(), dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcGetrlimit64")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcGetrlimit64(p0: Long, p1: Int): Int

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcGetrlimit64(resource.toLong(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcSetrlimit64")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcSetrlimit64(p0: Long, p1: Int): Int

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcSetrlimit64(resource.toLong(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcGetrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcGetrlimit(p0: Long, p1: Int): Int

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcGetrlimit(resource.toLong(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcSetrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcSetrlimit(p0: Long, p1: Int): Int

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcSetrlimit(resource.toLong(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcGetpriority")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcSetpriority")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcGetauxval")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcGetauxval(p0: Long): Long

public actual fun getauxval(type: CUlong): CUlong =
    wasiLibcUnixLinuxlikeLinuxUclibcGetauxval(type.toLong()).toULong().toCUlong()
