@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.wasi.p2

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.wasi.SizeT
import io.github.kotlinmania.libc.wasi.SsizeT
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Accept
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Accept4
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Bind
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Connect
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Freeaddrinfo
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2GaiStrerror
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Getaddrinfo
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Getpeername
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Getsockname
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Getsockopt
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Listen
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Recvfrom
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Sendto
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Setsockopt
import io.github.kotlinmania.libc.wasi.p2.cinterop.libcWasiP2Socket
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    libcWasiP2Socket(domain.toInt(), type.toInt(), protocol.toInt()).toCInt()

public actual fun connect(fd: CInt, name: ConstPtr, addrlen: SocklenT): CInt =
    libcWasiP2Connect(fd.toInt(), name.rawAddress.toCPointer<ByteVar>(), addrlen.toUInt()).toCInt()

public actual fun bind(socket: CInt, addr: ConstPtr, addrlen: SocklenT): CInt =
    libcWasiP2Bind(socket.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.toUInt()).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    libcWasiP2Listen(socket.toInt(), backlog.toInt()).toCInt()

public actual fun accept(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    libcWasiP2Accept(socket.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun accept4(socket: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    libcWasiP2Accept4(socket.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>(), flags.toInt()).toCInt()

public actual fun getsockname(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    libcWasiP2Getsockname(socket.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getpeername(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    libcWasiP2Getpeername(socket.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun sendto(socket: CInt, buffer: ConstPtr, length: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    libcWasiP2Sendto(socket.toInt(), buffer.rawAddress.toCPointer<ByteVar>(), length.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.toUInt()).toIsize()

public actual fun recvfrom(socket: CInt, buffer: MutPtr, length: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    libcWasiP2Recvfrom(socket.toInt(), buffer.rawAddress.toCPointer<ByteVar>(), length.toULong(), flags.toInt(), addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>()).toIsize()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    libcWasiP2Getsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toCPointer<ByteVar>(), optlen.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun setsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: ConstPtr, optlen: SocklenT): CInt =
    libcWasiP2Setsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toCPointer<ByteVar>(), optlen.toUInt()).toCInt()

public actual fun getaddrinfo(host: ConstPtr, serv: ConstPtr, hint: ConstPtr, res: MutPtr): CInt =
    libcWasiP2Getaddrinfo(host.rawAddress.toCPointer<ByteVar>(), serv.rawAddress.toCPointer<ByteVar>(), hint.rawAddress.toCPointer<ByteVar>(), res.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun freeaddrinfo(p: MutPtr) {
    libcWasiP2Freeaddrinfo(p.rawAddress.toCPointer<ByteVar>())
}

public actual fun gaiStrerror(ecode: CInt): ConstPtr =
    ConstPtr(libcWasiP2GaiStrerror(ecode.toInt())?.toLong() ?: 0L)
