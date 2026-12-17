// port-lint: source unix/linux_like/linux/gnu/b64/x86_64/x32.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.x32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadMutexT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.FsfilcntT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.toUsize

public open class Statvfs(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFavail: FsfilcntT,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fSpare: MutableList<CInt>,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fSpare.toMutableList())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_spare: $fSpare }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fSpare", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 32u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 44u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 20u.toUsize()

public val PTHREAD_RECURSIVE_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                1.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val PTHREAD_ERRORCHECK_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                2.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

public val PTHREAD_ADAPTIVE_MUTEX_INITIALIZER_NP: PthreadMutexT =
    PthreadMutexT(
        size =
            mutableListOf(
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                3.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
                0.toCChar(),
            ),
    )

// Syscall table
public val X32_SYSCALL_BIT: CLong = 0x40000000.toCLong()

public val SYS_READ: CLong = X32_SYSCALL_BIT + 0.toCLong()

public val SYS_WRITE: CLong = X32_SYSCALL_BIT + 1.toCLong()

public val SYS_OPEN: CLong = X32_SYSCALL_BIT + 2.toCLong()

public val SYS_CLOSE: CLong = X32_SYSCALL_BIT + 3.toCLong()

public val SYS_STAT: CLong = X32_SYSCALL_BIT + 4.toCLong()

public val SYS_FSTAT: CLong = X32_SYSCALL_BIT + 5.toCLong()

public val SYS_LSTAT: CLong = X32_SYSCALL_BIT + 6.toCLong()

public val SYS_POLL: CLong = X32_SYSCALL_BIT + 7.toCLong()

public val SYS_LSEEK: CLong = X32_SYSCALL_BIT + 8.toCLong()

public val SYS_MMAP: CLong = X32_SYSCALL_BIT + 9.toCLong()

public val SYS_MPROTECT: CLong = X32_SYSCALL_BIT + 10.toCLong()

public val SYS_MUNMAP: CLong = X32_SYSCALL_BIT + 11.toCLong()

public val SYS_BRK: CLong = X32_SYSCALL_BIT + 12.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = X32_SYSCALL_BIT + 14.toCLong()

public val SYS_PREAD64: CLong = X32_SYSCALL_BIT + 17.toCLong()

public val SYS_PWRITE64: CLong = X32_SYSCALL_BIT + 18.toCLong()

public val SYS_ACCESS: CLong = X32_SYSCALL_BIT + 21.toCLong()

public val SYS_PIPE: CLong = X32_SYSCALL_BIT + 22.toCLong()

public val SYS_SELECT: CLong = X32_SYSCALL_BIT + 23.toCLong()

public val SYS_SCHED_YIELD: CLong = X32_SYSCALL_BIT + 24.toCLong()

public val SYS_MREMAP: CLong = X32_SYSCALL_BIT + 25.toCLong()

public val SYS_MSYNC: CLong = X32_SYSCALL_BIT + 26.toCLong()

public val SYS_MINCORE: CLong = X32_SYSCALL_BIT + 27.toCLong()

public val SYS_MADVISE: CLong = X32_SYSCALL_BIT + 28.toCLong()

public val SYS_SHMGET: CLong = X32_SYSCALL_BIT + 29.toCLong()

public val SYS_SHMAT: CLong = X32_SYSCALL_BIT + 30.toCLong()

public val SYS_SHMCTL: CLong = X32_SYSCALL_BIT + 31.toCLong()

public val SYS_DUP: CLong = X32_SYSCALL_BIT + 32.toCLong()

public val SYS_DUP2: CLong = X32_SYSCALL_BIT + 33.toCLong()

public val SYS_PAUSE: CLong = X32_SYSCALL_BIT + 34.toCLong()

public val SYS_NANOSLEEP: CLong = X32_SYSCALL_BIT + 35.toCLong()

public val SYS_GETITIMER: CLong = X32_SYSCALL_BIT + 36.toCLong()

public val SYS_ALARM: CLong = X32_SYSCALL_BIT + 37.toCLong()

public val SYS_SETITIMER: CLong = X32_SYSCALL_BIT + 38.toCLong()

public val SYS_GETPID: CLong = X32_SYSCALL_BIT + 39.toCLong()

public val SYS_SENDFILE: CLong = X32_SYSCALL_BIT + 40.toCLong()

