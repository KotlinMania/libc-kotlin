package io.github.kotlinmania.libc.unix.newlib.espidf

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.toUsize

public val AF_UNIX: CInt = 1.toCInt()

public val AF_INET6: CInt = 10.toCInt()

public val FIONBIO: CUlong = 2147772030u.toCUlong()

public val POLLIN: CShort = 1.toCShort() shl 0

public val POLLRDNORM: CShort = 1.toCShort() shl 1

public val POLLRDBAND: CShort = 1.toCShort() shl 2

public val POLLPRI: CShort = POLLRDBAND

public val POLLOUT: CShort = 1.toCShort() shl 3

public val POLLWRNORM: CShort = POLLOUT

public val POLLWRBAND: CShort = 1.toCShort() shl 4

public val POLLERR: CShort = 1.toCShort() shl 5

public val POLLHUP: CShort = 1.toCShort() shl 6

public val SOL_SOCKET: CInt = 0xfff.toCInt()

public val MSG_OOB: CInt = 0x04.toCInt()

public val MSG_PEEK: CInt = 0x01.toCInt()

public val MSG_DONTWAIT: CInt = 0x08.toCInt()

public val MSG_DONTROUTE: CInt = 0x4.toCInt()

public val MSG_WAITALL: CInt = 0x02.toCInt()

public val MSG_MORE: CInt = 0x10.toCInt()

public val MSG_NOSIGNAL: CInt = 0x20.toCInt()

public val MSG_TRUNC: CInt = 0x04.toCInt()

public val MSG_CTRUNC: CInt = 0x08.toCInt()

public val MSG_EOR: CInt = 0x08.toCInt()

public val PTHREAD_STACK_MIN: SizeT = 768u.toUsize()

public val SIGABRT: CInt = 6.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val NSIG: SizeT = 32u.toUsize()
