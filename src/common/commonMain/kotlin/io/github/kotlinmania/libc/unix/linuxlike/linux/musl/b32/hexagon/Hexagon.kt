// port-lint: source unix/linux_like/linux/musl/b32/hexagon.rs
package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.hexagon

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.MsglenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.MsgqnumT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.BlksizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public typealias WcharT = UInt

public typealias Stat64 = Stat

public open class Stat(
    public var stDev: DevT,
    public var stIno: CUlonglong,
    public var stMode: CUint,
    public var stNlink: CUint,
    public var stUid: CUint,
    public var stGid: CUint,
    public var stRdev: CUlonglong,
    public var stRdevPadding: CUlong,
    public var stSize: CLonglong,
    public var stBlksize: BlksizeT,
    public var stBlksizePadding: CInt,
    public var stBlocks: BlkcntT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var pad0: UInt,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var pad1: UInt,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var pad2: UInt,
    public var unused: MutableList<CInt>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stRdevPadding, stSize, stBlksize, stBlksizePadding, stBlocks, stAtime, stAtimeNsec, pad0, stMtime, stMtimeNsec, pad1, stCtime, stCtimeNsec, pad2, unused.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, __st_rdev_padding: $stRdevPadding, st_size: $stSize, st_blksize: $stBlksize, __st_blksize_padding: $stBlksizePadding, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, __pad0: $pad0, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, __pad1: $pad1, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __pad2: $pad2, __unused: $unused }"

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
                            FieldSpec("stRdevPadding", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlksizePadding", 4L, 4L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("unused", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdevPadding")),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksizePadding")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad0")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.stIno)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 16L, value.stMode)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.stNlink)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 24L, value.stUid)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 28L, value.stGid)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.stRdev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdevPadding"), value.stRdevPadding)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksizePadding"), value.stBlksizePadding)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad0"), value.pad0)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad1"), value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("pad2"), value.pad2)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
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
    public var seq: CUshort,
) {
    public open fun clone(): IpcPerm = IpcPerm(key, ipcPermKey, uid, gid, cuid, cgid, mode, seq)

    override fun toString(): String = "ipc_perm { __key: $key, __ipc_perm_key: $ipcPermKey, uid: $uid, gid: $gid, cuid: $cuid, cgid: $cgid, mode: $mode, __seq: $seq }"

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
                            FieldSpec("seq", 2L, 2L),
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
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 28L),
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
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 28L, value.seq)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}

public open class ShmidDs(
    public var shmPerm: IpcPerm,
    public var shmSegsz: SizeT,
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
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm.clone(), shmSegsz, shmAtime, unused1, shmDtime, unused2, shmCtime, unused3, shmCpid, shmLpid, shmNattch, pad1, pad2)

    override fun toString(): String = "shmid_ds { shm_perm: $shmPerm, shm_segsz: $shmSegsz, shm_atime: $shmAtime, __unused1: $unused1, shm_dtime: $shmDtime, __unused2: $unused2, shm_ctime: $shmCtime, __unused3: $unused3, shm_cpid: $shmCpid, shm_lpid: $shmLpid, shm_nattch: $shmNattch, __pad1: $pad1, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 32L, 4L),
                            FieldSpec("shmSegsz", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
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
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz")),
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
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shmSegsz"), value.shmSegsz)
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
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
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
    public open fun clone(): MsqidDs = MsqidDs(msgPerm.clone(), msgStime, unused1, msgRtime, unused2, msgCtime, unused3, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, msg_stime: $msgStime, __unused1: $unused1, msg_rtime: $msgRtime, __unused2: $unused2, msg_ctime: $msgCtime, __unused3: $unused3, __msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, __pad1: $pad1, __pad2: $pad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", 32L, 4L),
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
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 72L),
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
                    (IpcPerm.typeLayout()).writeNative(addr, value.msgPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.msgStime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 40L, value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.msgRtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 56L, value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.msgCtime)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 72L, value.unused3)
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

public val AF_FILE: CInt = 1.toCInt()

public val AF_KCM: CInt = 41.toCInt()

public val AF_MAX: CInt = 43.toCInt()

public val AF_QIPCRTR: CInt = 42.toCInt()

public val EADDRINUSE: CInt = 98.toCInt()

public val EADDRNOTAVAIL: CInt = 99.toCInt()

public val EAFNOSUPPORT: CInt = 97.toCInt()

public val EALREADY: CInt = 114.toCInt()

public val EBADE: CInt = 52.toCInt()

public val EBADMSG: CInt = 74.toCInt()

public val EBADR: CInt = 53.toCInt()

public val EBADRQC: CInt = 56.toCInt()

public val EBADSLT: CInt = 57.toCInt()

