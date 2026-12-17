@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.newlib.vita

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.libc.unix.newlib.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaFutimens")
private external fun wasiLibcUnixNewlibVitaFutimens(p0: Int, p1: Int): Int

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasiLibcUnixNewlibVitaFutimens(fd.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaWritev")
private external fun wasiLibcUnixNewlibVitaWritev(p0: Int, p1: Int, p2: Int): Long

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixNewlibVitaWritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaReadv")
private external fun wasiLibcUnixNewlibVitaReadv(p0: Int, p1: Int, p2: Int): Long

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasiLibcUnixNewlibVitaReadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaSendmsg")
private external fun wasiLibcUnixNewlibVitaSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(s: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixNewlibVitaSendmsg(s.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaRecvmsg")
private external fun wasiLibcUnixNewlibVitaRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(s: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixNewlibVitaRecvmsg(s.toInt(), msg.rawAddress.toInt(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadCreate")
private external fun wasiLibcUnixNewlibVitaPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadAttrGetschedparam")
private external fun wasiLibcUnixNewlibVitaPthreadAttrGetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadAttrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadAttrSetschedparam")
private external fun wasiLibcUnixNewlibVitaPthreadAttrSetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadAttrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadAttrGetprocessoridNp")
private external fun wasiLibcUnixNewlibVitaPthreadAttrGetprocessoridNp(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetprocessoridNp(attr: ConstPtr, processorId: MutPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadAttrGetprocessoridNp(attr.rawAddress.toInt(), processorId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadAttrSetprocessoridNp")
private external fun wasiLibcUnixNewlibVitaPthreadAttrSetprocessoridNp(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetprocessoridNp(attr: MutPtr, processorId: CInt): CInt =
    wasiLibcUnixNewlibVitaPthreadAttrSetprocessoridNp(attr.rawAddress.toInt(), processorId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadGetschedparam")
private external fun wasiLibcUnixNewlibVitaPthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadSetschedparam")
private external fun wasiLibcUnixNewlibVitaPthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadCondattrGetclock")
private external fun wasiLibcUnixNewlibVitaPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixNewlibVitaPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadCondattrSetclock")
private external fun wasiLibcUnixNewlibVitaPthreadCondattrSetclock(p0: Int, p1: Long): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixNewlibVitaPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPthreadGetprocessoridNp")
private external fun wasiLibcUnixNewlibVitaPthreadGetprocessoridNp(): Int

public actual fun pthreadGetprocessoridNp(): CInt =
    wasiLibcUnixNewlibVitaPthreadGetprocessoridNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaGetentropy")
private external fun wasiLibcUnixNewlibVitaGetentropy(p0: Int, p1: Long): Int

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    wasiLibcUnixNewlibVitaGetentropy(buf.rawAddress.toInt(), buflen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibVitaPipe2")
private external fun wasiLibcUnixNewlibVitaPipe2(p0: Int, p1: Int): Int

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasiLibcUnixNewlibVitaPipe2(fds.rawAddress.toInt(), flags.toInt()).toCInt()
