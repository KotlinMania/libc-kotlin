@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.INT_MAX
import io.github.kotlinmania.libc.unix.INT_MIN
import io.github.kotlinmania.libc.unix.linuxlike.IPC_STAT
import io.github.kotlinmania.libc.unix.linuxlike.SIZEOF_PTHREAD_COND_T
import io.github.kotlinmania.libc.unix.linuxlike.android.NLMSG_MIN_TYPE
import io.github.kotlinmania.libc.unix.linuxlike.android.NLMSG_OVERRUN
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.ENODATA
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.O_CLOEXEC
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.O_EXCL
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.O_NONBLOCK
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.U64
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.notx32.SIZEOF_PTHREAD_MUTEX_T
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.notx32.SIZEOF_PTHREAD_RWLOCK_T
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.toUsize

// linux/cnProc.h
// These functions are not available on OpenHarmony
// LFS64 extensions
//
// * musl has 64-bit versions only so aliases the LFS64 symbols to the standard ones
public val PIDTYPE_PID: PidType =
    run {
        val r = 0
        r.toCInt()
    }

public val PIDTYPE_TGID: PidType =
    run {
        val r = PIDTYPE_PID + 1.toCInt()
        r.toCInt()
    }

public val PIDTYPE_PGID: PidType =
    run {
        val r = PIDTYPE_TGID + 1.toCInt()
        r.toCInt()
    }

public val PIDTYPE_SID: PidType =
    run {
        val r = PIDTYPE_PGID + 1.toCInt()
        r.toCInt()
    }

public val PIDTYPE_MAX: PidType =
    run {
        val r = PIDTYPE_SID + 1.toCInt()
        r.toCInt()
    }

public val POSIX_SPAWN_USEVFORK: CInt = 64.toCInt()

public val POSIX_SPAWN_SETSID: CInt = 128.toCInt()

public val F_SEAL_FUTURE_WRITE: CInt = 0x0010.toCInt()

public val F_SEAL_EXEC: CInt = 0x0020.toCInt()

public val IFF_LOWER_UP: CInt = 0x10000.toCInt()

public val IFF_DORMANT: CInt = 0x20000.toCInt()

public val IFF_ECHO: CInt = 0x40000.toCInt()

// linux/fcntl.h
public val AT_EXECVE_CHECK: CInt = 0x10000.toCInt()

// linux/ifAddr.h
public val IFA_UNSPEC: CUshort = 0u.toCUshort()

public val IFA_ADDRESS: CUshort = 1u.toCUshort()

public val IFA_LOCAL: CUshort = 2u.toCUshort()

public val IFA_LABEL: CUshort = 3u.toCUshort()

public val IFA_BROADCAST: CUshort = 4u.toCUshort()

public val IFA_ANYCAST: CUshort = 5u.toCUshort()

public val IFA_CACHEINFO: CUshort = 6u.toCUshort()

public val IFA_MULTICAST: CUshort = 7u.toCUshort()

public val IFA_FLAGS: CUshort = 8u.toCUshort()

public val IFA_F_SECONDARY: UInt = 0x01u

public val IFA_F_TEMPORARY: UInt = 0x01u

public val IFA_F_NODAD: UInt = 0x02u

public val IFA_F_OPTIMISTIC: UInt = 0x04u

public val IFA_F_DADFAILED: UInt = 0x08u

public val IFA_F_HOMEADDRESS: UInt = 0x10u

public val IFA_F_DEPRECATED: UInt = 0x20u

public val IFA_F_TENTATIVE: UInt = 0x40u

public val IFA_F_PERMANENT: UInt = 0x80u

public val IFA_F_MANAGETEMPADDR: UInt = 0x100u

public val IFA_F_NOPREFIXROUTE: UInt = 0x200u

public val IFA_F_MCAUTOJOIN: UInt = 0x400u

public val IFA_F_STABLE_PRIVACY: UInt = 0x800u

// linux/fs.h
// Flags for preadv2/pwritev2
public val RWF_HIPRI: CInt = 0x00000001.toCInt()

public val RWF_DSYNC: CInt = 0x00000002.toCInt()

public val RWF_SYNC: CInt = 0x00000004.toCInt()

public val RWF_NOWAIT: CInt = 0x00000008.toCInt()

public val RWF_APPEND: CInt = 0x00000010.toCInt()

public val RWF_NOAPPEND: CInt = 0x00000020.toCInt()

public val RWF_ATOMIC: CInt = 0x00000040.toCInt()

public val RWF_DONTCACHE: CInt = 0x00000080.toCInt()

// linux/ifLink.h
public val IFLA_UNSPEC: CUshort = 0u.toCUshort()

public val IFLA_ADDRESS: CUshort = 1u.toCUshort()

public val IFLA_BROADCAST: CUshort = 2u.toCUshort()

public val IFLA_IFNAME: CUshort = 3u.toCUshort()

public val IFLA_MTU: CUshort = 4u.toCUshort()

public val IFLA_LINK: CUshort = 5u.toCUshort()

public val IFLA_QDISC: CUshort = 6u.toCUshort()

public val IFLA_STATS: CUshort = 7u.toCUshort()

public val IFLA_COST: CUshort = 8u.toCUshort()

public val IFLA_PRIORITY: CUshort = 9u.toCUshort()

public val IFLA_MASTER: CUshort = 10u.toCUshort()

public val IFLA_WIRELESS: CUshort = 11u.toCUshort()

public val IFLA_PROTINFO: CUshort = 12u.toCUshort()

public val IFLA_TXQLEN: CUshort = 13u.toCUshort()

public val IFLA_MAP: CUshort = 14u.toCUshort()

public val IFLA_WEIGHT: CUshort = 15u.toCUshort()

public val IFLA_OPERSTATE: CUshort = 16u.toCUshort()

public val IFLA_LINKMODE: CUshort = 17u.toCUshort()

public val IFLA_LINKINFO: CUshort = 18u.toCUshort()

public val IFLA_NET_NS_PID: CUshort = 19u.toCUshort()

public val IFLA_IFALIAS: CUshort = 20u.toCUshort()

public val IFLA_NUM_VF: CUshort = 21u.toCUshort()

public val IFLA_VFINFO_LIST: CUshort = 22u.toCUshort()

public val IFLA_STATS64: CUshort = 23u.toCUshort()

public val IFLA_VF_PORTS: CUshort = 24u.toCUshort()

public val IFLA_PORT_SELF: CUshort = 25u.toCUshort()

public val IFLA_AF_SPEC: CUshort = 26u.toCUshort()

public val IFLA_GROUP: CUshort = 27u.toCUshort()

public val IFLA_NET_NS_FD: CUshort = 28u.toCUshort()

public val IFLA_EXT_MASK: CUshort = 29u.toCUshort()

public val IFLA_PROMISCUITY: CUshort = 30u.toCUshort()

public val IFLA_NUM_TX_QUEUES: CUshort = 31u.toCUshort()

public val IFLA_NUM_RX_QUEUES: CUshort = 32u.toCUshort()

public val IFLA_CARRIER: CUshort = 33u.toCUshort()

public val IFLA_PHYS_PORT_ID: CUshort = 34u.toCUshort()

public val IFLA_CARRIER_CHANGES: CUshort = 35u.toCUshort()

public val IFLA_PHYS_SWITCH_ID: CUshort = 36u.toCUshort()

public val IFLA_LINK_NETNSID: CUshort = 37u.toCUshort()

public val IFLA_PHYS_PORT_NAME: CUshort = 38u.toCUshort()

public val IFLA_PROTO_DOWN: CUshort = 39u.toCUshort()

public val IFLA_GSO_MAX_SEGS: CUshort = 40u.toCUshort()

public val IFLA_GSO_MAX_SIZE: CUshort = 41u.toCUshort()

public val IFLA_PAD: CUshort = 42u.toCUshort()

public val IFLA_XDP: CUshort = 43u.toCUshort()

public val IFLA_EVENT: CUshort = 44u.toCUshort()

public val IFLA_NEW_NETNSID: CUshort = 45u.toCUshort()

public val IFLA_IF_NETNSID: CUshort = 46u.toCUshort()

public val IFLA_TARGET_NETNSID: CUshort = IFLA_IF_NETNSID

public val IFLA_CARRIER_UP_COUNT: CUshort = 47u.toCUshort()

public val IFLA_CARRIER_DOWN_COUNT: CUshort = 48u.toCUshort()

public val IFLA_NEW_IFINDEX: CUshort = 49u.toCUshort()

public val IFLA_MIN_MTU: CUshort = 50u.toCUshort()

public val IFLA_MAX_MTU: CUshort = 51u.toCUshort()

public val IFLA_PROP_LIST: CUshort = 52u.toCUshort()

public val IFLA_ALT_IFNAME: CUshort = 53u.toCUshort()

public val IFLA_PERM_ADDRESS: CUshort = 54u.toCUshort()

public val IFLA_PROTO_DOWN_REASON: CUshort = 55u.toCUshort()

public val IFLA_PARENT_DEV_NAME: CUshort = 56u.toCUshort()

public val IFLA_PARENT_DEV_BUS_NAME: CUshort = 57u.toCUshort()

public val IFLA_GRO_MAX_SIZE: CUshort = 58u.toCUshort()

public val IFLA_TSO_MAX_SIZE: CUshort = 59u.toCUshort()

public val IFLA_TSO_MAX_SEGS: CUshort = 60u.toCUshort()

public val IFLA_ALLMULTI: CUshort = 61u.toCUshort()

public val IFLA_INFO_UNSPEC: CUshort = 0u.toCUshort()

public val IFLA_INFO_KIND: CUshort = 1u.toCUshort()

public val IFLA_INFO_DATA: CUshort = 2u.toCUshort()

public val IFLA_INFO_XSTATS: CUshort = 3u.toCUshort()

public val IFLA_INFO_SLAVE_KIND: CUshort = 4u.toCUshort()

public val IFLA_INFO_SLAVE_DATA: CUshort = 5u.toCUshort()

// Since Linux 3.1
public val SEEK_DATA: CInt = 3.toCInt()

public val SEEK_HOLE: CInt = 4.toCInt()

// linux/mempolicy.h
public val MPOL_DEFAULT: CInt = 0.toCInt()

public val MPOL_PREFERRED: CInt = 1.toCInt()

public val MPOL_BIND: CInt = 2.toCInt()

public val MPOL_INTERLEAVE: CInt = 3.toCInt()

public val MPOL_LOCAL: CInt = 4.toCInt()

public val MPOL_F_NUMA_BALANCING: CInt = 1.toCInt() shl 13

public val MPOL_F_RELATIVE_NODES: CInt = 1.toCInt() shl 14

public val MPOL_F_STATIC_NODES: CInt = 1.toCInt() shl 15

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(size = MutableList(SIZEOF_PTHREAD_MUTEX_T.toIndex()) { 0.toCChar() })

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(size = UByteArray(SIZEOF_PTHREAD_COND_T.toIndex()) { 0u.toUByte() })

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(size = UByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex()) { 0u.toUByte() })

public val RENAME_NOREPLACE: CUint = 1u.toCUint()

public val RENAME_EXCHANGE: CUint = 2u.toCUint()

public val RENAME_WHITEOUT: CUint = 4u.toCUint()

public val MSG_STAT: CInt = 11.toCInt() or (IPC_STAT and 0x100.toCInt())

public val MSG_INFO: CInt = 12.toCInt()

public val MSG_NOTIFICATION: CInt = 0x8000.toCInt()

public val MSG_NOERROR: CInt = 4096.toCInt()

public val MSG_EXCEPT: CInt = 8192.toCInt()

public val MSG_ZEROCOPY: CInt = 0x4000000.toCInt()

public val SEM_UNDO: CInt = 0x1000.toCInt()

public val GETPID: CInt = 11.toCInt()

public val GETVAL: CInt = 12.toCInt()

public val GETALL: CInt = 13.toCInt()

public val GETNCNT: CInt = 14.toCInt()

public val GETZCNT: CInt = 15.toCInt()

public val SETVAL: CInt = 16.toCInt()

public val SETALL: CInt = 17.toCInt()

public val SEM_STAT: CInt = 18.toCInt() or (IPC_STAT and 0x100.toCInt())

public val SEM_INFO: CInt = 19.toCInt()

public val SEM_STAT_ANY: CInt = 20.toCInt() or (IPC_STAT and 0x100.toCInt())

public val QFMT_VFS_OLD: CInt = 1.toCInt()

public val QFMT_VFS_V0: CInt = 2.toCInt()

public val QFMT_VFS_V1: CInt = 4.toCInt()

public val EFD_SEMAPHORE: CInt = 0x1.toCInt()

public val RB_AUTOBOOT: CInt = (0x01234567u.toInt()).toCInt()

public val RB_HALT_SYSTEM: CInt = (0xcdef0123u.toInt()).toCInt()

public val RB_ENABLE_CAD: CInt = (0x89abcdefu.toInt()).toCInt()

public val RB_DISABLE_CAD: CInt = (0x00000000u.toInt()).toCInt()

public val RB_POWER_OFF: CInt = (0x4321fedcu.toInt()).toCInt()

public val RB_SW_SUSPEND: CInt = (0xd000fce2u.toInt()).toCInt()

public val RB_KEXEC: CInt = (0x45584543u.toInt()).toCInt()

public val SYNC_FILE_RANGE_WAIT_BEFORE: CUint = 1u.toCUint()

public val SYNC_FILE_RANGE_WRITE: CUint = 2u.toCUint()

public val SYNC_FILE_RANGE_WAIT_AFTER: CUint = 4u.toCUint()

public val MREMAP_MAYMOVE: CInt = 1.toCInt()

public val MREMAP_FIXED: CInt = 2.toCInt()

public val MREMAP_DONTUNMAP: CInt = 4.toCInt()

// linux/nsfs.h
public val NSIO: CUint = 0xb7u.toCUint()

public val MNT_NS_INFO_SIZE_VER0: Ioctl = 16u.toCUlong()

// linux/pidfd.h
public val PIDFD_NONBLOCK: CUint = O_NONBLOCK.toInt().toCUint()

public val PIDFD_THREAD: CUint = O_EXCL.toInt().toCUint()

public val PIDFD_SIGNAL_THREAD: CUint = 1u.toCUint() shl 0

public val PIDFD_SIGNAL_THREAD_GROUP: CUint = 1u.toCUint() shl 1

public val PIDFD_SIGNAL_PROCESS_GROUP: CUint = 1u.toCUint() shl 2

public val PIDFD_INFO_PID: CUint = 1u.toCUint() shl 0

public val PIDFD_INFO_CREDS: CUint = 1u.toCUint() shl 1

public val PIDFD_INFO_CGROUPID: CUint = 1u.toCUint() shl 2

