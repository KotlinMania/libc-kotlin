@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val unixBsdNetbsdlikeOpenbsdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun settimeofday(tp: ConstPtr, tz: ConstPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun pledge(promises: ConstPtr, execpromises: ConstPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPledge(promises.rawAddress.toString(), execpromises.rawAddress.toString()) as Int).toCInt()

public actual fun unveil(path: ConstPtr, permissions: ConstPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdUnveil(path.rawAddress.toString(), permissions.rawAddress.toString()) as Int).toCInt()

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdStrtonum(nptr.rawAddress.toString(), minval.toLong().toString(), maxval.toLong().toString(), errstr.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdDup3(src.toInt(), dst.toInt(), flags.toInt()) as Int).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUint): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdChflags(path.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun fchflags(fd: CInt, flags: CUint): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdFchflags(fd.toInt(), flags.toInt()) as Int).toCInt()

public actual fun chflagsat(fd: CInt, path: ConstPtr, flags: CUint, atflag: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdChflagsat(fd.toInt(), path.rawAddress.toString(), flags.toInt(), atflag.toInt()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGetresgid(rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()) as Int).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGetresuid(ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()) as Int).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdKevent(kq.toInt(), changelist.rawAddress.toString(), nchanges.toInt(), eventlist.rawAddress.toString(), nevents.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun getthrid(): PidT =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGetthrid() as Int)

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMainNp(): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadMainNp() as Int).toCInt()

public actual fun pthreadGetNameNp(tid: PthreadT, name: MutPtr, len: SizeT) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(tid.toLong().toString(), name.rawAddress.toString(), len.toLong().toString())
}

public actual fun pthreadSetNameNp(tid: PthreadT, name: ConstPtr) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(tid.toLong().toString(), name.rawAddress.toString())
}

public actual fun pthreadStacksegNp(thread: PthreadT, sinfo: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(thread.toLong().toString(), sinfo.rawAddress.toString()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSysctl(name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()) as Int).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()) as Int).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: CaddrT, data: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdPtrace(request.toInt(), pid, addr.rawAddress.toString(), data.toInt()) as Int).toCInt()

public actual fun utrace(label: ConstPtr, addr: ConstPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdUtrace(label.rawAddress.toString(), addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdFreelocale(loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdExplicitBzero(s.rawAddress.toString(), len.toLong().toString())
}

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSetproctitle(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdFreezero(ptr.rawAddress.toString(), size.toLong().toString())
}

public actual fun mallocConceal(size: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdMallocConceal(size.toLong().toString()) as String).toLong())

public actual fun callocConceal(nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdCallocConceal(nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun srand48Deterministic(seed: CLong) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(seed.toLong().toString())
}

public actual fun seed48Deterministic(xseed: MutPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(xseed.rawAddress.toString()) as String).toLong())

public actual fun lcong48Deterministic(p: MutPtr) {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(p.rawAddress.toString())
}

public actual fun lsearch(key: ConstPtr, base: MutPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdLsearch(key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun lfind(key: ConstPtr, base: ConstPtr, nelp: MutPtr, width: SizeT, compar: CFnPtr?): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdLfind(key.rawAddress.toString(), base.rawAddress.toString(), nelp.rawAddress.toString(), width.toLong().toString(), (compar?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun hcreate(nelt: SizeT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdHcreate(nelt.toLong().toString()) as Int).toCInt()

public actual fun hdestroy() {
    unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdHdestroy()
}

public actual fun hsearch(entry: Entry, action: Action): MutPtr {
    val entryLayout = Entry.TYPE_LAYOUT
    val entrySize = maxOf(1L, entryLayout.sizeBytes)
    val entryAlign = maxOf(1L, entryLayout.alignBytes)
    var entryAddr = 0L
    try {
        entryAddr = kmAlloc(entrySize, entryAlign)
        entryLayout.writeNative(entryAddr, entry)
        val kmResult = MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdHsearch(entryAddr.toString(), action.toInt()) as String).toLong())
        return kmResult
    } finally {
        if (entryAddr != 0L) kmDealloc(entryAddr, entrySize, entryAlign)
    }
}

public actual fun futex(uaddr: MutPtr, op: CInt, value: CInt, timeout: ConstPtr, uaddr2: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdFutex(uaddr.rawAddress.toString(), op.toInt(), value.toInt(), timeout.rawAddress.toString(), uaddr2.rawAddress.toString()) as Int).toCInt()

public actual fun mimmutable(addr: MutPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdMimmutable(addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun reboot(mode: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdReboot(mode.toInt()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGetmntinfo(mntbufp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdGetfsstat(buf.rawAddress.toString(), bufsize.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(aux.toInt(), buf.rawAddress.toString(), buflen.toInt()) as Int).toCInt()

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdBacktrace(addrlist.rawAddress.toString(), len.toLong().toString()) as String).toULong().toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(addrlist.rawAddress.toString(), len.toLong().toString()) as String).toLong())

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    (unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt()) as Int).toCInt()

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeOpenbsdNapiAddon.libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(addrlist.rawAddress.toString(), len.toLong().toString(), fmt.rawAddress.toString()) as String).toLong())
