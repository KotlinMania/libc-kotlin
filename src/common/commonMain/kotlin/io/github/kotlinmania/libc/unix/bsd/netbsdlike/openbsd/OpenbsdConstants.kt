package io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.LC_COLLATE
import io.github.kotlinmania.libc.unix.bsd.LC_CTYPE
import io.github.kotlinmania.libc.unix.bsd.LC_MESSAGES
import io.github.kotlinmania.libc.unix.bsd.LC_MONETARY
import io.github.kotlinmania.libc.unix.bsd.LC_NUMERIC
import io.github.kotlinmania.libc.unix.bsd.LC_TIME
import io.github.kotlinmania.libc.unix.bsd.MDMBUF
import io.github.kotlinmania.libc.unix.bsd.O_SYNC
import io.github.kotlinmania.libc.unix.bsd.POLLRDNORM
import io.github.kotlinmania.libc.unix.bsd.RTF_BLACKHOLE
import io.github.kotlinmania.libc.unix.bsd.RTF_PROTO1
import io.github.kotlinmania.libc.unix.bsd.RTF_PROTO2
import io.github.kotlinmania.libc.unix.bsd.RTF_REJECT
import io.github.kotlinmania.libc.unix.bsd.RTF_STATIC
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.CRTSCTS
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.ClockidT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.TcflagT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.openbsd.aarch64.MAX_PAGE_SHIFT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public val UT_NAMESIZE: Usize = 32u.toUsize()

public val UT_LINESIZE: Usize = 8u.toUsize()

public val UT_HOSTSIZE: Usize = 256u.toUsize()

public val O_CLOEXEC: CInt = 0x10000.toCInt()

public val O_DIRECTORY: CInt = 0x20000.toCInt()

public val O_RSYNC: CInt = O_SYNC

public val MS_SYNC: CInt = 0x0002.toCInt()

public val MS_INVALIDATE: CInt = 0x0004.toCInt()

public val POLLNORM: CShort = POLLRDNORM

public val ENOATTR: CInt = 83.toCInt()

public val EILSEQ: CInt = 84.toCInt()

public val EOVERFLOW: CInt = 87.toCInt()

public val ECANCELED: CInt = 88.toCInt()

public val EIDRM: CInt = 89.toCInt()

public val ENOMSG: CInt = 90.toCInt()

public val ENOTSUP: CInt = 91.toCInt()

public val EBADMSG: CInt = 92.toCInt()

public val ENOTRECOVERABLE: CInt = 93.toCInt()

public val EOWNERDEAD: CInt = 94.toCInt()

public val EPROTO: CInt = 95.toCInt()

public val ELAST: CInt = 95.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 10.toCInt()

public val UTIME_OMIT: CLong = -1.toCLong()

public val UTIME_NOW: CLong = -2.toCLong()

public val AT_FDCWD: CInt = -100.toCInt()

public val AT_EACCESS: CInt = 0x01.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 0x02.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x04.toCInt()

public val AT_REMOVEDIR: CInt = 0x08.toCInt()

public val AT_NULL: CInt = 0.toCInt()

public val AT_IGNORE: CInt = 1.toCInt()

public val AT_PAGESZ: CInt = 6.toCInt()

public val AT_HWCAP: CInt = 25.toCInt()

public val AT_HWCAP2: CInt = 26.toCInt()

public val RLIM_NLIMITS: CInt = 9.toCInt()

public val SO_TIMESTAMP: CInt = 0x0800.toCInt()

public val SO_SNDTIMEO: CInt = 0x1005.toCInt()

public val SO_RCVTIMEO: CInt = 0x1006.toCInt()

public val SO_BINDANY: CInt = 0x1000.toCInt()

public val SO_NETPROC: CInt = 0x1020.toCInt()

public val SO_RTABLE: CInt = 0x1021.toCInt()

public val SO_PEERCRED: CInt = 0x1022.toCInt()

public val SO_SPLICE: CInt = 0x1023.toCInt()

public val SO_DOMAIN: CInt = 0x1024.toCInt()

public val SO_PROTOCOL: CInt = 0x1025.toCInt()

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
 * CARP
 */
public val IPPROTO_CARP: CInt = 112.toCInt()

/**
 * unicast MPLS packet
 */
public val IPPROTO_MPLS: CInt = 137.toCInt()

/**
 * PFSYNC
 */
public val IPPROTO_PFSYNC: CInt = 240.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

// Only used internally, so it can be outside the range of valid IP protocols
public val IPPROTO_DIVERT: CInt = 258.toCInt()

public val IP_RECVDSTADDR: CInt = 7.toCInt()

public val IP_SENDSRCADDR: CInt = IP_RECVDSTADDR

public val IP_RECVIF: CInt = 30.toCInt()

// sys/netinet/in.h
public val TCP_MD5SIG: CInt = 0x04.toCInt()

public val TCP_NOPUSH: CInt = 0x10.toCInt()

public val MSG_WAITFORONE: CInt = 0x1000.toCInt()

public val AF_ECMA: CInt = 8.toCInt()

public val AF_ROUTE: CInt = 17.toCInt()

public val AF_ENCAP: CInt = 28.toCInt()

public val AF_SIP: CInt = 29.toCInt()

public val AF_KEY: CInt = 30.toCInt()

public val PSEUDO_AF_HDRCMPLT: CInt = 31.toCInt()

public val AF_BLUETOOTH: CInt = 32.toCInt()

public val AF_MPLS: CInt = 33.toCInt()

public val PSEUDO_AF_PFLOW: CInt = 34.toCInt()

public val PSEUDO_AF_PIPEX: CInt = 35.toCInt()

public val NET_RT_DUMP: CInt = 1.toCInt()

public val NET_RT_FLAGS: CInt = 2.toCInt()

