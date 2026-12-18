@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.dragonfly

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.KeyT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixBsdFreebsdlikeDragonflyNapiAddon(): JsAny?

private val unixBsdFreebsdlikeDragonflyNapiAddon: JsAny? = loadUnixBsdFreebsdlikeDragonflyNapiAddon()

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeDragonflyErrnoLocation()")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyErrnoLocation(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeDragonflySetgrent()")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySetgrent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyMprotect(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflySetutxdb(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySetutxdb(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflyDevnameR(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyDevnameR(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflyWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyWaitid(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyFreelocale(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflyLwpRtprio(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyLwpRtprio(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyStatfs(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyFstatfs(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyUname(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflyMemmem(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyMemmem(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflySchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySchedGetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflySchedSetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySchedSetaffinity(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixBsdFreebsdlikeDragonflySchedGetcpu()")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySchedGetcpu(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixBsdFreebsdlikeDragonflySetproctitle(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySetproctitle(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyShmget(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyShmget(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyShmat(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyShmat(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyShmdt(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyShmdt(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyShmctl(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyShmctl(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflyProcctl(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyProcctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyUpdwtmpx(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyUpdwtmpx(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyGetlastlogx(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyGetlastlogx(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyUpdlastlogx(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyUpdlastlogx(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyGetutxuser(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyGetutxuser(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyUtmpxname(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyUtmpxname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflySysCheckpoint(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflySysCheckpoint(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyUmtxSleep(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyUmtxSleep(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyUmtxWakeup(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyUmtxWakeup(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyDirname(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyDirname(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyBasename(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyBasename(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyGetmntinfo(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyGetmntinfo(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyGetmntvinfo(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyGetmntvinfo(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyClosefrom(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyClosefrom(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyAioCancel(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyAioError(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioError(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyAioFsync(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioFsync(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyAioRead(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioRead(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyAioReturn(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioReturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyAioSuspend(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioSuspend(addon: JsAny?, p0: String, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixBsdFreebsdlikeDragonflyAioWrite(p0)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyAioWrite(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixBsdFreebsdlikeDragonflyLioListio(p0, p1, p2, p3)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyLioListio(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyReallocf(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyReallocf(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixBsdFreebsdlikeDragonflyFreezero(p0, p1)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyFreezero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(p0, p1, p2)")
private external fun wasmLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(addon: JsAny?, p0: String, p1: String, p2: String): String

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyErrnoLocation(unixBsdFreebsdlikeDragonflyNapiAddon).toLong())

public actual fun setgrent() {
    wasmLibcUnixBsdFreebsdlikeDragonflySetgrent(unixBsdFreebsdlikeDragonflyNapiAddon)
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyMprotect(unixBsdFreebsdlikeDragonflyNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun setutxdb(type: CUint, file: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflySetutxdb(unixBsdFreebsdlikeDragonflyNapiAddon, type.toInt(), file.rawAddress.toString()).toCInt()

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(unixBsdFreebsdlikeDragonflyNapiAddon, iocbp.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyDevnameR(unixBsdFreebsdlikeDragonflyNapiAddon, dev.toInt(), mode.toInt(), buf.rawAddress.toString(), len.toLong().toString()).toLong())

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyWaitid(unixBsdFreebsdlikeDragonflyNapiAddon, idtype.toInt(), id.toString(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixBsdFreebsdlikeDragonflyFreelocale(unixBsdFreebsdlikeDragonflyNapiAddon, loc.rawAddress.toString())
}

public actual fun lwpRtprio(function: CInt, pid: PidT, lwpid: LwpidT, rtp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyLwpRtprio(unixBsdFreebsdlikeDragonflyNapiAddon, function.toInt(), pid, lwpid, rtp.rawAddress.toString()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyStatfs(unixBsdFreebsdlikeDragonflyNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyFstatfs(unixBsdFreebsdlikeDragonflyNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyUname(unixBsdFreebsdlikeDragonflyNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyMemmem(unixBsdFreebsdlikeDragonflyNapiAddon, haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()).toLong())

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(unixBsdFreebsdlikeDragonflyNapiAddon, lock.rawAddress.toString(), pshared.toInt()).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(unixBsdFreebsdlikeDragonflyNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(unixBsdFreebsdlikeDragonflyNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(unixBsdFreebsdlikeDragonflyNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(unixBsdFreebsdlikeDragonflyNapiAddon, lock.rawAddress.toString()).toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflySchedGetaffinity(unixBsdFreebsdlikeDragonflyNapiAddon, pid, cpusetsize.toLong().toString(), mask.rawAddress.toString()).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, mask: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflySchedSetaffinity(unixBsdFreebsdlikeDragonflyNapiAddon, pid, cpusetsize.toLong().toString(), mask.rawAddress.toString()).toCInt()

public actual fun schedGetcpu(): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflySchedGetcpu(unixBsdFreebsdlikeDragonflyNapiAddon).toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasmLibcUnixBsdFreebsdlikeDragonflySetproctitle(unixBsdFreebsdlikeDragonflyNapiAddon, fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyShmget(unixBsdFreebsdlikeDragonflyNapiAddon, key.toLong().toString(), size.toLong().toString(), shmflg.toInt()).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyShmat(unixBsdFreebsdlikeDragonflyNapiAddon, shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyShmdt(unixBsdFreebsdlikeDragonflyNapiAddon, shmaddr.rawAddress.toString()).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyShmctl(unixBsdFreebsdlikeDragonflyNapiAddon, shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyProcctl(unixBsdFreebsdlikeDragonflyNapiAddon, idtype.toInt(), id.toString(), cmd.toInt(), data.rawAddress.toString()).toCInt()

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyUpdwtmpx(unixBsdFreebsdlikeDragonflyNapiAddon, file.rawAddress.toString(), ut.rawAddress.toString()).toCInt()

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyGetlastlogx(unixBsdFreebsdlikeDragonflyNapiAddon, fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()).toLong())

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyUpdlastlogx(unixBsdFreebsdlikeDragonflyNapiAddon, fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()).toCInt()

public actual fun getutxuser(name: ConstPtr): Utmpx {
    val kmRetLayout = Utmpx.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasmLibcUnixBsdFreebsdlikeDragonflyGetutxuser(unixBsdFreebsdlikeDragonflyNapiAddon, name.rawAddress.toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun utmpxname(file: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyUtmpxname(unixBsdFreebsdlikeDragonflyNapiAddon, file.rawAddress.toString()).toCInt()

public actual fun sysCheckpoint(tpe: CInt, fd: CInt, pid: PidT, retval: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflySysCheckpoint(unixBsdFreebsdlikeDragonflyNapiAddon, tpe.toInt(), fd.toInt(), pid, retval.toInt()).toCInt()

public actual fun umtxSleep(ptr: ConstPtr, value: CInt, timeout: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyUmtxSleep(unixBsdFreebsdlikeDragonflyNapiAddon, ptr.rawAddress.toString(), value.toInt(), timeout.toInt()).toCInt()

public actual fun umtxWakeup(ptr: ConstPtr, count: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyUmtxWakeup(unixBsdFreebsdlikeDragonflyNapiAddon, ptr.rawAddress.toString(), count.toInt()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyDirname(unixBsdFreebsdlikeDragonflyNapiAddon, path.rawAddress.toString()).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyBasename(unixBsdFreebsdlikeDragonflyNapiAddon, path.rawAddress.toString()).toLong())

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyGetmntinfo(unixBsdFreebsdlikeDragonflyNapiAddon, mntbufp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getmntvinfo(mntbufp: MutPtr, mntvbufp: MutPtr, flags: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyGetmntvinfo(unixBsdFreebsdlikeDragonflyNapiAddon, mntbufp.rawAddress.toString(), mntvbufp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyClosefrom(unixBsdFreebsdlikeDragonflyNapiAddon, lowfd.toInt()).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioCancel(unixBsdFreebsdlikeDragonflyNapiAddon, fd.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioError(unixBsdFreebsdlikeDragonflyNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioFsync(unixBsdFreebsdlikeDragonflyNapiAddon, op.toInt(), aiocbp.rawAddress.toString()).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioRead(unixBsdFreebsdlikeDragonflyNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioReturn(unixBsdFreebsdlikeDragonflyNapiAddon, aiocbp.rawAddress.toString()).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioSuspend(unixBsdFreebsdlikeDragonflyNapiAddon, aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyAioWrite(unixBsdFreebsdlikeDragonflyNapiAddon, aiocbp.rawAddress.toString()).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasmLibcUnixBsdFreebsdlikeDragonflyLioListio(unixBsdFreebsdlikeDragonflyNapiAddon, mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()).toCInt()

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyReallocf(unixBsdFreebsdlikeDragonflyNapiAddon, ptr.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    wasmLibcUnixBsdFreebsdlikeDragonflyFreezero(unixBsdFreebsdlikeDragonflyNapiAddon, ptr.rawAddress.toString(), size.toLong().toString())
}

public actual fun kvmVmMapEntryFirst(kvm: MutPtr, map: VmMapT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(unixBsdFreebsdlikeDragonflyNapiAddon, kvm.rawAddress.toString(), map.rawAddress.toString(), entry.rawAddress.toString()).toLong())

public actual fun kvmVmMapEntryNext(kvm: MutPtr, map: VmMapEntryT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr(wasmLibcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(unixBsdFreebsdlikeDragonflyNapiAddon, kvm.rawAddress.toString(), map.rawAddress.toString(), entry.rawAddress.toString()).toLong())
