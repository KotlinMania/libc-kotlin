package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.linuxlike.android.SO_TIMESTAMP
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.O_CLOEXEC
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// intentionally not public, only used for fdSet
// https://github.com/search?q=repo%3Atorvalds%2Flinux+%22%23define+_IOC_NONE%22&type=code
// LFS64 extensions
//
// * musl and Emscripten has 64-bit versions only so aliases the LFS64 symbols to the standard ones
// * ulibc doesn't have preadv64/pwritev64
// The statx syscall, available on some libcs.
public val ULONG_SIZE: Usize = 64u.toUsize()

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

public val CLOCK_TAI: ClockidT = 11.toCInt()

public val TIMER_ABSTIME: CInt = 1.toCInt()

public val RUSAGE_SELF: CInt = 0.toCInt()

public val O_RDONLY: CInt = 0.toCInt()

public val O_WRONLY: CInt = 1.toCInt()

public val O_RDWR: CInt = 2.toCInt()

public val SOCK_CLOEXEC: CInt by lazy {
    O_CLOEXEC
}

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

public val XATTR_CREATE: CInt = 0x1.toCInt()

public val XATTR_REPLACE: CInt = 0x2.toCInt()

public val RLIM64_INFINITY: CUlonglong by lazy {
    (0u.toCUlonglong()).inv()
}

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

public val MS_NOSYMFOLLOW: CUlong = 0x100u.toCUlong()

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

public val MS_LAZYTIME: CUlong = 0x2000000u.toCUlong()

public val MS_ACTIVE: CUlong = 0x40000000u.toCUlong()

public val MS_MGC_VAL: CUlong = 0xc0ed0000u.toCUlong()

public val MS_MGC_MSK: CUlong = 0xffff0000u.toCUlong()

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

public val MADV_WIPEONFORK: CInt = 18.toCInt()

public val MADV_KEEPONFORK: CInt = 19.toCInt()

public val MADV_COLD: CInt = 20.toCInt()

public val MADV_PAGEOUT: CInt = 21.toCInt()

public val MADV_HWPOISON: CInt = 100.toCInt()

public val MADV_POPULATE_READ: CInt = 22.toCInt()

public val MADV_POPULATE_WRITE: CInt = 23.toCInt()

public val MADV_DONTNEED_LOCKED: CInt = 24.toCInt()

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

public val SOL_BLUETOOTH: CInt = 274.toCInt()

public val SOL_ALG: CInt = 279.toCInt()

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

public val SCM_TIMESTAMP: CInt by lazy {
    SO_TIMESTAMP
}

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val IP_TOS: CInt = 1.toCInt()

public val IP_TTL: CInt = 2.toCInt()

public val IP_HDRINCL: CInt = 3.toCInt()

public val IP_OPTIONS: CInt = 4.toCInt()

public val IP_ROUTER_ALERT: CInt = 5.toCInt()

public val IP_RECVOPTS: CInt = 6.toCInt()

public val IP_RETOPTS: CInt = 7.toCInt()

public val IP_PKTINFO: CInt = 8.toCInt()

public val IP_PKTOPTIONS: CInt = 9.toCInt()

public val IP_MTU_DISCOVER: CInt = 10.toCInt()

public val IP_RECVERR: CInt = 11.toCInt()

public val IP_RECVTTL: CInt = 12.toCInt()

public val IP_RECVTOS: CInt = 13.toCInt()

public val IP_MTU: CInt = 14.toCInt()

public val IP_FREEBIND: CInt = 15.toCInt()

public val IP_IPSEC_POLICY: CInt = 16.toCInt()

public val IP_XFRM_POLICY: CInt = 17.toCInt()

public val IP_PASSSEC: CInt = 18.toCInt()

public val IP_TRANSPARENT: CInt = 19.toCInt()

public val IP_ORIGDSTADDR: CInt = 20.toCInt()

public val IP_RECVORIGDSTADDR: CInt by lazy {
    IP_ORIGDSTADDR
}

public val IP_MINTTL: CInt = 21.toCInt()

public val IP_NODEFRAG: CInt = 22.toCInt()

public val IP_CHECKSUM: CInt = 23.toCInt()

public val IP_BIND_ADDRESS_NO_PORT: CInt = 24.toCInt()

public val IP_MULTICAST_IF: CInt = 32.toCInt()

public val IP_MULTICAST_TTL: CInt = 33.toCInt()

public val IP_MULTICAST_LOOP: CInt = 34.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 35.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 36.toCInt()

public val IP_UNBLOCK_SOURCE: CInt = 37.toCInt()

public val IP_BLOCK_SOURCE: CInt = 38.toCInt()

public val IP_ADD_SOURCE_MEMBERSHIP: CInt = 39.toCInt()

public val IP_DROP_SOURCE_MEMBERSHIP: CInt = 40.toCInt()

public val IP_MSFILTER: CInt = 41.toCInt()

public val IP_MULTICAST_ALL: CInt = 49.toCInt()

public val IP_UNICAST_IF: CInt = 50.toCInt()

public val IP_DEFAULT_MULTICAST_TTL: CInt = 1.toCInt()

public val IP_DEFAULT_MULTICAST_LOOP: CInt = 1.toCInt()

public val IP_PMTUDISC_DONT: CInt = 0.toCInt()

public val IP_PMTUDISC_WANT: CInt = 1.toCInt()

public val IP_PMTUDISC_DO: CInt = 2.toCInt()

public val IP_PMTUDISC_PROBE: CInt = 3.toCInt()

public val IP_PMTUDISC_INTERFACE: CInt = 4.toCInt()

public val IP_PMTUDISC_OMIT: CInt = 5.toCInt()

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