public val SYS_SOCKET: CLong = X32_SYSCALL_BIT + 41.toCLong()

public val SYS_CONNECT: CLong = X32_SYSCALL_BIT + 42.toCLong()

public val SYS_ACCEPT: CLong = X32_SYSCALL_BIT + 43.toCLong()

public val SYS_SENDTO: CLong = X32_SYSCALL_BIT + 44.toCLong()

public val SYS_SHUTDOWN: CLong = X32_SYSCALL_BIT + 48.toCLong()

public val SYS_BIND: CLong = X32_SYSCALL_BIT + 49.toCLong()

public val SYS_LISTEN: CLong = X32_SYSCALL_BIT + 50.toCLong()

public val SYS_GETSOCKNAME: CLong = X32_SYSCALL_BIT + 51.toCLong()

public val SYS_GETPEERNAME: CLong = X32_SYSCALL_BIT + 52.toCLong()

public val SYS_SOCKETPAIR: CLong = X32_SYSCALL_BIT + 53.toCLong()

public val SYS_CLONE: CLong = X32_SYSCALL_BIT + 56.toCLong()

public val SYS_FORK: CLong = X32_SYSCALL_BIT + 57.toCLong()

public val SYS_VFORK: CLong = X32_SYSCALL_BIT + 58.toCLong()

public val SYS_EXIT: CLong = X32_SYSCALL_BIT + 60.toCLong()

public val SYS_WAIT4: CLong = X32_SYSCALL_BIT + 61.toCLong()

public val SYS_KILL: CLong = X32_SYSCALL_BIT + 62.toCLong()

public val SYS_UNAME: CLong = X32_SYSCALL_BIT + 63.toCLong()

public val SYS_SEMGET: CLong = X32_SYSCALL_BIT + 64.toCLong()

public val SYS_SEMOP: CLong = X32_SYSCALL_BIT + 65.toCLong()

public val SYS_SEMCTL: CLong = X32_SYSCALL_BIT + 66.toCLong()

public val SYS_SHMDT: CLong = X32_SYSCALL_BIT + 67.toCLong()

public val SYS_MSGGET: CLong = X32_SYSCALL_BIT + 68.toCLong()

public val SYS_MSGSND: CLong = X32_SYSCALL_BIT + 69.toCLong()

public val SYS_MSGRCV: CLong = X32_SYSCALL_BIT + 70.toCLong()

public val SYS_MSGCTL: CLong = X32_SYSCALL_BIT + 71.toCLong()

public val SYS_FCNTL: CLong = X32_SYSCALL_BIT + 72.toCLong()

public val SYS_FLOCK: CLong = X32_SYSCALL_BIT + 73.toCLong()

public val SYS_FSYNC: CLong = X32_SYSCALL_BIT + 74.toCLong()

public val SYS_FDATASYNC: CLong = X32_SYSCALL_BIT + 75.toCLong()

public val SYS_TRUNCATE: CLong = X32_SYSCALL_BIT + 76.toCLong()

public val SYS_FTRUNCATE: CLong = X32_SYSCALL_BIT + 77.toCLong()

public val SYS_GETDENTS: CLong = X32_SYSCALL_BIT + 78.toCLong()

public val SYS_GETCWD: CLong = X32_SYSCALL_BIT + 79.toCLong()

public val SYS_CHDIR: CLong = X32_SYSCALL_BIT + 80.toCLong()

public val SYS_FCHDIR: CLong = X32_SYSCALL_BIT + 81.toCLong()

public val SYS_RENAME: CLong = X32_SYSCALL_BIT + 82.toCLong()

public val SYS_MKDIR: CLong = X32_SYSCALL_BIT + 83.toCLong()

public val SYS_RMDIR: CLong = X32_SYSCALL_BIT + 84.toCLong()

public val SYS_CREAT: CLong = X32_SYSCALL_BIT + 85.toCLong()

public val SYS_LINK: CLong = X32_SYSCALL_BIT + 86.toCLong()

public val SYS_UNLINK: CLong = X32_SYSCALL_BIT + 87.toCLong()

public val SYS_SYMLINK: CLong = X32_SYSCALL_BIT + 88.toCLong()

public val SYS_READLINK: CLong = X32_SYSCALL_BIT + 89.toCLong()

public val SYS_CHMOD: CLong = X32_SYSCALL_BIT + 90.toCLong()

