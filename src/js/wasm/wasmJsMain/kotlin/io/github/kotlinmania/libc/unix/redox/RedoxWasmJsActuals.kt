@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.redox

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.set
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixRedoxNapiAddon(): JsAny?

private val unixRedoxNapiAddon: JsAny? = loadUnixRedoxNapiAddon()

@JsFun("(addon) => addon.libcUnixRedoxErrnoLocation()")
private external fun wasmLibcUnixRedoxErrnoLocation(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxStrerrorR(p0, p1, p2)")
private external fun wasmLibcUnixRedoxStrerrorR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixRedoxDirfd(p0)")
private external fun wasmLibcUnixRedoxDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxPipe2(p0, p1)")
private external fun wasmLibcUnixRedoxPipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon) => addon.libcUnixRedoxGetdtablesize()")
private external fun wasmLibcUnixRedoxGetdtablesize(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxGetresgid(p0, p1, p2)")
private external fun wasmLibcUnixRedoxGetresgid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxGetresuid(p0, p1, p2)")
private external fun wasmLibcUnixRedoxGetresuid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxSetresgid(p0, p1, p2)")
private external fun wasmLibcUnixRedoxSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxSetresuid(p0, p1, p2)")
private external fun wasmLibcUnixRedoxSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon) => addon.libcUnixRedoxGetgrent()")
private external fun wasmLibcUnixRedoxGetgrent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixRedoxSetgrent()")
private external fun wasmLibcUnixRedoxSetgrent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixRedoxEndgrent()")
private external fun wasmLibcUnixRedoxEndgrent(addon: JsAny?)