/**
 * raw IP packet
 */
public val IPPROTO_RAW: CInt = 255.toCInt()

public val IPPROTO_BEETPH: CInt = 94.toCInt()

public val IPPROTO_MPLS: CInt = 137.toCInt()

/**
 * Multipath TCP
 */
public val IPPROTO_MPTCP: CInt = 262.toCInt()

/**
 * Ethernet-within-IPv6 encapsulation.
 */
public val IPPROTO_ETHERNET: CInt = 143.toCInt()

public val MCAST_EXCLUDE: CInt = 0.toCInt()

public val MCAST_INCLUDE: CInt = 1.toCInt()

public val MCAST_JOIN_GROUP: CInt = 42.toCInt()

public val MCAST_BLOCK_SOURCE: CInt = 43.toCInt()

public val MCAST_UNBLOCK_SOURCE: CInt = 44.toCInt()

public val MCAST_LEAVE_GROUP: CInt = 45.toCInt()

public val MCAST_JOIN_SOURCE_GROUP: CInt = 46.toCInt()

public val MCAST_LEAVE_SOURCE_GROUP: CInt = 47.toCInt()

public val MCAST_MSFILTER: CInt = 48.toCInt()

public val IPV6_ADDRFORM: CInt = 1.toCInt()

public val IPV6_2292PKTINFO: CInt = 2.toCInt()

public val IPV6_2292HOPOPTS: CInt = 3.toCInt()

public val IPV6_2292DSTOPTS: CInt = 4.toCInt()

public val IPV6_2292RTHDR: CInt = 5.toCInt()

public val IPV6_2292PKTOPTIONS: CInt = 6.toCInt()

public val IPV6_CHECKSUM: CInt = 7.toCInt()

public val IPV6_2292HOPLIMIT: CInt = 8.toCInt()

public val IPV6_NEXTHOP: CInt = 9.toCInt()

public val IPV6_AUTHHDR: CInt = 10.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 16.toCInt()

public val IPV6_MULTICAST_IF: CInt = 17.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 18.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 19.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 20.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 21.toCInt()

public val IPV6_ROUTER_ALERT: CInt = 22.toCInt()

public val IPV6_MTU_DISCOVER: CInt = 23.toCInt()

public val IPV6_MTU: CInt = 24.toCInt()

public val IPV6_RECVERR: CInt = 25.toCInt()

public val IPV6_V6ONLY: CInt = 26.toCInt()

public val IPV6_JOIN_ANYCAST: CInt = 27.toCInt()

public val IPV6_LEAVE_ANYCAST: CInt = 28.toCInt()

public val IPV6_IPSEC_POLICY: CInt = 34.toCInt()

public val IPV6_XFRM_POLICY: CInt = 35.toCInt()

public val IPV6_HDRINCL: CInt = 36.toCInt()

public val IPV6_RECVPKTINFO: CInt = 49.toCInt()

public val IPV6_PKTINFO: CInt = 50.toCInt()

public val IPV6_RECVHOPLIMIT: CInt = 51.toCInt()

public val IPV6_HOPLIMIT: CInt = 52.toCInt()

public val IPV6_RECVHOPOPTS: CInt = 53.toCInt()

public val IPV6_HOPOPTS: CInt = 54.toCInt()

public val IPV6_RTHDRDSTOPTS: CInt = 55.toCInt()

public val IPV6_RECVRTHDR: CInt = 56.toCInt()

public val IPV6_RTHDR: CInt = 57.toCInt()

public val IPV6_RECVDSTOPTS: CInt = 58.toCInt()

public val IPV6_DSTOPTS: CInt = 59.toCInt()

public val IPV6_RECVPATHMTU: CInt = 60.toCInt()

public val IPV6_PATHMTU: CInt = 61.toCInt()

public val IPV6_DONTFRAG: CInt = 62.toCInt()

public val IPV6_RECVTCLASS: CInt = 66.toCInt()

public val IPV6_TCLASS: CInt = 67.toCInt()

public val IPV6_AUTOFLOWLABEL: CInt = 70.toCInt()

public val IPV6_ADDR_PREFERENCES: CInt = 72.toCInt()

public val IPV6_MINHOPCOUNT: CInt = 73.toCInt()

public val IPV6_ORIGDSTADDR: CInt = 74.toCInt()

public val IPV6_RECVORIGDSTADDR: CInt by lazy {
    IPV6_ORIGDSTADDR
}

public val IPV6_TRANSPARENT: CInt = 75.toCInt()

public val IPV6_UNICAST_IF: CInt = 76.toCInt()

public val IPV6_PREFER_SRC_TMP: CInt = 0x0001.toCInt()

public val IPV6_PREFER_SRC_PUBLIC: CInt = 0x0002.toCInt()

public val IPV6_PREFER_SRC_PUBTMP_DEFAULT: CInt = 0x0100.toCInt()

public val IPV6_PREFER_SRC_COA: CInt = 0x0004.toCInt()

public val IPV6_PREFER_SRC_HOME: CInt = 0x0400.toCInt()

public val IPV6_PREFER_SRC_CGA: CInt = 0x0008.toCInt()

public val IPV6_PREFER_SRC_NONCGA: CInt = 0x0800.toCInt()

public val IPV6_PMTUDISC_DONT: CInt = 0.toCInt()

public val IPV6_PMTUDISC_WANT: CInt = 1.toCInt()

public val IPV6_PMTUDISC_DO: CInt = 2.toCInt()

public val IPV6_PMTUDISC_PROBE: CInt = 3.toCInt()

public val IPV6_PMTUDISC_INTERFACE: CInt = 4.toCInt()

