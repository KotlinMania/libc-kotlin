@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.LC_COLLATE
import io.github.kotlinmania.libc.unix.bsd.LC_CTYPE
import io.github.kotlinmania.libc.unix.bsd.LC_MESSAGES
import io.github.kotlinmania.libc.unix.bsd.LC_MONETARY
import io.github.kotlinmania.libc.unix.bsd.LC_NUMERIC
import io.github.kotlinmania.libc.unix.bsd.LC_TIME
import io.github.kotlinmania.libc.unix.bsd.MDMBUF
import io.github.kotlinmania.libc.unix.bsd.O_NONBLOCK
import io.github.kotlinmania.libc.unix.bsd.O_RDWR
import io.github.kotlinmania.libc.unix.bsd.O_WRONLY
import io.github.kotlinmania.libc.unix.bsd.SocklenT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.CRTSCTS
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.NlItem
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.SpeedT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.TcflagT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val AT_FDCWD: CInt = -100.toCInt()

public val AT_EACCESS: CInt = 0x100.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 0x200.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x400.toCInt()

public val AT_REMOVEDIR: CInt = 0x800.toCInt()

public val AT_NULL: CInt = 0.toCInt()

public val AT_IGNORE: CInt = 1.toCInt()

public val AT_EXECFD: CInt = 2.toCInt()

public val AT_PHDR: CInt = 3.toCInt()

public val AT_PHENT: CInt = 4.toCInt()

public val AT_PHNUM: CInt = 5.toCInt()

public val AT_PAGESZ: CInt = 6.toCInt()

public val AT_BASE: CInt = 7.toCInt()

public val AT_FLAGS: CInt = 8.toCInt()

public val AT_ENTRY: CInt = 9.toCInt()

public val AT_DCACHEBSIZE: CInt = 10.toCInt()

public val AT_ICACHEBSIZE: CInt = 11.toCInt()

public val AT_UCACHEBSIZE: CInt = 12.toCInt()

public val AT_STACKBASE: CInt = 13.toCInt()

public val AT_EUID: CInt = 2000.toCInt()

public val AT_RUID: CInt = 2001.toCInt()

public val AT_EGID: CInt = 2002.toCInt()

public val AT_RGID: CInt = 2003.toCInt()

public val AT_SUN_LDELF: CInt = 2004.toCInt()

public val AT_SUN_LDSHDR: CInt = 2005.toCInt()

public val AT_SUN_LDNAME: CInt = 2006.toCInt()

public val AT_SUN_PLATFORM: CInt = 2008.toCInt()

public val AT_SUN_HWCAP: CInt = 2009.toCInt()

public val AT_SUN_IFLUSH: CInt = 2010.toCInt()

public val AT_SUN_CPU: CInt = 2011.toCInt()

public val AT_SUN_EMUL_ENTRY: CInt = 2012.toCInt()

public val AT_SUN_EMUL_EXECFD: CInt = 2013.toCInt()

public val AT_SUN_EXECNAME: CInt = 2014.toCInt()

public val EXTATTR_NAMESPACE_USER: CInt = 1.toCInt()

public val EXTATTR_NAMESPACE_SYSTEM: CInt = 2.toCInt()

public val LC_COLLATE_MASK: CInt = 1.toCInt() shl LC_COLLATE.toInt()

public val LC_CTYPE_MASK: CInt = 1.toCInt() shl LC_CTYPE.toInt()

public val LC_MONETARY_MASK: CInt = 1.toCInt() shl LC_MONETARY.toInt()

public val LC_NUMERIC_MASK: CInt = 1.toCInt() shl LC_NUMERIC.toInt()

public val LC_TIME_MASK: CInt = 1.toCInt() shl LC_TIME.toInt()

public val LC_MESSAGES_MASK: CInt = 1.toCInt() shl LC_MESSAGES.toInt()

public val LC_ALL_MASK: CInt = (0.toCInt()).inv()

public val ERA: NlItem = 52.toCLong()

public val ERA_D_FMT: NlItem = 53.toCLong()

public val ERA_D_T_FMT: NlItem = 54.toCLong()

public val ERA_T_FMT: NlItem = 55.toCLong()

public val ALT_DIGITS: NlItem = 56.toCLong()

public val O_CLOEXEC: CInt = 0x400000.toCInt()

public val O_ALT_IO: CInt = 0x40000.toCInt()

public val O_NOSIGPIPE: CInt = 0x1000000.toCInt()

public val O_SEARCH: CInt = 0x800000.toCInt()

public val O_DIRECTORY: CInt = 0x200000.toCInt()

public val O_DIRECT: CInt = 0x00080000.toCInt()

public val O_RSYNC: CInt = 0x00020000.toCInt()

public val MS_SYNC: CInt = 0x4.toCInt()

public val MS_INVALIDATE: CInt = 0x2.toCInt()

// Here because they are not present on OpenBSD
// (https://github.com/openbsd/src/blob/HEAD/sys/sys/resource.h)
public val RLIMIT_SBSIZE: CInt = 9.toCInt()

public val RLIMIT_AS: CInt = 10.toCInt()

public val RLIMIT_NTHR: CInt = 11.toCInt()

public val RLIM_NLIMITS: CInt = 12.toCInt()

public val EIDRM: CInt = 82.toCInt()

public val ENOMSG: CInt = 83.toCInt()

public val EOVERFLOW: CInt = 84.toCInt()

public val EILSEQ: CInt = 85.toCInt()

public val ENOTSUP: CInt = 86.toCInt()

public val ECANCELED: CInt = 87.toCInt()

public val EBADMSG: CInt = 88.toCInt()

public val ENODATA: CInt = 89.toCInt()

public val ENOSR: CInt = 90.toCInt()

public val ENOSTR: CInt = 91.toCInt()

public val ETIME: CInt = 92.toCInt()

public val ENOATTR: CInt = 93.toCInt()

public val EMULTIHOP: CInt = 94.toCInt()

public val ENOLINK: CInt = 95.toCInt()

public val EPROTO: CInt = 96.toCInt()

public val EOWNERDEAD: CInt = 97.toCInt()

public val ENOTRECOVERABLE: CInt = 98.toCInt()

public val ELAST: CInt = 98.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 12.toCInt()

public val F_CLOSEM: CInt = 10.toCInt()

public val F_GETNOSIGPIPE: CInt = 13.toCInt()

public val F_SETNOSIGPIPE: CInt = 14.toCInt()

