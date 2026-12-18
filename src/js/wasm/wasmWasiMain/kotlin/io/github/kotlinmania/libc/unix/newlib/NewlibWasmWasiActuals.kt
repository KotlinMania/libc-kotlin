@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.newlib

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetrlimit")
private external fun wasiLibcUnixNewlibGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixNewlibGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSetrlimit")
private external fun wasiLibcUnixNewlibSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixNewlibSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibStrerrorR")
private external fun wasiLibcUnixNewlibStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixNewlibStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSemDestroy")
private external fun wasiLibcUnixNewlibSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixNewlibSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSemInit")
private external fun wasiLibcUnixNewlibSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixNewlibSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibAbs")
private external fun wasiLibcUnixNewlibAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixNewlibAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibLabs")
private external fun wasiLibcUnixNewlibLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixNewlibLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRand")
private external fun wasiLibcUnixNewlibRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixNewlibRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSrand")
private external fun wasiLibcUnixNewlibSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixNewlibSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibBind")
private external fun wasiLibcUnixNewlibBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    wasiLibcUnixNewlibBind(fd.toInt(), addr.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibClockSettime")
private external fun wasiLibcUnixNewlibClockSettime(p0: Long, p1: Int): Int

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixNewlibClockSettime(clockId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibClockGettime")
private external fun wasiLibcUnixNewlibClockGettime(p0: Long, p1: Int): Int

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixNewlibClockGettime(clockId.toLong(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibClockGetres")
private external fun wasiLibcUnixNewlibClockGetres(p0: Long, p1: Int): Int

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    wasiLibcUnixNewlibClockGetres(clockId.toLong(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibClosesocket")
private external fun wasiLibcUnixNewlibClosesocket(p0: Int): Int

public actual fun closesocket(sockfd: CInt): CInt =
    wasiLibcUnixNewlibClosesocket(sockfd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibIoctl")
private external fun wasiLibcUnixNewlibIoctl(p0: Int, p1: Long, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasiLibcUnixNewlibIoctl(fd.toInt(), request.toLong(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRecvfrom")
private external fun wasiLibcUnixNewlibRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(fd: CInt, buf: MutPtr, n: Usize, flags: CInt, addr: MutPtr, addrLen: MutPtr): Isize =
    wasiLibcUnixNewlibRecvfrom(fd.toInt(), buf.rawAddress.toInt(), n.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrLen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetnameinfo")
private external fun wasiLibcUnixNewlibGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixNewlibGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibMemalign")
private external fun wasiLibcUnixNewlibMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixNewlibMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibFexecve")
private external fun wasiLibcUnixNewlibFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixNewlibFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGettimeofday")
private external fun wasiLibcUnixNewlibGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixNewlibGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetgrgidR")
private external fun wasiLibcUnixNewlibGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNewlibGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSigaltstack")
private external fun wasiLibcUnixNewlibSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixNewlibSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSemClose")
private external fun wasiLibcUnixNewlibSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixNewlibSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetdtablesize")
private external fun wasiLibcUnixNewlibGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixNewlibGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetgrnamR")
private external fun wasiLibcUnixNewlibGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNewlibGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibPthreadSigmask")
private external fun wasiLibcUnixNewlibPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixNewlibPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSemOpen")
private external fun wasiLibcUnixNewlibSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixNewlibSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetgrnam")
private external fun wasiLibcUnixNewlibGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixNewlibGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibPthreadKill")
private external fun wasiLibcUnixNewlibPthreadKill(p0: Long, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixNewlibPthreadKill(thread.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSemUnlink")
private external fun wasiLibcUnixNewlibSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixNewlibSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibDaemon")
private external fun wasiLibcUnixNewlibDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixNewlibDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetpwnamR")
private external fun wasiLibcUnixNewlibGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNewlibGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetpwuidR")
private external fun wasiLibcUnixNewlibGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixNewlibGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibSigwait")
private external fun wasiLibcUnixNewlibSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixNewlibSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibPthreadAtfork")
private external fun wasiLibcUnixNewlibPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixNewlibPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibGetgrgid")
private external fun wasiLibcUnixNewlibGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixNewlibGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibPopen")
private external fun wasiLibcUnixNewlibPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixNewlibPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibUname")
private external fun wasiLibcUnixNewlibUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixNewlibUname(buf.rawAddress.toInt()).toCInt()
