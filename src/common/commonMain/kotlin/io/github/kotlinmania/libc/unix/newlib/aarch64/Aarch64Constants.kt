package io.github.kotlinmania.libc.unix.newlib.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong

public val AF_INET6: CInt = 23.toCInt()

public val FIONBIO: CUlong = 1u.toCUlong()

public val POLLIN: CShort = 0x1.toCShort()

public val POLLPRI: CShort = 0x2.toCShort()

public val POLLOUT: CShort = 0x4.toCShort()

public val POLLERR: CShort = 0x8.toCShort()

public val POLLHUP: CShort = 0x10.toCShort()

public val POLLNVAL: CShort = 0x20.toCShort()

public val SOL_SOCKET: CInt = 65535.toCInt()

public val MSG_OOB: CInt = 1.toCInt()

public val MSG_PEEK: CInt = 2.toCInt()

public val MSG_DONTWAIT: CInt = 4.toCInt()

public val MSG_DONTROUTE: CInt = 0.toCInt()

public val MSG_WAITALL: CInt = 0.toCInt()

public val MSG_MORE: CInt = 0.toCInt()

public val MSG_NOSIGNAL: CInt = 0.toCInt()
