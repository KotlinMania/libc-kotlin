package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.loongarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadMutexT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.toUsize

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

public val PTHREAD_RECURSIVE_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                1.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val PTHREAD_ERRORCHECK_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                2.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val PTHREAD_ADAPTIVE_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                3.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val HWCAP_LOONGARCH_CPUCFG: CUlong = 1u.toCUlong() shl 0

public val HWCAP_LOONGARCH_LAM: CUlong = 1u.toCUlong() shl 1

public val HWCAP_LOONGARCH_UAL: CUlong = 1u.toCUlong() shl 2

public val HWCAP_LOONGARCH_FPU: CUlong = 1u.toCUlong() shl 3

public val HWCAP_LOONGARCH_LSX: CUlong = 1u.toCUlong() shl 4

public val HWCAP_LOONGARCH_LASX: CUlong = 1u.toCUlong() shl 5

public val HWCAP_LOONGARCH_CRC32: CUlong = 1u.toCUlong() shl 6

public val HWCAP_LOONGARCH_COMPLEX: CUlong = 1u.toCUlong() shl 7

public val HWCAP_LOONGARCH_CRYPTO: CUlong = 1u.toCUlong() shl 8

public val HWCAP_LOONGARCH_LVZ: CUlong = 1u.toCUlong() shl 9

public val HWCAP_LOONGARCH_LBT_X86: CUlong = 1u.toCUlong() shl 10

public val HWCAP_LOONGARCH_LBT_ARM: CUlong = 1u.toCUlong() shl 11

public val HWCAP_LOONGARCH_LBT_MIPS: CUlong = 1u.toCUlong() shl 12

public val HWCAP_LOONGARCH_PTW: CUlong = 1u.toCUlong() shl 13

public val SYS_IO_SETUP: CLong = 0.toCLong()

public val SYS_IO_DESTROY: CLong = 1.toCLong()

public val SYS_IO_SUBMIT: CLong = 2.toCLong()

public val SYS_IO_CANCEL: CLong = 3.toCLong()

public val SYS_IO_GETEVENTS: CLong = 4.toCLong()

public val SYS_SETXATTR: CLong = 5.toCLong()

public val SYS_LSETXATTR: CLong = 6.toCLong()

public val SYS_FSETXATTR: CLong = 7.toCLong()

public val SYS_GETXATTR: CLong = 8.toCLong()

public val SYS_LGETXATTR: CLong = 9.toCLong()

public val SYS_FGETXATTR: CLong = 10.toCLong()

public val SYS_LISTXATTR: CLong = 11.toCLong()

public val SYS_LLISTXATTR: CLong = 12.toCLong()

public val SYS_FLISTXATTR: CLong = 13.toCLong()

public val SYS_REMOVEXATTR: CLong = 14.toCLong()

public val SYS_LREMOVEXATTR: CLong = 15.toCLong()

public val SYS_FREMOVEXATTR: CLong = 16.toCLong()

public val SYS_GETCWD: CLong = 17.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 18.toCLong()

public val SYS_EVENTFD2: CLong = 19.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 20.toCLong()

public val SYS_EPOLL_CTL: CLong = 21.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 22.toCLong()

public val SYS_DUP: CLong = 23.toCLong()

public val SYS_DUP3: CLong = 24.toCLong()

public val SYS_FCNTL: CLong = 25.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 26.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 27.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 28.toCLong()

public val SYS_IOCTL: CLong = 29.toCLong()

public val SYS_IOPRIO_SET: CLong = 30.toCLong()

public val SYS_IOPRIO_GET: CLong = 31.toCLong()

public val SYS_FLOCK: CLong = 32.toCLong()

public val SYS_MKNODAT: CLong = 33.toCLong()

public val SYS_MKDIRAT: CLong = 34.toCLong()

public val SYS_UNLINKAT: CLong = 35.toCLong()

public val SYS_SYMLINKAT: CLong = 36.toCLong()

public val SYS_LINKAT: CLong = 37.toCLong()

