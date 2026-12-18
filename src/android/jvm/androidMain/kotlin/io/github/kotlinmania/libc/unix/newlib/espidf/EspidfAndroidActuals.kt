@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib.espidf

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

private object UnixNewlibEspidfJniBridge {
    init {
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcUnixNewlibEspidfPthreadCreate(native: Long, attr: Long, f: Long, value: Long): Int

    @JvmStatic
    external fun libcUnixNewlibEspidfGetrandom(buf: Long, buflen: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNewlibEspidfGethostname(name: Long, namelen: Long)

    @JvmStatic
    external fun libcUnixNewlibEspidfSendmsg(s: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNewlibEspidfRecvmsg(s: Int, msg: Long, flags: Int): Long

    @JvmStatic
    external fun libcUnixNewlibEspidfEventfd(initval: Int, flags: Int): Int
}

public actual fun pthreadCreate(native: MutPtr, attr: ConstPtr, f: CFnPtr, value: MutPtr): CInt =
    UnixNewlibEspidfJniBridge.libcUnixNewlibEspidfPthreadCreate(native.rawAddress, attr.rawAddress, f.rawAddress, value.rawAddress).toCInt()

public actual fun getrandom(buf: MutPtr, buflen: SizeT, flags: CUint): SsizeT =
    UnixNewlibEspidfJniBridge.libcUnixNewlibEspidfGetrandom(buf.rawAddress, buflen.toLong(), flags.toInt()).toIsize()

public actual fun gethostname(name: MutPtr, namelen: SsizeT) {
    UnixNewlibEspidfJniBridge.libcUnixNewlibEspidfGethostname(name.rawAddress, namelen.toLong())
}

public actual fun sendmsg(s: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    UnixNewlibEspidfJniBridge.libcUnixNewlibEspidfSendmsg(s.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun recvmsg(s: CInt, msg: MutPtr, flags: CInt): SsizeT =
    UnixNewlibEspidfJniBridge.libcUnixNewlibEspidfRecvmsg(s.toInt(), msg.rawAddress, flags.toInt()).toIsize()

public actual fun eventfd(initval: CUint, flags: CInt): CInt =
    UnixNewlibEspidfJniBridge.libcUnixNewlibEspidfEventfd(initval.toInt(), flags.toInt()).toCInt()
