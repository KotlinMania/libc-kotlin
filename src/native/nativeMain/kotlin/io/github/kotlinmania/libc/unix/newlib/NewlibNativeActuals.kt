@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibAbs
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibBind
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibClockGetres
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibClockGettime
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibClockSettime
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibClosesocket
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibDaemon
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibFexecve
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetdtablesize
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetgrgid
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetgrgidR
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetgrnam
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetgrnamR
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetnameinfo
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetpwnamR
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetpwuidR
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGetrlimit
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibGettimeofday
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibIoctl
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibLabs
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibMemalign
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibPopen
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibPthreadAtfork
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibPthreadKill
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibPthreadSigmask
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibRand
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibRecvfrom
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSemClose
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSemDestroy
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSemInit
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSemOpen
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSemUnlink
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSetrlimit
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSigaltstack
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSigwait
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibSrand
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibStrerrorR
import io.github.kotlinmania.libc.unix.newlib.cinterop.libcUnixNewlibUname
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    libcUnixNewlibGetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    libcUnixNewlibSetrlimit(resource.toInt(), rlim.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    libcUnixNewlibStrerrorR(errnum.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    libcUnixNewlibSemDestroy(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    libcUnixNewlibSemInit(sem.rawAddress.toCPointer<ByteVar>(), pshared.toInt(), value.toUInt()).toCInt()

public actual fun abs(i: CInt): CInt =
    libcUnixNewlibAbs(i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    libcUnixNewlibLabs(i.toLong()).toCLong()

public actual fun rand(): CInt =
    libcUnixNewlibRand().toCInt()

public actual fun srand(seed: CUint) {
    libcUnixNewlibSrand(seed.toUInt())
}

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    libcUnixNewlibBind(fd.toInt(), addr.rawAddress.toCPointer<ByteVar>(), len).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    libcUnixNewlibClockSettime(clockId.toULong(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    libcUnixNewlibClockGettime(clockId.toULong(), tp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    libcUnixNewlibClockGetres(clockId.toULong(), res.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun closesocket(sockfd: CInt): CInt =
    libcUnixNewlibClosesocket(sockfd.toInt()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    libcUnixNewlibIoctl(fd.toInt(), request.toULong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun recvfrom(fd: CInt, buf: MutPtr, n: Usize, flags: CInt, addr: MutPtr, addrLen: MutPtr): Isize =
    libcUnixNewlibRecvfrom(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>(), n.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrLen.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    libcUnixNewlibGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen, serv.rawAddress.toCPointer<ByteVar>(), servlen, flags.toInt()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixNewlibMemalign(align.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixNewlibFexecve(fd.toInt(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixNewlibGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNewlibGetgrgidR(gid, grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    libcUnixNewlibSigaltstack(ss.rawAddress.toCPointer<ByteVar>(), oss.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    libcUnixNewlibSemClose(sem.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getdtablesize(): CInt =
    libcUnixNewlibGetdtablesize().toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNewlibGetgrnamR(name.rawAddress.toCPointer<ByteVar>(), grp.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    libcUnixNewlibPthreadSigmask(how.toInt(), set.rawAddress.toCPointer<ByteVar>(), oldset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(libcUnixNewlibSemOpen(name.rawAddress.toCPointer<ByteVar>(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)?.toLong() ?: 0L)

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(libcUnixNewlibGetgrnam(name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    libcUnixNewlibPthreadKill(thread.toULong(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    libcUnixNewlibSemUnlink(name.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    libcUnixNewlibDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNewlibGetpwnamR(name.rawAddress.toCPointer<ByteVar>(), pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    libcUnixNewlibGetpwuidR(uid, pwd.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong(), result.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    libcUnixNewlibSigwait(set.rawAddress.toCPointer<ByteVar>(), sig.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    libcUnixNewlibPthreadAtfork((prepare?.rawAddress ?: 0L).toCPointer<ByteVar>(), (parent?.rawAddress ?: 0L).toCPointer<ByteVar>(), (child?.rawAddress ?: 0L).toCPointer<ByteVar>()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(libcUnixNewlibGetgrgid(gid)?.toLong() ?: 0L)

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcUnixNewlibPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun uname(buf: MutPtr): CInt =
    libcUnixNewlibUname(buf.rawAddress.toCPointer<ByteVar>()).toCInt()
