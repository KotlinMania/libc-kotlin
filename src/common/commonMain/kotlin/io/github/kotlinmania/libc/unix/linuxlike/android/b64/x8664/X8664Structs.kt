@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android.b64.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.DevT
import io.github.kotlinmania.libc.unix.linuxlike.android.InoT
import io.github.kotlinmania.libc.unix.linuxlike.android.StackT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Sigset64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SigsetT
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: CUlong,
    public var stMode: CUint,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: Off64T,
    public var stBlksize: CLong,
    public var stBlocks: CLong,
    public var stAtime: CLong,
    public var stAtimeNsec: CLong,
    public var stMtime: CLong,
    public var stMtimeNsec: CLong,
    public var stCtime: CLong,
    public var stCtimeNsec: CLong,
    public var unused: MutableList<CLong>,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stNlink, stMode, stUid, stGid, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, unused.toMutableList())

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat",
                    fields =
                        listOf(
                            FieldSpec("stDev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stNlink", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlocks", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused", ((3).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev"), value.stDev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno"), value.stIno)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat> = TYPE_LAYOUT
    }
}

public open class Stat64(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stNlink: CUlong,
    public var stMode: CUint,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: Off64T,
    public var stBlksize: CLong,
    public var stBlocks: CLong,
    public var stAtime: CLong,
    public var stAtimeNsec: CLong,
    public var stMtime: CLong,
    public var stMtimeNsec: CLong,
    public var stCtime: CLong,
    public var stCtimeNsec: CLong,
    public var unused: MutableList<CLong>,
) {
    public open fun clone(): Stat64 = Stat64(stDev, stIno, stNlink, stMode, stUid, stGid, stRdev, stSize, stBlksize, stBlocks, stAtime, stAtimeNsec, stMtime, stMtimeNsec, stCtime, stCtimeNsec, unused.toMutableList())

    override fun toString(): String = "stat64 { st_dev: $stDev, st_ino: $stIno, st_nlink: $stNlink, st_mode: $stMode, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_blksize: $stBlksize, st_blocks: $stBlocks, st_atime: $stAtime, st_atime_nsec: $stAtimeNsec, st_mtime: $stMtime, st_mtime_nsec: $stMtimeNsec, st_ctime: $stCtime, st_ctime_nsec: $stCtimeNsec, __unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Stat64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Stat64",
                    fields =
                        listOf(
                            FieldSpec("stDev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stNlink", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stMode", 4L, 4L),
                            FieldSpec("stUid", 4L, 4L),
                            FieldSpec("stGid", 4L, 4L),
                            FieldSpec("stRdev", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("stSize", 8L, 8L),
                            FieldSpec("stBlksize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stBlocks", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stAtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stMtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stCtimeNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("unused", ((3).toLong() * (PrimitiveLayouts.C_LONG).strideBytes), PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Stat64(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stDev"), value.stDev)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stIno"), value.stIno)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stNlink"), value.stNlink)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMode"), value.stMode)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stUid"), value.stUid)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stGid"), value.stGid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stRdev"), value.stRdev)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSize"), value.stSize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlksize"), value.stBlksize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stBlocks"), value.stBlocks)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtime"), value.stAtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stAtimeNsec"), value.stAtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtime"), value.stMtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stMtimeNsec"), value.stMtimeNsec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtime"), value.stCtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stCtimeNsec"), value.stCtimeNsec)
                    (fixedListTypeLayout(PrimitiveLayouts.C_LONG, 3)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Stat64> = TYPE_LAYOUT
    }
}

