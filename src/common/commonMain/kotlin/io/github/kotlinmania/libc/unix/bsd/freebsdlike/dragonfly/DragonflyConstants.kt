package io.github.kotlinmania.libc.unix.bsd.freebsdlike.dragonfly

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.RlimT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.toUsize

public val RAND_MAX: CInt = 0x7fffffff.toCInt()

public val PTHREAD_STACK_MIN: SizeT = 16384u.toUsize()

public val SIGSTKSZ: SizeT = 40960u.toUsize()

public val SIGCKPT: CInt = 33.toCInt()

public val SIGCKPTEXIT: CInt = 34.toCInt()

public val CKPT_FREEZE: CInt = 0x1.toCInt()

public val CKPT_THAW: CInt = 0x2.toCInt()

public val MADV_INVAL: CInt = 10.toCInt()

public val MADV_SETMAP: CInt = 11.toCInt()

public val O_CLOEXEC: CInt = 0x00020000.toCInt()

public val O_DIRECTORY: CInt = 0x08000000.toCInt()

public val F_GETLK: CInt = 7.toCInt()

public val F_SETLK: CInt = 8.toCInt()

public val F_SETLKW: CInt = 9.toCInt()

public val F_GETPATH: CInt = 19.toCInt()

public val ENOMEDIUM: CInt = 93.toCInt()

public val ENOTRECOVERABLE: CInt = 94.toCInt()

public val EOWNERDEAD: CInt = 95.toCInt()

public val EASYNC: CInt = 99.toCInt()

public val ELAST: CInt = 99.toCInt()

public val RLIMIT_POSIXLOCKS: CInt = 11.toCInt()

public val RLIM_NLIMITS: RlimT = 12L

public val Q_GETQUOTA: CInt = 0x300.toCInt()

public val Q_SETQUOTA: CInt = 0x400.toCInt()

public val CTL_UNSPEC: CInt = 0.toCInt()

public val CTL_KERN: CInt = 1.toCInt()

public val CTL_VM: CInt = 2.toCInt()

public val CTL_VFS: CInt = 3.toCInt()

public val CTL_NET: CInt = 4.toCInt()

public val CTL_DEBUG: CInt = 5.toCInt()

public val CTL_HW: CInt = 6.toCInt()

public val CTL_MACHDEP: CInt = 7.toCInt()

public val CTL_USER: CInt = 8.toCInt()

public val CTL_P1003_1B: CInt = 9.toCInt()

public val CTL_LWKT: CInt = 10.toCInt()

public val CTL_MAXID: CInt = 11.toCInt()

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

public val KERN_BOOTTIME: CInt = 21.toCInt()

public val KERN_NISDOMAINNAME: CInt = 22.toCInt()

public val KERN_UPDATEINTERVAL: CInt = 23.toCInt()

public val KERN_OSRELDATE: CInt = 24.toCInt()

public val KERN_NTP_PLL: CInt = 25.toCInt()

public val KERN_BOOTFILE: CInt = 26.toCInt()

public val KERN_MAXFILESPERPROC: CInt = 27.toCInt()

public val KERN_MAXPROCPERUID: CInt = 28.toCInt()

public val KERN_DUMPDEV: CInt = 29.toCInt()

public val KERN_IPC: CInt = 30.toCInt()

public val KERN_DUMMY: CInt = 31.toCInt()

public val KERN_PS_STRINGS: CInt = 32.toCInt()

public val KERN_USRSTACK: CInt = 33.toCInt()

public val KERN_LOGSIGEXIT: CInt = 34.toCInt()

public val KERN_IOV_MAX: CInt = 35.toCInt()

public val KERN_MAXPOSIXLOCKSPERUID: CInt = 36.toCInt()

public val KERN_MAXID: CInt = 37.toCInt()

public val KERN_PROC_ALL: CInt = 0.toCInt()

public val KERN_PROC_PID: CInt = 1.toCInt()

public val KERN_PROC_PGRP: CInt = 2.toCInt()

public val KERN_PROC_SESSION: CInt = 3.toCInt()

public val KERN_PROC_TTY: CInt = 4.toCInt()

public val KERN_PROC_UID: CInt = 5.toCInt()

public val KERN_PROC_RUID: CInt = 6.toCInt()

public val KERN_PROC_ARGS: CInt = 7.toCInt()

