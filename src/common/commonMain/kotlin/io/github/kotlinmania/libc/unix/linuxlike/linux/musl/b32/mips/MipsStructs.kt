@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.mips

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.FsidT
import io.github.kotlinmania.libc.unix.linuxlike.KeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.BlkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.FsblkcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.FsfilcntT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.InoT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.MsglenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.MsgqnumT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.BlksizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b32.NlinkT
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
    public var stPadding1: LongArray,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stPadding2: LongArray,
    public var stSize: OffT,
    public var stAtim32: CAnonymousTimespec32,
    public var stMtim32: CAnonymousTimespec32,
    public var stCtim32: CAnonymousTimespec32,
    public var stBlksize: BlksizeT,
    public var stPadding3: CLong,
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
    public var stPadding4: LongArray,
) {
    public open fun clone(): Stat = Stat(stDev, stPadding1, stIno, stMode, stNlink, stUid, stGid, stRdev, stPadding2, stSize, stAtim32, stMtim32, stCtim32, stBlksize, stPadding3, stBlocks, stAtime, stAtimeNsec, pad0, stMtime, stMtimeNsec, pad1, stCtime, stCtimeNsec, pad2, stPadding4)

    override fun toString(): String = "Stat(stDev=$stDev, stPadding1=$stPadding1, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stPadding2=$stPadding2, stSize=$stSize, stAtim32=$stAtim32, stMtim32=$stMtim32, stCtim32=$stCtim32, stBlksize=$stBlksize, stPadding3=$stPadding3, stBlocks=$stBlocks, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, pad0=$pad0, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, pad1=$pad1, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, pad2=$pad2, stPadding4=$stPadding4)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 8L, 8L),
                            FieldSpec("stPadding1", 16L, 8L),
                            FieldSpec("stIno", 8L, 8L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 8L, 8L),
                            FieldSpec("stPadding2", 16L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtim32", 16L, 8L),
                            FieldSpec("stMtim32", 16L, 8L),
                            FieldSpec("stCtim32", 16L, 8L),
                            FieldSpec("stBlksize", 8L, 8L),
                            FieldSpec("stPadding3", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("pad0", 4L, 4L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("pad1", 4L, 4L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("pad2", 4L, 4L),
                            FieldSpec("stPadding4", 112L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveArrayLayouts.longArray(2)).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + 80L),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + 96L),
                        (CAnonymousTimespec32.typeLayout()).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                        (PrimitiveLayouts.I64).readNative(addr + 144L),
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
                        (PrimitiveLayouts.U32).readNative(addr + 168L),
                        (PrimitiveLayouts.I64).readNative(addr + 176L),
                        (PrimitiveLayouts.I64).readNative(addr + 184L),
                        (PrimitiveLayouts.U32).readNative(addr + 192L),
                        (PrimitiveLayouts.I64).readNative(addr + 200L),
                        (PrimitiveLayouts.I64).readNative(addr + 208L),
                        (PrimitiveLayouts.U32).readNative(addr + 216L),
                        (PrimitiveArrayLayouts.longArray(14)).readNative(addr + 224L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.stDev)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + 8L, value.stPadding1)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.stIno)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.stGid)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.stRdev)
                    (PrimitiveArrayLayouts.longArray(2)).writeNative(addr + 56L, value.stPadding2)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stSize)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + 80L, value.stAtim32)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + 96L, value.stMtim32)
                    (CAnonymousTimespec32.typeLayout()).writeNative(addr + 112L, value.stCtim32)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.stBlksize)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.stPadding3)
                    (PrimitiveLayouts.I64).writeNative(addr + 144L, value.stBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.stAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.stAtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 168L, value.pad0)
                    (PrimitiveLayouts.I64).writeNative(addr + 176L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 184L, value.stMtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 192L, value.pad1)
                    (PrimitiveLayouts.I64).writeNative(addr + 200L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 208L, value.stCtimeNsec)
                    (PrimitiveLayouts.U32).writeNative(addr + 216L, value.pad2)
                    (PrimitiveArrayLayouts.longArray(14)).writeNative(addr + 224L, value.stPadding4)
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
    public var ssSize: SizeT,
    public var ssFlags: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags)

    override fun toString(): String = "StackT(ssSp=$ssSp, ssSize=$ssSize, ssFlags=$ssFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ssSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.ssFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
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
    public var shmAtime: TimeT,
    public var shmDtime: TimeT,
    public var shmCtime: TimeT,
    public var shmAtimeLo: CLong,
    public var shmDtimeLo: CLong,
    public var shmCtimeLo: CLong,
    public var shmCpid: PidT,
    public var shmLpid: PidT,
    public var shmNattch: CUlong,
    public var pad1: CUlong,
    public var pad2: CUlong,
    public var shmAtimeHi: CUshort,
    public var shmDtimeHi: CUshort,
    public var shmCtimeHi: CUshort,
) {
    public open fun clone(): ShmidDs = ShmidDs(shmPerm, shmSegsz, shmAtime, shmDtime, shmCtime, shmAtimeLo, shmDtimeLo, shmCtimeLo, shmCpid, shmLpid, shmNattch, pad1, pad2, shmAtimeHi, shmDtimeHi, shmCtimeHi)

    override fun toString(): String = "ShmidDs(shmPerm=$shmPerm, shmSegsz=$shmSegsz, shmAtime=$shmAtime, shmDtime=$shmDtime, shmCtime=$shmCtime, shmAtimeLo=$shmAtimeLo, shmDtimeLo=$shmDtimeLo, shmCtimeLo=$shmCtimeLo, shmCpid=$shmCpid, shmLpid=$shmLpid, shmNattch=$shmNattch, pad1=$pad1, pad2=$pad2, shmAtimeHi=$shmAtimeHi, shmDtimeHi=$shmDtimeHi, shmCtimeHi=$shmCtimeHi)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ShmidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ShmidDs",
                    fields =
                        listOf(
                            FieldSpec("shmPerm", 48L, 8L),
                            FieldSpec("shmSegsz", 8L, 8L),
                            FieldSpec("shmAtime", 8L, 8L),
                            FieldSpec("shmDtime", 8L, 8L),
                            FieldSpec("shmCtime", 8L, 8L),
                            FieldSpec("shmAtimeLo", 8L, 8L),
                            FieldSpec("shmDtimeLo", 8L, 8L),
                            FieldSpec("shmCtimeLo", 8L, 8L),
                            FieldSpec("shmCpid", 4L, 4L),
                            FieldSpec("shmLpid", 4L, 4L),
                            FieldSpec("shmNattch", 8L, 8L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                            FieldSpec("shmAtimeHi", 2L, 2L),
                            FieldSpec("shmDtimeHi", 2L, 2L),
                            FieldSpec("shmCtimeHi", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ShmidDs(
                        (IpcPerm.typeLayout()).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 104L),
                        (PrimitiveLayouts.I32).readNative(addr + 108L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.U64).readNative(addr + 120L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U16).readNative(addr + 136L),
                        (PrimitiveLayouts.U16).readNative(addr + 138L),
                        (PrimitiveLayouts.U16).readNative(addr + 140L),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr, value.shmPerm)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shmSegsz)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.shmAtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.shmDtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.shmCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.shmAtimeLo)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.shmDtimeLo)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.shmCtimeLo)
                    (PrimitiveLayouts.I32).writeNative(addr + 104L, value.shmCpid)
                    (PrimitiveLayouts.I32).writeNative(addr + 108L, value.shmLpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.shmNattch)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.pad2)
                    (PrimitiveLayouts.U16).writeNative(addr + 136L, value.shmAtimeHi)
                    (PrimitiveLayouts.U16).writeNative(addr + 138L, value.shmDtimeHi)
                    (PrimitiveLayouts.U16).writeNative(addr + 140L, value.shmCtimeHi)
                },
            )

        public fun typeLayout(): StructTypeLayout<ShmidDs> = TYPE_LAYOUT
    }
}

