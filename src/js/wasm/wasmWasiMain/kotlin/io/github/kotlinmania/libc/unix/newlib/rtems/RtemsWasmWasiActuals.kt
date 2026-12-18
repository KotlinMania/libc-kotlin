@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.newlib.rtems

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsFutimens")
private external fun wasiLibcUnixNewlibRtemsFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixNewlibRtemsFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsWritev")
private external fun wasiLibcUnixNewlibRtemsWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixNewlibRtemsWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsReadv")
private external fun wasiLibcUnixNewlibRtemsReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixNewlibRtemsReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsPthreadCreate")
private external fun wasiLibcUnixNewlibRtemsPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixNewlibRtemsPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsPthreadCondattrSetclock")
private external fun wasiLibcUnixNewlibRtemsPthreadCondattrSetclock(p0: Int, p1: Long): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixNewlibRtemsPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsGetentropy")
private external fun wasiLibcUnixNewlibRtemsGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixNewlibRtemsGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsArc4randomBuf")
private external fun wasiLibcUnixNewlibRtemsArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(buf: MutPtr, nbytes: SizeT) {
    wasiLibcUnixNewlibRtemsArc4randomBuf(buf.rawAddress.toInt(), nbytes.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibRtemsSetgroups")
private external fun wasiLibcUnixNewlibRtemsSetgroups(p0: Int, p1: Int): Int

public actual fun setgroups(ngroups: CInt, grouplist: ConstPtr): CInt =
    wasiLibcUnixNewlibRtemsSetgroups(ngroups.toInt(), grouplist.rawAddress.toInt()).toCInt()
