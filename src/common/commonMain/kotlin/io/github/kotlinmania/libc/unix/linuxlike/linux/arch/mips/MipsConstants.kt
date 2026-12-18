package io.github.kotlinmania.libc.unix.linuxlike.linux.arch.mips

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.RlimitResourceT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.RlimT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong

// arch/mips/include/uapi/asm/socket.h
public val SOL_SOCKET: CInt = 0xffff.toCInt()

// Defined in unix/linuxLike/mod.rs
// pub const SO_DEBUG: cInt = 0x0001;
public val SO_REUSEADDR: CInt = 0x0004.toCInt()

public val SO_KEEPALIVE: CInt = 0x0008.toCInt()

public val SO_DONTROUTE: CInt = 0x0010.toCInt()

public val SO_BROADCAST: CInt = 0x0020.toCInt()

public val SO_LINGER: CInt = 0x0080.toCInt()

public val SO_OOBINLINE: CInt = 0x0100.toCInt()

public val SO_REUSEPORT: CInt = 0x0200.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

// pub const SO_STYLE: cInt = SO_TYPE;
public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_SNDLOWAT: CInt = 0x1003.toCInt()

public val SO_RCVLOWAT: CInt = 0x1004.toCInt()

// RLIMIT Constants
public val SO_RCVTIMEO_NEW: CInt = 66.toCInt()

public val SO_SNDTIMEO_NEW: CInt = 67.toCInt()

public val SO_SNDTIMEO: CInt = SO_SNDTIMEO_NEW

public val SO_RCVTIMEO: CInt = SO_RCVTIMEO_NEW

public val SO_SNDTIMEO_OLD: CInt = 0x1005.toCInt()

public val SO_RCVTIMEO_OLD: CInt = 0x1006.toCInt()

public val SO_ACCEPTCONN: CInt = 0x1009.toCInt()

public val SO_PROTOCOL: CInt = 0x1028.toCInt()

public val SO_DOMAIN: CInt = 0x1029.toCInt()

public val SO_NO_CHECK: CInt = 11.toCInt()

public val SO_PRIORITY: CInt = 12.toCInt()

public val SO_BSDCOMPAT: CInt = 14.toCInt()

public val SO_PASSCRED: CInt = 17.toCInt()

public val SO_PEERCRED: CInt = 18.toCInt()

public val SO_SECURITY_AUTHENTICATION: CInt = 22.toCInt()

public val SO_SECURITY_ENCRYPTION_TRANSPORT: CInt = 23.toCInt()

public val SO_SECURITY_ENCRYPTION_NETWORK: CInt = 24.toCInt()

public val SO_BINDTODEVICE: CInt = 25.toCInt()

public val SO_ATTACH_FILTER: CInt = 26.toCInt()

public val SO_DETACH_FILTER: CInt = 27.toCInt()

public val SO_GET_FILTER: CInt = SO_ATTACH_FILTER

public val SO_PEERNAME: CInt = 28.toCInt()

public val SO_PEERSEC: CInt = 30.toCInt()

public val SO_SNDBUFFORCE: CInt = 31.toCInt()

public val SO_RCVBUFFORCE: CInt = 33.toCInt()

public val SO_PASSSEC: CInt = 34.toCInt()

public val SO_MARK: CInt = 36.toCInt()

public val SO_RXQ_OVFL: CInt = 40.toCInt()

public val SO_WIFI_STATUS: CInt = 41.toCInt()

public val SCM_WIFI_STATUS: CInt = SO_WIFI_STATUS

public val SO_PEEK_OFF: CInt = 42.toCInt()

public val SO_NOFCS: CInt = 43.toCInt()

public val SO_LOCK_FILTER: CInt = 44.toCInt()

public val SO_SELECT_ERR_QUEUE: CInt = 45.toCInt()

public val SO_BUSY_POLL: CInt = 46.toCInt()

public val SO_MAX_PACING_RATE: CInt = 47.toCInt()

public val SO_BPF_EXTENSIONS: CInt = 48.toCInt()

public val SO_INCOMING_CPU: CInt = 49.toCInt()

