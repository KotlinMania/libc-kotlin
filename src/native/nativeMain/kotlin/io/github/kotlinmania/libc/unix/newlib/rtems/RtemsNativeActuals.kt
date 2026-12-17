@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib.rtems

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsArc4randomBuf
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsFutimens
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsGetentropy
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsPthreadCondattrSetclock
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsPthreadCreate
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsReadv
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsSetgroups
import io.github.kotlinmania.libc.unix.newlib.rtems.cinterop.libcUnixNewlibRtemsWritev
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    libcUnixNewlibRtemsFutimens(fd.toInt(), times.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixNewlibRtemsWritev(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    libcUnixNewlibRtemsReadv(fd.toInt(), iov.rawAddress.toCPointer<ByteVar>(), iovcnt.toInt()).toIsize()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    libcUnixNewlibRtemsPthreadCreate(native.rawAddress.toCPointer<ByteVar>(), attr.rawAddress.toCPointer<ByteVar>(), f.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    libcUnixNewlibRtemsPthreadCondattrSetclock(attr.rawAddress.toCPointer<ByteVar>(), clockId.toULong()).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    libcUnixNewlibRtemsGetentropy(buf.rawAddress.toCPointer<ByteVar>(), buflen.toULong()).toCInt()

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    libcUnixNewlibRtemsArc4randomBuf(buf.rawAddress.toCPointer<ByteVar>(), nbytes.toULong())
}

public actual fun setgroups(ngroups: CInt, grouplist: ConstPtr): CInt =
    libcUnixNewlibRtemsSetgroups(ngroups.toInt(), grouplist.rawAddress.toCPointer<ByteVar>()).toCInt()
