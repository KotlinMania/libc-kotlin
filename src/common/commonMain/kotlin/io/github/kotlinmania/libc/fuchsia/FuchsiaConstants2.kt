package io.github.kotlinmania.libc.fuchsia

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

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

public val SO_REUSEADDR: CInt = 2.toCInt()

public val SO_TYPE: CInt = 3.toCInt()

public val SO_ERROR: CInt = 4.toCInt()

public val SO_DONTROUTE: CInt = 5.toCInt()

public val SO_BROADCAST: CInt = 6.toCInt()

public val SO_SNDBUF: CInt = 7.toCInt()

public val SO_RCVBUF: CInt = 8.toCInt()

public val SO_KEEPALIVE: CInt = 9.toCInt()

public val SO_OOBINLINE: CInt = 10.toCInt()

public val SO_NO_CHECK: CInt = 11.toCInt()

public val SO_PRIORITY: CInt = 12.toCInt()

public val SO_LINGER: CInt = 13.toCInt()

public val SO_BSDCOMPAT: CInt = 14.toCInt()

public val SO_REUSEPORT: CInt = 15.toCInt()

public val SO_PASSCRED: CInt = 16.toCInt()

public val SO_PEERCRED: CInt = 17.toCInt()

public val SO_RCVLOWAT: CInt = 18.toCInt()

public val SO_SNDLOWAT: CInt = 19.toCInt()

public val SO_RCVTIMEO: CInt = 20.toCInt()

public val SO_SNDTIMEO: CInt = 21.toCInt()

public val SO_BINDTODEVICE: CInt = 25.toCInt()

public val SO_ACCEPTCONN: CInt = 30.toCInt()

public val SO_SNDBUFFORCE: CInt = 32.toCInt()

public val SO_RCVBUFFORCE: CInt = 33.toCInt()

public val SO_TIMESTAMPNS: CInt = 35.toCInt()

public val SO_MARK: CInt = 36.toCInt()

public val SO_PROTOCOL: CInt = 38.toCInt()

public val SO_DOMAIN: CInt = 39.toCInt()

public val SO_RXQ_OVFL: CInt = 40.toCInt()

public val SO_PEEK_OFF: CInt = 42.toCInt()

public val SO_BUSY_POLL: CInt = 46.toCInt()

public val SO_COOKIE: CInt = 57.toCInt()

public val SO_BINDTOIFINDEX: CInt = 62.toCInt()

public val SO_FUCHSIA_MARK: CInt = 10000.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000004.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00000002.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGPOLL: CInt = 29.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIG_SETMASK: CInt = 2.toCInt()

public val SIG_BLOCK: CInt = 0x000000.toCInt()

public val SIG_UNBLOCK: CInt = 0x01.toCInt()

public val EXTPROC: TcflagT = 0x00010000u.toCUint()

public val MAP_HUGETLB: CInt = 0x040000.toCInt()

public val F_GETLK: CInt = 5.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val VEOF: Usize = 4u.toUsize()

public val VEOL: Usize = 11u.toUsize()

public val VEOL2: Usize = 16u.toUsize()

public val VMIN: Usize = 6u.toUsize()

public val IEXTEN: TcflagT = 0x00008000u.toCUint()

public val TOSTOP: TcflagT = 0x00000100u.toCUint()

public val FLUSHO: TcflagT = 0x00001000u.toCUint()

public val TCGETS: CInt = 0x5401.toCInt()

public val TCSETS: CInt = 0x5402.toCInt()

public val TCSETSW: CInt = 0x5403.toCInt()

public val TCSETSF: CInt = 0x5404.toCInt()

public val TCGETA: CInt = 0x5405.toCInt()

public val TCSETA: CInt = 0x5406.toCInt()

public val TCSETAW: CInt = 0x5407.toCInt()

public val TCSETAF: CInt = 0x5408.toCInt()

public val TCSBRK: CInt = 0x5409.toCInt()

public val TCXONC: CInt = 0x540A.toCInt()

public val TCFLSH: CInt = 0x540B.toCInt()

public val TIOCGSOFTCAR: CInt = 0x5419.toCInt()

public val TIOCSSOFTCAR: CInt = 0x541A.toCInt()

public val TIOCLINUX: CInt = 0x541C.toCInt()

public val TIOCGSERIAL: CInt = 0x541E.toCInt()

public val TIOCEXCL: CInt = 0x540C.toCInt()

public val TIOCNXCL: CInt = 0x540D.toCInt()

public val TIOCSCTTY: CInt = 0x540E.toCInt()

public val TIOCGPGRP: CInt = 0x540F.toCInt()

public val TIOCSPGRP: CInt = 0x5410.toCInt()

public val TIOCOUTQ: CInt = 0x5411.toCInt()

public val TIOCSTI: CInt = 0x5412.toCInt()

public val TIOCGWINSZ: CInt = 0x5413.toCInt()

public val TIOCSWINSZ: CInt = 0x5414.toCInt()

public val TIOCMGET: CInt = 0x5415.toCInt()

public val TIOCMBIS: CInt = 0x5416.toCInt()

public val TIOCMBIC: CInt = 0x5417.toCInt()

public val TIOCMSET: CInt = 0x5418.toCInt()

public val TIOCCONS: CInt = 0x541D.toCInt()

public val POLLWRNORM: CShort = 0x100.toCShort()

public val POLLWRBAND: CShort = 0x200.toCShort()

public val TIOCM_LE: CInt = 0x001.toCInt()

public val TIOCM_DTR: CInt = 0x002.toCInt()

public val TIOCM_RTS: CInt = 0x004.toCInt()

public val TIOCM_ST: CInt = 0x008.toCInt()

public val TIOCM_SR: CInt = 0x010.toCInt()

public val TIOCM_CTS: CInt = 0x020.toCInt()

public val TIOCM_CAR: CInt = 0x040.toCInt()

public val TIOCM_RNG: CInt = 0x080.toCInt()

public val TIOCM_DSR: CInt = 0x100.toCInt()

public val TIOCM_CD: CInt by lazy {
    TIOCM_CAR
}

public val TIOCM_RI: CInt by lazy {
    TIOCM_RNG
}

public val O_DIRECTORY: CInt = 0x00080000.toCInt()

public val O_DIRECT: CInt = 0x00000800.toCInt()

public val O_LARGEFILE: CInt = 0x00001000.toCInt()

public val O_NOFOLLOW: CInt = 0x00000080.toCInt()

public val HUGETLB_FLAG_ENCODE_SHIFT: UInt = 26u

public val MAP_HUGE_SHIFT: UInt = 26u

// PUB_STRUCT
// intentionally not public, only used for fdSet
// END_PUB_CONST
public val ULONG_SIZE: Usize = 64u.toUsize()

public val RTLD_DEFAULT: MutPtr = MutPtr(0L)

public val SEM_FAILED: MutPtr by lazy {
    MutPtr(0L)
}
