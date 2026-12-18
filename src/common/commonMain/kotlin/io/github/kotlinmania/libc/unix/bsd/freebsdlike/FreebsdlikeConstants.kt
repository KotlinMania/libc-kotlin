package io.github.kotlinmania.libc.unix.bsd.freebsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.POLLERR
import io.github.kotlinmania.libc.unix.bsd.POLLHUP
import io.github.kotlinmania.libc.unix.bsd.POLLIN
import io.github.kotlinmania.libc.unix.bsd.POLLNVAL
import io.github.kotlinmania.libc.unix.bsd.POLLOUT
import io.github.kotlinmania.libc.unix.bsd.POLLPRI
import io.github.kotlinmania.libc.unix.bsd.POLLRDBAND
import io.github.kotlinmania.libc.unix.bsd.POLLRDNORM
import io.github.kotlinmania.libc.unix.bsd.POLLWRBAND
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.ClockidT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public val AIO_LISTIO_MAX: CInt = 16.toCInt()

public val AIO_CANCELED: CInt = 1.toCInt()

public val AIO_NOTCANCELED: CInt = 2.toCInt()

public val AIO_ALLDONE: CInt = 3.toCInt()

public val LIO_NOP: CInt = 0.toCInt()

public val LIO_WRITE: CInt = 1.toCInt()

public val LIO_READ: CInt = 2.toCInt()

public val LIO_WAIT: CInt = 1.toCInt()

public val LIO_NOWAIT: CInt = 0.toCInt()

public val SIGEV_NONE: CInt = 0.toCInt()

public val SIGEV_SIGNAL: CInt = 1.toCInt()

public val SIGEV_THREAD: CInt = 2.toCInt()

public val SIGEV_KEVENT: CInt = 3.toCInt()

public val CODESET: NlItem = 0.toCInt()

public val D_T_FMT: NlItem = 1.toCInt()

public val D_FMT: NlItem = 2.toCInt()

public val T_FMT: NlItem = 3.toCInt()

public val T_FMT_AMPM: NlItem = 4.toCInt()

public val AM_STR: NlItem = 5.toCInt()

public val PM_STR: NlItem = 6.toCInt()

public val DAY_1: NlItem = 7.toCInt()

public val DAY_2: NlItem = 8.toCInt()

public val DAY_3: NlItem = 9.toCInt()

public val DAY_4: NlItem = 10.toCInt()

public val DAY_5: NlItem = 11.toCInt()

public val DAY_6: NlItem = 12.toCInt()

public val DAY_7: NlItem = 13.toCInt()

public val ABDAY_1: NlItem = 14.toCInt()

public val ABDAY_2: NlItem = 15.toCInt()

public val ABDAY_3: NlItem = 16.toCInt()

public val ABDAY_4: NlItem = 17.toCInt()

public val ABDAY_5: NlItem = 18.toCInt()

public val ABDAY_6: NlItem = 19.toCInt()

public val ABDAY_7: NlItem = 20.toCInt()

public val MON_1: NlItem = 21.toCInt()

public val MON_2: NlItem = 22.toCInt()

public val MON_3: NlItem = 23.toCInt()

public val MON_4: NlItem = 24.toCInt()

public val MON_5: NlItem = 25.toCInt()

public val MON_6: NlItem = 26.toCInt()

public val MON_7: NlItem = 27.toCInt()

public val MON_8: NlItem = 28.toCInt()

public val MON_9: NlItem = 29.toCInt()

public val MON_10: NlItem = 30.toCInt()

public val MON_11: NlItem = 31.toCInt()

public val MON_12: NlItem = 32.toCInt()

public val ABMON_1: NlItem = 33.toCInt()

public val ABMON_2: NlItem = 34.toCInt()

public val ABMON_3: NlItem = 35.toCInt()

public val ABMON_4: NlItem = 36.toCInt()

public val ABMON_5: NlItem = 37.toCInt()

public val ABMON_6: NlItem = 38.toCInt()

public val ABMON_7: NlItem = 39.toCInt()

public val ABMON_8: NlItem = 40.toCInt()

public val ABMON_9: NlItem = 41.toCInt()

public val ABMON_10: NlItem = 42.toCInt()

public val ABMON_11: NlItem = 43.toCInt()

public val ABMON_12: NlItem = 44.toCInt()

public val ERA: NlItem = 45.toCInt()

public val ERA_D_FMT: NlItem = 46.toCInt()

public val ERA_D_T_FMT: NlItem = 47.toCInt()

public val ERA_T_FMT: NlItem = 48.toCInt()

public val ALT_DIGITS: NlItem = 49.toCInt()

public val RADIXCHAR: NlItem = 50.toCInt()

public val THOUSEP: NlItem = 51.toCInt()

public val YESEXPR: NlItem = 52.toCInt()

public val NOEXPR: NlItem = 53.toCInt()

public val YESSTR: NlItem = 54.toCInt()

public val NOSTR: NlItem = 55.toCInt()

public val CRNCYSTR: NlItem = 56.toCInt()

public val D_MD_ORDER: NlItem = 57.toCInt()

public val ALTMON_1: NlItem = 58.toCInt()

public val ALTMON_2: NlItem = 59.toCInt()

public val ALTMON_3: NlItem = 60.toCInt()

public val ALTMON_4: NlItem = 61.toCInt()

public val ALTMON_5: NlItem = 62.toCInt()

public val ALTMON_6: NlItem = 63.toCInt()

public val ALTMON_7: NlItem = 64.toCInt()

public val ALTMON_8: NlItem = 65.toCInt()

public val ALTMON_9: NlItem = 66.toCInt()

public val ALTMON_10: NlItem = 67.toCInt()

public val ALTMON_11: NlItem = 68.toCInt()

public val ALTMON_12: NlItem = 69.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val EOF: CInt = -1.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val SEEK_DATA: CInt = 3.toCInt()

public val SEEK_HOLE: CInt = 4.toCInt()

public val IOFBF: CInt = 0.toCInt()

public val IONBF: CInt = 2.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val BUFSIZ: CUint = 1024u.toCUint()

public val FOPEN_MAX: CUint = 20u.toCUint()

public val FILENAME_MAX: CUint = 1024u.toCUint()

public val L_TMPNAM: CUint = 1024u.toCUint()

public val TMP_MAX: CUint = 308915776u.toCUint()

public val O_NOCTTY: CInt = 32768.toCInt()

public val O_DIRECT: CInt = 0x00010000.toCInt()

public val S_IFIFO: ModeT = 4096u.toUShort()

public val S_IFCHR: ModeT = 8192u.toUShort()

public val S_IFBLK: ModeT = 24576u.toUShort()

public val S_IFDIR: ModeT = 16384u.toUShort()

public val S_IFREG: ModeT = 32768u.toUShort()

public val S_IFLNK: ModeT = 40960u.toUShort()

public val S_IFSOCK: ModeT = 49152u.toUShort()

public val S_IFMT: ModeT = 61440u.toUShort()

public val S_IEXEC: ModeT = 64u.toUShort()

public val S_IWRITE: ModeT = 128u.toUShort()

public val S_IREAD: ModeT = 256u.toUShort()

public val S_IRWXU: ModeT = 448u.toUShort()

