@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.fuchsia

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// PUB_CONST
public val INT_MIN: CInt = -2147483648L.toCInt()

public val INT_MAX: CInt = 2147483647.toCInt()

public val SIG_DFL: SighandlerT = 0.toUsize()

public val SIG_IGN: SighandlerT = 1.toUsize()

public val SIG_ERR: SighandlerT = (0.inv()).toUsize()

public val DT_UNKNOWN: UByte = 0u.toUByte()

public val DT_FIFO: UByte = 1u.toUByte()

public val DT_CHR: UByte = 2u.toUByte()

public val DT_DIR: UByte = 4u.toUByte()

public val DT_BLK: UByte = 6u.toUByte()

public val DT_REG: UByte = 8u.toUByte()

public val DT_LNK: UByte = 10u.toUByte()

public val DT_SOCK: UByte = 12u.toUByte()

public val FD_CLOEXEC: CInt = 0x1.toCInt()

public val USRQUOTA: CInt = 0.toCInt()

public val GRPQUOTA: CInt = 1.toCInt()

public val SIGIOT: CInt = 6.toCInt()

public val S_ISUID: ModeT = 2048u

public val S_ISGID: ModeT = 1024u

public val S_ISVTX: ModeT = 512u

public val IF_NAMESIZE: SizeT = 16u.toUsize()

public val IFNAMSIZ: SizeT = IF_NAMESIZE

public val LOG_EMERG: CInt = 0.toCInt()

public val LOG_ALERT: CInt = 1.toCInt()

public val LOG_CRIT: CInt = 2.toCInt()

public val LOG_ERR: CInt = 3.toCInt()

public val LOG_WARNING: CInt = 4.toCInt()

public val LOG_NOTICE: CInt = 5.toCInt()

public val LOG_INFO: CInt = 6.toCInt()

public val LOG_DEBUG: CInt = 7.toCInt()

public val LOG_KERN: CInt = 0.toCInt()

public val LOG_USER: CInt = 1.toCInt() shl 3

public val LOG_MAIL: CInt = 2.toCInt() shl 3

public val LOG_DAEMON: CInt = 3.toCInt() shl 3

public val LOG_AUTH: CInt = 4.toCInt() shl 3

public val LOG_SYSLOG: CInt = 5.toCInt() shl 3

public val LOG_LPR: CInt = 6.toCInt() shl 3

public val LOG_NEWS: CInt = 7.toCInt() shl 3

public val LOG_UUCP: CInt = 8.toCInt() shl 3

public val LOG_LOCAL0: CInt = 16.toCInt() shl 3

public val LOG_LOCAL1: CInt = 17.toCInt() shl 3

public val LOG_LOCAL2: CInt = 18.toCInt() shl 3

public val LOG_LOCAL3: CInt = 19.toCInt() shl 3

public val LOG_LOCAL4: CInt = 20.toCInt() shl 3

public val LOG_LOCAL5: CInt = 21.toCInt() shl 3

public val LOG_LOCAL6: CInt = 22.toCInt() shl 3

public val LOG_LOCAL7: CInt = 23.toCInt() shl 3

public val LOG_PID: CInt = 0x01.toCInt()

public val LOG_CONS: CInt = 0x02.toCInt()

public val LOG_ODELAY: CInt = 0x04.toCInt()

public val LOG_NDELAY: CInt = 0x08.toCInt()

public val LOG_NOWAIT: CInt = 0x10.toCInt()

public val LOG_PRIMASK: CInt = 7.toCInt()

public val LOG_FACMASK: CInt = 0x3f8.toCInt()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val PRIO_MIN: CInt = -20.toCInt()

public val PRIO_MAX: CInt = 20.toCInt()

public val IPPROTO_ICMP: CInt = 1.toCInt()

public val IPPROTO_ICMPV6: CInt = 58.toCInt()

public val IPPROTO_TCP: CInt = 6.toCInt()

public val IPPROTO_UDP: CInt = 17.toCInt()

public val IPPROTO_IP: CInt = 0.toCInt()

public val IPPROTO_IPV6: CInt = 41.toCInt()

public val INADDR_LOOPBACK: InAddrT = 2130706433u

public val INADDR_ANY: InAddrT = 0u

public val INADDR_BROADCAST: InAddrT = 4294967295u

public val INADDR_NONE: InAddrT = 4294967295u

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val RAND_MAX: CInt = 2147483647.toCInt()

public val EOF: CInt by lazy {
    -1.toCInt()
}

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val IOFBF: CInt = 0.toCInt()

public val IONBF: CInt = 2.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val F_DUPFD: CInt = 0.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

// Linux-specific fcntls
public val F_SETLEASE: CInt = 1024.toCInt()

public val F_GETLEASE: CInt = 1025.toCInt()

public val F_NOTIFY: CInt = 1026.toCInt()

public val F_CANCELLK: CInt = 1029.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 1030.toCInt()

public val F_SETPIPE_SZ: CInt = 1031.toCInt()

public val F_GETPIPE_SZ: CInt = 1032.toCInt()

public val F_ADD_SEALS: CInt = 1033.toCInt()

public val F_GET_SEALS: CInt = 1034.toCInt()

public val F_SEAL_SEAL: CInt = 0x0001.toCInt()

public val F_SEAL_SHRINK: CInt = 0x0002.toCInt()

public val F_SEAL_GROW: CInt = 0x0004.toCInt()

public val F_SEAL_WRITE: CInt = 0x0008.toCInt()

// Note(#235): Include file sealing fcntls once we have a way to verify them.
public val SIGTRAP: CInt = 5.toCInt()

public val PTHREAD_CREATE_JOINABLE: CInt = 0.toCInt()

public val PTHREAD_CREATE_DETACHED: CInt = 1.toCInt()

public val CLOCK_REALTIME: ClockidT = 0.toCInt()

public val CLOCK_MONOTONIC: ClockidT = 1.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 2.toCInt()

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 3.toCInt()

public val CLOCK_MONOTONIC_RAW: ClockidT = 4.toCInt()

public val CLOCK_REALTIME_COARSE: ClockidT = 5.toCInt()

public val CLOCK_MONOTONIC_COARSE: ClockidT = 6.toCInt()

public val CLOCK_BOOTTIME: ClockidT = 7.toCInt()

public val CLOCK_REALTIME_ALARM: ClockidT = 8.toCInt()

public val CLOCK_BOOTTIME_ALARM: ClockidT = 9.toCInt()

public val CLOCK_SGI_CYCLE: ClockidT = 10.toCInt()

public val CLOCK_TAI: ClockidT = 11.toCInt()

public val TIMER_ABSTIME: CInt = 1.toCInt()

public val RLIMIT_CPU: CInt = 0.toCInt()

public val RLIMIT_FSIZE: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_STACK: CInt = 3.toCInt()

public val RLIMIT_CORE: CInt = 4.toCInt()

public val RLIMIT_LOCKS: CInt = 10.toCInt()

public val RLIMIT_SIGPENDING: CInt = 11.toCInt()

public val RLIMIT_MSGQUEUE: CInt = 12.toCInt()

public val RLIMIT_NICE: CInt = 13.toCInt()

public val RLIMIT_RTPRIO: CInt = 14.toCInt()

public val RUSAGE_SELF: CInt = 0.toCInt()

public val O_RDONLY: CInt = 0.toCInt()

public val O_WRONLY: CInt = 1.toCInt()

public val O_RDWR: CInt = 2.toCInt()

public val S_IFIFO: ModeT = 4096u

public val S_IFCHR: ModeT = 8192u

public val S_IFBLK: ModeT = 24576u

public val S_IFDIR: ModeT = 16384u

public val S_IFREG: ModeT = 32768u

public val S_IFLNK: ModeT = 40960u

public val S_IFSOCK: ModeT = 49152u

public val S_IFMT: ModeT = 61440u

public val S_IRWXU: ModeT = 448u

public val S_IXUSR: ModeT = 64u

public val S_IWUSR: ModeT = 128u

public val S_IRUSR: ModeT = 256u

public val S_IRWXG: ModeT = 56u

public val S_IXGRP: ModeT = 8u

public val S_IWGRP: ModeT = 16u

public val S_IRGRP: ModeT = 32u

public val S_IRWXO: ModeT = 7u

public val S_IXOTH: ModeT = 1u

public val S_IWOTH: ModeT = 2u

public val S_IROTH: ModeT = 4u

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val PROT_NONE: CInt = 0.toCInt()

public val PROT_READ: CInt = 1.toCInt()

public val PROT_WRITE: CInt = 2.toCInt()

public val PROT_EXEC: CInt = 4.toCInt()

public val LC_CTYPE: CInt = 0.toCInt()

public val LC_NUMERIC: CInt = 1.toCInt()

public val LC_TIME: CInt = 2.toCInt()

public val LC_COLLATE: CInt = 3.toCInt()

public val LC_MONETARY: CInt = 4.toCInt()

public val LC_MESSAGES: CInt = 5.toCInt()

public val LC_ALL: CInt = 6.toCInt()

public val LC_CTYPE_MASK: CInt by lazy {
    1.toCInt() shl LC_CTYPE.toInt()
}

public val LC_NUMERIC_MASK: CInt by lazy {
    1.toCInt() shl LC_NUMERIC.toInt()
}

public val LC_TIME_MASK: CInt by lazy {
    1.toCInt() shl LC_TIME.toInt()
}

public val LC_COLLATE_MASK: CInt by lazy {
    1.toCInt() shl LC_COLLATE.toInt()
}

public val LC_MONETARY_MASK: CInt by lazy {
    1.toCInt() shl LC_MONETARY.toInt()
}

public val LC_MESSAGES_MASK: CInt by lazy {
    1.toCInt() shl LC_MESSAGES.toInt()
}

// LC_ALL_MASK defined per platform
public val MAP_FILE: CInt = 0x0000.toCInt()

public val MAP_SHARED: CInt = 0x0001.toCInt()

public val MAP_PRIVATE: CInt = 0x0002.toCInt()

public val MAP_FIXED: CInt = 0x0010.toCInt()

public val MAP_FAILED: MutPtr by lazy {
    MutPtr((0.inv()).toLong())
}

// MS_ flags for msync(2)
public val MS_ASYNC: CInt = 0x0001.toCInt()

public val MS_INVALIDATE: CInt = 0x0002.toCInt()

public val MS_SYNC: CInt = 0x0004.toCInt()

// MS_ flags for mount(2)
public val MS_RDONLY: CUlong = 0x01u.toCUlong()

public val MS_NOSUID: CUlong = 0x02u.toCUlong()

public val MS_NODEV: CUlong = 0x04u.toCUlong()

public val MS_NOEXEC: CUlong = 0x08u.toCUlong()

public val MS_SYNCHRONOUS: CUlong = 0x10u.toCUlong()

public val MS_REMOUNT: CUlong = 0x20u.toCUlong()

public val MS_MANDLOCK: CUlong = 0x40u.toCUlong()

public val MS_DIRSYNC: CUlong = 0x80u.toCUlong()

public val MS_NOATIME: CUlong = 0x0400u.toCUlong()

public val MS_NODIRATIME: CUlong = 0x0800u.toCUlong()

public val MS_BIND: CUlong = 0x1000u.toCUlong()

