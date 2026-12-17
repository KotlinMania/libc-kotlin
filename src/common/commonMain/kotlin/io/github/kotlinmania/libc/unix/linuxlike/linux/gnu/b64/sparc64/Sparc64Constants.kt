package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.sparc64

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

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val VEOF: Usize = 4u.toUsize()

public val RTLD_DEEPBIND: CInt = 0x8.toCInt()

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val RTLD_NOLOAD: CInt = 0x4.toCInt()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

public val O_APPEND: CInt = 0x8.toCInt()

public val O_CREAT: CInt = 0x200.toCInt()

public val O_EXCL: CInt = 0x800.toCInt()

public val O_NOCTTY: CInt = 0x8000.toCInt()

public val O_NONBLOCK: CInt = 0x4000.toCInt()

public val O_SYNC: CInt = 0x802000.toCInt()

public val O_RSYNC: CInt = 0x802000.toCInt()

public val O_DSYNC: CInt = 0x2000.toCInt()

public val O_FSYNC: CInt = 0x802000.toCInt()

public val O_NOATIME: CInt = 0x200000.toCInt()

public val O_PATH: CInt = 0x1000000.toCInt()

public val O_DIRECTORY: CInt = 65536.toCInt()

public val O_TMPFILE: CInt = 0x2000000.toCInt() or O_DIRECTORY

public val MADV_SOFT_OFFLINE: CInt = 101.toCInt()

public val MAP_GROWSDOWN: CInt = 0x0200.toCInt()

public val MAP_ANON: CInt = 0x0020.toCInt()

public val MAP_ANONYMOUS: CInt = 0x0020.toCInt()

public val MAP_DENYWRITE: CInt = 0x0800.toCInt()

public val MAP_EXECUTABLE: CInt = 0x01000.toCInt()

public val MAP_POPULATE: CInt = 0x08000.toCInt()

public val MAP_NONBLOCK: CInt = 0x010000.toCInt()

public val MAP_STACK: CInt = 0x020000.toCInt()

public val MAP_HUGETLB: CInt = 0x040000.toCInt()

public val MAP_SYNC: CInt = 0x080000.toCInt()

public val EDEADLK: CInt = 78.toCInt()

public val ENAMETOOLONG: CInt = 63.toCInt()

public val ENOLCK: CInt = 79.toCInt()

public val ENOSYS: CInt = 90.toCInt()

public val ENOTEMPTY: CInt = 66.toCInt()

public val ELOOP: CInt = 62.toCInt()

public val ENOMSG: CInt = 75.toCInt()

public val EIDRM: CInt = 77.toCInt()

public val ECHRNG: CInt = 94.toCInt()

public val EL2NSYNC: CInt = 95.toCInt()

public val EL3HLT: CInt = 96.toCInt()

public val EL3RST: CInt = 97.toCInt()

public val ELNRNG: CInt = 98.toCInt()

public val EUNATCH: CInt = 99.toCInt()

public val ENOCSI: CInt = 100.toCInt()

public val EL2HLT: CInt = 101.toCInt()

public val EBADE: CInt = 102.toCInt()

public val EBADR: CInt = 103.toCInt()

public val EXFULL: CInt = 104.toCInt()

public val ENOANO: CInt = 105.toCInt()

public val EBADRQC: CInt = 106.toCInt()

public val EBADSLT: CInt = 107.toCInt()

public val EMULTIHOP: CInt = 87.toCInt()

public val EOVERFLOW: CInt = 92.toCInt()

public val ENOTUNIQ: CInt = 115.toCInt()

public val EBADFD: CInt = 93.toCInt()

public val EBADMSG: CInt = 76.toCInt()

public val EREMCHG: CInt = 89.toCInt()

public val ELIBACC: CInt = 114.toCInt()

public val ELIBBAD: CInt = 112.toCInt()

public val ELIBSCN: CInt = 124.toCInt()

public val ELIBMAX: CInt = 123.toCInt()

public val ELIBEXEC: CInt = 110.toCInt()

public val EILSEQ: CInt = 122.toCInt()

public val ERESTART: CInt = 116.toCInt()

public val ESTRPIPE: CInt = 91.toCInt()

public val EUSERS: CInt = 68.toCInt()

public val ENOTSOCK: CInt = 38.toCInt()

public val EDESTADDRREQ: CInt = 39.toCInt()