public val F_MAXFD: CInt = 11.toCInt()

public val F_GETPATH: CInt = 15.toCInt()

public val FUTEX_WAIT: CInt = 0.toCInt()

public val FUTEX_WAKE: CInt = 1.toCInt()

public val FUTEX_FD: CInt = 2.toCInt()

public val FUTEX_REQUEUE: CInt = 3.toCInt()

public val FUTEX_CMP_REQUEUE: CInt = 4.toCInt()

public val FUTEX_WAKE_OP: CInt = 5.toCInt()

public val FUTEX_LOCK_PI: CInt = 6.toCInt()

public val FUTEX_UNLOCK_PI: CInt = 7.toCInt()

public val FUTEX_TRYLOCK_PI: CInt = 8.toCInt()

public val FUTEX_WAIT_BITSET: CInt = 9.toCInt()

public val FUTEX_WAKE_BITSET: CInt = 10.toCInt()

public val FUTEX_WAIT_REQUEUE_PI: CInt = 11.toCInt()

public val FUTEX_CMP_REQUEUE_PI: CInt = 12.toCInt()

public val FUTEX_PRIVATE_FLAG: CInt = 1.toCInt() shl 7

public val FUTEX_CLOCK_REALTIME: CInt = 1.toCInt() shl 8

public val FUTEX_CMD_MASK: CInt = (FUTEX_PRIVATE_FLAG or FUTEX_CLOCK_REALTIME).inv()

public val FUTEX_WAITERS: UInt = 1u shl 31

public val FUTEX_OWNER_DIED: UInt = 1u shl 30

public val FUTEX_SYNCOBJ_1: UInt = 1u shl 29

public val FUTEX_SYNCOBJ_0: UInt = 1u shl 28

public val FUTEX_TID_MASK: UInt = (1u shl 28) - 1u

public val FUTEX_BITSET_MATCH_ANY: UInt = 0u.inv()

public val IP_RECVDSTADDR: CInt = 7.toCInt()

public val IP_SENDSRCADDR: CInt = IP_RECVDSTADDR

public val IP_RECVIF: CInt = 20.toCInt()

public val IP_PKTINFO: CInt = 25.toCInt()

public val IP_RECVPKTINFO: CInt = 26.toCInt()

public val IPV6_JOIN_GROUP: CInt = 12.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 13.toCInt()

public val TCP_KEEPIDLE: CInt = 3.toCInt()

public val TCP_KEEPINTVL: CInt = 5.toCInt()

public val TCP_KEEPCNT: CInt = 6.toCInt()

public val TCP_KEEPINIT: CInt = 7.toCInt()

public val TCP_MD5SIG: CInt = 0x10.toCInt()

public val TCP_CONGCTL: CInt = 0x20.toCInt()

public val SOCK_CONN_DGRAM: CInt = 6.toCInt()

public val SOCK_DCCP: CInt = SOCK_CONN_DGRAM

public val SOCK_NOSIGPIPE: CInt = 0x40000000.toCInt()

public val SOCK_FLAGS_MASK: CInt = 0xf0000000L.toCInt()

public val SO_SNDTIMEO: CInt = 0x100b.toCInt()

public val SO_RCVTIMEO: CInt = 0x100c.toCInt()

public val SO_NOSIGPIPE: CInt = 0x0800.toCInt()

public val SO_ACCEPTFILTER: CInt = 0x1000.toCInt()

public val SO_TIMESTAMP: CInt = 0x2000.toCInt()

public val SO_OVERFLOWED: CInt = 0x1009.toCInt()

public val SO_NOHEADER: CInt = 0x100a.toCInt()

// http://cvsweb.netbsd.org/bsdweb.cgi/src/sys/sys/un.h?annotate
public val LOCAL_OCREDS: CInt = 0x0001.toCInt()

// pass credentials to receiver
public val LOCAL_CONNWAIT: CInt = 0x0002.toCInt()

// connects block until accepted
public val LOCAL_PEEREID: CInt = 0x0003.toCInt()

// get peer identification
public val LOCAL_CREDS: CInt = 0x0004.toCInt()

// pass credentials to receiver
// https://github.com/NetBSD/src/blob/trunk/sys/net/if.h#L373
// sys/netinet/in.h
// Protocols (RFC 1700)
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
 * gateway^2 (deprecated)
 */
public val IPPROTO_GGP: CInt = 3.toCInt()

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

/**
 * IP Mobility RFC 2004
 */
public val IPPROTO_MOBILE: CInt = 55.toCInt()

/**
 * IPv6 ICMP
 */
public val IPPROTO_IPV6_ICMP: CInt = 58.toCInt()

// IPPROTO_ICMPV6 defined in src/unix/mod.rs

/**
 * IP6 no next header
 */
public val IPPROTO_NONE: CInt = 59.toCInt()

/**
 * IP6 destination option
 */
public val IPPROTO_DSTOPTS: CInt = 60.toCInt()

/**
 * ISO cnlp
 */
public val IPPROTO_EON: CInt = 80.toCInt()

/**
 * Ethernet-in-IP
 */
public val IPPROTO_ETHERIP: CInt = 97.toCInt()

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
public val IPPROTO_IPCOMP: CInt = 108.toCInt()

/**
 * VRRP RFC 2338
 */
public val IPPROTO_VRRP: CInt = 112.toCInt()

/**
 * Common Address Resolution Protocol
 */
public val IPPROTO_CARP: CInt = 112.toCInt()

/**
 * L2TPv3
 */
public val IPPROTO_L2TP: CInt = 115.toCInt()

/**
 * SCTP
 */
public val IPPROTO_SCTP: CInt = 132.toCInt()

/**
 * PFSYNC
 */
public val IPPROTO_PFSYNC: CInt = 240.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

/**
 * last return value of *_input(), meaning "all job for this pkt is done".
 */
public val IPPROTO_DONE: CInt = 257.toCInt()

/**
 * sysctl Note for (FAST_)IPSEC
 */
public val CTL_IPPROTO_IPSEC: CInt = 258.toCInt()

public val AF_OROUTE: CInt = 17.toCInt()

public val AF_ARP: CInt = 28.toCInt()

public val PSEUDO_AF_KEY: CInt = 29.toCInt()

public val PSEUDO_AF_HDRCMPLT: CInt = 30.toCInt()

public val AF_BLUETOOTH: CInt = 31.toCInt()

public val AF_IEEE80211: CInt = 32.toCInt()