public val SYS_UMOUNT2: CLong = 39.toCLong()

public val SYS_MOUNT: CLong = 40.toCLong()

public val SYS_PIVOT_ROOT: CLong = 41.toCLong()

public val SYS_NFSSERVCTL: CLong = 42.toCLong()

public val SYS_STATFS: CLong = 43.toCLong()

public val SYS_FSTATFS: CLong = 44.toCLong()

public val SYS_TRUNCATE: CLong = 45.toCLong()

public val SYS_FTRUNCATE: CLong = 46.toCLong()

public val SYS_FALLOCATE: CLong = 47.toCLong()

public val SYS_FACCESSAT: CLong = 48.toCLong()

public val SYS_CHDIR: CLong = 49.toCLong()

public val SYS_FCHDIR: CLong = 50.toCLong()

public val SYS_CHROOT: CLong = 51.toCLong()

public val SYS_FCHMOD: CLong = 52.toCLong()

public val SYS_FCHMODAT: CLong = 53.toCLong()

public val SYS_FCHOWNAT: CLong = 54.toCLong()

public val SYS_FCHOWN: CLong = 55.toCLong()

public val SYS_OPENAT: CLong = 56.toCLong()

public val SYS_CLOSE: CLong = 57.toCLong()

public val SYS_VHANGUP: CLong = 58.toCLong()

public val SYS_PIPE2: CLong = 59.toCLong()

public val SYS_QUOTACTL: CLong = 60.toCLong()

public val SYS_GETDENTS64: CLong = 61.toCLong()

public val SYS_LSEEK: CLong = 62.toCLong()

public val SYS_READ: CLong = 63.toCLong()

public val SYS_WRITE: CLong = 64.toCLong()

public val SYS_READV: CLong = 65.toCLong()

public val SYS_WRITEV: CLong = 66.toCLong()

public val SYS_PREAD64: CLong = 67.toCLong()

public val SYS_PWRITE64: CLong = 68.toCLong()

public val SYS_PREADV: CLong = 69.toCLong()

public val SYS_PWRITEV: CLong = 70.toCLong()

public val SYS_SENDFILE: CLong = 71.toCLong()

public val SYS_PSELECT6: CLong = 72.toCLong()

public val SYS_PPOLL: CLong = 73.toCLong()

public val SYS_SIGNALFD4: CLong = 74.toCLong()

public val SYS_VMSPLICE: CLong = 75.toCLong()

public val SYS_SPLICE: CLong = 76.toCLong()

public val SYS_TEE: CLong = 77.toCLong()

public val SYS_READLINKAT: CLong = 78.toCLong()

public val SYS_SYNC: CLong = 81.toCLong()

public val SYS_FSYNC: CLong = 82.toCLong()

public val SYS_FDATASYNC: CLong = 83.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 84.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 85.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 86.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 87.toCLong()

public val SYS_UTIMENSAT: CLong = 88.toCLong()

public val SYS_ACCT: CLong = 89.toCLong()

public val SYS_CAPGET: CLong = 90.toCLong()

public val SYS_CAPSET: CLong = 91.toCLong()

public val SYS_PERSONALITY: CLong = 92.toCLong()

public val SYS_EXIT: CLong = 93.toCLong()

public val SYS_EXIT_GROUP: CLong = 94.toCLong()

public val SYS_WAITID: CLong = 95.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 96.toCLong()

public val SYS_UNSHARE: CLong = 97.toCLong()

public val SYS_FUTEX: CLong = 98.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 99.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 100.toCLong()

public val SYS_NANOSLEEP: CLong = 101.toCLong()

public val SYS_GETITIMER: CLong = 102.toCLong()

public val SYS_SETITIMER: CLong = 103.toCLong()

public val SYS_KEXEC_LOAD: CLong = 104.toCLong()

public val SYS_INIT_MODULE: CLong = 105.toCLong()

public val SYS_DELETE_MODULE: CLong = 106.toCLong()

public val SYS_TIMER_CREATE: CLong = 107.toCLong()

