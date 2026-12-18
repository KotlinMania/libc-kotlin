package io.github.kotlinmania.libc.unix.cygwin

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public val FD_SETSIZE: Usize = 1024u.toUsize()

public val CPU_SETSIZE: CInt = 0x400.toCInt()

// siCode values for SIGBUS signal
public val BUS_ADRALN: CInt = 25.toCInt()

public val BUS_ADRERR: CInt = 26.toCInt()

public val BUS_OBJERR: CInt = 27.toCInt()

// siCode values for SIGCHLD signal
public val CLD_EXITED: CInt = 28.toCInt()

public val CLD_KILLED: CInt = 29.toCInt()

public val CLD_DUMPED: CInt = 30.toCInt()

public val CLD_TRAPPED: CInt = 31.toCInt()

public val CLD_STOPPED: CInt = 32.toCInt()

public val CLD_CONTINUED: CInt = 33.toCInt()

public val SIGEV_SIGNAL: CInt = 0.toCInt()

public val SIGEV_NONE: CInt = 1.toCInt()

public val SIGEV_THREAD: CInt = 2.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val SA_NOCLDWAIT: CInt = 0.toCInt()

// Note: does not exist on Cygwin!
public val SA_SIGINFO: CInt = 0x00000002.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_ONSTACK: CInt = 0x20000000.toCInt()

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val MINSIGSTKSZ: SizeT = 8192u.toUsize()

public val SIGSTKSZ: SizeT = 32768u.toUsize()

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

public val SIGURG: CInt = 16.toCInt()

public val SIGSTOP: CInt = 17.toCInt()

public val SIGTSTP: CInt = 18.toCInt()

public val SIGCONT: CInt = 19.toCInt()

public val SIGCHLD: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGIO: CInt = 23.toCInt()

public val SIGPOLL: CInt = 23.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGPWR: CInt = 29.toCInt()

public val SIGUSR1: CInt = 30.toCInt()

public val SIGUSR2: CInt = 31.toCInt()

public val SS_ONSTACK: CInt = 0x1.toCInt()

public val SS_DISABLE: CInt = 0x2.toCInt()

public val SIG_SETMASK: CInt = 0.toCInt()

public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val TIMER_ABSTIME: CInt = 4.toCInt()

public val CLOCK_REALTIME_COARSE: ClockidT = 0u.toCUlong()

public val CLOCK_REALTIME: ClockidT = 1u.toCUlong()

public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 2u.toCUlong()

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 3u.toCUlong()

public val CLOCK_MONOTONIC: ClockidT = 4u.toCUlong()

public val CLOCK_MONOTONIC_RAW: ClockidT = 5u.toCUlong()

public val CLOCK_MONOTONIC_COARSE: ClockidT = 6u.toCUlong()

public val CLOCK_BOOTTIME: ClockidT = 7u.toCUlong()

public val CLOCK_REALTIME_ALARM: ClockidT = 8u.toCUlong()

public val CLOCK_BOOTTIME_ALARM: ClockidT = 9u.toCUlong()

public val ITIMER_REAL: CInt = 0.toCInt()

public val ITIMER_VIRTUAL: CInt = 1.toCInt()

public val ITIMER_PROF: CInt = 2.toCInt()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val RLIMIT_CPU: CInt = 0.toCInt()

public val RLIMIT_FSIZE: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_STACK: CInt = 3.toCInt()

public val RLIMIT_CORE: CInt = 4.toCInt()

public val RLIMIT_NOFILE: CInt = 5.toCInt()

public val RLIMIT_AS: CInt = 6.toCInt()

public val RLIM_NLIMITS: CInt = 7.toCInt()

public val RLIMIT_NLIMITS: CInt = RLIM_NLIMITS

public val RLIM_INFINITY: RlimT = (0u.toCUlong()).inv()

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY

public val RUSAGE_SELF: CInt = 0.toCInt()

public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val IFF_UP: CInt = 0x1.toCInt()

// interface is up
public val IFF_BROADCAST: CInt = 0x2.toCInt()

// broadcast address valid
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
public val IFF_MULTICAST: CInt = 0x1000.toCInt()

// supports multicast
public val IFF_LOWER_UP: CInt = 0x10000.toCInt()

// driver signals L1 up
public val IFF_DORMANT: CInt = 0x20000.toCInt()

// driver signals dormant
public val IF_NAMESIZE: SizeT = 44u.toUsize()

public val IFNAMSIZ: SizeT = IF_NAMESIZE

public val FIONREAD: CInt = 0x4008667f.toCInt()

public val FIONBIO: CInt = 0x8004667eL.toCInt()

public val FIOASYNC: CInt = 0x8008667dL.toCInt()

public val FIOCLEX: CInt = 0.toCInt()

// Note: does not exist on Cygwin!
public val SIOCGIFCONF: CUlong = 0x80107364u.toCUlong()

public val SIOCGIFFLAGS: CUlong = 0x80507365u.toCUlong()

public val SIOCGIFADDR: CUlong = 0x80507366u.toCUlong()

public val SIOCGIFBRDADDR: CUlong = 0x80507367u.toCUlong()

public val SIOCGIFNETMASK: CUlong = 0x80507368u.toCUlong()

public val SIOCGIFHWADDR: CUlong = 0x80507369u.toCUlong()

public val SIOCGIFMETRIC: CUlong = 0x8050736au.toCUlong()

public val SIOCGIFMTU: CUlong = 0x8050736bu.toCUlong()

public val SIOCGIFINDEX: CUlong = 0x8050736cu.toCUlong()

public val SIOGIFINDEX: CUlong = SIOCGIFINDEX

public val SIOCGIFDSTADDR: CUlong = 0x8050736eu.toCUlong()

public val SOL_SOCKET: CInt = 0xffff.toCInt()

public val SO_DEBUG: CInt = 1.toCInt()

public val SO_ACCEPTCONN: CInt = 0x0002.toCInt()

public val SO_REUSEADDR: CInt = 0x0004.toCInt()

public val SO_KEEPALIVE: CInt = 0x0008.toCInt()

public val SO_DONTROUTE: CInt = 0x0010.toCInt()

public val SO_BROADCAST: CInt = 0x0020.toCInt()

public val SO_USELOOPBACK: CInt = 0x0040.toCInt()

public val SO_LINGER: CInt = 0x0080.toCInt()

public val SO_OOBINLINE: CInt = 0x0100.toCInt()

public val SO_PEERCRED: CInt = 0x0200.toCInt()

public val SO_PASSCRED: CInt = 0x0400.toCInt()

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_SNDLOWAT: CInt = 0x1003.toCInt()

public val SO_RCVLOWAT: CInt = 0x1004.toCInt()