public val SYS_FCHMOD: CLong = X32_SYSCALL_BIT + 91.toCLong()

public val SYS_CHOWN: CLong = X32_SYSCALL_BIT + 92.toCLong()

public val SYS_FCHOWN: CLong = X32_SYSCALL_BIT + 93.toCLong()

public val SYS_LCHOWN: CLong = X32_SYSCALL_BIT + 94.toCLong()

public val SYS_UMASK: CLong = X32_SYSCALL_BIT + 95.toCLong()

public val SYS_GETTIMEOFDAY: CLong = X32_SYSCALL_BIT + 96.toCLong()

public val SYS_GETRLIMIT: CLong = X32_SYSCALL_BIT + 97.toCLong()

public val SYS_GETRUSAGE: CLong = X32_SYSCALL_BIT + 98.toCLong()

public val SYS_SYSINFO: CLong = X32_SYSCALL_BIT + 99.toCLong()

public val SYS_TIMES: CLong = X32_SYSCALL_BIT + 100.toCLong()

public val SYS_GETUID: CLong = X32_SYSCALL_BIT + 102.toCLong()

public val SYS_SYSLOG: CLong = X32_SYSCALL_BIT + 103.toCLong()

public val SYS_GETGID: CLong = X32_SYSCALL_BIT + 104.toCLong()

public val SYS_SETUID: CLong = X32_SYSCALL_BIT + 105.toCLong()

public val SYS_SETGID: CLong = X32_SYSCALL_BIT + 106.toCLong()

public val SYS_GETEUID: CLong = X32_SYSCALL_BIT + 107.toCLong()

public val SYS_GETEGID: CLong = X32_SYSCALL_BIT + 108.toCLong()

public val SYS_SETPGID: CLong = X32_SYSCALL_BIT + 109.toCLong()

public val SYS_GETPPID: CLong = X32_SYSCALL_BIT + 110.toCLong()

public val SYS_GETPGRP: CLong = X32_SYSCALL_BIT + 111.toCLong()

public val SYS_SETSID: CLong = X32_SYSCALL_BIT + 112.toCLong()

public val SYS_SETREUID: CLong = X32_SYSCALL_BIT + 113.toCLong()

public val SYS_SETREGID: CLong = X32_SYSCALL_BIT + 114.toCLong()

public val SYS_GETGROUPS: CLong = X32_SYSCALL_BIT + 115.toCLong()

public val SYS_SETGROUPS: CLong = X32_SYSCALL_BIT + 116.toCLong()

public val SYS_SETRESUID: CLong = X32_SYSCALL_BIT + 117.toCLong()

public val SYS_GETRESUID: CLong = X32_SYSCALL_BIT + 118.toCLong()

public val SYS_SETRESGID: CLong = X32_SYSCALL_BIT + 119.toCLong()

public val SYS_GETRESGID: CLong = X32_SYSCALL_BIT + 120.toCLong()

public val SYS_GETPGID: CLong = X32_SYSCALL_BIT + 121.toCLong()

public val SYS_SETFSUID: CLong = X32_SYSCALL_BIT + 122.toCLong()

public val SYS_SETFSGID: CLong = X32_SYSCALL_BIT + 123.toCLong()

public val SYS_GETSID: CLong = X32_SYSCALL_BIT + 124.toCLong()

public val SYS_CAPGET: CLong = X32_SYSCALL_BIT + 125.toCLong()

public val SYS_CAPSET: CLong = X32_SYSCALL_BIT + 126.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = X32_SYSCALL_BIT + 130.toCLong()

public val SYS_UTIME: CLong = X32_SYSCALL_BIT + 132.toCLong()

public val SYS_MKNOD: CLong = X32_SYSCALL_BIT + 133.toCLong()

public val SYS_PERSONALITY: CLong = X32_SYSCALL_BIT + 135.toCLong()

public val SYS_USTAT: CLong = X32_SYSCALL_BIT + 136.toCLong()

public val SYS_STATFS: CLong = X32_SYSCALL_BIT + 137.toCLong()

public val SYS_FSTATFS: CLong = X32_SYSCALL_BIT + 138.toCLong()

public val SYS_SYSFS: CLong = X32_SYSCALL_BIT + 139.toCLong()

public val SYS_GETPRIORITY: CLong = X32_SYSCALL_BIT + 140.toCLong()

