package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.PATH_MAX
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.RLIM_INFINITY
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.RlimT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.SpeedT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.TcflagT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.aarch64.MINSIGSTKSZ
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// aio.h
public val LIO_VECTORED: CInt = 4.toCInt()

public val LIO_WRITEV: CInt = 5.toCInt()

public val LIO_READV: CInt = 6.toCInt()

// sys/caprights.h
public val CAP_RIGHTS_VERSION_00: Int = 0

public val CAP_RIGHTS_VERSION: Int = CAP_RIGHTS_VERSION_00

public val CAP_READ: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000001uL))

public val CAP_WRITE: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000002uL))

public val CAP_SEEK_TELL: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000004uL))

public val CAP_SEEK: kotlin.ULong = CAP_SEEK_TELL or 0x0000000000000008uL

public val CAP_PREAD: kotlin.ULong = CAP_SEEK or CAP_READ

public val CAP_PWRITE: kotlin.ULong = CAP_SEEK or CAP_WRITE

public val CAP_MMAP: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000010uL))

public val CAP_MMAP_R: kotlin.ULong = CAP_MMAP or CAP_SEEK or CAP_READ

public val CAP_MMAP_W: kotlin.ULong = CAP_MMAP or CAP_SEEK or CAP_WRITE

public val CAP_MMAP_X: kotlin.ULong = CAP_MMAP or CAP_SEEK or 0x0000000000000020uL

public val CAP_MMAP_RW: kotlin.ULong = CAP_MMAP_R or CAP_MMAP_W

public val CAP_MMAP_RX: kotlin.ULong = CAP_MMAP_R or CAP_MMAP_X

public val CAP_MMAP_WX: kotlin.ULong = CAP_MMAP_W or CAP_MMAP_X

public val CAP_MMAP_RWX: kotlin.ULong = CAP_MMAP_R or CAP_MMAP_W or CAP_MMAP_X

public val CAP_CREATE: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000040uL))

public val CAP_FEXECVE: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000080uL))

public val CAP_FSYNC: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000100uL))

public val CAP_FTRUNCATE: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000200uL))

public val CAP_LOOKUP: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000400uL))

public val CAP_FCHDIR: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000000800uL))

public val CAP_FCHFLAGS: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000001000uL))

public val CAP_CHFLAGSAT: kotlin.ULong = CAP_FCHFLAGS or CAP_LOOKUP

public val CAP_FCHMOD: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000002000uL))

public val CAP_FCHMODAT: kotlin.ULong = CAP_FCHMOD or CAP_LOOKUP

public val CAP_FCHOWN: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000004000uL))

public val CAP_FCHOWNAT: kotlin.ULong = CAP_FCHOWN or CAP_LOOKUP

public val CAP_FCNTL: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000008000uL))

public val CAP_FLOCK: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000010000uL))

public val CAP_FPATHCONF: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000020000uL))

public val CAP_FSCK: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000040000uL))

public val CAP_FSTAT: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000080000uL))

public val CAP_FSTATAT: kotlin.ULong = CAP_FSTAT or CAP_LOOKUP

public val CAP_FSTATFS: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000100000uL))

public val CAP_FUTIMES: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000000200000uL))

public val CAP_FUTIMESAT: kotlin.ULong = CAP_FUTIMES or CAP_LOOKUP

// Note: this was named CAP_LINKAT prior to FreeBSD 11.0.
public val CAP_LINKAT_TARGET: kotlin.ULong = CAP_LOOKUP or 0x0000000000400000uL

public val CAP_MKDIRAT: kotlin.ULong = CAP_LOOKUP or 0x0000000000800000uL

public val CAP_MKFIFOAT: kotlin.ULong = CAP_LOOKUP or 0x0000000001000000uL

public val CAP_MKNODAT: kotlin.ULong = CAP_LOOKUP or 0x0000000002000000uL

// Note: this was named CAP_RENAMEAT prior to FreeBSD 11.0.
public val CAP_RENAMEAT_SOURCE: kotlin.ULong = CAP_LOOKUP or 0x0000000004000000uL

public val CAP_SYMLINKAT: kotlin.ULong = CAP_LOOKUP or 0x0000000008000000uL

public val CAP_UNLINKAT: kotlin.ULong = CAP_LOOKUP or 0x0000000010000000uL

public val CAP_ACCEPT: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000020000000uL))

public val CAP_BIND: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000040000000uL))

public val CAP_CONNECT: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000080000000uL))

public val CAP_GETPEERNAME: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000100000000uL))

public val CAP_GETSOCKNAME: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000200000000uL))

public val CAP_GETSOCKOPT: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000400000000uL))

public val CAP_LISTEN: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000000800000000uL))

public val CAP_PEELOFF: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000001000000000uL))

public val CAP_RECV: kotlin.ULong = CAP_READ

public val CAP_SEND: kotlin.ULong = CAP_WRITE

public val CAP_SETSOCKOPT: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000002000000000uL))

public val CAP_SHUTDOWN: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000004000000000uL))

public val CAP_BINDAT: kotlin.ULong = CAP_LOOKUP or 0x0000008000000000uL

public val CAP_CONNECTAT: kotlin.ULong = CAP_LOOKUP or 0x0000010000000000uL

public val CAP_LINKAT_SOURCE: kotlin.ULong = CAP_LOOKUP or 0x0000020000000000uL

public val CAP_RENAMEAT_TARGET: kotlin.ULong = CAP_LOOKUP or 0x0000040000000000uL

public val CAP_SOCK_CLIENT: kotlin.ULong = CAP_CONNECT or CAP_GETPEERNAME or CAP_GETSOCKNAME or CAP_GETSOCKOPT or CAP_PEELOFF or CAP_RECV or CAP_SEND or CAP_SETSOCKOPT or CAP_SHUTDOWN

public val CAP_SOCK_SERVER: kotlin.ULong = CAP_ACCEPT or CAP_BIND or CAP_GETPEERNAME or CAP_GETSOCKNAME or CAP_GETSOCKOPT or CAP_LISTEN or CAP_PEELOFF or CAP_RECV or CAP_SEND or CAP_SETSOCKOPT or CAP_SHUTDOWN

public val CAP_ALL0: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x000007FFFFFFFFFFuL))

public val CAP_UNUSED0_44: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0000080000000000uL))

public val CAP_UNUSED0_57: kotlin.ULong = ((1uL shl (57 + (0)).toInt()) or (0x0100000000000000uL))

public val CAP_MAC_GET: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000001uL))

public val CAP_MAC_SET: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000002uL))

public val CAP_SEM_GETVALUE: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000004uL))

public val CAP_SEM_POST: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000008uL))

public val CAP_SEM_WAIT: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000010uL))

public val CAP_EVENT: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000020uL))

public val CAP_KQUEUE_EVENT: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000040uL))

public val CAP_IOCTL: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000080uL))

public val CAP_TTYHOOK: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000100uL))

public val CAP_PDGETPID: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000200uL))

public val CAP_PDWAIT: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000400uL))

public val CAP_PDKILL: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000000800uL))

public val CAP_EXTATTR_DELETE: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000001000uL))

public val CAP_EXTATTR_GET: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000002000uL))

public val CAP_EXTATTR_LIST: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000004000uL))

public val CAP_EXTATTR_SET: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000008000uL))

public val CAP_ACL_CHECK: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000010000uL))

public val CAP_ACL_DELETE: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000020000uL))

public val CAP_ACL_GET: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000040000uL))

public val CAP_ACL_SET: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000080000uL))

public val CAP_KQUEUE_CHANGE: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000100000uL))

public val CAP_KQUEUE: kotlin.ULong = CAP_KQUEUE_EVENT or CAP_KQUEUE_CHANGE

public val CAP_ALL1: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x00000000001FFFFFuL))

public val CAP_UNUSED1_22: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0000000000200000uL))

public val CAP_UNUSED1_57: kotlin.ULong = ((1uL shl (57 + (1)).toInt()) or (0x0100000000000000uL))

public val CAP_FCNTL_GETFL: kotlin.UInt = 1u shl 3

public val CAP_FCNTL_SETFL: kotlin.UInt = 1u shl 4

public val CAP_FCNTL_GETOWN: kotlin.UInt = 1u shl 5

public val CAP_FCNTL_SETOWN: kotlin.UInt = 1u shl 6

// sys/devicestat.h
public val DEVSTAT_N_TRANS_FLAGS: CInt = 4.toCInt()

public val DEVSTAT_NAME_LEN: CInt = 16.toCInt()

// sys/cpuset.h
public val CPU_SETSIZE: CInt = 1024.toCInt()

public val SIGEV_THREAD_ID: CInt = 4.toCInt()

public val EXTATTR_NAMESPACE_EMPTY: CInt = 0.toCInt()

public val EXTATTR_NAMESPACE_USER: CInt = 1.toCInt()

public val EXTATTR_NAMESPACE_SYSTEM: CInt = 2.toCInt()

public val PTHREAD_STACK_MIN: SizeT = MINSIGSTKSZ

public val PTHREAD_MUTEX_ADAPTIVE_NP: CInt = 4.toCInt()

public val PTHREAD_MUTEX_STALLED: CInt = 0.toCInt()

public val PTHREAD_MUTEX_ROBUST: CInt = 1.toCInt()

public val SIGSTKSZ: SizeT = MINSIGSTKSZ + 32768u

public val SF_NODISKIO: CInt = 0x00000001.toCInt()

public val SF_MNOWAIT: CInt = 0x00000002.toCInt()

public val SF_SYNC: CInt = 0x00000004.toCInt()

public val SF_USER_READAHEAD: CInt = 0x00000008.toCInt()

public val SF_NOCACHE: CInt = 0x00000010.toCInt()

public val O_CLOEXEC: CInt = 0x00100000.toCInt()

public val O_DIRECTORY: CInt = 0x00020000.toCInt()

public val O_DSYNC: CInt = 0x01000000.toCInt()

public val O_EMPTY_PATH: CInt = 0x02000000.toCInt()

public val O_EXEC: CInt = 0x00040000.toCInt()

public val O_PATH: CInt = 0x00400000.toCInt()

public val O_RESOLVE_BENEATH: CInt = 0x00800000.toCInt()

public val O_SEARCH: CInt = O_EXEC

public val O_TTY_INIT: CInt = 0x00080000.toCInt()

public val O_VERIFY: CInt = 0x00200000.toCInt()

public val F_GETLK: CInt = 11.toCInt()

public val F_SETLK: CInt = 12.toCInt()

public val F_SETLKW: CInt = 13.toCInt()

public val ENOTCAPABLE: CInt = 93.toCInt()

public val ECAPMODE: CInt = 94.toCInt()

public val ENOTRECOVERABLE: CInt = 95.toCInt()

public val EOWNERDEAD: CInt = 96.toCInt()

public val EINTEGRITY: CInt = 97.toCInt()

public val RLIMIT_NPTS: CInt = 11.toCInt()

public val RLIMIT_SWAP: CInt = 12.toCInt()

public val RLIMIT_KQUEUES: CInt = 13.toCInt()

public val RLIMIT_UMTXP: CInt = 14.toCInt()

public val RLIM_NLIMITS: RlimT = 15L

public val RLIM_SAVED_MAX: RlimT = RLIM_INFINITY

public val RLIM_SAVED_CUR: RlimT = RLIM_INFINITY

public val CP_USER: CInt = 0.toCInt()

public val CP_NICE: CInt = 1.toCInt()

public val CP_SYS: CInt = 2.toCInt()

public val CP_INTR: CInt = 3.toCInt()

public val CP_IDLE: CInt = 4.toCInt()

public val CPUSTATES: CInt = 5.toCInt()

public val NI_NOFQDN: CInt = 0x00000001.toCInt()

public val NI_NUMERICHOST: CInt = 0x00000002.toCInt()

public val NI_NAMEREQD: CInt = 0x00000004.toCInt()

public val NI_NUMERICSERV: CInt = 0x00000008.toCInt()

public val NI_DGRAM: CInt = 0x00000010.toCInt()

public val NI_NUMERICSCOPE: CInt = 0x00000020.toCInt()

public val XU_NGROUPS: CInt = 16.toCInt()

public val Q_GETQUOTA: CInt = 0x700.toCInt()

public val Q_SETQUOTA: CInt = 0x800.toCInt()

public val MAP_GUARD: CInt = 0x00002000.toCInt()

public val MAP_EXCL: CInt = 0x00004000.toCInt()

public val MAP_PREFAULT_READ: CInt = 0x00040000.toCInt()

public val MAP_ALIGNMENT_SHIFT: CInt = 24.toCInt()

public val MAP_ALIGNMENT_MASK: CInt = 0xff.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val MAP_ALIGNED_SUPER: CInt = 1.toCInt() shl MAP_ALIGNMENT_SHIFT.toInt()

public val POSIX_FADV_NORMAL: CInt = 0.toCInt()

public val POSIX_FADV_RANDOM: CInt = 1.toCInt()

public val POSIX_FADV_SEQUENTIAL: CInt = 2.toCInt()

public val POSIX_FADV_WILLNEED: CInt = 3.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val POLLINIGNEOF: CShort = 0x2000.toCShort()

public val POLLRDHUP: CShort = 0x4000.toCShort()

public val EVFILT_READ: Short = (-1).toShort()

public val EVFILT_WRITE: Short = (-2).toShort()

public val EVFILT_AIO: Short = (-3).toShort()

public val EVFILT_VNODE: Short = (-4).toShort()

public val EVFILT_PROC: Short = (-5).toShort()

public val EVFILT_SIGNAL: Short = (-6).toShort()

public val EVFILT_TIMER: Short = (-7).toShort()

public val EVFILT_PROCDESC: Short = (-8).toShort()

public val EVFILT_FS: Short = (-9).toShort()

public val EVFILT_LIO: Short = (-10).toShort()

public val EVFILT_USER: Short = (-11).toShort()

public val EVFILT_SENDFILE: Short = (-12).toShort()

public val EVFILT_EMPTY: Short = (-13).toShort()

public val EV_ADD: kotlin.UShort = 0x1u.toUShort()

public val EV_DELETE: kotlin.UShort = 0x2u.toUShort()

public val EV_ENABLE: kotlin.UShort = 0x4u.toUShort()

public val EV_DISABLE: kotlin.UShort = 0x8u.toUShort()

public val EV_FORCEONESHOT: kotlin.UShort = 0x100u.toUShort()

public val EV_KEEPUDATA: kotlin.UShort = 0x200u.toUShort()

public val EV_ONESHOT: kotlin.UShort = 0x10u.toUShort()

public val EV_CLEAR: kotlin.UShort = 0x20u.toUShort()

public val EV_RECEIPT: kotlin.UShort = 0x40u.toUShort()

public val EV_DISPATCH: kotlin.UShort = 0x80u.toUShort()

public val EV_SYSFLAGS: kotlin.UShort = 0xf000u.toUShort()

public val EV_DROP: kotlin.UShort = 0x1000u.toUShort()

public val EV_FLAG1: kotlin.UShort = 0x2000u.toUShort()

public val EV_FLAG2: kotlin.UShort = 0x4000u.toUShort()

public val EV_EOF: kotlin.UShort = 0x8000u.toUShort()

public val EV_ERROR: kotlin.UShort = 0x4000u.toUShort()

public val NOTE_TRIGGER: kotlin.UInt = 0x01000000u

public val NOTE_FFNOP: kotlin.UInt = 0x00000000u

public val NOTE_FFAND: kotlin.UInt = 0x40000000u

public val NOTE_FFOR: kotlin.UInt = 0x80000000u

public val NOTE_FFCOPY: kotlin.UInt = 0xc0000000u

