package io.github.kotlinmania.libc.unix.linuxlike.l4re

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.l4re.uclibc.RlimitResourceT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.toUsize

// L4Re requires a min stack size of 64k; that isn't defined in uClibc, but
// somewhere in the core libraries. uClibc wants 16k, but that's not enough.
public val PTHREAD_STACK_MIN: Usize = 65536u.toUsize()

public val BOTHER: SpeedT = 4096u.toCUint()

public val RLIMIT_CPU: RlimitResourceT = 0.toCInt()

public val RLIMIT_FSIZE: RlimitResourceT = 1.toCInt()

public val RLIMIT_DATA: RlimitResourceT = 2.toCInt()

public val RLIMIT_STACK: RlimitResourceT = 3.toCInt()

public val RLIMIT_CORE: RlimitResourceT = 4.toCInt()

public val RLIMIT_RSS: RlimitResourceT = 5.toCInt()

public val RLIMIT_NPROC: RlimitResourceT = 6.toCInt()

public val RLIMIT_NOFILE: RlimitResourceT = 7.toCInt()

public val RLIMIT_MEMLOCK: RlimitResourceT = 8.toCInt()

public val RLIMIT_AS: RlimitResourceT = 9.toCInt()

public val RLIMIT_LOCKS: RlimitResourceT = 10.toCInt()

public val RLIMIT_SIGPENDING: RlimitResourceT = 11.toCInt()

public val RLIMIT_MSGQUEUE: RlimitResourceT = 12.toCInt()

public val RLIMIT_NICE: RlimitResourceT = 13.toCInt()

public val RLIMIT_RTPRIO: RlimitResourceT = 14.toCInt()

public val RLIMIT_RTTIME: RlimitResourceT = 15.toCInt()

public val RLIM_NLIMITS: RlimitResourceT = 16.toCInt()

public val RLIMIT_NLIMITS: RlimitResourceT = RLIM_NLIMITS

public val SOL_SOCKET: CInt = 1.toCInt()

// pub const SO_DEBUG: cInt = 1;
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

public val SO_PASSCRED: CInt = 16.toCInt()

public val SO_PEERCRED: CInt = 17.toCInt()

public val SO_RCVLOWAT: CInt = 18.toCInt()

public val SO_SNDLOWAT: CInt = 19.toCInt()

public val SO_RCVTIMEO: CInt = 20.toCInt()

public val SO_SNDTIMEO: CInt = 21.toCInt()

public val SO_SECURITY_AUTHENTICATION: CInt = 22.toCInt()

public val SO_SECURITY_ENCRYPTION_TRANSPORT: CInt = 23.toCInt()

public val SO_SECURITY_ENCRYPTION_NETWORK: CInt = 24.toCInt()

public val SO_BINDTODEVICE: CInt = 25.toCInt()

public val SO_ATTACH_FILTER: CInt = 26.toCInt()

public val SO_DETACH_FILTER: CInt = 27.toCInt()

public val SO_PEERNAME: CInt = 28.toCInt()

public val SO_ACCEPTCONN: CInt = 30.toCInt()

public val SO_PEERSEC: CInt = 31.toCInt()

public val TCGETS: Ioctl = 0x5401u.toCUlong()

public val TCSETS: Ioctl = 0x5402u.toCUlong()

public val TCSETSW: Ioctl = 0x5403u.toCUlong()

public val TCSETSF: Ioctl = 0x5404u.toCUlong()

public val TCGETA: Ioctl = 0x5405u.toCUlong()

public val TCSETA: Ioctl = 0x5406u.toCUlong()

public val TCSETAW: Ioctl = 0x5407u.toCUlong()

public val TCSETAF: Ioctl = 0x5408u.toCUlong()

public val TCSBRK: Ioctl = 0x5409u.toCUlong()

public val TCXONC: Ioctl = 0x540Au.toCUlong()

public val TCFLSH: Ioctl = 0x540Bu.toCUlong()

public val TIOCM_LE: CInt = 0x001.toCInt()

public val TIOCM_DTR: CInt = 0x002.toCInt()

public val TIOCM_RTS: CInt = 0x004.toCInt()

public val TIOCM_ST: CInt = 0x008.toCInt()

public val TIOCM_SR: CInt = 0x010.toCInt()

public val TIOCM_CTS: CInt = 0x020.toCInt()

public val TIOCM_CAR: CInt = 0x040.toCInt()

