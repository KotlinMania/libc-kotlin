@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.newlib

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.toUsize

// supports multicast
public val PTHREAD_INITIALIZER_BYTE: UByte = 0u.toUByte()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

// unverified constants
public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(size = UByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex()) { PTHREAD_INITIALIZER_BYTE })

public val SIZEOF_PTHREAD_COND_T: Usize = 48u.toUsize()

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(size = UByteArray(SIZEOF_PTHREAD_COND_T.toIndex()) { PTHREAD_INITIALIZER_BYTE }, fieldLayout = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_COND_T.toIndex()))

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(size = UByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex()) { PTHREAD_INITIALIZER_BYTE })

public val NCCS: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_ATTR_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

public val PTHREAD_MUTEX_HAVE_PREV: Usize = 1u.toUsize()

public val PTHREAD_RWLOCK_INT_FLAGS_SHARED: Usize = 1u.toUsize()

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 2.toCInt()

public val FD_SETSIZE: Usize = 1024u.toUsize()

// intentionally not public, only used for fdSet
public val ULONG_SIZE: Usize = 32u.toUsize()

// Other constants
public val EPERM: CInt = 1.toCInt()

public val ENOENT: CInt = 2.toCInt()

public val ESRCH: CInt = 3.toCInt()

public val EINTR: CInt = 4.toCInt()

public val EIO: CInt = 5.toCInt()

public val ENXIO: CInt = 6.toCInt()

public val E2BIG: CInt = 7.toCInt()

public val ENOEXEC: CInt = 8.toCInt()

public val EBADF: CInt = 9.toCInt()

public val ECHILD: CInt = 10.toCInt()

public val EAGAIN: CInt = 11.toCInt()

public val ENOMEM: CInt = 12.toCInt()

public val EACCES: CInt = 13.toCInt()

public val EFAULT: CInt = 14.toCInt()

public val EBUSY: CInt = 16.toCInt()

public val EEXIST: CInt = 17.toCInt()

public val EXDEV: CInt = 18.toCInt()

public val ENODEV: CInt = 19.toCInt()

public val ENOTDIR: CInt = 20.toCInt()

public val EISDIR: CInt = 21.toCInt()

public val EINVAL: CInt = 22.toCInt()

public val ENFILE: CInt = 23.toCInt()

public val EMFILE: CInt = 24.toCInt()

public val ENOTTY: CInt = 25.toCInt()

public val ETXTBSY: CInt = 26.toCInt()

public val EFBIG: CInt = 27.toCInt()

public val ENOSPC: CInt = 28.toCInt()

public val ESPIPE: CInt = 29.toCInt()

public val EROFS: CInt = 30.toCInt()

public val EMLINK: CInt = 31.toCInt()

public val EPIPE: CInt = 32.toCInt()

public val EDOM: CInt = 33.toCInt()

public val ERANGE: CInt = 34.toCInt()

public val ENOMSG: CInt = 35.toCInt()

public val EIDRM: CInt = 36.toCInt()

public val EDEADLK: CInt = 45.toCInt()

public val ENOLCK: CInt = 46.toCInt()

public val ENOSTR: CInt = 60.toCInt()

public val ENODATA: CInt = 61.toCInt()

public val ETIME: CInt = 62.toCInt()

public val ENOSR: CInt = 63.toCInt()

public val ENOLINK: CInt = 67.toCInt()

public val EPROTO: CInt = 71.toCInt()

public val EMULTIHOP: CInt = 74.toCInt()

public val EBADMSG: CInt = 77.toCInt()

public val EFTYPE: CInt = 79.toCInt()

public val ENOSYS: CInt = 88.toCInt()

public val ENOTEMPTY: CInt = 90.toCInt()

public val ENAMETOOLONG: CInt = 91.toCInt()

public val ELOOP: CInt = 92.toCInt()

public val EOPNOTSUPP: CInt = 95.toCInt()

public val EPFNOSUPPORT: CInt = 96.toCInt()

