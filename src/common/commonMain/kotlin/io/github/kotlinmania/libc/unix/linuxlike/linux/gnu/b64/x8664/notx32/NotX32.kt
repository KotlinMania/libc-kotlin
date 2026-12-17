// port-lint: source unix/linux_like/linux/gnu/b64/x86_64/not_x32.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.x8664.notx32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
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
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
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

public val SIZEOF_PTHREAD_MUTEX_T: Usize = 40u.toUsize()

public val SIZEOF_PTHREAD_RWLOCK_T: Usize = 56u.toUsize()

public val SIZEOF_PTHREAD_BARRIER_T: Usize = 32u.toUsize()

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
public val SYS_READ: CLong = 0.toCLong()

public val SYS_WRITE: CLong = 1.toCLong()

public val SYS_OPEN: CLong = 2.toCLong()

public val SYS_CLOSE: CLong = 3.toCLong()

public val SYS_STAT: CLong = 4.toCLong()

public val SYS_FSTAT: CLong = 5.toCLong()

public val SYS_LSTAT: CLong = 6.toCLong()

public val SYS_POLL: CLong = 7.toCLong()

public val SYS_LSEEK: CLong = 8.toCLong()

public val SYS_MMAP: CLong = 9.toCLong()

public val SYS_MPROTECT: CLong = 10.toCLong()

public val SYS_MUNMAP: CLong = 11.toCLong()

public val SYS_BRK: CLong = 12.toCLong()

public val SYS_RT_SIGACTION: CLong = 13.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 14.toCLong()

public val SYS_RT_SIGRETURN: CLong = 15.toCLong()

public val SYS_IOCTL: CLong = 16.toCLong()

public val SYS_PREAD64: CLong = 17.toCLong()

public val SYS_PWRITE64: CLong = 18.toCLong()

public val SYS_READV: CLong = 19.toCLong()

public val SYS_WRITEV: CLong = 20.toCLong()

public val SYS_ACCESS: CLong = 21.toCLong()

public val SYS_PIPE: CLong = 22.toCLong()

public val SYS_SELECT: CLong = 23.toCLong()

public val SYS_SCHED_YIELD: CLong = 24.toCLong()

public val SYS_MREMAP: CLong = 25.toCLong()

public val SYS_MSYNC: CLong = 26.toCLong()

public val SYS_MINCORE: CLong = 27.toCLong()

public val SYS_MADVISE: CLong = 28.toCLong()

public val SYS_SHMGET: CLong = 29.toCLong()

public val SYS_SHMAT: CLong = 30.toCLong()

public val SYS_SHMCTL: CLong = 31.toCLong()

public val SYS_DUP: CLong = 32.toCLong()

public val SYS_DUP2: CLong = 33.toCLong()

public val SYS_PAUSE: CLong = 34.toCLong()

public val SYS_NANOSLEEP: CLong = 35.toCLong()

public val SYS_GETITIMER: CLong = 36.toCLong()

public val SYS_ALARM: CLong = 37.toCLong()

public val SYS_SETITIMER: CLong = 38.toCLong()

public val SYS_GETPID: CLong = 39.toCLong()

public val SYS_SENDFILE: CLong = 40.toCLong()

public val SYS_SOCKET: CLong = 41.toCLong()

public val SYS_CONNECT: CLong = 42.toCLong()

public val SYS_ACCEPT: CLong = 43.toCLong()

public val SYS_SENDTO: CLong = 44.toCLong()

public val SYS_RECVFROM: CLong = 45.toCLong()

public val SYS_SENDMSG: CLong = 46.toCLong()

public val SYS_RECVMSG: CLong = 47.toCLong()

public val SYS_SHUTDOWN: CLong = 48.toCLong()

public val SYS_BIND: CLong = 49.toCLong()

public val SYS_LISTEN: CLong = 50.toCLong()

public val SYS_GETSOCKNAME: CLong = 51.toCLong()

public val SYS_GETPEERNAME: CLong = 52.toCLong()

public val SYS_SOCKETPAIR: CLong = 53.toCLong()

public val SYS_SETSOCKOPT: CLong = 54.toCLong()

public val SYS_GETSOCKOPT: CLong = 55.toCLong()

public val SYS_CLONE: CLong = 56.toCLong()

public val SYS_FORK: CLong = 57.toCLong()

public val SYS_VFORK: CLong = 58.toCLong()

public val SYS_EXECVE: CLong = 59.toCLong()

