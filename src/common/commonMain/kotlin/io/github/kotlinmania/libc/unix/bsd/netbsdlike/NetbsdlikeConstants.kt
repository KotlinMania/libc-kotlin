package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public val D_T_FMT: NlItem = 0.toCLong()

public val D_FMT: NlItem = 1.toCLong()

public val T_FMT: NlItem = 2.toCLong()

public val T_FMT_AMPM: NlItem = 3.toCLong()

public val AM_STR: NlItem = 4.toCLong()

public val PM_STR: NlItem = 5.toCLong()

public val DAY_1: NlItem = 6.toCLong()

public val DAY_2: NlItem = 7.toCLong()

public val DAY_3: NlItem = 8.toCLong()

public val DAY_4: NlItem = 9.toCLong()

public val DAY_5: NlItem = 10.toCLong()

public val DAY_6: NlItem = 11.toCLong()

public val DAY_7: NlItem = 12.toCLong()

public val ABDAY_1: NlItem = 13.toCLong()

public val ABDAY_2: NlItem = 14.toCLong()

public val ABDAY_3: NlItem = 15.toCLong()

public val ABDAY_4: NlItem = 16.toCLong()

public val ABDAY_5: NlItem = 17.toCLong()

public val ABDAY_6: NlItem = 18.toCLong()

public val ABDAY_7: NlItem = 19.toCLong()

public val MON_1: NlItem = 20.toCLong()

public val MON_2: NlItem = 21.toCLong()

public val MON_3: NlItem = 22.toCLong()

public val MON_4: NlItem = 23.toCLong()

public val MON_5: NlItem = 24.toCLong()

public val MON_6: NlItem = 25.toCLong()

public val MON_7: NlItem = 26.toCLong()

public val MON_8: NlItem = 27.toCLong()

public val MON_9: NlItem = 28.toCLong()

public val MON_10: NlItem = 29.toCLong()

public val MON_11: NlItem = 30.toCLong()

public val MON_12: NlItem = 31.toCLong()

public val ABMON_1: NlItem = 32.toCLong()

public val ABMON_2: NlItem = 33.toCLong()

public val ABMON_3: NlItem = 34.toCLong()

public val ABMON_4: NlItem = 35.toCLong()

public val ABMON_5: NlItem = 36.toCLong()

public val ABMON_6: NlItem = 37.toCLong()

public val ABMON_7: NlItem = 38.toCLong()

public val ABMON_8: NlItem = 39.toCLong()

public val ABMON_9: NlItem = 40.toCLong()

public val ABMON_10: NlItem = 41.toCLong()

public val ABMON_11: NlItem = 42.toCLong()

public val ABMON_12: NlItem = 43.toCLong()

public val RADIXCHAR: NlItem = 44.toCLong()

public val THOUSEP: NlItem = 45.toCLong()

public val YESSTR: NlItem = 46.toCLong()

public val YESEXPR: NlItem = 47.toCLong()

public val NOSTR: NlItem = 48.toCLong()

public val NOEXPR: NlItem = 49.toCLong()

public val CRNCYSTR: NlItem = 50.toCLong()

public val CODESET: NlItem = 51.toCLong()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val RAND_MAX: CInt = 2147483647.toCInt()

public val EOF: CInt = -1.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val IOFBF: CInt = 0.toCInt()

public val IONBF: CInt = 2.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val BUFSIZ: CUint = 1024u.toCUint()

public val FOPEN_MAX: CUint = 20u.toCUint()

public val FILENAME_MAX: CUint = 1024u.toCUint()

public val L_TMPNAM: CUint = 1024u.toCUint()

public val O_NOCTTY: CInt = 32768.toCInt()

public val S_IFIFO: ModeT = 4096u

public val S_IFCHR: ModeT = 8192u

public val S_IFBLK: ModeT = 24576u

public val S_IFDIR: ModeT = 16384u

public val S_IFREG: ModeT = 32768u

public val S_IFLNK: ModeT = 40960u

public val S_IFSOCK: ModeT = 49152u

public val S_IFMT: ModeT = 61440u

public val S_IEXEC: ModeT = 64u

public val S_IWRITE: ModeT = 128u

public val S_IREAD: ModeT = 256u

public val S_IRWXU: ModeT = 448u

public val S_IXUSR: ModeT = 64u

public val S_IWUSR: ModeT = 128u

public val S_IRUSR: ModeT = 256u

public val S_IRWXG: ModeT = 56u

public val S_IXGRP: ModeT = 8u

public val S_IWGRP: ModeT = 16u

public val S_IRGRP: ModeT = 32u

public val S_IRWXO: ModeT = 7u

public val S_IXOTH: ModeT = 1u

public val S_IWOTH: ModeT = 2u

public val S_IROTH: ModeT = 4u

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val F_LOCK: CInt = 1.toCInt()

