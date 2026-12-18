package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public val SIOCGIFFLAGS: CUlong = 0x00008913u.toCUlong()

public val SIOCSIFFLAGS: CUlong = 0x00008914u.toCUlong()

public val SIOCGIFADDR: CUlong = 0x00008915u.toCUlong()

public val SIOCSIFADDR: CUlong = 0x00008916u.toCUlong()

public val SIOCGIFDSTADDR: CUlong = 0x00008917u.toCUlong()

public val SIOCSIFDSTADDR: CUlong = 0x00008918u.toCUlong()

public val SIOCGIFBRDADDR: CUlong = 0x00008919u.toCUlong()

public val SIOCSIFBRDADDR: CUlong = 0x0000891Au.toCUlong()

public val SIOCGIFNETMASK: CUlong = 0x0000891Bu.toCUlong()

public val SIOCSIFNETMASK: CUlong = 0x0000891Cu.toCUlong()

public val SIOCGIFMETRIC: CUlong = 0x0000891Du.toCUlong()

public val SIOCSIFMETRIC: CUlong = 0x0000891Eu.toCUlong()

public val SIOCGIFMEM: CUlong = 0x0000891Fu.toCUlong()

public val SIOCSIFMEM: CUlong = 0x00008920u.toCUlong()

public val SIOCGIFMTU: CUlong = 0x00008921u.toCUlong()

public val SIOCSIFMTU: CUlong = 0x00008922u.toCUlong()

public val SIOCSIFNAME: CUlong = 0x00008923u.toCUlong()

public val SIOCSIFHWADDR: CUlong = 0x00008924u.toCUlong()

public val SIOCGIFENCAP: CUlong = 0x00008925u.toCUlong()

public val SIOCSIFENCAP: CUlong = 0x00008926u.toCUlong()

public val SIOCGIFHWADDR: CUlong = 0x00008927u.toCUlong()

public val SIOCGIFSLAVE: CUlong = 0x00008929u.toCUlong()

public val SIOCSIFSLAVE: CUlong = 0x00008930u.toCUlong()

public val SIOCADDMULTI: CUlong = 0x00008931u.toCUlong()

public val SIOCDELMULTI: CUlong = 0x00008932u.toCUlong()

public val SIOCGIFINDEX: CUlong = 0x00008933u.toCUlong()

public val SIOGIFINDEX: CUlong by lazy {
    SIOCGIFINDEX
}

public val SIOCSIFPFLAGS: CUlong = 0x00008934u.toCUlong()

public val SIOCGIFPFLAGS: CUlong = 0x00008935u.toCUlong()

public val SIOCDIFADDR: CUlong = 0x00008936u.toCUlong()

public val SIOCSIFHWBROADCAST: CUlong = 0x00008937u.toCUlong()

public val SIOCGIFCOUNT: CUlong = 0x00008938u.toCUlong()

public val SIOCGIFBR: CUlong = 0x00008940u.toCUlong()

public val SIOCSIFBR: CUlong = 0x00008941u.toCUlong()

public val SIOCGIFTXQLEN: CUlong = 0x00008942u.toCUlong()

public val SIOCSIFTXQLEN: CUlong = 0x00008943u.toCUlong()

public val SIOCETHTOOL: CUlong = 0x00008946u.toCUlong()

public val SIOCGMIIPHY: CUlong = 0x00008947u.toCUlong()

public val SIOCGMIIREG: CUlong = 0x00008948u.toCUlong()

public val SIOCSMIIREG: CUlong = 0x00008949u.toCUlong()

public val SIOCWANDEV: CUlong = 0x0000894Au.toCUlong()

public val SIOCOUTQNSD: CUlong = 0x0000894Bu.toCUlong()

public val SIOCGSKNS: CUlong = 0x0000894Cu.toCUlong()

public val SIOCDARP: CUlong = 0x00008953u.toCUlong()

public val SIOCGARP: CUlong = 0x00008954u.toCUlong()

public val SIOCSARP: CUlong = 0x00008955u.toCUlong()

public val SIOCDRARP: CUlong = 0x00008960u.toCUlong()

public val SIOCGRARP: CUlong = 0x00008961u.toCUlong()

public val SIOCSRARP: CUlong = 0x00008962u.toCUlong()

public val SIOCGIFMAP: CUlong = 0x00008970u.toCUlong()

public val SIOCSIFMAP: CUlong = 0x00008971u.toCUlong()

public val SIOCADDDLCI: CUlong = 0x00008980u.toCUlong()

public val SIOCDELDLCI: CUlong = 0x00008981u.toCUlong()

public val SIOCGIFVLAN: CUlong = 0x00008982u.toCUlong()

public val SIOCSIFVLAN: CUlong = 0x00008983u.toCUlong()

public val SIOCBONDENSLAVE: CUlong = 0x00008990u.toCUlong()

public val SIOCBONDRELEASE: CUlong = 0x00008991u.toCUlong()

public val SIOCBONDSETHWADDR: CUlong = 0x00008992u.toCUlong()