public val MS_MOVE: CUlong = 0x2000u.toCUlong()

public val MS_REC: CUlong = 0x4000u.toCUlong()

public val MS_SILENT: CUlong = 0x8000u.toCUlong()

public val MS_POSIXACL: CUlong = 0x010000u.toCUlong()

public val MS_UNBINDABLE: CUlong = 0x020000u.toCUlong()

public val MS_PRIVATE: CUlong = 0x040000u.toCUlong()

public val MS_SLAVE: CUlong = 0x080000u.toCUlong()

public val MS_SHARED: CUlong = 0x100000u.toCUlong()

public val MS_RELATIME: CUlong = 0x200000u.toCUlong()

public val MS_KERNMOUNT: CUlong = 0x400000u.toCUlong()

public val MS_I_VERSION: CUlong = 0x800000u.toCUlong()

public val MS_STRICTATIME: CUlong = 0x1000000u.toCUlong()

public val MS_ACTIVE: CUlong = 0x40000000u.toCUlong()

public val MS_NOUSER: CUlong = 0x80000000u.toCUlong()

public val MS_MGC_VAL: CUlong = 0xc0ed0000u.toCUlong()

public val MS_MGC_MSK: CUlong = 0xffff0000u.toCUlong()

public val MS_RMT_MASK: CUlong = 0x800051u.toCUlong()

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

public val ENOTBLK: CInt = 15.toCInt()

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

public val EWOULDBLOCK: CInt = EAGAIN

public val SCM_RIGHTS: CInt = 0x01.toCInt()

public val SCM_CREDENTIALS: CInt = 0x02.toCInt()

public val PROT_GROWSDOWN: CInt = 0x1000000.toCInt()

public val PROT_GROWSUP: CInt = 0x2000000.toCInt()

public val MAP_TYPE: CInt = 0x000f.toCInt()

public val MADV_NORMAL: CInt = 0.toCInt()

public val MADV_RANDOM: CInt = 1.toCInt()

public val MADV_SEQUENTIAL: CInt = 2.toCInt()

public val MADV_WILLNEED: CInt = 3.toCInt()

public val MADV_DONTNEED: CInt = 4.toCInt()

public val MADV_FREE: CInt = 8.toCInt()

public val MADV_REMOVE: CInt = 9.toCInt()

public val MADV_DONTFORK: CInt = 10.toCInt()

public val MADV_DOFORK: CInt = 11.toCInt()

public val MADV_MERGEABLE: CInt = 12.toCInt()

public val MADV_UNMERGEABLE: CInt = 13.toCInt()

public val MADV_HUGEPAGE: CInt = 14.toCInt()

public val MADV_NOHUGEPAGE: CInt = 15.toCInt()

public val MADV_DONTDUMP: CInt = 16.toCInt()

public val MADV_DODUMP: CInt = 17.toCInt()

public val MADV_HWPOISON: CInt = 100.toCInt()

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val IFF_UP: CInt = 0x1.toCInt()

public val IFF_BROADCAST: CInt = 0x2.toCInt()

public val IFF_DEBUG: CInt = 0x4.toCInt()

public val IFF_LOOPBACK: CInt = 0x8.toCInt()

public val IFF_POINTOPOINT: CInt = 0x10.toCInt()

public val IFF_NOTRAILERS: CInt = 0x20.toCInt()

public val IFF_RUNNING: CInt = 0x40.toCInt()

public val IFF_NOARP: CInt = 0x80.toCInt()

public val IFF_PROMISC: CInt = 0x100.toCInt()

public val IFF_ALLMULTI: CInt = 0x200.toCInt()

public val IFF_MASTER: CInt = 0x400.toCInt()

public val IFF_SLAVE: CInt = 0x800.toCInt()

public val IFF_MULTICAST: CInt = 0x1000.toCInt()

public val IFF_PORTSEL: CInt = 0x2000.toCInt()

public val IFF_AUTOMEDIA: CInt = 0x4000.toCInt()

public val IFF_DYNAMIC: CInt = 0x8000.toCInt()

public val IFF_TUN: CInt = 0x0001.toCInt()

public val IFF_TAP: CInt = 0x0002.toCInt()

public val IFF_NO_PI: CInt = 0x1000.toCInt()

public val SOL_IP: CInt = 0.toCInt()

public val SOL_TCP: CInt = 6.toCInt()

public val SOL_UDP: CInt = 17.toCInt()

public val SOL_IPV6: CInt = 41.toCInt()

public val SOL_ICMPV6: CInt = 58.toCInt()

public val SOL_RAW: CInt = 255.toCInt()

public val SOL_DECNET: CInt = 261.toCInt()

public val SOL_X25: CInt = 262.toCInt()

public val SOL_PACKET: CInt = 263.toCInt()

public val SOL_ATM: CInt = 264.toCInt()

public val SOL_AAL: CInt = 265.toCInt()

public val SOL_IRDA: CInt = 266.toCInt()

public val SOL_NETBEUI: CInt = 267.toCInt()

public val SOL_LLC: CInt = 268.toCInt()

public val SOL_DCCP: CInt = 269.toCInt()

public val SOL_NETLINK: CInt = 270.toCInt()

public val SOL_TIPC: CInt = 271.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_UNIX: CInt = 1.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

public val AF_INET: CInt = 2.toCInt()

public val AF_AX25: CInt = 3.toCInt()

public val AF_IPX: CInt = 4.toCInt()

public val AF_APPLETALK: CInt = 5.toCInt()

public val AF_NETROM: CInt = 6.toCInt()

public val AF_BRIDGE: CInt = 7.toCInt()

public val AF_ATMPVC: CInt = 8.toCInt()

public val AF_X25: CInt = 9.toCInt()

public val AF_INET6: CInt = 10.toCInt()

public val AF_ROSE: CInt = 11.toCInt()

public val AF_DE_CNET: CInt = 12.toCInt()

public val AF_NETBEUI: CInt = 13.toCInt()

public val AF_SECURITY: CInt = 14.toCInt()

public val AF_KEY: CInt = 15.toCInt()

public val AF_NETLINK: CInt = 16.toCInt()

public val AF_ROUTE: CInt by lazy {
    AF_NETLINK
}

public val AF_PACKET: CInt = 17.toCInt()

public val AF_ASH: CInt = 18.toCInt()

public val AF_ECONET: CInt = 19.toCInt()

public val AF_ATMSVC: CInt = 20.toCInt()

public val AF_RDS: CInt = 21.toCInt()

public val AF_SNA: CInt = 22.toCInt()

public val AF_IRDA: CInt = 23.toCInt()

public val AF_PPPOX: CInt = 24.toCInt()

public val AF_WANPIPE: CInt = 25.toCInt()

public val AF_LLC: CInt = 26.toCInt()

public val AF_CAN: CInt = 29.toCInt()

public val AF_TIPC: CInt = 30.toCInt()

public val AF_BLUETOOTH: CInt = 31.toCInt()

public val AF_IUCV: CInt = 32.toCInt()

public val AF_RXRPC: CInt = 33.toCInt()

public val AF_ISDN: CInt = 34.toCInt()

public val AF_PHONET: CInt = 35.toCInt()

public val AF_IEEE802154: CInt = 36.toCInt()

public val AF_CAIF: CInt = 37.toCInt()

public val AF_ALG: CInt = 38.toCInt()

public val PF_UNSPEC: CInt by lazy {
    AF_UNSPEC
}

public val PF_UNIX: CInt by lazy {
    AF_UNIX
}

public val PF_LOCAL: CInt by lazy {
    AF_LOCAL
}

public val PF_INET: CInt by lazy {
    AF_INET
}

public val PF_AX25: CInt by lazy {
    AF_AX25
}

public val PF_IPX: CInt by lazy {
    AF_IPX
}

public val PF_APPLETALK: CInt by lazy {
    AF_APPLETALK
}

public val PF_NETROM: CInt by lazy {
    AF_NETROM
}

public val PF_BRIDGE: CInt by lazy {
    AF_BRIDGE
}

public val PF_ATMPVC: CInt by lazy {
    AF_ATMPVC
}

public val PF_X25: CInt by lazy {
    AF_X25
}

public val PF_INET6: CInt by lazy {
    AF_INET6
}

public val PF_ROSE: CInt by lazy {
    AF_ROSE
}

public val PF_DE_CNET: CInt by lazy {
    AF_DE_CNET
}

public val PF_NETBEUI: CInt by lazy {
    AF_NETBEUI
}

public val PF_SECURITY: CInt by lazy {
    AF_SECURITY
}

public val PF_KEY: CInt by lazy {
    AF_KEY
}

public val PF_NETLINK: CInt by lazy {
    AF_NETLINK
}

public val PF_ROUTE: CInt by lazy {
    AF_ROUTE
}

public val PF_PACKET: CInt by lazy {
    AF_PACKET
}

public val PF_ASH: CInt by lazy {
    AF_ASH
}

public val PF_ECONET: CInt by lazy {
    AF_ECONET
}

public val PF_ATMSVC: CInt by lazy {
    AF_ATMSVC
}

public val PF_RDS: CInt by lazy {
    AF_RDS
}

public val PF_SNA: CInt by lazy {
    AF_SNA
}

public val PF_IRDA: CInt by lazy {
    AF_IRDA
}

public val PF_PPPOX: CInt by lazy {
    AF_PPPOX
}

public val PF_WANPIPE: CInt by lazy {
    AF_WANPIPE
}

public val PF_LLC: CInt by lazy {
    AF_LLC
}

public val PF_CAN: CInt by lazy {
    AF_CAN
}

public val PF_TIPC: CInt by lazy {
    AF_TIPC
}

public val PF_BLUETOOTH: CInt by lazy {
    AF_BLUETOOTH
}

public val PF_IUCV: CInt by lazy {
    AF_IUCV
}

public val PF_RXRPC: CInt by lazy {
    AF_RXRPC
}

public val PF_ISDN: CInt by lazy {
    AF_ISDN
}

public val PF_PHONET: CInt by lazy {
    AF_PHONET
}

public val PF_IEEE802154: CInt by lazy {
    AF_IEEE802154
}

public val PF_CAIF: CInt by lazy {
    AF_CAIF
}

public val PF_ALG: CInt by lazy {
    AF_ALG
}

public val SOMAXCONN: CInt = 128.toCInt()

public val MSG_OOB: CInt = 1.toCInt()

public val MSG_PEEK: CInt = 2.toCInt()

public val MSG_DONTROUTE: CInt = 4.toCInt()

public val MSG_CTRUNC: CInt = 8.toCInt()

public val MSG_TRUNC: CInt = 0x20.toCInt()

public val MSG_DONTWAIT: CInt = 0x40.toCInt()

public val MSG_EOR: CInt = 0x80.toCInt()

public val MSG_WAITALL: CInt = 0x100.toCInt()

public val MSG_FIN: CInt = 0x200.toCInt()

public val MSG_SYN: CInt = 0x400.toCInt()

public val MSG_CONFIRM: CInt = 0x800.toCInt()

public val MSG_RST: CInt = 0x1000.toCInt()

public val MSG_ERRQUEUE: CInt = 0x2000.toCInt()

public val MSG_NOSIGNAL: CInt = 0x4000.toCInt()

