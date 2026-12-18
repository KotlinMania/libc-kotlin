package io.github.kotlinmania.libc.unix.aix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint

public val CR1: TcflagT = 0x00000100u.toCUint()

public val CR2: TcflagT = 0x00000200u.toCUint()

public val CR3: TcflagT = 0x00000300u.toCUint()

public val TABDLY: TcflagT = 0x00000c00u.toCUint()

public val TAB0: TcflagT = 0x00000000u.toCUint()

public val TAB1: TcflagT = 0x00000400u.toCUint()

public val TAB2: TcflagT = 0x00000800u.toCUint()

public val TAB3: TcflagT = 0x00000c00u.toCUint()

public val BSDLY: TcflagT = 0x00001000u.toCUint()

public val BS0: TcflagT = 0x00000000u.toCUint()

public val BS1: TcflagT = 0x00001000u.toCUint()

public val FFDLY: TcflagT = 0x00002000u.toCUint()

public val FF0: TcflagT = 0x00000000u.toCUint()

public val FF1: TcflagT = 0x00002000u.toCUint()

public val NLDLY: TcflagT = 0x00004000u.toCUint()

public val NL0: TcflagT = 0x00000000u.toCUint()

public val NL1: TcflagT = 0x00004000u.toCUint()

public val VTDLY: TcflagT = 0x00008000u.toCUint()

public val VT0: TcflagT = 0x00000000u.toCUint()

public val VT1: TcflagT = 0x00008000u.toCUint()

public val OXTABS: TcflagT = 0x00040000u.toCUint()

public val ONOEOT: TcflagT = 0x00080000u.toCUint()

public val CBAUD: TcflagT = 0x0000000fu.toCUint()

public val PARENB: TcflagT = 0x00000100u.toCUint()

public val PARODD: TcflagT = 0x00000200u.toCUint()

public val HUPCL: TcflagT = 0x00000400u.toCUint()

public val CLOCAL: TcflagT = 0x00000800u.toCUint()

public val CIBAUD: TcflagT = 0x000f0000u.toCUint()

public val IBSHIFT: TcflagT = 16u.toCUint()

public val PAREXT: TcflagT = 0x00100000u.toCUint()

public val ISIG: TcflagT = 0x00000001u.toCUint()

public val ICANON: TcflagT = 0x00000002u.toCUint()

public val XCASE: TcflagT = 0x00000004u.toCUint()

public val ALTWERASE: TcflagT = 0x00400000u.toCUint()

// time.h
public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 11.toCLonglong()

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 12.toCLonglong()

// unistd.h
public val POSIX_VDISABLE: CInt = 0xff.toCInt()

public val PC_LINK_MAX: CInt = 11.toCInt()

public val PC_MAX_CANON: CInt = 12.toCInt()

public val PC_MAX_INPUT: CInt = 13.toCInt()

public val PC_NAME_MAX: CInt = 14.toCInt()

public val PC_PATH_MAX: CInt = 16.toCInt()

public val PC_PIPE_BUF: CInt = 17.toCInt()

public val PC_NO_TRUNC: CInt = 15.toCInt()

public val PC_VDISABLE: CInt = 18.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 10.toCInt()

public val PC_ASYNC_IO: CInt = 19.toCInt()

public val PC_PRIO_IO: CInt = 21.toCInt()

public val PC_SYNC_IO: CInt = 20.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 26.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 27.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 28.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 29.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 30.toCInt()

public val PC_SYMLINK_MAX: CInt = 25.toCInt()

public val PC_2_SYMLINKS: CInt = 31.toCInt()

public val PC_TIMESTAMP_RESOLUTION: CInt = 32.toCInt()

public val PC_FILESIZEBITS: CInt = 22.toCInt()

public val SC_ARG_MAX: CInt = 0.toCInt()

public val SC_CHILD_MAX: CInt = 1.toCInt()

public val SC_CLK_TCK: CInt = 2.toCInt()

public val SC_NGROUPS_MAX: CInt = 3.toCInt()

public val SC_OPEN_MAX: CInt = 4.toCInt()

public val SC_JOB_CONTROL: CInt = 7.toCInt()

public val SC_SAVED_IDS: CInt = 8.toCInt()

public val SC_VERSION: CInt = 9.toCInt()

public val SC_PASS_MAX: CInt = 45.toCInt()

public val SC_PAGE_SIZE: CInt = 48.toCInt()

public val SC_PAGESIZE: CInt = SC_PAGE_SIZE

public val SC_XOPEN_VERSION: CInt = 46.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 71.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 72.toCInt()

public val SC_STREAM_MAX: CInt = 5.toCInt()

public val SC_TZNAME_MAX: CInt = 6.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 75.toCInt()

public val SC_AIO_MAX: CInt = 76.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 77.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 78.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 79.toCInt()

public val SC_FSYNC: CInt = 80.toCInt()

public val SC_MAPPED_FILES: CInt = 84.toCInt()

public val SC_MEMLOCK: CInt = 85.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 86.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 87.toCInt()

public val SC_MESSAGE_PASSING: CInt = 88.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 89.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 90.toCInt()