public val KERN_PROC_CWD: CInt = 8.toCInt()

public val KERN_PROC_PATHNAME: CInt = 9.toCInt()

public val KERN_PROC_FLAGMASK: CInt = 0x10.toCInt()

public val KERN_PROC_FLAG_LWP: CInt = 0x10.toCInt()

public val KIPC_MAXSOCKBUF: CInt = 1.toCInt()

public val KIPC_SOCKBUF_WASTE: CInt = 2.toCInt()

public val KIPC_SOMAXCONN: CInt = 3.toCInt()

public val KIPC_MAX_LINKHDR: CInt = 4.toCInt()

public val KIPC_MAX_PROTOHDR: CInt = 5.toCInt()

public val KIPC_MAX_HDR: CInt = 6.toCInt()

public val KIPC_MAX_DATALEN: CInt = 7.toCInt()

public val KIPC_MBSTAT: CInt = 8.toCInt()

public val KIPC_NMBCLUSTERS: CInt = 9.toCInt()

public val HW_MACHINE: CInt = 1.toCInt()

public val HW_MODEL: CInt = 2.toCInt()

public val HW_NCPU: CInt = 3.toCInt()

public val HW_BYTEORDER: CInt = 4.toCInt()

public val HW_PHYSMEM: CInt = 5.toCInt()

public val HW_USERMEM: CInt = 6.toCInt()

public val HW_PAGESIZE: CInt = 7.toCInt()

public val HW_DISKNAMES: CInt = 8.toCInt()

public val HW_DISKSTATS: CInt = 9.toCInt()

public val HW_FLOATINGPT: CInt = 10.toCInt()

public val HW_MACHINE_ARCH: CInt = 11.toCInt()

public val HW_MACHINE_PLATFORM: CInt = 12.toCInt()

public val HW_SENSORS: CInt = 13.toCInt()

public val HW_MAXID: CInt = 14.toCInt()

public val USER_CS_PATH: CInt = 1.toCInt()

public val USER_BC_BASE_MAX: CInt = 2.toCInt()

public val USER_BC_DIM_MAX: CInt = 3.toCInt()

public val USER_BC_SCALE_MAX: CInt = 4.toCInt()

public val USER_BC_STRING_MAX: CInt = 5.toCInt()

public val USER_COLL_WEIGHTS_MAX: CInt = 6.toCInt()

public val USER_EXPR_NEST_MAX: CInt = 7.toCInt()

public val USER_LINE_MAX: CInt = 8.toCInt()

public val USER_RE_DUP_MAX: CInt = 9.toCInt()

public val USER_POSIX2_VERSION: CInt = 10.toCInt()

public val USER_POSIX2_C_BIND: CInt = 11.toCInt()

public val USER_POSIX2_C_DEV: CInt = 12.toCInt()

public val USER_POSIX2_CHAR_TERM: CInt = 13.toCInt()

public val USER_POSIX2_FORT_DEV: CInt = 14.toCInt()

public val USER_POSIX2_FORT_RUN: CInt = 15.toCInt()

public val USER_POSIX2_LOCALEDEF: CInt = 16.toCInt()

public val USER_POSIX2_SW_DEV: CInt = 17.toCInt()

public val USER_POSIX2_UPE: CInt = 18.toCInt()

public val USER_STREAM_MAX: CInt = 19.toCInt()

public val USER_TZNAME_MAX: CInt = 20.toCInt()

public val USER_MAXID: CInt = 21.toCInt()

public val CTL_P1003_1B_ASYNCHRONOUS_IO: CInt = 1.toCInt()

public val CTL_P1003_1B_MAPPED_FILES: CInt = 2.toCInt()

public val CTL_P1003_1B_MEMLOCK: CInt = 3.toCInt()

public val CTL_P1003_1B_MEMLOCK_RANGE: CInt = 4.toCInt()

public val CTL_P1003_1B_MEMORY_PROTECTION: CInt = 5.toCInt()

public val CTL_P1003_1B_MESSAGE_PASSING: CInt = 6.toCInt()

public val CTL_P1003_1B_PRIORITIZED_IO: CInt = 7.toCInt()

public val CTL_P1003_1B_PRIORITY_SCHEDULING: CInt = 8.toCInt()

public val CTL_P1003_1B_REALTIME_SIGNALS: CInt = 9.toCInt()

