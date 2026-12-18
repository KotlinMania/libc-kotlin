@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.hurd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.hurd.b64.IntFast16T
import io.github.kotlinmania.libc.unix.hurd.b64.IntFast32T
import io.github.kotlinmania.libc.unix.hurd.b64.UintFast16T
import io.github.kotlinmania.libc.unix.hurd.b64.UintFast32T
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCSchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// const
// aio.h
public val AIO_CANCELED: CInt = 0.toCInt()

public val AIO_NOTCANCELED: CInt = 1.toCInt()

public val AIO_ALLDONE: CInt = 2.toCInt()

public val LIO_READ: CInt = 0.toCInt()

public val LIO_WRITE: CInt = 1.toCInt()

public val LIO_NOP: CInt = 2.toCInt()

public val LIO_WAIT: CInt = 0.toCInt()

public val LIO_NOWAIT: CInt = 1.toCInt()

// glob.h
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

public val GLOB_PERIOD: CInt = 1.toCInt() shl 7

public val GLOB_ALTDIRFUNC: CInt = 1.toCInt() shl 9

public val GLOB_BRACE: CInt = 1.toCInt() shl 10

public val GLOB_NOMAGIC: CInt = 1.toCInt() shl 11

public val GLOB_TILDE: CInt = 1.toCInt() shl 12

public val GLOB_ONLYDIR: CInt = 1.toCInt() shl 13

public val GLOB_TILDE_CHECK: CInt = 1.toCInt() shl 14

// ipc.h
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

// shm.h
public val SHM_R: CInt = 256.toCInt()

public val SHM_W: CInt = 128.toCInt()

public val SHM_RDONLY: CInt = 4096.toCInt()

public val SHM_RND: CInt = 8192.toCInt()

public val SHM_REMAP: CInt = 16384.toCInt()

public val SHM_LOCK: CInt = 11.toCInt()

public val SHM_UNLOCK: CInt = 12.toCInt()

// unistd.h
public val FD_SETSIZE1: Usize = 256u.toUsize()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val F_OK: CInt = 0.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val SEEK_DATA: CInt = 3.toCInt()

public val SEEK_HOLE: CInt = 4.toCInt()

public val L_SET: CInt = 0.toCInt()

public val L_INCR: CInt = 1.toCInt()

public val L_XTND: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val F_LOCK: CInt = 1.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val CLOSE_RANGE_CLOEXEC: CInt = 4.toCInt()

// stdio.h
public val EOF: CInt by lazy {
    -1.toCInt()
}

// stdlib.h
public val WNOHANG: CInt = 1.toCInt()

public val WUNTRACED: CInt = 2.toCInt()

public val WSTOPPED: CInt = 2.toCInt()

public val WCONTINUED: CInt = 4.toCInt()

public val WNOWAIT: CInt = 8.toCInt()

public val WEXITED: CInt = 16.toCInt()

public val W_CONTINUED: CInt = 65535.toCInt()

public val WCOREFLAG1: CInt = 128.toCInt()

public val RAND_MAX: CInt = 2147483647.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val LITTLE_ENDIAN1: Usize = 1234u.toUsize()

public val BIG_ENDIAN1: Usize = 4321u.toUsize()

public val PDP_ENDIAN1: Usize = 3412u.toUsize()

public val BYTE_ORDER1: Usize = 1234u.toUsize()

public val FLOAT_WORD_ORDER: Usize = 1234u.toUsize()

public val LITTLE_ENDIAN: Usize = 1234u.toUsize()

public val BIG_ENDIAN: Usize = 4321u.toUsize()

public val PDP_ENDIAN: Usize = 3412u.toUsize()

public val BYTE_ORDER: Usize = 1234u.toUsize()

// sys/select.h
public val FD_SETSIZE: Usize = 256u.toUsize()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_ATTR_T: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 28u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 24u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 16u.toUsize()

public val SIZEOF_PTHREAD_COND_T: Usize = 20u.toUsize()

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_ONCE_T: Usize = 8u.toUsize()

public val PTHREAD_SPIN_LOCK_INITIALIZER: CInt = 0.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

// sys/resource.h
public val RLIM_INFINITY: RlimT = 2147483647u.toCUlong()

public val RLIM64_INFINITY: Rlim64T = 9223372036854775807uL.toCUlong()

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY

public val PRIO_MIN: CInt = -20.toCInt()

public val PRIO_MAX: CInt = 20.toCInt()

// pwd.h
public val NSS_BUFLEN_PASSWD: Usize = 1024u.toUsize()

// sys/socket.h
public val SOCK_TYPE_MASK: Usize = 15u.toUsize()

public val PF_UNSPEC: CInt = 0.toCInt()

public val PF_LOCAL: CInt = 1.toCInt()

public val PF_UNIX: CInt = 1.toCInt()

public val PF_FILE: CInt = 1.toCInt()

public val PF_INET: CInt = 2.toCInt()

public val PF_IMPLINK: CInt = 3.toCInt()

public val PF_PUP: CInt = 4.toCInt()

public val PF_CHAOS: CInt = 5.toCInt()

public val PF_NS: CInt = 6.toCInt()

public val PF_ISO: CInt = 7.toCInt()

public val PF_OSI: CInt = 7.toCInt()

public val PF_ECMA: CInt = 8.toCInt()

public val PF_DATAKIT: CInt = 9.toCInt()

public val PF_CCITT: CInt = 10.toCInt()

public val PF_SNA: CInt = 11.toCInt()

public val PF_DE_CNET: CInt = 12.toCInt()

public val PF_DLI: CInt = 13.toCInt()

public val PF_LAT: CInt = 14.toCInt()

public val PF_HYLINK: CInt = 15.toCInt()

public val PF_APPLETALK: CInt = 16.toCInt()

public val PF_ROUTE: CInt = 17.toCInt()

public val PF_XTP: CInt = 19.toCInt()

public val PF_COIP: CInt = 20.toCInt()

public val PF_CNT: CInt = 21.toCInt()

public val PF_RTIP: CInt = 22.toCInt()

public val PF_IPX: CInt = 23.toCInt()

public val PF_SIP: CInt = 24.toCInt()

public val PF_PIP: CInt = 25.toCInt()

public val PF_INET6: CInt = 26.toCInt()

public val PF_MAX: CInt = 27.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

public val AF_UNIX: CInt = 1.toCInt()

public val AF_FILE: CInt = 1.toCInt()

public val AF_INET: CInt = 2.toCInt()

public val AF_IMPLINK: CInt = 3.toCInt()

public val AF_PUP: CInt = 4.toCInt()

public val AF_CHAOS: CInt = 5.toCInt()

public val AF_NS: CInt = 6.toCInt()

public val AF_ISO: CInt = 7.toCInt()

public val AF_OSI: CInt = 7.toCInt()

public val AF_ECMA: CInt = 8.toCInt()

public val AF_DATAKIT: CInt = 9.toCInt()

public val AF_CCITT: CInt = 10.toCInt()

public val AF_SNA: CInt = 11.toCInt()

public val AF_DE_CNET: CInt = 12.toCInt()

public val AF_DLI: CInt = 13.toCInt()

public val AF_LAT: CInt = 14.toCInt()

public val AF_HYLINK: CInt = 15.toCInt()

public val AF_APPLETALK: CInt = 16.toCInt()

public val AF_ROUTE: CInt = 17.toCInt()

public val PSEUDO_AF_XTP: CInt = 19.toCInt()

public val AF_COIP: CInt = 20.toCInt()

public val AF_CNT: CInt = 21.toCInt()

public val PSEUDO_AF_RTIP: CInt = 22.toCInt()

public val AF_IPX: CInt = 23.toCInt()

public val AF_SIP: CInt = 24.toCInt()

public val PSEUDO_AF_PIP: CInt = 25.toCInt()

public val AF_INET6: CInt = 26.toCInt()

public val AF_MAX: CInt = 27.toCInt()

public val SOMAXCONN: CInt = 4096.toCInt()

public val SS_SIZE: Usize = 128u.toUsize()

public val CMGROUP_MAX: Usize = 16u.toUsize()

public val SOL_SOCKET: CInt = 65535.toCInt()

// sys/time.h
public val ITIMER_REAL: CInt = 0.toCInt()

public val ITIMER_VIRTUAL: CInt = 1.toCInt()

public val ITIMER_PROF: CInt = 2.toCInt()

// netinet/in.h
public val SOL_IP: CInt = 0.toCInt()

public val SOL_TCP: CInt = 6.toCInt()

public val SOL_UDP: CInt = 17.toCInt()

public val SOL_IPV6: CInt = 41.toCInt()

public val SOL_ICMPV6: CInt = 58.toCInt()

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

public val IPV6_ADDRFORM: CInt = 1.toCInt()

public val IPV6_2292PKTINFO: CInt = 2.toCInt()

public val IPV6_2292HOPOPTS: CInt = 3.toCInt()

public val IPV6_2292DSTOPTS: CInt = 4.toCInt()

public val IPV6_2292RTHDR: CInt = 5.toCInt()

public val IPV6_2292PKTOPTIONS: CInt = 6.toCInt()

public val IPV6_CHECKSUM: CInt = 7.toCInt()

public val IPV6_2292HOPLIMIT: CInt = 8.toCInt()

public val IPV6_RXINFO: CInt = 2.toCInt()

public val IPV6_TXINFO: CInt = 2.toCInt()

public val SCM_SRCINFO: CInt = 2.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 16.toCInt()

public val IPV6_MULTICAST_IF: CInt = 17.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 18.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 19.toCInt()

public val IPV6_JOIN_GROUP: CInt = 20.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 21.toCInt()

public val IPV6_ROUTER_ALERT: CInt = 22.toCInt()

public val IPV6_MTU_DISCOVER: CInt = 23.toCInt()

public val IPV6_MTU: CInt = 24.toCInt()

public val IPV6_RECVERR: CInt = 25.toCInt()

public val IPV6_V6ONLY: CInt = 26.toCInt()

public val IPV6_JOIN_ANYCAST: CInt = 27.toCInt()

public val IPV6_LEAVE_ANYCAST: CInt = 28.toCInt()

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

public val IPV6_ADDR_PREFERENCES: CInt = 72.toCInt()

public val IPV6_MINHOPCOUNT: CInt = 73.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 20.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 21.toCInt()

public val IPV6_RXHOPOPTS: CInt = 3.toCInt()

public val IPV6_RXDSTOPTS: CInt = 4.toCInt()

public val IPV6_RTHDR_LOOSE: CInt = 0.toCInt()

public val IPV6_RTHDR_STRICT: CInt = 1.toCInt()