public val ECANCELED: CInt = 125.toCInt()

public val ECHRNG: CInt = 44.toCInt()

public val ECONNABORTED: CInt = 103.toCInt()

public val ECONNREFUSED: CInt = 111.toCInt()

public val ECONNRESET: CInt = 104.toCInt()

public val EDEADLK: CInt = 35.toCInt()

public val EDEADLOCK: CInt = 35.toCInt()

public val EDESTADDRREQ: CInt = 89.toCInt()

public val EDQUOT: CInt = 122.toCInt()

public val EHOSTDOWN: CInt = 112.toCInt()

public val EHOSTUNREACH: CInt = 113.toCInt()

public val EHWPOISON: CInt = 133.toCInt()

public val EIDRM: CInt = 43.toCInt()

public val EILSEQ: CInt = 84.toCInt()

public val EINPROGRESS: CInt = 115.toCInt()

public val EISCONN: CInt = 106.toCInt()

public val EISNAM: CInt = 120.toCInt()

public val EKEYEXPIRED: CInt = 127.toCInt()

public val EKEYREJECTED: CInt = 129.toCInt()

public val EKEYREVOKED: CInt = 128.toCInt()

public val EL2HLT: CInt = 51.toCInt()

public val EL2NSYNC: CInt = 45.toCInt()

public val EL3HLT: CInt = 46.toCInt()

public val EL3RST: CInt = 47.toCInt()

public val ELIBACC: CInt = 79.toCInt()

public val ELIBBAD: CInt = 80.toCInt()

public val ELIBEXEC: CInt = 83.toCInt()

public val ELIBMAX: CInt = 82.toCInt()

public val ELIBSCN: CInt = 81.toCInt()

public val ELNRNG: CInt = 48.toCInt()

public val ELOOP: CInt = 40.toCInt()

public val EMEDIUMTYPE: CInt = 124.toCInt()

public val EMSGSIZE: CInt = 90.toCInt()

public val EMULTIHOP: CInt = 72.toCInt()

public val ENAMETOOLONG: CInt = 36.toCInt()

public val ENAVAIL: CInt = 119.toCInt()

public val ENETDOWN: CInt = 100.toCInt()

public val ENETRESET: CInt = 102.toCInt()

public val ENETUNREACH: CInt = 101.toCInt()

public val ENOANO: CInt = 55.toCInt()

public val ENOBUFS: CInt = 105.toCInt()

public val ENOCSI: CInt = 50.toCInt()

public val ENOKEY: CInt = 126.toCInt()

public val ENOLCK: CInt = 37.toCInt()

public val ENOMEDIUM: CInt = 123.toCInt()

public val ENOMSG: CInt = 42.toCInt()

public val ENOPROTOOPT: CInt = 92.toCInt()

public val ENOSYS: CInt = 38.toCInt()

public val ENOTCONN: CInt = 107.toCInt()

public val ENOTEMPTY: CInt = 39.toCInt()

public val ENOTNAM: CInt = 118.toCInt()

public val ENOTRECOVERABLE: CInt = 131.toCInt()

public val ENOTSOCK: CInt = 88.toCInt()

public val ENOTSUP: CInt = 95.toCInt()

public val ENOTUNIQ: CInt = 76.toCInt()

public val EOPNOTSUPP: CInt = 95.toCInt()

public val EOVERFLOW: CInt = 75.toCInt()

public val EOWNERDEAD: CInt = 130.toCInt()

public val EPFNOSUPPORT: CInt = 96.toCInt()

public val EREMCHG: CInt = 78.toCInt()

public val ERESTART: CInt = 85.toCInt()

public val ERFKILL: CInt = 132.toCInt()

public val ESHUTDOWN: CInt = 108.toCInt()

public val ESOCKTNOSUPPORT: CInt = 94.toCInt()

public val ESTALE: CInt = 116.toCInt()

public val ESTRPIPE: CInt = 86.toCInt()

public val ETOOMANYREFS: CInt = 109.toCInt()

public val ETIMEDOUT: CInt = 110.toCInt()

public val EUCLEAN: CInt = 117.toCInt()

public val EUNATCH: CInt = 49.toCInt()

public val EUSERS: CInt = 87.toCInt()

public val EXFULL: CInt = 54.toCInt()

public val EXTPROC: CInt = 65536.toCInt()

public val F_EXLCK: CInt = 4.toCInt()

public val F_GETLK: CInt = 12.toCInt()

public val F_GETOWN: CInt = 9.toCInt()

public val F_GETOWNER_UIDS: CInt = 17.toCInt()

public val F_GETOWN_EX: CInt = 16.toCInt()

public val F_GETSIG: CInt = 11.toCInt()

public val F_LINUX_SPECIFIC_BASE: CInt = 1024.toCInt()