public val CTL_P1003_1B_SEMAPHORES: CInt = 10.toCInt()

public val CTL_P1003_1B_FSYNC: CInt = 11.toCInt()

public val CTL_P1003_1B_SHARED_MEMORY_OBJECTS: CInt = 12.toCInt()

public val CTL_P1003_1B_SYNCHRONIZED_IO: CInt = 13.toCInt()

public val CTL_P1003_1B_TIMERS: CInt = 14.toCInt()

public val CTL_P1003_1B_AIO_LISTIO_MAX: CInt = 15.toCInt()

public val CTL_P1003_1B_AIO_MAX: CInt = 16.toCInt()

public val CTL_P1003_1B_AIO_PRIO_DELTA_MAX: CInt = 17.toCInt()

public val CTL_P1003_1B_DELAYTIMER_MAX: CInt = 18.toCInt()

public val CTL_P1003_1B_UNUSED1: CInt = 19.toCInt()

public val CTL_P1003_1B_PAGESIZE: CInt = 20.toCInt()

public val CTL_P1003_1B_RTSIG_MAX: CInt = 21.toCInt()

public val CTL_P1003_1B_SEM_NSEMS_MAX: CInt = 22.toCInt()

public val CTL_P1003_1B_SEM_VALUE_MAX: CInt = 23.toCInt()

public val CTL_P1003_1B_SIGQUEUE_MAX: CInt = 24.toCInt()

public val CTL_P1003_1B_TIMER_MAX: CInt = 25.toCInt()

public val CTL_P1003_1B_MAXID: CInt = 26.toCInt()

public val CPUCTL_RSMSR: CInt = 0xc0106301L.toCInt()

public val CPUCTL_WRMSR: CInt = 0xc0106302L.toCInt()

public val CPUCTL_CPUID: CInt = 0xc0106303L.toCInt()

public val CPUCTL_UPDATE: CInt = 0xc0106304L.toCInt()

public val CPUCTL_MSRSBIT: CInt = 0xc0106305L.toCInt()

public val CPUCTL_MSRCBIT: CInt = 0xc0106306L.toCInt()

public val CPUCTL_CPUID_COUNT: CInt = 0xc0106307L.toCInt()

public val EVFILT_READ: Short = (-1).toShort()

public val EVFILT_WRITE: Short = (-2).toShort()

public val EVFILT_AIO: Short = (-3).toShort()

public val EVFILT_VNODE: Short = (-4).toShort()

public val EVFILT_PROC: Short = (-5).toShort()

public val EVFILT_SIGNAL: Short = (-6).toShort()

public val EVFILT_TIMER: Short = (-7).toShort()

public val EVFILT_EXCEPT: Short = (-8).toShort()

public val EVFILT_USER: Short = (-9).toShort()

public val EVFILT_FS: Short = (-10).toShort()

public val EV_ADD: UShort = 0x1u.toUShort()

public val EV_DELETE: UShort = 0x2u.toUShort()

public val EV_ENABLE: UShort = 0x4u.toUShort()

public val EV_DISABLE: UShort = 0x8u.toUShort()

public val EV_ONESHOT: UShort = 0x10u.toUShort()

public val EV_CLEAR: UShort = 0x20u.toUShort()

public val EV_RECEIPT: UShort = 0x40u.toUShort()

public val EV_DISPATCH: UShort = 0x80u.toUShort()

public val EV_NODATA: UShort = 0x1000u.toUShort()

public val EV_FLAG1: UShort = 0x2000u.toUShort()

public val EV_ERROR: UShort = 0x4000u.toUShort()

public val EV_EOF: UShort = 0x8000u.toUShort()

public val EV_HUP: UShort = 0x8000u.toUShort()

public val EV_SYSFLAGS: UShort = 0xf000u.toUShort()

public val FIODNAME: CUlong = 0x80106678u.toCUlong()

public val NOTE_TRIGGER: UInt = 0x01000000u

public val NOTE_FFNOP: UInt = 0x00000000u

public val NOTE_FFAND: UInt = 0x40000000u

public val NOTE_FFOR: UInt = 0x80000000u

public val NOTE_FFCOPY: UInt = 0xc0000000u

public val NOTE_FFCTRLMASK: UInt = 0xc0000000u

public val NOTE_FFLAGSMASK: UInt = 0x00ffffffu

public val NOTE_LOWAT: UInt = 0x00000001u