public val IPV6_RTHDR_TYPE_0: CInt = 0.toCInt()

public val IN_CLASSA_NET: kotlin.UInt = 4278190080u

public val IN_CLASSA_NSHIFT: Usize = 24u.toUsize()

public val IN_CLASSA_HOST: kotlin.UInt = 16777215u

public val IN_CLASSA_MAX: kotlin.UInt = 128u

public val IN_CLASSB_NET: kotlin.UInt = 4294901760u

public val IN_CLASSB_NSHIFT: Usize = 16u.toUsize()

public val IN_CLASSB_HOST: kotlin.UInt = 65535u

public val IN_CLASSB_MAX: kotlin.UInt = 65536u

public val IN_CLASSC_NET: kotlin.UInt = 4294967040u

public val IN_CLASSC_NSHIFT: Usize = 8u.toUsize()

public val IN_CLASSC_HOST: kotlin.UInt = 255u

public val IN_LOOPBACKNET: kotlin.UInt = 127u

public val INET_ADDRSTRLEN: Usize = 16u.toUsize()

public val INET6_ADDRSTRLEN: Usize = 46u.toUsize()

// netinet/ip.h
public val IPTOS_TOS_MASK: UByte = 0x1Eu.toUByte()

public val IPTOS_PREC_MASK: UByte = 0xE0u.toUByte()

public val IPTOS_ECN_NOT_ECT: UByte = 0x00u.toUByte()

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

// net/ifArp.h
public val ARPOP_REQUEST: kotlin.UShort = 1u.toUShort()

public val ARPOP_REPLY: kotlin.UShort = 2u.toUShort()

public val ARPOP_RREQUEST: kotlin.UShort = 3u.toUShort()

public val ARPOP_RREPLY: kotlin.UShort = 4u.toUShort()

public val ARPOP_IN_REQUEST: kotlin.UShort = 8u.toUShort()

public val ARPOP_IN_REPLY: kotlin.UShort = 9u.toUShort()

public val ARPOP_NAK: kotlin.UShort = 10u.toUShort()

public val MAX_ADDR_LEN: Usize = 7u.toUsize()

public val ARPD_UPDATE: CUshort = 0x01u.toCUshort()

public val ARPD_LOOKUP: CUshort = 0x02u.toCUshort()

public val ARPD_FLUSH: CUshort = 0x03u.toCUshort()

public val ATF_MAGIC: CInt = 0x80.toCInt()

public val ATF_NETMASK: CInt = 0x20.toCInt()

public val ATF_DONTPUB: CInt = 0x40.toCInt()

public val ARPHRD_NETROM: kotlin.UShort = 0u.toUShort()

public val ARPHRD_ETHER: kotlin.UShort = 1u.toUShort()

public val ARPHRD_EETHER: kotlin.UShort = 2u.toUShort()

public val ARPHRD_AX25: kotlin.UShort = 3u.toUShort()

public val ARPHRD_PRONET: kotlin.UShort = 4u.toUShort()

public val ARPHRD_CHAOS: kotlin.UShort = 5u.toUShort()

public val ARPHRD_IEEE802: kotlin.UShort = 6u.toUShort()

public val ARPHRD_ARCNET: kotlin.UShort = 7u.toUShort()

public val ARPHRD_APPLETLK: kotlin.UShort = 8u.toUShort()

public val ARPHRD_DLCI: kotlin.UShort = 15u.toUShort()

public val ARPHRD_ATM: kotlin.UShort = 19u.toUShort()

public val ARPHRD_METRICOM: kotlin.UShort = 23u.toUShort()

public val ARPHRD_IEEE1394: kotlin.UShort = 24u.toUShort()

public val ARPHRD_EUI64: kotlin.UShort = 27u.toUShort()

public val ARPHRD_INFINIBAND: kotlin.UShort = 32u.toUShort()

public val ARPHRD_SLIP: kotlin.UShort = 256u.toUShort()

public val ARPHRD_CSLIP: kotlin.UShort = 257u.toUShort()

public val ARPHRD_SLIP6: kotlin.UShort = 258u.toUShort()

public val ARPHRD_CSLIP6: kotlin.UShort = 259u.toUShort()

public val ARPHRD_RSRVD: kotlin.UShort = 260u.toUShort()

public val ARPHRD_ADAPT: kotlin.UShort = 264u.toUShort()

public val ARPHRD_ROSE: kotlin.UShort = 270u.toUShort()

public val ARPHRD_X25: kotlin.UShort = 271u.toUShort()

public val ARPHRD_HWX25: kotlin.UShort = 272u.toUShort()

public val ARPHRD_CAN: kotlin.UShort = 280u.toUShort()

public val ARPHRD_PPP: kotlin.UShort = 512u.toUShort()

public val ARPHRD_CISCO: kotlin.UShort = 513u.toUShort()

public val ARPHRD_HDLC: kotlin.UShort by lazy {
    ARPHRD_CISCO
}

public val ARPHRD_LAPB: kotlin.UShort = 516u.toUShort()

public val ARPHRD_DDCMP: kotlin.UShort = 517u.toUShort()

public val ARPHRD_RAWHDLC: kotlin.UShort = 518u.toUShort()

public val ARPHRD_TUNNEL: kotlin.UShort = 768u.toUShort()

public val ARPHRD_TUNNEL6: kotlin.UShort = 769u.toUShort()

public val ARPHRD_FRAD: kotlin.UShort = 770u.toUShort()

public val ARPHRD_SKIP: kotlin.UShort = 771u.toUShort()

public val ARPHRD_LOOPBACK: kotlin.UShort = 772u.toUShort()

public val ARPHRD_LOCALTLK: kotlin.UShort = 773u.toUShort()

public val ARPHRD_FDDI: kotlin.UShort = 774u.toUShort()

public val ARPHRD_BIF: kotlin.UShort = 775u.toUShort()

public val ARPHRD_SIT: kotlin.UShort = 776u.toUShort()

public val ARPHRD_IPDDP: kotlin.UShort = 777u.toUShort()

public val ARPHRD_IPGRE: kotlin.UShort = 778u.toUShort()

public val ARPHRD_PIMREG: kotlin.UShort = 779u.toUShort()

public val ARPHRD_HIPPI: kotlin.UShort = 780u.toUShort()

public val ARPHRD_ASH: kotlin.UShort = 781u.toUShort()

public val ARPHRD_ECONET: kotlin.UShort = 782u.toUShort()

public val ARPHRD_IRDA: kotlin.UShort = 783u.toUShort()

public val ARPHRD_FCPP: kotlin.UShort = 784u.toUShort()

public val ARPHRD_FCAL: kotlin.UShort = 785u.toUShort()

public val ARPHRD_FCPL: kotlin.UShort = 786u.toUShort()

public val ARPHRD_FCFABRIC: kotlin.UShort = 787u.toUShort()

public val ARPHRD_IEEE802_TR: kotlin.UShort = 800u.toUShort()

public val ARPHRD_IEEE80211: kotlin.UShort = 801u.toUShort()

public val ARPHRD_IEEE80211_PRISM: kotlin.UShort = 802u.toUShort()

public val ARPHRD_IEEE80211_RADIOTAP: kotlin.UShort = 803u.toUShort()

public val ARPHRD_IEEE802154: kotlin.UShort = 804u.toUShort()

public val ARPHRD_VOID: kotlin.UShort = 0xFFFFu.toUShort()

public val ARPHRD_NONE: kotlin.UShort = 0xFFFEu.toUShort()

// bits/posix1Lim.h
public val POSIX_AIO_LISTIO_MAX: Usize = 2u.toUsize()

public val POSIX_AIO_MAX: Usize = 1u.toUsize()

public val POSIX_ARG_MAX: Usize = 4096u.toUsize()

public val POSIX_CHILD_MAX: Usize = 25u.toUsize()

public val POSIX_DELAYTIMER_MAX: Usize = 32u.toUsize()

public val POSIX_HOST_NAME_MAX: Usize = 255u.toUsize()

public val POSIX_LINK_MAX: Usize = 8u.toUsize()

public val POSIX_LOGIN_NAME_MAX: Usize = 9u.toUsize()

public val POSIX_MAX_CANON: Usize = 255u.toUsize()

public val POSIX_MAX_INPUT: Usize = 255u.toUsize()

public val POSIX_MQ_OPEN_MAX: Usize = 8u.toUsize()

public val POSIX_MQ_PRIO_MAX: Usize = 32u.toUsize()

public val POSIX_NAME_MAX: Usize = 14u.toUsize()

public val POSIX_NGROUPS_MAX: Usize = 8u.toUsize()

public val POSIX_OPEN_MAX: Usize = 20u.toUsize()

public val POSIX_FD_SETSIZE: Usize = 20u.toUsize()

public val POSIX_PATH_MAX: Usize = 256u.toUsize()

public val POSIX_PIPE_BUF: Usize = 512u.toUsize()

public val POSIX_RE_DUP_MAX: Usize = 255u.toUsize()

public val POSIX_RTSIG_MAX: Usize = 8u.toUsize()

public val POSIX_SEM_NSEMS_MAX: Usize = 256u.toUsize()

public val POSIX_SEM_VALUE_MAX: Usize = 32767u.toUsize()

public val POSIX_SIGQUEUE_MAX: Usize = 32u.toUsize()

public val POSIX_SSIZE_MAX: Usize = 32767u.toUsize()

public val POSIX_STREAM_MAX: Usize = 8u.toUsize()

public val POSIX_SYMLINK_MAX: Usize = 255u.toUsize()

public val POSIX_SYMLOOP_MAX: Usize = 8u.toUsize()

public val POSIX_TIMER_MAX: Usize = 32u.toUsize()

public val POSIX_TTY_NAME_MAX: Usize = 9u.toUsize()

public val POSIX_TZNAME_MAX: Usize = 6u.toUsize()

public val POSIX_QLIMIT: Usize = 1u.toUsize()

public val POSIX_HIWAT: Usize = 512u.toUsize()

public val POSIX_UIO_MAXIOV: Usize = 16u.toUsize()

public val POSIX_CLOCKRES_MIN: Usize = 20000000u.toUsize()

public val NAME_MAX: Usize = 255u.toUsize()

public val NGROUPS_MAX: Usize = 256u.toUsize()

public val POSIX_THREAD_KEYS_MAX: Usize = 128u.toUsize()

public val POSIX_THREAD_DESTRUCTOR_ITERATIONS: Usize = 4u.toUsize()

public val POSIX_THREAD_THREADS_MAX: Usize = 64u.toUsize()

public val SEM_VALUE_MAX: CInt = 2147483647.toCInt()

public val MAXNAMLEN: Usize = 255u.toUsize()

