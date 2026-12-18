package io.github.kotlinmania.libc.unix.linuxlike.android.b32.x86

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong

public val O_DIRECT: CInt = 0x4000.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_LARGEFILE: CInt = 32768.toCInt()

public val MAP_32BIT: CInt = 0x40.toCInt()

// Syscall table
public val SYS_RESTART_SYSCALL: CLong = 0.toCLong()

public val SYS_EXIT: CLong = 1.toCLong()

public val SYS_FORK: CLong = 2.toCLong()

public val SYS_READ: CLong = 3.toCLong()

public val SYS_WRITE: CLong = 4.toCLong()

public val SYS_OPEN: CLong = 5.toCLong()

public val SYS_CLOSE: CLong = 6.toCLong()

public val SYS_WAITPID: CLong = 7.toCLong()

public val SYS_CREAT: CLong = 8.toCLong()

public val SYS_LINK: CLong = 9.toCLong()

public val SYS_UNLINK: CLong = 10.toCLong()

public val SYS_EXECVE: CLong = 11.toCLong()

public val SYS_CHDIR: CLong = 12.toCLong()

public val SYS_TIME: CLong = 13.toCLong()

public val SYS_MKNOD: CLong = 14.toCLong()

public val SYS_CHMOD: CLong = 15.toCLong()

public val SYS_LCHOWN: CLong = 16.toCLong()

public val SYS_BREAK: CLong = 17.toCLong()

public val SYS_OLDSTAT: CLong = 18.toCLong()

public val SYS_LSEEK: CLong = 19.toCLong()

public val SYS_GETPID: CLong = 20.toCLong()

public val SYS_MOUNT: CLong = 21.toCLong()

public val SYS_UMOUNT: CLong = 22.toCLong()

public val SYS_SETUID: CLong = 23.toCLong()

public val SYS_GETUID: CLong = 24.toCLong()

public val SYS_STIME: CLong = 25.toCLong()

public val SYS_PTRACE: CLong = 26.toCLong()

public val SYS_ALARM: CLong = 27.toCLong()

public val SYS_OLDFSTAT: CLong = 28.toCLong()

public val SYS_PAUSE: CLong = 29.toCLong()

public val SYS_UTIME: CLong = 30.toCLong()

public val SYS_STTY: CLong = 31.toCLong()

public val SYS_GTTY: CLong = 32.toCLong()

public val SYS_ACCESS: CLong = 33.toCLong()

public val SYS_NICE: CLong = 34.toCLong()

public val SYS_FTIME: CLong = 35.toCLong()

public val SYS_SYNC: CLong = 36.toCLong()

public val SYS_KILL: CLong = 37.toCLong()

public val SYS_RENAME: CLong = 38.toCLong()

public val SYS_MKDIR: CLong = 39.toCLong()

public val SYS_RMDIR: CLong = 40.toCLong()

public val SYS_DUP: CLong = 41.toCLong()

public val SYS_PIPE: CLong = 42.toCLong()

public val SYS_TIMES: CLong = 43.toCLong()

public val SYS_PROF: CLong = 44.toCLong()

public val SYS_BRK: CLong = 45.toCLong()

public val SYS_SETGID: CLong = 46.toCLong()

public val SYS_GETGID: CLong = 47.toCLong()

public val SYS_SIGNAL: CLong = 48.toCLong()

public val SYS_GETEUID: CLong = 49.toCLong()

public val SYS_GETEGID: CLong = 50.toCLong()

public val SYS_ACCT: CLong = 51.toCLong()

public val SYS_UMOUNT2: CLong = 52.toCLong()

public val SYS_LOCK: CLong = 53.toCLong()

public val SYS_IOCTL: CLong = 54.toCLong()

public val SYS_FCNTL: CLong = 55.toCLong()

public val SYS_MPX: CLong = 56.toCLong()

public val SYS_SETPGID: CLong = 57.toCLong()

public val SYS_ULIMIT: CLong = 58.toCLong()

public val SYS_OLDOLDUNAME: CLong = 59.toCLong()

public val SYS_UMASK: CLong = 60.toCLong()

public val SYS_CHROOT: CLong = 61.toCLong()

public val SYS_USTAT: CLong = 62.toCLong()

public val SYS_DUP2: CLong = 63.toCLong()

public val SYS_GETPPID: CLong = 64.toCLong()

public val SYS_GETPGRP: CLong = 65.toCLong()

public val SYS_SETSID: CLong = 66.toCLong()

