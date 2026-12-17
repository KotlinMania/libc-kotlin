package io.github.kotlinmania.libc.unix.bsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.bsd.apple.TcflagT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public val LC_ALL: CInt = 0.toCInt()

public val LC_COLLATE: CInt = 1.toCInt()

public val LC_CTYPE: CInt = 2.toCInt()

public val LC_MONETARY: CInt = 3.toCInt()

public val LC_NUMERIC: CInt = 4.toCInt()

public val LC_TIME: CInt = 5.toCInt()

public val LC_MESSAGES: CInt = 6.toCInt()

public val FIOCLEX: CUlong = 0x20006601u.toCUlong()

public val FIONCLEX: CUlong = 0x20006602u.toCUlong()

public val FIONREAD: CUlong = 0x4004667fu.toCUlong()

public val FIONBIO: CUlong = 0x8004667eu.toCUlong()

public val FIOASYNC: CUlong = 0x8004667du.toCUlong()

public val FIOSETOWN: CUlong = 0x8004667cu.toCUlong()

public val FIOGETOWN: CUlong = 0x4004667bu.toCUlong()

public val PATH_MAX: CInt = 1024.toCInt()

public val MAXPATHLEN: CInt = PATH_MAX

public val IOV_MAX: CInt = 1024.toCInt()

public val SA_ONSTACK: CInt = 0x0001.toCInt()

public val SA_SIGINFO: CInt = 0x0040.toCInt()

public val SA_RESTART: CInt = 0x0002.toCInt()

public val SA_RESETHAND: CInt = 0x0004.toCInt()

public val SA_NOCLDSTOP: CInt = 0x0008.toCInt()

public val SA_NODEFER: CInt = 0x0010.toCInt()

public val SA_NOCLDWAIT: CInt = 0x0020.toCInt()

public val SS_ONSTACK: CInt = 1.toCInt()

public val SS_DISABLE: CInt = 4.toCInt()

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

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGINFO: CInt = 29.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

public val SIG_BLOCK: CInt = 0x1.toCInt()

public val SIG_UNBLOCK: CInt = 0x2.toCInt()

public val IP_TOS: CInt = 3.toCInt()

public val IP_MULTICAST_IF: CInt = 9.toCInt()

public val IP_MULTICAST_TTL: CInt = 10.toCInt()

public val IP_MULTICAST_LOOP: CInt = 11.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 4.toCInt()

public val IPV6_MULTICAST_IF: CInt = 9.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 10.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 11.toCInt()

public val IPV6_V6ONLY: CInt = 27.toCInt()

public val IPV6_DONTFRAG: CInt = 62.toCInt()

public val IPTOS_ECN_NOTECT: UByte = 0x00u.toUByte()

public val IPTOS_ECN_MASK: UByte = 0x03u.toUByte()

public val IPTOS_ECN_ECT1: UByte = 0x01u.toUByte()

public val IPTOS_ECN_ECT0: UByte = 0x02u.toUByte()

public val IPTOS_ECN_CE: UByte = 0x03u.toUByte()

public val ST_RDONLY: CUlong = 1u.toCUlong()

public val SCM_RIGHTS: CInt = 0x01.toCInt()

public val NCCS: Usize = 20u.toUsize()

public val O_ACCMODE: CInt = 0x3.toCInt()

public val O_RDONLY: CInt = 0.toCInt()

public val O_WRONLY: CInt = 1.toCInt()

public val O_RDWR: CInt = 2.toCInt()

public val O_APPEND: CInt = 8.toCInt()

public val O_CREAT: CInt = 512.toCInt()

public val O_TRUNC: CInt = 1024.toCInt()

public val O_EXCL: CInt = 2048.toCInt()

public val O_ASYNC: CInt = 0x40.toCInt()

public val O_SYNC: CInt = 0x80.toCInt()

public val O_NONBLOCK: CInt = 0x4.toCInt()

public val O_NOFOLLOW: CInt = 0x100.toCInt()

public val O_SHLOCK: CInt = 0x10.toCInt()

public val O_EXLOCK: CInt = 0x20.toCInt()

public val O_FSYNC: CInt = O_SYNC

public val O_NDELAY: CInt = O_NONBLOCK

public val F_GETOWN: CInt = 5.toCInt()

public val F_SETOWN: CInt = 6.toCInt()

public val F_RDLCK: CShort = 1.toCShort()

public val F_UNLCK: CShort = 2.toCShort()

public val F_WRLCK: CShort = 3.toCShort()

public val MNT_RDONLY: CInt = 0x00000001.toCInt()

