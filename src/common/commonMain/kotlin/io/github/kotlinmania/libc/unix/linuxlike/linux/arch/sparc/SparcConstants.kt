package io.github.kotlinmania.libc.unix.linuxlike.linux.arch.sparc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.RlimitResourceT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong

// arch/sparc/include/uapi/asm/socket.h
public val SOL_SOCKET: CInt = 0xffff.toCInt()

// Defined in unix/linuxLike/mod.rs
// pub const SO_DEBUG: cInt = 0x0001;
public val SO_PASSCRED: CInt = 0x0002.toCInt()

public val SO_REUSEADDR: CInt = 0x0004.toCInt()

public val SO_KEEPALIVE: CInt = 0x0008.toCInt()

public val SO_DONTROUTE: CInt = 0x0010.toCInt()

public val SO_BROADCAST: CInt = 0x0020.toCInt()

public val SO_PEERCRED: CInt = 0x0040.toCInt()

public val SO_LINGER: CInt = 0x0080.toCInt()

public val SO_OOBINLINE: CInt = 0x0100.toCInt()

public val SO_REUSEPORT: CInt = 0x0200.toCInt()

public val SO_BSDCOMPAT: CInt = 0x0400.toCInt()

public val SO_RCVLOWAT: CInt = 0x0800.toCInt()

public val SO_SNDLOWAT: CInt = 0x1000.toCInt()

public val SO_RCVTIMEO: CInt = 0x2000.toCInt()

public val SO_SNDTIMEO: CInt = 0x4000.toCInt()

// pub const SO_RCVTIMEO_OLD: cInt = 0x2000;
// pub const SO_SNDTIMEO_OLD: cInt = 0x4000;
public val SO_ACCEPTCONN: CInt = 0x8000.toCInt()

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_SNDBUFFORCE: CInt = 0x100a.toCInt()

public val SO_RCVBUFFORCE: CInt = 0x100b.toCInt()

public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

public val SO_PROTOCOL: CInt = 0x1028.toCInt()

public val SO_DOMAIN: CInt = 0x1029.toCInt()

public val SO_NO_CHECK: CInt = 0x000b.toCInt()

public val SO_PRIORITY: CInt = 0x000c.toCInt()

public val SO_BINDTODEVICE: CInt = 0x000d.toCInt()

public val SO_ATTACH_FILTER: CInt = 0x001a.toCInt()

public val SO_DETACH_FILTER: CInt = 0x001b.toCInt()

public val SO_GET_FILTER: CInt = SO_ATTACH_FILTER

public val SO_PEERNAME: CInt = 0x001c.toCInt()

public val SO_PEERSEC: CInt = 0x001e.toCInt()

public val SO_PASSSEC: CInt = 0x001f.toCInt()

public val SO_MARK: CInt = 0x0022.toCInt()

public val SO_RXQ_OVFL: CInt = 0x0024.toCInt()

public val SO_WIFI_STATUS: CInt = 0x0025.toCInt()

public val SCM_WIFI_STATUS: CInt = SO_WIFI_STATUS

public val SO_PEEK_OFF: CInt = 0x0026.toCInt()

public val SO_NOFCS: CInt = 0x0027.toCInt()

public val SO_LOCK_FILTER: CInt = 0x0028.toCInt()

public val SO_SELECT_ERR_QUEUE: CInt = 0x0029.toCInt()

public val SO_BUSY_POLL: CInt = 0x0030.toCInt()

public val SO_MAX_PACING_RATE: CInt = 0x0031.toCInt()

public val SO_BPF_EXTENSIONS: CInt = 0x0032.toCInt()

public val SO_INCOMING_CPU: CInt = 0x0033.toCInt()

public val SO_ATTACH_BPF: CInt = 0x0034.toCInt()

public val SO_DETACH_BPF: CInt = SO_DETACH_FILTER

public val SO_ATTACH_REUSEPORT_CBPF: CInt = 0x0035.toCInt()

public val SO_ATTACH_REUSEPORT_EBPF: CInt = 0x0036.toCInt()

public val SO_CNX_ADVICE: CInt = 0x0037.toCInt()

public val SCM_TIMESTAMPING_OPT_STATS: CInt = 0x0038.toCInt()

public val SO_MEMINFO: CInt = 0x0039.toCInt()

public val SO_INCOMING_NAPI_ID: CInt = 0x003a.toCInt()

public val SO_COOKIE: CInt = 0x003b.toCInt()

public val SCM_TIMESTAMPING_PKTINFO: CInt = 0x003c.toCInt()

public val SO_PEERGROUPS: CInt = 0x003d.toCInt()

public val SO_ZEROCOPY: CInt = 0x003e.toCInt()

public val SO_TXTIME: CInt = 0x003f.toCInt()

public val SCM_TXTIME: CInt = SO_TXTIME

public val SO_BINDTOIFINDEX: CInt = 0x0041.toCInt()