public val SIOCBONDSLAVEINFOQUERY: CUlong = 0x00008993u.toCUlong()

public val SIOCBONDINFOQUERY: CUlong = 0x00008994u.toCUlong()

public val SIOCBONDCHANGEACTIVE: CUlong = 0x00008995u.toCUlong()

public val SIOCBRADDBR: CUlong = 0x000089a0u.toCUlong()

public val SIOCBRDELBR: CUlong = 0x000089a1u.toCUlong()

public val SIOCBRADDIF: CUlong = 0x000089a2u.toCUlong()

public val SIOCBRDELIF: CUlong = 0x000089a3u.toCUlong()

public val SIOCSHWTSTAMP: CUlong = 0x000089b0u.toCUlong()

public val SIOCGHWTSTAMP: CUlong = 0x000089b1u.toCUlong()

public val SIOCDEVPRIVATE: CUlong = 0x000089F0u.toCUlong()

public val SIOCPROTOPRIVATE: CUlong = 0x000089E0u.toCUlong()

// linux/module.h
public val MODULE_INIT_IGNORE_MODVERSIONS: CUint = 0x0001u.toCUint()

public val MODULE_INIT_IGNORE_VERMAGIC: CUint = 0x0002u.toCUint()

// linux/netTstamp.h
public val SOF_TIMESTAMPING_TX_HARDWARE: CUint by lazy {
    1u.toCUint() shl 0
}

public val SOF_TIMESTAMPING_TX_SOFTWARE: CUint by lazy {
    1u.toCUint() shl 1
}

public val SOF_TIMESTAMPING_RX_HARDWARE: CUint by lazy {
    1u.toCUint() shl 2
}

public val SOF_TIMESTAMPING_RX_SOFTWARE: CUint by lazy {
    1u.toCUint() shl 3
}

public val SOF_TIMESTAMPING_SOFTWARE: CUint by lazy {
    1u.toCUint() shl 4
}

public val SOF_TIMESTAMPING_SYS_HARDWARE: CUint by lazy {
    1u.toCUint() shl 5
}

public val SOF_TIMESTAMPING_RAW_HARDWARE: CUint by lazy {
    1u.toCUint() shl 6
}

public val SOF_TIMESTAMPING_OPT_ID: CUint by lazy {
    1u.toCUint() shl 7
}

public val SOF_TIMESTAMPING_TX_SCHED: CUint by lazy {
    1u.toCUint() shl 8
}

public val SOF_TIMESTAMPING_TX_ACK: CUint by lazy {
    1u.toCUint() shl 9
}

public val SOF_TIMESTAMPING_OPT_CMSG: CUint by lazy {
    1u.toCUint() shl 10
}

public val SOF_TIMESTAMPING_OPT_TSONLY: CUint by lazy {
    1u.toCUint() shl 11
}

public val SOF_TIMESTAMPING_OPT_STATS: CUint by lazy {
    1u.toCUint() shl 12
}

public val SOF_TIMESTAMPING_OPT_PKTINFO: CUint by lazy {
    1u.toCUint() shl 13
}

public val SOF_TIMESTAMPING_OPT_TX_SWHW: CUint by lazy {
    1u.toCUint() shl 14
}

public val SOF_TIMESTAMPING_BIND_PHC: CUint by lazy {
    1u.toCUint() shl 15
}

public val SOF_TIMESTAMPING_OPT_ID_TCP: CUint by lazy {
    1u.toCUint() shl 16
}

public val SOF_TIMESTAMPING_OPT_RX_FILTER: CUint by lazy {
    1u.toCUint() shl 17
}

public val ENOATTR: CInt by lazy {
    ENODATA
}

// linux/ifAlg.h
public val ALG_SET_KEY: CInt = 1.toCInt()

public val ALG_SET_IV: CInt = 2.toCInt()

public val ALG_SET_OP: CInt = 3.toCInt()

public val ALG_SET_AEAD_ASSOCLEN: CInt = 4.toCInt()

public val ALG_SET_AEAD_AUTHSIZE: CInt = 5.toCInt()

public val ALG_SET_DRBG_ENTROPY: CInt = 6.toCInt()

public val ALG_OP_DECRYPT: CInt = 0.toCInt()

public val ALG_OP_ENCRYPT: CInt = 1.toCInt()

// sys/mman.h
public val MLOCK_ONFAULT: CInt = 0x01.toCInt()

// uapi/linux/vmSockets.h
public val VMADDR_CID_ANY: CUint = 0xFFFFFFFFu.toCUint()

public val VMADDR_CID_HYPERVISOR: CUint = 0u.toCUint()

public val VMADDR_CID_LOCAL: CUint = 1u.toCUint()

public val VMADDR_CID_HOST: CUint = 2u.toCUint()

public val VMADDR_PORT_ANY: CUint = 0xFFFFFFFFu.toCUint()

// uapi/linux/inotify.h
public val IN_ACCESS: UInt = 0x00000001u

public val IN_MODIFY: UInt = 0x00000002u

