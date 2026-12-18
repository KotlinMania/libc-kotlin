@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.emscripten

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetrlimit")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSetrlimit")
private external fun wasiLibcUnixLinuxlikeEmscriptenSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenStrerrorR")
private external fun wasiLibcUnixLinuxlikeEmscriptenStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikeEmscriptenStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenAbs")
private external fun wasiLibcUnixLinuxlikeEmscriptenAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenLabs")
private external fun wasiLibcUnixLinuxlikeEmscriptenLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixLinuxlikeEmscriptenLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenRand")
private external fun wasiLibcUnixLinuxlikeEmscriptenRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixLinuxlikeEmscriptenRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSrand")
private external fun wasiLibcUnixLinuxlikeEmscriptenSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixLinuxlikeEmscriptenSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGettimeofday")
private external fun wasiLibcUnixLinuxlikeEmscriptenGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSetpwent")
private external fun wasiLibcUnixLinuxlikeEmscriptenSetpwent()

public actual fun setpwent() {
    wasiLibcUnixLinuxlikeEmscriptenSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenEndpwent")
private external fun wasiLibcUnixLinuxlikeEmscriptenEndpwent()

public actual fun endpwent() {
    wasiLibcUnixLinuxlikeEmscriptenEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetpwent")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenShmOpen")
private external fun wasiLibcUnixLinuxlikeEmscriptenShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixLinuxlikeEmscriptenShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenMprotect")
private external fun wasiLibcUnixLinuxlikeEmscriptenMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenErrnoLocation")
private external fun wasiLibcUnixLinuxlikeEmscriptenErrnoLocation(): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenErrnoLocation().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenPosixFallocate")
private external fun wasiLibcUnixLinuxlikeEmscriptenPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixLinuxlikeEmscriptenPosixFallocate(fd.toInt(), offset, len).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenPwritev")
private external fun wasiLibcUnixLinuxlikeEmscriptenPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixLinuxlikeEmscriptenPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenPreadv")
private external fun wasiLibcUnixLinuxlikeEmscriptenPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixLinuxlikeEmscriptenPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenDup3")
private external fun wasiLibcUnixLinuxlikeEmscriptenDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(oldfd: CInt, newfd: CInt, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenDup3(oldfd.toInt(), newfd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenNlLanginfoL")
private external fun wasiLibcUnixLinuxlikeEmscriptenNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenNlLanginfoL(item.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenAccept4")
private external fun wasiLibcUnixLinuxlikeEmscriptenAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenAccept4(fd.toInt(), addr.rawAddress.toInt(), len.rawAddress.toInt(), flg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetnameinfo")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetloadavg")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetloadavg(p0: Int, p1: Int): Int

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetloadavg(loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenMkfifoat")
private external fun wasiLibcUnixLinuxlikeEmscriptenMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixLinuxlikeEmscriptenMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenMremap")
private external fun wasiLibcUnixLinuxlikeEmscriptenMremap(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Long, p6: Long, p7: Long, p8: Long): Int

public actual fun mremap(addr: MutPtr, len: SizeT, newLen: SizeT, flags: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenMremap(addr.rawAddress.toInt(), len.toLong(), newLen.toLong(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGlob")
private external fun wasiLibcUnixLinuxlikeEmscriptenGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGlobfree")
private external fun wasiLibcUnixLinuxlikeEmscriptenGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixLinuxlikeEmscriptenGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenPosixMadvise")
private external fun wasiLibcUnixLinuxlikeEmscriptenPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenShmUnlink")
private external fun wasiLibcUnixLinuxlikeEmscriptenShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSeekdir")
private external fun wasiLibcUnixLinuxlikeEmscriptenSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixLinuxlikeEmscriptenSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenTelldir")
private external fun wasiLibcUnixLinuxlikeEmscriptenTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixLinuxlikeEmscriptenTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenMadvise")
private external fun wasiLibcUnixLinuxlikeEmscriptenMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenMsync")
private external fun wasiLibcUnixLinuxlikeEmscriptenMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenRecvfrom")
private external fun wasiLibcUnixLinuxlikeEmscriptenRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixLinuxlikeEmscriptenRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenMkstemps")
private external fun wasiLibcUnixLinuxlikeEmscriptenMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenNlLanginfo")
private external fun wasiLibcUnixLinuxlikeEmscriptenNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSendmmsg")
private external fun wasiLibcUnixLinuxlikeEmscriptenSendmmsg(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint): CInt =
    wasiLibcUnixLinuxlikeEmscriptenSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenRecvmmsg")
private external fun wasiLibcUnixLinuxlikeEmscriptenRecvmmsg(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CUint, timeout: MutPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSync")
private external fun wasiLibcUnixLinuxlikeEmscriptenSync()

public actual fun sync() {
    wasiLibcUnixLinuxlikeEmscriptenSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenIoctl")
private external fun wasiLibcUnixLinuxlikeEmscriptenIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fd: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixLinuxlikeEmscriptenIoctl(fd.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetpriority")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenSetpriority")
private external fun wasiLibcUnixLinuxlikeEmscriptenSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasiLibcUnixLinuxlikeEmscriptenSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetentropy")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetgrgid")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetgrnam")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixLinuxlikeEmscriptenGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetgrnamR")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeEmscriptenGetgrgidR")
private external fun wasiLibcUnixLinuxlikeEmscriptenGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixLinuxlikeEmscriptenGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()
