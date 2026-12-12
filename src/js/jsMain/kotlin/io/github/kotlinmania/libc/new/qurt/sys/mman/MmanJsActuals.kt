@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.sys.mman

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val newQurtSysMmanNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr((newQurtSysMmanNapiAddon.libcNewQurtSysMmanMmap(addr.rawAddress.toString(), len.toLong().toString(), prot, flags, fd, offset.toString()) as String).toLong())

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMunmap(addr.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMprotect(addr.rawAddress.toString(), len.toLong().toString(), prot) as Int)

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMlock(addr.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMunlock(addr.rawAddress.toString(), len.toLong().toString()) as Int)

public actual fun mlockall(flags: CInt): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMlockall(flags) as Int)

public actual fun munlockall(): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMunlockall() as Int)

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    (newQurtSysMmanNapiAddon.libcNewQurtSysMmanMsync(addr.rawAddress.toString(), len.toLong().toString(), flags) as Int)