public open class LibcXmmreg(
    public var element: UIntArray,
) {
    public open fun clone(): LibcXmmreg = LibcXmmreg(element.copyOf())

    override fun toString(): String = "_libc_xmmreg { element: ${element.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcXmmreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcXmmreg",
                    fields =
                        listOf(
                            FieldSpec("element", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcXmmreg(
                        (PrimitiveArrayLayouts.uIntArray(4)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(4)).writeNative(addr, value.element)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcXmmreg> = TYPE_LAYOUT
    }
}

public open class UserRegsStruct(
    public var r15: CUlong,
    public var r14: CUlong,
    public var r13: CUlong,
    public var r12: CUlong,
    public var rbp: CUlong,
    public var rbx: CUlong,
    public var r11: CUlong,
    public var r10: CUlong,
    public var r9: CUlong,
    public var r8: CUlong,
    public var rax: CUlong,
    public var rcx: CUlong,
    public var rdx: CUlong,
    public var rsi: CUlong,
    public var rdi: CUlong,
    public var origRax: CUlong,
    public var rip: CUlong,
    public var cs: CUlong,
    public var eflags: CUlong,
    public var rsp: CUlong,
    public var ss: CUlong,
    public var fsBase: CUlong,
    public var gsBase: CUlong,
    public var ds: CUlong,
    public var es: CUlong,
    public var fs: CUlong,
    public var gs: CUlong,
) {
    public open fun clone(): UserRegsStruct = UserRegsStruct(r15, r14, r13, r12, rbp, rbx, r11, r10, r9, r8, rax, rcx, rdx, rsi, rdi, origRax, rip, cs, eflags, rsp, ss, fsBase, gsBase, ds, es, fs, gs)

    override fun toString(): String = "user_regs_struct { r15: $r15, r14: $r14, r13: $r13, r12: $r12, rbp: $rbp, rbx: $rbx, r11: $r11, r10: $r10, r9: $r9, r8: $r8, rax: $rax, rcx: $rcx, rdx: $rdx, rsi: $rsi, rdi: $rdi, orig_rax: $origRax, rip: $rip, cs: $cs, eflags: $eflags, rsp: $rsp, ss: $ss, fs_base: $fsBase, gs_base: $gsBase, ds: $ds, es: $es, fs: $fs, gs: $gs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserRegsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserRegsStruct",
                    fields =
                        listOf(
                            FieldSpec("r15", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r14", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r13", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r12", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rbp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rbx", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r11", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r10", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r9", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("r8", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rcx", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rdx", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rsi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rdi", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("origRax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rip", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("cs", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("eflags", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rsp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ss", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fsBase", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("gsBase", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("ds", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("es", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fs", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("gs", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserRegsStruct(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r15")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r14")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r13")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r12")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbx")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r11")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r10")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r9")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r8")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rax")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rcx")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdx")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdi")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("origRax")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cs")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eflags")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsp")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fsBase")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gsBase")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ds")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("es")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fs")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gs")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r15"), value.r15)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r14"), value.r14)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r13"), value.r13)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r12"), value.r12)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbp"), value.rbp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rbx"), value.rbx)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r11"), value.r11)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r10"), value.r10)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r9"), value.r9)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("r8"), value.r8)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rax"), value.rax)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rcx"), value.rcx)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdx"), value.rdx)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsi"), value.rsi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdi"), value.rdi)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("origRax"), value.origRax)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip"), value.rip)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cs"), value.cs)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("eflags"), value.eflags)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rsp"), value.rsp)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ss"), value.ss)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fsBase"), value.fsBase)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gsBase"), value.gsBase)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ds"), value.ds)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("es"), value.es)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fs"), value.fs)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("gs"), value.gs)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserRegsStruct> = TYPE_LAYOUT
    }
}