// netdb.h
public val PATH_HEQUIV: UByteArray = "/etc/hosts.equiv\u0000".encodeToByteArray().toUByteArray()

public val PATH_HOSTS: UByteArray = "/etc/hosts\u0000".encodeToByteArray().toUByteArray()

public val PATH_NETWORKS: UByteArray = "/etc/networks\u0000".encodeToByteArray().toUByteArray()

public val PATH_NSSWITCH_CONF: UByteArray = "/etc/nsswitch.conf\u0000".encodeToByteArray().toUByteArray()

public val PATH_PROTOCOLS: UByteArray = "/etc/protocols\u0000".encodeToByteArray().toUByteArray()

public val PATH_SERVICES: UByteArray = "/etc/services\u0000".encodeToByteArray().toUByteArray()

public val HOST_NOT_FOUND: CInt = 1.toCInt()

public val TRY_AGAIN: CInt = 2.toCInt()

public val NO_RECOVERY: CInt = 3.toCInt()

public val NO_DATA: CInt = 4.toCInt()

public val NETDB_INTERNAL: CInt = -1.toCInt()

public val NETDB_SUCCESS: CInt = 0.toCInt()

public val NO_ADDRESS: CInt = 4.toCInt()

public val IPPORT_RESERVED: CInt = 1024.toCInt()

public val SCOPE_DELIMITER: UByte = 37u.toUByte()

public val GAI_WAIT: CInt = 0.toCInt()

public val GAI_NOWAIT: CInt = 1.toCInt()

public val AI_PASSIVE: CInt = 1.toCInt()

public val AI_CANONNAME: CInt = 2.toCInt()

public val AI_NUMERICHOST: CInt = 4.toCInt()

public val AI_V4MAPPED: CInt = 8.toCInt()

public val AI_ALL: CInt = 16.toCInt()

public val AI_ADDRCONFIG: CInt = 32.toCInt()

public val AI_IDN: CInt = 64.toCInt()

public val AI_CANONIDN: CInt = 128.toCInt()

public val AI_NUMERICSERV: CInt = 1024.toCInt()

public val EAI_BADFLAGS: CInt = -1.toCInt()

public val EAI_NONAME: CInt = -2.toCInt()

public val EAI_AGAIN: CInt = -3.toCInt()

public val EAI_FAIL: CInt = -4.toCInt()

public val EAI_FAMILY: CInt = -6.toCInt()

public val EAI_SOCKTYPE: CInt = -7.toCInt()

public val EAI_SERVICE: CInt = -8.toCInt()

public val EAI_MEMORY: CInt = -10.toCInt()

public val EAI_SYSTEM: CInt = -11.toCInt()

public val EAI_OVERFLOW: CInt = -12.toCInt()

public val EAI_NODATA: CInt = -5.toCInt()

public val EAI_ADDRFAMILY: CInt = -9.toCInt()

public val EAI_INPROGRESS: CInt = -100.toCInt()

public val EAI_CANCELED: CInt = -101.toCInt()

public val EAI_NOTCANCELED: CInt = -102.toCInt()

public val EAI_ALLDONE: CInt = -103.toCInt()

public val EAI_INTR: CInt = -104.toCInt()

public val EAI_IDN_ENCODE: CInt = -105.toCInt()

public val NI_MAXHOST: Usize = 1025u.toUsize()

public val NI_MAXSERV: Usize = 32u.toUsize()

public val NI_NUMERICHOST: CInt = 1.toCInt()

public val NI_NUMERICSERV: CInt = 2.toCInt()

public val NI_NOFQDN: CInt = 4.toCInt()

public val NI_NAMEREQD: CInt = 8.toCInt()

public val NI_DGRAM: CInt = 16.toCInt()

public val NI_IDN: CInt = 32.toCInt()

// time.h
public val CLOCK_REALTIME: ClockidT = 0.toCInt()

public val CLOCK_MONOTONIC: ClockidT = 1.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 2.toCInt()

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 3.toCInt()

public val CLOCK_MONOTONIC_RAW: ClockidT = 4.toCInt()

public val CLOCK_REALTIME_COARSE: ClockidT = 5.toCInt()

public val CLOCK_MONOTONIC_COARSE: ClockidT = 6.toCInt()

public val TIMER_ABSTIME: CInt = 1.toCInt()

public val TIME_UTC: CInt = 1.toCInt()

// sys/poll.h
public val POLLIN: Short = 1

public val POLLPRI: Short = 2

public val POLLOUT: Short = 4

public val POLLRDNORM: Short = 1

public val POLLRDBAND: Short = 2

public val POLLWRNORM: Short = 4

public val POLLWRBAND: Short = 4

public val POLLERR: Short = 8

public val POLLHUP: Short = 16

public val POLLNVAL: Short = 32

// locale.h
public val LC_CTYPE1: Usize = 0u.toUsize()

public val LC_NUMERIC1: Usize = 1u.toUsize()

public val LC_TIME1: Usize = 2u.toUsize()

public val LC_COLLATE1: Usize = 3u.toUsize()

public val LC_MONETARY1: Usize = 4u.toUsize()

public val LC_MESSAGES1: Usize = 5u.toUsize()

public val LC_ALL1: Usize = 6u.toUsize()

public val LC_PAPER1: Usize = 7u.toUsize()

public val LC_NAME1: Usize = 8u.toUsize()

public val LC_ADDRESS1: Usize = 9u.toUsize()

public val LC_TELEPHONE1: Usize = 10u.toUsize()

public val LC_MEASUREMENT1: Usize = 11u.toUsize()

public val LC_IDENTIFICATION1: Usize = 12u.toUsize()

public val LC_CTYPE: CInt = 0.toCInt()

public val LC_NUMERIC: CInt = 1.toCInt()

public val LC_TIME: CInt = 2.toCInt()

public val LC_COLLATE: CInt = 3.toCInt()

public val LC_MONETARY: CInt = 4.toCInt()

public val LC_MESSAGES: CInt = 5.toCInt()

public val LC_ALL: CInt = 6.toCInt()

public val LC_PAPER: CInt = 7.toCInt()

public val LC_NAME: CInt = 8.toCInt()

public val LC_ADDRESS: CInt = 9.toCInt()

public val LC_TELEPHONE: CInt = 10.toCInt()

public val LC_MEASUREMENT: CInt = 11.toCInt()

public val LC_IDENTIFICATION: CInt = 12.toCInt()

public val LC_CTYPE_MASK: CInt = 1.toCInt()

public val LC_NUMERIC_MASK: CInt = 2.toCInt()

public val LC_TIME_MASK: CInt = 4.toCInt()

public val LC_COLLATE_MASK: CInt = 8.toCInt()

public val LC_MONETARY_MASK: CInt = 16.toCInt()

public val LC_MESSAGES_MASK: CInt = 32.toCInt()

public val LC_PAPER_MASK: CInt = 128.toCInt()

public val LC_NAME_MASK: CInt = 256.toCInt()

public val LC_ADDRESS_MASK: CInt = 512.toCInt()

public val LC_TELEPHONE_MASK: CInt = 1024.toCInt()

public val LC_MEASUREMENT_MASK: CInt = 2048.toCInt()

public val LC_IDENTIFICATION_MASK: CInt = 4096.toCInt()

public val LC_ALL_MASK: CInt = 8127.toCInt()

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

public val RADIXCHAR: NlItem = 0x10000.toCInt()

public val THOUSEP: NlItem = 0x10001.toCInt()

public val YESEXPR: NlItem = 0x50000.toCInt()

public val NOEXPR: NlItem = 0x50001.toCInt()

public val YESSTR: NlItem = 0x50002.toCInt()

public val NOSTR: NlItem = 0x50003.toCInt()

// reboot.h
public val RB_AUTOBOOT: CInt = 0x0.toCInt()

public val RB_ASKNAME: CInt = 0x1.toCInt()

public val RB_SINGLE: CInt = 0x2.toCInt()

public val RB_KBD: CInt = 0x4.toCInt()

public val RB_HALT: CInt = 0x8.toCInt()

public val RB_INITNAME: CInt = 0x10.toCInt()

public val RB_DFLTROOT: CInt = 0x20.toCInt()

public val RB_NOBOOTRC: CInt = 0x20.toCInt()

public val RB_ALTBOOT: CInt = 0x40.toCInt()

public val RB_UNIPROC: CInt = 0x80.toCInt()

public val RB_DEBUGGER: CInt = 0x1000.toCInt()

// semaphore.h
public val SIZEOF_SEM_T: Usize = 20u.toUsize()

// termios.h
public val IGNBRK: TcflagT = 1u.toCUint()

public val BRKINT: TcflagT = 2u.toCUint()

public val IGNPAR: TcflagT = 4u.toCUint()

public val PARMRK: TcflagT = 8u.toCUint()

public val INPCK: TcflagT = 16u.toCUint()

public val ISTRIP: TcflagT = 32u.toCUint()

public val INLCR: TcflagT = 64u.toCUint()

public val IGNCR: TcflagT = 128u.toCUint()

public val ICRNL: TcflagT = 256u.toCUint()

public val IXON: TcflagT = 512u.toCUint()

public val IXOFF: TcflagT = 1024u.toCUint()

public val IXANY: TcflagT = 2048u.toCUint()

public val IMAXBEL: TcflagT = 8192u.toCUint()

public val IUCLC: TcflagT = 16384u.toCUint()

public val OPOST: TcflagT = 1u.toCUint()

public val ONLCR: TcflagT = 2u.toCUint()

public val ONOEOT: TcflagT = 8u.toCUint()

public val OCRNL: TcflagT = 16u.toCUint()

public val ONOCR: TcflagT = 32u.toCUint()

public val ONLRET: TcflagT = 64u.toCUint()

public val NLDLY: TcflagT = 768u.toCUint()

public val NL0: TcflagT = 0u.toCUint()

public val NL1: TcflagT = 256u.toCUint()

public val TABDLY: TcflagT = 3076u.toCUint()

public val TAB0: TcflagT = 0u.toCUint()

public val TAB1: TcflagT = 1024u.toCUint()

public val TAB2: TcflagT = 2048u.toCUint()

public val TAB3: TcflagT = 4u.toCUint()

public val CRDLY: TcflagT = 12288u.toCUint()

public val CR0: TcflagT = 0u.toCUint()

public val CR1: TcflagT = 4096u.toCUint()

public val CR2: TcflagT = 8192u.toCUint()

public val CR3: TcflagT = 12288u.toCUint()

public val FFDLY: TcflagT = 16384u.toCUint()

public val FF0: TcflagT = 0u.toCUint()

public val FF1: TcflagT = 16384u.toCUint()