public val NET_RT_IFLIST: CInt = 3.toCInt()

public val NET_RT_STATS: CInt = 4.toCInt()

public val NET_RT_TABLE: CInt = 5.toCInt()

public val NET_RT_IFNAMES: CInt = 6.toCInt()

public val NET_RT_MAXID: CInt = 7.toCInt()

public val IPV6_JOIN_GROUP: CInt = 12.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 13.toCInt()

public val PF_ROUTE: CInt = AF_ROUTE

public val PF_ECMA: CInt = AF_ECMA

public val PF_ENCAP: CInt = AF_ENCAP

public val PF_SIP: CInt = AF_SIP

public val PF_KEY: CInt = AF_KEY

public val PF_BPF: CInt = PSEUDO_AF_HDRCMPLT

public val PF_BLUETOOTH: CInt = AF_BLUETOOTH

public val PF_MPLS: CInt = AF_MPLS

public val PF_PFLOW: CInt = PSEUDO_AF_PFLOW

public val PF_PIPEX: CInt = PSEUDO_AF_PIPEX

public val SCM_TIMESTAMP: CInt = 0x04.toCInt()

public val O_DSYNC: CInt = 128.toCInt()

public val MAP_RENAME: CInt = 0x0000.toCInt()

public val MAP_NORESERVE: CInt = 0x0000.toCInt()

public val MAP_HASSEMAPHORE: CInt = 0x0000.toCInt()

public val MAP_TRYFIXED: CInt = 0.toCInt()

public val EIPSEC: CInt = 82.toCInt()

public val ENOMEDIUM: CInt = 85.toCInt()

public val EMEDIUMTYPE: CInt = 86.toCInt()

public val EAI_BADFLAGS: CInt = -1.toCInt()

public val EAI_NONAME: CInt = -2.toCInt()

public val EAI_AGAIN: CInt = -3.toCInt()

public val EAI_FAIL: CInt = -4.toCInt()

public val EAI_NODATA: CInt = -5.toCInt()

public val EAI_FAMILY: CInt = -6.toCInt()

public val EAI_SOCKTYPE: CInt = -7.toCInt()

public val EAI_SERVICE: CInt = -8.toCInt()

public val EAI_MEMORY: CInt = -10.toCInt()

public val EAI_SYSTEM: CInt = -11.toCInt()

public val EAI_OVERFLOW: CInt = -14.toCInt()

public val RUSAGE_THREAD: CInt = 1.toCInt()

public val MAP_COPY: CInt = 0x0002.toCInt()

public val MAP_NOEXTEND: CInt = 0x0000.toCInt()

public val PC_LINK_MAX: CInt = 1.toCInt()

public val PC_MAX_CANON: CInt = 2.toCInt()

public val PC_MAX_INPUT: CInt = 3.toCInt()

public val PC_NAME_MAX: CInt = 4.toCInt()

public val PC_PATH_MAX: CInt = 5.toCInt()

public val PC_PIPE_BUF: CInt = 6.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 7.toCInt()

public val PC_NO_TRUNC: CInt = 8.toCInt()

public val PC_VDISABLE: CInt = 9.toCInt()

public val PC_2_SYMLINKS: CInt = 10.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 11.toCInt()

public val PC_ASYNC_IO: CInt = 12.toCInt()

public val PC_FILESIZEBITS: CInt = 13.toCInt()

public val PC_PRIO_IO: CInt = 14.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 15.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 16.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 17.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 18.toCInt()

public val PC_SYMLINK_MAX: CInt = 19.toCInt()

public val PC_SYNC_IO: CInt = 20.toCInt()

public val PC_TIMESTAMP_RESOLUTION: CInt = 21.toCInt()

public val CS_PATH: CInt = 1.toCInt()

public val SC_CLK_TCK: CInt = 3.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 31.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 32.toCInt()

public val SC_HOST_NAME_MAX: CInt = 33.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 34.toCInt()

public val SC_2_PBS: CInt = 35.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 36.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 37.toCInt()

public val SC_2_PBS_LOCATE: CInt = 38.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 39.toCInt()

public val SC_2_PBS_TRACK: CInt = 40.toCInt()

public val SC_ADVISORY_INFO: CInt = 41.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 42.toCInt()

public val SC_AIO_MAX: CInt = 43.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 44.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 45.toCInt()

public val SC_ATEXIT_MAX: CInt = 46.toCInt()

public val SC_BARRIERS: CInt = 47.toCInt()

public val SC_CLOCK_SELECTION: CInt = 48.toCInt()

public val SC_CPUTIME: CInt = 49.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 50.toCInt()

public val SC_IOV_MAX: CInt = 51.toCInt()

public val SC_IPV6: CInt = 52.toCInt()

public val SC_MAPPED_FILES: CInt = 53.toCInt()

public val SC_MEMLOCK: CInt = 54.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 55.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 56.toCInt()

public val SC_MESSAGE_PASSING: CInt = 57.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 58.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 59.toCInt()

public val SC_PRIORITIZED_IO: CInt = 60.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 61.toCInt()

public val SC_RAW_SOCKETS: CInt = 62.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 63.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 64.toCInt()

public val SC_REGEXP: CInt = 65.toCInt()

public val SC_RTSIG_MAX: CInt = 66.toCInt()

public val SC_SEMAPHORES: CInt = 67.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 68.toCInt()

public val SC_SHELL: CInt = 69.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 70.toCInt()

public val SC_SPAWN: CInt = 71.toCInt()

public val SC_SPIN_LOCKS: CInt = 72.toCInt()

public val SC_SPORADIC_SERVER: CInt = 73.toCInt()

public val SC_SS_REPL_MAX: CInt = 74.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 75.toCInt()