public val NOTE_FFCTRLMASK: kotlin.UInt = 0xc0000000u

public val NOTE_FFLAGSMASK: kotlin.UInt = 0x00ffffffu

public val NOTE_LOWAT: kotlin.UInt = 0x00000001u

public val NOTE_FILE_POLL: kotlin.UInt = 0x00000002u

public val NOTE_DELETE: kotlin.UInt = 0x00000001u

public val NOTE_WRITE: kotlin.UInt = 0x00000002u

public val NOTE_EXTEND: kotlin.UInt = 0x00000004u

public val NOTE_ATTRIB: kotlin.UInt = 0x00000008u

public val NOTE_LINK: kotlin.UInt = 0x00000010u

public val NOTE_RENAME: kotlin.UInt = 0x00000020u

public val NOTE_REVOKE: kotlin.UInt = 0x00000040u

public val NOTE_OPEN: kotlin.UInt = 0x00000080u

public val NOTE_CLOSE: kotlin.UInt = 0x00000100u

public val NOTE_CLOSE_WRITE: kotlin.UInt = 0x00000200u

public val NOTE_READ: kotlin.UInt = 0x00000400u

public val NOTE_EXIT: kotlin.UInt = 0x80000000u

public val NOTE_FORK: kotlin.UInt = 0x40000000u

public val NOTE_EXEC: kotlin.UInt = 0x20000000u

public val NOTE_PDATAMASK: kotlin.UInt = 0x000fffffu

public val NOTE_PCTRLMASK: kotlin.UInt = 0xf0000000u

public val NOTE_TRACK: kotlin.UInt = 0x00000001u

public val NOTE_TRACKERR: kotlin.UInt = 0x00000002u

public val NOTE_CHILD: kotlin.UInt = 0x00000004u

public val NOTE_SECONDS: kotlin.UInt = 0x00000001u

public val NOTE_MSECONDS: kotlin.UInt = 0x00000002u

public val NOTE_USECONDS: kotlin.UInt = 0x00000004u

public val NOTE_NSECONDS: kotlin.UInt = 0x00000008u

public val NOTE_ABSTIME: kotlin.UInt = 0x00000010u

public val MADV_PROTECT: CInt = 10.toCInt()

public val CTL_UNSPEC: CInt = 0.toCInt()

public val CTL_SYSCTL: CInt = 0.toCInt()

public val CTL_KERN: CInt = 1.toCInt()

public val CTL_VM: CInt = 2.toCInt()

public val CTL_VFS: CInt = 3.toCInt()

public val CTL_NET: CInt = 4.toCInt()

public val CTL_DEBUG: CInt = 5.toCInt()

public val CTL_HW: CInt = 6.toCInt()

public val CTL_MACHDEP: CInt = 7.toCInt()

public val CTL_USER: CInt = 8.toCInt()

public val CTL_P1003_1B: CInt = 9.toCInt()

// sys/sysctl.h
public val CTL_MAXNAME: CInt = 24.toCInt()

public val CTLTYPE: CInt = 0xf.toCInt()

public val CTLTYPE_NODE: CInt = 1.toCInt()

public val CTLTYPE_INT: CInt = 2.toCInt()

public val CTLTYPE_STRING: CInt = 3.toCInt()

public val CTLTYPE_S64: CInt = 4.toCInt()

public val CTLTYPE_OPAQUE: CInt = 5.toCInt()

public val CTLTYPE_STRUCT: CInt = CTLTYPE_OPAQUE

public val CTLTYPE_UINT: CInt = 6.toCInt()

public val CTLTYPE_LONG: CInt = 7.toCInt()

public val CTLTYPE_ULONG: CInt = 8.toCInt()

public val CTLTYPE_U64: CInt = 9.toCInt()

public val CTLTYPE_U8: CInt = 0xa.toCInt()

public val CTLTYPE_U16: CInt = 0xb.toCInt()

public val CTLTYPE_S8: CInt = 0xc.toCInt()

public val CTLTYPE_S16: CInt = 0xd.toCInt()

public val CTLTYPE_S32: CInt = 0xe.toCInt()

public val CTLTYPE_U32: CInt = 0xf.toCInt()

public val CTLFLAG_RD: CInt = 0x80000000L.toCInt()

public val CTLFLAG_WR: CInt = 0x40000000.toCInt()

public val CTLFLAG_RW: CInt = CTLFLAG_RD or CTLFLAG_WR

public val CTLFLAG_DORMANT: CInt = 0x20000000.toCInt()

public val CTLFLAG_ANYBODY: CInt = 0x10000000.toCInt()

public val CTLFLAG_SECURE: CInt = 0x08000000.toCInt()

public val CTLFLAG_PRISON: CInt = 0x04000000.toCInt()

public val CTLFLAG_DYN: CInt = 0x02000000.toCInt()

public val CTLFLAG_SKIP: CInt = 0x01000000.toCInt()

public val CTLMASK_SECURE: CInt = 0x00F00000.toCInt()

public val CTLFLAG_TUN: CInt = 0x00080000.toCInt()

public val CTLFLAG_RDTUN: CInt = CTLFLAG_RD or CTLFLAG_TUN

public val CTLFLAG_RWTUN: CInt = CTLFLAG_RW or CTLFLAG_TUN

public val CTLFLAG_MPSAFE: CInt = 0x00040000.toCInt()

public val CTLFLAG_VNET: CInt = 0x00020000.toCInt()

public val CTLFLAG_DYING: CInt = 0x00010000.toCInt()

public val CTLFLAG_CAPRD: CInt = 0x00008000.toCInt()

public val CTLFLAG_CAPWR: CInt = 0x00004000.toCInt()

public val CTLFLAG_STATS: CInt = 0x00002000.toCInt()

public val CTLFLAG_NOFETCH: CInt = 0x00001000.toCInt()

public val CTLFLAG_CAPRW: CInt = CTLFLAG_CAPRD or CTLFLAG_CAPWR

public val CTLFLAG_NEEDGIANT: CInt = 0x00000800.toCInt()

public val CTLSHIFT_SECURE: CInt = 20.toCInt()

public val CTLFLAG_SECURE1: CInt = CTLFLAG_SECURE or (0.toCInt() shl CTLSHIFT_SECURE.toInt())

public val CTLFLAG_SECURE2: CInt = CTLFLAG_SECURE or (1.toCInt() shl CTLSHIFT_SECURE.toInt())

public val CTLFLAG_SECURE3: CInt = CTLFLAG_SECURE or (2.toCInt() shl CTLSHIFT_SECURE.toInt())

public val OID_AUTO: CInt = -1.toCInt()

public val CTL_SYSCTL_DEBUG: CInt = 0.toCInt()

public val CTL_SYSCTL_NAME: CInt = 1.toCInt()

public val CTL_SYSCTL_NEXT: CInt = 2.toCInt()

public val CTL_SYSCTL_NAME2OID: CInt = 3.toCInt()

public val CTL_SYSCTL_OIDFMT: CInt = 4.toCInt()

public val CTL_SYSCTL_OIDDESCR: CInt = 5.toCInt()

public val CTL_SYSCTL_OIDLABEL: CInt = 6.toCInt()

public val CTL_SYSCTL_NEXTNOSKIP: CInt = 7.toCInt()

public val KERN_OSTYPE: CInt = 1.toCInt()

public val KERN_OSRELEASE: CInt = 2.toCInt()

public val KERN_OSREV: CInt = 3.toCInt()

public val KERN_VERSION: CInt = 4.toCInt()

public val KERN_MAXVNODES: CInt = 5.toCInt()

public val KERN_MAXPROC: CInt = 6.toCInt()

public val KERN_MAXFILES: CInt = 7.toCInt()

public val KERN_ARGMAX: CInt = 8.toCInt()

public val KERN_SECURELVL: CInt = 9.toCInt()

public val KERN_HOSTNAME: CInt = 10.toCInt()

public val KERN_HOSTID: CInt = 11.toCInt()

public val KERN_CLOCKRATE: CInt = 12.toCInt()

public val KERN_VNODE: CInt = 13.toCInt()

public val KERN_PROC: CInt = 14.toCInt()

public val KERN_FILE: CInt = 15.toCInt()

public val KERN_PROF: CInt = 16.toCInt()

public val KERN_POSIX1: CInt = 17.toCInt()

public val KERN_NGROUPS: CInt = 18.toCInt()

public val KERN_JOB_CONTROL: CInt = 19.toCInt()

public val KERN_SAVED_IDS: CInt = 20.toCInt()

public val KERN_BOOTTIME: CInt = 21.toCInt()

public val KERN_NISDOMAINNAME: CInt = 22.toCInt()

public val KERN_UPDATEINTERVAL: CInt = 23.toCInt()

public val KERN_OSRELDATE: CInt = 24.toCInt()

public val KERN_NTP_PLL: CInt = 25.toCInt()

public val KERN_BOOTFILE: CInt = 26.toCInt()

public val KERN_MAXFILESPERPROC: CInt = 27.toCInt()

public val KERN_MAXPROCPERUID: CInt = 28.toCInt()

public val KERN_DUMPDEV: CInt = 29.toCInt()

public val KERN_IPC: CInt = 30.toCInt()

public val KERN_DUMMY: CInt = 31.toCInt()

public val KERN_PS_STRINGS: CInt = 32.toCInt()

public val KERN_USRSTACK: CInt = 33.toCInt()

public val KERN_LOGSIGEXIT: CInt = 34.toCInt()

public val KERN_IOV_MAX: CInt = 35.toCInt()

public val KERN_HOSTUUID: CInt = 36.toCInt()

public val KERN_ARND: CInt = 37.toCInt()

public val KERN_MAXPHYS: CInt = 38.toCInt()

public val KERN_PROC_ALL: CInt = 0.toCInt()

public val KERN_PROC_PID: CInt = 1.toCInt()

public val KERN_PROC_PGRP: CInt = 2.toCInt()

public val KERN_PROC_SESSION: CInt = 3.toCInt()

public val KERN_PROC_TTY: CInt = 4.toCInt()

public val KERN_PROC_UID: CInt = 5.toCInt()

public val KERN_PROC_RUID: CInt = 6.toCInt()

public val KERN_PROC_ARGS: CInt = 7.toCInt()

public val KERN_PROC_PROC: CInt = 8.toCInt()

public val KERN_PROC_SV_NAME: CInt = 9.toCInt()

public val KERN_PROC_RGID: CInt = 10.toCInt()

public val KERN_PROC_GID: CInt = 11.toCInt()

public val KERN_PROC_PATHNAME: CInt = 12.toCInt()

public val KERN_PROC_OVMMAP: CInt = 13.toCInt()

public val KERN_PROC_OFILEDESC: CInt = 14.toCInt()

public val KERN_PROC_KSTACK: CInt = 15.toCInt()

public val KERN_PROC_INC_THREAD: CInt = 0x10.toCInt()

public val KERN_PROC_VMMAP: CInt = 32.toCInt()

public val KERN_PROC_FILEDESC: CInt = 33.toCInt()

public val KERN_PROC_GROUPS: CInt = 34.toCInt()

public val KERN_PROC_ENV: CInt = 35.toCInt()

public val KERN_PROC_AUXV: CInt = 36.toCInt()

public val KERN_PROC_RLIMIT: CInt = 37.toCInt()

public val KERN_PROC_PS_STRINGS: CInt = 38.toCInt()

public val KERN_PROC_UMASK: CInt = 39.toCInt()

public val KERN_PROC_OSREL: CInt = 40.toCInt()

public val KERN_PROC_SIGTRAMP: CInt = 41.toCInt()

public val KERN_PROC_CWD: CInt = 42.toCInt()

public val KERN_PROC_NFDS: CInt = 43.toCInt()

public val KERN_PROC_SIGFASTBLK: CInt = 44.toCInt()

public val KIPC_MAXSOCKBUF: CInt = 1.toCInt()

public val KIPC_SOCKBUF_WASTE: CInt = 2.toCInt()

public val KIPC_SOMAXCONN: CInt = 3.toCInt()

public val KIPC_MAX_LINKHDR: CInt = 4.toCInt()

public val KIPC_MAX_PROTOHDR: CInt = 5.toCInt()

public val KIPC_MAX_HDR: CInt = 6.toCInt()

public val KIPC_MAX_DATALEN: CInt = 7.toCInt()

public val HW_MACHINE: CInt = 1.toCInt()

public val HW_MODEL: CInt = 2.toCInt()

public val HW_NCPU: CInt = 3.toCInt()

public val HW_BYTEORDER: CInt = 4.toCInt()

public val HW_PHYSMEM: CInt = 5.toCInt()

public val HW_USERMEM: CInt = 6.toCInt()

public val HW_PAGESIZE: CInt = 7.toCInt()

public val HW_DISKNAMES: CInt = 8.toCInt()

public val HW_DISKSTATS: CInt = 9.toCInt()

public val HW_FLOATINGPT: CInt = 10.toCInt()

public val HW_MACHINE_ARCH: CInt = 11.toCInt()

public val HW_REALMEM: CInt = 12.toCInt()

public val USER_CS_PATH: CInt = 1.toCInt()

public val USER_BC_BASE_MAX: CInt = 2.toCInt()

public val USER_BC_DIM_MAX: CInt = 3.toCInt()

public val USER_BC_SCALE_MAX: CInt = 4.toCInt()

public val USER_BC_STRING_MAX: CInt = 5.toCInt()

public val USER_COLL_WEIGHTS_MAX: CInt = 6.toCInt()

public val USER_EXPR_NEST_MAX: CInt = 7.toCInt()

public val USER_LINE_MAX: CInt = 8.toCInt()

public val USER_RE_DUP_MAX: CInt = 9.toCInt()

public val USER_POSIX2_VERSION: CInt = 10.toCInt()

public val USER_POSIX2_C_BIND: CInt = 11.toCInt()

public val USER_POSIX2_C_DEV: CInt = 12.toCInt()

public val USER_POSIX2_CHAR_TERM: CInt = 13.toCInt()

public val USER_POSIX2_FORT_DEV: CInt = 14.toCInt()

public val USER_POSIX2_FORT_RUN: CInt = 15.toCInt()

public val USER_POSIX2_LOCALEDEF: CInt = 16.toCInt()

public val USER_POSIX2_SW_DEV: CInt = 17.toCInt()

public val USER_POSIX2_UPE: CInt = 18.toCInt()

public val USER_STREAM_MAX: CInt = 19.toCInt()

public val USER_TZNAME_MAX: CInt = 20.toCInt()

public val USER_LOCALBASE: CInt = 21.toCInt()

public val CTL_P1003_1B_ASYNCHRONOUS_IO: CInt = 1.toCInt()

public val CTL_P1003_1B_MAPPED_FILES: CInt = 2.toCInt()

public val CTL_P1003_1B_MEMLOCK: CInt = 3.toCInt()

public val CTL_P1003_1B_MEMLOCK_RANGE: CInt = 4.toCInt()

public val CTL_P1003_1B_MEMORY_PROTECTION: CInt = 5.toCInt()

public val CTL_P1003_1B_MESSAGE_PASSING: CInt = 6.toCInt()

public val CTL_P1003_1B_PRIORITIZED_IO: CInt = 7.toCInt()

public val CTL_P1003_1B_PRIORITY_SCHEDULING: CInt = 8.toCInt()

public val CTL_P1003_1B_REALTIME_SIGNALS: CInt = 9.toCInt()

public val CTL_P1003_1B_SEMAPHORES: CInt = 10.toCInt()

public val CTL_P1003_1B_FSYNC: CInt = 11.toCInt()

public val CTL_P1003_1B_SHARED_MEMORY_OBJECTS: CInt = 12.toCInt()