public val SO_SNDTIMEO: CInt = 0x1005.toCInt()

public val SO_RCVTIMEO: CInt = 0x1006.toCInt()

public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

public val SCM_RIGHTS: CInt = 0x01.toCInt()

public val SCM_CREDENTIALS: CInt = 0x02.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOCK_NONBLOCK: CInt = 0x01000000.toCInt()

public val SOCK_CLOEXEC: CInt = 0x02000000.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

public val AF_UNIX: CInt = AF_LOCAL

public val AF_INET: CInt = 2.toCInt()

public val AF_IMPLINK: CInt = 3.toCInt()

public val AF_PUP: CInt = 4.toCInt()

public val AF_CHAOS: CInt = 5.toCInt()

public val AF_NS: CInt = 6.toCInt()

public val AF_ISO: CInt = 7.toCInt()

public val AF_OSI: CInt = AF_ISO

public val AF_ECMA: CInt = 8.toCInt()

public val AF_DATAKIT: CInt = 9.toCInt()

public val AF_CCITT: CInt = 10.toCInt()

public val AF_SNA: CInt = 11.toCInt()

public val AF_DE_CNET: CInt = 12.toCInt()

public val AF_DLI: CInt = 13.toCInt()

public val AF_LAT: CInt = 14.toCInt()

public val AF_HYLINK: CInt = 15.toCInt()

public val AF_APPLETALK: CInt = 16.toCInt()

public val AF_NETBIOS: CInt = 17.toCInt()

public val AF_INET6: CInt = 23.toCInt()

public val PF_UNSPEC: CInt = AF_UNSPEC

public val PF_LOCAL: CInt = AF_LOCAL

public val PF_UNIX: CInt = PF_LOCAL

public val PF_INET: CInt = AF_INET

public val PF_IMPLINK: CInt = AF_IMPLINK

public val PF_PUP: CInt = AF_PUP

public val PF_CHAOS: CInt = AF_CHAOS

public val PF_NS: CInt = AF_NS

public val PF_ISO: CInt = AF_ISO

public val PF_OSI: CInt = AF_ISO

public val PF_DATAKIT: CInt = AF_DATAKIT

public val PF_CCITT: CInt = AF_CCITT

public val PF_SNA: CInt = AF_SNA

public val PF_DE_CNET: CInt = AF_DE_CNET

public val PF_DLI: CInt = AF_DLI

public val PF_LAT: CInt = AF_LAT

public val PF_HYLINK: CInt = AF_HYLINK

public val PF_APPLETALK: CInt = AF_APPLETALK

public val PF_NETBIOS: CInt = AF_NETBIOS

public val PF_INET6: CInt = AF_INET6

public val SOMAXCONN: CInt = 0x7fffffff.toCInt()

public val MSG_OOB: CInt = 0x1.toCInt()

public val MSG_PEEK: CInt = 0x2.toCInt()

public val MSG_DONTROUTE: CInt = 0x4.toCInt()

public val MSG_WAITALL: CInt = 0x8.toCInt()

public val MSG_DONTWAIT: CInt = 0x10.toCInt()

public val MSG_NOSIGNAL: CInt = 0x20.toCInt()

public val MSG_TRUNC: CInt = 0x0100.toCInt()

public val MSG_CTRUNC: CInt = 0x0200.toCInt()

public val MSG_BCAST: CInt = 0x0400.toCInt()

public val MSG_MCAST: CInt = 0x0800.toCInt()

public val MSG_CMSG_CLOEXEC: CInt = 0x1000.toCInt()

public val MSG_EOR: CInt = 0x8000.toCInt()

public val SOL_IP: CInt = 0.toCInt()

public val SOL_IPV6: CInt = 41.toCInt()

public val SOL_TCP: CInt = 6.toCInt()

public val SOL_UDP: CInt = 17.toCInt()

public val IPTOS_LOWDELAY: UByte = 0x10u.toUByte()

public val IPTOS_THROUGHPUT: UByte = 0x08u.toUByte()

public val IPTOS_RELIABILITY: UByte = 0x04u.toUByte()

public val IPTOS_LOWCOST: UByte = 0x02u.toUByte()

public val IPTOS_MINCOST: UByte = IPTOS_LOWCOST

public val IP_DEFAULT_MULTICAST_TTL: CInt = 1.toCInt()

public val IP_DEFAULT_MULTICAST_LOOP: CInt = 1.toCInt()

public val IP_OPTIONS: CInt = 1.toCInt()

public val IP_HDRINCL: CInt = 2.toCInt()

public val IP_TOS: CInt = 3.toCInt()

public val IP_TTL: CInt = 4.toCInt()

public val IP_MULTICAST_IF: CInt = 9.toCInt()

public val IP_MULTICAST_TTL: CInt = 10.toCInt()

public val IP_MULTICAST_LOOP: CInt = 11.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 13.toCInt()

public val IP_ADD_SOURCE_MEMBERSHIP: CInt = 15.toCInt()

public val IP_DROP_SOURCE_MEMBERSHIP: CInt = 16.toCInt()

public val IP_BLOCK_SOURCE: CInt = 17.toCInt()

public val IP_UNBLOCK_SOURCE: CInt = 18.toCInt()

public val IP_PKTINFO: CInt = 19.toCInt()

public val IP_RECVTTL: CInt = 21.toCInt()

public val IP_UNICAST_IF: CInt = 31.toCInt()

public val IP_RECVTOS: CInt = 40.toCInt()

public val IP_MTU_DISCOVER: CInt = 71.toCInt()

public val IP_MTU: CInt = 73.toCInt()

public val IP_RECVERR: CInt = 75.toCInt()

public val IP_PMTUDISC_WANT: CInt = 0.toCInt()

public val IP_PMTUDISC_DO: CInt = 1.toCInt()

public val IP_PMTUDISC_DONT: CInt = 2.toCInt()

public val IP_PMTUDISC_PROBE: CInt = 3.toCInt()

public val IPV6_HOPOPTS: CInt = 1.toCInt()

public val IPV6_HDRINCL: CInt = 2.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 4.toCInt()

public val IPV6_MULTICAST_IF: CInt = 9.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 10.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 11.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 13.toCInt()

public val IPV6_JOIN_GROUP: CInt = 12.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 13.toCInt()

public val IPV6_DONTFRAG: CInt = 14.toCInt()

public val IPV6_PKTINFO: CInt = 19.toCInt()

public val IPV6_HOPLIMIT: CInt = 21.toCInt()

public val IPV6_CHECKSUM: CInt = 26.toCInt()

public val IPV6_V6ONLY: CInt = 27.toCInt()

public val IPV6_UNICAST_IF: CInt = 31.toCInt()

