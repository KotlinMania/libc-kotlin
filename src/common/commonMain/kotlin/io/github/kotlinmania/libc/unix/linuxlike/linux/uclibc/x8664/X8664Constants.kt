package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.toUsize

// constants
public val ENAMETOOLONG: CInt = 36.toCInt()

// File name too long
public val ENOTEMPTY: CInt = 39.toCInt()

// Directory not empty
public val ELOOP: CInt = 40.toCInt()

// Too many symbolic links encountered
public val EADDRINUSE: CInt = 98.toCInt()

// Address already in use
public val EADDRNOTAVAIL: CInt = 99.toCInt()

// Cannot assign requested address
public val ENETDOWN: CInt = 100.toCInt()

// Network is down
public val ENETUNREACH: CInt = 101.toCInt()

// Network is unreachable
public val ECONNABORTED: CInt = 103.toCInt()

// Software caused connection abort
public val ECONNREFUSED: CInt = 111.toCInt()

// Connection refused
public val ECONNRESET: CInt = 104.toCInt()

// Connection reset by peer
public val EDEADLK: CInt = 35.toCInt()

// Resource deadlock would occur
public val ENOSYS: CInt = 38.toCInt()

// Function not implemented
public val ENOTCONN: CInt = 107.toCInt()

// Transport endpoint is not connected
public val ETIMEDOUT: CInt = 110.toCInt()

// connection timed out
public val ESTALE: CInt = 116.toCInt()

// Stale file handle
public val EHOSTUNREACH: CInt = 113.toCInt()

// No route to host
public val EDQUOT: CInt = 122.toCInt()

// Quota exceeded
public val EOPNOTSUPP: CInt = 0x5f.toCInt()

public val ENODATA: CInt = 0x3d.toCInt()

public val O_APPEND: CInt = 1024.toCInt()

public val O_ACCMODE: CInt = 3.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

public val O_CREAT: CInt = 100.toCInt()

public val O_DIRECTORY: CInt = 65536.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_NONBLOCK: CInt = 2048.toCInt()

public val O_TRUNC: CInt = 512.toCInt()

public val NCCS: Usize = 32u.toUsize()

public val SIG_SETMASK: CInt = 2.toCInt()

// Set the set of blocked signals
public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SOCK_DGRAM: CInt = 2.toCInt()

// connectionless, unreliable datagrams
public val SOCK_STREAM: CInt = 1.toCInt()

// …/common/bits/socketType.h
public val SIZEOF_PTHREAD_COND_T: Usize = 48u.toUsize()

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

public val PTHREAD_STACK_MIN: Usize = 16384u.toUsize()
