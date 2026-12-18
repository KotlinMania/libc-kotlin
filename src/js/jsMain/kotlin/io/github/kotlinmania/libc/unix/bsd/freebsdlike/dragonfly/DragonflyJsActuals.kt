@file:OptIn(ExperimentalUnsignedTypes::class)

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

private val unixBsdFreebsdlikeDragonflyNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun errnoLocation(): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyErrnoLocation() as String).toLong())

public actual fun setgrent() {
    unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySetgrent()
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun setutxdb(type: CUint, file: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySetutxdb(type.toInt(), file.rawAddress.toString()) as Int).toCInt()

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(iocbp.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyDevnameR(dev.toInt(), mode.toInt(), buf.rawAddress.toString(), len.toLong().toString()) as String).toLong())

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyWaitid(idtype.toInt(), id.toString(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun freelocale(loc: LocaleT) {
    unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyFreelocale(loc.rawAddress.toString())
}

public actual fun lwpRtprio(function: CInt, pid: PidT, lwpid: LwpidT, rtp: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyLwpRtprio(function.toInt(), pid, lwpid, rtp.rawAddress.toString()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun uname(buf: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, mask: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySchedGetaffinity(pid, cpusetsize.toLong().toString(), mask.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, mask: ConstPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySchedSetaffinity(pid, cpusetsize.toLong().toString(), mask.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetcpu(): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySchedGetcpu() as Int).toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySetproctitle(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyShmget(key.toLong().toString(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyProcctl(idtype.toInt(), id.toString(), cmd.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyUpdwtmpx(file.rawAddress.toString(), ut.rawAddress.toString()) as Int).toCInt()

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyGetlastlogx(fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()) as String).toLong())

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyUpdlastlogx(fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()) as Int).toCInt()

public actual fun getutxuser(name: ConstPtr): Utmpx {
    val kmRetLayout = Utmpx.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyGetutxuser(name.rawAddress.toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun utmpxname(file: ConstPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyUtmpxname(file.rawAddress.toString()) as Int).toCInt()

public actual fun sysCheckpoint(tpe: CInt, fd: CInt, pid: PidT, retval: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflySysCheckpoint(tpe.toInt(), fd.toInt(), pid, retval.toInt()) as Int).toCInt()

public actual fun umtxSleep(ptr: ConstPtr, value: CInt, timeout: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyUmtxSleep(ptr.rawAddress.toString(), value.toInt(), timeout.toInt()) as Int).toCInt()

public actual fun umtxWakeup(ptr: ConstPtr, count: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyUmtxWakeup(ptr.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyDirname(path.rawAddress.toString()) as String).toLong())

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyBasename(path.rawAddress.toString()) as String).toLong())

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyGetmntinfo(mntbufp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getmntvinfo(mntbufp: MutPtr, mntvbufp: MutPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyGetmntvinfo(mntbufp.rawAddress.toString(), mntvbufp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun closefrom(lowfd: CInt): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyClosefrom(lowfd.toInt()) as Int).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun reallocf(ptr: MutPtr, size: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyReallocf(ptr.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun freezero(ptr: MutPtr, size: SizeT) {
    unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyFreezero(ptr.rawAddress.toString(), size.toLong().toString())
}

public actual fun kvmVmMapEntryFirst(kvm: MutPtr, map: VmMapT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(kvm.rawAddress.toString(), map.rawAddress.toString(), entry.rawAddress.toString()) as String).toLong())

public actual fun kvmVmMapEntryNext(kvm: MutPtr, map: VmMapEntryT, entry: VmMapEntryT): VmMapEntryT =
    MutPtr((unixBsdFreebsdlikeDragonflyNapiAddon.libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(kvm.rawAddress.toString(), map.rawAddress.toString(), entry.rawAddress.toString()) as String).toLong())
