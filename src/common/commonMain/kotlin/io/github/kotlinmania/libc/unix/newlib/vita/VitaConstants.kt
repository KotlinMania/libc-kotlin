package io.github.kotlinmania.libc.unix.newlib.vita

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val AF_UNIX: CInt = 1.toCInt()

public val AF_INET6: CInt = 24.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val FIONBIO: CUlong = 1u.toCUlong()

public val POLLIN: CShort = 0x0001.toCShort()

public val POLLPRI: CShort = POLLIN

public val POLLOUT: CShort = 0x0004.toCShort()

public val POLLRDNORM: CShort = POLLIN

public val POLLRDBAND: CShort = POLLIN

public val POLLWRNORM: CShort = POLLOUT

public val POLLWRBAND: CShort = POLLOUT

public val POLLERR: CShort = 0x0008.toCShort()

public val POLLHUP: CShort = 0x0010.toCShort()

public val POLLNVAL: CShort = 0x0020.toCShort()

public val SOL_SOCKET: CInt = 0xffff.toCInt()

public val SO_NONBLOCK: CInt = 0x1100.toCInt()

public val MSG_OOB: CInt = 0x1.toCInt()

public val MSG_PEEK: CInt = 0x2.toCInt()

public val MSG_DONTROUTE: CInt = 0x4.toCInt()

public val MSG_EOR: CInt = 0x8.toCInt()

public val MSG_TRUNC: CInt = 0x10.toCInt()

public val MSG_CTRUNC: CInt = 0x20.toCInt()

public val MSG_WAITALL: CInt = 0x40.toCInt()

public val MSG_DONTWAIT: CInt = 0x80.toCInt()

public val MSG_BCAST: CInt = 0x100.toCInt()

public val MSG_MCAST: CInt = 0x200.toCInt()

public val UTIME_OMIT: CLong = -1.toCLong()

public val AT_FDCWD: CInt = -2.toCInt()

public val O_DIRECTORY: CInt = 0x200000.toCInt()

public val O_NOFOLLOW: CInt = 0x100000.toCInt()

public val AT_EACCESS: CInt = 1.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 2.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 4.toCInt()

public val AT_REMOVEDIR: CInt = 8.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGTRAP: CInt = 5.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGSYS: CInt = 12.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val EAI_BADFLAGS: CInt = -1.toCInt()

public val EAI_NONAME: CInt = -2.toCInt()

public val EAI_AGAIN: CInt = -3.toCInt()

public val EAI_FAIL: CInt = -4.toCInt()

public val EAI_NODATA: CInt = -5.toCInt()

public val EAI_FAMILY: CInt = -6.toCInt()

public val EAI_SOCKTYPE: CInt = -7.toCInt()

public val EAI_SERVICE: CInt = -8.toCInt()

public val EAI_ADDRFAMILY: CInt = -9.toCInt()

public val EAI_MEMORY: CInt = -10.toCInt()

public val EAI_SYSTEM: CInt = -11.toCInt()

public val EAI_OVERFLOW: CInt = -12.toCInt()

public val PTHREAD_STACK_MIN: SizeT = 32u.toUsize() * 1024u.toUsize()

public val IP_HDRINCL: CInt = 2.toCInt()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)
