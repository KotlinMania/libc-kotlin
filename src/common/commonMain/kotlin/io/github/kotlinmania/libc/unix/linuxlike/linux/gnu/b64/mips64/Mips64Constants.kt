package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.mips64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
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

public val SYS_READ: CLong = 5000.toCLong() + 0.toCLong()

public val SYS_WRITE: CLong = 5000.toCLong() + 1.toCLong()

public val SYS_OPEN: CLong = 5000.toCLong() + 2.toCLong()

public val SYS_CLOSE: CLong = 5000.toCLong() + 3.toCLong()

public val SYS_STAT: CLong = 5000.toCLong() + 4.toCLong()

public val SYS_FSTAT: CLong = 5000.toCLong() + 5.toCLong()

public val SYS_LSTAT: CLong = 5000.toCLong() + 6.toCLong()

public val SYS_POLL: CLong = 5000.toCLong() + 7.toCLong()

public val SYS_LSEEK: CLong = 5000.toCLong() + 8.toCLong()

public val SYS_MMAP: CLong = 5000.toCLong() + 9.toCLong()

public val SYS_MPROTECT: CLong = 5000.toCLong() + 10.toCLong()

public val SYS_MUNMAP: CLong = 5000.toCLong() + 11.toCLong()

public val SYS_BRK: CLong = 5000.toCLong() + 12.toCLong()

public val SYS_RT_SIGACTION: CLong = 5000.toCLong() + 13.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 5000.toCLong() + 14.toCLong()

public val SYS_IOCTL: CLong = 5000.toCLong() + 15.toCLong()

public val SYS_PREAD64: CLong = 5000.toCLong() + 16.toCLong()

public val SYS_PWRITE64: CLong = 5000.toCLong() + 17.toCLong()

public val SYS_READV: CLong = 5000.toCLong() + 18.toCLong()

public val SYS_WRITEV: CLong = 5000.toCLong() + 19.toCLong()

public val SYS_ACCESS: CLong = 5000.toCLong() + 20.toCLong()

public val SYS_PIPE: CLong = 5000.toCLong() + 21.toCLong()

public val SYS_NEWSELECT: CLong = 5000.toCLong() + 22.toCLong()

public val SYS_SCHED_YIELD: CLong = 5000.toCLong() + 23.toCLong()

public val SYS_MREMAP: CLong = 5000.toCLong() + 24.toCLong()

public val SYS_MSYNC: CLong = 5000.toCLong() + 25.toCLong()

public val SYS_MINCORE: CLong = 5000.toCLong() + 26.toCLong()

public val SYS_MADVISE: CLong = 5000.toCLong() + 27.toCLong()

public val SYS_SHMGET: CLong = 5000.toCLong() + 28.toCLong()

public val SYS_SHMAT: CLong = 5000.toCLong() + 29.toCLong()

public val SYS_SHMCTL: CLong = 5000.toCLong() + 30.toCLong()

public val SYS_DUP: CLong = 5000.toCLong() + 31.toCLong()

public val SYS_DUP2: CLong = 5000.toCLong() + 32.toCLong()

public val SYS_PAUSE: CLong = 5000.toCLong() + 33.toCLong()

public val SYS_NANOSLEEP: CLong = 5000.toCLong() + 34.toCLong()

public val SYS_GETITIMER: CLong = 5000.toCLong() + 35.toCLong()

public val SYS_SETITIMER: CLong = 5000.toCLong() + 36.toCLong()

public val SYS_ALARM: CLong = 5000.toCLong() + 37.toCLong()

public val SYS_GETPID: CLong = 5000.toCLong() + 38.toCLong()

public val SYS_SENDFILE: CLong = 5000.toCLong() + 39.toCLong()

public val SYS_SOCKET: CLong = 5000.toCLong() + 40.toCLong()

public val SYS_CONNECT: CLong = 5000.toCLong() + 41.toCLong()

public val SYS_ACCEPT: CLong = 5000.toCLong() + 42.toCLong()

public val SYS_SENDTO: CLong = 5000.toCLong() + 43.toCLong()

public val SYS_RECVFROM: CLong = 5000.toCLong() + 44.toCLong()

public val SYS_SENDMSG: CLong = 5000.toCLong() + 45.toCLong()

public val SYS_RECVMSG: CLong = 5000.toCLong() + 46.toCLong()

public val SYS_SHUTDOWN: CLong = 5000.toCLong() + 47.toCLong()

public val SYS_BIND: CLong = 5000.toCLong() + 48.toCLong()

public val SYS_LISTEN: CLong = 5000.toCLong() + 49.toCLong()

public val SYS_GETSOCKNAME: CLong = 5000.toCLong() + 50.toCLong()

public val SYS_GETPEERNAME: CLong = 5000.toCLong() + 51.toCLong()

public val SYS_SOCKETPAIR: CLong = 5000.toCLong() + 52.toCLong()

public val SYS_SETSOCKOPT: CLong = 5000.toCLong() + 53.toCLong()