public val IPV6_PMTUDISC_OMIT: CInt = 5.toCInt()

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

public val TCP_MD5SIG: CInt = 14.toCInt()

// WARN: deprecated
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

public val TCP_NOTSENT_LOWAT: CInt = 25.toCInt()

public val TCP_CC_INFO: CInt = 26.toCInt()

public val TCP_SAVE_SYN: CInt = 27.toCInt()

public val TCP_SAVED_SYN: CInt = 28.toCInt()

// NOTE: emscripten doesn't support these options yet.
public val TCP_REPAIR_WINDOW: CInt = 29.toCInt()

public val TCP_FASTOPEN_CONNECT: CInt = 30.toCInt()

public val TCP_ULP: CInt = 31.toCInt()

public val TCP_MD5SIG_EXT: CInt = 32.toCInt()

public val TCP_FASTOPEN_KEY: CInt = 33.toCInt()

public val TCP_FASTOPEN_NO_COOKIE: CInt = 34.toCInt()

public val TCP_ZEROCOPY_RECEIVE: CInt = 35.toCInt()

public val TCP_INQ: CInt = 36.toCInt()

public val TCP_CM_INQ: CInt by lazy {
    TCP_INQ
}

// NOTE: Some CI images doesn't have this option yet.
// pub const TCP_TX_DELAY: cInt = 37;
public val TCP_MD5SIG_MAXKEYLEN: Usize = 80u.toUsize()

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

public val NAME_MAX: CInt = 255.toCInt()

public val PATH_MAX: CInt = 4096.toCInt()

public val UIO_MAXIOV: CInt = 1024.toCInt()

public val FD_SETSIZE: Usize = 1024u.toUsize()

public val EPOLLIN: CInt = 0x1.toCInt()

public val EPOLLPRI: CInt = 0x2.toCInt()

public val EPOLLOUT: CInt = 0x4.toCInt()

public val EPOLLERR: CInt = 0x8.toCInt()

public val EPOLLHUP: CInt = 0x10.toCInt()

public val EPOLLRDNORM: CInt = 0x40.toCInt()

public val EPOLLRDBAND: CInt = 0x80.toCInt()

public val EPOLLWRNORM: CInt = 0x100.toCInt()

public val EPOLLWRBAND: CInt = 0x200.toCInt()

public val EPOLLMSG: CInt = 0x400.toCInt()

public val EPOLLRDHUP: CInt = 0x2000.toCInt()

public val EPOLLEXCLUSIVE: CInt = 0x10000000.toCInt()

public val EPOLLWAKEUP: CInt = 0x20000000.toCInt()

public val EPOLLONESHOT: CInt = 0x40000000.toCInt()

public val EPOLLET: CInt = 0x80000000L.toCInt()

public val EPOLL_CTL_ADD: CInt = 1.toCInt()

public val EPOLL_CTL_MOD: CInt = 3.toCInt()

public val EPOLL_CTL_DEL: CInt = 2.toCInt()

public val MNT_FORCE: CInt = 0x1.toCInt()

public val MNT_DETACH: CInt = 0x2.toCInt()

public val MNT_EXPIRE: CInt = 0x4.toCInt()

public val UMOUNT_NOFOLLOW: CInt = 0x8.toCInt()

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

public val NL0: TcflagT = 0x00000000u.toCUint()

public val NL1: TcflagT = 0x00000100u.toCUint()

public val TAB0: TcflagT = 0x00000000u.toCUint()

public val CR0: TcflagT = 0x00000000u.toCUint()

public val FF0: TcflagT = 0x00000000u.toCUint()

public val BS0: TcflagT = 0x00000000u.toCUint()

public val VT0: TcflagT = 0x00000000u.toCUint()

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

public val CLONE_NEWCGROUP: CInt = 0x02000000.toCInt()

public val CLONE_NEWUTS: CInt = 0x04000000.toCInt()

public val CLONE_NEWIPC: CInt = 0x08000000.toCInt()

public val CLONE_NEWUSER: CInt = 0x10000000.toCInt()

public val CLONE_NEWPID: CInt = 0x20000000.toCInt()

public val CLONE_NEWNET: CInt = 0x40000000.toCInt()

public val CLONE_IO: CInt = 0x80000000L.toCInt()

public val WNOHANG: CInt = 0x00000001.toCInt()

public val WUNTRACED: CInt = 0x00000002.toCInt()

public val WSTOPPED: CInt by lazy {
    WUNTRACED
}

public val WEXITED: CInt = 0x00000004.toCInt()

public val WCONTINUED: CInt = 0x00000008.toCInt()

public val WNOWAIT: CInt = 0x01000000.toCInt()

// Options for personality(2).
public val ADDR_NO_RANDOMIZE: CInt = 0x0040000.toCInt()

public val MMAP_PAGE_ZERO: CInt = 0x0100000.toCInt()

public val ADDR_COMPAT_LAYOUT: CInt = 0x0200000.toCInt()

public val READ_IMPLIES_EXEC: CInt = 0x0400000.toCInt()

public val ADDR_LIMIT_32BIT: CInt = 0x0800000.toCInt()

public val SHORT_INODE: CInt = 0x1000000.toCInt()

public val WHOLE_SECONDS: CInt = 0x2000000.toCInt()

public val STICKY_TIMEOUTS: CInt = 0x4000000.toCInt()

public val ADDR_LIMIT_3GB: CInt = 0x8000000.toCInt()

// Options set using PTRACE_SETOPTIONS.
public val PTRACE_O_TRACESYSGOOD: CInt = 0x00000001.toCInt()

public val PTRACE_O_TRACEFORK: CInt = 0x00000002.toCInt()

