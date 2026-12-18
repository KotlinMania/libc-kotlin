@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGettimeofday")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGettimeofday(p0: Int, p1: Int): Int

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSettimeofday")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSettimeofday(p0: Int, p1: Int): Int

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdSettimeofday(tp.rawAddress.toInt(), tz.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPledge")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPledge(p0: Int, p1: Int): Int

public actual fun pledge(promises: ConstPtr, execpromises: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPledge(promises.rawAddress.toInt(), execpromises.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdUnveil")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdUnveil(p0: Int, p1: Int): Int

public actual fun unveil(path: ConstPtr, permissions: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdUnveil(path.rawAddress.toInt(), permissions.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdStrtonum")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdStrtonum(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    wasiLibcUnixBsdNetbsdlikeOpenbsdStrtonum(nptr.rawAddress.toInt(), minval.toLong(), maxval.toLong(), errstr.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdDup3")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdChflags")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdChflags(p0: Int, p1: Int): Int

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdChflags(path.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdFchflags")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdFchflags(p0: Int, p1: Int): Int

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdFchflags(fd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdChflagsat")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdChflagsat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUint, atflag: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdChflagsat(fd.toInt(), path.rawAddress.toInt(), flags.toInt(), atflag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdDirfd")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdDirfd(p0: Int): Int

public actual fun dirfd(dirp: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdDirfd(dirp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGetnameinfo")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGetnameinfo(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int, p5: Long, p6: Int): Int

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGetnameinfo(sa.rawAddress.toInt(), salen.toInt(), host.rawAddress.toInt(), hostlen.toLong(), serv.rawAddress.toInt(), servlen.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGetresgid")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGetresgid(rgid.rawAddress.toInt(), egid.rawAddress.toInt(), sgid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGetresuid")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGetresuid(ruid.rawAddress.toInt(), euid.rawAddress.toInt(), suid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdKevent")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdKevent(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdKevent(kq.toInt(), changelist.rawAddress.toInt(), nchanges.toInt(), eventlist.rawAddress.toInt(), nevents.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdMprotect")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdMprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGetthrid")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGetthrid(): Int

public actual fun getthrid(): PidT =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGetthrid()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(attr.rawAddress.toInt(), guardsize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(p0: Int, p1: Long): Int

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(attr.rawAddress.toInt(), guardsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadMainNp")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadMainNp(): Int

public actual fun pthreadMainNp(): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadMainNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(p0: Long, p1: Int, p2: Long)

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(tid.toLong(), name.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(p0: Long, p1: Int)

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(tid.toLong(), name.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(p0: Long, p1: Int): Int

public actual fun pthreadStacksegNp(thread: PthreadT, sinfo: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(thread.toLong(), sinfo.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdOpenpty")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdForkpty")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasiLibcUnixBsdNetbsdlikeOpenbsdForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSysctl")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdSysctl(name.rawAddress.toInt(), namelen.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSetresgid")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSetresgid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSetresuid")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSetresuid(p0: Int, p1: Int, p2: Int): Int

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdPtrace")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdPtrace(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun ptrace(request: CInt, pid: PidT, addr: CaddrT, data: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdPtrace(request.toInt(), pid, addr.rawAddress.toInt(), data.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdUtrace")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdUtrace(p0: Int, p1: Int, p2: Long): Int

public actual fun utrace(label: ConstPtr, addr: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdUtrace(label.rawAddress.toInt(), addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdMemmem")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdUselocale")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdUselocale(p0: Int): Int

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdUselocale(loc.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdFreelocale")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdFreelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdFreelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdNewlocale")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdNewlocale(p0: Int, p1: Int, p2: Int): Int

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdNewlocale(mask.toInt(), locale.rawAddress.toInt(), base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdDuplocale")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdDuplocale(p0: Int): Int

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdDuplocale(base.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdExplicitBzero")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdExplicitBzero(s.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSetproctitle")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSetproctitle(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long)

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdSetproctitle(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdFreezero")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdFreezero(p0: Int, p1: Long)

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdFreezero(ptr.rawAddress.toInt(), size.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdMallocConceal")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdMallocConceal(p0: Long): Int

public actual fun mallocConceal(size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdMallocConceal(size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdCallocConceal")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdCallocConceal(p0: Long, p1: Long): Int

public actual fun callocConceal(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdCallocConceal(nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(p0: Long)

public actual fun srand48Deterministic(seed: CLong) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(seed.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(p0: Int): Int

public actual fun seed48Deterministic(xseed: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(xseed.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(p0: Int)

public actual fun lcong48Deterministic(p: MutPtr) {
    wasiLibcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdLsearch")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdLsearch(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdLsearch(key.rawAddress.toInt(), base.rawAddress.toInt(), nelp.rawAddress.toInt(), width.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdLfind")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdLfind(p0: Int, p1: Int, p2: Int, p3: Long, p4: Int): Int

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdLfind(key.rawAddress.toInt(), base.rawAddress.toInt(), nelp.rawAddress.toInt(), width.toLong(), (compar?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdHcreate")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdHcreate(p0: Long): Int

public actual fun hcreate(nelt: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdHcreate(nelt.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdHdestroy")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdHdestroy()

public actual fun hdestroy() {
    wasiLibcUnixBsdNetbsdlikeOpenbsdHdestroy()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdHsearch")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdHsearch(p0: Int, p1: Int): Int

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdHsearch(entryAddr.toInt(), action.toInt()).toUInt().toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdFutex")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdFutex(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun futex(uaddr: MutPtr, op: CInt, value: CInt, timeout: ConstPtr, uaddr2: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdFutex(uaddr.rawAddress.toInt(), op.toInt(), value.toInt(), timeout.rawAddress.toInt(), uaddr2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdMimmutable")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdMimmutable(p0: Int, p1: Long): Int

public actual fun mimmutable(addr: MutPtr, len: SizeT): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdMimmutable(addr.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdReboot")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdReboot(p0: Int): Int

public actual fun reboot(mode: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdReboot(mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdStatfs")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdFstatfs")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGetmntinfo")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGetmntinfo(p0: Int, p1: Int): Int

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGetmntinfo(mntbufp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdGetfsstat")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdGetfsstat(p0: Int, p1: Long, p2: Int): Int

public actual fun getfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdGetfsstat(buf.rawAddress.toInt(), bufsize.toLong(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdElfAuxInfo")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(aux.toInt(), buf.rawAddress.toInt(), buflen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdBacktrace")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdBacktrace(p0: Int, p1: Long): Long

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    wasiLibcUnixBsdNetbsdlikeOpenbsdBacktrace(addrlist.rawAddress.toInt(), len.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(p0: Int, p1: Long): Int

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(addrlist.rawAddress.toInt(), len.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(p0: Int, p1: Long, p2: Int): Int

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    wasiLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(addrlist.rawAddress.toInt(), len.toLong(), fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt")
private external fun wasiLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(p0: Int, p1: Long, p2: Int): Int

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(addrlist.rawAddress.toInt(), len.toLong(), fmt.rawAddress.toInt()).toUInt().toLong())