public val F_TEST: CInt = 3.toCInt()

public val F_TLOCK: CInt = 2.toCInt()

public val F_ULOCK: CInt = 0.toCInt()

public val F_GETLK: CInt = 7.toCInt()

public val F_SETLK: CInt = 8.toCInt()

public val F_SETLKW: CInt = 9.toCInt()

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

public val IPC_CREAT: CInt = 512.toCInt()

public val IPC_EXCL: CInt = 1024.toCInt()

public val IPC_NOWAIT: CInt = 2048.toCInt()

public val IPC_PRIVATE: KeyT = 0.toCLong()

public val IPC_RMID: CInt = 0.toCInt()

public val IPC_SET: CInt = 1.toCInt()

public val IPC_STAT: CInt = 2.toCInt()

public val IPC_R: CInt = 256.toCInt()

public val IPC_W: CInt = 128.toCInt()

public val IPC_M: CInt = 4096.toCInt()

public val SHM_R: CInt = IPC_R

public val SHM_W: CInt = IPC_W

public val MCL_CURRENT: CInt = 0x0001.toCInt()

public val MCL_FUTURE: CInt = 0x0002.toCInt()

public val MS_ASYNC: CInt = 0x0001.toCInt()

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

public val GLOB_NOESCAPE: CInt = 0x1000.toCInt()

public val GLOB_NOSPACE: CInt = -1.toCInt()

public val GLOB_ABORTED: CInt = -2.toCInt()

public val GLOB_NOMATCH: CInt = -3.toCInt()

public val GLOB_NOSYS: CInt = -4.toCInt()

public val POSIX_MADV_NORMAL: CInt = 0.toCInt()

public val POSIX_MADV_RANDOM: CInt = 1.toCInt()

public val POSIX_MADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_MADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_MADV_DONTNEED: CInt = 4.toCInt()

// DIFF(main): changed to `cShort` in f62eb023ab
public val POSIX_SPAWN_RESETIDS: CInt = 0x01.toCInt()

public val POSIX_SPAWN_SETPGROUP: CInt = 0x02.toCInt()

public val POSIX_SPAWN_SETSCHEDPARAM: CInt = 0x04.toCInt()

public val POSIX_SPAWN_SETSCHEDULER: CInt = 0x08.toCInt()

public val POSIX_SPAWN_SETSIGDEF: CInt = 0x10.toCInt()

public val POSIX_SPAWN_SETSIGMASK: CInt = 0x20.toCInt()

public val PTHREAD_CREATE_JOINABLE: CInt = 0.toCInt()

public val PTHREAD_CREATE_DETACHED: CInt = 1.toCInt()

public val PIOD_READ_D: CInt = 1.toCInt()

public val PIOD_WRITE_D: CInt = 2.toCInt()

public val PIOD_READ_I: CInt = 3.toCInt()

public val PIOD_WRITE_I: CInt = 4.toCInt()

public val PIOD_READ_AUXV: CInt = 5.toCInt()

public val PT_TRACE_ME: CInt = 0.toCInt()

public val PT_READ_I: CInt = 1.toCInt()

public val PT_READ_D: CInt = 2.toCInt()

public val PT_WRITE_I: CInt = 4.toCInt()

public val PT_WRITE_D: CInt = 5.toCInt()

public val PT_CONTINUE: CInt = 7.toCInt()

public val PT_KILL: CInt = 8.toCInt()

public val PT_ATTACH: CInt = 9.toCInt()

public val PT_DETACH: CInt = 10.toCInt()

public val PT_IO: CInt = 11.toCInt()

// http://man.openbsd.org/OpenBSD-current/man2/clockGetres.2
// The man page says clockGettime(3) can accept various values as clockidT but
// http://fxr.watson.org/fxr/source/kern/kernTime.c?v=OPENBSD;im=excerpts#L161
// the implementation rejects anything other than the below two
//
// http://netbsd.gw.com/cgi-bin/man-cgi?clockGettime
// https://github.com/jsonn/src/blob/HEAD/sys/kern/subrTime.c#L222
// Basically the same goes for NetBSD
public val CLOCK_REALTIME: ClockidT = 0.toCInt()

public val CLOCK_MONOTONIC: ClockidT = 3.toCInt()

public val RLIMIT_CPU: CInt = 0.toCInt()

public val RLIMIT_FSIZE: CInt = 1.toCInt()

public val RLIMIT_DATA: CInt = 2.toCInt()

public val RLIMIT_STACK: CInt = 3.toCInt()

public val RLIMIT_CORE: CInt = 4.toCInt()

public val RLIMIT_RSS: CInt = 5.toCInt()

public val RLIMIT_MEMLOCK: CInt = 6.toCInt()

public val RLIMIT_NPROC: CInt = 7.toCInt()

public val RLIMIT_NOFILE: CInt = 8.toCInt()