public val SYS_SIGACTION: CLong = 67.toCLong()

public val SYS_SGETMASK: CLong = 68.toCLong()

public val SYS_SSETMASK: CLong = 69.toCLong()

public val SYS_SETREUID: CLong = 70.toCLong()

public val SYS_SETREGID: CLong = 71.toCLong()

public val SYS_SIGSUSPEND: CLong = 72.toCLong()

public val SYS_SIGPENDING: CLong = 73.toCLong()

public val SYS_SETHOSTNAME: CLong = 74.toCLong()

public val SYS_SETRLIMIT: CLong = 75.toCLong()

public val SYS_GETRLIMIT: CLong = 76.toCLong()

public val SYS_GETRUSAGE: CLong = 77.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 78.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 79.toCLong()

public val SYS_GETGROUPS: CLong = 80.toCLong()

public val SYS_SETGROUPS: CLong = 81.toCLong()

public val SYS_SELECT: CLong = 82.toCLong()

public val SYS_SYMLINK: CLong = 83.toCLong()

public val SYS_OLDLSTAT: CLong = 84.toCLong()

public val SYS_READLINK: CLong = 85.toCLong()

public val SYS_USELIB: CLong = 86.toCLong()

public val SYS_SWAPON: CLong = 87.toCLong()

public val SYS_REBOOT: CLong = 88.toCLong()

public val SYS_READDIR: CLong = 89.toCLong()

public val SYS_MMAP: CLong = 90.toCLong()

public val SYS_MUNMAP: CLong = 91.toCLong()

public val SYS_TRUNCATE: CLong = 92.toCLong()

public val SYS_FTRUNCATE: CLong = 93.toCLong()

public val SYS_FCHMOD: CLong = 94.toCLong()

public val SYS_FCHOWN: CLong = 95.toCLong()

public val SYS_GETPRIORITY: CLong = 96.toCLong()

public val SYS_SETPRIORITY: CLong = 97.toCLong()

public val SYS_PROFIL: CLong = 98.toCLong()

public val SYS_STATFS: CLong = 99.toCLong()

public val SYS_FSTATFS: CLong = 100.toCLong()

public val SYS_IOPERM: CLong = 101.toCLong()

public val SYS_SOCKETCALL: CLong = 102.toCLong()

public val SYS_SYSLOG: CLong = 103.toCLong()

public val SYS_SETITIMER: CLong = 104.toCLong()

public val SYS_GETITIMER: CLong = 105.toCLong()

public val SYS_STAT: CLong = 106.toCLong()

public val SYS_LSTAT: CLong = 107.toCLong()

public val SYS_FSTAT: CLong = 108.toCLong()

public val SYS_OLDUNAME: CLong = 109.toCLong()

public val SYS_IOPL: CLong = 110.toCLong()

public val SYS_VHANGUP: CLong = 111.toCLong()

public val SYS_IDLE: CLong = 112.toCLong()

public val SYS_VM86OLD: CLong = 113.toCLong()

public val SYS_WAIT4: CLong = 114.toCLong()

public val SYS_SWAPOFF: CLong = 115.toCLong()

public val SYS_SYSINFO: CLong = 116.toCLong()

public val SYS_IPC: CLong = 117.toCLong()

public val SYS_FSYNC: CLong = 118.toCLong()

public val SYS_SIGRETURN: CLong = 119.toCLong()

public val SYS_CLONE: CLong = 120.toCLong()

public val SYS_SETDOMAINNAME: CLong = 121.toCLong()

public val SYS_UNAME: CLong = 122.toCLong()

public val SYS_MODIFY_LDT: CLong = 123.toCLong()

public val SYS_ADJTIMEX: CLong = 124.toCLong()

public val SYS_MPROTECT: CLong = 125.toCLong()

public val SYS_SIGPROCMASK: CLong = 126.toCLong()

public val SYS_CREATE_MODULE: CLong = 127.toCLong()

public val SYS_INIT_MODULE: CLong = 128.toCLong()

public val SYS_DELETE_MODULE: CLong = 129.toCLong()

public val SYS_GET_KERNEL_SYMS: CLong = 130.toCLong()

public val SYS_QUOTACTL: CLong = 131.toCLong()

public val SYS_GETPGID: CLong = 132.toCLong()

public val SYS_FCHDIR: CLong = 133.toCLong()

public val SYS_BDFLUSH: CLong = 134.toCLong()

public val SYS_SYSFS: CLong = 135.toCLong()