public val NOTE_OOB: UInt = 0x00000002u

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

public val SO_SNDSPACE: CInt = 0x100a.toCInt()

public val SO_CPUHINT: CInt = 0x1030.toCInt()

public val SO_PASSCRED: CInt = 0x4000.toCInt()

public val PT_FIRSTMACH: CInt = 32.toCInt()

public val PROC_REAP_ACQUIRE: CInt = 0x0001.toCInt()

public val PROC_REAP_RELEASE: CInt = 0x0002.toCInt()

public val PROC_REAP_STATUS: CInt = 0x0003.toCInt()

public val PROC_PDEATHSIG_CTL: CInt = 0x0004.toCInt()

public val PROC_PDEATHSIG_STATUS: CInt = 0x0005.toCInt()

// https://github.com/DragonFlyBSD/DragonFlyBSD/blob/HEAD/sys/net/if.h#L101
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
public val IFF_SMART: CInt = 0x20.toCInt()

// interface manages own routes
public val IFF_RUNNING: CInt = 0x40.toCInt()

// resources allocated
public val IFF_NOARP: CInt = 0x80.toCInt()

// no address resolution protocol
public val IFF_PROMISC: CInt = 0x100.toCInt()

// receive all packets
public val IFF_ALLMULTI: CInt = 0x200.toCInt()

// receive all multicast packets
public val IFF_OACTIVE_COMPAT: CInt = 0x400.toCInt()

// was transmission in progress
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

// supports multicast
// was interface is in polling mode
public val IFF_POLLING_COMPAT: CInt = 0x10000.toCInt()

public val IFF_PPROMISC: CInt = 0x20000.toCInt()

// user-requested promisc mode
public val IFF_MONITOR: CInt = 0x40000.toCInt()

// user-requested monitor mode
public val IFF_STATICARP: CInt = 0x80000.toCInt()

// static ARP
public val IFF_NPOLLING: CInt = 0x100000.toCInt()

// interface is in polling mode
public val IFF_IDIRECT: CInt = 0x200000.toCInt()

// direct input
//
// sys/netinet/in.h
// Protocols (RFC 1700)
// NOTE: These are in addition to the constants defined in src/unix/mod.rs
// IPPROTO_IP defined in src/unix/mod.rs

/**
 * IP6 hop-by-hop options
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
 * Stream protocol II.
 */
public val IPPROTO_ST: CInt = 7.toCInt()

/**
 * exterior gateway protocol
 */
public val IPPROTO_EGP: CInt = 8.toCInt()

/**
 * private interior gateway
 */
public val IPPROTO_PIGP: CInt = 9.toCInt()

/**
 * BBN RCC Monitoring
 */
public val IPPROTO_RCCMON: CInt = 10.toCInt()

/**
 * network voice protocol
 */
public val IPPROTO_NVPII: CInt = 11.toCInt()

/**
 * pup
 */
public val IPPROTO_PUP: CInt = 12.toCInt()

/**
 * Argus
 */
public val IPPROTO_ARGUS: CInt = 13.toCInt()

/**
 * EMCON
 */
public val IPPROTO_EMCON: CInt = 14.toCInt()

/**
 * Cross Net Debugger
 */
public val IPPROTO_XNET: CInt = 15.toCInt()

/**
 * Chaos
 */
public val IPPROTO_CHAOS: CInt = 16.toCInt()

// IPPROTO_UDP defined in src/unix/mod.rs

/**
 * Multiplexing
 */
public val IPPROTO_MUX: CInt = 18.toCInt()

/**
 * DCN Measurement Subsystems
 */
public val IPPROTO_MEAS: CInt = 19.toCInt()

/**
 * Host Monitoring
 */
public val IPPROTO_HMP: CInt = 20.toCInt()

/**
 * Packet Radio Measurement
 */
public val IPPROTO_PRM: CInt = 21.toCInt()

/**
 * xns idp
 */
public val IPPROTO_IDP: CInt = 22.toCInt()

/**
 * Trunk-1
 */
public val IPPROTO_TRUNK1: CInt = 23.toCInt()

/**
 * Trunk-2
 */
public val IPPROTO_TRUNK2: CInt = 24.toCInt()

/**
 * Leaf-1
 */
public val IPPROTO_LEAF1: CInt = 25.toCInt()

/**
 * Leaf-2
 */
