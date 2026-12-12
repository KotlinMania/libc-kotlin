// port-lint: source new/netbsd/sys/statvfs.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.netbsd.sys.statvfs

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.libc.unix.bsd.FsidT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.FsblkcntT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.FsfilcntT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Header: `sys / statvfs.h`
//
// <https://github.com/NetBSD/src/blob/trunk/sys/sys/statvfs.h>

public val VFS_NAMELEN: Int = 32

public val VFS_MNAMELEN: Int = 1024

public open class Statvfs(
    public var fFlag: CUlong,
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fIosize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fBresvd: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFavail: FsfilcntT,
    public var fFresvd: FsfilcntT,
    public var fSyncreads: ULong,
    public var fSyncwrites: ULong,
    public var fAsyncreads: ULong,
    public var fAsyncwrites: ULong,
    public var fFsidx: FsidT,
    public var fFsid: CUlong,
    public var fNamemax: CUlong,
    public var fOwner: UidT,
    // This type is updated in a future version
    public var fSpare: UIntArray,
    public var fFstypename: UByteArray,
    public var fMntonname: UByteArray,
    public var fMntfromname: UByteArray,
) {
    public open fun clone(): Statvfs = Statvfs(fFlag, fBsize, fFrsize, fIosize, fBlocks, fBfree, fBavail, fBresvd, fFiles, fFfree, fFavail, fFresvd, fSyncreads, fSyncwrites, fAsyncreads, fAsyncwrites, fFsidx, fFsid, fNamemax, fOwner, fSpare, fFstypename, fMntonname, fMntfromname)

    override fun toString(): String = "Statvfs(fFlag=$fFlag, fBsize=$fBsize, fFrsize=$fFrsize, fIosize=$fIosize, fBlocks=$fBlocks, fBfree=$fBfree, fBavail=$fBavail, fBresvd=$fBresvd, fFiles=$fFiles, fFfree=$fFfree, fFavail=$fFavail, fFresvd=$fFresvd, fSyncreads=$fSyncreads, fSyncwrites=$fSyncwrites, fAsyncreads=$fAsyncreads, fAsyncwrites=$fAsyncwrites, fFsidx=$fFsidx, fFsid=$fFsid, fNamemax=$fNamemax, fOwner=$fOwner, fSpare=$fSpare, fFstypename=$fFstypename, fMntonname=$fMntonname, fMntfromname=$fMntfromname)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fFlag", 8L, 8L),
                            FieldSpec("fBsize", 8L, 8L),
                            FieldSpec("fFrsize", 8L, 8L),
                            FieldSpec("fIosize", 8L, 8L),
                            FieldSpec("fBlocks", 8L, 8L),
                            FieldSpec("fBfree", 8L, 8L),
                            FieldSpec("fBavail", 8L, 8L),
                            FieldSpec("fBresvd", 8L, 8L),
                            FieldSpec("fFiles", 8L, 8L),
                            FieldSpec("fFfree", 8L, 8L),
                            FieldSpec("fFavail", 8L, 8L),
                            FieldSpec("fFresvd", 8L, 8L),
                            FieldSpec("fSyncreads", 8L, 8L),
                            FieldSpec("fSyncwrites", 8L, 8L),
                            FieldSpec("fAsyncreads", 8L, 8L),
                            FieldSpec("fAsyncwrites", 8L, 8L),
                            FieldSpec("fFsidx", FsidT.typeLayout().sizeBytes, FsidT.typeLayout().alignBytes),
                            FieldSpec("fFsid", 8L, 8L),
                            FieldSpec("fNamemax", 8L, 8L),
                            FieldSpec("fOwner", 4L, 4L),
                            FieldSpec("fSpare", 16L, 4L),
                            FieldSpec("fFstypename", ((VFS_NAMELEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("fMntonname", ((VFS_MNAMELEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("fMntfromname", ((VFS_MNAMELEN).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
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
                        (FsidT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsidx")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner")),
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare")),
                        (PrimitiveArrayLayouts.uByteArray(VFS_NAMELEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename")),
                        (PrimitiveArrayLayouts.uByteArray(VFS_MNAMELEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname")),
                        (PrimitiveArrayLayouts.uByteArray(VFS_MNAMELEN)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.fFlag)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.fBsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.fFrsize)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.fIosize)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.fBlocks)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.fBfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.fBavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.fBresvd)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.fFiles)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.fFfree)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.fFavail)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.fFresvd)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.fSyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + 104L, value.fSyncwrites)
                    (PrimitiveLayouts.U64).writeNative(addr + 112L, value.fAsyncreads)
                    (PrimitiveLayouts.U64).writeNative(addr + 120L, value.fAsyncwrites)
                    (FsidT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsidx"), value.fFsidx)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fOwner"), value.fOwner)
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fSpare"), value.fSpare)
                    (PrimitiveArrayLayouts.uByteArray(VFS_NAMELEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFstypename"), value.fFstypename)
                    (PrimitiveArrayLayouts.uByteArray(VFS_MNAMELEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntonname"), value.fMntonname)
                    (PrimitiveArrayLayouts.uByteArray(VFS_MNAMELEN)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fMntfromname"), value.fMntfromname)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}