public val SYS_GETSOCKOPT: CLong = 5000.toCLong() + 54.toCLong()

public val SYS_CLONE: CLong = 5000.toCLong() + 55.toCLong()

public val SYS_FORK: CLong = 5000.toCLong() + 56.toCLong()

public val SYS_EXECVE: CLong = 5000.toCLong() + 57.toCLong()

public val SYS_EXIT: CLong = 5000.toCLong() + 58.toCLong()

public val SYS_WAIT4: CLong = 5000.toCLong() + 59.toCLong()

public val SYS_KILL: CLong = 5000.toCLong() + 60.toCLong()

public val SYS_UNAME: CLong = 5000.toCLong() + 61.toCLong()

public val SYS_SEMGET: CLong = 5000.toCLong() + 62.toCLong()

public val SYS_SEMOP: CLong = 5000.toCLong() + 63.toCLong()

public val SYS_SEMCTL: CLong = 5000.toCLong() + 64.toCLong()

public val SYS_SHMDT: CLong = 5000.toCLong() + 65.toCLong()

public val SYS_MSGGET: CLong = 5000.toCLong() + 66.toCLong()

public val SYS_MSGSND: CLong = 5000.toCLong() + 67.toCLong()

public val SYS_MSGRCV: CLong = 5000.toCLong() + 68.toCLong()

public val SYS_MSGCTL: CLong = 5000.toCLong() + 69.toCLong()

public val SYS_FCNTL: CLong = 5000.toCLong() + 70.toCLong()

public val SYS_FLOCK: CLong = 5000.toCLong() + 71.toCLong()

public val SYS_FSYNC: CLong = 5000.toCLong() + 72.toCLong()

public val SYS_FDATASYNC: CLong = 5000.toCLong() + 73.toCLong()

public val SYS_TRUNCATE: CLong = 5000.toCLong() + 74.toCLong()

public val SYS_FTRUNCATE: CLong = 5000.toCLong() + 75.toCLong()

public val SYS_GETDENTS: CLong = 5000.toCLong() + 76.toCLong()

public val SYS_GETCWD: CLong = 5000.toCLong() + 77.toCLong()

public val SYS_CHDIR: CLong = 5000.toCLong() + 78.toCLong()

public val SYS_FCHDIR: CLong = 5000.toCLong() + 79.toCLong()

public val SYS_RENAME: CLong = 5000.toCLong() + 80.toCLong()

public val SYS_MKDIR: CLong = 5000.toCLong() + 81.toCLong()

public val SYS_RMDIR: CLong = 5000.toCLong() + 82.toCLong()

public val SYS_CREAT: CLong = 5000.toCLong() + 83.toCLong()

public val SYS_LINK: CLong = 5000.toCLong() + 84.toCLong()

public val SYS_UNLINK: CLong = 5000.toCLong() + 85.toCLong()

public val SYS_SYMLINK: CLong = 5000.toCLong() + 86.toCLong()

public val SYS_READLINK: CLong = 5000.toCLong() + 87.toCLong()

public val SYS_CHMOD: CLong = 5000.toCLong() + 88.toCLong()

public val SYS_FCHMOD: CLong = 5000.toCLong() + 89.toCLong()

public val SYS_CHOWN: CLong = 5000.toCLong() + 90.toCLong()

public val SYS_FCHOWN: CLong = 5000.toCLong() + 91.toCLong()

public val SYS_LCHOWN: CLong = 5000.toCLong() + 92.toCLong()

public val SYS_UMASK: CLong = 5000.toCLong() + 93.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 5000.toCLong() + 94.toCLong()

public val SYS_GETRLIMIT: CLong = 5000.toCLong() + 95.toCLong()

public val SYS_GETRUSAGE: CLong = 5000.toCLong() + 96.toCLong()

public val SYS_SYSINFO: CLong = 5000.toCLong() + 97.toCLong()

public val SYS_TIMES: CLong = 5000.toCLong() + 98.toCLong()

public val SYS_PTRACE: CLong = 5000.toCLong() + 99.toCLong()

public val SYS_GETUID: CLong = 5000.toCLong() + 100.toCLong()

public val SYS_SYSLOG: CLong = 5000.toCLong() + 101.toCLong()

public val SYS_GETGID: CLong = 5000.toCLong() + 102.toCLong()

public val SYS_SETUID: CLong = 5000.toCLong() + 103.toCLong()

public val SYS_SETGID: CLong = 5000.toCLong() + 104.toCLong()

public val SYS_GETEUID: CLong = 5000.toCLong() + 105.toCLong()

public val SYS_GETEGID: CLong = 5000.toCLong() + 106.toCLong()

public val SYS_SETPGID: CLong = 5000.toCLong() + 107.toCLong()

public val SYS_GETPPID: CLong = 5000.toCLong() + 108.toCLong()

public val SYS_GETPGRP: CLong = 5000.toCLong() + 109.toCLong()

public val SYS_SETSID: CLong = 5000.toCLong() + 110.toCLong()

