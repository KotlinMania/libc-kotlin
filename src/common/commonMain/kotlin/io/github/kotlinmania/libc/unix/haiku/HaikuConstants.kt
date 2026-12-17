package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val RAND_MAX: CInt = 2147483647.toCInt()

public val EOF: CInt = -1.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val L_SET: CInt = SEEK_SET

public val L_INCR: CInt = SEEK_CUR

public val L_XTND: CInt = SEEK_END

public val IOFBF: CInt = 0.toCInt()

public val IONBF: CInt = 2.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val F_DUPFD: CInt = 0x0001.toCInt()

public val F_GETFD: CInt = 0x0002.toCInt()

public val F_SETFD: CInt = 0x0004.toCInt()

public val F_GETFL: CInt = 0x0008.toCInt()

public val F_SETFL: CInt = 0x0010.toCInt()

public val F_GETLK: CInt = 0x0020.toCInt()

public val F_SETLK: CInt = 0x0080.toCInt()

public val F_SETLKW: CInt = 0x0100.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 0x0200.toCInt()

public val F_RDLCK: CInt = 0x0040.toCInt()

public val F_UNLCK: CInt = 0x0200.toCInt()

public val F_WRLCK: CInt = 0x0400.toCInt()

public val AT_FDCWD: CInt = -100.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 0x01.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x02.toCInt()

public val AT_REMOVEDIR: CInt = 0x04.toCInt()

public val AT_EACCESS: CInt = 0x08.toCInt()

public val POLLIN: CShort = 0x0001.toCShort()

public val POLLOUT: CShort = 0x0002.toCShort()

public val POLLRDNORM: CShort = POLLIN

public val POLLWRNORM: CShort = POLLOUT

public val POLLRDBAND: CShort = 0x0008.toCShort()

public val POLLWRBAND: CShort = 0x0010.toCShort()

public val POLLPRI: CShort = 0x0020.toCShort()

public val POLLERR: CShort = 0x0004.toCShort()

public val POLLHUP: CShort = 0x0080.toCShort()

public val POLLNVAL: CShort = 0x1000.toCShort()

public val PTHREAD_CREATE_JOINABLE: CInt = 0.toCInt()

public val PTHREAD_CREATE_DETACHED: CInt = 1.toCInt()

public val CLOCK_REALTIME: CInt = -1.toCInt()

public val CLOCK_MONOTONIC: CInt = 0.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: CInt = -2.toCInt()

public val CLOCK_THREAD_CPUTIME_ID: CInt = -3.toCInt()

public val RLIMIT_CORE: CInt = 0.toCInt()

public val RLIMIT_CPU: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_FSIZE: CInt = 3.toCInt()

public val RLIMIT_NOFILE: CInt = 4.toCInt()

public val RLIMIT_STACK: CInt = 5.toCInt()

public val RLIMIT_AS: CInt = 6.toCInt()

public val RLIM_INFINITY: RlimT = 0xffffffffu.toUsize()

// Haiku specific
public val RLIMIT_NOVMON: CInt = 7.toCInt()

public val RLIM_NLIMITS: CInt = 8.toCInt()

public val RUSAGE_SELF: CInt = 0.toCInt()

public val RTLD_LAZY: CInt = 0.toCInt()

public val NCCS: Usize = 11u.toUsize()

public val O_RDONLY: CInt = 0x0000.toCInt()

public val O_WRONLY: CInt = 0x0001.toCInt()

public val O_RDWR: CInt = 0x0002.toCInt()

public val O_ACCMODE: CInt = 0x0003.toCInt()

public val O_EXCL: CInt = 0x0100.toCInt()

public val O_CREAT: CInt = 0x0200.toCInt()

public val O_TRUNC: CInt = 0x0400.toCInt()

public val O_NOCTTY: CInt = 0x1000.toCInt()

public val O_NOTRAVERSE: CInt = 0x2000.toCInt()

public val O_CLOEXEC: CInt = 0x00000040.toCInt()

public val O_NONBLOCK: CInt = 0x00000080.toCInt()

public val O_APPEND: CInt = 0x00000800.toCInt()

public val O_SYNC: CInt = 0x00010000.toCInt()

public val O_RSYNC: CInt = 0x00020000.toCInt()

public val O_DSYNC: CInt = 0x00040000.toCInt()

public val O_NOFOLLOW: CInt = 0x00080000.toCInt()

public val O_NOCACHE: CInt = 0x00100000.toCInt()

public val O_DIRECTORY: CInt = 0x00200000.toCInt()

public val S_IFIFO: ModeT = 4096u

public val S_IFCHR: ModeT = 8192u

public val S_IFBLK: ModeT = 24576u

public val S_IFDIR: ModeT = 16384u

public val S_IFREG: ModeT = 32768u

public val S_IFLNK: ModeT = 40960u

public val S_IFSOCK: ModeT = 49152u

public val S_IFMT: ModeT = 61440u

public val S_IRWXU: ModeT = 448u

public val S_IRUSR: ModeT = 256u

public val S_IWUSR: ModeT = 128u

public val S_IXUSR: ModeT = 64u

public val S_IRWXG: ModeT = 56u

public val S_IRGRP: ModeT = 32u

public val S_IWGRP: ModeT = 16u

public val S_IXGRP: ModeT = 8u

public val S_IRWXO: ModeT = 7u

public val S_IROTH: ModeT = 4u

public val S_IWOTH: ModeT = 2u

public val S_IXOTH: ModeT = 1u

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGCHLD: CInt = 5.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGPIPE: CInt = 7.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGSTOP: CInt = 10.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGCONT: CInt = 12.toCInt()

public val SIGTSTP: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGTTIN: CInt = 16.toCInt()