public val IPV6_RTHDR: CInt = 32.toCInt()

public val IPV6_RECVRTHDR: CInt = 38.toCInt()

public val IPV6_TCLASS: CInt = 39.toCInt()

public val IPV6_RECVTCLASS: CInt = 40.toCInt()

public val IPV6_MTU_DISCOVER: CInt = 71.toCInt()

public val IPV6_MTU: CInt = 72.toCInt()

public val IPV6_RECVERR: CInt = 75.toCInt()

public val IPV6_PMTUDISC_WANT: CInt = 0.toCInt()

public val IPV6_PMTUDISC_DO: CInt = 1.toCInt()

public val IPV6_PMTUDISC_DONT: CInt = 2.toCInt()

public val IPV6_PMTUDISC_PROBE: CInt = 3.toCInt()

public val MCAST_JOIN_GROUP: CInt = 41.toCInt()

public val MCAST_LEAVE_GROUP: CInt = 42.toCInt()

public val MCAST_BLOCK_SOURCE: CInt = 43.toCInt()

public val MCAST_UNBLOCK_SOURCE: CInt = 44.toCInt()

public val MCAST_JOIN_SOURCE_GROUP: CInt = 45.toCInt()

public val MCAST_LEAVE_SOURCE_GROUP: CInt = 46.toCInt()

public val MCAST_INCLUDE: CInt = 0.toCInt()

public val MCAST_EXCLUDE: CInt = 1.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val S_BLKSIZE: ModeT = 1024u

public val S_IREAD: ModeT = 256u

public val S_IWRITE: ModeT = 128u

public val S_IEXEC: ModeT = 64u

public val S_ENFMT: ModeT = 1024u

public val S_IFMT: ModeT = 61440u

public val S_IFDIR: ModeT = 16384u

public val S_IFCHR: ModeT = 8192u

public val S_IFBLK: ModeT = 24576u

public val S_IFREG: ModeT = 32768u

public val S_IFLNK: ModeT = 40960u

public val S_IFSOCK: ModeT = 49152u

public val S_IFIFO: ModeT = 4096u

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

public val UTIME_NOW: CLong = -2.toCLong()

public val UTIME_OMIT: CLong = -1.toCLong()

public val ARG_MAX: CInt = 32000.toCInt()

public val CHILD_MAX: CInt = 256.toCInt()

public val IOV_MAX: CInt = 1024.toCInt()

public val PTHREAD_STACK_MIN: SizeT = 65536u.toUsize()

public val PATH_MAX: CInt = 4096.toCInt()

public val PIPE_BUF: Usize = 4096u.toUsize()

public val NGROUPS_MAX: CInt = 1024.toCInt()

public val FILENAME_MAX: CInt = 4096.toCInt()

public val FORK_RELOAD: CInt = 1.toCInt()

public val FORK_NO_RELOAD: CInt = 0.toCInt()

public val RTLD_LOCAL: CInt = 0.toCInt()

public val RTLD_LAZY: CInt = 1.toCInt()

public val RTLD_NOW: CInt = 2.toCInt()

public val RTLD_GLOBAL: CInt = 4.toCInt()

public val RTLD_NODELETE: CInt = 8.toCInt()

public val RTLD_NOLOAD: CInt = 16.toCInt()

public val RTLD_DEEPBIND: CInt = 32.toCInt()

/**
 * IP6 hop-by-hop options
 */
public val IPPROTO_HOPOPTS: CInt = 0.toCInt()

/**
 * gateway mgmt protocol
 */
public val IPPROTO_IGMP: CInt = 2.toCInt()

/**
 * IPIP tunnels (older KA9Q tunnels use 94)
 */
public val IPPROTO_IPIP: CInt = 4.toCInt()

/**
 * exterior gateway protocol
 */
public val IPPROTO_EGP: CInt = 8.toCInt()

/**
 * pup
 */
public val IPPROTO_PUP: CInt = 12.toCInt()

/**
 * xns idp
 */
public val IPPROTO_IDP: CInt = 22.toCInt()

/**
 * IP6 routing header
 */
public val IPPROTO_ROUTING: CInt = 43.toCInt()

/**
 * IP6 fragmentation header
 */
public val IPPROTO_FRAGMENT: CInt = 44.toCInt()

/**
 * IP6 Encap Sec. Payload
 */
public val IPPROTO_ESP: CInt = 50.toCInt()

/**
 * IP6 Auth Header
 */
public val IPPROTO_AH: CInt = 51.toCInt()

/**
 * IP6 no next header
 */
public val IPPROTO_NONE: CInt = 59.toCInt()

/**
 * IP6 destination option
 */
public val IPPROTO_DSTOPTS: CInt = 60.toCInt()

public val IPPROTO_RAW: CInt = 255.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

public val AI_PASSIVE: CInt = 0x1.toCInt()

public val AI_CANONNAME: CInt = 0x2.toCInt()

public val AI_NUMERICHOST: CInt = 0x4.toCInt()

public val AI_NUMERICSERV: CInt = 0x8.toCInt()

public val AI_ALL: CInt = 0x100.toCInt()

public val AI_ADDRCONFIG: CInt = 0x400.toCInt()

public val AI_V4MAPPED: CInt = 0x800.toCInt()

public val NI_NOFQDN: CInt = 0x1.toCInt()

public val NI_NUMERICHOST: CInt = 0x2.toCInt()

public val NI_NAMEREQD: CInt = 0x4.toCInt()

public val NI_NUMERICSERV: CInt = 0x8.toCInt()

public val NI_DGRAM: CInt = 0x10.toCInt()

public val NI_MAXHOST: CInt = 1025.toCInt()

public val NI_MAXSERV: CInt = 32.toCInt()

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

public val UT_LINESIZE: Usize = 16u.toUsize()

public val UT_NAMESIZE: Usize = 16u.toUsize()

public val UT_HOSTSIZE: Usize = 256u.toUsize()

public val UT_IDLEN: Usize = 2u.toUsize()

public val RUN_LVL: CShort = 1.toCShort()

public val BOOT_TIME: CShort = 2.toCShort()

public val NEW_TIME: CShort = 3.toCShort()

public val OLD_TIME: CShort = 4.toCShort()

public val INIT_PROCESS: CShort = 5.toCShort()

public val LOGIN_PROCESS: CShort = 6.toCShort()

public val USER_PROCESS: CShort = 7.toCShort()

public val DEAD_PROCESS: CShort = 8.toCShort()

public val POLLIN: CShort = 0x1.toCShort()

public val POLLPRI: CShort = 0x2.toCShort()

public val POLLOUT: CShort = 0x4.toCShort()