public val AF_MPLS: CInt = 33.toCInt()

public val AF_ROUTE: CInt = 34.toCInt()

public val NET_RT_DUMP: CInt = 1.toCInt()

public val NET_RT_FLAGS: CInt = 2.toCInt()

public val NET_RT_OOOIFLIST: CInt = 3.toCInt()

public val NET_RT_OOIFLIST: CInt = 4.toCInt()

public val NET_RT_OIFLIST: CInt = 5.toCInt()

public val NET_RT_IFLIST: CInt = 6.toCInt()

public val PF_OROUTE: CInt = AF_OROUTE

public val PF_ARP: CInt = AF_ARP

public val PF_KEY: CInt = PSEUDO_AF_KEY

public val PF_BLUETOOTH: CInt = AF_BLUETOOTH

public val PF_MPLS: CInt = AF_MPLS

public val PF_ROUTE: CInt = AF_ROUTE

public val MSG_NBIO: CInt = 0x1000.toCInt()

public val MSG_WAITFORONE: CInt = 0x2000.toCInt()

public val MSG_NOTIFICATION: CInt = 0x4000.toCInt()

public val SCM_TIMESTAMP: CInt = 0x08.toCInt()

public val SCM_CREDS: CInt = 0x10.toCInt()

public val O_DSYNC: CInt = 0x10000.toCInt()

public val MAP_RENAME: CInt = 0x20.toCInt()

public val MAP_NORESERVE: CInt = 0x40.toCInt()

public val MAP_HASSEMAPHORE: CInt = 0x200.toCInt()

public val MAP_TRYFIXED: CInt = 0x400.toCInt()

public val MAP_WIRED: CInt = 0x800.toCInt()

public val MAP_STACK: CInt = 0x2000.toCInt()

// map alignment aliases for MAP_ALIGNED
public val MAP_ALIGNMENT_SHIFT: CInt = 24.toCInt()

public val MAP_ALIGNMENT_MASK: CInt = 0xff.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNMENT_64KB: CInt = 16.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNMENT_16MB: CInt = 24.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNMENT_4GB: CInt = 32.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNMENT_1TB: CInt = 40.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNMENT_256TB: CInt = 48.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNMENT_64PB: CInt = 56.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

// mremap flag
public val MAP_REMAPDUP: CInt = 0x004.toCInt()

public val DCCP_TYPE_REQUEST: CInt = 0.toCInt()

public val DCCP_TYPE_RESPONSE: CInt = 1.toCInt()

public val DCCP_TYPE_DATA: CInt = 2.toCInt()

public val DCCP_TYPE_ACK: CInt = 3.toCInt()

public val DCCP_TYPE_DATAACK: CInt = 4.toCInt()

public val DCCP_TYPE_CLOSEREQ: CInt = 5.toCInt()

public val DCCP_TYPE_CLOSE: CInt = 6.toCInt()

public val DCCP_TYPE_RESET: CInt = 7.toCInt()

public val DCCP_TYPE_MOVE: CInt = 8.toCInt()

public val DCCP_FEATURE_CC: CInt = 1.toCInt()

public val DCCP_FEATURE_ECN: CInt = 2.toCInt()

public val DCCP_FEATURE_ACKRATIO: CInt = 3.toCInt()

public val DCCP_FEATURE_ACKVECTOR: CInt = 4.toCInt()

public val DCCP_FEATURE_MOBILITY: CInt = 5.toCInt()

public val DCCP_FEATURE_LOSSWINDOW: CInt = 6.toCInt()

public val DCCP_FEATURE_CONN_NONCE: CInt = 8.toCInt()

public val DCCP_FEATURE_IDENTREG: CInt = 7.toCInt()

public val DCCP_OPT_PADDING: CInt = 0.toCInt()

public val DCCP_OPT_DATA_DISCARD: CInt = 1.toCInt()

public val DCCP_OPT_SLOW_RECV: CInt = 2.toCInt()

public val DCCP_OPT_BUF_CLOSED: CInt = 3.toCInt()

public val DCCP_OPT_CHANGE_L: CInt = 32.toCInt()

public val DCCP_OPT_CONFIRM_L: CInt = 33.toCInt()

public val DCCP_OPT_CHANGE_R: CInt = 34.toCInt()

public val DCCP_OPT_CONFIRM_R: CInt = 35.toCInt()

public val DCCP_OPT_INIT_COOKIE: CInt = 36.toCInt()

public val DCCP_OPT_NDP_COUNT: CInt = 37.toCInt()

public val DCCP_OPT_ACK_VECTOR0: CInt = 38.toCInt()

public val DCCP_OPT_ACK_VECTOR1: CInt = 39.toCInt()

public val DCCP_OPT_RECV_BUF_DROPS: CInt = 40.toCInt()

public val DCCP_OPT_TIMESTAMP: CInt = 41.toCInt()

public val DCCP_OPT_TIMESTAMP_ECHO: CInt = 42.toCInt()

public val DCCP_OPT_ELAPSEDTIME: CInt = 43.toCInt()

public val DCCP_OPT_DATACHECKSUM: CInt = 44.toCInt()

public val DCCP_REASON_UNSPEC: CInt = 0.toCInt()

public val DCCP_REASON_CLOSED: CInt = 1.toCInt()

public val DCCP_REASON_INVALID: CInt = 2.toCInt()

public val DCCP_REASON_OPTION_ERR: CInt = 3.toCInt()

public val DCCP_REASON_FEA_ERR: CInt = 4.toCInt()

public val DCCP_REASON_CONN_REF: CInt = 5.toCInt()

public val DCCP_REASON_BAD_SNAME: CInt = 6.toCInt()

public val DCCP_REASON_BAD_COOKIE: CInt = 7.toCInt()

public val DCCP_REASON_INV_MOVE: CInt = 8.toCInt()

public val DCCP_REASON_UNANSW_CH: CInt = 10.toCInt()

public val DCCP_REASON_FRUITLESS_NEG: CInt = 11.toCInt()

public val DCCP_CCID: CInt = 1.toCInt()

public val DCCP_CSLEN: CInt = 2.toCInt()

public val DCCP_MAXSEG: CInt = 4.toCInt()

public val DCCP_SERVICE: CInt = 8.toCInt()

public val DCCP_NDP_LIMIT: CInt = 16.toCInt()

public val DCCP_SEQ_NUM_LIMIT: CInt = 16777216.toCInt()

