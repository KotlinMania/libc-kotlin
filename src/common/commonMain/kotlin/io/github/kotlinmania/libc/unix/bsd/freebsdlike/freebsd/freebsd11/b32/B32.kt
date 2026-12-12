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
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, stSize, stBlocks, stBlksize, stFlags, stGen, stLspare, stBirthtime, stBirthtimeNsec, unused)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stAtime=$stAtime, stAtimeNsec=$stAtimeNsec, stMtime=$stMtime, stMtimeNsec=$stMtimeNsec, stCtime=$stCtime, stCtimeNsec=$stCtimeNsec, stSize=$stSize, stBlocks=$stBlocks, stBlksize=$stBlksize, stFlags=$stFlags, stGen=$stGen, stLspare=$stLspare, stBirthtime=$stBirthtime, stBirthtimeNsec=$stBirthtimeNsec, unused=$unused)"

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
                            FieldSpec("stAtimeNsec", 8L, 8L),
                            FieldSpec("stMtime", 8L, 8L),
                            FieldSpec("stMtimeNsec", 8L, 8L),
                            FieldSpec("stCtime", 8L, 8L),
                            FieldSpec("stCtimeNsec", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlocks", 8L, 8L),
                            FieldSpec("stBlksize", 4L, 4L),
                            FieldSpec("stFlags", 4L, 4L),
                            FieldSpec("stGen", 4L, 4L),
                            FieldSpec("stLspare", 4L, 4L),
                            FieldSpec("stBirthtime", 8L, 8L),
                            FieldSpec("stBirthtimeNsec", 8L, 8L),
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
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.I32).readNative(addr + 100L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 120L),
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
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.stAtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.stMtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.stMtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.stCtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.stCtimeNsec)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.stSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.stBlocks)
                    (PrimitiveLayouts.I32).writeNative(addr + 88L, value.stBlksize)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.stFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.stGen)
                    (PrimitiveLayouts.I32).writeNative(addr + 100L, value.stLspare)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.stBirthtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.stBirthtimeNsec)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 120L, value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}