public val IN_ATTRIB: UInt = 0x00000004u

public val IN_CLOSE_WRITE: UInt = 0x00000008u

public val IN_CLOSE_NOWRITE: UInt = 0x00000010u

public val IN_CLOSE: UInt by lazy {
    IN_CLOSE_WRITE or IN_CLOSE_NOWRITE
}

public val IN_OPEN: UInt = 0x00000020u

public val IN_MOVED_FROM: UInt = 0x00000040u

public val IN_MOVED_TO: UInt = 0x00000080u

public val IN_MOVE: UInt by lazy {
    IN_MOVED_FROM or IN_MOVED_TO
}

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

public val IN_MASK_CREATE: UInt = 0x10000000u

public val IN_MASK_ADD: UInt = 0x20000000u

public val IN_ISDIR: UInt = 0x40000000u

public val IN_ONESHOT: UInt = 0x80000000u

public val IN_ALL_EVENTS: UInt by lazy {
    IN_ACCESS or IN_MODIFY or IN_ATTRIB or IN_CLOSE_WRITE or IN_CLOSE_NOWRITE or IN_OPEN or IN_MOVED_FROM or IN_MOVED_TO or IN_DELETE or IN_CREATE or IN_DELETE_SELF or IN_MOVE_SELF
}

public val IN_CLOEXEC: CInt by lazy {
    O_CLOEXEC
}

public val IN_NONBLOCK: CInt by lazy {
    O_NONBLOCK
}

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

public val FUTEX_LOCK_PI2: CInt = 13.toCInt()

public val FUTEX_PRIVATE_FLAG: CInt = 128.toCInt()

public val FUTEX_CLOCK_REALTIME: CInt = 256.toCInt()

public val FUTEX_CMD_MASK: CInt by lazy {
    (FUTEX_PRIVATE_FLAG or FUTEX_CLOCK_REALTIME).inv()
}

// linux/errqueue.h
public val SO_EE_ORIGIN_NONE: UByte = 0u.toUByte()

public val SO_EE_ORIGIN_LOCAL: UByte = 1u.toUByte()

public val SO_EE_ORIGIN_ICMP: UByte = 2u.toUByte()

public val SO_EE_ORIGIN_ICMP6: UByte = 3u.toUByte()

public val SO_EE_ORIGIN_TXSTATUS: UByte = 4u.toUByte()

public val SO_EE_ORIGIN_TIMESTAMPING: UByte by lazy {
    SO_EE_ORIGIN_TXSTATUS
}

// errno.h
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

public val EWOULDBLOCK: CInt by lazy {
    EAGAIN
}

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

// linux/sched.h
public val SCHED_NORMAL: CInt = 0.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val SCHED_BATCH: CInt = 3.toCInt()

public val SCHED_IDLE: CInt = 5.toCInt()

public val SCHED_DEADLINE: CInt = 6.toCInt()

public val SCHED_RESET_ON_FORK: CInt = 0x40000000.toCInt()

public val CLONE_PIDFD: CInt = 0x1000.toCInt()

public val CLONE_CLEAR_SIGHAND: CUlonglong = 0x100000000uL.toCUlonglong()

public val CLONE_INTO_CGROUP: CUlonglong = 0x200000000uL.toCUlonglong()

// linux/membarrier.h
public val MEMBARRIER_CMD_QUERY: CInt = 0.toCInt()

public val MEMBARRIER_CMD_GLOBAL: CInt by lazy {
    1.toCInt() shl 0
}

public val MEMBARRIER_CMD_GLOBAL_EXPEDITED: CInt by lazy {
    1.toCInt() shl 1
}

public val MEMBARRIER_CMD_REGISTER_GLOBAL_EXPEDITED: CInt by lazy {
    1.toCInt() shl 2
}

public val MEMBARRIER_CMD_PRIVATE_EXPEDITED: CInt by lazy {
    1.toCInt() shl 3
}

public val MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED: CInt by lazy {
    1.toCInt() shl 4
}

public val MEMBARRIER_CMD_PRIVATE_EXPEDITED_SYNC_CORE: CInt by lazy {
    1.toCInt() shl 5
}

public val MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED_SYNC_CORE: CInt by lazy {
    1.toCInt() shl 6
}

public val MEMBARRIER_CMD_PRIVATE_EXPEDITED_RSEQ: CInt by lazy {
    1.toCInt() shl 7
}

public val MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED_RSEQ: CInt by lazy {
    1.toCInt() shl 8
}

// linux/mempolicy.h
public val MPOL_DEFAULT: CInt = 0.toCInt()

public val MPOL_PREFERRED: CInt = 1.toCInt()

public val MPOL_BIND: CInt = 2.toCInt()

public val MPOL_INTERLEAVE: CInt = 3.toCInt()

public val MPOL_LOCAL: CInt = 4.toCInt()

public val MPOL_F_NUMA_BALANCING: CInt by lazy {
    1.toCInt() shl 13
}

public val MPOL_F_RELATIVE_NODES: CInt by lazy {
    1.toCInt() shl 14
}