public open class User internal constructor(
    public var regs: UserRegsStruct,
    public var uFpvalid: CInt,
    public var i387: UserFpregsStruct,
    public var uTsize: CUlong,
    public var uDsize: CUlong,
    public var uSsize: CUlong,
    public var startCode: CUlong,
    public var startStack: CUlong,
    public var signal: CLong,
    public var reserved: CInt,
    uAr0CtorArg: MutPtr,
    uFpstateCtorArg: MutPtr,
    public var magic: CUlong,
    public var uComm: MutableList<CChar>,
    public var uDebugreg: MutableList<CUlong>,
    public var errorCode: CUlong,
    public var faultAddress: CUlong,
) {
    public var uAr0: MutPtr = uAr0CtorArg
        internal set

    public var uFpstate: MutPtr = uFpstateCtorArg
        internal set

    public open fun clone(): User = User(regs.clone(), uFpvalid, i387.clone(), uTsize, uDsize, uSsize, startCode, startStack, signal, reserved, uAr0, uFpstate, magic, uComm.toMutableList(), uDebugreg.toMutableList(), errorCode, faultAddress)

    override fun toString(): String = "user { regs: $regs, u_fpvalid: $uFpvalid, i387: $i387, u_tsize: $uTsize, u_dsize: $uDsize, u_ssize: $uSsize, start_code: $startCode, start_stack: $startStack, signal: $signal, __reserved: $reserved, u_ar0: $uAr0, u_fpstate: $uFpstate, magic: $magic, u_comm: $uComm, u_debugreg: $uDebugreg, error_code: $errorCode, fault_address: $faultAddress }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<User> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "User",
                    fields =
                        listOf(
                            FieldSpec("regs", UserRegsStruct.typeLayout().sizeBytes, UserRegsStruct.typeLayout().alignBytes),
                            FieldSpec("uFpvalid", 4L, 4L),
                            FieldSpec("i387", UserFpregsStruct.typeLayout().sizeBytes, UserFpregsStruct.typeLayout().alignBytes),
                            FieldSpec("uTsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("uDsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("uSsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("startCode", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("startStack", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("signal", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("reserved", 4L, 4L),
                            FieldSpec("uAr0", 8L, 8L),
                            FieldSpec("uFpstate", 8L, 8L),
                            FieldSpec("magic", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("uComm", 32L, 1L),
                            FieldSpec("uDebugreg", ((8).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("errorCode", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("faultAddress", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    User(
                        (UserRegsStruct.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("regs")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uFpvalid")),
                        (UserFpregsStruct.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("i387")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uTsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uDsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uSsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("startCode")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("startStack")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("signal")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uAr0")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uFpstate")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("magic")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uComm")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 8)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uDebugreg")).toMutableList(),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("faultAddress")),
                    )
                },
                { addr, value ->
                    (UserRegsStruct.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("regs"), value.regs)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uFpvalid"), value.uFpvalid)
                    (UserFpregsStruct.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("i387"), value.i387)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uTsize"), value.uTsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uDsize"), value.uDsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uSsize"), value.uSsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("startCode"), value.startCode)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("startStack"), value.startStack)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("signal"), value.signal)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uAr0"), value.uAr0)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uFpstate"), value.uFpstate)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("magic"), value.magic)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uComm"), value.uComm)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 8)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uDebugreg"), value.uDebugreg)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errorCode"), value.errorCode)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("faultAddress"), value.faultAddress)
                },
            )

        public fun typeLayout(): StructTypeLayout<User> = TYPE_LAYOUT

        public operator fun invoke(
            regs: UserRegsStruct,
            uFpvalid: CInt,
            i387: UserFpregsStruct,
            uTsize: CUlong,
            uDsize: CUlong,
            uSsize: CUlong,
            startCode: CUlong,
            startStack: CUlong,
            signal: CLong,
            reserved: CInt,
            uAr0: MutPtr,
            uFpstate: MutPtr,
            magic: CUlong,
            uComm: MutableList<CChar>,
            uDebugreg: MutableList<CUlong>,
            errorCode: CUlong,
            faultAddress: CUlong,
        ): User =
            User(
                regs = regs,
                uFpvalid = uFpvalid,
                i387 = i387,
                uTsize = uTsize,
                uDsize = uDsize,
                uSsize = uSsize,
                startCode = startCode,
                startStack = startStack,
                signal = signal,
                reserved = reserved,
                uAr0CtorArg = uAr0,
                uFpstateCtorArg = uFpstate,
                magic = magic,
                uComm = uComm,
                uDebugreg = uDebugreg,
                errorCode = errorCode,
                faultAddress = faultAddress,
            )
    }
}

public open class LibcFpxreg(
    public var significand: UShortArray,
    public var exponent: UShort,
    public var padding: UShortArray,
) {
    public open fun clone(): LibcFpxreg = LibcFpxreg(significand.copyOf(), exponent, padding.copyOf())

    override fun toString(): String = "_libc_fpxreg { significand: ${significand.asList()}, exponent: $exponent, __padding: ${padding.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpxreg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpxreg",
                    fields =
                        listOf(
                            FieldSpec("significand", 8L, 2L),
                            FieldSpec("exponent", 2L, 2L),
                            FieldSpec("padding", 6L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpxreg(
                        (PrimitiveArrayLayouts.uShortArray(4)).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uShortArray(3)).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uShortArray(4)).writeNative(addr, value.significand)
                    (PrimitiveLayouts.U16).writeNative(addr + 8L, value.exponent)
                    (PrimitiveArrayLayouts.uShortArray(3)).writeNative(addr + 10L, value.padding)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpxreg> = TYPE_LAYOUT
    }
}