public val ECONNRESET: CInt = 104.toCInt()

public val ENOBUFS: CInt = 105.toCInt()

public val EAFNOSUPPORT: CInt = 106.toCInt()

public val EPROTOTYPE: CInt = 107.toCInt()

public val ENOTSOCK: CInt = 108.toCInt()

public val ENOPROTOOPT: CInt = 109.toCInt()

public val ECONNREFUSED: CInt = 111.toCInt()

public val EADDRINUSE: CInt = 112.toCInt()

public val ECONNABORTED: CInt = 113.toCInt()

public val ENETUNREACH: CInt = 114.toCInt()

public val ENETDOWN: CInt = 115.toCInt()

public val ETIMEDOUT: CInt = 116.toCInt()

public val EHOSTDOWN: CInt = 117.toCInt()

public val EHOSTUNREACH: CInt = 118.toCInt()

public val EINPROGRESS: CInt = 119.toCInt()

public val EALREADY: CInt = 120.toCInt()

public val EDESTADDRREQ: CInt = 121.toCInt()

public val EMSGSIZE: CInt = 122.toCInt()

public val EPROTONOSUPPORT: CInt = 123.toCInt()

public val EADDRNOTAVAIL: CInt = 125.toCInt()

public val ENETRESET: CInt = 126.toCInt()

public val EISCONN: CInt = 127.toCInt()

public val ENOTCONN: CInt = 128.toCInt()

public val ETOOMANYREFS: CInt = 129.toCInt()

public val EDQUOT: CInt = 132.toCInt()

public val ESTALE: CInt = 133.toCInt()

public val ENOTSUP: CInt = 134.toCInt()

public val EILSEQ: CInt = 138.toCInt()

public val EOVERFLOW: CInt = 139.toCInt()

public val ECANCELED: CInt = 140.toCInt()

public val ENOTRECOVERABLE: CInt = 141.toCInt()

public val EOWNERDEAD: CInt = 142.toCInt()

public val EWOULDBLOCK: CInt = 11.toCInt()

public val F_DUPFD: CInt = 0.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

public val F_GETOWN: CInt = 5.toCInt()

public val F_SETOWN: CInt = 6.toCInt()

public val F_GETLK: CInt = 7.toCInt()

public val F_SETLK: CInt = 8.toCInt()

public val F_SETLKW: CInt = 9.toCInt()

public val F_RGETLK: CInt = 10.toCInt()

public val F_RSETLK: CInt = 11.toCInt()

public val F_CNVT: CInt = 12.toCInt()

public val F_RSETLKW: CInt = 13.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 14.toCInt()

public val O_RDONLY: CInt = 0.toCInt()

public val O_WRONLY: CInt = 1.toCInt()

public val O_RDWR: CInt = 2.toCInt()

public val O_APPEND: CInt = 8.toCInt()

public val O_CREAT: CInt = 512.toCInt()

public val O_TRUNC: CInt = 1024.toCInt()

public val O_EXCL: CInt = 2048.toCInt()

public val O_SYNC: CInt = 8192.toCInt()

public val O_NONBLOCK: CInt = 16384.toCInt()

public val O_ACCMODE: CInt = 3.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

public val RTLD_LAZY: CInt = 0x1.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val FIOCLEX: CUlong = 0x20006601u.toCUlong()

public val FIONCLEX: CUlong = 0x20006602u.toCUlong()

public val S_BLKSIZE: ModeT = 1024u.toCUint()

public val S_IREAD: ModeT = 256u.toCUint()

public val S_IWRITE: ModeT = 128u.toCUint()

public val S_IEXEC: ModeT = 64u.toCUint()

public val S_ENFMT: ModeT = 1024u.toCUint()

public val S_IFMT: ModeT = 61440u.toCUint()

public val S_IFDIR: ModeT = 16384u.toCUint()

public val S_IFCHR: ModeT = 8192u.toCUint()

public val S_IFBLK: ModeT = 24576u.toCUint()

