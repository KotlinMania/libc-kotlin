@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixLinuxlikeNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun ioctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeIoctl(fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun libcCurrentSigrtmax(): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeLibcCurrentSigrtmax() as Int).toCInt()

public actual fun libcCurrentSigrtmin(): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeLibcCurrentSigrtmin() as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFdatasync(fd.toInt()) as Int).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeClockGetres(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeClockGettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeClockSettime(clkId.toInt(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeClockGetcpuclockid(pid, clkId.rawAddress.toString()) as Int).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetitimer(which.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSetitimer(which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeDirfd(dirp.rawAddress.toString()) as Int).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSetgroups(ngroups.toLong().toString(), ptr.rawAddress.toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeMemrchr(cx.rawAddress.toString(), c.toInt(), n.toLong().toString()) as String).toLong())

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePosixFadvise(fd.toInt(), offset.toString(), len.toString(), advise.toInt()) as Int).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeUtimensat(dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixLinuxlikeNapiAddon.libcUnixLinuxlikeFreelocale(loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeUselocale(loc.rawAddress.toString()) as String).toLong())

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeMknodat(dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()) as Int).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePtsnameR(fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun clearenv(): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeClearenv() as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeWaitid(idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetresuid(ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()) as Int).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetresgid(rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()) as Int).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeAcct(filename.rawAddress.toString()) as Int).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeBrk(addr.rawAddress.toString()) as Int).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeSbrk(increment.toLong().toString()) as String).toLong())

public actual fun vfork(): PidT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeVfork() as Int)

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSetresgid(rgid.toInt(), egid.toInt(), sgid.toInt()) as Int).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSetresuid(ruid.toInt(), euid.toInt(), suid.toInt()) as Int).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeWait4(pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString()) as Int)

public actual fun loginTty(fd: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeLoginTty(fd.toInt()) as Int).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetifaddrs(ifap.rawAddress.toString()) as Int).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    unixLinuxlikeNapiAddon.libcUnixLinuxlikeFreeifaddrs(ifa.rawAddress.toString())
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeBind(socket.toInt(), address.rawAddress.toString(), addressLen.toInt()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSendmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeRecvmsg(fd.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun uname(buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeUname(buf.rawAddress.toString()) as Int).toCInt()

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeStrchrnul(s.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStrftime(s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStrftimeL(s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString(), locale.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeStrptime(s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()) as String).toLong())

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeMkostemp(template.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeMkostemps(template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeSetdomainname(name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeIfNameindex() as String).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    unixLinuxlikeNapiAddon.libcUnixLinuxlikeIfFreenameindex(ptr.rawAddress.toString())
}

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFstatfs64(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStatvfs64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFstatvfs64(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStatfs64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeCreat64(path.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFstat64(fildes.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFstatat64(dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeFtruncate64(fd.toInt(), length.toString()) as Int).toCInt()

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeLseek64(fd.toInt(), offset.toString(), whence.toInt()) as String).toLong()

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeLstat64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeMmap64(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()) as String).toLong())

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeOpen64(path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun openat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeOpenat64(fd.toInt(), path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePosixFadvise64(fd.toInt(), offset.toString(), len.toString(), advise.toInt()) as Int).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePread64(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong().toIsize()

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePwrite64(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()) as String).toLong().toIsize()

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr((unixLinuxlikeNapiAddon.libcUnixLinuxlikeReaddir64(dirp.rawAddress.toString()) as String).toLong())

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeReaddir64R(dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStat64(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeTruncate64(path.rawAddress.toString(), length.toString()) as Int).toCInt()

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePreadv64(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikePwritev64(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()) as String).toLong().toIsize()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    (unixLinuxlikeNapiAddon.libcUnixLinuxlikeStatx(dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), mask.toInt(), statxbuf.rawAddress.toString()) as Int).toCInt()