public val MNT_SYNCHRONOUS: CInt = 0x00000002.toCInt()

public val MNT_NOEXEC: CInt = 0x00000004.toCInt()

public val MNT_NOSUID: CInt = 0x00000008.toCInt()

public val MNT_ASYNC: CInt = 0x00000040.toCInt()

public val MNT_EXPORTED: CInt = 0x00000100.toCInt()

public val MNT_UPDATE: CInt = 0x00010000.toCInt()

public val MNT_RELOAD: CInt = 0x00040000.toCInt()

public val MNT_FORCE: CInt = 0x00080000.toCInt()

public val Q_SYNC: CInt = 0x600.toCInt()

public val Q_QUOTAON: CInt = 0x100.toCInt()

public val Q_QUOTAOFF: CInt = 0x200.toCInt()

public val TCIOFF: CInt = 3.toCInt()

public val TCION: CInt = 4.toCInt()

public val TCOOFF: CInt = 1.toCInt()

public val TCOON: CInt = 2.toCInt()

public val TCIFLUSH: CInt = 1.toCInt()

public val TCOFLUSH: CInt = 2.toCInt()

public val TCIOFLUSH: CInt = 3.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val VEOF: Usize = 0u.toUsize()

public val VEOL: Usize = 1u.toUsize()

public val VEOL2: Usize = 2u.toUsize()

public val VERASE: Usize = 3u.toUsize()

public val VWERASE: Usize = 4u.toUsize()

public val VKILL: Usize = 5u.toUsize()

public val VREPRINT: Usize = 6u.toUsize()

public val VINTR: Usize = 8u.toUsize()

public val VQUIT: Usize = 9u.toUsize()

public val VSUSP: Usize = 10u.toUsize()

public val VDSUSP: Usize = 11u.toUsize()

public val VSTART: Usize = 12u.toUsize()

public val VSTOP: Usize = 13u.toUsize()

public val VLNEXT: Usize = 14u.toUsize()

public val VDISCARD: Usize = 15u.toUsize()

public val VMIN: Usize = 16u.toUsize()

public val VTIME: Usize = 17u.toUsize()

public val VSTATUS: Usize = 18u.toUsize()

public val POSIX_VDISABLE: CcT = 0xffu.toCUchar()

public val IGNBRK: TcflagT = 0x00000001u.toCUlong()

public val BRKINT: TcflagT = 0x00000002u.toCUlong()

public val IGNPAR: TcflagT = 0x00000004u.toCUlong()

public val PARMRK: TcflagT = 0x00000008u.toCUlong()

public val INPCK: TcflagT = 0x00000010u.toCUlong()

public val ISTRIP: TcflagT = 0x00000020u.toCUlong()

public val INLCR: TcflagT = 0x00000040u.toCUlong()

public val IGNCR: TcflagT = 0x00000080u.toCUlong()

public val ICRNL: TcflagT = 0x00000100u.toCUlong()

public val IXON: TcflagT = 0x00000200u.toCUlong()

public val IXOFF: TcflagT = 0x00000400u.toCUlong()

public val IXANY: TcflagT = 0x00000800u.toCUlong()

public val IMAXBEL: TcflagT = 0x00002000u.toCUlong()

public val OPOST: TcflagT = 0x1u.toCUlong()

public val ONLCR: TcflagT = 0x2u.toCUlong()

public val OXTABS: TcflagT = 0x4u.toCUlong()

public val ONOEOT: TcflagT = 0x8u.toCUlong()

public val CIGNORE: TcflagT = 0x00000001u.toCUlong()

public val CSIZE: TcflagT = 0x00000300u.toCUlong()

public val CS5: TcflagT = 0x00000000u.toCUlong()

public val CS6: TcflagT = 0x00000100u.toCUlong()

public val CS7: TcflagT = 0x00000200u.toCUlong()

public val CS8: TcflagT = 0x00000300u.toCUlong()

public val CSTOPB: TcflagT = 0x00000400u.toCUlong()

public val CREAD: TcflagT = 0x00000800u.toCUlong()

public val PARENB: TcflagT = 0x00001000u.toCUlong()

public val PARODD: TcflagT = 0x00002000u.toCUlong()

public val HUPCL: TcflagT = 0x00004000u.toCUlong()

public val CLOCAL: TcflagT = 0x00008000u.toCUlong()

public val ECHOKE: TcflagT = 0x00000001u.toCUlong()

public val ECHOE: TcflagT = 0x00000002u.toCUlong()

public val ECHOK: TcflagT = 0x00000004u.toCUlong()

