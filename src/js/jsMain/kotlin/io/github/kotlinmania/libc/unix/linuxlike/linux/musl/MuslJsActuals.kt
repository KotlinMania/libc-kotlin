@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixLinuxlikeLinuxMuslNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPrlimit(pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toCLong()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: CUlonglong, dirfd: CInt, path: ConstPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslFanotifyMark(fd.toInt(), flags.toInt(), mask.toLong().toString(), dirfd.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPreadv2(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPwritev2(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun getauxval(type: CUlong): CUlong =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetauxval(type.toLong().toString()) as String).toULong().toCUlong()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslExplicitBzero(s.rawAddress.toString(), len.toLong().toString())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun adjtimex(buf: MutPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslAdjtimex(buf.rawAddress.toString()) as Int).toCInt()

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslClockAdjtime(clkId.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslCtermid(s.rawAddress.toString()) as String).toLong())

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslMemfdCreate(name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslMlock2(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslEuidaccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslEaccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslAsctimeR(tm.rawAddress.toString(), buf.rawAddress.toString()) as String).toLong())

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslDirname(path.rawAddress.toString()) as String).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslBasename(path.rawAddress.toString()) as String).toLong())

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(actions.rawAddress.toString(), path.rawAddress.toString()) as Int).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(actions.rawAddress.toString(), fd.toInt()) as Int).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun setutxent() {
    unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslSetutxent()
}

public actual fun endutxent() {
    unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslEndutxent()
}

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslUtmpxname(file.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(thread.rawAddress.toString(), retval.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    (unixLinuxlikeLinuxMuslNapiAddon.libcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(thread.rawAddress.toString(), retval.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()