public val S_IXUSR: ModeT = 64u.toUShort()

public val S_IWUSR: ModeT = 128u.toUShort()

public val S_IRUSR: ModeT = 256u.toUShort()

public val S_IRWXG: ModeT = 56u.toUShort()

public val S_IXGRP: ModeT = 8u.toUShort()

public val S_IWGRP: ModeT = 16u.toUShort()

public val S_IRGRP: ModeT = 32u.toUShort()

public val S_IRWXO: ModeT = 7u.toUShort()

public val S_IXOTH: ModeT = 1u.toUShort()

public val S_IWOTH: ModeT = 2u.toUShort()

public val S_IROTH: ModeT = 4u.toUShort()

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val F_LOCK: CInt = 1.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 17.toCInt()

public val F_DUP2FD: CInt = 10.toCInt()

public val F_DUP2FD_CLOEXEC: CInt = 18.toCInt()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val PROT_NONE: CInt = 0.toCInt()

public val PROT_READ: CInt = 1.toCInt()

public val PROT_WRITE: CInt = 2.toCInt()

public val PROT_EXEC: CInt = 4.toCInt()

public val MAP_FILE: CInt = 0x0000.toCInt()

public val MAP_SHARED: CInt = 0x0001.toCInt()

public val MAP_PRIVATE: CInt = 0x0002.toCInt()

public val MAP_FIXED: CInt = 0x0010.toCInt()

public val MAP_ANON: CInt = 0x1000.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MNT_EXPUBLIC: CInt = 0x20000000.toCInt()

public val MNT_NOATIME: CInt = 0x10000000.toCInt()

public val MNT_NOCLUSTERR: CInt = 0x40000000.toCInt()

public val MNT_NOCLUSTERW: CInt = 0x80000000L.toCInt()

public val MNT_NOSYMFOLLOW: CInt = 0x00400000.toCInt()

public val MNT_SOFTDEP: CInt = 0x00200000.toCInt()

public val MNT_SUIDDIR: CInt = 0x00100000.toCInt()

public val MNT_EXRDONLY: CInt = 0x00000080.toCInt()

public val MNT_DEFEXPORTED: CInt = 0x00000200.toCInt()

public val MNT_EXPORTANON: CInt = 0x00000400.toCInt()

public val MNT_EXKERB: CInt = 0x00000800.toCInt()

public val MNT_DELEXPORT: CInt = 0x00020000.toCInt()

public val MS_SYNC: CInt = 0x0000.toCInt()

public val MS_ASYNC: CInt = 0x0001.toCInt()

public val MS_INVALIDATE: CInt = 0x0002.toCInt()

public val EPERM: CInt = 1.toCInt()

public val ENOENT: CInt = 2.toCInt()

public val ESRCH: CInt = 3.toCInt()

public val EINTR: CInt = 4.toCInt()

public val EIO: CInt = 5.toCInt()

public val ENXIO: CInt = 6.toCInt()

public val E2BIG: CInt = 7.toCInt()

public val ENOEXEC: CInt = 8.toCInt()

public val EBADF: CInt = 9.toCInt()

public val ECHILD: CInt = 10.toCInt()

public val EDEADLK: CInt = 11.toCInt()

public val ENOMEM: CInt = 12.toCInt()

public val EACCES: CInt = 13.toCInt()

public val EFAULT: CInt = 14.toCInt()

public val ENOTBLK: CInt = 15.toCInt()

public val EBUSY: CInt = 16.toCInt()

public val EEXIST: CInt = 17.toCInt()

public val EXDEV: CInt = 18.toCInt()

public val ENODEV: CInt = 19.toCInt()

public val ENOTDIR: CInt = 20.toCInt()

public val EISDIR: CInt = 21.toCInt()

public val EINVAL: CInt = 22.toCInt()

public val ENFILE: CInt = 23.toCInt()

public val EMFILE: CInt = 24.toCInt()

public val ENOTTY: CInt = 25.toCInt()

public val ETXTBSY: CInt = 26.toCInt()

public val EFBIG: CInt = 27.toCInt()

public val ENOSPC: CInt = 28.toCInt()

public val ESPIPE: CInt = 29.toCInt()

public val EROFS: CInt = 30.toCInt()

public val EMLINK: CInt = 31.toCInt()

public val EPIPE: CInt = 32.toCInt()

public val EDOM: CInt = 33.toCInt()

public val ERANGE: CInt = 34.toCInt()

public val EAGAIN: CInt = 35.toCInt()

public val EWOULDBLOCK: CInt = 35.toCInt()

public val EINPROGRESS: CInt = 36.toCInt()

public val EALREADY: CInt = 37.toCInt()

public val ENOTSOCK: CInt = 38.toCInt()

public val EDESTADDRREQ: CInt = 39.toCInt()

public val EMSGSIZE: CInt = 40.toCInt()

public val EPROTOTYPE: CInt = 41.toCInt()

public val ENOPROTOOPT: CInt = 42.toCInt()

public val EPROTONOSUPPORT: CInt = 43.toCInt()

public val ESOCKTNOSUPPORT: CInt = 44.toCInt()

public val EOPNOTSUPP: CInt = 45.toCInt()

public val ENOTSUP: CInt = EOPNOTSUPP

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

public val ELOOP: CInt = 62.toCInt()

public val ENAMETOOLONG: CInt = 63.toCInt()

public val EHOSTDOWN: CInt = 64.toCInt()

public val EHOSTUNREACH: CInt = 65.toCInt()

public val ENOTEMPTY: CInt = 66.toCInt()

public val EPROCLIM: CInt = 67.toCInt()

public val EUSERS: CInt = 68.toCInt()

public val EDQUOT: CInt = 69.toCInt()

public val ESTALE: CInt = 70.toCInt()

public val EREMOTE: CInt = 71.toCInt()

public val EBADRPC: CInt = 72.toCInt()

public val ERPCMISMATCH: CInt = 73.toCInt()

public val EPROGUNAVAIL: CInt = 74.toCInt()

public val EPROGMISMATCH: CInt = 75.toCInt()

public val EPROCUNAVAIL: CInt = 76.toCInt()

public val ENOLCK: CInt = 77.toCInt()

public val ENOSYS: CInt = 78.toCInt()

public val EFTYPE: CInt = 79.toCInt()

public val EAUTH: CInt = 80.toCInt()

public val ENEEDAUTH: CInt = 81.toCInt()

public val EIDRM: CInt = 82.toCInt()

public val ENOMSG: CInt = 83.toCInt()

public val EOVERFLOW: CInt = 84.toCInt()

public val ECANCELED: CInt = 85.toCInt()

public val EILSEQ: CInt = 86.toCInt()

public val ENOATTR: CInt = 87.toCInt()

public val EDOOFUS: CInt = 88.toCInt()

public val EBADMSG: CInt = 89.toCInt()

public val EMULTIHOP: CInt = 90.toCInt()

public val ENOLINK: CInt = 91.toCInt()

public val EPROTO: CInt = 92.toCInt()

public val POLLSTANDARD: CShort = POLLIN or POLLPRI or POLLOUT or POLLRDNORM or POLLRDBAND or POLLWRBAND or POLLERR or POLLHUP or POLLNVAL