public val PTRACE_O_TRACEVFORK: CInt = 0x00000004.toCInt()

public val PTRACE_O_TRACECLONE: CInt = 0x00000008.toCInt()

public val PTRACE_O_TRACEEXEC: CInt = 0x00000010.toCInt()

public val PTRACE_O_TRACEVFORKDONE: CInt = 0x00000020.toCInt()

public val PTRACE_O_TRACEEXIT: CInt = 0x00000040.toCInt()

public val PTRACE_O_TRACESECCOMP: CInt = 0x00000080.toCInt()

public val PTRACE_O_SUSPEND_SECCOMP: CInt = 0x00200000.toCInt()

public val PTRACE_O_EXITKILL: CInt = 0x00100000.toCInt()

public val PTRACE_O_MASK: CInt = 0x003000ff.toCInt()

// Wait extended result codes for the above trace options.
public val PTRACE_EVENT_FORK: CInt = 1.toCInt()

public val PTRACE_EVENT_VFORK: CInt = 2.toCInt()

public val PTRACE_EVENT_CLONE: CInt = 3.toCInt()

public val PTRACE_EVENT_EXEC: CInt = 4.toCInt()

public val PTRACE_EVENT_VFORK_DONE: CInt = 5.toCInt()

public val PTRACE_EVENT_EXIT: CInt = 6.toCInt()

public val PTRACE_EVENT_SECCOMP: CInt = 7.toCInt()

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

public val AT_SYMLINK_FOLLOW: CInt = 0x400.toCInt()

public val AT_NO_AUTOMOUNT: CInt = 0x800.toCInt()

public val AT_EMPTY_PATH: CInt = 0x1000.toCInt()

public val AT_RECURSIVE: CInt = 0x8000.toCInt()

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

// siCode values
public val SI_USER: CInt = 0.toCInt()

public val SI_KERNEL: CInt = 0x80.toCInt()

public val SI_QUEUE: CInt by lazy {
    -1.toCInt()
}

public val SI_TIMER: CInt by lazy {
    -2.toCInt()
}

public val SI_MESGQ: CInt by lazy {
    -3.toCInt()
}

public val SI_ASYNCIO: CInt by lazy {
    -4.toCInt()
}

public val SI_SIGIO: CInt by lazy {
    -5.toCInt()
}

public val SI_TKILL: CInt by lazy {
    -6.toCInt()
}

public val SI_ASYNCNL: CInt by lazy {
    -60.toCInt()
}

// siCode values for SIGBUS signal
public val BUS_ADRALN: CInt = 1.toCInt()

public val BUS_ADRERR: CInt = 2.toCInt()

public val BUS_OBJERR: CInt = 3.toCInt()

// Linux-specific siCode values for SIGBUS signal
public val BUS_MCEERR_AR: CInt = 4.toCInt()

public val BUS_MCEERR_AO: CInt = 5.toCInt()

// siCode values for SIGTRAP
public val TRAP_BRKPT: CInt = 1.toCInt()

public val TRAP_TRACE: CInt = 2.toCInt()

public val TRAP_BRANCH: CInt = 3.toCInt()

public val TRAP_HWBKPT: CInt = 4.toCInt()

public val TRAP_UNK: CInt = 5.toCInt()

// siCode values for SIGCHLD signal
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

public val P_PIDFD: IdtypeT = 3u.toCUint()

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

public val POLLRDHUP: CShort = 0x2000.toCShort()

public val IPTOS_LOWDELAY: UByte = 0x10u.toUByte()

public val IPTOS_THROUGHPUT: UByte = 0x08u.toUByte()

public val IPTOS_RELIABILITY: UByte = 0x04u.toUByte()

public val IPTOS_MINCOST: UByte = 0x02u.toUByte()

public val IPTOS_PREC_NETCONTROL: UByte = 0xe0u.toUByte()

public val IPTOS_PREC_INTERNETCONTROL: UByte = 0xc0u.toUByte()

public val IPTOS_PREC_CRITIC_ECP: UByte = 0xa0u.toUByte()

public val IPTOS_PREC_FLASHOVERRIDE: UByte = 0x80u.toUByte()

public val IPTOS_PREC_FLASH: UByte = 0x60u.toUByte()

public val IPTOS_PREC_IMMEDIATE: UByte = 0x40u.toUByte()

public val IPTOS_PREC_PRIORITY: UByte = 0x20u.toUByte()

public val IPTOS_PREC_ROUTINE: UByte = 0x00u.toUByte()

public val IPTOS_ECN_MASK: UByte = 0x03u.toUByte()

public val IPTOS_ECN_ECT1: UByte = 0x01u.toUByte()

public val IPTOS_ECN_ECT0: UByte = 0x02u.toUByte()

public val IPTOS_ECN_CE: UByte = 0x03u.toUByte()

public val IPOPT_COPY: UByte = 0x80u.toUByte()

public val IPOPT_CLASS_MASK: UByte = 0x60u.toUByte()

public val IPOPT_NUMBER_MASK: UByte = 0x1fu.toUByte()

public val IPOPT_CONTROL: UByte = 0x00u.toUByte()

public val IPOPT_RESERVED1: UByte = 0x20u.toUByte()

public val IPOPT_MEASUREMENT: UByte = 0x40u.toUByte()

public val IPOPT_RESERVED2: UByte = 0x60u.toUByte()

public val IPOPT_END: UByte by lazy {
    0u.toUByte() or IPOPT_CONTROL
}

public val IPOPT_NOOP: UByte by lazy {
    1u.toUByte() or IPOPT_CONTROL
}

public val IPOPT_SEC: UByte by lazy {
    2u.toUByte() or IPOPT_CONTROL or IPOPT_COPY
}