public val SYS_TIMER_GETTIME: CLong = 108.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 109.toCLong()

public val SYS_TIMER_SETTIME: CLong = 110.toCLong()

public val SYS_TIMER_DELETE: CLong = 111.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 112.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 113.toCLong()

public val SYS_CLOCK_GETRES: CLong = 114.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 115.toCLong()

public val SYS_SYSLOG: CLong = 116.toCLong()

public val SYS_PTRACE: CLong = 117.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 118.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 119.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 120.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 121.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 122.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 123.toCLong()

public val SYS_SCHED_YIELD: CLong = 124.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 125.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 126.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 127.toCLong()

public val SYS_RESTART_SYSCALL: CLong = 128.toCLong()

public val SYS_KILL: CLong = 129.toCLong()

public val SYS_TKILL: CLong = 130.toCLong()

public val SYS_TGKILL: CLong = 131.toCLong()

public val SYS_SIGALTSTACK: CLong = 132.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 133.toCLong()

public val SYS_RT_SIGACTION: CLong = 134.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 135.toCLong()

public val SYS_RT_SIGPENDING: CLong = 136.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 137.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 138.toCLong()

public val SYS_RT_SIGRETURN: CLong = 139.toCLong()

public val SYS_SETPRIORITY: CLong = 140.toCLong()

public val SYS_GETPRIORITY: CLong = 141.toCLong()

public val SYS_REBOOT: CLong = 142.toCLong()

public val SYS_SETREGID: CLong = 143.toCLong()

public val SYS_SETGID: CLong = 144.toCLong()

public val SYS_SETREUID: CLong = 145.toCLong()

public val SYS_SETUID: CLong = 146.toCLong()

public val SYS_SETRESUID: CLong = 147.toCLong()

public val SYS_GETRESUID: CLong = 148.toCLong()

public val SYS_SETRESGID: CLong = 149.toCLong()

public val SYS_GETRESGID: CLong = 150.toCLong()

public val SYS_SETFSUID: CLong = 151.toCLong()

public val SYS_SETFSGID: CLong = 152.toCLong()

public val SYS_TIMES: CLong = 153.toCLong()

public val SYS_SETPGID: CLong = 154.toCLong()

public val SYS_GETPGID: CLong = 155.toCLong()

public val SYS_GETSID: CLong = 156.toCLong()

public val SYS_SETSID: CLong = 157.toCLong()

public val SYS_GETGROUPS: CLong = 158.toCLong()

public val SYS_SETGROUPS: CLong = 159.toCLong()

public val SYS_UNAME: CLong = 160.toCLong()

public val SYS_SETHOSTNAME: CLong = 161.toCLong()

public val SYS_SETDOMAINNAME: CLong = 162.toCLong()

public val SYS_GETRUSAGE: CLong = 165.toCLong()

public val SYS_UMASK: CLong = 166.toCLong()

public val SYS_PRCTL: CLong = 167.toCLong()

public val SYS_GETCPU: CLong = 168.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 169.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 170.toCLong()

public val SYS_ADJTIMEX: CLong = 171.toCLong()

public val SYS_GETPID: CLong = 172.toCLong()

public val SYS_GETPPID: CLong = 173.toCLong()

public val SYS_GETUID: CLong = 174.toCLong()

public val SYS_GETEUID: CLong = 175.toCLong()

public val SYS_GETGID: CLong = 176.toCLong()

public val SYS_GETEGID: CLong = 177.toCLong()

public val SYS_GETTID: CLong = 178.toCLong()

public val SYS_SYSINFO: CLong = 179.toCLong()

public val SYS_MQ_OPEN: CLong = 180.toCLong()

public val SYS_MQ_UNLINK: CLong = 181.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 182.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 183.toCLong()

public val SYS_MQ_NOTIFY: CLong = 184.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 185.toCLong()

public val SYS_MSGGET: CLong = 186.toCLong()

public val SYS_MSGCTL: CLong = 187.toCLong()

public val SYS_MSGRCV: CLong = 188.toCLong()

public val SYS_MSGSND: CLong = 189.toCLong()

