// port-lint: source unix/linux_like/android/b32/arm.rs
package io.github.kotlinmania.libc.unix.linuxlike.android.b32.arm

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.linuxlike.android.StackT
import io.github.kotlinmania.libc.unix.linuxlike.android.b32.Sigset64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b32.SigsetT
import io.github.kotlinmania.libc.unix.linuxlike.android.syscall
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias WcharT = UInt

public typealias GregT = Int

public typealias McontextT = Sigcontext

public open class Sigcontext(
    public var trapNo: CUlong,
    public var errorCode: CUlong,
    public var oldmask: CUlong,
    public var armR0: CUlong,
    public var armR1: CUlong,
    public var armR2: CUlong,
    public var armR3: CUlong,
    public var armR4: CUlong,
    public var armR5: CUlong,
    public var armR6: CUlong,
    public var armR7: CUlong,
    public var armR8: CUlong,
    public var armR9: CUlong,
    public var armR10: CUlong,
    public var armFp: CUlong,
    public var armIp: CUlong,
    public var armSp: CUlong,
    public var armLr: CUlong,
    public var armPc: CUlong,
    public var armCpsr: CUlong,
    public var faultAddress: CUlong,
) {
    public open fun clone(): Sigcontext = Sigcontext(trapNo, errorCode, oldmask, armR0, armR1, armR2, armR3, armR4, armR5, armR6, armR7, armR8, armR9, armR10, armFp, armIp, armSp, armLr, armPc, armCpsr, faultAddress)

    override fun toString(): String = "sigcontext { trap_no: $trapNo, error_code: $errorCode, oldmask: $oldmask, arm_r0: $armR0, arm_r1: $armR1, arm_r2: $armR2, arm_r3: $armR3, arm_r4: $armR4, arm_r5: $armR5, arm_r6: $armR6, arm_r7: $armR7, arm_r8: $armR8, arm_r9: $armR9, arm_r10: $armR10, arm_fp: $armFp, arm_ip: $armIp, arm_sp: $armSp, arm_lr: $armLr, arm_pc: $armPc, arm_cpsr: $armCpsr, fault_address: $faultAddress }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigcontext> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigcontext",
                    fields =
                        listOf(
                            FieldSpec("trapNo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("errorCode", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("oldmask", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR0", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR4", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR5", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR6", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR7", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR8", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR9", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armR10", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armFp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armIp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armSp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armLr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armPc", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("armCpsr", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("faultAddress", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigcontext(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("trapNo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("oldmask")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR0")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR3")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR4")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR5")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR6")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR7")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR8")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR9")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR10")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armFp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armIp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armSp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armLr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armPc")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armCpsr")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("faultAddress")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("trapNo"), value.trapNo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode"), value.errorCode)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("oldmask"), value.oldmask)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR0"), value.armR0)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR1"), value.armR1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR2"), value.armR2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR3"), value.armR3)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR4"), value.armR4)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR5"), value.armR5)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR6"), value.armR6)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR7"), value.armR7)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR8"), value.armR8)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR9"), value.armR9)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armR10"), value.armR10)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armFp"), value.armFp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armIp"), value.armIp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armSp"), value.armSp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armLr"), value.armLr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armPc"), value.armPc)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("armCpsr"), value.armCpsr)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("faultAddress"), value.faultAddress)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigcontext> = TYPE_LAYOUT
    }
}

