@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.solaris

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val unixSolarishSolarisNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisFexecve(fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()) as Int).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisMincore(addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()) as Int).toCInt()

public actual fun doorCall(d: CInt, params: MutPtr): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisDoorCall(d.toInt(), params.rawAddress.toString()) as Int).toCInt()

public actual fun doorReturn(dataPtr: MutPtr, dataSize: SizeT, descPtr: MutPtr, numDesc: CUint): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisDoorReturn(dataPtr.rawAddress.toString(), dataSize.toLong().toString(), descPtr.rawAddress.toString(), numDesc.toInt()) as Int).toCInt()

public actual fun doorCreate(serverProcedure: CFnPtr, cookie: MutPtr, attributes: DoorAttrT): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisDoorCreate(serverProcedure.rawAddress.toString(), cookie.rawAddress.toString(), attributes.toInt()) as Int).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisFattach(fildes.toInt(), path.rawAddress.toString()) as Int).toCInt()

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisPthreadGetattrNp(thread.toInt(), attr.rawAddress.toString()) as Int).toCInt()

public actual fun euidaccess(path: ConstPtr, amode: CInt): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisEuidaccess(path.rawAddress.toString(), amode.toInt()) as Int).toCInt()

public actual fun openpty(amain: MutPtr, asubord: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisOpenpty(amain.rawAddress.toString(), asubord.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int).toCInt()

public actual fun forkpty(amain: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    (unixSolarishSolarisNapiAddon.libcUnixSolarishSolarisForkpty(amain.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()) as Int)