public val TIOCM_CD: CInt = TIOCM_CAR

public val TIOCM_RNG: CInt = 0x080.toCInt()

public val TIOCM_RI: CInt = TIOCM_RNG

public val TIOCM_DSR: CInt = 0x100.toCInt()

public val TIOCEXCL: Ioctl = 0x540Cu.toCUlong()

public val TIOCNXCL: Ioctl = 0x540Du.toCUlong()

public val TIOCSCTTY: Ioctl = 0x540Eu.toCUlong()

public val TIOCGPGRP: Ioctl = 0x540Fu.toCUlong()

public val TIOCSPGRP: Ioctl = 0x5410u.toCUlong()

public val TIOCOUTQ: Ioctl = 0x5411u.toCUlong()

public val TIOCSTI: Ioctl = 0x5412u.toCUlong()

public val TIOCGWINSZ: Ioctl = 0x5413u.toCUlong()

public val TIOCSWINSZ: Ioctl = 0x5414u.toCUlong()

public val TIOCMGET: Ioctl = 0x5415u.toCUlong()

public val TIOCMBIS: Ioctl = 0x5416u.toCUlong()

public val TIOCMBIC: Ioctl = 0x5417u.toCUlong()

public val TIOCMSET: Ioctl = 0x5418u.toCUlong()

public val TIOCGSOFTCAR: Ioctl = 0x5419u.toCUlong()

public val TIOCSSOFTCAR: Ioctl = 0x541Au.toCUlong()

public val FIONREAD: Ioctl = 0x541Bu.toCUlong()

public val TIOCINQ: Ioctl = FIONREAD

public val TIOCLINUX: Ioctl = 0x541Cu.toCUlong()

public val TIOCCONS: Ioctl = 0x541Du.toCUlong()

public val TIOCGSERIAL: Ioctl = 0x541Eu.toCUlong()

public val TIOCSSERIAL: Ioctl = 0x541Fu.toCUlong()

public val TIOCPKT: Ioctl = 0x5420u.toCUlong()

public val FIONBIO: Ioctl = 0x5421u.toCUlong()

public val TIOCNOTTY: Ioctl = 0x5422u.toCUlong()

public val TIOCSETD: Ioctl = 0x5423u.toCUlong()

public val TIOCGETD: Ioctl = 0x5424u.toCUlong()

public val TCSBRKP: Ioctl = 0x5425u.toCUlong()

public val TIOCSBRK: Ioctl = 0x5427u.toCUlong()

public val TIOCCBRK: Ioctl = 0x5428u.toCUlong()

public val TIOCGSID: Ioctl = 0x5429u.toCUlong()

public val TIOCGPTN: Ioctl = 0x80045430u.toCUlong()

public val TIOCSPTLCK: Ioctl = 0x40045431u.toCUlong()

public val FIONCLEX: Ioctl = 0x5450u.toCUlong()

public val FIOCLEX: Ioctl = 0x5451u.toCUlong()

public val FIOASYNC: Ioctl = 0x5452u.toCUlong()

public val TIOCSERCONFIG: Ioctl = 0x5453u.toCUlong()

public val TIOCSERGWILD: Ioctl = 0x5454u.toCUlong()

public val TIOCSERSWILD: Ioctl = 0x5455u.toCUlong()

public val TIOCGLCKTRMIOS: Ioctl = 0x5456u.toCUlong()

public val TIOCSLCKTRMIOS: Ioctl = 0x5457u.toCUlong()

public val TIOCSERGSTRUCT: Ioctl = 0x5458u.toCUlong()

public val TIOCSERGETLSR: Ioctl = 0x5459u.toCUlong()

public val TIOCSERGETMULTI: Ioctl = 0x545Au.toCUlong()

public val TIOCSERSETMULTI: Ioctl = 0x545Bu.toCUlong()

public val TIOCMIWAIT: Ioctl = 0x545Cu.toCUlong()

public val TIOCGICOUNT: Ioctl = 0x545Du.toCUlong()

public val BLKSSZGET: Ioctl = 0x1268u.toCUlong()

public val NLMSG_NOOP: CInt = 0x1.toCInt()

public val NLMSG_ERROR: CInt = 0x2.toCInt()

public val NLMSG_DONE: CInt = 0x3.toCInt()

public val NLMSG_OVERRUN: CInt = 0x4.toCInt()

public val NLMSG_MIN_TYPE: CInt = 0x10.toCInt()
