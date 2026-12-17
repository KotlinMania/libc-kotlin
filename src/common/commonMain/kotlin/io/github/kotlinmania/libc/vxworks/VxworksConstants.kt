@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.vxworks

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EAI_SERVICE: CInt = 9.toCInt()

public val EAI_SOCKTYPE: CInt = 10.toCInt()

public val EAI_SYSTEM: CInt = 11.toCInt()

public val INT_MAX: CInt = 0x7fffffff.toCInt()

public val INT_MIN: CInt = -INT_MAX - 1.toCInt()

// Clock Lib Stuff
public val CLOCK_REALTIME: CInt = 0x0.toCInt()

public val CLOCK_MONOTONIC: CInt = 0x1.toCInt()

public val CLOCK_PROCESS_CPUTIME_ID: CInt = 0x2.toCInt()

public val CLOCK_THREAD_CPUTIME_ID: CInt = 0x3.toCInt()

public val TIMER_ABSTIME: CInt = 0x1.toCInt()

public val TIMER_RELTIME: CInt = 0x0.toCInt()

// PTHREAD STUFF
public val PTHREAD_INITIALIZED_OBJ: CInt = 0xF70990EFL.toCInt()

public val PTHREAD_DESTROYED_OBJ: CInt = -1.toCInt()

public val PTHREAD_VALID_OBJ: CInt = 0xEC542A37L.toCInt()

public val PTHREAD_INVALID_OBJ: CInt = -1.toCInt()

public val PTHREAD_UNUSED_YET_OBJ: CInt = -1.toCInt()

public val PTHREAD_PRIO_NONE: CInt = 0.toCInt()

public val PTHREAD_PRIO_INHERIT: CInt = 1.toCInt()

public val PTHREAD_PRIO_PROTECT: CInt = 2.toCInt()

public val PTHREAD_MUTEX_NORMAL: CInt = 0.toCInt()

public val PTHREAD_MUTEX_ERRORCHECK: CInt = 1.toCInt()

public val PTHREAD_MUTEX_RECURSIVE: CInt = 2.toCInt()

public val PTHREAD_MUTEX_DEFAULT: CInt = PTHREAD_MUTEX_NORMAL

public val PTHREAD_STACK_MIN: Usize = 4096u.toUsize()

public val PTHREAD_SHARED_SEM_NAME_MAX: Usize = 30u.toUsize()

// sched.h
public val SCHED_FIFO: CInt = 0x01.toCInt()

public val SCHED_RR: CInt = 0x02.toCInt()

public val SCHED_OTHER: CInt = 0x04.toCInt()

public val SCHED_SPORADIC: CInt = 0x08.toCInt()

public val PRIO_PROCESS: CUint = 0u.toCUint()

public val SCHED_FIFO_HIGH_PRI: CInt = 255.toCInt()

public val SCHED_FIFO_LOW_PRI: CInt = 0.toCInt()

public val SCHED_RR_HIGH_PRI: CInt = 255.toCInt()

public val SCHED_RR_LOW_PRI: CInt = 0.toCInt()

public val SCHED_SPORADIC_HIGH_PRI: CInt = 255.toCInt()

public val SCHED_SPORADIC_LOW_PRI: CInt = 0.toCInt()

// ERRNO STUFF
public val ERROR: CInt = -1.toCInt()

public val OK: CInt = 0.toCInt()

public val EPERM: CInt = 1.toCInt()

// Not owner
public val ENOENT: CInt = 2.toCInt()

// No such file or directory
public val ESRCH: CInt = 3.toCInt()

// No such process
public val EINTR: CInt = 4.toCInt()

// Interrupted system call
public val EIO: CInt = 5.toCInt()

// I/O error
public val ENXIO: CInt = 6.toCInt()

// No such device or address
public val E2BIG: CInt = 7.toCInt()

// Arg list too long
public val ENOEXEC: CInt = 8.toCInt()

// Exec format error
public val EBADF: CInt = 9.toCInt()

// Bad file number
public val ECHILD: CInt = 10.toCInt()

// No children
public val EAGAIN: CInt = 11.toCInt()

// No more processes
public val ENOMEM: CInt = 12.toCInt()

// Not enough core
public val EACCES: CInt = 13.toCInt()

// Permission denied
public val EFAULT: CInt = 14.toCInt()

public val ENOTEMPTY: CInt = 15.toCInt()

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

public val ENAMETOOLONG: CInt = 26.toCInt()

public val EFBIG: CInt = 27.toCInt()

public val ENOSPC: CInt = 28.toCInt()

public val ESPIPE: CInt = 29.toCInt()

public val EROFS: CInt = 30.toCInt()

public val EMLINK: CInt = 31.toCInt()

public val EPIPE: CInt = 32.toCInt()

public val EDEADLK: CInt = 33.toCInt()

public val ENOLCK: CInt = 34.toCInt()

public val ENOTSUP: CInt = 35.toCInt()

public val EMSGSIZE: CInt = 36.toCInt()

public val EDOM: CInt = 37.toCInt()

public val ERANGE: CInt = 38.toCInt()

public val EDOOM: CInt = 39.toCInt()