public val AI_PASSIVE: CInt = 0x00000001.toCInt()

public val AI_CANONNAME: CInt = 0x00000002.toCInt()

public val AI_NUMERICHOST: CInt = 0x00000004.toCInt()

public val AI_NUMERICSERV: CInt = 0x00000008.toCInt()

public val AI_ALL: CInt = 0x00000100.toCInt()

public val AI_ADDRCONFIG: CInt = 0x00000400.toCInt()

public val AI_V4MAPPED: CInt = 0x00000800.toCInt()

public val EAI_AGAIN: CInt = 2.toCInt()

public val EAI_BADFLAGS: CInt = 3.toCInt()

public val EAI_FAIL: CInt = 4.toCInt()

public val EAI_FAMILY: CInt = 5.toCInt()

public val EAI_MEMORY: CInt = 6.toCInt()

public val EAI_NONAME: CInt = 8.toCInt()

public val EAI_SERVICE: CInt = 9.toCInt()

public val EAI_SOCKTYPE: CInt = 10.toCInt()

public val EAI_SYSTEM: CInt = 11.toCInt()

public val EAI_OVERFLOW: CInt = 14.toCInt()

public val F_DUPFD: CInt = 0.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

public val SIGTRAP: CInt = 5.toCInt()

public val GLOB_APPEND: CInt = 0x0001.toCInt()

public val GLOB_DOOFFS: CInt = 0x0002.toCInt()

public val GLOB_ERR: CInt = 0x0004.toCInt()

public val GLOB_MARK: CInt = 0x0008.toCInt()

public val GLOB_NOCHECK: CInt = 0x0010.toCInt()

public val GLOB_NOSORT: CInt = 0x0020.toCInt()

public val GLOB_NOESCAPE: CInt = 0x2000.toCInt()

public val GLOB_NOSPACE: CInt = -1.toCInt()

public val GLOB_ABORTED: CInt = -2.toCInt()

public val GLOB_NOMATCH: CInt = -3.toCInt()

public val POSIX_MADV_NORMAL: CInt = 0.toCInt()

public val POSIX_MADV_RANDOM: CInt = 1.toCInt()

public val POSIX_MADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_MADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_MADV_DONTNEED: CInt = 4.toCInt()

public val PTHREAD_BARRIER_SERIAL_THREAD: CInt = -1.toCInt()

public val PTHREAD_PROCESS_PRIVATE: CInt = 0.toCInt()

public val PTHREAD_PROCESS_SHARED: CInt = 1.toCInt()

public val PTHREAD_CREATE_JOINABLE: CInt = 0.toCInt()

public val PTHREAD_CREATE_DETACHED: CInt = 1.toCInt()

public val RLIMIT_CPU: CInt = 0.toCInt()

public val RLIMIT_FSIZE: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_STACK: CInt = 3.toCInt()

public val RLIMIT_CORE: CInt = 4.toCInt()

public val RLIMIT_RSS: CInt = 5.toCInt()

public val RLIMIT_MEMLOCK: CInt = 6.toCInt()

public val RLIMIT_NPROC: CInt = 7.toCInt()

public val RLIMIT_NOFILE: CInt = 8.toCInt()

public val RLIMIT_SBSIZE: CInt = 9.toCInt()

public val RLIMIT_VMEM: CInt = 10.toCInt()

public val RLIMIT_AS: CInt = RLIMIT_VMEM

public val RLIM_INFINITY: RlimT = 0x7fffffffffffffffL

public val RUSAGE_SELF: CInt = 0.toCInt()

public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val CLOCK_REALTIME: ClockidT = 0.toCInt()

public val CLOCK_VIRTUAL: ClockidT = 1.toCInt()

public val CLOCK_PROF: ClockidT = 2.toCInt()

public val CLOCK_MONOTONIC: ClockidT = 4.toCInt()

public val CLOCK_UPTIME: ClockidT = 5.toCInt()

public val CLOCK_UPTIME_PRECISE: ClockidT = 7.toCInt()

public val CLOCK_UPTIME_FAST: ClockidT = 8.toCInt()

public val CLOCK_REALTIME_PRECISE: ClockidT = 9.toCInt()

public val CLOCK_REALTIME_FAST: ClockidT = 10.toCInt()

public val CLOCK_MONOTONIC_PRECISE: ClockidT = 11.toCInt()

public val CLOCK_MONOTONIC_FAST: ClockidT = 12.toCInt()

public val CLOCK_SECOND: ClockidT = 13.toCInt()

public val CLOCK_THREAD_CPUTIME_ID: ClockidT = 14.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: ClockidT = 15.toCInt()

public val MADV_NORMAL: CInt = 0.toCInt()

public val MADV_RANDOM: CInt = 1.toCInt()

public val MADV_SEQUENTIAL: CInt = 2.toCInt()

public val MADV_WILLNEED: CInt = 3.toCInt()

public val MADV_DONTNEED: CInt = 4.toCInt()

public val MADV_FREE: CInt = 5.toCInt()

public val MADV_NOSYNC: CInt = 6.toCInt()

public val MADV_AUTOSYNC: CInt = 7.toCInt()

public val MADV_NOCORE: CInt = 8.toCInt()

public val MADV_CORE: CInt = 9.toCInt()

public val MINCORE_INCORE: CInt = 0x1.toCInt()

public val MINCORE_REFERENCED: CInt = 0x2.toCInt()

public val MINCORE_MODIFIED: CInt = 0x4.toCInt()

public val MINCORE_REFERENCED_OTHER: CInt = 0x8.toCInt()

public val MINCORE_MODIFIED_OTHER: CInt = 0x10.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

public val AF_UNIX: CInt = AF_LOCAL

public val AF_INET: CInt = 2.toCInt()

public val AF_IMPLINK: CInt = 3.toCInt()

public val AF_PUP: CInt = 4.toCInt()

public val AF_CHAOS: CInt = 5.toCInt()

public val AF_NETBIOS: CInt = 6.toCInt()

public val AF_ISO: CInt = 7.toCInt()

public val AF_OSI: CInt = AF_ISO

public val AF_ECMA: CInt = 8.toCInt()

public val AF_DATAKIT: CInt = 9.toCInt()

public val AF_CCITT: CInt = 10.toCInt()

public val AF_SNA: CInt = 11.toCInt()

public val AF_DE_CNET: CInt = 12.toCInt()

public val AF_DLI: CInt = 13.toCInt()

public val AF_LAT: CInt = 14.toCInt()

public val AF_HYLINK: CInt = 15.toCInt()

public val AF_APPLETALK: CInt = 16.toCInt()

public val AF_ROUTE: CInt = 17.toCInt()

public val AF_LINK: CInt = 18.toCInt()

public val PSEUDO_AF_XTP: CInt = 19.toCInt()

public val AF_COIP: CInt = 20.toCInt()

public val AF_CNT: CInt = 21.toCInt()

public val PSEUDO_AF_RTIP: CInt = 22.toCInt()

public val AF_IPX: CInt = 23.toCInt()

public val AF_SIP: CInt = 24.toCInt()

public val PSEUDO_AF_PIP: CInt = 25.toCInt()

public val AF_ISDN: CInt = 26.toCInt()