public val CTL_P1003_1B_SYNCHRONIZED_IO: CInt = 13.toCInt()

public val CTL_P1003_1B_TIMERS: CInt = 14.toCInt()

public val CTL_P1003_1B_AIO_LISTIO_MAX: CInt = 15.toCInt()

public val CTL_P1003_1B_AIO_MAX: CInt = 16.toCInt()

public val CTL_P1003_1B_AIO_PRIO_DELTA_MAX: CInt = 17.toCInt()

public val CTL_P1003_1B_DELAYTIMER_MAX: CInt = 18.toCInt()

public val CTL_P1003_1B_MQ_OPEN_MAX: CInt = 19.toCInt()

public val CTL_P1003_1B_PAGESIZE: CInt = 20.toCInt()

public val CTL_P1003_1B_RTSIG_MAX: CInt = 21.toCInt()

public val CTL_P1003_1B_SEM_NSEMS_MAX: CInt = 22.toCInt()

public val CTL_P1003_1B_SEM_VALUE_MAX: CInt = 23.toCInt()

public val CTL_P1003_1B_SIGQUEUE_MAX: CInt = 24.toCInt()

public val CTL_P1003_1B_TIMER_MAX: CInt = 25.toCInt()

public val TIOCGPTN: CUlong = 0x4004740fu.toCUlong()

public val TIOCPTMASTER: CUlong = 0x2000741cu.toCUlong()

public val TIOCSIG: CUlong = 0x2004745fu.toCUlong()

public val TIOCM_DCD: CInt = 0x40.toCInt()

public val H4DISC: CInt = 0x7.toCInt()

public val VM_TOTAL: CInt = 1.toCInt()

public val BIOCSETFNR: CUlong = 0x80104282u.toCUlong()

public val FIODGNAME: CUlong = 0x80106678u.toCUlong()

public val FIONWRITE: CUlong = 0x40046677u.toCUlong()

public val FIONSPACE: CUlong = 0x40046676u.toCUlong()

public val FIOSEEKDATA: CUlong = 0xc0086661u.toCUlong()

public val FIOSEEKHOLE: CUlong = 0xc0086662u.toCUlong()

public val FIOSSHMLPGCNF: CUlong = 0x80306664u.toCUlong()

public val JAIL_API_VERSION: kotlin.UInt = 2u

public val JAIL_CREATE: CInt = 0x01.toCInt()

public val JAIL_UPDATE: CInt = 0x02.toCInt()

public val JAIL_ATTACH: CInt = 0x04.toCInt()

public val JAIL_DYING: CInt = 0x08.toCInt()

public val JAIL_SYS_DISABLE: CInt = 0.toCInt()

public val JAIL_SYS_NEW: CInt = 1.toCInt()

public val JAIL_SYS_INHERIT: CInt = 2.toCInt()

public val MNT_ACLS: CInt = 0x08000000.toCInt()

public val MNT_BYFSID: CInt = 0x08000000.toCInt()

public val MNT_GJOURNAL: CInt = 0x02000000.toCInt()

public val MNT_MULTILABEL: CInt = 0x04000000.toCInt()

public val MNT_NFS4ACLS: CInt = 0x00000010.toCInt()

public val MNT_SNAPSHOT: CInt = 0x01000000.toCInt()

public val MNT_UNION: CInt = 0x00000020.toCInt()

public val MNT_NONBUSY: CInt = 0x04000000.toCInt()

public val SCM_BINTIME: CInt = 0x04.toCInt()

public val SCM_REALTIME: CInt = 0x05.toCInt()

public val SCM_MONOTONIC: CInt = 0x06.toCInt()

public val SCM_TIME_INFO: CInt = 0x07.toCInt()

public val SCM_CREDS2: CInt = 0x08.toCInt()

public val SO_BINTIME: CInt = 0x2000.toCInt()

public val SO_NO_OFFLOAD: CInt = 0x4000.toCInt()

public val SO_NO_DDP: CInt = 0x8000.toCInt()

public val SO_REUSEPORT_LB: CInt = 0x10000.toCInt()

public val SO_LABEL: CInt = 0x1009.toCInt()

public val SO_PEERLABEL: CInt = 0x1010.toCInt()

public val SO_LISTENQLIMIT: CInt = 0x1011.toCInt()

public val SO_LISTENQLEN: CInt = 0x1012.toCInt()

public val SO_LISTENINCQLEN: CInt = 0x1013.toCInt()

public val SO_SETFIB: CInt = 0x1014.toCInt()

public val SO_USER_COOKIE: CInt = 0x1015.toCInt()

public val SO_PROTOCOL: CInt = 0x1016.toCInt()

public val SO_PROTOTYPE: CInt = SO_PROTOCOL

public val SO_TS_CLOCK: CInt = 0x1017.toCInt()

public val SO_DOMAIN: CInt = 0x1019.toCInt()

public val SO_SPLICE: CInt = 0x1023.toCInt()

public val SO_VENDOR: CInt = 0x80000000L.toCInt()

public val SO_TS_REALTIME_MICRO: CInt = 0.toCInt()

public val SO_TS_BINTIME: CInt = 1.toCInt()

public val SO_TS_REALTIME: CInt = 2.toCInt()

public val SO_TS_MONOTONIC: CInt = 3.toCInt()

public val SO_TS_DEFAULT: CInt = SO_TS_REALTIME_MICRO

public val SO_TS_CLOCK_MAX: CInt = SO_TS_MONOTONIC

public val LOCAL_CREDS: CInt = 2.toCInt()

public val LOCAL_CREDS_PERSISTENT: CInt = 3.toCInt()

public val LOCAL_CONNWAIT: CInt = 4.toCInt()

public val LOCAL_VENDOR: CInt = SO_VENDOR

public val PL_EVENT_NONE: CInt = 0.toCInt()

public val PL_EVENT_SIGNAL: CInt = 1.toCInt()

public val PL_FLAG_SA: CInt = 0x01.toCInt()

public val PL_FLAG_BOUND: CInt = 0x02.toCInt()

public val PL_FLAG_SCE: CInt = 0x04.toCInt()

public val PL_FLAG_SCX: CInt = 0x08.toCInt()

public val PL_FLAG_EXEC: CInt = 0x10.toCInt()

public val PL_FLAG_SI: CInt = 0x20.toCInt()

public val PL_FLAG_FORKED: CInt = 0x40.toCInt()

public val PL_FLAG_CHILD: CInt = 0x80.toCInt()

public val PL_FLAG_BORN: CInt = 0x100.toCInt()

public val PL_FLAG_EXITED: CInt = 0x200.toCInt()

public val PL_FLAG_VFORKED: CInt = 0x400.toCInt()

public val PL_FLAG_VFORK_DONE: CInt = 0x800.toCInt()

public val PT_LWPINFO: CInt = 13.toCInt()

public val PT_GETNUMLWPS: CInt = 14.toCInt()

public val PT_GETLWPLIST: CInt = 15.toCInt()

public val PT_CLEARSTEP: CInt = 16.toCInt()

public val PT_SETSTEP: CInt = 17.toCInt()

public val PT_SUSPEND: CInt = 18.toCInt()

public val PT_RESUME: CInt = 19.toCInt()

public val PT_TO_SCE: CInt = 20.toCInt()

public val PT_TO_SCX: CInt = 21.toCInt()

public val PT_SYSCALL: CInt = 22.toCInt()

public val PT_FOLLOW_FORK: CInt = 23.toCInt()

public val PT_LWP_EVENTS: CInt = 24.toCInt()

public val PT_GET_EVENT_MASK: CInt = 25.toCInt()

public val PT_SET_EVENT_MASK: CInt = 26.toCInt()

public val PT_GET_SC_ARGS: CInt = 27.toCInt()

public val PT_GET_SC_RET: CInt = 28.toCInt()

public val PT_COREDUMP: CInt = 29.toCInt()

public val PT_GETREGS: CInt = 33.toCInt()

public val PT_SETREGS: CInt = 34.toCInt()

public val PT_GETFPREGS: CInt = 35.toCInt()

public val PT_SETFPREGS: CInt = 36.toCInt()

public val PT_GETDBREGS: CInt = 37.toCInt()

public val PT_SETDBREGS: CInt = 38.toCInt()

public val PT_VM_TIMESTAMP: CInt = 40.toCInt()

public val PT_VM_ENTRY: CInt = 41.toCInt()

public val PT_GETREGSET: CInt = 42.toCInt()

public val PT_SETREGSET: CInt = 43.toCInt()

public val PT_SC_REMOTE: CInt = 44.toCInt()

public val PT_FIRSTMACH: CInt = 64.toCInt()

public val PTRACE_EXEC: CInt = 0x0001.toCInt()

public val PTRACE_SCE: CInt = 0x0002.toCInt()

public val PTRACE_SCX: CInt = 0x0004.toCInt()

public val PTRACE_SYSCALL: CInt = PTRACE_SCE or PTRACE_SCX

public val PTRACE_FORK: CInt = 0x0008.toCInt()

public val PTRACE_LWP: CInt = 0x0010.toCInt()

public val PTRACE_VFORK: CInt = 0x0020.toCInt()

public val PTRACE_DEFAULT: CInt = PTRACE_EXEC

public val PC_COMPRESS: kotlin.UInt = 0x00000001u

public val PC_ALL: kotlin.UInt = 0x00000002u

public val PROC_SPROTECT: CInt = 1.toCInt()

public val PROC_REAP_ACQUIRE: CInt = 2.toCInt()

public val PROC_REAP_RELEASE: CInt = 3.toCInt()

public val PROC_REAP_STATUS: CInt = 4.toCInt()

public val PROC_REAP_GETPIDS: CInt = 5.toCInt()

public val PROC_REAP_KILL: CInt = 6.toCInt()

public val PROC_TRACE_CTL: CInt = 7.toCInt()

public val PROC_TRACE_STATUS: CInt = 8.toCInt()

public val PROC_TRAPCAP_CTL: CInt = 9.toCInt()

public val PROC_TRAPCAP_STATUS: CInt = 10.toCInt()

public val PROC_PDEATHSIG_CTL: CInt = 11.toCInt()

public val PROC_PDEATHSIG_STATUS: CInt = 12.toCInt()

public val PROC_ASLR_CTL: CInt = 13.toCInt()

public val PROC_ASLR_STATUS: CInt = 14.toCInt()

public val PROC_PROTMAX_CTL: CInt = 15.toCInt()

public val PROC_PROTMAX_STATUS: CInt = 16.toCInt()

public val PROC_STACKGAP_CTL: CInt = 17.toCInt()

public val PROC_STACKGAP_STATUS: CInt = 18.toCInt()

public val PROC_NO_NEW_PRIVS_CTL: CInt = 19.toCInt()

public val PROC_NO_NEW_PRIVS_STATUS: CInt = 20.toCInt()

public val PROC_WXMAP_CTL: CInt = 21.toCInt()

public val PROC_WXMAP_STATUS: CInt = 22.toCInt()

public val PROC_PROCCTL_MD_MIN: CInt = 0x10000000.toCInt()

public val PPROT_SET: CInt = 1.toCInt()

public val PPROT_CLEAR: CInt = 2.toCInt()

public val PPROT_DESCEND: CInt = 0x10.toCInt()

public val PPROT_INHERIT: CInt = 0x20.toCInt()

public val PROC_TRACE_CTL_ENABLE: CInt = 1.toCInt()

public val PROC_TRACE_CTL_DISABLE: CInt = 2.toCInt()

public val PROC_TRACE_CTL_DISABLE_EXEC: CInt = 3.toCInt()

public val PROC_TRAPCAP_CTL_ENABLE: CInt = 1.toCInt()

public val PROC_TRAPCAP_CTL_DISABLE: CInt = 2.toCInt()

public val PROC_ASLR_FORCE_ENABLE: CInt = 1.toCInt()

public val PROC_ASLR_FORCE_DISABLE: CInt = 2.toCInt()

public val PROC_ASLR_NOFORCE: CInt = 3.toCInt()

public val PROC_ASLR_ACTIVE: CInt = 0x80000000L.toCInt()

public val PROC_PROTMAX_FORCE_ENABLE: CInt = 1.toCInt()

public val PROC_PROTMAX_FORCE_DISABLE: CInt = 2.toCInt()

public val PROC_PROTMAX_NOFORCE: CInt = 3.toCInt()

public val PROC_PROTMAX_ACTIVE: CInt = 0x80000000L.toCInt()

public val PROC_STACKGAP_ENABLE: CInt = 0x0001.toCInt()

public val PROC_STACKGAP_DISABLE: CInt = 0x0002.toCInt()

public val PROC_STACKGAP_ENABLE_EXEC: CInt = 0x0004.toCInt()

public val PROC_STACKGAP_DISABLE_EXEC: CInt = 0x0008.toCInt()

public val PROC_NO_NEW_PRIVS_ENABLE: CInt = 1.toCInt()

public val PROC_NO_NEW_PRIVS_DISABLE: CInt = 2.toCInt()

public val PROC_WX_MAPPINGS_PERMIT: CInt = 0x0001.toCInt()

public val PROC_WX_MAPPINGS_DISALLOW_EXEC: CInt = 0x0002.toCInt()

public val PROC_WXORX_ENFORCE: CInt = 0x80000000L.toCInt()

public val AF_SLOW: CInt = 33.toCInt()

public val AF_SCLUSTER: CInt = 34.toCInt()

public val AF_ARP: CInt = 35.toCInt()

public val AF_BLUETOOTH: CInt = 36.toCInt()

public val AF_IEEE80211: CInt = 37.toCInt()

public val AF_INET_SDP: CInt = 40.toCInt()

public val AF_INET6_SDP: CInt = 42.toCInt()

// sys/net/if.h
public val IF_MAXUNIT: CInt = 0x7fff.toCInt()

/**
 * (n) interface is up
 */
public val IFF_UP: CInt = 0x1.toCInt()

/**
 * (i) broadcast address valid
 */
public val IFF_BROADCAST: CInt = 0x2.toCInt()

/**
 * (n) turn on debugging
 */
public val IFF_DEBUG: CInt = 0x4.toCInt()

/**
 * (i) is a loopback net
 */
public val IFF_LOOPBACK: CInt = 0x8.toCInt()

/**
 * (i) is a point-to-point link
 */
public val IFF_POINTOPOINT: CInt = 0x10.toCInt()

/**
 * (i) calls ifInput in net epoch
 */
public val IFF_KNOWSEPOCH: CInt = 0x20.toCInt()

/**
 * (d) resources allocated
 */
public val IFF_RUNNING: CInt = 0x40.toCInt()

/**
 * (d) resources allocate
 */
public val IFF_DRV_RUNNING: CInt = 0x40.toCInt()

/**
 * (n) no address resolution protocol
 */
public val IFF_NOARP: CInt = 0x80.toCInt()

/**
 * (n) receive all packets
 */
public val IFF_PROMISC: CInt = 0x100.toCInt()

/**
 * (n) receive all multicast packets
 */
public val IFF_ALLMULTI: CInt = 0x200.toCInt()

/**
 * (d) tx hardware queue is full
 */
public val IFF_OACTIVE: CInt = 0x400.toCInt()

/**
 * (d) tx hardware queue is full
 */
public val IFF_DRV_OACTIVE: CInt = 0x400.toCInt()

/**
 * (i) can't hear own transmissions
 */
public val IFF_SIMPLEX: CInt = 0x800.toCInt()

/**
 * per link layer defined bit
 */
public val IFF_LINK0: CInt = 0x1000.toCInt()

/**
 * per link layer defined bit
 */
public val IFF_LINK1: CInt = 0x2000.toCInt()

