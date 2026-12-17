@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.unistd

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val newQurtUnistdNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun access(pathname: ConstPtr, mode: CInt): CInt =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdAccess(pathname.rawAddress.toString(), mode.toInt()) as Int).toCInt()

public actual fun close(fd: CInt): CInt =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdClose(fd.toInt()) as Int).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdLseek(fd.toInt(), offset.toLong().toString(), whence.toInt()) as String).toLong().toCLong()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdRead(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as Int).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdWrite(fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()) as Int).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdFtruncate(fd.toInt(), length.toLong().toString()) as Int).toCInt()

public actual fun unlink(pathname: ConstPtr): CInt =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdUnlink(pathname.rawAddress.toString()) as Int).toCInt()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr((newQurtUnistdNapiAddon.libcNewQurtUnistdGetcwd(buf.rawAddress.toString(), size.toLong().toString()) as String).toLong())

public actual fun rmdir(pathname: ConstPtr): CInt =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdRmdir(pathname.rawAddress.toString()) as Int).toCInt()

public actual fun getpid(): PidT =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdGetpid() as Int).toCInt()

public actual fun sleep(seconds: CUint): CUint =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdSleep(seconds.toInt()) as Int).toCUint()

public actual fun sysconf(name: CInt): CLong =
    (newQurtUnistdNapiAddon.libcNewQurtUnistdSysconf(name.toInt()) as String).toLong().toCLong()
