package io.github.kotlinmania.libc.unix.linuxlike.linux.musl

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.ClockidT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.MAP_ANON
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.O_DIRECTORY
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.O_NONBLOCK
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.SIGSYS
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.toUsize

// include/sys/mman.h
//
// Huge page size encoding when MAP_HUGETLB is specified, and a huge page
// size other than the default is desired.  See hugetlbEncode.h.
// All known huge page size encodings are provided here.  It is the
// responsibility of the application to know which sizes are supported on
// the running system.  See mmap(2) man page for details.
//
public val MAP_HUGE_SHIFT: CInt = 26.toCInt()

public val MAP_HUGE_MASK: CInt = 0x3f.toCInt()

public val MAP_HUGE_64KB: CInt = 16.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_512KB: CInt = 19.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_1MB: CInt = 20.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_2MB: CInt = 21.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_8MB: CInt = 23.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_16MB: CInt = 24.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_32MB: CInt = 25.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_256MB: CInt = 28.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_512MB: CInt = 29.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_1GB: CInt = 30.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_2GB: CInt = 31.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MAP_HUGE_16GB: CInt = 34.toCInt() shl MAP_HUGE_SHIFT.toInt()

public val MS_RMT_MASK: CUlong = 0x02800051u.toCUlong()

// include/utmpx.h
public val EMPTY: CShort = 0.toCShort()

public val RUN_LVL: CShort = 1.toCShort()

public val BOOT_TIME: CShort = 2.toCShort()

public val NEW_TIME: CShort = 3.toCShort()

public val OLD_TIME: CShort = 4.toCShort()

public val INIT_PROCESS: CShort = 5.toCShort()

public val LOGIN_PROCESS: CShort = 6.toCShort()

public val USER_PROCESS: CShort = 7.toCShort()

public val DEAD_PROCESS: CShort = 8.toCShort()

public val ACCOUNTING: CShort = 9.toCShort()

public val SFD_CLOEXEC: CInt = 0x080000.toCInt()

public val NCCS: Usize = 32u.toUsize()

public val O_TRUNC: CInt = 512.toCInt()

public val O_NOATIME: CInt = 262144.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

public val O_TMPFILE: CInt = 4194304.toCInt() or O_DIRECTORY

public val EBFONT: CInt = 59.toCInt()

public val ENOSTR: CInt = 60.toCInt()

public val ENODATA: CInt = 61.toCInt()

public val ETIME: CInt = 62.toCInt()

public val ENOSR: CInt = 63.toCInt()

public val ENONET: CInt = 64.toCInt()

public val ENOPKG: CInt = 65.toCInt()

public val EREMOTE: CInt = 66.toCInt()

public val ENOLINK: CInt = 67.toCInt()

public val EADV: CInt = 68.toCInt()

public val ESRMNT: CInt = 69.toCInt()

public val ECOMM: CInt = 70.toCInt()

public val EPROTO: CInt = 71.toCInt()

public val EDOTDOT: CInt = 73.toCInt()

public val F_OFD_GETLK: CInt = 36.toCInt()

public val F_OFD_SETLK: CInt = 37.toCInt()

public val F_OFD_SETLKW: CInt = 38.toCInt()

public val F_RDLCK: CInt = 0.toCInt()

public val F_WRLCK: CInt = 1.toCInt()

public val F_UNLCK: CInt = 2.toCInt()

public val SA_NODEFER: CInt = 0x40000000.toCInt()

public val SA_RESETHAND: CInt = 0x80000000L.toCInt()

public val SA_RESTART: CInt = 0x10000000.toCInt()

public val SA_NOCLDSTOP: CInt = 0x00000001.toCInt()

public val EPOLL_CLOEXEC: CInt = 0x80000.toCInt()

public val EFD_CLOEXEC: CInt = 0x80000.toCInt()

public val BUFSIZ: CUint = 1024u.toCUint()

public val TMP_MAX: CUint = 10000u.toCUint()

public val FOPEN_MAX: CUint = 1000u.toCUint()

public val FILENAME_MAX: CUint = 4096u.toCUint()

public val O_PATH: CInt = 2097152.toCInt()

public val O_EXEC: CInt = 2097152.toCInt()

public val O_SEARCH: CInt = 2097152.toCInt()

public val O_ACCMODE: CInt = 2097155.toCInt()

public val O_NDELAY: CInt = O_NONBLOCK

public val NI_MAXHOST: SocklenT = 255u

public val PTHREAD_STACK_MIN: SizeT = 2048u.toUsize()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val SOCK_SEQPACKET: CInt = 5.toCInt()

public val SOCK_DCCP: CInt = 6.toCInt()

public val SOCK_NONBLOCK: CInt = O_NONBLOCK