public val FLUSHO: CInt = 4096.toCInt()

public val F_OWNER_PGRP: CInt = 2.toCInt()

public val F_OWNER_PID: CInt = 1.toCInt()

public val F_OWNER_TID: CInt = 0.toCInt()

public val F_SETLK: CInt = 13.toCInt()

public val F_SETLKW: CInt = 14.toCInt()

public val F_SETOWN: CInt = 8.toCInt()

public val F_SETOWN_EX: CInt = 15.toCInt()

public val F_SETSIG: CInt = 10.toCInt()

public val F_SHLCK: CInt = 8.toCInt()

public val IEXTEN: CInt = 32768.toCInt()

public val MAP_ANON: CInt = 32.toCInt()

public val MAP_DENYWRITE: CInt = 2048.toCInt()

public val MAP_EXECUTABLE: CInt = 4096.toCInt()

public val MAP_GROWSDOWN: CInt = 256.toCInt()

public val MAP_HUGETLB: CInt = 262144.toCInt()

public val MAP_LOCKED: CInt = 8192.toCInt()

public val MAP_NONBLOCK: CInt = 65536.toCInt()

public val MAP_NORESERVE: CInt = 16384.toCInt()

public val MAP_POPULATE: CInt = 32768.toCInt()

public val MAP_STACK: CInt = 131072.toCInt()

public val MAP_UNINITIALIZED: CInt = 0.toCInt()

public val O_APPEND: CInt = 1024.toCInt()

public val O_ASYNC: CInt = 8192.toCInt()

public val O_CREAT: CInt = 64.toCInt()

public val O_DIRECT: CInt = 16384.toCInt()

public val O_DIRECTORY: CInt = 65536.toCInt()

public val O_DSYNC: CInt = 4096.toCInt()

public val O_EXCL: CInt = 128.toCInt()

public val O_LARGEFILE: CInt = 32768.toCInt()

public val O_NOCTTY: CInt = 256.toCInt()

public val O_NOFOLLOW: CInt = 131072.toCInt()

public val O_NONBLOCK: CInt = 2048.toCInt()

public val O_SYNC: CInt = 1052672.toCInt()

public val PF_FILE: CInt = 1.toCInt()

public val PF_KCM: CInt = 41.toCInt()

public val PF_MAX: CInt = 43.toCInt()

public val PF_QIPCRTR: CInt = 42.toCInt()

public val SA_ONSTACK: CInt = 0x08000000.toCInt()

public val SA_SIGINFO: CInt = 0x00000004.toCInt()

public val SA_NOCLDWAIT: CInt = 0x00000002.toCInt()

public val SIGBUS: CInt = 7.toCInt()

public val SIGCHLD: CInt = 17.toCInt()

public val SIGCONT: CInt = 18.toCInt()

public val SIGIO: CInt = 29.toCInt()

public val SIGPOLL: CInt = 29.toCInt()

public val SIGPROF: CInt = 27.toCInt()

public val SIGPWR: CInt = 30.toCInt()

public val SIGSTKFLT: CInt = 16.toCInt()

public val SIGSTKSZ: SizeT = 8192u.toUsize()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

public val SIGSTOP: CInt = 19.toCInt()

public val SIGSYS: CInt = 31.toCInt()

public val SIGTSTP: CInt = 20.toCInt()

public val SIGTTIN: CInt = 21.toCInt()

public val SIGTTOU: CInt = 22.toCInt()

public val SIGURG: CInt = 23.toCInt()

public val SIGUSR1: CInt = 10.toCInt()

public val SIGUSR2: CInt = 12.toCInt()

public val SIGVTALRM: CInt = 26.toCInt()

public val SIGWINCH: CInt = 28.toCInt()

public val SIGXCPU: CInt = 24.toCInt()

public val SIGXFSZ: CInt = 25.toCInt()

public val SIG_SETMASK: CInt = 2.toCInt()

// Note(musl) check these
public val SIG_BLOCK: CInt = 0x000000.toCInt()

public val SIG_UNBLOCK: CInt = 0x01.toCInt()

public val SOL_CAIF: CInt = 278.toCInt()

public val SOL_IUCV: CInt = 277.toCInt()

public val SOL_KCM: CInt = 281.toCInt()

public val SOL_NFC: CInt = 280.toCInt()

public val SOL_PNPIPE: CInt = 275.toCInt()

public val SOL_PPPOL2TP: CInt = 273.toCInt()

public val SOL_RDS: CInt = 276.toCInt()

public val SOL_RXRPC: CInt = 272.toCInt()

public val SYS3264_FADVISE64: CInt = 223.toCInt()

public val SYS3264_FCNTL: CInt = 25.toCInt()