public val EMSGSIZE: CInt = 40.toCInt()

public val EPROTOTYPE: CInt = 41.toCInt()

public val ENOPROTOOPT: CInt = 42.toCInt()

public val EPROTONOSUPPORT: CInt = 43.toCInt()

public val ESOCKTNOSUPPORT: CInt = 44.toCInt()

public val EOPNOTSUPP: CInt = 45.toCInt()

public val EPFNOSUPPORT: CInt = 46.toCInt()

public val EAFNOSUPPORT: CInt = 47.toCInt()

public val EADDRINUSE: CInt = 48.toCInt()

public val EADDRNOTAVAIL: CInt = 49.toCInt()

public val ENETDOWN: CInt = 50.toCInt()

public val ENETUNREACH: CInt = 51.toCInt()

public val ENETRESET: CInt = 52.toCInt()

public val ECONNABORTED: CInt = 53.toCInt()

public val ECONNRESET: CInt = 54.toCInt()

public val ENOBUFS: CInt = 55.toCInt()

public val EISCONN: CInt = 56.toCInt()

public val ENOTCONN: CInt = 57.toCInt()

public val ESHUTDOWN: CInt = 58.toCInt()

public val ETOOMANYREFS: CInt = 59.toCInt()

public val ETIMEDOUT: CInt = 60.toCInt()

public val ECONNREFUSED: CInt = 61.toCInt()

public val EHOSTDOWN: CInt = 64.toCInt()

public val EHOSTUNREACH: CInt = 65.toCInt()

public val EALREADY: CInt = 37.toCInt()

public val EINPROGRESS: CInt = 36.toCInt()

public val ESTALE: CInt = 70.toCInt()

public val EDQUOT: CInt = 69.toCInt()

public val ENOMEDIUM: CInt = 125.toCInt()

public val EMEDIUMTYPE: CInt = 126.toCInt()

public val ECANCELED: CInt = 127.toCInt()

public val ENOKEY: CInt = 128.toCInt()

public val EKEYEXPIRED: CInt = 129.toCInt()

public val EKEYREVOKED: CInt = 130.toCInt()

public val EKEYREJECTED: CInt = 131.toCInt()

public val EOWNERDEAD: CInt = 132.toCInt()

public val ENOTRECOVERABLE: CInt = 133.toCInt()

public val EHWPOISON: CInt = 135.toCInt()

public val ERFKILL: CInt = 134.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SA_ONSTACK: CInt = 1.toCInt()

public val SA_SIGINFO: CInt = 0x200.toCInt()

public val SA_NOCLDWAIT: CInt = 0x100.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGCHLD: CInt = 20.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGUSR1: CInt = 30.toCInt()

public val SIGUSR2: CInt = 31.toCInt()

public val SIGCONT: CInt = 19.toCInt()

public val SIGSTOP: CInt = 17.toCInt()

public val SIGTSTP: CInt = 18.toCInt()

public val SIGURG: CInt = 16.toCInt()

public val SIGIO: CInt = 23.toCInt()

public val SIGSYS: CInt = 12.toCInt()

public val SIGPOLL: CInt = 23.toCInt()

public val SIGPWR: CInt = 29.toCInt()

public val SIG_SETMASK: CInt = 4.toCInt()

public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val POLLWRNORM: CShort = 4.toCShort()

public val POLLWRBAND: CShort = 0x100.toCShort()

public val O_ASYNC: CInt = 0x40.toCInt()

public val O_NDELAY: CInt = 0x4004.toCInt()

public val PTRACE_DETACH: CUint = 17u.toCUint()

public val EFD_NONBLOCK: CInt = 0x4000.toCInt()

public val F_GETLK: CInt = 7.toCInt()

public val F_GETOWN: CInt = 5.toCInt()

public val F_SETOWN: CInt = 6.toCInt()

public val F_SETLK: CInt = 8.toCInt()

public val F_SETLKW: CInt = 9.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val F_RDLCK: CInt = 1.toCInt()

public val F_WRLCK: CInt = 2.toCInt()

public val F_UNLCK: CInt = 3.toCInt()

public val SFD_NONBLOCK: CInt = 0x4000.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val SFD_CLOEXEC: CInt = 0x400000.toCInt()

public val NCCS: Usize = 17u.toUsize()

public val O_TRUNC: CInt = 0x400.toCInt()

public val O_CLOEXEC: CInt = 0x400000.toCInt()