public val AF_E164: CInt = AF_ISDN

public val PSEUDO_AF_KEY: CInt = 27.toCInt()

public val AF_INET6: CInt = 28.toCInt()

public val AF_NATM: CInt = 29.toCInt()

public val AF_ATM: CInt = 30.toCInt()

public val PSEUDO_AF_HDRCMPLT: CInt = 31.toCInt()

public val AF_NETGRAPH: CInt = 32.toCInt()

public val PF_UNSPEC: CInt = AF_UNSPEC

public val PF_LOCAL: CInt = AF_LOCAL

public val PF_UNIX: CInt = PF_LOCAL

public val PF_INET: CInt = AF_INET

public val PF_IMPLINK: CInt = AF_IMPLINK

public val PF_PUP: CInt = AF_PUP

public val PF_CHAOS: CInt = AF_CHAOS

public val PF_NETBIOS: CInt = AF_NETBIOS

public val PF_ISO: CInt = AF_ISO

public val PF_OSI: CInt = AF_ISO

public val PF_ECMA: CInt = AF_ECMA

public val PF_DATAKIT: CInt = AF_DATAKIT

public val PF_CCITT: CInt = AF_CCITT

public val PF_SNA: CInt = AF_SNA

public val PF_DE_CNET: CInt = AF_DE_CNET

public val PF_DLI: CInt = AF_DLI

public val PF_LAT: CInt = AF_LAT

public val PF_HYLINK: CInt = AF_HYLINK

public val PF_APPLETALK: CInt = AF_APPLETALK

public val PF_ROUTE: CInt = AF_ROUTE

public val PF_LINK: CInt = AF_LINK

public val PF_XTP: CInt = PSEUDO_AF_XTP

public val PF_COIP: CInt = AF_COIP

public val PF_CNT: CInt = AF_CNT

public val PF_SIP: CInt = AF_SIP

public val PF_IPX: CInt = AF_IPX

public val PF_RTIP: CInt = PSEUDO_AF_RTIP

public val PF_PIP: CInt = PSEUDO_AF_PIP

public val PF_ISDN: CInt = AF_ISDN

public val PF_KEY: CInt = PSEUDO_AF_KEY

public val PF_INET6: CInt = AF_INET6

public val PF_NATM: CInt = AF_NATM

public val PF_ATM: CInt = AF_ATM

public val PF_NETGRAPH: CInt = AF_NETGRAPH

public val PIOD_READ_D: CInt = 1.toCInt()

public val PIOD_WRITE_D: CInt = 2.toCInt()

public val PIOD_READ_I: CInt = 3.toCInt()

public val PIOD_WRITE_I: CInt = 4.toCInt()

public val PT_TRACE_ME: CInt = 0.toCInt()

public val PT_READ_I: CInt = 1.toCInt()

public val PT_READ_D: CInt = 2.toCInt()

public val PT_WRITE_I: CInt = 4.toCInt()

public val PT_WRITE_D: CInt = 5.toCInt()

public val PT_CONTINUE: CInt = 7.toCInt()

public val PT_KILL: CInt = 8.toCInt()

public val PT_STEP: CInt = 9.toCInt()

public val PT_ATTACH: CInt = 10.toCInt()

public val PT_DETACH: CInt = 11.toCInt()

public val PT_IO: CInt = 12.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val MSG_OOB: CInt = 0x00000001.toCInt()

public val MSG_PEEK: CInt = 0x00000002.toCInt()

public val MSG_DONTROUTE: CInt = 0x00000004.toCInt()

public val MSG_EOR: CInt = 0x00000008.toCInt()

public val MSG_TRUNC: CInt = 0x00000010.toCInt()

public val MSG_CTRUNC: CInt = 0x00000020.toCInt()

public val MSG_WAITALL: CInt = 0x00000040.toCInt()

public val MSG_DONTWAIT: CInt = 0x00000080.toCInt()

public val MSG_EOF: CInt = 0x00000100.toCInt()

public val SCM_TIMESTAMP: CInt = 0x02.toCInt()

public val SCM_CREDS: CInt = 0x03.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOCK_CLOEXEC: CInt = 0x10000000.toCInt()

public val SOCK_NONBLOCK: CInt = 0x20000000.toCInt()

public val SOCK_MAXADDRLEN: CInt = 255.toCInt()

public val IP_TTL: CInt = 4.toCInt()

public val IP_HDRINCL: CInt = 2.toCInt()

public val IP_RECVDSTADDR: CInt = 7.toCInt()

public val IP_SENDSRCADDR: CInt = IP_RECVDSTADDR

public val IP_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 13.toCInt()

public val IP_RECVIF: CInt = 20.toCInt()

public val IP_RECVTTL: CInt = 65.toCInt()

public val IPV6_RECVHOPLIMIT: CInt = 37.toCInt()

public val IPV6_JOIN_GROUP: CInt = 12.toCInt()

public val IPV6_LEAVE_GROUP: CInt = 13.toCInt()

public val IPV6_CHECKSUM: CInt = 26.toCInt()

public val IPV6_RECVPKTINFO: CInt = 36.toCInt()

public val IPV6_PKTINFO: CInt = 46.toCInt()

public val IPV6_HOPLIMIT: CInt = 47.toCInt()

public val IPV6_RECVTCLASS: CInt = 57.toCInt()

public val IPV6_TCLASS: CInt = 61.toCInt()

public val IP_ADD_SOURCE_MEMBERSHIP: CInt = 70.toCInt()

public val IP_DROP_SOURCE_MEMBERSHIP: CInt = 71.toCInt()

public val IP_BLOCK_SOURCE: CInt = 72.toCInt()

public val IP_UNBLOCK_SOURCE: CInt = 73.toCInt()

public val TCP_NOPUSH: CInt = 4.toCInt()

public val TCP_NOOPT: CInt = 8.toCInt()

public val TCP_KEEPIDLE: CInt = 256.toCInt()

public val TCP_KEEPINTVL: CInt = 512.toCInt()

public val TCP_KEEPCNT: CInt = 1024.toCInt()

public val SOL_SOCKET: CInt = 0xffff.toCInt()

public val SO_DEBUG: CInt = 0x01.toCInt()

public val SO_ACCEPTCONN: CInt = 0x0002.toCInt()

public val SO_REUSEADDR: CInt = 0x0004.toCInt()

public val SO_KEEPALIVE: CInt = 0x0008.toCInt()

public val SO_DONTROUTE: CInt = 0x0010.toCInt()

public val SO_BROADCAST: CInt = 0x0020.toCInt()

public val SO_USELOOPBACK: CInt = 0x0040.toCInt()

public val SO_LINGER: CInt = 0x0080.toCInt()

public val SO_OOBINLINE: CInt = 0x0100.toCInt()

public val SO_REUSEPORT: CInt = 0x0200.toCInt()

public val SO_TIMESTAMP: CInt = 0x0400.toCInt()

public val SO_NOSIGPIPE: CInt = 0x0800.toCInt()

public val SO_ACCEPTFILTER: CInt = 0x1000.toCInt()

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_SNDLOWAT: CInt = 0x1003.toCInt()

public val SO_RCVLOWAT: CInt = 0x1004.toCInt()