public val SYS3264_FSTATAT: CInt = 79.toCInt()

public val SYS3264_FSTAT: CInt = 80.toCInt()

public val SYS3264_FSTATFS: CInt = 44.toCInt()

public val SYS3264_FTRUNCATE: CInt = 46.toCInt()

public val SYS3264_LSEEK: CInt = 62.toCInt()

public val SYS3264_LSTAT: CInt = 1039.toCInt()

public val SYS3264_MMAP: CInt = 222.toCInt()

public val SYS3264_SENDFILE: CInt = 71.toCInt()

public val SYS3264_STAT: CInt = 1038.toCInt()

public val SYS3264_STATFS: CInt = 43.toCInt()

public val SYS3264_TRUNCATE: CInt = 45.toCInt()

public val SYS_ACCEPT4: CInt = 242.toCInt()

public val SYS_ACCEPT: CInt = 202.toCInt()

public val SYS_ACCESS: CInt = 1033.toCInt()

public val SYS_ACCT: CInt = 89.toCInt()

public val SYS_ADD_KEY: CInt = 217.toCInt()

public val SYS_ADJTIMEX: CInt = 171.toCInt()

public val SYS_ALARM: CInt = 1059.toCInt()

public val SYS_ARCH_SPECIFIC_SYSCALL: CInt = 244.toCInt()

public val SYS_BDFLUSH: CInt = 1075.toCInt()

public val SYS_BIND: CInt = 200.toCInt()

public val SYS_BPF: CInt = 280.toCInt()

public val SYS_BRK: CInt = 214.toCInt()

public val SYS_CAPGET: CInt = 90.toCInt()

public val SYS_CAPSET: CInt = 91.toCInt()

public val SYS_CHDIR: CInt = 49.toCInt()

public val SYS_CHMOD: CInt = 1028.toCInt()

public val SYS_CHOWN: CInt = 1029.toCInt()

public val SYS_CHROOT: CInt = 51.toCInt()

public val SYS_CLOCK_ADJTIME: CInt = 266.toCInt()

public val SYS_CLOCK_GETRES: CInt = 114.toCInt()

public val SYS_CLOCK_GETTIME: CInt = 113.toCInt()

public val SYS_CLOCK_NANOSLEEP: CInt = 115.toCInt()

public val SYS_CLOCK_SETTIME: CInt = 112.toCInt()

public val SYS_CLONE: CInt = 220.toCInt()

public val SYS_CLOSE: CInt = 57.toCInt()

public val SYS_CONNECT: CInt = 203.toCInt()

public val SYS_COPY_FILE_RANGE: CInt = -1.toCInt()

// Note(hexagon)
public val SYS_CREAT: CInt = 1064.toCInt()

public val SYS_DELETE_MODULE: CInt = 106.toCInt()

public val SYS_DUP2: CInt = 1041.toCInt()

public val SYS_DUP3: CInt = 24.toCInt()

public val SYS_DUP: CInt = 23.toCInt()

public val SYS_EPOLL_CREATE1: CInt = 20.toCInt()

public val SYS_EPOLL_CREATE: CInt = 1042.toCInt()

public val SYS_EPOLL_CTL: CInt = 21.toCInt()

public val SYS_EPOLL_PWAIT: CInt = 22.toCInt()

public val SYS_EPOLL_WAIT: CInt = 1069.toCInt()

public val SYS_EVENTFD2: CInt = 19.toCInt()

public val SYS_EVENTFD: CInt = 1044.toCInt()

public val SYS_EXECVEAT: CInt = 281.toCInt()

public val SYS_EXECVE: CInt = 221.toCInt()

public val SYS_EXIT: CInt = 93.toCInt()

public val SYS_EXIT_GROUP: CInt = 94.toCInt()

public val SYS_FACCESSAT: CInt = 48.toCInt()

public val SYS_FADVISE64_64: CInt = 223.toCInt()

public val SYS_FALLOCATE: CInt = 47.toCInt()

public val SYS_FANOTIFY_INIT: CInt = 262.toCInt()

public val SYS_FANOTIFY_MARK: CInt = 263.toCInt()

public val SYS_FCHDIR: CInt = 50.toCInt()

public val SYS_FCHMODAT: CInt = 53.toCInt()

public val SYS_FCHMOD: CInt = 52.toCInt()

public val SYS_FCHOWNAT: CInt = 54.toCInt()

public val SYS_FCHOWN: CInt = 55.toCInt()

public val SYS_FCNTL64: CInt = 25.toCInt()

public val SYS_FCNTL: CInt = 25.toCInt()

public val SYS_FDATASYNC: CInt = 83.toCInt()

public val SYS_FGETXATTR: CInt = 10.toCInt()

