@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.netbsd.utmpx

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val newNetbsdUtmpxNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun setutxent() {
    newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxSetutxent()
}

public actual fun endutxent() {
    newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxEndutxent()
}

public actual fun getutxent(): MutPtr =
    MutPtr((newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxGetutxent() as String).toLong())

public actual fun getutxid(ut: ConstPtr): MutPtr =
    MutPtr((newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxGetutxid(ut.rawAddress.toString()) as String).toLong())

public actual fun getutxline(ut: ConstPtr): MutPtr =
    MutPtr((newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxGetutxline(ut.rawAddress.toString()) as String).toLong())

public actual fun pututxline(ut: ConstPtr): MutPtr =
    MutPtr((newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxPututxline(ut.rawAddress.toString()) as String).toLong())

public actual fun updwtmpx(file: ConstPtr, ut: ConstPtr): CInt =
    (newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxUpdwtmpx(file.rawAddress.toString(), ut.rawAddress.toString()) as Int).toCInt()

public actual fun getlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): MutPtr =
    MutPtr((newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxGetlastlogx(fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()) as String).toLong())

public actual fun updlastlogx(fname: ConstPtr, uid: UidT, ll: MutPtr): CInt =
    (newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxUpdlastlogx(fname.rawAddress.toString(), uid.toInt(), ll.rawAddress.toString()) as Int).toCInt()

public actual fun getutmp(ux: ConstPtr, u: MutPtr) {
    newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxGetutmp(ux.rawAddress.toString(), u.rawAddress.toString())
}

public actual fun getutmpx(u: ConstPtr, ux: MutPtr) {
    newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxGetutmpx(u.rawAddress.toString(), ux.rawAddress.toString())
}

public actual fun utmpxname(file: ConstPtr): CInt =
    (newNetbsdUtmpxNapiAddon.libcNewNetbsdUtmpxUtmpxname(file.rawAddress.toString()) as Int).toCInt()