public val MSG_MORE: CInt = 0x8000.toCInt()

public val MSG_WAITFORONE: CInt = 0x10000.toCInt()

public val MSG_FASTOPEN: CInt = 0x20000000.toCInt()

public val MSG_CMSG_CLOEXEC: CInt = 0x40000000.toCInt()

public val SO_TIMESTAMP: CInt = 29.toCInt()

public val SCM_TIMESTAMP: CInt by lazy {
    SO_TIMESTAMP
}

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val IP_TOS: CInt = 1.toCInt()

public val IP_TTL: CInt = 2.toCInt()

public val IP_HDRINCL: CInt = 3.toCInt()

public val IP_RECVTOS: CInt = 13.toCInt()

public val IP_FREEBIND: CInt = 15.toCInt()

public val IP_TRANSPARENT: CInt = 19.toCInt()

public val IP_MULTICAST_IF: CInt = 32.toCInt()

public val IP_MULTICAST_TTL: CInt = 33.toCInt()

public val IP_MULTICAST_LOOP: CInt = 34.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 35.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 36.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 16.toCInt()

public val IPV6_MULTICAST_IF: CInt = 17.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 18.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 19.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 20.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 21.toCInt()

public val IPV6_V6ONLY: CInt = 26.toCInt()

public val IPV6_RECVPKTINFO: CInt = 49.toCInt()

public val IPV6_RECVTCLASS: CInt = 66.toCInt()

public val IPV6_TCLASS: CInt = 67.toCInt()

public val TCP_NODELAY: CInt = 1.toCInt()

public val TCP_MAXSEG: CInt = 2.toCInt()

public val TCP_CORK: CInt = 3.toCInt()

public val TCP_KEEPIDLE: CInt = 4.toCInt()

public val TCP_KEEPINTVL: CInt = 5.toCInt()

public val TCP_KEEPCNT: CInt = 6.toCInt()

public val TCP_SYNCNT: CInt = 7.toCInt()

public val TCP_LINGER2: CInt = 8.toCInt()

public val TCP_DEFER_ACCEPT: CInt = 9.toCInt()

public val TCP_WINDOW_CLAMP: CInt = 10.toCInt()

public val TCP_INFO: CInt = 11.toCInt()

public val TCP_QUICKACK: CInt = 12.toCInt()

public val TCP_CONGESTION: CInt = 13.toCInt()

public val SO_DEBUG: CInt = 1.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

public val SS_ONSTACK: CInt = 1.toCInt()

public val SS_DISABLE: CInt = 2.toCInt()

public val PATH_MAX: CInt = 4096.toCInt()

public val FD_SETSIZE: Usize = 1024u.toUsize()

public val EPOLLIN: CInt = 0x1.toCInt()

public val EPOLLPRI: CInt = 0x2.toCInt()

public val EPOLLOUT: CInt = 0x4.toCInt()

public val EPOLLRDNORM: CInt = 0x40.toCInt()

public val EPOLLRDBAND: CInt = 0x80.toCInt()

public val EPOLLWRNORM: CInt = 0x100.toCInt()

public val EPOLLWRBAND: CInt = 0x200.toCInt()

public val EPOLLMSG: CInt = 0x400.toCInt()

public val EPOLLERR: CInt = 0x8.toCInt()

public val EPOLLHUP: CInt = 0x10.toCInt()

public val EPOLLET: CInt = 0x80000000L.toCInt()

public val EPOLL_CTL_ADD: CInt = 1.toCInt()

public val EPOLL_CTL_MOD: CInt = 3.toCInt()

public val EPOLL_CTL_DEL: CInt = 2.toCInt()

public val MNT_DETACH: CInt = 0x2.toCInt()

public val MNT_EXPIRE: CInt = 0x4.toCInt()

public val Q_GETFMT: CInt = 0x800004.toCInt()

public val Q_GETINFO: CInt = 0x800005.toCInt()

public val Q_SETINFO: CInt = 0x800006.toCInt()

public val QIF_BLIMITS: UInt = 1u

public val QIF_SPACE: UInt = 2u

public val QIF_ILIMITS: UInt = 4u

public val QIF_INODES: UInt = 8u

public val QIF_BTIME: UInt = 16u

public val QIF_ITIME: UInt = 32u

public val QIF_LIMITS: UInt = 5u

public val QIF_USAGE: UInt = 10u

public val QIF_TIMES: UInt = 48u

public val QIF_ALL: UInt = 63u

public val MNT_FORCE: CInt = 0x1.toCInt()

public val Q_SYNC: CInt = 0x800001.toCInt()

public val Q_QUOTAON: CInt = 0x800002.toCInt()

public val Q_QUOTAOFF: CInt = 0x800003.toCInt()

public val Q_GETQUOTA: CInt = 0x800007.toCInt()

public val Q_SETQUOTA: CInt = 0x800008.toCInt()

public val TCIOFF: CInt = 2.toCInt()

public val TCION: CInt = 3.toCInt()

public val TCOOFF: CInt = 0.toCInt()

public val TCOON: CInt = 1.toCInt()

public val TCIFLUSH: CInt = 0.toCInt()

public val TCOFLUSH: CInt = 1.toCInt()

public val TCIOFLUSH: CInt = 2.toCInt()

public val NL0: CInt = 0x00000000.toCInt()

public val NL1: CInt = 0x00000100.toCInt()

public val TAB0: CInt = 0x00000000.toCInt()

public val CR0: CInt = 0x00000000.toCInt()

public val FF0: CInt = 0x00000000.toCInt()

public val BS0: CInt = 0x00000000.toCInt()

public val VT0: CInt = 0x00000000.toCInt()

public val VERASE: Usize = 2u.toUsize()

public val VKILL: Usize = 3u.toUsize()

public val VINTR: Usize = 0u.toUsize()

public val VQUIT: Usize = 1u.toUsize()

public val VLNEXT: Usize = 15u.toUsize()

public val IGNBRK: TcflagT = 0x00000001u.toCUint()

public val BRKINT: TcflagT = 0x00000002u.toCUint()

public val IGNPAR: TcflagT = 0x00000004u.toCUint()

public val PARMRK: TcflagT = 0x00000008u.toCUint()

public val INPCK: TcflagT = 0x00000010u.toCUint()

public val ISTRIP: TcflagT = 0x00000020u.toCUint()

public val INLCR: TcflagT = 0x00000040u.toCUint()

public val IGNCR: TcflagT = 0x00000080u.toCUint()

public val ICRNL: TcflagT = 0x00000100u.toCUint()

public val IXANY: TcflagT = 0x00000800u.toCUint()

public val IMAXBEL: TcflagT = 0x00002000u.toCUint()

public val OPOST: TcflagT = 0x1u.toCUint()

public val CS5: TcflagT = 0x00000000u.toCUint()

public val CRTSCTS: TcflagT = 0x80000000u.toCUint()

public val ECHO: TcflagT = 0x00000008u.toCUint()

public val OCRNL: TcflagT = 8u.toCUint()

public val ONOCR: TcflagT = 16u.toCUint()

public val ONLRET: TcflagT = 32u.toCUint()

public val OFILL: TcflagT = 64u.toCUint()

public val OFDEL: TcflagT = 128u.toCUint()

public val CLONE_VM: CInt = 0x100.toCInt()

public val CLONE_FS: CInt = 0x200.toCInt()

public val CLONE_FILES: CInt = 0x400.toCInt()

public val CLONE_SIGHAND: CInt = 0x800.toCInt()

public val CLONE_PTRACE: CInt = 0x2000.toCInt()

public val CLONE_VFORK: CInt = 0x4000.toCInt()

public val CLONE_PARENT: CInt = 0x8000.toCInt()

public val CLONE_THREAD: CInt = 0x10000.toCInt()

public val CLONE_NEWNS: CInt = 0x20000.toCInt()

public val CLONE_SYSVSEM: CInt = 0x40000.toCInt()

public val CLONE_SETTLS: CInt = 0x80000.toCInt()

public val CLONE_PARENT_SETTID: CInt = 0x100000.toCInt()

public val CLONE_CHILD_CLEARTID: CInt = 0x200000.toCInt()

public val CLONE_DETACHED: CInt = 0x400000.toCInt()

public val CLONE_UNTRACED: CInt = 0x800000.toCInt()

public val CLONE_CHILD_SETTID: CInt = 0x01000000.toCInt()

public val CLONE_NEWUTS: CInt = 0x04000000.toCInt()

public val CLONE_NEWIPC: CInt = 0x08000000.toCInt()

public val CLONE_NEWUSER: CInt = 0x10000000.toCInt()

public val CLONE_NEWPID: CInt = 0x20000000.toCInt()

public val CLONE_NEWNET: CInt = 0x40000000.toCInt()

public val CLONE_IO: CInt = 0x80000000L.toCInt()

public val CLONE_NEWCGROUP: CInt = 0x02000000.toCInt()

public val WNOHANG: CInt = 0x00000001.toCInt()

public val WUNTRACED: CInt = 0x00000002.toCInt()

public val WSTOPPED: CInt by lazy {
    WUNTRACED
}

public val WEXITED: CInt = 0x00000004.toCInt()

public val WCONTINUED: CInt = 0x00000008.toCInt()

public val WNOWAIT: CInt = 0x01000000.toCInt()

// Options set using PTRACE_SETOPTIONS.
public val PTRACE_O_TRACESYSGOOD: CInt = 0x00000001.toCInt()

public val PTRACE_O_TRACEFORK: CInt = 0x00000002.toCInt()

public val PTRACE_O_TRACEVFORK: CInt = 0x00000004.toCInt()

public val PTRACE_O_TRACECLONE: CInt = 0x00000008.toCInt()

public val PTRACE_O_TRACEEXEC: CInt = 0x00000010.toCInt()

public val PTRACE_O_TRACEVFORKDONE: CInt = 0x00000020.toCInt()

public val PTRACE_O_TRACEEXIT: CInt = 0x00000040.toCInt()

public val PTRACE_O_TRACESECCOMP: CInt = 0x00000080.toCInt()

public val PTRACE_O_EXITKILL: CInt = 0x00100000.toCInt()

public val PTRACE_O_SUSPEND_SECCOMP: CInt = 0x00200000.toCInt()

public val PTRACE_O_MASK: CInt = 0x003000ff.toCInt()

// Wait extended result codes for the above trace options.
public val PTRACE_EVENT_FORK: CInt = 1.toCInt()

public val PTRACE_EVENT_VFORK: CInt = 2.toCInt()

public val PTRACE_EVENT_CLONE: CInt = 3.toCInt()

public val PTRACE_EVENT_EXEC: CInt = 4.toCInt()

public val PTRACE_EVENT_VFORK_DONE: CInt = 5.toCInt()

public val PTRACE_EVENT_EXIT: CInt = 6.toCInt()

public val PTRACE_EVENT_SECCOMP: CInt = 7.toCInt()

// PTRACE_EVENT_STOP was added to glibc in 2.26
// pub const PTRACE_EVENT_STOP: cInt = 128;
public val WNOTHREAD: CInt = 0x20000000.toCInt()

public val WALL: CInt = 0x40000000.toCInt()

public val WCLONE: CInt = 0x80000000L.toCInt()