public val SO_SNDTIMEO: CInt = 0x1005.toCInt()

public val SO_RCVTIMEO: CInt = 0x1006.toCInt()

public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

public val LOCAL_PEERCRED: CInt = 1.toCInt()

// net/route.h
public val RTF_XRESOLVE: CInt = 0x200.toCInt()

public val RTF_LLINFO: CInt = 0x400.toCInt()

public val RTF_PROTO3: CInt = 0x40000.toCInt()

public val RTF_PINNED: CInt = 0x100000.toCInt()

public val RTF_LOCAL: CInt = 0x200000.toCInt()

public val RTF_BROADCAST: CInt = 0x400000.toCInt()

public val RTF_MULTICAST: CInt = 0x800000.toCInt()

public val RTM_LOCK: CInt = 0x8.toCInt()

public val RTM_RESOLVE: CInt = 0xb.toCInt()

public val RTM_NEWADDR: CInt = 0xc.toCInt()

public val RTM_DELADDR: CInt = 0xd.toCInt()

public val RTM_IFINFO: CInt = 0xe.toCInt()

public val RTM_NEWMADDR: CInt = 0xf.toCInt()

public val RTM_DELMADDR: CInt = 0x10.toCInt()

public val RTM_IFANNOUNCE: CInt = 0x11.toCInt()

public val RTM_IEEE80211: CInt = 0x12.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

public val MAP_COPY: CInt = 0x0002.toCInt()

public val MAP_RENAME: CInt = 0x0020.toCInt()

public val MAP_NORESERVE: CInt = 0x0040.toCInt()

public val MAP_HASSEMAPHORE: CInt = 0x0200.toCInt()

public val MAP_STACK: CInt = 0x0400.toCInt()

public val MAP_NOSYNC: CInt = 0x0800.toCInt()

public val MAP_NOCORE: CInt = 0x020000.toCInt()

public val IPPROTO_RAW: CInt = 255.toCInt()

public val PC_LINK_MAX: CInt = 1.toCInt()

public val PC_MAX_CANON: CInt = 2.toCInt()

public val PC_MAX_INPUT: CInt = 3.toCInt()

public val PC_NAME_MAX: CInt = 4.toCInt()

public val PC_PATH_MAX: CInt = 5.toCInt()

public val PC_PIPE_BUF: CInt = 6.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 7.toCInt()

public val PC_NO_TRUNC: CInt = 8.toCInt()

public val PC_VDISABLE: CInt = 9.toCInt()

public val PC_ALLOC_SIZE_MIN: CInt = 10.toCInt()

public val PC_FILESIZEBITS: CInt = 12.toCInt()

public val PC_REC_INCR_XFER_SIZE: CInt = 14.toCInt()

public val PC_REC_MAX_XFER_SIZE: CInt = 15.toCInt()

public val PC_REC_MIN_XFER_SIZE: CInt = 16.toCInt()

public val PC_REC_XFER_ALIGN: CInt = 17.toCInt()

public val PC_SYMLINK_MAX: CInt = 18.toCInt()

public val PC_MIN_HOLE_SIZE: CInt = 21.toCInt()

public val PC_ASYNC_IO: CInt = 53.toCInt()

public val PC_PRIO_IO: CInt = 54.toCInt()

public val PC_SYNC_IO: CInt = 55.toCInt()

public val PC_ACL_EXTENDED: CInt = 59.toCInt()

public val PC_ACL_PATH_MAX: CInt = 60.toCInt()

public val PC_CAP_PRESENT: CInt = 61.toCInt()

public val PC_INF_PRESENT: CInt = 62.toCInt()

public val PC_MAC_PRESENT: CInt = 63.toCInt()

public val SC_ARG_MAX: CInt = 1.toCInt()

public val SC_CHILD_MAX: CInt = 2.toCInt()

public val SC_CLK_TCK: CInt = 3.toCInt()

public val SC_NGROUPS_MAX: CInt = 4.toCInt()

public val SC_OPEN_MAX: CInt = 5.toCInt()

public val SC_JOB_CONTROL: CInt = 6.toCInt()

public val SC_SAVED_IDS: CInt = 7.toCInt()

public val SC_VERSION: CInt = 8.toCInt()

public val SC_BC_BASE_MAX: CInt = 9.toCInt()

public val SC_BC_DIM_MAX: CInt = 10.toCInt()

public val SC_BC_SCALE_MAX: CInt = 11.toCInt()

public val SC_BC_STRING_MAX: CInt = 12.toCInt()

public val SC_COLL_WEIGHTS_MAX: CInt = 13.toCInt()

public val SC_EXPR_NEST_MAX: CInt = 14.toCInt()

public val SC_LINE_MAX: CInt = 15.toCInt()

public val SC_RE_DUP_MAX: CInt = 16.toCInt()

public val SC_2_VERSION: CInt = 17.toCInt()

public val SC_2_C_BIND: CInt = 18.toCInt()

public val SC_2_C_DEV: CInt = 19.toCInt()

public val SC_2_CHAR_TERM: CInt = 20.toCInt()

public val SC_2_FORT_DEV: CInt = 21.toCInt()

public val SC_2_FORT_RUN: CInt = 22.toCInt()

public val SC_2_LOCALEDEF: CInt = 23.toCInt()

public val SC_2_SW_DEV: CInt = 24.toCInt()

public val SC_2_UPE: CInt = 25.toCInt()

public val SC_STREAM_MAX: CInt = 26.toCInt()

public val SC_TZNAME_MAX: CInt = 27.toCInt()

public val SC_ASYNCHRONOUS_IO: CInt = 28.toCInt()

public val SC_MAPPED_FILES: CInt = 29.toCInt()

public val SC_MEMLOCK: CInt = 30.toCInt()

public val SC_MEMLOCK_RANGE: CInt = 31.toCInt()

public val SC_MEMORY_PROTECTION: CInt = 32.toCInt()

public val SC_MESSAGE_PASSING: CInt = 33.toCInt()

public val SC_PRIORITIZED_IO: CInt = 34.toCInt()

public val SC_PRIORITY_SCHEDULING: CInt = 35.toCInt()

public val SC_REALTIME_SIGNALS: CInt = 36.toCInt()

public val SC_SEMAPHORES: CInt = 37.toCInt()

public val SC_FSYNC: CInt = 38.toCInt()

public val SC_SHARED_MEMORY_OBJECTS: CInt = 39.toCInt()

public val SC_SYNCHRONIZED_IO: CInt = 40.toCInt()

public val SC_TIMERS: CInt = 41.toCInt()

public val SC_AIO_LISTIO_MAX: CInt = 42.toCInt()

public val SC_AIO_MAX: CInt = 43.toCInt()

public val SC_AIO_PRIO_DELTA_MAX: CInt = 44.toCInt()

public val SC_DELAYTIMER_MAX: CInt = 45.toCInt()

public val SC_MQ_OPEN_MAX: CInt = 46.toCInt()

public val SC_PAGESIZE: CInt = 47.toCInt()

public val SC_PAGE_SIZE: CInt = SC_PAGESIZE

public val SC_RTSIG_MAX: CInt = 48.toCInt()

public val SC_SEM_NSEMS_MAX: CInt = 49.toCInt()