public val BSDLY: TcflagT = 32768u.toCUint()

public val BS0: TcflagT = 0u.toCUint()

public val BS1: TcflagT = 32768u.toCUint()

public val VTDLY: TcflagT = 65536u.toCUint()

public val VT0: TcflagT = 0u.toCUint()

public val VT1: TcflagT = 65536u.toCUint()

public val OLCUC: TcflagT = 131072u.toCUint()

public val OFILL: TcflagT = 262144u.toCUint()

public val OFDEL: TcflagT = 524288u.toCUint()

public val CIGNORE: TcflagT = 1u.toCUint()

public val CSIZE: TcflagT = 768u.toCUint()

public val CS5: TcflagT = 0u.toCUint()

public val CS6: TcflagT = 256u.toCUint()

public val CS7: TcflagT = 512u.toCUint()

public val CS8: TcflagT = 768u.toCUint()

public val CSTOPB: TcflagT = 1024u.toCUint()

public val CREAD: TcflagT = 2048u.toCUint()

public val PARENB: TcflagT = 4096u.toCUint()

public val PARODD: TcflagT = 8192u.toCUint()

public val HUPCL: TcflagT = 16384u.toCUint()

public val CLOCAL: TcflagT = 32768u.toCUint()

public val CRTSCTS: TcflagT = 65536u.toCUint()

public val CRTS_IFLOW: TcflagT = 65536u.toCUint()

public val CCTS_OFLOW: TcflagT = 65536u.toCUint()

public val CDTRCTS: TcflagT = 131072u.toCUint()

public val MDMBUF: TcflagT = 1048576u.toCUint()

public val CHWFLOW: TcflagT = 1245184u.toCUint()

public val ECHOKE: TcflagT = 1u.toCUint()

public val ECHOE1: TcflagT = 2u.toCUint()

public val ECHOK1: TcflagT = 4u.toCUint()

public val ECHOE: TcflagT = 2u.toCUint()

public val ECHO1: TcflagT = 8u.toCUint()

public val ECHOK: TcflagT = 4u.toCUint()

public val ECHONL1: TcflagT = 16u.toCUint()

public val ECHO: TcflagT = 8u.toCUint()

public val ECHOPRT: TcflagT = 32u.toCUint()

public val ECHONL: TcflagT = 16u.toCUint()

public val ECHOCTL: TcflagT = 64u.toCUint()

public val ISIG1: TcflagT = 128u.toCUint()

public val ICANON1: TcflagT = 256u.toCUint()

public val ISIG: TcflagT = 128u.toCUint()

public val ALTWERASE: TcflagT = 512u.toCUint()

public val ICANON: TcflagT = 256u.toCUint()

public val IEXTEN1: TcflagT = 1024u.toCUint()

public val EXTPROC: TcflagT = 2048u.toCUint()

public val IEXTEN: TcflagT = 1024u.toCUint()

public val TOSTOP1: TcflagT = 4194304u.toCUint()

public val FLUSHO: TcflagT = 8388608u.toCUint()

public val TOSTOP: TcflagT = 4194304u.toCUint()

public val NOKERNINFO: TcflagT = 33554432u.toCUint()

public val PENDIN: TcflagT = 536870912u.toCUint()

public val NOFLSH1: TcflagT = 2147483648u.toCUint()

public val VEOF: Usize = 0u.toUsize()

public val NOFLSH: TcflagT = 2147483648u.toCUint()

public val VEOL: Usize = 1u.toUsize()

public val VEOL2: Usize = 2u.toUsize()

public val VERASE: Usize = 3u.toUsize()

public val VWERASE: Usize = 4u.toUsize()

public val VKILL: Usize = 5u.toUsize()

public val VREPRINT: Usize = 6u.toUsize()

public val VINTR: Usize = 8u.toUsize()

public val VQUIT: Usize = 9u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VDSUSP: Usize = 11u.toUsize()

public val VSTART: Usize = 12u.toUsize()

public val VSTOP: Usize = 13u.toUsize()

public val VLNEXT: Usize = 14u.toUsize()

public val VDISCARD: Usize = 15u.toUsize()

public val VMIN: Usize = 16u.toUsize()

public val VTIME: Usize = 17u.toUsize()

public val VSTATUS: Usize = 18u.toUsize()

public val NCCS: Usize = 20u.toUsize()

public val B0: SpeedT = 0.toCInt()

public val B50: SpeedT = 50.toCInt()

public val B75: SpeedT = 75.toCInt()

public val B110: SpeedT = 110.toCInt()

public val B134: SpeedT = 134.toCInt()

public val B150: SpeedT = 150.toCInt()

public val B200: SpeedT = 200.toCInt()

public val B300: SpeedT = 300.toCInt()

public val B600: SpeedT = 600.toCInt()

public val B1200: SpeedT = 1200.toCInt()

public val B1800: SpeedT = 1800.toCInt()

public val B2400: SpeedT = 2400.toCInt()

public val B4800: SpeedT = 4800.toCInt()

public val B9600: SpeedT = 9600.toCInt()

public val B7200: SpeedT = 7200.toCInt()

public val B14400: SpeedT = 14400.toCInt()

public val B19200: SpeedT = 19200.toCInt()

public val B28800: SpeedT = 28800.toCInt()

public val B38400: SpeedT = 38400.toCInt()

public val EXTA: SpeedT = B19200

public val EXTB: SpeedT = B38400

public val B57600: SpeedT = 57600.toCInt()

public val B76800: SpeedT = 76800.toCInt()

public val B115200: SpeedT = 115200.toCInt()

public val B230400: SpeedT = 230400.toCInt()

public val B460800: SpeedT = 460800.toCInt()

public val B500000: SpeedT = 500000.toCInt()

public val B576000: SpeedT = 576000.toCInt()

public val B921600: SpeedT = 921600.toCInt()

public val B1000000: SpeedT = 1000000.toCInt()

public val B1152000: SpeedT = 1152000.toCInt()

public val B1500000: SpeedT = 1500000.toCInt()

public val B2000000: SpeedT = 2000000.toCInt()

public val B2500000: SpeedT = 2500000.toCInt()

public val B3000000: SpeedT = 3000000.toCInt()

public val B3500000: SpeedT = 3500000.toCInt()

public val B4000000: SpeedT = 4000000.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val TCSASOFT: CInt = 16.toCInt()

public val TCIFLUSH: CInt = 1.toCInt()

public val TCOFLUSH: CInt = 2.toCInt()

public val TCIOFLUSH: CInt = 3.toCInt()

public val TCOOFF: CInt = 1.toCInt()

public val TCOON: CInt = 2.toCInt()

public val TCIOFF: CInt = 3.toCInt()

public val TCION: CInt = 4.toCInt()

public val TTYDEF_IFLAG: TcflagT = 11042u.toCUint()

public val TTYDEF_LFLAG: TcflagT = 1483u.toCUint()

public val TTYDEF_CFLAG: TcflagT = 23040u.toCUint()

public val TTYDEF_SPEED: TcflagT = 9600u.toCUint()

public val CEOL: UByte = 0u.toUByte()

public val CERASE: UByte = 127u.toUByte()

public val CMIN: UByte = 1u.toUByte()

public val CQUIT: UByte = 28u.toUByte()

public val CTIME: UByte = 0u.toUByte()

public val CBRK: UByte = 0u.toUByte()

public val RTLD_NEXT: MutPtr = MutPtr((-1L))

public val RTLD_LAZY: CInt = 1.toCInt()

public val RTLD_NOW: CInt = 2.toCInt()

public val RTLD_BINDING_MASK: CInt = 3.toCInt()

public val RTLD_NOLOAD: CInt = 4.toCInt()

public val RTLD_DEEPBIND: CInt = 8.toCInt()

public val RTLD_GLOBAL: CInt = 256.toCInt()

public val RTLD_LOCAL: CInt = 0.toCInt()

public val RTLD_NODELETE: CInt = 4096.toCInt()

public val DLFO_STRUCT_HAS_EH_DBASE: Usize = 1u.toUsize()

public val DLFO_STRUCT_HAS_EH_COUNT: Usize = 0u.toUsize()

public val LM_ID_BASE: CLong = 0.toCLong()

public val LM_ID_NEWLM: CLong = -1.toCLong()

// bits/signumGeneric.h
public val SIGINT: CInt = 2.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGTRAP: CInt = 5.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGIOT: CInt = 6.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGSYS: CInt = 12.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGINFO: CInt = 29.toCInt()

public val SIGLOST: CInt = 32.toCInt()

public val SIGURG: CInt = 16.toCInt()

public val SIGSTOP: CInt = 17.toCInt()

public val SIGTSTP: CInt = 18.toCInt()

public val SIGCONT: CInt = 19.toCInt()

public val SIGCHLD: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGPOLL: CInt = 23.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGUSR1: CInt = 30.toCInt()

public val SIGUSR2: CInt = 31.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGIO: CInt = 23.toCInt()

public val SIGCLD: CInt = 20.toCInt()

public val SIGRTMIN: Usize = 32u.toUsize()

public val SIGRTMAX: Usize = 32u.toUsize()

public val NSIG1: Usize = 33u.toUsize()

// bits/sigaction.h
public val SA_ONSTACK: CInt = 1.toCInt()

public val SA_RESTART: CInt = 2.toCInt()

public val NSIG: Usize = 33u.toUsize()

public val SA_NODEFER: CInt = 16.toCInt()

public val SA_RESETHAND: CInt = 4.toCInt()

public val SA_NOCLDSTOP: CInt = 8.toCInt()

public val SA_SIGINFO: CInt = 64.toCInt()

public val SA_INTERRUPT: CInt = 0.toCInt()

public val SA_NOMASK: CInt = 16.toCInt()

public val SA_ONESHOT: CInt = 4.toCInt()

public val SA_STACK: CInt = 1.toCInt()

public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

// bits/sigcontext.h
public val FPC_IE: kotlin.UShort = 1u.toUShort()

public val FPC_IM: kotlin.UShort = 1u.toUShort()

public val FPC_DE: kotlin.UShort = 2u.toUShort()

public val FPC_DM: kotlin.UShort = 2u.toUShort()

public val FPC_ZE: kotlin.UShort = 4u.toUShort()

public val FPC_ZM: kotlin.UShort = 4u.toUShort()

public val FPC_OE: kotlin.UShort = 8u.toUShort()

public val FPC_OM: kotlin.UShort = 8u.toUShort()

public val FPC_UE: kotlin.UShort = 16u.toUShort()

public val FPC_PE: kotlin.UShort = 32u.toUShort()

public val FPC_PC: kotlin.UShort = 768u.toUShort()

