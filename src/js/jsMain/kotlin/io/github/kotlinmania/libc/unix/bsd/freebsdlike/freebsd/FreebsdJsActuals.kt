@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.PthreadT
import io.github.kotlinmania.libc.unix.bsd.SaFamilyT
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.KeyT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.DevT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

private val unixBsdFreebsdlikeFreebsdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun fhlink(fhp: MutPtr, to: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFhlink(fhp.rawAddress.toString(), to.rawAddress.toString()) as Int).toCInt()

public actual fun fhlinkat(fhp: MutPtr, tofd: CInt, to: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFhlinkat(fhp.rawAddress.toString(), tofd.toInt(), to.rawAddress.toString()) as Int).toCInt()

public actual fun fhreadlink(fhp: MutPtr, buf: MutPtr, bufsize: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFhreadlink(fhp.rawAddress.toString(), buf.rawAddress.toString(), bufsize.toLong().toString()) as Int).toCInt()

public actual fun getfhat(fd: CInt, path: MutPtr, fhp: MutPtr, flag: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetfhat(fd.toInt(), path.rawAddress.toString(), fhp.rawAddress.toString(), flag.toInt()) as Int).toCInt()

public actual fun error(): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdError() as String).toLong())

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioCancel(fd.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioError(aiocbp: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioError(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioFsync(op.toInt(), aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioRead(aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioRead(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReadv(aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioReadv(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioReturn(aiocbp.rawAddress.toString()) as String).toLong().toIsize()

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioSuspend(aiocbList.rawAddress.toString(), nitems.toInt(), timeout.rawAddress.toString()) as Int).toCInt()

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioWrite(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun aioWritev(aiocbp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioWritev(aiocbp.rawAddress.toString()) as Int).toCInt()

public actual fun copyFileRange(infd: CInt, inoffp: MutPtr, outfd: CInt, outoffp: MutPtr, len: SizeT, flags: CUint): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCopyFileRange(infd.toInt(), inoffp.rawAddress.toString(), outfd.toInt(), outoffp.rawAddress.toString(), len.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevnameR(dev.toInt(), mode.toInt(), buf.rawAddress.toString(), len.toInt()) as String).toLong())

public actual fun extattrDeleteFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString()) as Int).toCInt()

public actual fun extattrDeleteFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()) as Int).toCInt()

public actual fun extattrDeleteLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString()) as Int).toCInt()