public val SYS_SETREUID: CLong = 5000.toCLong() + 111.toCLong()

public val SYS_SETREGID: CLong = 5000.toCLong() + 112.toCLong()

public val SYS_GETGROUPS: CLong = 5000.toCLong() + 113.toCLong()

public val SYS_SETGROUPS: CLong = 5000.toCLong() + 114.toCLong()

public val SYS_SETRESUID: CLong = 5000.toCLong() + 115.toCLong()

public val SYS_GETRESUID: CLong = 5000.toCLong() + 116.toCLong()

public val SYS_SETRESGID: CLong = 5000.toCLong() + 117.toCLong()

public val SYS_GETRESGID: CLong = 5000.toCLong() + 118.toCLong()

public val SYS_GETPGID: CLong = 5000.toCLong() + 119.toCLong()

public val SYS_SETFSUID: CLong = 5000.toCLong() + 120.toCLong()

public val SYS_SETFSGID: CLong = 5000.toCLong() + 121.toCLong()

public val SYS_GETSID: CLong = 5000.toCLong() + 122.toCLong()

public val SYS_CAPGET: CLong = 5000.toCLong() + 123.toCLong()

public val SYS_CAPSET: CLong = 5000.toCLong() + 124.toCLong()

public val SYS_RT_SIGPENDING: CLong = 5000.toCLong() + 125.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 5000.toCLong() + 126.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 5000.toCLong() + 127.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 5000.toCLong() + 128.toCLong()

public val SYS_SIGALTSTACK: CLong = 5000.toCLong() + 129.toCLong()

public val SYS_UTIME: CLong = 5000.toCLong() + 130.toCLong()

public val SYS_MKNOD: CLong = 5000.toCLong() + 131.toCLong()

public val SYS_PERSONALITY: CLong = 5000.toCLong() + 132.toCLong()

public val SYS_USTAT: CLong = 5000.toCLong() + 133.toCLong()

public val SYS_STATFS: CLong = 5000.toCLong() + 134.toCLong()

public val SYS_FSTATFS: CLong = 5000.toCLong() + 135.toCLong()

public val SYS_SYSFS: CLong = 5000.toCLong() + 136.toCLong()

public val SYS_GETPRIORITY: CLong = 5000.toCLong() + 137.toCLong()

public val SYS_SETPRIORITY: CLong = 5000.toCLong() + 138.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 5000.toCLong() + 139.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 5000.toCLong() + 140.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 5000.toCLong() + 141.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 5000.toCLong() + 142.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 5000.toCLong() + 143.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 5000.toCLong() + 144.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 5000.toCLong() + 145.toCLong()

public val SYS_MLOCK: CLong = 5000.toCLong() + 146.toCLong()

public val SYS_MUNLOCK: CLong = 5000.toCLong() + 147.toCLong()

public val SYS_MLOCKALL: CLong = 5000.toCLong() + 148.toCLong()

public val SYS_MUNLOCKALL: CLong = 5000.toCLong() + 149.toCLong()

public val SYS_VHANGUP: CLong = 5000.toCLong() + 150.toCLong()

public val SYS_PIVOT_ROOT: CLong = 5000.toCLong() + 151.toCLong()

public val SYS_SYSCTL: CLong = 5000.toCLong() + 152.toCLong()

public val SYS_PRCTL: CLong = 5000.toCLong() + 153.toCLong()

public val SYS_ADJTIMEX: CLong = 5000.toCLong() + 154.toCLong()

public val SYS_SETRLIMIT: CLong = 5000.toCLong() + 155.toCLong()

public val SYS_CHROOT: CLong = 5000.toCLong() + 156.toCLong()

public val SYS_SYNC: CLong = 5000.toCLong() + 157.toCLong()

public val SYS_ACCT: CLong = 5000.toCLong() + 158.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 5000.toCLong() + 159.toCLong()

public val SYS_MOUNT: CLong = 5000.toCLong() + 160.toCLong()

public val SYS_UMOUNT2: CLong = 5000.toCLong() + 161.toCLong()

public val SYS_SWAPON: CLong = 5000.toCLong() + 162.toCLong()

public val SYS_SWAPOFF: CLong = 5000.toCLong() + 163.toCLong()

public val SYS_REBOOT: CLong = 5000.toCLong() + 164.toCLong()

public val SYS_SETHOSTNAME: CLong = 5000.toCLong() + 165.toCLong()

public val SYS_SETDOMAINNAME: CLong = 5000.toCLong() + 166.toCLong()

public val SYS_CREATE_MODULE: CLong = 5000.toCLong() + 167.toCLong()

public val SYS_INIT_MODULE: CLong = 5000.toCLong() + 168.toCLong()

public val SYS_DELETE_MODULE: CLong = 5000.toCLong() + 169.toCLong()

public val SYS_GET_KERNEL_SYMS: CLong = 5000.toCLong() + 170.toCLong()

public val SYS_QUERY_MODULE: CLong = 5000.toCLong() + 171.toCLong()