public val DCCP_MAX_OPTIONS: CInt = 32.toCInt()

public val DCCP_MAX_PKTS: CInt = 100.toCInt()

public val PC_LINK_MAX: CInt = 1.toCInt()

public val PC_MAX_CANON: CInt = 2.toCInt()

public val PC_MAX_INPUT: CInt = 3.toCInt()

public val PC_NAME_MAX: CInt = 4.toCInt()

public val PC_PATH_MAX: CInt = 5.toCInt()

public val PC_PIPE_BUF: CInt = 6.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 7.toCInt()

public val PC_NO_TRUNC: CInt = 8.toCInt()

public val PC_VDISABLE: CInt = 9.toCInt()

public val PC_SYNC_IO: CInt = 10.toCInt()

public val PC_FILESIZEBITS: CInt = 11.toCInt()

public val PC_SYMLINK_MAX: CInt = 12.toCInt()

public val PC_2_SYMLINKS: CInt = 13.toCInt()

public val PC_ACL_EXTENDED: CInt = 14.toCInt()

public val PC_MIN_HOLE_SIZE: CInt = 15.toCInt()

public val CS_PATH: CInt = 1.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 31.toCInt()

public val SC_IOV_MAX: CInt = 32.toCInt()

public val SC_MAPPED_FILES: CInt = 33.toCInt()

public val SC_MEMLOCK: CInt = 34.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 35.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 36.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 37.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 38.toCInt()

public val SC_CLK_TCK: CInt = 39.toCInt()

public val SC_ATEXIT_MAX: CInt = 40.toCInt()

public val SC_THREADS: CInt = 41.toCInt()

public val SC_SEMAPHORES: CInt = 42.toCInt()

public val SC_BARRIERS: CInt = 43.toCInt()

public val SC_TIMERS: CInt = 44.toCInt()

public val SC_SPIN_LOCKS: CInt = 45.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 46.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 47.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 48.toCInt()

public val SC_CLOCK_SELECTION: CInt = 49.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 50.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 51.toCInt()

public val SC_AIO_MAX: CInt = 52.toCInt()

public val SC_MESSAGE_PASSING: CInt = 53.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 54.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 55.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 56.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 57.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 58.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 59.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 60.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 61.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 62.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 63.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 64.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 65.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 66.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 67.toCInt()

public val SC_TTY_NAME_MAX: CInt = 68.toCInt()

public val SC_HOST_NAME_MAX: CInt = 69.toCInt()

public val SC_PASS_MAX: CInt = 70.toCInt()

public val SC_REGEXP: CInt = 71.toCInt()

public val SC_SHELL: CInt = 72.toCInt()

public val SC_SYMLOOP_MAX: CInt = 73.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 74.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 75.toCInt()

public val SC_V6_LP64_OFF64: CInt = 76.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 77.toCInt()

public val SC_2_PBS: CInt = 80.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 81.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 82.toCInt()

public val SC_2_PBS_LOCATE: CInt = 83.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 84.toCInt()

public val SC_2_PBS_TRACK: CInt = 85.toCInt()

public val SC_SPAWN: CInt = 86.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 87.toCInt()

public val SC_TIMER_MAX: CInt = 88.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 89.toCInt()

public val SC_CPUTIME: CInt = 90.toCInt()

public val SC_THREAD_CPUTIME: CInt = 91.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 92.toCInt()

// These two variables will be supported in NetBSD 8.0
// pub const _SC_SIGQUEUE_MAX : cInt = 93;
// pub const _SC_REALTIME_SIGNALS : cInt = 94;
public val SC_PHYS_PAGES: CInt = 121.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 1001.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 1002.toCInt()

public val SC_SCHED_RT_TS: CInt = 2001.toCInt()

public val SC_SCHED_PRI_MIN: CInt = 2002.toCInt()

public val SC_SCHED_PRI_MAX: CInt = 2003.toCInt()

public val FD_SETSIZE: Usize = 0x100u.toUsize()

public val ST_NOSUID: CUlong = 8u.toCUlong()

// <sys/fstypes.h>
public val MNT_UNION: CInt = 0x00000020.toCInt()

public val MNT_NOCOREDUMP: CInt = 0x00008000.toCInt()

public val MNT_RELATIME: CInt = 0x00020000.toCInt()

public val MNT_IGNORE: CInt = 0x00100000.toCInt()

public val MNT_NFS4ACLS: CInt = 0x00200000.toCInt()

public val MNT_DISCARD: CInt = 0x00800000.toCInt()

public val MNT_EXTATTR: CInt = 0x01000000.toCInt()

public val MNT_LOG: CInt = 0x02000000.toCInt()

public val MNT_NOATIME: CInt = 0x04000000.toCInt()

public val MNT_AUTOMOUNTED: CInt = 0x10000000.toCInt()

public val MNT_SYMPERM: CInt = 0x20000000.toCInt()

public val MNT_NODEVMTIME: CInt = 0x40000000.toCInt()

public val MNT_SOFTDEP: CInt = 0x80000000L.toCInt()

public val MNT_POSIX1EACLS: CInt = 0x00000800.toCInt()

public val MNT_ACLS: CInt = MNT_POSIX1EACLS

public val MNT_WAIT: CInt = 1.toCInt()

public val MNT_NOWAIT: CInt = 2.toCInt()

public val MNT_LAZY: CInt = 3.toCInt()

// sys/ioccom.h
public val IOCPARM_SHIFT: UInt = 16u

public val IOCGROUP_SHIFT: UInt = 8u

public val NTP_API: CInt = 4.toCInt()

public val LITTLE_ENDIAN: CInt = 1234.toCInt()

public val BIG_ENDIAN: CInt = 4321.toCInt()

public val PL_EVENT_NONE: CInt = 0.toCInt()

public val PL_EVENT_SIGNAL: CInt = 1.toCInt()

public val PL_EVENT_SUSPENDED: CInt = 2.toCInt()

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(ptcMagic = 0x55550005u.toCUint(), ptcLock = 0u.toCUchar(), ptcWaitersFirst = MutPtr(0L), ptcWaitersLast = MutPtr(0L), ptcMutex = MutPtr(0L), ptcPrivate = MutPtr(0L))

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(ptrMagic = 0x99990009u.toCUint(), ptrInterlock = 0u.toCUchar(), ptrRblockedFirst = MutPtr(0L), ptrRblockedLast = MutPtr(0L), ptrWblockedFirst = MutPtr(0L), ptrWblockedLast = MutPtr(0L), ptrNreaders = 0u.toCUint(), ptrOwner = 0u.toUsize(), ptrPrivate = MutPtr(0L))

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 1.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_NORMAL