public actual fun extattrGetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrGetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrGetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrGetFile(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrGetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrGetLink(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrListFd(fd: CInt, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrListFd(fd.toInt(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrListFile(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrListFile(path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrListLink(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrListLink(path.rawAddress.toString(), attrnamespace.toInt(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrSetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrSetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrSetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrSetFile(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrSetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrSetLink(path.rawAddress.toString(), attrnamespace.toInt(), attrname.rawAddress.toString(), data.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun fspacectl(fd: CInt, cmd: CInt, rqsr: ConstPtr, flags: CInt, rmsr: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFspacectl(fd.toInt(), cmd.toInt(), rqsr.rawAddress.toString(), flags.toInt(), rmsr.rawAddress.toString()) as Int).toCInt()

public actual fun jail(jail: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdJail(jail.rawAddress.toString()) as Int).toCInt()

public actual fun jailAttach(jid: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdJailAttach(jid.toInt()) as Int).toCInt()

public actual fun jailRemove(jid: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdJailRemove(jid.toInt()) as Int).toCInt()

public actual fun jailGet(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdJailGet(iov.rawAddress.toString(), niov.toInt(), flags.toInt()) as Int).toCInt()

public actual fun jailSet(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdJailSet(iov.rawAddress.toString(), niov.toInt(), flags.toInt()) as Int).toCInt()

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdLioListio(mode.toInt(), aiocbList.rawAddress.toString(), nitems.toInt(), sevp.rawAddress.toString()) as Int).toCInt()

public actual fun getutxuser(user: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetutxuser(user.rawAddress.toString()) as String).toLong())

public actual fun setutxdb(type: CInt, file: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSetutxdb(type.toInt(), file.rawAddress.toString()) as Int).toCInt()

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(iocbp.rawAddress.toString(), timeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun mqGetfdNp(mqd: MqdT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMqGetfdNp(mqd.rawAddress.toString()) as Int).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdWaitid(idtype.toInt(), id.toString(), infop.rawAddress.toString(), options.toInt()) as Int).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPtsnameR(fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFtok(pathname.rawAddress.toString(), projId.toInt()) as String).toLong().toCLong()

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdShmget(key.toLong().toString(), size.toLong().toString(), shmflg.toInt()) as Int).toCInt()

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdShmat(shmid.toInt(), shmaddr.rawAddress.toString(), shmflg.toInt()) as String).toLong())

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdShmdt(shmaddr.rawAddress.toString()) as Int).toCInt()

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSemget(key.toLong().toString(), nsems.toInt(), semflg.toInt()) as Int).toCInt()

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSemop(semid.toInt(), sops.rawAddress.toString(), nsops.toLong().toString()) as Int).toCInt()

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMsgget(key.toLong().toString(), msgflg.toInt()) as Int).toCInt()

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMsgsnd(msqid.toInt(), msgp.rawAddress.toString(), msgsz.toLong().toString(), msgflg.toInt()) as Int).toCInt()

public actual fun cfmakesane(termios: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCfmakesane(termios.rawAddress.toString())
}

public actual fun pdfork(fdp: MutPtr, flags: CInt): PidT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPdfork(fdp.rawAddress.toString(), flags.toInt()) as Int)

public actual fun pdgetpid(fd: CInt, pidp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPdgetpid(fd.toInt(), pidp.rawAddress.toString()) as Int).toCInt()

public actual fun pdkill(fd: CInt, signum: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPdkill(fd.toInt(), signum.toInt()) as Int).toCInt()

public actual fun rtprioThread(function: CInt, lwpid: LwpidT, rtp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdRtprioThread(function.toInt(), lwpid, rtp.rawAddress.toString()) as Int).toCInt()

public actual fun uuidgen(store: MutPtr, count: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdUuidgen(store.rawAddress.toString(), count.toInt()) as Int).toCInt()

public actual fun thrKill(id: CLong, sig: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdThrKill(id.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun thrKill2(pid: PidT, id: CLong, sig: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdThrKill2(pid, id.toLong().toString(), sig.toInt()) as Int).toCInt()

public actual fun thrSelf(tid: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdThrSelf(tid.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetthreadidNp(): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp() as Int).toCInt()

public actual fun pthreadGetaffinityNp(td: PthreadT, cpusetsize: SizeT, cpusetp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(td.toLong().toString(), cpusetsize.toLong().toString(), cpusetp.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetaffinityNp(td: PthreadT, cpusetsize: SizeT, cpusetp: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(td.toLong().toString(), cpusetsize.toLong().toString(), cpusetp.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetaffinity(pid: PidT, cpusetsz: SizeT, cpuset: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(pid, cpusetsz.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun schedSetaffinity(pid: PidT, cpusetsz: SizeT, cpuset: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(pid, cpusetsz.toLong().toString(), cpuset.rawAddress.toString()) as Int).toCInt()

public actual fun schedGetcpu(): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSchedGetcpu() as Int).toCInt()

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(mutex.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrGetrobust(attr: MutPtr, robust: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(attr.rawAddress.toString(), robust.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(attr.rawAddress.toString(), robust.toInt()) as Int).toCInt()

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(lock.rawAddress.toString(), pshared.toInt()) as Int).toCInt()

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(lock.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(thread.toLong().toString(), retval.rawAddress.toString(), abstime.rawAddress.toString()) as Int).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdStatfs(path.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFstatfs(fd.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDup3(src.toInt(), dst.toInt(), flags.toInt()) as Int).toCInt()

public actual fun xuname(nmln: CInt, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdXuname(nmln.toInt(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: SizeT, flags: CInt): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSendmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toLong().toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: SizeT, flags: CInt, timeout: ConstPtr): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toString(), vlen.toLong().toString(), flags.toInt(), timeout.rawAddress.toString()) as String).toLong().toIsize()

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemmem(haystack.rawAddress.toString(), haystacklen.toLong().toString(), needle.rawAddress.toString(), needlelen.toLong().toString()) as String).toLong())

public actual fun fhopen(fhp: ConstPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFhopen(fhp.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun fhstat(fhp: ConstPtr, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFhstat(fhp.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun fhstatfs(fhp: ConstPtr, buf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFhstatfs(fhp.rawAddress.toString(), buf.rawAddress.toString()) as Int).toCInt()

public actual fun getfh(path: ConstPtr, fhp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetfh(path.rawAddress.toString(), fhp.rawAddress.toString()) as Int).toCInt()

public actual fun lgetfh(path: ConstPtr, fhp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdLgetfh(path.rawAddress.toString(), fhp.rawAddress.toString()) as Int).toCInt()

public actual fun getfsstat(buf: MutPtr, bufsize: CLong, mode: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetfsstat(buf.rawAddress.toString(), bufsize.toLong().toString(), mode.toInt()) as Int).toCInt()

public actual fun getmntinfo(mntbufp: MutPtr, mode: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetmntinfo(mntbufp.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun mount(type: ConstPtr, dir: ConstPtr, flags: CInt, data: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMount(type.rawAddress.toString(), dir.rawAddress.toString(), flags.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun nmount(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdNmount(iov.rawAddress.toString(), niov.toInt(), flags.toInt()) as Int).toCInt()

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSetproctitle(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun rfork(flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdRfork(flags.toInt()) as Int).toCInt()

public actual fun cpusetGetaffinity(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(level.toInt(), which.toInt(), id.toString(), setsize.toLong().toString(), mask.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetSetaffinity(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(level.toInt(), which.toInt(), id.toString(), setsize.toLong().toString(), mask.rawAddress.toString()) as Int).toCInt()

public actual fun cpuset(setid: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCpuset(setid.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetGetid(level: CpulevelT, which: CpuwhichT, id: IdT, setid: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCpusetGetid(level.toInt(), which.toInt(), id.toString(), setid.rawAddress.toString()) as Int).toCInt()

public actual fun cpusetSetid(which: CpuwhichT, id: IdT, setid: CpusetidT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCpusetSetid(which.toInt(), id.toString(), setid.toInt()) as Int).toCInt()

public actual fun capEnter(): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapEnter() as Int).toCInt()

public actual fun capGetmode(modep: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapGetmode(modep.rawAddress.toString()) as Int).toCInt()

public actual fun capFcntlsGet(fd: CInt, fcntlrightsp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(fd.toInt(), fcntlrightsp.rawAddress.toString()) as Int).toCInt()

public actual fun capFcntlsLimit(fd: CInt, fcntlrights: kotlin.UInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(fd.toInt(), fcntlrights.toInt()) as Int).toCInt()

public actual fun capIoctlsGet(fd: CInt, cmds: MutPtr, maxcmds: Usize): Isize =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(fd.toInt(), cmds.rawAddress.toString(), maxcmds.toLong().toString()) as String).toLong().toIsize()

public actual fun capIoctlsLimit(fd: CInt, cmds: ConstPtr, ncmds: Usize): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(fd.toInt(), cmds.rawAddress.toString(), ncmds.toLong().toString()) as Int).toCInt()

public actual fun capRightsInit(version: CInt, rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsInit(version.toInt(), rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun capRightsGet(version: CInt, fd: CInt, rightsp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsGet(version.toInt(), fd.toInt(), rightsp.rawAddress.toString()) as Int).toCInt()

public actual fun capRightsSet(rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsSet(rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun capRightsClear(rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsClear(rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as String).toLong())

public actual fun capRightsIsSet(rights: ConstPtr, vararg variadicArgs: Long): Boolean =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(rights.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Boolean)

public actual fun capRightsIsValid(rights: ConstPtr): Boolean =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(rights.rawAddress.toString()) as Boolean)

public actual fun capRightsLimit(fd: CInt, rights: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsLimit(fd.toInt(), rights.rawAddress.toString()) as Int).toCInt()

public actual fun capRightsMerge(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsMerge(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun capRightsRemove(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsRemove(dst.rawAddress.toString(), src.rawAddress.toString()) as String).toLong())

public actual fun capRightsContains(big: ConstPtr, little: ConstPtr): Boolean =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapRightsContains(big.rawAddress.toString(), little.rawAddress.toString()) as Boolean)

public actual fun capSandboxed(): Boolean =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCapSandboxed() as Boolean)

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdReallocarray(ptr.rawAddress.toString(), nmemb.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun ffs(value: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFfs(value.toInt()) as Int).toCInt()

public actual fun ffsl(value: CLong): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFfsl(value.toLong().toString()) as Int).toCInt()

public actual fun ffsll(value: CLonglong): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFfsll(value.toLong().toString()) as Int).toCInt()

public actual fun fls(value: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFls(value.toInt()) as Int).toCInt()

public actual fun flsl(value: CLong): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFlsl(value.toLong().toString()) as Int).toCInt()

public actual fun flsll(value: CLonglong): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFlsll(value.toLong().toString()) as Int).toCInt()

public actual fun mallocStatsPrint(writeCb: CFnPtr, cbopaque: MutPtr, opt: ConstPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(writeCb.rawAddress.toString(), cbopaque.rawAddress.toString(), opt.rawAddress.toString())
}

public actual fun mallctl(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMallctl(name.rawAddress.toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun mallctlnametomib(name: ConstPtr, mibp: MutPtr, miplen: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMallctlnametomib(name.rawAddress.toString(), mibp.rawAddress.toString(), miplen.rawAddress.toString()) as Int).toCInt()

public actual fun mallctlbymib(mib: ConstPtr, mible: SizeT, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMallctlbymib(mib.rawAddress.toString(), mible.toLong().toString(), oldp.rawAddress.toString(), oldlenp.rawAddress.toString(), newp.rawAddress.toString(), newlen.toLong().toString()) as Int).toCInt()

public actual fun mallocx(size: SizeT, flags: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMallocx(size.toLong().toString(), flags.toInt()) as String).toLong())

public actual fun rallocx(ptr: MutPtr, size: SizeT, flags: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdRallocx(ptr.rawAddress.toString(), size.toLong().toString(), flags.toInt()) as String).toLong())

public actual fun xallocx(ptr: MutPtr, size: SizeT, extra: SizeT, flags: CInt): SizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdXallocx(ptr.rawAddress.toString(), size.toLong().toString(), extra.toLong().toString(), flags.toInt()) as String).toULong().toUsize()

public actual fun sallocx(ptr: ConstPtr, flags: CInt): SizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSallocx(ptr.rawAddress.toString(), flags.toInt()) as String).toULong().toUsize()

public actual fun dallocx(ptr: MutPtr, flags: CInt) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDallocx(ptr.rawAddress.toString(), flags.toInt())
}

public actual fun sdallocx(ptr: MutPtr, size: SizeT, flags: CInt) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSdallocx(ptr.rawAddress.toString(), size.toLong().toString(), flags.toInt())
}

public actual fun nallocx(size: SizeT, flags: CInt): SizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdNallocx(size.toLong().toString(), flags.toInt()) as String).toULong().toUsize()

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcctl(idtype.toInt(), id.toString(), cmd.toInt(), data.rawAddress.toString()) as Int).toCInt()

public actual fun getpagesize(): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetpagesize() as Int).toCInt()

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetpagesizes(pagesize.rawAddress.toString(), nelem.toInt()) as Int).toCInt()

public actual fun clockGetcpuclockid2(arg1: IdT, arg2: CInt, arg3: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(arg1.toString(), arg2.toInt(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdStrchrnul(s.rawAddress.toString(), c.toInt()) as String).toLong())

public actual fun shmCreateLargepage(path: ConstPtr, flags: CInt, psind: CInt, allocPolicy: CInt, mode: ModeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(path.rawAddress.toString(), flags.toInt(), psind.toInt(), allocPolicy.toInt(), mode.toInt()) as Int).toCInt()

public actual fun shmRename(pathFrom: ConstPtr, pathTo: ConstPtr, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdShmRename(pathFrom.rawAddress.toString(), pathTo.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemfdCreate(name.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun setaudit(auditinfo: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSetaudit(auditinfo.rawAddress.toString()) as Int).toCInt()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdEventfd(initval.toInt(), flags.toInt()) as Int).toCInt()

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdEventfdRead(fd.toInt(), value.rawAddress.toString()) as Int).toCInt()

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdEventfdWrite(fd.toInt(), value.toLong().toString()) as Int).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFdatasync(fd.toInt()) as Int).toCInt()

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdElfAuxInfo(aux.toInt(), buf.rawAddress.toString(), buflen.toInt()) as Int).toCInt()

public actual fun setproctitleFast(fmt: ConstPtr, vararg variadicArgs: Long) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSetproctitleFast(fmt.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString())
}

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(a.rawAddress.toString(), b.rawAddress.toString(), len.toLong().toString()) as Int).toCInt()

public actual fun umtxOp(obj: MutPtr, op: CInt, value: CUlong, uaddr: MutPtr, uaddr2: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdUmtxOp(obj.rawAddress.toString(), op.toInt(), value.toLong().toString(), uaddr.rawAddress.toString(), uaddr2.rawAddress.toString()) as Int).toCInt()

public actual fun sctpPeeloff(s: CInt, id: SctpAssocT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpPeeloff(s.toInt(), id.toInt()) as Int).toCInt()

public actual fun sctpBindx(s: CInt, addrs: MutPtr, num: CInt, tpe: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpBindx(s.toInt(), addrs.rawAddress.toString(), num.toInt(), tpe.toInt()) as Int).toCInt()

public actual fun sctpConnectx(s: CInt, addrs: ConstPtr, addrcnt: CInt, id: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpConnectx(s.toInt(), addrs.rawAddress.toString(), addrcnt.toInt(), id.rawAddress.toString()) as Int).toCInt()

public actual fun sctpGetaddrlen(family: SaFamilyT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(family.toInt()) as Int).toCInt()

public actual fun sctpGetpaddrs(s: CInt, asocid: SctpAssocT, addrs: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(s.toInt(), asocid.toInt(), addrs.rawAddress.toString()) as Int).toCInt()

public actual fun sctpFreepaddrs(addrs: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(addrs.rawAddress.toString())
}

public actual fun sctpGetladdrs(s: CInt, asocid: SctpAssocT, addrs: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(s.toInt(), asocid.toInt(), addrs.rawAddress.toString()) as Int).toCInt()

public actual fun sctpFreeladdrs(addrs: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(addrs.rawAddress.toString())
}

public actual fun sctpOptInfo(s: CInt, id: SctpAssocT, opt: CInt, arg: MutPtr, size: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpOptInfo(s.toInt(), id.toInt(), opt.toInt(), arg.rawAddress.toString(), size.rawAddress.toString()) as Int).toCInt()

public actual fun sctpSendv(sd: CInt, iov: ConstPtr, iovcnt: CInt, addrs: MutPtr, addrcnt: CInt, info: MutPtr, infolen: SocklenT, infotype: CUint, flags: CInt): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpSendv(sd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), addrs.rawAddress.toString(), addrcnt.toInt(), info.rawAddress.toString(), infolen.toInt(), infotype.toInt(), flags.toInt()) as String).toLong().toIsize()

public actual fun sctpRecvv(sd: CInt, iov: ConstPtr, iovcnt: CInt, from: MutPtr, fromlen: MutPtr, info: MutPtr, infolen: MutPtr, infotype: MutPtr, flags: MutPtr): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdSctpRecvv(sd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), from.rawAddress.toString(), fromlen.rawAddress.toString(), info.rawAddress.toString(), infolen.rawAddress.toString(), infotype.rawAddress.toString(), flags.rawAddress.toString()) as String).toLong().toIsize()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerfdCreate(clockid.toInt(), flags.toInt()) as Int).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerfdGettime(fd.toInt(), currValue.rawAddress.toString()) as Int).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()) as Int).toCInt()

