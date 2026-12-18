@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NlItem
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCDouble
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedIopl")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedIopl(p0: Int): Int

public actual fun iopl(level: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedIopl(level.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedIoperm")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedIoperm(p0: Long, p1: Long, p2: Int): Int

public actual fun ioperm(from: CUlong, num: CUlong, turnOn: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedIoperm(from.toLong(), num.toLong(), turnOn.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioRead")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioWrite")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioFsync")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioError")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioReturn")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioSuspend")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAioCancel")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedLioListio")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedPwritev")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedPreadv")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetnameinfo")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetloadavg")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetloadavg(p0: Int, p1: Int): Int

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGetloadavg(loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedProcessVmReadv")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long, p5: Long): Long

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize =
    wasiLibcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(pid, localIov.rawAddress.toInt(), liovcnt.toLong(), remoteIov.rawAddress.toInt(), riovcnt.toLong(), flags.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedProcessVmWritev")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(p0: Int, p1: Int, p2: Long, p3: Int, p4: Long, p5: Long): Long

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, liovcnt: CUlong, remoteIov: ConstPtr, riovcnt: CUlong, flags: CUlong): Isize =
    wasiLibcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(pid, localIov.rawAddress.toInt(), liovcnt.toLong(), remoteIov.rawAddress.toInt(), riovcnt.toLong(), flags.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedFutimes")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedFutimes(p0: Int, p1: Int): Int

public actual fun futimes(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedFutimes(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedStrerrorR")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAbs")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedLabs")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixLinuxlikeLinuxL4reSharedLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedRand")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSrand")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixLinuxlikeLinuxL4reSharedSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedDrand48")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedDrand48(): Double

public actual fun drand48(): CDouble =
    wasiLibcUnixLinuxlikeLinuxL4reSharedDrand48().toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedErand48")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedErand48(p0: Int): Double

public actual fun erand48(xseed: MutPtr): CDouble =
    wasiLibcUnixLinuxlikeLinuxL4reSharedErand48(xseed.rawAddress.toInt()).toCDouble()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedLrand48")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcUnixLinuxlikeLinuxL4reSharedLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedNrand48")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedNrand48(p0: Int): Long

public actual fun nrand48(xseed: MutPtr): CLong =
    wasiLibcUnixLinuxlikeLinuxL4reSharedNrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedJrand48")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedJrand48(p0: Int): Long

public actual fun jrand48(xseed: MutPtr): CLong =
    wasiLibcUnixLinuxlikeLinuxL4reSharedJrand48(xseed.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSrand48")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSrand48(p0: Long)

public actual fun srand48(seed: CLong) {
    wasiLibcUnixLinuxlikeLinuxL4reSharedSrand48(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSetpwent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSetpwent()

public actual fun setpwent() {
    wasiLibcUnixLinuxlikeLinuxL4reSharedSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedEndpwent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedEndpwent()

public actual fun endpwent() {
    wasiLibcUnixLinuxlikeLinuxL4reSharedEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetpwent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSetgrent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSetgrent()

public actual fun setgrent() {
    wasiLibcUnixLinuxlikeLinuxL4reSharedSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedEndgrent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedEndgrent()

public actual fun endgrent() {
    wasiLibcUnixLinuxlikeLinuxL4reSharedEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetgrent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSetspent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSetspent()

public actual fun setspent() {
    wasiLibcUnixLinuxlikeLinuxL4reSharedSetspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedEndspent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedEndspent()

public actual fun endspent() {
    wasiLibcUnixLinuxlikeLinuxL4reSharedEndspent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetspent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetspent(): Int

public actual fun getspent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetspent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetspnam")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetspnam(p0: Int): Int

public actual fun getspnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetspnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedShmget")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedShmget(p0: Int, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedShmat")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedShmdt")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedShmctl")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedMprotect")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedErrnoLocation")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedMremap")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedMremap(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Long, p6: Long, p7: Long, p8: Long): Int

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedMremap(addr.rawAddress.toInt(), len.toLong(), newLen.toLong(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGlob")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGlobfree")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixLinuxlikeLinuxL4reSharedGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSeekdir")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixLinuxlikeLinuxL4reSharedSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedTelldir")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixLinuxlikeLinuxL4reSharedTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedMadvise")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedMsync")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedRecvfrom")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedNlLanginfo")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedNlLanginfoL")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(item.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(pid, cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSettimeofday")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSettimeofday(tv.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSemTimedwait")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSemGetvalue")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedMount")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedMount(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedMount(src.rawAddress.toInt(), target.rawAddress.toInt(), fstype.rawAddress.toInt(), flags.toLong(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedPrctl")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedPrctl(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedPrctl(option.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedPpoll")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedPpoll(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedPpoll(fds.rawAddress.toInt(), nfds.toLong(), timeout.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSethostname")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSethostname(p0: Int, p1: Long): Int

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSethostname(name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSysinfo")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSysinfo(p0: Int): Int

public actual fun sysinfo(info: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSysinfo(info.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSigsuspend")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetgrgidR")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSemClose")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetgrnamR")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedInitgroups")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedInitgroups(user.rawAddress.toInt(), group.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSemOpen")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetgrnam")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSemUnlink")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedDaemon")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSigwait")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetgrgid")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedPopen")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedFaccessat")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedFaccessat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSetmntent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSetmntent(p0: Int, p1: Int): Int