public val SCHED_NONE: CInt = -1.toCInt()

public val SCHED_OTHER: CInt = 0.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val EVFILT_AIO: UInt = 2u

public val EVFILT_PROC: UInt = 4u

public val EVFILT_READ: UInt = 0u

public val EVFILT_SIGNAL: UInt = 5u

public val EVFILT_TIMER: UInt = 6u

public val EVFILT_VNODE: UInt = 3u

public val EVFILT_WRITE: UInt = 1u

public val EVFILT_FS: UInt = 7u

public val EVFILT_USER: UInt = 8u

public val EVFILT_EMPTY: UInt = 9u

public val EV_ADD: UInt = 0x1u

public val EV_DELETE: UInt = 0x2u

public val EV_ENABLE: UInt = 0x4u

public val EV_DISABLE: UInt = 0x8u

public val EV_ONESHOT: UInt = 0x10u

public val EV_CLEAR: UInt = 0x20u

public val EV_RECEIPT: UInt = 0x40u

public val EV_DISPATCH: UInt = 0x80u

public val EV_FLAG1: UInt = 0x2000u

public val EV_ERROR: UInt = 0x4000u

public val EV_EOF: UInt = 0x8000u

public val EV_SYSFLAGS: UInt = 0xf000u

public val NOTE_TRIGGER: UInt = 0x01000000u

public val NOTE_FFNOP: UInt = 0x00000000u

public val NOTE_FFAND: UInt = 0x40000000u

public val NOTE_FFOR: UInt = 0x80000000u

public val NOTE_FFCOPY: UInt = 0xc0000000u

public val NOTE_FFCTRLMASK: UInt = 0xc0000000u

public val NOTE_FFLAGSMASK: UInt = 0x00ffffffu

public val NOTE_LOWAT: UInt = 0x00000001u

public val NOTE_DELETE: UInt = 0x00000001u

public val NOTE_WRITE: UInt = 0x00000002u

public val NOTE_EXTEND: UInt = 0x00000004u

public val NOTE_ATTRIB: UInt = 0x00000008u

public val NOTE_LINK: UInt = 0x00000010u

public val NOTE_RENAME: UInt = 0x00000020u

public val NOTE_REVOKE: UInt = 0x00000040u

public val NOTE_EXIT: UInt = 0x80000000u

public val NOTE_FORK: UInt = 0x40000000u

public val NOTE_EXEC: UInt = 0x20000000u

public val NOTE_PDATAMASK: UInt = 0x000fffffu

public val NOTE_PCTRLMASK: UInt = 0xf0000000u

public val NOTE_TRACK: UInt = 0x00000001u

public val NOTE_TRACKERR: UInt = 0x00000002u

public val NOTE_CHILD: UInt = 0x00000004u

public val NOTE_MSECONDS: UInt = 0x00000000u

public val NOTE_SECONDS: UInt = 0x00000001u

public val NOTE_USECONDS: UInt = 0x00000002u

public val NOTE_NSECONDS: UInt = 0x00000003u

public val NOTE_ABSTIME: UInt = 0x000000010u

public val TMP_MAX: CUint = 308915776u.toCUint()

public val AI_PASSIVE: CInt = 0x00000001.toCInt()

public val AI_CANONNAME: CInt = 0x00000002.toCInt()

public val AI_NUMERICHOST: CInt = 0x00000004.toCInt()

public val AI_NUMERICSERV: CInt = 0x00000008.toCInt()

public val AI_ADDRCONFIG: CInt = 0x00000400.toCInt()

public val AI_SRV: CInt = 0x00000800.toCInt()

public val NI_MAXHOST: SocklenT = 1025u

public val NI_MAXSERV: SocklenT = 32u

public val NI_NOFQDN: CInt = 0x00000001.toCInt()

public val NI_NUMERICHOST: CInt = 0x000000002.toCInt()

public val NI_NAMEREQD: CInt = 0x000000004.toCInt()

public val NI_NUMERICSERV: CInt = 0x000000008.toCInt()

public val NI_DGRAM: CInt = 0x00000010.toCInt()

public val NI_WITHSCOPEID: CInt = 0x00000020.toCInt()

public val NI_NUMERICSCOPE: CInt = 0x00000040.toCInt()

public val RTLD_NOLOAD: CInt = 0x2000.toCInt()

public val RTLD_LOCAL: CInt = 0x200.toCInt()

public val CTL_MAXNAME: CInt = 12.toCInt()

public val SYSCTL_NAMELEN: CInt = 32.toCInt()

public val SYSCTL_DEFSIZE: CInt = 8.toCInt()

public val CTLTYPE_NODE: CInt = 1.toCInt()

public val CTLTYPE_INT: CInt = 2.toCInt()

public val CTLTYPE_STRING: CInt = 3.toCInt()

public val CTLTYPE_QUAD: CInt = 4.toCInt()

public val CTLTYPE_STRUCT: CInt = 5.toCInt()

public val CTLTYPE_BOOL: CInt = 6.toCInt()

public val CTLFLAG_READONLY: CInt = 0x00000000.toCInt()

public val CTLFLAG_READWRITE: CInt = 0x00000070.toCInt()

public val CTLFLAG_ANYWRITE: CInt = 0x00000080.toCInt()

public val CTLFLAG_PRIVATE: CInt = 0x00000100.toCInt()

public val CTLFLAG_PERMANENT: CInt = 0x00000200.toCInt()

public val CTLFLAG_OWNDATA: CInt = 0x00000400.toCInt()

public val CTLFLAG_IMMEDIATE: CInt = 0x00000800.toCInt()

public val CTLFLAG_HEX: CInt = 0x00001000.toCInt()

public val CTLFLAG_ROOT: CInt = 0x00002000.toCInt()

public val CTLFLAG_ANYNUMBER: CInt = 0x00004000.toCInt()

public val CTLFLAG_HIDDEN: CInt = 0x00008000.toCInt()

public val CTLFLAG_ALIAS: CInt = 0x00010000.toCInt()

public val CTLFLAG_MMAP: CInt = 0x00020000.toCInt()

public val CTLFLAG_OWNDESC: CInt = 0x00040000.toCInt()

