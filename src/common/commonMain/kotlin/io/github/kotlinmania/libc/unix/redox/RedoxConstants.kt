@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.redox

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val PTHREAD_ATTR_SIZE: Usize = 32u.toUsize()

public val PTHREAD_RWLOCKATTR_SIZE: Usize = 1u.toUsize()

public val PTHREAD_RWLOCK_SIZE: Usize = 4u.toUsize()

public val PTHREAD_BARRIER_SIZE: Usize = 24u.toUsize()

public val PTHREAD_BARRIERATTR_SIZE: Usize = 4u.toUsize()

public val PTHREAD_CONDATTR_SIZE: Usize = 8u.toUsize()

public val PTHREAD_COND_SIZE: Usize = 8u.toUsize()

public val PTHREAD_MUTEX_SIZE: Usize = 12u.toUsize()

public val PTHREAD_MUTEXATTR_SIZE: Usize = 20u.toUsize()

public val PTHREAD_ONCE_SIZE: Usize = 4u.toUsize()

public val PTHREAD_SPINLOCK_SIZE: Usize = 4u.toUsize()

public val UTSLENGTH: Usize = 65u.toUsize()

// intentionally not public, only used for fdSet
public val ULONG_SIZE: Usize = 64u.toUsize()

// limits.h
public val PATH_MAX: CInt = 4096.toCInt()

// fcntl.h
public val F_GETLK: CInt = 5.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val F_LOCK: CInt = 1.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val AT_FDCWD: CInt = -100.toCInt()

// )
// dlfcn.h
public val RTLD_LAZY: CInt = 0x0001.toCInt()

public val RTLD_NOW: CInt = 0x0002.toCInt()

public val RTLD_GLOBAL: CInt = 0x0100.toCInt()

public val RTLD_LOCAL: CInt = 0x0000.toCInt()

// errno.h
public val EPERM: CInt = 1.toCInt()

// Operation not permitted
public val ENOENT: CInt = 2.toCInt()

// No such file or directory
public val ESRCH: CInt = 3.toCInt()

// No such process
public val EINTR: CInt = 4.toCInt()

// Interrupted system call
public val EIO: CInt = 5.toCInt()

// I/O error
public val ENXIO: CInt = 6.toCInt()

// No such device or address
public val E2BIG: CInt = 7.toCInt()

// Argument list too long
public val ENOEXEC: CInt = 8.toCInt()

// Exec format error
public val EBADF: CInt = 9.toCInt()

// Bad file number
public val ECHILD: CInt = 10.toCInt()

// No child processes
public val EAGAIN: CInt = 11.toCInt()

// Try again
public val ENOMEM: CInt = 12.toCInt()

// Out of memory
public val EACCES: CInt = 13.toCInt()

// Permission denied
public val EFAULT: CInt = 14.toCInt()

// Bad address
public val ENOTBLK: CInt = 15.toCInt()

// Block device required
public val EBUSY: CInt = 16.toCInt()

// Device or resource busy
public val EEXIST: CInt = 17.toCInt()

// File exists
public val EXDEV: CInt = 18.toCInt()

// Cross-device link
public val ENODEV: CInt = 19.toCInt()

// No such device
public val ENOTDIR: CInt = 20.toCInt()

// Not a directory
public val EISDIR: CInt = 21.toCInt()

// Is a directory
public val EINVAL: CInt = 22.toCInt()

// Invalid argument
public val ENFILE: CInt = 23.toCInt()

// File table overflow
public val EMFILE: CInt = 24.toCInt()

// Too many open files
public val ENOTTY: CInt = 25.toCInt()

// Not a typewriter
public val ETXTBSY: CInt = 26.toCInt()

// Text file busy
public val EFBIG: CInt = 27.toCInt()

// File too large
public val ENOSPC: CInt = 28.toCInt()

// No space left on device
public val ESPIPE: CInt = 29.toCInt()

// Illegal seek
public val EROFS: CInt = 30.toCInt()

// Read-only file system
public val EMLINK: CInt = 31.toCInt()

// Too many links
public val EPIPE: CInt = 32.toCInt()

// Broken pipe
public val EDOM: CInt = 33.toCInt()

// Math argument out of domain of func
public val ERANGE: CInt = 34.toCInt()

// Math result not representable
public val EDEADLK: CInt = 35.toCInt()

// Resource deadlock would occur
public val ENAMETOOLONG: CInt = 36.toCInt()

// File name too long
public val ENOLCK: CInt = 37.toCInt()

// No record locks available
public val ENOSYS: CInt = 38.toCInt()

// Function not implemented
public val ENOTEMPTY: CInt = 39.toCInt()

// Directory not empty
public val ELOOP: CInt = 40.toCInt()

// Too many symbolic links encountered
public val EWOULDBLOCK: CInt = 41.toCInt()

// Operation would block
public val ENOMSG: CInt = 42.toCInt()