public val SIGTTOU: CInt = 17.toCInt()

public val SIGUSR1: CInt = 18.toCInt()

public val SIGUSR2: CInt = 19.toCInt()

public val SIGWINCH: CInt = 20.toCInt()

public val SIGKILLTHR: CInt = 21.toCInt()

public val SIGTRAP: CInt = 22.toCInt()

public val SIGPOLL: CInt = 23.toCInt()

public val SIGPROF: CInt = 24.toCInt()

public val SIGSYS: CInt = 25.toCInt()

public val SIGURG: CInt = 26.toCInt()

public val SIGVTALRM: CInt = 27.toCInt()

public val SIGXCPU: CInt = 28.toCInt()

public val SIGXFSZ: CInt = 29.toCInt()

public val SIGBUS: CInt = 30.toCInt()

public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

public val SIGEV_NONE: CInt = 0.toCInt()

public val SIGEV_SIGNAL: CInt = 1.toCInt()

public val SIGEV_THREAD: CInt = 2.toCInt()

public val EAI_AGAIN: CInt = 2.toCInt()

public val EAI_BADFLAGS: CInt = 3.toCInt()

public val EAI_FAIL: CInt = 4.toCInt()

public val EAI_FAMILY: CInt = 5.toCInt()

public val EAI_MEMORY: CInt = 6.toCInt()

public val EAI_NODATA: CInt = 7.toCInt()

public val EAI_NONAME: CInt = 8.toCInt()

public val EAI_SERVICE: CInt = 9.toCInt()

public val EAI_SOCKTYPE: CInt = 10.toCInt()

public val EAI_SYSTEM: CInt = 11.toCInt()

public val EAI_OVERFLOW: CInt = 14.toCInt()

public val PROT_NONE: CInt = 0.toCInt()

public val PROT_READ: CInt = 1.toCInt()

public val PROT_WRITE: CInt = 2.toCInt()

public val PROT_EXEC: CInt = 4.toCInt()

public val LC_ALL: CInt = 0.toCInt()

public val LC_COLLATE: CInt = 1.toCInt()

public val LC_CTYPE: CInt = 2.toCInt()

public val LC_MONETARY: CInt = 3.toCInt()

public val LC_NUMERIC: CInt = 4.toCInt()

public val LC_TIME: CInt = 5.toCInt()

public val LC_MESSAGES: CInt = 6.toCInt()

// Note(haiku): Haiku does not have MAP_FILE, but library/std/os.rs requires it
public val MAP_FILE: CInt = 0x00.toCInt()

public val MAP_SHARED: CInt = 0x01.toCInt()

public val MAP_PRIVATE: CInt = 0x02.toCInt()

public val MAP_FIXED: CInt = 0x04.toCInt()

public val MAP_ANONYMOUS: CInt = 0x08.toCInt()

public val MAP_NORESERVE: CInt = 0x10.toCInt()

public val MAP_ANON: CInt = MAP_ANONYMOUS

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

public val MS_ASYNC: CInt = 0x01.toCInt()

public val MS_INVALIDATE: CInt = 0x04.toCInt()

public val MS_SYNC: CInt = 0x02.toCInt()

public val E2BIG: CInt = -2147454975.toCInt()

public val ECHILD: CInt = -2147454974.toCInt()

public val EDEADLK: CInt = -2147454973.toCInt()

public val EFBIG: CInt = -2147454972.toCInt()

public val EMLINK: CInt = -2147454971.toCInt()

public val ENFILE: CInt = -2147454970.toCInt()

public val ENODEV: CInt = -2147454969.toCInt()

public val ENOLCK: CInt = -2147454968.toCInt()

public val ENOSYS: CInt = -2147454967.toCInt()

public val ENOTTY: CInt = -2147454966.toCInt()

public val ENXIO: CInt = -2147454965.toCInt()

public val ESPIPE: CInt = -2147454964.toCInt()

public val ESRCH: CInt = -2147454963.toCInt()

public val EFPOS: CInt = -2147454962.toCInt()

public val ESIGPARM: CInt = -2147454961.toCInt()

public val EDOM: CInt = -2147454960.toCInt()

public val ERANGE: CInt = -2147454959.toCInt()

public val EPROTOTYPE: CInt = -2147454958.toCInt()

public val EPROTONOSUPPORT: CInt = -2147454957.toCInt()

public val EPFNOSUPPORT: CInt = -2147454956.toCInt()

public val EAFNOSUPPORT: CInt = -2147454955.toCInt()

public val EADDRINUSE: CInt = -2147454954.toCInt()

public val EADDRNOTAVAIL: CInt = -2147454953.toCInt()

public val ENETDOWN: CInt = -2147454952.toCInt()

public val ENETUNREACH: CInt = -2147454951.toCInt()

public val ENETRESET: CInt = -2147454950.toCInt()

public val ECONNABORTED: CInt = -2147454949.toCInt()

public val ECONNRESET: CInt = -2147454948.toCInt()

public val EISCONN: CInt = -2147454947.toCInt()

public val ENOTCONN: CInt = -2147454946.toCInt()

public val ESHUTDOWN: CInt = -2147454945.toCInt()

public val ECONNREFUSED: CInt = -2147454944.toCInt()

public val EHOSTUNREACH: CInt = -2147454943.toCInt()

public val ENOPROTOOPT: CInt = -2147454942.toCInt()

public val ENOBUFS: CInt = -2147454941.toCInt()

public val EINPROGRESS: CInt = -2147454940.toCInt()

public val EALREADY: CInt = -2147454939.toCInt()

public val EILSEQ: CInt = -2147454938.toCInt()

public val ENOMSG: CInt = -2147454937.toCInt()

