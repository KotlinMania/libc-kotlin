package io.github.kotlinmania.libc.unix.linuxlike.android.b32.x86

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.android.syscall
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.asMutPtr

public fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt {
    // Arguments are passed as array of `long int`
    // (which is big enough on x86 for a pointer).
    val args = mutableListOf(fd.toInt().toCLong(), addr.rawAddress.toCLong(), len.rawAddress.toCLong(), flg.toInt().toCLong())
    return run {
        val subSlice2 = args.asMutPtr()
        try {
            syscall(SYS_SOCKETCALL, SYS_ACCEPT41.toLong(), subSlice2.rawAddress)
        } finally {
            for (subIdx2 in args.indices) args[subIdx2] = PrimitiveLayouts.C_LONG.readNative(subSlice2.rawAddress + subIdx2 * PrimitiveLayouts.C_LONG.strideBytes)
        }
    }.toCInt()
}