public val SO_SECURITY_AUTHENTICATION: CInt = 0x5001.toCInt()

public val SO_SECURITY_ENCRYPTION_TRANSPORT: CInt = 0x5002.toCInt()

public val SO_SECURITY_ENCRYPTION_NETWORK: CInt = 0x5004.toCInt()

public val SO_TIMESTAMP: CInt = 0x001d.toCInt()

public val SO_TIMESTAMPNS: CInt = 0x0021.toCInt()

public val SO_TIMESTAMPING: CInt = 0x0023.toCInt()

// pub const SO_TIMESTAMP_OLD: cInt = 0x001d;
// pub const SO_TIMESTAMPNS_OLD: cInt = 0x0021;
// pub const SO_TIMESTAMPING_OLD: cInt = 0x0023;
// pub const SO_TIMESTAMP_NEW: cInt = 0x0046;
// pub const SO_TIMESTAMPNS_NEW: cInt = 0x0042;
// pub const SO_TIMESTAMPING_NEW: cInt = 0x0043;
// pub const SO_RCVTIMEO_NEW: cInt = 0x0044;
// pub const SO_SNDTIMEO_NEW: cInt = 0x0045;
// pub const SO_DETACH_REUSEPORT_BPF: cInt = 0x0047;
public val SO_PREFER_BUSY_POLL: CInt = 0x0048.toCInt()

public val SO_BUSY_POLL_BUDGET: CInt = 0x0049.toCInt()

public val SO_NETNS_COOKIE: CInt = 0x0050.toCInt()

public val SO_BUF_LOCK: CInt = 0x0051.toCInt()

public val SO_RESERVE_MEM: CInt = 0x0052.toCInt()

public val SO_TXREHASH: CInt = 0x0053.toCInt()

public val SO_RCVMARK: CInt = 0x0054.toCInt()

public val SO_PASSPIDFD: CInt = 0x0055.toCInt()

public val SO_PEERPIDFD: CInt = 0x0056.toCInt()

public val SO_DEVMEM_LINEAR: CInt = 0x0057.toCInt()

public val SO_DEVMEM_DMABUF: CInt = 0x0058.toCInt()

public val SO_DEVMEM_DONTNEED: CInt = 0x0059.toCInt()

// Defined in unix/linuxLike/mod.rs
// pub const SCM_TIMESTAMP: cInt = SO_TIMESTAMP;
public val SCM_TIMESTAMPNS: CInt = SO_TIMESTAMPNS

public val SCM_TIMESTAMPING: CInt = SO_TIMESTAMPING

public val SCM_DEVMEM_LINEAR: CInt = SO_DEVMEM_LINEAR

public val SCM_DEVMEM_DMABUF: CInt = SO_DEVMEM_DMABUF

// Ioctl Constants
public val TCGETS: Ioctl = 0x40245408u.toCUlong()

public val TCSETS: Ioctl = 0x80245409u.toCUlong()

public val TCSETSW: Ioctl = 0x8024540au.toCUlong()

public val TCSETSF: Ioctl = 0x8024540bu.toCUlong()

public val TCGETA: Ioctl = 0x40125401u.toCUlong()

public val TCSETA: Ioctl = 0x80125402u.toCUlong()

public val TCSETAW: Ioctl = 0x80125403u.toCUlong()

public val TCSETAF: Ioctl = 0x80125404u.toCUlong()

public val TCSBRK: Ioctl = 0x20005405u.toCUlong()

public val TCXONC: Ioctl = 0x20005406u.toCUlong()

public val TCFLSH: Ioctl = 0x20005407u.toCUlong()

public val TIOCEXCL: Ioctl = 0x2000740du.toCUlong()

public val TIOCNXCL: Ioctl = 0x2000740eu.toCUlong()

public val TIOCSCTTY: Ioctl = 0x20007484u.toCUlong()

public val TIOCGPGRP: Ioctl = 0x40047483u.toCUlong()

public val TIOCSPGRP: Ioctl = 0x80047482u.toCUlong()

public val TIOCOUTQ: Ioctl = 0x40047473u.toCUlong()

public val TIOCSTI: Ioctl = 0x80017472u.toCUlong()

public val TIOCGWINSZ: Ioctl = 0x40087468u.toCUlong()

public val TIOCSWINSZ: Ioctl = 0x80087467u.toCUlong()

public val TIOCMGET: Ioctl = 0x4004746au.toCUlong()

public val TIOCMBIS: Ioctl = 0x8004746cu.toCUlong()

public val TIOCMBIC: Ioctl = 0x8004746bu.toCUlong()

public val TIOCMSET: Ioctl = 0x8004746du.toCUlong()

public val TIOCGSOFTCAR: Ioctl = 0x40047464u.toCUlong()

public val TIOCSSOFTCAR: Ioctl = 0x80047465u.toCUlong()

public val FIONREAD: Ioctl = 0x4004667fu.toCUlong()

public val TIOCINQ: Ioctl = FIONREAD