public actual fun closefrom(lowfd: CInt) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdClosefrom(lowfd.toInt())
}

public actual fun closeRange(lowfd: CUint, highfd: CUint, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdCloseRange(lowfd.toInt(), highfd.toInt(), flags.toInt()) as Int).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExecvpe(file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun kcmp(pid1: PidT, pid2: PidT, type: CInt, idx1: CUlong, idx2: CUlong): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKcmp(pid1, pid2, type.toInt(), idx1.toLong().toString(), idx2.toLong().toString()) as Int).toCInt()

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDlvsym(handle.rawAddress.toString(), symbol.rawAddress.toString(), version.rawAddress.toString()) as String).toLong())

public actual fun memstatStrerror(error: CInt): ConstPtr =
    ConstPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatStrerror(error.toInt()) as String).toLong())

public actual fun memstatMtlAlloc(): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc() as String).toLong())

public actual fun memstatMtlFirst(list: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(list.rawAddress.toString()) as String).toLong())

public actual fun memstatMtlNext(mtp: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(mtp.rawAddress.toString()) as String).toLong())

public actual fun memstatMtlFind(list: MutPtr, allocator: CInt, name: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(list.rawAddress.toString(), allocator.toInt(), name.rawAddress.toString()) as String).toLong())

public actual fun memstatMtlFree(list: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(list.rawAddress.toString())
}