public val SPLICE_F_MOVE: CUint = 0x01u.toCUint()

public val SPLICE_F_NONBLOCK: CUint = 0x02u.toCUint()

public val SPLICE_F_MORE: CUint = 0x04u.toCUint()

public val SPLICE_F_GIFT: CUint = 0x08u.toCUint()

public val RTLD_LOCAL: CInt = 0.toCInt()

public val RTLD_LAZY: CInt = 1.toCInt()

public val POSIX_FADV_NORMAL: CInt = 0.toCInt()

public val POSIX_FADV_RANDOM: CInt = 1.toCInt()

public val POSIX_FADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_FADV_WILLNEED: CInt = 3.toCInt()

public val AT_FDCWD: CInt by lazy {
    -100.toCInt()
}

public val AT_SYMLINK_NOFOLLOW: CInt = 0x100.toCInt()

public val AT_REMOVEDIR: CInt = 0x200.toCInt()

public val AT_EACCESS: CInt = 0x200.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x400.toCInt()

public val AT_NO_AUTOMOUNT: CInt = 0x800.toCInt()

public val AT_EMPTY_PATH: CInt = 0x1000.toCInt()

public val LOG_CRON: CInt by lazy {
    9.toCInt() shl 3
}

public val LOG_AUTHPRIV: CInt by lazy {
    10.toCInt() shl 3
}

public val LOG_FTP: CInt by lazy {
    11.toCInt() shl 3
}

public val LOG_PERROR: CInt = 0x20.toCInt()

public val PIPE_BUF: Usize = 4096u.toUsize()

public val SI_LOAD_SHIFT: CUint = 16u.toCUint()

public val CLD_EXITED: CInt = 1.toCInt()

public val CLD_KILLED: CInt = 2.toCInt()

public val CLD_DUMPED: CInt = 3.toCInt()

public val CLD_TRAPPED: CInt = 4.toCInt()

public val CLD_STOPPED: CInt = 5.toCInt()

public val CLD_CONTINUED: CInt = 6.toCInt()

public val SIGEV_SIGNAL: CInt = 0.toCInt()

public val SIGEV_NONE: CInt = 1.toCInt()

public val SIGEV_THREAD: CInt = 2.toCInt()

public val P_ALL: IdtypeT = 0u.toCUint()

public val P_PID: IdtypeT = 1u.toCUint()

public val P_PGID: IdtypeT = 2u.toCUint()

public val UTIME_OMIT: CLong = 1073741822.toCLong()

public val UTIME_NOW: CLong = 1073741823.toCLong()

public val POLLIN: CShort = 0x1.toCShort()

public val POLLPRI: CShort = 0x2.toCShort()

public val POLLOUT: CShort = 0x4.toCShort()

public val POLLERR: CShort = 0x8.toCShort()

public val POLLHUP: CShort = 0x10.toCShort()

public val POLLNVAL: CShort = 0x20.toCShort()

public val POLLRDNORM: CShort = 0x040.toCShort()

public val POLLRDBAND: CShort = 0x080.toCShort()

public val ABDAY_1: NlItem = 0x20000.toCInt()

public val ABDAY_2: NlItem = 0x20001.toCInt()

public val ABDAY_3: NlItem = 0x20002.toCInt()

public val ABDAY_4: NlItem = 0x20003.toCInt()

public val ABDAY_5: NlItem = 0x20004.toCInt()

public val ABDAY_6: NlItem = 0x20005.toCInt()

public val ABDAY_7: NlItem = 0x20006.toCInt()

public val DAY_1: NlItem = 0x20007.toCInt()

public val DAY_2: NlItem = 0x20008.toCInt()

public val DAY_3: NlItem = 0x20009.toCInt()

public val DAY_4: NlItem = 0x2000A.toCInt()

public val DAY_5: NlItem = 0x2000B.toCInt()

public val DAY_6: NlItem = 0x2000C.toCInt()

public val DAY_7: NlItem = 0x2000D.toCInt()

public val ABMON_1: NlItem = 0x2000E.toCInt()

public val ABMON_2: NlItem = 0x2000F.toCInt()

public val ABMON_3: NlItem = 0x20010.toCInt()

public val ABMON_4: NlItem = 0x20011.toCInt()

public val ABMON_5: NlItem = 0x20012.toCInt()

public val ABMON_6: NlItem = 0x20013.toCInt()

public val ABMON_7: NlItem = 0x20014.toCInt()

public val ABMON_8: NlItem = 0x20015.toCInt()

public val ABMON_9: NlItem = 0x20016.toCInt()

public val ABMON_10: NlItem = 0x20017.toCInt()

public val ABMON_11: NlItem = 0x20018.toCInt()

public val ABMON_12: NlItem = 0x20019.toCInt()

public val MON_1: NlItem = 0x2001A.toCInt()

public val MON_2: NlItem = 0x2001B.toCInt()

public val MON_3: NlItem = 0x2001C.toCInt()

public val MON_4: NlItem = 0x2001D.toCInt()

public val MON_5: NlItem = 0x2001E.toCInt()

public val MON_6: NlItem = 0x2001F.toCInt()

public val MON_7: NlItem = 0x20020.toCInt()

public val MON_8: NlItem = 0x20021.toCInt()

public val MON_9: NlItem = 0x20022.toCInt()

public val MON_10: NlItem = 0x20023.toCInt()

public val MON_11: NlItem = 0x20024.toCInt()

public val MON_12: NlItem = 0x20025.toCInt()

public val AM_STR: NlItem = 0x20026.toCInt()

public val PM_STR: NlItem = 0x20027.toCInt()

public val D_T_FMT: NlItem = 0x20028.toCInt()

public val D_FMT: NlItem = 0x20029.toCInt()

public val T_FMT: NlItem = 0x2002A.toCInt()

public val T_FMT_AMPM: NlItem = 0x2002B.toCInt()

public val ERA: NlItem = 0x2002C.toCInt()

public val ERA_D_FMT: NlItem = 0x2002E.toCInt()

public val ALT_DIGITS: NlItem = 0x2002F.toCInt()

public val ERA_D_T_FMT: NlItem = 0x20030.toCInt()

public val ERA_T_FMT: NlItem = 0x20031.toCInt()

public val CODESET: NlItem = 14.toCInt()

public val CRNCYSTR: NlItem = 0x4000F.toCInt()

public val RUSAGE_THREAD: CInt = 1.toCInt()

public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val RADIXCHAR: NlItem = 0x10000.toCInt()

public val THOUSEP: NlItem = 0x10001.toCInt()

public val YESEXPR: NlItem = 0x50000.toCInt()

public val NOEXPR: NlItem = 0x50001.toCInt()

public val YESSTR: NlItem = 0x50002.toCInt()

public val NOSTR: NlItem = 0x50003.toCInt()

public val FILENAME_MAX: CUint = 4096u.toCUint()

public val L_TMPNAM: CUint = 20u.toCUint()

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

public val SC_ARG_MAX: CInt = 0.toCInt()

public val SC_CHILD_MAX: CInt = 1.toCInt()

public val SC_CLK_TCK: CInt = 2.toCInt()

public val SC_NGROUPS_MAX: CInt = 3.toCInt()

public val SC_OPEN_MAX: CInt = 4.toCInt()

public val SC_STREAM_MAX: CInt = 5.toCInt()

public val SC_TZNAME_MAX: CInt = 6.toCInt()

public val SC_JOB_CONTROL: CInt = 7.toCInt()

public val SC_SAVED_IDS: CInt = 8.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 9.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 10.toCInt()

public val SC_TIMERS: CInt = 11.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 12.toCInt()

public val SC_PRIORITIZED_IO: CInt = 13.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 14.toCInt()

public val SC_FSYNC: CInt = 15.toCInt()

public val SC_MAPPED_FILES: CInt = 16.toCInt()

public val SC_MEMLOCK: CInt = 17.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 18.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 19.toCInt()

public val SC_MESSAGE_PASSING: CInt = 20.toCInt()

public val SC_SEMAPHORES: CInt = 21.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 22.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 23.toCInt()

public val SC_AIO_MAX: CInt = 24.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 25.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 26.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 27.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 28.toCInt()

public val SC_VERSION: CInt = 29.toCInt()

public val SC_PAGESIZE: CInt = 30.toCInt()

public val SC_PAGE_SIZE: CInt = SC_PAGESIZE

public val SC_RTSIG_MAX: CInt = 31.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 32.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 33.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 34.toCInt()

public val SC_TIMER_MAX: CInt = 35.toCInt()

public val SC_BC_BASE_MAX: CInt = 36.toCInt()

public val SC_BC_DIM_MAX: CInt = 37.toCInt()

public val SC_BC_SCALE_MAX: CInt = 38.toCInt()

public val SC_BC_STRING_MAX: CInt = 39.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 40.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 42.toCInt()

public val SC_LINE_MAX: CInt = 43.toCInt()

public val SC_RE_DUP_MAX: CInt = 44.toCInt()

public val SC_2_VERSION: CInt = 46.toCInt()

public val SC_2_C_BIND: CInt = 47.toCInt()

public val SC_2_C_DEV: CInt = 48.toCInt()

public val SC_2_FORT_DEV: CInt = 49.toCInt()

public val SC_2_FORT_RUN: CInt = 50.toCInt()

public val SC_2_SW_DEV: CInt = 51.toCInt()

public val SC_2_LOCALEDEF: CInt = 52.toCInt()

public val SC_UIO_MAXIOV: CInt = 60.toCInt()

public val SC_IOV_MAX: CInt = 60.toCInt()

public val SC_THREADS: CInt = 67.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 68.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 69.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 70.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 71.toCInt()

public val SC_TTY_NAME_MAX: CInt = 72.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 73.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 74.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 75.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 76.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 77.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 78.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 79.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 80.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 81.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 82.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 83.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 84.toCInt()

public val SC_PHYS_PAGES: CInt = 85.toCInt()

public val SC_AVPHYS_PAGES: CInt = 86.toCInt()

public val SC_ATEXIT_MAX: CInt = 87.toCInt()

public val SC_PASS_MAX: CInt = 88.toCInt()

public val SC_XOPEN_VERSION: CInt = 89.toCInt()

public val SC_XOPEN_XCU_VERSION: CInt = 90.toCInt()

public val SC_XOPEN_UNIX: CInt = 91.toCInt()

public val SC_XOPEN_CRYPT: CInt = 92.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 93.toCInt()

public val SC_XOPEN_SHM: CInt = 94.toCInt()

public val SC_2_CHAR_TERM: CInt = 95.toCInt()

public val SC_2_UPE: CInt = 97.toCInt()

public val SC_XOPEN_XPG2: CInt = 98.toCInt()

public val SC_XOPEN_XPG3: CInt = 99.toCInt()

public val SC_XOPEN_XPG4: CInt = 100.toCInt()

public val SC_NZERO: CInt = 109.toCInt()

public val SC_XBS5_ILP32_OFF32: CInt = 125.toCInt()

public val SC_XBS5_ILP32_OFFBIG: CInt = 126.toCInt()

public val SC_XBS5_LP64_OFF64: CInt = 127.toCInt()

public val SC_XBS5_LPBIG_OFFBIG: CInt = 128.toCInt()

public val SC_XOPEN_LEGACY: CInt = 129.toCInt()

