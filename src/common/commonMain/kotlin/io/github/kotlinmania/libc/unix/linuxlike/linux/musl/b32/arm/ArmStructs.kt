@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.arm

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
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
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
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

    override fun toString(): String = "Stat(stDev=$stDev, stDevPadding=$stDevPadding, stInoTruncated=$stInoTruncated, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stRdevPadding=$stRdevPadding, stSize=$stSize, stBlksize=$stBlksize, stBlocks=$stBlocks, stAtim32=$stAtim32, stMtim32=$stMtim32, stCtim32=$stCtim32, stIno=$stIno, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, pad0=$pad0, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, pad1=$pad1, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, pad2=$pad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stDevPadding", 4L, 4L),
                            FieldSpec("stInoTruncated", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stRdevPadding", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtim32", 16L, 8L),
                            FieldSpec("stMtim32", 16L, 8L),
                            FieldSpec("stCtim32", 16L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("pad2", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + 80L),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + 96L),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I64).readNative(addr + 144L),
                        (PrimitiveLayouts.U32).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
                        (PrimitiveLayouts.I64).readNative(addr + 168L),
                        (PrimitiveLayouts.U32).readNative(addr + 176L),
                        (PrimitiveLayouts.I64).readNative(addr + 184L),
                        (PrimitiveLayouts.I64).readNative(addr + 192L),
                        (PrimitiveLayouts.U32).readNative(addr + 200L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.stDevPadding)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.stInoTruncated)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.stRdev)
                    (PrimitiveLayouts.I32).writeNative(addr + 48L, value.stRdevPadding)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stBlocks)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + 80L, value.stAtim32)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + 96L, value.stMtim32)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + 112L, value.stCtim32)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.stIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 144L, value.stAtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 152L, value.pad0)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 168L, value.stMtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 176L, value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 184L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 192L, value.stCtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 200L, value.pad2)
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

    override fun toString(): String = "CAnonymousTimespec32(tvSec=$tvSec, tvNsec=$tvNsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousTimespec32> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousTimespec32",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousTimespec32(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvNsec)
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

    override fun toString(): String = "StackT(ssSp=$ssSp, ssFlags=$ssFlags, ssSize=$ssSize)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                            FieldSpec("ssSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ssFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.ssSize)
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

    override fun toString(): String = "IpcPerm(key=$key, ipcPermKey=$ipcPermKey, uid=$uid, gid=$gid, cuid=$cuid, cgid=$cgid, mode=$mode, seq=$seq, unused1=$unused1, unused2=$unused2)"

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
                            FieldSpec("unused1", 8L, 8L),
                            FieldSpec("unused2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.key)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ipcPermKey)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mode)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.seq)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.unused2)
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
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmAtimeLo, shmAtimeHi, shmDtimeLo, shmDtimeHi, msgCtimeLo, msgCtimeHi, shmAtime, unused1, shmDtime, unused2, shmCtime, unused3, shmCpid, shmLpid, shmNattch, pad1, pad2, pad3)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmAtimeLo=$shmAtimeLo, shmAtimeHi=$shmAtimeHi, shmDtimeLo=$shmDtimeLo, shmDtimeHi=$shmDtimeHi, msgCtimeLo=$msgCtimeLo, msgCtimeHi=$msgCtimeHi, shmAtime=$shmAtime, unused1=$unused1, shmDtime=$shmDtime, unused2=$unused2, shmCtime=$shmCtime, unused3=$unused3, shmCpid=$shmCpid, shmLpid=$shmLpid, shmNattch=$shmNattch, pad1=$pad1, pad2=$pad2, pad3=$pad3)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 48L, 8L),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmAtimeLo", 8L, 8L),
                            FieldSpec("shmAtimeHi", 8L, 8L),
                            FieldSpec("shmDtimeLo", 8L, 8L),
                            FieldSpec("shmDtimeHi", 8L, 8L),
                            FieldSpec("msgCtimeLo", 8L, 8L),
                            FieldSpec("msgCtimeHi", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("unused3", 4L, 4L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                            FieldSpec("pad3", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I32).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I32).readNative(addr + 144L),
                        (PrimitiveLayouts.I32).readNative(addr + 148L),
                        (PrimitiveLayouts.I32).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.U64).readNative(addr + 168L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shmSegsz)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.shmAtimeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.shmAtimeHi)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.shmDtimeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.shmDtimeHi)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.msgCtimeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.msgCtimeHi)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.shmAtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 112L, value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.shmDtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 128L, value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.shmCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 144L, value.unused3)
                    (PrimitiveLayouts.I32).writeNative(addr + 148L, value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 152L, value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + 168L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.pad2)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.pad3)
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
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgStimeLo, msgStimeHi, msgRtimeLo, msgRtimeHi, msgCtimeLo, msgCtimeHi, msgStime, unused1, msgRtime, unused2, msgCtime, unused3, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2)

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgStimeLo=$msgStimeLo, msgStimeHi=$msgStimeHi, msgRtimeLo=$msgRtimeLo, msgRtimeHi=$msgRtimeHi, msgCtimeLo=$msgCtimeLo, msgCtimeHi=$msgCtimeHi, msgStime=$msgStime, unused1=$unused1, msgRtime=$msgRtime, unused2=$unused2, msgCtime=$msgCtime, unused3=$unused3, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, pad1=$pad1, pad2=$pad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", 48L, 8L),
                            FieldSpec("msgStimeLo", 8L, 8L),
                            FieldSpec("msgStimeHi", 8L, 8L),
                            FieldSpec("msgRtimeLo", 8L, 8L),
                            FieldSpec("msgRtimeHi", 8L, 8L),
                            FieldSpec("msgCtimeLo", 8L, 8L),
                            FieldSpec("msgCtimeHi", 8L, 8L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("unused3", 4L, 4L),
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I32).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I32).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                        (PrimitiveLayouts.I32).readNative(addr + 168L),
                        (PrimitiveLayouts.I32).readNative(addr + 172L),
                        (PrimitiveLayouts.U64).readNative(addr + 176L),
                        (PrimitiveLayouts.U64).readNative(addr + 184L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.msgPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.msgStimeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.msgStimeHi)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.msgRtimeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.msgRtimeHi)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.msgCtimeLo)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.msgCtimeHi)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.msgStime)
                    (PrimitiveLayouts.I32).writeNative(addr + 104L, value.unused1)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.msgRtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 120L, value.unused2)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.msgCtime)
                    (PrimitiveLayouts.I32).writeNative(addr + 136L, value.unused3)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + 168L, value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + 172L, value.msgLrpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 176L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 184L, value.pad2)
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

    override fun toString(): String = "McontextT(trapNo=$trapNo, errorCode=$errorCode, oldmask=$oldmask, armR0=$armR0, armR1=$armR1, armR2=$armR2, armR3=$armR3, armR4=$armR4, armR5=$armR5, armR6=$armR6, armR7=$armR7, armR8=$armR8, armR9=$armR9, armR10=$armR10, armFp=$armFp, armIp=$armIp, armSp=$armSp, armLr=$armLr, armPc=$armPc, armCpsr=$armCpsr, faultAddress=$faultAddress)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("trapNo", 8L, 8L),
                            FieldSpec("errorCode", 8L, 8L),
                            FieldSpec("oldmask", 8L, 8L),
                            FieldSpec("armR0", 8L, 8L),
                            FieldSpec("armR1", 8L, 8L),
                            FieldSpec("armR2", 8L, 8L),
                            FieldSpec("armR3", 8L, 8L),
                            FieldSpec("armR4", 8L, 8L),
                            FieldSpec("armR5", 8L, 8L),
                            FieldSpec("armR6", 8L, 8L),
                            FieldSpec("armR7", 8L, 8L),
                            FieldSpec("armR8", 8L, 8L),
                            FieldSpec("armR9", 8L, 8L),
                            FieldSpec("armR10", 8L, 8L),
                            FieldSpec("armFp", 8L, 8L),
                            FieldSpec("armIp", 8L, 8L),
                            FieldSpec("armSp", 8L, 8L),
                            FieldSpec("armLr", 8L, 8L),
                            FieldSpec("armPc", 8L, 8L),
                            FieldSpec("armCpsr", 8L, 8L),
                            FieldSpec("faultAddress", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.U64).readNative(addr + 144L),
                        (PrimitiveLayouts.U64).readNative(addr + 152L),
                        (PrimitiveLayouts.U64).readNative(addr + 160L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.trapNo)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.errorCode)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.oldmask)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.armR0)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.armR1)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.armR2)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.armR3)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.armR4)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.armR5)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.armR6)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.armR7)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.armR8)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.armR9)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.armR10)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.armFp)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.armIp)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.armSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.armLr)
                    (PrimitiveLayouts.U64).writeNative(addr + 144L, value.armPc)
                    (PrimitiveLayouts.U64).writeNative(addr + 152L, value.armCpsr)
                    (PrimitiveLayouts.U64).writeNative(addr + 160L, value.faultAddress)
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
    public var ucRegspace: ULongArray,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack, ucMcontext, ucSigmask, ucRegspace)

    override fun toString(): String = "UcontextT(ucFlags=$ucFlags, ucLink=$ucLink, ucStack=$ucStack, ucMcontext=$ucMcontext, ucSigmask=$ucSigmask, ucRegspace=$ucRegspace)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UcontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UcontextT",
                    fields =
                        listOf(
                            FieldSpec("ucFlags", 8L, 8L),
                            FieldSpec("ucLink", 8L, 8L),
                            FieldSpec("ucStack", 24L, 8L),
                            FieldSpec("ucMcontext", 168L, 8L),
                            FieldSpec("ucSigmask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("ucRegspace", 512L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UcontextT(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (StackT.typeLayout()).readNative(addr + 16L),
                        (McontextT.typeLayout()).readNative(addr + 40L),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask")),
                        (PrimitiveArrayLayouts.uLongArray(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucRegspace")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.ucFlags)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.ucLink)
                    (StackT.typeLayout()).writeNative(addr + 16L, value.ucStack)
                    (McontextT.typeLayout()).writeNative(addr + 40L, value.ucMcontext)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucSigmask"), value.ucSigmask)
                    (PrimitiveArrayLayouts.uLongArray(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ucRegspace"), value.ucRegspace)
                },
            )

        public fun typeLayout(): StructTypeLayout<UcontextT> = TYPE_LAYOUT

        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmask: SigsetT,
            ucRegspace: ULongArray,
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