public val ESTALE: CInt = -2147454936.toCInt()

public val EOVERFLOW: CInt = -2147454935.toCInt()

public val EMSGSIZE: CInt = -2147454934.toCInt()

public val EOPNOTSUPP: CInt = -2147454933.toCInt()

public val ENOTSOCK: CInt = -2147454932.toCInt()

public val EHOSTDOWN: CInt = -2147454931.toCInt()

public val EBADMSG: CInt = -2147454930.toCInt()

public val ECANCELED: CInt = -2147454929.toCInt()

public val EDESTADDRREQ: CInt = -2147454928.toCInt()

public val EDQUOT: CInt = -2147454927.toCInt()

public val EIDRM: CInt = -2147454926.toCInt()

public val EMULTIHOP: CInt = -2147454925.toCInt()

public val ENODATA: CInt = -2147454924.toCInt()

public val ENOLINK: CInt = -2147454923.toCInt()

public val ENOSR: CInt = -2147454922.toCInt()

public val ENOSTR: CInt = -2147454921.toCInt()

public val ENOTSUP: CInt = -2147454920.toCInt()

public val EPROTO: CInt = -2147454919.toCInt()

public val ETIME: CInt = -2147454918.toCInt()

public val ETXTBSY: CInt = -2147454917.toCInt()

public val ENOATTR: CInt = -2147454916.toCInt()

// INT_MIN
public val ENOMEM: CInt = -2147483648L.toCInt()

// POSIX errors that can be mapped to BeOS error codes
public val EACCES: CInt = -2147483646.toCInt()

public val EINTR: CInt = -2147483638.toCInt()

public val EIO: CInt = -2147483647.toCInt()

public val EBUSY: CInt = -2147483634.toCInt()

public val EFAULT: CInt = -2147478783.toCInt()

public val ETIMEDOUT: CInt = -2147483639.toCInt()

public val EAGAIN: CInt = -2147483637.toCInt()

public val EWOULDBLOCK: CInt = -2147483637.toCInt()

public val EBADF: CInt = -2147459072.toCInt()

public val EEXIST: CInt = -2147459070.toCInt()

public val EINVAL: CInt = -2147483643.toCInt()

public val ENAMETOOLONG: CInt = -2147459068.toCInt()

public val ENOENT: CInt = -2147459069.toCInt()

public val EPERM: CInt = -2147483633.toCInt()

public val ENOTDIR: CInt = -2147459067.toCInt()

public val EISDIR: CInt = -2147459063.toCInt()

public val ENOTEMPTY: CInt = -2147459066.toCInt()

public val ENOSPC: CInt = -2147459065.toCInt()

public val EROFS: CInt = -2147459064.toCInt()

public val EMFILE: CInt = -2147459062.toCInt()

public val EXDEV: CInt = -2147459061.toCInt()

public val ELOOP: CInt = -2147459060.toCInt()

public val ENOEXEC: CInt = -2147478782.toCInt()

public val EPIPE: CInt = -2147459059.toCInt()

public val IPPROTO_RAW: CInt = 255.toCInt()

// These are prefixed with POSIX_ on Haiku
public val MADV_NORMAL: CInt = 1.toCInt()

public val MADV_SEQUENTIAL: CInt = 2.toCInt()

public val MADV_RANDOM: CInt = 3.toCInt()

public val MADV_WILLNEED: CInt = 4.toCInt()

public val MADV_DONTNEED: CInt = 5.toCInt()

public val MADV_FREE: CInt = 6.toCInt()

// https://github.com/haiku/haiku/blob/HEAD/headers/posix/net/if.h#L80
public val IFF_UP: CInt = 0x0001.toCInt()

public val IFF_BROADCAST: CInt = 0x0002.toCInt()

// valid broadcast address
public val IFF_LOOPBACK: CInt = 0x0008.toCInt()

public val IFF_POINTOPOINT: CInt = 0x0010.toCInt()

// point-to-point link
public val IFF_NOARP: CInt = 0x0040.toCInt()

// no address resolution
public val IFF_AUTOUP: CInt = 0x0080.toCInt()

// auto dial
public val IFF_PROMISC: CInt = 0x0100.toCInt()

// receive all packets
public val IFF_ALLMULTI: CInt = 0x0200.toCInt()

// receive all multicast packets
public val IFF_SIMPLEX: CInt = 0x0800.toCInt()

// doesn't receive own transmissions
public val IFF_LINK: CInt = 0x1000.toCInt()

// has link
public val IFF_AUTO_CONFIGURED: CInt = 0x2000.toCInt()

public val IFF_CONFIGURING: CInt = 0x4000.toCInt()

public val IFF_MULTICAST: CInt = 0x8000.toCInt()

// supports multicast
public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_INET: CInt = 1.toCInt()

public val AF_APPLETALK: CInt = 2.toCInt()

public val AF_ROUTE: CInt = 3.toCInt()

public val AF_LINK: CInt = 4.toCInt()

public val AF_INET6: CInt = 5.toCInt()

public val AF_DLI: CInt = 6.toCInt()

public val AF_IPX: CInt = 7.toCInt()

public val AF_NOTIFY: CInt = 8.toCInt()

public val AF_LOCAL: CInt = 9.toCInt()

public val AF_UNIX: CInt = AF_LOCAL

public val AF_BLUETOOTH: CInt = 10.toCInt()

public val PF_UNSPEC: CInt = AF_UNSPEC

public val PF_INET: CInt = AF_INET

public val PF_ROUTE: CInt = AF_ROUTE

public val PF_LINK: CInt = AF_LINK

public val PF_INET6: CInt = AF_INET6

public val PF_LOCAL: CInt = AF_LOCAL

public val PF_UNIX: CInt = AF_UNIX