public val SC_SYMLOOP_MAX: CInt = 76.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 77.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 78.toCInt()

public val SC_THREAD_CPUTIME: CInt = 79.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 80.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 81.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 82.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 83.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 84.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 85.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 86.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 87.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 88.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 89.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 90.toCInt()

public val SC_THREADS: CInt = 91.toCInt()

public val SC_TIMEOUTS: CInt = 92.toCInt()

public val SC_TIMER_MAX: CInt = 93.toCInt()

public val SC_TIMERS: CInt = 94.toCInt()

public val SC_TRACE: CInt = 95.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 96.toCInt()

public val SC_TRACE_EVENT_NAME_MAX: CInt = 97.toCInt()

public val SC_TRACE_INHERIT: CInt = 98.toCInt()

public val SC_TRACE_LOG: CInt = 99.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 100.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 101.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 102.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 103.toCInt()

public val SC_TRACE_NAME_MAX: CInt = 104.toCInt()

public val SC_TRACE_SYS_MAX: CInt = 105.toCInt()

public val SC_TRACE_USER_EVENT_MAX: CInt = 106.toCInt()

public val SC_TTY_NAME_MAX: CInt = 107.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 108.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 109.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 110.toCInt()

public val SC_V6_LP64_OFF64: CInt = 111.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 112.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 113.toCInt()

public val SC_V7_ILP32_OFFBIG: CInt = 114.toCInt()

public val SC_V7_LP64_OFF64: CInt = 115.toCInt()

public val SC_V7_LPBIG_OFFBIG: CInt = 116.toCInt()

public val SC_XOPEN_CRYPT: CInt = 117.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 118.toCInt()

public val SC_XOPEN_LEGACY: CInt = 119.toCInt()

public val SC_XOPEN_REALTIME: CInt = 120.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 121.toCInt()

public val SC_XOPEN_STREAMS: CInt = 122.toCInt()

public val SC_XOPEN_UNIX: CInt = 123.toCInt()

public val SC_XOPEN_UUCP: CInt = 124.toCInt()

public val SC_XOPEN_VERSION: CInt = 125.toCInt()

public val SC_PHYS_PAGES: CInt = 500.toCInt()

public val SC_AVPHYS_PAGES: CInt = 501.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 502.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 503.toCInt()

public val FD_SETSIZE: Usize = 1024u.toUsize()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_OTHER: CInt = 2.toCInt()

public val SCHED_RR: CInt = 3.toCInt()

public val ST_NOSUID: CUlong = 2u.toCUlong()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 1.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 2.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 3.toCInt()

public val PTHREAD_MUTEX_STRICT_NP: CInt = 4.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_STRICT_NP

public val EVFILT_READ: Short = (-1).toShort()

public val EVFILT_WRITE: Short = (-2).toShort()

public val EVFILT_AIO: Short = (-3).toShort()

public val EVFILT_VNODE: Short = (-4).toShort()

public val EVFILT_PROC: Short = (-5).toShort()

public val EVFILT_SIGNAL: Short = (-6).toShort()

public val EVFILT_TIMER: Short = (-7).toShort()

public val EVFILT_DEVICE: Short = (-8).toShort()

public val EVFILT_EXCEPT: Short = (-9).toShort()

public val EVFILT_USER: Short = (-10).toShort()

public val EV_ADD: UShort = 0x1u.toUShort()

public val EV_DELETE: UShort = 0x2u.toUShort()

public val EV_ENABLE: UShort = 0x4u.toUShort()

public val EV_DISABLE: UShort = 0x8u.toUShort()

public val EV_ONESHOT: UShort = 0x10u.toUShort()

public val EV_CLEAR: UShort = 0x20u.toUShort()

public val EV_RECEIPT: UShort = 0x40u.toUShort()

public val EV_DISPATCH: UShort = 0x80u.toUShort()

public val EV_FLAG1: UShort = 0x2000u.toUShort()

public val EV_ERROR: UShort = 0x4000u.toUShort()

public val EV_EOF: UShort = 0x8000u.toUShort()

public val EV_SYSFLAGS: UShort = 0xf800u.toUShort()

public val NOTE_TRIGGER: UInt = 0x01000000u

public val NOTE_FFNOP: UInt = 0x00000000u

public val NOTE_FFAND: UInt = 0x40000000u

public val NOTE_FFOR: UInt = 0x80000000u

public val NOTE_FFCOPY: UInt = 0xc0000000u

public val NOTE_FFCTRLMASK: UInt = 0xc0000000u

public val NOTE_FFLAGSMASK: UInt = 0x00ffffffu

public val NOTE_LOWAT: UInt = 0x00000001u

public val NOTE_EOF: UInt = 0x00000002u

public val NOTE_OOB: UInt = 0x00000004u

public val NOTE_DELETE: UInt = 0x00000001u

public val NOTE_WRITE: UInt = 0x00000002u

public val NOTE_EXTEND: UInt = 0x00000004u

public val NOTE_ATTRIB: UInt = 0x00000008u

public val NOTE_LINK: UInt = 0x00000010u

public val NOTE_RENAME: UInt = 0x00000020u

public val NOTE_REVOKE: UInt = 0x00000040u

public val NOTE_TRUNCATE: UInt = 0x00000080u

public val NOTE_EXIT: UInt = 0x80000000u

public val NOTE_FORK: UInt = 0x40000000u

public val NOTE_EXEC: UInt = 0x20000000u

public val NOTE_PDATAMASK: UInt = 0x000fffffu

public val NOTE_PCTRLMASK: UInt = 0xf0000000u

public val NOTE_TRACK: UInt = 0x00000001u

public val NOTE_TRACKERR: UInt = 0x00000002u

public val NOTE_CHILD: UInt = 0x00000004u