public val PIDFD_INFO_EXIT: CUint = 1u.toCUint() shl 3

public val PIDFD_INFO_SIZE_VER0: CUint = 64u.toCUint()

public val PIDFS_IOCTL_MAGIC: CUint = 0xFFu.toCUint()

public val PR_SET_MDWE: CInt = 65.toCInt()

public val PR_GET_MDWE: CInt = 66.toCInt()

public val PR_MDWE_REFUSE_EXEC_GAIN: CUint = 1u.toCUint() shl 0

public val PR_MDWE_NO_INHERIT: CUint = 1u.toCUint() shl 1

public val GRND_NONBLOCK: CUint = 0x0001u.toCUint()

public val GRND_RANDOM: CUint = 0x0002u.toCUint()

public val GRND_INSECURE: CUint = 0x0004u.toCUint()

// <linux/seccomp.h>
public val SECCOMP_MODE_DISABLED: CUint = 0u.toCUint()

public val SECCOMP_MODE_STRICT: CUint = 1u.toCUint()

public val SECCOMP_MODE_FILTER: CUint = 2u.toCUint()

public val SECCOMP_SET_MODE_STRICT: CUint = 0u.toCUint()

public val SECCOMP_SET_MODE_FILTER: CUint = 1u.toCUint()

public val SECCOMP_GET_ACTION_AVAIL: CUint = 2u.toCUint()

public val SECCOMP_GET_NOTIF_SIZES: CUint = 3u.toCUint()

public val SECCOMP_FILTER_FLAG_TSYNC: CUlong = 1u.toCUlong() shl 0

public val SECCOMP_FILTER_FLAG_LOG: CUlong = 1u.toCUlong() shl 1

public val SECCOMP_FILTER_FLAG_SPEC_ALLOW: CUlong = 1u.toCUlong() shl 2

public val SECCOMP_FILTER_FLAG_NEW_LISTENER: CUlong = 1u.toCUlong() shl 3

public val SECCOMP_FILTER_FLAG_TSYNC_ESRCH: CUlong = 1u.toCUlong() shl 4

public val SECCOMP_FILTER_FLAG_WAIT_KILLABLE_RECV: CUlong = 1u.toCUlong() shl 5

public val SECCOMP_RET_KILL_PROCESS: CUint = 0x80000000u.toCUint()

public val SECCOMP_RET_KILL_THREAD: CUint = 0x00000000u.toCUint()

public val SECCOMP_RET_KILL: CUint = SECCOMP_RET_KILL_THREAD

public val SECCOMP_RET_TRAP: CUint = 0x00030000u.toCUint()

public val SECCOMP_RET_ERRNO: CUint = 0x00050000u.toCUint()

public val SECCOMP_RET_USER_NOTIF: CUint = 0x7fc00000u.toCUint()

public val SECCOMP_RET_TRACE: CUint = 0x7ff00000u.toCUint()

public val SECCOMP_RET_LOG: CUint = 0x7ffc0000u.toCUint()

public val SECCOMP_RET_ALLOW: CUint = 0x7fff0000u.toCUint()

public val SECCOMP_RET_ACTION_FULL: CUint = 0xffff0000u.toCUint()

public val SECCOMP_RET_ACTION: CUint = 0x7fff0000u.toCUint()

public val SECCOMP_RET_DATA: CUint = 0x0000ffffu.toCUint()

public val SECCOMP_USER_NOTIF_FLAG_CONTINUE: CUlong = 1u.toCUlong()

public val SECCOMP_ADDFD_FLAG_SETFD: CUlong = 1u.toCUlong()

public val SECCOMP_ADDFD_FLAG_SEND: CUlong = 2u.toCUlong()

public val TFD_CLOEXEC: CInt = O_CLOEXEC

public val TFD_NONBLOCK: CInt = O_NONBLOCK

public val TFD_TIMER_ABSTIME: CInt = 1.toCInt()

public val TFD_TIMER_CANCEL_ON_SET: CInt = 2.toCInt()

public val FALLOC_FL_KEEP_SIZE: CInt = 0x01.toCInt()

public val FALLOC_FL_PUNCH_HOLE: CInt = 0x02.toCInt()

public val FALLOC_FL_COLLAPSE_RANGE: CInt = 0x08.toCInt()

public val FALLOC_FL_ZERO_RANGE: CInt = 0x10.toCInt()

public val FALLOC_FL_INSERT_RANGE: CInt = 0x20.toCInt()

public val FALLOC_FL_UNSHARE_RANGE: CInt = 0x40.toCInt()

public val ENOATTR: CInt = ENODATA

public val SO_ORIGINAL_DST: CInt = 80.toCInt()

public val IP_RECVFRAGSIZE: CInt = 25.toCInt()

public val IPV6_FLOWINFO: CInt = 11.toCInt()

public val IPV6_FLOWLABEL_MGR: CInt = 32.toCInt()

public val IPV6_FLOWINFO_SEND: CInt = 33.toCInt()

public val IPV6_RECVFRAGSIZE: CInt = 77.toCInt()

public val IPV6_FREEBIND: CInt = 78.toCInt()

public val IPV6_FLOWINFO_FLOWLABEL: CInt = 0x000fffff.toCInt()

public val IPV6_FLOWINFO_PRIORITY: CInt = 0x0ff00000.toCInt()

// SO_MEMINFO offsets
public val SK_MEMINFO_RMEM_ALLOC: CInt = 0.toCInt()

public val SK_MEMINFO_RCVBUF: CInt = 1.toCInt()

public val SK_MEMINFO_WMEM_ALLOC: CInt = 2.toCInt()

public val SK_MEMINFO_SNDBUF: CInt = 3.toCInt()

public val SK_MEMINFO_FWD_ALLOC: CInt = 4.toCInt()

public val SK_MEMINFO_WMEM_QUEUED: CInt = 5.toCInt()

public val SK_MEMINFO_OPTMEM: CInt = 6.toCInt()

public val SK_MEMINFO_BACKLOG: CInt = 7.toCInt()

public val SK_MEMINFO_DROPS: CInt = 8.toCInt()

// linux/closeRange.h
public val CLOSE_RANGE_UNSHARE: CUint = 1u.toCUint() shl 1

public val CLOSE_RANGE_CLOEXEC: CUint = 1u.toCUint() shl 2

// linux/filter.h
public val SKF_AD_OFF: CInt = -0x1000.toCInt()

public val SKF_AD_PROTOCOL: CInt = 0.toCInt()

public val SKF_AD_PKTTYPE: CInt = 4.toCInt()

public val SKF_AD_IFINDEX: CInt = 8.toCInt()

public val SKF_AD_NLATTR: CInt = 12.toCInt()

public val SKF_AD_NLATTR_NEST: CInt = 16.toCInt()

public val SKF_AD_MARK: CInt = 20.toCInt()

public val SKF_AD_QUEUE: CInt = 24.toCInt()

public val SKF_AD_HATYPE: CInt = 28.toCInt()

public val SKF_AD_RXHASH: CInt = 32.toCInt()

public val SKF_AD_CPU: CInt = 36.toCInt()

public val SKF_AD_ALU_XOR_X: CInt = 40.toCInt()

public val SKF_AD_VLAN_TAG: CInt = 44.toCInt()

public val SKF_AD_VLAN_TAG_PRESENT: CInt = 48.toCInt()

public val SKF_AD_PAY_OFFSET: CInt = 52.toCInt()

public val SKF_AD_RANDOM: CInt = 56.toCInt()

public val SKF_AD_VLAN_TPID: CInt = 60.toCInt()

public val SKF_AD_MAX: CInt = 64.toCInt()

public val SKF_NET_OFF: CInt = -0x100000.toCInt()

public val SKF_LL_OFF: CInt = -0x200000.toCInt()

public val BPF_NET_OFF: CInt = SKF_NET_OFF

public val BPF_LL_OFF: CInt = SKF_LL_OFF

public val BPF_MEMWORDS: CInt = 16.toCInt()

public val BPF_MAXINSNS: CInt = 4096.toCInt()

// linux/bpfCommon.h
public val BPF_LD: U32 = 0x00u.toCUint()

public val BPF_LDX: U32 = 0x01u.toCUint()

public val BPF_ST: U32 = 0x02u.toCUint()

public val BPF_STX: U32 = 0x03u.toCUint()

public val BPF_ALU: U32 = 0x04u.toCUint()

public val BPF_JMP: U32 = 0x05u.toCUint()

public val BPF_RET: U32 = 0x06u.toCUint()

public val BPF_MISC: U32 = 0x07u.toCUint()

public val BPF_W: U32 = 0x00u.toCUint()

public val BPF_H: U32 = 0x08u.toCUint()

public val BPF_B: U32 = 0x10u.toCUint()

public val BPF_IMM: U32 = 0x00u.toCUint()

public val BPF_ABS: U32 = 0x20u.toCUint()

public val BPF_IND: U32 = 0x40u.toCUint()

public val BPF_MEM: U32 = 0x60u.toCUint()

public val BPF_LEN: U32 = 0x80u.toCUint()

public val BPF_MSH: U32 = 0xa0u.toCUint()

public val BPF_ADD: U32 = 0x00u.toCUint()

public val BPF_SUB: U32 = 0x10u.toCUint()

public val BPF_MUL: U32 = 0x20u.toCUint()

public val BPF_DIV: U32 = 0x30u.toCUint()

public val BPF_OR: U32 = 0x40u.toCUint()

public val BPF_AND: U32 = 0x50u.toCUint()

public val BPF_LSH: U32 = 0x60u.toCUint()

public val BPF_RSH: U32 = 0x70u.toCUint()

public val BPF_NEG: U32 = 0x80u.toCUint()

public val BPF_MOD: U32 = 0x90u.toCUint()

public val BPF_XOR: U32 = 0xa0u.toCUint()

public val BPF_JA: U32 = 0x00u.toCUint()

public val BPF_JEQ: U32 = 0x10u.toCUint()

public val BPF_JGT: U32 = 0x20u.toCUint()

public val BPF_JGE: U32 = 0x30u.toCUint()

public val BPF_JSET: U32 = 0x40u.toCUint()

public val BPF_K: U32 = 0x00u.toCUint()

public val BPF_X: U32 = 0x08u.toCUint()

// linux/filter.h
public val BPF_A: U32 = 0x10u.toCUint()

public val BPF_TAX: U32 = 0x00u.toCUint()

public val BPF_TXA: U32 = 0x80u.toCUint()

// linux/openat2.h
public val RESOLVE_NO_XDEV: U64 = 0x01u.toCUlonglong()

public val RESOLVE_NO_MAGICLINKS: U64 = 0x02u.toCUlonglong()

public val RESOLVE_NO_SYMLINKS: U64 = 0x04u.toCUlonglong()

public val RESOLVE_BENEATH: U64 = 0x08u.toCUlonglong()

public val RESOLVE_IN_ROOT: U64 = 0x10u.toCUlonglong()

public val RESOLVE_CACHED: U64 = 0x20u.toCUlonglong()

// linux/ifEther.h
public val ETH_ALEN: CInt = 6.toCInt()

public val ETH_HLEN: CInt = 14.toCInt()

public val ETH_ZLEN: CInt = 60.toCInt()

public val ETH_DATA_LEN: CInt = 1500.toCInt()

public val ETH_FRAME_LEN: CInt = 1514.toCInt()

public val ETH_FCS_LEN: CInt = 4.toCInt()

// These are the defined Ethernet Protocol ID's.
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

public val ETH_P_MACSEC: CInt = 0x88E5.toCInt()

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

// Non DIX types. Won't clash for 1500 types.
public val ETH_P_802_3: CInt = 0x0001.toCInt()

public val ETH_P_AX25: CInt = 0x0002.toCInt()

public val ETH_P_ALL: CInt = 0x0003.toCInt()

public val ETH_P_802_2: CInt = 0x0004.toCInt()

public val ETH_P_SNAP: CInt = 0x0005.toCInt()

public val ETH_P_DDCMP: CInt = 0x0006.toCInt()

public val ETH_P_WAN_PPP: CInt = 0x0007.toCInt()

public val ETH_P_PPP_MP: CInt = 0x0008.toCInt()

public val ETH_P_LOCALTALK: CInt = 0x0009.toCInt()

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

// DIFF(main): changed to `cShort` in f62eb023ab
public val POSIX_SPAWN_RESETIDS: CInt = 0x01.toCInt()

public val POSIX_SPAWN_SETPGROUP: CInt = 0x02.toCInt()

public val POSIX_SPAWN_SETSIGDEF: CInt = 0x04.toCInt()

public val POSIX_SPAWN_SETSIGMASK: CInt = 0x08.toCInt()

public val POSIX_SPAWN_SETSCHEDPARAM: CInt = 0x10.toCInt()

public val POSIX_SPAWN_SETSCHEDULER: CInt = 0x20.toCInt()

// linux/netfilter/nfnetlink.h
public val NFNLGRP_NONE: CInt = 0.toCInt()

public val NFNLGRP_CONNTRACK_NEW: CInt = 1.toCInt()

public val NFNLGRP_CONNTRACK_UPDATE: CInt = 2.toCInt()

public val NFNLGRP_CONNTRACK_DESTROY: CInt = 3.toCInt()

public val NFNLGRP_CONNTRACK_EXP_NEW: CInt = 4.toCInt()

public val NFNLGRP_CONNTRACK_EXP_UPDATE: CInt = 5.toCInt()

public val NFNLGRP_CONNTRACK_EXP_DESTROY: CInt = 6.toCInt()

public val NFNLGRP_NFTABLES: CInt = 7.toCInt()

public val NFNLGRP_ACCT_QUOTA: CInt = 8.toCInt()

public val NFNLGRP_NFTRACE: CInt = 9.toCInt()

public val NFNETLINK_V0: CInt = 0.toCInt()

public val NFNL_SUBSYS_NONE: CInt = 0.toCInt()

public val NFNL_SUBSYS_CTNETLINK: CInt = 1.toCInt()

public val NFNL_SUBSYS_CTNETLINK_EXP: CInt = 2.toCInt()

public val NFNL_SUBSYS_QUEUE: CInt = 3.toCInt()

public val NFNL_SUBSYS_ULOG: CInt = 4.toCInt()

public val NFNL_SUBSYS_OSF: CInt = 5.toCInt()

public val NFNL_SUBSYS_IPSET: CInt = 6.toCInt()

public val NFNL_SUBSYS_ACCT: CInt = 7.toCInt()

public val NFNL_SUBSYS_CTNETLINK_TIMEOUT: CInt = 8.toCInt()

public val NFNL_SUBSYS_CTHELPER: CInt = 9.toCInt()

public val NFNL_SUBSYS_NFTABLES: CInt = 10.toCInt()

