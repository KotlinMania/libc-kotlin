@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.emscripten

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val MS_NOUSER: CUlong = 0x80000000u.toCUlong()

public val MS_RMT_MASK: CUlong = 0x02800051u.toCUlong()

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

public val RLIM_INFINITY: RlimT = 0uL.inv()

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

public val AT_EACCESS: CInt = 0x200.toCInt()

public val S_IEXEC: ModeT = 64u

public val S_IWRITE: ModeT = 128u

public val S_IREAD: ModeT = 256u

public val F_LOCK: CInt = 1.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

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

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 24u.toUsize()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(size = UByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex()) { 0u.toUByte() }, fieldLayout = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_MUTEX_T.toIndex()))

public val SIZEOF_PTHREAD_COND_T: Usize = 48u.toUsize()

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(size = UByteArray(SIZEOF_PTHREAD_COND_T.toIndex()) { 0u.toUByte() })

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 32u.toUsize()

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(size = UByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex()) { 0u.toUByte() }, fieldLayout = PrimitiveArrayLayouts.uByteArray(SIZEOF_PTHREAD_RWLOCK_T.toIndex()))

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_NORMAL

public val PTHREAD_PROCESS_PRIVATE: CInt = 0.toCInt()

public val PTHREAD_PROCESS_SHARED: CInt = 1.toCInt()

public val SCHED_OTHER: CInt = 0.toCInt()

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_RR: CInt = 2.toCInt()

public val SCHED_BATCH: CInt = 3.toCInt()

public val SCHED_IDLE: CInt = 5.toCInt()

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

public val LOG_NFACILITIES: CInt = 24.toCInt()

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

public val MREMAP_MAYMOVE: CInt = 1.toCInt()

public val MREMAP_FIXED: CInt = 2.toCInt()

public val ITIMER_REAL: CInt = 0.toCInt()

public val ITIMER_VIRTUAL: CInt = 1.toCInt()

public val ITIMER_PROF: CInt = 2.toCInt()

public val POSIX_VDISABLE: CcT = 0u.toCUchar()

public val FALLOC_FL_KEEP_SIZE: CInt = 0x01.toCInt()

public val FALLOC_FL_PUNCH_HOLE: CInt = 0x02.toCInt()

public val NCCS: Usize = 32u.toUsize()

public val O_TRUNC: CInt = 512.toCInt()

public val O_NOATIME: CInt = 262144.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

// Defined as wasi value.
public val EPERM: CInt = 63.toCInt()

public val ENOENT: CInt = 44.toCInt()

public val ESRCH: CInt = 71.toCInt()

public val EINTR: CInt = 27.toCInt()

public val EIO: CInt = 29.toCInt()

public val ENXIO: CInt = 60.toCInt()

public val E2BIG: CInt = 1.toCInt()

public val ENOEXEC: CInt = 45.toCInt()

public val EBADF: CInt = 8.toCInt()

public val ECHILD: CInt = 12.toCInt()

public val EAGAIN: CInt = 6.toCInt()

public val ENOMEM: CInt = 48.toCInt()

public val EACCES: CInt = 2.toCInt()

public val EFAULT: CInt = 21.toCInt()

public val ENOTBLK: CInt = 105.toCInt()

public val EBUSY: CInt = 10.toCInt()

public val EEXIST: CInt = 20.toCInt()

public val EXDEV: CInt = 75.toCInt()

public val ENODEV: CInt = 43.toCInt()

public val ENOTDIR: CInt = 54.toCInt()

public val EISDIR: CInt = 31.toCInt()

public val EINVAL: CInt = 28.toCInt()

public val ENFILE: CInt = 41.toCInt()

public val EMFILE: CInt = 33.toCInt()

public val ENOTTY: CInt = 59.toCInt()

public val ETXTBSY: CInt = 74.toCInt()

public val EFBIG: CInt = 22.toCInt()

public val ENOSPC: CInt = 51.toCInt()

public val ESPIPE: CInt = 70.toCInt()

public val EROFS: CInt = 69.toCInt()

public val EMLINK: CInt = 34.toCInt()

public val EPIPE: CInt = 64.toCInt()

public val EDOM: CInt = 18.toCInt()

public val ERANGE: CInt = 68.toCInt()

public val EWOULDBLOCK: CInt = EAGAIN

public val ENOLINK: CInt = 47.toCInt()

public val EPROTO: CInt = 65.toCInt()

public val EDEADLK: CInt = 16.toCInt()

public val EDEADLOCK: CInt = EDEADLK

public val ENAMETOOLONG: CInt = 37.toCInt()

