@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.offset
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixLinuxlikeAndroidNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun setgrent() {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetgrent()
}

public actual fun endgrent() {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEndgrent()
}

public actual fun getgrent(): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetgrent() as String).toLong())

public actual fun getrlimit64(resource: CInt, rlim: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit64(resource: CInt, rlim: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetrlimit64(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun prlimit(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPrlimit(pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()) as Int).toCInt()

public actual fun prlimit64(pid: PidT, resource: CInt, newLimit: ConstPtr, oldLimit: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPrlimit64(pid, resource.toInt(), newLimit.rawAddress.toString(), oldLimit.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun mlock2(addr: ConstPtr, len: SizeT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMlock2(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMadvise(addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()) as Int).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMsync(addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SizeT, serv: MutPtr, servlen: SizeT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toLong().toString(), serv.rawAddress.toString(), servlen.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPreadv(fd.toInt(), iov.rawAddress.toString(), count.toInt(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, count: CInt, offset: OffT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPwritev(fd.toInt(), iov.rawAddress.toString(), count.toInt(), offset.toLong().toString()) as String).toLong().toIsize()

public actual fun processVmReadv(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidProcessVmReadv(pid, localIov.rawAddress.toString(), localIovCount.toLong().toString(), remoteIov.rawAddress.toString(), remoteIovCount.toLong().toString(), flags.toLong().toString()) as String).toLong().toIsize()

public actual fun processVmWritev(pid: PidT, localIov: ConstPtr, localIovCount: CUlong, remoteIov: ConstPtr, remoteIovCount: CUlong, flags: CUlong): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidProcessVmWritev(pid, localIov.rawAddress.toString(), localIovCount.toLong().toString(), remoteIov.rawAddress.toString(), remoteIovCount.toLong().toString(), flags.toLong().toString()) as String).toLong().toIsize()

public actual fun ptrace(request: CInt, vararg variadicArgs: Long): CLong =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPtrace(request.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toCLong()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetpriority(which.toInt(), who.toInt()) as Int).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetpriority(which.toInt(), who.toInt(), prio.toInt()) as Int).toCInt()

public actual fun schedCpualloc(count: SizeT): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedCpualloc(count.toLong().toString()) as String).toLong())

public actual fun schedCpufree(set: MutPtr) {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedCpufree(set.rawAddress.toString())
}

public actual fun schedCpucount(setsize: SizeT, set: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedCpucount(setsize.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetcpu(): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedGetcpu() as Int).toCInt()

public actual fun mallinfo(): Mallinfo {
    val kmRetLayout = Mallinfo.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMallinfo(kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun mallocInfo(options: CInt, stream: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMallocInfo(options.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun mallocUsableSize(ptr: ConstPtr): SizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMallocUsableSize(ptr.rawAddress.toString()) as String).toULong().toUsize()

public actual fun utmpname(name: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidUtmpname(name.rawAddress.toString()) as Int).toCInt()

public actual fun setutent() {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetutent()
}

public actual fun getutent(): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetutent() as String).toLong())

public actual fun seekdir(dirp: MutPtr, loc: CLong) {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSeekdir(dirp.rawAddress.toString(), loc.toLong().toString())
}

public actual fun telldir(dirp: MutPtr): CLong =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidTelldir(dirp.rawAddress.toString()) as String).toLong().toCLong()

public actual fun fallocate(fd: CInt, mode: CInt, offset: OffT, len: OffT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFallocate(fd.toInt(), mode.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun fallocate64(fd: CInt, mode: CInt, offset: Off64T, len: Off64T): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFallocate64(fd.toInt(), mode.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun posixFallocate(fd: CInt, offset: OffT, len: OffT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPosixFallocate(fd.toInt(), offset.toLong().toString(), len.toLong().toString()) as Int).toCInt()

public actual fun posixFallocate64(fd: CInt, offset: Off64T, len: Off64T): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPosixFallocate64(fd.toInt(), offset.toString(), len.toString()) as Int).toCInt()

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidLgetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFgetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidLsetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFsetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidListxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidLlistxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFlistxattr(filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidRemovexattr(path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidLremovexattr(path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun fremovexattr(filedes: CInt, name: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFremovexattr(filedes.toInt(), name.rawAddress.toString()) as Int).toCInt()

public actual fun signalfd(fd: CInt, mask: ConstPtr, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSignalfd(fd.toInt(), mask.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun timerfdCreate(clock: ClockidT, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidTimerfdCreate(clock.toInt(), flags.toInt()) as Int).toCInt()

public actual fun timerfdGettime(fd: CInt, currentValue: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidTimerfdGettime(fd.toInt(), currentValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun syscall(num: CLong, vararg variadicArgs: Long): CLong =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSyscall(num.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong().toCLong()

public actual fun schedGetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedGetaffinity(pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedSetaffinity(pid, cpusetsize.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEpollCreate(size.toInt()) as Int).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEpollCreate1(flags.toInt()) as Int).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEpollWait(epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt()) as Int).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toString()) as Int).toCInt()

public actual fun unshare(flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidUnshare(flags.toInt()) as Int).toCInt()

public actual fun umount(target: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidUmount(target.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedGetPriorityMax(policy.toInt()) as Int).toCInt()

public actual fun tee(fdIn: CInt, fdOut: CInt, len: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidTee(fdIn.toInt(), fdOut.toInt(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun splice(fdIn: CInt, offIn: MutPtr, fdOut: CInt, offOut: MutPtr, len: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSplice(fdIn.toInt(), offIn.rawAddress.toString(), fdOut.toInt(), offOut.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEventfd(initval.toInt(), flags.toInt()) as Int).toCInt()

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEventfdRead(fd.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidEventfdWrite(fd.toInt(), value.toLong().toString()) as Int).toCInt()

public actual fun schedRrGetInterval(pid: PidT, tp: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedRrGetInterval(pid, tp.rawAddress.toString()) as Int).toCInt()

public actual fun semTimedwait(sem: MutPtr, abstime: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSemTimedwait(sem.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun semGetvalue(sem: MutPtr, sval: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSemGetvalue(sem.rawAddress.toString(), sval.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedSetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun setns(fd: CInt, nstype: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetns(fd.toInt(), nstype.toInt()) as Int).toCInt()

public actual fun swapoff(puath: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSwapoff(puath.rawAddress.toString()) as Int).toCInt()

public actual fun vmsplice(fd: CInt, iov: ConstPtr, nrSegs: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidVmsplice(fd.toInt(), iov.rawAddress.toString(), nrSegs.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun mount(src: ConstPtr, target: ConstPtr, fstype: ConstPtr, flags: CUlong, data: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMount(src.rawAddress.toString(), target.rawAddress.toString(), fstype.rawAddress.toString(), flags.toLong().toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun personality(persona: CUint): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPersonality(persona.toInt()) as Int).toCInt()

public actual fun prctl(option: CInt, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPrctl(option.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedGetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun ppoll(fds: MutPtr, nfds: NfdsT, timeout: ConstPtr, sigmask: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPpoll(fds.rawAddress.toString(), nfds.toInt(), timeout.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun clone(cb: CFnPtr, childStack: MutPtr, flags: CInt, arg: MutPtr, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidClone(cb.rawAddress.toString(), childStack.rawAddress.toString(), flags.toInt(), arg.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedGetscheduler(pid) as Int).toCInt()

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun sethostname(name: ConstPtr, len: SizeT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSethostname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedGetPriorityMin(policy.toInt()) as Int).toCInt()

public actual fun sysinfo(info: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSysinfo(info.rawAddress.toString()) as Int).toCInt()

public actual fun umount2(target: ConstPtr, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidUmount2(target.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun swapon(path: ConstPtr, swapflags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSwapon(path.rawAddress.toString(), swapflags.toInt()) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun sendfile(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSendfile(outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun sendfile64(outFd: CInt, inFd: CInt, offset: MutPtr, count: SizeT): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSendfile64(outFd.toInt(), inFd.toInt(), offset.rawAddress.toString(), count.toLong().toString()) as String).toLong().toIsize()

public actual fun setfsgid(gid: GidT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetfsgid(gid.toInt()) as Int).toCInt()

public actual fun setfsuid(uid: UidT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSetfsuid(uid.toInt()) as Int).toCInt()

public actual fun sigsuspend(mask: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSigsuspend(mask.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetgrgid(gid.toInt()) as String).toLong())

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetgrouplist(user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()) as Int).toCInt()

public actual fun initgroups(user: ConstPtr, group: GidT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidInitgroups(user.rawAddress.toString(), group.toInt()) as Int).toCInt()

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun faccessat(dirfd: CInt, pathname: ConstPtr, mode: CInt, flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFaccessat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), flags.toInt()) as Int).toCInt()

public actual fun errno(): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidErrno() as String).toLong())

public actual fun inotifyRmWatch(fd: CInt, wd: UInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidInotifyRmWatch(fd.toInt(), wd.toInt()) as Int).toCInt()

public actual fun inotifyInit(): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidInotifyInit() as Int).toCInt()

public actual fun inotifyInit1(flags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidInotifyInit1(flags.toInt()) as Int).toCInt()

public actual fun inotifyAddWatch(fd: CInt, path: ConstPtr, mask: UInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidInotifyAddWatch(fd.toInt(), path.rawAddress.toString(), mask.toInt()) as Int).toCInt()

public actual fun regcomp(preg: MutPtr, pattern: ConstPtr, cflags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidRegcomp(preg.rawAddress.toString(), pattern.rawAddress.toString(), cflags.toInt()) as Int).toCInt()

public actual fun regexec(preg: ConstPtr, input: ConstPtr, nmatch: SizeT, pmatch: MutPtr, eflags: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidRegexec(preg.rawAddress.toString(), input.rawAddress.toString(), nmatch.toLong().toString(), pmatch.rawAddress.toString(), eflags.toInt()) as Int).toCInt()

public actual fun regerror(errcode: CInt, preg: ConstPtr, errbuf: MutPtr, errbufSize: SizeT): SizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidRegerror(errcode.toInt(), preg.rawAddress.toString(), errbuf.rawAddress.toString(), errbufSize.toLong().toString()) as String).toULong().toUsize()

public actual fun regfree(preg: MutPtr) {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidRegfree(preg.rawAddress.toString())
}

public actual fun androidSetAbortMessage(msg: ConstPtr) {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidAndroidSetAbortMessage(msg.rawAddress.toString())
}

public actual fun gettid(): PidT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGettid() as Int)

public actual fun tgkill(tgid: PidT, tid: PidT, sig: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidTgkill(tgid, tid, sig.toInt()) as Int).toCInt()

public actual fun getauxval(type: CUlong): CUlong =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetauxval(type.toLong().toString()) as String).toULong().toCUlong()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun systemPropertySet(name: ConstPtr, value: ConstPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSystemPropertySet(name.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun systemPropertyGet(name: ConstPtr, value: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSystemPropertyGet(name.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun systemPropertyFind(name: ConstPtr): ConstPtr =
    ConstPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSystemPropertyFind(name.rawAddress.toString()) as String).toLong())

public actual fun systemPropertyFindNth(n: CUint): ConstPtr =
    ConstPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSystemPropertyFindNth(n.toInt()) as String).toLong())

public actual fun systemPropertyForeach(callback: CFnPtr, cookie: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSystemPropertyForeach(callback.rawAddress.toString(), cookie.rawAddress.toString()) as Int).toCInt()

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun arc4random(): UInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidArc4random() as Int).toUInt()

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidArc4randomUniform(upperBound.toInt()) as Int).toUInt()

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidArc4randomBuf(buf.rawAddress.toString(), n.toLong().toString())
}

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidDirname(path.rawAddress.toString()) as String).toLong())

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidBasename(path.rawAddress.toString()) as String).toLong())

public actual fun getoptLong(argc: CInt, argv: ConstPtr, optstring: ConstPtr, longopts: ConstPtr, longindex: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidGetoptLong(argc.toInt(), argv.rawAddress.toString(), optstring.rawAddress.toString(), longopts.rawAddress.toString(), longindex.rawAddress.toString()) as Int).toCInt()

public actual fun sync() {
    unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSync()
}

public actual fun syncfs(fd: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidSyncfs(fd.toInt()) as Int).toCInt()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun freadUnlocked(buf: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFreadUnlocked(buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fwriteUnlocked(buf: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFwriteUnlocked(buf.rawAddress.toString(), size.toLong().toString(), nobj.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fflushUnlocked(stream: MutPtr): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFflushUnlocked(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fgetsUnlocked(buf: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidFgetsUnlocked(buf.rawAddress.toString(), size.toInt(), stream.rawAddress.toString()) as String).toLong())

public actual fun klogctl(syslogType: CInt, bufp: MutPtr, len: CInt): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidKlogctl(syslogType.toInt(), bufp.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidMemfdCreate(name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    (unixLinuxlikeAndroidNapiAddon.libcUnixLinuxlikeAndroidRenameat2(olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()) as Int).toCInt()