public val EDESTADDRREQ: CInt = 40.toCInt()

public val EPROTOTYPE: CInt = 41.toCInt()

public val ENOPROTOOPT: CInt = 42.toCInt()

public val EPROTONOSUPPORT: CInt = 43.toCInt()

public val ESOCKTNOSUPPORT: CInt = 44.toCInt()

public val EOPNOTSUPP: CInt = 45.toCInt()

public val EPFNOSUPPORT: CInt = 46.toCInt()

public val EAFNOSUPPORT: CInt = 47.toCInt()

public val EADDRINUSE: CInt = 48.toCInt()

public val EADDRNOTAVAIL: CInt = 49.toCInt()

public val ENOTSOCK: CInt = 50.toCInt()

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

public val ENETDOWN: CInt = 62.toCInt()

public val ETXTBSY: CInt = 63.toCInt()

public val ELOOP: CInt = 64.toCInt()

public val EHOSTUNREACH: CInt = 65.toCInt()

public val ENOTBLK: CInt = 66.toCInt()

public val EHOSTDOWN: CInt = 67.toCInt()

public val EINPROGRESS: CInt = 68.toCInt()

public val EALREADY: CInt = 69.toCInt()

public val EWOULDBLOCK: CInt = 70.toCInt()

public val ENOSYS: CInt = 71.toCInt()

public val ECANCELED: CInt = 72.toCInt()

public val ENOSR: CInt = 74.toCInt()

public val ENOSTR: CInt = 75.toCInt()

public val EPROTO: CInt = 76.toCInt()

public val EBADMSG: CInt = 77.toCInt()

public val ENODATA: CInt = 78.toCInt()

public val ETIME: CInt = 79.toCInt()

public val ENOMSG: CInt = 80.toCInt()

public val EFPOS: CInt = 81.toCInt()

public val EILSEQ: CInt = 82.toCInt()

public val EDQUOT: CInt = 83.toCInt()

public val EIDRM: CInt = 84.toCInt()

public val EOVERFLOW: CInt = 85.toCInt()

public val EMULTIHOP: CInt = 86.toCInt()

public val ENOLINK: CInt = 87.toCInt()

public val ESTALE: CInt = 88.toCInt()

public val EOWNERDEAD: CInt = 89.toCInt()

public val ENOTRECOVERABLE: CInt = 90.toCInt()

// NFS errnos: Refer to pkgsV2/storage/fs/nfs/h/nfs/nfsCommon.h
public val M_NFS_STAT: CInt = 48.toCInt() shl 16

public val S_NFS_LIB_NFS_OK: CInt = OK

public val S_NFS_LIB_NFSERR_PERM: CInt = EPERM

public val S_NFS_LIB_NFSERR_NOENT: CInt = ENOENT

public val S_NFS_LIB_NFSERR_IO: CInt = EIO

public val S_NFS_LIB_NFSERR_NXIO: CInt = ENXIO

public val S_NFS_LIB_NFSERR_ACCESS: CInt = EACCES

public val S_NFS_LIB_NFSERR_EXIST: CInt = EEXIST

public val S_NFS_LIB_NFSERR_ENODEV: CInt = ENODEV

public val S_NFS_LIB_NFSERR_NOTDIR: CInt = ENOTDIR

public val S_NFS_LIB_NFSERR_ISDIR: CInt = EISDIR

public val S_NFS_LIB_NFSERR_INVAL: CInt = EINVAL

public val S_NFS_LIB_NFSERR_FBIG: CInt = EFBIG

public val S_NFS_LIB_NFSERR_NOSPC: CInt = ENOSPC

public val S_NFS_LIB_NFSERR_ROFS: CInt = EROFS

public val S_NFS_LIB_NFSERR_NAMETOOLONG: CInt = ENAMETOOLONG

public val S_NFS_LIB_NFSERR_NOTEMPTY: CInt = ENOTEMPTY

public val S_NFS_LIB_NFSERR_DQUOT: CInt = EDQUOT

public val S_NFS_LIB_NFSERR_STALE: CInt = ESTALE

public val S_NFS_LIB_NFSERR_WFLUSH: CInt = M_NFS_STAT or Nfsstat.NfserrWflush.value.toCInt()

public val S_NFS_LIB_NFSERR_REMOTE: CInt = M_NFS_STAT or Nfsstat.NfserrRemote.value.toCInt()

public val S_NFS_LIB_NFSERR_BADHANDLE: CInt = M_NFS_STAT or Nfsstat.NfserrBadhandle.value.toCInt()

public val S_NFS_LIB_NFSERR_NOT_SYNC: CInt = M_NFS_STAT or Nfsstat.NfserrNotSync.value.toCInt()

public val S_NFS_LIB_NFSERR_BAD_COOKIE: CInt = M_NFS_STAT or Nfsstat.NfserrBadCookie.value.toCInt()

public val S_NFS_LIB_NFSERR_NOTSUPP: CInt = EOPNOTSUPP

public val S_NFS_LIB_NFSERR_TOOSMALL: CInt = M_NFS_STAT or Nfsstat.NfserrToosmall.value.toCInt()