public val MPOL_F_STATIC_NODES: CInt by lazy {
    1.toCInt() shl 15
}

// bits/seekConstants.h
public val SEEK_DATA: CInt = 3.toCInt()

public val SEEK_HOLE: CInt = 4.toCInt()

// sys/socket.h
public val AF_NFC: CInt = 39.toCInt()

public val AF_VSOCK: CInt = 40.toCInt()

public val PF_NFC: CInt by lazy {
    AF_NFC
}

public val PF_VSOCK: CInt by lazy {
    AF_VSOCK
}

public val SOMAXCONN: CInt = 128.toCInt()

// sys/systemProperties.h
public val PROP_VALUE_MAX: CInt = 92.toCInt()

public val PROP_NAME_MAX: CInt = 32.toCInt()

// sys/prctl.h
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

public val PR_FP_MODE_FR: CInt by lazy {
    1.toCInt() shl 0
}

public val PR_FP_MODE_FRE: CInt by lazy {
    1.toCInt() shl 1
}

public val PR_CAP_AMBIENT: CInt = 47.toCInt()

public val PR_CAP_AMBIENT_IS_SET: CInt = 1.toCInt()

public val PR_CAP_AMBIENT_RAISE: CInt = 2.toCInt()

public val PR_CAP_AMBIENT_LOWER: CInt = 3.toCInt()

public val PR_CAP_AMBIENT_CLEAR_ALL: CInt = 4.toCInt()

public val PR_SVE_SET_VL: CInt = 50.toCInt()

public val PR_SVE_SET_VL_ONEXEC: CInt by lazy {
    1.toCInt() shl 18
}

public val PR_SVE_GET_VL: CInt = 51.toCInt()

public val PR_SVE_VL_LEN_MASK: CInt = 0xffff.toCInt()

public val PR_SVE_VL_INHERIT: CInt by lazy {
    1.toCInt() shl 17
}

public val PR_GET_SPECULATION_CTRL: CInt = 52.toCInt()

public val PR_SET_SPECULATION_CTRL: CInt = 53.toCInt()

public val PR_SPEC_STORE_BYPASS: CInt = 0.toCInt()

public val PR_SPEC_INDIRECT_BRANCH: CInt = 1.toCInt()

public val PR_SPEC_L1D_FLUSH: CInt = 2.toCInt()

public val PR_SPEC_NOT_AFFECTED: CInt = 0.toCInt()

public val PR_SPEC_PRCTL: CUlong by lazy {
    1u.toCUlong() shl 0
}

public val PR_SPEC_ENABLE: CUlong by lazy {
    1u.toCUlong() shl 1
}

public val PR_SPEC_DISABLE: CUlong by lazy {
    1u.toCUlong() shl 2
}

public val PR_SPEC_FORCE_DISABLE: CUlong by lazy {
    1u.toCUlong() shl 3
}

public val PR_SPEC_DISABLE_NOEXEC: CUlong by lazy {
    1u.toCUlong() shl 4
}

public val PR_PAC_RESET_KEYS: CInt = 54.toCInt()

public val PR_PAC_APIAKEY: CUlong by lazy {
    1u.toCUlong() shl 0
}

public val PR_PAC_APIBKEY: CUlong by lazy {
    1u.toCUlong() shl 1
}

public val PR_PAC_APDAKEY: CUlong by lazy {
    1u.toCUlong() shl 2
}

public val PR_PAC_APDBKEY: CUlong by lazy {
    1u.toCUlong() shl 3
}

public val PR_PAC_APGAKEY: CUlong by lazy {
    1u.toCUlong() shl 4
}

public val PR_SET_TAGGED_ADDR_CTRL: CInt = 55.toCInt()

public val PR_GET_TAGGED_ADDR_CTRL: CInt = 56.toCInt()

public val PR_TAGGED_ADDR_ENABLE: CUlong by lazy {
    1u.toCUlong() shl 0
}

public val PR_MTE_TCF_NONE: CUlong = 0u.toCUlong()

public val PR_MTE_TCF_SYNC: CUlong by lazy {
    1u.toCUlong() shl 1
}

public val PR_MTE_TCF_ASYNC: CUlong by lazy {
    1u.toCUlong() shl 2
}

public val PR_MTE_TCF_MASK: CUlong by lazy {
    PR_MTE_TCF_SYNC or PR_MTE_TCF_ASYNC
}

public val PR_MTE_TAG_SHIFT: CUlong = 3u.toCUlong()

public val PR_MTE_TAG_MASK: CUlong by lazy {
    0xffffu.toCUlong() shl PR_MTE_TAG_SHIFT.toInt()
}

public val PR_MTE_TCF_SHIFT: CUlong = 1u.toCUlong()

public val PR_SET_IO_FLUSHER: CInt = 57.toCInt()

public val PR_GET_IO_FLUSHER: CInt = 58.toCInt()

public val PR_SET_SYSCALL_USER_DISPATCH: CInt = 59.toCInt()

public val PR_SYS_DISPATCH_OFF: CInt = 0.toCInt()