/**
 * per link layer defined bit
 */
public val IFF_LINK2: CInt = 0x4000.toCInt()

/**
 * use alternate physical connection
 */
public val IFF_ALTPHYS: CInt = IFF_LINK2

/**
 * (i) supports multicast
 */
public val IFF_MULTICAST: CInt = 0x8000.toCInt()

/**
 * (i) unconfigurable using ioctl(2)
 */
public val IFF_CANTCONFIG: CInt = 0x10000.toCInt()

/**
 * (n) user-requested promisc mode
 */
public val IFF_PPROMISC: CInt = 0x20000.toCInt()

/**
 * (n) user-requested monitor mode
 */
public val IFF_MONITOR: CInt = 0x40000.toCInt()

/**
 * (n) static ARP
 */
public val IFF_STATICARP: CInt = 0x80000.toCInt()

/**
 * (n) interface is winding down
 */
public val IFF_DYING: CInt = 0x200000.toCInt()

/**
 * (n) interface is being renamed
 */
public val IFF_RENAMING: CInt = 0x400000.toCInt()

/**
 * interface is not part of any groups
 */
public val IFF_NOGROUP: CInt = 0x800000.toCInt()

/**
 * link invalid/unknown
 */
public val LINK_STATE_UNKNOWN: CInt = 0.toCInt()

/**
 * link is down
 */
public val LINK_STATE_DOWN: CInt = 1.toCInt()

/**
 * link is up
 */
public val LINK_STATE_UP: CInt = 2.toCInt()

/**
 * can offload checksum on RX
 */
public val IFCAP_RXCSUM: CInt = 0x00001.toCInt()

/**
 * can offload checksum on TX
 */
public val IFCAP_TXCSUM: CInt = 0x00002.toCInt()

/**
 * can be a network console
 */
public val IFCAP_NETCONS: CInt = 0x00004.toCInt()

/**
 * VLAN-compatible MTU
 */
public val IFCAP_VLAN_MTU: CInt = 0x00008.toCInt()

/**
 * hardware VLAN tag support
 */
public val IFCAP_VLAN_HWTAGGING: CInt = 0x00010.toCInt()

/**
 * 9000 byte MTU supported
 */
public val IFCAP_JUMBO_MTU: CInt = 0x00020.toCInt()

/**
 * driver supports polling
 */
public val IFCAP_POLLING: CInt = 0x00040.toCInt()

/**
 * can do IFCAP_HWCSUM on VLANs
 */
public val IFCAP_VLAN_HWCSUM: CInt = 0x00080.toCInt()

/**
 * can do TCP Segmentation Offload
 */
public val IFCAP_TSO4: CInt = 0x00100.toCInt()

/**
 * can do TCP6 Segmentation Offload
 */
public val IFCAP_TSO6: CInt = 0x00200.toCInt()

/**
 * can do Large Receive Offload
 */
public val IFCAP_LRO: CInt = 0x00400.toCInt()

/**
 * wake on any unicast frame
 */
public val IFCAP_WOL_UCAST: CInt = 0x00800.toCInt()

/**
 * wake on any multicast frame
 */
public val IFCAP_WOL_MCAST: CInt = 0x01000.toCInt()

/**
 * wake on any Magic Packet
 */
public val IFCAP_WOL_MAGIC: CInt = 0x02000.toCInt()

/**
 * interface can offload TCP
 */
public val IFCAP_TOE4: CInt = 0x04000.toCInt()

/**
 * interface can offload TCP6
 */
public val IFCAP_TOE6: CInt = 0x08000.toCInt()

/**
 * interface hw can filter vlan tag
 */
public val IFCAP_VLAN_HWFILTER: CInt = 0x10000.toCInt()

/**
 * can do SIOCGIFCAPNV/SIOCSIFCAPNV
 */
public val IFCAP_NV: CInt = 0x20000.toCInt()

/**
 * can do IFCAP_TSO on VLANs
 */
public val IFCAP_VLAN_HWTSO: CInt = 0x40000.toCInt()

/**
 * the runtime link state is dynamic
 */
public val IFCAP_LINKSTATE: CInt = 0x80000.toCInt()

/**
 * netmap mode supported/enabled
 */
public val IFCAP_NETMAP: CInt = 0x100000.toCInt()

/**
 * can offload checksum on IPv6 RX
 */
public val IFCAP_RXCSUM_IPV6: CInt = 0x200000.toCInt()

/**
 * can offload checksum on IPv6 TX
 */
public val IFCAP_TXCSUM_IPV6: CInt = 0x400000.toCInt()

/**
 * manages counters internally
 */
public val IFCAP_HWSTATS: CInt = 0x800000.toCInt()

/**
 * hardware supports TX rate limiting
 */
public val IFCAP_TXRTLMT: CInt = 0x1000000.toCInt()

/**
 * hardware rx timestamping
 */
public val IFCAP_HWRXTSTMP: CInt = 0x2000000.toCInt()

/**
 * understands M_EXTPG mbufs
 */
public val IFCAP_MEXTPG: CInt = 0x4000000.toCInt()

/**
 * can do TLS encryption and segmentation for TCP
 */
public val IFCAP_TXTLS4: CInt = 0x8000000.toCInt()

/**
 * can do TLS encryption and segmentation for TCP6
 */
public val IFCAP_TXTLS6: CInt = 0x10000000.toCInt()

/**
 * can do IFCAN_HWCSUM on VXLANs
 */
public val IFCAP_VXLAN_HWCSUM: CInt = 0x20000000.toCInt()

/**
 * can do IFCAP_TSO on VXLANs
 */
public val IFCAP_VXLAN_HWTSO: CInt = 0x40000000.toCInt()

/**
 * can do TLS with rate limiting
 */
public val IFCAP_TXTLS_RTLMT: CInt = 0x80000000L.toCInt()

public val IFCAP_HWCSUM_IPV6: CInt = IFCAP_RXCSUM_IPV6 or IFCAP_TXCSUM_IPV6

public val IFCAP_HWCSUM: CInt = IFCAP_RXCSUM or IFCAP_TXCSUM

public val IFCAP_TSO: CInt = IFCAP_TSO4 or IFCAP_TSO6

public val IFCAP_WOL: CInt = IFCAP_WOL_UCAST or IFCAP_WOL_MCAST or IFCAP_WOL_MAGIC

public val IFCAP_TOE: CInt = IFCAP_TOE4 or IFCAP_TOE6

public val IFCAP_TXTLS: CInt = IFCAP_TXTLS4 or IFCAP_TXTLS6

public val IFCAP_CANTCHANGE: CInt = IFCAP_NETMAP or IFCAP_NV

public val IFQ_MAXLEN: CInt = 50.toCInt()

public val IFNET_SLOWHZ: CInt = 1.toCInt()

public val IFAN_ARRIVAL: CInt = 0.toCInt()

public val IFAN_DEPARTURE: CInt = 1.toCInt()

public val IFSTATMAX: CInt = 800.toCInt()

public val RSS_FUNC_NONE: CInt = 0.toCInt()

public val RSS_FUNC_PRIVATE: CInt = 1.toCInt()

public val RSS_FUNC_TOEPLITZ: CInt = 2.toCInt()

public val RSS_TYPE_IPV4: CInt = 0x00000001.toCInt()

public val RSS_TYPE_TCP_IPV4: CInt = 0x00000002.toCInt()

public val RSS_TYPE_IPV6: CInt = 0x00000004.toCInt()

public val RSS_TYPE_IPV6_EX: CInt = 0x00000008.toCInt()

public val RSS_TYPE_TCP_IPV6: CInt = 0x00000010.toCInt()

public val RSS_TYPE_TCP_IPV6_EX: CInt = 0x00000020.toCInt()

public val RSS_TYPE_UDP_IPV4: CInt = 0x00000040.toCInt()

public val RSS_TYPE_UDP_IPV6: CInt = 0x00000080.toCInt()

public val RSS_TYPE_UDP_IPV6_EX: CInt = 0x00000100.toCInt()

public val RSS_KEYLEN: CInt = 128.toCInt()

public val IFNET_PCP_NONE: CInt = 0xff.toCInt()

public val IFDR_MSG_SIZE: CInt = 64.toCInt()

public val IFDR_REASON_MSG: CInt = 1.toCInt()

public val IFDR_REASON_VENDOR: CInt = 2.toCInt()

// sys/net/ifMib.h

/**
 * non-interface-specific
 */
public val IFMIB_SYSTEM: CInt = 1.toCInt()

/**
 * per-interface data table
 */
public val IFMIB_IFDATA: CInt = 2.toCInt()

/**
 * generic stats for all kinds of ifaces
 */
public val IFDATA_GENERAL: CInt = 1.toCInt()

/**
 * specific to the type of interface
 */
public val IFDATA_LINKSPECIFIC: CInt = 2.toCInt()

/**
 * driver name and unit
 */
public val IFDATA_DRIVERNAME: CInt = 3.toCInt()

/**
 * number of interfaces configured
 */
public val IFMIB_IFCOUNT: CInt = 1.toCInt()

/**
 * functions not specific to a type of iface
 */
public val NETLINK_GENERIC: CInt = 0.toCInt()

public val DOT3COMPLIANCE_STATS: CInt = 1.toCInt()

public val DOT3COMPLIANCE_COLLS: CInt = 2.toCInt()

public val DOT3CHIP_SET_AMD7990: CInt = 1.toCInt()

public val DOT3CHIP_SET_AMD79900: CInt = 2.toCInt()

public val DOT3CHIP_SET_AMD79C940: CInt = 3.toCInt()

public val DOT3CHIP_SET_INTEL82586: CInt = 1.toCInt()

public val DOT3CHIP_SET_INTEL82596: CInt = 2.toCInt()

public val DOT3CHIP_SET_INTEL82557: CInt = 3.toCInt()

public val DOT3CHIP_SET_NATIONAL8390: CInt = 1.toCInt()

public val DOT3CHIP_SET_NATIONAL_SONIC: CInt = 2.toCInt()

public val DOT3CHIP_SET_FUJITSU86950: CInt = 1.toCInt()

public val DOT3CHIP_SET_DIGITAL_DC21040: CInt = 1.toCInt()

public val DOT3CHIP_SET_DIGITAL_DC21140: CInt = 2.toCInt()

public val DOT3CHIP_SET_DIGITAL_DC21041: CInt = 3.toCInt()

public val DOT3CHIP_SET_DIGITAL_DC21140A: CInt = 4.toCInt()

public val DOT3CHIP_SET_DIGITAL_DC21142: CInt = 5.toCInt()

public val DOT3CHIP_SET_WESTERN_DIGITAL83C690: CInt = 1.toCInt()

public val DOT3CHIP_SET_WESTERN_DIGITAL83C790: CInt = 2.toCInt()

// sys/netinet/in.h
// Protocols (RFC 1700)
// NOTE: These are in addition to the constants defined in src/unix/mod.rs
// IPPROTO_IP defined in src/unix/mod.rs

/**
 * IP6 hop-by-hop options
 */
public val IPPROTO_HOPOPTS: CInt = 0.toCInt()

// IPPROTO_ICMP defined in src/unix/mod.rs

/**
 * group mgmt protocol
 */
public val IPPROTO_IGMP: CInt = 2.toCInt()

/**
 * gateway^2 (deprecated)
 */
public val IPPROTO_GGP: CInt = 3.toCInt()

/**
 * for compatibility
 */
public val IPPROTO_IPIP: CInt = 4.toCInt()

// IPPROTO_TCP defined in src/unix/mod.rs

/**
 * Stream protocol II.
 */
public val IPPROTO_ST: CInt = 7.toCInt()

/**
 * exterior gateway protocol
 */
public val IPPROTO_EGP: CInt = 8.toCInt()

/**
 * private interior gateway
 */
public val IPPROTO_PIGP: CInt = 9.toCInt()

/**
 * BBN RCC Monitoring
 */
public val IPPROTO_RCCMON: CInt = 10.toCInt()

/**
 * network voice protocol
 */
public val IPPROTO_NVPII: CInt = 11.toCInt()

/**
 * pup
 */
public val IPPROTO_PUP: CInt = 12.toCInt()

/**
 * Argus
 */
public val IPPROTO_ARGUS: CInt = 13.toCInt()

/**
 * EMCON
 */
public val IPPROTO_EMCON: CInt = 14.toCInt()

/**
 * Cross Net Debugger
 */
public val IPPROTO_XNET: CInt = 15.toCInt()

/**
 * Chaos
 */
public val IPPROTO_CHAOS: CInt = 16.toCInt()

// IPPROTO_UDP defined in src/unix/mod.rs

/**
 * Multiplexing
 */
public val IPPROTO_MUX: CInt = 18.toCInt()

/**
 * DCN Measurement Subsystems
 */
public val IPPROTO_MEAS: CInt = 19.toCInt()

/**
 * Host Monitoring
 */
public val IPPROTO_HMP: CInt = 20.toCInt()

/**
 * Packet Radio Measurement
 */
public val IPPROTO_PRM: CInt = 21.toCInt()

/**
 * xns idp
 */
public val IPPROTO_IDP: CInt = 22.toCInt()

/**
 * Trunk-1
 */
public val IPPROTO_TRUNK1: CInt = 23.toCInt()

/**
 * Trunk-2
 */
public val IPPROTO_TRUNK2: CInt = 24.toCInt()

/**
 * Leaf-1
 */
public val IPPROTO_LEAF1: CInt = 25.toCInt()

/**
 * Leaf-2
 */
public val IPPROTO_LEAF2: CInt = 26.toCInt()

/**
 * Reliable Data
 */
public val IPPROTO_RDP: CInt = 27.toCInt()

/**
 * Reliable Transaction
 */
public val IPPROTO_IRTP: CInt = 28.toCInt()

/**
 * tp-4 w/ class negotiation
 */
public val IPPROTO_TP: CInt = 29.toCInt()

/**
 * Bulk Data Transfer
 */
public val IPPROTO_BLT: CInt = 30.toCInt()

/**
 * Network Services
 */
public val IPPROTO_NSP: CInt = 31.toCInt()

/**
 * Merit Internodal
 */
public val IPPROTO_INP: CInt = 32.toCInt()

public val IPPROTO_SEP: CInt = 33.toCInt()

/**
 * Datagram Congestion Control Protocol
 */
public val IPPROTO_DCCP: CInt = 33.toCInt()

/**
 * Third Party Connect
 */
public val IPPROTO_3PC: CInt = 34.toCInt()

/**
 * InterDomain Policy Routing
 */
public val IPPROTO_IDPR: CInt = 35.toCInt()

/**
 * XTP
 */
public val IPPROTO_XTP: CInt = 36.toCInt()

/**
 * Datagram Delivery
 */
public val IPPROTO_DDP: CInt = 37.toCInt()

/**
 * Control Message Transport
 */
public val IPPROTO_CMTP: CInt = 38.toCInt()

/**
 * TP++ Transport
 */
public val IPPROTO_TPXX: CInt = 39.toCInt()

/**
 * IL transport protocol
 */
public val IPPROTO_IL: CInt = 40.toCInt()

// IPPROTO_IPV6 defined in src/unix/mod.rs

/**
 * Source Demand Routing
 */
public val IPPROTO_SDRP: CInt = 42.toCInt()

/**
 * IP6 routing header
 */
public val IPPROTO_ROUTING: CInt = 43.toCInt()

/**
 * IP6 fragmentation header
 */
public val IPPROTO_FRAGMENT: CInt = 44.toCInt()

/**
 * InterDomain Routing
 */
public val IPPROTO_IDRP: CInt = 45.toCInt()

/**
 * resource reservation
 */
