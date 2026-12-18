@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.linuxlike.MS_I_VERSION
import io.github.kotlinmania.libc.unix.linuxlike.MS_MANDLOCK
import io.github.kotlinmania.libc.unix.linuxlike.MS_RDONLY
import io.github.kotlinmania.libc.unix.linuxlike.MS_SYNCHRONOUS
import io.github.kotlinmania.libc.unix.linuxlike.PTHREAD_PROCESS_PRIVATE
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.B19200
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.B38400
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.EOPNOTSUPP
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.aarch64.O_DIRECTORY
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MCL_ONFAULT: CInt = 0x0004.toCInt()

public val SIGEV_THREAD_ID: CInt = 4.toCInt()

public val AF_VSOCK: CInt = 40.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

// These are different than GNU!
public val LC_CTYPE: CInt = 0.toCInt()

public val LC_NUMERIC: CInt = 1.toCInt()

public val LC_TIME: CInt = 3.toCInt()

public val LC_COLLATE: CInt = 4.toCInt()

public val LC_MONETARY: CInt = 2.toCInt()

public val LC_MESSAGES: CInt = 5.toCInt()

public val LC_ALL: CInt = 6.toCInt()

// end different section
// MS_ flags for mount(2)
public val MS_RMT_MASK: CUlong = MS_RDONLY or MS_SYNCHRONOUS or MS_MANDLOCK or MS_I_VERSION

public val ENOTSUP: CInt = EOPNOTSUPP

public val IPV6_JOIN_GROUP: CInt = 20.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 21.toCInt()

// Different than Gnu.
public val FILENAME_MAX: CUint = 4095u.toCUint()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val ST_RELATIME: CUlong = 4096u.toCUlong()

public val SO_TIMESTAMP: CInt = 29.toCInt()

public val RLIM_INFINITY: RlimT = (0u.toCUlong()).inv()

public val PF_NFC: CInt = 39.toCInt()

public val AF_NFC: CInt = PF_NFC

public val BUFSIZ: CInt = 256.toCInt()

public val EDEADLK: CInt = 0x23.toCInt()

public val EDEADLOCK: CInt = EDEADLK

public val EXTA: CUint = B19200

public val EXTB: CUint = B38400

public val EXTPROC: TcflagT = 65536u.toCUint()

public val FOPEN_MAX: CInt = 16.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val F_RDLCK: CInt = 0.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val F_UNLCK: CInt = 2.toCInt()

public val F_WRLCK: CInt = 1.toCInt()

public val IPV6_MULTICAST_ALL: CInt = 29.toCInt()

public val IPV6_ROUTER_ALERT_ISOLATE: CInt = 30.toCInt()

public val MAP_HUGE_SHIFT: CInt = 26.toCInt()

public val MAP_HUGE_MASK: CInt = 0x3f.toCInt()

public val MSG_COPY: CInt = 16384.toCInt()

public val NI_MAXHOST: SocklenT = 1025u

public val O_TMPFILE: CInt = 4194304.toCInt() or O_DIRECTORY

public val PACKET_MR_UNICAST: CInt = 3.toCInt()

public val PF_VSOCK: CInt = 40.toCInt()

public val RTLD_NOLOAD: CInt = 0x00004.toCInt()

public val RUSAGE_THREAD: CInt = 1.toCInt()

public val SHM_EXEC: CInt = 32768.toCInt()

public val SOCK_DCCP: CInt = 6.toCInt()

public val SOCK_PACKET: CInt = 10.toCInt()

public val TCP_COOKIE_TRANSACTIONS: CInt = 15.toCInt()

public val UDP_GRO: CInt = 104.toCInt()

public val UDP_SEGMENT: CInt = 103.toCInt()

public val PTHREAD_RWLOCK_PREFER_READER_NP: CInt = 0.toCInt()

public val PTHREAD_RWLOCK_PREFER_WRITER_NP: CInt = 1.toCInt()

public val PTHREAD_RWLOCK_PREFER_WRITER_NONRECURSIVE_NP: CInt = 2.toCInt()

public val PTHREAD_RWLOCK_DEFAULT_NP: CInt = PTHREAD_RWLOCK_PREFER_WRITER_NP

public val PTHREAD_MUTEX_TIMED_NP: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE_NP: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK_NP: CInt = 2.toCInt()

public val PTHREAD_MUTEX_ADAPTIVE_NP: CInt = 3.toCInt()

public val LT_SPINLOCK_INIT: CInt = 0.toCInt()

public val LOCK_INITIALIZER: PthreadFastlock
    get() = PthreadFastlock(status = 0.toCLong(), spinlock = LT_SPINLOCK_INIT)

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(mReserved = 0.toCInt(), mCount = 0.toCInt(), mOwner = MutPtr(0L), mKind = PTHREAD_MUTEX_TIMED_NP, mLock = LOCK_INITIALIZER)

public val PTHREAD_COND_PADDING_SIZE: Usize = 48u.toUsize() - sizeOf<PthreadFastlock>(typeLayoutT = PthreadFastlock.typeLayout()) - sizeOf<PthreadDescr>(typeLayoutT = PrimitiveLayouts.MUT_PTR) - sizeOf<PthreadCondAlignT>(typeLayoutT = PrimitiveLayouts.C_LONG)

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(cLock = LOCK_INITIALIZER, cWaiting = MutPtr(0L), padding = UByteArray(PTHREAD_COND_PADDING_SIZE.toIndex()) { 0u.toUByte() }, align = 0.toCLong())

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(rwLock = LOCK_INITIALIZER, rwReaders = 0.toCInt(), rwWriter = MutPtr(0L), rwReadWaiting = MutPtr(0L), rwWriteWaiting = MutPtr(0L), rwKind = PTHREAD_RWLOCK_DEFAULT_NP, rwPshared = PTHREAD_PROCESS_PRIVATE)