public val SYS_SETPRIORITY: CLong = X32_SYSCALL_BIT + 141.toCLong()

public val SYS_SCHED_SETPARAM: CLong = X32_SYSCALL_BIT + 142.toCLong()

public val SYS_SCHED_GETPARAM: CLong = X32_SYSCALL_BIT + 143.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = X32_SYSCALL_BIT + 144.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = X32_SYSCALL_BIT + 145.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = X32_SYSCALL_BIT + 146.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = X32_SYSCALL_BIT + 147.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = X32_SYSCALL_BIT + 148.toCLong()

public val SYS_MLOCK: CLong = X32_SYSCALL_BIT + 149.toCLong()

public val SYS_MUNLOCK: CLong = X32_SYSCALL_BIT + 150.toCLong()

public val SYS_MLOCKALL: CLong = X32_SYSCALL_BIT + 151.toCLong()

public val SYS_MUNLOCKALL: CLong = X32_SYSCALL_BIT + 152.toCLong()

public val SYS_VHANGUP: CLong = X32_SYSCALL_BIT + 153.toCLong()

public val SYS_MODIFY_LDT: CLong = X32_SYSCALL_BIT + 154.toCLong()

public val SYS_PIVOT_ROOT: CLong = X32_SYSCALL_BIT + 155.toCLong()

public val SYS_PRCTL: CLong = X32_SYSCALL_BIT + 157.toCLong()

public val SYS_ARCH_PRCTL: CLong = X32_SYSCALL_BIT + 158.toCLong()

public val SYS_ADJTIMEX: CLong = X32_SYSCALL_BIT + 159.toCLong()

public val SYS_SETRLIMIT: CLong = X32_SYSCALL_BIT + 160.toCLong()

public val SYS_CHROOT: CLong = X32_SYSCALL_BIT + 161.toCLong()

public val SYS_SYNC: CLong = X32_SYSCALL_BIT + 162.toCLong()

public val SYS_ACCT: CLong = X32_SYSCALL_BIT + 163.toCLong()

public val SYS_SETTIMEOFDAY: CLong = X32_SYSCALL_BIT + 164.toCLong()

public val SYS_MOUNT: CLong = X32_SYSCALL_BIT + 165.toCLong()

public val SYS_UMOUNT2: CLong = X32_SYSCALL_BIT + 166.toCLong()

public val SYS_SWAPON: CLong = X32_SYSCALL_BIT + 167.toCLong()

public val SYS_SWAPOFF: CLong = X32_SYSCALL_BIT + 168.toCLong()

public val SYS_REBOOT: CLong = X32_SYSCALL_BIT + 169.toCLong()

public val SYS_SETHOSTNAME: CLong = X32_SYSCALL_BIT + 170.toCLong()

public val SYS_SETDOMAINNAME: CLong = X32_SYSCALL_BIT + 171.toCLong()

public val SYS_IOPL: CLong = X32_SYSCALL_BIT + 172.toCLong()

public val SYS_IOPERM: CLong = X32_SYSCALL_BIT + 173.toCLong()

public val SYS_INIT_MODULE: CLong = X32_SYSCALL_BIT + 175.toCLong()

public val SYS_DELETE_MODULE: CLong = X32_SYSCALL_BIT + 176.toCLong()

public val SYS_QUOTACTL: CLong = X32_SYSCALL_BIT + 179.toCLong()

public val SYS_GETPMSG: CLong = X32_SYSCALL_BIT + 181.toCLong()

public val SYS_PUTPMSG: CLong = X32_SYSCALL_BIT + 182.toCLong()

public val SYS_AFS_SYSCALL: CLong = X32_SYSCALL_BIT + 183.toCLong()

public val SYS_TUXCALL: CLong = X32_SYSCALL_BIT + 184.toCLong()

public val SYS_SECURITY: CLong = X32_SYSCALL_BIT + 185.toCLong()

public val SYS_GETTID: CLong = X32_SYSCALL_BIT + 186.toCLong()

public val SYS_READAHEAD: CLong = X32_SYSCALL_BIT + 187.toCLong()

public val SYS_SETXATTR: CLong = X32_SYSCALL_BIT + 188.toCLong()

public val SYS_LSETXATTR: CLong = X32_SYSCALL_BIT + 189.toCLong()

public val SYS_FSETXATTR: CLong = X32_SYSCALL_BIT + 190.toCLong()