// No message of desired type
public val EIDRM: CInt = 43.toCInt()

// Identifier removed
public val ECHRNG: CInt = 44.toCInt()

// Channel number out of range
public val EL2NSYNC: CInt = 45.toCInt()

// Level 2 not synchronized
public val EL3HLT: CInt = 46.toCInt()

// Level 3 halted
public val EL3RST: CInt = 47.toCInt()

// Level 3 reset
public val ELNRNG: CInt = 48.toCInt()

// Link number out of range
public val EUNATCH: CInt = 49.toCInt()

// Protocol driver not attached
public val ENOCSI: CInt = 50.toCInt()

// No CSI structure available
public val EL2HLT: CInt = 51.toCInt()

// Level 2 halted
public val EBADE: CInt = 52.toCInt()

// Invalid exchange
public val EBADR: CInt = 53.toCInt()

// Invalid request descriptor
public val EXFULL: CInt = 54.toCInt()

// Exchange full
public val ENOANO: CInt = 55.toCInt()

// No anode
public val EBADRQC: CInt = 56.toCInt()

// Invalid request code
public val EBADSLT: CInt = 57.toCInt()

// Invalid slot
public val EDEADLOCK: CInt = 58.toCInt()

// Resource deadlock would occur
public val EBFONT: CInt = 59.toCInt()

// Bad font file format
public val ENOSTR: CInt = 60.toCInt()

// Device not a stream
public val ENODATA: CInt = 61.toCInt()

// No data available
public val ETIME: CInt = 62.toCInt()

// Timer expired
public val ENOSR: CInt = 63.toCInt()

// Out of streams resources
public val ENONET: CInt = 64.toCInt()

// Machine is not on the network
public val ENOPKG: CInt = 65.toCInt()

// Package not installed
public val EREMOTE: CInt = 66.toCInt()

// Object is remote
public val ENOLINK: CInt = 67.toCInt()

// Link has been severed
public val EADV: CInt = 68.toCInt()

// Advertise error
public val ESRMNT: CInt = 69.toCInt()

// Srmount error
public val ECOMM: CInt = 70.toCInt()

// Communication error on send
public val EPROTO: CInt = 71.toCInt()

// Protocol error
public val EMULTIHOP: CInt = 72.toCInt()

// Multihop attempted
public val EDOTDOT: CInt = 73.toCInt()

// RFS specific error
public val EBADMSG: CInt = 74.toCInt()

// Not a data message
public val EOVERFLOW: CInt = 75.toCInt()

// Value too large for defined data type
public val ENOTUNIQ: CInt = 76.toCInt()

// Name not unique on network
public val EBADFD: CInt = 77.toCInt()

// File descriptor in bad state
public val EREMCHG: CInt = 78.toCInt()

// Remote address changed
public val ELIBACC: CInt = 79.toCInt()

// Can not access a needed shared library
public val ELIBBAD: CInt = 80.toCInt()

// Accessing a corrupted shared library
public val ELIBSCN: CInt = 81.toCInt()

// .lib section in a.out corrupted
// Attempting to link in too many shared libraries
public val ELIBMAX: CInt = 82.toCInt()

public val ELIBEXEC: CInt = 83.toCInt()

// Cannot exec a shared library directly
public val EILSEQ: CInt = 84.toCInt()

// Illegal byte sequence
// Interrupted system call should be restarted
public val ERESTART: CInt = 85.toCInt()

public val ESTRPIPE: CInt = 86.toCInt()

// Streams pipe error
public val EUSERS: CInt = 87.toCInt()

// Too many users
public val ENOTSOCK: CInt = 88.toCInt()

// Socket operation on non-socket
public val EDESTADDRREQ: CInt = 89.toCInt()

// Destination address required
public val EMSGSIZE: CInt = 90.toCInt()

// Message too long
public val EPROTOTYPE: CInt = 91.toCInt()

// Protocol wrong type for socket
public val ENOPROTOOPT: CInt = 92.toCInt()

// Protocol not available
public val EPROTONOSUPPORT: CInt = 93.toCInt()

// Protocol not supported
public val ESOCKTNOSUPPORT: CInt = 94.toCInt()

// Socket type not supported
// Operation not supported on transport endpoint
public val EOPNOTSUPP: CInt = 95.toCInt()

public val ENOTSUP: CInt = EOPNOTSUPP

public val EPFNOSUPPORT: CInt = 96.toCInt()

// Protocol family not supported
// Address family not supported by protocol
public val EAFNOSUPPORT: CInt = 97.toCInt()

public val EADDRINUSE: CInt = 98.toCInt()

// Address already in use
public val EADDRNOTAVAIL: CInt = 99.toCInt()

// Cannot assign requested address
public val ENETDOWN: CInt = 100.toCInt()

// Network is down
public val ENETUNREACH: CInt = 101.toCInt()