public actual fun memstatMtlGeterror(list: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(list.rawAddress.toString()) as Int).toCInt()

public actual fun memstatGetName(mtp: ConstPtr): ConstPtr =
    ConstPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdMemstatGetName(mtp.rawAddress.toString()) as String).toLong())

public actual fun kvmDpcpuSetcpu(kd: MutPtr, cpu: CUint): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(kd.rawAddress.toString(), cpu.toInt()) as Int).toCInt()

public actual fun kvmGetargv(kd: MutPtr, p: ConstPtr, nchr: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetargv(kd.rawAddress.toString(), p.rawAddress.toString(), nchr.toInt()) as String).toLong())

public actual fun kvmGetcptime(kd: MutPtr, cpTime: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetcptime(kd.rawAddress.toString(), cpTime.rawAddress.toString()) as Int).toCInt()

public actual fun kvmGetenvv(kd: MutPtr, p: ConstPtr, nchr: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetenvv(kd.rawAddress.toString(), p.rawAddress.toString(), nchr.toInt()) as String).toLong())

public actual fun kvmGeterr(kd: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGeterr(kd.rawAddress.toString()) as String).toLong())

public actual fun kvmGetmaxcpu(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(kd.rawAddress.toString()) as Int).toCInt()

public actual fun kvmGetncpus(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetncpus(kd.rawAddress.toString()) as Int).toCInt()