public val SYS_GETXATTR: CLong = X32_SYSCALL_BIT + 191.toCLong()

public val SYS_LGETXATTR: CLong = X32_SYSCALL_BIT + 192.toCLong()

public val SYS_FGETXATTR: CLong = X32_SYSCALL_BIT + 193.toCLong()

public val SYS_LISTXATTR: CLong = X32_SYSCALL_BIT + 194.toCLong()

public val SYS_LLISTXATTR: CLong = X32_SYSCALL_BIT + 195.toCLong()

public val SYS_FLISTXATTR: CLong = X32_SYSCALL_BIT + 196.toCLong()

public val SYS_REMOVEXATTR: CLong = X32_SYSCALL_BIT + 197.toCLong()

public val SYS_LREMOVEXATTR: CLong = X32_SYSCALL_BIT + 198.toCLong()

public val SYS_FREMOVEXATTR: CLong = X32_SYSCALL_BIT + 199.toCLong()

public val SYS_TKILL: CLong = X32_SYSCALL_BIT + 200.toCLong()

public val SYS_TIME: CLong = X32_SYSCALL_BIT + 201.toCLong()

public val SYS_FUTEX: CLong = X32_SYSCALL_BIT + 202.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = X32_SYSCALL_BIT + 203.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = X32_SYSCALL_BIT + 204.toCLong()

public val SYS_IO_DESTROY: CLong = X32_SYSCALL_BIT + 207.toCLong()

public val SYS_IO_GETEVENTS: CLong = X32_SYSCALL_BIT + 208.toCLong()

public val SYS_IO_CANCEL: CLong = X32_SYSCALL_BIT + 210.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = X32_SYSCALL_BIT + 212.toCLong()

public val SYS_EPOLL_CREATE: CLong = X32_SYSCALL_BIT + 213.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = X32_SYSCALL_BIT + 216.toCLong()

public val SYS_GETDENTS64: CLong = X32_SYSCALL_BIT + 217.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = X32_SYSCALL_BIT + 218.toCLong()

public val SYS_RESTART_SYSCALL: CLong = X32_SYSCALL_BIT + 219.toCLong()

public val SYS_SEMTIMEDOP: CLong = X32_SYSCALL_BIT + 220.toCLong()

public val SYS_FADVISE64: CLong = X32_SYSCALL_BIT + 221.toCLong()

public val SYS_TIMER_SETTIME: CLong = X32_SYSCALL_BIT + 223.toCLong()

public val SYS_TIMER_GETTIME: CLong = X32_SYSCALL_BIT + 224.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = X32_SYSCALL_BIT + 225.toCLong()

public val SYS_TIMER_DELETE: CLong = X32_SYSCALL_BIT + 226.toCLong()

public val SYS_CLOCK_SETTIME: CLong = X32_SYSCALL_BIT + 227.toCLong()

public val SYS_CLOCK_GETTIME: CLong = X32_SYSCALL_BIT + 228.toCLong()

public val SYS_CLOCK_GETRES: CLong = X32_SYSCALL_BIT + 229.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = X32_SYSCALL_BIT + 230.toCLong()

public val SYS_EXIT_GROUP: CLong = X32_SYSCALL_BIT + 231.toCLong()

public val SYS_EPOLL_WAIT: CLong = X32_SYSCALL_BIT + 232.toCLong()

public val SYS_EPOLL_CTL: CLong = X32_SYSCALL_BIT + 233.toCLong()

public val SYS_TGKILL: CLong = X32_SYSCALL_BIT + 234.toCLong()

public val SYS_UTIMES: CLong = X32_SYSCALL_BIT + 235.toCLong()

public val SYS_MBIND: CLong = X32_SYSCALL_BIT + 237.toCLong()

public val SYS_SET_MEMPOLICY: CLong = X32_SYSCALL_BIT + 238.toCLong()

public val SYS_GET_MEMPOLICY: CLong = X32_SYSCALL_BIT + 239.toCLong()

public val SYS_MQ_OPEN: CLong = X32_SYSCALL_BIT + 240.toCLong()

public val SYS_MQ_UNLINK: CLong = X32_SYSCALL_BIT + 241.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = X32_SYSCALL_BIT + 242.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = X32_SYSCALL_BIT + 243.toCLong()