public val POLLERR: CShort = 0x8.toCShort()

public val POLLHUP: CShort = 0x10.toCShort()

public val POLLNVAL: CShort = 0x20.toCShort()

public val POLLRDNORM: CShort = 0x1.toCShort()

public val POLLRDBAND: CShort = 0x2.toCShort()

public val POLLWRNORM: CShort = 0x4.toCShort()

public val POLLWRBAND: CShort = 0x4.toCShort()

public val LC_ALL: CInt = 0.toCInt()

public val LC_COLLATE: CInt = 1.toCInt()

public val LC_CTYPE: CInt = 2.toCInt()

public val LC_MONETARY: CInt = 3.toCInt()

public val LC_NUMERIC: CInt = 4.toCInt()

public val LC_TIME: CInt = 5.toCInt()

public val LC_MESSAGES: CInt = 6.toCInt()

public val LC_ALL_MASK: CInt = 1.toCInt() shl 0

public val LC_COLLATE_MASK: CInt = 1.toCInt() shl 1

public val LC_CTYPE_MASK: CInt = 1.toCInt() shl 2

public val LC_MONETARY_MASK: CInt = 1.toCInt() shl 3

public val LC_NUMERIC_MASK: CInt = 1.toCInt() shl 4

public val LC_TIME_MASK: CInt = 1.toCInt() shl 5

public val LC_MESSAGES_MASK: CInt = 1.toCInt() shl 6

public val LC_GLOBAL_LOCALE: LocaleT = MutPtr((-1.toIsize()).toLong())

public val ST_RDONLY: CUlong = 0x80000u.toCUlong()

public val ST_NOSUID: CUlong = 0u.toCUlong()

public val TIOCMGET: CInt = 0x5415.toCInt()

public val TIOCMBIS: CInt = 0x5416.toCInt()

public val TIOCMBIC: CInt = 0x5417.toCInt()

public val TIOCMSET: CInt = 0x5418.toCInt()

public val TIOCINQ: CInt = 0x541B.toCInt()

public val TIOCSCTTY: CInt = 0x540E.toCInt()

public val TIOCSBRK: CInt = 0x5427.toCInt()

public val TIOCCBRK: CInt = 0x5428.toCInt()

public val TIOCM_DTR: CInt = 0x002.toCInt()

public val TIOCM_RTS: CInt = 0x004.toCInt()

public val TIOCM_CTS: CInt = 0x020.toCInt()

public val TIOCM_CAR: CInt = 0x040.toCInt()

public val TIOCM_RNG: CInt = 0x080.toCInt()

public val TIOCM_CD: CInt = TIOCM_CAR

public val TIOCM_RI: CInt = TIOCM_RNG

public val TCOOFF: CInt = 0.toCInt()

public val TCOON: CInt = 1.toCInt()

public val TCIOFF: CInt = 2.toCInt()

public val TCION: CInt = 3.toCInt()

public val TCGETA: CInt = 5.toCInt()

public val TCSETA: CInt = 6.toCInt()

public val TCSETAW: CInt = 7.toCInt()

public val TCSETAF: CInt = 8.toCInt()

public val TCIFLUSH: CInt = 0.toCInt()

public val TCOFLUSH: CInt = 1.toCInt()

public val TCIOFLUSH: CInt = 2.toCInt()

public val TCFLSH: CInt = 3.toCInt()

public val TCSAFLUSH: CInt = 1.toCInt()

public val TCSANOW: CInt = 2.toCInt()

public val TCSADRAIN: CInt = 3.toCInt()

public val TIOCPKT: CInt = 6.toCInt()

public val TIOCPKT_DATA: CInt = 0x0.toCInt()

public val TIOCPKT_FLUSHREAD: CInt = 0x1.toCInt()

public val TIOCPKT_FLUSHWRITE: CInt = 0x2.toCInt()

public val TIOCPKT_STOP: CInt = 0x4.toCInt()

public val TIOCPKT_START: CInt = 0x8.toCInt()

public val TIOCPKT_NOSTOP: CInt = 0x10.toCInt()

public val TIOCPKT_DOSTOP: CInt = 0x20.toCInt()

public val IGNBRK: TcflagT = 0x00001u.toCUint()

public val BRKINT: TcflagT = 0x00002u.toCUint()

public val IGNPAR: TcflagT = 0x00004u.toCUint()

public val IMAXBEL: TcflagT = 0x00008u.toCUint()

public val INPCK: TcflagT = 0x00010u.toCUint()

public val ISTRIP: TcflagT = 0x00020u.toCUint()

public val INLCR: TcflagT = 0x00040u.toCUint()

public val IGNCR: TcflagT = 0x00080u.toCUint()

public val ICRNL: TcflagT = 0x00100u.toCUint()

public val IXON: TcflagT = 0x00400u.toCUint()

public val IXOFF: TcflagT = 0x01000u.toCUint()

public val IUCLC: TcflagT = 0x04000u.toCUint()

public val IXANY: TcflagT = 0x08000u.toCUint()

public val PARMRK: TcflagT = 0x10000u.toCUint()

public val IUTF8: TcflagT = 0x20000u.toCUint()

public val OPOST: TcflagT = 0x00001u.toCUint()

public val OLCUC: TcflagT = 0x00002u.toCUint()

public val OCRNL: TcflagT = 0x00004u.toCUint()

public val ONLCR: TcflagT = 0x00008u.toCUint()

public val ONOCR: TcflagT = 0x00010u.toCUint()

public val ONLRET: TcflagT = 0x00020u.toCUint()

public val OFILL: TcflagT = 0x00040u.toCUint()

public val CRDLY: TcflagT = 0x00180u.toCUint()

public val CR0: TcflagT = 0x00000u.toCUint()

public val CR1: TcflagT = 0x00080u.toCUint()

public val CR2: TcflagT = 0x00100u.toCUint()

public val CR3: TcflagT = 0x00180u.toCUint()

public val NLDLY: TcflagT = 0x00200u.toCUint()

public val NL0: TcflagT = 0x00000u.toCUint()

public val NL1: TcflagT = 0x00200u.toCUint()

public val BSDLY: TcflagT = 0x00400u.toCUint()

public val BS0: TcflagT = 0x00000u.toCUint()

public val BS1: TcflagT = 0x00400u.toCUint()

public val TABDLY: TcflagT = 0x01800u.toCUint()

public val TAB0: TcflagT = 0x00000u.toCUint()

public val TAB1: TcflagT = 0x00800u.toCUint()

public val TAB2: TcflagT = 0x01000u.toCUint()

public val TAB3: TcflagT = 0x01800u.toCUint()

public val XTABS: TcflagT = 0x01800u.toCUint()