public val SYS_SEMGET: CLong = 190.toCLong()

public val SYS_SEMCTL: CLong = 191.toCLong()

public val SYS_SEMTIMEDOP: CLong = 192.toCLong()

public val SYS_SEMOP: CLong = 193.toCLong()

public val SYS_SHMGET: CLong = 194.toCLong()

public val SYS_SHMCTL: CLong = 195.toCLong()

public val SYS_SHMAT: CLong = 196.toCLong()

public val SYS_SHMDT: CLong = 197.toCLong()

public val SYS_SOCKET: CLong = 198.toCLong()

public val SYS_SOCKETPAIR: CLong = 199.toCLong()

public val SYS_BIND: CLong = 200.toCLong()

public val SYS_LISTEN: CLong = 201.toCLong()

public val SYS_ACCEPT: CLong = 202.toCLong()

public val SYS_CONNECT: CLong = 203.toCLong()

public val SYS_GETSOCKNAME: CLong = 204.toCLong()

public val SYS_GETPEERNAME: CLong = 205.toCLong()

public val SYS_SENDTO: CLong = 206.toCLong()

public val SYS_RECVFROM: CLong = 207.toCLong()

public val SYS_SETSOCKOPT: CLong = 208.toCLong()

public val SYS_GETSOCKOPT: CLong = 209.toCLong()

public val SYS_SHUTDOWN: CLong = 210.toCLong()

public val SYS_SENDMSG: CLong = 211.toCLong()

public val SYS_RECVMSG: CLong = 212.toCLong()

public val SYS_READAHEAD: CLong = 213.toCLong()

public val SYS_BRK: CLong = 214.toCLong()

public val SYS_MUNMAP: CLong = 215.toCLong()

public val SYS_MREMAP: CLong = 216.toCLong()

public val SYS_ADD_KEY: CLong = 217.toCLong()

public val SYS_REQUEST_KEY: CLong = 218.toCLong()

public val SYS_KEYCTL: CLong = 219.toCLong()

public val SYS_CLONE: CLong = 220.toCLong()

public val SYS_EXECVE: CLong = 221.toCLong()

public val SYS_MMAP: CLong = 222.toCLong()

public val SYS_FADVISE64: CLong = 223.toCLong()

public val SYS_SWAPON: CLong = 224.toCLong()

public val SYS_SWAPOFF: CLong = 225.toCLong()

public val SYS_MPROTECT: CLong = 226.toCLong()

public val SYS_MSYNC: CLong = 227.toCLong()

public val SYS_MLOCK: CLong = 228.toCLong()

public val SYS_MUNLOCK: CLong = 229.toCLong()

public val SYS_MLOCKALL: CLong = 230.toCLong()

public val SYS_MUNLOCKALL: CLong = 231.toCLong()

public val SYS_MINCORE: CLong = 232.toCLong()

public val SYS_MADVISE: CLong = 233.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 234.toCLong()

public val SYS_MBIND: CLong = 235.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 236.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 237.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 238.toCLong()

public val SYS_MOVE_PAGES: CLong = 239.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 240.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 241.toCLong()

public val SYS_ACCEPT4: CLong = 242.toCLong()

public val SYS_RECVMMSG: CLong = 243.toCLong()

// pub const SysArchSpecificSyscall: cLong = 244;
public val SYS_WAIT4: CLong = 260.toCLong()

public val SYS_PRLIMIT64: CLong = 261.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 262.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 263.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 264.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 265.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 266.toCLong()

public val SYS_SYNCFS: CLong = 267.toCLong()

public val SYS_SETNS: CLong = 268.toCLong()

public val SYS_SENDMMSG: CLong = 269.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 270.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 271.toCLong()

public val SYS_KCMP: CLong = 272.toCLong()

public val SYS_FINIT_MODULE: CLong = 273.toCLong()

public val SYS_SCHED_SETATTR: CLong = 274.toCLong()

public val SYS_SCHED_GETATTR: CLong = 275.toCLong()