public actual fun kvmGetpcpu(kd: MutPtr, cpu: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(kd.rawAddress.toString(), cpu.toInt()) as String).toLong())

public actual fun kvmCounterU64Fetch(kd: MutPtr, base: CUlong): kotlin.ULong =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(kd.rawAddress.toString(), base.toLong().toString()) as String).toULong()

public actual fun kvmGetswapinfo(kd: MutPtr, info: MutPtr, maxswap: CInt, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(kd.rawAddress.toString(), info.rawAddress.toString(), maxswap.toInt(), flags.toInt()) as Int).toCInt()

public actual fun kvmNative(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmNative(kd.rawAddress.toString()) as Int).toCInt()

public actual fun kvmNlist(kd: MutPtr, nl: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmNlist(kd.rawAddress.toString(), nl.rawAddress.toString()) as Int).toCInt()

public actual fun kvmNlist2(kd: MutPtr, nl: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmNlist2(kd.rawAddress.toString(), nl.rawAddress.toString()) as Int).toCInt()

public actual fun kvmReadZpcpu(kd: MutPtr, base: CUlong, buf: MutPtr, size: SizeT, cpu: CInt): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(kd.rawAddress.toString(), base.toLong().toString(), buf.rawAddress.toString(), size.toLong().toString(), cpu.toInt()) as String).toLong().toIsize()

