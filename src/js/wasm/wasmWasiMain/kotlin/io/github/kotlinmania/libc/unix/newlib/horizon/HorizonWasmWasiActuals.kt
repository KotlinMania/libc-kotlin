@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.newlib.horizon

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.newlib.ClockidT
import io.github.kotlinmania.libc.unix.newlib.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadCreate")
private external fun wasiLibcUnixNewlibHorizonPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadAttrGetschedparam")
private external fun wasiLibcUnixNewlibHorizonPthreadAttrGetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadAttrGetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadAttrSetschedparam")
private external fun wasiLibcUnixNewlibHorizonPthreadAttrSetschedparam(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadAttrSetschedparam(attr.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadAttrGetprocessoridNp")
private external fun wasiLibcUnixNewlibHorizonPthreadAttrGetprocessoridNp(p0: Int, p1: Int): Int

public actual fun pthreadAttrGetprocessoridNp(attr: ConstPtr, processorId: MutPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadAttrGetprocessoridNp(attr.rawAddress.toInt(), processorId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadAttrSetprocessoridNp")
private external fun wasiLibcUnixNewlibHorizonPthreadAttrSetprocessoridNp(p0: Int, p1: Int): Int

public actual fun pthreadAttrSetprocessoridNp(attr: MutPtr, processorId: CInt): CInt =
    wasiLibcUnixNewlibHorizonPthreadAttrSetprocessoridNp(attr.rawAddress.toInt(), processorId.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadGetschedparam")
private external fun wasiLibcUnixNewlibHorizonPthreadGetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadGetschedparam(native.toLong(), policy.rawAddress.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadSetschedparam")
private external fun wasiLibcUnixNewlibHorizonPthreadSetschedparam(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadSetschedparam(native.toLong(), policy.toInt(), param.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadCondattrGetclock")
private external fun wasiLibcUnixNewlibHorizonPthreadCondattrGetclock(p0: Int, p1: Int): Int

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    wasiLibcUnixNewlibHorizonPthreadCondattrGetclock(attr.rawAddress.toInt(), clockId.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadCondattrSetclock")
private external fun wasiLibcUnixNewlibHorizonPthreadCondattrSetclock(p0: Int, p1: Long): Int

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    wasiLibcUnixNewlibHorizonPthreadCondattrSetclock(attr.rawAddress.toInt(), clockId.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonPthreadGetprocessoridNp")
private external fun wasiLibcUnixNewlibHorizonPthreadGetprocessoridNp(): Int

public actual fun pthreadGetprocessoridNp(): CInt =
    wasiLibcUnixNewlibHorizonPthreadGetprocessoridNp().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonGetrandom")
private external fun wasiLibcUnixNewlibHorizonGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixNewlibHorizonGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibHorizonGethostid")
private external fun wasiLibcUnixNewlibHorizonGethostid(): Long

public actual fun gethostid(): CLong =
    wasiLibcUnixNewlibHorizonGethostid().toCLong()