public val S_IFREG: ModeT = 32768u.toCUint()

public val S_IFLNK: ModeT = 40960u.toCUint()

public val S_IFSOCK: ModeT = 49152u.toCUint()

public val S_IFIFO: ModeT = 4096u.toCUint()

public val S_IRUSR: ModeT = 256u.toCUint()

public val S_IWUSR: ModeT = 128u.toCUint()

public val S_IXUSR: ModeT = 64u.toCUint()

public val S_IRGRP: ModeT = 32u.toCUint()

public val S_IWGRP: ModeT = 16u.toCUint()

public val S_IXGRP: ModeT = 8u.toCUint()

public val S_IROTH: ModeT = 4u.toCUint()

public val S_IWOTH: ModeT = 2u.toCUint()

public val S_IXOTH: ModeT = 1u.toCUint()

public val SOL_TCP: CInt = 6.toCInt()

public val PF_UNSPEC: CInt = 0.toCInt()

public val PF_INET: CInt = 2.toCInt()

public val PF_INET6: CInt = 23.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_INET: CInt = 2.toCInt()

public val CLOCK_REALTIME: ClockidT = 1u.toCUlong()

public val CLOCK_MONOTONIC: ClockidT = 4u.toCUlong()

public val CLOCK_BOOTTIME: ClockidT = 4u.toCUlong()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val SO_BINTIME: CInt = 0x2000.toCInt()

public val SO_NO_OFFLOAD: CInt = 0x4000.toCInt()

public val SO_NO_DDP: CInt = 0x8000.toCInt()

public val SO_REUSEPORT_LB: CInt = 0x10000.toCInt()

public val SO_LABEL: CInt = 0x1009.toCInt()

public val SO_PEERLABEL: CInt = 0x1010.toCInt()

public val SO_LISTENQLIMIT: CInt = 0x1011.toCInt()

public val SO_LISTENQLEN: CInt = 0x1012.toCInt()

public val SO_LISTENINCQLEN: CInt = 0x1013.toCInt()

public val SO_SETFIB: CInt = 0x1014.toCInt()

public val SO_USER_COOKIE: CInt = 0x1015.toCInt()

public val SO_PROTOCOL: CInt = 0x1016.toCInt()

public val SO_PROTOTYPE: CInt = SO_PROTOCOL

public val SO_VENDOR: CInt = 0x80000000L.toCInt()

public val SO_DEBUG: CInt = 0x01.toCInt()

public val SO_ACCEPTCONN: CInt = 0x0002.toCInt()

public val SO_REUSEADDR: CInt = 0x0004.toCInt()

public val SO_KEEPALIVE: CInt = 0x0008.toCInt()

public val SO_DONTROUTE: CInt = 0x0010.toCInt()

public val SO_BROADCAST: CInt = 0x0020.toCInt()

public val SO_USELOOPBACK: CInt = 0x0040.toCInt()

public val SO_LINGER: CInt = 0x0080.toCInt()

public val SO_OOBINLINE: CInt = 0x0100.toCInt()

public val SO_REUSEPORT: CInt = 0x0200.toCInt()

public val SO_TIMESTAMP: CInt = 0x0400.toCInt()

public val SO_NOSIGPIPE: CInt = 0x0800.toCInt()

public val SO_ACCEPTFILTER: CInt = 0x1000.toCInt()

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_SNDLOWAT: CInt = 0x1003.toCInt()

public val SO_RCVLOWAT: CInt = 0x1004.toCInt()

public val SO_SNDTIMEO: CInt = 0x1005.toCInt()

public val SO_RCVTIMEO: CInt = 0x1006.toCInt()

public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

public val SOCK_CLOEXEC: CInt = O_CLOEXEC

public val INET_ADDRSTRLEN: CInt = 16.toCInt()

// https://github.com/bminor/newlib/blob/HEAD/newlib/libc/sys/linux/include/net/if.h#L121
public val IFF_UP: CInt = 0x1.toCInt()

