@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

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
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosEpollCreate
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosEpollCreate1
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosEpollCtl
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosEpollPwait
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosEpollWait
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosEventfd
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosGetpagesizes2
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosMincore
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPosixFadvise
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPreadv
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPsetBindLwp
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPsetGetloadavg
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPthreadAttrGetNp
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPthreadAttrGetstackaddr
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPthreadAttrSetstack
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPthreadAttrSetstackaddr
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPtsnameR
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosPwritev
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosStrcasecmpL
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosStrncasecmpL
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosSyncfs
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosTimerfdCreate
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosTimerfdGettime
import io.github.kotlinmania.libc.unix.solarish.illumos.cinterop.libcUnixSolarishIllumosTimerfdSettime
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    libcUnixSolarishIllumosEventfd(initval.toUInt(), flags.toInt()).toCInt()

public actual fun epollPwait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt, sigmask: ConstPtr): CInt =
    libcUnixSolarishIllumosEpollPwait(epfd.toInt(), events.rawAddress.toCPointer<ByteVar>(), maxevents.toInt(), timeout.toInt(), sigmask.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun epollCreate(size: CInt): CInt =
    libcUnixSolarishIllumosEpollCreate(size.toInt()).toCInt()

public actual fun epollCreate1(flags: CInt): CInt =
    libcUnixSolarishIllumosEpollCreate1(flags.toInt()).toCInt()

public actual fun epollWait(epfd: CInt, events: MutPtr, maxevents: CInt, timeout: CInt): CInt =
    libcUnixSolarishIllumosEpollWait(epfd.toInt(), events.rawAddress.toCPointer<ByteVar>(), maxevents.toInt(), timeout.toInt()).toCInt()

public actual fun epollCtl(epfd: CInt, op: CInt, fd: CInt, event: MutPtr): CInt =
    libcUnixSolarishIllumosEpollCtl(epfd.toInt(), op.toInt(), fd.toInt(), event.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mincore(addr: CaddrT, len: SizeT, vec: MutPtr): CInt =
    libcUnixSolarishIllumosMincore(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), vec.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetBindLwp(pset: PsetidT, id: IdT, pid: PidT, opset: MutPtr): CInt =
    libcUnixSolarishIllumosPsetBindLwp(pset.toInt(), id.toInt(), pid, opset.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun psetGetloadavg(pset: PsetidT, load: MutPtr, num: CInt): CInt =
    libcUnixSolarishIllumosPsetGetloadavg(pset.toInt(), load.rawAddress.toCPointer<ByteVar>(), num.toInt()).toCInt()

public actual fun pthreadAttrGetNp(thread: PthreadT, attr: MutPtr): CInt =
    libcUnixSolarishIllumosPthreadAttrGetNp(thread.toUInt(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrGetstackaddr(attr: ConstPtr, stackaddr: MutPtr): CInt =
    libcUnixSolarishIllumosPthreadAttrGetstackaddr(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadAttrSetstack(attr: MutPtr, stackaddr: MutPtr, stacksize: SizeT): CInt =
    libcUnixSolarishIllumosPthreadAttrSetstack(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>(), stacksize.toULong()).toCInt()

public actual fun pthreadAttrSetstackaddr(attr: MutPtr, stackaddr: MutPtr): CInt =
    libcUnixSolarishIllumosPthreadAttrSetstackaddr(attr.rawAddress.toCPointer<ByteVar>(), stackaddr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advice: CInt): CInt =
    libcUnixSolarishIllumosPosixFadvise(fd.toInt(), offset.toLong(), len.toLong(), advice.toInt()).toCInt()

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixSolarishIllumosPreadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    libcUnixSolarishIllumosPwritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt(), offset.toLong()).toIsize()

public actual fun getpagesizes2(pagesize: MutPtr, nelem: CInt): CInt =
    libcUnixSolarishIllumosGetpagesizes2(pagesize.rawAddress.toCPointer<ByteVar>(), nelem.toInt()).toCInt()

public actual fun posixSpawnFileActionsAddfchdirNp(fileActions: MutPtr, fd: CInt): CInt =
    libcUnixSolarishIllumosPosixSpawnFileActionsAddfchdirNp(fileActions.rawAddress.toCPointer<ByteVar>(), fd.toInt()).toCInt()

public actual fun ptsnameR(fildes: CInt, name: MutPtr, namelen: SizeT): CInt =
    libcUnixSolarishIllumosPtsnameR(fildes.toInt(), name.rawAddress.toCPointer<ByteVar>(), namelen.toULong()).toCInt()

public actual fun syncfs(fd: CInt): CInt =
    libcUnixSolarishIllumosSyncfs(fd.toInt()).toCInt()

public actual fun strcasecmpL(s1: ConstPtr, s2: ConstPtr, loc: LocaleT): CInt =
    libcUnixSolarishIllumosStrcasecmpL(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>(), loc.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun strncasecmpL(s1: ConstPtr, s2: ConstPtr, n: SizeT, loc: LocaleT): CInt =
    libcUnixSolarishIllumosStrncasecmpL(s1.rawAddress.toCPointer<ByteVar>(), s2.rawAddress.toCPointer<ByteVar>(), n.toULong(), loc.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerfdCreate(clockid: CInt, flags: CInt): CInt =
    libcUnixSolarishIllumosTimerfdCreate(clockid.toInt(), flags.toInt()).toCInt()

public actual fun timerfdGettime(fd: CInt, currValue: MutPtr): CInt =
    libcUnixSolarishIllumosTimerfdGettime(fd.toInt(), currValue.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun timerfdSettime(fd: CInt, flags: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    libcUnixSolarishIllumosTimerfdSettime(fd.toInt(), flags.toInt(), newValue.rawAddress.toCPointer<ByteVar>(), oldValue.rawAddress.toCPointer<ByteVar>()).toCInt()
