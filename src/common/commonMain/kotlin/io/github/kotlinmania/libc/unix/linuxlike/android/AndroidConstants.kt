package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.INT_MAX
import io.github.kotlinmania.libc.unix.INT_MIN
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.LC_COLLATE_MASK
import io.github.kotlinmania.libc.unix.linuxlike.LC_CTYPE_MASK
import io.github.kotlinmania.libc.unix.linuxlike.LC_MESSAGES_MASK
import io.github.kotlinmania.libc.unix.linuxlike.LC_MONETARY_MASK
import io.github.kotlinmania.libc.unix.linuxlike.LC_NUMERIC_MASK
import io.github.kotlinmania.libc.unix.linuxlike.LC_TIME_MASK
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.aarch64.O_DIRECTORY
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.toUsize

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val MS_NOUSER: CUlong = 0xffffffff80000000uL.toCUlong()

public val MS_RMT_MASK: CUlong = 0x02800051u.toCUlong()

public val O_TRUNC: CInt = 512.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

public val O_PATH: CInt = 2097152.toCInt()

public val O_NOATIME: CInt = 262144.toCInt()

public val EBFONT: CInt = 59.toCInt()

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

public val EDOTDOT: CInt = 73.toCInt()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

// sys/eventfd.h
public val EFD_SEMAPHORE: CInt = 0x1.toCInt()

public val EFD_CLOEXEC: CInt by lazy {
    O_CLOEXEC
}

public val O_NONBLOCK: CInt = 2048.toCInt()

public val EFD_NONBLOCK: CInt by lazy {
    O_NONBLOCK
}

// sys/timerfd.h
public val TFD_CLOEXEC: CInt by lazy {
    O_CLOEXEC
}

public val TFD_NONBLOCK: CInt by lazy {
    O_NONBLOCK
}

public val TFD_TIMER_ABSTIME: CInt = 1.toCInt()

public val TFD_TIMER_CANCEL_ON_SET: CInt = 2.toCInt()

public val USER_PROCESS: CShort = 7.toCShort()

public val POSIX_VDISABLE: CcT = 0u.toCUchar()

// linux/falloc.h
public val FALLOC_FL_KEEP_SIZE: CInt = 0x01.toCInt()

public val FALLOC_FL_PUNCH_HOLE: CInt = 0x02.toCInt()

public val FALLOC_FL_NO_HIDE_STALE: CInt = 0x04.toCInt()

public val FALLOC_FL_COLLAPSE_RANGE: CInt = 0x08.toCInt()

public val FALLOC_FL_ZERO_RANGE: CInt = 0x10.toCInt()

public val FALLOC_FL_INSERT_RANGE: CInt = 0x20.toCInt()

public val FALLOC_FL_UNSHARE_RANGE: CInt = 0x40.toCInt()

public val BUFSIZ: CUint = 1024u.toCUint()

public val FILENAME_MAX: CUint = 4096u.toCUint()

public val FOPEN_MAX: CUint = 20u.toCUint()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val L_TMPNAM: CUint = 4096u.toCUint()

public val TMP_MAX: CUint = 308915776u.toCUint()

public val PC_LINK_MAX: CInt = 1.toCInt()

public val PC_MAX_CANON: CInt = 2.toCInt()

public val PC_MAX_INPUT: CInt = 3.toCInt()

public val PC_NAME_MAX: CInt = 4.toCInt()

public val PC_PATH_MAX: CInt = 5.toCInt()

public val PC_PIPE_BUF: CInt = 6.toCInt()

public val PC_2_SYMLINKS: CInt = 7.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 8.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 9.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 10.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 11.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 12.toCInt()

public val PC_SYMLINK_MAX: CInt = 13.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 14.toCInt()

public val PC_NO_TRUNC: CInt = 15.toCInt()

public val PC_VDISABLE: CInt = 16.toCInt()

public val PC_ASYNC_IO: CInt = 17.toCInt()

public val PC_PRIO_IO: CInt = 18.toCInt()

public val PC_SYNC_IO: CInt = 19.toCInt()

public val FIONBIO: CInt = 0x5421.toCInt()

public val SC_ARG_MAX: CInt = 0x0000.toCInt()

public val SC_BC_BASE_MAX: CInt = 0x0001.toCInt()

public val SC_BC_DIM_MAX: CInt = 0x0002.toCInt()

public val SC_BC_SCALE_MAX: CInt = 0x0003.toCInt()

public val SC_BC_STRING_MAX: CInt = 0x0004.toCInt()

public val SC_CHILD_MAX: CInt = 0x0005.toCInt()

public val SC_CLK_TCK: CInt = 0x0006.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 0x0007.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 0x0008.toCInt()

public val SC_LINE_MAX: CInt = 0x0009.toCInt()

public val SC_NGROUPS_MAX: CInt = 0x000a.toCInt()

public val SC_OPEN_MAX: CInt = 0x000b.toCInt()

public val SC_PASS_MAX: CInt = 0x000c.toCInt()

public val SC_2_C_BIND: CInt = 0x000d.toCInt()

public val SC_2_C_DEV: CInt = 0x000e.toCInt()

public val SC_2_C_VERSION: CInt = 0x000f.toCInt()

public val SC_2_CHAR_TERM: CInt = 0x0010.toCInt()

public val SC_2_FORT_DEV: CInt = 0x0011.toCInt()

public val SC_2_FORT_RUN: CInt = 0x0012.toCInt()

public val SC_2_LOCALEDEF: CInt = 0x0013.toCInt()

public val SC_2_SW_DEV: CInt = 0x0014.toCInt()

public val SC_2_UPE: CInt = 0x0015.toCInt()

public val SC_2_VERSION: CInt = 0x0016.toCInt()

public val SC_JOB_CONTROL: CInt = 0x0017.toCInt()

public val SC_SAVED_IDS: CInt = 0x0018.toCInt()

public val SC_VERSION: CInt = 0x0019.toCInt()

public val SC_RE_DUP_MAX: CInt = 0x001a.toCInt()

public val SC_STREAM_MAX: CInt = 0x001b.toCInt()

public val SC_TZNAME_MAX: CInt = 0x001c.toCInt()

public val SC_XOPEN_CRYPT: CInt = 0x001d.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 0x001e.toCInt()

public val SC_XOPEN_SHM: CInt = 0x001f.toCInt()

public val SC_XOPEN_VERSION: CInt = 0x0020.toCInt()

public val SC_XOPEN_XCU_VERSION: CInt = 0x0021.toCInt()

public val SC_XOPEN_REALTIME: CInt = 0x0022.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 0x0023.toCInt()

public val SC_XOPEN_LEGACY: CInt = 0x0024.toCInt()

public val SC_ATEXIT_MAX: CInt = 0x0025.toCInt()

public val SC_IOV_MAX: CInt = 0x0026.toCInt()

public val SC_UIO_MAXIOV: CInt by lazy {
    SC_IOV_MAX
}

public val SC_PAGESIZE: CInt = 0x0027.toCInt()

public val SC_PAGE_SIZE: CInt = 0x0028.toCInt()

public val SC_XOPEN_UNIX: CInt = 0x0029.toCInt()

public val SC_XBS5_ILP32_OFF32: CInt = 0x002a.toCInt()

public val SC_XBS5_ILP32_OFFBIG: CInt = 0x002b.toCInt()

public val SC_XBS5_LP64_OFF64: CInt = 0x002c.toCInt()

public val SC_XBS5_LPBIG_OFFBIG: CInt = 0x002d.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 0x002e.toCInt()

public val SC_AIO_MAX: CInt = 0x002f.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 0x0030.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 0x0031.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 0x0032.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 0x0033.toCInt()

public val SC_RTSIG_MAX: CInt = 0x0034.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 0x0035.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 0x0036.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 0x0037.toCInt()

public val SC_TIMER_MAX: CInt = 0x0038.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 0x0039.toCInt()

public val SC_FSYNC: CInt = 0x003a.toCInt()

public val SC_MAPPED_FILES: CInt = 0x003b.toCInt()

public val SC_MEMLOCK: CInt = 0x003c.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 0x003d.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 0x003e.toCInt()

public val SC_MESSAGE_PASSING: CInt = 0x003f.toCInt()

public val SC_PRIORITIZED_IO: CInt = 0x0040.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 0x0041.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 0x0042.toCInt()

public val SC_SEMAPHORES: CInt = 0x0043.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 0x0044.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 0x0045.toCInt()

public val SC_TIMERS: CInt = 0x0046.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 0x0047.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 0x0048.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 0x0049.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 0x004a.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 0x004b.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 0x004c.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 0x004d.toCInt()

public val SC_TTY_NAME_MAX: CInt = 0x004e.toCInt()