public val RLIM_INFINITY: RlimT = 0x7fffffffffffffffuL

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY

public val RUSAGE_SELF: CInt = 0.toCInt()

public val RUSAGE_CHILDREN: CInt = -1.toCInt()

public val MADV_NORMAL: CInt = 0.toCInt()

public val MADV_RANDOM: CInt = 1.toCInt()

public val MADV_SEQUENTIAL: CInt = 2.toCInt()

public val MADV_WILLNEED: CInt = 3.toCInt()

public val MADV_DONTNEED: CInt = 4.toCInt()

public val MADV_FREE: CInt = 6.toCInt()

// sys/fstypes.h in NetBSD, or sys/mount.h in OpenBSD
public val MNT_NODEV: CInt = 0x00000010.toCInt()

public val MNT_LOCAL: CInt = 0x00001000.toCInt()

public val MNT_QUOTA: CInt = 0x00002000.toCInt()

// sys/ioccom.h in NetBSD and OpenBSD
public val IOCPARM_MASK: UInt = 0x1fffu

public val IOC_VOID: CUlong = 0x20000000u.toCUlong()

public val IOC_OUT: CUlong = 0x40000000u.toCUlong()

public val IOC_IN: CUlong = 0x80000000u.toCUlong()

public val IOC_INOUT: CUlong = IOC_IN or IOC_OUT

public val IOC_DIRMASK: CUlong = 0xe0000000u.toCUlong()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

public val AF_UNIX: CInt = AF_LOCAL

public val AF_INET: CInt = 2.toCInt()

public val AF_IMPLINK: CInt = 3.toCInt()

public val AF_PUP: CInt = 4.toCInt()

public val AF_CHAOS: CInt = 5.toCInt()

public val AF_NS: CInt = 6.toCInt()

public val AF_ISO: CInt = 7.toCInt()

public val AF_OSI: CInt = AF_ISO

public val AF_DATAKIT: CInt = 9.toCInt()

public val AF_CCITT: CInt = 10.toCInt()

public val AF_SNA: CInt = 11.toCInt()

public val AF_DE_CNET: CInt = 12.toCInt()

public val AF_DLI: CInt = 13.toCInt()

public val AF_LAT: CInt = 14.toCInt()

public val AF_HYLINK: CInt = 15.toCInt()

public val AF_APPLETALK: CInt = 16.toCInt()

public val AF_LINK: CInt = 18.toCInt()

public val PSEUDO_AF_XTP: CInt = 19.toCInt()

public val AF_COIP: CInt = 20.toCInt()

public val AF_CNT: CInt = 21.toCInt()

public val PSEUDO_AF_RTIP: CInt = 22.toCInt()

public val AF_IPX: CInt = 23.toCInt()

public val AF_INET6: CInt = 24.toCInt()

public val PSEUDO_AF_PIP: CInt = 25.toCInt()

public val AF_ISDN: CInt = 26.toCInt()

public val AF_E164: CInt = AF_ISDN

public val AF_NATM: CInt = 27.toCInt()

public val PF_UNSPEC: CInt = AF_UNSPEC

public val PF_LOCAL: CInt = AF_LOCAL

public val PF_UNIX: CInt = PF_LOCAL

public val PF_INET: CInt = AF_INET

public val PF_IMPLINK: CInt = AF_IMPLINK

public val PF_PUP: CInt = AF_PUP

public val PF_CHAOS: CInt = AF_CHAOS

public val PF_NS: CInt = AF_NS

public val PF_ISO: CInt = AF_ISO

public val PF_OSI: CInt = AF_ISO

public val PF_DATAKIT: CInt = AF_DATAKIT

public val PF_CCITT: CInt = AF_CCITT

public val PF_SNA: CInt = AF_SNA

public val PF_DE_CNET: CInt = AF_DE_CNET

public val PF_DLI: CInt = AF_DLI

public val PF_LAT: CInt = AF_LAT

public val PF_HYLINK: CInt = AF_HYLINK

public val PF_APPLETALK: CInt = AF_APPLETALK

public val PF_LINK: CInt = AF_LINK

public val PF_XTP: CInt = PSEUDO_AF_XTP

public val PF_COIP: CInt = AF_COIP

public val PF_CNT: CInt = AF_CNT

public val PF_IPX: CInt = AF_IPX

public val PF_INET6: CInt = AF_INET6

public val PF_RTIP: CInt = PSEUDO_AF_RTIP

public val PF_PIP: CInt = PSEUDO_AF_PIP

public val PF_ISDN: CInt = AF_ISDN

public val PF_NATM: CInt = AF_NATM

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val IP_TTL: CInt = 4.toCInt()

public val IP_HDRINCL: CInt = 2.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 13.toCInt()

public val IPV6_RECVPKTINFO: CInt = 36.toCInt()