public val IPPROTO_RSVP: CInt = 46.toCInt()

/**
 * General Routing Encap.
 */
public val IPPROTO_GRE: CInt = 47.toCInt()

/**
 * Mobile Host Routing
 */
public val IPPROTO_MHRP: CInt = 48.toCInt()

/**
 * BHA
 */
public val IPPROTO_BHA: CInt = 49.toCInt()

/**
 * IP6 Encap Sec. Payload
 */
public val IPPROTO_ESP: CInt = 50.toCInt()

/**
 * IP6 Auth Header
 */
public val IPPROTO_AH: CInt = 51.toCInt()

/**
 * Integ. Net Layer Security
 */
public val IPPROTO_INLSP: CInt = 52.toCInt()

/**
 * IP with encryption
 */
public val IPPROTO_SWIPE: CInt = 53.toCInt()

/**
 * Next Hop Resolution
 */
public val IPPROTO_NHRP: CInt = 54.toCInt()

/**
 * IP Mobility
 */
public val IPPROTO_MOBILE: CInt = 55.toCInt()

/**
 * Transport Layer Security
 */
public val IPPROTO_TLSP: CInt = 56.toCInt()

/**
 * SKIP
 */
public val IPPROTO_SKIP: CInt = 57.toCInt()

// IPPROTO_ICMPV6 defined in src/unix/mod.rs

/**
 * IP6 no next header
 */
public val IPPROTO_NONE: CInt = 59.toCInt()

/**
 * IP6 destination option
 */
public val IPPROTO_DSTOPTS: CInt = 60.toCInt()

/**
 * any host internal protocol
 */
public val IPPROTO_AHIP: CInt = 61.toCInt()

/**
 * CFTP
 */
public val IPPROTO_CFTP: CInt = 62.toCInt()

/**
 * "hello" routing protocol
 */
public val IPPROTO_HELLO: CInt = 63.toCInt()

/**
 * SATNET/Backroom EXPAK
 */
public val IPPROTO_SATEXPAK: CInt = 64.toCInt()

/**
 * Kryptolan
 */
public val IPPROTO_KRYPTOLAN: CInt = 65.toCInt()

/**
 * Remote Virtual Disk
 */
public val IPPROTO_RVD: CInt = 66.toCInt()

/**
 * Pluribus Packet Core
 */
public val IPPROTO_IPPC: CInt = 67.toCInt()

/**
 * Any distributed FS
 */
public val IPPROTO_ADFS: CInt = 68.toCInt()

/**
 * Satnet Monitoring
 */
public val IPPROTO_SATMON: CInt = 69.toCInt()

/**
 * VISA Protocol
 */
public val IPPROTO_VISA: CInt = 70.toCInt()

/**
 * Packet Core Utility
 */
public val IPPROTO_IPCV: CInt = 71.toCInt()

/**
 * Comp. Prot. Net. Executive
 */
public val IPPROTO_CPNX: CInt = 72.toCInt()

/**
 * Comp. Prot. HeartBeat
 */
public val IPPROTO_CPHB: CInt = 73.toCInt()

/**
 * Wang Span Network
 */
public val IPPROTO_WSN: CInt = 74.toCInt()

/**
 * Packet Video Protocol
 */
public val IPPROTO_PVP: CInt = 75.toCInt()

/**
 * BackRoom SATNET Monitoring
 */
public val IPPROTO_BRSATMON: CInt = 76.toCInt()

/**
 * Sun net disk proto (temp.)
 */
public val IPPROTO_ND: CInt = 77.toCInt()

/**
 * WIDEBAND Monitoring
 */
public val IPPROTO_WBMON: CInt = 78.toCInt()

/**
 * WIDEBAND EXPAK
 */
public val IPPROTO_WBEXPAK: CInt = 79.toCInt()

/**
 * ISO cnlp
 */
public val IPPROTO_EON: CInt = 80.toCInt()

/**
 * VMTP
 */
public val IPPROTO_VMTP: CInt = 81.toCInt()

/**
 * Secure VMTP
 */
public val IPPROTO_SVMTP: CInt = 82.toCInt()

/**
 * Banyon VINES
 */
public val IPPROTO_VINES: CInt = 83.toCInt()

/**
 * TTP
 */
public val IPPROTO_TTP: CInt = 84.toCInt()

/**
 * NSFNET-IGP
 */
public val IPPROTO_IGP: CInt = 85.toCInt()

/**
 * dissimilar gateway prot.
 */
public val IPPROTO_DGP: CInt = 86.toCInt()

/**
 * TCF
 */
public val IPPROTO_TCF: CInt = 87.toCInt()

/**
 * Cisco/GXS IGRP
 */
public val IPPROTO_IGRP: CInt = 88.toCInt()

/**
 * OSPFIGP
 */
public val IPPROTO_OSPFIGP: CInt = 89.toCInt()

/**
 * Strite RPC protocol
 */
public val IPPROTO_SRPC: CInt = 90.toCInt()

/**
 * Locus Address Resoloution
 */
public val IPPROTO_LARP: CInt = 91.toCInt()

/**
 * Multicast Transport
 */
public val IPPROTO_MTP: CInt = 92.toCInt()

/**
 * AX.25 Frames
 */
public val IPPROTO_AX25: CInt = 93.toCInt()

/**
 * IP encapsulated in IP
 */
public val IPPROTO_IPEIP: CInt = 94.toCInt()

/**
 * Mobile Int.ing control
 */
public val IPPROTO_MICP: CInt = 95.toCInt()

/**
 * Semaphore Comm. security
 */
public val IPPROTO_SCCSP: CInt = 96.toCInt()

/**
 * Ethernet IP encapsulation
 */
public val IPPROTO_ETHERIP: CInt = 97.toCInt()

/**
 * encapsulation header
 */
public val IPPROTO_ENCAP: CInt = 98.toCInt()

/**
 * any private encr. scheme
 */
public val IPPROTO_APES: CInt = 99.toCInt()

/**
 * GMTP
 */
public val IPPROTO_GMTP: CInt = 100.toCInt()

/**
 * payload compression (IPComp)
 */
public val IPPROTO_IPCOMP: CInt = 108.toCInt()

/**
 * SCTP
 */
public val IPPROTO_SCTP: CInt = 132.toCInt()

/**
 * IPv6 Mobility Header
 */
public val IPPROTO_MH: CInt = 135.toCInt()

/**
 * UDP-Lite
 */
public val IPPROTO_UDPLITE: CInt = 136.toCInt()

/**
 * IP6 Host Identity Protocol
 */
public val IPPROTO_HIP: CInt = 139.toCInt()

/**
 * IP6 Shim6 Protocol
 */
public val IPPROTO_SHIM6: CInt = 140.toCInt()

// 101-254: Partly Unassigned

/**
 * Protocol Independent Mcast
 */
public val IPPROTO_PIM: CInt = 103.toCInt()

/**
 * CARP
 */
public val IPPROTO_CARP: CInt = 112.toCInt()

/**
 * PGM
 */
public val IPPROTO_PGM: CInt = 113.toCInt()

/**
 * MPLS-in-IP
 */
public val IPPROTO_MPLS: CInt = 137.toCInt()

/**
 * PFSYNC
 */
public val IPPROTO_PFSYNC: CInt = 240.toCInt()

// 255: Reserved
// BSD Private, local use, namespace incursion, no longer used

/**
 * OLD divert pseudo-proto
 */
public val IPPROTO_OLD_DIVERT: CInt = 254.toCInt()

public val IPPROTO_MAX: CInt = 256.toCInt()

/**
 * last return value of *_input(), meaning "all job for this pkt is done".
 */
public val IPPROTO_DONE: CInt = 257.toCInt()

// Only used internally, so can be outside the range of valid IP protocols.

/**
 * divert pseudo-protocol
 */
public val IPPROTO_DIVERT: CInt = 258.toCInt()

/**
 * SeND pseudo-protocol
 */
public val IPPROTO_SEND: CInt = 259.toCInt()

// sys/netinet/TCP.h
public val TCP_MD5SIG: CInt = 16.toCInt()

public val TCP_INFO: CInt = 32.toCInt()

public val TCP_CONGESTION: CInt = 64.toCInt()

public val TCP_CCALGOOPT: CInt = 65.toCInt()

public val TCP_MAXUNACKTIME: CInt = 68.toCInt()

public val TCP_MAXPEAKRATE: CInt = 69.toCInt()

public val TCP_IDLE_REDUCE: CInt = 70.toCInt()

public val TCP_REMOTE_UDP_ENCAPS_PORT: CInt = 71.toCInt()

public val TCP_DELACK: CInt = 72.toCInt()

public val TCP_FIN_IS_RST: CInt = 73.toCInt()

public val TCP_LOG_LIMIT: CInt = 74.toCInt()

public val TCP_SHARED_CWND_ALLOWED: CInt = 75.toCInt()

public val TCP_PROC_ACCOUNTING: CInt = 76.toCInt()

public val TCP_USE_CMP_ACKS: CInt = 77.toCInt()

public val TCP_PERF_INFO: CInt = 78.toCInt()

public val TCP_LRD: CInt = 79.toCInt()

public val TCP_KEEPINIT: CInt = 128.toCInt()

public val TCP_FASTOPEN: CInt = 1025.toCInt()

public val TCP_PCAP_OUT: CInt = 2048.toCInt()

public val TCP_PCAP_IN: CInt = 4096.toCInt()

public val TCP_FUNCTION_BLK: CInt = 8192.toCInt()

public val TCP_FUNCTION_ALIAS: CInt = 8193.toCInt()

public val TCP_FASTOPEN_PSK_LEN: CInt = 16.toCInt()

public val TCP_FUNCTION_NAME_LEN_MAX: CInt = 32.toCInt()

public val TCP_REUSPORT_LB_NUMA: CInt = 1026.toCInt()

public val TCP_RACK_MBUF_QUEUE: CInt = 1050.toCInt()

public val TCP_RACK_TLP_REDUCE: CInt = 1052.toCInt()

public val TCP_RACK_PACE_MAX_SEG: CInt = 1054.toCInt()

public val TCP_RACK_PACE_ALWAYS: CInt = 1055.toCInt()

public val TCP_RACK_PRR_SENDALOT: CInt = 1057.toCInt()

public val TCP_RACK_MIN_TO: CInt = 1058.toCInt()

public val TCP_RACK_EARLY_SEG: CInt = 1060.toCInt()

public val TCP_RACK_REORD_THRESH: CInt = 1061.toCInt()

public val TCP_RACK_REORD_FADE: CInt = 1062.toCInt()

public val TCP_RACK_TLP_THRESH: CInt = 1063.toCInt()

public val TCP_RACK_PKT_DELAY: CInt = 1064.toCInt()

public val TCP_BBR_IWINTSO: CInt = 1067.toCInt()

public val TCP_BBR_STARTUP_PG: CInt = 1069.toCInt()

public val TCP_BBR_DRAIN_PG: CInt = 1070.toCInt()

public val TCP_BBR_PROBE_RTT_INT: CInt = 1072.toCInt()

public val TCP_BBR_STARTUP_LOSS_EXIT: CInt = 1074.toCInt()

public val TCP_BBR_TSLIMITS: CInt = 1076.toCInt()

public val TCP_BBR_PACE_OH: CInt = 1077.toCInt()

public val TCP_BBR_USEDEL_RATE: CInt = 1079.toCInt()

public val TCP_BBR_MIN_RTO: CInt = 1080.toCInt()

public val TCP_BBR_MAX_RTO: CInt = 1081.toCInt()

public val TCP_BBR_ALGORITHM: CInt = 1083.toCInt()

public val TCP_BBR_PACE_PER_SEC: CInt = 1086.toCInt()

public val TCP_BBR_PACE_DEL_TAR: CInt = 1087.toCInt()

public val TCP_BBR_PACE_SEG_MAX: CInt = 1088.toCInt()

public val TCP_BBR_PACE_SEG_MIN: CInt = 1089.toCInt()

public val TCP_BBR_PACE_CROSS: CInt = 1090.toCInt()

public val TCP_BBR_TMR_PACE_OH: CInt = 1096.toCInt()

public val TCP_BBR_RACK_RTT_USE: CInt = 1098.toCInt()

public val TCP_BBR_RETRAN_WTSO: CInt = 1099.toCInt()

public val TCP_BBR_PROBE_RTT_GAIN: CInt = 1101.toCInt()

public val TCP_BBR_PROBE_RTT_LEN: CInt = 1102.toCInt()

public val TCP_BBR_SEND_IWND_IN_TSO: CInt = 1103.toCInt()

public val TCP_BBR_USE_RACK_RR: CInt = 1104.toCInt()

public val TCP_BBR_HDWR_PACE: CInt = 1105.toCInt()

public val TCP_BBR_UTTER_MAX_TSO: CInt = 1106.toCInt()

public val TCP_BBR_EXTRA_STATE: CInt = 1107.toCInt()

public val TCP_BBR_FLOOR_MIN_TSO: CInt = 1108.toCInt()

public val TCP_BBR_MIN_TOPACEOUT: CInt = 1109.toCInt()

public val TCP_BBR_TSTMP_RAISES: CInt = 1110.toCInt()

public val TCP_BBR_POLICER_DETECT: CInt = 1111.toCInt()

public val TCP_BBR_RACK_INIT_RATE: CInt = 1112.toCInt()

public val IP_BINDANY: CInt = 24.toCInt()

public val IP_BINDMULTI: CInt = 25.toCInt()

public val IP_RSS_LISTEN_BUCKET: CInt = 26.toCInt()

public val IP_ORIGDSTADDR: CInt = 27.toCInt()

public val IP_RECVORIGDSTADDR: CInt = IP_ORIGDSTADDR

public val IP_DONTFRAG: CInt = 67.toCInt()

public val IP_RECVTOS: CInt = 68.toCInt()

public val IPV6_BINDANY: CInt = 64.toCInt()

public val IPV6_ORIGDSTADDR: CInt = 72.toCInt()

public val IPV6_RECVORIGDSTADDR: CInt = IPV6_ORIGDSTADDR

public val PF_SLOW: CInt = AF_SLOW

public val PF_SCLUSTER: CInt = AF_SCLUSTER

public val PF_ARP: CInt = AF_ARP

public val PF_BLUETOOTH: CInt = AF_BLUETOOTH

public val PF_IEEE80211: CInt = AF_IEEE80211

public val PF_INET_SDP: CInt = AF_INET_SDP

public val PF_INET6_SDP: CInt = AF_INET6_SDP

public val NET_RT_DUMP: CInt = 1.toCInt()

public val NET_RT_FLAGS: CInt = 2.toCInt()

public val NET_RT_IFLIST: CInt = 3.toCInt()

public val NET_RT_IFMALIST: CInt = 4.toCInt()

public val NET_RT_IFLISTL: CInt = 5.toCInt()

// System V IPC
public val IPC_INFO: CInt = 3.toCInt()

public val MSG_NOERROR: CInt = 4096.toCInt()

public val SHM_LOCK: CInt = 11.toCInt()

public val SHM_UNLOCK: CInt = 12.toCInt()

public val SHM_STAT: CInt = 13.toCInt()

public val SHM_INFO: CInt = 14.toCInt()

public val SHM_ANON: MutPtr = MutPtr(1.toLong())

// The *_MAXID constants never should've been used outside of the
// FreeBSD base system.  And with the exception of CTL_P1003_1B_MAXID,
// they were all removed in svn r262489.  They remain here for backwards
// compatibility only, and are scheduled to be removed in libc 1.0.0.
public val CTL_MAXID: CInt = 10.toCInt()

public val KERN_MAXID: CInt = 38.toCInt()