public val CTLFLAG_UNSIGNED: CInt = 0x00080000.toCInt()

public val SYSCTL_VERS_MASK: CInt = 0xff000000L.toCInt()

public val SYSCTL_VERS_0: CInt = 0x00000000.toCInt()

public val SYSCTL_VERS_1: CInt = 0x01000000.toCInt()

public val SYSCTL_VERSION: CInt = SYSCTL_VERS_1

public val CTL_EOL: CInt = -1.toCInt()

public val CTL_QUERY: CInt = -2.toCInt()

public val CTL_CREATE: CInt = -3.toCInt()

public val CTL_CREATESYM: CInt = -4.toCInt()

public val CTL_DESTROY: CInt = -5.toCInt()

public val CTL_MMAP: CInt = -6.toCInt()

public val CTL_DESCRIBE: CInt = -7.toCInt()

public val CTL_UNSPEC: CInt = 0.toCInt()

public val CTL_KERN: CInt = 1.toCInt()

public val CTL_VM: CInt = 2.toCInt()

public val CTL_VFS: CInt = 3.toCInt()

public val CTL_NET: CInt = 4.toCInt()

public val CTL_DEBUG: CInt = 5.toCInt()

public val CTL_HW: CInt = 6.toCInt()

public val CTL_MACHDEP: CInt = 7.toCInt()

public val CTL_USER: CInt = 8.toCInt()

public val CTL_DDB: CInt = 9.toCInt()

public val CTL_PROC: CInt = 10.toCInt()

public val CTL_VENDOR: CInt = 11.toCInt()

public val CTL_EMUL: CInt = 12.toCInt()

public val CTL_SECURITY: CInt = 13.toCInt()

public val KERN_OSTYPE: CInt = 1.toCInt()

public val KERN_OSRELEASE: CInt = 2.toCInt()

public val KERN_OSREV: CInt = 3.toCInt()

public val KERN_VERSION: CInt = 4.toCInt()

public val KERN_MAXVNODES: CInt = 5.toCInt()

public val KERN_MAXPROC: CInt = 6.toCInt()

public val KERN_MAXFILES: CInt = 7.toCInt()

public val KERN_ARGMAX: CInt = 8.toCInt()

public val KERN_SECURELVL: CInt = 9.toCInt()

public val KERN_HOSTNAME: CInt = 10.toCInt()

public val KERN_HOSTID: CInt = 11.toCInt()

public val KERN_CLOCKRATE: CInt = 12.toCInt()

public val KERN_VNODE: CInt = 13.toCInt()

public val KERN_PROC: CInt = 14.toCInt()

public val KERN_FILE: CInt = 15.toCInt()

public val KERN_PROF: CInt = 16.toCInt()

public val KERN_POSIX1: CInt = 17.toCInt()

public val KERN_NGROUPS: CInt = 18.toCInt()

public val KERN_JOB_CONTROL: CInt = 19.toCInt()

public val KERN_SAVED_IDS: CInt = 20.toCInt()

public val KERN_OBOOTTIME: CInt = 21.toCInt()

public val KERN_DOMAINNAME: CInt = 22.toCInt()

public val KERN_MAXPARTITIONS: CInt = 23.toCInt()

public val KERN_RAWPARTITION: CInt = 24.toCInt()

public val KERN_NTPTIME: CInt = 25.toCInt()

public val KERN_TIMEX: CInt = 26.toCInt()

public val KERN_AUTONICETIME: CInt = 27.toCInt()

public val KERN_AUTONICEVAL: CInt = 28.toCInt()

public val KERN_RTC_OFFSET: CInt = 29.toCInt()

public val KERN_ROOT_DEVICE: CInt = 30.toCInt()

public val KERN_MSGBUFSIZE: CInt = 31.toCInt()

public val KERN_FSYNC: CInt = 32.toCInt()

public val KERN_OLDSYSVMSG: CInt = 33.toCInt()

public val KERN_OLDSYSVSEM: CInt = 34.toCInt()

public val KERN_OLDSYSVSHM: CInt = 35.toCInt()

public val KERN_OLDSHORTCORENAME: CInt = 36.toCInt()

public val KERN_SYNCHRONIZED_IO: CInt = 37.toCInt()

public val KERN_IOV_MAX: CInt = 38.toCInt()

public val KERN_MBUF: CInt = 39.toCInt()

public val KERN_MAPPED_FILES: CInt = 40.toCInt()

public val KERN_MEMLOCK: CInt = 41.toCInt()

public val KERN_MEMLOCK_RANGE: CInt = 42.toCInt()

public val KERN_MEMORY_PROTECTION: CInt = 43.toCInt()

public val KERN_LOGIN_NAME_MAX: CInt = 44.toCInt()

public val KERN_DEFCORENAME: CInt = 45.toCInt()

public val KERN_LOGSIGEXIT: CInt = 46.toCInt()

public val KERN_PROC2: CInt = 47.toCInt()

public val KERN_PROC_ARGS: CInt = 48.toCInt()

public val KERN_FSCALE: CInt = 49.toCInt()

public val KERN_CCPU: CInt = 50.toCInt()

public val KERN_CP_TIME: CInt = 51.toCInt()

public val KERN_OLDSYSVIPC_INFO: CInt = 52.toCInt()

public val KERN_MSGBUF: CInt = 53.toCInt()

public val KERN_CONSDEV: CInt = 54.toCInt()

public val KERN_MAXPTYS: CInt = 55.toCInt()

public val KERN_PIPE: CInt = 56.toCInt()

public val KERN_MAXPHYS: CInt = 57.toCInt()

public val KERN_SBMAX: CInt = 58.toCInt()

public val KERN_TKSTAT: CInt = 59.toCInt()

public val KERN_MONOTONIC_CLOCK: CInt = 60.toCInt()

public val KERN_URND: CInt = 61.toCInt()

public val KERN_LABELSECTOR: CInt = 62.toCInt()

public val KERN_LABELOFFSET: CInt = 63.toCInt()

public val KERN_LWP: CInt = 64.toCInt()

public val KERN_FORKFSLEEP: CInt = 65.toCInt()

public val KERN_POSIX_THREADS: CInt = 66.toCInt()

public val KERN_POSIX_SEMAPHORES: CInt = 67.toCInt()

public val KERN_POSIX_BARRIERS: CInt = 68.toCInt()

public val KERN_POSIX_TIMERS: CInt = 69.toCInt()