public val IPV6_PKTINFO: CInt = 46.toCInt()

public val IPV6_RECVTCLASS: CInt = 57.toCInt()

public val IPV6_TCLASS: CInt = 61.toCInt()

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

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_SNDLOWAT: CInt = 0x1003.toCInt()

public val SO_RCVLOWAT: CInt = 0x1004.toCInt()

public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val MSG_OOB: CInt = 0x1.toCInt()

public val MSG_PEEK: CInt = 0x2.toCInt()

public val MSG_DONTROUTE: CInt = 0x4.toCInt()

public val MSG_EOR: CInt = 0x8.toCInt()

public val MSG_TRUNC: CInt = 0x10.toCInt()

public val MSG_CTRUNC: CInt = 0x20.toCInt()

public val MSG_WAITALL: CInt = 0x40.toCInt()

public val MSG_DONTWAIT: CInt = 0x80.toCInt()

public val MSG_BCAST: CInt = 0x100.toCInt()

public val MSG_MCAST: CInt = 0x200.toCInt()

public val MSG_NOSIGNAL: CInt = 0x400.toCInt()

public val MSG_CMSG_CLOEXEC: CInt = 0x800.toCInt()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val LOCK_SH: CInt = 1.toCInt()

public val LOCK_EX: CInt = 2.toCInt()

public val LOCK_NB: CInt = 4.toCInt()

public val LOCK_UN: CInt = 8.toCInt()

public val IPPROTO_RAW: CInt = 255.toCInt()

public val SC_ARG_MAX: CInt = 1.toCInt()

public val SC_CHILD_MAX: CInt = 2.toCInt()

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

public val SC_PAGESIZE: CInt = 28.toCInt()

public val SC_PAGE_SIZE: CInt = SC_PAGESIZE

public val SC_FSYNC: CInt = 29.toCInt()

public val SC_XOPEN_SHM: CInt = 30.toCInt()

public val Q_GETQUOTA: CInt = 0x300.toCInt()

public val Q_SETQUOTA: CInt = 0x400.toCInt()

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val LOG_NFACILITIES: CInt = 24.toCInt()

public val HW_NCPU: CInt = 3.toCInt()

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

public val CRTSCTS: TcflagT = 0x00010000u.toCUint()

public val CRTS_IFLOW: TcflagT = CRTSCTS

public val CCTS_OFLOW: TcflagT = CRTSCTS

public val OCRNL: TcflagT = 0x10u.toCUint()

public val TIOCEXCL: CUlong = 0x2000740du.toCUlong()

public val TIOCNXCL: CUlong = 0x2000740eu.toCUlong()

public val TIOCFLUSH: CUlong = 0x80047410u.toCUlong()

public val TIOCGETA: CUlong = 0x402c7413u.toCUlong()

public val TIOCSETA: CUlong = 0x802c7414u.toCUlong()

public val TIOCSETAW: CUlong = 0x802c7415u.toCUlong()

public val TIOCSETAF: CUlong = 0x802c7416u.toCUlong()

public val TIOCGETD: CUlong = 0x4004741au.toCUlong()

public val TIOCSETD: CUlong = 0x8004741bu.toCUlong()

public val TIOCMGET: CUlong = 0x4004746au.toCUlong()

public val TIOCMBIC: CUlong = 0x8004746bu.toCUlong()

public val TIOCMBIS: CUlong = 0x8004746cu.toCUlong()

public val TIOCMSET: CUlong = 0x8004746du.toCUlong()

public val TIOCSTART: CUlong = 0x2000746eu.toCUlong()

public val TIOCSTOP: CUlong = 0x2000746fu.toCUlong()

public val TIOCSCTTY: CUlong = 0x20007461u.toCUlong()

public val TIOCGWINSZ: CUlong = 0x40087468u.toCUlong()

public val TIOCSWINSZ: CUlong = 0x80087467u.toCUlong()

public val TIOCM_LE: CInt = 1.toCInt()

public val TIOCM_DTR: CInt = 2.toCInt()

public val TIOCM_RTS: CInt = 4.toCInt()

public val TIOCM_ST: CInt = 8.toCInt()

public val TIOCM_SR: CInt = 16.toCInt()

public val TIOCM_CTS: CInt = 32.toCInt()

public val TIOCM_CAR: CInt = 64.toCInt()

public val TIOCM_RNG: CInt = 128.toCInt()

public val TIOCM_DSR: CInt = 256.toCInt()

public val TIOCM_CD: CInt = TIOCM_CAR

public val TIOCM_RI: CInt = TIOCM_RNG

public val TIMER_ABSTIME: CInt = 1.toCInt()

// sys/reboot.h
public val RB_AUTOBOOT: CInt = 0.toCInt()

public val TCP_INFO: CInt = 9.toCInt()

public val SEM_FAILED: MutPtr = MutPtr(0L)