public val SYS_FINIT_MODULE: CInt = 273.toCInt()

public val SYS_FLISTXATTR: CInt = 13.toCInt()

public val SYS_FLOCK: CInt = 32.toCInt()

public val SYS_FORK: CInt = 1079.toCInt()

public val SYS_FREMOVEXATTR: CInt = 16.toCInt()

public val SYS_FSETXATTR: CInt = 7.toCInt()

public val SYS_FSTAT64: CInt = 80.toCInt()

public val SYS_FSTATAT64: CInt = 79.toCInt()

public val SYS_FSTATFS64: CInt = 44.toCInt()

public val SYS_FSTATFS: CInt = 44.toCInt()

public val SYS_FSYNC: CInt = 82.toCInt()

public val SYS_FTRUNCATE64: CInt = 46.toCInt()

public val SYS_FTRUNCATE: CInt = 46.toCInt()

public val SYS_FUTEX: CInt = 98.toCInt()

public val SYS_FUTIMESAT: CInt = 1066.toCInt()

public val SYS_GETCPU: CInt = 168.toCInt()

public val SYS_GETCWD: CInt = 17.toCInt()

public val SYS_GETDENTS64: CInt = 61.toCInt()

public val SYS_GETDENTS: CInt = 1065.toCInt()

public val SYS_GETEGID: CInt = 177.toCInt()

public val SYS_GETEUID: CInt = 175.toCInt()

public val SYS_GETGID: CInt = 176.toCInt()

public val SYS_GETGROUPS: CInt = 158.toCInt()

public val SYS_GETITIMER: CInt = 102.toCInt()

public val SYS_GET_MEMPOLICY: CInt = 236.toCInt()

public val SYS_GETPEERNAME: CInt = 205.toCInt()

public val SYS_GETPGID: CInt = 155.toCInt()

public val SYS_GETPGRP: CInt = 1060.toCInt()

public val SYS_GETPID: CInt = 172.toCInt()

public val SYS_GETPPID: CInt = 173.toCInt()

public val SYS_GETPRIORITY: CInt = 141.toCInt()

public val SYS_GETRANDOM: CInt = 278.toCInt()

public val SYS_GETRESGID: CInt = 150.toCInt()

public val SYS_GETRESUID: CInt = 148.toCInt()

public val SYS_GETRLIMIT: CInt = 163.toCInt()

public val SYS_GET_ROBUST_LIST: CInt = 100.toCInt()

public val SYS_GETRUSAGE: CInt = 165.toCInt()

public val SYS_GETSID: CInt = 156.toCInt()

public val SYS_GETSOCKNAME: CInt = 204.toCInt()

public val SYS_GETSOCKOPT: CInt = 209.toCInt()

public val SYS_GETTID: CInt = 178.toCInt()

public val SYS_GETTIMEOFDAY: CInt = 169.toCInt()

public val SYS_GETUID: CInt = 174.toCInt()

public val SYS_GETXATTR: CInt = 8.toCInt()

public val SYS_INIT_MODULE: CInt = 105.toCInt()

public val SYS_INOTIFY_ADD_WATCH: CInt = 27.toCInt()

public val SYS_INOTIFY_INIT1: CInt = 26.toCInt()

public val SYS_INOTIFY_INIT: CInt = 1043.toCInt()

public val SYS_INOTIFY_RM_WATCH: CInt = 28.toCInt()

public val SYS_IO_CANCEL: CInt = 3.toCInt()

public val SYS_IOCTL: CInt = 29.toCInt()

public val SYS_IO_DESTROY: CInt = 1.toCInt()

public val SYS_IO_GETEVENTS: CInt = 4.toCInt()

public val SYS_IOPRIO_GET: CInt = 31.toCInt()

public val SYS_IOPRIO_SET: CInt = 30.toCInt()

public val SYS_IO_SETUP: CInt = 0.toCInt()

public val SYS_IO_SUBMIT: CInt = 2.toCInt()

public val SYS_KCMP: CInt = 272.toCInt()

public val SYS_KEXEC_LOAD: CInt = 104.toCInt()

public val SYS_KEYCTL: CInt = 219.toCInt()

public val SYS_KILL: CInt = 129.toCInt()

public val SYS_LCHOWN: CInt = 1032.toCInt()

public val SYS_LGETXATTR: CInt = 9.toCInt()

public val SYS_LINKAT: CInt = 37.toCInt()

public val SYS_LINK: CInt = 1025.toCInt()

public val SYS_LISTEN: CInt = 201.toCInt()

public val SYS_LISTXATTR: CInt = 11.toCInt()

public val SYS_LLISTXATTR: CInt = 12.toCInt()

public val SYS_LLSEEK: CInt = 62.toCInt()