public val PF_BLUETOOTH: CInt = AF_BLUETOOTH

public val IP_OPTIONS: CInt = 1.toCInt()

public val IP_HDRINCL: CInt = 2.toCInt()

public val IP_TOS: CInt = 3.toCInt()

public val IP_TTL: CInt = 4.toCInt()

public val IP_RECVOPTS: CInt = 5.toCInt()

public val IP_RECVRETOPTS: CInt = 6.toCInt()

public val IP_RECVDSTADDR: CInt = 7.toCInt()

public val IP_RETOPTS: CInt = 8.toCInt()

public val IP_MULTICAST_IF: CInt = 9.toCInt()

public val IP_MULTICAST_TTL: CInt = 10.toCInt()

public val IP_MULTICAST_LOOP: CInt = 11.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 13.toCInt()

public val IP_BLOCK_SOURCE: CInt = 14.toCInt()

public val IP_UNBLOCK_SOURCE: CInt = 15.toCInt()

public val IP_ADD_SOURCE_MEMBERSHIP: CInt = 16.toCInt()

public val IP_DROP_SOURCE_MEMBERSHIP: CInt = 17.toCInt()

public val TCP_NODELAY: CInt = 0x01.toCInt()

public val TCP_MAXSEG: CInt = 0x02.toCInt()

public val TCP_NOPUSH: CInt = 0x04.toCInt()

public val TCP_NOOPT: CInt = 0x08.toCInt()

public val IF_NAMESIZE: SizeT = 32u.toUsize()

public val IFNAMSIZ: SizeT = IF_NAMESIZE

public val IPV6_MULTICAST_IF: CInt = 24.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 25.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 26.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 27.toCInt()

public val IPV6_JOIN_GROUP: CInt = 28.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 29.toCInt()

public val IPV6_V6ONLY: CInt = 30.toCInt()

public val IPV6_PKTINFO: CInt = 31.toCInt()

public val IPV6_RECVPKTINFO: CInt = 32.toCInt()

public val IPV6_HOPLIMIT: CInt = 33.toCInt()

public val IPV6_RECVHOPLIMIT: CInt = 34.toCInt()

public val IPV6_HOPOPTS: CInt = 35.toCInt()

public val IPV6_DSTOPTS: CInt = 36.toCInt()

public val IPV6_RTHDR: CInt = 37.toCInt()

public val MSG_OOB: CInt = 0x0001.toCInt()

public val MSG_PEEK: CInt = 0x0002.toCInt()

public val MSG_DONTROUTE: CInt = 0x0004.toCInt()

public val MSG_EOR: CInt = 0x0008.toCInt()

public val MSG_TRUNC: CInt = 0x0010.toCInt()

public val MSG_CTRUNC: CInt = 0x0020.toCInt()

public val MSG_WAITALL: CInt = 0x0040.toCInt()

public val MSG_DONTWAIT: CInt = 0x0080.toCInt()

public val MSG_BCAST: CInt = 0x0100.toCInt()

public val MSG_MCAST: CInt = 0x0200.toCInt()

public val MSG_EOF: CInt = 0x0400.toCInt()

public val MSG_NOSIGNAL: CInt = 0x0800.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val LOCK_SH: CInt = 0x01.toCInt()

public val LOCK_EX: CInt = 0x02.toCInt()

public val LOCK_NB: CInt = 0x04.toCInt()

public val LOCK_UN: CInt = 0x08.toCInt()

public val MINSIGSTKSZ: SizeT = 8192u.toUsize()

public val SIGSTKSZ: SizeT = 16384u.toUsize()

public val IOV_MAX: CInt = 1024.toCInt()

public val PATH_MAX: CInt = 1024.toCInt()

public val SA_NOCLDSTOP: CInt = 0x01.toCInt()

public val SA_NOCLDWAIT: CInt = 0x02.toCInt()

public val SA_RESETHAND: CInt = 0x04.toCInt()

public val SA_NODEFER: CInt = 0x08.toCInt()

public val SA_RESTART: CInt = 0x10.toCInt()

public val SA_ONSTACK: CInt = 0x20.toCInt()

public val SA_SIGINFO: CInt = 0x40.toCInt()

public val SA_NOMASK: CInt = SA_NODEFER

public val SA_STACK: CInt = SA_ONSTACK

public val SA_ONESHOT: CInt = SA_RESETHAND

public val SS_ONSTACK: CInt = 0x1.toCInt()

public val SS_DISABLE: CInt = 0x2.toCInt()

// DIFF(main): changed to `cInt` in 500365e1
public val FD_SETSIZE: Usize = 1024u.toUsize()

public val RTLD_LOCAL: CInt = 0x0.toCInt()

public val RTLD_NOW: CInt = 0x1.toCInt()

public val RTLD_GLOBAL: CInt = 0x2.toCInt()

public val BUFSIZ: CUint = 8192u.toCUint()

public val FILENAME_MAX: CUint = 256u.toCUint()

public val FOPEN_MAX: CUint = 128u.toCUint()

public val L_TMPNAM: CUint = 512u.toCUint()

public val TMP_MAX: CUint = 32768u.toCUint()

public val PC_CHOWN_RESTRICTED: CInt = 1.toCInt()

public val PC_MAX_CANON: CInt = 2.toCInt()

public val PC_MAX_INPUT: CInt = 3.toCInt()

public val PC_NAME_MAX: CInt = 4.toCInt()

public val PC_NO_TRUNC: CInt = 5.toCInt()

public val PC_PATH_MAX: CInt = 6.toCInt()

public val PC_PIPE_BUF: CInt = 7.toCInt()

public val PC_VDISABLE: CInt = 8.toCInt()