public val SYS_MQ_GETSETATTR: CLong = X32_SYSCALL_BIT + 245.toCLong()

public val SYS_ADD_KEY: CLong = X32_SYSCALL_BIT + 248.toCLong()

public val SYS_REQUEST_KEY: CLong = X32_SYSCALL_BIT + 249.toCLong()

public val SYS_KEYCTL: CLong = X32_SYSCALL_BIT + 250.toCLong()

public val SYS_IOPRIO_SET: CLong = X32_SYSCALL_BIT + 251.toCLong()

public val SYS_IOPRIO_GET: CLong = X32_SYSCALL_BIT + 252.toCLong()

public val SYS_INOTIFY_INIT: CLong = X32_SYSCALL_BIT + 253.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = X32_SYSCALL_BIT + 254.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = X32_SYSCALL_BIT + 255.toCLong()

public val SYS_MIGRATE_PAGES: CLong = X32_SYSCALL_BIT + 256.toCLong()

public val SYS_OPENAT: CLong = X32_SYSCALL_BIT + 257.toCLong()

public val SYS_MKDIRAT: CLong = X32_SYSCALL_BIT + 258.toCLong()

public val SYS_MKNODAT: CLong = X32_SYSCALL_BIT + 259.toCLong()

public val SYS_FCHOWNAT: CLong = X32_SYSCALL_BIT + 260.toCLong()

public val SYS_FUTIMESAT: CLong = X32_SYSCALL_BIT + 261.toCLong()

public val SYS_NEWFSTATAT: CLong = X32_SYSCALL_BIT + 262.toCLong()

public val SYS_UNLINKAT: CLong = X32_SYSCALL_BIT + 263.toCLong()

public val SYS_RENAMEAT: CLong = X32_SYSCALL_BIT + 264.toCLong()

public val SYS_LINKAT: CLong = X32_SYSCALL_BIT + 265.toCLong()

public val SYS_SYMLINKAT: CLong = X32_SYSCALL_BIT + 266.toCLong()

public val SYS_READLINKAT: CLong = X32_SYSCALL_BIT + 267.toCLong()

public val SYS_FCHMODAT: CLong = X32_SYSCALL_BIT + 268.toCLong()

public val SYS_FACCESSAT: CLong = X32_SYSCALL_BIT + 269.toCLong()

public val SYS_PSELECT6: CLong = X32_SYSCALL_BIT + 270.toCLong()

public val SYS_PPOLL: CLong = X32_SYSCALL_BIT + 271.toCLong()

public val SYS_UNSHARE: CLong = X32_SYSCALL_BIT + 272.toCLong()

public val SYS_SPLICE: CLong = X32_SYSCALL_BIT + 275.toCLong()

public val SYS_TEE: CLong = X32_SYSCALL_BIT + 276.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = X32_SYSCALL_BIT + 277.toCLong()

public val SYS_UTIMENSAT: CLong = X32_SYSCALL_BIT + 280.toCLong()

public val SYS_EPOLL_PWAIT: CLong = X32_SYSCALL_BIT + 281.toCLong()

public val SYS_SIGNALFD: CLong = X32_SYSCALL_BIT + 282.toCLong()

public val SYS_TIMERFD_CREATE: CLong = X32_SYSCALL_BIT + 283.toCLong()

public val SYS_EVENTFD: CLong = X32_SYSCALL_BIT + 284.toCLong()

public val SYS_FALLOCATE: CLong = X32_SYSCALL_BIT + 285.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = X32_SYSCALL_BIT + 286.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = X32_SYSCALL_BIT + 287.toCLong()

public val SYS_ACCEPT4: CLong = X32_SYSCALL_BIT + 288.toCLong()

public val SYS_SIGNALFD4: CLong = X32_SYSCALL_BIT + 289.toCLong()

public val SYS_EVENTFD2: CLong = X32_SYSCALL_BIT + 290.toCLong()

public val SYS_EPOLL_CREATE1: CLong = X32_SYSCALL_BIT + 291.toCLong()

public val SYS_DUP3: CLong = X32_SYSCALL_BIT + 292.toCLong()

public val SYS_PIPE2: CLong = X32_SYSCALL_BIT + 293.toCLong()

public val SYS_INOTIFY_INIT1: CLong = X32_SYSCALL_BIT + 294.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = X32_SYSCALL_BIT + 298.toCLong()

