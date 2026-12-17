@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.MqdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuFgetspentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuFgetspentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuFgetspentR(fp.rawAddress.toInt(), spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSgetspentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSgetspentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuSgetspentR(s.rawAddress.toInt(), spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetspentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetspentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetspentR(spbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), spbufp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuQsortR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuQsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixLinuxlikeLinuxGnuQsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSendmmsg")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuRecvmmsg")
private external fun wasiLibcUnixLinuxlikeLinuxGnuRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetrlimit64")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetrlimit64(p0: Int, p1: Int): Int

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSetrlimit64")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSetrlimit64(p0: Int, p1: Int): Int

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuSetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSetrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPrlimit(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun prlimit(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPrlimit(pid, resource.toInt(), newLimit.rawAddress.toInt(), oldLimit.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPrlimit64")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPrlimit64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun prlimit64(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPrlimit64(pid, resource.toInt(), newLimit.rawAddress.toInt(), oldLimit.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuUtmpname")
private external fun wasiLibcUnixLinuxlikeLinuxGnuUtmpname(p0: Int): Int

public actual fun utmpname(file: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuUtmpname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuUtmpxname")
private external fun wasiLibcUnixLinuxlikeLinuxGnuUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetutxent")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetutxid")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetutxline")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPututxline")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSetutxent")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSetutxent()

public actual fun setutxent() {
    wasiLibcUnixLinuxlikeLinuxGnuSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuEndutxent")
private external fun wasiLibcUnixLinuxlikeLinuxGnuEndutxent()

public actual fun endutxent() {
    wasiLibcUnixLinuxlikeLinuxGnuEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetpt")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetpt(): Int

public actual fun getpt(): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetpt().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallopt")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallopt(p0: Int, p1: Int): Int

public actual fun mallopt(param: CInt, value: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuMallopt(param.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGettimeofday")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetentropy")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetrandom")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeLinuxGnuGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetauxval")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetauxval(p0: Long): Long

public actual fun getauxval(type: CUlong): CUlong =
    wasiLibcUnixLinuxlikeLinuxGnuGetauxval(type.toLong()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuAdjtimex")
private external fun wasiLibcUnixLinuxlikeLinuxGnuAdjtimex(p0: Int): Int

public actual fun adjtimex(buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuAdjtimex(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuNtpAdjtime")
private external fun wasiLibcUnixLinuxlikeLinuxGnuNtpAdjtime(p0: Int): Int

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuNtpAdjtime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuNtpGettime")
private external fun wasiLibcUnixLinuxlikeLinuxGnuNtpGettime(p0: Int): Int

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuNtpGettime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuClockAdjtime")
private external fun wasiLibcUnixLinuxlikeLinuxGnuClockAdjtime(p0: Int, p1: Int): Int

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuClockAdjtime(clkId.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuFanotifyMark")
private external fun wasiLibcUnixLinuxlikeLinuxGnuFanotifyMark(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong(), dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPreadv2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPreadv2(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Long

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxGnuPreadv2(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset, flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPwritev2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPwritev2(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Long

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxGnuPwritev2(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset, flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPreadv64v2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPreadv64v2(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Long

public actual fun preadv64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxGnuPreadv64v2(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset, flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPwritev64v2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPwritev64v2(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Long

public actual fun pwritev64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxGnuPwritev64v2(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset, flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuRenameat2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuRenameat2(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuRenameat2(olddirfd.toInt(), oldpath.rawAddress.toInt(), newdirfd.toInt(), newpath.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuExplicitBzero")
private external fun wasiLibcUnixLinuxlikeLinuxGnuExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasiLibcUnixLinuxlikeLinuxGnuExplicitBzero(s.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuReallocarray")
private external fun wasiLibcUnixLinuxlikeLinuxGnuReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuCtermid")
private external fun wasiLibcUnixLinuxlikeLinuxGnuCtermid(p0: Int): Int

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuCtermid(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuBacktrace")
private external fun wasiLibcUnixLinuxlikeLinuxGnuBacktrace(p0: Int, p1: Int): Int

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuBacktrace(buf.rawAddress.toInt(), sz.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuBacktraceSymbols")
private external fun wasiLibcUnixLinuxlikeLinuxGnuBacktraceSymbols(p0: Int, p1: Int): Int

public actual fun backtraceSymbols(buffer: ConstPtr, len: CInt): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuBacktraceSymbols(buffer.rawAddress.toInt(), len.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd")
private external fun wasiLibcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(p0: Int, p1: Int, p2: Int)

public actual fun backtraceSymbolsFd(buffer: ConstPtr, len: CInt, fd: CInt) {
    wasiLibcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(buffer.rawAddress.toInt(), len.toInt(), fd.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGlob64")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGlob64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGlob64(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGlobfree64")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGlobfree64(p0: Int)

public actual fun globfree64(pglob: MutPtr) {
    wasiLibcUnixLinuxlikeLinuxGnuGlobfree64(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPtrace")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPtrace(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    wasiLibcUnixLinuxlikeLinuxGnuPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(attr.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(attr.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetpriority")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSetpriority")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadSigqueue")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadSigqueue(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = wasiLibcUnixLinuxlikeLinuxGnuPthreadSigqueue(thread.toLong(), sig.toInt(), valueAddr.toInt()).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadTryjoinNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(p0: Long, p1: Int): Int

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(thread.toLong(), retval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(thread.toLong(), retval.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallinfo")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallinfo(p0: Int)

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixLinuxlikeLinuxGnuMallinfo(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallinfo2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallinfo2(p0: Int)

public actual fun mallinfo2(): Mallinfo2 {
    val kmRetLayout = Mallinfo2.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcUnixLinuxlikeLinuxGnuMallinfo2(kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallocStats")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallocStats()

public actual fun mallocStats() {
    wasiLibcUnixLinuxlikeLinuxGnuMallocStats()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallocInfo")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallocInfo(p0: Int, p1: Int): Int

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuMallocInfo(options.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallocUsableSize")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasiLibcUnixLinuxlikeLinuxGnuMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetpwentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetpwentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetpwentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetgrentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetgrentR(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuGetgrentR(grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuFgetpwentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuFgetpwentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuFgetpwentR(stream.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuFgetgrentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuFgetgrentR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuFgetgrentR(stream.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPutpwent")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPutpwent(p0: Int, p1: Int): Int

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPutpwent(p.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPutgrent")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPutgrent(p0: Int, p1: Int): Int

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPutgrent(grp.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuSethostid")
private external fun wasiLibcUnixLinuxlikeLinuxGnuSethostid(p0: Long): Int

public actual fun sethostid(hostid: CLong): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuSethostid(hostid.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMemfdCreate")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMemfdCreate(p0: Int, p1: Int): Int

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuMemfdCreate(name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMlock2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMlock2(p0: Int, p1: Long, p2: Int): Int

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuMlock2(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuEuidaccess")
private external fun wasiLibcUnixLinuxlikeLinuxGnuEuidaccess(p0: Int, p1: Int): Int

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuEuidaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuEaccess")
private external fun wasiLibcUnixLinuxlikeLinuxGnuEaccess(p0: Int, p1: Int): Int

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuEaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuAsctimeR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuAsctimeR(tm.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuCtimeR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuCtimeR(timep.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuDirname")
private external fun wasiLibcUnixLinuxlikeLinuxGnuDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPosixBasename")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPosixBasename(p0: Int): Int

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuPosixBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGnuBasename")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGnuBasename(p0: Int): Int

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuGnuBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuDlmopen")
private external fun wasiLibcUnixLinuxlikeLinuxGnuDlmopen(p0: Long, p1: Int, p2: Int): Int

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuDlmopen(lmid.toLong(), filename.rawAddress.toInt(), flag.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuDlinfo")
private external fun wasiLibcUnixLinuxlikeLinuxGnuDlinfo(p0: Int, p1: Int, p2: Int): Int

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuDlinfo(handle.rawAddress.toInt(), request.toInt(), info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuDladdr1")
private external fun wasiLibcUnixLinuxlikeLinuxGnuDladdr1(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuDladdr1(addr.rawAddress.toInt(), info.rawAddress.toInt(), extraInfo.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuDlvsym")
private external fun wasiLibcUnixLinuxlikeLinuxGnuDlvsym(p0: Int, p1: Int, p2: Int): Int

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuDlvsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt(), version.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMallocTrim")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMallocTrim(p0: Long): Int

public actual fun mallocTrim(pad: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuMallocTrim(pad.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGnuGetLibcRelease")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGnuGetLibcRelease(): Int

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr(wasiLibcUnixLinuxlikeLinuxGnuGnuGetLibcRelease().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGnuGetLibcVersion")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGnuGetLibcVersion(): Int

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr(wasiLibcUnixLinuxlikeLinuxGnuGnuGetLibcVersion().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(actions.rawAddress.toInt(), from.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp")
private external fun wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(actions.rawAddress.toInt(), tcfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuGetmntentR")
private external fun wasiLibcUnixLinuxlikeLinuxGnuGetmntentR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuGetmntentR(stream.rawAddress.toInt(), mntbuf.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuExecveat")
private external fun wasiLibcUnixLinuxlikeLinuxGnuExecveat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuExecveat(dirfd.toInt(), pathname.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuCloseRange")
private external fun wasiLibcUnixLinuxlikeLinuxGnuCloseRange(p0: Int, p1: Int, p2: Int): Int

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuCloseRange(first.toInt(), last.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMqNotify")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMqNotify(p0: Int, p1: Int): Int

public actual fun mqNotify(mqdes: MqdT, sevp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuMqNotify(mqdes.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuEpollPwait2")
private external fun wasiLibcUnixLinuxlikeLinuxGnuEpollPwait2(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun epollPwait2(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuEpollPwait2(epfd.toInt(), events.rawAddress.toInt(), maxevents.toInt(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuMempcpy")
private external fun wasiLibcUnixLinuxlikeLinuxGnuMempcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun mempcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxGnuMempcpy(dest.rawAddress.toInt(), src.rawAddress.toInt(), n.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxGnuTgkill")
private external fun wasiLibcUnixLinuxlikeLinuxGnuTgkill(p0: Int, p1: Int, p2: Int): Int

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxGnuTgkill(tgid, tid, sig.toInt()).toCInt()