public val SC_SEM_VALUE_MAX: CInt = 50.toCInt()

public val SC_SIGQUEUE_MAX: CInt = 51.toCInt()

public val SC_TIMER_MAX: CInt = 52.toCInt()

public val SC_IOV_MAX: CInt = 56.toCInt()

public val SC_NPROCESSORS_CONF: CInt = 57.toCInt()

public val SC_2_PBS: CInt = 59.toCInt()

public val SC_2_PBS_ACCOUNTING: CInt = 60.toCInt()

public val SC_2_PBS_CHECKPOINT: CInt = 61.toCInt()

public val SC_2_PBS_LOCATE: CInt = 62.toCInt()

public val SC_2_PBS_MESSAGE: CInt = 63.toCInt()

public val SC_2_PBS_TRACK: CInt = 64.toCInt()

public val SC_ADVISORY_INFO: CInt = 65.toCInt()

public val SC_BARRIERS: CInt = 66.toCInt()

public val SC_CLOCK_SELECTION: CInt = 67.toCInt()

public val SC_CPUTIME: CInt = 68.toCInt()

public val SC_FILE_LOCKING: CInt = 69.toCInt()

public val SC_NPROCESSORS_ONLN: CInt = 58.toCInt()

public val SC_GETGR_R_SIZE_MAX: CInt = 70.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 71.toCInt()

public val SC_HOST_NAME_MAX: CInt = 72.toCInt()

public val SC_LOGIN_NAME_MAX: CInt = 73.toCInt()

public val SC_MONOTONIC_CLOCK: CInt = 74.toCInt()

public val SC_MQ_PRIO_MAX: CInt = 75.toCInt()

public val SC_READER_WRITER_LOCKS: CInt = 76.toCInt()

public val SC_REGEXP: CInt = 77.toCInt()

public val SC_SHELL: CInt = 78.toCInt()

public val SC_SPAWN: CInt = 79.toCInt()

public val SC_SPIN_LOCKS: CInt = 80.toCInt()

public val SC_SPORADIC_SERVER: CInt = 81.toCInt()

public val SC_THREAD_ATTR_STACKADDR: CInt = 82.toCInt()

public val SC_THREAD_ATTR_STACKSIZE: CInt = 83.toCInt()

public val SC_THREAD_DESTRUCTOR_ITERATIONS: CInt = 85.toCInt()

public val SC_THREAD_KEYS_MAX: CInt = 86.toCInt()

public val SC_THREAD_PRIO_INHERIT: CInt = 87.toCInt()

public val SC_THREAD_PRIO_PROTECT: CInt = 88.toCInt()

public val SC_THREAD_PRIORITY_SCHEDULING: CInt = 89.toCInt()

public val SC_THREAD_PROCESS_SHARED: CInt = 90.toCInt()

public val SC_THREAD_SAFE_FUNCTIONS: CInt = 91.toCInt()

public val SC_THREAD_SPORADIC_SERVER: CInt = 92.toCInt()

public val SC_THREAD_STACK_MIN: CInt = 93.toCInt()

public val SC_THREAD_THREADS_MAX: CInt = 94.toCInt()

public val SC_TIMEOUTS: CInt = 95.toCInt()

public val SC_THREADS: CInt = 96.toCInt()

public val SC_TRACE: CInt = 97.toCInt()

public val SC_TRACE_EVENT_FILTER: CInt = 98.toCInt()

public val SC_TRACE_INHERIT: CInt = 99.toCInt()

public val SC_TRACE_LOG: CInt = 100.toCInt()

public val SC_TTY_NAME_MAX: CInt = 101.toCInt()

public val SC_TYPED_MEMORY_OBJECTS: CInt = 102.toCInt()

public val SC_V6_ILP32_OFF32: CInt = 103.toCInt()

public val SC_V6_ILP32_OFFBIG: CInt = 104.toCInt()

public val SC_V6_LP64_OFF64: CInt = 105.toCInt()

public val SC_V6_LPBIG_OFFBIG: CInt = 106.toCInt()

public val SC_ATEXIT_MAX: CInt = 107.toCInt()

public val SC_XOPEN_CRYPT: CInt = 108.toCInt()

public val SC_XOPEN_ENH_I18N: CInt = 109.toCInt()

public val SC_XOPEN_LEGACY: CInt = 110.toCInt()

public val SC_XOPEN_REALTIME: CInt = 111.toCInt()

public val SC_XOPEN_REALTIME_THREADS: CInt = 112.toCInt()

public val SC_XOPEN_SHM: CInt = 113.toCInt()

public val SC_XOPEN_STREAMS: CInt = 114.toCInt()

public val SC_XOPEN_UNIX: CInt = 115.toCInt()

public val SC_XOPEN_VERSION: CInt = 116.toCInt()

public val SC_XOPEN_XCU_VERSION: CInt = 117.toCInt()

public val SC_IPV6: CInt = 118.toCInt()

public val SC_RAW_SOCKETS: CInt = 119.toCInt()

public val SC_SYMLOOP_MAX: CInt = 120.toCInt()

public val SC_PHYS_PAGES: CInt = 121.toCInt()

public val CS_PATH: CInt = 1.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 1.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 2.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 3.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_ERRORCHECK

public val SCHED_FIFO: CInt = 1.toCInt()

public val SCHED_OTHER: CInt = 2.toCInt()

public val SCHED_RR: CInt = 3.toCInt()

public val FD_SETSIZE: Usize = 1024u.toUsize()

public val ST_NOSUID: CUlong = 2u.toCUlong()

public val NI_MAXHOST: SizeT = 1025u.toUsize()

public val XUCRED_VERSION: CUint = 0u.toCUint()

public val RTLD_LOCAL: CInt = 0.toCInt()

public val RTLD_NODELETE: CInt = 0x1000.toCInt()

public val RTLD_NOLOAD: CInt = 0x2000.toCInt()

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val LOG_NTP: CInt = 12.toCInt() shl 3

public val LOG_SECURITY: CInt = 13.toCInt() shl 3

public val LOG_CONSOLE: CInt = 14.toCInt() shl 3

public val LOG_NFACILITIES: CInt = 24.toCInt()

public val TIOCEXCL: CUlong = 0x2000740du.toCUlong()

public val TIOCNXCL: CUlong = 0x2000740eu.toCUlong()

public val TIOCFLUSH: CUlong = 0x80047410u.toCUlong()

public val TIOCGETA: CUlong = 0x402c7413u.toCUlong()

public val TIOCSETA: CUlong = 0x802c7414u.toCUlong()

public val TIOCSETAW: CUlong = 0x802c7415u.toCUlong()

public val TIOCSETAF: CUlong = 0x802c7416u.toCUlong()

public val TIOCGETD: CUlong = 0x4004741au.toCUlong()

public val TIOCSETD: CUlong = 0x8004741bu.toCUlong()

public val TIOCGDRAINWAIT: CUlong = 0x40047456u.toCUlong()

public val TIOCSDRAINWAIT: CUlong = 0x80047457u.toCUlong()

public val TIOCMGDTRWAIT: CUlong = 0x4004745au.toCUlong()

public val TIOCMSDTRWAIT: CUlong = 0x8004745bu.toCUlong()

