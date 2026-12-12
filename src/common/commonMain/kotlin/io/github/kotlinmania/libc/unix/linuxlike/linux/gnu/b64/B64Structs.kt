@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64

import io.github.kotlinmania.libc.*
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

public open class SigsetT(
    public var value: ULongArray,
) {
    public open fun clone(): SigsetT = SigsetT(value)

    override fun toString(): String = "SigsetT(value=$value)"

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
    public var f: UByteArray,
) {
    public open fun clone(): Sysinfo = Sysinfo(uptime, loads, totalram, freeram, sharedram, bufferram, totalswap, freeswap, procs, pad, totalhigh, freehigh, memUnit, f)

    override fun toString(): String = "Sysinfo(uptime=$uptime, loads=$loads, totalram=$totalram, freeram=$freeram, sharedram=$sharedram, bufferram=$bufferram, totalswap=$totalswap, freeswap=$freeswap, procs=$procs, pad=$pad, totalhigh=$totalhigh, freehigh=$freehigh, memUnit=$memUnit, f=$f)"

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
                        (PrimitiveLayouts.U16).readNative(addr + 80L),
                        (PrimitiveLayouts.U16).readNative(addr + 82L),
                        (PrimitiveLayouts.U64).readNative(addr + 88L),
                        (PrimitiveLayouts.U64).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveArrayLayouts.uByteArray(0)).readNative(addr + 108L),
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
                    (PrimitiveLayouts.U16).writeNative(addr + 80L, value.procs)
                    (PrimitiveLayouts.U16).writeNative(addr + 82L, value.pad)
                    (PrimitiveLayouts.U64).writeNative(addr + 88L, value.totalhigh)
                    (PrimitiveLayouts.U64).writeNative(addr + 96L, value.freehigh)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.memUnit)
                    (PrimitiveArrayLayouts.uByteArray(0)).writeNative(addr + 108L, value.f)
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
    public open fun clone(): MsqidDs = MsqidDs(msgPerm, msgStime, msgRtime, msgCtime, msgCbytes, msgQnum, msgQbytes, msgLspid, msgLrpid, glibcReserved4, glibcReserved5)

    override fun toString(): String = "MsqidDs(msgPerm=$msgPerm, msgStime=$msgStime, msgRtime=$msgRtime, msgCtime=$msgCtime, msgCbytes=$msgCbytes, msgQnum=$msgQnum, msgQbytes=$msgQbytes, msgLspid=$msgLspid, msgLrpid=$msgLrpid, glibcReserved4=$glibcReserved4, glibcReserved5=$glibcReserved5)"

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
    public open fun clone(): SemidDs = SemidDs(semPerm, semOtime, reserved, semCtime, reserved2, semNsems, glibcReserved3, glibcReserved4)

    override fun toString(): String = "SemidDs(semPerm=$semPerm, semOtime=$semOtime, reserved=$reserved, semCtime=$semCtime, reserved2=$reserved2, semNsems=$semNsems, glibcReserved3=$glibcReserved3, glibcReserved4=$glibcReserved4)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemidDs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemidDs",
                    fields =
                        listOf(
                            FieldSpec("semPerm", IpcPerm.typeLayout().sizeBytes, IpcPerm.typeLayout().alignBytes),
                            FieldSpec("semOtime", 8L, 8L),
                            FieldSpec("reserved", 8L, 8L),
                            FieldSpec("semCtime", 8L, 8L),
                            FieldSpec("reserved2", 8L, 8L),
                            FieldSpec("semNsems", 8L, 8L),
                            FieldSpec("glibcReserved3", 8L, 8L),
                            FieldSpec("glibcReserved4", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemidDs(
                        (IpcPerm.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3")),
                        (PrimitiveLayouts.U64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4")),
                    )
                },
                { addr, value ->
                    (IpcPerm.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semPerm"), value.semPerm)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semOtime"), value.semOtime)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved"), value.reserved)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semCtime"), value.semCtime)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("reserved2"), value.reserved2)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("semNsems"), value.semNsems)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved3"), value.glibcReserved3)
                    (PrimitiveLayouts.U64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("glibcReserved4"), value.glibcReserved4)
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
    public open fun clone(): Timex = Timex(modes, offset, freq, maxerror, esterror, status, constant, precision, tolerance, time, tick, ppsfreq, jitter, shift, stabil, jitcnt, calcnt, errcnt, stbcnt, tai, unused1, unused2, unused3, unused4, unused5, unused6, unused7, unused8, unused9, unused10, unused11)

    override fun toString(): String = "Timex(modes=$modes, offset=$offset, freq=$freq, maxerror=$maxerror, esterror=$esterror, status=$status, constant=$constant, precision=$precision, tolerance=$tolerance, time=$time, tick=$tick, ppsfreq=$ppsfreq, jitter=$jitter, shift=$shift, stabil=$stabil, jitcnt=$jitcnt, calcnt=$calcnt, errcnt=$errcnt, stbcnt=$stbcnt, tai=$tai, unused1=$unused1, unused2=$unused2, unused3=$unused3, unused4=$unused4, unused5=$unused5, unused6=$unused6, unused7=$unused7, unused8=$unused8, unused9=$unused9, unused10=$unused10, unused11=$unused11)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timex> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timex",
                    fields =
                        listOf(
                            FieldSpec("modes", 4L, 4L),
                            FieldSpec("offset", 8L, 8L),
                            FieldSpec("freq", 8L, 8L),
                            FieldSpec("maxerror", 8L, 8L),
                            FieldSpec("esterror", 8L, 8L),
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("constant", 8L, 8L),
                            FieldSpec("precision", 8L, 8L),
                            FieldSpec("tolerance", 8L, 8L),
                            FieldSpec("time", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("tick", 8L, 8L),
                            FieldSpec("ppsfreq", 8L, 8L),
                            FieldSpec("jitter", 8L, 8L),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("stabil", 8L, 8L),
                            FieldSpec("jitcnt", 8L, 8L),
                            FieldSpec("calcnt", 8L, 8L),
                            FieldSpec("errcnt", 8L, 8L),
                            FieldSpec("stbcnt", 8L, 8L),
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
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I32).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai")),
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
                    (PrimitiveLayouts.U32).writeNative(addr, value.modes)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.offset)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.freq)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.maxerror)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.esterror)
                    (PrimitiveLayouts.I32).writeNative(addr + 40L, value.status)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.constant)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.precision)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.tolerance)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tick"), value.tick)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ppsfreq"), value.ppsfreq)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitter"), value.jitter)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("shift"), value.shift)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stabil"), value.stabil)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("jitcnt"), value.jitcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("calcnt"), value.calcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("errcnt"), value.errcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stbcnt"), value.stbcnt)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai"), value.tai)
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