public val S_NFS_LIB_NFSERR_SERVERFAULT: CInt = EIO

public val S_NFS_LIB_NFSERR_BADTYPE: CInt = M_NFS_STAT or Nfsstat.NfserrBadtype.value.toCInt()

public val S_NFS_LIB_NFSERR_JUKEBOX: CInt = M_NFS_STAT or Nfsstat.NfserrJukebox.value.toCInt()

// internal offset values for below constants
public val TASK_ERROR_BASE: CInt = 0x00030000.toCInt()

public val SEM_ERROR_BASE: CInt = 0x00160000.toCInt()

public val OBJ_ERROR_BASE: CInt = 0x003d0000.toCInt()

// taskLibCommon.h
public val S_TASK_LIB_NAME_NOT_FOUND: CInt = TASK_ERROR_BASE + 0x0065.toCInt()

public val S_TASK_LIB_TASK_HOOK_TABLE_FULL: CInt = TASK_ERROR_BASE + 0x0066.toCInt()

public val S_TASK_LIB_TASK_HOOK_NOT_FOUND: CInt = TASK_ERROR_BASE + 0x0067.toCInt()

public val S_TASK_LIB_ILLEGAL_PRIORITY: CInt = TASK_ERROR_BASE + 0x006D.toCInt()

// Note(vxworks): could also be useful for TASK_DESC type
public val VX_TASK_NAME_LENGTH: CInt = 31.toCInt()

public val VX_TASK_RENAME_LENGTH: CInt = 16.toCInt()

public val TCIFLUSH: CInt = 0.toCInt()

public val VINTR: Usize = 0u.toUsize()

public val VQUIT: Usize = 1u.toUsize()

public val VERASE: Usize = 2u.toUsize()

public val VKILL: Usize = 3u.toUsize()

public val VEOF: Usize = 4u.toUsize()

public val VMIN: Usize = 16u.toUsize()

public val VTIME: Usize = 17u.toUsize()

// semLibCommon.h
public val S_SEM_LIB_INVALID_STATE: CInt = SEM_ERROR_BASE + 0x0065.toCInt()

public val S_SEM_LIB_INVALID_OPTION: CInt = SEM_ERROR_BASE + 0x0066.toCInt()

public val S_SEM_LIB_INVALID_QUEUE_TYPE: CInt = SEM_ERROR_BASE + 0x0067.toCInt()

public val S_SEM_LIB_INVALID_OPERATION: CInt = SEM_ERROR_BASE + 0x0068.toCInt()

// objLibCommon.h
public val S_OBJ_LIB_OBJ_ID_ERROR: CInt = OBJ_ERROR_BASE + 0x0001.toCInt()

public val S_OBJ_LIB_OBJ_UNAVAILABLE: CInt = OBJ_ERROR_BASE + 0x0002.toCInt()

public val S_OBJ_LIB_OBJ_DELETED: CInt = OBJ_ERROR_BASE + 0x0003.toCInt()

public val S_OBJ_LIB_OBJ_TIMEOUT: CInt = OBJ_ERROR_BASE + 0x0004.toCInt()

public val S_OBJ_LIB_OBJ_NO_METHOD: CInt = OBJ_ERROR_BASE + 0x0005.toCInt()

// netinet/in.h
public val IPPROTO_IP: CInt = 0.toCInt()

public val IPPROTO_ICMP: CInt = 1.toCInt()

public val IPPROTO_TCP: CInt = 6.toCInt()

public val IPPROTO_IPV6: CInt = 41.toCInt()

public val IPPROTO_ICMPV6: CInt = 58.toCInt()

public val INADDR_ANY: InAddrT = 0u

public val INADDR_LOOPBACK: InAddrT = 2130706433u

public val INADDR_BROADCAST: InAddrT = 4294967295u

public val INADDR_NONE: InAddrT = 4294967295u

// netinet6/in6.h
public val IN6ADDR_LOOPBACK_INIT: In6Addr
    get() = In6Addr(s6Addr = ubyteArrayOf(0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 1u.toUByte()), fieldLayout = PrimitiveArrayLayouts.uByteArray(16))

public val IN6ADDR_ANY_INIT: In6Addr
    get() = In6Addr(s6Addr = ubyteArrayOf(0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte()), fieldLayout = PrimitiveArrayLayouts.uByteArray(16))

// udp.h
public val IPPROTO_UDP: CInt = 17.toCInt()

public val IP_TTL: CInt = 4.toCInt()

public val IP_MULTICAST_IF: CInt = 9.toCInt()

public val IP_MULTICAST_TTL: CInt = 10.toCInt()

public val IP_MULTICAST_LOOP: CInt = 11.toCInt()

public val IP_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IP_DROP_MEMBERSHIP: CInt = 13.toCInt()

// netdb.h
public val NI_MAXHOST: CInt = 1025.toCInt()

// in6.h
public val IPV6_V6ONLY: CInt = 1.toCInt()

public val IPV6_UNICAST_HOPS: CInt = 4.toCInt()

public val IPV6_MULTICAST_IF: CInt = 9.toCInt()

public val IPV6_MULTICAST_HOPS: CInt = 10.toCInt()