public val KERN_POSIX_SPIN_LOCKS: CInt = 70.toCInt()

public val KERN_POSIX_READER_WRITER_LOCKS: CInt = 71.toCInt()

public val KERN_DUMP_ON_PANIC: CInt = 72.toCInt()

public val KERN_SOMAXKVA: CInt = 73.toCInt()

public val KERN_ROOT_PARTITION: CInt = 74.toCInt()

public val KERN_DRIVERS: CInt = 75.toCInt()

public val KERN_BUF: CInt = 76.toCInt()

public val KERN_FILE2: CInt = 77.toCInt()

public val KERN_VERIEXEC: CInt = 78.toCInt()

public val KERN_CP_ID: CInt = 79.toCInt()

public val KERN_HARDCLOCK_TICKS: CInt = 80.toCInt()

public val KERN_ARND: CInt = 81.toCInt()

public val KERN_SYSVIPC: CInt = 82.toCInt()

public val KERN_BOOTTIME: CInt = 83.toCInt()

public val KERN_EVCNT: CInt = 84.toCInt()

public val KERN_PROC_ALL: CInt = 0.toCInt()

public val KERN_PROC_PID: CInt = 1.toCInt()

public val KERN_PROC_PGRP: CInt = 2.toCInt()

public val KERN_PROC_SESSION: CInt = 3.toCInt()

public val KERN_PROC_TTY: CInt = 4.toCInt()

public val KERN_PROC_UID: CInt = 5.toCInt()

public val KERN_PROC_RUID: CInt = 6.toCInt()

public val KERN_PROC_GID: CInt = 7.toCInt()

public val KERN_PROC_RGID: CInt = 8.toCInt()

public val KERN_PROC_ARGV: CInt = 1.toCInt()

public val KERN_PROC_NARGV: CInt = 2.toCInt()

public val KERN_PROC_ENV: CInt = 3.toCInt()

public val KERN_PROC_NENV: CInt = 4.toCInt()

public val KERN_PROC_PATHNAME: CInt = 5.toCInt()

public val VM_PROC: CInt = 16.toCInt()

public val VM_PROC_MAP: CInt = 1.toCInt()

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

public val AIO_CANCELED: CInt = 1.toCInt()

public val AIO_NOTCANCELED: CInt = 2.toCInt()

public val AIO_ALLDONE: CInt = 3.toCInt()

public val LIO_NOP: CInt = 0.toCInt()

public val LIO_WRITE: CInt = 1.toCInt()

public val LIO_READ: CInt = 2.toCInt()

public val LIO_WAIT: CInt = 1.toCInt()

public val LIO_NOWAIT: CInt = 0.toCInt()

public val SIGEV_NONE: CInt = 0.toCInt()

public val SIGEV_SIGNAL: CInt = 1.toCInt()

public val SIGEV_THREAD: CInt = 2.toCInt()

public val WSTOPPED: CInt = 0x00000002.toCInt()

// same as WUNTRACED
public val WCONTINUED: CInt = 0x00000010.toCInt()

public val WEXITED: CInt = 0x000000020.toCInt()

public val WNOWAIT: CInt = 0x00010000.toCInt()

public val WALTSIG: CInt = 0x00000004.toCInt()

public val WALLSIG: CInt = 0x00000008.toCInt()

public val WTRAPPED: CInt = 0x00000040.toCInt()

public val WNOZOMBIE: CInt = 0x00020000.toCInt()

public val P_ALL: IdtypeT = 0.toCInt()

public val P_PID: IdtypeT = 1.toCInt()

public val P_PGID: IdtypeT = 4.toCInt()

public val UTIME_OMIT: CLong = 1073741822.toCLong()

public val UTIME_NOW: CLong = 1073741823.toCLong()

public val B460800: SpeedT = 460800u.toCUint()

public val B921600: SpeedT = 921600u.toCUint()

public val ONOCR: TcflagT = 0x20u.toCUint()

public val ONLRET: TcflagT = 0x40u.toCUint()

public val CDTRCTS: TcflagT = 0x00020000u.toCUint()

public val CHWFLOW: TcflagT = (MDMBUF or CRTSCTS.toCUlong()).toCUint() or CDTRCTS

public val SOCK_CLOEXEC: CInt = 0x10000000.toCInt()

public val SOCK_NONBLOCK: CInt = 0x20000000.toCInt()

// Uncomment on next NetBSD release
// pub const FIOSEEKDATA: cUlong = 0xc0086661;
// pub const FIOSEEKHOLE: cUlong = 0xc0086662;
public val OFIOGETBMAP: CUlong = 0xc004667au.toCUlong()

public val FIOGETBMAP: CUlong = 0xc008667au.toCUlong()

public val FIONWRITE: CUlong = 0x40046679u.toCUlong()

public val FIONSPACE: CUlong = 0x40046678u.toCUlong()

public val FIBMAP: CUlong = 0xc008667au.toCUlong()

public val SIGSTKSZ: SizeT = 40960u.toUsize()

public val REG_ILLSEQ: CInt = 17.toCInt()

public val PT_DUMPCORE: CInt = 12.toCInt()

public val PT_LWPINFO: CInt = 13.toCInt()

public val PT_SYSCALL: CInt = 14.toCInt()

public val PT_SYSCALLEMU: CInt = 15.toCInt()

public val PT_SET_EVENT_MASK: CInt = 16.toCInt()

public val PT_GET_EVENT_MASK: CInt = 17.toCInt()

public val PT_GET_PROCESS_STATE: CInt = 18.toCInt()

public val PT_SET_SIGINFO: CInt = 19.toCInt()

public val PT_GET_SIGINFO: CInt = 20.toCInt()

public val PT_RESUME: CInt = 21.toCInt()

public val PT_SUSPEND: CInt = 22.toCInt()

public val PT_STOP: CInt = 23.toCInt()

public val PT_LWPSTATUS: CInt = 24.toCInt()

public val PT_LWPNEXT: CInt = 25.toCInt()

public val PT_SET_SIGPASS: CInt = 26.toCInt()

public val PT_GET_SIGPASS: CInt = 27.toCInt()

public val PT_FIRSTMACH: CInt = 32.toCInt()

public val POSIX_SPAWN_RETURNERROR: CInt = 0x40.toCInt()

// Flags for chflags(2)
public val SF_APPEND: CUlong = 0x00040000u.toCUlong()

public val SF_ARCHIVED: CUlong = 0x00010000u.toCUlong()