public val EBFONT: CInt = 109.toCInt()

public val ENOSTR: CInt = 72.toCInt()

public val ENODATA: CInt = 111.toCInt()

public val ETIME: CInt = 73.toCInt()

public val ENOSR: CInt = 74.toCInt()

public val ENONET: CInt = 80.toCInt()

public val ENOPKG: CInt = 113.toCInt()

public val EREMOTE: CInt = 71.toCInt()

public val ENOLINK: CInt = 82.toCInt()

public val EADV: CInt = 83.toCInt()

public val ESRMNT: CInt = 84.toCInt()

public val ECOMM: CInt = 85.toCInt()

public val EPROTO: CInt = 86.toCInt()

public val EDOTDOT: CInt = 88.toCInt()

public val SA_NODEFER: CInt = 0x20.toCInt()

public val SA_RESETHAND: CInt = 0x4.toCInt()

public val SA_RESTART: CInt = 0x2.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000008.toCInt()

public val EPOLL_CLOEXEC: CInt = 0x400000.toCInt()

public val EFD_CLOEXEC: CInt = 0x400000.toCInt()

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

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
            ),
    )

public val O_NOFOLLOW: CInt = 131072.toCInt()

public val O_DIRECT: CInt = 0x100000.toCInt()

public val MAP_LOCKED: CInt = 0x0100.toCInt()

public val MAP_NORESERVE: CInt = 0x00040.toCInt()

public val EDEADLOCK: CInt = 108.toCInt()

public val EUCLEAN: CInt = 117.toCInt()

public val ENOTNAM: CInt = 118.toCInt()

public val ENAVAIL: CInt = 119.toCInt()

public val EISNAM: CInt = 120.toCInt()

public val EREMOTEIO: CInt = 121.toCInt()

public val MCL_CURRENT: CInt = 0x2000.toCInt()

public val MCL_FUTURE: CInt = 0x4000.toCInt()

public val MCL_ONFAULT: CInt = 0x8000.toCInt()

public val SIGSTKSZ: SizeT = 16384u.toUsize()

public val MINSIGSTKSZ: SizeT = 4096u.toUsize()

public val CBAUD: TcflagT = 0x0000100fu.toCUint()

public val TAB1: TcflagT = 0x800u.toCUint()

public val TAB2: TcflagT = 0x1000u.toCUint()

public val TAB3: TcflagT = 0x1800u.toCUint()

public val CR1: TcflagT = 0x200u.toCUint()

public val CR2: TcflagT = 0x400u.toCUint()

public val CR3: TcflagT = 0x600u.toCUint()

public val FF1: TcflagT = 0x8000u.toCUint()

public val BS1: TcflagT = 0x2000u.toCUint()

public val VT1: TcflagT = 0x4000u.toCUint()

public val VWERASE: Usize = 0xeu.toUsize()

public val VREPRINT: Usize = 0xcu.toUsize()

public val VSUSP: Usize = 0xau.toUsize()

public val VSTART: Usize = 0x8u.toUsize()

public val VSTOP: Usize = 0x9u.toUsize()

public val VDISCARD: Usize = 0xdu.toUsize()

public val VTIME: Usize = 0x5u.toUsize()

public val IXON: TcflagT = 0x400u.toCUint()

public val IXOFF: TcflagT = 0x1000u.toCUint()

public val ONLCR: TcflagT = 0x4u.toCUint()

public val CSIZE: TcflagT = 0x30u.toCUint()

public val CS6: TcflagT = 0x10u.toCUint()

public val CS7: TcflagT = 0x20u.toCUint()

public val CS8: TcflagT = 0x30u.toCUint()

public val CSTOPB: TcflagT = 0x40u.toCUint()

public val CREAD: TcflagT = 0x80u.toCUint()

public val PARENB: TcflagT = 0x100u.toCUint()

public val PARODD: TcflagT = 0x200u.toCUint()

public val HUPCL: TcflagT = 0x400u.toCUint()

public val CLOCAL: TcflagT = 0x800u.toCUint()

public val ECHOKE: TcflagT = 0x800u.toCUint()

public val ECHOE: TcflagT = 0x10u.toCUint()

public val ECHOK: TcflagT = 0x20u.toCUint()

public val ECHONL: TcflagT = 0x40u.toCUint()

public val ECHOPRT: TcflagT = 0x400u.toCUint()

