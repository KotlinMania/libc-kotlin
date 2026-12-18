@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.loongarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.SigsetT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.StackT
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var pad1: DevT,
    public var stSize: OffT,
    public var stBlksize: io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.aarch64.BlksizeT,
    public var pad2: CInt,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var unused: MutableList<CInt>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, pad1, stSize, stBlksize, pad2, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, unused.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, __pad1: $pad1, st_size: $stSize, st_blksize: $stBlksize, __pad2: $pad2, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 56L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 60L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.stRdev)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 56L, value.stBlksize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 60L, value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class IpcPerm(
    public var key: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: CUint,
    public var seq: CInt,
    public var unused1: CUlong,
    public var unused2: CUlong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, uid, gid, cuid, cgid, mode, seq, unused1, unused2)

    override fun toString(): String = "ipc_perm { __key: $key, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq, __unused1: $unused1, __unused2: $unused2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("key", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 4L, 4L),
                            FieldSpec("unused1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("unused2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.key)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cgid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.mode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.seq)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class UserRegsStruct(
    public var regs: ULongArray,
    public var origA0: ULong,
    public var csrEra: ULong,
    public var csrBadv: ULong,
    public var reserved: ULongArray,
) {
    public open fun clone(): UserRegsStruct = UserRegsStruct(regs.copyOf(), origA0, csrEra, csrBadv, reserved.copyOf())

    override fun toString(): String = "user_regs_struct { regs: ${regs.asList()}, orig_a0: $origA0, csr_era: $csrEra, csr_badv: $csrBadv, reserved: ${reserved.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserRegsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserRegsStruct",
                    fields =
                        listOf(
                            FieldSpec("regs", 256L, 8L),
                            FieldSpec("origA0", 8L, 8L),
                            FieldSpec("csrEra", 8L, 8L),
                            FieldSpec("csrBadv", 8L, 8L),
                            FieldSpec("reserved", 80L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserRegsStruct(
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U64).readNative(addr + 264L),
                        (PrimitiveLayouts.U64).readNative(addr + 272L),
                        (PrimitiveArrayLayouts.uLongArray(10)).readNative(addr + 280L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.regs)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.origA0)
                    (PrimitiveLayouts.U64).writeNative(addr + 264L, value.csrEra)
                    (PrimitiveLayouts.U64).writeNative(addr + 272L, value.csrBadv)
                    (PrimitiveArrayLayouts.uLongArray(10)).writeNative(addr + 280L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserRegsStruct> = TYPE_LAYOUT
    }
}

public open class UserFpStruct(
    public var fpr: ULongArray,
    public var fcc: ULong,
    public var fcsr: UInt,
) {
    public open fun clone(): UserFpStruct = UserFpStruct(fpr.copyOf(), fcc, fcsr)

    override fun toString(): String = "user_fp_struct { fpr: ${fpr.asList()}, fcc: $fcc, fcsr: $fcsr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserFpStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserFpStruct",
                    fields =
                        listOf(
                            FieldSpec("fpr", 256L, 8L),
                            FieldSpec("fcc", 8L, 8L),
                            FieldSpec("fcsr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserFpStruct(
                        (PrimitiveArrayLayouts.uLongArray(32)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 256L),
                        (PrimitiveLayouts.U32).readNative(addr + 264L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(32)).writeNative(addr, value.fpr)
                    (PrimitiveLayouts.U64).writeNative(addr + 256L, value.fcc)
                    (PrimitiveLayouts.U32).writeNative(addr + 264L, value.fcsr)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserFpStruct> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    public var ucSigmask: SigsetT,
    ucMcontextCtorArg: McontextT,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack, ucSigmask, ucMcontext)

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_sigmask: $ucSigmask, uc_mcontext: $ucMcontext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucFlags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucStack", StackT.typeLayout().sizeBytes, StackT.typeLayout().alignBytes),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ucMcontext", McontextT.typeLayout().sizeBytes, McontextT.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags"), value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucSigmask: SigsetT,
            ucMcontext: McontextT,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucSigmask = ucSigmask,
                ucMcontextCtorArg = ucMcontext,
            )
    }
}

public open class McontextT(
    public var pc: CUlong,
    public var gregs: MutableList<CUlong>,
    public var flags: CUint,
    public var extcontext: MutableList<CUlong>,
) {
    public open fun clone(): McontextT = McontextT(pc, gregs.toMutableList(), flags, extcontext.toMutableList())

    override fun toString(): String = "mcontext_t { __pc: $pc, __gregs: $gregs, __flags: $flags, __extcontext: $extcontext }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("pc", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("gregs", ((32).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("extcontext", ((0).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 16L,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pc")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gregs")).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extcontext")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pc"), value.pc)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gregs"), value.gregs)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("flags"), value.flags)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("extcontext"), value.extcontext)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class CloneArgs(
    public var flags: CUlonglong,
    public var pidfd: CUlonglong,
    public var childTid: CUlonglong,
    public var parentTid: CUlonglong,
    public var exitSignal: CUlonglong,
    public var stack: CUlonglong,
    public var stackSize: CUlonglong,
    public var tls: CUlonglong,
    public var setTid: CUlonglong,
    public var setTidSize: CUlonglong,
    public var cgroup: CUlonglong,
) {
    public open fun clone(): CloneArgs = CloneArgs(flags, pidfd, childTid, parentTid, exitSignal, stack, stackSize, tls, setTid, setTidSize, cgroup)

    override fun toString(): String = "clone_args { flags: $flags, pidfd: $pidfd, child_tid: $childTid, parent_tid: $parentTid, exit_signal: $exitSignal, stack: $stack, stack_size: $stackSize, tls: $tls, set_tid: $setTid, set_tid_size: $setTidSize, cgroup: $cgroup }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CloneArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CloneArgs",
                    fields =
                        listOf(
                            FieldSpec("flags", 8L, 8L),
                            FieldSpec("pidfd", 8L, 8L),
                            FieldSpec("childTid", 8L, 8L),
                            FieldSpec("parentTid", 8L, 8L),
                            FieldSpec("exitSignal", 8L, 8L),
                            FieldSpec("stack", 8L, 8L),
                            FieldSpec("stackSize", 8L, 8L),
                            FieldSpec("tls", 8L, 8L),
                            FieldSpec("setTid", 8L, 8L),
                            FieldSpec("setTidSize", 8L, 8L),
                            FieldSpec("cgroup", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                    explicitAlign = 8L,
                ),
                { addr ->
                    CloneArgs(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 48L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 56L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 64L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 72L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 80L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.flags)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.pidfd)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 16L, value.childTid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 24L, value.parentTid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.exitSignal)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.stack)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 48L, value.stackSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 56L, value.tls)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 64L, value.setTid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 72L, value.setTidSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 80L, value.cgroup)
                },
            )

        public fun typeLayout(): StructTypeLayout<CloneArgs> = TYPE_LAYOUT
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4)) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4)): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = PrimitiveArrayLayouts.doubleArray(4)): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(4), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