public val PR_SYS_DISPATCH_ON: CInt = 1.toCInt()

public val SYSCALL_DISPATCH_FILTER_ALLOW: CInt = 0.toCInt()

public val SYSCALL_DISPATCH_FILTER_BLOCK: CInt = 1.toCInt()

public val PR_PAC_SET_ENABLED_KEYS: CInt = 60.toCInt()

public val PR_PAC_GET_ENABLED_KEYS: CInt = 61.toCInt()

public val PR_SCHED_CORE: CInt = 62.toCInt()

public val PR_SCHED_CORE_GET: CInt = 0.toCInt()

public val PR_SCHED_CORE_CREATE: CInt = 1.toCInt()

public val PR_SCHED_CORE_SHARE_TO: CInt = 2.toCInt()

public val PR_SCHED_CORE_SHARE_FROM: CInt = 3.toCInt()

public val PR_SCHED_CORE_MAX: CInt = 4.toCInt()

public val PR_SCHED_CORE_SCOPE_THREAD: CInt = 0.toCInt()

public val PR_SCHED_CORE_SCOPE_THREAD_GROUP: CInt = 1.toCInt()

public val PR_SCHED_CORE_SCOPE_PROCESS_GROUP: CInt = 2.toCInt()

public val PR_SME_SET_VL: CInt = 63.toCInt()

public val PR_SME_SET_VL_ONEXEC: CInt by lazy {
    1.toCInt() shl 18
}

public val PR_SME_GET_VL: CInt = 64.toCInt()

public val PR_SME_VL_LEN_MASK: CInt = 0xffff.toCInt()

public val PR_SME_VL_INHERIT: CInt by lazy {
    1.toCInt() shl 17
}

public val PR_SET_MDWE: CInt = 65.toCInt()

public val PR_MDWE_REFUSE_EXEC_GAIN: CUlong by lazy {
    1u.toCUlong() shl 0
}

public val PR_MDWE_NO_INHERIT: CUlong by lazy {
    1u.toCUlong() shl 1
}

public val PR_GET_MDWE: CInt = 66.toCInt()

public val PR_SET_VMA: CInt = 0x53564d41.toCInt()

public val PR_SET_VMA_ANON_NAME: CInt = 0.toCInt()

public val PR_GET_AUXV: CInt = 0x41555856.toCInt()

public val PR_SET_MEMORY_MERGE: CInt = 67.toCInt()

public val PR_GET_MEMORY_MERGE: CInt = 68.toCInt()

public val PR_RISCV_V_SET_CONTROL: CInt = 69.toCInt()

public val PR_RISCV_V_GET_CONTROL: CInt = 70.toCInt()

public val PR_RISCV_V_VSTATE_CTRL_DEFAULT: CInt = 0.toCInt()

public val PR_RISCV_V_VSTATE_CTRL_OFF: CInt = 1.toCInt()

public val PR_RISCV_V_VSTATE_CTRL_ON: CInt = 2.toCInt()

public val PR_RISCV_V_VSTATE_CTRL_INHERIT: CInt by lazy {
    1.toCInt() shl 4
}

public val PR_RISCV_V_VSTATE_CTRL_CUR_MASK: CInt = 0x3.toCInt()

public val PR_RISCV_V_VSTATE_CTRL_NEXT_MASK: CInt = 0xc.toCInt()

public val PR_RISCV_V_VSTATE_CTRL_MASK: CInt = 0x1f.toCInt()

// linux/ifAddr.h
public val IFA_UNSPEC: CUshort = 0u.toCUshort()

public val IFA_ADDRESS: CUshort = 1u.toCUshort()

public val IFA_LOCAL: CUshort = 2u.toCUshort()

public val IFA_LABEL: CUshort = 3u.toCUshort()

public val IFA_BROADCAST: CUshort = 4u.toCUshort()

public val IFA_ANYCAST: CUshort = 5u.toCUshort()

public val IFA_CACHEINFO: CUshort = 6u.toCUshort()

public val IFA_MULTICAST: CUshort = 7u.toCUshort()

public val IFA_F_SECONDARY: UInt = 0x01u

public val IFA_F_TEMPORARY: UInt = 0x01u

public val IFA_F_NODAD: UInt = 0x02u

public val IFA_F_OPTIMISTIC: UInt = 0x04u

public val IFA_F_DADFAILED: UInt = 0x08u

public val IFA_F_HOMEADDRESS: UInt = 0x10u

public val IFA_F_DEPRECATED: UInt = 0x20u

public val IFA_F_TENTATIVE: UInt = 0x40u

public val IFA_F_PERMANENT: UInt = 0x80u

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

public val IFLA_TARGET_NETNSID: CUshort by lazy {
    IFLA_IF_NETNSID
}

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

public val IFLA_DEVLINK_PORT: CUshort = 62u.toCUshort()

public val IFLA_GSO_IPV4_MAX_SIZE: CUshort = 63u.toCUshort()

public val IFLA_GRO_IPV4_MAX_SIZE: CUshort = 64u.toCUshort()