public val SO_ATTACH_BPF: CInt = 50.toCInt()

public val SO_DETACH_BPF: CInt = SO_DETACH_FILTER

public val SO_ATTACH_REUSEPORT_CBPF: CInt = 51.toCInt()

public val SO_ATTACH_REUSEPORT_EBPF: CInt = 52.toCInt()

public val SO_CNX_ADVICE: CInt = 53.toCInt()

public val SCM_TIMESTAMPING_OPT_STATS: CInt = 54.toCInt()

public val SO_MEMINFO: CInt = 55.toCInt()

public val SO_INCOMING_NAPI_ID: CInt = 56.toCInt()

public val SO_COOKIE: CInt = 57.toCInt()

public val SCM_TIMESTAMPING_PKTINFO: CInt = 58.toCInt()

public val SO_PEERGROUPS: CInt = 59.toCInt()

public val SO_ZEROCOPY: CInt = 60.toCInt()

public val SO_TXTIME: CInt = 61.toCInt()

public val SCM_TXTIME: CInt = SO_TXTIME

public val SO_BINDTOIFINDEX: CInt = 62.toCInt()

public val SO_TIMESTAMP_NEW: CInt = 63.toCInt()

public val SO_TIMESTAMPNS_NEW: CInt = 64.toCInt()

public val SO_TIMESTAMPING_NEW: CInt = 65.toCInt()

public val SO_TIMESTAMP: CInt = SO_TIMESTAMP_NEW

public val SO_TIMESTAMPNS: CInt = SO_TIMESTAMPNS_NEW

public val SO_TIMESTAMPING: CInt = SO_TIMESTAMPING_NEW

public val SO_TIMESTAMP_OLD: CInt = 29.toCInt()

public val SO_TIMESTAMPNS_OLD: CInt = 35.toCInt()

public val SO_TIMESTAMPING_OLD: CInt = 37.toCInt()

// pub const SO_DETACH_REUSEPORT_BPF: cInt = 68;
public val SO_PREFER_BUSY_POLL: CInt = 69.toCInt()

public val SO_BUSY_POLL_BUDGET: CInt = 70.toCInt()

public val SO_NETNS_COOKIE: CInt = 71.toCInt()

public val SO_BUF_LOCK: CInt = 72.toCInt()

public val SO_RESERVE_MEM: CInt = 73.toCInt()

public val SO_TXREHASH: CInt = 74.toCInt()

public val SO_RCVMARK: CInt = 75.toCInt()

public val SO_PASSPIDFD: CInt = 76.toCInt()

public val SO_PEERPIDFD: CInt = 77.toCInt()

public val SO_DEVMEM_LINEAR: CInt = 78.toCInt()

public val SO_DEVMEM_DMABUF: CInt = 79.toCInt()

public val SO_DEVMEM_DONTNEED: CInt = 80.toCInt()

// Defined in unix/linuxLike/mod.rs
// pub const SCM_TIMESTAMP: cInt = SO_TIMESTAMP;
public val SCM_TIMESTAMPNS: CInt = SO_TIMESTAMPNS

public val SCM_TIMESTAMPING: CInt = SO_TIMESTAMPING

public val SCM_DEVMEM_LINEAR: CInt = SO_DEVMEM_LINEAR

public val SCM_DEVMEM_DMABUF: CInt = SO_DEVMEM_DMABUF

// Ioctl Constants
public val TCGETS: Ioctl = 0x540du.toCUlong()

public val TCSETS: Ioctl = 0x540eu.toCUlong()

public val TCSETSW: Ioctl = 0x540fu.toCUlong()

public val TCSETSF: Ioctl = 0x5410u.toCUlong()

public val TCGETA: Ioctl = 0x5401u.toCUlong()

public val TCSETA: Ioctl = 0x5402u.toCUlong()

public val TCSETAW: Ioctl = 0x5403u.toCUlong()

public val TCSETAF: Ioctl = 0x5404u.toCUlong()

public val TCSBRK: Ioctl = 0x5405u.toCUlong()

public val TCXONC: Ioctl = 0x5406u.toCUlong()

public val TCFLSH: Ioctl = 0x5407u.toCUlong()