public val SYS_QUOTACTL: CLong = 5000.toCLong() + 172.toCLong()

public val SYS_NFSSERVCTL: CLong = 5000.toCLong() + 173.toCLong()

public val SYS_GETPMSG: CLong = 5000.toCLong() + 174.toCLong()

public val SYS_PUTPMSG: CLong = 5000.toCLong() + 175.toCLong()

public val SYS_AFS_SYSCALL: CLong = 5000.toCLong() + 176.toCLong()

public val SYS_GETTID: CLong = 5000.toCLong() + 178.toCLong()

public val SYS_READAHEAD: CLong = 5000.toCLong() + 179.toCLong()

public val SYS_SETXATTR: CLong = 5000.toCLong() + 180.toCLong()

public val SYS_LSETXATTR: CLong = 5000.toCLong() + 181.toCLong()

public val SYS_FSETXATTR: CLong = 5000.toCLong() + 182.toCLong()

public val SYS_GETXATTR: CLong = 5000.toCLong() + 183.toCLong()

public val SYS_LGETXATTR: CLong = 5000.toCLong() + 184.toCLong()

public val SYS_FGETXATTR: CLong = 5000.toCLong() + 185.toCLong()

public val SYS_LISTXATTR: CLong = 5000.toCLong() + 186.toCLong()

public val SYS_LLISTXATTR: CLong = 5000.toCLong() + 187.toCLong()

public val SYS_FLISTXATTR: CLong = 5000.toCLong() + 188.toCLong()

public val SYS_REMOVEXATTR: CLong = 5000.toCLong() + 189.toCLong()

public val SYS_LREMOVEXATTR: CLong = 5000.toCLong() + 190.toCLong()

public val SYS_FREMOVEXATTR: CLong = 5000.toCLong() + 191.toCLong()

public val SYS_TKILL: CLong = 5000.toCLong() + 192.toCLong()

public val SYS_FUTEX: CLong = 5000.toCLong() + 194.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 5000.toCLong() + 195.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 5000.toCLong() + 196.toCLong()

public val SYS_CACHEFLUSH: CLong = 5000.toCLong() + 197.toCLong()

public val SYS_CACHECTL: CLong = 5000.toCLong() + 198.toCLong()

public val SYS_SYSMIPS: CLong = 5000.toCLong() + 199.toCLong()

public val SYS_IO_SETUP: CLong = 5000.toCLong() + 200.toCLong()

public val SYS_IO_DESTROY: CLong = 5000.toCLong() + 201.toCLong()

public val SYS_IO_GETEVENTS: CLong = 5000.toCLong() + 202.toCLong()

public val SYS_IO_SUBMIT: CLong = 5000.toCLong() + 203.toCLong()

public val SYS_IO_CANCEL: CLong = 5000.toCLong() + 204.toCLong()

public val SYS_EXIT_GROUP: CLong = 5000.toCLong() + 205.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 5000.toCLong() + 206.toCLong()

public val SYS_EPOLL_CREATE: CLong = 5000.toCLong() + 207.toCLong()

public val SYS_EPOLL_CTL: CLong = 5000.toCLong() + 208.toCLong()

public val SYS_EPOLL_WAIT: CLong = 5000.toCLong() + 209.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 5000.toCLong() + 210.toCLong()

public val SYS_RT_SIGRETURN: CLong = 5000.toCLong() + 211.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 5000.toCLong() + 212.toCLong()

public val SYS_RESTART_SYSCALL: CLong = 5000.toCLong() + 213.toCLong()

public val SYS_SEMTIMEDOP: CLong = 5000.toCLong() + 214.toCLong()

public val SYS_FADVISE64: CLong = 5000.toCLong() + 215.toCLong()

public val SYS_TIMER_CREATE: CLong = 5000.toCLong() + 216.toCLong()

public val SYS_TIMER_SETTIME: CLong = 5000.toCLong() + 217.toCLong()

public val SYS_TIMER_GETTIME: CLong = 5000.toCLong() + 218.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 5000.toCLong() + 219.toCLong()

public val SYS_TIMER_DELETE: CLong = 5000.toCLong() + 220.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 5000.toCLong() + 221.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 5000.toCLong() + 222.toCLong()

public val SYS_CLOCK_GETRES: CLong = 5000.toCLong() + 223.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 5000.toCLong() + 224.toCLong()

public val SYS_TGKILL: CLong = 5000.toCLong() + 225.toCLong()

public val SYS_UTIMES: CLong = 5000.toCLong() + 226.toCLong()

public val SYS_MBIND: CLong = 5000.toCLong() + 227.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 5000.toCLong() + 228.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 5000.toCLong() + 229.toCLong()

public val SYS_MQ_OPEN: CLong = 5000.toCLong() + 230.toCLong()

public val SYS_MQ_UNLINK: CLong = 5000.toCLong() + 231.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 5000.toCLong() + 232.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 5000.toCLong() + 233.toCLong()