public val IFLA_INFO_UNSPEC: CUshort = 0u.toCUshort()

public val IFLA_INFO_KIND: CUshort = 1u.toCUshort()

public val IFLA_INFO_DATA: CUshort = 2u.toCUshort()

public val IFLA_INFO_XSTATS: CUshort = 3u.toCUshort()

public val IFLA_INFO_SLAVE_KIND: CUshort = 4u.toCUshort()

public val IFLA_INFO_SLAVE_DATA: CUshort = 5u.toCUshort()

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

public val RTMSG_NEWDEVICE: UInt = 0x11u

public val RTMSG_DELDEVICE: UInt = 0x12u

public val RTMSG_NEWROUTE: UInt = 0x21u

public val RTMSG_DELROUTE: UInt = 0x22u

public val CTL_KERN: CInt = 1.toCInt()

public val CTL_VM: CInt = 2.toCInt()

public val CTL_NET: CInt = 3.toCInt()

public val CTL_FS: CInt = 5.toCInt()

public val CTL_DEBUG: CInt = 6.toCInt()

public val CTL_DEV: CInt = 7.toCInt()

public val CTL_BUS: CInt = 8.toCInt()

public val CTL_ABI: CInt = 9.toCInt()

public val CTL_CPU: CInt = 10.toCInt()

public val CTL_BUS_ISA: CInt = 1.toCInt()

public val INOTIFY_MAX_USER_INSTANCES: CInt = 1.toCInt()

public val INOTIFY_MAX_USER_WATCHES: CInt = 2.toCInt()

public val INOTIFY_MAX_QUEUED_EVENTS: CInt = 3.toCInt()

public val KERN_OSTYPE: CInt = 1.toCInt()

public val KERN_OSRELEASE: CInt = 2.toCInt()

public val KERN_OSREV: CInt = 3.toCInt()

public val KERN_VERSION: CInt = 4.toCInt()

public val KERN_SECUREMASK: CInt = 5.toCInt()

public val KERN_PROF: CInt = 6.toCInt()

public val KERN_NODENAME: CInt = 7.toCInt()

public val KERN_DOMAINNAME: CInt = 8.toCInt()

public val KERN_PANIC: CInt = 15.toCInt()

public val KERN_REALROOTDEV: CInt = 16.toCInt()

public val KERN_SPARC_REBOOT: CInt = 21.toCInt()

public val KERN_CTLALTDEL: CInt = 22.toCInt()

public val KERN_PRINTK: CInt = 23.toCInt()

public val KERN_NAMETRANS: CInt = 24.toCInt()

public val KERN_PPC_HTABRECLAIM: CInt = 25.toCInt()

public val KERN_PPC_ZEROPAGED: CInt = 26.toCInt()

public val KERN_PPC_POWERSAVE_NAP: CInt = 27.toCInt()

public val KERN_MODPROBE: CInt = 28.toCInt()

public val KERN_SG_BIG_BUFF: CInt = 29.toCInt()

public val KERN_ACCT: CInt = 30.toCInt()

public val KERN_PPC_L2CR: CInt = 31.toCInt()

public val KERN_RTSIGNR: CInt = 32.toCInt()

public val KERN_RTSIGMAX: CInt = 33.toCInt()

public val KERN_SHMMAX: CInt = 34.toCInt()

public val KERN_MSGMAX: CInt = 35.toCInt()

public val KERN_MSGMNB: CInt = 36.toCInt()

public val KERN_MSGPOOL: CInt = 37.toCInt()

public val KERN_SYSRQ: CInt = 38.toCInt()

public val KERN_MAX_THREADS: CInt = 39.toCInt()

public val KERN_RANDOM: CInt = 40.toCInt()

public val KERN_SHMALL: CInt = 41.toCInt()

public val KERN_MSGMNI: CInt = 42.toCInt()

public val KERN_SEM: CInt = 43.toCInt()

public val KERN_SPARC_STOP_A: CInt = 44.toCInt()

public val KERN_SHMMNI: CInt = 45.toCInt()

public val KERN_OVERFLOWUID: CInt = 46.toCInt()

public val KERN_OVERFLOWGID: CInt = 47.toCInt()

public val KERN_SHMPATH: CInt = 48.toCInt()

public val KERN_HOTPLUG: CInt = 49.toCInt()

public val KERN_IEEE_EMULATION_WARNINGS: CInt = 50.toCInt()

public val KERN_S390_USER_DEBUG_LOGGING: CInt = 51.toCInt()

public val KERN_CORE_USES_PID: CInt = 52.toCInt()

public val KERN_TAINTED: CInt = 53.toCInt()

public val KERN_CADPID: CInt = 54.toCInt()

public val KERN_PIDMAX: CInt = 55.toCInt()

public val KERN_CORE_PATTERN: CInt = 56.toCInt()

public val KERN_PANIC_ON_OOPS: CInt = 57.toCInt()

public val KERN_HPPA_PWRSW: CInt = 58.toCInt()