public val SYS_EXIT: CLong = 60.toCLong()

public val SYS_WAIT4: CLong = 61.toCLong()

public val SYS_KILL: CLong = 62.toCLong()

public val SYS_UNAME: CLong = 63.toCLong()

public val SYS_SEMGET: CLong = 64.toCLong()

public val SYS_SEMOP: CLong = 65.toCLong()

public val SYS_SEMCTL: CLong = 66.toCLong()

public val SYS_SHMDT: CLong = 67.toCLong()

public val SYS_MSGGET: CLong = 68.toCLong()

public val SYS_MSGSND: CLong = 69.toCLong()

public val SYS_MSGRCV: CLong = 70.toCLong()

public val SYS_MSGCTL: CLong = 71.toCLong()

public val SYS_FCNTL: CLong = 72.toCLong()

public val SYS_FLOCK: CLong = 73.toCLong()

public val SYS_FSYNC: CLong = 74.toCLong()

public val SYS_FDATASYNC: CLong = 75.toCLong()

public val SYS_TRUNCATE: CLong = 76.toCLong()

public val SYS_FTRUNCATE: CLong = 77.toCLong()

public val SYS_GETDENTS: CLong = 78.toCLong()

public val SYS_GETCWD: CLong = 79.toCLong()

public val SYS_CHDIR: CLong = 80.toCLong()

public val SYS_FCHDIR: CLong = 81.toCLong()

public val SYS_RENAME: CLong = 82.toCLong()

public val SYS_MKDIR: CLong = 83.toCLong()

public val SYS_RMDIR: CLong = 84.toCLong()

public val SYS_CREAT: CLong = 85.toCLong()

public val SYS_LINK: CLong = 86.toCLong()

public val SYS_UNLINK: CLong = 87.toCLong()

public val SYS_SYMLINK: CLong = 88.toCLong()

public val SYS_READLINK: CLong = 89.toCLong()

public val SYS_CHMOD: CLong = 90.toCLong()

public val SYS_FCHMOD: CLong = 91.toCLong()

public val SYS_CHOWN: CLong = 92.toCLong()

public val SYS_FCHOWN: CLong = 93.toCLong()

public val SYS_LCHOWN: CLong = 94.toCLong()

public val SYS_UMASK: CLong = 95.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 96.toCLong()

public val SYS_GETRLIMIT: CLong = 97.toCLong()

public val SYS_GETRUSAGE: CLong = 98.toCLong()

public val SYS_SYSINFO: CLong = 99.toCLong()

public val SYS_TIMES: CLong = 100.toCLong()

public val SYS_PTRACE: CLong = 101.toCLong()

public val SYS_GETUID: CLong = 102.toCLong()

public val SYS_SYSLOG: CLong = 103.toCLong()

public val SYS_GETGID: CLong = 104.toCLong()

public val SYS_SETUID: CLong = 105.toCLong()

public val SYS_SETGID: CLong = 106.toCLong()

public val SYS_GETEUID: CLong = 107.toCLong()

public val SYS_GETEGID: CLong = 108.toCLong()

public val SYS_SETPGID: CLong = 109.toCLong()

public val SYS_GETPPID: CLong = 110.toCLong()

public val SYS_GETPGRP: CLong = 111.toCLong()

public val SYS_SETSID: CLong = 112.toCLong()

public val SYS_SETREUID: CLong = 113.toCLong()

public val SYS_SETREGID: CLong = 114.toCLong()

public val SYS_GETGROUPS: CLong = 115.toCLong()

public val SYS_SETGROUPS: CLong = 116.toCLong()

public val SYS_SETRESUID: CLong = 117.toCLong()

public val SYS_GETRESUID: CLong = 118.toCLong()

public val SYS_SETRESGID: CLong = 119.toCLong()

public val SYS_GETRESGID: CLong = 120.toCLong()

public val SYS_GETPGID: CLong = 121.toCLong()

public val SYS_SETFSUID: CLong = 122.toCLong()

public val SYS_SETFSGID: CLong = 123.toCLong()

public val SYS_GETSID: CLong = 124.toCLong()

public val SYS_CAPGET: CLong = 125.toCLong()

public val SYS_CAPSET: CLong = 126.toCLong()

public val SYS_RT_SIGPENDING: CLong = 127.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 128.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 129.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 130.toCLong()

public val SYS_SIGALTSTACK: CLong = 131.toCLong()

public val SYS_UTIME: CLong = 132.toCLong()