public val SC_THREADS: CInt = 0x004f.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 0x0050.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 0x0051.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 0x0052.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 0x0053.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 0x0054.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 0x0055.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 0x0060.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 0x0061.toCInt()

public val SC_PHYS_PAGES: CInt = 0x0062.toCInt()

public val SC_AVPHYS_PAGES: CInt = 0x0063.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 0x0064.toCInt()

public val SC_2_PBS: CInt = 0x0065.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 0x0066.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 0x0067.toCInt()

public val SC_2_PBS_LOCATE: CInt = 0x0068.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 0x0069.toCInt()

public val SC_2_PBS_TRACK: CInt = 0x006a.toCInt()

public val SC_ADVISORY_INFO: CInt = 0x006b.toCInt()

public val SC_BARRIERS: CInt = 0x006c.toCInt()

public val SC_CLOCK_SELECTION: CInt = 0x006d.toCInt()

public val SC_CPUTIME: CInt = 0x006e.toCInt()

public val SC_HOST_NAME_MAX: CInt = 0x006f.toCInt()

public val SC_IPV6: CInt = 0x0070.toCInt()

public val SC_RAW_SOCKETS: CInt = 0x0071.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 0x0072.toCInt()

public val SC_REGEXP: CInt = 0x0073.toCInt()

public val SC_SHELL: CInt = 0x0074.toCInt()

public val SC_SPAWN: CInt = 0x0075.toCInt()

public val SC_SPIN_LOCKS: CInt = 0x0076.toCInt()

public val SC_SPORADIC_SERVER: CInt = 0x0077.toCInt()

public val SC_SS_REPL_MAX: CInt = 0x0078.toCInt()

public val SC_SYMLOOP_MAX: CInt = 0x0079.toCInt()

public val SC_THREAD_CPUTIME: CInt = 0x007a.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 0x007b.toCInt()

public val SC_THREAD_ROBUST_PRIO_INHERIT: CInt = 0x007c.toCInt()

public val SC_THREAD_ROBUST_PRIO_PROTECT: CInt = 0x007d.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 0x007e.toCInt()

public val SC_TIMEOUTS: CInt = 0x007f.toCInt()

public val SC_TRACE: CInt = 0x0080.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 0x0081.toCInt()

public val SC_TRACE_EVENT_NAME_MAX: CInt = 0x0082.toCInt()

public val SC_TRACE_INHERIT: CInt = 0x0083.toCInt()

public val SC_TRACE_LOG: CInt = 0x0084.toCInt()

public val SC_TRACE_NAME_MAX: CInt = 0x0085.toCInt()

public val SC_TRACE_SYS_MAX: CInt = 0x0086.toCInt()

public val SC_TRACE_USER_EVENT_MAX: CInt = 0x0087.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 0x0088.toCInt()

public val SC_V7_ILP32_OFF32: CInt = 0x0089.toCInt()

public val SC_V7_ILP32_OFFBIG: CInt = 0x008a.toCInt()

public val SC_V7_LP64_OFF64: CInt = 0x008b.toCInt()

public val SC_V7_LPBIG_OFFBIG: CInt = 0x008c.toCInt()

public val SC_XOPEN_STREAMS: CInt = 0x008d.toCInt()

public val SC_XOPEN_UUCP: CInt = 0x008e.toCInt()

public val SC_LEVEL1_ICACHE_SIZE: CInt = 0x008f.toCInt()

public val SC_LEVEL1_ICACHE_ASSOC: CInt = 0x0090.toCInt()

public val SC_LEVEL1_ICACHE_LINESIZE: CInt = 0x0091.toCInt()

public val SC_LEVEL1_DCACHE_SIZE: CInt = 0x0092.toCInt()

public val SC_LEVEL1_DCACHE_ASSOC: CInt = 0x0093.toCInt()

public val SC_LEVEL1_DCACHE_LINESIZE: CInt = 0x0094.toCInt()

public val SC_LEVEL2_CACHE_SIZE: CInt = 0x0095.toCInt()

public val SC_LEVEL2_CACHE_ASSOC: CInt = 0x0096.toCInt()

public val SC_LEVEL2_CACHE_LINESIZE: CInt = 0x0097.toCInt()

public val SC_LEVEL3_CACHE_SIZE: CInt = 0x0098.toCInt()

public val SC_LEVEL3_CACHE_ASSOC: CInt = 0x0099.toCInt()

public val SC_LEVEL3_CACHE_LINESIZE: CInt = 0x009a.toCInt()

public val SC_LEVEL4_CACHE_SIZE: CInt = 0x009b.toCInt()

public val SC_LEVEL4_CACHE_ASSOC: CInt = 0x009c.toCInt()

public val SC_LEVEL4_CACHE_LINESIZE: CInt = 0x009d.toCInt()

public val F_LOCK: CInt = 1.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val F_SEAL_FUTURE_WRITE: CInt = 0x0010.toCInt()

public val F_SEAL_EXEC: CInt = 0x0020.toCInt()

public val IFF_LOWER_UP: CInt = 0x10000.toCInt()

public val IFF_DORMANT: CInt = 0x20000.toCInt()

public val IFF_ECHO: CInt = 0x40000.toCInt()

public val PTHREAD_BARRIER_SERIAL_THREAD: CInt by lazy {
    -1.toCInt()
}

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt by lazy {
    PTHREAD_MUTEX_NORMAL
}

public val PTHREAD_EXPLICIT_SCHED: CInt = 0.toCInt()

public val PTHREAD_INHERIT_SCHED: CInt = 1.toCInt()

// stdio.h
public val RENAME_NOREPLACE: CInt = 1.toCInt()

public val RENAME_EXCHANGE: CInt = 2.toCInt()

public val RENAME_WHITEOUT: CInt = 4.toCInt()

public val FIOCLEX: CInt = 0x5451.toCInt()

public val FIONCLEX: CInt = 0x5450.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGSYS: CInt = 31.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGUNUSED: CInt = 31.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGPOLL: CInt = 29.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIG_SETMASK: CInt = 2.toCInt()

public val SIG_BLOCK: CInt = 0x000000.toCInt()

public val SIG_UNBLOCK: CInt = 0x01.toCInt()

public val RUSAGE_CHILDREN: CInt by lazy {
    -1.toCInt()
}

public val LC_PAPER: CInt = 7.toCInt()

public val LC_NAME: CInt = 8.toCInt()

public val LC_ADDRESS: CInt = 9.toCInt()

public val LC_TELEPHONE: CInt = 10.toCInt()

public val LC_MEASUREMENT: CInt = 11.toCInt()

public val LC_IDENTIFICATION: CInt = 12.toCInt()

public val LC_PAPER_MASK: CInt by lazy {
    1.toCInt() shl LC_PAPER.toInt()
}

public val LC_NAME_MASK: CInt by lazy {
    1.toCInt() shl LC_NAME.toInt()
}

public val LC_ADDRESS_MASK: CInt by lazy {
    1.toCInt() shl LC_ADDRESS.toInt()
}

public val LC_TELEPHONE_MASK: CInt by lazy {
    1.toCInt() shl LC_TELEPHONE.toInt()
}

public val LC_MEASUREMENT_MASK: CInt by lazy {
    1.toCInt() shl LC_MEASUREMENT.toInt()
}

public val LC_IDENTIFICATION_MASK: CInt by lazy {
    1.toCInt() shl LC_IDENTIFICATION.toInt()
}

public val LC_ALL_MASK: CInt by lazy {
    LC_CTYPE_MASK or LC_NUMERIC_MASK or LC_TIME_MASK or LC_COLLATE_MASK or LC_MONETARY_MASK or LC_MESSAGES_MASK or LC_PAPER_MASK or LC_NAME_MASK or LC_ADDRESS_MASK or LC_TELEPHONE_MASK or LC_MEASUREMENT_MASK or LC_IDENTIFICATION_MASK
}

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_ANONYMOUS: CInt = 0x0020.toCInt()

public val MAP_GROWSDOWN: CInt = 0x0100.toCInt()

public val MAP_DENYWRITE: CInt = 0x0800.toCInt()

public val MAP_EXECUTABLE: CInt = 0x01000.toCInt()

public val MAP_LOCKED: CInt = 0x02000.toCInt()

public val MAP_NORESERVE: CInt = 0x04000.toCInt()

public val MAP_POPULATE: CInt = 0x08000.toCInt()

public val MAP_NONBLOCK: CInt = 0x010000.toCInt()

public val MAP_STACK: CInt = 0x020000.toCInt()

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

public val ENOTSUP: CInt by lazy {
    EOPNOTSUPP
}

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

public val ESHUTDOWN: CInt = 108.toCInt()

public val ETOOMANYREFS: CInt = 109.toCInt()