public val SYS_PERSONALITY: CLong = 136.toCLong()

public val SYS_AFS_SYSCALL: CLong = 137.toCLong()

public val SYS_SETFSUID: CLong = 138.toCLong()

public val SYS_SETFSGID: CLong = 139.toCLong()

// Note(android): SysLlseek is in the NDK sources but for some reason is
// not available in the tests
// pub const SysLlseek: cLong = 140;
public val SYS_GETDENTS: CLong = 141.toCLong()

// Note(android): SysNewselect is in the NDK sources but for some reason is
// not available in the tests
// pub const SysNewselect: cLong = 142;
public val SYS_FLOCK: CLong = 143.toCLong()

public val SYS_MSYNC: CLong = 144.toCLong()

public val SYS_READV: CLong = 145.toCLong()

public val SYS_WRITEV: CLong = 146.toCLong()

public val SYS_GETSID: CLong = 147.toCLong()

public val SYS_FDATASYNC: CLong = 148.toCLong()

// Note(android): SysLlseek is in the NDK sources but for some reason is
// not available in the tests
// pub const SysSysctl: cLong = 149;
public val SYS_MLOCK: CLong = 150.toCLong()

public val SYS_MUNLOCK: CLong = 151.toCLong()

public val SYS_MLOCKALL: CLong = 152.toCLong()

public val SYS_MUNLOCKALL: CLong = 153.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 154.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 155.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 156.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 157.toCLong()

public val SYS_SCHED_YIELD: CLong = 158.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 159.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 160.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 161.toCLong()

public val SYS_NANOSLEEP: CLong = 162.toCLong()

public val SYS_MREMAP: CLong = 163.toCLong()

public val SYS_SETRESUID: CLong = 164.toCLong()

public val SYS_GETRESUID: CLong = 165.toCLong()

public val SYS_VM86: CLong = 166.toCLong()

public val SYS_QUERY_MODULE: CLong = 167.toCLong()

public val SYS_POLL: CLong = 168.toCLong()

public val SYS_NFSSERVCTL: CLong = 169.toCLong()

public val SYS_SETRESGID: CLong = 170.toCLong()

public val SYS_GETRESGID: CLong = 171.toCLong()

public val SYS_PRCTL: CLong = 172.toCLong()

public val SYS_RT_SIGRETURN: CLong = 173.toCLong()

public val SYS_RT_SIGACTION: CLong = 174.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 175.toCLong()

public val SYS_RT_SIGPENDING: CLong = 176.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 177.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 178.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 179.toCLong()

public val SYS_PREAD64: CLong = 180.toCLong()

public val SYS_PWRITE64: CLong = 181.toCLong()

public val SYS_CHOWN: CLong = 182.toCLong()

public val SYS_GETCWD: CLong = 183.toCLong()

public val SYS_CAPGET: CLong = 184.toCLong()

public val SYS_CAPSET: CLong = 185.toCLong()

public val SYS_SIGALTSTACK: CLong = 186.toCLong()

public val SYS_SENDFILE: CLong = 187.toCLong()

public val SYS_GETPMSG: CLong = 188.toCLong()

public val SYS_PUTPMSG: CLong = 189.toCLong()

public val SYS_VFORK: CLong = 190.toCLong()

public val SYS_UGETRLIMIT: CLong = 191.toCLong()

public val SYS_MMAP2: CLong = 192.toCLong()

public val SYS_TRUNCATE64: CLong = 193.toCLong()

public val SYS_FTRUNCATE64: CLong = 194.toCLong()

public val SYS_STAT64: CLong = 195.toCLong()

public val SYS_LSTAT64: CLong = 196.toCLong()

public val SYS_FSTAT64: CLong = 197.toCLong()

public val SYS_LCHOWN32: CLong = 198.toCLong()

public val SYS_GETUID32: CLong = 199.toCLong()

public val SYS_GETGID32: CLong = 200.toCLong()

public val SYS_GETEUID32: CLong = 201.toCLong()

public val SYS_GETEGID32: CLong = 202.toCLong()

public val SYS_SETREUID32: CLong = 203.toCLong()

public val SYS_SETREGID32: CLong = 204.toCLong()

public val SYS_GETGROUPS32: CLong = 205.toCLong()

public val SYS_SETGROUPS32: CLong = 206.toCLong()

public val SYS_FCHOWN32: CLong = 207.toCLong()

public val SYS_SETRESUID32: CLong = 208.toCLong()