public val NFNL_SUBSYS_NFT_COMPAT: CInt = 11.toCInt()

public val NFNL_SUBSYS_HOOK: CInt = 12.toCInt()

public val NFNL_SUBSYS_COUNT: CInt = 13.toCInt()

public val NFNL_MSG_BATCH_BEGIN: CInt = NLMSG_MIN_TYPE

public val NFNL_MSG_BATCH_END: CInt = NLMSG_MIN_TYPE + 1.toCInt()

public val NFNL_BATCH_UNSPEC: CInt = 0.toCInt()

public val NFNL_BATCH_GENID: CInt = 1.toCInt()

// linux/netfilter/nfnetlinkLog.h
public val NFULNL_MSG_PACKET: CInt = 0.toCInt()

public val NFULNL_MSG_CONFIG: CInt = 1.toCInt()

public val NFULA_VLAN_UNSPEC: CInt = 0.toCInt()

public val NFULA_VLAN_PROTO: CInt = 1.toCInt()

public val NFULA_VLAN_TCI: CInt = 2.toCInt()

public val NFULA_UNSPEC: CInt = 0.toCInt()

public val NFULA_PACKET_HDR: CInt = 1.toCInt()

public val NFULA_MARK: CInt = 2.toCInt()

public val NFULA_TIMESTAMP: CInt = 3.toCInt()

public val NFULA_IFINDEX_INDEV: CInt = 4.toCInt()

public val NFULA_IFINDEX_OUTDEV: CInt = 5.toCInt()

public val NFULA_IFINDEX_PHYSINDEV: CInt = 6.toCInt()

public val NFULA_IFINDEX_PHYSOUTDEV: CInt = 7.toCInt()

public val NFULA_HWADDR: CInt = 8.toCInt()

public val NFULA_PAYLOAD: CInt = 9.toCInt()

public val NFULA_PREFIX: CInt = 10.toCInt()

public val NFULA_UID: CInt = 11.toCInt()

public val NFULA_SEQ: CInt = 12.toCInt()

public val NFULA_SEQ_GLOBAL: CInt = 13.toCInt()

public val NFULA_GID: CInt = 14.toCInt()

public val NFULA_HWTYPE: CInt = 15.toCInt()

public val NFULA_HWHEADER: CInt = 16.toCInt()

public val NFULA_HWLEN: CInt = 17.toCInt()

public val NFULA_CT: CInt = 18.toCInt()

public val NFULA_CT_INFO: CInt = 19.toCInt()

public val NFULA_VLAN: CInt = 20.toCInt()

public val NFULA_L2HDR: CInt = 21.toCInt()

public val NFULNL_CFG_CMD_NONE: CInt = 0.toCInt()

public val NFULNL_CFG_CMD_BIND: CInt = 1.toCInt()

public val NFULNL_CFG_CMD_UNBIND: CInt = 2.toCInt()

public val NFULNL_CFG_CMD_PF_BIND: CInt = 3.toCInt()

public val NFULNL_CFG_CMD_PF_UNBIND: CInt = 4.toCInt()

public val NFULA_CFG_UNSPEC: CInt = 0.toCInt()

public val NFULA_CFG_CMD: CInt = 1.toCInt()

public val NFULA_CFG_MODE: CInt = 2.toCInt()

public val NFULA_CFG_NLBUFSIZ: CInt = 3.toCInt()

public val NFULA_CFG_TIMEOUT: CInt = 4.toCInt()

public val NFULA_CFG_QTHRESH: CInt = 5.toCInt()

public val NFULA_CFG_FLAGS: CInt = 6.toCInt()

public val NFULNL_COPY_NONE: CInt = 0x00.toCInt()

public val NFULNL_COPY_META: CInt = 0x01.toCInt()

public val NFULNL_COPY_PACKET: CInt = 0x02.toCInt()

public val NFULNL_CFG_F_SEQ: CInt = 0x0001.toCInt()

public val NFULNL_CFG_F_SEQ_GLOBAL: CInt = 0x0002.toCInt()

public val NFULNL_CFG_F_CONNTRACK: CInt = 0x0004.toCInt()

// linux/netfilter/nfnetlinkQueue.h
public val NFQNL_MSG_PACKET: CInt = 0.toCInt()

public val NFQNL_MSG_VERDICT: CInt = 1.toCInt()

public val NFQNL_MSG_CONFIG: CInt = 2.toCInt()

public val NFQNL_MSG_VERDICT_BATCH: CInt = 3.toCInt()

public val NFQA_UNSPEC: CInt = 0.toCInt()

public val NFQA_PACKET_HDR: CInt = 1.toCInt()

public val NFQA_VERDICT_HDR: CInt = 2.toCInt()

public val NFQA_MARK: CInt = 3.toCInt()

public val NFQA_TIMESTAMP: CInt = 4.toCInt()

public val NFQA_IFINDEX_INDEV: CInt = 5.toCInt()

public val NFQA_IFINDEX_OUTDEV: CInt = 6.toCInt()

public val NFQA_IFINDEX_PHYSINDEV: CInt = 7.toCInt()

public val NFQA_IFINDEX_PHYSOUTDEV: CInt = 8.toCInt()

public val NFQA_HWADDR: CInt = 9.toCInt()

public val NFQA_PAYLOAD: CInt = 10.toCInt()

public val NFQA_CT: CInt = 11.toCInt()

public val NFQA_CT_INFO: CInt = 12.toCInt()

public val NFQA_CAP_LEN: CInt = 13.toCInt()

public val NFQA_SKB_INFO: CInt = 14.toCInt()

public val NFQA_EXP: CInt = 15.toCInt()

public val NFQA_UID: CInt = 16.toCInt()

public val NFQA_GID: CInt = 17.toCInt()

public val NFQA_SECCTX: CInt = 18.toCInt()

public val NFQA_VLAN: CInt = 19.toCInt()

public val NFQA_L2HDR: CInt = 20.toCInt()

public val NFQA_PRIORITY: CInt = 21.toCInt()

public val NFQA_VLAN_UNSPEC: CInt = 0.toCInt()

public val NFQA_VLAN_PROTO: CInt = 1.toCInt()

public val NFQA_VLAN_TCI: CInt = 2.toCInt()

public val NFQNL_CFG_CMD_NONE: CInt = 0.toCInt()

public val NFQNL_CFG_CMD_BIND: CInt = 1.toCInt()

public val NFQNL_CFG_CMD_UNBIND: CInt = 2.toCInt()

public val NFQNL_CFG_CMD_PF_BIND: CInt = 3.toCInt()

public val NFQNL_CFG_CMD_PF_UNBIND: CInt = 4.toCInt()

public val NFQNL_COPY_NONE: CInt = 0.toCInt()

public val NFQNL_COPY_META: CInt = 1.toCInt()

public val NFQNL_COPY_PACKET: CInt = 2.toCInt()

public val NFQA_CFG_UNSPEC: CInt = 0.toCInt()

public val NFQA_CFG_CMD: CInt = 1.toCInt()

public val NFQA_CFG_PARAMS: CInt = 2.toCInt()

public val NFQA_CFG_QUEUE_MAXLEN: CInt = 3.toCInt()

public val NFQA_CFG_MASK: CInt = 4.toCInt()

public val NFQA_CFG_FLAGS: CInt = 5.toCInt()

public val NFQA_CFG_F_FAIL_OPEN: CInt = 0x0001.toCInt()

public val NFQA_CFG_F_CONNTRACK: CInt = 0x0002.toCInt()

public val NFQA_CFG_F_GSO: CInt = 0x0004.toCInt()

public val NFQA_CFG_F_UID_GID: CInt = 0x0008.toCInt()

public val NFQA_CFG_F_SECCTX: CInt = 0x0010.toCInt()

public val NFQA_CFG_F_MAX: CInt = 0x0020.toCInt()

public val NFQA_SKB_CSUMNOTREADY: CInt = 0x0001.toCInt()

public val NFQA_SKB_GSO: CInt = 0x0002.toCInt()

public val NFQA_SKB_CSUM_NOTVERIFIED: CInt = 0x0004.toCInt()

// linux/genetlink.h
public val GENL_NAMSIZ: CInt = 16.toCInt()

public val GENL_MIN_ID: CInt = NLMSG_MIN_TYPE

public val GENL_MAX_ID: CInt = 1023.toCInt()

public val GENL_ADMIN_PERM: CInt = 0x01.toCInt()

public val GENL_CMD_CAP_DO: CInt = 0x02.toCInt()

public val GENL_CMD_CAP_DUMP: CInt = 0x04.toCInt()

public val GENL_CMD_CAP_HASPOL: CInt = 0x08.toCInt()

public val GENL_ID_CTRL: CInt = NLMSG_MIN_TYPE

public val CTRL_CMD_UNSPEC: CInt = 0.toCInt()

public val CTRL_CMD_NEWFAMILY: CInt = 1.toCInt()

public val CTRL_CMD_DELFAMILY: CInt = 2.toCInt()

public val CTRL_CMD_GETFAMILY: CInt = 3.toCInt()

public val CTRL_CMD_NEWOPS: CInt = 4.toCInt()

public val CTRL_CMD_DELOPS: CInt = 5.toCInt()

public val CTRL_CMD_GETOPS: CInt = 6.toCInt()

public val CTRL_CMD_NEWMCAST_GRP: CInt = 7.toCInt()

public val CTRL_CMD_DELMCAST_GRP: CInt = 8.toCInt()

public val CTRL_CMD_GETMCAST_GRP: CInt = 9.toCInt()

public val CTRL_ATTR_UNSPEC: CInt = 0.toCInt()

public val CTRL_ATTR_FAMILY_ID: CInt = 1.toCInt()

public val CTRL_ATTR_FAMILY_NAME: CInt = 2.toCInt()

public val CTRL_ATTR_VERSION: CInt = 3.toCInt()

public val CTRL_ATTR_HDRSIZE: CInt = 4.toCInt()

public val CTRL_ATTR_MAXATTR: CInt = 5.toCInt()

public val CTRL_ATTR_OPS: CInt = 6.toCInt()

public val CTRL_ATTR_MCAST_GROUPS: CInt = 7.toCInt()

public val CTRL_ATTR_OP_UNSPEC: CInt = 0.toCInt()

public val CTRL_ATTR_OP_ID: CInt = 1.toCInt()

public val CTRL_ATTR_OP_FLAGS: CInt = 2.toCInt()

public val CTRL_ATTR_MCAST_GRP_UNSPEC: CInt = 0.toCInt()

public val CTRL_ATTR_MCAST_GRP_NAME: CInt = 1.toCInt()

public val CTRL_ATTR_MCAST_GRP_ID: CInt = 2.toCInt()

public val PACKET_FANOUT: CInt = 18.toCInt()

public val PACKET_TX_HAS_OFF: CInt = 19.toCInt()

public val PACKET_QDISC_BYPASS: CInt = 20.toCInt()

public val PACKET_ROLLOVER_STATS: CInt = 21.toCInt()

public val PACKET_FANOUT_DATA: CInt = 22.toCInt()

public val PACKET_IGNORE_OUTGOING: CInt = 23.toCInt()

public val PACKET_VNET_HDR_SZ: CInt = 24.toCInt()

public val PACKET_FANOUT_HASH: CUint = 0u.toCUint()

public val PACKET_FANOUT_LB: CUint = 1u.toCUint()

public val PACKET_FANOUT_CPU: CUint = 2u.toCUint()

public val PACKET_FANOUT_ROLLOVER: CUint = 3u.toCUint()

public val PACKET_FANOUT_RND: CUint = 4u.toCUint()

public val PACKET_FANOUT_QM: CUint = 5u.toCUint()

public val PACKET_FANOUT_CBPF: CUint = 6u.toCUint()

public val PACKET_FANOUT_EBPF: CUint = 7u.toCUint()

public val PACKET_FANOUT_FLAG_ROLLOVER: CUint = 0x1000u.toCUint()

public val PACKET_FANOUT_FLAG_UNIQUEID: CUint = 0x2000u.toCUint()

public val PACKET_FANOUT_FLAG_IGNORE_OUTGOING: CUint = 0x4000u.toCUint()

public val PACKET_FANOUT_FLAG_DEFRAG: CUint = 0x8000u.toCUint()

public val TP_STATUS_KERNEL: U32 = 0u.toCUint()

public val TP_STATUS_USER: U32 = 1u.toCUint() shl 0

public val TP_STATUS_COPY: U32 = 1u.toCUint() shl 1

public val TP_STATUS_LOSING: U32 = 1u.toCUint() shl 2

public val TP_STATUS_CSUMNOTREADY: U32 = 1u.toCUint() shl 3

public val TP_STATUS_VLAN_VALID: U32 = 1u.toCUint() shl 4

public val TP_STATUS_BLK_TMO: U32 = 1u.toCUint() shl 5

public val TP_STATUS_VLAN_TPID_VALID: U32 = 1u.toCUint() shl 6

public val TP_STATUS_CSUM_VALID: U32 = 1u.toCUint() shl 7

public val TP_STATUS_AVAILABLE: U32 = 0u.toCUint()

public val TP_STATUS_SEND_REQUEST: U32 = 1u.toCUint() shl 0

public val TP_STATUS_SENDING: U32 = 1u.toCUint() shl 1

public val TP_STATUS_WRONG_FORMAT: U32 = 1u.toCUint() shl 2

public val TP_STATUS_TS_SOFTWARE: U32 = 1u.toCUint() shl 29

public val TP_STATUS_TS_SYS_HARDWARE: U32 = 1u.toCUint() shl 30

public val TP_STATUS_TS_RAW_HARDWARE: U32 = 1u.toCUint() shl 31

public val TP_FT_REQ_FILL_RXHASH: U32 = 1u.toCUint()

public val TPACKET_ALIGNMENT: Usize = 16u.toUsize()

// linux/netfilter.h
public val NF_DROP: CInt = 0.toCInt()

public val NF_ACCEPT: CInt = 1.toCInt()

public val NF_STOLEN: CInt = 2.toCInt()

public val NF_QUEUE: CInt = 3.toCInt()

public val NF_REPEAT: CInt = 4.toCInt()

public val NF_STOP: CInt = 5.toCInt()

public val NF_MAX_VERDICT: CInt = NF_STOP

public val NF_VERDICT_MASK: CInt = 0x000000ff.toCInt()

public val NF_VERDICT_FLAG_QUEUE_BYPASS: CInt = 0x00008000.toCInt()

public val NF_VERDICT_QMASK: CInt = 0xffff0000L.toCInt()

public val NF_VERDICT_QBITS: CInt = 16.toCInt()

public val NF_VERDICT_BITS: CInt = 16.toCInt()

public val NF_INET_PRE_ROUTING: CInt = 0.toCInt()

