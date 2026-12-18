// port-lint: source unix/newlib/generic.rs
package io.github.kotlinmania.libc.unix.newlib.generic

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.newlib.BlkcntT
import io.github.kotlinmania.libc.unix.newlib.BlksizeT
import io.github.kotlinmania.libc.unix.newlib.DevT
import io.github.kotlinmania.libc.unix.newlib.InoT
import io.github.kotlinmania.libc.unix.newlib.ModeT
import io.github.kotlinmania.libc.unix.newlib.NlinkT
import io.github.kotlinmania.libc.unix.newlib.OffT
import io.github.kotlinmania.libc.unix.newlib.TimeT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

// Common types used by most newlib platforms

public open class SigsetT(
    public var value: UInt,
) {
    public open fun clone(): SigsetT = SigsetT(value)

    override fun toString(): String = "sigset_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtime: TimeT,
    public var stSpare1: CLong,
    public var stMtime: TimeT,
    public var stSpare2: CLong,
    public var stCtime: TimeT,
    public var stSpare3: CLong,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stSpare4: MutableList<CLong>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtime, stSpare1, stMtime, stSpare2, stCtime, stSpare3, stBlksize, stBlocks, stSpare4.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_atime: $stAtime, st_spare1: $stSpare1, st_mtime: $stMtime, st_spare2: $stSpare2, st_ctime: $stCtime, st_spare3: $stSpare3, st_blksize: $stBlksize, st_blocks: $stBlocks, st_spare4: $stSpare4 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stIno", 4L, 4L),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stAtime", 4L, 4L),
                            FieldSpec("stSpare1", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 4L, 4L),
                            FieldSpec("stSpare2", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 4L, 4L),
                            FieldSpec("stSpare3", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stBlocks", 4L, 4L),
                            FieldSpec("stSpare4", ((2).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare1")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare2")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare3")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 2)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare4")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stIno)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.stMode)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 12L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare1"), value.stSpare1)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare2"), value.stSpare2)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare3"), value.stSpare3)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 2)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpare4"), value.stSpare4)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dIno: InoT,
    public var dType: CUchar,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dType, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 4L, 4L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 5L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 5L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}