public val ETIMEDOUT: CInt = 110.toCInt()

public val ECONNREFUSED: CInt = 111.toCInt()

public val EHOSTDOWN: CInt = 112.toCInt()

public val EHOSTUNREACH: CInt = 113.toCInt()

public val EALREADY: CInt = 114.toCInt()

public val EINPROGRESS: CInt = 115.toCInt()

public val ESTALE: CInt = 116.toCInt()

public val EUCLEAN: CInt = 117.toCInt()

public val ENOTNAM: CInt = 118.toCInt()

public val ENAVAIL: CInt = 119.toCInt()

public val EISNAM: CInt = 120.toCInt()

public val EREMOTEIO: CInt = 121.toCInt()

public val EDQUOT: CInt = 122.toCInt()

public val ENOMEDIUM: CInt = 123.toCInt()

public val EMEDIUMTYPE: CInt = 124.toCInt()

public val ECANCELED: CInt = 125.toCInt()

public val ENOKEY: CInt = 126.toCInt()

public val EKEYEXPIRED: CInt = 127.toCInt()

public val EKEYREVOKED: CInt = 128.toCInt()

public val EKEYREJECTED: CInt = 129.toCInt()

public val EOWNERDEAD: CInt = 130.toCInt()

public val ENOTRECOVERABLE: CInt = 131.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOCK_DCCP: CInt = 6.toCInt()

public val SOCK_PACKET: CInt = 10.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

public val SOL_SOCKET: CInt = 1.toCInt()

public val SOL_SCTP: CInt = 132.toCInt()

public val SOL_IPX: CInt = 256.toCInt()

public val SOL_AX25: CInt = 257.toCInt()

public val SOL_ATALK: CInt = 258.toCInt()

public val SOL_NETROM: CInt = 259.toCInt()

public val SOL_ROSE: CInt = 260.toCInt()

// UDP socket options
// include/uapi/linux/udp.h
public val UDP_CORK: CInt = 1.toCInt()

public val UDP_ENCAP: CInt = 100.toCInt()

public val UDP_NO_CHECK6_TX: CInt = 101.toCInt()

public val UDP_NO_CHECK6_RX: CInt = 102.toCInt()

public val UDP_SEGMENT: CInt = 103.toCInt()

public val UDP_GRO: CInt = 104.toCInt()

// DCCP socket options
public val DCCP_SOCKOPT_PACKET_SIZE: CInt = 1.toCInt()

public val DCCP_SOCKOPT_SERVICE: CInt = 2.toCInt()

public val DCCP_SOCKOPT_CHANGE_L: CInt = 3.toCInt()

public val DCCP_SOCKOPT_CHANGE_R: CInt = 4.toCInt()

public val DCCP_SOCKOPT_GET_CUR_MPS: CInt = 5.toCInt()

public val DCCP_SOCKOPT_SERVER_TIMEWAIT: CInt = 6.toCInt()

public val DCCP_SOCKOPT_SEND_CSCOV: CInt = 10.toCInt()

public val DCCP_SOCKOPT_RECV_CSCOV: CInt = 11.toCInt()

public val DCCP_SOCKOPT_AVAILABLE_CCIDS: CInt = 12.toCInt()

public val DCCP_SOCKOPT_CCID: CInt = 13.toCInt()

public val DCCP_SOCKOPT_TX_CCID: CInt = 14.toCInt()

public val DCCP_SOCKOPT_RX_CCID: CInt = 15.toCInt()

public val DCCP_SOCKOPT_QPOLICY_ID: CInt = 16.toCInt()

public val DCCP_SOCKOPT_QPOLICY_TXQLEN: CInt = 17.toCInt()

public val DCCP_SOCKOPT_CCID_RX_INFO: CInt = 128.toCInt()

public val DCCP_SOCKOPT_CCID_TX_INFO: CInt = 192.toCInt()

/**
 * maximum number of services provided on the same listening port
 */
public val DCCP_SERVICE_LIST_MAX_LEN: CInt = 32.toCInt()

public val SO_REUSEADDR: CInt = 2.toCInt()

public val SO_TYPE: CInt = 3.toCInt()

public val SO_ERROR: CInt = 4.toCInt()

public val SO_DONTROUTE: CInt = 5.toCInt()

public val SO_BROADCAST: CInt = 6.toCInt()

public val SO_SNDBUF: CInt = 7.toCInt()

public val SO_RCVBUF: CInt = 8.toCInt()

public val SO_KEEPALIVE: CInt = 9.toCInt()

public val SO_OOBINLINE: CInt = 10.toCInt()

public val SO_PRIORITY: CInt = 12.toCInt()

public val SO_LINGER: CInt = 13.toCInt()

public val SO_BSDCOMPAT: CInt = 14.toCInt()

public val SO_REUSEPORT: CInt = 15.toCInt()

public val SO_PASSCRED: CInt = 16.toCInt()

public val SO_PEERCRED: CInt = 17.toCInt()

public val SO_RCVLOWAT: CInt = 18.toCInt()

public val SO_SNDLOWAT: CInt = 19.toCInt()

public val SO_RCVTIMEO: CInt = 20.toCInt()

public val SO_SNDTIMEO: CInt = 21.toCInt()

public val SO_BINDTODEVICE: CInt = 25.toCInt()

public val SO_ATTACH_FILTER: CInt = 26.toCInt()

public val SO_DETACH_FILTER: CInt = 27.toCInt()

public val SO_GET_FILTER: CInt by lazy {
    SO_ATTACH_FILTER
}

public val SO_TIMESTAMP: CInt = 29.toCInt()

public val SO_ACCEPTCONN: CInt = 30.toCInt()

public val SO_PEERSEC: CInt = 31.toCInt()

public val SO_SNDBUFFORCE: CInt = 32.toCInt()

public val SO_RCVBUFFORCE: CInt = 33.toCInt()

public val SO_PASSSEC: CInt = 34.toCInt()

public val SO_TIMESTAMPNS: CInt = 35.toCInt()

// pub const SO_TIMESTAMPNS_OLD: cInt = 35;
public val SO_MARK: CInt = 36.toCInt()

public val SO_TIMESTAMPING: CInt = 37.toCInt()

// pub const SO_TIMESTAMPING_OLD: cInt = 37;
public val SO_PROTOCOL: CInt = 38.toCInt()

public val SO_DOMAIN: CInt = 39.toCInt()

public val SO_RXQ_OVFL: CInt = 40.toCInt()

public val SO_PEEK_OFF: CInt = 42.toCInt()

public val SO_BUSY_POLL: CInt = 46.toCInt()

public val SCM_TIMESTAMPING_OPT_STATS: CInt = 54.toCInt()

public val SCM_TIMESTAMPING_PKTINFO: CInt = 58.toCInt()

public val SO_BINDTOIFINDEX: CInt = 62.toCInt()

public val SO_TIMESTAMP_NEW: CInt = 63.toCInt()

public val SO_TIMESTAMPNS_NEW: CInt = 64.toCInt()

public val SO_TIMESTAMPING_NEW: CInt = 65.toCInt()

// Defined in unix/linuxLike/mod.rs
// pub const SCM_TIMESTAMP: cInt = SO_TIMESTAMP;
public val SCM_TIMESTAMPNS: CInt by lazy {
    SO_TIMESTAMPNS
}

public val SCM_TIMESTAMPING: CInt by lazy {
    SO_TIMESTAMPING
}

public val IPTOS_ECN_NOTECT: UByte = 0x00u.toUByte()

public val O_ACCMODE: CInt = 3.toCInt()

public val O_APPEND: CInt = 1024.toCInt()

public val O_CREAT: CInt = 64.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_NOCTTY: CInt = 256.toCInt()

public val O_SYNC: CInt = 0x101000.toCInt()

public val O_ASYNC: CInt = 0x2000.toCInt()

public val O_NDELAY: CInt = 0x800.toCInt()

public val O_DSYNC: CInt = 4096.toCInt()

public val O_RSYNC: CInt by lazy {
    O_SYNC
}

public val NI_MAXHOST: SizeT = 1025u.toUsize()

public val NI_MAXSERV: SizeT = 32u.toUsize()

public val NI_NOFQDN: CInt = 0x00000001.toCInt()

public val NI_NUMERICHOST: CInt = 0x00000002.toCInt()

public val NI_NAMEREQD: CInt = 0x00000004.toCInt()

public val NI_NUMERICSERV: CInt = 0x00000008.toCInt()

public val NI_DGRAM: CInt = 0x00000010.toCInt()

public val NCCS: Usize = 19u.toUsize()

public val TCSBRKP: CInt = 0x5425.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 0x1.toCInt()

public val TCSAFLUSH: CInt = 0x2.toCInt()

