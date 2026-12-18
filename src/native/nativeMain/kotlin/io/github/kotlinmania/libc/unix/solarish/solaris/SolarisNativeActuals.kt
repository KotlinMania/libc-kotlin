@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.solarish.solaris

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.solarish.PthreadT
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisDoorCall
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisDoorCreate
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisDoorReturn
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisEuidaccess
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisFattach
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisFexecve
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisForkpty
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisMincore
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisOpenpty
import io.github.kotlinmania.libc.unix.solarish.solaris.cinterop.libcUnixSolarishSolarisPthreadGetattrNp
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    libcUnixSolarishSolarisFexecve(fd.toInt(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    libcUnixSolarishSolarisMincore(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), vec.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun doorCall(d: CInt, params: MutPtr): CInt =
    libcUnixSolarishSolarisDoorCall(d.toInt(), params.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun doorReturn(dataPtr: MutPtr, dataSize: SizeT, descPtr: MutPtr, numDesc: CUint): CInt =
    libcUnixSolarishSolarisDoorReturn(dataPtr.rawAddress.toCPointer<ByteVar>(), dataSize.toULong(), descPtr.rawAddress.toCPointer<ByteVar>(), numDesc.toUInt()).toCInt()

public actual fun doorCreate(serverProcedure: CFnPtr, cookie: MutPtr, attributes: DoorAttrT): CInt =
    libcUnixSolarishSolarisDoorCreate(serverProcedure.rawAddress.toCPointer<ByteVar>(), cookie.rawAddress.toCPointer<ByteVar>(), attributes.toUInt()).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    libcUnixSolarishSolarisFattach(fildes.toInt(), path.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    libcUnixSolarishSolarisPthreadGetattrNp(thread.toUInt(), attr.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun euidaccess(path: ConstPtr, amode: CInt): CInt =
    libcUnixSolarishSolarisEuidaccess(path.rawAddress.toCPointer<ByteVar>(), amode.toInt()).toCInt()

public actual fun openpty(amain: MutPtr, asubord: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    libcUnixSolarishSolarisOpenpty(amain.rawAddress.toCPointer<ByteVar>(), asubord.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun forkpty(amain: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    libcUnixSolarishSolarisForkpty(amain.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>(), termp.rawAddress.toCPointer<ByteVar>(), winp.rawAddress.toCPointer<ByteVar>())