public val SYS_RENAMEAT2: CLong = 276.toCLong()

public val SYS_SECCOMP: CLong = 277.toCLong()

public val SYS_GETRANDOM: CLong = 278.toCLong()

public val SYS_MEMFD_CREATE: CLong = 279.toCLong()

public val SYS_BPF: CLong = 280.toCLong()

public val SYS_EXECVEAT: CLong = 281.toCLong()

public val SYS_USERFAULTFD: CLong = 282.toCLong()

public val SYS_MEMBARRIER: CLong = 283.toCLong()

public val SYS_MLOCK2: CLong = 284.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 285.toCLong()

public val SYS_PREADV2: CLong = 286.toCLong()

public val SYS_PWRITEV2: CLong = 287.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 288.toCLong()

public val SYS_PKEY_ALLOC: CLong = 289.toCLong()

public val SYS_PKEY_FREE: CLong = 290.toCLong()

public val SYS_STATX: CLong = 291.toCLong()

public val SYS_IO_PGETEVENTS: CLong = 292.toCLong()

public val SYS_RSEQ: CLong = 293.toCLong()

public val SYS_KEXEC_FILE_LOAD: CLong = 294.toCLong()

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

public val SYS_PROCESS_MRELEASE: CLong = 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 450.toCLong()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val O_DIRECT: CInt = 16384.toCInt()

public val O_DIRECTORY: CInt = 65536.toCInt()

public val O_NOFOLLOW: CInt = 131072.toCInt()

public val O_TRUNC: CInt = 512.toCInt()

public val O_NOATIME: CInt = 262144.toCInt()

public val O_CLOEXEC: CInt = 524288.toCInt()

public val O_PATH: CInt = 2097152.toCInt()

public val O_TMPFILE: CInt = 4194304.toCInt() or O_DIRECTORY

public val O_APPEND: CInt = 1024.toCInt()

public val O_CREAT: CInt = 64.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_NOCTTY: CInt = 256.toCInt()

public val O_NONBLOCK: CInt = 2048.toCInt()

public val FASYNC: CInt = 8192.toCInt()

public val O_SYNC: CInt = 1052672.toCInt()

public val O_RSYNC: CInt = 1052672.toCInt()

public val O_FSYNC: CInt = O_SYNC

public val O_ASYNC: CInt = 8192.toCInt()

public val O_DSYNC: CInt = 4096.toCInt()

public val O_NDELAY: CInt = O_NONBLOCK

public val F_RDLCK: CInt = 0.toCInt()

public val F_WRLCK: CInt = 1.toCInt()

public val F_UNLCK: CInt = 2.toCInt()

public val F_GETLK: CInt = 5.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val EDEADLK: CInt = 35.toCInt()

public val EDEADLOCK: CInt = 35.toCInt()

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

public val EMULTIHOP: CInt = 72.toCInt()

public val EOVERFLOW: CInt = 75.toCInt()

public val ENOTUNIQ: CInt = 76.toCInt()

public val EBADFD: CInt = 77.toCInt()

public val EBADMSG: CInt = 74.toCInt()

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

public val ERFKILL: CInt = 132.toCInt()

public val EHWPOISON: CInt = 133.toCInt()

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val MAP_NORESERVE: CInt = 0x4000.toCInt()

public val MAP_ANONYMOUS: CInt = 0x0020.toCInt()

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_GROWSDOWN: CInt = 0x0100.toCInt()

public val MAP_DENYWRITE: CInt = 0x0800.toCInt()

public val MAP_EXECUTABLE: CInt = 0x1000.toCInt()

public val MAP_LOCKED: CInt = 0x2000.toCInt()

public val MAP_POPULATE: CInt = 0x8000.toCInt()

public val MAP_NONBLOCK: CInt = 0x10000.toCInt()

public val MAP_STACK: CInt = 0x20000.toCInt()

public val MAP_HUGETLB: CInt = 0x40000.toCInt()

public val MAP_SYNC: CInt = 0x080000.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MCL_ONFAULT: CInt = 0x0004.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SFD_NONBLOCK: CInt = 0x800.toCInt()