public val SYS_FANOTIFY_INIT: CLong = X32_SYSCALL_BIT + 300.toCLong()

public val SYS_FANOTIFY_MARK: CLong = X32_SYSCALL_BIT + 301.toCLong()

public val SYS_PRLIMIT64: CLong = X32_SYSCALL_BIT + 302.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = X32_SYSCALL_BIT + 303.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = X32_SYSCALL_BIT + 304.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = X32_SYSCALL_BIT + 305.toCLong()

public val SYS_SYNCFS: CLong = X32_SYSCALL_BIT + 306.toCLong()

public val SYS_SETNS: CLong = X32_SYSCALL_BIT + 308.toCLong()

public val SYS_GETCPU: CLong = X32_SYSCALL_BIT + 309.toCLong()

public val SYS_KCMP: CLong = X32_SYSCALL_BIT + 312.toCLong()

public val SYS_FINIT_MODULE: CLong = X32_SYSCALL_BIT + 313.toCLong()

public val SYS_SCHED_SETATTR: CLong = X32_SYSCALL_BIT + 314.toCLong()

public val SYS_SCHED_GETATTR: CLong = X32_SYSCALL_BIT + 315.toCLong()

public val SYS_RENAMEAT2: CLong = X32_SYSCALL_BIT + 316.toCLong()

public val SYS_SECCOMP: CLong = X32_SYSCALL_BIT + 317.toCLong()

public val SYS_GETRANDOM: CLong = X32_SYSCALL_BIT + 318.toCLong()

public val SYS_MEMFD_CREATE: CLong = X32_SYSCALL_BIT + 319.toCLong()

public val SYS_KEXEC_FILE_LOAD: CLong = X32_SYSCALL_BIT + 320.toCLong()

public val SYS_BPF: CLong = X32_SYSCALL_BIT + 321.toCLong()

public val SYS_USERFAULTFD: CLong = X32_SYSCALL_BIT + 323.toCLong()

public val SYS_MEMBARRIER: CLong = X32_SYSCALL_BIT + 324.toCLong()

public val SYS_MLOCK2: CLong = X32_SYSCALL_BIT + 325.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = X32_SYSCALL_BIT + 326.toCLong()

public val SYS_PKEY_MPROTECT: CLong = X32_SYSCALL_BIT + 329.toCLong()

public val SYS_PKEY_ALLOC: CLong = X32_SYSCALL_BIT + 330.toCLong()

public val SYS_PKEY_FREE: CLong = X32_SYSCALL_BIT + 331.toCLong()

public val SYS_STATX: CLong = X32_SYSCALL_BIT + 332.toCLong()

public val SYS_RSEQ: CLong = X32_SYSCALL_BIT + 334.toCLong()

public val SYS_PIDFD_SEND_SIGNAL: CLong = X32_SYSCALL_BIT + 424.toCLong()

public val SYS_IO_URING_SETUP: CLong = X32_SYSCALL_BIT + 425.toCLong()

public val SYS_IO_URING_ENTER: CLong = X32_SYSCALL_BIT + 426.toCLong()

public val SYS_IO_URING_REGISTER: CLong = X32_SYSCALL_BIT + 427.toCLong()

public val SYS_OPEN_TREE: CLong = X32_SYSCALL_BIT + 428.toCLong()

public val SYS_MOVE_MOUNT: CLong = X32_SYSCALL_BIT + 429.toCLong()

public val SYS_FSOPEN: CLong = X32_SYSCALL_BIT + 430.toCLong()

public val SYS_FSCONFIG: CLong = X32_SYSCALL_BIT + 431.toCLong()

public val SYS_FSMOUNT: CLong = X32_SYSCALL_BIT + 432.toCLong()

public val SYS_FSPICK: CLong = X32_SYSCALL_BIT + 433.toCLong()

public val SYS_PIDFD_OPEN: CLong = X32_SYSCALL_BIT + 434.toCLong()

public val SYS_CLONE3: CLong = X32_SYSCALL_BIT + 435.toCLong()

public val SYS_CLOSE_RANGE: CLong = X32_SYSCALL_BIT + 436.toCLong()

public val SYS_OPENAT2: CLong = X32_SYSCALL_BIT + 437.toCLong()

public val SYS_PIDFD_GETFD: CLong = X32_SYSCALL_BIT + 438.toCLong()