public val ECHOCTL: TcflagT = 0x200u.toCUint()

public val ISIG: TcflagT = 0x1u.toCUint()

public val ICANON: TcflagT = 0x2u.toCUint()

public val PENDIN: TcflagT = 0x4000u.toCUint()

public val NOFLSH: TcflagT = 0x80u.toCUint()

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val CBAUDEX: TcflagT = 0x00001000u.toCUint()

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

public val B57600: SpeedT = 0x1001u.toCUint()

public val B115200: SpeedT = 0x1002u.toCUint()

public val B230400: SpeedT = 0x1003u.toCUint()

public val B460800: SpeedT = 0x1004u.toCUint()

public val B76800: SpeedT = 0x1005u.toCUint()

public val B153600: SpeedT = 0x1006u.toCUint()

public val B307200: SpeedT = 0x1007u.toCUint()

public val B614400: SpeedT = 0x1008u.toCUint()

public val B921600: SpeedT = 0x1009u.toCUint()

public val B500000: SpeedT = 0x100au.toCUint()

public val B576000: SpeedT = 0x100bu.toCUint()

public val B1000000: SpeedT = 0x100cu.toCUint()

public val B1152000: SpeedT = 0x100du.toCUint()

public val B1500000: SpeedT = 0x100eu.toCUint()

public val B2000000: SpeedT = 0x100fu.toCUint()

public val VEOL: Usize = 5u.toUsize()

public val VEOL2: Usize = 6u.toUsize()

public val VMIN: Usize = 4u.toUsize()

public val IEXTEN: TcflagT = 0x8000u.toCUint()

public val TOSTOP: TcflagT = 0x100u.toCUint()

public val FLUSHO: TcflagT = 0x1000u.toCUint()

public val EXTPROC: TcflagT = 0x10000u.toCUint()

public val SYS_RESTART_SYSCALL: CLong = 0.toCLong()

public val SYS_EXIT: CLong = 1.toCLong()

public val SYS_FORK: CLong = 2.toCLong()

public val SYS_READ: CLong = 3.toCLong()

public val SYS_WRITE: CLong = 4.toCLong()

public val SYS_OPEN: CLong = 5.toCLong()

public val SYS_CLOSE: CLong = 6.toCLong()

public val SYS_WAIT4: CLong = 7.toCLong()

public val SYS_CREAT: CLong = 8.toCLong()

public val SYS_LINK: CLong = 9.toCLong()

public val SYS_UNLINK: CLong = 10.toCLong()

public val SYS_EXECV: CLong = 11.toCLong()

public val SYS_CHDIR: CLong = 12.toCLong()

public val SYS_CHOWN: CLong = 13.toCLong()

public val SYS_MKNOD: CLong = 14.toCLong()

public val SYS_CHMOD: CLong = 15.toCLong()

public val SYS_LCHOWN: CLong = 16.toCLong()

public val SYS_BRK: CLong = 17.toCLong()

public val SYS_PERFCTR: CLong = 18.toCLong()

public val SYS_LSEEK: CLong = 19.toCLong()

public val SYS_GETPID: CLong = 20.toCLong()

public val SYS_CAPGET: CLong = 21.toCLong()

public val SYS_CAPSET: CLong = 22.toCLong()

public val SYS_SETUID: CLong = 23.toCLong()

public val SYS_GETUID: CLong = 24.toCLong()

public val SYS_VMSPLICE: CLong = 25.toCLong()

public val SYS_PTRACE: CLong = 26.toCLong()

public val SYS_ALARM: CLong = 27.toCLong()

public val SYS_SIGALTSTACK: CLong = 28.toCLong()

public val SYS_PAUSE: CLong = 29.toCLong()

public val SYS_UTIME: CLong = 30.toCLong()

public val SYS_ACCESS: CLong = 33.toCLong()

public val SYS_NICE: CLong = 34.toCLong()

public val SYS_SYNC: CLong = 36.toCLong()

public val SYS_KILL: CLong = 37.toCLong()

public val SYS_STAT: CLong = 38.toCLong()

public val SYS_SENDFILE: CLong = 39.toCLong()

public val SYS_LSTAT: CLong = 40.toCLong()

public val SYS_DUP: CLong = 41.toCLong()

public val SYS_PIPE: CLong = 42.toCLong()

public val SYS_TIMES: CLong = 43.toCLong()