public val SYS_MQ_NOTIFY: CLong = 5000.toCLong() + 234.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 5000.toCLong() + 235.toCLong()

public val SYS_VSERVER: CLong = 5000.toCLong() + 236.toCLong()

public val SYS_WAITID: CLong = 5000.toCLong() + 237.toCLong()

// pub const SysSysSetaltroot: cLong = 5000 + 238;
public val SYS_ADD_KEY: CLong = 5000.toCLong() + 239.toCLong()

public val SYS_REQUEST_KEY: CLong = 5000.toCLong() + 240.toCLong()

public val SYS_KEYCTL: CLong = 5000.toCLong() + 241.toCLong()

public val SYS_SET_THREAD_AREA: CLong = 5000.toCLong() + 242.toCLong()

public val SYS_INOTIFY_INIT: CLong = 5000.toCLong() + 243.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 5000.toCLong() + 244.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 5000.toCLong() + 245.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 5000.toCLong() + 246.toCLong()

public val SYS_OPENAT: CLong = 5000.toCLong() + 247.toCLong()

public val SYS_MKDIRAT: CLong = 5000.toCLong() + 248.toCLong()

public val SYS_MKNODAT: CLong = 5000.toCLong() + 249.toCLong()

public val SYS_FCHOWNAT: CLong = 5000.toCLong() + 250.toCLong()

public val SYS_FUTIMESAT: CLong = 5000.toCLong() + 251.toCLong()

public val SYS_NEWFSTATAT: CLong = 5000.toCLong() + 252.toCLong()

public val SYS_UNLINKAT: CLong = 5000.toCLong() + 253.toCLong()

public val SYS_RENAMEAT: CLong = 5000.toCLong() + 254.toCLong()

public val SYS_LINKAT: CLong = 5000.toCLong() + 255.toCLong()

public val SYS_SYMLINKAT: CLong = 5000.toCLong() + 256.toCLong()

public val SYS_READLINKAT: CLong = 5000.toCLong() + 257.toCLong()

public val SYS_FCHMODAT: CLong = 5000.toCLong() + 258.toCLong()

public val SYS_FACCESSAT: CLong = 5000.toCLong() + 259.toCLong()

public val SYS_PSELECT6: CLong = 5000.toCLong() + 260.toCLong()

public val SYS_PPOLL: CLong = 5000.toCLong() + 261.toCLong()

public val SYS_UNSHARE: CLong = 5000.toCLong() + 262.toCLong()

public val SYS_SPLICE: CLong = 5000.toCLong() + 263.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 5000.toCLong() + 264.toCLong()

public val SYS_TEE: CLong = 5000.toCLong() + 265.toCLong()

public val SYS_VMSPLICE: CLong = 5000.toCLong() + 266.toCLong()

public val SYS_MOVE_PAGES: CLong = 5000.toCLong() + 267.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 5000.toCLong() + 268.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 5000.toCLong() + 269.toCLong()

public val SYS_KEXEC_LOAD: CLong = 5000.toCLong() + 270.toCLong()

public val SYS_GETCPU: CLong = 5000.toCLong() + 271.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 5000.toCLong() + 272.toCLong()

public val SYS_IOPRIO_SET: CLong = 5000.toCLong() + 273.toCLong()

public val SYS_IOPRIO_GET: CLong = 5000.toCLong() + 274.toCLong()

public val SYS_UTIMENSAT: CLong = 5000.toCLong() + 275.toCLong()

public val SYS_SIGNALFD: CLong = 5000.toCLong() + 276.toCLong()

public val SYS_TIMERFD: CLong = 5000.toCLong() + 277.toCLong()

public val SYS_EVENTFD: CLong = 5000.toCLong() + 278.toCLong()

public val SYS_FALLOCATE: CLong = 5000.toCLong() + 279.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 5000.toCLong() + 280.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 5000.toCLong() + 281.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 5000.toCLong() + 282.toCLong()

public val SYS_SIGNALFD4: CLong = 5000.toCLong() + 283.toCLong()

public val SYS_EVENTFD2: CLong = 5000.toCLong() + 284.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 5000.toCLong() + 285.toCLong()

public val SYS_DUP3: CLong = 5000.toCLong() + 286.toCLong()

public val SYS_PIPE2: CLong = 5000.toCLong() + 287.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 5000.toCLong() + 288.toCLong()

public val SYS_PREADV: CLong = 5000.toCLong() + 289.toCLong()

public val SYS_PWRITEV: CLong = 5000.toCLong() + 290.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 5000.toCLong() + 291.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 5000.toCLong() + 292.toCLong()

public val SYS_ACCEPT4: CLong = 5000.toCLong() + 293.toCLong()

public val SYS_RECVMMSG: CLong = 5000.toCLong() + 294.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 5000.toCLong() + 295.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 5000.toCLong() + 296.toCLong()

public val SYS_PRLIMIT64: CLong = 5000.toCLong() + 297.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 5000.toCLong() + 298.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 5000.toCLong() + 299.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 5000.toCLong() + 300.toCLong()