// interface is up
public val IFF_BROADCAST: CInt = 0x2.toCInt()

// broadcast address valid
public val IFF_DEBUG: CInt = 0x4.toCInt()

// turn on debugging
public val IFF_LOOPBACK: CInt = 0x8.toCInt()

// is a loopback net
public val IFF_POINTOPOINT: CInt = 0x10.toCInt()

// interface is point-to-point link
public val IFF_NOTRAILERS: CInt = 0x20.toCInt()

// avoid use of trailers
public val IFF_RUNNING: CInt = 0x40.toCInt()

// resources allocated
public val IFF_NOARP: CInt = 0x80.toCInt()

// no address resolution protocol
public val IFF_PROMISC: CInt = 0x100.toCInt()

// receive all packets
public val IFF_ALLMULTI: CInt = 0x200.toCInt()

// receive all multicast packets
public val IFF_OACTIVE: CInt = 0x400.toCInt()

// transmission in progress
public val IFF_SIMPLEX: CInt = 0x800.toCInt()

// can't hear own transmissions
public val IFF_LINK0: CInt = 0x1000.toCInt()

// per link layer defined bit
public val IFF_LINK1: CInt = 0x2000.toCInt()

// per link layer defined bit
public val IFF_LINK2: CInt = 0x4000.toCInt()

// per link layer defined bit
public val IFF_ALTPHYS: CInt = IFF_LINK2

// use alternate physical connection
public val IFF_MULTICAST: CInt = 0x8000.toCInt()

public val TCP_NODELAY: CInt = 8193.toCInt()

public val TCP_MAXSEG: CInt = 8194.toCInt()

public val TCP_NOPUSH: CInt = 4.toCInt()

public val TCP_NOOPT: CInt = 8.toCInt()

public val TCP_KEEPIDLE: CInt = 256.toCInt()

public val TCP_KEEPINTVL: CInt = 512.toCInt()

public val TCP_KEEPCNT: CInt = 1024.toCInt()

public val IP_TOS: CInt = 3.toCInt()

public val IP_TTL: CInt = 8.toCInt()

public val IP_MULTICAST_IF: CInt = 9.toCInt()

public val IP_MULTICAST_TTL: CInt = 10.toCInt()

public val IP_MULTICAST_LOOP: CInt = 11.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 11.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 12.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 4.toCInt()

public val IPV6_MULTICAST_IF: CInt = 9.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 10.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 11.toCInt()

public val IPV6_V6ONLY: CInt = 27.toCInt()

public val IPV6_JOIN_GROUP: CInt = 12.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 13.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 13.toCInt()

public val HOST_NOT_FOUND: CInt = 1.toCInt()

public val NO_DATA: CInt = 2.toCInt()

public val NO_RECOVERY: CInt = 3.toCInt()

public val TRY_AGAIN: CInt = 4.toCInt()

public val NO_ADDRESS: CInt = 2.toCInt()

public val AI_PASSIVE: CInt = 1.toCInt()

public val AI_CANONNAME: CInt = 2.toCInt()

public val AI_NUMERICHOST: CInt = 4.toCInt()

public val AI_NUMERICSERV: CInt = 0.toCInt()

public val AI_ADDRCONFIG: CInt = 0.toCInt()

public val NI_MAXHOST: CInt = 1025.toCInt()

public val NI_MAXSERV: CInt = 32.toCInt()

public val NI_NOFQDN: CInt = 1.toCInt()

public val NI_NUMERICHOST: CInt = 2.toCInt()

public val NI_NAMEREQD: CInt = 4.toCInt()

public val NI_NUMERICSERV: CInt = 0.toCInt()

public val NI_DGRAM: CInt = 0.toCInt()

public val EAI_FAMILY: CInt = -303.toCInt()

public val EAI_MEMORY: CInt = -304.toCInt()

public val EAI_NONAME: CInt = -305.toCInt()

public val EAI_SOCKTYPE: CInt = -307.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()