public val IPOPT_LSRR: UByte by lazy {
    3u.toUByte() or IPOPT_CONTROL or IPOPT_COPY
}

public val IPOPT_TIMESTAMP: UByte by lazy {
    4u.toUByte() or IPOPT_MEASUREMENT
}

public val IPOPT_RR: UByte by lazy {
    7u.toUByte() or IPOPT_CONTROL
}

public val IPOPT_SID: UByte by lazy {
    8u.toUByte() or IPOPT_CONTROL or IPOPT_COPY
}

public val IPOPT_SSRR: UByte by lazy {
    9u.toUByte() or IPOPT_CONTROL or IPOPT_COPY
}

public val IPOPT_RA: UByte by lazy {
    20u.toUByte() or IPOPT_CONTROL or IPOPT_COPY
}

public val IPVERSION: UByte = 4u.toUByte()

public val MAXTTL: UByte = 255u.toUByte()

public val IPDEFTTL: UByte = 64u.toUByte()

public val IPOPT_OPTVAL: UByte = 0u.toUByte()

public val IPOPT_OLEN: UByte = 1u.toUByte()

public val IPOPT_OFFSET: UByte = 2u.toUByte()

public val IPOPT_MINOFF: UByte = 4u.toUByte()

public val MAX_IPOPTLEN: UByte = 40u.toUByte()

public val IPOPT_NOP: UByte by lazy {
    IPOPT_NOOP
}

public val IPOPT_EOL: UByte by lazy {
    IPOPT_END
}

public val IPOPT_TS: UByte by lazy {
    IPOPT_TIMESTAMP
}

public val IPOPT_TS_TSONLY: UByte = 0u.toUByte()

public val IPOPT_TS_TSANDADDR: UByte = 1u.toUByte()

public val IPOPT_TS_PRESPEC: UByte = 3u.toUByte()

public val ARPOP_RREQUEST: UShort = 3u.toUShort()

public val ARPOP_RREPLY: UShort = 4u.toUShort()

public val ARPOP_IN_REQUEST: UShort = 8u.toUShort()

public val ARPOP_IN_REPLY: UShort = 9u.toUShort()

public val ARPOP_NAK: UShort = 10u.toUShort()

public val ATF_NETMASK: CInt = 0x20.toCInt()

public val ATF_DONTPUB: CInt = 0x40.toCInt()

public val ARPHRD_NETROM: UShort = 0u.toUShort()

public val ARPHRD_ETHER: UShort = 1u.toUShort()

public val ARPHRD_EETHER: UShort = 2u.toUShort()

public val ARPHRD_AX25: UShort = 3u.toUShort()

public val ARPHRD_PRONET: UShort = 4u.toUShort()

public val ARPHRD_CHAOS: UShort = 5u.toUShort()

public val ARPHRD_IEEE802: UShort = 6u.toUShort()

public val ARPHRD_ARCNET: UShort = 7u.toUShort()

public val ARPHRD_APPLETLK: UShort = 8u.toUShort()

public val ARPHRD_DLCI: UShort = 15u.toUShort()

public val ARPHRD_ATM: UShort = 19u.toUShort()

public val ARPHRD_METRICOM: UShort = 23u.toUShort()

public val ARPHRD_IEEE1394: UShort = 24u.toUShort()

public val ARPHRD_EUI64: UShort = 27u.toUShort()

public val ARPHRD_INFINIBAND: UShort = 32u.toUShort()

public val ARPHRD_SLIP: UShort = 256u.toUShort()

public val ARPHRD_CSLIP: UShort = 257u.toUShort()

public val ARPHRD_SLIP6: UShort = 258u.toUShort()

public val ARPHRD_CSLIP6: UShort = 259u.toUShort()

public val ARPHRD_RSRVD: UShort = 260u.toUShort()

public val ARPHRD_ADAPT: UShort = 264u.toUShort()

public val ARPHRD_ROSE: UShort = 270u.toUShort()

public val ARPHRD_X25: UShort = 271u.toUShort()

public val ARPHRD_HWX25: UShort = 272u.toUShort()

public val ARPHRD_CAN: UShort = 280u.toUShort()

public val ARPHRD_PPP: UShort = 512u.toUShort()

public val ARPHRD_CISCO: UShort = 513u.toUShort()

public val ARPHRD_HDLC: UShort by lazy {
    ARPHRD_CISCO
}

public val ARPHRD_LAPB: UShort = 516u.toUShort()

public val ARPHRD_DDCMP: UShort = 517u.toUShort()

public val ARPHRD_RAWHDLC: UShort = 518u.toUShort()

public val ARPHRD_TUNNEL: UShort = 768u.toUShort()

public val ARPHRD_TUNNEL6: UShort = 769u.toUShort()

public val ARPHRD_FRAD: UShort = 770u.toUShort()

public val ARPHRD_SKIP: UShort = 771u.toUShort()

public val ARPHRD_LOOPBACK: UShort = 772u.toUShort()

public val ARPHRD_LOCALTLK: UShort = 773u.toUShort()

public val ARPHRD_FDDI: UShort = 774u.toUShort()

public val ARPHRD_BIF: UShort = 775u.toUShort()

public val ARPHRD_SIT: UShort = 776u.toUShort()

public val ARPHRD_IPDDP: UShort = 777u.toUShort()

public val ARPHRD_IPGRE: UShort = 778u.toUShort()

public val ARPHRD_PIMREG: UShort = 779u.toUShort()

public val ARPHRD_HIPPI: UShort = 780u.toUShort()

public val ARPHRD_ASH: UShort = 781u.toUShort()

public val ARPHRD_ECONET: UShort = 782u.toUShort()

