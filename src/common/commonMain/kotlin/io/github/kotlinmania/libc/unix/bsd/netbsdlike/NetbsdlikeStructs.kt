@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.netbsdlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.In6Addr
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SighandlerT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.Msghdr
import io.github.kotlinmania.libc.unix.bsd.NCCS
import io.github.kotlinmania.libc.unix.bsd.OffT
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.SigsetT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public open class SchedParam(
    public var schedPriority: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority)

    override fun toString(): String = "SchedParam(schedPriority=$schedPriority)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SchedParam> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SchedParam",
                    fields =
                        listOf(
                            FieldSpec("schedPriority", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SchedParam(
                        (PrimitiveLayouts.I32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.schedPriority)
                },
            )

        public fun typeLayout(): StructTypeLayout<SchedParam> = TYPE_LAYOUT
    }
}

public open class Sigaction(
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
) {
    public open fun clone(): Sigaction = Sigaction(saSigaction, saMask, saFlags)

    override fun toString(): String = "Sigaction(saSigaction=$saSigaction, saMask=$saMask, saFlags=$saFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sigaction> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sigaction",
                    fields =
                        listOf(
                            FieldSpec("saSigaction", 8L, 8L),
                            FieldSpec("saMask", SigsetT.typeLayout().sizeBytes, SigsetT.typeLayout().alignBytes),
                            FieldSpec("saFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sigaction(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (SigsetT.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.saSigaction)
                    (SigsetT.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saMask"), value.saMask)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("saFlags"), value.saFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sigaction> = TYPE_LAYOUT
    }
}

public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssSize: SizeT,
    public var ssFlags: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags)

    override fun toString(): String = "StackT(ssSp=$ssSp, ssSize=$ssSize, ssFlags=$ssFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ssSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.ssFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
            )
    }
}

public open class In6Pktinfo(
    public var ipi6Addr: In6Addr,
    public var ipi6Ifindex: CUint,
) {
    public open fun clone(): In6Pktinfo = In6Pktinfo(ipi6Addr, ipi6Ifindex)

    override fun toString(): String = "In6Pktinfo(ipi6Addr=$ipi6Addr, ipi6Ifindex=$ipi6Ifindex)"

    public companion object
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: UByteArray,
    public var cIspeed: CInt,
    public var cOspeed: CInt,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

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
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(NCCS)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveArrayLayouts.uByteArray(NCCS)).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Flock(
    public var lStart: OffT,
    public var lLen: OffT,
    public var lPid: PidT,
    public var lType: CShort,
    public var lWhence: CShort,
) {
    public open fun clone(): Flock = Flock(lStart, lLen, lPid, lType, lWhence)

    override fun toString(): String = "Flock(lStart=$lStart, lLen=$lLen, lPid=$lPid, lType=$lType, lWhence=$lWhence)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Flock> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Flock",
                    fields =
                        listOf(
                            FieldSpec("lStart", 8L, 8L),
                            FieldSpec("lLen", 8L, 8L),
                            FieldSpec("lPid", 4L, 4L),
                            FieldSpec("lType", 2L, 2L),
                            FieldSpec("lWhence", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Flock(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I16).readNative(addr + 20L),
                        (PrimitiveLayouts.I16).readNative(addr + 22L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.lStart)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.lLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.lPid)
                    (PrimitiveLayouts.I16).writeNative(addr + 20L, value.lType)
                    (PrimitiveLayouts.I16).writeNative(addr + 22L, value.lWhence)
                },
            )

        public fun typeLayout(): StructTypeLayout<Flock> = TYPE_LAYOUT
    }
}

public open class PtraceIoDesc internal constructor(
    public var piodOp: CInt,
    piodOffsCtorArg: MutPtr,
    piodAddrCtorArg: MutPtr,
    public var piodLen: SizeT,
) {
    public var piodOffs: MutPtr = piodOffsCtorArg
        internal set

    public var piodAddr: MutPtr = piodAddrCtorArg
        internal set

    public open fun clone(): PtraceIoDesc = PtraceIoDesc(piodOp, piodOffs, piodAddr, piodLen)

    override fun toString(): String = "PtraceIoDesc(piodOp=$piodOp, piodOffs=$piodOffs, piodAddr=$piodAddr, piodLen=$piodLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PtraceIoDesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PtraceIoDesc",
                    fields =
                        listOf(
                            FieldSpec("piodOp", 4L, 4L),
                            FieldSpec("piodOffs", 8L, 8L),
                            FieldSpec("piodAddr", 8L, 8L),
                            FieldSpec("piodLen", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PtraceIoDesc(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.piodOp)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.piodOffs)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.piodAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.piodLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<PtraceIoDesc> = TYPE_LAYOUT

        public operator fun invoke(
            piodOp: CInt,
            piodOffs: MutPtr,
            piodAddr: MutPtr,
            piodLen: SizeT,
        ): PtraceIoDesc =
            PtraceIoDesc(
                piodOp = piodOp,
                piodOffsCtorArg = piodOffs,
                piodAddrCtorArg = piodAddr,
                piodLen = piodLen,
            )
    }
}

public open class Mmsghdr(
    public var msgHdr: Msghdr,
    public var msgLen: CUint,
) {
    public open fun clone(): Mmsghdr = Mmsghdr(msgHdr, msgLen)

    override fun toString(): String = "Mmsghdr(msgHdr=$msgHdr, msgLen=$msgLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Mmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Mmsghdr",
                    fields =
                        listOf(
                            FieldSpec("msgHdr", Msghdr.typeLayout().sizeBytes, Msghdr.typeLayout().alignBytes),
                            FieldSpec("msgLen", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Mmsghdr(
                        (Msghdr.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgHdr")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLen")),
                    )
                },
                { addr, value ->
                    (Msghdr.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgHdr"), value.msgHdr)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("msgLen"), value.msgLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Mmsghdr> = TYPE_LAYOUT
    }
}