public val SFD_CLOEXEC: CInt = 0x080000.toCInt()

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000004.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00000002.toCInt()

public val SIG_BLOCK: CInt = 0.toCInt()

public val SIG_UNBLOCK: CInt = 1.toCInt()

public val SIG_SETMASK: CInt = 2.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGPOLL: CInt = 29.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIGSYS: CInt = 31.toCInt()

public val SIGUNUSED: CInt = 31.toCInt()

public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

public val PTRACE_GETFPREGS: CUint = 14u.toCUint()

public val PTRACE_SETFPREGS: CUint = 15u.toCUint()

public val PTRACE_DETACH: CUint = 17u.toCUint()

public val PTRACE_GETFPXREGS: CUint = 18u.toCUint()

public val PTRACE_SETFPXREGS: CUint = 19u.toCUint()

public val PTRACE_GETREGS: CUint = 12u.toCUint()

public val PTRACE_SETREGS: CUint = 13u.toCUint()

public val PTRACE_SYSEMU: CUint = 31u.toCUint()

public val PTRACE_SYSEMU_SINGLESTEP: CUint = 32u.toCUint()

public val RTLD_DEEPBIND: CInt = 0x8.toCInt()

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val RTLD_NOLOAD: CInt = 0x4.toCInt()

public val VEOF: Usize = 4u.toUsize()

public val VTIME: Usize = 5u.toUsize()

public val VMIN: Usize = 6u.toUsize()

public val VSWTC: Usize = 7u.toUsize()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VEOL: Usize = 11u.toUsize()

public val VREPRINT: Usize = 12u.toUsize()

public val VDISCARD: Usize = 13u.toUsize()

public val VWERASE: Usize = 14u.toUsize()

public val VEOL2: Usize = 16u.toUsize()

public val IEXTEN: TcflagT = 0x00008000u.toCUint()

public val TOSTOP: TcflagT = 0x00000100u.toCUint()

public val FLUSHO: TcflagT = 0x00001000u.toCUint()

public val EXTPROC: TcflagT = 0x00010000u.toCUint()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val SIGSTKSZ: SizeT = 16384u.toUsize()

public val MINSIGSTKSZ: SizeT = 4096u.toUsize()

public val CBAUD: TcflagT = 4111u.toCUint()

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

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val CBAUDEX: TcflagT = 4096u.toCUint()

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

public val EXTA: SpeedT = B19200

public val EXTB: SpeedT = B38400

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

public val TAB1: TcflagT = 0x00000800u.toCUint()

public val TAB2: TcflagT = 0x00001000u.toCUint()

public val TAB3: TcflagT = 0x00001800u.toCUint()

public val CR1: TcflagT = 0x00000200u.toCUint()

public val CR2: TcflagT = 0x00000400u.toCUint()

public val CR3: TcflagT = 0x00000600u.toCUint()

public val FF1: TcflagT = 0x00008000u.toCUint()

public val BS1: TcflagT = 0x00002000u.toCUint()

public val OLCUC: TcflagT = 2u.toCUint()

public val NLDLY: TcflagT = 256u.toCUint()

public val CRDLY: TcflagT = 1536u.toCUint()

public val TABDLY: TcflagT = 6144u.toCUint()

public val BSDLY: TcflagT = 8192u.toCUint()

public val FFDLY: TcflagT = 32768u.toCUint()

public val VTDLY: TcflagT = 16384u.toCUint()

public val XTABS: TcflagT = 6144u.toCUint()

public val VT1: TcflagT = 0x00004000u.toCUint()

public val ONLCR: TcflagT = 0x4u.toCUint()

public val IXON: TcflagT = 0x00000400u.toCUint()

public val IXOFF: TcflagT = 0x00001000u.toCUint()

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

public val NCCS: Usize = 32u.toUsize()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

public val EFD_CLOEXEC: CInt = 0x80000.toCInt()

public val EFD_NONBLOCK: CInt = 0x800.toCInt()