public val PC_LINK_MAX: CInt = 25.toCInt()

public val PC_SYNC_IO: CInt = 26.toCInt()

public val PC_ASYNC_IO: CInt = 27.toCInt()

public val PC_PRIO_IO: CInt = 28.toCInt()

public val PC_SOCK_MAXBUF: CInt = 29.toCInt()

public val PC_FILESIZEBITS: CInt = 30.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 31.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 32.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 33.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 34.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 35.toCInt()

public val PC_SYMLINK_MAX: CInt = 36.toCInt()

public val PC_2_SYMLINKS: CInt = 37.toCInt()

public val PC_XATTR_EXISTS: CInt = 38.toCInt()

public val PC_XATTR_ENABLED: CInt = 39.toCInt()

public val FIONBIO: CUlong = 0xbe000000u.toCUlong()

public val FIONREAD: CUlong = 0xbe000001u.toCUlong()

public val FIOSEEKDATA: CUlong = 0xbe000002u.toCUlong()

public val FIOSEEKHOLE: CUlong = 0xbe000003u.toCUlong()

public val SC_ARG_MAX: CInt = 15.toCInt()

public val SC_CHILD_MAX: CInt = 16.toCInt()

public val SC_CLK_TCK: CInt = 17.toCInt()

public val SC_JOB_CONTROL: CInt = 18.toCInt()

public val SC_NGROUPS_MAX: CInt = 19.toCInt()

public val SC_OPEN_MAX: CInt = 20.toCInt()

public val SC_SAVED_IDS: CInt = 21.toCInt()

public val SC_STREAM_MAX: CInt = 22.toCInt()

public val SC_TZNAME_MAX: CInt = 23.toCInt()

public val SC_VERSION: CInt = 24.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 25.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 26.toCInt()

public val SC_PAGESIZE: CInt = 27.toCInt()

public val SC_PAGE_SIZE: CInt = 27.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 28.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 29.toCInt()

public val SC_SEMAPHORES: CInt = 30.toCInt()

public val SC_THREADS: CInt = 31.toCInt()

public val SC_IOV_MAX: CInt = 32.toCInt()

public val SC_UIO_MAXIOV: CInt = 32.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 34.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 35.toCInt()

public val SC_ATEXIT_MAX: CInt = 37.toCInt()

public val SC_PASS_MAX: CInt = 39.toCInt()

public val SC_PHYS_PAGES: CInt = 40.toCInt()

public val SC_AVPHYS_PAGES: CInt = 41.toCInt()

public val SC_PIPE: CInt = 42.toCInt()

public val SC_SELECT: CInt = 43.toCInt()

public val SC_POLL: CInt = 44.toCInt()

public val SC_MAPPED_FILES: CInt = 45.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 46.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 47.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 48.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 49.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 50.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 51.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 52.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 53.toCInt()

public val SC_RTSIG_MAX: CInt = 54.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 55.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 56.toCInt()

public val SC_TIMER_MAX: CInt = 57.toCInt()

public val SC_TIMERS: CInt = 58.toCInt()

public val SC_CPUTIME: CInt = 59.toCInt()

public val SC_THREAD_CPUTIME: CInt = 60.toCInt()

public val SC_HOST_NAME_MAX: CInt = 61.toCInt()

public val SC_REGEXP: CInt = 62.toCInt()

public val SC_SYMLOOP_MAX: CInt = 63.toCInt()

public val SC_SHELL: CInt = 64.toCInt()

public val SC_TTY_NAME_MAX: CInt = 65.toCInt()

public val SC_ADVISORY_INFO: CInt = 66.toCInt()

public val SC_BARRIERS: CInt = 67.toCInt()

public val SC_CLOCK_SELECTION: CInt = 68.toCInt()

public val SC_FSYNC: CInt = 69.toCInt()

public val SC_IPV6: CInt = 70.toCInt()

public val SC_MEMLOCK: CInt = 71.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 72.toCInt()

public val SC_MESSAGE_PASSING: CInt = 73.toCInt()

public val SC_PRIORITIZED_IO: CInt = 74.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 75.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 76.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 77.toCInt()

public val SC_SPAWN: CInt = 78.toCInt()

public val SC_SPIN_LOCKS: CInt = 79.toCInt()

public val SC_SPORADIC_SERVER: CInt = 80.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 81.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 82.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 83.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 84.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 85.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 86.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 87.toCInt()

public val SC_TIMEOUTS: CInt = 88.toCInt()

public val SC_TRACE: CInt = 89.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 90.toCInt()

public val SC_TRACE_INHERIT: CInt = 91.toCInt()

public val SC_TRACE_LOG: CInt = 92.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 93.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 94.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 95.toCInt()

public val SC_V6_LP64_OFF64: CInt = 96.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 97.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 98.toCInt()

public val SC_V7_ILP32_OFFBIG: CInt = 99.toCInt()

public val SC_V7_LP64_OFF64: CInt = 100.toCInt()

public val SC_V7_LPBIG_OFFBIG: CInt = 101.toCInt()

public val SC_2_C_BIND: CInt = 102.toCInt()

public val SC_2_C_DEV: CInt = 103.toCInt()

public val SC_2_CHAR_TERM: CInt = 104.toCInt()

public val SC_2_FORT_DEV: CInt = 105.toCInt()

public val SC_2_FORT_RUN: CInt = 106.toCInt()

public val SC_2_LOCALEDEF: CInt = 107.toCInt()

public val SC_2_PBS: CInt = 108.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 109.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 110.toCInt()

public val SC_2_PBS_LOCATE: CInt = 111.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 112.toCInt()

public val SC_2_PBS_TRACK: CInt = 113.toCInt()