public val VTDLY: TcflagT = 0x02000u.toCUint()

public val VT0: TcflagT = 0x00000u.toCUint()

public val VT1: TcflagT = 0x02000u.toCUint()

public val FFDLY: TcflagT = 0x04000u.toCUint()

public val FF0: TcflagT = 0x00000u.toCUint()

public val FF1: TcflagT = 0x04000u.toCUint()

public val OFDEL: TcflagT = 0x08000u.toCUint()

public val CBAUD: TcflagT = 0x0100fu.toCUint()

public val B0: SpeedT = 0x00000u.toCUint()

public val B50: SpeedT = 0x00001u.toCUint()

public val B75: SpeedT = 0x00002u.toCUint()

public val B110: SpeedT = 0x00003u.toCUint()

public val B134: SpeedT = 0x00004u.toCUint()

public val B150: SpeedT = 0x00005u.toCUint()

public val B200: SpeedT = 0x00006u.toCUint()

public val B300: SpeedT = 0x00007u.toCUint()

public val B600: SpeedT = 0x00008u.toCUint()

public val B1200: SpeedT = 0x00009u.toCUint()

public val B1800: SpeedT = 0x0000au.toCUint()

public val B2400: SpeedT = 0x0000bu.toCUint()

public val B4800: SpeedT = 0x0000cu.toCUint()

public val B9600: SpeedT = 0x0000du.toCUint()

public val B19200: SpeedT = 0x0000eu.toCUint()

public val B38400: SpeedT = 0x0000fu.toCUint()

public val CSIZE: TcflagT = 0x00030u.toCUint()

public val CS5: TcflagT = 0x00000u.toCUint()

public val CS6: TcflagT = 0x00010u.toCUint()

public val CS7: TcflagT = 0x00020u.toCUint()

public val CS8: TcflagT = 0x00030u.toCUint()

public val CSTOPB: TcflagT = 0x00040u.toCUint()

public val CREAD: TcflagT = 0x00080u.toCUint()

public val PARENB: TcflagT = 0x00100u.toCUint()

public val PARODD: TcflagT = 0x00200u.toCUint()

public val HUPCL: TcflagT = 0x00400u.toCUint()

public val CLOCAL: TcflagT = 0x00800u.toCUint()

public val CBAUDEX: TcflagT = 0x0100fu.toCUint()

public val B57600: SpeedT = 0x01001u.toCUint()

public val B115200: SpeedT = 0x01002u.toCUint()

public val B230400: SpeedT = 0x01004u.toCUint()

public val B460800: SpeedT = 0x01006u.toCUint()

public val B500000: SpeedT = 0x01007u.toCUint()

public val B576000: SpeedT = 0x01008u.toCUint()

public val B921600: SpeedT = 0x01009u.toCUint()

public val B1000000: SpeedT = 0x0100au.toCUint()

public val B1152000: SpeedT = 0x0100bu.toCUint()

public val B1500000: SpeedT = 0x0100cu.toCUint()

public val B2000000: SpeedT = 0x0100du.toCUint()

public val B2500000: SpeedT = 0x0100eu.toCUint()

public val B3000000: SpeedT = 0x0100fu.toCUint()

public val CRTSCTS: TcflagT = 0x08000u.toCUint()

public val CMSPAR: TcflagT = 0x40000000u.toCUint()

public val ISIG: TcflagT = 0x0001u.toCUint()

public val ICANON: TcflagT = 0x0002u.toCUint()

public val ECHO: TcflagT = 0x0004u.toCUint()

public val ECHOE: TcflagT = 0x0008u.toCUint()

public val ECHOK: TcflagT = 0x0010u.toCUint()

public val ECHONL: TcflagT = 0x0020u.toCUint()

public val NOFLSH: TcflagT = 0x0040u.toCUint()

public val TOSTOP: TcflagT = 0x0080u.toCUint()

public val IEXTEN: TcflagT = 0x0100u.toCUint()

public val FLUSHO: TcflagT = 0x0200u.toCUint()

public val ECHOKE: TcflagT = 0x0400u.toCUint()

public val ECHOCTL: TcflagT = 0x0800u.toCUint()

public val VDISCARD: Usize = 1u.toUsize()

public val VEOL: Usize = 2u.toUsize()

public val VEOL2: Usize = 3u.toUsize()

public val VEOF: Usize = 4u.toUsize()

public val VERASE: Usize = 5u.toUsize()

public val VINTR: Usize = 6u.toUsize()

public val VKILL: Usize = 7u.toUsize()

public val VLNEXT: Usize = 8u.toUsize()

public val VMIN: Usize = 9u.toUsize()

public val VQUIT: Usize = 10u.toUsize()

public val VREPRINT: Usize = 11u.toUsize()

public val VSTART: Usize = 12u.toUsize()

public val VSTOP: Usize = 13u.toUsize()

public val VSUSP: Usize = 14u.toUsize()

public val VSWTC: Usize = 15u.toUsize()

public val VTIME: Usize = 16u.toUsize()

public val VWERASE: Usize = 17u.toUsize()

public val NCCS: Usize = 18u.toUsize()

public val TIOCGWINSZ: CInt = 0x5401.toCInt()

public val TIOCSWINSZ: CInt = 0x5402.toCInt()

public val TIOCLINUX: CInt = 0x5403.toCInt()

public val TIOCGPGRP: CInt = 0x540f.toCInt()

public val TIOCSPGRP: CInt = 0x5410.toCInt()

public val WNOHANG: CInt = 1.toCInt()

public val WUNTRACED: CInt = 2.toCInt()

public val WCONTINUED: CInt = 8.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val PROT_NONE: CInt = 0.toCInt()

public val PROT_READ: CInt = 1.toCInt()

public val PROT_WRITE: CInt = 2.toCInt()

public val PROT_EXEC: CInt = 4.toCInt()

public val MAP_FILE: CInt = 0.toCInt()

public val MAP_SHARED: CInt = 1.toCInt()

public val MAP_PRIVATE: CInt = 2.toCInt()

public val MAP_TYPE: CInt = 0xf.toCInt()

public val MAP_FIXED: CInt = 0x10.toCInt()

public val MAP_ANON: CInt = 0x20.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val MAP_NORESERVE: CInt = 0x4000.toCInt()

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

public val MS_ASYNC: CInt = 1.toCInt()

public val MS_SYNC: CInt = 2.toCInt()

public val MS_INVALIDATE: CInt = 4.toCInt()

public val POSIX_MADV_NORMAL: CInt = 0.toCInt()

public val POSIX_MADV_SEQUENTIAL: CInt = 1.toCInt()

public val POSIX_MADV_RANDOM: CInt = 2.toCInt()