public open class LibcFpstate(
    public var cwd: UShort,
    public var swd: UShort,
    public var ftw: UShort,
    public var fop: UShort,
    public var rip: ULong,
    public var rdp: ULong,
    public var mxcsr: UInt,
    public var mxcrMask: UInt,
    public var st: List<LibcFpxreg>,
    public var xmm: List<LibcXmmreg>,
    public var private: UIntArray,
) {
    public open fun clone(): LibcFpstate = LibcFpstate(cwd, swd, ftw, fop, rip, rdp, mxcsr, mxcrMask, st, xmm, private.copyOf())

    override fun toString(): String = "_libc_fpstate { cwd: $cwd, swd: $swd, ftw: $ftw, fop: $fop, rip: $rip, rdp: $rdp, mxcsr: $mxcsr, mxcr_mask: $mxcrMask, _st: $st, _xmm: $xmm, __private: ${private.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<LibcFpstate> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "LibcFpstate",
                    fields =
                        listOf(
                            FieldSpec("cwd", 2L, 2L),
                            FieldSpec("swd", 2L, 2L),
                            FieldSpec("ftw", 2L, 2L),
                            FieldSpec("fop", 2L, 2L),
                            FieldSpec("rip", 8L, 8L),
                            FieldSpec("rdp", 8L, 8L),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("mxcrMask", 4L, 4L),
                            FieldSpec("st", 128L, 2L),
                            FieldSpec("xmm", 256L, 4L),
                            FieldSpec("private", 96L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    LibcFpstate(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (fixedListTypeLayout(LibcFpxreg.typeLayout(), 8)).readNative(addr + 32L),
                        (fixedListTypeLayout(LibcXmmreg.typeLayout(), 16)).readNative(addr + 160L),
                        (PrimitiveArrayLayouts.uIntArray(24)).readNative(addr + 416L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.cwd)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.swd)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.ftw)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.fop)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rip)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.rdp)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.mxcsr)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.mxcrMask)
                    (fixedListTypeLayout(LibcFpxreg.typeLayout(), 8)).writeNative(addr + 32L, value.st)
                    (fixedListTypeLayout(LibcXmmreg.typeLayout(), 16)).writeNative(addr + 160L, value.xmm)
                    (PrimitiveArrayLayouts.uIntArray(24)).writeNative(addr + 416L, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<LibcFpstate> = TYPE_LAYOUT
    }
}