public val ARPHRD_IRDA: UShort = 783u.toUShort()

public val ARPHRD_FCPP: UShort = 784u.toUShort()

public val ARPHRD_FCAL: UShort = 785u.toUShort()

public val ARPHRD_FCPL: UShort = 786u.toUShort()

public val ARPHRD_FCFABRIC: UShort = 787u.toUShort()

public val ARPHRD_IEEE802_TR: UShort = 800u.toUShort()

public val ARPHRD_IEEE80211: UShort = 801u.toUShort()

public val ARPHRD_IEEE80211_PRISM: UShort = 802u.toUShort()

public val ARPHRD_IEEE80211_RADIOTAP: UShort = 803u.toUShort()

public val ARPHRD_IEEE802154: UShort = 804u.toUShort()

public val ARPHRD_VOID: UShort = 0xFFFFu.toUShort()

public val ARPHRD_NONE: UShort = 0xFFFEu.toUShort()

// linux/ifTun.h
// TUNSETIFF ifr flags
public val IFF_TUN: CInt = 0x0001.toCInt()

public val IFF_TAP: CInt = 0x0002.toCInt()

public val IFF_NAPI: CInt = 0x0010.toCInt()

public val IFF_NAPI_FRAGS: CInt = 0x0020.toCInt()

// Used in TUNSETIFF to bring up tun/tap without carrier
public val IFF_NO_CARRIER: CInt = 0x0040.toCInt()

public val IFF_NO_PI: CInt = 0x1000.toCInt()

// Read queue size
public val TUN_READQ_SIZE: CShort = 500.toCShort()

// TUN device type flags: deprecated. Use IFF_TUN/IFF_TAP instead.
public val TUN_TUN_DEV: CShort by lazy {
    IFF_TUN.toInt().toCShort()
}

public val TUN_TAP_DEV: CShort by lazy {
    IFF_TAP.toInt().toCShort()
}

public val TUN_TYPE_MASK: CShort = 0x000f.toCShort()

// This flag has no real effect
public val IFF_ONE_QUEUE: CInt = 0x2000.toCInt()

public val IFF_VNET_HDR: CInt = 0x4000.toCInt()

public val IFF_TUN_EXCL: CInt = 0x8000.toCInt()

public val IFF_MULTI_QUEUE: CInt = 0x0100.toCInt()

public val IFF_ATTACH_QUEUE: CInt = 0x0200.toCInt()

public val IFF_DETACH_QUEUE: CInt = 0x0400.toCInt()

// read-only flag
public val IFF_PERSIST: CInt = 0x0800.toCInt()

public val IFF_NOFILTER: CInt = 0x1000.toCInt()

// Socket options
public val TUN_TX_TIMESTAMP: CInt = 1.toCInt()

// Features for GSO (TUNSETOFFLOAD)
public val TUN_F_CSUM: CUint = 0x01u.toCUint()

public val TUN_F_TSO4: CUint = 0x02u.toCUint()

public val TUN_F_TSO6: CUint = 0x04u.toCUint()

public val TUN_F_TSO_ECN: CUint = 0x08u.toCUint()

public val TUN_F_UFO: CUint = 0x10u.toCUint()

public val TUN_F_USO4: CUint = 0x20u.toCUint()

public val TUN_F_USO6: CUint = 0x40u.toCUint()

// Protocol info prepended to the packets (when IFF_NO_PI is not set)
public val TUN_PKT_STRIP: CInt = 0x0001.toCInt()

// Accept all multicast packets
public val TUN_FLT_ALLMULTI: CInt = 0x0001.toCInt()

// Ioctl operation codes
public val T_TYPE: UInt by lazy {
    (84u.toUByte()).toUInt()
}

public val ADFS_SUPER_MAGIC: CLong = 0x0000adf5.toCLong()

public val AFFS_SUPER_MAGIC: CLong = 0x0000adff.toCLong()

public val AFS_SUPER_MAGIC: CLong = 0x5346414f.toCLong()

public val AUTOFS_SUPER_MAGIC: CLong = 0x0187.toCLong()

public val BPF_FS_MAGIC: CLong = 0xcafe4a11L.toCLong()

public val BTRFS_SUPER_MAGIC: CLong = 0x9123683eL.toCLong()

public val CGROUP2_SUPER_MAGIC: CLong = 0x63677270.toCLong()

public val CGROUP_SUPER_MAGIC: CLong = 0x27e0eb.toCLong()

public val CODA_SUPER_MAGIC: CLong = 0x73757245.toCLong()

public val CRAMFS_MAGIC: CLong = 0x28cd3d45.toCLong()

public val DEBUGFS_MAGIC: CLong = 0x64626720.toCLong()

public val DEVPTS_SUPER_MAGIC: CLong = 0x1cd1.toCLong()

public val ECRYPTFS_SUPER_MAGIC: CLong = 0xf15f.toCLong()

public val EFS_SUPER_MAGIC: CLong = 0x00414a53.toCLong()

public val EXT2_SUPER_MAGIC: CLong = 0x0000ef53.toCLong()

public val EXT3_SUPER_MAGIC: CLong = 0x0000ef53.toCLong()

public val EXT4_SUPER_MAGIC: CLong = 0x0000ef53.toCLong()

public val F2FS_SUPER_MAGIC: CLong = 0xf2f52010L.toCLong()

public val FUSE_SUPER_MAGIC: CLong = 0x65735546.toCLong()

public val FUTEXFS_SUPER_MAGIC: CLong = 0xbad1dea.toCLong()

public val HOSTFS_SUPER_MAGIC: CLong = 0x00c0ffee.toCLong()