public val FPC_PC_24: kotlin.UShort = 0u.toUShort()

public val FPC_PC_53: kotlin.UShort = 512u.toUShort()

public val FPC_PC_64: kotlin.UShort = 768u.toUShort()

public val FPC_RC: kotlin.UShort = 3072u.toUShort()

public val FPC_RC_RN: kotlin.UShort = 0u.toUShort()

public val FPC_RC_RD: kotlin.UShort = 1024u.toUShort()

public val FPC_RC_RU: kotlin.UShort = 2048u.toUShort()

public val FPC_RC_CHOP: kotlin.UShort = 3072u.toUShort()

public val FPC_IC: kotlin.UShort = 4096u.toUShort()

public val FPC_IC_PROJ: kotlin.UShort = 0u.toUShort()

public val FPC_IC_AFF: kotlin.UShort = 4096u.toUShort()

public val FPS_IE: kotlin.UShort = 1u.toUShort()

public val FPS_DE: kotlin.UShort = 2u.toUShort()

public val FPS_ZE: kotlin.UShort = 4u.toUShort()

public val FPS_OE: kotlin.UShort = 8u.toUShort()

public val FPS_UE: kotlin.UShort = 16u.toUShort()

public val FPS_PE: kotlin.UShort = 32u.toUShort()

public val FPS_SF: kotlin.UShort = 64u.toUShort()

public val FPS_ES: kotlin.UShort = 128u.toUShort()

public val FPS_C0: kotlin.UShort = 256u.toUShort()

public val FPS_C1: kotlin.UShort = 512u.toUShort()

public val FPS_C2: kotlin.UShort = 1024u.toUShort()

public val FPS_TOS: kotlin.UShort = 14336u.toUShort()

public val FPS_TOS_SHIFT: kotlin.UShort = 11u.toUShort()

public val FPS_C3: kotlin.UShort = 16384u.toUShort()

public val FPS_BUSY: kotlin.UShort = 32768u.toUShort()

public val FPE_INTOVF_TRAP: CInt = 1.toCInt()

public val FPE_INTDIV_FAULT: CInt = 2.toCInt()

public val FPE_FLTOVF_FAULT: CInt = 3.toCInt()

public val FPE_FLTDIV_FAULT: CInt = 4.toCInt()

public val FPE_FLTUND_FAULT: CInt = 5.toCInt()

public val FPE_SUBRNG_FAULT: CInt = 7.toCInt()

public val FPE_FLTDNR_FAULT: CInt = 8.toCInt()

public val FPE_FLTINX_FAULT: CInt = 9.toCInt()

public val FPE_EMERR_FAULT: CInt = 10.toCInt()

public val FPE_EMBND_FAULT: CInt = 11.toCInt()

public val ILL_INVOPR_FAULT: CInt = 1.toCInt()

public val ILL_STACK_FAULT: CInt = 2.toCInt()

public val ILL_FPEOPR_FAULT: CInt = 3.toCInt()

public val DBG_SINGLE_TRAP: CInt = 1.toCInt()

public val DBG_BRKPNT_FAULT: CInt = 2.toCInt()

public val NGREG1: Usize = 19u.toUsize()

// bits/sigstack.h
public val MINSIGSTKSZ: Usize = 8192u.toUsize()

public val SIGSTKSZ: Usize = 40960u.toUsize()

public val NGREG: Usize = 19u.toUsize()

// sys/stat.h
public val S_IFMT1: ModeT = 61440u.toCUint()

public val S_IFDIR1: ModeT = 16384u.toCUint()

public val S_IFCHR1: ModeT = 8192u.toCUint()

public val S_IFBLK1: ModeT = 24576u.toCUint()

public val S_IFREG1: ModeT = 32768u.toCUint()

public val S_IFLNK1: ModeT = 40960u.toCUint()

public val S_IFSOCK1: ModeT = 49152u.toCUint()

public val S_IFIFO1: ModeT = 4096u.toCUint()

public val S_ISUID1: ModeT = 2048u.toCUint()

public val S_ISGID1: ModeT = 1024u.toCUint()

public val S_ISVTX1: ModeT = 512u.toCUint()

public val S_IREAD1: ModeT = 256u.toCUint()

public val S_IWRITE1: ModeT = 128u.toCUint()

public val S_IEXEC1: ModeT = 64u.toCUint()

public val S_INOCACHE: ModeT = 65536u.toCUint()

public val S_IUSEUNK: ModeT = 131072u.toCUint()

public val S_IUNKNOWN: ModeT = 1835008u.toCUint()

public val S_IUNKSHIFT: ModeT = 12u.toCUint()

public val S_IPTRANS: ModeT = 2097152u.toCUint()

public val S_IATRANS: ModeT = 4194304u.toCUint()

public val S_IROOT: ModeT = 8388608u.toCUint()

public val S_ITRANS: ModeT = 14680064u.toCUint()

public val S_IMMAP0: ModeT = 16777216u.toCUint()

public val CMASK: ModeT = 18u.toCUint()

public val UF_SETTABLE: CUint = 65535u.toCUint()

public val UF_NODUMP: CUint = 1u.toCUint()

public val UF_IMMUTABLE: CUint = 2u.toCUint()

public val UF_APPEND: CUint = 4u.toCUint()

public val UF_OPAQUE: CUint = 8u.toCUint()

public val UF_NOUNLINK: CUint = 16u.toCUint()

public val SF_SETTABLE: CUint = 4294901760u.toCUint()

public val SF_ARCHIVED: CUint = 65536u.toCUint()

public val SF_IMMUTABLE: CUint = 131072u.toCUint()

public val SF_APPEND: CUint = 262144u.toCUint()

public val SF_NOUNLINK: CUint = 1048576u.toCUint()

public val SF_SNAPSHOT: CUint = 2097152u.toCUint()

public val UTIME_NOW: CLong = -1.toCLong()

public val UTIME_OMIT: CLong = -2.toCLong()

public val S_IRUSR: ModeT = 256u.toCUint()

public val S_IWUSR: ModeT = 128u.toCUint()

public val S_IFMT: ModeT = 61440u.toCUint()

public val S_IFDIR: ModeT = 16384u.toCUint()

public val S_IFCHR: ModeT = 8192u.toCUint()

public val S_IFBLK: ModeT = 24576u.toCUint()

public val S_IFREG: ModeT = 32768u.toCUint()

public val S_IFIFO: ModeT = 4096u.toCUint()

public val S_IFLNK: ModeT = 40960u.toCUint()

public val S_IFSOCK: ModeT = 49152u.toCUint()

public val S_ISUID: ModeT = 2048u.toCUint()

public val S_ISGID: ModeT = 1024u.toCUint()

public val S_ISVTX: ModeT = 512u.toCUint()

public val S_IXUSR: ModeT = 64u.toCUint()

public val S_IRWXU: ModeT = 448u.toCUint()

public val S_IRGRP: ModeT = 32u.toCUint()

public val S_IWGRP: ModeT = 16u.toCUint()

public val S_IREAD: ModeT = 256u.toCUint()

public val S_IWRITE: ModeT = 128u.toCUint()

public val S_IEXEC: ModeT = 64u.toCUint()

public val S_IXGRP: ModeT = 8u.toCUint()

public val S_IRWXG: ModeT = 56u.toCUint()

public val S_IROTH: ModeT = 4u.toCUint()

public val S_IWOTH: ModeT = 2u.toCUint()

public val S_IXOTH: ModeT = 1u.toCUint()

public val S_IRWXO: ModeT = 7u.toCUint()

public val ACCESSPERMS: ModeT = 511u.toCUint()

public val ALLPERMS: ModeT = 4095u.toCUint()

public val DEFFILEMODE: ModeT = 438u.toCUint()

public val S_BLKSIZE: Usize = 512u.toUsize()

public val STATX_TYPE: CUint = 1u.toCUint()

public val STATX_MODE: CUint = 2u.toCUint()

public val STATX_NLINK: CUint = 4u.toCUint()

public val STATX_UID: CUint = 8u.toCUint()

public val STATX_GID: CUint = 16u.toCUint()

public val STATX_ATIME: CUint = 32u.toCUint()

public val STATX_MTIME: CUint = 64u.toCUint()

public val STATX_CTIME: CUint = 128u.toCUint()

public val STATX_INO: CUint = 256u.toCUint()

public val STATX_SIZE: CUint = 512u.toCUint()

public val STATX_BLOCKS: CUint = 1024u.toCUint()

public val STATX_BASIC_STATS: CUint = 2047u.toCUint()

public val STATX_ALL: CUint = 4095u.toCUint()

public val STATX_BTIME: CUint = 2048u.toCUint()

public val STATX_MNT_ID: CUint = 4096u.toCUint()

public val STATX_DIOALIGN: CUint = 8192u.toCUint()

public val STATX_RESERVED: CUint = 2147483648u.toCUint()

public val STATX_ATTR_COMPRESSED: CUint = 4u.toCUint()

public val STATX_ATTR_IMMUTABLE: CUint = 16u.toCUint()

public val STATX_ATTR_APPEND: CUint = 32u.toCUint()

public val STATX_ATTR_NODUMP: CUint = 64u.toCUint()

public val STATX_ATTR_ENCRYPTED: CUint = 2048u.toCUint()

public val STATX_ATTR_AUTOMOUNT: CUint = 4096u.toCUint()

public val STATX_ATTR_MOUNT_ROOT: CUint = 8192u.toCUint()

public val STATX_ATTR_VERITY: CUint = 1048576u.toCUint()

public val STATX_ATTR_DAX: CUint = 2097152u.toCUint()

// sys/ioctl.h
public val TIOCM_LE: CInt = 1.toCInt()

public val TIOCM_DTR: CInt = 2.toCInt()

public val TIOCM_RTS: CInt = 4.toCInt()

public val TIOCM_ST: CInt = 8.toCInt()

public val TIOCM_SR: CInt = 16.toCInt()

public val TIOCM_CTS: CInt = 32.toCInt()

public val TIOCM_CAR: CInt = 64.toCInt()

public val TIOCM_CD: CInt = 64.toCInt()

public val TIOCM_RNG: CInt = 128.toCInt()

public val TIOCM_RI: CInt = 128.toCInt()

public val TIOCM_DSR: CInt = 256.toCInt()

public val TIOCPKT_DATA: CInt = 0.toCInt()

public val TIOCPKT_FLUSHREAD: CInt = 1.toCInt()

public val TIOCPKT_FLUSHWRITE: CInt = 2.toCInt()

public val TIOCPKT_STOP: CInt = 4.toCInt()

public val TIOCPKT_START: CInt = 8.toCInt()