public val IPPROTO_LEAF2: CInt = 26.toCInt()

/**
 * Reliable Data
 */
public val IPPROTO_RDP: CInt = 27.toCInt()

/**
 * Reliable Transaction
 */
public val IPPROTO_IRTP: CInt = 28.toCInt()

/**
 * tp-4 w/ class negotiation
 */
public val IPPROTO_TP: CInt = 29.toCInt()

/**
 * Bulk Data Transfer
 */
public val IPPROTO_BLT: CInt = 30.toCInt()

/**
 * Network Services
 */
public val IPPROTO_NSP: CInt = 31.toCInt()

/**
 * Merit Internodal
 */
public val IPPROTO_INP: CInt = 32.toCInt()

/**
 * Sequential Exchange
 */
public val IPPROTO_SEP: CInt = 33.toCInt()

/**
 * Third Party Connect
 */
public val IPPROTO_3PC: CInt = 34.toCInt()

/**
 * InterDomain Policy Routing
 */
public val IPPROTO_IDPR: CInt = 35.toCInt()

/**
 * XTP
 */
public val IPPROTO_XTP: CInt = 36.toCInt()

/**
 * Datagram Delivery
 */
public val IPPROTO_DDP: CInt = 37.toCInt()

/**
 * Control Message Transport
 */
public val IPPROTO_CMTP: CInt = 38.toCInt()

/**
 * TP++ Transport
 */
public val IPPROTO_TPXX: CInt = 39.toCInt()

/**
 * IL transport protocol
 */
public val IPPROTO_IL: CInt = 40.toCInt()

// IPPROTO_IPV6 defined in src/unix/mod.rs

/**
 * Source Demand Routing
 */
public val IPPROTO_SDRP: CInt = 42.toCInt()

/**
 * IP6 routing header
 */
public val IPPROTO_ROUTING: CInt = 43.toCInt()

/**
 * IP6 fragmentation header
 */
public val IPPROTO_FRAGMENT: CInt = 44.toCInt()

/**
 * InterDomain Routing
 */
public val IPPROTO_IDRP: CInt = 45.toCInt()

/**
 * resource reservation
 */
public val IPPROTO_RSVP: CInt = 46.toCInt()

/**
 * General Routing Encap.
 */
public val IPPROTO_GRE: CInt = 47.toCInt()

/**
 * Mobile Host Routing
 */
public val IPPROTO_MHRP: CInt = 48.toCInt()

/**
 * BHA
 */
public val IPPROTO_BHA: CInt = 49.toCInt()

/**
 * IP6 Encap Sec. Payload
 */
public val IPPROTO_ESP: CInt = 50.toCInt()

/**
 * IP6 Auth Header
 */
public val IPPROTO_AH: CInt = 51.toCInt()

/**
 * Integ. Net Layer Security
 */
public val IPPROTO_INLSP: CInt = 52.toCInt()

/**
 * IP with encryption
 */
public val IPPROTO_SWIPE: CInt = 53.toCInt()

/**
 * Next Hop Resolution
 */
public val IPPROTO_NHRP: CInt = 54.toCInt()

/**
 * IP Mobility
 */
public val IPPROTO_MOBILE: CInt = 55.toCInt()

/**
 * Transport Layer Security
 */
public val IPPROTO_TLSP: CInt = 56.toCInt()

/**
 * SKIP
 */
public val IPPROTO_SKIP: CInt = 57.toCInt()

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
 * any host internal protocol
 */
public val IPPROTO_AHIP: CInt = 61.toCInt()

/**
 * CFTP
 */
public val IPPROTO_CFTP: CInt = 62.toCInt()

/**
 * "hello" routing protocol
 */
public val IPPROTO_HELLO: CInt = 63.toCInt()

/**
 * SATNET/Backroom EXPAK
 */
public val IPPROTO_SATEXPAK: CInt = 64.toCInt()

/**
 * Kryptolan
 */
public val IPPROTO_KRYPTOLAN: CInt = 65.toCInt()

/**
 * Remote Virtual Disk
 */
public val IPPROTO_RVD: CInt = 66.toCInt()

/**
 * Pluribus Packet Core
 */
public val IPPROTO_IPPC: CInt = 67.toCInt()

/**
 * Any distributed FS
 */
public val IPPROTO_ADFS: CInt = 68.toCInt()

