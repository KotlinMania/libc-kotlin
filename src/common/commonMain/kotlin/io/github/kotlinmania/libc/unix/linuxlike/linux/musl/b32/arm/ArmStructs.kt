package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.arm

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.MsglenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.MsgqnumT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.BlksizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.NlinkT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.SigsetT
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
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
    public var stDevPadding: CInt,
    public var stInoTruncated: CLong,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stRdevPadding: CInt,
    public var stSize: OffT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAtim32: CAnonymousTimespec32,
    public var stMtim32: CAnonymousTimespec32,
    public var stCtim32: CAnonymousTimespec32,
    public var stIno: InoT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var pad0: UInt,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var pad1: UInt,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var pad2: UInt,
) {
    public open fun clone(): Stat = Stat(stDev, stDevPadding, stInoTruncated, stMode, stNlink, stUid, stGid, stRdev, stRdevPadding, stSize, stBlksize, stBlocks, stAtim32, stMtim32, stCtim32, stIno, stAtime, stAtimeNsec, pad0, stMtime, stMtimeNsec, pad1, stCtime, stCtimeNsec, pad2)

    override fun toString(): String = "stat { st_dev: $stDev, __st_dev_padding: $stDevPadding, __st_ino_truncated: $stInoTruncated, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, __st_rdev_padding: $stRdevPadding, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, __st_atim32: $stAtim32, __st_mtim32: $stMtim32, __st_ctim32: $stCtim32, st_ino: $stIno, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, __pad0: $pad0, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, __pad1: $pad1, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stDevPadding", 4L, 4L),
                            FieldSpec("stInoTruncated", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stRdevPadding", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtim32", CAnonymousTimespec32.typeLayout().sizeBytes, CAnonymousTimespec32.typeLayout().alignBytes),
                            FieldSpec("stMtim32", CAnonymousTimespec32.typeLayout().sizeBytes, CAnonymousTimespec32.typeLayout().alignBytes),
                            FieldSpec("stCtim32", CAnonymousTimespec32.typeLayout().sizeBytes, CAnonymousTimespec32.typeLayout().alignBytes),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stInoTruncated")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdevPadding")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim32")),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim32")),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim32")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad0")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.stDevPadding)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stInoTruncated"), value.stInoTruncated)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdevPadding"), value.stRdevPadding)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtim32"), value.stAtim32)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtim32"), value.stMtim32)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtim32"), value.stCtim32)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno"), value.stIno)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad0"), value.pad0)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class CAnonymousTimespec32(
    public var tvSec: CLong,
    public var tvNsec: CLong,
) {
    public open fun clone(): CAnonymousTimespec32 = CAnonymousTimespec32(tvSec, tvNsec)

    override fun toString(): String = "__c_anonymous_timespec32 { __tv_sec: $tvSec, __tv_nsec: $tvNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousTimespec32> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousTimespec32",
                    fields =
                        listOf(
                            FieldSpec("tvSec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tvNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousTimespec32(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec"), value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec"), value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousTimespec32> = TYPE_LAYOUT
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssFlags: CInt,
    public var ssSize: SizeT,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssFlags, ssSize)

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_flags: $ssFlags, ss_size: $ssSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssFlags: CInt,
            ssSize: SizeT,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssFlags = ssFlags,
                ssSize = ssSize,
            )
    }
}

