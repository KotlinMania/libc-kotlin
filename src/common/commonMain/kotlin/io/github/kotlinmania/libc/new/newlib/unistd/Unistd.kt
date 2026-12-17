// port-lint: source new/newlib/unistd.rs
package io.github.kotlinmania.libc.new.newlib.unistd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

// Header: `unistd.h`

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
