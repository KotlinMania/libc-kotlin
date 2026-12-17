@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.new.netbsd.sys.types.CpuidT
import io.github.kotlinmania.libc.unix.FILE
import io.github.kotlinmania.libc.unix.IntmaxT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UintmaxT
import io.github.kotlinmania.libc.unix.bsd.NfdsT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.LwpidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.MqdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.TimerT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.ClockidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixBsdNetbsdlikeNetbsdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun clockNanosleep(clkId: ClockidT, flags: CInt, rqtp: ConstPtr, rmtp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdClockNanosleep(clkId.toInt(), flags.toInt(), rqtp.rawAddress.toString(), rmtp.rawAddress.toString()) as Int).toCInt()

public actual fun reallocarr(ptr: MutPtr, number: SizeT, size: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdReallocarr(ptr.rawAddress.toString(), number.toLong().toString(), size.toLong().toString()) as Int).toCInt()

public actual fun chflags(path: ConstPtr, flags: CUlong): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdChflags(path.rawAddress.toString(), flags.toLong().toString()) as Int).toCInt()

public actual fun fchflags(fd: CInt, flags: CUlong): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFchflags(fd.toInt(), flags.toLong().toString()) as Int).toCInt()

public actual fun lchflags(path: ConstPtr, flags: CUlong): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLchflags(path.rawAddress.toString(), flags.toLong().toString()) as Int).toCInt()