public val SYS_FACCESSAT2: CLong = X32_SYSCALL_BIT + 439.toCLong()

public val SYS_PROCESS_MADVISE: CLong = X32_SYSCALL_BIT + 440.toCLong()

public val SYS_EPOLL_PWAIT2: CLong = X32_SYSCALL_BIT + 441.toCLong()

public val SYS_MOUNT_SETATTR: CLong = X32_SYSCALL_BIT + 442.toCLong()

public val SYS_QUOTACTL_FD: CLong = X32_SYSCALL_BIT + 443.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = X32_SYSCALL_BIT + 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = X32_SYSCALL_BIT + 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = X32_SYSCALL_BIT + 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = X32_SYSCALL_BIT + 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = X32_SYSCALL_BIT + 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = X32_SYSCALL_BIT + 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = X32_SYSCALL_BIT + 450.toCLong()

public val SYS_FCHMODAT2: CLong = X32_SYSCALL_BIT + 452.toCLong()

public val SYS_RT_SIGACTION: CLong = X32_SYSCALL_BIT + 512.toCLong()

public val SYS_RT_SIGRETURN: CLong = X32_SYSCALL_BIT + 513.toCLong()

public val SYS_IOCTL: CLong = X32_SYSCALL_BIT + 514.toCLong()

public val SYS_READV: CLong = X32_SYSCALL_BIT + 515.toCLong()

public val SYS_WRITEV: CLong = X32_SYSCALL_BIT + 516.toCLong()

public val SYS_RECVFROM: CLong = X32_SYSCALL_BIT + 517.toCLong()

public val SYS_SENDMSG: CLong = X32_SYSCALL_BIT + 518.toCLong()

public val SYS_RECVMSG: CLong = X32_SYSCALL_BIT + 519.toCLong()

public val SYS_EXECVE: CLong = X32_SYSCALL_BIT + 520.toCLong()

public val SYS_PTRACE: CLong = X32_SYSCALL_BIT + 521.toCLong()

public val SYS_RT_SIGPENDING: CLong = X32_SYSCALL_BIT + 522.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = X32_SYSCALL_BIT + 523.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = X32_SYSCALL_BIT + 524.toCLong()

public val SYS_SIGALTSTACK: CLong = X32_SYSCALL_BIT + 525.toCLong()

public val SYS_TIMER_CREATE: CLong = X32_SYSCALL_BIT + 526.toCLong()

public val SYS_MQ_NOTIFY: CLong = X32_SYSCALL_BIT + 527.toCLong()

public val SYS_KEXEC_LOAD: CLong = X32_SYSCALL_BIT + 528.toCLong()

public val SYS_WAITID: CLong = X32_SYSCALL_BIT + 529.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = X32_SYSCALL_BIT + 530.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = X32_SYSCALL_BIT + 531.toCLong()

public val SYS_VMSPLICE: CLong = X32_SYSCALL_BIT + 532.toCLong()

public val SYS_MOVE_PAGES: CLong = X32_SYSCALL_BIT + 533.toCLong()

public val SYS_PREADV: CLong = X32_SYSCALL_BIT + 534.toCLong()

public val SYS_PWRITEV: CLong = X32_SYSCALL_BIT + 535.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = X32_SYSCALL_BIT + 536.toCLong()

public val SYS_RECVMMSG: CLong = X32_SYSCALL_BIT + 537.toCLong()

public val SYS_SENDMMSG: CLong = X32_SYSCALL_BIT + 538.toCLong()

public val SYS_PROCESS_VM_READV: CLong = X32_SYSCALL_BIT + 539.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = X32_SYSCALL_BIT + 540.toCLong()

public val SYS_SETSOCKOPT: CLong = X32_SYSCALL_BIT + 541.toCLong()

public val SYS_GETSOCKOPT: CLong = X32_SYSCALL_BIT + 542.toCLong()

public val SYS_IO_SETUP: CLong = X32_SYSCALL_BIT + 543.toCLong()

public val SYS_IO_SUBMIT: CLong = X32_SYSCALL_BIT + 544.toCLong()

public val SYS_EXECVEAT: CLong = X32_SYSCALL_BIT + 545.toCLong()

public val SYS_PREADV2: CLong = X32_SYSCALL_BIT + 546.toCLong()

public val SYS_PWRITEV2: CLong = X32_SYSCALL_BIT + 547.toCLong()