public val SC_2_SW_DEV: CInt = 114.toCInt()

public val SC_2_UPE: CInt = 115.toCInt()

public val SC_2_VERSION: CInt = 116.toCInt()

public val SC_XOPEN_CRYPT: CInt = 117.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 118.toCInt()

public val SC_XOPEN_REALTIME: CInt = 119.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 120.toCInt()

public val SC_XOPEN_SHM: CInt = 121.toCInt()

public val SC_XOPEN_STREAMS: CInt = 122.toCInt()

public val SC_XOPEN_UNIX: CInt = 123.toCInt()

public val SC_XOPEN_UUCP: CInt = 124.toCInt()

public val SC_XOPEN_VERSION: CInt = 125.toCInt()

public val SC_BC_BASE_MAX: CInt = 129.toCInt()

public val SC_BC_DIM_MAX: CInt = 130.toCInt()

public val SC_BC_SCALE_MAX: CInt = 131.toCInt()

public val SC_BC_STRING_MAX: CInt = 132.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 133.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 134.toCInt()

public val SC_LINE_MAX: CInt = 135.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 136.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 137.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 138.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 139.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 140.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 141.toCInt()

public val SC_RE_DUP_MAX: CInt = 142.toCInt()

public val PTHREAD_STACK_MIN: SizeT = 8192u.toUsize()

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() =
        PthreadRwlockT(
            flags = 0u,
            owner = -1,
            lockSem = 0,
            lockCount = 0,
            readerCount = 0,
            writerCount = 0,
            waiters =
                run {
                    val repeatElem0 = MutPtr(0L)
                    List(2) { repeatElem0 }
                },
        )

public val PTHREAD_MUTEX_DEFAULT: CInt = 0.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 2.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 3.toCInt()

public val FIOCLEX: CUlong = 0u.toCUlong()

// Note(haiku): does not exist on Haiku!
public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOCK_NONBLOCK: CInt = 0x00040000.toCInt()

public val SOCK_CLOEXEC: CInt = 0x00080000.toCInt()

public val SOL_SOCKET: CInt = -1.toCInt()

public val SO_ACCEPTCONN: CInt = 0x00000001.toCInt()

public val SO_BROADCAST: CInt = 0x00000002.toCInt()

public val SO_DEBUG: CInt = 0x00000004.toCInt()

public val SO_DONTROUTE: CInt = 0x00000008.toCInt()

public val SO_KEEPALIVE: CInt = 0x00000010.toCInt()

public val SO_OOBINLINE: CInt = 0x00000020.toCInt()

public val SO_REUSEADDR: CInt = 0x00000040.toCInt()

public val SO_REUSEPORT: CInt = 0x00000080.toCInt()

public val SO_USELOOPBACK: CInt = 0x00000100.toCInt()

public val SO_LINGER: CInt = 0x00000200.toCInt()

public val SO_SNDBUF: CInt = 0x40000001.toCInt()

public val SO_SNDLOWAT: CInt = 0x40000002.toCInt()

public val SO_SNDTIMEO: CInt = 0x40000003.toCInt()

public val SO_RCVBUF: CInt = 0x40000004.toCInt()

public val SO_RCVLOWAT: CInt = 0x40000005.toCInt()

public val SO_RCVTIMEO: CInt = 0x40000006.toCInt()

public val SO_ERROR: CInt = 0x40000007.toCInt()

public val SO_TYPE: CInt = 0x40000008.toCInt()

public val SO_NONBLOCK: CInt = 0x40000009.toCInt()

public val SO_BINDTODEVICE: CInt = 0x4000000a.toCInt()

public val SO_PEERCRED: CInt = 0x4000000b.toCInt()

public val SCM_RIGHTS: CInt = 0x01.toCInt()

public val SOMAXCONN: CInt = 32.toCInt()

public val NI_MAXHOST: SizeT = 1025u.toUsize()

public val WNOHANG: CInt = 0x01.toCInt()

public val WUNTRACED: CInt = 0x02.toCInt()

public val WCONTINUED: CInt = 0x04.toCInt()

public val WEXITED: CInt = 0x08.toCInt()

public val WSTOPPED: CInt = 0x10.toCInt()

public val WNOWAIT: CInt = 0x20.toCInt()

// siCode values for SIGBUS signal
public val BUS_ADRALN: CInt = 40.toCInt()

public val BUS_ADRERR: CInt = 41.toCInt()

public val BUS_OBJERR: CInt = 42.toCInt()

// siCode values for SIGCHLD signal
public val CLD_EXITED: CInt = 60.toCInt()

public val CLD_KILLED: CInt = 61.toCInt()

public val CLD_DUMPED: CInt = 62.toCInt()

public val CLD_TRAPPED: CInt = 63.toCInt()

public val CLD_STOPPED: CInt = 64.toCInt()

public val CLD_CONTINUED: CInt = 65.toCInt()

public val P_ALL: IdtypeT = 0.toCInt()

public val P_PID: IdtypeT = 1.toCInt()

public val P_PGID: IdtypeT = 2.toCInt()

public val UTIME_OMIT: CLong = 1000000001.toCLong()

public val UTIME_NOW: CLong = 1000000000.toCLong()

public val VINTR: Usize = 0u.toUsize()

public val VQUIT: Usize = 1u.toUsize()

public val VERASE: Usize = 2u.toUsize()

public val VKILL: Usize = 3u.toUsize()

public val VEOF: Usize = 4u.toUsize()

public val VEOL: Usize = 5u.toUsize()

public val VMIN: Usize = 4u.toUsize()

public val VTIME: Usize = 5u.toUsize()

public val VEOL2: Usize = 6u.toUsize()