public val SC_XOPEN_REALTIME: CInt = 130.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 131.toCInt()

public val SC_ADVISORY_INFO: CInt = 132.toCInt()

public val SC_BARRIERS: CInt = 133.toCInt()

public val SC_CLOCK_SELECTION: CInt = 137.toCInt()

public val SC_CPUTIME: CInt = 138.toCInt()

public val SC_THREAD_CPUTIME: CInt = 139.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 149.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 153.toCInt()

public val SC_SPIN_LOCKS: CInt = 154.toCInt()

public val SC_REGEXP: CInt = 155.toCInt()

public val SC_SHELL: CInt = 157.toCInt()

public val SC_SPAWN: CInt = 159.toCInt()

public val SC_SPORADIC_SERVER: CInt = 160.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 161.toCInt()

public val SC_TIMEOUTS: CInt = 164.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 165.toCInt()

public val SC_2_PBS: CInt = 168.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 169.toCInt()

public val SC_2_PBS_LOCATE: CInt = 170.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 171.toCInt()

public val SC_2_PBS_TRACK: CInt = 172.toCInt()

public val SC_SYMLOOP_MAX: CInt = 173.toCInt()

public val SC_STREAMS: CInt = 174.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 175.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 176.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 177.toCInt()

public val SC_V6_LP64_OFF64: CInt = 178.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 179.toCInt()

public val SC_HOST_NAME_MAX: CInt = 180.toCInt()

public val SC_TRACE: CInt = 181.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 182.toCInt()

public val SC_TRACE_INHERIT: CInt = 183.toCInt()

public val SC_TRACE_LOG: CInt = 184.toCInt()

public val SC_IPV6: CInt = 235.toCInt()

public val SC_RAW_SOCKETS: CInt = 236.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 237.toCInt()

public val SC_V7_ILP32_OFFBIG: CInt = 238.toCInt()

public val SC_V7_LP64_OFF64: CInt = 239.toCInt()

public val SC_V7_LPBIG_OFFBIG: CInt = 240.toCInt()

public val SC_SS_REPL_MAX: CInt = 241.toCInt()

public val SC_TRACE_EVENT_NAME_MAX: CInt = 242.toCInt()

public val SC_TRACE_NAME_MAX: CInt = 243.toCInt()

public val SC_TRACE_SYS_MAX: CInt = 244.toCInt()

public val SC_TRACE_USER_EVENT_MAX: CInt = 245.toCInt()

public val SC_XOPEN_STREAMS: CInt = 246.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 247.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 248.toCInt()

public val RLIM_INFINITY: RlimT = (0u.toCUlonglong()).inv()

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY

public val GLOB_ERR: CInt = 1.toCInt() shl 0

public val GLOB_MARK: CInt = 1.toCInt() shl 1

public val GLOB_NOSORT: CInt = 1.toCInt() shl 2

public val GLOB_DOOFFS: CInt = 1.toCInt() shl 3

public val GLOB_NOCHECK: CInt = 1.toCInt() shl 4

public val GLOB_APPEND: CInt = 1.toCInt() shl 5

public val GLOB_NOESCAPE: CInt = 1.toCInt() shl 6

public val GLOB_NOSPACE: CInt = 1.toCInt()

public val GLOB_ABORTED: CInt = 2.toCInt()

public val GLOB_NOMATCH: CInt = 3.toCInt()

public val POSIX_MADV_NORMAL: CInt = 0.toCInt()

public val POSIX_MADV_RANDOM: CInt = 1.toCInt()

public val POSIX_MADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_MADV_WILLNEED: CInt = 3.toCInt()

public val S_IEXEC: ModeT = 64u

public val S_IWRITE: ModeT = 128u

public val S_IREAD: ModeT = 256u

public val F_LOCK: CInt = 1.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val IFF_LOWER_UP: CInt = 0x10000.toCInt()

public val IFF_DORMANT: CInt = 0x20000.toCInt()

public val IFF_ECHO: CInt = 0x40000.toCInt()

public val ST_RDONLY: CUlong = 1u.toCUlong()

public val ST_NOSUID: CUlong = 2u.toCUlong()

public val ST_NODEV: CUlong = 4u.toCUlong()

public val ST_NOEXEC: CUlong = 8u.toCUlong()

public val ST_SYNCHRONOUS: CUlong = 16u.toCUlong()

public val ST_MANDLOCK: CUlong = 64u.toCUlong()

public val ST_WRITE: CUlong = 128u.toCUlong()

public val ST_APPEND: CUlong = 256u.toCUlong()

public val ST_IMMUTABLE: CUlong = 512u.toCUlong()

public val ST_NOATIME: CUlong = 1024u.toCUlong()

public val ST_NODIRATIME: CUlong = 2048u.toCUlong()

public val RTLD_NEXT: MutPtr = MutPtr((-1L))

public val RTLD_NODELETE: CInt = 0x1000.toCInt()

public val RTLD_NOW: CInt = 0x2.toCInt()

public val TCP_MD5SIG: CInt = 14.toCInt()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(size = UByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex()) { 0u.toUByte() })

public val SIZEOF_PTHREAD_COND_T: Usize = 48u.toUsize()

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(size = UByteArray(SIZEOF_PTHREAD_COND_T.toIndex()) { 0u.toUByte() })

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(size = UByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex()) { 0u.toUByte() })

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_NORMAL

public val PTHREAD_PROCESS_PRIVATE: CInt = 0.toCInt()

public val PTHREAD_PROCESS_SHARED: CInt = 1.toCInt()

public val RENAME_NOREPLACE: CInt = 1.toCInt()

public val RENAME_EXCHANGE: CInt = 2.toCInt()

public val RENAME_WHITEOUT: CInt = 4.toCInt()

public val SCHED_OTHER: CInt = 0.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val SCHED_BATCH: CInt = 3.toCInt()

public val SCHED_IDLE: CInt = 5.toCInt()

// netinet/in.h
// NOTE: These are in addition to the constants defined in src/unix/mod.rs
// IPPROTO_IP defined in src/unix/mod.rs

/**
 * Hop-by-hop option header
 */
public val IPPROTO_HOPOPTS: CInt = 0.toCInt()

// IPPROTO_ICMP defined in src/unix/mod.rs

/**
 * group mgmt protocol
 */
public val IPPROTO_IGMP: CInt = 2.toCInt()

/**
 * for compatibility
 */
public val IPPROTO_IPIP: CInt = 4.toCInt()

// IPPROTO_TCP defined in src/unix/mod.rs

/**
 * exterior gateway protocol
 */
public val IPPROTO_EGP: CInt = 8.toCInt()

/**
 * pup
 */
public val IPPROTO_PUP: CInt = 12.toCInt()

// IPPROTO_UDP defined in src/unix/mod.rs

/**
 * xns idp
 */
public val IPPROTO_IDP: CInt = 22.toCInt()

/**
 * tp-4 w/ class negotiation
 */
public val IPPROTO_TP: CInt = 29.toCInt()

/**
 * DCCP
 */
public val IPPROTO_DCCP: CInt = 33.toCInt()

// IPPROTO_IPV6 defined in src/unix/mod.rs

/**
 * IP6 routing header
 */
public val IPPROTO_ROUTING: CInt = 43.toCInt()

/**
 * IP6 fragmentation header
 */
public val IPPROTO_FRAGMENT: CInt = 44.toCInt()

/**
 * resource reservation
 */
public val IPPROTO_RSVP: CInt = 46.toCInt()

/**
 * General Routing Encap.
 */
public val IPPROTO_GRE: CInt = 47.toCInt()

/**
 * IP6 Encap Sec. Payload
 */
public val IPPROTO_ESP: CInt = 50.toCInt()

/**
 * IP6 Auth Header
 */
public val IPPROTO_AH: CInt = 51.toCInt()

// IPPROTO_ICMPV6 defined in src/unix/mod.rs

/**
 * IP6 no next header
 */
public val IPPROTO_NONE: CInt = 59.toCInt()

/**
 * IP6 destination option
 */
public val IPPROTO_DSTOPTS: CInt = 60.toCInt()

public val IPPROTO_MTP: CInt = 92.toCInt()

public val IPPROTO_BEETPH: CInt = 94.toCInt()

/**
 * encapsulation header
 */
public val IPPROTO_ENCAP: CInt = 98.toCInt()

/**
 * Protocol indep. multicast
 */
public val IPPROTO_PIM: CInt = 103.toCInt()

/**
 * IP Payload Comp. Protocol
 */
public val IPPROTO_COMP: CInt = 108.toCInt()

/**
 * SCTP
 */
public val IPPROTO_SCTP: CInt = 132.toCInt()

public val IPPROTO_MH: CInt = 135.toCInt()

public val IPPROTO_UDPLITE: CInt = 136.toCInt()

public val IPPROTO_MPLS: CInt = 137.toCInt()

/**
 * raw IP packet
 */
public val IPPROTO_RAW: CInt = 255.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

public val AF_IB: CInt = 27.toCInt()

public val AF_MPLS: CInt = 28.toCInt()

public val AF_NFC: CInt = 39.toCInt()

public val AF_VSOCK: CInt = 40.toCInt()

public val PF_IB: CInt = AF_IB

public val PF_MPLS: CInt = AF_MPLS

public val PF_NFC: CInt = AF_NFC

public val PF_VSOCK: CInt = AF_VSOCK

// System V IPC
public val IPC_PRIVATE: KeyT = 0.toCInt()

public val IPC_CREAT: CInt = 512.toCInt()

public val IPC_EXCL: CInt = 1024.toCInt()

public val IPC_NOWAIT: CInt = 2048.toCInt()

public val IPC_RMID: CInt = 0.toCInt()

public val IPC_SET: CInt = 1.toCInt()

public val IPC_STAT: CInt = 2.toCInt()

public val IPC_INFO: CInt = 3.toCInt()

public val MSG_STAT: CInt = 11.toCInt()

public val MSG_INFO: CInt = 12.toCInt()

public val MSG_NOERROR: CInt = 4096.toCInt()

public val MSG_EXCEPT: CInt = 8192.toCInt()

public val MSG_COPY: CInt = 16384.toCInt()

public val SHM_R: CInt = 256.toCInt()

public val SHM_W: CInt = 128.toCInt()

public val SHM_RDONLY: CInt = 4096.toCInt()

public val SHM_RND: CInt = 8192.toCInt()

public val SHM_REMAP: CInt = 16384.toCInt()

public val SHM_EXEC: CInt = 32768.toCInt()

public val SHM_LOCK: CInt = 11.toCInt()

public val SHM_UNLOCK: CInt = 12.toCInt()

public val SHM_HUGETLB: CInt = 2048.toCInt()

public val SHM_NORESERVE: CInt = 4096.toCInt()

public val EPOLLRDHUP: CInt = 0x2000.toCInt()

public val EPOLLEXCLUSIVE: CInt = 0x10000000.toCInt()

public val EPOLLONESHOT: CInt = 0x40000000.toCInt()

public val QFMT_VFS_OLD: CInt = 1.toCInt()

public val QFMT_VFS_V0: CInt = 2.toCInt()

public val QFMT_VFS_V1: CInt = 4.toCInt()

