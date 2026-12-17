package io.github.kotlinmania.libc.wasi

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.mem.addrOf
import io.github.kotlinmania.rustlang.core.toUsize

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val STDIN_FILENO: CInt = 0.toCInt()

public val STDOUT_FILENO: CInt = 1.toCInt()

public val STDERR_FILENO: CInt = 2.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val IOFBF: CInt = 0.toCInt()

public val IONBF: CInt = 2.toCInt()

public val IOLBF: CInt = 1.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

public val FD_CLOEXEC: CInt = 1.toCInt()

public val FD_SETSIZE: SizeT = 1024u.toUsize()

public val O_APPEND: CInt = 0x0001.toCInt()

public val O_DSYNC: CInt = 0x0002.toCInt()

public val O_NONBLOCK: CInt = 0x0004.toCInt()

public val O_RSYNC: CInt = 0x0008.toCInt()

public val O_SYNC: CInt = 0x0010.toCInt()

public val O_CREAT: CInt = 0x0001.toCInt() shl 12

public val O_DIRECTORY: CInt = 0x0002.toCInt() shl 12

public val O_EXCL: CInt = 0x0004.toCInt() shl 12

public val O_TRUNC: CInt = 0x0008.toCInt() shl 12

public val O_NOFOLLOW: CInt = 0x01000000.toCInt()

public val O_EXEC: CInt = 0x02000000.toCInt()

public val O_RDONLY: CInt = 0x04000000.toCInt()

public val O_SEARCH: CInt = 0x08000000.toCInt()

public val O_WRONLY: CInt = 0x10000000.toCInt()

public val O_CLOEXEC: CInt = 0x0.toCInt()

public val O_RDWR: CInt = O_WRONLY or O_RDONLY

public val O_ACCMODE: CInt = O_EXEC or O_RDWR or O_SEARCH

public val O_NOCTTY: CInt = 0x0.toCInt()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()

public val POSIX_FADV_NORMAL: CInt = 0.toCInt()

public val POSIX_FADV_RANDOM: CInt = 2.toCInt()

public val POSIX_FADV_SEQUENTIAL: CInt = 1.toCInt()

public val POSIX_FADV_WILLNEED: CInt = 3.toCInt()

public val AT_FDCWD: CInt = -2.toCInt()

public val AT_EACCESS: CInt = 0x0.toCInt()

public val AT_SYMLINK_NOFOLLOW: CInt = 0x1.toCInt()

public val AT_SYMLINK_FOLLOW: CInt = 0x2.toCInt()

public val AT_REMOVEDIR: CInt = 0x4.toCInt()

public val UTIME_OMIT: CLong = 0xfffffffeL.toCLong()

public val UTIME_NOW: CLong = 0xffffffffL.toCLong()

public val S_IFIFO: ModeT = 4096u

public val S_IFCHR: ModeT = 8192u

public val S_IFBLK: ModeT = 24576u

public val S_IFDIR: ModeT = 16384u

public val S_IFREG: ModeT = 32768u

public val S_IFLNK: ModeT = 40960u

public val S_IFSOCK: ModeT = 49152u

public val S_IFMT: ModeT = 61440u

public val S_IRWXO: ModeT = 7u

public val S_IXOTH: ModeT = 1u

public val S_IWOTH: ModeT = 2u

public val S_IROTH: ModeT = 4u

public val S_IRWXG: ModeT = 56u

public val S_IXGRP: ModeT = 8u

public val S_IWGRP: ModeT = 16u

public val S_IRGRP: ModeT = 32u

public val S_IRWXU: ModeT = 448u

public val S_IXUSR: ModeT = 64u

public val S_IWUSR: ModeT = 128u

public val S_IRUSR: ModeT = 256u

public val S_ISVTX: ModeT = 512u

public val S_ISGID: ModeT = 1024u

public val S_ISUID: ModeT = 2048u

public val DT_UNKNOWN: UByte = 0u.toUByte()

public val DT_BLK: UByte = 1u.toUByte()

public val DT_CHR: UByte = 2u.toUByte()

public val DT_DIR: UByte = 3u.toUByte()

public val DT_REG: UByte = 4u.toUByte()

public val DT_FIFO: UByte = 6u.toUByte()

public val DT_LNK: UByte = 7u.toUByte()

public val DT_SOCK: UByte = 20u.toUByte()

public val FIONREAD: CInt = 1.toCInt()

public val FIONBIO: CInt = 2.toCInt()

public val F_OK: CInt = 0.toCInt()

public val R_OK: CInt = 4.toCInt()

public val W_OK: CInt = 2.toCInt()

public val X_OK: CInt = 1.toCInt()

public val POLLIN: CShort = 0x1.toCShort()