/**
 * Satnet Monitoring
 */
public val IPPROTO_SATMON: CInt = 69.toCInt()

/**
 * VISA Protocol
 */
public val IPPROTO_VISA: CInt = 70.toCInt()

/**
 * Packet Core Utility
 */
public val IPPROTO_IPCV: CInt = 71.toCInt()

/**
 * Comp. Prot. Net. Executive
 */
public val IPPROTO_CPNX: CInt = 72.toCInt()

/**
 * Comp. Prot. HeartBeat
 */
public val IPPROTO_CPHB: CInt = 73.toCInt()

/**
 * Wang Span Network
 */
public val IPPROTO_WSN: CInt = 74.toCInt()

/**
 * Packet Video Protocol
 */
public val IPPROTO_PVP: CInt = 75.toCInt()

/**
 * BackRoom SATNET Monitoring
 */
public val IPPROTO_BRSATMON: CInt = 76.toCInt()

/**
 * Sun net disk proto (temp.)
 */
public val IPPROTO_ND: CInt = 77.toCInt()

/**
 * WIDEBAND Monitoring
 */
public val IPPROTO_WBMON: CInt = 78.toCInt()

/**
 * WIDEBAND EXPAK
 */
public val IPPROTO_WBEXPAK: CInt = 79.toCInt()

/**
 * ISO cnlp
 */
public val IPPROTO_EON: CInt = 80.toCInt()

/**
 * VMTP
 */
public val IPPROTO_VMTP: CInt = 81.toCInt()

/**
 * Secure VMTP
 */
public val IPPROTO_SVMTP: CInt = 82.toCInt()

/**
 * Banyon VINES
 */
public val IPPROTO_VINES: CInt = 83.toCInt()

/**
 * TTP
 */
public val IPPROTO_TTP: CInt = 84.toCInt()

/**
 * NSFNET-IGP
 */
public val IPPROTO_IGP: CInt = 85.toCInt()

/**
 * dissimilar gateway prot.
 */
public val IPPROTO_DGP: CInt = 86.toCInt()

/**
 * TCF
 */
public val IPPROTO_TCF: CInt = 87.toCInt()

/**
 * Cisco/GXS IGRP
 */
public val IPPROTO_IGRP: CInt = 88.toCInt()

/**
 * OSPFIGP
 */
public val IPPROTO_OSPFIGP: CInt = 89.toCInt()

/**
 * Strite RPC protocol
 */
public val IPPROTO_SRPC: CInt = 90.toCInt()

/**
 * Locus Address Resoloution
 */
public val IPPROTO_LARP: CInt = 91.toCInt()

/**
 * Multicast Transport
 */
public val IPPROTO_MTP: CInt = 92.toCInt()

/**
 * AX.25 Frames
 */
public val IPPROTO_AX25: CInt = 93.toCInt()

/**
 * IP encapsulated in IP
 */
public val IPPROTO_IPEIP: CInt = 94.toCInt()

/**
 * Mobile Int.ing control
 */
public val IPPROTO_MICP: CInt = 95.toCInt()

/**
 * Semaphore Comm. security
 */
public val IPPROTO_SCCSP: CInt = 96.toCInt()

/**
 * Ethernet IP encapsulation
 */
public val IPPROTO_ETHERIP: CInt = 97.toCInt()

/**
 * encapsulation header
 */
public val IPPROTO_ENCAP: CInt = 98.toCInt()

/**
 * any private encr. scheme
 */
public val IPPROTO_APES: CInt = 99.toCInt()

/**
 * GMTP
 */
public val IPPROTO_GMTP: CInt = 100.toCInt()

/**
 * payload compression (IPComp)
 */
public val IPPROTO_IPCOMP: CInt = 108.toCInt()

// 101-254: Partly Unassigned

/**
 * Protocol Independent Mcast
 */
public val IPPROTO_PIM: CInt = 103.toCInt()

/**
 * CARP
 */
public val IPPROTO_CARP: CInt = 112.toCInt()

/**
 * PGM
 */
public val IPPROTO_PGM: CInt = 113.toCInt()

/**
 * PFSYNC
 */
public val IPPROTO_PFSYNC: CInt = 240.toCInt()

// 255: Reserved
// BSD Private, local use, namespace incursion, no longer used

/**
 * divert pseudo-protocol
 */
public val IPPROTO_DIVERT: CInt = 254.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

