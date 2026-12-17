@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslSetrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxMuslSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPrlimit")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPrlimit(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslPrlimit(pid, resource.toInt(), newLimit.rawAddress.toInt(), oldLimit.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGettimeofday")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPtrace")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPtrace(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Long

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    wasiLibcUnixLinuxlikeLinuxMuslPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetpriority")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslSetpriority")
private external fun wasiLibcUnixLinuxlikeLinuxMuslSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslFanotifyMark")
private external fun wasiLibcUnixLinuxlikeLinuxMuslFanotifyMark(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: CUlonglong, dirfd: CInt, path: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong(), dirfd.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPreadv2")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPreadv2(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Long

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxMuslPreadv2(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset, flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPwritev2")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPwritev2(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Long

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasiLibcUnixLinuxlikeLinuxMuslPwritev2(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset, flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetauxval")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetauxval(p0: Long): Long

public actual fun getauxval(type: CUlong): CUlong =
    wasiLibcUnixLinuxlikeLinuxMuslGetauxval(type.toLong()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslExplicitBzero")
private external fun wasiLibcUnixLinuxlikeLinuxMuslExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasiLibcUnixLinuxlikeLinuxMuslExplicitBzero(s.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslReallocarray")
private external fun wasiLibcUnixLinuxlikeLinuxMuslReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslAdjtimex")
private external fun wasiLibcUnixLinuxlikeLinuxMuslAdjtimex(p0: Int): Int

public actual fun adjtimex(buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslAdjtimex(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslClockAdjtime")
private external fun wasiLibcUnixLinuxlikeLinuxMuslClockAdjtime(p0: Int, p1: Int): Int

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslClockAdjtime(clkId.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslCtermid")
private external fun wasiLibcUnixLinuxlikeLinuxMuslCtermid(p0: Int): Int

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslCtermid(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslMemfdCreate")
private external fun wasiLibcUnixLinuxlikeLinuxMuslMemfdCreate(p0: Int, p1: Int): Int

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslMemfdCreate(name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslMlock2")
private external fun wasiLibcUnixLinuxlikeLinuxMuslMlock2(p0: Int, p1: Long, p2: Int): Int

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslMlock2(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslMallocUsableSize")
private external fun wasiLibcUnixLinuxlikeLinuxMuslMallocUsableSize(p0: Int): Long

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasiLibcUnixLinuxlikeLinuxMuslMallocUsableSize(ptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslEuidaccess")
private external fun wasiLibcUnixLinuxlikeLinuxMuslEuidaccess(p0: Int, p1: Int): Int

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslEuidaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslEaccess")
private external fun wasiLibcUnixLinuxlikeLinuxMuslEaccess(p0: Int, p1: Int): Int

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslEaccess(pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslAsctimeR")
private external fun wasiLibcUnixLinuxlikeLinuxMuslAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslAsctimeR(tm.rawAddress.toInt(), buf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslDirname")
private external fun wasiLibcUnixLinuxlikeLinuxMuslDirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslDirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslBasename")
private external fun wasiLibcUnixLinuxlikeLinuxMuslBasename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslBasename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetrandom")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeLinuxMuslGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetutxent")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetutxid")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslGetutxline")
private external fun wasiLibcUnixLinuxlikeLinuxMuslGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPututxline")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxMuslPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslSetutxent")
private external fun wasiLibcUnixLinuxlikeLinuxMuslSetutxent()

public actual fun setutxent() {
    wasiLibcUnixLinuxlikeLinuxMuslSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslEndutxent")
private external fun wasiLibcUnixLinuxlikeLinuxMuslEndutxent()

public actual fun endutxent() {
    wasiLibcUnixLinuxlikeLinuxMuslEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslUtmpxname")
private external fun wasiLibcUnixLinuxlikeLinuxMuslUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPthreadTryjoinNp")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(p0: Int, p1: Int): Int

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(thread.rawAddress.toInt(), retval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp")
private external fun wasiLibcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(thread.rawAddress.toInt(), retval.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()