public val SYS_SYNCFS: CLong = 5000.toCLong() + 301.toCLong()

public val SYS_SENDMMSG: CLong = 5000.toCLong() + 302.toCLong()

public val SYS_SETNS: CLong = 5000.toCLong() + 303.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 5000.toCLong() + 304.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 5000.toCLong() + 305.toCLong()

public val SYS_KCMP: CLong = 5000.toCLong() + 306.toCLong()

public val SYS_FINIT_MODULE: CLong = 5000.toCLong() + 307.toCLong()

public val SYS_GETDENTS64: CLong = 5000.toCLong() + 308.toCLong()

public val SYS_SCHED_SETATTR: CLong = 5000.toCLong() + 309.toCLong()

public val SYS_SCHED_GETATTR: CLong = 5000.toCLong() + 310.toCLong()

public val SYS_RENAMEAT2: CLong = 5000.toCLong() + 311.toCLong()

public val SYS_SECCOMP: CLong = 5000.toCLong() + 312.toCLong()

public val SYS_GETRANDOM: CLong = 5000.toCLong() + 313.toCLong()

public val SYS_MEMFD_CREATE: CLong = 5000.toCLong() + 314.toCLong()

public val SYS_BPF: CLong = 5000.toCLong() + 315.toCLong()

public val SYS_EXECVEAT: CLong = 5000.toCLong() + 316.toCLong()

public val SYS_USERFAULTFD: CLong = 5000.toCLong() + 317.toCLong()

public val SYS_MEMBARRIER: CLong = 5000.toCLong() + 318.toCLong()

public val SYS_MLOCK2: CLong = 5000.toCLong() + 319.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 5000.toCLong() + 320.toCLong()

public val SYS_PREADV2: CLong = 5000.toCLong() + 321.toCLong()

public val SYS_PWRITEV2: CLong = 5000.toCLong() + 322.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 5000.toCLong() + 323.toCLong()

public val SYS_PKEY_ALLOC: CLong = 5000.toCLong() + 324.toCLong()

public val SYS_PKEY_FREE: CLong = 5000.toCLong() + 325.toCLong()

public val SYS_STATX: CLong = 5000.toCLong() + 326.toCLong()

public val SYS_RSEQ: CLong = 5000.toCLong() + 327.toCLong()

public val SYS_PIDFD_SEND_SIGNAL: CLong = 5000.toCLong() + 424.toCLong()

public val SYS_IO_URING_SETUP: CLong = 5000.toCLong() + 425.toCLong()

public val SYS_IO_URING_ENTER: CLong = 5000.toCLong() + 426.toCLong()

public val SYS_IO_URING_REGISTER: CLong = 5000.toCLong() + 427.toCLong()

public val SYS_OPEN_TREE: CLong = 5000.toCLong() + 428.toCLong()

public val SYS_MOVE_MOUNT: CLong = 5000.toCLong() + 429.toCLong()

public val SYS_FSOPEN: CLong = 5000.toCLong() + 430.toCLong()

public val SYS_FSCONFIG: CLong = 5000.toCLong() + 431.toCLong()

public val SYS_FSMOUNT: CLong = 5000.toCLong() + 432.toCLong()

public val SYS_FSPICK: CLong = 5000.toCLong() + 433.toCLong()

public val SYS_PIDFD_OPEN: CLong = 5000.toCLong() + 434.toCLong()

public val SYS_CLONE3: CLong = 5000.toCLong() + 435.toCLong()

public val SYS_CLOSE_RANGE: CLong = 5000.toCLong() + 436.toCLong()

public val SYS_OPENAT2: CLong = 5000.toCLong() + 437.toCLong()

public val SYS_PIDFD_GETFD: CLong = 5000.toCLong() + 438.toCLong()

public val SYS_FACCESSAT2: CLong = 5000.toCLong() + 439.toCLong()

public val SYS_PROCESS_MADVISE: CLong = 5000.toCLong() + 440.toCLong()

public val SYS_EPOLL_PWAIT2: CLong = 5000.toCLong() + 441.toCLong()

public val SYS_MOUNT_SETATTR: CLong = 5000.toCLong() + 442.toCLong()

public val SYS_QUOTACTL_FD: CLong = 5000.toCLong() + 443.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = 5000.toCLong() + 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = 5000.toCLong() + 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = 5000.toCLong() + 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = 5000.toCLong() + 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = 5000.toCLong() + 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 5000.toCLong() + 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 5000.toCLong() + 450.toCLong()

public val SFD_CLOEXEC: CInt = 0x080000.toCInt()

public val NCCS: Usize = 32u.toUsize()

public val O_TRUNC: CInt = 512.toCInt()

public val O_NOATIME: CInt = 262144.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

public val O_PATH: CInt = 2097152.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_TMPFILE: CInt = 4194304.toCInt() or O_DIRECTORY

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

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

public val EFD_CLOEXEC: CInt = 0x80000.toCInt()