public val NOTE_CHANGE: UInt = 0x00000001u

public val TMP_MAX: CUint = 0x7fffffffu.toCUint()

public val AI_PASSIVE: CInt = 1.toCInt()

public val AI_CANONNAME: CInt = 2.toCInt()

public val AI_NUMERICHOST: CInt = 4.toCInt()

public val AI_EXT: CInt = 8.toCInt()

public val AI_NUMERICSERV: CInt = 16.toCInt()

public val AI_FQDN: CInt = 32.toCInt()

public val AI_ADDRCONFIG: CInt = 64.toCInt()

public val NI_NUMERICHOST: CInt = 1.toCInt()

public val NI_NUMERICSERV: CInt = 2.toCInt()

public val NI_NOFQDN: CInt = 4.toCInt()

public val NI_NAMEREQD: CInt = 8.toCInt()

public val NI_DGRAM: CInt = 16.toCInt()

public val NI_MAXHOST: SizeT = 256u.toUsize()

public val RTLD_LOCAL: CInt = 0.toCInt()

public val CTL_MAXNAME: CInt = 12.toCInt()

public val CTLTYPE_NODE: CInt = 1.toCInt()

public val CTLTYPE_INT: CInt = 2.toCInt()

public val CTLTYPE_STRING: CInt = 3.toCInt()

public val CTLTYPE_QUAD: CInt = 4.toCInt()

public val CTLTYPE_STRUCT: CInt = 5.toCInt()

public val CTL_UNSPEC: CInt = 0.toCInt()

public val CTL_KERN: CInt = 1.toCInt()

public val CTL_VM: CInt = 2.toCInt()

public val CTL_FS: CInt = 3.toCInt()

public val CTL_NET: CInt = 4.toCInt()

public val CTL_DEBUG: CInt = 5.toCInt()

public val CTL_HW: CInt = 6.toCInt()

public val CTL_MACHDEP: CInt = 7.toCInt()

public val CTL_DDB: CInt = 9.toCInt()

public val CTL_VFS: CInt = 10.toCInt()

public val CTL_MAXID: CInt = 11.toCInt()

public val HW_NCPUONLINE: CInt = 25.toCInt()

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

public val KERN_PROF: CInt = 16.toCInt()

public val KERN_POSIX1: CInt = 17.toCInt()

public val KERN_NGROUPS: CInt = 18.toCInt()

public val KERN_JOB_CONTROL: CInt = 19.toCInt()

public val KERN_SAVED_IDS: CInt = 20.toCInt()

public val KERN_BOOTTIME: CInt = 21.toCInt()

public val KERN_DOMAINNAME: CInt = 22.toCInt()

public val KERN_MAXPARTITIONS: CInt = 23.toCInt()

public val KERN_RAWPARTITION: CInt = 24.toCInt()

public val KERN_MAXTHREAD: CInt = 25.toCInt()

public val KERN_NTHREADS: CInt = 26.toCInt()

public val KERN_OSVERSION: CInt = 27.toCInt()

public val KERN_SOMAXCONN: CInt = 28.toCInt()

public val KERN_SOMINCONN: CInt = 29.toCInt()

public val KERN_USERMOUNT: CInt = 30.toCInt()

public val KERN_NOSUIDCOREDUMP: CInt = 32.toCInt()

public val KERN_FSYNC: CInt = 33.toCInt()

public val KERN_SYSVMSG: CInt = 34.toCInt()

public val KERN_SYSVSEM: CInt = 35.toCInt()

public val KERN_SYSVSHM: CInt = 36.toCInt()

public val KERN_ARND: CInt = 37.toCInt()

public val KERN_MSGBUFSIZE: CInt = 38.toCInt()

public val KERN_MALLOCSTATS: CInt = 39.toCInt()

public val KERN_CPTIME: CInt = 40.toCInt()

public val KERN_NCHSTATS: CInt = 41.toCInt()

public val KERN_FORKSTAT: CInt = 42.toCInt()

public val KERN_NSELCOLL: CInt = 43.toCInt()

public val KERN_TTY: CInt = 44.toCInt()

public val KERN_CCPU: CInt = 45.toCInt()

public val KERN_FSCALE: CInt = 46.toCInt()

public val KERN_NPROCS: CInt = 47.toCInt()

public val KERN_MSGBUF: CInt = 48.toCInt()

public val KERN_POOL: CInt = 49.toCInt()

public val KERN_STACKGAPRANDOM: CInt = 50.toCInt()

public val KERN_SYSVIPC_INFO: CInt = 51.toCInt()

public val KERN_SPLASSERT: CInt = 54.toCInt()

public val KERN_PROC_ARGS: CInt = 55.toCInt()

public val KERN_NFILES: CInt = 56.toCInt()

public val KERN_TTYCOUNT: CInt = 57.toCInt()

public val KERN_NUMVNODES: CInt = 58.toCInt()

public val KERN_MBSTAT: CInt = 59.toCInt()

public val KERN_SEMINFO: CInt = 61.toCInt()

public val KERN_SHMINFO: CInt = 62.toCInt()

public val KERN_INTRCNT: CInt = 63.toCInt()

public val KERN_WATCHDOG: CInt = 64.toCInt()

public val KERN_PROC: CInt = 66.toCInt()

public val KERN_MAXCLUSTERS: CInt = 67.toCInt()

public val KERN_EVCOUNT: CInt = 68.toCInt()

public val KERN_TIMECOUNTER: CInt = 69.toCInt()

public val KERN_MAXLOCKSPERUID: CInt = 70.toCInt()

public val KERN_CPTIME2: CInt = 71.toCInt()

public val KERN_CACHEPCT: CInt = 72.toCInt()

public val KERN_FILE: CInt = 73.toCInt()