public actual fun extattrListFd(fd: CInt, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrListFd(fd.toInt(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrListFile(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrListFile(path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrListLink(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrListLink(path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrDeleteFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString()) as Int).toCInt()

public actual fun extattrDeleteFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()) as Int).toCInt()

public actual fun extattrDeleteLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()) as Int).toCInt()

public actual fun extattrGetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrGetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrGetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrGetFile(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrGetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrGetLink(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrNamespaceToString(attrnamespace: CInt, string: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(attrnamespace.toInt(), string.rawAddress.toString()) as Int).toCInt()

public actual fun extattrSetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrSetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as Int).toCInt()

public actual fun extattrSetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrSetFile(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as Int).toCInt()

public actual fun extattrSetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrSetLink(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as Int).toCInt()

public actual fun extattrStringToNamespace(string: ConstPtr, attrnamespace: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(string.rawAddress.toString(), attrnamespace.rawAddress.toString()) as Int).toCInt()

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdOpenpty(amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdForkpty(amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPtsnameR(fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLutimes(file.rawAddress.toString(), times.rawAddress.toString()) as Int).toCInt()

public actual fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGettimeofday(tp.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetnameinfo(sa.rawAddress.toString(), salen.toInt(), host.rawAddress.toString(), hostlen.toInt(), serv.rawAddress.toString(), servlen.toInt(), flags.toInt()) as Int).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()) as Int).toCInt()

public actual fun sysctl(name: ConstPtr, namelen: CUint, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSysctl(name.rawAddress.toString(), namelen.toInt(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun sysctlbyname(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: ConstPtr, newlen: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSysctlbyname(name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun sysctlnametomib(sname: ConstPtr, name: MutPtr, namelenp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSysctlnametomib(sname.rawAddress.toString(), name.rawAddress.toString(), namelenp.rawAddress.toString()) as Int).toCInt()

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: SizeT, eventlist: MutPtr, nevents: SizeT, timeout: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdKevent(kq.toInt(), changelist.rawAddress.toString(), nchanges.toLong().toString(), eventlist.rawAddress.toString(), nevents.toLong().toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun mount(src: ConstPtr, target: ConstPtr, flags: CInt, data: MutPtr, size: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMount(src.rawAddress.toString(), target.rawAddress.toString(), flags.toInt(), data.rawAddress.toString(), size.toLong().toString()) as Int).toCInt()

public actual fun mqOpen(name: ConstPtr, oflag: CInt, vararg variadicArgs: Long): MqdT =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqOpen(name.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun mqClose(mqd: MqdT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqClose(mqd.rawAddress.toString()) as Int).toCInt()

public actual fun mqGetattr(mqd: MqdT, attr: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqGetattr(mqd.rawAddress.toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun mqNotify(mqd: MqdT, notification: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqNotify(mqd.rawAddress.toString(), notification.rawAddress.toString()) as Int).toCInt()

public actual fun mqReceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqReceive(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqSend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqSend(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt()) as Int).toCInt()

public actual fun mqSetattr(mqd: MqdT, newattr: ConstPtr, oldattr: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqSetattr(mqd.rawAddress.toString(), newattr.rawAddress.toString(), oldattr.rawAddress.toString()) as Int).toCInt()

public actual fun mqTimedreceive(mqd: MqdT, msgPtr: MutPtr, msgLen: SizeT, msgPrio: MutPtr, absTimeout: ConstPtr): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqTimedreceive(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.rawAddress.toString(), absTimeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqTimedsend(mqd: MqdT, msgPtr: ConstPtr, msgLen: SizeT, msgPrio: CUint, absTimeout: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqTimedsend(mqd.rawAddress.toString(), msgPtr.rawAddress.toString(), msgLen.toLong().toString(), msgPrio.toInt(), absTimeout.rawAddress.toString()) as Int).toCInt()

public actual fun mqUnlink(name: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMqUnlink(name.rawAddress.toString()) as Int).toCInt()

public actual fun ptrace(request: CInt, pid: PidT, addr: MutPtr, data: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPtrace(request.toInt(), pid, addr.rawAddress.toString(), data.toInt()) as Int).toCInt()

public actual fun utrace(label: ConstPtr, addr: MutPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdUtrace(label.rawAddress.toString(), addr.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadGetnameNp(t: PthreadT, name: MutPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(t.toLong().toString(), name.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun pthreadSetnameNp(t: PthreadT, name: ConstPtr, arg: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(t.toLong().toString(), name.rawAddress.toString(), arg.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(thread.toLong().toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(native.toLong().toString(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetguardsize(attr: ConstPtr, guardsize: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(attr.rawAddress.toString(), guardsize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetguardsize(attr: MutPtr, guardsize: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(attr.rawAddress.toString(), guardsize.toLong().toString()) as Int).toCInt()

public actual fun pthreadAttrGetstack(attr: ConstPtr, stackaddr: MutPtr, stacksize: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(attr.rawAddress.toString(), stackaddr.rawAddress.toString(), stacksize.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetaffinityNp(thread: PthreadT, size: SizeT, set: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(thread.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetaffinityNp(thread: PthreadT, size: SizeT, set: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(thread.toLong().toString(), size.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetCreate(): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetCreate() as String).toLong())

public actual fun cpusetDestroy(set: MutPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetDestroy(set.rawAddress.toString())
}

public actual fun cpusetClr(cpu: CpuidT, set: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetClr(cpu.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetSet(cpu: CpuidT, set: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetSet(cpu.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetIsset(cpu: CpuidT, set: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetIsset(cpu.toLong().toString(), set.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetSize(set: ConstPtr): SizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetSize(set.rawAddress.toString()) as String).toULong().toUsize()

public actual fun cpusetZero(set: MutPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdCpusetZero(set.rawAddress.toString())
}

public actual fun sigtimedwait(set: ConstPtr, info: MutPtr, timeout: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSigtimedwait(set.rawAddress.toString(), info.rawAddress.toString(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun sigwaitinfo(set: ConstPtr, info: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSigwaitinfo(set.rawAddress.toString(), info.rawAddress.toString()) as Int).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdDuplocale(base.rawAddress.toString()) as String).toLong())

public actual fun freelocale(loc: LocaleT) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFreelocale(loc.rawAddress.toString())
}

public actual fun localeconvL(loc: LocaleT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLocaleconvL(loc.rawAddress.toString()) as String).toLong())

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdNewlocale(mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()) as String).toLong())

public actual fun settimeofday(tv: ConstPtr, tz: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSettimeofday(tv.rawAddress.toString(), tz.rawAddress.toString()) as Int).toCInt()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdDup3(src.toInt(), dst.toInt(), flags.toInt()) as Int).toCInt()

public actual fun kqueue1(flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdKqueue1(flags.toInt()) as Int).toCInt()

public actual fun lwpSelf(): LwpidT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLwpSelf() as Int)

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdDlIteratePhdr((callback?.rawAddress ?: 0L).toString(), data.rawAddress.toString()) as Int).toCInt()

public actual fun dlauxinfo(): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdDlauxinfo() as String).toLong())

public actual fun iconvOpen(tocode: ConstPtr, fromcode: ConstPtr): IconvT =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdIconvOpen(tocode.rawAddress.toString(), fromcode.rawAddress.toString()) as String).toLong())

public actual fun iconv(cd: IconvT, inbuf: MutPtr, inbytesleft: MutPtr, outbuf: MutPtr, outbytesleft: MutPtr): SizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdIconv(cd.rawAddress.toString(), inbuf.rawAddress.toString(), inbytesleft.rawAddress.toString(), outbuf.rawAddress.toString(), outbytesleft.rawAddress.toString()) as String).toULong().toUsize()

public actual fun iconvClose(cd: IconvT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdIconvClose(cd.rawAddress.toString()) as Int).toCInt()

public actual fun timerCreate(clockid: ClockidT, sevp: MutPtr, timerid: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerCreate(clockid.toInt(), sevp.rawAddress.toString(), timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerDelete(timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerGettime(timerid: TimerT, currValue: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerGettime(timerid.rawAddress.toString(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerSettime(timerid.rawAddress.toString(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdDlvsym(handle.rawAddress.toString(), symbol.rawAddress.toString(), version.rawAddress.toString()) as String).toLong())

public actual fun explicitMemset(b: MutPtr, c: CInt, len: SizeT) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdExplicitMemset(b.rawAddress.toString(), c.toInt(), len.toLong().toString())
}

public actual fun consttimeMemequal(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSetproctitle(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun mremap(oldp: MutPtr, oldsize: SizeT, newp: MutPtr, newsize: SizeT, flags: CInt): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdMremap(oldp.rawAddress.toString(), oldsize.toLong().toString(), newp.rawAddress.toString(), newsize.toLong().toString(), flags.toInt()) as String).toLong())

public actual fun schedRrGetInterval(pid: PidT, t: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(pid, t.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetparam(pid: PidT, param: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSchedSetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetparam(pid: PidT, param: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSchedGetparam(pid, param.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetscheduler(pid: PidT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(pid) as Int).toCInt()

public actual fun schedSetscheduler(pid: PidT, policy: CInt, param: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(pid, policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pollts(fds: MutPtr, nfds: NfdsT, ts: ConstPtr, sigmask: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdPollts(fds.rawAddress.toString(), nfds.toInt(), ts.rawAddress.toString(), sigmask.rawAddress.toString()) as Int).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetrandom(buf.rawAddress.toString(), buflen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun reboot(mode: CInt, bootstr: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdReboot(mode.toInt(), bootstr.rawAddress.toString()) as Int).toCInt()

public actual fun lwpPark(clock: ClockidT, flags: CInt, ts: ConstPtr, unpark: LwpidT, hint: ConstPtr, unparkhint: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLwpPark(clock.toInt(), flags.toInt(), ts.rawAddress.toString(), unpark, hint.rawAddress.toString(), unparkhint.rawAddress.toString()) as Int).toCInt()

public actual fun lwpUnpark(lwp: LwpidT, hint: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLwpUnpark(lwp, hint.rawAddress.toString()) as Int).toCInt()

public actual fun lwpUnparkAll(targets: ConstPtr, ntargets: SizeT, hint: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(targets.rawAddress.toString(), ntargets.toLong().toString(), hint.rawAddress.toString()) as Int).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetmntinfo(mntbufp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getvfsstat(buf: MutPtr, bufsize: SizeT, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetvfsstat(buf.rawAddress.toString(), bufsize.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun eventfd(value: CUint, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEventfd(value.toInt(), flags.toInt()) as Int).toCInt()

public actual fun eventfdRead(efd: CInt, valp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEventfdRead(efd.toInt(), valp.rawAddress.toString()) as Int).toCInt()

public actual fun eventfdWrite(efd: CInt, value: EventfdT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEventfdWrite(efd.toInt(), value.toLong().toString()) as Int).toCInt()

public actual fun timerfdCreate(clockid: ClockidT, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerfdCreate(clockid.toInt(), flags.toInt()) as Int).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerfdGettime(fd.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdQsortR(base.rawAddress.toString(), num.toLong().toString(), size.toLong().toString(), (compar?.rawAddress ?: 0L).toString(), arg.rawAddress.toString())
}

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetpwentR(pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetgrentR(grp.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()) as Int).toCInt()

public actual fun efopen(p: ConstPtr, m: ConstPtr): FILE =
    FILE((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEfopen(p.rawAddress.toString(), m.rawAddress.toString()) as String).toLong())

public actual fun emalloc(n: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEmalloc(n.toLong().toString()) as String).toLong())

public actual fun ecalloc(n: SizeT, c: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEcalloc(n.toLong().toString(), c.toLong().toString()) as String).toLong())

public actual fun erealloc(p: MutPtr, n: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdErealloc(p.rawAddress.toString(), n.toLong().toString()) as String).toLong())

public actual fun ereallocarr(p: MutPtr, n: SizeT, s: SizeT) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEreallocarr(p.rawAddress.toString(), n.toLong().toString(), s.toLong().toString())
}

public actual fun estrdup(s: ConstPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEstrdup(s.rawAddress.toString()) as String).toLong())

public actual fun estrndup(s: ConstPtr, len: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEstrndup(s.rawAddress.toString(), len.toLong().toString()) as String).toLong())

public actual fun estrlcpy(dst: MutPtr, src: ConstPtr, len: SizeT): SizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEstrlcpy(dst.rawAddress.toString(), src.rawAddress.toString(), len.toLong().toString()) as String).toULong().toUsize()

public actual fun estrlcat(dst: MutPtr, src: ConstPtr, len: SizeT): SizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEstrlcat(dst.rawAddress.toString(), src.rawAddress.toString(), len.toLong().toString()) as String).toULong().toUsize()

public actual fun estrtoi(nptr: ConstPtr, base: CInt, lo: IntmaxT, hi: IntmaxT): IntmaxT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEstrtoi(nptr.rawAddress.toString(), base.toInt(), lo.toString(), hi.toString()) as String).toLong()

public actual fun estrtou(nptr: ConstPtr, base: CInt, lo: UintmaxT, hi: UintmaxT): UintmaxT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEstrtou(nptr.rawAddress.toString(), base.toInt(), lo.toLong().toString(), hi.toLong().toString()) as String).toULong()

public actual fun easprintf(string: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEasprintf(string.rawAddress.toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun evasprintf(string: MutPtr, fmt: ConstPtr, vararg variadicArgs: Long): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEvasprintf(string.rawAddress.toString(), fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun esetfunc(cb: CFnPtr?): CFnPtr? =
    ((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdEsetfunc((cb?.rawAddress ?: 0L).toString()) as String).toLong()).let { if (it == 0L) null else CFnPtr.fromRawAddress(it) }

public actual fun securePath(path: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSecurePath(path.rawAddress.toString()) as Int).toCInt()

public actual fun snprintb(buf: MutPtr, buflen: SizeT, fmt: ConstPtr, value: ULong): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSnprintb(buf.rawAddress.toString(), buflen.toLong().toString(), fmt.rawAddress.toString(), value.toLong().toString()) as Int).toCInt()

public actual fun snprintbM(buf: MutPtr, buflen: SizeT, fmt: ConstPtr, value: ULong, max: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSnprintbM(buf.rawAddress.toString(), buflen.toLong().toString(), fmt.rawAddress.toString(), value.toLong().toString(), max.toLong().toString()) as Int).toCInt()

public actual fun getbootfile(): ConstPtr =
    ConstPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetbootfile() as String).toLong())

public actual fun getbyteorder(): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetbyteorder() as Int).toCInt()

public actual fun getdiskrawname(buf: MutPtr, buflen: SizeT, name: ConstPtr): ConstPtr =
    ConstPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetdiskrawname(buf.rawAddress.toString(), buflen.toLong().toString(), name.rawAddress.toString()) as String).toLong())

public actual fun getdiskcookedname(buf: MutPtr, buflen: SizeT, name: ConstPtr): ConstPtr =
    ConstPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(buf.rawAddress.toString(), buflen.toLong().toString(), name.rawAddress.toString()) as String).toLong())

public actual fun getfsspecname(buf: MutPtr, buflen: SizeT, spec: ConstPtr): ConstPtr =
    ConstPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetfsspecname(buf.rawAddress.toString(), buflen.toLong().toString(), spec.rawAddress.toString()) as String).toLong())

public actual fun strpct(buf: MutPtr, bufsiz: SizeT, numerator: UintmaxT, denominator: UintmaxT, precision: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdStrpct(buf.rawAddress.toString(), bufsiz.toLong().toString(), numerator.toLong().toString(), denominator.toLong().toString(), precision.toLong().toString()) as String).toLong())

public actual fun strspct(buf: MutPtr, bufsiz: SizeT, numerator: IntmaxT, denominator: IntmaxT, precision: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdStrspct(buf.rawAddress.toString(), bufsiz.toLong().toString(), numerator.toString(), denominator.toString(), precision.toLong().toString()) as String).toLong())

public actual fun login(ut: ConstPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLogin(ut.rawAddress.toString())
}

public actual fun loginx(ut: ConstPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLoginx(ut.rawAddress.toString())
}

public actual fun logout(line: ConstPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLogout(line.rawAddress.toString())
}

public actual fun logoutx(line: ConstPtr, status: CInt, tpe: CInt) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLogoutx(line.rawAddress.toString(), status.toInt(), tpe.toInt())
}

public actual fun logwtmp(line: ConstPtr, name: ConstPtr, host: ConstPtr) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLogwtmp(line.rawAddress.toString(), name.rawAddress.toString(), host.rawAddress.toString())
}

public actual fun logwtmpx(line: ConstPtr, name: ConstPtr, host: ConstPtr, status: CInt, tpe: CInt) {
    unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLogwtmpx(line.rawAddress.toString(), name.rawAddress.toString(), host.rawAddress.toString(), status.toInt(), tpe.toInt())
}

public actual fun getxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdGetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun lgetxattr(path: ConstPtr, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLgetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun fgetxattr(filedes: CInt, name: ConstPtr, value: MutPtr, size: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFgetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun setxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdSetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as Int).toCInt()

public actual fun lsetxattr(path: ConstPtr, name: ConstPtr, value: ConstPtr, size: SizeT): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLsetxattr(path.rawAddress.toString(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString()) as Int).toCInt()

public actual fun fsetxattr(filedes: CInt, name: ConstPtr, value: ConstPtr, size: SizeT, flags: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFsetxattr(filedes.toInt(), name.rawAddress.toString(), value.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as Int).toCInt()

public actual fun listxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdListxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun llistxattr(path: ConstPtr, list: MutPtr, size: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLlistxattr(path.rawAddress.toString(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun flistxattr(filedes: CInt, list: MutPtr, size: SizeT): SsizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFlistxattr(filedes.toInt(), list.rawAddress.toString(), size.toLong().toString()) as String).toLong().toIsize()

public actual fun removexattr(path: ConstPtr, name: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdRemovexattr(path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun lremovexattr(path: ConstPtr, name: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdLremovexattr(path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun fremovexattr(fd: CInt, path: ConstPtr, name: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFremovexattr(fd.toInt(), path.rawAddress.toString(), name.rawAddress.toString()) as Int).toCInt()

public actual fun stringToFlags(stringP: MutPtr, setp: MutPtr, clrp: MutPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdStringToFlags(stringP.rawAddress.toString(), setp.rawAddress.toString(), clrp.rawAddress.toString()) as Int).toCInt()

public actual fun flagsToString(flags: CUlong, def: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdFlagsToString(flags.toLong().toString(), def.rawAddress.toString()) as Int).toCInt()

public actual fun kinfoGetvmmap(pid: PidT, cntp: MutPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(pid, cntp.rawAddress.toString()) as String).toLong())

public actual fun backtrace(addrlist: MutPtr, len: SizeT): SizeT =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdBacktrace(addrlist.rawAddress.toString(), len.toLong().toString()) as String).toULong().toUsize()

public actual fun backtraceSymbols(addrlist: ConstPtr, len: SizeT): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(addrlist.rawAddress.toString(), len.toLong().toString()) as String).toLong())

public actual fun backtraceSymbolsFd(addrlist: ConstPtr, len: SizeT, fd: CInt): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt()) as Int).toCInt()

public actual fun backtraceSymbolsFmt(addrlist: ConstPtr, len: SizeT, fmt: ConstPtr): MutPtr =
    MutPtr((unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(addrlist.rawAddress.toString(), len.toLong().toString(), fmt.rawAddress.toString()) as String).toLong())

public actual fun backtraceSymbolsFdFmt(addrlist: ConstPtr, len: SizeT, fd: CInt, fmt: ConstPtr): CInt =
    (unixBsdNetbsdlikeNetbsdNapiAddon.libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(addrlist.rawAddress.toString(), len.toLong().toString(), fd.toInt(), fmt.rawAddress.toString()) as Int).toCInt()