public val ECHO: TcflagT = 0x00000008u.toCUlong()

public val ECHONL: TcflagT = 0x00000010u.toCUlong()

public val ECHOPRT: TcflagT = 0x00000020u.toCUlong()

public val ECHOCTL: TcflagT = 0x00000040u.toCUlong()

public val ISIG: TcflagT = 0x00000080u.toCUlong()

public val ICANON: TcflagT = 0x00000100u.toCUlong()

public val ALTWERASE: TcflagT = 0x00000200u.toCUlong()

public val IEXTEN: TcflagT = 0x00000400u.toCUlong()

public val EXTPROC: TcflagT = 0x00000800u.toCUlong()

public val TOSTOP: TcflagT = 0x00400000u.toCUlong()

public val FLUSHO: TcflagT = 0x00800000u.toCUlong()

public val NOKERNINFO: TcflagT = 0x02000000u.toCUlong()

public val PENDIN: TcflagT = 0x20000000u.toCUlong()

public val NOFLSH: TcflagT = 0x80000000u.toCUlong()

public val MDMBUF: TcflagT = 0x00100000u.toCUlong()

public val WNOHANG: CInt = 0x00000001.toCInt()

public val WUNTRACED: CInt = 0x00000002.toCInt()

public val RTLD_LAZY: CInt = 0x1.toCInt()

public val RTLD_NOW: CInt = 0x2.toCInt()

public val RTLD_NEXT: MutPtr = MutPtr((-1.toIsize()).toLong())

public val RTLD_DEFAULT: MutPtr = MutPtr((-2.toIsize()).toLong())

public val RTLD_SELF: MutPtr = MutPtr((-3.toIsize()).toLong())

public val LOG_CRON: CInt = 9.toCInt() shl 3

public val LOG_AUTHPRIV: CInt = 10.toCInt() shl 3

public val LOG_FTP: CInt = 11.toCInt() shl 3

public val LOG_PERROR: CInt = 0x20.toCInt()

public val TCP_NODELAY: CInt = 1.toCInt()

public val TCP_MAXSEG: CInt = 2.toCInt()

public val PIPE_BUF: Usize = 512u.toUsize()

// siCode values for SIGBUS signal
public val BUS_ADRALN: CInt = 1.toCInt()

public val BUS_ADRERR: CInt = 2.toCInt()

public val BUS_OBJERR: CInt = 3.toCInt()

// siCode values for SIGCHLD signal
public val CLD_EXITED: CInt = 1.toCInt()

public val CLD_KILLED: CInt = 2.toCInt()

public val CLD_DUMPED: CInt = 3.toCInt()

public val CLD_TRAPPED: CInt = 4.toCInt()

public val CLD_STOPPED: CInt = 5.toCInt()

public val CLD_CONTINUED: CInt = 6.toCInt()

public val POLLIN: CShort = 0x1.toCShort()

public val POLLPRI: CShort = 0x2.toCShort()

public val POLLOUT: CShort = 0x4.toCShort()

public val POLLERR: CShort = 0x8.toCShort()

public val POLLHUP: CShort = 0x10.toCShort()

public val POLLNVAL: CShort = 0x20.toCShort()

public val POLLRDNORM: CShort = 0x040.toCShort()

public val POLLWRNORM: CShort = 0x004.toCShort()

public val POLLRDBAND: CShort = 0x080.toCShort()

public val POLLWRBAND: CShort = 0x100.toCShort()

public val BIOCGBLEN: CUlong = 0x40044266u.toCUlong()

public val BIOCSBLEN: CUlong = 0xc0044266u.toCUlong()

public val BIOCFLUSH: CUint = 0x20004268u.toCUint()

public val BIOCPROMISC: CUint = 0x20004269u.toCUint()

public val BIOCGDLT: CUlong = 0x4004426au.toCUlong()

public val BIOCGETIF: CUlong = 0x4020426bu.toCUlong()

public val BIOCSETIF: CUlong = 0x8020426cu.toCUlong()

public val BIOCGSTATS: CUlong = 0x4008426fu.toCUlong()

public val BIOCIMMEDIATE: CUlong = 0x80044270u.toCUlong()

public val BIOCVERSION: CUlong = 0x40044271u.toCUlong()

public val BIOCGHDRCMPLT: CUlong = 0x40044274u.toCUlong()

public val BIOCSHDRCMPLT: CUlong = 0x80044275u.toCUlong()

public val SIOCGIFADDR: CUlong = 0xc0206921u.toCUlong()

public val REG_BASIC: CInt = 0.toCInt()