public val POLLOUT: CShort = 0x2.toCShort()

public val POLLERR: CShort = 0x1000.toCShort()

public val POLLHUP: CShort = 0x2000.toCShort()

public val POLLNVAL: CShort = 0x4000.toCShort()

public val POLLRDNORM: CShort = 0x1.toCShort()

public val POLLWRNORM: CShort = 0x2.toCShort()

public val E2BIG: CInt = 1.toCInt()

public val EACCES: CInt = 2.toCInt()

public val EADDRINUSE: CInt = 3.toCInt()

public val EADDRNOTAVAIL: CInt = 4.toCInt()

public val EAFNOSUPPORT: CInt = 5.toCInt()

public val EAGAIN: CInt = 6.toCInt()

public val EALREADY: CInt = 7.toCInt()

public val EBADF: CInt = 8.toCInt()

public val EBADMSG: CInt = 9.toCInt()

public val EBUSY: CInt = 10.toCInt()

public val ECANCELED: CInt = 11.toCInt()

public val ECHILD: CInt = 12.toCInt()

public val ECONNABORTED: CInt = 13.toCInt()

public val ECONNREFUSED: CInt = 14.toCInt()

public val ECONNRESET: CInt = 15.toCInt()

public val EDEADLK: CInt = 16.toCInt()

public val EDESTADDRREQ: CInt = 17.toCInt()

public val EDOM: CInt = 18.toCInt()

public val EDQUOT: CInt = 19.toCInt()

public val EEXIST: CInt = 20.toCInt()

public val EFAULT: CInt = 21.toCInt()

public val EFBIG: CInt = 22.toCInt()

public val EHOSTUNREACH: CInt = 23.toCInt()

public val EIDRM: CInt = 24.toCInt()

public val EILSEQ: CInt = 25.toCInt()

public val EINPROGRESS: CInt = 26.toCInt()

public val EINTR: CInt = 27.toCInt()

public val EINVAL: CInt = 28.toCInt()

public val EIO: CInt = 29.toCInt()

public val EISCONN: CInt = 30.toCInt()

public val EISDIR: CInt = 31.toCInt()

public val ELOOP: CInt = 32.toCInt()

public val EMFILE: CInt = 33.toCInt()

public val EMLINK: CInt = 34.toCInt()

public val EMSGSIZE: CInt = 35.toCInt()

public val EMULTIHOP: CInt = 36.toCInt()

public val ENAMETOOLONG: CInt = 37.toCInt()

public val ENETDOWN: CInt = 38.toCInt()

public val ENETRESET: CInt = 39.toCInt()

public val ENETUNREACH: CInt = 40.toCInt()

public val ENFILE: CInt = 41.toCInt()

public val ENOBUFS: CInt = 42.toCInt()

public val ENODEV: CInt = 43.toCInt()

public val ENOENT: CInt = 44.toCInt()

public val ENOEXEC: CInt = 45.toCInt()

public val ENOLCK: CInt = 46.toCInt()

public val ENOLINK: CInt = 47.toCInt()

public val ENOMEM: CInt = 48.toCInt()

public val ENOMSG: CInt = 49.toCInt()

public val ENOPROTOOPT: CInt = 50.toCInt()

public val ENOSPC: CInt = 51.toCInt()

public val ENOSYS: CInt = 52.toCInt()

public val ENOTCONN: CInt = 53.toCInt()

public val ENOTDIR: CInt = 54.toCInt()

public val ENOTEMPTY: CInt = 55.toCInt()

public val ENOTRECOVERABLE: CInt = 56.toCInt()

public val ENOTSOCK: CInt = 57.toCInt()

public val ENOTSUP: CInt = 58.toCInt()

public val ENOTTY: CInt = 59.toCInt()

public val ENXIO: CInt = 60.toCInt()

public val EOVERFLOW: CInt = 61.toCInt()

public val EOWNERDEAD: CInt = 62.toCInt()

public val EPERM: CInt = 63.toCInt()

public val EPIPE: CInt = 64.toCInt()

public val EPROTO: CInt = 65.toCInt()

public val EPROTONOSUPPORT: CInt = 66.toCInt()

public val EPROTOTYPE: CInt = 67.toCInt()

public val ERANGE: CInt = 68.toCInt()

public val EROFS: CInt = 69.toCInt()

public val ESPIPE: CInt = 70.toCInt()

public val ESRCH: CInt = 71.toCInt()

public val ESTALE: CInt = 72.toCInt()

public val ETIMEDOUT: CInt = 73.toCInt()

public val ETXTBSY: CInt = 74.toCInt()

public val EXDEV: CInt = 75.toCInt()

public val ENOTCAPABLE: CInt = 76.toCInt()