public val TIOCEXCL: Ioctl = 0x740du.toCUlong()

public val TIOCNXCL: Ioctl = 0x740eu.toCUlong()

public val TIOCSCTTY: Ioctl = 0x5480u.toCUlong()

public val TIOCGPGRP: Ioctl = 0x40047477u.toCUlong()

public val TIOCSPGRP: Ioctl = 0x80047476u.toCUlong()

public val TIOCOUTQ: Ioctl = 0x7472u.toCUlong()

public val TIOCSTI: Ioctl = 0x5472u.toCUlong()

public val TIOCGWINSZ: Ioctl = 0x40087468u.toCUlong()

public val TIOCSWINSZ: Ioctl = 0x80087467u.toCUlong()

public val TIOCMGET: Ioctl = 0x741du.toCUlong()

public val TIOCMBIS: Ioctl = 0x741bu.toCUlong()

public val TIOCMBIC: Ioctl = 0x741cu.toCUlong()

public val TIOCMSET: Ioctl = 0x741au.toCUlong()

public val TIOCGSOFTCAR: Ioctl = 0x5481u.toCUlong()

public val TIOCSSOFTCAR: Ioctl = 0x5482u.toCUlong()

public val FIONREAD: Ioctl = 0x467fu.toCUlong()

public val TIOCINQ: Ioctl = FIONREAD

public val TIOCLINUX: Ioctl = 0x5483u.toCUlong()

public val TIOCCONS: Ioctl = 0x80047478u.toCUlong()

public val TIOCGSERIAL: Ioctl = 0x5484u.toCUlong()

public val TIOCSSERIAL: Ioctl = 0x5485u.toCUlong()

public val TIOCPKT: Ioctl = 0x5470u.toCUlong()

public val FIONBIO: Ioctl = 0x667eu.toCUlong()

public val TIOCNOTTY: Ioctl = 0x5471u.toCUlong()

public val TIOCSETD: Ioctl = 0x7401u.toCUlong()

public val TIOCGETD: Ioctl = 0x7400u.toCUlong()

public val TCSBRKP: Ioctl = 0x5486u.toCUlong()

public val TIOCSBRK: Ioctl = 0x5427u.toCUlong()

public val TIOCCBRK: Ioctl = 0x5428u.toCUlong()

public val TIOCGSID: Ioctl = 0x7416u.toCUlong()

public val TCGETS2: Ioctl = 0x4030542au.toCUlong()

public val TCSETS2: Ioctl = 0x8030542bu.toCUlong()

public val TCSETSW2: Ioctl = 0x8030542cu.toCUlong()

public val TCSETSF2: Ioctl = 0x8030542du.toCUlong()

public val TIOCGPTN: Ioctl = 0x40045430u.toCUlong()

public val TIOCSPTLCK: Ioctl = 0x80045431u.toCUlong()

public val TIOCGDEV: Ioctl = 0x40045432u.toCUlong()

public val TIOCSIG: Ioctl = 0x80045436u.toCUlong()

public val TIOCVHANGUP: Ioctl = 0x5437u.toCUlong()

public val TIOCGPKT: Ioctl = 0x40045438u.toCUlong()

public val TIOCGPTLCK: Ioctl = 0x40045439u.toCUlong()

public val TIOCGEXCL: Ioctl = 0x40045440u.toCUlong()

public val TIOCGPTPEER: Ioctl = 0x20005441u.toCUlong()

// pub const TIOCGISO7816: Ioctl = 0x40285442;
// pub const TIOCSISO7816: Ioctl = 0xc0285443;
public val FIONCLEX: Ioctl = 0x6602u.toCUlong()

public val FIOCLEX: Ioctl = 0x6601u.toCUlong()

public val FIOASYNC: Ioctl = 0x667du.toCUlong()

public val TIOCSERCONFIG: Ioctl = 0x5488u.toCUlong()

public val TIOCSERGWILD: Ioctl = 0x5489u.toCUlong()

public val TIOCSERSWILD: Ioctl = 0x548au.toCUlong()

public val TIOCGLCKTRMIOS: Ioctl = 0x548bu.toCUlong()