public val NF_INET_LOCAL_IN: CInt = 1.toCInt()

public val NF_INET_FORWARD: CInt = 2.toCInt()

public val NF_INET_LOCAL_OUT: CInt = 3.toCInt()

public val NF_INET_POST_ROUTING: CInt = 4.toCInt()

public val NF_INET_NUMHOOKS: CInt = 5.toCInt()

public val NF_INET_INGRESS: CInt = NF_INET_NUMHOOKS

public val NF_NETDEV_INGRESS: CInt = 0.toCInt()

public val NF_NETDEV_EGRESS: CInt = 1.toCInt()

public val NF_NETDEV_NUMHOOKS: CInt = 2.toCInt()

// Some NFPROTO are not compatible with musl and are defined in submodules.
public val NFPROTO_UNSPEC: CInt = 0.toCInt()

public val NFPROTO_INET: CInt = 1.toCInt()

public val NFPROTO_IPV4: CInt = 2.toCInt()

public val NFPROTO_ARP: CInt = 3.toCInt()

public val NFPROTO_NETDEV: CInt = 5.toCInt()

public val NFPROTO_BRIDGE: CInt = 7.toCInt()

public val NFPROTO_IPV6: CInt = 10.toCInt()

public val NFPROTO_DECNET: CInt = 12.toCInt()

public val NFPROTO_NUMPROTO: CInt = 13.toCInt()

// linux/netfilterArp.h
public val NF_ARP: CInt = 0.toCInt()

public val NF_ARP_IN: CInt = 0.toCInt()

public val NF_ARP_OUT: CInt = 1.toCInt()

public val NF_ARP_FORWARD: CInt = 2.toCInt()

public val NF_ARP_NUMHOOKS: CInt = 3.toCInt()

// linux/netfilterBridge.h
public val NF_BR_PRE_ROUTING: CInt = 0.toCInt()

public val NF_BR_LOCAL_IN: CInt = 1.toCInt()

public val NF_BR_FORWARD: CInt = 2.toCInt()

public val NF_BR_LOCAL_OUT: CInt = 3.toCInt()

public val NF_BR_POST_ROUTING: CInt = 4.toCInt()

public val NF_BR_BROUTING: CInt = 5.toCInt()

public val NF_BR_NUMHOOKS: CInt = 6.toCInt()

public val NF_BR_PRI_FIRST: CInt = INT_MIN

public val NF_BR_PRI_NAT_DST_BRIDGED: CInt = -300.toCInt()

public val NF_BR_PRI_FILTER_BRIDGED: CInt = -200.toCInt()

public val NF_BR_PRI_BRNF: CInt = 0.toCInt()

public val NF_BR_PRI_NAT_DST_OTHER: CInt = 100.toCInt()

public val NF_BR_PRI_FILTER_OTHER: CInt = 200.toCInt()

public val NF_BR_PRI_NAT_SRC: CInt = 300.toCInt()

public val NF_BR_PRI_LAST: CInt = INT_MAX

// linux/netfilterIpv4.h
public val NF_IP_PRE_ROUTING: CInt = 0.toCInt()

public val NF_IP_LOCAL_IN: CInt = 1.toCInt()

public val NF_IP_FORWARD: CInt = 2.toCInt()

public val NF_IP_LOCAL_OUT: CInt = 3.toCInt()

public val NF_IP_POST_ROUTING: CInt = 4.toCInt()

public val NF_IP_NUMHOOKS: CInt = 5.toCInt()

public val NF_IP_PRI_FIRST: CInt = INT_MIN

public val NF_IP_PRI_RAW_BEFORE_DEFRAG: CInt = -450.toCInt()

public val NF_IP_PRI_CONNTRACK_DEFRAG: CInt = -400.toCInt()

public val NF_IP_PRI_RAW: CInt = -300.toCInt()

public val NF_IP_PRI_SELINUX_FIRST: CInt = -225.toCInt()

public val NF_IP_PRI_CONNTRACK: CInt = -200.toCInt()

public val NF_IP_PRI_MANGLE: CInt = -150.toCInt()

public val NF_IP_PRI_NAT_DST: CInt = -100.toCInt()

public val NF_IP_PRI_FILTER: CInt = 0.toCInt()

public val NF_IP_PRI_SECURITY: CInt = 50.toCInt()

public val NF_IP_PRI_NAT_SRC: CInt = 100.toCInt()

public val NF_IP_PRI_SELINUX_LAST: CInt = 225.toCInt()

public val NF_IP_PRI_CONNTRACK_HELPER: CInt = 300.toCInt()

public val NF_IP_PRI_CONNTRACK_CONFIRM: CInt = INT_MAX

public val NF_IP_PRI_LAST: CInt = INT_MAX

// linux/netfilterIpv6.h
public val NF_IP6_PRE_ROUTING: CInt = 0.toCInt()

public val NF_IP6_LOCAL_IN: CInt = 1.toCInt()

public val NF_IP6_FORWARD: CInt = 2.toCInt()

public val NF_IP6_LOCAL_OUT: CInt = 3.toCInt()

public val NF_IP6_POST_ROUTING: CInt = 4.toCInt()

public val NF_IP6_NUMHOOKS: CInt = 5.toCInt()

public val NF_IP6_PRI_FIRST: CInt = INT_MIN

public val NF_IP6_PRI_RAW_BEFORE_DEFRAG: CInt = -450.toCInt()

public val NF_IP6_PRI_CONNTRACK_DEFRAG: CInt = -400.toCInt()

public val NF_IP6_PRI_RAW: CInt = -300.toCInt()

public val NF_IP6_PRI_SELINUX_FIRST: CInt = -225.toCInt()

public val NF_IP6_PRI_CONNTRACK: CInt = -200.toCInt()

public val NF_IP6_PRI_MANGLE: CInt = -150.toCInt()

public val NF_IP6_PRI_NAT_DST: CInt = -100.toCInt()

public val NF_IP6_PRI_FILTER: CInt = 0.toCInt()

public val NF_IP6_PRI_SECURITY: CInt = 50.toCInt()

public val NF_IP6_PRI_NAT_SRC: CInt = 100.toCInt()

public val NF_IP6_PRI_SELINUX_LAST: CInt = 225.toCInt()

public val NF_IP6_PRI_CONNTRACK_HELPER: CInt = 300.toCInt()

public val NF_IP6_PRI_LAST: CInt = INT_MAX

// linux/netfilterIpv6/ip6Tables.h
public val IP6T_SO_ORIGINAL_DST: CInt = 80.toCInt()

public val SIOCSHWTSTAMP: CUlong = 0x000089b0u.toCUlong()

public val SIOCGHWTSTAMP: CUlong = 0x000089b1u.toCUlong()

// wireless.h
public val WIRELESS_EXT: CUlong = 0x16u.toCUlong()

public val SIOCSIWCOMMIT: CUlong = 0x8B00u.toCUlong()

public val SIOCGIWNAME: CUlong = 0x8B01u.toCUlong()

public val SIOCSIWNWID: CUlong = 0x8B02u.toCUlong()

public val SIOCGIWNWID: CUlong = 0x8B03u.toCUlong()

public val SIOCSIWFREQ: CUlong = 0x8B04u.toCUlong()

public val SIOCGIWFREQ: CUlong = 0x8B05u.toCUlong()

public val SIOCSIWMODE: CUlong = 0x8B06u.toCUlong()

public val SIOCGIWMODE: CUlong = 0x8B07u.toCUlong()

public val SIOCSIWSENS: CUlong = 0x8B08u.toCUlong()

public val SIOCGIWSENS: CUlong = 0x8B09u.toCUlong()

public val SIOCSIWRANGE: CUlong = 0x8B0Au.toCUlong()

public val SIOCGIWRANGE: CUlong = 0x8B0Bu.toCUlong()

public val SIOCSIWPRIV: CUlong = 0x8B0Cu.toCUlong()

public val SIOCGIWPRIV: CUlong = 0x8B0Du.toCUlong()

public val SIOCSIWSTATS: CUlong = 0x8B0Eu.toCUlong()

public val SIOCGIWSTATS: CUlong = 0x8B0Fu.toCUlong()

public val SIOCSIWSPY: CUlong = 0x8B10u.toCUlong()

public val SIOCGIWSPY: CUlong = 0x8B11u.toCUlong()

public val SIOCSIWTHRSPY: CUlong = 0x8B12u.toCUlong()

public val SIOCGIWTHRSPY: CUlong = 0x8B13u.toCUlong()

public val SIOCSIWAP: CUlong = 0x8B14u.toCUlong()

public val SIOCGIWAP: CUlong = 0x8B15u.toCUlong()

public val SIOCGIWAPLIST: CUlong = 0x8B17u.toCUlong()

public val SIOCSIWSCAN: CUlong = 0x8B18u.toCUlong()

public val SIOCGIWSCAN: CUlong = 0x8B19u.toCUlong()

public val SIOCSIWESSID: CUlong = 0x8B1Au.toCUlong()

public val SIOCGIWESSID: CUlong = 0x8B1Bu.toCUlong()

public val SIOCSIWNICKN: CUlong = 0x8B1Cu.toCUlong()

public val SIOCGIWNICKN: CUlong = 0x8B1Du.toCUlong()

public val SIOCSIWRATE: CUlong = 0x8B20u.toCUlong()

public val SIOCGIWRATE: CUlong = 0x8B21u.toCUlong()

public val SIOCSIWRTS: CUlong = 0x8B22u.toCUlong()

public val SIOCGIWRTS: CUlong = 0x8B23u.toCUlong()

public val SIOCSIWFRAG: CUlong = 0x8B24u.toCUlong()

public val SIOCGIWFRAG: CUlong = 0x8B25u.toCUlong()

public val SIOCSIWTXPOW: CUlong = 0x8B26u.toCUlong()

public val SIOCGIWTXPOW: CUlong = 0x8B27u.toCUlong()

public val SIOCSIWRETRY: CUlong = 0x8B28u.toCUlong()

public val SIOCGIWRETRY: CUlong = 0x8B29u.toCUlong()

public val SIOCSIWENCODE: CUlong = 0x8B2Au.toCUlong()

public val SIOCGIWENCODE: CUlong = 0x8B2Bu.toCUlong()

public val SIOCSIWPOWER: CUlong = 0x8B2Cu.toCUlong()

public val SIOCGIWPOWER: CUlong = 0x8B2Du.toCUlong()

public val SIOCSIWGENIE: CUlong = 0x8B30u.toCUlong()

public val SIOCGIWGENIE: CUlong = 0x8B31u.toCUlong()

public val SIOCSIWMLME: CUlong = 0x8B16u.toCUlong()

public val SIOCSIWAUTH: CUlong = 0x8B32u.toCUlong()

public val SIOCGIWAUTH: CUlong = 0x8B33u.toCUlong()

public val SIOCSIWENCODEEXT: CUlong = 0x8B34u.toCUlong()

public val SIOCGIWENCODEEXT: CUlong = 0x8B35u.toCUlong()

public val SIOCSIWPMKSA: CUlong = 0x8B36u.toCUlong()

public val SIOCIWFIRSTPRIV: CUlong = 0x8BE0u.toCUlong()

public val SIOCIWLASTPRIV: CUlong = 0x8BFFu.toCUlong()

public val SIOCIWFIRST: CUlong = 0x8B00u.toCUlong()

public val SIOCIWLAST: CUlong = SIOCIWLASTPRIV

public val IWEVTXDROP: CUlong = 0x8C00u.toCUlong()

public val IWEVQUAL: CUlong = 0x8C01u.toCUlong()

public val IWEVCUSTOM: CUlong = 0x8C02u.toCUlong()

public val IWEVREGISTERED: CUlong = 0x8C03u.toCUlong()

public val IWEVEXPIRED: CUlong = 0x8C04u.toCUlong()

public val IWEVGENIE: CUlong = 0x8C05u.toCUlong()

public val IWEVMICHAELMICFAILURE: CUlong = 0x8C06u.toCUlong()

public val IWEVASSOCREQIE: CUlong = 0x8C07u.toCUlong()

public val IWEVASSOCRESPIE: CUlong = 0x8C08u.toCUlong()

public val IWEVPMKIDCAND: CUlong = 0x8C09u.toCUlong()

public val IWEVFIRST: CUlong = 0x8C00u.toCUlong()

public val IW_PRIV_TYPE_MASK: CUlong = 0x7000u.toCUlong()

public val IW_PRIV_TYPE_NONE: CUlong = 0x0000u.toCUlong()

public val IW_PRIV_TYPE_BYTE: CUlong = 0x1000u.toCUlong()

public val IW_PRIV_TYPE_CHAR: CUlong = 0x2000u.toCUlong()

public val IW_PRIV_TYPE_INT: CUlong = 0x4000u.toCUlong()

public val IW_PRIV_TYPE_FLOAT: CUlong = 0x5000u.toCUlong()

public val IW_PRIV_TYPE_ADDR: CUlong = 0x6000u.toCUlong()

public val IW_PRIV_SIZE_FIXED: CUlong = 0x0800u.toCUlong()

public val IW_PRIV_SIZE_MASK: CUlong = 0x07FFu.toCUlong()

public val IW_MAX_FREQUENCIES: Usize = 32u.toUsize()

public val IW_MAX_BITRATES: Usize = 32u.toUsize()

public val IW_MAX_TXPOWER: Usize = 8u.toUsize()

public val IW_MAX_SPY: Usize = 8u.toUsize()

public val IW_MAX_AP: Usize = 64u.toUsize()

public val IW_ESSID_MAX_SIZE: Usize = 32u.toUsize()

public val IW_MODE_AUTO: Usize = 0u.toUsize()

public val IW_MODE_ADHOC: Usize = 1u.toUsize()

public val IW_MODE_INFRA: Usize = 2u.toUsize()

public val IW_MODE_MASTER: Usize = 3u.toUsize()

public val IW_MODE_REPEAT: Usize = 4u.toUsize()

public val IW_MODE_SECOND: Usize = 5u.toUsize()

public val IW_MODE_MONITOR: Usize = 6u.toUsize()

public val IW_MODE_MESH: Usize = 7u.toUsize()

public val IW_QUAL_QUAL_UPDATED: CUlong = 0x01u.toCUlong()

public val IW_QUAL_LEVEL_UPDATED: CUlong = 0x02u.toCUlong()

public val IW_QUAL_NOISE_UPDATED: CUlong = 0x04u.toCUlong()

public val IW_QUAL_ALL_UPDATED: CUlong = 0x07u.toCUlong()

public val IW_QUAL_DBM: CUlong = 0x08u.toCUlong()

public val IW_QUAL_QUAL_INVALID: CUlong = 0x10u.toCUlong()

public val IW_QUAL_LEVEL_INVALID: CUlong = 0x20u.toCUlong()