/**
 * last return value of *_input(), meaning "all job for this pkt is done".
 */
public val IPPROTO_DONE: CInt = 257.toCInt()

/**
 * Used by RSS: the layer3 protocol is unknown
 */
public val IPPROTO_UNKNOWN: CInt = 258.toCInt()

// sys/netinet/tcp.h
public val TCP_SIGNATURE_ENABLE: CInt = 16.toCInt()

public val TCP_KEEPINIT: CInt = 32.toCInt()

public val TCP_FASTKEEP: CInt = 128.toCInt()

public val AF_BLUETOOTH: CInt = 33.toCInt()

public val AF_MPLS: CInt = 34.toCInt()

public val AF_IEEE80211: CInt = 35.toCInt()

public val PF_BLUETOOTH: CInt = AF_BLUETOOTH

public val NET_RT_DUMP: CInt = 1.toCInt()

public val NET_RT_FLAGS: CInt = 2.toCInt()

public val NET_RT_IFLIST: CInt = 3.toCInt()

public val NET_RT_MAXID: CInt = 4.toCInt()

public val SOMAXOPT_SIZE: CInt = 65536.toCInt()

public val MSG_UNUSED09: CInt = 0x00000200.toCInt()

public val MSG_NOSIGNAL: CInt = 0x00000400.toCInt()

public val MSG_SYNC: CInt = 0x00000800.toCInt()

public val MSG_CMSG_CLOEXEC: CInt = 0x00001000.toCInt()

public val MSG_FBLOCKING: CInt = 0x00010000.toCInt()

public val MSG_FNONBLOCKING: CInt = 0x00020000.toCInt()

public val MSG_FMASK: CInt = 0xFFFF0000L.toCInt()

// sys/mount.h
public val MNT_NODEV: CInt = 0x00000010.toCInt()

public val MNT_AUTOMOUNTED: CInt = 0x00000020.toCInt()

public val MNT_TRIM: CInt = 0x01000000.toCInt()

public val MNT_LOCAL: CInt = 0x00001000.toCInt()

public val MNT_QUOTA: CInt = 0x00002000.toCInt()

public val MNT_ROOTFS: CInt = 0x00004000.toCInt()

public val MNT_USER: CInt = 0x00008000.toCInt()

public val MNT_IGNORE: CInt = 0x00800000.toCInt()

// utmpx entry types
public val EMPTY: CShort = 0.toCShort()

public val RUN_LVL: CShort = 1.toCShort()

public val BOOT_TIME: CShort = 2.toCShort()

public val OLD_TIME: CShort = 3.toCShort()

public val NEW_TIME: CShort = 4.toCShort()

public val INIT_PROCESS: CShort = 5.toCShort()

public val LOGIN_PROCESS: CShort = 6.toCShort()

public val USER_PROCESS: CShort = 7.toCShort()

public val DEAD_PROCESS: CShort = 8.toCShort()

public val ACCOUNTING: CShort = 9.toCShort()

public val SIGNATURE: CShort = 10.toCShort()

public val DOWNTIME: CShort = 11.toCShort()

// utmpx database types
public val UTX_DB_UTMPX: CUint = 0u.toCUint()

public val UTX_DB_WTMPX: CUint = 1u.toCUint()

public val UTX_DB_LASTLOG: CUint = 2u.toCUint()

public val UTX_LINESIZE: Usize = 32u.toUsize()

public val UTX_USERSIZE: Usize = 32u.toUsize()

public val UTX_IDSIZE: Usize = 4u.toUsize()

public val UTX_HOSTSIZE: Usize = 256u.toUsize()

public val LC_COLLATE_MASK: CInt = 1.toCInt() shl 0

public val LC_CTYPE_MASK: CInt = 1.toCInt() shl 1

public val LC_MONETARY_MASK: CInt = 1.toCInt() shl 2

public val LC_NUMERIC_MASK: CInt = 1.toCInt() shl 3

public val LC_TIME_MASK: CInt = 1.toCInt() shl 4

public val LC_MESSAGES_MASK: CInt = 1.toCInt() shl 5

public val LC_ALL_MASK: CInt = LC_COLLATE_MASK or LC_CTYPE_MASK or LC_MESSAGES_MASK or LC_MONETARY_MASK or LC_NUMERIC_MASK or LC_TIME_MASK