public val TIOCSLCKTRMIOS: Ioctl = 0x548cu.toCUlong()

public val TIOCSERGSTRUCT: Ioctl = 0x548du.toCUlong()

public val TIOCSERGETLSR: Ioctl = 0x548eu.toCUlong()

public val TIOCSERGETMULTI: Ioctl = 0x548fu.toCUlong()

public val TIOCSERSETMULTI: Ioctl = 0x5490u.toCUlong()

public val TIOCMIWAIT: Ioctl = 0x5491u.toCUlong()

public val TIOCGICOUNT: Ioctl = 0x5492u.toCUlong()

public val FIOQSIZE: Ioctl = 0x667fu.toCUlong()

public val TIOCSLTC: Ioctl = 0x7475u.toCUlong()

public val TIOCGETP: Ioctl = 0x7408u.toCUlong()

public val TIOCSETP: Ioctl = 0x7409u.toCUlong()

public val TIOCSETN: Ioctl = 0x740au.toCUlong()

public val BLKIOMIN: Ioctl = 0x20001278u.toCUlong()

public val BLKIOOPT: Ioctl = 0x20001279u.toCUlong()

public val BLKSSZGET: Ioctl = 0x20001268u.toCUlong()

public val BLKPBSZGET: Ioctl = 0x2000127Bu.toCUlong()

public val TIOCGRS485: Ioctl = 0x4020542eu.toCUlong()

public val TIOCSRS485: Ioctl = 0xc020542fu.toCUlong()

public val TIOCM_LE: CInt = 0x001.toCInt()

public val TIOCM_DTR: CInt = 0x002.toCInt()

public val TIOCM_RTS: CInt = 0x004.toCInt()

public val TIOCM_ST: CInt = 0x010.toCInt()

public val TIOCM_SR: CInt = 0x020.toCInt()

public val TIOCM_CTS: CInt = 0x040.toCInt()

public val TIOCM_CAR: CInt = 0x100.toCInt()

public val TIOCM_CD: CInt = TIOCM_CAR

public val TIOCM_RNG: CInt = 0x200.toCInt()

public val TIOCM_RI: CInt = TIOCM_RNG

public val TIOCM_DSR: CInt = 0x400.toCInt()

public val BOTHER: SpeedT = 4096u.toCUint()

public val IBSHIFT: TcflagT = 16u.toCUint()

public val IUCLC: TcflagT = 512u.toCUint()

public val XCASE: TcflagT = 4u.toCUint()

public val RLIMIT_CPU: RlimitResourceT = 0u.toCUint()

public val RLIMIT_FSIZE: RlimitResourceT = 1u.toCUint()

public val RLIMIT_DATA: RlimitResourceT = 2u.toCUint()

public val RLIMIT_STACK: RlimitResourceT = 3u.toCUint()

public val RLIMIT_CORE: RlimitResourceT = 4u.toCUint()

public val RLIMIT_NOFILE: RlimitResourceT = 5u.toCUint()

public val RLIMIT_AS: RlimitResourceT = 6u.toCUint()

public val RLIMIT_RSS: RlimitResourceT = 7u.toCUint()

public val RLIMIT_NPROC: RlimitResourceT = 8u.toCUint()

public val RLIMIT_MEMLOCK: RlimitResourceT = 9u.toCUint()

public val RLIMIT_LOCKS: RlimitResourceT = 10u.toCUint()

public val RLIMIT_SIGPENDING: RlimitResourceT = 11u.toCUint()

public val RLIMIT_MSGQUEUE: RlimitResourceT = 12u.toCUint()

public val RLIMIT_NICE: RlimitResourceT = 13u.toCUint()

public val RLIMIT_RTPRIO: RlimitResourceT = 14u.toCUint()

public val RLIMIT_RTTIME: RlimitResourceT = 15u.toCUint()

public val RLIM_NLIMITS: CInt = 16.toCInt()

public val RLIMIT_NLIMITS: RlimitResourceT = RLIM_NLIMITS.toCUint()

public val RLIM_INFINITY: RlimT = 0uL.inv()
