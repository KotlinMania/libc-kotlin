@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.solarish.illumos

import io.github.kotlinmania.libc.*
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
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixSolarishIllumosNapiAddon(): JsAny?

private val unixSolarishIllumosNapiAddon: JsAny? = loadUnixSolarishIllumosNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosEventfd(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosEventfd(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishIllumosEpollPwait(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishIllumosEpollPwait(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishIllumosEpollCreate(p0)")
private external fun wasmLibcUnixSolarishIllumosEpollCreate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishIllumosEpollCreate1(p0)")
private external fun wasmLibcUnixSolarishIllumosEpollCreate1(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosEpollWait(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosEpollWait(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosEpollCtl(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosEpollCtl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishIllumosMincore(p0, p1, p2)")
private external fun wasmLibcUnixSolarishIllumosMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosPsetBindLwp(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosPsetBindLwp(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishIllumosPsetGetloadavg(p0, p1, p2)")
private external fun wasmLibcUnixSolarishIllumosPsetGetloadavg(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosPthreadAttrGetNp(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosPthreadAttrGetNp(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosPthreadAttrGetstackaddr(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosPthreadAttrGetstackaddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishIllumosPthreadAttrSetstack(p0, p1, p2)")
private external fun wasmLibcUnixSolarishIllumosPthreadAttrSetstack(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosPthreadAttrSetstackaddr(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosPthreadAttrSetstackaddr(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosPosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosPosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosPreadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosPreadv(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosPwritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosPwritev(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosGetpagesizes2(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosGetpagesizes2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishIllumosPtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixSolarishIllumosPtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixSolarishIllumosSyncfs(p0)")
private external fun wasmLibcUnixSolarishIllumosSyncfs(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishIllumosStrcasecmpL(p0, p1, p2)")
private external fun wasmLibcUnixSolarishIllumosStrcasecmpL(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosStrncasecmpL(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosStrncasecmpL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosTimerfdCreate(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosTimerfdCreate(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishIllumosTimerfdGettime(p0, p1)")
private external fun wasmLibcUnixSolarishIllumosTimerfdGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishIllumosTimerfdSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishIllumosTimerfdSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasmLibcUnixSolarishIllumosEventfd(unixSolarishIllumosNapiAddon, initval.toInt(), flags.toInt()).toCInt()

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    wasmLibcUnixSolarishIllumosEpollPwait(unixSolarishIllumosNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt(), sigmask.rawAddress.toString()).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    wasmLibcUnixSolarishIllumosEpollCreate(unixSolarishIllumosNapiAddon, size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    wasmLibcUnixSolarishIllumosEpollCreate1(unixSolarishIllumosNapiAddon, flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasmLibcUnixSolarishIllumosEpollWait(unixSolarishIllumosNapiAddon, epfd.toInt(), events.rawAddress.toString(), maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosEpollCtl(unixSolarishIllumosNapiAddon, epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toString()).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosMincore(unixSolarishIllumosNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun psetBindLwp(pset: PsetidT, id: IdT, pid: PidT, opset: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosPsetBindLwp(unixSolarishIllumosNapiAddon, pset.toInt(), id.toInt(), pid, opset.rawAddress.toString()).toCInt()

public actual fun psetGetloadavg(pset: PsetidT, load: MutPtr, num: CInt): CInt =
    wasmLibcUnixSolarishIllumosPsetGetloadavg(unixSolarishIllumosNapiAddon, pset.toInt(), load.rawAddress.toString(), num.toInt()).toCInt()

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosPthreadAttrGetNp(unixSolarishIllumosNapiAddon, thread.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosPthreadAttrGetstackaddr(unixSolarishIllumosNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasmLibcUnixSolarishIllumosPthreadAttrSetstack(unixSolarishIllumosNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.toLong().toString()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosPthreadAttrSetstackaddr(unixSolarishIllumosNapiAddon, attr.rawAddress.toString(), stackaddr.rawAddress.toString()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    wasmLibcUnixSolarishIllumosPosixFadvise(unixSolarishIllumosNapiAddon, fd.toInt(), offset.toLong().toString(), len.toLong().toString(), advice.toInt()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixSolarishIllumosPreadv(unixSolarishIllumosNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasmLibcUnixSolarishIllumosPwritev(unixSolarishIllumosNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toLong().toString()).toLong().toIsize()

public actual fun getpagesizes2(pagesize: MutPtr, nelem: CInt): CInt =
    wasmLibcUnixSolarishIllumosGetpagesizes2(unixSolarishIllumosNapiAddon, pagesize.rawAddress.toString(), nelem.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(fileActions: MutPtr, fd: CInt): CInt =
    wasmLibcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(unixSolarishIllumosNapiAddon, fileActions.rawAddress.toString(), fd.toInt()).toCInt()

public actual fun ptsnameR(fildes: CInt, name: MutPtr, namelen: SizeT): CInt =
    wasmLibcUnixSolarishIllumosPtsnameR(unixSolarishIllumosNapiAddon, fildes.toInt(), name.rawAddress.toString(), namelen.toLong().toString()).toCInt()

public actual fun syncfs(fd: CInt): CInt =
    wasmLibcUnixSolarishIllumosSyncfs(unixSolarishIllumosNapiAddon, fd.toInt()).toCInt()

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    wasmLibcUnixSolarishIllumosStrcasecmpL(unixSolarishIllumosNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), loc.rawAddress.toString()).toCInt()

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    wasmLibcUnixSolarishIllumosStrncasecmpL(unixSolarishIllumosNapiAddon, s1.rawAddress.toString(), s2.rawAddress.toString(), n.toLong().toString(), loc.rawAddress.toString()).toCInt()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    wasmLibcUnixSolarishIllumosTimerfdCreate(unixSolarishIllumosNapiAddon, clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosTimerfdGettime(unixSolarishIllumosNapiAddon, fd.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixSolarishIllumosTimerfdSettime(unixSolarishIllumosNapiAddon, fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()