public val KERN_CONSDEV: CInt = 75.toCInt()

public val KERN_NETLIVELOCKS: CInt = 76.toCInt()

public val KERN_POOL_DEBUG: CInt = 77.toCInt()

public val KERN_PROC_CWD: CInt = 78.toCInt()

public val KERN_PROC_NOBROADCASTKILL: CInt = 79.toCInt()

public val KERN_PROC_VMMAP: CInt = 80.toCInt()

public val KERN_GLOBAL_PTRACE: CInt = 81.toCInt()

public val KERN_CONSBUFSIZE: CInt = 82.toCInt()

public val KERN_CONSBUF: CInt = 83.toCInt()

public val KERN_AUDIO: CInt = 84.toCInt()

public val KERN_CPUSTATS: CInt = 85.toCInt()

public val KERN_PFSTATUS: CInt = 86.toCInt()

public val KERN_TIMEOUT_STATS: CInt = 87.toCInt()

public val KERN_MAXID: CInt = 88.toCInt()

public val KERN_PROC_ALL: CInt = 0.toCInt()

public val KERN_PROC_PID: CInt = 1.toCInt()

public val KERN_PROC_PGRP: CInt = 2.toCInt()

public val KERN_PROC_SESSION: CInt = 3.toCInt()

public val KERN_PROC_TTY: CInt = 4.toCInt()

public val KERN_PROC_UID: CInt = 5.toCInt()

public val KERN_PROC_RUID: CInt = 6.toCInt()

public val KERN_PROC_KTHREAD: CInt = 7.toCInt()

public val KERN_PROC_SHOW_THREADS: CInt = 0x40000000.toCInt()

public val KERN_SYSVIPC_MSG_INFO: CInt = 1.toCInt()

public val KERN_SYSVIPC_SEM_INFO: CInt = 2.toCInt()

public val KERN_SYSVIPC_SHM_INFO: CInt = 3.toCInt()

public val KERN_PROC_ARGV: CInt = 1.toCInt()

public val KERN_PROC_NARGV: CInt = 2.toCInt()

public val KERN_PROC_ENV: CInt = 3.toCInt()

public val KERN_PROC_NENV: CInt = 4.toCInt()

public val KI_NGROUPS: CInt = 16.toCInt()

public val KI_MAXCOMLEN: CInt = 24.toCInt()

public val KI_WMESGLEN: CInt = 8.toCInt()

public val KI_MAXLOGNAME: CInt = 32.toCInt()

public val KI_EMULNAMELEN: CInt = 8.toCInt()

public val KVE_ET_OBJ: CInt = 0x00000001.toCInt()

public val KVE_ET_SUBMAP: CInt = 0x00000002.toCInt()

public val KVE_ET_COPYONWRITE: CInt = 0x00000004.toCInt()

public val KVE_ET_NEEDSCOPY: CInt = 0x00000008.toCInt()

public val KVE_ET_HOLE: CInt = 0x00000010.toCInt()

public val KVE_ET_NOFAULT: CInt = 0x00000020.toCInt()

public val KVE_ET_STACK: CInt = 0x00000040.toCInt()

public val KVE_ET_WC: CInt = 0x000000080.toCInt()

public val KVE_ET_CONCEAL: CInt = 0x000000100.toCInt()

public val KVE_ET_SYSCALL: CInt = 0x000000200.toCInt()

public val KVE_ET_FREEMAPPED: CInt = 0x000000800.toCInt()

public val KVE_PROT_NONE: CInt = 0x00000000.toCInt()

public val KVE_PROT_READ: CInt = 0x00000001.toCInt()

public val KVE_PROT_WRITE: CInt = 0x00000002.toCInt()

public val KVE_PROT_EXEC: CInt = 0x00000004.toCInt()

public val KVE_ADV_NORMAL: CInt = 0x00000000.toCInt()

public val KVE_ADV_RANDOM: CInt = 0x00000001.toCInt()

public val KVE_ADV_SEQUENTIAL: CInt = 0x00000002.toCInt()

public val KVE_INH_SHARE: CInt = 0x00000000.toCInt()

public val KVE_INH_COPY: CInt = 0x00000010.toCInt()

public val KVE_INH_NONE: CInt = 0x00000020.toCInt()

public val KVE_INH_ZERO: CInt = 0x00000030.toCInt()

public val KVE_F_STATIC: CInt = 0x1.toCInt()

public val KVE_F_KMEM: CInt = 0x2.toCInt()

public val CHWFLOW: TcflagT = MDMBUF.toCUint() or CRTSCTS

public val OLCUC: TcflagT = 0x20u.toCUint()

public val ONOCR: TcflagT = 0x40u.toCUint()

public val ONLRET: TcflagT = 0x80u.toCUint()

// https://github.com/openbsd/src/blob/HEAD/sys/sys/mount.h
public val ISOFSMNT_NORRIP: CInt = 0x1.toCInt()

// disable Rock Ridge Ext
public val ISOFSMNT_GENS: CInt = 0x2.toCInt()

// enable generation numbers
public val ISOFSMNT_EXTATT: CInt = 0x4.toCInt()

// enable extended attr
public val ISOFSMNT_NOJOLIET: CInt = 0x8.toCInt()

// disable Joliet Ext
public val ISOFSMNT_SESS: CInt = 0x10.toCInt()

// use isoArgs.sess
public val NFS_ARGSVERSION: CInt = 4.toCInt()

// change when nfsArgs changes
public val NFSMNT_RESVPORT: CInt = 0.toCInt()

// always use reserved ports
public val NFSMNT_SOFT: CInt = 0x1.toCInt()

// soft mount (hard is default)
public val NFSMNT_WSIZE: CInt = 0x2.toCInt()

