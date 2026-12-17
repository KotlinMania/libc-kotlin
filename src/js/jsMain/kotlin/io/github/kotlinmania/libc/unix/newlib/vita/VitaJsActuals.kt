@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib.vita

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

private val unixNewlibVitaNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaFutimens(fd.toInt(), times.rawAddress.toString()) as Int).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaWritev(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaReadv(fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()) as String).toLong().toIsize()

public actual fun sendmsg(s: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaSendmsg(s.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun recvmsg(s: CInt, msg: MutPtr, flags: CInt): SsizeT =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaRecvmsg(s.toInt(), msg.rawAddress.toString(), flags.toInt()) as String).toLong().toIsize()

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadCreate(native.rawAddress.toString(), attr.rawAddress.toString(), f.rawAddress.toString(), value.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetschedparam(attr: ConstPtr, param: MutPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadAttrGetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetschedparam(attr: MutPtr, param: ConstPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadAttrSetschedparam(attr.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrGetprocessoridNp(attr: ConstPtr, processorId: MutPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadAttrGetprocessoridNp(attr.rawAddress.toString(), processorId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadAttrSetprocessoridNp(attr: MutPtr, processorId: CInt): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadAttrSetprocessoridNp(attr.rawAddress.toString(), processorId.toInt()) as Int).toCInt()

public actual fun pthreadGetschedparam(native: PthreadT, policy: MutPtr, param: MutPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadGetschedparam(native.toLong().toString(), policy.rawAddress.toString(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadSetschedparam(native: PthreadT, policy: CInt, param: ConstPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadSetschedparam(native.toLong().toString(), policy.toInt(), param.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrGetclock(attr: ConstPtr, clockId: MutPtr): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadCondattrGetclock(attr.rawAddress.toString(), clockId.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadCondattrSetclock(attr.rawAddress.toString(), clockId.toLong().toString()) as Int).toCInt()

public actual fun pthreadGetprocessoridNp(): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPthreadGetprocessoridNp() as Int).toCInt()

public actual fun getentropy(buf: MutPtr, buflen: SizeT): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaGetentropy(buf.rawAddress.toString(), buflen.toLong().toString()) as Int).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    (unixNewlibVitaNapiAddon.libcUnixNewlibVitaPipe2(fds.rawAddress.toString(), flags.toInt()) as Int).toCInt()