public val REG_EXTENDED: CInt = 1.toCInt()

public val REG_ICASE: CInt = 2.toCInt()

public val REG_NOSUB: CInt = 4.toCInt()

public val REG_NEWLINE: CInt = 8.toCInt()

public val REG_NOSPEC: CInt = 16.toCInt()

public val REG_PEND: CInt = 32.toCInt()

public val REG_DUMP: CInt = 128.toCInt()

public val REG_NOMATCH: CInt = 1.toCInt()

public val REG_BADPAT: CInt = 2.toCInt()

public val REG_ECOLLATE: CInt = 3.toCInt()

public val REG_ECTYPE: CInt = 4.toCInt()

public val REG_EESCAPE: CInt = 5.toCInt()

public val REG_ESUBREG: CInt = 6.toCInt()

public val REG_EBRACK: CInt = 7.toCInt()

public val REG_EPAREN: CInt = 8.toCInt()

public val REG_EBRACE: CInt = 9.toCInt()

public val REG_BADBR: CInt = 10.toCInt()

public val REG_ERANGE: CInt = 11.toCInt()

public val REG_ESPACE: CInt = 12.toCInt()

public val REG_BADRPT: CInt = 13.toCInt()

public val REG_EMPTY: CInt = 14.toCInt()

public val REG_ASSERT: CInt = 15.toCInt()

public val REG_INVARG: CInt = 16.toCInt()

public val REG_ATOI: CInt = 255.toCInt()

public val REG_ITOA: CInt = 256.toCInt()

public val REG_NOTBOL: CInt = 1.toCInt()

public val REG_NOTEOL: CInt = 2.toCInt()

public val REG_STARTEND: CInt = 4.toCInt()

public val REG_TRACE: CInt = 256.toCInt()

public val REG_LARGE: CInt = 512.toCInt()

public val REG_BACKR: CInt = 1024.toCInt()

public val TIOCCBRK: CUint = 0x2000747au.toCUint()

public val TIOCSBRK: CUint = 0x2000747bu.toCUint()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val ITIMER_REAL: CInt = 0.toCInt()

public val ITIMER_VIRTUAL: CInt = 1.toCInt()

public val ITIMER_PROF: CInt = 2.toCInt()

// net/route.h
public val RTF_UP: CInt = 0x1.toCInt()

public val RTF_GATEWAY: CInt = 0x2.toCInt()

public val RTF_HOST: CInt = 0x4.toCInt()

public val RTF_REJECT: CInt = 0x8.toCInt()

public val RTF_DYNAMIC: CInt = 0x10.toCInt()

public val RTF_MODIFIED: CInt = 0x20.toCInt()

public val RTF_DONE: CInt = 0x40.toCInt()

public val RTF_STATIC: CInt = 0x800.toCInt()

public val RTF_BLACKHOLE: CInt = 0x1000.toCInt()

public val RTF_PROTO2: CInt = 0x4000.toCInt()

public val RTF_PROTO1: CInt = 0x8000.toCInt()

// Message types
public val RTM_ADD: CInt = 0x1.toCInt()

public val RTM_DELETE: CInt = 0x2.toCInt()

public val RTM_CHANGE: CInt = 0x3.toCInt()

public val RTM_GET: CInt = 0x4.toCInt()

public val RTM_LOSING: CInt = 0x5.toCInt()

public val RTM_REDIRECT: CInt = 0x6.toCInt()

public val RTM_MISS: CInt = 0x7.toCInt()

// Bitmask values for rtmAddrs.
public val RTA_DST: CInt = 0x1.toCInt()

public val RTA_GATEWAY: CInt = 0x2.toCInt()

public val RTA_NETMASK: CInt = 0x4.toCInt()

public val RTA_GENMASK: CInt = 0x8.toCInt()

public val RTA_IFP: CInt = 0x10.toCInt()

public val RTA_IFA: CInt = 0x20.toCInt()

public val RTA_AUTHOR: CInt = 0x40.toCInt()

public val RTA_BRD: CInt = 0x80.toCInt()

// Index offsets for sockaddr array for alternate internal encoding.
public val RTAX_DST: CInt = 0.toCInt()

public val RTAX_GATEWAY: CInt = 1.toCInt()

public val RTAX_NETMASK: CInt = 2.toCInt()

public val RTAX_GENMASK: CInt = 3.toCInt()

public val RTAX_IFP: CInt = 4.toCInt()

public val RTAX_IFA: CInt = 5.toCInt()

public val RTAX_AUTHOR: CInt = 6.toCInt()

public val RTAX_BRD: CInt = 7.toCInt()
