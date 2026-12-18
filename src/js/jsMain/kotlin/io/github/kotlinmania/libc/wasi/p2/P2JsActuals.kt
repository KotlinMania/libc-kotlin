@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.wasi.p2

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.wasi.SizeT
import io.github.kotlinmania.libc.wasi.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private val wasiP2NapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun socket(domain: CInt, type: CInt, protocol: CInt): CInt =
    (wasiP2NapiAddon.libcWasiP2Socket(domain.toInt(), type.toInt(), protocol.toInt()) as Int).toCInt()

public actual fun connect(fd: CInt, name: ConstPtr, addrlen: SocklenT): CInt =
    (wasiP2NapiAddon.libcWasiP2Connect(fd.toInt(), name.rawAddress.toString(), addrlen.toInt()) as Int).toCInt()

public actual fun bind(socket: CInt, addr: ConstPtr, addrlen: SocklenT): CInt =
    (wasiP2NapiAddon.libcWasiP2Bind(socket.toInt(), addr.rawAddress.toString(), addrlen.toInt()) as Int).toCInt()

public actual fun listen(socket: CInt, backlog: CInt): CInt =
    (wasiP2NapiAddon.libcWasiP2Listen(socket.toInt(), backlog.toInt()) as Int).toCInt()

public actual fun accept(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    (wasiP2NapiAddon.libcWasiP2Accept(socket.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int).toCInt()

public actual fun accept4(socket: CInt, addr: MutPtr, addrlen: MutPtr, flags: CInt): CInt =
    (wasiP2NapiAddon.libcWasiP2Accept4(socket.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString(), flags.toInt()) as Int).toCInt()

public actual fun getsockname(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    (wasiP2NapiAddon.libcWasiP2Getsockname(socket.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int).toCInt()

public actual fun getpeername(socket: CInt, addr: MutPtr, addrlen: MutPtr): CInt =
    (wasiP2NapiAddon.libcWasiP2Getpeername(socket.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as Int).toCInt()

public actual fun sendto(socket: CInt, buffer: ConstPtr, length: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT =
    (wasiP2NapiAddon.libcWasiP2Sendto(socket.toInt(), buffer.rawAddress.toString(), length.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.toInt()) as String).toLong().toIsize()

public actual fun recvfrom(socket: CInt, buffer: MutPtr, length: SizeT, flags: CInt, addr: MutPtr, addrlen: MutPtr): SsizeT =
    (wasiP2NapiAddon.libcWasiP2Recvfrom(socket.toInt(), buffer.rawAddress.toString(), length.toLong().toString(), flags.toInt(), addr.rawAddress.toString(), addrlen.rawAddress.toString()) as String).toLong().toIsize()

public actual fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    (wasiP2NapiAddon.libcWasiP2Getsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.rawAddress.toString()) as Int).toCInt()

public actual fun setsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: ConstPtr, optlen: SocklenT): CInt =
    (wasiP2NapiAddon.libcWasiP2Setsockopt(sockfd.toInt(), level.toInt(), optname.toInt(), optval.rawAddress.toString(), optlen.toInt()) as Int).toCInt()

public actual fun getaddrinfo(host: ConstPtr, serv: ConstPtr, hint: ConstPtr, res: MutPtr): CInt =
    (wasiP2NapiAddon.libcWasiP2Getaddrinfo(host.rawAddress.toString(), serv.rawAddress.toString(), hint.rawAddress.toString(), res.rawAddress.toString()) as Int).toCInt()

public actual fun freeaddrinfo(p: MutPtr) {
    wasiP2NapiAddon.libcWasiP2Freeaddrinfo(p.rawAddress.toString())
}

public actual fun gaiStrerror(ecode: CInt): ConstPtr =
    ConstPtr((wasiP2NapiAddon.libcWasiP2GaiStrerror(ecode.toInt()) as String).toLong())