public val SYS_LOOKUP_DCOOKIE: CInt = 18.toCInt()

public val SYS_LREMOVEXATTR: CInt = 15.toCInt()

public val SYS_LSEEK: CInt = 62.toCInt()

public val SYS_LSETXATTR: CInt = 6.toCInt()

public val SYS_LSTAT64: CInt = 1039.toCInt()

public val SYS_LSTAT: CInt = 1039.toCInt()

public val SYS_MADVISE: CInt = 233.toCInt()

public val SYS_MBIND: CInt = 235.toCInt()

public val SYS_MEMFD_CREATE: CInt = 279.toCInt()

public val SYS_MIGRATE_PAGES: CInt = 238.toCInt()

public val SYS_MINCORE: CInt = 232.toCInt()

public val SYS_MKDIRAT: CInt = 34.toCInt()

public val SYS_MKDIR: CInt = 1030.toCInt()

public val SYS_MKNODAT: CInt = 33.toCInt()

public val SYS_MKNOD: CInt = 1027.toCInt()

public val SYS_MLOCKALL: CInt = 230.toCInt()

public val SYS_MLOCK: CInt = 228.toCInt()

public val SYS_MMAP2: CInt = 222.toCInt()

public val SYS_MOUNT: CInt = 40.toCInt()

public val SYS_MOVE_PAGES: CInt = 239.toCInt()

public val SYS_MPROTECT: CInt = 226.toCInt()

public val SYS_MQ_GETSETATTR: CInt = 185.toCInt()

public val SYS_MQ_NOTIFY: CInt = 184.toCInt()

public val SYS_MQ_OPEN: CInt = 180.toCInt()

public val SYS_MQ_TIMEDRECEIVE: CInt = 183.toCInt()

public val SYS_MQ_TIMEDSEND: CInt = 182.toCInt()

public val SYS_MQ_UNLINK: CInt = 181.toCInt()

public val SYS_MREMAP: CInt = 216.toCInt()

public val SYS_MSGCTL: CInt = 187.toCInt()

public val SYS_MSGGET: CInt = 186.toCInt()

public val SYS_MSGRCV: CInt = 188.toCInt()

public val SYS_MSGSND: CInt = 189.toCInt()

public val SYS_MSYNC: CInt = 227.toCInt()

public val SYS_MUNLOCKALL: CInt = 231.toCInt()

public val SYS_MUNLOCK: CInt = 229.toCInt()

public val SYS_MUNMAP: CInt = 215.toCInt()

public val SYS_NAME_TO_HANDLE_AT: CInt = 264.toCInt()

public val SYS_NANOSLEEP: CInt = 101.toCInt()

public val SYS_NEWFSTATAT: CInt = 79.toCInt()

public val SYS_NFSSERVCTL: CInt = 42.toCInt()

public val SYS_OLDWAIT4: CInt = 1072.toCInt()

public val SYS_OPENAT: CInt = 56.toCInt()

public val SYS_OPEN_BY_HANDLE_AT: CInt = 265.toCInt()

public val SYS_OPEN: CInt = 1024.toCInt()

public val SYS_PAUSE: CInt = 1061.toCInt()

public val SYS_PERF_EVENT_OPEN: CInt = 241.toCInt()

public val SYS_PERSONALITY: CInt = 92.toCInt()

public val SYS_PIPE2: CInt = 59.toCInt()

public val SYS_PIPE: CInt = 1040.toCInt()

public val SYS_PIVOT_ROOT: CInt = 41.toCInt()

public val SYS_POLL: CInt = 1068.toCInt()

public val SYS_PPOLL: CInt = 73.toCInt()

public val SYS_PRCTL: CInt = 167.toCInt()

public val SYS_PREAD64: CInt = 67.toCInt()

public val SYS_PREADV: CInt = 69.toCInt()

public val SYS_PRLIMIT64: CInt = 261.toCInt()

public val SYS_PROCESS_VM_READV: CInt = 270.toCInt()

public val SYS_PROCESS_VM_WRITEV: CInt = 271.toCInt()

public val SYS_PSELECT6: CInt = 72.toCInt()

public val SYS_PTRACE: CInt = 117.toCInt()

public val SYS_PWRITE64: CInt = 68.toCInt()

public val SYS_PWRITEV: CInt = 70.toCInt()

public val SYS_QUOTACTL: CInt = 60.toCInt()

public val SYS_READAHEAD: CInt = 213.toCInt()

public val SYS_READ: CInt = 63.toCInt()

public val SYS_READLINKAT: CInt = 78.toCInt()

public val SYS_READLINK: CInt = 1035.toCInt()

public val SYS_READV: CInt = 65.toCInt()

public val SYS_REBOOT: CInt = 142.toCInt()

public val SYS_RECV: CInt = 1073.toCInt()