public val HPFS_SUPER_MAGIC: CLong = 0xf995e849L.toCLong()

public val HUGETLBFS_MAGIC: CLong = 0x958458f6L.toCLong()

public val ISOFS_SUPER_MAGIC: CLong = 0x00009660.toCLong()

public val JFFS2_SUPER_MAGIC: CLong = 0x000072b6.toCLong()

public val MINIX2_SUPER_MAGIC2: CLong = 0x00002478.toCLong()

public val MINIX2_SUPER_MAGIC: CLong = 0x00002468.toCLong()

public val MINIX3_SUPER_MAGIC: CLong = 0x4d5a.toCLong()

public val MINIX_SUPER_MAGIC2: CLong = 0x0000138f.toCLong()

public val MINIX_SUPER_MAGIC: CLong = 0x0000137f.toCLong()

public val MSDOS_SUPER_MAGIC: CLong = 0x00004d44.toCLong()

public val NCP_SUPER_MAGIC: CLong = 0x0000564c.toCLong()

public val NFS_SUPER_MAGIC: CLong = 0x00006969.toCLong()

public val NILFS_SUPER_MAGIC: CLong = 0x3434.toCLong()

public val OCFS2_SUPER_MAGIC: CLong = 0x7461636f.toCLong()

public val OPENPROM_SUPER_MAGIC: CLong = 0x00009fa1.toCLong()

public val OVERLAYFS_SUPER_MAGIC: CLong = 0x794c7630.toCLong()

public val PROC_SUPER_MAGIC: CLong = 0x00009fa0.toCLong()

public val QNX4_SUPER_MAGIC: CLong = 0x0000002f.toCLong()

public val QNX6_SUPER_MAGIC: CLong = 0x68191122.toCLong()

public val RDTGROUP_SUPER_MAGIC: CLong = 0x7655821.toCLong()

public val REISERFS_SUPER_MAGIC: CLong = 0x52654973.toCLong()

public val SECURITYFS_MAGIC: CLong = 0x73636673.toCLong()

public val SELINUX_MAGIC: CLong = 0xf97cff8cL.toCLong()

public val SMACK_MAGIC: CLong = 0x43415d53.toCLong()

public val SMB_SUPER_MAGIC: CLong = 0x0000517b.toCLong()

public val SYSFS_MAGIC: CLong = 0x62656572.toCLong()

public val TMPFS_MAGIC: CLong = 0x01021994.toCLong()

public val TRACEFS_MAGIC: CLong = 0x74726163.toCLong()

public val UDF_SUPER_MAGIC: CLong = 0x15013346.toCLong()

public val USBDEVICE_SUPER_MAGIC: CLong = 0x00009fa2.toCLong()

public val XENFS_SUPER_MAGIC: CLong = 0xabba1974L.toCLong()

public val NSFS_MAGIC: CLong = 0x6e736673.toCLong()

public val AT_STATX_SYNC_TYPE: CInt = 0x6000.toCInt()

public val AT_STATX_SYNC_AS_STAT: CInt = 0x0000.toCInt()

public val AT_STATX_FORCE_SYNC: CInt = 0x2000.toCInt()

public val AT_STATX_DONT_SYNC: CInt = 0x4000.toCInt()

public val STATX_TYPE: CUint = 0x0001u.toCUint()

public val STATX_MODE: CUint = 0x0002u.toCUint()

public val STATX_NLINK: CUint = 0x0004u.toCUint()

public val STATX_UID: CUint = 0x0008u.toCUint()

public val STATX_GID: CUint = 0x0010u.toCUint()

public val STATX_ATIME: CUint = 0x0020u.toCUint()

public val STATX_MTIME: CUint = 0x0040u.toCUint()

public val STATX_CTIME: CUint = 0x0080u.toCUint()

public val STATX_INO: CUint = 0x0100u.toCUint()

public val STATX_SIZE: CUint = 0x0200u.toCUint()

public val STATX_BLOCKS: CUint = 0x0400u.toCUint()

public val STATX_BASIC_STATS: CUint = 0x07ffu.toCUint()

public val STATX_BTIME: CUint = 0x0800u.toCUint()

public val STATX_ALL: CUint = 0x0fffu.toCUint()

public val STATX_MNT_ID: CUint = 0x1000u.toCUint()

public val STATX_DIOALIGN: CUint = 0x2000u.toCUint()

public val STATX_RESERVED: CInt = 0x80000000L.toCInt()

public val STATX_ATTR_COMPRESSED: CInt = 0x0004.toCInt()

public val STATX_ATTR_IMMUTABLE: CInt = 0x0010.toCInt()

public val STATX_ATTR_APPEND: CInt = 0x0020.toCInt()

public val STATX_ATTR_NODUMP: CInt = 0x0040.toCInt()

public val STATX_ATTR_ENCRYPTED: CInt = 0x0800.toCInt()

public val STATX_ATTR_AUTOMOUNT: CInt = 0x1000.toCInt()

public val STATX_ATTR_MOUNT_ROOT: CInt = 0x2000.toCInt()

public val STATX_ATTR_VERITY: CInt = 0x100000.toCInt()

public val STATX_ATTR_DAX: CInt = 0x200000.toCInt()

public val IOC_NRBITS: UInt = 8u

public val IOC_TYPEBITS: UInt = 8u

// https://github.com/torvalds/linux/blob/b311c1b497e51a628aa89e7cb954481e5f9dced2/include/uapi/asm-generic/ioctl.h
public val IOC_SIZEBITS: UInt = 14u

public val IOC_DIRBITS: UInt = 2u

public val IOC_NONE: UInt = 0u

public val IOC_WRITE: UInt = 1u

public val IOC_READ: UInt = 2u

