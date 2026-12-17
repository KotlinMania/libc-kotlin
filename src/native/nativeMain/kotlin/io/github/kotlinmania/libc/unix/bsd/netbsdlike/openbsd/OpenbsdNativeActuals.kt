@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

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
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdBacktrace
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdCallocConceal
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdChflags
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdChflagsat
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdDirfd
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdDup3
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdDuplocale
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdElfAuxInfo
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdExplicitBzero
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdFchflags
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdForkpty
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdFreelocale
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdFreezero
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdFstatfs
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdFutex
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGetfsstat
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGetmntinfo
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGetnameinfo
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGetresgid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGetresuid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGetthrid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdGettimeofday
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdHcreate
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdHdestroy
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdHsearch
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdKevent
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdLfind
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdLsearch
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdMallocConceal
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdMemmem
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdMimmutable
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdMprotect
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdNewlocale
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdOpenpty
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPledge
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadMainNp
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdPtrace
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdReboot
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSetproctitle
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSetresgid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSetresuid
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSettimeofday
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdStatfs
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdStrtonum
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdSysctl
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdUnveil
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdUselocale
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.cinterop.libcUnixBsdNetbsdlikeOpenbsdUtrace
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdGettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdSettimeofday(tp.rawAddress.toCPointer<ByteVar>(), tz.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pledge(promises: ConstPtr, execpromises: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPledge(promises.rawAddress.toCPointer<ByteVar>(), execpromises.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun unveil(path: ConstPtr, permissions: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdUnveil(path.rawAddress.toCPointer<ByteVar>(), permissions.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    libcUnixBsdNetbsdlikeOpenbsdStrtonum(nptr.rawAddress.toCPointer<ByteVar>(), minval.toLong(), maxval.toLong(), errstr.rawAddress.toCPointer<ByteVar>()).toCLonglong()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    libcUnixBsdNetbsdlikeOpenbsdChflags(path.rawAddress.toCPointer<ByteVar>(), flags.toUInt()).toCInt()

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    libcUnixBsdNetbsdlikeOpenbsdFchflags(fd.toInt(), flags.toUInt()).toCInt()

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUint, atflag: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdChflagsat(fd.toInt(), path.rawAddress.toCPointer<ByteVar>(), flags.toUInt(), atflag.toInt()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdDirfd(dirp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdGetnameinfo(sa.rawAddress.toCPointer<ByteVar>(), salen, host.rawAddress.toCPointer<ByteVar>(), hostlen.toULong(), serv.rawAddress.toCPointer<ByteVar>(), servlen.toULong(), flags.toInt()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdGetresgid(rgid.rawAddress.toCPointer<ByteVar>(), egid.rawAddress.toCPointer<ByteVar>(), sgid.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdGetresuid(ruid.rawAddress.toCPointer<ByteVar>(), euid.rawAddress.toCPointer<ByteVar>(), suid.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdKevent(kq.toInt(), changelist.rawAddress.toCPointer<ByteVar>(), nchanges.toInt(), eventlist.rawAddress.toCPointer<ByteVar>(), nevents.toInt(), timeout.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdMprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun getthrid(): PidT =
    libcUnixBsdNetbsdlikeOpenbsdGetthrid()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(attr.rawAddress.toCPointer<ByteVar>(), guardsize.toULong()).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadMainNp(): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPthreadMainNp().toCInt()

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    libcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(tid.toULong(), name.rawAddress.toCPointer<ByteVar>(), len.toULong())
}

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    libcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(tid.toULong(), name.rawAddress.toCPointer<ByteVar>())
}

public actual fun pthreadStacksegNp(thread: PthreadT, sinfo: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(thread.toULong(), sinfo.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdOpenpty(amaster.rawAddress.toCPointer<ByteVar>(), aslave.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    libcUnixBsdNetbsdlikeOpenbsdForkpty(amaster.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdSysctl(name.rawAddress.toCPointer<ByteVar>(), namelen.toUInt(), oldp.rawAddress.toCPointer<ByteVar>(), oldlenp.rawAddress.toCPointer<ByteVar>(), newp.rawAddress.toCPointer<ByteVar>(), newlen.toULong()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdSetresgid(rgid, egid, sgid).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdSetresuid(ruid, euid, suid).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: CaddrT, data: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdPtrace(request.toInt(), pid, addr.rawAddress.toCPointer<ByteVar>(), data.toInt()).toCInt()

public actual fun utrace(label: ConstPtr, addr: ConstPtr, len: SizeT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdUtrace(label.rawAddress.toCPointer<ByteVar>(), addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdMemmem(haystack.rawAddress.toCPointer<ByteVar>(), haystacklen.toULong(), needle.rawAddress.toCPointer<ByteVar>(), needlelen.toULong())?.toLong() ?: 0L)

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr((callback?.rawAddress ?: 0L).toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdUselocale(loc.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun freelocale(loc: LocaleT) {
    libcUnixBsdNetbsdlikeOpenbsdFreelocale(loc.rawAddress.toCPointer<ByteVar>())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdNewlocale(mask.toInt(), locale.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdDuplocale(base.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    libcUnixBsdNetbsdlikeOpenbsdExplicitBzero(s.rawAddress.toCPointer<ByteVar>(), len.toULong())
}

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    libcUnixBsdNetbsdlikeOpenbsdSetproctitle(fmt.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    libcUnixBsdNetbsdlikeOpenbsdFreezero(ptr.rawAddress.toCPointer<ByteVar>(), size.toULong())
}

public actual fun mallocConceal(size: SizeT): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdMallocConceal(size.toULong())?.toLong() ?: 0L)

public actual fun callocConceal(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdCallocConceal(nmemb.toULong(), size.toULong())?.toLong() ?: 0L)

public actual fun srand48Deterministic(seed: CLong) {
    libcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(seed.toLong())
}

public actual fun seed48Deterministic(xseed: MutPtr): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(xseed.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun lcong48Deterministic(p: MutPtr) {
    libcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(p.rawAddress.toCPointer<ByteVar>())
}

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdLsearch(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), nelp.rawAddress.toCPointer<ByteVar>(), width.toULong(), (compar?.rawAddress ?: 0L).toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdLfind(key.rawAddress.toCPointer<ByteVar>(), base.rawAddress.toCPointer<ByteVar>(), nelp.rawAddress.toCPointer<ByteVar>(), width.toULong(), (compar?.rawAddress ?: 0L).toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun hcreate(nelt: SizeT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdHcreate(nelt.toULong()).toCInt()

public actual fun hdestroy() {
    libcUnixBsdNetbsdlikeOpenbsdHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr(libcUnixBsdNetbsdlikeOpenbsdHsearch(entryAddr.toCPointer<ByteVar>(), action.toUInt())?.toLong() ?: 0L)
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun futex(uaddr: MutPtr, op: CInt, value: CInt, timeout: ConstPtr, uaddr2: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdFutex(uaddr.rawAddress.toCPointer<ByteVar>(), op.toInt(), value.toInt(), timeout.rawAddress.toCPointer<ByteVar>(), uaddr2.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mimmutable(addr: MutPtr, len: SizeT): CInt =
    libcUnixBsdNetbsdlikeOpenbsdMimmutable(addr.rawAddress.toCPointer<ByteVar>(), len.toULong()).toCInt()

public actual fun reboot(mode: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdReboot(mode.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdStatfs(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    libcUnixBsdNetbsdlikeOpenbsdFstatfs(fd.toInt(), buf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdGetmntinfo(mntbufp.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun getfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdGetfsstat(buf.rawAddress.toCPointer<ByteVar>(), bufsize.toULong(), flags.toInt()).toCInt()

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(aux.toInt(), buf.rawAddress.toCPointer<ByteVar>(), buflen.toInt()).toCInt()

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    libcUnixBsdNetbsdlikeOpenbsdBacktrace(addrlist.rawAddress.toCPointer<ByteVar>(), len.toULong()).toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(addrlist.rawAddress.toCPointer<ByteVar>(), len.toULong())?.toLong() ?: 0L)

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(addrlist.rawAddress.toCPointer<ByteVar>(), len.toULong(), fd.toInt()).toCInt()

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(addrlist.rawAddress.toCPointer<ByteVar>(), len.toULong(), fmt.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