public val SYS_GETRESUID32: CLong = 209.toCLong()

public val SYS_SETRESGID32: CLong = 210.toCLong()

public val SYS_GETRESGID32: CLong = 211.toCLong()

public val SYS_CHOWN32: CLong = 212.toCLong()

public val SYS_SETUID32: CLong = 213.toCLong()

public val SYS_SETGID32: CLong = 214.toCLong()

public val SYS_SETFSUID32: CLong = 215.toCLong()

public val SYS_SETFSGID32: CLong = 216.toCLong()

public val SYS_PIVOT_ROOT: CLong = 217.toCLong()

public val SYS_MINCORE: CLong = 218.toCLong()

public val SYS_MADVISE: CLong = 219.toCLong()

public val SYS_GETDENTS64: CLong = 220.toCLong()

public val SYS_FCNTL64: CLong = 221.toCLong()

public val SYS_GETTID: CLong = 224.toCLong()

public val SYS_READAHEAD: CLong = 225.toCLong()

public val SYS_SETXATTR: CLong = 226.toCLong()

public val SYS_LSETXATTR: CLong = 227.toCLong()

public val SYS_FSETXATTR: CLong = 228.toCLong()

public val SYS_GETXATTR: CLong = 229.toCLong()

public val SYS_LGETXATTR: CLong = 230.toCLong()

public val SYS_FGETXATTR: CLong = 231.toCLong()

public val SYS_LISTXATTR: CLong = 232.toCLong()

public val SYS_LLISTXATTR: CLong = 233.toCLong()

public val SYS_FLISTXATTR: CLong = 234.toCLong()

public val SYS_REMOVEXATTR: CLong = 235.toCLong()

public val SYS_LREMOVEXATTR: CLong = 236.toCLong()

public val SYS_FREMOVEXATTR: CLong = 237.toCLong()

public val SYS_TKILL: CLong = 238.toCLong()

public val SYS_SENDFILE64: CLong = 239.toCLong()

public val SYS_FUTEX: CLong = 240.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 241.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 242.toCLong()

public val SYS_SET_THREAD_AREA: CLong = 243.toCLong()

public val SYS_GET_THREAD_AREA: CLong = 244.toCLong()

public val SYS_IO_SETUP: CLong = 245.toCLong()

public val SYS_IO_DESTROY: CLong = 246.toCLong()

public val SYS_IO_GETEVENTS: CLong = 247.toCLong()

public val SYS_IO_SUBMIT: CLong = 248.toCLong()

public val SYS_IO_CANCEL: CLong = 249.toCLong()

public val SYS_FADVISE64: CLong = 250.toCLong()

public val SYS_EXIT_GROUP: CLong = 252.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 253.toCLong()

public val SYS_EPOLL_CREATE: CLong = 254.toCLong()

public val SYS_EPOLL_CTL: CLong = 255.toCLong()

public val SYS_EPOLL_WAIT: CLong = 256.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 257.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 258.toCLong()

public val SYS_TIMER_CREATE: CLong = 259.toCLong()

public val SYS_TIMER_SETTIME: CLong = 260.toCLong()

public val SYS_TIMER_GETTIME: CLong = 261.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 262.toCLong()

public val SYS_TIMER_DELETE: CLong = 263.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 264.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 265.toCLong()

public val SYS_CLOCK_GETRES: CLong = 266.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 267.toCLong()

public val SYS_STATFS64: CLong = 268.toCLong()

public val SYS_FSTATFS64: CLong = 269.toCLong()

public val SYS_TGKILL: CLong = 270.toCLong()

public val SYS_UTIMES: CLong = 271.toCLong()

public val SYS_FADVISE64_64: CLong = 272.toCLong()

public val SYS_VSERVER: CLong = 273.toCLong()

public val SYS_MBIND: CLong = 274.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 275.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 276.toCLong()

public val SYS_MQ_OPEN: CLong = 277.toCLong()

public val SYS_MQ_UNLINK: CLong = 278.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 279.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 280.toCLong()

public val SYS_MQ_NOTIFY: CLong = 281.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 282.toCLong()

public val SYS_KEXEC_LOAD: CLong = 283.toCLong()

public val SYS_WAITID: CLong = 284.toCLong()

public val SYS_ADD_KEY: CLong = 286.toCLong()

public val SYS_REQUEST_KEY: CLong = 287.toCLong()

public val SYS_KEYCTL: CLong = 288.toCLong()

public val SYS_IOPRIO_SET: CLong = 289.toCLong()