public val HW_MAXID: CInt = 13.toCInt()

public val USER_MAXID: CInt = 21.toCInt()

public val CTL_P1003_1B_MAXID: CInt = 26.toCInt()

public val MSG_NOTIFICATION: CInt = 0x00002000.toCInt()

public val MSG_NBIO: CInt = 0x00004000.toCInt()

public val MSG_COMPAT: CInt = 0x00008000.toCInt()

public val MSG_CMSG_CLOEXEC: CInt = 0x00040000.toCInt()

public val MSG_NOSIGNAL: CInt = 0x20000.toCInt()

public val MSG_WAITFORONE: CInt = 0x00080000.toCInt()

// utmpx entry types
public val EMPTY: CShort = 0.toCShort()

public val BOOT_TIME: CShort = 1.toCShort()

public val OLD_TIME: CShort = 2.toCShort()

public val NEW_TIME: CShort = 3.toCShort()

public val USER_PROCESS: CShort = 4.toCShort()

public val INIT_PROCESS: CShort = 5.toCShort()

public val LOGIN_PROCESS: CShort = 6.toCShort()

public val DEAD_PROCESS: CShort = 7.toCShort()

public val SHUTDOWN_TIME: CShort = 8.toCShort()

// utmp database types
public val UTXDB_ACTIVE: CInt = 0.toCInt()

public val UTXDB_LASTLOGIN: CInt = 1.toCInt()

public val UTXDB_LOG: CInt = 2.toCInt()

public val LC_COLLATE_MASK: CInt = 1.toCInt() shl 0

public val LC_CTYPE_MASK: CInt = 1.toCInt() shl 1

public val LC_MONETARY_MASK: CInt = 1.toCInt() shl 2

public val LC_NUMERIC_MASK: CInt = 1.toCInt() shl 3

public val LC_TIME_MASK: CInt = 1.toCInt() shl 4

public val LC_MESSAGES_MASK: CInt = 1.toCInt() shl 5

public val LC_ALL_MASK: CInt = LC_COLLATE_MASK or LC_CTYPE_MASK or LC_MESSAGES_MASK or LC_MONETARY_MASK or LC_NUMERIC_MASK or LC_TIME_MASK

public val WSTOPPED: CInt = 2.toCInt()

// same as WUNTRACED
public val WCONTINUED: CInt = 4.toCInt()

public val WNOWAIT: CInt = 8.toCInt()

public val WEXITED: CInt = 16.toCInt()

public val WTRAPPED: CInt = 32.toCInt()

// FreeBSD defines a great many more of these, we only expose the
// standardized ones.
public val P_PID: IdtypeT = 0u.toCUint()

public val P_PGID: IdtypeT = 2u.toCUint()

public val P_ALL: IdtypeT = 7u.toCUint()

public val UTIME_OMIT: CLong = -2.toCLong()

public val UTIME_NOW: CLong = -1.toCLong()

public val B460800: SpeedT = 460800u.toCUint()

public val B921600: SpeedT = 921600u.toCUint()

public val AT_FDCWD: CInt = -100.toCInt()

public val AT_EACCESS: CInt = 0x100.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 0x200.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x400.toCInt()

public val AT_REMOVEDIR: CInt = 0x800.toCInt()

public val AT_RESOLVE_BENEATH: CInt = 0x2000.toCInt()

public val AT_EMPTY_PATH: CInt = 0x4000.toCInt()

public val AT_NULL: CInt = 0.toCInt()

public val AT_IGNORE: CInt = 1.toCInt()

public val AT_EXECFD: CInt = 2.toCInt()

public val AT_PHDR: CInt = 3.toCInt()

public val AT_PHENT: CInt = 4.toCInt()

public val AT_PHNUM: CInt = 5.toCInt()

public val AT_PAGESZ: CInt = 6.toCInt()

public val AT_BASE: CInt = 7.toCInt()

public val AT_FLAGS: CInt = 8.toCInt()

public val AT_ENTRY: CInt = 9.toCInt()

public val AT_NOTELF: CInt = 10.toCInt()

public val AT_UID: CInt = 11.toCInt()

public val AT_EUID: CInt = 12.toCInt()

public val AT_GID: CInt = 13.toCInt()

public val AT_EGID: CInt = 14.toCInt()

public val AT_EXECPATH: CInt = 15.toCInt()

public val AT_CANARY: CInt = 16.toCInt()

public val AT_OSRELDATE: CInt = 18.toCInt()

public val AT_NCPUS: CInt = 19.toCInt()

public val AT_PAGESIZES: CInt = 20.toCInt()

public val AT_TIMEKEEP: CInt = 22.toCInt()

public val AT_HWCAP: CInt = 25.toCInt()

public val AT_HWCAP2: CInt = 26.toCInt()

public val AT_USRSTACKBASE: CInt = 35.toCInt()

public val AT_USRSTACKLIM: CInt = 36.toCInt()

public val AT_HWCAP3: CInt = 38.toCInt()

public val AT_HWCAP4: CInt = 39.toCInt()

public val TABDLY: TcflagT = 0x00000004u.toCUint()

public val TAB0: TcflagT = 0x00000000u.toCUint()

public val TAB3: TcflagT = 0x00000004u.toCUint()

public val PC_ACL_NFS4: CInt = 64.toCInt()

public val SC_CPUSET_SIZE: CInt = 122.toCInt()

public val UUID_NODE_LEN: Usize = 6u.toUsize()

// Flags which can be passed to pdfork(2)
public val PD_DAEMON: CInt = 0x00000001.toCInt()

public val PD_CLOEXEC: CInt = 0x00000002.toCInt()

public val PD_ALLOWED_AT_FORK: CInt = PD_DAEMON or PD_CLOEXEC

// Values for struct rtprio (type_ field)
public val RTP_PRIO_REALTIME: CUshort = 2u.toCUshort()

public val RTP_PRIO_NORMAL: CUshort = 3u.toCUshort()

public val RTP_PRIO_IDLE: CUshort = 4u.toCUshort()

// Flags for chflags(2)
public val UF_SYSTEM: CUlong = 0x00000080u.toCUlong()

public val UF_SPARSE: CUlong = 0x00000100u.toCUlong()

public val UF_OFFLINE: CUlong = 0x00000200u.toCUlong()

public val UF_REPARSE: CUlong = 0x00000400u.toCUlong()

public val UF_ARCHIVE: CUlong = 0x00000800u.toCUlong()

public val UF_READONLY: CUlong = 0x00001000u.toCUlong()

public val UF_HIDDEN: CUlong = 0x00008000u.toCUlong()

public val SF_SNAPSHOT: CUlong = 0x00200000u.toCUlong()

// fcntl commands
public val F_ADD_SEALS: CInt = 19.toCInt()

public val F_GET_SEALS: CInt = 20.toCInt()

public val F_OGETLK: CInt = 7.toCInt()

public val F_OSETLK: CInt = 8.toCInt()

public val F_OSETLKW: CInt = 9.toCInt()

public val F_RDAHEAD: CInt = 16.toCInt()

public val F_READAHEAD: CInt = 15.toCInt()

public val F_SETLK_REMOTE: CInt = 14.toCInt()

public val F_KINFO: CInt = 22.toCInt()

// for use with F_ADD_SEALS
public val F_SEAL_GROW: CInt = 4.toCInt()

public val F_SEAL_SEAL: CInt = 1.toCInt()

public val F_SEAL_SHRINK: CInt = 2.toCInt()

public val F_SEAL_WRITE: CInt = 8.toCInt()

// for use with fspacectl
public val SPACECTL_DEALLOC: CInt = 1.toCInt()

// For realhostname* api
public val HOSTNAME_FOUND: CInt = 0.toCInt()

public val HOSTNAME_INCORRECTNAME: CInt = 1.toCInt()

public val HOSTNAME_INVALIDADDR: CInt = 2.toCInt()

public val HOSTNAME_INVALIDNAME: CInt = 3.toCInt()

// For rfork
public val RFFDG: CInt = 4.toCInt()

public val RFPROC: CInt = 16.toCInt()

public val RFMEM: CInt = 32.toCInt()

public val RFNOWAIT: CInt = 64.toCInt()

public val RFCFDG: CInt = 4096.toCInt()

public val RFTHREAD: CInt = 8192.toCInt()

public val RFSIGSHARE: CInt = 16384.toCInt()

public val RFLINUXTHPN: CInt = 65536.toCInt()

public val RFTSIGZMB: CInt = 524288.toCInt()

public val RFSPAWN: CInt = 2147483648L.toCInt()

// For eventfd
public val EFD_SEMAPHORE: CInt = 0x1.toCInt()

public val EFD_NONBLOCK: CInt = 0x4.toCInt()

public val EFD_CLOEXEC: CInt = 0x100000.toCInt()

public val MALLOCX_ZERO: CInt = 0x40.toCInt()

/**
 * size of returned wchan message
 */
public val WMESGLEN: Usize = 8u.toUsize()

/**
 * size of returned lock name
 */
public val LOCKNAMELEN: Usize = 8u.toUsize()

/**
 * size of returned thread name
 */
public val TDNAMLEN: Usize = 16u.toUsize()

/**
 * size of returned kiComm name
 */
public val COMMLEN: Usize = 19u.toUsize()

/**
 * size of returned kiEmul
 */
public val KI_EMULNAMELEN: Usize = 16u.toUsize()

/**
 * number of groups in kiGroups
 */
public val KI_NGROUPS: Usize = 16u.toUsize()

public val KI_NSPARE_INT: Usize = 4u.toUsize()

public val KI_NSPARE_LONG: Usize = 12u.toUsize()

/**
 * Flags for the process credential.
 */
public val KI_CRF_CAPABILITY_MODE: Usize = 0x00000001u.toUsize()

/**
 * Steal a bit from kiCrFlags to indicate that the cred had more than
 * KI_NGROUPS groups.
 */
public val KI_CRF_GRP_OVERFLOW: Usize = 0x80000000u.toUsize()

/**
 * controlling tty vnode active
 */
public val KI_CTTY: Usize = 0x00000001u.toUsize()

/**
 * session leader
 */
public val KI_SLEADER: Usize = 0x00000002u.toUsize()

/**
 * proc blocked on lock kiLockname
 */
public val KI_LOCKBLOCK: Usize = 0x00000004u.toUsize()

/**
 * size of returned kiLogin
 */
public val LOGNAMELEN: Usize = 17u.toUsize()

/**
 * size of returned kiLoginclass
 */
public val LOGINCLASSLEN: Usize = 17u.toUsize()

public val KF_ATTR_VALID: CInt = 0x0001.toCInt()

public val KF_TYPE_NONE: CInt = 0.toCInt()

public val KF_TYPE_VNODE: CInt = 1.toCInt()

public val KF_TYPE_SOCKET: CInt = 2.toCInt()

public val KF_TYPE_PIPE: CInt = 3.toCInt()

public val KF_TYPE_FIFO: CInt = 4.toCInt()

public val KF_TYPE_KQUEUE: CInt = 5.toCInt()

public val KF_TYPE_MQUEUE: CInt = 7.toCInt()

public val KF_TYPE_SHM: CInt = 8.toCInt()

public val KF_TYPE_SEM: CInt = 9.toCInt()

public val KF_TYPE_PTS: CInt = 10.toCInt()

public val KF_TYPE_PROCDESC: CInt = 11.toCInt()

public val KF_TYPE_DEV: CInt = 12.toCInt()

public val KF_TYPE_UNKNOWN: CInt = 255.toCInt()

public val KF_VTYPE_VNON: CInt = 0.toCInt()

public val KF_VTYPE_VREG: CInt = 1.toCInt()

public val KF_VTYPE_VDIR: CInt = 2.toCInt()

public val KF_VTYPE_VBLK: CInt = 3.toCInt()

public val KF_VTYPE_VCHR: CInt = 4.toCInt()

public val KF_VTYPE_VLNK: CInt = 5.toCInt()

public val KF_VTYPE_VSOCK: CInt = 6.toCInt()

public val KF_VTYPE_VFIFO: CInt = 7.toCInt()

public val KF_VTYPE_VBAD: CInt = 8.toCInt()

public val KF_VTYPE_UNKNOWN: CInt = 255.toCInt()

/**
 * Current working directory
 */
public val KF_FD_TYPE_CWD: CInt = -1.toCInt()

/**
 * Root directory
 */
public val KF_FD_TYPE_ROOT: CInt = -2.toCInt()

/**
 * Jail directory
 */
public val KF_FD_TYPE_JAIL: CInt = -3.toCInt()

/**
 * Ktrace vnode
 */
public val KF_FD_TYPE_TRACE: CInt = -4.toCInt()

public val KF_FD_TYPE_TEXT: CInt = -5.toCInt()

/**
 * Controlling terminal
 */
public val KF_FD_TYPE_CTTY: CInt = -6.toCInt()

public val KF_FLAG_READ: CInt = 0x00000001.toCInt()

public val KF_FLAG_WRITE: CInt = 0x00000002.toCInt()

public val KF_FLAG_APPEND: CInt = 0x00000004.toCInt()

public val KF_FLAG_ASYNC: CInt = 0x00000008.toCInt()

public val KF_FLAG_FSYNC: CInt = 0x00000010.toCInt()

public val KF_FLAG_NONBLOCK: CInt = 0x00000020.toCInt()

public val KF_FLAG_DIRECT: CInt = 0x00000040.toCInt()

public val KF_FLAG_HASLOCK: CInt = 0x00000080.toCInt()

public val KF_FLAG_SHLOCK: CInt = 0x00000100.toCInt()

public val KF_FLAG_EXLOCK: CInt = 0x00000200.toCInt()

public val KF_FLAG_NOFOLLOW: CInt = 0x00000400.toCInt()

public val KF_FLAG_CREAT: CInt = 0x00000800.toCInt()

public val KF_FLAG_TRUNC: CInt = 0x00001000.toCInt()

public val KF_FLAG_EXCL: CInt = 0x00002000.toCInt()

public val KF_FLAG_EXEC: CInt = 0x00004000.toCInt()

public val KVME_TYPE_NONE: CInt = 0.toCInt()

public val KVME_TYPE_DEFAULT: CInt = 1.toCInt()

public val KVME_TYPE_VNODE: CInt = 2.toCInt()

public val KVME_TYPE_SWAP: CInt = 3.toCInt()

public val KVME_TYPE_DEVICE: CInt = 4.toCInt()

public val KVME_TYPE_PHYS: CInt = 5.toCInt()

public val KVME_TYPE_DEAD: CInt = 6.toCInt()

public val KVME_TYPE_SG: CInt = 7.toCInt()

public val KVME_TYPE_MGTDEVICE: CInt = 8.toCInt()

// Present in `sys / user.h` but is undefined for whatever reason...
// pub const KVME_TYPE_GUARD: cInt = 9;
public val KVME_TYPE_UNKNOWN: CInt = 255.toCInt()

public val KVME_PROT_READ: CInt = 0x00000001.toCInt()

public val KVME_PROT_WRITE: CInt = 0x00000002.toCInt()

public val KVME_PROT_EXEC: CInt = 0x00000004.toCInt()

public val KVME_FLAG_COW: CInt = 0x00000001.toCInt()

public val KVME_FLAG_NEEDS_COPY: CInt = 0x00000002.toCInt()

public val KVME_FLAG_NOCOREDUMP: CInt = 0x00000004.toCInt()

public val KVME_FLAG_SUPER: CInt = 0x00000008.toCInt()

public val KVME_FLAG_GROWS_UP: CInt = 0x00000010.toCInt()

public val KVME_FLAG_GROWS_DOWN: CInt = 0x00000020.toCInt()