public val TIOCSIG: CUlong = 0x2000745fu.toCUlong()

public val BTUARTDISC: CInt = 0x7.toCInt()

public val TIOCDCDTIMESTAMP: CUlong = 0x40107458u.toCUlong()

public val TIOCISPTMASTER: CUlong = 0x20007455u.toCUlong()

public val TIOCMODG: CUlong = 0x40047403u.toCUlong()

public val TIOCMODS: CUlong = 0x80047404u.toCUlong()

public val TIOCREMOTE: CUlong = 0x80047469u.toCUlong()

public val TIOCTIMESTAMP: CUlong = 0x40107459u.toCUlong()

// Constants used by "at" family of system calls.
public val AT_FDCWD: CInt = 0xFFFAFDCDL.toCInt()

// invalid file descriptor
public val AT_SYMLINK_NOFOLLOW: CInt = 1.toCInt()

public val AT_REMOVEDIR: CInt = 2.toCInt()

public val AT_EACCESS: CInt = 4.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 8.toCInt()

public val VCHECKPT: Usize = 19u.toUsize()

public val PC_2_SYMLINKS: CInt = 22.toCInt()

public val PC_TIMESTAMP_RESOLUTION: CInt = 23.toCInt()

public val CS_PATH: CInt = 1.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 122.toCInt()

public val SC_V7_ILP32_OFFBIG: CInt = 123.toCInt()

public val SC_V7_LP64_OFF64: CInt = 124.toCInt()

public val SC_V7_LPBIG_OFFBIG: CInt = 125.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 126.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 127.toCInt()

public val WCONTINUED: CInt = 0x4.toCInt()

public val WSTOPPED: CInt = 0x2.toCInt()

public val WNOWAIT: CInt = 0x8.toCInt()

public val WEXITED: CInt = 0x10.toCInt()

public val WTRAPPED: CInt = 0x20.toCInt()

// Similar to FreeBSD, only the standardized ones are exposed.
// There are more.
public val P_PID: IdtypeT = 0u.toCUint()

public val P_PGID: IdtypeT = 2u.toCUint()

public val P_ALL: IdtypeT = 7u.toCUint()

// Values for struct rtprio (type_ field)
public val RTP_PRIO_REALTIME: CUshort = 0u.toCUshort()

public val RTP_PRIO_NORMAL: CUshort = 1u.toCUshort()

public val RTP_PRIO_IDLE: CUshort = 2u.toCUshort()

public val RTP_PRIO_THREAD: CUshort = 3u.toCUshort()

// Flags for chflags(2)
public val UF_NOHISTORY: CUlong = 0x00000040u.toCUlong()

public val UF_CACHE: CUlong = 0x00000080u.toCUlong()

public val UF_XLINK: CUlong = 0x00000100u.toCUlong()

public val SF_NOHISTORY: CUlong = 0x00400000u.toCUlong()

public val SF_CACHE: CUlong = 0x00800000u.toCUlong()

public val SF_XLINK: CUlong = 0x01000000u.toCUlong()

// timespec constants
public val UTIME_OMIT: CLong = -2.toCLong()

public val UTIME_NOW: CLong = -1.toCLong()

public val MINCORE_SUPER: CInt = 0x20.toCInt()

// kinfoProc constants
public val MAXCOMLEN: Usize = 16u.toUsize()

public val MAXLOGNAME: Usize = 33u.toUsize()

public val NGROUPS: Usize = 16u.toUsize()

public val RB_PAUSE: CInt = 0x40000.toCInt()

public val RB_VIDEO: CInt = 0x20000000.toCInt()

// net/route.h
public val RTF_CLONING: CInt = 0x100.toCInt()

public val RTF_PRCLONING: CInt = 0x10000.toCInt()

public val RTF_WASCLONED: CInt = 0x20000.toCInt()

public val RTF_MPLSOPS: CInt = 0x1000000.toCInt()

public val RTM_VERSION: CInt = 7.toCInt()

public val RTAX_MPLS1: CInt = 8.toCInt()

public val RTAX_MPLS2: CInt = 9.toCInt()

public val RTAX_MPLS3: CInt = 10.toCInt()

public val RTAX_MAX: CInt = 11.toCInt()

public val CPU_SETSIZE: SizeT = sizeOf<CpumaskT>(typeLayoutT = CpumaskT.typeLayout()) * 8u