public val SYS_UMOUNT2: CLong = 45.toCLong()

public val SYS_SETGID: CLong = 46.toCLong()

public val SYS_GETGID: CLong = 47.toCLong()

public val SYS_SIGNAL: CLong = 48.toCLong()

public val SYS_GETEUID: CLong = 49.toCLong()

public val SYS_GETEGID: CLong = 50.toCLong()

public val SYS_ACCT: CLong = 51.toCLong()

public val SYS_MEMORY_ORDERING: CLong = 52.toCLong()

public val SYS_IOCTL: CLong = 54.toCLong()

public val SYS_REBOOT: CLong = 55.toCLong()

public val SYS_SYMLINK: CLong = 57.toCLong()

public val SYS_READLINK: CLong = 58.toCLong()

public val SYS_EXECVE: CLong = 59.toCLong()

public val SYS_UMASK: CLong = 60.toCLong()

public val SYS_CHROOT: CLong = 61.toCLong()

public val SYS_FSTAT: CLong = 62.toCLong()

public val SYS_FSTAT64: CLong = 63.toCLong()

public val SYS_GETPAGESIZE: CLong = 64.toCLong()

public val SYS_MSYNC: CLong = 65.toCLong()

public val SYS_VFORK: CLong = 66.toCLong()

public val SYS_PREAD64: CLong = 67.toCLong()

public val SYS_PWRITE64: CLong = 68.toCLong()

public val SYS_MMAP: CLong = 71.toCLong()

public val SYS_MUNMAP: CLong = 73.toCLong()

public val SYS_MPROTECT: CLong = 74.toCLong()

public val SYS_MADVISE: CLong = 75.toCLong()

public val SYS_VHANGUP: CLong = 76.toCLong()

public val SYS_MINCORE: CLong = 78.toCLong()

public val SYS_GETGROUPS: CLong = 79.toCLong()

public val SYS_SETGROUPS: CLong = 80.toCLong()

public val SYS_GETPGRP: CLong = 81.toCLong()

public val SYS_SETITIMER: CLong = 83.toCLong()

public val SYS_SWAPON: CLong = 85.toCLong()

public val SYS_GETITIMER: CLong = 86.toCLong()

public val SYS_SETHOSTNAME: CLong = 88.toCLong()

public val SYS_DUP2: CLong = 90.toCLong()

public val SYS_FCNTL: CLong = 92.toCLong()

public val SYS_SELECT: CLong = 93.toCLong()

public val SYS_FSYNC: CLong = 95.toCLong()

public val SYS_SETPRIORITY: CLong = 96.toCLong()

public val SYS_SOCKET: CLong = 97.toCLong()

public val SYS_CONNECT: CLong = 98.toCLong()

public val SYS_ACCEPT: CLong = 99.toCLong()

public val SYS_GETPRIORITY: CLong = 100.toCLong()

public val SYS_RT_SIGRETURN: CLong = 101.toCLong()

public val SYS_RT_SIGACTION: CLong = 102.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 103.toCLong()

public val SYS_RT_SIGPENDING: CLong = 104.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 105.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 106.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 107.toCLong()

public val SYS_SETRESUID: CLong = 108.toCLong()

public val SYS_GETRESUID: CLong = 109.toCLong()

public val SYS_SETRESGID: CLong = 110.toCLong()

public val SYS_GETRESGID: CLong = 111.toCLong()

public val SYS_RECVMSG: CLong = 113.toCLong()

public val SYS_SENDMSG: CLong = 114.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 116.toCLong()

public val SYS_GETRUSAGE: CLong = 117.toCLong()

public val SYS_GETSOCKOPT: CLong = 118.toCLong()

public val SYS_GETCWD: CLong = 119.toCLong()

public val SYS_READV: CLong = 120.toCLong()

public val SYS_WRITEV: CLong = 121.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 122.toCLong()

public val SYS_FCHOWN: CLong = 123.toCLong()

public val SYS_FCHMOD: CLong = 124.toCLong()

public val SYS_RECVFROM: CLong = 125.toCLong()

public val SYS_SETREUID: CLong = 126.toCLong()

public val SYS_SETREGID: CLong = 127.toCLong()

public val SYS_RENAME: CLong = 128.toCLong()

public val SYS_TRUNCATE: CLong = 129.toCLong()

public val SYS_FTRUNCATE: CLong = 130.toCLong()