public val IOC_NRMASK: UInt by lazy {
    (1u shl IOC_NRBITS.toInt()) - 1u
}

public val IOC_TYPEMASK: UInt by lazy {
    (1u shl IOC_TYPEBITS.toInt()) - 1u
}

public val IOC_SIZEMASK: UInt by lazy {
    (1u shl IOC_SIZEBITS.toInt()) - 1u
}

public val IOC_DIRMASK: UInt by lazy {
    (1u shl IOC_DIRBITS.toInt()) - 1u
}

public val IOC_NRSHIFT: UInt = 0u

public val IOC_TYPESHIFT: UInt by lazy {
    IOC_NRSHIFT + IOC_NRBITS
}

public val IOC_SIZESHIFT: UInt by lazy {
    IOC_TYPESHIFT + IOC_TYPEBITS
}

public val IOC_DIRSHIFT: UInt by lazy {
    IOC_SIZESHIFT + IOC_SIZEBITS
}

public val TUNSETNOCSUM: Ioctl by lazy {
    iow<CInt>(T_TYPE, 200u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETDEBUG: Ioctl by lazy {
    iow<CInt>(T_TYPE, 201u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETIFF: Ioctl by lazy {
    iow<CInt>(T_TYPE, 202u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETPERSIST: Ioctl by lazy {
    iow<CInt>(T_TYPE, 203u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETOWNER: Ioctl by lazy {
    iow<CInt>(T_TYPE, 204u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETLINK: Ioctl by lazy {
    iow<CInt>(T_TYPE, 205u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETGROUP: Ioctl by lazy {
    iow<CInt>(T_TYPE, 206u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETFEATURES: Ioctl by lazy {
    ior<CInt>(T_TYPE, 207u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETOFFLOAD: Ioctl by lazy {
    iow<CInt>(T_TYPE, 208u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETTXFILTER: Ioctl by lazy {
    iow<CInt>(T_TYPE, 209u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETIFF: Ioctl by lazy {
    ior<CInt>(T_TYPE, 210u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETSNDBUF: Ioctl by lazy {
    ior<CInt>(T_TYPE, 211u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETSNDBUF: Ioctl by lazy {
    iow<CInt>(T_TYPE, 212u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNATTACHFILTER: Ioctl by lazy {
    iow<SockFprog>(T_TYPE, 213u, typeLayoutT = SockFprog.typeLayout())
}

public val TUNDETACHFILTER: Ioctl by lazy {
    iow<SockFprog>(T_TYPE, 214u, typeLayoutT = SockFprog.typeLayout())
}

public val TUNGETVNETHDRSZ: Ioctl by lazy {
    ior<CInt>(T_TYPE, 215u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETVNETHDRSZ: Ioctl by lazy {
    iow<CInt>(T_TYPE, 216u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETQUEUE: Ioctl by lazy {
    iow<CInt>(T_TYPE, 217u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETIFINDEX: Ioctl by lazy {
    iow<CInt>(T_TYPE, 218u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETFILTER: Ioctl by lazy {
    ior<SockFprog>(T_TYPE, 219u, typeLayoutT = SockFprog.typeLayout())
}

public val TUNSETVNETLE: Ioctl by lazy {
    iow<CInt>(T_TYPE, 220u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETVNETLE: Ioctl by lazy {
    ior<CInt>(T_TYPE, 221u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETVNETBE: Ioctl by lazy {
    iow<CInt>(T_TYPE, 222u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETVNETBE: Ioctl by lazy {
    ior<CInt>(T_TYPE, 223u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETSTEERINGEBPF: Ioctl by lazy {
    ior<CInt>(T_TYPE, 224u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETFILTEREBPF: Ioctl by lazy {
    ior<CInt>(T_TYPE, 225u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNSETCARRIER: Ioctl by lazy {
    iow<CInt>(T_TYPE, 226u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val TUNGETDEVNETNS: Ioctl by lazy {
    io(T_TYPE, 227u)
}

// linux/fs.h
public val FS_IOC_GETFLAGS: Ioctl by lazy {
    ior<CLong>('f'.code.toUInt(), 1u, typeLayoutT = PrimitiveLayouts.C_LONG)
}

public val FS_IOC_SETFLAGS: Ioctl by lazy {
    iow<CLong>('f'.code.toUInt(), 2u, typeLayoutT = PrimitiveLayouts.C_LONG)
}

public val FS_IOC_GETVERSION: Ioctl by lazy {
    ior<CLong>('v'.code.toUInt(), 1u, typeLayoutT = PrimitiveLayouts.C_LONG)
}

public val FS_IOC_SETVERSION: Ioctl by lazy {
    iow<CLong>('v'.code.toUInt(), 2u, typeLayoutT = PrimitiveLayouts.C_LONG)
}

public val FS_IOC32_GETFLAGS: Ioctl by lazy {
    ior<CInt>('f'.code.toUInt(), 1u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val FS_IOC32_SETFLAGS: Ioctl by lazy {
    iow<CInt>('f'.code.toUInt(), 2u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val FS_IOC32_GETVERSION: Ioctl by lazy {
    ior<CInt>('v'.code.toUInt(), 1u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val FS_IOC32_SETVERSION: Ioctl by lazy {
    iow<CInt>('v'.code.toUInt(), 2u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val FICLONE: Ioctl by lazy {
    iow<CInt>(0x94u, 9u, typeLayoutT = PrimitiveLayouts.C_INT)
}

public val FICLONERANGE: Ioctl by lazy {
    iow<FileCloneRange>(0x94u, 13u, typeLayoutT = FileCloneRange.typeLayout())
}