public actual fun kvmRead2(kd: MutPtr, addr: KvaddrT, buf: MutPtr, nbytes: SizeT): SsizeT =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKvmRead2(kd.rawAddress.toString(), addr.toLong().toString(), buf.rawAddress.toString(), nbytes.toLong().toString()) as String).toLong().toIsize()

public actual fun extattrNamespaceToString(attrnamespace: CInt, string: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(attrnamespace.toInt(), string.rawAddress.toString()) as Int).toCInt()

public actual fun extattrStringToNamespace(string: ConstPtr, attrnamespace: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(string.rawAddress.toString(), attrnamespace.rawAddress.toString()) as Int).toCInt()

public actual fun realhostname(host: MutPtr, hsize: SizeT, ip: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdRealhostname(host.rawAddress.toString(), hsize.toLong().toString(), ip.rawAddress.toString()) as Int).toCInt()

public actual fun realhostnameSa(host: MutPtr, hsize: SizeT, addr: MutPtr, addrlen: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdRealhostnameSa(host.rawAddress.toString(), hsize.toLong().toString(), addr.rawAddress.toString(), addrlen.toInt()) as Int).toCInt()

public actual fun kldIsloaded(name: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKldIsloaded(name.rawAddress.toString()) as Int).toCInt()

public actual fun kldLoad(name: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKldLoad(name.rawAddress.toString()) as Int).toCInt()