public val SYS_RECVFROM: CInt = 207.toCInt()

public val SYS_RECVMMSG: CInt = 243.toCInt()

public val SYS_RECVMSG: CInt = 212.toCInt()

public val SYS_REMAP_FILE_PAGES: CInt = 234.toCInt()

public val SYS_REMOVEXATTR: CInt = 14.toCInt()

public val SYS_RENAMEAT2: CInt = 276.toCInt()

public val SYS_RENAMEAT: CInt = 38.toCInt()

public val SYS_RENAME: CInt = 1034.toCInt()

public val SYS_REQUEST_KEY: CInt = 218.toCInt()

public val SYS_RESTART_SYSCALL: CInt = 128.toCInt()

public val SYS_RMDIR: CInt = 1031.toCInt()

public val SYS_RT_SIGACTION: CInt = 134.toCInt()

public val SYS_RT_SIGPENDING: CInt = 136.toCInt()

public val SYS_RT_SIGPROCMASK: CInt = 135.toCInt()

public val SYS_RT_SIGQUEUEINFO: CInt = 138.toCInt()

public val SYS_RT_SIGRETURN: CInt = 139.toCInt()

public val SYS_RT_SIGSUSPEND: CInt = 133.toCInt()

public val SYS_RT_SIGTIMEDWAIT: CInt = 137.toCInt()

public val SYS_RT_TGSIGQUEUEINFO: CInt = 240.toCInt()

public val SYS_SCHED_GETAFFINITY: CInt = 123.toCInt()

public val SYS_SCHED_GETATTR: CInt = 275.toCInt()

public val SYS_SCHED_GETPARAM: CInt = 121.toCInt()

public val SYS_SCHED_GET_PRIORITY_MAX: CInt = 125.toCInt()

public val SYS_SCHED_GET_PRIORITY_MIN: CInt = 126.toCInt()

public val SYS_SCHED_GETSCHEDULER: CInt = 120.toCInt()

public val SYS_SCHED_RR_GET_INTERVAL: CInt = 127.toCInt()

public val SYS_SCHED_SETAFFINITY: CInt = 122.toCInt()

public val SYS_SCHED_SETATTR: CInt = 274.toCInt()

public val SYS_SCHED_SETPARAM: CInt = 118.toCInt()

public val SYS_SCHED_SETSCHEDULER: CInt = 119.toCInt()

public val SYS_SCHED_YIELD: CInt = 124.toCInt()

public val SYS_SECCOMP: CInt = 277.toCInt()

public val SYS_SELECT: CInt = 1067.toCInt()

public val SYS_SEMCTL: CInt = 191.toCInt()

public val SYS_SEMGET: CInt = 190.toCInt()

public val SYS_SEMOP: CInt = 193.toCInt()

public val SYS_SEMTIMEDOP: CInt = 192.toCInt()

public val SYS_SEND: CInt = 1074.toCInt()

public val SYS_SENDFILE64: CInt = 71.toCInt()

public val SYS_SENDFILE: CInt = 71.toCInt()

public val SYS_SENDMMSG: CInt = 269.toCInt()

public val SYS_SENDMSG: CInt = 211.toCInt()

public val SYS_SENDTO: CInt = 206.toCInt()

public val SYS_SETDOMAINNAME: CInt = 162.toCInt()

public val SYS_SETFSGID: CInt = 152.toCInt()

public val SYS_SETFSUID: CInt = 151.toCInt()

public val SYS_SETGID: CInt = 144.toCInt()

public val SYS_SETGROUPS: CInt = 159.toCInt()

public val SYS_SETHOSTNAME: CInt = 161.toCInt()

public val SYS_SETITIMER: CInt = 103.toCInt()

public val SYS_SET_MEMPOLICY: CInt = 237.toCInt()

public val SYS_SETNS: CInt = 268.toCInt()

public val SYS_SETPGID: CInt = 154.toCInt()

public val SYS_SETPRIORITY: CInt = 140.toCInt()

public val SYS_SETREGID: CInt = 143.toCInt()

public val SYS_SETRESGID: CInt = 149.toCInt()

public val SYS_SETRESUID: CInt = 147.toCInt()

public val SYS_SETREUID: CInt = 145.toCInt()

public val SYS_SETRLIMIT: CInt = 164.toCInt()

public val SYS_SET_ROBUST_LIST: CInt = 99.toCInt()

public val SYS_SETSID: CInt = 157.toCInt()

public val SYS_SETSOCKOPT: CInt = 208.toCInt()

public val SYS_SET_TID_ADDRESS: CInt = 96.toCInt()

public val SYS_SETTIMEOFDAY: CInt = 170.toCInt()

public val SYS_SETUID: CInt = 146.toCInt()