public val VEOF: Usize = 4u.toUsize()

public val VEOL: Usize = 11u.toUsize()

public val VEOL2: Usize = 16u.toUsize()

public val VMIN: Usize = 6u.toUsize()

public val IEXTEN: TcflagT = 0x00008000u.toCUint()

public val TOSTOP: TcflagT = 0x00000100u.toCUint()

public val FLUSHO: TcflagT = 0x00001000u.toCUint()

public val EXTPROC: TcflagT = 65536u.toCUint()

public val MAP_HUGETLB: CInt = 0x040000.toCInt()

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

public val PTRACE_ATTACH: CInt = 16.toCInt()

public val PTRACE_DETACH: CInt = 17.toCInt()

public val PTRACE_SYSCALL: CInt = 24.toCInt()

public val PTRACE_SETOPTIONS: CInt = 0x4200.toCInt()

public val PTRACE_GETEVENTMSG: CInt = 0x4201.toCInt()

public val PTRACE_GETSIGINFO: CInt = 0x4202.toCInt()

public val PTRACE_SETSIGINFO: CInt = 0x4203.toCInt()

public val PTRACE_GETREGSET: CInt = 0x4204.toCInt()

public val PTRACE_SETREGSET: CInt = 0x4205.toCInt()

public val PTRACE_SECCOMP_GET_METADATA: CInt = 0x420d.toCInt()

public val PTRACE_EVENT_STOP: CInt = 128.toCInt()

public val F_GETLK: CInt = 5.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_RDLCK: CInt = 0.toCInt()

public val F_WRLCK: CInt = 1.toCInt()

public val F_UNLCK: CInt = 2.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val RLIMIT_CPU: CInt = 0.toCInt()

public val RLIMIT_FSIZE: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_STACK: CInt = 3.toCInt()

public val RLIMIT_CORE: CInt = 4.toCInt()

public val RLIMIT_RSS: CInt = 5.toCInt()

public val RLIMIT_NPROC: CInt = 6.toCInt()

public val RLIMIT_NOFILE: CInt = 7.toCInt()

public val RLIMIT_MEMLOCK: CInt = 8.toCInt()

public val RLIMIT_AS: CInt = 9.toCInt()

public val RLIMIT_LOCKS: CInt = 10.toCInt()

public val RLIMIT_SIGPENDING: CInt = 11.toCInt()

public val RLIMIT_MSGQUEUE: CInt = 12.toCInt()

public val RLIMIT_NICE: CInt = 13.toCInt()

public val RLIMIT_RTPRIO: CInt = 14.toCInt()

public val RLIM_NLIMITS: CInt = 16.toCInt()

public val RLIM_INFINITY: RlimT by lazy {
    (0u.toCUlong()).inv()
}

public val TCGETS: CInt = 0x5401.toCInt()

public val TCSETS: CInt = 0x5402.toCInt()

public val TCSETSW: CInt = 0x5403.toCInt()

public val TCSETSF: CInt = 0x5404.toCInt()

public val TCGETS2: CInt = 0x802c542aL.toCInt()

public val TCSETS2: CInt = 0x402c542b.toCInt()

public val TCSETSW2: CInt = 0x402c542c.toCInt()

public val TCSETSF2: CInt = 0x402c542d.toCInt()

public val TCGETA: CInt = 0x5405.toCInt()

public val TCSETA: CInt = 0x5406.toCInt()

public val TCSETAW: CInt = 0x5407.toCInt()

public val TCSETAF: CInt = 0x5408.toCInt()

public val TCSBRK: CInt = 0x5409.toCInt()

public val TCXONC: CInt = 0x540A.toCInt()

public val TCFLSH: CInt = 0x540B.toCInt()

public val TIOCGSOFTCAR: CInt = 0x5419.toCInt()

public val TIOCSSOFTCAR: CInt = 0x541A.toCInt()

public val TIOCINQ: CInt = 0x541B.toCInt()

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

public val FIONREAD: CInt = 0x541B.toCInt()

public val TIOCCONS: CInt = 0x541D.toCInt()

public val TIOCSBRK: CInt = 0x5427.toCInt()

public val TIOCCBRK: CInt = 0x5428.toCInt()

public val ST_RDONLY: CUlong = 1u.toCUlong()

public val ST_NOSUID: CUlong = 2u.toCUlong()

public val ST_NODEV: CUlong = 4u.toCUlong()

public val ST_NOEXEC: CUlong = 8u.toCUlong()

public val ST_SYNCHRONOUS: CUlong = 16u.toCUlong()

public val ST_MANDLOCK: CUlong = 64u.toCUlong()

public val ST_NOATIME: CUlong = 1024u.toCUlong()

public val ST_NODIRATIME: CUlong = 2048u.toCUlong()

public val ST_RELATIME: CUlong = 4096u.toCUlong()

public val RTLD_NOLOAD: CInt = 0x4.toCInt()

public val RTLD_NODELETE: CInt = 0x1000.toCInt()

public val AI_PASSIVE: CInt = 0x00000001.toCInt()

public val AI_CANONNAME: CInt = 0x00000002.toCInt()

public val AI_NUMERICHOST: CInt = 0x00000004.toCInt()

public val AI_NUMERICSERV: CInt = 0x00000008.toCInt()

public val AI_ADDRCONFIG: CInt = 0x00000400.toCInt()

public val AI_MASK: CInt by lazy {
    AI_PASSIVE or AI_CANONNAME or AI_NUMERICHOST or AI_NUMERICSERV or AI_ADDRCONFIG
}

public val AI_ALL: CInt = 0x00000100.toCInt()

public val AI_V4MAPPED_CFG: CInt = 0x00000200.toCInt()

public val AI_V4MAPPED: CInt = 0x00000800.toCInt()

public val AI_DEFAULT: CInt by lazy {
    AI_V4MAPPED_CFG or AI_ADDRCONFIG
}

// linux/kexec.h
public val KEXEC_ON_CRASH: CInt = 0x00000001.toCInt()

public val KEXEC_PRESERVE_CONTEXT: CInt = 0x00000002.toCInt()

public val KEXEC_ARCH_MASK: CInt = 0xffff0000L.toCInt()

public val KEXEC_FILE_UNLOAD: CInt = 0x00000001.toCInt()

public val KEXEC_FILE_ON_CRASH: CInt = 0x00000002.toCInt()

public val KEXEC_FILE_NO_INITRAMFS: CInt = 0x00000004.toCInt()

public val LINUX_REBOOT_MAGIC1: CInt = 0xfee1deadL.toCInt()

public val LINUX_REBOOT_MAGIC2: CInt = 672274793.toCInt()

public val LINUX_REBOOT_MAGIC2A: CInt = 85072278.toCInt()

public val LINUX_REBOOT_MAGIC2B: CInt = 369367448.toCInt()

public val LINUX_REBOOT_MAGIC2C: CInt = 537993216.toCInt()

public val LINUX_REBOOT_CMD_RESTART: CInt = 0x01234567.toCInt()

public val LINUX_REBOOT_CMD_HALT: CInt = 0xCDEF0123L.toCInt()

public val LINUX_REBOOT_CMD_CAD_ON: CInt = 0x89ABCDEFL.toCInt()

public val LINUX_REBOOT_CMD_CAD_OFF: CInt = 0x00000000.toCInt()

public val LINUX_REBOOT_CMD_POWER_OFF: CInt = 0x4321FEDC.toCInt()

public val LINUX_REBOOT_CMD_RESTART2: CInt = 0xA1B2C3D4L.toCInt()

public val LINUX_REBOOT_CMD_SW_SUSPEND: CInt = 0xD000FCE2L.toCInt()

public val LINUX_REBOOT_CMD_KEXEC: CInt = 0x45584543.toCInt()

public val REG_BASIC: CInt = 0.toCInt()

public val REG_EXTENDED: CInt = 1.toCInt()

public val REG_ICASE: CInt = 2.toCInt()

public val REG_NOSUB: CInt = 4.toCInt()

public val REG_NEWLINE: CInt = 8.toCInt()

public val REG_NOSPEC: CInt = 16.toCInt()

public val REG_PEND: CInt = 32.toCInt()

public val REG_DUMP: CInt = 128.toCInt()

public val REG_NOMATCH: CInt = 1.toCInt()

public val REG_BADPAT: CInt = 2.toCInt()

public val REG_ECOLLATE: CInt = 3.toCInt()

public val REG_ECTYPE: CInt = 4.toCInt()

public val REG_EESCAPE: CInt = 5.toCInt()

public val REG_ESUBREG: CInt = 6.toCInt()

public val REG_EBRACK: CInt = 7.toCInt()

public val REG_EPAREN: CInt = 8.toCInt()