public val IW_QUAL_NOISE_INVALID: CUlong = 0x40u.toCUlong()

public val IW_QUAL_RCPI: CUlong = 0x80u.toCUlong()

public val IW_QUAL_ALL_INVALID: CUlong = 0x70u.toCUlong()

public val IW_FREQ_AUTO: CUlong = 0x00u.toCUlong()

public val IW_FREQ_FIXED: CUlong = 0x01u.toCUlong()

public val IW_MAX_ENCODING_SIZES: Usize = 8u.toUsize()

public val IW_ENCODING_TOKEN_MAX: Usize = 64u.toUsize()

public val IW_ENCODE_INDEX: CUlong = 0x00FFu.toCUlong()

public val IW_ENCODE_FLAGS: CUlong = 0xFF00u.toCUlong()

public val IW_ENCODE_MODE: CUlong = 0xF000u.toCUlong()

public val IW_ENCODE_DISABLED: CUlong = 0x8000u.toCUlong()

public val IW_ENCODE_ENABLED: CUlong = 0x0000u.toCUlong()

public val IW_ENCODE_RESTRICTED: CUlong = 0x4000u.toCUlong()

public val IW_ENCODE_OPEN: CUlong = 0x2000u.toCUlong()

public val IW_ENCODE_NOKEY: CUlong = 0x0800u.toCUlong()

public val IW_ENCODE_TEMP: CUlong = 0x0400u.toCUlong()

public val IW_POWER_ON: CUlong = 0x0000u.toCUlong()

public val IW_POWER_TYPE: CUlong = 0xF000u.toCUlong()

public val IW_POWER_PERIOD: CUlong = 0x1000u.toCUlong()

public val IW_POWER_TIMEOUT: CUlong = 0x2000u.toCUlong()

public val IW_POWER_MODE: CUlong = 0x0F00u.toCUlong()

public val IW_POWER_UNICAST_R: CUlong = 0x0100u.toCUlong()

public val IW_POWER_MULTICAST_R: CUlong = 0x0200u.toCUlong()

public val IW_POWER_ALL_R: CUlong = 0x0300u.toCUlong()

public val IW_POWER_FORCE_S: CUlong = 0x0400u.toCUlong()

public val IW_POWER_REPEATER: CUlong = 0x0800u.toCUlong()

public val IW_POWER_MODIFIER: CUlong = 0x000Fu.toCUlong()

public val IW_POWER_MIN: CUlong = 0x0001u.toCUlong()

public val IW_POWER_MAX: CUlong = 0x0002u.toCUlong()

public val IW_POWER_RELATIVE: CUlong = 0x0004u.toCUlong()

public val IW_TXPOW_TYPE: CUlong = 0x00FFu.toCUlong()

public val IW_TXPOW_DBM: CUlong = 0x0000u.toCUlong()

public val IW_TXPOW_MWATT: CUlong = 0x0001u.toCUlong()

public val IW_TXPOW_RELATIVE: CUlong = 0x0002u.toCUlong()

public val IW_TXPOW_RANGE: CUlong = 0x1000u.toCUlong()

public val IW_RETRY_ON: CUlong = 0x0000u.toCUlong()

public val IW_RETRY_TYPE: CUlong = 0xF000u.toCUlong()

public val IW_RETRY_LIMIT: CUlong = 0x1000u.toCUlong()

public val IW_RETRY_LIFETIME: CUlong = 0x2000u.toCUlong()

public val IW_RETRY_MODIFIER: CUlong = 0x00FFu.toCUlong()

public val IW_RETRY_MIN: CUlong = 0x0001u.toCUlong()

public val IW_RETRY_MAX: CUlong = 0x0002u.toCUlong()

public val IW_RETRY_RELATIVE: CUlong = 0x0004u.toCUlong()

public val IW_RETRY_SHORT: CUlong = 0x0010u.toCUlong()

public val IW_RETRY_LONG: CUlong = 0x0020u.toCUlong()

public val IW_SCAN_DEFAULT: CUlong = 0x0000u.toCUlong()

public val IW_SCAN_ALL_ESSID: CUlong = 0x0001u.toCUlong()

public val IW_SCAN_THIS_ESSID: CUlong = 0x0002u.toCUlong()

public val IW_SCAN_ALL_FREQ: CUlong = 0x0004u.toCUlong()

public val IW_SCAN_THIS_FREQ: CUlong = 0x0008u.toCUlong()

public val IW_SCAN_ALL_MODE: CUlong = 0x0010u.toCUlong()

public val IW_SCAN_THIS_MODE: CUlong = 0x0020u.toCUlong()

public val IW_SCAN_ALL_RATE: CUlong = 0x0040u.toCUlong()

public val IW_SCAN_THIS_RATE: CUlong = 0x0080u.toCUlong()

public val IW_SCAN_TYPE_ACTIVE: Usize = 0u.toUsize()

public val IW_SCAN_TYPE_PASSIVE: Usize = 1u.toUsize()

public val IW_SCAN_MAX_DATA: Usize = 4096u.toUsize()

public val IW_SCAN_CAPA_NONE: CUlong = 0x00u.toCUlong()

public val IW_SCAN_CAPA_ESSID: CUlong = 0x01u.toCUlong()

public val IW_SCAN_CAPA_BSSID: CUlong = 0x02u.toCUlong()

public val IW_SCAN_CAPA_CHANNEL: CUlong = 0x04u.toCUlong()

public val IW_SCAN_CAPA_MODE: CUlong = 0x08u.toCUlong()

public val IW_SCAN_CAPA_RATE: CUlong = 0x10u.toCUlong()

public val IW_SCAN_CAPA_TYPE: CUlong = 0x20u.toCUlong()

public val IW_SCAN_CAPA_TIME: CUlong = 0x40u.toCUlong()

public val IW_CUSTOM_MAX: CUlong = 256u.toCUlong()

public val IW_GENERIC_IE_MAX: CUlong = 1024u.toCUlong()

public val IW_MLME_DEAUTH: CUlong = 0u.toCUlong()

public val IW_MLME_DISASSOC: CUlong = 1u.toCUlong()

public val IW_MLME_AUTH: CUlong = 2u.toCUlong()

public val IW_MLME_ASSOC: CUlong = 3u.toCUlong()

public val IW_AUTH_INDEX: CUlong = 0x0FFFu.toCUlong()

public val IW_AUTH_FLAGS: CUlong = 0xF000u.toCUlong()

public val IW_AUTH_WPA_VERSION: Usize = 0u.toUsize()

public val IW_AUTH_CIPHER_PAIRWISE: Usize = 1u.toUsize()

public val IW_AUTH_CIPHER_GROUP: Usize = 2u.toUsize()

public val IW_AUTH_KEY_MGMT: Usize = 3u.toUsize()

public val IW_AUTH_TKIP_COUNTERMEASURES: Usize = 4u.toUsize()

public val IW_AUTH_DROP_UNENCRYPTED: Usize = 5u.toUsize()

public val IW_AUTH_80211_AUTH_ALG: Usize = 6u.toUsize()

public val IW_AUTH_WPA_ENABLED: Usize = 7u.toUsize()

public val IW_AUTH_RX_UNENCRYPTED_EAPOL: Usize = 8u.toUsize()

public val IW_AUTH_ROAMING_CONTROL: Usize = 9u.toUsize()

public val IW_AUTH_PRIVACY_INVOKED: Usize = 10u.toUsize()

public val IW_AUTH_CIPHER_GROUP_MGMT: Usize = 11u.toUsize()

public val IW_AUTH_MFP: Usize = 12u.toUsize()

public val IW_AUTH_WPA_VERSION_DISABLED: CUlong = 0x00000001u.toCUlong()

public val IW_AUTH_WPA_VERSION_WPA: CUlong = 0x00000002u.toCUlong()

public val IW_AUTH_WPA_VERSION_WPA2: CUlong = 0x00000004u.toCUlong()

public val IW_AUTH_CIPHER_NONE: CUlong = 0x00000001u.toCUlong()

public val IW_AUTH_CIPHER_WEP40: CUlong = 0x00000002u.toCUlong()

public val IW_AUTH_CIPHER_TKIP: CUlong = 0x00000004u.toCUlong()

public val IW_AUTH_CIPHER_CCMP: CUlong = 0x00000008u.toCUlong()

public val IW_AUTH_CIPHER_WEP104: CUlong = 0x00000010u.toCUlong()

public val IW_AUTH_CIPHER_AES_CMAC: CUlong = 0x00000020u.toCUlong()

public val IW_AUTH_KEY_MGMT_802_1X: Usize = 1u.toUsize()

public val IW_AUTH_KEY_MGMT_PSK: Usize = 2u.toUsize()

public val IW_AUTH_ALG_OPEN_SYSTEM: CUlong = 0x00000001u.toCUlong()

public val IW_AUTH_ALG_SHARED_KEY: CUlong = 0x00000002u.toCUlong()

public val IW_AUTH_ALG_LEAP: CUlong = 0x00000004u.toCUlong()

public val IW_AUTH_ROAMING_ENABLE: Usize = 0u.toUsize()

public val IW_AUTH_ROAMING_DISABLE: Usize = 1u.toUsize()

public val IW_AUTH_MFP_DISABLED: Usize = 0u.toUsize()

public val IW_AUTH_MFP_OPTIONAL: Usize = 1u.toUsize()

public val IW_AUTH_MFP_REQUIRED: Usize = 2u.toUsize()

public val IW_ENCODE_SEQ_MAX_SIZE: Usize = 8u.toUsize()

public val IW_ENCODE_ALG_NONE: Usize = 0u.toUsize()

public val IW_ENCODE_ALG_WEP: Usize = 1u.toUsize()

public val IW_ENCODE_ALG_TKIP: Usize = 2u.toUsize()

public val IW_ENCODE_ALG_CCMP: Usize = 3u.toUsize()

public val IW_ENCODE_ALG_PMK: Usize = 4u.toUsize()

public val IW_ENCODE_ALG_AES_CMAC: Usize = 5u.toUsize()

public val IW_ENCODE_EXT_TX_SEQ_VALID: CUlong = 0x00000001u.toCUlong()

public val IW_ENCODE_EXT_RX_SEQ_VALID: CUlong = 0x00000002u.toCUlong()

public val IW_ENCODE_EXT_GROUP_KEY: CUlong = 0x00000004u.toCUlong()

public val IW_ENCODE_EXT_SET_TX_KEY: CUlong = 0x00000008u.toCUlong()

public val IW_MICFAILURE_KEY_ID: CUlong = 0x00000003u.toCUlong()

public val IW_MICFAILURE_GROUP: CUlong = 0x00000004u.toCUlong()

public val IW_MICFAILURE_PAIRWISE: CUlong = 0x00000008u.toCUlong()

public val IW_MICFAILURE_STAKEY: CUlong = 0x00000010u.toCUlong()

public val IW_MICFAILURE_COUNT: CUlong = 0x00000060u.toCUlong()

public val IW_ENC_CAPA_WPA: CUlong = 0x00000001u.toCUlong()

public val IW_ENC_CAPA_WPA2: CUlong = 0x00000002u.toCUlong()

public val IW_ENC_CAPA_CIPHER_TKIP: CUlong = 0x00000004u.toCUlong()

public val IW_ENC_CAPA_CIPHER_CCMP: CUlong = 0x00000008u.toCUlong()

public val IW_ENC_CAPA_4WAY_HANDSHAKE: CUlong = 0x00000010u.toCUlong()

public val IW_EVENT_CAPA_K_0: CUlong = 0x4000050u.toCUlong()

// IW_EVENT_CAPA_MASK(0x8B04) | IW_EVENT_CAPA_MASK(0x8B06) | IW_EVENT_CAPA_MASK(0x8B1A);
public val IW_EVENT_CAPA_K_1: CUlong = 0x400u.toCUlong()

// W_EVENT_CAPA_MASK(0x8B2A);
public val IW_PMKSA_ADD: Usize = 1u.toUsize()

public val IW_PMKSA_REMOVE: Usize = 2u.toUsize()

public val IW_PMKSA_FLUSH: Usize = 3u.toUsize()

public val IW_PMKID_LEN: Usize = 16u.toUsize()

public val IW_PMKID_CAND_PREAUTH: CUlong = 0x00000001u.toCUlong()

public val IW_EV_LCP_PK_LEN: Usize = 4u.toUsize()

public val IW_EV_CHAR_PK_LEN: Usize = 20u.toUsize()

// IW_EV_LCP_PK_LEN + Ifnamsiz;
public val IW_EV_UINT_PK_LEN: Usize = 8u.toUsize()

// IW_EV_LCP_PK_LEN + sizeOf::<u32>();
public val IW_EV_FREQ_PK_LEN: Usize = 12u.toUsize()

// IW_EV_LCP_PK_LEN + sizeOf::<iwFreq>();
public val IW_EV_PARAM_PK_LEN: Usize = 12u.toUsize()

// IW_EV_LCP_PK_LEN + sizeOf::<iwParam>();
public val IW_EV_ADDR_PK_LEN: Usize = 20u.toUsize()

// IW_EV_LCP_PK_LEN + sizeOf::<sockaddr>();
public val IW_EV_QUAL_PK_LEN: Usize = 8u.toUsize()

// IW_EV_LCP_PK_LEN + sizeOf::<iwQuality>();
public val IW_EV_POINT_PK_LEN: Usize = 8u.toUsize()

// IW_EV_LCP_PK_LEN + 4;
// linux/neighbor.h
public val NUD_NONE: UShort = 0x00u.toUShort()

public val NUD_INCOMPLETE: UShort = 0x01u.toUShort()

public val NUD_REACHABLE: UShort = 0x02u.toUShort()

public val NUD_STALE: UShort = 0x04u.toUShort()

public val NUD_DELAY: UShort = 0x08u.toUShort()

public val NUD_PROBE: UShort = 0x10u.toUShort()

public val NUD_FAILED: UShort = 0x20u.toUShort()

public val NUD_NOARP: UShort = 0x40u.toUShort()

public val NUD_PERMANENT: UShort = 0x80u.toUShort()

public val NTF_USE: UByte = 0x01u.toUByte()

public val NTF_SELF: UByte = 0x02u.toUByte()

public val NTF_MASTER: UByte = 0x04u.toUByte()

public val NTF_PROXY: UByte = 0x08u.toUByte()

public val NTF_ROUTER: UByte = 0x80u.toUByte()

public val NDA_UNSPEC: CUshort = 0u.toCUshort()

public val NDA_DST: CUshort = 1u.toCUshort()

public val NDA_LLADDR: CUshort = 2u.toCUshort()

public val NDA_CACHEINFO: CUshort = 3u.toCUshort()

public val NDA_PROBES: CUshort = 4u.toCUshort()