public actual fun setmntent(filename: ConstPtr, ty: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedSetmntent(filename.rawAddress.toInt(), ty.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetmntent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetmntent(p0: Int): Int

public actual fun getmntent(stream: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedGetmntent(stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedAddmntent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedAddmntent(p0: Int, p1: Int): Int

public actual fun addmntent(stream: MutPtr, mnt: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedAddmntent(stream.rawAddress.toInt(), mnt.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedEndmntent")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedEndmntent(p0: Int): Int

public actual fun endmntent(streamp: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedEndmntent(streamp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedHasmntopt")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedHasmntopt(p0: Int, p1: Int): Int

public actual fun hasmntopt(mnt: ConstPtr, opt: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedHasmntopt(mnt.rawAddress.toInt(), opt.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedRegcomp")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedRegcomp(p0: Int, p1: Int, p2: Int): Int

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedRegcomp(preg.rawAddress.toInt(), pattern.rawAddress.toInt(), cflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedRegexec")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedRegexec(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedRegexec(preg.rawAddress.toInt(), input.rawAddress.toInt(), nmatch.toLong(), pmatch.rawAddress.toInt(), eflags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedRegerror")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedRegerror(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedRegerror(errcode.toInt(), preg.rawAddress.toInt(), errbuf.rawAddress.toInt(), errbufSize.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedRegfree")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedRegfree(p0: Int)

public actual fun regfree(preg: MutPtr) {
    wasiLibcUnixLinuxlikeLinuxL4reSharedRegfree(preg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedIconvOpen")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedIconvOpen(p0: Int, p1: Int): Int

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedIconvOpen(tocode.rawAddress.toInt(), fromcode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedIconv")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedIconv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Long

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedIconv(cd.rawAddress.toInt(), inbuf.rawAddress.toInt(), inbytesleft.rawAddress.toInt(), outbuf.rawAddress.toInt(), outbytesleft.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedIconvClose")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedIconvClose(p0: Int): Int

public actual fun iconvClose(cd: IconvT): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedIconvClose(cd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGettid")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGettid(): Int

public actual fun gettid(): PidT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGettid()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedTimerCreate")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedTimerCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedTimerCreate(clockid.toInt(), sevp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedTimerDelete")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedTimerDelete(p0: Int): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedTimerDelete(timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(p0: Int): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedTimerGettime")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedTimerGettime(p0: Int, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedTimerGettime(timerid.rawAddress.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedTimerSettime")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedTimerSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedTimerSettime(timerid.rawAddress.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedMemmem")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedSchedGetcpu")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetcpu(): Int

public actual fun schedGetcpu(): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedSchedGetcpu().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedGetoptLong")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedGetoptLong(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedGetoptLong(argc.toInt(), argv.rawAddress.toInt(), optstring.rawAddress.toInt(), longopts.rawAddress.toInt(), longindex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedCopyFileRange")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedCopyFileRange(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Long

public actual fun copyFileRange(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixLinuxlikeLinuxL4reSharedCopyFileRange(fdIn.toInt(), offIn.rawAddress.toInt(), fdOut.toInt(), offOut.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedFreopen64")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedFreopen64(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen64(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeLinuxL4reSharedFreopen64(filename.rawAddress.toInt(), mode.rawAddress.toInt(), file.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedFseeko64")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedFseeko64(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko64(stream: MutPtr, offset: Off64T, whence: CInt): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedFseeko64(stream.rawAddress.toInt(), offset, whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedFsetpos64")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedFsetpos64(p0: Int, p1: Int): Int

public actual fun fsetpos64(stream: MutPtr, ptr: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxL4reSharedFsetpos64(stream.rawAddress.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxL4reSharedFtello64")
private external fun wasiLibcUnixLinuxlikeLinuxL4reSharedFtello64(p0: Int): Long

public actual fun ftello64(stream: MutPtr): Off64T =
    wasiLibcUnixLinuxlikeLinuxL4reSharedFtello64(stream.rawAddress.toInt())
