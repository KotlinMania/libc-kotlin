// port-lint: source unix/bsd/freebsdlike/freebsd/freebsd11/b32.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.bsd.BlkcntT
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.ModeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.BlksizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.FflagsT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.aarch64.TimeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.DevT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.InoT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.NlinkT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stAtime: TimeT,
    public var stAtimeNsec: CLong,
    public var stMtime: TimeT,
    public var stMtimeNsec: CLong,
    public var stCtime: TimeT,
    public var stCtimeNsec: CLong,
    public var stSize: OffT,
    public var stBlocks: BlkcntT,
    public var stBlksize: BlksizeT,
    public var stFlags: FflagsT,
    public var stGen: UInt,
    public var stLspare: Int,
    public var stBirthtime: TimeT,
    public var stBirthtimeNsec: CLong,
    public var unused: UByteArray,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stSize, stBlocks, stBlksize, stFlags, stGen, stLspare, stBirthtime, stBirthtimeNsec, unused.copyOf())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, st_size: $stSize, st_blocks: $stBlocks, st_blksize: $stBlksize, st_flags: $stFlags, st_gen: $stGen, st_lspare: $stLspare, st_birthtime: $stBirthtime, st_birthtime_nsec: $stBirthtimeNsec, __unused: ${unused.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", 4L, 4L),
                            FieldSpec("stIno", 4L, 4L),
                            FieldSpec("stMode", 2L, 2L),
                            FieldSpec("stNlink", 2L, 2L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", 4L, 4L),
                            FieldSpec("stAtime", 8L, 8L),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stLspare", 4L, 4L),
                            FieldSpec("stBirthtime", 8L, 8L),
                            FieldSpec("stBirthtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveLayouts.U16).readNative(addr + 10L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stLspare")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec")),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stDev)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stIno)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.stMode)
                    (PrimitiveLayouts.U16).writeNative(addr + 10L, value.stNlink)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.stGid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stFlags"), value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGen"), value.stGen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stLspare"), value.stLspare)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtime"), value.stBirthtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBirthtimeNsec"), value.stBirthtimeNsec)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}