public val TIOCPKT_NOSTOP: CInt = 16.toCInt()

public val TIOCPKT_DOSTOP: CInt = 32.toCInt()

public val TIOCPKT_IOCTL: CInt = 64.toCInt()

public val TTYDISC: CInt = 0.toCInt()

public val TABLDISC: CInt = 3.toCInt()

public val SLIPDISC: CInt = 4.toCInt()

public val TANDEM: TcflagT = 1u.toCUint()

public val CBREAK: TcflagT = 2u.toCUint()

public val LCASE: TcflagT = 4u.toCUint()

public val CRMOD: TcflagT = 16u.toCUint()

public val RAW: TcflagT = 32u.toCUint()

public val ODDP: TcflagT = 64u.toCUint()

public val EVENP: TcflagT = 128u.toCUint()

public val ANYP: TcflagT = 192u.toCUint()

public val NLDELAY: TcflagT = 768u.toCUint()

public val NL2: TcflagT = 512u.toCUint()

public val NL3: TcflagT = 768u.toCUint()

public val TBDELAY: TcflagT = 3072u.toCUint()

public val XTABS: TcflagT = 3072u.toCUint()

public val CRDELAY: TcflagT = 12288u.toCUint()

public val VTDELAY: TcflagT = 16384u.toCUint()

public val BSDELAY: TcflagT = 32768u.toCUint()

public val ALLDELAY: TcflagT = 65280u.toCUint()

public val CRTBS: TcflagT = 65536u.toCUint()

public val PRTERA: TcflagT = 131072u.toCUint()

public val CRTERA: TcflagT = 262144u.toCUint()

public val TILDE: TcflagT = 524288u.toCUint()

public val LITOUT: TcflagT = 2097152u.toCUint()

public val NOHANG: TcflagT = 16777216u.toCUint()

public val L001000: TcflagT = 33554432u.toCUint()

public val CRTKIL: TcflagT = 67108864u.toCUint()

public val PASS8: TcflagT = 134217728u.toCUint()

public val CTLECH: TcflagT = 268435456u.toCUint()

public val DECCTQ: TcflagT = 1073741824u.toCUint()

public val FIONBIO: CUlong = 0xa008007eu.toCUlong()

public val FIONREAD: CUlong = 0x6008007fu.toCUlong()

public val TIOCSWINSZ: CUlong = 0x90200767u.toCUlong()

public val TIOCGWINSZ: CUlong = 0x50200768u.toCUlong()

public val TIOCEXCL: CUlong = 0x70du.toCUlong()

public val TIOCNXCL: CUlong = 0x70eu.toCUlong()

public val TIOCSCTTY: CUlong = 0x761u.toCUlong()

public val FIOCLEX: CUlong = 1u.toCUlong()

// fcntl.h
public val O_EXEC: CInt = 4.toCInt()

public val O_NORW: CInt = 0.toCInt()

public val O_RDONLY: CInt = 1.toCInt()

public val O_WRONLY: CInt = 2.toCInt()

public val O_RDWR: CInt = 3.toCInt()

public val O_ACCMODE: CInt = 3.toCInt()

public val O_LARGEFILE: CInt = 0.toCInt()

public val O_CREAT: CInt = 16.toCInt()

public val O_EXCL: CInt = 32.toCInt()

public val O_NOLINK: CInt = 64.toCInt()

public val O_NOTRANS: CInt = 128.toCInt()

public val O_NOFOLLOW: CInt = 1048576.toCInt()

public val O_DIRECTORY: CInt = 2097152.toCInt()

public val O_APPEND: CInt = 256.toCInt()

public val O_ASYNC: CInt = 512.toCInt()

public val O_FSYNC: CInt = 1024.toCInt()

public val O_SYNC: CInt = 1024.toCInt()

public val O_NOATIME: CInt = 2048.toCInt()

public val O_SHLOCK: CInt = 131072.toCInt()

public val O_EXLOCK: CInt = 262144.toCInt()

public val O_DSYNC: CInt = 1024.toCInt()

public val O_RSYNC: CInt = 1024.toCInt()

public val O_NONBLOCK: CInt = 8.toCInt()

public val O_NDELAY: CInt = 8.toCInt()

public val O_HURD: CInt = 458751.toCInt()

public val O_TRUNC: CInt = 65536.toCInt()

public val O_CLOEXEC: CInt = 4194304.toCInt()

public val O_IGNORE_CTTY: CInt = 524288.toCInt()

public val O_TMPFILE: CInt = 8388608.toCInt()

public val O_NOCTTY: CInt = 0.toCInt()

public val FREAD: CInt = 1.toCInt()

public val FWRITE: CInt = 2.toCInt()

public val FASYNC: CInt = 512.toCInt()

public val FCREAT: CInt = 16.toCInt()

public val FEXCL: CInt = 32.toCInt()

public val FTRUNC: CInt = 65536.toCInt()

public val FNOCTTY: CInt = 0.toCInt()

public val FFSYNC: CInt = 1024.toCInt()

public val FSYNC: CInt = 1024.toCInt()

public val FAPPEND: CInt = 256.toCInt()

public val FNONBLOCK: CInt = 8.toCInt()

public val FNDELAY: CInt = 8.toCInt()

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

public val F_GETLK64: CInt = 10.toCInt()

public val F_SETLK64: CInt = 11.toCInt()

public val F_SETLKW64: CInt = 12.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 1030.toCInt()

public val FD_CLOEXEC: CInt = 1.toCInt()

public val F_RDLCK: CInt = 1.toCInt()

public val F_WRLCK: CInt = 2.toCInt()

public val F_UNLCK: CInt = 3.toCInt()

public val POSIX_FADV_NORMAL: CInt = 0.toCInt()

public val POSIX_FADV_RANDOM: CInt = 1.toCInt()

public val POSIX_FADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_FADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val AT_FDCWD: CInt by lazy {
    -100.toCInt()
}

public val AT_SYMLINK_NOFOLLOW: CInt = 256.toCInt()

public val AT_REMOVEDIR: CInt = 512.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 1024.toCInt()

public val AT_NO_AUTOMOUNT: CInt = 2048.toCInt()

public val AT_EMPTY_PATH: CInt = 4096.toCInt()

public val AT_STATX_SYNC_TYPE: CInt = 24576.toCInt()

public val AT_STATX_SYNC_AS_STAT: CInt = 0.toCInt()

public val AT_STATX_FORCE_SYNC: CInt = 8192.toCInt()

public val AT_STATX_DONT_SYNC: CInt = 16384.toCInt()

public val AT_RECURSIVE: CInt = 32768.toCInt()

public val AT_EACCESS: CInt = 512.toCInt()

// sys/uio.h
public val RWF_HIPRI: CInt = 1.toCInt()

public val RWF_DSYNC: CInt = 2.toCInt()

public val RWF_SYNC: CInt = 4.toCInt()

public val RWF_NOWAIT: CInt = 8.toCInt()

public val RWF_APPEND: CInt = 16.toCInt()

// errno.h
public val EPERM: CInt = 1073741825.toCInt()

public val ENOENT: CInt = 1073741826.toCInt()

public val ESRCH: CInt = 1073741827.toCInt()

public val EINTR: CInt = 1073741828.toCInt()

public val EIO: CInt = 1073741829.toCInt()

public val ENXIO: CInt = 1073741830.toCInt()

public val E2BIG: CInt = 1073741831.toCInt()

public val ENOEXEC: CInt = 1073741832.toCInt()

public val EBADF: CInt = 1073741833.toCInt()

public val ECHILD: CInt = 1073741834.toCInt()

public val EDEADLK: CInt = 1073741835.toCInt()

public val ENOMEM: CInt = 1073741836.toCInt()

public val EACCES: CInt = 1073741837.toCInt()

public val EFAULT: CInt = 1073741838.toCInt()

public val ENOTBLK: CInt = 1073741839.toCInt()

public val EBUSY: CInt = 1073741840.toCInt()

public val EEXIST: CInt = 1073741841.toCInt()

public val EXDEV: CInt = 1073741842.toCInt()

public val ENODEV: CInt = 1073741843.toCInt()

public val ENOTDIR: CInt = 1073741844.toCInt()

public val EISDIR: CInt = 1073741845.toCInt()

public val EINVAL: CInt = 1073741846.toCInt()

public val EMFILE: CInt = 1073741848.toCInt()

public val ENFILE: CInt = 1073741847.toCInt()

public val ENOTTY: CInt = 1073741849.toCInt()

public val ETXTBSY: CInt = 1073741850.toCInt()

public val EFBIG: CInt = 1073741851.toCInt()

public val ENOSPC: CInt = 1073741852.toCInt()

public val ESPIPE: CInt = 1073741853.toCInt()

public val EROFS: CInt = 1073741854.toCInt()

public val EMLINK: CInt = 1073741855.toCInt()

public val EPIPE: CInt = 1073741856.toCInt()

public val EDOM: CInt = 1073741857.toCInt()

public val ERANGE: CInt = 1073741858.toCInt()

public val EAGAIN: CInt = 1073741859.toCInt()

public val EWOULDBLOCK: CInt = 1073741859.toCInt()

public val EINPROGRESS: CInt = 1073741860.toCInt()

public val EALREADY: CInt = 1073741861.toCInt()

public val ENOTSOCK: CInt = 1073741862.toCInt()

public val EMSGSIZE: CInt = 1073741864.toCInt()

public val EPROTOTYPE: CInt = 1073741865.toCInt()

public val ENOPROTOOPT: CInt = 1073741866.toCInt()

public val EPROTONOSUPPORT: CInt = 1073741867.toCInt()

public val ESOCKTNOSUPPORT: CInt = 1073741868.toCInt()

public val EOPNOTSUPP: CInt = 1073741869.toCInt()

public val EPFNOSUPPORT: CInt = 1073741870.toCInt()

public val EAFNOSUPPORT: CInt = 1073741871.toCInt()

public val EADDRINUSE: CInt = 1073741872.toCInt()

public val EADDRNOTAVAIL: CInt = 1073741873.toCInt()

public val ENETDOWN: CInt = 1073741874.toCInt()

public val ENETUNREACH: CInt = 1073741875.toCInt()

public val ENETRESET: CInt = 1073741876.toCInt()

public val ECONNABORTED: CInt = 1073741877.toCInt()

public val ECONNRESET: CInt = 1073741878.toCInt()

public val ENOBUFS: CInt = 1073741879.toCInt()

public val EISCONN: CInt = 1073741880.toCInt()

public val ENOTCONN: CInt = 1073741881.toCInt()

public val EDESTADDRREQ: CInt = 1073741863.toCInt()

