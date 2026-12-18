@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.wasi.p2

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.wasi.SizeT
import io.github.kotlinmania.libc.wasi.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcWasiP2Socket")
private external fun wasiLibcWasiP2Socket(p0: Int, p1: Int, p2: Int): Int

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    wasiLibcWasiP2Socket(domain.toInt(), type.toInt(), protocol.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Connect")
private external fun wasiLibcWasiP2Connect(p0: Int, p1: Int, p2: Int): Int

public actual fun connect(fd: CInt, name: ConstPtr, addrlen: SocklenT): CInt =
    wasiLibcWasiP2Connect(fd.toInt(), name.rawAddress.toInt(), addrlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Bind")
private external fun wasiLibcWasiP2Bind(p0: Int, p1: Int, p2: Int): Int

public actual fun bind(socket: CInt, addr: ConstPtr, addrlen: SocklenT): CInt =
    wasiLibcWasiP2Bind(socket.toInt(), addr.rawAddress.toInt(), addrlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Listen")
private external fun wasiLibcWasiP2Listen(p0: Int, p1: Int): Int

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    wasiLibcWasiP2Listen(socket.toInt(), backlog.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Accept")
private external fun wasiLibcWasiP2Accept(p0: Int, p1: Int, p2: Int): Int

public actual fun accept(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    wasiLibcWasiP2Accept(socket.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Accept4")
private external fun wasiLibcWasiP2Accept4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun accept4(socket: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    wasiLibcWasiP2Accept4(socket.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt(), flags.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Getsockname")
private external fun wasiLibcWasiP2Getsockname(p0: Int, p1: Int, p2: Int): Int

public actual fun getsockname(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    wasiLibcWasiP2Getsockname(socket.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Getpeername")
private external fun wasiLibcWasiP2Getpeername(p0: Int, p1: Int, p2: Int): Int

public actual fun getpeername(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    wasiLibcWasiP2Getpeername(socket.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Sendto")
private external fun wasiLibcWasiP2Sendto(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun sendto(socket: CInt, buffer: ConstPtr, length: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    wasiLibcWasiP2Sendto(socket.toInt(), buffer.rawAddress.toInt(), length.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Recvfrom")
private external fun wasiLibcWasiP2Recvfrom(p0: Int, p1: Int, p2: Long, p3: Int, p4: Int, p5: Int): Long

public actual fun recvfrom(socket: CInt, buffer: MutPtr, length: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    wasiLibcWasiP2Recvfrom(socket.toInt(), buffer.rawAddress.toInt(), length.toLong(), flags.toInt(), addr.rawAddress.toInt(), addrlen.rawAddress.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Getsockopt")
private external fun wasiLibcWasiP2Getsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    wasiLibcWasiP2Getsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Setsockopt")
private external fun wasiLibcWasiP2Setsockopt(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun setsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: ConstPtr, optlen: SocklenT): CInt =
    wasiLibcWasiP2Setsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toInt(), optlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Getaddrinfo")
private external fun wasiLibcWasiP2Getaddrinfo(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun getaddrinfo(host: ConstPtr, serv: ConstPtr, hint: ConstPtr, res: MutPtr): CInt =
    wasiLibcWasiP2Getaddrinfo(host.rawAddress.toInt(), serv.rawAddress.toInt(), hint.rawAddress.toInt(), res.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcWasiP2Freeaddrinfo")
private external fun wasiLibcWasiP2Freeaddrinfo(p0: Int)

public actual fun freeaddrinfo(p: MutPtr) {
    wasiLibcWasiP2Freeaddrinfo(p.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcWasiP2GaiStrerror")
private external fun wasiLibcWasiP2GaiStrerror(p0: Int): Int

public actual fun gaiStrerror(ecode: CInt): ConstPtr =
    ConstPtr(wasiLibcWasiP2GaiStrerror(ecode.toInt()).toUInt().toLong())