public val O_DIRECT: CInt = 0x8000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_APPEND: CInt = 8.toCInt()

public val O_CREAT: CInt = 256.toCInt()

public val O_EXCL: CInt = 1024.toCInt()

public val O_NOCTTY: CInt = 2048.toCInt()

public val O_NONBLOCK: CInt = 128.toCInt()

public val O_SYNC: CInt = 0x4010.toCInt()

public val O_RSYNC: CInt = 0x4010.toCInt()

public val O_DSYNC: CInt = 0x10.toCInt()

public val O_FSYNC: CInt = 0x4010.toCInt()

public val O_ASYNC: CInt = 0x1000.toCInt()

public val O_NDELAY: CInt = 0x80.toCInt()

public val EDEADLK: CInt = 45.toCInt()

public val ENAMETOOLONG: CInt = 78.toCInt()

public val ENOLCK: CInt = 46.toCInt()

public val ENOSYS: CInt = 89.toCInt()

public val ENOTEMPTY: CInt = 93.toCInt()

public val ELOOP: CInt = 90.toCInt()

public val ENOMSG: CInt = 35.toCInt()

public val EIDRM: CInt = 36.toCInt()

public val ECHRNG: CInt = 37.toCInt()

public val EL2NSYNC: CInt = 38.toCInt()

public val EL3HLT: CInt = 39.toCInt()

public val EL3RST: CInt = 40.toCInt()

public val ELNRNG: CInt = 41.toCInt()

public val EUNATCH: CInt = 42.toCInt()

public val ENOCSI: CInt = 43.toCInt()

public val EL2HLT: CInt = 44.toCInt()

public val EBADE: CInt = 50.toCInt()

public val EBADR: CInt = 51.toCInt()

public val EXFULL: CInt = 52.toCInt()

public val ENOANO: CInt = 53.toCInt()

public val EBADRQC: CInt = 54.toCInt()

public val EBADSLT: CInt = 55.toCInt()

public val EDEADLOCK: CInt = 56.toCInt()

public val EMULTIHOP: CInt = 74.toCInt()

public val EOVERFLOW: CInt = 79.toCInt()

public val ENOTUNIQ: CInt = 80.toCInt()

public val EBADFD: CInt = 81.toCInt()

public val EBADMSG: CInt = 77.toCInt()

public val EREMCHG: CInt = 82.toCInt()

public val ELIBACC: CInt = 83.toCInt()

public val ELIBBAD: CInt = 84.toCInt()

public val ELIBSCN: CInt = 85.toCInt()

public val ELIBMAX: CInt = 86.toCInt()

public val ELIBEXEC: CInt = 87.toCInt()

public val EILSEQ: CInt = 88.toCInt()

public val ERESTART: CInt = 91.toCInt()

public val ESTRPIPE: CInt = 92.toCInt()

public val EUSERS: CInt = 94.toCInt()

public val ENOTSOCK: CInt = 95.toCInt()

public val EDESTADDRREQ: CInt = 96.toCInt()

public val EMSGSIZE: CInt = 97.toCInt()

public val EPROTOTYPE: CInt = 98.toCInt()

public val ENOPROTOOPT: CInt = 99.toCInt()

public val EPROTONOSUPPORT: CInt = 120.toCInt()

public val ESOCKTNOSUPPORT: CInt = 121.toCInt()

public val EOPNOTSUPP: CInt = 122.toCInt()

public val EPFNOSUPPORT: CInt = 123.toCInt()

public val EAFNOSUPPORT: CInt = 124.toCInt()

public val EADDRINUSE: CInt = 125.toCInt()

public val EADDRNOTAVAIL: CInt = 126.toCInt()

public val ENETDOWN: CInt = 127.toCInt()

public val ENETUNREACH: CInt = 128.toCInt()

public val ENETRESET: CInt = 129.toCInt()

public val ECONNABORTED: CInt = 130.toCInt()

public val ECONNRESET: CInt = 131.toCInt()

public val ENOBUFS: CInt = 132.toCInt()

public val EISCONN: CInt = 133.toCInt()

public val ENOTCONN: CInt = 134.toCInt()

public val ESHUTDOWN: CInt = 143.toCInt()

public val ETOOMANYREFS: CInt = 144.toCInt()

public val ETIMEDOUT: CInt = 145.toCInt()

public val ECONNREFUSED: CInt = 146.toCInt()

public val EHOSTDOWN: CInt = 147.toCInt()

public val EHOSTUNREACH: CInt = 148.toCInt()

public val EALREADY: CInt = 149.toCInt()

public val EINPROGRESS: CInt = 150.toCInt()

public val ESTALE: CInt = 151.toCInt()

public val EUCLEAN: CInt = 135.toCInt()

public val ENOTNAM: CInt = 137.toCInt()

public val ENAVAIL: CInt = 138.toCInt()

public val EISNAM: CInt = 139.toCInt()

public val EREMOTEIO: CInt = 140.toCInt()

public val EDQUOT: CInt = 1133.toCInt()