public val IPV6_MULTICAST_LOOP: CInt = 11.toCInt()

public val IPV6_ADD_MEMBERSHIP: CInt = 12.toCInt()

public val IPV6_DROP_MEMBERSHIP: CInt = 13.toCInt()

// STAT Stuff
public val S_IFMT: CInt = 61440.toCInt()

public val S_IFIFO: CInt = 4096.toCInt()

public val S_IFCHR: CInt = 8192.toCInt()

public val S_IFDIR: CInt = 16384.toCInt()

public val S_IFBLK: CInt = 24576.toCInt()

public val S_IFREG: CInt = 32768.toCInt()

public val S_IFLNK: CInt = 40960.toCInt()

public val S_IFSHM: CInt = 45056.toCInt()

public val S_IFSOCK: CInt = 49152.toCInt()

public val S_ISUID: CInt = 2048.toCInt()

public val S_ISGID: CInt = 1024.toCInt()

public val S_ISTXT: CInt = 512.toCInt()

public val S_ISVTX: CInt = 512.toCInt()

public val S_IRUSR: CInt = 256.toCInt()

public val S_IWUSR: CInt = 128.toCInt()

public val S_IXUSR: CInt = 64.toCInt()

public val S_IRWXU: CInt = 448.toCInt()

public val S_IRGRP: CInt = 32.toCInt()

public val S_IWGRP: CInt = 16.toCInt()

public val S_IXGRP: CInt = 8.toCInt()

public val S_IRWXG: CInt = 56.toCInt()

public val S_IROTH: CInt = 4.toCInt()

public val S_IWOTH: CInt = 2.toCInt()

public val S_IXOTH: CInt = 1.toCInt()

public val S_IRWXO: CInt = 7.toCInt()

public val UTIME_OMIT: CLong = 0x3ffffffe.toCLong()

public val UTIME_NOW: CLong = 0x3fffffff.toCLong()

// socket.h
public val SOL_SOCKET: CInt = 0xffff.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val SO_DEBUG: CInt = 0x0001.toCInt()

public val SO_REUSEADDR: CInt = 0x0004.toCInt()

public val SO_KEEPALIVE: CInt = 0x0008.toCInt()

public val SO_DONTROUTE: CInt = 0x0010.toCInt()

public val SO_RCVLOWAT: CInt = 0x0012.toCInt()

public val SO_SNDLOWAT: CInt = 0x0013.toCInt()

public val SO_SNDTIMEO: CInt = 0x1005.toCInt()

public val SO_ACCEPTCONN: CInt = 0x001e.toCInt()

public val SO_BROADCAST: CInt = 0x0020.toCInt()

public val SO_USELOOPBACK: CInt = 0x0040.toCInt()

public val SO_LINGER: CInt = 0x0080.toCInt()

public val SO_REUSEPORT: CInt = 0x0200.toCInt()

public val SO_VLAN: CInt = 0x8000.toCInt()

public val SO_SNDBUF: CInt = 0x1001.toCInt()

public val SO_RCVBUF: CInt = 0x1002.toCInt()

public val SO_RCVTIMEO: CInt = 0x1006.toCInt()

public val SO_ERROR: CInt = 0x1007.toCInt()

public val SO_TYPE: CInt = 0x1008.toCInt()

public val SO_BINDTODEVICE: CInt = 0x1010.toCInt()

public val SO_OOBINLINE: CInt = 0x1011.toCInt()

public val SO_CONNTIMEO: CInt = 0x100a.toCInt()

public val SOCK_STREAM: CInt = 1.toCInt()

public val SOCK_DGRAM: CInt = 2.toCInt()

public val SOCK_RAW: CInt = 3.toCInt()

public val SOCK_RDM: CInt = 4.toCInt()

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOCK_PACKET: CInt = 10.toCInt()

public val SS_MAXSIZE: Usize = 128u.toUsize()

public val MSG_OOB: CInt = 0x0001.toCInt()

public val MSG_PEEK: CInt = 0x0002.toCInt()

public val MSG_DONTROUTE: CInt = 0x0004.toCInt()

public val MSG_EOR: CInt = 0x0008.toCInt()

public val MSG_TRUNC: CInt = 0x0010.toCInt()

public val MSG_CTRUNC: CInt = 0x0020.toCInt()

public val MSG_WAITALL: CInt = 0x0040.toCInt()

public val MSG_DONTWAIT: CInt = 0x0080.toCInt()

public val MSG_EOF: CInt = 0x0100.toCInt()

public val MSG_EXP: CInt = 0x0200.toCInt()

public val MSG_MBUF: CInt = 0x0400.toCInt()

public val MSG_NOTIFICATION: CInt = 0x0800.toCInt()

public val MSG_COMPAT: CInt = 0x8000.toCInt()

public val AF_UNSPEC: CInt = 0.toCInt()

public val AF_LOCAL: CInt = 1.toCInt()

public val PF_LOCAL: CInt = AF_LOCAL

public val PF_UNIX: CInt = PF_LOCAL

public val PF_UNSPEC: CInt = AF_UNSPEC

public val AF_UNIX: CInt = AF_LOCAL

