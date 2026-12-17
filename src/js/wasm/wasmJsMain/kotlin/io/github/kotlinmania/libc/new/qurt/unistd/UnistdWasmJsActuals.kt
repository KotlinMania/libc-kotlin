@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.unistd

import io.github.kotlinmania.libc.*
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

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtUnistdNapiAddon(): JsAny?

private val newQurtUnistdNapiAddon: JsAny? = loadNewQurtUnistdNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcNewQurtUnistdAccess(p0, p1)")
private external fun wasmLibcNewQurtUnistdAccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtUnistdClose(p0)")
private external fun wasmLibcNewQurtUnistdClose(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtUnistdLseek(p0, p1, p2)")
private external fun wasmLibcNewQurtUnistdLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtUnistdRead(p0, p1, p2)")
private external fun wasmLibcNewQurtUnistdRead(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtUnistdWrite(p0, p1, p2)")
private external fun wasmLibcNewQurtUnistdWrite(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtUnistdFtruncate(p0, p1)")
private external fun wasmLibcNewQurtUnistdFtruncate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtUnistdUnlink(p0)")
private external fun wasmLibcNewQurtUnistdUnlink(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtUnistdGetcwd(p0, p1)")
private external fun wasmLibcNewQurtUnistdGetcwd(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0) => addon.libcNewQurtUnistdRmdir(p0)")
private external fun wasmLibcNewQurtUnistdRmdir(addon: JsAny?, p0: String): Int

@JsFun("(addon) => addon.libcNewQurtUnistdGetpid()")
private external fun wasmLibcNewQurtUnistdGetpid(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcNewQurtUnistdSleep(p0)")
private external fun wasmLibcNewQurtUnistdSleep(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtUnistdSysconf(p0)")
private external fun wasmLibcNewQurtUnistdSysconf(addon: JsAny?, p0: Int): String

public actual fun access(pathname: ConstPtr, mode: CInt): CInt =
    wasmLibcNewQurtUnistdAccess(newQurtUnistdNapiAddon, pathname.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun close(fd: CInt): CInt =
    wasmLibcNewQurtUnistdClose(newQurtUnistdNapiAddon, fd.toInt()).toCInt()

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasmLibcNewQurtUnistdLseek(newQurtUnistdNapiAddon, fd.toInt(), offset.toLong().toString(), whence.toInt()).toLong().toCLong()

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasmLibcNewQurtUnistdRead(newQurtUnistdNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toCInt()

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasmLibcNewQurtUnistdWrite(newQurtUnistdNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString()).toCInt()

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasmLibcNewQurtUnistdFtruncate(newQurtUnistdNapiAddon, fd.toInt(), length.toLong().toString()).toCInt()

public actual fun unlink(pathname: ConstPtr): CInt =
    wasmLibcNewQurtUnistdUnlink(newQurtUnistdNapiAddon, pathname.rawAddress.toString()).toCInt()

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasmLibcNewQurtUnistdGetcwd(newQurtUnistdNapiAddon, buf.rawAddress.toString(), size.toLong().toString()).toLong())

public actual fun rmdir(pathname: ConstPtr): CInt =
    wasmLibcNewQurtUnistdRmdir(newQurtUnistdNapiAddon, pathname.rawAddress.toString()).toCInt()

public actual fun getpid(): PidT =
    wasmLibcNewQurtUnistdGetpid(newQurtUnistdNapiAddon).toCInt()

public actual fun sleep(seconds: CUint): CUint =
    wasmLibcNewQurtUnistdSleep(newQurtUnistdNapiAddon, seconds.toInt()).toCUint()

public actual fun sysconf(name: CInt): CLong =
    wasmLibcNewQurtUnistdSysconf(newQurtUnistdNapiAddon, name.toInt()).toLong().toCLong()