// set write size
public val NFSMNT_RSIZE: CInt = 0x4.toCInt()

// set read size
public val NFSMNT_TIMEO: CInt = 0x8.toCInt()

// set initial timeout
public val NFSMNT_RETRANS: CInt = 0x10.toCInt()

// set number of request retries
public val NFSMNT_MAXGRPS: CInt = 0x20.toCInt()

// set maximum grouplist size
public val NFSMNT_INT: CInt = 0x40.toCInt()

// allow interrupts on hard mount
public val NFSMNT_NOCONN: CInt = 0x80.toCInt()

// Don't Connect the socket
public val NFSMNT_NQNFS: CInt = 0x100.toCInt()

// Use Nqnfs protocol
public val NFSMNT_NFSV3: CInt = 0x200.toCInt()

// Use NFS Version 3 protocol
public val NFSMNT_KERB: CInt = 0x400.toCInt()

// Use Kerberos authentication
public val NFSMNT_DUMBTIMR: CInt = 0x800.toCInt()

// Don't estimate rtt dynamically
public val NFSMNT_LEASETERM: CInt = 0x1000.toCInt()

// set lease term (nqnfs)
public val NFSMNT_READAHEAD: CInt = 0x2000.toCInt()

// set read ahead
public val NFSMNT_DEADTHRESH: CInt = 0x4000.toCInt()

// set dead server retry thresh
public val NFSMNT_NOAC: CInt = 0x8000.toCInt()

// disable attribute cache
public val NFSMNT_RDIRPLUS: CInt = 0x10000.toCInt()

// Use Readdirplus for V3
public val NFSMNT_READDIRSIZE: CInt = 0x20000.toCInt()

// Set readdir size
// Flags valid only in mount syscall arguments
public val NFSMNT_ACREGMIN: CInt = 0x40000.toCInt()

// acregmin field valid
public val NFSMNT_ACREGMAX: CInt = 0x80000.toCInt()

// acregmax field valid
public val NFSMNT_ACDIRMIN: CInt = 0x100000.toCInt()

// acdirmin field valid
public val NFSMNT_ACDIRMAX: CInt = 0x200000.toCInt()

// acdirmax field valid
// Flags valid only in kernel
public val NFSMNT_INTERNAL: CInt = 0xfffc0000L.toCInt()

// Bits set internally
public val NFSMNT_HASWRITEVERF: CInt = 0x40000.toCInt()

// Has write verifier for V3
public val NFSMNT_GOTPATHCONF: CInt = 0x80000.toCInt()

// Got the V3 pathconf info
public val NFSMNT_GOTFSINFO: CInt = 0x100000.toCInt()

// Got the V3 fsinfo
public val NFSMNT_MNTD: CInt = 0x200000.toCInt()

// Mnt server for mnt point
public val NFSMNT_DISMINPROG: CInt = 0x400000.toCInt()

// Dismount in progress
public val NFSMNT_DISMNT: CInt = 0x800000.toCInt()

// Dismounted
public val NFSMNT_SNDLOCK: CInt = 0x1000000.toCInt()

// Send socket lock
public val NFSMNT_WANTSND: CInt = 0x2000000.toCInt()

// Want above
public val NFSMNT_RCVLOCK: CInt = 0x4000000.toCInt()

// Rcv socket lock
public val NFSMNT_WANTRCV: CInt = 0x8000000.toCInt()

// Want above
public val NFSMNT_WAITAUTH: CInt = 0x10000000.toCInt()

// Wait for authentication
public val NFSMNT_HASAUTH: CInt = 0x20000000.toCInt()

// Has authenticator
public val NFSMNT_WANTAUTH: CInt = 0x40000000.toCInt()

// Wants an authenticator
public val NFSMNT_AUTHERR: CInt = 0x80000000L.toCInt()

// Authentication error
public val MSDOSFSMNT_SHORTNAME: CInt = 0x1.toCInt()

// Force old DOS short names only
public val MSDOSFSMNT_LONGNAME: CInt = 0x2.toCInt()

// Force Win'95 long names
public val MSDOSFSMNT_NOWIN95: CInt = 0x4.toCInt()

// Completely ignore Win95 entries
public val NTFS_MFLAG_CASEINS: CInt = 0x1.toCInt()

public val NTFS_MFLAG_ALLNAMES: CInt = 0x2.toCInt()

public val TMPFS_ARGS_VERSION: CInt = 1.toCInt()

public val SI_MAXSZ: SizeT = 128u.toUsize()

public val MAP_STACK: CInt = 0x4000.toCInt()

public val MAP_CONCEAL: CInt = 0x8000.toCInt()

// https://github.com/openbsd/src/blob/f8a2f73b6503213f5eb24ca315ac7e1f9421c0c9/sys/net/if.h#L135
public val LINK_STATE_UNKNOWN: CInt = 0.toCInt()

// link unknown
public val LINK_STATE_INVALID: CInt = 1.toCInt()

// link invalid
public val LINK_STATE_DOWN: CInt = 2.toCInt()

// link is down
public val LINK_STATE_KALIVE_DOWN: CInt = 3.toCInt()

// keepalive reports down
public val LINK_STATE_UP: CInt = 4.toCInt()

// link is up
public val LINK_STATE_HALF_DUPLEX: CInt = 5.toCInt()

// link is up and half duplex
public val LINK_STATE_FULL_DUPLEX: CInt = 6.toCInt()

// link is up and full duplex
// https://github.com/openbsd/src/blob/HEAD/sys/net/if.h#L187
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
public val IFF_STATICARP: CInt = 0x20.toCInt()

// only static ARP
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
public val IFF_MULTICAST: CInt = 0x8000.toCInt()

// supports multicast
public val PTHREAD_STACK_MIN: SizeT = 1u.toUsize() shl MAX_PAGE_SHIFT.toInt()

