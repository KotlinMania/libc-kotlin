// port-lint: source new/netbsd/sys/timex.rs
package io.github.kotlinmania.libc.new.netbsd.sys.timex

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.Timespec
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `sys / timex.h`
//
// <https://github.com/NetBSD/src/tree/trunk/sys/sys/timex.h>

public val MAXPHASE: CLong = 500000000L

public val MAXFREQ: CLong = 500000L

public val MINSEC: CInt = 256

public val MAXSEC: CInt = 2048

public val NANOSECOND: CLong = 1000000000L

public val SCALE_PPM: CInt = 65

public val MAXTC: CInt = 10

public val MOD_OFFSET: CUint = 0x0001u

public val MOD_FREQUENCY: CUint = 0x0002u

public val MOD_MAXERROR: CUint = 0x0004u

public val MOD_ESTERROR: CUint = 0x0008u

public val MOD_STATUS: CUint = 0x0010u

public val MOD_TIMECONST: CUint = 0x0020u

public val MOD_PPSMAX: CUint = 0x0040u

public val MOD_TAI: CUint = 0x0080u

public val MOD_MICRO: CUint = 0x1000u

public val MOD_NANO: CUint = 0x2000u

public val MOD_CLKB: CUint = 0x4000u

public val MOD_CLKA: CUint = 0x8000u

public val STA_PLL: CInt = 0x0001

public val STA_PPSFREQ: CInt = 0x0002

public val STA_PPSTIME: CInt = 0x0004

public val STA_FLL: CInt = 0x0008

public val STA_INS: CInt = 0x0010

public val STA_DEL: CInt = 0x0020

public val STA_UNSYNC: CInt = 0x0040

public val STA_FREQHOLD: CInt = 0x0080

public val STA_PPSSIGNAL: CInt = 0x0100

public val STA_PPSJITTER: CInt = 0x0200

public val STA_PPSWANDER: CInt = 0x0400

public val STA_PPSERROR: CInt = 0x0800

public val STA_CLOCKERR: CInt = 0x1000

public val STA_NANO: CInt = 0x2000

public val STA_MODE: CInt = 0x4000

public val STA_CLK: CInt = 0x8000

public val STA_RONLY: CInt = STA_PPSSIGNAL or STA_PPSJITTER or STA_PPSWANDER or STA_PPSERROR or STA_CLOCKERR or STA_NANO or STA_MODE or STA_CLK

public val TIME_OK: CInt = 0

public val TIME_INS: CInt = 1

public val TIME_DEL: CInt = 2

public val TIME_OOP: CInt = 3

public val TIME_WAIT: CInt = 4

public val TIME_ERROR: CInt = 5

public open class Ntptimeval(
    public var time: Timespec,
    public var maxerror: CLong,
    public var esterror: CLong,
    public var tai: CLong,
    public var timeState: CInt,
) {
    public open fun clone(): Ntptimeval = Ntptimeval(time, maxerror, esterror, tai, timeState)

    override fun toString(): String = "Ntptimeval(time=$time, maxerror=$maxerror, esterror=$esterror, tai=$tai, timeState=$timeState)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Ntptimeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Ntptimeval",
                    fields =
                        listOf(
                            FieldSpec("time", Timespec.typeLayout().sizeBytes, Timespec.typeLayout().alignBytes),
                            FieldSpec("maxerror", 8L, 8L),
                            FieldSpec("esterror", 8L, 8L),
                            FieldSpec("tai", 8L, 8L),
                            FieldSpec("timeState", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Ntptimeval(
                        (Timespec.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("timeState")),
                    )
                },
                { addr, value ->
                    (Timespec.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("time"), value.time)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("maxerror"), value.maxerror)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("esterror"), value.esterror)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tai"), value.tai)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("timeState"), value.timeState)
                },
            )

        public fun typeLayout(): StructTypeLayout<Ntptimeval> = TYPE_LAYOUT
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
    public var ppsfreq: CLong,
    public var jitter: CLong,
    public var shift: CInt,
    public var stabil: CLong,
    public var jitcnt: CLong,
    public var calcnt: CLong,
    public var errcnt: CLong,
    public var stbcnt: CLong,
) {
    public open fun clone(): Timex = Timex(modes, offset, freq, maxerror, esterror, status, constant, precision, tolerance, ppsfreq, jitter, shift, stabil, jitcnt, calcnt, errcnt, stbcnt)

    override fun toString(): String = "Timex(modes=$modes, offset=$offset, freq=$freq, maxerror=$maxerror, esterror=$esterror, status=$status, constant=$constant, precision=$precision, tolerance=$tolerance, ppsfreq=$ppsfreq, jitter=$jitter, shift=$shift, stabil=$stabil, jitcnt=$jitcnt, calcnt=$calcnt, errcnt=$errcnt, stbcnt=$stbcnt)"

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
                            FieldSpec("ppsfreq", 8L, 8L),
                            FieldSpec("jitter", 8L, 8L),
                            FieldSpec("shift", 4L, 4L),
                            FieldSpec("stabil", 8L, 8L),
                            FieldSpec("jitcnt", 8L, 8L),
                            FieldSpec("calcnt", 8L, 8L),
                            FieldSpec("errcnt", 8L, 8L),
                            FieldSpec("stbcnt", 8L, 8L),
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
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I32).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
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
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.ppsfreq)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.jitter)
                    (PrimitiveLayouts.I32).writeNative(addr + 88L, value.shift)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.stabil)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.jitcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.calcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.errcnt)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.stbcnt)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timex> = TYPE_LAYOUT
    }
}

public expect fun ntpGettime(buf: MutPtr): CInt

public expect fun ntpAdjtime(buf: MutPtr): CInt