public val KVME_FLAG_USER_WIRED: CInt = 0x00000040.toCInt()

public val KKST_MAXLEN: CInt = 1024.toCInt()

/**
 * Stack is valid.
 */
public val KKST_STATE_STACKOK: CInt = 0.toCInt()

/**
 * Stack swapped out.
 */
public val KKST_STATE_SWAPPED: CInt = 1.toCInt()

public val KKST_STATE_RUNNING: CInt = 2.toCInt()

// Constants about priority.
public val PRI_MIN: CInt = 0.toCInt()

public val PRI_MAX: CInt = 255.toCInt()

public val PRI_MIN_ITHD: CInt = PRI_MIN

public val PRI_MIN_REALTIME: CInt = 48.toCInt()

public val PRI_MAX_ITHD: CInt = PRI_MIN_REALTIME - 1.toCInt()

public val PI_REALTIME: CInt = PRI_MIN_ITHD + 0.toCInt()

public val PI_AV: CInt = PRI_MIN_ITHD + 4.toCInt()

public val PI_NET: CInt = PRI_MIN_ITHD + 8.toCInt()

public val PI_DISK: CInt = PRI_MIN_ITHD + 12.toCInt()

public val PI_TTY: CInt = PRI_MIN_ITHD + 16.toCInt()

public val PI_DULL: CInt = PRI_MIN_ITHD + 20.toCInt()

public val PI_SOFT: CInt = PRI_MIN_ITHD + 24.toCInt()

public val PRI_MIN_KERN: CInt = 80.toCInt()

public val PRI_MAX_REALTIME: CInt = PRI_MIN_KERN - 1.toCInt()

public val PRI_MIN_TIMESHARE: CInt = 120.toCInt()

public val PRI_MAX_KERN: CInt = PRI_MIN_TIMESHARE - 1.toCInt()

public val PSWP: CInt = PRI_MIN_KERN + 0.toCInt()

public val PVM: CInt = PRI_MIN_KERN + 4.toCInt()

public val PINOD: CInt = PRI_MIN_KERN + 8.toCInt()

public val PRIBIO: CInt = PRI_MIN_KERN + 12.toCInt()

public val PVFS: CInt = PRI_MIN_KERN + 16.toCInt()

public val PZERO: CInt = PRI_MIN_KERN + 20.toCInt()

public val PSOCK: CInt = PRI_MIN_KERN + 24.toCInt()

public val PWAIT: CInt = PRI_MIN_KERN + 28.toCInt()

public val PLOCK: CInt = PRI_MIN_KERN + 32.toCInt()

public val PPAUSE: CInt = PRI_MIN_KERN + 36.toCInt()

public val PRI_MIN_IDLE: CInt = 224.toCInt()

public val PRI_MAX_TIMESHARE: CInt = PRI_MIN_IDLE - 1.toCInt()

public val PUSER: CInt = PRI_MIN_TIMESHARE

public val PRI_MAX_IDLE: CInt = PRI_MAX

public val NZERO: CInt = 0.toCInt()

// Resource utilization information.
public val RUSAGE_THREAD: CInt = 1.toCInt()

public val ARG_MAX: CInt = 256.toCInt() * 1024.toCInt()

public val CHILD_MAX: CInt = 40.toCInt()

/**
 * max command name remembered
 */
public val MAXCOMLEN: Usize = 19u.toUsize()

/**
 * max interpreter file name length
 */
public val MAXINTERP: CInt = PATH_MAX

/**
 * max login name length (incl. NUL)
 */
public val MAXLOGNAME: CInt = 33.toCInt()

/**
 * max simultaneous processes
 */
public val MAXUPRC: CInt = CHILD_MAX

/**
 * max bytes for an exec function
 */
public val NCARGS: CInt = ARG_MAX

/**
 * max supplemental group id's
 */
public val NGROUPS_MAX: CInt = 1023.toCInt()

/**
 *  / * max number groups
 */
public val NGROUPS: CInt = NGROUPS_MAX + 1.toCInt()

/**
 * max open files per process
 */
public val OPEN_MAX: CInt = 64.toCInt()

/**
 * max open files per process
 */
public val NOFILE: CInt = OPEN_MAX

/**
 * marker for empty group set member
 */
public val NOGROUP: CInt = 65535.toCInt()

/**
 * max hostname size
 */
public val MAXHOSTNAMELEN: CInt = 256.toCInt()

/**
 * max bytes in term canon input line
 */
public val MAX_CANON: CInt = 255.toCInt()

/**
 * max bytes in terminal input
 */
public val MAX_INPUT: CInt = 255.toCInt()

/**
 * max bytes in a file name
 */
public val NAME_MAX: CInt = 255.toCInt()

public val MAXSYMLINKS: CInt = 32.toCInt()

public val POSIX_ARG_MAX: CInt = 4096.toCInt()

public val POSIX_LINK_MAX: CInt = 8.toCInt()

public val POSIX_MAX_CANON: CInt = 255.toCInt()

public val POSIX_MAX_INPUT: CInt = 255.toCInt()

public val POSIX_NAME_MAX: CInt = 14.toCInt()

public val POSIX_PIPE_BUF: CInt = 512.toCInt()

public val POSIX_SSIZE_MAX: CInt = 32767.toCInt()

public val POSIX_STREAM_MAX: CInt = 8.toCInt()

/**
 * max ibase/obase values in bc(1)
 */
public val BC_BASE_MAX: CInt = 99.toCInt()

/**
 * max array elements in bc(1)
 */
public val BC_DIM_MAX: CInt = 2048.toCInt()

/**
 * max scale value in bc(1)
 */
public val BC_SCALE_MAX: CInt = 99.toCInt()

/**
 * max const string length in bc(1)
 */
public val BC_STRING_MAX: CInt = 1000.toCInt()

/**
 * max character class name size
 */
public val CHARCLASS_NAME_MAX: CInt = 14.toCInt()

/**
 * max weights for order keyword
 */
public val COLL_WEIGHTS_MAX: CInt = 10.toCInt()

/**
 * max expressions nested in expr(1)
 */
public val EXPR_NEST_MAX: CInt = 32.toCInt()

/**
 * max bytes in an input line
 */
public val LINE_MAX: CInt = 2048.toCInt()

/**
 * max RE's in interval notation
 */
public val RE_DUP_MAX: CInt = 255.toCInt()

public val POSIX2_BC_BASE_MAX: CInt = 99.toCInt()

public val POSIX2_BC_DIM_MAX: CInt = 2048.toCInt()

public val POSIX2_BC_SCALE_MAX: CInt = 99.toCInt()

public val POSIX2_BC_STRING_MAX: CInt = 1000.toCInt()

public val POSIX2_CHARCLASS_NAME_MAX: CInt = 14.toCInt()

public val POSIX2_COLL_WEIGHTS_MAX: CInt = 2.toCInt()

public val POSIX2_EQUIV_CLASS_MAX: CInt = 2.toCInt()

public val POSIX2_EXPR_NEST_MAX: CInt = 32.toCInt()

public val POSIX2_LINE_MAX: CInt = 2048.toCInt()

public val POSIX2_RE_DUP_MAX: CInt = 255.toCInt()

// sys/proc.h
public val TDF_BORROWING: CInt = 0x00000001.toCInt()

public val TDF_INPANIC: CInt = 0x00000002.toCInt()

public val TDF_INMEM: CInt = 0x00000004.toCInt()

public val TDF_SINTR: CInt = 0x00000008.toCInt()

public val TDF_TIMEOUT: CInt = 0x00000010.toCInt()

public val TDF_IDLETD: CInt = 0x00000020.toCInt()

public val TDF_CANSWAP: CInt = 0x00000040.toCInt()

public val TDF_KTH_SUSP: CInt = 0x00000100.toCInt()

public val TDF_ALLPROCSUSP: CInt = 0x00000200.toCInt()

public val TDF_BOUNDARY: CInt = 0x00000400.toCInt()

public val TDF_ASTPENDING: CInt = 0x00000800.toCInt()

public val TDF_SBDRY: CInt = 0x00002000.toCInt()

public val TDF_UPIBLOCKED: CInt = 0x00004000.toCInt()

public val TDF_NEEDSUSPCHK: CInt = 0x00008000.toCInt()

public val TDF_NEEDRESCHED: CInt = 0x00010000.toCInt()

public val TDF_NEEDSIGCHK: CInt = 0x00020000.toCInt()

public val TDF_NOLOAD: CInt = 0x00040000.toCInt()

public val TDF_SERESTART: CInt = 0x00080000.toCInt()

public val TDF_THRWAKEUP: CInt = 0x00100000.toCInt()

public val TDF_SEINTR: CInt = 0x00200000.toCInt()

public val TDF_SWAPINREQ: CInt = 0x00400000.toCInt()

public val TDF_UNUSED23: CInt = 0x00800000.toCInt()

public val TDF_SCHED0: CInt = 0x01000000.toCInt()

public val TDF_SCHED1: CInt = 0x02000000.toCInt()

public val TDF_SCHED2: CInt = 0x04000000.toCInt()

public val TDF_SCHED3: CInt = 0x08000000.toCInt()

public val TDF_ALRMPEND: CInt = 0x10000000.toCInt()

public val TDF_PROFPEND: CInt = 0x20000000.toCInt()

public val TDF_MACPEND: CInt = 0x40000000.toCInt()

public val TDB_SUSPEND: CInt = 0x00000001.toCInt()

public val TDB_XSIG: CInt = 0x00000002.toCInt()

public val TDB_USERWR: CInt = 0x00000004.toCInt()

public val TDB_SCE: CInt = 0x00000008.toCInt()

public val TDB_SCX: CInt = 0x00000010.toCInt()

public val TDB_EXEC: CInt = 0x00000020.toCInt()

public val TDB_FORK: CInt = 0x00000040.toCInt()

public val TDB_STOPATFORK: CInt = 0x00000080.toCInt()

public val TDB_CHILD: CInt = 0x00000100.toCInt()

public val TDB_BORN: CInt = 0x00000200.toCInt()

public val TDB_EXIT: CInt = 0x00000400.toCInt()

public val TDB_VFORK: CInt = 0x00000800.toCInt()

public val TDB_FSTP: CInt = 0x00001000.toCInt()

public val TDB_STEP: CInt = 0x00002000.toCInt()

public val TDP_OLDMASK: CInt = 0x00000001.toCInt()

public val TDP_INKTR: CInt = 0x00000002.toCInt()

public val TDP_INKTRACE: CInt = 0x00000004.toCInt()

public val TDP_BUFNEED: CInt = 0x00000008.toCInt()

public val TDP_COWINPROGRESS: CInt = 0x00000010.toCInt()

public val TDP_ALTSTACK: CInt = 0x00000020.toCInt()

public val TDP_DEADLKTREAT: CInt = 0x00000040.toCInt()

public val TDP_NOFAULTING: CInt = 0x00000080.toCInt()

public val TDP_OWEUPC: CInt = 0x00000200.toCInt()

public val TDP_ITHREAD: CInt = 0x00000400.toCInt()

public val TDP_SYNCIO: CInt = 0x00000800.toCInt()

public val TDP_SCHED1: CInt = 0x00001000.toCInt()

public val TDP_SCHED2: CInt = 0x00002000.toCInt()

public val TDP_SCHED3: CInt = 0x00004000.toCInt()

public val TDP_SCHED4: CInt = 0x00008000.toCInt()

public val TDP_GEOM: CInt = 0x00010000.toCInt()

public val TDP_SOFTDEP: CInt = 0x00020000.toCInt()

public val TDP_NORUNNINGBUF: CInt = 0x00040000.toCInt()

public val TDP_WAKEUP: CInt = 0x00080000.toCInt()

public val TDP_INBDFLUSH: CInt = 0x00100000.toCInt()

public val TDP_KTHREAD: CInt = 0x00200000.toCInt()

public val TDP_CALLCHAIN: CInt = 0x00400000.toCInt()

public val TDP_IGNSUSP: CInt = 0x00800000.toCInt()

public val TDP_AUDITREC: CInt = 0x01000000.toCInt()

public val TDP_RFPPWAIT: CInt = 0x02000000.toCInt()

public val TDP_RESETSPUR: CInt = 0x04000000.toCInt()

public val TDP_NERRNO: CInt = 0x08000000.toCInt()

public val TDP_EXECVMSPC: CInt = 0x40000000.toCInt()

public val TDI_SUSPENDED: CInt = 0x0001.toCInt()

public val TDI_SLEEPING: CInt = 0x0002.toCInt()

public val TDI_SWAPPED: CInt = 0x0004.toCInt()

public val TDI_LOCK: CInt = 0x0008.toCInt()

public val TDI_IWAIT: CInt = 0x0010.toCInt()

public val P_ADVLOCK: CInt = 0x00000001.toCInt()

public val P_CONTROLT: CInt = 0x00000002.toCInt()

public val P_KPROC: CInt = 0x00000004.toCInt()

public val P_UNUSED3: CInt = 0x00000008.toCInt()

public val P_IDLEPROC: CInt = 0x00000008.toCInt()

public val P_PPWAIT: CInt = 0x00000010.toCInt()

public val P_PROFIL: CInt = 0x00000020.toCInt()

public val P_STOPPROF: CInt = 0x00000040.toCInt()

public val P_HADTHREADS: CInt = 0x00000080.toCInt()

public val P_SUGID: CInt = 0x00000100.toCInt()

public val P_SYSTEM: CInt = 0x00000200.toCInt()

public val P_SINGLE_EXIT: CInt = 0x00000400.toCInt()

public val P_TRACED: CInt = 0x00000800.toCInt()

public val P_WAITED: CInt = 0x00001000.toCInt()

public val P_WEXIT: CInt = 0x00002000.toCInt()

public val P_EXEC: CInt = 0x00004000.toCInt()

public val P_WKILLED: CInt = 0x00008000.toCInt()

public val P_CONTINUED: CInt = 0x00010000.toCInt()

public val P_STOPPED_SIG: CInt = 0x00020000.toCInt()

public val P_STOPPED_TRACE: CInt = 0x00040000.toCInt()

public val P_STOPPED_SINGLE: CInt = 0x00080000.toCInt()

public val P_PROTECTED: CInt = 0x00100000.toCInt()

public val P_SIGEVENT: CInt = 0x00200000.toCInt()

public val P_SINGLE_BOUNDARY: CInt = 0x00400000.toCInt()

public val P_HWPMC: CInt = 0x00800000.toCInt()

public val P_JAILED: CInt = 0x01000000.toCInt()

public val P_TOTAL_STOP: CInt = 0x02000000.toCInt()

public val P_INEXEC: CInt = 0x04000000.toCInt()

public val P_STATCHILD: CInt = 0x08000000.toCInt()

public val P_INMEM: CInt = 0x10000000.toCInt()

public val P_SWAPPINGOUT: CInt = 0x20000000.toCInt()

public val P_SWAPPINGIN: CInt = 0x40000000.toCInt()

public val P_PPTRACE: CInt = 0x80000000L.toCInt()

public val P_STOPPED: CInt = P_STOPPED_SIG or P_STOPPED_SINGLE or P_STOPPED_TRACE

public val P2_INHERIT_PROTECTED: CInt = 0x00000001.toCInt()

public val P2_NOTRACE: CInt = 0x00000002.toCInt()

public val P2_NOTRACE_EXEC: CInt = 0x00000004.toCInt()

public val P2_AST_SU: CInt = 0x00000008.toCInt()

public val P2_PTRACE_FSTP: CInt = 0x00000010.toCInt()

public val P2_TRAPCAP: CInt = 0x00000020.toCInt()