public val AF_INET: CInt = 2.toCInt()

public val PF_INET: CInt = AF_INET

public val AF_NETLINK: CInt = 16.toCInt()

public val AF_ROUTE: CInt = 17.toCInt()

public val AF_LINK: CInt = 18.toCInt()

public val AF_PACKET: CInt = 19.toCInt()

public val PSEUDO_AF_KEY: CInt = 27.toCInt()

public val AF_KEY: CInt = PSEUDO_AF_KEY

public val AF_INET6: CInt = 28.toCInt()

public val PF_INET6: CInt = AF_INET6

public val AF_SOCKDEV: CInt = 31.toCInt()

public val AF_TIPC: CInt = 33.toCInt()

public val AF_MIPC: CInt = 34.toCInt()

public val AF_MIPC_SAFE: CInt = 35.toCInt()

public val AF_MAX: CInt = 39.toCInt()

// termios.h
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

public val B57600: SpeedT = 57600u.toCUint()

public val B115200: SpeedT = 115200u.toCUint()

public val B230400: SpeedT = 230400u.toCUint()

public val IGNBRK: TcflagT = 0x00000001u.toCUint()

public val BRKINT: TcflagT = 0x00000002u.toCUint()

public val IGNCR: TcflagT = 0x00000200u.toCUint()

public val IGNPAR: TcflagT = 0x00000000u.toCUint()

public val INPCK: TcflagT = 0x00000020u.toCUint()

public val ISTRIP: TcflagT = 0x00000040u.toCUint()

public val INLCR: TcflagT = 0x00000100u.toCUint()

public val ISIG: TcflagT = 0x00000001u.toCUint()

public val IXOFF: TcflagT = 0x00010000u.toCUint()

public val IXON: TcflagT = 0x00002000u.toCUint()

public val PARMRK: TcflagT = 0x00000000u.toCUint()

public val NOFLSH: TcflagT = 0x00000000u.toCUint()

public val NCCS: Usize = 20u.toUsize()

public val OPOST: TcflagT = 0x00000001u.toCUint()

public val ONLCR: TcflagT = 0x00000004u.toCUint()

public val ECHO: TcflagT = 0x00000010u.toCUint()

public val OCRNL: TcflagT = 0x00000010u.toCUint()

public val ECHOE: TcflagT = 0x00000020u.toCUint()

public val ECHOK: TcflagT = 0x00000040u.toCUint()

public val ECHONL: TcflagT = 0x00000100u.toCUint()

// net/if.h
public val IFNAMSIZ: SizeT = 16u.toUsize()

public val IF_NAMESIZE: SizeT = IFNAMSIZ

// sioLibCommon.h
public val CLOCAL: TcflagT = 0x1u.toCUint()

public val CREAD: TcflagT = 0x2u.toCUint()

public val CS5: TcflagT = 0x0u.toCUint()

public val CS6: TcflagT = 0x4u.toCUint()

public val CS7: TcflagT = 0x8u.toCUint()

public val CS8: TcflagT = 0xcu.toCUint()

public val CSTOPB: TcflagT = 0x20u.toCUint()

public val CSIZE: TcflagT = 0xcu.toCUint()

public val PARODD: TcflagT = 0x80u.toCUint()

public val PARENB: TcflagT = 0x40u.toCUint()

public val DT_FIFO: CUchar = 1u.toCUchar()

public val DT_CHR: CUchar = 2u.toCUchar()

public val DT_DIR: CUchar = 4u.toCUchar()

public val DT_BLK: CUchar = 6u.toCUchar()

public val DT_REG: CUchar = 8u.toCUchar()

public val DT_LNK: CUchar = 10u.toCUchar()

public val DT_SOCK: CUchar = 12u.toCUchar()

public val FNM_NOMATCH: CInt = 1.toCInt()

public val FNM_NOESCAPE: CInt = 1.toCInt()

public val FNM_PATHNAME: CInt = 2.toCInt()

public val FNM_PERIOD: CInt = 4.toCInt()

public val FNM_CASEFOLD: CInt = 16.toCInt()

public val F_OK: CInt = 0.toCInt()

public val X_OK: CInt = 1.toCInt()

public val W_OK: CInt = 2.toCInt()

public val PC_CHOWN_RESTRICTED: CInt = 4.toCInt()

public val PC_LINK_MAX: CInt = 6.toCInt()

public val PC_MAX_CANON: CInt = 7.toCInt()

public val PC_MAX_INPUT: CInt = 8.toCInt()

public val PC_NAME_MAX: CInt = 9.toCInt()

public val PC_NO_TRUNC: CInt = 10.toCInt()

public val PC_PATH_MAX: CInt = 11.toCInt()

public val PC_PIPE_BUF: CInt = 12.toCInt()

public val PC_VDISABLE: CInt = 20.toCInt()

public val HUPCL: TcflagT = 0x10u.toCUint()

public val SHUT_RD: CInt = 0.toCInt()

public val SHUT_WR: CInt = 1.toCInt()

public val SHUT_RDWR: CInt = 2.toCInt()

public val ICANON: TcflagT = 0x00000002u.toCUint()

public val ICRNL: TcflagT = 0x00000400u.toCUint()