@JsFun("(addon, p0) => addon.libcUnixRedoxGetgrgid(p0)")
private external fun wasmLibcUnixRedoxGetgrgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixRedoxGetgrgidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixRedoxGetgrgidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixRedoxGetgrnam(p0)")
private external fun wasmLibcUnixRedoxGetgrnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixRedoxGetgrnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixRedoxGetgrnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxGetgrouplist(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxGetgrouplist(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxMemalign(p0, p1)")
private external fun wasmLibcUnixRedoxMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixRedoxGetnameinfo(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixRedoxGetnameinfo(addon: JsAny?, p0: String, p1: Int, p2: String, p3: Int, p4: String, p5: Int, p6: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxPthreadAtfork(p0, p1, p2)")
private external fun wasmLibcUnixRedoxPthreadAtfork(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxPthreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxPthreadCreate(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxPthreadCondattrSetclock(p0, p1)")
private external fun wasmLibcUnixRedoxPthreadCondattrSetclock(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixRedoxOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixRedoxOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon) => addon.libcUnixRedoxGetpwent()")
private external fun wasmLibcUnixRedoxGetpwent(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixRedoxSetpwent()")
private external fun wasmLibcUnixRedoxSetpwent(addon: JsAny?)

@JsFun("(addon) => addon.libcUnixRedoxEndpwent()")
private external fun wasmLibcUnixRedoxEndpwent(addon: JsAny?)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixRedoxGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixRedoxGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixRedoxGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixRedoxGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxPthreadSigmask(p0, p1, p2)")
private external fun wasmLibcUnixRedoxPthreadSigmask(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixRedoxPthreadCancel(p0)")
private external fun wasmLibcUnixRedoxPthreadCancel(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxPthreadKill(p0, p1)")
private external fun wasmLibcUnixRedoxPthreadKill(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxSigtimedwait(p0, p1, p2)")
private external fun wasmLibcUnixRedoxSigtimedwait(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxSigwait(p0, p1)")
private external fun wasmLibcUnixRedoxSigwait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxGetsubopt(p0, p1, p2)")
private external fun wasmLibcUnixRedoxGetsubopt(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxMkostemp(p0, p1)")
private external fun wasmLibcUnixRedoxMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixRedoxMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxReallocarray(p0, p1, p2)")
private external fun wasmLibcUnixRedoxReallocarray(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixRedoxRenameat2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixRedoxRenameat2(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxExplicitBzero(p0, p1)")
private external fun wasmLibcUnixRedoxExplicitBzero(addon: JsAny?, p0: String, p1: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxStrlcat(p0, p1, p2)")
private external fun wasmLibcUnixRedoxStrlcat(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxStrlcpy(p0, p1, p2)")
private external fun wasmLibcUnixRedoxStrlcpy(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixRedoxEpollCreate(p0)")
private external fun wasmLibcUnixRedoxEpollCreate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixRedoxEpollCreate1(p0)")
private external fun wasmLibcUnixRedoxEpollCreate1(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxEpollWait(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxEpollWait(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxEpollCtl(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxEpollCtl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixRedoxIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixRedoxIoctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxMadvise(p0, p1, p2)")
private external fun wasmLibcUnixRedoxMadvise(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxMsync(p0, p1, p2)")
private external fun wasmLibcUnixRedoxMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxMprotect(p0, p1, p2)")
private external fun wasmLibcUnixRedoxMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxShmOpen(p0, p1, p2)")
private external fun wasmLibcUnixRedoxShmOpen(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixRedoxShmUnlink(p0)")
private external fun wasmLibcUnixRedoxShmUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxGetpriority(p0, p1)")
private external fun wasmLibcUnixRedoxGetpriority(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxSetpriority(p0, p1, p2)")
private external fun wasmLibcUnixRedoxSetpriority(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxGetrlimit(p0, p1)")
private external fun wasmLibcUnixRedoxGetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxSetrlimit(p0, p1)")
private external fun wasmLibcUnixRedoxSetrlimit(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixRedoxCmsgData(p0)")
private external fun wasmLibcUnixRedoxCmsgData(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixRedoxCmsgFirsthdr(p0)")
private external fun wasmLibcUnixRedoxCmsgFirsthdr(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxCmsgNxthdr(p0, p1)")
private external fun wasmLibcUnixRedoxCmsgNxthdr(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxBind(p0, p1, p2)")
private external fun wasmLibcUnixRedoxBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixRedoxRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixRedoxRecvfrom(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: String, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixRedoxRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixRedoxSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxFutimens(p0, p1)")
private external fun wasmLibcUnixRedoxFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxReadv(p0, p1, p2)")
private external fun wasmLibcUnixRedoxReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixRedoxWritev(p0, p1, p2)")
private external fun wasmLibcUnixRedoxWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixRedoxUname(p0)")
private external fun wasmLibcUnixRedoxUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxGettimeofday(p0, p1)")
private external fun wasmLibcUnixRedoxGettimeofday(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixRedoxClockGettime(p0, p1)")
private external fun wasmLibcUnixRedoxClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixRedoxStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixRedoxStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixRedoxLoginTty(p0)")
private external fun wasmLibcUnixRedoxLoginTty(addon: JsAny?, p0: Int): Int

public actual fun errnoLocation(): MutPtr =
    MutPtr(wasmLibcUnixRedoxErrnoLocation(unixRedoxNapiAddon).toLong())

public actual fun strerrorR(errnum: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixRedoxStrerrorR(unixRedoxNapiAddon, errnum.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixRedoxDirfd(unixRedoxNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixRedoxPipe2(unixRedoxNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun getdtablesize(): CInt =
    wasmLibcUnixRedoxGetdtablesize(unixRedoxNapiAddon).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasmLibcUnixRedoxGetresgid(unixRedoxNapiAddon, rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasmLibcUnixRedoxGetresuid(unixRedoxNapiAddon, ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()).toCInt()

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasmLibcUnixRedoxSetresgid(unixRedoxNapiAddon, rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasmLibcUnixRedoxSetresuid(unixRedoxNapiAddon, ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun getgrent(): MutPtr =
    MutPtr(wasmLibcUnixRedoxGetgrent(unixRedoxNapiAddon).toLong())

public actual fun setgrent() {
    wasmLibcUnixRedoxSetgrent(unixRedoxNapiAddon)
}

public actual fun endgrent() {
    wasmLibcUnixRedoxEndgrent(unixRedoxNapiAddon)
}

public actual fun getgrgid(gid: GidT): MutPtr =
    MutPtr(wasmLibcUnixRedoxGetgrgid(unixRedoxNapiAddon, gid.toInt()).toLong())

public actual fun getgrgidR(gid: GidT, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixRedoxGetgrgidR(unixRedoxNapiAddon, gid.toInt(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrnam(name: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixRedoxGetgrnam(unixRedoxNapiAddon, name.rawAddress.toString()).toLong())

public actual fun getgrnamR(name: ConstPtr, grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixRedoxGetgrnamR(unixRedoxNapiAddon, name.rawAddress.toString(), grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getgrouplist(user: ConstPtr, group: GidT, groups: MutPtr, ngroups: MutPtr): CInt =
    wasmLibcUnixRedoxGetgrouplist(unixRedoxNapiAddon, user.rawAddress.toString(), group.toInt(), groups.rawAddress.toString(), ngroups.rawAddress.toString()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixRedoxMemalign(unixRedoxNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun getnameinfo(addr: ConstPtr, addrlen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    wasmLibcUnixRedoxGetnameinfo(unixRedoxNapiAddon, addr.rawAddress.toString(), addrlen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()).toCInt()

public actual fun pthreadAtfork(prepare: CFnPtr?, parent: CFnPtr?, child: CFnPtr?): CInt =
    wasmLibcUnixRedoxPthreadAtfork(unixRedoxNapiAddon, (prepare?.rawAddress ?: 0L).toString(), (parent?.rawAddress ?: 0L).toString(), (child?.rawAddress ?: 0L).toString()).toCInt()

public actual fun pthreadCreate(tid: MutPtr, attr: ConstPtr, start: CFnPtr, arg: MutPtr): CInt =
    wasmLibcUnixRedoxPthreadCreate(unixRedoxNapiAddon, tid.rawAddress.toString(), attr.rawAddress.toString(), start.rawAddress.toString(), arg.rawAddress.toString()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasmLibcUnixRedoxPthreadCondattrSetclock(unixRedoxNapiAddon, attr.rawAddress.toString(), clockId.toInt()).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasmLibcUnixRedoxOpenpty(unixRedoxNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun getpwent(): MutPtr =
    MutPtr(wasmLibcUnixRedoxGetpwent(unixRedoxNapiAddon).toLong())

public actual fun setpwent() {
    wasmLibcUnixRedoxSetpwent(unixRedoxNapiAddon)
}

public actual fun endpwent() {
    wasmLibcUnixRedoxEndpwent(unixRedoxNapiAddon)
}

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixRedoxGetpwnamR(unixRedoxNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixRedoxGetpwuidR(unixRedoxNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun pthreadSigmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixRedoxPthreadSigmask(unixRedoxNapiAddon, how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun pthreadCancel(thread: PthreadT): CInt =
    wasmLibcUnixRedoxPthreadCancel(unixRedoxNapiAddon, thread.rawAddress.toString()).toCInt()

public actual fun pthreadKill(thread: PthreadT, sig: CInt): CInt =
    wasmLibcUnixRedoxPthreadKill(unixRedoxNapiAddon, thread.rawAddress.toString(), sig.toInt()).toCInt()

public actual fun sigtimedwait(set: ConstPtr, sig: MutPtr, timeout: ConstPtr): CInt =
    wasmLibcUnixRedoxSigtimedwait(unixRedoxNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString(), timeout.rawAddress.toString()).toCInt()

public actual fun sigwait(set: ConstPtr, sig: MutPtr): CInt =
    wasmLibcUnixRedoxSigwait(unixRedoxNapiAddon, set.rawAddress.toString(), sig.rawAddress.toString()).toCInt()

public actual fun getsubopt(optionp: MutPtr, tokens: ConstPtr, valuep: MutPtr): CInt =
    wasmLibcUnixRedoxGetsubopt(unixRedoxNapiAddon, optionp.rawAddress.toString(), tokens.rawAddress.toString(), valuep.rawAddress.toString()).toCInt()

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixRedoxMkostemp(unixRedoxNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixRedoxMkostemps(unixRedoxNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixRedoxReallocarray(unixRedoxNapiAddon, ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()).toLong())

public actual fun renameat2(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixRedoxRenameat2(unixRedoxNapiAddon, olddirfd.toInt(), oldpath.rawAddress.toString(), newdirfd.toInt(), newpath.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun explicitBzero(p: MutPtr, len: SizeT) {
    wasmLibcUnixRedoxExplicitBzero(unixRedoxNapiAddon, p.rawAddress.toString(), len.toLong().toString())
}

public actual fun strlcat(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    wasmLibcUnixRedoxStrlcat(unixRedoxNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), siz.toLong().toString()).toULong().toUsize()

public actual fun strlcpy(dst: MutPtr, src: ConstPtr, siz: SizeT): SizeT =
    wasmLibcUnixRedoxStrlcpy(unixRedoxNapiAddon, dst.rawAddress.toString(), src.rawAddress.toString(), siz.toLong().toString()).toULong().toUsize()

public actual fun epollCreate(size: CInt): CInt =
    wasmLibcUnixRedoxEpollCreate(unixRedoxNapiAddon, size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    wasmLibcUnixRedoxEpollCreate1(unixRedoxNapiAddon, flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasmLibcUnixRedoxEpollWait(unixRedoxNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasmLibcUnixRedoxEpollCtl(unixRedoxNapiAddon, epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toString()).toCInt()

public actual fun ioctl(fd: CInt, request: CUlong, vararg variadicArgs: Long): CInt =
    wasmLibcUnixRedoxIoctl(unixRedoxNapiAddon, fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun madvise(addr: MutPtr, len: SizeT, advice: CInt): CInt =
    wasmLibcUnixRedoxMadvise(unixRedoxNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcUnixRedoxMsync(unixRedoxNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcUnixRedoxMprotect(unixRedoxNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun shmOpen(name: ConstPtr, oflag: CInt, mode: ModeT): CInt =
    wasmLibcUnixRedoxShmOpen(unixRedoxNapiAddon, name.rawAddress.toString(), oflag.toInt(), mode.toInt()).toCInt()

public actual fun shmUnlink(name: ConstPtr): CInt =
    wasmLibcUnixRedoxShmUnlink(unixRedoxNapiAddon, name.rawAddress.toString()).toCInt()

public actual fun getpriority(which: CInt, who: IdT): CInt =
    wasmLibcUnixRedoxGetpriority(unixRedoxNapiAddon, which.toInt(), who.toInt()).toCInt()

public actual fun setpriority(which: CInt, who: IdT, prio: CInt): CInt =
    wasmLibcUnixRedoxSetpriority(unixRedoxNapiAddon, which.toInt(), who.toInt(), prio.toInt()).toCInt()

public actual fun getrlimit(resource: CInt, rlim: MutPtr): CInt =
    wasmLibcUnixRedoxGetrlimit(unixRedoxNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun setrlimit(resource: CInt, rlim: ConstPtr): CInt =
    wasmLibcUnixRedoxSetrlimit(unixRedoxNapiAddon, resource.toInt(), rlim.rawAddress.toString()).toCInt()

public actual fun cmsgData(cmsg: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixRedoxCmsgData(unixRedoxNapiAddon, cmsg.rawAddress.toString()).toLong())

public actual fun cmsgFirsthdr(mhdr: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixRedoxCmsgFirsthdr(unixRedoxNapiAddon, mhdr.rawAddress.toString()).toLong())

public actual fun cmsgNxthdr(mhdr: ConstPtr, cmsg: ConstPtr): MutPtr =
    MutPtr(wasmLibcUnixRedoxCmsgNxthdr(unixRedoxNapiAddon, mhdr.rawAddress.toString(), cmsg.rawAddress.toString()).toLong())

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixRedoxBind(unixRedoxNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun recvfrom(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasmLibcUnixRedoxRecvfrom(unixRedoxNapiAddon, socket.toInt(), buf.rawAddress.toString(), len.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()).toLong().toIsize()

public actual fun recvmsg(socket: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixRedoxRecvmsg(unixRedoxNapiAddon, socket.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun sendmsg(socket: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixRedoxSendmsg(unixRedoxNapiAddon, socket.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixRedoxFutimens(unixRedoxNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixRedoxPreadv(unixRedoxNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixRedoxPwritev(unixRedoxNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixRedoxReadv(unixRedoxNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixRedoxWritev(unixRedoxNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun uname(utsname: MutPtr): CInt =
    wasmLibcUnixRedoxUname(unixRedoxNapiAddon, utsname.rawAddress.toString()).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    wasmLibcUnixRedoxGettimeofday(unixRedoxNapiAddon, tp.rawAddress.toString(), tz.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixRedoxClockGettime(unixRedoxNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasmLibcUnixRedoxStrftime(unixRedoxNapiAddon, s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toULong().toUsize()

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixRedoxLoginTty(unixRedoxNapiAddon, fd.toInt()).toCInt()