public val POSIX_MADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_MADV_DONTNEED: CInt = 4.toCInt()

public val MADV_NORMAL: CInt = 0.toCInt()

public val MADV_SEQUENTIAL: CInt = 1.toCInt()

public val MADV_RANDOM: CInt = 2.toCInt()

public val MADV_WILLNEED: CInt = 3.toCInt()

public val MADV_DONTNEED: CInt = 4.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val F_LOCK: CInt = 1.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val SC_ARG_MAX: CInt = 0.toCInt()

public val SC_CHILD_MAX: CInt = 1.toCInt()

public val SC_CLK_TCK: CInt = 2.toCInt()

public val SC_NGROUPS_MAX: CInt = 3.toCInt()

public val SC_OPEN_MAX: CInt = 4.toCInt()

public val SC_JOB_CONTROL: CInt = 5.toCInt()

public val SC_SAVED_IDS: CInt = 6.toCInt()

public val SC_VERSION: CInt = 7.toCInt()

public val SC_PAGESIZE: CInt = 8.toCInt()

public val SC_PAGE_SIZE: CInt = SC_PAGESIZE

public val SC_NPROCESSORS_CONF: CInt = 9.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 10.toCInt()

public val SC_PHYS_PAGES: CInt = 11.toCInt()

public val SC_AVPHYS_PAGES: CInt = 12.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 13.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 14.toCInt()

public val SC_RTSIG_MAX: CInt = 15.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 16.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 17.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 18.toCInt()

public val SC_TIMER_MAX: CInt = 19.toCInt()

public val SC_TZNAME_MAX: CInt = 20.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 21.toCInt()

public val SC_FSYNC: CInt = 22.toCInt()

public val SC_MAPPED_FILES: CInt = 23.toCInt()

public val SC_MEMLOCK: CInt = 24.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 25.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 26.toCInt()

public val SC_MESSAGE_PASSING: CInt = 27.toCInt()

public val SC_PRIORITIZED_IO: CInt = 28.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 29.toCInt()

public val SC_SEMAPHORES: CInt = 30.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 31.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 32.toCInt()

public val SC_TIMERS: CInt = 33.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 34.toCInt()

public val SC_AIO_MAX: CInt = 35.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 36.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 37.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 38.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 39.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 40.toCInt()

public val SC_TTY_NAME_MAX: CInt = 41.toCInt()

public val SC_THREADS: CInt = 42.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 43.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 44.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 45.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 46.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 47.toCInt()

public val SC_THREAD_PRIO_CEILING: CInt = SC_THREAD_PRIO_PROTECT

public val SC_THREAD_PROCESS_SHARED: CInt = 48.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 49.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 50.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 51.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 52.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 53.toCInt()

public val SC_ADVISORY_INFO: CInt = 54.toCInt()

public val SC_ATEXIT_MAX: CInt = 55.toCInt()

public val SC_BARRIERS: CInt = 56.toCInt()

public val SC_BC_BASE_MAX: CInt = 57.toCInt()

public val SC_BC_DIM_MAX: CInt = 58.toCInt()

public val SC_BC_SCALE_MAX: CInt = 59.toCInt()

public val SC_BC_STRING_MAX: CInt = 60.toCInt()

public val SC_CLOCK_SELECTION: CInt = 61.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 62.toCInt()

public val SC_CPUTIME: CInt = 63.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 64.toCInt()

public val SC_HOST_NAME_MAX: CInt = 65.toCInt()

public val SC_IOV_MAX: CInt = 66.toCInt()

public val SC_IPV6: CInt = 67.toCInt()

public val SC_LINE_MAX: CInt = 68.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 69.toCInt()

public val SC_RAW_SOCKETS: CInt = 70.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 71.toCInt()

public val SC_REGEXP: CInt = 72.toCInt()

public val SC_RE_DUP_MAX: CInt = 73.toCInt()

public val SC_SHELL: CInt = 74.toCInt()

public val SC_SPAWN: CInt = 75.toCInt()

public val SC_SPIN_LOCKS: CInt = 76.toCInt()

public val SC_SPORADIC_SERVER: CInt = 77.toCInt()

public val SC_SS_REPL_MAX: CInt = 78.toCInt()

public val SC_SYMLOOP_MAX: CInt = 79.toCInt()

public val SC_THREAD_CPUTIME: CInt = 80.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 81.toCInt()

public val SC_TIMEOUTS: CInt = 82.toCInt()

public val SC_TRACE: CInt = 83.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 84.toCInt()

public val SC_TRACE_EVENT_NAME_MAX: CInt = 85.toCInt()

public val SC_TRACE_INHERIT: CInt = 86.toCInt()

public val SC_TRACE_LOG: CInt = 87.toCInt()

public val SC_TRACE_NAME_MAX: CInt = 88.toCInt()

public val SC_TRACE_SYS_MAX: CInt = 89.toCInt()

public val SC_TRACE_USER_EVENT_MAX: CInt = 90.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 91.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 92.toCInt()

public val SC_V6_ILP32_OFF32: CInt = SC_V7_ILP32_OFF32

public val SC_XBS5_ILP32_OFF32: CInt = SC_V7_ILP32_OFF32

public val SC_V7_ILP32_OFFBIG: CInt = 93.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = SC_V7_ILP32_OFFBIG

public val SC_XBS5_ILP32_OFFBIG: CInt = SC_V7_ILP32_OFFBIG

public val SC_V7_LP64_OFF64: CInt = 94.toCInt()

public val SC_V6_LP64_OFF64: CInt = SC_V7_LP64_OFF64

public val SC_XBS5_LP64_OFF64: CInt = SC_V7_LP64_OFF64

public val SC_V7_LPBIG_OFFBIG: CInt = 95.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = SC_V7_LPBIG_OFFBIG

public val SC_XBS5_LPBIG_OFFBIG: CInt = SC_V7_LPBIG_OFFBIG

public val SC_XOPEN_CRYPT: CInt = 96.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 97.toCInt()

public val SC_XOPEN_LEGACY: CInt = 98.toCInt()

public val SC_XOPEN_REALTIME: CInt = 99.toCInt()

public val SC_STREAM_MAX: CInt = 100.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 101.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 102.toCInt()

public val SC_XOPEN_SHM: CInt = 103.toCInt()

public val SC_XOPEN_STREAMS: CInt = 104.toCInt()

public val SC_XOPEN_UNIX: CInt = 105.toCInt()

public val SC_XOPEN_VERSION: CInt = 106.toCInt()

public val SC_2_CHAR_TERM: CInt = 107.toCInt()

public val SC_2_C_BIND: CInt = 108.toCInt()

public val SC_2_C_DEV: CInt = 109.toCInt()