public open class IpcPerm(
    public var key: KeyT,
    public var ipcPermKey: KeyT,
    public var uid: UidT,
    public var gid: GidT,
    public var cuid: UidT,
    public var cgid: GidT,
    public var mode: ModeT,
    public var seq: CInt,
    public var unused1: CLong,
    public var unused2: CLong,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, ipcPermKey, uid, gid, cuid, cgid, mode, seq, unused1, unused2)

    override fun toString(): String = "ipc_perm { __key: $key, __ipc_perm_key: $ipcPermKey, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq, __unused1: $unused1, __unused2: $unused2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("key", 4L, 4L),
                            FieldSpec("ipcPermKey", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 4L, 4L),
                            FieldSpec("unused1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.key)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.ipcPermKey)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.seq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
    public var shmAtimeLo: CUlong,
    public var shmAtimeHi: CUlong,
    public var shmDtimeLo: CUlong,
    public var shmDtimeHi: CUlong,
    public var msgCtimeLo: CUlong,
    public var msgCtimeHi: CUlong,
    public var shmAtime: TimeT,
    public var unused1: CInt,
    public var shmDtime: TimeT,
    public var unused2: CInt,
    public var shmCtime: TimeT,
    public var unused3: CInt,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: CUlong,
    public var pad1: CUlong,
    public var pad2: CUlong,
    public var pad3: CUlong,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmAtimeLo, shmAtimeHi, shmDtimeLo, shmDtimeHi, msgCtimeLo, msgCtimeHi, shmAtime, unused1, shmDtime, unused2, shmCtime, unused3, shmCpid, shmLpid, shmNattch, pad1, pad2, pad3)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, __shm_atime_lo: $shmAtimeLo, __shm_atime_hi: $shmAtimeHi, __shm_dtime_lo: $shmDtimeLo, __shm_dtime_hi: $shmDtimeHi, __msg_ctime_lo: $msgCtimeLo, __msg_ctime_hi: $msgCtimeHi, shm_atime: $shmAtime, __unused1: $unused1, shm_dtime: $shmDtime, __unused2: $unused2, shm_ctime: $shmCtime, __unused3: $unused3, shm_cpid: $shmCpid, shm_lpid: $shmLpid, shm_nattch: $shmNattch, __pad1: $pad1, __pad2: $pad2, __pad3: $pad3 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("shmAtimeLo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmAtimeHi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmDtimeLo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmDtimeHi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgCtimeLo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgCtimeHi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("unused3", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtimeLo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtimeHi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtimeLo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtimeHi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeLo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeHi")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad3")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmPerm"), value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtimeLo"), value.shmAtimeLo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtimeHi"), value.shmAtimeHi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtimeLo"), value.shmDtimeLo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtimeHi"), value.shmDtimeHi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeLo"), value.msgCtimeLo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeHi"), value.msgCtimeHi)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmAtime"), value.shmAtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmDtime"), value.shmDtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCtime"), value.shmCtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmCpid"), value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmLpid"), value.shmLpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmNattch"), value.shmNattch)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad3"), value.pad3)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
    public var msgStimeLo: CUlong,
    public var msgStimeHi: CUlong,
    public var msgRtimeLo: CUlong,
    public var msgRtimeHi: CUlong,
    public var msgCtimeLo: CUlong,
    public var msgCtimeHi: CUlong,
    public var msgStime: TimeT,
    public var unused1: CInt,
    public var msgRtime: TimeT,
    public var unused2: CInt,
    public var msgCtime: TimeT,
    public var unused3: CInt,
    public var msgCbytes: CUlong,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var pad1: CUlong,
    public var pad2: CUlong,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm.clone(), msgStimeLo, msgStimeHi, msgRtimeLo, msgRtimeHi, msgCtimeLo, msgCtimeHi, msgStime, unused1, msgRtime, unused2, msgCtime, unused3, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, __msg_stime_lo: $msgStimeLo, __msg_stime_hi: $msgStimeHi, __msg_rtime_lo: $msgRtimeLo, __msg_rtime_hi: $msgRtimeHi, __msg_ctime_lo: $msgCtimeLo, __msg_ctime_hi: $msgCtimeHi, msg_stime: $msgStime, __unused1: $unused1, msg_rtime: $msgRtime, __unused2: $unused2, msg_ctime: $msgCtime, __unused3: $unused3, __msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, __pad1: $pad1, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("msgStimeLo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgStimeHi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgRtimeLo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgRtimeHi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgCtimeLo", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgCtimeHi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("unused3", 4L, 4L),
                            FieldSpec("msgCbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQnum", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgQbytes", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("pad1", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("pad2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStimeLo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStimeHi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtimeLo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtimeHi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeLo")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeHi")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStimeLo"), value.msgStimeLo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStimeHi"), value.msgStimeHi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtimeLo"), value.msgRtimeLo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtimeHi"), value.msgRtimeHi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeLo"), value.msgCtimeLo)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtimeHi"), value.msgCtimeHi)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class McontextT(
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
    public open fun clone(): McontextT = McontextT(trapNo, errorCode, oldmask, armR0, armR1, armR2, armR3, armR4, armR5, armR6, armR7, armR8, armR9, armR10, armFp, armIp, armSp, armLr, armPc, armCpsr, faultAddress)

    override fun toString(): String = "mcontext_t { trap_no: $trapNo, error_code: $errorCode, oldmask: $oldmask, arm_r0: $armR0, arm_r1: $armR1, arm_r2: $armR2, arm_r3: $armR3, arm_r4: $armR4, arm_r5: $armR5, arm_r6: $armR6, arm_r7: $armR7, arm_r8: $armR8, arm_r9: $armR9, arm_r10: $armR10, arm_fp: $armFp, arm_ip: $armIp, arm_sp: $armSp, arm_lr: $armLr, arm_pc: $armPc, arm_cpsr: $armCpsr, fault_address: $faultAddress }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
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
                    McontextT(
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

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmask: SigsetT,
    public var ucRegspace: MutableList<CUlonglong>,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack.clone(), ucMcontext.clone(), ucSigmask.clone(), ucRegspace.toMutableList())

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_mcontext: $ucMcontext, uc_sigmask: $ucSigmask, uc_regspace: $ucRegspace }"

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
                            FieldSpec("ucMcontext", McontextT.typeLayout().sizeBytes, McontextT.typeLayout().alignBytes),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ucRegspace", 512L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink")),
                        (StackT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack")),
                        (McontextT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext")),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucRegspace")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucFlags"), value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucLink"), value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucStack"), value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucMcontext"), value.ucMcontext)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucRegspace"), value.ucRegspace)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmask: SigsetT,
            ucRegspace: MutableList<CUlonglong>,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmask = ucSigmask,
                ucRegspace = ucRegspace,
            )
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<Pair<Long, Long>> = NativeHandleTypeLayout(),
) {
    public var priv: Pair<Long, Long>
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: Pair<Long, Long>, fieldLayout: TypeLayout<Pair<Long, Long>> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: Pair<Long, Long>, fieldLayout: TypeLayout<Pair<Long, Long>> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<Pair<Long, Long>> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)
    }
}
