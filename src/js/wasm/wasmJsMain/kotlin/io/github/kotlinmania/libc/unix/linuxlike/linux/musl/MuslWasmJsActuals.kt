@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl

import io.github.kotlinmania.libc.*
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

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxMuslNapiAddon(): JsAny?

private val unixLinuxlikeLinuxMuslNapiAddon: JsAny? = loadUnixLinuxlikeLinuxMuslNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslPrlimit(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPrlimit(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslGettimeofday(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslPtrace(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPtrace(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslGetpriority(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslFanotifyMark(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslFanotifyMark(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslPreadv2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPreadv2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslPwritev2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPwritev2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslGetauxval(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetauxval(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslExplicitBzero(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslAdjtimex(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslAdjtimex(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslClockAdjtime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslClockAdjtime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslCtermid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslCtermid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslMemfdCreate(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslMemfdCreate(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslMlock2(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslMlock2(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslMallocUsableSize(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslMallocUsableSize(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslEuidaccess(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslEuidaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslEaccess(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslEaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslAsctimeR(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslAsctimeR(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslDirname(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslBasename(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetrandom(addon: JsAny?, p0: String, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslGetutxent()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetutxent(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslGetutxid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetutxid(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslGetutxline(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslGetutxline(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslPututxline(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPututxline(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslSetutxent()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslSetutxent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslEndutxent()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslEndutxent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslUtmpxname(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(addon: JsAny?, p0: String, p1: String, p2: String): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslGetrlimit(unixLinuxlikeLinuxMuslNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslSetrlimit(unixLinuxlikeLinuxMuslNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslPrlimit(unixLinuxlikeLinuxMuslNapiAddon, pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslGettimeofday(unixLinuxlikeLinuxMuslNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslPtrace(unixLinuxlikeLinuxMuslNapiAddon, request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong().toCLong()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslGetpriority(unixLinuxlikeLinuxMuslNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslSetpriority(unixLinuxlikeLinuxMuslNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun fanotifyMark(fd: CInt, flags: CUint, mask: CUlonglong, dirfd: CInt, path: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslFanotifyMark(unixLinuxlikeLinuxMuslNapiAddon, fd.toInt(), flags.toInt(), mask.toLong().toString(), dirfd.toInt(), path.rawAddress.toString()).toCInt()

public actual fun preadv2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxMuslPreadv2(unixLinuxlikeLinuxMuslNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()).toLong().toIsize()

public actual fun pwritev2(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeLinuxMuslPwritev2(unixLinuxlikeLinuxMuslNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString(), flags.toInt()).toLong().toIsize()

public actual fun getauxval(type: CUlong): CUlong =
    wasmLibcUnixLinuxlikeLinuxMuslGetauxval(unixLinuxlikeLinuxMuslNapiAddon, type.toLong().toString()).toULong().toCUlong()

public actual fun explicitBzero(s: MutPtr, len: SizeT) {
    wasmLibcUnixLinuxlikeLinuxMuslExplicitBzero(unixLinuxlikeLinuxMuslNapiAddon, s.rawAddress.toString(), len.toLong().toString())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslReallocarray(unixLinuxlikeLinuxMuslNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun adjtimex(buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslAdjtimex(unixLinuxlikeLinuxMuslNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun clockAdjtime(clkId: ClockidT, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslClockAdjtime(unixLinuxlikeLinuxMuslNapiAddon, clkId.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun ctermid(s: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslCtermid(unixLinuxlikeLinuxMuslNapiAddon, s.rawAddress.toString()).toLong())

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslMemfdCreate(unixLinuxlikeLinuxMuslNapiAddon, name.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CUint): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslMlock2(unixLinuxlikeLinuxMuslNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun mallocUsableSize(ptr: MutPtr): SizeT =
    wasmLibcUnixLinuxlikeLinuxMuslMallocUsableSize(unixLinuxlikeLinuxMuslNapiAddon, ptr.rawAddress.toString()).toULong().toUsize()

public actual fun euidaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslEuidaccess(unixLinuxlikeLinuxMuslNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun eaccess(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslEaccess(unixLinuxlikeLinuxMuslNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun asctimeR(tm: ConstPtr, buf: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslAsctimeR(unixLinuxlikeLinuxMuslNapiAddon, tm.rawAddress.toString(), buf.rawAddress.toString()).toLong())

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslDirname(unixLinuxlikeLinuxMuslNapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslBasename(unixLinuxlikeLinuxMuslNapiAddon, path.rawAddress.toString()).toLong())

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasmLibcUnixLinuxlikeLinuxMuslGetrandom(unixLinuxlikeLinuxMuslNapiAddon, buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun posixSpawnFileActionsAddchdirNp(actions: MutPtr, path: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(unixLinuxlikeLinuxMuslNapiAddon, actions.rawAddress.toString(), path.rawAddress.toString()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(actions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(unixLinuxlikeLinuxMuslNapiAddon, actions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun getutxent(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslGetutxent(unixLinuxlikeLinuxMuslNapiAddon).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslGetutxid(unixLinuxlikeLinuxMuslNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslGetutxline(unixLinuxlikeLinuxMuslNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeLinuxMuslPututxline(unixLinuxlikeLinuxMuslNapiAddon, ut.rawAddress.toString()).toLong())

public actual fun setutxent() {
    wasmLibcUnixLinuxlikeLinuxMuslSetutxent(unixLinuxlikeLinuxMuslNapiAddon)
}

public actual fun endutxent() {
    wasmLibcUnixLinuxlikeLinuxMuslEndutxent(unixLinuxlikeLinuxMuslNapiAddon)
}

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslUtmpxname(unixLinuxlikeLinuxMuslNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun pthreadTryjoinNp(thread: PthreadT, retval: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(unixLinuxlikeLinuxMuslNapiAddon, thread.rawAddress.toString(), retval.rawAddress.toString()).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(unixLinuxlikeLinuxMuslNapiAddon, thread.rawAddress.toString(), retval.rawAddress.toString(), abstime.rawAddress.toString()).toCInt()