public val ENOLCK: CInt = 46.toCInt()

public val ENOSYS: CInt = 52.toCInt()

public val ENOTEMPTY: CInt = 55.toCInt()

public val ELOOP: CInt = 32.toCInt()

public val ENOMSG: CInt = 49.toCInt()

public val EIDRM: CInt = 24.toCInt()

public val EMULTIHOP: CInt = 36.toCInt()

public val EBADMSG: CInt = 9.toCInt()

public val EOVERFLOW: CInt = 61.toCInt()

public val EILSEQ: CInt = 25.toCInt()

public val ENOTSOCK: CInt = 57.toCInt()

public val EDESTADDRREQ: CInt = 17.toCInt()

public val EMSGSIZE: CInt = 35.toCInt()

public val EPROTOTYPE: CInt = 67.toCInt()

public val ENOPROTOOPT: CInt = 50.toCInt()

public val EPROTONOSUPPORT: CInt = 66.toCInt()

public val EAFNOSUPPORT: CInt = 5.toCInt()

public val EADDRINUSE: CInt = 3.toCInt()

public val EADDRNOTAVAIL: CInt = 4.toCInt()

public val ENETDOWN: CInt = 38.toCInt()

public val ENETUNREACH: CInt = 40.toCInt()

public val ENETRESET: CInt = 39.toCInt()

public val ECONNABORTED: CInt = 13.toCInt()

public val ECONNRESET: CInt = 15.toCInt()

public val ENOBUFS: CInt = 42.toCInt()

public val EISCONN: CInt = 30.toCInt()

public val ENOTCONN: CInt = 53.toCInt()

public val ETIMEDOUT: CInt = 73.toCInt()

public val ECONNREFUSED: CInt = 14.toCInt()

public val EHOSTUNREACH: CInt = 23.toCInt()

public val EALREADY: CInt = 7.toCInt()

public val EINPROGRESS: CInt = 26.toCInt()

public val ESTALE: CInt = 72.toCInt()

public val EDQUOT: CInt = 19.toCInt()

public val ECANCELED: CInt = 11.toCInt()

public val EOWNERDEAD: CInt = 62.toCInt()

public val ENOTRECOVERABLE: CInt = 56.toCInt()

public val ENOSTR: CInt = 100.toCInt()

public val EBFONT: CInt = 101.toCInt()

public val EBADSLT: CInt = 102.toCInt()

public val EBADRQC: CInt = 103.toCInt()

public val ENOANO: CInt = 104.toCInt()

public val ECHRNG: CInt = 106.toCInt()

public val EL3HLT: CInt = 107.toCInt()

public val EL3RST: CInt = 108.toCInt()

public val ELNRNG: CInt = 109.toCInt()

public val EUNATCH: CInt = 110.toCInt()

public val ENOCSI: CInt = 111.toCInt()

public val EL2HLT: CInt = 112.toCInt()

public val EBADE: CInt = 113.toCInt()

public val EBADR: CInt = 114.toCInt()

public val EXFULL: CInt = 115.toCInt()

public val ENODATA: CInt = 116.toCInt()

public val ETIME: CInt = 117.toCInt()

public val ENOSR: CInt = 118.toCInt()

public val ENONET: CInt = 119.toCInt()

public val ENOPKG: CInt = 120.toCInt()

public val EREMOTE: CInt = 121.toCInt()

public val EADV: CInt = 122.toCInt()

public val ESRMNT: CInt = 123.toCInt()

public val ECOMM: CInt = 124.toCInt()

public val EDOTDOT: CInt = 125.toCInt()

public val ENOTUNIQ: CInt = 126.toCInt()

public val EBADFD: CInt = 127.toCInt()

public val EREMCHG: CInt = 128.toCInt()

public val ELIBACC: CInt = 129.toCInt()

public val ELIBBAD: CInt = 130.toCInt()

public val ELIBSCN: CInt = 131.toCInt()

public val ELIBMAX: CInt = 132.toCInt()

public val ELIBEXEC: CInt = 133.toCInt()

public val ERESTART: CInt = 134.toCInt()

public val ESTRPIPE: CInt = 135.toCInt()

public val EUSERS: CInt = 136.toCInt()

public val ESOCKTNOSUPPORT: CInt = 137.toCInt()

public val EOPNOTSUPP: CInt = 138.toCInt()

public val ENOTSUP: CInt = EOPNOTSUPP

public val EPFNOSUPPORT: CInt = 139.toCInt()

public val ESHUTDOWN: CInt = 140.toCInt()

public val ETOOMANYREFS: CInt = 141.toCInt()

public val EHOSTDOWN: CInt = 142.toCInt()