public val KERN_HPPA_UNALIGNED: CInt = 59.toCInt()

public val KERN_PRINTK_RATELIMIT: CInt = 60.toCInt()

public val KERN_PRINTK_RATELIMIT_BURST: CInt = 61.toCInt()

public val KERN_PTY: CInt = 62.toCInt()

public val KERN_NGROUPS_MAX: CInt = 63.toCInt()

public val KERN_SPARC_SCONS_PWROFF: CInt = 64.toCInt()

public val KERN_HZ_TIMER: CInt = 65.toCInt()

public val KERN_UNKNOWN_NMI_PANIC: CInt = 66.toCInt()

public val KERN_BOOTLOADER_TYPE: CInt = 67.toCInt()

public val KERN_RANDOMIZE: CInt = 68.toCInt()

public val KERN_SETUID_DUMPABLE: CInt = 69.toCInt()

public val KERN_SPIN_RETRY: CInt = 70.toCInt()

public val KERN_ACPI_VIDEO_FLAGS: CInt = 71.toCInt()

public val KERN_IA64_UNALIGNED: CInt = 72.toCInt()

public val KERN_COMPAT_LOG: CInt = 73.toCInt()

public val KERN_MAX_LOCK_DEPTH: CInt = 74.toCInt()

public val VM_OVERCOMMIT_MEMORY: CInt = 5.toCInt()

public val VM_PAGE_CLUSTER: CInt = 10.toCInt()

public val VM_DIRTY_BACKGROUND: CInt = 11.toCInt()

public val VM_DIRTY_RATIO: CInt = 12.toCInt()

public val VM_DIRTY_WB_CS: CInt = 13.toCInt()

public val VM_DIRTY_EXPIRE_CS: CInt = 14.toCInt()

public val VM_NR_PDFLUSH_THREADS: CInt = 15.toCInt()

public val VM_OVERCOMMIT_RATIO: CInt = 16.toCInt()

public val VM_PAGEBUF: CInt = 17.toCInt()

public val VM_HUGETLB_PAGES: CInt = 18.toCInt()

public val VM_SWAPPINESS: CInt = 19.toCInt()

public val VM_LOWMEM_RESERVE_RATIO: CInt = 20.toCInt()

public val VM_MIN_FREE_KBYTES: CInt = 21.toCInt()

public val VM_MAX_MAP_COUNT: CInt = 22.toCInt()

public val VM_LAPTOP_MODE: CInt = 23.toCInt()

public val VM_BLOCK_DUMP: CInt = 24.toCInt()

public val VM_HUGETLB_GROUP: CInt = 25.toCInt()

public val VM_VFS_CACHE_PRESSURE: CInt = 26.toCInt()

public val VM_LEGACY_VA_LAYOUT: CInt = 27.toCInt()

public val VM_SWAP_TOKEN_TIMEOUT: CInt = 28.toCInt()

public val VM_DROP_PAGECACHE: CInt = 29.toCInt()

public val VM_PERCPU_PAGELIST_FRACTION: CInt = 30.toCInt()

public val VM_ZONE_RECLAIM_MODE: CInt = 31.toCInt()

public val VM_MIN_UNMAPPED: CInt = 32.toCInt()

public val VM_PANIC_ON_OOM: CInt = 33.toCInt()

public val VM_VDSO_ENABLED: CInt = 34.toCInt()

public val NET_CORE: CInt = 1.toCInt()

public val NET_ETHER: CInt = 2.toCInt()

public val NET_802: CInt = 3.toCInt()

public val NET_UNIX: CInt = 4.toCInt()

public val NET_IPV4: CInt = 5.toCInt()

public val NET_IPX: CInt = 6.toCInt()

public val NET_ATALK: CInt = 7.toCInt()

public val NET_NETROM: CInt = 8.toCInt()

public val NET_AX25: CInt = 9.toCInt()

public val NET_BRIDGE: CInt = 10.toCInt()

public val NET_ROSE: CInt = 11.toCInt()

public val NET_IPV6: CInt = 12.toCInt()

public val NET_X25: CInt = 13.toCInt()

public val NET_TR: CInt = 14.toCInt()

public val NET_DECNET: CInt = 15.toCInt()

public val NET_ECONET: CInt = 16.toCInt()

public val NET_SCTP: CInt = 17.toCInt()

public val NET_LLC: CInt = 18.toCInt()

public val NET_NETFILTER: CInt = 19.toCInt()

public val NET_DCCP: CInt = 20.toCInt()

public val HUGETLB_FLAG_ENCODE_SHIFT: CInt = 26.toCInt()

public val MAP_HUGE_SHIFT: CInt by lazy {
    HUGETLB_FLAG_ENCODE_SHIFT
}

// include/linux/sched.h
public val PF_VCPU: CInt = 0x00000001.toCInt()

public val PF_IDLE: CInt = 0x00000002.toCInt()

public val PF_EXITING: CInt = 0x00000004.toCInt()

public val PF_POSTCOREDUMP: CInt = 0x00000008.toCInt()

