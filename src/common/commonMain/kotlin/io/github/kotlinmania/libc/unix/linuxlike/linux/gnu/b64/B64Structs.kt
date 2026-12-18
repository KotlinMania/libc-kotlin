@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Timeval
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.IpcPerm
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public open class SigsetT(
    public var value: ULongArray,
) {
    public open fun clone(): SigsetT = SigsetT(value.copyOf())

    override fun toString(): String = "sigset_t { __val: ${value.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SigsetT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SigsetT",
                    fields =
                        listOf(
                            FieldSpec("value", 128L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SigsetT(
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr, value.value)
                },
            )

        public fun typeLayout(): StructTypeLayout<SigsetT> = TYPE_LAYOUT
    }
}

public open class Sysinfo(
    public var uptime: Long,
    public var loads: ULongArray,
    public var totalram: ULong,
    public var freeram: ULong,
    public var sharedram: ULong,
    public var bufferram: ULong,
    public var totalswap: ULong,
    public var freeswap: ULong,
    public var procs: CUshort,
    public var pad: CUshort,
    public var totalhigh: ULong,
    public var freehigh: ULong,
    public var memUnit: CUint,
    public var f: MutableList<CChar>,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads.copyOf(), totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, f.toMutableList())

    override fun toString(): String = "sysinfo { uptime: $uptime, loads: ${loads.asList()}, totalram: $totalram, freeram: $freeram, sharedram: $sharedram, bufferram: $bufferram, totalswap: $totalswap, freeswap: $freeswap, procs: $procs, pad: $pad, totalhigh: $totalhigh, freehigh: $freehigh, mem_unit: $memUnit, _f: $f }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sysinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sysinfo",
                    fields =
                        listOf(
                            FieldSpec("uptime", 8L, 8L),
                            FieldSpec("loads", 24L, 8L),
                            FieldSpec("totalram", 8L, 8L),
                            FieldSpec("freeram", 8L, 8L),
                            FieldSpec("sharedram", 8L, 8L),
                            FieldSpec("bufferram", 8L, 8L),
                            FieldSpec("totalswap", 8L, 8L),
                            FieldSpec("freeswap", 8L, 8L),
                            FieldSpec("procs", 2L, 2L),
                            FieldSpec("pad", 2L, 2L),
                            FieldSpec("totalhigh", 8L, 8L),
                            FieldSpec("freehigh", 8L, 8L),
                            FieldSpec("memUnit", 4L, 4L),
                            FieldSpec("f", 0L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sysinfo(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveArrayLayouts.uLongArray(3)).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 80L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 82L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 104L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).readNative(addr + 108L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.uptime)
                    (PrimitiveArrayLayouts.uLongArray(3)).writeNative(addr + 8L, value.loads)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.totalram)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.freeram)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.sharedram)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.bufferram)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.totalswap)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.freeswap)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 80L, value.procs)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 82L, value.pad)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.totalhigh)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.freehigh)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 104L, value.memUnit)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 0)).writeNative(addr + 108L, value.f)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sysinfo> = TYPE_LAYOUT
    }
}

public open class MsqidDs(
    public var msgPerm: IpcPerm,
    public var msgStime: TimeT,
    public var msgRtime: TimeT,
    public var msgCtime: TimeT,
    public var msgCbytes: ULong,
    public var msgQnum: MsgqnumT,
    public var msgQbytes: MsglenT,
    public var msgLspid: PidT,
    public var msgLrpid: PidT,
    public var glibcReserved4: ULong,
    public var glibcReserved5: ULong,
) {
    public open fun clone(): MsqidDs = MsqidDs(msgPerm.clone(), msgStime, msgRtime, msgCtime, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, glibcReserved4, glibcReserved5)

    override fun toString(): String = "msqid_ds { msg_perm: $msgPerm, msg_stime: $msgStime, msg_rtime: $msgRtime, msg_ctime: $msgCtime, __msg_cbytes: $msgCbytes, msg_qnum: $msgQnum, msg_qbytes: $msgQbytes, msg_lspid: $msgLspid, msg_lrpid: $msgLrpid, __glibc_reserved4: $glibcReserved4, __glibc_reserved5: $glibcReserved5 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MsqidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MsqidDs",
                    fields =
                        listOf(
                            FieldSpec("msgPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("msgStime", 8L, 8L),
                            FieldSpec("msgRtime", 8L, 8L),
                            FieldSpec("msgCtime", 8L, 8L),
                            FieldSpec("msgCbytes", 8L, 8L),
                            FieldSpec("msgQnum", 8L, 8L),
                            FieldSpec("msgQbytes", 8L, 8L),
                            FieldSpec("msgLspid", 4L, 4L),
                            FieldSpec("msgLrpid", 4L, 4L),
                            FieldSpec("glibcReserved4", 8L, 8L),
                            FieldSpec("glibcReserved5", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MsqidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved5")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgPerm"), value.msgPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgStime"), value.msgStime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgRtime"), value.msgRtime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCtime"), value.msgCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgCbytes"), value.msgCbytes)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQnum"), value.msgQnum)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgQbytes"), value.msgQbytes)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLspid"), value.msgLspid)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLrpid"), value.msgLrpid)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4"), value.glibcReserved4)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved5"), value.glibcReserved5)
                },
            )

        public fun typeLayout(): StructTypeLayout<MsqidDs> = TYPE_LAYOUT
    }
}

public open class SemidDs(
    public var semPerm: IpcPerm,
    public var semOtime: TimeT,
    public var reserved: SyscallUlongT,
    public var semCtime: TimeT,
    public var reserved2: SyscallUlongT,
    public var semNsems: SyscallUlongT,
    public var glibcReserved3: SyscallUlongT,
    public var glibcReserved4: SyscallUlongT,
) {
    public open fun clone(): SemidDs = SemidDs(semPerm.clone(), semOtime, reserved, semCtime, reserved2, semNsems, glibcReserved3, glibcReserved4)

    override fun toString(): String = "semid_ds { sem_perm: $semPerm, sem_otime: $semOtime, __reserved: $reserved, sem_ctime: $semCtime, __reserved2: $reserved2, sem_nsems: $semNsems, __glibc_reserved3: $glibcReserved3, __glibc_reserved4: $glibcReserved4 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemidDs",
                    fields =
                        listOf(
                            FieldSpec("semPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("semOtime", 8L, 8L),
                            FieldSpec("reserved", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("semCtime", 8L, 8L),
                            FieldSpec("reserved2", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("semNsems", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("glibcReserved3", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("glibcReserved4", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm"), value.semPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime"), value.semOtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime"), value.semCtime)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2"), value.reserved2)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems"), value.semNsems)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3"), value.glibcReserved3)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4"), value.glibcReserved4)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemidDs> = TYPE_LAYOUT
    }
}

public open class Timex(
    public var modes: CUint,
    public var offset: CLong,
    public var freq: CLong,
    public var maxerror: CLong,
    public var esterror: CLong,
    public var status: CInt,
    public var constant: CLong,
    public var precision: CLong,
    public var tolerance: CLong,
    public var time: Timeval,
    public var tick: CLong,
    public var ppsfreq: CLong,
    public var jitter: CLong,
    public var shift: CInt,
    public var stabil: CLong,
    public var jitcnt: CLong,
    public var calcnt: CLong,
    public var errcnt: CLong,
    public var stbcnt: CLong,
    public var tai: CInt,
    public var unused1: Int,
    public var unused2: Int,
    public var unused3: Int,
    public var unused4: Int,
    public var unused5: Int,
    public var unused6: Int,
    public var unused7: Int,
    public var unused8: Int,
    public var unused9: Int,
    public var unused10: Int,
    public var unused11: Int,
) {
    public open fun clone(): Timex = Timex(modes, offset, freq, maxerror, esterror, status, constant, precision, tolerance, time.clone(), tick, ppsfreq, jitter, shift, stabil, jitcnt, calcnt, errcnt, stbcnt, tai, unused1, unused2, unused3, unused4, unused5, unused6, unused7, unused8, unused9, unused10, unused11)

    override fun toString(): String = "timex { modes: $modes, offset: $offset, freq: $freq, maxerror: $maxerror, esterror: $esterror, status: $status, constant: $constant, precision: $precision, tolerance: $tolerance, time: $time, tick: $tick, ppsfreq: $ppsfreq, jitter: $jitter, shift: $shift, stabil: $stabil, jitcnt: $jitcnt, calcnt: $calcnt, errcnt: $errcnt, stbcnt: $stbcnt, tai: $tai, __unused1: $unused1, __unused2: $unused2, __unused3: $unused3, __unused4: $unused4, __unused5: $unused5, __unused6: $unused6, __unused7: $unused7, __unused8: $unused8, __unused9: $unused9, __unused10: $unused10, __unused11: $unused11 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timex",
                    fields =
                        listOf(
                            FieldSpec("modes", 4L, 4L),
                            FieldSpec("offset", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("freq", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("maxerror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("esterror", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("constant", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("precision", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tolerance", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("tick", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ppsfreq", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("jitter", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("stabil", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("jitcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("calcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("errcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("stbcnt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tai", 4L, 4L),
                            FieldSpec("unused1", 4L, 4L),
                            FieldSpec("unused2", 4L, 4L),
                            FieldSpec("unused3", 4L, 4L),
                            FieldSpec("unused4", 4L, 4L),
                            FieldSpec("unused5", 4L, 4L),
                            FieldSpec("unused6", 4L, 4L),
                            FieldSpec("unused7", 4L, 4L),
                            FieldSpec("unused8", 4L, 4L),
                            FieldSpec("unused9", 4L, 4L),
                            FieldSpec("unused10", 4L, 4L),
                            FieldSpec("unused11", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timex(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("offset")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("constant")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("precision")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tolerance")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused8")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused9")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused10")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused11")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.modes)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("offset"), value.offset)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("freq"), value.freq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("status"), value.status)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("constant"), value.constant)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("precision"), value.precision)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tolerance"), value.tolerance)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick"), value.tick)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq"), value.ppsfreq)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter"), value.jitter)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift"), value.shift)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil"), value.stabil)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt"), value.jitcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt"), value.calcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt"), value.errcnt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt"), value.stbcnt)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai"), value.tai)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused1"), value.unused1)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused2"), value.unused2)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused3"), value.unused3)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused4"), value.unused4)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused5"), value.unused5)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused6"), value.unused6)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused7"), value.unused7)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused8"), value.unused8)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused9"), value.unused9)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused10"), value.unused10)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("unused11"), value.unused11)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timex> = TYPE_LAYOUT
    }
}
