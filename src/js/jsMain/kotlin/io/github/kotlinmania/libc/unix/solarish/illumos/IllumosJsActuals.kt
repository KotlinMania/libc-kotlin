@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.illumos

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.solarish.CaddrT
import io.github.kotlinmania.libc.unix.solarish.IdT
import io.github.kotlinmania.libc.unix.solarish.OffT
import io.github.kotlinmania.libc.unix.solarish.PsetidT
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val unixSolarishIllumosNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosEventfd(initval.toInt(), flags) as Int)

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosEpollPwait(epfd, events.rawAddress.toString(), maxevents, timeout, sigmask.rawAddress.toString()) as Int)

public actual fun epollCreate(size: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosEpollCreate(size) as Int)

public actual fun epollCreate1(flags: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosEpollCreate1(flags) as Int)

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosEpollWait(epfd, events.rawAddress.toString(), maxevents, timeout) as Int)

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosEpollCtl(epfd, op, fd, event.rawAddress.toString()) as Int)

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int)

public actual fun psetBindLwp(pset: PsetidT, id: IdT, pid: PidT, opset: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPsetBindLwp(pset, id, pid, opset.rawAddress.toString()) as Int)

public actual fun psetGetloadavg(pset: PsetidT, load: MutPtr, num: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPsetGetloadavg(pset, load.rawAddress.toString(), num) as Int)

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPthreadAttrGetNp(thread.toInt(), attr.rawAddress.toString()) as Int)

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPthreadAttrGetstackaddr(attr.rawAddress.toString(), stackaddr.rawAddress.toString()) as Int)

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPthreadAttrSetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()) as Int)

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPthreadAttrSetstackaddr(attr.rawAddress.toString(), stackaddr.rawAddress.toString()) as Int)

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPosixFadvise(fd, offset.toString(), len.toString(), advice) as Int)

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPreadv(fd, iov.rawAddress.toString(), iovcnt, offset.toString()) as String).toLong()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPwritev(fd, iov.rawAddress.toString(), iovcnt, offset.toString()) as String).toLong()

public actual fun getpagesizes2(pagesize: MutPtr, nelem: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosGetpagesizes2(pagesize.rawAddress.toString(), nelem) as Int)

public actual fun posixSpawnFileActionsAddfchdirNp(fileActions: MutPtr, fd: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(fileActions.rawAddress.toString(), fd) as Int)

public actual fun ptsnameR(fildes: CInt, name: MutPtr, namelen: SizeT): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosPtsnameR(fildes, name.rawAddress.toString(), namelen.toLong().toString()) as Int)

public actual fun syncfs(fd: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosSyncfs(fd) as Int)

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosStrcasecmpL(s1.rawAddress.toString(), s2.rawAddress.toString(), loc.rawAddress.toString()) as Int)

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosStrncasecmpL(s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString(), loc.rawAddress.toString()) as Int)

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosTimerfdCreate(clockid, flags) as Int)

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosTimerfdGettime(fd, currValue.rawAddress.toString()) as Int)

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixSolarishIllumosNapiAddon.libcUnixSolarishIllumosTimerfdSettime(fd, flags, newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int)
