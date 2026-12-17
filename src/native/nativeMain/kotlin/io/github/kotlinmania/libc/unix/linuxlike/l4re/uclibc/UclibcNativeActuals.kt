@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.l4re.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcGetauxval
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcGetnameinfo
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcGetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcGetrlimit64
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcGettimeofday
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcOpenpty
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcPreadv
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcPwritev
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcSetrlimit
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.cinterop.libcUnixLinuxlikeL4reUclibcSetrlimit64
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixLinuxlikeL4reUclibcGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    libcUnixLinuxlikeL4reUclibcPthreadRwlockattrGetkindNp(attr.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    libcUnixLinuxlikeL4reUclibcPthreadRwlockattrSetkindNp(attr.rawAddress.toCPointer<ByteVar>(), value.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    libcUnixLinuxlikeL4reUclibcOpenpty(amaster.rawAddress.toCPointer<ByteVar>(), aslave.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    libcUnixLinuxlikeL4reUclibcGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen, serv.rawAddress.toCPointer<ByteVar>(), servlen, flags.toInt()).toCInt()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    libcUnixLinuxlikeL4reUclibcPwritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset).toIsize()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    libcUnixLinuxlikeL4reUclibcPreadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset).toIsize()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    libcUnixLinuxlikeL4reUclibcGetrlimit64(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeL4reUclibcSetrlimit64(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    libcUnixLinuxlikeL4reUclibcGetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    libcUnixLinuxlikeL4reUclibcSetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    libcUnixLinuxlikeL4reUclibcGetauxval(type.toULong()).toCUlong()
