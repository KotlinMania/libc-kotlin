@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.MqdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAlloc
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixLinuxlikeLinuxGnuNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun fgetspentR(fp: MutPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuFgetspentR(fp.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun sgetspentR(s: ConstPtr, spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSgetspentR(s.rawAddress.toString(), spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun getspentR(spbuf: MutPtr, buf: MutPtr, buflen: SizeT, spbufp: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetspentR(spbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), spbufp.rawAddress.toString()) as Int).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuQsortR(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSendmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toInt(), flags.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun prlimit(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPrlimit(pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()) as Int).toCInt()

public actual fun prlimit64(pid: PidT, resource: RlimitResourceT, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPrlimit64(pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()) as Int).toCInt()

public actual fun utmpname(file: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuUtmpname(file.rawAddress.toString()) as Int).toCInt()

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuUtmpxname(file.rawAddress.toString()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSetutxent()
}

public actual fun endutxent() {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuEndutxent()
}

public actual fun getpt(): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetpt() as Int).toCInt()

public actual fun mallopt(param: CInt, value: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallopt(param.toInt(), value.toInt()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun getauxval(type: CUlong): CUlong =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetauxval(type.toLong().toString()) as String).toULong().toCUlong()

public actual fun adjtimex(buf: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuAdjtimex(buf.rawAddress.toString()) as Int).toCInt()

public actual fun ntpAdjtime(buf: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuNtpAdjtime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun ntpGettime(buf: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuNtpGettime(buf.rawAddress.toString()) as Int).toCInt()

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuClockAdjtime(clkId.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong().toString(), dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPreadv2(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPwritev2(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun preadv64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPreadv64v2(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun pwritev64v2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T, flags: CInt): SsizeT =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPwritev64v2(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuRenameat2(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuExplicitBzero(s.rawAddress.toString(), len.toLong().toString())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuCtermid(s.rawAddress.toString()) as String).toLong())

public actual fun backtrace(buf: MutPtr, sz: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuBacktrace(buf.rawAddress.toString(), sz.toInt()) as Int).toCInt()

public actual fun backtraceSymbols(buffer: ConstPtr, len: CInt): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuBacktraceSymbols(buffer.rawAddress.toString(), len.toInt()) as String).toLong())

public actual fun backtraceSymbolsFd(buffer: ConstPtr, len: CInt, fd: CInt) {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(buffer.rawAddress.toString(), len.toInt(), fd.toInt())
}

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGlob64(pattern.rawAddress.toString(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toString(), pglob.rawAddress.toString()) as Int).toCInt()

public actual fun globfree64(pglob: MutPtr) {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGlobfree64(pglob.rawAddress.toString())
}

public actual fun ptrace(request: CUint, vararg variadicArgs: Long): CLong =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toCLong()

public actual fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(attr.rawAddress.toString(), cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun getpriority(which: PriorityWhichT, who: IdT): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(attr.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(attr.rawAddress.toString(), value.toInt()) as Int).toCInt()

public actual fun pthreadSigqueue(thread: PthreadT, sig: CInt, value: Sigval): CInt {
    val valueLayout = Sigval.typeLayout()
    val valueSize = maxOf(1L, valueLayout.sizeBytes)
    val valueAlign = maxOf(1L, valueLayout.alignBytes)
    var valueAddr = 0L
    try {
        valueAddr = kmAlloc(valueSize, valueAlign)
        valueLayout.writeNative(valueAddr, value)
        val kmResult = (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadSigqueue(thread.toLong().toString(), sig.toInt(), valueAddr.toString()) as Int).toCInt()
        return kmResult
    } finally {
        if (valueAddr != 0L) kmDealloc(valueAddr, valueSize, valueAlign)
    }
}

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(thread.toLong().toString(), retval.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(thread.toLong().toString(), retval.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallinfo(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallinfo2(): Mallinfo2 {
    val kmRetLayout = Mallinfo2.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallinfo2(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocStats() {
    unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallocStats()
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallocInfo(options.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetpwentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetgrentR(grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun fgetpwentR(stream: MutPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuFgetpwentR(stream.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun fgetgrentR(stream: MutPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuFgetgrentR(stream.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun putpwent(p: ConstPtr, stream: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPutpwent(p.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun putgrent(grp: ConstPtr, stream: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPutgrent(grp.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun sethostid(hostid: CLong): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuSethostid(hostid.toLong().toString()) as Int).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMemfdCreate(name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMlock2(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuEuidaccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuEaccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuAsctimeR(tm.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(timep: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuCtimeR(timep.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuDirname(path.rawAddress.toString()) as String).toLong())

public actual fun posixBasename(path: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPosixBasename(path.rawAddress.toString()) as String).toLong())

public actual fun gnuBasename(path: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGnuBasename(path.rawAddress.toString()) as String).toLong())

public actual fun dlmopen(lmid: LmidT, filename: ConstPtr, flag: CInt): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuDlmopen(lmid.toLong().toString(), filename.rawAddress.toString(), flag.toInt()) as String).toLong())

public actual fun dlinfo(handle: MutPtr, request: CInt, info: MutPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuDlinfo(handle.rawAddress.toString(), request.toInt(), info.rawAddress.toString()) as Int).toCInt()

public actual fun dladdr1(addr: ConstPtr, info: MutPtr, extraInfo: MutPtr, flags: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuDladdr1(addr.rawAddress.toString(), info.rawAddress.toString(), extraInfo.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuDlvsym(handle.rawAddress.toString(), symbol.rawAddress.toString(), version.rawAddress.toString()) as String).toLong())

public actual fun mallocTrim(pad: SizeT): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMallocTrim(pad.toLong().toString()) as Int).toCInt()

public actual fun gnuGetLibcRelease(): ConstPtr =
    ConstPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGnuGetLibcRelease() as String).toLong())

public actual fun gnuGetLibcVersion(): ConstPtr =
    ConstPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGnuGetLibcVersion() as String).toLong())

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toString(), path.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddclosefromNp(actions: MutPtr, from: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(actions.rawAddress.toString(), from.toInt()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddtcsetpgrpNp(actions: MutPtr, tcfd: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(actions.rawAddress.toString(), tcfd.toInt()) as Int).toCInt()

public actual fun getmntentR(stream: MutPtr, mntbuf: MutPtr, buf: MutPtr, buflen: CInt): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuGetmntentR(stream.rawAddress.toString(), mntbuf.rawAddress.toString(), buf.rawAddress.toString(), buflen.toInt()) as String).toLong())

public actual fun execveat(dirfd: CInt, pathname: ConstPtr, argv: ConstPtr, envp: ConstPtr, flags: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuExecveat(dirfd.toInt(), pathname.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun closeRange(first: CUint, last: CUint, flags: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuCloseRange(first.toInt(), last.toInt(), flags.toInt()) as Int).toCInt()

public actual fun mqNotify(mqdes: MqdT, sevp: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMqNotify(mqdes.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun epollPwait2(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuEpollPwait2(epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun mempcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr((unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuMempcpy(dest.rawAddress.toString(), src.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    (unixLinuxlikeLinuxGnuNapiAddon.libcUnixLinuxlikeLinuxGnuTgkill(tgid, tid, sig.toInt()) as Int).toCInt()
