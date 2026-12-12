@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosEventfd")
private external fun wasiLibcUnixSolarishIllumosEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasiLibcUnixSolarishIllumosEventfd(initval.toInt(), flags)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosEpollPwait")
private external fun wasiLibcUnixSolarishIllumosEpollPwait(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    wasiLibcUnixSolarishIllumosEpollPwait(epfd, events.rawAddress.toInt(), maxevents, timeout, sigmask.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosEpollCreate")
private external fun wasiLibcUnixSolarishIllumosEpollCreate(p0: Int): Int

public actual fun epollCreate(size: CInt): CInt =
    wasiLibcUnixSolarishIllumosEpollCreate(size)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosEpollCreate1")
private external fun wasiLibcUnixSolarishIllumosEpollCreate1(p0: Int): Int

public actual fun epollCreate1(flags: CInt): CInt =
    wasiLibcUnixSolarishIllumosEpollCreate1(flags)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosEpollWait")
private external fun wasiLibcUnixSolarishIllumosEpollWait(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    wasiLibcUnixSolarishIllumosEpollWait(epfd, events.rawAddress.toInt(), maxevents, timeout)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosEpollCtl")
private external fun wasiLibcUnixSolarishIllumosEpollCtl(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosEpollCtl(epfd, op, fd, event.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosMincore")
private external fun wasiLibcUnixSolarishIllumosMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPsetBindLwp")
private external fun wasiLibcUnixSolarishIllumosPsetBindLwp(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun psetBindLwp(pset: PsetidT, id: IdT, pid: PidT, opset: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosPsetBindLwp(pset, id, pid, opset.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPsetGetloadavg")
private external fun wasiLibcUnixSolarishIllumosPsetGetloadavg(p0: Int, p1: Int, p2: Int): Int

public actual fun psetGetloadavg(pset: PsetidT, load: MutPtr, num: CInt): CInt =
    wasiLibcUnixSolarishIllumosPsetGetloadavg(pset, load.rawAddress.toInt(), num)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPthreadAttrGetNp")
private external fun wasiLibcUnixSolarishIllumosPthreadAttrGetNp(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosPthreadAttrGetNp(thread.toInt(), attr.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPthreadAttrGetstackaddr")
private external fun wasiLibcUnixSolarishIllumosPthreadAttrGetstackaddr(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosPthreadAttrGetstackaddr(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPthreadAttrSetstack")
private external fun wasiLibcUnixSolarishIllumosPthreadAttrSetstack(p0: Int, p1: Int, p2: Long): Int

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    wasiLibcUnixSolarishIllumosPthreadAttrSetstack(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt(), stacksize.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPthreadAttrSetstackaddr")
private external fun wasiLibcUnixSolarishIllumosPthreadAttrSetstackaddr(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosPthreadAttrSetstackaddr(attr.rawAddress.toInt(), stackaddr.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPosixFadvise")
private external fun wasiLibcUnixSolarishIllumosPosixFadvise(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    wasiLibcUnixSolarishIllumosPosixFadvise(fd, offset, len, advice)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPreadv")
private external fun wasiLibcUnixSolarishIllumosPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixSolarishIllumosPreadv(fd, iov.rawAddress.toInt(), iovcnt, offset)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPwritev")
private external fun wasiLibcUnixSolarishIllumosPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixSolarishIllumosPwritev(fd, iov.rawAddress.toInt(), iovcnt, offset)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosGetpagesizes2")
private external fun wasiLibcUnixSolarishIllumosGetpagesizes2(p0: Int, p1: Int): Int

public actual fun getpagesizes2(pagesize: MutPtr, nelem: CInt): CInt =
    wasiLibcUnixSolarishIllumosGetpagesizes2(pagesize.rawAddress.toInt(), nelem)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp")
private external fun wasiLibcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(p0: Int, p1: Int): Int

public actual fun posixSpawnFileActionsAddfchdirNp(fileActions: MutPtr, fd: CInt): CInt =
    wasiLibcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(fileActions.rawAddress.toInt(), fd)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosPtsnameR")
private external fun wasiLibcUnixSolarishIllumosPtsnameR(p0: Int, p1: Int, p2: Long): Int

public actual fun ptsnameR(fildes: CInt, name: MutPtr, namelen: SizeT): CInt =
    wasiLibcUnixSolarishIllumosPtsnameR(fildes, name.rawAddress.toInt(), namelen.toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosSyncfs")
private external fun wasiLibcUnixSolarishIllumosSyncfs(p0: Int): Int

public actual fun syncfs(fd: CInt): CInt =
    wasiLibcUnixSolarishIllumosSyncfs(fd)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosStrcasecmpL")
private external fun wasiLibcUnixSolarishIllumosStrcasecmpL(p0: Int, p1: Int, p2: Int): Int

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    wasiLibcUnixSolarishIllumosStrcasecmpL(s1.rawAddress.toInt(), s2.rawAddress.toInt(), loc.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosStrncasecmpL")
private external fun wasiLibcUnixSolarishIllumosStrncasecmpL(p0: Int, p1: Int, p2: Long, p3: Int): Int

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    wasiLibcUnixSolarishIllumosStrncasecmpL(s1.rawAddress.toInt(), s2.rawAddress.toInt(), n.toLong(), loc.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosTimerfdCreate")
private external fun wasiLibcUnixSolarishIllumosTimerfdCreate(p0: Int, p1: Int): Int

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    wasiLibcUnixSolarishIllumosTimerfdCreate(clockid, flags)

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosTimerfdGettime")
private external fun wasiLibcUnixSolarishIllumosTimerfdGettime(p0: Int, p1: Int): Int

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosTimerfdGettime(fd, currValue.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishIllumosTimerfdSettime")
private external fun wasiLibcUnixSolarishIllumosTimerfdSettime(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasiLibcUnixSolarishIllumosTimerfdSettime(fd, flags, newValue.rawAddress.toInt(), oldValue.rawAddress.toInt())