public val ESHUTDOWN: CInt = 1073741882.toCInt()

public val ETOOMANYREFS: CInt = 1073741883.toCInt()

public val ETIMEDOUT: CInt = 1073741884.toCInt()

public val ECONNREFUSED: CInt = 1073741885.toCInt()

public val ELOOP: CInt = 1073741886.toCInt()

public val ENAMETOOLONG: CInt = 1073741887.toCInt()

public val EHOSTDOWN: CInt = 1073741888.toCInt()

public val EHOSTUNREACH: CInt = 1073741889.toCInt()

public val ENOTEMPTY: CInt = 1073741890.toCInt()

public val EPROCLIM: CInt = 1073741891.toCInt()

public val EUSERS: CInt = 1073741892.toCInt()

public val EDQUOT: CInt = 1073741893.toCInt()

public val ESTALE: CInt = 1073741894.toCInt()

public val EREMOTE: CInt = 1073741895.toCInt()

public val EBADRPC: CInt = 1073741896.toCInt()

public val ERPCMISMATCH: CInt = 1073741897.toCInt()

public val EPROGUNAVAIL: CInt = 1073741898.toCInt()

public val EPROGMISMATCH: CInt = 1073741899.toCInt()

public val EPROCUNAVAIL: CInt = 1073741900.toCInt()

public val ENOLCK: CInt = 1073741901.toCInt()

public val EFTYPE: CInt = 1073741903.toCInt()

public val EAUTH: CInt = 1073741904.toCInt()

public val ENEEDAUTH: CInt = 1073741905.toCInt()

public val ENOSYS: CInt = 1073741902.toCInt()

public val ELIBEXEC: CInt = 1073741907.toCInt()

public val ENOTSUP: CInt = 1073741942.toCInt()

public val EILSEQ: CInt = 1073741930.toCInt()

public val EBACKGROUND: CInt = 1073741924.toCInt()

public val EDIED: CInt = 1073741925.toCInt()

public val EGREGIOUS: CInt = 1073741927.toCInt()

public val EIEIO: CInt = 1073741928.toCInt()

public val EGRATUITOUS: CInt = 1073741929.toCInt()

public val EBADMSG: CInt = 1073741931.toCInt()

public val EIDRM: CInt = 1073741932.toCInt()

public val EMULTIHOP: CInt = 1073741933.toCInt()

public val ENODATA: CInt = 1073741934.toCInt()

public val ENOLINK: CInt = 1073741935.toCInt()

public val ENOMSG: CInt = 1073741936.toCInt()

public val ENOSR: CInt = 1073741937.toCInt()

public val ENOSTR: CInt = 1073741938.toCInt()

public val EOVERFLOW: CInt = 1073741939.toCInt()

public val EPROTO: CInt = 1073741940.toCInt()

public val ETIME: CInt = 1073741941.toCInt()

public val ECANCELED: CInt = 1073741943.toCInt()

public val EOWNERDEAD: CInt = 1073741944.toCInt()

public val ENOTRECOVERABLE: CInt = 1073741945.toCInt()

public val EMACH_SEND_IN_PROGRESS: CInt = 268435457.toCInt()

public val EMACH_SEND_INVALID_DATA: CInt = 268435458.toCInt()

public val EMACH_SEND_INVALID_DEST: CInt = 268435459.toCInt()

public val EMACH_SEND_TIMED_OUT: CInt = 268435460.toCInt()

public val EMACH_SEND_WILL_NOTIFY: CInt = 268435461.toCInt()

public val EMACH_SEND_NOTIFY_IN_PROGRESS: CInt = 268435462.toCInt()

public val EMACH_SEND_INTERRUPTED: CInt = 268435463.toCInt()

public val EMACH_SEND_MSG_TOO_SMALL: CInt = 268435464.toCInt()

public val EMACH_SEND_INVALID_REPLY: CInt = 268435465.toCInt()

public val EMACH_SEND_INVALID_RIGHT: CInt = 268435466.toCInt()

public val EMACH_SEND_INVALID_NOTIFY: CInt = 268435467.toCInt()

public val EMACH_SEND_INVALID_MEMORY: CInt = 268435468.toCInt()

public val EMACH_SEND_NO_BUFFER: CInt = 268435469.toCInt()

public val EMACH_SEND_NO_NOTIFY: CInt = 268435470.toCInt()

public val EMACH_SEND_INVALID_TYPE: CInt = 268435471.toCInt()

public val EMACH_SEND_INVALID_HEADER: CInt = 268435472.toCInt()

public val EMACH_RCV_IN_PROGRESS: CInt = 268451841.toCInt()

public val EMACH_RCV_INVALID_NAME: CInt = 268451842.toCInt()

public val EMACH_RCV_TIMED_OUT: CInt = 268451843.toCInt()

public val EMACH_RCV_TOO_LARGE: CInt = 268451844.toCInt()

public val EMACH_RCV_INTERRUPTED: CInt = 268451845.toCInt()

public val EMACH_RCV_PORT_CHANGED: CInt = 268451846.toCInt()

public val EMACH_RCV_INVALID_NOTIFY: CInt = 268451847.toCInt()

public val EMACH_RCV_INVALID_DATA: CInt = 268451848.toCInt()

public val EMACH_RCV_PORT_DIED: CInt = 268451849.toCInt()

public val EMACH_RCV_IN_SET: CInt = 268451850.toCInt()

public val EMACH_RCV_HEADER_ERROR: CInt = 268451851.toCInt()

public val EMACH_RCV_BODY_ERROR: CInt = 268451852.toCInt()

public val EKERN_INVALID_ADDRESS: CInt = 1.toCInt()

public val EKERN_PROTECTION_FAILURE: CInt = 2.toCInt()

public val EKERN_NO_SPACE: CInt = 3.toCInt()

public val EKERN_INVALID_ARGUMENT: CInt = 4.toCInt()

public val EKERN_FAILURE: CInt = 5.toCInt()

public val EKERN_RESOURCE_SHORTAGE: CInt = 6.toCInt()

public val EKERN_NOT_RECEIVER: CInt = 7.toCInt()

public val EKERN_NO_ACCESS: CInt = 8.toCInt()

public val EKERN_MEMORY_FAILURE: CInt = 9.toCInt()

public val EKERN_MEMORY_ERROR: CInt = 10.toCInt()

public val EKERN_NOT_IN_SET: CInt = 12.toCInt()

public val EKERN_NAME_EXISTS: CInt = 13.toCInt()

public val EKERN_ABORTED: CInt = 14.toCInt()

public val EKERN_INVALID_NAME: CInt = 15.toCInt()

public val EKERN_INVALID_TASK: CInt = 16.toCInt()

public val EKERN_INVALID_RIGHT: CInt = 17.toCInt()

public val EKERN_INVALID_VALUE: CInt = 18.toCInt()

public val EKERN_UREFS_OVERFLOW: CInt = 19.toCInt()

public val EKERN_INVALID_CAPABILITY: CInt = 20.toCInt()

public val EKERN_RIGHT_EXISTS: CInt = 21.toCInt()

public val EKERN_INVALID_HOST: CInt = 22.toCInt()

public val EKERN_MEMORY_PRESENT: CInt = 23.toCInt()

public val EKERN_WRITE_PROTECTION_FAILURE: CInt = 24.toCInt()

public val EKERN_TERMINATED: CInt = 26.toCInt()

public val EKERN_TIMEDOUT: CInt = 27.toCInt()

public val EKERN_INTERRUPTED: CInt = 28.toCInt()

public val EMIG_TYPE_ERROR: CInt = -300.toCInt()

public val EMIG_REPLY_MISMATCH: CInt = -301.toCInt()

public val EMIG_REMOTE_ERROR: CInt = -302.toCInt()

public val EMIG_BAD_ID: CInt = -303.toCInt()

public val EMIG_BAD_ARGUMENTS: CInt = -304.toCInt()

public val EMIG_NO_REPLY: CInt = -305.toCInt()

public val EMIG_EXCEPTION: CInt = -306.toCInt()

public val EMIG_ARRAY_TOO_LARGE: CInt = -307.toCInt()

public val EMIG_SERVER_DIED: CInt = -308.toCInt()

public val EMIG_DESTROY_REQUEST: CInt = -309.toCInt()

public val ED_IO_ERROR: CInt = 2500.toCInt()

public val ED_WOULD_BLOCK: CInt = 2501.toCInt()

public val ED_NO_SUCH_DEVICE: CInt = 2502.toCInt()

public val ED_ALREADY_OPEN: CInt = 2503.toCInt()

public val ED_DEVICE_DOWN: CInt = 2504.toCInt()

public val ED_INVALID_OPERATION: CInt = 2505.toCInt()

public val ED_INVALID_RECNUM: CInt = 2506.toCInt()

public val ED_INVALID_SIZE: CInt = 2507.toCInt()

public val ED_NO_MEMORY: CInt = 2508.toCInt()

public val ED_READ_ONLY: CInt = 2509.toCInt()

public val HURD_ERRNOS: Usize = 122u.toUsize()

// sched.h
public val SCHED_OTHER: CInt = 0.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val BITS_TYPES_STRUCT_SCHED_PARAM: Usize = 1u.toUsize()

public val CPU_SETSIZE1: Usize = 1024u.toUsize()

// pthread.h
public val PTHREAD_SPINLOCK_INITIALIZER: CInt = 0.toCInt()

public val PTHREAD_CANCEL_DISABLE: CInt = 0.toCInt()

public val CPU_SETSIZE: Usize = 1024u.toUsize()

public val PTHREAD_CANCEL_ENABLE: CInt = 1.toCInt()

public val PTHREAD_CANCEL_DEFERRED: CInt = 0.toCInt()

public val PTHREAD_CANCEL_ASYNCHRONOUS: CInt = 1.toCInt()

public val PTHREAD_BARRIER_SERIAL_THREAD: CInt = -1.toCInt()

// netinet/tcp.h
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

public val TCP_REPAIR_WINDOW: CInt = 29.toCInt()

public val TCP_FASTOPEN_CONNECT: CInt = 30.toCInt()

public val TCP_ULP: CInt = 31.toCInt()

public val TCP_MD5SIG_EXT: CInt = 32.toCInt()

public val TCP_FASTOPEN_KEY: CInt = 33.toCInt()

public val TCP_FASTOPEN_NO_COOKIE: CInt = 34.toCInt()

public val TCP_ZEROCOPY_RECEIVE: CInt = 35.toCInt()

public val TCP_INQ: CInt = 36.toCInt()

public val TCP_CM_INQ: CInt = 36.toCInt()

public val TCP_TX_DELAY: CInt = 37.toCInt()