public val IEXTEN: TcflagT = 0x00000000u.toCUint()

public val TCP_NODELAY: CInt = 1.toCInt()

public val TCP_MAXSEG: CInt = 2.toCInt()

public val TCP_NOPUSH: CInt = 3.toCInt()

public val TCP_KEEPIDLE: CInt = 4.toCInt()

public val TCP_KEEPINTVL: CInt = 5.toCInt()

public val TCP_KEEPCNT: CInt = 6.toCInt()

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

// ioLib.h
public val FIONREAD: CInt = 0x40040001.toCInt()

public val FIOFLUSH: CInt = 2.toCInt()

public val FIOOPTIONS: CInt = 3.toCInt()

public val FIOBAUDRATE: CInt = 4.toCInt()

public val FIODISKFORMAT: CInt = 5.toCInt()

public val FIODISKINIT: CInt = 6.toCInt()

public val FIOSEEK: CInt = 7.toCInt()

public val FIOWHERE: CInt = 8.toCInt()

public val FIODIRENTRY: CInt = 9.toCInt()

public val FIORENAME: CInt = 10.toCInt()

public val FIOREADYCHANGE: CInt = 11.toCInt()

public val FIODISKCHANGE: CInt = 13.toCInt()

public val FIOCANCEL: CInt = 14.toCInt()

public val FIOSQUEEZE: CInt = 15.toCInt()

public val FIOGETNAME: CInt = 18.toCInt()

public val FIONBIO: CInt = 0x90040010L.toCInt()

public val PARM_PATH_MAX: CInt = 1024.toCInt()

// limits.h
public val PATH_MAX: CInt = PARM_PATH_MAX

public val POSIX_PATH_MAX: CInt = 256.toCInt()

// Some poll stuff
public val POLLIN: CShort = 0x0001.toCShort()

public val POLLPRI: CShort = 0x0002.toCShort()

public val POLLOUT: CShort = 0x0004.toCShort()

public val POLLRDNORM: CShort = 0x0040.toCShort()

public val POLLWRNORM: CShort = POLLOUT

public val POLLRDBAND: CShort = 0x0080.toCShort()

public val POLLWRBAND: CShort = 0x0100.toCShort()

public val POLLERR: CShort = 0x0008.toCShort()

public val POLLHUP: CShort = 0x0010.toCShort()

public val POLLNVAL: CShort = 0x0020.toCShort()

// fnctlcom.h
public val FD_CLOEXEC: CInt = 1.toCInt()

public val F_DUPFD: CInt = 0.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

public val F_GETOWN: CInt = 5.toCInt()

public val F_SETOWN: CInt = 6.toCInt()

public val F_GETLK: CInt = 7.toCInt()

public val F_SETLK: CInt = 8.toCInt()

public val F_SETLKW: CInt = 9.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 14.toCInt()

public val LOG_EMERG: CInt = 0.toCInt()

public val LOG_ALERT: CInt = 1.toCInt()

public val LOG_CRIT: CInt = 2.toCInt()

public val LOG_ERR: CInt = 3.toCInt()

public val LOG_WARNING: CInt = 4.toCInt()

public val LOG_NOTICE: CInt = 5.toCInt()

public val LOG_INFO: CInt = 6.toCInt()

public val LOG_DEBUG: CInt = 7.toCInt()

public val LOG_KERN: CInt = 0.toCInt() shl 3

public val LOG_USER: CInt = 1.toCInt() shl 3

public val LOG_MAIL: CInt = 2.toCInt() shl 3

public val LOG_DAEMON: CInt = 3.toCInt() shl 3

public val LOG_AUTH: CInt = 4.toCInt() shl 3

public val LOG_SYSLOG: CInt = 5.toCInt() shl 3

public val LOG_LPR: CInt = 6.toCInt() shl 3

public val LOG_NEWS: CInt = 7.toCInt() shl 3

public val LOG_UUCP: CInt = 8.toCInt() shl 3

public val LOG_LOCAL0: CInt = 16.toCInt() shl 3

public val LOG_LOCAL1: CInt = 17.toCInt() shl 3

public val LOG_LOCAL2: CInt = 18.toCInt() shl 3

public val LOG_LOCAL3: CInt = 19.toCInt() shl 3

public val LOG_LOCAL4: CInt = 20.toCInt() shl 3

public val LOG_LOCAL5: CInt = 21.toCInt() shl 3

public val LOG_LOCAL6: CInt = 22.toCInt() shl 3

public val LOG_LOCAL7: CInt = 23.toCInt() shl 3

public val LOG_PID: CInt = 0x01.toCInt()

public val LOG_CONS: CInt = 0x02.toCInt()

public val LOG_ODELAY: CInt = 0x04.toCInt()

public val LOG_NDELAY: CInt = 0x08.toCInt()

public val LOG_NOWAIT: CInt = 0x10.toCInt()

public val LOG_PRIMASK: CInt = 0x7.toCInt()

public val LOG_FACMASK: CInt = 0x3f8.toCInt()

// dlfcn.h
public val RTLD_LOCAL: CInt = 0.toCInt()