public val SYS_SETXATTR: CInt = 5.toCInt()

public val SYS_SHMAT: CInt = 196.toCInt()

public val SYS_SHMCTL: CInt = 195.toCInt()

public val SYS_SHMDT: CInt = 197.toCInt()

public val SYS_SHMGET: CInt = 194.toCInt()

public val SYS_SHUTDOWN: CInt = 210.toCInt()

public val SYS_SIGALTSTACK: CInt = 132.toCInt()

public val SYS_SIGNALFD4: CInt = 74.toCInt()

public val SYS_SIGNALFD: CInt = 1045.toCInt()

public val SYS_SOCKET: CInt = 198.toCInt()

public val SYS_SOCKETPAIR: CInt = 199.toCInt()

public val SYS_SPLICE: CInt = 76.toCInt()

public val SYS_STAT64: CInt = 1038.toCInt()

public val SYS_STAT: CInt = 1038.toCInt()

public val SYS_STATFS64: CInt = 43.toCInt()

public val SYS_SWAPOFF: CInt = 225.toCInt()

public val SYS_SWAPON: CInt = 224.toCInt()

public val SYS_SYMLINKAT: CInt = 36.toCInt()

public val SYS_SYMLINK: CInt = 1036.toCInt()

public val SYS_SYNC: CInt = 81.toCInt()

public val SYS_SYNC_FILE_RANGE2: CInt = 84.toCInt()

public val SYS_SYNC_FILE_RANGE: CInt = 84.toCInt()

public val SYS_SYNCFS: CInt = 267.toCInt()

public val SYS_SYSCALLS: CInt = 1080.toCInt()

public val SYS_SYSCTL: CInt = 1078.toCInt()

public val SYS_SYSINFO: CInt = 179.toCInt()

public val SYS_SYSLOG: CInt = 116.toCInt()

public val SYS_TEE: CInt = 77.toCInt()

public val SYS_TGKILL: CInt = 131.toCInt()

public val SYS_TIME: CInt = 1062.toCInt()

public val SYS_TIMER_CREATE: CInt = 107.toCInt()

public val SYS_TIMER_DELETE: CInt = 111.toCInt()

public val SYS_TIMERFD_CREATE: CInt = 85.toCInt()

public val SYS_TIMERFD_GETTIME: CInt = 87.toCInt()

public val SYS_TIMERFD_SETTIME: CInt = 86.toCInt()

public val SYS_TIMER_GETOVERRUN: CInt = 109.toCInt()

public val SYS_TIMER_GETTIME: CInt = 108.toCInt()

public val SYS_TIMER_SETTIME: CInt = 110.toCInt()

public val SYS_TIMES: CInt = 153.toCInt()

public val SYS_TKILL: CInt = 130.toCInt()

public val SYS_TRUNCATE64: CInt = 45.toCInt()

public val SYS_TRUNCATE: CInt = 45.toCInt()

public val SYS_UMASK: CInt = 166.toCInt()

public val SYS_UMOUNT2: CInt = 39.toCInt()

public val SYS_UMOUNT: CInt = 1076.toCInt()

public val SYS_UNAME: CInt = 160.toCInt()

public val SYS_UNLINKAT: CInt = 35.toCInt()

public val SYS_UNLINK: CInt = 1026.toCInt()

public val SYS_UNSHARE: CInt = 97.toCInt()

public val SYS_USELIB: CInt = 1077.toCInt()

public val SYS_USTAT: CInt = 1070.toCInt()

public val SYS_UTIME: CInt = 1063.toCInt()

public val SYS_UTIMENSAT: CInt = 88.toCInt()

public val SYS_UTIMES: CInt = 1037.toCInt()

public val SYS_VFORK: CInt = 1071.toCInt()

public val SYS_VHANGUP: CInt = 58.toCInt()

public val SYS_VMSPLICE: CInt = 75.toCInt()

public val SYS_WAIT4: CInt = 260.toCInt()

public val SYS_WAITID: CInt = 95.toCInt()

public val SYS_WRITE: CInt = 64.toCInt()

public val SYS_WRITEV: CInt = 66.toCInt()

public val SYS_STATX: CInt = 291.toCInt()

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

public val TIOCM_LOOP: CInt = 32768.toCInt()

public val TIOCM_OUT1: CInt = 8192.toCInt()

public val TIOCM_OUT2: CInt = 16384.toCInt()

public val TIOCSER_TEMT: CInt = 1.toCInt()

public val TOSTOP: CInt = 256.toCInt()

public val VEOF: CInt = 4.toCInt()

public val VEOL2: CInt = 16.toCInt()

public val VEOL: CInt = 11.toCInt()

public val VMIN: CInt = 6.toCInt()