public val SYS_FLOCK: CLong = 131.toCLong()

public val SYS_LSTAT64: CLong = 132.toCLong()

public val SYS_SENDTO: CLong = 133.toCLong()

public val SYS_SHUTDOWN: CLong = 134.toCLong()

public val SYS_SOCKETPAIR: CLong = 135.toCLong()

public val SYS_MKDIR: CLong = 136.toCLong()

public val SYS_RMDIR: CLong = 137.toCLong()

public val SYS_UTIMES: CLong = 138.toCLong()

public val SYS_STAT64: CLong = 139.toCLong()

public val SYS_SENDFILE64: CLong = 140.toCLong()

public val SYS_GETPEERNAME: CLong = 141.toCLong()

public val SYS_FUTEX: CLong = 142.toCLong()

public val SYS_GETTID: CLong = 143.toCLong()

public val SYS_GETRLIMIT: CLong = 144.toCLong()

public val SYS_SETRLIMIT: CLong = 145.toCLong()

public val SYS_PIVOT_ROOT: CLong = 146.toCLong()

public val SYS_PRCTL: CLong = 147.toCLong()

public val SYS_PCICONFIG_READ: CLong = 148.toCLong()

public val SYS_PCICONFIG_WRITE: CLong = 149.toCLong()

public val SYS_GETSOCKNAME: CLong = 150.toCLong()

public val SYS_INOTIFY_INIT: CLong = 151.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 152.toCLong()

public val SYS_POLL: CLong = 153.toCLong()

public val SYS_GETDENTS64: CLong = 154.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 156.toCLong()

public val SYS_STATFS: CLong = 157.toCLong()

public val SYS_FSTATFS: CLong = 158.toCLong()

public val SYS_UMOUNT: CLong = 159.toCLong()

public val SYS_SCHED_SET_AFFINITY: CLong = 160.toCLong()

public val SYS_SCHED_GET_AFFINITY: CLong = 161.toCLong()

public val SYS_GETDOMAINNAME: CLong = 162.toCLong()

public val SYS_SETDOMAINNAME: CLong = 163.toCLong()

public val SYS_UTRAP_INSTALL: CLong = 164.toCLong()

public val SYS_QUOTACTL: CLong = 165.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 166.toCLong()

public val SYS_MOUNT: CLong = 167.toCLong()

public val SYS_USTAT: CLong = 168.toCLong()

public val SYS_SETXATTR: CLong = 169.toCLong()

public val SYS_LSETXATTR: CLong = 170.toCLong()

public val SYS_FSETXATTR: CLong = 171.toCLong()

public val SYS_GETXATTR: CLong = 172.toCLong()

public val SYS_LGETXATTR: CLong = 173.toCLong()

public val SYS_GETDENTS: CLong = 174.toCLong()

public val SYS_SETSID: CLong = 175.toCLong()

public val SYS_FCHDIR: CLong = 176.toCLong()

public val SYS_FGETXATTR: CLong = 177.toCLong()

public val SYS_LISTXATTR: CLong = 178.toCLong()

public val SYS_LLISTXATTR: CLong = 179.toCLong()

public val SYS_FLISTXATTR: CLong = 180.toCLong()

public val SYS_REMOVEXATTR: CLong = 181.toCLong()

public val SYS_LREMOVEXATTR: CLong = 182.toCLong()

public val SYS_SIGPENDING: CLong = 183.toCLong()

public val SYS_QUERY_MODULE: CLong = 184.toCLong()

public val SYS_SETPGID: CLong = 185.toCLong()

public val SYS_FREMOVEXATTR: CLong = 186.toCLong()

public val SYS_TKILL: CLong = 187.toCLong()

public val SYS_EXIT_GROUP: CLong = 188.toCLong()

public val SYS_UNAME: CLong = 189.toCLong()

public val SYS_INIT_MODULE: CLong = 190.toCLong()

public val SYS_PERSONALITY: CLong = 191.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 192.toCLong()

public val SYS_EPOLL_CREATE: CLong = 193.toCLong()

public val SYS_EPOLL_CTL: CLong = 194.toCLong()

public val SYS_EPOLL_WAIT: CLong = 195.toCLong()

public val SYS_IOPRIO_SET: CLong = 196.toCLong()

public val SYS_GETPPID: CLong = 197.toCLong()

public val SYS_SIGACTION: CLong = 198.toCLong()