public val NDA_VLAN: CUshort = 5u.toCUshort()

public val NDA_PORT: CUshort = 6u.toCUshort()

public val NDA_VNI: CUshort = 7u.toCUshort()

public val NDA_IFINDEX: CUshort = 8u.toCUshort()

// linux/netlink.h
public val NLM_F_BULK: CInt = 0x200.toCInt()

// linux/rtnetlink.h
public val TCA_UNSPEC: CUshort = 0u.toCUshort()

public val TCA_KIND: CUshort = 1u.toCUshort()

public val TCA_OPTIONS: CUshort = 2u.toCUshort()

public val TCA_STATS: CUshort = 3u.toCUshort()

public val TCA_XSTATS: CUshort = 4u.toCUshort()

public val TCA_RATE: CUshort = 5u.toCUshort()

public val TCA_FCNT: CUshort = 6u.toCUshort()

public val TCA_STATS2: CUshort = 7u.toCUshort()

public val TCA_STAB: CUshort = 8u.toCUshort()

public val RTM_NEWLINK: UShort = 16u.toUShort()

public val RTM_DELLINK: UShort = 17u.toUShort()

public val RTM_GETLINK: UShort = 18u.toUShort()

public val RTM_SETLINK: UShort = 19u.toUShort()

public val RTM_NEWADDR: UShort = 20u.toUShort()

public val RTM_DELADDR: UShort = 21u.toUShort()

public val RTM_GETADDR: UShort = 22u.toUShort()

public val RTM_NEWROUTE: UShort = 24u.toUShort()

public val RTM_DELROUTE: UShort = 25u.toUShort()

public val RTM_GETROUTE: UShort = 26u.toUShort()

public val RTM_NEWNEIGH: UShort = 28u.toUShort()

public val RTM_DELNEIGH: UShort = 29u.toUShort()

public val RTM_GETNEIGH: UShort = 30u.toUShort()

public val RTM_NEWRULE: UShort = 32u.toUShort()

public val RTM_DELRULE: UShort = 33u.toUShort()

public val RTM_GETRULE: UShort = 34u.toUShort()

public val RTM_NEWQDISC: UShort = 36u.toUShort()

public val RTM_DELQDISC: UShort = 37u.toUShort()

public val RTM_GETQDISC: UShort = 38u.toUShort()

public val RTM_NEWTCLASS: UShort = 40u.toUShort()

public val RTM_DELTCLASS: UShort = 41u.toUShort()

public val RTM_GETTCLASS: UShort = 42u.toUShort()

public val RTM_NEWTFILTER: UShort = 44u.toUShort()

public val RTM_DELTFILTER: UShort = 45u.toUShort()

public val RTM_GETTFILTER: UShort = 46u.toUShort()

public val RTM_NEWACTION: UShort = 48u.toUShort()

public val RTM_DELACTION: UShort = 49u.toUShort()

public val RTM_GETACTION: UShort = 50u.toUShort()

public val RTM_NEWPREFIX: UShort = 52u.toUShort()

public val RTM_GETMULTICAST: UShort = 58u.toUShort()

public val RTM_GETANYCAST: UShort = 62u.toUShort()

public val RTM_NEWNEIGHTBL: UShort = 64u.toUShort()

public val RTM_GETNEIGHTBL: UShort = 66u.toUShort()

public val RTM_SETNEIGHTBL: UShort = 67u.toUShort()

public val RTM_NEWNDUSEROPT: UShort = 68u.toUShort()

public val RTM_NEWADDRLABEL: UShort = 72u.toUShort()

public val RTM_DELADDRLABEL: UShort = 73u.toUShort()

public val RTM_GETADDRLABEL: UShort = 74u.toUShort()

public val RTM_GETDCB: UShort = 78u.toUShort()

public val RTM_SETDCB: UShort = 79u.toUShort()

public val RTM_NEWNETCONF: UShort = 80u.toUShort()

public val RTM_GETNETCONF: UShort = 82u.toUShort()

public val RTM_NEWMDB: UShort = 84u.toUShort()

public val RTM_DELMDB: UShort = 85u.toUShort()

public val RTM_GETMDB: UShort = 86u.toUShort()

public val RTM_NEWNSID: UShort = 88u.toUShort()

public val RTM_DELNSID: UShort = 89u.toUShort()

public val RTM_GETNSID: UShort = 90u.toUShort()

public val RTM_F_NOTIFY: CUint = 0x100u.toCUint()

public val RTM_F_CLONED: CUint = 0x200u.toCUint()

public val RTM_F_EQUALIZE: CUint = 0x400u.toCUint()

public val RTM_F_PREFIX: CUint = 0x800u.toCUint()

public val RTA_UNSPEC: CUshort = 0u.toCUshort()

public val RTA_DST: CUshort = 1u.toCUshort()

public val RTA_SRC: CUshort = 2u.toCUshort()

public val RTA_IIF: CUshort = 3u.toCUshort()

public val RTA_OIF: CUshort = 4u.toCUshort()

public val RTA_GATEWAY: CUshort = 5u.toCUshort()

public val RTA_PRIORITY: CUshort = 6u.toCUshort()

public val RTA_PREFSRC: CUshort = 7u.toCUshort()

public val RTA_METRICS: CUshort = 8u.toCUshort()

public val RTA_MULTIPATH: CUshort = 9u.toCUshort()

public val RTA_PROTOINFO: CUshort = 10u.toCUshort()

// No longer used
public val RTA_FLOW: CUshort = 11u.toCUshort()

public val RTA_CACHEINFO: CUshort = 12u.toCUshort()

public val RTA_SESSION: CUshort = 13u.toCUshort()

// No longer used
public val RTA_MP_ALGO: CUshort = 14u.toCUshort()

// No longer used
public val RTA_TABLE: CUshort = 15u.toCUshort()

public val RTA_MARK: CUshort = 16u.toCUshort()

public val RTA_MFC_STATS: CUshort = 17u.toCUshort()

public val RTN_UNSPEC: CUchar = 0u.toCUchar()

public val RTN_UNICAST: CUchar = 1u.toCUchar()

public val RTN_LOCAL: CUchar = 2u.toCUchar()

public val RTN_BROADCAST: CUchar = 3u.toCUchar()

public val RTN_ANYCAST: CUchar = 4u.toCUchar()

public val RTN_MULTICAST: CUchar = 5u.toCUchar()

public val RTN_BLACKHOLE: CUchar = 6u.toCUchar()

public val RTN_UNREACHABLE: CUchar = 7u.toCUchar()

public val RTN_PROHIBIT: CUchar = 8u.toCUchar()

public val RTN_THROW: CUchar = 9u.toCUchar()

public val RTN_NAT: CUchar = 10u.toCUchar()

public val RTN_XRESOLVE: CUchar = 11u.toCUchar()

public val RTPROT_UNSPEC: CUchar = 0u.toCUchar()

public val RTPROT_REDIRECT: CUchar = 1u.toCUchar()

public val RTPROT_KERNEL: CUchar = 2u.toCUchar()

public val RTPROT_BOOT: CUchar = 3u.toCUchar()

public val RTPROT_STATIC: CUchar = 4u.toCUchar()

public val RT_SCOPE_UNIVERSE: CUchar = 0u.toCUchar()

public val RT_SCOPE_SITE: CUchar = 200u.toCUchar()

public val RT_SCOPE_LINK: CUchar = 253u.toCUchar()

public val RT_SCOPE_HOST: CUchar = 254u.toCUchar()

public val RT_SCOPE_NOWHERE: CUchar = 255u.toCUchar()

public val RT_TABLE_UNSPEC: CUchar = 0u.toCUchar()

public val RT_TABLE_COMPAT: CUchar = 252u.toCUchar()

public val RT_TABLE_DEFAULT: CUchar = 253u.toCUchar()

public val RT_TABLE_MAIN: CUchar = 254u.toCUchar()

public val RT_TABLE_LOCAL: CUchar = 255u.toCUchar()

public val RTMSG_OVERRUN: UInt = NLMSG_OVERRUN.toUInt()

public val RTMSG_NEWDEVICE: UInt = 0x11u

public val RTMSG_DELDEVICE: UInt = 0x12u

public val RTMSG_NEWROUTE: UInt = 0x21u

public val RTMSG_DELROUTE: UInt = 0x22u

public val RTMSG_NEWRULE: UInt = 0x31u

public val RTMSG_DELRULE: UInt = 0x32u

public val RTMSG_CONTROL: UInt = 0x40u

public val RTMSG_AR_FAILED: UInt = 0x51u

public val RTEXT_FILTER_VF: CInt = 1.toCInt() shl 0

public val RTEXT_FILTER_BRVLAN: CInt = 1.toCInt() shl 1

public val RTEXT_FILTER_BRVLAN_COMPRESSED: CInt = 1.toCInt() shl 2

public val RTEXT_FILTER_SKIP_STATS: CInt = 1.toCInt() shl 3

public val RTEXT_FILTER_MRP: CInt = 1.toCInt() shl 4

public val RTEXT_FILTER_CFM_CONFIG: CInt = 1.toCInt() shl 5

public val RTEXT_FILTER_CFM_STATUS: CInt = 1.toCInt() shl 6

// userspace compat definitions for RTNLGRP_*
public val RTMGRP_LINK: CInt = 0x00001.toCInt()

public val RTMGRP_NOTIFY: CInt = 0x00002.toCInt()

public val RTMGRP_NEIGH: CInt = 0x00004.toCInt()

public val RTMGRP_TC: CInt = 0x00008.toCInt()

public val RTMGRP_IPV4_IFADDR: CInt = 0x00010.toCInt()

public val RTMGRP_IPV4_MROUTE: CInt = 0x00020.toCInt()

public val RTMGRP_IPV4_ROUTE: CInt = 0x00040.toCInt()

public val RTMGRP_IPV4_RULE: CInt = 0x00080.toCInt()

public val RTMGRP_IPV6_IFADDR: CInt = 0x00100.toCInt()

public val RTMGRP_IPV6_MROUTE: CInt = 0x00200.toCInt()

public val RTMGRP_IPV6_ROUTE: CInt = 0x00400.toCInt()

public val RTMGRP_IPV6_IFINFO: CInt = 0x00800.toCInt()

public val RTMGRP_DE_CNET_IFADDR: CInt = 0x01000.toCInt()

public val RTMGRP_DE_CNET_ROUTE: CInt = 0x04000.toCInt()

public val RTMGRP_IPV6_PREFIX: CInt = 0x20000.toCInt()

// enum rtnetlinkGroups
public val RTNLGRP_NONE: CUint = 0x00u.toCUint()

public val RTNLGRP_LINK: CUint = 0x01u.toCUint()

public val RTNLGRP_NOTIFY: CUint = 0x02u.toCUint()

public val RTNLGRP_NEIGH: CUint = 0x03u.toCUint()

public val RTNLGRP_TC: CUint = 0x04u.toCUint()

public val RTNLGRP_IPV4_IFADDR: CUint = 0x05u.toCUint()

public val RTNLGRP_IPV4_MROUTE: CUint = 0x06u.toCUint()

public val RTNLGRP_IPV4_ROUTE: CUint = 0x07u.toCUint()

public val RTNLGRP_IPV4_RULE: CUint = 0x08u.toCUint()

public val RTNLGRP_IPV6_IFADDR: CUint = 0x09u.toCUint()

public val RTNLGRP_IPV6_MROUTE: CUint = 0x0au.toCUint()

public val RTNLGRP_IPV6_ROUTE: CUint = 0x0bu.toCUint()

public val RTNLGRP_IPV6_IFINFO: CUint = 0x0cu.toCUint()

public val RTNLGRP_DE_CNET_IFADDR: CUint = 0x0du.toCUint()

public val RTNLGRP_NOP2: CUint = 0x0eu.toCUint()

public val RTNLGRP_DE_CNET_ROUTE: CUint = 0x0fu.toCUint()

public val RTNLGRP_DE_CNET_RULE: CUint = 0x10u.toCUint()

public val RTNLGRP_NOP4: CUint = 0x11u.toCUint()

public val RTNLGRP_IPV6_PREFIX: CUint = 0x12u.toCUint()

public val RTNLGRP_IPV6_RULE: CUint = 0x13u.toCUint()

public val RTNLGRP_ND_USEROPT: CUint = 0x14u.toCUint()

public val RTNLGRP_PHONET_IFADDR: CUint = 0x15u.toCUint()

public val RTNLGRP_PHONET_ROUTE: CUint = 0x16u.toCUint()

public val RTNLGRP_DCB: CUint = 0x17u.toCUint()

public val RTNLGRP_IPV4_NETCONF: CUint = 0x18u.toCUint()

public val RTNLGRP_IPV6_NETCONF: CUint = 0x19u.toCUint()

public val RTNLGRP_MDB: CUint = 0x1au.toCUint()

public val RTNLGRP_MPLS_ROUTE: CUint = 0x1bu.toCUint()

public val RTNLGRP_NSID: CUint = 0x1cu.toCUint()

public val RTNLGRP_MPLS_NETCONF: CUint = 0x1du.toCUint()

public val RTNLGRP_IPV4_MROUTE_R: CUint = 0x1eu.toCUint()

public val RTNLGRP_IPV6_MROUTE_R: CUint = 0x1fu.toCUint()

public val RTNLGRP_NEXTHOP: CUint = 0x20u.toCUint()

public val RTNLGRP_BRVLAN: CUint = 0x21u.toCUint()

public val RTNLGRP_MCTP_IFADDR: CUint = 0x22u.toCUint()

public val RTNLGRP_TUNNEL: CUint = 0x23u.toCUint()

public val RTNLGRP_STATS: CUint = 0x24u.toCUint()

public val PROC_CN_MCAST_LISTEN: ProcCnMcastOp =
    run {
        val r1 = 1
        r1.toCInt()
    }

public val PROC_CN_MCAST_IGNORE: ProcCnMcastOp =
    run {
        PROC_CN_MCAST_LISTEN + 1.toCInt()
        val r1 = 2
        r1.toCInt()
    }

public val PROC_EVENT_NONE: ProcCnEvent =
    run {
        val r1 = 0x00000000
        r1.toCInt()
    }

public val PROC_EVENT_FORK: ProcCnEvent =
    run {
        PROC_EVENT_NONE + 1.toCInt()
        val r1 = 0x00000001
        r1.toCInt()
    }

public val PROC_EVENT_EXEC: ProcCnEvent =
    run {
        PROC_EVENT_FORK + 1.toCInt()
        val r1 = 0x00000002
        r1.toCInt()
    }

public val PROC_EVENT_UID: ProcCnEvent =
    run {
        PROC_EVENT_EXEC + 1.toCInt()
        val r1 = 0x00000004
        r1.toCInt()
    }

