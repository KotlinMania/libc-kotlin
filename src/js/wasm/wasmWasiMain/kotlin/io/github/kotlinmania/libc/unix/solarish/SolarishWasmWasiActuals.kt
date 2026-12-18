@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpAffinityT
import io.github.kotlinmania.libc.unix.solarish.illumos.LgrpRsrcT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetrlimit")
private external fun wasiLibcUnixSolarishGetrlimit(p0: Int, p1: Int): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasiLibcUnixSolarishGetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetrlimit")
private external fun wasiLibcUnixSolarishSetrlimit(p0: Int, p1: Int): Int

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasiLibcUnixSolarishSetrlimit(resource.toInt(), rlim.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishStrerrorR")
private external fun wasiLibcUnixSolarishStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixSolarishStrerrorR(errnum.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemDestroy")
private external fun wasiLibcUnixSolarishSemDestroy(p0: Int): Int

public actual fun semDestroy(sem: MutPtr): CInt =
    wasiLibcUnixSolarishSemDestroy(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemInit")
private external fun wasiLibcUnixSolarishSemInit(p0: Int, p1: Int, p2: Int): Int

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasiLibcUnixSolarishSemInit(sem.rawAddress.toInt(), pshared.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAbs")
private external fun wasiLibcUnixSolarishAbs(p0: Int): Int

public actual fun abs(i: CInt): CInt =
    wasiLibcUnixSolarishAbs(i.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAcct")
private external fun wasiLibcUnixSolarishAcct(p0: Int): Int

public actual fun acct(filename: ConstPtr): CInt =
    wasiLibcUnixSolarishAcct(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishDirfd")
private external fun wasiLibcUnixSolarishDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixSolarishDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLabs")
private external fun wasiLibcUnixSolarishLabs(p0: Long): Long

public actual fun labs(i: CLong): CLong =
    wasiLibcUnixSolarishLabs(i.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishRand")
private external fun wasiLibcUnixSolarishRand(): Int

public actual fun rand(): CInt =
    wasiLibcUnixSolarishRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSrand")
private external fun wasiLibcUnixSolarishSrand(p0: Int)

public actual fun srand(seed: CUint) {
    wasiLibcUnixSolarishSrand(seed.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetentropy")
private external fun wasiLibcUnixSolarishGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixSolarishGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetrandom")
private external fun wasiLibcUnixSolarishGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(bbuf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixSolarishGetrandom(bbuf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGettimeofday")
private external fun wasiLibcUnixSolarishGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixSolarishGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSettimeofday")
private external fun wasiLibcUnixSolarishSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixSolarishSettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetifaddrs")
private external fun wasiLibcUnixSolarishGetifaddrs(p0: Int): Int

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasiLibcUnixSolarishGetifaddrs(ifap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishFreeifaddrs")
private external fun wasiLibcUnixSolarishFreeifaddrs(p0: Int)

public actual fun freeifaddrs(ifa: MutPtr) {
    wasiLibcUnixSolarishFreeifaddrs(ifa.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishStackGetbounds")
private external fun wasiLibcUnixSolarishStackGetbounds(p0: Int): Int

public actual fun stackGetbounds(sp: MutPtr): CInt =
    wasiLibcUnixSolarishStackGetbounds(sp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetgrouplist")
private external fun wasiLibcUnixSolarishGetgrouplist(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getgrouplist(name: ConstPtr, basegid: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasiLibcUnixSolarishGetgrouplist(name.rawAddress.toInt(), basegid.toInt(), groups.rawAddress.toInt(), ngroups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishInitgroups")
private external fun wasiLibcUnixSolarishInitgroups(p0: Int, p1: Int): Int

public actual fun initgroups(name: ConstPtr, basegid: GidT): CInt =
    wasiLibcUnixSolarishInitgroups(name.rawAddress.toInt(), basegid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetgroups")
private external fun wasiLibcUnixSolarishSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, ptr: ConstPtr): CInt =
    wasiLibcUnixSolarishSetgroups(ngroups.toInt(), ptr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIoctl")
private external fun wasiLibcUnixSolarishIoctl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun ioctl(fildes: CInt, request: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixSolarishIoctl(fildes.toInt(), request.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMprotect")
private external fun wasiLibcUnixSolarishMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixSolarishMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishErrno")
private external fun wasiLibcUnixSolarishErrno(): Int

public actual fun errno(): MutPtr =
    MutPtr(wasiLibcUnixSolarishErrno().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishClockGetres")
private external fun wasiLibcUnixSolarishClockGetres(p0: Int, p1: Int): Int

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixSolarishClockGetres(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishClockGettime")
private external fun wasiLibcUnixSolarishClockGettime(p0: Int, p1: Int): Int

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasiLibcUnixSolarishClockGettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishClockNanosleep")
private external fun wasiLibcUnixSolarishClockNanosleep(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    wasiLibcUnixSolarishClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toInt(), rmtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishClockSettime")
private external fun wasiLibcUnixSolarishClockSettime(p0: Int, p1: Int): Int

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasiLibcUnixSolarishClockSettime(clkId.toInt(), tp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetnameinfo")
private external fun wasiLibcUnixSolarishGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasiLibcUnixSolarishGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toInt(), serv.rawAddress.toInt(), servlen.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetpwent")
private external fun wasiLibcUnixSolarishSetpwent()

public actual fun setpwent() {
    wasiLibcUnixSolarishSetpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishEndpwent")
private external fun wasiLibcUnixSolarishEndpwent()

public actual fun endpwent() {
    wasiLibcUnixSolarishEndpwent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpwent")
private external fun wasiLibcUnixSolarishGetpwent(): Int

public actual fun getpwent(): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetpwent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishFdatasync")
private external fun wasiLibcUnixSolarishFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixSolarishFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNlLanginfoL")
private external fun wasiLibcUnixSolarishNlLanginfoL(p0: Int, p1: Int): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcUnixSolarishNlLanginfoL(item.toInt(), locale.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishDuplocale")
private external fun wasiLibcUnixSolarishDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixSolarishDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishFreelocale")
private external fun wasiLibcUnixSolarishFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixSolarishFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNewlocale")
private external fun wasiLibcUnixSolarishNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixSolarishNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUselocale")
private external fun wasiLibcUnixSolarishUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixSolarishUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetprogname")
private external fun wasiLibcUnixSolarishGetprogname(): Int

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasiLibcUnixSolarishGetprogname().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetprogname")
private external fun wasiLibcUnixSolarishSetprogname(p0: Int)

public actual fun setprogname(name: ConstPtr) {
    wasiLibcUnixSolarishSetprogname(name.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetloadavg")
private external fun wasiLibcUnixSolarishGetloadavg(p0: Int, p1: Int): Int

public actual fun getloadavg(loadavg: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixSolarishGetloadavg(loadavg.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpriority")
private external fun wasiLibcUnixSolarishGetpriority(p0: Int, p1: Int): Int

public actual fun getpriority(which: CInt, who: CInt): CInt =
    wasiLibcUnixSolarishGetpriority(which.toInt(), who.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetpriority")
private external fun wasiLibcUnixSolarishSetpriority(p0: Int, p1: Int, p2: Int): Int

public actual fun setpriority(which: CInt, who: CInt, prio: CInt): CInt =
    wasiLibcUnixSolarishSetpriority(which.toInt(), who.toInt(), prio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMknodat")
private external fun wasiLibcUnixSolarishMknodat(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasiLibcUnixSolarishMknodat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt(), dev.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMkfifoat")
private external fun wasiLibcUnixSolarishMkfifoat(p0: Int, p1: Int, p2: Int): Int

public actual fun mkfifoat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt =
    wasiLibcUnixSolarishMkfifoat(dirfd.toInt(), pathname.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSethostname")
private external fun wasiLibcUnixSolarishSethostname(p0: Int, p1: Int): Int

public actual fun sethostname(name: ConstPtr, len: CInt): CInt =
    wasiLibcUnixSolarishSethostname(name.rawAddress.toInt(), len.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIfNameindex")
private external fun wasiLibcUnixSolarishIfNameindex(): Int

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasiLibcUnixSolarishIfNameindex().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIfFreenameindex")
private external fun wasiLibcUnixSolarishIfFreenameindex(p0: Int)

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasiLibcUnixSolarishIfFreenameindex(ptr.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadCreate")
private external fun wasiLibcUnixSolarishPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixSolarishPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadAttrGetstack")
private external fun wasiLibcUnixSolarishPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixSolarishPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadCondattrGetclock")
private external fun wasiLibcUnixSolarishPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixSolarishPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadCondattrSetclock")
private external fun wasiLibcUnixSolarishPthreadCondattrSetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixSolarishPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemTimedwait")
private external fun wasiLibcUnixSolarishSemTimedwait(p0: Int, p1: Int): Int

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixSolarishSemTimedwait(sem.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemGetvalue")
private external fun wasiLibcUnixSolarishSemGetvalue(p0: Int, p1: Int): Int

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    wasiLibcUnixSolarishSemGetvalue(sem.rawAddress.toInt(), sval.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadMutexTimedlock")
private external fun wasiLibcUnixSolarishPthreadMutexTimedlock(p0: Int, p1: Int): Int

public actual fun pthreadMutexTimedlock(lock: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixSolarishPthreadMutexTimedlock(lock.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadGetnameNp")
private external fun wasiLibcUnixSolarishPthreadGetnameNp(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(tid: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcUnixSolarishPthreadGetnameNp(tid.toInt(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadSetnameNp")
private external fun wasiLibcUnixSolarishPthreadSetnameNp(p0: Int, p1: Int): Int

public actual fun pthreadSetnameNp(tid: PthreadT, name: ConstPtr): CInt =
    wasiLibcUnixSolarishPthreadSetnameNp(tid.toInt(), name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishWaitid")
private external fun wasiLibcUnixSolarishWaitid(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixSolarishWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGlob")
private external fun wasiLibcUnixSolarishGlob(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixSolarishGlob(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGlobfree")
private external fun wasiLibcUnixSolarishGlobfree(p0: Int)

public actual fun globfree(pglob: MutPtr) {
    wasiLibcUnixSolarishGlobfree(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixFallocate")
private external fun wasiLibcUnixSolarishPosixFallocate(p0: Int, p1: Long, p2: Long): Int

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    wasiLibcUnixSolarishPosixFallocate(fd.toInt(), offset.toLong(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixMadvise")
private external fun wasiLibcUnixSolarishPosixMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun posixMadvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixSolarishPosixMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawn")
private external fun wasiLibcUnixSolarishPosixSpawn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawn(pid: MutPtr, path: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawn(pid.rawAddress.toInt(), path.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnp")
private external fun wasiLibcUnixSolarishPosixSpawnp(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun posixSpawnp(pid: MutPtr, file: ConstPtr, fileActions: ConstPtr, attrp: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnp(pid.rawAddress.toInt(), file.rawAddress.toInt(), fileActions.rawAddress.toInt(), attrp.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsInit")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsInit(p0: Int): Int

public actual fun posixSpawnFileActionsInit(fileActions: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsInit(fileActions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsDestroy")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsDestroy(p0: Int): Int

public actual fun posixSpawnFileActionsDestroy(fileActions: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsDestroy(fileActions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAddopen")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAddopen(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun posixSpawnFileActionsAddopen(fileActions: MutPtr, fildes: CInt, path: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAddopen(fileActions.rawAddress.toInt(), fildes.toInt(), path.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAddclose")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAddclose(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclose(fileActions: MutPtr, fildes: CInt): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAddclose(fileActions.rawAddress.toInt(), fildes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAdddup2")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAdddup2(p0: Int, p1: Int, p2: Int): Int

public actual fun posixSpawnFileActionsAdddup2(fileActions: MutPtr, fildes: CInt, newfildes: CInt): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAdddup2(fileActions.rawAddress.toInt(), fildes.toInt(), newfildes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAddclosefromNp")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAddclosefromNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddclosefromNp(fileActions: MutPtr, lowfiledes: CInt): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAddclosefromNp(fileActions.rawAddress.toInt(), lowfiledes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAddchdir")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAddchdir(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdir(fileActions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAddchdir(fileActions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAddchdirNp")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAddchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddchdirNp(fileActions: MutPtr, path: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAddchdirNp(fileActions.rawAddress.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnFileActionsAddfchdir")
private external fun wasiLibcUnixSolarishPosixSpawnFileActionsAddfchdir(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdir(fileActions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixSolarishPosixSpawnFileActionsAddfchdir(fileActions.rawAddress.toInt(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrInit")
private external fun wasiLibcUnixSolarishPosixSpawnattrInit(p0: Int): Int

public actual fun posixSpawnattrInit(attr: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrInit(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrDestroy")
private external fun wasiLibcUnixSolarishPosixSpawnattrDestroy(p0: Int): Int

public actual fun posixSpawnattrDestroy(attr: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrDestroy(attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetflags")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetflags(attr: MutPtr, flags: CShort): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetflags(attr.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetflags")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetflags(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetflags(attr: ConstPtr, flags: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetflags(attr.rawAddress.toInt(), flags.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetpgroup")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetpgroup(attr: MutPtr, pgroup: PidT): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetpgroup(attr.rawAddress.toInt(), pgroup).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetpgroup")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetpgroup(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetpgroup(attr: ConstPtr, pgroup: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetpgroup(attr.rawAddress.toInt(), pgroup.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetschedparam")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetschedparam")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetschedparam(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetschedpolicy")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetschedpolicy(attr: MutPtr, policy: CInt): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetschedpolicy(attr.rawAddress.toInt(), policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetschedpolicy")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetschedpolicy(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetschedpolicy(attr: ConstPtr, policy: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetschedpolicy(attr.rawAddress.toInt(), policy.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetsigdefault")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigdefault(attr: MutPtr, sigdefault: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetsigdefault(attr.rawAddress.toInt(), sigdefault.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetsigdefault")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetsigdefault(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigdefault(attr: ConstPtr, sigdefault: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetsigdefault(attr.rawAddress.toInt(), sigdefault.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetsigignoreNp")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetsigignoreNp(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigignoreNp(attr: MutPtr, sigignore: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetsigignoreNp(attr.rawAddress.toInt(), sigignore.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetsigignoreNp")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetsigignoreNp(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigignoreNp(attr: ConstPtr, sigignore: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetsigignoreNp(attr.rawAddress.toInt(), sigignore.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrSetsigmask")
private external fun wasiLibcUnixSolarishPosixSpawnattrSetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetsigmask(attr: MutPtr, sigmask: ConstPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrSetsigmask(attr.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPosixSpawnattrGetsigmask")
private external fun wasiLibcUnixSolarishPosixSpawnattrGetsigmask(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetsigmask(attr: ConstPtr, sigmask: MutPtr): CInt =
    wasiLibcUnixSolarishPosixSpawnattrGetsigmask(attr.rawAddress.toInt(), sigmask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishShmat")
private external fun wasiLibcUnixSolarishShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixSolarishShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishShmctl")
private external fun wasiLibcUnixSolarishShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixSolarishShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishShmdt")
private external fun wasiLibcUnixSolarishShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixSolarishShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishShmget")
private external fun wasiLibcUnixSolarishShmget(p0: Int, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixSolarishShmget(key.toInt(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishShmOpen")
private external fun wasiLibcUnixSolarishShmOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasiLibcUnixSolarishShmOpen(name.rawAddress.toInt(), oflag.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishShmUnlink")
private external fun wasiLibcUnixSolarishShmUnlink(p0: Int): Int

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasiLibcUnixSolarishShmUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSeekdir")
private external fun wasiLibcUnixSolarishSeekdir(p0: Int, p1: Long)

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    wasiLibcUnixSolarishSeekdir(dirp.rawAddress.toInt(), loc.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishTelldir")
private external fun wasiLibcUnixSolarishTelldir(p0: Int): Long

public actual fun telldir(dirp: MutPtr): CLong =
    wasiLibcUnixSolarishTelldir(dirp.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMadvise")
private external fun wasiLibcUnixSolarishMadvise(p0: Int, p1: Long, p2: Int): Int

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasiLibcUnixSolarishMadvise(addr.rawAddress.toInt(), len.toLong(), advice.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMsync")
private external fun wasiLibcUnixSolarishMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcUnixSolarishMsync(addr.rawAddress.toInt(), len.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMemalign")
private external fun wasiLibcUnixSolarishMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixSolarishMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishRecvfrom")
private external fun wasiLibcUnixSolarishRecvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcUnixSolarishRecvfrom(socket.toInt(), buf.rawAddress.toInt(), len.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMkstemps")
private external fun wasiLibcUnixSolarishMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixSolarishMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishFutimesat")
private external fun wasiLibcUnixSolarishFutimesat(p0: Int, p1: Int, p2: Int): Int

public actual fun futimesat(fd: CInt, path: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixSolarishFutimesat(fd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishFutimens")
private external fun wasiLibcUnixSolarishFutimens(p0: Int, p1: Int): Int

public actual fun futimens(dirfd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixSolarishFutimens(dirfd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUtimensat")
private external fun wasiLibcUnixSolarishUtimensat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasiLibcUnixSolarishUtimensat(dirfd.toInt(), path.rawAddress.toInt(), times.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNlLanginfo")
private external fun wasiLibcUnixSolarishNlLanginfo(p0: Int): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcUnixSolarishNlLanginfo(item.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishBind")
private external fun wasiLibcUnixSolarishBind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasiLibcUnixSolarishBind(socket.toInt(), address.rawAddress.toInt(), addressLen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishWritev")
private external fun wasiLibcUnixSolarishWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixSolarishWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishReadv")
private external fun wasiLibcUnixSolarishReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixSolarishReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSendmsg")
private external fun wasiLibcUnixSolarishSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixSolarishSendmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishRecvmsg")
private external fun wasiLibcUnixSolarishRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixSolarishRecvmsg(fd.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAccept4")
private external fun wasiLibcUnixSolarishAccept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(fd: CInt, address: MutPtr, addressLen: MutPtr, flags: CInt): CInt =
    wasiLibcUnixSolarishAccept4(fd.toInt(), address.rawAddress.toInt(), addressLen.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqOpen")
private external fun wasiLibcUnixSolarishMqOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr(wasiLibcUnixSolarishMqOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqClose")
private external fun wasiLibcUnixSolarishMqClose(p0: Int): Int

public actual fun mqClose(mqd: MqdT): CInt =
    wasiLibcUnixSolarishMqClose(mqd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqUnlink")
private external fun wasiLibcUnixSolarishMqUnlink(p0: Int): Int

public actual fun mqUnlink(name: ConstPtr): CInt =
    wasiLibcUnixSolarishMqUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqReceive")
private external fun wasiLibcUnixSolarishMqReceive(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    wasiLibcUnixSolarishMqReceive(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqTimedreceive")
private external fun wasiLibcUnixSolarishMqTimedreceive(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    wasiLibcUnixSolarishMqTimedreceive(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.rawAddress.toInt(), absTimeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqSend")
private external fun wasiLibcUnixSolarishMqSend(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    wasiLibcUnixSolarishMqSend(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqTimedsend")
private external fun wasiLibcUnixSolarishMqTimedsend(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    wasiLibcUnixSolarishMqTimedsend(mqd.rawAddress.toInt(), msgPtr.rawAddress.toInt(), msgLen.toLong(), msgPrio.toInt(), absTimeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqGetattr")
private external fun wasiLibcUnixSolarishMqGetattr(p0: Int, p1: Int): Int

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    wasiLibcUnixSolarishMqGetattr(mqd.rawAddress.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMqSetattr")
private external fun wasiLibcUnixSolarishMqSetattr(p0: Int, p1: Int, p2: Int): Int

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    wasiLibcUnixSolarishMqSetattr(mqd.rawAddress.toInt(), newattr.rawAddress.toInt(), oldattr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortCreate")
private external fun wasiLibcUnixSolarishPortCreate(): Int

public actual fun portCreate(): CInt =
    wasiLibcUnixSolarishPortCreate().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortAssociate")
private external fun wasiLibcUnixSolarishPortAssociate(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun portAssociate(port: CInt, source: CInt, obj: UintptrT, events: CInt, user: MutPtr): CInt =
    wasiLibcUnixSolarishPortAssociate(port.toInt(), source.toInt(), obj.toLong(), events.toInt(), user.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortDissociate")
private external fun wasiLibcUnixSolarishPortDissociate(p0: Int, p1: Int, p2: Long): Int

public actual fun portDissociate(port: CInt, source: CInt, obj: UintptrT): CInt =
    wasiLibcUnixSolarishPortDissociate(port.toInt(), source.toInt(), obj.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortGet")
private external fun wasiLibcUnixSolarishPortGet(p0: Int, p1: Int, p2: Int): Int

public actual fun portGet(port: CInt, pe: MutPtr, timeout: MutPtr): CInt =
    wasiLibcUnixSolarishPortGet(port.toInt(), pe.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortGetn")
private external fun wasiLibcUnixSolarishPortGetn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun portGetn(port: CInt, peList: MutPtr, max: CUint, nget: MutPtr, timeout: MutPtr): CInt =
    wasiLibcUnixSolarishPortGetn(port.toInt(), peList.rawAddress.toInt(), max.toInt(), nget.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortSend")
private external fun wasiLibcUnixSolarishPortSend(p0: Int, p1: Int, p2: Int): Int

public actual fun portSend(port: CInt, events: CInt, user: MutPtr): CInt =
    wasiLibcUnixSolarishPortSend(port.toInt(), events.toInt(), user.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPortSendn")
private external fun wasiLibcUnixSolarishPortSendn(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun portSendn(portList: MutPtr, errorList: MutPtr, nent: CUint, events: CInt, user: MutPtr): CInt =
    wasiLibcUnixSolarishPortSendn(portList.rawAddress.toInt(), errorList.rawAddress.toInt(), nent.toInt(), events.toInt(), user.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetgrgidR")
private external fun wasiLibcUnixSolarishGetgrgidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixSolarishGetgrgidR(gid.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSigaltstack")
private external fun wasiLibcUnixSolarishSigaltstack(p0: Int, p1: Int): Int

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasiLibcUnixSolarishSigaltstack(ss.rawAddress.toInt(), oss.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSigsuspend")
private external fun wasiLibcUnixSolarishSigsuspend(p0: Int): Int

public actual fun sigsuspend(mask: ConstPtr): CInt =
    wasiLibcUnixSolarishSigsuspend(mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemClose")
private external fun wasiLibcUnixSolarishSemClose(p0: Int): Int

public actual fun semClose(sem: MutPtr): CInt =
    wasiLibcUnixSolarishSemClose(sem.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetdtablesize")
private external fun wasiLibcUnixSolarishGetdtablesize(): Int

public actual fun getdtablesize(): CInt =
    wasiLibcUnixSolarishGetdtablesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetgrnamR")
private external fun wasiLibcUnixSolarishGetgrnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixSolarishGetgrnamR(name.rawAddress.toInt(), grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishThrSelf")
private external fun wasiLibcUnixSolarishThrSelf(): Int

public actual fun thrSelf(): ThreadT =
    wasiLibcUnixSolarishThrSelf().toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadSigmask")
private external fun wasiLibcUnixSolarishPthreadSigmask(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasiLibcUnixSolarishPthreadSigmask(how.toInt(), set.rawAddress.toInt(), oldset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemOpen")
private external fun wasiLibcUnixSolarishSemOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixSolarishSemOpen(name.rawAddress.toInt(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetgrnam")
private external fun wasiLibcUnixSolarishGetgrnam(p0: Int): Int

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetgrnam(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadKill")
private external fun wasiLibcUnixSolarishPthreadKill(p0: Int, p1: Int): Int

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasiLibcUnixSolarishPthreadKill(thread.toInt(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSchedGetPriorityMin")
private external fun wasiLibcUnixSolarishSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcUnixSolarishSchedGetPriorityMin(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSchedGetPriorityMax")
private external fun wasiLibcUnixSolarishSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcUnixSolarishSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSchedGetparam")
private external fun wasiLibcUnixSolarishSchedGetparam(p0: Int, p1: Int): Int

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    wasiLibcUnixSolarishSchedGetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSchedSetparam")
private external fun wasiLibcUnixSolarishSchedSetparam(p0: Int, p1: Int): Int

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    wasiLibcUnixSolarishSchedSetparam(pid, param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSchedGetscheduler")
private external fun wasiLibcUnixSolarishSchedGetscheduler(p0: Int): Int

public actual fun schedGetscheduler(pid: PidT): CInt =
    wasiLibcUnixSolarishSchedGetscheduler(pid).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSchedSetscheduler")
private external fun wasiLibcUnixSolarishSchedSetscheduler(p0: Int, p1: Int, p2: Int): Int

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixSolarishSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSemUnlink")
private external fun wasiLibcUnixSolarishSemUnlink(p0: Int): Int

public actual fun semUnlink(name: ConstPtr): CInt =
    wasiLibcUnixSolarishSemUnlink(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishDaemon")
private external fun wasiLibcUnixSolarishDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixSolarishDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpwnamR")
private external fun wasiLibcUnixSolarishGetpwnamR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixSolarishGetpwnamR(name.rawAddress.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpwuidR")
private external fun wasiLibcUnixSolarishGetpwuidR(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasiLibcUnixSolarishGetpwuidR(uid.toInt(), pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toLong(), result.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNativeGetpwentR")
private external fun wasiLibcUnixSolarishNativeGetpwentR(p0: Int, p1: Int, p2: Int): Int

public actual fun nativeGetpwentR(pwd: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasiLibcUnixSolarishNativeGetpwentR(pwd.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNativeGetgrentR")
private external fun wasiLibcUnixSolarishNativeGetgrentR(p0: Int, p1: Int, p2: Int): Int

public actual fun nativeGetgrentR(grp: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr(wasiLibcUnixSolarishNativeGetgrentR(grp.rawAddress.toInt(), buf.rawAddress.toInt(), buflen.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSigwait")
private external fun wasiLibcUnixSolarishSigwait(p0: Int, p1: Int): Int

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasiLibcUnixSolarishSigwait(set.rawAddress.toInt(), sig.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPthreadAtfork")
private external fun wasiLibcUnixSolarishPthreadAtfork(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasiLibcUnixSolarishPthreadAtfork((prepare?.rawAddress ?: 0L).toInt(), (parent?.rawAddress ?: 0L).toInt(), (child?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetgrgid")
private external fun wasiLibcUnixSolarishGetgrgid(p0: Int): Int

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetgrgid(gid.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetgrent")
private external fun wasiLibcUnixSolarishSetgrent()

public actual fun setgrent() {
    wasiLibcUnixSolarishSetgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishEndgrent")
private external fun wasiLibcUnixSolarishEndgrent()

public actual fun endgrent() {
    wasiLibcUnixSolarishEndgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetgrent")
private external fun wasiLibcUnixSolarishGetgrent(): Int

public actual fun getgrent(): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetgrent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPopen")
private external fun wasiLibcUnixSolarishPopen(p0: Int, p1: Int): Int

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishPopen(command.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishDup3")
private external fun wasiLibcUnixSolarishDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasiLibcUnixSolarishDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUname")
private external fun wasiLibcUnixSolarishUname(p0: Int): Int

public actual fun uname(buf: MutPtr): CInt =
    wasiLibcUnixSolarishUname(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPipe2")
private external fun wasiLibcUnixSolarishPipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixSolarishPipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMakeutx")
private external fun wasiLibcUnixSolarishMakeutx(p0: Int): Int

public actual fun makeutx(ux: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishMakeutx(ux.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishModutx")
private external fun wasiLibcUnixSolarishModutx(p0: Int): Int

public actual fun modutx(ux: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishModutx(ux.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUpdwtmpx")
private external fun wasiLibcUnixSolarishUpdwtmpx(p0: Int, p1: Int)

public actual fun updwtmpx(file: ConstPtr, ut: MutPtr) {
    wasiLibcUnixSolarishUpdwtmpx(file.rawAddress.toInt(), ut.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUtmpxname")
private external fun wasiLibcUnixSolarishUtmpxname(p0: Int): Int

public actual fun utmpxname(file: ConstPtr): CInt =
    wasiLibcUnixSolarishUtmpxname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutxent")
private external fun wasiLibcUnixSolarishGetutxent(): Int

public actual fun getutxent(): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetutxent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutxid")
private external fun wasiLibcUnixSolarishGetutxid(p0: Int): Int

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetutxid(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutxline")
private external fun wasiLibcUnixSolarishGetutxline(p0: Int): Int

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetutxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPututxline")
private external fun wasiLibcUnixSolarishPututxline(p0: Int): Int

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishPututxline(ut.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetutxent")
private external fun wasiLibcUnixSolarishSetutxent()

public actual fun setutxent() {
    wasiLibcUnixSolarishSetutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishEndutxent")
private external fun wasiLibcUnixSolarishEndutxent()

public actual fun endutxent() {
    wasiLibcUnixSolarishEndutxent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishEndutent")
private external fun wasiLibcUnixSolarishEndutent()

public actual fun endutent() {
    wasiLibcUnixSolarishEndutent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutent")
private external fun wasiLibcUnixSolarishGetutent(): Int

public actual fun getutent(): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetutent().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutid")
private external fun wasiLibcUnixSolarishGetutid(p0: Int): Int

public actual fun getutid(u: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetutid(u.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutline")
private external fun wasiLibcUnixSolarishGetutline(p0: Int): Int

public actual fun getutline(u: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishGetutline(u.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPututline")
private external fun wasiLibcUnixSolarishPututline(p0: Int): Int

public actual fun pututline(u: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishPututline(u.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetutent")
private external fun wasiLibcUnixSolarishSetutent()

public actual fun setutent() {
    wasiLibcUnixSolarishSetutent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUtmpname")
private external fun wasiLibcUnixSolarishUtmpname(p0: Int): Int

public actual fun utmpname(file: ConstPtr): CInt =
    wasiLibcUnixSolarishUtmpname(file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutmp")
private external fun wasiLibcUnixSolarishGetutmp(p0: Int, p1: Int)

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    wasiLibcUnixSolarishGetutmp(ux.rawAddress.toInt(), u.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetutmpx")
private external fun wasiLibcUnixSolarishGetutmpx(p0: Int, p1: Int)

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    wasiLibcUnixSolarishGetutmpx(u.rawAddress.toInt(), ux.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUpdwtmp")
private external fun wasiLibcUnixSolarishUpdwtmp(p0: Int, p1: Int)

public actual fun updwtmp(file: ConstPtr, u: MutPtr) {
    wasiLibcUnixSolarishUpdwtmp(file.rawAddress.toInt(), u.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNtpAdjtime")
private external fun wasiLibcUnixSolarishNtpAdjtime(p0: Int): Int

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    wasiLibcUnixSolarishNtpAdjtime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishNtpGettime")
private external fun wasiLibcUnixSolarishNtpGettime(p0: Int): Int

public actual fun ntpGettime(buf: MutPtr): CInt =
    wasiLibcUnixSolarishNtpGettime(buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishTimerCreate")
private external fun wasiLibcUnixSolarishTimerCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixSolarishTimerCreate(clockId.toInt(), evp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishTimerDelete")
private external fun wasiLibcUnixSolarishTimerDelete(p0: Int): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixSolarishTimerDelete(timerid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishTimerGetoverrun")
private external fun wasiLibcUnixSolarishTimerGetoverrun(p0: Int): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixSolarishTimerGetoverrun(timerid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishTimerGettime")
private external fun wasiLibcUnixSolarishTimerGettime(p0: Int, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    wasiLibcUnixSolarishTimerGettime(timerid.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishTimerSettime")
private external fun wasiLibcUnixSolarishTimerSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    wasiLibcUnixSolarishTimerSettime(timerid.toInt(), flags.toInt(), value.rawAddress.toInt(), ovalue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGet")
private external fun wasiLibcUnixSolarishUcredGet(p0: Int): Int

public actual fun ucredGet(pid: PidT): MutPtr =
    MutPtr(wasiLibcUnixSolarishUcredGet(pid).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpeerucred")
private external fun wasiLibcUnixSolarishGetpeerucred(p0: Int, p1: Int): Int

public actual fun getpeerucred(fd: CInt, ucred: MutPtr): CInt =
    wasiLibcUnixSolarishGetpeerucred(fd.toInt(), ucred.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredFree")
private external fun wasiLibcUnixSolarishUcredFree(p0: Int)

public actual fun ucredFree(ucred: MutPtr) {
    wasiLibcUnixSolarishUcredFree(ucred.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGeteuid")
private external fun wasiLibcUnixSolarishUcredGeteuid(p0: Int): Int

public actual fun ucredGeteuid(ucred: ConstPtr): UidT =
    wasiLibcUnixSolarishUcredGeteuid(ucred.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetruid")
private external fun wasiLibcUnixSolarishUcredGetruid(p0: Int): Int

public actual fun ucredGetruid(ucred: ConstPtr): UidT =
    wasiLibcUnixSolarishUcredGetruid(ucred.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetsuid")
private external fun wasiLibcUnixSolarishUcredGetsuid(p0: Int): Int

public actual fun ucredGetsuid(ucred: ConstPtr): UidT =
    wasiLibcUnixSolarishUcredGetsuid(ucred.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetegid")
private external fun wasiLibcUnixSolarishUcredGetegid(p0: Int): Int

public actual fun ucredGetegid(ucred: ConstPtr): GidT =
    wasiLibcUnixSolarishUcredGetegid(ucred.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetrgid")
private external fun wasiLibcUnixSolarishUcredGetrgid(p0: Int): Int

public actual fun ucredGetrgid(ucred: ConstPtr): GidT =
    wasiLibcUnixSolarishUcredGetrgid(ucred.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetsgid")
private external fun wasiLibcUnixSolarishUcredGetsgid(p0: Int): Int

public actual fun ucredGetsgid(ucred: ConstPtr): GidT =
    wasiLibcUnixSolarishUcredGetsgid(ucred.rawAddress.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetgroups")
private external fun wasiLibcUnixSolarishUcredGetgroups(p0: Int, p1: Int): Int

public actual fun ucredGetgroups(ucred: ConstPtr, groups: MutPtr): CInt =
    wasiLibcUnixSolarishUcredGetgroups(ucred.rawAddress.toInt(), groups.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetpid")
private external fun wasiLibcUnixSolarishUcredGetpid(p0: Int): Int

public actual fun ucredGetpid(ucred: ConstPtr): PidT =
    wasiLibcUnixSolarishUcredGetpid(ucred.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetprojid")
private external fun wasiLibcUnixSolarishUcredGetprojid(p0: Int): Int

public actual fun ucredGetprojid(ucred: ConstPtr): ProjidT =
    wasiLibcUnixSolarishUcredGetprojid(ucred.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetzoneid")
private external fun wasiLibcUnixSolarishUcredGetzoneid(p0: Int): Int

public actual fun ucredGetzoneid(ucred: ConstPtr): ZoneidT =
    wasiLibcUnixSolarishUcredGetzoneid(ucred.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredGetpflags")
private external fun wasiLibcUnixSolarishUcredGetpflags(p0: Int, p1: Int): Int

public actual fun ucredGetpflags(ucred: ConstPtr, flags: CUint): CUint =
    wasiLibcUnixSolarishUcredGetpflags(ucred.rawAddress.toInt(), flags.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishUcredSize")
private external fun wasiLibcUnixSolarishUcredSize(): Long

public actual fun ucredSize(): SizeT =
    wasiLibcUnixSolarishUcredSize().toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetCreate")
private external fun wasiLibcUnixSolarishPsetCreate(p0: Int): Int

public actual fun psetCreate(newpset: MutPtr): CInt =
    wasiLibcUnixSolarishPsetCreate(newpset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetDestroy")
private external fun wasiLibcUnixSolarishPsetDestroy(p0: Int): Int

public actual fun psetDestroy(pset: PsetidT): CInt =
    wasiLibcUnixSolarishPsetDestroy(pset.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetAssign")
private external fun wasiLibcUnixSolarishPsetAssign(p0: Int, p1: Int, p2: Int): Int

public actual fun psetAssign(pset: PsetidT, cpu: ProcessoridT, opset: MutPtr): CInt =
    wasiLibcUnixSolarishPsetAssign(pset.toInt(), cpu.toInt(), opset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetInfo")
private external fun wasiLibcUnixSolarishPsetInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun psetInfo(pset: PsetidT, tpe: MutPtr, numcpus: MutPtr, cpulist: MutPtr): CInt =
    wasiLibcUnixSolarishPsetInfo(pset.toInt(), tpe.rawAddress.toInt(), numcpus.rawAddress.toInt(), cpulist.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetBind")
private external fun wasiLibcUnixSolarishPsetBind(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun psetBind(pset: PsetidT, idtype: IdtypeT, id: IdT, opset: MutPtr): CInt =
    wasiLibcUnixSolarishPsetBind(pset.toInt(), idtype.toInt(), id.toInt(), opset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetList")
private external fun wasiLibcUnixSolarishPsetList(p0: Int, p1: Int): Int

public actual fun psetList(pset: MutPtr, numpsets: MutPtr): CInt =
    wasiLibcUnixSolarishPsetList(pset.rawAddress.toInt(), numpsets.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetSetattr")
private external fun wasiLibcUnixSolarishPsetSetattr(p0: Int, p1: Int): Int

public actual fun psetSetattr(pset: PsetidT, attr: CUint): CInt =
    wasiLibcUnixSolarishPsetSetattr(pset.toInt(), attr.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPsetGetattr")
private external fun wasiLibcUnixSolarishPsetGetattr(p0: Int, p1: Int): Int

public actual fun psetGetattr(pset: PsetidT, attr: MutPtr): CInt =
    wasiLibcUnixSolarishPsetGetattr(pset.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishProcessorBind")
private external fun wasiLibcUnixSolarishProcessorBind(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun processorBind(idtype: IdtypeT, id: IdT, newBinding: ProcessoridT, oldBinding: MutPtr): CInt =
    wasiLibcUnixSolarishProcessorBind(idtype.toInt(), id.toInt(), newBinding.toInt(), oldBinding.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishPOnline")
private external fun wasiLibcUnixSolarishPOnline(p0: Int, p1: Int): Int

public actual fun pOnline(processorid: ProcessoridT, flag: CInt): CInt =
    wasiLibcUnixSolarishPOnline(processorid.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishProcessorInfo")
private external fun wasiLibcUnixSolarishProcessorInfo(p0: Int, p1: Int): Int

public actual fun processorInfo(processorid: ProcessoridT, infop: MutPtr): CInt =
    wasiLibcUnixSolarishProcessorInfo(processorid.toInt(), infop.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetexecname")
private external fun wasiLibcUnixSolarishGetexecname(): Int

public actual fun getexecname(): ConstPtr =
    ConstPtr(wasiLibcUnixSolarishGetexecname().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGethostid")
private external fun wasiLibcUnixSolarishGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixSolarishGethostid().toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpflags")
private external fun wasiLibcUnixSolarishGetpflags(p0: Int): Int

public actual fun getpflags(flags: CUint): CUint =
    wasiLibcUnixSolarishGetpflags(flags.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSetpflags")
private external fun wasiLibcUnixSolarishSetpflags(p0: Int, p1: Int): Int

public actual fun setpflags(flags: CUint, value: CUint): CInt =
    wasiLibcUnixSolarishSetpflags(flags.toInt(), value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSysinfo")
private external fun wasiLibcUnixSolarishSysinfo(p0: Int, p1: Int, p2: Long): Int

public actual fun sysinfo(command: CInt, buf: MutPtr, count: CLong): CInt =
    wasiLibcUnixSolarishSysinfo(command.toInt(), buf.rawAddress.toInt(), count.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishFaccessat")
private external fun wasiLibcUnixSolarishFaccessat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun faccessat(fd: CInt, path: ConstPtr, amode: CInt, flag: CInt): CInt =
    wasiLibcUnixSolarishFaccessat(fd.toInt(), path.rawAddress.toInt(), amode.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishDlIteratePhdr")
private external fun wasiLibcUnixSolarishDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixSolarishDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpagesize")
private external fun wasiLibcUnixSolarishGetpagesize(): Int

public actual fun getpagesize(): CInt =
    wasiLibcUnixSolarishGetpagesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetpagesizes")
private external fun wasiLibcUnixSolarishGetpagesizes(p0: Int, p1: Int): Int

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixSolarishGetpagesizes(pagesize.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMmapobj")
private external fun wasiLibcUnixSolarishMmapobj(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun mmapobj(fd: CInt, flags: CUint, storage: MutPtr, elements: MutPtr, arg: MutPtr): CInt =
    wasiLibcUnixSolarishMmapobj(fd.toInt(), flags.toInt(), storage.rawAddress.toInt(), elements.rawAddress.toInt(), arg.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishMeminfo")
private external fun wasiLibcUnixSolarishMeminfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun meminfo(inaddr: ConstPtr, addrCount: CInt, infoReq: ConstPtr, infoCount: CInt, outdata: MutPtr, validity: MutPtr): CInt =
    wasiLibcUnixSolarishMeminfo(inaddr.rawAddress.toInt(), addrCount.toInt(), infoReq.rawAddress.toInt(), infoCount.toInt(), outdata.rawAddress.toInt(), validity.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishStrsep")
private external fun wasiLibcUnixSolarishStrsep(p0: Int, p1: Int): Int

public actual fun strsep(string: MutPtr, delim: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishStrsep(string.rawAddress.toInt(), delim.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetisax")
private external fun wasiLibcUnixSolarishGetisax(p0: Int, p1: Int): Int

public actual fun getisax(array: MutPtr, n: CUint): CUint =
    wasiLibcUnixSolarishGetisax(array.rawAddress.toInt(), n.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishBacktrace")
private external fun wasiLibcUnixSolarishBacktrace(p0: Int, p1: Int): Int

public actual fun backtrace(buffer: MutPtr, size: CInt): CInt =
    wasiLibcUnixSolarishBacktrace(buffer.rawAddress.toInt(), size.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishBacktraceSymbols")
private external fun wasiLibcUnixSolarishBacktraceSymbols(p0: Int, p1: Int): Int

public actual fun backtraceSymbols(buffer: ConstPtr, size: CInt): MutPtr =
    MutPtr(wasiLibcUnixSolarishBacktraceSymbols(buffer.rawAddress.toInt(), size.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishBacktraceSymbolsFd")
private external fun wasiLibcUnixSolarishBacktraceSymbolsFd(p0: Int, p1: Int, p2: Int)

public actual fun backtraceSymbolsFd(buffer: ConstPtr, size: CInt, fd: CInt) {
    wasiLibcUnixSolarishBacktraceSymbolsFd(buffer.rawAddress.toInt(), size.toInt(), fd.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishGetoptLong")
private external fun wasiLibcUnixSolarishGetoptLong(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    wasiLibcUnixSolarishGetoptLong(argc.toInt(), argv.rawAddress.toInt(), optstring.rawAddress.toInt(), longopts.rawAddress.toInt(), longindex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSync")
private external fun wasiLibcUnixSolarishSync()

public actual fun sync() {
    wasiLibcUnixSolarishSync()
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioCancel")
private external fun wasiLibcUnixSolarishAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixSolarishAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioError")
private external fun wasiLibcUnixSolarishAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixSolarishAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioFsync")
private external fun wasiLibcUnixSolarishAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixSolarishAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioRead")
private external fun wasiLibcUnixSolarishAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixSolarishAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioReturn")
private external fun wasiLibcUnixSolarishAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixSolarishAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioSuspend")
private external fun wasiLibcUnixSolarishAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixSolarishAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioWaitn")
private external fun wasiLibcUnixSolarishAioWaitn(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun aioWaitn(aiocbList: MutPtr, nent: CUint, nwait: MutPtr, timeout: ConstPtr): CInt =
    wasiLibcUnixSolarishAioWaitn(aiocbList.rawAddress.toInt(), nent.toInt(), nwait.rawAddress.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishAioWrite")
private external fun wasiLibcUnixSolarishAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixSolarishAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLioListio")
private external fun wasiLibcUnixSolarishLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixSolarishLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishExternMajor")
private external fun wasiLibcUnixSolarishExternMajor(p0: Int, p1: Long): Int

public actual fun externMajor(version: CInt, devnum: DevT): MajorT =
    wasiLibcUnixSolarishExternMajor(version.toInt(), devnum.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishExternMinor")
private external fun wasiLibcUnixSolarishExternMinor(p0: Int, p1: Long): Int

public actual fun externMinor(version: CInt, devnum: DevT): MinorT =
    wasiLibcUnixSolarishExternMinor(version.toInt(), devnum.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishExternMakedev")
private external fun wasiLibcUnixSolarishExternMakedev(p0: Int, p1: Int, p2: Int): Long

public actual fun externMakedev(version: CInt, majdev: MajorT, mindev: MinorT): DevT =
    wasiLibcUnixSolarishExternMakedev(version.toInt(), majdev.toInt(), mindev.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishArc4random")
private external fun wasiLibcUnixSolarishArc4random(): Int

public actual fun arc4random(): UInt =
    wasiLibcUnixSolarishArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishArc4randomBuf")
private external fun wasiLibcUnixSolarishArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    wasiLibcUnixSolarishArc4randomBuf(buf.rawAddress.toInt(), nbytes.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishArc4randomUniform")
private external fun wasiLibcUnixSolarishArc4randomUniform(p0: Int): Int

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    wasiLibcUnixSolarishArc4randomUniform(upperBound.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSecureGetenv")
private external fun wasiLibcUnixSolarishSecureGetenv(p0: Int): Int

public actual fun secureGetenv(name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixSolarishSecureGetenv(name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishStrftime")
private external fun wasiLibcUnixSolarishStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr): SizeT =
    wasiLibcUnixSolarishStrftime(s.rawAddress.toInt(), maxsize.toLong(), format.rawAddress.toInt(), timeptr.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishStrftimeL")
private external fun wasiLibcUnixSolarishStrftimeL(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int): Long

public actual fun strftimeL(s: MutPtr, maxsize: SizeT, format: ConstPtr, timeptr: ConstPtr, loc: LocaleT): SizeT =
    wasiLibcUnixSolarishStrftimeL(s.rawAddress.toInt(), maxsize.toLong(), format.rawAddress.toInt(), timeptr.rawAddress.toInt(), loc.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSendfile")
private external fun wasiLibcUnixSolarishSendfile(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun sendfile(outFd: CInt, inFd: CInt, off: MutPtr, len: SizeT): SsizeT =
    wasiLibcUnixSolarishSendfile(outFd.toInt(), inFd.toInt(), off.rawAddress.toInt(), len.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSendfilev")
private external fun wasiLibcUnixSolarishSendfilev(p0: Int, p1: Int, p2: Int, p3: Int): Long

public actual fun sendfilev(fildes: CInt, vec: ConstPtr, sfvcnt: CInt, xferred: MutPtr): SsizeT =
    wasiLibcUnixSolarishSendfilev(fildes.toInt(), vec.rawAddress.toInt(), sfvcnt.toInt(), xferred.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpInit")
private external fun wasiLibcUnixSolarishLgrpInit(p0: Int): Long

public actual fun lgrpInit(view: LgrpViewT): LgrpCookieT =
    wasiLibcUnixSolarishLgrpInit(view.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpFini")
private external fun wasiLibcUnixSolarishLgrpFini(p0: Long): Int

public actual fun lgrpFini(cookie: LgrpCookieT): CInt =
    wasiLibcUnixSolarishLgrpFini(cookie.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpAffinityGet")
private external fun wasiLibcUnixSolarishLgrpAffinityGet(p0: Int, p1: Int, p2: Int): Int

public actual fun lgrpAffinityGet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT): LgrpAffinityT =
    wasiLibcUnixSolarishLgrpAffinityGet(idtype.toInt(), id.toInt(), lgrp.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpAffinitySet")
private external fun wasiLibcUnixSolarishLgrpAffinitySet(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lgrpAffinitySet(idtype: IdtypeT, id: IdT, lgrp: LgrpIdT, aff: LgrpAffinityT): CInt =
    wasiLibcUnixSolarishLgrpAffinitySet(idtype.toInt(), id.toInt(), lgrp.toInt(), aff.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpCpus")
private external fun wasiLibcUnixSolarishLgrpCpus(p0: Long, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun lgrpCpus(cookie: LgrpCookieT, lgrp: LgrpIdT, cpuids: MutPtr, count: CUint, content: LgrpContentT): CInt =
    wasiLibcUnixSolarishLgrpCpus(cookie.toLong(), lgrp.toInt(), cpuids.rawAddress.toInt(), count.toInt(), content.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpMemSize")
private external fun wasiLibcUnixSolarishLgrpMemSize(p0: Long, p1: Int, p2: Int, p3: Int): Long

public actual fun lgrpMemSize(cookie: LgrpCookieT, lgrp: LgrpIdT, tpe: LgrpMemSizeFlagT, content: LgrpContentT): LgrpMemSizeT =
    wasiLibcUnixSolarishLgrpMemSize(cookie.toLong(), lgrp.toInt(), tpe.toInt(), content.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpNlgrps")
private external fun wasiLibcUnixSolarishLgrpNlgrps(p0: Long): Int

public actual fun lgrpNlgrps(cookie: LgrpCookieT): CInt =
    wasiLibcUnixSolarishLgrpNlgrps(cookie.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpView")
private external fun wasiLibcUnixSolarishLgrpView(p0: Long): Int

public actual fun lgrpView(cookie: LgrpCookieT): LgrpViewT =
    wasiLibcUnixSolarishLgrpView(cookie.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpHome")
private external fun wasiLibcUnixSolarishLgrpHome(p0: Int, p1: Int): Int

public actual fun lgrpHome(idtype: IdtypeT, id: IdT): LgrpIdT =
    wasiLibcUnixSolarishLgrpHome(idtype.toInt(), id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpVersion")
private external fun wasiLibcUnixSolarishLgrpVersion(p0: Int): Int

public actual fun lgrpVersion(version: CInt): CInt =
    wasiLibcUnixSolarishLgrpVersion(version.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpResources")
private external fun wasiLibcUnixSolarishLgrpResources(p0: Long, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun lgrpResources(cookie: LgrpCookieT, lgrp: LgrpIdT, lgrps: MutPtr, count: CUint, tpe: LgrpRsrcT): CInt =
    wasiLibcUnixSolarishLgrpResources(cookie.toLong(), lgrp.toInt(), lgrps.rawAddress.toInt(), count.toInt(), tpe.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishLgrpRoot")
private external fun wasiLibcUnixSolarishLgrpRoot(p0: Long): Int

public actual fun lgrpRoot(cookie: LgrpCookieT): LgrpIdT =
    wasiLibcUnixSolarishLgrpRoot(cookie.toLong()).toCInt()