// Network is unreachable
// Network dropped connection because of reset
public val ENETRESET: CInt = 102.toCInt()

public val ECONNABORTED: CInt = 103.toCInt()

// Software caused connection abort
public val ECONNRESET: CInt = 104.toCInt()

// Connection reset by peer
public val ENOBUFS: CInt = 105.toCInt()

// No buffer space available
public val EISCONN: CInt = 106.toCInt()

// Transport endpoint is already connected
public val ENOTCONN: CInt = 107.toCInt()

// Transport endpoint is not connected
// Cannot send after transport endpoint shutdown
public val ESHUTDOWN: CInt = 108.toCInt()

public val ETOOMANYREFS: CInt = 109.toCInt()

// Too many references: cannot splice
public val ETIMEDOUT: CInt = 110.toCInt()

// Connection timed out
public val ECONNREFUSED: CInt = 111.toCInt()

// Connection refused
public val EHOSTDOWN: CInt = 112.toCInt()

// Host is down
public val EHOSTUNREACH: CInt = 113.toCInt()

// No route to host
public val EALREADY: CInt = 114.toCInt()

// Operation already in progress
public val EINPROGRESS: CInt = 115.toCInt()

// Operation now in progress
public val ESTALE: CInt = 116.toCInt()

// Stale NFS file handle
public val EUCLEAN: CInt = 117.toCInt()

// Structure needs cleaning
public val ENOTNAM: CInt = 118.toCInt()

// Not a XENIX named type file
public val ENAVAIL: CInt = 119.toCInt()

// No XENIX semaphores available
public val EISNAM: CInt = 120.toCInt()

// Is a named type file
public val EREMOTEIO: CInt = 121.toCInt()

// Remote I/O error
public val EDQUOT: CInt = 122.toCInt()

// Quota exceeded
public val ENOMEDIUM: CInt = 123.toCInt()

// No medium found
public val EMEDIUMTYPE: CInt = 124.toCInt()

// Wrong medium type
public val ECANCELED: CInt = 125.toCInt()

// Operation Canceled
public val ENOKEY: CInt = 126.toCInt()

// Required key not available
public val EKEYEXPIRED: CInt = 127.toCInt()

// Key has expired
public val EKEYREVOKED: CInt = 128.toCInt()

// Key has been revoked
public val EKEYREJECTED: CInt = 129.toCInt()

// Key was rejected by service
public val EOWNERDEAD: CInt = 130.toCInt()

// Owner died
public val ENOTRECOVERABLE: CInt = 131.toCInt()

// State not recoverable
// fcntl.h
public val F_DUPFD: CInt = 0.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

// Note(redox): relibc (
public val F_DUPFD_CLOEXEC: CInt = F_DUPFD

// )
public val FD_CLOEXEC: CInt = 0x01000000.toCInt()

public val O_RDONLY: CInt = 0x00010000.toCInt()

public val O_WRONLY: CInt = 0x00020000.toCInt()

public val O_RDWR: CInt = 0x00030000.toCInt()

public val O_ACCMODE: CInt = 0x00030000.toCInt()

public val O_NONBLOCK: CInt = 0x00040000.toCInt()

public val O_NDELAY: CInt = O_NONBLOCK

public val O_APPEND: CInt = 0x00080000.toCInt()

public val O_SHLOCK: CInt = 0x00100000.toCInt()

public val O_EXLOCK: CInt = 0x00200000.toCInt()

public val O_ASYNC: CInt = 0x00400000.toCInt()

public val O_FSYNC: CInt = 0x00800000.toCInt()

public val O_CLOEXEC: CInt = 0x01000000.toCInt()

public val O_CREAT: CInt = 0x02000000.toCInt()

public val O_TRUNC: CInt = 0x04000000.toCInt()

public val O_EXCL: CInt = 0x08000000.toCInt()

public val O_DIRECTORY: CInt = 0x10000000.toCInt()

public val O_PATH: CInt = 0x20000000.toCInt()

public val O_SYMLINK: CInt = 0x40000000.toCInt()

// Negative to allow it to be used as int
// Note(redox): Fix negative values missing from includes
public val O_NOFOLLOW: CInt = -0x80000000L.toCInt()

public val O_NOCTTY: CInt = 0x00000200.toCInt()

// locale.h
public val LC_ALL: CInt = 0.toCInt()

public val LC_COLLATE: CInt = 1.toCInt()

public val LC_CTYPE: CInt = 2.toCInt()

public val LC_MESSAGES: CInt = 3.toCInt()

public val LC_MONETARY: CInt = 4.toCInt()

public val LC_NUMERIC: CInt = 5.toCInt()

public val LC_TIME: CInt = 6.toCInt()

// netdb.h
public val AI_PASSIVE: CInt = 0x0001.toCInt()

public val AI_CANONNAME: CInt = 0x0002.toCInt()

public val AI_NUMERICHOST: CInt = 0x0004.toCInt()