public val PROC_EVENT_GID: ProcCnEvent =
    run {
        PROC_EVENT_UID + 1.toCInt()
        val r1 = 0x00000040
        r1.toCInt()
    }

public val PROC_EVENT_SID: ProcCnEvent =
    run {
        PROC_EVENT_GID + 1.toCInt()
        val r1 = 0x00000080
        r1.toCInt()
    }

public val PROC_EVENT_PTRACE: ProcCnEvent =
    run {
        PROC_EVENT_SID + 1.toCInt()
        val r1 = 0x00000100
        r1.toCInt()
    }

public val PROC_EVENT_COMM: ProcCnEvent =
    run {
        PROC_EVENT_PTRACE + 1.toCInt()
        val r1 = 0x00000200
        r1.toCInt()
    }

public val PROC_EVENT_NONZERO_EXIT: ProcCnEvent =
    run {
        PROC_EVENT_COMM + 1.toCInt()
        val r1 = 0x20000000
        r1.toCInt()
    }

public val PROC_EVENT_COREDUMP: ProcCnEvent =
    run {
        PROC_EVENT_NONZERO_EXIT + 1.toCInt()
        val r1 = 0x40000000
        r1.toCInt()
    }

public val PROC_EVENT_EXIT: ProcCnEvent =
    run {
        PROC_EVENT_COREDUMP + 1.toCInt()
        val r1 = 0x80000000.toInt()
        r1.toCInt()
    }

// linux/connector.h
public val CN_IDX_PROC: CUint = 0x1u.toCUint()

public val CN_VAL_PROC: CUint = 0x1u.toCUint()

public val CN_IDX_CIFS: CUint = 0x2u.toCUint()

public val CN_VAL_CIFS: CUint = 0x1u.toCUint()

public val CN_W1_IDX: CUint = 0x3u.toCUint()

public val CN_W1_VAL: CUint = 0x1u.toCUint()

public val CN_IDX_V86D: CUint = 0x4u.toCUint()

public val CN_VAL_V86D_UVESAFB: CUint = 0x1u.toCUint()

public val CN_IDX_BB: CUint = 0x5u.toCUint()

public val CN_DST_IDX: CUint = 0x6u.toCUint()

public val CN_DST_VAL: CUint = 0x1u.toCUint()

public val CN_IDX_DM: CUint = 0x7u.toCUint()

public val CN_VAL_DM_USERSPACE_LOG: CUint = 0x1u.toCUint()

public val CN_IDX_DRBD: CUint = 0x8u.toCUint()

public val CN_VAL_DRBD: CUint = 0x1u.toCUint()

public val CN_KVP_IDX: CUint = 0x9u.toCUint()

public val CN_KVP_VAL: CUint = 0x1u.toCUint()

public val CN_VSS_IDX: CUint = 0xAu.toCUint()

public val CN_VSS_VAL: CUint = 0x1u.toCUint()

// linux/module.h
public val MODULE_INIT_IGNORE_MODVERSIONS: CUint = 0x0001u.toCUint()

public val MODULE_INIT_IGNORE_VERMAGIC: CUint = 0x0002u.toCUint()

// linux/netTstamp.h
public val SOF_TIMESTAMPING_TX_HARDWARE: CUint = 1u.toCUint() shl 0

public val SOF_TIMESTAMPING_TX_SOFTWARE: CUint = 1u.toCUint() shl 1

public val SOF_TIMESTAMPING_RX_HARDWARE: CUint = 1u.toCUint() shl 2

public val SOF_TIMESTAMPING_RX_SOFTWARE: CUint = 1u.toCUint() shl 3

public val SOF_TIMESTAMPING_SOFTWARE: CUint = 1u.toCUint() shl 4

public val SOF_TIMESTAMPING_SYS_HARDWARE: CUint = 1u.toCUint() shl 5

public val SOF_TIMESTAMPING_RAW_HARDWARE: CUint = 1u.toCUint() shl 6

public val SOF_TIMESTAMPING_OPT_ID: CUint = 1u.toCUint() shl 7

public val SOF_TIMESTAMPING_TX_SCHED: CUint = 1u.toCUint() shl 8

public val SOF_TIMESTAMPING_TX_ACK: CUint = 1u.toCUint() shl 9

public val SOF_TIMESTAMPING_OPT_CMSG: CUint = 1u.toCUint() shl 10

public val SOF_TIMESTAMPING_OPT_TSONLY: CUint = 1u.toCUint() shl 11

public val SOF_TIMESTAMPING_OPT_STATS: CUint = 1u.toCUint() shl 12

public val SOF_TIMESTAMPING_OPT_PKTINFO: CUint = 1u.toCUint() shl 13

public val SOF_TIMESTAMPING_OPT_TX_SWHW: CUint = 1u.toCUint() shl 14

public val SOF_TIMESTAMPING_BIND_PHC: CUint = 1u.toCUint() shl 15

public val SOF_TIMESTAMPING_OPT_ID_TCP: CUint = 1u.toCUint() shl 16

public val SOF_TIMESTAMPING_OPT_RX_FILTER: CUint = 1u.toCUint() shl 17

public val SOF_TXTIME_DEADLINE_MODE: UInt = 1u shl 0

public val SOF_TXTIME_REPORT_ERRORS: UInt = 1u shl 1

public val HWTSTAMP_TX_OFF: CUint = 0u.toCUint()

public val HWTSTAMP_TX_ON: CUint = 1u.toCUint()

public val HWTSTAMP_TX_ONESTEP_SYNC: CUint = 2u.toCUint()

public val HWTSTAMP_TX_ONESTEP_P2P: CUint = 3u.toCUint()

public val HWTSTAMP_FILTER_NONE: CUint = 0u.toCUint()

public val HWTSTAMP_FILTER_ALL: CUint = 1u.toCUint()

public val HWTSTAMP_FILTER_SOME: CUint = 2u.toCUint()

public val HWTSTAMP_FILTER_PTP_V1_L4_EVENT: CUint = 3u.toCUint()

public val HWTSTAMP_FILTER_PTP_V1_L4_SYNC: CUint = 4u.toCUint()

public val HWTSTAMP_FILTER_PTP_V1_L4_DELAY_REQ: CUint = 5u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_L4_EVENT: CUint = 6u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_L4_SYNC: CUint = 7u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_L4_DELAY_REQ: CUint = 8u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_L2_EVENT: CUint = 9u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_L2_SYNC: CUint = 10u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_L2_DELAY_REQ: CUint = 11u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_EVENT: CUint = 12u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_SYNC: CUint = 13u.toCUint()

public val HWTSTAMP_FILTER_PTP_V2_DELAY_REQ: CUint = 14u.toCUint()

public val HWTSTAMP_FILTER_NTP_ALL: CUint = 15u.toCUint()

// linux/ptpClock.h
public val PTP_MAX_SAMPLES: CUint = 25u.toCUint()

// Maximum allowed offset measurement samples.
public val PTP_CLK_MAGIC: UInt = (61u.toUByte()).toUInt()

// enum ptpPinFunction
public val PTP_PF_NONE: CUint = 0u.toCUint()

public val PTP_PF_EXTTS: CUint = 1u.toCUint()

public val PTP_PF_PEROUT: CUint = 2u.toCUint()

public val PTP_PF_PHYSYNC: CUint = 3u.toCUint()

// linux/tls.h
public val TLS_TX: CInt = 1.toCInt()

public val TLS_RX: CInt = 2.toCInt()

public val TLS_TX_ZEROCOPY_RO: CInt = 3.toCInt()

public val TLS_RX_EXPECT_NO_PAD: CInt = 4.toCInt()

public val TLS_1_2_VERSION_MAJOR: U8 = 0x3u.toCUchar()

public val TLS_1_2_VERSION_MINOR: U8 = 0x3u.toCUchar()

public val TLS_1_2_VERSION: U16 = ((TLS_1_2_VERSION_MAJOR.toUByte().toCUshort()) shl 8) or (TLS_1_2_VERSION_MINOR.toUByte().toCUshort())

public val TLS_1_3_VERSION_MAJOR: U8 = 0x3u.toCUchar()

public val TLS_1_3_VERSION_MINOR: U8 = 0x4u.toCUchar()

public val TLS_1_3_VERSION: U16 = ((TLS_1_3_VERSION_MAJOR.toUByte().toCUshort()) shl 8) or (TLS_1_3_VERSION_MINOR.toUByte().toCUshort())

public val TLS_CIPHER_AES_GCM_128: U16 = 51u.toCUshort()

public val TLS_CIPHER_AES_GCM_128_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_AES_GCM_128_KEY_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_AES_GCM_128_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_AES_GCM_128_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_AES_GCM_128_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_AES_GCM_256: U16 = 52u.toCUshort()

public val TLS_CIPHER_AES_GCM_256_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_AES_GCM_256_KEY_SIZE: Usize = 32u.toUsize()

public val TLS_CIPHER_AES_GCM_256_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_AES_GCM_256_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_AES_GCM_256_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_AES_CCM_128: U16 = 53u.toCUshort()

public val TLS_CIPHER_AES_CCM_128_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_AES_CCM_128_KEY_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_AES_CCM_128_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_AES_CCM_128_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_AES_CCM_128_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_CHACHA20_POLY1305: U16 = 54u.toCUshort()

public val TLS_CIPHER_CHACHA20_POLY1305_IV_SIZE: Usize = 12u.toUsize()

public val TLS_CIPHER_CHACHA20_POLY1305_KEY_SIZE: Usize = 32u.toUsize()

public val TLS_CIPHER_CHACHA20_POLY1305_SALT_SIZE: Usize = 0u.toUsize()

public val TLS_CIPHER_CHACHA20_POLY1305_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_CHACHA20_POLY1305_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_SM4_GCM: U16 = 55u.toCUshort()

public val TLS_CIPHER_SM4_GCM_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_SM4_GCM_KEY_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_SM4_GCM_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_SM4_GCM_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_SM4_GCM_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_SM4_CCM: U16 = 56u.toCUshort()

public val TLS_CIPHER_SM4_CCM_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_SM4_CCM_KEY_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_SM4_CCM_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_SM4_CCM_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_SM4_CCM_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_ARIA_GCM_128: U16 = 57u.toCUshort()

public val TLS_CIPHER_ARIA_GCM_128_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_ARIA_GCM_128_KEY_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_ARIA_GCM_128_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_ARIA_GCM_128_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_ARIA_GCM_128_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_ARIA_GCM_256: U16 = 58u.toCUshort()

public val TLS_CIPHER_ARIA_GCM_256_IV_SIZE: Usize = 8u.toUsize()

public val TLS_CIPHER_ARIA_GCM_256_KEY_SIZE: Usize = 32u.toUsize()

public val TLS_CIPHER_ARIA_GCM_256_SALT_SIZE: Usize = 4u.toUsize()

public val TLS_CIPHER_ARIA_GCM_256_TAG_SIZE: Usize = 16u.toUsize()

public val TLS_CIPHER_ARIA_GCM_256_REC_SEQ_SIZE: Usize = 8u.toUsize()

public val TLS_SET_RECORD_TYPE: CInt = 1.toCInt()

public val TLS_GET_RECORD_TYPE: CInt = 2.toCInt()

public val SOL_TLS: CInt = 282.toCInt()

// enum
public val TLS_INFO_UNSPEC: CInt = 0x00.toCInt()

public val TLS_INFO_VERSION: CInt = 0x01.toCInt()

public val TLS_INFO_CIPHER: CInt = 0x02.toCInt()

public val TLS_INFO_TXCONF: CInt = 0x03.toCInt()

public val TLS_INFO_RXCONF: CInt = 0x04.toCInt()

public val TLS_INFO_ZC_RO_TX: CInt = 0x05.toCInt()

public val TLS_INFO_RX_NO_PAD: CInt = 0x06.toCInt()

public val TLS_CONF_BASE: CInt = 1.toCInt()

public val TLS_CONF_SW: CInt = 2.toCInt()

public val TLS_CONF_HW: CInt = 3.toCInt()

public val TLS_CONF_HW_RECORD: CInt = 4.toCInt()

// linux/ifAlg.h
public val ALG_SET_KEY: CInt = 1.toCInt()

public val ALG_SET_IV: CInt = 2.toCInt()

public val ALG_SET_OP: CInt = 3.toCInt()

public val ALG_SET_AEAD_ASSOCLEN: CInt = 4.toCInt()

public val ALG_SET_AEAD_AUTHSIZE: CInt = 5.toCInt()

public val ALG_SET_DRBG_ENTROPY: CInt = 6.toCInt()

public val ALG_SET_KEY_BY_KEY_SERIAL: CInt = 7.toCInt()

public val ALG_OP_DECRYPT: CInt = 0.toCInt()

public val ALG_OP_ENCRYPT: CInt = 1.toCInt()

// include/uapi/linux/if.h
public val IF_OPER_UNKNOWN: CInt = 0.toCInt()

public val IF_OPER_NOTPRESENT: CInt = 1.toCInt()

public val IF_OPER_DOWN: CInt = 2.toCInt()

public val IF_OPER_LOWERLAYERDOWN: CInt = 3.toCInt()

public val IF_OPER_TESTING: CInt = 4.toCInt()

public val IF_OPER_DORMANT: CInt = 5.toCInt()

public val IF_OPER_UP: CInt = 6.toCInt()

public val IF_LINK_MODE_DEFAULT: CInt = 0.toCInt()

public val IF_LINK_MODE_DORMANT: CInt = 1.toCInt()

public val IF_LINK_MODE_TESTING: CInt = 2.toCInt()

// include/uapi/linux/mman.h
public val MAP_SHARED_VALIDATE: CInt = 0x3.toCInt()

public val MAP_DROPPABLE: CInt = 0x8.toCInt()

// uapi/linux/vmSockets.h
public val VMADDR_CID_ANY: CUint = 0xFFFFFFFFu.toCUint()

public val VMADDR_CID_HYPERVISOR: CUint = 0u.toCUint()

public val VMADDR_CID_RESERVED: CUint = 1u.toCUint()

public val VMADDR_CID_LOCAL: CUint = 1u.toCUint()

public val VMADDR_CID_HOST: CUint = 2u.toCUint()

public val VMADDR_PORT_ANY: CUint = 0xFFFFFFFFu.toCUint()

// uapi/linux/inotify.h
public val IN_ACCESS: UInt = 0x00000001u

public val IN_MODIFY: UInt = 0x00000002u

public val IN_ATTRIB: UInt = 0x00000004u

public val IN_CLOSE_WRITE: UInt = 0x00000008u

public val IN_CLOSE_NOWRITE: UInt = 0x00000010u

public val IN_CLOSE: UInt = IN_CLOSE_WRITE or IN_CLOSE_NOWRITE