public val EOPNOTSUPP: CInt = ENOTSUP

public val EWOULDBLOCK: CInt = EAGAIN

public val SC_PAGESIZE: CInt = 30.toCInt()

public val SC_PAGE_SIZE: CInt = SC_PAGESIZE

public val SC_IOV_MAX: CInt = 60.toCInt()

public val SC_SYMLOOP_MAX: CInt = 173.toCInt()

public val ABDAY_1: NlItem = 0x20000.toCInt()

public val ABDAY_2: NlItem = 0x20001.toCInt()

public val ABDAY_3: NlItem = 0x20002.toCInt()

public val ABDAY_4: NlItem = 0x20003.toCInt()

public val ABDAY_5: NlItem = 0x20004.toCInt()

public val ABDAY_6: NlItem = 0x20005.toCInt()

public val ABDAY_7: NlItem = 0x20006.toCInt()

public val DAY_1: NlItem = 0x20007.toCInt()

public val DAY_2: NlItem = 0x20008.toCInt()

public val DAY_3: NlItem = 0x20009.toCInt()

public val DAY_4: NlItem = 0x2000A.toCInt()

public val DAY_5: NlItem = 0x2000B.toCInt()

public val DAY_6: NlItem = 0x2000C.toCInt()

public val DAY_7: NlItem = 0x2000D.toCInt()

public val ABMON_1: NlItem = 0x2000E.toCInt()

public val ABMON_2: NlItem = 0x2000F.toCInt()

public val ABMON_3: NlItem = 0x20010.toCInt()

public val ABMON_4: NlItem = 0x20011.toCInt()

public val ABMON_5: NlItem = 0x20012.toCInt()

public val ABMON_6: NlItem = 0x20013.toCInt()

public val ABMON_7: NlItem = 0x20014.toCInt()

public val ABMON_8: NlItem = 0x20015.toCInt()

public val ABMON_9: NlItem = 0x20016.toCInt()

public val ABMON_10: NlItem = 0x20017.toCInt()

public val ABMON_11: NlItem = 0x20018.toCInt()

public val ABMON_12: NlItem = 0x20019.toCInt()

public val MON_1: NlItem = 0x2001A.toCInt()

public val MON_2: NlItem = 0x2001B.toCInt()

public val MON_3: NlItem = 0x2001C.toCInt()

public val MON_4: NlItem = 0x2001D.toCInt()

public val MON_5: NlItem = 0x2001E.toCInt()

public val MON_6: NlItem = 0x2001F.toCInt()

public val MON_7: NlItem = 0x20020.toCInt()

public val MON_8: NlItem = 0x20021.toCInt()

public val MON_9: NlItem = 0x20022.toCInt()

public val MON_10: NlItem = 0x20023.toCInt()

public val MON_11: NlItem = 0x20024.toCInt()

public val MON_12: NlItem = 0x20025.toCInt()

public val AM_STR: NlItem = 0x20026.toCInt()

public val PM_STR: NlItem = 0x20027.toCInt()

public val D_T_FMT: NlItem = 0x20028.toCInt()

public val D_FMT: NlItem = 0x20029.toCInt()

public val T_FMT: NlItem = 0x2002A.toCInt()

public val T_FMT_AMPM: NlItem = 0x2002B.toCInt()

public val ERA: NlItem = 0x2002C.toCInt()

public val ERA_D_FMT: NlItem = 0x2002E.toCInt()

public val ALT_DIGITS: NlItem = 0x2002F.toCInt()

public val ERA_D_T_FMT: NlItem = 0x20030.toCInt()

public val ERA_T_FMT: NlItem = 0x20031.toCInt()

public val CODESET: NlItem = 14.toCInt()

public val CRNCYSTR: NlItem = 0x4000F.toCInt()

public val RADIXCHAR: NlItem = 0x10000.toCInt()

public val THOUSEP: NlItem = 0x10001.toCInt()

public val YESEXPR: NlItem = 0x50000.toCInt()

public val NOEXPR: NlItem = 0x50001.toCInt()

public val YESSTR: NlItem = 0x50002.toCInt()

public val NOSTR: NlItem = 0x50003.toCInt()

public val PTHREAD_STACK_MIN: Usize = 2048u.toUsize()

public val TIMER_ABSTIME: CInt = 1.toCInt()

// Note(msrv): `addrOf(EXTERN_STATIC)` is now safe; remove `unchecked` when MSRV >= 1.82
public val CLOCK_MONOTONIC: ClockidT = ClockidT(addrOf(CLOCK_MONOTONIC1))

public val CLOCK_REALTIME: ClockidT = ClockidT(addrOf(CLOCK_REALTIME1))