public val AI_V4MAPPED: CInt = 0x0008.toCInt()

public val AI_ALL: CInt = 0x0010.toCInt()

public val AI_ADDRCONFIG: CInt = 0x0020.toCInt()

public val AI_NUMERICSERV: CInt = 0x0400.toCInt()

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

public val NI_MAXHOST: CInt = 1025.toCInt()

public val NI_MAXSERV: CInt = 32.toCInt()

public val NI_NUMERICHOST: CInt = 0x0001.toCInt()

public val NI_NUMERICSERV: CInt = 0x0002.toCInt()

public val NI_NOFQDN: CInt = 0x0004.toCInt()

public val NI_NAMEREQD: CInt = 0x0008.toCInt()

public val NI_DGRAM: CInt = 0x0010.toCInt()

// netinet/in.h
// Note(redox): relibc (
public val IP_TTL: CInt = 2.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 16.toCInt()

public val IPV6_MULTICAST_IF: CInt = 17.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 18.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 19.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 20.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 21.toCInt()

public val IPV6_V6ONLY: CInt = 26.toCInt()

public val IP_MULTICAST_IF: CInt = 32.toCInt()

public val IP_MULTICAST_TTL: CInt = 33.toCInt()

public val IP_MULTICAST_LOOP: CInt = 34.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 35.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 36.toCInt()

public val IP_TOS: CInt = 1.toCInt()

public val IP_RECVTOS: CInt = 2.toCInt()

public val IPPROTO_IGMP: CInt = 2.toCInt()

public val IPPROTO_PUP: CInt = 12.toCInt()

public val IPPROTO_IDP: CInt = 22.toCInt()

public val IPPROTO_RAW: CInt = 255.toCInt()

public val IPPROTO_MAX: CInt = 255.toCInt()

// )
// netinet/tcp.h
public val TCP_NODELAY: CInt = 1.toCInt()

// Note(redox): relibc (
public val TCP_KEEPIDLE: CInt = 1.toCInt()

// )
// poll.h
public val POLLIN: CShort = 0x001.toCShort()

public val POLLPRI: CShort = 0x002.toCShort()

public val POLLOUT: CShort = 0x004.toCShort()

public val POLLERR: CShort = 0x008.toCShort()

public val POLLHUP: CShort = 0x010.toCShort()

public val POLLNVAL: CShort = 0x020.toCShort()

public val POLLRDNORM: CShort = 0x040.toCShort()

public val POLLRDBAND: CShort = 0x080.toCShort()

public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

// pthread.h
public val PTHREAD_MUTEX_DEFAULT: CInt = 0.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 1.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 2.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 3.toCInt()

public val PTHREAD_MUTEX_ROBUST: CInt = 0.toCInt()

public val PTHREAD_MUTEX_STALLED: CInt = 1.toCInt()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(bytes = UByteArray(PTHREAD_MUTEX_SIZE.toIndex()) { 0u.toUByte() }, fieldLayout = PrimitiveArrayLayouts.uByteArray(PTHREAD_MUTEX_SIZE.toIndex()))

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(bytes = UByteArray(PTHREAD_COND_SIZE.toIndex()) { 0u.toUByte() }, fieldLayout = PrimitiveArrayLayouts.uByteArray(PTHREAD_COND_SIZE.toIndex()))

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(bytes = UByteArray(PTHREAD_RWLOCK_SIZE.toIndex()) { 0u.toUByte() }, fieldLayout = PrimitiveArrayLayouts.uByteArray(PTHREAD_RWLOCK_SIZE.toIndex()))

public val PTHREAD_STACK_MIN: SizeT = 4096u.toUsize()

// signal.h
public val SIG_BLOCK: CInt = 0.toCInt()

public val SIG_UNBLOCK: CInt = 1.toCInt()

public val SIG_SETMASK: CInt = 2.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGTRAP: CInt = 5.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIGSYS: CInt = 31.toCInt()

public val NSIG: CInt = 32.toCInt()

public val SA_NOCLDWAIT: CUlong = 0x00000002u.toCUlong()

public val SA_RESTORER: CUlong = 0x00000004u.toCUlong()

// Note(redox): remove after relibc removes it
public val SA_SIGINFO: CUlong = 0x02000000u.toCUlong()

public val SA_ONSTACK: CUlong = 0x04000000u.toCUlong()

public val SA_RESTART: CUlong = 0x08000000u.toCUlong()

public val SA_NODEFER: CUlong = 0x10000000u.toCUlong()

public val SA_RESETHAND: CUlong = 0x20000000u.toCUlong()

public val SA_NOCLDSTOP: CUlong = 0x40000000u.toCUlong()

// sys/file.h
public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

// sys/epoll.h
public val EPOLL_CLOEXEC: CInt = 0x01000000.toCInt()

public val EPOLL_CTL_ADD: CInt = 1.toCInt()

