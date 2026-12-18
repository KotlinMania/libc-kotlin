@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.l4re.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcGettimeofday")
private external fun wasiLibcUnixLinuxlikeL4reUclibcGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp")
private external fun wasiLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(attr.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp")
private external fun wasiLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(p0: Int, p1: Int): Int

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(attr.rawAddress.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcOpenpty")
private external fun wasiLibcUnixLinuxlikeL4reUclibcOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcGetnameinfo")
private external fun wasiLibcUnixLinuxlikeL4reUclibcGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcPwritev")
private external fun wasiLibcUnixLinuxlikeL4reUclibcPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikeL4reUclibcPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcPreadv")
private external fun wasiLibcUnixLinuxlikeL4reUclibcPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasiLibcUnixLinuxlikeL4reUclibcPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcGetrlimit64")
private external fun wasiLibcUnixLinuxlikeL4reUclibcGetrlimit64(p0: Int, p1: Int): Int

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcGetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcSetrlimit64")
private external fun wasiLibcUnixLinuxlikeL4reUclibcSetrlimit64(p0: Int, p1: Int): Int

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcSetrlimit64(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcGetrlimit")
private external fun wasiLibcUnixLinuxlikeL4reUclibcGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcSetrlimit")
private external fun wasiLibcUnixLinuxlikeL4reUclibcSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeL4reUclibcSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeL4reUclibcGetauxval")
private external fun wasiLibcUnixLinuxlikeL4reUclibcGetauxval(p0: Long): Long

public actual fun getauxval(type: CUlong): CUlong =
    wasiLibcUnixLinuxlikeL4reUclibcGetauxval(type.toLong()).toULong().toCUlong()