public val SC_PRIORITIZED_IO: CInt = 91.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 92.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 93.toCInt()

public val SC_RTSIG_MAX: CInt = 94.toCInt()

public val SC_SEMAPHORES: CInt = 95.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 96.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 97.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 98.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 99.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 100.toCInt()

public val SC_TIMERS: CInt = 102.toCInt()

public val SC_TIMER_MAX: CInt = 103.toCInt()

public val SC_2_C_BIND: CInt = 51.toCInt()

public val SC_2_C_DEV: CInt = 32.toCInt()

public val SC_2_C_VERSION: CInt = 52.toCInt()

public val SC_2_FORT_DEV: CInt = 33.toCInt()

public val SC_2_FORT_RUN: CInt = 34.toCInt()

public val SC_2_LOCALEDEF: CInt = 35.toCInt()

public val SC_2_SW_DEV: CInt = 36.toCInt()

public val SC_2_UPE: CInt = 53.toCInt()

public val SC_2_VERSION: CInt = 31.toCInt()

public val SC_BC_BASE_MAX: CInt = 23.toCInt()

public val SC_BC_DIM_MAX: CInt = 24.toCInt()

public val SC_BC_SCALE_MAX: CInt = 25.toCInt()

public val SC_BC_STRING_MAX: CInt = 26.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 50.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 28.toCInt()

public val SC_LINE_MAX: CInt = 29.toCInt()

public val SC_RE_DUP_MAX: CInt = 30.toCInt()

public val SC_XOPEN_CRYPT: CInt = 56.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 57.toCInt()

public val SC_XOPEN_SHM: CInt = 55.toCInt()

public val SC_2_CHAR_TERM: CInt = 54.toCInt()

public val SC_XOPEN_XCU_VERSION: CInt = 109.toCInt()

public val SC_ATEXIT_MAX: CInt = 47.toCInt()

public val SC_IOV_MAX: CInt = 58.toCInt()

public val SC_XOPEN_UNIX: CInt = 73.toCInt()

public val SC_T_IOV_MAX: CInt = 0.toCInt()

public val SC_PHYS_PAGES: CInt = 113.toCInt()

public val SC_AVPHYS_PAGES: CInt = 114.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 101.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 81.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 82.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 83.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 68.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 69.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 70.toCInt()

public val SC_TTY_NAME_MAX: CInt = 104.toCInt()

public val SC_THREADS: CInt = 60.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 61.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 62.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 64.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 65.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 66.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 67.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 59.toCInt()

public val SC_XOPEN_LEGACY: CInt = 112.toCInt()

public val SC_XOPEN_REALTIME: CInt = 110.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 111.toCInt()

public val SC_XBS5_ILP32_OFF32: CInt = 105.toCInt()

public val SC_XBS5_ILP32_OFFBIG: CInt = 106.toCInt()

public val SC_XBS5_LP64_OFF64: CInt = 107.toCInt()

public val SC_XBS5_LPBIG_OFFBIG: CInt = 108.toCInt()

public val SC_2_PBS: CInt = 132.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 133.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 134.toCInt()

public val SC_2_PBS_LOCATE: CInt = 135.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 136.toCInt()

public val SC_2_PBS_TRACK: CInt = 137.toCInt()

public val SC_ADVISORY_INFO: CInt = 130.toCInt()

public val SC_BARRIERS: CInt = 138.toCInt()

public val SC_CLOCK_SELECTION: CInt = 139.toCInt()

public val SC_CPUTIME: CInt = 140.toCInt()

public val SC_HOST_NAME_MAX: CInt = 126.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 141.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 142.toCInt()

public val SC_REGEXP: CInt = 127.toCInt()

public val SC_SHELL: CInt = 128.toCInt()

public val SC_SPAWN: CInt = 143.toCInt()

public val SC_SPIN_LOCKS: CInt = 144.toCInt()

public val SC_SPORADIC_SERVER: CInt = 145.toCInt()

public val SC_SS_REPL_MAX: CInt = 156.toCInt()

public val SC_SYMLOOP_MAX: CInt = 129.toCInt()

public val SC_THREAD_CPUTIME: CInt = 146.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 147.toCInt()

public val SC_TIMEOUTS: CInt = 148.toCInt()

public val SC_TRACE: CInt = 149.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 150.toCInt()

public val SC_TRACE_EVENT_NAME_MAX: CInt = 157.toCInt()

public val SC_TRACE_INHERIT: CInt = 151.toCInt()

public val SC_TRACE_LOG: CInt = 152.toCInt()

public val SC_TRACE_NAME_MAX: CInt = 158.toCInt()

public val SC_TRACE_SYS_MAX: CInt = 159.toCInt()

public val SC_TRACE_USER_EVENT_MAX: CInt = 160.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 153.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 121.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 122.toCInt()

public val SC_V6_LP64_OFF64: CInt = 123.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 124.toCInt()

public val SC_XOPEN_STREAMS: CInt = 125.toCInt()

public val SC_IPV6: CInt = 154.toCInt()

public val SC_RAW_SOCKETS: CInt = 155.toCInt()

// utmp.h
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
