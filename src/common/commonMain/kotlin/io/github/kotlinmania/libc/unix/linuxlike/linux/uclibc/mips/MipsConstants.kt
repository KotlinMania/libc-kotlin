package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc.mips

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.toUsize

public val SFD_CLOEXEC: CInt = 0x080000.toCInt()

public val NCCS: Usize = 32u.toUsize()

public val O_TRUNC: CInt = 512.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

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

public val SA_NODEFER: CUint = 0x40000000u.toCUint()

public val SA_RESETHAND: CUint = 0x80000000u.toCUint()

public val SA_RESTART: CUint = 0x10000000u.toCUint()

public val SA_NOCLDSTOP: CUint = 0x00000001u.toCUint()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

public val EFD_CLOEXEC: CInt = 0x80000.toCInt()

public val TMP_MAX: CUint = 238328u.toCUint()

public val SC_2_C_VERSION: CInt = 96.toCInt()

public val O_ACCMODE: CInt = 3.toCInt()

public val O_DIRECT: CInt = 0x8000.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_NOATIME: CInt = 0x40000.toCInt()

public val O_PATH: CInt = 2097152.toCInt()

public val O_APPEND: CInt = 8.toCInt()

public val O_CREAT: CInt = 256.toCInt()

public val O_EXCL: CInt = 1024.toCInt()

public val O_NOCTTY: CInt = 2048.toCInt()

public val O_NONBLOCK: CInt = 128.toCInt()

public val O_SYNC: CInt = 0x10.toCInt()

public val O_RSYNC: CInt = 0x10.toCInt()

public val O_DSYNC: CInt = 0x10.toCInt()

public val O_FSYNC: CInt = 0x10.toCInt()

public val O_ASYNC: CInt = 0x1000.toCInt()

public val O_LARGEFILE: CInt = 0x2000.toCInt()

public val O_NDELAY: CInt = 0x80.toCInt()

public val SOCK_NONBLOCK: CInt = 128.toCInt()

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

public val FFDLY: CInt = 32768.toCInt()

public val ENOANO: CInt = 53.toCInt()

public val EBADRQC: CInt = 54.toCInt()

public val EBADSLT: CInt = 55.toCInt()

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

public val NLDLY: TcflagT = 256u.toCUint()

public val SOCK_STREAM: CInt = 2.toCInt()

public val SOCK_DGRAM: CInt = 1.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SA_ONSTACK: CUint = 0x08000000u.toCUint()

public val SA_SIGINFO: CUint = 0x00000008u.toCUint()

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

public val SIGPWR: CInt = 19.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

public val SIG_BLOCK: CInt = 0x1.toCInt()

public val SIG_UNBLOCK: CInt = 0x2.toCInt()

public val POLLWRNORM: CShort = 0x004.toCShort()

public val POLLWRBAND: CShort = 0x100.toCShort()

public val PTHREAD_STACK_MIN: SizeT = 16384u.toUsize()

public val VEOF: Usize = 16u.toUsize()

public val VEOL: Usize = 17u.toUsize()

public val VEOL2: Usize = 6u.toUsize()

public val VMIN: Usize = 4u.toUsize()

public val IEXTEN: TcflagT = 0x00000100u.toCUint()

public val TOSTOP: TcflagT = 0x00008000u.toCUint()

public val FLUSHO: TcflagT = 0x00002000u.toCUint()

public val TCSANOW: CInt = 0x540e.toCInt()

public val TCSADRAIN: CInt = 0x540f.toCInt()

public val TCSAFLUSH: CInt = 0x5410.toCInt()

public val CPU_SETSIZE: CInt = 0x400.toCInt()

public val EFD_NONBLOCK: CInt = 0x80.toCInt()

public val F_GETLK: CInt = 14.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val SFD_NONBLOCK: CInt = 0x80.toCInt()

public val RTLD_GLOBAL: CInt = 0x4.toCInt()

public val SIGSTKSZ: SizeT = 8192u.toUsize()

public val CBAUD: TcflagT = 4111u.toCUint()

public val CBAUDEX: TcflagT = 4096u.toCUint()

public val CIBAUD: TcflagT = 269418496u.toCUint()

public val TAB1: TcflagT = 0x00000800u.toCUint()

public val TAB2: TcflagT = 0x00001000u.toCUint()

public val TAB3: TcflagT = 0x00001800u.toCUint()

public val TABDLY: TcflagT = 6144u.toCUint()

public val CR1: TcflagT = 0x00000200u.toCUint()

public val CR2: TcflagT = 0x00000400u.toCUint()

public val CR3: TcflagT = 0x00000600u.toCUint()

public val FF1: TcflagT = 0x00008000u.toCUint()

public val BS1: TcflagT = 0x00002000u.toCUint()

public val BSDLY: TcflagT = 8192u.toCUint()

public val VT1: TcflagT = 0x00004000u.toCUint()

public val VWERASE: Usize = 14u.toUsize()

public val XTABS: TcflagT = 6144u.toCUint()

public val VREPRINT: Usize = 12u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VSWTC: Usize = 7u.toUsize()

public val VTDLY: CInt = 16384.toCInt()

public val VSTART: Usize = 8u.toUsize()

public val VSTOP: Usize = 9u.toUsize()

public val VDISCARD: Usize = 13u.toUsize()

public val VTIME: Usize = 5u.toUsize()

public val IXON: TcflagT = 0x00000400u.toCUint()

public val IXOFF: TcflagT = 0x00001000u.toCUint()

public val OLCUC: TcflagT = 2u.toCUint()

public val ONLCR: TcflagT = 0x4u.toCUint()

public val CSIZE: TcflagT = 0x00000030u.toCUint()

public val CS6: TcflagT = 0x00000010u.toCUint()

public val CS7: TcflagT = 0x00000020u.toCUint()

public val CS8: TcflagT = 0x00000030u.toCUint()

public val CSTOPB: TcflagT = 0x00000040u.toCUint()

public val CRDLY: CInt = 1536.toCInt()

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

public val MAP_HUGETLB: CInt = 0x80000.toCInt()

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
