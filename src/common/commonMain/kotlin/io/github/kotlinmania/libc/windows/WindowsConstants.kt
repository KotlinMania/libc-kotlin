package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.toUsize

public val INT_MIN: CInt = -2147483648L.toCInt()

public val INT_MAX: CInt = 2147483647.toCInt()

public val EXIT_FAILURE: CInt = 1.toCInt()

public val EXIT_SUCCESS: CInt = 0.toCInt()

public val RAND_MAX: CInt = 32767.toCInt()

public val EOF: CInt = -1.toCInt()

public val SEEK_SET: CInt = 0.toCInt()

public val SEEK_CUR: CInt = 1.toCInt()

public val SEEK_END: CInt = 2.toCInt()

public val IOFBF: CInt = 0.toCInt()

public val IONBF: CInt = 4.toCInt()

public val IOLBF: CInt = 64.toCInt()

public val BUFSIZ: CUint = 512u.toCUint()

public val FOPEN_MAX: CUint = 20u.toCUint()

public val FILENAME_MAX: CUint = 260u.toCUint()

// fcntl.h
public val O_RDONLY: CInt = 0x0000.toCInt()

public val O_WRONLY: CInt = 0x0001.toCInt()

public val O_RDWR: CInt = 0x0002.toCInt()

public val O_APPEND: CInt = 0x0008.toCInt()

public val O_CREAT: CInt = 0x0100.toCInt()

public val O_TRUNC: CInt = 0x0200.toCInt()

public val O_EXCL: CInt = 0x0400.toCInt()

public val O_TEXT: CInt = 0x4000.toCInt()

public val O_BINARY: CInt = 0x8000.toCInt()

public val O_WTEXT: CInt = 0x10000.toCInt()

public val O_U16TEXT: CInt = 0x20000.toCInt()

public val O_U8TEXT: CInt = 0x40000.toCInt()

public val O_RAW: CInt = O_BINARY

public val O_NOINHERIT: CInt = 0x0080.toCInt()

public val O_TEMPORARY: CInt = 0x0040.toCInt()

public val O_SHORT_LIVED: CInt = 0x1000.toCInt()

public val O_OBTAIN_DIR: CInt = 0x2000.toCInt()

public val O_SEQUENTIAL: CInt = 0x0020.toCInt()

public val O_RANDOM: CInt = 0x0010.toCInt()

public val S_IFCHR: CInt = 8192.toCInt()

public val S_IFDIR: CInt = 16384.toCInt()

public val S_IFREG: CInt = 32768.toCInt()

public val S_IFMT: CInt = 61440.toCInt()

public val S_IEXEC: CInt = 64.toCInt()

public val S_IWRITE: CInt = 128.toCInt()

public val S_IREAD: CInt = 256.toCInt()

public val LC_ALL: CInt = 0.toCInt()

public val LC_COLLATE: CInt = 1.toCInt()

public val LC_CTYPE: CInt = 2.toCInt()

public val LC_MONETARY: CInt = 3.toCInt()

public val LC_NUMERIC: CInt = 4.toCInt()

public val LC_TIME: CInt = 5.toCInt()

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

public val EAGAIN: CInt = 11.toCInt()

public val ENOMEM: CInt = 12.toCInt()

public val EACCES: CInt = 13.toCInt()

public val EFAULT: CInt = 14.toCInt()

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

public val EFBIG: CInt = 27.toCInt()

public val ENOSPC: CInt = 28.toCInt()

public val ESPIPE: CInt = 29.toCInt()

public val EROFS: CInt = 30.toCInt()

public val EMLINK: CInt = 31.toCInt()

public val EPIPE: CInt = 32.toCInt()

public val EDOM: CInt = 33.toCInt()

public val ERANGE: CInt = 34.toCInt()

public val EDEADLK: CInt = 36.toCInt()

public val EDEADLOCK: CInt = 36.toCInt()

public val ENAMETOOLONG: CInt = 38.toCInt()

public val ENOLCK: CInt = 39.toCInt()

public val ENOSYS: CInt = 40.toCInt()

public val ENOTEMPTY: CInt = 41.toCInt()

public val EILSEQ: CInt = 42.toCInt()

public val STRUNCATE: CInt = 80.toCInt()

// POSIX Supplement (from errno.h)
public val EADDRINUSE: CInt = 100.toCInt()

public val EADDRNOTAVAIL: CInt = 101.toCInt()

public val EAFNOSUPPORT: CInt = 102.toCInt()

public val EALREADY: CInt = 103.toCInt()

public val EBADMSG: CInt = 104.toCInt()

public val ECANCELED: CInt = 105.toCInt()

public val ECONNABORTED: CInt = 106.toCInt()

public val ECONNREFUSED: CInt = 107.toCInt()

public val ECONNRESET: CInt = 108.toCInt()

public val EDESTADDRREQ: CInt = 109.toCInt()

public val EHOSTUNREACH: CInt = 110.toCInt()

public val EIDRM: CInt = 111.toCInt()

public val EINPROGRESS: CInt = 112.toCInt()

public val EISCONN: CInt = 113.toCInt()

public val ELOOP: CInt = 114.toCInt()

public val EMSGSIZE: CInt = 115.toCInt()

public val ENETDOWN: CInt = 116.toCInt()

public val ENETRESET: CInt = 117.toCInt()

public val ENETUNREACH: CInt = 118.toCInt()

public val ENOBUFS: CInt = 119.toCInt()

public val ENODATA: CInt = 120.toCInt()

public val ENOLINK: CInt = 121.toCInt()

public val ENOMSG: CInt = 122.toCInt()

public val ENOPROTOOPT: CInt = 123.toCInt()

public val ENOSR: CInt = 124.toCInt()

public val ENOSTR: CInt = 125.toCInt()

public val ENOTCONN: CInt = 126.toCInt()

public val ENOTRECOVERABLE: CInt = 127.toCInt()

public val ENOTSOCK: CInt = 128.toCInt()

public val ENOTSUP: CInt = 129.toCInt()

public val EOPNOTSUPP: CInt = 130.toCInt()

public val EOVERFLOW: CInt = 132.toCInt()

public val EOWNERDEAD: CInt = 133.toCInt()

public val EPROTO: CInt = 134.toCInt()

public val EPROTONOSUPPORT: CInt = 135.toCInt()

public val EPROTOTYPE: CInt = 136.toCInt()

public val ETIME: CInt = 137.toCInt()

public val ETIMEDOUT: CInt = 138.toCInt()

public val ETXTBSY: CInt = 139.toCInt()

public val EWOULDBLOCK: CInt = 140.toCInt()

// signal codes
public val SIGINT: CInt = 2.toCInt()

public val SIGILL: CInt = 4.toCInt()

public val SIGFPE: CInt = 8.toCInt()

public val SIGSEGV: CInt = 11.toCInt()

public val SIGTERM: CInt = 15.toCInt()

public val SIGABRT: CInt = 22.toCInt()

public val NSIG: CInt = 23.toCInt()

public val SIG_ERR: CInt = -1.toCInt()

public val SIG_DFL: SighandlerT = 0u.toUsize()

public val SIG_IGN: SighandlerT = 1u.toUsize()

public val SIG_GET: SighandlerT = 2u.toUsize()

public val SIG_SGE: SighandlerT = 3u.toUsize()

public val SIG_ACK: SighandlerT = 4u.toUsize()

public val L_TMPNAM: CUint = 260u.toCUint()

public val TMP_MAX: CUint = 0x7fffffffu.toCUint()