public val TCP_REPAIR_ON: CInt = 1.toCInt()

public val TCP_REPAIR_OFF: CInt = 0.toCInt()

public val TCP_REPAIR_OFF_NO_WP: CInt = -1.toCInt()

// stdint.h
public val INT8_MIN: Byte = (-128).toByte()

public val INT16_MIN: Short = (-32768).toShort()

public val INT32_MIN: Int = -2147483648.toInt()

public val INT8_MAX: Byte = 127

public val INT16_MAX: Short = 32767

public val INT32_MAX: Int = 2147483647

public val UINT8_MAX: UByte = 255u.toUByte()

public val UINT16_MAX: kotlin.UShort = 65535u.toUShort()

public val UINT32_MAX: kotlin.UInt = 4294967295u

public val INT_LEAST8_MIN: IntLeast8T = -128.toCSchar()

public val INT_LEAST16_MIN: IntLeast16T = -32768.toCShort()

public val INT_LEAST32_MIN: IntLeast32T = -2147483648L.toCInt()

public val INT_LEAST8_MAX: IntLeast8T = 127.toCSchar()

public val INT_LEAST16_MAX: IntLeast16T = 32767.toCShort()

public val INT_LEAST32_MAX: IntLeast32T = 2147483647.toCInt()

public val UINT_LEAST8_MAX: UintLeast8T = 255u.toCUchar()

public val UINT_LEAST16_MAX: UintLeast16T = 65535u.toCUshort()

public val UINT_LEAST32_MAX: UintLeast32T = 4294967295u.toCUint()

public val INT_FAST8_MIN: IntFast8T = -128.toCSchar()

public val INT_FAST16_MIN: IntFast16T = -2147483648L.toCLong()

public val INT_FAST32_MIN: IntFast32T = -2147483648L.toCLong()

public val INT_FAST8_MAX: IntFast8T = 127.toCSchar()

public val INT_FAST16_MAX: IntFast16T = 2147483647.toCLong()

public val INT_FAST32_MAX: IntFast32T = 2147483647.toCLong()

public val UINT_FAST8_MAX: UintFast8T = 255u.toCUchar()

public val UINT_FAST16_MAX: UintFast16T = 4294967295u.toCUlong()

public val UINT_FAST32_MAX: UintFast32T = 4294967295u.toCUlong()

public val INTPTR_MIN: IntptrT = -2147483648L.toCLong()

public val INTPTR_MAX: IntptrT = 2147483647.toCLong()

public val UINTPTR_MAX: Usize = 4294967295u.toUsize()

public val PTRDIFF_MIN: PtrdiffT = -2147483648L.toCLong()

public val PTRDIFF_MAX: PtrdiffT = 2147483647.toCLong()

public val SIG_ATOMIC_MIN: SigAtomicT = -2147483648L.toCInt()

public val SIG_ATOMIC_MAX: SigAtomicT = 2147483647.toCInt()

public val SIZE_MAX: Usize = 4294967295u.toUsize()

public val WINT_MIN: WintT = 0u.toCUint()

public val WINT_MAX: WintT = 4294967295u.toCUint()

public val INT8_WIDTH: Usize = 8u.toUsize()

public val UINT8_WIDTH: Usize = 8u.toUsize()

public val INT16_WIDTH: Usize = 16u.toUsize()

public val UINT16_WIDTH: Usize = 16u.toUsize()

public val INT32_WIDTH: Usize = 32u.toUsize()

public val UINT32_WIDTH: Usize = 32u.toUsize()

public val INT64_WIDTH: Usize = 64u.toUsize()

public val UINT64_WIDTH: Usize = 64u.toUsize()

public val INT_LEAST8_WIDTH: Usize = 8u.toUsize()

public val UINT_LEAST8_WIDTH: Usize = 8u.toUsize()

public val INT_LEAST16_WIDTH: Usize = 16u.toUsize()

public val UINT_LEAST16_WIDTH: Usize = 16u.toUsize()

public val INT_LEAST32_WIDTH: Usize = 32u.toUsize()

public val UINT_LEAST32_WIDTH: Usize = 32u.toUsize()

public val INT_LEAST64_WIDTH: Usize = 64u.toUsize()

public val UINT_LEAST64_WIDTH: Usize = 64u.toUsize()

public val INT_FAST8_WIDTH: Usize = 8u.toUsize()

public val UINT_FAST8_WIDTH: Usize = 8u.toUsize()

public val INT_FAST16_WIDTH: Usize = 32u.toUsize()

public val UINT_FAST16_WIDTH: Usize = 32u.toUsize()

public val INT_FAST32_WIDTH: Usize = 32u.toUsize()

public val UINT_FAST32_WIDTH: Usize = 32u.toUsize()

public val INT_FAST64_WIDTH: Usize = 64u.toUsize()

public val UINT_FAST64_WIDTH: Usize = 64u.toUsize()

public val INTPTR_WIDTH: Usize = 32u.toUsize()

public val UINTPTR_WIDTH: Usize = 32u.toUsize()

public val INTMAX_WIDTH: Usize = 64u.toUsize()

public val UINTMAX_WIDTH: Usize = 64u.toUsize()

public val PTRDIFF_WIDTH: Usize = 32u.toUsize()

public val SIG_ATOMIC_WIDTH: Usize = 32u.toUsize()

public val SIZE_WIDTH: Usize = 32u.toUsize()

public val WCHAR_WIDTH: Usize = 32u.toUsize()

public val WINT_WIDTH: Usize = 32u.toUsize()

public val TH_FIN: UByte = 1u.toUByte()

public val TH_SYN: UByte = 2u.toUByte()

public val TH_RST: UByte = 4u.toUByte()

public val TH_PUSH: UByte = 8u.toUByte()

public val TH_ACK: UByte = 16u.toUByte()

public val TH_URG: UByte = 32u.toUByte()

public val TCPOPT_EOL: UByte = 0u.toUByte()

public val TCPOPT_NOP: UByte = 1u.toUByte()

public val TCPOPT_MAXSEG: UByte = 2u.toUByte()

public val TCPOLEN_MAXSEG: UByte = 4u.toUByte()

public val TCPOPT_WINDOW: UByte = 3u.toUByte()

public val TCPOLEN_WINDOW: UByte = 3u.toUByte()

public val TCPOPT_SACK_PERMITTED: UByte = 4u.toUByte()

public val TCPOLEN_SACK_PERMITTED: UByte = 2u.toUByte()

public val TCPOPT_SACK: UByte = 5u.toUByte()

public val TCPOPT_TIMESTAMP: UByte = 8u.toUByte()

public val TCPOLEN_TIMESTAMP: UByte = 10u.toUByte()

public val TCPOLEN_TSTAMP_APPA: UByte = 12u.toUByte()

public val TCPOPT_TSTAMP_HDR: kotlin.UInt = 16844810u

public val TCP_MSS: Usize = 512u.toUsize()

public val TCP_MAXWIN: Usize = 65535u.toUsize()

public val TCP_MAX_WINSHIFT: Usize = 14u.toUsize()

public val TCPI_OPT_TIMESTAMPS: UByte = 1u.toUByte()

public val TCPI_OPT_SACK: UByte = 2u.toUByte()

public val TCPI_OPT_WSCALE: UByte = 4u.toUByte()

public val TCPI_OPT_ECN: UByte = 8u.toUByte()

public val TCPI_OPT_ECN_SEEN: UByte = 16u.toUByte()

public val TCPI_OPT_SYN_DATA: UByte = 32u.toUByte()

public val TCP_MD5SIG_MAXKEYLEN: Usize = 80u.toUsize()

public val TCP_MD5SIG_FLAG_PREFIX: Usize = 1u.toUsize()

public val TCP_COOKIE_MIN: Usize = 8u.toUsize()

public val TCP_COOKIE_MAX: Usize = 16u.toUsize()

public val TCP_COOKIE_PAIR_SIZE: Usize = 32u.toUsize()

public val TCP_COOKIE_IN_ALWAYS: CInt = 1.toCInt()

public val TCP_COOKIE_OUT_NEVER: CInt = 2.toCInt()

public val TCP_S_DATA_IN: CInt = 4.toCInt()

public val TCP_S_DATA_OUT: CInt = 8.toCInt()

public val TCP_MSS_DEFAULT: Usize = 536u.toUsize()

public val TCP_MSS_DESIRED: Usize = 1220u.toUsize()

public val WAIT_ANY: PidT = -1.toCInt()

public val WAIT_MYPGRP: PidT = 0.toCInt()

// sys/wait.h
public val WCOREFLAG: CInt = 128.toCInt()

// sys/file.h
public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

// sys/mman.h
public val PROT_NONE: CInt = 0.toCInt()

public val PROT_READ: CInt = 4.toCInt()

public val PROT_WRITE: CInt = 2.toCInt()

public val PROT_EXEC: CInt = 1.toCInt()

public val MAP_FILE: CInt = 1.toCInt()

public val MAP_ANON: CInt = 2.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val MAP_TYPE: CInt = 15.toCInt()

public val MAP_COPY: CInt = 32.toCInt()

public val MAP_SHARED: CInt = 16.toCInt()

public val MAP_PRIVATE: CInt = 0.toCInt()

public val MAP_FIXED: CInt = 256.toCInt()

public val MAP_NOEXTEND: CInt = 512.toCInt()

public val MAP_HASSEMAPHORE: CInt = 1024.toCInt()

public val MAP_INHERIT: CInt = 2048.toCInt()

public val MAP_32BIT: CInt = 4096.toCInt()

public val MAP_EXCL: CInt = 16384.toCInt()

public val MAP_FAILED: MutPtr by lazy {
    MutPtr((0.inv()).toLong())
}

public val MADV_NORMAL: CInt = 0.toCInt()

public val MADV_RANDOM: CInt = 1.toCInt()

public val MADV_SEQUENTIAL: CInt = 2.toCInt()

public val MADV_WILLNEED: CInt = 3.toCInt()

public val MADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_MADV_NORMAL: CInt = 0.toCInt()

public val POSIX_MADV_RANDOM: CInt = 1.toCInt()

public val POSIX_MADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_MADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_MADV_WONTNEED: CInt = 4.toCInt()

public val MS_ASYNC: CInt = 1.toCInt()

public val MS_SYNC: CInt = 0.toCInt()

public val MS_INVALIDATE: CInt = 2.toCInt()

public val MREMAP_MAYMOVE: CInt = 1.toCInt()

public val MREMAP_FIXED: CInt = 2.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

// sys/xattr.h
public val XATTR_CREATE: CInt = 0x1.toCInt()

public val XATTR_REPLACE: CInt = 0x2.toCInt()
