@file:OptIn(ExperimentalUnsignedTypes::class)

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

private object UnixSolarishSolarisJniBridge {
    init {
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcUnixSolarishSolarisFexecve(fd: Int, argv: Long, envp: Long): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisMincore(addr: Long, len: Long, vec: Long): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisDoorCall(d: Int, params: Long): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisDoorReturn(dataPtr: Long, dataSize: Long, descPtr: Long, numDesc: Int): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisDoorCreate(serverProcedure: Long, cookie: Long, attributes: Int): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisFattach(fildes: Int, path: Long): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisPthreadGetattrNp(thread: Int, attr: Long): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisEuidaccess(path: Long, amode: Int): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisOpenpty(amain: Long, asubord: Long, name: Long, termp: Long, winp: Long): Int

    @JvmStatic
    external fun libcUnixSolarishSolarisForkpty(amain: Long, name: Long, termp: Long, winp: Long): Int
}

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisFexecve(fd.toInt(), argv.rawAddress, envp.rawAddress).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisMincore(addr.rawAddress, len.toLong(), vec.rawAddress).toCInt()

public actual fun doorCall(d: CInt, params: MutPtr): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisDoorCall(d.toInt(), params.rawAddress).toCInt()

public actual fun doorReturn(dataPtr: MutPtr, dataSize: SizeT, descPtr: MutPtr, numDesc: CUint): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisDoorReturn(dataPtr.rawAddress, dataSize.toLong(), descPtr.rawAddress, numDesc.toInt()).toCInt()

public actual fun doorCreate(serverProcedure: CFnPtr, cookie: MutPtr, attributes: DoorAttrT): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisDoorCreate(serverProcedure.rawAddress, cookie.rawAddress, attributes.toInt()).toCInt()

public actual fun fattach(fildes: CInt, path: ConstPtr): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisFattach(fildes.toInt(), path.rawAddress).toCInt()

public actual fun pthreadGetattrNp(thread: PthreadT, attr: MutPtr): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisPthreadGetattrNp(thread.toInt(), attr.rawAddress).toCInt()

public actual fun euidaccess(path: ConstPtr, amode: CInt): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisEuidaccess(path.rawAddress, amode.toInt()).toCInt()

public actual fun openpty(amain: MutPtr, asubord: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisOpenpty(amain.rawAddress, asubord.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress).toCInt()

public actual fun forkpty(amain: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    UnixSolarishSolarisJniBridge.libcUnixSolarishSolarisForkpty(amain.rawAddress, name.rawAddress, termp.rawAddress, winp.rawAddress)