public val PF_IO_WORKER: CInt = 0x00000010.toCInt()

public val PF_WQ_WORKER: CInt = 0x00000020.toCInt()

public val PF_FORKNOEXEC: CInt = 0x00000040.toCInt()

public val PF_MCE_PROCESS: CInt = 0x00000080.toCInt()

public val PF_SUPERPRIV: CInt = 0x00000100.toCInt()

public val PF_DUMPCORE: CInt = 0x00000200.toCInt()

public val PF_SIGNALED: CInt = 0x00000400.toCInt()

public val PF_MEMALLOC: CInt = 0x00000800.toCInt()

public val PF_NPROC_EXCEEDED: CInt = 0x00001000.toCInt()

public val PF_USED_MATH: CInt = 0x00002000.toCInt()

public val PF_USER_WORKER: CInt = 0x00004000.toCInt()

public val PF_NOFREEZE: CInt = 0x00008000.toCInt()

public val PF_KSWAPD: CInt = 0x00020000.toCInt()

public val PF_MEMALLOC_NOFS: CInt = 0x00040000.toCInt()

public val PF_MEMALLOC_NOIO: CInt = 0x00080000.toCInt()

public val PF_LOCAL_THROTTLE: CInt = 0x00100000.toCInt()

public val PF_KTHREAD: CInt = 0x00200000.toCInt()

public val PF_RANDOMIZE: CInt = 0x00400000.toCInt()

public val PF_NO_SETAFFINITY: CInt = 0x04000000.toCInt()

public val PF_MCE_EARLY: CInt = 0x08000000.toCInt()

public val PF_MEMALLOC_PIN: CInt = 0x10000000.toCInt()

public val PF_SUSPEND_TASK: CInt = 0x80000000L.toCInt()

public val KLOG_CLOSE: CInt = 0.toCInt()

public val KLOG_OPEN: CInt = 1.toCInt()

public val KLOG_READ: CInt = 2.toCInt()

public val KLOG_READ_ALL: CInt = 3.toCInt()

public val KLOG_READ_CLEAR: CInt = 4.toCInt()

public val KLOG_CLEAR: CInt = 5.toCInt()

public val KLOG_CONSOLE_OFF: CInt = 6.toCInt()

public val KLOG_CONSOLE_ON: CInt = 7.toCInt()

public val KLOG_CONSOLE_LEVEL: CInt = 8.toCInt()

public val KLOG_SIZE_UNREAD: CInt = 9.toCInt()

public val KLOG_SIZE_BUFFER: CInt = 10.toCInt()

// From NDK's linux/auxvec.h
public val AT_NULL: CUlong = 0u.toCUlong()

public val AT_IGNORE: CUlong = 1u.toCUlong()

public val AT_EXECFD: CUlong = 2u.toCUlong()

public val AT_PHDR: CUlong = 3u.toCUlong()

public val AT_PHENT: CUlong = 4u.toCUlong()

public val AT_PHNUM: CUlong = 5u.toCUlong()

public val AT_PAGESZ: CUlong = 6u.toCUlong()

public val AT_BASE: CUlong = 7u.toCUlong()

public val AT_FLAGS: CUlong = 8u.toCUlong()

public val AT_ENTRY: CUlong = 9u.toCUlong()

public val AT_NOTELF: CUlong = 10u.toCUlong()

public val AT_UID: CUlong = 11u.toCUlong()

public val AT_EUID: CUlong = 12u.toCUlong()

public val AT_GID: CUlong = 13u.toCUlong()

public val AT_EGID: CUlong = 14u.toCUlong()

public val AT_PLATFORM: CUlong = 15u.toCUlong()

public val AT_HWCAP: CUlong = 16u.toCUlong()

public val AT_CLKTCK: CUlong = 17u.toCUlong()

public val AT_SECURE: CUlong = 23u.toCUlong()

public val AT_BASE_PLATFORM: CUlong = 24u.toCUlong()

public val AT_RANDOM: CUlong = 25u.toCUlong()

public val AT_HWCAP2: CUlong = 26u.toCUlong()

public val AT_RSEQ_FEATURE_SIZE: CUlong = 27u.toCUlong()

public val AT_RSEQ_ALIGN: CUlong = 28u.toCUlong()

public val AT_HWCAP3: CUlong = 29u.toCUlong()

public val AT_HWCAP4: CUlong = 30u.toCUlong()

public val AT_EXECFN: CUlong = 31u.toCUlong()

public val AT_MINSIGSTKSZ: CUlong = 51u.toCUlong()

// siginfo.h
public val SI_DETHREAD: CInt by lazy {
    -7.toCInt()
}

public val TRAP_PERF: CInt = 6.toCInt()

// Most `* _SUPER_MAGIC` constants are defined at the `linuxLike` level; the
// following are only available on newer Linux versions than the versions
// currently used in CI in some configurations, so we define them here.
public val XFS_SUPER_MAGIC: CLong = 0x58465342.toCLong()

public val SEM_FAILED: MutPtr by lazy {
    MutPtr(0L)
}