public val SYS_IOPRIO_GET: CLong = 290.toCLong()

public val SYS_INOTIFY_INIT: CLong = 291.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 292.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 293.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 294.toCLong()

public val SYS_OPENAT: CLong = 295.toCLong()

public val SYS_MKDIRAT: CLong = 296.toCLong()

public val SYS_MKNODAT: CLong = 297.toCLong()

public val SYS_FCHOWNAT: CLong = 298.toCLong()

public val SYS_FUTIMESAT: CLong = 299.toCLong()

public val SYS_FSTATAT64: CLong = 300.toCLong()

public val SYS_UNLINKAT: CLong = 301.toCLong()

public val SYS_RENAMEAT: CLong = 302.toCLong()

public val SYS_LINKAT: CLong = 303.toCLong()

public val SYS_SYMLINKAT: CLong = 304.toCLong()

public val SYS_READLINKAT: CLong = 305.toCLong()

public val SYS_FCHMODAT: CLong = 306.toCLong()

public val SYS_FACCESSAT: CLong = 307.toCLong()

public val SYS_PSELECT6: CLong = 308.toCLong()

public val SYS_PPOLL: CLong = 309.toCLong()

public val SYS_UNSHARE: CLong = 310.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 311.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 312.toCLong()

public val SYS_SPLICE: CLong = 313.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 314.toCLong()

public val SYS_TEE: CLong = 315.toCLong()

public val SYS_VMSPLICE: CLong = 316.toCLong()

public val SYS_MOVE_PAGES: CLong = 317.toCLong()

public val SYS_GETCPU: CLong = 318.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 319.toCLong()

public val SYS_UTIMENSAT: CLong = 320.toCLong()

public val SYS_SIGNALFD: CLong = 321.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 322.toCLong()

public val SYS_EVENTFD: CLong = 323.toCLong()

public val SYS_FALLOCATE: CLong = 324.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 325.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 326.toCLong()

public val SYS_SIGNALFD4: CLong = 327.toCLong()

public val SYS_EVENTFD2: CLong = 328.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 329.toCLong()

public val SYS_DUP3: CLong = 330.toCLong()

public val SYS_PIPE2: CLong = 331.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 332.toCLong()

public val SYS_PREADV: CLong = 333.toCLong()

public val SYS_PWRITEV: CLong = 334.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 335.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 336.toCLong()

public val SYS_RECVMMSG: CLong = 337.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 338.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 339.toCLong()

public val SYS_PRLIMIT64: CLong = 340.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 341.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 342.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 343.toCLong()

public val SYS_SYNCFS: CLong = 344.toCLong()

public val SYS_SENDMMSG: CLong = 345.toCLong()

public val SYS_SETNS: CLong = 346.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 347.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 348.toCLong()

public val SYS_KCMP: CLong = 349.toCLong()

public val SYS_FINIT_MODULE: CLong = 350.toCLong()

public val SYS_SCHED_SETATTR: CLong = 351.toCLong()

public val SYS_SCHED_GETATTR: CLong = 352.toCLong()

public val SYS_RENAMEAT2: CLong = 353.toCLong()

public val SYS_SECCOMP: CLong = 354.toCLong()

public val SYS_GETRANDOM: CLong = 355.toCLong()

public val SYS_MEMFD_CREATE: CLong = 356.toCLong()

public val SYS_BPF: CLong = 357.toCLong()

public val SYS_EXECVEAT: CLong = 358.toCLong()

public val SYS_SOCKET: CLong = 359.toCLong()

public val SYS_SOCKETPAIR: CLong = 360.toCLong()

public val SYS_BIND: CLong = 361.toCLong()

public val SYS_CONNECT: CLong = 362.toCLong()

public val SYS_LISTEN: CLong = 363.toCLong()

public val SYS_ACCEPT4: CLong = 364.toCLong()

public val SYS_GETSOCKOPT: CLong = 365.toCLong()

public val SYS_SETSOCKOPT: CLong = 366.toCLong()

public val SYS_GETSOCKNAME: CLong = 367.toCLong()

public val SYS_GETPEERNAME: CLong = 368.toCLong()

public val SYS_SENDTO: CLong = 369.toCLong()

public val SYS_SENDMSG: CLong = 370.toCLong()

public val SYS_RECVFROM: CLong = 371.toCLong()

public val SYS_RECVMSG: CLong = 372.toCLong()

public val SYS_SHUTDOWN: CLong = 373.toCLong()