public val VSWTCH: Usize = 7u.toUsize()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val IGNBRK: TcflagT = 0x01u.toCUint()

public val BRKINT: TcflagT = 0x02u.toCUint()

public val IGNPAR: TcflagT = 0x04u.toCUint()

public val PARMRK: TcflagT = 0x08u.toCUint()

public val INPCK: TcflagT = 0x10u.toCUint()

public val ISTRIP: TcflagT = 0x20u.toCUint()

public val INLCR: TcflagT = 0x40u.toCUint()

public val IGNCR: TcflagT = 0x80u.toCUint()

public val ICRNL: TcflagT = 0x100u.toCUint()

public val IUCLC: TcflagT = 0x200u.toCUint()

public val IXON: TcflagT = 0x400u.toCUint()

public val IXANY: TcflagT = 0x800u.toCUint()

public val IXOFF: TcflagT = 0x1000u.toCUint()

public val OPOST: TcflagT = 0x00000001u.toCUint()

public val OLCUC: TcflagT = 0x00000002u.toCUint()

public val ONLCR: TcflagT = 0x00000004u.toCUint()

public val OCRNL: TcflagT = 0x00000008u.toCUint()

public val ONOCR: TcflagT = 0x00000010u.toCUint()

public val ONLRET: TcflagT = 0x00000020u.toCUint()

public val OFILL: TcflagT = 0x00000040u.toCUint()

public val OFDEL: TcflagT = 0x00000080u.toCUint()

public val NLDLY: TcflagT = 0x00000100u.toCUint()

public val NL0: TcflagT = 0x00000000u.toCUint()

public val NL1: TcflagT = 0x00000100u.toCUint()

public val CRDLY: TcflagT = 0x00000600u.toCUint()

public val CR0: TcflagT = 0x00000000u.toCUint()

public val CR1: TcflagT = 0x00000200u.toCUint()

public val CR2: TcflagT = 0x00000400u.toCUint()

public val CR3: TcflagT = 0x00000600u.toCUint()

public val TABDLY: TcflagT = 0x00001800u.toCUint()

public val TAB0: TcflagT = 0x00000000u.toCUint()

public val TAB1: TcflagT = 0x00000800u.toCUint()

public val TAB2: TcflagT = 0x00001000u.toCUint()

public val TAB3: TcflagT = 0x00001800u.toCUint()

public val BSDLY: TcflagT = 0x00002000u.toCUint()

public val BS0: TcflagT = 0x00000000u.toCUint()

public val BS1: TcflagT = 0x00002000u.toCUint()

public val VTDLY: TcflagT = 0x00004000u.toCUint()

public val VT0: TcflagT = 0x00000000u.toCUint()

public val VT1: TcflagT = 0x00004000u.toCUint()

public val FFDLY: TcflagT = 0x00008000u.toCUint()

public val FF0: TcflagT = 0x00000000u.toCUint()

public val FF1: TcflagT = 0x00008000u.toCUint()

public val CSIZE: TcflagT = 0x00000020u.toCUint()

public val CS5: TcflagT = 0x00000000u.toCUint()

public val CS6: TcflagT = 0x00000000u.toCUint()

public val CS7: TcflagT = 0x00000000u.toCUint()

public val CS8: TcflagT = 0x00000020u.toCUint()

public val CSTOPB: TcflagT = 0x00000040u.toCUint()

public val CREAD: TcflagT = 0x00000080u.toCUint()

public val PARENB: TcflagT = 0x00000100u.toCUint()

public val PARODD: TcflagT = 0x00000200u.toCUint()

public val HUPCL: TcflagT = 0x00000400u.toCUint()

public val CLOCAL: TcflagT = 0x00000800u.toCUint()

public val XLOBLK: TcflagT = 0x00001000u.toCUint()

public val CTSFLOW: TcflagT = 0x00002000u.toCUint()

public val RTSFLOW: TcflagT = 0x00004000u.toCUint()

public val CRTSCTS: TcflagT = RTSFLOW or CTSFLOW

public val ISIG: TcflagT = 0x00000001u.toCUint()

public val ICANON: TcflagT = 0x00000002u.toCUint()

public val XCASE: TcflagT = 0x00000004u.toCUint()

public val ECHO: TcflagT = 0x00000008u.toCUint()

public val ECHOE: TcflagT = 0x00000010u.toCUint()

public val ECHOK: TcflagT = 0x00000020u.toCUint()

public val ECHONL: TcflagT = 0x00000040u.toCUint()

public val NOFLSH: TcflagT = 0x00000080u.toCUint()

public val TOSTOP: TcflagT = 0x00000100u.toCUint()

public val IEXTEN: TcflagT = 0x00000200u.toCUint()

public val ECHOCTL: TcflagT = 0x00000400u.toCUint()

public val ECHOPRT: TcflagT = 0x00000800u.toCUint()

public val ECHOKE: TcflagT = 0x00001000u.toCUint()

public val FLUSHO: TcflagT = 0x00002000u.toCUint()

public val PENDIN: TcflagT = 0x00004000u.toCUint()

public val TCGB_CTS: CInt = 0x01.toCInt()

public val TCGB_DSR: CInt = 0x02.toCInt()

public val TCGB_RI: CInt = 0x04.toCInt()

public val TCGB_DCD: CInt = 0x08.toCInt()

public val TIOCM_CTS: CInt = TCGB_CTS

public val TIOCM_CD: CInt = TCGB_DCD

public val TIOCM_CAR: CInt = TCGB_DCD

public val TIOCM_RI: CInt = TCGB_RI

public val TIOCM_RNG: CInt = TCGB_RI

public val TIOCM_DSR: CInt = TCGB_DSR

public val TIOCM_DTR: CInt = 0x10.toCInt()