public val SYS_MKNOD: CLong = 133.toCLong()

public val SYS_USELIB: CLong = 134.toCLong()

public val SYS_PERSONALITY: CLong = 135.toCLong()

public val SYS_USTAT: CLong = 136.toCLong()

public val SYS_STATFS: CLong = 137.toCLong()

public val SYS_FSTATFS: CLong = 138.toCLong()

public val SYS_SYSFS: CLong = 139.toCLong()

public val SYS_GETPRIORITY: CLong = 140.toCLong()

public val SYS_SETPRIORITY: CLong = 141.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 142.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 143.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 144.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 145.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 146.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 147.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 148.toCLong()

public val SYS_MLOCK: CLong = 149.toCLong()

public val SYS_MUNLOCK: CLong = 150.toCLong()

public val SYS_MLOCKALL: CLong = 151.toCLong()

public val SYS_MUNLOCKALL: CLong = 152.toCLong()

public val SYS_VHANGUP: CLong = 153.toCLong()

public val SYS_MODIFY_LDT: CLong = 154.toCLong()

public val SYS_PIVOT_ROOT: CLong = 155.toCLong()

public val SYS_SYSCTL: CLong = 156.toCLong()

public val SYS_PRCTL: CLong = 157.toCLong()

public val SYS_ARCH_PRCTL: CLong = 158.toCLong()

public val SYS_ADJTIMEX: CLong = 159.toCLong()

public val SYS_SETRLIMIT: CLong = 160.toCLong()

public val SYS_CHROOT: CLong = 161.toCLong()

public val SYS_SYNC: CLong = 162.toCLong()

public val SYS_ACCT: CLong = 163.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 164.toCLong()

public val SYS_MOUNT: CLong = 165.toCLong()

public val SYS_UMOUNT2: CLong = 166.toCLong()

public val SYS_SWAPON: CLong = 167.toCLong()

public val SYS_SWAPOFF: CLong = 168.toCLong()

public val SYS_REBOOT: CLong = 169.toCLong()

public val SYS_SETHOSTNAME: CLong = 170.toCLong()

public val SYS_SETDOMAINNAME: CLong = 171.toCLong()

public val SYS_IOPL: CLong = 172.toCLong()

public val SYS_IOPERM: CLong = 173.toCLong()

public val SYS_CREATE_MODULE: CLong = 174.toCLong()

public val SYS_INIT_MODULE: CLong = 175.toCLong()

public val SYS_DELETE_MODULE: CLong = 176.toCLong()

public val SYS_GET_KERNEL_SYMS: CLong = 177.toCLong()

public val SYS_QUERY_MODULE: CLong = 178.toCLong()

public val SYS_QUOTACTL: CLong = 179.toCLong()

public val SYS_NFSSERVCTL: CLong = 180.toCLong()

public val SYS_GETPMSG: CLong = 181.toCLong()

public val SYS_PUTPMSG: CLong = 182.toCLong()

public val SYS_AFS_SYSCALL: CLong = 183.toCLong()

public val SYS_TUXCALL: CLong = 184.toCLong()

public val SYS_SECURITY: CLong = 185.toCLong()

public val SYS_GETTID: CLong = 186.toCLong()

public val SYS_READAHEAD: CLong = 187.toCLong()

public val SYS_SETXATTR: CLong = 188.toCLong()

public val SYS_LSETXATTR: CLong = 189.toCLong()

public val SYS_FSETXATTR: CLong = 190.toCLong()

public val SYS_GETXATTR: CLong = 191.toCLong()

public val SYS_LGETXATTR: CLong = 192.toCLong()

public val SYS_FGETXATTR: CLong = 193.toCLong()

public val SYS_LISTXATTR: CLong = 194.toCLong()

public val SYS_LLISTXATTR: CLong = 195.toCLong()

public val SYS_FLISTXATTR: CLong = 196.toCLong()

public val SYS_REMOVEXATTR: CLong = 197.toCLong()

public val SYS_LREMOVEXATTR: CLong = 198.toCLong()

public val SYS_FREMOVEXATTR: CLong = 199.toCLong()

public val SYS_TKILL: CLong = 200.toCLong()

public val SYS_TIME: CLong = 201.toCLong()

public val SYS_FUTEX: CLong = 202.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 203.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 204.toCLong()

public val SYS_SET_THREAD_AREA: CLong = 205.toCLong()

public val SYS_IO_SETUP: CLong = 206.toCLong()