public val SOCK_PACKET: CInt = 10.toCInt()

public val SOMAXCONN: CInt = 128.toCInt()

public val SIGUNUSED: CInt = SIGSYS

public val SIZEOF_PTHREAD_CONDATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_MUTEXATTR_T: Usize = 4u.toUsize()

public val SIZEOF_PTHREAD_RWLOCKATTR_T: Usize = 8u.toUsize()

public val SIZEOF_PTHREAD_BARRIERATTR_T: Usize = 4u.toUsize()

// Value was changed in 1.2.4
public val CPU_SETSIZE: CInt =
    (
        if (false) {
            1024.toCInt()
        } else {
            128.toCInt()
        }
    ).toCInt()

public val PTRACE_TRACEME: CInt = 0.toCInt()

public val PTRACE_PEEKTEXT: CInt = 1.toCInt()

public val PTRACE_PEEKDATA: CInt = 2.toCInt()

public val PTRACE_PEEKUSER: CInt = 3.toCInt()

public val PTRACE_POKETEXT: CInt = 4.toCInt()

public val PTRACE_POKEDATA: CInt = 5.toCInt()

public val PTRACE_POKEUSER: CInt = 6.toCInt()

public val PTRACE_CONT: CInt = 7.toCInt()

public val PTRACE_KILL: CInt = 8.toCInt()

public val PTRACE_SINGLESTEP: CInt = 9.toCInt()

public val PTRACE_GETREGS: CInt = 12.toCInt()

public val PTRACE_SETREGS: CInt = 13.toCInt()

public val PTRACE_GETFPREGS: CInt = 14.toCInt()

public val PTRACE_SETFPREGS: CInt = 15.toCInt()

public val PTRACE_ATTACH: CInt = 16.toCInt()

public val PTRACE_DETACH: CInt = 17.toCInt()

public val PTRACE_GETFPXREGS: CInt = 18.toCInt()

public val PTRACE_SETFPXREGS: CInt = 19.toCInt()

public val PTRACE_SYSCALL: CInt = 24.toCInt()

public val PTRACE_SETOPTIONS: CInt = 0x4200.toCInt()

public val PTRACE_GETEVENTMSG: CInt = 0x4201.toCInt()

public val PTRACE_GETSIGINFO: CInt = 0x4202.toCInt()

public val PTRACE_SETSIGINFO: CInt = 0x4203.toCInt()

public val PTRACE_GETREGSET: CInt = 0x4204.toCInt()

public val PTRACE_SETREGSET: CInt = 0x4205.toCInt()

public val PTRACE_SEIZE: CInt = 0x4206.toCInt()

public val PTRACE_INTERRUPT: CInt = 0x4207.toCInt()

public val PTRACE_LISTEN: CInt = 0x4208.toCInt()

public val PTRACE_PEEKSIGINFO: CInt = 0x4209.toCInt()

public val PTRACE_GETSIGMASK: CUint = 0x420au.toCUint()

public val PTRACE_SETSIGMASK: CUint = 0x420bu.toCUint()

public val AF_IB: CInt = 27.toCInt()

public val AF_MPLS: CInt = 28.toCInt()

public val AF_NFC: CInt = 39.toCInt()

public val AF_VSOCK: CInt = 40.toCInt()

public val AF_XDP: CInt = 44.toCInt()

public val PF_IB: CInt = AF_IB

public val PF_MPLS: CInt = AF_MPLS

public val PF_NFC: CInt = AF_NFC

public val PF_VSOCK: CInt = AF_VSOCK

public val PF_XDP: CInt = AF_XDP

public val EFD_NONBLOCK: CInt = O_NONBLOCK

public val SFD_NONBLOCK: CInt = O_NONBLOCK

public val TCSANOW: CInt = 0.toCInt()

public val TCSADRAIN: CInt = 1.toCInt()

public val TCSAFLUSH: CInt = 2.toCInt()

public val RTLD_GLOBAL: CInt = 0x100.toCInt()

public val RTLD_NOLOAD: CInt = 0x4.toCInt()

public val CLOCK_SGI_CYCLE: ClockidT = 10.toCInt()

public val B0: SpeedT = 0u.toCUint()

public val B50: SpeedT = 1u.toCUint()

public val B75: SpeedT = 2u.toCUint()

public val B110: SpeedT = 3u.toCUint()

public val B134: SpeedT = 4u.toCUint()

public val B150: SpeedT = 5u.toCUint()

public val B200: SpeedT = 6u.toCUint()

public val B300: SpeedT = 7u.toCUint()

public val B600: SpeedT = 8u.toCUint()

public val B1200: SpeedT = 9u.toCUint()

public val B1800: SpeedT = 10u.toCUint()