public val EPOLL_CTL_DEL: CInt = 2.toCInt()

public val EPOLL_CTL_MOD: CInt = 3.toCInt()

public val EPOLLIN: CInt = 0x001.toCInt()

public val EPOLLPRI: CInt = 0x002.toCInt()

public val EPOLLOUT: CInt = 0x004.toCInt()

public val EPOLLERR: CInt = 0x008.toCInt()

public val EPOLLHUP: CInt = 0x010.toCInt()

public val EPOLLNVAL: CInt = 0x020.toCInt()

public val EPOLLRDNORM: CInt = 0x040.toCInt()

public val EPOLLRDBAND: CInt = 0x080.toCInt()

public val EPOLLWRNORM: CInt = 0x100.toCInt()

public val EPOLLWRBAND: CInt = 0x200.toCInt()

public val EPOLLMSG: CInt = 0x400.toCInt()

public val EPOLLRDHUP: CInt = 0x2000.toCInt()

public val EPOLLEXCLUSIVE: CInt = 1.toCInt() shl 28

public val EPOLLWAKEUP: CInt = 1.toCInt() shl 29

public val EPOLLONESHOT: CInt = 1.toCInt() shl 30

public val EPOLLET: CInt = 1.toCInt() shl 31

// sys/stat.h
public val S_IFMT: CInt = 61440.toCInt()

public val S_IFDIR: CInt = 16384.toCInt()

public val S_IFCHR: CInt = 8192.toCInt()

public val S_IFBLK: CInt = 24576.toCInt()

public val S_IFREG: CInt = 32768.toCInt()

public val S_IFIFO: CInt = 4096.toCInt()

public val S_IFLNK: CInt = 40960.toCInt()

public val S_IFSOCK: CInt = 49152.toCInt()

public val S_IRWXU: CInt = 448.toCInt()

public val S_IRUSR: CInt = 256.toCInt()

public val S_IWUSR: CInt = 128.toCInt()

public val S_IXUSR: CInt = 64.toCInt()

public val S_IRWXG: CInt = 56.toCInt()

public val S_IRGRP: CInt = 32.toCInt()

public val S_IWGRP: CInt = 16.toCInt()

public val S_IXGRP: CInt = 8.toCInt()

public val S_IRWXO: CInt = 7.toCInt()

public val S_IROTH: CInt = 4.toCInt()

public val S_IWOTH: CInt = 2.toCInt()

public val S_IXOTH: CInt = 1.toCInt()

// stdlib.h
public val EXIT_SUCCESS: CInt = 0.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

// sys/ioctl.h
// Note(redox): relibc (
public val FIONREAD: CUlong = 0x541Bu.toCUlong()

public val FIONBIO: CUlong = 0x5421u.toCUlong()

public val FIOCLEX: CUlong = 0x5451u.toCUlong()

// )
public val TCGETS: CUlong = 0x5401u.toCUlong()

public val TCSETS: CUlong = 0x5402u.toCUlong()

public val TCFLSH: CUlong = 0x540Bu.toCUlong()

public val TIOCSCTTY: CUlong = 0x540Eu.toCUlong()

public val TIOCGPGRP: CUlong = 0x540Fu.toCUlong()

public val TIOCSPGRP: CUlong = 0x5410u.toCUlong()

public val TIOCGWINSZ: CUlong = 0x5413u.toCUlong()

public val TIOCSWINSZ: CUlong = 0x5414u.toCUlong()

// sys/mman.h
public val PROT_NONE: CInt = 0x0000.toCInt()

public val PROT_READ: CInt = 0x0004.toCInt()

public val PROT_WRITE: CInt = 0x0002.toCInt()

public val PROT_EXEC: CInt = 0x0001.toCInt()

public val MADV_NORMAL: CInt = 0.toCInt()

public val MADV_RANDOM: CInt = 1.toCInt()

public val MADV_SEQUENTIAL: CInt = 2.toCInt()

public val MADV_WILLNEED: CInt = 3.toCInt()

public val MADV_DONTNEED: CInt = 4.toCInt()

public val MAP_SHARED: CInt = 0x0001.toCInt()

public val MAP_PRIVATE: CInt = 0x0002.toCInt()

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val MAP_FIXED: CInt = 0x0004.toCInt()

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

public val MS_ASYNC: CInt = 0x0001.toCInt()

public val MS_INVALIDATE: CInt = 0x0002.toCInt()

public val MS_SYNC: CInt = 0x0004.toCInt()

// sys/resource.h
public val RLIM_INFINITY: RlimT = (0u.toCUlonglong()).inv()

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY

public val RLIMIT_CPU: CInt = 0.toCInt()

public val RLIMIT_FSIZE: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_STACK: CInt = 3.toCInt()

public val RLIMIT_CORE: CInt = 4.toCInt()

public val RLIMIT_RSS: CInt = 5.toCInt()

