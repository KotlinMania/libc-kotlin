@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.newlib

import io.github.kotlinmania.libc.*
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

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNewlibNapiAddon(): JsAny?

private val unixNewlibNapiAddon: JsAny? = loadUnixNewlibNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibGetrlimit(p0, p1)")
private external fun wasmLibcUnixNewlibGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibSetrlimit(p0, p1)")
private external fun wasmLibcUnixNewlibSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixNewlibStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibSemDestroy(p0)")
private external fun wasmLibcUnixNewlibSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibSemInit(p0, p1, p2)")
private external fun wasmLibcUnixNewlibSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibAbs(p0)")
private external fun wasmLibcUnixNewlibAbs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibLabs(p0)")
private external fun wasmLibcUnixNewlibLabs(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixNewlibRand()")
private external fun wasmLibcUnixNewlibRand(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibSrand(p0)")
private external fun wasmLibcUnixNewlibSrand(addon: JsAny?, p0: Int)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibBind(p0, p1, p2)")
private external fun wasmLibcUnixNewlibBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibClockSettime(p0, p1)")
private external fun wasmLibcUnixNewlibClockSettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibClockGettime(p0, p1)")
private external fun wasmLibcUnixNewlibClockGettime(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibClockGetres(p0, p1)")
private external fun wasmLibcUnixNewlibClockGetres(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibClosesocket(p0)")
private external fun wasmLibcUnixNewlibClosesocket(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNewlibIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNewlibIoctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNewlibRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNewlibRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNewlibGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNewlibGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibMemalign(p0, p1)")
private external fun wasmLibcUnixNewlibMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibFexecve(p0, p1, p2)")
private external fun wasmLibcUnixNewlibFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibGettimeofday(p0, p1)")
private external fun wasmLibcUnixNewlibGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNewlibGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNewlibGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibSigaltstack(p0, p1)")
private external fun wasmLibcUnixNewlibSigaltstack(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibSemClose(p0)")
private external fun wasmLibcUnixNewlibSemClose(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcUnixNewlibGetdtablesize()")
private external fun wasmLibcUnixNewlibGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNewlibGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNewlibGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixNewlibPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixNewlibSemOpen(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixNewlibSemOpen(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): String

@JsFun("(addon, p0) => addon.libcUnixNewlibGetgrnam(p0)")
private external fun wasmLibcUnixNewlibGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibPthreadKill(p0, p1)")
private external fun wasmLibcUnixNewlibPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibSemUnlink(p0)")
private external fun wasmLibcUnixNewlibSemUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibDaemon(p0, p1)")
private external fun wasmLibcUnixNewlibDaemon(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNewlibGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNewlibGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNewlibGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNewlibGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibSigwait(p0, p1)")
private external fun wasmLibcUnixNewlibSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNewlibPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixNewlibPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNewlibGetgrgid(p0)")
private external fun wasmLibcUnixNewlibGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixNewlibPopen(p0, p1)")
private external fun wasmLibcUnixNewlibPopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcUnixNewlibUname(p0)")
private external fun wasmLibcUnixNewlibUname(addon: JsAny?, p0: String): Int

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixNewlibGetrlimit(unixNewlibNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixNewlibSetrlimit(unixNewlibNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixNewlibStrerrorR(unixNewlibNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixNewlibSemDestroy(unixNewlibNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixNewlibSemInit(unixNewlibNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun abs(i: CInt): CInt =
    wasmLibcUnixNewlibAbs(unixNewlibNapiAddon, i.toInt()).toCInt()

public actual fun labs(i: CLong): CLong =
    wasmLibcUnixNewlibLabs(unixNewlibNapiAddon, i.toLong().toString()).toLong().toCLong()

public actual fun rand(): CInt =
    wasmLibcUnixNewlibRand(unixNewlibNapiAddon).toCInt()

public actual fun srand(seed: CUint) {
    wasmLibcUnixNewlibSrand(unixNewlibNapiAddon, seed.toInt())
}

public actual fun bind(fd: CInt, addr: ConstPtr, len: SocklenT): CInt =
    wasmLibcUnixNewlibBind(unixNewlibNapiAddon, fd.toInt(), addr.rawAddress.toString(), len.toInt()).toCInt()

public actual fun clockSettime(clockId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixNewlibClockSettime(unixNewlibNapiAddon, clockId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clockId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixNewlibClockGettime(unixNewlibNapiAddon, clockId.toLong().toString(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetres(clockId: ClockidT, res: MutPtr): CInt =
    wasmLibcUnixNewlibClockGetres(unixNewlibNapiAddon, clockId.toLong().toString(), res.rawAddress.toString()).toCInt()

public actual fun closesocket(sockfd: CInt): CInt =
    wasmLibcUnixNewlibClosesocket(unixNewlibNapiAddon, sockfd.toInt()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasmLibcUnixNewlibIoctl(unixNewlibNapiAddon, fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun recvfrom(fd: CInt, buf: MutPtr, n: Usize, flags: CInt, addr: MutPtr, addrLen: MutPtr): Isize =
    wasmLibcUnixNewlibRecvfrom(unixNewlibNapiAddon, fd.toInt(), buf.rawAddress.toString(), n.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrLen.rawAddress.toString()).toLong().toIsize()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixNewlibGetnameinfo(unixNewlibNapiAddon, sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixNewlibMemalign(unixNewlibNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixNewlibFexecve(unixNewlibNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixNewlibGettimeofday(unixNewlibNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNewlibGetgrgidR(unixNewlibNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigaltstack(ss: ConstPtr, oss: MutPtr): CInt =
    wasmLibcUnixNewlibSigaltstack(unixNewlibNapiAddon, ss.rawAddress.toString(), oss.rawAddress.toString()).toCInt()

public actual fun semClose(sem: MutPtr): CInt =
    wasmLibcUnixNewlibSemClose(unixNewlibNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixNewlibGetdtablesize(unixNewlibNapiAddon).toCInt()

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNewlibGetgrnamR(unixNewlibNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixNewlibPthreadSigmask(unixNewlibNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun semOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasmLibcUnixNewlibSemOpen(unixNewlibNapiAddon, name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toLong())

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixNewlibGetgrnam(unixNewlibNapiAddon, name.rawAddress.toString()).toLong())

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixNewlibPthreadKill(unixNewlibNapiAddon, thread.toLong().toString(), sig.toInt()).toCInt()

public actual fun semUnlink(name: ConstPtr): CInt =
    wasmLibcUnixNewlibSemUnlink(unixNewlibNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasmLibcUnixNewlibDaemon(unixNewlibNapiAddon, nochdir.toInt(), noclose.toInt()).toCInt()

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNewlibGetpwnamR(unixNewlibNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixNewlibGetpwuidR(unixNewlibNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixNewlibSigwait(unixNewlibNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixNewlibPthreadAtfork(unixNewlibNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixNewlibGetgrgid(unixNewlibNapiAddon, gid.toInt()).toLong())

public actual fun popen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixNewlibPopen(unixNewlibNapiAddon, command.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixNewlibUname(unixNewlibNapiAddon, buf.rawAddress.toString()).toCInt()