public val SYS_IO_DESTROY: CLong = 207.toCLong()

public val SYS_IO_GETEVENTS: CLong = 208.toCLong()

public val SYS_IO_SUBMIT: CLong = 209.toCLong()

public val SYS_IO_CANCEL: CLong = 210.toCLong()

public val SYS_GET_THREAD_AREA: CLong = 211.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 212.toCLong()

public val SYS_EPOLL_CREATE: CLong = 213.toCLong()

public val SYS_EPOLL_CTL_OLD: CLong = 214.toCLong()

public val SYS_EPOLL_WAIT_OLD: CLong = 215.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 216.toCLong()

public val SYS_GETDENTS64: CLong = 217.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 218.toCLong()

public val SYS_RESTART_SYSCALL: CLong = 219.toCLong()

public val SYS_SEMTIMEDOP: CLong = 220.toCLong()

public val SYS_FADVISE64: CLong = 221.toCLong()

public val SYS_TIMER_CREATE: CLong = 222.toCLong()

public val SYS_TIMER_SETTIME: CLong = 223.toCLong()

public val SYS_TIMER_GETTIME: CLong = 224.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 225.toCLong()

public val SYS_TIMER_DELETE: CLong = 226.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 227.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 228.toCLong()

public val SYS_CLOCK_GETRES: CLong = 229.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 230.toCLong()

public val SYS_EXIT_GROUP: CLong = 231.toCLong()

public val SYS_EPOLL_WAIT: CLong = 232.toCLong()

public val SYS_EPOLL_CTL: CLong = 233.toCLong()

public val SYS_TGKILL: CLong = 234.toCLong()

public val SYS_UTIMES: CLong = 235.toCLong()

public val SYS_VSERVER: CLong = 236.toCLong()

public val SYS_MBIND: CLong = 237.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 238.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 239.toCLong()

public val SYS_MQ_OPEN: CLong = 240.toCLong()

public val SYS_MQ_UNLINK: CLong = 241.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 242.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 243.toCLong()

public val SYS_MQ_NOTIFY: CLong = 244.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 245.toCLong()

public val SYS_KEXEC_LOAD: CLong = 246.toCLong()

public val SYS_WAITID: CLong = 247.toCLong()

public val SYS_ADD_KEY: CLong = 248.toCLong()

public val SYS_REQUEST_KEY: CLong = 249.toCLong()

public val SYS_KEYCTL: CLong = 250.toCLong()

public val SYS_IOPRIO_SET: CLong = 251.toCLong()

public val SYS_IOPRIO_GET: CLong = 252.toCLong()

public val SYS_INOTIFY_INIT: CLong = 253.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 254.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 255.toCLong()

public val SYS_MIGRATE_PAGES: CLong = 256.toCLong()

public val SYS_OPENAT: CLong = 257.toCLong()

public val SYS_MKDIRAT: CLong = 258.toCLong()

public val SYS_MKNODAT: CLong = 259.toCLong()

public val SYS_FCHOWNAT: CLong = 260.toCLong()

public val SYS_FUTIMESAT: CLong = 261.toCLong()

public val SYS_NEWFSTATAT: CLong = 262.toCLong()

public val SYS_UNLINKAT: CLong = 263.toCLong()

public val SYS_RENAMEAT: CLong = 264.toCLong()

public val SYS_LINKAT: CLong = 265.toCLong()

public val SYS_SYMLINKAT: CLong = 266.toCLong()

public val SYS_READLINKAT: CLong = 267.toCLong()

public val SYS_FCHMODAT: CLong = 268.toCLong()

public val SYS_FACCESSAT: CLong = 269.toCLong()

public val SYS_PSELECT6: CLong = 270.toCLong()

public val SYS_PPOLL: CLong = 271.toCLong()

public val SYS_UNSHARE: CLong = 272.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 273.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 274.toCLong()

public val SYS_SPLICE: CLong = 275.toCLong()

public val SYS_TEE: CLong = 276.toCLong()

public val SYS_SYNC_FILE_RANGE: CLong = 277.toCLong()

public val SYS_VMSPLICE: CLong = 278.toCLong()

public val SYS_MOVE_PAGES: CLong = 279.toCLong()

public val SYS_UTIMENSAT: CLong = 280.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 281.toCLong()

public val SYS_SIGNALFD: CLong = 282.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 283.toCLong()

public val SYS_EVENTFD: CLong = 284.toCLong()

public val SYS_FALLOCATE: CLong = 285.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 286.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 287.toCLong()

