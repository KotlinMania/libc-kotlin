@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.newlib.espidf

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixNewlibEspidfPthreadCreate")
private external fun wasiLibcUnixNewlibEspidfPthreadCreate(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    wasiLibcUnixNewlibEspidfPthreadCreate(native.rawAddress.toInt(), attr.rawAddress.toInt(), f.rawAddress.toInt(), value.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibEspidfGetrandom")
private external fun wasiLibcUnixNewlibEspidfGetrandom(p0: Int, p1: Long, p2: Int): Long

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    wasiLibcUnixNewlibEspidfGetrandom(buf.rawAddress.toInt(), buflen.toLong(), flags.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibEspidfGethostname")
private external fun wasiLibcUnixNewlibEspidfGethostname(p0: Int, p1: Long)

public actual fun gethostname(name: MutPtr, namelen: SsizeT) {
    wasiLibcUnixNewlibEspidfGethostname(name.rawAddress.toInt(), namelen)
}

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibEspidfSendmsg")
private external fun wasiLibcUnixNewlibEspidfSendmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun sendmsg(s: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasiLibcUnixNewlibEspidfSendmsg(s, msg.rawAddress.toInt(), flags)

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibEspidfRecvmsg")
private external fun wasiLibcUnixNewlibEspidfRecvmsg(p0: Int, p1: Int, p2: Int): Long

public actual fun recvmsg(s: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasiLibcUnixNewlibEspidfRecvmsg(s, msg.rawAddress.toInt(), flags)

@kotlin.wasm.WasmImport("libc", "libcUnixNewlibEspidfEventfd")
private external fun wasiLibcUnixNewlibEspidfEventfd(p0: Int, p1: Int): Int

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    wasiLibcUnixNewlibEspidfEventfd(initval.toInt(), flags)