public open class CAnonymousUcSigmaskWithPadding(
    public var ucSigmask: SigsetT,
    // Android has a wrong (smaller) sigsetT on x86.
    public var paddingRtSigset: UInt,
) {
    public open fun clone(): CAnonymousUcSigmaskWithPadding = CAnonymousUcSigmaskWithPadding(ucSigmask, paddingRtSigset)

    override fun toString(): String = "__c_anonymous_uc_sigmask_with_padding { uc_sigmask: $ucSigmask, __padding_rt_sigset: $paddingRtSigset }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousUcSigmaskWithPadding> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousUcSigmaskWithPadding",
                    fields =
                        listOf(
                            FieldSpec("ucSigmask", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("paddingRtSigset", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousUcSigmaskWithPadding(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("paddingRtSigset")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("paddingRtSigset"), value.paddingRtSigset)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousUcSigmaskWithPadding> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmaskCAnonymousUnion: CAnonymousUcSigmask,
    // The kernel adds extra padding after ucSigmask to match
    // glibc sigsetT on ARM.
    public var padding: MutableList<CChar>,
    public var align: MutableList<CLonglong>,
    public var ucRegspace: MutableList<CUlong>,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack.clone(), ucMcontext.clone(), ucSigmaskCAnonymousUnion, padding.toMutableList(), align.toMutableList(), ucRegspace.toMutableList())

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_mcontext: $ucMcontext, uc_sigmask__c_anonymous_union: $ucSigmaskCAnonymousUnion, __padding: $padding, __align: $align, uc_regspace: $ucRegspace }"

    public companion object {
        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmaskCAnonymousUnion: CAnonymousUcSigmask,
            padding: MutableList<CChar>,
            align: MutableList<CLonglong>,
            ucRegspace: MutableList<CUlong>,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmaskCAnonymousUnion = ucSigmaskCAnonymousUnion,
                padding = padding,
                align = align,
                ucRegspace = ucRegspace,
            )
    }
}