public val EFD_SEMAPHORE: CInt = 0x1.toCInt()

public val LOG_NFACILITIES: CInt = 24.toCInt()

public val RB_AUTOBOOT: CInt = (0x01234567u.toInt()).toCInt()

public val RB_HALT_SYSTEM: CInt = (0xcdef0123u.toInt()).toCInt()

public val RB_ENABLE_CAD: CInt = (0x89abcdefu.toInt()).toCInt()

public val RB_DISABLE_CAD: CInt = (0x00000000u.toInt()).toCInt()

public val RB_POWER_OFF: CInt = (0x4321fedcu.toInt()).toCInt()

public val RB_SW_SUSPEND: CInt = (0xd000fce2u.toInt()).toCInt()

public val RB_KEXEC: CInt = (0x45584543u.toInt()).toCInt()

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

public val EAI_FAMILY: CInt = -6.toCInt()

public val EAI_SOCKTYPE: CInt = -7.toCInt()

public val EAI_SERVICE: CInt = -8.toCInt()

public val EAI_MEMORY: CInt = -10.toCInt()

public val EAI_OVERFLOW: CInt = -12.toCInt()

public val NI_NUMERICHOST: CInt = 1.toCInt()

public val NI_NUMERICSERV: CInt = 2.toCInt()

public val NI_NOFQDN: CInt = 4.toCInt()

public val NI_NAMEREQD: CInt = 8.toCInt()

public val NI_DGRAM: CInt = 16.toCInt()

public val SYNC_FILE_RANGE_WAIT_BEFORE: CUint = 1u.toCUint()

public val SYNC_FILE_RANGE_WRITE: CUint = 2u.toCUint()

public val SYNC_FILE_RANGE_WAIT_AFTER: CUint = 4u.toCUint()

public val EAI_SYSTEM: CInt = -11.toCInt()

public val AIO_CANCELED: CInt = 0.toCInt()

public val AIO_NOTCANCELED: CInt = 1.toCInt()

public val AIO_ALLDONE: CInt = 2.toCInt()

public val LIO_READ: CInt = 0.toCInt()

public val LIO_WRITE: CInt = 1.toCInt()

public val LIO_NOP: CInt = 2.toCInt()

public val LIO_WAIT: CInt = 0.toCInt()

public val LIO_NOWAIT: CInt = 1.toCInt()

public val MREMAP_MAYMOVE: CInt = 1.toCInt()

public val MREMAP_FIXED: CInt = 2.toCInt()

public val PR_SET_PDEATHSIG: CInt = 1.toCInt()

public val PR_GET_PDEATHSIG: CInt = 2.toCInt()

public val PR_GET_DUMPABLE: CInt = 3.toCInt()

public val PR_SET_DUMPABLE: CInt = 4.toCInt()

public val PR_GET_UNALIGN: CInt = 5.toCInt()

public val PR_SET_UNALIGN: CInt = 6.toCInt()

public val PR_UNALIGN_NOPRINT: CInt = 1.toCInt()

public val PR_UNALIGN_SIGBUS: CInt = 2.toCInt()

public val PR_GET_KEEPCAPS: CInt = 7.toCInt()

public val PR_SET_KEEPCAPS: CInt = 8.toCInt()

public val PR_GET_FPEMU: CInt = 9.toCInt()

public val PR_SET_FPEMU: CInt = 10.toCInt()

public val PR_FPEMU_NOPRINT: CInt = 1.toCInt()

public val PR_FPEMU_SIGFPE: CInt = 2.toCInt()

public val PR_GET_FPEXC: CInt = 11.toCInt()

public val PR_SET_FPEXC: CInt = 12.toCInt()

public val PR_FP_EXC_SW_ENABLE: CInt = 0x80.toCInt()

public val PR_FP_EXC_DIV: CInt = 0x010000.toCInt()

public val PR_FP_EXC_OVF: CInt = 0x020000.toCInt()

public val PR_FP_EXC_UND: CInt = 0x040000.toCInt()

public val PR_FP_EXC_RES: CInt = 0x080000.toCInt()

public val PR_FP_EXC_INV: CInt = 0x100000.toCInt()

public val PR_FP_EXC_DISABLED: CInt = 0.toCInt()

public val PR_FP_EXC_NONRECOV: CInt = 1.toCInt()

public val PR_FP_EXC_ASYNC: CInt = 2.toCInt()

public val PR_FP_EXC_PRECISE: CInt = 3.toCInt()

public val PR_GET_TIMING: CInt = 13.toCInt()

public val PR_SET_TIMING: CInt = 14.toCInt()

public val PR_TIMING_STATISTICAL: CInt = 0.toCInt()

public val PR_TIMING_TIMESTAMP: CInt = 1.toCInt()

public val PR_SET_NAME: CInt = 15.toCInt()

public val PR_GET_NAME: CInt = 16.toCInt()

public val PR_GET_ENDIAN: CInt = 19.toCInt()

public val PR_SET_ENDIAN: CInt = 20.toCInt()

public val PR_ENDIAN_BIG: CInt = 0.toCInt()

public val PR_ENDIAN_LITTLE: CInt = 1.toCInt()

public val PR_ENDIAN_PPC_LITTLE: CInt = 2.toCInt()

public val PR_GET_SECCOMP: CInt = 21.toCInt()

public val PR_SET_SECCOMP: CInt = 22.toCInt()

public val PR_CAPBSET_READ: CInt = 23.toCInt()

public val PR_CAPBSET_DROP: CInt = 24.toCInt()

public val PR_GET_TSC: CInt = 25.toCInt()

public val PR_SET_TSC: CInt = 26.toCInt()

public val PR_TSC_ENABLE: CInt = 1.toCInt()

public val PR_TSC_SIGSEGV: CInt = 2.toCInt()

public val PR_GET_SECUREBITS: CInt = 27.toCInt()

public val PR_SET_SECUREBITS: CInt = 28.toCInt()

public val PR_SET_TIMERSLACK: CInt = 29.toCInt()

public val PR_GET_TIMERSLACK: CInt = 30.toCInt()

public val PR_TASK_PERF_EVENTS_DISABLE: CInt = 31.toCInt()

public val PR_TASK_PERF_EVENTS_ENABLE: CInt = 32.toCInt()

public val PR_MCE_KILL: CInt = 33.toCInt()

public val PR_MCE_KILL_CLEAR: CInt = 0.toCInt()

public val PR_MCE_KILL_SET: CInt = 1.toCInt()

public val PR_MCE_KILL_LATE: CInt = 0.toCInt()

public val PR_MCE_KILL_EARLY: CInt = 1.toCInt()

public val PR_MCE_KILL_DEFAULT: CInt = 2.toCInt()

public val PR_MCE_KILL_GET: CInt = 34.toCInt()

public val PR_SET_MM: CInt = 35.toCInt()

public val PR_SET_MM_START_CODE: CInt = 1.toCInt()

public val PR_SET_MM_END_CODE: CInt = 2.toCInt()

public val PR_SET_MM_START_DATA: CInt = 3.toCInt()

public val PR_SET_MM_END_DATA: CInt = 4.toCInt()

public val PR_SET_MM_START_STACK: CInt = 5.toCInt()

public val PR_SET_MM_START_BRK: CInt = 6.toCInt()

public val PR_SET_MM_BRK: CInt = 7.toCInt()

public val PR_SET_MM_ARG_START: CInt = 8.toCInt()

public val PR_SET_MM_ARG_END: CInt = 9.toCInt()

public val PR_SET_MM_ENV_START: CInt = 10.toCInt()

public val PR_SET_MM_ENV_END: CInt = 11.toCInt()

public val PR_SET_MM_AUXV: CInt = 12.toCInt()

public val PR_SET_MM_EXE_FILE: CInt = 13.toCInt()

public val PR_SET_MM_MAP: CInt = 14.toCInt()

public val PR_SET_MM_MAP_SIZE: CInt = 15.toCInt()

public val PR_SET_PTRACER: CInt = 0x59616d61.toCInt()

public val PR_SET_PTRACER_ANY: CUlong = 0xffffffffffffffffuL.toCUlong()

public val PR_SET_CHILD_SUBREAPER: CInt = 36.toCInt()

public val PR_GET_CHILD_SUBREAPER: CInt = 37.toCInt()

public val PR_SET_NO_NEW_PRIVS: CInt = 38.toCInt()

public val PR_GET_NO_NEW_PRIVS: CInt = 39.toCInt()

public val PR_GET_TID_ADDRESS: CInt = 40.toCInt()

public val PR_SET_THP_DISABLE: CInt = 41.toCInt()

public val PR_GET_THP_DISABLE: CInt = 42.toCInt()

public val PR_MPX_ENABLE_MANAGEMENT: CInt = 43.toCInt()

public val PR_MPX_DISABLE_MANAGEMENT: CInt = 44.toCInt()

public val PR_SET_FP_MODE: CInt = 45.toCInt()

public val PR_GET_FP_MODE: CInt = 46.toCInt()

public val PR_FP_MODE_FR: CInt = 1.toCInt() shl 0

public val PR_FP_MODE_FRE: CInt = 1.toCInt() shl 1

public val PR_CAP_AMBIENT: CInt = 47.toCInt()

public val PR_CAP_AMBIENT_IS_SET: CInt = 1.toCInt()

public val PR_CAP_AMBIENT_RAISE: CInt = 2.toCInt()

public val PR_CAP_AMBIENT_LOWER: CInt = 3.toCInt()

public val PR_CAP_AMBIENT_CLEAR_ALL: CInt = 4.toCInt()

public val ITIMER_REAL: CInt = 0.toCInt()

public val ITIMER_VIRTUAL: CInt = 1.toCInt()

public val ITIMER_PROF: CInt = 2.toCInt()

public val O_CLOEXEC: CInt = 0x00000100.toCInt()

public val TFD_CLOEXEC: CInt = O_CLOEXEC

public val O_NONBLOCK: CInt = 0x00000010.toCInt()

public val TFD_NONBLOCK: CInt = O_NONBLOCK

public val TFD_TIMER_ABSTIME: CInt = 1.toCInt()

public val XATTR_CREATE: CInt = 0x1.toCInt()

public val XATTR_REPLACE: CInt = 0x2.toCInt()

public val POSIX_VDISABLE: CcT = 0u.toCUchar()

public val FALLOC_FL_KEEP_SIZE: CInt = 0x01.toCInt()

public val FALLOC_FL_PUNCH_HOLE: CInt = 0x02.toCInt()

public val FALLOC_FL_COLLAPSE_RANGE: CInt = 0x08.toCInt()

public val FALLOC_FL_ZERO_RANGE: CInt = 0x10.toCInt()

public val FALLOC_FL_INSERT_RANGE: CInt = 0x20.toCInt()

public val FALLOC_FL_UNSHARE_RANGE: CInt = 0x40.toCInt()

public val ENODATA: CInt = 61.toCInt()

// On Linux, libc doesn't define this constant, libattr does instead.
// We still define it for Linux as it's defined by libc on other platforms,
// and it's mentioned in the man pages for getxattr and setxattr.
public val ENOATTR: CInt = ENODATA

public val SO_ORIGINAL_DST: CInt = 80.toCInt()

public val IUTF8: TcflagT = 0x00004000u.toCUint()