public val EUCLEAN: CInt = 143.toCInt()

public val ENOTNAM: CInt = 144.toCInt()

public val ENAVAIL: CInt = 145.toCInt()

public val EISNAM: CInt = 146.toCInt()

public val EREMOTEIO: CInt = 147.toCInt()

public val ENOMEDIUM: CInt = 148.toCInt()

public val EMEDIUMTYPE: CInt = 149.toCInt()

public val ENOKEY: CInt = 150.toCInt()

public val EKEYEXPIRED: CInt = 151.toCInt()

public val EKEYREVOKED: CInt = 152.toCInt()

public val EKEYREJECTED: CInt = 153.toCInt()

public val ERFKILL: CInt = 154.toCInt()

public val EHWPOISON: CInt = 155.toCInt()

public val EL2NSYNC: CInt = 156.toCInt()

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val BUFSIZ: CUint = 1024u.toCUint()

public val TMP_MAX: CUint = 10000u.toCUint()

public val FOPEN_MAX: CUint = 1000u.toCUint()

public val O_PATH: CInt = 2097152.toCInt()

public val O_EXEC: CInt = 2097152.toCInt()

public val O_SEARCH: CInt = 2097152.toCInt()

public val O_ACCMODE: CInt = 2097155.toCInt()

public val O_NONBLOCK: CInt = 2048.toCInt()

public val O_NDELAY: CInt = O_NONBLOCK

public val NI_MAXHOST: SocklenT = 255u

public val PTHREAD_STACK_MIN: SizeT = 2048u.toUsize()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val POSIX_MADV_DONTNEED: CInt = 4.toCInt()

public val RLIMIT_NLIMITS: CInt = 16.toCInt()

public val RLIM_NLIMITS: CInt = RLIMIT_NLIMITS

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val SIGSYS: CInt = 31.toCInt()

public val SIGUNUSED: CInt = SIGSYS

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 8u.toUsize()

public val CPU_SETSIZE: CInt = 1024.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val FIONREAD: CInt = 0x541B.toCInt()

public val TIOCINQ: CInt = FIONREAD

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val RTLD_NOLOAD: CInt = 0x4.toCInt()

public val CLOCK_SGI_CYCLE: ClockidT = 10.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val SIGSTKSZ: SizeT = 8192u.toUsize()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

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

public val SO_BINDTODEVICE: CInt = 25.toCInt()

public val SO_TIMESTAMP: CInt = 63.toCInt()

public val SO_MARK: CInt = 36.toCInt()

public val SO_RXQ_OVFL: CInt = 40.toCInt()

public val SO_PEEK_OFF: CInt = 42.toCInt()

public val SO_BUSY_POLL: CInt = 46.toCInt()

public val O_DIRECT: CInt = 0x4000.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_ASYNC: CInt = 0x2000.toCInt()

public val FIOCLEX: CInt = 0x5451.toCInt()

public val FIONBIO: CInt = 0x5421.toCInt()

public val RLIMIT_RSS: CInt = 5.toCInt()

public val RLIMIT_NOFILE: CInt = 7.toCInt()

public val RLIMIT_AS: CInt = 9.toCInt()

public val RLIMIT_NPROC: CInt = 6.toCInt()

public val RLIMIT_MEMLOCK: CInt = 8.toCInt()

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

public val O_APPEND: CInt = 1024.toCInt()

public val O_CREAT: CInt = 64.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_NOCTTY: CInt = 256.toCInt()

public val O_SYNC: CInt = 1052672.toCInt()

public val O_RSYNC: CInt = 1052672.toCInt()

public val O_DSYNC: CInt = 4096.toCInt()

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

public val IPPROTO_MAX: CInt = 263.toCInt()

public val SOL_SOCKET: CInt = 1.toCInt()

public val SO_REUSEADDR: CInt = 2.toCInt()

public val SO_TYPE: CInt = 3.toCInt()

public val SO_ERROR: CInt = 4.toCInt()

public val SO_DONTROUTE: CInt = 5.toCInt()

public val SO_BROADCAST: CInt = 6.toCInt()

public val SO_SNDBUF: CInt = 7.toCInt()

public val SO_RCVBUF: CInt = 8.toCInt()

public val SO_KEEPALIVE: CInt = 9.toCInt()

public val SO_OOBINLINE: CInt = 10.toCInt()

public val SO_LINGER: CInt = 13.toCInt()

public val SO_REUSEPORT: CInt = 15.toCInt()

public val SO_RCVLOWAT: CInt = 18.toCInt()

public val SO_SNDLOWAT: CInt = 19.toCInt()