public open class Statfs(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fBavail: FsblkcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFlags: CUlong,
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs = Statfs(fType, fBsize, fFrsize, fBlocks, fBfree, fFiles, fFfree, fBavail, fFsid, fNamelen, fFlags, fSpare)

    override fun toString(): String = "Statfs(fType=$fType, fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fFiles=$fFiles, fFfree=$fFfree, fBavail=$fBavail, fFsid=$fFsid, fNamelen=$fNamelen, fFlags=$fFlags, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 40L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.uLongArray(5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fBavail)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs> = TYPE_LAYOUT
    }
}

public open class Statfs64(
    public var fType: CUlong,
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fBavail: FsblkcntT,
    public var fFsid: FsidT,
    public var fNamelen: CUlong,
    public var fFlags: CUlong,
    public var fSpare: ULongArray,
) {
    public open fun clone(): Statfs64 = Statfs64(fType, fBsize, fFrsize, fBlocks, fBfree, fFiles, fFfree, fBavail, fFsid, fNamelen, fFlags, fSpare)

    override fun toString(): String = "Statfs64(fType=$fType, fBsize=$fBsize, fFrsize=$fFrsize, fBlocks=$fBlocks, fBfree=$fBfree, fFiles=$fFiles, fFfree=$fFfree, fBavail=$fBavail, fFsid=$fFsid, fNamelen=$fNamelen, fFlags=$fFlags, fSpare=$fSpare)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statfs64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statfs64",
                    fields =
                        listOf(
                            FieldSpec("fType", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fFsid", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fNamelen", 8L, 8L),
                            FieldSpec("fFlags", 8L, 8L),
                            FieldSpec("fSpare", 40L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statfs64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags")),
                        (PrimitiveArrayLayouts.uLongArray(5)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fBavail)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamelen"), value.fNamelen)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlags"), value.fFlags)
                    (PrimitiveArrayLayouts.uLongArray(5)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statfs64> = TYPE_LAYOUT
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
    public var msgCbytes: CUlong,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var pad1: CUlong,
    public var pad2: CUlong,
    public var msgStime: TimeT,
    public var msgRtime: TimeT,
    public var msgCtime: TimeT,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgStimeLo, msgStimeHi, msgRtimeLo, msgRtimeHi, msgCtimeLo, msgCtimeHi, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, pad1, pad2, msgStime, msgRtime, msgCtime)

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgStimeLo=$msgStimeLo, msgStimeHi=$msgStimeHi, msgRtimeLo=$msgRtimeLo, msgRtimeHi=$msgRtimeHi, msgCtimeLo=$msgCtimeLo, msgCtimeHi=$msgCtimeHi, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, pad1=$pad1, pad2=$pad2, msgStime=$msgStime, msgRtime=$msgRtime, msgCtime=$msgCtime)"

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
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("pad1", 8L, 8L),
                            FieldSpec("pad2", 8L, 8L),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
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
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U64).readNative(addr + 104L),
                        (PrimitiveLayouts.U64).readNative(addr + 112L),
                        (PrimitiveLayouts.I32).readNative(addr + 120L),
                        (PrimitiveLayouts.I32).readNative(addr + 124L),
                        (PrimitiveLayouts.U64).readNative(addr + 128L),
                        (PrimitiveLayouts.U64).readNative(addr + 136L),
                        (PrimitiveLayouts.I64).readNative(addr + 144L),
                        (PrimitiveLayouts.I64).readNative(addr + 152L),
                        (PrimitiveLayouts.I64).readNative(addr + 160L),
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
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + 120L, value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + 124L, value.msgLrpid)
                    (PrimitiveLayouts.U64).writeNative(addr + 128L, value.pad1)
                    (PrimitiveLayouts.U64).writeNative(addr + 136L, value.pad2)
                    (PrimitiveLayouts.I64).writeNative(addr + 144L, value.msgStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 152L, value.msgRtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 160L, value.msgCtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<FloatArray> = NativeHandleTypeLayout(),
) {
    public var priv: FloatArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: FloatArray, fieldLayout: TypeLayout<FloatArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 8L)), AlignedTypeLayout(fieldLayout, 8L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: FloatArray, fieldLayout: TypeLayout<FloatArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<FloatArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.floatArray(4), 8L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