public val CMSPAR: TcflagT = 1073741824u.toCUint()

public val MFD_CLOEXEC: CUint = 0x0001u.toCUint()

public val MFD_ALLOW_SEALING: CUint = 0x0002u.toCUint()

// these are used in the pType field of Elf32Phdr and Elf64Phdr, which has
// the type Elf32Word and Elf64Word respectively. Luckily, both of those are u32
// so we can use that type here to avoid having to cast.
public val PT_NULL: UInt = 0u

public val PT_LOAD: UInt = 1u

public val PT_DYNAMIC: UInt = 2u

public val PT_INTERP: UInt = 3u

public val PT_NOTE: UInt = 4u

public val PT_SHLIB: UInt = 5u

public val PT_PHDR: UInt = 6u

public val PT_TLS: UInt = 7u

public val PT_NUM: UInt = 8u

public val PT_LOOS: UInt = 0x60000000u

public val PT_GNU_EH_FRAME: UInt = 0x6474e550u

public val PT_GNU_STACK: UInt = 0x6474e551u

public val PT_GNU_RELRO: UInt = 0x6474e552u

// Ethernet protocol IDs.
public val ETH_P_LOOP: CInt = 0x0060.toCInt()

public val ETH_P_PUP: CInt = 0x0200.toCInt()

public val ETH_P_PUPAT: CInt = 0x0201.toCInt()

public val ETH_P_IP: CInt = 0x0800.toCInt()

public val ETH_P_X25: CInt = 0x0805.toCInt()

public val ETH_P_ARP: CInt = 0x0806.toCInt()

public val ETH_P_BPQ: CInt = 0x08FF.toCInt()

public val ETH_P_IEEEPUP: CInt = 0x0a00.toCInt()

public val ETH_P_IEEEPUPAT: CInt = 0x0a01.toCInt()

public val ETH_P_BATMAN: CInt = 0x4305.toCInt()

public val ETH_P_DEC: CInt = 0x6000.toCInt()

public val ETH_P_DNA_DL: CInt = 0x6001.toCInt()

public val ETH_P_DNA_RC: CInt = 0x6002.toCInt()

public val ETH_P_DNA_RT: CInt = 0x6003.toCInt()

public val ETH_P_LAT: CInt = 0x6004.toCInt()

public val ETH_P_DIAG: CInt = 0x6005.toCInt()

public val ETH_P_CUST: CInt = 0x6006.toCInt()

public val ETH_P_SCA: CInt = 0x6007.toCInt()

public val ETH_P_TEB: CInt = 0x6558.toCInt()

public val ETH_P_RARP: CInt = 0x8035.toCInt()

public val ETH_P_ATALK: CInt = 0x809B.toCInt()

public val ETH_P_AARP: CInt = 0x80F3.toCInt()

public val ETH_P_8021Q: CInt = 0x8100.toCInt()

public val ETH_P_IPX: CInt = 0x8137.toCInt()

public val ETH_P_IPV6: CInt = 0x86DD.toCInt()

public val ETH_P_PAUSE: CInt = 0x8808.toCInt()

public val ETH_P_SLOW: CInt = 0x8809.toCInt()

public val ETH_P_WCCP: CInt = 0x883E.toCInt()

public val ETH_P_MPLS_UC: CInt = 0x8847.toCInt()

public val ETH_P_MPLS_MC: CInt = 0x8848.toCInt()

public val ETH_P_ATMMPOA: CInt = 0x884c.toCInt()

public val ETH_P_PPP_DISC: CInt = 0x8863.toCInt()

public val ETH_P_PPP_SES: CInt = 0x8864.toCInt()

public val ETH_P_LINK_CTL: CInt = 0x886c.toCInt()

public val ETH_P_ATMFATE: CInt = 0x8884.toCInt()

public val ETH_P_PAE: CInt = 0x888E.toCInt()

public val ETH_P_AOE: CInt = 0x88A2.toCInt()

public val ETH_P_8021AD: CInt = 0x88A8.toCInt()

public val ETH_P_802_EX1: CInt = 0x88B5.toCInt()

public val ETH_P_TIPC: CInt = 0x88CA.toCInt()

public val ETH_P_8021AH: CInt = 0x88E7.toCInt()

public val ETH_P_MVRP: CInt = 0x88F5.toCInt()

public val ETH_P_1588: CInt = 0x88F7.toCInt()

public val ETH_P_PRP: CInt = 0x88FB.toCInt()

public val ETH_P_FCOE: CInt = 0x8906.toCInt()

public val ETH_P_TDLS: CInt = 0x890D.toCInt()

public val ETH_P_FIP: CInt = 0x8914.toCInt()

public val ETH_P_80221: CInt = 0x8917.toCInt()

public val ETH_P_LOOPBACK: CInt = 0x9000.toCInt()

public val ETH_P_QINQ1: CInt = 0x9100.toCInt()

public val ETH_P_QINQ2: CInt = 0x9200.toCInt()

public val ETH_P_QINQ3: CInt = 0x9300.toCInt()

public val ETH_P_EDSA: CInt = 0xDADA.toCInt()

public val ETH_P_AF_IUCV: CInt = 0xFBFB.toCInt()

public val ETH_P_802_3_MIN: CInt = 0x0600.toCInt()

public val ETH_P_802_3: CInt = 0x0001.toCInt()

public val ETH_P_AX25: CInt = 0x0002.toCInt()

public val ETH_P_ALL: CInt = 0x0003.toCInt()

public val ETH_P_802_2: CInt = 0x0004.toCInt()

public val ETH_P_SNAP: CInt = 0x0005.toCInt()

public val ETH_P_DDCMP: CInt = 0x0006.toCInt()

public val ETH_P_WAN_PPP: CInt = 0x0007.toCInt()

public val ETH_P_PPP_MP: CInt = 0x0008.toCInt()

public val ETH_P_LOCALTALK: CInt = 0x0009.toCInt()

public val ETH_P_CAN: CInt = 0x000C.toCInt()

public val ETH_P_CANFD: CInt = 0x000D.toCInt()

public val ETH_P_PPPTALK: CInt = 0x0010.toCInt()

public val ETH_P_TR_802_2: CInt = 0x0011.toCInt()

public val ETH_P_MOBITEX: CInt = 0x0015.toCInt()

public val ETH_P_CONTROL: CInt = 0x0016.toCInt()

public val ETH_P_IRDA: CInt = 0x0017.toCInt()

public val ETH_P_ECONET: CInt = 0x0018.toCInt()

public val ETH_P_HDLC: CInt = 0x0019.toCInt()

public val ETH_P_ARCNET: CInt = 0x001A.toCInt()

public val ETH_P_DSA: CInt = 0x001B.toCInt()

public val ETH_P_TRAILER: CInt = 0x001C.toCInt()

public val ETH_P_PHONET: CInt = 0x00F5.toCInt()

public val ETH_P_IEEE802154: CInt = 0x00F6.toCInt()

public val ETH_P_CAIF: CInt = 0x00F7.toCInt()

public val SFD_CLOEXEC: CInt = 0x080000.toCInt()

public val NCCS: Usize = 32u.toUsize()

public val O_TRUNC: CInt = 0x00040000.toCInt()

public val O_NOATIME: CInt = 0x00002000.toCInt()

public val O_TMPFILE: CInt = 0x00004000.toCInt()

public val EBFONT: CInt = 59.toCInt()

public val ENOSTR: CInt = 60.toCInt()

public val ETIME: CInt = 62.toCInt()

public val ENOSR: CInt = 63.toCInt()

public val ENONET: CInt = 64.toCInt()

public val ENOPKG: CInt = 65.toCInt()

public val EREMOTE: CInt = 66.toCInt()

public val ENOLINK: CInt = 67.toCInt()

public val EADV: CInt = 68.toCInt()

public val ESRMNT: CInt = 69.toCInt()

public val ECOMM: CInt = 70.toCInt()

public val EPROTO: CInt = 71.toCInt()

public val EDOTDOT: CInt = 73.toCInt()

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

public val EFD_CLOEXEC: CInt = 0x80000.toCInt()

public val BUFSIZ: CUint = 1024u.toCUint()

public val TMP_MAX: CUint = 10000u.toCUint()

public val FOPEN_MAX: CUint = 1000u.toCUint()

public val O_PATH: CInt = 0x00400000.toCInt()

public val O_EXEC: CInt = O_PATH

public val O_SEARCH: CInt = O_PATH

public val O_ACCMODE: CInt = 3.toCInt() or O_SEARCH

public val O_NDELAY: CInt = O_NONBLOCK

public val NI_MAXHOST: SocklenT = 255u

public val PTHREAD_STACK_MIN: SizeT = 2048u.toUsize()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val POSIX_MADV_DONTNEED: CInt = 4.toCInt()

public val RLIMIT_RTTIME: CInt = 15.toCInt()

public val RLIMIT_NLIMITS: CInt = 16.toCInt()

public val RLIM_NLIMITS: CInt = RLIMIT_NLIMITS

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val SOCK_DCCP: CInt = 6.toCInt()

public val SOCK_PACKET: CInt = 10.toCInt()

public val TCP_COOKIE_TRANSACTIONS: CInt = 15.toCInt()

public val TCP_THIN_LINEAR_TIMEOUTS: CInt = 16.toCInt()

public val TCP_THIN_DUPACK: CInt = 17.toCInt()

public val TCP_USER_TIMEOUT: CInt = 18.toCInt()

public val TCP_REPAIR: CInt = 19.toCInt()

public val TCP_REPAIR_QUEUE: CInt = 20.toCInt()

public val TCP_QUEUE_SEQ: CInt = 21.toCInt()

public val TCP_REPAIR_OPTIONS: CInt = 22.toCInt()

public val TCP_FASTOPEN: CInt = 23.toCInt()

public val TCP_TIMESTAMP: CInt = 24.toCInt()

public val SIGSYS: CInt = 31.toCInt()

public val SIGUNUSED: CInt = SIGSYS

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 8u.toUsize()

public val CPU_SETSIZE: CInt = 128.toCInt()

public val PTRACE_TRACEME: CInt = 0.toCInt()

public val PTRACE_PEEKTEXT: CInt = 1.toCInt()

public val PTRACE_PEEKDATA: CInt = 2.toCInt()

public val PTRACE_PEEKUSER: CInt = 3.toCInt()

public val PTRACE_POKETEXT: CInt = 4.toCInt()

public val PTRACE_POKEDATA: CInt = 5.toCInt()

public val PTRACE_POKEUSER: CInt = 6.toCInt()

public val PTRACE_CONT: CInt = 7.toCInt()

public val PTRACE_KILL: CInt = 8.toCInt()

public val PTRACE_SINGLESTEP: CInt = 9.toCInt()

public val PTRACE_GETREGS: CInt = 12.toCInt()

public val PTRACE_SETREGS: CInt = 13.toCInt()

public val PTRACE_GETFPREGS: CInt = 14.toCInt()

public val PTRACE_SETFPREGS: CInt = 15.toCInt()

public val PTRACE_ATTACH: CInt = 16.toCInt()

public val PTRACE_DETACH: CInt = 17.toCInt()

public val PTRACE_GETFPXREGS: CInt = 18.toCInt()