public val ENOMEDIUM: CInt = 159.toCInt()

public val EMEDIUMTYPE: CInt = 160.toCInt()

public val ECANCELED: CInt = 158.toCInt()

public val ENOKEY: CInt = 161.toCInt()

public val EKEYEXPIRED: CInt = 162.toCInt()

public val EKEYREVOKED: CInt = 163.toCInt()

public val EKEYREJECTED: CInt = 164.toCInt()

public val EOWNERDEAD: CInt = 165.toCInt()

public val ENOTRECOVERABLE: CInt = 166.toCInt()

public val ERFKILL: CInt = 167.toCInt()

public val MAP_NORESERVE: CInt = 0x400.toCInt()

public val MAP_ANON: CInt = 0x800.toCInt()

public val MAP_ANONYMOUS: CInt = 0x800.toCInt()

public val MAP_GROWSDOWN: CInt = 0x1000.toCInt()

public val MAP_DENYWRITE: CInt = 0x2000.toCInt()

public val MAP_EXECUTABLE: CInt = 0x4000.toCInt()

public val MAP_LOCKED: CInt = 0x8000.toCInt()

public val MAP_POPULATE: CInt = 0x10000.toCInt()

public val MAP_NONBLOCK: CInt = 0x20000.toCInt()

public val MAP_STACK: CInt = 0x40000.toCInt()

public val MAP_HUGETLB: CInt = 0x080000.toCInt()

public val SOCK_STREAM: CInt = 2.toCInt()

public val SOCK_DGRAM: CInt = 1.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000008.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00010000.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGCHLD: CInt = 18.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGTTIN: CInt = 26.toCInt()

public val SIGTTOU: CInt = 27.toCInt()

public val SIGXCPU: CInt = 30.toCInt()

public val SIGXFSZ: CInt = 31.toCInt()

public val SIGVTALRM: CInt = 28.toCInt()

public val SIGPROF: CInt = 29.toCInt()

public val SIGWINCH: CInt = 20.toCInt()

public val SIGUSR1: CInt = 16.toCInt()

public val SIGUSR2: CInt = 17.toCInt()

public val SIGCONT: CInt = 25.toCInt()

public val SIGSTOP: CInt = 23.toCInt()

public val SIGTSTP: CInt = 24.toCInt()

public val SIGURG: CInt = 21.toCInt()

public val SIGIO: CInt = 22.toCInt()

public val SIGSYS: CInt = 12.toCInt()

public val SIGPOLL: CInt = 22.toCInt()

public val SIGPWR: CInt = 19.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

public val SIG_BLOCK: CInt = 0x1.toCInt()

public val SIG_UNBLOCK: CInt = 0x2.toCInt()

public val POLLWRNORM: CShort = 0x004.toCShort()

public val POLLWRBAND: CShort = 0x100.toCShort()

public val VEOF: Usize = 16u.toUsize()

public val VEOL: Usize = 17u.toUsize()

public val VEOL2: Usize = 6u.toUsize()

public val VMIN: Usize = 4u.toUsize()

public val IEXTEN: TcflagT = 0x00000100u.toCUint()

public val TOSTOP: TcflagT = 0x00008000u.toCUint()

public val FLUSHO: TcflagT = 0x00002000u.toCUint()

public val EXTPROC: TcflagT = 65536u.toCUint()

public val TCSANOW: CInt = 0x540e.toCInt()

public val TCSADRAIN: CInt = 0x540f.toCInt()

public val TCSAFLUSH: CInt = 0x5410.toCInt()

public val PTRACE_GETFPREGS: CUint = 14u.toCUint()

public val PTRACE_SETFPREGS: CUint = 15u.toCUint()

public val PTRACE_DETACH: CUint = 17u.toCUint()

public val PTRACE_GETFPXREGS: CUint = 18u.toCUint()

public val PTRACE_SETFPXREGS: CUint = 19u.toCUint()

public val PTRACE_GETREGS: CUint = 12u.toCUint()

public val PTRACE_SETREGS: CUint = 13u.toCUint()

public val EFD_NONBLOCK: CInt = 0x80.toCInt()

public val F_RDLCK: CInt = 0.toCInt()

public val F_WRLCK: CInt = 1.toCInt()

public val F_UNLCK: CInt = 2.toCInt()

public val F_GETLK: CInt = 14.toCInt()

public val F_GETOWN: CInt = 23.toCInt()

public val F_SETOWN: CInt = 24.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val SFD_NONBLOCK: CInt = 0x80.toCInt()

public val RTLD_DEEPBIND: CInt = 0x10.toCInt()

public val RTLD_GLOBAL: CInt = 0x4.toCInt()

public val RTLD_NOLOAD: CInt = 0x8.toCInt()

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MCL_ONFAULT: CInt = 0x0004.toCInt()

public val SIGSTKSZ: SizeT = 8192u.toUsize()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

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

public val CIBAUD: TcflagT = 269418496u.toCUint()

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

public val EHWPOISON: CInt = 168.toCInt()