public val SYS_SGETMASK: CLong = 199.toCLong()

public val SYS_SSETMASK: CLong = 200.toCLong()

public val SYS_SIGSUSPEND: CLong = 201.toCLong()

public val SYS_OLDLSTAT: CLong = 202.toCLong()

public val SYS_USELIB: CLong = 203.toCLong()

public val SYS_READDIR: CLong = 204.toCLong()

public val SYS_READAHEAD: CLong = 205.toCLong()

public val SYS_SOCKETCALL: CLong = 206.toCLong()

public val SYS_SYSLOG: CLong = 207.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 208.toCLong()

public val SYS_FADVISE64: CLong = 209.toCLong()

public val SYS_FADVISE64_64: CLong = 210.toCLong()

public val SYS_TGKILL: CLong = 211.toCLong()

public val SYS_WAITPID: CLong = 212.toCLong()

public val SYS_SWAPOFF: CLong = 213.toCLong()

public val SYS_SYSINFO: CLong = 214.toCLong()

public val SYS_IPC: CLong = 215.toCLong()

public val SYS_SIGRETURN: CLong = 216.toCLong()

public val SYS_CLONE: CLong = 217.toCLong()

public val SYS_IOPRIO_GET: CLong = 218.toCLong()

public val SYS_ADJTIMEX: CLong = 219.toCLong()

public val SYS_SIGPROCMASK: CLong = 220.toCLong()

public val SYS_CREATE_MODULE: CLong = 221.toCLong()

public val SYS_DELETE_MODULE: CLong = 222.toCLong()

public val SYS_GET_KERNEL_SYMS: CLong = 223.toCLong()

public val SYS_GETPGID: CLong = 224.toCLong()

public val SYS_BDFLUSH: CLong = 225.toCLong()

public val SYS_SYSFS: CLong = 226.toCLong()

public val SYS_AFS_SYSCALL: CLong = 227.toCLong()

public val SYS_SETFSUID: CLong = 228.toCLong()

public val SYS_SETFSGID: CLong = 229.toCLong()

public val SYS_NEWSELECT: CLong = 230.toCLong()

public val SYS_SPLICE: CLong = 232.toCLong()

public val SYS_STIME: CLong = 233.toCLong()

public val SYS_STATFS64: CLong = 234.toCLong()

public val SYS_FSTATFS64: CLong = 235.toCLong()

public val SYS_LLSEEK: CLong = 236.toCLong()

public val SYS_MLOCK: CLong = 237.toCLong()

public val SYS_MUNLOCK: CLong = 238.toCLong()

public val SYS_MLOCKALL: CLong = 239.toCLong()

public val SYS_MUNLOCKALL: CLong = 240.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 241.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 242.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 243.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 244.toCLong()

public val SYS_SCHED_YIELD: CLong = 245.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 246.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 247.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 248.toCLong()

public val SYS_NANOSLEEP: CLong = 249.toCLong()

public val SYS_MREMAP: CLong = 250.toCLong()

public val SYS_SYSCTL: CLong = 251.toCLong()

public val SYS_GETSID: CLong = 252.toCLong()

public val SYS_FDATASYNC: CLong = 253.toCLong()

public val SYS_NFSSERVCTL: CLong = 254.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 255.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 256.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 257.toCLong()

public val SYS_CLOCK_GETRES: CLong = 258.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 259.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 260.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 261.toCLong()

public val SYS_TIMER_SETTIME: CLong = 262.toCLong()

public val SYS_TIMER_GETTIME: CLong = 263.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 264.toCLong()

public val SYS_TIMER_DELETE: CLong = 265.toCLong()

public val SYS_TIMER_CREATE: CLong = 266.toCLong()

public val SYS_IO_SETUP: CLong = 268.toCLong()

public val SYS_IO_DESTROY: CLong = 269.toCLong()

public val SYS_IO_SUBMIT: CLong = 270.toCLong()

public val SYS_IO_CANCEL: CLong = 271.toCLong()

public val SYS_IO_GETEVENTS: CLong = 272.toCLong()

public val SYS_MQ_OPEN: CLong = 273.toCLong()

public val SYS_MQ_UNLINK: CLong = 274.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 275.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 276.toCLong()

public val SYS_MQ_NOTIFY: CLong = 277.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 278.toCLong()

public val SYS_WAITID: CLong = 279.toCLong()