public val PTRACE_SETFPXREGS: CInt = 19.toCInt()

public val PTRACE_SYSCALL: CInt = 24.toCInt()

public val PTRACE_SETOPTIONS: CInt = 0x4200.toCInt()

public val PTRACE_GETEVENTMSG: CInt = 0x4201.toCInt()

public val PTRACE_GETSIGINFO: CInt = 0x4202.toCInt()

public val PTRACE_SETSIGINFO: CInt = 0x4203.toCInt()

public val PTRACE_GETREGSET: CInt = 0x4204.toCInt()

public val PTRACE_SETREGSET: CInt = 0x4205.toCInt()

public val PTRACE_SEIZE: CInt = 0x4206.toCInt()

public val PTRACE_INTERRUPT: CInt = 0x4207.toCInt()

public val PTRACE_LISTEN: CInt = 0x4208.toCInt()

public val PTRACE_PEEKSIGINFO: CInt = 0x4209.toCInt()

public val EPOLLWAKEUP: CInt = 0x20000000.toCInt()

public val EFD_NONBLOCK: CInt = O_NONBLOCK

public val SFD_NONBLOCK: CInt = O_NONBLOCK

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val FIONREAD: CInt = 0x541B.toCInt()

public val TIOCINQ: CInt = FIONREAD

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val RTLD_NOLOAD: CInt = 0x4.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val CBAUD: TcflagT = 4111u.toCUint()

public val TAB1: CInt = 0x00000800.toCInt()

public val TAB2: CInt = 0x00001000.toCInt()

public val TAB3: CInt = 0x00001800.toCInt()

public val CR1: CInt = 0x00000200.toCInt()

public val CR2: CInt = 0x00000400.toCInt()

public val CR3: CInt = 0x00000600.toCInt()

public val FF1: CInt = 0x00008000.toCInt()

public val BS1: CInt = 0x00002000.toCInt()

public val VT1: CInt = 0x00004000.toCInt()

public val VWERASE: Usize = 14u.toUsize()

public val VREPRINT: Usize = 12u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VDISCARD: Usize = 13u.toUsize()

public val VTIME: Usize = 5u.toUsize()

public val IXON: TcflagT = 0x00000400u.toCUint()

public val IXOFF: TcflagT = 0x00001000u.toCUint()

public val ONLCR: TcflagT = 0x4u.toCUint()

public val CSIZE: TcflagT = 0x00000030u.toCUint()

public val CS6: TcflagT = 0x00000010u.toCUint()

public val CS7: TcflagT = 0x00000020u.toCUint()

public val CS8: TcflagT = 0x00000030u.toCUint()

public val CSTOPB: TcflagT = 0x00000040u.toCUint()

public val CREAD: TcflagT = 0x00000080u.toCUint()

public val PARENB: TcflagT = 0x00000100u.toCUint()

public val PARODD: TcflagT = 0x00000200u.toCUint()

public val HUPCL: TcflagT = 0x00000400u.toCUint()

public val CLOCAL: TcflagT = 0x00000800u.toCUint()

public val ECHOKE: TcflagT = 0x00000800u.toCUint()

public val ECHOE: TcflagT = 0x00000010u.toCUint()

public val ECHOK: TcflagT = 0x00000020u.toCUint()

public val ECHONL: TcflagT = 0x00000040u.toCUint()

public val ECHOPRT: TcflagT = 0x00000400u.toCUint()

public val ECHOCTL: TcflagT = 0x00000200u.toCUint()

public val ISIG: TcflagT = 0x00000001u.toCUint()

public val ICANON: TcflagT = 0x00000002u.toCUint()

public val PENDIN: TcflagT = 0x00004000u.toCUint()

public val NOFLSH: TcflagT = 0x00000080u.toCUint()

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val CBAUDEX: TcflagT = 4096u.toCUint()

public val VSWTC: Usize = 7u.toUsize()

public val OLCUC: TcflagT = 2u.toCUint()

public val NLDLY: TcflagT = 256u.toCUint()

public val CRDLY: TcflagT = 1536u.toCUint()

public val TABDLY: TcflagT = 6144u.toCUint()

public val BSDLY: TcflagT = 8192u.toCUint()

public val FFDLY: TcflagT = 32768u.toCUint()

public val VTDLY: TcflagT = 16384u.toCUint()

public val XTABS: TcflagT = 6144u.toCUint()

public val B0: SpeedT = 0u.toCUint()

public val B50: SpeedT = 1u.toCUint()

public val B75: SpeedT = 2u.toCUint()

public val B110: SpeedT = 3u.toCUint()

public val B134: SpeedT = 4u.toCUint()

public val B150: SpeedT = 5u.toCUint()

public val B200: SpeedT = 6u.toCUint()

public val B300: SpeedT = 7u.toCUint()

public val B600: SpeedT = 8u.toCUint()

public val B1200: SpeedT = 9u.toCUint()

public val B1800: SpeedT = 10u.toCUint()

public val B2400: SpeedT = 11u.toCUint()

public val B4800: SpeedT = 12u.toCUint()

public val B9600: SpeedT = 13u.toCUint()

public val B19200: SpeedT = 14u.toCUint()

public val B38400: SpeedT = 15u.toCUint()

public val EXTA: SpeedT = B19200

public val EXTB: SpeedT = B38400

public val B57600: SpeedT = 4097u.toCUint()

public val B115200: SpeedT = 4098u.toCUint()

public val B230400: SpeedT = 4099u.toCUint()

public val B460800: SpeedT = 4100u.toCUint()

public val B500000: SpeedT = 4101u.toCUint()

public val B576000: SpeedT = 4102u.toCUint()

public val B921600: SpeedT = 4103u.toCUint()

public val B1000000: SpeedT = 4104u.toCUint()

public val B1152000: SpeedT = 4105u.toCUint()

public val B1500000: SpeedT = 4106u.toCUint()

public val B2000000: SpeedT = 4107u.toCUint()

public val B2500000: SpeedT = 4108u.toCUint()

public val B3000000: SpeedT = 4109u.toCUint()

public val B3500000: SpeedT = 4110u.toCUint()

public val B4000000: SpeedT = 4111u.toCUint()

public val O_ASYNC: CInt = 0x00000400.toCInt()

public val FIOCLEX: CInt = 0x5451.toCInt()

public val FIONBIO: CInt = 0x5421.toCInt()

public val RLIMIT_RSS: CInt = 5.toCInt()

public val RLIMIT_NOFILE: CInt = 7.toCInt()

public val RLIMIT_AS: CInt = 9.toCInt()

public val RLIMIT_NPROC: CInt = 6.toCInt()

public val RLIMIT_MEMLOCK: CInt = 8.toCInt()

public val O_APPEND: CInt = 0x00100000.toCInt()

public val O_CREAT: CInt = 0x00010000.toCInt()

public val O_EXCL: CInt = 0x00020000.toCInt()

public val O_NOCTTY: CInt = 0x00000200.toCInt()

public val O_DSYNC: CInt = 0x00000020.toCInt()

public val O_SYNC: CInt = 0x00000040.toCInt() or O_DSYNC

public val O_RSYNC: CInt = O_SYNC

public val SOCK_CLOEXEC: CInt = 524288.toCInt()

public val SOCK_NONBLOCK: CInt = 2048.toCInt()

public val MAP_GROWSDOWN: CInt = 0x0100.toCInt()

public val MAP_DENYWRITE: CInt = 0x0800.toCInt()

public val MAP_EXECUTABLE: CInt = 0x01000.toCInt()

public val MAP_LOCKED: CInt = 0x02000.toCInt()

public val MAP_NORESERVE: CInt = 0x04000.toCInt()

public val MAP_POPULATE: CInt = 0x08000.toCInt()

public val MAP_NONBLOCK: CInt = 0x010000.toCInt()

public val MAP_STACK: CInt = 0x020000.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOL_SOCKET: CInt = 1.toCInt()

public val EDEADLK: CInt = 35.toCInt()

public val ENAMETOOLONG: CInt = 36.toCInt()

public val ENOLCK: CInt = 37.toCInt()

public val ENOSYS: CInt = 38.toCInt()

public val ENOTEMPTY: CInt = 39.toCInt()

public val ELOOP: CInt = 40.toCInt()

public val ENOMSG: CInt = 42.toCInt()

public val EIDRM: CInt = 43.toCInt()

public val ECHRNG: CInt = 44.toCInt()

public val EL2NSYNC: CInt = 45.toCInt()

public val EL3HLT: CInt = 46.toCInt()

public val EL3RST: CInt = 47.toCInt()

public val ELNRNG: CInt = 48.toCInt()

public val EUNATCH: CInt = 49.toCInt()

public val ENOCSI: CInt = 50.toCInt()

public val EL2HLT: CInt = 51.toCInt()

public val EBADE: CInt = 52.toCInt()

public val EBADR: CInt = 53.toCInt()

public val EXFULL: CInt = 54.toCInt()

public val ENOANO: CInt = 55.toCInt()

public val EBADRQC: CInt = 56.toCInt()

public val EBADSLT: CInt = 57.toCInt()

public val EDEADLOCK: CInt = EDEADLK

public val EMULTIHOP: CInt = 72.toCInt()

public val EBADMSG: CInt = 74.toCInt()

public val EOVERFLOW: CInt = 75.toCInt()

public val ENOTUNIQ: CInt = 76.toCInt()

public val EBADFD: CInt = 77.toCInt()

public val EREMCHG: CInt = 78.toCInt()

public val ELIBACC: CInt = 79.toCInt()

public val ELIBBAD: CInt = 80.toCInt()

public val ELIBSCN: CInt = 81.toCInt()

public val ELIBMAX: CInt = 82.toCInt()

public val ELIBEXEC: CInt = 83.toCInt()

public val EILSEQ: CInt = 84.toCInt()

public val ERESTART: CInt = 85.toCInt()

public val ESTRPIPE: CInt = 86.toCInt()

public val EUSERS: CInt = 87.toCInt()

public val ENOTSOCK: CInt = 88.toCInt()

public val EDESTADDRREQ: CInt = 89.toCInt()

public val EMSGSIZE: CInt = 90.toCInt()

public val EPROTOTYPE: CInt = 91.toCInt()

public val ENOPROTOOPT: CInt = 92.toCInt()

public val EPROTONOSUPPORT: CInt = 93.toCInt()

public val ESOCKTNOSUPPORT: CInt = 94.toCInt()

public val EOPNOTSUPP: CInt = 95.toCInt()

public val ENOTSUP: CInt = EOPNOTSUPP

public val EPFNOSUPPORT: CInt = 96.toCInt()

public val EAFNOSUPPORT: CInt = 97.toCInt()

public val EADDRINUSE: CInt = 98.toCInt()

public val EADDRNOTAVAIL: CInt = 99.toCInt()

public val ENETDOWN: CInt = 100.toCInt()

public val ENETUNREACH: CInt = 101.toCInt()

public val ENETRESET: CInt = 102.toCInt()

public val ECONNABORTED: CInt = 103.toCInt()

public val ECONNRESET: CInt = 104.toCInt()

public val ENOBUFS: CInt = 105.toCInt()

public val EISCONN: CInt = 106.toCInt()

public val ENOTCONN: CInt = 107.toCInt()