public val RLIMIT_NPROC: CInt = 6.toCInt()

public val RLIMIT_NOFILE: CInt = 7.toCInt()

public val RLIMIT_MEMLOCK: CInt = 8.toCInt()

public val RLIMIT_AS: CInt = 9.toCInt()

public val RLIMIT_LOCKS: CInt = 10.toCInt()

public val RLIMIT_SIGPENDING: CInt = 11.toCInt()

public val RLIMIT_MSGQUEUE: CInt = 12.toCInt()

public val RLIMIT_NICE: CInt = 13.toCInt()

public val RLIMIT_RTPRIO: CInt = 14.toCInt()

public val RLIMIT_NLIMITS: CInt = 15.toCInt()

public val RUSAGE_SELF: CInt = 0.toCInt()

public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val RUSAGE_BOTH: CInt = -2.toCInt()

public val RUSAGE_THREAD: CInt = 1.toCInt()

// sys/select.h
public val FD_SETSIZE: Usize = 1024u.toUsize()

// sys/socket.h
public val AF_INET: CInt = 2.toCInt()

public val AF_INET6: CInt = 10.toCInt()

public val AF_UNIX: CInt = 1.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val PF_INET: CInt = 2.toCInt()

public val PF_INET6: CInt = 10.toCInt()

public val PF_UNIX: CInt = 1.toCInt()

public val PF_UNSPEC: CInt = 0.toCInt()

public val MSG_CTRUNC: CInt = 8.toCInt()

public val MSG_DONTROUTE: CInt = 4.toCInt()

public val MSG_EOR: CInt = 128.toCInt()

public val MSG_OOB: CInt = 1.toCInt()

public val MSG_PEEK: CInt = 2.toCInt()

public val MSG_TRUNC: CInt = 32.toCInt()

public val MSG_DONTWAIT: CInt = 64.toCInt()

public val MSG_WAITALL: CInt = 256.toCInt()

public val SCM_RIGHTS: CInt = 1.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val SO_DEBUG: CInt = 1.toCInt()

public val SO_REUSEADDR: CInt = 2.toCInt()

public val SO_TYPE: CInt = 3.toCInt()

public val SO_ERROR: CInt = 4.toCInt()

public val SO_DONTROUTE: CInt = 5.toCInt()

public val SO_BROADCAST: CInt = 6.toCInt()

public val SO_SNDBUF: CInt = 7.toCInt()

public val SO_RCVBUF: CInt = 8.toCInt()

public val SO_KEEPALIVE: CInt = 9.toCInt()

public val SO_OOBINLINE: CInt = 10.toCInt()

public val SO_NO_CHECK: CInt = 11.toCInt()

public val SO_PRIORITY: CInt = 12.toCInt()

public val SO_LINGER: CInt = 13.toCInt()

public val SO_BSDCOMPAT: CInt = 14.toCInt()

public val SO_REUSEPORT: CInt = 15.toCInt()

public val SO_PASSCRED: CInt = 16.toCInt()

public val SO_PEERCRED: CInt = 17.toCInt()

public val SO_RCVLOWAT: CInt = 18.toCInt()

public val SO_SNDLOWAT: CInt = 19.toCInt()

public val SO_RCVTIMEO: CInt = 20.toCInt()

public val SO_SNDTIMEO: CInt = 21.toCInt()

public val SO_ACCEPTCONN: CInt = 30.toCInt()

public val SO_PEERSEC: CInt = 31.toCInt()

public val SO_SNDBUFFORCE: CInt = 32.toCInt()

public val SO_RCVBUFFORCE: CInt = 33.toCInt()

public val SO_PROTOCOL: CInt = 38.toCInt()

public val SO_DOMAIN: CInt = 39.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_NONBLOCK: CInt = 2048.toCInt()

public val SOCK_CLOEXEC: CInt = 524288.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOL_SOCKET: CInt = 1.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

// sys/termios.h
public val VEOF: Usize = 0u.toUsize()

public val VEOL: Usize = 1u.toUsize()

public val VEOL2: Usize = 2u.toUsize()

public val VERASE: Usize = 3u.toUsize()

public val VWERASE: Usize = 4u.toUsize()

public val VKILL: Usize = 5u.toUsize()

public val VREPRINT: Usize = 6u.toUsize()

public val VSWTC: Usize = 7u.toUsize()

public val VINTR: Usize = 8u.toUsize()

public val VQUIT: Usize = 9u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VSTART: Usize = 12u.toUsize()

public val VSTOP: Usize = 13u.toUsize()

public val VLNEXT: Usize = 14u.toUsize()

public val VDISCARD: Usize = 15u.toUsize()

public val VMIN: Usize = 16u.toUsize()

public val VTIME: Usize = 17u.toUsize()

public val NCCS: Usize = 32u.toUsize()

public val IGNBRK: TcflagT = 1u

public val BRKINT: TcflagT = 2u