public val TIOCLINUX: Ioctl = 0x541Cu.toCUlong()

public val TIOCCONS: Ioctl = 0x20007424u.toCUlong()

public val TIOCGSERIAL: Ioctl = 0x541Eu.toCUlong()

public val TIOCSSERIAL: Ioctl = 0x541Fu.toCUlong()

public val TIOCPKT: Ioctl = 0x80047470u.toCUlong()

public val FIONBIO: Ioctl = 0x8004667eu.toCUlong()

public val TIOCNOTTY: Ioctl = 0x20007471u.toCUlong()

public val TIOCSETD: Ioctl = 0x80047401u.toCUlong()

public val TIOCGETD: Ioctl = 0x40047400u.toCUlong()

public val TCSBRKP: Ioctl = 0x5425u.toCUlong()

public val TIOCSBRK: Ioctl = 0x2000747bu.toCUlong()

public val TIOCCBRK: Ioctl = 0x2000747au.toCUlong()

public val TIOCGSID: Ioctl = 0x40047485u.toCUlong()

public val TCGETS2: Ioctl = 0x402c540cu.toCUlong()

public val TCSETS2: Ioctl = 0x802c540du.toCUlong()

public val TCSETSW2: Ioctl = 0x802c540eu.toCUlong()

public val TCSETSF2: Ioctl = 0x802c540fu.toCUlong()

public val TIOCGPTN: Ioctl = 0x40047486u.toCUlong()

public val TIOCSPTLCK: Ioctl = 0x80047487u.toCUlong()

public val TIOCGDEV: Ioctl = 0x40045432u.toCUlong()

public val TIOCSIG: Ioctl = 0x80047488u.toCUlong()

public val TIOCVHANGUP: Ioctl = 0x20005437u.toCUlong()

public val TIOCGPKT: Ioctl = 0x40045438u.toCUlong()

public val TIOCGPTLCK: Ioctl = 0x40045439u.toCUlong()

public val TIOCGEXCL: Ioctl = 0x40045440u.toCUlong()

public val TIOCGPTPEER: Ioctl = 0x20007489u.toCUlong()

public val FIONCLEX: Ioctl = 0x20006602u.toCUlong()

public val FIOCLEX: Ioctl = 0x20006601u.toCUlong()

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

public val TIOCSTART: Ioctl = 0x2000746eu.toCUlong()

public val TIOCSTOP: Ioctl = 0x2000746fu.toCUlong()

public val BLKIOMIN: Ioctl = 0x20001278u.toCUlong()

public val BLKIOOPT: Ioctl = 0x20001279u.toCUlong()

public val BLKSSZGET: Ioctl = 0x20001268u.toCUlong()

public val BLKPBSZGET: Ioctl = 0x2000127Bu.toCUlong()

// pub const FIOASYNC: Ioctl = 0x4004667d;
// pub const FIOQSIZE: Ioctl = ;
// pub const TIOCGISO7816: Ioctl = 0x40285443;
// pub const TIOCSISO7816: Ioctl = 0xc0285444;
// pub const TIOCGRS485: Ioctl = 0x40205441;
// pub const TIOCSRS485: Ioctl = 0xc0205442;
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

public val BOTHER: SpeedT = 0x1000u.toCUint()

public val IBSHIFT: TcflagT = 16u.toCUint()

public val IUCLC: TcflagT = 512u.toCUint()

public val XCASE: TcflagT = 4u.toCUint()

// RLIMIT Constants
public val RLIMIT_CPU: RlimitResourceT = 0u.toCUint()

public val RLIMIT_FSIZE: RlimitResourceT = 1u.toCUint()

public val RLIMIT_DATA: RlimitResourceT = 2u.toCUint()

public val RLIMIT_STACK: RlimitResourceT = 3u.toCUint()

public val RLIMIT_CORE: RlimitResourceT = 4u.toCUint()

public val RLIMIT_RSS: RlimitResourceT = 5u.toCUint()

public val RLIMIT_NOFILE: RlimitResourceT = 6u.toCUint()

public val RLIMIT_NPROC: RlimitResourceT = 7u.toCUint()

public val RLIMIT_MEMLOCK: RlimitResourceT = 8u.toCUint()

public val RLIMIT_AS: RlimitResourceT = 9u.toCUint()

public val RLIMIT_LOCKS: RlimitResourceT = 10u.toCUint()

public val RLIMIT_SIGPENDING: RlimitResourceT = 11u.toCUint()

public val RLIMIT_MSGQUEUE: RlimitResourceT = 12u.toCUint()

public val RLIMIT_NICE: RlimitResourceT = 13u.toCUint()

public val RLIMIT_RTPRIO: RlimitResourceT = 14u.toCUint()

public val RLIMIT_RTTIME: RlimitResourceT = 15u.toCUint()

public val RLIM_NLIMITS: RlimitResourceT = 16u.toCUint()

public val RLIMIT_NLIMITS: RlimitResourceT = RLIM_NLIMITS