public val TIOCDRAIN: CUlong = 0x2000745eu.toCUlong()

public val TIOCEXT: CUlong = 0x80047460u.toCUlong()

public val TIOCSCTTY: CUlong = 0x20007461u.toCUlong()

public val TIOCCONS: CUlong = 0x80047462u.toCUlong()

public val TIOCGSID: CUlong = 0x40047463u.toCUlong()

public val TIOCSTAT: CUlong = 0x20007465u.toCUlong()

public val TIOCUCNTL: CUlong = 0x80047466u.toCUlong()

public val TIOCSWINSZ: CUlong = 0x80087467u.toCUlong()

public val TIOCGWINSZ: CUlong = 0x40087468u.toCUlong()

public val TIOCMGET: CUlong = 0x4004746au.toCUlong()

public val TIOCM_LE: CInt = 0x1.toCInt()

public val TIOCM_DTR: CInt = 0x2.toCInt()

public val TIOCM_RTS: CInt = 0x4.toCInt()

public val TIOCM_ST: CInt = 0x8.toCInt()

public val TIOCM_SR: CInt = 0x10.toCInt()

public val TIOCM_CTS: CInt = 0x20.toCInt()

public val TIOCM_RI: CInt = 0x80.toCInt()

public val TIOCM_DSR: CInt = 0x100.toCInt()

public val TIOCM_CD: CInt = 0x40.toCInt()

public val TIOCM_CAR: CInt = 0x40.toCInt()

public val TIOCM_RNG: CInt = 0x80.toCInt()

public val TIOCMBIC: CUlong = 0x8004746bu.toCUlong()

public val TIOCMBIS: CUlong = 0x8004746cu.toCUlong()

public val TIOCMSET: CUlong = 0x8004746du.toCUlong()

public val TIOCSTART: CUlong = 0x2000746eu.toCUlong()

public val TIOCSTOP: CUlong = 0x2000746fu.toCUlong()

public val TIOCPKT: CUlong = 0x80047470u.toCUlong()

public val TIOCPKT_DATA: CInt = 0x0.toCInt()

public val TIOCPKT_FLUSHREAD: CInt = 0x1.toCInt()

public val TIOCPKT_FLUSHWRITE: CInt = 0x2.toCInt()

public val TIOCPKT_STOP: CInt = 0x4.toCInt()

public val TIOCPKT_START: CInt = 0x8.toCInt()

public val TIOCPKT_NOSTOP: CInt = 0x10.toCInt()

public val TIOCPKT_DOSTOP: CInt = 0x20.toCInt()

public val TIOCPKT_IOCTL: CInt = 0x40.toCInt()

public val TIOCNOTTY: CUlong = 0x20007471u.toCUlong()

public val TIOCSTI: CUlong = 0x80017472u.toCUlong()

public val TIOCOUTQ: CUlong = 0x40047473u.toCUlong()

public val TIOCSPGRP: CUlong = 0x80047476u.toCUlong()

public val TIOCGPGRP: CUlong = 0x40047477u.toCUlong()

public val TIOCCDTR: CUlong = 0x20007478u.toCUlong()

public val TIOCSDTR: CUlong = 0x20007479u.toCUlong()

public val TTYDISC: CInt = 0x0.toCInt()

public val SLIPDISC: CInt = 0x4.toCInt()

public val PPPDISC: CInt = 0x5.toCInt()

public val NETGRAPHDISC: CInt = 0x6.toCInt()

public val BIOCGRSIG: CUlong = 0x40044272u.toCUlong()

public val BIOCSRSIG: CUlong = 0x80044273u.toCUlong()

public val BIOCSDLT: CUlong = 0x80044278u.toCUlong()

public val BIOCGSEESENT: CUlong = 0x40044276u.toCUlong()

public val BIOCSSEESENT: CUlong = 0x80044277u.toCUlong()

// link.h
public val BIOCGDLTLIST: CUlong = 0xc0104279u.toCUlong()

public val BIOCSETF: CUlong = 0x80104267u.toCUlong()

public val FIODTYPE: CUlong = 0x4004667au.toCUlong()

public val FIOGETLBA: CUlong = 0x40046679u.toCUlong()

public val B0: SpeedT = 0u.toCUint()

public val B50: SpeedT = 50u.toCUint()

public val B75: SpeedT = 75u.toCUint()

public val B110: SpeedT = 110u.toCUint()

public val B134: SpeedT = 134u.toCUint()

public val B150: SpeedT = 150u.toCUint()

public val B200: SpeedT = 200u.toCUint()

public val B300: SpeedT = 300u.toCUint()

public val B600: SpeedT = 600u.toCUint()

public val B1200: SpeedT = 1200u.toCUint()

public val B1800: SpeedT = 1800u.toCUint()

public val B2400: SpeedT = 2400u.toCUint()

public val B4800: SpeedT = 4800u.toCUint()

public val B9600: SpeedT = 9600u.toCUint()

public val B19200: SpeedT = 19200u.toCUint()

public val B38400: SpeedT = 38400u.toCUint()

public val B7200: SpeedT = 7200u.toCUint()

public val B14400: SpeedT = 14400u.toCUint()

public val B28800: SpeedT = 28800u.toCUint()

public val B57600: SpeedT = 57600u.toCUint()

public val B76800: SpeedT = 76800u.toCUint()

public val B115200: SpeedT = 115200u.toCUint()

public val B230400: SpeedT = 230400u.toCUint()

public val EXTA: SpeedT = 19200u.toCUint()

public val EXTB: SpeedT = 38400u.toCUint()

public val CRTSCTS: TcflagT = 0x00030000u.toCUint()

public val CCTS_OFLOW: TcflagT = 0x00010000u.toCUint()

public val CRTS_IFLOW: TcflagT = 0x00020000u.toCUint()

public val CDTR_IFLOW: TcflagT = 0x00040000u.toCUint()

public val CDSR_OFLOW: TcflagT = 0x00080000u.toCUint()

public val CCAR_OFLOW: TcflagT = 0x00100000u.toCUint()

public val VERASE2: Usize = 7u.toUsize()

public val OCRNL: TcflagT = 0x10u.toCUint()

public val ONOCR: TcflagT = 0x20u.toCUint()

public val ONLRET: TcflagT = 0x40u.toCUint()

public val CMGROUP_MAX: Usize = 16u.toUsize()

public val EUI64_LEN: Usize = 8u.toUsize()

// Non-public helper constant
public val SIZEOF_LONG: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG)

// https://github.com/freebsd/freebsd/blob/HEAD/sys/net/bpf.h
public val BPF_ALIGNMENT: Usize = SIZEOF_LONG

// Values for rtprio struct (prio field) and syscall (function argument)
public val RTP_PRIO_MIN: CUshort = 0u.toCUshort()

public val RTP_PRIO_MAX: CUshort = 31u.toCUshort()

public val RTP_LOOKUP: CInt = 0.toCInt()

public val RTP_SET: CInt = 1.toCInt()

// Flags for chflags(2)
public val UF_SETTABLE: CUlong = 0x0000ffffu.toCUlong()

public val UF_NODUMP: CUlong = 0x00000001u.toCUlong()

public val UF_IMMUTABLE: CUlong = 0x00000002u.toCUlong()