public val REG_EBRACE: CInt = 9.toCInt()

public val REG_BADBR: CInt = 10.toCInt()

public val REG_ERANGE: CInt = 11.toCInt()

public val REG_ESPACE: CInt = 12.toCInt()

public val REG_BADRPT: CInt = 13.toCInt()

public val REG_EMPTY: CInt = 14.toCInt()

public val REG_ASSERT: CInt = 15.toCInt()

public val REG_INVARG: CInt = 16.toCInt()

public val REG_ATOI: CInt = 255.toCInt()

public val REG_ITOA: CInt = 256.toCInt()

public val REG_NOTBOL: CInt = 1.toCInt()

public val REG_NOTEOL: CInt = 2.toCInt()

public val REG_STARTEND: CInt = 4.toCInt()

public val REG_TRACE: CInt = 256.toCInt()

public val REG_LARGE: CInt = 512.toCInt()

public val REG_BACKR: CInt = 1024.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MCL_ONFAULT: CInt = 0x0004.toCInt()

public val CBAUD: TcflagT = 4111u.toCUint()

public val TAB1: TcflagT = 0x00000800u.toCUint()

public val TAB2: TcflagT = 0x00001000u.toCUint()

public val TAB3: TcflagT = 0x00001800u.toCUint()

public val CR1: TcflagT = 0x00000200u.toCUint()

public val CR2: TcflagT = 0x00000400u.toCUint()

public val CR3: TcflagT = 0x00000600u.toCUint()

public val FF1: TcflagT = 0x00008000u.toCUint()

public val BS1: TcflagT = 0x00002000u.toCUint()

public val VT1: TcflagT = 0x00004000u.toCUint()

public val VWERASE: Usize = 14u.toUsize()

public val VREPRINT: Usize = 12u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VDISCARD: Usize = 13u.toUsize()

public val VTIME: Usize = 5u.toUsize()

public val IUCLC: TcflagT = 0x00000200u.toCUint()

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

public val VSWTC: Usize = 7u.toUsize()

public val OLCUC: TcflagT = 2u.toCUint()

public val NLDLY: TcflagT = 256u.toCUint()

public val CRDLY: TcflagT = 1536u.toCUint()

public val TABDLY: TcflagT = 6144u.toCUint()

public val BSDLY: TcflagT = 8192u.toCUint()

public val FFDLY: TcflagT = 32768u.toCUint()

public val VTDLY: TcflagT = 16384u.toCUint()

public val XCASE: TcflagT = 4u.toCUint()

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

public val EXTA: SpeedT by lazy {
    B19200
}

public val EXTB: SpeedT by lazy {
    B38400
}

public val BOTHER: SpeedT = 4096u.toCUint()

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

public val IBSHIFT: TcflagT = 16u.toCUint()

public val BLKIOMIN: CInt = 0x1278.toCInt()

public val BLKIOOPT: CInt = 0x1279.toCInt()

public val BLKSSZGET: CInt = 0x1268.toCInt()

public val BLKPBSZGET: CInt = 0x127B.toCInt()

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

public val NETLINK_ROUTE: CInt = 0.toCInt()

public val NETLINK_UNUSED: CInt = 1.toCInt()

public val NETLINK_USERSOCK: CInt = 2.toCInt()

public val NETLINK_FIREWALL: CInt = 3.toCInt()

public val NETLINK_SOCK_DIAG: CInt = 4.toCInt()

public val NETLINK_NFLOG: CInt = 5.toCInt()

public val NETLINK_XFRM: CInt = 6.toCInt()

public val NETLINK_SELINUX: CInt = 7.toCInt()

public val NETLINK_ISCSI: CInt = 8.toCInt()

public val NETLINK_AUDIT: CInt = 9.toCInt()

public val NETLINK_FIB_LOOKUP: CInt = 10.toCInt()

public val NETLINK_CONNECTOR: CInt = 11.toCInt()

public val NETLINK_NETFILTER: CInt = 12.toCInt()

public val NETLINK_IP6_FW: CInt = 13.toCInt()

public val NETLINK_DNRTMSG: CInt = 14.toCInt()

public val NETLINK_KOBJECT_UEVENT: CInt = 15.toCInt()

public val NETLINK_GENERIC: CInt = 16.toCInt()

public val NETLINK_SCSITRANSPORT: CInt = 18.toCInt()

public val NETLINK_ECRYPTFS: CInt = 19.toCInt()

public val NETLINK_RDMA: CInt = 20.toCInt()

public val NETLINK_CRYPTO: CInt = 21.toCInt()

public val NETLINK_INET_DIAG: CInt by lazy {
    NETLINK_SOCK_DIAG
}

public val MAX_LINKS: CInt = 32.toCInt()

public val NLM_F_REQUEST: CInt = 1.toCInt()

public val NLM_F_MULTI: CInt = 2.toCInt()

public val NLM_F_ACK: CInt = 4.toCInt()

public val NLM_F_ECHO: CInt = 8.toCInt()

public val NLM_F_DUMP_INTR: CInt = 16.toCInt()

public val NLM_F_DUMP_FILTERED: CInt = 32.toCInt()

public val NLM_F_ROOT: CInt = 0x100.toCInt()

public val NLM_F_MATCH: CInt = 0x200.toCInt()

public val NLM_F_ATOMIC: CInt = 0x400.toCInt()

public val NLM_F_DUMP: CInt by lazy {
    NLM_F_ROOT or NLM_F_MATCH
}

public val NLM_F_REPLACE: CInt = 0x100.toCInt()

public val NLM_F_EXCL: CInt = 0x200.toCInt()

public val NLM_F_CREATE: CInt = 0x400.toCInt()

public val NLM_F_APPEND: CInt = 0x800.toCInt()

public val NLM_F_NONREC: CInt = 0x100.toCInt()

public val NLM_F_BULK: CInt = 0x200.toCInt()

public val NLM_F_CAPPED: CInt = 0x100.toCInt()

public val NLM_F_ACK_TLVS: CInt = 0x200.toCInt()

public val NLMSG_NOOP: CInt = 0x1.toCInt()

public val NLMSG_ERROR: CInt = 0x2.toCInt()

public val NLMSG_DONE: CInt = 0x3.toCInt()

public val NLMSG_OVERRUN: CInt = 0x4.toCInt()

public val NLMSG_MIN_TYPE: CInt = 0x10.toCInt()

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

public val NFNL_SUBSYS_COUNT: CInt = 12.toCInt()

public val NFNL_MSG_BATCH_BEGIN: CInt by lazy {
    NLMSG_MIN_TYPE
}

public val NFNL_MSG_BATCH_END: CInt by lazy {
    NLMSG_MIN_TYPE + 1.toCInt()
}

// linux/netfilter/nfnetlinkLog.h
public val NFULNL_MSG_PACKET: CInt = 0.toCInt()

public val NFULNL_MSG_CONFIG: CInt = 1.toCInt()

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

// linux/netfilter/nfnetlinkLog.h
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

//
// Note: These are not yet available in musl sanitized kernel headers and
// make the tests fail. Enable them once musl has them.
//
// See https://github.com/rust-lang/libc/pull/1628 for more details.
// pub const NFQA_VLAN: cInt = 19;
// pub const NFQA_L2HDR: cInt = 20;
//
// pub const NFQA_VLAN_UNSPEC: cInt = 0;
// pub const NFQA_VLAN_PROTO: cInt = 1;
// pub const NFQA_VLAN_TCI: cInt = 2;
//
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

public val GENL_NAMSIZ: CInt = 16.toCInt()

public val GENL_MIN_ID: CInt by lazy {
    NLMSG_MIN_TYPE
}

public val GENL_MAX_ID: CInt = 1023.toCInt()

public val GENL_ADMIN_PERM: CInt = 0x01.toCInt()

public val GENL_CMD_CAP_DO: CInt = 0x02.toCInt()

public val GENL_CMD_CAP_DUMP: CInt = 0x04.toCInt()

public val GENL_CMD_CAP_HASPOL: CInt = 0x08.toCInt()

public val GENL_UNS_ADMIN_PERM: CInt = 0x10.toCInt()

public val GENL_ID_CTRL: CInt by lazy {
    NLMSG_MIN_TYPE
}

public val GENL_ID_VFS_DQUOT: CInt by lazy {
    NLMSG_MIN_TYPE + 1.toCInt()
}

public val GENL_ID_PMCRAID: CInt by lazy {
    NLMSG_MIN_TYPE + 2.toCInt()
}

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

public val NETLINK_ADD_MEMBERSHIP: CInt = 1.toCInt()

public val NETLINK_DROP_MEMBERSHIP: CInt = 2.toCInt()

public val NETLINK_PKTINFO: CInt = 3.toCInt()