public val IN_OPEN: UInt = 0x00000020u

public val IN_MOVED_FROM: UInt = 0x00000040u

public val IN_MOVED_TO: UInt = 0x00000080u

public val IN_MOVE: UInt = IN_MOVED_FROM or IN_MOVED_TO

public val IN_CREATE: UInt = 0x00000100u

public val IN_DELETE: UInt = 0x00000200u

public val IN_DELETE_SELF: UInt = 0x00000400u

public val IN_MOVE_SELF: UInt = 0x00000800u

public val IN_UNMOUNT: UInt = 0x00002000u

public val IN_Q_OVERFLOW: UInt = 0x00004000u

public val IN_IGNORED: UInt = 0x00008000u

public val IN_ONLYDIR: UInt = 0x01000000u

public val IN_DONT_FOLLOW: UInt = 0x02000000u

public val IN_EXCL_UNLINK: UInt = 0x04000000u

// uapi/linux/securebits.h
public val SECURE_NOROOT: CInt = 0.toCInt()

public val SECURE_NOROOT_LOCKED: CInt = 1.toCInt()

public val SECURE_NO_SETUID_FIXUP: CInt = 2.toCInt()

public val SECURE_NO_SETUID_FIXUP_LOCKED: CInt = 3.toCInt()

public val SECURE_KEEP_CAPS: CInt = 4.toCInt()

public val SECURE_KEEP_CAPS_LOCKED: CInt = 5.toCInt()

public val SECURE_NO_CAP_AMBIENT_RAISE: CInt = 6.toCInt()

public val SECURE_NO_CAP_AMBIENT_RAISE_LOCKED: CInt = 7.toCInt()

public val SECURE_EXEC_RESTRICT_FILE: CInt = 8.toCInt()

public val SECURE_EXEC_RESTRICT_FILE_LOCKED: CInt = 9.toCInt()

public val SECURE_EXEC_DENY_INTERACTIVE: CInt = 10.toCInt()

public val SECURE_EXEC_DENY_INTERACTIVE_LOCKED: CInt = 11.toCInt()

public val SECUREBITS_DEFAULT: CInt = 0x00000000.toCInt()

public val SECBIT_NOROOT: CInt = issecureMask(SECURE_NOROOT)

public val SECBIT_NO_SETUID_FIXUP: CInt = issecureMask(SECURE_NO_SETUID_FIXUP)

public val SECBIT_KEEP_CAPS: CInt = issecureMask(SECURE_KEEP_CAPS)

public val SECBIT_NO_CAP_AMBIENT_RAISE: CInt = issecureMask(SECURE_NO_CAP_AMBIENT_RAISE)

public val SECBIT_EXEC_RESTRICT_FILE: CInt = issecureMask(SECURE_EXEC_RESTRICT_FILE)

public val SECBIT_EXEC_DENY_INTERACTIVE: CInt = issecureMask(SECURE_EXEC_DENY_INTERACTIVE)

public val SECURE_ALL_BITS: CInt = SECBIT_NOROOT or SECBIT_NO_SETUID_FIXUP or SECBIT_KEEP_CAPS or SECBIT_NO_CAP_AMBIENT_RAISE or SECBIT_EXEC_RESTRICT_FILE or SECBIT_EXEC_DENY_INTERACTIVE

public val SECURE_ALL_LOCKS: CInt = SECURE_ALL_BITS shl 1

public val IN_MASK_CREATE: UInt = 0x10000000u

public val IN_MASK_ADD: UInt = 0x20000000u

public val IN_ISDIR: UInt = 0x40000000u

public val IN_ONESHOT: UInt = 0x80000000u

public val IN_ALL_EVENTS: UInt = IN_ACCESS or IN_MODIFY or IN_ATTRIB or IN_CLOSE_WRITE or IN_CLOSE_NOWRITE or IN_OPEN or IN_MOVED_FROM or IN_MOVED_TO or IN_DELETE or IN_CREATE or IN_DELETE_SELF or IN_MOVE_SELF

public val IN_CLOEXEC: CInt = O_CLOEXEC

public val IN_NONBLOCK: CInt = O_NONBLOCK

// uapi/linux/mount.h
public val OPEN_TREE_CLONE: CUint = 0x01u.toCUint()

public val OPEN_TREE_CLOEXEC: CUint = O_CLOEXEC.toInt().toCUint()

// uapi/linux/netfilter/nfTables.h
public val NFT_TABLE_MAXNAMELEN: CInt = 256.toCInt()

public val NFT_CHAIN_MAXNAMELEN: CInt = 256.toCInt()

public val NFT_SET_MAXNAMELEN: CInt = 256.toCInt()

public val NFT_OBJ_MAXNAMELEN: CInt = 256.toCInt()

public val NFT_USERDATA_MAXLEN: CInt = 256.toCInt()

public val NFT_REG_VERDICT: CInt = 0.toCInt()

public val NFT_REG_1: CInt = 1.toCInt()

public val NFT_REG_2: CInt = 2.toCInt()

public val NFT_REG_3: CInt = 3.toCInt()

public val NFT_REG_4: CInt = 4.toCInt()

public val NFT_REG_MAX: CInt = 5.toCInt()

public val NFT_REG32_00: CInt = 8.toCInt()

public val NFT_REG32_01: CInt = 9.toCInt()

public val NFT_REG32_02: CInt = 10.toCInt()

public val NFT_REG32_03: CInt = 11.toCInt()

public val NFT_REG32_04: CInt = 12.toCInt()

public val NFT_REG32_05: CInt = 13.toCInt()

public val NFT_REG32_06: CInt = 14.toCInt()

public val NFT_REG32_07: CInt = 15.toCInt()

public val NFT_REG32_08: CInt = 16.toCInt()

public val NFT_REG32_09: CInt = 17.toCInt()

public val NFT_REG32_10: CInt = 18.toCInt()

public val NFT_REG32_11: CInt = 19.toCInt()

public val NFT_REG32_12: CInt = 20.toCInt()

public val NFT_REG32_13: CInt = 21.toCInt()

public val NFT_REG32_14: CInt = 22.toCInt()

public val NFT_REG32_15: CInt = 23.toCInt()

public val NFT_REG_SIZE: CInt = 16.toCInt()

public val NFT_REG32_SIZE: CInt = 4.toCInt()

public val NFT_CONTINUE: CInt = -1.toCInt()

public val NFT_BREAK: CInt = -2.toCInt()

public val NFT_JUMP: CInt = -3.toCInt()

public val NFT_GOTO: CInt = -4.toCInt()

public val NFT_RETURN: CInt = -5.toCInt()

public val NFT_MSG_NEWTABLE: CInt = 0.toCInt()

public val NFT_MSG_GETTABLE: CInt = 1.toCInt()

public val NFT_MSG_DELTABLE: CInt = 2.toCInt()

public val NFT_MSG_NEWCHAIN: CInt = 3.toCInt()

public val NFT_MSG_GETCHAIN: CInt = 4.toCInt()

public val NFT_MSG_DELCHAIN: CInt = 5.toCInt()

public val NFT_MSG_NEWRULE: CInt = 6.toCInt()

public val NFT_MSG_GETRULE: CInt = 7.toCInt()

public val NFT_MSG_DELRULE: CInt = 8.toCInt()

public val NFT_MSG_NEWSET: CInt = 9.toCInt()

public val NFT_MSG_GETSET: CInt = 10.toCInt()

public val NFT_MSG_DELSET: CInt = 11.toCInt()

public val NFT_MSG_NEWSETELEM: CInt = 12.toCInt()

public val NFT_MSG_GETSETELEM: CInt = 13.toCInt()

public val NFT_MSG_DELSETELEM: CInt = 14.toCInt()

public val NFT_MSG_NEWGEN: CInt = 15.toCInt()

public val NFT_MSG_GETGEN: CInt = 16.toCInt()

public val NFT_MSG_TRACE: CInt = 17.toCInt()

public val NFT_MSG_NEWOBJ: CInt = 18.toCInt()

public val NFT_MSG_GETOBJ: CInt = 19.toCInt()

public val NFT_MSG_DELOBJ: CInt = 20.toCInt()

public val NFT_MSG_GETOBJ_RESET: CInt = 21.toCInt()

public val NFT_MSG_MAX: CInt = 34.toCInt()

public val NFT_SET_ANONYMOUS: CInt = 0x1.toCInt()

public val NFT_SET_CONSTANT: CInt = 0x2.toCInt()

public val NFT_SET_INTERVAL: CInt = 0x4.toCInt()

public val NFT_SET_MAP: CInt = 0x8.toCInt()

public val NFT_SET_TIMEOUT: CInt = 0x10.toCInt()

public val NFT_SET_EVAL: CInt = 0x20.toCInt()

public val NFT_SET_POL_PERFORMANCE: CInt = 0.toCInt()

public val NFT_SET_POL_MEMORY: CInt = 1.toCInt()

public val NFT_SET_ELEM_INTERVAL_END: CInt = 0x1.toCInt()

public val NFT_DATA_VALUE: CUint = 0u.toCUint()

public val NFT_DATA_VERDICT: CUint = 0xffffff00u.toCUint()

public val NFT_DATA_RESERVED_MASK: CUint = 0xffffff00u.toCUint()

public val NFT_DATA_VALUE_MAXLEN: CInt = 64.toCInt()

public val NFT_BYTEORDER_NTOH: CInt = 0.toCInt()

public val NFT_BYTEORDER_HTON: CInt = 1.toCInt()

public val NFT_CMP_EQ: CInt = 0.toCInt()

public val NFT_CMP_NEQ: CInt = 1.toCInt()

public val NFT_CMP_LT: CInt = 2.toCInt()

public val NFT_CMP_LTE: CInt = 3.toCInt()

public val NFT_CMP_GT: CInt = 4.toCInt()

public val NFT_CMP_GTE: CInt = 5.toCInt()

public val NFT_RANGE_EQ: CInt = 0.toCInt()

public val NFT_RANGE_NEQ: CInt = 1.toCInt()

public val NFT_LOOKUP_F_INV: CInt = 1.toCInt() shl 0

public val NFT_DYNSET_OP_ADD: CInt = 0.toCInt()

public val NFT_DYNSET_OP_UPDATE: CInt = 1.toCInt()

public val NFT_DYNSET_F_INV: CInt = 1.toCInt() shl 0

public val NFT_PAYLOAD_LL_HEADER: CInt = 0.toCInt()

public val NFT_PAYLOAD_NETWORK_HEADER: CInt = 1.toCInt()

public val NFT_PAYLOAD_TRANSPORT_HEADER: CInt = 2.toCInt()

public val NFT_PAYLOAD_CSUM_NONE: CInt = 0.toCInt()

public val NFT_PAYLOAD_CSUM_INET: CInt = 1.toCInt()

public val NFT_META_LEN: CInt = 0.toCInt()

public val NFT_META_PROTOCOL: CInt = 1.toCInt()

public val NFT_META_PRIORITY: CInt = 2.toCInt()

public val NFT_META_MARK: CInt = 3.toCInt()

public val NFT_META_IIF: CInt = 4.toCInt()

public val NFT_META_OIF: CInt = 5.toCInt()

public val NFT_META_IIFNAME: CInt = 6.toCInt()

public val NFT_META_OIFNAME: CInt = 7.toCInt()

public val NFT_META_IIFTYPE: CInt = 8.toCInt()

public val NFT_META_OIFTYPE: CInt = 9.toCInt()

public val NFT_META_SKUID: CInt = 10.toCInt()

public val NFT_META_SKGID: CInt = 11.toCInt()

public val NFT_META_NFTRACE: CInt = 12.toCInt()

public val NFT_META_RTCLASSID: CInt = 13.toCInt()

public val NFT_META_SECMARK: CInt = 14.toCInt()

public val NFT_META_NFPROTO: CInt = 15.toCInt()

public val NFT_META_L4PROTO: CInt = 16.toCInt()

public val NFT_META_BRI_IIFNAME: CInt = 17.toCInt()

public val NFT_META_BRI_OIFNAME: CInt = 18.toCInt()

public val NFT_META_PKTTYPE: CInt = 19.toCInt()

public val NFT_META_CPU: CInt = 20.toCInt()

public val NFT_META_IIFGROUP: CInt = 21.toCInt()

public val NFT_META_OIFGROUP: CInt = 22.toCInt()

public val NFT_META_CGROUP: CInt = 23.toCInt()

public val NFT_META_PRANDOM: CInt = 24.toCInt()

public val NFT_CT_STATE: CInt = 0.toCInt()

public val NFT_CT_DIRECTION: CInt = 1.toCInt()

public val NFT_CT_STATUS: CInt = 2.toCInt()

public val NFT_CT_MARK: CInt = 3.toCInt()

public val NFT_CT_SECMARK: CInt = 4.toCInt()

public val NFT_CT_EXPIRATION: CInt = 5.toCInt()

public val NFT_CT_HELPER: CInt = 6.toCInt()

public val NFT_CT_L3PROTOCOL: CInt = 7.toCInt()

public val NFT_CT_SRC: CInt = 8.toCInt()

public val NFT_CT_DST: CInt = 9.toCInt()

public val NFT_CT_PROTOCOL: CInt = 10.toCInt()

public val NFT_CT_PROTO_SRC: CInt = 11.toCInt()

public val NFT_CT_PROTO_DST: CInt = 12.toCInt()

public val NFT_CT_LABELS: CInt = 13.toCInt()

public val NFT_CT_PKTS: CInt = 14.toCInt()

public val NFT_CT_BYTES: CInt = 15.toCInt()

public val NFT_CT_AVGPKT: CInt = 16.toCInt()

public val NFT_CT_ZONE: CInt = 17.toCInt()

public val NFT_CT_EVENTMASK: CInt = 18.toCInt()

public val NFT_CT_SRC_IP: CInt = 19.toCInt()

public val NFT_CT_DST_IP: CInt = 20.toCInt()

public val NFT_CT_SRC_IP6: CInt = 21.toCInt()

public val NFT_CT_DST_IP6: CInt = 22.toCInt()

public val NFT_LIMIT_PKTS: CInt = 0.toCInt()

public val NFT_LIMIT_PKT_BYTES: CInt = 1.toCInt()

public val NFT_LIMIT_F_INV: CInt = 1.toCInt() shl 0

public val NFT_QUEUE_FLAG_BYPASS: CInt = 0x01.toCInt()

public val NFT_QUEUE_FLAG_CPU_FANOUT: CInt = 0x02.toCInt()

public val NFT_QUEUE_FLAG_MASK: CInt = 0x03.toCInt()

public val NFT_QUOTA_F_INV: CInt = 1.toCInt() shl 0

public val NFT_REJECT_ICMP_UNREACH: CInt = 0.toCInt()
