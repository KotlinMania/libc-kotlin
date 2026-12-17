package io.github.kotlinmania.libc.unix.linuxlike.android.b64.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.toUsize

public val O_DIRECT: CInt = 0x10000.toCInt()

public val O_DIRECTORY: CInt = 0x4000.toCInt()

public val O_NOFOLLOW: CInt = 0x8000.toCInt()

public val O_LARGEFILE: CInt = 131072.toCInt()

public val SIGSTKSZ: SizeT = 16384u.toUsize()

public val MINSIGSTKSZ: SizeT = 5120u.toUsize()

// From NDK's asm/hwcap.h
public val HWCAP_FP: CUlong = 1u.toCUlong() shl 0

public val HWCAP_ASIMD: CUlong = 1u.toCUlong() shl 1

public val HWCAP_EVTSTRM: CUlong = 1u.toCUlong() shl 2

public val HWCAP_AES: CUlong = 1u.toCUlong() shl 3

public val HWCAP_PMULL: CUlong = 1u.toCUlong() shl 4

public val HWCAP_SHA1: CUlong = 1u.toCUlong() shl 5

public val HWCAP_SHA2: CUlong = 1u.toCUlong() shl 6

public val HWCAP_CRC32: CUlong = 1u.toCUlong() shl 7

public val HWCAP_ATOMICS: CUlong = 1u.toCUlong() shl 8

public val HWCAP_FPHP: CUlong = 1u.toCUlong() shl 9

public val HWCAP_ASIMDHP: CUlong = 1u.toCUlong() shl 10

public val HWCAP_CPUID: CUlong = 1u.toCUlong() shl 11

public val HWCAP_ASIMDRDM: CUlong = 1u.toCUlong() shl 12

public val HWCAP_JSCVT: CUlong = 1u.toCUlong() shl 13

public val HWCAP_FCMA: CUlong = 1u.toCUlong() shl 14

public val HWCAP_LRCPC: CUlong = 1u.toCUlong() shl 15

public val HWCAP_DCPOP: CUlong = 1u.toCUlong() shl 16

public val HWCAP_SHA3: CUlong = 1u.toCUlong() shl 17

public val HWCAP_SM3: CUlong = 1u.toCUlong() shl 18

public val HWCAP_SM4: CUlong = 1u.toCUlong() shl 19

public val HWCAP_ASIMDDP: CUlong = 1u.toCUlong() shl 20

public val HWCAP_SHA512: CUlong = 1u.toCUlong() shl 21

public val HWCAP_SVE: CUlong = 1u.toCUlong() shl 22

public val HWCAP_ASIMDFHM: CUlong = 1u.toCUlong() shl 23

public val HWCAP_DIT: CUlong = 1u.toCUlong() shl 24

public val HWCAP_USCAT: CUlong = 1u.toCUlong() shl 25

public val HWCAP_ILRCPC: CUlong = 1u.toCUlong() shl 26

public val HWCAP_FLAGM: CUlong = 1u.toCUlong() shl 27

public val HWCAP_SSBS: CUlong = 1u.toCUlong() shl 28

public val HWCAP_SB: CUlong = 1u.toCUlong() shl 29

public val HWCAP_PACA: CUlong = 1u.toCUlong() shl 30

public val HWCAP_PACG: CUlong = 1u.toCUlong() shl 31

public val HWCAP2_DCPODP: CUlong = 1u.toCUlong() shl 0

public val HWCAP2_SVE2: CUlong = 1u.toCUlong() shl 1

public val HWCAP2_SVEAES: CUlong = 1u.toCUlong() shl 2

public val HWCAP2_SVEPMULL: CUlong = 1u.toCUlong() shl 3

public val HWCAP2_SVEBITPERM: CUlong = 1u.toCUlong() shl 4

public val HWCAP2_SVESHA3: CUlong = 1u.toCUlong() shl 5

public val HWCAP2_SVESM4: CUlong = 1u.toCUlong() shl 6

public val HWCAP2_FLAGM2: CUlong = 1u.toCUlong() shl 7

public val HWCAP2_FRINT: CUlong = 1u.toCUlong() shl 8

public val HWCAP2_SVEI8MM: CUlong = 1u.toCUlong() shl 9

public val HWCAP2_SVEF32MM: CUlong = 1u.toCUlong() shl 10

public val HWCAP2_SVEF64MM: CUlong = 1u.toCUlong() shl 11

public val HWCAP2_SVEBF16: CUlong = 1u.toCUlong() shl 12

public val HWCAP2_I8MM: CUlong = 1u.toCUlong() shl 13

public val HWCAP2_BF16: CUlong = 1u.toCUlong() shl 14

public val HWCAP2_DGH: CUlong = 1u.toCUlong() shl 15

public val HWCAP2_RNG: CUlong = 1u.toCUlong() shl 16

public val HWCAP2_BTI: CUlong = 1u.toCUlong() shl 17

public val HWCAP2_MTE: CUlong = 1u.toCUlong() shl 18

public val HWCAP2_ECV: CUlong = 1u.toCUlong() shl 19

public val HWCAP2_AFP: CUlong = 1u.toCUlong() shl 20

public val HWCAP2_RPRES: CUlong = 1u.toCUlong() shl 21

public val HWCAP2_MTE3: CUlong = 1u.toCUlong() shl 22

public val HWCAP2_SME: CUlong = 1u.toCUlong() shl 23

public val HWCAP2_SME_I16I64: CUlong = 1u.toCUlong() shl 24

public val HWCAP2_SME_F64F64: CUlong = 1u.toCUlong() shl 25

public val HWCAP2_SME_I8I32: CUlong = 1u.toCUlong() shl 26

public val HWCAP2_SME_F16F32: CUlong = 1u.toCUlong() shl 27

public val HWCAP2_SME_B16F32: CUlong = 1u.toCUlong() shl 28

public val HWCAP2_SME_F32F32: CUlong = 1u.toCUlong() shl 29

public val HWCAP2_SME_FA64: CUlong = 1u.toCUlong() shl 30

public val HWCAP2_WFXT: CUlong = 1u.toCUlong() shl 31

public val HWCAP2_EBF16: CUlong = 1u.toCUlong() shl 32

public val HWCAP2_SVE_EBF16: CUlong = 1u.toCUlong() shl 33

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

public val SYS_RENAMEAT: CLong = 38.toCLong()

public val SYS_UMOUNT2: CLong = 39.toCLong()

public val SYS_MOUNT: CLong = 40.toCLong()

public val SYS_PIVOT_ROOT: CLong = 41.toCLong()

public val SYS_NFSSERVCTL: CLong = 42.toCLong()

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

public val SYS_GETRLIMIT: CLong = 163.toCLong()

public val SYS_SETRLIMIT: CLong = 164.toCLong()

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

public val SYS_ARCH_SPECIFIC_SYSCALL: CLong = 244.toCLong()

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

public val SYS_SYSCALLS: CLong = 451.toCLong()

public val PROT_BTI: CInt = 0x10.toCInt()

public val PROT_MTE: CInt = 0x20.toCInt()

// From NDK's asm/auxvec.h
public val AT_SYSINFO_EHDR: CUlong = 33u.toCUlong()

public val AT_VECTOR_SIZE_ARCH: CUlong = 2u.toCUlong()