public val UF_APPEND: CUlong = 0x00000004u.toCUlong()

public val UF_OPAQUE: CUlong = 0x00000008u.toCUlong()

public val UF_NOUNLINK: CUlong = 0x00000010u.toCUlong()

public val SF_SETTABLE: CUlong = 0xffff0000u.toCUlong()

public val SF_ARCHIVED: CUlong = 0x00010000u.toCUlong()

public val SF_IMMUTABLE: CUlong = 0x00020000u.toCUlong()

public val SF_APPEND: CUlong = 0x00040000u.toCUlong()

public val SF_NOUNLINK: CUlong = 0x00100000u.toCUlong()

public val TIMER_ABSTIME: CInt = 1.toCInt()

// <sys/timex.h>
public val NTP_API: CInt = 4.toCInt()

public val MAXPHASE: CLong = 500000000.toCLong()

public val MAXFREQ: CLong = 500000.toCLong()

public val MINSEC: CInt = 256.toCInt()

public val MAXSEC: CInt = 2048.toCInt()

public val NANOSECOND: CLong = 1000000000.toCLong()

public val SCALE_PPM: CInt = 65.toCInt()

public val MAXTC: CInt = 10.toCInt()

public val MOD_OFFSET: CUint = 0x0001u.toCUint()

public val MOD_FREQUENCY: CUint = 0x0002u.toCUint()

public val MOD_MAXERROR: CUint = 0x0004u.toCUint()

public val MOD_ESTERROR: CUint = 0x0008u.toCUint()

public val MOD_STATUS: CUint = 0x0010u.toCUint()

public val MOD_TIMECONST: CUint = 0x0020u.toCUint()

public val MOD_PPSMAX: CUint = 0x0040u.toCUint()

public val MOD_TAI: CUint = 0x0080u.toCUint()

public val MOD_MICRO: CUint = 0x1000u.toCUint()

public val MOD_NANO: CUint = 0x2000u.toCUint()

public val MOD_CLKB: CUint = 0x4000u.toCUint()

public val MOD_CLKA: CUint = 0x8000u.toCUint()

public val STA_PLL: CInt = 0x0001.toCInt()

public val STA_PPSFREQ: CInt = 0x0002.toCInt()

public val STA_PPSTIME: CInt = 0x0004.toCInt()

public val STA_FLL: CInt = 0x0008.toCInt()

public val STA_INS: CInt = 0x0010.toCInt()

public val STA_DEL: CInt = 0x0020.toCInt()

public val STA_UNSYNC: CInt = 0x0040.toCInt()

public val STA_FREQHOLD: CInt = 0x0080.toCInt()

public val STA_PPSSIGNAL: CInt = 0x0100.toCInt()

public val STA_PPSJITTER: CInt = 0x0200.toCInt()

public val STA_PPSWANDER: CInt = 0x0400.toCInt()

public val STA_PPSERROR: CInt = 0x0800.toCInt()

public val STA_CLOCKERR: CInt = 0x1000.toCInt()

public val STA_NANO: CInt = 0x2000.toCInt()

public val STA_MODE: CInt = 0x4000.toCInt()

public val STA_CLK: CInt = 0x8000.toCInt()

public val STA_RONLY: CInt = STA_PPSSIGNAL or STA_PPSJITTER or STA_PPSWANDER or STA_PPSERROR or STA_CLOCKERR or STA_NANO or STA_MODE or STA_CLK

public val TIME_OK: CInt = 0.toCInt()

public val TIME_INS: CInt = 1.toCInt()

public val TIME_DEL: CInt = 2.toCInt()

public val TIME_OOP: CInt = 3.toCInt()

public val TIME_WAIT: CInt = 4.toCInt()

public val TIME_ERROR: CInt = 5.toCInt()

public val REG_ENOSYS: CInt = -1.toCInt()

public val REG_ILLSEQ: CInt = 17.toCInt()

public val IPC_PRIVATE: KeyT = 0.toCLong()

public val IPC_CREAT: CInt = 512.toCInt()

public val IPC_EXCL: CInt = 1024.toCInt()

public val IPC_NOWAIT: CInt = 2048.toCInt()

public val IPC_RMID: CInt = 0.toCInt()

public val IPC_SET: CInt = 1.toCInt()

public val IPC_STAT: CInt = 2.toCInt()

public val IPC_R: CInt = 256.toCInt()

public val IPC_W: CInt = 128.toCInt()

public val IPC_M: CInt = 4096.toCInt()

public val SHM_RDONLY: CInt = 4096.toCInt()

public val SHM_RND: CInt = 8192.toCInt()

public val SHM_R: CInt = 256.toCInt()

public val SHM_W: CInt = 128.toCInt()

public val KENV_GET: CInt = 0.toCInt()

public val KENV_SET: CInt = 1.toCInt()

public val KENV_UNSET: CInt = 2.toCInt()

public val KENV_DUMP: CInt = 3.toCInt()

public val KENV_MNAMELEN: CInt = 128.toCInt()

public val KENV_MVALLEN: CInt = 128.toCInt()

public val RB_ASKNAME: CInt = 0x001.toCInt()

public val RB_SINGLE: CInt = 0x002.toCInt()

public val RB_NOSYNC: CInt = 0x004.toCInt()

public val RB_HALT: CInt = 0x008.toCInt()

public val RB_INITNAME: CInt = 0x010.toCInt()

public val RB_DFLTROOT: CInt = 0x020.toCInt()

public val RB_KDB: CInt = 0x040.toCInt()

public val RB_RDONLY: CInt = 0x080.toCInt()

public val RB_DUMP: CInt = 0x100.toCInt()

public val RB_MINIROOT: CInt = 0x200.toCInt()

public val RB_VERBOSE: CInt = 0x800.toCInt()

public val RB_SERIAL: CInt = 0x1000.toCInt()

public val RB_CDROM: CInt = 0x2000.toCInt()

public val RB_POWEROFF: CInt = 0x4000.toCInt()

public val RB_GDB: CInt = 0x8000.toCInt()

public val RB_MUTE: CInt = 0x10000.toCInt()

public val RB_SELFTEST: CInt = 0x20000.toCInt()

// For getrandom()
public val GRND_NONBLOCK: CUint = 0x1u.toCUint()

public val GRND_RANDOM: CUint = 0x2u.toCUint()

public val GRND_INSECURE: CUint = 0x4u.toCUint()

// DIFF(main): changed to `cShort` in f62eb023ab
public val POSIX_SPAWN_RESETIDS: CInt = 0x01.toCInt()

public val POSIX_SPAWN_SETPGROUP: CInt = 0x02.toCInt()

public val POSIX_SPAWN_SETSCHEDPARAM: CInt = 0x04.toCInt()

public val POSIX_SPAWN_SETSCHEDULER: CInt = 0x08.toCInt()

public val POSIX_SPAWN_SETSIGDEF: CInt = 0x10.toCInt()

public val POSIX_SPAWN_SETSIGMASK: CInt = 0x20.toCInt()

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT = MutPtr(0L)

public val PTHREAD_COND_INITIALIZER: PthreadCondT = MutPtr(0L)

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT = MutPtr(0L)

public val SEM_FAILED: MutPtr = MutPtr(0L)
