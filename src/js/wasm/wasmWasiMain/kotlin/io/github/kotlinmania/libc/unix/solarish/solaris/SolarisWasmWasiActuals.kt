@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisFexecve")
private external fun wasiLibcUnixSolarishSolarisFexecve(p0: Int, p1: Int, p2: Int): Int

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasiLibcUnixSolarishSolarisFexecve(fd.toInt(), argv.rawAddress.toInt(), envp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisMincore")
private external fun wasiLibcUnixSolarishSolarisMincore(p0: Int, p1: Long, p2: Int): Int

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    wasiLibcUnixSolarishSolarisMincore(addr.rawAddress.toInt(), len.toLong(), vec.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisDoorCall")
private external fun wasiLibcUnixSolarishSolarisDoorCall(p0: Int, p1: Int): Int

public actual fun doorCall(d: CInt, params: MutPtr): CInt =
    wasiLibcUnixSolarishSolarisDoorCall(d.toInt(), params.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisDoorReturn")
private external fun wasiLibcUnixSolarishSolarisDoorReturn(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun doorReturn(dataPtr: MutPtr, dataSize: SizeT, descPtr: MutPtr, numDesc: CUint): CInt =
    wasiLibcUnixSolarishSolarisDoorReturn(dataPtr.rawAddress.toInt(), dataSize.toLong(), descPtr.rawAddress.toInt(), numDesc.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisDoorCreate")
private external fun wasiLibcUnixSolarishSolarisDoorCreate(p0: Int, p1: Int, p2: Int): Int

public actual fun doorCreate(serverProcedure: CFnPtr, cookie: MutPtr, attributes: DoorAttrT): CInt =
    wasiLibcUnixSolarishSolarisDoorCreate(serverProcedure.rawAddress.toInt(), cookie.rawAddress.toInt(), attributes.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisFattach")
private external fun wasiLibcUnixSolarishSolarisFattach(p0: Int, p1: Int): Int

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    wasiLibcUnixSolarishSolarisFattach(fildes.toInt(), path.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisPthreadGetattrNp")
private external fun wasiLibcUnixSolarishSolarisPthreadGetattrNp(p0: Int, p1: Int): Int

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    wasiLibcUnixSolarishSolarisPthreadGetattrNp(thread.toInt(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisEuidaccess")
private external fun wasiLibcUnixSolarishSolarisEuidaccess(p0: Int, p1: Int): Int

public actual fun euidaccess(path: ConstPtr, amode: CInt): CInt =
    wasiLibcUnixSolarishSolarisEuidaccess(path.rawAddress.toInt(), amode.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisOpenpty")
private external fun wasiLibcUnixSolarishSolarisOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amain: MutPtr, asubord: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixSolarishSolarisOpenpty(amain.rawAddress.toInt(), asubord.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixSolarishSolarisForkpty")
private external fun wasiLibcUnixSolarishSolarisForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amain: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixSolarishSolarisForkpty(amain.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())