public val NETLINK_BROADCAST_ERROR: CInt = 4.toCInt()

public val NETLINK_NO_ENOBUFS: CInt = 5.toCInt()

public val NETLINK_RX_RING: CInt = 6.toCInt()

public val NETLINK_TX_RING: CInt = 7.toCInt()

public val NETLINK_LISTEN_ALL_NSID: CInt = 8.toCInt()

public val NETLINK_LIST_MEMBERSHIPS: CInt = 9.toCInt()

public val NETLINK_CAP_ACK: CInt = 10.toCInt()

public val NETLINK_EXT_ACK: CInt = 11.toCInt()

public val NETLINK_GET_STRICT_CHK: CInt = 12.toCInt()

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

public val SECCOMP_FILTER_FLAG_TSYNC: CUlong by lazy {
    1u.toCUlong() shl 0
}

public val SECCOMP_FILTER_FLAG_LOG: CUlong by lazy {
    1u.toCUlong() shl 1
}

public val SECCOMP_FILTER_FLAG_SPEC_ALLOW: CUlong by lazy {
    1u.toCUlong() shl 2
}

public val SECCOMP_FILTER_FLAG_NEW_LISTENER: CUlong by lazy {
    1u.toCUlong() shl 3
}

public val SECCOMP_FILTER_FLAG_TSYNC_ESRCH: CUlong by lazy {
    1u.toCUlong() shl 4
}

public val SECCOMP_FILTER_FLAG_WAIT_KILLABLE_RECV: CUlong by lazy {
    1u.toCUlong() shl 5
}

public val SECCOMP_RET_KILL_PROCESS: CUint = 0x80000000u.toCUint()

public val SECCOMP_RET_KILL_THREAD: CUint = 0x00000000u.toCUint()

public val SECCOMP_RET_KILL: CUint by lazy {
    SECCOMP_RET_KILL_THREAD
}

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

public val NLA_F_NESTED: CInt by lazy {
    1.toCInt() shl 15
}

public val NLA_F_NET_BYTEORDER: CInt by lazy {
    1.toCInt() shl 14
}

public val NLA_TYPE_MASK: CInt by lazy {
    (NLA_F_NESTED or NLA_F_NET_BYTEORDER).inv()
}

public val NLA_ALIGNTO: CInt = 4.toCInt()

public val SIGEV_THREAD_ID: CInt = 4.toCInt()

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val CBAUDEX: TcflagT = 4096u.toCUint()

public val TIOCM_LE: CInt = 0x001.toCInt()

public val TIOCM_DTR: CInt = 0x002.toCInt()

public val TIOCM_RTS: CInt = 0x004.toCInt()

public val TIOCM_ST: CInt = 0x008.toCInt()

public val TIOCM_SR: CInt = 0x010.toCInt()

public val TIOCM_CTS: CInt = 0x020.toCInt()

public val TIOCM_CAR: CInt = 0x040.toCInt()

public val TIOCM_RNG: CInt = 0x080.toCInt()

public val TIOCM_DSR: CInt = 0x100.toCInt()

public val TIOCM_CD: CInt by lazy {
    TIOCM_CAR
}

public val TIOCM_RI: CInt by lazy {
    TIOCM_RNG
}

public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

public val SFD_CLOEXEC: CInt by lazy {
    O_CLOEXEC
}

public val SFD_NONBLOCK: CInt by lazy {
    O_NONBLOCK
}

public val SOCK_NONBLOCK: CInt by lazy {
    O_NONBLOCK
}

public val SO_ORIGINAL_DST: CInt = 80.toCInt()

public val IP_RECVFRAGSIZE: CInt = 25.toCInt()

public val IPV6_FLOWINFO: CInt = 11.toCInt()

public val IPV6_MULTICAST_ALL: CInt = 29.toCInt()

public val IPV6_ROUTER_ALERT_ISOLATE: CInt = 30.toCInt()

public val IPV6_FLOWLABEL_MGR: CInt = 32.toCInt()

public val IPV6_FLOWINFO_SEND: CInt = 33.toCInt()

public val IPV6_RECVFRAGSIZE: CInt = 77.toCInt()

public val IPV6_FREEBIND: CInt = 78.toCInt()

public val IPV6_FLOWINFO_FLOWLABEL: CInt = 0x000fffff.toCInt()

public val IPV6_FLOWINFO_PRIORITY: CInt = 0x0ff00000.toCInt()

public val IUTF8: TcflagT = 0x00004000u.toCUint()

public val CMSPAR: TcflagT = 1073741824u.toCUint()

public val O_TMPFILE: CInt by lazy {
    4194304.toCInt() or O_DIRECTORY
}

public val MFD_CLOEXEC: CUint = 0x0001u.toCUint()

public val MFD_ALLOW_SEALING: CUint = 0x0002u.toCUint()

public val MFD_HUGETLB: CUint = 0x0004u.toCUint()

public val MFD_NOEXEC_SEAL: CUint = 0x0008u.toCUint()

public val MFD_EXEC: CUint = 0x0010u.toCUint()

public val MFD_HUGE_64KB: CUint = 0x40000000u.toCUint()

public val MFD_HUGE_512KB: CUint = 0x4c000000u.toCUint()

public val MFD_HUGE_1MB: CUint = 0x50000000u.toCUint()

public val MFD_HUGE_2MB: CUint = 0x54000000u.toCUint()

public val MFD_HUGE_8MB: CUint = 0x5c000000u.toCUint()

public val MFD_HUGE_16MB: CUint = 0x60000000u.toCUint()

public val MFD_HUGE_32MB: CUint = 0x64000000u.toCUint()

public val MFD_HUGE_256MB: CUint = 0x70000000u.toCUint()

public val MFD_HUGE_512MB: CUint = 0x74000000u.toCUint()

public val MFD_HUGE_1GB: CUint = 0x78000000u.toCUint()

public val MFD_HUGE_2GB: CUint = 0x7c000000u.toCUint()

public val MFD_HUGE_16GB: CUint = 0x88000000u.toCUint()

public val MFD_HUGE_MASK: CUint = 63u.toCUint()

public val MFD_HUGE_SHIFT: CUint = 26u.toCUint()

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

public val PT_LOOS: UInt = 0x60000000u

public val PT_GNU_EH_FRAME: UInt = 0x6474e550u

public val PT_GNU_STACK: UInt = 0x6474e551u

public val PT_GNU_RELRO: UInt = 0x6474e552u

public val PT_HIOS: UInt = 0x6fffffffu

public val PT_LOPROC: UInt = 0x70000000u

public val PT_HIPROC: UInt = 0x7fffffffu

// uapi/linux/mount.h
public val OPEN_TREE_CLONE: CUint = 0x01u.toCUint()

public val OPEN_TREE_CLOEXEC: CUint by lazy {
    O_CLOEXEC.toInt().toCUint()
}

// linux/netfilter.h
public val NF_DROP: CInt = 0.toCInt()

public val NF_ACCEPT: CInt = 1.toCInt()

public val NF_STOLEN: CInt = 2.toCInt()

public val NF_QUEUE: CInt = 3.toCInt()

public val NF_REPEAT: CInt = 4.toCInt()

public val NF_STOP: CInt = 5.toCInt()

public val NF_MAX_VERDICT: CInt by lazy {
    NF_STOP
}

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

public val NF_INET_INGRESS: CInt by lazy {
    NF_INET_NUMHOOKS
}

public val NF_NETDEV_INGRESS: CInt = 0.toCInt()

public val NF_NETDEV_EGRESS: CInt = 1.toCInt()

public val NF_NETDEV_NUMHOOKS: CInt = 2.toCInt()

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

public val NF_BR_PRI_FIRST: CInt by lazy {
    INT_MIN
}

public val NF_BR_PRI_NAT_DST_BRIDGED: CInt by lazy {
    -300.toCInt()
}

public val NF_BR_PRI_FILTER_BRIDGED: CInt by lazy {
    -200.toCInt()
}

public val NF_BR_PRI_BRNF: CInt = 0.toCInt()

public val NF_BR_PRI_NAT_DST_OTHER: CInt = 100.toCInt()

public val NF_BR_PRI_FILTER_OTHER: CInt = 200.toCInt()

public val NF_BR_PRI_NAT_SRC: CInt = 300.toCInt()

public val NF_BR_PRI_LAST: CInt by lazy {
    INT_MAX
}

// linux/netfilterIpv4.h
public val NF_IP_PRE_ROUTING: CInt = 0.toCInt()

public val NF_IP_LOCAL_IN: CInt = 1.toCInt()

public val NF_IP_FORWARD: CInt = 2.toCInt()

public val NF_IP_LOCAL_OUT: CInt = 3.toCInt()