public val SYS_ACCEPT4: CLong = 288.toCLong()

public val SYS_SIGNALFD4: CLong = 289.toCLong()

public val SYS_EVENTFD2: CLong = 290.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 291.toCLong()

public val SYS_DUP3: CLong = 292.toCLong()

public val SYS_PIPE2: CLong = 293.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 294.toCLong()

public val SYS_PREADV: CLong = 295.toCLong()

public val SYS_PWRITEV: CLong = 296.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 297.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 298.toCLong()

public val SYS_RECVMMSG: CLong = 299.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 300.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 301.toCLong()

public val SYS_PRLIMIT64: CLong = 302.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 303.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 304.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 305.toCLong()

public val SYS_SYNCFS: CLong = 306.toCLong()

public val SYS_SENDMMSG: CLong = 307.toCLong()

public val SYS_SETNS: CLong = 308.toCLong()

public val SYS_GETCPU: CLong = 309.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 310.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 311.toCLong()

public val SYS_KCMP: CLong = 312.toCLong()

public val SYS_FINIT_MODULE: CLong = 313.toCLong()

public val SYS_SCHED_SETATTR: CLong = 314.toCLong()

public val SYS_SCHED_GETATTR: CLong = 315.toCLong()

public val SYS_RENAMEAT2: CLong = 316.toCLong()

public val SYS_SECCOMP: CLong = 317.toCLong()

public val SYS_GETRANDOM: CLong = 318.toCLong()

public val SYS_MEMFD_CREATE: CLong = 319.toCLong()

public val SYS_KEXEC_FILE_LOAD: CLong = 320.toCLong()

public val SYS_BPF: CLong = 321.toCLong()

public val SYS_EXECVEAT: CLong = 322.toCLong()

public val SYS_USERFAULTFD: CLong = 323.toCLong()

public val SYS_MEMBARRIER: CLong = 324.toCLong()

public val SYS_MLOCK2: CLong = 325.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 326.toCLong()

public val SYS_PREADV2: CLong = 327.toCLong()

public val SYS_PWRITEV2: CLong = 328.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 329.toCLong()

public val SYS_PKEY_ALLOC: CLong = 330.toCLong()

public val SYS_PKEY_FREE: CLong = 331.toCLong()

public val SYS_STATX: CLong = 332.toCLong()

public val SYS_RSEQ: CLong = 334.toCLong()

public val SYS_PIDFD_SEND_SIGNAL: CLong = 424.toCLong()

public val SYS_IO_URING_SETUP: CLong = 425.toCLong()

public val SYS_IO_URING_ENTER: CLong = 426.toCLong()

public val SYS_IO_URING_REGISTER: CLong = 427.toCLong()

public val SYS_OPEN_TREE: CLong = 428.toCLong()

public val SYS_MOVE_MOUNT: CLong = 429.toCLong()

public val SYS_FSOPEN: CLong = 430.toCLong()

public val SYS_FSCONFIG: CLong = 431.toCLong()

public val SYS_FSMOUNT: CLong = 432.toCLong()

public val SYS_FSPICK: CLong = 433.toCLong()

public val SYS_PIDFD_OPEN: CLong = 434.toCLong()

public val SYS_CLONE3: CLong = 435.toCLong()

public val SYS_CLOSE_RANGE: CLong = 436.toCLong()

public val SYS_OPENAT2: CLong = 437.toCLong()

public val SYS_PIDFD_GETFD: CLong = 438.toCLong()

public val SYS_FACCESSAT2: CLong = 439.toCLong()

public val SYS_PROCESS_MADVISE: CLong = 440.toCLong()

public val SYS_EPOLL_PWAIT2: CLong = 441.toCLong()

public val SYS_MOUNT_SETATTR: CLong = 442.toCLong()

public val SYS_QUOTACTL_FD: CLong = 443.toCLong()

public val SYS_LANDLOCK_CREATE_RULESET: CLong = 444.toCLong()

public val SYS_LANDLOCK_ADD_RULE: CLong = 445.toCLong()

public val SYS_LANDLOCK_RESTRICT_SELF: CLong = 446.toCLong()

public val SYS_MEMFD_SECRET: CLong = 447.toCLong()

public val SYS_PROCESS_MRELEASE: CLong = 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 450.toCLong()

public val SYS_FCHMODAT2: CLong = 452.toCLong()

public val SYS_MSEAL: CLong = 462.toCLong()

public expect fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt
