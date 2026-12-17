@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.android

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.IFNAMSIZ
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.Timespec
import io.github.kotlinmania.libc.unix.Timeval
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.SaFamilyT
import io.github.kotlinmania.libc.unix.linuxlike.Sockaddr
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.UT_HOSTSIZE
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.UT_LINESIZE
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.UT_NAMESIZE
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.aarch64.U64
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.rustDerefPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.toUsize

// Most `* _SUPER_MAGIC` constants are defined at the `linuxLike` level; the
// following are only available on newer Linux versions than the versions
// currently used in CI in some configurations, so we define them here.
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

public open class FsidT(
    public var value: MutableList<CInt>,
) {
    public open fun clone(): FsidT = FsidT(value.toMutableList())

    override fun toString(): String = "__fsid_t { __val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FsidT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FsidT",
                    fields =
                        listOf(
                            FieldSpec("value", 8L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FsidT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsidT> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList())

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 17L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 17L, value.cCc)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Termios2(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cLine: CcT,
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios2 = Termios2(cIflag, cOflag, cCflag, cLflag, cLine, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios2 { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_line: $cLine, c_cc: $cCc, c_ispeed: $cIspeed, c_ospeed: $cOspeed }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios2",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cLine", 1L, 1L),
                            FieldSpec("cCc", 19L, 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios2(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 16L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 19)).readNative(addr + 17L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 36L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 16L, value.cLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 19)).writeNative(addr + 17L, value.cCc)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 36L, value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 40L, value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios2> = TYPE_LAYOUT
    }
}

public open class Mallinfo(
    public var arena: SizeT,
    public var ordblks: SizeT,
    public var smblks: SizeT,
    public var hblks: SizeT,
    public var hblkhd: SizeT,
    public var usmblks: SizeT,
    public var fsmblks: SizeT,
    public var uordblks: SizeT,
    public var fordblks: SizeT,
    public var keepcost: SizeT,
) {
    public open fun clone(): Mallinfo = Mallinfo(arena, ordblks, smblks, hblks, hblkhd, usmblks, fsmblks, uordblks, fordblks, keepcost)

    override fun toString(): String = "mallinfo { arena: $arena, ordblks: $ordblks, smblks: $smblks, hblks: $hblks, hblkhd: $hblkhd, usmblks: $usmblks, fsmblks: $fsmblks, uordblks: $uordblks, fordblks: $fordblks, keepcost: $keepcost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mallinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mallinfo",
                    fields =
                        listOf(
                            FieldSpec("arena", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ordblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("smblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("hblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("hblkhd", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("usmblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fsmblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("uordblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("fordblks", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("keepcost", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mallinfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("arena")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ordblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("smblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hblkhd")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("usmblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fsmblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uordblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fordblks")),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("keepcost")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("arena"), value.arena)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ordblks"), value.ordblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("smblks"), value.smblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hblks"), value.hblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("hblkhd"), value.hblkhd)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("usmblks"), value.usmblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fsmblks"), value.fsmblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("uordblks"), value.uordblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fordblks"), value.fordblks)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("keepcost"), value.keepcost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mallinfo> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
) {
    public open fun clone(): Flock = Flock(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "flock { l_type: $lType, l_whence: $lWhence, l_start: $lStart, l_len: $lLen, l_pid: $lPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lStart", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("lLen", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("lPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lStart")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lLen")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPid")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lStart"), value.lStart)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lLen"), value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lPid"), value.lPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class Flock64(
    public var lType: CShort,
    public var lWhence: CShort,
    public var lStart: KernelLoffT,
    public var lLen: KernelLoffT,
    public var lPid: KernelPidT,
) {
    public open fun clone(): Flock64 = Flock64(lType, lWhence, lStart, lLen, lPid)

    override fun toString(): String = "flock64 { l_type: $lType, l_whence: $lWhence, l_start: $lStart, l_len: $lLen, l_pid: $lPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock64",
                    fields =
                        listOf(
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock64(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.lType)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.lWhence)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 8L, value.lStart)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 16L, value.lLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.lPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock64> = TYPE_LAYOUT
    }
}

public open class CpuSetT(
    public var bits: MutableList<CpuBittype>,
) {
    public open fun clone(): CpuSetT = CpuSetT(bits.toMutableList())

    override fun toString(): String = "cpu_set_t { __bits: $bits }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuSetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuSetT",
                    fields =
                        listOf(
                            FieldSpec("bits", ((16).toLong() * (PrimitiveLayouts.C_ULONG).strideBytes), PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuSetT(
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 16)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bits")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONG, 16)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("bits"), value.bits)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuSetT> = TYPE_LAYOUT
    }
}

public open class SemT(
    public var count: CUint,
    public var reserved: MutableList<CInt>,
) {
    public open fun clone(): SemT = SemT(count, reserved.toMutableList())

    override fun toString(): String = "sem_t { count: $count, __reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemT",
                    fields =
                        listOf(
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("reserved", 12L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemT(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.count)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 3)).writeNative(addr + 4L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemT> = TYPE_LAYOUT
    }
}

public open class ExitStatus(
    public var eTermination: CShort,
    public var eExit: CShort,
) {
    public open fun clone(): ExitStatus = ExitStatus(eTermination, eExit)

    override fun toString(): String = "exit_status { e_termination: $eTermination, e_exit: $eExit }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ExitStatus> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ExitStatus",
                    fields =
                        listOf(
                            FieldSpec("eTermination", 2L, 2L),
                            FieldSpec("eExit", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ExitStatus(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.eTermination)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.eExit)
                },
            )

        public fun typeLayout(): StructTypeLayout<ExitStatus> = TYPE_LAYOUT
    }
}

public open class Statvfs(
    public var fBsize: CUlong,
    public var fFrsize: CUlong,
    public var fBlocks: FsblkcntT,
    public var fBfree: FsblkcntT,
    public var fBavail: FsblkcntT,
    public var fFiles: FsfilcntT,
    public var fFfree: FsfilcntT,
    public var fFavail: FsfilcntT,
    public var fFsid: CUlong,
    public var fFlag: CUlong,
    public var fNamemax: CUlong,
    public var fReserved: UIntArray,
) {
    public open fun clone(): Statvfs = Statvfs(fBsize, fFrsize, fBlocks, fBfree, fBavail, fFiles, fFfree, fFavail, fFsid, fFlag, fNamemax, fReserved.copyOf())

    override fun toString(): String = "statvfs { f_bsize: $fBsize, f_frsize: $fFrsize, f_blocks: $fBlocks, f_bfree: $fBfree, f_bavail: $fBavail, f_files: $fFiles, f_ffree: $fFfree, f_favail: $fFavail, f_fsid: $fFsid, f_flag: $fFlag, f_namemax: $fNamemax, __f_reserved: ${fReserved.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Statvfs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Statvfs",
                    fields =
                        listOf(
                            FieldSpec("fBsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFrsize", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBlocks", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fBavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFiles", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFfree", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFavail", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFsid", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fFlag", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fNamemax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("fReserved", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Statvfs(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax")),
                        (PrimitiveArrayLayouts.uIntArray(6)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBsize"), value.fBsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFrsize"), value.fFrsize)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBlocks"), value.fBlocks)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBfree"), value.fBfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fBavail"), value.fBavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFiles"), value.fFiles)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFfree"), value.fFfree)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFavail"), value.fFavail)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFsid"), value.fFsid)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fFlag"), value.fFlag)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fNamemax"), value.fNamemax)
                    (PrimitiveArrayLayouts.uIntArray(6)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fReserved"), value.fReserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Statvfs> = TYPE_LAYOUT
    }
}

public open class SignalfdSiginfo(
    public var ssiSigno: UInt,
    public var ssiErrno: Int,
    public var ssiCode: Int,
    public var ssiPid: UInt,
    public var ssiUid: UInt,
    public var ssiFd: Int,
    public var ssiTid: UInt,
    public var ssiBand: UInt,
    public var ssiOverrun: UInt,
    public var ssiTrapno: UInt,
    public var ssiStatus: Int,
    public var ssiInt: Int,
    public var ssiPtr: CUlonglong,
    public var ssiUtime: CUlonglong,
    public var ssiStime: CUlonglong,
    public var ssiAddr: CUlonglong,
    public var ssiAddrLsb: UShort,
    public var pad2: UShort,
    public var ssiSyscall: Int,
    public var ssiCallAddr: ULong,
    public var ssiArch: UInt,
    public var pad: UByteArray,
) {
    public open fun clone(): SignalfdSiginfo = SignalfdSiginfo(ssiSigno, ssiErrno, ssiCode, ssiPid, ssiUid, ssiFd, ssiTid, ssiBand, ssiOverrun, ssiTrapno, ssiStatus, ssiInt, ssiPtr, ssiUtime, ssiStime, ssiAddr, ssiAddrLsb, pad2, ssiSyscall, ssiCallAddr, ssiArch, pad.copyOf())

    override fun toString(): String = "signalfd_siginfo { ssi_signo: $ssiSigno, ssi_errno: $ssiErrno, ssi_code: $ssiCode, ssi_pid: $ssiPid, ssi_uid: $ssiUid, ssi_fd: $ssiFd, ssi_tid: $ssiTid, ssi_band: $ssiBand, ssi_overrun: $ssiOverrun, ssi_trapno: $ssiTrapno, ssi_status: $ssiStatus, ssi_int: $ssiInt, ssi_ptr: $ssiPtr, ssi_utime: $ssiUtime, ssi_stime: $ssiStime, ssi_addr: $ssiAddr, ssi_addr_lsb: $ssiAddrLsb, _pad2: $pad2, ssi_syscall: $ssiSyscall, ssi_call_addr: $ssiCallAddr, ssi_arch: $ssiArch, _pad: ${pad.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SignalfdSiginfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SignalfdSiginfo",
                    fields =
                        listOf(
                            FieldSpec("ssiSigno", 4L, 4L),
                            FieldSpec("ssiErrno", 4L, 4L),
                            FieldSpec("ssiCode", 4L, 4L),
                            FieldSpec("ssiPid", 4L, 4L),
                            FieldSpec("ssiUid", 4L, 4L),
                            FieldSpec("ssiFd", 4L, 4L),
                            FieldSpec("ssiTid", 4L, 4L),
                            FieldSpec("ssiBand", 4L, 4L),
                            FieldSpec("ssiOverrun", 4L, 4L),
                            FieldSpec("ssiTrapno", 4L, 4L),
                            FieldSpec("ssiStatus", 4L, 4L),
                            FieldSpec("ssiInt", 4L, 4L),
                            FieldSpec("ssiPtr", 8L, 8L),
                            FieldSpec("ssiUtime", 8L, 8L),
                            FieldSpec("ssiStime", 8L, 8L),
                            FieldSpec("ssiAddr", 8L, 8L),
                            FieldSpec("ssiAddrLsb", 2L, 2L),
                            FieldSpec("pad2", 2L, 2L),
                            FieldSpec("ssiSyscall", 4L, 4L),
                            FieldSpec("ssiCallAddr", 8L, 8L),
                            FieldSpec("ssiArch", 4L, 4L),
                            FieldSpec("pad", 28L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SignalfdSiginfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 48L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 56L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 64L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 72L),
                        (PrimitiveLayouts.U16).readNative(addr + 80L),
                        (PrimitiveLayouts.U16).readNative(addr + 82L),
                        (PrimitiveLayouts.I32).readNative(addr + 84L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveArrayLayouts.uByteArray(28)).readNative(addr + 100L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ssiSigno)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.ssiErrno)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.ssiCode)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.ssiPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.ssiUid)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.ssiFd)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.ssiTid)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ssiBand)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.ssiOverrun)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.ssiTrapno)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.ssiStatus)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.ssiInt)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 48L, value.ssiPtr)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 56L, value.ssiUtime)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 64L, value.ssiStime)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 72L, value.ssiAddr)
                    (PrimitiveLayouts.U16).writeNative(addr + 80L, value.ssiAddrLsb)
                    (PrimitiveLayouts.U16).writeNative(addr + 82L, value.pad2)
                    (PrimitiveLayouts.I32).writeNative(addr + 84L, value.ssiSyscall)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.ssiCallAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.ssiArch)
                    (PrimitiveArrayLayouts.uByteArray(28)).writeNative(addr + 100L, value.pad)
                },
            )

        public fun typeLayout(): StructTypeLayout<SignalfdSiginfo> = TYPE_LAYOUT
    }
}

public open class Itimerspec(
    public var itInterval: Timespec,
    public var itValue: Timespec,
) {
    public open fun clone(): Itimerspec = Itimerspec(itInterval.clone(), itValue.clone())

    override fun toString(): String = "itimerspec { it_interval: $itInterval, it_value: $itValue }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Itimerspec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Itimerspec",
                    fields =
                        listOf(
                            FieldSpec("itInterval", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("itValue", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Itimerspec(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval")),
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itInterval"), value.itInterval)
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("itValue"), value.itValue)
                },
            )

        public fun typeLayout(): StructTypeLayout<Itimerspec> = TYPE_LAYOUT
    }
}

public open class Genlmsghdr(
    public var cmd: UByte,
    public var version: UByte,
    public var reserved: UShort,
) {
    public open fun clone(): Genlmsghdr = Genlmsghdr(cmd, version, reserved)

    override fun toString(): String = "genlmsghdr { cmd: $cmd, version: $version, reserved: $reserved }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Genlmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Genlmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmd", 1L, 1L),
                            FieldSpec("version", 1L, 1L),
                            FieldSpec("reserved", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Genlmsghdr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.cmd)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.version)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.reserved)
                },
            )

        public fun typeLayout(): StructTypeLayout<Genlmsghdr> = TYPE_LAYOUT
    }
}

public open class Nlmsghdr(
    public var nlmsgLen: UInt,
    public var nlmsgType: UShort,
    public var nlmsgFlags: UShort,
    public var nlmsgSeq: UInt,
    public var nlmsgPid: UInt,
) {
    public open fun clone(): Nlmsghdr = Nlmsghdr(nlmsgLen, nlmsgType, nlmsgFlags, nlmsgSeq, nlmsgPid)

    override fun toString(): String = "nlmsghdr { nlmsg_len: $nlmsgLen, nlmsg_type: $nlmsgType, nlmsg_flags: $nlmsgFlags, nlmsg_seq: $nlmsgSeq, nlmsg_pid: $nlmsgPid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlmsghdr",
                    fields =
                        listOf(
                            FieldSpec("nlmsgLen", 4L, 4L),
                            FieldSpec("nlmsgType", 2L, 2L),
                            FieldSpec("nlmsgFlags", 2L, 2L),
                            FieldSpec("nlmsgSeq", 4L, 4L),
                            FieldSpec("nlmsgPid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlmsghdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.nlmsgLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.nlmsgType)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.nlmsgFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nlmsgSeq)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.nlmsgPid)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlmsghdr> = TYPE_LAYOUT
    }
}

public open class Nlmsgerr(
    public var error: CInt,
    public var msg: Nlmsghdr,
) {
    public open fun clone(): Nlmsgerr = Nlmsgerr(error, msg.clone())

    override fun toString(): String = "nlmsgerr { error: $error, msg: $msg }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlmsgerr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlmsgerr",
                    fields =
                        listOf(
                            FieldSpec("error", 4L, 4L),
                            FieldSpec("msg", 16L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlmsgerr(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (Nlmsghdr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.error)
                    (Nlmsghdr.typeLayout()).writeNative(addr + 4L, value.msg)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlmsgerr> = TYPE_LAYOUT
    }
}

public open class NlPktinfo(
    public var group: UInt,
) {
    public open fun clone(): NlPktinfo = NlPktinfo(group)

    override fun toString(): String = "nl_pktinfo { group: $group }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NlPktinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NlPktinfo",
                    fields =
                        listOf(
                            FieldSpec("group", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NlPktinfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.group)
                },
            )

        public fun typeLayout(): StructTypeLayout<NlPktinfo> = TYPE_LAYOUT
    }
}

public open class NlMmapReq(
    public var nmBlockSize: CUint,
    public var nmBlockNr: CUint,
    public var nmFrameSize: CUint,
    public var nmFrameNr: CUint,
) {
    public open fun clone(): NlMmapReq = NlMmapReq(nmBlockSize, nmBlockNr, nmFrameSize, nmFrameNr)

    override fun toString(): String = "nl_mmap_req { nm_block_size: $nmBlockSize, nm_block_nr: $nmBlockNr, nm_frame_size: $nmFrameSize, nm_frame_nr: $nmFrameNr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NlMmapReq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NlMmapReq",
                    fields =
                        listOf(
                            FieldSpec("nmBlockSize", 4L, 4L),
                            FieldSpec("nmBlockNr", 4L, 4L),
                            FieldSpec("nmFrameSize", 4L, 4L),
                            FieldSpec("nmFrameNr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NlMmapReq(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.nmBlockSize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.nmBlockNr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.nmFrameSize)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.nmFrameNr)
                },
            )

        public fun typeLayout(): StructTypeLayout<NlMmapReq> = TYPE_LAYOUT
    }
}

public open class NlMmapHdr(
    public var nmStatus: CUint,
    public var nmLen: CUint,
    public var nmGroup: UInt,
    public var nmPid: UInt,
    public var nmUid: UInt,
    public var nmGid: UInt,
) {
    public open fun clone(): NlMmapHdr = NlMmapHdr(nmStatus, nmLen, nmGroup, nmPid, nmUid, nmGid)

    override fun toString(): String = "nl_mmap_hdr { nm_status: $nmStatus, nm_len: $nmLen, nm_group: $nmGroup, nm_pid: $nmPid, nm_uid: $nmUid, nm_gid: $nmGid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<NlMmapHdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "NlMmapHdr",
                    fields =
                        listOf(
                            FieldSpec("nmStatus", 4L, 4L),
                            FieldSpec("nmLen", 4L, 4L),
                            FieldSpec("nmGroup", 4L, 4L),
                            FieldSpec("nmPid", 4L, 4L),
                            FieldSpec("nmUid", 4L, 4L),
                            FieldSpec("nmGid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    NlMmapHdr(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.nmStatus)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.nmLen)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nmGroup)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.nmPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.nmUid)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.nmGid)
                },
            )

        public fun typeLayout(): StructTypeLayout<NlMmapHdr> = TYPE_LAYOUT
    }
}

public open class Nlattr(
    public var nlaLen: UShort,
    public var nlaType: UShort,
) {
    public open fun clone(): Nlattr = Nlattr(nlaLen, nlaType)

    override fun toString(): String = "nlattr { nla_len: $nlaLen, nla_type: $nlaType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Nlattr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Nlattr",
                    fields =
                        listOf(
                            FieldSpec("nlaLen", 2L, 2L),
                            FieldSpec("nlaType", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Nlattr(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nlaLen)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.nlaType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Nlattr> = TYPE_LAYOUT
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CInt,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr.clone(), ipi6Ifindex)

    override fun toString(): String = "in6_pktinfo { ipi6_addr: $ipi6Addr, ipi6_ifindex: $ipi6Ifindex }"

    public companion object
}

public open class InotifyEvent(
    public var wd: CInt,
    public var mask: UInt,
    public var cookie: UInt,
    public var len: UInt,
) {
    public open fun clone(): InotifyEvent = InotifyEvent(wd, mask, cookie, len)

    override fun toString(): String = "inotify_event { wd: $wd, mask: $mask, cookie: $cookie, len: $len }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InotifyEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InotifyEvent",
                    fields =
                        listOf(
                            FieldSpec("wd", 4L, 4L),
                            FieldSpec("mask", 4L, 4L),
                            FieldSpec("cookie", 4L, 4L),
                            FieldSpec("len", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InotifyEvent(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.wd)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.mask)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cookie)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.len)
                },
            )

        public fun typeLayout(): StructTypeLayout<InotifyEvent> = TYPE_LAYOUT
    }
}

public open class SockExtendedErr(
    public var eeErrno: UInt,
    public var eeOrigin: UByte,
    public var eeType: UByte,
    public var eeCode: UByte,
    public var eePad: UByte,
    public var eeInfo: UInt,
    public var eeData: UInt,
) {
    public open fun clone(): SockExtendedErr = SockExtendedErr(eeErrno, eeOrigin, eeType, eeCode, eePad, eeInfo, eeData)

    override fun toString(): String = "sock_extended_err { ee_errno: $eeErrno, ee_origin: $eeOrigin, ee_type: $eeType, ee_code: $eeCode, ee_pad: $eePad, ee_info: $eeInfo, ee_data: $eeData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockExtendedErr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockExtendedErr",
                    fields =
                        listOf(
                            FieldSpec("eeErrno", 4L, 4L),
                            FieldSpec("eeOrigin", 1L, 1L),
                            FieldSpec("eeType", 1L, 1L),
                            FieldSpec("eeCode", 1L, 1L),
                            FieldSpec("eePad", 1L, 1L),
                            FieldSpec("eeInfo", 4L, 4L),
                            FieldSpec("eeData", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockExtendedErr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 4L),
                        (PrimitiveLayouts.U8).readNative(addr + 5L),
                        (PrimitiveLayouts.U8).readNative(addr + 6L),
                        (PrimitiveLayouts.U8).readNative(addr + 7L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.eeErrno)
                    (PrimitiveLayouts.U8).writeNative(addr + 4L, value.eeOrigin)
                    (PrimitiveLayouts.U8).writeNative(addr + 5L, value.eeType)
                    (PrimitiveLayouts.U8).writeNative(addr + 6L, value.eeCode)
                    (PrimitiveLayouts.U8).writeNative(addr + 7L, value.eePad)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.eeInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.eeData)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockExtendedErr> = TYPE_LAYOUT
    }
}

public open class RegexT internal constructor(
    public var reMagic: CInt,
    public var reNsub: SizeT,
    reEndpCtorArg: ConstPtr,
    reGutsCtorArg: MutPtr,
) {
    public var reEndp: ConstPtr = reEndpCtorArg
        internal set

    public var reGuts: MutPtr = reGutsCtorArg
        internal set

    public open fun clone(): RegexT = RegexT(reMagic, reNsub, reEndp, reGuts)

    override fun toString(): String = "regex_t { re_magic: $reMagic, re_nsub: $reNsub, re_endp: $reEndp, re_guts: $reGuts }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegexT",
                    fields =
                        listOf(
                            FieldSpec("reMagic", 4L, 4L),
                            FieldSpec("reNsub", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("reEndp", 8L, 8L),
                            FieldSpec("reGuts", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegexT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub")),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reEndp")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reGuts")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.reMagic)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reNsub"), value.reNsub)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reEndp"), value.reEndp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reGuts"), value.reGuts)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegexT> = TYPE_LAYOUT

        public operator fun invoke(
            reMagic: CInt,
            reNsub: SizeT,
            reEndp: ConstPtr,
            reGuts: MutPtr,
        ): RegexT =
            RegexT(
                reMagic = reMagic,
                reNsub = reNsub,
                reEndpCtorArg = reEndp,
                reGutsCtorArg = reGuts,
            )
    }
}

public open class RegmatchT(
    public var rmSo: SsizeT,
    public var rmEo: SsizeT,
) {
    public open fun clone(): RegmatchT = RegmatchT(rmSo, rmEo)

    override fun toString(): String = "regmatch_t { rm_so: $rmSo, rm_eo: $rmEo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RegmatchT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RegmatchT",
                    fields =
                        listOf(
                            FieldSpec("rmSo", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                            FieldSpec("rmEo", PrimitiveLayouts.ISIZE.sizeBytes, PrimitiveLayouts.ISIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RegmatchT(
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmSo")),
                        (PrimitiveLayouts.ISIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmEo")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmSo"), value.rmSo)
                    (PrimitiveLayouts.ISIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rmEo"), value.rmEo)
                },
            )

        public fun typeLayout(): StructTypeLayout<RegmatchT> = TYPE_LAYOUT
    }
}

public open class SockaddrVm(
    public var svmFamily: SaFamilyT,
    public var svmReserved1: CUshort,
    public var svmPort: CUint,
    public var svmCid: CUint,
    public var svmZero: UByteArray,
) {
    public open fun clone(): SockaddrVm = SockaddrVm(svmFamily, svmReserved1, svmPort, svmCid, svmZero.copyOf())

    override fun toString(): String = "sockaddr_vm { svm_family: $svmFamily, svm_reserved1: $svmReserved1, svm_port: $svmPort, svm_cid: $svmCid, svm_zero: ${svmZero.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrVm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrVm",
                    fields =
                        listOf(
                            FieldSpec("svmFamily", 2L, 2L),
                            FieldSpec("svmReserved1", 2L, 2L),
                            FieldSpec("svmPort", 4L, 4L),
                            FieldSpec("svmCid", 4L, 4L),
                            FieldSpec("svmZero", 4L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrVm(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveArrayLayouts.uByteArray(4)).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.svmFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.svmReserved1)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.svmPort)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.svmCid)
                    (PrimitiveArrayLayouts.uByteArray(4)).writeNative(addr + 12L, value.svmZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrVm> = TYPE_LAYOUT
    }
}

// linux/elf.h
public open class Elf32Phdr(
    public var pType: Elf32Word,
    public var pOffset: Elf32Off,
    public var pVaddr: Elf32Addr,
    public var pPaddr: Elf32Addr,
    public var pFilesz: Elf32Word,
    public var pMemsz: Elf32Word,
    public var pFlags: Elf32Word,
    public var pAlign: Elf32Word,
) {
    public open fun clone(): Elf32Phdr = Elf32Phdr(pType, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pFlags, pAlign)

    override fun toString(): String = "Elf32_Phdr { p_type: $pType, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_flags: $pFlags, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pOffset", 4L, 4L),
                            FieldSpec("pVaddr", 4L, 4L),
                            FieldSpec("pPaddr", 4L, 4L),
                            FieldSpec("pFilesz", 4L, 4L),
                            FieldSpec("pMemsz", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pAlign", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pVaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.pPaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pFilesz)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pMemsz)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.pFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Phdr> = TYPE_LAYOUT
    }
}

public open class Elf64Phdr(
    public var pType: Elf64Word,
    public var pFlags: Elf64Word,
    public var pOffset: Elf64Off,
    public var pVaddr: Elf64Addr,
    public var pPaddr: Elf64Addr,
    public var pFilesz: Elf64Xword,
    public var pMemsz: Elf64Xword,
    public var pAlign: Elf64Xword,
) {
    public open fun clone(): Elf64Phdr = Elf64Phdr(pType, pFlags, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pAlign)

    override fun toString(): String = "Elf64_Phdr { p_type: $pType, p_flags: $pFlags, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pOffset", 8L, 8L),
                            FieldSpec("pVaddr", 8L, 8L),
                            FieldSpec("pPaddr", 8L, 8L),
                            FieldSpec("pFilesz", 8L, 8L),
                            FieldSpec("pMemsz", 8L, 8L),
                            FieldSpec("pAlign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pVaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.pPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pFilesz)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pMemsz)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Phdr> = TYPE_LAYOUT
    }
}

// link.h
public open class DlPhdrInfo internal constructor(
    public var dlpiAddr: Elf64Addr,
    dlpiNameCtorArg: ConstPtr,
    dlpiPhdrCtorArg: ConstPtr,
    public var dlpiPhnum: Elf64Half,
    // These fields were added in Android R
    public var dlpiAdds: CUlonglong,
    public var dlpiSubs: CUlonglong,
    public var dlpiTlsModid: SizeT,
    dlpiTlsDataCtorArg: MutPtr,
) {
    public var dlpiName: ConstPtr = dlpiNameCtorArg
        internal set

    public var dlpiPhdr: ConstPtr = dlpiPhdrCtorArg
        internal set

    public var dlpiTlsData: MutPtr = dlpiTlsDataCtorArg
        internal set

    public open fun clone(): DlPhdrInfo = DlPhdrInfo(dlpiAddr, dlpiName, dlpiPhdr, dlpiPhnum, dlpiAdds, dlpiSubs, dlpiTlsModid, dlpiTlsData)

    override fun toString(): String = "dl_phdr_info { dlpi_addr: $dlpiAddr, dlpi_name: $dlpiName, dlpi_phdr: $dlpiPhdr, dlpi_phnum: $dlpiPhnum, dlpi_adds: $dlpiAdds, dlpi_subs: $dlpiSubs, dlpi_tls_modid: $dlpiTlsModid, dlpi_tls_data: $dlpiTlsData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlPhdrInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlPhdrInfo",
                    fields =
                        listOf(
                            FieldSpec("dlpiAddr", 8L, 8L),
                            FieldSpec("dlpiName", 8L, 8L),
                            FieldSpec("dlpiPhdr", 8L, 8L),
                            FieldSpec("dlpiPhnum", 2L, 2L),
                            FieldSpec("dlpiAdds", 8L, 8L),
                            FieldSpec("dlpiSubs", 8L, 8L),
                            FieldSpec("dlpiTlsModid", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("dlpiTlsData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlPhdrInfo(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 24L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 32L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 40L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsModid")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsData")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dlpiAddr)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.dlpiName)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dlpiPhdr)
                    (PrimitiveLayouts.U16).writeNative(addr + 24L, value.dlpiPhnum)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 32L, value.dlpiAdds)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 40L, value.dlpiSubs)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsModid"), value.dlpiTlsModid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dlpiTlsData"), value.dlpiTlsData)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlPhdrInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dlpiAddr: Elf64Addr,
            dlpiName: ConstPtr,
            dlpiPhdr: ConstPtr,
            dlpiPhnum: Elf64Half,
            dlpiAdds: CUlonglong,
            dlpiSubs: CUlonglong,
            dlpiTlsModid: SizeT,
            dlpiTlsData: MutPtr,
        ): DlPhdrInfo =
            DlPhdrInfo(
                dlpiAddr = dlpiAddr,
                dlpiNameCtorArg = dlpiName,
                dlpiPhdrCtorArg = dlpiPhdr,
                dlpiPhnum = dlpiPhnum,
                dlpiAdds = dlpiAdds,
                dlpiSubs = dlpiSubs,
                dlpiTlsModid = dlpiTlsModid,
                dlpiTlsDataCtorArg = dlpiTlsData,
            )
    }
}

// linux/seccomp.h
public open class SeccompData(
    public var nr: CInt,
    public var arch: U32,
    public var instructionPointer: U64,
    public var args: MutableList<U64>,
) {
    public open fun clone(): SeccompData = SeccompData(nr, arch, instructionPointer, args.toMutableList())

    override fun toString(): String = "seccomp_data { nr: $nr, arch: $arch, instruction_pointer: $instructionPointer, args: $args }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompData> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompData",
                    fields =
                        listOf(
                            FieldSpec("nr", 4L, 4L),
                            FieldSpec("arch", 4L, 4L),
                            FieldSpec("instructionPointer", 8L, 8L),
                            FieldSpec("args", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompData(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 6)).readNative(addr + 16L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.nr)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.arch)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.instructionPointer)
                    (fixedListTypeLayout(PrimitiveLayouts.C_ULONGLONG, 6)).writeNative(addr + 16L, value.args)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompData> = TYPE_LAYOUT
    }
}

public open class SeccompMetadata(
    public var filterOff: U64,
    public var flags: U64,
) {
    public open fun clone(): SeccompMetadata = SeccompMetadata(filterOff, flags)

    override fun toString(): String = "seccomp_metadata { filter_off: $filterOff, flags: $flags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SeccompMetadata> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SeccompMetadata",
                    fields =
                        listOf(
                            FieldSpec("filterOff", 8L, 8L),
                            FieldSpec("flags", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SeccompMetadata(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.filterOff)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.flags)
                },
            )

        public fun typeLayout(): StructTypeLayout<SeccompMetadata> = TYPE_LAYOUT
    }
}

public open class PtracePeeksiginfoArgs(
    public var off: U64,
    public var flags: U32,
    public var nr: S32,
) {
    public open fun clone(): PtracePeeksiginfoArgs = PtracePeeksiginfoArgs(off, flags, nr)

    override fun toString(): String = "ptrace_peeksiginfo_args { off: $off, flags: $flags, nr: $nr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtracePeeksiginfoArgs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtracePeeksiginfoArgs",
                    fields =
                        listOf(
                            FieldSpec("off", 8L, 8L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("nr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtracePeeksiginfoArgs(
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr, value.off)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.flags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.nr)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtracePeeksiginfoArgs> = TYPE_LAYOUT
    }
}

// linux/input.h
public open class InputEvent(
    public var time: Timeval,
    public var type: U16,
    public var code: U16,
    public var value: S32,
) {
    public open fun clone(): InputEvent = InputEvent(time.clone(), type, code, value)

    override fun toString(): String = "input_event { time: $time, type_: $type, code: $code, value: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputEvent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputEvent",
                    fields =
                        listOf(
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputEvent(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("type"), value.type)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("code"), value.code)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("value"), value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputEvent> = TYPE_LAYOUT
    }
}

public open class InputId(
    public var bustype: U16,
    public var vendor: U16,
    public var product: U16,
    public var version: U16,
) {
    public open fun clone(): InputId = InputId(bustype, vendor, product, version)

    override fun toString(): String = "input_id { bustype: $bustype, vendor: $vendor, product: $product, version: $version }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputId> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputId",
                    fields =
                        listOf(
                            FieldSpec("bustype", 2L, 2L),
                            FieldSpec("vendor", 2L, 2L),
                            FieldSpec("product", 2L, 2L),
                            FieldSpec("version", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputId(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.bustype)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.vendor)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.product)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.version)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputId> = TYPE_LAYOUT
    }
}

public open class InputAbsinfo(
    public var value: S32,
    public var minimum: S32,
    public var maximum: S32,
    public var fuzz: S32,
    public var flat: S32,
    public var resolution: S32,
) {
    public open fun clone(): InputAbsinfo = InputAbsinfo(value, minimum, maximum, fuzz, flat, resolution)

    override fun toString(): String = "input_absinfo { value: $value, minimum: $minimum, maximum: $maximum, fuzz: $fuzz, flat: $flat, resolution: $resolution }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputAbsinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputAbsinfo",
                    fields =
                        listOf(
                            FieldSpec("value", 4L, 4L),
                            FieldSpec("minimum", 4L, 4L),
                            FieldSpec("maximum", 4L, 4L),
                            FieldSpec("fuzz", 4L, 4L),
                            FieldSpec("flat", 4L, 4L),
                            FieldSpec("resolution", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputAbsinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.value)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.minimum)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.maximum)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.fuzz)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.flat)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.resolution)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputAbsinfo> = TYPE_LAYOUT
    }
}

public open class InputKeymapEntry(
    public var flags: U8,
    public var len: U8,
    public var index: U16,
    public var keycode: U32,
    public var scancode: MutableList<U8>,
) {
    public open fun clone(): InputKeymapEntry = InputKeymapEntry(flags, len, index, keycode, scancode.toMutableList())

    override fun toString(): String = "input_keymap_entry { flags: $flags, len: $len, index: $index, keycode: $keycode, scancode: $scancode }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputKeymapEntry> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputKeymapEntry",
                    fields =
                        listOf(
                            FieldSpec("flags", 1L, 1L),
                            FieldSpec("len", 1L, 1L),
                            FieldSpec("index", 2L, 2L),
                            FieldSpec("keycode", 4L, 4L),
                            FieldSpec("scancode", 32L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputKeymapEntry(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 32)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.flags)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.len)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.index)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.keycode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 32)).writeNative(addr + 8L, value.scancode)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputKeymapEntry> = TYPE_LAYOUT
    }
}

public open class InputMask(
    public var type: U32,
    public var codesSize: U32,
    public var codesPtr: U64,
) {
    public open fun clone(): InputMask = InputMask(type, codesSize, codesPtr)

    override fun toString(): String = "input_mask { type_: $type, codes_size: $codesSize, codes_ptr: $codesPtr }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InputMask> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InputMask",
                    fields =
                        listOf(
                            FieldSpec("type", 4L, 4L),
                            FieldSpec("codesSize", 4L, 4L),
                            FieldSpec("codesPtr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InputMask(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_ULONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.type)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.codesSize)
                    (PrimitiveLayouts.C_ULONGLONG).writeNative(addr + 8L, value.codesPtr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InputMask> = TYPE_LAYOUT
    }
}

public open class FfReplay(
    public var length: U16,
    public var delay: U16,
) {
    public open fun clone(): FfReplay = FfReplay(length, delay)

    override fun toString(): String = "ff_replay { length: $length, delay: $delay }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfReplay> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfReplay",
                    fields =
                        listOf(
                            FieldSpec("length", 2L, 2L),
                            FieldSpec("delay", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfReplay(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.length)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.delay)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfReplay> = TYPE_LAYOUT
    }
}

public open class FfTrigger(
    public var button: U16,
    public var interval: U16,
) {
    public open fun clone(): FfTrigger = FfTrigger(button, interval)

    override fun toString(): String = "ff_trigger { button: $button, interval: $interval }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfTrigger> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfTrigger",
                    fields =
                        listOf(
                            FieldSpec("button", 2L, 2L),
                            FieldSpec("interval", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfTrigger(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.button)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.interval)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfTrigger> = TYPE_LAYOUT
    }
}

public open class FfEnvelope(
    public var attackLength: U16,
    public var attackLevel: U16,
    public var fadeLength: U16,
    public var fadeLevel: U16,
) {
    public open fun clone(): FfEnvelope = FfEnvelope(attackLength, attackLevel, fadeLength, fadeLevel)

    override fun toString(): String = "ff_envelope { attack_length: $attackLength, attack_level: $attackLevel, fade_length: $fadeLength, fade_level: $fadeLevel }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfEnvelope> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfEnvelope",
                    fields =
                        listOf(
                            FieldSpec("attackLength", 2L, 2L),
                            FieldSpec("attackLevel", 2L, 2L),
                            FieldSpec("fadeLength", 2L, 2L),
                            FieldSpec("fadeLevel", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfEnvelope(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.attackLength)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.attackLevel)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.fadeLength)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.fadeLevel)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEnvelope> = TYPE_LAYOUT
    }
}

public open class FfConstantEffect(
    public var level: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfConstantEffect = FfConstantEffect(level, envelope.clone())

    override fun toString(): String = "ff_constant_effect { level: $level, envelope: $envelope }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfConstantEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfConstantEffect",
                    fields =
                        listOf(
                            FieldSpec("level", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfConstantEffect(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (FfEnvelope.typeLayout()).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.level)
                    (FfEnvelope.typeLayout()).writeNative(addr + 2L, value.envelope)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfConstantEffect> = TYPE_LAYOUT
    }
}

public open class FfRampEffect(
    public var startLevel: S16,
    public var endLevel: S16,
    public var envelope: FfEnvelope,
) {
    public open fun clone(): FfRampEffect = FfRampEffect(startLevel, endLevel, envelope.clone())

    override fun toString(): String = "ff_ramp_effect { start_level: $startLevel, end_level: $endLevel, envelope: $envelope }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfRampEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfRampEffect",
                    fields =
                        listOf(
                            FieldSpec("startLevel", 2L, 2L),
                            FieldSpec("endLevel", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfRampEffect(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (FfEnvelope.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.startLevel)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.endLevel)
                    (FfEnvelope.typeLayout()).writeNative(addr + 4L, value.envelope)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfRampEffect> = TYPE_LAYOUT
    }
}

public open class FfConditionEffect(
    public var rightSaturation: U16,
    public var leftSaturation: U16,
    public var rightCoeff: S16,
    public var leftCoeff: S16,
    public var deadband: U16,
    public var center: S16,
) {
    public open fun clone(): FfConditionEffect = FfConditionEffect(rightSaturation, leftSaturation, rightCoeff, leftCoeff, deadband, center)

    override fun toString(): String = "ff_condition_effect { right_saturation: $rightSaturation, left_saturation: $leftSaturation, right_coeff: $rightCoeff, left_coeff: $leftCoeff, deadband: $deadband, center: $center }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfConditionEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfConditionEffect",
                    fields =
                        listOf(
                            FieldSpec("rightSaturation", 2L, 2L),
                            FieldSpec("leftSaturation", 2L, 2L),
                            FieldSpec("rightCoeff", 2L, 2L),
                            FieldSpec("leftCoeff", 2L, 2L),
                            FieldSpec("deadband", 2L, 2L),
                            FieldSpec("center", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfConditionEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 10L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.rightSaturation)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.leftSaturation)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.rightCoeff)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.leftCoeff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 8L, value.deadband)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 10L, value.center)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfConditionEffect> = TYPE_LAYOUT
    }
}

public open class FfPeriodicEffect internal constructor(
    public var waveform: U16,
    public var period: U16,
    public var magnitude: S16,
    public var offset: S16,
    public var phase: U16,
    public var envelope: FfEnvelope,
    public var customLen: U32,
    customDataCtorArg: MutPtr,
) {
    public var customData: MutPtr = customDataCtorArg
        internal set

    public open fun clone(): FfPeriodicEffect = FfPeriodicEffect(waveform, period, magnitude, offset, phase, envelope.clone(), customLen, customData)

    override fun toString(): String = "ff_periodic_effect { waveform: $waveform, period: $period, magnitude: $magnitude, offset: $offset, phase: $phase, envelope: $envelope, custom_len: $customLen, custom_data: $customData }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfPeriodicEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfPeriodicEffect",
                    fields =
                        listOf(
                            FieldSpec("waveform", 2L, 2L),
                            FieldSpec("period", 2L, 2L),
                            FieldSpec("magnitude", 2L, 2L),
                            FieldSpec("offset", 2L, 2L),
                            FieldSpec("phase", 2L, 2L),
                            FieldSpec("envelope", 8L, 2L),
                            FieldSpec("customLen", 4L, 4L),
                            FieldSpec("customData", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfPeriodicEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 8L),
                        (FfEnvelope.typeLayout()).readNative(addr + 10L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.waveform)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.period)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.magnitude)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.offset)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 8L, value.phase)
                    (FfEnvelope.typeLayout()).writeNative(addr + 10L, value.envelope)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 20L, value.customLen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.customData)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfPeriodicEffect> = TYPE_LAYOUT

        public operator fun invoke(
            waveform: U16,
            period: U16,
            magnitude: S16,
            offset: S16,
            phase: U16,
            envelope: FfEnvelope,
            customLen: U32,
            customData: MutPtr,
        ): FfPeriodicEffect =
            FfPeriodicEffect(
                waveform = waveform,
                period = period,
                magnitude = magnitude,
                offset = offset,
                phase = phase,
                envelope = envelope,
                customLen = customLen,
                customDataCtorArg = customData,
            )
    }
}

public open class FfRumbleEffect(
    public var strongMagnitude: U16,
    public var weakMagnitude: U16,
) {
    public open fun clone(): FfRumbleEffect = FfRumbleEffect(strongMagnitude, weakMagnitude)

    override fun toString(): String = "ff_rumble_effect { strong_magnitude: $strongMagnitude, weak_magnitude: $weakMagnitude }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfRumbleEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfRumbleEffect",
                    fields =
                        listOf(
                            FieldSpec("strongMagnitude", 2L, 2L),
                            FieldSpec("weakMagnitude", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfRumbleEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.strongMagnitude)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.weakMagnitude)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfRumbleEffect> = TYPE_LAYOUT
    }
}

public open class FfEffect(
    public var type: U16,
    public var id: S16,
    public var direction: U16,
    public var trigger: FfTrigger,
    public var replay: FfReplay,
    // Note(1.0): this is actually a union
    public var u: ULongArray,
) {
    public open fun clone(): FfEffect = FfEffect(type, id, direction, trigger.clone(), replay.clone(), u.copyOf())

    override fun toString(): String = "ff_effect { type_: $type, id: $id, direction: $direction, trigger: $trigger, replay: $replay, u: ${u.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FfEffect> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FfEffect",
                    fields =
                        listOf(
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("id", 2L, 2L),
                            FieldSpec("direction", 2L, 2L),
                            FieldSpec("trigger", 4L, 2L),
                            FieldSpec("replay", 4L, 2L),
                            FieldSpec("u", 32L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FfEffect(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (FfTrigger.typeLayout()).readNative(addr + 6L),
                        (FfReplay.typeLayout()).readNative(addr + 10L),
                        (PrimitiveArrayLayouts.uLongArray(4)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.type)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 2L, value.id)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.direction)
                    (FfTrigger.typeLayout()).writeNative(addr + 6L, value.trigger)
                    (FfReplay.typeLayout()).writeNative(addr + 10L, value.replay)
                    (PrimitiveArrayLayouts.uLongArray(4)).writeNative(addr + 16L, value.u)
                },
            )

        public fun typeLayout(): StructTypeLayout<FfEffect> = TYPE_LAYOUT
    }
}

// linux/uinput.h
public open class UinputFfUpload(
    public var requestId: U32,
    public var retval: S32,
    public var effect: FfEffect,
    public var old: FfEffect,
) {
    public open fun clone(): UinputFfUpload = UinputFfUpload(requestId, retval, effect.clone(), old.clone())

    override fun toString(): String = "uinput_ff_upload { request_id: $requestId, retval: $retval, effect: $effect, old: $old }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputFfUpload> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputFfUpload",
                    fields =
                        listOf(
                            FieldSpec("requestId", 4L, 4L),
                            FieldSpec("retval", 4L, 4L),
                            FieldSpec("effect", 48L, 8L),
                            FieldSpec("old", 48L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputFfUpload(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (FfEffect.typeLayout()).readNative(addr + 8L),
                        (FfEffect.typeLayout()).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.requestId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.retval)
                    (FfEffect.typeLayout()).writeNative(addr + 8L, value.effect)
                    (FfEffect.typeLayout()).writeNative(addr + 56L, value.old)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputFfUpload> = TYPE_LAYOUT
    }
}

public open class UinputFfErase(
    public var requestId: U32,
    public var retval: S32,
    public var effectId: U32,
) {
    public open fun clone(): UinputFfErase = UinputFfErase(requestId, retval, effectId)

    override fun toString(): String = "uinput_ff_erase { request_id: $requestId, retval: $retval, effect_id: $effectId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputFfErase> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputFfErase",
                    fields =
                        listOf(
                            FieldSpec("requestId", 4L, 4L),
                            FieldSpec("retval", 4L, 4L),
                            FieldSpec("effectId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputFfErase(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.requestId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.retval)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.effectId)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputFfErase> = TYPE_LAYOUT
    }
}

public open class UinputAbsSetup(
    public var code: U16,
    public var absinfo: InputAbsinfo,
) {
    public open fun clone(): UinputAbsSetup = UinputAbsSetup(code, absinfo.clone())

    override fun toString(): String = "uinput_abs_setup { code: $code, absinfo: $absinfo }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputAbsSetup> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputAbsSetup",
                    fields =
                        listOf(
                            FieldSpec("code", 2L, 2L),
                            FieldSpec("absinfo", 24L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputAbsSetup(
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (InputAbsinfo.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.code)
                    (InputAbsinfo.typeLayout()).writeNative(addr + 4L, value.absinfo)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputAbsSetup> = TYPE_LAYOUT
    }
}

public open class Option internal constructor(
    nameCtorArg: ConstPtr,
    public var hasArg: CInt,
    flagCtorArg: MutPtr,
    public var value: CInt,
) {
    public var name: ConstPtr = nameCtorArg
        internal set

    public var flag: MutPtr = flagCtorArg
        internal set

    public open fun clone(): Option = Option(name, hasArg, flag, value)

    override fun toString(): String = "option { name: $name, has_arg: $hasArg, flag: $flag, val: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Option> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Option",
                    fields =
                        listOf(
                            FieldSpec("name", 8L, 8L),
                            FieldSpec("hasArg", 4L, 4L),
                            FieldSpec("flag", 8L, 8L),
                            FieldSpec("value", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Option(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.name)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.hasArg)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.flag)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<Option> = TYPE_LAYOUT

        public operator fun invoke(
            name: ConstPtr,
            hasArg: CInt,
            flag: MutPtr,
            value: CInt,
        ): Option =
            Option(
                nameCtorArg = name,
                hasArg = hasArg,
                flagCtorArg = flag,
                value = value,
            )
    }
}

public open class CAnonymousIfruMap(
    public var memStart: CUlong,
    public var memEnd: CUlong,
    public var baseAddr: CUshort,
    public var irq: CUchar,
    public var dma: CUchar,
    public var port: CUchar,
) {
    public open fun clone(): CAnonymousIfruMap = CAnonymousIfruMap(memStart, memEnd, baseAddr, irq, dma, port)

    override fun toString(): String = "__c_anonymous_ifru_map { mem_start: $memStart, mem_end: $memEnd, base_addr: $baseAddr, irq: $irq, dma: $dma, port: $port }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousIfruMap> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousIfruMap",
                    fields =
                        listOf(
                            FieldSpec("memStart", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("memEnd", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("baseAddr", 2L, 2L),
                            FieldSpec("irq", 1L, 1L),
                            FieldSpec("dma", 1L, 1L),
                            FieldSpec("port", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousIfruMap(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memStart")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memEnd")),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baseAddr")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("irq")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dma")),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("port")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memStart"), value.memStart)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("memEnd"), value.memEnd)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("baseAddr"), value.baseAddr)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("irq"), value.irq)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dma"), value.dma)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("port"), value.port)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousIfruMap> = TYPE_LAYOUT
    }
}

public open class In6Ifreq(
    public var ifr6Addr: In6Addr,
    public var ifr6Prefixlen: UInt,
    public var ifr6Ifindex: CInt,
) {
    public open fun clone(): In6Ifreq = In6Ifreq(ifr6Addr.clone(), ifr6Prefixlen, ifr6Ifindex)

    override fun toString(): String = "in6_ifreq { ifr6_addr: $ifr6Addr, ifr6_prefixlen: $ifr6Prefixlen, ifr6_ifindex: $ifr6Ifindex }"

    public companion object
}

public open class SockaddrNl(
    public var nlFamily: SaFamilyT,
    public var nlPad: CUshort,
    public var nlPid: UInt,
    public var nlGroups: UInt,
) {
    public open fun clone(): SockaddrNl = SockaddrNl(nlFamily, nlPad, nlPid, nlGroups)

    override fun toString(): String = "sockaddr_nl { nl_family: $nlFamily, nl_pad: $nlPad, nl_pid: $nlPid, nl_groups: $nlGroups }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrNl> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrNl",
                    fields =
                        listOf(
                            FieldSpec("nlFamily", 2L, 2L),
                            FieldSpec("nlPad", 2L, 2L),
                            FieldSpec("nlPid", 4L, 4L),
                            FieldSpec("nlGroups", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrNl(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.nlFamily)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.nlPad)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.nlPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.nlGroups)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrNl> = TYPE_LAYOUT
    }
}

public open class Dirent(
    public var dIno: ULong,
    public var dOff: Long,
    public var dReclen: CUshort,
    public var dType: CUchar,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent = Dirent(dIno, dOff, dReclen, dType, dName.toMutableList())

    override fun toString(): String = "dirent { d_ino: $dIno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 19L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 18L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class Dirent64(
    public var dIno: ULong,
    public var dOff: Long,
    public var dReclen: CUshort,
    public var dType: CUchar,
    public var dName: MutableList<CChar>,
) {
    public open fun clone(): Dirent64 = Dirent64(dIno, dOff, dReclen, dType, dName.toMutableList())

    override fun toString(): String = "dirent64 { d_ino: $dIno, d_off: $dOff, d_reclen: $dReclen, d_type: $dType, d_name: $dName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent64> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent64",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dOff", 8L, 8L),
                            FieldSpec("dReclen", 2L, 2L),
                            FieldSpec("dType", 1L, 1L),
                            FieldSpec("dName", 256L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent64(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 18L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 19L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.dOff)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 16L, value.dReclen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 18L, value.dType)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 19L, value.dName)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent64> = TYPE_LAYOUT
    }
}

public open class SiginfoT(
    public var siSigno: CInt,
    public var siErrno: CInt,
    public var siCode: CInt,
    public var pad: MutableList<CInt>,
    public var align: MutableList<Usize>,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siErrno, siCode, pad.toMutableList(), align.toMutableList())

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_errno: $siErrno, si_code: $siCode, _pad: $pad, _align: $align }"

    public open fun siAddr(): MutPtr {
        open class SiginfoSigfault(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var siAddr: MutPtr,
        )
        fun localTypeLayoutL3775C15(): StructTypeLayout<SiginfoSigfault> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoSigfault",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siAddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoSigfault(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.siAddr)
                },
            )
        }
        return (localTypeLayoutL3775C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siAddr
    }

    public open fun siValue(): Sigval {
        open class SiginfoTimer(
            public var siSigno: CInt,
            public var siErrno: CInt,
            public var siCode: CInt,
            public var siTid: CInt,
            public var siOverrun: CInt,
            public var siSigval: Sigval,
        )
        fun localTypeLayoutL3786C15(): StructTypeLayout<SiginfoTimer> {
            val structLayout =
                StructLayout.compute(
                    name = "SiginfoTimer",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("siTid", 4L, 4L),
                            FieldSpec("siOverrun", 4L, 4L),
                            FieldSpec("siSigval", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                        ),
                    repr = ReprKind.C,
                )
            return StructTypeLayout(
                structLayout,
                { addr ->
                    SiginfoTimer(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("siSigval")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.siTid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.siOverrun)
                    (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("siSigval"), value.siSigval)
                },
            )
        }
        return (localTypeLayoutL3786C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siSigval
    }

    public open fun sifields(): Sifields = rustDerefPtr<SiginfoF>(((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).sifields

    public open fun siPid(): PidT = (this.sifields().sigchld)!!.siPid

    public open fun siUid(): UidT = (this.sifields().sigchld)!!.siUid

    public open fun siStatus(): CInt = (this.sifields().sigchld)!!.siStatus

    public open fun siUtime(): CLong = (this.sifields().sigchld)!!.siUtime

    public open fun siStime(): CLong = (this.sifields().sigchld)!!.siStime

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SiginfoT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SiginfoT",
                    fields =
                        listOf(
                            FieldSpec("siSigno", 4L, 4L),
                            FieldSpec("siErrno", 4L, 4L),
                            FieldSpec("siCode", 4L, 4L),
                            FieldSpec("pad", 116L, 4L),
                            FieldSpec("align", ((0).toLong() * (PrimitiveLayouts.USIZE).strideBytes), PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SiginfoT(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).readNative(addr + 12L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, 29)).writeNative(addr + 12L, value.pad)
                    (fixedListTypeLayout(PrimitiveLayouts.USIZE, 0)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("align"), value.align)
                },
            )

        public fun typeLayout(): StructTypeLayout<SiginfoT> = TYPE_LAYOUT
    }
}

public open class Lastlog(
    public var llTime: TimeT,
    public var llLine: MutableList<CChar>,
    public var llHost: MutableList<CChar>,
) {
    public open fun clone(): Lastlog = Lastlog(llTime, llLine.toMutableList(), llHost.toMutableList())

    override fun toString(): String = "lastlog { ll_time: $llTime, ll_line: $llLine, ll_host: $llHost }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lastlog> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lastlog",
                    fields =
                        listOf(
                            FieldSpec("llTime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("llLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("llHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lastlog(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTime")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llTime"), value.llTime)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llLine"), value.llLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("llHost"), value.llHost)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lastlog> = TYPE_LAYOUT
    }
}

public open class Utmp(
    public var utType: CShort,
    public var utPid: PidT,
    public var utLine: MutableList<CChar>,
    public var utId: MutableList<CChar>,
    public var utUser: MutableList<CChar>,
    public var utHost: MutableList<CChar>,
    public var utExit: ExitStatus,
    public var utSession: CLong,
    public var utTv: Timeval,
    public var utAddrV6: IntArray,
    public var unused: MutableList<CChar>,
) {
    public open fun clone(): Utmp = Utmp(utType, utPid, utLine.toMutableList(), utId.toMutableList(), utUser.toMutableList(), utHost.toMutableList(), utExit.clone(), utSession, utTv.clone(), utAddrV6.copyOf(), unused.toMutableList())

    override fun toString(): String = "utmp { ut_type: $utType, ut_pid: $utPid, ut_line: $utLine, ut_id: $utId, ut_user: $utUser, ut_host: $utHost, ut_exit: $utExit, ut_session: $utSession, ut_tv: $utTv, ut_addr_v6: ${utAddrV6.asList()}, unused: $unused }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utmp> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utmp",
                    fields =
                        listOf(
                            FieldSpec("utType", 2L, 2L),
                            FieldSpec("utPid", 4L, 4L),
                            FieldSpec("utLine", ((UT_LINESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utId", 4L, 1L),
                            FieldSpec("utUser", ((UT_NAMESIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utHost", ((UT_HOSTSIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("utExit", 4L, 2L),
                            FieldSpec("utSession", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("utTv", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("utAddrV6", 16L, 4L),
                            FieldSpec("unused", 20L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utmp(
                        (PrimitiveLayouts.C_SHORT).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).readNative(addr + 8L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_NAMESIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost")).toMutableList(),
                        (ExitStatus.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv")),
                        (PrimitiveArrayLayouts.intArray(4)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddrV6")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 20)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_SHORT).writeNative(addr, value.utType)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.utPid)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_LINESIZE.toIndex())).writeNative(addr + 8L, value.utLine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utId"), value.utId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_NAMESIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utUser"), value.utUser)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UT_HOSTSIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utHost"), value.utHost)
                    (ExitStatus.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utExit"), value.utExit)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utSession"), value.utSession)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utTv"), value.utTv)
                    (PrimitiveArrayLayouts.intArray(4)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("utAddrV6"), value.utAddrV6)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 20)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused"), value.unused)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utmp> = TYPE_LAYOUT
    }
}

public open class SockaddrAlg(
    public var salgFamily: SaFamilyT,
    public var salgType: MutableList<CUchar>,
    public var salgFeat: UInt,
    public var salgMask: UInt,
    public var salgName: MutableList<CUchar>,
) {
    public open fun clone(): SockaddrAlg = SockaddrAlg(salgFamily, salgType.toMutableList(), salgFeat, salgMask, salgName.toMutableList())

    override fun toString(): String = "sockaddr_alg { salg_family: $salgFamily, salg_type: $salgType, salg_feat: $salgFeat, salg_mask: $salgMask, salg_name: $salgName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrAlg> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrAlg",
                    fields =
                        listOf(
                            FieldSpec("salgFamily", 2L, 2L),
                            FieldSpec("salgType", 14L, 1L),
                            FieldSpec("salgFeat", 4L, 4L),
                            FieldSpec("salgMask", 4L, 4L),
                            FieldSpec("salgName", 64L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrAlg(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 14)).readNative(addr + 2L).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 64)).readNative(addr + 24L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.salgFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 14)).writeNative(addr + 2L, value.salgType)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.salgFeat)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.salgMask)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 64)).writeNative(addr + 24L, value.salgName)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrAlg> = TYPE_LAYOUT
    }
}

public open class UinputSetup(
    public var id: InputId,
    public var name: MutableList<CChar>,
    public var ffEffectsMax: U32,
) {
    public open fun clone(): UinputSetup = UinputSetup(id.clone(), name.toMutableList(), ffEffectsMax)

    override fun toString(): String = "uinput_setup { id: $id, name: $name, ff_effects_max: $ffEffectsMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputSetup> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputSetup",
                    fields =
                        listOf(
                            FieldSpec("id", 8L, 2L),
                            FieldSpec("name", ((UINPUT_MAX_NAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ffEffectsMax", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputSetup(
                        (InputId.typeLayout()).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UINPUT_MAX_NAME_SIZE.toIndex())).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax")),
                    )
                },
                { addr, value ->
                    (InputId.typeLayout()).writeNative(addr, value.id)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UINPUT_MAX_NAME_SIZE.toIndex())).writeNative(addr + 8L, value.name)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax"), value.ffEffectsMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputSetup> = TYPE_LAYOUT
    }
}

public open class UinputUserDev(
    public var name: MutableList<CChar>,
    public var id: InputId,
    public var ffEffectsMax: U32,
    public var absmax: MutableList<S32>,
    public var absmin: MutableList<S32>,
    public var absfuzz: MutableList<S32>,
    public var absflat: MutableList<S32>,
) {
    public open fun clone(): UinputUserDev = UinputUserDev(name.toMutableList(), id.clone(), ffEffectsMax, absmax.toMutableList(), absmin.toMutableList(), absfuzz.toMutableList(), absflat.toMutableList())

    override fun toString(): String = "uinput_user_dev { name: $name, id: $id, ff_effects_max: $ffEffectsMax, absmax: $absmax, absmin: $absmin, absfuzz: $absfuzz, absflat: $absflat }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<UinputUserDev> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "UinputUserDev",
                    fields =
                        listOf(
                            FieldSpec("name", ((UINPUT_MAX_NAME_SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("id", 8L, 2L),
                            FieldSpec("ffEffectsMax", 4L, 4L),
                            FieldSpec("absmax", ((ABS_CNT).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("absmin", ((ABS_CNT).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("absfuzz", ((ABS_CNT).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                            FieldSpec("absflat", ((ABS_CNT).toLong() * (PrimitiveLayouts.C_INT).strideBytes), 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    UinputUserDev(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UINPUT_MAX_NAME_SIZE.toIndex())).readNative(addr).toMutableList(),
                        (InputId.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("id")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmax")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmin")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absfuzz")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absflat")).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, UINPUT_MAX_NAME_SIZE.toIndex())).writeNative(addr, value.name)
                    (InputId.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("id"), value.id)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ffEffectsMax"), value.ffEffectsMax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmax"), value.absmax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absmin"), value.absmin)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absfuzz"), value.absfuzz)
                    (fixedListTypeLayout(PrimitiveLayouts.C_INT, ABS_CNT.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("absflat"), value.absflat)
                },
            )

        public fun typeLayout(): StructTypeLayout<UinputUserDev> = TYPE_LAYOUT
    }
}

public open class PropInfo(
    public var name: MutableList<CChar>,
    public var serial: CUint,
    public var value: MutableList<CChar>,
) {
    public open fun clone(): PropInfo = PropInfo(name.toMutableList(), serial, value.toMutableList())

    override fun toString(): String = "prop_info { __name: $name, __serial: $serial, __value: $value }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PropInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PropInfo",
                    fields =
                        listOf(
                            FieldSpec("name", 32L, 1L),
                            FieldSpec("serial", 4L, 4L),
                            FieldSpec("value", 92L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PropInfo(
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 32L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 92)).readNative(addr + 36L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 32)).writeNative(addr, value.name)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 32L, value.serial)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 92)).writeNative(addr + 36L, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<PropInfo> = TYPE_LAYOUT
    }
}

/**
 * WARNING: The `PartialEq`, `Eq` and `Hash` implementations of this
 * type are unsound and will be removed in the future.
 */
public open class AfAlgIv(
    public var ivlen: UInt,
    public var iv: MutableList<CUchar>,
) {
    public open fun clone(): AfAlgIv = AfAlgIv(ivlen, iv.toMutableList())

    override fun toString(): String = "af_alg_iv { ivlen: $ivlen, iv: $iv }"

    public open fun asSlice(): List<UByte> = linearSliceView(this.iv.asPtr(), this.ivlen.toUsize(), PrimitiveLayouts.U8)

    public open fun eq(other: AfAlgIv): Boolean = this.asSlice() == other.asSlice()

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.asSlice()).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is AfAlgIv -> this.eq(other)
            else -> false
        }

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AfAlgIv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AfAlgIv",
                    fields =
                        listOf(
                            FieldSpec("ivlen", 4L, 4L),
                            FieldSpec("iv", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AfAlgIv(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 0)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.ivlen)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 0)).writeNative(addr + 4L, value.iv)
                },
            )

        public fun typeLayout(): StructTypeLayout<AfAlgIv> = TYPE_LAYOUT
    }
}

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruNetmask: Sockaddr?,
    public var ifruHwaddr: Sockaddr?,
    public var ifruFlags: CShort?,
    public var ifruIfindex: CInt?,
    public var ifruMetric: CInt?,
    public var ifruMtu: CInt?,
    public var ifruMap: CAnonymousIfruMap?,
    public var ifruSlave: MutableList<CChar>?,
    public var ifruNewname: MutableList<CChar>?,
    ifruDataCtorArg: MutPtr?,
) {
    public var ifruData: MutPtr? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruBroadaddr = null,
        ifruNetmask = null,
        ifruHwaddr = null,
        ifruFlags = null,
        ifruIfindex = null,
        ifruMetric = null,
        ifruMtu = null,
        ifruMap = null,
        ifruSlave = null,
        ifruNewname = null,
        ifruDataCtorArg = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifr_ifru").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            ifruNetmask: Sockaddr? = null,
            ifruHwaddr: Sockaddr? = null,
            ifruFlags: CShort? = null,
            ifruIfindex: CInt? = null,
            ifruMetric: CInt? = null,
            ifruMtu: CInt? = null,
            ifruMap: CAnonymousIfruMap? = null,
            ifruSlave: MutableList<CChar>? = null,
            ifruNewname: MutableList<CChar>? = null,
            ifruData: MutPtr? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruBroadaddr = ifruBroadaddr,
                ifruNetmask = ifruNetmask,
                ifruHwaddr = ifruHwaddr,
                ifruFlags = ifruFlags,
                ifruIfindex = ifruIfindex,
                ifruMetric = ifruMetric,
                ifruMtu = ifruMtu,
                ifruMap = ifruMap,
                ifruSlave = ifruSlave,
                ifruNewname = ifruNewname,
                ifruDataCtorArg = ifruData,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfrIfru> =
            object : TypeLayout<CAnonymousIfrIfru> {
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (PrimitiveLayouts.C_SHORT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (CAnonymousIfruMap.typeLayout()).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (PrimitiveLayouts.C_SHORT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (CAnonymousIfruMap.typeLayout()).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (PrimitiveLayouts.C_SHORT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (CAnonymousIfruMap.typeLayout()).readNative(addr), (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).readNative(addr).toMutableList(), (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).readNative(addr).toMutableList(), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruNetmask?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruHwaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (PrimitiveLayouts.C_SHORT).writeNative(addr, it) }
                    value.ifruIfindex?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMetric?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMap?.let { (CAnonymousIfruMap.typeLayout()).writeNative(addr, it) }
                    value.ifruSlave?.let { (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).writeNative(addr, it) }
                    value.ifruNewname?.let { (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, IFNAMSIZ.toIndex())).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}

public open class Ifreq(
    /**
     * interface name, e.g. "en0"
     */
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public class CAnonymousIfcIfcu internal constructor(
    ifcuBufCtorArg: MutPtr?,
    ifcuReqCtorArg: MutPtr?,
) {
    public var ifcuBuf: MutPtr? = ifcuBufCtorArg
        internal set

    public var ifcuReq: MutPtr? = ifcuReqCtorArg
        internal set

    public constructor() : this(
        ifcuBufCtorArg = null,
        ifcuReqCtorArg = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "__c_anonymous_ifc_ifcu").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    public companion object {
        public operator fun invoke(
            ifcuBuf: MutPtr? = null,
            ifcuReq: MutPtr? = null,
        ): CAnonymousIfcIfcu =
            CAnonymousIfcIfcu(
                ifcuBufCtorArg = ifcuBuf,
                ifcuReqCtorArg = ifcuReq,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfcIfcu> =
            object : TypeLayout<CAnonymousIfcIfcu> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfcIfcu =
                    CAnonymousIfcIfcu((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfcIfcu) {
                    value.ifcuBuf?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifcuReq?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}

// Structure used in SIOCGIFCONF request.  Used to retrieve interface
// configuration for machine (useful for programs which must know all
// networks accessible).
public open class Ifconf(
    public var ifcLen: CInt,
    // Size of buffer.
    public var ifcIfcu: CAnonymousIfcIfcu,
) {
    public open fun clone(): Ifconf = Ifconf(ifcLen, ifcIfcu)

    override fun toString(): String = "ifconf { ifc_len: $ifcLen, ifc_ifcu: $ifcIfcu }"

    public companion object
}

public open class SifieldsSigchld(
    public var siPid: PidT,
    public var siUid: UidT,
    public var siStatus: CInt,
    public var siUtime: CLong,
    public var siStime: CLong,
) {
    public open fun clone(): SifieldsSigchld = SifieldsSigchld(siPid, siUid, siStatus, siUtime, siStime)

    override fun toString(): String = "sifields_sigchld { si_pid: $siPid, si_uid: $siUid, si_status: $siStatus, si_utime: $siUtime, si_stime: $siStime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SifieldsSigchld> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SifieldsSigchld",
                    fields =
                        listOf(
                            FieldSpec("siPid", 4L, 4L),
                            FieldSpec("siUid", 4L, 4L),
                            FieldSpec("siStatus", 4L, 4L),
                            FieldSpec("siUtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("siStime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SifieldsSigchld(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siUtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siStime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.siPid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.siUid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siStatus)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siUtime"), value.siUtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("siStime"), value.siStime)
                },
            )

        public fun typeLayout(): StructTypeLayout<SifieldsSigchld> = TYPE_LAYOUT
    }
}

public class Sifields internal constructor(
    alignPointerCtorArg: MutPtr?,
    public var sigchld: SifieldsSigchld?,
) {
    public var alignPointer: MutPtr? = alignPointerCtorArg
        internal set

    public constructor() : this(
        alignPointerCtorArg = null,
        sigchld = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "sifields").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

    public companion object {
        public operator fun invoke(
            alignPointer: MutPtr? = null,
            sigchld: SifieldsSigchld? = null,
        ): Sifields =
            Sifields(
                alignPointerCtorArg = alignPointer,
                sigchld = sigchld,
            )

        public fun typeLayout(): TypeLayout<Sifields> =
            object : TypeLayout<Sifields> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (SifieldsSigchld.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (SifieldsSigchld.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Sifields =
                    Sifields((PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (SifieldsSigchld.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: Sifields) {
                    value.alignPointer?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.sigchld?.let { (SifieldsSigchld.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class SiginfoF(
    public var siginfoBase: MutableList<CInt>,
    public var sifields: Sifields,
) {
    public open fun clone(): SiginfoF = SiginfoF(siginfoBase.toMutableList(), sifields)

    override fun toString(): String = "siginfo_f { _siginfo_base: $siginfoBase, sifields: $sifields }"

    public companion object
}