public val IGNPAR: TcflagT = 4u

public val PARMRK: TcflagT = 8u

public val INPCK: TcflagT = 16u

public val ISTRIP: TcflagT = 32u

public val INLCR: TcflagT = 64u

public val IGNCR: TcflagT = 128u

public val ICRNL: TcflagT = 256u

public val IXON: TcflagT = 512u

public val IXOFF: TcflagT = 1024u

public val OPOST: TcflagT = 1u

public val ONLCR: TcflagT = 2u

public val OLCUC: TcflagT = 4u

public val OCRNL: TcflagT = 8u

public val ONOCR: TcflagT = 16u

public val ONLRET: TcflagT = 32u

public val OFILL: TcflagT = 64u

public val OFDEL: TcflagT = 128u

public val B0: SpeedT = 0u

public val B50: SpeedT = 1u

public val B75: SpeedT = 2u

public val B110: SpeedT = 3u

public val B134: SpeedT = 4u

public val B150: SpeedT = 5u

public val B200: SpeedT = 6u

public val B300: SpeedT = 7u

public val B600: SpeedT = 8u

public val B1200: SpeedT = 9u

public val B1800: SpeedT = 10u

public val B2400: SpeedT = 11u

public val B4800: SpeedT = 12u

public val B9600: SpeedT = 13u

public val B19200: SpeedT = 14u

public val B38400: SpeedT = 15u

public val B57600: SpeedT = 16u

public val B115200: SpeedT = 17u

public val B230400: SpeedT = 18u

public val B460800: SpeedT = 19u

public val B500000: SpeedT = 20u

public val B576000: SpeedT = 21u

public val B921600: SpeedT = 22u

public val B1000000: SpeedT = 23u

public val B1152000: SpeedT = 24u

public val B1500000: SpeedT = 25u

public val B2000000: SpeedT = 26u

public val B2500000: SpeedT = 27u

public val B3000000: SpeedT = 28u

public val B3500000: SpeedT = 29u

public val B4000000: SpeedT = 30u

public val CSIZE: TcflagT = 768u

public val CS5: TcflagT = 0u

public val CS6: TcflagT = 256u

public val CS7: TcflagT = 512u

public val CS8: TcflagT = 768u

public val CSTOPB: TcflagT = 1024u

public val CREAD: TcflagT = 2048u

public val PARENB: TcflagT = 4096u

public val PARODD: TcflagT = 8192u

public val HUPCL: TcflagT = 16384u

public val CLOCAL: TcflagT = 32768u

public val ISIG: TcflagT = 0x00000080u

public val ICANON: TcflagT = 0x00000100u

public val ECHO: TcflagT = 0x00000008u

public val ECHOE: TcflagT = 0x00000002u

public val ECHOK: TcflagT = 0x00000004u

public val ECHONL: TcflagT = 0x00000010u

public val NOFLSH: TcflagT = 0x80000000u

public val TOSTOP: TcflagT = 0x00400000u

public val IEXTEN: TcflagT = 0x00000400u

public val TCOOFF: CInt = 0.toCInt()

public val TCOON: CInt = 1.toCInt()

public val TCIOFF: CInt = 2.toCInt()

public val TCION: CInt = 3.toCInt()

public val TCIFLUSH: CInt = 0.toCInt()

public val TCOFLUSH: CInt = 1.toCInt()

public val TCIOFLUSH: CInt = 2.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val POSIX_VDISABLE: CcT = 0u.toCUchar()

// sys/wait.h
public val WNOHANG: CInt = 1.toCInt()

public val WUNTRACED: CInt = 2.toCInt()

public val WSTOPPED: CInt = 2.toCInt()

public val WEXITED: CInt = 4.toCInt()

public val WCONTINUED: CInt = 8.toCInt()

public val WNOWAIT: CInt = 0x01000000.toCInt()

public val WNOTHREAD: CInt = 0x20000000.toCInt()

public val WALL: CInt = 0x40000000.toCInt()

public val WCLONE: CInt = 0x80000000L.toCInt()

// time.h
public val CLOCK_REALTIME: CInt = 1.toCInt()

public val CLOCK_MONOTONIC: CInt = 4.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 2.toCInt()

public val CLOCKS_PER_SEC: ClockT = 1000000.toCLong()

// unistd.h
// POSIX.1 (
public val SC_ARG_MAX: CInt = 0.toCInt()

public val SC_CHILD_MAX: CInt = 1.toCInt()

public val SC_CLK_TCK: CInt = 2.toCInt()

public val SC_NGROUPS_MAX: CInt = 3.toCInt()

public val SC_OPEN_MAX: CInt = 4.toCInt()

public val SC_STREAM_MAX: CInt = 5.toCInt()

public val SC_TZNAME_MAX: CInt = 6.toCInt()

// ...
public val SC_VERSION: CInt = 29.toCInt()