public open class CAnonymousUcSigmask(
    public var ucSigmask: CAnonymousUcSigmaskWithPadding? = null,
    public var ucSigmask64: Sigset64T? = null,
) {
    public open fun eq(other: CAnonymousUcSigmask): Boolean = this.ucSigmask == other.ucSigmask

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.ucSigmask!!).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousUcSigmask -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousUcSigmask> =
            object : TypeLayout<CAnonymousUcSigmask> {
                override val alignBytes: Long = listOf((CAnonymousUcSigmaskWithPadding.typeLayout()).alignBytes, (Sigset64T.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CAnonymousUcSigmaskWithPadding.typeLayout()).sizeBytes, (Sigset64T.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousUcSigmask =
                    CAnonymousUcSigmask(ucSigmask = (CAnonymousUcSigmaskWithPadding.typeLayout()).readNative(addr), ucSigmask64 = (Sigset64T.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousUcSigmask) {
                    value.ucSigmask?.let { (CAnonymousUcSigmaskWithPadding.typeLayout()).writeNative(addr, it) }
                    value.ucSigmask64?.let { (Sigset64T.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public val O_DIRECT: CInt = 0x10000.toCInt()

public val O_DIRECTORY: CInt = 0x4000.toCInt()

public val O_NOFOLLOW: CInt = 0x8000.toCInt()

public val O_LARGEFILE: CInt = 131072.toCInt()

public val SYS_RESTART_SYSCALL: CLong = 0.toCLong()

public val SYS_EXIT: CLong = 1.toCLong()

public val SYS_FORK: CLong = 2.toCLong()

public val SYS_READ: CLong = 3.toCLong()

public val SYS_WRITE: CLong = 4.toCLong()

public val SYS_OPEN: CLong = 5.toCLong()

public val SYS_CLOSE: CLong = 6.toCLong()

public val SYS_CREAT: CLong = 8.toCLong()

public val SYS_LINK: CLong = 9.toCLong()

public val SYS_UNLINK: CLong = 10.toCLong()

public val SYS_EXECVE: CLong = 11.toCLong()

public val SYS_CHDIR: CLong = 12.toCLong()

public val SYS_MKNOD: CLong = 14.toCLong()

public val SYS_CHMOD: CLong = 15.toCLong()

public val SYS_LCHOWN: CLong = 16.toCLong()

public val SYS_LSEEK: CLong = 19.toCLong()

public val SYS_GETPID: CLong = 20.toCLong()

public val SYS_MOUNT: CLong = 21.toCLong()

public val SYS_SETUID: CLong = 23.toCLong()

public val SYS_GETUID: CLong = 24.toCLong()

public val SYS_PTRACE: CLong = 26.toCLong()

public val SYS_PAUSE: CLong = 29.toCLong()

public val SYS_ACCESS: CLong = 33.toCLong()

public val SYS_NICE: CLong = 34.toCLong()

public val SYS_SYNC: CLong = 36.toCLong()

public val SYS_KILL: CLong = 37.toCLong()

public val SYS_RENAME: CLong = 38.toCLong()

public val SYS_MKDIR: CLong = 39.toCLong()

public val SYS_RMDIR: CLong = 40.toCLong()

public val SYS_DUP: CLong = 41.toCLong()

public val SYS_PIPE: CLong = 42.toCLong()

public val SYS_TIMES: CLong = 43.toCLong()

public val SYS_BRK: CLong = 45.toCLong()

public val SYS_SETGID: CLong = 46.toCLong()

public val SYS_GETGID: CLong = 47.toCLong()

public val SYS_GETEUID: CLong = 49.toCLong()

public val SYS_GETEGID: CLong = 50.toCLong()

public val SYS_ACCT: CLong = 51.toCLong()

public val SYS_UMOUNT2: CLong = 52.toCLong()

public val SYS_IOCTL: CLong = 54.toCLong()

public val SYS_FCNTL: CLong = 55.toCLong()

public val SYS_SETPGID: CLong = 57.toCLong()

public val SYS_UMASK: CLong = 60.toCLong()

public val SYS_CHROOT: CLong = 61.toCLong()

public val SYS_USTAT: CLong = 62.toCLong()

public val SYS_DUP2: CLong = 63.toCLong()

public val SYS_GETPPID: CLong = 64.toCLong()

public val SYS_GETPGRP: CLong = 65.toCLong()

public val SYS_SETSID: CLong = 66.toCLong()

public val SYS_SIGACTION: CLong = 67.toCLong()

public val SYS_SETREUID: CLong = 70.toCLong()

public val SYS_SETREGID: CLong = 71.toCLong()

public val SYS_SIGSUSPEND: CLong = 72.toCLong()

public val SYS_SIGPENDING: CLong = 73.toCLong()

public val SYS_SETHOSTNAME: CLong = 74.toCLong()

public val SYS_SETRLIMIT: CLong = 75.toCLong()

public val SYS_GETRUSAGE: CLong = 77.toCLong()

public val SYS_GETTIMEOFDAY: CLong = 78.toCLong()

public val SYS_SETTIMEOFDAY: CLong = 79.toCLong()

public val SYS_GETGROUPS: CLong = 80.toCLong()

public val SYS_SETGROUPS: CLong = 81.toCLong()

public val SYS_SYMLINK: CLong = 83.toCLong()

public val SYS_READLINK: CLong = 85.toCLong()

public val SYS_USELIB: CLong = 86.toCLong()

public val SYS_SWAPON: CLong = 87.toCLong()

public val SYS_REBOOT: CLong = 88.toCLong()

public val SYS_MUNMAP: CLong = 91.toCLong()

public val SYS_TRUNCATE: CLong = 92.toCLong()

public val SYS_FTRUNCATE: CLong = 93.toCLong()

public val SYS_FCHMOD: CLong = 94.toCLong()

public val SYS_FCHOWN: CLong = 95.toCLong()

public val SYS_GETPRIORITY: CLong = 96.toCLong()

public val SYS_SETPRIORITY: CLong = 97.toCLong()

public val SYS_STATFS: CLong = 99.toCLong()

public val SYS_FSTATFS: CLong = 100.toCLong()

public val SYS_SYSLOG: CLong = 103.toCLong()

public val SYS_SETITIMER: CLong = 104.toCLong()

public val SYS_GETITIMER: CLong = 105.toCLong()

public val SYS_STAT: CLong = 106.toCLong()

public val SYS_LSTAT: CLong = 107.toCLong()

public val SYS_FSTAT: CLong = 108.toCLong()

public val SYS_VHANGUP: CLong = 111.toCLong()

public val SYS_WAIT4: CLong = 114.toCLong()

public val SYS_SWAPOFF: CLong = 115.toCLong()

public val SYS_SYSINFO: CLong = 116.toCLong()

public val SYS_FSYNC: CLong = 118.toCLong()

public val SYS_SIGRETURN: CLong = 119.toCLong()

public val SYS_CLONE: CLong = 120.toCLong()

public val SYS_SETDOMAINNAME: CLong = 121.toCLong()

public val SYS_UNAME: CLong = 122.toCLong()

public val SYS_ADJTIMEX: CLong = 124.toCLong()

public val SYS_MPROTECT: CLong = 125.toCLong()

public val SYS_SIGPROCMASK: CLong = 126.toCLong()

public val SYS_INIT_MODULE: CLong = 128.toCLong()

public val SYS_DELETE_MODULE: CLong = 129.toCLong()

public val SYS_QUOTACTL: CLong = 131.toCLong()

public val SYS_GETPGID: CLong = 132.toCLong()

public val SYS_FCHDIR: CLong = 133.toCLong()

public val SYS_BDFLUSH: CLong = 134.toCLong()

public val SYS_SYSFS: CLong = 135.toCLong()

public val SYS_PERSONALITY: CLong = 136.toCLong()

public val SYS_SETFSUID: CLong = 138.toCLong()

public val SYS_SETFSGID: CLong = 139.toCLong()

public val SYS_GETDENTS: CLong = 141.toCLong()

public val SYS_FLOCK: CLong = 143.toCLong()

public val SYS_MSYNC: CLong = 144.toCLong()

public val SYS_READV: CLong = 145.toCLong()

public val SYS_WRITEV: CLong = 146.toCLong()

public val SYS_GETSID: CLong = 147.toCLong()

public val SYS_FDATASYNC: CLong = 148.toCLong()

public val SYS_MLOCK: CLong = 150.toCLong()

public val SYS_MUNLOCK: CLong = 151.toCLong()

public val SYS_MLOCKALL: CLong = 152.toCLong()

public val SYS_MUNLOCKALL: CLong = 153.toCLong()

public val SYS_SCHED_SETPARAM: CLong = 154.toCLong()

public val SYS_SCHED_GETPARAM: CLong = 155.toCLong()

public val SYS_SCHED_SETSCHEDULER: CLong = 156.toCLong()

public val SYS_SCHED_GETSCHEDULER: CLong = 157.toCLong()

public val SYS_SCHED_YIELD: CLong = 158.toCLong()

public val SYS_SCHED_GET_PRIORITY_MAX: CLong = 159.toCLong()

public val SYS_SCHED_GET_PRIORITY_MIN: CLong = 160.toCLong()

public val SYS_SCHED_RR_GET_INTERVAL: CLong = 161.toCLong()

public val SYS_NANOSLEEP: CLong = 162.toCLong()

public val SYS_MREMAP: CLong = 163.toCLong()

public val SYS_SETRESUID: CLong = 164.toCLong()

public val SYS_GETRESUID: CLong = 165.toCLong()

public val SYS_POLL: CLong = 168.toCLong()

public val SYS_NFSSERVCTL: CLong = 169.toCLong()

public val SYS_SETRESGID: CLong = 170.toCLong()

public val SYS_GETRESGID: CLong = 171.toCLong()

public val SYS_PRCTL: CLong = 172.toCLong()

public val SYS_RT_SIGRETURN: CLong = 173.toCLong()

public val SYS_RT_SIGACTION: CLong = 174.toCLong()

public val SYS_RT_SIGPROCMASK: CLong = 175.toCLong()

public val SYS_RT_SIGPENDING: CLong = 176.toCLong()

public val SYS_RT_SIGTIMEDWAIT: CLong = 177.toCLong()

public val SYS_RT_SIGQUEUEINFO: CLong = 178.toCLong()

public val SYS_RT_SIGSUSPEND: CLong = 179.toCLong()

public val SYS_PREAD64: CLong = 180.toCLong()

public val SYS_PWRITE64: CLong = 181.toCLong()

public val SYS_CHOWN: CLong = 182.toCLong()

public val SYS_GETCWD: CLong = 183.toCLong()

public val SYS_CAPGET: CLong = 184.toCLong()

public val SYS_CAPSET: CLong = 185.toCLong()

public val SYS_SIGALTSTACK: CLong = 186.toCLong()

public val SYS_SENDFILE: CLong = 187.toCLong()

public val SYS_VFORK: CLong = 190.toCLong()

public val SYS_UGETRLIMIT: CLong = 191.toCLong()

public val SYS_MMAP2: CLong = 192.toCLong()

public val SYS_TRUNCATE64: CLong = 193.toCLong()

public val SYS_FTRUNCATE64: CLong = 194.toCLong()

public val SYS_STAT64: CLong = 195.toCLong()

public val SYS_LSTAT64: CLong = 196.toCLong()

public val SYS_FSTAT64: CLong = 197.toCLong()

public val SYS_LCHOWN32: CLong = 198.toCLong()

public val SYS_GETUID32: CLong = 199.toCLong()

public val SYS_GETGID32: CLong = 200.toCLong()

public val SYS_GETEUID32: CLong = 201.toCLong()

public val SYS_GETEGID32: CLong = 202.toCLong()

public val SYS_SETREUID32: CLong = 203.toCLong()

public val SYS_SETREGID32: CLong = 204.toCLong()

public val SYS_GETGROUPS32: CLong = 205.toCLong()

public val SYS_SETGROUPS32: CLong = 206.toCLong()

public val SYS_FCHOWN32: CLong = 207.toCLong()

public val SYS_SETRESUID32: CLong = 208.toCLong()

public val SYS_GETRESUID32: CLong = 209.toCLong()

public val SYS_SETRESGID32: CLong = 210.toCLong()

public val SYS_GETRESGID32: CLong = 211.toCLong()

public val SYS_CHOWN32: CLong = 212.toCLong()

public val SYS_SETUID32: CLong = 213.toCLong()

public val SYS_SETGID32: CLong = 214.toCLong()

public val SYS_SETFSUID32: CLong = 215.toCLong()

public val SYS_SETFSGID32: CLong = 216.toCLong()

public val SYS_GETDENTS64: CLong = 217.toCLong()

public val SYS_PIVOT_ROOT: CLong = 218.toCLong()

public val SYS_MINCORE: CLong = 219.toCLong()

public val SYS_MADVISE: CLong = 220.toCLong()

public val SYS_FCNTL64: CLong = 221.toCLong()

public val SYS_GETTID: CLong = 224.toCLong()

public val SYS_READAHEAD: CLong = 225.toCLong()

public val SYS_SETXATTR: CLong = 226.toCLong()

public val SYS_LSETXATTR: CLong = 227.toCLong()

public val SYS_FSETXATTR: CLong = 228.toCLong()

public val SYS_GETXATTR: CLong = 229.toCLong()

public val SYS_LGETXATTR: CLong = 230.toCLong()

public val SYS_FGETXATTR: CLong = 231.toCLong()

public val SYS_LISTXATTR: CLong = 232.toCLong()

public val SYS_LLISTXATTR: CLong = 233.toCLong()

public val SYS_FLISTXATTR: CLong = 234.toCLong()

public val SYS_REMOVEXATTR: CLong = 235.toCLong()

public val SYS_LREMOVEXATTR: CLong = 236.toCLong()

public val SYS_FREMOVEXATTR: CLong = 237.toCLong()

public val SYS_TKILL: CLong = 238.toCLong()

public val SYS_SENDFILE64: CLong = 239.toCLong()

public val SYS_FUTEX: CLong = 240.toCLong()

public val SYS_SCHED_SETAFFINITY: CLong = 241.toCLong()

public val SYS_SCHED_GETAFFINITY: CLong = 242.toCLong()

public val SYS_IO_SETUP: CLong = 243.toCLong()

public val SYS_IO_DESTROY: CLong = 244.toCLong()

public val SYS_IO_GETEVENTS: CLong = 245.toCLong()

public val SYS_IO_SUBMIT: CLong = 246.toCLong()

public val SYS_IO_CANCEL: CLong = 247.toCLong()

public val SYS_EXIT_GROUP: CLong = 248.toCLong()

public val SYS_LOOKUP_DCOOKIE: CLong = 249.toCLong()

public val SYS_EPOLL_CREATE: CLong = 250.toCLong()

public val SYS_EPOLL_CTL: CLong = 251.toCLong()

public val SYS_EPOLL_WAIT: CLong = 252.toCLong()

public val SYS_REMAP_FILE_PAGES: CLong = 253.toCLong()

public val SYS_SET_TID_ADDRESS: CLong = 256.toCLong()

public val SYS_TIMER_CREATE: CLong = 257.toCLong()

public val SYS_TIMER_SETTIME: CLong = 258.toCLong()

public val SYS_TIMER_GETTIME: CLong = 259.toCLong()

public val SYS_TIMER_GETOVERRUN: CLong = 260.toCLong()

public val SYS_TIMER_DELETE: CLong = 261.toCLong()

public val SYS_CLOCK_SETTIME: CLong = 262.toCLong()

public val SYS_CLOCK_GETTIME: CLong = 263.toCLong()

public val SYS_CLOCK_GETRES: CLong = 264.toCLong()

public val SYS_CLOCK_NANOSLEEP: CLong = 265.toCLong()

public val SYS_STATFS64: CLong = 266.toCLong()

public val SYS_FSTATFS64: CLong = 267.toCLong()

public val SYS_TGKILL: CLong = 268.toCLong()

public val SYS_UTIMES: CLong = 269.toCLong()

public val SYS_ARM_FADVISE64_64: CLong = 270.toCLong()

public val SYS_PCICONFIG_IOBASE: CLong = 271.toCLong()

public val SYS_PCICONFIG_READ: CLong = 272.toCLong()

public val SYS_PCICONFIG_WRITE: CLong = 273.toCLong()

public val SYS_MQ_OPEN: CLong = 274.toCLong()

public val SYS_MQ_UNLINK: CLong = 275.toCLong()

public val SYS_MQ_TIMEDSEND: CLong = 276.toCLong()

public val SYS_MQ_TIMEDRECEIVE: CLong = 277.toCLong()

public val SYS_MQ_NOTIFY: CLong = 278.toCLong()

public val SYS_MQ_GETSETATTR: CLong = 279.toCLong()

public val SYS_WAITID: CLong = 280.toCLong()

public val SYS_SOCKET: CLong = 281.toCLong()

public val SYS_BIND: CLong = 282.toCLong()

public val SYS_CONNECT: CLong = 283.toCLong()

public val SYS_LISTEN: CLong = 284.toCLong()

public val SYS_ACCEPT: CLong = 285.toCLong()

public val SYS_GETSOCKNAME: CLong = 286.toCLong()

public val SYS_GETPEERNAME: CLong = 287.toCLong()

public val SYS_SOCKETPAIR: CLong = 288.toCLong()

public val SYS_SEND: CLong = 289.toCLong()

public val SYS_SENDTO: CLong = 290.toCLong()

public val SYS_RECV: CLong = 291.toCLong()

public val SYS_RECVFROM: CLong = 292.toCLong()

public val SYS_SHUTDOWN: CLong = 293.toCLong()

public val SYS_SETSOCKOPT: CLong = 294.toCLong()

public val SYS_GETSOCKOPT: CLong = 295.toCLong()

public val SYS_SENDMSG: CLong = 296.toCLong()

public val SYS_RECVMSG: CLong = 297.toCLong()

public val SYS_SEMOP: CLong = 298.toCLong()

public val SYS_SEMGET: CLong = 299.toCLong()

public val SYS_SEMCTL: CLong = 300.toCLong()

public val SYS_MSGSND: CLong = 301.toCLong()

public val SYS_MSGRCV: CLong = 302.toCLong()

public val SYS_MSGGET: CLong = 303.toCLong()

public val SYS_MSGCTL: CLong = 304.toCLong()

public val SYS_SHMAT: CLong = 305.toCLong()

public val SYS_SHMDT: CLong = 306.toCLong()

public val SYS_SHMGET: CLong = 307.toCLong()

public val SYS_SHMCTL: CLong = 308.toCLong()

public val SYS_ADD_KEY: CLong = 309.toCLong()

public val SYS_REQUEST_KEY: CLong = 310.toCLong()

public val SYS_KEYCTL: CLong = 311.toCLong()

public val SYS_SEMTIMEDOP: CLong = 312.toCLong()

public val SYS_VSERVER: CLong = 313.toCLong()

public val SYS_IOPRIO_SET: CLong = 314.toCLong()

public val SYS_IOPRIO_GET: CLong = 315.toCLong()

public val SYS_INOTIFY_INIT: CLong = 316.toCLong()

public val SYS_INOTIFY_ADD_WATCH: CLong = 317.toCLong()

public val SYS_INOTIFY_RM_WATCH: CLong = 318.toCLong()

public val SYS_MBIND: CLong = 319.toCLong()

public val SYS_GET_MEMPOLICY: CLong = 320.toCLong()

public val SYS_SET_MEMPOLICY: CLong = 321.toCLong()

public val SYS_OPENAT: CLong = 322.toCLong()

public val SYS_MKDIRAT: CLong = 323.toCLong()

public val SYS_MKNODAT: CLong = 324.toCLong()

public val SYS_FCHOWNAT: CLong = 325.toCLong()

public val SYS_FUTIMESAT: CLong = 326.toCLong()

public val SYS_FSTATAT64: CLong = 327.toCLong()

public val SYS_UNLINKAT: CLong = 328.toCLong()

public val SYS_RENAMEAT: CLong = 329.toCLong()

public val SYS_LINKAT: CLong = 330.toCLong()

public val SYS_SYMLINKAT: CLong = 331.toCLong()

public val SYS_READLINKAT: CLong = 332.toCLong()

public val SYS_FCHMODAT: CLong = 333.toCLong()

public val SYS_FACCESSAT: CLong = 334.toCLong()

public val SYS_PSELECT6: CLong = 335.toCLong()

public val SYS_PPOLL: CLong = 336.toCLong()

public val SYS_UNSHARE: CLong = 337.toCLong()

public val SYS_SET_ROBUST_LIST: CLong = 338.toCLong()

public val SYS_GET_ROBUST_LIST: CLong = 339.toCLong()

public val SYS_SPLICE: CLong = 340.toCLong()

public val SYS_ARM_SYNC_FILE_RANGE: CLong = 341.toCLong()

public val SYS_TEE: CLong = 342.toCLong()

public val SYS_VMSPLICE: CLong = 343.toCLong()

public val SYS_MOVE_PAGES: CLong = 344.toCLong()

public val SYS_GETCPU: CLong = 345.toCLong()

public val SYS_EPOLL_PWAIT: CLong = 346.toCLong()

public val SYS_KEXEC_LOAD: CLong = 347.toCLong()

public val SYS_UTIMENSAT: CLong = 348.toCLong()

public val SYS_SIGNALFD: CLong = 349.toCLong()

public val SYS_TIMERFD_CREATE: CLong = 350.toCLong()

public val SYS_EVENTFD: CLong = 351.toCLong()

public val SYS_FALLOCATE: CLong = 352.toCLong()

public val SYS_TIMERFD_SETTIME: CLong = 353.toCLong()

public val SYS_TIMERFD_GETTIME: CLong = 354.toCLong()

public val SYS_SIGNALFD4: CLong = 355.toCLong()

public val SYS_EVENTFD2: CLong = 356.toCLong()

public val SYS_EPOLL_CREATE1: CLong = 357.toCLong()

public val SYS_DUP3: CLong = 358.toCLong()

public val SYS_PIPE2: CLong = 359.toCLong()

public val SYS_INOTIFY_INIT1: CLong = 360.toCLong()

public val SYS_PREADV: CLong = 361.toCLong()

public val SYS_PWRITEV: CLong = 362.toCLong()

public val SYS_RT_TGSIGQUEUEINFO: CLong = 363.toCLong()

public val SYS_PERF_EVENT_OPEN: CLong = 364.toCLong()

public val SYS_RECVMMSG: CLong = 365.toCLong()

public val SYS_ACCEPT4: CLong = 366.toCLong()

public val SYS_FANOTIFY_INIT: CLong = 367.toCLong()

public val SYS_FANOTIFY_MARK: CLong = 368.toCLong()

public val SYS_PRLIMIT64: CLong = 369.toCLong()

public val SYS_NAME_TO_HANDLE_AT: CLong = 370.toCLong()

public val SYS_OPEN_BY_HANDLE_AT: CLong = 371.toCLong()

public val SYS_CLOCK_ADJTIME: CLong = 372.toCLong()

public val SYS_SYNCFS: CLong = 373.toCLong()

public val SYS_SENDMMSG: CLong = 374.toCLong()

public val SYS_SETNS: CLong = 375.toCLong()

public val SYS_PROCESS_VM_READV: CLong = 376.toCLong()

public val SYS_PROCESS_VM_WRITEV: CLong = 377.toCLong()

public val SYS_KCMP: CLong = 378.toCLong()

public val SYS_FINIT_MODULE: CLong = 379.toCLong()

public val SYS_SCHED_SETATTR: CLong = 380.toCLong()

public val SYS_SCHED_GETATTR: CLong = 381.toCLong()

public val SYS_RENAMEAT2: CLong = 382.toCLong()

public val SYS_SECCOMP: CLong = 383.toCLong()

public val SYS_GETRANDOM: CLong = 384.toCLong()

public val SYS_MEMFD_CREATE: CLong = 385.toCLong()

public val SYS_BPF: CLong = 386.toCLong()

public val SYS_EXECVEAT: CLong = 387.toCLong()

public val SYS_USERFAULTFD: CLong = 388.toCLong()

public val SYS_MEMBARRIER: CLong = 389.toCLong()

public val SYS_MLOCK2: CLong = 390.toCLong()

public val SYS_COPY_FILE_RANGE: CLong = 391.toCLong()

public val SYS_PREADV2: CLong = 392.toCLong()

public val SYS_PWRITEV2: CLong = 393.toCLong()

public val SYS_PKEY_MPROTECT: CLong = 394.toCLong()

public val SYS_PKEY_ALLOC: CLong = 395.toCLong()

public val SYS_PKEY_FREE: CLong = 396.toCLong()

public val SYS_STATX: CLong = 397.toCLong()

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

public val SYS_PROCESS_MRELEASE: CLong = 448.toCLong()

public val SYS_FUTEX_WAITV: CLong = 449.toCLong()

public val SYS_SET_MEMPOLICY_HOME_NODE: CLong = 450.toCLong()

// offsets in mcontextT.gregs from sys/ucontext.h
public val REG_R0: CInt = 0.toCInt()

public val REG_R1: CInt = 1.toCInt()

public val REG_R2: CInt = 2.toCInt()

public val REG_R3: CInt = 3.toCInt()

public val REG_R4: CInt = 4.toCInt()

public val REG_R5: CInt = 5.toCInt()

public val REG_R6: CInt = 6.toCInt()

public val REG_R7: CInt = 7.toCInt()

public val REG_R8: CInt = 8.toCInt()

public val REG_R9: CInt = 9.toCInt()

public val REG_R10: CInt = 10.toCInt()

public val REG_R11: CInt = 11.toCInt()

public val REG_R12: CInt = 12.toCInt()

public val REG_R13: CInt = 13.toCInt()

public val REG_R14: CInt = 14.toCInt()

public val REG_R15: CInt = 15.toCInt()

public val NGREG: CInt = 18.toCInt()

// From NDK's asm/auxvec.h
public val AT_SYSINFO_EHDR: CUlong = 33u.toCUlong()

public fun accept4(fd: CInt, addr: MutPtr, len: MutPtr, flg: CInt): CInt = syscall(SYS_ACCEPT4, fd.toLong(), addr.rawAddress, len.rawAddress, flg.toLong()).toLong().toCInt()
