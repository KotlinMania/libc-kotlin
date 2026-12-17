@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

import io.github.kotlinmania.libc.*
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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFhlink")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFhlink(p0: Int, p1: Int): Int

public actual fun fhlink(fhp: MutPtr, to: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFhlink(fhp.rawAddress.toInt(), to.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFhlinkat")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFhlinkat(p0: Int, p1: Int, p2: Int): Int

public actual fun fhlinkat(fhp: MutPtr, tofd: CInt, to: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFhlinkat(fhp.rawAddress.toInt(), tofd.toInt(), to.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFhreadlink")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFhreadlink(p0: Int, p1: Int, p2: Long): Int

public actual fun fhreadlink(fhp: MutPtr, buf: MutPtr, bufsize: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFhreadlink(fhp.rawAddress.toInt(), buf.rawAddress.toInt(), bufsize.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetfhat")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetfhat(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getfhat(fd: CInt, path: MutPtr, fhp: MutPtr, flag: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdGetfhat(fd.toInt(), path.rawAddress.toInt(), fhp.rawAddress.toInt(), flag.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdError")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdError(): Int

public actual fun error(): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdError().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioCancel")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioCancel(p0: Int, p1: Int): Int

public actual fun aioCancel(fd: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioCancel(fd.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioError")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioError(p0: Int): Int

public actual fun aioError(aiocbp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioError(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioFsync")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioFsync(p0: Int, p1: Int): Int

public actual fun aioFsync(op: CInt, aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioFsync(op.toInt(), aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioRead")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioRead(p0: Int): Int

public actual fun aioRead(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioRead(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioReadv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioReadv(p0: Int): Int

public actual fun aioReadv(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioReadv(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioReturn")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioReturn(p0: Int): Long

public actual fun aioReturn(aiocbp: MutPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioReturn(aiocbp.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioSuspend")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioSuspend(p0: Int, p1: Int, p2: Int): Int

public actual fun aioSuspend(aiocbList: ConstPtr, nitems: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioSuspend(aiocbList.rawAddress.toInt(), nitems.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioWrite")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioWrite(p0: Int): Int

public actual fun aioWrite(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioWrite(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioWritev")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioWritev(p0: Int): Int

public actual fun aioWritev(aiocbp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioWritev(aiocbp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCopyFileRange")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCopyFileRange(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int): Long

public actual fun copyFileRange(infd: CInt, inoffp: MutPtr, outfd: CInt, outoffp: MutPtr, len: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdCopyFileRange(infd.toInt(), inoffp.rawAddress.toInt(), outfd.toInt(), outoffp.rawAddress.toInt(), len.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevnameR")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevnameR(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun devnameR(dev: DevT, mode: ModeT, buf: MutPtr, len: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdDevnameR(dev.toInt(), mode.toInt(), buf.rawAddress.toInt(), len.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(p0: Int, p1: Int, p2: Int): Int

public actual fun extattrDeleteFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(p0: Int, p1: Int, p2: Int): Int

public actual fun extattrDeleteFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(p0: Int, p1: Int, p2: Int): Int

public actual fun extattrDeleteLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrGetFd")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrGetFd(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrGetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrGetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrGetFile")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrGetFile(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrGetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrGetFile(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrGetLink")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrGetLink(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrGetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrGetLink(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrListFd")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrListFd(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun extattrListFd(fd: CInt, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrListFd(fd.toInt(), attrnamespace.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrListFile")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrListFile(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun extattrListFile(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrListFile(path.rawAddress.toInt(), attrnamespace.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrListLink")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrListLink(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun extattrListLink(path: ConstPtr, attrnamespace: CInt, data: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrListLink(path.rawAddress.toInt(), attrnamespace.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrSetFd")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrSetFd(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrSetFd(fd: CInt, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrSetFd(fd.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrSetFile")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrSetFile(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrSetFile(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrSetFile(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrSetLink")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrSetLink(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Long

public actual fun extattrSetLink(path: ConstPtr, attrnamespace: CInt, attrname: ConstPtr, data: ConstPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrSetLink(path.rawAddress.toInt(), attrnamespace.toInt(), attrname.rawAddress.toInt(), data.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFspacectl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFspacectl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun fspacectl(fd: CInt, cmd: CInt, rqsr: ConstPtr, flags: CInt, rmsr: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFspacectl(fd.toInt(), cmd.toInt(), rqsr.rawAddress.toInt(), flags.toInt(), rmsr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdJail")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdJail(p0: Int): Int

public actual fun jail(jail: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdJail(jail.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdJailAttach")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdJailAttach(p0: Int): Int

public actual fun jailAttach(jid: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdJailAttach(jid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdJailRemove")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdJailRemove(p0: Int): Int

public actual fun jailRemove(jid: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdJailRemove(jid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdJailGet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdJailGet(p0: Int, p1: Int, p2: Int): Int

public actual fun jailGet(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdJailGet(iov.rawAddress.toInt(), niov.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdJailSet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdJailSet(p0: Int, p1: Int, p2: Int): Int

public actual fun jailSet(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdJailSet(iov.rawAddress.toInt(), niov.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdLioListio")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdLioListio(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun lioListio(mode: CInt, aiocbList: ConstPtr, nitems: CInt, sevp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdLioListio(mode.toInt(), aiocbList.rawAddress.toInt(), nitems.toInt(), sevp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetutxuser")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetutxuser(p0: Int): Int

public actual fun getutxuser(user: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdGetutxuser(user.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSetutxdb")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSetutxdb(p0: Int, p1: Int): Int

public actual fun setutxdb(type: CInt, file: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSetutxdb(type.toInt(), file.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdAioWaitcomplete")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(p0: Int, p1: Int): Long

public actual fun aioWaitcomplete(iocbp: MutPtr, timeout: MutPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(iocbp.rawAddress.toInt(), timeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMqGetfdNp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMqGetfdNp(p0: Int): Int

public actual fun mqGetfdNp(mqd: MqdT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMqGetfdNp(mqd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdWaitid")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdWaitid(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdWaitid(idtype.toInt(), id, infop.rawAddress.toInt(), options.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPtsnameR")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPtsnameR(fd.toInt(), buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFtok")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFtok(p0: Int, p1: Int): Long

public actual fun ftok(pathname: ConstPtr, projId: CInt): KeyT =
    wasiLibcUnixBsdFreebsdlikeFreebsdFtok(pathname.rawAddress.toInt(), projId.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdShmget")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdShmget(p0: Long, p1: Long, p2: Int): Int

public actual fun shmget(key: KeyT, size: SizeT, shmflg: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdShmget(key.toLong(), size.toLong(), shmflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdShmat")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdShmat(p0: Int, p1: Int, p2: Int): Int

public actual fun shmat(shmid: CInt, shmaddr: ConstPtr, shmflg: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdShmat(shmid.toInt(), shmaddr.rawAddress.toInt(), shmflg.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdShmdt")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdShmdt(p0: Int): Int

public actual fun shmdt(shmaddr: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdShmdt(shmaddr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdShmctl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdShmctl(p0: Int, p1: Int, p2: Int): Int

public actual fun shmctl(shmid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdShmctl(shmid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSemget")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSemget(p0: Long, p1: Int, p2: Int): Int

public actual fun semget(key: KeyT, nsems: CInt, semflg: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSemget(key.toLong(), nsems.toInt(), semflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSemctl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSemctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun semctl(semid: CInt, semnum: CInt, cmd: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSemctl(semid.toInt(), semnum.toInt(), cmd.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSemop")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSemop(p0: Int, p1: Int, p2: Long): Int

public actual fun semop(semid: CInt, sops: MutPtr, nsops: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSemop(semid.toInt(), sops.rawAddress.toInt(), nsops.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMsgctl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMsgctl(p0: Int, p1: Int, p2: Int): Int

public actual fun msgctl(msqid: CInt, cmd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMsgctl(msqid.toInt(), cmd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMsgget")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMsgget(p0: Long, p1: Int): Int

public actual fun msgget(key: KeyT, msgflg: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMsgget(key.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMsgsnd")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMsgsnd(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun msgsnd(msqid: CInt, msgp: ConstPtr, msgsz: SizeT, msgflg: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMsgsnd(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCfmakesane")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCfmakesane(p0: Int)

public actual fun cfmakesane(termios: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdCfmakesane(termios.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPdfork")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPdfork(p0: Int, p1: Int): Int

public actual fun pdfork(fdp: MutPtr, flags: CInt): PidT =
    wasiLibcUnixBsdFreebsdlikeFreebsdPdfork(fdp.rawAddress.toInt(), flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPdgetpid")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPdgetpid(p0: Int, p1: Int): Int

public actual fun pdgetpid(fd: CInt, pidp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPdgetpid(fd.toInt(), pidp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPdkill")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPdkill(p0: Int, p1: Int): Int

public actual fun pdkill(fd: CInt, signum: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPdkill(fd.toInt(), signum.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdRtprioThread")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdRtprioThread(p0: Int, p1: Int, p2: Int): Int

public actual fun rtprioThread(function: CInt, lwpid: LwpidT, rtp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdRtprioThread(function.toInt(), lwpid, rtp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdUuidgen")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdUuidgen(p0: Int, p1: Int): Int

public actual fun uuidgen(store: MutPtr, count: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdUuidgen(store.rawAddress.toInt(), count.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdThrKill")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdThrKill(p0: Long, p1: Int): Int

public actual fun thrKill(id: CLong, sig: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdThrKill(id.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdThrKill2")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdThrKill2(p0: Int, p1: Long, p2: Int): Int

public actual fun thrKill2(pid: PidT, id: CLong, sig: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdThrKill2(pid, id.toLong(), sig.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdThrSelf")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdThrSelf(p0: Int): Int

public actual fun thrSelf(tid: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdThrSelf(tid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp(): Int

public actual fun pthreadGetthreadidNp(): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadGetaffinityNp(td: PthreadT, cpusetsize: SizeT, cpusetp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(td.toLong(), cpusetsize.toLong(), cpusetp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadSetaffinityNp(td: PthreadT, cpusetsize: SizeT, cpusetp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(td.toLong(), cpusetsize.toLong(), cpusetp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSchedGetaffinity")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedGetaffinity(pid: PidT, cpusetsz: SizeT, cpuset: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(pid, cpusetsz.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSchedSetaffinity")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(p0: Int, p1: Long, p2: Int): Int

public actual fun schedSetaffinity(pid: PidT, cpusetsz: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(pid, cpusetsz.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSchedGetcpu")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSchedGetcpu(): Int

public actual fun schedGetcpu(): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSchedGetcpu().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(p0: Int): Int

public actual fun pthreadMutexConsistent(mutex: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(mutex.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrGetrobust(attr: MutPtr, robust: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(attr.rawAddress.toInt(), robust.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(p0: Int, p1: Int): Int

public actual fun pthreadMutexattrSetrobust(attr: MutPtr, robust: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(attr.rawAddress.toInt(), robust.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadSpinInit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(p0: Int, p1: Int): Int

public actual fun pthreadSpinInit(lock: MutPtr, pshared: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(lock.rawAddress.toInt(), pshared.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(p0: Int): Int

public actual fun pthreadSpinDestroy(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadSpinLock")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(p0: Int): Int

public actual fun pthreadSpinLock(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(p0: Int): Int

public actual fun pthreadSpinTrylock(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(p0: Int): Int

public actual fun pthreadSpinUnlock(lock: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(lock.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadTimedjoinNp(thread: PthreadT, retval: MutPtr, abstime: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(thread.toLong(), retval.rawAddress.toInt(), abstime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdStatfs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdStatfs(p0: Int, p1: Int): Int

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdStatfs(path.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFstatfs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFstatfs(p0: Int, p1: Int): Int

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFstatfs(fd.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDup3")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDup3(p0: Int, p1: Int, p2: Int): Int

public actual fun dup3(src: CInt, dst: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdDup3(src.toInt(), dst.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdXuname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdXuname(p0: Int, p1: Int): Int

public actual fun xuname(nmln: CInt, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdXuname(nmln.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSendmmsg")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSendmmsg(p0: Int, p1: Int, p2: Long, p3: Int): Long

public actual fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: SizeT, flags: CInt): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdSendmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdRecvmmsg")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdRecvmmsg(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Long

public actual fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: SizeT, flags: CInt, timeout: ConstPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdRecvmmsg(sockfd.toInt(), msgvec.rawAddress.toInt(), vlen.toLong(), flags.toInt(), timeout.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemmem")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(haystack: ConstPtr, haystacklen: SizeT, needle: ConstPtr, needlelen: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemmem(haystack.rawAddress.toInt(), haystacklen.toLong(), needle.rawAddress.toInt(), needlelen.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFhopen")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFhopen(p0: Int, p1: Int): Int

public actual fun fhopen(fhp: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFhopen(fhp.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFhstat")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFhstat(p0: Int, p1: Int): Int

public actual fun fhstat(fhp: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFhstat(fhp.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFhstatfs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFhstatfs(p0: Int, p1: Int): Int

public actual fun fhstatfs(fhp: ConstPtr, buf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFhstatfs(fhp.rawAddress.toInt(), buf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetfh")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetfh(p0: Int, p1: Int): Int

public actual fun getfh(path: ConstPtr, fhp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdGetfh(path.rawAddress.toInt(), fhp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdLgetfh")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdLgetfh(p0: Int, p1: Int): Int

public actual fun lgetfh(path: ConstPtr, fhp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdLgetfh(path.rawAddress.toInt(), fhp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetfsstat")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetfsstat(p0: Int, p1: Long, p2: Int): Int

public actual fun getfsstat(buf: MutPtr, bufsize: CLong, mode: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdGetfsstat(buf.rawAddress.toInt(), bufsize.toLong(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetmntinfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetmntinfo(p0: Int, p1: Int): Int

public actual fun getmntinfo(mntbufp: MutPtr, mode: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdGetmntinfo(mntbufp.rawAddress.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMount")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMount(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun mount(type: ConstPtr, dir: ConstPtr, flags: CInt, data: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMount(type.rawAddress.toInt(), dir.rawAddress.toInt(), flags.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdNmount")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdNmount(p0: Int, p1: Int, p2: Int): Int

public actual fun nmount(iov: MutPtr, niov: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdNmount(iov.rawAddress.toInt(), niov.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSetproctitle")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSetproctitle(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long)

public actual fun setproctitle(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixBsdFreebsdlikeFreebsdSetproctitle(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdRfork")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdRfork(p0: Int): Int

public actual fun rfork(flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdRfork(flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun cpusetGetaffinity(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun cpusetSetaffinity(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCpuset")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCpuset(p0: Int): Int

public actual fun cpuset(setid: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCpuset(setid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCpusetGetid")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCpusetGetid(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun cpusetGetid(level: CpulevelT, which: CpuwhichT, id: IdT, setid: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCpusetGetid(level.toInt(), which.toInt(), id, setid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCpusetSetid")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCpusetSetid(p0: Int, p1: Long, p2: Int): Int

public actual fun cpusetSetid(which: CpuwhichT, id: IdT, setid: CpusetidT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCpusetSetid(which.toInt(), id, setid.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapEnter")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapEnter(): Int

public actual fun capEnter(): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapEnter().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapGetmode")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapGetmode(p0: Int): Int

public actual fun capGetmode(modep: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapGetmode(modep.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapFcntlsGet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(p0: Int, p1: Int): Int

public actual fun capFcntlsGet(fd: CInt, fcntlrightsp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(fd.toInt(), fcntlrightsp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(p0: Int, p1: Int): Int

public actual fun capFcntlsLimit(fd: CInt, fcntlrights: kotlin.UInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(fd.toInt(), fcntlrights.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapIoctlsGet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(p0: Int, p1: Int, p2: Long): Long

public actual fun capIoctlsGet(fd: CInt, cmds: MutPtr, maxcmds: Usize): Isize =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(fd.toInt(), cmds.rawAddress.toInt(), maxcmds.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(p0: Int, p1: Int, p2: Long): Int

public actual fun capIoctlsLimit(fd: CInt, cmds: ConstPtr, ncmds: Usize): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(fd.toInt(), cmds.rawAddress.toInt(), ncmds.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsInit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsInit(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun capRightsInit(version: CInt, rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsInit(version.toInt(), rights.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsGet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsGet(p0: Int, p1: Int, p2: Int): Int

public actual fun capRightsGet(version: CInt, fd: CInt, rightsp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsGet(version.toInt(), fd.toInt(), rightsp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsSet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsSet(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun capRightsSet(rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsSet(rights.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsClear")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsClear(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun capRightsClear(rights: MutPtr, vararg variadicArgs: Long): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsClear(rights.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsIsSet")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun capRightsIsSet(rights: ConstPtr, vararg variadicArgs: Long): Boolean =
    (wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(rights.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsIsValid")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(p0: Int): Int

public actual fun capRightsIsValid(rights: ConstPtr): Boolean =
    (wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(rights.rawAddress.toInt()) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsLimit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsLimit(p0: Int, p1: Int): Int

public actual fun capRightsLimit(fd: CInt, rights: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsLimit(fd.toInt(), rights.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsMerge")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsMerge(p0: Int, p1: Int): Int

public actual fun capRightsMerge(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsMerge(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsRemove")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsRemove(p0: Int, p1: Int): Int

public actual fun capRightsRemove(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsRemove(dst.rawAddress.toInt(), src.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapRightsContains")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsContains(p0: Int, p1: Int): Int

public actual fun capRightsContains(big: ConstPtr, little: ConstPtr): Boolean =
    (wasiLibcUnixBsdFreebsdlikeFreebsdCapRightsContains(big.rawAddress.toInt(), little.rawAddress.toInt()) != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCapSandboxed")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCapSandboxed(): Int

public actual fun capSandboxed(): Boolean =
    (wasiLibcUnixBsdFreebsdlikeFreebsdCapSandboxed() != 0)

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdReallocarray")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdReallocarray(p0: Int, p1: Long, p2: Long): Int

public actual fun reallocarray(ptr: MutPtr, nmemb: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdReallocarray(ptr.rawAddress.toInt(), nmemb.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFfs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFfs(p0: Int): Int

public actual fun ffs(value: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFfs(value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFfsl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFfsl(p0: Long): Int

public actual fun ffsl(value: CLong): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFfsl(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFfsll")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFfsll(p0: Long): Int

public actual fun ffsll(value: CLonglong): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFfsll(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFls")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFls(p0: Int): Int

public actual fun fls(value: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFls(value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFlsl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFlsl(p0: Long): Int

public actual fun flsl(value: CLong): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFlsl(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFlsll")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFlsll(p0: Long): Int

public actual fun flsll(value: CLonglong): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFlsll(value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMallocStatsPrint")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(p0: Int, p1: Int, p2: Int)

public actual fun mallocStatsPrint(writeCb: CFnPtr, cbopaque: MutPtr, opt: ConstPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(writeCb.rawAddress.toInt(), cbopaque.rawAddress.toInt(), opt.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMallctl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMallctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long): Int

public actual fun mallctl(name: ConstPtr, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMallctl(name.rawAddress.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMallctlnametomib")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMallctlnametomib(p0: Int, p1: Int, p2: Int): Int

public actual fun mallctlnametomib(name: ConstPtr, mibp: MutPtr, miplen: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMallctlnametomib(name.rawAddress.toInt(), mibp.rawAddress.toInt(), miplen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMallctlbymib")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMallctlbymib(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mallctlbymib(mib: ConstPtr, mible: SizeT, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMallctlbymib(mib.rawAddress.toInt(), mible.toLong(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMallocx(p0: Long, p1: Int): Int

public actual fun mallocx(size: SizeT, flags: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMallocx(size.toLong(), flags.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdRallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdRallocx(p0: Int, p1: Long, p2: Int): Int

public actual fun rallocx(ptr: MutPtr, size: SizeT, flags: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdRallocx(ptr.rawAddress.toInt(), size.toLong(), flags.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdXallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdXallocx(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun xallocx(ptr: MutPtr, size: SizeT, extra: SizeT, flags: CInt): SizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdXallocx(ptr.rawAddress.toInt(), size.toLong(), extra.toLong(), flags.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSallocx(p0: Int, p1: Int): Long

public actual fun sallocx(ptr: ConstPtr, flags: CInt): SizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdSallocx(ptr.rawAddress.toInt(), flags.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDallocx(p0: Int, p1: Int)

public actual fun dallocx(ptr: MutPtr, flags: CInt) {
    wasiLibcUnixBsdFreebsdlikeFreebsdDallocx(ptr.rawAddress.toInt(), flags.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSdallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSdallocx(p0: Int, p1: Long, p2: Int)

public actual fun sdallocx(ptr: MutPtr, size: SizeT, flags: CInt) {
    wasiLibcUnixBsdFreebsdlikeFreebsdSdallocx(ptr.rawAddress.toInt(), size.toLong(), flags.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdNallocx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdNallocx(p0: Long, p1: Int): Long

public actual fun nallocx(size: SizeT, flags: CInt): SizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdNallocx(size.toLong(), flags.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcctl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcctl(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun procctl(idtype: IdtypeT, id: IdT, cmd: CInt, data: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcctl(idtype.toInt(), id, cmd.toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetpagesize")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetpagesize(): Int

public actual fun getpagesize(): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdGetpagesize().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetpagesizes")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetpagesizes(p0: Int, p1: Int): Int

public actual fun getpagesizes(pagesize: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdGetpagesizes(pagesize.rawAddress.toInt(), nelem.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(p0: Long, p1: Int, p2: Int): Int

public actual fun clockGetcpuclockid2(arg1: IdT, arg2: CInt, arg3: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(arg1, arg2.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdStrchrnul")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdStrchrnul(p0: Int, p1: Int): Int

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdStrchrnul(s.rawAddress.toInt(), c.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdShmCreateLargepage")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun shmCreateLargepage(path: ConstPtr, flags: CInt, psind: CInt, allocPolicy: CInt, mode: ModeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(path.rawAddress.toInt(), flags.toInt(), psind.toInt(), allocPolicy.toInt(), mode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdShmRename")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdShmRename(p0: Int, p1: Int, p2: Int): Int

public actual fun shmRename(pathFrom: ConstPtr, pathTo: ConstPtr, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdShmRename(pathFrom.rawAddress.toInt(), pathTo.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemfdCreate")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemfdCreate(p0: Int, p1: Int): Int

public actual fun memfdCreate(name: ConstPtr, flags: CUint): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMemfdCreate(name.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSetaudit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSetaudit(p0: Int): Int

public actual fun setaudit(auditinfo: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSetaudit(auditinfo.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdEventfd")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdEventfd(initval.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdEventfdRead")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdEventfdRead(p0: Int, p1: Int): Int

public actual fun eventfdRead(fd: CInt, value: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdEventfdRead(fd.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdEventfdWrite")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdEventfdWrite(p0: Int, p1: Long): Int

public actual fun eventfdWrite(fd: CInt, value: EventfdT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdEventfdWrite(fd.toInt(), value.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFdatasync")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFdatasync(p0: Int): Int

public actual fun fdatasync(fd: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFdatasync(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdElfAuxInfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdElfAuxInfo(p0: Int, p1: Int, p2: Int): Int

public actual fun elfAuxInfo(aux: CInt, buf: MutPtr, buflen: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdElfAuxInfo(aux.toInt(), buf.rawAddress.toInt(), buflen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSetproctitleFast")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSetproctitleFast(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long)

public actual fun setproctitleFast(fmt: ConstPtr, vararg variadicArgs: Long) {
    wasiLibcUnixBsdFreebsdlikeFreebsdSetproctitleFast(fmt.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun timingsafeBcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(a.rawAddress.toInt(), b.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun timingsafeMemcmp(a: ConstPtr, b: ConstPtr, len: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(a.rawAddress.toInt(), b.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdUmtxOp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdUmtxOp(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int): Int

public actual fun umtxOp(obj: MutPtr, op: CInt, value: CUlong, uaddr: MutPtr, uaddr2: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdUmtxOp(obj.rawAddress.toInt(), op.toInt(), value.toLong(), uaddr.rawAddress.toInt(), uaddr2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpPeeloff")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpPeeloff(p0: Int, p1: Int): Int

public actual fun sctpPeeloff(s: CInt, id: SctpAssocT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpPeeloff(s.toInt(), id.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpBindx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpBindx(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sctpBindx(s: CInt, addrs: MutPtr, num: CInt, tpe: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpBindx(s.toInt(), addrs.rawAddress.toInt(), num.toInt(), tpe.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpConnectx")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpConnectx(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sctpConnectx(s: CInt, addrs: ConstPtr, addrcnt: CInt, id: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpConnectx(s.toInt(), addrs.rawAddress.toInt(), addrcnt.toInt(), id.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(p0: Int): Int

public actual fun sctpGetaddrlen(family: SaFamilyT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(family.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(p0: Int, p1: Int, p2: Int): Int

public actual fun sctpGetpaddrs(s: CInt, asocid: SctpAssocT, addrs: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(s.toInt(), asocid.toInt(), addrs.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(p0: Int)

public actual fun sctpFreepaddrs(addrs: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(addrs.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpGetladdrs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(p0: Int, p1: Int, p2: Int): Int

public actual fun sctpGetladdrs(s: CInt, asocid: SctpAssocT, addrs: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(s.toInt(), asocid.toInt(), addrs.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(p0: Int)

public actual fun sctpFreeladdrs(addrs: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(addrs.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpOptInfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpOptInfo(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun sctpOptInfo(s: CInt, id: SctpAssocT, opt: CInt, arg: MutPtr, size: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpOptInfo(s.toInt(), id.toInt(), opt.toInt(), arg.rawAddress.toInt(), size.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpSendv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpSendv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: Int): Long

public actual fun sctpSendv(sd: CInt, iov: ConstPtr, iovcnt: CInt, addrs: MutPtr, addrcnt: CInt, info: MutPtr, infolen: SocklenT, infotype: CUint, flags: CInt): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpSendv(sd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), addrs.rawAddress.toInt(), addrcnt.toInt(), info.rawAddress.toInt(), infolen.toInt(), infotype.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdSctpRecvv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdSctpRecvv(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int, p6: Int, p7: Int, p8: Int): Long

public actual fun sctpRecvv(sd: CInt, iov: ConstPtr, iovcnt: CInt, from: MutPtr, fromlen: MutPtr, info: MutPtr, infolen: MutPtr, infotype: MutPtr, flags: MutPtr): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdSctpRecvv(sd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), from.rawAddress.toInt(), fromlen.rawAddress.toInt(), info.rawAddress.toInt(), infolen.rawAddress.toInt(), infotype.rawAddress.toInt(), flags.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerfdCreate")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerfdCreate(p0: Int, p1: Int): Int

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerfdGettime")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerfdGettime(p0: Int, p1: Int): Int

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerfdGettime(fd.toInt(), currValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerfdSettime")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerfdSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toInt(), oldValue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdClosefrom")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdClosefrom(p0: Int)

public actual fun closefrom(lowfd: CInt) {
    wasiLibcUnixBsdFreebsdlikeFreebsdClosefrom(lowfd.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdCloseRange")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdCloseRange(p0: Int, p1: Int, p2: Int): Int

public actual fun closeRange(lowfd: CUint, highfd: CUint, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdCloseRange(lowfd.toInt(), highfd.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExecvpe")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExecvpe(p0: Int, p1: Int, p2: Int): Int

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdExecvpe(file.rawAddress.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKcmp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKcmp(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long): Int

public actual fun kcmp(pid1: PidT, pid2: PidT, type: CInt, idx1: CUlong, idx2: CUlong): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKcmp(pid1, pid2, type.toInt(), idx1.toLong(), idx2.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDlvsym")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDlvsym(p0: Int, p1: Int, p2: Int): Int

public actual fun dlvsym(handle: MutPtr, symbol: ConstPtr, version: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdDlvsym(handle.rawAddress.toInt(), symbol.rawAddress.toInt(), version.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatStrerror")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatStrerror(p0: Int): Int

public actual fun memstatStrerror(error: CInt): ConstPtr =
    ConstPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemstatStrerror(error.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc(): Int

public actual fun memstatMtlAlloc(): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(p0: Int): Int

public actual fun memstatMtlFirst(list: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(list.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatMtlNext")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(p0: Int): Int

public actual fun memstatMtlNext(mtp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(mtp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatMtlFind")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(p0: Int, p1: Int, p2: Int): Int

public actual fun memstatMtlFind(list: MutPtr, allocator: CInt, name: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(list.rawAddress.toInt(), allocator.toInt(), name.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatMtlFree")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(p0: Int)

public actual fun memstatMtlFree(list: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(list.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(p0: Int): Int

public actual fun memstatMtlGeterror(list: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(list.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdMemstatGetName")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdMemstatGetName(p0: Int): Int

public actual fun memstatGetName(mtp: ConstPtr): ConstPtr =
    ConstPtr(wasiLibcUnixBsdFreebsdlikeFreebsdMemstatGetName(mtp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(p0: Int, p1: Int): Int

public actual fun kvmDpcpuSetcpu(kd: MutPtr, cpu: CUint): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(kd.rawAddress.toInt(), cpu.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetargv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetargv(p0: Int, p1: Int, p2: Int): Int

public actual fun kvmGetargv(kd: MutPtr, p: ConstPtr, nchr: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetargv(kd.rawAddress.toInt(), p.rawAddress.toInt(), nchr.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetcptime")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetcptime(p0: Int, p1: Int): Int

public actual fun kvmGetcptime(kd: MutPtr, cpTime: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetcptime(kd.rawAddress.toInt(), cpTime.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetenvv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetenvv(p0: Int, p1: Int, p2: Int): Int

public actual fun kvmGetenvv(kd: MutPtr, p: ConstPtr, nchr: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetenvv(kd.rawAddress.toInt(), p.rawAddress.toInt(), nchr.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGeterr")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGeterr(p0: Int): Int

public actual fun kvmGeterr(kd: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdKvmGeterr(kd.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(p0: Int): Int

public actual fun kvmGetmaxcpu(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetncpus")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetncpus(p0: Int): Int

public actual fun kvmGetncpus(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetncpus(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetpcpu")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(p0: Int, p1: Int): Int

public actual fun kvmGetpcpu(kd: MutPtr, cpu: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(kd.rawAddress.toInt(), cpu.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(p0: Int, p1: Long): Long

public actual fun kvmCounterU64Fetch(kd: MutPtr, base: CUlong): kotlin.ULong =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(kd.rawAddress.toInt(), base.toLong()).toULong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun kvmGetswapinfo(kd: MutPtr, info: MutPtr, maxswap: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(kd.rawAddress.toInt(), info.rawAddress.toInt(), maxswap.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmNative")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmNative(p0: Int): Int

public actual fun kvmNative(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmNative(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmNlist")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmNlist(p0: Int, p1: Int): Int

public actual fun kvmNlist(kd: MutPtr, nl: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmNlist(kd.rawAddress.toInt(), nl.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmNlist2")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmNlist2(p0: Int, p1: Int): Int

public actual fun kvmNlist2(kd: MutPtr, nl: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmNlist2(kd.rawAddress.toInt(), nl.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(p0: Int, p1: Long, p2: Int, p3: Long, p4: Int): Long

public actual fun kvmReadZpcpu(kd: MutPtr, base: CUlong, buf: MutPtr, size: SizeT, cpu: CInt): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(kd.rawAddress.toInt(), base.toLong(), buf.rawAddress.toInt(), size.toLong(), cpu.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKvmRead2")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKvmRead2(p0: Int, p1: Long, p2: Int, p3: Long): Long

public actual fun kvmRead2(kd: MutPtr, addr: KvaddrT, buf: MutPtr, nbytes: SizeT): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdKvmRead2(kd.rawAddress.toInt(), addr.toLong(), buf.rawAddress.toInt(), nbytes.toLong()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(p0: Int, p1: Int): Int

public actual fun extattrNamespaceToString(attrnamespace: CInt, string: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(attrnamespace.toInt(), string.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(p0: Int, p1: Int): Int

public actual fun extattrStringToNamespace(string: ConstPtr, attrnamespace: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(string.rawAddress.toInt(), attrnamespace.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdRealhostname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdRealhostname(p0: Int, p1: Long, p2: Int): Int

public actual fun realhostname(host: MutPtr, hsize: SizeT, ip: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdRealhostname(host.rawAddress.toInt(), hsize.toLong(), ip.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdRealhostnameSa")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdRealhostnameSa(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun realhostnameSa(host: MutPtr, hsize: SizeT, addr: MutPtr, addrlen: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdRealhostnameSa(host.rawAddress.toInt(), hsize.toLong(), addr.rawAddress.toInt(), addrlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKldIsloaded")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKldIsloaded(p0: Int): Int

public actual fun kldIsloaded(name: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKldIsloaded(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKldLoad")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKldLoad(p0: Int): Int

public actual fun kldLoad(name: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdKldLoad(name.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(p0: Int, p1: Int): Int

public actual fun kinfoGetvmmap(pid: PidT, cntp: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(pid, cntp.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdHexdump")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdHexdump(p0: Int, p1: Int, p2: Int, p3: Int)

public actual fun hexdump(ptr: ConstPtr, length: CInt, hdr: ConstPtr, flags: CInt) {
    wasiLibcUnixBsdFreebsdlikeFreebsdHexdump(ptr.rawAddress.toInt(), length.toInt(), hdr.rawAddress.toInt(), flags.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdHumanizeNumber")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdHumanizeNumber(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Int): Int

public actual fun humanizeNumber(buf: MutPtr, len: SizeT, number: Long, suffix: ConstPtr, scale: CInt, flags: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdHumanizeNumber(buf.rawAddress.toInt(), len.toLong(), number, suffix.rawAddress.toInt(), scale.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFlopen")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFlopen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun flopen(path: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFlopen(path.rawAddress.toInt(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFlopenat")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFlopenat(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun flopenat(fd: CInt, path: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFlopenat(fd.toInt(), path.rawAddress.toInt(), flags.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdGetlocalbase")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdGetlocalbase(): Int

public actual fun getlocalbase(): ConstPtr =
    ConstPtr(wasiLibcUnixBsdFreebsdlikeFreebsdGetlocalbase().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPidfileOpen")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPidfileOpen(p0: Int, p1: Int, p2: Int): Int

public actual fun pidfileOpen(path: ConstPtr, mode: ModeT, pidptr: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdPidfileOpen(path.rawAddress.toInt(), mode.toInt(), pidptr.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPidfileWrite")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPidfileWrite(p0: Int): Int

public actual fun pidfileWrite(path: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPidfileWrite(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPidfileClose")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPidfileClose(p0: Int): Int

public actual fun pidfileClose(path: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPidfileClose(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPidfileRemove")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPidfileRemove(p0: Int): Int

public actual fun pidfileRemove(path: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPidfileRemove(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdPidfileFileno")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdPidfileFileno(p0: Int): Int

public actual fun pidfileFileno(path: ConstPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdPidfileFileno(path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl(): Int

public actual fun procstatOpenSysctl(): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetfiles")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(p0: Int, p1: Int, p2: Int): Int

public actual fun procstatGetfiles(procstat: MutPtr, kp: MutPtr, mmapped: CInt): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), mmapped.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreefiles")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(p0: Int, p1: Int)

public actual fun procstatFreefiles(procstat: MutPtr, head: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(procstat.rawAddress.toInt(), head.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetprocs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procstatGetprocs(procstat: MutPtr, what: CInt, arg: CInt, count: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(procstat.rawAddress.toInt(), what.toInt(), arg.toInt(), count.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(p0: Int, p1: Int)

public actual fun procstatFreeprocs(procstat: MutPtr, p: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(procstat.rawAddress.toInt(), p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(p0: Int, p1: Int, p2: Int): Int

public actual fun procstatGetvmmap(procstat: MutPtr, kp: MutPtr, count: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), count.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(p0: Int, p1: Int)

public actual fun procstatFreevmmap(procstat: MutPtr, vmmap: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(procstat.rawAddress.toInt(), vmmap.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatClose")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatClose(p0: Int)

public actual fun procstatClose(procstat: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatClose(procstat.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreeargv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(p0: Int)

public actual fun procstatFreeargv(procstat: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(procstat.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(p0: Int)

public actual fun procstatFreeenvv(procstat: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(procstat.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreegroups")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(p0: Int, p1: Int)

public actual fun procstatFreegroups(procstat: MutPtr, groups: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(procstat.rawAddress.toInt(), groups.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(p0: Int, p1: Int)

public actual fun procstatFreeptlwpinfo(procstat: MutPtr, pl: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(procstat.rawAddress.toInt(), pl.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetargv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetargv(p0: Int, p1: Int, p2: Long): Int

public actual fun procstatGetargv(procstat: MutPtr, kp: MutPtr, nchr: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetargv(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), nchr.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetenvv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(p0: Int, p1: Int, p2: Long): Int

public actual fun procstatGetenvv(procstat: MutPtr, kp: MutPtr, nchr: SizeT): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), nchr.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetgroups")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(p0: Int, p1: Int, p2: Int): Int

public actual fun procstatGetgroups(procstat: MutPtr, kp: MutPtr, count: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), count.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetosrel")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(p0: Int, p1: Int, p2: Int): Int

public actual fun procstatGetosrel(procstat: MutPtr, kp: MutPtr, osrelp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), osrelp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetpathname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun procstatGetpathname(procstat: MutPtr, kp: MutPtr, pathname: MutPtr, maxlen: SizeT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), pathname.rawAddress.toInt(), maxlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procstatGetrlimit(procstat: MutPtr, kp: MutPtr, which: CInt, rlimit: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), which.toInt(), rlimit.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetumask")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetumask(p0: Int, p1: Int, p2: Int): Int

public actual fun procstatGetumask(procstat: MutPtr, kp: MutPtr, maskp: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetumask(procstat.rawAddress.toInt(), kp.rawAddress.toInt(), maskp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatOpenCore")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(p0: Int): Int

public actual fun procstatOpenCore(filename: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(filename.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(p0: Int, p1: Int): Int

public actual fun procstatOpenKvm(nlistf: ConstPtr, memf: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(nlistf.rawAddress.toInt(), memf.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procstatGetSocketInfo(proc: MutPtr, fst: MutPtr, sock: MutPtr, errbuf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(proc.rawAddress.toInt(), fst.rawAddress.toInt(), sock.rawAddress.toInt(), errbuf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procstatGetVnodeInfo(proc: MutPtr, fst: MutPtr, vn: MutPtr, errbuf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(proc.rawAddress.toInt(), fst.rawAddress.toInt(), vn.rawAddress.toInt(), errbuf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procstatGetPtsInfo(proc: MutPtr, fst: MutPtr, pts: MutPtr, errbuf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(proc.rawAddress.toInt(), fst.rawAddress.toInt(), pts.rawAddress.toInt(), errbuf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun procstatGetShmInfo(proc: MutPtr, fst: MutPtr, shm: MutPtr, errbuf: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(proc.rawAddress.toInt(), fst.rawAddress.toInt(), shm.rawAddress.toInt(), errbuf.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerCreate")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun timerCreate(clockId: ClockidT, evp: MutPtr, timerid: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerCreate(clockId.toInt(), evp.rawAddress.toInt(), timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerDelete")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerDelete(p0: Int): Int

public actual fun timerDelete(timerid: TimerT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerDelete(timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerGetoverrun")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(p0: Int): Int

public actual fun timerGetoverrun(timerid: TimerT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(timerid.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerGettime")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerGettime(p0: Int, p1: Int): Int

public actual fun timerGettime(timerid: TimerT, value: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerGettime(timerid.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdTimerSettime")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdTimerSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerSettime(timerid: TimerT, flags: CInt, value: ConstPtr, ovalue: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdTimerSettime(timerid.rawAddress.toInt(), flags.toInt(), value.rawAddress.toInt(), ovalue.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(p0: Int): Int

public actual fun devstatGetnumdevs(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(p0: Int): Long

public actual fun devstatGetgeneration(kd: MutPtr): CLong =
    wasiLibcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(kd.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevstatGetversion")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevstatGetversion(p0: Int): Int

public actual fun devstatGetversion(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdDevstatGetversion(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevstatCheckversion")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(p0: Int): Int

public actual fun devstatCheckversion(kd: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(kd.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(p0: Int, p1: Int, p2: Int, p3: Int, p4: Long, p5: Int, p6: Int, p7: Int, p8: Int, p9: Int, p10: Int, p11: Int, p12: Int, p13: Int): Int

public actual fun devstatSelectdevs(devSelect: MutPtr, numSelected: MutPtr, numSelections: MutPtr, selectGeneration: MutPtr, currentGeneration: CLong, devices: MutPtr, numdevs: CInt, matches: MutPtr, numMatches: CInt, devSelections: MutPtr, numDevSelections: CInt, selectMode: DevstatSelectMode, maxshowdevs: CInt, perfSelect: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(devSelect.rawAddress.toInt(), numSelected.rawAddress.toInt(), numSelections.rawAddress.toInt(), selectGeneration.rawAddress.toInt(), currentGeneration.toLong(), devices.rawAddress.toInt(), numdevs.toInt(), matches.rawAddress.toInt(), numMatches.toInt(), devSelections.rawAddress.toInt(), numDevSelections.toInt(), selectMode.toInt(), maxshowdevs.toInt(), perfSelect.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(p0: Int, p1: Int, p2: Int): Int

public actual fun devstatBuildmatch(matchStr: MutPtr, matches: MutPtr, numMatches: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(matchStr.rawAddress.toInt(), matches.rawAddress.toInt(), numMatches.rawAddress.toInt()).toCInt()