public val SC_PAGESIZE: CInt = 30.toCInt()

public val SC_PAGE_SIZE: CInt = 30.toCInt()

// ...
public val SC_RE_DUP_MAX: CInt = 44.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 57.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 58.toCInt()

// ...
public val SC_GETGR_R_SIZE_MAX: CInt = 69.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 70.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 71.toCInt()

public val SC_TTY_NAME_MAX: CInt = 72.toCInt()

// ...
public val SC_SYMLOOP_MAX: CInt = 173.toCInt()

// ...
public val SC_HOST_NAME_MAX: CInt = 180.toCInt()

// ...
public val SC_SIGQUEUE_MAX: CInt = 190.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 191.toCInt()

// ) POSIX.1
// confstr
public val CS_PATH: CInt = 0.toCInt()

public val CS_POSIX_V6_WIDTH_RESTRICTED_ENVS: CInt = 1.toCInt()

public val CS_POSIX_V5_WIDTH_RESTRICTED_ENVS: CInt = 4.toCInt()

public val CS_POSIX_V7_WIDTH_RESTRICTED_ENVS: CInt = 5.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_CFLAGS: CInt = 1116.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_LDFLAGS: CInt = 1117.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_LIBS: CInt = 1118.toCInt()

public val CS_POSIX_V6_ILP32_OFF32_LINTFLAGS: CInt = 1119.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_CFLAGS: CInt = 1120.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_LDFLAGS: CInt = 1121.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_LIBS: CInt = 1122.toCInt()

public val CS_POSIX_V6_ILP32_OFFBIG_LINTFLAGS: CInt = 1123.toCInt()

public val CS_POSIX_V6_LP64_OFF64_CFLAGS: CInt = 1124.toCInt()

public val CS_POSIX_V6_LP64_OFF64_LDFLAGS: CInt = 1125.toCInt()

public val CS_POSIX_V6_LP64_OFF64_LIBS: CInt = 1126.toCInt()

public val CS_POSIX_V6_LP64_OFF64_LINTFLAGS: CInt = 1127.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_CFLAGS: CInt = 1128.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_LDFLAGS: CInt = 1129.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_LIBS: CInt = 1130.toCInt()

public val CS_POSIX_V6_LPBIG_OFFBIG_LINTFLAGS: CInt = 1131.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_CFLAGS: CInt = 1132.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_LDFLAGS: CInt = 1133.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_LIBS: CInt = 1134.toCInt()

public val CS_POSIX_V7_ILP32_OFF32_LINTFLAGS: CInt = 1135.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_CFLAGS: CInt = 1136.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_LDFLAGS: CInt = 1137.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_LIBS: CInt = 1138.toCInt()

public val CS_POSIX_V7_ILP32_OFFBIG_LINTFLAGS: CInt = 1139.toCInt()

public val CS_POSIX_V7_LP64_OFF64_CFLAGS: CInt = 1140.toCInt()

public val CS_POSIX_V7_LP64_OFF64_LDFLAGS: CInt = 1141.toCInt()

public val CS_POSIX_V7_LP64_OFF64_LIBS: CInt = 1142.toCInt()

public val CS_POSIX_V7_LP64_OFF64_LINTFLAGS: CInt = 1143.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_CFLAGS: CInt = 1144.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_LDFLAGS: CInt = 1145.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_LIBS: CInt = 1146.toCInt()

public val CS_POSIX_V7_LPBIG_OFFBIG_LINTFLAGS: CInt = 1147.toCInt()

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

// stdio.h
public val BUFSIZ: CUint = 1024u.toCUint()

public val IOFBF: CInt = 0.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val IONBF: CInt = 2.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val PC_LINK_MAX: CInt = 0.toCInt()

public val PC_MAX_CANON: CInt = 1.toCInt()

public val PC_MAX_INPUT: CInt = 2.toCInt()

public val PC_NAME_MAX: CInt = 3.toCInt()

public val PC_PATH_MAX: CInt = 4.toCInt()

public val PC_PIPE_BUF: CInt = 5.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 6.toCInt()

public val PC_NO_TRUNC: CInt = 7.toCInt()

public val PC_VDISABLE: CInt = 8.toCInt()

public val PC_SYNC_IO: CInt = 9.toCInt()

public val PC_ASYNC_IO: CInt = 10.toCInt()

public val PC_PRIO_IO: CInt = 11.toCInt()

public val PC_SOCK_MAXBUF: CInt = 12.toCInt()

public val PC_FILESIZEBITS: CInt = 13.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 14.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 15.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 16.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 17.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 18.toCInt()

public val PC_SYMLINK_MAX: CInt = 19.toCInt()

public val PC_2_SYMLINKS: CInt = 20.toCInt()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val RENAME_NOREPLACE: CUint = 1u.toCUint()

// Note(redox): relibc (
public val RTLD_DEFAULT: MutPtr = MutPtr(0L)