public val SO_RCVTIMEO: CInt = 66.toCInt()

public val SO_SNDTIMEO: CInt = 67.toCInt()

public val SO_ACCEPTCONN: CInt = 30.toCInt()

public val IPV6_RTHDR_LOOSE: CInt = 0.toCInt()

public val IPV6_RTHDR_STRICT: CInt = 1.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000004.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00000002.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGPOLL: CInt = 29.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIG_SETMASK: CInt = 2.toCInt()

public val SIG_BLOCK: CInt = 0x000000.toCInt()

public val SIG_UNBLOCK: CInt = 0x01.toCInt()

public val EXTPROC: TcflagT = 0x00010000u.toCUint()

public val MAP_HUGETLB: CInt = 0x040000.toCInt()

public val F_GETLK: CInt = 12.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_SETLK: CInt = 13.toCInt()

public val F_SETLKW: CInt = 14.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val VEOF: Usize = 4u.toUsize()

public val VEOL: Usize = 11u.toUsize()

public val VEOL2: Usize = 16u.toUsize()

public val VMIN: Usize = 6u.toUsize()

public val IEXTEN: TcflagT = 0x00008000u.toCUint()

public val TOSTOP: TcflagT = 0x00000100u.toCUint()

public val FLUSHO: TcflagT = 0x00001000u.toCUint()

public val TCGETS: CInt = 0x5401.toCInt()

public val TCSETS: CInt = 0x5402.toCInt()

public val TCSETSW: CInt = 0x5403.toCInt()

public val TCSETSF: CInt = 0x5404.toCInt()

public val TCGETA: CInt = 0x5405.toCInt()

public val TCSETA: CInt = 0x5406.toCInt()

public val TCSETAW: CInt = 0x5407.toCInt()

public val TCSETAF: CInt = 0x5408.toCInt()

public val TCSBRK: CInt = 0x5409.toCInt()

public val TCXONC: CInt = 0x540A.toCInt()

public val TCFLSH: CInt = 0x540B.toCInt()

public val TIOCGSOFTCAR: CInt = 0x5419.toCInt()

public val TIOCSSOFTCAR: CInt = 0x541A.toCInt()

public val TIOCLINUX: CInt = 0x541C.toCInt()

public val TIOCGSERIAL: CInt = 0x541E.toCInt()

public val TIOCEXCL: CInt = 0x540C.toCInt()

public val TIOCNXCL: CInt = 0x540D.toCInt()

public val TIOCSCTTY: CInt = 0x540E.toCInt()

public val TIOCGPGRP: CInt = 0x540F.toCInt()

public val TIOCSPGRP: CInt = 0x5410.toCInt()

public val TIOCOUTQ: CInt = 0x5411.toCInt()

public val TIOCSTI: CInt = 0x5412.toCInt()

public val TIOCGWINSZ: CInt = 0x5413.toCInt()

public val TIOCSWINSZ: CInt = 0x5414.toCInt()

public val TIOCMGET: CInt = 0x5415.toCInt()

public val TIOCMBIS: CInt = 0x5416.toCInt()

public val TIOCMBIC: CInt = 0x5417.toCInt()

public val TIOCMSET: CInt = 0x5418.toCInt()

public val TIOCCONS: CInt = 0x541D.toCInt()

public val SYS_GETTID: CLong = 224.toCLong()

// Valid for arm (32-bit) and x86 (32-bit)
public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

public val TIOCM_LE: CInt = 0x001.toCInt()

public val TIOCM_DTR: CInt = 0x002.toCInt()

public val TIOCM_RTS: CInt = 0x004.toCInt()

public val TIOCM_ST: CInt = 0x008.toCInt()

public val TIOCM_SR: CInt = 0x010.toCInt()

public val TIOCM_CTS: CInt = 0x020.toCInt()

public val TIOCM_CAR: CInt = 0x040.toCInt()

public val TIOCM_RNG: CInt = 0x080.toCInt()

public val TIOCM_DSR: CInt = 0x100.toCInt()

public val TIOCM_CD: CInt = TIOCM_CAR

public val TIOCM_RI: CInt = TIOCM_RNG

public val O_TMPFILE: CInt = 0x410000.toCInt()

public val MAX_ADDR_LEN: Usize = 7u.toUsize()

public val ARPD_UPDATE: CUshort = 0x01u.toCUshort()

public val ARPD_LOOKUP: CUshort = 0x02u.toCUshort()

public val ARPD_FLUSH: CUshort = 0x03u.toCUshort()

public val ATF_MAGIC: CInt = 0x80.toCInt()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)

public val SEM_FAILED: MutPtr = MutPtr(0L)