public val NF_IP_POST_ROUTING: CInt = 4.toCInt()

public val NF_IP_NUMHOOKS: CInt = 5.toCInt()

public val NF_IP_PRI_FIRST: CInt by lazy {
    INT_MIN
}

public val NF_IP_PRI_RAW_BEFORE_DEFRAG: CInt by lazy {
    -450.toCInt()
}

public val NF_IP_PRI_CONNTRACK_DEFRAG: CInt by lazy {
    -400.toCInt()
}

public val NF_IP_PRI_RAW: CInt by lazy {
    -300.toCInt()
}

public val NF_IP_PRI_SELINUX_FIRST: CInt by lazy {
    -225.toCInt()
}

public val NF_IP_PRI_CONNTRACK: CInt by lazy {
    -200.toCInt()
}

public val NF_IP_PRI_MANGLE: CInt by lazy {
    -150.toCInt()
}

public val NF_IP_PRI_NAT_DST: CInt by lazy {
    -100.toCInt()
}

public val NF_IP_PRI_FILTER: CInt = 0.toCInt()

public val NF_IP_PRI_SECURITY: CInt = 50.toCInt()

public val NF_IP_PRI_NAT_SRC: CInt = 100.toCInt()

public val NF_IP_PRI_SELINUX_LAST: CInt = 225.toCInt()

public val NF_IP_PRI_CONNTRACK_HELPER: CInt = 300.toCInt()

public val NF_IP_PRI_CONNTRACK_CONFIRM: CInt by lazy {
    INT_MAX
}

public val NF_IP_PRI_LAST: CInt by lazy {
    INT_MAX
}

// linux/netfilterIpv6.h
public val NF_IP6_PRE_ROUTING: CInt = 0.toCInt()

public val NF_IP6_LOCAL_IN: CInt = 1.toCInt()

public val NF_IP6_FORWARD: CInt = 2.toCInt()

public val NF_IP6_LOCAL_OUT: CInt = 3.toCInt()

public val NF_IP6_POST_ROUTING: CInt = 4.toCInt()

public val NF_IP6_NUMHOOKS: CInt = 5.toCInt()

public val NF_IP6_PRI_FIRST: CInt by lazy {
    INT_MIN
}

public val NF_IP6_PRI_RAW_BEFORE_DEFRAG: CInt by lazy {
    -450.toCInt()
}

public val NF_IP6_PRI_CONNTRACK_DEFRAG: CInt by lazy {
    -400.toCInt()
}

public val NF_IP6_PRI_RAW: CInt by lazy {
    -300.toCInt()
}

public val NF_IP6_PRI_SELINUX_FIRST: CInt by lazy {
    -225.toCInt()
}

public val NF_IP6_PRI_CONNTRACK: CInt by lazy {
    -200.toCInt()
}

public val NF_IP6_PRI_MANGLE: CInt by lazy {
    -150.toCInt()
}

public val NF_IP6_PRI_NAT_DST: CInt by lazy {
    -100.toCInt()
}

public val NF_IP6_PRI_FILTER: CInt = 0.toCInt()

public val NF_IP6_PRI_SECURITY: CInt = 50.toCInt()

public val NF_IP6_PRI_NAT_SRC: CInt = 100.toCInt()

public val NF_IP6_PRI_SELINUX_LAST: CInt = 225.toCInt()

public val NF_IP6_PRI_CONNTRACK_HELPER: CInt = 300.toCInt()

public val NF_IP6_PRI_LAST: CInt by lazy {
    INT_MAX
}

// linux/netfilterIpv6/ip6Tables.h
public val IP6T_SO_ORIGINAL_DST: CInt = 80.toCInt()

// linux/netfilter/nfTables.h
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

public val NFT_CONTINUE: CInt by lazy {
    -1.toCInt()
}

public val NFT_BREAK: CInt by lazy {
    -2.toCInt()
}

public val NFT_JUMP: CInt by lazy {
    -3.toCInt()
}

public val NFT_GOTO: CInt by lazy {
    -4.toCInt()
}

public val NFT_RETURN: CInt by lazy {
    -5.toCInt()
}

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

public val NFT_MSG_MAX: CInt = 25.toCInt()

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

public val NFT_LOOKUP_F_INV: CInt by lazy {
    1.toCInt() shl 0
}

public val NFT_DYNSET_OP_ADD: CInt = 0.toCInt()

public val NFT_DYNSET_OP_UPDATE: CInt = 1.toCInt()

public val NFT_DYNSET_F_INV: CInt by lazy {
    1.toCInt() shl 0
}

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

public val NFT_CT_ID: CInt = 23.toCInt()

public val NFT_LIMIT_PKTS: CInt = 0.toCInt()

public val NFT_LIMIT_PKT_BYTES: CInt = 1.toCInt()

public val NFT_LIMIT_F_INV: CInt by lazy {
    1.toCInt() shl 0
}

public val NFT_QUEUE_FLAG_BYPASS: CInt = 0x01.toCInt()

public val NFT_QUEUE_FLAG_CPU_FANOUT: CInt = 0x02.toCInt()

public val NFT_QUEUE_FLAG_MASK: CInt = 0x03.toCInt()

public val NFT_QUOTA_F_INV: CInt by lazy {
    1.toCInt() shl 0
}

public val NFT_REJECT_ICMP_UNREACH: CInt = 0.toCInt()

public val NFT_REJECT_TCP_RST: CInt = 1.toCInt()

public val NFT_REJECT_ICMPX_UNREACH: CInt = 2.toCInt()

public val NFT_REJECT_ICMPX_NO_ROUTE: CInt = 0.toCInt()

public val NFT_REJECT_ICMPX_PORT_UNREACH: CInt = 1.toCInt()

public val NFT_REJECT_ICMPX_HOST_UNREACH: CInt = 2.toCInt()

public val NFT_REJECT_ICMPX_ADMIN_PROHIBITED: CInt = 3.toCInt()

public val NFT_NAT_SNAT: CInt = 0.toCInt()

public val NFT_NAT_DNAT: CInt = 1.toCInt()

public val NFT_TRACETYPE_UNSPEC: CInt = 0.toCInt()

public val NFT_TRACETYPE_POLICY: CInt = 1.toCInt()

public val NFT_TRACETYPE_RETURN: CInt = 2.toCInt()

public val NFT_TRACETYPE_RULE: CInt = 3.toCInt()

public val NFT_NG_INCREMENTAL: CInt = 0.toCInt()

public val NFT_NG_RANDOM: CInt = 1.toCInt()

// linux/input.h
public val FF_MAX: U16 = 0x7fu.toCUshort()

public val FF_CNT: Usize by lazy {
    FF_MAX.toUsize() + 1u
}

// linux/input-event-codes.h
public val INPUT_PROP_MAX: U16 = 0x1fu.toCUshort()

public val INPUT_PROP_CNT: Usize by lazy {
    INPUT_PROP_MAX.toUsize() + 1u
}

public val EV_MAX: U16 = 0x1fu.toCUshort()

public val EV_CNT: Usize by lazy {
    EV_MAX.toUsize() + 1u
}

public val SYN_MAX: U16 = 0xfu.toCUshort()

public val SYN_CNT: Usize by lazy {
    SYN_MAX.toUsize() + 1u
}

public val KEY_MAX: U16 = 0x2ffu.toCUshort()

public val KEY_CNT: Usize by lazy {
    KEY_MAX.toUsize() + 1u
}

public val REL_MAX: U16 = 0x0fu.toCUshort()

public val REL_CNT: Usize by lazy {
    REL_MAX.toUsize() + 1u
}

public val ABS_MAX: U16 = 0x3fu.toCUshort()

public val ABS_CNT: Usize by lazy {
    ABS_MAX.toUsize() + 1u
}

public val SW_MAX: U16 = 0x0fu.toCUshort()

public val SW_CNT: Usize by lazy {
    SW_MAX.toUsize() + 1u
}

public val MSC_MAX: U16 = 0x07u.toCUshort()

public val MSC_CNT: Usize by lazy {
    MSC_MAX.toUsize() + 1u
}

public val LED_MAX: U16 = 0x0fu.toCUshort()

public val LED_CNT: Usize by lazy {
    LED_MAX.toUsize() + 1u
}

public val REP_MAX: U16 = 0x01u.toCUshort()

public val REP_CNT: Usize by lazy {
    REP_MAX.toUsize() + 1u
}

public val SND_MAX: U16 = 0x07u.toCUshort()

public val SND_CNT: Usize by lazy {
    SND_MAX.toUsize() + 1u
}

// linux/uinput.h
public val UINPUT_VERSION: CUint = 5u.toCUint()

public val UINPUT_MAX_NAME_SIZE: Usize = 80u.toUsize()