public val P2_STKGAP_DISABLE: CInt = 0x00000800.toCInt()

public val P2_STKGAP_DISABLE_EXEC: CInt = 0x00001000.toCInt()

public val P_TREE_ORPHANED: CInt = 0x00000001.toCInt()

public val P_TREE_FIRST_ORPHAN: CInt = 0x00000002.toCInt()

public val P_TREE_REAPER: CInt = 0x00000004.toCInt()

public val SIDL: CChar = 1.toCChar()

public val SRUN: CChar = 2.toCChar()

public val SSLEEP: CChar = 3.toCChar()

public val SSTOP: CChar = 4.toCChar()

public val SZOMB: CChar = 5.toCChar()

public val SWAIT: CChar = 6.toCChar()

public val SLOCK: CChar = 7.toCChar()

public val P_MAGIC: CInt = 0xbeeffaceL.toCInt()

public val TDP_SIGFASTBLOCK: CInt = 0x00000100.toCInt()

public val TDP_UIOHELD: CInt = 0x10000000.toCInt()

public val TDP_SIGFASTPENDING: CInt = 0x80000000L.toCInt()

public val TDP2_COMPAT32RB: CInt = 0x00000002.toCInt()

public val P2_PROTMAX_ENABLE: CInt = 0x00000200.toCInt()

public val P2_PROTMAX_DISABLE: CInt = 0x00000400.toCInt()

public val TDP2_SBPAGES: CInt = 0x00000001.toCInt()

public val P2_ASLR_ENABLE: CInt = 0x00000040.toCInt()

public val P2_ASLR_DISABLE: CInt = 0x00000080.toCInt()

public val P2_ASLR_IGNSTART: CInt = 0x00000100.toCInt()

public val P_TREE_GRPEXITED: CInt = 0x00000008.toCInt()

// libprocstat.h
public val PS_FST_VTYPE_VNON: CInt = 1.toCInt()

public val PS_FST_VTYPE_VREG: CInt = 2.toCInt()

public val PS_FST_VTYPE_VDIR: CInt = 3.toCInt()

public val PS_FST_VTYPE_VBLK: CInt = 4.toCInt()

public val PS_FST_VTYPE_VCHR: CInt = 5.toCInt()

public val PS_FST_VTYPE_VLNK: CInt = 6.toCInt()

public val PS_FST_VTYPE_VSOCK: CInt = 7.toCInt()

public val PS_FST_VTYPE_VFIFO: CInt = 8.toCInt()

public val PS_FST_VTYPE_VBAD: CInt = 9.toCInt()

public val PS_FST_VTYPE_UNKNOWN: CInt = 255.toCInt()

public val PS_FST_TYPE_VNODE: CInt = 1.toCInt()

public val PS_FST_TYPE_FIFO: CInt = 2.toCInt()

public val PS_FST_TYPE_SOCKET: CInt = 3.toCInt()

public val PS_FST_TYPE_PIPE: CInt = 4.toCInt()

public val PS_FST_TYPE_PTS: CInt = 5.toCInt()

public val PS_FST_TYPE_KQUEUE: CInt = 6.toCInt()

public val PS_FST_TYPE_MQUEUE: CInt = 8.toCInt()

public val PS_FST_TYPE_SHM: CInt = 9.toCInt()

public val PS_FST_TYPE_SEM: CInt = 10.toCInt()

public val PS_FST_TYPE_UNKNOWN: CInt = 11.toCInt()

public val PS_FST_TYPE_NONE: CInt = 12.toCInt()

public val PS_FST_TYPE_PROCDESC: CInt = 13.toCInt()

public val PS_FST_TYPE_DEV: CInt = 14.toCInt()

public val PS_FST_TYPE_EVENTFD: CInt = 15.toCInt()

public val PS_FST_UFLAG_RDIR: CInt = 0x0001.toCInt()

public val PS_FST_UFLAG_CDIR: CInt = 0x0002.toCInt()

public val PS_FST_UFLAG_JAIL: CInt = 0x0004.toCInt()

public val PS_FST_UFLAG_TRACE: CInt = 0x0008.toCInt()

public val PS_FST_UFLAG_TEXT: CInt = 0x0010.toCInt()

public val PS_FST_UFLAG_MMAP: CInt = 0x0020.toCInt()

public val PS_FST_UFLAG_CTTY: CInt = 0x0040.toCInt()

public val PS_FST_FFLAG_READ: CInt = 0x0001.toCInt()

public val PS_FST_FFLAG_WRITE: CInt = 0x0002.toCInt()

public val PS_FST_FFLAG_NONBLOCK: CInt = 0x0004.toCInt()

public val PS_FST_FFLAG_APPEND: CInt = 0x0008.toCInt()

public val PS_FST_FFLAG_SHLOCK: CInt = 0x0010.toCInt()

public val PS_FST_FFLAG_EXLOCK: CInt = 0x0020.toCInt()

public val PS_FST_FFLAG_ASYNC: CInt = 0x0040.toCInt()

public val PS_FST_FFLAG_SYNC: CInt = 0x0080.toCInt()

public val PS_FST_FFLAG_NOFOLLOW: CInt = 0x0100.toCInt()

public val PS_FST_FFLAG_CREAT: CInt = 0x0200.toCInt()

public val PS_FST_FFLAG_TRUNC: CInt = 0x0400.toCInt()

public val PS_FST_FFLAG_EXCL: CInt = 0x0800.toCInt()

public val PS_FST_FFLAG_DIRECT: CInt = 0x1000.toCInt()

public val PS_FST_FFLAG_EXEC: CInt = 0x2000.toCInt()

public val PS_FST_FFLAG_HASLOCK: CInt = 0x4000.toCInt()

// sys/mount.h

/**
 * File identifier.
 * These are unique per filesystem on a single machine.
 *
 * Note that the offset of fidData is 4 bytes, so care must be taken to avoid
 * undefined behavior accessing unaligned fields within an embedded struct.
 */
public val MAXFIDSZ: CInt = 16.toCInt()

/**
 * Length of type name including null.
 */
public val MFSNAMELEN: CInt = 16.toCInt()

/**
 * Size of on/from name bufs.
 */
public val MNAMELEN: CInt = 88.toCInt()

/**
 * Using journaled soft updates.
 */
public val MNT_SUJ: kotlin.ULong = 0x100000000uL

/**
 * Mounted by automountd(8).
 */
public val MNT_AUTOMOUNTED: kotlin.ULong = 0x200000000uL

/**
 * Filesys metadata untrusted.
 */
public val MNT_UNTRUSTED: kotlin.ULong = 0x800000000uL

/**
 * Require TLS.
 */
public val MNT_EXTLS: kotlin.ULong = 0x4000000000uL

/**
 * Require TLS with client cert.
 */
public val MNT_EXTLSCERT: kotlin.ULong = 0x8000000000uL

/**
 * Require TLS with user cert.
 */
public val MNT_EXTLSCERTUSER: kotlin.ULong = 0x10000000000uL

/**
 * Filesystem is stored locally.
 */
public val MNT_LOCAL: kotlin.ULong = 0x000001000uL

/**
 * Quotas are enabled on fs.
 */
public val MNT_QUOTA: kotlin.ULong = 0x000002000uL

/**
 * Identifies the root fs.
 */
public val MNT_ROOTFS: kotlin.ULong = 0x000004000uL

/**
 * Mounted by a user.
 */
public val MNT_USER: kotlin.ULong = 0x000008000uL

/**
 * Do not show entry in df.
 */
public val MNT_IGNORE: kotlin.ULong = 0x000800000uL

/**
 * Filesystem is verified.
 */
public val MNT_VERIFIED: kotlin.ULong = 0x400000000uL

/**
 * Do not cover a mount point.
 */
public val MNT_NOCOVER: kotlin.ULong = 0x001000000000uL

/**
 * Only mount on empty dir.
 */
public val MNT_EMPTYDIR: kotlin.ULong = 0x002000000000uL

/**
 * Recursively unmount uppers.
 */
public val MNT_RECURSE: kotlin.ULong = 0x100000000000uL

/**
 * Unmount in async context.
 */
public val MNT_DEFERRED: kotlin.ULong = 0x200000000000uL

/**
 * Get configured filesystems.
 */
public val VFS_VFSCONF: CInt = 0.toCInt()

/**
 * Generic filesystem information.
 */
public val VFS_GENERIC: CInt = 0.toCInt()

/**
 * int: highest defined filesystem type.
 */
public val VFS_MAXTYPENUM: CInt = 1.toCInt()

/**
 * struct: vfsconf for filesystem given as next argument.
 */
public val VFS_CONF: CInt = 2.toCInt()

/**
 * Synchronously wait for I/O to complete.
 */
public val MNT_WAIT: CInt = 1.toCInt()

/**
 * Start all I/O, but do not wait for it.
 */
public val MNT_NOWAIT: CInt = 2.toCInt()

/**
 * Push data not written by filesystem syncer.
 */
public val MNT_LAZY: CInt = 3.toCInt()

/**
 * Suspend file system after sync.
 */
public val MNT_SUSPEND: CInt = 4.toCInt()

public val MAXSECFLAVORS: CInt = 5.toCInt()

/**
 * Statically compiled into kernel.
 */
public val VFCF_STATIC: CInt = 0x00010000.toCInt()

/**
 * May get data over the network.
 */
public val VFCF_NETWORK: CInt = 0x00020000.toCInt()

/**
 * Writes are not implemented.
 */
public val VFCF_READONLY: CInt = 0x00040000.toCInt()

/**
 * Data does not represent real files.
 */
public val VFCF_SYNTHETIC: CInt = 0x00080000.toCInt()

/**
 * Aliases some other mounted FS.
 */
public val VFCF_LOOPBACK: CInt = 0x00100000.toCInt()

/**
 * Stores file names as Unicode.
 */
public val VFCF_UNICODE: CInt = 0x00200000.toCInt()

/**
 * Can be mounted from within a jail.
 */
public val VFCF_JAIL: CInt = 0x00400000.toCInt()

/**
 * Supports delegated administration.
 */
public val VFCF_DELEGADMIN: CInt = 0x00800000.toCInt()

/**
 * Stop at Boundary: defer stop requests to kernel->user (AST) transition.
 */
public val VFCF_SBDRY: CInt = 0x01000000.toCInt()

// time.h

/**
 * not on dst
 */
public val DST_NONE: CInt = 0.toCInt()

/**
 * USA style dst
 */
public val DST_USA: CInt = 1.toCInt()

/**
 * Australian style dst
 */
public val DST_AUST: CInt = 2.toCInt()

/**
 * Western European dst
 */
public val DST_WET: CInt = 3.toCInt()

/**
 * Middle European dst
 */
public val DST_MET: CInt = 4.toCInt()

/**
 * Eastern European dst
 */
public val DST_EET: CInt = 5.toCInt()

/**
 * Canada
 */
public val DST_CAN: CInt = 6.toCInt()

public val CPUCLOCK_WHICH_PID: CInt = 0.toCInt()

public val CPUCLOCK_WHICH_TID: CInt = 1.toCInt()

public val MFD_CLOEXEC: CUint = 0x00000001u.toCUint()

public val MFD_ALLOW_SEALING: CUint = 0x00000002u.toCUint()

public val MFD_HUGETLB: CUint = 0x00000004u.toCUint()

public val MFD_HUGE_MASK: CUint = 0xFC000000u.toCUint()

public val MFD_HUGE_64KB: CUint = 16u.toCUint() shl 26

public val MFD_HUGE_512KB: CUint = 19u.toCUint() shl 26

public val MFD_HUGE_1MB: CUint = 20u.toCUint() shl 26

public val MFD_HUGE_2MB: CUint = 21u.toCUint() shl 26

public val MFD_HUGE_8MB: CUint = 23u.toCUint() shl 26

public val MFD_HUGE_16MB: CUint = 24u.toCUint() shl 26

public val MFD_HUGE_32MB: CUint = 25u.toCUint() shl 26

public val MFD_HUGE_256MB: CUint = 28u.toCUint() shl 26

public val MFD_HUGE_512MB: CUint = 29u.toCUint() shl 26

public val MFD_HUGE_1GB: CUint = 30u.toCUint() shl 26

public val MFD_HUGE_2GB: CUint = 31u.toCUint() shl 26

public val MFD_HUGE_16GB: CUint = 34u.toCUint() shl 26

public val SHM_LARGEPAGE_ALLOC_DEFAULT: CInt = 0.toCInt()

public val SHM_LARGEPAGE_ALLOC_NOWAIT: CInt = 1.toCInt()

public val SHM_LARGEPAGE_ALLOC_HARD: CInt = 2.toCInt()

public val SHM_RENAME_NOREPLACE: CInt = 1.toCInt() shl 0

public val SHM_RENAME_EXCHANGE: CInt = 1.toCInt() shl 1

// sys/umtx.h
public val UMTX_OP_WAIT: CInt = 2.toCInt()

public val UMTX_OP_WAKE: CInt = 3.toCInt()

public val UMTX_OP_MUTEX_TRYLOCK: CInt = 4.toCInt()

public val UMTX_OP_MUTEX_LOCK: CInt = 5.toCInt()

public val UMTX_OP_MUTEX_UNLOCK: CInt = 6.toCInt()

public val UMTX_OP_SET_CEILING: CInt = 7.toCInt()

public val UMTX_OP_CV_WAIT: CInt = 8.toCInt()

public val UMTX_OP_CV_SIGNAL: CInt = 9.toCInt()

public val UMTX_OP_CV_BROADCAST: CInt = 10.toCInt()

public val UMTX_OP_WAIT_UINT: CInt = 11.toCInt()

public val UMTX_OP_RW_RDLOCK: CInt = 12.toCInt()

public val UMTX_OP_RW_WRLOCK: CInt = 13.toCInt()

public val UMTX_OP_RW_UNLOCK: CInt = 14.toCInt()

public val UMTX_OP_WAIT_UINT_PRIVATE: CInt = 15.toCInt()

public val UMTX_OP_WAKE_PRIVATE: CInt = 16.toCInt()

public val UMTX_OP_MUTEX_WAIT: CInt = 17.toCInt()

public val UMTX_OP_NWAKE_PRIVATE: CInt = 21.toCInt()

public val UMTX_OP_MUTEX_WAKE2: CInt = 22.toCInt()

public val UMTX_OP_SEM2_WAIT: CInt = 23.toCInt()

public val UMTX_OP_SEM2_WAKE: CInt = 24.toCInt()

public val UMTX_OP_SHM: CInt = 25.toCInt()

public val UMTX_OP_ROBUST_LISTS: CInt = 26.toCInt()

public val UMTX_ABSTIME: kotlin.UInt = 1u

public val CPU_LEVEL_ROOT: CInt = 1.toCInt()

public val CPU_LEVEL_CPUSET: CInt = 2.toCInt()

public val CPU_LEVEL_WHICH: CInt = 3.toCInt()

public val CPU_WHICH_TID: CInt = 1.toCInt()

public val CPU_WHICH_PID: CInt = 2.toCInt()

public val CPU_WHICH_CPUSET: CInt = 3.toCInt()

public val CPU_WHICH_IRQ: CInt = 4.toCInt()

public val CPU_WHICH_JAIL: CInt = 5.toCInt()

// net/route.h
public val RTF_LLDATA: CInt = 0x400.toCInt()

public val RTF_FIXEDMTU: CInt = 0x80000.toCInt()

public val RTM_VERSION: CInt = 5.toCInt()

public val RTAX_MAX: CInt = 8.toCInt()

// sys/signal.h
public val SIGTHR: CInt = 32.toCInt()

public val SIGLWP: CInt = SIGTHR