public val TIOCM_RTS: CInt = 0x20.toCInt()

public val B0: SpeedT = 0x00u.toCUchar()

public val B50: SpeedT = 0x01u.toCUchar()

public val B75: SpeedT = 0x02u.toCUchar()

public val B110: SpeedT = 0x03u.toCUchar()

public val B134: SpeedT = 0x04u.toCUchar()

public val B150: SpeedT = 0x05u.toCUchar()

public val B200: SpeedT = 0x06u.toCUchar()

public val B300: SpeedT = 0x07u.toCUchar()

public val B600: SpeedT = 0x08u.toCUchar()

public val B1200: SpeedT = 0x09u.toCUchar()

public val B1800: SpeedT = 0x0Au.toCUchar()

public val B2400: SpeedT = 0x0Bu.toCUchar()

public val B4800: SpeedT = 0x0Cu.toCUchar()

public val B9600: SpeedT = 0x0Du.toCUchar()

public val B19200: SpeedT = 0x0Eu.toCUchar()

public val B38400: SpeedT = 0x0Fu.toCUchar()

public val B57600: SpeedT = 0x10u.toCUchar()

public val B115200: SpeedT = 0x11u.toCUchar()

public val B230400: SpeedT = 0x12u.toCUchar()

public val B31250: SpeedT = 0x13u.toCUchar()

public val TCSANOW: CInt = 0x01.toCInt()

public val TCSADRAIN: CInt = 0x02.toCInt()

public val TCSAFLUSH: CInt = 0x04.toCInt()

public val TCOOFF: CInt = 0x01.toCInt()

public val TCOON: CInt = 0x02.toCInt()

public val TCIOFF: CInt = 0x04.toCInt()

public val TCION: CInt = 0x08.toCInt()

public val TCIFLUSH: CInt = 0x01.toCInt()

public val TCOFLUSH: CInt = 0x02.toCInt()

public val TCIOFLUSH: CInt = 0x03.toCInt()

public val TCGETA: CUlong = 0x8000u.toCUlong()

public val TCSETA: CUlong = TCGETA + 1u.toCUlong()

public val TCSETAF: CUlong = TCGETA + 2u.toCUlong()

public val TCSETAW: CUlong = TCGETA + 3u.toCUlong()

public val TCSBRK: CUlong = TCGETA + 5u.toCUlong()

public val TCFLSH: CUlong = TCGETA + 6u.toCUlong()

public val TCXONC: CUlong = TCGETA + 7u.toCUlong()

public val TCGETBITS: CUlong = TCGETA + 9u.toCUlong()

public val TCSETDTR: CUlong = TCGETA + 10u.toCUlong()

public val TCSETRTS: CUlong = TCGETA + 11u.toCUlong()

public val TIOCGWINSZ: CUlong = TCGETA + 12u.toCUlong()

public val TIOCSWINSZ: CUlong = TCGETA + 13u.toCUlong()

public val TIOCGPGRP: CUlong = TCGETA + 15u.toCUlong()

public val TIOCSPGRP: CUlong = TCGETA + 16u.toCUlong()

public val TIOCSCTTY: CUlong = TCGETA + 17u.toCUlong()

public val TIOCMGET: CUlong = TCGETA + 18u.toCUlong()

public val TIOCMSET: CUlong = TCGETA + 19u.toCUlong()

public val TIOCSBRK: CUlong = TCGETA + 20u.toCUlong()

public val TIOCCBRK: CUlong = TCGETA + 21u.toCUlong()

public val TIOCMBIS: CUlong = TCGETA + 22u.toCUlong()

public val TIOCMBIC: CUlong = TCGETA + 23u.toCUlong()

public val TIOCGSID: CUlong = TCGETA + 24u.toCUlong()

public val TIOCOUTQ: CUlong = TCGETA + 25u.toCUlong()

public val TIOCEXCL: CUlong = TCGETA + 26u.toCUlong()

public val TIOCNXCL: CUlong = TCGETA + 27u.toCUlong()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

// utmpx entry types
public val EMPTY: CShort = 0.toCShort()

public val BOOT_TIME: CShort = 1.toCShort()

public val OLD_TIME: CShort = 2.toCShort()

public val NEW_TIME: CShort = 3.toCShort()

public val USER_PROCESS: CShort = 4.toCShort()

public val INIT_PROCESS: CShort = 5.toCShort()

public val LOGIN_PROCESS: CShort = 6.toCShort()

public val DEAD_PROCESS: CShort = 7.toCShort()

public val LOG_PID: CInt = 1.toCInt() shl 12

public val LOG_CONS: CInt = 2.toCInt() shl 12

public val LOG_ODELAY: CInt = 4.toCInt() shl 12

public val LOG_NDELAY: CInt = 8.toCInt() shl 12

public val LOG_SERIAL: CInt = 16.toCInt() shl 12

public val LOG_PERROR: CInt = 32.toCInt() shl 12

public val LOG_NOWAIT: CInt = 64.toCInt() shl 12

// spawn.h
// DIFF(main): changed to `cShort` in f62eb023ab
public val POSIX_SPAWN_RESETIDS: CInt = 0x01.toCInt()

public val POSIX_SPAWN_SETPGROUP: CInt = 0x02.toCInt()

public val POSIX_SPAWN_SETSIGDEF: CInt = 0x10.toCInt()

public val POSIX_SPAWN_SETSIGMASK: CInt = 0x20.toCInt()

public val POSIX_SPAWN_SETSID: CInt = 0x40.toCInt()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(flags = 0u, lock = 0, unused = 0, owner = -1, ownerCount = 0)

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(flags = 0u, unused = 0, mutex = MutPtr(0L), waiterCount = 0, lock = 0)
