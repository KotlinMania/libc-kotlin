@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize

private val unixNewlibNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSetrlimit(resource.toInt(), rlim.rawAddress.toString()) as Int).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibStrerrorR(errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSemDestroy(sem.rawAddress.toString()) as Int).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSemInit(sem.rawAddress.toString(), pshared.toInt(), value.toInt()) as Int).toCInt()

public actual fun abs(i: CInt): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibAbs(i.toInt()) as Int).toCInt()

public actual fun labs(i: CLong): CLong =
    (unixNewlibNapiAddon.libcUnixNewlibLabs(i.toLong().toString()) as String).toLong().toCLong()

public actual fun rand(): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibRand() as Int).toCInt()

public actual fun srand(seed: CUint) {
    unixNewlibNapiAddon.libcUnixNewlibSrand(seed.toInt())
}

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibBind(fd.toInt(), addr.rawAddress.toString(), len.toInt()) as Int).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibClockSettime(clockId.toLong().toString(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibClockGettime(clockId.toLong().toString(), tp.rawAddress.toString()) as Int).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibClockGetres(clockId.toLong().toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun closesocket(sockfd: CInt): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibClosesocket(sockfd.toInt()) as Int).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibIoctl(fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun recvfrom(fd: CInt, buf: MutPtr, n: Usize, flags: CInt, addr: MutPtr, addrLen: MutPtr): Isize =
    (unixNewlibNapiAddon.libcUnixNewlibRecvfrom(fd.toInt(), buf.rawAddress.toString(), n.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrLen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((unixNewlibNapiAddon.libcUnixNewlibMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetgrgidR(gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSigaltstack(ss.rawAddress.toString(), oss.rawAddress.toString()) as Int).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSemClose(sem.rawAddress.toString()) as Int).toCInt()

public actual fun getdtablesize(): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetdtablesize() as Int).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetgrnamR(name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibPthreadSigmask(how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()) as Int).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixNewlibNapiAddon.libcUnixNewlibSemOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr((unixNewlibNapiAddon.libcUnixNewlibGetgrnam(name.rawAddress.toString()) as String).toLong())

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibPthreadKill(thread.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSemUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibDaemon(nochdir.toInt(), noclose.toInt()) as Int).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetpwnamR(name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibGetpwuidR(uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibSigwait(set.rawAddress.toString(), sig.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibPthreadAtfork((prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr((unixNewlibNapiAddon.libcUnixNewlibGetgrgid(gid.toInt()) as String).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((unixNewlibNapiAddon.libcUnixNewlibPopen(command.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun uname(buf: MutPtr): CInt =
    (unixNewlibNapiAddon.libcUnixNewlibUname(buf.rawAddress.toString()) as Int).toCInt()