public actual fun kinfoGetvmmap(pid: PidT, cntp: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(pid, cntp.rawAddress.toString()) as String).toLong())

public actual fun hexdump(ptr: ConstPtr, length: CInt, hdr: ConstPtr, flags: CInt) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdHexdump(ptr.rawAddress.toString(), length.toInt(), hdr.rawAddress.toString(), flags.toInt())
}

public actual fun humanizeNumber(buf: MutPtr, len: SizeT, number: Long, suffix: ConstPtr, scale: CInt, flags: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdHumanizeNumber(buf.rawAddress.toString(), len.toLong().toString(), number.toString(), suffix.rawAddress.toString(), scale.toInt(), flags.toInt()) as Int).toCInt()

public actual fun flopen(path: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFlopen(path.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun flopenat(fd: CInt, path: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdFlopenat(fd.toInt(), path.rawAddress.toString(), flags.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getlocalbase(): ConstPtr =
    ConstPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdGetlocalbase() as String).toLong())

public actual fun pidfileOpen(path: ConstPtr, mode: ModeT, pidptr: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPidfileOpen(path.rawAddress.toString(), mode.toInt(), pidptr.rawAddress.toString()) as String).toLong())

public actual fun pidfileWrite(path: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPidfileWrite(path.rawAddress.toString()) as Int).toCInt()

public actual fun pidfileClose(path: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPidfileClose(path.rawAddress.toString()) as Int).toCInt()

public actual fun pidfileRemove(path: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPidfileRemove(path.rawAddress.toString()) as Int).toCInt()

public actual fun pidfileFileno(path: ConstPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdPidfileFileno(path.rawAddress.toString()) as Int).toCInt()

public actual fun procstatOpenSysctl(): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl() as String).toLong())

public actual fun procstatGetfiles(procstat: MutPtr, kp: MutPtr, mmapped: CInt): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(procstat.rawAddress.toString(), kp.rawAddress.toString(), mmapped.toInt()) as String).toLong())

public actual fun procstatFreefiles(procstat: MutPtr, head: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(procstat.rawAddress.toString(), head.rawAddress.toString())
}

public actual fun procstatGetprocs(procstat: MutPtr, what: CInt, arg: CInt, count: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(procstat.rawAddress.toString(), what.toInt(), arg.toInt(), count.rawAddress.toString()) as String).toLong())

public actual fun procstatFreeprocs(procstat: MutPtr, p: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(procstat.rawAddress.toString(), p.rawAddress.toString())
}

public actual fun procstatGetvmmap(procstat: MutPtr, kp: MutPtr, count: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(procstat.rawAddress.toString(), kp.rawAddress.toString(), count.rawAddress.toString()) as String).toLong())

public actual fun procstatFreevmmap(procstat: MutPtr, vmmap: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(procstat.rawAddress.toString(), vmmap.rawAddress.toString())
}

public actual fun procstatClose(procstat: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatClose(procstat.rawAddress.toString())
}

public actual fun procstatFreeargv(procstat: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(procstat.rawAddress.toString())
}

public actual fun procstatFreeenvv(procstat: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(procstat.rawAddress.toString())
}

public actual fun procstatFreegroups(procstat: MutPtr, groups: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(procstat.rawAddress.toString(), groups.rawAddress.toString())
}

public actual fun procstatFreeptlwpinfo(procstat: MutPtr, pl: MutPtr) {
    unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(procstat.rawAddress.toString(), pl.rawAddress.toString())
}

public actual fun procstatGetargv(procstat: MutPtr, kp: MutPtr, nchr: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetargv(procstat.rawAddress.toString(), kp.rawAddress.toString(), nchr.toLong().toString()) as String).toLong())

public actual fun procstatGetenvv(procstat: MutPtr, kp: MutPtr, nchr: SizeT): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(procstat.rawAddress.toString(), kp.rawAddress.toString(), nchr.toLong().toString()) as String).toLong())

public actual fun procstatGetgroups(procstat: MutPtr, kp: MutPtr, count: MutPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(procstat.rawAddress.toString(), kp.rawAddress.toString(), count.rawAddress.toString()) as String).toLong())

public actual fun procstatGetosrel(procstat: MutPtr, kp: MutPtr, osrelp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(procstat.rawAddress.toString(), kp.rawAddress.toString(), osrelp.rawAddress.toString()) as Int).toCInt()