public open class McontextT internal constructor(
    public var gregs: LongArray,
    fpregsCtorArg: MutPtr,
    public var private: ULongArray,
) {
    public var fpregs: MutPtr = fpregsCtorArg
        internal set

    public open fun clone(): McontextT = McontextT(gregs.copyOf(), fpregs, private.copyOf())

    override fun toString(): String = "mcontext_t { gregs: ${gregs.asList()}, fpregs: $fpregs, __private: ${private.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<McontextT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "McontextT",
                    fields =
                        listOf(
                            FieldSpec("gregs", 184L, 8L),
                            FieldSpec("fpregs", 8L, 8L),
                            FieldSpec("private", 64L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    McontextT(
                        (PrimitiveArrayLayouts.longArray(23)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 184L),
                        (PrimitiveArrayLayouts.uLongArray(8)).readNative(addr + 192L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.longArray(23)).writeNative(addr, value.gregs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 184L, value.fpregs)
                    (PrimitiveArrayLayouts.uLongArray(8)).writeNative(addr + 192L, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<McontextT> = TYPE_LAYOUT

        public operator fun invoke(
            gregs: LongArray,
            fpregs: MutPtr,
            private: ULongArray,
        ): McontextT =
            McontextT(
                gregs = gregs,
                fpregsCtorArg = fpregs,
                private = private,
            )
    }
}

public open class UcontextT internal constructor(
    public var ucFlags: CUlong,
    ucLinkCtorArg: MutPtr,
    public var ucStack: StackT,
    ucMcontextCtorArg: McontextT,
    public var ucSigmask64: CAnonymousUcSigmask,
    public var fpregsMem: LibcFpstate,
) {
    public var ucLink: MutPtr = ucLinkCtorArg
        internal set

    public var ucMcontext: McontextT = ucMcontextCtorArg
        internal set

    public open fun clone(): UcontextT = UcontextT(ucFlags, ucLink, ucStack.clone(), ucMcontext.clone(), ucSigmask64, fpregsMem.clone())

    override fun toString(): String = "ucontext_t { uc_flags: $ucFlags, uc_link: $ucLink, uc_stack: $ucStack, uc_mcontext: $ucMcontext, uc_sigmask64: $ucSigmask64, __fpregs_mem: $fpregsMem }"

    public companion object {
        public operator fun invoke(
            ucFlags: CUlong,
            ucLink: MutPtr,
            ucStack: StackT,
            ucMcontext: McontextT,
            ucSigmask64: CAnonymousUcSigmask,
            fpregsMem: LibcFpstate,
        ): UcontextT =
            UcontextT(
                ucFlags = ucFlags,
                ucLinkCtorArg = ucLink,
                ucStack = ucStack,
                ucMcontextCtorArg = ucMcontext,
                ucSigmask64 = ucSigmask64,
                fpregsMem = fpregsMem,
            )
    }
}

public open class UserFpregsStruct(
    public var cwd: CUshort,
    public var swd: CUshort,
    public var ftw: CUshort,
    public var fop: CUshort,
    public var rip: CUlong,
    public var rdp: CUlong,
    public var mxcsr: CUint,
    public var mxcrMask: CUint,
    public var stSpace: MutableList<CUint>,
    public var xmmSpace: MutableList<CUint>,
    public var padding: MutableList<CUint>,
) {
    public open fun clone(): UserFpregsStruct = UserFpregsStruct(cwd, swd, ftw, fop, rip, rdp, mxcsr, mxcrMask, stSpace.toMutableList(), xmmSpace.toMutableList(), padding.toMutableList())

    override fun toString(): String = "user_fpregs_struct { cwd: $cwd, swd: $swd, ftw: $ftw, fop: $fop, rip: $rip, rdp: $rdp, mxcsr: $mxcsr, mxcr_mask: $mxcrMask, st_space: $stSpace, xmm_space: $xmmSpace, padding: $padding }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UserFpregsStruct> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UserFpregsStruct",
                    fields =
                        listOf(
                            FieldSpec("cwd", 2L, 2L),
                            FieldSpec("swd", 2L, 2L),
                            FieldSpec("ftw", 2L, 2L),
                            FieldSpec("fop", 2L, 2L),
                            FieldSpec("rip", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rdp", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("mxcsr", 4L, 4L),
                            FieldSpec("mxcrMask", 4L, 4L),
                            FieldSpec("stSpace", 128L, 4L),
                            FieldSpec("xmmSpace", 256L, 4L),
                            FieldSpec("padding", 96L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UserFpregsStruct(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdp")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mxcsr")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mxcrMask")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 32)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpace")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xmmSpace")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 24)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.cwd)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.swd)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.ftw)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.fop)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rip"), value.rip)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rdp"), value.rdp)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mxcsr"), value.mxcsr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mxcrMask"), value.mxcrMask)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 32)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stSpace"), value.stSpace)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("xmmSpace"), value.xmmSpace)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UINT, 24)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("padding"), value.padding)
                },
            )

        public fun typeLayout(): StructTypeLayout<UserFpregsStruct> = TYPE_LAYOUT
    }
}

public open class CAnonymousUcSigmask(
    public var ucSigmask: SigsetT? = null,
    public var ucSigmask64: Sigset64T? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_uc_sigmask").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: CAnonymousUcSigmask): Boolean = this.ucSigmask == other.ucSigmask

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.ucSigmask!!).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousUcSigmask -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousUcSigmask> =
            object : TypeLayout<CAnonymousUcSigmask> {
                override val alignBytes: Long = listOf((SigsetT.typeLayout()).alignBytes, (Sigset64T.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((SigsetT.typeLayout()).sizeBytes, (Sigset64T.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousUcSigmask =
                    CAnonymousUcSigmask(ucSigmask = (SigsetT.typeLayout()).readNative(addr), ucSigmask64 = (Sigset64T.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousUcSigmask) {
                    value.ucSigmask?.let { (SigsetT.typeLayout()).writeNative(addr, it) }
                    value.ucSigmask64?.let { (Sigset64T.typeLayout()).writeNative(addr, it) }
                }
            }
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