public val SC_2_FORT_DEV: CInt = 110.toCInt()

public val SC_2_FORT_RUN: CInt = 111.toCInt()

public val SC_2_LOCALEDEF: CInt = 112.toCInt()

public val SC_2_PBS: CInt = 113.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 114.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 115.toCInt()

public val SC_2_PBS_LOCATE: CInt = 116.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 117.toCInt()

public val SC_2_PBS_TRACK: CInt = 118.toCInt()

public val SC_2_SW_DEV: CInt = 119.toCInt()

public val SC_2_UPE: CInt = 120.toCInt()

public val SC_2_VERSION: CInt = 121.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 122.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 123.toCInt()

public val SC_XOPEN_UUCP: CInt = 124.toCInt()

public val SC_LEVEL1_ICACHE_SIZE: CInt = 125.toCInt()

public val SC_LEVEL1_ICACHE_ASSOC: CInt = 126.toCInt()

public val SC_LEVEL1_ICACHE_LINESIZE: CInt = 127.toCInt()

public val SC_LEVEL1_DCACHE_SIZE: CInt = 128.toCInt()

public val SC_LEVEL1_DCACHE_ASSOC: CInt = 129.toCInt()

public val SC_LEVEL1_DCACHE_LINESIZE: CInt = 130.toCInt()

public val SC_LEVEL2_CACHE_SIZE: CInt = 131.toCInt()

public val SC_LEVEL2_CACHE_ASSOC: CInt = 132.toCInt()

public val SC_LEVEL2_CACHE_LINESIZE: CInt = 133.toCInt()

public val SC_LEVEL3_CACHE_SIZE: CInt = 134.toCInt()

public val SC_LEVEL3_CACHE_ASSOC: CInt = 135.toCInt()

public val SC_LEVEL3_CACHE_LINESIZE: CInt = 136.toCInt()

public val SC_LEVEL4_CACHE_SIZE: CInt = 137.toCInt()

public val SC_LEVEL4_CACHE_ASSOC: CInt = 138.toCInt()

public val SC_LEVEL4_CACHE_LINESIZE: CInt = 139.toCInt()

public val PC_LINK_MAX: CInt = 0.toCInt()

public val PC_MAX_CANON: CInt = 1.toCInt()

public val PC_MAX_INPUT: CInt = 2.toCInt()

public val PC_NAME_MAX: CInt = 3.toCInt()

public val PC_PATH_MAX: CInt = 4.toCInt()

public val PC_PIPE_BUF: CInt = 5.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 6.toCInt()

public val PC_NO_TRUNC: CInt = 7.toCInt()

public val PC_VDISABLE: CInt = 8.toCInt()

public val PC_ASYNC_IO: CInt = 9.toCInt()

public val PC_PRIO_IO: CInt = 10.toCInt()

public val PC_SYNC_IO: CInt = 11.toCInt()

public val PC_FILESIZEBITS: CInt = 12.toCInt()

public val PC_2_SYMLINKS: CInt = 13.toCInt()

public val PC_SYMLINK_MAX: CInt = 14.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 15.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 16.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 17.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 18.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 19.toCInt()

public val PC_TIMESTAMP_RESOLUTION: CInt = 20.toCInt()

public val CS_PATH: CInt = 0.toCInt()

public val O_ACCMODE: CInt = 0x3.toCInt()

public val O_RDONLY: CInt = 0.toCInt()

public val O_WRONLY: CInt = 1.toCInt()

public val O_RDWR: CInt = 2.toCInt()

public val O_APPEND: CInt = 0x0008.toCInt()

public val O_CREAT: CInt = 0x0200.toCInt()

public val O_TRUNC: CInt = 0x0400.toCInt()

public val O_EXCL: CInt = 0x0800.toCInt()

public val O_SYNC: CInt = 0x2000.toCInt()

public val O_NONBLOCK: CInt = 0x4000.toCInt()

public val O_NOCTTY: CInt = 0x8000.toCInt()

public val O_CLOEXEC: CInt = 0x40000.toCInt()

public val O_NOFOLLOW: CInt = 0x100000.toCInt()

public val O_DIRECTORY: CInt = 0x200000.toCInt()

public val O_EXEC: CInt = 0x400000.toCInt()

public val O_SEARCH: CInt = 0x400000.toCInt()

public val O_DIRECT: CInt = 0x80000.toCInt()

public val O_DSYNC: CInt = 0x2000.toCInt()

public val O_RSYNC: CInt = 0x2000.toCInt()

public val O_TMPFILE: CInt = 0x800000.toCInt()

public val O_NOATIME: CInt = 0x1000000.toCInt()

public val O_PATH: CInt = 0x2000000.toCInt()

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

public val F_RDLCK: CInt = 1.toCInt()

public val F_WRLCK: CInt = 2.toCInt()

public val F_UNLCK: CInt = 3.toCInt()

public val AT_FDCWD: CInt = -2.toCInt()

public val AT_EACCESS: CInt = 1.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 2.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 4.toCInt()

public val AT_REMOVEDIR: CInt = 8.toCInt()

public val AT_EMPTY_PATH: CInt = 16.toCInt()

public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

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

public val ENOMSG: CInt = 35.toCInt()

public val EIDRM: CInt = 36.toCInt()

public val ECHRNG: CInt = 37.toCInt()

public val EL2NSYNC: CInt = 38.toCInt()

public val EL3HLT: CInt = 39.toCInt()

public val EL3RST: CInt = 40.toCInt()

public val ELNRNG: CInt = 41.toCInt()

public val EUNATCH: CInt = 42.toCInt()

public val ENOCSI: CInt = 43.toCInt()

public val EL2HLT: CInt = 44.toCInt()

public val EDEADLK: CInt = 45.toCInt()

public val ENOLCK: CInt = 46.toCInt()

public val EBADE: CInt = 50.toCInt()

public val EBADR: CInt = 51.toCInt()

public val EXFULL: CInt = 52.toCInt()

public val ENOANO: CInt = 53.toCInt()

public val EBADRQC: CInt = 54.toCInt()

public val EBADSLT: CInt = 55.toCInt()

public val EDEADLOCK: CInt = 56.toCInt()

public val EBFONT: CInt = 57.toCInt()

public val ENOSTR: CInt = 60.toCInt()

public val ENODATA: CInt = 61.toCInt()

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

public val EMULTIHOP: CInt = 74.toCInt()

public val EDOTDOT: CInt = 76.toCInt()

public val EBADMSG: CInt = 77.toCInt()

public val EFTYPE: CInt = 79.toCInt()

public val ENOTUNIQ: CInt = 80.toCInt()

public val EBADFD: CInt = 81.toCInt()

