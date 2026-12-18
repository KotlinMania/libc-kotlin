@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.sys.mman

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtSysMmanNapiAddon(): JsAny?

private val newQurtSysMmanNapiAddon: JsAny? = loadNewQurtSysMmanNapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcNewQurtSysMmanMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcNewQurtSysMmanMmap(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtSysMmanMunmap(p0, p1)")
private external fun wasmLibcNewQurtSysMmanMunmap(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtSysMmanMprotect(p0, p1, p2)")
private external fun wasmLibcNewQurtSysMmanMprotect(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSysMmanMlock(p0, p1)")
private external fun wasmLibcNewQurtSysMmanMlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtSysMmanMunlock(p0, p1)")
private external fun wasmLibcNewQurtSysMmanMunlock(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtSysMmanMlockall(p0)")
private external fun wasmLibcNewQurtSysMmanMlockall(addon: JsAny?, p0: Int): Int

@JsFun("(addon) => addon.libcNewQurtSysMmanMunlockall()")
private external fun wasmLibcNewQurtSysMmanMunlockall(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtSysMmanMsync(p0, p1, p2)")
private external fun wasmLibcNewQurtSysMmanMsync(addon: JsAny?, p0: String, p1: String, p2: Int): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasmLibcNewQurtSysMmanMmap(newQurtSysMmanNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toLong().toString()).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasmLibcNewQurtSysMmanMunmap(newQurtSysMmanNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasmLibcNewQurtSysMmanMprotect(newQurtSysMmanNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt()).toCInt()

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcNewQurtSysMmanMlock(newQurtSysMmanNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasmLibcNewQurtSysMmanMunlock(newQurtSysMmanNapiAddon, addr.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun mlockall(flags: CInt): CInt =
    wasmLibcNewQurtSysMmanMlockall(newQurtSysMmanNapiAddon, flags.toInt()).toCInt()

public actual fun munlockall(): CInt =
    wasmLibcNewQurtSysMmanMunlockall(newQurtSysMmanNapiAddon).toCInt()

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasmLibcNewQurtSysMmanMsync(newQurtSysMmanNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), flags.toInt()).toCInt()
