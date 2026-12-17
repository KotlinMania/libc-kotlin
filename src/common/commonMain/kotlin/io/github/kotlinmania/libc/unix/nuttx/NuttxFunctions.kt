package io.github.kotlinmania.libc.unix.nuttx

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public expect fun errno(): MutPtr

public expect fun bind(sockfd: Int, addr: ConstPtr, addrlen: SocklenT): Int

public expect fun ioctl(fd: Int, request: Int, vararg variadicArgs: Long): Int

public expect fun dirfd(dirp: MutPtr): Int

public expect fun recvfrom(sockfd: Int, buf: MutPtr, len: Usize, flags: Int, srcAddr: MutPtr, addrlen: MutPtr): Int

public expect fun pthreadCreate(thread: MutPtr, attr: ConstPtr, startRoutine: CFnPtr, arg: MutPtr): Int

public expect fun clockGettime(clockid: ClockidT, tp: MutPtr): Int

public expect fun futimens(fd: Int, times: ConstPtr): Int

public expect fun pthreadCondattrSetclock(attr: MutPtr, clockId: ClockidT): Int

public expect fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): Int

public expect fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: Usize): Int

public expect fun getrandom(buf: MutPtr, buflen: Usize, flags: UInt): Isize

public expect fun arc4random(): UInt

public expect fun arc4randomBuf(bytes: MutPtr, nbytes: Usize)