public val EREMCHG: CInt = 82.toCInt()

public val ELIBACC: CInt = 83.toCInt()

public val ELIBBAD: CInt = 84.toCInt()

public val ELIBSCN: CInt = 85.toCInt()

public val ELIBMAX: CInt = 86.toCInt()

public val ELIBEXEC: CInt = 87.toCInt()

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

public val ESHUTDOWN: CInt = 110.toCInt()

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

public val ESOCKTNOSUPPORT: CInt = 124.toCInt()

public val EADDRNOTAVAIL: CInt = 125.toCInt()

public val ENETRESET: CInt = 126.toCInt()

public val EISCONN: CInt = 127.toCInt()

public val ENOTCONN: CInt = 128.toCInt()

public val ETOOMANYREFS: CInt = 129.toCInt()

public val EPROCLIM: CInt = 130.toCInt()

public val EUSERS: CInt = 131.toCInt()

public val EDQUOT: CInt = 132.toCInt()

public val ESTALE: CInt = 133.toCInt()

public val ENOTSUP: CInt = 134.toCInt()

public val ENOMEDIUM: CInt = 135.toCInt()

public val EILSEQ: CInt = 138.toCInt()

public val EOVERFLOW: CInt = 139.toCInt()

public val ECANCELED: CInt = 140.toCInt()

public val ENOTRECOVERABLE: CInt = 141.toCInt()

public val EOWNERDEAD: CInt = 142.toCInt()

public val ESTRPIPE: CInt = 143.toCInt()

public val EWOULDBLOCK: CInt = EAGAIN

// Operation would block
public val SCHED_OTHER: CInt = 3.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val PTHREAD_COND_INITIALIZER: PthreadCondT = MutPtr(21.toLong())

public val PTHREAD_CREATE_DETACHED: CInt = 1.toCInt()

public val PTHREAD_CREATE_JOINABLE: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 0.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 1.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_NORMAL

public val PTHREAD_RECURSIVE_MUTEX_INITIALIZER_NP: PthreadMutexT = MutPtr(18.toLong())

public val PTHREAD_ERRORCHECK_MUTEX_INITIALIZER_NP: PthreadMutexT = MutPtr(20.toLong())

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT = MutPtr(19.toLong())

public val PTHREAD_PROCESS_SHARED: CInt = 1.toCInt()

public val PTHREAD_PROCESS_PRIVATE: CInt = 0.toCInt()

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT = MutPtr(22.toLong())

public val LITTLE_ENDIAN: CInt = 1234.toCInt()

public val BIG_ENDIAN: CInt = 4321.toCInt()

public val TCP_NODELAY: CInt = 1.toCInt()

public val TCP_KEEPIDLE: CInt = 3.toCInt()

public val TCP_MAXSEG: CInt = 4.toCInt()

public val TCP_QUICKACK: CInt = 12.toCInt()

public val TCP_USER_TIMEOUT: CInt = 14.toCInt()

public val TCP_FASTOPEN: CInt = 15.toCInt()

public val TCP_KEEPCNT: CInt = 16.toCInt()

public val TCP_KEEPINTVL: CInt = 17.toCInt()

public val WINDOWS_POST: CInt = 0.toCInt()

public val WINDOWS_SEND: CInt = 1.toCInt()

public val WINDOWS_HWND: CInt = 2.toCInt()

public val MOUNT_TEXT: CUint = 0x01u.toCUint()

public val MOUNT_SYSTEM: CUint = 0x08u.toCUint()

public val MOUNT_EXEC: CUint = 0x10u.toCUint()

public val MOUNT_CYGDRIVE: CUint = 0x20u.toCUint()

public val MOUNT_CYGWIN_EXEC: CUint = 0x40u.toCUint()

public val MOUNT_SPARSE: CUint = 0x80u.toCUint()

public val MOUNT_NOTEXEC: CUint = 0x100u.toCUint()

public val MOUNT_DEVFS: CUint = 0x200u.toCUint()

public val MOUNT_PROC: CUint = 0x400u.toCUint()

public val MOUNT_RO: CUint = 0x1000u.toCUint()

public val MOUNT_NOACL: CUint = 0x2000u.toCUint()

public val MOUNT_NOPOSIX: CUint = 0x4000u.toCUint()

public val MOUNT_OVERRIDE: CUint = 0x8000u.toCUint()

public val MOUNT_IMMUTABLE: CUint = 0x10000u.toCUint()

public val MOUNT_AUTOMATIC: CUint = 0x20000u.toCUint()

public val MOUNT_DOS: CUint = 0x40000u.toCUint()

public val MOUNT_IHASH: CUint = 0x80000u.toCUint()

public val MOUNT_BIND: CUint = 0x100000u.toCUint()

public val MOUNT_USER_TEMP: CUint = 0x200000u.toCUint()

public val MOUNT_DONT_USE: CUint = 0x80000000u.toCUint()

public val POSIX_VDISABLE: CcT = 0u.toCUchar()

public val GRND_NONBLOCK: CUint = 0x1u.toCUint()

public val GRND_RANDOM: CUint = 0x2u.toCUint()

public val IOFBF: CInt = 0.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val IONBF: CInt = 2.toCInt()

public val BUFSIZ: CInt = 1024.toCInt()

public val POSIX_SPAWN_RESETIDS: CInt = 0x01.toCInt()

public val POSIX_SPAWN_SETPGROUP: CInt = 0x02.toCInt()

public val POSIX_SPAWN_SETSCHEDPARAM: CInt = 0x04.toCInt()

public val POSIX_SPAWN_SETSCHEDULER: CInt = 0x08.toCInt()

public val POSIX_SPAWN_SETSIGDEF: CInt = 0x10.toCInt()

public val POSIX_SPAWN_SETSIGMASK: CInt = 0x20.toCInt()

public val POSIX_FADV_NORMAL: CInt = 0.toCInt()

public val POSIX_FADV_SEQUENTIAL: CInt = 1.toCInt()

public val POSIX_FADV_RANDOM: CInt = 2.toCInt()

public val POSIX_FADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val FALLOC_FL_PUNCH_HOLE: CInt = 0x0001.toCInt()

public val FALLOC_FL_ZERO_RANGE: CInt = 0x0002.toCInt()

public val FALLOC_FL_UNSHARE_RANGE: CInt = 0x0004.toCInt()

public val FALLOC_FL_COLLAPSE_RANGE: CInt = 0x0008.toCInt()

public val FALLOC_FL_INSERT_RANGE: CInt = 0x0010.toCInt()

public val FALLOC_FL_KEEP_SIZE: CInt = 0x1000.toCInt()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)

public val SEM_FAILED: MutPtr = MutPtr(0L)
