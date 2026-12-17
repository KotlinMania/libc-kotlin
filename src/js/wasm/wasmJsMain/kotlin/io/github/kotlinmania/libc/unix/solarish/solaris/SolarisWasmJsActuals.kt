@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.solarish.solaris

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixSolarishSolarisNapiAddon(): JsAny?

private val unixSolarishSolarisNapiAddon: JsAny? = loadUnixSolarishSolarisNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSolarisFexecve(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSolarisFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSolarisMincore(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSolarisMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSolarisDoorCall(p0, p1)")
private external fun wasmLibcUnixSolarishSolarisDoorCall(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishSolarisDoorReturn(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishSolarisDoorReturn(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixSolarishSolarisDoorCreate(p0, p1, p2)")
private external fun wasmLibcUnixSolarishSolarisDoorCreate(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSolarisFattach(p0, p1)")
private external fun wasmLibcUnixSolarishSolarisFattach(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSolarisPthreadGetattrNp(p0, p1)")
private external fun wasmLibcUnixSolarishSolarisPthreadGetattrNp(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixSolarishSolarisEuidaccess(p0, p1)")
private external fun wasmLibcUnixSolarishSolarisEuidaccess(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixSolarishSolarisOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixSolarishSolarisOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixSolarishSolarisForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixSolarishSolarisForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixSolarishSolarisFexecve(unixSolarishSolarisNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixSolarishSolarisMincore(unixSolarishSolarisNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun doorCall(d: CInt, params: MutPtr): CInt =
    wasmLibcUnixSolarishSolarisDoorCall(unixSolarishSolarisNapiAddon, d.toInt(), params.rawAddress.toString()).toCInt()

public actual fun doorReturn(dataPtr: MutPtr, dataSize: SizeT, descPtr: MutPtr, numDesc: CUint): CInt =
    wasmLibcUnixSolarishSolarisDoorReturn(unixSolarishSolarisNapiAddon, dataPtr.rawAddress.toString(), dataSize.toLong().toString(), descPtr.rawAddress.toString(), numDesc.toInt()).toCInt()

public actual fun doorCreate(serverProcedure: CFnPtr, cookie: MutPtr, attributes: DoorAttrT): CInt =
    wasmLibcUnixSolarishSolarisDoorCreate(unixSolarishSolarisNapiAddon, serverProcedure.rawAddress.toString(), cookie.rawAddress.toString(), attributes.toInt()).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    wasmLibcUnixSolarishSolarisFattach(unixSolarishSolarisNapiAddon, fildes.toInt(), path.rawAddress.toString()).toCInt()

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    wasmLibcUnixSolarishSolarisPthreadGetattrNp(unixSolarishSolarisNapiAddon, thread.toInt(), attr.rawAddress.toString()).toCInt()

public actual fun euidaccess(path: ConstPtr, amode: CInt): CInt =
    wasmLibcUnixSolarishSolarisEuidaccess(unixSolarishSolarisNapiAddon, path.rawAddress.toString(), amode.toInt()).toCInt()

public actual fun openpty(amain: MutPtr, asubord: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasmLibcUnixSolarishSolarisOpenpty(unixSolarishSolarisNapiAddon, amain.rawAddress.toString(), asubord.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun forkpty(amain: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasmLibcUnixSolarishSolarisForkpty(unixSolarishSolarisNapiAddon, amain.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())