public val SF_IMMUTABLE: CUlong = 0x00020000u.toCUlong()

public val SF_LOG: CUlong = 0x00400000u.toCUlong()

public val SF_SETTABLE: CUlong = 0xffff0000u.toCUlong()

public val SF_SNAPINVAL: CUlong = 0x00800000u.toCUlong()

public val SF_SNAPSHOT: CUlong = 0x00200000u.toCUlong()

public val UF_APPEND: CUlong = 0x00000004u.toCUlong()

public val UF_IMMUTABLE: CUlong = 0x00000002u.toCUlong()

public val UF_NODUMP: CUlong = 0x00000001u.toCUlong()

public val UF_OPAQUE: CUlong = 0x00000008u.toCUlong()

public val UF_SETTABLE: CUlong = 0x0000ffffu.toCUlong()

// sys/sysctl.h
public val KVME_PROT_READ: CInt = 0x00000001.toCInt()

public val KVME_PROT_WRITE: CInt = 0x00000002.toCInt()

public val KVME_PROT_EXEC: CInt = 0x00000004.toCInt()

public val KVME_FLAG_COW: CInt = 0x00000001.toCInt()

public val KVME_FLAG_NEEDS_COPY: CInt = 0x00000002.toCInt()

public val KVME_FLAG_NOCOREDUMP: CInt = 0x000000004.toCInt()

public val KVME_FLAG_PAGEABLE: CInt = 0x000000008.toCInt()

public val KVME_FLAG_GROWS_UP: CInt = 0x000000010.toCInt()

public val KVME_FLAG_GROWS_DOWN: CInt = 0x000000020.toCInt()

public val NGROUPS_MAX: CInt = 16.toCInt()

public val KI_NGROUPS: CInt = 16.toCInt()

public val KI_MAXCOMLEN: CInt = 24.toCInt()

public val KI_WMESGLEN: CInt = 8.toCInt()

public val KI_MAXLOGNAME: CInt = 24.toCInt()

public val KI_MAXEMULLEN: CInt = 16.toCInt()

public val KI_LNAMELEN: CInt = 20.toCInt()

// sys/lwp.h
public val LSIDL: CInt = 1.toCInt()

public val LSRUN: CInt = 2.toCInt()

public val LSSLEEP: CInt = 3.toCInt()

public val LSSTOP: CInt = 4.toCInt()

public val LSZOMB: CInt = 5.toCInt()

public val LSONPROC: CInt = 7.toCInt()

public val LSSUSPENDED: CInt = 8.toCInt()

// sys/xattr.h
public val XATTR_CREATE: CInt = 0x01.toCInt()

public val XATTR_REPLACE: CInt = 0x02.toCInt()

// sys/extattr.h
public val EXTATTR_NAMESPACE_EMPTY: CInt = 0.toCInt()

// For getrandom()
public val GRND_NONBLOCK: CUint = 0x1u.toCUint()

public val GRND_RANDOM: CUint = 0x2u.toCUint()

public val GRND_INSECURE: CUint = 0x4u.toCUint()

// sys/reboot.h
public val RB_ASKNAME: CInt = 0x000000001.toCInt()

public val RB_SINGLE: CInt = 0x000000002.toCInt()

public val RB_NOSYNC: CInt = 0x000000004.toCInt()

public val RB_HALT: CInt = 0x000000008.toCInt()

public val RB_INITNAME: CInt = 0x000000010.toCInt()

public val RB_KDB: CInt = 0x000000040.toCInt()

public val RB_RDONLY: CInt = 0x000000080.toCInt()

public val RB_DUMP: CInt = 0x000000100.toCInt()

public val RB_MINIROOT: CInt = 0x000000200.toCInt()

public val RB_STRING: CInt = 0x000000400.toCInt()

public val RB_POWERDOWN: CInt = RB_HALT or 0x000000800.toCInt()

public val RB_USERCONF: CInt = 0x000001000.toCInt()

// net/route.h
public val RTF_MASK: CInt = 0x80.toCInt()

public val RTF_CONNECTED: CInt = 0x100.toCInt()

public val RTF_ANNOUNCE: CInt = 0x20000.toCInt()

public val RTF_SRC: CInt = 0x10000.toCInt()

public val RTF_LOCAL: CInt = 0x40000.toCInt()

public val RTF_BROADCAST: CInt = 0x80000.toCInt()

public val RTF_UPDATING: CInt = 0x100000.toCInt()

public val RTF_DONTCHANGEIFA: CInt = 0x200000.toCInt()

public val RTM_VERSION: CInt = 4.toCInt()

public val RTM_LOCK: CInt = 0x8.toCInt()

public val RTM_IFANNOUNCE: CInt = 0x10.toCInt()

public val RTM_IEEE80211: CInt = 0x11.toCInt()

public val RTM_SETGATE: CInt = 0x12.toCInt()

public val RTM_LLINFO_UPD: CInt = 0x13.toCInt()

public val RTM_IFINFO: CInt = 0x14.toCInt()

public val RTM_OCHGADDR: CInt = 0x15.toCInt()

public val RTM_NEWADDR: CInt = 0x16.toCInt()

public val RTM_DELADDR: CInt = 0x17.toCInt()

public val RTM_CHGADDR: CInt = 0x18.toCInt()

public val RTA_TAG: CInt = 0x100.toCInt()

public val RTAX_TAG: CInt = 8.toCInt()

public val RTAX_MAX: CInt = 9.toCInt()

// For eventfd
public val EFD_SEMAPHORE: CInt = O_RDWR

public val EFD_NONBLOCK: CInt = O_NONBLOCK

public val EFD_CLOEXEC: CInt = O_CLOEXEC

// sys/timerfd.h
public val TFD_CLOEXEC: Int = O_CLOEXEC.toInt()

public val TFD_NONBLOCK: Int = O_NONBLOCK.toInt()

public val TFD_TIMER_ABSTIME: Int = O_WRONLY.toInt()

public val TFD_TIMER_CANCEL_ON_SET: Int = O_RDWR.toInt()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(ptmMagic = 0x33330003u.toCUint(), ptmErrorcheck = 0u.toCUchar(), ptmPad1 = UByteArray(0), ptmUnused = 0u.toCUchar(), ptmPad2 = UByteArray(0), ptmWaiters = MutPtr(0L), ptmOwner = 0u.toUsize(), ptmRecursed = 0u.toCUint(), ptmSpare2 = MutPtr(0L))
