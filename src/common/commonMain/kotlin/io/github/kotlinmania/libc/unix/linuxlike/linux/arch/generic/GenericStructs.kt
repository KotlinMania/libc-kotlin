package io.github.kotlinmania.libc.unix.linuxlike.linux.arch.generic

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.unix.CcT
import io.github.kotlinmania.libc.unix.linuxlike.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.TcflagT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

// RLIMIT Constants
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