public val B2400: SpeedT = 11u.toCUint()

public val B4800: SpeedT = 12u.toCUint()

public val B9600: SpeedT = 13u.toCUint()

public val B19200: SpeedT = 14u.toCUint()

public val B38400: SpeedT = 15u.toCUint()

public val EXTA: SpeedT = B19200

public val EXTB: SpeedT = B38400

public val REG_OK: CInt = 0.toCInt()

public val PRIO_PROCESS: CInt = 0.toCInt()

public val PRIO_PGRP: CInt = 1.toCInt()

public val PRIO_USER: CInt = 2.toCInt()

public val ADJ_OFFSET: CUint = 0x0001u.toCUint()

public val ADJ_FREQUENCY: CUint = 0x0002u.toCUint()

public val ADJ_MAXERROR: CUint = 0x0004u.toCUint()

public val ADJ_ESTERROR: CUint = 0x0008u.toCUint()

public val ADJ_STATUS: CUint = 0x0010u.toCUint()

public val ADJ_TIMECONST: CUint = 0x0020u.toCUint()

public val ADJ_TAI: CUint = 0x0080u.toCUint()

public val ADJ_SETOFFSET: CUint = 0x0100u.toCUint()

public val ADJ_MICRO: CUint = 0x1000u.toCUint()

public val ADJ_NANO: CUint = 0x2000u.toCUint()

public val ADJ_TICK: CUint = 0x4000u.toCUint()

public val ADJ_OFFSET_SINGLESHOT: CUint = 0x8001u.toCUint()

public val ADJ_OFFSET_SS_READ: CUint = 0xa001u.toCUint()

public val MOD_OFFSET: CUint = ADJ_OFFSET

public val MOD_FREQUENCY: CUint = ADJ_FREQUENCY

public val MOD_MAXERROR: CUint = ADJ_MAXERROR

public val MOD_ESTERROR: CUint = ADJ_ESTERROR

public val MOD_STATUS: CUint = ADJ_STATUS

public val MOD_TIMECONST: CUint = ADJ_TIMECONST

public val MOD_CLKB: CUint = ADJ_TICK

public val MOD_CLKA: CUint = ADJ_OFFSET_SINGLESHOT

public val MOD_TAI: CUint = ADJ_TAI

public val MOD_MICRO: CUint = ADJ_MICRO

public val MOD_NANO: CUint = ADJ_NANO

public val STA_PLL: CInt = 0x0001.toCInt()

public val STA_PPSFREQ: CInt = 0x0002.toCInt()

public val STA_PPSTIME: CInt = 0x0004.toCInt()

public val STA_FLL: CInt = 0x0008.toCInt()

public val STA_INS: CInt = 0x0010.toCInt()

public val STA_DEL: CInt = 0x0020.toCInt()

public val STA_UNSYNC: CInt = 0x0040.toCInt()

public val STA_FREQHOLD: CInt = 0x0080.toCInt()

public val STA_PPSSIGNAL: CInt = 0x0100.toCInt()

public val STA_PPSJITTER: CInt = 0x0200.toCInt()

public val STA_PPSWANDER: CInt = 0x0400.toCInt()

public val STA_PPSERROR: CInt = 0x0800.toCInt()

public val STA_CLOCKERR: CInt = 0x1000.toCInt()

public val STA_NANO: CInt = 0x2000.toCInt()

public val STA_MODE: CInt = 0x4000.toCInt()

public val STA_CLK: CInt = 0x8000.toCInt()

public val STA_RONLY: CInt = STA_PPSSIGNAL or STA_PPSJITTER or STA_PPSWANDER or STA_PPSERROR or STA_CLOCKERR or STA_NANO or STA_MODE or STA_CLK

public val TIME_OK: CInt = 0.toCInt()

public val TIME_INS: CInt = 1.toCInt()

public val TIME_DEL: CInt = 2.toCInt()

public val TIME_OOP: CInt = 3.toCInt()

public val TIME_WAIT: CInt = 4.toCInt()

public val TIME_ERROR: CInt = 5.toCInt()

public val TIME_BAD: CInt = TIME_ERROR

public val MAXTC: CLong = 6.toCLong()

public val CS_V6_ENV: CInt = 1148.toCInt()

public val CS_V7_ENV: CInt = 1149.toCInt()

public val CLONE_NEWTIME: CInt = 0x80.toCInt()

public val UT_HOSTSIZE: Usize = 256u.toUsize()

public val UT_LINESIZE: Usize = 32u.toUsize()

public val UT_NAMESIZE: Usize = 32u.toUsize()

public val POSIX_FADV_DONTNEED: CInt = 4.toCInt()

public val POSIX_FADV_NOREUSE: CInt = 5.toCInt()
