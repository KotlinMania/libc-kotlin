package io.github.kotlinmania.libc.unix.linuxlike.android.b32.x86

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.android.syscall
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.slice.asMutPtr

public fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt {
    // Arguments are passed as array of `long int`
    // (which is big enough on x86 for a pointer).
    val args = mutableListOf(fd.toLong(), addr.rawAddress, len.rawAddress, flg.toLong())
    return syscall(SYS_SOCKETCALL, SYS_ACCEPT41.toLong(), args.asMutPtr().rawAddress).toInt()
}