public val MINSIGSTKSZ: SizeT = 3u.toUsize() shl MAX_PAGE_SHIFT.toInt()

public val SIGSTKSZ: SizeT = MINSIGSTKSZ + (1u.toUsize() shl MAX_PAGE_SHIFT.toInt()) * 4u

public val PT_SET_EVENT_MASK: CInt = 12.toCInt()

public val PT_GET_EVENT_MASK: CInt = 13.toCInt()

public val PT_GET_PROCESS_STATE: CInt = 14.toCInt()

public val PT_GET_THREAD_FIRST: CInt = 15.toCInt()

public val PT_GET_THREAD_NEXT: CInt = 16.toCInt()

public val PT_FIRSTMACH: CInt = 32.toCInt()

public val PT_PTS_NAMELEN: CInt = 32.toCInt()

public val SOCK_CLOEXEC: CInt = 0x8000.toCInt()

public val SOCK_NONBLOCK: CInt = 0x4000.toCInt()

public val SOCK_DNS: CInt = 0x1000.toCInt()

public val BIOCGRSIG: CUlong = 0x40044273u.toCUlong()

public val BIOCSRSIG: CUlong = 0x80044272u.toCUlong()

public val BIOCSDLT: CUlong = 0x8004427au.toCUlong()

public val PTRACE_FORK: CInt = 0x0002.toCInt()

public val WCONTINUED: CInt = 0x08.toCInt()

public val WEXITED: CInt = 0x04.toCInt()

public val WSTOPPED: CInt = 0x02.toCInt()

// same as WUNTRACED
public val WNOWAIT: CInt = 0x10.toCInt()

public val WTRAPPED: CInt = 0x20.toCInt()

public val P_ALL: IdtypeT = 0u.toCUint()

public val P_PGID: IdtypeT = 1u.toCUint()

public val P_PID: IdtypeT = 2u.toCUint()

// search.h
public val FIND: Action = 0u.toCUint()

public val ENTER: Action = 1u.toCUint()

// futex.h
public val FUTEX_WAIT: CInt = 1.toCInt()

public val FUTEX_WAKE: CInt = 2.toCInt()

public val FUTEX_REQUEUE: CInt = 3.toCInt()

public val FUTEX_PRIVATE_FLAG: CInt = 128.toCInt()

// sysctl.h, kinfoProc pEflag constants
public val EPROC_CTTY: Int = 0x01

// controlling tty vnode active
public val EPROC_SLEADER: Int = 0x02

// session leader
public val EPROC_UNVEIL: Int = 0x04

// has unveil settings
public val EPROC_LKUNVEIL: Int = 0x08

// unveil is locked
// Flags for chflags(2)
public val UF_SETTABLE: CUint = 0x0000ffffu.toCUint()

public val UF_NODUMP: CUint = 0x00000001u.toCUint()

public val UF_IMMUTABLE: CUint = 0x00000002u.toCUint()

public val UF_APPEND: CUint = 0x00000004u.toCUint()

public val UF_OPAQUE: CUint = 0x00000008u.toCUint()

public val SF_SETTABLE: CUint = 0xffff0000u.toCUint()

public val SF_ARCHIVED: CUint = 0x00010000u.toCUint()

public val SF_IMMUTABLE: CUint = 0x00020000u.toCUint()

public val SF_APPEND: CUint = 0x00040000u.toCUint()

// sys/execElf.h - Legal values for pType (segment type).
public val PT_NULL: UInt = 0u

public val PT_LOAD: UInt = 1u

public val PT_DYNAMIC: UInt = 2u

public val PT_INTERP: UInt = 3u

public val PT_NOTE: UInt = 4u

public val PT_SHLIB: UInt = 5u

public val PT_PHDR: UInt = 6u

public val PT_TLS: UInt = 7u

public val PT_LOOS: UInt = 0x60000000u

public val PT_HIOS: UInt = 0x6fffffffu

public val PT_LOPROC: UInt = 0x70000000u

public val PT_HIPROC: UInt = 0x7fffffffu

public val PT_GNU_EH_FRAME: UInt = 0x6474e550u

public val PT_GNU_RELRO: UInt = 0x6474e552u

// sys/execElf.h - Legal values for pFlags (segment flags).
public val PF_X: UInt = 0x1u

public val PF_W: UInt = 0x2u

public val PF_R: UInt = 0x4u

public val PF_MASKOS: UInt = 0x0ff00000u

public val PF_MASKPROC: UInt = 0xf0000000u

// sys/mount.h
public val MNT_NOPERM: CInt = 0x00000020.toCInt()

public val MNT_WXALLOWED: CInt = 0x00000800.toCInt()

public val MNT_EXRDONLY: CInt = 0x00000080.toCInt()

public val MNT_DEFEXPORTED: CInt = 0x00000200.toCInt()

public val MNT_EXPORTANON: CInt = 0x00000400.toCInt()

public val MNT_ROOTFS: CInt = 0x00004000.toCInt()

public val MNT_NOATIME: CInt = 0x00008000.toCInt()

public val MNT_DELEXPORT: CInt = 0x00020000.toCInt()

public val MNT_STALLED: CInt = 0x00100000.toCInt()

public val MNT_SWAPPABLE: CInt = 0x00200000.toCInt()

public val MNT_WANTRDWR: CInt = 0x02000000.toCInt()

public val MNT_SOFTDEP: CInt = 0x04000000.toCInt()

public val MNT_DOOMED: CInt = 0x08000000.toCInt()

// For use with vfsFsync and getfsstat
public val MNT_WAIT: CInt = 1.toCInt()

public val MNT_NOWAIT: CInt = 2.toCInt()

public val MNT_LAZY: CInt = 3.toCInt()