public val SYS_TEE: CLong = 280.toCLong()

public val SYS_ADD_KEY: CLong = 281.toCLong()

public val SYS_REQUEST_KEY: CLong = 282.toCLong()

public val SYS_KEYCTL: CLong = 283.toCLong()

public val SYS_OPENAT: CLong = 284.toCLong()

public val SYS_MKDIRAT: CLong = 285.toCLong()

public val SYS_MKNODAT: CLong = 286.toCLong()

public val SYS_FCHOWNAT: CLong = 287.toCLong()

public val SYS_FUTIMESAT: CLong = 288.toCLong()

public val SYS_FSTATAT64: CLong = 289.toCLong()

public val SYS_UNLINKAT: CLong = 290.toCLong()

public val SYS_RENAMEAT: CLong = 291.toCLong()

public val SYS_LINKAT: CLong = 292.toCLong()

public val SYS_SYMLINKAT: CLong = 293.toCLong()

public val SYS_READLINKAT: CLong = 294.toCLong()

public val SYS_FCHMODAT: CLong = 295.toCLong()

public val SYS_FACCESSAT: CLong = 296.toCLong()

public val SYS_PSELECT6: CLong = 297.toCLong()

public val SYS_PPOLL: CLong = 298.toCLong()

public val SYS_UNSHARE: CLong = 299.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 300.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 301.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 302.toCLong()

public val SYS_MBIND: CLong = 303.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 304.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 305.toCLong()

public val SYS_KEXEC_LOAD: CLong = 306.toCLong()

public val SYS_MOVE_PAGES: CLong = 307.toCLong()

public val SYS_GETCPU: CLong = 308.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 309.toCLong()

public val SYS_UTIMENSAT: CLong = 310.toCLong()

public val SYS_SIGNALFD: CLong = 311.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 312.toCLong()

public val SYS_EVENTFD: CLong = 313.toCLong()

public val SYS_FALLOCATE: CLong = 314.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 315.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 316.toCLong()

public val SYS_SIGNALFD4: CLong = 317.toCLong()

public val SYS_EVENTFD2: CLong = 318.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 319.toCLong()

public val SYS_DUP3: CLong = 320.toCLong()

public val SYS_PIPE2: CLong = 321.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 322.toCLong()

public val SYS_ACCEPT4: CLong = 323.toCLong()

public val SYS_PREADV: CLong = 324.toCLong()

public val SYS_PWRITEV: CLong = 325.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 326.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 327.toCLong()

public val SYS_RECVMMSG: CLong = 328.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 329.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 330.toCLong()

public val SYS_PRLIMIT64: CLong = 331.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 332.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 333.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 334.toCLong()

public val SYS_SYNCFS: CLong = 335.toCLong()

public val SYS_SENDMMSG: CLong = 336.toCLong()

public val SYS_SETNS: CLong = 337.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 338.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 339.toCLong()

public val SYS_KERN_FEATURES: CLong = 340.toCLong()

public val SYS_KCMP: CLong = 341.toCLong()

public val SYS_FINIT_MODULE: CLong = 342.toCLong()

public val SYS_SCHED_SETATTR: CLong = 343.toCLong()

public val SYS_SCHED_GETATTR: CLong = 344.toCLong()

public val SYS_RENAMEAT2: CLong = 345.toCLong()

public val SYS_SECCOMP: CLong = 346.toCLong()

public val SYS_GETRANDOM: CLong = 347.toCLong()

public val SYS_MEMFD_CREATE: CLong = 348.toCLong()

public val SYS_BPF: CLong = 349.toCLong()

public val SYS_EXECVEAT: CLong = 350.toCLong()

public val SYS_MEMBARRIER: CLong = 351.toCLong()

public val SYS_USERFAULTFD: CLong = 352.toCLong()

public val SYS_BIND: CLong = 353.toCLong()

public val SYS_LISTEN: CLong = 354.toCLong()

public val SYS_SETSOCKOPT: CLong = 355.toCLong()

public val SYS_MLOCK2: CLong = 356.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 357.toCLong()

public val SYS_PREADV2: CLong = 358.toCLong()

public val SYS_PWRITEV2: CLong = 359.toCLong()

public val SYS_STATX: CLong = 360.toCLong()

public val SYS_RSEQ: CLong = 365.toCLong()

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

// Reserved in the kernel, but not actually implemented yet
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