// start android/platform/bionic/libc/kernel/uapi/linux/ifEther.h
// from https://android.googlesource.com/platform/bionic/+/HEAD/libc/kernel/uapi/linux/ifEther.h
public val ETH_ALEN: CInt = 6.toCInt()

public val ETH_HLEN: CInt = 14.toCInt()

public val ETH_ZLEN: CInt = 60.toCInt()

public val ETH_DATA_LEN: CInt = 1500.toCInt()

public val ETH_FRAME_LEN: CInt = 1514.toCInt()

public val ETH_FCS_LEN: CInt = 4.toCInt()

public val ETH_MIN_MTU: CInt = 68.toCInt()

public val ETH_MAX_MTU: CInt = 0xFFFF.toCInt()

public val ETH_P_LOOP: CInt = 0x0060.toCInt()

public val ETH_P_PUP: CInt = 0x0200.toCInt()

public val ETH_P_PUPAT: CInt = 0x0201.toCInt()

public val ETH_P_TSN: CInt = 0x22F0.toCInt()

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

// see rust-lang/libc#924 pub const ETH_P_ERSPAN: cInt = 0x88BE;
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

public val ETH_P_NCSI: CInt = 0x88F8.toCInt()

public val ETH_P_PRP: CInt = 0x88FB.toCInt()

public val ETH_P_FCOE: CInt = 0x8906.toCInt()

// see rust-lang/libc#924 pub const ETH_P_IBOE: cInt = 0x8915;
public val ETH_P_TDLS: CInt = 0x890D.toCInt()

public val ETH_P_FIP: CInt = 0x8914.toCInt()

public val ETH_P_80221: CInt = 0x8917.toCInt()

public val ETH_P_HSR: CInt = 0x892F.toCInt()

// see rust-lang/libc#924 pub const ETH_P_NSH: cInt = 0x894F;
public val ETH_P_LOOPBACK: CInt = 0x9000.toCInt()

public val ETH_P_QINQ1: CInt = 0x9100.toCInt()

public val ETH_P_QINQ2: CInt = 0x9200.toCInt()

public val ETH_P_QINQ3: CInt = 0x9300.toCInt()

public val ETH_P_EDSA: CInt = 0xDADA.toCInt()

// see rust-lang/libc#924 pub const ETH_P_IFE: cInt = 0xED3E;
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

public val ETH_P_XDSA: CInt = 0x00F8.toCInt()

// see rust-lang/libc#924 pub const ETH_P_MAP: cInt = 0x00F9;
// end android/platform/bionic/libc/kernel/uapi/linux/ifEther.h
// start android/platform/bionic/libc/kernel/uapi/linux/neighbour.h
public val NDA_UNSPEC: CUshort = 0u.toCUshort()

public val NDA_DST: CUshort = 1u.toCUshort()

public val NDA_LLADDR: CUshort = 2u.toCUshort()

public val NDA_CACHEINFO: CUshort = 3u.toCUshort()

public val NDA_PROBES: CUshort = 4u.toCUshort()

public val NDA_VLAN: CUshort = 5u.toCUshort()

public val NDA_PORT: CUshort = 6u.toCUshort()

public val NDA_VNI: CUshort = 7u.toCUshort()

public val NDA_IFINDEX: CUshort = 8u.toCUshort()

public val NDA_MASTER: CUshort = 9u.toCUshort()

public val NDA_LINK_NETNSID: CUshort = 10u.toCUshort()

public val NDA_SRC_VNI: CUshort = 11u.toCUshort()

public val NDA_PROTOCOL: CUshort = 12u.toCUshort()

public val NDA_NH_ID: CUshort = 13u.toCUshort()

public val NDA_FDB_EXT_ATTRS: CUshort = 14u.toCUshort()

public val NDA_FLAGS_EXT: CUshort = 15u.toCUshort()

public val NDA_NDM_STATE_MASK: CUshort = 16u.toCUshort()

public val NDA_NDM_FLAGS_MASK: CUshort = 17u.toCUshort()

public val NTF_USE: UByte = 0x01u.toUByte()

public val NTF_SELF: UByte = 0x02u.toUByte()

public val NTF_MASTER: UByte = 0x04u.toUByte()

public val NTF_PROXY: UByte = 0x08u.toUByte()

public val NTF_EXT_LEARNED: UByte = 0x10u.toUByte()

public val NTF_OFFLOADED: UByte = 0x20u.toUByte()

public val NTF_STICKY: UByte = 0x40u.toUByte()

public val NTF_ROUTER: UByte = 0x80u.toUByte()

public val NTF_EXT_MANAGED: UByte = 0x01u.toUByte()

public val NTF_EXT_LOCKED: UByte = 0x02u.toUByte()

public val NUD_NONE: UShort = 0x00u.toUShort()

public val NUD_INCOMPLETE: UShort = 0x01u.toUShort()

public val NUD_REACHABLE: UShort = 0x02u.toUShort()

public val NUD_STALE: UShort = 0x04u.toUShort()

public val NUD_DELAY: UShort = 0x08u.toUShort()

public val NUD_PROBE: UShort = 0x10u.toUShort()

public val NUD_FAILED: UShort = 0x20u.toUShort()

public val NUD_NOARP: UShort = 0x40u.toUShort()

public val NUD_PERMANENT: UShort = 0x80u.toUShort()

public val NDTPA_UNSPEC: CUshort = 0u.toCUshort()

public val NDTPA_IFINDEX: CUshort = 1u.toCUshort()

public val NDTPA_REFCNT: CUshort = 2u.toCUshort()

public val NDTPA_REACHABLE_TIME: CUshort = 3u.toCUshort()

public val NDTPA_BASE_REACHABLE_TIME: CUshort = 4u.toCUshort()

public val NDTPA_RETRANS_TIME: CUshort = 5u.toCUshort()

public val NDTPA_GC_STALETIME: CUshort = 6u.toCUshort()

public val NDTPA_DELAY_PROBE_TIME: CUshort = 7u.toCUshort()

public val NDTPA_QUEUE_LEN: CUshort = 8u.toCUshort()

public val NDTPA_APP_PROBES: CUshort = 9u.toCUshort()

public val NDTPA_UCAST_PROBES: CUshort = 10u.toCUshort()

public val NDTPA_MCAST_PROBES: CUshort = 11u.toCUshort()

public val NDTPA_ANYCAST_DELAY: CUshort = 12u.toCUshort()

public val NDTPA_PROXY_DELAY: CUshort = 13u.toCUshort()

public val NDTPA_PROXY_QLEN: CUshort = 14u.toCUshort()

public val NDTPA_LOCKTIME: CUshort = 15u.toCUshort()

public val NDTPA_QUEUE_LENBYTES: CUshort = 16u.toCUshort()

public val NDTPA_MCAST_REPROBES: CUshort = 17u.toCUshort()

public val NDTPA_PAD: CUshort = 18u.toCUshort()

public val NDTPA_INTERVAL_PROBE_TIME_MS: CUshort = 19u.toCUshort()

public val NDTA_UNSPEC: CUshort = 0u.toCUshort()

public val NDTA_NAME: CUshort = 1u.toCUshort()

public val NDTA_THRESH1: CUshort = 2u.toCUshort()

public val NDTA_THRESH2: CUshort = 3u.toCUshort()

public val NDTA_THRESH3: CUshort = 4u.toCUshort()

public val NDTA_CONFIG: CUshort = 5u.toCUshort()

public val NDTA_PARMS: CUshort = 6u.toCUshort()

public val NDTA_STATS: CUshort = 7u.toCUshort()

public val NDTA_GC_INTERVAL: CUshort = 8u.toCUshort()

public val NDTA_PAD: CUshort = 9u.toCUshort()

public val FDB_NOTIFY_BIT: UShort = 0x01u.toUShort()

public val FDB_NOTIFY_INACTIVE_BIT: UShort = 0x02u.toUShort()

public val NFEA_UNSPEC: CUshort = 0u.toCUshort()

public val NFEA_ACTIVITY_NOTIFY: CUshort = 1u.toCUshort()

public val NFEA_DONT_REFRESH: CUshort = 2u.toCUshort()

// end android/platform/bionic/libc/kernel/uapi/linux/neighbour.h
public val SIOCADDRT: CUlong = 0x0000890Bu.toCUlong()

public val SIOCDELRT: CUlong = 0x0000890Cu.toCUlong()

public val SIOCRTMSG: CUlong = 0x0000890Du.toCUlong()

public val SIOCGIFNAME: CUlong = 0x00008910u.toCUlong()

public val SIOCSIFLINK: CUlong = 0x00008911u.toCUlong()

public val SIOCGIFCONF: CUlong = 0x00008912u.toCUlong()