public val RTLD_LAZY: CInt = 1.toCInt()

public val RTLD_NOW: CInt = 2.toCInt()

public val RTLD_GLOBAL: CInt = 256.toCInt()

// signal.h
public val SIG_DFL: SighandlerT = 0.toUsize()

public val SIG_IGN: SighandlerT = 1.toUsize()

public val SIG_ERR: SighandlerT = ((-1).toIsize()).toUsize()

public val SIGHUP: CInt = 1.toCInt()

public val SIGINT: CInt = 2.toCInt()

public val SIGQUIT: CInt = 3.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGTRAP: CInt = 5.toCInt()

public val SIGABRT: CInt = 6.toCInt()

public val SIGEMT: CInt = 7.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGKILL: CInt = 9.toCInt()

public val SIGBUS: CInt = 10.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGFMT: CInt = 12.toCInt()

public val SIGPIPE: CInt = 13.toCInt()

public val SIGALRM: CInt = 14.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGCNCL: CInt = 16.toCInt()

public val SIGSTOP: CInt = 17.toCInt()

public val SIGTSTP: CInt = 18.toCInt()

public val SIGCONT: CInt = 19.toCInt()

public val SIGCHLD: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGUSR1: CInt = 30.toCInt()

public val SIGUSR2: CInt = 31.toCInt()

public val SIGPOLL: CInt = 32.toCInt()

public val SIGPROF: CInt = 33.toCInt()

public val SIGSYS: CInt = 34.toCInt()

public val SIGURG: CInt = 35.toCInt()

public val SIGVTALRM: CInt = 36.toCInt()

public val SIGXCPU: CInt = 37.toCInt()

public val SIGXFSZ: CInt = 38.toCInt()

public val SIGRTMIN: CInt = 48.toCInt()

public val SIGIO: CInt = SIGRTMIN

public val SIGWINCH: CInt = SIGRTMIN + 5.toCInt()

public val SIGLOST: CInt = SIGRTMIN + 6.toCInt()

public val SIG_BLOCK: CInt = 1.toCInt()

public val SIG_UNBLOCK: CInt = 2.toCInt()

public val SIG_SETMASK: CInt = 3.toCInt()

public val SA_NOCLDSTOP: CInt = 0x0001.toCInt()

public val SA_SIGINFO: CInt = 0x0002.toCInt()

public val SA_ONSTACK: CInt = 0x0004.toCInt()

public val SA_INTERRUPT: CInt = 0x0008.toCInt()

public val SA_RESETHAND: CInt = 0x0010.toCInt()

public val SA_RESTART: CInt = 0x0020.toCInt()

public val SA_NODEFER: CInt = 0x0040.toCInt()

public val SA_NOCLDWAIT: CInt = 0x0080.toCInt()

public val SI_SYNC: CInt = 0.toCInt()

public val SI_USER: CInt = -1.toCInt()

public val SI_QUEUE: CInt = -2.toCInt()

public val SI_TIMER: CInt = -3.toCInt()

public val SI_ASYNCIO: CInt = -4.toCInt()

public val SI_MESGQ: CInt = -5.toCInt()

public val SI_CHILD: CInt = -6.toCInt()

public val SI_KILL: CInt = SI_USER

public val AT_FDCWD: CInt = -100.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 0x100.toCInt()

public val AT_REMOVEDIR: CInt = 0x200.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x400.toCInt()

// vxParams.h definitions
public val PARM_NAME_MAX: CInt = 255.toCInt()

// WAIT STUFF
public val WNOHANG: CInt = 0x01.toCInt()

public val WUNTRACED: CInt = 0x02.toCInt()

public val WCONTINUED: CInt = 0x04.toCInt()

public val PTHREAD_MUTEXATTR_INITIALIZER: PthreadMutexattrT
    get() = PthreadMutexattrT(mutexAttrStatus = PTHREAD_INITIALIZED_OBJ, mutexAttrProtocol = PTHREAD_PRIO_NONE, mutexAttrPrioceiling = 0.toCInt(), mutexAttrType = PTHREAD_MUTEX_DEFAULT, mutexAttrPshared = 1.toCInt())

public val PTHREAD_CONDATTR_INITIALIZER: PthreadCondattrT
    get() = PthreadCondattrT(condAttrStatus = 0xf70990efL.toCInt(), condAttrPshared = 1.toCInt(), condAttrClockId = CLOCK_REALTIME)

public val PTHREAD_RWLOCKATTR_INITIALIZER: PthreadRwlockattrT
    get() = PthreadRwlockattrT(rwlockAttrStatus = PTHREAD_INITIALIZED_OBJ, rwlockAttrPshared = 1.toCInt(), rwlockAttrMaxReaders = 0u.toCUint(), rwlockAttrConformOpt = 1u.toCUint())

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

// rtpLibCommon.h
public val VX_RTP_NAME_LENGTH: CInt = 255.toCInt()

public val RTP_ID_ERROR: RtpId = -1.toCInt()

// h/public/unistd.h
// h/public/unistd.h
public val R_OK: CInt = 4.toCInt()

public val SC_ARG_MAX: CInt = 4.toCInt()