public val SYS_USERFAULTFD: CLong = 374.toCLong()

public val SYS_MEMBARRIER: CLong = 375.toCLong()

public val SYS_MLOCK2: CLong = 376.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 377.toCLong()

public val SYS_PREADV2: CLong = 378.toCLong()

public val SYS_PWRITEV2: CLong = 379.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 380.toCLong()

public val SYS_PKEY_ALLOC: CLong = 381.toCLong()

public val SYS_PKEY_FREE: CLong = 382.toCLong()

public val SYS_STATX: CLong = 383.toCLong()

public val SYS_PIDFD_SEND_SIGNAL: CLong = 424.toCLong()

public val SYS_IO_URING_SETUP: CLong = 425.toCLong()

public val SYS_IO_URING_ENTER: CLong = 426.toCLong()

public val SYS_IO_URING_REGISTER: CLong = 427.toCLong()

public val SYS_OPEN_TREE: CLong = 428.toCLong()

public val SYS_MOVE_MOUNT: CLong = 429.toCLong()

public val SYS_FSOPEN: CLong = 430.toCLong()

public val SYS_FSCONFIG: CLong = 431.toCLong()

public val SYS_FSMOUNT: CLong = 432.toCLong()

public val SYS_FSPICK: CLong = 433.toCLong()

public val SYS_PIDFD_OPEN: CLong = 434.toCLong()

public val SYS_CLONE3: CLong = 435.toCLong()

public val SYS_CLOSE_RANGE: CLong = 436.toCLong()

public val SYS_OPENAT2: CLong = 437.toCLong()

public val SYS_PIDFD_GETFD: CLong = 438.toCLong()

public val SYS_FACCESSAT2: CLong = 439.toCLong()

public val SYS_PROCESS_MADVISE: CLong = 440.toCLong()

public val SYS_EPOLL_PWAIT2: CLong = 441.toCLong()

public val SYS_MOUNT_SETATTR: CLong = 442.toCLong()

public val SYS_QUOTACTL_FD: CLong = 443.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 450.toCLong()

// offsets in userRegsStructs, from sys/reg.h
public val EBX: CInt = 0.toCInt()

public val ECX: CInt = 1.toCInt()

public val EDX: CInt = 2.toCInt()

public val ESI: CInt = 3.toCInt()

public val EDI: CInt = 4.toCInt()

public val EBP: CInt = 5.toCInt()

public val EAX: CInt = 6.toCInt()

public val DS: CInt = 7.toCInt()

public val ES: CInt = 8.toCInt()

public val FS: CInt = 9.toCInt()

public val GS: CInt = 10.toCInt()

public val ORIG_EAX: CInt = 11.toCInt()

public val EIP: CInt = 12.toCInt()

public val CS: CInt = 13.toCInt()

public val EFL: CInt = 14.toCInt()

public val UESP: CInt = 15.toCInt()

public val SS: CInt = 16.toCInt()

// offsets in mcontextT.gregs from sys/ucontext.h
public val REG_GS: CInt = 0.toCInt()

public val REG_FS: CInt = 1.toCInt()

public val REG_ES: CInt = 2.toCInt()

public val REG_DS: CInt = 3.toCInt()

public val REG_EDI: CInt = 4.toCInt()

public val REG_ESI: CInt = 5.toCInt()

public val REG_EBP: CInt = 6.toCInt()

public val REG_ESP: CInt = 7.toCInt()

public val REG_EBX: CInt = 8.toCInt()

public val REG_EDX: CInt = 9.toCInt()

public val REG_ECX: CInt = 10.toCInt()

public val REG_EAX: CInt = 11.toCInt()

public val REG_TRAPNO: CInt = 12.toCInt()

public val REG_ERR: CInt = 13.toCInt()

public val REG_EIP: CInt = 14.toCInt()

public val REG_CS: CInt = 15.toCInt()

public val REG_EFL: CInt = 16.toCInt()

public val REG_UESP: CInt = 17.toCInt()

public val REG_SS: CInt = 18.toCInt()

// From NDK's asm/auxvec.h
public val AT_SYSINFO: CUlong = 32u.toCUlong()

public val AT_SYSINFO_EHDR: CUlong = 33u.toCUlong()

public val AT_VECTOR_SIZE_ARCH: CUlong = 3u.toCUlong()

// socketcall values from linux/net.h (only the needed ones, and not public)
public val SYS_ACCEPT41: CInt = 18.toCInt()