public actual fun procstatGetpathname(procstat: MutPtr, kp: MutPtr, pathname: MutPtr, maxlen: SizeT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(procstat.rawAddress.toString(), kp.rawAddress.toString(), pathname.rawAddress.toString(), maxlen.toLong().toString()) as Int).toCInt()

public actual fun procstatGetrlimit(procstat: MutPtr, kp: MutPtr, which: CInt, rlimit: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(procstat.rawAddress.toString(), kp.rawAddress.toString(), which.toInt(), rlimit.rawAddress.toString()) as Int).toCInt()

public actual fun procstatGetumask(procstat: MutPtr, kp: MutPtr, maskp: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetumask(procstat.rawAddress.toString(), kp.rawAddress.toString(), maskp.rawAddress.toString()) as Int).toCInt()

public actual fun procstatOpenCore(filename: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(filename.rawAddress.toString()) as String).toLong())

public actual fun procstatOpenKvm(nlistf: ConstPtr, memf: ConstPtr): MutPtr =
    MutPtr((unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(nlistf.rawAddress.toString(), memf.rawAddress.toString()) as String).toLong())

public actual fun procstatGetSocketInfo(proc: MutPtr, fst: MutPtr, sock: MutPtr, errbuf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(proc.rawAddress.toString(), fst.rawAddress.toString(), sock.rawAddress.toString(), errbuf.rawAddress.toString()) as Int).toCInt()

public actual fun procstatGetVnodeInfo(proc: MutPtr, fst: MutPtr, vn: MutPtr, errbuf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(proc.rawAddress.toString(), fst.rawAddress.toString(), vn.rawAddress.toString(), errbuf.rawAddress.toString()) as Int).toCInt()

public actual fun procstatGetPtsInfo(proc: MutPtr, fst: MutPtr, pts: MutPtr, errbuf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(proc.rawAddress.toString(), fst.rawAddress.toString(), pts.rawAddress.toString(), errbuf.rawAddress.toString()) as Int).toCInt()

public actual fun procstatGetShmInfo(proc: MutPtr, fst: MutPtr, shm: MutPtr, errbuf: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(proc.rawAddress.toString(), fst.rawAddress.toString(), shm.rawAddress.toString(), errbuf.rawAddress.toString()) as Int).toCInt()

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerCreate(clockId.toInt(), evp.rawAddress.toString(), timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerDelete(timerid: TimerT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerDelete(timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(timerid.rawAddress.toString()) as Int).toCInt()

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerGettime(timerid.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdTimerSettime(timerid.rawAddress.toString(), flags.toInt(), value.rawAddress.toString(), ovalue.rawAddress.toString()) as Int).toCInt()

public actual fun devstatGetnumdevs(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(kd.rawAddress.toString()) as Int).toCInt()

public actual fun devstatGetgeneration(kd: MutPtr): CLong =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(kd.rawAddress.toString()) as String).toLong().toCLong()

public actual fun devstatGetversion(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevstatGetversion(kd.rawAddress.toString()) as Int).toCInt()

public actual fun devstatCheckversion(kd: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(kd.rawAddress.toString()) as Int).toCInt()

public actual fun devstatSelectdevs(devSelect: MutPtr, numSelected: MutPtr, numSelections: MutPtr, selectGeneration: MutPtr, currentGeneration: CLong, devices: MutPtr, numdevs: CInt, matches: MutPtr, numMatches: CInt, devSelections: MutPtr, numDevSelections: CInt, selectMode: DevstatSelectMode, maxshowdevs: CInt, perfSelect: CInt): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(devSelect.rawAddress.toString(), numSelected.rawAddress.toString(), numSelections.rawAddress.toString(), selectGeneration.rawAddress.toString(), currentGeneration.toLong().toString(), devices.rawAddress.toString(), numdevs.toInt(), matches.rawAddress.toString(), numMatches.toInt(), devSelections.rawAddress.toString(), numDevSelections.toInt(), selectMode.toInt(), maxshowdevs.toInt(), perfSelect.toInt()) as Int).toCInt()

public actual fun devstatBuildmatch(matchStr: MutPtr, matches: MutPtr, numMatches: MutPtr): CInt =
    (unixBsdFreebsdlikeFreebsdNapiAddon.libcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(matchStr.rawAddress.toString(), matches.rawAddress.toString(), numMatches.rawAddress.toString()) as Int).toCInt()