// sys/_time.h
public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 2.toCInt()

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 4.toCInt()

public val CLOCK_UPTIME: ClockidT = 5.toCInt()

public val CLOCK_BOOTTIME: ClockidT = 6.toCInt()

public val LC_COLLATE_MASK: CInt = 1.toCInt() shl LC_COLLATE.toInt()

public val LC_CTYPE_MASK: CInt = 1.toCInt() shl LC_CTYPE.toInt()

public val LC_MONETARY_MASK: CInt = 1.toCInt() shl LC_MONETARY.toInt()

public val LC_NUMERIC_MASK: CInt = 1.toCInt() shl LC_NUMERIC.toInt()

public val LC_TIME_MASK: CInt = 1.toCInt() shl LC_TIME.toInt()

public val LC_MESSAGES_MASK: CInt = 1.toCInt() shl LC_MESSAGES.toInt()

public val LC_LAST: CInt = 7.toCInt()

public val LC_ALL_MASK: CInt = (1.toCInt() shl LC_LAST.toInt()) - 2.toCInt()

public val LC_GLOBAL_LOCALE: LocaleT = MutPtr((-1.toIsize()).toLong())

// sys/reboot.h
public val RB_ASKNAME: CInt = 0x00001.toCInt()

public val RB_SINGLE: CInt = 0x00002.toCInt()

public val RB_NOSYNC: CInt = 0x00004.toCInt()

public val RB_HALT: CInt = 0x00008.toCInt()

public val RB_INITNAME: CInt = 0x00010.toCInt()

public val RB_KDB: CInt = 0x00040.toCInt()

public val RB_RDONLY: CInt = 0x00080.toCInt()

public val RB_DUMP: CInt = 0x00100.toCInt()

public val RB_MINIROOT: CInt = 0x00200.toCInt()

public val RB_CONFIG: CInt = 0x00400.toCInt()

public val RB_TIMEBAD: CInt = 0x00800.toCInt()

public val RB_POWERDOWN: CInt = 0x01000.toCInt()

public val RB_SERCONS: CInt = 0x02000.toCInt()

public val RB_USERREQ: CInt = 0x04000.toCInt()

public val RB_RESET: CInt = 0x08000.toCInt()

public val RB_GOODRANDOM: CInt = 0x10000.toCInt()

public val RB_UNHIBERNATE: CInt = 0x20000.toCInt()

// net/route.h
public val RTF_CLONING: CInt = 0x100.toCInt()

public val RTF_MULTICAST: CInt = 0x200.toCInt()

public val RTF_LLINFO: CInt = 0x400.toCInt()

public val RTF_PROTO3: CInt = 0x2000.toCInt()

public val RTF_ANNOUNCE: CInt = RTF_PROTO2

public val RTF_CLONED: CInt = 0x10000.toCInt()

public val RTF_CACHED: CInt = 0x20000.toCInt()

public val RTF_MPATH: CInt = 0x40000.toCInt()

public val RTF_MPLS: CInt = 0x100000.toCInt()

public val RTF_LOCAL: CInt = 0x200000.toCInt()

public val RTF_BROADCAST: CInt = 0x400000.toCInt()

public val RTF_CONNECTED: CInt = 0x800000.toCInt()

public val RTF_BFD: CInt = 0x1000000.toCInt()

public val RTF_FMASK: CInt = RTF_LLINFO or RTF_PROTO1 or RTF_PROTO2 or RTF_PROTO3 or RTF_BLACKHOLE or RTF_REJECT or RTF_STATIC or RTF_MPLS or RTF_BFD

public val RTM_VERSION: CInt = 5.toCInt()

public val RTM_RESOLVE: CInt = 0xb.toCInt()

public val RTM_NEWADDR: CInt = 0xc.toCInt()

public val RTM_DELADDR: CInt = 0xd.toCInt()

public val RTM_IFINFO: CInt = 0xe.toCInt()

public val RTM_IFANNOUNCE: CInt = 0xf.toCInt()

public val RTM_DESYNC: CInt = 0x10.toCInt()

public val RTM_INVALIDATE: CInt = 0x11.toCInt()

public val RTM_BFD: CInt = 0x12.toCInt()

public val RTM_PROPOSAL: CInt = 0x13.toCInt()

public val RTM_CHGADDRATTR: CInt = 0x14.toCInt()

public val RTM_80211INFO: CInt = 0x15.toCInt()

public val RTM_SOURCE: CInt = 0x16.toCInt()

public val RTA_SRC: CInt = 0x100.toCInt()

public val RTA_SRCMASK: CInt = 0x200.toCInt()

public val RTA_LABEL: CInt = 0x400.toCInt()

public val RTA_BFD: CInt = 0x800.toCInt()

public val RTA_DNS: CInt = 0x1000.toCInt()

public val RTA_STATIC: CInt = 0x2000.toCInt()

public val RTA_SEARCH: CInt = 0x4000.toCInt()

public val RTAX_SRC: CInt = 8.toCInt()

public val RTAX_SRCMASK: CInt = 9.toCInt()

public val RTAX_LABEL: CInt = 10.toCInt()

public val RTAX_BFD: CInt = 11.toCInt()

public val RTAX_DNS: CInt = 12.toCInt()

public val RTAX_STATIC: CInt = 13.toCInt()

public val RTAX_SEARCH: CInt = 14.toCInt()

public val RTAX_MAX: CInt = 15.toCInt()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT = MutPtr(0L)

public val PTHREAD_COND_INITIALIZER: PthreadCondT = MutPtr(0L)

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT = MutPtr(0L)

public val SI_PAD: SizeT = (SI_MAXSZ / sizeOf<CInt>(typeLayoutT = PrimitiveLayouts.C_INT)) - 3u