// Via unistd.h
public val SC_CHILD_MAX: CInt = 12.toCInt()

public val SC_CLK_TCK: CInt = 13.toCInt()

public val SC_GETPW_R_SIZE_MAX: CInt = 21.toCInt()

public val SC_HOST_NAME_MAX: CInt = 22.toCInt()

public val SC_NGROUPS_MAX: CInt = 36.toCInt()

public val SC_OPEN_MAX: CInt = 37.toCInt()

public val SC_PAGE_SIZE: CInt = 38.toCInt()

public val SC_PAGESIZE: CInt = 39.toCInt()

public val SC_STREAM_MAX: CInt = 59.toCInt()

public val SC_SYMLOOP_MAX: CInt = 60.toCInt()

public val SC_TTY_NAME_MAX: CInt = 87.toCInt()

public val SC_TZNAME_MAX: CInt = 89.toCInt()

public val SC_VERSION: CInt = 94.toCInt()

public val O_ACCMODE: CInt = 3.toCInt()

public val O_CLOEXEC: CInt = 0x100000.toCInt()

// fcntlcom
public val O_EXCL: CInt = 0x0800.toCInt()

public val O_CREAT: CInt = 0x0200.toCInt()

public val O_TRUNC: CInt = 0x0400.toCInt()

public val O_APPEND: CInt = 0x0008.toCInt()

public val O_RDWR: CInt = 0x0002.toCInt()

public val O_WRONLY: CInt = 0x0001.toCInt()

public val O_RDONLY: CInt = 0.toCInt()

public val O_NONBLOCK: CInt = 0x4000.toCInt()

// mman.h
public val PROT_NONE: CInt = 0x0000.toCInt()

public val PROT_READ: CInt = 0x0001.toCInt()

public val PROT_WRITE: CInt = 0x0002.toCInt()

public val PROT_EXEC: CInt = 0x0004.toCInt()

public val MAP_SHARED: CInt = 0x0001.toCInt()

public val MAP_PRIVATE: CInt = 0x0002.toCInt()

public val MAP_ANON: CInt = 0x0004.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val MAP_FIXED: CInt = 0x0010.toCInt()

public val MAP_CONTIG: CInt = 0x0020.toCInt()

public val MS_SYNC: CInt = 0x0001.toCInt()

public val MS_ASYNC: CInt = 0x0002.toCInt()

public val MS_INVALIDATE: CInt = 0x0004.toCInt()

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

// sys/ttycom.h
public val TIOCGWINSZ: CInt = 0x1740087468L.toCInt()

public val TIOCSWINSZ: CInt = -0x7ff78b99.toCInt()

// Note(vxworks): This is not defined in vxWorks, but we have to define it here
// to make the building pass for getrandom and std
public val RTLD_DEFAULT: MutPtr = MutPtr(0L)

public val SS_ALIGNSIZE: Usize = sizeOf<UInt>(typeLayoutT = PrimitiveLayouts.U32)

public val SS_PAD1SIZE: Usize = SS_ALIGNSIZE - sizeOf<CUchar>(typeLayoutT = PrimitiveLayouts.C_UCHAR) - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.C_UCHAR)

public val SS_PAD2SIZE: Usize = SS_MAXSIZE - sizeOf<CUchar>(typeLayoutT = PrimitiveLayouts.C_UCHAR) - sizeOf<SaFamilyT>(typeLayoutT = PrimitiveLayouts.C_UCHAR) - SS_PAD1SIZE - SS_ALIGNSIZE

public val PTHREAD_MUTEX_INITIALIZER: PthreadMutexT
    get() = PthreadMutexT(mutexSemId = MutPtr(0L), mutexValid = PTHREAD_VALID_OBJ, mutexInitted = PTHREAD_UNUSED_YET_OBJ, mutexCondRefCount = 0.toCInt(), mutexSavPriority = -1.toCInt(), mutexAttr = PTHREAD_MUTEXATTR_INITIALIZER, mutexSemName = MutableList(PTHREAD_SHARED_SEM_NAME_MAX.toIndex()) { 0.toCChar() })

public val PTHREAD_COND_INITIALIZER: PthreadCondT
    get() = PthreadCondT(condSemId = MutPtr(0L), condValid = PTHREAD_VALID_OBJ, condInitted = PTHREAD_UNUSED_YET_OBJ, condRefCount = 0.toCInt(), condMutex = MutPtr(0L), condAttr = PTHREAD_CONDATTR_INITIALIZER, condSemName = MutableList(PTHREAD_SHARED_SEM_NAME_MAX.toIndex()) { 0.toCChar() })

public val PTHREAD_RWLOCK_INITIALIZER: PthreadRwlockT
    get() = PthreadRwlockT(rwlockSemId = MutPtr(0L), rwlockReadersRefCount = 0u.toCUint(), rwlockValid = PTHREAD_VALID_OBJ, rwlockInitted = PTHREAD_UNUSED_YET_OBJ, rwlockAttr = PTHREAD_RWLOCKATTR_INITIALIZER, rwlockSemName = MutableList(PTHREAD_SHARED_SEM_NAME_MAX.toIndex()) { 0.toCChar() })
